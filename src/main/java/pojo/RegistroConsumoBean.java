/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author Vanessa Velarde Silva
 */
public class RegistroConsumoBean implements Serializable{
                    
    private BigInteger num_inscripcion;
    private String ano;
    private String mes;
    private Double consumo;
    private String id_medidor;
    private String categoria;

    public RegistroConsumoBean() {
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public Double getConsumo() {
        return consumo;
    }

    public void setConsumo(Double consumo) {
        this.consumo = consumo;
    }

    

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public BigInteger getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(BigInteger num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getId_medidor() {
        return id_medidor;
    }

    public void setId_medidor(String id_medidor) {
        this.id_medidor = id_medidor;
    }

}
