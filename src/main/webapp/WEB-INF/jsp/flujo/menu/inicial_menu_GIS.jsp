<%-- 
    Document   : inicial_menu_ECOEFICIENCIA
    Created on : 24/01/2024, 04:14:29 PM
    Author     : EPS SEDACUSCO
--%>


<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>

<security:authorize access="hasAuthority('PERFIL_GIS')">
    <li class="clMn">
        <a id="menuGIS">
            <img class="image_tab" src="resources/imagenes/logo_gis.png">GIS
        </a>

        <ul> 
            <security:authorize access="hasAuthority('PERFIL_GIS_PERDIDAS_OPERACIONALES')">
                <li class="clSMn">
                    <a>PÉRDIDAS OPERACIONALES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_GIS_CALCULO_PURGAS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarCalculoPorPurgas', this.value, AREA.GIS);
                                        return false;" value='PERDIDAS POR PURGAS DE GRIFOS CONTRA INCENDIOS'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasAuthority('PERFIL_GIS_DESPACHO_CISTERNAS_NO_MONETARIAS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarDespachoCisternasNoMonetarias', this.value, AREA.GIS);
                                        return false;" value='DESPACHO DE CIRTENAS Y/O HIDROJETS NO MONETARIAS'></a>
                            </li>
                        </security:authorize>     
                    </ul>
                </li>
            </security:authorize>  
            <security:authorize access="hasAuthority('PERFIL_GIS_REPORTES')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesGIS', this.value);
                            return false;" value='REPORTES GIS'></a>
                </li>
            </security:authorize> 


        </ul>
    </li>
</security:authorize>
