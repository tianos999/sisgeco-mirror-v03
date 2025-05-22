/*
 * To change this license header
choose License Headers in Project Properties.
 * To change this template file
choose Tools | Templates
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
import javax.persistence.TemporalType;

/**
 *
 * @author Roberto Carlos
 */

@Entity
@NamedNativeQuery(name = "TableBeanBinding_Reclamo.buscar_reclamo",
        query = "select * from sp_mac_buscar_reclamo(?,?,?,?,?);",
        resultSetMapping = "mappingReclamo")
@SqlResultSetMapping(name = "mappingReclamo", entities = {
	    @EntityResult(entityClass = TableBeanBinding_Reclamo.class)})    

public class TableBeanBinding_Reclamo implements Serializable{
                
    private String provincia;
    private String distrito;
    private Long num_inscripcion; 
    @Id
    private Long num_reclamo;       
    //@Temporal(TemporalType.TIMESTAMP)
    private String fecha_reclamo;
    private String fecha_hora_reclamo;
    private String id_corr_tipo_reclamo_problema;
    private String descripcion_tipo_reclamo_problema;
    private String descripcion_tipo_documento_solicitante;
    private String numero_documento_solicitante;
    private String nombre_solicitante;
    private String estado_reclamo;
    private Long num_negociacion_reclamo;
    //@Temporal(TemporalType.TIMESTAMP)
    private String fecha_negociacion_reclamo;
    private Long num_resolucion_reclamo;
    private String fecha_resolucion_reclamo;
    private String notificado_resolucion_reclamo;
    private String fecha_notificacion_resolucion_reclamo;
    private Boolean flag_fundado_negociacion_reclamo;
    private String resultado_negociacion_reclamo;
    private Long num_reconsideracion;
    //@Temporal(TemporalType.TIMESTAMP)
    private String fecha_recurso_reconsideracion;
    private String estado_reconsideracion;
    private Long num_negociacion_reconsideracion;
    //@Temporal(TemporalType.TIMESTAMP)
    private String fecha_negociacion_reconsideracion;
    private Long num_resolucion_reconsideracion;
    private String fecha_resolucion_reconsideracion;
    private String notificado_resolucion_reconsideracion;
    private String fecha_notificacion_resolucion_reconsideracion;
    private Boolean flag_fundado_negociacion_reconsideracion;
    private String resultado_negociacion_reconsideracion;
    private Long num_apelacion;
    private String fecha_recurso_apelacion;
    private String estado_apelacion;
    private Integer dias_transcurridos_notificacion_ultima_resolucion;
    private String area_actual_reclamo;
    private Integer cantidad_recibos_reclamados;
    private Double monto_recibos_reclamados;
    private String meses_recibos;
    private Long cantidad_recibos_en_otros_reclamos;    
    private Boolean flag_reclamo_para_finalizar;
    private Boolean flag_reclamo_finalizado;
    private String fecha_reclamo_finalizado;
    
    private Integer id_tipo_finalizacion_reclamo_t;
    private String descripcion_tipo_finalizacion_reclamo_t;

