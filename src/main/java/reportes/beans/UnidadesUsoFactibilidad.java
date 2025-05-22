/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reportes.beans;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author test
 */
public class UnidadesUsoFactibilidad implements Serializable{

    BigInteger id_fact_uu;
    BigInteger num_factibilidad;
    String descripcion_uu;
    BigInteger id_cat;
    String desc_cat;
    String id_ciiu;
    String desc_ciiu;

    public UnidadesUsoFactibilidad() {
    }

    public String getDesc_cat() {
        return desc_cat;
    }

    public void setDesc_cat(String desc_cat) {
        this.desc_cat = desc_cat;
    }

    public String getDesc_ciiu() {
        return desc_ciiu;
    }

    public void setDesc_ciiu(String desc_ciiu) {
        this.desc_ciiu = desc_ciiu;
    }

    public String getDescripcion_uu() {
        return descripcion_uu;
    }

    public void setDescripcion_uu(String descripcion_uu) {
        this.descripcion_uu = descripcion_uu;
    }

    public BigInteger getId_cat() {
        return id_cat;
    }

    public void setId_cat(BigInteger id_cat) {
        this.id_cat = id_cat;
    }

    public String getId_ciiu() {
        return id_ciiu;
    }

    public void setId_ciiu(String id_ciiu) {
        this.id_ciiu = id_ciiu;
    }

    public BigInteger getId_fact_uu() {
        return id_fact_uu;
    }

    public void setId_fact_uu(BigInteger id_fact_uu) {
        this.id_fact_uu = id_fact_uu;
    }

    public BigInteger getNum_factibilidad() {
        return num_factibilidad;
    }

    public void setNum_factibilidad(BigInteger num_factibilidad) {
        this.num_factibilidad = num_factibilidad;
    }
}
