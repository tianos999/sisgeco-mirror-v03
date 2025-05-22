/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 *
 * @author LuisGabriel
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResponseQRVisa {

    public static final int EXITO = 0;
    
    private String statusCode;
    private String idProcess;
    private String description;
    private String status;
    private String merchant;
    private String fileResponse;
    private String nameFlile;
    private String nameFile;
    private String nameFileProcess;
    private String nameFileOuputS3;

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getIdProcess() {
        return idProcess;
    }

    public void setIdProcess(String idProcess) {
        this.idProcess = idProcess;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMerchant() {
        return merchant;
    }

    public void setMerchant(String merchant) {
        this.merchant = merchant;
    }

    public String getFileResponse() {
        return fileResponse;
    }

    public void setFileResponse(String fileResponse) {
        this.fileResponse = fileResponse;
    }

    public String getNameFlile() {
        return nameFlile;
    }

    public void setNameFlile(String nameFlile) {
        this.nameFlile = nameFlile;
    }

    public String getNameFile() {
        return nameFile;
    }

    public void setNameFile(String nameFile) {
        this.nameFile = nameFile;
    }

    public String getNameFileProcess() {
        return nameFileProcess;
    }

    public void setNameFileProcess(String nameFileProcess) {
        this.nameFileProcess = nameFileProcess;
    }

    public String getNameFileOuputS3() {
        return nameFileOuputS3;
    }

    public void setNameFileOuputS3(String nameFileOuputS3) {
        this.nameFileOuputS3 = nameFileOuputS3;
    }
}
