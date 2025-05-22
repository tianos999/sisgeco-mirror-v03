/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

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
@NamedNativeQuery(name = "TableBeanBinding_SecuenciaReparto.getListaSecuenciaReparto",
query = "select * from f_getsecuenciareparto(?);",
resultSetMapping = "mappingTableBeanBinding_SecuenciaReparto")
@SqlResultSetMapping(name = "mappingTableBeanBinding_SecuenciaReparto", entities = {
    @EntityResult(entityClass = TableBeanBinding_SecuenciaReparto.class, fields = {
        @FieldResult(name = "pkTableBeanBindingSecuencia_reparto.numSecReparto", column = "num_sec_reparto"),
        @FieldResult(name = "pkTableBeanBindingSecuencia_reparto.numInscripcion", column = "num_inscripcion"),
//        @FieldResult(name = "secuencia", column = "descripcion"),
//        @FieldResult(name = "descProvincia", column = "desc_provincia"),
//        @FieldResult(name = "descDistrito", column = "desc_distrito"),
        @FieldResult(name = "codCatastral", column = "cod_catastral"),
        @FieldResult(name = "habilitado", column = "habilitada")
    })})
public class TableBeanBinding_SecuenciaReparto implements Serializable {

//    @Id
//    private Integer numSecReparto;
//    private long numInscripcion;
    @EmbeddedId
    TableBeanBinding_SecuenciaRepartoPK pkTableBeanBindingSecuencia_reparto;
    private String codCatastral;
    private boolean habilitado;

    public TableBeanBinding_SecuenciaReparto() {
    }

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
    //    public Integer getNumSecReparto() {
    //        return numSecReparto;
    //    }
    //
    //    public void setNumSecReparto(Integer numSecReparto) {
    //        this.numSecReparto = numSecReparto;
    //    }
    public TableBeanBinding_SecuenciaRepartoPK getPkTableBeanBindingSecuencia_reparto() {
        return pkTableBeanBindingSecuencia_reparto;
    }

    public void setPkTableBeanBindingSecuencia_reparto(TableBeanBinding_SecuenciaRepartoPK pkTableBeanBindingSecuencia_reparto) {
        this.pkTableBeanBindingSecuencia_reparto = pkTableBeanBindingSecuencia_reparto;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }
    
}
