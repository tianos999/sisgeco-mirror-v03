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
 * @author USUARIO
 */

@Entity
@NamedNativeQuery(name = "ca_TableBeanBinding_SuminUsuario.getSuminUsu",
        query = "select * from sp_ca_buscar_Sumin_usuarios(?)",
        resultSetMapping = "mappingCatastro_SUminUsuar")
@SqlResultSetMapping(name = "mappingCatastro_SUminUsuar", entities = {
	    @EntityResult(entityClass = ca_TableBeanBinding_SuminUsuario.class, fields = {
	        @FieldResult(name = "numAuto", column = "num_usu"),
                @FieldResult(name = "tipoDocu", column = "tipo_docu"),
                @FieldResult(name = "idCliente", column = "id_cliente"),
                @FieldResult(name = "fecha_subida", column = "direccion"),
                @FieldResult(name = "descTipoResponsable", column = "tipo_reponsable")
                
                
            }) })
public class ca_TableBeanBinding_SuminUsuario implements Serializable {

    @Id
    private String numAuto;
    private String tipoDocu;
    private String idCliente;
    private String fecha_subida;
    private String descTipoResponsable;

    public ca_TableBeanBinding_SuminUsuario() {
    }

    public ca_TableBeanBinding_SuminUsuario(String numAuto, String tipoDocu, String idCliente, String fecha_subida, String descTipoResponsable) {
        this.numAuto = numAuto;
        this.tipoDocu = tipoDocu;
        this.idCliente = idCliente;
        this.fecha_subida = fecha_subida;
        this.descTipoResponsable = descTipoResponsable;
    }

    public String getDescTipoResponsable() {
        return descTipoResponsable;
    }

    public void setDescTipoResponsable(String descTipoResponsable) {
        this.descTipoResponsable = descTipoResponsable;
    }

    public String getFecha_subida() {
        return fecha_subida;
    }

    public void setFecha_subida(String fecha_subida) {
        this.fecha_subida = fecha_subida;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNumAuto() {
        return numAuto;
    }

    public void setNumAuto(String numAuto) {
        this.numAuto = numAuto;
    }

    public String getTipoDocu() {
        return tipoDocu;
    }

    public void setTipoDocu(String tipoDocu) {
        this.tipoDocu = tipoDocu;
    }

    

}
