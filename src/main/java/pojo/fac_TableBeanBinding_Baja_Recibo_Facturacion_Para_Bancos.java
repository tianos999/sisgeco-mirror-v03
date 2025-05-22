/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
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
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_Facturacion_Para_Bancos.bajarRecibosBancos",
    query = "select * from sp_fa_baja_recibos_para_bancos(?,?,?,?,?);",
    resultSetMapping = "mapping_BajaReciboFacturacionParaBancos")
})
@SqlResultSetMapping(name = "mapping_BajaReciboFacturacionParaBancos", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibo_Facturacion_Para_Bancos.class, fields = {
        @FieldResult( name = "idCorrRecfac", column = "v_id_correcfac"),
        @FieldResult( name = "reccolSerie", column = "v_reccol_serie"),
        @FieldResult( name = "reccolCodigo", column = "v_reccol_codigo"),
        @FieldResult( name = "reccolVerificacion", column = "v_reccol_veri"),
        @FieldResult( name = "numInscripcion", column = "v_num_inscripcion"),
        @FieldResult( name = "idTipoDocumentoT", column = "v_id_tipo_documento"),
        @FieldResult( name = "idCliente", column = "v_id_cliente"),
        @FieldResult( name = "nombreCompletoCliente", column = "v_nombre_cliente"),
        @FieldResult( name = "totalPendiente", column = "v_total_pendiente"),
        @FieldResult( name = "anioFacturacion", column = "v_anio_facturacion"),
        @FieldResult( name = "mesFacturacion", column = "v_mes_facturacion"),
        @FieldResult( name = "idProvincia", column = "v_id_provincia"),
        @FieldResult( name = "idDistrito", column = "v_id_distrito"),
        @FieldResult( name = "idCiclo", column = "v_id_ciclo"),
        @FieldResult( name = "codigoCatastral", column = "v_cod_catastral")})})
public class fac_TableBeanBinding_Baja_Recibo_Facturacion_Para_Bancos implements Serializable{

    public fac_TableBeanBinding_Baja_Recibo_Facturacion_Para_Bancos() {
    }

    public String getCodigoCatastral() {
        return codigoCatastral;
    }

    public void setCodigoCatastral(String codigoCatastral) {
        this.codigoCatastral = codigoCatastral;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public BigInteger getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(BigInteger idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getReccolCodigo() {
        return reccolCodigo;
    }

    public void setReccolCodigo(String reccolCodigo) {
        this.reccolCodigo = reccolCodigo;
    }

    public String getReccolSerie() {
        return reccolSerie;
    }

    public void setReccolSerie(String reccolSerie) {
        this.reccolSerie = reccolSerie;
    }

    public String getReccolVerificacion() {
        return reccolVerificacion;
    }

    public void setReccolVerificacion(String reccolVerificacion) {
        this.reccolVerificacion = reccolVerificacion;
    }

    public BigDecimal getTotalPendiente() {
        return totalPendiente;
    }

    public void setTotalPendiente(BigDecimal totalPendiente) {
        this.totalPendiente = totalPendiente;
    }

    public Integer getAnioFacturacion() {
        return anioFacturacion;
    }

    public void setAnioFacturacion(Integer anioFacturacion) {
        this.anioFacturacion = anioFacturacion;
    }

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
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

    public Integer getMesFacturacion() {
        return mesFacturacion;
    }

    public void setMesFacturacion(Integer mesFacturacion) {
        this.mesFacturacion = mesFacturacion;
    }
    
    @Id
    private BigInteger idCorrRecfac;
    private String reccolSerie;
    private String reccolCodigo;
    private String reccolVerificacion;
    private BigInteger numInscripcion;
    private String idTipoDocumentoT;
    private String idCliente;
    private String nombreCompletoCliente;
    private BigDecimal totalPendiente;
    private String codigoCatastral;
    private Integer anioFacturacion;
    private Integer mesFacturacion;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer idCiclo;
}
