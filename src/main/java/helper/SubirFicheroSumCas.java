package helper;

/**
 *
 * @author cesar
 */
import java.io.Serializable;
import org.apache.commons.fileupload.FileItem;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

public class SubirFicheroSumCas implements Serializable {

    //accion
    private String area;
    private String accion;
    private String fecha;
    private String observacion;
    
    //individual
    private String numInscripcion;
    private String nombre;
    private String direccion;
    private String codCatastral;    
    private String numSolicitud;
    
    //masivo
    private String listaMasivo;
    
    //es individual ?
    
    private boolean individual;
    
    private CommonsMultipartFile archivoSubirFicheroSum;
    //propiedades para uso del servicio
    private String dniUsuario;
    private boolean subidaExitosa;
    private String nombreSubida;
    private String directorioDestino;
    private String mensajeGuardado;
    private FileItem fileItem;

    public SubirFicheroSumCas() {}

    public CommonsMultipartFile getArchivoSubirFicheroSum() {
        return archivoSubirFicheroSum;
    }

    public void setArchivoSubirFicheroSum(CommonsMultipartFile archivoSubirFicheroSum) {
        
        String nuevonombre = archivoSubirFicheroSum.getOriginalFilename();
        if (nuevonombre.indexOf('.') == -1) {
            nuevonombre = nuevonombre + ".xls";
        }
        nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + String.valueOf(new java.util.Random().nextDouble())
                + nuevonombre.substring(nuevonombre.lastIndexOf('.'));
        this.fileItem = archivoSubirFicheroSum.getFileItem();
        setNombreSubida(nuevonombre);
    }

    public boolean isIndividual() {
        return individual;
    }

    public void setIndividual(boolean individual) {
        this.individual = individual;
    }

    public String getListaMasivo() {
        return listaMasivo;
    }

    public void setListaMasivo(String listaMasivo) {
        this.listaMasivo = listaMasivo;
    }

    
    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(String numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(String numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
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