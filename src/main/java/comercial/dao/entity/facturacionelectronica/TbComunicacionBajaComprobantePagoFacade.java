/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbComunicacionBajaComprobantePago;

/**
 *
 * @author jacostap
 */
@Repository
public class TbComunicacionBajaComprobantePagoFacade extends AbstractFacade<TbComunicacionBajaComprobantePago> implements TbComunicacionBajaComprobantePagoFacadeLocal{
    
    public TbComunicacionBajaComprobantePagoFacade(){
        super(TbComunicacionBajaComprobantePago.class);
    }

	@Override
	public List<TbComunicacionBajaComprobantePago> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
