/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author Roberto Carlos
 */

public class TO_GestionMedicionConsumosTotales {
    
    Integer idProvincia;
    Integer idDistrito;
    String descripcionProvincia;
    String descripcionDistrito;
    Integer idSector;
    Integer idCategoria;    
    String descripcionCategoria;    
    BigInteger unMS; 
    BigDecimal unMD; 
    BigInteger dosMS; 
    BigDecimal dosMD; 
    BigInteger tresMS; 
    BigDecimal tresMD; 
    BigInteger cuatroASeisMS; 
    BigDecimal cuatroASeisMD; 
    BigInteger masDeSeisMS; 
    BigDecimal masDeSeisMD;     
    BigInteger judicialS; 
    BigDecimal judicialD;
    BigInteger totalS; 
    BigDecimal totalD; 
    /*BigInteger totalCaso1S; 
    BigDecimal totalCaso1D; 
    BigInteger totalCaso2S; 
    BigDecimal totalCaso2D;*/
    BigInteger totalUnMS; 
    BigDecimal totalUnMD;
    BigInteger totalDosMS; 
    BigDecimal totalDosMD; 
    BigInteger totalTresMS; 
    BigDecimal totalTresMD; 
    BigInteger totalCuatroASeisMS; 
    BigDecimal totalCuatroASeisMD; 
    BigInteger totalMasDeSeisMS; 
    BigDecimal totalMasDeSeisMD; 
    BigInteger totalJudicialS; 
    BigDecimal totalJudicialD; 
    BigInteger totalizadoS; 
    BigDecimal totalizadoD; 
    

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDescripcionProvincia() {
        return descripcionProvincia;
    }

    public void setDescripcionProvincia(String descripcionProvincia) {
        this.descripcionProvincia = descripcionProvincia;
    }

    public String getDescripcionDistrito() {
        return descripcionDistrito;
    }

    public void setDescripcionDistrito(String descripcionDistrito) {
        this.descripcionDistrito = descripcionDistrito;
    }
    
    public Integer getIdSector() {
        return idSector;
    }

    public void setIdSector(Integer idSector) {
        this.idSector = idSector;
    }
    
    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescripcionCategoria() {
        return descripcionCategoria;
    }

    public void setDescripcionCategoria(String descripcionCategoria) {
        this.descripcionCategoria = descripcionCategoria;
    }
    
    public BigInteger getUnMS() {
        return unMS;
    }

    public void setUnMS(BigInteger unMS) {
        this.unMS = unMS;
    }

    public BigDecimal getUnMD() {
        return unMD;
    }

    public void setUnMD(BigDecimal unMD) {
        this.unMD = unMD;
    }

    public BigInteger getDosMS() {
        return dosMS;
    }

    public void setDosMS(BigInteger dosMS) {
        this.dosMS = dosMS;
    }

    public BigDecimal getDosMD() {
        return dosMD;
    }

    public void setDosMD(BigDecimal dosMD) {
        this.dosMD = dosMD;
    }

    public BigInteger getTresMS() {
        return tresMS;
    }

    public void setTresMS(BigInteger tresMS) {
        this.tresMS = tresMS;
    }

    public BigDecimal getTresMD() {
        return tresMD;
    }

    public void setTresMD(BigDecimal tresMD) {
        this.tresMD = tresMD;
    }
    
    public BigInteger getCuatroASeisMS() {
        return cuatroASeisMS;
    }

    public void setCuatroASeisMS(BigInteger cuatroASeisMS) {
        this.cuatroASeisMS = cuatroASeisMS;
    }

    public BigDecimal getCuatroASeisMD() {
        return cuatroASeisMD;
    }

    public void setCuatroASeisMD(BigDecimal cuatroASeisMD) {
        this.cuatroASeisMD = cuatroASeisMD;
    }

    public BigInteger getMasDeSeisMS() {
        return masDeSeisMS;
    }

    public void setMasDeSeisMS(BigInteger masDeSeisMS) {
        this.masDeSeisMS = masDeSeisMS;
    }

