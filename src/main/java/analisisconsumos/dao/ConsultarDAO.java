/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package analisisconsumos.dao;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionException;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pojo.RegistroConsumoBean;

/**
 *
 * @author Vanessa Velarde Silva
 */
public class ConsultarDAO  implements ConsultarDAOLocal {
    
  private static Logger verlog = LoggerFactory.getLogger(ConsultarDAO.class);
    
    @Override
    public List<RegistroConsumoBean> getHisConsPor(Session s,String per_ini, String per_fin, String nro_inscrip, int region, int zona) {
        List<RegistroConsumoBean> lista = null;
        per_ini = per_ini.substring(2, per_ini.length()) + per_ini.substring(0, 2);
        per_fin = per_fin.substring(2, per_fin.length()) + per_fin.substring(0, 2);
        String consulta = "";
        consulta = "select * from sp_ac_getHisConsPor (" + nro_inscrip + "," + region + "," + zona + ",'" + per_ini + "','" + per_fin + "')";
        //System.out.println("--------------------------------------------------------");
        //System.out.println("Consulta:   " + consulta);
        Session session = null;
        try {
            session =s;
            Query q = session.createSQLQuery(consulta).setResultTransformer(Transformers.aliasToBean(RegistroConsumoBean.class));
            lista = q.list();
        } catch (Exception e) {
            verlog.warn(e.toString(),e);
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
        return lista;
    }

    @Override
    public String getIdMedidorCliente(Session s,String num_inscrip) {
        String tbMedidor = null;
        //String queryString = "exec spGetIdMedidorNumInscrip '"+ num_inscrip +"'";
        String queryString = "SELECT   id_medidor "
                + "FROM         tb_hisconsfac"
                + "where num_inscripcion = " + num_inscrip
                + "order by ano desc, mes desc limit 1";

        try {
            if (num_inscrip != null && !num_inscrip.trim().equals("")) {
                Session session = s;
                Query q = session.createSQLQuery(queryString).setResultTransformer(Transformers.aliasToBean(String.class));
                tbMedidor = (String) q.list().get(0);
                try {
                    session.close();
                } catch (SessionException e) {
                }
            }
        } catch (Exception e) {
            tbMedidor = null;
        }
        return tbMedidor;
    }
}
