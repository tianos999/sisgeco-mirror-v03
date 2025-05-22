/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author eyler cruz
 */
public class DatosQuejaSolicitante implements Serializable{

    private String idTipoDocumentoSolicitanteT;
    private String idSolicitante;    
    private String digitoVerificadorSolicitante;    
    private String apellidoPaternoSolicitante;
    private String apellidoMaternoSolicitante;
    private String nombreSolicitante;
    private String emailSolicitante;
    private String telefonoCelularSolicitante;
    private String telefonoFijoSolicitante;
    private String razon_social;    
    private Integer id_provincia;
    private Integer id_distrito;    
    private Integer num_via;
    private String tipo_via;
    private String descripcion_via;
    private String via;
    private Integer num_zona;
    private String tipo_zona;
    private String descripcion_zona;
    private String zona;
    private String manzana;
    private String lote;
    private String numero;
    private String direccion_solicitante;
    private Integer id_provincia_procesal;
    private Integer id_distrito_procesal;    
    private Integer num_via_procesal;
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
    
    public DatosQuejaSolicitante() {
    }

    public String getNombreCompleto(int orden) { //1: nom + aP + aM, 2: aP + aM + nom 
        String aP = this.apellidoPaternoSolicitante == null || this.apellidoPaternoSolicitante.trim().isEmpty() ? "" : " " + this.apellidoPaternoSolicitante.trim();
        String aM = this.apellidoMaternoSolicitante == null || this.apellidoMaternoSolicitante.trim().isEmpty() ? "" : " " + this.apellidoMaternoSolicitante.trim();
        return orden == 1 ? this.nombreSolicitante + aP + aM : aP + aM + this.nombreSolicitante;
    }

    public String getApellidoMaternoSolicitante() {
        return apellidoMaternoSolicitante;
    }

    public void setApellidoMaternoSolicitante(String apellidoMaternoSolicitante) {
        this.apellidoMaternoSolicitante = apellidoMaternoSolicitante;
    }

    public String getApellidoPaternoSolicitante() {
        return apellidoPaternoSolicitante;
    }

    public void setApellidoPaternoSolicitante(String apellidoPaternoSolicitante) {
        this.apellidoPaternoSolicitante = apellidoPaternoSolicitante;
    }

    public String getCelular_procesal() {
        return celular_procesal;
    }

    public void setCelular_procesal(String celular_procesal) {
        this.celular_procesal = celular_procesal;
    }

    public String getEmailSolicitante() {
        return emailSolicitante;
    }

    public void setEmailSolicitante(String emailSolicitante) {
        this.emailSolicitante = emailSolicitante;
    }

    public String getEmail_procesal() {
        return email_procesal;
    }

    public void setEmail_procesal(String email_procesal) {
        this.email_procesal = email_procesal;
    }

    public String getIdSolicitante() {
        return idSolicitante;
    }

    public void setIdSolicitante(String idSolicitante) {
        this.idSolicitante = idSolicitante;
    }

    public String getDigitoVerificadorSolicitante() {
        return digitoVerificadorSolicitante;
    }

    public void setDigitoVerificadorSolicitante(String digitoVerificadorSolicitante) {
        this.digitoVerificadorSolicitante = digitoVerificadorSolicitante;
    }
    
    public String getIdTipoDocumentoSolicitanteT() {
        return idTipoDocumentoSolicitanteT;
    }

    public void setIdTipoDocumentoSolicitanteT(String idTipoDocumentoSolicitanteT) {
        this.idTipoDocumentoSolicitanteT = idTipoDocumentoSolicitanteT;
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

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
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

    public String getTelefonoCelularSolicitante() {
        return telefonoCelularSolicitante;
    }

    public void setTelefonoCelularSolicitante(String telefonoCelularSolicitante) {
        this.telefonoCelularSolicitante = telefonoCelularSolicitante;
    }

    public String getTelefonoFijoSolicitante() {
        return telefonoFijoSolicitante;
    }

    public void setTelefonoFijoSolicitante(String telefonoFijoSolicitante) {
        this.telefonoFijoSolicitante = telefonoFijoSolicitante;
    }
    
    public Integer getNum_via() {
        return num_via;
    }

    public void setNum_via(Integer num_via) {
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

    public Integer getNum_zona() {
        return num_zona;
    }

    public void setNum_zona(Integer num_zona) {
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

    public Integer getNum_via_procesal() {
        return num_via_procesal;
    }

    public void setNum_via_procesal(Integer num_via_procesal) {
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

    public String getDireccion_solicitante() {
        return direccion_solicitante;
    }

    public void setDireccion_solicitante(String direccion_solicitante) {
        this.direccion_solicitante = direccion_solicitante;
    }
    
}
