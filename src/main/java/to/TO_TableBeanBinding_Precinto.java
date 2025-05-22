/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author Martin
 */
public class TO_TableBeanBinding_Precinto {

    private String idPrecinto;
    private String fecha;
    private String motivoCambio;

    public TO_TableBeanBinding_Precinto(String idPrecinto, String fecha, String motivoCambio) {
        this.idPrecinto = idPrecinto;
        this.fecha = fecha;
        this.motivoCambio = motivoCambio;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getIdPrecinto() {
        return idPrecinto;
    }

    public void setIdPrecinto(String idPrecinto) {
        this.idPrecinto = idPrecinto;
    }

    public String getMotivoCambio() {
        return motivoCambio;
    }

    public void setMotivoCambio(String motivoCambio) {
        this.motivoCambio = motivoCambio;
    }
}
