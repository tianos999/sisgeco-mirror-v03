/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author EYLER CRUZ
 */
public class DataQuejaProblemaReclamo {
    
    private TableBeanBinding_BuscarPredioPorNumInscripcion predioSuministro;
    private ca_TableBeanBinding_BuscarProblemaReclamo dataProblemaReclamo;
    private String mensaje;

    public TableBeanBinding_BuscarPredioPorNumInscripcion getPredioSuministro() {
        return predioSuministro;
    }

    public void setPredioSuministro(TableBeanBinding_BuscarPredioPorNumInscripcion predioSuministro) {
        this.predioSuministro = predioSuministro;
    }

    public ca_TableBeanBinding_BuscarProblemaReclamo getDataProblemaReclamo() {
        return dataProblemaReclamo;
    }

    public void setDataProblemaReclamo(ca_TableBeanBinding_BuscarProblemaReclamo dataProblemaReclamo) {
        this.dataProblemaReclamo = dataProblemaReclamo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
