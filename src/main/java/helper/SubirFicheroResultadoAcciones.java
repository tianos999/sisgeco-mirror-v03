package helper;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import pojo.LevantaResultadoAccionesRechazo;

@Service
public class SubirFicheroResultadoAcciones implements Serializable {

    private static final long serialVersionUID = 3080078684601560603L;

    private MultipartFile archivoSubirFicheroResultadoAcciones;
    private boolean subidaExitosa;
    private String nombreNeoFile;
    private String mensaje;
    private boolean archivoProcesado;
    private String mensajeArchivoProcesado;
    private LevantaResultadoAccionesRechazo levantaResultadoAccionesRechazo;

    public SubirFicheroResultadoAcciones() {
        reinicializa();
    }

    public MultipartFile getArchivoSubirFicheroResultadoAcciones() {
        return archivoSubirFicheroResultadoAcciones;
    }

    public void setArchivoSubirFicheroResultadoAcciones(MultipartFile archivo) {
        this.archivoSubirFicheroResultadoAcciones = archivo;

        if (archivo == null || archivo.isEmpty()) {
            this.mensaje = "Archivo no proporcionado o vacío";
            this.subidaExitosa = false;
            return;
        }

        String nombreOriginal = archivo.getOriginalFilename();
        if (nombreOriginal == null || !nombreOriginal.contains(".")) {
            nombreOriginal = nombreOriginal + ".xls";
        }

        Fecha fecha = new Fecha();
        String cadHora = "_" + fecha.getDiaMes() + "_" + fecha.getMes() + "_" + fecha.getAnio() + "_" +
                fecha.getHora() + "_" + fecha.getMinuto() + "_" + fecha.getSegundo();

        String baseNombre = nombreOriginal.substring(0, nombreOriginal.lastIndexOf('.')).replace(" ", "_");
        String extension = nombreOriginal.substring(nombreOriginal.lastIndexOf('.'));

        String nombreFinal = baseNombre + cadHora + extension;
        setNombreNeoFile(nombreFinal);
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

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LevantaResultadoAccionesRechazo getLevantaResultadoAccionesRechazo() {
        return levantaResultadoAccionesRechazo;
    }

    public void setLevantaResultadoAccionesRechazo(LevantaResultadoAccionesRechazo levantaResultadoAccionesRechazo) {
        this.levantaResultadoAccionesRechazo = levantaResultadoAccionesRechazo;
    }

    public void reinicializa() {
        this.archivoSubirFicheroResultadoAcciones = null;
        this.subidaExitosa = false;
        this.archivoProcesado = false;
        this.nombreNeoFile = "";
        this.mensaje = "";
        this.mensajeArchivoProcesado = "";
        this.levantaResultadoAccionesRechazo = null;
    }

    // Utilidad opcional: obtener InputStream del archivo
    public InputStream getArchivoStream() throws IOException {
        if (archivoSubirFicheroResultadoAcciones != null) {
            return archivoSubirFicheroResultadoAcciones.getInputStream();
        }
        return null;
    }
}