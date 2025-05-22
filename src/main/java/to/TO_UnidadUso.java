/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbClientePK;
import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class TO_UnidadUso implements Serializable {

    private Long numUnidadUso;
    private Long numInscripcion;
    private String idTipoConsumoT;
    private String descTipoConsumoT;
    private int idProvincia;
    private int idDistrito;
    private int numHabitantes;
    private double prorrateo;
    private boolean vigente;
    private String idCiiuT;
    private String descCiiuT;
    private Long idCorrUnidadUsoUsuario;
    private TbClientePK tbClientePK;
    private String descTipoDocumentoT;
    private String nombreCliente;
    private String nombreCompletoCliente;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private Long idCategoria;
    private String descCategoria;
    private boolean flagTemporal;
    private int duracion;
    private Long idCorrUnidadUsoNombreComercial;
    private String idTipoNegocioT;
    private String descTipoNegocioT;
    private String rucNegocio;
    private String nombreComercial;
    private String tipoUso;
    private int piso;
    private int puntosAgua;
    private String complemento;
    private Boolean flagNueva;

    public TO_UnidadUso() {
    }

    public int getNumHabitantes() {
        return numHabitantes;
    }

    public void setNumHabitantes(int numHabitantes) {
        this.numHabitantes = numHabitantes;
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

    public String getIdCiiuT() {
        return idCiiuT;
    }

    public void setIdCiiuT(String idCiiuT) {
        this.idCiiuT = idCiiuT;
    }

    public Long getIdCorrUnidadUsoUsuario() {
        return idCorrUnidadUsoUsuario;
    }

    public void setIdCorrUnidadUsoUsuario(Long idCorrUnidadUsoUsuario) {
        this.idCorrUnidadUsoUsuario = idCorrUnidadUsoUsuario;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdTipoConsumoT() {
        return idTipoConsumoT;
    }

    public void setIdTipoConsumoT(String idTipoConsumoT) {
        this.idTipoConsumoT = idTipoConsumoT;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumUnidadUso() {
        return numUnidadUso;
    }

    public void setNumUnidadUso(Long numUnidadUso) {
        this.numUnidadUso = numUnidadUso;
    }

    public double getProrrateo() {
        return prorrateo;
    }

    public void setProrrateo(double prorrateo) {
        this.prorrateo = prorrateo;
    }

    public TbClientePK getTbClientePK() {
        return tbClientePK;
    }

    public void setTbClientePK(TbClientePK tbClientePK) {
        this.tbClientePK = tbClientePK;
    }

    public boolean isVigente() {
        return vigente;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public String getDescCiiuT() {
        return descCiiuT;
    }

    public void setDescCiiuT(String descCiiuT) {
        this.descCiiuT = descCiiuT;
    }

    public String getDescTipoConsumoT() {
        return descTipoConsumoT;
    }

    public void setDescTipoConsumoT(String descTipoConsumoT) {
        this.descTipoConsumoT = descTipoConsumoT;
    }

    public String getDescTipoDocumentoT() {
        return descTipoDocumentoT;
    }

    public void setDescTipoDocumentoT(String descTipoDocumentoT) {
        this.descTipoDocumentoT = descTipoDocumentoT;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public boolean getFlagTemporal() {
        return flagTemporal;
    }

    public void setFlagTemporal(boolean flagTemporal) {
        this.flagTemporal = flagTemporal;
    }

    public Long getIdCorrUnidadUsoNombreComercial() {
        return idCorrUnidadUsoNombreComercial;
    }

    public void setIdCorrUnidadUsoNombreComercial(Long idCorrUnidadUsoNombreComercial) {
        this.idCorrUnidadUsoNombreComercial = idCorrUnidadUsoNombreComercial;
    }

    public String getIdTipoNegocioT() {
        return idTipoNegocioT;
    }

    public void setIdTipoNegocioT(String idTipoNegocioT) {
        this.idTipoNegocioT = idTipoNegocioT;
    }

    public String getDescTipoNegocioT() {
        return descTipoNegocioT;
    }

    public void setDescTipoNegocioT(String descTipoNegocioT) {
        this.descTipoNegocioT = descTipoNegocioT;
    }

    public String getRucNegocio() {
        return rucNegocio;
    }

    public void setRucNegocio(String rucNegocio) {
        this.rucNegocio = rucNegocio;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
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

    public Boolean getFlagNueva() {
        return flagNueva;
    }

    public void setFlagNueva(Boolean flagNueva) {
        this.flagNueva = flagNueva;
    }
   
}
