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
@NamedNativeQuery(name = "cob_TableBeanBinding_ConsultarProcesoJudicial.getConsultaProcesosJudiciales",
query = "select * from sp_cob_consultar_proceso_judicial(?)",
resultSetMapping = "mappingConsulta_ProcJudiciales")
@SqlResultSetMapping(name = "mappingConsulta_ProcJudiciales", entities = {
    @EntityResult(entityClass = cob_TableBeanBinding_ConsultarProcesoJudicial.class, fields = {
        @FieldResult(name = "id", column = "id"),
        @FieldResult(name = "num_inscrip", column = "num_inscrip"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "tipo_doc", column = "tipo_doc"),
        @FieldResult(name = "id_client", column = "id_client"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "id_proceso", column = "id_proceso"),
        @FieldResult(name = "fec_registro", column = "fec_registro"),
        @FieldResult(name = "id_estado_proceso", column = "id_estado_proceso"),
        @FieldResult(name = "estado_proceso", column = "estado_proceso"),
        @FieldResult(name = "coment", column = "coment"),
        @FieldResult(name = "monto_total", column = "monto_total"),
        @FieldResult(name = "cantidad", column = "cantidad")
    })})
public class cob_TableBeanBinding_ConsultarProcesoJudicial implements Serializable {

    @Id
    Long id;
    Long num_inscrip;
    String direccion;
    String tipo_doc;
    String id_client;
    String nombre;
    Long id_proceso;
    String fec_registro;
    Integer id_estado_proceso;
    String estado_proceso;
    String coment;
    Double monto_total;
    Integer cantidad;

    public cob_TableBeanBinding_ConsultarProcesoJudicial() {
    }

    public cob_TableBeanBinding_ConsultarProcesoJudicial(Long num_inscrip, String direccion, String tipo_doc, String id_client, String nombre, String fec_registro, Integer id_estado_proceso, String coment) {
        this.num_inscrip = num_inscrip;
        this.direccion = direccion;
        this.tipo_doc = tipo_doc;
        this.id_client = id_client;
        this.nombre = nombre;
        this.fec_registro = fec_registro;
        this.id_estado_proceso = id_estado_proceso;
        this.coment = coment;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getMonto_total() {
        return monto_total;
    }

    public void setMonto_total(Double monto_total) {
        this.monto_total = monto_total;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEstado_proceso() {
        return estado_proceso;
    }

    public void setEstado_proceso(String estado_proceso) {
        this.estado_proceso = estado_proceso;
    }

    public Long getId_proceso() {
        return id_proceso;
    }

    public void setId_proceso(Long id_proceso) {
        this.id_proceso = id_proceso;
    }

    public String getComent() {
        return coment;
    }

    public void setComent(String coment) {
        this.coment = coment;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFec_registro() {
        return fec_registro;
    }

    public void setFec_registro(String fec_registro) {
        this.fec_registro = fec_registro;
    }

    public String getId_client() {
        return id_client;
    }

    public void setId_client(String id_client) {
        this.id_client = id_client;
    }

    public Integer getId_estado_proceso() {
        return id_estado_proceso;
    }

    public void setId_estado_proceso(Integer id_estado_proceso) {
        this.id_estado_proceso = id_estado_proceso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(Long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public String getTipo_doc() {
        return tipo_doc;
    }

    public void setTipo_doc(String tipo_doc) {
        this.tipo_doc = tipo_doc;
    }
}
