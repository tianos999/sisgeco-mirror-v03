package pojo;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.Optional;

public record PadronRepartoRecibosDTO(
	
	Long numSuministro,
	String reparto,	
	String observacion,	
    String codCatastral,
    String nomCliente,
    String direccion,
    String codMedidor,
    String rutas,
    String resp
    )
	{
		 public static PadronRepartoRecibosDTO fromRow(Object[] row) {
		        if (row == null || row.length != 9) {
		            throw new IllegalArgumentException("ERROR: Se esperaban 9 columnas, pero se recibió " + (row == null ? "null" : row.length));
		        }
		       
		             
		        return new PadronRepartoRecibosDTO(
		                (Long) row[0], (String) row[1], (String) row[2],
		                (String) row[3], (String) row[4], (String) row[5], (String) row[6],
		                (String) row[7], (String) row[8]
		        );
		 } 
}
