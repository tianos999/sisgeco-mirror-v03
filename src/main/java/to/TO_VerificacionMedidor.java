/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author LuisGabriel
 */
public class TO_VerificacionMedidor {

    private Long idCorrVerificacionInicial;
    private String idMedidor;
    private String codigoRegistro;
    private String idTipoCertificadoAprobacionT;
    private String numCertificado;
    private String razonSocial;
    private Date fechaEmision;
    private String direccion;
    private String numExpediente;
    /*DATOS DE MEDIDOR*/
    private String idMarcaMedidor;
    private String descMarcaMedidor;
    private String idModeloMedidor;
    private String descModeloMedidor;
    private String idFabricanteMedidor;//Debe Guardarse en TbMedidor
    private String idLugarFabricacionT;//Procedencia
    private String anio;
    private String idDiametroT;
    private String idCaudalMedidorT;// Capacidad Medidor = ratio = caudal
    private String idAlcanceMedidorT;//Ya esta
    private String idTipoMedidorT;//Tipo Chorro
    private String numPrecinto;//para Posterior
    private BigDecimal pmaMedidor;
    private BigDecimal tmaMedidor;
    private String idSensibilidadMedidorT;
    /*DATOS DE MEDIDOR*/
    private Integer volumenAntesVerificacion;
    private String lugarInspeccion;
    private String nmpResultado;
    private Date fechaEnsayoPresionEstatica;
    private BigDecimal presionEnsayoPresionEstatica;
    private Integer tiempoEnsayoPresionEstatica;
    private String resultadoEnsayoPresionEstatica;
    private BigDecimal requisitoEnsayoPresionEstatica;
    private String conclusionEnsayoPresionEstatica;
    private Date fechaEnsayoErroresIndicacion;
    private BigDecimal caudalEnsayo1ErroresIndicacion;
    private BigDecimal presionEntrada1ErroresIndicacion;
    private BigDecimal presionSalida1ErroresIndicacion;
    private BigDecimal temperaturaAgua1ErroresIndicacion;
    private BigDecimal volumenPrueba1ErroresIndicacion;
    private BigDecimal error1ErroresIndicacion;
    private BigDecimal requisito1ErroresIndicacion;
    private String conclusion1ErroresIndicacion;
    private BigDecimal caudalEnsayo2ErroresIndicacion;
    private BigDecimal presionEntrada2ErroresIndicacion;
    private BigDecimal presionSalida2ErroresIndicacion;
    private BigDecimal temperaturaAgua2ErroresIndicacion;
    private BigDecimal volumenPrueba2ErroresIndicacion;
    private BigDecimal error2ErroresIndicacion;
    private BigDecimal requisito2ErroresIndicacion;
    private String conclusion2ErroresIndicacion;
    private BigDecimal caudalEnsayo3ErroresIndicacion;
    private BigDecimal presionEntrada3ErroresIndicacion;
    private BigDecimal presionSalida3ErroresIndicacion;
    private BigDecimal temperaturaAgua3ErroresIndicacion;
    private BigDecimal volumenPrueba3ErroresIndicacion;
    private BigDecimal error3ErroresIndicacion;
    private BigDecimal requisito3ErroresIndicacion;
    private String conclusion3ErroresIndicacion;
    private String conclusionErroresIndicacion;
    private String identificacionEquipos1Trazabilidad;
    private String documentosCalibracion1Trazabilidad;
    private Date fechaCalibracion1Trazabilidad;
    private String identificacionEquipos2Trazabilidad;
    private String documentosCalibracion2Trazabilidad;
    private Date fechaCalibracion2Trazabilidad;
    private String observaciones;
    private Date fechaRegistro;
    private String idUsuarioRegistro;

    public TO_VerificacionMedidor() {
    }

    public Long getIdCorrVerificacionInicial() {
        return idCorrVerificacionInicial;
    }

