/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbSolicitudDatosComplementarios;

/**
 *
 * @author jacosta
 */
public class TO_SolicitudServicioDatosComplementarios {

    private long numSolicitud;
    private String idTipoComplementoSolicitud;
    private Integer idProvincia;
    private Integer idDistrito;
    private String idTipoDocumento;
    private String codigoCliente;
    private String nombre;
    private Integer numZona;
    private Integer numVia;
    private String nroMunicipal;
    private String manzana;
    private String lote;
    private String direccion;
    private String referencia;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String telefono;
    private TO_Zona zona;
    private TO_Via via;
    private String descripcionProvincia;
    private String descripcionDistrito;
    private Integer idTipoServicioPredio;
    private Integer idSituacionPredio; 
    private String descOtroSituacionPredio;
    private Integer idConexionEspecial;
    private Boolean flagVigenciaConexion;
    private Integer mesesVigenciaConexion;
    private String numMedidorInstalado;

    public TO_SolicitudServicioDatosComplementarios() {
    }

    public TO_SolicitudServicioDatosComplementarios(TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios) {
        this.numSolicitud = tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getNumSolicitud();
        this.idTipoComplementoSolicitud = tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT();
        this.idProvincia = tbSolicitudDatosComplementarios.getIdProvincia();
        this.idDistrito = tbSolicitudDatosComplementarios.getIdDistrito();
        this.idTipoDocumento = tbSolicitudDatosComplementarios.getIdTipoDocumentoT();
        this.codigoCliente = tbSolicitudDatosComplementarios.getCodigoCliente();
        this.nombre = tbSolicitudDatosComplementarios.getNombre();
        this.numZona = tbSolicitudDatosComplementarios.getNumZona();
        this.numVia = tbSolicitudDatosComplementarios.getNumVia();
        this.nroMunicipal = tbSolicitudDatosComplementarios.getNroMunicipal();
        this.manzana = tbSolicitudDatosComplementarios.getManzana();
        this.lote = tbSolicitudDatosComplementarios.getLote();
        this.direccion = tbSolicitudDatosComplementarios.getDireccion();
        this.referencia = tbSolicitudDatosComplementarios.getReferencia();
        this.apellidoPaterno = tbSolicitudDatosComplementarios.getApellidoPaterno();
        this.apellidoMaterno = tbSolicitudDatosComplementarios.getApellidoMaterno();
        this.telefono = tbSolicitudDatosComplementarios.getTelefono();
        this.idConexionEspecial=tbSolicitudDatosComplementarios.getIdConexionEspecial();
        this.idTipoServicioPredio=tbSolicitudDatosComplementarios.getIdTipoServicioPredio();
        this.idSituacionPredio=tbSolicitudDatosComplementarios.getIdSituacionPredio();
        this.descOtroSituacionPredio=tbSolicitudDatosComplementarios.getDescOtroSituacionPredio();
        this.flagVigenciaConexion=tbSolicitudDatosComplementarios.getFlagVigenciaConexion();
        this.mesesVigenciaConexion=tbSolicitudDatosComplementarios.getMesesVigenciaConexion();
        this.numMedidorInstalado=tbSolicitudDatosComplementarios.getNumMedidorInstalado();
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(String codigoCliente) {
        this.codigoCliente = codigoCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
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

    public String getIdTipoComplementoSolicitud() {
        return idTipoComplementoSolicitud;
    }

    public void setIdTipoComplementoSolicitud(String idTipoComplementoSolicitud) {
        this.idTipoComplementoSolicitud = idTipoComplementoSolicitud;
    }

    public String getIdTipoDocumento() {
        return idTipoDocumento;
    }

    public void setIdTipoDocumento(String idTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNroMunicipal() {
        return nroMunicipal;
    }

    public void setNroMunicipal(String nroMunicipal) {
        this.nroMunicipal = nroMunicipal;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setVia(TO_Via via) {
        this.via = via;
    }

    public void setZona(TO_Zona zona) {
        this.zona = zona;
    }

    public TO_Via getVia() {
        return via;
    }

    public TO_Zona getZona() {
        return zona;
    }

    public String getDescripcionDistrito() {
        return descripcionDistrito;
    }

    public String getDescripcionProvincia() {
        return descripcionProvincia;
    }

    public void setDescripcionDistrito(String descripcionDistrito) {
        this.descripcionDistrito = descripcionDistrito;
    }

    public void setDescripcionProvincia(String descripcionProvincia) {
        this.descripcionProvincia = descripcionProvincia;
    }
    
    public Integer getIdTipoServicioPredio() {
        return idTipoServicioPredio;
}

    public void setIdTipoServicioPredio(Integer idTipoServicioPredio) {
        this.idTipoServicioPredio = idTipoServicioPredio;
    }

    public Integer getIdSituacionPredio() {
        return idSituacionPredio;
    }

    public void setIdSituacionPredio(Integer idSituacionPredio) {
        this.idSituacionPredio = idSituacionPredio;
    }   

    public Integer getIdConexionEspecial() {
        return idConexionEspecial;
    }

    public void setIdConexionEspecial(Integer idConexionEspecial) {
        this.idConexionEspecial = idConexionEspecial;
    }

    public String getDescOtroSituacionPredio() {
        return descOtroSituacionPredio;
    }

    public void setDescOtroSituacionPredio(String descOtroSituacionPredio) {
        this.descOtroSituacionPredio = descOtroSituacionPredio;
    }

    public Boolean getFlagVigenciaConexion() {
        return flagVigenciaConexion;
    }

    public void setFlagVigenciaConexion(Boolean flagVigenciaConexion) {
        this.flagVigenciaConexion = flagVigenciaConexion;
    }

    public Integer getMesesVigenciaConexion() {
        return mesesVigenciaConexion;
    }

    public void setMesesVigenciaConexion(Integer mesesVigenciaConexion) {
        this.mesesVigenciaConexion = mesesVigenciaConexion;
    }

    public String getNumMedidorInstalado() {
        return numMedidorInstalado;
    }

    public void setNumMedidorInstalado(String numMedidorInstalado) {
        this.numMedidorInstalado = numMedidorInstalado;
    }
    
}
