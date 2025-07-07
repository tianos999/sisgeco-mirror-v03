/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.dao;

import java.util.List;

import org.hibernate.Session;

import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionPersona;
import comercial.entity.TbReclamoMedidorPc;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRecursoReconsideracionDetalleRecibos;
import comercial.entity.TbRecursoReconsideracionMesesReclamados;
import comercial.entity.TbRecursoReconsideracionPruebas;
import comercial.entity.TbRecursoReconsideracionSolicitante;
import comercial.entity.TbSeguimientoRecursoReconsideracion;

/**
 *
 * @author pjatoche
 */
public interface ReconsideracionDaoLocal {

	public void registrarRecursoReconsideracion(Session s, TbRecursoReconsideracion tbRecursoReconsideracion,
			TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante,
			List<TbRecursoReconsideracionPruebas> listaTbRecursoReconsideracionPruebas,
			List<TbRecursoReconsideracionMesesReclamados> listaReconsideracionMesesReclamadoses,
			List<TbRecursoReconsideracionDetalleRecibos> listaReconsideracionDetalleReciboses,
			TbReclamoInspeccionExterna tbReclamoInspeccionExterna,
			TbReclamoInspeccionInterna tbReclamoInspeccionInterna,
			TbReclamoInspeccionPersona tbReclamoInspeccionPersona,
			TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas,
			TbReclamoMedidorPc tbReclamoMedidorPc) throws Exception;

	public void derivarRecursoReconsideracion(Session s,
			TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion);

}