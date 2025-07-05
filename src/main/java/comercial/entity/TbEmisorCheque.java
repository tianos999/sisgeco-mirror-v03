/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_emisor_cheque")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbEmisorCheque.findAll", query = "SELECT t FROM TbEmisorCheque t"),
    @NamedQuery(name = "TbEmisorCheque.findByIdBanco", query = "SELECT t FROM TbEmisorCheque t WHERE t.idBanco = :idBanco"),
    @NamedQuery(name = "TbEmisorCheque.findByDescripcion", query = "SELECT t FROM TbEmisorCheque t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbEmisorCheque.findByAbreviatura", query = "SELECT t FROM TbEmisorCheque t WHERE t.abreviatura = :abreviatura")})
public class TbEmisorCheque implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_banco")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbEmisorCheque")
    @SequenceGenerator(name="myGeneradorTbEmisorCheque", sequenceName="tb_emisor_cheque_id_banco_seq",allocationSize=1)
    private Long idBanco;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "abreviatura")
    private String abreviatura;
    
    public TbEmisorCheque() {
    }

    public TbEmisorCheque(Long idBanco) {
        this.idBanco = idBanco;
    }

    public TbEmisorCheque(Long idBanco, String descripcion, String abreviatura) {
        this.idBanco = idBanco;
        this.descripcion = descripcion;
        this.abreviatura = abreviatura;
    }

    public Long getIdBanco() {
        return idBanco;
    }

    public void setIdBanco(Long idBanco) {
        this.idBanco = idBanco;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBanco != null ? idBanco.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbEmisorCheque)) {
            return false;
        }
        TbEmisorCheque other = (TbEmisorCheque) object;
        if ((this.idBanco == null && other.idBanco != null) || (this.idBanco != null && !this.idBanco.equals(other.idBanco))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbEmisorCheque[ idBanco=" + idBanco + " ]";
    }
    
}
