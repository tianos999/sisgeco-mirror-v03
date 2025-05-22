/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reportes.beans;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author test
 */
public class FactibilidadAguasResiduales implements Serializable{
    
    private BigInteger numFactibilidad;
    private Boolean flagPotencialUsuarioNoDomestico;
    private String idCiiuT;
    private String descCiiu;
    private Boolean flagTratamientoPuntoMuestreo;
    private Boolean flagTratamientoPuntoMuestreoInterno;
    private Boolean flagAguasintresnodomesticasIndAguasresidualesaseoydesechos;
    private Boolean flagCuentacajadescargainternadeaguasresidualesNoDomesticas;
    private Boolean flagCuentacajadescargainternadeaguasresidualesAseoDesechos;
    
    public FactibilidadAguasResiduales(){
        
    }

    public BigInteger getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(BigInteger numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public Boolean getFlagPotencialUsuarioNoDomestico() {
        return flagPotencialUsuarioNoDomestico;
    }

    public void setFlagPotencialUsuarioNoDomestico(Boolean flagPotencialUsuarioNoDomestico) {
        this.flagPotencialUsuarioNoDomestico = flagPotencialUsuarioNoDomestico;
    }

    public Boolean getFlagTratamientoPuntoMuestreo() {
        return flagTratamientoPuntoMuestreo;
    }

    public void setFlagTratamientoPuntoMuestreo(Boolean flagTratamientoPuntoMuestreo) {
        this.flagTratamientoPuntoMuestreo = flagTratamientoPuntoMuestreo;
    }

    public Boolean getFlagTratamientoPuntoMuestreoInterno() {
        return flagTratamientoPuntoMuestreoInterno;
    }

    public void setFlagTratamientoPuntoMuestreoInterno(Boolean flagTratamientoPuntoMuestreoInterno) {
        this.flagTratamientoPuntoMuestreoInterno = flagTratamientoPuntoMuestreoInterno;
    }

    public String getIdCiiuT() {
        return idCiiuT;
    }

    public void setIdCiiuT(String idCiiuT) {
        this.idCiiuT = idCiiuT;
    }

    public String getDescCiiu() {
        return descCiiu;
    }

    public void setDescCiiu(String descCiiu) {
        this.descCiiu = descCiiu;
    }

    public Boolean getFlagAguasintresnodomesticasIndAguasresidualesaseoydesechos() {
        return flagAguasintresnodomesticasIndAguasresidualesaseoydesechos;
    }

    public void setFlagAguasintresnodomesticasIndAguasresidualesaseoydesechos(Boolean flagAguasintresnodomesticasIndAguasresidualesaseoydesechos) {
        this.flagAguasintresnodomesticasIndAguasresidualesaseoydesechos = flagAguasintresnodomesticasIndAguasresidualesaseoydesechos;
    }

    public Boolean getFlagCuentacajadescargainternadeaguasresidualesAseoDesechos() {
        return flagCuentacajadescargainternadeaguasresidualesAseoDesechos;
    }

    public void setFlagCuentacajadescargainternadeaguasresidualesAseoDesechos(Boolean flagCuentacajadescargainternadeaguasresidualesAseoDesechos) {
        this.flagCuentacajadescargainternadeaguasresidualesAseoDesechos = flagCuentacajadescargainternadeaguasresidualesAseoDesechos;
    }

    public Boolean getFlagCuentacajadescargainternadeaguasresidualesNoDomesticas() {
        return flagCuentacajadescargainternadeaguasresidualesNoDomesticas;
    }

    public void setFlagCuentacajadescargainternadeaguasresidualesNoDomesticas(Boolean flagCuentacajadescargainternadeaguasresidualesNoDomesticas) {
        this.flagCuentacajadescargainternadeaguasresidualesNoDomesticas = flagCuentacajadescargainternadeaguasresidualesNoDomesticas;
    }

    @Override
    public String toString() {
        return "FactibilidadAguasResiduales{" + "numFactibilidad=" + numFactibilidad + ", flagPotencialUsuarioNoDomestico=" + flagPotencialUsuarioNoDomestico + ", idCiiuT=" + idCiiuT + ", descCiiu=" + descCiiu + ", flagTratamientoPuntoMuestreo=" + flagTratamientoPuntoMuestreo + ", flagTratamientoPuntoMuestreoInterno=" + flagTratamientoPuntoMuestreoInterno + ", flagAguasintresnodomesticasIndAguasresidualesaseoydesechos=" + flagAguasintresnodomesticasIndAguasresidualesaseoydesechos + ", flagCuentacajadescargainternadeaguasresidualesNoDomesticas=" + flagCuentacajadescargainternadeaguasresidualesNoDomesticas + ", flagCuentacajadescargainternadeaguasresidualesAseoDesechos=" + flagCuentacajadescargainternadeaguasresidualesAseoDesechos + '}';
    }
}
