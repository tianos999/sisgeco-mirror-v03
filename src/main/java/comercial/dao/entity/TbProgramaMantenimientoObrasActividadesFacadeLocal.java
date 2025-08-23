package comercial.dao.entity;

import comercial.entity.TbProgramaMantenimientoObrasActividades;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Luis Gabriel
 */
public interface TbProgramaMantenimientoObrasActividadesFacadeLocal {
    
    void create(Session s, TbProgramaMantenimientoObrasActividades tbAccion) throws Exception;

    void edit(Session s, TbProgramaMantenimientoObrasActividades tbAccion) throws Exception;

    void remove(Session s, TbProgramaMantenimientoObrasActividades tbAccion) throws Exception;

    TbProgramaMantenimientoObrasActividades find(Session s, Object id);

    List<TbProgramaMantenimientoObrasActividades> findAll(Session s);

    List<TbProgramaMantenimientoObrasActividades> findRange(int[] range);

    int count(Session s);
}
