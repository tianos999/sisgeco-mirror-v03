package to;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Martin
 */
public class TO_AdministrarMedidor implements Serializable {

    private String serie;
    private String lote;
    private String idDiametroT;
    private String idLugarFabricacionT;
    private String idTipoTransmisionT;
    private String idTipoEsferaT;
    private String idSentidoFlujoT;
    private String idTipoLecturaT;
    private String idTipoMedidorT;
    private String idSubtipoMedidorT;
    private String idClaseMedidorT; 
    private String idCapacidadMedidorT; 
    private String idProcedenciaT;
    private String idColorMedidorT; 
    private String idMaterialMedidorT; 
    private String idEstadoMedidorT; 
    private String idCondicionIngresoT;
    private String idExtremosGT; 
    private String numPrecinto; 
    private String fecRegistro;
    private String anio;
    private String idMarca;
    private String idModelo;
    private List<TO_TableBeanBinding_MovimientoMedidor> listaMovimientos;
    private List<TO_TableBeanBinding_PruebaCMedidor> listaPruebas;
    private List<TO_TableBeanBinding_PlanMantenimientoMedidor> listaMantenimiento;
    private List<TO_TableBeanBinding_Precinto> listaPrecintos;
    private String ultimoCliente;
    private String direccion;
    private String provincia;
    private String distrito;
    private String idTipoMedicionMedi;
    private String idEstadoConservacionT;
    private String idTipoUvmT;
    private String idTipoCertificadoAprobacionT;
    private boolean esMedidorRobado;
    private String idFabricanteMedidorT;
    private String idAlcanceMedidorT;
    private BigDecimal pmaMedidor;
    private BigDecimal tmaMedidor;
    private String idSensibilidadMedidorT;
    private String nroCertificadoVerificacion;
    private String fechaVerificacion;
    private BigDecimal errorRelativoQPermanente;
    private BigDecimal errorRelativoQTransicion;
    private BigDecimal errorRelativoQMinimo;
    private String idResultadoT;
    private String idTipoVerificacionMedidor;
    private String idTipoSolicitanteVerificacionMedidor;
    
