/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao;



import org.hibernate.Session;

import pojo.TableBeanBinding_HistoricoConsumoDiario;
import pojo.TableBeanBinding_PeriodosProcesados;

/**
 *
 * @author programador1
 */

public interface ConsumosBeanBindingDAOLocal {

    public java.util.List<TableBeanBinding_HistoricoConsumoDiario> getListaHistoricoLecturasDiarias(Session s,java.lang.String numInscrip, java.lang.String periodo);

    public java.util.List<TableBeanBinding_PeriodosProcesados> getTableBeanBinding_PeriodosProcesados(Session s,java.lang.String periodo);
        
}
