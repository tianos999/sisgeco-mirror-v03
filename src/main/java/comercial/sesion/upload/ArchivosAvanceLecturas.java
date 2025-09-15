package comercial.sesion.upload;

import java.util.Calendar;
import java.util.HashMap;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.io.File;

/**
 *
 * @author Cmop
 */
@Component
@Scope(value = "singleton")
public class ArchivosAvanceLecturas {

    @Value("${upload_preview_excel}")
    private String upload_preview_excel;

    private HashMap<String, ArchivoAvanceLecturas> listadoArchivos = new HashMap();
    private HashMap<String, String> listadoRutas = new HashMap();

    public String generaArchivo(Integer partes, String extension) {
        
        String directorio = upload_preview_excel != null ? upload_preview_excel : "";
        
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
        String ruta_archivo = upload_preview_excel + nombre_archivo;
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

    public String getPhysicalRoute(String nombre) {
        String rutaPrincipal = upload_preview_excel != null ? upload_preview_excel : "";
        File carpeta = new File(rutaPrincipal);

        if (!carpeta.exists() || !carpeta.canWrite()) {
            rutaPrincipal = System.getProperty("java.io.tmpdir") + "/padron.upload/";
            carpeta = new File(rutaPrincipal);
            carpeta.mkdirs();
        }

        String rutaFinal = rutaPrincipal + nombre;
        listadoRutas.put(nombre, rutaFinal);
        return rutaFinal;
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
