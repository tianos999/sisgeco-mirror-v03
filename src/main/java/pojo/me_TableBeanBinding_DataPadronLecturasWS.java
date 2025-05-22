/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "me_TableBeanBinding_DataPadronLecturasWS.getDataPadronLecturasWS",
        query = "select * from sp_me_getdatapadronlecturas_ws(?,?,?,?,?,?)", resultSetMapping = "mappingme_TableBeanBinding_DataPadronLecturasWS"),
    @NamedNativeQuery(name = "me_TableBeanBinding_DataPadronLecturasWS.getInfoSuministrosParaSubirLecturasWS",
        query = "select * from sp_me_get_info_suministros_subir_lecturas_ws(?,?,?,?,?,?)", resultSetMapping = "mappingme_TableBeanBinding_DataPadronLecturasWS"),
    @NamedNativeQuery(name = "me_TableBeanBinding_DataPadronLecturasWS.getInfoSuministroParaSubirLecturaWS",
        query = "select * from sp_me_get_info_suministro_subir_lectura_ws(?,?,?)", resultSetMapping = "mappingme_TableBeanBinding_DataPadronLecturasWS")
})
@SqlResultSetMapping(name = "mappingme_TableBeanBinding_DataPadronLecturasWS", entities = {
	    @EntityResult(entityClass = me_TableBeanBinding_DataPadronLecturasWS.class, fields = {
	        @FieldResult(name = "numHistoricoLectura", column = "v_num_historico_lectura"),
                @FieldResult(name = "numSecuenciaLectura", column = "v_num_secuencia"),
                @FieldResult(name = "numSuministro", column = "v_num_inscripcion"),
                @FieldResult(name = "idMedidor", column = "v_id_medidor"),
                @FieldResult(name = "lecturaAnterior", column = "v_lectura_anterior"),
                @FieldResult(name = "direccionPredio", column = "v_direccion_predio"),
                @FieldResult(name = "nombreTitularSuministro", column = "v_nombre_titular_suministro"),
                @FieldResult(name = "limiteInferiorCriticaArribaDebajoPromedio", column = "v_limite_inferior_arriba_debajo_promedio"),
                @FieldResult(name = "limiteSuperiorCriticaArribaDebajoPromedio", column = "v_limite_superior_arriba_debajo_promedio"),
                @FieldResult(name = "limiteSuperiorCriticaAtipica", column = "v_limite_superior_atipica"),
                @FieldResult(name = "categoriaSuministro", column = "v_categoria_suministro")
            }) })
public class me_TableBeanBinding_DataPadronLecturasWS implements Serializable{

    public me_TableBeanBinding_DataPadronLecturasWS() {
    }

    public Long getNumHistoricoLectura() {
        return numHistoricoLectura;
    }

    public void setNumHistoricoLectura(Long numHistoricoLectura) {
        this.numHistoricoLectura = numHistoricoLectura;
    }

    public Integer getNumSecuenciaLectura() {
        return numSecuenciaLectura;
    }

    public void setNumSecuenciaLectura(Integer numSecuenciaLectura) {
        this.numSecuenciaLectura = numSecuenciaLectura;
    }

    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public Integer getLecturaAnterior() {
        return lecturaAnterior;
    }

    public void setLecturaAnterior(Integer lecturaAnterior) {
        this.lecturaAnterior = lecturaAnterior;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public Integer getLimiteInferiorCriticaArribaDebajoPromedio() {
        return limiteInferiorCriticaArribaDebajoPromedio;
    }

    public void setLimiteInferiorCriticaArribaDebajoPromedio(Integer limiteInferiorCriticaArribaDebajoPromedio) {
        this.limiteInferiorCriticaArribaDebajoPromedio = limiteInferiorCriticaArribaDebajoPromedio;
    }

    public Integer getLimiteSuperiorCriticaArribaDebajoPromedio() {
        return limiteSuperiorCriticaArribaDebajoPromedio;
    }

    public void setLimiteSuperiorCriticaArribaDebajoPromedio(Integer limiteSuperiorCriticaArribaDebajoPromedio) {
        this.limiteSuperiorCriticaArribaDebajoPromedio = limiteSuperiorCriticaArribaDebajoPromedio;
    }

    public Integer getLimiteSuperiorCriticaAtipica() {
        return limiteSuperiorCriticaAtipica;
    }

    public void setLimiteSuperiorCriticaAtipica(Integer limiteSuperiorCriticaAtipica) {
        this.limiteSuperiorCriticaAtipica = limiteSuperiorCriticaAtipica;
    }

    public String getCategoriaSuministro() {
        return categoriaSuministro;
    }

    public void setCategoriaSuministro(String categoriaSuministro) {
        this.categoriaSuministro = categoriaSuministro;
    }
    
    @Id
    private Long numHistoricoLectura;
    private Integer numSecuenciaLectura;
    private Long numSuministro;
    private String idMedidor;
    private Integer lecturaAnterior;
    private String direccionPredio;
    private String nombreTitularSuministro;
    private Integer limiteInferiorCriticaArribaDebajoPromedio;
    private Integer limiteSuperiorCriticaArribaDebajoPromedio;
    private Integer limiteSuperiorCriticaAtipica;
    private String categoriaSuministro;
}
