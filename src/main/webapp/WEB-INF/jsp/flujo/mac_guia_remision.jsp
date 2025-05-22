<%-- 
    Document   : mac_guia_remision
    Created on : 06/02/2014, 11:22:40 AM
    Author     : edwinrogger
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<center>
    <br/>
    <table class="w100" cellspacing="3">
        <caption> <div align="center"><b> GU&Iacute;A DE REMISI&Oacute;N REMITENTE N&deg; <label id="lblNGuiaRemision"></label> </b></div><hr></caption>
        <thead>
            <tr>
                <th class="w15"></th>
                <th class="w35"></th>
                <th class="w15"></th>
                <th class="w35"></th>
            </tr>
        </thead>
        <tbody>
            <tr><td><label>Destinatario</label></td>
                <td colspan="3"><input size="50" id="txtDestinatarioGuiaRemision" name="txtDestinatarioGuiaRemision" class="txtLabel" disabled /></td>                
            </tr>
            <tr>
                <td ><label id="lblRucGuiaRemision">DNI</label></td>
                <td ><input size="15" id="txtRucGuiaRemision"  name="txtRucGuiaRemision" class="txtLabel" disabled /></td>
                <td ><label>(*) Inicio Tr&aacute;mite</label></td>
                <td ><input type="text" size="17" class="tdCent" id="txtFechaGuiaRemision_MAC" name="txtFechaGuiaRemision_MAC" placeholder="dd/mm/yyy"/></td>
            </tr>
            <tr>
                <td colspan="2"><label for="txtDescPuntoPartidaGuiaRemision">(*) Punto de Partida</label></td>
                <td colspan="2"><label for="txtPuntoLlegadaGuiaRemision">(*) Punto de Llegada</label></td>                
            </tr>
            <tr>                
                <td colspan="2"><input type="text" id="txtDescPuntoPartidaGuiaRemision" class="w95 textUpper"/></td>
                <td colspan="2"><input  type="text" size="68" id="txtPuntoLlegadaGuiaRemision" name="txtPuntoLlegadaGuiaRemision" class="textUpper w95"/></td>                
            </tr>
            <tr>
                <td class="tdTop">Motivo Traslado</td>
                <td class="tdTop">
                    <input type="text" id="txtIdMotivoTraslado" name="txtIdMotivoTraslado" size="4" class="tdCent"/>
                    <input type="text" id="txtDescMotivoTraslado" name="txtDescMotivoTraslado" readonly size="23"/>                
                </td>
                <td class="tdTop">
                    <input type="checkbox" id="chkOtroMotivoGuiaRemision" name="chkOtroMotivoGuiaRemision" /> <label for="chkOtroMotivoGuiaRemision">Otro Motivo</label>&ensp;&ensp;
                </td>
                <td class="tdTop" rowspan="3">
                    <textarea id="taOtroMotivoGuiaRemision" name="taOtroMotivoGuiaRemision" rows="2" cols="35" disabled="disabled" ></textarea>
                </td>
            </tr>
            <tr>
                <td colspan="2">
                    <fieldset>
                        <legend>DATOS DEL BIEN TRANSPORTADO</legend>
                        <div class="tdCent">
                            <input type="checkbox" id="chkAguaGuiaRemision" checked="checked" disabled="disabled" /><label for="chkAguaGuiaRemision"><strong>AGUA</strong></label>
                            &ensp;&ensp;Cantidad <input type="text" size="6" id="txtCantidadBienTransportadoGuiaRemision" name="txtCantidadBienTransportadoGuiaRemision" readonly class="tdCent bold" />
                            &ensp;Unidad Medida m<sup>3</sup>
                        </div>
                    </fieldset>
                </td>
            </tr>
            <tr>
                <td colspan="2">
                    <fieldset>
                        <legend>DATOS DEL TRANSPORTISTA</legend>
                        <table>
                            <tr>
                                <td><label for="txtRucTransportistaGuiaRemision">DNI</label></td>
                                <td><input type="text" size="14" maxlength="8" id="txtRucTransportistaGuiaRemision" name="txtRucTransportistaGuiaRemision" onkeydown="return permiteOnkeyDown(event, 'num')"/></td>
                            </tr>
                            <tr>
                                <td><label for="txtNombresTransportistaGuiaRemision">Nombre</label></td>
                                <td><input type="text" class="textUpper" size="40" id="txtNombresTransportistaGuiaRemision" name="txtNombresTransportistaGuiaRemision" /></td>
                            </tr>
                        </table>
                    </fieldset>
                </td>
                <td colspan="2">
                    <fieldset>
                        <legend>DATOS DE LA UNIDAD DE TRANSPORTE Y CONDUCTOR</legend>
                        <table>
                            <tr>
                                <td><label for="txtMarcaPlacaTransporte">Placa</label></td>
                                <td><input type="text" class="textUpper" size="25" id="txtMarcaPlacaTransporte" name="txtMarcaPlacaTransporte" readonly maxlength="15"/></td>
                            </tr>                                                            
                            <tr>
                                <td><label for="txtLicenciaTransporte">Licencia Conducir</label></td>
                                <td><input type="text" size="25" class="textUpper" id="txtLicenciaTransporte" name="txtLicenciaTransporte" maxlength="15"/></td>
                            </tr> 
                        </table>
                    </fieldset>
                </td>
            </tr>
        </tbody>
    </table>
</center>
