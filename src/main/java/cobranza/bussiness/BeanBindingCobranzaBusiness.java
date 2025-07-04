/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package cobranza.bussiness;

import comercial.dao.entity.TbBancoEmpresaFacadeLocal;
import comercial.dao.entity.TbChequeFacadeLocal;
import comercial.entity.TbBancoEmpresa;
import comercial.entity.TbBancoEmpresaCuentaCorriente;
import comercial.entity.TbCheque;
import comercial.entity.TbGestionCobranza;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Funciones;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.TableBeanBinding_HistoricoCortesReaperturasSuministro;
import pojo.me_TableBeanBinding_Previo_Suministros_Reapertura;
import recaudacion.dao.AdministrarPagosLocal;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.entity.TbUsuario;
import to.DatosRegistroChequeTransferencia;
import to.TO_ChequeTransferencia;
import to.TO_GestionCobranza;
import to.TO_GestionCobranzaDetalle;
import to.TO_GestionCobranzaMonitoreo;
import to.TO_GestionCobranzaSeguimiento;
import to.TO_GestionCobranzaTotales;
import to.TO_SeguimientoCargaTrabajo;

/**
 *
 * @author jacostap
 */
public class BeanBindingCobranzaBusiness implements BeanBindingCobranzaBusinessLocal{
    
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private AdministrarPagosLocal administrarPagosLocal;
    @Autowired
    private TbBancoEmpresaFacadeLocal tbBancoEmpresaFacadeLocal;
    @Autowired
    private TbChequeFacadeLocal tbChequeFacadeLocal;
    
    @Override
    public List<TableBeanBinding_HistoricoCortesReaperturasSuministro> getListaHistoricoCortesReaperturasByNumSuministro(Long numInscripcion) throws Exception {
        List<TableBeanBinding_HistoricoCortesReaperturasSuministro> lista = null;
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TableBeanBinding_HistoricoCortesReaperturasSuministro.sp_cas_getHistoricoCortesReaperturas")
                    .setLong(0, numInscripcion).list();
        }finally{
            Sesion.cerrarSession(s);
        }
        
