/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_reclamo_pruebas")
@NamedQueries({
    @NamedQuery(name = "TbReclamoPruebas.findAll", query = "SELECT t FROM TbReclamoPruebas t"),
    @NamedQuery(name = "TbReclamoPruebas.findByIdCorrReclamoPruebas", query = "SELECT t FROM TbReclamoPruebas t WHERE t.idCorrReclamoPruebas = :idCorrReclamoPruebas"),
    @NamedQuery(name = "TbReclamoPruebas.findByDescripcionPrueba", query = "SELECT t FROM TbReclamoPruebas t WHERE t.descripcionPrueba = :descripcionPrueba")})
public class TbReclamoPruebas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_pruebas")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbReclamoPruebas")
    @SequenceGenerator(name = "myGeneradorTbReclamoPruebas", sequenceName = "tb_reclamo_pruebas_id_corr_reclamo_pruebas_seq", allocationSize = 1)
    private Long idCorrReclamoPruebas;
    @Basic(optional = false)
    @Column(name = "descripcion_prueba")
    private String descripcionPrueba;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbReclamo tbReclamo;

    public TbReclamoPruebas() {
    }

    public TbReclamoPruebas(Long idCorrReclamoPruebas) {
        this.idCorrReclamoPruebas = idCorrReclamoPruebas;
    }

    public TbReclamoPruebas(Long idCorrReclamoPruebas, String descripcionPrueba) {
        this.idCorrReclamoPruebas = idCorrReclamoPruebas;
        this.descripcionPrueba = descripcionPrueba;
    }

    public Long getIdCorrReclamoPruebas() {
        return idCorrReclamoPruebas;
    }

    public void setIdCorrReclamoPruebas(Long idCorrReclamoPruebas) {
        this.idCorrReclamoPruebas = idCorrReclamoPruebas;
    }

    public String getDescripcionPrueba() {
        return descripcionPrueba;
    }

    public void setDescripcionPrueba(String descripcionPrueba) {
        this.descripcionPrueba = descripcionPrueba;
    }

    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoPruebas != null ? idCorrReclamoPruebas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoPruebas)) {
            return false;
        }
        TbReclamoPruebas other = (TbReclamoPruebas) object;
        if ((this.idCorrReclamoPruebas == null && other.idCorrReclamoPruebas != null) || (this.idCorrReclamoPruebas != null && !this.idCorrReclamoPruebas.equals(other.idCorrReclamoPruebas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReclamoPruebas[ idCorrReclamoPruebas=" + idCorrReclamoPruebas + " ]";
    }
}
