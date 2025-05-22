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
@NamedNativeQuery(name = "cob_TableBeanBinding_ConsultarRecibosProcesoJudicial.getConsultaProcesosJudiciales",
query = "select * from sp_cob_consultar_recibos_proceso_judicial(?)",
resultSetMapping = "mappingConsulta_RecibosProcJudiciales")
@SqlResultSetMapping(name = "mappingConsulta_RecibosProcJudiciales", entities = {
    @EntityResult(entityClass = cob_TableBeanBinding_ConsultarRecibosProcesoJudicial.class, fields = {
        @FieldResult(name = "periodo", column = "periodo"),
        @FieldResult(name = "id_recibo", column = "id_recibo"),
        @FieldResult(name = "cod_recibo", column = "cod_recibo"),
        @FieldResult(name = "id_estado", column = "id_estado"),
        @FieldResult(name = "estado", column = "estado"),
        @FieldResult(name = "total_pendiente", column = "total_pendiente"),
        @FieldResult(name = "fecha_vencimiento", column = "fecha_vencimiento"),
        @FieldResult(name = "cod_nota", column = "cod_nota"),
        @FieldResult(name = "monto_nota", column = "monto_nota")
    })})
public class cob_TableBeanBinding_ConsultarRecibosProcesoJudicial implements Serializable {

    @Id
    String periodo;
    String cod_recibo;
    Integer id_estado;
    String estado;
    Double total_pendiente;
    String fecha_vencimiento;
    Long id_recibo;
    String cod_nota;
    Double monto_nota;

    public cob_TableBeanBinding_ConsultarRecibosProcesoJudicial() {
    }

    public cob_TableBeanBinding_ConsultarRecibosProcesoJudicial(String periodo, String cod_recibo, Integer id_estado, String estado, Double total_pendiente, String fecha_vencimiento) {
        this.periodo = periodo;
        this.cod_recibo = cod_recibo;
        this.id_estado = id_estado;
        this.estado = estado;
        this.total_pendiente = total_pendiente;
        this.fecha_vencimiento = fecha_vencimiento;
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

    public Long getId_recibo() {
        return id_recibo;
    }

    public void setId_recibo(Long id_recibo) {
        this.id_recibo = id_recibo;
    }

    public Integer getId_estado() {
        return id_estado;
    }

    public void setId_estado(Integer id_estado) {
        this.id_estado = id_estado;
    }

    public String getCod_recibo() {
        return cod_recibo;
    }

    public void setCod_recibo(String cod_recibo) {
        this.cod_recibo = cod_recibo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFecha_vencimiento() {
        return fecha_vencimiento;
    }

    public void setFecha_vencimiento(String fecha_vencimiento) {
        this.fecha_vencimiento = fecha_vencimiento;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public Double getTotal_pendiente() {
        return total_pendiente;
    }

    public void setTotal_pendiente(Double total_pendiente) {
        this.total_pendiente = total_pendiente;
    }
}
