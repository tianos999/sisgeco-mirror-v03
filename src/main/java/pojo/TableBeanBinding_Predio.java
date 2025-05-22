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
@NamedNativeQuery(name = "TableBeanBinding_Predio.getPredio",
        query = "select * from sp_ca_getpredio (?);",
        resultSetMapping = "mappingPredio")
@SqlResultSetMapping(name = "mappingPredio", entities = {
	    @EntityResult(entityClass = TableBeanBinding_Predio.class, fields = {
	        @FieldResult(name = "numPredio", column = "num_predio"),
                @FieldResult(name = "idProvincia", column = "id_provincia"),
                @FieldResult(name = "idDistrito", column = "id_distrito"),
                @FieldResult(name = "provincia", column = "provincia"),
                @FieldResult(name = "distrito", column = "distrito"),
                @FieldResult(name = "idSectorComercial", column = "id_sector_comercial"),
                @FieldResult(name = "idManzana", column = "id_manzana"),
                @FieldResult(name = "lote", column = "lote"),
                @FieldResult(name = "sublote", column = "sub_lote"),
	        @FieldResult(name = "direccion", column = "direccion"),
                @FieldResult(name = "idEstadoPredioT", column = "id_estado_predio_t"),
                @FieldResult(name = "idTipoConstruccionT", column = "id_tipo_construccion_t"),
                @FieldResult(name = "numFactibilidad", column = "num_factibilidad"),
                @FieldResult(name = "fechaRegistro", column = "fecha_registro"),
                @FieldResult(name = "numSuministroElectrico", column = "num_sumi_electrico")
            }) })
public class TableBeanBinding_Predio implements Serializable{

    @Id
    private Long numPredio;
    private Integer idProvincia;
    private Integer idDistrito;
    private String provincia;
    private String distrito;
    private Integer idSectorComercial;
    private Integer idManzana;
    private Integer lote;
    private Integer sublote;
    private String direccion;
    private String idEstadoPredioT;
    private String idTipoConstruccionT;
    private Long numFactibilidad;
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    private Long numSuministroElectrico;
    
    public TableBeanBinding_Predio(){
        
    }

    public TableBeanBinding_Predio(Long numPredio, Integer idProvincia, Integer idDistrito, String provincia, String distrito, Integer idSectorComercial, Integer idManzana, Integer lote, Integer sublote, String direccion, String idEstadoPredioT, String idTipoConstruccionT, Long numFactibilidad, Date fechaRegistro) {
        this.numPredio = numPredio;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.provincia = provincia;
        this.distrito = distrito;
        this.idSectorComercial = idSectorComercial;
        this.idManzana = idManzana;
        this.lote = lote;
        this.sublote = sublote;
        this.direccion = direccion;
        this.idEstadoPredioT = idEstadoPredioT;
        this.idTipoConstruccionT = idTipoConstruccionT;
        this.numFactibilidad = numFactibilidad;
        this.fechaRegistro = fechaRegistro;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getIdEstadoPredioT() {
        return idEstadoPredioT;
    }

    public void setIdEstadoPredioT(String idEstadoPredioT) {
        this.idEstadoPredioT = idEstadoPredioT;
    }

    public Integer getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(Integer idManzana) {
        this.idManzana = idManzana;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(Integer idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
    }

    public String getIdTipoConstruccionT() {
        return idTipoConstruccionT;
    }

    public void setIdTipoConstruccionT(String idTipoConstruccionT) {
        this.idTipoConstruccionT = idTipoConstruccionT;
    }

    public Integer getLote() {
        return lote;
    }

    public void setLote(Integer lote) {
        this.lote = lote;
    }

    public Long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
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

    public Integer getSublote() {
        return sublote;
    }

    public void setSublote(Integer sublote) {
        this.sublote = sublote;
    }

    public Long getNumSuministroElectrico() {
        return numSuministroElectrico;
    }

    public void setNumSuministroElectrico(Long numSuministroElectrico) {
        this.numSuministroElectrico = numSuministroElectrico;
    }
}
