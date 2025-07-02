/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package helper;

import java.io.Serializable;
import org.apache.commons.fileupload.FileItem;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author jacostap
 */
public class SubirFicheroImagen implements Serializable{
    
	private Long idAccion;
    private MultipartFile archivoSubirFicheroImagen;
    private boolean subidaExitosa;
    private String nombreSubida;
    private String directorioImagenesImpedimentosCas;
    private String mensajeGuardado;
    private String dniUsuario;
    private FileItem fileItem;

    public SubirFicheroImagen() {
        this.mensajeGuardado = "";
        this.idAccion = null;
    }
    public void reinicializa() {
        this.idAccion   = null;
        this.subidaExitosa = false;
        this.mensajeGuardado = "";
        vaciarFileItem();
    }

    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }
    
    public FileItem getFileItem() {
        return fileItem;
    }

    public void vaciarFileItem() {
        this.fileItem = null;
    }

    public String getMensajeGuardado() {
        return mensajeGuardado;
    }

    public void setMensajeGuardado(String mensajeGuardado) {
        this.mensajeGuardado = mensajeGuardado;
    }

    public String getNombreSubida() {
        return nombreSubida;
    }

    public void setNombreSubida(String nombreSubida) {
        this.nombreSubida = nombreSubida;
    }

    public boolean isSubidaExitosa() {
        return subidaExitosa;
    }

    public void setSubidaExitosa(boolean subidaExitosa) {
        this.subidaExitosa = subidaExitosa;
    }

    public String getDniUsuario() {
        return dniUsuario;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }
    
    public String getDirectorioImagenesImpedimentosCas() {
        return directorioImagenesImpedimentosCas;
    }

    public void setDirectorioImagenesImpedimentosCas(String directorioImagenesImpedimentosCas) {
        this.directorioImagenesImpedimentosCas = directorioImagenesImpedimentosCas;
    }

    public MultipartFile getArchivoSubirFicheroImagen() {
        return archivoSubirFicheroImagen;
    }

    public void setArchivoSubirFicheroImagen(MultipartFile archivoSubirFicheroImagen) {
        String nuevonombre = archivoSubirFicheroImagen.getOriginalFilename();
             
        if (nuevonombre.indexOf('.') == -1) {
            nuevonombre = nuevonombre + ".png";
        }        
        nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + String.valueOf(new java.util.Random().nextDouble())
                + nuevonombre.substring(nuevonombre.lastIndexOf('.'));
        
        // TO DO JAFETH
        //this.fileItem = archivoSubirFicheroImagen.getFileItem();
        setNombreSubida(nuevonombre);
    }
    
}
