package mac.dao;

import org.hibernate.Session;

import comercial.entity.TbAuditoriaOperacion;

public interface AdministrarTbAuditoriaOperacionDAOLocal {
	TbAuditoriaOperacion registrarAuditoria(Session s, TbAuditoriaOperacion tbAuditoriaOperacion);
}