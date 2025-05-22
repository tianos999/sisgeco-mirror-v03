/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Embeddable;

/**
 *
 * @author test
 */
@Embeddable

public class TableBeanBinding_Cobranza_ActualPK implements Serializable{
    private Long nivel;
    private Long posicion;

    public TableBeanBinding_Cobranza_ActualPK() {
    }

    public TableBeanBinding_Cobranza_ActualPK(Long nivel, Long posicion) {
        this.nivel = nivel;
        this.posicion = posicion;
    }

    public Long getNivel() {
        return nivel;
    }

    public void setNivel(Long nivel) {
        this.nivel = nivel;
    }

    public Long getPosicion() {
        return posicion;
    }

    public void setPosicion(Long posicion) {
        this.posicion = posicion;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final TableBeanBinding_Cobranza_ActualPK other = (TableBeanBinding_Cobranza_ActualPK) obj;
        if (this.nivel != other.nivel && (this.nivel == null || !this.nivel.equals(other.nivel))) {
            return false;
        }
        if (this.posicion != other.posicion && (this.posicion == null || !this.posicion.equals(other.posicion))) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 41 * hash + (this.nivel != null ? this.nivel.hashCode() : 0);
        hash = 41 * hash + (this.posicion != null ? this.posicion.hashCode() : 0);
        return hash;
    }

    @Override
    public String toString() {
        return "TableBeanBinding_Cobranza_ActualPK{" + "nivel=" + nivel + ", posicion=" + posicion + '}';
    }
}
