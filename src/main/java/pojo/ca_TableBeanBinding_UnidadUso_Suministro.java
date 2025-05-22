/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "ca_TableBeanBinding_UnidadUso_Suministro.getUnidadUsoSuministros",
query = "select * from sp_ca_unidaduso_suministro(?)",
resultSetMapping = "mappingMedidcionDataUnidadUSoSuministros")
@SqlResultSetMapping(name = "mappingMedidcionDataUnidadUSoSuministros", entities = {
    @EntityResult(entityClass = ca_TableBeanBinding_UnidadUso_Suministro.class, fields = {
        @FieldResult(name = "num_unidad", column = "num_unidad"),
        @FieldResult(name = "id_ambito", column = "id_ambito"),
        @FieldResult(name = "categoria", column = "categoria"),
        @FieldResult(name = "subcategoria", column = "subcategoria"),
        @FieldResult(name = "id_tipo_consumo", column = "id_tipo_consumo"),
        @FieldResult(name = "tipo_consumo", column = "tipo_consumo"),
        @FieldResult(name = "ciiu", column = "ciiu"),
        @FieldResult(name = "prorrateo", column = "prorrateo"),
        @FieldResult(name = "numHabitantes", column = "num_habitantes"),
        @FieldResult(name = "vigente", column = "vigente"),
        @FieldResult(name = "cliente", column = "cliente"),
        @FieldResult(name = "flagTemporal", column = "flag_temporal"),
        @FieldResult(name = "duracion", column = "duracion")
    })})
public class ca_TableBeanBinding_UnidadUso_Suministro implements Serializable {

    @Id
    Long num_unidad;
    Integer id_ambito;
    String categoria;
    String subcategoria;
    String id_tipo_consumo;
    String tipo_consumo;
    String ciiu;
    Double prorrateo;
    Integer numHabitantes;
    Boolean vigente;
    String cliente;
    Boolean flagTemporal;
    Integer duracion;

    public ca_TableBeanBinding_UnidadUso_Suministro() {
    }

    public ca_TableBeanBinding_UnidadUso_Suministro(Long num_unidad, Integer id_ambito, String categoria, String subcategoria, String tipo_consumo, String ciiu, Double prorrateo, Integer numHabitantes, Boolean vigente, String cliente, Boolean flagTemporal, Integer duracion) {
        this.num_unidad = num_unidad;
        this.id_ambito = id_ambito;
        this.categoria = categoria;
        this.subcategoria = subcategoria;
        this.tipo_consumo = tipo_consumo;
        this.ciiu = ciiu;
        this.prorrateo = prorrateo;
        this.numHabitantes = numHabitantes;
        this.vigente = vigente;
        this.cliente = cliente;
        this.flagTemporal = flagTemporal;
        this.duracion = duracion;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Integer getNumHabitantes() {
        return numHabitantes;
    }

    public void setNumHabitantes(Integer numHabitantes) {
        this.numHabitantes = numHabitantes;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getCiiu() {
        return ciiu;
    }

    public void setCiiu(String ciiu) {
        this.ciiu = ciiu;
    }

    public Integer getId_ambito() {
        return id_ambito;
    }

    public void setId_ambito(Integer id_ambito) {
        this.id_ambito = id_ambito;
    }

    public Long getNum_unidad() {
        return num_unidad;
    }

    public void setNum_unidad(Long num_unidad) {
        this.num_unidad = num_unidad;
    }

    public Double getProrrateo() {
        return prorrateo;
    }

    public void setProrrateo(Double prorrateo) {
        this.prorrateo = prorrateo;
    }

    public String getSubcategoria() {
        return subcategoria;
    }

    public void setSubcategoria(String subcategoria) {
        this.subcategoria = subcategoria;
    }

    public Boolean getVigente() {
        return vigente;
    }

    public void setVigente(Boolean vigente) {
        this.vigente = vigente;
    }

    public String getTipo_consumo() {
        return tipo_consumo;
    }

    public void setTipo_consumo(String tipo_consumo) {
        this.tipo_consumo = tipo_consumo;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public Boolean getFlagTemporal() {
        return flagTemporal;
    }

    public void setFlagTemporal(Boolean flagTemporal) {
        this.flagTemporal = flagTemporal;
    }

    public void setId_tipo_consumo(String id_tipo_consumo) {
        this.id_tipo_consumo = id_tipo_consumo;
    }

    public String getId_tipo_consumo() {
        return id_tipo_consumo;
    }
    
}
