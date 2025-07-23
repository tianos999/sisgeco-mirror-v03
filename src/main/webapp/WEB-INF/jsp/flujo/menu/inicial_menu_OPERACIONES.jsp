<%-- 
    Document   : inicial_menu_OPERACIONES
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_OPERACIONES')">
    <li class="clMn">
        <a id="menuOperaciones">
            <img class="image_tab" src="resources/imagenes/operaciones_16x16.png">COORDINACI&Oacute;N DE REDES
        </a>
        <ul>
            <security:authorize access="hasAnyAuthority('PERFIL_OPE_ADMFAC')">
                <li class="clSMn">
                    <a>ADMINISTRAR FACTIBILIDAD</a>
                    <ul>
                        <security:authorize access="hasAnyAuthority('PERFIL_OPE_REGFAC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarFactibilidad', this.value, AREA.COORDINACION_REDES);
                                        return false;" value='REGISTRAR FACTIBILIDAD'></a>
                            </li>
                        </security:authorize>                                            
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_OPE_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_OPE_SOLPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.COORDINACION_REDES);
                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'/></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OPE_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.COORDINACION_REDES);
                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_OPE_ADMSOLATEPRO')">
                <li class="clSMn">
                    <a>PROBLEMAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_OPE_REGRESORDTRAB')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistroResultadoOrdenTrabajo', this.value, AREA.COORDINACION_REDES);
                                        return false;" value='REGISTRAR RESULTADO DE ORDEN'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OPE_CONSEGPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProblemas', this.value);
                                        return false;" value='SEGUIMIENTO DE PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OPE_ATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemas', this.value, AREA.COORDINACION_REDES);
                                        return false;" value='DERIVAR PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OPE_CONATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConformidadProblema', this.value);
                                        return false;" value='CONFORMIDAD A PROBLEMA'></a>
                            </li>
                        </security:authorize>   
                        <security:authorize access="hasAuthority('PERFIL_OPE_INSPECCION_CAMPO')">
                            <li class="clIMn">
                                      <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionInspeccionDeCampo', this.value, AREA.MAC);
                                          return false;" value='INSPECCI&Oacute;N DE CAMPO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_OPE_ADMREC')">
                <li class="clSMn">
                    <a>RECLAMOS</a>
                    <ul>                                           
                        <security:authorize access="hasAuthority('PERFIL_OPE_CONSEGREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoReclamos', this.value);
                                        return false;" value='SEGUIMIENTO DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OPE_ATEREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarReclamos', this.value, AREA.COORDINACION_REDES);
                                        return false;" value='DERIVAR RECLAMOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_OPE_PRO_MAN_OBR')">
                            <li class="clIMn">
                                      <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionProgramaMantenimientoObras', this.value, AREA.COORDINACION_REDES);
                                          return false;" value='PROGRAMA DE MANTENIMIENTO Y OBRAS'></a>
                            </li>
            </security:authorize>
             <security:authorize access="hasAuthority('PERFIL_OPE_ADM_INF_TEC_OPE')">
                 <li class="clSMn">
                    <a>INFORME TECNICO OPERACIONAL</a>
                    <ul> 
                    <security:authorize access="hasAuthority('PERFIL_OPE_INF_TEC_OPE')">
                                   <li class="clIMn">
                                             <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRegistroInformeOpe', this.value, AREA.COORDINACION_REDES);
                                                 return false;" value='REGISTRAR INFORME TECNICO OPERACIONAL'></a>
                                   </li>
                   </security:authorize>
                    <security:authorize access="hasAuthority('PERFIL_OPE_EDICION_INF_TEC_OPE')">
                                   <li class="clIMn">
                                             <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAutorizarEdicionInformeOpe', this.value, AREA.COORDINACION_REDES);
                                                 return false;" value='AUTORIZAR EDICION INFORME TECNICO OPERACIONAL'></a>
                                   </li>
                   </security:authorize> 
                   </ul>
                </li>
            </security:authorize>
        </ul>

    </li>
</security:authorize>
