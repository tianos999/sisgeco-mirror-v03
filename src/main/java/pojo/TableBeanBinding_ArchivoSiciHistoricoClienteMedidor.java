/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;
import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_ArchivoSiciHistoricoClienteMedidor.getArchiSiciClienteMedidor",
        query = "select * from sp_cmed_generararchivosicihistoricoclientemedidor( ?,?);",
        resultSetMapping = "mapping8")
@SqlResultSetMapping(name = "mapping8", entities = {
	    @EntityResult(entityClass = TableBeanBinding_ArchivoSiciHistoricoClienteMedidor.class, fields = {
	        @FieldResult(name = "numIncri", column = "numinscrip"),
	        @FieldResult(name = "codMedi", column = "idmedidor"),
	        @FieldResult(name = "idDiametro", column = "id_diametro"),
                @FieldResult(name = "fechaInsta", column = "fecha_instalacion"),
                @FieldResult(name = "lectuIni", column = "lect_inicial"),
                @FieldResult(name = "capacidad", column = "id_capacidad_medidor")
            }) })
public class TableBeanBinding_ArchivoSiciHistoricoClienteMedidor implements Serializable{

    public TableBeanBinding_ArchivoSiciHistoricoClienteMedidor() {
    }

    
    public TableBeanBinding_ArchivoSiciHistoricoClienteMedidor(Integer numIncri, String codMedi, String idDiametro, String fechaInsta, Integer lectuIni, String capacidad) {
        this.numIncri = numIncri;
        this.codMedi = codMedi;
        this.idDiametro = idDiametro;
        this.fechaInsta = fechaInsta;
        this.lectuIni = lectuIni;
        this.capacidad = capacidad;
    }
    
    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    public String getCodMedi() {
        return codMedi;
    }

    public void setCodMedi(String codMedi) {
        this.codMedi = codMedi;
    }

    public String getIdDiametro() {
        return idDiametro;
    }

    public void setIdDiametro(String idDiametro) {
        this.idDiametro = idDiametro;
    }

    public Integer getLectuIni() {
        return lectuIni;
    }

    public void setLectuIni(Integer lectuIni) {
        this.lectuIni = lectuIni;
    }

    public Integer getNumIncri() {
        return numIncri;
    }

    public void setNumIncri(Integer numIncri) {
        this.numIncri = numIncri;
    }

    public String getFechaInsta() {
        return fechaInsta;
    }

    public void setFechaInsta(String fechaInsta) {
        this.fechaInsta = fechaInsta;
    }
    
    
    @Id
    @GeneratedValue
    private Integer numIncri;
    private String codMedi;
    private String idDiametro;
    private String fechaInsta;
    private Integer lectuIni;
    private String capacidad;

}
