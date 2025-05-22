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
 * @author jacostap
 */

@Entity
@NamedNativeQuery(name = "TableBeanBinding_ConveniosSuministro.getConveniosActivosSuministro",
query = "select * from sp_mac_getconvenios_suministro (?);",
resultSetMapping = "mappingTableBeanBinding_ConveniosSuministro")
@SqlResultSetMapping(name = "mappingTableBeanBinding_ConveniosSuministro", entities = {
    @EntityResult(entityClass = TableBeanBinding_ConveniosSuministro.class, fields = {
        @FieldResult(name = "numConvenio", column = "v_num_convenio"),
        @FieldResult(name = "numSuministro", column = "v_num_suministro"),
        @FieldResult(name = "idTipoConvenio", column = "v_id_tipo_convenio"),
        @FieldResult(name = "tipoConvenio", column = "v_tipo_convenio"),
        @FieldResult(name = "estadoConvenio", column = "v_estado_convenio"),
        @FieldResult(name = "montoPendiente", column = "v_monto_pendiente")
    })})
public class TableBeanBinding_ConveniosSuministro implements Serializable{

    public TableBeanBinding_ConveniosSuministro() {
    }

    public Long getNumConvenio() {
        return numConvenio;
    }

    public void setNumConvenio(Long numConvenio) {
        this.numConvenio = numConvenio;
    }

    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public String getIdTipoConvenio() {
        return idTipoConvenio;
    }

    public void setIdTipoConvenio(String idTipoConvenio) {
        this.idTipoConvenio = idTipoConvenio;
    }
    
    public String getTipoConvenio() {
        return tipoConvenio;
    }

    public void setTipoConvenio(String tipoConvenio) {
        this.tipoConvenio = tipoConvenio;
    }

    public String getEstadoConvenio() {
        return estadoConvenio;
    }

    public void setEstadoConvenio(String estadoConvenio) {
        this.estadoConvenio = estadoConvenio;
    }

    public BigDecimal getMontoPendiente() {
        return montoPendiente;
    }

    public void setMontoPendiente(BigDecimal montoPendiente) {
        this.montoPendiente = montoPendiente;
    }
    
    @Id
    private Long numConvenio;
    private Long numSuministro;
    private String tipoConvenio;
    private String idTipoConvenio;
    private String estadoConvenio;
    private BigDecimal montoPendiente;
}