    public BigDecimal getMasDeSeisMD() {
        return masDeSeisMD;
    }

    public void setMasDeSeisMD(BigDecimal masDeSeisMD) {
        this.masDeSeisMD = masDeSeisMD;
    }

    public BigInteger getJudicialS() {
        return judicialS;
    }

    public void setJudicialS(BigInteger judicialS) {
        this.judicialS = judicialS;
    }

    public BigDecimal getJudicialD() {
        return judicialD;
    }

    public void setJudicialD(BigDecimal judicialD) {
        this.judicialD = judicialD;
    }

    public BigInteger getTotalUnMS() {
        return totalUnMS;
    }

    public void setTotalUnMS(BigInteger totalUnMS) {
        this.totalUnMS = totalUnMS;
    }

    public BigDecimal getTotalUnMD() {
        return totalUnMD;
    }

    public void setTotalUnMD(BigDecimal totalUnMD) {
        this.totalUnMD = totalUnMD;
    }

    public BigInteger getTotalDosMS() {
        return totalDosMS;
    }

    public void setTotalDosMS(BigInteger totalDosMS) {
        this.totalDosMS = totalDosMS;
    }

    public BigDecimal getTotalDosMD() {
        return totalDosMD;
    }

    public void setTotalDosMD(BigDecimal totalDosMD) {
        this.totalDosMD = totalDosMD;
    }

    public BigInteger getTotalTresMS() {
        return totalTresMS;
    }

    public void setTotalTresMS(BigInteger totalTresMS) {
        this.totalTresMS = totalTresMS;
    }

    public BigDecimal getTotalTresMD() {
        return totalTresMD;
    }

    public void setTotalTresMD(BigDecimal totalTresMD) {
        this.totalTresMD = totalTresMD;
    }

    public BigInteger getTotalCuatroASeisMS() {
        return totalCuatroASeisMS;
    }

    public void setTotalCuatroASeisMS(BigInteger totalCuatroASeisMS) {
        this.totalCuatroASeisMS = totalCuatroASeisMS;
    }

    public BigDecimal getTotalCuatroASeisMD() {
        return totalCuatroASeisMD;
    }

    public void setTotalCuatroASeisMD(BigDecimal totalCuatroASeisMD) {
        this.totalCuatroASeisMD = totalCuatroASeisMD;
    }

    public BigInteger getTotalMasDeSeisMS() {
        return totalMasDeSeisMS;
    }

    public void setTotalMasDeSeisMS(BigInteger totalMasDeSeisMS) {
        this.totalMasDeSeisMS = totalMasDeSeisMS;
    }

    public BigDecimal getTotalMasDeSeisMD() {
        return totalMasDeSeisMD;
    }

    public void setTotalMasDeSeisMD(BigDecimal totalMasDeSeisMD) {
        this.totalMasDeSeisMD = totalMasDeSeisMD;
    }

    public BigInteger getTotalJudicialS() {
        return totalJudicialS;
    }

    public void setTotalJudicialS(BigInteger totalJudicialS) {
        this.totalJudicialS = totalJudicialS;
    }

    public BigDecimal getTotalJudicialD() {
        return totalJudicialD;
    }

    public void setTotalJudicialD(BigDecimal totalJudicialD) {
        this.totalJudicialD = totalJudicialD;
    }

    public BigInteger getTotalS() {
        return totalS;
    }

    public void setTotalS(BigInteger totalS) {
        this.totalS = totalS;
    }

    public BigDecimal getTotalD() {
        return totalD;
    }

    public void setTotalD(BigDecimal totalD) {
        this.totalD = totalD;
    }

    public BigInteger getTotalizadoS() {
        return totalizadoS;
    }

    public void setTotalizadoS(BigInteger totalizadoS) {
        this.totalizadoS = totalizadoS;
    }

    public BigDecimal getTotalizadoD() {
        return totalizadoD;
    }

    public void setTotalizadoD(BigDecimal totalizadoD) {
        this.totalizadoD = totalizadoD;
    }
    
    
}

