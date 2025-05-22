/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package seguridad.servicios;

import comercial.entity.TbDistrito;
import comercial.entity.TbLocalidad;
import comercial.entity.TbProvincia;
import comercial.entity.TbZonal;
import comercial.helper.Parametro;
import exceptions.ExceptionUsuario;
import helper.Fecha;
import java.util.Collection;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import pojo.Usuario;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.entity.TbUsuarioZonal;

/**
 *
 * @author USUARIO
 */
@Service
public class ServicioUsuario {

    @Autowired
    private SeguridadDelegate miGestionDelegateSeguridad;
    @Autowired
    private servicio.ServicioListas servicioListas;
    @Value("${entorno}")
    private String entorno;
        
    private static Logger verlog = LoggerFactory.getLogger(ServicioUsuario.class);
//    private String ipUsuarioRemote;
//    private String hostUsuarioRemote;
//    private String macUsuarioRemote;

    public String getUsuarioLogueado() {
        
        String nombre = this.getUsuario().getNombreCalculado();
        return nombre;
    }
    
    public String getNombreCompleto() {
        
        String nombre = this.getUsuario().getNombreCompleto();
        return nombre;
    }
    
    public String getUsuarioLogueadoPlataforma() { // SE QUITO LA COMA
        String nombre = this.getUsuarioPlataforma().getNombreCalculado();
        return nombre;
    }

    public String getUsuarioFecha() throws Exception {
        Fecha fecha = new Fecha(this.getUsuario().getFechaCreacion(), "E, dd 'de' MMM 'del' yyyy HH:mm");
        return fecha.getFecha().toUpperCase();
    }

    public TbUsuario getUsuario() {
        String idUser = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
        TbUsuario user = null;
        try {
            user = miGestionDelegateSeguridad.buscarTbUsuario(idUser);
        } catch (Exception ex) {
            verlog.warn("getUsuario() --> Usuario No Encontrado", ex);
        }
        return user;
    }
    
    public String getEmailUsuario() {
        String idUser = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
        TbUsuario user;
        String email = "";
        try {
            user = miGestionDelegateSeguridad.buscarTbUsuario(idUser);
            email = user == null ? "" : user.getEmail();            
        } catch (Exception ex) {
            verlog.warn("getEmailUsuario() --> Usuario No Encontrado", ex);
        }
        return email;        
    }
    
    public TbUsuario getUsuarioPlataforma() {
        String idUser = getIdUsuarioLogueadoTipoPlataforma();
        TbUsuario user = null;
        try {
            user = miGestionDelegateSeguridad.buscarTbUsuario(idUser);
        } catch (Exception ex) {
            verlog.warn("getUsuario() --> Usuario No Encontrado", ex);
        }
        return user;
    }        

    public String getDniUsuario() {
        String idUser = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
        return idUser;
    }
    
    public String getDniUsuarioPlataforma() {
        String idUser = getIdUsuarioLogueadoTipoPlataforma();// ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
        return idUser;
    }

    public String getZonalUsuarioLogueado() {
        String rpta = "SIN ZONAL";        
        try {                                
            String idUser = getIdUsuarioLogueadoTipoPlataforma();            
            TbUsuarioZonal zonal = miGestionDelegateSeguridad.buscarZonalUsuario(idUser);
            List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
            for (TbDistrito tbDistrito : listadoDistritos) {
                if (tbDistrito.getTbDistritoPK().getIdProvincia() == zonal.getIdProvincia() && tbDistrito.getTbDistritoPK().getIdDistrito() == zonal.getIdDistrito()) {
                    rpta = tbDistrito.getDescripcionDistrito().trim();
                }
            }
        } catch (Exception ex) {
            verlog.warn("getZonalUsuarioLogueado()", ex);
        }
        return rpta;
    }

    public String getUsuarioLogueadoProvincia() {
        boolean modificada = false;
        String rpta = getZonalUsuarioLogueado();
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getDescripcionDistrito().trim().equals(rpta.trim())) {
                rpta = Integer.toString(tbDistrito.getTbDistritoPK().getIdProvincia());
                modificada = true;
                break;
            }
        }
        if (modificada == false) {
            rpta = "-1";
        }
        return rpta;
    }

    public Integer getIdProvinciaUsuario(String distrito) {
//        boolean modificada = false;
        Integer rpta = null;
        
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getDescripcionDistrito().trim().equalsIgnoreCase(distrito)) {
                rpta = tbDistrito.getTbDistritoPK().getIdProvincia();
//                modificada = true;
                break;
            }
        }
