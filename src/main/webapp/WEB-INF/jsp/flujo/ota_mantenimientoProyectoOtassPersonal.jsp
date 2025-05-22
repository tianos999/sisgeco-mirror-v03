
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="divMPOP_OTA">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA DE PERSONAL</p>            
            <hr />            
            <div id="mensajeMPOP_OTA" class="mensaje "><span class='lbinfo2'> SE OBTUVIERON <c:out default="0" value="${personalOtass.size()}"></c:out> PERSONA(S)</span>
            </div>                
            <hr />
            <br>
            <table id="tbProyectoOtassPersonalMPOP_OTA">
                <thead>
                    <tr>                        
                        <th>id</th>
                        <th>idPersona</th>
                        <th>nombreCompleto</th>
                        <th>desTipoPersonalT</th>
                        <th>nombreProyectoOtass</th>
                        <th>desProvincia</th>
                        <th>desDistrito</th>                        
                        <th>idSuperior</th>                        
                        <th>flagHabilitado</th>                        
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${personalOtass}" var="personaOtass">
                        <tr>
                            <td>${personaOtass.idPersona}</td>
                            <td>
                                <input type='button' class='btnTr' id='btn_MPOP_OTA_${personaOtass.idPersona}' onclick="cargaDetalleMPOP_OTA('${personaOtass.idPersona}')" value='${personaOtass.idPersona}'>                            
                            </td>
                            <td>${personaOtass.nombreCompleto}</td>
                            <td>${personaOtass.desTipoPersonalT}</td>
                            <td>${personaOtass.tbProyectoOtass.nombreProyectoOtass}</td>
                            <td>${personaOtass.desProvincia}</td>
                            <td>${personaOtass.desDistrito}</td>
                            <td>${personaOtass.idSuperior}</td>
                            <%--<td><c:if test="${personaOtass.flagHabilitado}" >SI</c:if><c:if test="${not personaOtass.flagHabilitado}">NO</c:if></td>--%>
                            <td>${personaOtass.flagHabilitado}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="pTbProyectoOtassPersonalMPOP_OTA"></div>          
            <br>
            <div> <button type="button" id="btnNuevoMPOP_OTA">NUEVA PERSONA</button> </div>            
            
            <!--=============== DETALLE =====================-->
            
            <div id="divMPOPD_OTA" hidden class="clsDivDet">
                <p class="titulo1 ui-widget-header ui-corner-all">DETALLE DE PERSONA</p>
                <hr/><div class="mensaje" id="mensajeDetalleMPOP_OTA"><span class="lbinfo"></span></div><hr />
                <br>
                <table class="w70" border="0" cellspacing="6">
                    <thead>
                        <tr>
                            <th class="w30"></th>
                            <th class="w15"></th>
                            <th class="w75"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)Id Persona</td>
                            <td colspan="2">                                
                                <input type="text" id="txtDniMPOP_OTA" size="10" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clsTxtMPOP_OTA">
                                <button type="button" id="btnBuscarMPOP_OTA" value="BUSCAR" class="clsBtnMPOP_OTA">BUSCAR</button>                                
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Nombres</td>
                            <td colspan="2">
                                <label id="txtNombresMPOP_OTA" class="txtLabel clsTxtMPOP_OTA"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Proyecto Zonal</td>
                            <td><input type="text" id="txtIdProyectoOtassZonalMPOP_OTA" class="w100 tdCent clsTxtMPOP_OTA" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                            <td><input type="text" id="txtDesProyectoOtassZonalMPOP_OTA" class="w100 clsTxtMPOP_OTA" readonly onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <tr>
                            <td>(*)Tipo Personal</td>
                            <td><input type="text" id="txtIdTipoPersonalTMPOP_OTA" class="w100 tdCent clsTxtMPOP_OTA" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                            <td><input type="text" id="txtDesTipoPersonalTMPOP_OTA" class="w100 clsTxtMPOP_OTA" readonly onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <tr>
                            <td>Superior</td>
                            <td><input type="text" id="txtIdSuperiorOtassMPOP_OTA" class="w100 tdCent clsTxtMPOP_OTA" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                            <td><input type="text" id="txtNombreSuperiorOtassMPOP_OTA" class="w100 clsTxtMPOP_OTA" readonly onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <tr>
                            <td>(*)Fecha Inicio Trabajo</td>
                            <td colspan="2"><input type="text" id="txtFechaInicioTrabajoMPOP_OTA"  class="tdCent clsTxtMPOP_OTA" placeholder="dd/mm/yyyy"/></td>
                        </tr>
                        <tr>
                            <td>(*)Fecha Fin Trabajo</td>
                            <td colspan="2"><input type="text" id="txtFechaFinTrabajoMPOP_OTA"  class="tdCent clsTxtMPOP_OTA" placeholder="dd/mm/yyyy"/></td>
                        </tr>
                        <tr>
                            <td>(*)Habilitado</td>
                            <td colspan="2"><input type="checkbox" id="chbFlagHabilitadoMPOP_OTA" checked="" class="tdCent clsTxtMPOP_OTA"/></td>
                        </tr>
                    </tbody>
                </table>
                <br/>
                <div>
                    <button type="button" id="btnRegistrarMPOP_OTA" class="clsBtnMPOP_OTA clsTxtMPOP_OTA">REGISTRAR</button>
                    <button type="button" id="btnEliminarMPOP_OTA" class="clsBtnMPOP_OTA clsTxtMPOP_OTA">ELIMINAR</button>
                    <button type="button" id="btnLimpiarMPOP_OTA" class="clsBtnMPOP_OTA clsTxtMPOP_OTA">LIMPIAR</button>
                    <button type="button" id="btnCerrarMPOP_OTA" class="clsBtnMPOP_OTA clsTxtMPOP_OTA">CERRAR</button>
                </div>
                <br/>
            </div>            
        </div>
    </div>
    <div id="dialog-registrarMPOP_OTA"></div>
    <div id="dialog-eliminarMPOP_OTA"></div>
<script type="text/javascript">
    var listasMPOP_OTA = {
        listaProyectoOtassZonal: ${listaProyectoOtassZonal},
        listaTipoPersonal: ${listaTipoPersonal},
        listaProyectoOtassPersonal: ${listaProyectoOtassPersonal},
        fechaActual: '${fechaActual.getFecha()}'        
    };
    inicializar_ota_mantenimientoProyectoOtassPersonal();    
</script>

