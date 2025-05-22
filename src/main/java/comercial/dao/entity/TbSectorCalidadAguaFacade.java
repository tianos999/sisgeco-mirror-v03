/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSectorCalidadAgua;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author jacostap
 */
public class TbSectorCalidadAguaFacade extends AbstractFacade<TbSectorCalidadAgua> implements TbSectorCalidadAguaFacadeLocal{
    public TbSectorCalidadAguaFacade(){
        super(TbSectorCalidadAgua.class);
    }
    
    @Override
    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbSectorCalidadAgua> lista = s.createCriteria(TbSectorCalidadAgua.class).add(Expression.eq("tbDistrito.tbDistritoPK.idProvincia", idProvincia)).add(Expression.eq("tbDistrito.tbDistritoPK.idDistrito", idDistrito)).setFetchMode("tbDistrito", FetchMode.JOIN).list();
        return lista;
    }

    @Override
    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s, int idProvincia) throws RuntimeException {
        List<TbSectorCalidadAgua> lista = s.createCriteria(TbSectorCalidadAgua.class).add(Expression.eq("tbDistrito.tbDistritoPK.idProvincia", idProvincia)).setFetchMode("tbDistrito", FetchMode.JOIN).list();
        return lista;
    }

    @Override
    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s) throws RuntimeException {
        List<TbSectorCalidadAgua> lista = s.createCriteria(TbSectorCalidadAgua.class).setFetchMode("tbDistrito", FetchMode.JOIN).list();
        return lista;
    }

    @Override
    public TbSectorCalidadAgua buscarSectorCalidadAguaByNumSector(Session s, int numSectorCalidadAgua) throws RuntimeException {
        TbSectorCalidadAgua tbSectorCalidadAgua = (TbSectorCalidadAgua) s.createCriteria(TbSectorCalidadAgua.class).add(Restrictions.eq("idCorrSectorCalidadAgua", numSectorCalidadAgua))
                .uniqueResult();
        return tbSectorCalidadAgua;
    }

    @Override
    public void guardarSectorCalidadAgua(Session s, TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException {
        s.saveOrUpdate(tbSectorCalidadAgua);
        s.flush();
        if (tbSectorCalidadAgua.getNumSectorCalidadAguaSunass()== 0) {
            tbSectorCalidadAgua.setNumSectorCalidadAguaSunass(tbSectorCalidadAgua.getIdCorrSectorCalidadAgua());
            s.saveOrUpdate(tbSectorCalidadAgua);
            s.flush();
        }
    }

}
