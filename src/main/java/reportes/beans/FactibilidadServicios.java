/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reportes.beans;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;

/**
 *
 * @author test
 */
public class FactibilidadServicios implements Serializable {

    private BigInteger num_factibilidad;
    private BigInteger num_solicitud;
    private Short tipo_factibilidad;
    private Double coagua_longitud;
    private Double coagua_longitud_solicitante;
    private Double coagua_profundidad;
    private Double codesa_longitud;
    private Double codesa_longitud_solicitante;
    private Double codesa_profundidad;
    private Double coagua_presion_agua;
    private Boolean coagua_resultado_factibilidad;
    private Boolean codesa_resultado_factibilidad;
    private String razon_factibilidad_negativa_agua;
    private String razon_factibilidad_negativa_desague;
    private String obs_factibilidad;
    private Integer continuidad_servicio;
    private String nombre;
    private String apellido_paterno;
    private String apellido_materno;
    private String id_tipo_documento_t;
    private String direccion;
    private Integer id_provincia;
    private String desc_provincia_dir;
    private Integer id_distrito;
    private String desc_distrito_dir;
    private String id_coa_ter;
    private String desc_coa_ter;
    private String id_coa_dia;
    private String desc_coa_dia;
    private String id_coa_est;
    private String desc_coa_est;
    private String id_cod_ter;
    private String desc_cod_ter;
    private String id_cod_dia;
    private String desc_cod_dia;
    private String id_cod_est;
    private String desc_cod_est;
    private String id_servicio;
    private String desc_servicio;
    private String id_coa_oc;
    private String desc_coa_oc;
    private String id_cod_oc;
    private String desc_cod_oc;
    private String id_cod_td;
    private String desc_cod_td;
    private String establecimiento;
    private String id_coa_dia_red;
    private String des_coa_dia_red;
    private String id_cod_dia_red;
    private String des_cod_dia_red;
    private String usuario;
    private List<MaterialesFactibilidad> materialFactibilidad;
    private List<UnidadesUsoFactibilidad> unidadesUsoFactibilidad;
    private FactibilidadCasosEspeciales factibilidadCasosEspeciales;
    private FactibilidadAguasResiduales factibilidadAguasResiduales;
    private FactibilidadPredio factibilidadPredio;
    private FactibilidadCroquis factibilidadCroquis;
    
    public FactibilidadServicios() {
    }

    public String getApellido_materno() {
        return apellido_materno;
    }

    public void setApellido_materno(String apellido_materno) {
        this.apellido_materno = apellido_materno;
    }

    public String getApellido_paterno() {
        return apellido_paterno;
    }

    public void setApellido_paterno(String apellido_paterno) {
        this.apellido_paterno = apellido_paterno;
    }

    public Double getCoagua_longitud() {
        return coagua_longitud;
    }

    public void setCoagua_longitud(Double coagua_longitud) {
        this.coagua_longitud = coagua_longitud;
    }

    public Double getCoagua_longitud_solicitante() {
        return coagua_longitud_solicitante;
    }

    public void setCoagua_longitud_solicitante(Double coagua_longitud_solicitante) {
        this.coagua_longitud_solicitante = coagua_longitud_solicitante;
    }

    public Double getCoagua_presion_agua() {
        return coagua_presion_agua;
    }

    public void setCoagua_presion_agua(Double coagua_presion_agua) {
        this.coagua_presion_agua = coagua_presion_agua;
    }

    public Double getCoagua_profundidad() {
        return coagua_profundidad;
    }

    public void setCoagua_profundidad(Double coagua_profundidad) {
        this.coagua_profundidad = coagua_profundidad;
    }

    public Boolean getCoagua_resultado_factibilidad() {
        return coagua_resultado_factibilidad;
    }

    public void setCoagua_resultado_factibilidad(Boolean coagua_resultado_factibilidad) {
        this.coagua_resultado_factibilidad = coagua_resultado_factibilidad;
    }

    public Double getCodesa_longitud() {
        return codesa_longitud;
    }

    public void setCodesa_longitud(Double codesa_longitud) {
        this.codesa_longitud = codesa_longitud;
    }

    public Double getCodesa_longitud_solicitante() {
        return codesa_longitud_solicitante;
    }

    public void setCodesa_longitud_solicitante(Double codesa_longitud_solicitante) {
        this.codesa_longitud_solicitante = codesa_longitud_solicitante;
    }

    public Double getCodesa_profundidad() {
        return codesa_profundidad;
    }

    public void setCodesa_profundidad(Double codesa_profundidad) {
        this.codesa_profundidad = codesa_profundidad;
    }

    public Boolean getCodesa_resultado_factibilidad() {
        return codesa_resultado_factibilidad;
    }

