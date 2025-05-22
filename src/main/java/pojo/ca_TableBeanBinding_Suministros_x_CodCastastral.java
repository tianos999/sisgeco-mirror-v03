/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigInteger;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author USUARIO
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "ca_TableBeanBinding_Suministros_x_CodCastastral.getSuministros_CodCat",
    query = "select * from sp_CA_buscarSuministros_CodCast( ?,?,?,?,?,?);", resultSetMapping = "mappingCatastro1"),
    @NamedNativeQuery(name = "ca_TableBeanBinding_Suministros_x_CodCastastral.getSuministro",
    query = "select * from sp_ca_buscarsuministros_nro_inscripcion( ?);", resultSetMapping = "mappingCatastro1"),
    @NamedNativeQuery(name = "ca_TableBeanBinding_Suministros_x_CodCastastral.getSuministros_CodCatTODOS",
    query = "select * from sp_ca_buscarsuministroscodcatfiltro( ?,?,?,?,?,?,?,?,?,?,?);",
    resultSetMapping = "mappingCatastro1")
})
@SqlResultSetMapping(name = "mappingCatastro1", entities = {
    @EntityResult(entityClass = ca_TableBeanBinding_Suministros_x_CodCastastral.class, fields = {
        @FieldResult(name = "num_inscripcion", column = "num_inscripcion"),
        @FieldResult(name = "cod_catastral", column = "cod_catastral"),
        @FieldResult(name = "nom_completo", column = "nom_completo"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "id_ciclo", column = "ciclo"),
        @FieldResult(name = "tipo_suministro", column = "tipo_suministro"),
        @FieldResult(name = "habilitado", column = "habilitado")
    })})
public class ca_TableBeanBinding_Suministros_x_CodCastastral implements Serializable {

    @Id
    private BigInteger num_inscripcion;
    private String nom_completo;
    private String direccion;
    private String cod_catastral;
    private int id_ciclo;
    private String tipo_suministro;
    private boolean habilitado;

    public ca_TableBeanBinding_Suministros_x_CodCastastral(BigInteger num_inscripcion, String nom_completo, String direccion, String cod_catastral, int id_ciclo) {
        this.num_inscripcion = num_inscripcion;
        this.nom_completo = nom_completo;
        this.direccion = direccion;
        this.cod_catastral = cod_catastral;
        this.id_ciclo = id_ciclo;
    }

    public ca_TableBeanBinding_Suministros_x_CodCastastral() {
    }

    public String getTipo_suministro() {
        return tipo_suministro;
    }

    public void setTipo_suministro(String tipo_suministro) {
        this.tipo_suministro = tipo_suministro;
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public int getId_ciclo() {
        return id_ciclo;
    }

    public void setId_ciclo(int id_ciclo) {
        this.id_ciclo = id_ciclo;
    }

    public BigInteger getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(BigInteger num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNom_completo() {
        return nom_completo;
    }

    public void setNom_completo(String nom_completo) {
        this.nom_completo = nom_completo;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    @Override
    public String toString() {
        return "num_inscripcion: " + num_inscripcion + " - nom_completo: " + nom_completo + ""
                + " - direccion: " + direccion + " - id_ciclo: " + id_ciclo + ""
                + " - tipo_suministro:" + tipo_suministro + " - habilitado: " + habilitado;
    }
}
