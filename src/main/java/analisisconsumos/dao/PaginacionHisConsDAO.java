/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package analisisconsumos.dao;

import helper.ArchivoExcel;
import java.io.File;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionException;
import org.hibernate.transform.Transformers;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import pojo.TableBeanBinding_EstadisticosConsumos;
import pojo.TotfacBean;

/**
 *
 * @author Vanessa Velarde Silva
 */
public class PaginacionHisConsDAO implements PaginacionHisConsDAOLocal {
    
    @Override
    public List getDatos(Session s, int pag_actual, int pag_tamanio, String fecIni, String fecFin, int provincia, int distrito, int categoria) {
        List dat = null;
        String prov_elegida = "";
        if (provincia == 1) prov_elegida = "_piura";        
        if (provincia == 4) prov_elegida = "_morropon";        
        if (provincia == 5) prov_elegida = "_paita";        
        if (provincia == 6) prov_elegida = "_sullana";        
        if (provincia == 7) prov_elegida = "_talara";        

        String consulta = "SELECT     tb_AnalisisEstadistico.num_inscripcion , tb_AnalisisEstadistico.ec1_pt, tb_AnalisisEstadistico.ec1_pua, tb_AnalisisEstadistico.ec1_t_2, tb_AnalisisEstadistico.ec1_t_6, tb_AnalisisEstadistico.ec1_m1, tb_AnalisisEstadistico.ec1_b1, tb_AnalisisEstadistico.ec2_m2, tb_AnalisisEstadistico.ec2_prom_v, tb_AnalisisEstadistico.ec2_prom_t, tb_AnalisisEstadistico.ec2_n, tb_AnalisisEstadistico.ec2_b2, tb_AnalisisEstadistico.periodo_ini_usuario, tb_AnalisisEstadistico.periodo_fin_usuario, tb_AnalisisEstadistico.id_Tipo_Analisis_t "
                + " FROM         tb_analisis_estadistico_periodo" + prov_elegida + " as tb_AnalisisEstadistico  "
                + " where periodo_ini_usuario = '" + fecIni + "' and periodo_fin_usuario = '" + fecFin + "' and id_distrito = " + distrito + " and id_categoria =" + categoria;
        Session session = s;
        Query q = session.createSQLQuery(consulta);
        int cant_res = q.list().size();
        if (cant_res <= pag_tamanio) {
            dat = q.list();
        }
        if (cant_res > pag_tamanio) {
            dat = q.setFirstResult(pag_actual * pag_tamanio).setMaxResults(pag_tamanio).list();
        }


        try {
            session.close();
        } catch (SessionException e) {
        }

        return dat;
    }

    @Override
    public List getDatosCD(Session s, int pag_actual, int pag_tamanio, String periodo, int region, int zona, int categoria) {
        List dat = null;
        String consulta = "SELECT     tb_AnalisisEstadisticoDiario.nroinscrip, tb_AnalisisEstadisticoDiario.ec1_pt, tb_AnalisisEstadisticoDiario.ec1_pua, tb_AnalisisEstadisticoDiario.[ec1_t-2], tb_AnalisisEstadisticoDiario.[ec1_t-6], "
                + "tb_AnalisisEstadisticoDiario.ec1_m1, tb_AnalisisEstadisticoDiario.ec1_b1, tb_AnalisisEstadisticoDiario.ec2_m2, tb_AnalisisEstadisticoDiario.ec2_prom_v, tb_AnalisisEstadisticoDiario.ec2_prom_t, "
                + "tb_AnalisisEstadisticoDiario.ec2_n, tb_AnalisisEstadisticoDiario.ec2_b2, tb_AnalisisEstadisticoDiario.periodo_ini_usuario, "
                + "tb_AnalisisEstadisticoDiario.periodo_fin_usuario, tb_TipoAnalisis.descripcion "
                + "FROM         tb_AnalisisEstadisticoDiario INNER JOIN "
                + "tb_TipoAnalisis ON tb_AnalisisEstadisticoDiario.cod_tipo_analisis = tb_AnalisisEstadisticoDiario.cod_tipo_analisis "
                + "where periodo = '" + periodo
                + "and cod_region = " + region + " and cod_zona = " + zona + " and categoria = " + categoria;
        Session session = s;
        Query query = session.createQuery(consulta);
        dat = query.setFirstResult(pag_actual * pag_tamanio).setMaxResults(pag_tamanio).list();
        try {
            session.close();
        } catch (SessionException e) {
        }
        return dat;
    }

