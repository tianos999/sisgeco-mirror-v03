
package servicio;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.AmazonS3URI;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.util.IOUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import servicio.SisgecoUtil;

//@Service
public class AmazonClienteServicioImpl implements AmazonClienteServicio {

    private AmazonS3 s3Client;

//    @Value("${amazon.endpoint-url}") //Anotación no valida para spring 3.0.5
    private String endpointUrl;    
//    @Value("${amazon.access-key}")
    private String accessKey;
//    @Value("${amazon.secret-key}")
    private String secretKey;  
    private String bucketNameOtass;
    private String bucketNameOtassIntervencionesIntervencion3;
    private String bucketNameOtassIntervencionesIntervencion3ArchivosExportados;
    private String bucketNameOtassIntervencionesIntervencion4;
    private String bucketNameOtassIntervencionesIntervencion5;
    private String bucketNameOtassIntervencionesDocumentoSustento;
    private String bucketNameSunassNotificacion;
    private String bucketNameAppInventario;
    private String rutaCarpetaArchivosAdjuntos;
    private String bucketNameVMA;
    private String bucketNameEcoeficiencia;
    private String bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos;

    @PostConstruct
    private void initAmazon() {
        System.out.println("======= AMAZON AWS =======");
        System.out.println("endpointUrl_: " + this.endpointUrl); System.out.println("Access Key_: " + this.accessKey); System.out.println("Secret Key_: " + this.secretKey);
        AWSCredentials credentials = new BasicAWSCredentials(this.accessKey, this.secretKey);
        this.s3Client = new AmazonS3Client(credentials);
    }
    
    public AmazonS3 getS3Client() {
        return s3Client;
    }

    public void setS3Client(AmazonS3 s3Client) {
        this.s3Client = s3Client;
    }

    public String getEndpointUrl() {
        return endpointUrl;
    }

    public void setEndpointUrl(String endpointUrl) {
        this.endpointUrl = endpointUrl;
    }

    public String getAccessKey() {
        return accessKey;
    }

    public void setAccessKey(String accessKey) {
        this.accessKey = accessKey;
    }

