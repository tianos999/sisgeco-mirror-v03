/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

/**
 *
 * @author pk
 */
public class TO_TbReclamoInspeccionInterna implements Serializable {

    private Long idCorrReclamoInspeccionInterna;
    private Long idReclamo;
    private long numInscripcion;
    private Date fecha;
    private Date horaInicio;
    private Date horaFin;
    private String sFecha;
    private String sHoraInicio;
    private String sHoraFin;
    private String idCliente;//se cambio de dni (char 8) a idCliente varchar 12 para que acepte carnet de extranjeria 
    private String apPaterno;
    private String apMaterno;
    private String nombres;
    private String razonSocial;
    private Integer idProvincia;
    private String nombreProvincia;
    private Integer idDistrito;
    private String nombreDistrito;
    private String via;
    private String zona;
    private String numero;
    private String manzana;
    private String lote;
    private String idMedidor;
    private String diametroMedidor;
    private Integer medidorUltimaLectura;
    private Integer nroSocial;
    private Integer nroDomestica;
    private Integer nroComercial;
    private Integer nroIndustrial;
    private Integer nroEstatal;
    private String nVia;
    private String nZona;
    private String nNumero;
    private String nManzana;
    private String nLote;
    private Integer nIdProvincia;
    private Integer nIdDistrito;
    private Integer nroSocialOcupada;
    private Integer nroSocialDesocupada;
    private Integer nroDomesticaOcupada;
    private Integer nroDomesticaDesocupada;
    private Integer nroComercialOcupada;
    private Integer nroComercialDesocupada;
    private Integer nroIndustrialOcupada;
    private Integer nroIndustrialDesocupada;
    private Integer idEstadoAbastecimientoInspeccionT;
    private String observacionInstalaciones;
    private BigInteger idCorrTbReclamoInspeccionPersona;
    private Boolean flagFugasVisibles;
    private Boolean flagFugasNovisibles;
    private Integer nroEstatalOcupada;
    private Integer nroEstatalDesocupada;
    private String personaPresenteNombres;
    private String personaPresenteDni;
    private Boolean personaPresenteFlagEsReclamante;
    private String idPersonaPresenteTipoT;
    private String personaPresenteObservaciones;
    private Long idCorrRecursoReconsideracion;
    private Boolean flagInspeccionInternaRealizada;
    private Integer numActa;    
    private List<TO_TbReclamoInspeccionInternaInstalaciones>  instalaciones;  

    public TO_TbReclamoInspeccionInterna() {
    }

    public TO_TbReclamoInspeccionInterna(Long idCorrReclamoInspeccionInterna) {
        this.idCorrReclamoInspeccionInterna = idCorrReclamoInspeccionInterna;
    }

    public TO_TbReclamoInspeccionInterna(Long idCorrReclamoInspeccionInterna, long numInscripcion, String idCliente, String apPaterno, String apMaterno, String nombres) {
        this.idCorrReclamoInspeccionInterna = idCorrReclamoInspeccionInterna;
        this.numInscripcion = numInscripcion;
        this.idCliente = idCliente;
        this.apPaterno = apPaterno;
        this.apMaterno = apMaterno;
        this.nombres = nombres;
    }

    public Long getIdCorrReclamoInspeccionInterna() {
        return idCorrReclamoInspeccionInterna;
    }

    public Long getIdReclamo() {
        return idReclamo;
    }

    public void setIdReclamo(Long idReclamo) {
        this.idReclamo = idReclamo;
    }

    public void setIdCorrReclamoInspeccionInterna(Long idCorrReclamoInspeccionInterna) {
        this.idCorrReclamoInspeccionInterna = idCorrReclamoInspeccionInterna;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Date horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Date getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Date horaFin) {
        this.horaFin = horaFin;
    }

    public String getsFecha() {
        return sFecha;
    }

    public void setsFecha(String sFecha) {
        this.sFecha = sFecha;
    }

    public String getsHoraInicio() {
        return sHoraInicio;
    }

    public void setsHoraInicio(String sHoraInicio) {
        this.sHoraInicio = sHoraInicio;
    }

    public String getsHoraFin() {
        return sHoraFin;
    }

