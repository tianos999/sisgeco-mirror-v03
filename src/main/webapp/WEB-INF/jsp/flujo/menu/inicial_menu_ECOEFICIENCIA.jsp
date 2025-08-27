<%-- 
    Document   : inicial_menu_ECOEFICIENCIA
    Created on : 24/01/2024, 04:14:29 PM
    Author     : EPS SEDACUSCO
--%>


<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>

<security:authorize access="hasAuthority('PERFIL_ECOEFICIENCIA')">
    <li class="clMn">
        <a id="menuECOEFICIENCIA">
            <img class="image_tab" src="resources/imagenes/vma_100x100.png">ECOEFICIENCIA
        </a>
        <ul> 
            <security:authorize access="hasAuthority('PERFIL_ECO_INDICADORES')">
                <li class="clSMn">
                    <a>INDICADORES ECOEFICIENCIA</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_ECO_REGISTRAR_FICHA_INDICADORES')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarFichaEcoeficiencia', this.value, AREA.FACTURACION_E);
                                        return false;" value='REGISTRAR FICHA ECOEFICIENCIA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_ECO_EDICION_FICHA_ECOEFICIENCIA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAutorizarEdicionFichaEcoeficiencia', this.value, AREA.FACTURACION_E);
                                        return false;" value='AUTORIZAR EDICION FICHA ECOEFICIENCIA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_ECO_CERRAR_PERIODO_ECOEFICIENCIA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCierrePeriodoEcoeficiencia', this.value, AREA.FACTURACION_E);
                                        return false;" value='CERRAR PERIODO ECOEFICIENCIA'></a>
                            </li>
                        </security:authorize>    
                    </ul>
                </li>
            </security:authorize>  
            <security:authorize access="hasAuthority('PERFIL_CAT_CONSUMOS_EPS')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRegistroConsumoEps', this.value);
                            return false;" value='CONSUMOS EPS'></a>
                </li>
            </security:authorize> 
            <security:authorize access="hasAuthority('PERFIL_ECO_DUPLICADOS')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionDuplicadosECO', this.value);
                            return false;" value='DUPLICADOS ECOEFICIENCIA'></a>
                </li>
            </security:authorize>  
            <security:authorize access="hasAuthority('PERFIL_ECO_REPORTES')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesECO', this.value);
                            return false;" value='REPORTES ECOEFICIENCIA'></a>
                </li>
            </security:authorize> 
            

        </ul>

    </li>
</security:authorize>
