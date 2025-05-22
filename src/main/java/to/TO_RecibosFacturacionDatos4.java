/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class TO_RecibosFacturacionDatos4 implements Serializable{
    private Long numInscripcion;
    private String nuu;
    private String horario;
    private String cuu;
    private String tarifa;

    public TO_RecibosFacturacionDatos4() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNuu() {
        return nuu;
    }

    public void setNuu(String nuu) {
        this.nuu = nuu;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getCuu() {
        return cuu;
    }

    public void setCuu(String cuu) {
        this.cuu = cuu;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }
    
}
