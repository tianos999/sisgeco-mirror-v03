/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "ca_TableBeanBinding_BuscarSolicitud_Fact.getdatosSolic_Fact",
query = "select * from sp_ca_buscar_Solicitud_Fact(?) ",
resultSetMapping = "mappingdatosSolic_Fact")
@SqlResultSetMapping(name = "mappingdatosSolic_Fact", entities = {
    @EntityResult(entityClass = ca_TableBeanBinding_BuscarSolicitud_Fact.class, fields = {
        @FieldResult(name = "num_solicit", column = "num_solicit"),
        @FieldResult(name = "provincia", column = "provincia"),
        @FieldResult(name = "distrito", column = "distrito"),
        @FieldResult(name = "id_tipo_serv", column = "id_tipo_serv"),
        @FieldResult(name = "servicios", column = "servicios"),
        @FieldResult(name = "codigo", column = "codigo"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "tipo_factibilidad", column = "tipo_factibilidad"),
        @FieldResult(name = "estado_pago_recibo", column = "estado_pago_recibo"),
        @FieldResult(name = "genera_facti", column = "genera_facti"),
        @FieldResult(name = "num_oficio", column = "num_oficio"),
        @FieldResult(name = "num_inscripcion", column = "num_inscripcion"),
        @FieldResult(name = "descripcionEstablecimiento", column = "desc_establecimiento"),
        @FieldResult(name = "estadoAtencion", column = "estado_atencion"),
        @FieldResult(name = "idTipoUsoT", column = "id_tipo_uso_t"),
        @FieldResult(name = "descTipoUsoT", column = "desc_tipo_uso_t"),
        @FieldResult(name= "idConexionEspecialT",column="id_conexion_especial_t"),
        @FieldResult(name = "idTipoEdificacionT", column = "id_tipo_edificacion_t"),
        @FieldResult(name = "descTipoEdificacionT", column = "desc_tipo_edificacion_t"),
        @FieldResult(name = "numPredio", column = "num_predio"),
        @FieldResult(name = "montoDeuda", column = "monto_deuda"),
        @FieldResult(name = "idEstadoDeudaT", column = "id_estado_deuda_t"),
        @FieldResult(name = "esConexionMasiva", column = "es_conexion_masiva"),
        @FieldResult(name = "numPredioCM", column = "num_predio_cm")
    })})
public class ca_TableBeanBinding_BuscarSolicitud_Fact implements Serializable {

    @Id
    long num_solicit;
    int provincia;
    int distrito;
    int id_tipo_serv;
    int tipo_factibilidad;
    int estado_pago_recibo;
    String servicios;
    String codigo;
    String nombre;
    String direccion;
    boolean genera_facti;
    Long num_oficio;
    Long num_inscripcion;
    String descripcionEstablecimiento;
    String estadoAtencion;
    private String idConexionEspecialT;
    private String idTipoUsoT;
    private String descTipoUsoT;
    private String idTipoEdificacionT;
    private String descTipoEdificacionT;
    //Sirve para ver si cliente tiene deuda: tb_predio_deuda
    private Long numPredio;
    private BigDecimal montoDeuda;
    private String idEstadoDeudaT;
    private Boolean esConexionMasiva;
    private Long numPredioCM;
    
    public ca_TableBeanBinding_BuscarSolicitud_Fact() {
    }

