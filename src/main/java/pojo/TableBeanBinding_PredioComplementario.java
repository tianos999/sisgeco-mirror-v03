/*
 * To change this template, choose Tools | Templates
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
 * @author pablojesus
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_PredioComplementario.getPredioComplementario",
        query = "select * from sp_ca_getprediocomplementario (?);",
        resultSetMapping = "mappingPredioComplementario")
@SqlResultSetMapping(name = "mappingPredioComplementario", entities = {
	    @EntityResult(entityClass = TableBeanBinding_PredioComplementario.class, fields = {
	        @FieldResult(name = "numPredio", column = "num_predio"),
                @FieldResult(name = "idTipoPropiedadT", column = "id_tipo_propiedad_t"),
                @FieldResult(name = "idTipoPiscinaT", column = "id_tipo_piscina_t"),
                @FieldResult(name = "idTipoReservorioT", column = "id_tipo_reservorio_t"),
                @FieldResult(name = "frentera", column = "frentera"),
                @FieldResult(name = "areaLote", column = "area_lote"),
                @FieldResult(name = "areaConstruida", column = "area_construida"),
                @FieldResult(name = "idTipoMaterialConstruccionT", column = "id_tipo_material_construccion_t"),
                @FieldResult(name = "numPisos", column = "num_pisos"),
	        @FieldResult(name = "idTipoColectorDesT", column = "id_tipo_colector_des_t")                
            }) })
public class TableBeanBinding_PredioComplementario implements Serializable{
     
    @Id
    private Long numPredio;
    private String idTipoPropiedadT;
    private String idTipoPiscinaT;
    private String idTipoReservorioT;    
    private BigDecimal frentera;
    private BigDecimal areaLote;
    private BigDecimal areaConstruida;
    private String idTipoMaterialConstruccionT;
    private Integer numPisos;
    private String idTipoColectorDesT;
    
    public TableBeanBinding_PredioComplementario(){
        
    }

    public TableBeanBinding_PredioComplementario(Long numPredio, String idTipoPropiedadT, String idTipoPiscinaT, String idTipoReservorioT, BigDecimal frentera, BigDecimal areaLote, BigDecimal areaConstruida, String idTipoMaterialConstruccionT, Integer numPisos, String idTipoColectorDesT) {
        this.numPredio = numPredio;
        this.idTipoPropiedadT = idTipoPropiedadT;
        this.idTipoPiscinaT = idTipoPiscinaT;
        this.idTipoReservorioT = idTipoReservorioT;
        this.frentera = frentera;
        this.areaLote = areaLote;
        this.areaConstruida = areaConstruida;
        this.idTipoMaterialConstruccionT = idTipoMaterialConstruccionT;
        this.numPisos = numPisos;
        this.idTipoColectorDesT = idTipoColectorDesT;
    }

    public BigDecimal getAreaConstruida() {
        return areaConstruida;
    }

    public void setAreaConstruida(BigDecimal areaConstruida) {
        this.areaConstruida = areaConstruida;
    }

    public BigDecimal getAreaLote() {
        return areaLote;
    }

    public void setAreaLote(BigDecimal areaLote) {
        this.areaLote = areaLote;
    }

    public BigDecimal getFrentera() {
        return frentera;
    }

    public void setFrentera(BigDecimal frentera) {
        this.frentera = frentera;
    }

    public String getIdTipoColectorDesT() {
        return idTipoColectorDesT;
    }

    public void setIdTipoColectorDesT(String idTipoColectorDesT) {
        this.idTipoColectorDesT = idTipoColectorDesT;
    }

    public String getIdTipoMaterialConstruccionT() {
        return idTipoMaterialConstruccionT;
    }

    public void setIdTipoMaterialConstruccionT(String idTipoMaterialConstruccionT) {
        this.idTipoMaterialConstruccionT = idTipoMaterialConstruccionT;
    }

    public String getIdTipoPiscinaT() {
        return idTipoPiscinaT;
    }

    public void setIdTipoPiscinaT(String idTipoPiscinaT) {
        this.idTipoPiscinaT = idTipoPiscinaT;
    }

    public String getIdTipoPropiedadT() {
        return idTipoPropiedadT;
    }

    public void setIdTipoPropiedadT(String idTipoPropiedadT) {
        this.idTipoPropiedadT = idTipoPropiedadT;
    }

    public String getIdTipoReservorioT() {
        return idTipoReservorioT;
    }

    public void setIdTipoReservorioT(String idTipoReservorioT) {
        this.idTipoReservorioT = idTipoReservorioT;
    }

    public Integer getNumPisos() {
        return numPisos;
    }

    public void setNumPisos(Integer numPisos) {
        this.numPisos = numPisos;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }
    
    
    
}
