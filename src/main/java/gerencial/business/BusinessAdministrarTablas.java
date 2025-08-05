/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gerencial.business;

import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.entity.TbConsumosExtras;
import comercial.entity.TbMetasZonales;
import comercial.entity.TbParametros;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbZonal;
import comercial.entity.TbZonalCoordinadorComercial;
import comercial.entity.TbZonalJefe;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import gerencial.dao.AdministrarTablasDAOLocal;
import helper.Fecha;
import helper.Utiles_Convert_Entidad_TO;
import helperWeb.NombreCampo;
import java.math.BigDecimal;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pojo.entity.TableBeanBinding_IngresosDiariosPorZonal;
import pojo.entity.mac_TableBeanBinding_IngresosDiariosPorZonales;
import pojo.entity.mac_TableBeanBinding_MetasIngresosDiariosPorZonales;
import seguridad.servicios.ServicioUsuario;
import to.TO_ConsumosExtras;
import to.TO_IngresosDiariosMetasPorZonales;
import to.TO_MetasZonales;

/**
 *
 * @author test
 */
@Service("businessAdministrarTablasGerencial")
public class BusinessAdministrarTablas implements BusinessAdministrarTablasLocal{
	
	private static Logger verlog = LoggerFactory.getLogger(BusinessAdministrarTablas.class);
	
	@Autowired
	AdministrarTablasDAOLocal administrarTablasDAOLocal;
	@Autowired
	private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
	@Autowired
	private ServicioUsuario servicioUsuario;

	public AdministrarTablasDAOLocal getAdministrarTablasDAOLocal() {
	    return administrarTablasDAOLocal;
	}

    public void setAdministrarTablasDAOLocal(AdministrarTablasDAOLocal administrarTablasDAOLocal) {
        this.administrarTablasDAOLocal = administrarTablasDAOLocal;
    }

