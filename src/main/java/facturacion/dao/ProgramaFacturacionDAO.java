/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.dao;

import comercial.dao.entity.TbCronogramaFacturacionFacadeLocal;
import comercial.dao.entity.TbPeriodoEstadoDistritoFacadeLocal;
import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeriodoEstadoDistritoPK;
import comercial.entity.TbPeriodoPK;
import exceptions.ExceptionCronogramaFacturacion;
import helper.OrdenaListas;
import java.math.BigDecimal;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.CronogramaFacturacion;
import seguridad.servicios.ServicioUsuario;

/**
 *
 * 
 * @author pablojesus
 */
public class ProgramaFacturacionDAO implements ProgramaFacturacionDAOLocal {
    @Autowired
    ServicioUsuario servicioUsuario;
    
    @Override
    public void registrarCronograma(Session s, TbCronogramaFacturacion tbCronogramaFacturacion) throws RuntimeException {
        Query q = s.createQuery("from TbCronogramaFacturacion as o where o.tbCronogramaFacturacionPK.anio=?"
                + "and o.tbCronogramaFacturacionPK.mes=? and o.tbCronogramaFacturacionPK.idProvincia=?"
                + "and o.tbCronogramaFacturacionPK.idDistrito=? and o.tbCronogramaFacturacionPK.ciclo=? ").setInteger(0, tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getAnio()).setInteger(1, tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getMes()).setInteger(2, tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getIdProvincia()).setInteger(3, tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getIdDistrito()).setInteger(4, tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getCiclo());
        TbCronogramaFacturacion temp = (TbCronogramaFacturacion) q.uniqueResult();
        if (temp != null) {
            throw new ExceptionCronogramaFacturacion("CRONOGRAMA FACTURACION YA SE ENCUENTRA REGISTRADO", ExceptionCronogramaFacturacion.Error.CRONOGRAMA_YA_EXISTE);
        } else {
            Transaction tx = s.beginTransaction();
            tx.begin();
            s.persist(tbCronogramaFacturacion);
            tx.commit();
        }
    }

    @Override
    public boolean buscarCicloAnteriorCronograma(Session s, CronogramaFacturacion cronogramaFacturacion) throws RuntimeException {
        boolean resultado = false;
        Query q = s.createQuery("from TbCronogramaFacturacion as o where o.tbCronogramaFacturacionPK.anio=?"
                + "and o.tbCronogramaFacturacionPK.mes<=? and o.tbCronogramaFacturacionPK.idProvincia=?"
                + "and o.tbCronogramaFacturacionPK.idDistrito=? and o.tbCronogramaFacturacionPK.ciclo=? and o.fechaInicioCiclo>= ?").
                setInteger(0, cronogramaFacturacion.getAnio()).
                setInteger(1, cronogramaFacturacion.getMes()).
                setInteger(2, cronogramaFacturacion.getIdProvincia()).
                setInteger(3, cronogramaFacturacion.getIdDistrito()).
                setInteger(4, cronogramaFacturacion.getCiclo()).
                setDate(5, cronogramaFacturacion.getFechaInicioCiclo());
        TbCronogramaFacturacion temp = (TbCronogramaFacturacion) q.uniqueResult();
        if (temp != null) {
            resultado = true;
        }
        return resultado;
    }

    @Override
    public void actualizarCronograma(Session s, TbCronogramaFacturacion tbCronogramaFacturacion) throws RuntimeException {
        tbCronogramaFacturacionFacadeLocal.edit(s, tbCronogramaFacturacion);
    }

    @Override
    public void eliminarCronograma(Session s, TbCronogramaFacturacion tbCronogramaFacturacion) throws RuntimeException {
        tbCronogramaFacturacionFacadeLocal.remove(s, tbCronogramaFacturacion);
    }

    @Override
    public TbCronogramaFacturacion buscarTbCronogramaFacturacionInmediatoAnterior(Session s, TbCronogramaFacturacionPK tbCronogramaFacturacionPK) {
        return tbCronogramaFacturacionFacadeLocal.buscarInmediatoAnterior(s, tbCronogramaFacturacionPK);
    }

