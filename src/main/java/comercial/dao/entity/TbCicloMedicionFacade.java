/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCicloMedicion;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Order;

/**
 *
 * @author jacosta
 */
public class TbCicloMedicionFacade extends AbstractFacade<TbCicloMedicion> implements TbCicloMedicionFacadeLocal{

    public TbCicloMedicionFacade() {
        super(TbCicloMedicion.class);
    }
    
    @Override
    public TbCicloMedicion buscarTbCicloMedicion(Session s,int periodoAnio,int periodoMes,int idProvincia,int idDistrito,int idCiclo)throws Exception{
        TbCicloMedicion tbCicloMedicion= null;        
        Query q = s.createQuery("from TbCicloMedicion as o "
                + "where o.tbCicloMedicionPK.idPeriodoAnio=? "
                + "and o.tbCicloMedicionPK.idPeriodoMes=? "
                + "and o.tbCicloMedicionPK.idProvinciaCiclo=? "
                + "and o.tbCicloMedicionPK.idDistritoCiclo=? "
                + "and o.tbCicloMedicionPK.idCiclo=?")
                .setInteger(0, periodoAnio)
                .setInteger(1, periodoMes)
                .setInteger(2, idProvincia)
                .setInteger(3, idDistrito)
                .setInteger(4, idCiclo);
        tbCicloMedicion = (TbCicloMedicion)q.uniqueResult();
        return tbCicloMedicion;
    }
    
    @Override
    public List<TbCicloMedicion> listarCiclosMedicion(Session s){
        List<TbCicloMedicion> lista = null;
        try {
            lista = s.createCriteria(TbCicloMedicion.class)
                    .setFetchMode("tbCiclo", FetchMode.JOIN)
                    .addOrder(Order.desc("tbCicloMedicionPK.idPeriodoAnio"))
                    .addOrder(Order.desc("tbCicloMedicionPK.idPeriodoMes"))
                    .addOrder(Order.asc("tbCicloMedicionPK.idProvinciaCiclo"))
                    .addOrder(Order.asc("tbCicloMedicionPK.idDistritoCiclo"))
                    .addOrder(Order.asc("tbCicloMedicionPK.idCiclo"))
                    .list();
        } catch (Exception e) {
        }
        return lista;
    }
}
