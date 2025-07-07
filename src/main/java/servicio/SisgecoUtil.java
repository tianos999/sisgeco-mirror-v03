/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import comercial.helper.TipoFormatoExportacion;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author PK
 */
public class SisgecoUtil {
    
    public static String obtenerMimeTypeDeFormatoExportacion(String formatoExportacion) {

        String mimeType = null;

        if (formatoExportacion.equals(TipoFormatoExportacion.PDF.getValue())) {
            mimeType = "application/pdf";
        } else if (formatoExportacion.equals(TipoFormatoExportacion.EXCEL.getValue())) {
            mimeType = "application/xls";
        }

        return mimeType;
    }

    public static Boolean esNoNulo(Object o) {
        return o != null;
    }

    public static Boolean esNulo(Object o) {
        return o == null;
    }

    public static File convertMultiPartToFile(MultipartFile file, String rutaCarpetaArchivosAdjuntos) throws IOException {
        System.out.println("rutaCarpetaArchivosAdjuntos: " + rutaCarpetaArchivosAdjuntos);
        System.out.println("getOriginalFilename: " + file.getOriginalFilename());
        File convFile = new File(rutaCarpetaArchivosAdjuntos + file.getOriginalFilename());
        //File convFile = new File("/opt/archivosAdjuntos/" + file.getOriginalFilename());
        //File convFile = new File(file.getOriginalFilename());
        FileOutputStream fos = new FileOutputStream(convFile);
        fos.write(file.getBytes());
        fos.close();
        return convFile;
    }

    public static String getS3FileName(MultipartFile multiPart) {
        return obtenerFechaHoraActualFormato() + "_" + multiPart.getOriginalFilename().replace(" ", "_");
    }
    
    public static String getS3FileName(String nombreArchivo) {
        return obtenerFechaHoraActualFormato() + "_" + nombreArchivo.replace(" ", "_");
    }

    public static String obtenerFechaHoraActualFormato() {
        Timestamp ahora = obtenerFechaHoraActual();
        SimpleDateFormat format;
        format = new SimpleDateFormat("yyyy/MM/dd/HH:mm:ss");
        return format.format(new Date(ahora.getTime()));
    }

    public static String obtenerFechaHoraFormTimeFormato(Long time) {
        SimpleDateFormat format;
        format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        return format.format(new Date(time));
    }

    public static Timestamp obtenerFechaHoraActual() {
        java.util.Date date = new java.util.Date();
        Timestamp timeStampTransaction = new Timestamp(date.getTime());
        return timeStampTransaction;
    }

    public static String completarCadenaConCeros(Integer length, String cadena) {
        return (cadena.length() < length) ? String.format("%0" + String.valueOf(length - cadena.length()) + "d%s", 0, cadena) : cadena;
    }

    public static String toString(Object o) {
        return esNoNulo(o) ? o.toString() : null;
    }

    public static String getClientIpAddr(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.length() == 0 || ip.equalsIgnoreCase("unknown")) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || ip.equalsIgnoreCase("unknown")) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || ip.equalsIgnoreCase("unknown")) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (ip == null || ip.length() == 0 || ip.equalsIgnoreCase("unknown")) {
            ip = request.getHeader("HTTP_X_FORWARDED");
        }
        if (ip == null || ip.length() == 0 || ip.equalsIgnoreCase("unknown")) {
            ip = request.getHeader("HTTP_X_CLUSTER_CLIENT_IP");
        }
        if (ip == null || ip.length() == 0 || ip.equalsIgnoreCase("unknown")) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (ip == null || ip.length() == 0 || ip.equalsIgnoreCase("unknown")) {
            ip = request.getHeader("HTTP_FORWARDED_FOR");
        }
        if (ip == null || ip.length() == 0 || ip.equalsIgnoreCase("unknown")) {
            ip = request.getHeader("HTTP_FORWARDED");
        }
        if (ip == null || ip.length() == 0 || ip.equalsIgnoreCase("unknown")) {
            ip = request.getHeader("HTTP_VIA");
        }
        if (ip == null || ip.length() == 0 || ip.equalsIgnoreCase("unknown")) {
            ip = request.getHeader("REMOTE_ADDR");
        }
        if (ip == null || ip.length() == 0 || ip.equalsIgnoreCase("unknown")) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
    
//    public static UsuarioSesion obtenerUsuarioSession() {
//        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
//        HttpServletRequest request = requestAttributes.getRequest();
//        HttpSession session = request.getSession(true);
//        UsuarioSesion usuarioSession = null;
//        if (esNoNulo(session)) {
//            usuarioSession = (UsuarioSesion) session.getAttribute("usuario");
//        }
//        return usuarioSession;
//    }
//    public static String obtenerDNIUsuarioSession() {
//        String dni = null;
//        UsuarioSesion usuario = obtenerUsuarioSession();
//        if (esNoNulo(usuario)) {
//            dni = usuario.getIdUsuario();
//        }
//        return dni;
//    }
}
