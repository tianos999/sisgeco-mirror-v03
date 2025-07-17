<%-- 
    Document   : inicial_menu_SISGECO
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_SISGECO')">
    <a id="menuModulos" class="fg-button fg-button-icon-right ui-widget ui-state-default ui-corner-all" >
        <img class="image_tab_menu" src="resources/imagenes/logo_16x16.png"><span class="ui-icon ui-icon-triangle-1-s">
        </span>M&Oacute;DULOS</a>
    <div class="fgoculto">
        <ul>
            <security:authorize access="hasAuthority('PERFIL_MAC')">
                <%@include file="inicial_menu_MAC.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT')">
                <%@include file="inicial_menu_CAT.jsp" %>
            </security:authorize>                                
            <security:authorize access="hasAuthority('PERFIL_CM')">
                <%@include file="inicial_menu_CM.jsp" %>
            </security:authorize>                                
            <security:authorize access="hasAuthority('PERFIL_MED')">
                <%@include file="inicial_menu_MED.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC')">
                <%@include file="inicial_menu_FAC.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB')">
                <%@include file="inicial_menu_COB.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS')">
                <%@include file="inicial_menu_CAS.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_REC')">
                <%@include file="inicial_menu_REC.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_GER')">
                <%@include file="inicial_menu_GER.jsp" %>
            </security:authorize>            
            <security:authorize access="hasAuthority('PERFIL_OPERACIONES')">
                <%@include file="inicial_menu_OPERACIONES.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_TESORERIA')">
                <%@include file="inicial_menu_TESORERIA.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD')">
                <%@include file="inicial_menu_CONTABILIDAD.jsp" %>
            </security:authorize>
            <%--
            <security:authorize access="hasAuthority('PERFIL_CALIDAD')">
                <%@include file="inicial_menu_CALIDAD.jsp" %>
            </security:authorize>
            --%>
            <security:authorize access="hasAuthority('PERFIL_VMA')">
                <%@include file="inicial_menu_VMA.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FACTURACION_ELECTRONICA')">
                <%@include file="inicial_menu_FACT_ELECTRONICA.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO')">
                <%@include file="inicial_menu_CONSULTAS_SISGECO.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES')">
                <%@include file="inicial_menu_COORDINACION_OPERACIONES.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_OTASS')">
                <%@include file="inicial_menu_OTASS.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_ADMUSU')">
                <%@include file="inicial_menu_ADMUSU.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_ECOEFICIENCIA')">
                <%@include file="inicial_menu_ECOEFICIENCIA.jsp" %>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_GIS')">
                <%@include file="inicial_menu_GIS.jsp" %>
            </security:authorize>
            <li>
                <a id="menuItemCerrarSesion" href="salirsistema.htm">
                    <img class="image_tab" src="resources/imagenes/log_out_16x16.png">CERRAR SESI&Oacute;N
                </a>
            </li>
        </ul>
    </div>
</security:authorize>