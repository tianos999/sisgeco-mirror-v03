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
public class ca_TableBeanBinding_ViasByProvinciaDistrito implements Serializable, Comparable<ca_TableBeanBinding_ViasByProvinciaDistrito> {

    public ca_TableBeanBinding_ViasByProvinciaDistrito() {
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescVia() {
        return descVia;
    }

    public void setDescVia(String descVia) {
        this.descVia = descVia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdTipoVia() {
        return idTipoVia;
    }

    public void setIdTipoVia(String idTipoVia) {
        this.idTipoVia = idTipoVia;
    }

    public Integer getIdVia() {
        return idVia;
    }

    public void setIdVia(Integer idVia) {
        this.idVia = idVia;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    private Integer numVia;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer idVia;
    private String idTipoVia;
    private String descVia;
    private String descProvincia;
    private String descDistrito;

    @Override
    public int compareTo(ca_TableBeanBinding_ViasByProvinciaDistrito o) {
        return (this.idProvincia*100000+this.idDistrito*10000+this.idVia)-(o.idProvincia*100000+o.idDistrito*10000+o.idVia);
    }
}
