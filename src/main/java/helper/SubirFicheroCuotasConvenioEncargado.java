/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import exceptions.ParseExcelException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.fileupload.FileItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.commons.CommonsMultipartFile;
import pojo.TableBeanBindingFileExcelCuotasConvenioEncargo;
import to.TO_CuotasConvenioEncargo;

/**
 *
 * @author jacosta
 */
public class SubirFicheroCuotasConvenioEncargado implements Serializable {

    private CommonsMultipartFile archivoSubirFicheroCuotasConvenio;
    private boolean subidaExitosa;
    private boolean procesoExitoso;
    private FileItem fileItem;
    private String nombreNeoFile;
    private String mensaje;
    private List<TableBeanBindingFileExcelCuotasConvenioEncargo> listaCuotasConvenioLeidas;
    private List<ParseExcelException> listaParse;
    private List<TableBeanBindingFileExcelCuotasConvenioEncargo> listaRepetidos;
    private TO_CuotasConvenioEncargo cuotasConvenioEncargo;
    private String id_proyecto_CCCE_Mac;
    private static Logger verlog = LoggerFactory.getLogger(SubirFicheroCuotasConvenioEncargado.class);

    public SubirFicheroCuotasConvenioEncargado() {
        this.mensaje = "";
        this.nombreNeoFile = "";
        listaCuotasConvenioLeidas = new ArrayList<TableBeanBindingFileExcelCuotasConvenioEncargo>();
        listaParse = new ArrayList<ParseExcelException>();
        listaRepetidos = new ArrayList<TableBeanBindingFileExcelCuotasConvenioEncargo>();
    }

    public CommonsMultipartFile getArchivoSubirFicheroCuotasConvenio() {
        return archivoSubirFicheroCuotasConvenio;
    }

    public String getId_proyecto_CCCE_Mac() {
        return id_proyecto_CCCE_Mac;
    }

    public void setId_proyecto_CCCE_Mac(String id_proyecto_CCCE_Mac) {
        this.id_proyecto_CCCE_Mac = id_proyecto_CCCE_Mac;
    }

    public void setArchivoSubirFicheroCuotasConvenio(CommonsMultipartFile archivoSubirFicheroCuotasConvenio) {
        String nuevonombre = archivoSubirFicheroCuotasConvenio.getOriginalFilename();
        if (nuevonombre.indexOf('.') == -1) {
            nuevonombre = nuevonombre + ".xls";
        }
        Fecha fecha = new Fecha();
        String cadHora = "_" + fecha.getDiaMes() + "_" + fecha.getMes() + "_" + fecha.getAnio() + "_" + fecha.getHora() + "_" + fecha.getMinuto() + "_" + fecha.getSegundo();
        nuevonombre = nuevonombre.substring(0, nuevonombre.lastIndexOf('.')).replace(" ", "_") + cadHora
                + nuevonombre.substring(nuevonombre.lastIndexOf('.'));
        this.fileItem = archivoSubirFicheroCuotasConvenio.getFileItem();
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

    public void reinicializa() {
        verlog.debug("REINICIA");
        this.subidaExitosa = false;
        this.procesoExitoso = false;
        this.nombreNeoFile = "";
        this.mensaje = "";
        vaciarFileItem();


    }

    public void reinicializaRespuesta() {
        cuotasConvenioEncargo = null;
    }

    public void vaciarListas() {
        listaCuotasConvenioLeidas.clear();
        listaParse.clear();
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

    public List<TableBeanBindingFileExcelCuotasConvenioEncargo> getListaCuotasConvenioLeidas() {
        return listaCuotasConvenioLeidas;
    }

    public void setListaCuotasConvenioLeidas(List<TableBeanBindingFileExcelCuotasConvenioEncargo> listaCuotasConvenioLeidas) {
        this.listaCuotasConvenioLeidas.clear();
        this.listaCuotasConvenioLeidas.addAll(listaCuotasConvenioLeidas);
    }

    public void setListaParse(List<ParseExcelException> listaParse) {
        this.listaParse.clear();
        this.listaParse.addAll(listaParse);
    }

    public List<ParseExcelException> getListaParse() {
        return listaParse;
    }

    public void setListaRepetidos(List<TableBeanBindingFileExcelCuotasConvenioEncargo> listaRepetidos) {
        this.listaRepetidos.clear();
        this.listaRepetidos.addAll(listaRepetidos);
    }

    public List<TableBeanBindingFileExcelCuotasConvenioEncargo> getListaRepetidos() {
        return listaRepetidos;
    }

    public void setCuotasConvenioEncargo(TO_CuotasConvenioEncargo cuotasConvenioEncargo) {
        this.cuotasConvenioEncargo = cuotasConvenioEncargo;
    }

    public TO_CuotasConvenioEncargo getCuotasConvenioEncargo() {
        return cuotasConvenioEncargo;
    }

    public boolean isProcesoExitoso() {
        return procesoExitoso;
    }

    public void setProcesoExitoso(boolean procesoExitoso) {
        this.procesoExitoso = procesoExitoso;
    }
}
