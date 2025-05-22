/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author cpulachev8
 */
public class TO_DetalleResumenCargaTrabajo implements Serializable{
    
    private String idUsuario;
    private String nombreUsuario;
    private Integer cantAcciones;
    private String descEstado;

    public TO_DetalleResumenCargaTrabajo() {
    }

    public TO_DetalleResumenCargaTrabajo(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public TO_DetalleResumenCargaTrabajo(String nombreUsuario, Integer cantAcciones, String descEstado) {
        this.nombreUsuario = nombreUsuario;
        this.cantAcciones = cantAcciones;
        this.descEstado = descEstado;
    }

    public Integer getCantAcciones() {
        return cantAcciones;
    }

    public void setCantAcciones(Integer cantAcciones) {
        this.cantAcciones = cantAcciones;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + (this.idUsuario != null ? this.idUsuario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final TO_DetalleResumenCargaTrabajo other = (TO_DetalleResumenCargaTrabajo) obj;
        if ((this.idUsuario == null) ? (other.idUsuario != null) : !this.idUsuario.equals(other.idUsuario)) {
            return false;
        }
        return true;
    }

    public String getDescEstado() {
        return descEstado;
    }

    public void setDescEstado(String descEstado) {
        this.descEstado = descEstado;
    }
    
}
