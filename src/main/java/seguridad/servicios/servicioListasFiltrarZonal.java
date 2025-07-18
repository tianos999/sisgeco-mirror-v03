package seguridad.servicios;

import comercial.entity.TbDistrito;
import comercial.entity.TbProvincia;
import helper.Utiles_Convert_Entidad_TO;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import servicio.ServicioListas;
import to.TO_Provincia;
import net.sf.json.JSONSerializer;

@Service
public class servicioListasFiltrarZonal {

    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioListas sl;

    public servicioListasFiltrarZonal() {
    }

    public void setSl(ServicioListas sl) {
        this.sl = sl;
    }

    public ServicioListas getSl() {
        return sl;
    }

    public List<TbDistrito> filtrarListadoDistritosUsuario(int provincia) throws Exception {
        int distrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
        return filtrarListadoDistritos(provincia, distrito,false);
    }
    
    //Se agrego el parametro todos. Si es true devuelve la 0|Todo Provincia. Por ejemplo 0|Todo Piura, Si es false solo devuelve los distritos de dicha provincia.    
    public List<TbDistrito> filtrarListadoDistritos(int provincia, int distrito,Boolean todos) throws Exception {
        List<TbDistrito> tempDistrito = new ArrayList<TbDistrito>(1);
        tempDistrito.addAll(sl.getListadoDistritos());

        List<TbDistrito> tempDistritoRemover = new ArrayList(1);
        if (provincia == 0) {
            for (TbDistrito tbDistrito : tempDistrito) {
                if (tbDistrito.getTbDistritoPK().getIdProvincia() != provincia) {
                    tempDistritoRemover.add(tbDistrito);
                }
            }
            tempDistrito.removeAll(tempDistritoRemover);
        } else {
            for (TbDistrito tbDistrito : tempDistrito) {
                if (tbDistrito.getTbDistritoPK().getIdProvincia() != provincia) {
                    tempDistritoRemover.add(tbDistrito);
                } else {
                    if (tbDistrito.getTbDistritoPK().getIdDistrito() == 0) {
                        if(!todos)tempDistritoRemover.add(tbDistrito);
                    }
                }
            }
            tempDistrito.removeAll(tempDistritoRemover);
            tempDistritoRemover.clear();
        }


        return tempDistrito;
    }

    public List<TbProvincia> filtrarListadoProvincias(int provincia) throws Exception {
        List<TbProvincia> tempProvincia = new ArrayList<>(1);
        List<TbProvincia> tempProvinciaRemover = new ArrayList<>(1);
        tempProvincia.addAll(sl.getListadoProvincias());
        if (provincia != 0) {
            for (TbProvincia tp : tempProvincia) {
                if (tp.getIdProvincia() != provincia) {
                    tempProvinciaRemover.add(tp);
                }
            }
            tempProvincia.removeAll(tempProvinciaRemover);
        } else {
            for (TbProvincia tp : tempProvincia) {
                if (tp.getIdProvincia() == 0) {
                    tempProvinciaRemover.add(tp);
                    break;
                }
            }
            tempProvincia.removeAll(tempProvinciaRemover);
        }
        return tempProvincia;
    }

    public List<TbProvincia> obtenerTodosProvincias(int provincia) throws Exception {
        List<TbProvincia> tempProvincia = new ArrayList<>(1);
        if (provincia != 0) {
            tempProvincia.addAll(this.filtrarListadoProvincias(provincia));
        } else {
            tempProvincia.addAll(sl.getListadoProvincias());
        }
        return tempProvincia;
    }
    
	public String filtrarListadoProvinciasString() throws Exception {
		
		String out = "";
		
		List<TbProvincia> provinciasLst = this.filtrarListadoProvincias(0);
		
		if (provinciasLst == null || provinciasLst.isEmpty()) {
			return out;
		}
		
		ArrayList<TbProvincia> provincias = new ArrayList<TbProvincia>(provinciasLst);
		List<TO_Provincia> provinciasATO = Utiles_Convert_Entidad_TO.convierteProvinciasATO(provincias);
		
		if (provinciasATO != null && !provinciasATO.isEmpty()) {
			out = JSONSerializer.toJSON(provinciasATO).toString();
		}
		
		return out;
	}
}