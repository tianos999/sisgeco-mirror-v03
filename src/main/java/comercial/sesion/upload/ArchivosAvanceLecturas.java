package comercial.sesion.upload;

import java.util.Calendar;
import java.util.HashMap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 *
 * @author Cmop
 */
@Component
@Scope(value = "singleton")
public class ArchivosAvanceLecturas {

    //@Value("#{propsubida.carpeta_tmp}") // JAFETH
    private String directorioTemporal;

    private HashMap<String, ArchivoAvanceLecturas> listadoArchivos = new HashMap();
    private HashMap<String, String> listadoRutas = new HashMap();

    public String generaArchivo(Integer partes, String extension) {
        ArchivoAvanceLecturas archivo = new ArchivoAvanceLecturas();
        String nombre_archivo = Calendar.getInstance().getTimeInMillis() + "." + extension;
        String ruta_archivo = directorioTemporal + nombre_archivo;
        archivo.generaArchivo(partes, extension);
        listadoArchivos.put(nombre_archivo, archivo);
        listadoRutas.put(nombre_archivo, ruta_archivo);
        return nombre_archivo;
    }
    
    public String generaArchivoBancos(String planillaEntFin, Integer partes, String extension) {
        ArchivoAvanceLecturas archivo = new ArchivoAvanceLecturas();
        String nombre_archivo = planillaEntFin+"_"+Calendar.getInstance().getTimeInMillis() + "." + extension;
        String ruta_archivo = directorioTemporal + nombre_archivo;
        archivo.generaArchivo(partes, extension);
        listadoArchivos.put(nombre_archivo, archivo);
        listadoRutas.put(nombre_archivo, ruta_archivo);
        return nombre_archivo;
    }

    public void asignarParte(String nombre, Integer parte, byte[] datos) {
      
      ArchivoAvanceLecturas aal = listadoArchivos.get(nombre);
      
      if (aal != null) {
        aal.getArchivoBinario()[parte] = datos;
      }
    }

    public boolean verificarCompleto(String nombre) {
      
      ArchivoAvanceLecturas aal = listadoArchivos.get(nombre);
      
      if (aal != null) {
        return aal.verificarCompleto();
      }
      
        return false;
    }

    public String obtenerRutaFisica(String nombre) {
        return listadoRutas.get(nombre);
    }

    public byte[] todos(String nombre) {
      
      ArchivoAvanceLecturas aal = listadoArchivos.get(nombre);
      
      if (aal != null) {
        return aal.todos();
      }
      
        return null;
    }

    public void liberarMemoriaArchivo(String nombre) {
        listadoArchivos.remove(nombre);
    }
}
