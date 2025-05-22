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
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
/**
 *
 * @author jacosta
 */
@Entity
@NamedNativeQueries({
@NamedNativeQuery(name = "TableBeanBinding_SuministroMensajesReciboFacturacion.getReciboNumInscripcion",
        query = "select * from sp_fac_findrecibonuminscripcion( ?,?,?);",
        resultSetMapping = "mapping_SumiMsjReciboFacturacion"),
@NamedNativeQuery(name = "TableBeanBinding_SuministroMensajesReciboFacturacion.getReciboCodCatastral",
        query = "select * from sp_fac_findrecibocodcatastral( ?,?,?,?,?,?,?,?,?,?);",
        resultSetMapping = "mapping_SumiMsjReciboFacturacion"),
@NamedNativeQuery(name = "TableBeanBinding_SuministroMensajesReciboFacturacion.getReciboRangoCodCatastral",
        query = "select * from sp_fac_findreciborangocodcatastral( ?,?,?,?,?,?,?,?,?,?,?,?);",
        resultSetMapping = "mapping_SumiMsjReciboFacturacion"),
@NamedNativeQuery(name = "TableBeanBinding_SuministroMensajesReciboFacturacion.getReciboZona",
        query = "select * from sp_fac_findreciboZona( ?,?,?,?,?,?,?);",
        resultSetMapping = "mapping_SumiMsjReciboFacturacion")
})
@SqlResultSetMapping(name = "mapping_SumiMsjReciboFacturacion", entities = {
	    @EntityResult(entityClass = TableBeanBinding_SuministroMensajesReciboFacturacion.class, fields = {
	        @FieldResult(name = "numInscripcion", column = "num_inscrip"),
	        @FieldResult(name = "nombreUsuario", column = "nom_usuario"),
	        @FieldResult(name = "numRecibo", column = "num_recibo"),
                @FieldResult(name = "importeTotalRecibo", column = "total_recibo"),
                @FieldResult(name = "msjBasico", column = "msn_basico"),
                @FieldResult(name = "msjAviso", column = "msn_aviso"),
                @FieldResult(name = "msjEspecial", column = "msn_especial"),
                @FieldResult(name = "msjDirigido", column = "msn_dirigido"),
                @FieldResult(name = "idCorrRecibo", column = "id_corr_recibo")
            }) })
public class TableBeanBinding_SuministroMensajesReciboFacturacion implements Serializable{
    
    @Id
    private Long numInscripcion;
    private String nombreUsuario;
    private String numRecibo;
    private Double importeTotalRecibo;
    private String msjBasico;
    private String msjAviso;
    private String msjEspecial;
    private String msjDirigido;
    private Long idCorrRecibo;

    public TableBeanBinding_SuministroMensajesReciboFacturacion() {
    }

    public Double getImporteTotalRecibo() {
        return importeTotalRecibo;
    }

    public void setImporteTotalRecibo(Double importeTotalRecibo) {
        this.importeTotalRecibo = importeTotalRecibo;
    }

    public String getMsjAviso() {
        return msjAviso;
    }

    public void setMsjAviso(String msjAviso) {
        this.msjAviso = msjAviso;
    }

    public String getMsjBasico() {
        return msjBasico;
    }

    public void setMsjBasico(String msjBasico) {
        this.msjBasico = msjBasico;
    }

    public String getMsjDirigido() {
        return msjDirigido;
    }

    public void setMsjDirigido(String msjDirigido) {
        this.msjDirigido = msjDirigido;
    }

    public String getMsjEspecial() {
        return msjEspecial;
    }

    public void setMsjEspecial(String msjEspecial) {
        this.msjEspecial = msjEspecial;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNumRecibo() {
        return numRecibo;
    }

    public void setNumRecibo(String numRecibo) {
        this.numRecibo = numRecibo;
    }

    public Long getIdCorrRecibo() {
        return idCorrRecibo;
    }

    public void setIdCorrRecibo(Long idCorrRecibo) {
        this.idCorrRecibo = idCorrRecibo;
    }        
}
