package sisgeco.seguridad.helper;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PropiedadesSistema {

    private static String ip;
    private static String mac;
    private static String host;
    private static byte add[];
    private static InetAddress direccionLocal;
    
    private static Logger verlog = LoggerFactory.getLogger(PropiedadesSistema.class);

    public static String getIp() {
        if (ip == null) {
            ip = obtenerDireccion().getHostAddress();
        }
        return ip;
    }

    public static String getHost() {
        if (host == null) {
            host = obtenerDireccion().getHostName();
        }
        return host;
    }

    public static byte[] getAddress() {
        if (add == null) {
            add = obtenerDireccion().getAddress();
        }
        return add;
    }

    public static String getMac() {
        mac = null;
        NetworkInterface ntwi;
        try {

            direccionLocal = InetAddress.getByAddress(getHost(), getAddress());
            ntwi = NetworkInterface.getByInetAddress(direccionLocal);
            //mac = convierteArrayByte_HexadecimalString(ntwi.getHardwareAddress());
            mac="";

        } catch (SocketException ex) {
            verlog.warn(ex.toString(),ex);
        } catch (UnknownHostException ex) {
            verlog.warn(ex.toString(),ex);
        }

        return mac;
    }

    public static InetAddress obtenerDireccion() {
        InetAddress i = null;
        // NetworkInterface ni = new NetworkInterface.;
        try {
            i = InetAddress.getLocalHost();
           //   // name and IP address
           //  // IP address only
        } catch (UnknownHostException ex) {
            verlog.warn(ex.toString(),ex);
        }
        return i;
    }

    public static String convierteArrayByte_HexadecimalString(byte[] mac) {
        String retorno = "";
        int cont = 0;
        for (int i = 0; i < mac.length; i++) {
            cont += 1;
            //retorno+=Hex.encodeHexString(new byte[]{mac[i]});
            if (cont < mac.length) {
                retorno += "-";
            }
        }
        return retorno;
    }

    public static List obtenerInfoRedes() throws SocketException {
        List lista = new ArrayList(1);
        java.net.NetworkInterface ntwi;

        java.util.Enumeration<java.net.NetworkInterface> enume = java.net.NetworkInterface.getNetworkInterfaces();
        while (enume.hasMoreElements()) {
            ntwi = enume.nextElement();
            List<InterfaceAddress> direccList = ntwi.getInterfaceAddresses();
            for (InterfaceAddress direc : direccList) {
                List aux = new ArrayList(1);
                aux.add(ntwi);
                aux.add(direc.getAddress());
                lista.add(aux);
            }
        }

        return lista;
    }

    public static void main(String[] args) throws Exception {

        

    }
}
