package catastro.excel;


import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;

import catastro.delegate.DelegateCatastro;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbProvincia;
import comercial.entity.TbZona;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ZonaMapper {
	
	@Autowired
	private DelegateCatastro delegateCatastro;
	
    private Integer numZona; // num_zona
    private Integer idProvincia; // id_provincia
    private Integer idDistrito; // id_distrito
    private String nombreProvincia;
    private String nombreDistrito;
    private Integer idZona; // id_zona
    private String idTipoZonaT; // id_tipo_zona_t
    private String descripcionZona; // descripcion_zona
    private String horarioAtencion; // horario_atencion
    private Integer numSectorAgua; // num_sector_agua
    private Long gidSectorComercial; // gid_sector_comercial
    private String idUsuarioRegistro; // id_usuario_registro
    private Timestamp fechaRegistro; // fecha_registro
    private String idUsuarioActualiza; // id_usuario_actualiza
    private Timestamp fechaActualiza; // fecha_actualiza
    private Long idCorrCentroPoblado; // id_corr_centro_poblado
    private BigDecimal horasAbastecimientoXDia; // horas_abastecimiento_x_dia
    private BigDecimal diasAbastecimientoXSemana; // dias_abastecimiento_x_semana
    private BigDecimal presionPromedioMca; // presion_promedio_mca
    private String horarioAtencion2; // horario_atencion_2
    
    public TbZona convert(Row fila) {
    	Cell celda0 = fila.getCell(0); // Columna A id_provincia int
        Cell celda1 = fila.getCell(1); // Columna B id_distrito int
        Cell celda2 = fila.getCell(2); // Columna C id_zona int
        Cell celda3 = fila.getCell(3); // Columna D id_tipo_zona_t String
        Cell celda4 = fila.getCell(4); // Columna E descripcion_zona String
        Cell celda5 = fila.getCell(5); // Columna F horario_atencion String
        Cell celda6 = fila.getCell(6); // Columna G num_sector_agua int
        Cell celda7 = fila.getCell(7); // Columna H gid_sector_comercial long
        
        
        Cell celda12 = fila.getCell(8); // Columna I id_corr_centro_poblado long
        Cell celda13 = fila.getCell(9); // Columna J horas_abastecimiento_x_dia BigDecimal
        Cell celda14 = fila.getCell(10); // Columna K dias_abastecimiento_x_semana BigDecimal
        Cell celda15 = fila.getCell(11); // Columna L presion_promedio_mca BigDecimal
        Cell celda16 = fila.getCell(12); // Columna M horario_atencion_2 String
        
        //numZona; // num_zona
        idProvincia = CeldaInt(celda0); // id_provincia
        idDistrito = CeldaInt(celda1); // id_distrito
        idZona = CeldaInt(celda2); // id_zona
        idTipoZonaT = CeldaString(celda3); // id_tipo_zona_t
        descripcionZona = CeldaString(celda4); // descripcion_zona
        horarioAtencion = CeldaString(celda5); // horario_atencion
        numSectorAgua = CeldaInt(celda6); // num_sector_agua
        gidSectorComercial = CeldaLong(celda7); // gid_sector_comercial
        idCorrCentroPoblado = CeldaLong(celda12); // id_corr_centro_poblado
        horasAbastecimientoXDia = CeldaBigDecimal(celda13); // horas_abastecimiento_x_dia
        diasAbastecimientoXSemana = CeldaBigDecimal(celda14); // dias_abastecimiento_x_semana
        presionPromedioMca = CeldaBigDecimal(celda15); // presion_promedio_mca
        horarioAtencion2 = CeldaString(celda16); // horario_atencion_2
        
        TbDistritoPK tbDistritoPK = new TbDistritoPK(idProvincia, idDistrito);
		TbDistrito tbDistrito = new TbDistrito();
		tbDistrito.setTbDistritoPK(tbDistritoPK);
		TbZona tbZona = new TbZona();
		tbZona.setTbDistrito(tbDistrito);
        
		tbZona.setIdZona(idZona);
		tbZona.setIdTipoZonaT(idTipoZonaT);
		tbZona.setDescripcionZona(descripcionZona);
		tbZona.setHorarioAtencion(horarioAtencion);
		tbZona.setNumSectorAgua(numSectorAgua);
		tbZona.setGidSectorComercial(gidSectorComercial);
		tbZona.setIdUsuarioRegistro(idUsuarioRegistro);
		tbZona.setFechaRegistro(fechaRegistro);
		tbZona.setIdUsuarioActualiza(idUsuarioActualiza);
		tbZona.setFechaActualiza(fechaActualiza);
		tbZona.setIdCorrCentroPoblado(idCorrCentroPoblado);
		tbZona.setHorasAbastecimientoXDia(horasAbastecimientoXDia);
		tbZona.setDiasAbastecimientoXSemana(diasAbastecimientoXSemana);
		tbZona.setPresionPromedioMca(presionPromedioMca);
		tbZona.setHorarioAtencion2(horarioAtencion2);
		return tbZona;
    }
    
    public BigDecimal CeldaBigDecimal(Cell celda) {
        if (celda == null) return BigDecimal.ZERO;

        try {
            switch (celda.getCellType()) {
                case Cell.CELL_TYPE_NUMERIC:
                    return BigDecimal.valueOf(celda.getNumericCellValue());
                case Cell.CELL_TYPE_STRING:
                    String str = celda.getStringCellValue().trim();
                    if (str.isEmpty()) return BigDecimal.ZERO;
                    return new BigDecimal(str);
                case Cell.CELL_TYPE_FORMULA:
                    // Evaluar fórmula según resultado (numérico o string)
                    try {
                        return BigDecimal.valueOf(celda.getNumericCellValue());
                    } catch (Exception e) {
                        String formulaResult = celda.getStringCellValue().trim();
                        return new BigDecimal(formulaResult);
                    }
                case Cell.CELL_TYPE_BLANK:
                case Cell.CELL_TYPE_ERROR:
                default:
                    return BigDecimal.ZERO;
            }
        } catch (Exception e) {
            // Si algo sale mal (texto no numérico, etc.), retorna cero
            return BigDecimal.ZERO;
        }
    }
    
    public Timestamp CeldaTimestamp(Cell celda) {
        if (celda == null) return null;
        try {
            if (celda.getCellType() == Cell.CELL_TYPE_NUMERIC && DateUtil.isCellDateFormatted(celda)) {
                return new Timestamp(celda.getDateCellValue().getTime());
            } else {
                // Intentar parsear como string en formato Timestamp
                String valorStr = new DataFormatter().formatCellValue(celda);
                // Si tu Excel tiene el formato "yyyy-MM-dd HH:mm:ss"
                try {
                    return Timestamp.valueOf(valorStr);
                } catch (Exception e) {
                    // Intenta otros formatos si es necesario (usando DateTimeFormatter)
                    // O retorna null/valor por defecto
                    return null;
                }
            }
        } catch (Exception e) {
            return null;
        }
    }
    
    public String CeldaString(Cell celda) {
        return celda != null ? new DataFormatter().formatCellValue(celda) : "";
    }
    
    public int CeldaInt(Cell celda) {
        if (celda == null) return 0;

        DataFormatter formatter = new DataFormatter();
        String valorStr = formatter.formatCellValue(celda).trim();

        try {
            return Integer.parseInt(valorStr);
        } catch (NumberFormatException e) {
            // Puedes registrar un mensaje o manejarlo como creas necesario
            return 0; // Valor por defecto si no es un número entero válido
        }
    }

    
    public long CeldaLong(Cell celda) {
        if (celda == null) return 0;

        DataFormatter formatter = new DataFormatter();
        String valorStr = formatter.formatCellValue(celda).trim();

        try {
            return Long.parseLong(valorStr);
        } catch (NumberFormatException e) {
            // Puedes registrar un error o devolver otro valor por defecto
            return 0;
        }
    }

}
