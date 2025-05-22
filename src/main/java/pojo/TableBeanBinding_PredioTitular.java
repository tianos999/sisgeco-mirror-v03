/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
/**
 *
 * @author pablojesus
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_PredioTitular.getPredioTitular",
        query = "select * from sp_ca_getprediotitular (?);",
        resultSetMapping = "mappingPredioTitular")
@SqlResultSetMapping(name = "mappingPredioTitular", entities = {
	    @EntityResult(entityClass = TableBeanBinding_PredioTitular.class, fields = {
	        @FieldResult(name = "numPredio", column = "num_predio"),
                @FieldResult(name = "idProvincia", column = "id_provincia"),
                @FieldResult(name = "idDistrito", column = "id_distrito"),
                @FieldResult(name = "provincia", column = "provincia"),
                @FieldResult(name = "distrito", column = "distrito"),                
                @FieldResult(name = "idTipoDocumentoT", column = "id_tipo_documento_t"),
                @FieldResult(name = "idCliente", column = "id_cliente"),
                @FieldResult(name = "nombre", column = "nombre"),
                @FieldResult(name = "apellidoPaterno", column = "apellido_paterno"),
	        @FieldResult(name = "apellidoMaterno", column = "apellido_materno"),
                @FieldResult(name = "habilitado", column = "habilitado"),
                @FieldResult(name = "fechaAlta", column = "fecha_alta"),
                @FieldResult(name = "fechaBaja", column = "fecha_baja")
            }) })
public class TableBeanBinding_PredioTitular implements Serializable{

    @Id
    private Long numPredio;
    private Integer idProvincia;
    private Integer idDistrito;
    private String provincia;
    private String distrito;     
    private String idTipoDocumentoT;
    private String idCliente;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private boolean habilitado;    
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta;
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBaja;
    
    public TableBeanBinding_PredioTitular(){
        
    }

    public TableBeanBinding_PredioTitular(Long numPredio, Integer idProvincia, Integer idDistrito, String provincia, String distrito, String idTipoDocumentoT, String idCliente, String nombre, String apellidoPaterno, String apellidoMaterno, boolean habilitado, Date fechaAlta, Date fechaBaja) {
        this.numPredio = numPredio;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.provincia = provincia;
        this.distrito = distrito;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.habilitado = habilitado;
        this.fechaAlta = fechaAlta;
        this.fechaBaja = fechaBaja;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Date getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Date fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }    
}