    public TableBeanBinding_Reclamo() {
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public Long getNum_reclamo() {
        return num_reclamo;
    }

    public void setNum_reclamo(Long num_reclamo) {
        this.num_reclamo = num_reclamo;
    }

    public String getFecha_reclamo() {
        return fecha_reclamo;
    }

    public void setFecha_reclamo(String fecha_reclamo) {
        this.fecha_reclamo = fecha_reclamo;
    }

    public String getId_tipo_reclamo() {
        return id_corr_tipo_reclamo_problema;
    }

    public String getFecha_hora_reclamo() {
        return fecha_hora_reclamo;
    }

    public void setFecha_hora_reclamo(String fecha_hora_reclamo) {
        this.fecha_hora_reclamo = fecha_hora_reclamo;
    }
    
    public void setId_tipo_reclamo_problema(String id_corr_tipo_reclamo_problema) {
        this.id_corr_tipo_reclamo_problema = id_corr_tipo_reclamo_problema;
    }

    public String getDescripcion_tipo_reclamo_problema() {
        return descripcion_tipo_reclamo_problema;
    }

    public void setDescripcion_tipo_reclamo_problema(String descripcion_tipo_reclamo_problema) {
        this.descripcion_tipo_reclamo_problema = descripcion_tipo_reclamo_problema;
    }

    public String getDescripcion_tipo_documento_solicitante() {
        return descripcion_tipo_documento_solicitante;
    }

    public void setDescripcion_tipo_documento_solicitante(String descripcion_tipo_documento_solicitante) {
        this.descripcion_tipo_documento_solicitante = descripcion_tipo_documento_solicitante;
    }

    public String getNumero_documento_solicitante() {
        return numero_documento_solicitante;
    }

    public void setNumero_documento_solicitante(String numero_documento_solicitante) {
        this.numero_documento_solicitante = numero_documento_solicitante;
    }

    public String getNombre_solicitante() {
        return nombre_solicitante;
    }

    public void setNombre_solicitante(String nombre_solicitante) {
        this.nombre_solicitante = nombre_solicitante;
    }
    
    public String getEstado_reclamo() {
        return estado_reclamo;
    }

    public void setEstado_reclamo(String estado_reclamo) {
        this.estado_reclamo = estado_reclamo;
    }

    public Long getNum_negociacion_reclamo() {
        return num_negociacion_reclamo;
    }

    public void setNum_negociacion_reclamo(Long num_negociacion_reclamo) {
        this.num_negociacion_reclamo = num_negociacion_reclamo;
    }

    public String getFecha_negociacion_reclamo() {
        return fecha_negociacion_reclamo;
    }

    public void setFecha_negociacion_reclamo(String fecha_negociacion_reclamo) {
        this.fecha_negociacion_reclamo = fecha_negociacion_reclamo;
    }

    public Long getNum_resolucion_reclamo() {
        return num_resolucion_reclamo;
    }

    public void setNum_resolucion_reclamo(Long num_resolucion_reclamo) {
        this.num_resolucion_reclamo = num_resolucion_reclamo;
    }

    public String getFecha_resolucion_reclamo() {
        return fecha_resolucion_reclamo;
    }

    public void setFecha_resolucion_reclamo(String fecha_resolucion_reclamo) {
        this.fecha_resolucion_reclamo = fecha_resolucion_reclamo;
    }

    public String getNotificado_resolucion_reclamo() {
        return notificado_resolucion_reclamo;
    }

    public void setNotificado_resolucion_reclamo(String notificado_resolucion_reclamo) {
        this.notificado_resolucion_reclamo = notificado_resolucion_reclamo;
    }

    public String getFecha_notificacion_resolucion_reclamo() {
        return fecha_notificacion_resolucion_reclamo;
    }

    public void setFecha_notificacion_resolucion_reclamo(String fecha_notificacion_resolucion_reclamo) {
        this.fecha_notificacion_resolucion_reclamo = fecha_notificacion_resolucion_reclamo;
    }

    public Boolean getFlag_fundado_negociacion_reclamo() {
        return flag_fundado_negociacion_reclamo;
    }

    public void setFlag_fundado_negociacion_reclamo(Boolean flag_fundado_negociacion_reclamo) {
        this.flag_fundado_negociacion_reclamo = flag_fundado_negociacion_reclamo;
    }

    public String getResultado_negociacion_reclamo() {
        return resultado_negociacion_reclamo;
    }

    public void setResultado_negociacion_reclamo(String resultado_negociacion_reclamo) {
        this.resultado_negociacion_reclamo = resultado_negociacion_reclamo;
    }
    
    public Long getNum_reconsideracion() {
        return num_reconsideracion;
    }

    public void setNum_reconsideracion(Long num_reconsideracion) {
        this.num_reconsideracion = num_reconsideracion;
    }

    public String getFecha_recurso_reconsideracion() {
        return fecha_recurso_reconsideracion;
    }

    public void setFecha_recurso_reconsideracion(String fecha_recurso_reconsideracion) {
        this.fecha_recurso_reconsideracion = fecha_recurso_reconsideracion;
    }

    public String getEstado_reconsideracion() {
        return estado_reconsideracion;
    }

    public void setEstado_reconsideracion(String estado_reconsideracion) {
        this.estado_reconsideracion = estado_reconsideracion;
    }

    public Long getNum_negociacion_reconsideracion() {
        return num_negociacion_reconsideracion;
    }

    public void setNum_negociacion_reconsideracion(Long num_negociacion_reconsideracion) {
        this.num_negociacion_reconsideracion = num_negociacion_reconsideracion;
    }

    public String getFecha_negociacion_reconsideracion() {
        return fecha_negociacion_reconsideracion;
    }

    public void setFecha_negociacion_reconsideracion(String fecha_negociacion_reconsideracion) {
        this.fecha_negociacion_reconsideracion = fecha_negociacion_reconsideracion;
    }

    public Long getNum_resolucion_reconsideracion() {
        return num_resolucion_reconsideracion;
    }

    public void setNum_resolucion_reconsideracion(Long num_resolucion_reconsideracion) {
        this.num_resolucion_reconsideracion = num_resolucion_reconsideracion;
    }

    public String getFecha_resolucion_reconsideracion() {
        return fecha_resolucion_reconsideracion;
    }

    public void setFecha_resolucion_reconsideracion(String fecha_resolucion_reconsideracion) {
        this.fecha_resolucion_reconsideracion = fecha_resolucion_reconsideracion;
    }

    public String getNotificado_resolucion_reconsideracion() {
        return notificado_resolucion_reconsideracion;
    }

    public void setNotificado_resolucion_reconsideracion(String notificado_resolucion_reconsideracion) {
        this.notificado_resolucion_reconsideracion = notificado_resolucion_reconsideracion;
    }

    public String getFecha_notificacion_resolucion_reconsideracion() {
        return fecha_notificacion_resolucion_reconsideracion;
    }

    public void setFecha_notificacion_resolucion_reconsideracion(String fecha_notificacion_resolucion_reconsideracion) {
        this.fecha_notificacion_resolucion_reconsideracion = fecha_notificacion_resolucion_reconsideracion;
    }

    public Boolean getFlag_fundado_negociacion_reconsideracion() {
        return flag_fundado_negociacion_reconsideracion;
    }

    public void setFlag_fundado_negociacion_reconsideracion(Boolean flag_fundado_negociacion_reconsideracion) {
        this.flag_fundado_negociacion_reconsideracion = flag_fundado_negociacion_reconsideracion;
    }

    public String getResultado_negociacion_reconsideracion() {
        return resultado_negociacion_reconsideracion;
    }

    public void setResultado_negociacion_reconsideracion(String resultado_negociacion_reconsideracion) {
        this.resultado_negociacion_reconsideracion = resultado_negociacion_reconsideracion;
    }
    
    public Long getNum_apelacion() {
        return num_apelacion;
    }

    public void setNum_apelacion(Long num_apelacion) {
        this.num_apelacion = num_apelacion;
    }

    public String getFecha_recurso_apelacion() {
        return fecha_recurso_apelacion;
    }

    public void setFecha_recurso_apelacion(String fecha_recurso_apelacion) {
        this.fecha_recurso_apelacion = fecha_recurso_apelacion;
    }

    public String getEstado_apelacion() {
        return estado_apelacion;
    }

    public void setEstado_apelacion(String estado_apelacion) {
        this.estado_apelacion = estado_apelacion;
    }

    public String getId_corr_tipo_reclamo_problema() {
        return id_corr_tipo_reclamo_problema;
    }

    public void setId_corr_tipo_reclamo_problema(String id_corr_tipo_reclamo_problema) {
        this.id_corr_tipo_reclamo_problema = id_corr_tipo_reclamo_problema;
    }

    public Integer getDias_transcurridos_notificacion_ultima_resolucion() {
        return dias_transcurridos_notificacion_ultima_resolucion;
    }

    public void setDias_transcurridos_notificacion_ultima_resolucion(Integer dias_transcurridos_notificacion_ultima_resolucion) {
        this.dias_transcurridos_notificacion_ultima_resolucion = dias_transcurridos_notificacion_ultima_resolucion;
    }
    
    public String getArea_actual_reclamo() {
        return area_actual_reclamo;
    }

    public void setArea_actual_reclamo(String area_actual_reclamo) {
        this.area_actual_reclamo = area_actual_reclamo;
    }

    public Integer getCantidad_recibos_reclamados() {
        return cantidad_recibos_reclamados;
    }

    public void setCantidad_recibos_reclamados(Integer cantidad_recibos_reclamados) {
        this.cantidad_recibos_reclamados = cantidad_recibos_reclamados;
    }

    public Double getMonto_recibos_reclamados() {
        return monto_recibos_reclamados;
    }

    public void setMonto_recibos_reclamados(Double monto_recibos_reclamados) {
        this.monto_recibos_reclamados = monto_recibos_reclamados;
    }

    public String getMeses_recibos() {
        return meses_recibos;
    }

    public void setMeses_recibos(String meses_recibos) {
        this.meses_recibos = meses_recibos;
    }

    public Long getCantidad_recibos_en_otros_reclamos() {
        return cantidad_recibos_en_otros_reclamos;
    }

    public void setCantidad_recibos_en_otros_reclamos(Long cantidad_recibos_en_otros_reclamos) {
        this.cantidad_recibos_en_otros_reclamos = cantidad_recibos_en_otros_reclamos;
    }

    public Boolean getFlag_reclamo_para_finalizar() {
        return flag_reclamo_para_finalizar;
    }

    public void setFlag_reclamo_para_finalizar(Boolean flag_reclamo_para_finalizar) {
        this.flag_reclamo_para_finalizar = flag_reclamo_para_finalizar;
    }
    
    public Boolean getFlag_reclamo_finalizado() {
        return flag_reclamo_finalizado;
    }

    public void setFlag_reclamo_finalizado(Boolean flag_reclamo_finalizado) {
        this.flag_reclamo_finalizado = flag_reclamo_finalizado;
    }

    public String getFecha_reclamo_finalizado() {
        return fecha_reclamo_finalizado;
    }

    public void setFecha_reclamo_finalizado(String fecha_reclamo_finalizado) {
        this.fecha_reclamo_finalizado = fecha_reclamo_finalizado;
    }

    public Integer getId_tipo_finalizacion_reclamo_t() {
        return id_tipo_finalizacion_reclamo_t;
    }

    public void setId_tipo_finalizacion_reclamo_t(Integer id_tipo_finalizacion_reclamo_t) {
        this.id_tipo_finalizacion_reclamo_t = id_tipo_finalizacion_reclamo_t;
    }

    public String getDescripcion_tipo_finalizacion_reclamo_t() {
        return descripcion_tipo_finalizacion_reclamo_t;
    }

    public void setDescripcion_tipo_finalizacion_reclamo_t(String descripcion_tipo_finalizacion_reclamo_t) {
        this.descripcion_tipo_finalizacion_reclamo_t = descripcion_tipo_finalizacion_reclamo_t;
    }
}