    public void setIdCorrVerificacionInicial(Long idCorrVerificacionInicial) {
        this.idCorrVerificacionInicial = idCorrVerificacionInicial;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getCodigoRegistro() {
        return codigoRegistro;
    }

    public void setCodigoRegistro(String codigoRegistro) {
        this.codigoRegistro = codigoRegistro;
    }

    public String getIdTipoCertificadoAprobacionT() {
        return idTipoCertificadoAprobacionT;
    }

    public void setIdTipoCertificadoAprobacionT(String idTipoCertificadoAprobacionT) {
        this.idTipoCertificadoAprobacionT = idTipoCertificadoAprobacionT;
    }

    public String getNumCertificado() {
        return numCertificado;
    }

    public void setNumCertificado(String numCertificado) {
        this.numCertificado = numCertificado;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNumExpediente() {
        return numExpediente;
    }

    public void setNumExpediente(String numExpediente) {
        this.numExpediente = numExpediente;
    }

    public String getIdMarcaMedidor() {
        return idMarcaMedidor;
    }

    public void setIdMarcaMedidor(String idMarcaMedidor) {
        this.idMarcaMedidor = idMarcaMedidor;
    }

    public String getDescMarcaMedidor() {
        return descMarcaMedidor;
    }

    public void setDescMarcaMedidor(String descMarcaMedidor) {
        this.descMarcaMedidor = descMarcaMedidor;
    }

    public String getIdModeloMedidor() {
        return idModeloMedidor;
    }

    public void setIdModeloMedidor(String idModeloMedidor) {
        this.idModeloMedidor = idModeloMedidor;
    }

    public String getDescModeloMedidor() {
        return descModeloMedidor;
    }

    public void setDescModeloMedidor(String descModeloMedidor) {
        this.descModeloMedidor = descModeloMedidor;
    }

    public String getIdFabricanteMedidor() {
        return idFabricanteMedidor;
    }

    public void setIdFabricanteMedidor(String idFabricanteMedidor) {
        this.idFabricanteMedidor = idFabricanteMedidor;
    }

    public String getIdLugarFabricacionT() {
        return idLugarFabricacionT;
    }

    public void setIdLugarFabricacionT(String idLugarFabricacionT) {
        this.idLugarFabricacionT = idLugarFabricacionT;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public String getIdDiametroT() {
        return idDiametroT;
    }

    public void setIdDiametroT(String idDiametroT) {
        this.idDiametroT = idDiametroT;
    }

    public String getIdTipoMedidorT() {
        return idTipoMedidorT;
    }

    public void setIdTipoMedidorT(String idTipoMedidorT) {
        this.idTipoMedidorT = idTipoMedidorT;
    }

    public String getNumPrecinto() {
        return numPrecinto;
    }

    public void setNumPrecinto(String numPrecinto) {
        this.numPrecinto = numPrecinto;
    }

    public String getIdCaudalMedidorT() {
        return idCaudalMedidorT;
    }

    public void setIdCaudalMedidorT(String idCaudalMedidorT) {
        this.idCaudalMedidorT = idCaudalMedidorT;
    }

    public String getIdAlcanceMedidorT() {
        return idAlcanceMedidorT;
    }

    public void setIdAlcanceMedidorT(String idAlcanceMedidorT) {
        this.idAlcanceMedidorT = idAlcanceMedidorT;
    }

    public BigDecimal getPmaMedidor() {
        return pmaMedidor;
    }

    public void setPmaMedidor(BigDecimal pmaMedidor) {
        this.pmaMedidor = pmaMedidor;
    }

    public BigDecimal getTmaMedidor() {
        return tmaMedidor;
    }

    public void setTmaMedidor(BigDecimal tmaMedidor) {
        this.tmaMedidor = tmaMedidor;
    }

    public String getIdClaseSensibilidadT() {
        return idSensibilidadMedidorT;
    }

    public void setIdClaseSensibilidadT(String idSensibilidadMedidorT) {
        this.idSensibilidadMedidorT = idSensibilidadMedidorT;
    }

    public Integer getVolumenAntesVerificacion() {
        return volumenAntesVerificacion;
    }

    public void setVolumenAntesVerificacion(Integer volumenAntesVerificacion) {
        this.volumenAntesVerificacion = volumenAntesVerificacion;
    }

    public String getLugarInspeccion() {
        return lugarInspeccion;
    }

    public void setLugarInspeccion(String lugarInspeccion) {
        this.lugarInspeccion = lugarInspeccion;
    }

    public String getNmpResultado() {
        return nmpResultado;
    }

    public void setNmpResultado(String nmpResultado) {
        this.nmpResultado = nmpResultado;
    }

    public Date getFechaEnsayoPresionEstatica() {
        return fechaEnsayoPresionEstatica;
    }

    public void setFechaEnsayoPresionEstatica(Date fechaEnsayoPresionEstatica) {
        this.fechaEnsayoPresionEstatica = fechaEnsayoPresionEstatica;
    }

    public BigDecimal getPresionEnsayoPresionEstatica() {
        return presionEnsayoPresionEstatica;
    }

    public void setPresionEnsayoPresionEstatica(BigDecimal presionEnsayoPresionEstatica) {
        this.presionEnsayoPresionEstatica = presionEnsayoPresionEstatica;
    }

    public Integer getTiempoEnsayoPresionEstatica() {
        return tiempoEnsayoPresionEstatica;
    }

    public void setTiempoEnsayoPresionEstatica(Integer tiempoEnsayoPresionEstatica) {
        this.tiempoEnsayoPresionEstatica = tiempoEnsayoPresionEstatica;
    }

    public String getResultadoEnsayoPresionEstatica() {
        return resultadoEnsayoPresionEstatica;
    }

    public void setResultadoEnsayoPresionEstatica(String resultadoEnsayoPresionEstatica) {
        this.resultadoEnsayoPresionEstatica = resultadoEnsayoPresionEstatica;
    }

    public BigDecimal getRequisitoEnsayoPresionEstatica() {
        return requisitoEnsayoPresionEstatica;
    }

    public void setRequisitoEnsayoPresionEstatica(BigDecimal requisitoEnsayoPresionEstatica) {
        this.requisitoEnsayoPresionEstatica = requisitoEnsayoPresionEstatica;
    }

    public String getConclusionEnsayoPresionEstatica() {
        return conclusionEnsayoPresionEstatica;
    }

    public void setConclusionEnsayoPresionEstatica(String conclusionEnsayoPresionEstatica) {
        this.conclusionEnsayoPresionEstatica = conclusionEnsayoPresionEstatica;
    }

    public Date getFechaEnsayoErroresIndicacion() {
        return fechaEnsayoErroresIndicacion;
    }

    public void setFechaEnsayoErroresIndicacion(Date fechaEnsayoErroresIndicacion) {
        this.fechaEnsayoErroresIndicacion = fechaEnsayoErroresIndicacion;
    }

    public BigDecimal getCaudalEnsayo1ErroresIndicacion() {
        return caudalEnsayo1ErroresIndicacion;
    }

    public void setCaudalEnsayo1ErroresIndicacion(BigDecimal caudalEnsayo1ErroresIndicacion) {
        this.caudalEnsayo1ErroresIndicacion = caudalEnsayo1ErroresIndicacion;
    }

    public BigDecimal getPresionEntrada1ErroresIndicacion() {
        return presionEntrada1ErroresIndicacion;
    }

    public void setPresionEntrada1ErroresIndicacion(BigDecimal presionEntrada1ErroresIndicacion) {
        this.presionEntrada1ErroresIndicacion = presionEntrada1ErroresIndicacion;
    }

    public BigDecimal getPresionSalida1ErroresIndicacion() {
        return presionSalida1ErroresIndicacion;
    }

    public void setPresionSalida1ErroresIndicacion(BigDecimal presionSalida1ErroresIndicacion) {
        this.presionSalida1ErroresIndicacion = presionSalida1ErroresIndicacion;
    }

    public BigDecimal getTemperaturaAgua1ErroresIndicacion() {
        return temperaturaAgua1ErroresIndicacion;
    }

    public void setTemperaturaAgua1ErroresIndicacion(BigDecimal temperaturaAgua1ErroresIndicacion) {
        this.temperaturaAgua1ErroresIndicacion = temperaturaAgua1ErroresIndicacion;
    }

    public BigDecimal getVolumenPrueba1ErroresIndicacion() {
        return volumenPrueba1ErroresIndicacion;
    }

    public void setVolumenPrueba1ErroresIndicacion(BigDecimal volumenPrueba1ErroresIndicacion) {
        this.volumenPrueba1ErroresIndicacion = volumenPrueba1ErroresIndicacion;
    }

    public BigDecimal getError1ErroresIndicacion() {
        return error1ErroresIndicacion;
    }

    public void setError1ErroresIndicacion(BigDecimal error1ErroresIndicacion) {
        this.error1ErroresIndicacion = error1ErroresIndicacion;
    }

    public BigDecimal getRequisito1ErroresIndicacion() {
        return requisito1ErroresIndicacion;
    }

    public void setRequisito1ErroresIndicacion(BigDecimal requisito1ErroresIndicacion) {
        this.requisito1ErroresIndicacion = requisito1ErroresIndicacion;
    }

    public String getConclusion1ErroresIndicacion() {
        return conclusion1ErroresIndicacion;
    }

    public void setConclusion1ErroresIndicacion(String conclusion1ErroresIndicacion) {
        this.conclusion1ErroresIndicacion = conclusion1ErroresIndicacion;
    }

    public BigDecimal getCaudalEnsayo2ErroresIndicacion() {
        return caudalEnsayo2ErroresIndicacion;
    }

    public void setCaudalEnsayo2ErroresIndicacion(BigDecimal caudalEnsayo2ErroresIndicacion) {
        this.caudalEnsayo2ErroresIndicacion = caudalEnsayo2ErroresIndicacion;
    }

    public BigDecimal getPresionEntrada2ErroresIndicacion() {
        return presionEntrada2ErroresIndicacion;
    }

    public void setPresionEntrada2ErroresIndicacion(BigDecimal presionEntrada2ErroresIndicacion) {
        this.presionEntrada2ErroresIndicacion = presionEntrada2ErroresIndicacion;
    }

    public BigDecimal getPresionSalida2ErroresIndicacion() {
        return presionSalida2ErroresIndicacion;
    }

    public void setPresionSalida2ErroresIndicacion(BigDecimal presionSalida2ErroresIndicacion) {
        this.presionSalida2ErroresIndicacion = presionSalida2ErroresIndicacion;
    }

    public BigDecimal getTemperaturaAgua2ErroresIndicacion() {
        return temperaturaAgua2ErroresIndicacion;
    }

    public void setTemperaturaAgua2ErroresIndicacion(BigDecimal temperaturaAgua2ErroresIndicacion) {
        this.temperaturaAgua2ErroresIndicacion = temperaturaAgua2ErroresIndicacion;
    }

    public BigDecimal getVolumenPrueba2ErroresIndicacion() {
        return volumenPrueba2ErroresIndicacion;
    }

    public void setVolumenPrueba2ErroresIndicacion(BigDecimal volumenPrueba2ErroresIndicacion) {
        this.volumenPrueba2ErroresIndicacion = volumenPrueba2ErroresIndicacion;
    }

    public BigDecimal getError2ErroresIndicacion() {
        return error2ErroresIndicacion;
    }

    public void setError2ErroresIndicacion(BigDecimal error2ErroresIndicacion) {
        this.error2ErroresIndicacion = error2ErroresIndicacion;
    }

    public BigDecimal getRequisito2ErroresIndicacion() {
        return requisito2ErroresIndicacion;
    }

    public void setRequisito2ErroresIndicacion(BigDecimal requisito2ErroresIndicacion) {
        this.requisito2ErroresIndicacion = requisito2ErroresIndicacion;
    }

    public String getConclusion2ErroresIndicacion() {
        return conclusion2ErroresIndicacion;
    }

    public void setConclusion2ErroresIndicacion(String conclusion2ErroresIndicacion) {
        this.conclusion2ErroresIndicacion = conclusion2ErroresIndicacion;
    }

    public BigDecimal getCaudalEnsayo3ErroresIndicacion() {
        return caudalEnsayo3ErroresIndicacion;
    }

    public void setCaudalEnsayo3ErroresIndicacion(BigDecimal caudalEnsayo3ErroresIndicacion) {
        this.caudalEnsayo3ErroresIndicacion = caudalEnsayo3ErroresIndicacion;
    }

    public BigDecimal getPresionEntrada3ErroresIndicacion() {
        return presionEntrada3ErroresIndicacion;
    }

    public void setPresionEntrada3ErroresIndicacion(BigDecimal presionEntrada3ErroresIndicacion) {
        this.presionEntrada3ErroresIndicacion = presionEntrada3ErroresIndicacion;
    }

    public BigDecimal getPresionSalida3ErroresIndicacion() {
        return presionSalida3ErroresIndicacion;
    }

    public void setPresionSalida3ErroresIndicacion(BigDecimal presionSalida3ErroresIndicacion) {
        this.presionSalida3ErroresIndicacion = presionSalida3ErroresIndicacion;
    }

    public BigDecimal getTemperaturaAgua3ErroresIndicacion() {
        return temperaturaAgua3ErroresIndicacion;
    }

    public void setTemperaturaAgua3ErroresIndicacion(BigDecimal temperaturaAgua3ErroresIndicacion) {
        this.temperaturaAgua3ErroresIndicacion = temperaturaAgua3ErroresIndicacion;
    }

    public BigDecimal getVolumenPrueba3ErroresIndicacion() {
        return volumenPrueba3ErroresIndicacion;
    }

    public void setVolumenPrueba3ErroresIndicacion(BigDecimal volumenPrueba3ErroresIndicacion) {
        this.volumenPrueba3ErroresIndicacion = volumenPrueba3ErroresIndicacion;
    }

    public BigDecimal getError3ErroresIndicacion() {
        return error3ErroresIndicacion;
    }

    public void setError3ErroresIndicacion(BigDecimal error3ErroresIndicacion) {
        this.error3ErroresIndicacion = error3ErroresIndicacion;
    }

    public BigDecimal getRequisito3ErroresIndicacion() {
        return requisito3ErroresIndicacion;
    }

    public void setRequisito3ErroresIndicacion(BigDecimal requisito3ErroresIndicacion) {
        this.requisito3ErroresIndicacion = requisito3ErroresIndicacion;
    }

    public String getConclusion3ErroresIndicacion() {
        return conclusion3ErroresIndicacion;
    }

    public void setConclusion3ErroresIndicacion(String conclusion3ErroresIndicacion) {
        this.conclusion3ErroresIndicacion = conclusion3ErroresIndicacion;
    }

    public String getConclusionErroresIndicacion() {
        return conclusionErroresIndicacion;
    }

    public void setConclusionErroresIndicacion(String conclusionErroresIndicacion) {
        this.conclusionErroresIndicacion = conclusionErroresIndicacion;
    }

    public String getIdentificacionEquipos1Trazabilidad() {
        return identificacionEquipos1Trazabilidad;
    }

    public void setIdentificacionEquipos1Trazabilidad(String identificacionEquipos1Trazabilidad) {
        this.identificacionEquipos1Trazabilidad = identificacionEquipos1Trazabilidad;
    }

    public String getDocumentosCalibracion1Trazabilidad() {
        return documentosCalibracion1Trazabilidad;
    }

    public void setDocumentosCalibracion1Trazabilidad(String documentosCalibracion1Trazabilidad) {
        this.documentosCalibracion1Trazabilidad = documentosCalibracion1Trazabilidad;
    }

    public Date getFechaCalibracion1Trazabilidad() {
        return fechaCalibracion1Trazabilidad;
    }

    public void setFechaCalibracion1Trazabilidad(Date fechaCalibracion1Trazabilidad) {
        this.fechaCalibracion1Trazabilidad = fechaCalibracion1Trazabilidad;
    }

    public String getIdentificacionEquipos2Trazabilidad() {
        return identificacionEquipos2Trazabilidad;
    }

    public void setIdentificacionEquipos2Trazabilidad(String identificacionEquipos2Trazabilidad) {
        this.identificacionEquipos2Trazabilidad = identificacionEquipos2Trazabilidad;
    }

    public String getDocumentosCalibracion2Trazabilidad() {
        return documentosCalibracion2Trazabilidad;
    }

    public void setDocumentosCalibracion2Trazabilidad(String documentosCalibracion2Trazabilidad) {
        this.documentosCalibracion2Trazabilidad = documentosCalibracion2Trazabilidad;
    }

    public Date getFechaCalibracion2Trazabilidad() {
        return fechaCalibracion2Trazabilidad;
    }

    public void setFechaCalibracion2Trazabilidad(Date fechaCalibracion2Trazabilidad) {
        this.fechaCalibracion2Trazabilidad = fechaCalibracion2Trazabilidad;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getIdSensibilidadMedidorT() {
        return idSensibilidadMedidorT;
    }

    public void setIdSensibilidadMedidorT(String idSensibilidadMedidorT) {
        this.idSensibilidadMedidorT = idSensibilidadMedidorT;
    }

    @Override
    public String toString() {
        return "TO_VerificacionMedidor{" + "idCorrVerificacionInicial=" + idCorrVerificacionInicial + ", idMedidor=" + idMedidor + ", codigoRegistro=" + codigoRegistro + ", idTipoCertificadoAprobacionT=" + idTipoCertificadoAprobacionT + ", numCertificado=" + numCertificado + ", razonSocial=" + razonSocial + ", fechaEmision=" + fechaEmision + ", direccion=" + direccion + ", numExpediente=" + numExpediente + ", idMarcaMedidor=" + idMarcaMedidor + ", descMarcaMedidor=" + descMarcaMedidor + ", idModeloMedidor=" + idModeloMedidor + ", descModeloMedidor=" + descModeloMedidor + ", idFabricanteMedidor=" + idFabricanteMedidor + ", idLugarFabricacionT=" + idLugarFabricacionT + ", anio=" + anio + ", idDiametroT=" + idDiametroT + ", idCaudalMedidorT=" + idCaudalMedidorT + ", idAlcanceMedidorT=" + idAlcanceMedidorT + ", idTipoMedidorT=" + idTipoMedidorT + ", numPrecinto=" + numPrecinto + ", pmaMedidor=" + pmaMedidor + ", tmaMedidor=" + tmaMedidor + ", idSensibilidadMedidorT=" + idSensibilidadMedidorT + ", volumenAntesVerificacion=" + volumenAntesVerificacion + ", lugarInspeccion=" + lugarInspeccion + ", nmpResultado=" + nmpResultado + ", fechaEnsayoPresionEstatica=" + fechaEnsayoPresionEstatica + ", presionEnsayoPresionEstatica=" + presionEnsayoPresionEstatica + ", tiempoEnsayoPresionEstatica=" + tiempoEnsayoPresionEstatica + ", resultadoEnsayoPresionEstatica=" + resultadoEnsayoPresionEstatica + ", requisitoEnsayoPresionEstatica=" + requisitoEnsayoPresionEstatica + ", conclusionEnsayoPresionEstatica=" + conclusionEnsayoPresionEstatica + ", fechaEnsayoErroresIndicacion=" + fechaEnsayoErroresIndicacion + ", caudalEnsayo1ErroresIndicacion=" + caudalEnsayo1ErroresIndicacion + ", presionEntrada1ErroresIndicacion=" + presionEntrada1ErroresIndicacion + ", presionSalida1ErroresIndicacion=" + presionSalida1ErroresIndicacion + ", temperaturaAgua1ErroresIndicacion=" + temperaturaAgua1ErroresIndicacion + ", volumenPrueba1ErroresIndicacion=" + volumenPrueba1ErroresIndicacion + ", error1ErroresIndicacion=" + error1ErroresIndicacion + ", requisito1ErroresIndicacion=" + requisito1ErroresIndicacion + ", conclusion1ErroresIndicacion=" + conclusion1ErroresIndicacion + ", caudalEnsayo2ErroresIndicacion=" + caudalEnsayo2ErroresIndicacion + ", presionEntrada2ErroresIndicacion=" + presionEntrada2ErroresIndicacion + ", presionSalida2ErroresIndicacion=" + presionSalida2ErroresIndicacion + ", temperaturaAgua2ErroresIndicacion=" + temperaturaAgua2ErroresIndicacion + ", volumenPrueba2ErroresIndicacion=" + volumenPrueba2ErroresIndicacion + ", error2ErroresIndicacion=" + error2ErroresIndicacion + ", requisito2ErroresIndicacion=" + requisito2ErroresIndicacion + ", conclusion2ErroresIndicacion=" + conclusion2ErroresIndicacion + ", caudalEnsayo3ErroresIndicacion=" + caudalEnsayo3ErroresIndicacion + ", presionEntrada3ErroresIndicacion=" + presionEntrada3ErroresIndicacion + ", presionSalida3ErroresIndicacion=" + presionSalida3ErroresIndicacion + ", temperaturaAgua3ErroresIndicacion=" + temperaturaAgua3ErroresIndicacion + ", volumenPrueba3ErroresIndicacion=" + volumenPrueba3ErroresIndicacion + ", error3ErroresIndicacion=" + error3ErroresIndicacion + ", requisito3ErroresIndicacion=" + requisito3ErroresIndicacion + ", conclusion3ErroresIndicacion=" + conclusion3ErroresIndicacion + ", conclusionErroresIndicacion=" + conclusionErroresIndicacion + ", identificacionEquipos1Trazabilidad=" + identificacionEquipos1Trazabilidad + ", documentosCalibracion1Trazabilidad=" + documentosCalibracion1Trazabilidad + ", fechaCalibracion1Trazabilidad=" + fechaCalibracion1Trazabilidad + ", identificacionEquipos2Trazabilidad=" + identificacionEquipos2Trazabilidad + ", documentosCalibracion2Trazabilidad=" + documentosCalibracion2Trazabilidad + ", fechaCalibracion2Trazabilidad=" + fechaCalibracion2Trazabilidad + ", observaciones=" + observaciones + ", fechaRegistro=" + fechaRegistro + ", idUsuarioRegistro=" + idUsuarioRegistro + '}';
    }

}
