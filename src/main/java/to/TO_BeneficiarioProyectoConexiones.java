package to;

import java.io.Serializable;

/**
 *
 * @author Administrador
 */
public class TO_BeneficiarioProyectoConexiones implements Serializable{
    
    private TO_Direccion toDireccion;
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String idTipoDocumentoT;
    private String numDocumento; 

    public TO_Direccion getToDireccion() {
        return toDireccion;
    }

    public void setToDireccion(TO_Direccion toDireccion) {
        this.toDireccion = toDireccion;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getNumDocumento() {
        return numDocumento;
    }

    public void setNumDocumento(String numDocumento) {
        this.numDocumento = numDocumento;
    }
    
}
