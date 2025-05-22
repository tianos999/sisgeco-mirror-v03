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
 * @author jacostap
 */
@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_EmitirMuestreo.getEmitirMuestreo",
        query = "select * from sp_cas_emitir_muestreo_reparto_recibos_muestreo(?);",
        resultSetMapping = "mappingMe_TableBeanBinding_EmitirMuestreo")
@SqlResultSetMapping(name = "mappingMe_TableBeanBinding_EmitirMuestreo", entities = {
	    @EntityResult(entityClass = me_TableBeanBinding_EmitirMuestreo.class, fields = {
	        @FieldResult(name = "idCorTbMuestreoMuestra", column = "v_id_corr_tb_muestreo_muestra"),
                @FieldResult(name = "idMuestreo", column = "v_id_muestreo"),
                @FieldResult(name = "numInscripcion", column = "v_num_inscripcion"),
                @FieldResult(name = "codCatastral", column = "v_cod_catastral"),
                @FieldResult(name = "nombreCliente", column = "v_nombre_cliente"),
                @FieldResult(name = "direccion", column = "v_direccion"),
                @FieldResult(name = "idMedidor", column = "v_id_medidor"),
                @FieldResult(name = "idTipoMuestreo", column = "v_id_tipo_muestreo_t"),
                @FieldResult(name = "idResultadoMuestraLlenar", column = "v_resultado_muestra_llenar_t")
            }) })
public class me_TableBeanBinding_EmitirMuestreo implements Serializable{
    @Id
    private Long idCorTbMuestreoMuestra;
    private Long idMuestreo;
    private Long numInscripcion;
    private String codCatastral;
    private String nombreCliente;
    private String direccion;
    private String idMedidor;
    private String idTipoMuestreo;
    private String idResultadoMuestraLlenar;
    public Long getIdCorTbMuestreoMuestra() {
        return idCorTbMuestreoMuestra;
    }

    public void setIdCorTbMuestreoMuestra(Long idCorTbMuestreoMuestra) {
        this.idCorTbMuestreoMuestra = idCorTbMuestreoMuestra;
    }

    public Long getIdMuestreo() {
        return idMuestreo;
    }

    public void setIdMuestreo(Long idMuestreo) {
        this.idMuestreo = idMuestreo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdTipoMuestreo() {
        return idTipoMuestreo;
    }

    public void setIdTipoMuestreo(String idTipoMuestreo) {
        this.idTipoMuestreo = idTipoMuestreo;
    }

    public String getIdResultadoMuestraLlenar() {
        return idResultadoMuestraLlenar;
    }

    public void setIdResultadoMuestraLlenar(String idResultadoMuestraLlenar) {
        this.idResultadoMuestraLlenar = idResultadoMuestraLlenar;
    }
    
}
