package consumos.delegate;


import comercial.helper.Sesion;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import pojo.ConsumosDTO;

import java.util.List;

@Repository
public class DelegateHistoricoConsumos {
    public List<ConsumosDTO> obtenerhistoricoConsumosPorPeriodo(Integer anio, Integer mes, Integer limit) throws Exception {
        Session s = null;
        List<ConsumosDTO> listaConsumos = null;

        try {
            s = Sesion.getSesionComercial();

            String hql = """
                    SELECT * FROM obtener_consumos(:anio, :mes, :limit)""";
            listaConsumos = s.createNativeQuery(hql, ConsumosDTO.class)
                    .setParameter("anio", anio)
                    .setParameter("mes", mes)
                    .setParameter("limit", limit)
                    .list();
        } catch (Exception e) {
            throw e;
        }
        finally {
            Sesion.cerrarSession(s);
        }
        return listaConsumos;
    }
}
