/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.bussiness;  

import catastro.dao.AdministrarTablasDAOLocal;
import comercial.dao.entity.TbPeriodoEstadoDistritoFacadeLocal;
import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.entity.TbCiclo;
import comercial.entity.TbCicloPK;
import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeriodoEstadoDistritoPK;
import comercial.entity.TbPeriodoPK;
import comercial.helper.Sesion;
import exceptions.ExceptionCronogramaFacturacion;
import facturacion.dao.ProgramaFacturacionDAOLocal;
import helper.Fecha;
import helper.Funciones;
import java.util.Calendar;
import java.util.Date;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.CronogramaFacturacion;
import seguridad.servicios.ServicioUsuario;

/**
 *
 * @author jacosta
 */
public class AdministrarCronogramaFacturacionBusiness implements AdministrarCronogramaFacturacionBusinessLocal {

    private ProgramaFacturacionDAOLocal programaFacturacionDAOLocal;
    @Autowired
    private AdministrarTablasDAOLocal administrarTablasDAOLocal;
    @Autowired
    private TbPeriodoEstadoDistritoFacadeLocal tbPeriodoEstadoDistritoFacadeLocal;
    @Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
    @Autowired
    ServicioUsuario servicioUsuario;
    private static Logger verlog = LoggerFactory.getLogger(AdministrarCronogramaFacturacionBusiness.class);

    public ProgramaFacturacionDAOLocal getProgramaFacturacionDAOLocal() {
        return programaFacturacionDAOLocal;
    }

    public void setProgramaFacturacionDAOLocal(ProgramaFacturacionDAOLocal programaFacturacionDAOLocal) {
        this.programaFacturacionDAOLocal = programaFacturacionDAOLocal;
    }

