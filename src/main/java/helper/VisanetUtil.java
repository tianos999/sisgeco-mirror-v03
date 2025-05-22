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
import java.util.Date;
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

//    private static final String ENDPOINT_SECURITY_API = "https://apitestenv.vnforapps.com/api.security/v1/security";
//    private static final String ENDPOINT_CREATEQR_API = "https://apitestenv.vnforapps.com/api.qr.manager/v1/qr/";
//    private static final String ENDPOINT_CREATEQR_DATOS = "https://apitestenv.vnforapps.com/api.qr.batch/qr/batch";
//    private static final String ENDPOINT_RESPONSEQR_DATOS = "https://apitestenv.vnforapps.com/api.qr.batch/qr/status";
//    private static final String MERCHANT_ID = "100128038";
//    private static final String ACCESS_KEY_ID = "integraciones.visanet@necomplus.com";
//    private static final String SECRET_KEY_ID = "d5e7nk$M";

    //Se usa para enviar Petición de QR, Procesar Respuesta de QR y Afiliación Pago Programado
    public static String crearTokenSeguridad(String securityApi, String accessKey, String secretKey) throws NoSuchAlgorithmException, KeyManagementException {
//        SSLContext context = SSLContext.getInstance("TLSv1.2");
//        context.init(null, null, null);
        // CloseableHttpClient httpClient = HttpClientBuilder.create().setSSLContext(context).build();
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<String> requestBody = new HttpEntity<String>(crearHeaders(crearBasicAuthString(accessKey, secretKey), "Basic"));
        return restTemplate.exchange(securityApi, HttpMethod.POST, requestBody, String.class).getBody();
    }
    
    //Se usa en Afiliación Pago Programado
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
//        body.put("status", true);
        HttpEntity<Object> requestBody = new HttpEntity<Object>(body, crearHeaders(token, null));
        return restTemplate.exchange(responseqrApi, HttpMethod.POST, requestBody, ResponseQRVisa.class).getBody();
    }
    
    /*
    public static ResponseQRVisa generarQR(Long numInscripcion, BigDecimal monto, String token) {

        System.out.println("<<<<<------------ GENERAR QR ------------>>>>>>");
        RestTemplate restTemplate = new RestTemplate();
        Map body = new HashMap<String, Object>();
        Map parametro = new HashMap<String, String>();
        Object[] parametros = new Object[3];
        body.put("enabled", true);
        parametro.put("name", "merchantId");
        parametro.put("value", "438933213");
        parametros[0] = parametro;
        parametro = new HashMap<String, String>();
        parametro.put("name", "transactionCurrency");
        parametro.put("value", "604");
        parametros[1] = parametro;
        parametro = new HashMap<String, String>();
        parametro.put("name", "transactionAmount");
        parametro.put("value", monto.toString());
        parametros[2] = parametro;
        body.put("param", parametros);

       /* Map comp = new HashMap<String, String>();
        comp.put("name", "cliente");
        Map tags = new HashMap<String, String>();
        tags.put("tag", "suministro");
        tags.put("value", numInscripcion.toString());
        comp.put("tags", "tags");
        body.put("comp", comp);
        body.put("tagType", "STATIC");
        body.put("validityDate", "31122019");
        HttpEntity<Object> requestBody = new HttpEntity<Object>(body, crearHeaders(token));
        return restTemplate.exchange(ENDPOINT_CREATEQR_API, HttpMethod.POST, requestBody, ResponseQRVisa.class).getBody();
    }*/
    /*
    public static ResponsePagoProgramadoAfiliaciones consultarAfiliadosPagoProgramado(String requestApi, String accessKey, String secretKey, String merchantId) throws NoSuchAlgorithmException, KeyManagementException, ParseException {
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        Map body = new HashMap<String, Object>();
        Date hoy = new Date();
        String fecha = Fecha.getFechaHoraVisanet(hoy);
//        String fechaInicio = Fecha.getFechaSimple((new Fecha()).sumarMesesFecha(hoy, -1));
        String fechaInicio = Fecha.getFechaSimple((new Fecha("04/09/2019").getDate()));
        String fechaFin = Fecha.getFechaSimple(hoy);
        body.put("merchantId", merchantId);
        body.put("dateTime", fecha);
        Map dataMap = new HashMap<String, String>();
        dataMap.put("affiliationDateFrom", fechaInicio);
        dataMap.put("affiliationDateTo", fechaFin);
        dataMap.put("merchantId", merchantId);
        dataMap.put("channelId", "6");
        dataMap.put("status", "0");//Solo los que estan afiliados
        body.put("dataMap", dataMap);

        HttpEntity<Object> requestBody = new HttpEntity<Object>(body, crearHeaders(crearBasicAuthString(accessKey, secretKey), "Basic"));
        return restTemplate.exchange(requestApi, HttpMethod.POST, requestBody, ResponsePagoProgramadoAfiliaciones.class).getBody();
    }
    
    public static ResponsePagoProgramadoAfiliaciones creacionCargo(String requestApi, String accessKey, String secretKey, String merchantId, BigDecimal monto, String codigoProducto, Long idBeneficiario) throws NoSuchAlgorithmException, KeyManagementException, ParseException {
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        Map body = new HashMap<String, Object>();
        Date hoy = new Date();
        String fecha = Fecha.getFechaHoraVisanet(hoy);
        String fechaCargo = Fecha.getFechaSimple((new Fecha()).sumarDiasFecha(hoy, 1));

        body.put("merchantId", merchantId);
        body.put("dateTime", fecha);
        Map dataMap = new HashMap<String, String>();
        dataMap.put("merchantId", merchantId);
        dataMap.put("chargeDate", fechaCargo);
        dataMap.put("chargeAmount", monto);
        dataMap.put("operationType", "C");
        dataMap.put("channelId", "6");
        dataMap.put("productCode", codigoProducto);
        dataMap.put("beneficiaryId", idBeneficiario);
        body.put("dataMap", dataMap);

        HttpEntity<Object> requestBody = new HttpEntity<Object>(body, crearHeaders(crearBasicAuthString(accessKey, secretKey), "Basic"));
        return restTemplate.exchange(requestApi, HttpMethod.POST, requestBody, ResponsePagoProgramadoAfiliaciones.class).getBody();
    }
    
    public static ResponsePagoProgramadoAfiliaciones consultarCargosAutorizados(String requestApi, String accessKey, String secretKey, String merchantId) throws NoSuchAlgorithmException, KeyManagementException, ParseException {
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        Map body = new HashMap<String, Object>();
        Date hoy = new Date();
        String fecha = Fecha.getFechaHoraVisanet(hoy);
        String fechaInicio = Fecha.getFechaSimple((new Fecha()).sumarDiasFecha(hoy, -7));
        String fechaFinal = Fecha.getFechaSimple(hoy);

        body.put("merchantId", merchantId);
        body.put("dateTime", fecha);
        Map dataMap = new HashMap<String, String>();
        dataMap.put("merchantId", merchantId);
        dataMap.put("channelAffiliation", "6");
        dataMap.put("channelId", "6");
        dataMap.put("status", "5");
        dataMap.put("requestDateFrom", fechaInicio);
        dataMap.put("requestDateTo", fechaFinal);
        body.put("dataMap", dataMap);

        HttpEntity<Object> requestBody = new HttpEntity<Object>(body, crearHeaders(crearBasicAuthString(accessKey, secretKey), "Basic"));
        return restTemplate.exchange(requestApi, HttpMethod.POST, requestBody, ResponsePagoProgramadoAfiliaciones.class).getBody();
    }
    
    public static ResponsePagoProgramadoAfiliaciones consultarCargosbyIdBeneficiario(String requestApi, String accessKey, String secretKey, String merchantId, Long idBeneficiario, String fechaCargo) throws NoSuchAlgorithmException, KeyManagementException, ParseException {
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, null, null);
        SSLContext.setDefault(ctx);
        RestTemplate restTemplate = new RestTemplate();
        Map body = new HashMap<String, Object>();
        Date hoy = new Date();
        String fecha = Fecha.getFechaHoraVisanet(hoy);

        body.put("merchantId", merchantId);
        body.put("dateTime", fecha);
        Map dataMap = new HashMap<String, String>();
        dataMap.put("merchantId", merchantId);
        dataMap.put("channelAffiliation", "6");
        dataMap.put("channelId", "6");
        dataMap.put("beneficiaryId", idBeneficiario);
        dataMap.put("requestDateFrom", fechaCargo);
        dataMap.put("requestDateTo", fechaCargo);
        body.put("dataMap", dataMap);

        HttpEntity<Object> requestBody = new HttpEntity<Object>(body, crearHeaders(crearBasicAuthString(accessKey, secretKey), "Basic"));
        return restTemplate.exchange(requestApi, HttpMethod.POST, requestBody, ResponsePagoProgramadoAfiliaciones.class).getBody();
    }
    */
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
