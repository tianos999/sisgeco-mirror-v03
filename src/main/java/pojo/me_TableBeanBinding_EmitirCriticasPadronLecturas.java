/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;
import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
/**
 *
 * @author jacosta
 */
@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_EmitirCriticasPadronLecturas.getEmisionCriticasPadronLecturas",
query = "select * from sp_me_rep_critica_lecturas_ruta(?,?,?,?,?,?,?,?);",
resultSetMapping = "mappingMedicionEmitirCriticasPadronLecturas")
@SqlResultSetMapping(name = "mappingMedicionEmitirCriticasPadronLecturas", entities = {
    @EntityResult(entityClass = me_TableBeanBinding_EmitirCriticasPadronLecturas.class, fields = {
        @FieldResult(name = "hist_lectura", column = "hist_lectura"),
        @FieldResult(name = "ruta", column = "ruta"),
        @FieldResult(name = "secuencia", column = "secuencia"),
        @FieldResult(name = "num_inscripcion", column = "v_num_inscripcion"),
        @FieldResult(name = "id_medidor", column = "v_id_medidor"),
        @FieldResult(name = "cod_catastral", column = "cod_catastral"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "lectura", column = "lectura"),
        @FieldResult(name = "lect_anterior", column = "lect_anterior"),        
        @FieldResult(name = "tipo_critica", column = "tipo_critica"),
        @FieldResult(name = "observacion", column = "observacion"),
        @FieldResult(name = "lecturaNueva", column = "var_lect_neo"),
        @FieldResult(name = "fechaLectura", column = "fecha_lectura")
    })})
public class me_TableBeanBinding_EmitirCriticasPadronLecturas implements Serializable{

    public me_TableBeanBinding_EmitirCriticasPadronLecturas() {
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public long getHist_lectura() {
        return hist_lectura;
    }

    public void setHist_lectura(long hist_lectura) {
        this.hist_lectura = hist_lectura;
    }

    public String getId_medidor() {
        return id_medidor;
    }

    public void setId_medidor(String id_medidor) {
        this.id_medidor = id_medidor;
    }

    public Integer getLect_anterior() {
        return lect_anterior;
    }

    public void setLect_anterior(Integer lect_anterior) {
        this.lect_anterior = lect_anterior;
    }

    public Integer getLectura() {
        return lectura;
    }

    public void setLectura(Integer lectura) {
        this.lectura = lectura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }  

    public Integer getRuta() {
        return ruta;
    }

    public void setRuta(Integer ruta) {
        this.ruta = ruta;
    }

    public Integer getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(Integer secuencia) {
        this.secuencia = secuencia;
    }

    public String getTipo_critica() {
        return tipo_critica;
    }

    public void setTipo_critica(String tipo_critica) {
        this.tipo_critica = tipo_critica;
    }

    public String getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(String fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public String getLecturaNueva() {
        return lecturaNueva;
    }

    public void setLecturaNueva(String lecturaNueva) {
        this.lecturaNueva = lecturaNueva;
    }
    
    @Id
    private long hist_lectura;
    private Integer ruta;
    private Integer secuencia;
    private long num_inscripcion;
    private String id_medidor;
    private String cod_catastral;
    private String direccion;
    private String nombre;
    private Integer lectura;
    private Integer lect_anterior;    
    private String tipo_critica;
    private String observacion;
    private String lecturaNueva;
    private String fechaLectura;
}
