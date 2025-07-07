
package comercial.entity;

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
@Table(name = "tb_factibilidad_aguas_residuales")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFactibilidadAguasResiduales.findAll", query = "SELECT t FROM TbFactibilidadAguasResiduales t"),
    @NamedQuery(name = "TbFactibilidadAguasResiduales.findByNumFactibilidad", query = "SELECT t FROM TbFactibilidadAguasResiduales t WHERE t.numFactibilidad = :numFactibilidad"),
    @NamedQuery(name = "TbFactibilidadAguasResiduales.findByFlagPotencialUsuarioNoDomestico", query = "SELECT t FROM TbFactibilidadAguasResiduales t WHERE t.flagPotencialUsuarioNoDomestico = :flagPotencialUsuarioNoDomestico"),
    @NamedQuery(name = "TbFactibilidadAguasResiduales.findByIdCiiuT", query = "SELECT t FROM TbFactibilidadAguasResiduales t WHERE t.idCiiuT = :idCiiuT"),
    @NamedQuery(name = "TbFactibilidadAguasResiduales.findByFlagTratamientoPuntoMuestreo", query = "SELECT t FROM TbFactibilidadAguasResiduales t WHERE t.flagTratamientoPuntoMuestreo = :flagTratamientoPuntoMuestreo"),
    @NamedQuery(name = "TbFactibilidadAguasResiduales.findByFlagTratamientoPuntoMuestreoInterno", query = "SELECT t FROM TbFactibilidadAguasResiduales t WHERE t.flagTratamientoPuntoMuestreoInterno = :flagTratamientoPuntoMuestreoInterno"),
    @NamedQuery(name = "TbFactibilidadAguasResiduales.findByFlagAguasintresnodomesticasIndAguasresidualesaseoydesechos", query = "SELECT t FROM TbFactibilidadAguasResiduales t WHERE t.flagAguasintresnodomesticasIndAguasresidualesaseoydesechos = :flagAguasintresnodomesticasIndAguasresidualesaseoydesechos"),
    @NamedQuery(name = "TbFactibilidadAguasResiduales.findByFlagCuentacajadescargainternadeaguasresidualesNoDomesticas", query = "SELECT t FROM TbFactibilidadAguasResiduales t WHERE t.flagCuentacajadescargainternadeaguasresidualesNoDomesticas = :flagCuentacajadescargainternadeaguasresidualesNoDomesticas"),
    @NamedQuery(name = "TbFactibilidadAguasResiduales.findByFlagCuentacajadescargainternadeaguasresidualesAseoDesechos", query = "SELECT t FROM TbFactibilidadAguasResiduales t WHERE t.flagCuentacajadescargainternadeaguasresidualesAseoDesechos = :flagCuentacajadescargainternadeaguasresidualesAseoDesechos")})
