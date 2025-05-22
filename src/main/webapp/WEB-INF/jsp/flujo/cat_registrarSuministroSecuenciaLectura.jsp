<%-- 
    Document   : cat_registrarSuministroSecuenciaLectura
    Created on : 04/01/2013, 04:11:21 PM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div  id="mensajeRSSL_Cat" class="lbinfo">
    <c:if test="${listaRutasLectura eq '[]' or listaRutasLectura eq null}">
        NO EXISTEN RUTAS DE LECTURA EN EL SECTOR DEL NUEVO SUMINISTRO, REGISTRE NUEVAS RUTAS Y ACTUALICE LA LISTA
    </c:if>
    <c:if test="${listaRutasLectura ne '[]' and listaRutasLectura ne null}">
        ELIJA LA RUTA DE LECTURA E INGRESE LA SECUENCIA CORRESPONDIENTE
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
                <form id="formRSSL_Cat" action="#" class="">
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
                                    <input type="checkbox" id="chkSecuenciarAutomaticoRSSL_Cat" name="chkSecuenciarAutomaticoRSSL_Cat" ><label for="chkSecuenciarAutomaticoRSSL_Cat">SECUENCIAR AUTOM&Aacute;TICO</label>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)RUTA DE LECTURA</td>
                                <td>
                                    <input type="text" id="txtRutaLecturaRSSL_Cat" name="txtRutaLectura_RSSL_Cat" maxlength="10" size="5"  class="tdCent datosRutaRLectura_cat"  />
                                    <input type="text" id="txtDescRutaLecturaRSSL_Cat" name="txtNumSecuenciaRSSL_Cat" maxlength="10" size="16" readonly="true" />
                                    <button type="button" id="btnVerSecuenciaRSSL_Cat" class="datosRutaRLectura_cat">&nbsp;</button>
                                </td>
                            </tr>
                            <tr class="filaSecuenciaRSSL_Cat">
                                <td >(*)SECUENCIA DE LECTURA</td>
                                <td >
                                    <input type="text" id="txtNumSecuenciaRSSL_Cat" name="txtNumSecuenciaRSSL_Cat" maxlength="9" size="24"  class="tdCent datosRutaRLectura_cat"  onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                </td>
                            </tr>
                            <tr>
                                <td >OBSERVACI&Oacute;N</td>
                                <td ><textarea id="txtObvsRSSL_Cat" name="txtObvsRSSL_Cat" class="textUpper tdIzq datosRutaRLectura_cat" rows="1" maxlength="30"  cols="21"/></td>
                            </tr>                            
                        </tbody>
                    </table>
                </form>
            </td>
            <td class="tdTop">
                <table id="listSecuenciasRSSL_Cat"></table>
                <div id="plistSecuenciasRSSL_Cat"></div>
            </td>
        </tr>
    </tbody>
</table> 