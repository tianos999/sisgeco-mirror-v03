package servicio;

import consumos.delegate.DelegateHistoricoConsumos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pojo.ConsumosDTO;

import java.util.List;

@Service
public class HistoricoConsumoServicio {

    @Autowired
    private DelegateHistoricoConsumos delegateHistoricoConsumos;

    public List<ConsumosDTO> obtenerConsumosPorPeriodo(Integer anio, Integer mes, Integer limit) throws Exception {
        try {
            limit = limit == null ? 500 : limit;
        } catch (Exception ex) {
            throw ex;
        }
        return delegateHistoricoConsumos.obtenerhistoricoConsumosPorPeriodo(anio, mes, limit);
    }

}
