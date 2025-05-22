/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigInteger;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author martin
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos3.bajarDatos",
    query = "select * from a_cmop_baja_recibos_datos3_sector(?,?,?,?,?,?) offset ? limit ?;",
    resultSetMapping = "mapping_ReciboDatos3"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos3.bajarDatosDirecto",
    query = "select * from a_cmop_baja_recibos_datos3_sector(?,?,?,?,?,?);",
    resultSetMapping = "mapping_ReciboDatos3"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos3.bajarDatosPeriodoSuministro",
    query = "select * from a_cmop_baja_recibos_periodo_suministros_datos3(?,?,?) offset ? limit ?;",
    resultSetMapping = "mapping_ReciboDatos3"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos3.bajarDatosPeriodoSuministroEspecial",
    query = "select * from a_cmop_baja_recibos_especial_suministros_datos3(?,?,?) offset ? limit ?;",
    resultSetMapping = "mapping_ReciboDatos3")
})
@SqlResultSetMapping(name = "mapping_ReciboDatos3", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibos_Datos3.class, fields = {
        @FieldResult( name = "id.idPeriodoAnio", column = "id_periodo_anio"),
        @FieldResult( name = "id.idPeriodoMes", column = "id_periodo_mes"),
        @FieldResult( name = "id.numInscripcion", column = "num_inscripcion"),
        @FieldResult( name = "total", column = "total")})})
public class fac_TableBeanBinding_Baja_Recibos_Datos3 implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    private fac_TableBeanBinding_Baja_Recibos_Datos3PK id;
    @Column(name = "total")
    private BigInteger total;

    public fac_TableBeanBinding_Baja_Recibos_Datos3() {
    }

    public void setId(fac_TableBeanBinding_Baja_Recibos_Datos3PK id) {
        this.id = id;
    }

    public fac_TableBeanBinding_Baja_Recibos_Datos3PK getId() {
        return id;
    }

    public void setTotal(BigInteger total) {
        this.total = total;
    }

    public BigInteger getTotal() {
        return total;
    }
}