    @Override
    public TbZonalJefe registrarTbZonalJefe(TbZonalJefe tbZonalJefe) throws Exception{
        Session s=null;
        try{
            s = Sesion.getSesionComercial();
            tbZonalJefe=administrarTablasDAOLocal.registrarTbZonalJefe(s,tbZonalJefe);
        }catch(Exception e){
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
        return tbZonalJefe;
    }    
    
    @Override
    public TbZonalCoordinadorComercial registrarTbZonalCoordinadorComercial(TbZonalCoordinadorComercial tbZonalCoordinadorComercial)throws Exception{
        Session s=null;
        try{
            s = Sesion.getSesionComercial();
            tbZonalCoordinadorComercial=administrarTablasDAOLocal.registrarTbZonalCoordinadorComercial(s,tbZonalCoordinadorComercial);
        }catch(Exception e){
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
        return tbZonalCoordinadorComercial;
    }    
    
    @Override
    public void eliminarTbZonalJefe(TbZonalJefe tbZonalJefe) throws Exception{
        Session s=null;
        try{
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.eliminarTbZonalJefe(s,tbZonalJefe);
        }catch(Exception e){
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public void eliminarTbZonalCoordinadorComercial(TbZonalCoordinadorComercial tbZonalCoordinadorComercial)throws Exception{
        Session s=null;
        try{
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.eliminarTbZonalCoordinadorComercial(s,tbZonalCoordinadorComercial);
        }catch(Exception e){
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public TbZonalJefe buscarTbZonalJefe(Long id) throws Exception {
        Session s = null;
        TbZonalJefe tbZonalJefe;
        try {
            s = Sesion.getSesionComercial();
            tbZonalJefe = administrarTablasDAOLocal.buscarTbZonalJefe(s,id);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZonalJefe;
    }
    
    @Override
    public TbZonalCoordinadorComercial buscarTbZonalCoordinadorComercial(Long idCorrTbZonalCoordinadorComercial)throws Exception{
        Session s = null;
        TbZonalCoordinadorComercial tbZonalCoordinadorComercial;
        try {
            s = Sesion.getSesionComercial();
            tbZonalCoordinadorComercial = administrarTablasDAOLocal.buscarTbZonalCoordinadorComercial(s,idCorrTbZonalCoordinadorComercial);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZonalCoordinadorComercial;
    }
    
    @Override
    public TbZonal registrarTbZonal(TbZonal tbZonal)throws Exception{
        Session s=null;
        try {
            s=Sesion.getSesionComercial();
            tbZonal=administrarTablasDAOLocal.registrarTbZonal(s, tbZonal);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZonal;
        
    }
    
    @Override
    public void eliminarTbZonal(TbZonal tbZonal)throws Exception{
        Session s=null;
        try {
            s=Sesion.getSesionComercial();
            administrarTablasDAOLocal.eliminarTbZonal(s, tbZonal);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public TbZonal buscarTbZonal(Long id) throws Exception {
        Session s = null;
        TbZonal tbZonal;
        try {
            s = Sesion.getSesionComercial();
            tbZonal = administrarTablasDAOLocal.buscarTbZonal(s,id);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZonal;
    }
    
    @Override
    public void registrarTbPeriodo(TbPeriodo tbPeriodo)throws Exception {
        Session s=null;
        try {
            s=Sesion.getSesionComercial();
            s.saveOrUpdate(tbPeriodo);
            s.flush();
            actualizarParametroTAM(tbPeriodo, s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        
    }
    
    @Override
    public List<TO_MetasZonales> buscarMetasZonales(Integer mes, Integer anio)throws Exception{
        Session s=null;
        List<TO_MetasZonales> lista;
        try {
            s=Sesion.getSesionComercial();
            List<TbMetasZonales> metas = administrarTablasDAOLocal.buscarMetasZonalesPorPeriodo(s, mes, anio);
            lista = Utiles_Convert_Entidad_TO.convierteListMetasZonalATO(metas);
            if(lista.isEmpty())throw new ExceptionComercial("NO EST&Aacute;N REGISTRADAS LAS METAS ZONALES PARA EL PERIODO "+String.format("%02d", mes) + "-" + anio+". PROCEDA A REGISTRARLAS");
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public void registrarMetasZonales(Integer mes, Integer anio, List<TO_MetasZonales> listaMetas)throws Exception{
        Session s=null;
        Transaction tx = null;
        List<TbMetasZonales> metas;
        try {
            s=Sesion.getSesionComercial();   
            tx = s.beginTransaction();
            tx.begin();
            validarPeriodoMetasZonales(s, anio, mes);
            metas = administrarTablasDAOLocal.buscarMetasZonalesPorPeriodo(s, mes, anio);
            validarSiMetasExisten(anio, mes, metas);  
            guardarMetasZonales(s, anio, mes, listaMetas);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public void actualizarMetasZonales(Integer mes, Integer anio, List<TO_MetasZonales> listaMetas)throws Exception{
        Session s=null;
        Transaction tx = null;
        List<TbMetasZonales> metas;
        try {
            s=Sesion.getSesionComercial();   
            tx = s.beginTransaction();
            tx.begin();
            metas = administrarTablasDAOLocal.buscarMetasZonalesPorPeriodo(s, mes, anio);
            validarPeriodoMetasZonales(s, anio, mes);             
            actualizarMetasZonales(s, anio, mes, metas, listaMetas);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    private void validarPeriodoMetasZonales(Session s, Integer anio, Integer mes)throws Exception{
        TbPeriodo periodo = tbPeriodoFacadeLocal.find(s, new TbPeriodoPK(anio, mes));
        if(periodo==null)throw new ExceptionComercial("EL PERIODO "+String.format("%02d", mes) + "-" + anio+" NO EXISTE");
        if(periodo.getFlagCerrado())throw new ExceptionComercial("EL PERIODO "+String.format("%02d", mes) + "-" + anio+" EST&Aacute; CERRADO");
    }
    
    private void validarSiMetasExisten(Integer anio, Integer mes, List<TbMetasZonales> metas)throws Exception{        
        if(metas!=null && !metas.isEmpty()){
            throw new ExceptionComercial("LAS METAS ZONALES DEL PERIODO "+String.format("%02d", mes) + "-" + anio+" YA EXISTEN");
        }
    }
    
    private void guardarMetasZonales(Session s, Integer anio, Integer mes, List<TO_MetasZonales> listaMetas)throws Exception{
        TbMetasZonales meta;
        for(TO_MetasZonales toMeta:listaMetas){
            meta = new TbMetasZonales();
            meta.setTbZonal(new TbZonal(toMeta.getIdCorrZonal()));
            meta.setPeriodoAnio(anio);
            meta.setPeriodoMes(mes);
            meta.setMetaCobranzaPlanOperativo(toMeta.getMetaCobranzaPlanOperativo());
            meta.setMetaCobranzaPmo(toMeta.getMetaCobranzaPMO());
            meta.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            meta.setFechaRegistro(new Fecha().getDate());
            s.persist(meta);
        }
    }
    
    private void actualizarMetasZonales(Session s, Integer anio, Integer mes, List<TbMetasZonales> lista, List<TO_MetasZonales> listaMetas)throws Exception{        
        TO_MetasZonales toMeta;
        for(TbMetasZonales tbMeta:lista){
            toMeta = getMetaDeListaTOMetas(listaMetas, tbMeta);
            if(toMeta != null){
                tbMeta.setMetaCobranzaPlanOperativo(toMeta.getMetaCobranzaPlanOperativo());
                tbMeta.setMetaCobranzaPmo(toMeta.getMetaCobranzaPMO());
                s.merge(tbMeta);
            }else{
                TbZonal zonal = tbMeta.getTbZonal();
                throw new ExceptionComercial("NO EXISTEN METAS PARA LA ZONAL "+zonal.getIdCorrZonal()+" - "+zonal.getDescripcionZonal()
                +" EN EL PERIODO "+String.format("%02d", mes) + "-" + anio);
            }            
        }
    }
    
    private TO_MetasZonales getMetaDeListaTOMetas(List<TO_MetasZonales> lista, TbMetasZonales tbMeta){
        for(TO_MetasZonales toMeta: lista){
            if(toMeta.getIdCorrZonal().compareTo(tbMeta.getTbZonal().getIdCorrZonal())==0){
                return toMeta;
            }
        }
        return null;
    }
    
    @Override
    public List<TO_ConsumosExtras> buscarConsumosExtras(Integer mes, Integer anio, Integer idProvincia, String idMotivoConsumo) throws Exception {
        Session s = null;
        List<TO_ConsumosExtras> lista;
        try {
            s = Sesion.getSesionComercial();
            
            String hql = "select * from f_obtener_consumos_extras(" + mes + "," + anio + "," + idProvincia + ",'" + (idMotivoConsumo).trim() + "')";
            
            lista = s.createQuery(hql)
                .setResultTransformer(Transformers.aliasToBean(TO_ConsumosExtras.class))
                .list();
            
            if (lista.isEmpty()) {
                throw new ExceptionComercial("NO SE ECNOTRARON DATOS CON LOS PARÁMETROS INGRESADOS");
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public void registrarConsumosExtras(Integer mes, Integer anio,Integer idProvincia,String idMotivoConsumo, List<TO_ConsumosExtras> listaConsumos)throws Exception{
        Session s=null;
        Transaction tx = null;
        List<TbMetasZonales> metas;
        try {
            s=Sesion.getSesionComercial();   
            tx = s.beginTransaction();
            tx.begin();
            for (TO_ConsumosExtras consumosExtras : listaConsumos) {
            	
            	String hql = """
            		from TbConsumosExtras 
            		where idProvincia = :idProvincia 
            		and idDistrito = :idDistrito 
            		and idMotivoConsumoT = :idMotivoConsumoT 
            		and anio = :anio 
            		and mes = :mes""";
            	
                TbConsumosExtras tbConsumosExtras = (TbConsumosExtras) s.createQuery(hql, TbConsumosExtras.class)
            		.setParameter("idProvincia", idProvincia)
            		.setParameter("idDistrito", consumosExtras.getIdDistrito())
                    .setParameter("idMotivoConsumoT", idMotivoConsumo)
                    .setParameter("anio", anio)
                    .setParameter("mes", mes)
                    .uniqueResult();
                
                if (tbConsumosExtras != null) {
                    if (!tbConsumosExtras.getConsumoExtra().equals(consumosExtras.getCantidad())) {
                        tbConsumosExtras.setConsumoExtra(consumosExtras.getCantidad());
                        tbConsumosExtras.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                        tbConsumosExtras.setFechaRegistro(new Fecha().getDate());
                        s.merge(tbConsumosExtras);
                    }
                } else {
                    tbConsumosExtras = new TbConsumosExtras();
                    tbConsumosExtras.setIdProvincia(idProvincia);
                    tbConsumosExtras.setIdDistrito(consumosExtras.getIdDistrito());
                    tbConsumosExtras.setIdMotivoConsumoT(idMotivoConsumo);
                    tbConsumosExtras.setConsumoExtra(consumosExtras.getCantidad());
                    tbConsumosExtras.setAnio(anio);
                    tbConsumosExtras.setMes(mes);
                    tbConsumosExtras.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                    tbConsumosExtras.setFechaRegistro(new Fecha().getDate());
                    s.persist(tbConsumosExtras);
                }
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public TO_IngresosDiariosMetasPorZonales obtenerTO_IngresosDiariosMetasPorZonales(int anio, int mes) throws Exception {
        TO_IngresosDiariosMetasPorZonales tO_IngresosDiariosMetasPorZonales = null;
        List<mac_TableBeanBinding_IngresosDiariosPorZonales> listaIngresosDiariosPorZonales;
        List<mac_TableBeanBinding_MetasIngresosDiariosPorZonales> listaMetasIngresosDiariosPorZonales;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaIngresosDiariosPorZonales = s.createNamedQuery("mac_TableBeanBinding_IngresosDiariosPorZonales.getIngresosDiariosPorZonales", mac_TableBeanBinding_IngresosDiariosPorZonales.class)
        		.setParameter("anio", anio)
        		.setParameter("mes", mes)
        		.list();
            
            listaMetasIngresosDiariosPorZonales = s.createNamedQuery("mac_TableBeanBinding_MetasIngresosDiariosPorZonales.getMetasIngresosDiariosPorZonales", mac_TableBeanBinding_MetasIngresosDiariosPorZonales.class)
        		.setParameter("anio", anio)
        		.setParameter("mes", mes)
        		.list();
            
            tO_IngresosDiariosMetasPorZonales = new TO_IngresosDiariosMetasPorZonales();
            tO_IngresosDiariosMetasPorZonales.setListaIngresosDiariosPorZonales(listaIngresosDiariosPorZonales);
            tO_IngresosDiariosMetasPorZonales.setListaMetasIngresosDiariosPorZonales(listaMetasIngresosDiariosPorZonales);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_IngresosDiariosMetasPorZonales;
    }
    
    private void actualizarParametroTAM(TbPeriodo tbPeriodo, Session s)throws Exception {
        if(tbPeriodo != null){
            BigDecimal bigDecimalZero = BigDecimal.ZERO;
            BigDecimal tasaInteres = tbPeriodo.getTasaInteres();
            if(tasaInteres.compareTo(bigDecimalZero)>0){
                TbParametros tbParametros = s.createNamedQuery("TbParametros.findByIdParametro", TbParametros.class)
                    .setParameter("idParametro", NombreCampo.TAM)
                    .uniqueResult();
                
                if(tbParametros != null){
                    tbParametros.setValor(tasaInteres.toString());
                    s.merge(tbParametros);
                    s.flush();
                }
            }
        }
    }
    
    @Override
    public List<TableBeanBinding_IngresosDiariosPorZonal> obternerIngresosDiariosPorZonalDiaAnterior() throws Exception {
        Session s = null;
        List<TableBeanBinding_IngresosDiariosPorZonal> listaIngresosDiariosPorZonal;
        try {
            s = Sesion.getSesionComercial();
            listaIngresosDiariosPorZonal = s.createNamedQuery("TableBeanBinding_IngresosDiariosPorZonal.spIngresosDiariosPorZonalDiaAnterior", TableBeanBinding_IngresosDiariosPorZonal.class)
        		.list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaIngresosDiariosPorZonal;
    }
}
