package recaudacion.bancos.modelo.registros;

import java.util.Date;

/**
 *
 * @author Cmop
 */
public class RegistroInterpretadoTelefonica extends RegistroInterpretado {

	private Date fechaVencimiento;
	private Date fechaFacturacion;
	private Double nImPago;
	private Double nImpMora;

	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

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

	public void setFechaFacturacion(Date fechaFacturacion) {
		this.fechaFacturacion = fechaFacturacion;
	}

	public Date getFechaFacturacion() {
		return fechaFacturacion;
	}

}
