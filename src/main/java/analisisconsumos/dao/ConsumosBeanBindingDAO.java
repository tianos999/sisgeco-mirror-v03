package analisisconsumos.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionException;
import org.hibernate.query.NativeQuery;

import pojo.TableBeanBinding_HistoricoConsumoDiario;
import pojo.TableBeanBinding_PeriodosProcesados;

public class ConsumosBeanBindingDAO implements ConsumosBeanBindingDAOLocal {

  @Override
  public List<TableBeanBinding_HistoricoConsumoDiario> getListaHistoricoLecturasDiarias(Session s,
      String numInscrip, String periodo) {
    List<TableBeanBinding_HistoricoConsumoDiario> lista = null;
    String queryString =
        "exec spGetHistoricoLecturasDiarias '" + numInscrip + "', '" + periodo + "'";

    try (s) {
      NativeQuery<TableBeanBinding_HistoricoConsumoDiario> consulta =
          s.createNativeQuery(queryString, TableBeanBinding_HistoricoConsumoDiario.class);
      lista = consulta.getResultList();
    } catch (SessionException ignored) {
    }
    return lista;
  }

  @Override
  public List<TableBeanBinding_PeriodosProcesados> getTableBeanBinding_PeriodosProcesados(Session s,
      String periodo) {
    List<TableBeanBinding_PeriodosProcesados> lista = null;
    periodo = periodo.replace("/", "");
    String queryString = "select * from sp_ac_getPeriodosProcesados('" + periodo + "');";

    try (s) {
      NativeQuery<TableBeanBinding_PeriodosProcesados> consulta =
          s.createNativeQuery(queryString, TableBeanBinding_PeriodosProcesados.class);
      lista = consulta.getResultList();
    } catch (SessionException ignored) {
    }
    return lista;
  }
}
