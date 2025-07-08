/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.calidad;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbControlCalidadParametros;
import java.math.BigDecimal;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cmop
 */
public class TbControlCalidadParametrosFacade extends AbstractFacade<TbControlCalidadParametros> implements TbControlCalidadParametrosFacadeLocal {

    public TbControlCalidadParametrosFacade() {
        super(TbControlCalidadParametros.class);
    }

    @Override
    public List<TbControlCalidadParametros> listarTodosTbControlCalidadParametrosFacade(Session s) {

        List<TbControlCalidadParametros> lista;
        
        String hql = """
    		FROM TbControlCalidadParametros
    		ORDER BY codigoParametro
		""";
        
        lista = s.createNamedQuery(hql, TbControlCalidadParametros.class)
    		.list();
        
        for (TbControlCalidadParametros control : lista) {
            if (control.getLmp() != null) {
                control.setLmp(control.getLmp().setScale(3, BigDecimal.ROUND_HALF_UP));
            }
            if (control.getEcaA1() != null) {
                control.setEcaA1(control.getEcaA1().setScale(3, BigDecimal.ROUND_HALF_UP));
            }
            if (control.getEcaA2() != null) {
                control.setEcaA2(control.getEcaA2().setScale(3, BigDecimal.ROUND_HALF_UP));
            }
        }
        return lista;

    }
    @Override
    public List<TbControlCalidadParametros> listarTodosTbControlCalidadParametrosFacadeOrderDescripcion(Session s) {

        List<TbControlCalidadParametros> lista;
        
        String hql = """
    		FROM TbControlCalidadParametros 
    		ORDER BY descripcion""";
        
        lista = s.createNamedQuery(hql, TbControlCalidadParametros.class)
    		.list();
        
        // Ajustar la escala de los valores numéricos
        for (TbControlCalidadParametros control : lista) {
            if (control.getLmp() != null) {
                control.setLmp(control.getLmp().setScale(3, BigDecimal.ROUND_HALF_UP));
            }
        }
        
        return lista;
    }

}
