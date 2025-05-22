package helper;

/**
 *
 * @author cesar
 */
import java.io.Serializable;
import org.apache.commons.fileupload.FileItem;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

public class SubirFicheroPadronLecturasMasivo implements Serializable {

    private CommonsMultipartFile archivoSubirFicheroPadron;
    //propiedades para uso del servicio
    private String dniUsuario;
    private boolean subidaExitosa;
    private String nombreSubida;
    private String directorioDestino;
    private String mensajeGuardado;
    private FileItem fileItem;

    public SubirFicheroPadronLecturasMasivo() {}

    public SubirFicheroPadronLecturasMasivo(CommonsMultipartFile archivoSubirFicheroPadron, String dniUsuario, boolean subidaExitosa, String nombreSubida, String directorioDestino, String mensajeGuardado, FileItem fileItem) {
        this.archivoSubirFicheroPadron = archivoSubirFicheroPadron;
        this.dniUsuario = dniUsuario;
        this.subidaExitosa = subidaExitosa;
        this.nombreSubida = nombreSubida;
        this.directorioDestino = directorioDestino;
        this.mensajeGuardado = mensajeGuardado;
        this.fileItem = fileItem;
    }
    
    public void setArchivoSubirFicheroPadron(CommonsMultipartFile archivoSubirFicheroPadron) {
        
        String nuevonombre = archivoSubirFicheroPadron.getOriginalFilename();
//        if (nuevonombre.indexOf('.') == -1) {
//            nuevonombre = nuevonombre + ".txt";
//        }
//        nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + String.valueOf(new java.util.Random().nextDouble())
//                + nuevonombre.substring(nuevonombre.lastIndexOf('.'));
        this.fileItem = archivoSubirFicheroPadron.getFileItem();
        setNombreSubida(nuevonombre);
    }

    public CommonsMultipartFile getArchivoSubirFicheroPadron() {
        return archivoSubirFicheroPadron;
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
    
}