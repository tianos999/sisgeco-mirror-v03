/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQuery(name = "Table_FichaCatastralSISGECO.getFichaCatastralSISGECO",
        query = "select * from sp_ofin_ws_ficha_catastral_sisgeco(?);",
        resultSetMapping = "mappingTable_FichaCatastralSISGECO")
@SqlResultSetMapping(name = "mappingTable_FichaCatastralSISGECO", entities = {
	    @EntityResult(entityClass = Table_FichaCatastralSISGECO.class, fields = {
                @FieldResult(name = "numSuministro", column = "v_num_inscripcion"),
                @FieldResult(name = "idProvincia", column = "v_id_provincia"),
                @FieldResult(name = "idDistrito", column = "v_id_distrito"),
                @FieldResult(name = "idSector", column = "v_id_sector"),
                @FieldResult(name = "idManzana", column = "v_id_manzana"),
                @FieldResult(name = "idLote", column = "v_lote"),
                @FieldResult(name = "idSublote", column = "v_sub_lote"),
                @FieldResult(name = "idCiclo", column = "v_id_ciclo"),
                @FieldResult(name = "direccion", column = "v_direccion"),
                @FieldResult(name = "numero", column = "v_numero"),
                @FieldResult(name = "manzanaLote", column = "v_manzana_lote"),
                @FieldResult(name = "urbanizacion", column = "v_urbanizacion"),
                @FieldResult(name = "nombreCliente", column = "v_nombre_cliente"),
                @FieldResult(name = "dni", column = "v_dni"),
                @FieldResult(name = "ruc", column = "v_ruc"),
                @FieldResult(name = "telefono", column = "v_telefono"),
                @FieldResult(name = "dirReparto", column = "v_dir_reparto"),
                @FieldResult(name = "estadoPredio", column = "v_estado_predio"),
                @FieldResult(name = "tipoServicio", column = "v_tipo_servicio"),
                @FieldResult(name = "numRutaReparto", column = "v_num_ruta_reparto"),
                @FieldResult(name = "numUnidades", column = "v_num_unidades"),
                @FieldResult(name = "fecConagua", column = "v_fec_conagua"),
                @FieldResult(name = "diametroConagua", column = "v_diametro_conagua"),
                @FieldResult(name = "sitConexion", column = "v_sit_conexion"),
                @FieldResult(name = "origenConexionAgua", column = "v_origen_conexion_agua"),
                @FieldResult(name = "entidadEjecutoraConagua", column = "v_entidad_ejecutora_conagua"),
                @FieldResult(name = "fecCodesa", column = "v_fec_codesa"),
                @FieldResult(name = "diametroCodesa", column = "v_diametro_codesa"),
                @FieldResult(name = "sitConexionDesague", column = "v_sit_conexion_desague"),
                @FieldResult(name = "numUnidad", column = "v_num_unidad"),
                @FieldResult(name = "ambito", column = "v_ambito"),
                @FieldResult(name = "categoria", column = "v_categoria"),
                @FieldResult(name = "tarifa", column = "v_tarifa"),
                @FieldResult(name = "responsable", column = "v_responsable"),
                @FieldResult(name = "numHabitantes", column = "v_num_habitantes"),
                @FieldResult(name = "tipoUnidad", column = "v_tipo_unidad"),
                @FieldResult(name = "tipoPropiedad", column = "v_tipo_propiedad"),
                @FieldResult(name = "tipoConstruccion", column = "v_tipo_construccion"),
                @FieldResult(name = "materialConstruccion", column = "v_material_construccion"),
                @FieldResult(name = "numPisos", column = "v_num_pisos"),
                @FieldResult(name = "tipoReservorio", column = "v_tipo_reservorio"),
                @FieldResult(name = "piscina", column = "v_piscina"),
                @FieldResult(name = "frentera", column = "v_frentera"),
                @FieldResult(name = "areaLote", column = "v_area_lote"),
                @FieldResult(name = "areaConstruida", column = "v_area_construida"),
                @FieldResult(name = "numContrato", column = "v_num_contrato"),
                @FieldResult(name = "tipoAbastecimiento", column = "v_tipo_abastecimiento"),
                @FieldResult(name = "sectorAgua", column = "v_sector_agua"),
                @FieldResult(name = "tipoColector", column = "v_tipo_colector"),
                @FieldResult(name = "sectorDesa", column = "v_sector_desa"),
                @FieldResult(name = "grupo", column = "v_grupo"),
                @FieldResult(name = "banco", column = "v_banco"),
                @FieldResult(name = "idCta", column = "v_id_cta"),
                @FieldResult(name = "idMedidor", column = "v_id_medidor"),
                @FieldResult(name = "capacidadMi", column = "v_capacidad_mi"),
                @FieldResult(name = "diametroMi", column = "v_diametro_mi"),
                @FieldResult(name = "fecInstalMi", column = "v_fec_instal_mi"),
                @FieldResult(name = "lecturaMi", column = "v_lectura_mi"),
                @FieldResult(name = "numRutaLectura", column = "v_num_ruta_lectura"),
                @FieldResult(name = "estConservMedidor", column = "v_est_conserv_medidor"),
                @FieldResult(name = "marcaMedidor", column = "v_marca_medidor"),
                @FieldResult(name = "diametroRedAgua", column = "v_diametro_red_agua"),
                @FieldResult(name = "idMedidorMr", column = "v_id_medidor_mr"),
                @FieldResult(name = "capacidadMr", column = "v_capacidad_mr"),
                @FieldResult(name = "fecRetiro", column = "v_fec_retiro"),
                @FieldResult(name = "lecturaMr", column = "v_lectura_mr"),
                @FieldResult(name = "matMarcoTapa", column = "v_mat_marco_tapa"),
                @FieldResult(name = "matCajaAgua", column = "v_mat_caja_agua"),
                @FieldResult(name = "ubicacionCajaAgua", column = "v_ubicacion_caja_agua"),
                @FieldResult(name = "materialDesague", column = "v_material_desague"),
                @FieldResult(name = "longitudCodesa", column = "v_longitud_codesa"),
                @FieldResult(name = "entidadEjecutoraCondesa", column = "v_entidad_ejecutora_condesa"),
                @FieldResult(name = "origenConexionFisicaCondesa", column = "v_origen_conexion_fisica_condesa"),
                @FieldResult(name = "ubiCajaDesa", column = "v_ubi_caja_desa"),
                @FieldResult(name = "matCajaDesa", column = "v_mat_caja_desa"),
                @FieldResult(name = "diametroRedDesa", column = "v_diametro_red_desa"),
                @FieldResult(name = "tipoDesecho", column = "v_tipo_desecho"),
                @FieldResult(name = "tipoDesague", column = "v_tipo_desague"),
                @FieldResult(name = "materialMarcoTapa", column = "v_material_marco_tapa"),
                @FieldResult(name = "estadoCajaDesa", column = "v_estado_caja_desa"),
                @FieldResult(name = "tipoCajaDesa", column = "v_tipo_caja_desa"),
                @FieldResult(name = "flagPoseeTrampaGrasa", column = "v_flag_posee_trampa_grasa"),
                @FieldResult(name = "tipoAbast", column = "v_tipo_abast"),
                @FieldResult(name = "rutaReparto", column = "v_ruta_reparto"),
                @FieldResult(name = "rutaLectura", column = "v_ruta_lectura"),
                @FieldResult(name = "numSecuenciaLectura", column = "v_num_secuencia_lectura"),
                @FieldResult(name = "numSecuenciaReparto", column = "v_num_secuencia_reparto")
            }) })