    public void setCodesa_resultado_factibilidad(Boolean codesa_resultado_factibilidad) {
        this.codesa_resultado_factibilidad = codesa_resultado_factibilidad;
    }

    public Integer getContinuidad_servicio() {
        return continuidad_servicio;
    }

    public void setContinuidad_servicio(Integer continuidad_servicio) {
        this.continuidad_servicio = continuidad_servicio;
    }

    public String getDesc_coa_dia() {
        return desc_coa_dia;
    }

    public void setDesc_coa_dia(String desc_coa_dia) {
        this.desc_coa_dia = desc_coa_dia;
    }

    public String getDesc_coa_est() {
        return desc_coa_est;
    }

    public void setDesc_coa_est(String desc_coa_est) {
        this.desc_coa_est = desc_coa_est;
    }

    public String getDesc_coa_ter() {
        return desc_coa_ter;
    }

    public void setDesc_coa_ter(String desc_coa_ter) {
        this.desc_coa_ter = desc_coa_ter;
    }

    public String getDesc_cod_dia() {
        return desc_cod_dia;
    }

    public void setDesc_cod_dia(String desc_cod_dia) {
        this.desc_cod_dia = desc_cod_dia;
    }

    public String getDesc_cod_est() {
        return desc_cod_est;
    }

    public void setDesc_cod_est(String desc_cod_est) {
        this.desc_cod_est = desc_cod_est;
    }

    public String getDesc_cod_ter() {
        return desc_cod_ter;
    }

    public void setDesc_cod_ter(String desc_cod_ter) {
        this.desc_cod_ter = desc_cod_ter;
    }

    public String getDesc_distrito_dir() {
        return desc_distrito_dir;
    }

    public void setDesc_distrito_dir(String desc_distrito_dir) {
        this.desc_distrito_dir = desc_distrito_dir;
    }

    public String getDesc_provincia_dir() {
        return desc_provincia_dir;
    }

    public void setDesc_provincia_dir(String desc_provincia_dir) {
        this.desc_provincia_dir = desc_provincia_dir;
    }

    public String getDesc_servicio() {
        return desc_servicio;
    }

