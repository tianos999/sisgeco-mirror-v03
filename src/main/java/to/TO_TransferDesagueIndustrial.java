/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author jacos
 */
public class TO_TransferDesagueIndustrial implements Serializable {
    private Long idCorrDesagueIndustrialInspeccion;
    private boolean facturar;
    private MultipartFile multiPartFile;

    public TO_TransferDesagueIndustrial() {
    }

    public Long getIdCorrDesagueIndustrialInspeccion() {
        return idCorrDesagueIndustrialInspeccion;
    }

    public void setIdCorrDesagueIndustrialInspeccion(Long idCorrDesagueIndustrialInspeccion) {
        this.idCorrDesagueIndustrialInspeccion = idCorrDesagueIndustrialInspeccion;
    }

    public boolean isFacturar() {
        return facturar;
    }

    public void setFacturar(boolean facturar) {
        this.facturar = facturar;
    }

    public MultipartFile getMultiPartFile() {
        return multiPartFile;
    }

    public void setMultiPartFile(MultipartFile multiPartFile) {
        this.multiPartFile = multiPartFile;
    }
}
