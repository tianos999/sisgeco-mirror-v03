/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package analisisconsumos.business;

import java.util.List;

import org.hibernate.Session;

import analisisconsumos.dao.ConsultarDAOLocal;
import comercial.helper.Sesion;
import pojo.RegistroConsumoBean;

public class Consultar implements ConsultarLocal {
    
    @Override
    public List<RegistroConsumoBean> getHisConsPor(String per_ini, String per_fin, String nro_inscrip, int region, int zona) {
        Session s = null;
        List<RegistroConsumoBean> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultarDAOLocal.getHisConsPor(s, per_ini, per_fin, nro_inscrip, region, zona);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

//    public TbHistoricoConsumoDiario buscaTbHistoricoConsumoDiario( Object id ) {
//        return consultarDAOLocal.buscaTbHistoricoConsumoDiario(id);
//    }
    @Override
    public String getIdMedidorCliente(String num_inscrip) {
        Session s = null;
        String cad = "";
        try {
            s = Sesion.getSesionComercial();
            cad = ""+consultarDAOLocal.getIdMedidorCliente(s, num_inscrip);
        } finally {
            Sesion.cerrarSession(s);
        }
        return cad;
    }

    public ConsultarDAOLocal getConsultarDAOLocal() {
        return consultarDAOLocal;
    }

    public void setConsultarDAOLocal(ConsultarDAOLocal consultarDAOLocal) {
        this.consultarDAOLocal = consultarDAOLocal;
    }
    ConsultarDAOLocal consultarDAOLocal;
}
