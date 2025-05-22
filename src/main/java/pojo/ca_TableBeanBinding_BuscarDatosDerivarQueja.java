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
 * @author EYLER CRUZ
 */
@Entity
        @NamedNativeQuery(name = "ca_TableBeanBinding_BuscarDatosDerivarQueja.getDatosDerivarQueja",
                query = "select * from sp_mac_obtener_datos_derivar_queja(?) ",
                resultSetMapping = "mappingDatosDerivarQueja")
        @SqlResultSetMapping(name = "mappingDatosDerivarQueja", entities = {
    @EntityResult(entityClass = ca_TableBeanBinding_BuscarDatosDerivarQueja.class, fields = {
        @FieldResult(name = "numQueja", column = "num_queja"),
        @FieldResult(name = "idEstadoQueja",column="estado_queja"),
        @FieldResult(name = "tipoDocumentoQueja", column = "tipo_documento_queja_t"),
        @FieldResult(name = "numReclamoProblema", column = "num_reclamo_problema"),
        @FieldResult(name = "numInscripcion", column = "num_suministro"),
        @FieldResult(name = "descripcionRecPro", column = "descripcion_rec_pro"),
        @FieldResult(name = "fundamentoQueja", column = "fundamento_queja"),
        @FieldResult(name = "cliente", column = "cliente"),
        @FieldResult(name = "direccionCliente", column = "direccion_cliente")
})})

public class ca_TableBeanBinding_BuscarDatosDerivarQueja implements Serializable {

    @Id
    private Long numQueja;
    private String idEstadoQueja;
    private Long numReclamoProblema;
    private Integer tipoDocumentoQueja;
    private Long numInscripcion;
    private String descripcionRecPro;
    private String fundamentoQueja;
    private String cliente;
    private String direccionCliente;

    public ca_TableBeanBinding_BuscarDatosDerivarQueja() {
    }

    public Long getNumQueja() {
        return numQueja;
    }

    public void setNumQueja(Long numQueja) {
        this.numQueja = numQueja;
    }

    public Long getNumReclamoProblema() {
        return numReclamoProblema;
    }

    public String getIdEstadoQueja() {
        return idEstadoQueja;
    }

    public void setIdEstadoQueja(String idEstadoQueja) {
        this.idEstadoQueja = idEstadoQueja;
    }

    public void setNumReclamoProblema(Long numReclamoProblema) {
        this.numReclamoProblema = numReclamoProblema;
    }

    public Integer getTipoDocumentoQueja() {
        return tipoDocumentoQueja;
    }

    public void setTipoDocumentoQueja(Integer tipoDocumentoQueja) {
        this.tipoDocumentoQueja = tipoDocumentoQueja;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDescripcionRecPro() {
        return descripcionRecPro;
    }

    public void setDescripcionRecPro(String descripcionRecPro) {
        this.descripcionRecPro = descripcionRecPro;
    }

    public String getFundamentoQueja() {
        return fundamentoQueja;
    }

    public void setFundamentoQueja(String fundamentoQueja) {
        this.fundamentoQueja = fundamentoQueja;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void setDireccionCliente(String direccionCliente) {
        this.direccionCliente = direccionCliente;
    }

}
