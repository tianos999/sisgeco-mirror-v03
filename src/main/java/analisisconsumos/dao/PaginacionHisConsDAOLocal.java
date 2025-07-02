/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao;

import org.hibernate.Session;

import pojo.TableBeanBinding_EstadisticosConsumos;
import pojo.TotfacBean;

/**
 *
 * @author Vanessa Velarde Silva
 */

public interface PaginacionHisConsDAOLocal {

	public int getNumeroRegistros(Session s, java.lang.String fecIni, java.lang.String fecFin, int region, int zona,
			int categoria);

	public java.util.List getDatosCD(Session s, int pag_actual, int pag_tamanio, java.lang.String periodo, int region,
			int zona, int categoria);

	public java.util.List getDatos(Session s, int pag_actual, int pag_tamanio, java.lang.String fecIni,
			java.lang.String fecFin, int region, int zona, int categoria);

	public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(Session s, int pag_actual,
			int pag_tamanio, int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria,
			double volumen, String fec_instalacion, String periodo, String prob_sub);

	public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(Session s, int pag_actual,
			int pag_tamanio, String parametro_orden, String orden, int provincia, int distrito, int sector, int zona,
			int via, int subgrupo, int categoria, double volumen, String fec_instalacion, String periodo,
			String prob_sub);

	public int getEstadisticosCantidad(Session s, int region, int zona, int sector, int urba, int calle, int subgrupo,
			int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo,
			java.lang.String prob_sub) throws Exception;

	public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalleUsuario(Session s,
			java.lang.String periodo, java.lang.String nroinscrip, int provincia);

	public java.io.File getEstadisticosDetalleExportar(Session s, int region, int zona, int sector, int urba, int calle,
			int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo,
			java.lang.String prob_sub, java.lang.String ruta) throws java.lang.Exception;

	public java.util.List getEstadisticosDetalleExportarList(Session s, int region, int zona, int sector, int urba,
			int calle, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion,
			java.lang.String periodo, java.lang.String prob_sub, java.lang.String ruta) throws java.lang.Exception;

	public int getTotfacCantidad(Session s) throws java.sql.SQLException, java.lang.Exception;

	public java.util.List<TotfacBean> getTotfacDetalle(Session s, int pag_actual, int pag_tamanio);

	public int getCantidadEstadisticosDetalleUsuario(Session s, String periodo, String nroinscrip, int provincia);

	public int getCantidadEstadisticosDetalle(Session s, int provincia, int distrito, int sector, int zona, int via,
			int subgrupo, int categoria, double volumen, String fec_instalacion, String periodo, String prob_sub);
}
