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
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author cpulachev8
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "SuministroSaldoFavor.getSuministrosSaldoAFavor",
        query = "select * from sp_rec_obtenersuministrosaplicarsaldoafavor(?, ?);",
        resultSetMapping = "mappingSuministroSaldoFavor"),
    @NamedNativeQuery(name = "SuministroSaldoFavor.getSuministrosSaldoAFavorPorSuministro",
        query = "select * from sp_rec_obtenersuministrosaplicarsaldoafavor_suministro(?);",
        resultSetMapping = "mappingSuministroSaldoFavor")
})
@SqlResultSetMapping(name = "mappingSuministroSaldoFavor", entities = {
    @EntityResult(entityClass = SuministroSaldoFavor.class, fields = {
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "nombreTitular", column = "nombre_titular"),
        @FieldResult(name = "tPendiente", column = "t_pendiente"),
        @FieldResult(name = "tRebajas", column = "t_rebajas"),
        @FieldResult(name = "saldoFavor", column = "saldo_favor"),
        @FieldResult(name = "idProvincia", column = "id_provincia"),
        @FieldResult(name = "idDistrito", column = "id_distrito"),
        @FieldResult(name = "descProvincia", column = "desc_provincia"),
        @FieldResult(name = "descDistrito", column = "desc_distrito")
    })})
public class SuministroSaldoFavor implements Serializable {
    
    @Id
    private Long numInscripcion;
    private String nombreTitular;
    private BigDecimal tPendiente;
    private BigDecimal tRebajas;
    private BigDecimal saldoFavor;
    private Integer idProvincia;
    private Integer idDistrito;
    private String descProvincia;
    private String descDistrito;

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public BigDecimal gettPendiente() {
        return tPendiente;
    }

    public void settPendiente(BigDecimal tPendiente) {
        this.tPendiente = tPendiente;
    }

    public BigDecimal gettRebajas() {
        return tRebajas;
    }

    public void settRebajas(BigDecimal tRebajas) {
        this.tRebajas = tRebajas;
    }

    public BigDecimal getSaldoFavor() {
        return saldoFavor;
    }

    public void setSaldoFavor(BigDecimal saldoFavor) {
        this.saldoFavor = saldoFavor;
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
    
}