public class Table_FichaCatastralSISGECO implements Serializable{
    @Id
    private Long numSuministro;
    private int idProvincia;
    private int idDistrito;
    private int idSector;
    private int idManzana;
    private int idLote;
    private int idSublote;
    private int idCiclo;
    private String direccion;
    private String numero;
    private String manzanaLote;
    private String urbanizacion;
    private String nombreCliente;
    private String dni;
    private String ruc;
    private String telefono;
    private String dirReparto;
    private String estadoPredio;
    private String tipoServicio;
    private int numRutaReparto;
    private int numUnidades;
    private String fecConagua;
    private String diametroConagua;
    private String sitConexion;
    private String origenConexionAgua ;
    private String entidadEjecutoraConagua;
    private String fecCodesa;
    private String diametroCodesa ;
    private String sitConexionDesague;
    private int numUnidad;
    private String ambito;
    private String categoria;
    private String tarifa;
    private String responsable;
    private int numHabitantes;
    private String tipoUnidad;
    private String tipoPropiedad;
    private String tipoConstruccion;
    private String materialConstruccion;
    private int numPisos;
    private String tipoReservorio;
    private String piscina;
    private BigDecimal frentera;
    private BigDecimal areaLote;
    private BigDecimal areaConstruida;
    private Long numContrato;
    private String tipoAbastecimiento;
    private String sectorAgua;
    private String tipoColector;
    private String sectorDesa;
    private String grupo;
    private String banco;
    private String idCta;
    private String idMedidor;
    private String capacidadMi;
    private String diametroMi;
    private String fecInstalMi;
    private int lecturaMi;
    private int numRutaLectura;
    private String estConservMedidor;
    private String marcaMedidor;
    private String diametroRedAgua;
    private String idMedidorMr;
    private String capacidadMr;
    private String fecRetiro;
    private String lecturaMr;
    private String matMarcoTapa;
    private String matCajaAgua;
    private String ubicacionCajaAgua;
    private String materialDesague;
    private int longitudCodesa;
    private String entidadEjecutoraCondesa;
    private String origenConexionFisicaCondesa;
    private String ubiCajaDesa;
    private String matCajaDesa;
    private String diametroRedDesa;
    private String tipoDesecho;
    private String tipoDesague;
    private String materialMarcoTapa;
    private String estadoCajaDesa;
    private String tipoCajaDesa;
    private Boolean flagPoseeTrampaGrasa;
    private String tipoAbast;
    private int rutaReparto;
    private int rutaLectura;
    private int numSecuenciaLectura;
    private int numSecuenciaReparto;
    
