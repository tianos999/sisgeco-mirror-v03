/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.controlador;

import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import comercial.entity.TbNotificacionSisgeco;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Utiles_Convert_Entidad_TO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.dao.TbUsuarioNotificacionDAO;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbMotivoBloqueo;
import sisgeco.seguridad.entity.TbRoles;
import sisgeco.seguridad.entity.TbRolesPredeterminados;
import sisgeco.seguridad.entity.TbRolesPredeterminadosRoles;
import sisgeco.seguridad.entity.TbRolesPredeterminadosRolesPK;
import sisgeco.seguridad.entity.TbSistema;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.entity.TbUsuarioNotificacion;
import sisgeco.seguridad.entity.TbUsuarioNotificacionPK;
import sisgeco.seguridad.entity.TbUsuarioZonal;
import sisgeco.seguridad.exceptions.ExceptionSeguridad;
import sisgeco.seguridad.helper.Funciones;
import sisgeco.seguridad.helper.Util_Request;
import sisgeco.seguridad.pojo.ObjetoRolPredeterminado;
import sisgeco.seguridad.pojo.ObjetoRolPredeterminadoTO;
import sisgeco.seguridad.pojo.RolPredeterminadosRoles_TO;
import sisgeco.seguridad.pojo.UsuarioPojo;
import sisgeco.seguridad.pojo.UsuarioRol;
import sisgeco.seguridad.to.TO_Respuesta;
import to.TO_ObjetoTipo;

/**
 *
 * @author cristina
 */
@Controller("controladorSeguridadSisgeco")
@RequestMapping("/seguridadComercial")
public class ControladorSeguridad {

