package controlador.avalon;

import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pojo.*;
import pojo.entity.AvalonCobranzaRequestDTO;
import servicio.AvalonServicio;
import servicio.ExcelExportServicio;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Controller
@RequestMapping("/seguridadComercial")
public class ControladorAvalon {

    @Autowired
    private AvalonServicio avalonServicio;

    @Autowired
    private ExcelExportServicio excelExportServicio;

    @PostMapping("/facturacion/exportar.htm")
    public ResponseEntity<byte[]> exportarAsientosContablesFacturacion(
            @RequestBody @NotNull AvalonFacturacionRequestDTO request
            ) throws Exception{

        String prefijoZip = "Facturacion", prefijoCabecera = "TWC", prefijoDetalle = "TWL";

        List<AsientosContablesFacturacionCabeceraDTO> cabecera =
                avalonServicio.obtenerAsientosContablesFacturacionCabecera(request.getAnio(), request.getMes());
        List<AsientosContablesFacturacionDetalleDTO> detalle =
                avalonServicio.obtenerAsientosContablesFacturacionDetalle(request.getAnio(), request.getMes());

        byte[] excelCabecera = excelExportServicio.exportarAExcel(cabecera, "TWC");
        byte[] excelDetalle = excelExportServicio.exportarAExcel(detalle, "TWL");

        byte[] zipBytes = crearZip(
                excelCabecera, excelDetalle,
                request.getAnio(), request.getMes(),
                prefijoCabecera, prefijoDetalle
        );

        String anioCorto = String.format("%02d", request.getAnio() % 100);
        String nombreArchivo = String.format("%s_%02d%s.zip", prefijoZip, request.getMes(), anioCorto);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + nombreArchivo)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(zipBytes.length)
                .body(zipBytes);
    }

    @PostMapping("/cobranza/exportar.htm")
    public ResponseEntity<byte[]> exportarAsientosContablesCobranza(
            @RequestBody @NotNull AvalonCobranzaRequestDTO request
    ) throws Exception{

        String prefijoZip = "Cobranza", prefijoCabecera = "TEC", prefijoDetalle = "TEL";

        String[] partes = request.getPeriodo().split("-");
        int mes = Integer.parseInt(partes[0]);
        int anio = Integer.parseInt(partes[1]);

        List<AsientosContablesCobranzaCabeceraDTO> cabecera =
                avalonServicio.obtenerAsientosContablesCobranzaCabecera(request.getPeriodo());
        List<AsientosContablesCobranzaDetalleDTO> detalle =
                avalonServicio.obtenerAsientosContablesCobranzaDetalle(request.getPeriodo());

        byte[] excelCabecera = excelExportServicio.exportarAExcel(cabecera, "TEC");
        byte[] excelDetalle = excelExportServicio.exportarAExcel(detalle, "TEL");



        byte[] zipBytes = crearZip(
                excelCabecera, excelDetalle,
                anio, mes,
                prefijoCabecera, prefijoDetalle
        );

        String anioCorto = String.format("%02d", anio % 100);
        String nombreArchivo = String.format("%s_%02d%s.zip", prefijoZip, mes, anioCorto);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + nombreArchivo)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(zipBytes.length)
                .body(zipBytes);
    }

    private byte[] crearZip(
            byte[] cabecera, byte[] detalle,
            Integer anio, Integer mes,
            String prefijoCabecera, String prefijoDetalle) throws IOException {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ZipOutputStream zos = new ZipOutputStream(baos);


        String anioCorto = String.format("%02d", anio % 100);

        String nombreCabecera = String.format("%s%02d%s.xlsx", prefijoCabecera, mes, anioCorto);
        ZipEntry entryCabecera = new ZipEntry(nombreCabecera);
        zos.putNextEntry(entryCabecera);
        zos.write(cabecera);
        zos.closeEntry();

        String nombreDetalle = String.format("%s%02d%s.xlsx", prefijoDetalle, mes, anioCorto);
        ZipEntry entryDetalle = new ZipEntry(nombreDetalle);
        zos.putNextEntry(entryDetalle);
        zos.write(detalle);
        zos.closeEntry();

        zos.close();
        return baos.toByteArray();
    }
}
