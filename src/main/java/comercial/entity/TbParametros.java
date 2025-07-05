/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_parametros")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbParametros.findAll", query = "SELECT t FROM TbParametros t"),
    @NamedQuery(name = "TbParametros.findByIdParametro", query = "SELECT t FROM TbParametros t WHERE t.idParametro = :idParametro"),
    @NamedQuery(name = "TbParametros.findByDescripcionParametro", query = "SELECT t FROM TbParametros t WHERE t.descripcionParametro = :descripcionParametro"),
    @NamedQuery(name = "TbParametros.findByValor", query = "SELECT t FROM TbParametros t WHERE t.valor = :valor"),
    @NamedQuery(name = "TbParametros.findByVigente", query = "SELECT t FROM TbParametros t WHERE t.vigente = :vigente"),
    @NamedQuery(name = "TbParametros.findByIdSistemaResponsableT", query = "SELECT t FROM TbParametros t WHERE t.idSistemaResponsableT = :idSistemaResponsableT")})
public class TbParametros implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_parametro")
    private String idParametro;
    @Column(name = "descripcion_parametro")
    private String descripcionParametro;
    @Column(name = "valor")
    private String valor;
    @Basic(optional = false)
    @Column(name = "vigente")
    private boolean vigente;
    @Column(name = "id_sistema_responsable_t")
    private String idSistemaResponsableT;
    public TbParametros() {
    }

    public TbParametros(String idParametro) {
        this.idParametro = idParametro;
    }

    public TbParametros(String idParametro, boolean vigente) {
        this.idParametro = idParametro;
        this.vigente = vigente;
    }

    public String getIdParametro() {
        return idParametro;
    }

    public void setIdParametro(String idParametro) {
        this.idParametro = idParametro;
    }

    public String getDescripcionParametro() {
        return descripcionParametro;
    }

    public void setDescripcionParametro(String descripcionParametro) {
        this.descripcionParametro = descripcionParametro;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public boolean getVigente() {
        return vigente;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }

    public String getIdSistemaResponsableT() {
        return idSistemaResponsableT;
    }

    public void setIdSistemaResponsableT(String idSistemaResponsableT) {
        this.idSistemaResponsableT = idSistemaResponsableT;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idParametro != null ? idParametro.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbParametros)) {
            return false;
        }
        TbParametros other = (TbParametros) object;
        if ((this.idParametro == null && other.idParametro != null) || (this.idParametro != null && !this.idParametro.equals(other.idParametro))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbParametros[ idParametro=" + idParametro + " ]";
    }
    
}
