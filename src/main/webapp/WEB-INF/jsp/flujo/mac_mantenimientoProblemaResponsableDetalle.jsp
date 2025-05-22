<%-- 
    Document   : mac_mantenimientoResponsablesReclamosProblemasDetalle
    Created on : 2020, 13:05:18 PM
    Author     : papu
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="esNuevo"  value="${responsable == null? true:false}"></c:set>
    <div id="divPadreMRP_Mac">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DEL RESPONSABLE</p>        
            </c:if>
            <c:if test="${not esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZACI&Oacute;N DEL RESPONSABLE</p>        
            </c:if>
            <hr/>        
            <div id="mensajeMRP_Mac" class="mensaje">
                <c:if test="${esNuevo}">                                
                    <span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR DEL RESPONSABLE</span>
                </c:if>
                <c:if test="${not esNuevo}">                                
                    <span class="lbinfo">MODIFIQUE LOS DATOS PARA ACTUALIZAR RESPONSABLE</span>
                </c:if>
            </div>
            <hr/>        
            <br/>
            <div>
                <table class="w40" border="0" cellspacing="6">
                    <thead>
                        <tr>
                            <th class="w25"></th>
                            <th class="w50"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)N° RESPOSABLE</td>
                            <td>
                                <input type="text" id="txtIdCorrResponsableMRP_Mac" name="txtIdCorrResponsableMRP_Mac" class="w15" maxlength="8" readonly value="${responsable.idCorrProblemaResponsable}" onkeydown="return permiteOnkeyDown(event, 'num')" /> 
                            </td>       
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td class="inLine">
                                <input type="text" id="txtIdProvinciaMRP_Mac" name="txtIdProvinciaMRP_Mac" class="textUpper w15 tdCent" size="2" value="${responsable.idProvincia}"/>
                                <input type="text" id="txtDescProvinciaMRP_Mac" name="txtDescProvinciaMRP_Mac" class="textUpper w75" readonly value="${responsable.descProvincia}" maxlength="100" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)DISTRITO</td>
                            <td class="inLine">
                                <input type="text" id="txtIdDistritoMRP_Mac" name="txtIdDistritoMRP_Mac" class="textUpper w15 tdCent" size="2" value="${responsable.idDistrito}" />
                                <input type="text" id="txtDescDistritoMRP_Mac" name="txtDescDistritoMRP_Mac" class="textUpper w75" readonly value="${responsable.descDistrito}" maxlength="100" />
                            </td>
                        </tr> 
                        <tr>
                            <td>(*)N° PROBLEMA</td>
                            <td>
                                <input type="text" id="txtNumProblemaMRP_Mac" name="txtNumProblemaMRP_Mac" size="2" class="textUpper tdCent" value="${responsable.idCorrTipoReclamoProblema}" onkeydown="return permiteOnkeyDown(event, 'car')" />
                                <input type="text" id="txtDescProblemaMRP_Mac" name="txtDescProblemaMRP_Mac" size="15" readonly class="textUpper w75" value="${responsable.descripcionProblema}" onkeydown="return permiteOnkeyDown(event, 'car')" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)DNI</td>
                            <td>
                                <input type="text" id="txtDniMRP_Mac" name="txtDniMRP_Mac" class="w50" maxlength="8" value="${responsable.dniResponsable}" /> 
                                <button type="button" id="btnBuscarUsuarioMRP_Mac">Buscar</button>                         
                            </td>       
                        </tr>
                        <tr>
                            <td>(*)NOMBRES</td>
                            <td>
                                <input type="text" id="txtNombresMRP_Mac" name="txtNombresMRP_Mac" class="w95" class="textUpper" readonly value="${responsable.nombreResponsable}" onkeydown="return permiteOnkeyDown(event, 'car')" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)TELEFONO</td>
                            <td>
                                <input type="text" id="txtTelefonoMRP_Mac" name="txtTelefonoMRP_Mac" class="w95" class="textUpper" value="${responsable.telefonoResponsable}" onkeydown="return permiteOnkeyDown(event, 'car')" />
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div>
                <button type="button" id="btnGuardarMRP_Mac">GUARDAR</button>         
                <button type="button" id="btnRegresarMRP_Mac">REGRESAR</button>
                <button type="button" id="btnCancelarMRP_Mac">CERRAR</button>
            </div>                        
            <input type="hidden" id="idFlujoMRP_Mac" value="${flowExecutionUrl}">
        </div>
    </div>
    <div id="dialog-registrarResponsableMRP_Mac">
    </div>
</div>
<script type="text/javascript">
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    var listaProblema = JSON.parse('${listaProblema}');
    $(document).ready(function () {
        inicializar_mac_mantenimientoProblemaResponsableDetalle(${esNuevo}, listaProblema);
        autoSeleccionaProvinciaDistritoMantResponsableD_Mac(${listaProvincias}, ${usuarioProvincia}, ${usuarioDistrito}, "btnGuardarMRP_Mac");
    });
</script>
