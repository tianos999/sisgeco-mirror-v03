/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author test
 */
@Entity
@Table(name = "tb_factibilidad_predio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFactibilidadPredio.findAll", query = "SELECT t FROM TbFactibilidadPredio t"),
    @NamedQuery(name = "TbFactibilidadPredio.findByNumFactibilidad", query = "SELECT t FROM TbFactibilidadPredio t WHERE t.numFactibilidad = :numFactibilidad"),
    @NamedQuery(name = "TbFactibilidadPredio.findByFlagHabitado", query = "SELECT t FROM TbFactibilidadPredio t WHERE t.flagHabitado = :flagHabitado"),
    @NamedQuery(name = "TbFactibilidadPredio.findByFlagDeshabitado", query = "SELECT t FROM TbFactibilidadPredio t WHERE t.flagDeshabitado = :flagDeshabitado"),
    @NamedQuery(name = "TbFactibilidadPredio.findByFlagConstruirSegundoNivel", query = "SELECT t FROM TbFactibilidadPredio t WHERE t.flagConstruirSegundoNivel = :flagConstruirSegundoNivel"),
    @NamedQuery(name = "TbFactibilidadPredio.findByFlagConstruccionParalizada", query = "SELECT t FROM TbFactibilidadPredio t WHERE t.flagConstruccionParalizada = :flagConstruccionParalizada"),
    @NamedQuery(name = "TbFactibilidadPredio.findByFlagTerrenoConstruir", query = "SELECT t FROM TbFactibilidadPredio t WHERE t.flagTerrenoConstruir = :flagTerrenoConstruir"),
    @NamedQuery(name = "TbFactibilidadPredio.findByFlagPuntoAgua", query = "SELECT t FROM TbFactibilidadPredio t WHERE t.flagPuntoAgua = :flagPuntoAgua"),
    @NamedQuery(name = "TbFactibilidadPredio.findByFlagAguaCajaTapa", query = "SELECT t FROM TbFactibilidadPredio t WHERE t.flagAguaCajaTapa = :flagAguaCajaTapa"),
    @NamedQuery(name = "TbFactibilidadPredio.findByFlagDesagueCajaTapa", query = "SELECT t FROM TbFactibilidadPredio t WHERE t.flagDesagueCajaTapa = :flagDesagueCajaTapa")})

public class TbFactibilidadPredio implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_factibilidad", nullable = false)
    private Long numFactibilidad;
    @Column(name = "flag_habitado")
    private Boolean flagHabitado;
    @Column(name = "flag_deshabitado")
    private Boolean flagDeshabitado;
    @Column(name = "flag_construir_segundo_nivel")
    private Boolean flagConstruirSegundoNivel;
    @Column(name = "flag_construccion_paralizada")
    private Boolean flagConstruccionParalizada;
    @Column(name = "flag_terreno_construir")
    private Boolean flagTerrenoConstruir;
    @Column(name = "flag_punto_agua")
    private Boolean flagPuntoAgua;
    @Column(name = "flag_agua_caja_tapa")
    private Boolean flagAguaCajaTapa;
    @Column(name = "flag_desague_caja_tapa")
    private Boolean flagDesagueCajaTapa;
    @JoinColumn(name = "num_factibilidad", referencedColumnName = "num_factibilidad", nullable = false, insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbFactibilidad tbFactibilidad;

    public TbFactibilidadPredio() {
    }

    public TbFactibilidadPredio(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public Long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public Boolean getFlagHabitado() {
        return flagHabitado;
    }

    public void setFlagHabitado(Boolean flagHabitado) {
        this.flagHabitado = flagHabitado;
    }

    public Boolean getFlagDeshabitado() {
        return flagDeshabitado;
    }

    public void setFlagDeshabitado(Boolean flagDeshabitado) {
        this.flagDeshabitado = flagDeshabitado;
    }

    public Boolean getFlagConstruirSegundoNivel() {
        return flagConstruirSegundoNivel;
    }

    public void setFlagConstruirSegundoNivel(Boolean flagConstruirSegundoNivel) {
        this.flagConstruirSegundoNivel = flagConstruirSegundoNivel;
    }

    public Boolean getFlagConstruccionParalizada() {
        return flagConstruccionParalizada;
    }

    public void setFlagConstruccionParalizada(Boolean flagConstruccionParalizada) {
        this.flagConstruccionParalizada = flagConstruccionParalizada;
    }

    public Boolean getFlagTerrenoConstruir() {
        return flagTerrenoConstruir;
    }

    public void setFlagTerrenoConstruir(Boolean flagTerrenoConstruir) {
        this.flagTerrenoConstruir = flagTerrenoConstruir;
    }

    public Boolean getFlagPuntoAgua() {
        return flagPuntoAgua;
    }

    public void setFlagPuntoAgua(Boolean flagPuntoAgua) {
        this.flagPuntoAgua = flagPuntoAgua;
    }

    public Boolean getFlagAguaCajaTapa() {
        return flagAguaCajaTapa;
    }

    public void setFlagAguaCajaTapa(Boolean flagAguaCajaTapa) {
        this.flagAguaCajaTapa = flagAguaCajaTapa;
    }

    public Boolean getFlagDesagueCajaTapa() {
        return flagDesagueCajaTapa;
    }

    public void setFlagDesagueCajaTapa(Boolean flagDesagueCajaTapa) {
        this.flagDesagueCajaTapa = flagDesagueCajaTapa;
    }

    public TbFactibilidad getTbFactibilidad() {
        return tbFactibilidad;
    }

    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
        this.tbFactibilidad = tbFactibilidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numFactibilidad != null ? numFactibilidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFactibilidadPredio)) {
            return false;
        }
        TbFactibilidadPredio other = (TbFactibilidadPredio) object;
        if ((this.numFactibilidad == null && other.numFactibilidad != null) || (this.numFactibilidad != null && !this.numFactibilidad.equals(other.numFactibilidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "etidades.TbFactibilidadPredio[ numFactibilidad=" + numFactibilidad + " ]";
    }
    
}
