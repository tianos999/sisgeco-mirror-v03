/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.business;

import pojo.TableBeanBinding_EstadisticosConsumos;
import pojo.TotfacBean;

public interface PaginacionHisConsLocal {

    public java.util.List getDatos(int pag_actual, int pag_tamanio, java.lang.String fecIni, java.lang.String fecFin, int region, int zona, int categoria);

    public int getNumeroRegistros(java.lang.String fecIni, java.lang.String fecFin, int region, int zona, int categoria);

    public java.util.List getDatosCD(int pag_actual, int pag_tamanio, java.lang.String periodo, int region, int zona, int categoria);

    public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual, int pag_tamanio, int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub);
    
    public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual, int pag_tamanio, String parametro_orden, String orden,int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub);

    public int getEstadisticosCantidad(int region, int zona, int sector, int urba, int calle, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub) throws Exception;

    public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalleUsuario(java.lang.String periodo, java.lang.String nroinscrip, int provincia);

    public java.io.File getEstadisticosDetalleExportar(int region, int zona, int sector, int urba, int calle, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub, java.lang.String ruta) throws java.lang.Exception;

    public java.util.List getEstadisticosDetalleExportarList(int region, int zona, int sector, int urba, int calle, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub, java.lang.String ruta) throws java.lang.Exception;

    public int getTotfacCantidad() throws java.sql.SQLException, java.lang.Exception;

    public java.util.List<TotfacBean> getTotfacDetalle(int pag_actual, int pag_tamanio);

    public int getCantidadEstadisticosDetalleUsuario(java.lang.String periodo, java.lang.String nroinscrip, int provincia);
    public int getCantidadEstadisticosDetalle(int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen, String fec_instalacion,
            String periodo, String prob_sub);
   
}
