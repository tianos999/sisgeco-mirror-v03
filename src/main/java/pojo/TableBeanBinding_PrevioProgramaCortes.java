/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Transient;

/**
 *
 * @author jacostap
 */
@Entity 
@NamedNativeQueries({
    @NamedNativeQuery(name = "TableBeanBinding_PrevioProgramaCortes.consultarPrevioProgramaCortesSimple",
        query = "select * from sp_cob_get_suministros_para_prog_corte_prioridad_fix(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",resultSetMapping = "mappingTableBeanBinding_PrevioProgramaCortes"
    ),
    @NamedNativeQuery(name = "TableBeanBinding_PrevioProgramaCortes.consultarPrevioProgramaCortesDrastico",
        query = "select * from sp_cob_get_suministros_para_prog_corte_drastico_prioridad(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",resultSetMapping = "mappingTableBeanBinding_PrevioProgramaCortes"
    ),
    @NamedNativeQuery(name = "TableBeanBinding_PrevioProgramaCortes.consultarPrevioProgramaCortesDesague",
        query = "select * from sp_cob_get_suministros_para_prog_corte_desague_prioridad(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",resultSetMapping = "mappingTableBeanBinding_PrevioProgramaCortes"
    ),
    @NamedNativeQuery(name = "TableBeanBinding_PrevioProgramaCortes.consultarPrevioProgramaLevantamientoAgua",
        query = "select * from sp_cob_get_suministros_para_prog_levantamiento_agua_prioridad(?,?,?,?,?,?,?,?,?,?,?)",resultSetMapping = "mappingTableBeanBinding_PrevioProgramaCortes"
    )
})
@SqlResultSetMapping(name = "mappingTableBeanBinding_PrevioProgramaCortes", entities = {
    @EntityResult(entityClass = TableBeanBinding_PrevioProgramaCortes.class, fields = {
        @FieldResult(name = "numSuministro", column = "v_num_inscripcion" ),
        @FieldResult(name = "numMesesDeuda", column = "v_num_meses_atrasados"),      
        @FieldResult(name = "tieneConvenio", column = "v_en_convenio"),      
        @FieldResult(name = "direccionPredio", column = "v_direccion_predio"),
        @FieldResult(name = "nombreTitular", column = "v_nombre_titular_suministro"),
        @FieldResult(name = "numZona", column = "v_num_zona"),
        @FieldResult(name = "idCategoria", column = "v_id_corr_categoria")
    })})
public class TableBeanBinding_PrevioProgramaCortes implements Serializable{
    @Id
    private Long numSuministro;
    private Integer numMesesDeuda;
    private Boolean tieneConvenio;
    private String direccionPredio;
    private String nombreTitular;
    private Integer numZona;
    private Long idCategoria;
    @Transient
    private String descCategoria;
    public TableBeanBinding_PrevioProgramaCortes() {
    }

    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public Integer getNumMesesDeuda() {
        return numMesesDeuda;
    }

    public void setNumMesesDeuda(Integer numMesesDeuda) {
        this.numMesesDeuda = numMesesDeuda;
    }

    public Boolean getTieneConvenio() {
        return tieneConvenio;
    }

    public void setTieneConvenio(Boolean tieneConvenio) {
        this.tieneConvenio = tieneConvenio;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }
    
    
    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }
    
}
