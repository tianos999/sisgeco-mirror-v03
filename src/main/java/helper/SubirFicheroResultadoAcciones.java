package helper;

import java.io.Serializable;
import org.apache.commons.fileupload.FileItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import pojo.LevantaResultadoAccionesRechazo;

/**
 *
 * @author jacostap
 */
@Service
public class SubirFicheroResultadoAcciones implements Serializable {
	
	private static final long serialVersionUID = 3080078684601560603L;
	
	private MultipartFile archivoSubirFicheroResultadoAcciones;
	private boolean subidaExitosa;
	private FileItem fileItem;
	private String nombreNeoFile;
	private String mensaje;
	private boolean archivoProcesado;
	private String mensajeArchivoProcesado;
	@Autowired
	private LevantaResultadoAccionesRechazo levantaResultadoAccionesRechazo;
	
	public SubirFicheroResultadoAcciones() {
		this.mensaje = "";
		this.nombreNeoFile = "";
		this.mensajeArchivoProcesado = "";
		this.levantaResultadoAccionesRechazo = null;
	}
	
	public LevantaResultadoAccionesRechazo getLevantaResultadoAccionesRechazo() {
	    return levantaResultadoAccionesRechazo;
	}
	
	public void setLevantaResultadoAccionesRechazo(LevantaResultadoAccionesRechazo levantaResultadoAccionesRechazo) {
	    this.levantaResultadoAccionesRechazo = levantaResultadoAccionesRechazo;
	}
	
	public MultipartFile getArchivoSubirFicheroResultadoAcciones() {
	    return archivoSubirFicheroResultadoAcciones;
	}
	
	public void setArchivoSubirFicheroResultadoAcciones(MultipartFile archivoSubirFicheroResultadoAcciones) {
	    String nuevonombre = archivoSubirFicheroResultadoAcciones.getOriginalFilename();
	    if (nuevonombre.indexOf('.') == -1) {
	nuevonombre = nuevonombre + ".xls";
	}
	Fecha fecha = new Fecha();
	String cadHora = "_" + fecha.getDiaMes() + "_" + fecha.getMes() + "_" + fecha.getAnio() + "_" + fecha.getHora() + "_" + fecha.getMinuto() + "_" + fecha.getSegundo();
	nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + cadHora
	+ nuevonombre.substring(nuevonombre.lastIndexOf('.'));
	
	// TO DO JAFETH
	//this.fileItem = archivoSubirFicheroResultadoAcciones.getFileItem();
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
	    this.levantaResultadoAccionesRechazo = null;
	    vaciarFileItem();
	}
	
	public void vaciarFileItem() {
	    this.fileItem = null;
	}
}