package comercial.dao.entity;

import static comercial.dao.entity.AbstractFacade.verlog;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbProblema;
import comercial.entity.TbReclamo;
import comercial.entity.TbSeguimientoProblema;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import pojo.entity.TableBeanBinding_Problemas_Para_Finalizar;

/**
 *
 * @author test
 */
@Repository
public class TbProblemaFacade extends AbstractFacade<TbProblema> implements TbProblemaFacadeLocal{

    public TbProblemaFacade() {
        super(TbProblema.class);
    }
    
    @Override
    public String finalizarProcesoProblemaAutomatico(Session s) throws Exception {
        
        System.out.println("LISTO PARA FINALIZAR PROBLEMA");
        List<TableBeanBinding_Problemas_Para_Finalizar> listaProblemasParaFinalizar = buscarProblemasParaFinalizar(s);        
        for (TableBeanBinding_Problemas_Para_Finalizar problema : listaProblemasParaFinalizar) {
            TbProblema tbProblema = (TbProblema) s.get(TbProblema.class, problema.getId_corr_tb_problemas());
            finalizarProcesoProblema(s, tbProblema, problema.getDias_transcurridos_conformidad_notificada());                        
        }
        return "SE FINALIZARON " + listaProblemasParaFinalizar.size() + " PROBLEMA(S) AUTOMÓTICAMENTE";        
    }  
    
    @Override
    public List<TableBeanBinding_Problemas_Para_Finalizar> buscarProblemasParaFinalizar(Session s)throws Exception{
        List<TableBeanBinding_Problemas_Para_Finalizar> listaProblemasParaFinalizar = null;
        
        try {
          
            // parametrizado para luego poder traer listas
            listaProblemasParaFinalizar = s.createNamedQuery("TableBeanBinding_Problemas_Para_Finalizar.buscar_problemas_para_finalizar", TableBeanBinding_Problemas_Para_Finalizar.class)
                .setParameter("param01", 0)
                .setParameter("param02", 0)
                .setParameter("param03", 0)
                .setParameter("param04", null)
                .setParameter("param05", null)
                .list();
            
            System.out.println("TableBeanBinding_Problemas_Para_Finalizar: " + listaProblemasParaFinalizar.size());
        } catch (Exception ex) {
            verlog.error("Error buscarProblemasParaFinalizar: " + ex.getMessage(), ex);
            throw ex;
        }
        return listaProblemasParaFinalizar;
    }
    
    @Override
    public void finalizarProcesoProblema(Session s, TbProblema tbProblema, Integer diasTranscurridosConformidadNotificada) throws Exception {
        
        Date fecha = Calendar.getInstance().getTime();
        atenderProblema(s, tbProblema, fecha);
        derivarProblemaFinalizado(s, tbProblema, diasTranscurridosConformidadNotificada, fecha);
        registrarComportamientoComercialFinalizacionProblema(s, tbProblema, diasTranscurridosConformidadNotificada, fecha);
    }
        
    public void atenderProblema(Session s, TbProblema tbProblema, Date fecha){
        tbProblema.setFlagPendiente(Boolean.FALSE);
        tbProblema.setFechaFinalizado(fecha);
        tbProblema.setFlagFinalizadoAutomatico(Boolean.TRUE);
        s.merge(tbProblema);
        s.flush();
    }
        
