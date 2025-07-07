/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConceptos;
import comercial.entity.TbServicio;
import comercial.helper.Parametro;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.AliasToBeanResultTransformer;
import org.hibernate.type.IntegerType;
import to.TO_Servicio;

public class TbServicioFacade extends AbstractFacade<TbServicio> implements TbServicioFacadeLocal {

    public TbServicioFacade() {
        super(TbServicio.class);
    }

    @Override
    public List<TbServicio> buscarServiciosSolicitudSimple(Session s) {
        return s.createCriteria(TbServicio.class).add(Restrictions.eq("flagSolicitudSimple", true)).addOrder(Order.asc("numServicio")).list();
    }

    @Override
    public List<TbServicio> buscarServiciosClaseSinCosto(Session s) {
        return buscarServiciosPorClaseActividad(s, Parametro.IdClaseActividadServ_SIN_COSTO);
    }

    @Override
    public List<TbServicio> buscarServiciosClaseConCosto(Session s) {
        return buscarServiciosPorClaseActividad(s, Parametro.IdClaseActividadServ_CON_COSTO);
    }

    @Override
    public List<TbServicio> buscarServiciosClaseColateral(Session s) {
        return buscarServiciosPorClaseActividad(s, Parametro.IdClaseActividadServ_COLATERAL);
    }

    @Override
    public List<TbServicio> buscarServiciosClaseActividad(Session s) {
        return buscarServiciosPorClaseActividad(s, Parametro.IdClaseActividadServ_ACTIVIDAD);
    }

    private List<TbServicio> buscarServiciosPorClaseActividad(Session s, Parametro idClaseActividadServ) {
        List<TbServicio> listaServicios = null;
        List<TbServicio> listaServiciosConceptosHabilitados = null;
        listaServicios = s.getNamedQuery("TbServicio.findByIdClaseActividadT").setParameter("idClaseActividadT", idClaseActividadServ.getInt()).list();
        if(listaServicios != null && !listaServicios.isEmpty()){
            listaServiciosConceptosHabilitados = new ArrayList<TbServicio>(1);
            for(TbServicio tbServicio: listaServicios){
                if(tbServicio.getFlagHabilitado()) {
                    TbConceptos tbConceptos = tbServicio.getTbConceptos();
                    if(tbConceptos.isFlagHabilitado()){//SOLO SERVICIOS QUE SU CONCEPTO ESTA HABILITADO
                        listaServiciosConceptosHabilitados.add(tbServicio);
                    }
                }
            }
        }
        return listaServiciosConceptosHabilitados;
    }

    @Override
    public List<TbServicio> buscarActividadesPorServicio(Session s, int numServicio) {

        List<TbServicio> servicios = null;
        servicios = s.getNamedQuery("TbServicio.findByIdServicioPadre").setInteger("idServicioPadre", numServicio).list();
        return servicios;

    }
    
    @Override
    public List<TbServicio> buscarActividadesPorServicioYTipoServicio(Session s, int numServicio, String idTipoServicioT) {

        List<TbServicio> servicios;
        servicios = s.getNamedQuery("TbServicio.findByIdServicioPadreAndTipoServicio").setInteger("idServicioPadre", numServicio)
                .setString("idTipoServicioT", idTipoServicioT).list();
        return servicios;

    }

    @Override
    public TbServicio buscarServicioComoConcepto(Session s, long idConcepto) {
        TbServicio tbServicio = this.buscarServicioComoConcepto(s, idConcepto, Parametro.IdClaseActividadServ_FACTURACION_COLATERAL.getInt());
        return tbServicio;
    }
    
    private TbServicio buscarServicioComoConcepto(Session s, long idConcepto, Integer... clasesActividadServ) {
        String hql = "FROM TbServicio AS t WHERE t.tbConceptos.idConcepto = :idConcepto AND idClaseActividadT IN ( :idClaseActividadT )";
        Query query = s.createQuery(hql)
                .setLong("idConcepto", idConcepto)
                .setParameterList("idClaseActividadT", clasesActividadServ, IntegerType.INSTANCE);
        TbServicio tbServicio = (TbServicio) query.uniqueResult();
        return tbServicio;
    }
    
    @Override
    public List<TbServicio> buscarServicios(Session s, Integer... numServicios) {
        List<TbServicio> servicios = null;
        servicios = s.getNamedQuery("TbServicio.findByNumServicios").setParameterList("numServicios", numServicios, IntegerType.INSTANCE).list();
        return servicios;
    }
    
    @Override
    public TbConceptos obtenerConceptoDeServicio(Session s, Integer idServicio){
        Criteria filtro = s.createCriteria(TbServicio.class);
        filtro.add(Restrictions.eq("numServicio", idServicio));
        filtro.createAlias("tbConceptos","con");
        
        filtro.setProjection(Projections.projectionList()
                .add(Projections.property("con.idConcepto"), "idConcepto")
                .add(Projections.property("con.descripcion"), "descripcion")
                .add(Projections.property("con.imponible"), "imponible"));
        
        filtro.setResultTransformer(new AliasToBeanResultTransformer(TbConceptos.class));
        
        filtro.setMaxResults(1);
        return (TbConceptos) filtro.uniqueResult();
    }

    @Override
    public List<TO_Servicio> obtenerServiciosParaComprobantePago(Session s) {
        //Se agrega IdClaseActividadServ_ACTIVIDAD 06/07/2021 a pedido de GC
        return obtenerServiciosPorClase(s,Parametro.IdClaseActividadServ_CON_COSTO.getInt(),Parametro.IdClaseActividadServ_COLATERAL.getInt(),Parametro.IdClaseActividadServ_FACTURACION_COLATERAL.getInt(),Parametro.IdClaseActividadServ_ACTIVIDAD.getInt());
    }
    
    @Override
    public List<TO_Servicio> obtenerServiciosPorClase(Session s, Integer... idsClaseActividadServ){
        Criteria filtro = s.createCriteria(TbServicio.class);
        filtro.add(Restrictions.in("idClaseActividadT", idsClaseActividadServ));        
        filtro.createAlias("tbConceptos","con");
        filtro.add(Restrictions.eq("con.flagHabilitado", true));
        filtro.setProjection(Projections.projectionList()
                .add(Projections.property("numServicio"), "id")
                .add(Projections.property("descripcion"), "descripcion")
                .add(Projections.property("con.imponible"), "imponible"));
        
        filtro.setResultTransformer(new AliasToBeanResultTransformer(TO_Servicio.class));

        return filtro.list();
    }
}
