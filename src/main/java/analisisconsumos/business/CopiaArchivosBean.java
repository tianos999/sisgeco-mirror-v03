package analisisconsumos.business;

import java.io.File;

import org.springframework.stereotype.Service;

import helper.Archivo;

@Service
public class CopiaArchivosBean implements CopiaArchivosLocal {

	@Override
	public String copiaArchivoTotfac(File origen, File destino) throws Exception {
		String ban = "bien";
		try {
			File directorio_destino = new File(destino.getAbsolutePath());
			
			if (!directorio_destino.exists()) {
				directorio_destino.mkdirs();// Creamos el directorio.
			}
			
			File destino_copia;
			if (ban.trim().equalsIgnoreCase("bien")) {
				destino_copia = new File(destino.getAbsolutePath() + "TOTFAC" + "1.DBF");
				// Eliminar el archivo en el destino
				if (destino.exists()) {
					if (destino.delete()) {
						////
					}
				}
				if (destino_copia.exists()) {
					if (destino_copia.delete()) {
						////
					}
				}
				// Copiar
				Archivo.copiarArchivos(origen, destino);
				ban = "bien";
			}
		} catch (Exception ex) {
			ban = ex.getMessage();
			throw ex;
		}
		
		return ban;
	}

}
