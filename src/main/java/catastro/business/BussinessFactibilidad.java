/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.business;

import catastro.dao.AdministrarFactibilidadDAOLocal;
import catastro.dao.AdministrarPredioDAOLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadDatosTecnicos;
import comercial.entity.TbFactibilidadMat;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbMaterialConexion;
import comercial.entity.TbNota;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbProyectoConexiones;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioTipoUso;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarFactibilidad;
import exceptions.ExceptionAdministrarPredio;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import helper.Funciones;
import helper.Utiles_Convert_Entidad_TO;
import helperWeb.NombreTabla;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import mac.dao.AdministrarSolicitudesDAOLocal;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pojo.FactibilidadNuevoServicio;
import pojo.ObjetoRegistrarFactibilidad;
import pojo.ca_TableBeanBinding_BuscarSolicitud_Fact;
import pojo.ca_TableBeanBinding_materiales_Fact;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioDescObjetoTipo;
import servicio.ServicioListas;
import to.TO_FactibilidadPredio;
import to.TO_FactibilidadUnidUso;
import to.TO_PresupuestoFactibilidadCalculado;
import to.TO_SuministroHeader;
import to.TO_TableBeanBinding_FactibilidadOficioRpta;

/**
 *
 * @author kelly
 */
@Service
public class BussinessFactibilidad implements BussinessFactibilidadLocal {

    private AdministrarFactibilidadDAOLocal administrarFactibilidadDAOLocal;
    private AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioDescObjetoTipo servicioDescObjetoTipo;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private AdministrarPredioDAOLocal administrarPredioDAOLocal;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;

    public AdministrarFactibilidadDAOLocal getAdministrarFactibilidadDAOLocal() {
        return administrarFactibilidadDAOLocal;
    }

    public void setAdministrarFactibilidadDAOLocal(AdministrarFactibilidadDAOLocal administrarFactibilidadDAOLocal) {
        this.administrarFactibilidadDAOLocal = administrarFactibilidadDAOLocal;
    }

    public AdministrarSolicitudesDAOLocal getAdministrarSolicitudesDAOLocal() {
        return administrarSolicitudesDAOLocal;
    }

    public void setAdministrarSolicitudesDAOLocal(AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal) {
        this.administrarSolicitudesDAOLocal = administrarSolicitudesDAOLocal;
    }

    /**
     * ***************************************************************
     */
    public void evaluarDatosFactibilidad(Boolean resFactAgua, Boolean resFactDesague, TbFactibilidad factibilidad, List<TbFactibilidadMat> factibilidadMat, List<TbFactibilidadUu> list) {
        if (resFactAgua != null) {
            if (resFactAgua.booleanValue()) {
                factibilidad.setIdCoaguaEstadoT(Parametro.IdEstadoConexionT_FACTIBLE.toString()); /* estado factible */
            } else {
                if (!resFactAgua.booleanValue()) {
                    factibilidad.setCoaguaResultadoFactibilidad(false);
                    if ((factibilidad.getIdCoaguaEstadoT()).equals(Parametro.IdEstadoConexionT_POTENCIAL.toString())) {
                        factibilidad.setCoaguaLongitud(null);
                        factibilidad.setCoaguaLongitudSolicitante(null);
                        factibilidad.setCoaguaProfundidad(null);
                        factibilidad.setIdCoaguaDiametroT(null);
                        factibilidad.setIdCoaguaTipoTerrenoT(null);
                    }
                }
            }
        } else {
            factibilidad.setCoaguaResultadoFactibilidad(false);
            factibilidad.setCoaguaLongitud(null);
            factibilidad.setCoaguaLongitudSolicitante(null);
            factibilidad.setCoaguaProfundidad(null);
            factibilidad.setIdCoaguaDiametroT(null);
            factibilidad.setIdCoaguaEstadoT(null);
            factibilidad.setIdCoaguaTipoTerrenoT(null);
            factibilidad.setContinuidadServicio(null);
            factibilidad.setCoaguaPresionAgua(null);
        }
        if (resFactDesague != null) {
            if (resFactDesague.booleanValue()) {
                factibilidad.setIdCodesaEstadoT(Parametro.IdEstadoConexionT_FACTIBLE.toString()); /* estado factible */
            } else {
                if (!resFactDesague.booleanValue()) {
                    factibilidad.setCodesaResultadoFactibilidad(false);
                    if ((factibilidad.getIdCodesaEstadoT()).equals(Parametro.IdEstadoConexionT_POTENCIAL.toString())) {
                        factibilidad.setCodesaLongitud(null);
                        factibilidad.setCodesaLongitudSolicitante(null);
                        factibilidad.setCodesaProfundidad(null);
                        factibilidad.setIdCodesaDiametroT(null);
                        factibilidad.setIdCodesaTipoTerrenoT(null);
                    }
                }
            }
        } else {
            factibilidad.setCodesaResultadoFactibilidad(false);
            factibilidad.setCodesaLongitud(null);
            factibilidad.setCodesaLongitudSolicitante(null);
            factibilidad.setCodesaProfundidad(null);
            factibilidad.setIdCodesaDiametroT(null);
            factibilidad.setIdCodesaEstadoT(null);
            factibilidad.setIdCodesaTipoTerrenoT(null);
        }

    }

