/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.bussiness;

import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import exceptions.ExceptionCronogramaFacturacion;
import pojo.CronogramaFacturacion;

/**
 *
 * @author jacosta
 */
public interface AdministrarCronogramaFacturacionBusinessLocal {

    public void registrarCronogramaFacturacion(CronogramaFacturacion cronogramaFacturacion) throws ExceptionCronogramaFacturacion, Exception;

    public void actualizarCronograma(CronogramaFacturacion cronogramaFacturacion) throws Exception;

    public void eliminarCronograma(TbCronogramaFacturacion tbCronogramaFacturacion) throws Exception;

    public TbCronogramaFacturacion obtenerCronograma(TbCronogramaFacturacionPK tbCronogramaFacturacionPK);
    
    public TbCronogramaFacturacion buscarTbCronogramaFacturacionInmediatoAnteriorPosible(TbCronogramaFacturacionPK tbCronogramaFacturacionPK);
    
    public TbCronogramaFacturacion obtenerCronogramaFacturacionAnterior(TbCronogramaFacturacion tbCronogramaFacturacion);
}
