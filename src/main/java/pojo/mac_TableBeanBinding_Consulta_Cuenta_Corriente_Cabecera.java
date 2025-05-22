/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;

@Entity
@NamedNativeQuery(name = "mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera.getCabezaCuentaCorriente",
query = "select * from sp_mac_consulta_cuenta_corriente_cabecera(?)",
resultSetMapping = "mappingConsultaCuentaCorrCabeza")
@SqlResultSetMapping(name = "mappingConsultaCuentaCorrCabeza", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera.class, fields = {
        @FieldResult(name = "num_inscrip", column = "num_inscrip"),
        @FieldResult(name = "cod_catastral", column = "cod_catastral"),
        @FieldResult(name = "contrato", column = "contrato"),
        @FieldResult(name = "tipo_servicio", column = "tipo_servicio"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "direccion", column = "direccion"),      
        @FieldResult(name = "tipo_documento", column = "tipo_documento"),
        @FieldResult(name = "nro_cliente", column = "nro_cliente"),
        @FieldResult(name = "id_servicio_activo", column = "id_servicio_activo"),
        @FieldResult(name = "saldoFavor", column = "saldo_anterior"),
        @FieldResult(name = "volumenPromedio", column = "volumen_prom_ult"),
        @FieldResult(name = "habilitado", column = "habilitado"),
        @FieldResult(name = "situacionConeAgua", column = "v_situ_cone_agua"),
        @FieldResult(name = "situacionConeDesague", column = "v_situ_cone_desa"),
        @FieldResult(name = "estadoFacturacion", column = "v_estado_facturacion"),
        @FieldResult(name = "estadoTomaLectura", column = "v_estado_toma_lectura"),
        @FieldResult(name = "tipo_suministro", column = "v_tipo_suministro"),
        @FieldResult(name = "estadoPredio", column = "v_estado_predio"),
        @FieldResult(name = "id_tipo_documento", column = "id_tipo_documento"),
        @FieldResult(name = "num_medidor", column = "num_medidor"),
        @FieldResult(name = "categorias", column = "categorias"),
        @FieldResult(name = "ciclo", column = "v_ciclo"),
        @FieldResult(name = "idEstadoPredioT", column = "id_estado_predio_t"),
        @FieldResult(name = "idSituacionConeAguaT", column = "id_situacion_conagua_t"),
        @FieldResult(name = "idSituacionConeDesagueT", column = "id_situacion_codesa_t"),
        @FieldResult(name = "fechaConexionAgua", column = "fecha_conexion_agua"),
        @FieldResult(name = "fechaConexionDesague", column = "fecha_conexion_desague"),
        @FieldResult(name = "numInscripcionPadre", column = "num_inscrip_padre"),
        @FieldResult(name = "establecimientoSuministro", column = "establecimiento_suministro"),
        @FieldResult(name = "grupoSuministro", column = "descripcion_grupo_suministro"),
        @FieldResult(name = "mesesDeudaSuministro", column = "v_meses_deuda"),
        @FieldResult(name = "tipoEstratoSocioEconomico", column = "v_tipo_estrato_socio_economico"),
        @FieldResult(name = "idCorrCategoria", column = "id_corr_categoria"),
        @FieldResult(name = "descCategoria", column = "desc_categoria"),
        @FieldResult(name = "enConsumoAtribuible", column = "v_en_consumo_atribuible"),
        @FieldResult(name = "suministroSubsidiado", column = "v_subsidiado"),
        @FieldResult(name = "fechaVigenciaSubsidio", column = "v_fecha_vigencia_subsidio"),
        @FieldResult(name = "numFactibilidad", column = "v_numero_factibilidad"),
        @FieldResult(name = "predioHabitado", column = "v_predio_habitado"),
        @FieldResult(name = "enProyectoOtass", column = "v_en_proyecto_otass"),
        @FieldResult(name = "esInstitucionEducativa", column = "v_es_institucion_educativa"),
        @FieldResult(name = "facturacionVMA", column = "v_facturacion_vma")
    })})
public class mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera implements Serializable {

