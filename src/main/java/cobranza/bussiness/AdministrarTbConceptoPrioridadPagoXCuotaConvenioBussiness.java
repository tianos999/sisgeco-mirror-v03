/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cobranza.bussiness;

import cobranza.dao.AdministrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal;
import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import comercial.helper.Sesion;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public class AdministrarTbConceptoPrioridadPagoXCuotaConvenioBussiness implements AdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal {

    @Override
    public List<TbConceptoPrioridadPagoXCuotaConvenio> buscarConceptoPrioridad() throws Exception {
        Session s = null;
        List<TbConceptoPrioridadPagoXCuotaConvenio> list = new ArrayList<TbConceptoPrioridadPagoXCuotaConvenio>();
        try {
            s = Sesion.getSesionComercial();
            list = administrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal.buscarConceptoPrioridad(s);

        } finally {
            Sesion.cerrarSession(s);
        }
        return list;
    }

    @Override
    public boolean guardaConceptoPrioridad(Long id_concepto, Integer prioridad) throws Exception {
//        Session s = null;
        boolean flag;
        flag = false;
        try {
//            s = Sesion.getSesionComercial();
           // TbConceptoPrioridadPagoXCuotaConvenio tbcp = administrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal.buscarConceptoPorPrioridad(s, prioridad);
            //if (tbcp != null) {
           //     flag= false;
           //     throw new ExceptionComercial("PRIORIDAD Nro " + prioridad + " YA SE ENCUENTRA ASIGNADA AL CONCEPTO Nro " + tbcp.getIdConcepto());
          //  } else {
                flag = administrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal.guardaConceptoPrioridad(id_concepto, prioridad);
          //  }
        }
        catch (Exception e) {
            throw e;
        }
        return flag;
    }

    public AdministrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal getAdministrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal() {
        return administrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal;
    }

    public void setAdministrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal(AdministrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal administrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal) {
        this.administrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal = administrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal;
    }
    private AdministrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal administrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal;
}
