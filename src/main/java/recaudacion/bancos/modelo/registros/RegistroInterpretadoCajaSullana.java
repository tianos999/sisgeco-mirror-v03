/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.bancos.modelo.registros;

/**
 *
 * @author Administrador
 */
public class RegistroInterpretadoCajaSullana extends RegistroInterpretado{
    
    private Double nImPago;
    private Double nImpMora;
    private String nombreUsuario;
    private String numOperacion;
    private Integer numAgencia;

    public Double getnImPago() {
        return nImPago;
    }

    public void setnImPago(Double nImPago) {
        this.nImPago = nImPago;
    }

    public Double getnImpMora() {
        return nImpMora;
    }

    public void setnImpMora(Double nImpMora) {
        this.nImpMora = nImpMora;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public Integer getNumAgencia() {
        return numAgencia;
    }

    public void setNumAgencia(Integer numAgencia) {
        this.numAgencia = numAgencia;
    }

    public String getNumOperacion() {
        return numOperacion;
    }

    public void setNumOperacion(String numOperacion) {
        this.numOperacion = numOperacion;
    }
    
}
