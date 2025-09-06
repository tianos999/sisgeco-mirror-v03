package pojo;

import java.io.Serializable;
import java.math.BigInteger;

import helper.Ses;

/**
 *
 * @author pablojesus
 */
public class EstadoLectura implements Serializable {

  private BigInteger numInscripcion;
  private BigInteger numHistoricoLectura;
  private boolean lecturaFlagCriticada;
  private boolean lecturaFlagFinal;
  private String tipoCritica;

  public EstadoLectura() {}
  
  public EstadoLectura(Long numInscripcion, Long numHistoricoLectura, 
	boolean lecturaFlagCriticada, boolean lecturaFlagFinal, String tipoCritica) {
	  
	this.numInscripcion = Ses.rowLongToBigInt(numInscripcion);
	this.numHistoricoLectura = Ses.rowLongToBigInt(numHistoricoLectura);
	this.lecturaFlagCriticada = lecturaFlagCriticada;
	this.lecturaFlagFinal = lecturaFlagFinal;
	this.tipoCritica = tipoCritica;
  }

  public boolean isLecturaFlagCriticada() {
    return lecturaFlagCriticada;
  }

  public String getTipoCritica() {
    return tipoCritica;
  }

  public void setTipoCritica(String tipoCritica) {
    this.tipoCritica = tipoCritica;
  }

  public void setLecturaFlagCriticada(boolean lecturaFlagCriticada) {
    this.lecturaFlagCriticada = lecturaFlagCriticada;
  }

  public boolean isLecturaFlagFinal() {
    return lecturaFlagFinal;
  }

  public void setLecturaFlagFinal(boolean lecturaFlagFinal) {
    this.lecturaFlagFinal = lecturaFlagFinal;
  }

  public BigInteger getNumHistoricoLectura() {
    return numHistoricoLectura;
  }

  public void setNumHistoricoLectura(BigInteger numHistoricoLectura) {
    this.numHistoricoLectura = numHistoricoLectura;
  }

  public BigInteger getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(BigInteger numInscripcion) {
    this.numInscripcion = numInscripcion;
  }
}
