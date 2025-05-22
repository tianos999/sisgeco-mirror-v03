<%-- 
    Document   : mac_ingresoSolicitudServicioComplemetarioConCosto
    Created on : 18/12/2019, 12:26:57 PM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div class="tdCent w100">
    <table class="w100">
        <thead>
            <tr>
                <th class="w25"></th>  
                <th class="w75"></th>  
            </tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">
                    (*)MOTIVO DE RECUPERO
                </td>
                <td class="tdIzq">
                    <input id="txtIdMotivoRecuperoISSCC_Mac"  maxlength="6" size="6" class="tdCent textUpper"/>
                    <input id="txtDescMotivoRecuperoISSCC_Mac" maxlength="6" size="25" readonly="" disabled=""/>                      
                </td>
            </tr> 
            <tr>
                <td class="tdIzq">
                    (*)CATEGOR&Iacute;A
                </td>
                <td class="tdIzq">
                    <input id="txtIdCategoriaRecuISSCC_Mac"  maxlength="6" size="6" class="tdCent textUpper"/>
                    <input id="txtDescCategoriaISSCC_Mac" maxlength="6" size="25" readonly="" disabled=""/>                            
                </td>
            </tr>
            <tr>
                <td class="tdIzq">
                    (*)VOLUMEN
                </td>
                <td class="tdIzq">
                    <input id="txtVolCatRecuISSCC_Mac" maxlength="10" size="10" class="tdDer"/>                         
                </td>
            </tr>           
            <tr>
                <td class="tdIzq">
                    (*)IMPORTE
                </td>
                <td class="tdIzq">
                    <input id="txtImporteCatRecuISSCC_Mac" maxlength="10" size="10" class="tdDer"/>                         
                </td>
            </tr>           
            <tr>
                <td class="tdIzq">
                    (*)CANTIDAD MESES
                </td>
                <td class="tdIzq">
                    <input id="txtCantMesesCatRecuISSCC_Mac" maxlength="10" size="10" class="tdDer"/>                         
                </td>
            </tr>           
        </tbody>
    </table>
</div>