    @Override
    public boolean registrarFactibilidad(long numSolicitud, boolean chkNoSolicitado, ObjetoRegistrarFactibilidad objetoRegistrarFactibilidad) throws NullPointerException, IllegalArgumentException, Exception {
        TbFactibilidad tbFactibilidad = objetoRegistrarFactibilidad.getTbFactibilidad();
        List<TbFactibilidadMat> listFactMat = objetoRegistrarFactibilidad.getListMateriales();
        List<TbFactibilidadUu> listFactUnidUso = objetoRegistrarFactibilidad.getListUnidUso();
        short tipoFactibilidad = 0;
        if (tbFactibilidad == null) {
            throw new ExceptionAdministrarFactibilidad("FACTIBILIDAD NULA");
        }
        if (listFactMat == null) {
            throw new ExceptionAdministrarFactibilidad("MATERIALES DE LA FACTIBILIDAD NULA");
        }
        if (listFactUnidUso == null) {
            throw new ExceptionAdministrarFactibilidad("UNIDADES DE USO DE LA FACTIBILIDAD NULA");
        }
        Session s = null;
        boolean registro = false;
        try {
            s = Sesion.getSesionComercial();
            TbFactibilidad tmpFactibilidad = administrarFactibilidadDAOLocal.buscarFactibilidadxSolicitud(s, numSolicitud);
            if (tmpFactibilidad != null) {
                throw new ExceptionAdministrarFactibilidad("LA SOLICITUD " + numSolicitud + " YA CUENTA CON FACTIBILIDAD N&Uacute;MERO " + tmpFactibilidad.getNumFactibilidad());
            }
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            if (tbSolicitudServicio == null) {
                throw new ExceptionAdministrarFactibilidad("NO SE ENCONTR&Oacute; SOLICITUD DE SERVICIO " + numSolicitud);
            }
            List<TbSolicitudServiciosSolicitados> listServSol = administrarSolicitudesDAOLocal.buscarSolicitudServiciosSolicitados(s, numSolicitud);
            if (listServSol == null || listServSol.isEmpty()) {
                throw new ExceptionAdministrarFactibilidad("NO SE ENCONTR&Oacute; SERVICIOS SOLICITADOS DE LA SOLICITUD ");
            }
            for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listServSol) {
                Integer numServicio = tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio();
                if (numServicio == 309 || numServicio == 312 
                        || Parametro.SERVICIO_FactibilidadAgua.getInt() == numServicio || Parametro.SERVICIO_FactibilidadDesague.getInt() == numServicio
                        || Parametro.SERVICIO_FactibilidadAgua1a3UnidadesUso.getInt() == numServicio || Parametro.SERVICIO_FactibilidadAgua4a100UnidadesUso.getInt() == numServicio
                        || Parametro.SERVICIO_FactibilidadAgua101a500UnidadesUso.getInt() == numServicio || Parametro.SERVICIO_FactibilidadAgua500amasUnidadesUso.getInt() == numServicio
                        || Parametro.SERVICIO_FactibilidadDesague1a3UnidadesUso.getInt() == numServicio || Parametro.SERVICIO_FactibilidadDesague4a100UnidadesUso.getInt() == numServicio
                        || Parametro.SERVICIO_FactibilidadDesague101a500UnidadesUso.getInt() == numServicio || Parametro.SERVICIO_FactibilidadDesague500amasUnidadesUso.getInt() == numServicio
                        || Parametro.SERVICIO_DerechoInscripcionConexionesMasivas.getInt() == numServicio
                        || Parametro.SERVICIO_RecuperoUsuariosNotificados.getInt() == numServicio
                        || Parametro.SERVICIO_IncorporacionConexionMasiva.getInt() == numServicio
                        || Parametro.SERVICIO_ReaperturaConexionesNuevosClientes.getInt() == numServicio
                        || Parametro.SERVICIO_FactibilidadServiciosNuevasHabilitacionHasta100Lotes.getInt() == numServicio
                        || Parametro.SERVICIO_FactibilidadServiciosNuevasHabilitacion101a500Lotes.getInt() == numServicio
                        || Parametro.SERVICIO_FactibilidadServiciosNuevasHabilitacionMayores500Lotes.getInt() == numServicio
                        || Parametro.SERVICIO_FactibilidadNuevasHabUrbRed.getInt() == numServicio) {
                    tipoFactibilidad = 1;
                    break;
                }
            }
            Boolean resFactAgua = tbFactibilidad.getCoaguaResultadoFactibilidad();
            Boolean resFactDesague = tbFactibilidad.getCodesaResultadoFactibilidad();

            String tipoServFactible = Parametro.IdTipoServicioT_SIN_SERVICIO.toString();
            switch (Integer.parseInt(tbSolicitudServicio.getIdTipoServicioT())) {
                case 1: {
                    if (resFactAgua && resFactDesague) {
                        tipoServFactible = Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.toString();
                        tbFactibilidad.setRazonFactibilidadNegativaAgua(null);
                        tbFactibilidad.setRazonFactibilidadNegativaDesague(null);
                    } else {
                        if (resFactAgua) {
                            tipoServFactible = Parametro.IdTipoServicioT_AGUA.toString();
                        } else if (resFactDesague) {
                            tipoServFactible = Parametro.IdTipoServicioT_DESAGUE.toString();
                        } else {
                            listFactMat.clear();
                            listFactUnidUso.clear();
                        }
                    }
                    break;
                }
                case 2:
                    if (resFactAgua) {
                        tipoServFactible = (resFactDesague) ? Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.toString() : Parametro.IdTipoServicioT_AGUA.toString();
                        if (!chkNoSolicitado) {
                            resFactDesague = null;
                        }
                        tbFactibilidad.setRazonFactibilidadNegativaAgua(null);
                    } else {
                        resFactDesague = null;
                        listFactMat.clear();
                        listFactUnidUso.clear();
                    }
                    break;
                case 3: {
                    if (resFactDesague) {
                        tipoServFactible = (resFactAgua) ? Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.toString() : Parametro.IdTipoServicioT_DESAGUE.toString();
                        if (!chkNoSolicitado) {
                            resFactAgua = null;
                        }
                        tbFactibilidad.setRazonFactibilidadNegativaDesague(null);
                    } else {
                        resFactAgua = null;
                        listFactMat.clear();
                        listFactUnidUso.clear();
                    }
                }
                break;
            }
            tbFactibilidad.setIdTipoServicioFactibleT(tipoServFactible);
            tbFactibilidad.setTbSolicitudServicio(tbSolicitudServicio);
            tbFactibilidad.setTipoFactibilidad(tipoFactibilidad);
            evaluarDatosFactibilidad(resFactAgua, resFactDesague, tbFactibilidad, listFactMat, listFactUnidUso);
            registro = administrarFactibilidadDAOLocal.registrarFactibilidad(s, objetoRegistrarFactibilidad);
            if (registro && tbSolicitudServicio.getTbSuministro() != null) {
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                comportamientoComercial.setDescripcion("REGISTRO DE FACTIBILIDAD DE SOLICITUD " + numSolicitud + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                comportamientoComercial.setFechaProceso(tbFactibilidad.getFechaProceso());
                comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_FACTIBILIDAD.getVal());
                comportamientoComercial.setNumAnexo("" + tbFactibilidad.getNumFactibilidad());
                comportamientoComercial.setTbSuministro(tbSolicitudServicio.getTbSuministro());
                s.save(comportamientoComercial);
                s.flush();
            }

        } finally {
            Sesion.cerrarSession(s);
        }
        return registro;
    }

    @Override
    public List<TbSolicitudDatosComplementarios> buscarTbSolicitudDatosComplementarios(Long numSolicitud) throws Exception {
        List<TbSolicitudDatosComplementarios> lista = new ArrayList<TbSolicitudDatosComplementarios>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarFactibilidadDAOLocal.buscarTbSolicitudDatosComplementarios(s, numSolicitud);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbSolicitudDatosComplementarios buscarTbSolicitudDatosComplementarios(TbSolicitudDatosComplementariosPK tbSolicitudDatosComplementariosPK) throws Exception {
        TbSolicitudDatosComplementarios lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarFactibilidadDAOLocal.buscarTbSolicitudDatosComplementarios(s, tbSolicitudDatosComplementariosPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
        @Override
    public List<TbSolicitudServicioTipoUso> buscarTbSolicitudServicioTipoUso(Long numSolicitud) throws Exception {
        List<TbSolicitudServicioTipoUso> lista = new ArrayList<TbSolicitudServicioTipoUso>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarFactibilidadDAOLocal.buscarTbSolicitudServicioTipoUso(s, numSolicitud);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

//    @Override
//    public TbSolicitudServicioTipoUso buscarTbSolicitudServicioTipoUso(TbSolicitudServicioTipoUsoPK tbSolicitudServicioTipoUsoPK) throws Exception {
//        TbSolicitudServicioTipoUso lista = null;
//        Session s = null;
//        try {
//            s = Sesion.getSesionComercial();
//            lista = this.administrarFactibilidadDAOLocal.buscarTbSolicitudServicioTipoUso(s, tbSolicitudServicioTipoUsoPK);
//        } finally {
//            Sesion.cerrarSession(s);
//        }
//        return lista;
//    }


    @Override
    public List<TbMaterialConexion> getTodosMateriales() throws Exception {
        List<TbMaterialConexion> lista = new ArrayList<TbMaterialConexion>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarFactibilidadDAOLocal.buscarTodosMateriales(s);
        } catch (Exception ex) {
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbFactibilidad buscarFactibilidad(long numFactibilidad) throws Exception {
        TbFactibilidad tbFactibilidad = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbFactibilidad = administrarFactibilidadDAOLocal.buscarFactibilidad(s, numFactibilidad);
            if (tbFactibilidad != null && Boolean.TRUE == tbFactibilidad.getFlagAnulada()) {
                throw new ExceptionAdministrarFactibilidad("FACTIBILIDAD No " + tbFactibilidad.getNumFactibilidad() + " ANULADA");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbFactibilidad;
    }

    @Override
    public TbFactibilidad buscarFactibilidadxNumSolicitud(long numSolicitud) throws Exception {
        TbFactibilidad tbFactibilidad = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbFactibilidad = administrarFactibilidadDAOLocal.buscarFactibilidadxSolicitud(s, numSolicitud);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbFactibilidad;
    }

    @Override
    public Long buscarNumFactibilidadPorNumSolicitud(Long numSolicitud) throws Exception {
        Long numFactibilidadPorNumSolicitud = 0L;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            numFactibilidadPorNumSolicitud = administrarFactibilidadDAOLocal.buscarNumFactibilidadPorNumSolicitud(s, numSolicitud);
        } finally {
            Sesion.cerrarSession(s);
        }
        return numFactibilidadPorNumSolicitud;
    }

    @Override
    public TO_SuministroHeader buscarSolicitud_Fact(long num_solicitud, String idAreaConsulta) throws ExceptionAdministrarFactibilidad, Exception {
        Session s = null;
        TO_SuministroHeader tO_SuministroHeader = null;

        try {
            s = Sesion.getSesionComercial();
            ca_TableBeanBinding_BuscarSolicitud_Fact obj = administrarFactibilidadDAOLocal.buscarSolicitud_Fact(s, num_solicitud);

            if (obj != null) {
                servicioUsuario.verificarUsuarioProvDist(obj.getProvincia(), obj.getDistrito());
                TbFactibilidad tbFactibilidad = administrarFactibilidadDAOLocal.buscarFactibilidadxSolicitud(s, num_solicitud);
                if (tbFactibilidad != null) throw new ExceptionAdministrarFactibilidad("LA SOLICITUD " + num_solicitud + " YA CUENTA CON FACTIBILIDAD N&Uacute;MERO " + tbFactibilidad.getNumFactibilidad());                
                if (!obj.isGenera_facti()) throw new ExceptionAdministrarFactibilidad("LA SOLICITUD NO SOLICITA FACTIBILIDAD ");                
                Parametro idEstadoPagoSol = Parametro.getEstadoPagoSolicitud(String.valueOf(obj.getEstado_pago_recibo()));
                switch(idEstadoPagoSol){
                    case IdEstadoPagoSolicitudT_SIN_PAGO:
                    case IdEstadoPagoSolicitudT_CANCELADA:
                        break;
                    default:
                        throw new ExceptionAdministrarFactibilidad("EL RECIBO DE LA SOLICITUD NO HA SIDO CANCELADO ");
                }
//                if (obj.getEstado_pago_recibo() != Parametro.IdEstadoPagoSolicitudT_CANCELADA.getInt())// 2: cancelado
//                {
//                    throw new ExceptionAdministrarFactibilidad("EL RECIBO DE LA SOLICITUD NO HA SIDO CANCELADO ");
//                }
                if (Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.compare(obj.getEstadoAtencion())) throw new ExceptionAdministrarFactibilidad("LA SOLICITUD TIENE DOCUMENTOS FALTANTES");
                if (Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(obj.getEstadoAtencion())) throw new ExceptionAdministrarFactibilidad("LA SOLICITUD SE ENCUENTRA ANULADA");                
                TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, num_solicitud);
                if (tbSeguimientoSolicitudServicio == null) throw new ExceptionAdministrarFactibilidad("NO SE ENCONTR&Oacute; SEGUIMIENTO DE LA SOLICITUD");                
                Parametro param = Parametro.getArea(idAreaConsulta);
                if (!param.compare(tbSeguimientoSolicitudServicio.getIdAreaSiguienteT().trim())) throw new ExceptionAdministrarFactibilidad("LA SOLICITUD NO HA SIDO DERIVADA A " + param.getDescripcion());                
                if (obj.getNumPredio() != null)
                    if (!obj.getIdEstadoDeudaT().equals(Parametro.IdEstadoDeuda_CANCELADACOMPLETAMENTE.getVal())) throw new ExceptionAdministrarFactibilidad("El USUARIO " + obj.getNombre() + " CON A PREDIO No " + obj.getNumPredio() + ", POSEE UNA DEUDA DE S/" + obj.getMontoDeuda());                                    
                tO_SuministroHeader = new TO_SuministroHeader();
                tO_SuministroHeader.setNumSolicitud(obj.getNum_solicit());
                tO_SuministroHeader.setNombreCliente(obj.getCodigo() + " - " + obj.getNombre());
                tO_SuministroHeader.setDireccionPredio(obj.getDireccion());
                tO_SuministroHeader.setIdTipoServicio(String.valueOf(obj.getId_tipo_serv()));
                tO_SuministroHeader.setDescTipoServicio(obj.getServicios());
                tO_SuministroHeader.setNumInscripcion(obj.getNum_inscripcion());
                tO_SuministroHeader.setTipoFactibilidad(obj.getTipo_factibilidad());
                tO_SuministroHeader.setDescripcionEstablecimiento(obj.getDescripcionEstablecimiento());
                tO_SuministroHeader.setIdTipoUsoT(obj.getIdTipoUsoT());
                tO_SuministroHeader.setDescTipoUsoT(obj.getDescTipoUsoT());
                tO_SuministroHeader.setIdTipoEdificacionT(obj.getIdTipoEdificacionT());
                tO_SuministroHeader.setDescTipoEdificacionT(obj.getDescTipoEdificacionT());                
                tO_SuministroHeader.setEsConexionMasiva(obj.getEsConexionMasiva());
                tO_SuministroHeader.setIdConexionEspecialT(obj.getIdConexionEspecialT());
                if (obj.getNum_inscripcion() != null) {
                    TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministroL(s, obj.getNum_inscripcion());
                    tO_SuministroHeader.setDescTipoServExist(servicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_servicio, tbSuministro.getIdTipoServicioT()));
                } else tO_SuministroHeader.setDescTipoServExist("NO TIENE SERVICIOS");                
                if(obj.getEsConexionMasiva()){//OBTENER LOS ORIGENES DE CONEXION
                    TbPredio tbPredio = administrarPredioDAOLocal.buscarPredio_E(s, obj.getNumPredioCM());
                    if(tbPredio != null){
                        tO_SuministroHeader.setIdOrigenConexionAguaT(tbPredio.getIdOrigenCoaguaFisicaT());
                        tO_SuministroHeader.setIdOrigenConexionDesagueT(tbPredio.getIdOrigenCodesaFisicaT());
                    }else throw  new ExceptionAdministrarFactibilidad("EL PREDIO BENEFICIARIO DEL PROYECTO INDICADO EN LA SOLICITUD NO EXISTE");                    
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_SuministroHeader;
    }

    @Override
    public List<ca_TableBeanBinding_materiales_Fact> getMaterialesFactibilidad(long numSolicitud) throws Exception {
        List<ca_TableBeanBinding_materiales_Fact> lista = new ArrayList<ca_TableBeanBinding_materiales_Fact>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarFactibilidadDAOLocal.buscarMaterialesFactibilidad(s, numSolicitud);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TO_TableBeanBinding_FactibilidadOficioRpta buscarFactibilidadOficioRpta(long numFact) throws ExceptionAdministrarFactibilidad, Exception {
        TO_TableBeanBinding_FactibilidadOficioRpta to = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbFactibilidad tbFactibilidad = administrarFactibilidadDAOLocal.buscarFactibilidad(s, numFact);//buscarFactibilidad(numFact);
            if (tbFactibilidad == null) {
                throw new ExceptionAdministrarFactibilidad("NO SE ENCONTR&Oacute; NUM FACTIBILIDAD");
            }
            if (Boolean.TRUE == tbFactibilidad.getFlagAnulada()) {
                throw new ExceptionAdministrarFactibilidad("FACTIBILIDAD No " + numFact + " ANULADA");
            }
            TbSolicitudServicio tbSolicitudServicio = tbFactibilidad.getTbSolicitudServicio();
            long numSolicitud = tbSolicitudServicio.getNumSolicitud();
            ca_TableBeanBinding_BuscarSolicitud_Fact sol = administrarFactibilidadDAOLocal.buscarSolicitud_Fact(s, numSolicitud);
            if (sol == null) {
                throw new ExceptionAdministrarFactibilidad("NO SE ENCONTR&Oacute; DATOS DE SOLICITUD " + numSolicitud);
            }
            servicioUsuario.verificarUsuarioProvDist(sol.getProvincia(), sol.getDistrito());

            TbOficioRpta oficioRpta = this.administrarFactibilidadDAOLocal.buscarActualOficioRptaByNumSoliAndNumFactibi(s, numSolicitud, numFact);//buscarActualOficioRptaByNumSoliAndNumFactibi(numSolicitud, numFact);
            if (oficioRpta != null) {
                throw new ExceptionAdministrarFactibilidad("FACTIBILIDAD CUENTA CON OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioRpta.getOficioNumLocal()) + "-" + oficioRpta.getTbOficioRptaPK().getOficioAnio());
            }

            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            if (tbSeguimientoSolicitudServicio == null) throw new ExceptionAdministrarFactibilidad("NO SE HA ENCONTRADO SEGUIMIENTO DE LA SOLICITUD NUM. " + numSolicitud);            
            if (!(tbSeguimientoSolicitudServicio.getIdAreaSiguienteT().trim()).equals("1")) throw new ExceptionAdministrarFactibilidad("LA SOLICITUD NUM. " + numSolicitud + " NO HA SIDO DERIVADA A MAC");            
            String idTipoServFact = tbFactibilidad.getIdTipoServicioFactibleT();
            String descServFact = (idTipoServFact.equals(Parametro.IdTipoServicioT_SIN_SERVICIO.toString())) ? "SIN SERV. FACTIBLES" : servicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_servicio, idTipoServFact);
            to = new TO_TableBeanBinding_FactibilidadOficioRpta();
            int numFactibilidad = tbFactibilidad.getNumFactibilidad().intValue();
            to.setNum_factibilidad(numFactibilidad);
            to.setNum_solicitud(numSolicitud);
            to.setDescServFactibles(descServFact);
            to.setIdServFactibles(idTipoServFact);
            to.setTbSolicitud(sol);
            to.setRazonNegativa(tbFactibilidad.getRazonFactibilidadNegativaAgua());
            to.setObservacion(tbFactibilidad.getObsFactibilidad());
            to.setFlagServidumbre((tbFactibilidad.getFlagServidumbre()==null)?false:tbFactibilidad.getFlagServidumbre());
//            to.setFlagAmpliacionInfraestructura((tbFactibilidad.getFlagAmpliacionInfraestructura()==null)?false:tbFactibilidad.getFlagAmpliacionInfraestructura());
//            to.setFlagAmpliacionAgua((tbFactibilidad.getFlagAmpliacionAgua()==null)?false:tbFactibilidad.getFlagAmpliacionAgua());
//            to.setMontoAmpliacionAgua(tbFactibilidad.getMontoAmpliacionAgua());
//            to.setFlagAmpliacionDesague((tbFactibilidad.getFlagAmpliacionDesague()==null)?false:tbFactibilidad.getFlagAmpliacionDesague());
//            to.setMontoAmpliacionDesague(tbFactibilidad.getMontoAmpliacionDesague());
            //to.setF
            to.setHorasSupervicionObra(tbFactibilidad.getHorasSupervisionObra());
//            to.setHorasRevisionProyecto(tbFactibilidad.getHorasRevisionProyecto());
            
            to.setFlagSupervisionObra((tbFactibilidad.getFlagSupervisionObra()==null)?false:tbFactibilidad.getFlagSupervisionObra());
            to.setFlagRevisionProyecto((tbFactibilidad.getFlagRevisionProyecto()==null)?false:tbFactibilidad.getFlagRevisionProyecto());
            int generaPresupuesto = 1;
            String motivoNoGeneraPresupuestoAgua = "";
            String motivoNoGeneraPresupuestoDesague = "";
            if (tbFactibilidad.getTipoFactibilidad() == 0) {
                generaPresupuesto = 0;
                motivoNoGeneraPresupuestoAgua = "NO SE PUEDE GENERAR PRESUPUESTO DE CONEXION DE AGUA PORQUE EL SERVICIO SOLICITADO ES CERTIFICADO";
                motivoNoGeneraPresupuestoDesague = "NO SE PUEDE GENERAR PRESUPUESTO DE CONEXION DE DESAGUE PORQUE EL SERVICIO SOLICITADO ES CERTIFICADO";
            } else {
                if (tbFactibilidad.getIdTipoServicioFactibleT().equals(Parametro.IdTipoServicioT_SIN_SERVICIO.toString())) {
                    generaPresupuesto = 0;
                }
                if (tbFactibilidad.getTbSolicitudServicio().getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.toString())) {
                    motivoNoGeneraPresupuestoAgua = !tbFactibilidad.getCoaguaResultadoFactibilidad() ? "NO SE PUEDE GENERAR PRESUPUESTO DE CONEXION DE AGUA PORQUE LA CONEXION SOLICITADA NO ES FACTIBLE" : "";
                    motivoNoGeneraPresupuestoDesague = !tbFactibilidad.getCodesaResultadoFactibilidad() ? "NO SE PUEDE GENERAR PRESUPUESTO DE CONEXION DE DESAGUE PORQUE LA CONEXION SOLICITADA NO ES FACTIBLE" : "";
                } else if (tbFactibilidad.getTbSolicitudServicio().getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA.toString())) {
                    motivoNoGeneraPresupuestoAgua = !tbFactibilidad.getCoaguaResultadoFactibilidad() ? "NO SE PUEDE GENERAR PRESUPUESTO DE CONEXION DE AGUA PORQUE LA CONEXION SOLICITADA NO ES FACTIBLE" : "";
                    motivoNoGeneraPresupuestoDesague = !tbFactibilidad.getCodesaResultadoFactibilidad() ? "NO SE PUEDE GENERAR PRESUPUESTO DE CONEXION DE DESAGUE PORQUE EL SERVICIO NO HA SIDO SOLICITADO" : "";
                } else if (tbFactibilidad.getTbSolicitudServicio().getIdTipoServicioT().equals(Parametro.IdTipoServicioT_DESAGUE.toString())) {
                    motivoNoGeneraPresupuestoDesague = !tbFactibilidad.getCodesaResultadoFactibilidad() ? "NO SE PUEDE GENERAR PRESUPUESTO DE CONEXION DE DESAGUE PORQUE LA CONEXION SOLICITADA NO ES FACTIBLE" : "";
                    motivoNoGeneraPresupuestoAgua = !tbFactibilidad.getCoaguaResultadoFactibilidad() ? "NO SE PUEDE GENERAR PRESUPUESTO DE CONEXION DE AGUA PORQUE EL SERVICIO NO HA SIDO SOLICITADO" : "";
                }
            }
            to.setGeneraPresupuesto(generaPresupuesto);
            to.setMotivoNoGeneraPresupuestoAgua(motivoNoGeneraPresupuestoAgua);
            to.setMotivoNoGeneraPresupuestoDesague(motivoNoGeneraPresupuestoDesague);
            List<ca_TableBeanBinding_materiales_Fact> listaFactibilidadMat = administrarFactibilidadDAOLocal.buscarMaterialesFactibilidad(s, numSolicitud);//getMaterialesFactibilidad((int) numSolicitud);
            if (listaFactibilidadMat != null) {
                to.setTbFactibilidadMat(listaFactibilidadMat);
            }
            List<TO_PresupuestoFactibilidadCalculado> listaPresupuestoCalculadoAgua = this.obtenerPresupuestoFactibilidadCalculadoAgua(s, tbFactibilidad, tbSolicitudServicio);
            if (listaPresupuestoCalculadoAgua != null && !listaPresupuestoCalculadoAgua.isEmpty()) {
                to.setListaToPresupuestoFactibilidadAgua(listaPresupuestoCalculadoAgua);
            }
            List<TO_PresupuestoFactibilidadCalculado> listaPresupuestoCalculadoDesague = this.obtenerPresupuestoFactibilidadCalculadoDesague(s, tbFactibilidad, tbSolicitudServicio);
            if (listaPresupuestoCalculadoDesague != null && !listaPresupuestoCalculadoDesague.isEmpty()) {
                to.setListaToPresupuestoFactibilidadDesague(listaPresupuestoCalculadoDesague);
            }
        } catch (ExceptionAdministrarFactibilidad se) {
            throw se;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return to;
    }

    @Override
    public Boolean registrarPresupuestoFactibilidadAndOficioRespuesta(TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios) throws Exception {
        boolean registro = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            registro = administrarFactibilidadDAOLocal.registrarPresupuestoFactibilidadAndOficioRespuesta(s, tbOficioRpta, listaOficioRptaDetalleServicios);
        } finally {
            Sesion.cerrarSession(s);
        }
        return registro;
    }

    @Override
    public Boolean verificarCaducidadFactibilidad(long num_solicitud) throws Exception {
        boolean resultadoVerificar = false;
        TbOficioRpta buscarActualOficioRpta = this.buscarActualOficioRpta(num_solicitud);
        Calendar fechaLimite = Calendar.getInstance();
        fechaLimite.setTime(buscarActualOficioRpta.getOficioFechaCreacion());
        fechaLimite.add(Calendar.DATE, 180);
        if (fechaLimite.getTime().before(Calendar.getInstance().getTime())) {
            resultadoVerificar = true;
        }
        return resultadoVerificar;
    }

    @Override
    public TO_SuministroHeader obtenerInfoDocumentosInvolucradosFactibilidad(Long numFactibilidad) throws ExceptionAdministrarFactibilidad, RuntimeException {
        Session s = null;
        TO_SuministroHeader tosh = null;
        TbConexionAgua tbConexionAgua = null;
        TbConexionDesague tbConexionDesague = null;
        try {
            s = Sesion.getSesionComercial();
            FactibilidadNuevoServicio fns = this.administrarFactibilidadDAOLocal.buscarInfoDocumentosInvolucradosFactibilidad(s, numFactibilidad);
            if (fns == null) {
                throw new ExceptionAdministrarFactibilidad("FACTIBILIDAD NO ENCONTRADA");
            }

            if (fns.getNumInscripcion_S1() == null) {
                throw new ExceptionAdministrarFactibilidad("LA SOLICITUD " + fns.getNumSolicitud() + " ASOCIADA A LA FACTIBILIDAD NO ESTA ASOCIADA A UN SUMINISTRO");
            }
            if (fns.getIdEstadoPagoT_S1() == Parametro.IdEstadoPagoRC_PENDIENTE.getInt()) {
                throw new ExceptionAdministrarFactibilidad("EL RECIBO " + fns.getRecColSerie_R1() + "-" + fns.getRecColCodigo_R1() + "-" + fns.getRecColVerificacion_R1() + " ESTA PENDIENTE DE PAGO");
            }

            if (fns.getOficioNumero() == null || fns.getOficioNumero().isEmpty()) {
                throw new ExceptionAdministrarFactibilidad("NO SE HA GENERADO OFICIO DE RESPUESTA PARA LA FACTIBILIDAD " + numFactibilidad);
            }

            if (fns.getNumSolicitud_S2() == null) {
                throw new ExceptionAdministrarFactibilidad("NO SE HA GENERADO LA SOLICITUD DE SERVICIOS DEL OFICIO DE RESPUESTA " + fns.getOficioNumero());
            }

            if (fns.getIdEstadoPagoT_S2() == Parametro.IdEstadoPagoRC_PENDIENTE.getInt()) {
                if (fns.getIdEstadoReciboT_R2().intValue() == Parametro.IdEstadoPagoRC_PENDIENTE.getInt()) {
                    throw new ExceptionAdministrarFactibilidad("EL RECIBO " + fns.getRecColSerie_R2() + "-" + fns.getRecColCodigo_R2() + "-" + fns.getRecColVerificacion_R2() + ", CORRESPONDIENTE A LA SOLICITUD " + fns.getNumSolicitud_S2() + " ESTA PENDIENTE DE PAGO");
                }
                if (fns.getIdEstadoReciboT_R2().intValue() == Parametro.IdEstadoPagoRC_PAGO_PARCIAL_CONVENIO.getInt() || fns.getIdEstadoReciboT_R2().intValue() == Parametro.IdEstadoPagoRC_EN_NOTA_CREDITO.getInt() || fns.getIdEstadoReciboT_R2().intValue() == Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getInt()) {
                    TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByNumSolicitud").setParameter("numSolicitud", fns.getNumSolicitud_S2().longValue()).uniqueResult();
                    if (tbNota == null) {
                        throw new ExceptionAdministrarSuministro("NO EXISTE NOTA DE PAGO");
                    }
                    if (tbNota.getIdEstadoNotaT() == (short) Parametro.IdEstadoPagoN_PENDIENTE.getInt()) {
                        throw new ExceptionAdministrarSuministro("LA NOTA DE PAGO DEL CONTRATO NO HA SIDO CANCELADA ");
                    }
                    if (tbNota.getIdEstadoNotaT() == (short) Parametro.IdEstadoPagoN_ANULADO.getInt()) {
                        throw new ExceptionAdministrarSuministro("LA NOTA DE PAGO DEL CONTRATO HA SIDO ANULADA ");
                    }
                }

            }
            if (fns.getNumContrato() == null) {
                throw new ExceptionAdministrarFactibilidad("CONTRATO NO SE HA CELEBRADO ENTRE EMPRESA Y SOLICITANTE");
            }
            if (!Parametro.IdArea_CATASTRO_COMERCIAL.compare(fns.getIdAreaSiguienteT())) {
                throw new ExceptionAdministrarSuministro("La Solicitud Num. " + fns.getNumSolicitud_S2() + " no puede ser Atendida por esta Area");
            }

            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministroL(s, fns.getNumInscripcion_S1().longValue());
            tosh = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            Parametro parametro = null;
            if(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.compare(tbSuministro.getIdTipoServicioT()) && (fns.getIndependizacion()==null || fns.getIndependizacion()==false)){
                       throw new ExceptionAdministrarSuministro("EL SUMINISTRO "+ tbSuministro.getNumInscripcion() +" YA CUENTA CON EL SERVICIO DE AGUA Y DESAG&Uuml;E");
            }
            if (Parametro.IdTipoServicioT_AGUA.compare(fns.getIdTipoServicioFactibleT())) {
                parametro = Parametro.IdTipoServicioT_AGUA;
            } else if(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.compare(fns.getIdTipoServicioFactibleT())) {
                throw new ExceptionAdministrarFactibilidad("LOS SERVICIOS DE AGUA Y DESAGÚE ESTÁN FACTIBLES PERO ESTÁ OPCIÓN ES SOLO PARA AGREGAR UN SERVICIO.");
            } else {
                parametro = Parametro.IdTipoServicioT_DESAGUE;
            }
            tosh.setIndependizacion(fns.getIndependizacion());
            tosh.setServicioFaltante(parametro.getDescripcion());
            //Validamos el servicio solicitado
            int tipoServicioSolicitado = Integer.parseInt(fns.getIdTipoServicioT_S1());
            tbSuministro = s.createQuery("from TbSuministro where numInscripcion = :numInscripcion", TbSuministro.class)
                .setParameter("numInscripcion", tosh.getNumInscripcion())
                .uniqueResult();

          switch (tipoServicioSolicitado) {
                case 1://agua y desague
                    tbConexionAgua = tbSuministro.getTbConexionAgua();
                    if (tbConexionAgua != null && (fns.getIndependizacion()==null || fns.getIndependizacion()==false ))  {
                        throw new ExceptionAdministrarFactibilidad("LA SOLICITUD Nro " + fns.getNumSolicitud() + " ES DE SERVICIO DE AGUA Y DESAGÚE, PERO EL SUMINISTRO " + tbSuministro.getNumInscripcion() + " YA CUENTA CON CONEXIÓN DE AGUA");
                    }
                    tbConexionDesague = tbSuministro.getTbConexionDesague();
                    if (tbConexionDesague != null && (fns.getIndependizacion()==null || fns.getIndependizacion()==false )) {
                        throw new ExceptionAdministrarFactibilidad("LA SOLICITUD Nro " + fns.getNumSolicitud() + " ES DE SERVICIO DE AGUA Y DESAGÚE, PERO EL SUMINISTRO " + tbSuministro.getNumInscripcion() + " YA CUENTA CON CONEXIÓN DE DESAGÚE");
                    }
                    break;
                case 2://agua 
                    tbConexionAgua = tbSuministro.getTbConexionAgua();
                    if (tbConexionAgua != null && (fns.getIndependizacion()==null || fns.getIndependizacion()==false )) {
                        throw new ExceptionAdministrarFactibilidad("LA SOLICITUD Nro " + fns.getNumSolicitud() + " ES DE SERVICIO DE AGUA, PERO EL SUMINISTRO " + tbSuministro.getNumInscripcion() + " YA CUENTA CON ESTA CONEXIÓN");
                    }
                    break;
                case 3://desague
                    tbConexionDesague = tbSuministro.getTbConexionDesague();
                    if (tbConexionDesague != null && (fns.getIndependizacion()==null || fns.getIndependizacion()==false )) {
                        throw new ExceptionAdministrarFactibilidad("LA SOLICITUD Nro " + fns.getNumSolicitud() + " ES DE SERVICIO DE DESAGÚE, PERO EL SUMINISTRO " + tbSuministro.getNumInscripcion() + " YA CUENTA CON ESTA CONEXIÓN");
                    }
                    break;
            }

        } finally {
            Sesion.cerrarSession(s);
        }
        return tosh;
    }

    @Override
    public TbFactibilidad buscarFactibilidadPorNumFactibilidad(Long numFactibilidad) throws ExceptionAdministrarFactibilidad, RuntimeException {
        TbFactibilidad tbFactibilidad = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbFactibilidad = this.administrarFactibilidadDAOLocal.buscarFactibilidadPorNumFactibilidad(s, numFactibilidad);
            if (tbFactibilidad == null) {
                throw new ExceptionAdministrarFactibilidad("FACTIBILIDAD NO ENCONTRADA");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbFactibilidad;
    }

    @Override
    public TbFactibilidad buscarFactibilidadPorNumSolicitud(long numSolicitud) throws Exception {
        TbFactibilidad tbFactibilidad = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbFactibilidad = this.administrarFactibilidadDAOLocal.buscarFactibilidadPorNumSolicitud(s, numSolicitud);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbFactibilidad;
    }

    @Override
    public List<TbFactibilidadUu> getFactibilidadUu(long num_factibilidad) throws Exception {
        List<TbFactibilidadUu> lista = new ArrayList<TbFactibilidadUu>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarFactibilidadDAOLocal.buscarFactibilidadUu(s, num_factibilidad);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TO_FactibilidadUnidUso> getTO_FactibilidadUus(long num_factibilidad) throws Exception {
        List<TO_FactibilidadUnidUso> lista = new ArrayList<TO_FactibilidadUnidUso>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarFactibilidadDAOLocal.buscarTO_FactibilidadUus(s, num_factibilidad);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbOficioRptaDetalleServicios> getOficioDetalle(Long num_oficio, int anio) {
        List<TbOficioRptaDetalleServicios> lista = new ArrayList<TbOficioRptaDetalleServicios>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarFactibilidadDAOLocal.buscarOficioDetalle(s, num_oficio, anio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbOficioRpta buscarActualOficioRpta(long num_solicitud) {
        TbOficioRpta tbOficioRpta = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbOficioRpta = administrarFactibilidadDAOLocal.buscarActualOficioRpta(s, num_solicitud);
        } catch (ExceptionAdministrarFactibilidad ex) {
            throw new ExceptionAdministrarFactibilidad(ex.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbOficioRpta;
    }

    @Override
    public TbOficioRpta buscarActualOficioRptaNumContrato(int num_contrato) throws Exception {
        TbOficioRpta tbOficioRpta = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbOficioRpta = administrarFactibilidadDAOLocal.buscarActualOficioRptaNumContrato(s, num_contrato);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbOficioRpta;
    }

    @Override
    public TbOficioRpta buscarActualOficioRptaByNumSoliAndNumFactibi(long numSolicitud, long numFactibilidad) throws Exception {
        TbOficioRpta tbOficioRpta = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbOficioRpta = this.administrarFactibilidadDAOLocal.buscarActualOficioRptaByNumSoliAndNumFactibi(s, numSolicitud, numFactibilidad);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbOficioRpta;
    }

    @Override
    public TO_FactibilidadPredio buscarTOPredioFactibilidad(long numFactibilidad, int idProvincia, int idDistrito, int numSector, int manzana, int lote, int subLote) throws ExceptionComercial, RuntimeException {
        Session s = null;
        TO_FactibilidadPredio tofp = null;
        try {
            s = Sesion.getSesionComercial();
            TbPredio tbPredio = administrarPredioDAOLocal.buscarPredio(s, idProvincia, idDistrito, numSector, manzana, lote, subLote);
            if (tbPredio == null) {
                throw new ExceptionAdministrarPredio("PREDIO NO ENCONTRADO");
            }
            TbFactibilidad tbFactibilidadPredio = tbPredio.getTbFactibilidad();

            if (tbFactibilidadPredio != null) {
                throw new ExceptionAdministrarPredio("PREDIO "+tbPredio.getNumPredio()+" YA CUENTA CON FACTIBILIDAD");
            }
            
            //validar que predio no este asignado a un suministro
            /*
            Collection<TbSuministro> tbSuministroCollection = tbPredio.getTbSuministroCollection();
            if(tbSuministroCollection!=null && tbSuministroCollection.size() > 0){
                throw new ExceptionAdministrarFactibilidad("EL PREDIO YA EST&Aacute; ASIGNADO A UN SUMINISTRO");
            }
            */

            TbFactibilidad tbFactibilidad = administrarFactibilidadDAOLocal.buscarFactibilidad(s, numFactibilidad);
            if (tbFactibilidad == null) {
                throw new ExceptionAdministrarFactibilidad("FACTIBLIDAD NO ENCONTRADA");
            }
            if (tbFactibilidad.getFlagAnulada()) {
                throw new ExceptionAdministrarFactibilidad("FACTIBLIDAD Nro " + numFactibilidad + " SE ENCUENTRA ANULADA");
            }
            boolean coaguaResultadoFactibilidad = tbFactibilidad.getCoaguaResultadoFactibilidad();
            boolean codesaResultadoFactibilidad = tbFactibilidad.getCodesaResultadoFactibilidad();

            if (!coaguaResultadoFactibilidad && !codesaResultadoFactibilidad) {
                throw new ExceptionAdministrarFactibilidad("LA FACTIBILIDAD NO TIENE SERVICIOS FACTIBLES");
            }

            Collection<TbPredio> tbPredioCollection = tbFactibilidad.getTbPredioCollection();
            if (tbPredioCollection.size() > 0) {
                throw new ExceptionAdministrarFactibilidad("FACTIBLIDAD YA HA SIDO ASOCIADA A UN PREDIO");
            }

            TbSolicitudServicio tbSolicitudServicio = tbFactibilidad.getTbSolicitudServicio();

            Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosCollection = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();

            String nombreCompleto = null;
            String direccion = null;
            TbSolicitudDatosComplementarios datosSolicitante = null;
            TbSolicitudDatosComplementarios datosPredio = null;
            for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : tbSolicitudDatosComplementariosCollection) {
                String idTipoComplementoSolicitudT = tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT();
                if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(idTipoComplementoSolicitudT)) {
                    String nombre = tbSolicitudDatosComplementarios.getNombre();
                    String apellidoPaterno = tbSolicitudDatosComplementarios.getApellidoPaterno();
                    String apellidoMaterno = tbSolicitudDatosComplementarios.getApellidoMaterno();
                    nombreCompleto = Funciones.getNombreCompleto(nombre, apellidoPaterno, apellidoMaterno);
                    datosSolicitante = tbSolicitudDatosComplementarios;
                    continue;
                }
                if (Parametro.IdTipoComplementoSolicitudT_PREDIO.compare(idTipoComplementoSolicitudT)) {
                    direccion = tbSolicitudDatosComplementarios.getDireccion();
                    datosPredio = tbSolicitudDatosComplementarios;
                    continue;
                }
            }
            
            validarDatosSolicitudConDatosPredio(datosSolicitante, datosPredio, tbPredio);
                    
            String idTipoServicioFactibleT = tbFactibilidad.getIdTipoServicioFactibleT();


            tofp = new TO_FactibilidadPredio();
            tofp.setDireccionPredio(tbPredio.getDireccionPredioConjunta());
            tofp.setNumPredio(tbPredio.getNumPredio());
            tofp.setNumFactibilidad(tbFactibilidad.getNumFactibilidad());
            tofp.setNombreSolicitante(nombreCompleto);
            tofp.setDireccionSolicitud(direccion);
            tofp.setIdTipoServicioFactibleT(idTipoServicioFactibleT);
            List<TbObjetoTipo> listaTipoServicio = servicioListas.getListaTipoServicio();
            TbObjetoTipo obtenerTbObjetoTipo = ServicioListas.obtenerTbObjetoTipo(listaTipoServicio, idTipoServicioFactibleT);
            tofp.setTipoServicioFactibleT(obtenerTbObjetoTipo.getDescripcion());
        } finally {
            Sesion.cerrarSession(s);
        }
        return tofp;
    }

    @Override
    public void asignarFactibilidadAPredio(long numFactibilidad, long numPredio) throws ExceptionComercial, RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbPredio tbPredio;

            tbPredio = administrarPredioDAOLocal.buscarPredio_E(s, numPredio);

            if (tbPredio == null) {
                throw new ExceptionAdministrarPredio("PREDIO NO ENCONTRADO");
            }
            TbFactibilidad tbFactibilidadPredio = tbPredio.getTbFactibilidad();

            if (tbFactibilidadPredio != null) {
                throw new ExceptionAdministrarPredio("PREDIO YA CUENTA CON FACTIBILIDAD");
            }
            
            //validar que predio no este asignado a un suministro
            /*
            Collection<TbSuministro> tbSuministroCollection = tbPredio.getTbSuministroCollection();
            if(tbSuministroCollection!=null && tbSuministroCollection.size() > 0){
                throw new ExceptionAdministrarFactibilidad("EL PREDIO YA EST&Aacute; ASIGNADO A UN SUMINISTRO");
            }
            */

            TbFactibilidad tbFactibilidad = administrarFactibilidadDAOLocal.buscarFactibilidad(s, numFactibilidad);
            if (tbFactibilidad == null) {
                throw new ExceptionAdministrarFactibilidad("FACTIBILIDAD NO ENCONTRADA");
            }
            if (tbFactibilidad.getFlagAnulada()) {
                throw new ExceptionAdministrarFactibilidad("FACTIBILIDAD Nro " + numFactibilidad + " SE ENCUENTRA ANULADA");
            }
            boolean coaguaResultadoFactibilidad = tbFactibilidad.getCoaguaResultadoFactibilidad();
            boolean codesaResultadoFactibilidad = tbFactibilidad.getCodesaResultadoFactibilidad();

            if (!coaguaResultadoFactibilidad && !codesaResultadoFactibilidad) {
                throw new ExceptionAdministrarFactibilidad("LA FACTIBILIDAD NO TIENE SERVICIOS FACTIBLES");
            }

            Collection<TbPredio> tbPredioCollection = tbFactibilidad.getTbPredioCollection();
            if (tbPredioCollection.size() > 0) {
                throw new ExceptionAdministrarFactibilidad("FACTIBLIDAD YA HA SIDO ASOCIADA A UN PREDIO");
            }
            TbSolicitudServicio tbSolicitudServicio = tbFactibilidad.getTbSolicitudServicio();
            Collection<TbSolicitudDatosComplementarios> listaDatosComplementarios = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
            if(tbSolicitudServicio.getNumPredio()== null){
                for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosSolicitante : listaDatosComplementarios) {                
                    if (tbSolicitudDatosComplementariosSolicitante.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal())) {
                        TbPredioTitular tbPredioTitular = tbPredio.getTbPredioTitular();
                        if(tbPredioTitular == null)tbPredioTitular = new TbPredioTitular();
                        tbPredioTitular.setApellidoMaterno(tbSolicitudDatosComplementariosSolicitante.getApellidoMaterno());
                        tbPredioTitular.setApellidoPaterno(tbSolicitudDatosComplementariosSolicitante.getApellidoPaterno());
                        tbPredioTitular.setFechaAlta(Calendar.getInstance().getTime());
                        tbPredioTitular.setHabilitado(true);
                        tbPredioTitular.setIdCliente(tbSolicitudDatosComplementariosSolicitante.getCodigoCliente());
                        tbPredioTitular.setIdDistrito(tbSolicitudDatosComplementariosSolicitante.getIdDistrito());
                        tbPredioTitular.setIdProvincia(tbSolicitudDatosComplementariosSolicitante.getIdProvincia());
                        tbPredioTitular.setIdTipoDocumentoT(tbSolicitudDatosComplementariosSolicitante.getIdTipoDocumentoT());
                        tbPredioTitular.setNombre(tbSolicitudDatosComplementariosSolicitante.getNombre());
                        tbPredioTitular.setNumPredio(tbPredio.getNumPredio());
                        tbPredioTitular.setTbPredio(tbPredio);
                        tbPredioTitular.setFechaBaja(null);
                        s.persist(tbPredioTitular);
                        s.flush();
                        break;
                    }
                }
            }            

            administrarPredioDAOLocal.actualizarPredioConFactilidad(s, numPredio, numFactibilidad);
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    /**
     * Comprueba si los datos del solicitante de la solicitud son iguales a los registrados en el predio
     * @param datosSolicitante
     * @param datosPredio
     * @param tbPredio
     * @throws Exception Se lanza cuando detecta que son diferentes
     */
    private void validarDatosSolicitudConDatosPredio(TbSolicitudDatosComplementarios datosSolicitante, TbSolicitudDatosComplementarios datosPredio, TbPredio tbPredio)throws RuntimeException{
        TbPredioTitular titular = tbPredio.getTbPredioTitular();
        TbPredioDireccion direccion = tbPredio.getTbPredioDireccion();
        if(!titular.getIdTipoDocumentoT().trim().isEmpty() && !titular.getIdCliente().trim().isEmpty() &&
            ((datosSolicitante.getIdTipoDocumentoT().compareTo(titular.getIdTipoDocumentoT())!=0 || datosSolicitante.getCodigoCliente().compareTo(titular.getIdCliente())!=0) 
            ||((datosSolicitante.getApellidoPaterno()!=null && titular.getApellidoPaterno()!=null && datosSolicitante.getApellidoPaterno().trim().compareTo(titular.getApellidoPaterno().trim())!=0) 
                || (datosSolicitante.getApellidoMaterno()!=null && titular.getApellidoMaterno()!=null && datosSolicitante.getApellidoMaterno().trim().compareTo(titular.getApellidoMaterno().trim())!=0)
                || (datosSolicitante.getNombre()!=null && titular.getNombre()!=null && datosSolicitante.getNombre().trim().compareTo(titular.getNombre().trim())!=0)))){
            throw new ExceptionAdministrarPredio("LOS DATOS DEL TITULAR DEL PREDIO CON EL SOLICITANTE SON DIFERENTES. VERIFIQUE POR FAVOR");
        }
        if(datosPredio.getIdProvincia()!=direccion.getIdProvincia() || datosPredio.getIdDistrito()!=direccion.getIdDistrito() || datosPredio.getNumZona().compareTo(direccion.getTbZona().getNumZona())!=0||
                datosPredio.getNumVia().compareTo(direccion.getTbVia().getNumVia())!=0/*|| 
                ((datosPredio.getManzana()!=null && datosPredio.getLote()!=null) && (datosPredio.getManzana().compareTo(direccion.getManzana())!=0 || datosPredio.getLote().compareTo(direccion.getLote())!=0))
                || (datosPredio.getNroMunicipal()!=null && datosPredio.getNroMunicipal().compareTo(direccion.getNumero())!=0)*/){
            throw new ExceptionAdministrarPredio("LOS DIRECCION DEL PREDIO CON LA DIRECCI&Oacute;N DEL SOLICITANTE SON DIFERENTES. VERIFIQUE POR FAVOR");
        }
    }

    private List<TO_PresupuestoFactibilidadCalculado> obtenerPresupuestoFactibilidadCalculadoAgua(Session s, TbFactibilidad tbFactibilidad, TbSolicitudServicio tbSolicitudServicio) throws Exception {
        List<TO_PresupuestoFactibilidadCalculado> lista = null;
        if (tbFactibilidad != null) {
            TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos = tbFactibilidad.getTbFactibilidadDatosTecnicos();
            if (tbFactibilidadDatosTecnicos != null) {
                lista = new ArrayList<TO_PresupuestoFactibilidadCalculado>(1);
                TbServicio tbServicio = null;
                Parametro origenConexionFisica;
                if (tbFactibilidad.getCoaguaResultadoFactibilidad()) {
                    Double cantidad;
                    origenConexionFisica = Parametro.getOrigenConexionFisica(tbFactibilidad.getIdOrigenConexionAguaT());
                    if (tbFactibilidad.getFlagSupervisionObra()!=null) {
                        if(tbFactibilidad.getFlagSupervisionObra()){
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_SupervisionDeObra.getInt()).uniqueResult();
                                cantidad =tbFactibilidad.getHorasSupervisionObra();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                        }
                     }/*Ya no hay revision proyecto 08/02/2022
                    if (tbFactibilidad.getFlagRevisionProyecto()!=null) {
                        if(tbFactibilidad.getFlagRevisionProyecto()){
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_Revision_Proyecto.getInt()).uniqueResult();
                                cantidad =tbFactibilidad.getHorasRevisionProyecto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                        }
                     }*/
                    /*
                    if(tbFactibilidad.getFlagAmpliacionInfraestructura()!=null && tbFactibilidad.getFlagAmpliacionAgua()!=null){
                        if(tbFactibilidad.getFlagAmpliacionInfraestructura() && tbFactibilidad.getFlagAmpliacionAgua()){
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_Ampliacion_Agua.getInt()).uniqueResult();
                                cantidad =tbFactibilidad.getMontoAmpliacionAgua();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                        }
                       
                     }*/
                    
    
                    switch(origenConexionFisica){
                        case idOrigenConexionFisica_VEGETATIVA_SOLICITUD_DE_USUARIO:
                            // PAVIMENTO
                            if (tbFactibilidadDatosTecnicos.getAguaTipoPavimentoAsfaltico() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoAsfaltico.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoAsfaltico();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoAsfaltico.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoAsfaltico();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (tbFactibilidadDatosTecnicos.getAguaTipoPavimentoConcreto() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoConcreto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoConcreto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (tbFactibilidadDatosTecnicos.getAguaTipoPavimentoMixto() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoMixto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoMixto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoMixto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoMixto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (tbFactibilidadDatosTecnicos.getAguaTipoPavimentoVeredaConcreto() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoVeredaConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoVeredaConcreto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoVeredaConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoVeredaConcreto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (tbFactibilidadDatosTecnicos.getAguaTipoPavimentoSardinel() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoSardinel.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoSardinel();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoSardinel.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoSardinel();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (tbFactibilidadDatosTecnicos.getAguaTipoPavimentoBloquetas() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoBloquetas();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getAguaTipoPavimentoBloquetas();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            //MOVIMIENTO DE TIERRAS
                            Parametro tipoTerreno = Parametro.getTipoTerreno(tbFactibilidad.getIdCoaguaTipoTerrenoT());
                            switch (tipoTerreno) {
                                case idTipoTerreno_NORMAL:
                                    if (Double.valueOf("0.6").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAncho())) {
                                       // System.out.println("Anchura 0.6");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAltura())) {
                                         //   System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAltura())) {
                                           // System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAltura())) {
                                           // System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAltura())) {
                                          //  System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                             throw new ExceptionAdministrarFactibilidad("PROFUNDIDAD (H) "+tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAltura()+" NO TIENE PRESUPUESTO");
                                        }

                                    } else if (Double.valueOf("0.8").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAncho())) {
                                       // System.out.println("Anchura 0.8");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAltura())) {
                                         //   System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAltura())) {
                                      //      System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAltura())) {
                                         //   System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAltura())) {
                                        //    System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                             throw new ExceptionAdministrarFactibilidad("PROFUNDIDAD (H) "+tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAltura()+" NO TIENE PRESUPUESTO");
                                        }
                                    } else {
                                             throw new ExceptionAdministrarFactibilidad("TERRENO NORMAL AGUA | ANCHO "+tbFactibilidadDatosTecnicos.getAguaTipoTerrenoNormalAncho()+" NO TIENE PRESUPUESTO");
                                    }
//                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TerrenoNormal_ExcavacionRefine.getInt()).uniqueResult();
//                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TerrenoNormal_CamaApoyo.getInt()).uniqueResult();
                                    
                                    break;
                                case idTipoTerreno_SEMIROCOSO:
                                    if (Double.valueOf("0.6").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAncho())) {
                                    //    System.out.println("Anchura 0.6");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAltura())) {
                                            System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAltura())) {
                                    //        System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAltura())) {
                                     //       System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAltura())) {
                                    //        System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                             throw new ExceptionAdministrarFactibilidad("TIPO TERRENO SEMIROCOSO AGUA | PROFUNDIDAD (H) "+tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAltura()+" NO TIENE PRESUPUESTO");
                                        }

                                    } else if (Double.valueOf("0.8").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAncho())) {
                                //        System.out.println("Anchura 0.8");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAltura())) {
                                //            System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAltura())) {
                                //            System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAltura())) {
                                //            System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAltura())) {
                                //            System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                            throw new ExceptionAdministrarFactibilidad("TIPO TERRENO SEMIROCOSO AGUA | PROFUNDIDAD (H) " + tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAltura() + " NO TIENE PRESUPUESTO");
                                        }
                                    } else {
                                        throw new ExceptionAdministrarFactibilidad("TIPO TERRENO SEMIROCOSO AGUA | ANCHO " + tbFactibilidadDatosTecnicos.getAguaTipoTerrenoSemirocosoAncho() + " NO TIENE PRESUPUESTO");
                                    }
//                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TerrenoSemiRocoso_ExcavacionRefine.getInt()).uniqueResult();
//                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TerrenoSemiRocoso_CamaApoyo.getInt()).uniqueResult();
                                    
                                    break;
                                case idTipoTerreno_ROCOSO:
                                    if (Double.valueOf("0.6").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAncho())) {
                            //            System.out.println("Anchura 0.6");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAltura())) {
                            //                System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAltura())) {
                            //                System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAltura())) {
                            //                System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAltura())) {
                            //                System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                             throw new ExceptionAdministrarFactibilidad("PROFUNDIDAD (H) "+tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAltura()+" NO TIENE PRESUPUESTO");
                                        }
                                        

                                    } else if (Double.valueOf("0.8").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAncho())) {
                        //                System.out.println("Anchura 0.8");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAltura())) {
                        //                    System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAltura())) {
                        //                    System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAltura())) {
                        //                    System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAltura())) {
                        //                    System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                            throw new ExceptionAdministrarFactibilidad("TIPO TERRENO ROCOSO AGUA | PROFUNDIDAD (H) " + tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAltura() + " NO TIENE PRESUPUESTO");
                                        }
                                    } else {
                                        throw new ExceptionAdministrarFactibilidad("TIPO TERRENO ROCOSO AGUA | ANCHO " + tbFactibilidadDatosTecnicos.getAguaTipoTerrenoRocosoAncho() + " NO TIENE PRESUPUESTO");
                                    }
//                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TerrenoRocoso_ExcavacionRefine.getInt()).uniqueResult();
//                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TerrenoRocoso_CamaApoyo.getInt()).uniqueResult();
                                    
                                    break;
                            }
                            /*ELIMINACION DE DESMONTE*/
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_EliminacionExcedenteLimpiezaZonaTrabajo.getInt()).uniqueResult();
                            cantidad = tbFactibilidadDatosTecnicos.getAguaMovimientoTierraEliminacionDesmonte();
                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);

                            /*INSTALACION DE CONEXION DOMICILIARIA*/
                            Parametro tipoDiametroCoAgua = Parametro.getTipoDiametroCoagua(tbFactibilidad.getIdCoaguaDiametroT());
                            if (tipoDiametroCoAgua == null) {
                                throw new ExceptionAdministrarFactibilidad("NO SE HA ENCONTRADO DIÁMETRO DE CONEXIÓN DE AGUA CON CÓDIGO " + tbFactibilidad.getIdCoaguaDiametroT());
                            }
                            /*AGREGAR TENDIDO E INSTALACION CAJA MEDIDOR*/
                            switch (tipoDiametroCoAgua) {
                                case idDiametroCoagua_MEDIA_PULGADA:
                                    if (tbFactibilidad.getCoaguaLongitud() > Double.valueOf("0.00")) {
                                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TendidoTuberiaAgua_MEDIA_PULGADA.getInt()).uniqueResult();
                                        cantidad = tbFactibilidad.getCoaguaLongitud();
                                        agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                    }
                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_InstalacionCajaMedidorConexion_MEDIA_PULGADA.getInt()).uniqueResult();
                                    cantidad = Double.valueOf("1");
                                    agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                    break;
                                case idDiametroCoagua_TRES_CUARTOS_PULGADA:
                                    if (tbFactibilidad.getCoaguaLongitud() > Double.valueOf("0.00")) {
                                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TendidoTuberiaAgua_TRES_CUARTOS_PULGADA.getInt()).uniqueResult();
                                        cantidad = tbFactibilidad.getCoaguaLongitud();
                                        agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                    }
                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_InstalacionCajaMedidorConxion_TRES_CUARTOS_PULGADA.getInt()).uniqueResult();
                                    cantidad = Double.valueOf("1");
                                    agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                    break;
                                case idDiametroCoagua_UNA_PULGADA:
                                    if (tbFactibilidad.getCoaguaLongitud() > Double.valueOf("0.00")) {
                                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TendidoTuberiaAgua_UNA_PULGADA.getInt()).uniqueResult();
                                        cantidad = tbFactibilidad.getCoaguaLongitud();
                                        agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                    }
                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_InstalacionCajaMedidorConexion_UNA_PULGADA.getInt()).uniqueResult();
                                    cantidad = Double.valueOf("1");
                                    agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                    break;
                                case idDiametroCoagua_UNA_MEDIA_PULGADA:
                                    if (tbFactibilidad.getCoaguaLongitud() > Double.valueOf("0.00")) {
                                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TendidoTuberiaAgua_UNA_MEDIA_PULGADA.getInt()).uniqueResult();
                                        cantidad = tbFactibilidad.getCoaguaLongitud();
                                        agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                    }
                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_InstalacionCajaMedidorConexion_UNA_PULGADA_MEDIA.getInt()).uniqueResult();
                                    cantidad = Double.valueOf("1");
                                    agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                    break;
                                case idDiametroCoagua_DOS_PULGADAS:
                                    if (tbFactibilidad.getCoaguaLongitud() > Double.valueOf("0.00")) {
                                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TendidoTuberiaAgua_DOS_PULGADAS.getInt()).uniqueResult();
                                        cantidad = tbFactibilidad.getCoaguaLongitud();
                                        agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                    }
                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_InstalacionCajaMedidorConexion_DOS_PULGADAS.getInt()).uniqueResult();
                                    cantidad = Double.valueOf("1");
                                    agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                    break;
                                default:
                                    throw new ExceptionAdministrarFactibilidad("DIÁMETRO DE CONEXIÓN AGUA CON CÓDIGO " + tbFactibilidad.getIdCoaguaDiametroT() + " NO ENCONTRADO EN SERVICIO TENDIDO DE TUBERÍA DE AGUA");
                            }
                            
                            Parametro tipoDiametroRedCoAgua = Parametro.getTipoDiametroRedAgua(tbFactibilidad.getIdDiametroRedConaguaT());
                            if (tipoDiametroRedCoAgua == null) {
                                throw new ExceptionAdministrarFactibilidad("NO SE HA ENCONTRADO DIÁMETRO DE RED DE AGUA CON CÓDIGO " + tbFactibilidad.getIdDiametroRedConaguaT());
                            }
                            BigDecimal diametroCoagua = new BigDecimal(tipoDiametroCoAgua.getDescripcion());
                            BigDecimal diametroRedConexion = new BigDecimal(tipoDiametroRedCoAgua.getDescripcion());
                            obtenerPresupuestoSegunDiametroRedMatriz(lista, diametroCoagua, diametroRedConexion, Parametro.idTipoRed_AGUA.getVal(), tbFactibilidad, s);
                            break;
                        case idOrigenConexionFisica_VEGETATIVA_SERVICIO_DE_TERCEROS:
                            //SI ES TERCEROS SOLO CARGAR REAPERTURA
                            /*tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_AperturaDeNuevaConexionDeAguaPotable.getInt()).uniqueResult();
                            cantidad = Double.valueOf("1");
                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista);*/
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_AperturaDeServicioDeAgua.getInt()).uniqueResult();
                            cantidad = Double.valueOf("1");
                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, false);
