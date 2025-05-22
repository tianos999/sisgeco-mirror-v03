/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.facade;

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
    
    public void procesarDatosConsumoAnio(java.lang.String anio);

    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, java.lang.String periodo_ini, java.lang.String periodo_fin) throws Exception;

    public java.util.List<TbDistrito> getDistritos(int regcod)throws Exception;

    public java.util.List<TbProvincia> getProvincias()throws Exception;

    public java.util.List<CategoriaBean> getCategorias()throws Exception;

    public java.util.List getDatos(int pag_actual, int pag_tamanio, java.lang.String fecIni, java.lang.String fecFin, int region, int zona, int categoria);

    public int getNumeroRegistros(java.lang.String fecIni, java.lang.String fecFin, int region, int zona, int categoria);

    public java.util.List<RegistroConsumoBean> getHisConsPor(java.lang.String per_ini, java.lang.String per_fin, java.lang.String nro_inscrip, int region, int zona);

//    public void actualizarTbHistoricoConsumoDiario(TbHistoricoConsumoDiario tbHistoricoConsumoDiario);
//
//    public void insertarHistConsumoDiario(TbHistoricoConsumoDiario tbHistoricoConsumoDiario, TbDurPeriodo tbPeriodo) throws java.lang.Exception;

    public TbPeriodo buscarPeriodo(java.lang.String periodo)throws Exception;

//    public java.lang.Double obtenerConsumoMensual(TbHistoricoConsumoDiario tbHistoricoConsumoDiario, TbDurPeriodo tbperiodo);

    public java.util.List<TableBeanBinding_HistoricoConsumoDiario> getListaHistoricoLecturasDiarias(java.lang.String numInscrip, java.lang.String periodo);

    public java.util.List getDatosCD(int pag_actual, int pag_tamanio, java.lang.String periodo, int region, int zona, int categoria);

//    public TbHistoricoConsumoDiario buscaTbHistoricoConsumoDiario(java.lang.Object id);

    public java.lang.String getIdMedidorCliente(java.lang.String num_inscrip);

    public java.util.List<TableBeanBinding_PeriodosProcesados> getTableBeanBinding_PeriodosProcesados(java.lang.String periodo);

    public int verificarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, java.lang.String periodo) throws Exception;

    public java.util.List<TbZona> getZonas(int regcod, int locacod)throws Exception;

    public java.util.List<TbVia> getVias(int regcod, int zoncod)throws Exception;

    public java.util.List<TbSectorComercial> getSectores(int regcod, int zoncod)throws Exception;

    public java.util.List<TbGrupo> getGrupos(int regcod)throws Exception;

    public java.util.List<TbObjetoTipo> getTipoAnalisis()throws Exception;

    public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual, int pag_tamanio, int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub);

    public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual, int pag_tamanio, String parametro_orden, String orden, int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub);

    public int getEstadisticosCantidad(int region, int zona, int sector, int urba, int calle, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub) throws Exception;

    public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalleUsuario(java.lang.String periodo, java.lang.String nroinscrip, int provincia);

    public java.io.File getEstadisticosDetalleExportar(int region, int zona, int sector, int urba, int calle, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub, java.lang.String ruta) throws java.lang.Exception;

    public java.util.List getEstadisticosDetalleExportarList(int region, int zona, int sector, int urba, int calle, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub, java.lang.String ruta) throws java.lang.Exception;

    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, java.lang.String periodo) throws Exception;

    public java.lang.String copiaArchivoTotfac(java.io.File origen, java.io.File destino) throws java.lang.Exception;

    public java.lang.String ejecutarIntegracionTotfac(java.lang.String desctinoLocalCopia, java.lang.String nomjob) throws java.sql.SQLException;

    public int getTotfacCantidad() throws java.sql.SQLException, java.lang.Exception;

    public java.util.List<TotfacBean> getTotfacDetalle(int pag_actual, int pag_tamanio);

    public java.lang.String procesarTotfac(java.lang.String log_user) throws java.lang.Exception;

    public int getCantidadEstadisticosDetalleUsuario(java.lang.String periodo, java.lang.String nroinscrip, int provincia);
    
    public int getCantidadEstadisticosDetalle(int provincia, int distrito, int sector, int urba, int calle, int subgrupo, int categoria, double volumen, String fec_instalacion,
            String periodo, String prob_sub);
    
    public TbPeriodo buscarPeriodoActual() throws Exception;
    
}