    public TO_AdministrarMedidor() {
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getIdTipoMedicionMedi() {
        return idTipoMedicionMedi;
    }

    public void setIdTipoMedicionMedi(String idTipoMedicionMedi) {
        this.idTipoMedicionMedi = idTipoMedicionMedi;
    }
    
    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getIdDiametroT() {
        return idDiametroT;
    }

    public void setIdDiametroT(String idDiametroT) {
        this.idDiametroT = idDiametroT;
    }

    public String getIdLugarFabricacionT() {
        return idLugarFabricacionT;
    }

    public void setIdLugarFabricacionT(String idLugarFabricacionT) {
        this.idLugarFabricacionT = idLugarFabricacionT;
    }

    public String getIdTipoTransmisionT() {
        return idTipoTransmisionT;
    }

    public void setIdTipoTransmisionT(String idTipoTransmisionT) {
        this.idTipoTransmisionT = idTipoTransmisionT;
    }

    public String getIdTipoEsferaT() {
        return idTipoEsferaT;
    }

    public void setIdTipoEsferaT(String idTipoEsferaT) {
        this.idTipoEsferaT = idTipoEsferaT;
    }

    public String getIdSentidoFlujoT() {
        return idSentidoFlujoT;
    }

    public void setIdSentidoFlujoT(String idSentidoFlujoT) {
        this.idSentidoFlujoT = idSentidoFlujoT;
    }

    public String getIdTipoLecturaT() {
        return idTipoLecturaT;
    }

    public void setIdTipoLecturaT(String idTipoLecturaT) {
        this.idTipoLecturaT = idTipoLecturaT;
    }

    public String getIdTipoMedidorT() {
        return idTipoMedidorT;
    }

    public void setIdTipoMedidorT(String idTipoMedidorT) {
        this.idTipoMedidorT = idTipoMedidorT;
    }

    public String getIdSubtipoMedidorT() {
        return idSubtipoMedidorT;
    }

    public void setIdSubtipoMedidorT(String idSubtipoMedidorT) {
        this.idSubtipoMedidorT = idSubtipoMedidorT;
    }

    public String getIdClaseMedidorT() {
        return idClaseMedidorT;
    }

    public void setIdClaseMedidorT(String idClaseMedidorT) {
        this.idClaseMedidorT = idClaseMedidorT;
    }

    public String getIdCapacidadMedidorT() {
        return idCapacidadMedidorT;
    }

    public void setIdCapacidadMedidorT(String idCapacidadMedidorT) {
        this.idCapacidadMedidorT = idCapacidadMedidorT;
    }

    public String getIdProcedenciaT() {
        return idProcedenciaT;
    }

    public void setIdProcedenciaT(String idProcedenciaT) {
        this.idProcedenciaT = idProcedenciaT;
    }

    public String getIdColorMedidorT() {
        return idColorMedidorT;
    }

    public void setIdColorMedidorT(String idColorMedidorT) {
        this.idColorMedidorT = idColorMedidorT;
    }

    public String getIdMaterialMedidorT() {
        return idMaterialMedidorT;
    }

    public void setIdMaterialMedidorT(String idMaterialMedidorT) {
        this.idMaterialMedidorT = idMaterialMedidorT;
    }

    public String getIdEstadoMedidorT() {
        return idEstadoMedidorT;
    }

    public void setIdEstadoMedidorT(String idEstadoMedidorT) {
        this.idEstadoMedidorT = idEstadoMedidorT;
    }

    public String getIdCondicionIngresoT() {
        return idCondicionIngresoT;
    }

    public void setIdCondicionIngresoT(String idCondicionIngresoT) {
        this.idCondicionIngresoT = idCondicionIngresoT;
    }

    public String getIdExtremosGT() {
        return idExtremosGT;
    }

    public void setIdExtremosGT(String idExtremosGT) {
        this.idExtremosGT = idExtremosGT;
    }

    public String getNumPrecinto() {
        return numPrecinto;
    }

    public void setNumPrecinto(String numPrecinto) {
        this.numPrecinto = numPrecinto;
    }

    public String getFecRegistro() {
        return fecRegistro;
    }

    public void setFecRegistro(String fecRegistro) {
        this.fecRegistro = fecRegistro;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public String getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(String idMarca) {
        this.idMarca = idMarca;
    }

    public void setIdModelo(String idModelo) {
        this.idModelo = idModelo;
    }

    public String getIdModelo() {
        return idModelo;
    }

    public void setListaMovimientos(List<TO_TableBeanBinding_MovimientoMedidor> listaMovimientos) {
        this.listaMovimientos = listaMovimientos;
    }

    public List<TO_TableBeanBinding_MovimientoMedidor> getListaMovimientos() {
        return listaMovimientos;
    }

    public List<TO_TableBeanBinding_PruebaCMedidor> getListaPruebas() {
        return listaPruebas;
    }

    public void setListaPruebas(List<TO_TableBeanBinding_PruebaCMedidor> listaPruebas) {
        this.listaPruebas = listaPruebas;
    }

    public List<TO_TableBeanBinding_PlanMantenimientoMedidor> getListaMantenimiento() {
        return listaMantenimiento;
    }

    public void setListaMantenimiento(List<TO_TableBeanBinding_PlanMantenimientoMedidor> listaMantenimiento) {
        this.listaMantenimiento = listaMantenimiento;
    }

    public List<TO_TableBeanBinding_Precinto> getListaPrecintos() {
        return listaPrecintos;
    }

    public void setListaPrecintos(List<TO_TableBeanBinding_Precinto> listaPrecintos) {
        this.listaPrecintos = listaPrecintos;
    }

    public String getUltimoCliente() {
        return ultimoCliente;
    }

    public void setUltimoCliente(String ultimoCliente) {
        this.ultimoCliente = ultimoCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getIdEstadoConservacionT() {
        return idEstadoConservacionT;
    }

    public void setIdEstadoConservacionT(String idEstadoConservacionT) {
        this.idEstadoConservacionT = idEstadoConservacionT;
    }

    public boolean getEsMedidorRobado() {
        return esMedidorRobado;
    }

    public void setEsMedidorRobado(boolean esMedidorRobado) {
        this.esMedidorRobado = esMedidorRobado;
    }

    public String getIdTipoUvmT() {
        return idTipoUvmT;
    }

    public void setIdTipoUvmT(String idTipoUvmT) {
        this.idTipoUvmT = idTipoUvmT;
    }

    public String getIdTipoCertificadoAprobacionT() {
        return idTipoCertificadoAprobacionT;
    }

    public void setIdTipoCertificadoAprobacionT(String idTipoCertificadoAprobacionT) {
        this.idTipoCertificadoAprobacionT = idTipoCertificadoAprobacionT;
    }

    public String getIdFabricanteMedidorT() {
        return idFabricanteMedidorT;
    }

    public void setIdFabricanteMedidorT(String idFabricanteMedidorT) {
        this.idFabricanteMedidorT = idFabricanteMedidorT;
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

    public String getIdSensibilidadMedidorT() {
        return idSensibilidadMedidorT;
    }

    public void setIdSensibilidadMedidorT(String idSensibilidadMedidorT) {
        this.idSensibilidadMedidorT = idSensibilidadMedidorT;
    }

    public String getNroCertificadoVerificacion() {
        return nroCertificadoVerificacion;
    }

    public void setNroCertificadoVerificacion(String nroCertificadoVerificacion) {
        this.nroCertificadoVerificacion = nroCertificadoVerificacion;
    }

    public String getFechaVerificacion() {
        return fechaVerificacion;
    }

    public void setFechaVerificacion(String fechaVerificacion) {
        this.fechaVerificacion = fechaVerificacion;
    }

    public BigDecimal getErrorRelativoQPermanente() {
        return errorRelativoQPermanente;
    }

    public void setErrorRelativoQPermanente(BigDecimal errorRelativoQPermanente) {
        this.errorRelativoQPermanente = errorRelativoQPermanente;
    }

    public BigDecimal getErrorRelativoQTransicion() {
        return errorRelativoQTransicion;
    }

    public void setErrorRelativoQTransicion(BigDecimal errorRelativoQTransicion) {
        this.errorRelativoQTransicion = errorRelativoQTransicion;
    }

    public BigDecimal getErrorRelativoQMinimo() {
        return errorRelativoQMinimo;
    }

    public void setErrorRelativoQMinimo(BigDecimal errorRelativoQMinimo) {
        this.errorRelativoQMinimo = errorRelativoQMinimo;
    }

    public String getIdResultadoT() {
        return idResultadoT;
    }

    public void setIdResultadoT(String idResultadoT) {
        this.idResultadoT = idResultadoT;
    }

    public String getIdTipoVerificacionMedidor() {
        return idTipoVerificacionMedidor;
    }

    public void setIdTipoVerificacionMedidor(String idTipoVerificacionMedidor) {
        this.idTipoVerificacionMedidor = idTipoVerificacionMedidor;
    }

    public String getIdTipoSolicitanteVerificacionMedidor() {
        return idTipoSolicitanteVerificacionMedidor;
    }

    public void setIdTipoSolicitanteVerificacionMedidor(String idTipoSolicitanteVerificacionMedidor) {
        this.idTipoSolicitanteVerificacionMedidor = idTipoSolicitanteVerificacionMedidor;
    }
    
}
