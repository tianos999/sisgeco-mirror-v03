/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.helper;

import java.sql.Time;
import java.text.ParseException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import jakarta.servlet.http.HttpServletRequest;
/**
 *
 * @author pablojesus
 */
public class Util_Request  {
    
    public static String getStringUpper(HttpServletRequest request, String name) {
        String stringParameter = request.getParameter(name);        
        return stringParameter==null||stringParameter.trim().isEmpty()||stringParameter.trim().equalsIgnoreCase("null")? null: stringParameter.trim().toUpperCase();        
    }
    
    public static String getString(HttpServletRequest request, String name){
        String stringParameter = request.getParameter(name);        
        return stringParameter==null||stringParameter.trim().isEmpty()||stringParameter.trim().equalsIgnoreCase("null")? null: stringParameter.trim();  
    }
    
     public static String getString(HttpServletRequest request, String name, String ifNull){
        String stringParameter = request.getParameter(name);        
        return stringParameter==null||stringParameter.trim().isEmpty()||stringParameter.trim().equalsIgnoreCase("null")? ifNull: stringParameter.trim();  
    }
    
    public static Integer getInt(HttpServletRequest request, String name){        
        String stringParameter = request.getParameter(name);  
        return stringParameter==null||stringParameter.trim().isEmpty()||stringParameter.trim().equalsIgnoreCase("null")? null: Integer.parseInt(stringParameter.trim(),10);  
    } 
    
    public static Double getDouble(HttpServletRequest request, String name){        
        String stringParameter = request.getParameter(name);  
        return stringParameter==null||stringParameter.trim().isEmpty()||stringParameter.trim().equalsIgnoreCase("null")? null: Double.parseDouble(stringParameter.trim());  
    } 
    
    public static Long getLong(HttpServletRequest request, String name){        
        String stringParameter = request.getParameter(name);  
        return stringParameter==null||stringParameter.trim().isEmpty()||stringParameter.trim().equalsIgnoreCase("null") ? null: Long.parseLong(stringParameter.trim());  
    } 
    
    public static Float getFloat(HttpServletRequest request, String name){        
        String stringParameter = request.getParameter(name);  
        return stringParameter==null||stringParameter.trim().isEmpty()||stringParameter.trim().equalsIgnoreCase("null")? null: Float.parseFloat(stringParameter.trim());  
    } 
    
    public static Date getDate(HttpServletRequest request, String name) throws ParseException{
        String stringParameter = request.getParameter(name);          
        return stringParameter==null || stringParameter.trim().isEmpty()||stringParameter.trim().equalsIgnoreCase("null")? null: Fecha.getDate(stringParameter.trim());
    }
    
    public static Boolean getBoolean(HttpServletRequest request, String name){
        String  stringParameter = request.getParameter(name);          
        return stringParameter==null || stringParameter.trim().isEmpty()||stringParameter.trim().equalsIgnoreCase("null")? null: Boolean.valueOf(stringParameter);
    }
    
    public static Time getHora(HttpServletRequest request, String name) throws ParseException {
        String stringParameter = request.getParameter(name);

        if (stringParameter == null || stringParameter.trim().isEmpty() || stringParameter.trim().equalsIgnoreCase("null")) {
            return null;
        } else {

            stringParameter = Fecha.cambiarFormato(stringParameter, "hh:mm a", "HH:mm");
            LocalTime localTime = LocalTime.parse(stringParameter, DateTimeFormatter.ofPattern("HH:mm"));
            return Time.valueOf(localTime);
        }
    }
}
