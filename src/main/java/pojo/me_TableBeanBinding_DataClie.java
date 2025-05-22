/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */

@Entity
@NamedNativeQueries({    
     @NamedNativeQuery(name = "me_TableBeanBinding_DataClie.getDataClieFacturacionCortada",
        query = "select * from sp_cob_get_info_suministros_fact_cortada_service(?);", resultSetMapping = "miMappingGetDataClie"),
     @NamedNativeQuery(name = "me_TableBeanBinding_DataClie.getDataClieProvinciaDistritoCiclo",
        query = "select * from sp_cob_get_info_suministros_data_clie(?,?,?);", resultSetMapping = "miMappingGetDataClie")    
})
@SqlResultSetMapping(name = "miMappingGetDataClie", entities = {
	   @EntityResult(entityClass = me_TableBeanBinding_DataClie.class, fields = {
                @FieldResult(name = "numInscripcion", column = "v_num_inscripcion"),
                @FieldResult(name = "idProvincia", column = "v_id_provincia"),
                @FieldResult(name = "idDistrito", column = "v_id_distrito"),
                @FieldResult(name = "idCiclo", column = "v_id_ciclo"),
                @FieldResult(name = "idSector", column = "v_id_sector"),
                @FieldResult(name = "idManzana", column = "v_id_manzana"),
                @FieldResult(name = "lote", column = "v_lote"),
                @FieldResult(name = "subLote", column = "v_sublote"),
                @FieldResult(name = "nombreTitularSuministro", column = "v_nombre_titular_suministro"),
                @FieldResult(name = "idCliente", column = "v_id_cliente"),
                @FieldResult(name = "numZona", column = "v_num_zona"),
                @FieldResult(name = "nombreZona", column = "v_nombre_zona"),
                @FieldResult(name = "numVia", column = "v_num_via"),
                @FieldResult(name = "nombreVia", column = "v_nombre_via"),
                @FieldResult(name = "direccionPredioConjunta", column = "v_direccion_predio_conjunta"),
                @FieldResult(name = "idEstadoPredio", column = "v_id_estado_predio"),
                @FieldResult(name = "idTipoServicio", column = "v_id_tipo_servicio_t"),
                @FieldResult(name = "numContrato", column = "v_num_contrato"),
                @FieldResult(name = "idRutaLectura", column = "v_id_ruta_lectura"),
                @FieldResult(name = "numSecuenciaLectura", column = "v_num_secuencia_lectura"),
                @FieldResult(name = "numRutaReparto", column = "v_num_ruta_reparto"),
                @FieldResult(name = "numSecuenciaReparto", column = "v_num_secuencia_reparto"),
                @FieldResult(name = "volFact", column = "v_vol_fact"),
                @FieldResult(name = "volMedido", column = "v_medido"),
                @FieldResult(name = "volPromedio", column = "v_promedio"),
                @FieldResult(name = "volAsignado", column = "v_asignado"),
                @FieldResult(name = "volGradualidad", column = "v_gradualidad"),
                @FieldResult(name = "idAmbitoTarifario", column = "v_id_ambito_tarifario"),
                @FieldResult(name = "codCategoria", column = "v_cod_categoria"),
                @FieldResult(name = "descCategoria", column = "v_desc_categoria"),
                @FieldResult(name = "idSituacionConagua", column = "v_id_situacion_conagua"),
                @FieldResult(name = "idSituacionCodesa", column = "v_id_situacion_codesa"),
                @FieldResult(name = "fechaConagua", column = "v_fecha_conagua"),
                @FieldResult(name = "fechaCodesa", column = "v_fecha_codesa"),
                @FieldResult(name = "idMedidor", column = "v_id_medidor"),
                @FieldResult(name = "fechaInstalacionMed", column = "v_fecha_instalacion_med"),
                @FieldResult(name = "factMes", column = "v_fact_mes"),
                @FieldResult(name = "fechaPrimerFacturacion", column = "v_fecha_primer_facturacion"),
                @FieldResult(name = "fechaUltFacturacion", column = "v_fecha_ult_facturacion"),
                @FieldResult(name = "saldoCtaCte", column = "v_saldo_cta_cte"),
                @FieldResult(name = "totalDeudaRecFact", column = "v_total_deuda_rec_fact"),
                @FieldResult(name = "pagado", column = "v_pagado"),
                @FieldResult(name = "recibosPendientes", column = "v_rec_pend"),
                @FieldResult(name = "numConvenio", column = "v_num_convenio"),
                @FieldResult(name = "fechaConvenio", column = "v_fecha_convenio"),
                @FieldResult(name = "totalNumCuotas", column = "v_total_num_cuotas"),
                @FieldResult(name = "numCuotasFacturadas", column = "v_num_cuotas_facturadas"),
                @FieldResult(name = "importeCuotasFacturadas", column = "v_importe_cuotas_facturadas"),
                @FieldResult(name = "numCuotasPendientes", column = "v_num_cuotas_pendientes"),
                @FieldResult(name = "importeCuotasPendientes", column = "v_importe_cuotas_pendientes"),
                @FieldResult(name = "direCliente", column = "v_dire_cliente"),
                @FieldResult(name = "reclamo", column = "v_reclamo"),
                @FieldResult(name = "idDiametroConagua", column = "v_id_diametro_conagua"),
                @FieldResult(name = "descDiametroConagua", column = "v_desc_diametro_conagua"),
                @FieldResult(name = "idDiametroCodesa", column = "v_id_diametro_codesa"),
                @FieldResult(name = "desDiametroCodesa", column = "v_des_diametro_codesa"),
                @FieldResult(name = "codUltLectura", column = "v_cod_ult_lectura"),
                @FieldResult(name = "descCodUltLectura", column = "v_desc_cod_ult_lectura"),
                @FieldResult(name = "ultFechaCorte", column = "v_ult_fecha_corte"),
                @FieldResult(name = "codUltCorte", column = "v_cod_ult_corte"),
                @FieldResult(name = "idSectorComercial", column = "v_id_sector_comercial"),
                @FieldResult(name = "descSectorComercial", column = "v_desc_sector_comercial"),
                @FieldResult(name = "numSectorOpAgua", column = "v_num_sector_op_agua"),
                @FieldResult(name = "descSectorOpAgua", column = "v_desc_sector_op_agua"),
                @FieldResult(name = "numSectorOpDesa", column = "v_num_sector_op_desa"),
                @FieldResult(name = "descSectorOpDesa", column = "v_desc_sector_op_desa"),
                @FieldResult(name = "fechaUltPago", column = "v_fecha_ult_pago"),
                @FieldResult(name = "ultTipoPago", column = "v_ult_tipo_pago"),
                @FieldResult(name = "consumoFacturable1", column = "v_consumo_facturable_1"),
                @FieldResult(name = "consumoFacturable2", column = "v_consumo_facturable_2"),
                @FieldResult(name = "consumoFacturable3", column = "v_consumo_facturable_3"),
                @FieldResult(name = "consumoFacturable4", column = "v_consumo_facturable_4"),
                @FieldResult(name = "consumoLeido1", column = "v_consumo_leido_1"),
                @FieldResult(name = "consumoLeido2", column = "v_consumo_leido_2"),
                @FieldResult(name = "consumoLeido3", column = "v_consumo_leido_3"),
                @FieldResult(name = "consumoLeido4", column = "v_consumo_leido_4"),
                @FieldResult(name = "consumoLeido5", column = "v_consumo_leido_5"),
                @FieldResult(name = "consumoLeido6", column = "v_consumo_leido_6"),
                @FieldResult(name = "facturacionMes1", column = "v_facturacion_mes_1"),
                @FieldResult(name = "facturacionMes2", column = "v_facturacion_mes_2"),
                @FieldResult(name = "facturacionMes3", column = "v_facturacion_mes_3"),
                @FieldResult(name = "facturacionMes4", column = "v_facturacion_mes_4"),
                @FieldResult(name = "cobranzaMes1", column = "v_cobranza_mes_1"),
                @FieldResult(name = "cobranzaMes2", column = "v_cobranza_mes_2"),
                @FieldResult(name = "cobranzaMes3", column = "v_cobranza_mes_3"),
                @FieldResult(name = "cobranzaMes4", column = "v_cobranza_mes_4"),
                @FieldResult(name = "lecturaMedidorMes1", column = "v_lectura_medidor_mes_1"),
                @FieldResult(name = "lecturaMedidorMes2", column = "v_lectura_medidor_mes_2"),
                @FieldResult(name = "lecturaMedidorMes3", column = "v_lectura_medidor_mes_3"),
                @FieldResult(name = "fechaUltLectura", column = "v_ult_fecha_lectura")
            }) })
