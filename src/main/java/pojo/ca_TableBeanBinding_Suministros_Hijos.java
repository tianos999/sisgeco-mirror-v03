/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Transient;
import to.TO_ObjetoTipo;

/**
 *
 * @author USUARIO
 */
@Entity
@NamedNativeQuery(name = "ca_TableBeanBinding_Suministros_Hijos.getSuministros_Hijos",
query = "select * from sp_ca_buscarsuministros_hijos(?);",
resultSetMapping = "mappingCatastro_Suministros_Hijos")
@SqlResultSetMapping(name = "mappingCatastro_Suministros_Hijos", entities = {
    @EntityResult(entityClass = ca_TableBeanBinding_Suministros_Hijos.class, fields = {
        @FieldResult(name = "num_inscrip", column = "num_inscrip"),
        @FieldResult(name = "tipo_suministro", column = "tipo_suministro"),
        @FieldResult(name = "nombre_cli", column = "nombre_cli"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "cod_catastral", column = "cod_catastral"),
        @FieldResult(name = "desc_tipo_suministro", column = "desc_tipo_suministro"),
        @FieldResult(name = "categoria_suministro", column = "categoria_suministro")
    })})
public class ca_TableBeanBinding_Suministros_Hijos implements Serializable {

    @Id
    private Long num_inscrip;
    private String tipo_suministro;
    private String nombre_cli;
    private String direccion;
    private String cod_catastral;
    private String desc_tipo_suministro;
    private String categoria_suministro;
    @Transient
    private List<TO_ObjetoTipo> list_categorias;
        
    public ca_TableBeanBinding_Suministros_Hijos(long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public ca_TableBeanBinding_Suministros_Hijos(long num_inscrip, String tipo_suministro, String nombre_cli, String direccion, String cod_catastral) {
        this.num_inscrip = num_inscrip;
        this.tipo_suministro = tipo_suministro;
        this.nombre_cli = nombre_cli;
        this.direccion = direccion;
        this.cod_catastral = cod_catastral;
    }

    public ca_TableBeanBinding_Suministros_Hijos() {
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombre_cli() {
        return nombre_cli;
    }

    public void setNombre_cli(String nombre_cli) {
        this.nombre_cli = nombre_cli;
    }

    public long getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public String getTipo_suministro() {
        return tipo_suministro;
    }

    public void setTipo_suministro(String tipo_suministro) {
        this.tipo_suministro = tipo_suministro;
    }

    public List<TO_ObjetoTipo> getList_categorias() {
        return list_categorias;
    }

    public void setList_categorias(List<TO_ObjetoTipo> list_categorias) {
        this.list_categorias = list_categorias;
    }

    public String getDesc_tipo_suministro() {
        return desc_tipo_suministro;
    }

    public void setDesc_tipo_suministro(String desc_tipo_suministro) {
        this.desc_tipo_suministro = desc_tipo_suministro;
    }

    public String getCategoria_suministro() {
        return categoria_suministro;
    }

    public void setCategoria_suministro(String categoria_suministro) {
        this.categoria_suministro = categoria_suministro;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (num_inscrip != null ? num_inscrip.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ca_TableBeanBinding_Suministros_Hijos)) {
            return false;
        }
        ca_TableBeanBinding_Suministros_Hijos other = (ca_TableBeanBinding_Suministros_Hijos) object;
        if ((this.num_inscrip == null && other.num_inscrip != null) || (this.num_inscrip != null && !this.num_inscrip.equals(other.num_inscrip))) {
            return false;
        }
        return true;
    }
}
