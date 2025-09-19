package seguridad.servicios;

import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbLocalidad;
import comercial.entity.TbProvincia;
import comercial.entity.TbZonal;
import comercial.helper.Parametro;
import exceptions.ExceptionUsuario;
import helper.Fecha;
import helper.Ses;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Collection;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;
import pojo.Usuario;
import servicio.ServicioListas;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.entity.TbUsuarioZonal;

@Service
public class ServicioUsuario {

  private static final Logger verlog = LoggerFactory.getLogger(ServicioUsuario.class);

  private final DelegateUsuarioBrigde delegate;
  private ServicioListas servicioListas;

  @Value("${entorno}")
  private String entorno;

  @Autowired
  public ServicioUsuario(DelegateUsuarioBrigde delegate) {
    this.delegate = delegate;
  }

  public ServicioListas getServicioListas() {
    return servicioListas;
  }

  @Autowired
  public void setServicioListas(@Lazy ServicioListas servicioListas) {
    this.servicioListas = servicioListas;
  }

  public DelegateUsuarioBrigde getDelegate() {
    return delegate;
  }

  public String getUsuarioLogueado() {
    TbUsuario user = this.getUsuario();

    if (user == null) {
      return null;
    }

    return user.getNombreCalculado();
  }

  public String getNombreCompleto() {
    TbUsuario user = this.getUsuario();

    if (user == null) {
      return null;
    }

    return user.getNombreCompleto();
  }

  public String getUsuarioLogueadoPlataforma() {
    return this.getUsuarioPlataforma().getNombreCalculado();
  }

  public String getUsuarioFecha() throws Exception {

    TbUsuario user = this.getUsuario();

    if (user == null) {
      return null;
    }

    Fecha fecha = new Fecha(user.getFechaCreacion(), "E, dd 'de' MMM 'del' yyyy HH:mm");

    return fecha.getFecha().toUpperCase();
  }

  public TbUsuario getUsuario() {
    TbUsuario user = null;
    String username = Ses.getAuthUsername();

    if (username == null) {
      return user;
    }

    try {
      user = delegate.buscarTbUsuario(username);
    } catch (Exception ex) {
      verlog.warn("getUsuario() --> Usuario No Encontrado", ex);
    }

    return user;
  }

  public String getEmailUsuario() {

    String email = "";
    String username = Ses.getAuthUsername();

    if (username == null) {
      return email;
    }

    TbUsuario user;

    try {
      user = delegate.buscarTbUsuario(username);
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
      user = delegate.buscarTbUsuario(idUser);
    } catch (Exception ex) {
      verlog.warn("getUsuario() --> Usuario No Encontrado", ex);
    }
    return user;
  }

  public String getDniUsuario() {
    return Ses.getAuthUsername();
  }

  public String getDniUsuarioPlataforma() {
    return getIdUsuarioLogueadoTipoPlataforma();
  }