public class me_TableBeanBinding_DataClie implements Serializable{
    public me_TableBeanBinding_DataClie() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public Integer getIdSector() {
        return idSector;
    }

    public void setIdSector(Integer idSector) {
        this.idSector = idSector;
    }

    public Integer getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(Integer idManzana) {
        this.idManzana = idManzana;
    }

    public Integer getLote() {
        return lote;
    }

    public void setLote(Integer lote) {
        this.lote = lote;
    }

    public Integer getSubLote() {
        return subLote;
    }

    public void setSubLote(Integer subLote) {
        this.subLote = subLote;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public String getDireccionPredioConjunta() {
        return direccionPredioConjunta;
    }

    public void setDireccionPredioConjunta(String direccionPredioConjunta) {
        this.direccionPredioConjunta = direccionPredioConjunta;
    }

    public String getIdEstadoPredio() {
        return idEstadoPredio;
    }

    public void setIdEstadoPredio(String idEstadoPredio) {
        this.idEstadoPredio = idEstadoPredio;
    }

    public String getIdTipoServicio() {
        return idTipoServicio;
    }

    public void setIdTipoServicio(String idTipoServicio) {
        this.idTipoServicio = idTipoServicio;
    }

    public Integer getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(Integer numContrato) {
        this.numContrato = numContrato;
    }

    public Integer getIdRutaLectura() {
        return idRutaLectura;
    }

    public void setIdRutaLectura(Integer idRutaLectura) {
        this.idRutaLectura = idRutaLectura;
    }

    public Integer getNumSecuenciaLectura() {
        return numSecuenciaLectura;
    }

    public void setNumSecuenciaLectura(Integer numSecuenciaLectura) {
        this.numSecuenciaLectura = numSecuenciaLectura;
    }

    public Integer getNumRutaReparto() {
        return numRutaReparto;
    }

    public void setNumRutaReparto(Integer numRutaReparto) {
        this.numRutaReparto = numRutaReparto;
    }

    public Integer getNumSecuenciaReparto() {
        return numSecuenciaReparto;
    }

    public void setNumSecuenciaReparto(Integer numSecuenciaReparto) {
        this.numSecuenciaReparto = numSecuenciaReparto;
    }

    public Long getVolFact() {
        return volFact;
    }

    public void setVolFact(Long volFact) {
        this.volFact = volFact;
    }

    public Long getVolMedido() {
        return volMedido;
    }

    public void setVolMedido(Long volMedido) {
        this.volMedido = volMedido;
    }

    public Long getVolPromedio() {
        return volPromedio;
    }

    public void setVolPromedio(Long volPromedio) {
        this.volPromedio = volPromedio;
    }

    public Long getVolAsignado() {
        return volAsignado;
    }

    public void setVolAsignado(Long volAsignado) {
        this.volAsignado = volAsignado;
    }

    public Long getVolGradualidad() {
        return volGradualidad;
    }

    public void setVolGradualidad(Long volGradualidad) {
        this.volGradualidad = volGradualidad;
    }

    public Long getIdAmbitoTarifario() {
        return idAmbitoTarifario;
    }

    public void setIdAmbitoTarifario(Long idAmbitoTarifario) {
        this.idAmbitoTarifario = idAmbitoTarifario;
    }

    public String getCodCategoria() {
        return codCategoria;
    }

    public void setCodCategoria(String codCategoria) {
        this.codCategoria = codCategoria;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public String getIdSituacionConagua() {
        return idSituacionConagua;
    }

    public void setIdSituacionConagua(String idSituacionConagua) {
        this.idSituacionConagua = idSituacionConagua;
    }

    public String getIdSituacionCodesa() {
        return idSituacionCodesa;
    }

    public void setIdSituacionCodesa(String idSituacionCodesa) {
        this.idSituacionCodesa = idSituacionCodesa;
    }

    public String getFechaConagua() {
        return fechaConagua;
    }

    public void setFechaConagua(String fechaConagua) {
        this.fechaConagua = fechaConagua;
    }

    public String getFechaCodesa() {
        return fechaCodesa;
    }

    public void setFechaCodesa(String fechaCodesa) {
        this.fechaCodesa = fechaCodesa;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getFechaInstalacionMed() {
        return fechaInstalacionMed;
    }

    public void setFechaInstalacionMed(String fechaInstalacionMed) {
        this.fechaInstalacionMed = fechaInstalacionMed;
    }

    public BigDecimal getFactMes() {
        return factMes;
    }

    public void setFactMes(BigDecimal factMes) {
        this.factMes = factMes;
    }

    public String getFechaPrimerFacturacion() {
        return fechaPrimerFacturacion;
    }

    public void setFechaPrimerFacturacion(String fechaPrimerFacturacion) {
        this.fechaPrimerFacturacion = fechaPrimerFacturacion;
    }

    public String getFechaUltFacturacion() {
        return fechaUltFacturacion;
    }

    public void setFechaUltFacturacion(String fechaUltFacturacion) {
        this.fechaUltFacturacion = fechaUltFacturacion;
    }

    public BigDecimal getSaldoCtaCte() {
        return saldoCtaCte;
    }

    public void setSaldoCtaCte(BigDecimal saldoCtaCte) {
        this.saldoCtaCte = saldoCtaCte;
    }

    public BigDecimal getTotalDeudaRecFact() {
        return totalDeudaRecFact;
    }

    public void setTotalDeudaRecFact(BigDecimal totalDeudaRecFact) {
        this.totalDeudaRecFact = totalDeudaRecFact;
    }

    public String getPagado() {
        return pagado;
    }

    public void setPagado(String pagado) {
        this.pagado = pagado;
    }

    public Long getRecibosPendientes() {
        return recibosPendientes;
    }

    public void setRecibosPendientes(Long recibosPendientes) {
        this.recibosPendientes = recibosPendientes;
    }

    public Long getNumConvenio() {
        return numConvenio;
    }

    public void setNumConvenio(Long numConvenio) {
        this.numConvenio = numConvenio;
    }

    public String getFechaConvenio() {
        return fechaConvenio;
    }

    public void setFechaConvenio(String fechaConvenio) {
        this.fechaConvenio = fechaConvenio;
    }

    public Long getTotalNumCuotas() {
        return totalNumCuotas;
    }

    public void setTotalNumCuotas(Long totalNumCuotas) {
        this.totalNumCuotas = totalNumCuotas;
    }

    public Long getNumCuotasFacturadas() {
        return numCuotasFacturadas;
    }

    public void setNumCuotasFacturadas(Long numCuotasFacturadas) {
        this.numCuotasFacturadas = numCuotasFacturadas;
    }

    public BigDecimal getImporteCuotasFacturadas() {
        return importeCuotasFacturadas;
    }

    public void setImporteCuotasFacturadas(BigDecimal importeCuotasFacturadas) {
        this.importeCuotasFacturadas = importeCuotasFacturadas;
    }

    public Long getNumCuotasPendientes() {
        return numCuotasPendientes;
    }

    public void setNumCuotasPendientes(Long numCuotasPendientes) {
        this.numCuotasPendientes = numCuotasPendientes;
    }

    public BigDecimal getImporteCuotasPendientes() {
        return importeCuotasPendientes;
    }

    public void setImporteCuotasPendientes(BigDecimal importeCuotasPendientes) {
        this.importeCuotasPendientes = importeCuotasPendientes;
    }

    public String getDireCliente() {
        return direCliente;
    }

    public void setDireCliente(String direCliente) {
        this.direCliente = direCliente;
    }

    public String getReclamo() {
        return reclamo;
    }

    public void setReclamo(String reclamo) {
        this.reclamo = reclamo;
    }

    public String getIdDiametroConagua() {
        return idDiametroConagua;
    }

    public void setIdDiametroConagua(String idDiametroConagua) {
        this.idDiametroConagua = idDiametroConagua;
    }

    public String getDescDiametroConagua() {
        return descDiametroConagua;
    }

    public void setDescDiametroConagua(String descDiametroConagua) {
        this.descDiametroConagua = descDiametroConagua;
    }

    public String getIdDiametroCodesa() {
        return idDiametroCodesa;
    }

    public void setIdDiametroCodesa(String idDiametroCodesa) {
        this.idDiametroCodesa = idDiametroCodesa;
    }

    public String getDesDiametroCodesa() {
        return desDiametroCodesa;
    }

    public void setDesDiametroCodesa(String desDiametroCodesa) {
        this.desDiametroCodesa = desDiametroCodesa;
    }

    public Integer getCodUltLectura() {
        return codUltLectura;
    }

    public void setCodUltLectura(Integer codUltLectura) {
        this.codUltLectura = codUltLectura;
    }

    public String getDescCodUltLectura() {
        return descCodUltLectura;
    }

    public void setDescCodUltLectura(String descCodUltLectura) {
        this.descCodUltLectura = descCodUltLectura;
    }

    public String getUltFechaCorte() {
        return ultFechaCorte;
    }

    public void setUltFechaCorte(String ultFechaCorte) {
        this.ultFechaCorte = ultFechaCorte;
    }

    public String getCodUltCorte() {
        return codUltCorte;
    }

    public void setCodUltCorte(String codUltCorte) {
        this.codUltCorte = codUltCorte;
    }

    public Integer getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(Integer idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
    }

    public String getDescSectorComercial() {
        return descSectorComercial;
    }

    public void setDescSectorComercial(String descSectorComercial) {
        this.descSectorComercial = descSectorComercial;
    }

    public Integer getNumSectorOpAgua() {
        return numSectorOpAgua;
    }

    public void setNumSectorOpAgua(Integer numSectorOpAgua) {
        this.numSectorOpAgua = numSectorOpAgua;
    }

    public String getDescSectorOpAgua() {
        return descSectorOpAgua;
    }

    public void setDescSectorOpAgua(String descSectorOpAgua) {
        this.descSectorOpAgua = descSectorOpAgua;
    }

    public Integer getNumSectorOpDesa() {
        return numSectorOpDesa;
    }

    public void setNumSectorOpDesa(Integer numSectorOpDesa) {
        this.numSectorOpDesa = numSectorOpDesa;
    }

    public String getDescSectorOpDesa() {
        return descSectorOpDesa;
    }

    public void setDescSectorOpDesa(String descSectorOpDesa) {
        this.descSectorOpDesa = descSectorOpDesa;
    }

    public String getFechaUltPago() {
        return fechaUltPago;
    }

    public void setFechaUltPago(String fechaUltPago) {
        this.fechaUltPago = fechaUltPago;
    }

    public String getUltTipoPago() {
        return ultTipoPago;
    }

    public void setUltTipoPago(String ultTipoPago) {
        this.ultTipoPago = ultTipoPago;
    }

    public Long getConsumoFacturable1() {
        return consumoFacturable1;
    }

    public void setConsumoFacturable1(Long consumoFacturable1) {
        this.consumoFacturable1 = consumoFacturable1;
    }

    public Long getConsumoFacturable2() {
        return consumoFacturable2;
    }

    public void setConsumoFacturable2(Long consumoFacturable2) {
        this.consumoFacturable2 = consumoFacturable2;
    }

    public Long getConsumoFacturable3() {
        return consumoFacturable3;
    }

    public void setConsumoFacturable3(Long consumoFacturable3) {
        this.consumoFacturable3 = consumoFacturable3;
    }

    public Long getConsumoFacturable4() {
        return consumoFacturable4;
    }

    public void setConsumoFacturable4(Long consumoFacturable4) {
        this.consumoFacturable4 = consumoFacturable4;
    }

    public Long getConsumoLeido1() {
        return consumoLeido1;
    }

    public void setConsumoLeido1(Long consumoLeido1) {
        this.consumoLeido1 = consumoLeido1;
    }

    public Long getConsumoLeido2() {
        return consumoLeido2;
    }

    public void setConsumoLeido2(Long consumoLeido2) {
        this.consumoLeido2 = consumoLeido2;
    }

    public Long getConsumoLeido3() {
        return consumoLeido3;
    }

    public void setConsumoLeido3(Long consumoLeido3) {
        this.consumoLeido3 = consumoLeido3;
    }

    public Long getConsumoLeido4() {
        return consumoLeido4;
    }

    public void setConsumoLeido4(Long consumoLeido4) {
        this.consumoLeido4 = consumoLeido4;
    }

    public Long getConsumoLeido5() {
        return consumoLeido5;
    }

    public void setConsumoLeido5(Long consumoLeido5) {
        this.consumoLeido5 = consumoLeido5;
    }

    public Long getConsumoLeido6() {
        return consumoLeido6;
    }

    public void setConsumoLeido6(Long consumoLeido6) {
        this.consumoLeido6 = consumoLeido6;
    }

    public BigDecimal getFacturacionMes1() {
        return facturacionMes1;
    }

    public void setFacturacionMes1(BigDecimal facturacionMes1) {
        this.facturacionMes1 = facturacionMes1;
    }

    public BigDecimal getFacturacionMes2() {
        return facturacionMes2;
    }

    public void setFacturacionMes2(BigDecimal facturacionMes2) {
        this.facturacionMes2 = facturacionMes2;
    }

    public BigDecimal getFacturacionMes3() {
        return facturacionMes3;
    }

    public void setFacturacionMes3(BigDecimal facturacionMes3) {
        this.facturacionMes3 = facturacionMes3;
    }

    public BigDecimal getFacturacionMes4() {
        return facturacionMes4;
    }

    public void setFacturacionMes4(BigDecimal facturacionMes4) {
        this.facturacionMes4 = facturacionMes4;
    }

    public BigDecimal getCobranzaMes1() {
        return cobranzaMes1;
    }

    public void setCobranzaMes1(BigDecimal cobranzaMes1) {
        this.cobranzaMes1 = cobranzaMes1;
    }

    public BigDecimal getCobranzaMes2() {
        return cobranzaMes2;
    }

    public void setCobranzaMes2(BigDecimal cobranzaMes2) {
        this.cobranzaMes2 = cobranzaMes2;
    }

    public BigDecimal getCobranzaMes3() {
        return cobranzaMes3;
    }

    public void setCobranzaMes3(BigDecimal cobranzaMes3) {
        this.cobranzaMes3 = cobranzaMes3;
    }

    public BigDecimal getCobranzaMes4() {
        return cobranzaMes4;
    }

    public void setCobranzaMes4(BigDecimal cobranzaMes4) {
        this.cobranzaMes4 = cobranzaMes4;
    }

    public Integer getLecturaMedidorMes1() {
        return lecturaMedidorMes1;
    }

    public void setLecturaMedidorMes1(Integer lecturaMedidorMes1) {
        this.lecturaMedidorMes1 = lecturaMedidorMes1;
    }

    public Integer getLecturaMedidorMes2() {
        return lecturaMedidorMes2;
    }

    public void setLecturaMedidorMes2(Integer lecturaMedidorMes2) {
        this.lecturaMedidorMes2 = lecturaMedidorMes2;
    }

    public Integer getLecturaMedidorMes3() {
        return lecturaMedidorMes3;
    }

    public void setLecturaMedidorMes3(Integer lecturaMedidorMes3) {
        this.lecturaMedidorMes3 = lecturaMedidorMes3;
    }

    public String getFechaUltLectura() {
        return fechaUltLectura;
    }

    public void setFechaUltLectura(String fechaUltLectura) {
        this.fechaUltLectura = fechaUltLectura;
    }

    public String getNombreZona() {
        return nombreZona;
    }

    public void setNombreZona(String nombreZona) {
        this.nombreZona = nombreZona;
    }

    public String getNombreVia() {
        return nombreVia;
    }

    public void setNombreVia(String nombreVia) {
        this.nombreVia = nombreVia;
    }
    
    @Id
    private Long numInscripcion;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer idCiclo;
    private Integer idSector;
    private Integer idManzana;
    private Integer lote;
    private Integer subLote;
    private String nombreTitularSuministro;
    private String idCliente;
    private Integer numZona;
    private String nombreZona;
    private Integer numVia;
    private String nombreVia;
    private String direccionPredioConjunta;
    private String idEstadoPredio;
    private String idTipoServicio;
    private Integer numContrato;
    private Integer idRutaLectura;
    private Integer numSecuenciaLectura;
    private Integer numRutaReparto;
    private Integer numSecuenciaReparto;
    private Long volFact;
    private Long volMedido;
    private Long volPromedio;
    private Long volAsignado;
    private Long volGradualidad;
    private Long idAmbitoTarifario;
    private String codCategoria;
    private String descCategoria;
    private String idSituacionConagua;
    private String idSituacionCodesa;
    private String fechaConagua;
    private String fechaCodesa;
    private String idMedidor;
    private String fechaInstalacionMed;
    private BigDecimal factMes;
    private String fechaPrimerFacturacion;
    private String fechaUltFacturacion;
    private BigDecimal saldoCtaCte;
    private BigDecimal totalDeudaRecFact;
    private String pagado;
    private Long recibosPendientes;
    private Long numConvenio;
    private String fechaConvenio;
    private Long totalNumCuotas;
    private Long numCuotasFacturadas;
    private BigDecimal importeCuotasFacturadas;
    private Long numCuotasPendientes;
    private BigDecimal importeCuotasPendientes;
    private String direCliente;
    private String reclamo;
    private String idDiametroConagua;
    private String descDiametroConagua;
    private String idDiametroCodesa;
    private String desDiametroCodesa;
    private Integer codUltLectura;
    private String descCodUltLectura;
    private String ultFechaCorte;
    private String codUltCorte;
    private Integer idSectorComercial;
    private String descSectorComercial;
    private Integer numSectorOpAgua;
    private String descSectorOpAgua;
    private Integer numSectorOpDesa;
    private String descSectorOpDesa;
    private String fechaUltPago;
    private String ultTipoPago;
    private Long consumoFacturable1;
    private Long consumoFacturable2;
    private Long consumoFacturable3;
    private Long consumoFacturable4;
    private Long consumoLeido1;
    private Long consumoLeido2;
    private Long consumoLeido3;
    private Long consumoLeido4;
    private Long consumoLeido5;
    private Long consumoLeido6;
    private BigDecimal facturacionMes1;
    private BigDecimal facturacionMes2;
    private BigDecimal facturacionMes3;
    private BigDecimal facturacionMes4;
    private BigDecimal cobranzaMes1;
    private BigDecimal cobranzaMes2;
    private BigDecimal cobranzaMes3;
    private BigDecimal cobranzaMes4;
    private Integer lecturaMedidorMes1;
    private Integer lecturaMedidorMes2;
    private Integer lecturaMedidorMes3;
    private String fechaUltLectura;
}
