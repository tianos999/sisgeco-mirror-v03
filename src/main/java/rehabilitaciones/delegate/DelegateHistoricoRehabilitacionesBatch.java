package rehabilitaciones.delegate;

import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import pojo.RegistroRehabilitacionesDTO;

@Repository
public class DelegateHistoricoRehabilitacionesBatch {
	
	
	@Autowired
	private JdbcTemplate jdbcTemplate;	
	
	public int registrarRehabilitacionesBatch(List<RegistroRehabilitacionesDTO> rehabilitaciones, int batchSize) {
		
		int totalActualizados = 0;
		
		try {
			String sql = """
				UPDATE tb_resultados 
				SET fecha_ejecucion = ?, 
				cod_tipo_Observacion = ?,
				observacion=?,
				id_usuario=?			
				WHERE id_accion = ?""";

			for (int i = 0; i < rehabilitaciones.size(); i += batchSize) {
				int end = Math.min(i + batchSize, rehabilitaciones.size());
				List<RegistroRehabilitacionesDTO> batch = rehabilitaciones.subList(i, end);

				int[][] actualizados = jdbcTemplate.batchUpdate(sql, batch, batch.size(), (ps, rehabilitacione) -> {
					ps.setInt(1, rehabilitacione.getCod_tipo_Observacion());
					ps.setDate(2, Date.valueOf(rehabilitacione.getFecha_ejecucion()));
					ps.setLong(3, rehabilitacione.getObservacion());
					ps.setLong(4, rehabilitacione.getId_usuario());
				});

				for (int[] subBatch : actualizados) {
					for (int contador : subBatch) {
						totalActualizados += contador;
					}
				}
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

		return totalActualizados;
	
	}

}
