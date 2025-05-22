/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import java.io.Serializable;
import org.apache.commons.fileupload.FileItem;
import org.springframework.web.multipart.commons.CommonsMultipartFile;
import pojo.SuministrosAceptados;
import pojo.SuministrosAptosProgramaCortesArchivo;
import pojo.SuministrosProgramaCortesRechazo;
import pojo.SuministrosRechazados;

public class SubirFicheroSuministroGestionCobranza implements Serializable{
    
    private CommonsMultipartFile ficheroSuministroGestionCobranza;    
    private FileItem fileItem;
    private String nombreNeoFile;
    private String nombreArchivo;
    private String mensajeArchivoSubido;    
    private String mensajeArchivoProcesado;
//    private SuministrosProgramaCortesRechazo suministrosProgramaCortesRechazo;    
//    private SuministrosAptosProgramaCortesArchivo suministrosAptosProgramaCortesArchivo;
    private SuministrosAceptados suministrosAceptados;
    private SuministrosRechazados suministrosRechazados;
    private Boolean flagArchivoProcesado;
    private Boolean flagSubidaExitosa;

    public SubirFicheroSuministroGestionCobranza() {
        this.mensajeArchivoSubido = "";
        this.nombreNeoFile = "";
        this.mensajeArchivoProcesado = "";
        this.suministrosAceptados = null;
        this.suministrosRechazados = null;    
    }

    public CommonsMultipartFile getFicheroSuministroGestionCobranza() {
        return ficheroSuministroGestionCobranza;
    }

    public void setFicheroSuministroGestionCobranza(CommonsMultipartFile archivoSubirFicheroProgramaCortesManual) {
        String nuevonombre = archivoSubirFicheroProgramaCortesManual.getOriginalFilename();
        setNombreArchivo(nuevonombre);
        if (nuevonombre.indexOf('.') == -1) {
            nuevonombre = nuevonombre + ".xls";
        }
        Fecha fecha = new Fecha();
        String cadHora = "_" + fecha.getDiaMes() + "_" + fecha.getMes() + "_" + fecha.getAnio() + "_" + fecha.getHora() + "_" + fecha.getMinuto() + "_" + fecha.getSegundo();
        nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + cadHora
                + nuevonombre.substring(nuevonombre.lastIndexOf('.'));
        this.fileItem = archivoSubirFicheroProgramaCortesManual.getFileItem();        
        setNombreNeoFile(nuevonombre);
    }
    
    public String getNombreNeoFile() {
        return nombreNeoFile;
    }

    public void setNombreNeoFile(String nombreNeoFile) {
        this.nombreNeoFile = nombreNeoFile;
    }
    
    public FileItem getFileItem() {
        return fileItem;
    }

    public void setFileItem(FileItem fileItem) {
        this.fileItem = fileItem;
    }

    public String getMensajeArchivoProcesado() {
        return mensajeArchivoProcesado;
    }

    public void setMensajeArchivoProcesado(String mensajeArchivoProcesado) {
        this.mensajeArchivoProcesado = mensajeArchivoProcesado;
    }    
    
    public void reinicializaRespuesta() {
        
    }
    
    public void vaciarFileItem() {
        this.fileItem = null;
    }

    public String getMensajeArchivoSubido() {
        return mensajeArchivoSubido;
    }

    public void setMensajeArchivoSubido(String mensajeArchivoSubido) {
        this.mensajeArchivoSubido = mensajeArchivoSubido;
    }

    public SuministrosAceptados getSuministrosAceptados() {
        return suministrosAceptados;
    }

    public void setSuministrosAceptados(SuministrosAceptados suministrosAceptados) {
        this.suministrosAceptados = suministrosAceptados;
    }

    public SuministrosRechazados getSuministrosRechazados() {
        return suministrosRechazados;
    }

    public void setSuministrosRechazados(SuministrosRechazados suministrosRechazados) {
        this.suministrosRechazados = suministrosRechazados;
    }   

    public Boolean getFlagArchivoProcesado() {
        return flagArchivoProcesado;
    }

    public void setFlagArchivoProcesado(Boolean flagArchivoProcesado) {
        this.flagArchivoProcesado = flagArchivoProcesado;
    }

    public Boolean getFlagSubidaExitosa() {
        return flagSubidaExitosa;
    }

    public void setFlagSubidaExitosa(Boolean flagSubidaExitosa) {
        this.flagSubidaExitosa = flagSubidaExitosa;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }
        
    public void reinicializa() {        
        this.nombreNeoFile = "";
        this.mensajeArchivoSubido = "";
        this.mensajeArchivoProcesado = "";
        this.suministrosAceptados = null;
        this.suministrosRechazados = null;
        this.flagSubidaExitosa = null;
        this.flagArchivoProcesado = null;
        vaciarFileItem();
    }

    @Override
    public String toString() {
        return "SubirFicheroSuministroGestionCobranza{" + "ficheroSuministroGestionCobranza=" + ficheroSuministroGestionCobranza + ", fileItem=" + fileItem + ", nombreNeoFile=" + nombreNeoFile + ", mensajeArchivoSubido=" + mensajeArchivoSubido + ", mensajeArchivoProcesado=" + mensajeArchivoProcesado + ", suministrosAceptados=" + suministrosAceptados + ", suministrosRechazados=" + suministrosRechazados + ", archivoProcesado=" + flagArchivoProcesado + ", subidaExitosa=" + flagSubidaExitosa + '}';
    }    
}
