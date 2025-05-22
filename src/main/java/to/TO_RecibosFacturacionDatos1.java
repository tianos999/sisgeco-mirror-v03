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
public class TO_RecibosFacturacionDatos1 implements Serializable{
    private Long idCorrRecfac;
    private Long numInscripcion;
    private String idOrigenConsumoT;
    private Integer consumoAgua;
    private Integer consumoDesague;
    private Long lecturaAnterior;
    private Long lecturaActual;
    private String idMedidor;
    private String fechaLectura;
    private String fechaLecturaAnterior;

    public TO_RecibosFacturacionDatos1() {
    }

    public Long getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(Long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdOrigenConsumoT() {
        return idOrigenConsumoT;
    }

    public void setIdOrigenConsumoT(String idOrigenConsumoT) {
        this.idOrigenConsumoT = idOrigenConsumoT;
    }

    public Integer getConsumoAgua() {
        return consumoAgua;
    }

    public void setConsumoAgua(Integer consumoAgua) {
        this.consumoAgua = consumoAgua;
    }

    public Integer getConsumoDesague() {
        return consumoDesague;
    }

    public void setConsumoDesague(Integer consumoDesague) {
        this.consumoDesague = consumoDesague;
    }

    public Long getLecturaAnterior() {
        return lecturaAnterior;
    }

    public void setLecturaAnterior(Long lecturaAnterior) {
        this.lecturaAnterior = lecturaAnterior;
    }

    public Long getLecturaActual() {
        return lecturaActual;
    }

    public void setLecturaActual(Long lecturaActual) {
        this.lecturaActual = lecturaActual;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(String fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public String getFechaLecturaAnterior() {
        return fechaLecturaAnterior;
    }

    public void setFechaLecturaAnterior(String fechaLecturaAnterior) {
        this.fechaLecturaAnterior = fechaLecturaAnterior;
    }
}