    @Id
    private Long num_inscrip;
    private String cod_catastral;
    private Integer contrato;
    private String tipo_servicio;
    private String nombre;
    private String direccion;
    private String tipo_documento;
    private String nro_cliente;
    private String id_servicio_activo;
    private String habilitado;
    private Double saldoFavor;
    private Double volumenPromedio;
    private String situacionConeAgua;
    private String situacionConeDesague;
    private String estadoFacturacion;
    private String tipo_suministro;
    private String estadoPredio;
    private String id_tipo_documento;
    private String num_medidor;
    private String categorias;
    private String estadoTomaLectura;
    private String ciclo;
    private String idEstadoPredioT;
    private String idSituacionConeAguaT;
    private String idSituacionConeDesagueT;
    //@Temporal(TemporalType.TIMESTAMP)
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date fechaConexionAgua;
    //@Temporal(TemporalType.TIMESTAMP)
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date fechaConexionDesague;
    private Long numInscripcionPadre;
    private String establecimientoSuministro;
    private String grupoSuministro;
    private Integer mesesDeudaSuministro;
    private String tipoEstratoSocioEconomico;
    private Integer idCorrCategoria;
    private String descCategoria;
    private String enConsumoAtribuible;
    private String suministroSubsidiado;
    private String fechaVigenciaSubsidio;
    private String numFactibilidad;
    private String predioHabitado;
    private String enProyectoOtass;
    private String esInstitucionEducativa;
    private String facturacionVMA;
    
    public mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera(Long num_inscrip, String cod_catastral, Integer contrato, String tipo_servicio, String nombre, String direccion, String tipo_documento, String nro_cliente, String id_servicio_activo, String habilitado, Double saldoFavor, Double volumenPromedio) {
        this.num_inscrip = num_inscrip;
        this.cod_catastral = cod_catastral;
        this.contrato = contrato;
        this.tipo_servicio = tipo_servicio;
        this.nombre = nombre;
        this.direccion = direccion;
        this.tipo_documento = tipo_documento;
        this.nro_cliente = nro_cliente;
        this.id_servicio_activo = id_servicio_activo;
        this.habilitado = habilitado;
        this.saldoFavor = saldoFavor;
        this.volumenPromedio = volumenPromedio;
    }

    public Double getSaldoFavor() {
        return saldoFavor;
    }

    public void setSaldoFavor(Double saldoFavor) {
        this.saldoFavor = saldoFavor;
    }

    public Double getVolumenPromedio() {
        return volumenPromedio;
    }

    public void setVolumenPromedio(Double volumenPromedio) {
        this.volumenPromedio = volumenPromedio;
    }

    public mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera() {
    }

