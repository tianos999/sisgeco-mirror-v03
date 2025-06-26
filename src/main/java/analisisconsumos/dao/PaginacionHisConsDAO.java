package analisisconsumos.dao;

import java.io.File;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.List;

import javax.sql.DataSource;

import org.hibernate.Session;
import org.hibernate.SessionException;
import org.hibernate.query.Query;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import helper.ArchivoExcel;
import pojo.TableBeanBinding_EstadisticosConsumos;
import pojo.TotfacBean;

public class PaginacionHisConsDAO implements PaginacionHisConsDAOLocal {

  private PaginacionDAOLocal paginacionDAOLocal;
  private DataSource dsComercial;
  private DataSourceTransactionManager traComercial;

  @Override
  public List<Object[]> getDatos(Session s, int pag_actual, int pag_tamanio, String fecIni,
      String fecFin, int provincia, int distrito, int categoria) {
    List<Object[]> dat;
    String prov_elegida = switch (provincia) {
      case 1 -> "_piura";
      case 4 -> "_morropon";
      case 5 -> "_paita";
      case 6 -> "_sullana";
      case 7 -> "_talara";
      default -> "";
    };

    String consulta =
        "SELECT tb_AnalisisEstadistico.num_inscripcion , tb_AnalisisEstadistico.ec1_pt, tb_AnalisisEstadistico.ec1_pua, tb_AnalisisEstadistico.ec1_t_2, tb_AnalisisEstadistico.ec1_t_6, tb_AnalisisEstadistico.ec1_m1, tb_AnalisisEstadistico.ec1_b1, tb_AnalisisEstadistico.ec2_m2, tb_AnalisisEstadistico.ec2_prom_v, tb_AnalisisEstadistico.ec2_prom_t, tb_AnalisisEstadistico.ec2_n, tb_AnalisisEstadistico.ec2_b2, tb_AnalisisEstadistico.periodo_ini_usuario, tb_AnalisisEstadistico.periodo_fin_usuario, tb_AnalisisEstadistico.id_Tipo_Analisis_t FROM tb_analisis_estadistico_periodo"
            + prov_elegida + " as tb_AnalisisEstadistico "
            + "where periodo_ini_usuario = '" + fecIni + "' and periodo_fin_usuario = '" + fecFin
            + "' and id_distrito = " + distrito + " and id_categoria =" + categoria;

    Query<Object[]> q = s.createNativeQuery(consulta, Object[].class);
    int cant_res = q.getResultList().size();
    if (cant_res <= pag_tamanio) {
      dat = q.getResultList();
    } else {
      dat = q.setFirstResult(pag_actual * pag_tamanio).setMaxResults(pag_tamanio).getResultList();
    }

    try {
      s.close();
    } catch (SessionException ignored) {
    }

    return dat;
  }

  @Override
  public List<Object[]> getDatosCD(Session s, int pag_actual, int pag_tamanio, String periodo,
      int region, int zona, int categoria) {
    String consulta =
        "SELECT tb_AnalisisEstadisticoDiario.nroinscrip, tb_AnalisisEstadisticoDiario.ec1_pt, tb_AnalisisEstadisticoDiario.ec1_pua, tb_AnalisisEstadisticoDiario.[ec1_t-2], tb_AnalisisEstadisticoDiario.[ec1_t-6], "
            + "tb_AnalisisEstadisticoDiario.ec1_m1, tb_AnalisisEstadisticoDiario.ec1_b1, tb_AnalisisEstadisticoDiario.ec2_m2, tb_AnalisisEstadisticoDiario.ec2_prom_v, tb_AnalisisEstadisticoDiario.ec2_prom_t, "
            + "tb_AnalisisEstadisticoDiario.ec2_n, tb_AnalisisEstadisticoDiario.ec2_b2, tb_AnalisisEstadisticoDiario.periodo_ini_usuario, tb_AnalisisEstadisticoDiario.periodo_fin_usuario, tb_TipoAnalisis.descripcion "
            + "FROM tb_AnalisisEstadisticoDiario INNER JOIN tb_TipoAnalisis ON tb_AnalisisEstadisticoDiario.cod_tipo_analisis = tb_AnalisisEstadisticoDiario.cod_tipo_analisis "
            + "where periodo = '" + periodo + "' and cod_region = " + region + " and cod_zona = "
            + zona + " and categoria = " + categoria;

    Query<Object[]> query = s.createNativeQuery(consulta, Object[].class);
    List<Object[]> dat = query.setFirstResult(pag_actual * pag_tamanio).setMaxResults(pag_tamanio)
        .getResultList();
    try {
      s.close();
    } catch (SessionException ignored) {
    }
    return dat;
  }

