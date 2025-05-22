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
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "ca_TableBeanBinding_SuministroPorPredio.getSuministroXPredio",
query = "select * from sp_ca_buscarsuministroporpredio(?)",
resultSetMapping = "mappingGetSuministroXPredio")
@SqlResultSetMapping(name = "mappingGetSuministroXPredio", entities = {
    @EntityResult(entityClass = ca_TableBinding_SuministroPorPredio.class, fields = {
        @FieldResult(name = "numInscripcion", column = "numero_inscripcion"),
        @FieldResult(name = "titularSuministro", column = "titular_suministro"),
        @FieldResult(name = "estadoSuministro", column = "estado_suministro"),
        @FieldResult(name = "idsuministro", column = "suministro"),
        @FieldResult(name = "idservicio", column = "servicio"),
        @FieldResult(name = "deuda", column = "deuda"),
        @FieldResult(name = "diametroConagua", column = "diametro_conagua"),
        @FieldResult(name = "diametroCodesa", column = "diametro_codesa"),
        @FieldResult(name = "situacionConagua", column = "situacion_conagua"),
        @FieldResult(name = "situacionCodesa", column = "situacion_codesa")
    })})
public class ca_TableBinding_SuministroPorPredio implements Serializable {

    @Id
    private long numInscripcion;
    private String titularSuministro;
    private boolean estadoSuministro;
    private String idsuministro;
    private String idservicio;
    private BigDecimal deuda;
    private String diametroConagua;
    private String diametroCodesa;
    private String situacionConagua;
    private String situacionCodesa;

    public ca_TableBinding_SuministroPorPredio(long numInscripcion, String titularSuministro, boolean estadoSuministro, String idsuministro, String idservicio, BigDecimal deuda, String diametroConagua, String diametroCodesa, String situacionConagua, String situacionCodesa) {
        this.numInscripcion = numInscripcion;
        this.titularSuministro = titularSuministro;
        this.estadoSuministro = estadoSuministro;
        this.idsuministro = idsuministro;
        this.idservicio = idservicio;
        this.deuda = deuda;
        this.diametroConagua = diametroConagua;
        this.diametroCodesa = diametroCodesa;
        this.situacionConagua = situacionConagua;
        this.situacionCodesa = situacionCodesa;
    }

    

    public ca_TableBinding_SuministroPorPredio() {
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getDeuda() {
        return deuda;
    }

    public void setDeuda(BigDecimal deuda) {
        this.deuda = deuda;
    }

    public String getIdservicio() {
        return idservicio;
    }

    public void setIdservicio(String idservicio) {
        this.idservicio = idservicio;
    }

    public String getIdsuministro() {
        return idsuministro;
    }

    public void setIdsuministro(String idsuministro) {
        this.idsuministro = idsuministro;
    }

    public String getTitularSuministro() {
        return titularSuministro;
    }

    public void setTitularSuministro(String titularSuministro) {
        this.titularSuministro = titularSuministro;
    }

    public void setEstadoSuministro(boolean estadoSuministro) {
        this.estadoSuministro = estadoSuministro;
    }

    public boolean getEstadoSuministro() {
        return estadoSuministro;
    }

    public String getDiametroCodesa() {
        return diametroCodesa;
    }

    public void setDiametroCodesa(String diametroCodesa) {
        this.diametroCodesa = diametroCodesa;
    }

    public String getDiametroConagua() {
        return diametroConagua;
    }

    public void setDiametroConagua(String diametroConagua) {
        this.diametroConagua = diametroConagua;
    }

    public String getSituacionCodesa() {
        return situacionCodesa;
    }

    public void setSituacionCodesa(String situacionCodesa) {
        this.situacionCodesa = situacionCodesa;
    }

    public String getSituacionConagua() {
        return situacionConagua;
    }

    public void setSituacionConagua(String situacionConagua) {
        this.situacionConagua = situacionConagua;
    }
    
}