    @Override
    public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(Session s, int pag_actual, int pag_tamanio, String parametro_orden, String orden, int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen, String fec_instalacion, String periodo, String prob_sub) {
        if (parametro_orden == null || parametro_orden.length() == 0 || orden == null || orden.length() == 0) {
            return getEstadisticosDetalle(s, pag_actual, pag_tamanio, provincia, distrito, sector, zona, via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
        } else {
            List<TableBeanBinding_EstadisticosConsumos> dat = null;
            String consulta = "select * from sp_ac_obtenerestadisticosdetalle(" + provincia + ","
                    + "" + distrito + ","
                    + sector + ","
                    + zona + ","
                    + via + ","
                    + subgrupo + ","
                    + categoria + ","
                    + volumen + ","
                    + "'" + fec_instalacion + "',"
                    + "'" + periodo + "',"
                    + "'" + prob_sub + "') order by " + parametro_orden + " " + orden;
            Session session = s;
            Query query = session.createSQLQuery(consulta).setResultTransformer(Transformers.aliasToBean(TableBeanBinding_EstadisticosConsumos.class));
            dat = query.list();
            dat = query.setFirstResult(pag_actual * pag_tamanio).setMaxResults(pag_tamanio).list();
            try {
                session.close();
            } catch (SessionException e) {
            }
            return dat;

        }
    }

    @Override
    public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(Session s, int pag_actual, int pag_tamanio, int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen, String fec_instalacion, String periodo, String prob_sub) {
        List<TableBeanBinding_EstadisticosConsumos> dat = null;
        String consulta = "select * from sp_ac_obtenerestadisticosdetalle(" + provincia + ","
                + "" + distrito + ","
                + sector + ","
                + zona + ","
                + via + ","
                + subgrupo + ","
                + categoria + ","
                + volumen + ","
                + "'" + fec_instalacion + "',"
                + "'" + periodo + "',"
                + "'" + prob_sub + "')";
        Session session = s;
        Query query = session.createSQLQuery(consulta).setResultTransformer(Transformers.aliasToBean(TableBeanBinding_EstadisticosConsumos.class));
        dat = query.list();
        dat = query.setFirstResult(pag_actual * pag_tamanio).setMaxResults(pag_tamanio).list();
        try {
            session.close();
        } catch (SessionException e) {
        }
        return dat;
    }

    @Override
    public File getEstadisticosDetalleExportar(Session s, int provincia, int distrito,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen,
            String fec_instalacion, String periodo, String prob_sub, String ruta) throws Exception {
        File file = new File(ruta + "xls");
        //Obtener la lista a exportar
        List<TableBeanBinding_EstadisticosConsumos> dat = null;
        String consulta = " select * from sp_ac_obtenerestadisticosdetalle(" + provincia + ","
                + "" + distrito + ","
                + sector + ","
                + urba + ","
                + calle + ","
                + subgrupo + ","
                + categoria + ","
                + volumen + ","
                + "'" + fec_instalacion + "',"
                + "'" + periodo + "',"
                + "'" + prob_sub + "')";
        Session session = s;
        Query query = session.createSQLQuery(consulta).setResultTransformer(Transformers.aliasToBean(TableBeanBinding_EstadisticosConsumos.class));;
        dat = query.list();

        //Crear el archivo excel
        ArchivoExcel.escribirExcel(dat, file);
        try {
            session.close();
        } catch (SessionException e) {
        }
        return file;
    }

    @Override
    public List getEstadisticosDetalleExportarList(Session s, int provincia, int distrito,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen,
            String fec_instalacion, String periodo, String prob_sub, String ruta) throws Exception {
        List dat = null;
        String consulta = " select * from sp_ac_obtenerestadisticosdetalle(" + provincia + ","
                + "" + distrito + ","
                + sector + ","
                + urba + ","
                + calle + ","
                + subgrupo + ","
                + categoria + ","
                + volumen + ","
                + "'" + fec_instalacion + "',"
                + "'" + periodo + "',"
                + "'" + prob_sub + "')";
        Session session = s;
        Query query = session.createSQLQuery(consulta);
        dat = query.list();
        try {
            session.close();
        } catch (SessionException e) {
        }
        return dat;
    }

    @Override
    public int getCantidadEstadisticosDetalleUsuario(Session s, String periodo, String nroinscrip, int provincia) {
        String consulta = "select count(*) from sp_ac_obtenerestadisticosdetalleusuario ('" + periodo + "'," + nroinscrip + "," + provincia + ")";
        Session session = s;
        Query query = session.createSQLQuery(consulta);
        int num = Integer.parseInt(query.list().get(0).toString());
        try {
            session.close();
        } catch (SessionException e) {
        }
        return num;
    }

    @Override
    public int getCantidadEstadisticosDetalle(Session s, int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen, String fec_instalacion, String periodo, String prob_sub) {
        String consulta = " select count(*) from sp_ac_obtenerestadisticosdetalle(" + provincia + ","
                + "" + distrito + ","
                + sector + ","
                + zona + ","
                + via + ","
                + subgrupo + ","
                + categoria + ","
                + volumen + ","
                + "'" + fec_instalacion + "',"
                + "'" + periodo + "',"
                + "'" + prob_sub + "')";

        Session session = s;
        Query query = session.createSQLQuery(consulta);
        int num = Integer.parseInt(query.list().get(0).toString());
        try {
            session.close();
        } catch (SessionException e) {
        }
        return num;

    }
    /*
    se tiene el numero de provincia se tendria que reemplazar el provincia por el cero que se le manda
     */

    @Override
    public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalleUsuario(Session s, String periodo, String nroinscrip, int provincia) {
        List<TableBeanBinding_EstadisticosConsumos> dat = null;
        String consulta = "select * from sp_ac_obtenerestadisticosdetalleusuario ('" + periodo + "'," + nroinscrip + "," + provincia + ")";
        try {
            Query query = s.createSQLQuery(consulta).setResultTransformer(Transformers.aliasToBean(TableBeanBinding_EstadisticosConsumos.class));
            dat = query.list();
        } catch (SessionException e) {
        }
        return dat;
    }

    @Override
    public int getEstadisticosCantidad(Session s, int region, int zona,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen, String fec_instalacion,
            String periodo, String prob_sub) throws Exception{
        int num = -1;
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_ac_obtenerestadisticoscantidad( ?,?,?,?,?,?,?,?,?,?,?,?) }");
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
            cs.close();
        } catch (SQLException ex) {
        } finally {
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return num;
    }

