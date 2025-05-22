/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbCliente;
import comercial.entity.TbUnidadUso;
import java.io.Serializable;

/**
 *
 * @author JACOSTA
 */
public class TO_TableBeanBinding_Cliente_UnidadUso implements Serializable {

    public TO_TableBeanBinding_Cliente_UnidadUso() {
    }

    public String getDescAmbito() {
        return descAmbito;
    }

    public void setDescAmbito(String descAmbito) {
        this.descAmbito = descAmbito;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public String getDescSubCate() {
        return descSubCate;
    }

    public void setDescSubCate(String descSubCate) {
        this.descSubCate = descSubCate;
    }

    public String getDescTipoDocumento() {
        return descTipoDocumento;
    }

    public void setDescTipoDocumento(String descTipoDocumento) {
        this.descTipoDocumento = descTipoDocumento;
    }

    public String getDireUsuario() {
        return direUsuario;
    }

    public void setDireUsuario(String direUsuario) {
        this.direUsuario = direUsuario;
    }

    public String getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(String fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public String getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(String fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public Boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(Boolean habilitado) {
        this.habilitado = habilitado;
    }

    public Integer getIdAmbito() {
        return idAmbito;
    }

    public void setIdAmbito(Integer idAmbito) {
        this.idAmbito = idAmbito;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public Integer getIdSubCategoria() {
        return idSubCategoria;
    }

    public void setIdSubCategoria(Integer idSubCategoria) {
        this.idSubCategoria = idSubCategoria;
    }

    public String getIdTipoDocumento() {
        return idTipoDocumento;
    }

    public void setIdTipoDocumento(String idTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public Long getNumAuto() {
        return numAuto;
    }

    public void setNumAuto(Long numAuto) {
        this.numAuto = numAuto;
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

    public TbUnidadUso getTbUnidadUso() {
        return tbUnidadUso;
    }

    public void setTbUnidadUso(TbUnidadUso tbUnidadUso) {
        this.tbUnidadUso = tbUnidadUso;
    }

    public TbCliente getTbCliente() {
        return tbCliente;
    }

    public void setTbCliente(TbCliente tbCliente) {
        this.tbCliente = tbCliente;
    }
    private Long numAuto;
    private String idTipoDocumento;
    private String idCliente;
    private Long numUnidadUso;
    private Long numInscripcion;
    private Integer idCategoria;
    private Integer idSubCategoria;
    private Integer idAmbito;
    private String fechaAlta;
    private String fechaBaja;
    private Boolean habilitado;
    private String nombreUsuario;
    private String direUsuario;
    private String descTipoDocumento;
    private String descCategoria;
    private String descSubCate;
    private String descAmbito;
    private TbUnidadUso tbUnidadUso;
    private TbCliente tbCliente;
}