//                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_AccesConMasivasInstalAccesParaMedidor.getInt()).uniqueResult();
//                            cantidad = Double.valueOf("1");
//                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            break;
                        case idOrigenConexionFisica_VEGETATIVA_PROYECTO:
                            //SI ES MASIVA AGREGAR EL SERVICIO DE APERTURA DE AGUA DE CONEXIONES MASIVAS
                            if(tbSolicitudServicio.getNumPredio() != null){
                                Parametro p = parametroServicioSolicitadoFactibilidad(s, tbSolicitudServicio.getNumSolicitud(), Parametro.IdTipoServicioT_AGUA.getInt(), 2);//2 = Hijo
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", p.getInt()).uniqueResult();                              
                                cantidad = Double.valueOf("1");
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, false);//Para proyecto no permitimos eliminar actividades cargadas
                            }                            
                            break;
                        case idOrigenConexionFisica_ENDOGENA:
                            //SI ES MASIVA AGREGAR EL SERVICIO CONEXION ENDOGENA DE AGUA
                            if(tbSolicitudServicio.getNumPredio() != null){
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ConexionEndogenaAgua.getInt()).uniqueResult();
                                cantidad = Double.valueOf("1");
                                /*SI ES ENDOGENA EL PRECIO DEL SERVICIO ES INDICADO POR LA GOI AL MOMENTO DE REGISTRAR EL PROYECTO*/
                                TbPredio tbPredio = administrarPredioDAOLocal.buscarPredio_E(s, tbSolicitudServicio.getNumPredio());
                                TbProyectoConexiones proyectoAgua;
                                if(tbPredio != null && (proyectoAgua =tbPredio.getTbProyectoConexionesAgua())!=null){
                                    tbServicio.setPrecio(proyectoAgua.getCostoConexionAgua());
                                }                                                                
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, false);//No debe permitir eliminar servicio que ya tiene un precio asignado
                            }
                            break;
                        default:
                            break;
                    }
                }
            }
        }
        return lista;
    }

    private List<TO_PresupuestoFactibilidadCalculado> obtenerPresupuestoFactibilidadCalculadoDesague(Session s, TbFactibilidad tbFactibilidad, TbSolicitudServicio tbSolicitudServicio) throws Exception {
        List<TO_PresupuestoFactibilidadCalculado> lista = null;
        if (tbFactibilidad != null) {
            TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos = tbFactibilidad.getTbFactibilidadDatosTecnicos();
            if (tbFactibilidadDatosTecnicos != null) {
                lista = new ArrayList<TO_PresupuestoFactibilidadCalculado>(1);
                TbServicio tbServicio;
                Parametro origenConexionFisica;
                if (tbFactibilidad.getCodesaResultadoFactibilidad()) {
                    Double cantidad;
                    origenConexionFisica = Parametro.getOrigenConexionFisica(tbFactibilidad.getIdOrigenConexionDesaT());
                      if (tbFactibilidad.getFlagSupervisionObra()!=null && tbFactibilidad.getFlagSupervisionObra() && tbFactibilidad.getCoaguaResultadoFactibilidad()==false) {
                                tbServicio = s.createNamedQuery(
                                        "TbServicio.findByNumServicio", TbServicio.class)
                                    .setParameter("numServicio", Parametro.SERVICIO_SupervisionDeObra.getInt()).uniqueResult();
                                cantidad =tbFactibilidad.getHorasSupervisionObra();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                System.out.println("en desague+**************************");
                     }/*
                     if (tbFactibilidad.getFlagRevisionProyecto() != null && tbFactibilidad.getFlagRevisionProyecto() && tbFactibilidad.getCoaguaResultadoFactibilidad() == false) {
                        for (TbSolicitudServiciosSolicitados servicioSolicitado : tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection()) {
                            if (servicioSolicitado.getTbServicio().getNumServicio() == Parametro.SERVICIO_FactibilidadServiciosNuevasHabilitacionHasta100Lotes.getInt()) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RevisionyAprobacionProyectoHasta100Lotes.getInt()).uniqueResult();
                                cantidad = tbFactibilidad.getHorasRevisionProyecto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (servicioSolicitado.getTbServicio().getNumServicio() == Parametro.SERVICIO_FactibilidadServiciosNuevasHabilitacion101a500Lotes.getInt()) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RevisionyAprobacionProyecto101a500Lotes.getInt()).uniqueResult();
                                cantidad = tbFactibilidad.getHorasRevisionProyecto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (servicioSolicitado.getTbServicio().getNumServicio() == Parametro.SERVICIO_FactibilidadServiciosNuevasHabilitacionMayores500Lotes.getInt()) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RevisionyAprobacionProyectoMayores500Lotes.getInt()).uniqueResult();
                                cantidad = tbFactibilidad.getHorasRevisionProyecto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }

                        }
                    }*/
                     
                      /*
                     if(tbFactibilidad.getFlagAmpliacionInfraestructura()!=null && tbFactibilidad.getFlagAmpliacionInfraestructura() && tbFactibilidad.getFlagAmpliacionDesague()){
                         tbFactibilidad.getIdDiametroRedCondesaT()
                         tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_Ampliacion_Desague.getInt()).uniqueResult();
                                cantidad =tbFactibilidad.getMontoAmpliacionDesague();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                     }*/
                    
                    switch(origenConexionFisica){
                        case idOrigenConexionFisica_VEGETATIVA_SOLICITUD_DE_USUARIO:
                            // PAVIMENTO
                            if (tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoAsfaltico() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoAsfaltico.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoAsfaltico();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoAsfaltico.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoAsfaltico();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoConcreto() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoConcreto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoConcreto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoMixto() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoMixto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoMixto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoMixto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoMixto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoVeredaConcreto() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoVeredaConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoVeredaConcreto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoVeredaConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoVeredaConcreto();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoSardinel() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoSardinel.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoSardinel();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoSardinel.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoSardinel();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }
                            if (tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoBloquetas() != null) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RoturaPavimentoConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoBloquetas();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ReposicionPavimentoConcreto.getInt()).uniqueResult();
                                cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoPavimentoBloquetas();
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            }                       
                            //MOVIMIENTO DE TIERRAS
                            Parametro tipoTerreno = Parametro.getTipoTerreno(tbFactibilidad.getIdCodesaTipoTerrenoT());
                            switch (tipoTerreno) {
                                case idTipoTerreno_NORMAL:
                                    if (Double.valueOf("0.6").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAncho())) {
                        //                System.out.println("Anchura 0.6");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAltura())) {
                                            System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAltura())) {
                        //                    System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAltura())) {
                        //                    System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAltura())) {
                        //                    System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                             throw new ExceptionAdministrarFactibilidad("PROFUNDIDAD (H) "+tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAltura()+" NO TIENE PRESUPUESTO");
                                        }

                                    } else if (Double.valueOf("0.8").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAncho())) {
                        //                System.out.println("Anchura 0.8");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAltura())) {
                                            System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAltura())) {
                        //                    System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAltura())) {
                        //                    System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAltura())) {
                        //                    System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                            throw new ExceptionAdministrarFactibilidad("TIPO TERRENO NORMAL DESAGUE | PROFUNDIDAD (H) " + tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAltura() + " NO TIENE PRESUPUESTO");
                                        }
                                    } else {
                                        throw new ExceptionAdministrarFactibilidad("TIPO TERRENO NORMAL DESAGUE | ANCHO " + tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoNormalAncho() + " NO TIENE PRESUPUESTO");
                                    }
