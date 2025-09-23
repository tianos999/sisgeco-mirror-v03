package helper;

import java.io.Serializable;
import org.apache.commons.fileupload.FileItem;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import to.TO_ResultadoArchivoCobradoEntidadFinanciera;

/**
 *
 * @author Administrador
 */

@Service("subirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras")
public class SubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras implements Serializable {
	
    private MultipartFile archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras;
    private boolean subidaExitosa;
    private FileItem fileItem;
    private String nombreNeoFile;
    private String mensaje;
    private boolean archivoProcesado;
    private String mensajeArchivoProcesado;
    private String idEntidadFinanciera;
    private String planillaEntidadFinanciera;
    private String fechaPlanilla;
    private TO_ResultadoArchivoCobradoEntidadFinanciera toResultadoArchivoCobradoEntidadFinanciera;
    
    public SubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras() {
        this.mensaje = "";
        this.nombreNeoFile = "";
        this.mensajeArchivoProcesado = "";
        this.idEntidadFinanciera = "";
        this.planillaEntidadFinanciera = "";
        this.toResultadoArchivoCobradoEntidadFinanciera = null;
    }

    public boolean isArchivoProcesado() {
        return archivoProcesado;
    }

    public void setArchivoProcesado(boolean archivoProcesado) {
        this.archivoProcesado = archivoProcesado;
    }

    public MultipartFile getArchivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras() {
        return archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras;
    }

    public void setArchivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras(MultipartFile archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras) {
        String nuevonombre = archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras.getOriginalFilename();
        setPlanillaEntidadFinanciera(nuevonombre.split("\\.")[0]);
        if (nuevonombre.indexOf('.') == -1) {
            nuevonombre = nuevonombre + ".txt";
        }
        Fecha fecha = new Fecha();
        String cadHora = "_" + fecha.getDiaMes() + "_" + fecha.getMes() + "_" + fecha.getAnio() + "_" + fecha.getHora() + "_" + fecha.getMinuto() + "_" + fecha.getSegundo();
        nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + cadHora
                + nuevonombre.substring(nuevonombre.lastIndexOf('.'));
        
        // TO DO JAFETH
        //this.fileItem = archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras.getFileItem();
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
    
    public String getIdEntidadFinanciera() {
        return idEntidadFinanciera;
    }

    public void setIdEntidadFinanciera(String idEntidadFinanciera) {
        this.idEntidadFinanciera = idEntidadFinanciera;
    }
    
    public String getPlanillaEntidadFinanciera() {
        return planillaEntidadFinanciera;
    }

    public void setPlanillaEntidadFinanciera(String planillaEntidadFinanciera) {
        this.planillaEntidadFinanciera = planillaEntidadFinanciera;
    }

    public String getFechaPlanilla() {
        return fechaPlanilla;
    }

    public void setFechaPlanilla(String fechaPlanilla) {
        this.fechaPlanilla = fechaPlanilla;
    }

    public TO_ResultadoArchivoCobradoEntidadFinanciera getToResultadoArchivoCobradoEntidadFinanciera() {
        return toResultadoArchivoCobradoEntidadFinanciera;
    }

    public void setToResultadoArchivoCobradoEntidadFinanciera(TO_ResultadoArchivoCobradoEntidadFinanciera toResultadoArchivoCobradoEntidadFinanciera) {
        this.toResultadoArchivoCobradoEntidadFinanciera = toResultadoArchivoCobradoEntidadFinanciera;
    }
    
    public void reinicializa() {
        this.subidaExitosa = false;
        this.archivoProcesado = false;
        this.nombreNeoFile = "";
        this.mensaje = "";
        this.mensajeArchivoProcesado = "";
        this.idEntidadFinanciera = "";
        this.planillaEntidadFinanciera = "";
        this.toResultadoArchivoCobradoEntidadFinanciera = null;
        vaciarFileItem();
    }
}
