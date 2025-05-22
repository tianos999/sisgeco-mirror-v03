/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package to;

/**
 *
 * @author jacostap
 */
public class TO_SuministroParaRedactarCarta {
    private String nombre;
    private String direccion;
    private String codCatastral;
    private Boolean sumiActivo;
    private TO_CartaUsuarioParametros tO_CartaUsuarioParametros;
    public TO_SuministroParaRedactarCarta() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public Boolean getSumiActivo() {
        return sumiActivo;
    }

    public void setSumiActivo(Boolean sumiActivo) {
        this.sumiActivo = sumiActivo;
    }

    public TO_CartaUsuarioParametros gettO_CartaUsuarioParametros() {
        return tO_CartaUsuarioParametros;
    }

    public void settO_CartaUsuarioParametros(TO_CartaUsuarioParametros tO_CartaUsuarioParametros) {
        this.tO_CartaUsuarioParametros = tO_CartaUsuarioParametros;
    }
    
}
