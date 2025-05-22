/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package alertas.to;

/**
 *
 * @author martin
 */
public class TO_Mensaje_Usuario {

    private Long id;
    private String id_usuario_origen;
    private String nombre_usuario_origen;
    private String id_usuario_destino;
    private Integer id_tipo;
    private Boolean estado_pendiente_lectura;
    private String mensaje;
    private String dia;
    private String hora;

    public TO_Mensaje_Usuario() {
    }

    public TO_Mensaje_Usuario(Long id, String id_usuario_origen, String nombre_usuario_origen, String id_usuario_destino, Integer id_tipo, Boolean estado_pendiente_lectura, String mensaje, String dia, String hora) {
        this.id = id;
        this.id_usuario_origen = id_usuario_origen;
        this.nombre_usuario_origen = nombre_usuario_origen;
        this.id_usuario_destino = id_usuario_destino;
        this.id_tipo = id_tipo;
        this.estado_pendiente_lectura = estado_pendiente_lectura;
        this.mensaje = mensaje;
        this.dia = dia;
        this.hora = hora;
    }

    public Boolean getEstado_pendiente_lectura() {
        return estado_pendiente_lectura;
    }

    public void setEstado_pendiente_lectura(Boolean estado_pendiente_lectura) {
        this.estado_pendiente_lectura = estado_pendiente_lectura;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getId_tipo() {
        return id_tipo;
    }

    public void setId_tipo(Integer id_tipo) {
        this.id_tipo = id_tipo;
    }

    public String getId_usuario_destino() {
        return id_usuario_destino;
    }

    public void setId_usuario_destino(String id_usuario_destino) {
        this.id_usuario_destino = id_usuario_destino;
    }

    public String getId_usuario_origen() {
        return id_usuario_origen;
    }

    public void setId_usuario_origen(String id_usuario_origen) {
        this.id_usuario_origen = id_usuario_origen;
    }

    public String getNombre_usuario_origen() {
        return nombre_usuario_origen;
    }

    public void setNombre_usuario_origen(String nombre_usuario_origen) {
        this.nombre_usuario_origen = nombre_usuario_origen;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }
}
