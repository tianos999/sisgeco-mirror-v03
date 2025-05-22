/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author martin
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos1.bajarDatos",
    query = "select * from a_cmop_baja_recibos_datos1_sector(?,?,?,?,?,?) offset ? limit ?;",
    resultSetMapping = "mapping_ReciboDatos1"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos1.bajarDatosDirecto",
    query = "select * from a_cmop_baja_recibos_datos1_sector(?,?,?,?,?,?);",
    resultSetMapping = "mapping_ReciboDatos1"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos1.bajarDatosPeriodoSuministro",
    query = "select * from a_cmop_baja_recibos_periodo_suministros_datos1(?,?,?) offset ? limit ?;",
    resultSetMapping = "mapping_ReciboDatos1"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos1.bajarDatosPeriodoSuministroEspecial",
    query = "select * from a_cmop_baja_recibos_especial_suministros_datos1(?,?,?) offset ? limit ?;",
    resultSetMapping = "mapping_ReciboDatos1")
})
@SqlResultSetMapping(name = "mapping_ReciboDatos1", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibos_Datos1.class, fields = {
        @FieldResult(name = "idCorrRecfac", column = "id_corr_recfac"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "idOrigenConsumoT", column = "id_origen_consumo_t"),
        @FieldResult(name = "consumoAgua", column = "consumo_agua"),
        @FieldResult(name = "consumoDesague", column = "consumo_desague"),
        @FieldResult(name = "lecturaAnterior", column = "lectura_anterior"),
        @FieldResult(name = "lecturaActual", column = "lectura_actual"),
        @FieldResult(name = "idMedidor", column = "id_medidor"),
        @FieldResult(name = "fechaLectura", column = "fecha_lectura"),
        @FieldResult(name = "fechaLecturaAnterior", column = "fecha_lectura_anterior")})})
public class fac_TableBeanBinding_Baja_Recibos_Datos1 implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "id_corr_recfac")
    private BigInteger idCorrRecfac;
    @Column(name = "num_inscripcion")
    private BigInteger numInscripcion;
    @Column(name = "id_origen_consumo_t")
    private String idOrigenConsumoT;
    @Column(name = "consumo_agua")
    private Integer consumoAgua;
    @Column(name = "consumo_desague")
    private Integer consumoDesague;
    @Column(name = "lectura_anterior")
    private BigInteger lecturaAnterior;
    @Column(name = "lectura_actual")
    private BigInteger lecturaActual;
    @Column(name = "id_medidor")
    private String idMedidor;
    @Column(name = "fecha_lectura")
    @Temporal(TemporalType.DATE)
    private Date fechaLectura;
    @Column(name = "fecha_lectura_anterior")
    @Temporal(TemporalType.DATE)
    private Date fechaLecturaAnterior;

    public fac_TableBeanBinding_Baja_Recibos_Datos1() {
    }

    public BigInteger getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(BigInteger idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdOrigenConsumoT() {
        return idOrigenConsumoT;
    }

    public void setIdOrigenConsumoT(String idOrigenConsumoT) {
        this.idOrigenConsumoT = idOrigenConsumoT;
    }

    public Integer getConsumoAgua() {
        return consumoAgua;
    }

    public void setConsumoAgua(Integer consumoAgua) {
        this.consumoAgua = consumoAgua;
    }

    public Integer getConsumoDesague() {
        return consumoDesague;
    }

    public void setConsumoDesague(Integer consumoDesague) {
        this.consumoDesague = consumoDesague;
    }

    public BigInteger getLecturaAnterior() {
        return lecturaAnterior;
    }

    public void setLecturaAnterior(BigInteger lecturaAnterior) {
        this.lecturaAnterior = lecturaAnterior;
    }

    public BigInteger getLecturaActual() {
        return lecturaActual;
    }

    public void setLecturaActual(BigInteger lecturaActual) {
        this.lecturaActual = lecturaActual;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public Date getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(Date fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public Date getFechaLecturaAnterior() {
        return fechaLecturaAnterior;
    }

    public void setFechaLecturaAnterior(Date fechaLecturaAnterior) {
        this.fechaLecturaAnterior = fechaLecturaAnterior;
    }
}
