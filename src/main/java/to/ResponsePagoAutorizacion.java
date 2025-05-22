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
public class ResponsePagoAutorizacion {

    private JSONObject header;
    private String errorCode;
    private String errorMessage;
    private JSONObject data;
    private JSONObject fulfillment;
    private JSONObject order;
    private JSONObject dataMap;

    public JSONObject getHeader() {
        return header;
    }

    public void setHeader(JSONObject header) {
        this.header = header;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public JSONObject getData() {
        return data;
    }

    public void setData(JSONObject data) {
        this.data = data;
    }

    public JSONObject getFulfillment() {
        return fulfillment;
    }

    public void setFulfillment(JSONObject fulfillment) {
        this.fulfillment = fulfillment;
    }

    public JSONObject getOrder() {
        return order;
    }

    public void setOrder(JSONObject order) {
        this.order = order;
    }

    public JSONObject getDataMap() {
        return dataMap;
    }

    public void setDataMap(JSONObject dataMap) {
        this.dataMap = dataMap;
    }

    @Override
    public String toString() {
        return "ResponsePagoAutorizacion{" + "header=" + header + ", errorCode=" + errorCode + ", errorMessage=" + errorMessage + ", data=" + data + ", fulfillment=" + fulfillment + ", order=" + order + ", dataMap=" + dataMap + '}';
    }

}
