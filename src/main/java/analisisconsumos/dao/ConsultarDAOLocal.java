/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao;

import org.hibernate.Session;

import pojo.RegistroConsumoBean;

/**
 *
 * @author Vanessa Velarde Silva
 */

public interface ConsultarDAOLocal {

    public java.util.List<RegistroConsumoBean> getHisConsPor(Session s,java.lang.String per_ini, java.lang.String per_fin, java.lang.String nro_inscrip, int region, int zona);

    public java.lang.String getIdMedidorCliente(Session s,java.lang.String num_inscrip);    
}