    public Table_FichaCatastralSISGECO() {
    }

    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdSector() {
        return idSector;
    }

    public void setIdSector(int idSector) {
        this.idSector = idSector;
    }

    public int getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(int idManzana) {
        this.idManzana = idManzana;
    }

    public int getIdLote() {
        return idLote;
    }

    public void setIdLote(int idLote) {
        this.idLote = idLote;
    }

    public int getIdSublote() {
        return idSublote;
    }

    public void setIdSublote(int idSublote) {
        this.idSublote = idSublote;
    }

    public int getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(int idCiclo) {
        this.idCiclo = idCiclo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getManzanaLote() {
        return manzanaLote;
    }

    public void setManzanaLote(String manzanaLote) {
        this.manzanaLote = manzanaLote;
    }

    public String getUrbanizacion() {
        return urbanizacion;
    }

    public void setUrbanizacion(String urbanizacion) {
        this.urbanizacion = urbanizacion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDirReparto() {
        return dirReparto;
    }

    public void setDirReparto(String dirReparto) {
        this.dirReparto = dirReparto;
    }

    public String getEstadoPredio() {
        return estadoPredio;
    }

    public void setEstadoPredio(String estadoPredio) {
        this.estadoPredio = estadoPredio;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public int getNumRutaReparto() {
        return numRutaReparto;
    }

    public void setNumRutaReparto(int numRutaReparto) {
        this.numRutaReparto = numRutaReparto;
    }

    public int getNumUnidades() {
        return numUnidades;
    }

    public void setNumUnidades(int numUnidades) {
        this.numUnidades = numUnidades;
    }

    public String getFecConagua() {
        return fecConagua;
    }

    public void setFecConagua(String fecConagua) {
        this.fecConagua = fecConagua;
    }

    public String getDiametroConagua() {
        return diametroConagua;
    }

    public void setDiametroConagua(String diametroConagua) {
        this.diametroConagua = diametroConagua;
    }

    public String getSitConexion() {
        return sitConexion;
    }

    public void setSitConexion(String sitConexion) {
        this.sitConexion = sitConexion;
    }

    public String getOrigenConexionAgua() {
        return origenConexionAgua;
    }

    public void setOrigenConexionAgua(String origenConexionAgua) {
        this.origenConexionAgua = origenConexionAgua;
    }

    public String getEntidadEjecutoraConagua() {
        return entidadEjecutoraConagua;
    }

    public void setEntidadEjecutoraConagua(String entidadEjecutoraConagua) {
        this.entidadEjecutoraConagua = entidadEjecutoraConagua;
    }

    public String getFecCodesa() {
        return fecCodesa;
    }

    public void setFecCodesa(String fecCodesa) {
        this.fecCodesa = fecCodesa;
    }

    public String getDiametroCodesa() {
        return diametroCodesa;
    }

    public void setDiametroCodesa(String diametroCodesa) {
        this.diametroCodesa = diametroCodesa;
    }

    public String getSitConexionDesague() {
        return sitConexionDesague;
    }

    public void setSitConexionDesague(String sitConexionDesague) {
        this.sitConexionDesague = sitConexionDesague;
    }

    public int getNumUnidad() {
        return numUnidad;
    }

    public void setNumUnidad(int numUnidad) {
        this.numUnidad = numUnidad;
    }

    public String getAmbito() {
        return ambito;
    }

    public void setAmbito(String ambito) {
        this.ambito = ambito;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public int getNumHabitantes() {
        return numHabitantes;
    }

    public void setNumHabitantes(int numHabitantes) {
        this.numHabitantes = numHabitantes;
    }

    public String getTipoUnidad() {
        return tipoUnidad;
    }

    public void setTipoUnidad(String tipoUnidad) {
        this.tipoUnidad = tipoUnidad;
    }

    public String getTipoPropiedad() {
        return tipoPropiedad;
    }

    public void setTipoPropiedad(String tipoPropiedad) {
        this.tipoPropiedad = tipoPropiedad;
    }

    public String getTipoConstruccion() {
        return tipoConstruccion;
    }

    public void setTipoConstruccion(String tipoConstruccion) {
        this.tipoConstruccion = tipoConstruccion;
    }

    public String getMaterialConstruccion() {
        return materialConstruccion;
    }

    public void setMaterialConstruccion(String materialConstruccion) {
        this.materialConstruccion = materialConstruccion;
    }

    public int getNumPisos() {
        return numPisos;
    }

    public void setNumPisos(int numPisos) {
        this.numPisos = numPisos;
    }

    public String getTipoReservorio() {
        return tipoReservorio;
    }

    public void setTipoReservorio(String tipoReservorio) {
        this.tipoReservorio = tipoReservorio;
    }

    public String getPiscina() {
        return piscina;
    }

    public void setPiscina(String piscina) {
        this.piscina = piscina;
    }

    public BigDecimal getFrentera() {
        return frentera;
    }

    public void setFrentera(BigDecimal frentera) {
        this.frentera = frentera;
    }

    public BigDecimal getAreaLote() {
        return areaLote;
    }

    public void setAreaLote(BigDecimal areaLote) {
        this.areaLote = areaLote;
    }

    public BigDecimal getAreaConstruida() {
        return areaConstruida;
    }

    public void setAreaConstruida(BigDecimal areaConstruida) {
        this.areaConstruida = areaConstruida;
    }

    public Long getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(Long numContrato) {
        this.numContrato = numContrato;
    }

    public String getTipoAbastecimiento() {
        return tipoAbastecimiento;
    }

    public void setTipoAbastecimiento(String tipoAbastecimiento) {
        this.tipoAbastecimiento = tipoAbastecimiento;
    }

    public String getSectorAgua() {
        return sectorAgua;
    }

    public void setSectorAgua(String sectorAgua) {
        this.sectorAgua = sectorAgua;
    }

    public String getTipoColector() {
        return tipoColector;
    }

    public void setTipoColector(String tipoColector) {
        this.tipoColector = tipoColector;
    }

    public String getSectorDesa() {
        return sectorDesa;
    }

    public void setSectorDesa(String sectorDesa) {
        this.sectorDesa = sectorDesa;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public String getIdCta() {
        return idCta;
    }

    public void setIdCta(String idCta) {
        this.idCta = idCta;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getCapacidadMi() {
        return capacidadMi;
    }

    public void setCapacidadMi(String capacidadMi) {
        this.capacidadMi = capacidadMi;
    }

    public String getDiametroMi() {
        return diametroMi;
    }

    public void setDiametroMi(String diametroMi) {
        this.diametroMi = diametroMi;
    }

    public String getFecInstalMi() {
        return fecInstalMi;
    }

    public void setFecInstalMi(String fecInstalMi) {
        this.fecInstalMi = fecInstalMi;
    }

    public int getLecturaMi() {
        return lecturaMi;
    }

    public void setLecturaMi(int lecturaMi) {
        this.lecturaMi = lecturaMi;
    }

    public int getNumRutaLectura() {
        return numRutaLectura;
    }

    public void setNumRutaLectura(int numRutaLectura) {
        this.numRutaLectura = numRutaLectura;
    }

    public String getEstConservMedidor() {
        return estConservMedidor;
    }

    public void setEstConservMedidor(String estConservMedidor) {
        this.estConservMedidor = estConservMedidor;
    }

    public String getMarcaMedidor() {
        return marcaMedidor;
    }

    public void setMarcaMedidor(String marcaMedidor) {
        this.marcaMedidor = marcaMedidor;
    }

    public String getDiametroRedAgua() {
        return diametroRedAgua;
    }

    public void setDiametroRedAgua(String diametroRedAgua) {
        this.diametroRedAgua = diametroRedAgua;
    }

    public String getIdMedidorMr() {
        return idMedidorMr;
    }

    public void setIdMedidorMr(String idMedidorMr) {
        this.idMedidorMr = idMedidorMr;
    }

    public String getCapacidadMr() {
        return capacidadMr;
    }

    public void setCapacidadMr(String capacidadMr) {
        this.capacidadMr = capacidadMr;
    }

    public String getFecRetiro() {
        return fecRetiro;
    }

    public void setFecRetiro(String fecRetiro) {
        this.fecRetiro = fecRetiro;
    }

    public String getLecturaMr() {
        return lecturaMr;
    }

    public void setLecturaMr(String lecturaMr) {
        this.lecturaMr = lecturaMr;
    }

    public String getMatMarcoTapa() {
        return matMarcoTapa;
    }

    public void setMatMarcoTapa(String matMarcoTapa) {
        this.matMarcoTapa = matMarcoTapa;
    }

    public String getMatCajaAgua() {
        return matCajaAgua;
    }

    public void setMatCajaAgua(String matCajaAgua) {
        this.matCajaAgua = matCajaAgua;
    }

    public String getUbicacionCajaAgua() {
        return ubicacionCajaAgua;
    }

    public void setUbicacionCajaAgua(String ubicacionCajaAgua) {
        this.ubicacionCajaAgua = ubicacionCajaAgua;
    }

    public String getMaterialDesague() {
        return materialDesague;
    }

    public void setMaterialDesague(String materialDesague) {
        this.materialDesague = materialDesague;
    }

    public int getLongitudCodesa() {
        return longitudCodesa;
    }

    public void setLongitudCodesa(int longitudCodesa) {
        this.longitudCodesa = longitudCodesa;
    }

    public String getEntidadEjecutoraCondesa() {
        return entidadEjecutoraCondesa;
    }

    public void setEntidadEjecutoraCondesa(String entidadEjecutoraCondesa) {
        this.entidadEjecutoraCondesa = entidadEjecutoraCondesa;
    }

    public String getOrigenConexionFisicaCondesa() {
        return origenConexionFisicaCondesa;
    }

    public void setOrigenConexionFisicaCondesa(String origenConexionFisicaCondesa) {
        this.origenConexionFisicaCondesa = origenConexionFisicaCondesa;
    }

    public String getUbiCajaDesa() {
        return ubiCajaDesa;
    }

    public void setUbiCajaDesa(String ubiCajaDesa) {
        this.ubiCajaDesa = ubiCajaDesa;
    }

    public String getMatCajaDesa() {
        return matCajaDesa;
    }

    public void setMatCajaDesa(String matCajaDesa) {
        this.matCajaDesa = matCajaDesa;
    }

    public String getDiametroRedDesa() {
        return diametroRedDesa;
    }

    public void setDiametroRedDesa(String diametroRedDesa) {
        this.diametroRedDesa = diametroRedDesa;
    }

    public String getTipoDesecho() {
        return tipoDesecho;
    }

    public void setTipoDesecho(String tipoDesecho) {
        this.tipoDesecho = tipoDesecho;
    }

    public String getTipoDesague() {
        return tipoDesague;
    }

    public void setTipoDesague(String tipoDesague) {
        this.tipoDesague = tipoDesague;
    }

    public String getMaterialMarcoTapa() {
        return materialMarcoTapa;
    }

    public void setMaterialMarcoTapa(String materialMarcoTapa) {
        this.materialMarcoTapa = materialMarcoTapa;
    }

    public String getEstadoCajaDesa() {
        return estadoCajaDesa;
    }

    public void setEstadoCajaDesa(String estadoCajaDesa) {
        this.estadoCajaDesa = estadoCajaDesa;
    }

    public String getTipoCajaDesa() {
        return tipoCajaDesa;
    }

    public void setTipoCajaDesa(String tipoCajaDesa) {
        this.tipoCajaDesa = tipoCajaDesa;
    }

    public Boolean getFlagPoseeTrampaGrasa() {
        return flagPoseeTrampaGrasa;
    }

    public void setFlagPoseeTrampaGrasa(Boolean flagPoseeTrampaGrasa) {
        this.flagPoseeTrampaGrasa = flagPoseeTrampaGrasa;
    }

    public String getTipoAbast() {
        return tipoAbast;
    }

    public void setTipoAbast(String tipoAbast) {
        this.tipoAbast = tipoAbast;
    }

    public int getRutaReparto() {
        return rutaReparto;
    }

    public void setRutaReparto(int rutaReparto) {
        this.rutaReparto = rutaReparto;
    }

    public int getRutaLectura() {
        return rutaLectura;
    }

    public void setRutaLectura(int rutaLectura) {
        this.rutaLectura = rutaLectura;
    }

    public int getNumSecuenciaLectura() {
        return numSecuenciaLectura;
    }

    public void setNumSecuenciaLectura(int numSecuenciaLectura) {
        this.numSecuenciaLectura = numSecuenciaLectura;
    }

    public int getNumSecuenciaReparto() {
        return numSecuenciaReparto;
    }

    public void setNumSecuenciaReparto(int numSecuenciaReparto) {
        this.numSecuenciaReparto = numSecuenciaReparto;
    }
    
}
