/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.bussiness;

import catastro.dao.AdministrarTablasDAO;
import comercial.entity.TbAvanceCicloConsumoImporte;
import comercial.entity.TbPeriodo;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import facturacion.dao.AdministrarConsumosAguaDAOLocal;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import medicion.dao.AdministrarPadronLecturasDAOLocal;
import org.hibernate.Session;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import seguridad.servicios.ServicioUsuario;
import to.TO_GestionCobranzaTotales;
import to.TO_GestionMedicionConsumosTotales;

/**
 *
 * @author kelly
 */
public class AdministrarConsumosAguaBusiness implements AdministrarConsumosAguaBusinessLocal {

    AdministrarConsumosAguaDAOLocal administrarConsumosAguaDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    AdministrarTablasDAO administrarTablasDAO;
    AdministrarPadronLecturasDAOLocal administrarPadronLecturasDAOLocal;

    public AdministrarConsumosAguaDAOLocal getAdministrarConsumosAguaDAOLocal() {
        return administrarConsumosAguaDAOLocal;
    }

    public void setAdministrarConsumosAguaDAOLocal(AdministrarConsumosAguaDAOLocal administrarConsumosAguaDAOLocal) {
        this.administrarConsumosAguaDAOLocal = administrarConsumosAguaDAOLocal;
    }

    public AdministrarTablasDAO getAdministrarTablasDAO() {
        return administrarTablasDAO;
    }

    public void setAdministrarTablasDAO(AdministrarTablasDAO administrarTablasDAO) {
        this.administrarTablasDAO = administrarTablasDAO;
    }

    public AdministrarPadronLecturasDAOLocal getAdministrarPadronLecturasDAOLocal() {
        return administrarPadronLecturasDAOLocal;
    }

    public void setAdministrarPadronLecturasDAOLocal(AdministrarPadronLecturasDAOLocal administrarPadronLecturasDAOLocal) {
        this.administrarPadronLecturasDAOLocal = administrarPadronLecturasDAOLocal;
    }

    @Override
    public List<TbAvanceCicloConsumoImporte> consultarAvanceConsumoAgua() throws Exception {
        Session s = null;
        List<TbAvanceCicloConsumoImporte> listTbAvanceCicloConsumoImporte = new ArrayList();
        try{
            int provincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int distrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            s = Sesion.getSesionComercial();
            TbPeriodo tbPeriodo = administrarPadronLecturasDAOLocal.buscarPeriodoActual(s);            
            int anio = tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio();
            int mes = tbPeriodo.getTbPeriodoPK().getIdPeriodoMes();
            if (provincia != 0) {
                if (distrito != 0) {
                    TbAvanceCicloConsumoImporte tb = administrarConsumosAguaDAOLocal.consultarAvanceConsumoAgua(s, provincia, distrito, 1, anio, mes);
                    if (tb != null) {
                        listTbAvanceCicloConsumoImporte.add(tb);
                    }
                } else {
                    listTbAvanceCicloConsumoImporte = administrarConsumosAguaDAOLocal.consultarAvanceConsumoAguaTodosDistritos(s, anio, mes, provincia);
                }
            }
        }finally{
            Sesion.cerrarSession(s);
        }
        return listTbAvanceCicloConsumoImporte;
    }
}
