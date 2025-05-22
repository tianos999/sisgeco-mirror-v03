/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Vanessa Velarde Silva
 */
public class AnalisisEstadisticoBean implements Serializable{
    public AnalisisEstadisticoBean(){        
    }

    public AnalisisEstadisticoBean(String num_inscrip, BigDecimal ec1Pt, BigDecimal ec1Pua, Integer ec1T2, Integer ec1T6, BigDecimal ec1M1, BigDecimal ec1B1, BigDecimal ec2M2, BigDecimal ec2PromV, BigDecimal ec2PromT, BigDecimal ec2N, BigDecimal ec2B2, String periodoIniUsuario, String periodoFinUsuario, String descTipoAnalisis) {
        this.num_inscrip = num_inscrip;
        this.ec1Pt = ec1Pt;
        this.ec1Pua = ec1Pua;
        this.ec1T2 = ec1T2;
        this.ec1T6 = ec1T6;
        this.ec1M1 = ec1M1;
        this.ec1B1 = ec1B1;
        this.ec2M2 = ec2M2;
        this.ec2PromV = ec2PromV;
        this.ec2PromT = ec2PromT;
        this.ec2N = ec2N;
        this.ec2B2 = ec2B2;
        this.periodoIniUsuario = periodoIniUsuario;
        this.periodoFinUsuario = periodoFinUsuario;
        this.descTipoAnalisis = descTipoAnalisis;
    }



    public BigDecimal getEc1B1() {
        return ec1B1;
    }

    public void setEc1B1(BigDecimal ec1B1) {
        this.ec1B1 = ec1B1;
    }

    public BigDecimal getEc1M1() {
        return ec1M1;
    }

    public void setEc1M1(BigDecimal ec1M1) {
        this.ec1M1 = ec1M1;
    }

    public BigDecimal getEc1Pt() {
        return ec1Pt;
    }

    public void setEc1Pt(BigDecimal ec1Pt) {
        this.ec1Pt = ec1Pt;
    }

    public BigDecimal getEc1Pua() {
        return ec1Pua;
    }

    public void setEc1Pua(BigDecimal ec1Pua) {
        this.ec1Pua = ec1Pua;
    }

    public Integer getEc1T2() {
        return ec1T2;
    }

    public void setEc1T2(Integer ec1T2) {
        this.ec1T2 = ec1T2;
    }

    public Integer getEc1T6() {
        return ec1T6;
    }

    public void setEc1T6(Integer ec1T6) {
        this.ec1T6 = ec1T6;
    }

    public BigDecimal getEc2B2() {
        return ec2B2;
    }

    public void setEc2B2(BigDecimal ec2B2) {
        this.ec2B2 = ec2B2;
    }

    public BigDecimal getEc2M2() {
        return ec2M2;
    }

    public void setEc2M2(BigDecimal ec2M2) {
        this.ec2M2 = ec2M2;
    }

    public BigDecimal getEc2N() {
        return ec2N;
    }

    public void setEc2N(BigDecimal ec2N) {
        this.ec2N = ec2N;
    }

    public BigDecimal getEc2PromT() {
        return ec2PromT;
    }

    public void setEc2PromT(BigDecimal ec2PromT) {
        this.ec2PromT = ec2PromT;
    }

    public BigDecimal getEc2PromV() {
        return ec2PromV;
    }

    public void setEc2PromV(BigDecimal ec2PromV) {
        this.ec2PromV = ec2PromV;
    }

    public String getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(String num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public String getPeriodoFinUsuario() {
        return periodoFinUsuario;
    }

    public void setPeriodoFinUsuario(String periodoFinUsuario) {
        this.periodoFinUsuario = periodoFinUsuario;
    }

    public String getPeriodoIniUsuario() {
        return periodoIniUsuario;
    }

    public void setPeriodoIniUsuario(String periodoIniUsuario) {
        this.periodoIniUsuario = periodoIniUsuario;
    }

    public String getDescTipoAnalisis() {
        return descTipoAnalisis;
    }

    public void setDescTipoAnalisis(String descTipoAnalisis) {
        this.descTipoAnalisis = descTipoAnalisis;
    }


    private String num_inscrip;
    private BigDecimal ec1Pt;
    private BigDecimal ec1Pua;
    private Integer ec1T2;
    private Integer ec1T6;
    private BigDecimal ec1M1;
    private BigDecimal ec1B1;
    private BigDecimal ec2M2;
    private BigDecimal ec2PromV;
    private BigDecimal ec2PromT;
    private BigDecimal ec2N;
    private BigDecimal ec2B2;    
    private String periodoIniUsuario;
    private String periodoFinUsuario;
    private String descTipoAnalisis;
}