    @RequestMapping(value = "buscarSistema.htm")
    public @ResponseBody
    String buscarSistema(HttpServletResponse res, HttpServletRequest req) {
        TO_Respuesta respuesta = new TO_Respuesta();

        try {
            Integer codSistema = Util_Request.getInt(req, "codigo");
            TbSistema tbSistema = new TbSistema();
            tbSistema = mygestionDelegate.buscarTbSistema(codSistema);
            TbSistema tbStmaPadre = new TbSistema();
            String nomSubsistema;

            JSONObject jSONObject = new JSONObject();
            if (tbSistema != null) {
                jSONObject.put("numStma", tbSistema.getNumSistema());
                jSONObject.put("nomStma", tbSistema.getNombreSistema());
                jSONObject.put("numStmaPadre", tbSistema.getNumSistemaPadre());

                tbStmaPadre = mygestionDelegate.buscarTbSistema(tbSistema.getNumSistemaPadre());

                if (tbStmaPadre != null) {
                    nomSubsistema = tbStmaPadre.getNombreSistema();
                } else {
                    nomSubsistema = "";
                }
                jSONObject.put("nomStmaPadre", nomSubsistema);

                respuesta.setData(JSONSerializer.toJSON(jSONObject).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SISTEMA ENCONTRADO");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("SISTEMA NO SE ENCUENTRA REGISTRADO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("ERROR: " + e.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "registraRol.htm")
    public @ResponseBody
    String registraRol(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        TbRoles tbRoles = new TbRoles();
        TbSistema tbSistema = new TbSistema();
        try {

            String descripcion = Util_Request.getString(req, "descripcion");
            Long codRolPadre = Util_Request.getLong(req, "rolPadre");
            Integer numsistema = Util_Request.getInt(req, "numStma");
            String nombreSpring = Util_Request.getString(req, "nombreSpring");

            tbRoles.setDescripcion(descripcion);
            tbRoles.setRolPadre(codRolPadre);
            tbRoles.setIdSpringSecurity(nombreSpring);
            tbSistema = mygestionDelegate.buscarTbSistema(numsistema);
            if (tbSistema != null) {
                tbRoles.setNumSistema(tbSistema);
            } else {
                throw new ExceptionSeguridad("NO EXISTE SISTEMA");
            }

            mygestionDelegate.registrarRol(tbRoles);
            if (tbRoles.getNumRol() != null) {
                respuesta.setData("" + tbRoles.getNumRol());
                respuesta.setMensaje("Rol se registr&oacute; satisfactoriamente");
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setMensaje("Error, no se pudo registrar");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (ExceptionSeguridad e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        } catch (Exception e) {

            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());

        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }

    @RequestMapping(value = "actualizaRol.htm")
    public @ResponseBody
    String actualizaRol(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numRol = Util_Request.getLong(req, "numRol");
            String descripcion = Util_Request.getString(req, "descripcion");
            Long codRolPadre = Util_Request.getLong(req, "rolPadre");
            Integer numsistema = Util_Request.getInt(req, "numStma");
            String nombreSpring = Util_Request.getString(req, "nombreSpring");

            TbRoles tbRoles = new TbRoles();
            tbRoles.setNumRol(numRol);
            tbRoles.setDescripcion(descripcion);
            tbRoles.setIdSpringSecurity(nombreSpring);
            TbSistema tbSistema;
            tbSistema = mygestionDelegate.buscarTbSistema(numsistema);
            if (tbSistema != null) {
                tbRoles.setNumSistema(tbSistema);
            } else {
                throw new ExceptionSeguridad("NO EXISTE SISTEMA");

            }
            tbRoles.setRolPadre(codRolPadre);
            mygestionDelegate.actualizarTbRol(tbRoles);

            respuesta.setData("" + tbRoles.getNumRol());
            respuesta.setMensaje("Rol se actualiz&oacute; satisfactoriamente");
            respuesta.setId(TO_Respuesta.EXITO);

        } catch (ExceptionSeguridad e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());

        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn("Error actualizando rol" + e.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "actualizarSistemas.htm")
    public @ResponseBody
    String actualizarSistemas(HttpServletResponse res, HttpServletRequest req) {
        TO_Respuesta respuesta = new TO_Respuesta();
        boolean flagOk;
        try {
            Integer codSist = Util_Request.getInt(req, "codigo");
            String nombre = Util_Request.getString(req, "nombre");
            Integer codSistPadre = Util_Request.getInt(req, "stmaPadre");
            TbSistema tbSistema = new TbSistema();
            TbSistema tbSistemaTemp = new TbSistema();
            boolean existeCodPadre = false;
            boolean existe = false;

            tbSistemaTemp = mygestionDelegate.buscarTbSistema(codSist);
            existe = (tbSistemaTemp == null) ? false : true;

            if (codSistPadre > 0) {
                if (mygestionDelegate.buscarTbSistema(codSistPadre) != null) {
                    existeCodPadre = true;
                }
            } else {
                existeCodPadre = true;
            }

            if (existeCodPadre) {

                tbSistema.setNumSistema(codSist);
                tbSistema.setNombreSistema(nombre);
                tbSistema.setNumSistemaPadre(codSistPadre);

                if (existe) {
                    flagOk = mygestionDelegate.actualizarTbSistema(tbSistema);
                    respuesta.setData("1");//vista recibe 0 si registra(esto es solo para cambiar el boton)
                } else {
                    flagOk = mygestionDelegate.registrarTbSistema(tbSistema);
                }

                if (flagOk) {
                    respuesta.setMensaje("Sistema se registr&oacute; satisfactoriamente");
                    respuesta.setId(TO_Respuesta.EXITO);
                } else {
                    respuesta.setMensaje("No se pudo registrar el Sistema");
                    respuesta.setId(TO_Respuesta.FRACASO);
                }

            } else {
                respuesta.setMensaje("Error, No existe C&oacute;digo del Sistema Padre");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (ExceptionSeguridad ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        } finally {

            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "listaSistemas.htm")
    public @ResponseBody
    String listaSistemas(HttpServletRequest req, HttpServletResponse res) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<TbSistema> lisTbSistemas;

            lisTbSistemas = mygestionDelegate.obtenerListaStmas();

            JSONArray jsonArray = new JSONArray();
            if (lisTbSistemas.size() > 0) {
                for (TbSistema tbs : lisTbSistemas) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", tbs.getNumSistema());
                    jSONObject.put("descripcion", tbs.getNombreSistema());

                    jsonArray.add(JSONSerializer.toJSON(jSONObject));
                }
                respuesta.setData(JSONSerializer.toJSON(jsonArray).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("LISTA DE SISTEMAS OBTENIDAS CORRECTAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO HAY SISTEMAS REGISTRADOS");
            }

        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("ERROR: " + e.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "registraUsuario.htm")
    public @ResponseBody
    String registraUsuario(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();

        try {
            String passDefault = "1Rf8z_hW5p7";

            Integer idTipoUsuario = Util_Request.getInt(req, "idTipoUsuario");
            String idUsuario = Util_Request.getString(req, "idUsuario");
            String entidad = Util_Request.getString(req, "entidad", "");
            String apPaterno = Util_Request.getString(req, "apPaterno", "");
            String apMaterno = Util_Request.getString(req, "apMaterno", "");
            String nombres = Util_Request.getString(req, "nombres", "");
            String email = Util_Request.getString(req, "email");
            String telefCelu = Util_Request.getString(req, "telefCelu", "");
            String telefFijo = Util_Request.getString(req, "telefFijo", "");
            String contrasenia = Util_Request.getString(req, "contrasenia");
            Integer provincia = Util_Request.getInt(req, "provincia");
            Integer distrito = Util_Request.getInt(req, "distrito");
            String ipHostPermitido = Util_Request.getString(req, "ipHostPermitido");
            String nombreHostPermitido = Util_Request.getString(req, "nombreHostPermitido");
            Boolean flagHabilitado = Util_Request.getBoolean(req, "flagHabilitado");
            Boolean isUpdate = Util_Request.getBoolean(req, "isUpdate");
            String idSupervisor = Util_Request.getString(req, "idSupervisor");
            String idTipoService = Util_Request.getString(req, "idTipoService");
            Boolean flagRegistro = false;
            TbUsuario tbUsuarioEncontrado = new TbUsuario();
            tbUsuarioEncontrado = mygestionDelegate.buscarTbUsuario(idUsuario);
            String dniUsuarioLogueado = servicioUsuario.getDniUsuario();
            Date fechaActual = new Date();
            if (isUpdate != null && isUpdate) {
                if (tbUsuarioEncontrado != null) {
                    if (!contrasenia.equals(passDefault)) {
                        try {
                            //usuario modifico su contraseña
                            String passMd5 = Funciones.convierteToMD5(contrasenia);
                            tbUsuarioEncontrado.setContrasena(passMd5);
                        } catch (NoSuchAlgorithmException ex) {
                            verlog.warn("Error Controlador Registra USuario" + ex.getMessage(), ex);
                            respuesta.setId(3);
                            respuesta.setMensaje("NoSuchAlgorithmException " + ex.getMessage());
                            return JSONSerializer.toJSON(respuesta).toString();
                        }
                    }
                    TbUsuarioZonal zona = mygestionDelegate.buscarZonalUsuario(tbUsuarioEncontrado.getIdUsuario());
                    zona = (zona == null) ? new TbUsuarioZonal() : zona;
                    zona.setIdProvincia(provincia);
                    zona.setIdDistrito(distrito);
                    ArrayList<TbUsuarioZonal> zonales = new ArrayList<TbUsuarioZonal>();
                    zonales.add(zona);
                    tbUsuarioEncontrado.setIdTipoUsuario(idTipoUsuario);
                    if(tbUsuarioEncontrado.getIdTipoUsuario() == Parametro.idTipoUsuarioSISGECO_PERSONAL_EXTERNO.getInt()) {
                        tbUsuarioEncontrado.setIdTipoServiceT(idTipoService);
                    } else {
                        tbUsuarioEncontrado.setIdTipoServiceT(null);
                    }
                    tbUsuarioEncontrado.setNombreEntidad(entidad);
                    tbUsuarioEncontrado.setApellidoPaterno(apPaterno);
                    tbUsuarioEncontrado.setApellidoMaterno(apMaterno);
                    tbUsuarioEncontrado.setNombres(nombres);
                    tbUsuarioEncontrado.setEmail(email);
                    tbUsuarioEncontrado.setTelefonoCelular(telefCelu);
                    tbUsuarioEncontrado.setTelefonoFijo(telefFijo);
                    tbUsuarioEncontrado.setIpHostPermitido(ipHostPermitido);
                    tbUsuarioEncontrado.setNombreHostPermitido(nombreHostPermitido);
                    if(tbUsuarioEncontrado.getFlagHabilitado() != flagHabilitado){
                        if(flagHabilitado){
                            tbUsuarioEncontrado.setIdUsuarioAlta(dniUsuarioLogueado);
                            tbUsuarioEncontrado.setFechaAlta(fechaActual);
                        } else {
                            tbUsuarioEncontrado.setIdUsuarioBaja(dniUsuarioLogueado);
                            tbUsuarioEncontrado.setFechaBaja(fechaActual);
                        }
                        tbUsuarioEncontrado.setFlagHabilitado(flagHabilitado);
                    }
                    tbUsuarioEncontrado.setTbUsuarioZonalCollection(zonales);
                    tbUsuarioEncontrado.setIdSupervisor(idSupervisor);
                    flagRegistro = mygestionDelegate.actualizaUsuario(tbUsuarioEncontrado);
                    if (flagRegistro) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("fechaCreacion", new Fecha(tbUsuarioEncontrado.getFechaCreacion()).getFecha());
                        jSONObject.put("idUsuario", tbUsuarioEncontrado.getIdUsuario());
                        respuesta.setData(JSONSerializer.toJSON(jSONObject).toString());
                        respuesta.setMensaje("Usuario actualizado correctamente");
                        respuesta.setId(1);

                    } else {
                        respuesta.setId(2);
                        respuesta.setMensaje("Error: Usuario no se pudo actualizar");
                    }

                } else {
                    respuesta.setId(2);
                    respuesta.setMensaje("Error: Usuario no se encuentra en la base de datos");

                }
            } else {

                TbUsuario tbUsuario = new TbUsuario();
                tbUsuario.setIdTipoUsuario(idTipoUsuario);
                if(tbUsuario.getIdTipoUsuario() == Parametro.idTipoUsuarioSISGECO_PERSONAL_EXTERNO.getInt()) {
                    tbUsuario.setIdTipoServiceT(idTipoService);
                }
                tbUsuario.setIdUsuario(idUsuario);
                tbUsuario.setNombreEntidad(entidad);
                tbUsuario.setApellidoPaterno(apPaterno);
                tbUsuario.setApellidoMaterno(apMaterno);
                tbUsuario.setNombres(nombres);
                tbUsuario.setEmail(email);
                tbUsuario.setTelefonoCelular(telefCelu);
                tbUsuario.setTelefonoFijo(telefFijo);
                String passMd5 = Funciones.convierteToMD5(contrasenia);
                tbUsuario.setContrasena(passMd5);
                tbUsuario.setIpHostPermitido(ipHostPermitido);
                tbUsuario.setNombreHostPermitido(nombreHostPermitido);
                tbUsuario.setFlagHabilitado(flagHabilitado);
                tbUsuario.setFechaCreacion(fechaActual);
                tbUsuario.setIdSupervisor(idSupervisor);
                tbUsuario.setIdUsuarioCreacion(dniUsuarioLogueado);
                if(flagHabilitado){
                    tbUsuario.setIdUsuarioAlta(dniUsuarioLogueado);
                    tbUsuario.setFechaAlta(fechaActual);
                }
                TbUsuarioZonal zona = new TbUsuarioZonal();
                zona.setIdUsuario(tbUsuario);
                zona.setIdProvincia(provincia);
                zona.setIdDistrito(distrito);
                ArrayList<TbUsuarioZonal> zonales = new ArrayList<TbUsuarioZonal>();
                zonales.add(zona);
                tbUsuario.setTbUsuarioZonalCollection(zonales);
                if (tbUsuarioEncontrado == null) {
                    flagRegistro = mygestionDelegate.registraUsuario(tbUsuario);
                    if (flagRegistro) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("fechaCreacion", new Fecha(tbUsuario.getFechaCreacion()).getFecha());
                        jSONObject.put("idUsuario", tbUsuario.getIdUsuario());
                        respuesta.setData(JSONSerializer.toJSON(jSONObject).toString());
                        respuesta.setId(1);
                        respuesta.setMensaje("USUARIO SE REGISTRO CORRECTAMENTE");
                    } else {
                        respuesta.setId(2);
                        respuesta.setMensaje("USUARIO NO SE PUDO REGISTRAR");
                        return JSONSerializer.toJSON(respuesta).toString();
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("ID USUARIO YA SE ENCUENTRA REGISTRADO EN LA BASE DE DATOS");
                    return JSONSerializer.toJSON(respuesta).toString();
                }

            }

        } catch (Exception e) {
            verlog.warn("registraUsuario.htm", e);
            respuesta.setId(3);
            respuesta.setMensaje("Exception :" + e.getMessage());
            e.printStackTrace();
//            return JSONSerializer.toJSON(respuesta).toString();
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }

    @RequestMapping(value = "listaRolesxStma.htm")
    public @ResponseBody
    String listaRolesxStma(HttpServletRequest req, HttpServletResponse res) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Integer idSistema;
            List<TbRoles> listTbRoles;
            idSistema = Util_Request.getInt(req, "idSistema");
            listTbRoles = mygestionDelegate.obtenerListaRolesStma(idSistema);

            JSONArray jsonArray = new JSONArray();
            if (listTbRoles.size() > 0) {
                for (TbRoles tbr : listTbRoles) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", tbr.getNumRol());
                    jSONObject.put("descripcion", tbr.getDescripcion());

                    jsonArray.add(JSONSerializer.toJSON(jSONObject));
                }
                respuesta.setData(JSONSerializer.toJSON(jsonArray).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("LISTA DE ROLES POR SISTEMA OBTENIDAS CORRECTAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO HAY ROLES REGISTRADOS EN EL SISTEMA ESCOGIDO");
            }

        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("ERROR: " + e.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

//    @RequestMapping(value = "listaArbolStmas.htm")
//    public @ResponseBody
//    String listaArbolStmas(HttpServletRequest req, HttpServletResponse res) {
//        TO_Respuesta respuesta = new TO_Respuesta();
//        try {
//
//            List<Rol> listaRoles;
//            JSONArray jsonArray = new JSONArray();
//
//            listaRoles = mygestionDelegate.buscarRoles();
//
//            if (listaRoles.size() > 0) {
//
//                for (Rol tbr : listaRoles) {
//                    JSONObject jSONObject = new JSONObject();
//                    jSONObject.put("id", tbr.getNumRol());
//                    jSONObject.put("nombre", tbr.getDescripcionRol());
//                    jSONObject.put("padre", tbr.getNumRolPadre());
//                    jsonArray.add(JSONSerializer.toJSON(jSONObject));
//
//                }
//                respuesta.setData(JSONSerializer.toJSON(jsonArray).toString());
//                respuesta.setId(TO_Respuesta.EXITO);
//                respuesta.setMensaje("DATA CARGADA SATISFACTORIAMENTE");
//            } else {
//                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
//                respuesta.setMensaje("NO EXISTE DATA EN EL SISTEMA");
//            }
//        } catch (Exception e) {
//            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
//            respuesta.setMensaje("ERROR: " + e.toString());
//        } finally {
//            return JSONSerializer.toJSON(respuesta).toString();
//        }
//
//    }
    @RequestMapping(value = "listaRoles.htm")
    public @ResponseBody
    String listaRoles(HttpServletRequest req, HttpServletResponse res) throws Exception {

        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            JSONArray jSONArray = new JSONArray();
            List<TbRoles> lisTbRoles;
            lisTbRoles = mygestionDelegate.obtenerListaRoles();

            if (lisTbRoles.size() > 0) {

                for (TbRoles tbr : lisTbRoles) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", tbr.getNumRol());
                    jSONObject.put("descripcion", tbr.getDescripcion());
                    jSONArray.add(JSONSerializer.toJSON(jSONObject));

                }
                System.out.println("controlador lista roles");
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(jSONArray).toString());
                respuesta.setMensaje("ROLES OBTENIDOS SATISFACTORIAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO HAY ROLES REGISTRADOS EN EL SISTEMA");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("ERROR" + e.toString());
            verlog.warn("Error en ControladorSeguridad -- listaRoles.htm");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "listaRolesPredeterminados.htm")
    public @ResponseBody
    String listaRolesPredeterminados(HttpServletRequest req, HttpServletResponse res) throws Exception {
        JSONArray jSONArray = null;
        try {
            jSONArray = new JSONArray();
            List<TbRolesPredeterminados> lisTbRoles;
            lisTbRoles = mygestionDelegate.obtenerListaRolesPredeterminados();

            if (lisTbRoles != null && lisTbRoles.size() > 0) {
                for (TbRolesPredeterminados tbr : lisTbRoles) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", tbr.getNumRolPredeterminado());
                    jSONObject.put("descripcion", tbr.getDescripcion());
                    jSONArray.add(JSONSerializer.toJSON(jSONObject));
                }
            } else {
                lisTbRoles = new ArrayList<TbRolesPredeterminados>();
            }
        } catch (Exception e) {
            verlog.warn("Error en ControladorSeguridad -- listaRoles.htm");
        }
        return JSONSerializer.toJSON(jSONArray).toString();
    }

    @RequestMapping(value = "obtenerUsuariosHabilitados.htm")
    public @ResponseBody
    String obtenerUsuariosHabilitados(HttpServletRequest req, HttpServletResponse res) throws Exception {
        List<TO_ObjetoTipo> usuarios = null;
        try {
            List<UsuarioPojo> listUsuarios;
            listUsuarios = mygestionDelegate.obtenerListaUsuarios();
            usuarios = Utiles_Convert_Entidad_TO.convierteListaUsuariosATO(listUsuarios);
        } catch (Exception e) {
            verlog.warn("Error en ControladorSeguridad -- obtenerUsuariosHabilitados.htm");
        }
        return JSONSerializer.toJSON(usuarios).toString();
    }

    @RequestMapping(value = "guardaRolPredeterminado.htm")
    public @ResponseBody
    String guardarRolPredeterminado(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta to_Respuesta = new TO_Respuesta();

        try {
            String descripcion = Util_Request.getString(req, "descripcionRolPre");
            TbRolesPredeterminados tbRolPredeterminado = new TbRolesPredeterminados();
            tbRolPredeterminado.setDescripcion(descripcion);
            if (mygestionDelegate.registrarRolPredeterminado(tbRolPredeterminado).getNumRolPredeterminado() != null) {
                to_Respuesta.setData(tbRolPredeterminado.getNumRolPredeterminado().toString());
                to_Respuesta.setId(1);
                to_Respuesta.setMensaje("Rol Predeterminado se registr&oacute; correctamente");
            } else {
                to_Respuesta.setId(TO_Respuesta.FRACASO);
                to_Respuesta.setMensaje("Rol Predeterminado no se pudo registrar");
            }
        } catch (ExceptionSeguridad e) {
            to_Respuesta.setId(TO_Respuesta.FRACASO);
            to_Respuesta.setMensaje("ERROR:" + e.toString());
        } catch (Exception e) {
            to_Respuesta.setId(3);
            to_Respuesta.setMensaje("ERROR:" + e.toString());
        } finally {
            return JSONSerializer.toJSON(to_Respuesta).toString();
        }
    }

    @RequestMapping(value = "actualizaRolPrederminado.htm")
    public @ResponseBody
    String actualizaRolPrederminado(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();

        try {
            int idRolPredeterminado = Util_Request.getInt(req, "idRolPre");
            String descripRolPredeterminado = Util_Request.getString(req, "descripcionRolPre");
            String lstaRoles = Util_Request.getString(req, "lstaRoles");
            JSONArray arrayRoles = JSONArray.fromObject(lstaRoles);
            TbRolesPredeterminados tbRolPredeterminado = new TbRolesPredeterminados();
            tbRolPredeterminado = mygestionDelegate.buscartbRolPredeterminado(idRolPredeterminado);
            ObjetoRolPredeterminado objetoRolPredeterminado = new ObjetoRolPredeterminado();

            if (tbRolPredeterminado != null) {
                ArrayList<TbRolesPredeterminadosRoles> tbRolesRolPredeterminado = new ArrayList<TbRolesPredeterminadosRoles>();
                for (int i = 0; i < arrayRoles.size(); i++) {
                    JSONObject jsonRol = arrayRoles.getJSONObject(i);
                    TbRolesPredeterminadosRolesPK rolRolPredeterminadoPK = new TbRolesPredeterminadosRolesPK();

                    rolRolPredeterminadoPK.setNumRolPredeterminado(idRolPredeterminado);
                    rolRolPredeterminadoPK.setNumRol(Integer.parseInt(jsonRol.getString("idRol")));

                    TbRolesPredeterminadosRoles rolRolPredeterminado = new TbRolesPredeterminadosRoles();
                    rolRolPredeterminado.setTbRolesPredeterminadosRolesPK(rolRolPredeterminadoPK);
                    tbRolesRolPredeterminado.add(rolRolPredeterminado);
                }

                tbRolPredeterminado.setDescripcion(descripRolPredeterminado);
                objetoRolPredeterminado.setTbRolPredeterminado(tbRolPredeterminado);
                objetoRolPredeterminado.setTbRolPredeterminadoRoles(tbRolesRolPredeterminado);

                mygestionDelegate.actualizaRolPredeterminado(objetoRolPredeterminado);
                respuesta.setData(objetoRolPredeterminado.getTbRolPredeterminado().getNumRolPredeterminado().toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("ROL PREDETERMINADO SE ACTUALIZ&Oacute; CON &Eacute;XITO");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO EXISTE ROL PREDETERMINADO");
            }
        } catch (ExceptionSeguridad e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
          //  System.out.println(e.toString());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
            //System.out.println(e.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();

        }
    }

    @RequestMapping(value = "buscarUsuarioRoles.htm")
    public @ResponseBody
    String buscarUsuarioRoles(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();

        try {
            String idUsuario = Util_Request.getString(req, "idUsuario");
            TbUsuario usuar = mygestionDelegate.buscarTbUsuario(idUsuario);
            ArrayList<UsuarioRol> usuarioRol;
            if (usuar != null) {
                JSONObject jSONObject = new JSONObject();
                if (usuar.getIdTipoUsuario() == 3) {
                    jSONObject.put("usuario", usuar.getNombreEntidad());
                } else {
                    jSONObject.put("usuario", usuar.getNombreCalculado());
                }
                usuarioRol = mygestionDelegate.buscarTbDetalleUsuarioRol(idUsuario);
                if (usuarioRol != null) {
                    JSONArray array = new JSONArray();
                    for (UsuarioRol u : usuarioRol) {
                        JSONObject o = new JSONObject();
                        o.put("idRol", u.getIdRol());
                        array.add(o);
                    }
                    jSONObject.put("lstaRolesUsuario", JSONSerializer.toJSON(array).toString());
                }
                jSONObject.put("flagHabilitado", usuar.getFlagHabilitado());
                respuesta.setData(JSONSerializer.toJSON(jSONObject).toString());
                respuesta.setMensaje("USUARIO ENCONTRADO");
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setMensaje("ID DE USUARIO NO SE ENCUENTRA REGISTRADO");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception e) {
            respuesta.setMensaje("ERROR AL BUSCAR USUARIO");
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }

    @RequestMapping(value = "buscarUsuario.htm")
    public @ResponseBody
    String buscarUsuario(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();

        try {
            String idUsuario = Util_Request.getString(req, "idUsuario");
            TbUsuario usuar = mygestionDelegate.buscarTbUsuario(idUsuario);

            if (usuar != null) {
                JSONObject jSONObject = new JSONObject();
                if (usuar.getIdTipoUsuario() == 3) {
                    jSONObject.put("usuario", usuar.getNombreEntidad());
                } else {
                    jSONObject.put("usuario", usuar.getNombreCalculado());
                }

                jSONObject.put("flagHabilitado", usuar.getFlagHabilitado());
                respuesta.setData(JSONSerializer.toJSON(jSONObject).toString());
                respuesta.setMensaje("USUARIO ENCONTRADO");
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setMensaje("ID DE USUARIO NO SE ENCUENTRA REGISTRADO");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception e) {
            respuesta.setMensaje("ERROR AL BUSCAR USUARIO");
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }

    @RequestMapping(value = "asignarRoles.htm")
    public @ResponseBody
    String asignarRoles(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idUsuario = Util_Request.getString(req, "idUsuario");
            Integer numRolPre = Util_Request.getInt(req, "numRolPre");

            TbUsuario tbUsuario = mygestionDelegate.buscarTbUsuario(idUsuario);
            if (tbUsuario != null) {
                TbRolesPredeterminados rolPre = mygestionDelegate.buscartbRolPredeterminado(numRolPre);
                if (rolPre != null) {
                    mygestionDelegate.asignarRoles(tbUsuario.getIdUsuario(), rolPre.getNumRolPredeterminado());
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("ROLES ASIGNADOS CORRECTAMENTE");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO EXISTE NRO ROL PREDETERMINADO");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO EXISTE ID DEL USUARIO");
            }
        } catch (Exception e) {
            verlog.warn("ERROR CONTROLADOR asignarRoles.htm");
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("ERROR AL ASIGNAR ROLES");
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "registraMotivoBloqueo.htm")
    public @ResponseBody
    String registraMotivoBloqueo(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long nroMotivoBloqueo = Util_Request.getLong(req, "nroMotivoBloqueo");
        String descripcion = Util_Request.getString(req, "descripcion");
        boolean isUpdate = Util_Request.getBoolean(req, "isUpdate");
        try {
            TbMotivoBloqueo tbMotivo;
            if (isUpdate) {
                tbMotivo = mygestionDelegate.buscarTbMotivoBloqueo(nroMotivoBloqueo);
                if (tbMotivo != null) {
                    tbMotivo.setNumMotivoBloqueo(nroMotivoBloqueo);
                    tbMotivo.setDescripcion(descripcion);
                    mygestionDelegate.actualizarTbMotivoBloqueo(tbMotivo);

                    respuesta.setData(tbMotivo.getNumMotivoBloqueo().toString());
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("MOTIVO DE BLOQUEO SE ACTUALIZÓ CORRECTAMENTE");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NRO DE MOTIVO DE BLOQUEO NO SE ENCUENTRA REGISTRADO EN EL SISTEMA");
                }
            } else {
                tbMotivo = new TbMotivoBloqueo();
                tbMotivo.setDescripcion(descripcion);
                mygestionDelegate.registrarTbMotivoBloqueo(tbMotivo);
                respuesta.setData(tbMotivo.getNumMotivoBloqueo().toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("MOTIVO DE BLOQUEO SE REGISTRÓ CORRECTAMENTE");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("Error " + e.getMessage());
            verlog.warn("Error CONTROLADOR_SEGURIDAD registraMotivoBloqueo " + e.getMessage());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "asignarRolesUsuario.htm")
    public @ResponseBody
    String asignarRolesUsuario(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idUsuario = Util_Request.getString(req, "idUsuario");
            String lstaRolesUsuario = Util_Request.getString(req, "rolesUsuario");
            JSONArray jsonListaRolesUsuario = JSONArray.fromObject(lstaRolesUsuario);
            TbUsuario tbUsuario = mygestionDelegate.buscarTbUsuario(idUsuario);
            String idUsuarioGrantAccess = servicioUsuario.getDniUsuario();
            if (tbUsuario != null) {
                if (tbUsuario.getFlagHabilitado()) {
                    ArrayList<TbRoles> listaTbRoles = new ArrayList<TbRoles>(1);
                    for (int i = 0; i < jsonListaRolesUsuario.size(); i++) {
                        JSONObject jsonRolUsuario = jsonListaRolesUsuario.getJSONObject(i);
                        TbRoles tbRol = new TbRoles();
                        tbRol.setNumRol(jsonRolUsuario.getLong("idRol"));
                        listaTbRoles.add(tbRol);

                    }
                    mygestionDelegate.asignarRoles(idUsuario, listaTbRoles, idUsuarioGrantAccess);
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("ROLES ASIGNADOS CORRECTAMENTE");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE PUEDE ASIGNAR ROLES A ESTE USUARIO PORQUE ESTA DESHABILITADO");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("ID USUARIO NO SE ENCUENTRA REGISTRADO EN LA BASE DE DATOS");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("ERROR" + e.toString());
            e.printStackTrace();
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarRolPreRoles.htm")
    public @ResponseBody
    String buscarRolPreRoles(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        ArrayList<RolPredeterminadosRoles_TO> roles;
        try {
            Integer idRolPredeterminado = Util_Request.getInt(req, "idRolPre");
            ObjetoRolPredeterminadoTO rolPredeterminado = mygestionDelegate.buscarObjetoRolPredeterminadoTO(idRolPredeterminado);

            if (rolPredeterminado != null) {
                JSONArray arrayRoles = new JSONArray();
                roles = rolPredeterminado.getRolPredeterminadoRoles();
                for (RolPredeterminadosRoles_TO rol : roles) {
                    JSONObject jsonRol = new JSONObject();
                    jsonRol.put("idRol", rol.getNumRol());
                    arrayRoles.add(jsonRol);
                }
                respuesta.setData(JSONSerializer.toJSON(arrayRoles).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("ROLES CARGADOS CORRECTAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("ROL PREDETERMINADO NO SE ENCUENTRA REGISTRADO EN LA BASE DE DATOS");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("ERROR" + e.toString());
            e.printStackTrace();
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }
    private static Logger verlog = LoggerFactory.getLogger(ControladorSeguridad.class);
    private SeguridadDelegate mygestionDelegate;
    @Autowired
    private ServicioUsuario servicioUsuario;

    public SeguridadDelegate getMygestionDelegate() {
        return mygestionDelegate;
    }

    public void setMygestionDelegate(SeguridadDelegate mygestionDelegate) {
        this.mygestionDelegate = mygestionDelegate;
    }

    public static Logger getVerlog() {
        return verlog;
    }

    public static void setVerlog(Logger verlog) {
        ControladorSeguridad.verlog = verlog;
    }
    @Autowired
    private TbUsuarioNotificacionDAO tbUsuarioNotificacionDAO;

    @RequestMapping(value = "guardarTipoNotificacionesaUsuario.htm")
    public @ResponseBody
    String guardarTipoNotificacionesaUsuario(ModelMap modelo, HttpServletRequest request) throws ParseException, Exception {
        String idUsuario = Util_Request.getString(request, "idUsuario");//idCorrPrograma
        String listaNotificaciones = Util_Request.getString(request, "listaNotificaciones");//actividades
        TO_Respuesta respuesta = new TO_Respuesta();
        TbUsuarioNotificacion tbUsuarioNotificacion;
        try {
            TbUsuario tbUsuarioEncontrado = new TbUsuario();
            tbUsuarioEncontrado = mygestionDelegate.buscarTbUsuario(idUsuario);
            if (tbUsuarioEncontrado != null) {
                //buscar todas las notificaciones de ese usuario
                //eliminar todas notificaciones de ese usuario
                List<TbUsuarioNotificacion> listaNotificicionesDeUsuario = tbUsuarioNotificacionDAO.buscarTodasNotificacionByUsuario(tbUsuarioEncontrado);
                for (TbUsuarioNotificacion notificacion : listaNotificicionesDeUsuario) {
                    tbUsuarioNotificacionDAO.eliminarTbUsuarioNotificacion(notificacion);
                }
                //asignar nuevas notificaciones a ese usuario

                JSONArray jsona = JSONArray.fromObject(listaNotificaciones);
                for (int i = 0; i < jsona.size(); i++) {
                    tbUsuarioNotificacion = new TbUsuarioNotificacion();
                    JSONObject jSONObject = jsona.getJSONObject(i);
                    String idTipoNotificacion = jSONObject.getString("idTipoNotificacion");
                    String observacion = jSONObject.getString("observacion");
                    tbUsuarioNotificacion.setTbUsuarioNotificacionPK(new TbUsuarioNotificacionPK(idUsuario, idTipoNotificacion));
                    if (!observacion.equals("")) {
                        tbUsuarioNotificacion.setObservacion(observacion);
                    }
                    tbUsuarioNotificacion.setTbUsuario(tbUsuarioEncontrado);
                    tbUsuarioNotificacionDAO.crearTbUsuarioNotificacion(tbUsuarioNotificacion);
                }
            }
            /*
             tbProgramaMantenimientoObras.setIdUsuarioRegistro(idUsuarioRegistro);
             tbProgramaMantenimientoObras.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
             */
            respuesta.setMensaje("SE GUARDÓ NOTIFICACIONES DE CORREO A USUARIO " + idUsuario);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(idUsuario);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("guardarTipoNotificacionesaUsuario.htm --------", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerNotificacionDeCorreoByIdUsuario.htm")
    public @ResponseBody
    String obtenerNotificacionDeCorreoByIdUsuario(ModelMap modelo, HttpServletRequest request) throws ParseException, Exception {
        String idUsuario = Util_Request.getString(request, "idUsuario");//idCorrPrograma
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TbUsuario tbUsuarioEncontrado = new TbUsuario();
            tbUsuarioEncontrado = mygestionDelegate.buscarTbUsuario(idUsuario);
            if (tbUsuarioEncontrado != null) {
                //buscar todas las notificaciones de ese usuario
                //eliminar todas notificaciones de ese usuario
                respuesta = tbUsuarioNotificacionDAO.buscarTodasNotificacionByUsuarioTO(tbUsuarioEncontrado);
            } else {
                respuesta.setMensaje("ID DE USUARIO NO SE ENCUENTRA REGISTRADO");
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setData(idUsuario);
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("guardarTipoNotificacionesaUsuario.htm --------", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarNotificacionesSisgeco.htm")
    public @ResponseBody
    String buscarNotificacionesSisgeco(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            JSONArray listado = new JSONArray();
            List<TbNotificacionSisgeco> notificaciones = mygestionDelegate.obtenerNotificacionesSisgeco();
            if (!notificaciones.isEmpty()) {
                for (TbNotificacionSisgeco notif : notificaciones) {
                    JSONObject jsono = new JSONObject();
                    if (!notif.getSistemas().trim().equals("0")) {
                        String sistemas = "(" + notif.getSistemas().trim() + ")";
                        Boolean tienePermisos = mygestionDelegate.verificarPermisosSistemasbyUsuario(servicioUsuario.getDniUsuario(), sistemas);
                        if (tienePermisos) {
                            jsono.put("titulo", notif.getTitulo());
                            jsono.put("descripcion", notif.getDescripcion());
                            listado.add(jsono);
                        }
                    } else {
                        jsono.put("titulo", notif.getTitulo());
                        jsono.put("descripcion", notif.getDescripcion());
                        listado.add(jsono);
                    }
                }
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTRARON NOTIFICACIONES");
                respuesta.setData(listado.toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO HAY NOTIFICACIONES");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarNotificacionesSisgeco.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "guardarNotificacionesSisgeco_Seg.htm")
    public @ResponseBody
    String guardarNotificacionesSisgeco_Seg(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idNotificacionSisgeco = Util_Request.getLong(request, "idNotificacionSisgeco");
            String titulo = Util_Request.getString(request, "titulo");
            String descripcion = Util_Request.getString(request, "descripcion");
            String fechaInicio = Util_Request.getString(request, "fechaInicio");
            String fechaFin = Util_Request.getString(request, "fechaFin");
            String sistemas = Util_Request.getString(request, "sistemas");
            String observacion = Util_Request.getString(request, "observacion");
            TbNotificacionSisgeco tbNotificacionSisgeco = new TbNotificacionSisgeco();
            tbNotificacionSisgeco.setIdNotificacionSisgeco(idNotificacionSisgeco);
            tbNotificacionSisgeco.setTitulo(titulo);
            tbNotificacionSisgeco.setDescripcion(descripcion);
            System.out.println("descripcion = " + descripcion);
            tbNotificacionSisgeco.setFechaInicio(new Fecha(fechaInicio, Fecha.DATE_FORMAT_DATETIME_12HOURS).getDate());
            tbNotificacionSisgeco.setFechaFin(new Fecha(fechaFin, Fecha.DATE_FORMAT_DATETIME_12HOURS).getDate());
            tbNotificacionSisgeco.setSistemas(sistemas);
            tbNotificacionSisgeco.setObservacion(observacion);
            tbNotificacionSisgeco.setFechaRegistro(new Fecha().getDate());
            tbNotificacionSisgeco.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            tbNotificacionSisgeco.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());
            mygestionDelegate.guardarNotificacionSisgeco(tbNotificacionSisgeco);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE GUARDÓ CORRECTAMENTE LA NOTIFICACIÓN");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("guardarNotificacionesSisgeco_Seg.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } 
        return JSONSerializer.toJSON(respuesta).toString();
    }
}
