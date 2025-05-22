/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Caritas_Suministro.bajarCaritasSuministroSector",
    query = "select * from a_cmop_baja_caritas_suministro_sector(?,?,?,?,?,?) offset ? limit ?;",
    resultSetMapping = "mappingCaritasSuministro"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Caritas_Suministro.bajarCaritasSuministroDirecto",
    query = "select * from a_cmop_baja_caritas_suministro_sector(?,?,?,?,?,?);",
    resultSetMapping = "mappingCaritasSuministro"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Caritas_Suministro.bajarCaritasSuministroIndividual",
    query = "select * from a_cmop_baja_caritas_suministro_individual(?,?,?);",
    resultSetMapping = "mappingCaritasSuministro")
})
@SqlResultSetMapping(name = "mappingCaritasSuministro", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_Caritas_Suministro.class, fields = {
        @FieldResult(name = "caritasSuministroPK.numInscripcion", column = "v_num_inscripcion"),
        @FieldResult(name = "caritasSuministroPK.idPeriodoAnio", column = "v_id_periodo_anio"),
        @FieldResult(name = "caritasSuministroPK.idPeriodoMes", column = "v_id_periodo_mes"),
        @FieldResult(name = "idCarita", column = "v_id_carita_t")}
    )}
)
public class fac_TableBeanBinding_Baja_Caritas_Suministro implements Serializable{
    @EmbeddedId
    fac_TableBeanBinding_Baja_Caritas_SuministroPK caritasSuministroPK;
    private String idCarita;

    public fac_TableBeanBinding_Baja_Caritas_Suministro() {
    }

    public fac_TableBeanBinding_Baja_Caritas_SuministroPK getCaritasSuministroPK() {
        return caritasSuministroPK;
    }

    public void setCaritasSuministroPK(fac_TableBeanBinding_Baja_Caritas_SuministroPK caritasSuministroPK) {
        this.caritasSuministroPK = caritasSuministroPK;
    }
    
    public String getIdCarita() {
        return idCarita;
    }

    public void setIdCarita(String idCarita) {
        this.idCarita = idCarita;
    }
    
}
