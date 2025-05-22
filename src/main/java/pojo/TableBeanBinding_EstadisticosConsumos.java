/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import java.math.BigInteger;
/**
 *
 * @author Vanessa
 */
public class TableBeanBinding_EstadisticosConsumos implements Serializable{

    public TableBeanBinding_EstadisticosConsumos() {
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public int getDistrito() {
        return distrito;
    }

    public void setDistrito(int distrito) {
        this.distrito = distrito;
    }

    public String getEstado_cliente() {
        return estado_cliente;
    }

    public void setEstado_cliente(String estado_cliente) {
        this.estado_cliente = estado_cliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigInteger getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(BigInteger num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public String getPer_fin_usuario() {
        return per_fin_usuario;
    }

    public void setPer_fin_usuario(String per_fin_usuario) {
        this.per_fin_usuario = per_fin_usuario;
    }

    public String getPer_ini_usuario() {
        return per_ini_usuario;
    }

    public void setPer_ini_usuario(String per_ini_usuario) {
        this.per_ini_usuario = per_ini_usuario;
    }

    public String getProb_subregistro() {
        return prob_subregistro;
    }

    public void setProb_subregistro(String prob_subregistro) {
        this.prob_subregistro = prob_subregistro;
    }

    public int getProvincia() {
        return provincia;
    }

    public void setProvincia(int provincia) {
        this.provincia = provincia;
    }

    public boolean isReclamo_actual() {
        return reclamo_actual;
    }

    public void setReclamo_actual(boolean reclamo_actual) {
        this.reclamo_actual = reclamo_actual;
    }

    public String getSituacion_con() {
        return situacion_con;
    }

    public void setSituacion_con(String situacion_con) {
        this.situacion_con = situacion_con;
    }
  
     
    private BigInteger num_inscripcion;
    private String cod_catastral;
    private String nombre;
    private boolean reclamo_actual;
    private String situacion_con;
    private String estado_cliente;
    private String per_ini_usuario;
    private String per_fin_usuario;
    private String prob_subregistro;
    private int provincia;
    private int distrito;
}
