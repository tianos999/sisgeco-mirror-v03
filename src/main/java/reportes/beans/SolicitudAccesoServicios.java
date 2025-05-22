/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reportes.beans;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import javax.persistence.Transient;

/**
 *
 * @author pablojesus
 */
public class SolicitudAccesoServicios implements Serializable {

    private BigInteger numsolicitud;
    private Date fecha;
    private String num_partida_registral;
    private String prov_sol;
    private String distr_sol;
    private String nombre_sol;
    private String tipo_doc_sol;
    private String cod_sol;
    private String via_sol;
    private String zona_sol;
    private String num_mun_sol;
    private String mzn_sol;
    private String lote_sol;
    private String prov_rep;
    private String dist_rep;
    private String nombre_rep;
    private String tipo_doc_rep;
    private String cod_rep;
    private String via_rep;
    private String zona_rep;
    private String mzn_rep;
    private String num_munic_rep;
    private String lote_rep;
    private String prov_pre;
    private String dist_pre;
    private String via_pre;
    private String zona_pre;
    private String mzn_pre;
    private String num_munic_pre;
    private String lote_pre;
    private String tipo_servicio;
    private String categoria;
    private String referencia_r;
    private String establecimiento;
    private String id_estado_atencion_t;
    private String estado_atencion;
    private int id_prov;
    private int id_dist;
    private String num_recibo_colateral;
    private String cod_catastral;
    private BigInteger num_inscripcion;
    private String operador;
    @Transient
    private List<DatosAdjuntosSolicitud> listaDatosAdjuntosSolicitud;