    public void setDesc_servicio(String desc_servicio) {
        this.desc_servicio = desc_servicio;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getId_coa_dia() {
        return id_coa_dia;
    }

    public void setId_coa_dia(String id_coa_dia) {
        this.id_coa_dia = id_coa_dia;
    }

    public String getId_coa_est() {
        return id_coa_est;
    }

    public void setId_coa_est(String id_coa_est) {
        this.id_coa_est = id_coa_est;
    }

    public String getId_coa_ter() {
        return id_coa_ter;
    }

    public void setId_coa_ter(String id_coa_ter) {
        this.id_coa_ter = id_coa_ter;
    }

    public String getId_cod_dia() {
        return id_cod_dia;
    }

    public void setId_cod_dia(String id_cod_dia) {
        this.id_cod_dia = id_cod_dia;
    }

    public String getId_cod_est() {
        return id_cod_est;
    }

    public void setId_cod_est(String id_cod_est) {
        this.id_cod_est = id_cod_est;
    }

    public String getId_cod_ter() {
        return id_cod_ter;
    }

    public void setId_cod_ter(String id_cod_ter) {
        this.id_cod_ter = id_cod_ter;
    }

    public Integer getId_distrito() {
        return id_distrito;
    }

    public void setId_distrito(Integer id_distrito) {
        this.id_distrito = id_distrito;
    }

    public Integer getId_provincia() {
        return id_provincia;
    }

    public void setId_provincia(Integer id_provincia) {
        this.id_provincia = id_provincia;
    }

    public String getId_servicio() {
        return id_servicio;
    }

    public void setId_servicio(String id_servicio) {
        this.id_servicio = id_servicio;
    }

    public String getId_tipo_documento_t() {
        return id_tipo_documento_t;
    }

    public void setId_tipo_documento_t(String id_tipo_documento_t) {
        this.id_tipo_documento_t = id_tipo_documento_t;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigInteger getNum_factibilidad() {
        return num_factibilidad;
    }

    public void setNum_factibilidad(BigInteger num_factibilidad) {
        this.num_factibilidad = num_factibilidad;
    }

    public BigInteger getNum_solicitud() {
        return num_solicitud;
    }

    public void setNum_solicitud(BigInteger num_solicitud) {
        this.num_solicitud = num_solicitud;
    }

    public String getObs_factibilidad() {
        return obs_factibilidad;
    }

    public void setObs_factibilidad(String obs_factibilidad) {
        this.obs_factibilidad = obs_factibilidad;
    }

    public String getRazon_factibilidad_negativa_agua() {
        return razon_factibilidad_negativa_agua;
    }

    public void setRazon_factibilidad_negativa_agua(String razon_factibilidad_negativa_agua) {
        this.razon_factibilidad_negativa_agua = razon_factibilidad_negativa_agua;
    }

    public String getRazon_factibilidad_negativa_desague() {
        return razon_factibilidad_negativa_desague;
    }

    public void setRazon_factibilidad_negativa_desague(String razon_factibilidad_negativa_desague) {
        this.razon_factibilidad_negativa_desague = razon_factibilidad_negativa_desague;
    }
    
    public Short getTipo_factibilidad() {
        return tipo_factibilidad;
    }

    public void setTipo_factibilidad(Short tipo_factibilidad) {
        this.tipo_factibilidad = tipo_factibilidad;
    }

    public List<MaterialesFactibilidad> getMaterialFactibilidad() {
        return materialFactibilidad;
    }

    public void setMaterialFactibilidad(List<MaterialesFactibilidad> materialFactibilidad) {
        this.materialFactibilidad = materialFactibilidad;
    }

    public List<UnidadesUsoFactibilidad> getUnidadesUsoFactibilidad() {
        return unidadesUsoFactibilidad;
    }

    public void setUnidadesUsoFactibilidad(List<UnidadesUsoFactibilidad> unidadesUsoFactibilidad) {
        this.unidadesUsoFactibilidad = unidadesUsoFactibilidad;
    }

    public String getDesc_coa_oc() {
        return desc_coa_oc;
    }

    public void setDesc_coa_oc(String desc_coa_oc) {
        this.desc_coa_oc = desc_coa_oc;
    }

    public String getDesc_cod_oc() {
        return desc_cod_oc;
    }

    public void setDesc_cod_oc(String desc_cod_oc) {
        this.desc_cod_oc = desc_cod_oc;
    }

    public String getDesc_cod_td() {
        return desc_cod_td;
    }

    public void setDesc_cod_td(String desc_cod_td) {
        this.desc_cod_td = desc_cod_td;
    }

    public String getId_coa_oc() {
        return id_coa_oc;
    }

    public void setId_coa_oc(String id_coa_oc) {
        this.id_coa_oc = id_coa_oc;
    }

    public String getId_cod_oc() {
        return id_cod_oc;
    }

    public void setId_cod_oc(String id_cod_oc) {
        this.id_cod_oc = id_cod_oc;
    }

    public String getId_cod_td() {
        return id_cod_td;
    }

    public void setId_cod_td(String id_cod_td) {
        this.id_cod_td = id_cod_td;
    }

    public String getEstablecimiento() {
        return establecimiento;
    }

    public void setEstablecimiento(String establecimiento) {
        this.establecimiento = establecimiento;
    }

    public FactibilidadAguasResiduales getFactibilidadAguasResiduales() {
        return factibilidadAguasResiduales;
    }

    public void setFactibilidadAguasResiduales(FactibilidadAguasResiduales factibilidadAguasResiduales) {
        this.factibilidadAguasResiduales = factibilidadAguasResiduales;
    }

    public FactibilidadCasosEspeciales getFactibilidadCasosEspeciales() {
        return factibilidadCasosEspeciales;
    }

    public void setFactibilidadCasosEspeciales(FactibilidadCasosEspeciales factibilidadCasosEspeciales) {
        this.factibilidadCasosEspeciales = factibilidadCasosEspeciales;
    }

    public FactibilidadPredio getFactibilidadPredio() {
        return factibilidadPredio;
    }

    public void setFactibilidadPredio(FactibilidadPredio factibilidadPredio) {
        this.factibilidadPredio = factibilidadPredio;
    }

    public FactibilidadCroquis getFactibilidadCroquis() {
        return factibilidadCroquis;
    }

    public void setFactibilidadCroquis(FactibilidadCroquis factibilidadCroquis) {
        this.factibilidadCroquis = factibilidadCroquis;
    }

    public String getId_coa_dia_red() {
        return id_coa_dia_red;
    }

    public void setId_coa_dia_red(String id_coa_dia_red) {
        this.id_coa_dia_red = id_coa_dia_red;
    }

    public String getDes_coa_dia_red() {
        return des_coa_dia_red;
    }

    public void setDes_coa_dia_red(String des_coa_dia_red) {
        this.des_coa_dia_red = des_coa_dia_red;
    }

    public String getId_cod_dia_red() {
        return id_cod_dia_red;
    }

    public void setId_cod_dia_red(String id_cod_dia_red) {
        this.id_cod_dia_red = id_cod_dia_red;
    }

    public String getDes_cod_dia_red() {
        return des_cod_dia_red;
    }

    public void setDes_cod_dia_red(String des_cod_dia_red) {
        this.des_cod_dia_red = des_cod_dia_red;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    @Override
    public String toString() {
        return "FactibilidadServicios{" + ", factibilidadAguasResiduales=" + factibilidadAguasResiduales.toString() + '}';
    }
    
    
}
