/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbCliente;
import comercial.entity.TbClienteDireccion;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbClientePK;
import helper.Funciones;
import java.io.Serializable;
import pojo.TableBeanBinding_BuscarPredioPorNumInscripcion;
import pojo.TableBeanBinding_Cliente;
import pojo.TableBeanBinding_ClienteDireccion;

/**
 *
 * @author pablojesus
 */
public class TO_Cliente implements Serializable {

    protected TbClientePK tbClientePK;
    private String desTipoDocumentoT;
    private String nombreCliente;
    private String nombreCompletoCliente; //CONCATENACION DE NOMBRE TITULAR; NOMBRE + AM + AP
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String emailCliente;
    private String telefonoCliente;
    private String celularCliente;
    private boolean flagDescuentoPlanilla;
    private boolean recibirEnCorreo;
    private Long idDireccionCliente;
    private TO_Direccion to_ClienteDireccion;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer numZona;
    private Integer numVia;
    private String manzana;
    private String lote;
    private String nroMunicipal;
    private String direccion;
    private String referencia;
    private Boolean informadoInfocorp;
    private String observacion;
    private String descripcionProvincia;
    private String descripcionDistrito;
    private String nombreTitularSuministro; //NOMBRE COMPLETO DEL TITULAR QUE SALE EN RECIBO N + AP + AM 
    private String idTipoSolicitanteReclamoT;
    private String digitoVerificadorDni;
    private String idDocumentoIdentidadTitular; // DATO QUE SE REGISTRARA EN EL REGISTRO E RECLAMO

   // private TableBeanBinding_ClienteDireccion tbbClienteDireccion;
    public TO_Cliente() {
    }

    public TO_Cliente(TbCliente tbCliente) {
        this.tbClientePK = tbCliente.getTbClientePK();
        this.nombreCliente = tbCliente.getNombreCliente() != null ? tbCliente.getNombreCliente() : "";
        this.apellidoPaterno = tbCliente.getApellidoPaterno() != null ? tbCliente.getApellidoPaterno() : "";
        this.apellidoMaterno = tbCliente.getApellidoMaterno() != null ? tbCliente.getApellidoMaterno() : "";
        this.emailCliente = tbCliente.getEmailCliente();
        this.telefonoCliente = tbCliente.getTelefonoCliente();
        this.celularCliente = tbCliente.getCelularCliente();
        this.flagDescuentoPlanilla = tbCliente.getFlagDescuentoPlanilla();
        this.recibirEnCorreo = tbCliente.getRecibirEnCorreo();
        this.nombreCompletoCliente = this.getNombreCompletoCliente(); // N + AP + AM                
        this.nombreTitularSuministro = this.nombreCompletoCliente;
    }
        
    public TO_Cliente(TbClienteOficinaVirtual tbClienteOficinaVirtual, String idDocumentoIdentidadTitular, String nombreTitularSuministro, TableBeanBinding_BuscarPredioPorNumInscripcion tableBeanBinding_BuscarPredioPorNumInscripcion) {
        this.tbClientePK = new TbClientePK(tbClienteOficinaVirtual.getIdTipoDocumentoT(), tbClienteOficinaVirtual.getIdCliente());
        this.nombreCliente = tbClienteOficinaVirtual.getNombreCliente() != null ? tbClienteOficinaVirtual.getNombreCliente() : "";
        this.apellidoPaterno = tbClienteOficinaVirtual.getApellidoPaterno() != null ? tbClienteOficinaVirtual.getApellidoPaterno() : "";
        this.apellidoMaterno = tbClienteOficinaVirtual.getApellidoMaterno() != null ? tbClienteOficinaVirtual.getApellidoMaterno() : "";
        this.emailCliente = tbClienteOficinaVirtual.getEmailCliente();
        this.telefonoCliente = tbClienteOficinaVirtual.getTelefonoCliente();
        this.celularCliente = tbClienteOficinaVirtual.getCelularCliente();                
        this.nombreCompletoCliente = this.getNombreCompletoCliente();
        this.idTipoSolicitanteReclamoT = tbClienteOficinaVirtual.getIdTipoClienteRegistradoOficinaVirtualT();
        this.digitoVerificadorDni = tbClienteOficinaVirtual.getDigitoVerificadorDni();
        
        this.idDocumentoIdentidadTitular = idDocumentoIdentidadTitular;
        this.nombreTitularSuministro = nombreTitularSuministro;
        
        // direccion
        
        this.idProvincia = tableBeanBinding_BuscarPredioPorNumInscripcion.getIdProvincia();
        this.idDistrito = tableBeanBinding_BuscarPredioPorNumInscripcion.getIdDistrito();
        this.numZona = tableBeanBinding_BuscarPredioPorNumInscripcion.getNumZona();
        this.numVia = tableBeanBinding_BuscarPredioPorNumInscripcion.getNumVia();
        this.manzana = tableBeanBinding_BuscarPredioPorNumInscripcion.getManzana();
        this.lote = (tableBeanBinding_BuscarPredioPorNumInscripcion.getLote() == null) ? "" : tableBeanBinding_BuscarPredioPorNumInscripcion.getLote().toString();
        this.nroMunicipal = tableBeanBinding_BuscarPredioPorNumInscripcion.getNumeroMunicipal();
        this.direccion = tableBeanBinding_BuscarPredioPorNumInscripcion.getDireccion();
        
    }
    
