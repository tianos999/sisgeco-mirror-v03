/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbDocumentosEscaneados;

@Repository
public class TbDocumentosEscaneadosFacade extends AbstractFacade<TbDocumentosEscaneados> implements TbDocumentosEscaneadosFacadeLocal {
    
    public TbDocumentosEscaneadosFacade() {
        super(TbDocumentosEscaneados.class);
    }

	@Override
	public List<TbDocumentosEscaneados> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
