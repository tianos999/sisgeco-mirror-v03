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
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "mac_TableBeanBinding_buscarConvenio.getConvenioNombreDireccion",
    query = "select * from sp_mac_getconvenios_by_nombre_direccion(?,?,?,?);", resultSetMapping = "mappingMac_TableBeanBinding_buscarConvenio"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_buscarConvenio.getConvenioNumInscripcion",
    query = "select * from sp_mac_getconvenios_by_num_inscripcion(?,?,?);", resultSetMapping = "mappingMac_TableBeanBinding_buscarConvenio"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_buscarConvenio.getConvenioNumeroDocumentoTitularSuministro",
    query = "select * from sp_mac_getconvenios_by_tipo_documento_titular_suministro(?,?,?,?);", resultSetMapping = "mappingMac_TableBeanBinding_buscarConvenio")
})
@SqlResultSetMapping(name = "mappingMac_TableBeanBinding_buscarConvenio", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_buscarConvenio.class, fields = {
        @FieldResult(name = "idCorrConvenios", column = "v_id_corr_convenios"),
        @FieldResult(name = "fechaCelebracion", column = "v_fecha_celebracion"),
        @FieldResult(name = "fechaTermino", column = "v_fecha_termino"),
        @FieldResult(name = "tipoConvenioT", column = "v_tipo_convenio"),
        @FieldResult(name = "estadoConvenioT", column = "v_estado_convenio"),
        @FieldResult(name = "descProvincia", column = "v_provincia"),
        @FieldResult(name = "descDistrito", column = "v_distrito")
    })})
public class mac_TableBeanBinding_buscarConvenio  implements Serializable{
    @Id
    private Long idCorrConvenios;
    private String fechaCelebracion;
    private String fechaTermino;
    private String estadoConvenioT;
    private String tipoConvenioT;
    private String descProvincia;
    private String descDistrito;

    public mac_TableBeanBinding_buscarConvenio(){
        
    }
    public Long getIdCorrConvenios() {
        return idCorrConvenios;
    }

    public void setIdCorrConvenios(Long idCorrConvenios) {
        this.idCorrConvenios = idCorrConvenios;
    }

    public String getFechaCelebracion() {
        return fechaCelebracion;
    }

    public void setFechaCelebracion(String fechaCelebracion) {
        this.fechaCelebracion = fechaCelebracion;
    }

    public String getFechaTermino() {
        return fechaTermino;
    }

    public void setFechaTermino(String fechaTermino) {
        this.fechaTermino = fechaTermino;
    }

    public String getEstadoConvenioT() {
        return estadoConvenioT;
    }

    public void setEstadoConvenioT(String estadoConvenioT) {
        this.estadoConvenioT = estadoConvenioT;
    }

    public String getTipoConvenioT() {
        return tipoConvenioT;
    }

    public void setTipoConvenioT(String tipoConvenioT) {
        this.tipoConvenioT = tipoConvenioT;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }
    
    
}
