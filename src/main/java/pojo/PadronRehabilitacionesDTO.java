package pojo;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonFormat;

public record PadronRehabilitacionesDTO(
        Long numPrograma,
        String it,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        Date fecProgramada,
        String codCatastral,
        Long numSuministro,
        String nomCliente,
        String direccion,
        String est,
        String sit,
        String medidor,
        String deuda,
        String meses,
        String accionCob,
        String mes,
        String anio,
        String tipo
) {
    public static PadronRehabilitacionesDTO fromRow(Object[] row) {
        if (row == null || row.length != 16) {
            throw new IllegalArgumentException("ERROR: Se esperaban 16 columnas, pero se recibió " + (row == null ? "null" : row.length));
        }

        var fecProgramada = Optional.ofNullable(row[2])
                .map(obj -> {
                    if (obj instanceof Date d) return d;
                    if (obj instanceof Timestamp t) return new Date(t.getTime());
                    if (obj instanceof java.util.Date d) return new Date(d.getTime());
                    throw new IllegalArgumentException("ERROR: Tipo inesperado para fecha: " + obj.getClass().getName());
                })
                .orElse(null);

        return new PadronRehabilitacionesDTO(
                (Long) row[0], (String) row[1], fecProgramada, (String) row[3],
                (Long) row[4], (String) row[5], (String) row[6], (String) row[7],
                (String) row[8], (String) row[9], (String) row[10], (String) row[11],
                (String) row[12], (String) row[13], (String) row[14], (String) row[15]
        );
    }
}