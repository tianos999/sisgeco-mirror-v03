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
@NamedNativeQuery(name = "TableBeanBinding_ImpedimentosPermanentesSuministro.getImpedimentosPermanentesSuministro",
        query = "select * from sp_cas_obtener_impedimentos_permanentes_suministro(?);",
        resultSetMapping = "mappingImpedimentosPermanentesSuministro")
@SqlResultSetMapping(name = "mappingImpedimentosPermanentesSuministro", entities = {
	    @EntityResult(entityClass = TableBeanBinding_ImpedimentosPermanentesSuministro.class, fields = {
	        @FieldResult(name = "idCorrClienteImpedimento", column = "v_id_corr_cliente_impedimento"),
	        @FieldResult(name = "idPeriodoAnio", column = "v_id_periodo_anio"),
	        @FieldResult(name = "idPeriodoMes", column = "v_id_periodo_mes"),
                @FieldResult(name = "fechaImpedimento", column = "v_fecha_impedimento"),
                @FieldResult(name = "impedimento", column = "v_impedimento")
            }) })
public class TableBeanBinding_ImpedimentosPermanentesSuministro implements Serializable{
    @Id
    private long idCorrClienteImpedimento;
    private int idPeriodoAnio;
    private int idPeriodoMes;
    private String fechaImpedimento;
    private String impedimento;

    public TableBeanBinding_ImpedimentosPermanentesSuministro() {
    }

    public long getIdCorrClienteImpedimento() {
        return idCorrClienteImpedimento;
    }

    public void setIdCorrClienteImpedimento(long idCorrClienteImpedimento) {
        this.idCorrClienteImpedimento = idCorrClienteImpedimento;
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public String getFechaImpedimento() {
        return fechaImpedimento;
    }

    public void setFechaImpedimento(String fechaImpedimento) {
        this.fechaImpedimento = fechaImpedimento;
    }

    public String getImpedimento() {
        return impedimento;
    }

    public void setImpedimento(String impedimento) {
        this.impedimento = impedimento;
    }
    
    
}