  public String getZonalUsuarioLogueado() {
    String rpta = "SIN ZONAL";
    
    try {
      String idUser = getIdUsuarioLogueadoTipoPlataforma();
      TbUsuarioZonal zonal = delegate.buscarZonalUsuario(idUser);
      
      if (zonal == null) {
        return rpta;
      }
      
      List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
      
      if (listadoDistritos == null || listadoDistritos.isEmpty()) {
        return rpta;
      }
      
      for (TbDistrito tbDistrito : listadoDistritos) {
        
        TbDistritoPK PK = tbDistrito.getTbDistritoPK();
        
        if (PK == null) {
          continue;
        }
        
        boolean condition01 = PK.getIdProvincia() == zonal.getIdProvincia();
        boolean condition02 = PK.getIdDistrito() == zonal.getIdDistrito();
        
        if (condition01 && condition02) {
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
    
    if (listadoDistritos == null || listadoDistritos.isEmpty()) {
      return rpta;
    }
    
    for (TbDistrito tbDistrito : listadoDistritos) {
      if (tbDistrito.getDescripcionDistrito().trim().equals(rpta.trim())) {
        
        TbDistritoPK PK = tbDistrito.getTbDistritoPK();
        
        if (PK == null) {
          continue;
        }
        
        rpta = Integer.toString(PK.getIdProvincia());
        modificada = true;
        break;
      }
    }
    
    if (!modificada) {
      rpta = "-1";
    }
    
    return rpta;
  }

  public Integer getIdProvinciaUsuario(String distrito) {
    Integer rpta = null;

    List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
    
    if (listadoDistritos == null || listadoDistritos.isEmpty()) {
      return rpta;
    }
    
    for (TbDistrito tbDistrito : listadoDistritos) {
      if (tbDistrito.getDescripcionDistrito().trim().equalsIgnoreCase(distrito)) {
        TbDistritoPK PK = tbDistrito.getTbDistritoPK();
        
        if (PK == null) {
          continue;
        }
        
        rpta = PK.getIdProvincia();
        break;
      }
    }
    return rpta;
  }

  public int getIdProvinciaUsuario() throws Exception {
    int rpta = -1;
    List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
    
    if (listadoDistritos == null || listadoDistritos.isEmpty()) {
      return rpta;
    }
    
    for (TbDistrito tbDistrito : listadoDistritos) {
      
      String descDistrito = tbDistrito.getDescripcionDistrito();
      
      if (StringUtils.isBlank(descDistrito)) {
        continue;
      }
      
      if (descDistrito.trim().equals(getUsuarioLogueadoDescripcionDistrito())) {
        
        TbDistritoPK PK = tbDistrito.getTbDistritoPK();
        
        if (PK == null) {
          continue;
        }
        
        rpta = PK.getIdProvincia();
        break;
      }
    }
    return rpta;
  }

  public String getDescripcionProvincia(int idProvincia) {
    String rpta = "NO ENCONTRADA";
    List<TbProvincia> listadoProvincias = servicioListas.getListadoProvincias();
    
    if (listadoProvincias == null || listadoProvincias.isEmpty()) {
      return rpta;
    }
    
    for (TbProvincia tbProvincia : listadoProvincias) {
      if (tbProvincia != null && tbProvincia.getIdProvincia() == idProvincia) {
        rpta = tbProvincia.getDescripcionProvincia();
        break;
      }
    }
    return rpta;
  }

  public Integer getIdDistritoUsuario(String distrito) {
    Integer rpta = null;
    List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
    for (TbDistrito tbDistrito : listadoDistritos) {
      if (tbDistrito.getDescripcionDistrito().trim().equalsIgnoreCase(distrito)) {
        rpta = tbDistrito.getTbDistritoPK().getIdDistrito();
        break;
      }
    }
    return rpta;
  }

  public int getIdDistritoUsuario() throws Exception {
    int rpta = -1;
    List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
    for (TbDistrito tbDistrito : listadoDistritos) {
      if (tbDistrito.getDescripcionDistrito().trim()
              .equals(getUsuarioLogueadoDescripcionDistrito())) {
        rpta = tbDistrito.getTbDistritoPK().getIdDistrito();
        break;
      }
    }
    return rpta;
  }

  public String getDescripcionDistrito(int idProvincia, int idDistrito) {
    String rpta = "NO ENCONTRADO";
    List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
    
    if (listadoDistritos == null || listadoDistritos.isEmpty()) {
      return rpta;
    }
    
    for (TbDistrito tbDistrito : listadoDistritos) {
      
      TbDistritoPK PK = tbDistrito.getTbDistritoPK();
      
      if (PK == null) {
        continue;
      }
      
      boolean condition01 = PK.getIdProvincia() == idProvincia;
      boolean condition02 = PK.getIdDistrito() == idDistrito;
      
      if (condition01 && condition02) {
        rpta = tbDistrito.getDescripcionDistrito();
        break;
      }
    }
    return rpta;
  }

  public String getAbreviaturaZonal(int idProvincia, int idDistrito) throws Exception {
    String rpta = "NO ENCONTRADO";
    long idZonal = 0;
    List<TbZonal> listadoZonales = servicioListas.getListaZonales();
    List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
    
    if (listadoDistritos == null || listadoDistritos.isEmpty()) {
      return rpta;
    }
    
    for (TbDistrito tbDistrito : listadoDistritos) {
      TbDistritoPK PK = tbDistrito.getTbDistritoPK();
      
      if (PK == null) {
        continue;
      }
      
      boolean condition01 = PK.getIdDistrito() == idDistrito;
      boolean condition02 = PK.getIdProvincia() == idProvincia;
      
      if (condition01 && condition02) {
        idZonal = tbDistrito.getIdCorrZonal();
        break;
      }
    }
    
    if (idZonal != 0 && !listadoZonales.isEmpty()) {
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
    if (!modificada) {
      rpta = "-1";
    }
    return rpta;
  }

  public void verificarUsuarioProvDist(int idProvincia, int idDistrito) throws ExceptionUsuario {
    if (!getIdUsuarioLogueadoTipoPlataforma()
            .equals(Parametro.idUsuarioSistema_USUARIO_WEB.getVal())) {
      int idProvinciaUsuario = Integer.parseInt(getUsuarioLogueadoProvincia());
      String desProvinciaUsuario = getDescripcionProvincia(idProvinciaUsuario);
      String desProvincia = getDescripcionProvincia(idProvincia);
      int idDistritoUsuario = Integer.parseInt(getUsuarioLogueadoDistrito());
      String desDistritoUsuario = getDescripcionDistrito(idProvinciaUsuario, idDistritoUsuario);
      String desDistrito = getDescripcionDistrito(idProvincia, idDistrito);
      if (idProvinciaUsuario != 0) {
        if (idProvinciaUsuario == idProvincia) {
          if (idDistritoUsuario != 0 && idDistritoUsuario != idDistrito) {
            throw new ExceptionUsuario("USUARIO NO TIENE ALCANCE A " + desProvincia + "/"
                    + desDistrito + ", OPERACION NO PERTENECE A SU DISTRITO ASIGNADO "
                    + desProvinciaUsuario + "/" + desDistritoUsuario);
          }
        } else {
          throw new ExceptionUsuario("USUARIO NO TIENE ALCANCE A " + desProvincia + "/"
                  + desDistrito + ", OPERACION NO PERTENECE A SU PROVINCIA ASIGNADO "
                  + desProvinciaUsuario + "/" + desDistritoUsuario);
        }
      }
    }
  }

  public void verificarProvDistSeleccionado(int idProvincia, int idDistrito,
          int idProvinciaSeleccionado, int idDistritoSeleccionado) throws ExceptionUsuario {
    String desProvinciaSeleccionado = getDescripcionProvincia(idProvinciaSeleccionado);
    String desProvincia = getDescripcionProvincia(idProvincia);
    String desDistritoSeleccionado =
            getDescripcionDistrito(idProvinciaSeleccionado, idDistritoSeleccionado);
    String desDistrito = getDescripcionDistrito(idProvincia, idDistrito);
    if (idProvinciaSeleccionado != 0) {
      if (idProvinciaSeleccionado == idProvincia) {
        if (idDistritoSeleccionado != 0 && idDistritoSeleccionado != idDistrito) {
          throw new ExceptionUsuario("USUARIO NO TIENE ALCANCE A " + desProvincia + "/"
                  + desDistrito + ", OPERACION NO PERTENECE A SU DISTRITO SELECCIONADO "
                  + desProvinciaSeleccionado + "/" + desDistritoSeleccionado);
        }
      } else {
        throw new ExceptionUsuario("USUARIO NO TIENE ALCANCE A " + desProvincia + "/" + desDistrito
                + ", OPERACION NO PERTENECE A SU PROVINCIA SELECCIONADO " + desProvinciaSeleccionado
                + "/" + desDistritoSeleccionado);
      }
    }
  }

  @SuppressWarnings("unused")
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
    String pageTargetUrl;
    boolean st = false;
    if (authentication.isAuthenticated()) {
      Collection<? extends GrantedAuthority> col = authentication.getAuthorities();
      for (GrantedAuthority grantedAuthority : col) {
        if (grantedAuthority.getAuthority().equals("PERFIL_SISGECO")) {
          st = true;
          break;
        }
      }
      if (!authentication.getCredentials().toString().trim()
              .equals(authentication.getName().trim())) {
        if (st) {
          TbUsuario usuario;
          try {
            usuario = delegate.buscarTbUsuario(authentication.getName().trim());
          } catch (Exception ex) {
            usuario = null;
          }
          if (usuario != null) {
            if (usuario.getFlagSesionIniciada()) {
              pageTargetUrl = "login.htm";
            } else {
              pageTargetUrl = "sistemaComercial.htm";
            }
          } else {
            pageTargetUrl = "login.htm";
          }
        } else {
          if (request.getSession(false) != null) {
            request.getSession(false).invalidate();
          }
          pageTargetUrl = "login.htm";
        }
      } else {
        pageTargetUrl = "cambiarContrasena.htm";
      }

    } else {
      pageTargetUrl = "login.htm";
    }

    return pageTargetUrl;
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
      user = delegate.buscarTbUsuario(idUsuario);
    } catch (Exception ex) {
      verlog.warn("getUsuario() --> Usuario No Encontrado", ex);
    }
    return user;
  }

  public List<Usuario> getListaUsuarioNotificar(String idTipoNotificacionT, int idProvincia,
          int idDistrito) {

    List<Usuario> listaUsuariosNotificar = null;
    try {
      listaUsuariosNotificar =
              delegate.getListaUsuarioNotificar(idTipoNotificacionT, idProvincia, idDistrito);
    } catch (Exception ex) {
      verlog.warn("getListaUsuarioNotificar() --> Lista de Usuario No Encontrado", ex);
    }
    return listaUsuariosNotificar;
  }

  public long getIdLocalidad(int idProvincia, int idDistrito) throws Exception {
    long rpta = -1;
    List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
    
    if (listadoDistritos == null || listadoDistritos.isEmpty()) {
      return rpta;
    }
    
    for (TbDistrito tbDistrito : listadoDistritos) {
      
      TbDistritoPK PK = tbDistrito.getTbDistritoPK();
      
      if (PK == null) {
        continue;
      }
      
      boolean condition01 = PK.getIdProvincia() == idProvincia;
      boolean condition02 = PK.getIdDistrito() == idDistrito;
      
      if (condition01 && condition02) {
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

  public long getIdZonal(int idProvincia, int idDistrito) {
    long rpta = -1;
    List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
    
    if (listadoDistritos == null || listadoDistritos.isEmpty()) {
      return rpta;
    }
    
    for (TbDistrito tbDistrito : listadoDistritos) {
      
      TbDistritoPK PK = tbDistrito.getTbDistritoPK();
      
      if (PK == null) {
        continue;
      }
      
      boolean condition01 = PK.getIdProvincia() == idProvincia;
      boolean condition02 = PK.getIdDistrito() == idDistrito;
      
      if (condition01 && condition02) {
        rpta = tbDistrito.getIdCorrZonal();
        break;
      }
    }
    return rpta;
  }

  public long getIdZonal(int idProvincia) {
    long rpta = -1;
    List<TbDistrito> listadoDistritos = servicioListas.getListadoDistritos();
    
    if (listadoDistritos == null || listadoDistritos.isEmpty()) {
      return rpta;
    }
    
    for (TbDistrito tbDistrito : listadoDistritos) {
      
      TbDistritoPK PK = tbDistrito.getTbDistritoPK();
      
      if (PK == null) {
        continue;
      }
      
      boolean condition01 = PK.getIdProvincia() == idProvincia;
      boolean condition02 = tbDistrito.getIdCorrZonal() != null;
      
      if (condition01 && condition02) {
        rpta = tbDistrito.getIdCorrZonal();
        break;
      }
    }
    return rpta;
  }

  @SuppressWarnings("unused")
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
    if (idProvincia == 0) {
      return "";
    } else {
      String rpta = "";
      List<TbZonal> listadoZonal = servicioListas.getListaZonalesSessionConsulta();
      Long idZonal = getIdZonal(idProvincia);
      for (TbZonal tbZonal : listadoZonal) {
        if (tbZonal.getIdCorrZonal().equals(idZonal)) {
          rpta = tbZonal.getEmail();
          break;
        }
      }
      return rpta;
    }
  }

  public String getEmailCobranzaZonal(int idProvincia) throws Exception {
    if (idProvincia == 0) {
      return "";
    } else {
      String rpta = "";
      List<TbZonal> listadoZonal = servicioListas.getListaZonalesSessionConsulta();
      Long idZonal = getIdZonal(idProvincia);
      for (TbZonal tbZonal : listadoZonal) {
        if (tbZonal.getIdCorrZonal().equals(idZonal)) {
          rpta = tbZonal.getEmailCobranza();
          break;
        }
      }
      return rpta;
    }
  }

  public String getPasswordEmailZonal(int idProvincia) throws Exception {
    if (idProvincia == 0) {
      return "";
    } else {
      String rpta = "";
      List<TbZonal> listadoZonal = servicioListas.getListaZonalesSessionConsulta();
      Long idZonal = getIdZonal(idProvincia);
      for (TbZonal tbZonal : listadoZonal) {
        if (tbZonal.getIdCorrZonal().equals(idZonal)) {
          rpta = tbZonal.getContrasena();
          break;
        }
      }
      return rpta;
    }
  }

  public String getContrasenaEmailZonal(int idProvincia) throws Exception {
    if (idProvincia == 0) {
      return "";
    } else {
      String rpta = "";
      List<TbZonal> listadoZonal = servicioListas.getListaZonales();
      Long idZonal = getIdZonal(idProvincia);
      for (TbZonal tbZonal : listadoZonal) {
        if (tbZonal.getIdCorrZonal().equals(idZonal)) {
          rpta = tbZonal.getContrasena();
          break;
        }
      }
      return rpta;
    }
  }

  public TbUsuario getUsuarioPorID(String idUser) {
    TbUsuario user = null;
    try {
      user = delegate.buscarTbUsuario(idUser);
    } catch (Exception ex) {
      verlog.warn("getUsuario() --> Usuario No Encontrado", ex);
    }
    return user;
  }

  public TbUsuarioZonal obtenerTbUsuarioZonal(String idUsuario) {
    TbUsuarioZonal tbUsuarioZonal = null;
    try {
      tbUsuarioZonal = delegate.buscarZonalUsuario(idUsuario);
    } catch (Exception e) {
      verlog.warn("obtenerTbUsuarioZonal() --> TbUsuarioZonal No Encontrado", e);
    }
    return tbUsuarioZonal;
  }

  public String getIdUsuarioLogueadoTipoPlataforma() {
    return Ses.getAuthUsername();
  }

  public static Boolean isUsuarioSisgeco() {
    return !Ses.isAnonymousUser();
  }
}
