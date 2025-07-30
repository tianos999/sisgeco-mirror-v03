<%-- 
    Document   : mac_plantillaCartaUsuario
    Created on : 25/06/2014, 08:49:58 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<table class="w90">
    <thead>
        <tr>
            <th class="w20"></th>
            <th class="w5"></th>
            <th class="w75"></th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td class="logo" align="center">
                <img src="<%= request.getContextPath()%>/resources/imagenes/logoeps.png" width="64" height="48"/><br/>
                RUC: 20102762925
            </td>
            <td colspan="2" class="marg5"><label id="lblCabeceraCartaRemiPCU_Mac" class="lblBold" style="text-decoration: underline"></label></td>
        </tr>
        <tr>
            <td colspan="3">
                <label>${usuarioDescDistrito} - PER&Uacute;</label>
            </td>
        </tr>
        <tr>
            <td class="tdIzq"><label class="lblBold">SE&Ntilde;OR</label></td>
            <td></td>
            <td>
                <label id="txtNomPdteTrassCartaRemiPCU_Mac" class="textUpper"></label>
            </td>
        </tr>
        <tr>
            <td class="tdIzq"><label class="lblBold">DIRECCI&Oacute;N</label></td>
            <td></td>
            <td>
                <label id="txtDireccionPerdioCartaRemiPCU_Mac" class="textUpper"></label>
            </td>
        </tr>
        <tr>
            <td class="tdIzq"><label class="lblBold">ASUNTO</label></td>
            <td></td>
            <td>
                <label id="lblAsuntoCartaPCU_Mac" class="textUpper"></label>
            </td>
        </tr>        
        <tr>
            <td class="tdIzq"><label class="lblBold">REFERENCIA</label></td>
            <td></td>
            <td>
                <label id="lblReferenciaCartaPCU_Mac" class="textUpper"></label>
            </td>
        </tr>
        <tr >
            <td class="tdIzq tdTop" style="padding-top: 20px" colspan="3"><label ><b>CUERPO DE LA CARTA</b> (Este texto es editable)</label></td>            
        </tr>
        <tr>
            <td colspan="3">
                <div id="divCuerpoCartaPCU_Mac" contenteditable="true" class="w90" style="border-width: 1px; border-style: solid; line-height: 1.3; font-size: 8pt; height: 300px; text-align : justify; padding: 30px 30px 30px 30px;"></div>
            </td>
        </tr>
    </tbody>
</table>