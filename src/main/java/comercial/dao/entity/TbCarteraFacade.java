/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCartera;
import exceptions.ExceptionComercial;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author test
 */
@Repository
public class TbCarteraFacade extends AbstractFacade<TbCartera> implements TbCarteraFacadeLocal {

    public TbCarteraFacade() {
        super(TbCartera.class);
    }

    @Override
    public TbCartera buscar(Session s, int cantidadRecibos, int idClase) {
        TbCartera tbCartera = null;
        
        String hql = """
          FROM TbCartera c 
          WHERE c.numeroMesesMinimo <= :cantidadRecibos 
          AND c.numeroMesesMaximo >= :cantidadRecibos 
          AND c.idClaseUnidadUsoT = :param01""";
        
        Query<TbCartera> cq = s.createQuery(hql, TbCartera.class);
        cq.setParameter("cantidadRecibos", cantidadRecibos);
        cq.setParameter("cantidadRecibos", cantidadRecibos);
        cq.setParameter("param01", String.valueOf(idClase));
        List list = cq.list();

        if (!list.isEmpty()) {
            if (list.size() > 1) {
                throw new ExceptionComercial("ERROR EN CARTERA--- NO PUEDE EXISTIR MAS DE UN REGISTRO PARA LA CARTERA CON " + cantidadRecibos + " RECIBOS EN CLASE " + idClase);
            }
            tbCartera = (TbCartera) list.get(0);
        }

        return tbCartera;
    }
}