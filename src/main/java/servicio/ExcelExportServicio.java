package servicio;

import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import pojo.ConsumosDTO;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExcelExportServicio {

    public byte[] exportarConsumos(List<ConsumosDTO> consumos, Field[] cabecera) throws IOException {

        Workbook workbook = new XSSFWorkbook();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        Sheet sheet = workbook.createSheet("Consumos");

        // Estilo de cabecera
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
        headerStyle.setFont(headerFont);

        // Cabecera
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < cabecera.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(cabecera[i].getName());
            cell.setCellStyle(headerStyle);
        }

        // Datos
        int rowIdx = 1;
        for (ConsumosDTO c : consumos) {
            Row row = sheet.createRow(rowIdx++);

            row.createCell(0).setCellValue(c.getInscrip() != null ? c.getInscrip() : 0L);
            row.createCell(1).setCellValue(c.getNombre() != null ? c.getNombre() : "");
            row.createCell(2).setCellValue(c.getDireccion() != null ? c.getDireccion() : "");
            row.createCell(3).setCellValue(c.getPred() != null ? c.getPred() : "");
            row.createCell(4).setCellValue(c.getLecant() != null ? c.getLecant() : 0);
            row.createCell(5).setCellValue(c.getLecact() != null ? c.getLecact() : 0);
            row.createCell(6).setCellValue(c.getCiclo() != null ? c.getCiclo() : 0);
            row.createCell(7).setCellValue(c.getProvincia() != null ? c.getProvincia() : 0);
            row.createCell(8).setCellValue(c.getDistrito() != null ? c.getDistrito() : 0);
            row.createCell(9).setCellValue(c.getSector() != null ? c.getSector() : 0);
            row.createCell(10).setCellValue(c.getMzn() != null ? c.getMzn() : 0);
            row.createCell(11).setCellValue(c.getLote() != null ? c.getLote() : 0);
            row.createCell(12).setCellValue(c.getSlote() != null ? c.getSlote() : 0);
            row.createCell(13).setCellValue(c.getRuta() != null ? c.getRuta() : 0);
            row.createCell(14).setCellValue(c.getSecuencia() != null ? c.getSecuencia() : 0);
            row.createCell(15).setCellValue(c.getAmbito() != null ? c.getAmbito() : 0);
            row.createCell(16).setCellValue(c.getCatego() != null ? c.getCatego() : 0);
            row.createCell(17).setCellValue(c.getSubcat() != null ? c.getSubcat() : 0);
            row.createCell(18).setCellValue(c.getCantuso() != null ? c.getCantuso() : 0);
            row.createCell(19).setCellValue(c.getTarifa() != null ? c.getTarifa() : "");
            row.createCell(20).setCellValue(c.getCate() != null ? c.getCate() : "");
            row.createCell(21).setCellValue(c.getRango() != null ? c.getRango() : "");
            row.createCell(22).setCellValue(c.getMinimo() != null ? c.getMinimo() : 0);
            row.createCell(23).setCellValue(c.getFmin() != null ? c.getFmin() : 0);
            row.createCell(24).setCellValue(c.getMedidor() != null ? c.getMedidor() : "");
            row.createCell(25).setCellValue(c.getFechaGeneracion() != null ? c.getFechaGeneracion() : "");
            row.createCell(26).setCellValue(c.getConsumoDesague() != null ? c.getConsumoDesague() : 0);
            row.createCell(27).setCellValue(c.getConsumoAguaFacturable() != null ? c.getConsumoAguaFacturable() : 0);
        }

        workbook.write(out);
        return out.toByteArray();
    }

    public <T> byte[] exportarAExcel(List<T> datos, String nombreHoja) throws IOException {
        if (datos == null || datos.isEmpty()) {
            throw new IllegalArgumentException("La lista de datos no puede estar vacía");
        }

        Workbook workbook = new XSSFWorkbook();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        Sheet sheet = workbook.createSheet(nombreHoja);

        // Obtener campos del primer objeto
        Field[] campos = datos.get(0).getClass().getDeclaredFields();

        // Crear cabecera con nombres exactos de los atributos
        crearCabecera(sheet, campos);

        // Llenar datos
        llenarDatos(sheet, datos, campos);

        workbook.write(out);
        return out.toByteArray();
    }


    private void crearCabecera(Sheet sheet, Field[] campos) {
        Row headerRow = sheet.createRow(0);

        for (int i = 0; i < campos.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(campos[i].getName()); // Nombre exacto del atributo
        }
    }


    private <T> void llenarDatos(Sheet sheet, List<T> datos, Field[] campos) {
        int rowIdx = 1;

        for (T objeto : datos) {
            Row row = sheet.createRow(rowIdx++);

            for (int i = 0; i < campos.length; i++) {
                campos[i].setAccessible(true);
                try {
                    Object valor = campos[i].get(objeto);
                    establecerValorCelda(row.createCell(i), valor);
                } catch (IllegalAccessException e) {
                    row.createCell(i).setCellValue("ERROR");
                }
            }
        }
    }


    private void establecerValorCelda(Cell cell, Object valor) {
        if (valor == null) {
            cell.setCellValue("");
            return;
        }

        if (valor instanceof String) {
            cell.setCellValue((String) valor);
        } else if (valor instanceof Number) {
            cell.setCellValue(((Number) valor).doubleValue());
        } else if (valor instanceof Boolean) {
            cell.setCellValue((Boolean) valor);
        } else if (valor instanceof java.util.Date) {
            cell.setCellValue((java.util.Date) valor);
        } else {
            cell.setCellValue(valor.toString());
        }
    }
}