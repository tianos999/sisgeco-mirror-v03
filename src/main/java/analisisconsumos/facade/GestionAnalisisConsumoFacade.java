/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.facade;

import java.io.File;
import java.sql.SQLException;
import java.util.List;

import analisisconsumos.business.ConsultarLocal;
import analisisconsumos.business.ConsumoDiarioLocal;
import analisisconsumos.business.ConsumosBeanBindingLocal;
import analisisconsumos.business.ConsumosConsultaTipoLocal;
import analisisconsumos.business.CopiaArchivosLocal;
import analisisconsumos.business.GenerarEstadisticaConsumoLocal;
import analisisconsumos.business.IntegrarConsumosLocal;
import analisisconsumos.business.PaginacionHisConsLocal;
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
public class GestionAnalisisConsumoFacade implements GestionAnalisisConsumoFacadeRemote{
    
    @Override
    public void procesarDatosConsumoAnio( String anio ){
        estadisticaConsumoLocal.procesarDatosConsumoAnio(anio);
    }

    @Override
    public void procesarDatosCaidaConsumoPeriodo( int region, int zona, int categoria, String periodo_ini, String periodo_fin ) throws Exception{
        estadisticaConsumoLocal.procesarDatosCaidaConsumoPeriodo(region, zona, categoria, periodo_ini, periodo_fin);
    }

    @Override
    public List<TbDistrito> getDistritos( int regcod )throws Exception{
        return estadisticaConsumoLocal.getDistritos(regcod);
    }

    @Override
    public List<TbProvincia> getProvincias()throws Exception{
        return estadisticaConsumoLocal.getProvincias();
    }

    @Override
    public List<CategoriaBean> getCategorias()throws Exception{
        return estadisticaConsumoLocal.getCategorias();
    }

    @Override
    public List getDatos( int pag_actual, int pag_tamanio, String fecIni, String fecFin, int region, int zona, int categoria ){
        return paginacionHisConsLocal.getDatos(pag_actual, pag_tamanio, fecIni, fecFin, region, zona, categoria);
    }

    @Override
    public int getNumeroRegistros( String fecIni, String fecFin, int region, int zona, int categoria ){
        return paginacionHisConsLocal.getNumeroRegistros(fecIni, fecFin, region, zona, categoria);
    }

    @Override
    public List<RegistroConsumoBean> getHisConsPor(String per_ini, String per_fin, String nro_inscrip, int region, int zona) {
        return consultarLocal.getHisConsPor(per_ini, per_fin, nro_inscrip, region, zona);
    }

    /**********************ConsumoDiario*****************************/

//    public void insertarHistConsumoDiario(TbHistoricoConsumoDiario tbHistoricoConsumoDiario,TbDurPeriodo tbPeriodo) throws Exception {
//        consumoDiarioLocal.insertarHistConsumoDiario(tbHistoricoConsumoDiario,tbPeriodo);
//    }
//
//    public void actualizarTbHistoricoConsumoDiario(TbHistoricoConsumoDiario tbHistoricoConsumoDiario) {
//        consumoDiarioLocal.actualizarTbHistoricoConsumoDiario(tbHistoricoConsumoDiario);
//    }

    @Override
    public TbPeriodo buscarPeriodo(String periodo) throws Exception{
        return consumosConsultaTipoLocal.buscarPeriodo(periodo);
    }

//    public Double obtenerConsumoMensual(TbHistoricoConsumoDiario tbHistoricoConsumoDiario, TbDurPeriodo tbperiodo)   {
//        return consumoDiarioLocal.obtenerConsumoMensual(tbHistoricoConsumoDiario,tbperiodo);
//    }

    @Override
    public List<TableBeanBinding_HistoricoConsumoDiario> getListaHistoricoLecturasDiarias( String numInscrip, String periodo   ) {
        return consumosBeanBindingLocal.getListaHistoricoLecturasDiarias(numInscrip, periodo);
    }
    @Override
    public List getDatosCD( int pag_actual, int pag_tamanio, String periodo, int region, int zona, int categoria ){
        return paginacionHisConsLocal.getDatosCD(pag_actual, pag_tamanio, periodo, region, zona, categoria);
    }

//    public TbHistoricoConsumoDiario buscaTbHistoricoConsumoDiario( Object id ) {
//        return consultarLocal.buscaTbHistoricoConsumoDiario(id);
//    }

