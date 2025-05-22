
package servicio;

import java.io.IOException;
import org.springframework.web.multipart.MultipartFile;

public interface HuaweiClienteServicio {
        
    public String uploadFileTos3bucket(MultipartFile multipartFile, String bucketName) throws IOException;
    public String uploadFileTos3bucket(MultipartFile multipartFile, String bucketName, String nombreArchivo) throws IOException;
    public String uploadFileTos3bucketOtass(MultipartFile multipartFile) throws IOException;    
    public String uploadFileTos3bucketOtassIntervencionesIntervencion3(MultipartFile multipartFile) throws IOException;    
    public String uploadFileTos3bucketOtassIntervencionesIntervencion3(MultipartFile multipartFile, String nombreArchivo) throws IOException;        
    public String uploadFileTos3bucketOtassIntervencionesIntervencion3ArchivosExportados(MultipartFile mf, String na) throws IOException;    
    public String uploadFileTos3bucketOtassIntervencionesIntervencion4(MultipartFile multipartFile) throws IOException;    
    public String uploadFileTos3bucketOtassIntervencionesIntervencion5(MultipartFile multipartFile) throws IOException;    
    public String uploadFileTos3bucketOtassIntervencionesDocumentoSustento(MultipartFile multipartFile) throws IOException;    
    public String uploadFileTos3bucketOtassIntervencionesDocumentoSustento(MultipartFile multipartFile, String nombreArchivo) throws IOException;    
    public String uploadFileTos3bucketSunassNotificacion(MultipartFile multipartFile) throws IOException;    
    public String uploadFileTos3bucketAppInventario(MultipartFile multipartFile) throws IOException;    
    public void deleteFileFromS3Bucket(String fileUrl);
    public byte[] downloadFileTos3bucket(String fileUrl) throws IOException;
    public String uploadFileTos3bucketVMA(MultipartFile multipartFile) throws IOException;
    public String uploadFileTos3bucketEcoeficiencia(MultipartFile multipartFile) throws IOException;
    public void deleteFileFromS3Bucket(String fileUrl, String nameBucket);
    public String uploadFileTos3bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos(MultipartFile multipartFile, String nombreArchivo) throws IOException;        
}