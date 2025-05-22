package comercial.dao.entity;

import comercial.entity.TbSecuenciaLectura;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;

public interface TbSecuenciaLecturaFacadeLocal {

    void create(Session s, TbSecuenciaLectura tbSecuenciaLectura) throws Exception;

    void edit(Session s, TbSecuenciaLectura tbSecuenciaLectura) throws Exception;

    TbSecuenciaLectura find(Session s, Object obj) throws Exception;

    List<TbSecuenciaLectura> findAll(Session s) throws Exception;

    public void actualizarSecuenciaLecturaHabilitada(Session s, long numInscripcion, boolean habilitada) throws HibernateException;
}
