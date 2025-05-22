/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.dao;

import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import comercial.entity.TbPeriodoEstadoDistritoPK;
import comercial.entity.TbPeriodoPK;
import org.hibernate.Session;
import pojo.CronogramaFacturacion;

/**
 *
 * @author pablojesus
 */
public interface ProgramaFacturacionDAOLocal {

    public void registrarCronograma(Session s, TbCronogramaFacturacion tbCronogramaFacturacion) throws RuntimeException;

    public void registrarEstadoPeriodoDistrito(Session s, TbPeriodoEstadoDistritoPK tbPeriodoEstadoDistritoPK) throws RuntimeException;

    public void actualizarCronograma(Session s, TbCronogramaFacturacion tbCronogramaFacturacion) throws RuntimeException;

    public void eliminarCronograma(Session s, TbCronogramaFacturacion tbCronogramaFacturacion) throws RuntimeException;

    boolean buscarCicloAnteriorCronograma(Session s, CronogramaFacturacion cronogramaFacturacion) throws RuntimeException;

    public TbCronogramaFacturacion buscarTbCronogramaFacturacionInmediatoAnterior(Session s, TbCronogramaFacturacionPK tbCronogramaFacturacionPK);

    public TbCronogramaFacturacion obtenerCronogramaPendiente(Session s, int idProvincia, int idDistrito, int idCiclo);

    public void registrarPeriodo(Session s, TbPeriodoPK tbPeriodoPK);

    public TbCronogramaFacturacion obtenerCronograma(Session s, TbCronogramaFacturacionPK tbCronogramaFacturacionPK);
}
