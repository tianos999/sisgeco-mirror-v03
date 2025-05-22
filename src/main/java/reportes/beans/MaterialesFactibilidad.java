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
public class MaterialesFactibilidad implements Serializable{

    BigInteger id_fact_mat;
    BigInteger num_factibilidad;
    Double ppto_cantidad;
    String id_mat_dia;
    String desc_mat_dia;
    String id_mat_mat;
    String desc_mat_mat;
    Integer id_material_conexion;
    String unimed_material_conexion;
    String descripcion_material_conexion;
    Character tipo_conexion;
    
    public MaterialesFactibilidad(){
        
    }
    public String getDesc_mat_dia() {
        return desc_mat_dia;
    }

    public void setDesc_mat_dia(String desc_mat_dia) {
        this.desc_mat_dia = desc_mat_dia;
    }

    public String getDesc_mat_mat() {
        return desc_mat_mat;
    }

    public void setDesc_mat_mat(String desc_mat_mat) {
        this.desc_mat_mat = desc_mat_mat;
    }

    public String getDescripcion_material_conexion() {
        return descripcion_material_conexion;
    }

    public void setDescripcion_material_conexion(String descripcion_material_conexion) {
        this.descripcion_material_conexion = descripcion_material_conexion;
    }

    public BigInteger getId_fact_mat() {
        return id_fact_mat;
    }

    public void setId_fact_mat(BigInteger id_fact_mat) {
        this.id_fact_mat = id_fact_mat;
    }

    public String getId_mat_dia() {
        return id_mat_dia;
    }

    public void setId_mat_dia(String id_mat_dia) {
        this.id_mat_dia = id_mat_dia;
    }

    public String getId_mat_mat() {
        return id_mat_mat;
    }

    public void setId_mat_mat(String id_mat_mat) {
        this.id_mat_mat = id_mat_mat;
    }

    public Integer getId_material_conexion() {
        return id_material_conexion;
    }

    public void setId_material_conexion(Integer id_material_conexion) {
        this.id_material_conexion = id_material_conexion;
    }

    public BigInteger getNum_factibilidad() {
        return num_factibilidad;
    }

    public void setNum_factibilidad(BigInteger num_factibilidad) {
        this.num_factibilidad = num_factibilidad;
    }

    public Double getPpto_cantidad() {
        return ppto_cantidad;
    }

    public void setPpto_cantidad(Double ppto_cantidad) {
        this.ppto_cantidad = ppto_cantidad;
    }

    public Character getTipo_conexion() {
        return tipo_conexion;
    }

    public void setTipo_conexion(Character tipo_conexion) {
        this.tipo_conexion = tipo_conexion;
    }

    public String getUnimed_material_conexion() {
        return unimed_material_conexion;
    }

    public void setUnimed_material_conexion(String unimed_material_conexion) {
        this.unimed_material_conexion = unimed_material_conexion;
    }
    
}
