/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbPeriodo;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author pablojesus
 */
public class TO_ConsultaAvanceConsumoImporte implements Serializable {

    private List<TO_AvanceCicloConsumoImporte> avanceCicloConsumoImportes;
    private boolean exito;
    private String mensaje;
    private TbPeriodo periodo;

    public TO_ConsultaAvanceConsumoImporte() {
    }

    public void setAvanceCicloConsumoImportes(List<TO_AvanceCicloConsumoImporte> avanceCicloConsumoImportes) {
        this.avanceCicloConsumoImportes = avanceCicloConsumoImportes;
    }

    public List<TO_AvanceCicloConsumoImporte> getAvanceCicloConsumoImportes() {
        return avanceCicloConsumoImportes;
    }

    public boolean isExito() {
        return exito;
    }

    public void setExito(boolean exito) {
        this.exito = exito;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public TbPeriodo getPeriodo() {
        return periodo;
    }

    public void setPeriodo(TbPeriodo periodo) {
        this.periodo = periodo;
    }
}
