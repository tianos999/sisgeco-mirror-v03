/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Pk
 */
public class SolicitudConvenio {

    private Long num_solicitud;
    private Long num_inscripcion;
    //NUEVOS CAMPOS PARA TITULAR
    private String id_tipo_documento_titular_t;
    private String id_titular;    
    private String nombre_titular;
    private String apellido_paterno_titular;
    private String apellido_materno_titular;        
    
    private String nombre_completo_titular;
    private Integer id_provincia;
    private Integer id_distrito;
    private String direccion_predio;
    private Date fecha_registro;
    private Date fecha_confirmacion;
    private Date fecha_anulacion;
    private String id_usuario_registro;
    private String id_usuario_anulacion;
    private String motivo_anulacion;
    
    private String id_estado_atencion_t;    
    private String id_tipo_solicitante_convenio_t;
    
    private String id_tipo_documento_solicitante_t;
    private String digito_verificador_solicitante;
    private String id_solicitante;    
    private String nombre_solicitante;
    private String apellido_paterno_solicitante;
    private String apellido_materno_solicitante;
    private String nombre_completo_solicitante;
    private String direccion_solicitante;
    private String telefono_celular_solicitante;
    private String telefono_fijo_solicitante;
    private String email_solicitante;    
    
    private String id_tipo_documento_representante_t;
    private String id_representante;    
    private String digito_verificador_representante;
    private String nombre_representante;
    private String apellido_paterno_representante;
    private String apellido_materno_representante;
    private String nombre_completo_representante;
    private String direccion_representante;
    private String telefono_celular_representante;
    private String telefono_fijo_representante;
    private String email_representante;    
    
    private String id_tipo_convenio_t;
    private String id_tipo_filiacion_t;
    private String filiacion_otro;
    private Integer id_corr_categoria;
    private BigDecimal tam;    
    private BigDecimal tasa;
    private Long id_corr_convenio_anterior;
    private BigDecimal monto_convenio_anterior;
    private Integer num_recibos;
    private BigDecimal monto_total_recibos;
    private BigDecimal min_cuota_inicial;
    private Integer max_num_cuotas;       
    private BigDecimal monto_cuota_inicial;
    private BigDecimal monto_saldo;
    private Integer num_cuotas;
    private BigDecimal monto_cuota;  
    private BigDecimal monto_cuota_fija;          
    private Integer num_documentos_adjuntos;
    private Boolean flag_suministro_tiene_descuadre_cc;
    private String observacion;
    private boolean flag_acepta_notificado_email;    
    private boolean flag_solicita_facilidades_pago;    
    private String token_confirmacion;
    private Boolean flag_confirmado;
    private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;
    private List<Long> listaRecibos;

    public SolicitudConvenio() {
    }

    public Long getNum_solicitud() {
        return num_solicitud;
    }

