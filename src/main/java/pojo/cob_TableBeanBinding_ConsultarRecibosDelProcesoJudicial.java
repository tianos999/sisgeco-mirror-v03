/*
 * To change this template, choose Tools | Templates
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
 * @author USUARIO
 */
@Entity
@NamedNativeQuery(name = "cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial.getConsultaRedibosDelProcesosJudiciales",
query = "select * from sp_cob_consultar_recibos_relacionados_judicial(?)",
resultSetMapping = "mappingConsulta_ReciProcJudiciales")
@SqlResultSetMapping(name = "mappingConsulta_ReciProcJudiciales", entities = {
    @EntityResult(entityClass = cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial.class, fields = {
        @FieldResult(name = "id", column = "id"),
        @FieldResult(name = "num_proceso", column = "num_proceso"),
        @FieldResult(name = "periodo", column = "periodo"),
        @FieldResult(name = "cod_recibo", column = "cod_recibo"),
        @FieldResult(name = "monto_recibo", column = "monto_recibo"),
        @FieldResult(name = "cod_nota", column = "cod_nota"),
        @FieldResult(name = "monto_nota", column = "monto_nota")
    })})
public class cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial implements Serializable {

    @Id
    Long id;
    Long num_proceso;
    String periodo;
    String cod_recibo;
    Double monto_recibo;
    String cod_nota;
    Double monto_nota;

    public cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial() {
    }

    public String getCod_recibo() {
        return cod_recibo;
    }

    public void setCod_recibo(String cod_recibo) {
        this.cod_recibo = cod_recibo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getMonto_recibo() {
        return monto_recibo;
    }

    public void setMonto_recibo(Double monto_recibo) {
        this.monto_recibo = monto_recibo;
    }

    public Long getNum_proceso() {
        return num_proceso;
    }

    public void setNum_proceso(Long num_proceso) {
        this.num_proceso = num_proceso;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getCod_nota() {
        return cod_nota;
    }

    public void setCod_nota(String cod_nota) {
        this.cod_nota = cod_nota;
    }

    public Double getMonto_nota() {
        return monto_nota;
    }

    public void setMonto_nota(Double monto_nota) {
        this.monto_nota = monto_nota;
    }

    public cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial(Long id, Long num_proceso, String periodo, String cod_recibo, Double monto_recibo, String cod_nota, Double monto_nota) {
        this.id = id;
        this.num_proceso = num_proceso;
        this.periodo = periodo;
        this.cod_recibo = cod_recibo;
        this.monto_recibo = monto_recibo;
        this.cod_nota = cod_nota;
        this.monto_nota = monto_nota;
    }

    
 
}
