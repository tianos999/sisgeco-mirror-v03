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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "tb_historico_promedio_suministro_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoPromedioSuministroDetalle.findAll", query = "SELECT t FROM TbHistoricoPromedioSuministroDetalle t"),
    @NamedQuery(name = "TbHistoricoPromedioSuministroDetalle.findByIdCorrHistoricoPromedioSuministroDetalle", query = "SELECT t FROM TbHistoricoPromedioSuministroDetalle t WHERE t.idCorrHistoricoPromedioSuministroDetalle = :idCorrHistoricoPromedioSuministroDetalle"),
    @NamedQuery(name = "TbHistoricoPromedioSuministroDetalle.findByIdPeriodoAnio", query = "SELECT t FROM TbHistoricoPromedioSuministroDetalle t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbHistoricoPromedioSuministroDetalle.findByIdPeriodoMes", query = "SELECT t FROM TbHistoricoPromedioSuministroDetalle t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbHistoricoPromedioSuministroDetalle.findByConsumo", query = "SELECT t FROM TbHistoricoPromedioSuministroDetalle t WHERE t.consumo = :consumo"),
    @NamedQuery(name = "TbHistoricoPromedioSuministroDetalle.findByOrdenConsumoDiferenciaLecturaValida", query = "SELECT t FROM TbHistoricoPromedioSuministroDetalle t WHERE t.ordenConsumoDiferenciaLecturaValida = :ordenConsumoDiferenciaLecturaValida")})
public class TbHistoricoPromedioSuministroDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_historico_promedio_suministro_detalle")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbHistoricoPromedioSuministroDetalle")
    @SequenceGenerator(name="myGeneradorTbHistoricoPromedioSuministroDetalle", sequenceName="tb_historico_promedio_suminis_id_corr_historico_promedio_s_seq1",allocationSize=1)
    private Long idCorrHistoricoPromedioSuministroDetalle;
    @Basic(optional = false)
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @Column(name = "consumo")
    private int consumo;
    @Basic(optional = false)
    @Column(name = "orden_consumo_diferencia_lectura_valida")
    private int ordenConsumoDiferenciaLecturaValida;
    @JoinColumn(name = "id_corr_historico_promedio_suministro", referencedColumnName = "id_corr_historico_promedio_suministro")
    @ManyToOne(optional = false)
    private TbHistoricoPromedioSuministro tbHistoricoPromedioSuministro;

    public TbHistoricoPromedioSuministroDetalle() {
    }

    public TbHistoricoPromedioSuministroDetalle(Long idCorrHistoricoPromedioSuministroDetalle) {
        this.idCorrHistoricoPromedioSuministroDetalle = idCorrHistoricoPromedioSuministroDetalle;
    }

    public TbHistoricoPromedioSuministroDetalle(Long idCorrHistoricoPromedioSuministroDetalle, int idPeriodoAnio, int idPeriodoMes, int consumo, int ordenConsumoDiferenciaLecturaValida) {
        this.idCorrHistoricoPromedioSuministroDetalle = idCorrHistoricoPromedioSuministroDetalle;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.consumo = consumo;
        this.ordenConsumoDiferenciaLecturaValida = ordenConsumoDiferenciaLecturaValida;
    }

    public Long getIdCorrHistoricoPromedioSuministroDetalle() {
        return idCorrHistoricoPromedioSuministroDetalle;
    }

    public void setIdCorrHistoricoPromedioSuministroDetalle(Long idCorrHistoricoPromedioSuministroDetalle) {
        this.idCorrHistoricoPromedioSuministroDetalle = idCorrHistoricoPromedioSuministroDetalle;
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public int getConsumo() {
        return consumo;
    }

    public void setConsumo(int consumo) {
        this.consumo = consumo;
    }

    public int getOrdenConsumoDiferenciaLecturaValida() {
        return ordenConsumoDiferenciaLecturaValida;
    }

    public void setOrdenConsumoDiferenciaLecturaValida(int ordenConsumoDiferenciaLecturaValida) {
        this.ordenConsumoDiferenciaLecturaValida = ordenConsumoDiferenciaLecturaValida;
    }

    public TbHistoricoPromedioSuministro getTbHistoricoPromedioSuministro() {
        return tbHistoricoPromedioSuministro;
    }

    public void setTbHistoricoPromedioSuministro(TbHistoricoPromedioSuministro tbHistoricoPromedioSuministro) {
        this.tbHistoricoPromedioSuministro = tbHistoricoPromedioSuministro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrHistoricoPromedioSuministroDetalle != null ? idCorrHistoricoPromedioSuministroDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoPromedioSuministroDetalle)) {
            return false;
        }
        TbHistoricoPromedioSuministroDetalle other = (TbHistoricoPromedioSuministroDetalle) object;
        if ((this.idCorrHistoricoPromedioSuministroDetalle == null && other.idCorrHistoricoPromedioSuministroDetalle != null) || (this.idCorrHistoricoPromedioSuministroDetalle != null && !this.idCorrHistoricoPromedioSuministroDetalle.equals(other.idCorrHistoricoPromedioSuministroDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbHistoricoPromedioSuministroDetalle[ idCorrHistoricoPromedioSuministroDetalle=" + idCorrHistoricoPromedioSuministroDetalle + " ]";
    }
    
}