    @Override
    public String getIdMedidorCliente(String num_inscrip) {
        return consultarLocal.getIdMedidorCliente(num_inscrip);
    }
    @Override
    public List<TableBeanBinding_PeriodosProcesados> getTableBeanBinding_PeriodosProcesados(String periodo) {
         return consumosBeanBindingLocal.getTableBeanBinding_PeriodosProcesados(periodo);
    }
    @Override
    public void procesarDatosCaidaConsumoPeriodo( int region, int zona, int categoria,
            String periodo ) throws Exception{
        estadisticaConsumoLocal.procesarDatosCaidaConsumoPeriodo(region, zona, categoria, periodo);
    }
    @Override
    public int verificarDatosCaidaConsumoPeriodo( int region, int zona, int categoria,
            String periodo ) throws Exception{
        return estadisticaConsumoLocal.verificarDatosCaidaConsumoPeriodo(region, zona, categoria, periodo);
    }
    @Override
    public List<TbZona> getZonas(int regcod,int locacod)throws Exception{
        List<TbZona> lista=consumosConsultaTipoLocal.getZonas(regcod, locacod);
        return lista;
    }
    @Override
    public List<TbVia> getVias(int regcod,int zoncod)throws Exception{
        List<TbVia> lista=consumosConsultaTipoLocal.getVias(regcod, zoncod);
        return lista;
    }
    @Override
    public List<TbSectorComercial> getSectores(int regcod,int zoncod)throws Exception{
        List<TbSectorComercial> lista=consumosConsultaTipoLocal.getSectores(regcod, zoncod);
        return lista;
    }
    @Override
    public List<TbGrupo> getGrupos(int regcod)throws Exception{
        List<TbGrupo> lista=consumosConsultaTipoLocal.getGrupos(regcod);
        return lista;
    }
    @Override
    public List<TbObjetoTipo> getTipoAnalisis()throws Exception{
        return consumosConsultaTipoLocal.getTipoAnalisis();
    }
    @Override
    public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual, int pag_tamanio, int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub){
        return paginacionHisConsLocal.getEstadisticosDetalle(pag_actual, pag_tamanio, provincia, distrito, sector, zona, via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
    }

    @Override
    public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual, int pag_tamanio, String parametro_orden, String orden,int provincia, int distrito, int sector, int zona, int via, int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub){
        return paginacionHisConsLocal.getEstadisticosDetalle(pag_actual, pag_tamanio, parametro_orden, orden, provincia, distrito, sector, zona, via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
    }
    @Override
    public int getEstadisticosCantidad( int region, int zona,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen, String fec_instalacion,
            String periodo, String prob_sub) throws Exception{
        return paginacionHisConsLocal.getEstadisticosCantidad(region, zona, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
    }
    @Override
    public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalleUsuario(
            java.lang.String periodo, java.lang.String nroinscrip, int provincia){
        return paginacionHisConsLocal.getEstadisticosDetalleUsuario(periodo, nroinscrip, provincia);
    }
    @Override
    public File getEstadisticosDetalleExportar( int region, int zona,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen,
            String fec_instalacion, String periodo, String prob_sub, String ruta)throws Exception{
        return paginacionHisConsLocal.getEstadisticosDetalleExportar(region, zona, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub, ruta);
    }
    @Override
    public List getEstadisticosDetalleExportarList( int region, int zona,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen,
            String fec_instalacion, String periodo, String prob_sub, String ruta)throws Exception{
        return paginacionHisConsLocal.getEstadisticosDetalleExportarList(region, zona, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub, ruta);
    }
    @Override
    public String copiaArchivoTotfac( File origen, File  destino) throws Exception{
        return copiaArchivosLocal.copiaArchivoTotfac(origen, destino);
    }

    @Override
    public String  ejecutarIntegracionTotfac( String desctinoLocalCopia, String nomjob ) throws SQLException{
        return integrarConsumosLocal.ejecutarIntegracionTotfac(desctinoLocalCopia, nomjob);
    }

    @Override
    public int getTotfacCantidad( ) throws SQLException, Exception{
        return paginacionHisConsLocal.getTotfacCantidad();
    }

    @Override
    public List<TotfacBean> getTotfacDetalle( int pag_actual, int pag_tamanio ){
        return paginacionHisConsLocal.getTotfacDetalle(pag_actual, pag_tamanio);
    }

    @Override
    public String procesarTotfac( String log_user ) throws Exception{
        return integrarConsumosLocal.procesarTotfac(log_user);
    }

    public ConsultarLocal getConsultarLocal() {
        return consultarLocal;
    }

    public void setConsultarLocal(ConsultarLocal consultarLocal) {
        this.consultarLocal = consultarLocal;
    }

    public ConsumoDiarioLocal getConsumoDiarioLocal() {
        return consumoDiarioLocal;
    }

    public void setConsumoDiarioLocal(ConsumoDiarioLocal consumoDiarioLocal) {
        this.consumoDiarioLocal = consumoDiarioLocal;
    }

    public ConsumosBeanBindingLocal getConsumosBeanBindingLocal() {
        return consumosBeanBindingLocal;
    }

    public void setConsumosBeanBindingLocal(ConsumosBeanBindingLocal consumosBeanBindingLocal) {
        this.consumosBeanBindingLocal = consumosBeanBindingLocal;
    }

    public ConsumosConsultaTipoLocal getConsumosConsultaTipoLocal() {
        return consumosConsultaTipoLocal;
    }

    public void setConsumosConsultaTipoLocal(ConsumosConsultaTipoLocal consumosConsultaTipoLocal) {
        this.consumosConsultaTipoLocal = consumosConsultaTipoLocal;
    }

    public CopiaArchivosLocal getCopiaArchivosLocal() {
        return copiaArchivosLocal;
    }

    public void setCopiaArchivosLocal(CopiaArchivosLocal copiaArchivosLocal) {
        this.copiaArchivosLocal = copiaArchivosLocal;
    }

    public GenerarEstadisticaConsumoLocal getEstadisticaConsumoLocal() {
        return estadisticaConsumoLocal;
    }

    public void setEstadisticaConsumoLocal(GenerarEstadisticaConsumoLocal estadisticaConsumoLocal) {
        this.estadisticaConsumoLocal = estadisticaConsumoLocal;
    }

    public IntegrarConsumosLocal getIntegrarConsumosLocal() {
        return integrarConsumosLocal;
    }

    public void setIntegrarConsumosLocal(IntegrarConsumosLocal integrarConsumosLocal) {
        this.integrarConsumosLocal = integrarConsumosLocal;
    }

    public PaginacionHisConsLocal getPaginacionHisConsLocal() {
        return paginacionHisConsLocal;
    }

    public void setPaginacionHisConsLocal(PaginacionHisConsLocal paginacionHisConsLocal) {
        this.paginacionHisConsLocal = paginacionHisConsLocal;
    }

    @Override
    public int getCantidadEstadisticosDetalleUsuario(java.lang.String periodo, java.lang.String nroinscrip, int provincia){
        return paginacionHisConsLocal.getCantidadEstadisticosDetalleUsuario(periodo, nroinscrip, provincia);
    }
    @Override
    public int getCantidadEstadisticosDetalle(int provincia, int distrito, int sector, int urba, int calle, int subgrupo, int categoria, double volumen, String fec_instalacion,
            String periodo, String prob_sub){
        return paginacionHisConsLocal.getCantidadEstadisticosDetalle(provincia, distrito, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
    }
    
    @Override
    public TbPeriodo buscarPeriodoActual() throws Exception{
        return consumosConsultaTipoLocal.buscarPeriodoActual();
    }

    IntegrarConsumosLocal integrarConsumosLocal;

    CopiaArchivosLocal copiaArchivosLocal;

    ConsumoDiarioLocal consumoDiarioLocal;

    ConsumosBeanBindingLocal consumosBeanBindingLocal;

    ConsumosConsultaTipoLocal consumosConsultaTipoLocal;

    GenerarEstadisticaConsumoLocal estadisticaConsumoLocal;

    PaginacionHisConsLocal paginacionHisConsLocal;

    ConsultarLocal consultarLocal;

}
