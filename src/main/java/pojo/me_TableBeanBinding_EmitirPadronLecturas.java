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
@NamedNativeQuery(name = "me_TableBeanBinding_EmitirPadronLecturas.getEmisionPadronLecturas",
query = "select * from sp_me_getEmisionPadronLecturas(?,?,?,?,?,?,?);",
resultSetMapping = "mappingMedicionEmitirPadronLecturas")
@SqlResultSetMapping(name = "mappingMedicionEmitirPadronLecturas", entities = {
    @EntityResult(entityClass = me_TableBeanBinding_EmitirPadronLecturas.class, fields = {
        @FieldResult(name = "idHistorico", column = "idHistorico"),
        @FieldResult(name = "numInscripcion", column = "numInscripcion"),
        @FieldResult(name = "direSuministro", column = "direSuministro"),
        @FieldResult(name = "nombreCliente", column = "nombreCliente"),
        @FieldResult(name = "codCatastral", column = "codCatastral"),
        @FieldResult(name = "categoria", column = "categoria"),
        @FieldResult(name = "idMedidor", column = "idMedidor"),
        @FieldResult(name = "idSector", column = "idSector"),
        @FieldResult(name = "nomSector", column = "descSector"),
        @FieldResult(name = "numRuta", column = "numRuta"),
        @FieldResult(name = "nomRuta", column = "descRuta"),
        @FieldResult(name = "lectura", column = "lectura"),
        @FieldResult(name = "lecturaParalela", column = "lecturaParalela"),
        @FieldResult(name = "fechaLectura", column = "fechaLectura"),
        @FieldResult(name = "codLectura", column = "codLectura"),
        @FieldResult(name = "codObservacion", column = "codObservacion"),
        @FieldResult(name = "num_secuencia", column = "num_secuencia")
    })})
public class me_TableBeanBinding_EmitirPadronLecturas implements Serializable {

    @Id
    private long idHistorico;
    private long numInscripcion;
    private String codCatastral;
    private String direSuministro;
    private String nombreCliente;
    private String categoria;
    private String idMedidor;
    private String lectura;
    private String lecturaParalela;
    private String fechaLectura;
    private String codLectura;
    private String codObservacion;
    private Integer idSector;
    private String nomSector;
    private Integer numRuta;
    private String nomRuta;
    private Integer num_secuencia;

    public me_TableBeanBinding_EmitirPadronLecturas() {
    }

    public Integer getNum_secuencia() {
        return num_secuencia;
    }

    public void setNum_secuencia(Integer num_secuencia) {
        this.num_secuencia = num_secuencia;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public Integer getIdSector() {
        return idSector;
    }

    public void setIdSector(Integer idSector) {
        this.idSector = idSector;
    }

    public String getNomRuta() {
        return nomRuta;
    }

    public String getCodLectura() {
        return codLectura;
    }

    public void setCodLectura(String codLectura) {
        this.codLectura = codLectura;
    }

    public void setNomRuta(String nomRuta) {
        this.nomRuta = nomRuta;
    }

    public String getNomSector() {
        return nomSector;
    }

    public void setNomSector(String nomSector) {
        this.nomSector = nomSector;
    }

    public Integer getNumRuta() {
        return numRuta;
    }

    public void setNumRuta(Integer numRuta) {
        this.numRuta = numRuta;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getCodObservacion() {
        return codObservacion;
    }

    public void setCodObservacion(String codObservacion) {
        this.codObservacion = codObservacion;
    }

    public String getDireSuministro() {
        return direSuministro;
    }

    public void setDireSuministro(String direSuministro) {
        this.direSuministro = direSuministro;
    }

    public String getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(String fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public long getIdHistorico() {
        return idHistorico;
    }

    public void setIdHistorico(long idHistorico) {
        this.idHistorico = idHistorico;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getLectura() {
        return lectura;
    }

    public void setLectura(String lectura) {
        this.lectura = lectura;
    }

    public String getLecturaParalela() {
        return lecturaParalela;
    }

    public void setLecturaParalela(String lecturaParalela) {
        this.lecturaParalela = lecturaParalela;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
}
