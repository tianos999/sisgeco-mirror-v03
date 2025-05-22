/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import java.io.Serializable;
import org.apache.commons.fileupload.FileItem;
import org.springframework.web.multipart.commons.CommonsMultipartFile;
import pojo.SuministrosAptosProgramaCortesArchivo;
import pojo.SuministrosProgramaCortesRechazo;

/**
 *
 * @author jacostap
 */
public class SubirFicheroSuministroProgramaCortesManual implements Serializable{

    private CommonsMultipartFile archivoSubirFicheroProgramaCortesManual;
    private boolean subidaExitosa;
    private FileItem fileItem;
    private String nombreNeoFile;
    private String mensajeArchivoSubido;
    private boolean archivoProcesado;
    private String mensajeArchivoProcesado;
    private SuministrosProgramaCortesRechazo suministrosProgramaCortesRechazo;
    private SuministrosAptosProgramaCortesArchivo suministrosAptosProgramaCortesArchivo;
    
    public SubirFicheroSuministroProgramaCortesManual() {
        this.mensajeArchivoSubido = "";
        this.nombreNeoFile = "";
        this.mensajeArchivoProcesado = "";
        this.suministrosProgramaCortesRechazo = null;
        this.suministrosAptosProgramaCortesArchivo = null;
    }

    public CommonsMultipartFile getArchivoSubirFicheroProgramaCortesManual() {
        return archivoSubirFicheroProgramaCortesManual;
    }

    public void setArchivoSubirFicheroProgramaCortesManual(CommonsMultipartFile archivoSubirFicheroProgramaCortesManual) {
        String nuevonombre = archivoSubirFicheroProgramaCortesManual.getOriginalFilename();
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
    
    public boolean isSubidaExitosa() {
        return subidaExitosa;
    }

    public void setSubidaExitosa(boolean subidaExitosa) {
        this.subidaExitosa = subidaExitosa;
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

    public boolean isArchivoProcesado() {
        return archivoProcesado;
    }

    public void setArchivoProcesado(boolean archivoProcesado) {
        this.archivoProcesado = archivoProcesado;
    }

    public String getMensajeArchivoProcesado() {
        return mensajeArchivoProcesado;
    }

    public void setMensajeArchivoProcesado(String mensajeArchivoProcesado) {
        this.mensajeArchivoProcesado = mensajeArchivoProcesado;
    }
    
    public void reinicializa() {
        this.subidaExitosa = false;
        this.archivoProcesado = false;
        this.nombreNeoFile = "";
        this.mensajeArchivoSubido = "";
        this.mensajeArchivoProcesado = "";
        this.suministrosProgramaCortesRechazo = null;
        this.suministrosAptosProgramaCortesArchivo = null;
        vaciarFileItem();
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

    
    public SuministrosProgramaCortesRechazo getSuministrosProgramaCortesRechazo() {
        return suministrosProgramaCortesRechazo;
    }

    public void setSuministrosProgramaCortesRechazo(SuministrosProgramaCortesRechazo suministrosProgramaCortesRechazo) {
        this.suministrosProgramaCortesRechazo = suministrosProgramaCortesRechazo;
    }

    public SuministrosAptosProgramaCortesArchivo getSuministrosAptosProgramaCortesArchivo() {
        return suministrosAptosProgramaCortesArchivo;
    }

    public void setSuministrosAptosProgramaCortesArchivo(SuministrosAptosProgramaCortesArchivo suministrosAptosProgramaCortesArchivo) {
        this.suministrosAptosProgramaCortesArchivo = suministrosAptosProgramaCortesArchivo;
    }    

    @Override
    public String toString() {
        return "SubirFicheroSuministroProgramaCortesManual{" + "archivoSubirFicheroProgramaCortesManual=" + archivoSubirFicheroProgramaCortesManual + ", subidaExitosa=" + subidaExitosa + ", fileItem=" + fileItem + ", nombreNeoFile=" + nombreNeoFile + ", mensajeArchivoSubido=" + mensajeArchivoSubido + ", archivoProcesado=" + archivoProcesado + ", mensajeArchivoProcesado=" + mensajeArchivoProcesado + '}';
    }    
}
