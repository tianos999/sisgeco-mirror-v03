<%-- 
    Document   : rec_mantenimientoRecaudadoresDetalle
    Created on : 2012, 12:30:12 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="esNuevo"  value="${negociador == null? true:false}"></c:set>
<div id="divPadreMND_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE NEGOCIADOR</p>        
            </c:if>
            <c:if test="${not esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZACI&Oacute;N DE NEGOCIADOR</p>        
            </c:if>
            <hr/>        
            <div id="mensajeMND_Mac" class="mensaje">
                <c:if test="${esNuevo}">                                
                    <span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR NEGOCIADOR</span>
                </c:if>
                <c:if test="${not esNuevo}">                                
                    <span class="lbinfo">MODIFIQUE LOS DATOS PARA ACTUALIZAR NEGOCIADOR</span>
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
                                    <input type="text" id="txtDniMND_Mac" size="10" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num')"  > 
                                    <button type="button" id="btnBuscarUsuarioMND_Mac">Buscar</button> 
                                </c:if>
                                <c:if test="${not esNuevo}">                                
                                    <label id="txtDniMND_Mac" class="txtLabel">${negociador.dniNegociador}</label>
                                </c:if>
                            </td>       
                        </tr>
                        <tr>
                            <td>(*)NOMBRES</td>
                            <td colspan="2">
                                <label id="txtNombresMND_Mac" class="txtLabel">${negociador.nombres}</label>                            
                            </td>
                        </tr>
                        
                        <tr>
                            <td>
                                <label for="chkHabilitadoMND_Mac">HABILITADO</label>
                            </td>
                            <td colspan="2">
                                <input type="checkbox" id="chkHabilitadoMND_Mac" <c:if test="${negociador.flagHabilitado}">checked</c:if> <c:if test="${esNuevo}">checked</c:if> onclick="evaluarCHKHabilitadoMND_Mac()">
                                <label id="idHabilitadoMND_Mac" for="chkHabilitadoMND_Mac"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div>
                <button type="button" id="btnGuardarMND_Mac">GUARDAR</button>                
                <button type="button" id="btnRegresarMND_Mac">REGRESAR</button>
                <button type="button" id="btnCancelarMND_Mac">CERRAR</button>
            </div>                        
            <input type="hidden" id="idFlujoMND_Mac" value="${flowExecutionUrl}">
        </div>
    </div>
    <div id="dialog-registrarNegociadorMND_Mac">
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        
        inicializar_rec_mantenimientoNegociadoresDetalle(${esNuevo});                
    });
</script>
