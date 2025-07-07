/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

/**
 *
 * @author LuisGabriel
 */
import java.math.BigDecimal;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.SSLContext;
import org.apache.commons.codec.binary.Base64;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.web.client.RestTemplate;
import to.ResponsePagoAutorizacion;
import to.ResponseQRVisa;
import to.ResponseVerificarToken;

public class VisanetUtil {

    //Se usa para enviar Peticion de QR, Procesar Respuesta de QR y Afiliacion Pago Programado
    public static String crearTokenSeguridad(String securityApi, String accessKey, String secretKey) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<String> requestBody = new HttpEntity<String>(crearHeaders(crearBasicAuthString(accessKey, secretKey), "Basic"));
        return restTemplate.exchange(securityApi, HttpMethod.POST, requestBody, String.class).getBody();
    }
    
    //Se usa en Afiliacion Pago Programado
    public static String crearSesionVisa(String sesionApi, String token) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        Map body = new HashMap<String, Object>();
        body.put("amount", "0.01");
        body.put("channel", "paycard");
        body.put("antifraud", null);
        HttpEntity<Object> requestBody = new HttpEntity<Object>(body, crearHeaders(token, null));
        return restTemplate.exchange(sesionApi, HttpMethod.POST, requestBody, String.class).getBody();
    }
   
    public static ResponseQRVisa crearQrsPorArchivo(String requestqrApi, String fileBase64, String origin, String merchant, String rows, String token, String nameFile) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        Map body = new HashMap<String, Object>();
        body.put("file", fileBase64);
        body.put("origin", origin);
        body.put("merchant", merchant);
        body.put("rows", rows);
        body.put("nameFileProcess", nameFile);
        System.out.println("body = " + body.toString());
        HttpEntity<Object> requestBody = new HttpEntity<Object>(body, crearHeaders(token, null));
        return restTemplate.exchange(requestqrApi, HttpMethod.POST, requestBody, ResponseQRVisa.class).getBody();
    }
    
    public static ResponseQRVisa obtenerRespuestaQR(String responseqrApi, String idProceso, String token) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        Map body = new HashMap<String, Object>();
        body.put("idProcess", idProceso);
        HttpEntity<Object> requestBody = new HttpEntity<Object>(body, crearHeaders(token, null));
        return restTemplate.exchange(responseqrApi, HttpMethod.POST, requestBody, ResponseQRVisa.class).getBody();
    }
    
    public static ResponsePagoAutorizacion autorizarCargoConToken(String requestApi, String tokenTarjeta, String email, BigDecimal monto, String tokenVisa, Long idPedido) throws NoSuchAlgorithmException, KeyManagementException, ParseException {
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        Map body = new HashMap<String, Object>();
        body.put("antifraud", null);
        body.put("captureType", "manual");
        body.put("channel", "recurrent");
        body.put("countable", "true");

        Map order = new HashMap<String, String>();
        order.put("amount", monto);
        order.put("currency", "PEN");
        order.put("purchaseNumber", idPedido);
        body.put("order", order);

        Map card = new HashMap<String, String>();
        card.put("tokenId", tokenTarjeta);
        body.put("card", card);

        Map cardHolder = new HashMap<String, String>();
        cardHolder.put("email", email);
        body.put("cardHolder", cardHolder);
        
        HttpEntity<Object> requestBody = new HttpEntity<Object>(body, crearHeaders(tokenVisa, null));
        return restTemplate.exchange(requestApi, HttpMethod.POST, requestBody, ResponsePagoAutorizacion.class).getBody();
    }
    
    public static ResponseVerificarToken verificarTokenTarjetaPagoProgramado(String requestApi, String tokenTarjeta, String tokenVisa) throws NoSuchAlgorithmException, KeyManagementException, ParseException {
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        String urlApi = requestApi + "/token/email/" + tokenTarjeta;
        HttpEntity<Object> requestBody = new HttpEntity<Object>(crearHeaders(tokenVisa, null));
        return restTemplate.exchange(urlApi, HttpMethod.GET, requestBody, ResponseVerificarToken.class).getBody();
    }
    
    public static ResponsePagoAutorizacion consultarPedidoPagoProgramado(String requestApi, String tokenVisa, String idPedido) throws NoSuchAlgorithmException, KeyManagementException, ParseException {
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<Object> requestBody = new HttpEntity<Object>(crearHeaders(tokenVisa, null));
        return restTemplate.exchange(requestApi, HttpMethod.GET, requestBody, ResponsePagoAutorizacion.class).getBody();
    }
 
    private static HttpHeaders crearHeaders(String authorization, String prefijo) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Authorization", (prefijo == null ? "" : prefijo + " ") + authorization);
        headers.add("Content-Type", "application/json");
        return headers;
    }

    private static String crearBasicAuthString(String usuario, String clave) {
        byte[] credencialesBytes = usuario.concat(":").concat(clave).getBytes();
        byte[] base64CredencialesBytes = Base64.encodeBase64(credencialesBytes);
        return new String(base64CredencialesBytes);
    }

}
