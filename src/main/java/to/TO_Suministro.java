/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author kelly
 */
public class TO_Suministro {

    TO_Predio to_predio;
    TO_Cliente to_cliente;

    /*
    String titularPredio;
    String idCliente;
    String idTipoDocCliente;
    String apPaternoCliente;
    String apMaternoCliente;
    String nombreCliente;
    String telefonoCliente;
    String celularCliente;
     */
    public TO_Cliente getTo_cliente() {
        return to_cliente;
    }

    public void setTo_cliente(TO_Cliente to_cliente) {
        this.to_cliente = to_cliente;
    }

    public TO_Predio getTo_predio() {
        return to_predio;
    }

    public void setTo_predio(TO_Predio to_predio) {
        this.to_predio = to_predio;
    }
}
