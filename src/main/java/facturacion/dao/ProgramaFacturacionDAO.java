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
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import pojo.CronogramaFacturacion;
import seguridad.servicios.ServicioUsuario;

/**
 *
 * 
 * @author pablojesus
 */
@Repository
public class ProgramaFacturacionDAO implements ProgramaFacturacionDAOLocal {
	
	@Autowired
    ServicioUsuario servicioUsuario;
	@Autowired
    private TbCronogramaFacturacionFacadeLocal tbCronogramaFacturacionFacadeLocal;
	@Autowired
    private TbPeriodoEstadoDistritoFacadeLocal tbPeriodoEstadoDistritoFacadeLocal;
	@Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
    
    @Override
    public void registrarCronograma(Session s, TbCronogramaFacturacion tbCronogramaFacturacion) throws RuntimeException {
    	
    	String hql = """
    		from TbCronogramaFacturacion as o 
    		where o.tbCronogramaFacturacionPK.anio = :anio
			and o.tbCronogramaFacturacionPK.mes = :mes 
			and o.tbCronogramaFacturacionPK.idProvincia = :idProvincia
			and o.tbCronogramaFacturacionPK.idDistrito = :idDistrito 
			and o.tbCronogramaFacturacionPK.ciclo = :ciclo""";
    	
        Query<TbCronogramaFacturacion> q = s.createQuery(hql, TbCronogramaFacturacion.class)
    		.setParameter("anio", tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getAnio())
    		.setParameter("mes", tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getMes())
    		.setParameter("idProvincia", tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getIdProvincia())
    		.setParameter("idDistrito", tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getIdDistrito())
    		.setParameter("ciclo", tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getCiclo());
        
        TbCronogramaFacturacion temp = q.uniqueResult();
        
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
        
        String hql = """
			from TbCronogramaFacturacion as o 
			where o.tbCronogramaFacturacionPK.anio = :anio
			and o.tbCronogramaFacturacionPK.mes = :mes 
			and o.tbCronogramaFacturacionPK.idProvincia = :idProvincia
			and o.tbCronogramaFacturacionPK.idDistrito = :idDistrito 
			and o.tbCronogramaFacturacionPK.ciclo = :ciclo
			and o.fechaInicioCiclo < :fechaInicioCiclo""";
        
        Query<TbCronogramaFacturacion> q = s.createQuery(hql, TbCronogramaFacturacion.class)
            .setParameter("anio", cronogramaFacturacion.getAnio())
            .setParameter("mes", cronogramaFacturacion.getMes())
            .setParameter("idProvincia", cronogramaFacturacion.getIdProvincia())
            .setParameter("idDistrito", cronogramaFacturacion.getIdDistrito())
            .setParameter("ciclo", cronogramaFacturacion.getCiclo())
            .setParameter("fechaInicioCiclo", cronogramaFacturacion.getFechaInicioCiclo());
        
        TbCronogramaFacturacion temp = q.uniqueResult();
        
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

    public void setTbCronogramaFacturacionFacadeLocal(TbCronogramaFacturacionFacadeLocal tbCronogramaFacturacionFacadeLocal) {
        this.tbCronogramaFacturacionFacadeLocal = tbCronogramaFacturacionFacadeLocal;
    }

    public TbCronogramaFacturacionFacadeLocal getTbCronogramaFacturacionFacadeLocal() {
        return tbCronogramaFacturacionFacadeLocal;
    }
    
    @Override
    public TbCronogramaFacturacion obtenerCronogramaPendiente(Session s, int idProvincia, int idDistrito, int idCiclo) {
        TbCronogramaFacturacion tbCronogramaFacturacion = null;
        
        String hql = """
			from TbCronogramaFacturacion as o 
			where o.tbCronogramaFacturacionPK.idProvincia=:tbCronogramaFacturacionPK.provincia
			and o.tbCronogramaFacturacionPK.idDistrito=:tbCronogramaFacturacionPK.distrito
			and o.tbCronogramaFacturacionPK.ciclo=:tbCronogramaFacturacionPK.ciclo
			and o.flagPendiente=:flag_pendiente""";
        
        List<TbCronogramaFacturacion> list = s.createQuery(hql, TbCronogramaFacturacion.class)
    		.setParameter("tbCronogramaFacturacionPK.provincia", idProvincia)
    		.setParameter("tbCronogramaFacturacionPK.distrito", idDistrito)
    		.setParameter("tbCronogramaFacturacionPK.ciclo", idCiclo)
    		.setParameter("flag_pendiente", true)
    		.list();
        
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