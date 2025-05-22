/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConveniosSuministro;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Restrictions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author jacosta
 */
public class TbConveniosSuministroFacade extends AbstractFacade<TbConveniosSuministro> implements TbConveniosSuministroFacadeLocal {

    private static Logger verlog = LoggerFactory.getLogger(TbConveniosSuministroFacade.class);
    
    public TbConveniosSuministroFacade() {
        super(TbConveniosSuministro.class);
    }

    @Override
    public List<TbConveniosSuministro> buscarConvenioFactibilidad_NumInscripcion(Session s, Long numSuministro) throws RuntimeException {
//        TbConveniosSuministro tbConveniosSuministro = null;
        List<TbConveniosSuministro> lista;
        try {
            lista = s.createQuery("SELECT t from TbConveniosSuministro t INNER JOIN t.tbConvenio cc "
                    + " WHERE cc.idEstadoConvenioT = ? AND cc.idTipoConvenioT not in (?,?) AND "
                    + " t.numInscripcion =? order by t.idCorrConvenioSuministro desc")
                    .setString(0, Parametro.IdEstadoConvenio_ACTIVO.getVal())
                    .setString(1, Parametro.IdTipoConvenio_POR_DEUDA.getVal())
                    .setString(2, Parametro.IdTipoConvenio_POR_ENCARGATURA.getVal())
//                    .setString(1, Parametro.IdTipoConvenio_POR_DEUDA.getVal())
                    .setLong(3, numSuministro).list();
//            if(lista!=null && lista.size()>0){
//                tbConveniosSuministro = lista.get(0);
//            }
            
        } catch (RuntimeException e) {
            verlog.warn(e.toString(),e);
            throw e;
        }
        return lista;
    }

    @Override
    public List<TbConveniosSuministro> buscarConvenio_NumInscripcion(Session s, long numIncripcion) throws RuntimeException {
        List<TbConveniosSuministro> list = null;
        list = s.createCriteria(TbConveniosSuministro.class).add(Expression.eq("numInscripcion", numIncripcion)).list();
        return list;
    }

    @Override
    public TbConveniosSuministro buscarConvenio_NumInscripcionActivo(Session s, long numInscripcion) throws ExceptionComercial, RuntimeException {
        List<TbConveniosSuministro> list = null;
        list = s.createCriteria(TbConveniosSuministro.class)
                .add(Restrictions.eq("numInscripcion", numInscripcion))
                .createCriteria("tbConvenio")
                .add(Restrictions.eq("idEstadoConvenioT",Parametro.IdEstadoConvenio_ACTIVO.getVal()))
                .list();
        if (list.isEmpty()) { 
            return null;
        }
        if (list.size() > 1) {
            throw new ExceptionComercial("EXISTE MAS DE UN CONVENIO ACTIVO CON EL SUMINISTRO " + numInscripcion);
        }
        return list.get(0);
    }
}
