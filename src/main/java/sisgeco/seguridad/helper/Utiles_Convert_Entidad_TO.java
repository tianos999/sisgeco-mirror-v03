/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.helper;

import java.util.ArrayList;
import java.util.List;

import sisgeco.seguridad.entity.TbDetalleUsuarioRol;
import sisgeco.seguridad.entity.TbRolesPredeterminados;
import sisgeco.seguridad.entity.TbRolesPredeterminadosRoles;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.enumeracion.TipoUsuario;
import sisgeco.seguridad.pojo.RolPredeterminado_TO;
import sisgeco.seguridad.pojo.RolPredeterminadosRoles_TO;
import sisgeco.seguridad.pojo.UsuarioPojo;
import sisgeco.seguridad.pojo.UsuarioRol;

/**
 *
 * @author cristina
 */
public class Utiles_Convert_Entidad_TO {

    public static RolPredeterminado_TO convierteRolPredeterminadoATO(TbRolesPredeterminados tbrp) {
        RolPredeterminado_TO rpta = new RolPredeterminado_TO();
        rpta.setNumRolPredeterminado(tbrp.getNumRolPredeterminado());
        rpta.setDescripcion(tbrp.getDescripcion());
        return rpta;
    }

    public static ArrayList<RolPredeterminadosRoles_TO> convierteRolPredeterminadoRolesATO(List<TbRolesPredeterminadosRoles> tbrpr) {
        ArrayList<RolPredeterminadosRoles_TO> respuesta = new ArrayList<RolPredeterminadosRoles_TO>();

        for (int i = 0; i < tbrpr.size(); i++) {
            RolPredeterminadosRoles_TO myRolPredeterminadosRoles_TO = new RolPredeterminadosRoles_TO();
            myRolPredeterminadosRoles_TO.setNumRol(tbrpr.get(i).getTbRolesPredeterminadosRolesPK().getNumRol());
            myRolPredeterminadosRoles_TO.setNumRolPredeterminado(tbrpr.get(i).getTbRolesPredeterminadosRolesPK().getNumRolPredeterminado());
            myRolPredeterminadosRoles_TO.setDescripcionRol(tbrpr.get(i).getTbRoles().getDescripcion());
            System.out.println("toStringRolPREdeterminado" + myRolPredeterminadosRoles_TO.toString());
            respuesta.add(myRolPredeterminadosRoles_TO);
        }
        System.out.println("size de convierte " + respuesta.size());
        return respuesta;
    }

    public static UsuarioPojo convertirTbUsuario(TbUsuario tbUsuario) {
        String defaPass = "1Rf8z_hW5p7";
        UsuarioPojo user = new UsuarioPojo();
        String idTipoUsuario = String.valueOf(tbUsuario.getIdTipoUsuario());
        TipoUsuario tipoUsuario = TipoUsuario.getTipoUsuario(idTipoUsuario);

        user.setIdUsuario(tbUsuario.getIdUsuario());
        user.setTipoUsuario(tipoUsuario.toTO_ObjetoTipo());
        user.setNombres(tbUsuario.getNombres() + tbUsuario.getNombreEntidad());
        user.setApellidoPaterno(tbUsuario.getApellidoPaterno());
        user.setApellidoMaterno(tbUsuario.getApellidoMaterno());
        user.setHabilitado(tbUsuario.getFlagHabilitado());
        user.setEntidad(tbUsuario.getNombreEntidad());
        user.setEmail(tbUsuario.getEmail());
        user.setTeleCelular(tbUsuario.getTelefonoCelular());
        user.setTeleFijo(tbUsuario.getTelefonoFijo());        
        user.setFechaCreacion(new Fecha(tbUsuario.getFechaCreacion()).getFecha());        
        user.setContrasena(defaPass);
        user.setIdSupervisor(tbUsuario.getIdSupervisor());
        user.setIpHostPermitido(tbUsuario.getIpHostPermitido());
        user.setNombreHostPermitido(tbUsuario.getNombreHostPermitido());
        user.setIdTipoService(tbUsuario.getIdTipoServiceT());
        if(tbUsuario.getFechaBaja() != null) {
            user.setFechaBaja(new Fecha(tbUsuario.getFechaBaja()).getFecha());  
        }
        return user;
    }

    public static ArrayList<UsuarioRol> convertirTbDetalleUsuarioRolTO(List<TbDetalleUsuarioRol> tbdur) {
        ArrayList<UsuarioRol> respuesta = new ArrayList<UsuarioRol>();
        for (int i = 0; i < tbdur.size(); i++) {
            UsuarioRol usuarioRol = new UsuarioRol();
            usuarioRol.setIdRol(tbdur.get(i).getTbRoles().getNumRol());
            usuarioRol.setIdUsuario(tbdur.get(i).getIdUsuario().getIdUsuario());
            respuesta.add(usuarioRol);
        }
        return respuesta;

    }
}
