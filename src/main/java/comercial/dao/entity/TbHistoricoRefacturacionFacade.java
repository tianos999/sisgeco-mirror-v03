/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbHistoricoRefacturacion;

/**
 *
 * @author jacostap
 */
public class TbHistoricoRefacturacionFacade extends AbstractFacade<TbHistoricoRefacturacion> implements TbHistoricoRefacturacionFacadeLocal{
    public TbHistoricoRefacturacionFacade(){
        super(TbHistoricoRefacturacion.class);
    }
}
