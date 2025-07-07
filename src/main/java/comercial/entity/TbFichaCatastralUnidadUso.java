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
 * @author root
 */
@Entity
@Table(name = "tb_ficha_catastral_unidad_uso")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaCatastralUnidadUso.findAll", query = "SELECT t FROM TbFichaCatastralUnidadUso t"),
    @NamedQuery(name = "TbFichaCatastralUnidadUso.findByIdCorrFichaUnidadUso", query = "SELECT t FROM TbFichaCatastralUnidadUso t WHERE t.idCorrFichaUnidadUso = :idCorrFichaUnidadUso"),
    @NamedQuery(name = "TbFichaCatastralUnidadUso.findByNumUnidadUso", query = "SELECT t FROM TbFichaCatastralUnidadUso t WHERE t.numUnidadUso = :numUnidadUso"),
    @NamedQuery(name = "TbFichaCatastralUnidadUso.findByIdCorrCategoria", query = "SELECT t FROM TbFichaCatastralUnidadUso t WHERE t.idCorrCategoria = :idCorrCategoria"),
    @NamedQuery(name = "TbFichaCatastralUnidadUso.findByNumHabitantes", query = "SELECT t FROM TbFichaCatastralUnidadUso t WHERE t.numHabitantes = :numHabitantes"),
    @NamedQuery(name = "TbFichaCatastralUnidadUso.findByTipoUso", query = "SELECT t FROM TbFichaCatastralUnidadUso t WHERE t.tipoUso = :tipoUso"),
    @NamedQuery(name = "TbFichaCatastralUnidadUso.findByPiso", query = "SELECT t FROM TbFichaCatastralUnidadUso t WHERE t.piso = :piso"),
    @NamedQuery(name = "TbFichaCatastralUnidadUso.findByPuntosAgua", query = "SELECT t FROM TbFichaCatastralUnidadUso t WHERE t.puntosAgua = :puntosAgua"),
    @NamedQuery(name = "TbFichaCatastralUnidadUso.findByComplemento", query = "SELECT t FROM TbFichaCatastralUnidadUso t WHERE t.complemento = :complemento")})
public class TbFichaCatastralUnidadUso implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbFichaCatastralUnidadUso")
    @SequenceGenerator(name = "myGeneradorTbFichaCatastralUnidadUso", sequenceName = "tb_ficha_catastral_unidad_uso_id_corr_ficha_unidad_uso_seq", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_ficha_unidad_uso")
    private Long idCorrFichaUnidadUso;
    @Column(name = "num_unidad_uso")
    private Long numUnidadUso;
    @Basic(optional = false)
    @Column(name = "id_corr_categoria")
    private int idCorrCategoria;
    @Basic(optional = false)
    @Column(name = "num_habitantes")
    private int numHabitantes;
    @Column(name = "tipo_uso")
    private String tipoUso;
    @Basic(optional = false)
    @Column(name = "piso")
    private int piso;
    @Basic(optional = false)
    @Column(name = "puntos_agua")
    private int puntosAgua;
    @Column(name = "complemento")
    private String complemento;
    @JoinColumn(name = "id_corr_ficha", referencedColumnName = "id_corr_ficha")
    @ManyToOne(optional = false)
    private TbFichaCatastral tbFichaCatastral;
    @Column(name = "flag_nueva")
    private Boolean flagNueva;
    

    public TbFichaCatastralUnidadUso() {
    }

    public TbFichaCatastralUnidadUso(Long idCorrFichaUnidadUso) {
        this.idCorrFichaUnidadUso = idCorrFichaUnidadUso;
    }

    public TbFichaCatastralUnidadUso(Long idCorrFichaUnidadUso, Long numUnidadUso, int idCorrCategoria, int numHabitantes, String tipoUso, int piso, int puntosAgua) {
        this.idCorrFichaUnidadUso = idCorrFichaUnidadUso;
        this.numUnidadUso = numUnidadUso;
        this.idCorrCategoria = idCorrCategoria;
        this.numHabitantes = numHabitantes;
        this.tipoUso = tipoUso;
        this.piso = piso;
        this.puntosAgua = puntosAgua;
    }

    public Long getIdCorrFichaUnidadUso() {
        return idCorrFichaUnidadUso;
    }

    public void setIdCorrFichaUnidadUso(Long idCorrFichaUnidadUso) {
        this.idCorrFichaUnidadUso = idCorrFichaUnidadUso;
    }

    public Long getNumUnidadUso() {
        return numUnidadUso;
    }

    public void setNumUnidadUso(Long numUnidadUso) {
        this.numUnidadUso = numUnidadUso;
    }

    public int getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(int idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public int getNumHabitantes() {
        return numHabitantes;
    }

    public void setNumHabitantes(int numHabitantes) {
        this.numHabitantes = numHabitantes;
    }

    public String getTipoUso() {
        return tipoUso;
    }

    public void setTipoUso(String tipoUso) {
        this.tipoUso = tipoUso;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        this.piso = piso;
    }

    public int getPuntosAgua() {
        return puntosAgua;
    }

    public void setPuntosAgua(int puntosAgua) {
        this.puntosAgua = puntosAgua;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public TbFichaCatastral getTbFichaCatastral() {
        return tbFichaCatastral;
    }

    public void setTbFichaCatastral(TbFichaCatastral tbFichaCatastral) {
        this.tbFichaCatastral = tbFichaCatastral;
    }

    public Boolean getFlagNueva() {
        return flagNueva;
    }

    public void setFlagNueva(Boolean flagNueva) {
        this.flagNueva = flagNueva;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrFichaUnidadUso != null ? idCorrFichaUnidadUso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFichaCatastralUnidadUso)) {
            return false;
        }
        TbFichaCatastralUnidadUso other = (TbFichaCatastralUnidadUso) object;
        if ((this.idCorrFichaUnidadUso == null && other.idCorrFichaUnidadUso != null) || (this.idCorrFichaUnidadUso != null && !this.idCorrFichaUnidadUso.equals(other.idCorrFichaUnidadUso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sisgecopruebas.TbFichaCatastralUnidadUso[ idCorrFichaUnidadUso=" + idCorrFichaUnidadUso + " ]";
    }
    
}