    public void derivarProblemaFinalizado(Session s, TbProblema tbProblema, Integer diasTranscurridosConformidadNotificada, Date fecha) {        
        TbSeguimientoProblema tbSeguimientoProblema = new TbSeguimientoProblema();
        TbSeguimientoProblema tbSeguimientoProblemaUltimo = buscarUltimoSeguimientoProblema(s, tbProblema.getIdCorrTbProblemas());
        String tareaAreaActual = "SE FINALIZÓ EL PROCESO DEL PROBLEMA Nro " + tbProblema.getIdCorrTbProblemas() + " PORQUE VENCÍO EL PLAZO DE 3 DÍAS PARA RESPONDER ATENCIÓN" + " (" + diasTranscurridosConformidadNotificada + " DIA(S))";
        // AHORA A PESAR QUE YA ESTA EN CLIENTE SE GENERARA MOVIMIENTO DE FINALIZACION PARA TENER SEGUIMEINTO ASI LO HAYAN ENVIADO A CLIENTE
        //if (!Parametro.IdArea_CLIENTE.getVal().equals(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT())) {
            if (!Parametro.IdArea_COMERCIALIZACION.getVal().equals(tbSeguimientoProblemaUltimo.getIdAreaSiguienteT())) {
                tbSeguimientoProblema.setTbProblema(tbProblema);
                tbSeguimientoProblema.setFechaTareaRealizada(fecha);
                tbSeguimientoProblema.setIdAreaActualT(tbSeguimientoProblemaUltimo.getIdAreaSiguienteT());
                tbSeguimientoProblema.setTareaAreaActual(tareaAreaActual);
                tbSeguimientoProblema.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                tbSeguimientoProblema.setTareaAreaSiguiente("INFORMAR A CLIENTE. (DERIVACIÓN AUTOMÁTICA)");
                tbSeguimientoProblema.setFechaSeguimiento(fecha);
                tbSeguimientoProblema.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
                s.persist(tbSeguimientoProblema);
                s.flush();
            }
            //DERIVAMOS A CLIENTE            
            tbSeguimientoProblema = new TbSeguimientoProblema();
            tbSeguimientoProblema.setTbProblema(tbProblema);
            tbSeguimientoProblema.setFechaTareaRealizada(fecha);
            tbSeguimientoProblema.setIdAreaActualT(Parametro.IdArea_COMERCIALIZACION.getVal());
            tbSeguimientoProblema.setTareaAreaActual("INFORMAR A CLIENTE. " + tareaAreaActual);
            tbSeguimientoProblema.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
            tbSeguimientoProblema.setTareaAreaSiguiente("ARCHIVAR PROBLEMA. (DERIVACIÓN AUTOMÁTICA)");
            tbSeguimientoProblema.setFechaSeguimiento(fecha);
            tbSeguimientoProblema.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
            s.persist(tbSeguimientoProblema);
            s.flush();
            tbProblema.setNumSeguimientoUlt(Integer.parseInt(tbSeguimientoProblema.getIdCorrSeguimientoProblemas().toString()));
            tbProblema.setFechaSeguimientoUlt(fecha);
            s.merge(tbProblema);
            s.flush();
                    
    }
    
    //Copiado de ProblemaDao.java
    public TbSeguimientoProblema buscarUltimoSeguimientoProblema(Session s, long numProblema) {
        
        String hql = """
			FROM TbSeguimientoProblema t
			WHERE t.tbProblema.idCorrTbProblemas = :tbProblema.idCorrTbProblemas
			ORDER BY t.idCorrSeguimientoProblemas DESC
			""";
    	
        Query<TbSeguimientoProblema> criteria = s.createQuery(hql, TbSeguimientoProblema.class)
    		.setParameter("tbProblema.idCorrTbProblemas", numProblema)
			.setMaxResults(1);
    		
        TbSeguimientoProblema tbSeguimientoProblema = (TbSeguimientoProblema) criteria.uniqueResult();
        return tbSeguimientoProblema;
    }
    
    private void registrarComportamientoComercialFinalizacionProblema(Session s, TbProblema tbProblema, Integer diasTranscurridosConformidadNotificada, Date fecha) throws Exception {
        if(tbProblema.getTbSuministro() != null) {            
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();            
            comportamientoComercial.setDescripcion("PROBLEMA Nro " + tbProblema.getIdCorrTbProblemas()+ " FINALIZÓ PORQUE VENCÍO EL PLAZO DE 3 DÍAS PARA RESPONDER ATENCIÓN " + " (" + diasTranscurridosConformidadNotificada + " DIA(S)) (AUTOMATICO)");
            comportamientoComercial.setFechaProceso(fecha);
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_FINALIZACION_PROBLEMA.getVal());
            comportamientoComercial.setNumAnexo(tbProblema.getIdCorrTbProblemas().toString());
            comportamientoComercial.setTbSuministro(tbProblema.getTbSuministro());
            s.persist(comportamientoComercial);
            s.flush();
        }
    }
    
    @Override
    public void verificarTieneQueja(TbProblema tbProblema) {
        if (tbProblema == null) throw new ExceptionComercial("PROBLEMA NO EXISTE.");
        if (Boolean.TRUE.equals(tbProblema.getFlagTieneQueja()) && !Boolean.TRUE.equals(tbProblema.getFlagQuejaAtendida())) throw new ExceptionComercial("PROBLEMA TIENE LA QUEJA Nro " + tbProblema.getIdCorrQueja() + " EN CURSO");
    }

	@Override
	public List<TbProblema> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