    public void setNum_solicitud(Long num_solicitud) {
        this.num_solicitud = num_solicitud;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public String getId_tipo_documento_titular_t() {
        return id_tipo_documento_titular_t;
    }

    public void setId_tipo_documento_titular_t(String id_tipo_documento_titular_t) {
        this.id_tipo_documento_titular_t = id_tipo_documento_titular_t;
    }

    public String getId_titular() {
        return id_titular;
    }

    public void setId_titular(String id_titular) {
        this.id_titular = id_titular;
    }

    public String getNombre_titular() {
        return nombre_titular;
    }

    public void setNombre_titular(String nombre_titular) {
        this.nombre_titular = nombre_titular;
    }

    public String getApellido_paterno_titular() {
        return apellido_paterno_titular;
    }

    public void setApellido_paterno_titular(String apellido_paterno_titular) {
        this.apellido_paterno_titular = apellido_paterno_titular;
    }

    public String getApellido_materno_titular() {
        return apellido_materno_titular;
    }

    public void setApellido_materno_titular(String apellido_materno_titular) {
        this.apellido_materno_titular = apellido_materno_titular;
    }
    
    public String getNombre_completo_titular() {
        return nombre_completo_titular;
    }

    public void setNombre_completo_titular(String nombre_completo_titular) {
        this.nombre_completo_titular = nombre_completo_titular;
    }
    
    public Integer getId_provincia() {
        return id_provincia;
    }

    public void setId_provincia(Integer id_provincia) {
        this.id_provincia = id_provincia;
    }

    public Integer getId_distrito() {
        return id_distrito;
    }

    public void setId_distrito(Integer id_distrito) {
        this.id_distrito = id_distrito;
    }

    public String getDireccion_predio() {
        return direccion_predio;
    }

    public void setDireccion_predio(String direccion_predio) {
        this.direccion_predio = direccion_predio;
    }

    public Date getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(Date fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public Date getFecha_confirmacion() {
        return fecha_confirmacion;
    }

    public void setFecha_confirmacion(Date fecha_confirmacion) {
        this.fecha_confirmacion = fecha_confirmacion;
    }

    public Date getFecha_anulacion() {
        return fecha_anulacion;
    }

    public void setFecha_anulacion(Date fecha_anulacion) {
        this.fecha_anulacion = fecha_anulacion;
    }
    
    public String getId_estado_atencion_t() {
        return id_estado_atencion_t;
    }

    public void setId_estado_atencion_t(String id_estado_atencion_t) {
        this.id_estado_atencion_t = id_estado_atencion_t;
    }
    
    public String getId_usuario_registro() {
        return id_usuario_registro;
    }

    public void setId_usuario_registro(String id_usuario_registro) {
        this.id_usuario_registro = id_usuario_registro;
    }

    public String getId_usuario_anulacion() {
        return id_usuario_anulacion;
    }

    public void setId_usuario_anulacion(String id_usuario_anulacion) {
        this.id_usuario_anulacion = id_usuario_anulacion;
    }

    public String getMotivo_anulacion() {
        return motivo_anulacion;
    }

    public void setMotivo_anulacion(String motivo_anulacion) {
        this.motivo_anulacion = motivo_anulacion;
    }
    
    public String getId_tipo_solicitante_convenio_t() {
        return id_tipo_solicitante_convenio_t;
    }

    public void setId_tipo_solicitante_convenio_t(String id_tipo_solicitante_convenio_t) {
        this.id_tipo_solicitante_convenio_t = id_tipo_solicitante_convenio_t;
    }

    public String getId_tipo_documento_solicitante_t() {
        return id_tipo_documento_solicitante_t;
    }

    public void setId_tipo_documento_solicitante_t(String id_tipo_documento_solicitante_t) {
        this.id_tipo_documento_solicitante_t = id_tipo_documento_solicitante_t;
    }

    public String getDigito_verificador_solicitante() {
        return digito_verificador_solicitante;
    }

    public void setDigito_verificador_solicitante(String digito_verificador_solicitante) {
        this.digito_verificador_solicitante = digito_verificador_solicitante;
    }
    
    public String getId_solicitante() {
        return id_solicitante;
    }

    public void setId_solicitante(String id_solicitante) {
        this.id_solicitante = id_solicitante;
    }

    public String getNombre_solicitante() {
        return nombre_solicitante;
    }

    public void setNombre_solicitante(String nombre_solicitante) {
        this.nombre_solicitante = nombre_solicitante;
    }

    public String getApellido_paterno_solicitante() {
        return apellido_paterno_solicitante;
    }

    public void setApellido_paterno_solicitante(String apellido_paterno_solicitante) {
        this.apellido_paterno_solicitante = apellido_paterno_solicitante;
    }

    public String getApellido_materno_solicitante() {
        return apellido_materno_solicitante;
    }

    public void setApellido_materno_solicitante(String apellido_materno_solicitante) {
        this.apellido_materno_solicitante = apellido_materno_solicitante;
    }

    public String getNombre_completo_solicitante() {
        return nombre_completo_solicitante;
    }

    public void setNombre_completo_solicitante(String nombre_completo_solicitante) {
        this.nombre_completo_solicitante = nombre_completo_solicitante;
    }

    public String getDireccion_solicitante() {
        return direccion_solicitante;
    }

    public void setDireccion_solicitante(String direccion_solicitante) {
        this.direccion_solicitante = direccion_solicitante;
    }

    public String getTelefono_celular_solicitante() {
        return telefono_celular_solicitante;
    }

    public void setTelefono_celular_solicitante(String telefono_celular_solicitante) {
        this.telefono_celular_solicitante = telefono_celular_solicitante;
    }

    public String getTelefono_fijo_solicitante() {
        return telefono_fijo_solicitante;
    }

    public void setTelefono_fijo_solicitante(String telefono_fijo_solicitante) {
        this.telefono_fijo_solicitante = telefono_fijo_solicitante;
    }
        
    public String getEmail_solicitante() {
        return email_solicitante;
    }

    public void setEmail_solicitante(String email_solicitante) {
        this.email_solicitante = email_solicitante;
    }    

    public String getId_tipo_documento_representante_t() {
        return id_tipo_documento_representante_t;
    }

    public void setId_tipo_documento_representante_t(String id_tipo_documento_representante_t) {
        this.id_tipo_documento_representante_t = id_tipo_documento_representante_t;
    }

    public String getId_representante() {
        return id_representante;
    }

    public void setId_representante(String id_representante) {
        this.id_representante = id_representante;
    }

    public String getDigito_verificador_representante() {
        return digito_verificador_representante;
    }

    public void setDigito_verificador_representante(String digito_verificador_representante) {
        this.digito_verificador_representante = digito_verificador_representante;
    }
    
    public String getNombre_representante() {
        return nombre_representante;
    }

    public void setNombre_representante(String nombre_representante) {
        this.nombre_representante = nombre_representante;
    }

    public String getApellido_paterno_representante() {
        return apellido_paterno_representante;
    }

    public void setApellido_paterno_representante(String apellido_paterno_representante) {
        this.apellido_paterno_representante = apellido_paterno_representante;
    }

    public String getApellido_materno_representante() {
        return apellido_materno_representante;
    }

    public void setApellido_materno_representante(String apellido_materno_representante) {
        this.apellido_materno_representante = apellido_materno_representante;
    }

    public String getNombre_completo_representante() {
        return nombre_completo_representante;
    }

    public void setNombre_completo_representante(String nombre_completo_representante) {
        this.nombre_completo_representante = nombre_completo_representante;
    }

    public String getDireccion_representante() {
        return direccion_representante;
    }

    public void setDireccion_representante(String direccion_representante) {
        this.direccion_representante = direccion_representante;
    }        

    public String getTelefono_celular_representante() {
        return telefono_celular_representante;
    }

    public void setTelefono_celular_representante(String telefono_celular_representante) {
        this.telefono_celular_representante = telefono_celular_representante;
    }

    public String getTelefono_fijo_representante() {
        return telefono_fijo_representante;
    }

    public void setTelefono_fijo_representante(String telefono_fijo_representante) {
        this.telefono_fijo_representante = telefono_fijo_representante;
    }
    
    public String getEmail_representante() {
        return email_representante;
    }

    public void setEmail_representante(String email_representante) {
        this.email_representante = email_representante;
    }    

    public String getId_tipo_convenio_t() {
        return id_tipo_convenio_t;
    }

    public void setId_tipo_convenio_t(String id_tipo_convenio_t) {
        this.id_tipo_convenio_t = id_tipo_convenio_t;
    }

    public String getId_tipo_filiacion_t() {
        return id_tipo_filiacion_t;
    }

    public void setId_tipo_filiacion_t(String id_tipo_filiacion_t) {
        this.id_tipo_filiacion_t = id_tipo_filiacion_t;
    }

    public String getFiliacion_otro() {
        return filiacion_otro;
    }

    public void setFiliacion_otro(String filiacion_otro) {
        this.filiacion_otro = filiacion_otro;
    }

    public Integer getId_corr_categoria() {
        return id_corr_categoria;
    }

    public void setId_corr_categoria(Integer id_corr_categoria) {
        this.id_corr_categoria = id_corr_categoria;
    }

    public BigDecimal getTam() {
        return tam;
    }

    public void setTam(BigDecimal tam) {
        this.tam = tam;
    }
    
    public BigDecimal getTasa() {
        return tasa;
    }

    public void setTasa(BigDecimal tasa) {
        this.tasa = tasa;
    }

    public Long getId_corr_convenio_anterior() {
        return id_corr_convenio_anterior;
    }

    public void setId_corr_convenio_anterior(Long id_corr_convenio_anterior) {
        this.id_corr_convenio_anterior = id_corr_convenio_anterior;
    }

    public BigDecimal getMonto_convenio_anterior() {
        return monto_convenio_anterior;
    }

    public void setMonto_convenio_anterior(BigDecimal monto_convenio_anterior) {
        this.monto_convenio_anterior = monto_convenio_anterior;
    }

    public Integer getNum_recibos() {
        return num_recibos;
    }

    public void setNum_recibos(Integer num_recibos) {
        this.num_recibos = num_recibos;
    }

    public BigDecimal getMonto_total_recibos() {
        return monto_total_recibos;
    }

    public void setMonto_total_recibos(BigDecimal monto_total_recibos) {
        this.monto_total_recibos = monto_total_recibos;
    }

    public BigDecimal getMin_cuota_inicial() {
        return min_cuota_inicial;
    }

    public void setMin_cuota_inicial(BigDecimal min_cuota_inicial) {
        this.min_cuota_inicial = min_cuota_inicial;
    }
    
    public Integer getMax_num_cuotas() {
        return max_num_cuotas;
    }

    public void setMax_num_cuotas(Integer max_num_cuotas) {
        this.max_num_cuotas = max_num_cuotas;
    }

    public BigDecimal getMonto_cuota_inicial() {
        return monto_cuota_inicial;
    }

    public void setMonto_cuota_inicial(BigDecimal monto_cuota_inicial) {
        this.monto_cuota_inicial = monto_cuota_inicial;
    }
    
    public BigDecimal getMonto_saldo() {
        return monto_saldo;
    }

    public void setMonto_saldo(BigDecimal monto_saldo) {
        this.monto_saldo = monto_saldo;
    }

    public Integer getNum_cuotas() {
        return num_cuotas;
    }

    public void setNum_cuotas(Integer num_cuotas) {
        this.num_cuotas = num_cuotas;
    }

    public BigDecimal getMonto_cuota() {
        return monto_cuota;
    }

    public void setMonto_cuota(BigDecimal monto_cuota) {
        this.monto_cuota = monto_cuota;
    }

    public BigDecimal getMonto_cuota_fija() {
        return monto_cuota_fija;
    }

    public void setMonto_cuota_fija(BigDecimal monto_cuota_fija) {
        this.monto_cuota_fija = monto_cuota_fija;
    }    

    public Integer getNum_documentos_adjuntos() {
        return num_documentos_adjuntos;
    }

    public void setNum_documentos_adjuntos(Integer num_documentos_adjuntos) {
        this.num_documentos_adjuntos = num_documentos_adjuntos;
    }

    public Boolean getFlag_suministro_tiene_descuadre_cc() {
        return flag_suministro_tiene_descuadre_cc;
    }

    public void setFlag_suministro_tiene_descuadre_cc(Boolean flag_suministro_tiene_descuadre_cc) {
        this.flag_suministro_tiene_descuadre_cc = flag_suministro_tiene_descuadre_cc;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }   

    public boolean getFlag_acepta_notificado_email() {
        return flag_acepta_notificado_email;
    }

    public void setFlag_acepta_notificado_email(boolean flag_acepta_notificado_email) {
        this.flag_acepta_notificado_email = flag_acepta_notificado_email;
    }

    public boolean getFlag_solicita_facilidades_pago() {
        return flag_solicita_facilidades_pago;
    }

    public void setFlag_solicita_facilidades_pago(boolean flag_solicita_facilidades_pago) {
        this.flag_solicita_facilidades_pago = flag_solicita_facilidades_pago;
    }
    
    public String getToken_confirmacion() {
        return token_confirmacion;
    }

    public void setToken_confirmacion(String token_confirmacion) {
        this.token_confirmacion = token_confirmacion;
    }
    
    public Boolean getFlag_confirmado() {
        return flag_confirmado;
    }

    public void setFlag_confirmado(Boolean flag_confirmado) {
        this.flag_confirmado = flag_confirmado;
    }
    
    public List<DatosDocumentosAdjuntos> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }

    public List<Long> getListaRecibos() {
        return listaRecibos;
    }

    public void setListaRecibos(List<Long> listaRecibos) {
        this.listaRecibos = listaRecibos;
    }    
}
