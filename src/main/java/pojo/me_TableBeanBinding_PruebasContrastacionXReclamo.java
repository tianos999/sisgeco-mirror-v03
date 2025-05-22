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

@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_PruebasContrastacionXReclamo.getPruebaContrastacionXReclamo",
query = "select * from sp_cmed_rep_pruebas_contrastacion_aniomes_x_reclamo(?,?,?,?);",
resultSetMapping = "mappingMedicionPruebasContrastacionXReclamo")
@SqlResultSetMapping(name = "mappingMedicionPruebasContrastacionXReclamo", entities = {
    @EntityResult(entityClass = me_TableBeanBinding_PruebasContrastacionXReclamo.class, fields = {
        @FieldResult(name = "numeroRegistro", column = "numero_registro"),
        @FieldResult(name = "provincia", column = "provincia"),
        @FieldResult(name = "distrito", column = "distrito"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "calificacion", column = "calificacion"),
        @FieldResult(name = "fecha", column = "fecha"),
        @FieldResult(name = "estado", column = "estado"),
        @FieldResult(name = "marca", column = "marca"),
        @FieldResult(name = "diametro", column = "diametro"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "idMedidor", column = "id_medidor"),
        @FieldResult(name = "alta", column = "alta"),
        @FieldResult(name = "media", column = "media"),
        @FieldResult(name = "baja", column = "baja"),
        @FieldResult(name = "nomMes", column = "nom_mes"),
        @FieldResult(name = "idTipoResultado", column = "id_tipo_resultado")        
    })})
public class me_TableBeanBinding_PruebasContrastacionXReclamo implements Serializable {

    @Id
    private Long numeroRegistro;
    private String provincia;
    private String distrito;
    private String nombre;
    private String direccion;
    private String calificacion;
    private String fecha;
    private String estado;
    private String marca;
    private String diametro;
    private Long numInscripcion;
    private String idMedidor;
    private Double alta;
    private Double media;
    private Double baja;
    private String nomMes;
    private String idTipoResultado;

    public me_TableBeanBinding_PruebasContrastacionXReclamo() {
    }

    public me_TableBeanBinding_PruebasContrastacionXReclamo(Long numeroRegistro, String provincia, String distrito, String nombre, String direccion, String calificacion, String fecha, String estado, String marca, String diametro, Long numInscripcion, String idMedidor, Double alta, Double media, Double baja, String nomMes, String idTipoResultado) {
        this.numeroRegistro = numeroRegistro;
        this.provincia = provincia;
        this.distrito = distrito;
        this.nombre = nombre;
        this.direccion = direccion;
        this.calificacion = calificacion;
        this.fecha = fecha;
        this.estado = estado;
        this.marca = marca;
        this.diametro = diametro;
        this.numInscripcion = numInscripcion;
        this.idMedidor = idMedidor;
        this.alta = alta;
        this.media = media;
        this.baja = baja;
        this.nomMes = nomMes;
        this.idTipoResultado = idTipoResultado;
    }
    
    public Double getAlta() {
        return alta;
    }

    public void setAlta(Double alta) {
        this.alta = alta;
    }

    public Double getBaja() {
        return baja;
    }

    public void setBaja(Double baja) {
        this.baja = baja;
    }

    public String getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(String calificacion) {
        this.calificacion = calificacion;
    }

    public String getDiametro() {
        return diametro;
    }

    public void setDiametro(String diametro) {
        this.diametro = diametro;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdTipoResultado() {
        return idTipoResultado;
    }

    public void setIdTipoResultado(String idTipoResultado) {
        this.idTipoResultado = idTipoResultado;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Double getMedia() {
        return media;
    }

    public void setMedia(Double media) {
        this.media = media;
    }

    public String getNomMes() {
        return nomMes;
    }

    public void setNomMes(String nomMes) {
        this.nomMes = nomMes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public Long getNumeroRegistro() {
        return numeroRegistro;
    }

    public void setNumeroRegistro(Long numeroRegistro) {
        this.numeroRegistro = numeroRegistro;
    }
        
    @Override
    public String toString() {
        return "me_TableBeanBinding_PruebaContrastacionXReclamo{" + "provincia=" + provincia + ", distrito=" + distrito + ", nombre=" + nombre + ", direccion=" + direccion + ", calificacion=" + calificacion + ", fecha=" + fecha + ", estado=" + estado + ", marca=" + marca + ", diametro=" + diametro + ", numInscripcion=" + numInscripcion + ", idMedidor=" + idMedidor + ", alta=" + alta + ", media=" + media + ", baja=" + baja + ", nomMes=" + nomMes + ", idTipoResultado=" + idTipoResultado + '}';
    }        
    
}
