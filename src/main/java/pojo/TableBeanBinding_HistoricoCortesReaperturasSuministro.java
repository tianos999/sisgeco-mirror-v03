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

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "TableBeanBinding_HistoricoCortesReaperturasSuministro.sp_cas_getHistoricoCortesReaperturas",
        query = "select * from sp_cob_gethistorico_cortes_reaperturas_bysuministro(?);", resultSetMapping = "mappingTableBeanBinding_HistoricoCortesReaperturasSuministro")
})
@SqlResultSetMapping(name = "mappingTableBeanBinding_HistoricoCortesReaperturasSuministro", entities = {
    @EntityResult(entityClass = TableBeanBinding_HistoricoCortesReaperturasSuministro.class, fields = {
        @FieldResult(name = "idHistoricoCortesReaperturas", column = "v_num_historico"),
        @FieldResult(name = "codTipoAccion", column = "v_cod_tipo_accion"),
        @FieldResult(name = "descTipoAccion", column = "v_desc_tipo_accion"),
        @FieldResult(name = "fechaEjecucion", column = "v_fecha_corte_reapertura"),
        @FieldResult(name = "fechaRegistro", column = "v_fecha_registro"),
        @FieldResult(name = "motivo", column = "v_motivo"),
        @FieldResult(name = "numProgCorte", column = "v_num_prog_corte"),
        @FieldResult(name = "idAccion", column = "v_id_accion")
    })})
public class TableBeanBinding_HistoricoCortesReaperturasSuministro implements Serializable{
    @Id
    private Long idHistoricoCortesReaperturas;
    private String codTipoAccion;
    private String descTipoAccion;
    private String fechaEjecucion;
    private String fechaRegistro;
    private String motivo;
    private String numProgCorte;
    private Long idAccion;

    public TableBeanBinding_HistoricoCortesReaperturasSuministro() {
    }

    public Long getIdHistoricoCortesReaperturas() {
        return idHistoricoCortesReaperturas;
    }

    public void setIdHistoricoCortesReaperturas(Long idHistoricoCortesReaperturas) {
        this.idHistoricoCortesReaperturas = idHistoricoCortesReaperturas;
    }

    public String getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(String codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }

    public String getDescTipoAccion() {
        return descTipoAccion;
    }

    public void setDescTipoAccion(String descTipoAccion) {
        this.descTipoAccion = descTipoAccion;
    }

    public String getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(String fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getNumProgCorte() {
        return numProgCorte;
    }

    public void setNumProgCorte(String numProgCorte) {
        this.numProgCorte = numProgCorte;
    }

    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }
    
}
