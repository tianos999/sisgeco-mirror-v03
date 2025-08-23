package to;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class TO_SuministroProgramaCorteManual implements Serializable {
	
    private Long numInscripcion;
    private String idTipoService;
    private Integer codTipoAccion;

    public TO_SuministroProgramaCorteManual() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdTipoService() {
        return idTipoService;
    }

    public void setIdTipoService(String idTipoService) {
        this.idTipoService = idTipoService;
    }

    public Integer getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(Integer codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }
    
}
