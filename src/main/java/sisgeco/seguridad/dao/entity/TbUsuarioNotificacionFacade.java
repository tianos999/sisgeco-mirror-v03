/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import sisgeco.seguridad.entity.TbUsuario;

import sisgeco.seguridad.entity.TbUsuarioNotificacion;

/**
 *
 * @author Luis Gabriel
 */
public class TbUsuarioNotificacionFacade extends AbstractFacade<TbUsuarioNotificacion> implements TbUsuarioNotificacionFacadeLocal {

    public TbUsuarioNotificacionFacade() {
        super(TbUsuarioNotificacion.class);
    }

    @Override
    public List<TbUsuarioNotificacion> listarTodosTbUsuarioNotificacionByIdUsuario(Session s, TbUsuario tbUsuario) {
        Map condiciones = new HashMap();
        condiciones.put("tbUsuario", tbUsuario);
        List<TbUsuarioNotificacion> lista;
        lista = s.createCriteria(TbUsuarioNotificacion.class)
                .add(Restrictions.allEq(condiciones)).list();

        return lista;

    }
}