    public SolicitudAccesoServicios() {
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getCod_rep() {
        return cod_rep;
    }

    public void setCod_rep(String cod_rep) {
        this.cod_rep = cod_rep;
    }

    public String getCod_sol() {
        return cod_sol;
    }

    public void setCod_sol(String cod_sol) {
        this.cod_sol = cod_sol;
    }

    public String getDist_pre() {
        return dist_pre;
    }

    public void setDist_pre(String dist_pre) {
        this.dist_pre = dist_pre;
    }

    public String getDist_rep() {
        return dist_rep;
    }

    public void setDist_rep(String dist_rep) {
        this.dist_rep = dist_rep;
    }

    public String getDistr_sol() {
        return distr_sol;
    }

    public void setDistr_sol(String distr_sol) {
        this.distr_sol = distr_sol;
    }

    public Date getFecha() {

        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getLote_pre() {
        return lote_pre;
    }

    public void setLote_pre(String lote_pre) {
        this.lote_pre = lote_pre;
    }

    public String getLote_rep() {
        return lote_rep;
    }

    public void setLote_rep(String lote_rep) {
        this.lote_rep = lote_rep;
    }

    public String getNum_munic_pre() {
        return num_munic_pre;
    }

    public void setNum_munic_pre(String num_munic_pre) {
        this.num_munic_pre = num_munic_pre;
    }

    public String getLote_sol() {
        return lote_sol;
    }

    public String getNum_munic_rep() {
        return num_munic_rep;
    }

    public void setNum_munic_rep(String num_munic_rep) {
        this.num_munic_rep = num_munic_rep;
    }

    public void setLote_sol(String lote_sol) {
        this.lote_sol = lote_sol;
    }

    public String getMzn_pre() {
        return mzn_pre;
    }

    public void setMzn_pre(String mzn_pre) {
        this.mzn_pre = mzn_pre;
    }

    public String getMzn_rep() {
        return mzn_rep;
    }

    public void setMzn_rep(String mzn_rep) {
        this.mzn_rep = mzn_rep;
    }

    public String getMzn_sol() {
        return mzn_sol;
    }

    public void setMzn_sol(String mzn_sol) {
        this.mzn_sol = mzn_sol;
    }

    public String getNombre_rep() {
        return nombre_rep;
    }

    public void setNombre_rep(String nombre_rep) {
        this.nombre_rep = nombre_rep;
    }

    public String getNombre_sol() {
        return nombre_sol;
    }

    public void setNombre_sol(String nombre_sol) {
        this.nombre_sol = nombre_sol;
    }

    public String getNum_mun_sol() {
        return num_mun_sol;
    }

    public void setNum_mun_sol(String num_mun_sol) {
        this.num_mun_sol = num_mun_sol;
    }

    public String getNum_partida_registral() {
        return num_partida_registral;
    }

    public void setNum_partida_registral(String num_partida_registral) {
        this.num_partida_registral = num_partida_registral;
    }

    public BigInteger getNumsolicitud() {
        return numsolicitud;
    }

    public void setNumsolicitud(BigInteger numsolicitud) {
        this.numsolicitud = numsolicitud;
    }

    public String getProv_pre() {
        return prov_pre;
    }

    public void setProv_pre(String prov_pre) {
        this.prov_pre = prov_pre;
    }

    public String getProv_rep() {
        return prov_rep;
    }

    public void setProv_rep(String prov_rep) {
        this.prov_rep = prov_rep;
    }

    public String getProv_sol() {
        return prov_sol;
    }

    public void setProv_sol(String prov_sol) {
        this.prov_sol = prov_sol;
    }

    public String getReferencia_r() {
        return referencia_r;
    }

    public void setReferencia_r(String referencia_r) {
        this.referencia_r = referencia_r;
    }

    public String getTipo_doc_rep() {
        return tipo_doc_rep;
    }

    public void setTipo_doc_rep(String tipo_doc_rep) {
        this.tipo_doc_rep = tipo_doc_rep;
    }

    public String getTipo_doc_sol() {
        return tipo_doc_sol;
    }

    public void setTipo_doc_sol(String tipo_doc_sol) {
        this.tipo_doc_sol = tipo_doc_sol;
    }

    public String getTipo_servicio() {
        return tipo_servicio;
    }

    public void setTipo_servicio(String tipo_servicio) {
        this.tipo_servicio = tipo_servicio;
    }

    public String getVia_pre() {
        return via_pre;
    }

    public void setVia_pre(String via_pre) {
        this.via_pre = via_pre;
    }

    public String getVia_rep() {
        return via_rep;
    }

    public void setVia_rep(String via_rep) {
        this.via_rep = via_rep;
    }

    public String getVia_sol() {
        return via_sol;
    }

    public void setVia_sol(String via_sol) {
        this.via_sol = via_sol;
    }

    public String getZona_pre() {
        return zona_pre;
    }

    public void setZona_pre(String zona_pre) {
        this.zona_pre = zona_pre;
    }

    public String getZona_rep() {
        return zona_rep;
    }

    public void setZona_rep(String zona_rep) {
        this.zona_rep = zona_rep;
    }

    public String getZona_sol() {
        return zona_sol;
    }

    public void setZona_sol(String zona_sol) {
        this.zona_sol = zona_sol;
    }

    public String getEstablecimiento() {
        return establecimiento;
    }

    public void setEstablecimiento(String establecimiento) {
        this.establecimiento = establecimiento;
    }

    public int getId_dist() {
        return id_dist;
    }

    public void setId_dist(int id_dist) {
        this.id_dist = id_dist;
    }

    public int getId_prov() {
        return id_prov;
    }

    public void setId_prov(int id_prov) {
        this.id_prov = id_prov;
    }

    public String getEstado_atencion() {
        return estado_atencion;
    }

    public void setEstado_atencion(String estado_atencion) {
        this.estado_atencion = estado_atencion;
    }

    public String getId_estado_atencion_t() {
        return id_estado_atencion_t;
    }

    public void setId_estado_atencion_t(String id_estado_atencion_t) {
        this.id_estado_atencion_t = id_estado_atencion_t;
    }

    public List<DatosAdjuntosSolicitud> getListaDatosAdjuntosSolicitud() {
        return listaDatosAdjuntosSolicitud;
    }

    public void setListaDatosAdjuntosSolicitud(List<DatosAdjuntosSolicitud> listaDatosAdjuntosSolicitud) {
        this.listaDatosAdjuntosSolicitud = listaDatosAdjuntosSolicitud;
    }

    public String getNum_recibo_colateral() {
        return num_recibo_colateral;
    }

    public void setNum_recibo_colateral(String num_recibo_colateral) {
        this.num_recibo_colateral = num_recibo_colateral;
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public BigInteger getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(BigInteger num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }

}