//        if (modificada == false) rpta = -1;        
        return rpta;
    }

    public int getIdProvinciaUsuario() throws Exception {
        boolean modificada = false;
        int rpta = -1;
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getDescripcionDistrito().trim().equals(getUsuarioLogueadoDescripcionDistrito())) {
                rpta = tbDistrito.getTbDistritoPK().getIdProvincia();
                modificada = true;
                break;
            }
        }
        if (modificada == false) rpta = -1;        
        return rpta;
    }        

    public String getDescripcionProvincia(int idProvincia) {
        String rpta = "NO ENCONTRADA";
        List<TbProvincia> listadoProvincias = servicioListas.getListadoProvincias();        
        for (TbProvincia tbProvincia : listadoProvincias) {            
            if (tbProvincia.getIdProvincia() == idProvincia) {
                rpta = tbProvincia.getDescripcionProvincia();
                break;
            }
        }
        return rpta;
    }

    public Integer getIdDistritoUsuario(String distrito) {
//        boolean modificada = false;
        Integer rpta = null;
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getDescripcionDistrito().trim().equalsIgnoreCase(distrito)) {
                rpta = tbDistrito.getTbDistritoPK().getIdDistrito();
//                modificada = true;
                break;
            }
        }
//        if (modificada == false) rpta = -1;        
        return rpta;
    }

    public int getIdDistritoUsuario() throws Exception {
        boolean modificada = false;
        int rpta = -1;
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getDescripcionDistrito().trim().equals(getUsuarioLogueadoDescripcionDistrito())) {
                rpta = tbDistrito.getTbDistritoPK().getIdDistrito();
                modificada = true;
                break;
            }
        }
        if (modificada == false) {
            rpta = -1;
        }
        return rpta;
    }

    public String getDescripcionDistrito(int idProvincia, int idDistrito) {
        String rpta = "NO ENCONTRADO";
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getTbDistritoPK().getIdProvincia() == idProvincia && tbDistrito.getTbDistritoPK().getIdDistrito() == idDistrito) {
                rpta = tbDistrito.getDescripcionDistrito();
                break;
            }
        }
        return rpta;
    }

    public String getAbreviaturaZonal(int idProvincia, int idDistrito) throws Exception{
        String rpta = "NO ENCONTRADO";
        long idZonal = 0;
        List<TbZonal> listadoZonales = servicioListas.getListaZonales();
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getTbDistritoPK().getIdDistrito() == idDistrito && tbDistrito.getTbDistritoPK().getIdProvincia() == idProvincia) {
                idZonal = tbDistrito.getIdCorrZonal();
                break;
            }
        }
        if (idZonal != 0) {
            for (TbZonal tbZonal : listadoZonales) {
                if (tbZonal.getIdCorrZonal() == idZonal) {
                    rpta = tbZonal.getAbreviatura();
                    break;
                }
            }
        }
        return rpta;
    }

    public String getUsuarioLogueadoDescripcionProvincia() throws Exception {
        String rpta = getZonalUsuarioLogueado();
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getDescripcionDistrito().trim().equals(rpta.trim())) {
                rpta = tbDistrito.getTbProvincia().getDescripcionProvincia();
                break;
            }
        }
        return rpta;
    }

    public String getUsuarioLogueadoDescripcionDistrito() throws Exception {
        String rpta = getZonalUsuarioLogueado();
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getDescripcionDistrito().trim().equals(rpta.trim())) {
                rpta = tbDistrito.getDescripcionDistrito();
                break;
            }
        }
        return rpta;
    }

    public String getUsuarioLogueadoDistrito() {
        boolean modificada = false;
        String rpta = getZonalUsuarioLogueado();
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getDescripcionDistrito().trim().equals(rpta.trim())) {
                rpta = Integer.toString(tbDistrito.getTbDistritoPK().getIdDistrito());
                modificada = true;
                break;
            }
        }
        if (modificada == false) rpta = "-1";
        
        return rpta;
    }

    public void verificarUsuarioProvDist(int idProvincia, int idDistrito) throws ExceptionUsuario {
        if(!getIdUsuarioLogueadoTipoPlataforma().equals(Parametro.idUsuarioSistema_USUARIO_WEB.getVal())){
            int idProvinciaUsuario = Integer.parseInt(getUsuarioLogueadoProvincia());
            String desProvinciaUsuario = getDescripcionProvincia(idProvinciaUsuario);
            String desProvincia = getDescripcionProvincia(idProvincia);
            int idDistritoUsuario = Integer.parseInt(getUsuarioLogueadoDistrito());
            String desDistritoUsuario = getDescripcionDistrito(idProvinciaUsuario, idDistritoUsuario);
            String desDistrito = getDescripcionDistrito(idProvincia, idDistrito);
            if (idProvinciaUsuario != 0) {
                if (idProvinciaUsuario == idProvincia) {
                    if (idDistritoUsuario != 0 && idDistritoUsuario != idDistrito) throw new ExceptionUsuario("USUARIO NO TIENE ALCANCE A " + desProvincia + "/" + desDistrito +  ", OPERACION NO PERTENECE A SU DISTRITO ASIGNADO " + desProvinciaUsuario + "/" + desDistritoUsuario);
                } else throw new ExceptionUsuario("USUARIO NO TIENE ALCANCE A " + desProvincia + "/" + desDistrito +  ", OPERACION NO PERTENECE A SU PROVINCIA ASIGNADO " + desProvinciaUsuario + "/" + desDistritoUsuario);
            }
        }       
    }
    
    public void verificarProvDistSeleccionado(int idProvincia, int idDistrito, int idProvinciaSeleccionado, int idDistritoSeleccionado) throws ExceptionUsuario {
        //int idProvinciaSeleccionado = idProvinciaSeleccionado;
        String desProvinciaSeleccionado = getDescripcionProvincia(idProvinciaSeleccionado);
        String desProvincia = getDescripcionProvincia(idProvincia);
        //int idDistritoSeleccionado = Integer.parseInt(getUsuarioLogueadoDistrito());
        String desDistritoSeleccionado = getDescripcionDistrito(idProvinciaSeleccionado, idDistritoSeleccionado);
        String desDistrito = getDescripcionDistrito(idProvincia, idDistrito);
        if (idProvinciaSeleccionado != 0) {
            if (idProvinciaSeleccionado == idProvincia) {
                if (idDistritoSeleccionado != 0 && idDistritoSeleccionado != idDistrito) {
                    throw new ExceptionUsuario("USUARIO NO TIENE ALCANCE A " + desProvincia + "/" + desDistrito +  ", OPERACION NO PERTENECE A SU DISTRITO SELECCIONADO " + desProvinciaSeleccionado + "/" + desDistritoSeleccionado);
                }
            } else {
                throw new ExceptionUsuario("USUARIO NO TIENE ALCANCE A " + desProvincia + "/" + desDistrito +  ", OPERACION NO PERTENECE A SU PROVINCIA SELECCIONADO " + desProvinciaSeleccionado + "/" + desDistritoSeleccionado);
            }
        }
    }

    public boolean perteneceUsuarioProvDist(int provincia, int distrito) {
        boolean rpta = false;
        try {
            verificarUsuarioProvDist(provincia, distrito);
            rpta = true;
        } catch (ExceptionUsuario e) {
            verlog.warn("perteneceUsuarioProvDist(int provincia, int distrito)", e);
        }
        return rpta;
    }

    public String pageTargetUrl(Authentication authentication, HttpServletRequest request) {
        String pageTargetUrl = "";
        boolean st = false;
        if (authentication.isAuthenticated()) {
            Collection<GrantedAuthority> col = authentication.getAuthorities();
            for (GrantedAuthority grantedAuthority : col) {
                if (grantedAuthority.getAuthority().toString().equals("PERFIL_SISGECO")) {
                    st = true;
                    break;
                }
            }
            if (!authentication.getCredentials().toString().trim().equals(authentication.getName().trim())) {
                if (st != false) {
                    TbUsuario usuario;
                    try {
                        usuario = miGestionDelegateSeguridad.buscarTbUsuario(authentication.getName().trim());
                    } catch (Exception ex) {
                        usuario = null;
                    }
                    if (usuario != null) {
                        if (usuario.getFlagSesionIniciada() == true) pageTargetUrl = "login.htm";
                        else pageTargetUrl = "sistemaComercial.htm";
                    } else pageTargetUrl = "login.htm";
                } else {
                    if (request.getSession(false) != null) request.getSession(false).invalidate();
                    pageTargetUrl = "login.htm";
                }
            } else pageTargetUrl = "cambiarContrasena.htm";

        } else pageTargetUrl = "login.htm";        
        
        return pageTargetUrl;
    }

    public void enviaMail() {
        //  ApplicationContext context = new ClassPathXmlApplicationContext("Spring-Mail.xml");
        //  MailMail mm = (MailMail) context.getBean("mailMail");
        //mm.sendMail("Yong Mook Kim", "This is text content",'g');
    }

    public SeguridadDelegate getMiGestionDelegateSeguridad() {
        return miGestionDelegateSeguridad;
    }

    public void setEntorno(String entorno) {
        this.entorno = entorno;
    }

    public String getEntorno() {
        return entorno;
    }
    
    public TbUsuario getUsuario(String idUsuario) {        
        TbUsuario user = null;
        try {
            user = miGestionDelegateSeguridad.buscarTbUsuario(idUsuario);
        } catch (Exception ex) {
            verlog.warn("getUsuario() --> Usuario No Encontrado", ex);
        }
        return user;
    }

    public List<Usuario> getListaUsuarioNotificar(String idTipoNotificacionT, int idProvincia, int idDistrito) {
        
        List<Usuario> listaUsuariosNotificar = null;
        try {
            listaUsuariosNotificar = miGestionDelegateSeguridad.getListaUsuarioNotificar(idTipoNotificacionT, idProvincia, idDistrito);
        } catch (Exception ex) {
            verlog.warn("getListaUsuarioNotificar() --> Lista de Usuario No Encontrado", ex);
        }
        return listaUsuariosNotificar;
    }
    
    public long getIdLocalidad(int idProvincia, int idDistrito) throws Exception {        
        long rpta = -1;
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getTbDistritoPK().getIdProvincia() == idProvincia && tbDistrito.getTbDistritoPK().getIdDistrito()== idDistrito) {
                rpta = tbDistrito.getIdCorrLocalidad();            
                break;
            }
        }        
        return rpta;
    }
    
    public String getDescripcionLocalidad(int idProvincia, int idDistrito) throws Exception {        
        String rpta = "";        
        List<TbLocalidad> listadoLocalidad = servicioListas.getListadoLocalidad();
        Long idLocalidad = getIdLocalidad(idProvincia, idDistrito);
        for (TbLocalidad tbLocalidad : listadoLocalidad) {
            if (tbLocalidad.getIdCorrLocalidad().equals(idLocalidad)) {
                rpta = tbLocalidad.getDescripcionLocalidad();                
                break;
            }
        }        
        return rpta;
    }
    
    public long getIdZonal(int idProvincia, int idDistrito) throws Exception {        
        long rpta = -1;
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getTbDistritoPK().getIdProvincia() == idProvincia && tbDistrito.getTbDistritoPK().getIdDistrito()== idDistrito) {
                rpta = tbDistrito.getIdCorrZonal();
                break;
            }
        }        
        return rpta;
    }
    
    public long getIdZonal(int idProvincia) throws Exception {
        long rpta = -1;
        List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
        for (TbDistrito tbDistrito : listadoDistritos) {
            if (tbDistrito.getTbDistritoPK().getIdProvincia() == idProvincia && tbDistrito.getIdCorrZonal()!=null) {
                rpta = tbDistrito.getIdCorrZonal();
                break;
            }
        }        
        return rpta;
    }
    
    public String getDescripcionZonal(int idProvincia, int idDistrito) throws Exception {        
        String rpta = "";        
        List<TbZonal> listadoZonal = servicioListas.getListaZonales();
        Long idZonal = getIdZonal(idProvincia, idDistrito);
        for (TbZonal tbZonal : listadoZonal) {
            if (tbZonal.getIdCorrZonal().equals(idZonal)) {
                rpta = tbZonal.getDescripcionZonal();                
                break;
            }
        }        
        return rpta;
    }
    
    public String getEmailZonal(int idProvincia, int idDistrito) throws Exception {
        String rpta = "";        
        List<TbZonal> listadoZonal = servicioListas.getListaZonalesSessionConsulta();
        Long idZonal = getIdZonal(idProvincia, idDistrito);
        for (TbZonal tbZonal : listadoZonal) {
            if (tbZonal.getIdCorrZonal().equals(idZonal)) {
                rpta = tbZonal.getEmail();
                break;
            }
        }        
        return rpta;
    }
    
    public String getEmailZonal(int idProvincia) throws Exception {
        if(idProvincia == 0) return "";        
        else{
            String rpta = "";        
            List<TbZonal> listadoZonal = servicioListas.getListaZonalesSessionConsulta();                        
            Long idZonal = getIdZonal(idProvincia);
            for (TbZonal tbZonal : listadoZonal)
                if (tbZonal.getIdCorrZonal().equals(idZonal)) {
                    rpta = tbZonal.getEmail();
                    break;
                }        
            return rpta;
        }        
    }
    
    public String getEmailCobranzaZonal(int idProvincia) throws Exception {
        if(idProvincia == 0) return "";        
        else{
            String rpta = "";        
            List<TbZonal> listadoZonal = servicioListas.getListaZonalesSessionConsulta();                        
            Long idZonal = getIdZonal(idProvincia);
            for (TbZonal tbZonal : listadoZonal)
                if (tbZonal.getIdCorrZonal().equals(idZonal)) {
                    rpta = tbZonal.getEmailCobranza();
                    break;
                }        
            return rpta;
        }        
    }
    
    public String getPasswordEmailZonal(int idProvincia) throws Exception {
        if(idProvincia == 0) return "";        
        else{
            String rpta = "";        
            List<TbZonal> listadoZonal = servicioListas.getListaZonalesSessionConsulta();                        
            Long idZonal = getIdZonal(idProvincia);
            for (TbZonal tbZonal : listadoZonal)
                if (tbZonal.getIdCorrZonal().equals(idZonal)) {
                    rpta = tbZonal.getContrasena();
                    break;
                }        
            return rpta;
        }        
    }
    public String getContrasenaEmailZonal(int idProvincia) throws Exception {
        if(idProvincia == 0) return "";        
        else{
            String rpta = "";        
            List<TbZonal> listadoZonal = servicioListas.getListaZonales();
            Long idZonal = getIdZonal(idProvincia);            
            for (TbZonal tbZonal : listadoZonal)
                if (tbZonal.getIdCorrZonal().equals(idZonal)) {
                    rpta = tbZonal.getContrasena();                    
                    break;
                }        
            return rpta;
        }        
    }
    
    public TbUsuario getUsuarioPorID(String idUser) {
        TbUsuario user = null;
        try {
            user = miGestionDelegateSeguridad.buscarTbUsuario(idUser);
        } catch (Exception ex) {
            verlog.warn("getUsuario() --> Usuario No Encontrado", ex);
        }
        return user;
    }
    
    public TbUsuarioZonal obtenerTbUsuarioZonal(String idUsuario){
        TbUsuarioZonal tbUsuarioZonal = null;
        try {
            tbUsuarioZonal = miGestionDelegateSeguridad.buscarZonalUsuario(idUsuario);
        } catch (Exception e) {
            verlog.warn("obtenerTbUsuarioZonal() --> TbUsuarioZonal No Encontrado", e);
        }
        return tbUsuarioZonal;
    }
        
    public String getIdUsuarioLogueadoTipoPlataforma(){        
        return (SecurityContextHolder.getContext().getAuthentication() ==null || SecurityContextHolder.getContext().getAuthentication().getName().equals("anonymousUser")) ? Parametro.idUsuarioSistema_USUARIO_WEB.getVal():((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
    }
    
    public static Boolean isUsuarioSisgeco(){ //VERIFICACION BASICA
        return !SecurityContextHolder.getContext().getAuthentication().getName().equals("anonymousUser");
    }   
}
