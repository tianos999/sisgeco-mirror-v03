
package otass.dao;

import java.util.List;
import org.hibernate.Session;
import otass.entity.TbProyectoOtassDocumentoSustento;
import otass.entity.TbProyectoOtassZonal;

public interface TbProyectoOtassDocumentoSustentoFacadeLocal {

    void create(Session s, TbProyectoOtassDocumentoSustento tbProyectoOtassDocumentoSustento)throws Exception;

    void edit(Session s, TbProyectoOtassDocumentoSustento tbProyectoOtassDocumentoSustento) throws Exception;

    void remove(Session s,TbProyectoOtassDocumentoSustento tbProyectoOtassDocumentoSustento) throws Exception;

    TbProyectoOtassDocumentoSustento find(Session s,Object id);

    List<TbProyectoOtassDocumentoSustento> findAll(Session s);

    List<TbProyectoOtassDocumentoSustento> findRange(int[] range);

    int count(Session s);

}