        return lista;
    }
    
    @Override
    public TO_ChequeTransferencia buscarChequeTransferenciaTO(Parametro idTipoChTrT, Long idBanco, String numCheque, String numOperacion, Date fechaOperacion, String idTipoRegimen) throws Exception{
        TO_ChequeTransferencia tO_ChequeTransferencia = null;
        TbCheque tbCheque = null;
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            switch(idTipoChTrT){
                case idTipoChequeTransferenciaT_CHEQUE:
                    tbCheque = (TbCheque)s.getNamedQuery("TbCheque.findByIdBancoNumChequeTipoChequeTransferencia")
                        .setLong("idBanco", idBanco)
                        .setString("numCheque", numCheque)
                        .uniqueResult();
                    break;
                case idTipoChequeTransferenciaT_TRANSFERENCIA:
                    if (idTipoRegimen == null) {
                        tbCheque = (TbCheque) s.getNamedQuery("TbCheque.findTransfByNumOper")
                                .setLong("idBanco", idBanco)
                                .setString("numOperacion", numOperacion)
                                .setDate("fechaOperacion", fechaOperacion)
                                .uniqueResult();
                    } else {//tiene idTipoRegimen
                        tbCheque = (TbCheque) s.getNamedQuery("TbCheque.findTransfByNumOperIdTipoRegimenT")
                                .setLong("idBanco", idBanco)
                                .setString("numOperacion", numOperacion)
                                .setDate("fechaOperacion", fechaOperacion)
                                .setString("idTipoRegimenT", idTipoRegimen)
                                .uniqueResult();
                    }
                    break;
            }            
            if(tbCheque != null){
                tO_ChequeTransferencia = new TO_ChequeTransferencia();
                tO_ChequeTransferencia.setIdCorrCheque(tbCheque.getIdCorrCheque());
                tO_ChequeTransferencia.setIdCorrBancoEmpresa(tbCheque.getTbBancoEmpresa().getIdCorrBancoEmpresa());
                tO_ChequeTransferencia.setCodigoCheque(tbCheque.getCodigoCheque());
                tO_ChequeTransferencia.setCodigoGenerado(tbCheque.getCodigoGenerado());
                tO_ChequeTransferencia.setMonto(tbCheque.getMonto());
                tO_ChequeTransferencia.setIdTipoChequeTransferencia(tbCheque.getIdTipoChtT());
                tO_ChequeTransferencia.setDniUsuarioRegistro(tbCheque.getIdUsuarioRegistro());
                tO_ChequeTransferencia.setFechaEmision(new Fecha(tbCheque.getFechaCheque()).getFecha());
                tO_ChequeTransferencia.setFechaRegistro(new Fecha(tbCheque.getFechaRegistro()).getFecha());
                tO_ChequeTransferencia.setNumCuentaBancoCtaCte(tbCheque.getNumeroCuentaCorriente());
                tO_ChequeTransferencia.setIdEstadoChequeT(tbCheque.getIdEstadoChequeT());
                tO_ChequeTransferencia.setDescEstadoChequeT(Parametro.getEstadoCheque(tbCheque.getIdEstadoChequeT()).getDescripcion());
            }
        }finally{
            Sesion.cerrarSession(s);
        }
        return tO_ChequeTransferencia;
    }
    @Override
    public TO_ChequeTransferencia buscarChequeTransferenciaCodigoGeneradoTO(String codigoGenerado) throws Exception{
        TO_ChequeTransferencia tO_ChequeTransferencia = null;
        TbCheque tbCheque;
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            tbCheque = (TbCheque)s.getNamedQuery("TbCheque.findByCodigoGenerado")
                    .setString("codigoGenerado", codigoGenerado)
                    .uniqueResult();
            if(tbCheque != null){
                TbUsuario usuario = servicioUsuario.getUsuario(tbCheque.getIdUsuarioRegistro());
                TbBancoEmpresa banco = tbCheque.getTbBancoEmpresa();
                BigDecimal montoRecaudado = administrarPagosLocal.getMontoRecaudadoDeCheque(s, tbCheque);
                tO_ChequeTransferencia = new TO_ChequeTransferencia();
                tO_ChequeTransferencia.setIdCorrCheque(tbCheque.getIdCorrCheque());
                tO_ChequeTransferencia.setIdCorrBancoEmpresa(banco.getIdCorrBancoEmpresa());
                tO_ChequeTransferencia.setDescBanco(banco.getDescripcion());
                tO_ChequeTransferencia.setCodigoCheque(tbCheque.getCodigoCheque());
                tO_ChequeTransferencia.setCodigoGenerado(tbCheque.getCodigoGenerado());
                tO_ChequeTransferencia.setMonto(tbCheque.getMonto());
                tO_ChequeTransferencia.setIdTipoChequeTransferencia(tbCheque.getIdTipoChtT());
                tO_ChequeTransferencia.setDescTipoChtT(Parametro.getTipoChequeTransferencia(tbCheque.getIdTipoChtT()).getDescripcion());
                tO_ChequeTransferencia.setDniUsuarioRegistro(tbCheque.getIdUsuarioRegistro());
                tO_ChequeTransferencia.setFechaEmision(new Fecha(tbCheque.getFechaCheque()).getFecha());
                tO_ChequeTransferencia.setFechaRegistro(new Fecha(tbCheque.getFechaRegistro()).getFecha());
                tO_ChequeTransferencia.setNumCuentaBancoCtaCte(tbCheque.getNumeroCuentaCorriente());
                tO_ChequeTransferencia.setDatosUsuarioRegistro(Funciones.getNombreCompletoApellidosNombre(usuario.getNombres(), usuario.getApellidoPaterno(), usuario.getApellidoMaterno()));
                tO_ChequeTransferencia.setMontoUtilizado(montoRecaudado);
                tO_ChequeTransferencia.setMontoDisponible(tbCheque.getMonto().subtract(montoRecaudado));
                tO_ChequeTransferencia.setNumOperacion(tbCheque.getNumOperacion());
                tO_ChequeTransferencia.setIdEstadoChequeT(tbCheque.getIdEstadoChequeT());
                tO_ChequeTransferencia.setDescEstadoChequeT(Parametro.getEstadoCheque(tbCheque.getIdEstadoChequeT()).getDescripcion());
            }
        }finally{
            Sesion.cerrarSession(s);
        }
        return tO_ChequeTransferencia;
    }
    
    @Override
    public synchronized String registrarChequeTransferencia(Parametro idTipoChTrT, DatosRegistroChequeTransferencia datosRegistroChequeTransferencia)throws Exception{
        Session s = null;
        String codigoGenerado = "";
        TbCheque tbCheque;
        TbBancoEmpresa tbBancoEmpresa;
        Transaction tx = null;
        try{
            s = Sesion.getSesionComercial();
            if(datosRegistroChequeTransferencia != null){
                tx = s.beginTransaction();
                tx.begin();
                tbBancoEmpresa = tbBancoEmpresaFacadeLocal.find(s, datosRegistroChequeTransferencia.getIdBanco());
                if(tbBancoEmpresa == null){throw new ExceptionComercial("BANCO CON C&Oacute;DIGO "+datosRegistroChequeTransferencia.getIdBanco()+" NO ENCONTRADO");}
                tbCheque = new TbCheque();
                Long idCorrCheque = Long.parseLong(s.createSQLQuery("SELECT nextval('se_corr_cheque')").uniqueResult().toString());
                tbCheque.setIdCorrCheque(idCorrCheque);
                switch (idTipoChTrT) {
                    case idTipoChequeTransferenciaT_CHEQUE:
                        codigoGenerado = "CH"+idCorrCheque;
                        tbCheque.setCodigoCheque(datosRegistroChequeTransferencia.getNumCheque());
                        break;
                    case idTipoChequeTransferenciaT_TRANSFERENCIA:
                        codigoGenerado = "TR"+idCorrCheque;
                        tbCheque.setCodigoCheque("ES TRANSFERENCIA");
                        tbCheque.setNumeroCuentaCorriente(datosRegistroChequeTransferencia.getNumCuentaBancoCtaCte());
                        tbCheque.setNumOperacion(datosRegistroChequeTransferencia.getNumOperacion());
                        tbCheque.setNroDocumento(datosRegistroChequeTransferencia.getNumDocumento());
                        tbCheque.setIdTipoRegimenT(!"".equals(datosRegistroChequeTransferencia.getIdTipoRegimenT()) ? datosRegistroChequeTransferencia.getIdTipoRegimenT() : null);
                        tbCheque.setNroExpediente(!"".equals(datosRegistroChequeTransferencia.getNumExpediente()) ? datosRegistroChequeTransferencia.getNumExpediente() : null);
                        tbCheque.setFlagRetencionJudicial(datosRegistroChequeTransferencia.getFlagJudicial());
                        if(datosRegistroChequeTransferencia.getCuentaContable() == null){//NO ES RETENCION
                            TbBancoEmpresaCuentaCorriente tbBancoEmpresaCuentaCorriente = (TbBancoEmpresaCuentaCorriente)s.getNamedQuery("TbBancoEmpresaCuentaCorriente.findByIdCorrBancoEmpresaCuentaCorriente").setLong("idCorrBancoEmpresaCuentaCorriente", datosRegistroChequeTransferencia.getIdCorrBancoEmpresaCTACTE()).uniqueResult();
                            if(tbBancoEmpresaCuentaCorriente ==null) throw new ExceptionComercial("NO SE ENCONTRÓ CUENTA CONTABLE PARA EL NÚMERO DE CUENTA CORRIENTE BANCARIA SELECCIONADA");                            
                            tbCheque.setCuentaContable(tbBancoEmpresaCuentaCorriente.getCuentaContableBancos());
                        }else tbCheque.setCuentaContable(datosRegistroChequeTransferencia.getCuentaContable());                                                
                        break;
                }
                tbCheque.setCodigoGenerado(codigoGenerado);
                tbCheque.setIdTipoChtT(datosRegistroChequeTransferencia.getIdTipoChequeTransferencia());
                tbCheque.setIdUsuarioRegistro(this.servicioUsuario.getDniUsuario());
                tbCheque.setMonto(datosRegistroChequeTransferencia.getMontoChequeTransferencia());
                tbCheque.setFechaRegistro(new Fecha().getDate());
                tbCheque.setFechaCheque(new Fecha(datosRegistroChequeTransferencia.getFechaEmision()).getDate());                
                tbCheque.setTbBancoEmpresa(tbBancoEmpresa);
                tbCheque.setObservaciones(datosRegistroChequeTransferencia.getObservaciones());
                tbCheque.setIdEstadoChequeT(Parametro.IdEstadoCheque_ACTIVO.getShort());
                s.save(tbCheque);
                s.flush();
                tx.commit();
            }
        }catch(ExceptionComercial e){
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
        return codigoGenerado;
    }
    
    @Override
    public List<TO_ChequeTransferencia> buscarChequesTransferencias(Integer opcion, String codGenerado, String idTipoChtT, Long idCorrBanco, Date fecRegistro, String dniRecaudador)throws Exception{
        Session s = null;
        List<TO_ChequeTransferencia> lista = null;
        TO_ChequeTransferencia toCheque;
        try{
            s = Sesion.getSesionComercial();
            switch(opcion){
                case 1:
                    lista = new ArrayList<TO_ChequeTransferencia>();
                    toCheque = buscarChequeTransferenciaCodigoGeneradoTO(codGenerado);
                    if(toCheque != null)lista.add(toCheque);
                    break;
                case 2:
                    lista = tbChequeFacadeLocal.buscarChequesTransferencias(s, idTipoChtT, idCorrBanco, fecRegistro, dniRecaudador);
                    break;
            }
        }catch(ExceptionComercial e){
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TO_GestionCobranzaTotales> gestionCobranzaTotales(Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCiclo, Integer numZona, String idSituacionConaguaT, String idClaseCategoriaT, String idModoConvenioT, BigDecimal deudaMinima, boolean recibosVencidos) throws Exception{
        Session s = null;
        List<TO_GestionCobranzaTotales> lista = null;        
        try {
            s = Sesion.getSesionComercial();
            // select*from sp_cob_gestion_cobranza_total(1,1,-1,0,'-1','-1','1',true);
            lista = s.createSQLQuery("select*from sp_cob_gestion_cobranza_totales(?,?,?,?,?,?,?,?,?,?,?)")
                    .setInteger(0, idProvincia)
                    .setInteger(1, idDistrito)
                    .setInteger(2, idSector)
                    .setInteger(3, idCiclo)
                    .setInteger(4, numZona)
                    .setString(5, idSituacionConaguaT)
                    .setString(6, idClaseCategoriaT)
                    .setString(7, idModoConvenioT)
                    .setBigDecimal(8, deudaMinima)
                    .setString(9, servicioUsuario.getDniUsuario())
                    .setBoolean(10, recibosVencidos)
                    .setResultTransformer(Transformers.aliasToBean(TO_GestionCobranzaTotales.class))
                    .list();
            if(lista == null || lista.isEmpty()){
                throw new ExceptionComercial("SIN RESULTADOS");
            }
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TO_GestionCobranzaDetalle> gestionCobranzaDetalle(Integer idProvincia, Integer idDistrito, Integer idCategoria, Integer idSector, Integer numCaso, Boolean flagTotalizado, Boolean  flagArchivo, String cadenaSuministro, boolean recibosVencidos) throws Exception{
        Session s = null;
        List<TO_GestionCobranzaDetalle> lista = null;
        try {
            s = Sesion.getSesionComercial();
            System.out.print(idProvincia + " - " + idDistrito + " - "+ idCategoria + " - " + idSector + " - " + numCaso);
            System.out.print(flagTotalizado + " - " + flagArchivo + " - "+ cadenaSuministro);            
            lista = s.createSQLQuery("select*from sp_cob_gestion_cobranza_detalle(?,?,?,?,?,?,?,?,?,?,?)")                    
                    .setInteger(0, idProvincia == null ? -1:idProvincia) // SE ENVIA -1 CUANDO SE VA A CARGAR DE ARCHIVO
                    .setInteger(1, idDistrito == null ? -1:idDistrito)
                    .setInteger(2, idCategoria == null ? -1:idCategoria)
                    .setInteger(3, idSector == null ? -1:idSector)
                    .setInteger(4, numCaso == null ? -1:numCaso)
                    .setBoolean(5, flagTotalizado == null ? false:flagTotalizado)
                    .setBoolean(6, flagArchivo)
                    .setString(7, cadenaSuministro) // para lista de suministros al guardar, lista suministros de archivo
                    .setString(8, servicioUsuario.getDniUsuario())
                    .setLong(9, -1)// idGestionCobranza
                    .setBoolean(10, recibosVencidos)
                    .setResultTransformer(Transformers.aliasToBean(TO_GestionCobranzaDetalle.class))
                    .list();
            if(lista == null || lista.isEmpty()){
                throw new ExceptionComercial("SIN RESULTADOS");
            }
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public BigInteger gestionCobranzaDetalleGuardar(String idTipoGestionCobranzaT, Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCiclo, Integer numZona, String idSituacionConaguaT, String idClaseCategoriaT, String idModoConvenioT, BigDecimal deudaMinima, Integer idProvinciaDet, Integer idDistritoDet, Integer idCategoriaDet, Integer idSectorDet, Integer numCaso, String desCaso, Boolean flagTotalizado, Boolean flagArchivo, String nombreArchivo, String cadenaSuministro, boolean recibosVencidos) throws Exception{
        Session s = null;
        BigInteger idGestionCobranza = null;
        try {
            s = Sesion.getSesionComercial();
//            System.out.print(servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado() + " - "+ idTipoGestionCobranzaT + " - " + idProvincia + " - " + idDistrito);
//            System.out.print(idSector + " - " + idCiclo + " - "+ numZona + " - " + idSituacionConaguaT + " - " + idClaseCategoriaT);
//            System.out.print(idModoConvenioT + " - " + deudaMinima + " - "+ idProvinciaDet + " - " + idDistritoDet + " - " + idCategoriaDet);
//            System.out.print(idSectorDet + " - " + numCaso + " - "+ desCaso + " - " + flagTotalizado + " - " + flagArchivo);
//            System.out.print(nombreArchivo + " - " + cadenaSuministro);
            idGestionCobranza = (BigInteger) s.createSQLQuery("select*from sp_cob_gestion_cobranza_detalle_guardar(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)")
                    .setString(0, servicioUsuario.getDniUsuario())
                    .setString(1, servicioUsuario.getUsuarioLogueado())
                    .setString(2, idTipoGestionCobranzaT)
                    .setInteger(3, idProvincia == null ? -1: idProvincia)
                    .setInteger(4, idDistrito == null ? -1: idDistrito)
                    .setInteger(5, idSector == null ? -1: idSector)
                    .setInteger(6, idCiclo == null ? -1: idCiclo)
                    .setInteger(7, numZona == null ? -1: numZona)
                    .setString(8, idSituacionConaguaT)
                    .setString(9, idClaseCategoriaT)
                    .setString(10, idModoConvenioT)
                    .setBigDecimal(11, deudaMinima)
                    .setInteger(12, idProvinciaDet == null ? -1: idProvinciaDet)
                    .setInteger(13, idDistritoDet == null ? -1: idDistritoDet)
                    .setInteger(14, idCategoriaDet == null ? -1: idCategoriaDet)
                    .setInteger(15, idSectorDet == null ? -1: idSectorDet)
                    .setInteger(16, numCaso == null ? -1: numCaso)
                    .setString(17, desCaso)
                    .setBoolean(18, flagTotalizado == null ? false: flagTotalizado)
                    .setBoolean(19, flagArchivo)
                    .setString(20, nombreArchivo.length() > 0 ? nombreArchivo:null)
                    .setString(21, cadenaSuministro) // se envia los suministros de la tabla detalle
                    .setBoolean(22, recibosVencidos)
                    .uniqueResult();
            
            if(idGestionCobranza == null){
                throw new ExceptionComercial("SIN RESULTADOS");
            }
        } finally{
            Sesion.cerrarSession(s);
        }
        return idGestionCobranza;
    }
    
    @Override
    public List<TO_GestionCobranzaSeguimiento> gestionCobranzaSeguimiento(Long idGestionCobranza, boolean recibosVencidos) throws Exception{
//    public TO_GestionCobranzaMonitoreo gestionCobranzaSeguimiento(Long idGestionCobranza) throws Exception{
        Session s = null;
//        TO_GestionCobranzaMonitoreo to_GestionCobranzaMonitoreo = new TO_GestionCobranzaMonitoreo();
        List<TO_GestionCobranzaSeguimiento> lista = null;
        TbGestionCobranza tbGestionCobranza = null;
        try {
            s = Sesion.getSesionComercial();            
            lista = s.createSQLQuery("select*from sp_cob_gestion_cobranza_seguimiento(?,?)")                    
                    .setLong(0, idGestionCobranza)
                    .setBoolean(1, recibosVencidos)
                    .setResultTransformer(Transformers.aliasToBean(TO_GestionCobranzaSeguimiento.class))
                    .list();
            if(lista == null || lista.isEmpty()){
                throw new ExceptionComercial("SIN RESULTADOS");
            }
            
//            tbGestionCobranza = (TbGestionCobranza)s.get(TbGestionCobranza.class, idGestionCobranza);
//            to_GestionCobranzaMonitoreo.setTo_GestionCobranzaSeguimientoLista(lista);
//            to_GestionCobranzaMonitoreo.setTbGestionCobranza(tbGestionCobranza);
        } finally{
            Sesion.cerrarSession(s);
        }
//        return to_GestionCobranzaMonitoreo;
        return lista;
    }
    
    @Override
    public List<TO_GestionCobranza> gestionCobranzaBuscar(Integer tipoBusqueda, Integer idProvincia, Integer idDistrito, String fechaInicio, String fechaFin, String nombreArchivo) throws Exception{
        Session s = null;
        List<TO_GestionCobranza> lista = null;        
        try {
            s = Sesion.getSesionComercial();        
            lista = s.createSQLQuery("select*from sp_cob_gestion_cobranza_buscar(?,?,?,?,?,?)")                    
                    .setInteger(0, tipoBusqueda)
                    .setInteger(1, idProvincia==null ? -1:idProvincia)
                    .setInteger(2, idDistrito==null ? -1:idDistrito)
                    .setString(3, fechaInicio)
                    .setString(4, fechaFin)
                    .setString(5, nombreArchivo)
                    .setResultTransformer(Transformers.aliasToBean(TO_GestionCobranza.class))
                    .list();
            if(lista == null || lista.isEmpty()){
                throw new ExceptionComercial("SIN RESULTADOS");
            }

        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<me_TableBeanBinding_Previo_Suministros_Reapertura> getListaSuministrosAlDiaParaReaperturas(int idProvincia, int idDistrito, String fechaPago) throws Exception {
        List<me_TableBeanBinding_Previo_Suministros_Reapertura> lista = null;
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("me_TableBeanBinding_Previo_Suministros_Reapertura.getPrevioSuministrosAlDiaParaReaperturas")
                    .setInteger(0, idProvincia)
                    .setInteger(1, idDistrito)
                    .setString(2, fechaPago)
                    .list();
        }finally{
            Sesion.cerrarSession(s);
        }
        
        return lista;
    }
}
