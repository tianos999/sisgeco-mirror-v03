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
@NamedNativeQuery(name = "me_TableBeanBinding_Previo_Reaperturas.getPrevioReaperturas",
        query = "select * from sp_cob_obtener_reaperturas_pendientes(?,?,?,?,?);",
        resultSetMapping = "mappingme_TableBeanBinding_Previo_Reaperturas")
@SqlResultSetMapping(name = "mappingme_TableBeanBinding_Previo_Reaperturas", entities = {
	    @EntityResult(entityClass = me_TableBeanBinding_Previo_Reaperturas.class, fields = {
                @FieldResult(name = "numInscripcion", column = "v_num_inscripcion"),
                @FieldResult(name = "codCatastral", column = "v_cod_catastral"),
                @FieldResult(name = "nombreCliente", column = "v_nombre_usuario"),
                @FieldResult(name = "direccion", column = "v_direccion_predio")
            }) })
public class me_TableBeanBinding_Previo_Reaperturas implements Serializable{
    @Id
    private Long numInscripcion;
    private String codCatastral;
    private String nombreCliente;
    private String direccion;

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
    
}