    public String getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(String habilitado) {
        this.habilitado = habilitado;
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public Integer getContrato() {
        return contrato;
    }

    public void setContrato(Integer contrato) {
        this.contrato = contrato;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getId_servicio_activo() {
        return id_servicio_activo;
    }

    public void setId_servicio_activo(String id_servicio_activo) {
        this.id_servicio_activo = id_servicio_activo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNro_cliente() {
        return nro_cliente;
    }

    public void setNro_cliente(String nro_cliente) {
        this.nro_cliente = nro_cliente;
    }

    public Long getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(Long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public String getTipo_documento() {
        return tipo_documento;
    }

    public void setTipo_documento(String tipo_documento) {
        this.tipo_documento = tipo_documento;
    }

    public String getTipo_servicio() {
        return tipo_servicio;
    }

    public void setTipo_servicio(String tipo_servicio) {
        this.tipo_servicio = tipo_servicio;
    }

    public String getSituacionConeAgua() {
        return situacionConeAgua;
    }

    public void setSituacionConeAgua(String situacionConeAgua) {
        this.situacionConeAgua = situacionConeAgua;
    }

    public String getSituacionConeDesague() {
        return situacionConeDesague;
    }

    public void setSituacionConeDesague(String situacionConeDesague) {
        this.situacionConeDesague = situacionConeDesague;
    }

    public String getEstadoFacturacion() {
        return estadoFacturacion;
    }

    public void setEstadoFacturacion(String estadoFacturacion) {
        this.estadoFacturacion = estadoFacturacion;
    }

    public String getTipo_suministro() {
        return tipo_suministro;
    }

    public void setTipo_suministro(String tipo_suministro) {
        this.tipo_suministro = tipo_suministro;
    }

    public String getEstadoPredio() {
        return estadoPredio;
    }

    public void setEstadoPredio(String estadoPredio) {
        this.estadoPredio = estadoPredio;
    }

    public String getId_tipo_documento() {
        return id_tipo_documento;
    }

    public void setId_tipo_documento(String id_tipo_documento) {
        this.id_tipo_documento = id_tipo_documento;
    }   

    public String getNum_medidor() {
        return num_medidor;
    }

    public void setNum_medidor(String num_medidor) {
        this.num_medidor = num_medidor;
    }

    public String getCategorias() {
        return categorias;
    }

    public void setCategorias(String categorias) {
        this.categorias = categorias;
    }

    public String getEstadoTomaLectura() {
        return estadoTomaLectura;
    }

    public void setEstadoTomaLectura(String estadoTomaLectura) {
        this.estadoTomaLectura = estadoTomaLectura;
    }

    public String getCiclo() {
        return ciclo;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    public String getIdEstadoPredioT() {
        return idEstadoPredioT;
    }

    public void setIdEstadoPredioT(String idEstadoPredioT) {
        this.idEstadoPredioT = idEstadoPredioT;
    }

    public String getIdSituacionConeAguaT() {
        return idSituacionConeAguaT;
    }

    public void setIdSituacionConeAguaT(String idSituacionConeAguaT) {
        this.idSituacionConeAguaT = idSituacionConeAguaT;
    }

    public String getIdSituacionConeDesagueT() {
        return idSituacionConeDesagueT;
    }

    public void setIdSituacionConeDesagueT(String idSituacionConeDesagueT) {
        this.idSituacionConeDesagueT = idSituacionConeDesagueT;
    }

    public Date getFechaConexionAgua() {
        return fechaConexionAgua;
    }

    public void setFechaConexionAgua(Date fechaConexionAgua) {
        this.fechaConexionAgua = fechaConexionAgua;
    }

    public Date getFechaConexionDesague() {
        return fechaConexionDesague;
    }

    public void setFechaConexionDesague(Date fechaConexionDesague) {
        this.fechaConexionDesague = fechaConexionDesague;
    }

    public Long getNumInscripcionPadre() {
        return numInscripcionPadre;
    }

    public void setNumInscripcionPadre(Long numInscripcionPadre) {
        this.numInscripcionPadre = numInscripcionPadre;
    }

    public String getEstablecimientoSuministro() {
        return establecimientoSuministro;
    }

    public void setEstablecimientoSuministro(String establecimientoSuministro) {
        this.establecimientoSuministro = establecimientoSuministro;
    }

    public String getGrupoSuministro() {
        return grupoSuministro;
    }

    public void setGrupoSuministro(String grupoSuministro) {
        this.grupoSuministro = grupoSuministro;
    }

    public Integer getMesesDeudaSuministro() {
        return mesesDeudaSuministro;
    }

    public void setMesesDeudaSuministro(Integer mesesDeudaSuministro) {
        this.mesesDeudaSuministro = mesesDeudaSuministro;
    }

    public String getTipoEstratoSocioEconomico() {
        return tipoEstratoSocioEconomico;
    }

    public void setTipoEstratoSocioEconomico(String tipoEstratoSocioEconomico) {
        this.tipoEstratoSocioEconomico = tipoEstratoSocioEconomico;
    }

    public Integer getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(Integer idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public String getEnConsumoAtribuible() {
        return enConsumoAtribuible;
    }

    public void setEnConsumoAtribuible(String enConsumoAtribuible) {
        this.enConsumoAtribuible = enConsumoAtribuible;
    }

    public String getSuministroSubsidiado() {
        return suministroSubsidiado;
    }

    public void setSuministroSubsidiado(String suministroSubsidiado) {
        this.suministroSubsidiado = suministroSubsidiado;
    }

    public String getFechaVigenciaSubsidio() {
        return fechaVigenciaSubsidio;
    }

    public void setFechaVigenciaSubsidio(String fechaVigenciaSubsidio) {
        this.fechaVigenciaSubsidio = fechaVigenciaSubsidio;
    }

    public String getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(String numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public String getPredioHabitado() {
        return predioHabitado;
    }

    public void setPredioHabitado(String predioHabitado) {
        this.predioHabitado = predioHabitado;
    }

    public String getEnProyectoOtass() {
        return enProyectoOtass;
    }

    public void setEnProyectoOtass(String enProyectoOtass) {
        this.enProyectoOtass = enProyectoOtass;
    }

    public String getEsInstitucionEducativa() {
        return esInstitucionEducativa;
    }

    public void setEsInstitucionEducativa(String esInstitucionEducativa) {
        this.esInstitucionEducativa = esInstitucionEducativa;
    }

    public String getFacturacionVMA() {
        return facturacionVMA;
    }

    public void setFacturacionVMA(String facturacionVMA) {
        this.facturacionVMA = facturacionVMA;
    }
    
}   
