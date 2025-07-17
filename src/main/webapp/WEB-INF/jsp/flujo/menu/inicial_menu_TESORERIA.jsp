<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_TESORERIA')">
    <li class="clMn">
        <a id="menuTesoreria">
            <img class="image_tab" src="resources/imagenes/monedas_16x16.png">TESORER&Iacute;A
        </a>
        <ul>
            <security:authorize access="hasAnyRole('PERFIL_TES_CHEQUE_PARA DEVOLUCION')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionChequeDevolucion', this.value, AREA.TESORERIA); return false;" value='DEVOLUCI&Oacute;N POR CHEQUE'></a>
                </li>
            </security:authorize>
        </ul>
    </li>
</security:authorize>