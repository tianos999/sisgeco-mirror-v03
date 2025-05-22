/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import java.io.Serializable;
import org.apache.commons.fileupload.FileItem;
import org.springframework.web.multipart.commons.CommonsMultipartFile;
import pojo.RecibosFacturacionCobradosPorBancosObservados;

/**
 *
 * @author jacosta
 */
public class SubirFicheroRecibosFacturacionCanceladosEnBancos  implements Serializable{
    private CommonsMultipartFile archivoSubirFicheroRecibosFacturacionCanceladosEnBancos;
    private boolean subidaExitosa;
    private FileItem fileItem;
    private String nombreNeoFile;
    private String mensaje;
    private boolean archivoProcesado;
    private String mensajeArchivoProcesado;
    private RecibosFacturacionCobradosPorBancosObservados recibosFacturacionCobradosPorBancosObservados;
    
    public SubirFicheroRecibosFacturacionCanceladosEnBancos() {
        this.mensaje = "";
        this.nombreNeoFile = "";
        this.mensajeArchivoProcesado = "";
        recibosFacturacionCobradosPorBancosObservados = null;
    }

    public boolean isArchivoProcesado() {
        return archivoProcesado;
    }

    public void setArchivoProcesado(boolean archivoProcesado) {
        this.archivoProcesado = archivoProcesado;
    }

    public CommonsMultipartFile getArchivoSubirFicheroRecibosFacturacionCanceladosEnBancos() {
        return archivoSubirFicheroRecibosFacturacionCanceladosEnBancos;
    }

    public void setArchivoSubirFicheroRecibosFacturacionCanceladosEnBancos(CommonsMultipartFile archivoSubirFicheroRecibosFacturacionCanceladosEnBancos) {
        String nuevonombre = archivoSubirFicheroRecibosFacturacionCanceladosEnBancos.getOriginalFilename();
        if (nuevonombre.indexOf('.') == -1) {
            nuevonombre = nuevonombre + ".sqlite";
        }
        Fecha fecha = new Fecha();
        String cadHora = "_" + fecha.getDiaMes() + "_" + fecha.getMes() + "_" + fecha.getAnio() + "_" + fecha.getHora() + "_" + fecha.getMinuto() + "_" + fecha.getSegundo();
        nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + cadHora
                + nuevonombre.substring(nuevonombre.lastIndexOf('.'));
        this.fileItem = archivoSubirFicheroRecibosFacturacionCanceladosEnBancos.getFileItem();
        setNombreNeoFile(nuevonombre);
    }

    public FileItem getFileItem() {
        return fileItem;
    }

    public void setFileItem(FileItem fileItem) {
        this.fileItem = fileItem;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getMensajeArchivoProcesado() {
        return mensajeArchivoProcesado;
    }

    public void setMensajeArchivoProcesado(String mensajeArchivoProcesado) {
        this.mensajeArchivoProcesado = mensajeArchivoProcesado;
    }

    public String getNombreNeoFile() {
        return nombreNeoFile;
    }

    public void setNombreNeoFile(String nombreNeoFile) {
        this.nombreNeoFile = nombreNeoFile;
    }

    public boolean isSubidaExitosa() {
        return subidaExitosa;
    }

    public void setSubidaExitosa(boolean subidaExitosa) {
        this.subidaExitosa = subidaExitosa;
    }
    
    public void vaciarFileItem() {
        this.fileItem = null;
    }

    public RecibosFacturacionCobradosPorBancosObservados getRecibosFacturacionCobradosPorBancosObservados() {
        return recibosFacturacionCobradosPorBancosObservados;
    }

    public void setRecibosFacturacionCobradosPorBancosObservados(RecibosFacturacionCobradosPorBancosObservados recibosFacturacionCobradosPorBancosObservados) {
        this.recibosFacturacionCobradosPorBancosObservados = recibosFacturacionCobradosPorBancosObservados;
    }
    
    public void reinicializa() {
        this.subidaExitosa = false;
        this.archivoProcesado = false;
        this.nombreNeoFile = "";
        this.mensaje = "";
        this.mensajeArchivoProcesado = "";
        recibosFacturacionCobradosPorBancosObservados= null;
        vaciarFileItem();
    }
}
