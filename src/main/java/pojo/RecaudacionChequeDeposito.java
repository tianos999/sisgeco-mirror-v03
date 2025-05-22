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
 * @author Matrix
 */
@Entity
@NamedNativeQuery(name = "RecaudacionChequeDeposito.getDetallesRecaudacionChequeDeposito",
query = "select * from sp_getdetallesrecaudacionporchequedeposito(:p_dni_recaudador, :p_fecha);",
resultSetMapping = "mappingRecaudacionChequeDeposito")
@SqlResultSetMapping(name = "mappingRecaudacionChequeDeposito", entities = {
    @EntityResult(entityClass = RecaudacionChequeDeposito.class, fields = {
        @FieldResult(name = "idCorrTicket", column = "id_corr_ticket"),
        @FieldResult(name = "codChequeGenerado", column = "cod_cheque_generado"), 
        @FieldResult(name = "codigoCheque", column = "codigo_cheque"), 
        @FieldResult(name = "descBanco", column = "desc_banco"),
        @FieldResult(name = "montoCheque", column = "monto_cheque"),
        @FieldResult(name = "montoTicket", column = "monto_ticket"),
        @FieldResult(name = "diferenciaCheque", column = "diferencia_cheque") 
    })})
public class RecaudacionChequeDeposito implements Serializable{
    @Id
    private Long idCorrTicket;
    private String codChequeGenerado;
    private String codigoCheque;
    private String descBanco;
    private BigDecimal montoCheque;
    private BigDecimal montoTicket;
    private BigDecimal diferenciaCheque;

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public String getCodChequeGenerado() {
        return codChequeGenerado;
    }

    public void setCodChequeGenerado(String codChequeGenerado) {
        this.codChequeGenerado = codChequeGenerado;
    }

    public String getCodigoCheque() {
        return codigoCheque;
    }

    public void setCodigoCheque(String codigoCheque) {
        this.codigoCheque = codigoCheque;
    }

    public String getDescBanco() {
        return descBanco;
    }

    public void setDescBanco(String descBanco) {
        this.descBanco = descBanco;
    }

    public BigDecimal getMontoCheque() {
        return montoCheque;
    }

    public void setMontoCheque(BigDecimal montoCheque) {
        this.montoCheque = montoCheque;
    }

    public BigDecimal getMontoTicket() {
        return montoTicket;
    }

    public void setMontoTicket(BigDecimal montoTicket) {
        this.montoTicket = montoTicket;
    }

    public BigDecimal getDiferenciaCheque() {
        return diferenciaCheque;
    }

    public void setDiferenciaCheque(BigDecimal diferenciaCheque) {
        this.diferenciaCheque = diferenciaCheque;
    }
    
    
}