    public void setsHoraFin(String sHoraFin) {
        this.sHoraFin = sHoraFin;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getApPaterno() {
        return apPaterno;
    }

    public void setApPaterno(String apPaterno) {
        this.apPaterno = apPaterno;
    }

    public String getApMaterno() {
        return apMaterno;
    }

    public void setApMaterno(String apMaterno) {
        this.apMaterno = apMaterno;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getVia() {
        return via;
    }

    public void setVia(String via) {
        this.via = via;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getDiametroMedidor() {
        return diametroMedidor;
    }

    public void setDiametroMedidor(String diametroMedidor) {
        this.diametroMedidor = diametroMedidor;
    }

    public Integer getMedidorUltimaLectura() {
        return medidorUltimaLectura;
    }

    public void setMedidorUltimaLectura(Integer medidorUltimaLectura) {
        this.medidorUltimaLectura = medidorUltimaLectura;
    }

    public Integer getNroSocial() {
        return nroSocial;
    }

    public void setNroSocial(Integer nroSocial) {
        this.nroSocial = nroSocial;
    }

    public Integer getNroDomestica() {
        return nroDomestica;
    }

    public void setNroDomestica(Integer nroDomestica) {
        this.nroDomestica = nroDomestica;
    }

    public Integer getNroComercial() {
        return nroComercial;
    }

    public void setNroComercial(Integer nroComercial) {
        this.nroComercial = nroComercial;
    }

    public Integer getNroIndustrial() {
        return nroIndustrial;
    }

    public void setNroIndustrial(Integer nroIndustrial) {
        this.nroIndustrial = nroIndustrial;
    }

    public Integer getNroEstatal() {
        return nroEstatal;
    }

    public void setNroEstatal(Integer nroEstatal) {
        this.nroEstatal = nroEstatal;
    }

    public String getNVia() {
        return nVia;
    }

    public void setNVia(String nVia) {
        this.nVia = nVia;
    }

    public String getNZona() {
        return nZona;
    }

    public void setNZona(String nZona) {
        this.nZona = nZona;
    }

    public String getNNumero() {
        return nNumero;
    }

    public void setNNumero(String nNumero) {
        this.nNumero = nNumero;
    }

    public String getNManzana() {
        return nManzana;
    }

    public void setNManzana(String nManzana) {
        this.nManzana = nManzana;
    }

    public String getNLote() {
        return nLote;
    }

    public void setNLote(String nLote) {
        this.nLote = nLote;
    }

    public Integer getNIdProvincia() {
        return nIdProvincia;
    }

    public void setNIdProvincia(Integer nIdProvincia) {
        this.nIdProvincia = nIdProvincia;
    }

    public Integer getNIdDistrito() {
        return nIdDistrito;
    }

    public void setNIdDistrito(Integer nIdDistrito) {
        this.nIdDistrito = nIdDistrito;
    }

    public Integer getNroSocialOcupada() {
        return nroSocialOcupada;
    }

    public void setNroSocialOcupada(Integer nroSocialOcupada) {
        this.nroSocialOcupada = nroSocialOcupada;
    }

    public Integer getNroSocialDesocupada() {
        return nroSocialDesocupada;
    }

    public void setNroSocialDesocupada(Integer nroSocialDesocupada) {
        this.nroSocialDesocupada = nroSocialDesocupada;
    }

    public Integer getNroDomesticaOcupada() {
        return nroDomesticaOcupada;
    }

    public void setNroDomesticaOcupada(Integer nroDomesticaOcupada) {
        this.nroDomesticaOcupada = nroDomesticaOcupada;
    }

    public Integer getNroDomesticaDesocupada() {
        return nroDomesticaDesocupada;
    }

    public void setNroDomesticaDesocupada(Integer nroDomesticaDesocupada) {
        this.nroDomesticaDesocupada = nroDomesticaDesocupada;
    }

    public Integer getNroComercialOcupada() {
        return nroComercialOcupada;
    }

    public void setNroComercialOcupada(Integer nroComercialOcupada) {
        this.nroComercialOcupada = nroComercialOcupada;
    }

    public Integer getNroComercialDesocupada() {
        return nroComercialDesocupada;
    }

    public void setNroComercialDesocupada(Integer nroComercialDesocupada) {
        this.nroComercialDesocupada = nroComercialDesocupada;
    }

    public Integer getNroIndustrialOcupada() {
        return nroIndustrialOcupada;
    }

    public void setNroIndustrialOcupada(Integer nroIndustrialOcupada) {
        this.nroIndustrialOcupada = nroIndustrialOcupada;
    }

    public Integer getNroIndustrialDesocupada() {
        return nroIndustrialDesocupada;
    }

    public void setNroIndustrialDesocupada(Integer nroIndustrialDesocupada) {
        this.nroIndustrialDesocupada = nroIndustrialDesocupada;
    }

    public Integer getIdEstadoAbastecimientoInspeccionT() {
        return idEstadoAbastecimientoInspeccionT;
    }

    public void setIdEstadoAbastecimientoInspeccionT(Integer idEstadoAbastecimientoInspeccionT) {
        this.idEstadoAbastecimientoInspeccionT = idEstadoAbastecimientoInspeccionT;
    }

    public String getObservacionInstalaciones() {
        return observacionInstalaciones;
    }

    public void setObservacionInstalaciones(String observacionInstalaciones) {
        this.observacionInstalaciones = observacionInstalaciones;
    }

    public BigInteger getIdCorrTbReclamoInspeccionPersona() {
        return idCorrTbReclamoInspeccionPersona;
    }

    public void setIdCorrTbReclamoInspeccionPersona(BigInteger idCorrTbReclamoInspeccionPersona) {
        this.idCorrTbReclamoInspeccionPersona = idCorrTbReclamoInspeccionPersona;
    }

    public Boolean getFlagFugasVisibles() {
        return flagFugasVisibles;
    }

    public void setFlagFugasVisibles(Boolean flagFugasVisibles) {
        this.flagFugasVisibles = flagFugasVisibles;
    }

    public Boolean getFlagFugasNovisibles() {
        return flagFugasNovisibles;
    }

    public void setFlagFugasNovisibles(Boolean flagFugasNovisibles) {
        this.flagFugasNovisibles = flagFugasNovisibles;
    }

    public Integer getNroEstatalOcupada() {
        return nroEstatalOcupada;
    }

    public void setNroEstatalOcupada(Integer nroEstatalOcupada) {
        this.nroEstatalOcupada = nroEstatalOcupada;
    }

    public Integer getNroEstatalDesocupada() {
        return nroEstatalDesocupada;
    }

    public void setNroEstatalDesocupada(Integer nroEstatalDesocupada) {
        this.nroEstatalDesocupada = nroEstatalDesocupada;
    }

    public String getNombreDistrito() {
        return nombreDistrito;
    }

    public void setNombreDistrito(String nombreDistrito) {
        this.nombreDistrito = nombreDistrito;
    }

    public String getNombreProvincia() {
        return nombreProvincia;
    }

    public void setNombreProvincia(String nombreProvincia) {
        this.nombreProvincia = nombreProvincia;
    }

    public Integer getnIdDistrito() {
        return nIdDistrito;
    }

    public void setnIdDistrito(Integer nIdDistrito) {
        this.nIdDistrito = nIdDistrito;
    }

    public Integer getnIdProvincia() {
        return nIdProvincia;
    }

    public void setnIdProvincia(Integer nIdProvincia) {
        this.nIdProvincia = nIdProvincia;
    }

    public String getIdPersonaPresenteTipoT() {
        return idPersonaPresenteTipoT;
    }

    public void setIdPersonaPresenteTipoT(String idPersonaPresenteTipoT) {
        this.idPersonaPresenteTipoT = idPersonaPresenteTipoT;
    }

    public String getPersonaPresenteDni() {
        return personaPresenteDni;
    }

    public void setPersonaPresenteDni(String personaPresenteDni) {
        this.personaPresenteDni = personaPresenteDni;
    }

    public Boolean getPersonaPresenteFlagEsReclamante() {
        return personaPresenteFlagEsReclamante;
    }

    public void setPersonaPresenteFlagEsReclamante(Boolean personaPresenteFlagEsReclamante) {
        this.personaPresenteFlagEsReclamante = personaPresenteFlagEsReclamante;
    }

    public String getPersonaPresenteNombres() {
        return personaPresenteNombres;
    }

    public void setPersonaPresenteNombres(String personaPresenteNombres) {
        this.personaPresenteNombres = personaPresenteNombres;
    }

    public String getPersonaPresenteObservaciones() {
        return personaPresenteObservaciones;
    }

    public void setPersonaPresenteObservaciones(String personaPresenteObservaciones) {
        this.personaPresenteObservaciones = personaPresenteObservaciones;
    }

    public Long getIdCorrRecursoReconsideracion() {
        return idCorrRecursoReconsideracion;
    }

    public void setIdCorrRecursoReconsideracion(Long idCorrRecursoReconsideracion) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
    }

    public List<TO_TbReclamoInspeccionInternaInstalaciones> getInstalaciones() {
        return instalaciones;
    }

    public void setInstalaciones(List<TO_TbReclamoInspeccionInternaInstalaciones> instalaciones) {
        this.instalaciones = instalaciones;
    }

    public Boolean getFlagInspeccionInternaRealizada() {
        return flagInspeccionInternaRealizada;
    }

    public void setFlagInspeccionInternaRealizada(Boolean flagInspeccionInternaRealizada) {
        this.flagInspeccionInternaRealizada = flagInspeccionInternaRealizada;
    }

    public Integer getNumActa() {
        return numActa;
    }

    public void setNumActa(Integer numActa) {
        this.numActa = numActa;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoInspeccionInterna != null ? idCorrReclamoInspeccionInterna.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TO_TbReclamoInspeccionInterna)) {
            return false;
        }
        TO_TbReclamoInspeccionInterna other = (TO_TbReclamoInspeccionInterna) object;
        if ((this.idCorrReclamoInspeccionInterna == null && other.idCorrReclamoInspeccionInterna != null) || (this.idCorrReclamoInspeccionInterna != null && !this.idCorrReclamoInspeccionInterna.equals(other.idCorrReclamoInspeccionInterna))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReclamoInspeccionInterna[ idCorrReclamoInspeccionInterna=" + idCorrReclamoInspeccionInterna + " ]";
    }
}
