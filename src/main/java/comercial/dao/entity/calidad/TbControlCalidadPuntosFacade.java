/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.calidad;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbControlCalidadPuntos;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cmop
 */
public class TbControlCalidadPuntosFacade extends AbstractFacade<TbControlCalidadPuntos> implements TbControlCalidadPuntosFacadeLocal {

    public TbControlCalidadPuntosFacade() {
        super(TbControlCalidadPuntos.class);
    }

    @Override
    public List<TbControlCalidadPuntos> listarTodosTbControlCalidadPuntosFacade(Session s){
       List<TbControlCalidadPuntos> lista;
       
       String hql = """
			FROM TbControlCalidadPuntos
			WHERE idCodigoPunto NOT LIKE 'RDN%'
			ORDER BY idCodigoPunto
		""";
       
        lista = s.createNamedQuery(hql, TbControlCalidadPuntos.class)
    		.list();
        
        return lista;  
    }
    
}
