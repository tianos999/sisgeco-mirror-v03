/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package contabilidad.dao;

import comercial.entity.TbDepositosComercialesVouchersTarjetas;
import comercial.helper.Sesion;
import org.hibernate.Session;

/**
 *
 * @author Luis Gabriel
 */
public class ContabilidadDAO {

    public TbDepositosComercialesVouchersTarjetas buscarDepositosComercialesVouchersTarjetas(String fecha, Long idLocalidad, Long idTipoPago, Integer idGrupo) throws Exception {
        Session s = null;
        TbDepositosComercialesVouchersTarjetas tbDepositosComercialesVouchersTarjetas = null;
        try {
            s = Sesion.getSesionComercial();
            tbDepositosComercialesVouchersTarjetas = (TbDepositosComercialesVouchersTarjetas) s.createSQLQuery("SELECT * FROM tb_depositos_comerciales_vouchers_tarjetas WHERE fecha='" + fecha + "' AND id_corr_localidad=" + idLocalidad + " AND id_grupo_recaudador_t = " + idGrupo + " AND id_corr_tipo_pago_recibo=" + idTipoPago + (idTipoPago == 13 ? " AND id_tarjeta_adicional_t <> '5' " : (idTipoPago == 14 ? " AND id_tarjeta_adicional_t = '3' ;" : (idTipoPago == 17 ? " AND id_tarjeta_adicional_t <> '7';" : (" AND id_tarjeta_adicional_t <> '8';")))))//deberia ser 3 nomas para mastercard
                    .addEntity(TbDepositosComercialesVouchersTarjetas.class)
                    .uniqueResult();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbDepositosComercialesVouchersTarjetas;

    }

    public TbDepositosComercialesVouchersTarjetas buscarDepositosComercialesVouchersTarjetas_adicional(String fecha, Long idLocalidad, Long idTipoTarjeta, String idTarjetaAdicional, Integer idGrupo) throws Exception {
        Session s = null;
        TbDepositosComercialesVouchersTarjetas tbDepositosComercialesVouchersTarjetas = null;
        try {
            s = Sesion.getSesionComercial();
            tbDepositosComercialesVouchersTarjetas = (TbDepositosComercialesVouchersTarjetas) s.createSQLQuery("SELECT * FROM tb_depositos_comerciales_vouchers_tarjetas WHERE fecha='" + fecha + "' AND id_corr_localidad=" + idLocalidad + " AND id_corr_tipo_pago_recibo=" + idTipoTarjeta + " AND id_tarjeta_adicional_t = '" + idTarjetaAdicional + "' AND id_grupo_recaudador_t = " + idGrupo + " ;")
                    .addEntity(TbDepositosComercialesVouchersTarjetas.class)
                    .uniqueResult();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbDepositosComercialesVouchersTarjetas;

    }
}
