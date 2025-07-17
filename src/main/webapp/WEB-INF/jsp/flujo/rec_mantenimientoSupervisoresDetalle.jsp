<%-- 
    Document   : rec_mantenimientoRecaudadoresDetalle
    Created on : 2012, 12:30:12 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%--<jsp:useBean id="supervisor" scope="request" class="pojo.Supervisor"></jsp:useBean>--%>
<c:set var="esNuevo"  value="${supervisor == null? true:false}"></c:set>
<div id="divPadreMSD_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${esNuevo}">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE SUPERVISOR</p>
            </c:if>
            <c:if test="${not esNuevo}">
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZACI&Oacute;N DE SUPERVISOR</p>
            </c:if>
            <hr/>
            <div id="mensajeMSD_Rec" class="mensaje">
                <c:if test="${esNuevo}">
                    <span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR SUPERVISOR</span>
                </c:if>
                <c:if test="${not esNuevo}">
                    <span class="lbinfo">MODIFIQUE LOS DATOS PARA ACTUALIZAR SUPERVISOR</span>
                </c:if>
            </div>
            <hr/>
            <br/>
            <div>
                <table class="w40" border="0" cellspacing="6">
                    <thead>
                        <tr>
                            <th class="w25"></th>
                            <th class="w15"></th>
                            <th class="w60"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)DNI</td>
                            <td colspan="2">
                                <c:if test="${esNuevo}">
                                    <input type="text" id="txtDniMSD_Rec" size="10" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num')"  >
                                    <button type="button" id="btnBuscarUsuarioMSD_Rec">Buscar</button>
                                </c:if>
                                <c:if test="${not esNuevo}">
                                    <label id="txtDniMSD_Rec" class="txtLabel">${supervisor.dniSupervisor}</label>
                                </c:if>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)NOMBRES</td>
                            <td colspan="2">
                                <label id="txtNombresMSD_Rec" class="txtLabel">${supervisor.nombres}</label>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)OFICINA</td>
                            <td><input type="text" id="txtIdOficinaMSD_Rec" class="w100" maxlength="5" onkeydown="permiteOnkeyDown(event, 'num_car')" value="${supervisor.oficinaRecaudacion.idOficinaRecaudacion}"></td>
                            <td><input type="text" id="txtDescOficinaMSD_Rec" class="w100" readonly maxlength="5" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <security:authorize access="hasAuthority('PERFIL_REC_MANSUPAUT')">
                            <tr>
                                <td>
                                    <label for="chkAdminMSD_Rec">ADMINISTRADOR</label>
                                </td>
                                <td colspan="2">
                                    <input type="checkbox" id="chkAdminMSD_Rec" <c:if test="${supervisor.flagAdmin eq true}">checked</c:if> onclick="evaluarCHKAdminMSD_Rec()"/>
                                        <label id="idAdminMSD_Rec" for="chkAdminMSD_Rec"></label>
                                    </td>
                                </tr>
                        </security:authorize>
                        <tr>
                            <td>
                                <label for="chkHabilitadoMSD_Rec">HABILITADO</label>
                            </td>
                            <td colspan="2">
                                <input type="checkbox" id="chkHabilitadoMSD_Rec" <c:if test="${supervisor.flagHabilitado}">checked</c:if> <c:if test="${esNuevo}">checked</c:if> onclick="evaluarCHKHabilitadoMSD_Rec()"/>
                                <label id="idHabilitadoMSD_Rec" for="chkHabilitadoMSD_Rec"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div>
                <button type="button" id="btnGuardarMSD_Rec">GUARDAR</button>
                <button type="button" id="btnRegresarMSD_Rec">REGRESAR</button>
                <button type="button" id="btnCancelarMSD_Rec">CERRAR</button>
            </div>
            <input type="hidden" id="idFlujoMSD_Rec" value="${flowExecutionUrl}">
        </div>
    </div>
    <div id="dialog-registrarRecaudadorMSD_Rec">
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        var admAdm = false;
    <security:authorize access="hasAuthority('PERFIL_REC_MANSUPAUT')">admAdm= true;</security:authorize>
        var listas = {
            oficinasRecaudacion : JSON.parse('${listaOficinasRecaudacion}')
        };
        inicializar_rec_mantenimientoSupervisoresDetalle(listas,${esNuevo}, admAdm);
    });
</script>
