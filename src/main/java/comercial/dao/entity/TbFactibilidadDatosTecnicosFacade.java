package comercial.dao.entity;

import comercial.entity.TbFactibilidadDatosTecnicos;
import comercial.helper.Parametro;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author luico
 */
@Repository
public class TbFactibilidadDatosTecnicosFacade extends AbstractFacade<TbFactibilidadDatosTecnicos> implements TbFactibilidadDatosTecnicosFacadeLocal {

    public TbFactibilidadDatosTecnicosFacade() {
        super(TbFactibilidadDatosTecnicos.class);
    }

    @Override
    public List<Parametro> obtenerTipoPavimentoAgua(Session s, long numFactibilidad) {
        List<Parametro> listaTipo = null;
        
        String hql = """
        		FROM TbFactibilidadDatosTecnicos tfdt 
        		WHERE tfdt.numFactibilidad = :numFactibilidad""";
        
        TbFactibilidadDatosTecnicos tfdt = (TbFactibilidadDatosTecnicos) s.createQuery(hql, TbFactibilidadDatosTecnicos.class)
                .setParameter("numFactibilidad", numFactibilidad)
                .uniqueResult();
                
        if(tfdt != null){
            listaTipo = new ArrayList<Parametro>();
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_ASFALTICO, tfdt.getAguaTipoPavimentoAsfaltico(), listaTipo);
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_CONCRETO, tfdt.getAguaTipoPavimentoConcreto(), listaTipo);
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_MIXTO, tfdt.getAguaTipoPavimentoMixto(), listaTipo);
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_VEREDA_CONCRETO, tfdt.getAguaTipoPavimentoVeredaConcreto(), listaTipo);
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_PAVIMENTO_SARDINEL, tfdt.getAguaTipoPavimentoSardinel(), listaTipo);
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_BLOQUETAS, tfdt.getAguaTipoPavimentoBloquetas(), listaTipo);
        }
        return listaTipo;
    }       
    
    @Override
    public List<Parametro> obtenerTipoPavimentoDesague(Session s, long numFactibilidad) {
        List<Parametro> listaTipo = null;
        
        String hql = """
				FROM TbFactibilidadDatosTecnicos tfdt 
				WHERE tfdt.numFactibilidad = :numFactibilidad""";
        
        TbFactibilidadDatosTecnicos tfdt = (TbFactibilidadDatosTecnicos) s.createQuery(hql, TbFactibilidadDatosTecnicos.class)
    		.setParameter("numFactibilidad", numFactibilidad)
    		.uniqueResult();
        
        if(tfdt != null){
            listaTipo = new ArrayList<Parametro>();
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_ASFALTICO, tfdt.getDesagueTipoPavimentoAsfaltico(), listaTipo);
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_CONCRETO, tfdt.getDesagueTipoPavimentoConcreto(), listaTipo);
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_MIXTO, tfdt.getDesagueTipoPavimentoMixto(), listaTipo);
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_VEREDA_CONCRETO, tfdt.getDesagueTipoPavimentoVeredaConcreto(), listaTipo);
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_PAVIMENTO_SARDINEL, tfdt.getDesagueTipoPavimentoSardinel(), listaTipo);
            agregarTipoPavimentoALista(Parametro.idTipoPavimento_BLOQUETAS, tfdt.getDesagueTipoPavimentoBloquetas(), listaTipo);
        }
        return listaTipo;
    }
    
    private void agregarTipoPavimentoALista(Parametro parametro, Double cantTipoPavimento, List<Parametro> listaTipo){
        if(cantTipoPavimento != null){
            listaTipo.add(parametro);
        }
    }

	@Override
	public List<TbFactibilidadDatosTecnicos> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
