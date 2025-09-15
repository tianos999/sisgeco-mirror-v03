package comercial.sesion.upload;

import java.util.Calendar;
import java.util.HashMap;
import org.apache.commons.lang3.StringUtils;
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
    //@Value("UPLOAD_SISGECO_FOLDER/")
    //@Value("C:\\Users\\jafeth.bendezu\\Documents\\SES_CODE\\PROGRAMS\\eclipse\\eclipse_2025_MIGRACION\\eclipse\\UPLOAD_SISGECO_FOLDER\\")
    @Value("C:\\UPLOAD_SISGECO_FOLDER_3\\")
    private String directorioTemporal;

    private HashMap<String, ArchivoAvanceLecturas> listadoArchivos = new HashMap();
    private HashMap<String, String> listadoRutas = new HashMap();

    public String generaArchivo(Integer partes, String extension) {
        
        String directorio = directorioTemporal != null ? directorioTemporal : "";
        
        ArchivoAvanceLecturas archivo = new ArchivoAvanceLecturas();
        String nombre_archivo = Calendar.getInstance().getTimeInMillis() + "." + extension;
        String ruta_archivo = directorio + nombre_archivo;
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
      
      if (StringUtils.isBlank(nombre) || parte == null) {
        return;
      }
      
      ArchivoAvanceLecturas aal = listadoArchivos.get(nombre);
      
      if (aal == null) {
        return;
      }
      
      byte[][] binario = aal.getArchivoBinario();
      
      if (binario != null) {
        binario[parte] = datos;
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