    @Override
    public int getNumeroRegistros(Session s, String per_Ini, String per_Fin, int provincia, int distrito, int categoria) {
        int nreg = -1;
        String prov_elegida = "";
        if (provincia == 1) {
            prov_elegida = "_piura";
        }
        if (provincia == 4) {
            prov_elegida = "_morropon";
        }
        if (provincia == 5) {
            prov_elegida = "_paita";
        }
        if (provincia == 6) {
            prov_elegida = "_sullana";
        }
        if (provincia == 7) {
            prov_elegida = "_talara";
        }
        String consulta = "select count(*) "
                + " from tb_analisis_estadistico_periodo" + prov_elegida
                + " where periodo_ini_usuario = '" + per_Ini + "' "
                + " and periodo_fin_usuario = '" + per_Fin + "'  and id_distrito = " + distrito + " and id_categoria =" + categoria;
        Session session = s;
        Query query = session.createSQLQuery(consulta);
        nreg = Integer.parseInt(query.list().get(0).toString());
        try {
            session.close();
        } catch (SessionException e) {
        }

        return nreg;
    }

    @Override
    public int getTotfacCantidad(Session s) throws SQLException, Exception {
        int num = -1;
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{  call sp_ac_getintegraciontotfaccantidad(?) }");
            cs.registerOutParameter(1, java.sql.Types.INTEGER);
            cs.execute();
            num = cs.getInt(1);
            cs.close();
        } catch (SQLException ex) {
            throw ex;
        } finally {
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return num;
    }

    @Override
    public List<TotfacBean> getTotfacDetalle(Session s, int pag_actual, int pag_tamanio) {
        List<TotfacBean> dat = null;
////no nesecitamos hacer consultas a esta tabla
////        String consulta = "EXEC	spGetIntegracionTotfacDetalle ";
////        Session session = getHibernateTemplate().getSessionFactory().openSession();
////        Query query = session.createQuery(consulta).setResultTransformer(Transformers.aliasToBean(TableBeanBinding_EstadisticosConsumos.class));
////        dat=query.setFirstResult(pag_actual * pag_tamanio).setMaxResults(pag_tamanio).list();
        return dat;
    }

    public PaginacionDAOLocal getPaginacionDAOLocal() {
        return paginacionDAOLocal;
    }

    public void setPaginacionDAOLocal(PaginacionDAOLocal paginacionDAOLocal) {
        this.paginacionDAOLocal = paginacionDAOLocal;
    }
    PaginacionDAOLocal paginacionDAOLocal;
    DataSource dsComercial;
    DataSourceTransactionManager traComercial;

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
        dsComercial = traComercial.getDataSource();
    }
}
