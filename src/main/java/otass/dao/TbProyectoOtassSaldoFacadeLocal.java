package otass.dao;

import java.util.List;

import org.hibernate.Session;

import otass.entity.TbProyectoOtassSaldo;

public interface TbProyectoOtassSaldoFacadeLocal {

	void create(Session s, TbProyectoOtassSaldo tbProyectoOtassSaldo) throws Exception;

	void edit(Session s, TbProyectoOtassSaldo tbProyectoOtassSaldo) throws Exception;

	void remove(Session s, TbProyectoOtassSaldo tbProyectoOtassSaldo) throws Exception;

	TbProyectoOtassSaldo find(Session s, Object id);

	List<TbProyectoOtassSaldo> findAll(Session s);

	List<TbProyectoOtassSaldo> findRange(int[] range);

	int count(Session s);
}