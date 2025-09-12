package lemmap.delegate;

import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import pojo.RegistroLecturasDTO;

@Repository
public class DelegateHistoricoLecturasBatch {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	// @Override -- CHEQUEAR CON ADRIAN - SI DESEA CREAR INTERFACE
	public int registrarLecturasBatch(List<RegistroLecturasDTO> lecturas, int batchSize) {
		
		int totalActualizados = 0;
		
		try {
			String sql = """
				UPDATE tb_historico_lecturas 
				SET lectura_diametro_mayor = ?, 
				fecha_lectura = ? 
				WHERE num_historico_lectura = ?""";

			for (int i = 0; i < lecturas.size(); i += batchSize) {
				int end = Math.min(i + batchSize, lecturas.size());
				List<RegistroLecturasDTO> batch = lecturas.subList(i, end);

				int[][] actualizados = jdbcTemplate.batchUpdate(sql, batch, batch.size(), (ps, lectura) -> {
					ps.setInt(1, lectura.getLectura());
					ps.setDate(2, Date.valueOf(lectura.getFechaLectura()));
					ps.setLong(3, lectura.getNumHistoricoLecturas());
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