//                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TerrenoNormal_ExcavacionRefine.getInt()).uniqueResult();
//                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TerrenoNormal_CamaApoyo.getInt()).uniqueResult();
                                    
                                    break;
                                case idTipoTerreno_SEMIROCOSO:
                                    if (Double.valueOf("0.6").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAncho())) {
                    //                    System.out.println("Anchura 0.6");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAltura())) {
                    //                        System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                             tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAltura())) {
                    //                        System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                             tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAltura())) {
                    //                        System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                             tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAltura())) {
                    //                        System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                             tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                             throw new ExceptionAdministrarFactibilidad("TIPO TERRENO SEMIROCOSO DESAGUE | PROFUNDIDAD (H) "+tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAltura()+" NO TIENE PRESUPUESTO");
                                        }

                                    } else if (Double.valueOf("0.8").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAncho())) {
                    //                    System.out.println("Anchura 0.8");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAltura())) {
                    //                        System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                             tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAltura())) {
                    //                        System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                             tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAltura())) {
                    //                        System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                             tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAltura())) {
                    //                        System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                             tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                            throw new ExceptionAdministrarFactibilidad("TIPO TERRENO SEMIROCOSO DESAGUE | PROFUNDIDAD (H) " + tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAltura() + " NO TIENE PRESUPUESTO");
                                        }
                                    } else {
                                        throw new ExceptionAdministrarFactibilidad("TIPO TERERNO SEMIROCOSO DESAGUE | ANCHO " + tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoSemirocosoAncho() + " NO TIENE PRESUPUESTO");
                                    }