public class TbFactibilidadAguasResiduales implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_factibilidad", nullable = false)
    private Long numFactibilidad;
    @Column(name = "flag_potencial_usuario_no_domestico")
    private Boolean flagPotencialUsuarioNoDomestico;
    @Column(name = "id_ciiu_t")
    private String idCiiuT;
    @Column(name = "flag_tratamiento_punto_muestreo")
    private Boolean flagTratamientoPuntoMuestreo;
    @Column(name = "flag_tratamiento_punto_muestreo_interno")
    private Boolean flagTratamientoPuntoMuestreoInterno;
    @Column(name = "flag_aguasintresnodomesticas_ind_aguasresidualesaseoydesechos")
    private Boolean flagAguasintresnodomesticasIndAguasresidualesaseoydesechos;
    @Column(name = "flag_cuentacajadescargainternadeaguasresiduales_no_domesticas")
    private Boolean flagCuentacajadescargainternadeaguasresidualesNoDomesticas;
    @Column(name = "flag_cuentacajadescargainternadeaguasresiduales_aseo_desechos")
    private Boolean flagCuentacajadescargainternadeaguasresidualesAseoDesechos;
    @JoinColumn(name = "num_factibilidad", referencedColumnName = "num_factibilidad")
    @OneToOne(optional = false)
    private TbFactibilidad tbFactibilidad;

    public TbFactibilidadAguasResiduales() {
    }

    public TbFactibilidadAguasResiduales(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public TbFactibilidadAguasResiduales(Long numFactibilidad, Boolean flagPotencialUsuarioNoDomestico) {
        this.numFactibilidad = numFactibilidad;
        this.flagPotencialUsuarioNoDomestico = flagPotencialUsuarioNoDomestico;
    }

    public Long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public Boolean getFlagPotencialUsuarioNoDomestico() {
        return flagPotencialUsuarioNoDomestico;
    }

    public void setFlagPotencialUsuarioNoDomestico(Boolean flagPotencialUsuarioNoDomestico) {
        this.flagPotencialUsuarioNoDomestico = flagPotencialUsuarioNoDomestico;
    }

    public String getIdCiiuT() {
        return idCiiuT;
    }

    public void setIdCiiuT(String idCiiuT) {
        this.idCiiuT = idCiiuT;
    }

    public Boolean getFlagTratamientoPuntoMuestreo() {
        return flagTratamientoPuntoMuestreo;
    }

    public void setFlagTratamientoPuntoMuestreo(Boolean flagTratamientoPuntoMuestreo) {
        this.flagTratamientoPuntoMuestreo = flagTratamientoPuntoMuestreo;
    }

    public Boolean getFlagTratamientoPuntoMuestreoInterno() {
        return flagTratamientoPuntoMuestreoInterno;
    }

    public void setFlagTratamientoPuntoMuestreoInterno(Boolean flagTratamientoPuntoMuestreoInterno) {
        this.flagTratamientoPuntoMuestreoInterno = flagTratamientoPuntoMuestreoInterno;
    }

    public Boolean getFlagAguasintresnodomesticasIndAguasresidualesaseoydesechos() {
        return flagAguasintresnodomesticasIndAguasresidualesaseoydesechos;
    }

    public void setFlagAguasintresnodomesticasIndAguasresidualesaseoydesechos(Boolean flagAguasintresnodomesticasIndAguasresidualesaseoydesechos) {
        this.flagAguasintresnodomesticasIndAguasresidualesaseoydesechos = flagAguasintresnodomesticasIndAguasresidualesaseoydesechos;
    }

    public Boolean getFlagCuentacajadescargainternadeaguasresidualesAseoDesechos() {
        return flagCuentacajadescargainternadeaguasresidualesAseoDesechos;
    }

    public void setFlagCuentacajadescargainternadeaguasresidualesAseoDesechos(Boolean flagCuentacajadescargainternadeaguasresidualesAseoDesechos) {
        this.flagCuentacajadescargainternadeaguasresidualesAseoDesechos = flagCuentacajadescargainternadeaguasresidualesAseoDesechos;
    }

    public Boolean getFlagCuentacajadescargainternadeaguasresidualesNoDomesticas() {
        return flagCuentacajadescargainternadeaguasresidualesNoDomesticas;
    }

    public void setFlagCuentacajadescargainternadeaguasresidualesNoDomesticas(Boolean flagCuentacajadescargainternadeaguasresidualesNoDomesticas) {
        this.flagCuentacajadescargainternadeaguasresidualesNoDomesticas = flagCuentacajadescargainternadeaguasresidualesNoDomesticas;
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
        if (!(object instanceof TbFactibilidadAguasResiduales)) {
            return false;
        }
        TbFactibilidadAguasResiduales other = (TbFactibilidadAguasResiduales) object;
        if ((this.numFactibilidad == null && other.numFactibilidad != null) || (this.numFactibilidad != null && !this.numFactibilidad.equals(other.numFactibilidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "etidades.TbFactibilidadAguasResiduales[ numFactibilidad=" + numFactibilidad + " ]";
    }
    
}
