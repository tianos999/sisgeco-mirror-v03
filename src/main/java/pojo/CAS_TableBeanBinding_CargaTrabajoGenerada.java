/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
/**
 *
 * @author jacosta
 */

@Entity
@NamedNativeQueries({    
     @NamedNativeQuery(name = "CAS_TableBeanBinding_CargaTrabajoGenerada.getCargaTrabajo",
        query = "select * from sp_cas_GenerarCargaTrabajo(?,?);", resultSetMapping = "miMappingGetCargaTrabajoGenerada"),
     @NamedNativeQuery(name = "CAS_TableBeanBinding_CargaTrabajoGenerada.getCargaTrabajoByAccion",
        query = "select * from sp_cas_GenerarCargaTrabajoByAccion(?,?,?);", resultSetMapping = "miMappingGetCargaTrabajoGenerada")    
})
@SqlResultSetMapping(name = "miMappingGetCargaTrabajoGenerada", entities = {
	   @EntityResult(entityClass = CAS_TableBeanBinding_CargaTrabajoGenerada.class, fields = {
                @FieldResult(name = "idAccion", column = "idaccion"),
                @FieldResult(name = "numInscripcion", column = "numinscripcion"),
                @FieldResult(name = "nombreCliente", column = "nombrecliente"),
                @FieldResult(name = "direccionCliente", column = "direccioncliente"),
                @FieldResult(name = "codTipoAccion", column = "codtipoaccion"),
                @FieldResult(name = "descTipoAccion", column = "desctipoaccion"),
                @FieldResult(name = "fechaRegistro", column = "fecharegistro"),                
                @FieldResult(name = "fechaRecepcion", column = "fecharecepcion"),
                @FieldResult(name = "fechaEjecucion", column = "fechaejecucion"),
                @FieldResult(name = "seEjecuto", column = "v_ejecutada"),
                @FieldResult(name = "codTipoObservacion", column = "codtipoobservacion"),
                @FieldResult(name = "obserAccion", column = "observacionaccion"),
                @FieldResult(name = "obserEjecucion", column = "observacionejecucion"),
                @FieldResult(name = "numProgramaCorte", column = "numprogcorte"),
                @FieldResult(name = "idAreaT", column = "v_id_area"),
                @FieldResult(name = "idUsuario", column = "v_id_usuario"),
                @FieldResult(name = "dniOperadorEjec1", column = "v_dni_operadorejec1"),
                @FieldResult(name = "dniOperadorEjec2", column = "v_dni_operadorejec2"),
                @FieldResult(name = "nroPapeleta", column = "v_dni_nropapeleta"),
                @FieldResult(name = "dniSupervisor", column = "v_dni_supervisor")
            }) })
public class CAS_TableBeanBinding_CargaTrabajoGenerada implements Serializable{

    public CAS_TableBeanBinding_CargaTrabajoGenerada() {
    }
    
    public int getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(int codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }
    

    public String getCodTipoObservacion() {
        return codTipoObservacion;
    }

    public void setCodTipoObservacion(String codTipoObservacion) {
        this.codTipoObservacion = codTipoObservacion;
    }
    

    public String getDescTipoAccion() {
        return descTipoAccion;
    }

    public void setDescTipoAccion(String descTipoAccion) {
        this.descTipoAccion = descTipoAccion;
    }
    

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void setDireccionCliente(String direccionCliente) {
        this.direccionCliente = direccionCliente;
    }

    public String getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(String fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    } 
    
    public String getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(String fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNroPapeleta() {
        return nroPapeleta;
    }

    public void setNroPapeleta(String nroPapeleta) {
        this.nroPapeleta = nroPapeleta;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumProgramaCorte() {
        return numProgramaCorte;
    }

    public void setNumProgramaCorte(Long numProgramaCorte) {
        this.numProgramaCorte = numProgramaCorte;
    }

    public String getObserAccion() {
        return obserAccion;
    }

    public void setObserAccion(String obserAccion) {
        this.obserAccion = obserAccion;
    }

    public String getObserEjecucion() {
        return obserEjecucion;
    }

    public void setObserEjecucion(String obserEjecucion) {
        this.obserEjecucion = obserEjecucion;
    }

    public String getDniOperadorEjec1() {
        return dniOperadorEjec1;
    }

    public void setDniOperadorEjec1(String dniOperadorEjec1) {
        this.dniOperadorEjec1 = dniOperadorEjec1;
    }

    public String getDniOperadorEjec2() {
        return dniOperadorEjec2;
    }

    public void setDniOperadorEjec2(String dniOperadorEjec2) {
        this.dniOperadorEjec2 = dniOperadorEjec2;
    }

    public String getDniSupervisor() {
        return dniSupervisor;
    }

    public void setDniSupervisor(String dniSupervisor) {
        this.dniSupervisor = dniSupervisor;
    }

    public Integer getIdAreaT() {
        return idAreaT;
    }

    public void setIdAreaT(Integer idAreaT) {
        this.idAreaT = idAreaT;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Boolean getSeEjecuto() {
        return seEjecuto;
    }

    public void setSeEjecuto(Boolean seEjecuto) {
        this.seEjecuto = seEjecuto;
    }

    
    
    @Id
    @GeneratedValue
    private Long idAccion;
    private Long numInscripcion;
    private String nombreCliente;
    private String direccionCliente;
    private int codTipoAccion;
    private String descTipoAccion;
    private String fechaRegistro;    
    private String fechaRecepcion;
    private String fechaEjecucion;
    private Boolean seEjecuto;
    private String codTipoObservacion;
    private String obserAccion;
    private String obserEjecucion;
    private Long numProgramaCorte;
    private Integer idAreaT;
    private String idUsuario;
    private String dniOperadorEjec1;
    private String dniOperadorEjec2;
    private String nroPapeleta;
    private String dniSupervisor;
    
}
