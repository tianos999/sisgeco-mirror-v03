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
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQuery(name = "Table_ConsumoSuministro.getConsumoSuministro",
        query = "select * from sp_ofin_ws_listar_consumo_suministro(?);",
        resultSetMapping = "mappingTable_ConsumoSuministro")
@SqlResultSetMapping(name = "mappingTable_ConsumoSuministro", entities = {
	    @EntityResult(entityClass = Table_ConsumoSuministro.class, fields = {
                @FieldResult(name = "periodo", column = "v_periodo"),
                @FieldResult(name = "consumoAguaReal", column = "v_consumo_agua_real"),
                @FieldResult(name = "consumoAguaFacturable", column = "v_consumo_agua_facturable"),
                @FieldResult(name = "consumoDesague", column = "v_consumo_desague"),
                @FieldResult(name = "origenConsumo", column = "v_origen_consumo")
            }) })
public class Table_ConsumoSuministro implements Serializable{
    @Id
    private String periodo;
    private int consumoAguaReal;
    private int consumoAguaFacturable;
    private int consumoDesague;
    private String origenConsumo;

    public Table_ConsumoSuministro() {
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public int getConsumoAguaReal() {
        return consumoAguaReal;
    }

    public void setConsumoAguaReal(int consumoAguaReal) {
        this.consumoAguaReal = consumoAguaReal;
    }

    public int getConsumoAguaFacturable() {
        return consumoAguaFacturable;
    }

    public void setConsumoAguaFacturable(int consumoAguaFacturable) {
        this.consumoAguaFacturable = consumoAguaFacturable;
    }

    public int getConsumoDesague() {
        return consumoDesague;
    }

    public void setConsumoDesague(int consumoDesague) {
        this.consumoDesague = consumoDesague;
    }

    public String getOrigenConsumo() {
        return origenConsumo;
    }

    public void setOrigenConsumo(String origenConsumo) {
        this.origenConsumo = origenConsumo;
    }
    
}
