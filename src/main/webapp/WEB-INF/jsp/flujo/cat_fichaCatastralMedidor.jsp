<%@taglib prefix="sql" uri="http://java.sun.com/jsp/jstl/sql"%>
<%-- 
    Document   : cat_fichaCatastralMedidor
    Created on : 30/11/2017, 09:11:51 AM
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="toMedidor" value="${datosFicha.toMedidor}"/>
<c:set var="numSuministro" value="${numInscripcion}"/>
<!DOCTYPE html>
<div align="center" >
    <div align="left"><strong>DATOS DEL MEDIDOR</strong><c:if test="${toMedidor eq null and numSuministro ne null}"><span class="lbinfoCursivo"> (Suministro no tiene Medidor)</span></c:if></div><hr/>
        <table class="w100" cellspacing="3"> 
            <thead>
                <tr>
                    <th width="20%"></th><th width="30%"></th><th width="20%"></th><th width="30%"></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td colspan="4">
                        <input type="checkbox" id="chckTieneMedidorRFCM_Cat" name="chckTieneMedidorRFCM_Cat" <c:if test="${toMedidor ne null}">checked</c:if> />
                        <label for="chckTieneMedidorRFCM_Cat">TIENE MEDIDOR</label>
                    </td>
                </tr>
                <tr>
                    <td><label for="txtNumMedidorRFCM_Cat">(*)N&Uacute;MERO MEDIDOR</label></td>
                    <td>
                    <input type="text" id="txtNumMedidorRFCM_Cat" name="txtNumMedidorRFCM_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="20" class="w40 textUpper compMedidorRFCM_Cat" value="${toMedidor.idMedidor}"/>
                    <input type="checkbox" id="chckNumMedidorIlegibleRFCM_Cat" name="chckNumMedidorIlegibleRFCM_Cat" class="compMedidorRFCM_Cat" />
                    <label for="chckNumMedidorIlegibleRFCM_Cat" class="compMedidorRFCM_Cat" >ILEGIBLE</label>
                    </td> 
                <td><label for="txtNumMedidorRFCM_Cat">(*)LECTURA</label></td>
                <td>
                    <input type="text" id="txtLecturaMedidorRFCM_Cat" name="txtLecturaMedidorRFCM_Cat" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="20" class="w30 textUpper compMedidorRFCM_Cat" value=""/>
                    <input type="checkbox" id="chckLecturaIlegibleRFCM_Cat" name="chckLecturaIlegibleRFCM_Cat" class="compMedidorRFCM_Cat"/>
                    <label for="chckLecturaIlegibleRFCM_Cat" class="compMedidorRFCM_Cat" >ILEGIBLE</label>
                </td> 
            </tr>
            <tr>
                <td><label for="txtIdDiametroMedidorRFCM_Cat">(*)DI&Aacute;METRO MEDIDOR</label></td>
                <td>
                    <input type="text" id="txtIdDiametroMedidorRFCM_Cat" name="txtIdDiametroMedidorRFCM_Cat" class="w15 tdCent textUpper compMedidorRFCM_Cat" value="${toMedidor.idDiametroMedidorT}"/>
                    <input type="text" id="txtDescDiametroMedidorRFCM_Cat" name="txtDescDiametroMedidorRFCM_Cat" readonly class="w65"/>
                </td>
                <td><label for="txtIdSeguridadMedidorRFCM_Cat">(*)SEGURIDAD MEDIDOR</label></td>
                <td>
                    <input type="text" id="txtIdSeguridadMedidorRFCM_Cat" name="txtIdSeguridadMedidorRFCM_Cat" class="w15 tdCent textUpper compMedidorRFCM_Cat" value="${toMedidor.idSeguridadMedidorT}"/>
                    <input type="text" id="txtDescSeguridadMedidorRFCM_Cat" name="txtDescSeguridadMedidorRFCM_Cat" readonly class="w65"/>
                </td>                
            </tr>
            <tr>
                <td><label for="txtIdEstadoMedidorRFCM_Cat">(*)ESTADO MEDIDOR</label></td>
                <td>
                    <input type="text" id="txtIdEstadoMedidorRFCM_Cat" name="txtIdEstadoMedidorRFCM_Cat" class="w15 tdCent textUpper compMedidorRFCM_Cat" value="${toMedidor.idEstadoMedidorT}"/>
                    <input type="text" id="txtDescEstadoMedidorRFCM_Cat" name="txtDescEstadoMedidorRFCM_Cat" readonly class="w65"/>
                </td>                
                <td><label for="txtIdPosicionMedidorRFCM_Cat">(*)POSICI&Oacute;N MEDIDOR</label></td>
                <td>
                    <input type="text" id="txtIdPosicionMedidorRFCM_Cat" name="txtIdPosicionMedidorRFCM_Cat" class="w15 tdCent textUpper compMedidorRFCM_Cat" value="${toMedidor.idPosicionMedidorT}"/>
                    <input type="text" id="txtDescPosicionMedidorRFCM_Cat" name="txtDescPosicionMedidorRFCM_Cat" readonly class="w65"/>
                </td>
            </tr>
            <tr>
                <td><label for="txtIdLlavesPasoMedidorRFCM_Cat">(*)LLAVES DE PASO</label></td>
                <td>
                    <input type="text" id="txtIdLlavesPasoMedidorRFCM_Cat" name="txtIdLlavesPasoMedidorRFCM_Cat" class="w15 tdCent textUpper compMedidorRFCM_Cat" value="${toMedidor.idLlavesPasoT}"/>
                    <input type="text" id="txtDescLlavesPasoMedidorRFCM_Cat" name="txtDescLlavesPasoMedidorRFCM_Cat" readonly class="w65"/>
                </td>
                <td><label for="txtIdMarcaMedidorRFCM_Cat">(*)MARCA MEDIDOR</label></td>
                <td>
                    <input type="text" id="txtIdMarcaMedidorRFCM_Cat" name="txtIdMarcaMedidorRFCM_Cat" class="w15 tdCent textUpper compMedidorRFCM_Cat" value="${toMedidor.idMarcaMedidor}"/>
                    <input type="text" id="txtDescMarcaMedidorRFCM_Cat" name="txtDescMarcaMedidorRFCM_Cat" readonly class="w65"/>
                </td>                
            </tr>
        </tbody>
    </table>
</div>