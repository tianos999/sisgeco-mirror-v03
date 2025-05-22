package micomet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import javax.servlet.AsyncContext;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/cometajax"}, asyncSupported = true)
public class AjaxCometServlet extends HttpServlet {

    private static final Queue<Cliente> colaContextosAsincronos = new ConcurrentLinkedQueue<Cliente>();
    private static final BlockingQueue<Mensaje> colaMensajes = new LinkedBlockingQueue<Mensaje>();
    private Thread hiloNotificador = null;
    private static final String INICIO_SCRIPT_TAG = "<script type='text/javascript'>\n";
    private static final String FIN_SCRIPT_TAG = "</script>\n";

    @Override
    public void init(ServletConfig config) throws ServletException {
        Runnable RunnableNotificador = new Runnable() {

            @Override
            public void run() {
                boolean ejecucion = false;
                boolean enviado=false;
                Mensaje mensaje = null;
                while (!ejecucion) {
                    mensaje = null;
                    try {
                        mensaje = colaMensajes.take();
                        enviado=false;
                        for (Cliente c : colaContextosAsincronos) {
                            if (mensaje.getIdProvincia() == c.getIdProvincia() && mensaje.getIdDistrito() == c.getIdDistrito()) {
                                try {
                                    AsyncContext ac = c.getContextoAsincrono();
                                    PrintWriter clienteEscritor = ac.getResponse().getWriter();
                                    clienteEscritor.println(mensaje.getMensaje());
                                    clienteEscritor.flush();
                                    ac.complete();
                                    enviado=true;
                                    colaContextosAsincronos.remove(c);                                    
                                } catch (IOException ex) {
                                    colaContextosAsincronos.remove(c);
                                }
                            }
                        }
                        if(enviado==false){
                            colaMensajes.put(mensaje);
                            hiloNotificador.sleep(100);
                        }
                    } catch (InterruptedException iex) {
                        ejecucion = true;
                    }
                }
            }
        };
        hiloNotificador = new Thread(RunnableNotificador);
        //hiloNotificador.start();
        //System.out.println("SERVLET AjaxCometServlet INICIADO");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

        String idProvincia, idDistrito;
        int idProvinciaInt, idDistritoInt;

        try {
            idProvincia = req.getParameter("idProvincia");
            idDistrito = req.getParameter("idDistrito");

            if (idProvincia != null && !idProvincia.isEmpty()) {
                idProvinciaInt = Integer.parseInt(idProvincia);
                if (idDistrito != null && !idDistrito.isEmpty()) {
                    idDistritoInt = Integer.parseInt(idDistrito);
                } else {
                    //System.out.println("Error Distrito es Nulo");
                    return;
                }
            } else {
                //System.out.println("Error Provincia es Nulo");
                return;
            }
        } catch (NumberFormatException nfe) {
            //System.out.println("Error al convertir parametros a enteros");
            return;
        }

        //Empieza el contexto asíncrono
        req.setAttribute("org.apache.catalina.ASYNC_SUPPORTED", true);
        final AsyncContext ac = req.startAsync();
        ac.setTimeout(24 * 60 * 60 * 1000);

        Cliente cliente = new Cliente(idProvinciaInt, idDistritoInt, ac);
        ac.addListener(new OyenteAsincrono(colaContextosAsincronos, cliente));

        colaContextosAsincronos.add(cliente);
        //System.out.println("Log: Agregado Cliente(" + idProvinciaInt + "-" + idDistritoInt + ")");

        res.setContentType("text/html");
        res.setHeader("Cache-Control", "private");
        res.setHeader("Pragma", "no-cache");
        //System.out.println("DESPUES DE LLAMAR A doGet de SERVLET AjaxCometServlet");
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/plain");
        res.setHeader("Cache-Control", "private");
        res.setHeader("Pragma", "no-cache");

        req.setCharacterEncoding("UTF-8");

        //System.out.println("INICIANDO NOTIFICACION AL CAS...........");
        //System.out.println("req.getParameter('idProvincia') "+req.getParameter("idProvincia"));
        //System.out.println("req.getParameter('idDistrito') "+req.getParameter("idDistrito"));
        //System.out.println("req.getParameter('objetoJSon') "+req.getParameter("objetoJSon"));
        notificarNuevoMensaje(new Mensaje(Integer.parseInt(req.getParameter("idProvincia")), Integer.parseInt(req.getParameter("idDistrito")), req.getParameter("objetoJSon")));
        res.getWriter().println("success");
        //System.out.println("DESPUES DE LLAMAR A doPost de SERVLET AjaxCometServlet");

    }

    @Override
    public void destroy() {
        colaContextosAsincronos.clear();
        hiloNotificador.interrupt();
    }

    protected void notificarNuevoMensaje(Mensaje mensaje) throws IOException {
        try {
            colaMensajes.put(mensaje);
        } catch (Exception ex) {
            throw new IOException(ex);
        }
    }
}
