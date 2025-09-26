package comercial.dao.entity;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import comercial.entity.TbAuditoriaOperacion;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbZona;
import comercial.entity.TbZonal;


@Repository
public class TbAuditoriaOperacionFacade extends AbstractFacade<TbAuditoriaOperacion> implements TbAuditoriaOperacionFacadeLocal {

    public TbAuditoriaOperacionFacade() {
        super( TbAuditoriaOperacion.class );
    }
    
}