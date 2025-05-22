/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class TO_RespuestaOseSunat implements Serializable{
    private int tipo_de_comprobante;
    private String serie_documento;
    private String numero_documento;
    private String enlace;
    private boolean aceptada_por_sunat;
    private String sunat_description;
    private String sunat_note;
    private int sunat_responsecode;
    private String sunat_soap_error;
    private String enlace_del_pdf;
    private String enlace_del_xml;
    private String enlace_del_cdr;
    private Long id_corr_comprobante;

    public TO_RespuestaOseSunat() {
    }

    public int getTipo_de_comprobante() {
        return tipo_de_comprobante;
    }

    public void setTipo_de_comprobante(int tipo_de_comprobante) {
        this.tipo_de_comprobante = tipo_de_comprobante;
    }

    public String getSerie_documento() {
        return serie_documento;
    }

    public void setSerie_documento(String serie_documento) {
        this.serie_documento = serie_documento;
    }

    public String getNumero_documento() {
        return numero_documento;
    }

    public void setNumero_documento(String numero_documento) {
        this.numero_documento = numero_documento;
    }

    public String getEnlace() {
        return enlace;
    }

    public void setEnlace(String enlace) {
        this.enlace = enlace;
    }

    public boolean getAceptada_por_sunat() {
        return aceptada_por_sunat;
    }

    public void setAceptada_por_sunat(boolean aceptada_por_sunat) {
        this.aceptada_por_sunat = aceptada_por_sunat;
    }

    public String getSunat_description() {
        return sunat_description;
    }

    public void setSunat_description(String sunat_description) {
        this.sunat_description = sunat_description;
    }

    public String getSunat_note() {
        return sunat_note;
    }

    public void setSunat_note(String sunat_note) {
        this.sunat_note = sunat_note;
    }

    public int getSunat_responsecode() {
        return sunat_responsecode;
    }

    public void setSunat_responsecode(int sunat_responsecode) {
        this.sunat_responsecode = sunat_responsecode;
    }

    public String getSunat_soap_error() {
        return sunat_soap_error;
    }

    public void setSunat_soap_error(String sunat_soap_error) {
        this.sunat_soap_error = sunat_soap_error;
    }

    public String getEnlace_del_pdf() {
        return enlace_del_pdf;
    }

    public void setEnlace_del_pdf(String enlace_del_pdf) {
        this.enlace_del_pdf = enlace_del_pdf;
    }

    public String getEnlace_del_xml() {
        return enlace_del_xml;
    }

    public void setEnlace_del_xml(String enlace_del_xml) {
        this.enlace_del_xml = enlace_del_xml;
    }

    public String getEnlace_del_cdr() {
        return enlace_del_cdr;
    }

    public void setEnlace_del_cdr(String enlace_del_cdr) {
        this.enlace_del_cdr = enlace_del_cdr;
    }

    public Long getId_corr_comprobante() {
        return id_corr_comprobante;
    }

    public void setId_corr_comprobante(Long id_corr_comprobante) {
        this.id_corr_comprobante = id_corr_comprobante;
    }
    
}
