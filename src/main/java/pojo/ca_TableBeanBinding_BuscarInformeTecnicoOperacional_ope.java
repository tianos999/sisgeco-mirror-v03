/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
        @NamedNativeQuery(name = "ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope.getdatosInforme_Tecnico",
                query = "select * from sp_ope_buscar_reclamo_informe_tecnico_operacional(?) ",
                resultSetMapping = "mappingdatosInforme_Tecnico")
        @SqlResultSetMapping(name = "mappingdatosInforme_Tecnico", entities = {
    @EntityResult(entityClass = ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope.class, fields = {
        @FieldResult(name = "numReclamo", column = "numReclamo"),
        @FieldResult(name = "nombreReclamante", column = "nombreReclamante"),
        @FieldResult(name = "mesesReclamados", column = "mesesReclamados"),
        @FieldResult(name = "suministro", column = "suministro"),
        @FieldResult(name = "direccionPredio", column = "direccionPredio"),
        @FieldResult(name = "nombreTitular", column = "nombreTitular"),
        @FieldResult(name = "horarioAtencion", column = "horarioAtencion_s"),
        @FieldResult(name = "pozo", column = "pozo"),
        @FieldResult(name = "provinciaId", column = "provinciaId"),
        @FieldResult(name = "distritoId", column = "distritoId"),
        @FieldResult(name = "idCorrInformeTec", column = "idCorrInformeTec"),
        @FieldResult(name = "flagInterrupcionAbastecimiento", column = "flagInterrupcionAbastecimiento"),
        @FieldResult(name = "flagReporteInterrupciones", column = "flagReporteInterrupciones"),
        @FieldResult(name = "flagVpaZona", column = "flagVpaZona"),
        @FieldResult(name = "flagVpaOperativo", column = "flagVpaOperativo"),
        @FieldResult(name = "flagPlanoCurvo", column = "flagPlanoCurvo"),
        @FieldResult(name = "reportePresion", column = "reportePresion"),
        @FieldResult(name = "conclusion", column = "conclusion"),
        @FieldResult(name = "fechaInforme", column = "fechaInforme"),
        @FieldResult(name = "observacion", column = "observacion"),
        @FieldResult(name = "idCorrInformeTecAutorizacion", column = "idCorrInformeTecAutorizacion"),
        @FieldResult(name = "fechaAutorizacion", column = "fechaAutorizacion")


})})
public class ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope implements Serializable {

    @Id
    Long numReclamo;
    String nombreReclamante;
    String mesesReclamados;
    Long suministro;
    String direccionPredio;
    String nombreTitular;
    String horarioAtencion;
    String pozo;
    Integer provinciaId;
    Integer distritoId;
    Long idCorrInformeTec;
    Boolean flagInterrupcionAbastecimiento;
    Boolean flagReporteInterrupciones;
    Boolean flagVpaZona;
    Boolean flagVpaOperativo;
    Boolean flagPlanoCurvo;
    String reportePresion;
    String conclusion;
    String fechaInforme;
    String observacion;
    Long idCorrInformeTecAutorizacion;
    String fechaAutorizacion;

    public ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope() {
    }

    public Long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(Long numReclamo) {
        this.numReclamo = numReclamo;
    }

    public String getNombreReclamante() {
        return nombreReclamante;
    }

    public void setNombreReclamante(String nombreReclamante) {
        this.nombreReclamante = nombreReclamante;
    }

    public String getMesesReclamados() {
        return mesesReclamados;
    }

    public void setMesesReclamados(String mesesReclamados) {
        this.mesesReclamados = mesesReclamados;
    }

    public Long getSuministro() {
        return suministro;
    }

    public void setSuministro(Long suministro) {
        this.suministro = suministro;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public String getHorarioAtencion() {
        return horarioAtencion;
    }

    public void setHorarioAtencion(String horarioAtencion) {
        this.horarioAtencion = horarioAtencion;
    }

    public String getPozo() {
        return pozo;
    }

    public void setPozo(String pozo) {
        this.pozo = pozo;
    }

    public Integer getProvinciaId() {
        return provinciaId;
    }

    public void setProvinciaId(Integer provinciaId) {
        this.provinciaId = provinciaId;
    }

    public Integer getDistritoId() {
        return distritoId;
    }

    public void setDistritoId(Integer distritoId) {
        this.distritoId = distritoId;
    }

    public Long getIdcorrinformetec() {
        return idCorrInformeTec;
    }

    public void setIdcorrinformetec(Long idCorrInformeTec) {
        this.idCorrInformeTec = idCorrInformeTec;
    }

    public Boolean getFlagInterrupcionAbastecimiento() {
        return flagInterrupcionAbastecimiento;
    }

    public void setFlagInterrupcionAbastecimiento(Boolean flagInterrupcionAbastecimiento) {
        this.flagInterrupcionAbastecimiento = flagInterrupcionAbastecimiento;
    }

    public Boolean getFlagReporteInterrupciones() {
        return flagReporteInterrupciones;
    }

    public void setFlagReporteInterrupciones(Boolean flagReporteInterrupciones) {
        this.flagReporteInterrupciones = flagReporteInterrupciones;
    }

    public Boolean getFlagVpaZona() {
        return flagVpaZona;
    }

    public void setFlagVpaZona(Boolean flagVpaZona) {
        this.flagVpaZona = flagVpaZona;
    }

    public Boolean getFlagVpaOperativo() {
        return flagVpaOperativo;
    }

    public void setFlagVpaOperativo(Boolean flagVpaOperativo) {
        this.flagVpaOperativo = flagVpaOperativo;
    }

    public Boolean getFlagPlanoCurvo() {
        return flagPlanoCurvo;
    }

    public void setFlagPlanoCurvo(Boolean flagPlanoCurvo) {
        this.flagPlanoCurvo = flagPlanoCurvo;
    }

    public String getReportePresion() {
        return reportePresion;
    }

    public void setReportePresion(String reportePresion) {
        this.reportePresion = reportePresion;
    }

    public String getConclusion() {
        return conclusion;
    }

    public void setConclusion(String conclusion) {
        this.conclusion = conclusion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Long getIdCorrInformeTecAutorizacion() {
        return idCorrInformeTecAutorizacion;
    }

    public void setIdCorrInformeTecAutorizacion(Long idCorrInformeTecAutorizacion) {
        this.idCorrInformeTecAutorizacion = idCorrInformeTecAutorizacion;
    }

    public Long getIdCorrInformeTec() {
        return idCorrInformeTec;
    }

    public void setIdCorrInformeTec(Long idCorrInformeTec) {
        this.idCorrInformeTec = idCorrInformeTec;
    }

    public String getFechaInforme() {
        return fechaInforme;
    }

    public void setFechaInforme(String fechaInforme) {
        this.fechaInforme = fechaInforme;
    }

    public String getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(String fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

}
