/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package to;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class TO_BancoEmpresaCtaCte implements Serializable{

    public TO_BancoEmpresaCtaCte() {
    }

    public Long getIdBancoEmpresaCtaCte() {
        return idBancoEmpresaCtaCte;
    }

    public void setIdBancoEmpresaCtaCte(Long idBancoEmpresaCtaCte) {
        this.idBancoEmpresaCtaCte = idBancoEmpresaCtaCte;
    }

    public Long getIdBancoEmpresa() {
        return idBancoEmpresa;
    }

    public void setIdBancoEmpresa(Long idBancoEmpresa) {
        this.idBancoEmpresa = idBancoEmpresa;
    }

    public String getNumeroCtaCte() {
        return numeroCtaCte;
    }

    public void setNumeroCtaCte(String numeroCtaCte) {
        this.numeroCtaCte = numeroCtaCte;
    }

    public String getNumeroCtaContable() {
        return numeroCtaContable;
    }

    public void setNumeroCtaContable(String numeroCtaContable) {
        this.numeroCtaContable = numeroCtaContable;
    }
    
    private Long idBancoEmpresaCtaCte;
    private Long idBancoEmpresa;
    private String numeroCtaCte;
    private String numeroCtaContable;
}
