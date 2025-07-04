/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import java.io.Serializable;
import org.apache.commons.fileupload.FileItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author cesar
 */
public class SubirFichero implements Serializable {

       
    private String opcionSubirFicheroCastro;
    private String numInscripcionSubirFicheroCastro;
    private String tipoDocSubirFicheroCastro;
    private String numSolicitudSubirFicheroCastro;
    private MultipartFile archivoSubirFicheroCastro;
    
    //propiedades para uso del servicio
    private String dniUsuario;
    private boolean subidaExitosa;
    private String nombreSubida;
    private String directorioDestino;
    private String mensajeGuardado;
    private FileItem fileItem;

    public SubirFichero() {
        this.numInscripcionSubirFicheroCastro = "";
        this.numSolicitudSubirFicheroCastro = "";
        this.opcionSubirFicheroCastro = "";
        this.tipoDocSubirFicheroCastro = "";
        this.mensajeGuardado = "";
    }

    public String getNumInscripcionSubirFicheroCastro() {
        return numInscripcionSubirFicheroCastro;
    }

    public void setNumInscripcionSubirFicheroCastro(String numInscripcionSubirFicheroCastro) {
        this.numInscripcionSubirFicheroCastro = numInscripcionSubirFicheroCastro;
    }

    public void setOpcionSubirFicheroCastro(String opcionSubirFicheroCastro) {
        this.opcionSubirFicheroCastro = opcionSubirFicheroCastro;
    }

    public String getOpcionSubirFicheroCastro() {
        return opcionSubirFicheroCastro;
    }

    public void setNumSolicitudSubirFicheroCastro(String numSolicitudSubirFicheroCastro) {
        this.numSolicitudSubirFicheroCastro = numSolicitudSubirFicheroCastro;
    }

    public String getNumSolicitudSubirFicheroCastro() {
        return numSolicitudSubirFicheroCastro;
    }

    public String getTipoDocSubirFicheroCastro() {
        return tipoDocSubirFicheroCastro;
    }

    public void setTipoDocSubirFicheroCastro(String tipoDocSubirFicheroCastro) {
        this.tipoDocSubirFicheroCastro = tipoDocSubirFicheroCastro;
    }

    public void setArchivoSubirFicheroCastro(MultipartFile archivoSubirFicheroCastro)  {
        
        String nuevonombre = archivoSubirFicheroCastro.getOriginalFilename();
             
        if (nuevonombre.indexOf('.') == -1) {
            nuevonombre = nuevonombre + ".txt";
        }        
        nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + String.valueOf(new java.util.Random().nextDouble())
                + nuevonombre.substring(nuevonombre.lastIndexOf('.'));
        
        // TO DO JAFETH
        //this.fileItem = archivoSubirFicheroCastro.getFileItem();
        
        setNombreSubida(nuevonombre);
    }

    public MultipartFile getArchivoSubirFicheroCastro() {
        return archivoSubirFicheroCastro;
    }

    public void setSubidaExitosa(boolean subidaExitosa) {
        this.subidaExitosa = subidaExitosa;
    }

    public boolean isSubidaExitosa() {
        return subidaExitosa;
    }

    public String getNombreSubida() {
        return nombreSubida;
    }

    public void setNombreSubida(String nombreSubida) {
        this.nombreSubida = nombreSubida;
    }

    public void setDirectorioDestino(String directorioDestino) {
        this.directorioDestino = directorioDestino;
    }

    public String getDirectorioDestino() {
        return directorioDestino;
    }

    public void setMensajeGuardado(String mensajeGuardado) {
        this.mensajeGuardado = mensajeGuardado;
    }

    public String getMensajeGuardado() {
        return mensajeGuardado;
    }

    public void reinicializa() {
        this.numInscripcionSubirFicheroCastro = "";
        this.numSolicitudSubirFicheroCastro = "";
        this.opcionSubirFicheroCastro = "";
        this.tipoDocSubirFicheroCastro = "";
        this.subidaExitosa = false;
        this.mensajeGuardado = "";
        vaciarFileItem();
    }

    public FileItem getFileItem() {
        return fileItem;
    }

    public void vaciarFileItem() {
        this.fileItem = null;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }

    public String getDniUsuario() {
        return dniUsuario;
    }
    
    private static Logger verLog = LoggerFactory.getLogger(SubirFichero.class);
    
}