  @Override
  public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(Session s,
      int pag_actual, int pag_tamanio, String parametro_orden, String orden, int provincia,
      int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen,
      String fec_instalacion, String periodo, String prob_sub) {
    if (parametro_orden == null || parametro_orden.isEmpty() || orden == null || orden.isEmpty()) {
      return getEstadisticosDetalle(s, pag_actual, pag_tamanio, provincia, distrito, sector, zona,
          via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
    }

    String consulta =
        "select * from sp_ac_obtenerestadisticosdetalle(" + provincia + "," + distrito + ","
            + sector + "," + zona + "," + via + "," + subgrupo + "," + categoria + "," + volumen
            + ",'" + fec_instalacion + "','" + periodo + "','" + prob_sub + "') order by "
            + parametro_orden + " " + orden;

    Query<TableBeanBinding_EstadisticosConsumos> query = s.createNativeQuery(consulta,
        TableBeanBinding_EstadisticosConsumos.class);
    List<TableBeanBinding_EstadisticosConsumos> dat = query.setFirstResult(pag_actual * pag_tamanio)
        .setMaxResults(pag_tamanio).getResultList();
    try {
      s.close();
    } catch (SessionException ignored) {
    }
    return dat;
  }

  @Override
  public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(Session s,
      int pag_actual, int pag_tamanio, int provincia, int distrito, int sector, int zona, int via,
      int subgrupo, int categoria, double volumen, String fec_instalacion, String periodo,
      String prob_sub) {
    String consulta =
        "select * from sp_ac_obtenerestadisticosdetalle(" + provincia + "," + distrito + ","
            + sector + "," + zona + "," + via + "," + subgrupo + "," + categoria + "," + volumen
            + ",'" + fec_instalacion + "','" + periodo + "','" + prob_sub + "')";
    Query<TableBeanBinding_EstadisticosConsumos> query = s.createNativeQuery(consulta,
        TableBeanBinding_EstadisticosConsumos.class);
    List<TableBeanBinding_EstadisticosConsumos> dat = query.setFirstResult(pag_actual * pag_tamanio)
        .setMaxResults(pag_tamanio).getResultList();
    try {
      s.close();
    } catch (SessionException ignored) {
    }
    return dat;
  }

  @Override
  public File getEstadisticosDetalleExportar(Session s, int provincia, int distrito, int sector,
      int urba, int calle, int subgrupo, int categoria, double volumen, String fec_instalacion,
      String periodo, String prob_sub, String ruta) throws Exception {
    String consulta =
        "select * from sp_ac_obtenerestadisticosdetalle(" + provincia + "," + distrito + ","
            + sector + "," + urba + "," + calle + "," + subgrupo + "," + categoria + "," + volumen
            + ",'" + fec_instalacion + "','" + periodo + "','" + prob_sub + "')";
    Query<TableBeanBinding_EstadisticosConsumos> query = s.createNativeQuery(consulta,
        TableBeanBinding_EstadisticosConsumos.class);
    List<TableBeanBinding_EstadisticosConsumos> dat = query.getResultList();

    File file = new File(ruta + "xls");
    ArchivoExcel.escribirExcel(dat, file);

    try {
      s.close();
    } catch (SessionException ignored) {
    }
    return file;
  }

  @Override
  public List<Object[]> getEstadisticosDetalleExportarList(Session s, int provincia, int distrito,
      int sector, int urba, int calle, int subgrupo, int categoria, double volumen,
      String fec_instalacion, String periodo, String prob_sub, String ruta) throws Exception {
    String consulta =
        "select * from sp_ac_obtenerestadisticosdetalle(" + provincia + "," + distrito + ","
            + sector + "," + urba + "," + calle + "," + subgrupo + "," + categoria + "," + volumen
            + ",'" + fec_instalacion + "','" + periodo + "','" + prob_sub + "')";
    Query<Object[]> query = s.createNativeQuery(consulta, Object[].class);
    List<Object[]> dat = query.getResultList();
    try {
      s.close();
    } catch (SessionException ignored) {
    }
    return dat;
  }

  @Override
  public int getCantidadEstadisticosDetalleUsuario(Session s, String periodo, String nroinscrip,
      int provincia) {
    String consulta =
        "select count(*) from sp_ac_obtenerestadisticosdetalleusuario ('" + periodo + "',"
            + nroinscrip + "," + provincia + ")";
    Query<Object> query = s.createNativeQuery(consulta);
    int num = Integer.parseInt(query.getSingleResult().toString());
    try {
      s.close();
    } catch (SessionException ignored) {
    }
    return num;
  }

  @Override
  public int getCantidadEstadisticosDetalle(Session s, int provincia, int distrito, int sector,
      int zona, int via, int subgrupo, int categoria, double volumen, String fec_instalacion,
      String periodo, String prob_sub) {
    String consulta =
        "select count(*) from sp_ac_obtenerestadisticosdetalle(" + provincia + "," + distrito + ","
            + sector + "," + zona + "," + via + "," + subgrupo + "," + categoria + "," + volumen
            + ",'" + fec_instalacion + "','" + periodo + "','" + prob_sub + "')";
    Query<Object> query = s.createNativeQuery(consulta);
    int num = Integer.parseInt(query.getSingleResult().toString());
    try {
      s.close();
    } catch (SessionException ignored) {
    }
    return num;
  }

  @Override
  public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalleUsuario(Session s,
      String periodo, String nroinscrip, int provincia) {
    String consulta =
        "select * from sp_ac_obtenerestadisticosdetalleusuario ('" + periodo + "'," + nroinscrip
            + "," + provincia + ")";
    Query<TableBeanBinding_EstadisticosConsumos> query = s.createNativeQuery(consulta,
        TableBeanBinding_EstadisticosConsumos.class);
    return query.getResultList();
  }

  @Override
  public int getEstadisticosCantidad(Session s, int region, int zona, int sector, int urba,
      int calle, int subgrupo, int categoria, double volumen, String fec_instalacion,
      String periodo, String prob_sub) throws Exception {
    int num = -1;
    try (Connection cn = dsComercial.getConnection();
        CallableStatement cs = cn.prepareCall(
            "{ call sp_ac_obtenerestadisticoscantidad( ?,?,?,?,?,?,?,?,?,?,?,?) }")) {
      cs.setInt(1, region);
      cs.setInt(2, zona);
      cs.setInt(3, sector);
      cs.setInt(4, urba);
      cs.setInt(5, calle);
      cs.setInt(6, subgrupo);
      cs.setInt(7, categoria);
      cs.setDouble(8, volumen);
      cs.setString(9, fec_instalacion);
      cs.setString(10, periodo);
      cs.setString(11, prob_sub);
      cs.registerOutParameter(12, java.sql.Types.INTEGER);
      cs.execute();
      num = cs.getInt(12);
    }
    return num;
  }

  @Override
  public int getNumeroRegistros(Session s, String per_Ini, String per_Fin, int provincia,
      int distrito, int categoria) {
    String prov_elegida = switch (provincia) {
      case 1 -> "_piura";
      case 4 -> "_morropon";
      case 5 -> "_paita";
      case 6 -> "_sullana";
      case 7 -> "_talara";
      default -> "";
    };

    String consulta = "select count(*) from tb_analisis_estadistico_periodo" + prov_elegida
        + " where periodo_ini_usuario = '" + per_Ini + "' and periodo_fin_usuario = '" + per_Fin
        + "' and id_distrito = " + distrito + " and id_categoria =" + categoria;

    Query<Object> query = s.createNativeQuery(consulta);
    int nreg = Integer.parseInt(query.getSingleResult().toString());
    try {
      s.close();
    } catch (SessionException ignored) {
    }
    return nreg;
  }

  @Override
  public int getTotfacCantidad(Session s) throws Exception {
    int num;
    try (Connection cn = dsComercial.getConnection();
        CallableStatement cs = cn.prepareCall("{ call sp_ac_getintegraciontotfaccantidad(?) }")) {
      cs.registerOutParameter(1, java.sql.Types.INTEGER);
      cs.execute();
      num = cs.getInt(1);
    }
    return num;
  }

  @Override
  public List<TotfacBean> getTotfacDetalle(Session s, int pag_actual, int pag_tamanio) {
    return null; // Sin implementación real
  }

  // Getters & Setters

  public PaginacionDAOLocal getPaginacionDAOLocal() {
    return paginacionDAOLocal;
  }

  public void setPaginacionDAOLocal(PaginacionDAOLocal paginacionDAOLocal) {
    this.paginacionDAOLocal = paginacionDAOLocal;
  }

  public DataSource getDsComercial() {
    return dsComercial;
  }

  public void setDsComercial(DataSource dsComercial) {
    this.dsComercial = dsComercial;
  }

  public DataSourceTransactionManager getTraComercial() {
    return traComercial;
  }

  public void setTraComercial(DataSourceTransactionManager traComercial) {
    this.traComercial = traComercial;
    this.dsComercial = traComercial.getDataSource();
  }
}
