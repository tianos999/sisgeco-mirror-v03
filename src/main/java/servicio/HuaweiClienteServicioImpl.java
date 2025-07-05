
package servicio;

import com.obs.services.ObsClient;
import com.obs.services.model.AccessControlList;
import com.obs.services.model.ObsObject;
import com.obs.services.model.PutObjectRequest;
import com.obs.services.model.PutObjectResult;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import jakarta.annotation.PostConstruct;
import org.apache.commons.io.IOUtils;
import org.springframework.web.multipart.MultipartFile;
import servicio.SisgecoUtil;

//@Service
public class HuaweiClienteServicioImpl implements HuaweiClienteServicio {

    // private AmazonS3 s3Client;
    private ObsClient obsClient;

<<<<<<< HEAD
//    @Value("${obs.endpoint-url}") //Anotación no valida para spring 3.0.5
=======
//    @Value("${amazon.endpoint-url}") //Anotacion no valida para spring 3.0.5
>>>>>>> dde6926ff983b63ca385ef7832f1fe2a576a1c77
    private String endpointUrl;    
//    @Value("${obs.access-key}")
    private String accessKey;
//    @Value("${obs.secret-key}")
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
    private static final String subdominioHuaweiObs = ".obs.la-south-2.myhuaweicloud.com/";

    @PostConstruct
    private void initHuawei() {
        System.out.println("======= HUAWEI OBS =======");
//        System.out.println("endpointUrl_: " + this.endpointUrl); System.out.println("Access Key_: " + this.accessKey); System.out.println("Secret Key_: " + this.secretKey);        
        this.obsClient = new ObsClient(this.accessKey, this.secretKey, this.endpointUrl);
    }        
           
    public ObsClient getObsClient() {
        return obsClient;
    }

    public void setObsClient(ObsClient obsClient) {
        this.obsClient = obsClient;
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
        String bucketNameObs = bucketName.substring(0, bucketName.indexOf("/"));
        String objectFolder = bucketName.substring(bucketName.indexOf("/") + 1 , bucketName.length());
        String objectKey = objectFolder + "/" + fileName;
        String fileUrl = "https://"+ bucketNameObs + subdominioHuaweiObs + objectKey;
        PutObjectRequest request = new PutObjectRequest(bucketNameObs, objectKey, file);
        request.setAcl(AccessControlList.REST_CANNED_PUBLIC_READ);
        PutObjectResult result = obsClient.putObject(request);        
        file.delete();
        return fileUrl;
    }
    
    @Override
    public String uploadFileTos3bucket(MultipartFile multipartFile, String bucketName, String nombreArchivo) throws IOException {
        File file = SisgecoUtil.convertMultiPartToFile(multipartFile, rutaCarpetaArchivosAdjuntos);
        String fileName = SisgecoUtil.getS3FileName(nombreArchivo);        
        String bucketKey = bucketName.substring(0, bucketName.indexOf("/"));
        String objectFolder = bucketName.substring(bucketName.indexOf("/") + 1 , bucketName.length());
        String objectKey = objectFolder + "/" + fileName;
        String fileUrl = "https://"+ bucketKey + subdominioHuaweiObs + objectKey;        
        PutObjectRequest request = new PutObjectRequest(bucketKey, objectKey, file);
        request.setAcl(AccessControlList.REST_CANNED_PUBLIC_READ);
        PutObjectResult result = obsClient.putObject(request);              
        file.delete();        
        return fileUrl;
    }

    @Override
    public void deleteFileFromS3Bucket(String fileUrl) {;
//        AmazonS3URI as3uri = new AmazonS3URI(fileUrl);
//        s3Client.deleteObject(new DeleteObjectRequest(as3uri.getBucket(), as3uri.getKey()));
        obsClient.deleteObject("bucketname", "objectname"); // falta configurar
    }
    
    @Override
    public byte[] downloadFileTos3bucket(String fileUrl) throws IOException{
        String fileUrlOBS = convertirUrlS3ToOBS(fileUrl);
        String fileUrlOBSSinHttp = fileUrlOBS.replace("https://", "");        
        String bucketNameObs = fileUrlOBSSinHttp.substring(0, fileUrlOBSSinHttp.indexOf(subdominioHuaweiObs));           
        String objectKey = fileUrlOBSSinHttp.substring(fileUrlOBSSinHttp.indexOf("/") + 1 , fileUrlOBSSinHttp.length());        
        System.out.println("bucketNameObs: " + bucketNameObs);
        System.out.println("objectKey: " + objectKey);
        ObsObject obsObject = obsClient.getObject(bucketNameObs, objectKey);  
        InputStream is = obsObject.getObjectContent();
        byte[] archivo = IOUtils.toByteArray(is);
        return archivo;        
    }        

    @Override
    public void deleteFileFromS3Bucket(String fileUrl, String nameBucket) {
//        AmazonS3URI as3uri = new AmazonS3URI(fileUrl);
//        s3Client.deleteObject(new DeleteObjectRequest(nameBucket, as3uri.getKey()));
        // FALTA CONFIGURAR
    }

    @Override
    public String uploadFileTos3bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos(MultipartFile multipartFile, String nombreArchivo) throws IOException {
        return uploadFileTos3bucket(multipartFile, bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos, nombreArchivo);
    }
    
    public static String convertirUrlS3ToOBS(String fileUrl){
        String fileUrlOBS = fileUrl;
        if(fileUrl.contains("amazonaws.com")){
            String fileUrlSinHttp = fileUrl.replace("https://", "");
            String fileUrl3SinHttpSinAmazon = fileUrlSinHttp.substring(fileUrlSinHttp.indexOf("/") + 1 , fileUrlSinHttp.length());
            String https = "https://";             
            String bucketNameObs = fileUrl3SinHttpSinAmazon.substring(0, fileUrl3SinHttpSinAmazon.indexOf("/"));
            String objectKey = fileUrl3SinHttpSinAmazon.substring(fileUrl3SinHttpSinAmazon.indexOf("/") + 1 , fileUrl3SinHttpSinAmazon.length());
            fileUrlOBS = https + bucketNameObs + subdominioHuaweiObs + objectKey;            
        }
        return fileUrlOBS;
    }
    
}
