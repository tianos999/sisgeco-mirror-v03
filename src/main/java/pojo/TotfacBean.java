/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;

/**
 *
 * @author Vanessa Velarde Silva
 */
public class TotfacBean implements Serializable{

    public TotfacBean(String inscrinrx, String preregiox, String prezonx, String presectox, String premzn, String prelote, String presublote, String mes, String ano, String fmedidor, String fcodlec, String fconsumo, String volrefa) {
        this.inscrinrx = inscrinrx;
        this.preregiox = preregiox;
        this.prezonx = prezonx;
        this.presectox = presectox;
        this.premzn = premzn;
        this.prelote = prelote;
        this.presublote = presublote;
        this.mes = mes;
        this.ano = ano;
        this.fmedidor = fmedidor;
        this.fcodlec = fcodlec;
        this.fconsumo = fconsumo;
        this.volrefa = volrefa;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public String getFcodlec() {
        return fcodlec;
    }

    public void setFcodlec(String fcodlec) {
        this.fcodlec = fcodlec;
    }

    public String getFconsumo() {
        return fconsumo;
    }

    public void setFconsumo(String fconsumo) {
        this.fconsumo = fconsumo;
    }

    public String getFmedidor() {
        return fmedidor;
    }

    public void setFmedidor(String fmedidor) {
        this.fmedidor = fmedidor;
    }

    public String getInscrinrx() {
        return inscrinrx;
    }

    public void setInscrinrx(String inscrinrx) {
        this.inscrinrx = inscrinrx;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public String getPrelote() {
        return prelote;
    }

    public void setPrelote(String prelote) {
        this.prelote = prelote;
    }

    public String getPremzn() {
        return premzn;
    }

    public void setPremzn(String premzn) {
        this.premzn = premzn;
    }

    public String getPreregiox() {
        return preregiox;
    }

    public void setPreregiox(String preregiox) {
        this.preregiox = preregiox;
    }

    public String getPresectox() {
        return presectox;
    }

    public void setPresectox(String presectox) {
        this.presectox = presectox;
    }

    public String getPresublote() {
        return presublote;
    }

    public void setPresublote(String presublote) {
        this.presublote = presublote;
    }

    public String getPrezonx() {
        return prezonx;
    }

    public void setPrezonx(String prezonx) {
        this.prezonx = prezonx;
    }

    public String getVolrefa() {
        return volrefa;
    }

    public void setVolrefa(String volrefa) {
        this.volrefa = volrefa;
    }
    
    private String inscrinrx;
    private String preregiox;
    private String prezonx;
    private String presectox;
    private String premzn;
    private String prelote;
    private String presublote;
    private String mes;
    private String ano;
    private String fmedidor;
    private String fcodlec;
    private String fconsumo;
    private String volrefa;
}
