/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.business;

import pojo.TableBeanBinding_HistoricoConsumoDiario;
import pojo.TableBeanBinding_PeriodosProcesados;

/**
 *
 * @author programador1
 */

public interface ConsumosBeanBindingLocal {

    public java.util.List<TableBeanBinding_HistoricoConsumoDiario> getListaHistoricoLecturasDiarias(java.lang.String numInscrip, java.lang.String periodo);

    public java.util.List<TableBeanBinding_PeriodosProcesados> getTableBeanBinding_PeriodosProcesados(java.lang.String periodo);

        
}
