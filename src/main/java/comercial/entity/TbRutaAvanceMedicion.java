/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_ruta_avance_medicion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRutaAvanceMedicion.findAll", query = "SELECT t FROM TbRutaAvanceMedicion t"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByNumCorrRutaLectura", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.tbRutaAvanceMedicionPK.numCorrRutaLectura = :numCorrRutaLectura"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByIdPeriodoAnio", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.tbRutaAvanceMedicionPK.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByIdPeriodoMes", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.tbRutaAvanceMedicionPK.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByFlagCerrada", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.flagCerrada = :flagCerrada"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByNroSuministrosLeidos", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.nroSuministrosLeidos = :nroSuministrosLeidos"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByIdSector", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.idSector = :idSector"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByIdGrupo", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.idGrupo = :idGrupo"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByNroSuministrosCriticados", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.nroSuministrosCriticados = :nroSuministrosCriticados"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByNroSuministrosAtipicas", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.nroSuministrosAtipicas = :nroSuministrosAtipicas"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByNroSuministrosRegistrados", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.nroSuministrosRegistrados = :nroSuministrosRegistrados"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByIdEstadoRutaLecturaT", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.idEstadoRutaLecturaT = :idEstadoRutaLecturaT"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByIdProvinciaCiclo", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.tbRutaAvanceMedicionPK.idProvinciaCiclo = :idProvinciaCiclo"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByIdDistritoCiclo", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.tbRutaAvanceMedicionPK.idDistritoCiclo = :idDistritoCiclo"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByIdCiclo", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.tbRutaAvanceMedicionPK.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbRutaAvanceMedicion.findByIdUsuarioCierre", query = "SELECT t FROM TbRutaAvanceMedicion t WHERE t.idUsuarioCierre = :idUsuarioCierre")})
public class TbRutaAvanceMedicion implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK;
    @Basic(optional = false)
    @Column(name = "flag_cerrada")
    private boolean flagCerrada;
    @Basic(optional = false)
    @Column(name = "nro_suministros_leidos")
    private int nroSuministrosLeidos;
    @Column(name = "id_sector")
    private Integer idSector;
    @Column(name = "id_grupo")
    private Integer idGrupo;
    @Basic(optional = false)
    @Column(name = "nro_suministros_criticados")
    private int nroSuministrosCriticados;
    @Basic(optional = false)
    @Column(name = "nro_suministros_atipicas")
    private int nroSuministrosAtipicas;
    @Basic(optional = false)
    @Column(name = "nro_suministros_registrados")
    private int nroSuministrosRegistrados;
    @Basic(optional = false)
    @Column(name = "nro_suministros_aprobados")
    private int nroSuministrosAprobados;
    @Basic(optional = false)
    @Column(name = "id_estado_ruta_lectura_t")
    private String idEstadoRutaLecturaT;
    @Column(name = "id_usuario_cierre")
    private String idUsuarioCierre;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumn(name = "num_corr_ruta_lectura", referencedColumnName = "num_corr_ruta_lectura", insertable = false, updatable = false)
    @ManyToOne(optional = false, fetch= FetchType.LAZY)
    private TbRutaLectura tbRutaLectura;
    @JoinColumns({
        @JoinColumn(name = "id_periodo_anio", referencedColumnName = "id_periodo_anio", insertable = false, updatable = false),
        @JoinColumn(name = "id_periodo_mes", referencedColumnName = "id_periodo_mes", insertable = false, updatable = false),
        @JoinColumn(name = "id_provincia_ciclo", referencedColumnName = "id_provincia_ciclo", insertable = false, updatable = false),
        @JoinColumn(name = "id_distrito_ciclo", referencedColumnName = "id_distrito_ciclo", insertable = false, updatable = false),
        @JoinColumn(name = "id_ciclo", referencedColumnName = "id_ciclo", insertable = false, updatable = false)})
    @ManyToOne(optional = false, fetch= FetchType.LAZY)
    private TbCicloMedicion tbCicloMedicion;

    public TbRutaAvanceMedicion() {
    }

    public TbRutaAvanceMedicion(TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) {
        this.tbRutaAvanceMedicionPK = tbRutaAvanceMedicionPK;
    }

    public TbRutaAvanceMedicion(TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK, boolean flagCerrada, int nroSuministrosLeidos, Integer idSector, Integer idGrupo, int nroSuministrosCriticados, int nroSuministrosAtipicas, int nroSuministrosRegistrados, int nroSuministrosAprobados, String idEstadoRutaLecturaT, TbRutaLectura tbRutaLectura, TbCicloMedicion tbCicloMedicion) {
        this.tbRutaAvanceMedicionPK = tbRutaAvanceMedicionPK;
        this.flagCerrada = flagCerrada;
        this.nroSuministrosLeidos = nroSuministrosLeidos;
        this.idSector = idSector;
        this.idGrupo = idGrupo;
        this.nroSuministrosCriticados = nroSuministrosCriticados;
        this.nroSuministrosAtipicas = nroSuministrosAtipicas;
        this.nroSuministrosRegistrados = nroSuministrosRegistrados;
        this.nroSuministrosAprobados = nroSuministrosAprobados;
        this.idEstadoRutaLecturaT = idEstadoRutaLecturaT;
        this.tbRutaLectura = tbRutaLectura;
        this.tbCicloMedicion = tbCicloMedicion;
    }

   

    public TbRutaAvanceMedicion(int numCorrRutaLectura, int idPeriodoAnio, int idPeriodoMes, int idProvinciaCiclo, int idDistritoCiclo, int idCiclo) {
        this.tbRutaAvanceMedicionPK = new TbRutaAvanceMedicionPK(numCorrRutaLectura, idPeriodoAnio, idPeriodoMes, idProvinciaCiclo, idDistritoCiclo, idCiclo);
    }

    public TbRutaAvanceMedicionPK getTbRutaAvanceMedicionPK() {
        return tbRutaAvanceMedicionPK;
    }

    public void setTbRutaAvanceMedicionPK(TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) {
        this.tbRutaAvanceMedicionPK = tbRutaAvanceMedicionPK;
    }

    public boolean getFlagCerrada() {
        return flagCerrada;
    }

    public void setFlagCerrada(boolean flagCerrada) {
        this.flagCerrada = flagCerrada;
    }

    public int getNroSuministrosLeidos() {
        return nroSuministrosLeidos;
    }

    public void setNroSuministrosLeidos(int nroSuministrosLeidos) {
        this.nroSuministrosLeidos = nroSuministrosLeidos;
    }

    public Integer getIdSector() {
        return idSector;
    }

    public void setIdSector(Integer idSector) {
        this.idSector = idSector;
    }

    public Integer getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(Integer idGrupo) {
        this.idGrupo = idGrupo;
    }

    public int getNroSuministrosCriticados() {
        return nroSuministrosCriticados;
    }

    public void setNroSuministrosCriticados(int nroSuministrosCriticados) {
        this.nroSuministrosCriticados = nroSuministrosCriticados;
    }

    public int getNroSuministrosAtipicas() {
        return nroSuministrosAtipicas;
    }

    public void setNroSuministrosAtipicas(int nroSuministrosAtipicas) {
        this.nroSuministrosAtipicas = nroSuministrosAtipicas;
    }

    public int getNroSuministrosRegistrados() {
        return nroSuministrosRegistrados;
    }

    public void setNroSuministrosRegistrados(int nroSuministrosRegistrados) {
        this.nroSuministrosRegistrados = nroSuministrosRegistrados;
    }

    public int getNroSuministrosAprobados() {
        return nroSuministrosAprobados;
    }

    public void setNroSuministrosAprobados(int nroSuministrosAprobados) {
        this.nroSuministrosAprobados = nroSuministrosAprobados;
    }
    
    public String getIdEstadoRutaLecturaT() {
        return idEstadoRutaLecturaT;
    }

    public void setIdEstadoRutaLecturaT(String idEstadoRutaLecturaT) {
        this.idEstadoRutaLecturaT = idEstadoRutaLecturaT;
    }
    
    public String getIdUsuarioCierre() {
        return idUsuarioCierre;
    }

    public void setIdUsuarioCierre(String idUsuarioCierre) {
        this.idUsuarioCierre = idUsuarioCierre;
    }
    
    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }
    
    public TbRutaLectura getTbRutaLectura() {
        return tbRutaLectura;
    }

    public void setTbRutaLectura(TbRutaLectura tbRutaLectura) {
        this.tbRutaLectura = tbRutaLectura;
    }

    public TbCicloMedicion getTbCicloMedicion() {
        return tbCicloMedicion;
    }

    public void setTbCicloMedicion(TbCicloMedicion tbCicloMedicion) {
        this.tbCicloMedicion = tbCicloMedicion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbRutaAvanceMedicionPK != null ? tbRutaAvanceMedicionPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRutaAvanceMedicion)) {
            return false;
        }
        TbRutaAvanceMedicion other = (TbRutaAvanceMedicion) object;
        if ((this.tbRutaAvanceMedicionPK == null && other.tbRutaAvanceMedicionPK != null) || (this.tbRutaAvanceMedicionPK != null && !this.tbRutaAvanceMedicionPK.equals(other.tbRutaAvanceMedicionPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRutaAvanceMedicion[ tbRutaAvanceMedicionPK=" + tbRutaAvanceMedicionPK + " ]";
    }
    
}
