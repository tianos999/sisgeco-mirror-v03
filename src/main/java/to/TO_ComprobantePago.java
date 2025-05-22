/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Angel
 */
public class TO_ComprobantePago implements Serializable {

    private Long id;

    private String serie;

    private String numero;

    private String idCliente;

    private String nombreCliente;

    private String direccion;

    private String idTipoComprobante;
    
    private short idEstado;
    
    private Long numInscripcion;

    private List<TO_Servicio> servicios;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<TO_Servicio> getServicios() {
        return servicios;
    }

    public void setServicios(List<TO_Servicio> servicios) {
        this.servicios = servicios;
    }

    public String getIdTipoComprobante() {
        return idTipoComprobante;
    }

    public void setIdTipoComprobante(String idTipoComprobante) {
        this.idTipoComprobante = idTipoComprobante;
    }

    public short getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(short idEstado) {
        this.idEstado = idEstado;
    }
    
    public Boolean esAnulado(){
        return (idEstado == (short) 3);
    }
    
    public Boolean esFactura(){
        return "01".equals(idTipoComprobante);
    }
    
    public Boolean esBoleta(){
        return "03".equals(idTipoComprobante);
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
 
}
