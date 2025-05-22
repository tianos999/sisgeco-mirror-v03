/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

/**
 *
 * @author aandres
 */
public class ExceptionFactElectronica extends RuntimeException {

    /**
     * Creates a new instance of <code>ExceptionComercial</code> without detail message.
     */
    private String clave;
    
    public ExceptionFactElectronica() {
    }
    /**
     * Constructs an instance of <code>ExceptionComercial</code> with the specified detail message.
     * @param msg the detail message.
     */
    public ExceptionFactElectronica(String msg) {
        super(msg);
    }
    
    public ExceptionFactElectronica(String msg, String clave){    
        super(msg);
        this.clave=clave;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }
    
    @Override
    public String toString() {
        String message = getMessage();
        return message==null? "":message;
    }
}

