/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reportes.beans;

import helperWeb.HelperCadenas;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author jacosta
 */
public class Reporte_SolicitudServicios implements Serializable {

    private BigInteger num_soli;
    private BigInteger num_inscri;
    private BigDecimal igv;
    private String fec_soli;
    private String cod_catast;
    private String id_medi;
    private String obser;
    private String operador;
    private String id_clase_act;
    private String num_servic;
    private String descrip_serv;
    private String direcc;
    private String fono;
    private String nom_via;
    private String nom_zona;
    private String tipo_docu;
    private String cod_cliente;
    private String dato_pers_clien;
    private String precios;
    private String cantidades;
    private BigInteger time_atencion;
    private String establecimiento;
    private String id_estado_atencion_t;
    private String estado_atencion;
    private String num_recibo_colateral;
    private BigInteger oficio_numero;
    private Integer oficio_anio;

    public Reporte_SolicitudServicios() {
    }

    public String getCod_catast() {
        return cod_catast;
    }

    public void setCod_catast(String cod_catast) {
        this.cod_catast = cod_catast;
    }

    public String getCod_cliente() {
        return cod_cliente;
    }

    public void setCod_cliente(String cod_cliente) {
        this.cod_cliente = cod_cliente;
    }

    public String getDato_pers_clien() {
        return dato_pers_clien;
    }

    public void setDato_pers_clien(String dato_pers_clien) {
        this.dato_pers_clien = dato_pers_clien;
    }

    public String getDescrip_serv() {
        return descrip_serv;
    }

    public void setDescrip_serv(String descrip_serv) {
        this.descrip_serv = HelperCadenas.convierteEnterHtml(descrip_serv);
    }

    public String getDirecc() {
        return direcc;
    }

    public void setDirecc(String direcc) {
        this.direcc = direcc;
    }

    public String getFec_soli() {
        return fec_soli;
    }

    public void setFec_soli(String fec_soli) {
        this.fec_soli = fec_soli;
    }

    public String getFono() {
        return fono;
    }

    public void setFono(String fono) {
        this.fono = fono;
    }

    public String getId_medi() {
        return id_medi;
    }

    public void setId_medi(String id_medi) {
        this.id_medi = id_medi;
    }

    public String getNom_via() {
        return nom_via;
    }

    public void setNom_via(String nom_via) {
        this.nom_via = nom_via;
    }

    public String getNom_zona() {
        return nom_zona;
    }

    public void setNom_zona(String nom_zona) {
        this.nom_zona = nom_zona;
    }

    public BigInteger getNum_inscri() {
        return num_inscri;
    }

    public void setNum_inscri(BigInteger num_inscri) {
        this.num_inscri = num_inscri;
    }

    public String getNum_servic() {
        return num_servic;
    }

    public void setNum_servic(String num_servic) {
        this.num_servic = HelperCadenas.convierteEnterHtml(num_servic);
    }

    public BigInteger getNum_soli() {
        return num_soli;
    }

    public void setNum_soli(BigInteger num_soli) {
        this.num_soli = num_soli;
    }

    public String getObser() {
        return obser;
    }

    public void setObser(String obser) {
        this.obser = obser;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }

    public BigInteger getTime_atencion() {
        return time_atencion;
    }

    public void setTime_atencion(BigInteger time_atencion) {
        this.time_atencion = time_atencion;
    }

    public String getTipo_docu() {
        return tipo_docu;
    }

    public void setTipo_docu(String tipo_docu) {
        this.tipo_docu = tipo_docu;
    }

    public String getEstablecimiento() {
        return establecimiento;
    }

    public void setEstablecimiento(String establecimiento) {
        this.establecimiento = establecimiento;
    }

    public String getCantidades() {
        return cantidades;
    }

    public void setCantidades(String cantidades) {
        this.cantidades = HelperCadenas.convierteEnterHtml(cantidades);
    }

    public void setPrecios(String precios) {
        this.precios = HelperCadenas.convierteEnterHtml(precios);
    }

    public String getPrecios() {
        return precios;
    }

    public String getId_estado_atencion_t() {
        return id_estado_atencion_t;
    }

    public void setId_estado_atencion_t(String id_estado_atencion_t) {
        this.id_estado_atencion_t = id_estado_atencion_t;
    }

    public String getEstado_atencion() {
        return estado_atencion;
    }

    public void setEstado_atencion(String estado_atencion) {
        this.estado_atencion = estado_atencion;
    }

    public BigDecimal getIgv() {
        return igv;
    }

    public void setIgv(BigDecimal igv) {
        this.igv = igv;
    }

    public String getNum_recibo_colateral() {
        return num_recibo_colateral;
    }

    public void setNum_recibo_colateral(String num_recibo_colateral) {
        this.num_recibo_colateral = num_recibo_colateral;
    }

    public Integer getOficio_anio() {
        return oficio_anio;
    }

    public void setOficio_anio(Integer oficio_anio) {
        this.oficio_anio = oficio_anio;
    }

    public BigInteger getOficio_numero() {
        return oficio_numero;
    }

    public void setOficio_numero(BigInteger oficio_numero) {
        this.oficio_numero = oficio_numero;
    }

    public String getId_clase_act() {
        return id_clase_act;
    }

    public void setId_clase_act(String id_clase_act) {
        this.id_clase_act = HelperCadenas.convierteEnterHtml(id_clase_act);
    }
    
    
}