<%-- 
    Document   : rec_mantenimientoRecaudadoresDetalle
    Created on : 2012, 12:30:12 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="esNuevo"  value="${recaudador == null? true:false}"></c:set>
    <div id="divPadreMRD_Rec">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE RECAUDADOR</p>        
            </c:if>
            <c:if test="${not esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZACI&Oacute;N DE RECAUDADOR</p>        
            </c:if>
            <hr/>        
            <div id="mensajeMRD_Rec" class="mensaje">
                <c:if test="${esNuevo}">                                
                    <span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR RECAUDADOR</span>
                </c:if>
                <c:if test="${not esNuevo}">                                
                    <span class="lbinfo">MODIFIQUE LOS DATOS PARA ACTUALIZAR RECAUDADOR</span>
                </c:if>
            </div>
            <hr/>        
            <br/>
            <div>
                <table class="w45" border="0" cellspacing="6">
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
                                    <input type="text" id="txtDniMRD_Rec" size="10" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num')"  >
                                    <button type="button" id="btnBuscarUsuarioMRD_Rec">Buscar</button> 
                                </c:if>
                                <c:if test="${not esNuevo}">                                
                                    <label id="txtDniMRD_Rec" class="txtLabel">${recaudador.dni}</label>
                                </c:if>                                
                            </td>       
                        </tr>
                        <tr>
                            <td>(*)NOMBRES</td>
                            <td colspan="2">
                                <label id="txtNombresMRD_Rec" class="txtLabel">${recaudador.nombres}</label>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)OFICINA</td>
                            <td><input type="text" id="txtIdOficinaMRD_Rec" class="w100 tdCent" maxlength="5" onkeydown="permiteOnkeyDown(event, 'num_car')" value="${recaudador.oficinaRecaudacion.idOficinaRecaudacion}"></td>
                            <td><input type="text" id="txtDescOficinaMRD_Rec" readonly class="w100" maxlength="5" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <tr>
                            <td><label for="chkHabilitadoMRD_Rec">HABILITADO</label></td>
                            <td colspan="2">
                                <input type="checkbox" id="chkHabilitadoMRD_Rec" <c:if test="${recaudador.habilitado}">checked</c:if> <c:if test="${esNuevo}">checked</c:if> onclick="evaluarCHKHabilitadoMRD_Rec()">
                                    <label id="idHabilitadoMRD_Rec" for="chkHabilitadoMRD_Rec"></label>
                            </td>
                        </tr>
                        <tr>
                            <td rowspan="2" class="tdTop"><label for="chkCarsMRD_Rec">CARS</label></td>
                            <td>
                                    <input type="checkbox" id="chkCarsMRD_Rec" <c:if test="${recaudador.cars}">checked</c:if> <%--<c:if test="${esNuevo}">checked</c:if>--%> onclick="evaluarCHKCarsMRD_Rec()" title="SELECCIONE SI RECAUDADOR PERTENECE A UN CARS">
                                    <label id="idCarsMRD_Rec" for="chkCarsMRD_Rec"></label>
                            </td>
                            <td>
                                <label id="lblMensajeCarsMRD_Rec" class="lbinfo"></label>
                            </td>
                        </tr>
                        <tr>
                            <td><input type="text" id="txtIdCarsMRD_Rec" class="w100 tdCent" maxlength="5" onkeydown="permiteOnkeyDown(event, 'num_car')" value="${recaudador.idCorrCars}" disabled readonly></td>
                            <td><input type="text" id="txtDescCarsMRD_Rec" readonly class="w100" maxlength="5" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <tr>
                            <td><label for="chkAdministradorCarsMDR_Rec">ADMIN. CARS</label></td>
                            <td>
                                <input type="checkbox" id="chkAdministradorCarsMDR_Rec" <c:if test="${recaudador.administradorCars}">checked</c:if> onclick="evaluarCHKAdministradorCarsMRD_Rec()" title="SELECCIONE SI RECAUDADOR ES ADMINISTRADOR DEL CARS" disabled />
                                <label id="lblAdministradorCarsMRD_Rec" for="chkAdministradorCarsMDR_Rec"></label>
                            </td>
                        </tr>
                        <tr>
                            <td rowspan="2" class="tdTop"><label for="chkRecaudadorElectronicoMRD_Rec">RECAUDADOR ELECTR&Oacute;NICO</label></td>
                            <td>
                                    <input type="checkbox" id="chkRecaudadorElectronicoMRD_Rec" <c:if test="${recaudador.flagRecaudadorElectronico}">checked</c:if> onclick="evaluarCHKRecaudadorElectronicoMRD_Rec()" disabled title="SELECCIONE SI VA A SER RECAUDADOR ELECTR&Oacute;NICO">
                                    <label id="lblRecaudadorElectronicoMRD_Rec" for="chkRecaudadorElectronicoMRD_Rec"></label>
                            </td>
                            <td>
                                <label id="lblMensajeRecaudadorElectronicoMRD_Rec" class="lbinfo"></label>
                            </td>
                        </tr>
                        <tr>
                            <td><input type="text" id="txtIdTipoRecaudadorElectronicoMRD_Rec" class="w100 tdCent classIdTipoRecaudadorElectronicoMRD_Rec" maxlength="5" onkeydown="permiteOnkeyDown(event, 'num_car')" value="${recaudador.idTipoRecaudadorElectronico}" disabled readonly></td>
                            <td><input type="text" id="txtDescTipoRecaudadorElectronicoMRD_Rec" readonly class="w100 classIdTipoRecaudadorElectronicoMRD_Rec" maxlength="5" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <tr>
                            <td>GRUPO RECAUDADOR (Visa/Mastercard)</td>
                            <td><input type="text" id="txtIdGrupoRecaudadorMRD_Rec" class="w100 tdCent" maxlength="5" onkeydown="permiteOnkeyDown(event, 'num_car')" value="${recaudador.idGrupoRecaudador}"></td>
                        <td><input type="text" id="txtDescGrupoRecaudadorMRD_Rec" readonly class="w100" maxlength="5" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        </tbody>
                    </table>
                </div>
                <br/>
                <div>
                    <button type="button" id="btnGuardarMRD_Rec">GUARDAR</button>                
                    <button type="button" id="btnRegresarMRD_Rec">REGRESAR</button>
                    <button type="button" id="btnCancelarMRD_Rec">CERRAR</button>
                </div>                        
                <input type="hidden" id="idFlujoMRD_Rec" value="${flowExecutionUrl}">
        </div>
    </div>
    <div id="dialog-registrarRecaudadorMRD_Rec">
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        var listas = {
            oficinasRecaudacion : JSON.parse('${listaOficinasRecaudacion}'),
            gruposRecaudador : JSON.parse('${listaGrupoRecaudador}'),
            listaTipoRecaudadorElectronico: JSON.parse('${listaTipoRecaudadorElectronico}')
        };
        inicializar_rec_mantenimientoRecaudadoresDetalle(listas,${esNuevo});                
    });
</script>