    public TO_Cliente(TbClienteOficinaVirtual tbClienteOficinaVirtual) {
        this.tbClientePK = new TbClientePK(tbClienteOficinaVirtual.getIdTipoDocumentoT(), tbClienteOficinaVirtual.getIdCliente());
        this.nombreCliente = tbClienteOficinaVirtual.getNombreCliente() != null ? tbClienteOficinaVirtual.getNombreCliente() : "";
        this.apellidoPaterno = tbClienteOficinaVirtual.getApellidoPaterno() != null ? tbClienteOficinaVirtual.getApellidoPaterno() : "";
        this.apellidoMaterno = tbClienteOficinaVirtual.getApellidoMaterno() != null ? tbClienteOficinaVirtual.getApellidoMaterno() : "";
        this.emailCliente = tbClienteOficinaVirtual.getEmailCliente();
        this.telefonoCliente = tbClienteOficinaVirtual.getTelefonoCliente();
        this.celularCliente = tbClienteOficinaVirtual.getCelularCliente();                
        this.nombreCompletoCliente = this.getNombreCompletoCliente();
        this.idTipoSolicitanteReclamoT = tbClienteOficinaVirtual.getIdTipoClienteRegistradoOficinaVirtualT();
        this.digitoVerificadorDni = tbClienteOficinaVirtual.getDigitoVerificadorDni();        
    }

    public TO_Cliente(TbCliente tbCliente, TbClienteDireccion tbClienteDireccion) {
        this.tbClientePK = tbCliente.getTbClientePK();
        this.nombreCliente = tbCliente.getNombreCliente() != null ? tbCliente.getNombreCliente() : "";
        this.apellidoPaterno = tbCliente.getApellidoPaterno() != null ? tbCliente.getApellidoPaterno() : "";
        this.apellidoMaterno = tbCliente.getApellidoMaterno() != null ? tbCliente.getApellidoMaterno() : "";
        this.emailCliente = tbCliente.getEmailCliente();
        this.telefonoCliente = tbCliente.getTelefonoCliente();
        this.celularCliente = tbCliente.getCelularCliente();
        this.flagDescuentoPlanilla = tbCliente.getFlagDescuentoPlanilla();
        this.recibirEnCorreo = tbCliente.getRecibirEnCorreo();

        this.idDireccionCliente = tbClienteDireccion.getIdDireccionCliente();
        this.idProvincia = tbClienteDireccion.getIdProvincia();
        this.idDistrito = tbClienteDireccion.getIdDistrito();
        this.numZona = tbClienteDireccion.getNumZona();
        this.numVia = tbClienteDireccion.getNumVia();
        this.manzana = tbClienteDireccion.getManzana();
        this.lote = tbClienteDireccion.getLote();
        this.nroMunicipal = tbClienteDireccion.getNroMunicipal();
        this.direccion = tbClienteDireccion.getDireccion();
        this.referencia = tbClienteDireccion.getReferencia();

        this.to_ClienteDireccion = new TO_Direccion(tbClienteDireccion);
    }

