package cortes.delegate;

import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import pojo.RegistroCortesDTO;

@Repository
public class DelegateHistoricoCortesBatch {
		
	@Autowired
	private JdbcTemplate jdbcTemplate;	
	
	public int registrarCortesBatch(List<RegistroCortesDTO> cortes, int batchSize) {
		
		int totalActualizados = 0;
		
		try {
			String sql = """
				UPDATE tb_resultados 
				SET fecha_ejecucion = ?, 
				cod_tipo_Observacion = ?,
				observacion=?,
				id_usuario=?			
				WHERE id_accion = ?""";

			for (int i = 0; i < cortes.size(); i += batchSize) {
				int end = Math.min(i + batchSize, cortes.size());
				List<RegistroCortesDTO> batch = cortes.subList(i, end);

				int[][] actualizados = jdbcTemplate.batchUpdate(sql, batch, batch.size(), (ps, corte) -> {
					ps.setInt(1, corte.getCod_tipo_Observacion());
					ps.setDate(2, Date.valueOf(corte.getFecha_ejecucion()));
					ps.setLong(3, corte.getObservacion());
					ps.setLong(4, corte.getId_usuario());
					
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
