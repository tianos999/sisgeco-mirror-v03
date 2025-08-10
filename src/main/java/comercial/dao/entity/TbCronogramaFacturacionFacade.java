/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbCronogramaFacturacionFacade extends AbstractFacade<TbCronogramaFacturacion> implements TbCronogramaFacturacionFacadeLocal {

    public TbCronogramaFacturacionFacade() {
        super(TbCronogramaFacturacion.class);
    }

    @Override
    public TbCronogramaFacturacion buscarInmediatoAnterior(Session s, TbCronogramaFacturacionPK tbCronogramaFacturacionPK) {
        TbCronogramaFacturacion tbCronogramaFacturacionUltimo = null;
        
        String hql = """
			SELECT t from TbCronogramaFacturacion t 
			WHERE t.tbCronogramaFacturacionPK.idProvincia = :idProvincia
			AND t.tbCronogramaFacturacionPK.idDistrito = :idDistrito
			AND t.tbCronogramaFacturacionPK.ciclo = :ciclo
			ORDER BY t.tbCronogramaFacturacionPK.anio DESC, t.tbCronogramaFacturacionPK.mes DESC""";
        
        List list = s.createQuery(hql, TbCronogramaFacturacion.class)
    		.setParameter("idProvincia", tbCronogramaFacturacionPK.getIdProvincia())
			.setParameter("idDistrito", tbCronogramaFacturacionPK.getIdDistrito())
			.setParameter("ciclo", tbCronogramaFacturacionPK.getCiclo())
			.setMaxResults(1)
			.list();
			
        if (list!= null && !list.isEmpty()) {
            tbCronogramaFacturacionUltimo = (TbCronogramaFacturacion) list.get(0);
        }

        return tbCronogramaFacturacionUltimo;
    }

	@Override
	public List<TbCronogramaFacturacion> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
