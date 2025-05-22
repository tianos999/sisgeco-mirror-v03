/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;

@Entity
@NamedNativeQuery(name = "mac_TableBeanBinding_ComportamientoComercial_Inicial.getComportamientoComercialInicial",
query = "select * from sp_mac_registrar_comportamiento_comercial_inicial(?)",
resultSetMapping = "mappingComportamientoComercialInicial")
@SqlResultSetMapping(name = "mappingComportamientoComercialInicial", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_ComportamientoComercial_Inicial.class, fields = {
        @FieldResult(name = "num_correlativo", column = "num_correlativo"),
        @FieldResult(name = "num_inscrip", column = "num_inscrip"),
        @FieldResult(name = "fec_proceso", column = "fec_proceso"),
        @FieldResult(name = "descrip", column = "descrip"),
        @FieldResult(name = "id_anexo", column = "id_anexo"),
        @FieldResult(name = "numero_anexo", column = "numero_anexo")
    })})
public class mac_TableBeanBinding_ComportamientoComercial_Inicial implements Serializable {

    @Id
    Long num_correlativo;
    Long num_inscrip;
    @Temporal(javax.persistence.TemporalType.TIMESTAMP)
    Date fec_proceso;
    String descrip;
    String id_anexo;
    String numero_anexo;

    public mac_TableBeanBinding_ComportamientoComercial_Inicial(Long num_correlativo, Long num_inscrip, Date fec_proceso, String descrip, String id_anexo, String numero_anexo) {
        this.num_correlativo = num_correlativo;
        this.num_inscrip = num_inscrip;
        this.fec_proceso = fec_proceso;
        this.descrip = descrip;
        this.id_anexo = id_anexo;
        this.numero_anexo = numero_anexo;
    }

    public mac_TableBeanBinding_ComportamientoComercial_Inicial() {
    }

    public String getDescrip() {
        return descrip;
    }

    public void setDescrip(String descrip) {
        this.descrip = descrip;
    }

    public Date getFec_proceso() {
        return fec_proceso;
    }

    public void setFec_proceso(Date fec_proceso) {
        this.fec_proceso = fec_proceso;
    }

    public String getId_anexo() {
        return id_anexo;
    }

    public void setId_anexo(String id_anexo) {
        this.id_anexo = id_anexo;
    }

    public Long getNum_correlativo() {
        return num_correlativo;
    }

    public void setNum_correlativo(Long num_correlativo) {
        this.num_correlativo = num_correlativo;
    }

    public Long getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(Long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public String getNumero_anexo() {
        return numero_anexo;
    }

    public void setNumero_anexo(String numero_anexo) {
        this.numero_anexo = numero_anexo;
    }
    
    
}

