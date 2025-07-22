package helper;

import java.io.Serializable;
import org.apache.commons.fileupload.FileItem;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import pojo.LevantaMuestreoRechazo;

/**
 *
 * @author jacostap
 */
@Service
public class SubirFicheroAvanceMuestreo implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private MultipartFile archivoSubirFicheroAvanceMuestreo;
    private boolean subidaExitosa;
    private FileItem fileItem;
    private String nombreNeoFile;
    private String mensaje;
    private boolean archivoProcesado;
    private String mensajeArchivoProcesado;
    private LevantaMuestreoRechazo levantaMuestreoRechazo;
    public SubirFicheroAvanceMuestreo() {
        this.mensaje = "";
        this.nombreNeoFile = "";
        this.mensajeArchivoProcesado = "";
        levantaMuestreoRechazo = null;
    }

    public LevantaMuestreoRechazo getLevantaMuestreoRechazo() {
        return levantaMuestreoRechazo;
    }

    public void setLevantaMuestreoRechazo(LevantaMuestreoRechazo levantaMuestreoRechazo) {
        this.levantaMuestreoRechazo = levantaMuestreoRechazo;
    }

    public MultipartFile getArchivoSubirFicheroAvanceMuestreo() {
        return archivoSubirFicheroAvanceMuestreo;
    }

    public void setArchivoSubirFicheroAvanceMuestreo(MultipartFile archivoSubirFicheroAvanceMuestreo) {
        String nuevonombre = archivoSubirFicheroAvanceMuestreo.getOriginalFilename();
        if (nuevonombre.indexOf('.') == -1) {
            nuevonombre = nuevonombre + ".xls";
        }
        Fecha fecha = new Fecha();
        String cadHora = "_" + fecha.getDiaMes() + "_" + fecha.getMes() + "_" + fecha.getAnio() + "_" + fecha.getHora() + "_" + fecha.getMinuto() + "_" + fecha.getSegundo();
        nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + cadHora
                + nuevonombre.substring(nuevonombre.lastIndexOf('.'));
        
        // TO DO JAFETH
        //this.fileItem = archivoSubirFicheroAvanceMuestreo.getFileItem();
        
        setNombreNeoFile(nuevonombre);
    }

    public boolean isSubidaExitosa() {
        return subidaExitosa;
    }

    public void setSubidaExitosa(boolean subidaExitosa) {
        this.subidaExitosa = subidaExitosa;
    }

    public FileItem getFileItem() {
        return fileItem;
    }

    public void setFileItem(FileItem fileItem) {
        this.fileItem = fileItem;
    }

    public String getNombreNeoFile() {
        return nombreNeoFile;
    }

    public void setNombreNeoFile(String nombreNeoFile) {
        this.nombreNeoFile = nombreNeoFile;
    }

    public String getMensajeArchivoProcesado() {
        return mensajeArchivoProcesado;
    }

    public void setMensajeArchivoProcesado(String mensajeArchivoProcesado) {
        this.mensajeArchivoProcesado = mensajeArchivoProcesado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public boolean isArchivoProcesado() {
        return archivoProcesado;
    }

    public void setArchivoProcesado(boolean archivoProcesado) {
        this.archivoProcesado = archivoProcesado;
    }
    
    public void reinicializa() {
        this.subidaExitosa = false;
        this.archivoProcesado = false;
        this.nombreNeoFile = "";
        this.mensaje = "";
        this.mensajeArchivoProcesado = "";
        this.levantaMuestreoRechazo = null;
        vaciarFileItem();
    }

    public void vaciarFileItem() {
        this.fileItem = null;
    }
}
