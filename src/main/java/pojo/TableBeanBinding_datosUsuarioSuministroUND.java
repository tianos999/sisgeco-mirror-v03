/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author papu
 */

@Entity
@NamedNativeQuery(name = "TableBeanBinding_UsuarioUND.buscar_cliente_vma",
        query = "select * from sp_obtener_datos_usuario_und_x_suministro(?);",
        resultSetMapping = "mappingUsuarioUND")
@SqlResultSetMapping(name = "mappingUsuarioUND", entities = {
	    @EntityResult(entityClass = TableBeanBinding_datosUsuarioSuministroUND.class)})    

public class TableBeanBinding_datosUsuarioSuministroUND implements Serializable {
    
    @Id
    private Long num_und; 
    private String ciiu_descripcion;
    private String fecha_inspeccion_s;
    private Long suministro;
    private String titular;
    private String direccion;
    private String parametros_anexo1;
    private BigDecimal factor_ajuste_total;
    private String parametros_anexo2;
    private String fecha_muestra;
    private String mes_a_facturar; 
    private String nombre_comercial;

    public TableBeanBinding_datosUsuarioSuministroUND() {
    }
    
    public Long getNum_und() {
        return num_und;
    }

    public void setNum_und(Long num_und) {
        this.num_und = num_und;
    }

    public String getCiiu_descripcion() {
        return ciiu_descripcion;
    }

    public void setCiiu_descripcion(String ciiu_descripcion) {
        this.ciiu_descripcion = ciiu_descripcion;
    }

    public String getFecha_inspeccion_s() {
        return fecha_inspeccion_s;
    }

    public void setFecha_inspeccion_s(String fecha_inspeccion_s) {
        this.fecha_inspeccion_s = fecha_inspeccion_s;
    }

    public Long getSuministro() {
        return suministro;
    }

    public void setSuministro(Long suministro) {
        this.suministro = suministro;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getParametros_anexo1() {
        return parametros_anexo1;
    }

    public void setParametros_anexo1(String parametros_anexo1) {
        this.parametros_anexo1 = parametros_anexo1;
    }

    public BigDecimal getFactor_ajuste_total() {
        return factor_ajuste_total;
    }

    public void setFactor_ajuste_total(BigDecimal factor_ajuste_total) {
        this.factor_ajuste_total = factor_ajuste_total;
    }

    public String getParametros_anexo2() {
        return parametros_anexo2;
    }

    public void setParametros_anexo2(String parametros_anexo2) {
        this.parametros_anexo2 = parametros_anexo2;
    }

    public String getFecha_muestra() {
        return fecha_muestra;
    }

    public void setFecha_muestra(String fecha_muestra) {
        this.fecha_muestra = fecha_muestra;
    }

    public String getMes_a_facturar() {
        return mes_a_facturar;
    }

    public void setMes_a_facturar(String mes_a_facturar) {
        this.mes_a_facturar = mes_a_facturar;
    }

    public String getNombre_comercial() {
        return nombre_comercial;
    }

    public void setNombre_comercial(String nombre_comercial) {
        this.nombre_comercial = nombre_comercial;
    }
    
    

}
