/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author martin
 */
package pojo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Tb_Global {

    private static Logger verlog = LoggerFactory.getLogger(Tb_Global.class);

    public Tb_Global() {
    }
    private int id_provincia, id_distrito, ciclo, anio, mes, total_recibos;
    private String desc_provincia, desc_distrito;

    public static Logger getVerlog() {
        return verlog;
    }

    public static void setVerlog(Logger verlog) {
        Tb_Global.verlog = verlog;
    }

    public int getId_provincia() {
        return id_provincia;
    }

    public void setId_provincia(int id_provincia) {
        this.id_provincia = id_provincia;
    }

    public int getId_distrito() {
        return id_distrito;
    }

    public void setId_distrito(int id_distrito) {
        this.id_distrito = id_distrito;
    }

    public int getCiclo() {
        return ciclo;
    }

    public void setCiclo(int ciclo) {
        this.ciclo = ciclo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public String getDesc_provincia() {
        return desc_provincia;
    }

    public void setDesc_provincia(String desc_provincia) {
        this.desc_provincia = desc_provincia;
    }

    public String getDesc_distrito() {
        return desc_distrito;
    }

    public void setDesc_distrito(String desc_distrito) {
        this.desc_distrito = desc_distrito;
    }

    public int getTotal_recibos() {
        return total_recibos;
    }

    public void setTotal_recibos(int total_recibos) {
        this.total_recibos = total_recibos;
    }
}
