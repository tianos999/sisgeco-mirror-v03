/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author christian
 */
public class TO_DatosDespachoAgua {
    
    private Long idCorrPozo;
    private String descPozo;
    private String dniDespachador;
    private String nombreDespachador;
    private Integer lecturaInicial;
    private Integer lecturaFinal;
    private Integer numDespachos;

    public String getDescPozo() {
        return descPozo;
    }

    public void setDescPozo(String descPozo) {
        this.descPozo = descPozo;
    }

    public String getDniDespachador() {
        return dniDespachador;
    }

    public void setDniDespachador(String dniDespachador) {
        this.dniDespachador = dniDespachador;
    }

    public Long getIdCorrPozo() {
        return idCorrPozo;
    }

    public void setIdCorrPozo(Long idCorrPozo) {
        this.idCorrPozo = idCorrPozo;
    }

    public Integer getLecturaFinal() {
        return lecturaFinal;
    }

    public void setLecturaFinal(Integer lecturaFinal) {
        this.lecturaFinal = lecturaFinal;
    }

    public Integer getLecturaInicial() {
        return lecturaInicial;
    }

    public void setLecturaInicial(Integer lecturaInicial) {
        this.lecturaInicial = lecturaInicial;
    }

    public String getNombreDespachador() {
        return nombreDespachador;
    }

    public void setNombreDespachador(String nombreDespachador) {
        this.nombreDespachador = nombreDespachador;
    }

    public Integer getNumDespachos() {
        return numDespachos;
    }

    public void setNumDespachos(Integer numDespachos) {
        this.numDespachos = numDespachos;
    }
    
}
