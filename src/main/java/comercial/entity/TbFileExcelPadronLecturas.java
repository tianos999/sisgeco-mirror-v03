/*
 * To change this template, choose Tools | Templates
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
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_file_excel_padron_lecturas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFileExcelPadronLecturas.findAll", query = "SELECT t FROM TbFileExcelPadronLecturas t"),
    @NamedQuery(name = "TbFileExcelPadronLecturas.findByIdArchivo", query = "SELECT t FROM TbFileExcelPadronLecturas t WHERE t.idArchivo = :idArchivo"),
    @NamedQuery(name = "TbFileExcelPadronLecturas.findByFlagProcesado", query = "SELECT t FROM TbFileExcelPadronLecturas t WHERE t.flagProcesado = :flagProcesado")})
public class TbFileExcelPadronLecturas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_archivo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbFileExcelPadronLecturas")
    @SequenceGenerator(name = "myGeneradorTbFileExcelPadronLecturas", sequenceName = "se_file_excel_padron_lecturas", allocationSize = 1)
    private Long idArchivo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_procesado")
    private boolean flagProcesado;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_ciclo")
    private Integer idCiclo;
    @Column(name = "id_sector")
    private Integer idSector;
    @Column(name = "num_corr_ruta")
    private Integer numCorrRuta;
    @Column(name = "anio")
    private Integer anio;
    @Column(name = "mes")
    private Integer mes;

    public TbFileExcelPadronLecturas() {
    }

    public TbFileExcelPadronLecturas(Long idArchivo) {
        this.idArchivo = idArchivo;
    }

    public TbFileExcelPadronLecturas(Long idArchivo, boolean flagProcesado) {
        this.idArchivo = idArchivo;
        this.flagProcesado = flagProcesado;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdSector() {
        return idSector;
    }

    public void setIdSector(Integer idSector) {
        this.idSector = idSector;
    }

    public Integer getNumCorrRuta() {
        return numCorrRuta;
    }

    public void setNumCorrRuta(Integer numCorrRuta) {
        this.numCorrRuta = numCorrRuta;
    }

    public Long getIdArchivo() {
        return idArchivo;
    }

    public void setIdArchivo(Long idArchivo) {
        this.idArchivo = idArchivo;
    }

    public boolean getFlagProcesado() {
        return flagProcesado;
    }

    public void setFlagProcesado(boolean flagProcesado) {
        this.flagProcesado = flagProcesado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idArchivo != null ? idArchivo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFileExcelPadronLecturas)) {
            return false;
        }
        TbFileExcelPadronLecturas other = (TbFileExcelPadronLecturas) object;
        if ((this.idArchivo == null && other.idArchivo != null) || (this.idArchivo != null && !this.idArchivo.equals(other.idArchivo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbFileExcelPadronLecturas[ idArchivo=" + idArchivo + " ]";
    }
}
