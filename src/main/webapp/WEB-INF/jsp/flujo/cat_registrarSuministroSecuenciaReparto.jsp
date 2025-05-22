<%-- 
    Document   : cat_registrarSuministroSecuenciaReparto
    Created on : 04/01/2013, 04:11:33 PM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div  id="mensajeRSSR_Cat" class="lbinfo">
    <c:if test="${listaRutasReparto eq '[]' or listaRutasReparto eq null}">
        NO EXISTEN RUTAS DE REPARTO EN EL SECTOR DEL NUEVO SUMINISTRO, REGISTRE NUEVAS RUTAS Y ACTUALICE LA LISTA
    </c:if>
    <c:if test="${listaRutasReparto ne '[]' and listaRutasReparto ne null}">
        ELIJA LA RUTA DE REPARTO E INGRESE LA SECUENCIA CORRESPONDIENTE
    </c:if>
</div>
<br/>
<table class="w100">
    <thead>
        <tr>
            <th class="w65"></th>
            <th class="w35"></th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td class="tdTop">
                <form id="formRSSR_Cat" action="#" class="">
                    <table class="w80 der">
                        <thead>
                            <tr>
                                <th class="w40"></th>    
                                <th class="w60"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td colspan="2" class="tdIzq">
                                    <input type="checkbox" id="chkSecuenciarAutomaticoRSSR_Cat" name="chkSecuenciarAutomaticoRSSR_Cat" ><label for="chkSecuenciarAutomaticoRSSR_Cat">SECUENCIAR AUTOM&Aacute;TICO</label>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)RUTA DE REPARTO</td>
                                <td>
                                    <input type="text" id="txtRutaRepartoRSSR_Cat" name="txtRutaReparto_RSSR_Cat" maxlength="10" size="5"  class="tdCent datosRutaRReparto_cat"  />
                                    <input type="text" id="txtDescRutaRepartoRSSR_Cat" name="txtNumSecuenciaRSSR_Cat" maxlength="10" size="16" readonly="true" />
                                    <button type="button" id="btnVerSecuenciaRSSR_Cat" class="datosRutaRReparto_cat">&nbsp;</button>
                                </td>
                            </tr>
                            <tr class="filaSecuenciaRSSR_Cat">
                                <td >(*)SECUENCIA DE REPARTO</td>
                                <td >
                                    <input type="text" id="txtNumSecuenciaRSSR_Cat" name="txtNumSecuenciaRSSR_Cat" maxlength="9" size="24"  class="tdCent datosRutaRReparto_cat"  onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                </td>
                            </tr>
                            <tr>
                                <td >OBSERVACI&Oacute;N</td>
                                <td ><textarea id="txtObvsRSSR_Cat" name="txtObvsRSSR_Cat" class="textUpper tdIzq datosRutaRReparto_cat" rows="1" maxlength="30"  cols="21"/></td>
                            </tr>
                        </tbody>
                    </table>
                </form>
            </td>
            <td class="tdTop">
                <table id="listSecuenciasRSSR_Cat"></table>
                <div id="plistSecuenciasRSSR_Cat"></div>
            </td>
        </tr>
    </tbody>
</table> 