    public TO_Cliente(TbClientePK tbClientePK, String nombreCliente, String apellidoPaterno, String apellidoMaterno, String emailCliente, String telefonoCliente, String celularCliente, boolean flagDescuentoPlanilla, boolean recibirEnCorreo, Long idDireccionCliente, Integer idProvincia, Integer idDistrito, Integer numZona, Integer numVia, String manzana, String lote, String nroMunicipal, String direccion, String referencia) {
        this.tbClientePK = tbClientePK;
        this.nombreCliente = nombreCliente;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.emailCliente = emailCliente;
        this.telefonoCliente = telefonoCliente;
        this.celularCliente = celularCliente;
        this.flagDescuentoPlanilla = flagDescuentoPlanilla;
        this.recibirEnCorreo = recibirEnCorreo;
        this.idDireccionCliente = idDireccionCliente;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.numZona = numZona;
        this.numVia = numVia;
        this.manzana = manzana;
        this.lote = lote;
        this.nroMunicipal = nroMunicipal;
        this.direccion = direccion;
        this.referencia = referencia;
    }

    public TO_Cliente(TableBeanBinding_Cliente tbbCliente) {
        this.tbClientePK = new TbClientePK(tbbCliente.getIdTipoDocumentoT(), tbbCliente.getIdCliente());
        this.nombreCliente = tbbCliente.getNombreCliente() != null ? tbbCliente.getNombreCliente() : "";
        this.apellidoPaterno = tbbCliente.getApellidoPaterno() != null ? tbbCliente.getApellidoPaterno() : "";
        this.apellidoMaterno = tbbCliente.getApellidoMaterno() != null ? tbbCliente.getApellidoMaterno() : "";
        this.emailCliente = tbbCliente.getEmailCliente();
        this.telefonoCliente = tbbCliente.getTelefonoCliente();
        this.celularCliente = tbbCliente.getCelularCliente();
        this.flagDescuentoPlanilla = tbbCliente.isFlagDescuentoPlanilla();
        this.recibirEnCorreo = tbbCliente.isRecibirEnCorreo();
        this.observacion = tbbCliente.getObservacion();
    }

    public TO_Cliente(TableBeanBinding_Cliente tbbCliente, TableBeanBinding_ClienteDireccion tbbClienteDireccion) {
        this.tbClientePK = new TbClientePK(tbbCliente.getIdTipoDocumentoT(), tbbCliente.getIdCliente());
        this.nombreCliente = tbbCliente.getNombreCliente() != null ? tbbCliente.getNombreCliente() : "";
        this.apellidoPaterno = tbbCliente.getApellidoPaterno() != null ? tbbCliente.getApellidoPaterno() : "";
        this.apellidoMaterno = tbbCliente.getApellidoMaterno() != null ? tbbCliente.getApellidoMaterno() : "";
        this.emailCliente = tbbCliente.getEmailCliente();
        this.telefonoCliente = tbbCliente.getTelefonoCliente();
        this.celularCliente = tbbCliente.getCelularCliente();
        this.flagDescuentoPlanilla = tbbCliente.isFlagDescuentoPlanilla();
        this.recibirEnCorreo = tbbCliente.isRecibirEnCorreo();

        this.idDireccionCliente = tbbClienteDireccion.getIdDireccionCliente();
        this.idProvincia = tbbClienteDireccion.getIdProvincia();
        this.idDistrito = tbbClienteDireccion.getIdDistrito();
        this.numZona = tbbClienteDireccion.getNumZona();
        this.numVia = tbbClienteDireccion.getNumVia();
        this.manzana = tbbClienteDireccion.getManzana();
        this.lote = tbbClienteDireccion.getLote();
        this.nroMunicipal = tbbClienteDireccion.getNroMunicipal();
        this.direccion = tbbClienteDireccion.getDireccion();
        this.referencia = tbbClienteDireccion.getReferencia();

    }

    /*  public void setTbbClienteDireccion(TableBeanBinding_ClienteDireccion tbbClienteDireccion) {
     this.tbbClienteDireccion = tbbClienteDireccion;
     }

     public TableBeanBinding_ClienteDireccion getTbbClienteDireccion() {
     return tbbClienteDireccion;
     }*/

    public String getDesTipoDocumentoT() {
        return desTipoDocumentoT;
    }

    public void setDesTipoDocumentoT(String desTipoDocumentoT) {
        this.desTipoDocumentoT = desTipoDocumentoT;
    }
    
    public String getNombreCompletoCliente() {
        return Funciones.getNombreCompleto(nombreCliente, apellidoPaterno, apellidoMaterno);
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }

