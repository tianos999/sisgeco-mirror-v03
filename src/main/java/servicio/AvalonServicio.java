package servicio;

import avalon.delegate.DelegateAvalon;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pojo.AsientosContablesCobranzaCabeceraDTO;
import pojo.AsientosContablesCobranzaDetalleDTO;
import pojo.AsientosContablesFacturacionCabeceraDTO;
import pojo.AsientosContablesFacturacionDetalleDTO;

import java.util.List;

@Service
public class AvalonServicio {

    @Autowired
    private DelegateAvalon avalonDelegate;

    public List<AsientosContablesCobranzaCabeceraDTO> obtenerAsientosContablesCobranzaCabecera(String periodo) throws Exception{
        try{
            return avalonDelegate.obtenerAsientosContablesCobranzaCabecera(periodo);
        }
        catch(Exception ex){
            throw new Exception(ex.getMessage());
        }
    }

    public List<AsientosContablesCobranzaDetalleDTO> obtenerAsientosContablesCobranzaDetalle(String periodo) throws Exception{
        try{
            return avalonDelegate.obtenerAsientosContablesCobranzaDetalle(periodo);
        }
        catch(Exception ex){
            throw new Exception(ex.getMessage());
        }
    }

    public List<AsientosContablesFacturacionCabeceraDTO> obtenerAsientosContablesFacturacionCabecera(Integer anio, Integer mes) throws Exception{
        try{
            return avalonDelegate.obtenerAsientosContablesFacturacionCabecera(anio, mes);
        }
        catch(Exception ex){
            throw new Exception(ex.getMessage());
        }
    }

    public List<AsientosContablesFacturacionDetalleDTO> obtenerAsientosContablesFacturacionDetalle(Integer anio, Integer mes) throws Exception{
        try{
            return avalonDelegate.obtenerAsientosContablesFacturacionDetalle(anio, mes);
        }
        catch(Exception ex){
            throw new Exception(ex.getMessage());
        }
    }
}
