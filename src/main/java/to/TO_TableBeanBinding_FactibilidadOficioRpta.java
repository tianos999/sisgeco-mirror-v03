/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;
import pojo.entity.ca_TableBeanBinding_BuscarSolicitud_Fact;
import pojo.entity.ca_TableBeanBinding_materiales_Fact;

/**
 *
 * @author kelly
 */
public class TO_TableBeanBinding_FactibilidadOficioRpta implements Serializable {

    private long num_factibilidad;
    private long num_solicitud;
    private int generaPresupuesto;
    private String motivoNoGeneraPresupuestoAgua;
    private String motivoNoGeneraPresupuestoDesague;
    private String descServFactibles;
    private String idServFactibles;
    private String observacion;
    private String razonNegativa;
    private ca_TableBeanBinding_BuscarSolicitud_Fact tbSolicitud;
    private List<ca_TableBeanBinding_materiales_Fact> tbFactibilidadMat;
    private List<TO_PresupuestoFactibilidadCalculado> listaToPresupuestoFactibilidadAgua;
    private List<TO_PresupuestoFactibilidadCalculado> listaToPresupuestoFactibilidadDesague;
    private Boolean flagServidumbre;
    private Boolean flagAmpliacionInfraestructura;
    private Boolean flagAmpliacionAgua;
    private Double montoAmpliacionAgua;
    private Boolean flagAmpliacionDesague;
    private Double montoAmpliacionDesague;
    private Boolean flagRevisionProyecto;
    private Double horasRevisionProyecto;
    private Boolean flagSupervisionObra;
    private Double horasSupervicionObra;
    
    public TO_TableBeanBinding_FactibilidadOficioRpta() {
    }

    public String getDescServFactibles() {
        return descServFactibles;
    }

    public void setDescServFactibles(String descServFactibles) {
        this.descServFactibles = descServFactibles;
    }

    public String getIdServFactibles() {
        return idServFactibles;
    }

    public void setIdServFactibles(String idServFactibles) {
        this.idServFactibles = idServFactibles;
    }

    public String getMotivoNoGeneraPresupuestoAgua() {
        return motivoNoGeneraPresupuestoAgua;
    }

    public void setMotivoNoGeneraPresupuestoAgua(String motivoNoGeneraPresupuestoAgua) {
        this.motivoNoGeneraPresupuestoAgua = motivoNoGeneraPresupuestoAgua;
    }

    public String getMotivoNoGeneraPresupuestoDesague() {
        return motivoNoGeneraPresupuestoDesague;
    }

    public void setMotivoNoGeneraPresupuestoDesague(String motivoNoGeneraPresupuestoDesague) {
        this.motivoNoGeneraPresupuestoDesague = motivoNoGeneraPresupuestoDesague;
    }    

    public int getGeneraPresupuesto() {
        return generaPresupuesto;
    }

    public void setGeneraPresupuesto(int generaPresupuesto) {
        this.generaPresupuesto = generaPresupuesto;
    }

    public ca_TableBeanBinding_BuscarSolicitud_Fact getTbSolicitud() {
        return tbSolicitud;
    }

    public void setTbSolicitud(ca_TableBeanBinding_BuscarSolicitud_Fact tbSolicitud) {
        this.tbSolicitud = tbSolicitud;
    }

    public List<ca_TableBeanBinding_materiales_Fact> getTbFactibilidadMat() {
        return tbFactibilidadMat;
    }

    public void setTbFactibilidadMat(List<ca_TableBeanBinding_materiales_Fact> tbFactibilidadMat) {
        this.tbFactibilidadMat = tbFactibilidadMat;
    }

    public long getNum_factibilidad() {
        return num_factibilidad;
    }

    public void setNum_factibilidad(long num_factibilidad) {
        this.num_factibilidad = num_factibilidad;
    }

    public long getNum_solicitud() {
        return num_solicitud;
    }

    public void setNum_solicitud(long num_solicitud) {
        this.num_solicitud = num_solicitud;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getRazonNegativa() {
        return razonNegativa;
    }

    public void setRazonNegativa(String razonNegativa) {
        this.razonNegativa = razonNegativa;
    }

    public List<TO_PresupuestoFactibilidadCalculado> getListaToPresupuestoFactibilidadAgua() {
        return listaToPresupuestoFactibilidadAgua;
    }

    public void setListaToPresupuestoFactibilidadAgua(List<TO_PresupuestoFactibilidadCalculado> listaToPresupuestoFactibilidadAgua) {
        this.listaToPresupuestoFactibilidadAgua = listaToPresupuestoFactibilidadAgua;
    }

    public List<TO_PresupuestoFactibilidadCalculado> getListaToPresupuestoFactibilidadDesague() {
        return listaToPresupuestoFactibilidadDesague;
    }

    public void setListaToPresupuestoFactibilidadDesague(List<TO_PresupuestoFactibilidadCalculado> listaToPresupuestoFactibilidadDesague) {
        this.listaToPresupuestoFactibilidadDesague = listaToPresupuestoFactibilidadDesague;
    }

    public Boolean getFlagServidumbre() {
        return flagServidumbre;
    }
    
    public void setFlagServidumbre(Boolean flagServidumbre) {
        this.flagServidumbre = flagServidumbre;
}
 
    public Boolean getFlagAmpliacionInfraestructura() {
        return flagAmpliacionInfraestructura;
    }

    public void setFlagAmpliacionInfraestructura(Boolean flagAmpliacionInfraestructura) {
        this.flagAmpliacionInfraestructura = flagAmpliacionInfraestructura;
    }

    public Boolean getFlagAmpliacionAgua() {
        return flagAmpliacionAgua;
    }

    public void setFlagAmpliacionAgua(Boolean flagAmpliacionAgua) {
        this.flagAmpliacionAgua = flagAmpliacionAgua;
    }

    public Double getMontoAmpliacionAgua() {
        return montoAmpliacionAgua;
    }

    public void setMontoAmpliacionAgua(Double montoAmpliacionAgua) {
        this.montoAmpliacionAgua = montoAmpliacionAgua;
    }

    public Boolean getFlagAmpliacionDesague() {
        return flagAmpliacionDesague;
    }

    public void setFlagAmpliacionDesague(Boolean flagAmpliacionDesague) {
        this.flagAmpliacionDesague = flagAmpliacionDesague;
    }

    public Double getMontoAmpliacionDesague() {
        return montoAmpliacionDesague;
    }

    public void setMontoAmpliacionDesague(Double montoAmpliacionDesague) {
        this.montoAmpliacionDesague = montoAmpliacionDesague;
    }
    
    public Boolean getFlagRevisionProyecto() {
        return flagRevisionProyecto;
    }

    public void setFlagRevisionProyecto(Boolean flagRevisionProyecto) {
        this.flagRevisionProyecto = flagRevisionProyecto;
    }

    public Boolean getFlagSupervisionObra() {
        return flagSupervisionObra;
    }

    public void setFlagSupervisionObra(Boolean flagSupervisionObra) {
        this.flagSupervisionObra = flagSupervisionObra;
    }

    public Double getHorasSupervicionObra() {
        return horasSupervicionObra;
    }

    public void setHorasSupervicionObra(Double horasSupervicionObra) {
        this.horasSupervicionObra = horasSupervicionObra;
    }

    public Double getHorasRevisionProyecto() {
        return horasRevisionProyecto;
    }

    public void setHorasRevisionProyecto(Double horasRevisionProyecto) {
        this.horasRevisionProyecto = horasRevisionProyecto;
    }
            
}
 