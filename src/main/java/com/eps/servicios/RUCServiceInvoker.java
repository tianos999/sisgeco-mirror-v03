/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eps.servicios;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.net.ssl.SSLContext;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.web.client.RestTemplate;

/**
 *
 * @author aandres
 */
public class RUCServiceInvoker {

    private static final String ENDPOINT_RUC_API = "https://ofin.epsgrau.pe/tramitedocuweb-ws/empresa/";
    private static final String ENDPOINT_RUC_API_2 = "https://api.apis.net.pe/v2/sunat/ruc?numero=";
    private static final String TOKEN_RUC_API = "&token=apis-token-5964.dNpyfTfluCZceBhTmJWsqYr-jQkkmx5Q";
     private static final String ENDPOINT_RUC_API_3 = "http://api.apis.net.pe/v1/ruc?numero=";
    public static Map obtenerEmpresaSunat(String numeroRuc) throws NoSuchAlgorithmException, KeyManagementException {
        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<Map> requestBody = new HttpEntity<Map>(crearHeaders());
        return restTemplate.exchange(ENDPOINT_RUC_API_3 + numeroRuc, HttpMethod.GET, requestBody, Map.class).getBody();
    }

    private static HttpHeaders crearHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type", "application/json");
        return headers;
    }
}
