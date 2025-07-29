/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.dao;

import java.util.List;

import org.hibernate.Session;

import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbSecuenciaLectura;
import pojo.entity.TablaBeanBinding_SeisUltimosConsumos;
import pojo.entity.TableBeanBinding_SuministrosSinMedidoresCateNoDomestica;
import pojo.entity.me_TableBeanBinding_CicloMedicionAbiertos;
import pojo.entity.me_TableBeanBinding_notificaciones_consumos_altos;
import to.TO_Grupo;

/**
 *
 * @author JACOSTA
 */
public interface BeanBindingMedicionDAOLocal {

	public List<TableBeanBinding_SuministrosSinMedidoresCateNoDomestica> getListaSuministroSinMedidorCateNoDomestica(
			Session s, Integer idProvincia, Integer idDistrito, int id_ciclo) throws Exception;

	public List<TO_Grupo> listarTbGrupoByProvinciaDistrito(Session s, int idProvincia, int idDistrito) throws Exception;

	public List<TbGrupo> listarTbGrupos(Session s) throws Exception;

	public List<TbRutaLectura> listaRutasLecturas(Session s, int idProvincia, int idDistrito) throws Exception;

	public TbRutaLectura buscarRutaLectura(Session s, int numCorrelRuta) throws RuntimeException;

	public Integer cantSecuencia_RutaLectura(Session s, int numCorre_RutLect) throws Exception;

	public List<me_TableBeanBinding_CicloMedicionAbiertos> listaCiclosMedicionAbiertos(Session s, int idProvincia,
			int idDistrito) throws Exception;

	public List<me_TableBeanBinding_notificaciones_consumos_altos> listaNotificaciones_Consumos_Altos(Session s,
			String fecha, int idProvincia, int idDistrito, int idCiclo, int idSector, int idManzana) throws Exception;

	public TbCicloMedicion buscarCicloMedicion(Session s, TbCicloMedicionPK tbCicloMedicionPK) throws RuntimeException;

	public TbSecuenciaLectura buscar_TbSecuenciaLectura(Session s, long num_inscripcion) throws Exception;

	public List<TablaBeanBinding_SeisUltimosConsumos> getSeisUltimosConsumos(Session s, long num_inscripcion)
			throws Exception;
}
