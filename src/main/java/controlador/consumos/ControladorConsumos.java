package controlador.consumos;

import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pojo.ConsumosDTO;
import servicio.ExcelExportServicio;
import servicio.HistoricoConsumoServicio;

import java.lang.reflect.Field;
import java.util.List;

@Controller
@RequestMapping("/api/consumos")
public class ControladorConsumos {

    @Autowired
    private HistoricoConsumoServicio historicoConsumoServicio;

    @Autowired
    private ExcelExportServicio excelExportServicio;

    @GetMapping("/exportar.htm")
    public ResponseEntity<byte[]> exportarHistoricoConsumos(
            @RequestParam @NotNull Integer anio,
            @RequestParam @NotNull Integer mes,
            @RequestParam @NotNull Integer limit
    )  throws Exception {

        List<ConsumosDTO> consumos = historicoConsumoServicio.obtenerConsumosPorPeriodo(anio, mes, limit);

        Field[] fields = ConsumosDTO.class.getDeclaredFields();

        byte[] excel = excelExportServicio.exportarConsumos(consumos, fields);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=consumos.xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(excel);
    }
}