package filtros;

import java.io.IOException;
import java.util.ArrayList;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author pablojesus
 */
public final class FiltroNavegador implements Filter {

	private static Logger verlog = LoggerFactory.getLogger(FiltroNavegador.class);

	private ArrayList<String> listaOmisos = new ArrayList<String>();
	private final String USER_AGENT = "User-Agent";
	private FilterConfig filterConfig;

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

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletResponse httpServletResponse = ((HttpServletResponse) response);
		httpServletResponse.addHeader("Access-Control-Allow-Origin", "*");
		httpServletResponse.addHeader("Access-Control-Allow-Methods", "POST, GET, PUT, UPDATE, OPTIONS, DELETE");
		httpServletResponse.setHeader("Access-Control-Allow-Headers", "Origin,X-Requested-With,Content-Type,Accept,Token,Pragma,Cache-Control,If-Modified-Since,x-auth-token");

		chain.doFilter(request, response);
	}
}
