/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_evidencia_acciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbEvidenciaAcciones.findAll", query = "SELECT t FROM TbEvidenciaAcciones t"),
    @NamedQuery(name = "TbEvidenciaAcciones.findByIdCorrEvidenciaAcciones", query = "SELECT t FROM TbEvidenciaAcciones t WHERE t.idCorrEvidenciaAcciones = :idCorrEvidenciaAcciones"),
    @NamedQuery(name = "TbEvidenciaAcciones.findByNumHistoricoLectura", query = "SELECT t FROM TbEvidenciaAcciones t WHERE t.numHistoricoLectura = :numHistoricoLectura"),
    @NamedQuery(name = "TbEvidenciaAcciones.findByNumHistoricoCortesReaperturas", query = "SELECT t FROM TbEvidenciaAcciones t WHERE t.numHistoricoCortesReaperturas = :numHistoricoCortesReaperturas"),
    @NamedQuery(name = "TbEvidenciaAcciones.findByUrlEvidencia", query = "SELECT t FROM TbEvidenciaAcciones t WHERE t.urlEvidencia = :urlEvidencia")})
public class TbEvidenciaAcciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbEvidenciaAcciones")
    @SequenceGenerator(name = "myGeneradorTbEvidenciaAcciones", sequenceName = "tb_evidencia_acciones_id_corr_evidencia_acciones_seq", allocationSize = 1)
    @Column(name = "id_corr_evidencia_acciones")
    private Long idCorrEvidenciaAcciones;
    @Column(name = "num_historico_lectura")
    private Long numHistoricoLectura;
    @Column(name = "num_historico_cortes_reaperturas")
    private Long numHistoricoCortesReaperturas;
    @Basic(optional = false)
    @Column(name = "url_evidencia")
    private String urlEvidencia;
    @Basic(optional = false)
    @Column(name = "es_levantamiento_critica")
    private boolean esLevantamientoCritica;

    public TbEvidenciaAcciones() {
    }

    public TbEvidenciaAcciones(Long idCorrEvidenciaAcciones) {
        this.idCorrEvidenciaAcciones = idCorrEvidenciaAcciones;
    }

    public TbEvidenciaAcciones(Long idCorrEvidenciaAcciones, String urlEvidencia) {
        this.idCorrEvidenciaAcciones = idCorrEvidenciaAcciones;
        this.urlEvidencia = urlEvidencia;
    }

    public Long getIdCorrEvidenciaAcciones() {
        return idCorrEvidenciaAcciones;
    }

    public void setIdCorrEvidenciaAcciones(Long idCorrEvidenciaAcciones) {
        this.idCorrEvidenciaAcciones = idCorrEvidenciaAcciones;
    }

    public Long getNumHistoricoLectura() {
        return numHistoricoLectura;
    }

    public void setNumHistoricoLectura(Long numHistoricoLectura) {
        this.numHistoricoLectura = numHistoricoLectura;
    }

    public Long getNumHistoricoCortesReaperturas() {
        return numHistoricoCortesReaperturas;
    }

    public void setNumHistoricoCortesReaperturas(Long numHistoricoCortesReaperturas) {
        this.numHistoricoCortesReaperturas = numHistoricoCortesReaperturas;
    }

    public String getUrlEvidencia() {
        return urlEvidencia;
    }

    public void setUrlEvidencia(String urlEvidencia) {
        this.urlEvidencia = urlEvidencia;
    }

    public boolean getEsLevantamientoCritica() {
        return esLevantamientoCritica;
    }

    public void setEsLevantamientoCritica(boolean esLevantamientoCritica) {
        this.esLevantamientoCritica = esLevantamientoCritica;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrEvidenciaAcciones != null ? idCorrEvidenciaAcciones.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbEvidenciaAcciones)) {
            return false;
        }
        TbEvidenciaAcciones other = (TbEvidenciaAcciones) object;
        if ((this.idCorrEvidenciaAcciones == null && other.idCorrEvidenciaAcciones != null) || (this.idCorrEvidenciaAcciones != null && !this.idCorrEvidenciaAcciones.equals(other.idCorrEvidenciaAcciones))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbEvidenciaAcciones[ idCorrEvidenciaAcciones=" + idCorrEvidenciaAcciones + " ]";
    }
    
}