//                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TerrenoSemiRocoso_ExcavacionRefine.getInt()).uniqueResult();
//                                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TerrenoSemiRocoso_CamaApoyo.getInt()).uniqueResult();
                                    
                                    break;
                                case idTipoTerreno_ROCOSO:
                                    if (Double.valueOf("0.6").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAncho())) {
                    //                    System.out.println("Anchura 0.6");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAltura())) {
                                            System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAltura())) {
                     //                       System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAltura())) {
                     //                       System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAltura())) {
//                                            System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                             throw new ExceptionAdministrarFactibilidad("TIPO TERRENO ROCOSO DESAGUE | PROFUNDIDAD (H) "+tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAltura()+" NO TIENE PRESUPUESTO");
                                        }

                                    } else if (Double.valueOf("0.8").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAncho())) {
                    //                    System.out.println("Anchura 0.8");
                                        if (Double.valueOf("1.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAltura())) {
                                            System.out.println("Altura 1.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("1.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAltura())) {
                                            System.out.println("Altura 1.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.0").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAltura())) {
                                            System.out.println("Altura 2.0");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else if (Double.valueOf("2.5").equals(tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAltura())) {
                    //                        System.out.println("Altura 2.5");
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                            
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO.getInt()).uniqueResult();
                                            cantidad = tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        } else {
                                            throw new ExceptionAdministrarFactibilidad("TIPO TERRENO ROCOSO DESAGUE | PROFUNDIDAD (H) " + tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAltura() + " NO TIENE PRESUPUESTO");
                                        }
                                    } else {
                                        throw new ExceptionAdministrarFactibilidad("TIPO TERRENO ROCOSO DESAGUE | ANCHO " + tbFactibilidadDatosTecnicos.getDesagueTipoTerrenoRocosoAncho() + " NO TIENE PRESUPUESTO");
                                    }
                                break;
                            }
                            /* INSTALACION DE CONEXION DOMICILIARIA DE DESAGUE*/
                            Parametro tipoDiametroCoDesa = Parametro.getTipoDiametroCodesa(tbFactibilidad.getIdCodesaDiametroT());
                            if (tipoDiametroCoDesa == null) {
                                throw new ExceptionAdministrarFactibilidad("NO SE HA ENCONTRADO DIÁMETRO DE CONEXIÓN DE DESAGÚE CON CÓDIGO " + tbFactibilidad.getIdCodesaDiametroT());
                            }
                            /*TENDIDO DE TUBERIA E INSTALACION DE CAJA DE REGISTRO*/
                            if (tbFactibilidad.getCodesaLongitud() > Double.valueOf("0.00")) {
                                switch (tipoDiametroCoDesa) {
                                    case idDiametroCodesa_SEIS_PULGADAS:
                                        if (tbFactibilidad.getCodesaLongitud() > Double.valueOf("0.00")) {
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TendidoTuberiaDesague_SEIS_PULGADAS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidad.getCodesaLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        }
                                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_InstalacionCajaRegistroAlcantarillado_SEIS_PULGADAS.getInt()).uniqueResult();
                                        cantidad = Double.valueOf("1");
                                        agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        break;
                                    case idDiametroCodesa_OCHO_PULGADAS:
                                        if (tbFactibilidad.getCodesaLongitud() > Double.valueOf("0.00")) {
                                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_TendidoTuberiaDesague_OCHO_PULGADAS.getInt()).uniqueResult();
                                            cantidad = tbFactibilidad.getCodesaLongitud();
                                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        }
                                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_InstalacionCajaRegistroAlcantarillado_OCHO_PULGADAS.getInt()).uniqueResult();
                                        cantidad = Double.valueOf("1");
                                        agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                                        break;
                                    default:
                                        throw new ExceptionAdministrarFactibilidad("DIÁMETRO DE CONEXIÓN DESAGUE CON CÓDIGO " + tbFactibilidad.getIdCodesaDiametroT() + " NO ENCONTRADO EN SERVICIO TENDIDO DE TUBERÍA DE DESAGUE");
                                }
                            }
                             /*ELIMINACION DE DESMONTE*/
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_EliminacionExcedenteLimpiezaZonaTrabajo.getInt()).uniqueResult();
                            cantidad = tbFactibilidadDatosTecnicos.getDesagueMovimientoTierraEliminacionDesmonte();
                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, true);
                            
                            Parametro tipoDiametroRedCoDesa = Parametro.getTipoDiametroRedDesague(tbFactibilidad.getIdDiametroRedCondesaT());
                            if (tipoDiametroRedCoDesa == null) {
                                throw new ExceptionAdministrarFactibilidad("NO SE HA ENCONTRADO DIÁMETRO DE RED DE DESAGÚE CON CÓDIGO " + tbFactibilidad.getIdDiametroRedCondesaT());
                            }
                            BigDecimal diametroCodesa = new BigDecimal(tipoDiametroCoDesa.getDescripcion());
                            BigDecimal diametroRedConexion = new BigDecimal(tipoDiametroRedCoDesa.getDescripcion());
                            obtenerPresupuestoSegunDiametroRedMatriz(lista, diametroCodesa, diametroRedConexion, Parametro.idTipoRed_DESAGUE.getVal(), tbFactibilidad, s);                            
                            break;
                        case idOrigenConexionFisica_VEGETATIVA_SERVICIO_DE_TERCEROS:
                             //SI ES TERCEROS SOLO CARGAR REAPERTURA
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_AperturaDeNuevaConexionDeAlcantarillado.getInt()).uniqueResult();
                            cantidad = Double.valueOf("1");
                            agregarServicioAListPresupuesto(cantidad, tbServicio, lista, false);
                            break;
                        case idOrigenConexionFisica_VEGETATIVA_PROYECTO:
                            //SI ES MASIVA AGREGAR EL SERVICIO DE APERTURA DE ALCANTARILLADO DE CONEXIONES MASIVAS
                            if(tbSolicitudServicio.getNumPredio() != null){
                                Parametro p = parametroServicioSolicitadoFactibilidad(s, tbSolicitudServicio.getNumSolicitud(), Parametro.IdTipoServicioT_DESAGUE.getInt(), 2);//2 = Hijo
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", p.getInt()).uniqueResult();
                                cantidad = Double.valueOf("1");
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, false);
                            }                            
                            break;
                        case idOrigenConexionFisica_ENDOGENA:
                            //SI ES MASIVA AGREGAR EL SERVICIO CONEXION ENDOGENA DE DESAGUE
                            if(tbSolicitudServicio.getNumPredio() != null){
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setParameter("numServicio", Parametro.SERVICIO_ConexionEndogenaDesague.getInt()).uniqueResult();
                                cantidad = Double.valueOf("1");
                                /*SI ES ENDOGENA EL PRECIO DEL SERVICIO ES INDICADO POR LA GOI AL MOMENTO DE REGISTRAR EL PROYECTO*/
                                TbPredio tbPredio = administrarPredioDAOLocal.buscarPredio_E(s, tbSolicitudServicio.getNumPredio());
                                TbProyectoConexiones proyectoDesague;
                                if(tbPredio != null && (proyectoDesague =tbPredio.getTbProyectoConexionesDesague())!=null){
                                    tbServicio.setPrecio(proyectoDesague.getCostoConexionDesague());
                                }                                                                
                                agregarServicioAListPresupuesto(cantidad, tbServicio, lista, false);
                            }
                            break;
                        default:
                            break;
                    }
                }
            }
        }
        return lista;
    }
    
    private void agregarServicioAListPresupuesto(Double cantidad, TbServicio tbServicio, List<TO_PresupuestoFactibilidadCalculado> listaPresupuesto, Boolean permiteEliminar){
        TO_PresupuestoFactibilidadCalculado topfc;
        if(cantidad != null){
            topfc = this.obtenerPresupuestoServicio(tbServicio, cantidad, permiteEliminar);
            if (topfc != null) {
                listaPresupuesto.add(topfc);
            }
        }
    }

    private void obtenerPresupuestoSegunDiametroRedMatriz(List<TO_PresupuestoFactibilidadCalculado> lista, BigDecimal diametroConexion, BigDecimal diametroConexionRed, String tipoRedMatriz, TbFactibilidad tbFactibilidad, Session s) {
        TO_PresupuestoFactibilidadCalculado topfc;
        Double cantidad = null;
        List<TbServicio> listaServicios = s.createNamedQuery("TbServicio.findByDiametroConexionyConexionRed", TbServicio.class)
                .setParameter("diametroConexion", diametroConexion)
                .setParameter("diametroConexionRed", diametroConexionRed)
            .getResultList();
        for (TbServicio tbServicio : listaServicios) {
            if (Parametro.idUnidadMedida_METROS_LINEALES.compare(tbServicio.getIdUnidadMedidaT())) {
                if (tipoRedMatriz.equals(Parametro.idTipoRed_AGUA.getVal())) {
                    cantidad = tbFactibilidad.getCoaguaLongitud();
                } else {
                    cantidad = tbFactibilidad.getCodesaLongitud();
                }

            } else 
                if(Parametro.idUnidadMedida_GLOBAL.compare(tbServicio.getIdUnidadMedidaT()) || Parametro.idUnidadMedida_UNIDAD.compare(tbServicio.getIdUnidadMedidaT())){
//                cantidad = Double.valueOf(Parametro.idUnidadMedida_UNIDAD.getVal());
                cantidad = Double.valueOf("1");//Por tratarse siempre de un servicio con Unidad de Medida UNIDAD
            }

            topfc = this.obtenerPresupuestoServicio(tbServicio, cantidad, true);
            if (topfc != null) {
                lista.add(topfc);
            }
        }
    }

    private TO_PresupuestoFactibilidadCalculado obtenerPresupuestoServicio(TbServicio tbServicio, Double cantidad, Boolean permiteEliminar) {
        TO_PresupuestoFactibilidadCalculado topfc = null;
        BigDecimal precio;
        if (tbServicio != null) {
            topfc = new TO_PresupuestoFactibilidadCalculado();
            topfc.setIdServicio(tbServicio.getNumServicio());
            topfc.setDescripcionServicio(tbServicio.getDescripcion());
            topfc.setPago(tbServicio.getFlagPago() ? "SI" : "NO");
            precio=tbServicio.getPrecio();
            if(tbServicio.getNumServicio()==10182 || tbServicio.getNumServicio()==10165){ //ampliacion de agua y desague
                //de acuerdo al diamentro
                 topfc.setCantidad(1.0);
                 precio=BigDecimal.valueOf(cantidad);
                 topfc.setPrecioTotal(precio);
            }else{
            topfc.setCantidad(cantidad);
                 BigDecimal cantidadEnBigDecimal = new BigDecimal(cantidad);
                 topfc.setPrecioTotal(precio.multiply(cantidadEnBigDecimal));
            }
            topfc.setUnidadMedida(Parametro.getUnidadMedida(tbServicio.getIdUnidadMedidaT()).getAbreviatura());
            topfc.setIdUnidadMedida(tbServicio.getIdUnidadMedidaT());
            topfc.setPrecioUnitario(precio);
            topfc.setPermiteEliminar(permiteEliminar);
        }
        return topfc;
    }
    
    @Override
    public Parametro parametroServicioSolicitadoFactibilidad(Session s, Long numSolicitud, Integer tipoServicio, Integer tipoPH) throws Exception {//tipoServicio 2 agua, 3 desague -- tipoPH 1 = Padre , 2 = Hijo
        Boolean continuar = true;
        Parametro parametro = null;
        TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = (TbSolicitudServiciosSolicitados) s.getNamedQuery("TbSolicitudServiciosSolicitados.findByNumSolicitudAndNumServicio").setParameter("numSolicitud", numSolicitud).setParameter("numServicio", Parametro.SERVICIO_ReaperturaConexionesNuevosClientes.getInt()).uniqueResult();
        if (tbSolicitudServiciosSolicitados != null) {
            if (tipoPH == 1) {//Padre
                parametro = (tipoServicio == Parametro.IdTipoServicioT_AGUA.getInt() ? Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAgua : Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAlcantarillado);
            } else {
                parametro = (tipoServicio == Parametro.IdTipoServicioT_AGUA.getInt() ? Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAguaProyecto : Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAlcantarilladoProyecto);
            }
            continuar = false;
//            System.out.println("Es Recupero usuarios 14.80");
        }
        if (continuar) {
            tbSolicitudServiciosSolicitados = (TbSolicitudServiciosSolicitados) s.getNamedQuery("TbSolicitudServiciosSolicitados.findByNumSolicitudAndNumServicio").setParameter("numSolicitud", numSolicitud).setParameter("numServicio", Parametro.SERVICIO_IncorporacionConexionMasiva.getInt()).uniqueResult();
            if (tbSolicitudServiciosSolicitados != null) {
                if (tipoPH == 1) {
                    parametro = (tipoServicio == Parametro.IdTipoServicioT_AGUA.getInt() ? Parametro.SERVICIO_IncorporacionServicioAgua : Parametro.SERVICIO_IncorporacionServicioAlcantarillado);
                } else {
                    parametro = (tipoServicio == Parametro.IdTipoServicioT_AGUA.getInt() ? Parametro.SERVICIO_IncorporacionServicioAguaConexionesMasiva : Parametro.SERVICIO_IncorporacionServicioAlcantarilladoConexionesMasiva);
                }
                continuar = false;
            }
        }
        if (continuar) {
            if (tipoPH == 1) {
                parametro = (tipoServicio == Parametro.IdTipoServicioT_AGUA.getInt() ? Parametro.SERVICIO_APERTURA_AGUA : Parametro.SERVICIO_APERTURA_ALCANTARILLADO);
            } else {
                parametro = (tipoServicio == Parametro.IdTipoServicioT_AGUA.getInt() ? Parametro.SERVICIO_AperturaDelServicioDeAguaDeConexionesMasivas : Parametro.SERVICIO_AperturaDelServicioDeAlcantarilladoDeConexionesMasivas);
            }
        }
        return parametro;
    }
    
}
