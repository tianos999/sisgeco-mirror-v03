<%-- 
    Document   : cat_fichaCatastralVMA
    Created on : 28/10/2018, 05:08:44 PM
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<div align="center" >
    <div align="left"><strong>DATOS RELACIONADOS A VMA (VALORES M&Aacute;XIMOS ADMISIBLES)</strong></div><hr/>
    <table class="w100" cellspacing="3"> 
        <thead>
            <tr>
                <th width="10%"></th><th width="10%"></th><th width="20%"></th><th width="30%"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                 <td colspan="2" align="left">
                    <input type="checkbox" id="chckFlagPoseeTrampaGrasaRFCVMA_Cat" name="chckFlagPoseeTrampaGrasaRFCVMA_Cat" />
                    <label for="chckFlagPoseeTrampaGrasaRFCVMA_Cat">POSEE TRAMPA DE GRASA</label>
                </td> 
                <td><label for="txtIdLocalTrampaGrasaRFCVMA_Cat">LOCAL. TRAMPA GRASA</label></td>
                <td>
                    <input type="text" id="txtIdLocalTrampaGrasaRFCVMA_Cat" name="txtIdLocalTrampaGrasaRFCVMA_Cat" class="w10 tdCent textUpper" value=""/>
                    <input type="text" id="txtDescLocalTrampaGrasaRFCVMA_Cat" name="txtDescLocalTrampaGrasaRFCVMA_Cat" readonly class="w45"/>
                </td>
                 
            </tr>
            <tr>
                 <td colspan="2" align="left">
                    <input type="checkbox" id="chckFlagPuntoMuestreoRFCVMA_Cat" name="chckFlagPuntoMuestreoRFCVMA_Cat" />
                    <label for="chckFlagPuntoMuestreoRFCVMA_Cat">PUNTO DE MUESTREO</label>
                </td> 
                <td><label for="txtIdLocalPuntoMuestreoRFCVMA_Cat">LOCAL. PUNTO MUESTREO</label></td>
                <td>
                    <input type="text" id="txtIdLocalPuntoMuestreoRFCVMA_Cat" name="txtIdLocalPuntoMuestreoRFCVMA_Cat" class="w10 tdCent textUpper" value=""/>
                    <input type="text" id="txtDescLocalPuntoMuestreoRFCVMA_Cat" name="txtDescLocalPuntoMuestreoRFCVMA_Cat" readonly class="w45"/>
                </td>
                 
            </tr>
            <tr>
                <td><label for="txtIdDiametroCDRFCM_Cat">CIIU</label></td>
                <td colspan="3">
                    <input type="text" id="txtIdCiiuRFCVMA_Cat" name="txtIdCiiuRFCVMA_Cat" class="w10 tdCent textUpper" value=""/>
                    <input type="text" id="txtDescCiiuRFCVMA_Cat" name="txtDescCiiuRFCVMA_Cat" readonly class="w80"/>
                </td>                       
            </tr>
            <tr>
                <td><label for="txtPrincipalesActividadesPredioRFCVMA_Cat">PRINCIPALES ACTIVIDADES QUE DESARROLLA EL PREDIO:</label></td>
                <td colspan="3">
                    <textarea cols="0" rows="2" id="txtPrincipalesActividadesPredioRFCVMA_Cat" name="txtPrincipalesActividadesPredioRFCVMA_Cat" onkeypress="return permite(event, 'num_car')" class="w90 textUpper" value=""></textarea>
                </td>                       
            </tr>
            <tr>
                <td><label for="txtRazonSocialRFCVMA_Cat">RAZ&Oacute;N SOCIAL</label></td>
                <td colspan="3">
                    <input type="text" id="txtRazonSocialRFCVMA_Cat" name="txtRazonSocialRFCVMA_Cat" class="w90 textUpper" value=""/>
                </td>                       
            </tr>
            
        </tbody>
    </table>
</div>