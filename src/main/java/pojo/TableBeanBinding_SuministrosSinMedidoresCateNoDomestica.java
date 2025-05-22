/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_SuministrosSinMedidoresCateNoDomestica.getSuministroSinMedidorCateNoDomestica",
        query = "select * from sp_me_getsuministrosinmedidorcatenodomestica( ?,?,?);",
        resultSetMapping = "miMappingSumiSinMedidor")
@SqlResultSetMapping(name = "miMappingSumiSinMedidor", entities = {
	    @EntityResult(entityClass = TableBeanBinding_SuministrosSinMedidoresCateNoDomestica.class, fields = {
	        @FieldResult(name = "numInscripcion", column = "numinscripcion"),
	        @FieldResult(name = "codiCatastral", column = "codcatastral"),
	        @FieldResult(name = "nombreClien", column = "nombrecliente"),
                @FieldResult(name = "direccion", column = "direccionsuministro"),
                @FieldResult(name = "idCate", column = "idcategoria"),
                @FieldResult(name = "descCate", column = "desccategoria"),
                @FieldResult(name = "idSubCate", column = "idsubcategoria"),
                @FieldResult(name = "descSubCate", column = "descsubcategoria"),
                @FieldResult(name = "idAmbito", column = "idambito"),
                @FieldResult(name = "descAmbito", column = "descambito"),
                @FieldResult(name = "numGrupo", column = "numgrupo"),
                @FieldResult(name = "descGrupo", column = "descgrupo"),
                @FieldResult(name = "descProvincia", column = "prov"),
                @FieldResult(name = "descDistrito", column = "dist"),
                @FieldResult(name = "descCiclo", column = "ciclo")
            }) })
public class TableBeanBinding_SuministrosSinMedidoresCateNoDomestica implements Serializable{

    
    public TableBeanBinding_SuministrosSinMedidoresCateNoDomestica() {
    }
    public String getCodiCatastral() {
        return codiCatastral;
    }

    public void setCodiCatastral(String codiCatastral) {
        this.codiCatastral = codiCatastral;
    }

    public String getDescAmbito() {
        return descAmbito;
    }

    public void setDescAmbito(String descAmbito) {
        this.descAmbito = descAmbito;
    }

    public String getDescCate() {
        return descCate;
    }

    public void setDescCate(String descCate) {
        this.descCate = descCate;
    }

    public String getDescSubCate() {
        return descSubCate;
    }

    public void setDescSubCate(String descSubCate) {
        this.descSubCate = descSubCate;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Long getIdAmbito() {
        return idAmbito;
    }

    public void setIdAmbito(Long idAmbito) {
        this.idAmbito = idAmbito;
    }

    public Long getIdCate() {
        return idCate;
    }

    public void setIdCate(Long idCate) {
        this.idCate = idCate;
    }

    public Long getIdSubCate() {
        return idSubCate;
    }

    public void setIdSubCate(Long idSubCate) {
        this.idSubCate = idSubCate;
    }

    public String getNombreClien() {
        return nombreClien;
    }

    public void setNombreClien(String nombreClien) {
        this.nombreClien = nombreClien;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDescGrupo() {
        return descGrupo;
    }

    public void setDescGrupo(String descGrupo) {
        this.descGrupo = descGrupo;
    }

    public Integer getNumGrupo() {
        return numGrupo;
    }

    public void setNumGrupo(Integer numGrupo) {
        this.numGrupo = numGrupo;
    }

    public String getDescCiclo() {
        return descCiclo;
    }

    public void setDescCiclo(String descCiclo) {
        this.descCiclo = descCiclo;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }
    
    @Id
    @GeneratedValue
    private Long numInscripcion;
    private String codiCatastral;
    private String nombreClien;
    private String direccion;
    private Long idCate;
    private String descCate;
    private Long idSubCate;
    private String descSubCate;
    private Long idAmbito;
    private String descAmbito;
    private Integer numGrupo;
    private String descGrupo;
    private String descProvincia;
    private String descDistrito;
    private String descCiclo;
    
}
