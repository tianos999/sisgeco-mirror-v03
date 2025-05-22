/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRutaAvanceMedicion;
import comercial.entity.TbRutaAvanceMedicionPK;
import java.util.HashMap;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;

/**
 *
 * @author jacosta
 */
public class TbRutaAvanceMedicionFacade extends AbstractFacade<TbRutaAvanceMedicion> implements TbRutaAvanceMedicionFacadeLocal {

    public TbRutaAvanceMedicionFacade() {
        super(TbRutaAvanceMedicion.class);
    }

    @Override
    public TbRutaAvanceMedicion buscarTbRutaAvanceMedicion(Session s, TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException {
        TbRutaAvanceMedicion tbRutaAvanceMedicion = null;
        HashMap<String, Object> mapa = new HashMap<String, Object>();
        try {

            mapa.put("tbRutaAvanceMedicionPK.idProvinciaCiclo", tbRutaAvanceMedicionPK.getIdProvinciaCiclo());
            mapa.put("tbRutaAvanceMedicionPK.idDistritoCiclo", tbRutaAvanceMedicionPK.getIdDistritoCiclo());
            mapa.put("tbRutaAvanceMedicionPK.idCiclo", tbRutaAvanceMedicionPK.getIdCiclo());
            mapa.put("tbRutaAvanceMedicionPK.numCorrRutaLectura", tbRutaAvanceMedicionPK.getNumCorrRutaLectura());
            mapa.put("tbRutaAvanceMedicionPK.idPeriodoAnio", tbRutaAvanceMedicionPK.getIdPeriodoAnio());
            mapa.put("tbRutaAvanceMedicionPK.idPeriodoMes", tbRutaAvanceMedicionPK.getIdPeriodoMes());
            Criteria criteria = s.createCriteria(TbRutaAvanceMedicion.class).add(Expression.allEq(mapa));
            tbRutaAvanceMedicion = (TbRutaAvanceMedicion) criteria.uniqueResult();
        } catch (RuntimeException re) {
            throw re;
        }
        return tbRutaAvanceMedicion;
    }

    @Override
    public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicion(Session s, TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException {
        List<TbRutaAvanceMedicion> listaRutas = null;
        HashMap<String, Object> mapa = new HashMap<String, Object>();
        mapa.put("tbRutaAvanceMedicionPK.idCiclo", tbRutaAvanceMedicionPK.getIdCiclo());
        mapa.put("tbRutaAvanceMedicionPK.idProvinciaCiclo", tbRutaAvanceMedicionPK.getIdProvinciaCiclo());
        mapa.put("tbRutaAvanceMedicionPK.idDistritoCiclo", tbRutaAvanceMedicionPK.getIdDistritoCiclo());
        mapa.put("tbRutaAvanceMedicionPK.idPeriodoAnio", tbRutaAvanceMedicionPK.getIdPeriodoAnio());
        mapa.put("tbRutaAvanceMedicionPK.idPeriodoMes", tbRutaAvanceMedicionPK.getIdPeriodoMes());
        Criteria criteria = s.createCriteria(TbRutaAvanceMedicion.class)
                .add(Expression.allEq(mapa))
                .addOrder(Order.asc("idSector"))
                .addOrder(Order.asc("tbRutaAvanceMedicionPK.numCorrRutaLectura"));
        listaRutas = criteria.list();
        return listaRutas;
    }
}
