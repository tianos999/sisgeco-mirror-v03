/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author USUARIO
 */
public class TO_SuministroCorte {

    private long numInscripcion;
    private boolean programadoACorte;
    private boolean corteEjecutado;
    private boolean solicitudReapertura;
    private String fechaCorteEjecucion;
    private boolean cargoCorteFacturado;
    private boolean corteDrastico;

    public TO_SuministroCorte() {
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public boolean isProgramadoACorte() {
        return programadoACorte;
    }

    public void setProgramadoACorte(boolean programadoACorte) {
        this.programadoACorte = programadoACorte;
    }

    public boolean isCorteEjecutado() {
        return corteEjecutado;
    }

    public void setCorteEjecutado(boolean corteEjecutado) {
        this.corteEjecutado = corteEjecutado;
    }

    public boolean isSolicitudReapertura() {
        return solicitudReapertura;
    }

    public void setSolicitudReapertura(boolean solicitudReapertura) {
        this.solicitudReapertura = solicitudReapertura;
    }

    public String getFechaCorteEjecucion() {
        return fechaCorteEjecucion;
    }

    public void setFechaCorteEjecucion(String fechaCorteEjecucion) {
        this.fechaCorteEjecucion = fechaCorteEjecucion;
    }

    public boolean isCargoCorteFacturado() {
        return cargoCorteFacturado;
    }

    public void setCargoCorteFacturado(boolean cargoCorteFacturado) {
        this.cargoCorteFacturado = cargoCorteFacturado;
    }

    public boolean isCorteDrastico() {
        return corteDrastico;
    }

    public void setCorteDrastico(boolean corteDrastico) {
        this.corteDrastico = corteDrastico;
    }
    
}