    //<editor-fold defaultstate="collapsed" desc="set&get">
    public void setTbCronogramaFacturacionFacadeLocal(TbCronogramaFacturacionFacadeLocal tbCronogramaFacturacionFacadeLocal) {
        this.tbCronogramaFacturacionFacadeLocal = tbCronogramaFacturacionFacadeLocal;
    }

    public TbCronogramaFacturacionFacadeLocal getTbCronogramaFacturacionFacadeLocal() {
        return tbCronogramaFacturacionFacadeLocal;
    }
    //</editor-fold>   
    private TbCronogramaFacturacionFacadeLocal tbCronogramaFacturacionFacadeLocal;
    @Autowired
    private TbPeriodoEstadoDistritoFacadeLocal tbPeriodoEstadoDistritoFacadeLocal;
    @Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;

    @Override
    public TbCronogramaFacturacion obtenerCronogramaPendiente(Session s, int idProvincia, int idDistrito, int idCiclo) {
        TbCronogramaFacturacion tbCronogramaFacturacion = null;
        List<TbCronogramaFacturacion> list = s.createCriteria(TbCronogramaFacturacion.class).add(Restrictions.eq("tbCronogramaFacturacionPK.provincia", idProvincia)).add(Restrictions.eq("tbCronogramaFacturacionPK.distrito", idDistrito)).add(Restrictions.eq("tbCronogramaFacturacionPK.ciclo", idCiclo)).add(Restrictions.eq("flag_pendiente", true)).list();
        OrdenaListas.ordenarTbCronogramaFacturacion(list, true);
        if (!list.isEmpty()) {
            tbCronogramaFacturacion = list.get(0);
        }
        return tbCronogramaFacturacion;
    }

    @Override
    public void registrarEstadoPeriodoDistrito(Session s, TbPeriodoEstadoDistritoPK tbPeriodoEstadoDistritoPK) throws RuntimeException {
        TbPeriodoEstadoDistrito tbPeriodoEstadoDistrito = new TbPeriodoEstadoDistrito();
        tbPeriodoEstadoDistrito.setFlagIniciado(Boolean.TRUE);
        tbPeriodoEstadoDistrito.setFlagTerminado(Boolean.FALSE);
        tbPeriodoEstadoDistrito.setIdEstadoConsumos(1);
        tbPeriodoEstadoDistrito.setIdEstadoCortes(1);
        tbPeriodoEstadoDistrito.setIdEstadoFacturacion(1);
        tbPeriodoEstadoDistrito.setIdEstadoPrefacturacion(1);
        tbPeriodoEstadoDistrito.setIdEstadoTomaLecturas(1);
        tbPeriodoEstadoDistrito.setPorcentajeAvanceProceso(0);
        tbPeriodoEstadoDistrito.setTbPeriodoEstadoDistritoPK(tbPeriodoEstadoDistritoPK);
        tbPeriodoEstadoDistrito.setIdUsuarioRegistro(this.servicioUsuario.getDniUsuario());
        tbPeriodoEstadoDistritoFacadeLocal.create(s, tbPeriodoEstadoDistrito);
    }

    @Override
    public void registrarPeriodo(Session s, TbPeriodoPK tbPeriodoPK) {
        TbPeriodo tbPeriodo = new TbPeriodo();
        tbPeriodo.setFlagCerrado(Boolean.FALSE);
        tbPeriodo.setTbPeriodoPK(tbPeriodoPK);
        tbPeriodo.setTasaInteres(BigDecimal.ZERO);
        tbPeriodo.setFacturarInteres(Boolean.TRUE);
        tbPeriodoFacadeLocal.create(s, tbPeriodo);
    }

    @Override
    public TbCronogramaFacturacion obtenerCronograma(Session s, TbCronogramaFacturacionPK tbCronogramaFacturacionPK) {
        return tbCronogramaFacturacionFacadeLocal.find(s, tbCronogramaFacturacionPK);
    }
}
