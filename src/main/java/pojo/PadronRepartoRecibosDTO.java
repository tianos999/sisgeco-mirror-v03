package pojo;

import java.io.Serializable;
import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class PadronRepartoRecibosDTO {
	
	private String numSuministro;
	private String reparto;	
	private String observacion;	
    private String codCatastral;
    private String nombre;
    private String dirección;
    private String codmedidor;
    private String rutas;
    private String resp;
    
    
	public PadronRepartoRecibosDTO(String numSuministro, String reparto, String observacion, String codCatastral,
			String nombre, String dirección, String codmedidor, String rutas, String resp) {
		super();
		this.numSuministro = numSuministro;
		this.reparto = reparto;
		this.observacion = observacion;
		this.codCatastral = codCatastral;
		this.nombre = nombre;
		this.dirección = dirección;
		this.codmedidor = codmedidor;
		this.rutas = rutas;
		this.resp = resp;
	}


	public String getNumSuministro() {
		return numSuministro;
	}
	public void setNumSuministro(String numSuministro) {
		this.numSuministro = numSuministro;
	}

	public String getReparto() {
		return reparto;
	}
	public void setReparto(String reparto) {
		this.reparto = reparto;
	}

	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public String getCodCatastral() {
		return codCatastral;
	}
	public void setCodCatastral(String codCatastral) {
		this.codCatastral = codCatastral;
	}

	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDirección() {
		return dirección;
	}
	public void setDirección(String dirección) {
		this.dirección = dirección;
	}

	public String getCodmedidor() {
		return codmedidor;
	}
	public void setCodmedidor(String codmedidor) {
		this.codmedidor = codmedidor;
	}

	public String getRutas() {
		return rutas;
	}
	public void setRutas(String rutas) {
		this.rutas = rutas;
	}

	public String getResp() {
		return resp;
	}
	public void setResp(String resp) {
		this.resp = resp;
	}

}
