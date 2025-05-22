/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author cmop
 */
public class TO_TicketCtaCte {

    private String direccion_predio;
    private String nombre_cliente;
    private String id_cliente;
    private String codigo_catastral;

    public TO_TicketCtaCte() {
    }

    public TO_TicketCtaCte(String direccion_predio, String nombre_cliente, String id_cliente, String codigo_catastral) {
        this.direccion_predio = direccion_predio;
        this.nombre_cliente = nombre_cliente;
        this.id_cliente = id_cliente;
        this.codigo_catastral = codigo_catastral;
    }

    public String getDireccion_predio() {
        return direccion_predio;
    }

    public void setDireccion_predio(String direccion_predio) {
        this.direccion_predio = direccion_predio;
    }

    public String getNombre_cliente() {
        return nombre_cliente;
    }

    public void setNombre_cliente(String nombre_cliente) {
        this.nombre_cliente = nombre_cliente;
    }

    public String getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(String id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getCodigo_catastral() {
        return codigo_catastral;
    }

    public void setCodigo_catastral(String codigo_catastral) {
        this.codigo_catastral = codigo_catastral;
    }

}
