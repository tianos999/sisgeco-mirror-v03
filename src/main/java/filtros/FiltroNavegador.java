/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package filtros;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author pablojesus
 */
public final class FiltroNavegador implements Filter {

    private ArrayList<String> listaOmisos = new ArrayList<String>();
    private final String USER_AGENT = "User-Agent";

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {        
        this.filterConfig = filterConfig;
        listaOmisos.add("http://localhost");
        listaOmisos.add("/servicioWeb");        
        listaOmisos.add("/imagenes/firefox_permitido.png");
        listaOmisos.add("/imagenes/logo.png");
        listaOmisos.add("/imagenes/logo.ico");
        listaOmisos.add("/filtronavegador.htm");
        listaOmisos.add("/js/jquery.client.js");
        listaOmisos.add("/js/jquery-1.5.min.js");
        listaOmisos.add("/sisgecosoa/SISGECOREMOTING");                        
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = ((HttpServletRequest) request);
        HttpServletResponse httpServletResponse = ((HttpServletResponse) response);                
//        String address = request.getRemoteAddr();
//        String host = request.getRemoteHost();
        //verlog.debug("IP = " + httpServletRequest.getRemoteAddr()+", HOSTNAME = "+httpServletRequest.getRemoteHost()+" ,AGENTE-DETECTADO = "+ httpServletRequest.getHeader("User-Agent").toLowerCase());
        //verlog.debug(httpServletRequest.getRequestURL().toString());
        
        httpServletResponse.addHeader("Access-Control-Allow-Origin", "*");
        httpServletResponse.addHeader("Access-Control-Allow-Methods", "POST, GET, PUT, UPDATE, OPTIONS, DELETE");
        httpServletResponse.setHeader("Access-Control-Allow-Headers", "Origin,X-Requested-With,Content-Type,Accept,Token,Pragma,Cache-Control,If-Modified-Since,x-auth-token");               
        
        if (!buscarOmisos(httpServletRequest)) {
            String header = httpServletRequest.getHeader(USER_AGENT).toLowerCase();
            String browser = "";
            boolean invalido = true;
            if (header.indexOf("chrome") != -1) {
                browser = "CHROME";
            } else if (header.indexOf("safari") != -1) {
                browser = "SAFARI";
            } else if (header.indexOf("opera") != -1) {
                browser = "OPERA";
            } else if (header.indexOf("msi") != -1) {
                browser = "INTERNET EXPLORER";
            } else if (header.indexOf("mozilla") != -1) {
                invalido = false;
            } else {
                browser = "DESCONOCIDO";
            }
            if (!invalido) {
                chain.doFilter(request, response);
            } else {                
                verlog.warn("NAVEGADOR INVALIDO DETECTADO :" + browser);
                httpServletResponse.sendRedirect(httpServletRequest.getContextPath() + "/filtronavegador.htm");
            }
        } else {
            chain.doFilter(request, response);
        }
    }

    private boolean buscarOmisos(HttpServletRequest rq) {
        boolean rpta = false;
        for (String omiso : listaOmisos) {            
            if (rq.getRequestURL().toString().endsWith(omiso) || rq.getRequestURL().toString().contains(omiso)) {                
                rpta = true;
                break;
            }
        }        
        return rpta;
    }

    @Override
    public void destroy() {
        filterConfig = null;
    }

    @Override
    public String toString() {
        StringBuilder sb = null;
        if (filterConfig == null) {
            sb = new StringBuilder("ENTRADAS DE USUARIOS DESDE NAVEGADORES");
        } else {
            sb = new StringBuilder("filtroNoIE(");
            sb = sb.append(filterConfig);
            sb = sb.append(")");
        }
        return sb.toString();
    }
    private FilterConfig filterConfig;
    private static Logger verlog = LoggerFactory.getLogger(FiltroNavegador.class);
}
