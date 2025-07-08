/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;


import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Component;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.entity.TbUsuarioNotificacion;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Predicate;

/**
 *
 * @author Luis Gabriel
 */
@Component
public class TbUsuarioNotificacionFacade extends AbstractFacade<TbUsuarioNotificacion> implements TbUsuarioNotificacionFacadeLocal {

    public TbUsuarioNotificacionFacade() {
        super(TbUsuarioNotificacion.class);
    }

    @Override
    public List<TbUsuarioNotificacion> listarTodosTbUsuarioNotificacionByIdUsuario(Session session, TbUsuario tbUsuario) {
        CriteriaBuilder builder = session.getCriteriaBuilder();
        CriteriaQuery<TbUsuarioNotificacion> query = builder.createQuery(TbUsuarioNotificacion.class);
        Root<TbUsuarioNotificacion> root = query.from(TbUsuarioNotificacion.class);

        // where tbUsuario = :tbUsuario
        Predicate condition = builder.equal(root.get("tbUsuario"), tbUsuario);
        query.select(root).where(condition);

        return session.createQuery(query).getResultList();
    }
}
