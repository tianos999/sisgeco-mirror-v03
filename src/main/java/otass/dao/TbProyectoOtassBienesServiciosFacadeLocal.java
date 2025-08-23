package otass.dao;

import java.util.List;

import org.hibernate.Session;

import otass.entity.TbProyectoOtassBienesServicios;

public interface TbProyectoOtassBienesServiciosFacadeLocal {

	void create(Session s, TbProyectoOtassBienesServicios tbProyectoOtassBienesServicios) throws Exception;

	void edit(Session s, TbProyectoOtassBienesServicios tbProyectoOtassBienesServicios) throws Exception;

	void remove(Session s, TbProyectoOtassBienesServicios tbProyectoOtassBienesServicios) throws Exception;

	TbProyectoOtassBienesServicios find(Session s, Object id);

	List<TbProyectoOtassBienesServicios> findAll(Session s);

	List<TbProyectoOtassBienesServicios> findRange(int[] range);

	int count(Session s);
}