    public String getSecretKey() {
        return secretKey;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    public String getBucketNameOtass() {
        return bucketNameOtass;
    }

    public void setBucketNameOtass(String bucketNameOtass) {
        this.bucketNameOtass = bucketNameOtass;
    }

    public String getBucketNameOtassIntervencionesIntervencion3() {
        return bucketNameOtassIntervencionesIntervencion3;
    }

    public void setBucketNameOtassIntervencionesIntervencion3(String bucketNameOtassIntervencionesIntervencion3) {
        this.bucketNameOtassIntervencionesIntervencion3 = bucketNameOtassIntervencionesIntervencion3;
    }

    public String getBucketNameOtassIntervencionesIntervencion3ArchivosExportados() {
        return bucketNameOtassIntervencionesIntervencion3ArchivosExportados;
    }

    public void setBucketNameOtassIntervencionesIntervencion3ArchivosExportados(String bucketNameOtassIntervencionesIntervencion3ArchivosExportados) {
        this.bucketNameOtassIntervencionesIntervencion3ArchivosExportados = bucketNameOtassIntervencionesIntervencion3ArchivosExportados;
    }
    
    public String getBucketNameOtassIntervencionesIntervencion4() {
        return bucketNameOtassIntervencionesIntervencion4;
    }

    public void setBucketNameOtassIntervencionesIntervencion4(String bucketNameOtassIntervencionesIntervencion4) {
        this.bucketNameOtassIntervencionesIntervencion4 = bucketNameOtassIntervencionesIntervencion4;
    }

    public String getBucketNameOtassIntervencionesIntervencion5() {
        return bucketNameOtassIntervencionesIntervencion5;
    }

    public void setBucketNameOtassIntervencionesIntervencion5(String bucketNameOtassIntervencionesIntervencion5) {
        this.bucketNameOtassIntervencionesIntervencion5 = bucketNameOtassIntervencionesIntervencion5;
    }
    
    public String getBucketNameOtassIntervencionesDocumentoSustento() {
        return bucketNameOtassIntervencionesDocumentoSustento;
    }

    public void setBucketNameOtassIntervencionesDocumentoSustento(String bucketNameOtassIntervencionesDocumentoSustento) {
        this.bucketNameOtassIntervencionesDocumentoSustento = bucketNameOtassIntervencionesDocumentoSustento;
    }
    
    public String getBucketNameSunassNotificacion() {
        return bucketNameSunassNotificacion;
    }

    public void setBucketNameSunassNotificacion(String bucketNameSunassNotificacion) {
        this.bucketNameSunassNotificacion = bucketNameSunassNotificacion;
    }

    public String getBucketNameAppInventario() {
        return bucketNameAppInventario;
    }

    public void setBucketNameAppInventario(String bucketNameAppInventario) {
        this.bucketNameAppInventario = bucketNameAppInventario;
    }
    
    public String getRutaCarpetaArchivosAdjuntos() {
        return rutaCarpetaArchivosAdjuntos;
    }

    public void setRutaCarpetaArchivosAdjuntos(String rutaCarpetaArchivosAdjuntos) {
        this.rutaCarpetaArchivosAdjuntos = rutaCarpetaArchivosAdjuntos;
    }

    public String getBucketNameVMA() {
        return bucketNameVMA;
    }

    public void setBucketNameVMA(String bucketNameVMA) {
        this.bucketNameVMA = bucketNameVMA;
    }

    public String getBucketNameEcoeficiencia() {
        return bucketNameEcoeficiencia;
    }

    public void setBucketNameEcoeficiencia(String bucketNameEcoeficiencia) {
        this.bucketNameEcoeficiencia = bucketNameEcoeficiencia;
    }

    public String getBucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos() {
        return bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos;
    }

    public void setBucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos(String bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos) {
        this.bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos = bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos;
    }
    
    // XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXxx
    
    
    @Override
    public String uploadFileTos3bucketOtass(MultipartFile multipartFile) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameOtass);
    }
    
    @Override
    public String uploadFileTos3bucketOtassIntervencionesIntervencion3(MultipartFile multipartFile) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameOtassIntervencionesIntervencion3);
    }
    
    @Override
    public String uploadFileTos3bucketOtassIntervencionesIntervencion3(MultipartFile multipartFile, String nombreArchivo) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameOtassIntervencionesIntervencion3, nombreArchivo);
    }
    
    @Override
    public String uploadFileTos3bucketOtassIntervencionesIntervencion3ArchivosExportados(MultipartFile multipartFile, String nombreArchivo) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameOtassIntervencionesIntervencion3ArchivosExportados, nombreArchivo);
    }
    
    @Override
    public String uploadFileTos3bucketOtassIntervencionesIntervencion4(MultipartFile multipartFile) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameOtassIntervencionesIntervencion4);
    }
    @Override
    public String uploadFileTos3bucketOtassIntervencionesIntervencion5(MultipartFile multipartFile) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameOtassIntervencionesIntervencion5);
    }
    
    @Override
    public String uploadFileTos3bucketOtassIntervencionesDocumentoSustento(MultipartFile multipartFile) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameOtassIntervencionesDocumentoSustento);
    }
    
    @Override
    public String uploadFileTos3bucketOtassIntervencionesDocumentoSustento(MultipartFile multipartFile, String nombreArchivo) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameOtassIntervencionesDocumentoSustento, nombreArchivo);
    }
    
    @Override
    public String uploadFileTos3bucketSunassNotificacion(MultipartFile multipartFile) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameSunassNotificacion);
    }
    
    @Override
    public String uploadFileTos3bucketAppInventario(MultipartFile multipartFile) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameAppInventario);
    }
    
    @Override
    public String uploadFileTos3bucketVMA(MultipartFile multipartFile) throws IOException {
        return uploadFileTos3bucket(multipartFile, this.bucketNameVMA);
    }
    
    @Override
    public String uploadFileTos3bucketEcoeficiencia(MultipartFile multipartFile) throws IOException {
        return uploadFileTos3bucket(multipartFile, this.bucketNameEcoeficiencia);
    }
    
    @Override
    public String uploadFileTos3bucket(MultipartFile multipartFile, String bucketName) throws IOException {
        File file = SisgecoUtil.convertMultiPartToFile(multipartFile, rutaCarpetaArchivosAdjuntos);
        String fileName = SisgecoUtil.getS3FileName(multipartFile);
        String fileUrl = endpointUrl + "/" + bucketName + "/" + fileName;
        s3Client.putObject(new PutObjectRequest(bucketName, fileName, file).withCannedAcl(CannedAccessControlList.PublicRead));
        file.delete();
        return fileUrl;
    }
    
    @Override
    public String uploadFileTos3bucket(MultipartFile multipartFile, String bucketName, String nombreArchivo) throws IOException {
        File file = SisgecoUtil.convertMultiPartToFile(multipartFile, rutaCarpetaArchivosAdjuntos);
        String fileName = SisgecoUtil.getS3FileName(nombreArchivo);
        String fileUrl = endpointUrl + "/" + bucketName + "/" + fileName;
        s3Client.putObject(new PutObjectRequest(bucketName, fileName, file).withCannedAcl(CannedAccessControlList.PublicRead));
        file.delete();
        return fileUrl;
    }

    @Override
    public void deleteFileFromS3Bucket(String fileUrl) {;
        AmazonS3URI as3uri = new AmazonS3URI(fileUrl);
        s3Client.deleteObject(new DeleteObjectRequest(as3uri.getBucket(), as3uri.getKey()));
    }
    
    @Override
    public byte[] downloadFileTos3bucket(String fileUrl) throws IOException{
        AmazonS3URI as3uri = new AmazonS3URI(fileUrl); 
        S3Object s3Object = s3Client.getObject(new GetObjectRequest(as3uri.getBucket(), as3uri.getKey()));
        InputStream is = s3Object.getObjectContent();
        byte[] archivo = IOUtils.toByteArray(is);
        return archivo;        
    }
        

    @Override
    public void deleteFileFromS3Bucket(String fileUrl, String nameBucket) {
        AmazonS3URI as3uri = new AmazonS3URI(fileUrl);
        s3Client.deleteObject(new DeleteObjectRequest(nameBucket, as3uri.getKey()));
    }

    @Override
    public String uploadFileTos3bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos(MultipartFile multipartFile, String nombreArchivo) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos, nombreArchivo);
    }    
}
