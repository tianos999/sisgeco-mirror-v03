package analisisconsumos.facade;

import java.util.List;

import comercial.entity.TbDistrito;
import comercial.entity.TbGrupo;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbPeriodo;
import comercial.entity.TbProvincia;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import pojo.CategoriaBean;
import pojo.RegistroConsumoBean;
import pojo.TableBeanBinding_EstadisticosConsumos;
import pojo.TableBeanBinding_HistoricoConsumoDiario;
import pojo.TableBeanBinding_PeriodosProcesados;
import pojo.TotfacBean;

/**
 *
 * @author Propietario
 */
public interface GestionAnalisisConsumoFacadeRemote {

	public void procesarDatosConsumoAnio(String anio);

	public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, String periodo_ini,
			String periodo_fin) throws Exception;

	public List<TbDistrito> getDistritos(int regcod) throws Exception;

	public List<TbProvincia> getProvincias() throws Exception;

	public List<CategoriaBean> getCategorias() throws Exception;

	public List getDatos(int pag_actual, int pag_tamanio, String fecIni, String fecFin,
			int region, int zona, int categoria);

	public int getNumeroRegistros(String fecIni, String fecFin, int region, int zona,
			int categoria);

	public List<RegistroConsumoBean> getHisConsPor(String per_ini, String per_fin,
			String nro_inscrip, int region, int zona);

	public TbPeriodo buscarPeriodo(String periodo) throws Exception;
	
	public List<TableBeanBinding_HistoricoConsumoDiario> getListaHistoricoLecturasDiarias(
			String numInscrip, String periodo);

	public List getDatosCD(int pag_actual, int pag_tamanio, String periodo, int region, int zona,
			int categoria);
	
	public String getIdMedidorCliente(String num_inscrip);

	public List<TableBeanBinding_PeriodosProcesados> getTableBeanBinding_PeriodosProcesados(
			String periodo);

	public int verificarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, String periodo)
			throws Exception;

	public List<TbZona> getZonas(int regcod, int locacod) throws Exception;

	public List<TbVia> getVias(int regcod, int zoncod) throws Exception;

	public List<TbSectorComercial> getSectores(int regcod, int zoncod) throws Exception;

	public List<TbGrupo> getGrupos(int regcod) throws Exception;

	public List<TbObjetoTipo> getTipoAnalisis() throws Exception;

	public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual, int pag_tamanio,
			int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen,
			String fec_instalacion, String periodo, String prob_sub);

	public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual, int pag_tamanio,
			String parametro_orden, String orden, int provincia, int distrito, int sector, int zona, int via,
			int subgrupo, int categoria, double volumen, String fec_instalacion, String periodo,
			String prob_sub);

	public int getEstadisticosCantidad(int region, int zona, int sector, int urba, int calle, int subgrupo,
			int categoria, double volumen, String fec_instalacion, String periodo,
			String prob_sub) throws Exception;

	public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalleUsuario(String periodo,
			String nroinscrip, int provincia);

	public java.io.File getEstadisticosDetalleExportar(int region, int zona, int sector, int urba, int calle,
			int subgrupo, int categoria, double volumen, String fec_instalacion, String periodo,
			String prob_sub, String ruta) throws java.lang.Exception;

	public List getEstadisticosDetalleExportarList(int region, int zona, int sector, int urba, int calle,
			int subgrupo, int categoria, double volumen, String fec_instalacion, String periodo,
			String prob_sub, String ruta) throws java.lang.Exception;

	public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, String periodo)
			throws Exception;

	public String copiaArchivoTotfac(java.io.File origen, java.io.File destino) throws java.lang.Exception;

	public String ejecutarIntegracionTotfac(String desctinoLocalCopia, String nomjob)
			throws java.sql.SQLException;

	public int getTotfacCantidad() throws java.sql.SQLException, java.lang.Exception;

	public List<TotfacBean> getTotfacDetalle(int pag_actual, int pag_tamanio);

	public String procesarTotfac(String log_user) throws java.lang.Exception;

	public int getCantidadEstadisticosDetalleUsuario(String periodo, String nroinscrip,
			int provincia);

	public int getCantidadEstadisticosDetalle(int provincia, int distrito, int sector, int urba, int calle,
			int subgrupo, int categoria, double volumen, String fec_instalacion, String periodo, String prob_sub);

	public TbPeriodo buscarPeriodoActual() throws Exception;

}