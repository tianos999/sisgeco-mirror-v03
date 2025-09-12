package catastro.excel;

import java.math.BigDecimal;
import java.sql.Timestamp;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;

import catastro.delegate.DelegateCatastro;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorAguaPK;
import comercial.entity.TbSectorCalidadAgua;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class SectorAguaMapper {
	
	private Integer numSectorAgua; // num_sector_agua
    private Integer idProvincia; // id_provincia
    private Integer idDistrito; // id_distrito
    private String descripcion; //descripcion
    private Integer idCorrSectorCalidadAgua; //id_corr_sector_calidad_agua
    private String sector; // sector
    private String alta; // alta
    private String media; // media
    private String baja; // baja

    public TbSectorAgua convert(Row fila) {
    	//num_sector_agua	id_provincia	id_distrito	descripcion	id_corr_sector_calidad_agua	sector	alta	media	baja

    	Cell celda0 = fila.getCell(0); // Columna A num_sector_agua int
        Cell celda1 = fila.getCell(1); // Columna B id_provincia int
        Cell celda2 = fila.getCell(2); // Columna C id_distrito int
        Cell celda3 = fila.getCell(3); // Columna D descripcion String
        Cell celda4 = fila.getCell(4); // Columna E id_corr_sector_calidad_agua int
        Cell celda5 = fila.getCell(5); // Columna F sector String
        Cell celda6 = fila.getCell(6); // Columna G alta String
        Cell celda7 = fila.getCell(7); // Columna H media String
        Cell celda8 = fila.getCell(8); // Columna I baja String
        
        numSectorAgua = CeldaInt(celda0); // id_provincia
        idProvincia = CeldaInt(celda1); // id_provincia
        idDistrito = CeldaInt(celda2); // id_distrito
        descripcion = CeldaString(celda3); // descripcion
        idCorrSectorCalidadAgua = CeldaInt(celda4); // id_corr_sector_calidad_agua
        sector = CeldaString(celda5); // sector
        alta = CeldaString(celda6); // alta
        media = CeldaString(celda7); // media
        baja = CeldaString(celda8); // baja
        

		TbSectorAgua tbSectorAgua = new TbSectorAgua();
		TbSectorAguaPK tbSectorAguaPK = new TbSectorAguaPK();
		tbSectorAguaPK.setNumSectorAgua(numSectorAgua);
		tbSectorAguaPK.setIdDistrito(idDistrito);
		tbSectorAguaPK.setIdProvincia(idProvincia);
		tbSectorAgua.setTbSectorAguaPK(tbSectorAguaPK);
		tbSectorAgua.setDescripcion(descripcion);
		tbSectorAgua.setHabilitado(true);
		TbSectorCalidadAgua tbSectorCalidadAgua = new TbSectorCalidadAgua();
		tbSectorCalidadAgua.setIdCorrSectorCalidadAgua(idCorrSectorCalidadAgua);
		tbSectorAgua.setTbSectorCalidadAgua(tbSectorCalidadAgua);
		return tbSectorAgua;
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