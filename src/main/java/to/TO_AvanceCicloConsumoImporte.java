/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbAvanceCicloConsumoImporte;
import comercial.entity.TbAvanceCicloConsumoImportePK;
import helper.Fecha;
import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class TO_AvanceCicloConsumoImporte implements Serializable {

    private String provincia;
    private String distrito;
    private float porcentajeAvance;
    private int avance;
    private TbAvanceCicloConsumoImportePK tbAvanceCicloConsumoImportePK;
    private int total;
    private String horaInicio;
    private String horaFin;

    public TO_AvanceCicloConsumoImporte(TbAvanceCicloConsumoImporte tbAvanceCicloConsumoImporte) {
        this.tbAvanceCicloConsumoImportePK = tbAvanceCicloConsumoImporte.getTbAvanceCicloConsumoImportePK();
        this.total = tbAvanceCicloConsumoImporte.getTotal();
        this.horaInicio = new Fecha(tbAvanceCicloConsumoImporte.getHoraInicio(), Fecha.DATE_FORMAT_NOW).getFecha();
        this.porcentajeAvance = Math.round((tbAvanceCicloConsumoImporte.getAvance() * 100) / tbAvanceCicloConsumoImporte.getTotal());
        this.avance = tbAvanceCicloConsumoImporte.getAvance();
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public int getAvance() {
        return avance;
    }

    public String getDistrito() {
        return distrito;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public float getPorcentajeAvance() {
        return porcentajeAvance;
    }

    public String getProvincia() {
        return provincia;
    }

    public TbAvanceCicloConsumoImportePK getTbAvanceCicloConsumoImportePK() {
        return tbAvanceCicloConsumoImportePK;
    }

    public int getTotal() {
        return total;
    }
}