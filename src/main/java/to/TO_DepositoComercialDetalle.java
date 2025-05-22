/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.sql.Date;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author cmop
 */
public class TO_DepositoComercialDetalle implements Serializable{
    private Long idCorrDepositosComerciales;
    private long idEstadoDepositoComercialT;
    private Date fechaGeneracion;
    private String idUsuarioGeneracion;
    private Date fechaRemito;
    private String idUsuarioRemito;
    private Date fechaRegistroVouchers;
    private String idUsuarioRegistroVouchers;
//    private List<TbDepositosComercialesVouchersBancarios> tbDepositosComercialesVouchersBancariosCollection;
//    private List<TbDepositosComercialesRemitoDetalle> tbDepositosComercialesRemitoDetalleCollection;
//    private TbOficinaRecaudacion tbOficinaRecaudacion;
}
