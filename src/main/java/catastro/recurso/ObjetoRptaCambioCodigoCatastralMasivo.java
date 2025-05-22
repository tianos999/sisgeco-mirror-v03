/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package catastro.recurso;

/**
 *
 * @author cesar
 */
public class ObjetoRptaCambioCodigoCatastralMasivo {
    private long numinscripcion;
    private String motivo;
    private String nuevoCodigoCatastral;

    public String getNuevoCodigoCatastral() {
        return nuevoCodigoCatastral;
    }

    public String getMotivo() {
        return motivo;
    }

    public long getNuminscripcion() {
        return numinscripcion;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public void setNuevoCodigoCatastral(String nuevoCodigoCatastral) {
        this.nuevoCodigoCatastral = nuevoCodigoCatastral;
    }

    public void setNuminscripcion(long numinscripcion) {
        this.numinscripcion = numinscripcion;
    }

    public ObjetoRptaCambioCodigoCatastralMasivo() {
    }

    public ObjetoRptaCambioCodigoCatastralMasivo(long numinscripcion, String motivo, String nuevoCodigoCatastral) {
        this.numinscripcion = numinscripcion;
        this.motivo = motivo;
        this.nuevoCodigoCatastral = nuevoCodigoCatastral;
    }
}