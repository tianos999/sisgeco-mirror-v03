/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author Roberto Carlos
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_Problemas_Para_Finalizar.buscar_problemas_para_finalizar",
        query = "select * from sp_mac_problemas_para_finalizar(?,?,?,?,?);",
        resultSetMapping = "mappingProblemasParaFinalizar")
@SqlResultSetMapping(name = "mappingProblemasParaFinalizar", entities = {
	    @EntityResult(entityClass = TableBeanBinding_Problemas_Para_Finalizar.class)})    
public class TableBeanBinding_Problemas_Para_Finalizar implements Serializable{
                
    private Integer id_provincia;
    private Integer id_distrito;
    private Long num_inscripcion; 
    @Id
    private Long id_corr_tb_problemas;
    private String fecha_problema;    
    private String fecha_registro_conformidad_realizada;    
    private int dias_transcurridos_conformidad_notificada;    
    
    public TableBeanBinding_Problemas_Para_Finalizar() {
    }

    public Integer getId_provincia() {
        return id_provincia;
    }

    public void setId_provincia(Integer id_provincia) {
        this.id_provincia = id_provincia;
    }

    public Integer getId_distrito() {
        return id_distrito;
    }

    public void setId_distrito(Integer id_distrito) {
        this.id_distrito = id_distrito;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public Long getId_corr_tb_problemas() {
        return id_corr_tb_problemas;
    }

    public void setId_corr_tb_problemas(Long id_corr_tb_problemas) {
        this.id_corr_tb_problemas = id_corr_tb_problemas;
    }

    public String getFecha_problema() {
        return fecha_problema;
    }

    public void setFecha_problema(String fecha_problema) {
        this.fecha_problema = fecha_problema;
    }
    
    public String getFecha_registro_conformidad_realizada() {
        return fecha_registro_conformidad_realizada;
    }

    public void setFecha_registro_conformidad_realizada(String fecha_registro_conformidad_realizada) {
        this.fecha_registro_conformidad_realizada = fecha_registro_conformidad_realizada;
    }
        
    public int getDias_transcurridos_conformidad_notificada() {
        return dias_transcurridos_conformidad_notificada;
    }

    public void setDias_transcurridos_conformidad_notificada(int dias_transcurridos_conformidad_notificada) {
        this.dias_transcurridos_conformidad_notificada = dias_transcurridos_conformidad_notificada;
    }    
}
