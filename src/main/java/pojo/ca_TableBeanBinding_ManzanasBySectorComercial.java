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
public class ca_TableBeanBinding_ManzanasBySectorComercial implements Serializable, Comparable<ca_TableBeanBinding_ManzanasBySectorComercial>{

    public ca_TableBeanBinding_ManzanasBySectorComercial() {
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getDescManzana() {
        return descManzana;
    }

    public void setDescManzana(String descManzana) {
        this.descManzana = descManzana;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescSectorComercial() {
        return descSectorComercial;
    }

    public void setDescSectorComercial(String descSectorComercial) {
        this.descSectorComercial = descSectorComercial;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(Integer idManzana) {
        this.idManzana = idManzana;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(Integer idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
    }
    
    private Integer idManzana;
    private Integer idSectorComercial;
    private Integer idProvincia;
    private Integer idDistrito;
    private String descProvincia;
    private String descDistrito;
    private String descManzana;
    private String descSectorComercial;

    @Override
    public int compareTo(ca_TableBeanBinding_ManzanasBySectorComercial o) {
        return (this.idProvincia*100000+this.idDistrito*10000+this.idSectorComercial*1000+this.idManzana)-(o.idProvincia*100000+o.idDistrito*10000+o.idSectorComercial*1000+o.idManzana);
    }
}
