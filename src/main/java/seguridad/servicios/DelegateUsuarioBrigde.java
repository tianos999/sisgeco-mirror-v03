package seguridad.servicios;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import pojo.Usuario;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.entity.TbUsuarioZonal;

@Service
public class DelegateUsuarioBrigde {

  private final ServicioUsuario servicioUsuario;

  public SeguridadDelegate getSeguridadDelegate() {
    return seguridadDelegate;
  }

  private final SeguridadDelegate seguridadDelegate;

  @Autowired
  public DelegateUsuarioBrigde(@Lazy ServicioUsuario servicioUsuario,
      @Lazy SeguridadDelegate seguridadDelegate) {
    this.servicioUsuario = servicioUsuario;
    this.seguridadDelegate = seguridadDelegate;
  }

  public TbUsuario buscarTbUsuario(String dni) throws Exception {
    return seguridadDelegate.buscarTbUsuario(dni);
  }

  public TbUsuarioZonal buscarZonalUsuario(String dni) throws Exception {
    return seguridadDelegate.buscarZonalUsuario(dni);
  }

  public List<Usuario> getListaUsuarioNotificar(String tipo, int prov, int dist) throws Exception {
    return seguridadDelegate.getListaUsuarioNotificar(tipo, prov, dist);
  }

  public TbUsuario getUsuario() {
    return servicioUsuario.getUsuario();
  }

  public String getZonalUsuarioLogueado() {
    return servicioUsuario.getZonalUsuarioLogueado();
  }
}
