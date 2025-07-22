package helper;

import exceptions.ParseExcelException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.fileupload.FileItem;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import to.TO_CriticasLecturasMasivo;
import to.TableBeanBindingFileExcelCriticas;

/**
 *
 * @author jacosta
 */
@Service
public class SubirFicheroCriticas implements Serializable {
	
	private static final long serialVersionUID = -1829407244610760170L;
	private MultipartFile archivoSubirFicheroCriticas;
    private boolean subidaExitosa;
    private boolean procesoExitoso;
    private FileItem fileItem;
    private String nombreNeoFile;
    private String mensaje;
    private List<TableBeanBindingFileExcelCriticas> listaCriticasLeidas;
    private List<ParseExcelException> listaParse;
    private HashMap<String, String> mapaMensajesParse;
    private List<TableBeanBindingFileExcelCriticas> listaRepetidos;
    private TO_CriticasLecturasMasivo criticasLecturasMasivo;

    public SubirFicheroCriticas() {
        this.mensaje = "";
        this.nombreNeoFile = "";
        listaCriticasLeidas = new ArrayList<TableBeanBindingFileExcelCriticas>();
        listaParse = new ArrayList<ParseExcelException>();
        mapaMensajesParse = new HashMap<String, String> ();
        listaRepetidos = new ArrayList<TableBeanBindingFileExcelCriticas>();
    }

    public MultipartFile getArchivoSubirFicheroCriticas() {
        return archivoSubirFicheroCriticas;
    }

    public void setArchivoSubirFicheroCriticas(MultipartFile archivoSubirFicheroCriticas) {
        String nuevonombre = archivoSubirFicheroCriticas.getOriginalFilename();
        if (nuevonombre.indexOf('.') == -1) {
            nuevonombre = nuevonombre + ".xls";
        }
        Fecha fecha = new Fecha();
        String cadHora = "_" + fecha.getDiaMes() + "_" + fecha.getMes() + "_" + fecha.getAnio() + "_" + fecha.getHora() + "_" + fecha.getMinuto() + "_" + fecha.getSegundo();
        nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + cadHora
                + nuevonombre.substring(nuevonombre.lastIndexOf('.'));
        
        // TO DO JAFETH
        //this.fileItem = archivoSubirFicheroCriticas.getFileItem();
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

    public HashMap<String, String> getMapaMensajesParse() {
        return mapaMensajesParse;
    }

    public void setMapaMensajesParse(HashMap<String, String> mapaMensajesParse) {
        this.mapaMensajesParse.clear();
        this.mapaMensajesParse.putAll(mapaMensajesParse);
    }

    public void reinicializa() {
        this.subidaExitosa = false;
        this.procesoExitoso = false;
        this.nombreNeoFile = "";
        this.mensaje = "";
        vaciarFileItem();
    }

    public void reinicializaRespuesta() {
        criticasLecturasMasivo = null;
    }

    public void vaciarListas() {
        listaCriticasLeidas.clear();
        listaParse.clear();
        mapaMensajesParse.clear();
        listaRepetidos.clear();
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

    public List<TableBeanBindingFileExcelCriticas> getListaCriticasLeidas() {
        return listaCriticasLeidas;
    }

    public void setListaCriticasLeidas(List<TableBeanBindingFileExcelCriticas> listaCriticasLeidas) {
        this.listaCriticasLeidas.clear();
        this.listaCriticasLeidas.addAll(listaCriticasLeidas);
    }

    public void setListaParse(List<ParseExcelException> listaParse) {
        this.listaParse.clear();
        this.listaParse.addAll(listaParse);
    }

    public List<ParseExcelException> getListaParse() {
        return listaParse;
    }

    public void setListaRepetidos(List<TableBeanBindingFileExcelCriticas> listaRepetidos) {
        this.listaRepetidos.clear();
        this.listaRepetidos.addAll(listaRepetidos);
    }

    public List<TableBeanBindingFileExcelCriticas> getListaRepetidos() {
        return listaRepetidos;
    }

    public void setCriticasLecturasMasivo(TO_CriticasLecturasMasivo criticasLecturasMasivo) {
        this.criticasLecturasMasivo = criticasLecturasMasivo;
    }

    public TO_CriticasLecturasMasivo getCriticasLecturasMasivo() {
        return criticasLecturasMasivo;
    }

    public boolean isProcesoExitoso() {
        return procesoExitoso;
    }

    public void setProcesoExitoso(boolean procesoExitoso) {
        this.procesoExitoso = procesoExitoso;
    }
}