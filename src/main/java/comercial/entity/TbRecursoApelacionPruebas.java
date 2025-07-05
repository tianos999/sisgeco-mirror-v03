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
@Table(name = "tb_recurso_apelacion_pruebas")
@NamedQueries({
    @NamedQuery(name = "TbRecursoApelacionPruebas.findAll", query = "SELECT t FROM TbRecursoApelacionPruebas t"),
    @NamedQuery(name = "TbRecursoApelacionPruebas.findByIdCorrRecursoReconsideracionPruebas", query = "SELECT t FROM TbRecursoApelacionPruebas t WHERE t.idCorrRecursoReconsideracionPruebas = :idCorrRecursoReconsideracionPruebas"),
    @NamedQuery(name = "TbRecursoApelacionPruebas.findByDescripcionPrueba", query = "SELECT t FROM TbRecursoApelacionPruebas t WHERE t.descripcionPrueba = :descripcionPrueba"),
    @NamedQuery(name = "TbRecursoApelacionPruebas.findByFlagNueva", query = "SELECT t FROM TbRecursoApelacionPruebas t WHERE t.flagNueva = :flagNueva")})
public class TbRecursoApelacionPruebas implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recurso_reconsideracion_pruebas")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbRecursoApelacionPruebas")
    @SequenceGenerator(name = "myGeneradorTbRecursoApelacionPruebas", sequenceName = "tb_recurso_apelacion_pruebas_id_corr_recurso_reconsideracio_seq", allocationSize = 1)
    private Long idCorrRecursoReconsideracionPruebas;
    @Basic(optional = false)
    @Column(name = "descripcion_prueba")
    private String descripcionPrueba;
    @Basic(optional = false)
    @Column(name = "flag_nueva")
    private boolean flagNueva;
    @JoinColumn(name = "id_corr_recurso_apelacion", referencedColumnName = "id_corr_recurso_apelacion")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbRecursoApelacion tbRecursoApelacion;

    public TbRecursoApelacionPruebas() {
    }

    public TbRecursoApelacionPruebas(Long idCorrRecursoReconsideracionPruebas) {
        this.idCorrRecursoReconsideracionPruebas = idCorrRecursoReconsideracionPruebas;
    }

    public TbRecursoApelacionPruebas(Long idCorrRecursoReconsideracionPruebas, String descripcionPrueba, boolean flagNueva) {
        this.idCorrRecursoReconsideracionPruebas = idCorrRecursoReconsideracionPruebas;
        this.descripcionPrueba = descripcionPrueba;
        this.flagNueva = flagNueva;
    }

    public Long getIdCorrRecursoReconsideracionPruebas() {
        return idCorrRecursoReconsideracionPruebas;
    }

    public void setIdCorrRecursoReconsideracionPruebas(Long idCorrRecursoReconsideracionPruebas) {
        this.idCorrRecursoReconsideracionPruebas = idCorrRecursoReconsideracionPruebas;
    }

    public String getDescripcionPrueba() {
        return descripcionPrueba;
    }

    public void setDescripcionPrueba(String descripcionPrueba) {
        this.descripcionPrueba = descripcionPrueba;
    }

    public boolean getFlagNueva() {
        return flagNueva;
    }

    public void setFlagNueva(boolean flagNueva) {
        this.flagNueva = flagNueva;
    }

    public TbRecursoApelacion getTbRecursoApelacion() {
        return tbRecursoApelacion;
    }

    public void setTbRecursoApelacion(TbRecursoApelacion tbRecursoApelacion) {
        this.tbRecursoApelacion = tbRecursoApelacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecursoReconsideracionPruebas != null ? idCorrRecursoReconsideracionPruebas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoApelacionPruebas)) {
            return false;
        }
        TbRecursoApelacionPruebas other = (TbRecursoApelacionPruebas) object;
        if ((this.idCorrRecursoReconsideracionPruebas == null && other.idCorrRecursoReconsideracionPruebas != null) || (this.idCorrRecursoReconsideracionPruebas != null && !this.idCorrRecursoReconsideracionPruebas.equals(other.idCorrRecursoReconsideracionPruebas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRecursoApelacionPruebas[ idCorrRecursoReconsideracionPruebas=" + idCorrRecursoReconsideracionPruebas + " ]";
    }
    
}
