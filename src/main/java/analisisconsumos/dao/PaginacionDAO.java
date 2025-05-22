/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionException;


/**
 *
 * @author Vanessa Velarde Silva
 */

public class PaginacionDAO  implements PaginacionDAOLocal {
    

    @Override
    public List getConsulta(Session s, String consulta, int pag_actual, int pag_tamanio ){
        List lista = null;
//        try {
//            Query query = em.createNativeQuery(consulta);
//            dat = query.setFirstResult(pag_actual * pag_tamanio).setMaxResults(pag_tamanio).getResultList();
//            //dat = query.setFirstResult(1 * 50).setMaxResults(50).getResultList();
//        } catch (Exception e) {
//        }
//
//        return dat;
        Session session = s;
        Query q = session.createSQLQuery(consulta);
        lista=q.setFirstResult(pag_actual * pag_tamanio).setMaxResults(pag_tamanio).list();
        try{session.close();}catch(SessionException e){}
        return lista;
    }

    @Override
    public List getConsulta(Session s, String consulta ){
        List dat = null;
        try {
            Session session = s;
            Query query = session.createQuery(consulta);
            dat = query.list();
            try{session.close();}catch(SessionException e){}
        } catch (Exception e) {
        }
        return dat;
    }
}
