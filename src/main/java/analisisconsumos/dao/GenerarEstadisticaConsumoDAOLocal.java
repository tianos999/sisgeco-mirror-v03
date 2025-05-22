/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao;



/**
 *
 * @author Vanessa Velarde Silva
 */

public interface GenerarEstadisticaConsumoDAOLocal {

    public void procesarDatosConsumoAnio(java.lang.String anio);

    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, java.lang.String periodo_ini, java.lang.String periodo_fin) throws Exception;

    public int verificarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, java.lang.String periodo) throws Exception;

    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, java.lang.String periodo) throws Exception;
}
