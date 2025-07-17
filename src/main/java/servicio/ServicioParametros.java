/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import comercial.entity.TbParametros;
import comercial.entity.TbPeriodo;
import controlmedidores.business.ConsultaTipoBusiness;
import controlmedidores.business.ConsultaTipoBusinessLocal;
import controlmedidores.dao.ConsultaTipoDAOLocal;
import controlmedidores.delegate.GestionDelegate;
import helperWeb.NombreCampo;
import java.sql.Date;
import java.util.Calendar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author pablojesus
 */
@Service
public class ServicioParametros {
	
	@Autowired
    private GestionDelegate gd;    
    private String serie_recibo_colateral = "";
    private String serie_recibo_facturacion = "";
    private String serie_nota = "";
    private String serie_nota_electronica = "";
    private String serie_nota_devolucion = "";
    private String serie_nota_pago = "";
    private String serie_nota_cobranza = "";
    private String serie_factura_electronica = "";
    private String serie_nota_credito_electronica_factura = "";
    private String serie_nota_debito_electronica_factura = "";
    private String serie_nota_credito_electronica_boleta_venta = "";
    private String serie_nota_debito_electronica_boleta_venta = "";
    private String serie_boleta_venta_electronica = "";
    private String ruc_empresa = "";
    private Double igv = 0.0;
    private int plazoOficioRespuesta;
    private int plazoOficioRespuestaAnterior;
    private int maxCuotasConvenioFactibilidad;
    private Double minCuotaIniConvenioFactibilidadResidencial;
    private Double minCuotaIniConvenioFactibilidadNoResidencial;
    private Double montoMinimoCuotaIniConvenioFactibilidad;
    private int maxCuotasConvenioDeuda;
    private Double minCuotaIniConvenioDeudaResidencial;
    private Double minCuotaIniConvenioDeudaNoResidencial;
    private Double montoMinimoCuotaIniConvenioDeuda;
    private int minimoVolumenM3VentaAgua;
    private int maxConveniosDeuda;
    private int diasAddVencimientoVale;
    private int tiempoVencimientoDAFCertConstMuni;
    private Double tam;
    private String nombrePdteTrass;
    private String profesionPdteTrass;
    private Boolean esEncargadoPdteTrass;
    private String direccionSunass;
    private int plazoDocFalSol;
    private int anio;
    private Date date;
    private Double factorCamaApoyoRelleno;
    private Double factorEliminacionDesmonte;
    private int maxConveniosPorReciboNota;
    private int paramNegociacionResolucion;
    private int paramNegociacionActa;
    private int paramNegociacionRecibo;
    private Integer paramDesistimiento;
    private int anioInferiorReciboConvenioDU;
     private int anioSuperiorReciboConvenioDU;
    private int rangoInferiorMesReciboConvenioDU;
    private int rangoSuperiorMesReciboConvenioDU;
    private int rangoMaxConsumoConvenioDU;
    private int maxNumCuotasClaseResidencialConvenioDU;
    private int maxNumCuotasClaseNOResidencialConvenioDU;
    @Autowired
    private ConsultaTipoBusinessLocal consultaTipoBusinessLocal;
    public ServicioParametros() {
    }

    public void setGd(GestionDelegate gd) {
        this.gd = gd;
    }

    public GestionDelegate getGd() {
        return gd;
    }

    public String getSerie_recibo_colateral() {
        return serie_recibo_colateral;
    }

    public Double getIgv() {
        return igv;
    }

    public Double getTam() {
        return tam;
    }

    public String getNombrePdteTrass() {
        return nombrePdteTrass;
    }

    public String getProfesionPdteTrass() {
        return profesionPdteTrass;
    }

    public String getDireccionSunass() {
        return direccionSunass;
    }

