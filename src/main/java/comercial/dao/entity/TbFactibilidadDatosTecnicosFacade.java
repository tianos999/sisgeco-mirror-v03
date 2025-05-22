/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbFactibilidadDatosTecnicos;
import comercial.helper.Parametro;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author luico
 */
public class TbFactibilidadDatosTecnicosFacade extends AbstractFacade<TbFactibilidadDatosTecnicos> implements TbFactibilidadDatosTecnicosFacadeLocal {

    public TbFactibilidadDatosTecnicosFacade() {
        super(TbFactibilidadDatosTecnicos.class);
    }

    @Override
    public List<Parametro> obtenerTipoPavimentoAgua(Session s, long numFactibilidad) {
        List<Parametro> listaTipo = null;
//        StringBuilder queryS = new StringBuilder();
//        queryS.append(" SELECT CASE ");
//        queryS.append(" WHEN o.aguaTipoPavimentoAsfaltico IS NOT NULL THEN ").append(Parametro.idTipoPavimento_ASFALTICO);
//        queryS.append(" WHEN o.aguaTipoPavimentoConcreto IS NOT NULL THEN ").append(Parametro.idTipoPavimento_CONCRETO);
//        queryS.append(" WHEN o.aguaTipoPavimentoMixto IS NOT NULL THEN ").append(Parametro.idTipoPavimento_MIXTO);
//        queryS.append(" WHEN o.aguaTipoPavimentoVeredaConcreto IS NOT NULL THEN ").append(Parametro.idTipoPavimento_VEREDA_CONCRETO);
//        queryS.append(" WHEN o.aguaTipoPavimentoSardinel IS NOT NULL THEN ").append(Parametro.idTipoPavimento_PAVIMENTO_SARDINEL);
//        queryS.append(" WHEN o.aguaTipoPavimentoBloquetas IS NOT NULL THEN ").append(Parametro.idTipoPavimento_BLOQUETAS);
//        queryS.append(" ELSE -1 ");
//        queryS.append(" END ");
//        queryS.append(" FROM TbFactibilidadDatosTecnicos AS o WHERE o.numFactibilidad = :numFactibilidad ");
//        Object uniqueResult = s.createQuery(queryS.toString()).setLong("numFactibilidad", numFactibilidad).uniqueResult();
//        if (uniqueResult != null) {
//            tipo = Parametro.getTipoPavimento(uniqueResult.toString());
//        }
        TbFactibilidadDatosTecnicos tfdt = (TbFactibilidadDatosTecnicos)s.createCriteria(TbFactibilidadDatosTecnicos.class)
                .add(Restrictions.eq("numFactibilidad", numFactibilidad)).uniqueResult();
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
//        StringBuilder queryS = new StringBuilder();
//        queryS.append(" SELECT CASE ");
//        queryS.append(" WHEN o.desagueTipoPavimentoAsfaltico IS NOT NULL THEN ").append(Parametro.idTipoPavimento_ASFALTICO);
//        queryS.append(" WHEN o.desagueTipoPavimentoConcreto IS NOT NULL THEN ").append(Parametro.idTipoPavimento_CONCRETO);
//        queryS.append(" WHEN o.desagueTipoPavimentoMixto IS NOT NULL THEN ").append(Parametro.idTipoPavimento_MIXTO);
//        queryS.append(" WHEN o.desagueTipoPavimentoVeredaConcreto IS NOT NULL THEN ").append(Parametro.idTipoPavimento_VEREDA_CONCRETO);
//        queryS.append(" WHEN o.desagueTipoPavimentoSardinel IS NOT NULL THEN ").append(Parametro.idTipoPavimento_PAVIMENTO_SARDINEL);
//        queryS.append(" WHEN o.desagueTipoPavimentoBloquetas IS NOT NULL THEN ").append(Parametro.idTipoPavimento_BLOQUETAS);
//        queryS.append(" ELSE -1 ");
//        queryS.append(" END ");
//        queryS.append(" FROM TbFactibilidadDatosTecnicos AS o WHERE o.numFactibilidad = :numFactibilidad ");
//        Object uniqueResult = s.createQuery(queryS.toString()).setLong("numFactibilidad", numFactibilidad).uniqueResult();
//        if (uniqueResult != null) {
//            tipo = Parametro.getTipoPavimento(uniqueResult.toString());
//        }
        TbFactibilidadDatosTecnicos tfdt = (TbFactibilidadDatosTecnicos)s.createCriteria(TbFactibilidadDatosTecnicos.class)
                .add(Restrictions.eq("numFactibilidad", numFactibilidad)).uniqueResult();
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
}
