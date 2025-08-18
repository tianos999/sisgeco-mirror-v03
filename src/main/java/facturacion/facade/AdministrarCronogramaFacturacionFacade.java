/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.facade;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import exceptions.ExceptionCronogramaFacturacion;
import facturacion.bussiness.AdministrarCronogramaFacturacionBusinessLocal;
import pojo.CronogramaFacturacion;

/**
 *
 * @author jacosta
 */
@Service
public class AdministrarCronogramaFacturacionFacade implements AdministrarCronogramaFacturacionFacadeLocal {

    @Override
    public void registrarCronogramaFacturacion(CronogramaFacturacion cronogramaFacturacion) throws ExceptionCronogramaFacturacion, Exception {
        administrarCronogramaFacturacionBusinessLocal.registrarCronogramaFacturacion(cronogramaFacturacion);
    }

    @Override
    public void actualizarCronograma(CronogramaFacturacion cronogramaFacturacion) throws Exception {
        administrarCronogramaFacturacionBusinessLocal.actualizarCronograma(cronogramaFacturacion);
    }

    @Override
    public void eliminarCronograma(TbCronogramaFacturacion tbCronogramaFacturacion) throws Exception {
        administrarCronogramaFacturacionBusinessLocal.eliminarCronograma(tbCronogramaFacturacion);
    }

    @Override
    public TbCronogramaFacturacion obtenerCronograma(TbCronogramaFacturacionPK tbCronogramaFacturacionPK) {
        return administrarCronogramaFacturacionBusinessLocal.obtenerCronograma(tbCronogramaFacturacionPK);
    }
    
    @Override
    public TbCronogramaFacturacion buscarTbCronogramaFacturacionInmediatoAnteriorPosible(TbCronogramaFacturacionPK tbCronogramaFacturacionPK){
        return administrarCronogramaFacturacionBusinessLocal.buscarTbCronogramaFacturacionInmediatoAnteriorPosible(tbCronogramaFacturacionPK);
    }
    //**************************************************************************

    public AdministrarCronogramaFacturacionBusinessLocal getAdministrarCronogramaFacturacionBusinessLocal() {
        return administrarCronogramaFacturacionBusinessLocal;
    }

    public void setAdministrarCronogramaFacturacionBusinessLocal(AdministrarCronogramaFacturacionBusinessLocal administrarCronogramaFacturacionBusinessLocal) {
        this.administrarCronogramaFacturacionBusinessLocal = administrarCronogramaFacturacionBusinessLocal;
    }

    @Autowired
    private AdministrarCronogramaFacturacionBusinessLocal administrarCronogramaFacturacionBusinessLocal;

}
