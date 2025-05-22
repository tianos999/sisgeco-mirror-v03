package comercial.dao.entity;

import comercial.entity.TbSecuenciaLectura;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;

public class TbSecuenciaLecturaFacade extends AbstractFacade<TbSecuenciaLectura> implements TbSecuenciaLecturaFacadeLocal {

    public TbSecuenciaLecturaFacade() {
        super(TbSecuenciaLectura.class);
    }

    @Override
    public void actualizarSecuenciaLecturaHabilitada(Session s, long numInscripcion, boolean habilitada)throws HibernateException {
        try {
            Query query = s.createSQLQuery("update  tb_secuencia_lectura set habilitada = ? where num_inscripcion = ?").setBoolean(0, habilitada).setLong(1, numInscripcion);
            int executeUpdate = query.executeUpdate();
        }catch( HibernateException he){
            throw new HibernateException("NO SE PUDO MODIFICAR SECUENCIA DE LECTURA");
        }

    }
}