    @Override
    public void registrarCronogramaFacturacion(CronogramaFacturacion cronogramaFacturacion) throws ExceptionCronogramaFacturacion, Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            evaluarRegistrarCronogramaFacturacion(s, cronogramaFacturacion);
            evaluarRegistrarPeriodo(s, cronogramaFacturacion);
            evaluarRegistrarEstadoPeriodoDistrito(s, cronogramaFacturacion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void evaluarRegistrarCronogramaFacturacion(Session s, CronogramaFacturacion cronogramaFacturacion) {
        if (programaFacturacionDAOLocal.buscarCicloAnteriorCronograma(s, cronogramaFacturacion)) {
            throw new ExceptionCronogramaFacturacion("YA EXISTE UN INICIO DE CICLO CON FECHA : " + new Fecha(cronogramaFacturacion.getFechaInicioCiclo(), Fecha.DATE_FORMAT_DEFAULT).getFecha());
        }
        evaluarCicloCronograma(s, cronogramaFacturacion);
//        evaluarCoherenciaCronograma(cronogramaFacturacion, null);
        TbCronogramaFacturacion tbCronogramaFacturacion = convertirTOATbCronogramaFacturacion(cronogramaFacturacion);
        tbCronogramaFacturacion.setFlagPendiente(true);
        tbCronogramaFacturacion.setFechaAcuerdo(Calendar.getInstance().getTime());
        tbCronogramaFacturacion.setIdUsuarioRegistro(this.servicioUsuario.getDniUsuario());
        programaFacturacionDAOLocal.registrarCronograma(s, tbCronogramaFacturacion);
        verlog.debug("CRONOGRAMA REGISTRADO");
    }

    private void evaluarRegistrarEstadoPeriodoDistrito(Session s, CronogramaFacturacion cronogramaFacturacion) {
        TbPeriodoEstadoDistritoPK tbPeriodoEstadoDistritoPK = new TbPeriodoEstadoDistritoPK();
        tbPeriodoEstadoDistritoPK.setIdCiclo(cronogramaFacturacion.getCiclo());
        tbPeriodoEstadoDistritoPK.setIdPeriodoAnio(cronogramaFacturacion.getAnio());
        tbPeriodoEstadoDistritoPK.setIdPeriodoMes(cronogramaFacturacion.getMes());
        tbPeriodoEstadoDistritoPK.setIdDistritoCiclo(cronogramaFacturacion.getIdDistrito());
        tbPeriodoEstadoDistritoPK.setIdProvinciaCiclo(cronogramaFacturacion.getIdProvincia());
        TbPeriodoEstadoDistrito tbPeriodoEstadoDistrito = tbPeriodoEstadoDistritoFacadeLocal.find(s, tbPeriodoEstadoDistritoPK);
        if (tbPeriodoEstadoDistrito != null) {
            verlog.debug("YA EXISTE UN REGISTRO DE PERIODO ESTADO DISTRITO : " + tbPeriodoEstadoDistritoPK);
        } else {
            programaFacturacionDAOLocal.registrarEstadoPeriodoDistrito(s, tbPeriodoEstadoDistritoPK);
            verlog.debug("PERIODO ESTADO DISTRITO REGISTRADO");
        }
    }

    private void evaluarRegistrarPeriodo(Session s, CronogramaFacturacion cronogramaFacturacion) {
        TbPeriodoPK tbPeriodoPK = new TbPeriodoPK();
        tbPeriodoPK.setIdPeriodoAnio(cronogramaFacturacion.getAnio());
        tbPeriodoPK.setIdPeriodoMes(cronogramaFacturacion.getMes());
        TbPeriodo tbPeriodo = tbPeriodoFacadeLocal.find(s, tbPeriodoPK);
        if (tbPeriodo != null) {
            verlog.debug("YA EXISTE UN REGISTRO DE PERIODO : " + tbPeriodoPK);
        } else {
            programaFacturacionDAOLocal.registrarPeriodo(s, tbPeriodoPK);
            verlog.debug("PERIODO REGISTRADO");
        }
    }

    private TbCronogramaFacturacion convertirTOATbCronogramaFacturacion(CronogramaFacturacion cronogramaFacturacion) {
        TbCronogramaFacturacion tbCronogramaFacturacion = new TbCronogramaFacturacion();
        TbCronogramaFacturacionPK tbCronogramaFacturacionPK = new TbCronogramaFacturacionPK();
        tbCronogramaFacturacionPK.setAnio(cronogramaFacturacion.getAnio());
        tbCronogramaFacturacionPK.setMes(cronogramaFacturacion.getMes());
        tbCronogramaFacturacionPK.setIdDistrito(cronogramaFacturacion.getIdDistrito());
        tbCronogramaFacturacionPK.setIdProvincia(cronogramaFacturacion.getIdProvincia());
        tbCronogramaFacturacionPK.setCiclo(cronogramaFacturacion.getCiclo());

        tbCronogramaFacturacion.setFechaInicioTomaLecturas(cronogramaFacturacion.getFechaInicioTomaLecturas());
        tbCronogramaFacturacion.setFechaFinTomaLecturas(cronogramaFacturacion.getFechaFinTomaLecturas());
        tbCronogramaFacturacion.setFechaFacturacion(cronogramaFacturacion.getFechaFacturacion());
        tbCronogramaFacturacion.setFechaInicioCortes(cronogramaFacturacion.getFechaInicioCortes());
        tbCronogramaFacturacion.setFechaFinCortes(cronogramaFacturacion.getFechaFinCortes());
        tbCronogramaFacturacion.setFechaInicioCiclo(cronogramaFacturacion.getFechaInicioCiclo());
        tbCronogramaFacturacion.setFechaFinCiclo(cronogramaFacturacion.getFechaFinCiclo());
        tbCronogramaFacturacion.setFechaAcuerdo(cronogramaFacturacion.getFechaAcuerdo());
        tbCronogramaFacturacion.setFlagPendiente(cronogramaFacturacion.isFlagPendiente());
        tbCronogramaFacturacion.setFechaVencimientoRecibos(cronogramaFacturacion.getFechaVencimientoRecibos());
        tbCronogramaFacturacion.setFechaVencimientoRecibosConvenio(cronogramaFacturacion.getFechaVencimientoRecibosConvenio());
        tbCronogramaFacturacion.setFechaInicioEmisionRecibos(cronogramaFacturacion.getFechaInicioEmisionRecibos());
        tbCronogramaFacturacion.setFechaFinEmisionRecibos(cronogramaFacturacion.getFechaFinEmisionRecibos());
        tbCronogramaFacturacion.setTbCronogramaFacturacionPK(tbCronogramaFacturacionPK);

        return tbCronogramaFacturacion;
    }

    private void evaluarCicloCronograma(Session s, CronogramaFacturacion cf) {
        evaluarCicloCronograma(s, cf.getIdProvincia(), cf.getIdDistrito(), cf.getCiclo());
    }

    private void evaluarCicloCronograma(Session s, int idProvincia, int idDistrito, int idCiclo) {
        TbCicloPK tbCicloPK = new TbCicloPK();
        tbCicloPK.setIdCiclo(idCiclo);
        tbCicloPK.setIdDistritoCiclo(idDistrito);
        tbCicloPK.setIdProvinciaCiclo(idProvincia);
        TbCiclo tbCiclo = administrarTablasDAOLocal.buscarTbCiclo(s, tbCicloPK);
        if (tbCiclo == null) {
            throw new ExceptionCronogramaFacturacion("EL CICLO NO EXISTE", ExceptionCronogramaFacturacion.Error.NO_EXISTE_CICLO);
        }
    }

    private void evaluarCoherenciaFechas(Date fechaHoy, Date fechaUp, Date fechaOrig, String nombreFecha) {
        //nuevo
        if (fechaOrig == null) {
            //fecha para evaluar debe ser mayo o igual a hoy
            if (fechaHoy.after(fechaUp)) {
                verlog.warn("REGISTRAR CRONOGRAMA. hoy {} pretendiente {}", fechaHoy, fechaUp);
                throw new ExceptionCronogramaFacturacion(nombreFecha + " NO PUEDE SER MENOR A HOY");
            }
        } //edicion
        else {
            // si fecha original es anterior a hoy entonces la fecha para actualizar y la original deben ser iguales
            if (fechaOrig.before(fechaHoy)) {
                if (!fechaOrig.equals(fechaUp)) {
                    verlog.warn("ACTUALIZAR CRONOGRAMA. hoy {} original {}", fechaHoy, fechaOrig);
                    verlog.warn("ACTUALIZAR CRONOGRAMA. original {} pretendiente {}", fechaOrig, fechaUp);
                    throw new ExceptionCronogramaFacturacion(nombreFecha + " NO SE PUEDE ACTUALIZAR SU VALOR DE " + new Fecha(fechaOrig).getFecha() + " A " + new Fecha(fechaOrig).getFecha());
                }
            } // si la fecha original es posterior o igual a hoy
            else {
                if (fechaHoy.after(fechaUp)) {
                    verlog.warn("ACTUALIZAR CRONOGRAMA. hoy {} original {}", fechaHoy, fechaOrig);
                    verlog.warn("ACTUALIZAR CRONOGRAMA. hoy {} pretendiente {}", fechaHoy, fechaUp);
                    throw new ExceptionCronogramaFacturacion(nombreFecha + " NO PUEDE SER MENOR A HOY");
                }
            }
        }
    }

    private void evaluarCoherenciaCronograma(CronogramaFacturacion cronogramaFacturacion, TbCronogramaFacturacion tbCronogramaFacturacion) {
        Calendar instance = Calendar.getInstance();
        Funciones.setHoraCero(instance);
        Date fechaHoy = instance.getTime(), fechaUp = null, fechaOrig = null;
        String nombreFecha = null;

        fechaOrig = (tbCronogramaFacturacion == null) ? null : tbCronogramaFacturacion.getFechaFacturacion();
        fechaUp = cronogramaFacturacion.getFechaFacturacion();
        nombreFecha = "FECHA DE FACTURACION";
        evaluarCoherenciaFechas(fechaHoy, fechaUp, fechaOrig, nombreFecha);

        fechaOrig = (tbCronogramaFacturacion == null) ? null : tbCronogramaFacturacion.getFechaFinCiclo();
        fechaUp = cronogramaFacturacion.getFechaFinCiclo();
        nombreFecha = "FECHA DE FIN DE CICLO";
        evaluarCoherenciaFechas(fechaHoy, fechaUp, fechaOrig, nombreFecha);

        fechaOrig = (tbCronogramaFacturacion == null) ? null : tbCronogramaFacturacion.getFechaFinCortes();
        fechaUp = cronogramaFacturacion.getFechaFinCortes();
        nombreFecha = "FECHA DE FIN DE CORTES";
        evaluarCoherenciaFechas(fechaHoy, fechaUp, fechaOrig, nombreFecha);

        fechaOrig = (tbCronogramaFacturacion == null) ? null : tbCronogramaFacturacion.getFechaFinEmisionRecibos();
        fechaUp = cronogramaFacturacion.getFechaFinEmisionRecibos();
        nombreFecha = "FECHA DE FIN DE EMISION DE RECIBOS";
        evaluarCoherenciaFechas(fechaHoy, fechaUp, fechaOrig, nombreFecha);

        fechaOrig = (tbCronogramaFacturacion == null) ? null : tbCronogramaFacturacion.getFechaFinTomaLecturas();
        fechaUp = cronogramaFacturacion.getFechaFinTomaLecturas();
        nombreFecha = "FECHA DE FIN DE TOMA DE LECTURAS";
        evaluarCoherenciaFechas(fechaHoy, fechaUp, fechaOrig, nombreFecha);

        fechaOrig = (tbCronogramaFacturacion == null) ? null : tbCronogramaFacturacion.getFechaInicioCiclo();
        fechaUp = cronogramaFacturacion.getFechaInicioCiclo();
        nombreFecha = "FECHA DE INICIO DE CICLO";
        evaluarCoherenciaFechas(fechaHoy, fechaUp, fechaOrig, nombreFecha);

        fechaOrig = (tbCronogramaFacturacion == null) ? null : tbCronogramaFacturacion.getFechaInicioCortes();
        fechaUp = cronogramaFacturacion.getFechaInicioCortes();
        nombreFecha = "FECHA DE INICIO DE CORTES";
        evaluarCoherenciaFechas(fechaHoy, fechaUp, fechaOrig, nombreFecha);

        fechaOrig = (tbCronogramaFacturacion == null) ? null : tbCronogramaFacturacion.getFechaInicioEmisionRecibos();
        fechaUp = cronogramaFacturacion.getFechaInicioEmisionRecibos();
        nombreFecha = "FECHA DE INICIO DE EMISION DE RECIBOS";
        evaluarCoherenciaFechas(fechaHoy, fechaUp, fechaOrig, nombreFecha);

        fechaOrig = (tbCronogramaFacturacion == null) ? null : tbCronogramaFacturacion.getFechaInicioTomaLecturas();
        fechaUp = cronogramaFacturacion.getFechaInicioTomaLecturas();
        nombreFecha = "FECHA DE INICIO DE TOMA DE LECTURAS";
        evaluarCoherenciaFechas(fechaHoy, fechaUp, fechaOrig, nombreFecha);

        fechaOrig = (tbCronogramaFacturacion == null) ? null : tbCronogramaFacturacion.getFechaVencimientoRecibos();
        fechaUp = cronogramaFacturacion.getFechaVencimientoRecibos();
        nombreFecha = "FECHA DE VENCIMIENTO DE RECIBOS";
        evaluarCoherenciaFechas(fechaHoy, fechaUp, fechaOrig, nombreFecha);

        fechaOrig = (tbCronogramaFacturacion == null) ? null : tbCronogramaFacturacion.getFechaVencimientoRecibosConvenio();
        fechaUp = cronogramaFacturacion.getFechaVencimientoRecibosConvenio();
        nombreFecha = "FECHA DE VENCIMIENTO DE RECIBOS DE CONVENIO";
        evaluarCoherenciaFechas(fechaHoy, fechaUp, fechaOrig, nombreFecha);
        //

        if (cronogramaFacturacion.getFechaInicioTomaLecturas().before(cronogramaFacturacion.getFechaInicioCiclo())) {
            verlog.warn("CRONOGRAMA. inicio toma lecturas {} inicio ciclo {}", cronogramaFacturacion.getFechaInicioTomaLecturas(), cronogramaFacturacion.getFechaInicioCiclo());
            throw new ExceptionCronogramaFacturacion("FECHA INICIO DE TOMA DE LECTURAS NO PUEDE SER MENOR A FECHA DE INICIO DE CICLO");
        }
        if (cronogramaFacturacion.getFechaInicioTomaLecturas().after(cronogramaFacturacion.getFechaFinTomaLecturas())) {
            verlog.warn("CRONOGRAMA. inicio toma lecturas {}  fin toma lecturas {}", cronogramaFacturacion.getFechaInicioTomaLecturas(), cronogramaFacturacion.getFechaFinTomaLecturas());
            throw new ExceptionCronogramaFacturacion("FECHA TOMA DE TOMA DE LECTURAS NO PUEDE SER MENOR A FECHA INICIO DE TOMA DE LECTURAS");
        }
        if (cronogramaFacturacion.getFechaFinTomaLecturas().after(cronogramaFacturacion.getFechaFacturacion())) {
            verlog.warn("CRONOGRAMA. fin toma lecturas {}  facturacion {}", cronogramaFacturacion.getFechaFinTomaLecturas(), cronogramaFacturacion.getFechaFacturacion());
            throw new ExceptionCronogramaFacturacion("FECHA FACTURACION  NO PUEDE SER MAYOR A FECHA FIN TOMA DE LECTURAS");
        }
        if (cronogramaFacturacion.getFechaVencimientoRecibos().before(cronogramaFacturacion.getFechaFacturacion())) {
            verlog.warn("CRONOGRAMA. vencimiento recibos {}  facturacion {}", cronogramaFacturacion.getFechaVencimientoRecibos(), cronogramaFacturacion.getFechaFacturacion());
            throw new ExceptionCronogramaFacturacion("FECHA VENCIMIENTO DE RECIBOS NO PUEDE SER MENOR A FECHA DE FACTURACION");
        }
        if (cronogramaFacturacion.getFechaVencimientoRecibosConvenio().before(cronogramaFacturacion.getFechaFacturacion())) {
            verlog.warn("CRONOGRAMA. vencimiento recibos con convenio {}  facturacion {}", cronogramaFacturacion.getFechaVencimientoRecibosConvenio(), cronogramaFacturacion.getFechaFacturacion());
            throw new ExceptionCronogramaFacturacion("FECHA VENCIMIENTO DE RECIBOS CON CONVENIO NO PUEDE SER MENOR A FECHA DE FACTURACION");
        }
        if (cronogramaFacturacion.getFechaVencimientoRecibos().before(cronogramaFacturacion.getFechaVencimientoRecibosConvenio())) {
            verlog.warn("CRONOGRAMA. vencimiento recibos {}  vencimiento recibos con convenio {}", cronogramaFacturacion.getFechaVencimientoRecibos(), cronogramaFacturacion.getFechaVencimientoRecibosConvenio());
            throw new ExceptionCronogramaFacturacion("FECHA VENCIMIENTO DE RECIBOS NO PUEDE SER MENOR A FECHA DE VENCIMIENTO DE RECIBOS CON CONVENIO");
        }
        if (cronogramaFacturacion.getFechaInicioCortes().before(cronogramaFacturacion.getFechaInicioCiclo())) {
            verlog.warn("CRONOGRAMA. inicio cortes {}  inicio ciclo {}", cronogramaFacturacion.getFechaInicioCortes(), cronogramaFacturacion.getFechaInicioCiclo());
            throw new ExceptionCronogramaFacturacion("FECHA INICIO DE CORTES NO PUEDE SER MENOR A FECHA DE INICIO DE CICLO");
        }
        if (cronogramaFacturacion.getFechaInicioCortes().after(cronogramaFacturacion.getFechaFinCortes())) {
            verlog.warn("CRONOGRAMA. inicio cortes {}  fin cortes {}", cronogramaFacturacion.getFechaInicioCortes(), cronogramaFacturacion.getFechaFinCortes());
            throw new ExceptionCronogramaFacturacion("FECHA FIN DE CORTES NO PUEDE SER MENOR A FECHA INICIO DE CORTES");
        }
        if (cronogramaFacturacion.getFechaFinCiclo().before(cronogramaFacturacion.getFechaFinCortes())) {
            verlog.warn("CRONOGRAMA. fin tciclo {}  fin cortes {}", cronogramaFacturacion.getFechaFinCiclo(), cronogramaFacturacion.getFechaFinCortes());
            throw new ExceptionCronogramaFacturacion("FECHA FIN DE CICLO NO PUEDE SER MENOR A FECHA FIN DE CORTES");
        }
        if (cronogramaFacturacion.getFechaFinCiclo().before(cronogramaFacturacion.getFechaVencimientoRecibos())) {
            verlog.warn("CRONOGRAMA. fin ciclo {}  vencimiento recibos {}", cronogramaFacturacion.getFechaFinCiclo(), cronogramaFacturacion.getFechaVencimientoRecibos());
            throw new ExceptionCronogramaFacturacion("FECHA FIN DE CICLO NO PUEDE SER MENOR A FECHA VENCIMIENTO DE RECIBOS");
        }
    }

    @Override
    public void actualizarCronograma(CronogramaFacturacion cronogramaFacturacion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            evaluarCicloCronograma(s, cronogramaFacturacion);

            TbCronogramaFacturacionPK tbCronogramaFacturacionPK = new TbCronogramaFacturacionPK();
            tbCronogramaFacturacionPK.setAnio(cronogramaFacturacion.getAnio());
            tbCronogramaFacturacionPK.setMes(cronogramaFacturacion.getMes());
            tbCronogramaFacturacionPK.setCiclo(cronogramaFacturacion.getCiclo());
            tbCronogramaFacturacionPK.setIdProvincia(cronogramaFacturacion.getIdProvincia());
            tbCronogramaFacturacionPK.setIdDistrito(cronogramaFacturacion.getIdDistrito());
            TbCronogramaFacturacion tbCronogramaFacturacion = programaFacturacionDAOLocal.obtenerCronograma(s, tbCronogramaFacturacionPK);            
            if (tbCronogramaFacturacion == null) {
                throw new ExceptionCronogramaFacturacion("NO EXISTE CRONOGRAMA ESPECIFICADO PARA SU ACTUALIZACION", ExceptionCronogramaFacturacion.Error.NO_EXISTE_CRONOGRAMA);
            }            
//            evaluarCoherenciaCronograma(cronogramaFacturacion, tbCronogramaFacturacion);

            tbCronogramaFacturacion.setFechaInicioTomaLecturas(cronogramaFacturacion.getFechaInicioTomaLecturas());
            tbCronogramaFacturacion.setFechaFinTomaLecturas(cronogramaFacturacion.getFechaFinTomaLecturas());
            tbCronogramaFacturacion.setFechaFacturacion(cronogramaFacturacion.getFechaFacturacion());
            tbCronogramaFacturacion.setFechaInicioCortes(cronogramaFacturacion.getFechaInicioCortes());
            tbCronogramaFacturacion.setFechaFinCortes(cronogramaFacturacion.getFechaFinCortes());
            tbCronogramaFacturacion.setFechaInicioCiclo(cronogramaFacturacion.getFechaInicioCiclo());
            tbCronogramaFacturacion.setFechaFinCiclo(cronogramaFacturacion.getFechaFinCiclo());
            tbCronogramaFacturacion.setFechaVencimientoRecibos(cronogramaFacturacion.getFechaVencimientoRecibos());
            tbCronogramaFacturacion.setFechaVencimientoRecibosConvenio(cronogramaFacturacion.getFechaVencimientoRecibosConvenio());
            tbCronogramaFacturacion.setFechaInicioEmisionRecibos(cronogramaFacturacion.getFechaInicioEmisionRecibos());
            tbCronogramaFacturacion.setFechaFinEmisionRecibos(cronogramaFacturacion.getFechaFinEmisionRecibos());
            tbCronogramaFacturacion.setTbCronogramaFacturacionPK(tbCronogramaFacturacionPK);

            programaFacturacionDAOLocal.actualizarCronograma(s, tbCronogramaFacturacion);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void eliminarCronograma(TbCronogramaFacturacion tbCronogramaFacturacion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            programaFacturacionDAOLocal.eliminarCronograma(s, tbCronogramaFacturacion);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TbCronogramaFacturacion obtenerCronograma(TbCronogramaFacturacionPK tbCronogramaFacturacionPK) {
        Session s = null;
        TbCronogramaFacturacion tbCronogramaFacturacion = null;
        try {
            s = Sesion.getSesionComercial();
            evaluarCicloCronograma(s, tbCronogramaFacturacionPK.getIdProvincia(), tbCronogramaFacturacionPK.getIdDistrito(), tbCronogramaFacturacionPK.getCiclo());
            tbCronogramaFacturacion = programaFacturacionDAOLocal.obtenerCronograma(s, tbCronogramaFacturacionPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCronogramaFacturacion;
    }

    @Override
    public TbCronogramaFacturacion buscarTbCronogramaFacturacionInmediatoAnteriorPosible(TbCronogramaFacturacionPK tbCronogramaFacturacionPK) {
        Session s = null;
        TbCronogramaFacturacion tbCronogramaFacturacionAnterior = null;
        try {
            s = Sesion.getSesionComercial();
            tbCronogramaFacturacionAnterior = programaFacturacionDAOLocal.buscarTbCronogramaFacturacionInmediatoAnterior(s, tbCronogramaFacturacionPK);
            
            if (tbCronogramaFacturacionAnterior != null) {
                TbCronogramaFacturacionPK tbCronogramaFacturacionPKAnterior = tbCronogramaFacturacionAnterior.getTbCronogramaFacturacionPK();
                int dif = (tbCronogramaFacturacionPK.getAnio() - tbCronogramaFacturacionPKAnterior.getAnio()) * 12 + (tbCronogramaFacturacionPK.getMes() - tbCronogramaFacturacionPKAnterior.getMes());
                Calendar c = Calendar.getInstance();
                
                c.setTime(tbCronogramaFacturacionAnterior.getFechaFacturacion());
                c.add(Calendar.MONTH, dif);
                tbCronogramaFacturacionAnterior.setFechaFacturacion(c.getTime());
                
                c.setTime(tbCronogramaFacturacionAnterior.getFechaFinCiclo());
                c.add(Calendar.MONTH, dif);
                tbCronogramaFacturacionAnterior.setFechaFinCiclo(c.getTime());
                
                c.setTime(tbCronogramaFacturacionAnterior.getFechaFinCortes());
                c.add(Calendar.MONTH, dif);
                tbCronogramaFacturacionAnterior.setFechaFinCortes(c.getTime());
                
                c.setTime(tbCronogramaFacturacionAnterior.getFechaFinEmisionRecibos());
                c.add(Calendar.MONTH, dif);
                tbCronogramaFacturacionAnterior.setFechaFinEmisionRecibos(c.getTime());
                
                c.setTime(tbCronogramaFacturacionAnterior.getFechaFinTomaLecturas());
                c.add(Calendar.MONTH, dif);
                tbCronogramaFacturacionAnterior.setFechaFinTomaLecturas(c.getTime());
                
                c.setTime(tbCronogramaFacturacionAnterior.getFechaInicioCiclo());
                c.add(Calendar.MONTH, dif);
                tbCronogramaFacturacionAnterior.setFechaInicioCiclo(c.getTime());
                
                c.setTime(tbCronogramaFacturacionAnterior.getFechaInicioCortes());
                c.add(Calendar.MONTH, dif);
                tbCronogramaFacturacionAnterior.setFechaInicioCortes(c.getTime());
                
                c.setTime(tbCronogramaFacturacionAnterior.getFechaInicioEmisionRecibos());
                c.add(Calendar.MONTH, dif);
                tbCronogramaFacturacionAnterior.setFechaInicioEmisionRecibos(c.getTime());
                
                c.setTime(tbCronogramaFacturacionAnterior.getFechaInicioTomaLecturas());
                c.add(Calendar.MONTH, dif);
                tbCronogramaFacturacionAnterior.setFechaInicioTomaLecturas(c.getTime());
                
                c.setTime(tbCronogramaFacturacionAnterior.getFechaVencimientoRecibos());
                c.add(Calendar.MONTH, dif);
                tbCronogramaFacturacionAnterior.setFechaVencimientoRecibos(c.getTime());
                
                c.setTime(tbCronogramaFacturacionAnterior.getFechaVencimientoRecibosConvenio());
                c.add(Calendar.MONTH, dif);
                tbCronogramaFacturacionAnterior.setFechaVencimientoRecibosConvenio(c.getTime());
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCronogramaFacturacionAnterior;
    }

    @Override
    public TbCronogramaFacturacion obtenerCronogramaFacturacionAnterior(TbCronogramaFacturacion tbCronogramaFacturacion) {
        TbCronogramaFacturacion tbCronogramaFacturacionAnterior = null;
        int anio = tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getAnio();
        int mes = tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getMes();
        int provincia = tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getIdProvincia();
        int distrito = tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getIdDistrito();
        int ciclo = tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getCiclo();
        if (--mes == 0) {
            anio--;
            mes = 12;
        }
        TbCronogramaFacturacionPK tbCronogramaFacturacionPK = new TbCronogramaFacturacionPK(anio, mes, provincia, distrito, ciclo);
        tbCronogramaFacturacionAnterior = obtenerCronograma(tbCronogramaFacturacionPK);


        return tbCronogramaFacturacionAnterior;
    }
}
