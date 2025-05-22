/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.business;

import cas.dao.BeanBindingCASDAOLocal;
import comercial.entity.TbTipoObservacion;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;
import pojo.CAS_TableBeanBinding_AccionesBySistemaFechaRegistro;
import pojo.CAS_TableBeanBinding_CargaTrabajoGenerada;
import pojo.DetalleSeguimientoCargaTrabajo;
import pojo.TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion;
import pojo.TableBeanBinding_SuministroImpedimento;
import pojo.cas_TableBeanBinding_BuscarAccionesConImpedimento;
import to.TO_CargaTrabajo;
import to.TO_DetalleResumenCargaTrabajo;
import to.TO_SeguimientoCargaTrabajo;
/**
 *
 * @author JACOSTA
 */
public class BeanBindingCASBusiness implements BeanBindingCASBusinessLocal{

    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado(Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro,int pagActual, int pagTamanno) throws Exception{
        Session s = null;
        List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado(s,numInscripcion, codTipoAccion, codSistema, fechaRegistro, pagActual, pagTamanno);
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion(Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro) throws Exception{
        Session s = null;
        List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion(s,numInscripcion, codTipoAccion, codSistema, fechaRegistro);
        }finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionForAnular(Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro) throws Exception{
        Session s = null;
        List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionForAnular(s,numInscripcion, codTipoAccion, codSistema, fechaRegistro);
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesForAprobar(String fechaInicio,String fechaFin) throws Exception{
        Session s = null;
        List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.getListaAccionesForAprobar(s,fechaInicio, fechaFin);
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistro(int sistema,String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        Session s = null;
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.getListaAccionesBySistemaFechaRegistro(s,sistema, fechaRegistro, idProvincia, idDistrito, idCiclo, idTipoService);
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroPaginado(int sistema,String fechaRegistro,int pagActual, int pagTamanno) throws Exception{
        Session s = null;
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.getListaAccionesBySistemaFechaRegistroPaginado(s,sistema, fechaRegistro, pagActual, pagTamanno);
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajo(int sistema,String fechaRegistro) throws Exception{
        Session s = null;
        List<CAS_TableBeanBinding_CargaTrabajoGenerada> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.generarCargaTrabajo(s,sistema, fechaRegistro);
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public TO_CargaTrabajo getCargaTrabajoBySistemaFechaRegistroAccion(int sistema,String fechaRegistro,int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        Session s = null;
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista;
        TO_CargaTrabajo carga = null;
        try {
            s = Sesion.getSesionComercial();
            if(codTipoAccion>-1){
                lista = this.beanBindingCASDAOLocal.getListaAccionesBySistemaFechaRegistroAccion(s,sistema, fechaRegistro, codTipoAccion, idProvincia, idDistrito, idCiclo, idTipoService);
            }else{
                lista = this.beanBindingCASDAOLocal.getListaAccionesBySistemaFechaRegistro(s, sistema, fechaRegistro, idProvincia, idDistrito, idCiclo, idTipoService);
            }            
            if(lista != null && !lista.isEmpty()){
                carga = new TO_CargaTrabajo();
                carga.setListaAcciones(lista);
                carga.setToResumenCargaTrabajo(generarResumenCargaTrabajo(lista));
            }            
        } finally{
            Sesion.cerrarSession(s);
        }
        return carga;
    }
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccionPaginado(int sistema,String fechaRegistro,int codTipoAccion,int pagActual, int pagTamanno) throws Exception{
        Session s = null;
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.getListaAccionesBySistemaFechaRegistroAccionPaginado(s,sistema, fechaRegistro, codTipoAccion, pagActual, pagTamanno);
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajoByAccion(int sistema,String fechaRegistro,int codTipoAccion) throws Exception{
        Session s = null;
        List<CAS_TableBeanBinding_CargaTrabajoGenerada> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.generarCargaTrabajoByAccion(s,sistema, fechaRegistro, codTipoAccion);
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByNumSuministro(Long numInscripcion) throws Exception{
        Session s = null;
        List<TableBeanBinding_SuministroImpedimento> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.getListaSuministrosConImpedimentosByNumSuministro(s, numInscripcion);
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(int idProvincia, int idDistrito, int idCiclo, String codImpedimento) throws Exception{
        Session s = null;
        List<TableBeanBinding_SuministroImpedimento> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(s, idProvincia, idDistrito, idCiclo, codImpedimento);
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<TbTipoObservacion> getListaImpedimentosPermanentes() throws Exception{
        Session s = null;
        List<TbTipoObservacion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TbTipoObservacion.findByFlagImpedimentoTipiImpedimento").setBoolean("flagImpedimento", Boolean.TRUE).setString("tipoImpedimento", Parametro.idTipoObservaciobImpedimento_IMPEDIMENTO_PERMANENTE.getVal()).list();
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TbTipoObservacion> getListaImpedimentosTemporales() throws Exception {
        Session s = null;
        List<TbTipoObservacion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TbTipoObservacion.findByFlagImpedimentoTipiImpedimento").setBoolean("flagImpedimento", Boolean.TRUE).setString("tipoImpedimento", Parametro.idTipoObservaciobImpedimento_IMPEDIMENTO_TEMPORAL.getVal()).list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroNumSuministro(Long numInscripcion) throws Exception{
        Session s = null;
        List<cas_TableBeanBinding_BuscarAccionesConImpedimento> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("cas_TableBeanBinding_BuscarAccionesConImpedimento.getAccionesConImpedimentoSuministroNumSuministro")
                    .setLong(0, numInscripcion).list();
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroTipoDocumento(String tipoDocumento, String numeroDocumento) throws Exception{
        Session s = null;
        List<cas_TableBeanBinding_BuscarAccionesConImpedimento> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("cas_TableBeanBinding_BuscarAccionesConImpedimento.getAccionesConImpedimentoSuministroTipoDocumento")
                    .setString(0, tipoDocumento).setString(1, numeroDocumento).list();
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroNombreTitular(String nombreTitular) throws Exception{
        Session s = null;
        List<cas_TableBeanBinding_BuscarAccionesConImpedimento> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("cas_TableBeanBinding_BuscarAccionesConImpedimento.getAccionesConImpedimentoSuministroNombreTitular")
                    .setString(0, nombreTitular).list();
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TO_SeguimientoCargaTrabajo> obtenerSeguimientoCargaTrabajo(Integer idProvincia, Integer idDistrito, Integer idAreaT, Integer idTipoAccion, Date fecha)throws Exception{
        Session s = null;
        List<TO_SeguimientoCargaTrabajo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.createSQLQuery("select * from sp_cas_getresultadosseguimientoacciones(?,?,?,?,?)")                    
                    .setInteger(0, idProvincia)
                    .setInteger(1, idDistrito)
                    .setInteger(2, idAreaT)
                    .setParameter(3, idTipoAccion, StandardBasicTypes.INTEGER)
                    .setDate(4, fecha)
                    .setResultTransformer(Transformers.aliasToBean(TO_SeguimientoCargaTrabajo.class))
                    .list();
            if(lista.isEmpty()){
                throw new ExceptionComercial("NO HAY ACCIONES GENERADAS CON LOS PAR&Aacute;METROS INDICADOS");
            }
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<DetalleSeguimientoCargaTrabajo> detallarSeguimientoCargaTrabajo(Integer idProvincia, Integer idDistrito, Integer idCiclo, Integer idAreaT, Integer idTipoAccion, Date fecha, Integer idFiltroSeguimiento)throws Exception{
        Session s = null;
        List<DetalleSeguimientoCargaTrabajo> lista = null;
        Boolean flagEjecutadas = null, flagReportadas = null, flagEnviadas = null, flagAnuladas = null;
        switch(idFiltroSeguimiento){
            case 3: flagEjecutadas = true; break; case 4: flagEjecutadas = false; break;
            case 5: flagReportadas = true; break; case 6: flagReportadas = false; break;
            case 7: flagEnviadas = true; break; case 8: flagEnviadas = false; break;
            case 9: flagAnuladas = true; break; case 10: flagAnuladas = false; break;
        }
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("DetalleSeguimientoCargaTrabajo.getDetallesSegCargaTrabajo")
                    .setInteger(0, idProvincia)
                    .setInteger(1, idDistrito)
                    .setInteger(2, idCiclo)
                    .setInteger(3, idAreaT)
                    .setParameter(4, idTipoAccion, StandardBasicTypes.INTEGER)
                    .setDate(5, fecha)
                    .setParameter(6, flagEjecutadas, StandardBasicTypes.BOOLEAN)
                    .setParameter(7, flagReportadas, StandardBasicTypes.BOOLEAN)
                    .setParameter(8, flagEnviadas, StandardBasicTypes.BOOLEAN)
                    .setParameter(9, flagAnuladas, StandardBasicTypes.BOOLEAN)
                    .list();
        } finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public TO_CargaTrabajo getCargaTrabajoBySistemaFechaRegistroAccionNoEnviadas(int sistema,String fechaRegistro,int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        Session s = null;
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista;
        TO_CargaTrabajo carga = null;
        try {
            s = Sesion.getSesionComercial();
            if(codTipoAccion>-1){
                lista = this.beanBindingCASDAOLocal.getListaAccionesBySistemaFechaRegistroAccionNoEnviadas(s,sistema, fechaRegistro, codTipoAccion, idProvincia, idDistrito, idCiclo, idTipoService);
            }else{
                lista = this.beanBindingCASDAOLocal.getListaAccionesBySistemaFechaRegistroNoEnviadas(s, sistema, fechaRegistro, idProvincia, idDistrito, idCiclo, idTipoService);
            }            
            if (lista != null && !lista.isEmpty()) {
                Integer cantidadAcciones503 = 0;
                Integer cantidadAcciones703 = 0;
                Integer cantidadAcciones507 = 0;
                Integer cantidadAcciones508 = 0;
                Integer cantidadAcciones512 = 0;
                Integer cantidadAcciones513 = 0;
                Integer cantidadAccionesOtras = 0;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro accion : lista) {
                    if (accion.getCodTipoAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt()) {
                        cantidadAcciones503++;
                    } else if (accion.getCodTipoAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt()) {
                        cantidadAcciones703++;
                    } else if (accion.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt()) {
                        cantidadAcciones507++;
                    } else if (accion.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                        cantidadAcciones508++;
                    } else if (accion.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionAguaVMA.getInt()) {
                        cantidadAcciones512++;
                    } else if (accion.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesagueVMA.getInt()) {
                        cantidadAcciones513++;
                    } else {
                        cantidadAccionesOtras++;
                    }
                }
                System.out.println("cantidadAcciones503 = " + cantidadAcciones503 + " cantidadAcciones703 = " + cantidadAcciones703 + " cantidadAcciones507 = " + cantidadAcciones507 + " cantidadAcciones508 = " + cantidadAcciones508 + " cantidadAccionesOtras = " + cantidadAccionesOtras);
                
                if ((cantidadAcciones503 + cantidadAcciones703) > 0 && ((cantidadAcciones507 + cantidadAcciones508 + cantidadAccionesOtras) > 0 || (cantidadAcciones512 + cantidadAcciones513 + cantidadAccionesOtras) > 0)) {
                    if (cantidadAcciones503 > 0 && cantidadAcciones703 > 0) {
                        throw new ExceptionComercial("SE ENCONTRARON " + cantidadAcciones503 + " ACCIONES CON CODIGO 503 Y " + cantidadAcciones703 + " ACCIONES CON CODIGO 703, ESTAS DEBEN GENERARSE EN UNA CARGA DE TRABAJO APARTE");
                    } else if (cantidadAcciones503 > 0) {
                        throw new ExceptionComercial("SE ENCONTRARON " + cantidadAcciones503 + " ACCIONES CON CODIGO 503 " + ", ESTAS DEBEN GENERARSE EN UNA CARGA DE TRABAJO APARTE");
                    } else {
                        throw new ExceptionComercial("SE ENCONTRARON " + cantidadAcciones703 + " ACCIONES CON CODIGO 703, ESTAS DEBEN GENERARSE EN UNA CARGA DE TRABAJO APARTE");
                    }
                } else if ((cantidadAcciones507 + cantidadAcciones508) > 0 && (cantidadAcciones503 + cantidadAcciones703 + cantidadAccionesOtras) > 0) {
                    if (cantidadAcciones507 > 0 && cantidadAcciones508 > 0) {
                        throw new ExceptionComercial("SE ENCONTRARON " + cantidadAcciones507 + " ACCIONES CON CODIGO 507 Y " + cantidadAcciones508 + " ACCIONES CON CODIGO 508, ESTAS DEBEN GENERARSE EN UNA CARGA DE TRABAJO APARTE");
                    } else if (cantidadAcciones507 > 0) {
                        throw new ExceptionComercial("SE ENCONTRARON " + cantidadAcciones507 + " ACCIONES CON CODIGO 507 " + ", ESTAS DEBEN GENERARSE EN UNA CARGA DE TRABAJO APARTE");
                    } else {
                        throw new ExceptionComercial("SE ENCONTRARON " + cantidadAcciones508 + " ACCIONES CON CODIGO 508, ESTAS DEBEN GENERARSE EN UNA CARGA DE TRABAJO APARTE");
                    }
                } else if ((cantidadAcciones512 + cantidadAcciones513) > 0 && (cantidadAcciones503 + cantidadAcciones703 + cantidadAccionesOtras) > 0) {
                    if (cantidadAcciones512 > 0 && cantidadAcciones513 > 0) {
                        throw new ExceptionComercial("SE ENCONTRARON " + cantidadAcciones512 + " ACCIONES CON CODIGO 512 Y " + cantidadAcciones513 + " ACCIONES CON CODIGO 513, ESTAS DEBEN GENERARSE EN UNA CARGA DE TRABAJO APARTE");
                    } else if (cantidadAcciones512 > 0) {
                        throw new ExceptionComercial("SE ENCONTRARON " + cantidadAcciones512 + " ACCIONES CON CODIGO 512 " + ", ESTAS DEBEN GENERARSE EN UNA CARGA DE TRABAJO APARTE");
                    } else {
                        throw new ExceptionComercial("SE ENCONTRARON " + cantidadAcciones513 + " ACCIONES CON CODIGO 513, ESTAS DEBEN GENERARSE EN UNA CARGA DE TRABAJO APARTE");
                    }
                } else {
                    carga = new TO_CargaTrabajo();
                    carga.setListaAcciones(lista);
                    carga.setToResumenCargaTrabajo(generarResumenCargaTrabajo(lista));
                }

            }           
        } finally{
            Sesion.cerrarSession(s);
        }
        return carga;
    }
    
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroNoEnviadas(int sistema,String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        Session s = null;
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.getListaAccionesBySistemaFechaRegistroNoEnviadas(s, sistema, fechaRegistro, idProvincia, idDistrito, idCiclo, idTipoService);
        }finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaDetalleAccionesEnviar(String idAccionesEnviar) throws Exception {
        Session s = null;
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> lista;
        try {
            s = Sesion.getSesionComercial();
            lista = this.beanBindingCASDAOLocal.getListaDetalleAccionesEnviar(s,idAccionesEnviar);
        }finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    private List<TO_DetalleResumenCargaTrabajo> generarResumenCargaTrabajo(List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> listaCarga){
        List<TO_DetalleResumenCargaTrabajo> lista = new ArrayList<TO_DetalleResumenCargaTrabajo>();
        lista.add(new TO_DetalleResumenCargaTrabajo("ACCIONES PARA INCLUIR EN CARGA", 0, "ACCIONES NO ENVIADAS"));
        for(CAS_TableBeanBinding_AccionesBySistemaFechaRegistro ocurrencia:listaCarga){
            int idx = lista.indexOf(new TO_DetalleResumenCargaTrabajo(ocurrencia.getIdUsuarioEnvio()));
            TO_DetalleResumenCargaTrabajo drct;
            if(idx > -1){
                lista.get(idx).setCantAcciones(lista.get(idx).getCantAcciones()+1);
            }else{
                drct = new TO_DetalleResumenCargaTrabajo();
                drct.setIdUsuario(ocurrencia.getIdUsuarioEnvio());
                drct.setNombreUsuario(ocurrencia.getUsuarioEnvio());
                drct.setCantAcciones(1);
                drct.setDescEstado("ACCIONES ENVIADAS");
                lista.add(drct);
            }
        }
        if(lista.size() == 1)lista.add(new TO_DetalleResumenCargaTrabajo("ACCIONES INCLU&Iacute;DAS EN CARGA", 0, "ACCIONES ENVIADAS"));
        lista.add(new TO_DetalleResumenCargaTrabajo("TOTAL ACCIONES GENERADAS", listaCarga.size(), "TOTAL ACCIONES"));
        return lista;
    }
    
    //**************************************************************************
    public BeanBindingCASDAOLocal getBeanBindingCASDAOLocal() {
        return beanBindingCASDAOLocal;
    }

    public void setBeanBindingCASDAOLocal(BeanBindingCASDAOLocal beanBindingCASDAOLocal) {
        this.beanBindingCASDAOLocal = beanBindingCASDAOLocal;
    }    
    
    private BeanBindingCASDAOLocal beanBindingCASDAOLocal;
}
