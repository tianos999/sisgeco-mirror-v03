package facturacion.dao;

import comercial.entity.TbNota;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.helper.Parametro;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Session;
import pojo.entity.fa_TableBeanBinding_Importes_PreFacturacion;
import pojo.entity.fa_TableBeanBinding_Recibo_Facturacion_Flag;
import pojo.entity.fac_TableBeanBinding_Baja_Caritas_Suministro;
import pojo.entity.fac_TableBeanBinding_Baja_Desague_Industrial_Facturado;
import pojo.entity.fac_TableBeanBinding_Baja_QR_Visa_Suministro;
import pojo.entity.fac_TableBeanBinding_Baja_Recibo_Facturacion;
import pojo.entity.fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_Datos1;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_Datos2;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_Datos3;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_Datos4;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_Grupos;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_RutasReparto;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_SectoresComerciales;
import to.TO_RecibosSaldoAFavor;

/**
 *
 * @author jacosta
 */
public interface AdministrarReciboDAOLocal {

    public void actualizarReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion) throws Exception;

    public TbReciboFacturacion buscarReciboFacturacion(Session s, String serie, String codigo, String verificacion) throws RuntimeException;

    public TbReciboFacturacion buscarReciboFacturacion(Session s, long idRecFac) throws RuntimeException;

    public TbReciboFacturacion buscarReciboFacturacionConDetalle(Session s, String serie, String codigo, String verificacion) throws RuntimeException;

    public String actualizarMensajesReciboFacturacionMasivoCodCatastral(int idProvincia, int idDistrito, int idSector, int idManzana, int lote, int sublote, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception;

    public String actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(int idProvincia_o, int idDistrito_o, int idSector_o, int idManzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception;

    public String getSiguienteCodNota(Session s, TbNota tbNotaGenerar);
    
    public String getSiguienteCodNotaPago(Session s);
    
    public String getSiguienteCodNotaDevolucion(Session s);

    public String getCodigoVerificacionNota();

    public void registrarNota_ReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion, TbNota tbNota, Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection) throws Exception;

    public String generarPreFacturacion(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public int buscarCantidadSuministros_a_Facturar(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public void actualizarPeriodoEstadoDistrito(Session s, TbPeriodoEstadoDistrito estadoDistrito);

    public String eliminarHistoricoFacturacion(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public String[] buscarEstadoComercialDistrito(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public List<fa_TableBeanBinding_Importes_PreFacturacion> buscarImportesPreFacturacion(Session s, int anio, int mes, Long num_inscripcion);

    public List<fa_TableBeanBinding_Recibo_Facturacion_Flag> buscarReciboFacturacionFlag(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo);

    public List<TbReciboFacturacionCargos> buscarReciboFacturacionCargos(Session s, Long id_corr_recfac);

    public void registrarNota_ReciboColateral(Session sesion, TbReciboColateral tbReciboColateral, TbNota tbNota, Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection) throws Exception;

    public void refacturar_importes(Session sesion, Long num_inscripcion, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public void actualizar_consumos_suministro(DataSource datasource, Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area) throws Exception;

    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion> BajarReciboFacturacion(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int idSector);

    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> BajarReciboFacturacionCargosPaginado(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> BajarReciboFacturacionCargosDirecto(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);

    public Long BajarReciboFacturacionCargosCountPaginado(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int idSector);

    public List<fac_TableBeanBinding_Baja_Recibos_Datos1> BajarReciboDatos1(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos1> BajarReciboDatos1Directo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);

    public List<fac_TableBeanBinding_Baja_Recibos_Datos2> BajarReciboDatos2(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos2> BajarReciboDatos2Directo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);

    public List<fac_TableBeanBinding_Baja_Recibos_Datos3> BajarReciboDatos3(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector,long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos3> BajarReciboDatos3Directo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);

    public List<fac_TableBeanBinding_Baja_Recibos_Datos4> BajarReciboDatos4(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector,long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos4> BajarReciboDatos4Directo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);

    public Long BajarReciboDatos1Count(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);

    public Long BajarReciboDatos2Count(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);

    public Long BajarReciboDatos3Count(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);

    public Long BajarReciboDatos4Count(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);

    public String generarFacturacion(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, boolean dismimuirDuracionVolPromedioAsignadoSuministros,String usuario_responsable) throws Exception;

    public List<fac_TableBeanBinding_Baja_Recibos_Grupos> BajarReciboGrupos(Session s, int id_provincia, int id_distrito);

    public List<fac_TableBeanBinding_Baja_Recibos_SectoresComerciales> BajarReciboSectoresComerciales(Session s, int id_provincia, int id_distrito, int idSector);

    public List<fac_TableBeanBinding_Baja_Recibos_RutasReparto> BajarReciboRutasReparto(Session s, int id_provincia, int id_distrito, int idSector);

    public String generarFacturacion_Directa(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, boolean dismimuirDuracionVolPromedioAsignadoSuministros, String usuario_responsable) throws Exception;

    public String generarCobroSaldoAFavor(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public List<TO_RecibosSaldoAFavor> buscarRecibosCobroSaldoAFavor(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo);

    public String actualizarMensajesReciboFacturacionMasivoZona(int idProvincia, int idDistrito, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int numZona, int idCiclo) throws Exception;

    public String[] buscarEstadoComercialDistritoParaPersonalizarMensajesRecibo(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;
    
    public String generar_nota_recibo_refacturado_by_volumen(Session session, Long num_inscripcion, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int consumo_agua, int consumo_desague, BigDecimal consumo_area, String codUsuario, Long numSolicitud) throws Exception;
    
    public String generar_nota_recibo_refacturado_by_monto(Session session, int tipoTablaConsultar,int id_tipo_documento_pago,Long id_corr_recibo, String codUsuario, Long idCorrMesesRefacturar) throws Exception;
    
    public BigDecimal obtener_monto_nota_recibo_refacturado_by_volumen(DataSource datasource, Long num_inscripcion, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int consumo_agua, int consumo_desague, BigDecimal consumo_area,String codUsuario) throws Exception;        
    
    public String atenderReclamoConsumoAtribuibleUsuarioAnterior(Session session, long numInscripcion, String idUsuario, int tipoDocumentoReclamo, long numDocumentoReclamo, String numRecibos) throws Exception;
    
    //****************************************
    
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion> BajarReciboFacturacionPeriodoSuministros(Session s, int anio, int mes,String suministros);
    
    public Long BajarReciboFacturacionCargosPeriodoSuministrosCountPaginado(Session s, int anio, int mes, String suministros);
    
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> BajarReciboFacturacionCargosPeriodoSuministrosPaginado(Session s, int anio, int mes, String suministros, long offset, int limit);
    
    public Long BajarReciboPeriodoSuministrosDatos1Count(Session s, int anio, int mes, String suministros);
    
    public Long BajarReciboPeriodoSuministrosDatos2Count(Session s, int anio, int mes, String suministros);
    
    public Long BajarReciboPeriodoSuministrosDatos3Count(Session s, int anio, int mes, String suministros);
    
    public Long BajarReciboPeriodoSuministrosDatos4Count(Session s, int anio, int mes, String suministros);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Grupos> BajarReciboGrupos(Session s);
    
    public List<fac_TableBeanBinding_Baja_Recibos_SectoresComerciales> BajarReciboSectoresComerciales(Session s);
    
    public List<fac_TableBeanBinding_Baja_Recibos_RutasReparto> BajarReciboRutasReparto(Session s);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos1> BajarReciboPeriodoSuministrosDatos1(Session s, int anio, int mes, String suministros, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos2> BajarReciboPeriodoSuministrosDatos2(Session s, int anio, int mes, String suministros, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos3> BajarReciboPeriodoSuministrosDatos3(Session s, int anio, int mes, String suministros, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos4> BajarReciboPeriodoSuministrosDatos4(Session s, int anio, int mes, String suministros, long offset, int limit);
    
    public boolean verificarFacturacionGenerada(Session s,int idProvincia,int idDistrito,int idCiclo,int idPeriodoAnio,int idPeriodoMes) throws Exception;
    
    public boolean verificarFacturacionGeneradaSuministro(Session s, int idPeriodoAnio, int idPeriodoMes, Long numSuministro) throws Exception;
    
    public List<fac_TableBeanBinding_Baja_Desague_Industrial_Facturado> bajarDesagueIndustrialFacturado(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);
    
    public List<fac_TableBeanBinding_Baja_Desague_Industrial_Facturado> bajarDesagueIndustrialFacturadoPeriodoSuministros(Session s, int anio, int mes,String suministros);
    
    public void registrarComportamientoComercialEmitirNota(Session s, TbNota tbNota, Parametro parametro, Date now);             
    
    public List<fac_TableBeanBinding_Baja_Caritas_Suministro> BajarReciboCaritasSuministro(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Caritas_Suministro> BajarReciboCaritasSuministroDirecto(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);
    
    public List<fac_TableBeanBinding_Baja_Caritas_Suministro> BajarReciboCaritasSuministroIndividual(Session s, int anio, int mes, String suministros);
    
    public String generacionFacturacionSuministro(Session s, final int anio, final int mes, final long num_inscripcion, final String usuario_responsable) throws Exception;
    
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion> BajarReciboFacturacionEspecialPeriodoSuministros(Session s, int anio, int mes, String suministros);
    
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> BajarReciboFacturacionEspecialCargosPeriodoSuministrosPaginado(Session s, int anio, int mes, String suministros, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos1> BajarReciboEspecialPeriodoSuministrosDatos1(Session s, int anio, int mes, String suministros, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos2> BajarReciboEspecialPeriodoSuministrosDatos2(Session s, int anio, int mes, String suministros, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos3> BajarReciboEspecialPeriodoSuministrosDatos3(Session s, int anio, int mes, String suministros, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_Recibos_Datos4> BajarReciboEspecialPeriodoSuministrosDatos4(Session s, int anio, int mes, String suministros, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> BajarReciboQRVisaSuministro(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit);
    
    public List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> BajarReciboQRVisaSuministroDirecto(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector);
    
    public List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> BajarReciboQRVisaSuministroIndividual(Session s, int anio, int mes, String suministros);
    
    public String generarSimulacionFacturacion(DataSource ds, int anio, int mes, int id_provincia, int id_distrito) throws Exception;
    
    public String generarNotaCreditoPorNotaDebitoProrrateo(Session session, final Long num_inscripcion, final int anio, final int mes, final int id_provincia, final int id_distrito, final int id_ciclo, final int consumo_agua, final int consumo_desague, final BigDecimal consumo_area, final String codUsuario, final Long numSolicitud) throws Exception;
}