    public TO_Direccion getTo_ClienteDireccion() {
        return to_ClienteDireccion;
    }

    public void setTo_ClienteDireccion(TO_Direccion to_ClienteDireccion) {
        this.to_ClienteDireccion = to_ClienteDireccion;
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

    public String getCelularCliente() {
        return celularCliente;
    }

    public void setCelularCliente(String celularCliente) {
        this.celularCliente = celularCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public boolean isFlagDescuentoPlanilla() {
        return flagDescuentoPlanilla;
    }

    public void setFlagDescuentoPlanilla(boolean flagDescuentoPlanilla) {
        this.flagDescuentoPlanilla = flagDescuentoPlanilla;
    }

    public Long getIdDireccionCliente() {
        return idDireccionCliente;
    }

    public void setIdDireccionCliente(Long idDireccionCliente) {
        this.idDireccionCliente = idDireccionCliente;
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

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNroMunicipal() {
        return nroMunicipal;
    }

    public void setNroMunicipal(String nroMunicipal) {
        this.nroMunicipal = nroMunicipal;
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

    public boolean isRecibirEnCorreo() {
        return recibirEnCorreo;
    }

    public void setRecibirEnCorreo(boolean recibirEnCorreo) {
        this.recibirEnCorreo = recibirEnCorreo;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public TbClientePK getTbClientePK() {
        return tbClientePK;
    }

    public void setTbClientePK(TbClientePK tbClientePK) {
        this.tbClientePK = tbClientePK;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public void setInformadoInfocorp(boolean informadoInfocorp) {
        this.informadoInfocorp = informadoInfocorp;
    }

    public boolean isInformadoInfocorp() {
        return informadoInfocorp==null ? false : informadoInfocorp;
    }

    public void setInformadoInfocorp(Boolean informadoInfocorp) {
        this.informadoInfocorp = informadoInfocorp;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getDescripcionProvincia() {
        return descripcionProvincia;
    }

    public void setDescripcionProvincia(String descripcionProvincia) {
        this.descripcionProvincia = descripcionProvincia;
    }

    public String getDescripcionDistrito() {
        return descripcionDistrito;
    }

    public void setDescripcionDistrito(String descripcionDistrito) {
        this.descripcionDistrito = descripcionDistrito;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getIdTipoSolicitanteReclamoT() {
        return idTipoSolicitanteReclamoT;
    }

    public void setIdTipoSolicitanteReclamoT(String idTipoSolicitanteReclamoT) {
        this.idTipoSolicitanteReclamoT = idTipoSolicitanteReclamoT;
    }

    public String getDigitoVerificadorDni() {
        return digitoVerificadorDni;
    }

    public void setDigitoVerificadorDni(String digitoVerificadorDni) {
        this.digitoVerificadorDni = digitoVerificadorDni;
    }

    public String getIdDocumentoIdentidadTitular() {
        return idDocumentoIdentidadTitular;
    }

    public void setIdDocumentoIdentidadTitular(String idDocumentoIdentidadTitular) {
        this.idDocumentoIdentidadTitular = idDocumentoIdentidadTitular;
    }
    
    @Override
    public String toString() {
        return "TO_Cliente{" + "tbClientePK=" + tbClientePK + ", nombreCliente=" + nombreCliente + ", nombreCompletoCliente=" + nombreCompletoCliente + ", apellidoPaterno=" + apellidoPaterno + ", apellidoMaterno=" + apellidoMaterno + ", emailCliente=" + emailCliente + ", telefonoCliente=" + telefonoCliente + ", celularCliente=" + celularCliente + ", flagDescuentoPlanilla=" + flagDescuentoPlanilla + ", recibirEnCorreo=" + recibirEnCorreo + ", idDireccionCliente=" + idDireccionCliente + ", to_ClienteDireccion=" + to_ClienteDireccion + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", numZona=" + numZona + ", numVia=" + numVia + ", manzana=" + manzana + ", lote=" + lote + ", nroMunicipal=" + nroMunicipal + ", direccion=" + direccion + ", referencia=" + referencia + ", informadoInfocorp=" + informadoInfocorp + ", observacion=" + observacion + ", descripcionProvincia=" + descripcionProvincia + ", descripcionDistrito=" + descripcionDistrito + '}';
    }
    
}
