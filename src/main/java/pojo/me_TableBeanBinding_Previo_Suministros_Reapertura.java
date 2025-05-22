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
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_Previo_Suministros_Reapertura.getPrevioSuministrosAlDiaParaReaperturas",
        query = "select * from sp_cob_previo_suministros_al_dia_para_reaperturas(?,?,?)",
        resultSetMapping = "mappingMe_TableBeanBinding_Previo_Suministros_Reapertura")
@SqlResultSetMapping(name = "mappingMe_TableBeanBinding_Previo_Suministros_Reapertura", entities = {
	    @EntityResult(entityClass = me_TableBeanBinding_Previo_Suministros_Reapertura.class, fields = {
	        @FieldResult(name = "numInscripcion", column = "v_num_inscripcion"),
                @FieldResult(name = "codCatastral", column = "v_cod_catastral"),
                @FieldResult(name = "nombreCliente", column = "v_nombre_cliente"),
                @FieldResult(name = "direccion", column = "v_direccion"),
                @FieldResult(name = "montoCancelado", column = "v_monto_cancelado"),
                @FieldResult(name = "numTicket", column = "v_num_ticket"),
                @FieldResult(name = "situacionActualConexAgua", column = "v_situacion_actual_conex_agua"),
                @FieldResult(name = "idMedidor", column = "v_medidor"),
                @FieldResult(name = "suministroEnOtass", column = "suministro_en_otass")
            }) })
public class me_TableBeanBinding_Previo_Suministros_Reapertura implements Serializable{
    @Id
    private Long numInscripcion;
    private String codCatastral;
    private String nombreCliente;
    private String direccion;
    private BigDecimal montoCancelado;
    private Long numTicket;
    private String situacionActualConexAgua;
    private String idMedidor;
    private String suministroEnOtass;

    public me_TableBeanBinding_Previo_Suministros_Reapertura() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public BigDecimal getMontoCancelado() {
        return montoCancelado;
    }

    public void setMontoCancelado(BigDecimal montoCancelado) {
        this.montoCancelado = montoCancelado;
    }

    public Long getNumTicket() {
        return numTicket;
    }

    public void setNumTicket(Long numTicket) {
        this.numTicket = numTicket;
    }

    public String getSituacionActualConexAgua() {
        return situacionActualConexAgua;
    }

    public void setSituacionActualConexAgua(String situacionActualConexAgua) {
        this.situacionActualConexAgua = situacionActualConexAgua;
    }
    
    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getSuministroEnOtass() {
        return suministroEnOtass;
    }

    public void setSuministroEnOtass(String suministroEnOtass) {
        this.suministroEnOtass = suministroEnOtass;
    }
    
}
