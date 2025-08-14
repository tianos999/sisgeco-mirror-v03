package servicio;

import comercial.entity.TbObjetoTipo;
import controlmedidores.delegate.GestionDelegate;
import helperWeb.NombreTabla;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author JACOSTA
 */
@Service("myServicioDescObjetoTipo")
public class ServicioDescObjetoTipo {
  
  @Autowired
  private GestionDelegate gestionDelegate;
  private List<TbObjetoTipo> listaObjetoTipo = new ArrayList(1);

  public ServicioDescObjetoTipo() {}

  public String getDescObjeto(NombreTabla idTabla, String idObjeto) {
    String descObjeto = "";
    try {
      if (listaObjetoTipo != null) {
        for (TbObjetoTipo temp : listaObjetoTipo) {
          if (temp.getTbObjetoTipoPK().getIdTablaTipo().trim().equals(idTabla.getId().trim())
              && temp.getTbObjetoTipoPK().getIdObjetoTipo().trim().equals(idObjeto.trim())) {
            descObjeto = temp.getDescripcion();
            break;
          }
        }
      }
    } catch (Exception e) {
    }
    return descObjeto;
  }

  public void cargaListaObjetoTipo() throws Exception {
    listaObjetoTipo = gestionDelegate.buscarAllObjetoTipo();

  }

  public GestionDelegate getGestionDelegate() {
    return gestionDelegate;
  }

  public void setGestionDelegate(GestionDelegate gestionDelegate) {
    this.gestionDelegate = gestionDelegate;

  }

  public List<TbObjetoTipo> getListaObjetoTipo() {
    return listaObjetoTipo;
  }

  public void setListaObjetoTipo(List<TbObjetoTipo> listaObjetoTipo) {
    this.listaObjetoTipo = listaObjetoTipo;
  }

}
