/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import org.springframework.beans.factory.annotation.Autowired;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author USUARIO
 */
public class ScriptletFuncionesGenerales {
    @Autowired
    private ServicioUsuario servicioUsuario;
        
    public String getUsuarioSupervisor(String dniUsuario, int tipoFormato){
        String usuarioSupervisor="";
        TbUsuario tbUsuario = servicioUsuario.getUsuario(dniUsuario);
        if(tbUsuario.getIdSupervisor() != null){
            TbUsuario tbUsuarioSupervisor = servicioUsuario.getUsuario(tbUsuario.getIdSupervisor());
            if(tipoFormato==1) usuarioSupervisor = tbUsuarioSupervisor.getIdUsuario();
            if(tipoFormato==2) usuarioSupervisor = tbUsuarioSupervisor.getNombreCalculado();
            if(tipoFormato==3) usuarioSupervisor = tbUsuarioSupervisor.getIdUsuario() + " - " + tbUsuarioSupervisor.getNombreCalculado();
        }else{
            if(tipoFormato==1) usuarioSupervisor = tbUsuario.getIdUsuario();
            if(tipoFormato==2) usuarioSupervisor = tbUsuario.getNombreCalculado();
            if(tipoFormato==3) usuarioSupervisor = tbUsuario.getIdUsuario() + " - " + tbUsuario.getNombreCalculado();
        }
        return usuarioSupervisor;             
    }
    
}
