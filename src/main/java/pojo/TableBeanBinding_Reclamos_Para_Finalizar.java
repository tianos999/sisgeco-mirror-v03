/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author Roberto Carlos
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_Reclamos_Para_Finalizar.buscar_reclamos_para_finalizar",
        query = "select * from sp_mac_reclamos_para_finalizar(?,?,?,?,?);",
        resultSetMapping = "mappingReclamosParaFinalizar")
@SqlResultSetMapping(name = "mappingReclamosParaFinalizar", entities = {
	    @EntityResult(entityClass = TableBeanBinding_Reclamos_Para_Finalizar.class)})    
public class TableBeanBinding_Reclamos_Para_Finalizar implements Serializable{
                
    private Integer id_provincia;
    private Integer id_distrito;
    private Long num_inscripcion; 
    @Id
    private Long num_reclamo;           
    private String fecha_reclamo;
    private String id_estado_reclamo_t;    
    private String fecha_negociacion_reclamo;
    private Long num_resolucion_reclamo;    
    private String fecha_notificacion_resolucion_reclamo;    
    private Long num_reconsideracion;    
    private String fecha_recurso_reconsideracion;
    private String fecha_negociacion_reconsideracion;
    private Long num_resolucion_reconsideracion;        
    private String fecha_notificacion_resolucion_reconsideracion;
    private Long num_apelacion;
    private String fecha_recurso_apelacion;    
    private Integer dias_transcurridos_notificacion_ultima_resolucion;
    private String id_area_actual_t;
    private Integer cantidad_recibos_reclamados;
    private Double monto_recibos_reclamados;
    private String periodos_reclamados;
    private Long cantidad_recibos_en_otros_reclamos;    
    private String recibos_en_otros_reclamos;

    public TableBeanBinding_Reclamos_Para_Finalizar() {
    }

    public Integer getId_provincia() {
        return id_provincia;
    }

    public void setId_provincia(Integer id_provincia) {
        this.id_provincia = id_provincia;
    }

    public Integer getId_distrito() {
        return id_distrito;
    }

    public void setId_distrito(Integer id_distrito) {
        this.id_distrito = id_distrito;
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

    public String getId_estado_reclamo_t() {
        return id_estado_reclamo_t;
    }

    public void setId_estado_reclamo_t(String id_estado_reclamo_t) {
        this.id_estado_reclamo_t = id_estado_reclamo_t;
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

    public String getFecha_notificacion_resolucion_reclamo() {
        return fecha_notificacion_resolucion_reclamo;
    }

    public void setFecha_notificacion_resolucion_reclamo(String fecha_notificacion_resolucion_reclamo) {
        this.fecha_notificacion_resolucion_reclamo = fecha_notificacion_resolucion_reclamo;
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

    public String getFecha_notificacion_resolucion_reconsideracion() {
        return fecha_notificacion_resolucion_reconsideracion;
    }

    public void setFecha_notificacion_resolucion_reconsideracion(String fecha_notificacion_resolucion_reconsideracion) {
        this.fecha_notificacion_resolucion_reconsideracion = fecha_notificacion_resolucion_reconsideracion;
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

    public Integer getDias_transcurridos_notificacion_ultima_resolucion() {
        return dias_transcurridos_notificacion_ultima_resolucion;
    }

    public void setDias_transcurridos_notificacion_ultima_resolucion(Integer dias_transcurridos_notificacion_ultima_resolucion) {
        this.dias_transcurridos_notificacion_ultima_resolucion = dias_transcurridos_notificacion_ultima_resolucion;
    }

    public String getId_area_actual_t() {
        return id_area_actual_t;
    }

    public void setId_area_actual_t(String id_area_actual_t) {
        this.id_area_actual_t = id_area_actual_t;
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

    public String getPeriodos_reclamados() {
        return periodos_reclamados;
    }

    public void setPeriodos_reclamados(String periodos_reclamados) {
        this.periodos_reclamados = periodos_reclamados;
    }

    public Long getCantidad_recibos_en_otros_reclamos() {
        return cantidad_recibos_en_otros_reclamos;
    }

    public void setCantidad_recibos_en_otros_reclamos(Long cantidad_recibos_en_otros_reclamos) {
        this.cantidad_recibos_en_otros_reclamos = cantidad_recibos_en_otros_reclamos;
    }

    public String getRecibos_en_otros_reclamos() {
        return recibos_en_otros_reclamos;
    }

    public void setRecibos_en_otros_reclamos(String recibos_en_otros_reclamos) {
        this.recibos_en_otros_reclamos = recibos_en_otros_reclamos;
    }

    @Override
    public String toString() {
        return "TableBeanBinding_Reclamos_Para_Finalizar{" + "id_provincia=" + id_provincia + ", id_distrito=" + id_distrito + ", num_inscripcion=" + num_inscripcion + ", num_reclamo=" + num_reclamo + ", fecha_reclamo=" + fecha_reclamo + ", id_estado_reclamo_t=" + id_estado_reclamo_t + ", fecha_negociacion_reclamo=" + fecha_negociacion_reclamo + ", num_resolucion_reclamo=" + num_resolucion_reclamo + ", fecha_notificacion_resolucion_reclamo=" + fecha_notificacion_resolucion_reclamo + ", num_reconsideracion=" + num_reconsideracion + ", fecha_recurso_reconsideracion=" + fecha_recurso_reconsideracion + ", fecha_negociacion_reconsideracion=" + fecha_negociacion_reconsideracion + ", num_resolucion_reconsideracion=" + num_resolucion_reconsideracion + ", fecha_notificacion_resolucion_reconsideracion=" + fecha_notificacion_resolucion_reconsideracion + ", num_apelacion=" + num_apelacion + ", fecha_recurso_apelacion=" + fecha_recurso_apelacion + ", dias_transcurridos_notificacion_ultima_resolucion=" + dias_transcurridos_notificacion_ultima_resolucion + ", id_area_actual_t=" + id_area_actual_t + ", cantidad_recibos_reclamados=" + cantidad_recibos_reclamados + ", monto_recibos_reclamados=" + monto_recibos_reclamados + ", periodos_reclamados=" + periodos_reclamados + ", cantidad_recibos_en_otros_reclamos=" + cantidad_recibos_en_otros_reclamos + ", recibos_en_otros_reclamos=" + recibos_en_otros_reclamos + '}';
    }
        
}
