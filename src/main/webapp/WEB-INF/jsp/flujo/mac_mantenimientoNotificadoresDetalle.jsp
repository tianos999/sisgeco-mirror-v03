<%-- 
    Document   : mac_mantenimientoNotificadoresDetalle
    Created on : 2017, 12:30:12 PM
    Author     : luisgabriel
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="esNuevo"  value="${notificador == null? true:false}"></c:set>
<div id="divPadreMantNotD_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE NOTIFICADOR</p>        
            </c:if>
            <c:if test="${not esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZACI&Oacute;N DE NOTIFICADOR</p>        
            </c:if>
            <hr/>        
            <div id="mensajeMantNotD_Mac" class="mensaje">
                <c:if test="${esNuevo}">                                
                    <span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR NOTIFICADOR</span>
                </c:if>
                <c:if test="${not esNuevo}">                                
                    <span class="lbinfo">MODIFIQUE LOS DATOS PARA ACTUALIZAR NOTIFICADOR</span>
                </c:if>
            </div>
            <hr/>        
            <br/>
            <div>
                <table class="w40" border="0" cellspacing="6">
                    <thead>
                        <tr>
                            <th class="w25"></th>
                            <th class="w70"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)DNI</td>
                            <td>
                                <input type="text" id="txtDniMantNotD_Mac" name="txtDniMantNotD_Mac" size="10" maxlength="8" value="${notificador.idNotificador}" onkeydown="return permiteOnkeyDown(event, 'num')" /> 
                                <button type="button" id="btnBuscarUsuarioMantNotD_Mac">Buscar</button>                         
                            </td>       
                        </tr>
                        <tr>
                            <td>(*)NOMBRES</td>
                            <td>
                                <input type="text" id="txtNombresMantNotD_Mac" name="txtNombresMantNotD_Mac" size="20" class="w100 textUpper" value="${notificador.nombreNotificador}" onkeypress="return permiteOnkeyPress(event, 'car')" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td class="inLine">
                                <input type="text" id="txtIdProvinciaMantNotD_Mac" name="txtIdProvinciaMantNotD_Mac" class="textUpper w15 tdCent" size="2" value="${notificador.idProvincia}"/>
                                <input type="text" id="txtDescProvinciaMantNotD_Mac" name="txtDescProvinciaMantNotD_Mac" class="textUpper w50" readonly value="${notificador.descProvincia}" maxlength="100" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)DISTRITO</td>
                            <td class="inLine">
                                <input type="text" id="txtIdDistritoMantNotD_Mac" name="txtIdDistritoMantNotD_Mac" class="textUpper w15 tdCent" size="2" value="${notificador.idDistrito}" />
                                <input type="text" id="txtDescDistritoMantNotD_Mac" name="txtDescDistritoMantNotD_Mac" class="textUpper w50" readonly value="${notificador.descDistrito}" maxlength="100" />
                            </td>
                        </tr>                    
                        <tr>
                            <td>
                                <label for="chkHabilitadoMantNotD_Mac">HABILITADO</label>
                            </td>
                            <td>
                                <input type="checkbox" id="chkHabilitadoMantNotD_Mac" <c:if test="${notificador.flagHabilitado}">checked</c:if> <c:if test="${esNuevo}">checked</c:if> onclick="evaluarCHKHabilitadoMantNotD_Mac()">
                                <label id="idHabilitadoMantNotD_Mac" for="chkHabilitadoMantNotD_Mac"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div>
                <security:authorize access="hasAuthority('PERFIL_MAC_MANTNOTIFICADOR_AGREGAR_EDITAR')">
                    <button type="button" id="btnGuardarMantNotD_Mac">GUARDAR</button>  
                </security:authorize>            
                <button type="button" id="btnRegresarMantNotD_Mac">REGRESAR</button>
                <button type="button" id="btnCancelarMantNotD_Mac">CERRAR</button>
            </div>                        
            <input type="hidden" id="idFlujoMantNotD_Mac" value="${flowExecutionUrl}">
        </div>
    </div>
    <div id="dialog-registrarNotificadorMantNotD_Mac">
    </div>
</div>
<script type="text/javascript">
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    $(document).ready(function(){
        inicializar_mac_mantenimientoNotificadoresDetalle(${esNuevo});
        autoSeleccionaProvinciaDistritoMantNotD_Mac(${listaProvincias}, ${usuarioProvincia}, ${usuarioDistrito}, "btnGuardarMantNotD_Mac");
    });
</script>
<security:authorize access="hasAuthority('PERFIL_MAC_MANTNOTIFICADOR_AGREGAR_EDITAR')">
    <input type="hidden" id="hddTienePermisoAgregarEditarMantNotD_Mac" value="true"/>
</security:authorize> 