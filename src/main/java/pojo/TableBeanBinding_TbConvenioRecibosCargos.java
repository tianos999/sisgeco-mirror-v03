/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
/**
 *
 * @author test
 */
//@Entity
//@NamedNativeQuery(name = "TableBeanBinding_TbConvenioRecibosCargos.buscartbconvenioreciboscargosxprioridad",
//        query = "select * from sp_rec_buscartbconvenioreciboscargosxprioridad(?);",
//        resultSetMapping = "mappingTbConvenioRecibosCargos")
//@SqlResultSetMapping(name = "mappingTbConvenioRecibosCargos", entities = {
//	    @EntityResult(entityClass = TableBeanBinding_TbConvenioRecibosCargos.class, fields = {
//	        @FieldResult(name = "idCorrConvenioDocumentos", column = "id_corr_convenio_documentos"),
//	        @FieldResult(name = "idConcepto", column = "id_concepto"),
//	        @FieldResult(name = "numServicio", column = "num_servicio"),
//                @FieldResult(name = "conceptoCargo", column = "concepto_cargo"),
//                @FieldResult(name = "montoPendienteOriginal", column = "monto_pendiente_original"),
//                @FieldResult(name = "montoPendienteActual", column = "monto_pendiente_actual"),
//                @FieldResult(name = "flagPendiente", column = "flag_pendiente")
//            }) })
public class TableBeanBinding_TbConvenioRecibosCargos implements Serializable {
    
    private BigInteger corrConvenioRecibosCargos;
    private BigInteger idCorrConvenioDocumentos;
    private BigInteger idConcepto;
    private BigInteger numServicio;
    private String conceptoCargo;
    private BigDecimal montoPendienteOriginal;
    private BigDecimal montoPendienteActual;
    private boolean flagPendiente;
    private BigInteger idConvenio;
    private Integer numCuota;

    public TableBeanBinding_TbConvenioRecibosCargos() {
    }

    public TableBeanBinding_TbConvenioRecibosCargos(BigInteger corrConvenioRecibosCargos, BigInteger idCorrConvenioDocumentos, BigInteger idConcepto, BigInteger numServicio, String conceptoCargo, BigDecimal montoPendienteOriginal, BigDecimal montoPendienteActual, boolean flagPendiente, BigInteger idConvenio, Integer numCuota) {
        this.corrConvenioRecibosCargos = corrConvenioRecibosCargos;
        this.idCorrConvenioDocumentos = idCorrConvenioDocumentos;
        this.idConcepto = idConcepto;
        this.numServicio = numServicio;
        this.conceptoCargo = conceptoCargo;
        this.montoPendienteOriginal = montoPendienteOriginal;
        this.montoPendienteActual = montoPendienteActual;
        this.flagPendiente = flagPendiente;
        this.idConvenio = idConvenio;
        this.numCuota = numCuota;
    }

    public void setCorrConvenioRecibosCargos(BigInteger corrConvenioRecibosCargos) {
        this.corrConvenioRecibosCargos = corrConvenioRecibosCargos;
    }

    public BigInteger getCorrConvenioRecibosCargos() {
        return corrConvenioRecibosCargos;
    }
    
    public String getConceptoCargo() {
        return conceptoCargo;
    }

    public void setConceptoCargo(String conceptoCargo) {
        this.conceptoCargo = conceptoCargo;
    }

    public boolean isFlagPendiente() {
        return flagPendiente;
    }

    public void setFlagPendiente(boolean flagPendiente) {
        this.flagPendiente = flagPendiente;
    }

    public BigInteger getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(BigInteger idConcepto) {
        this.idConcepto = idConcepto;
    }

    public BigInteger getIdCorrConvenioDocumentos() {
        return idCorrConvenioDocumentos;
    }

    public void setIdCorrConvenioDocumentos(BigInteger idCorrConvenioDocumentos) {
        this.idCorrConvenioDocumentos = idCorrConvenioDocumentos;
    }

    public BigDecimal getMontoPendienteActual() {
        return montoPendienteActual;
    }

    public void setMontoPendienteActual(BigDecimal montoPendienteActual) {
        this.montoPendienteActual = montoPendienteActual;
    }

    public BigDecimal getMontoPendienteOriginal() {
        return montoPendienteOriginal;
    }

    public void setMontoPendienteOriginal(BigDecimal montoPendienteOriginal) {
        this.montoPendienteOriginal = montoPendienteOriginal;
    }

    public BigInteger getNumServicio() {
        return numServicio;
    }

    public void setNumServicio(BigInteger numServicio) {
        this.numServicio = numServicio;
    }

    public BigInteger getIdConvenio() {
        return idConvenio;
    }

    public void setIdConvenio(BigInteger idConvenio) {
        this.idConvenio = idConvenio;
    }

    public Integer getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(Integer numCuota) {
        this.numCuota = numCuota;
    }
}

    