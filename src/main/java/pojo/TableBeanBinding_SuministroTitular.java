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
@NamedNativeQuery(name = "TableBeanBinding_SuministroTitular.getSuministroTitular",
        query = "select * from sp_ca_getsuministrotitular (?);",
        resultSetMapping = "mappingSuministroTitular")
@SqlResultSetMapping(name = "mappingSuministroTitular", entities = {
	    @EntityResult(entityClass = TableBeanBinding_SuministroTitular.class, fields = {
	        @FieldResult(name = "id", column = "id_corr_detalle_suministro_usuario"),
                @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
                @FieldResult(name = "idTipoDocumentoT", column = "id_tipo_documento_t"),
                @FieldResult(name = "idCliente", column = "id_cliente"),
                @FieldResult(name = "idProvincia", column = "id_provincia"),
                @FieldResult(name = "idDistrito", column = "id_distrito"),
                @FieldResult(name = "idTipoResponsableT", column = "id_tipo_responsable_t"),
                @FieldResult(name = "habilitado", column = "habilitado"),
                @FieldResult(name = "fechaAlta", column = "fecha_alta"),
	        @FieldResult(name = "fechaBaja", column = "fecha_baja")
            }) })
public class TableBeanBinding_SuministroTitular implements Serializable{
    @Id
    private Long id;
    private Long numInscripcion;
    private String idTipoDocumentoT;
    private String idCliente;
    private Integer idProvincia;
    private Integer idDistrito;
    private String idTipoResponsableT;
    private boolean habilitado;    
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta; 
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBaja; 
    
    public TableBeanBinding_SuministroTitular(){
        
    }

    public TableBeanBinding_SuministroTitular(Long id, Long numInscripcion, String idTipoDocumentoT, String idCliente, Integer idProvincia, Integer idDistrito, String idTipoResponsableT, boolean habilitado, Date fechaAlta, Date fechaBaja) {
        this.id = id;
        this.numInscripcion = numInscripcion;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idTipoResponsableT = idTipoResponsableT;
        this.habilitado = habilitado;
        this.fechaAlta = fechaAlta;
        this.fechaBaja = fechaBaja;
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getIdTipoResponsableT() {
        return idTipoResponsableT;
    }

    public void setIdTipoResponsableT(String idTipoResponsableT) {
        this.idTipoResponsableT = idTipoResponsableT;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
    
    

    
}
