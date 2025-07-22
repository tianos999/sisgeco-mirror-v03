package helper;

import java.io.Serializable;
import org.apache.commons.fileupload.FileItem;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import pojo.LevantaLecturaRechazo;

/**
 *
 * @author kelly
 */
@Service
public class SubirFicheroAvanceLecturas implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private MultipartFile archivoSubirFicheroAvanceLecturas;
    private boolean subidaExitosa;
    private FileItem fileItem;
    private String nombreNeoFile;
    private String mensaje;
    private boolean archivoProcesado;
    private String mensajeArchivoProcesado;
    private LevantaLecturaRechazo levantaLecturaRechazo;

    public SubirFicheroAvanceLecturas() {
        this.mensaje = "";
        this.nombreNeoFile = "";
        this.mensajeArchivoProcesado = "";
        levantaLecturaRechazo = null;
    }

    public MultipartFile getArchivoSubirFicheroAvanceLecturas() {
        return archivoSubirFicheroAvanceLecturas;
    }

    public void setLevantaLecturaRechazo(LevantaLecturaRechazo levantaLecturaRechazo) {
        this.levantaLecturaRechazo = levantaLecturaRechazo;
    }

    public LevantaLecturaRechazo getLevantaLecturaRechazo() {
        return levantaLecturaRechazo;
    }

    public void setArchivoSubirFicheroAvanceLecturas(MultipartFile archivoSubirFicheroAvanceLecturas) {
        String nuevonombre = archivoSubirFicheroAvanceLecturas.getOriginalFilename();
        if (nuevonombre.indexOf('.') == -1) {
            nuevonombre = nuevonombre + ".xls";
        }
        Fecha fecha = new Fecha();
        String cadHora = "_" + fecha.getDiaMes() + "_" + fecha.getMes() + "_" + fecha.getAnio() + "_" + fecha.getHora() + "_" + fecha.getMinuto() + "_" + fecha.getSegundo();
        nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + cadHora
                + nuevonombre.substring(nuevonombre.lastIndexOf('.'));
        
        // TO DO JAFETH
        //this.fileItem = archivoSubirFicheroAvanceLecturas.getFileItem();
        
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
        this.mensaje = "";
        this.mensajeArchivoProcesado = "";
        this.levantaLecturaRechazo = null;
        vaciarFileItem();
    }

    public void vaciarFileItem() {
        this.fileItem = null;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}