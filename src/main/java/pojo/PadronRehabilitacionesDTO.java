package pojo;

import java.io.Serializable;
import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class PadronRehabilitacionesDTO {
	
	
	private Long numPrograma;
	private String it;
	private Date fecprogramada;
	private String codCatastral;	
	private Long numSuministro;
	private String nomCliente;
    private String dirección;
    private String est;
    private String sit;
    private String medidor;
    private String deuda;
    private String meses;
    private String accionCob;
    private String mes;
    private String año;
    private String tipo;
    
    
    
	public PadronRehabilitacionesDTO(Long numPrograma, String it, Date fecprogramada, String codCatastral,
			Long numSuministro, String nomCliente, String dirección, String est, String sit, String medidor,
			String deuda, String meses, String accionCob, String mes, String año, String tipo) {
		super();
		this.numPrograma = numPrograma;
		this.it = it;
		this.fecprogramada = fecprogramada;
		this.codCatastral = codCatastral;
		this.numSuministro = numSuministro;
		this.nomCliente = nomCliente;
		this.dirección = dirección;
		this.est = est;
		this.sit = sit;
		this.medidor = medidor;
		this.deuda = deuda;
		this.meses = meses;
		this.accionCob = accionCob;
		this.mes = mes;
		this.año = año;
		this.tipo = tipo;
	}



	public Long getNumPrograma() {
		return numPrograma;
	}



	public void setNumPrograma(Long numPrograma) {
		this.numPrograma = numPrograma;
	}



	public String getIt() {
		return it;
	}



	public void setIt(String it) {
		this.it = it;
	}



	public Date getFecprogramada() {
		return fecprogramada;
	}



	public void setFecprogramada(Date fecprogramada) {
		this.fecprogramada = fecprogramada;
	}



	public String getCodCatastral() {
		return codCatastral;
	}



	public void setCodCatastral(String codCatastral) {
		this.codCatastral = codCatastral;
	}



	public Long getNumSuministro() {
		return numSuministro;
	}



	public void setNumSuministro(Long numSuministro) {
		this.numSuministro = numSuministro;
	}



	public String getNomCliente() {
		return nomCliente;
	}



	public void setNomCliente(String nomCliente) {
		this.nomCliente = nomCliente;
	}



	public String getDirección() {
		return dirección;
	}



	public void setDirección(String dirección) {
		this.dirección = dirección;
	}



	public String getEst() {
		return est;
	}



	public void setEst(String est) {
		this.est = est;
	}



	public String getSit() {
		return sit;
	}



	public void setSit(String sit) {
		this.sit = sit;
	}



	public String getMedidor() {
		return medidor;
	}



	public void setMedidor(String medidor) {
		this.medidor = medidor;
	}



	public String getDeuda() {
		return deuda;
	}



	public void setDeuda(String deuda) {
		this.deuda = deuda;
	}



	public String getMeses() {
		return meses;
	}



	public void setMeses(String meses) {
		this.meses = meses;
	}



	public String getAccionCob() {
		return accionCob;
	}



	public void setAccionCob(String accionCob) {
		this.accionCob = accionCob;
	}



	public String getMes() {
		return mes;
	}



	public void setMes(String mes) {
		this.mes = mes;
	}



	public String getAño() {
		return año;
	}



	public void setAño(String año) {
		this.año = año;
	}



	public String getTipo() {
		return tipo;
	}



	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
    
    
	
	
	

}
