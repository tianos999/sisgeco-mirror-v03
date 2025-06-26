package analisisconsumos.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionException;
import org.hibernate.query.NativeQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import pojo.RegistroConsumoBean;

public class ConsultarDAO implements ConsultarDAOLocal {

  private static final Logger verlog = LoggerFactory.getLogger(ConsultarDAO.class);

  @Override
  public List<RegistroConsumoBean> getHisConsPor(Session s, String per_ini, String per_fin,
      String nro_inscrip, int region, int zona) {
    List<RegistroConsumoBean> lista = null;
    per_ini = per_ini.substring(2) + per_ini.substring(0, 2);
    per_fin = per_fin.substring(2) + per_fin.substring(0, 2);

    String consulta = "select * from sp_ac_getHisConsPor ("
        + nro_inscrip + "," + region + "," + zona + ",'" + per_ini + "','" + per_fin + "')";

    try {
      // Hibernate 6 ? NativeQuery
      NativeQuery<RegistroConsumoBean> q = s.createNativeQuery(consulta, RegistroConsumoBean.class);
      lista = q.getResultList();
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
    } finally {
      if (s != null && s.isOpen()) {
        s.close();
      }
    }
    return lista;
  }

  @Override
  public String getIdMedidorCliente(Session s, String num_inscrip) {
    String tbMedidor = null;

    String queryString = "SELECT id_medidor FROM tb_hisconsfac "
        + "WHERE num_inscripcion = " + num_inscrip
        + " ORDER BY ano DESC, mes DESC LIMIT 1";

    try {
      if (num_inscrip != null && !num_inscrip.trim().isEmpty()) {
        NativeQuery<String> q = s.createNativeQuery(queryString, String.class);
        tbMedidor = q.uniqueResult();
        try {
          s.close();
        } catch (SessionException ignored) {
        }
      }
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      tbMedidor = null;
    }
    return tbMedidor;
  }
}