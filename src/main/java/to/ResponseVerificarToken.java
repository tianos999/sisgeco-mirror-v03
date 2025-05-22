/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import net.sf.json.JSONObject;

/**
 *
 * @author Luis Gabriel
 */
public class ResponseVerificarToken {

    private String responseCode;
    private String responseMessage;
    private JSONObject card;
    private JSONObject vault;

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public JSONObject getCard() {
        return card;
    }

    public void setCard(JSONObject card) {
        this.card = card;
    }

    public JSONObject getVault() {
        return vault;
    }

    public void setVault(JSONObject vault) {
        this.vault = vault;
    }

   

    @Override
    public String toString() {
        return "ResponseVerificarToken{" + "responseCode=" + responseCode + ", responseMessage=" + responseMessage + ", card=" + card + ", vault=" + vault + '}';
    }

}
