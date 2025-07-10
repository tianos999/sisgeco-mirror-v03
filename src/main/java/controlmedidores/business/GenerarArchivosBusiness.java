/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.helper.Sesion;
import controlmedidores.dao.BeanBindingDAOLocal;
import helper.Utiles_Exportar;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GenerarArchivosBusiness implements GenerarArchivosBusinessLocal {

    @Autowired
    public BeanBindingDAOLocal beanBindingDAOLocal;
    @Autowired
    public MantenimientoParametrosBusinessLocal mantenimientoParametrosDAOLocal;

    @Override
    public void generarArchivoSICITxt(Long numInscrip, String idMedidor) throws Exception {

        Session session = null;
        List lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaDatosArchivoSICIHistoricoClienteMedidor(session, numInscrip, idMedidor);

            if (lista != null && !lista.isEmpty()) {
                ArrayList datos = helper.Utiles_Varios.convertirListToArrayList(lista);
                String nombreArchivo, extArchivo, delimitador, ruta;
                File directorio;
                ruta = "S:\\APLICA\\Cobranza\\Triveca\\";
                directorio = new File("S:\\APLICA\\Cobranza\\Triveca");
                if (!directorio.exists()) {
                    if (directorio.mkdirs()) {
                    }
                }
                nombreArchivo = getNombreArchivoSICI();
                extArchivo = ".txt";
                delimitador = "|";
                Utiles_Exportar ue = new Utiles_Exportar(ruta + nombreArchivo, extArchivo, delimitador, datos);
                ue.exportarArchivoTexto(8, 4, 9);
            }
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    private String getNombreArchivoSICI() throws Exception {
        String nomArchivo = "";
        int contador = mantenimientoParametrosDAOLocal.getContadorArchivoSICI();
        nomArchivo = "M" + helper.Utiles_Cadena.completaCeros("" + contador, 7);
        return nomArchivo;
    }
}
