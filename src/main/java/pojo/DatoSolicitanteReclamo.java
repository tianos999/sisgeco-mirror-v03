/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class DatoSolicitanteReclamo implements Serializable{

    private Long numInscripcion;
    private String idCliente;
    private String idTipoDocumentoT;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombreCliente;
    private String emailCliente;
    private String telefonoCliente;
    private String celularCliente;
    private String razon_social;    
    private Integer id_provincia;
    private Integer id_distrito;    
    private String num_via;
    private String tipo_via;
    private String descripcion_via;
    private String via;
    private String num_zona;
    private String tipo_zona;
    private String descripcion_zona;
    private String zona;
    private String manzana;
    private String lote;
    private String numero;
    private Integer id_provincia_procesal;
    private Integer id_distrito_procesal;    
    private String num_via_procesal;
    private String tipo_via_procesal;
    private String descripcion_via_procesal;
    private String via_procesal;
    private String num_zona_procesal;
    private String tipo_zona_procesal;
    private String descripcion_zona_procesal;
    private String zona_procesal;
    private String manzana_procesal;
    private String lote_procesal;
    private String numero_procesal;
    private String email_procesal;
    private String celular_procesal;
    private String idTipoSolicitanteReclamoT;
    private String direccionPredio;
    private String titularSuministro;
    private String direccion_procesal;
    
    public DatoSolicitanteReclamo() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
    
    public String getNombreCompleto() {        
        String aP = this.apellidoPaterno == null || this.apellidoPaterno.trim().isEmpty() ? "" : " " + this.apellidoPaterno.trim();
        String aM = this.apellidoMaterno == null || this.apellidoMaterno.trim().isEmpty() ? "" : " " + this.apellidoMaterno.trim();
        return this.nombreCliente + aP + aM;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getCelularCliente() {
        return celularCliente;
    }

    public void setCelularCliente(String celularCliente) {
        this.celularCliente = celularCliente;
    }

    public String getCelular_procesal() {
        return celular_procesal;
    }

    public void setCelular_procesal(String celular_procesal) {
        this.celular_procesal = celular_procesal;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public String getEmail_procesal() {
        return email_procesal;
    }

    public void setEmail_procesal(String email_procesal) {
        this.email_procesal = email_procesal;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public Integer getId_distrito() {
        return id_distrito;
    }

    public void setId_distrito(Integer id_distrito) {
        this.id_distrito = id_distrito;
    }

    public Integer getId_distrito_procesal() {
        return id_distrito_procesal;
    }

    public void setId_distrito_procesal(Integer id_distrito_procesal) {
        this.id_distrito_procesal = id_distrito_procesal;
    }

    public Integer getId_provincia() {
        return id_provincia;
    }

    public void setId_provincia(Integer id_provincia) {
        this.id_provincia = id_provincia;
    }

    public Integer getId_provincia_procesal() {
        return id_provincia_procesal;
    }

    public void setId_provincia_procesal(Integer id_provincia_procesal) {
        this.id_provincia_procesal = id_provincia_procesal;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getLote_procesal() {
        return lote_procesal;
    }

    public void setLote_procesal(String lote_procesal) {
        this.lote_procesal = lote_procesal;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getManzana_procesal() {
        return manzana_procesal;
    }

    public void setManzana_procesal(String manzana_procesal) {
        this.manzana_procesal = manzana_procesal;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getNumero_procesal() {
        return numero_procesal;
    }

    public void setNumero_procesal(String numero_procesal) {
        this.numero_procesal = numero_procesal;
    }

    public String getRazon_social() {
        return razon_social;
    }

    public void setRazon_social(String razon_social) {
        this.razon_social = razon_social;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public String getNum_via() {
        return num_via;
    }

    public void setNum_via(String num_via) {
        this.num_via = num_via;
    }

    public String getTipo_via() {
        return tipo_via;
    }

    public void setTipo_via(String tipo_via) {
        this.tipo_via = tipo_via;
    }

    public String getDescripcion_via() {
        return descripcion_via;
    }

    public void setDescripcion_via(String descripcion_via) {
        this.descripcion_via = descripcion_via;
    }

    public String getNum_zona() {
        return num_zona;
    }

    public void setNum_zona(String num_zona) {
        this.num_zona = num_zona;
    }

    public String getTipo_zona() {
        return tipo_zona;
    }

    public void setTipo_zona(String tipo_zona) {
        this.tipo_zona = tipo_zona;
    }

    public String getDescripcion_zona() {
        return descripcion_zona;
    }

    public void setDescripcion_zona(String descripcion_zona) {
        this.descripcion_zona = descripcion_zona;
    }

    public String getNum_via_procesal() {
        return num_via_procesal;
    }

    public void setNum_via_procesal(String num_via_procesal) {
        this.num_via_procesal = num_via_procesal;
    }

    public String getTipo_via_procesal() {
        return tipo_via_procesal;
    }

    public void setTipo_via_procesal(String tipo_via_procesal) {
        this.tipo_via_procesal = tipo_via_procesal;
    }

    public String getDescripcion_via_procesal() {
        return descripcion_via_procesal;
    }

    public void setDescripcion_via_procesal(String descripcion_via_procesal) {
        this.descripcion_via_procesal = descripcion_via_procesal;
    }

    public String getNum_zona_procesal() {
        return num_zona_procesal;
    }

    public void setNum_zona_procesal(String num_zona_procesal) {
        this.num_zona_procesal = num_zona_procesal;
    }

    public String getTipo_zona_procesal() {
        return tipo_zona_procesal;
    }

    public void setTipo_zona_procesal(String tipo_zona_procesal) {
        this.tipo_zona_procesal = tipo_zona_procesal;
    }

    public String getDescripcion_zona_procesal() {
        return descripcion_zona_procesal;
    }

    public void setDescripcion_zona_procesal(String descripcion_zona_procesal) {
        this.descripcion_zona_procesal = descripcion_zona_procesal;
    }

    public String getVia_procesal() {
        return via_procesal;
    }

    public void setVia_procesal(String via_procesal) {
        this.via_procesal = via_procesal;
    }

    public String getZona_procesal() {
        return zona_procesal;
    }

    public void setZona_procesal(String zona_procesal) {
        this.zona_procesal = zona_procesal;
    }
    
    /*
    public String getVia() {
        return via;
    }

    public void setVia(String via) {
        this.via = via;
    }

    public String getVia_procesal() {
        return via_procesal;
    }

    public void setVia_procesal(String via_procesal) {
        this.via_procesal = via_procesal;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getZona_procesal() {
        return zona_procesal;
    }

    public void setZona_procesal(String zona_procesal) {
        this.zona_procesal = zona_procesal;
    }
    */
    public String getIdTipoSolicitanteReclamoT() {
        return idTipoSolicitanteReclamoT;
    }

    public void setIdTipoSolicitanteReclamoT(String idTipoSolicitanteReclamoT) {
        this.idTipoSolicitanteReclamoT = idTipoSolicitanteReclamoT;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getTitularSuministro() {
        return titularSuministro;
    }

    public void setTitularSuministro(String titularSuministro) {
        this.titularSuministro = titularSuministro;
    }

    public String getVia() {
        return via;
    }

    public void setVia(String via) {
        this.via = via;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    } 

    public String getDireccion_procesal() {
        return direccion_procesal;
    }

    public void setDireccion_procesal(String direccion_procesal) {
        this.direccion_procesal = direccion_procesal;
    }
    
}