    public Boolean getEsEncargadoPdteTrass() {
        return esEncargadoPdteTrass;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getAnio() {
        Calendar calendar = Calendar.getInstance();
        anio = calendar.get(Calendar.YEAR);
        return anio;
    }

    public void setFactorCamaApoyoRelleno(Double factorCamaApoyoRelleno) {
        this.factorCamaApoyoRelleno = factorCamaApoyoRelleno;
    }

    public void setFactorEliminacionDesmonte(Double factorEliminacionDesmonte) {
        this.factorEliminacionDesmonte = factorEliminacionDesmonte;
    }

    public void cargaParametrosGlobales() throws Exception {
        cargaSerieReciboColateral();
        cargaIGV();
        cargaTAM();
        cargaPlazoOficioRespuesta();
        cargaPlazoOficioRespuestaAnterior();
        cargaMaxCuotasConvenioFactibilidad();
        cargaMaxCuotasConvenioDeuda();
        cargaMaxConveniosDeuda();
        cargarMaxConveniosPorReciboNota();
        cargaMinCuotaIniConvenioFactibilidadResidencial();
        cargaMinCuotaIniConvenioFactibilidadNoResidencial();
        cargaMontoMinimoCuotaIniConvenioFactibilidad();
        cargaMinCuotaIniConvenioDeudaResidencial();
        cargaMinCuotaIniConvenioDeudaNoResidencial();
        cargaMontoMinimoCuotaIniConvenioDeuda();
        cargaMinimoVolumenM3VentaAgua();
        cargaSerieReciboFacturacion();
        cargaSerieNota();
        cargaSerieNotaElectronica();
        cargaSerieNotaDevolucionPago();
        cargaSerieNotaPago();
        cargaSerieNotaCobranza();
        cargaSerieFacturaElectronica();
        cargaSerieNotaCreditoElectronicaFactura();
        cargaSerieNotaDebitoElectronicaFactura();
        cargaSerieNotaCreditoElectronicaBoletaVenta();
        cargaSerieNotaDebitoElectronicaBoletaVenta();
        cargaSerieBoletaVentaElectronica();
        cargaRucEmpresa();
        cargaDiasAddVencimientoVale();
        cargaTiempoVencimientoDAFCertConstMuni();
        cargaNombrePresidenteTrass();
        cargaProfesionPresidenteTrass();
        cargaEsEncargadoPresidenteTrass();
        cargaDireccionSunass();
        cargaFactorCamaApoyoRelleno();
        cargaFactorEliminacionDesmonte();
        cargaPlazoDocFalSol();
        cargaParamNegociacionResolucion();
        cargaParamNegociacionActa();
        cargaParamNegociacionRecibo();
        cargaParamDesistimiento();
        cargaAnioInferiorReciboConvenioDU();
        cargaAnioSuperiorReciboConvenioDU();
        cargaRangoInferiorReciboConvenioDU();
        cargaRangoSuperiorReciboConvenioDU();
        cargaRangoMaxConsumoConvenioDU();
        cargaMaxNumCuotasClaseResidencialConvenioDU();
        cargaMaxNumCuotasClaseNOResidencialConvenioDU();
    }

    public void destruirParametros() {
        serie_recibo_colateral = null;
        serie_recibo_facturacion = null;
        serie_nota = null;
        serie_nota_electronica = null;
        serie_nota_devolucion = null;       
        serie_factura_electronica = null;
        serie_nota_credito_electronica_factura = null;
        serie_nota_debito_electronica_factura = null;
        serie_nota_credito_electronica_boleta_venta = null;
        serie_nota_debito_electronica_boleta_venta = null;
        serie_boleta_venta_electronica = null;
        ruc_empresa = null;
        serie_nota_pago = null;
        serie_nota_cobranza = null;
        igv = null;
        tam = null;
        minCuotaIniConvenioFactibilidadResidencial = null;
        minCuotaIniConvenioDeudaNoResidencial = null;
        minCuotaIniConvenioFactibilidadNoResidencial = null;
        minCuotaIniConvenioFactibilidadResidencial = null;
        montoMinimoCuotaIniConvenioDeuda = null;
        minimoVolumenM3VentaAgua = 0;
        montoMinimoCuotaIniConvenioFactibilidad = null;
        tiempoVencimientoDAFCertConstMuni = 0;
        nombrePdteTrass = null;
        profesionPdteTrass = null;
        esEncargadoPdteTrass = null;
        direccionSunass = null;
        factorCamaApoyoRelleno = null;
        factorEliminacionDesmonte = null;
        plazoDocFalSol = 0;
        paramNegociacionResolucion = 0;
        paramNegociacionActa = 0;
        paramNegociacionRecibo = 0;
        paramDesistimiento = 0;
        anioInferiorReciboConvenioDU = 0;
        anioSuperiorReciboConvenioDU = 0;
        rangoInferiorMesReciboConvenioDU = 0;
        rangoSuperiorMesReciboConvenioDU = 0;
        rangoMaxConsumoConvenioDU = 0;
        maxNumCuotasClaseResidencialConvenioDU = 0;
        maxNumCuotasClaseNOResidencialConvenioDU = 0;
    }

    private void cargaTiempoVencimientoDAFCertConstMuni() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.TPO_VENC_CER_POS_MUN);
        if (parametro != null) {
            tiempoVencimientoDAFCertConstMuni = Integer.parseInt(parametro.getValor());
        }
    }

    private void cargaSerieReciboColateral() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.recibo_recolector_serie);
        if (parametro != null) {
            serie_recibo_colateral = parametro.getValor();
        }
    }

    private void cargaSerieReciboFacturacion() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.RECIBO_FACTURACION_SERIE);
        if (parametro != null) {
            serie_recibo_facturacion = parametro.getValor();
        }
    }

    private void cargaSerieNota() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.NOTA_SERIE);
        if (parametro != null) {
            serie_nota = parametro.getValor();
        }
    }
    
    private void cargaSerieNotaElectronica() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.NOTA_ELECTRONICA_SERIE);
        if (parametro != null) {
            serie_nota_electronica = parametro.getValor();
        }
    }
    private void cargaSerieNotaDevolucionPago() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.NOTA_DEVOLUCION_SERIE);
        if (parametro != null) {
            serie_nota_devolucion = parametro.getValor();
        }
    }
    
    private void cargaSerieFacturaElectronica() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.FACTURA_E_SERIE);
        if (parametro != null) {
            serie_factura_electronica = parametro.getValor();
        }
    }
    
    private void cargaSerieNotaCreditoElectronicaFactura() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.NOTA_CRED_E_SERIE_F);
        if (parametro != null) {
            serie_nota_credito_electronica_factura = parametro.getValor();
        }
    }
    private void cargaSerieNotaDebitoElectronicaFactura() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.NOTA_DEBI_E_SERIE_F);
        if (parametro != null) {
            serie_nota_debito_electronica_factura = parametro.getValor();
        }
    }
    private void cargaSerieNotaCreditoElectronicaBoletaVenta() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.NOTA_CRED_E_SERIE_BV);
        if (parametro != null) {
            serie_nota_credito_electronica_boleta_venta = parametro.getValor();
        }
    }
    private void cargaSerieNotaDebitoElectronicaBoletaVenta() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.NOTA_DEBI_E_SERIE_BV);
        if (parametro != null) {
            serie_nota_debito_electronica_boleta_venta = parametro.getValor();
        }
    }
    
    private void cargaSerieBoletaVentaElectronica() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.BOLETA_E_SERIE);
        if (parametro != null) {
            serie_boleta_venta_electronica = parametro.getValor();
        }
    }
    
    private void cargaRucEmpresa() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.RUC_EMPRESA);
        if (parametro != null) {
            ruc_empresa = parametro.getValor();
        }
    }
    
    private void cargaSerieNotaPago() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.NOTA_PAGO_SERIE);
        if (parametro != null) {
            serie_nota_pago = parametro.getValor();
        }
    }
    
    private void cargaSerieNotaCobranza() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.NOTA_COBRANZA_SERIE);
        if (parametro != null) {
            serie_nota_cobranza = parametro.getValor();
        }
    }
    
    private void cargaIGV() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.igv);
        if (parametro != null) {
            igv = new Double(parametro.getValor());
        }
    }

    private void cargaTAM() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.TAM);
        if (parametro != null) {
            tam = new Double(parametro.getValor());
        }
    }

    private void cargaDiasAddVencimientoVale() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.NUM_DIAS_VENC_VALES);
        if (parametro != null) {
            diasAddVencimientoVale = new Integer(parametro.getValor());
        }
    }

    private void cargaPlazoOficioRespuesta() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.plazoOficioRespuesta);
        if (parametro != null) {
            plazoOficioRespuesta = new Integer(parametro.getValor());
        }
    }
    
    private void cargaPlazoOficioRespuestaAnterior() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.plazoOficioRespuestaAnterior);
        if (parametro != null) {
            plazoOficioRespuestaAnterior = new Integer(parametro.getValor());
        }
    }

    private void cargaMaxCuotasConvenioFactibilidad() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MAX_CUOTA_CONVE_FACTIBILIDAD);
        if (parametro != null) {
            maxCuotasConvenioFactibilidad = new Integer(parametro.getValor());
        }
    }

    private void cargaMaxCuotasConvenioDeuda() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MAX_CUOTA_CONVE_DEUDA);
        if (parametro != null) {
            maxCuotasConvenioDeuda = new Integer(parametro.getValor());
        }
    }

    private void cargaMaxConveniosDeuda() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MAX_CONVENIOS_DEUDA);
        if (parametro != null) {
            maxConveniosDeuda = new Integer(parametro.getValor());
        }
    }

    private void cargarMaxConveniosPorReciboNota() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MAX_CONVENIOS_POR_NOTA);
        if (parametro != null) {
            maxConveniosPorReciboNota = new Integer(parametro.getValor());
        }
    }

    private void cargaMinCuotaIniConvenioFactibilidadResidencial() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MIN_CUOTA_INI_CONVE_FACTIBILIDAD_RESIDENCIAL);
        if (parametro != null) {
            minCuotaIniConvenioFactibilidadResidencial = new Double(parametro.getValor());
        }
    }

    private void cargaMinCuotaIniConvenioFactibilidadNoResidencial() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MIN_CUOTA_INI_CONVE_FACTIBILIDAD_NO_RESIDENCIAL);
        if (parametro != null) {
            minCuotaIniConvenioFactibilidadNoResidencial = new Double(parametro.getValor());
        }
    }

    private void cargaMontoMinimoCuotaIniConvenioFactibilidad() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MONTO_MIN_CUOTA_CONVE_FACTIBILIDAD);
        if (parametro != null) {
            montoMinimoCuotaIniConvenioFactibilidad = new Double(parametro.getValor());
        }
    }

    private void cargaMinCuotaIniConvenioDeudaResidencial() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MIN_CUOTA_INI_CONVE_DEUDA_RESIDENCIAL);
        if (parametro != null) {
            minCuotaIniConvenioDeudaResidencial = new Double(parametro.getValor());
        }
    }

    private void cargaMinCuotaIniConvenioDeudaNoResidencial() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MIN_CUOTA_INI_CONVE_DEUDA_NO_RESIDENCIAL);
        if (parametro != null) {
            minCuotaIniConvenioDeudaNoResidencial = new Double(parametro.getValor());
        }
    }

    private void cargaMontoMinimoCuotaIniConvenioDeuda() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MONTO_MIN_CUOTA_CONVE_DEUDA);
        if (parametro != null) {
            montoMinimoCuotaIniConvenioDeuda = new Double(parametro.getValor());
        }
    }

    private void cargaMinimoVolumenM3VentaAgua() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MIN_VOL_VENTA_M3);
        if (parametro != null) {
            minimoVolumenM3VentaAgua = new Integer(parametro.getValor());
        }
    }

    private void cargaNombrePresidenteTrass() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.NOMB_PDTE_SUNASS);
        if (parametro != null) {
            nombrePdteTrass = parametro.getValor();
        }
    }

    private void cargaProfesionPresidenteTrass() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.PROF_PDTE_SUNASS);
        if (parametro != null) {
            profesionPdteTrass = parametro.getValor();
        }
    }

    private void cargaEsEncargadoPresidenteTrass() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.ES_ENC_PDTE_SUNASS);
        if (parametro != null) {
            esEncargadoPdteTrass = parametro.getValor().equals("SI");
        }
    }

    private void cargaDireccionSunass() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.DIREC_SUNASS);
        if (parametro != null) {
            direccionSunass = parametro.getValor();
        }
    }

    private void cargaFactorCamaApoyoRelleno() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.FACTOR_CAMA_APOYO);
        if (parametro != null) {
            factorCamaApoyoRelleno = Double.parseDouble(parametro.getValor());
        }
    }

    private void cargaFactorEliminacionDesmonte() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.FACTOR_ELIM_DESMONTE);
        if (parametro != null) {
            factorEliminacionDesmonte = Double.parseDouble(parametro.getValor());
        }
    }

    private void cargaPlazoDocFalSol() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.PLZ_DOC_FAL_SOL);
        if (parametro != null) {
            setPlazoDocFalSol(Integer.parseInt(parametro.getValor()));
        }
    }

    private void cargaParamNegociacionResolucion() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.PARAM_NEGOCIACION_RESOLUCION);
        if (parametro != null) {
            setParamNegociacionResolucion(Integer.parseInt(parametro.getValor()));
        }
    }

    private void cargaParamNegociacionActa() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.PARAM_NEGOCIACION_ACTA);
        if (parametro != null) {
            setParamNegociacionActa(Integer.parseInt(parametro.getValor()));
        }
    }

    private void cargaParamNegociacionRecibo() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.PARAM_NEGOCIACION_RECIBO);
        if (parametro != null) {
            setParamNegociacionRecibo(Integer.parseInt(parametro.getValor()));
        }
    }
    
    private void cargaParamDesistimiento() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.PARAM_DESISTIMIENTO);
        if (parametro != null) {
            setParamDesistimiento(Integer.parseInt(parametro.getValor()));
        }
    }
    
    private void cargaAnioInferiorReciboConvenioDU() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.ANIO_INF_RECIBO_CONVENIO_DU);
        if (parametro != null) {
            anioInferiorReciboConvenioDU = Integer.parseInt(parametro.getValor());
        }
    }
    
    private void cargaAnioSuperiorReciboConvenioDU() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.ANIO_SUP_RECIBO_CONVENIO_DU);
        if (parametro != null) {
            anioSuperiorReciboConvenioDU = Integer.parseInt(parametro.getValor());
        }
    }
    
    private void cargaRangoInferiorReciboConvenioDU() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.RANGO_INF_MES_RECIBO_CONVE_DU);
        if (parametro != null) {
            rangoInferiorMesReciboConvenioDU = Integer.parseInt(parametro.getValor());
        }
    }
    
    private void cargaRangoSuperiorReciboConvenioDU() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.RANGO_SUP_MES_RECIBO_CONVE_DU);
        if (parametro != null) {
            rangoSuperiorMesReciboConvenioDU = Integer.parseInt(parametro.getValor());
        }
    }
    
    private void cargaRangoMaxConsumoConvenioDU() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.RANGO_MAX_CONSUMO_CONVE_DU);
        if (parametro != null) {
            rangoMaxConsumoConvenioDU = Integer.parseInt(parametro.getValor());
        }
    }
    
    private void cargaMaxNumCuotasClaseResidencialConvenioDU() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MAX_NUM_CUOTAS_CLASE_RESIDENCIAL_CONVE_DU);
        if (parametro != null) {
            maxNumCuotasClaseResidencialConvenioDU = Integer.parseInt(parametro.getValor());
        }
    }
    
    private void cargaMaxNumCuotasClaseNOResidencialConvenioDU() throws Exception {
        TbParametros parametro = gd.buscarParametro(NombreCampo.MAX_NUM_CUOTAS_CLASE_NO_RESIDENCIAL_CONVE_DU);
        if (parametro != null) {
            maxNumCuotasClaseNOResidencialConvenioDU = Integer.parseInt(parametro.getValor());
        }
    }
    
    public void setPlazoDocFalSol(int plazoDocFalSol) {
        this.plazoDocFalSol = plazoDocFalSol;
    }

    public int getTiempoVencimientoDAFCertConstMuni() {
        return tiempoVencimientoDAFCertConstMuni;
    }

    public int getPlazoOficioRespuesta() {
        return plazoOficioRespuesta;
    }
    
    public int getPlazoOficioRespuestaAnterior() {
        return plazoOficioRespuestaAnterior;
    }

    public int getMaxConveniosDeuda() {
        return maxConveniosDeuda;
    }

    public int getMaxCuotasConvenioDeuda() {
        return maxCuotasConvenioDeuda;
    }

    public int getMaxCuotasConvenioFactibilidad() {
        return maxCuotasConvenioFactibilidad;
    }

    public Double getMinCuotaIniConvenioDeudaNoResidencial() {
        return minCuotaIniConvenioDeudaNoResidencial;
    }

    public Double getMinCuotaIniConvenioDeudaResidencial() {
        return minCuotaIniConvenioDeudaResidencial;
    }

    public Double getMinCuotaIniConvenioFactibilidadNoResidencial() {
        return minCuotaIniConvenioFactibilidadNoResidencial;
    }

    public Double getMinCuotaIniConvenioFactibilidadResidencial() {
        return minCuotaIniConvenioFactibilidadResidencial;
    }

    public Double getMontoMinimoCuotaIniConvenioDeuda() {
        return montoMinimoCuotaIniConvenioDeuda;
    }

    public Double getMontoMinimoCuotaIniConvenioFactibilidad() {
        return montoMinimoCuotaIniConvenioFactibilidad;
    }

    public String getSerie_recibo_facturacion() {
        return serie_recibo_facturacion;
    }

    public String getSerie_nota() {
        return serie_nota;
    }

    public String getSerie_nota_electronica() {
        return serie_nota_electronica;
    }
    
    public String getSerie_nota_devolucion() {
        return serie_nota_devolucion;
    }

    public String getSerie_factura_electronica() {
        return serie_factura_electronica;
    }

    public int getAnioInferiorReciboConvenioDU() {
        return anioInferiorReciboConvenioDU;
    }
    
    public int getAnioSuperiorReciboConvenioDU() {
        return anioSuperiorReciboConvenioDU;
    }
    
    public int getRangoInferiorMesReciboConvenioDU() {
        return rangoInferiorMesReciboConvenioDU;
    }

    public int getRangoSuperiorMesReciboConvenioDU() {
        return rangoSuperiorMesReciboConvenioDU;
    }

    public int getRangoMaxConsumoConvenioDU() {
        return rangoMaxConsumoConvenioDU;
    }

    public int getMaxNumCuotasClaseResidencialConvenioDU() {
        return maxNumCuotasClaseResidencialConvenioDU;
    }

    public int getMaxNumCuotasClaseNOResidencialConvenioDU() {
        return maxNumCuotasClaseNOResidencialConvenioDU;
    }
    
    public String getSerie_nota_credito_electronica_factura() {
        return serie_nota_credito_electronica_factura;
    }

    public String getSerie_boleta_venta_electronica() {
        return serie_boleta_venta_electronica;
    }

    public String getSerie_nota_debito_electronica_factura() {
        return serie_nota_debito_electronica_factura;
    }

    public String getSerie_nota_credito_electronica_boleta_venta() {
        return serie_nota_credito_electronica_boleta_venta;
    }

    public String getSerie_nota_debito_electronica_boleta_venta() {
        return serie_nota_debito_electronica_boleta_venta;
    }
    
    public String getRuc_empresa() {
        return ruc_empresa;
    }
    
    public String getSerie_nota_cobranza() {
        return serie_nota_cobranza;
    }
    
    public int getMinimoVolumenM3VentaAgua() {
        return minimoVolumenM3VentaAgua;
    }

    public int getDiasAddVencimientoVale() {
        return diasAddVencimientoVale;
    }

    public Double getFactorCamaApoyoRelleno() {
        return factorCamaApoyoRelleno;
    }

    public Double getFactorEliminacionDesmonte() {
        return factorEliminacionDesmonte;
    }

    public int getPlazoDocFalSol() {
        return plazoDocFalSol;
    }

    public int getMaxConveniosPorReciboNota() {
        return maxConveniosPorReciboNota;
    }

    public String getSerie_nota_pago() {
        return serie_nota_pago;
    }

    public int getParamNegociacionResolucion() throws Exception {
        cargaParamNegociacionResolucion();
        return paramNegociacionResolucion;
    }

    public void setParamNegociacionResolucion(int paramNegociacionResolucion) {
        this.paramNegociacionResolucion = paramNegociacionResolucion;
    }

    public int getParamNegociacionActa() throws Exception {
        cargaParamNegociacionActa();
        return paramNegociacionActa;
    }

    public void setParamNegociacionActa(int paramNegociacionActa) {
        this.paramNegociacionActa = paramNegociacionActa;
    }

    public int getParamNegociacionRecibo() throws Exception {
        cargaParamNegociacionRecibo();
        return paramNegociacionRecibo;
    }

    public void setParamNegociacionRecibo(int paramNegociacionRecibo) {
        this.paramNegociacionRecibo = paramNegociacionRecibo;
    }

    public Integer getParamDesistimiento() throws Exception{
        cargaParamDesistimiento();
        return paramDesistimiento;
    }

    public void setParamDesistimiento(Integer paramDesistimiento) {
        this.paramDesistimiento = paramDesistimiento;
    }  
    
//    private void cargaTAM() throws Exception {
//        TbPeriodo tbPeriodo = gd.buscarPeriodoActual();
//        if (tbPeriodo != null) {
//            tam = (tbPeriodo.getTasaInteres()).doubleValue();
//        } 
//    }
    
    public String getParametro(String idParametro) throws Exception {
        String valor = "";
        TbParametros parametro = consultaTipoBusinessLocal.getParametro(idParametro);
        if (parametro != null) valor = parametro.getValor();        
        return valor;
    }
}
