/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.business;

import pojo.RegistroConsumoBean;

public interface ConsultarLocal {

    public java.util.List<RegistroConsumoBean> getHisConsPor(java.lang.String per_ini, java.lang.String per_fin, java.lang.String nro_inscrip, int region, int zona);

    public java.lang.String getIdMedidorCliente(java.lang.String num_inscrip);

}
