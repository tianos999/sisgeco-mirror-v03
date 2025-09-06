package comercial.dao.entity;

import comercial.entity.TbSecuenciaLectura;
import org.hibernate.HibernateException;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

@Repository
public class TbSecuenciaLecturaFacade extends AbstractFacade<TbSecuenciaLectura> implements TbSecuenciaLecturaFacadeLocal {
	
	public TbSecuenciaLecturaFacade() {
		super(TbSecuenciaLectura.class);
	}
	
	@Override
	public void actualizarSecuenciaLecturaHabilitada(Session s, long numInscripcion, boolean habilitada)throws HibernateException {
		try {
		  
		  String hql = """
		          update tb_secuencia_lectura 
		          set habilitada = :habilitada 
		          where num_inscripcion = :numInscripcion""";
		  
		  MutationQuery query = s.createMutationQuery(hql)
				.setParameter("habilitada", habilitada)
				.setParameter("numInscripcion", numInscripcion);
			
			int executeUpdate = query.executeUpdate();
		} catch( HibernateException he) {
			throw new HibernateException("NO SE PUDO MODIFICAR SECUENCIA DE LECTURA");
		}
	}
}