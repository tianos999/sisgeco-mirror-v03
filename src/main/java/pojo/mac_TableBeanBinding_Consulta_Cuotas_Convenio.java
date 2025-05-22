/*/*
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
@NamedNativeQuery(name = "mac_TableBeanBinding_Consulta_Cuotas_Convenio.getConsultarCuotasConvenio",
        query = "select * from sp_mac_consultar_cuotas_convenio(?)",
        resultSetMapping = "mappingConsultaCuotasConvenios")
@SqlResultSetMapping(name = "mappingConsultaCuotasConvenios", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_Consulta_Cuotas_Convenio.class, fields = {
        @FieldResult(name = "id_conve", column = "id_conve"),
        @FieldResult(name = "inscripcion", column = "inscripcion"),
        @FieldResult(name = "cod_catastral", column = "cod_catastral"),
        @FieldResult(name = "fec_celebracion", column = "fec_celebracion"),
        @FieldResult(name = "tipo_convenio", column = "tipo_convenio"),
        @FieldResult(name = "estado_convenio", column = "estado_convenio"),
        @FieldResult(name = "id_estado_convenio", column = "id_estado_convenio"),
        @FieldResult(name = "convenio_encargatura", column = "convenio_encargatura"),
        @FieldResult(name = "cant_cuotas", column = "cant_cuotas"),
        @FieldResult(name = "provincia", column = "provincia"),
        @FieldResult(name = "distrito", column = "distrito"),
        @FieldResult(name = "id_tipo_documento", column = "id_tipo_documento"),
        @FieldResult(name = "id_cliente", column = "id_cliente"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "monto_total_pend", column = "monto_total_pend"),
        @FieldResult(name = "monto_total_conv", column = "monto_total_conv"),
        @FieldResult(name = "numero_cuota", column = "numero_cuota"),
        @FieldResult(name = "monto", column = "monto"),
        @FieldResult(name = "estado_cuota", column = "estado_cuota"),
        @FieldResult(name = "id_estado_cuota", column = "id_estado_cuota"),
        @FieldResult(name = "periodo", column = "periodo"),
        @FieldResult(name = "flag_cuota_inicial", column = "flag_cuota_inicial"),
        @FieldResult(name = "interes", column = "interes")
//        ,@FieldResult(name = "igv_utilizar", column = "igv_utilizar")
    })})
public class mac_TableBeanBinding_Consulta_Cuotas_Convenio implements Serializable {

    private Long id_conve;
    private Long inscripcion;
    private String cod_catastral;
    private String fec_celebracion;
    private String tipo_convenio;
    private String estado_convenio;
    private String convenio_encargatura;
    private Integer cant_cuotas;
    private Integer provincia;
    private Integer distrito;
    private String id_tipo_documento;
    private String id_cliente;
    private String nombre;
    private String direccion;
    private Double monto_total_pend;
    private Double monto_total_conv;
    @Id
    private Integer numero_cuota;
    private Double monto;
    private String estado_cuota;
    private Integer id_estado_cuota;
    private Integer id_estado_convenio;
    private String periodo;
    private boolean flag_cuota_inicial;
    private Double interes;
//    private Double igv_utilizar;

    public mac_TableBeanBinding_Consulta_Cuotas_Convenio() {
    }

    public mac_TableBeanBinding_Consulta_Cuotas_Convenio(Long id_conve, Long inscripcion, String fec_celebracion, String tipo_convenio, String estado_convenio, String convenio_encargatura, Integer cant_cuotas, String nombre, String direccion, Double monto_total_pend, Double monto_total_conv, Integer numero_cuota, Double monto, String estado_cuota, Integer id_estado_cuota, String periodo, Double interes) {
        this.id_conve = id_conve;
        this.inscripcion = inscripcion;
        this.fec_celebracion = fec_celebracion;
        this.tipo_convenio = tipo_convenio;
        this.estado_convenio = estado_convenio;
        this.convenio_encargatura = convenio_encargatura;
        this.cant_cuotas = cant_cuotas;
        this.nombre = nombre;
        this.direccion = direccion;
        this.monto_total_pend = monto_total_pend;
        this.monto_total_conv = monto_total_conv;
        this.numero_cuota = numero_cuota;
        this.monto = monto;
        this.estado_cuota = estado_cuota;
        this.id_estado_cuota = id_estado_cuota;
        this.periodo = periodo;
        this.interes = interes;
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

//    public Double getIgv_utilizar() {
//        return igv_utilizar;
//    }
//
//    public void setIgv_utilizar(Double igv_utilizar) {
//        this.igv_utilizar = igv_utilizar;
//    }
    public Integer getDistrito() {
        return distrito;
    }

    public void setDistrito(Integer distrito) {
        this.distrito = distrito;
    }

    public String getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(String id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getId_tipo_documento() {
        return id_tipo_documento;
    }

    public void setId_tipo_documento(String id_tipo_documento) {
        this.id_tipo_documento = id_tipo_documento;
    }

    public Integer getProvincia() {
        return provincia;
    }

    public void setProvincia(Integer provincia) {
        this.provincia = provincia;
    }

    public Double getMonto_total_conv() {
        return monto_total_conv;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public void setMonto_total_conv(Double monto_total_conv) {
        this.monto_total_conv = monto_total_conv;
    }

    public Double getMonto_total_pend() {
        return monto_total_pend;
    }

    public void setMonto_total_pend(Double monto_total_pend) {
        this.monto_total_pend = monto_total_pend;
    }

    public Integer getId_estado_cuota() {
        return id_estado_cuota;
    }

    public void setId_estado_cuota(Integer id_estado_cuota) {
        this.id_estado_cuota = id_estado_cuota;
    }

    public Long getInscripcion() {
        return inscripcion;
    }

    public void setInscripcion(Long inscripcion) {
        this.inscripcion = inscripcion;
    }

    public Integer getCant_cuotas() {
        return cant_cuotas;
    }

    public void setCant_cuotas(Integer cant_cuotas) {
        this.cant_cuotas = cant_cuotas;
    }

    public String getConvenio_encargatura() {
        return convenio_encargatura;
    }

    public void setConvenio_encargatura(String convenio_encargatura) {
        this.convenio_encargatura = convenio_encargatura;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEstado_convenio() {
        return estado_convenio;
    }

    public void setEstado_convenio(String estado_convenio) {
        this.estado_convenio = estado_convenio;
    }

    public String getEstado_cuota() {
        return estado_cuota;
    }

    public void setEstado_cuota(String estado_cuota) {
        this.estado_cuota = estado_cuota;
    }

    public String getFec_celebracion() {
        return fec_celebracion;
    }

    public void setFec_celebracion(String fec_celebracion) {
        this.fec_celebracion = fec_celebracion;
    }

    public Long getId_conve() {
        return id_conve;
    }

    public void setId_conve(Long id_conve) {
        this.id_conve = id_conve;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getNumero_cuota() {
        return numero_cuota;
    }

    public void setNumero_cuota(Integer numero_cuota) {
        this.numero_cuota = numero_cuota;
    }

    public String getTipo_convenio() {
        return tipo_convenio;
    }

    public void setTipo_convenio(String tipo_convenio) {
        this.tipo_convenio = tipo_convenio;
    }

    public void setFlag_cuota_inicial(boolean flag_cuota_inicial) {
        this.flag_cuota_inicial = flag_cuota_inicial;
    }

    public boolean isFlag_cuota_inicial() {
        return flag_cuota_inicial;
    }

    public Integer getId_estado_convenio() {
        return id_estado_convenio;
    }

    public void setId_estado_convenio(Integer id_estado_convenio) {
        this.id_estado_convenio = id_estado_convenio;
    }

    public Double getInteres() {
        return interes;
    }

    public void setInteres(Double interes) {
        this.interes = interes;
    }

    @Override
    public String toString() {
        return "mac_TableBeanBinding_Consulta_Cuotas_Convenio{" + "id_conve=" + id_conve + ", inscripcion=" + inscripcion + ", tipo_convenio=" + tipo_convenio + ", estado_convenio=" + estado_convenio + ", cant_cuotas=" + cant_cuotas + ", monto_total_pend=" + monto_total_pend + ", monto_total_conv=" + monto_total_conv + ", numero_cuota=" + numero_cuota + ", monto=" + monto + ", estado_cuota=" + estado_cuota + ", id_estado_cuota=" + id_estado_cuota + ", flag_cuota_inicial=" + flag_cuota_inicial + '}';
    }
}
