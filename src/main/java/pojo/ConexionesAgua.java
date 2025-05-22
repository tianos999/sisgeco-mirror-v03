/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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

/**
 *
 * @author Luis Gabriel
 */
@Entity
@NamedNativeQuery(name = "ConexionesAgua.getDatosConexionesAgua",
        query = "select * from sp_cat_conexiones_agua_desague(?);",
        resultSetMapping = "mappingConexionesAgua")
@SqlResultSetMapping(name = "mappingConexionesAgua", entities = {
    @EntityResult(entityClass = ConexionesAgua.class, fields = {
        @FieldResult(name = "id", column = "id"),
        @FieldResult(name = "idProvincia", column = "id_provincia"),
        @FieldResult(name = "idDistrito", column = "id_distrito"),
        @FieldResult(name = "descProvincia", column = "provincia"),
        @FieldResult(name = "descDistrito", column = "distrito"),
        @FieldResult(name = "activas", column = "activas"),
        @FieldResult(name = "inactivas", column = "inactivas"),
        @FieldResult(name = "total", column = "total"),
        @FieldResult(name = "porcActivas", column = "porc_activas"),
        @FieldResult(name = "porcInactivas", column = "porc_inactivas")
    })})
public class ConexionesAgua implements Serializable {

    @Id
    private Long id;
    private Integer idProvincia;
    private Integer idDistrito;
    private String descProvincia;
    private String descDistrito;
    private Long activas;
    private Long inactivas;
    private Long total;
    private BigDecimal porcActivas;
    private BigDecimal porcInactivas;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public Long getActivas() {
        return activas;
    }

    public void setActivas(Long activas) {
        this.activas = activas;
    }

    public Long getInactivas() {
        return inactivas;
    }

    public void setInactivas(Long inactivas) {
        this.inactivas = inactivas;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public BigDecimal getPorcActivas() {
        return porcActivas;
    }

    public void setPorcActivas(BigDecimal porcActivas) {
        this.porcActivas = porcActivas;
    }

    public BigDecimal getPorcInactivas() {
        return porcInactivas;
    }

    public void setPorcInactivas(BigDecimal porcInactivas) {
        this.porcInactivas = porcInactivas;
    }

}
