/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbUnidadUso;
import comercial.entity.TbUnidadUsoCliente;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author jacosta
 */
public class TO_TableBeanBinding_UnidadUso implements Serializable {
    // de controlador a Vista

    private long numUnidadUso;
    private Long numInscri;
    private int idAmbito;
    private int idCategoria;
    private int idSubCategoria;
    private int numHabitantes;
    private double prorrateo;
    private String idTipoConsu;
    private String idCIIU;
    private int idProvincia;
    private int idDistrito;
    private String descTipoConsumo = "";
    private String descCIIU = "";
    private String descCate = "";
    private String descSubCate = "";
    private String descAmbito = "";
    private Boolean vigente;
    private String nomCliente;
    private Integer numClientesUnidUso;
    /** registrar suminsitro ***/
    private TbUnidadUsoCliente tbUnidadUsoCliente;
    private TbUnidadUso tbUnidadUso;
    //private TO_Table BeanBinding_Cliente_UnidadUso toClienteUnidadUso;  
    //de controlador a DAO
    private List<TbUnidadUsoCliente> listaClienteUnidadUso;

    public TO_TableBeanBinding_UnidadUso() {
    }

    public TO_TableBeanBinding_UnidadUso(long numUnidadUso, Long numInscri, int idAmbito, int idCategoria, int idSubCategoria, int numHabitantes, double prorrateo, String idTipoConsu, String idCIIU, int idProvincia, int idDistrito, String descCate, String descSubCate, Boolean vigente, String nomCliente) {
        this.numUnidadUso = numUnidadUso;
        this.numInscri = numInscri;
        this.idAmbito = idAmbito;
        this.idCategoria = idCategoria;
        this.idSubCategoria = idSubCategoria;
        this.numHabitantes = numHabitantes;
        this.prorrateo = prorrateo;
        this.idTipoConsu = idTipoConsu;
        this.idCIIU = idCIIU;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.descCate = descCate;
        this.descSubCate = descSubCate;
        this.vigente = vigente;
        this.nomCliente = nomCliente;
    }

    public TbUnidadUsoCliente getTbUnidadUsoCliente() {
        return tbUnidadUsoCliente;
    }

    public void setTbUnidadUsoCliente(TbUnidadUsoCliente tbUnidadUsoCliente) {
        this.tbUnidadUsoCliente = tbUnidadUsoCliente;
    }

    public Boolean getVigente() {
        return vigente;
    }

    public void setVigente(Boolean vigente) {
        this.vigente = vigente;
    }

    public int getNumHabitantes() {
        return numHabitantes;
    }

    public void setNumHabitantes(int numHabitantes) {
        this.numHabitantes = numHabitantes;
    }

    public int getIdAmbito() {
        return idAmbito;
    }

    public void setIdAmbito(int idAmbito) {
        this.idAmbito = idAmbito;
    }

    public String getIdCIIU() {
        return idCIIU;
    }

    public void setIdCIIU(String idCIIU) {
        this.idCIIU = idCIIU;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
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

    public int getIdSubCategoria() {
        return idSubCategoria;
    }

    public void setIdSubCategoria(int idSubCategoria) {
        this.idSubCategoria = idSubCategoria;
    }

    public String getIdTipoConsu() {
        return idTipoConsu;
    }

    public void setIdTipoConsu(String idTipoConsu) {
        this.idTipoConsu = idTipoConsu;
    }

    public Long getNumInscri() {
        return numInscri;
    }

    public void setNumInscri(Long numInscri) {
        this.numInscri = numInscri;
    }

    public long getNumUnidadUso() {
        return numUnidadUso;
    }

    public void setNumUnidadUso(long numUnidadUso) {
        this.numUnidadUso = numUnidadUso;
    }

    public double getProrrateo() {
        return prorrateo;
    }

    public void setProrrateo(double prorrateo) {
        this.prorrateo = prorrateo;
    }

    public String getDescCIIU() {
        return descCIIU;
    }

    public void setDescCIIU(String descCIIU) {
        this.descCIIU = descCIIU;
    }

    public String getDescCate() {
        return descCate;
    }

    public void setDescCate(String descCate) {
        this.descCate = descCate;
    }

    public String getDescSubCate() {
        return descSubCate;
    }

    public void setDescSubCate(String descSubCate) {
        this.descSubCate = descSubCate;
    }

    public String getDescTipoConsumo() {
        return descTipoConsumo;
    }

    public void setDescTipoConsumo(String descTipoConsumo) {
        this.descTipoConsumo = descTipoConsumo;
    }

    public String getDescAmbito() {
        return descAmbito;
    }

    public void setDescAmbito(String descAmbito) {
        this.descAmbito = descAmbito;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }

    public String getNomCliente() {
        return nomCliente;
    }

    public void setNomCliente(String nomCliente) {
        this.nomCliente = nomCliente;
    }

    public Integer getNumClientesUnidUso() {
        return numClientesUnidUso;
    }

    public void setNumClientesUnidUso(Integer numClientesUnidUso) {
        this.numClientesUnidUso = numClientesUnidUso;
    }

    public List<TbUnidadUsoCliente> getListaClienteUnidadUso() {
        return listaClienteUnidadUso;
    }

    public void setListaClienteUnidadUso(List<TbUnidadUsoCliente> listaClienteUnidadUso) {
        this.listaClienteUnidadUso = listaClienteUnidadUso;
    }
    /*
    public TO_TableBeanBinding_Cliente_UnidadUso getToClienteUnidadUso() {
    return toClienteUnidadUso;
    }
    
    public void setToClienteUnidadUso(TO_TableBeanBinding_Cliente_UnidadUso toClienteUnidadUso) {
    this.toClienteUnidadUso = toClienteUnidadUso;
    }*/

    public TbUnidadUso getTbUnidadUso() {
        return tbUnidadUso;
    }

    public void setTbUnidadUso(TbUnidadUso tbUnidadUso) {
        this.tbUnidadUso = tbUnidadUso;
    }
}
