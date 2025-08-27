package to;

import java.util.List;
import comercial.entity.TbSolicitudServicioTipoUso;
/**
 *
 * @author EPS SEDACUSCO - OFIN
 */
public class TO_SolicitudServicioTipoUso {
	
      private int idTipoUso;
      private int cantidad;
      private List<TO_SolicitudServicioTipoUso> listaUnidadesUso;

    public TO_SolicitudServicioTipoUso() {
      
    }

    public TO_SolicitudServicioTipoUso(TbSolicitudServicioTipoUso tbSolicitudServicioTipoUso) {
        this.idTipoUso=tbSolicitudServicioTipoUso.getIdTipoUso();
        this.cantidad=tbSolicitudServicioTipoUso.getCantidad();
    }
    

    public List<TO_SolicitudServicioTipoUso> getListaUnidadesUso() {
        return listaUnidadesUso;
    }

    public void setListaUnidadesUso(List<TO_SolicitudServicioTipoUso> listaUnidadesUso) {
        this.listaUnidadesUso = listaUnidadesUso;
    }

    public int getIdTipoUso() {
        return idTipoUso;
    }

    public void setIdTipoUso(int idTipoUso) {
        this.idTipoUso = idTipoUso;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
