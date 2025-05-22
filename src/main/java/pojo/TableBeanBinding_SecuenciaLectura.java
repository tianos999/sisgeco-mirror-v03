/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_SecuenciaLectura.getListaSecuenciaLectura",
query = "select * from f_getSecuenciaLecturas(?);",
resultSetMapping = "mappingTableBeanBinding_SecuenciaLectura")
@SqlResultSetMapping(name = "mappingTableBeanBinding_SecuenciaLectura", entities = {
    @EntityResult(entityClass = TableBeanBinding_SecuenciaLectura.class, fields = {
//        @FieldResult(name = "numSecLectura", column = "num_sec_lectura"),
//        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
//        @FieldResult(name = "secuencia", column = "descripcion"),
//        @FieldResult(name = "descProvincia", column = "desc_provincia"),
//        @FieldResult(name = "descDistrito", column = "desc_distrito"),
        @FieldResult(name = "codCatastral", column = "cod_catastral"),
        @FieldResult(name = "pkTableBeanBindingSecuencia_lectura.numSecLectura", column = "num_sec_lectura"),
        @FieldResult(name = "pkTableBeanBindingSecuencia_lectura.numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "habilitado", column = "habilitada")
    })})
public class TableBeanBinding_SecuenciaLectura implements Serializable {

//    @Id
//    private Integer numSecLectura;
//    private long numInscripcion;
//    private String secuencia;
//    private String descProvincia;
//    private String descDistrito;

    @EmbeddedId
    TableBeanBinding_SecuenciaLecturaPK pkTableBeanBindingSecuencia_lectura;
    private String codCatastral;
    private boolean habilitado;

    public TableBeanBinding_SecuenciaLectura() {
    }

//    public String getSecuencia() {
//        return secuencia;
//    }
//
//    public void setSecuencia(String secuencia) {
//        this.secuencia = secuencia;
//    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    //    public long getNumInscripcion() {
    //        return numInscripcion;
    //    }
    //
    //    public void setNumInscripcion(long numInscripcion) {
    //        this.numInscripcion = numInscripcion;
    //    }
    //
    //    public Integer getNumSecLectura() {
    //        return numSecLectura;
    //    }
    //
    //    public void setNumSecLectura(Integer numSecLectura) {
    //        this.numSecLectura = numSecLectura;
    //    }
    public TableBeanBinding_SecuenciaLecturaPK getPkTableBeanBindingSecuencia_lectura() {
        return pkTableBeanBindingSecuencia_lectura;
    }

    public void setPkTableBeanBindingSecuencia_lectura(TableBeanBinding_SecuenciaLecturaPK pkTableBeanBindingSecuencia_lectura) {
        this.pkTableBeanBindingSecuencia_lectura = pkTableBeanBindingSecuencia_lectura;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }
    
}
