/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "facturacion_electronica.tb_cuota_pago_credito")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCuotaPagoCredito.findAll", query = "SELECT t FROM TbCuotaPagoCredito t"),
    @NamedQuery(name = "TbCuotaPagoCredito.findByIdCorrComprobante", query = "SELECT t FROM TbCuotaPagoCredito t WHERE t.tbComprobantePago.idCorrComprobante = :idCorrComprobante")
})
public class TbCuotaPagoCredito implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "myGeneradorTbCuotaPagoCredito", sequenceName = "facturacion_electronica.tb_cuota_pago_credito_id_corr_cuota_pago_credito_seq", allocationSize = 1)
    @GeneratedValue(generator = "myGeneradorTbCuotaPagoCredito", strategy = GenerationType.SEQUENCE)
    @Basic(optional = false)
    @Column(name = "id_corr_cuota_pago_credito")
    private Long idCorrCuotaPagoCredito;
    
    @Column(name = "fecha_cuota")
    @Temporal(TemporalType.DATE)
    private Date fechaCuota;
    
    @Basic(optional = false)
    @Column(name = "num_cuota")
    private Integer numCuota;
    
    @Basic(optional = false)
    @Column(name = "monto_cuota")
    private BigDecimal montoCuota;
    
    @JoinColumn(name = "id_corr_comprobante", referencedColumnName = "id_corr_comprobante")
    @ManyToOne(optional = false)
    private TbComprobantePago tbComprobantePago;

    public TbCuotaPagoCredito() {
    }

    public TbCuotaPagoCredito(Long idCorrCuotaPagoCredito) {
        this.idCorrCuotaPagoCredito = idCorrCuotaPagoCredito;
    }

    public Long getIdCorrCuotaPagoCredito() {
        return idCorrCuotaPagoCredito;
    }

    public void setIdCorrCuotaPagoCredito(Long idCorrCuotaPagoCredito) {
        this.idCorrCuotaPagoCredito = idCorrCuotaPagoCredito;
    }

    public Date getFechaCuota() {
        return fechaCuota;
    }

    public void setFechaCuota(Date fechaCuota) {
        this.fechaCuota = fechaCuota;
    }

    public Integer getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(Integer numCuota) {
        this.numCuota = numCuota;
    }

    public BigDecimal getMontoCuota() {
        return montoCuota;
    }

    public void setMontoCuota(BigDecimal montoCuota) {
        this.montoCuota = montoCuota;
    }

    public TbComprobantePago getTbComprobantePago() {
        return tbComprobantePago;
    }

    public void setTbComprobantePago(TbComprobantePago tbComprobantePago) {
        this.tbComprobantePago = tbComprobantePago;
    }

    
    
}
