package to;

import java.io.Serializable;

public class TO_Cliente_Nombre_Direccion implements Serializable{
    
    private String idtipodocumentot;
    private String tipodocumento;
    private String idcliente;
    private String nombres;
    private String apellidos;
    private String direccion;
    
    public TO_Cliente_Nombre_Direccion(){}
    
    public void setIdcliente(String idcliente){
        this.idcliente = idcliente;
    }
    public String getIdcliente(){
        return idcliente;
    }
    
    public void setNombres(String nombres){
        this.nombres = nombres;
    }
    public String getNombres(){
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getIdtipodocumentot() {
        return idtipodocumentot;
    }

    public void setIdtipodocumentot(String idtipodocumentot) {
        this.idtipodocumentot = idtipodocumentot;
    }

    public String getTipodocumento() {
        return tipodocumento;
    }

    public void setTipodocumento(String tipodocumento) {
        this.tipodocumento = tipodocumento;
    }
    
}