    public ca_TableBeanBinding_BuscarSolicitud_Fact(long num_solicit, int id_tipo_serv, int tipo_factibilidad, int estado_pago_recibo, String servicios, String codigo, String nombre, String direccion, boolean genera_facti, Long num_oficio) {
        this.num_solicit = num_solicit;
        this.id_tipo_serv = id_tipo_serv;
        this.tipo_factibilidad = tipo_factibilidad;
        this.servicios = servicios;
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.genera_facti = genera_facti;
        this.estado_pago_recibo = estado_pago_recibo;
        this.num_oficio = num_oficio;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public Long getNum_oficio() {
        return num_oficio;
    }

    public void setNum_oficio(Long num_oficio) {
        this.num_oficio = num_oficio;
    }

    public int getDistrito() {
        return distrito;
    }

    public void setDistrito(int distrito) {
        this.distrito = distrito;
    }

    public int getProvincia() {
        return provincia;
    }

    public void setProvincia(int provincia) {
        this.provincia = provincia;
    }

    public int getEstado_pago_recibo() {
        return estado_pago_recibo;
    }

    public void setEstado_pago_recibo(int estado_pago_recibo) {
        this.estado_pago_recibo = estado_pago_recibo;
    }

    public boolean isGenera_facti() {
        return genera_facti;
    }

    public void setGenera_facti(boolean genera_facti) {
        this.genera_facti = genera_facti;
    }

    public int getId_tipo_serv() {
        return id_tipo_serv;
    }

    public void setId_tipo_serv(int id_tipo_serv) {
        this.id_tipo_serv = id_tipo_serv;
    }

    public int getTipo_factibilidad() {
        return tipo_factibilidad;
    }

    public void setTipo_factibilidad(int tipo_factibilidad) {
        this.tipo_factibilidad = tipo_factibilidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getNum_solicit() {
        return num_solicit;
    }

    public void setNum_solicit(long num_solicit) {
        this.num_solicit = num_solicit;
    }

    public String getServicios() {
        return servicios;
    }

    public void setServicios(String servicios) {
        this.servicios = servicios;
    }

    public String getDescripcionEstablecimiento() {
        return descripcionEstablecimiento;
    }

    public void setDescripcionEstablecimiento(String descripcionEstablecimiento) {
        this.descripcionEstablecimiento = descripcionEstablecimiento;
    }

    public void setEstadoAtencion(String estadoAtencion) {
        this.estadoAtencion = estadoAtencion;
    }

    public String getEstadoAtencion() {
        return estadoAtencion;
    }

    public String getIdTipoEdificacionT() {
        return idTipoEdificacionT;
    }

    public void setIdTipoEdificacionT(String idTipoEdificacionT) {
        this.idTipoEdificacionT = idTipoEdificacionT;
    }

    public String getIdTipoUsoT() {
        return idTipoUsoT;
    }

    public void setIdTipoUsoT(String idTipoUsoT) {
        this.idTipoUsoT = idTipoUsoT;
    }

    public String getDescTipoEdificacionT() {
        return descTipoEdificacionT;
    }

    public void setDescTipoEdificacionT(String descTipoEdificacionT) {
        this.descTipoEdificacionT = descTipoEdificacionT;
    }

    public String getDescTipoUsoT() {
        return descTipoUsoT;
    }

    public void setDescTipoUsoT(String descTipoUsoT) {
        this.descTipoUsoT = descTipoUsoT;
    }

    public BigDecimal getMontoDeuda() {
        return montoDeuda;
    }

    public void setMontoDeuda(BigDecimal montoDeuda) {
        this.montoDeuda = montoDeuda;
    }
    
    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public String getIdEstadoDeudaT() {
        return idEstadoDeudaT;
    }

    public void setIdEstadoDeudaT(String idEstadoDeudaT) {
        this.idEstadoDeudaT = idEstadoDeudaT;
    }

    public Boolean getEsConexionMasiva() {
        return esConexionMasiva;
    }

    public void setEsConexionMasiva(Boolean esConexionMasiva) {
        this.esConexionMasiva = esConexionMasiva;
    }

    public Long getNumPredioCM() {
        return numPredioCM;
    }

    public void setNumPredioCM(Long numPredioCM) {
        this.numPredioCM = numPredioCM;
    }
    
    public String getIdConexionEspecialT() {
        return idConexionEspecialT;
}

    public void setIdConexionEspecialT(String idConexionEspecialT) {
        this.idConexionEspecialT = idConexionEspecialT;
    }
}
