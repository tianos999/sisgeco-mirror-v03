<%-- 
    Document   : mac_registrarRecursoApelacionOficioRemision
    Created on : Feb 12, 2014, 12:28:22 PM
    Author     : christian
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
            <td colspan="3" class="marg5"><label id="lblCabeceraOficRemiRRA_Mac" class="lblBold" style="text-decoration: underline"></label></td>
        </tr>
        <tr>
            <td colspan="3">
                <input type="text" id="txtProfPdteTrassOficRemiRRA_Mac" class="txtLabel2" disabled /><br/>
                <input type="text" id="txtNomPdteTrassOficRemiRRA_Mac" class="txtLabel2 lblBold f10" disabled /><br/>
                <input type="text" id="txtEsEncPdteTrassOficRemiRRA_Mac" class="txtLabel2 textSinUpper" disabled/><br/>
                <input type="text" id="txtDireccionSunassOficRemiRRA_Mac" class="txtLabel2 textSinUpper" disabled/><br/>
                <label style="text-decoration: underline">LIMA.-</label>
            </td>
        </tr>
        <tr>
            <td class="tdDer tdTop" style="padding-top: 10px"><label class="lblBold">ASUNTO</label></td>
            <td></td>
            <td style="padding-top: 10px">
                <label id="lblAsuntoOficioRRA_Mac"></label>
            </td>
        </tr>        
        <tr>
            <td class="tdDer"><label class="lblBold">REFERENCIA</label></td>
            <td></td>
            <td>
                <label id="lblReferenciaOficioRRA_Mac" class="textUpper"></label>
            </td>
        </tr>
        <tr >
            <td class="tdIzq tdTop" style="padding-top: 20px" colspan="3"><label ><b>CUERPO DEL OFICIO</b> (Este texto es editable)</label></td>            
        </tr>
        <tr>
            <td colspan="3">
<!--                <textarea id="txtCuerpoOficioRRA_Mac" class="w100" style="line-height: 1.3;font-size: 8pt;height: 300px"></textarea>-->
                <br/>
                <div id="txtCuerpoOficioRRA_Mac" class="w95 campoEditable" contenteditable="true" 
                     style="height: 300px; border: 1px solid #556e84; line-height: 1.5; font-size: 8pt; text-align: justify; padding: 15px; overflow-y: scroll"></div>
            </td>
        </tr>
    </tbody>
</table>
