
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="divMPO_OTA">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE PROYECTOS OTASS</p>            
            <hr />            
            <div id="mensajeMPO_OTA" class="mensaje "><span class='lbinfo2'> SE OBTUVIERON <c:out default="0" value="${proyectosOtass.size()}"></c:out> RESULTADO(S)</span>
            </div>                
            <hr />
            <br>
            <table id="tbProyectoOtassMPO_OTA">
                <thead>
                    <tr>
                        <th>idProyectoOtass</th>
                        <th>idProyectoOtassAux</th>
                        <th>nombreProyectoOtass</th>
                        <th>abreviatura</th>
                        <th>descripcion</th>                        
                        <th>descripcionCorta</th>                        
                        <th>totalFinancieroProgramado</th>                        
                        <th>totalFinancieroTransferido</th>                        
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${proyectosOtass}" var="objeto"> 
                        <tr>
                            <td>${objeto.idProyectoOtass}</td>
                            <td>
                                <input type='button' class='btnTr' id='btnMPO_OTA_${objeto.idProyectoOtass}' onclick='cargaDetalleMPO_OTA(${objeto.idProyectoOtass})' value='${objeto.idProyectoOtass}'>                            
                            </td>                            
                            <td>${objeto.nombreProyectoOtass}</td>
                            <td>${objeto.abreviatura}</td>
                            <td>${objeto.descripcion}</td>                        
                            <td>${objeto.descripcionCorta}</td>                        
                            <td>${objeto.totalFinancieroProgramado}</td>                        
                            <td>${objeto.totalFinancieroTransferido}</td>                        
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="pTbProyectoOtassMPO_OTA"></div>          
            <br>
            <div> <button type="button" id="btnNuevoMPO_OTA" name="btnNuevoMPO_OTA">NUEVO PROYECTO OTASS</button> </div>            
            
            <!--=============== DETALLE =====================-->
            
            <div id="divMPOD_OTA" hidden class="clsDivDet">
                <p class="titulo1 ui-widget-header ui-corner-all">DETALLE DE PROYECTO OTASS</p>
                <hr/><div class="mensaje" id="mensajeDetalleMPO_OTA"><span class="lbinfo"></span></div><hr />
                <br>
                <table class="w60" border="0" cellspacing="6">
                    <thead>
                        <tr>
                            <th class="w40"></th>
                            <th class="w15"></th>
                            <th class="w70"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)ID PROYECTO</td>
                            <td colspan="2">                                
                                <label id="txtIdProOtaMPO_OTA" class="txtLabel clsTxtMPO_OTA"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)NOMBRE PROYECTO</td>
                            <td colspan="2">                                
                                <input type="text" id="txtNomProOtaMPO_OTA" size="50" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="tdCent clsTxtMPO_OTA textUpper">                                
                            </td>
                        </tr>                                                
                        <tr>
                            <td>(*)ABREVIATIURA</td>
                            <td colspan="2">                                
                                <input type="text" id="txtAbrMPO_OTA" size="5" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="tdCent clsTxtMPO_OTA textUpper">                                
                            </td>
                        </tr>                                                
                        <tr>
                            <td>(*)DESCRIPCION</td>
                            <td colspan="2">                                
                                <input type="text" id="txtDesMPO_OTA" size="50" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="tdCent clsTxtMPO_OTA textUpper">                                
                            </td>
                        </tr>                                                
                        <tr>
                            <td>(*)DES. CORTA</td>
                            <td colspan="2">                                
                                <input type="text" id="txtDesCorMPO_OTA" size="50" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="tdCent clsTxtMPO_OTA textUpper">                                
                            </td>
                        </tr>                                                
                    </tbody>
                </table>
                <br/>
                <div>
                    <button type="button" id="btnRegistrarMPO_OTA" class="clsBtnMPO_OTA clsTxtMPO_OTA">REGISTRAR</button>
                    <button type="button" id="btnEliminarMPO_OTA" class="clsBtnMPO_OTA clsTxtMPO_OTA">ELIMINAR</button>
                    <button type="button" id="btnLimpiarMPO_OTA" class="clsBtnMPO_OTA clsTxtMPO_OTA">LIMPIAR</button>
                    <button type="button" id="btnCerrarMPO_OTA" class="clsBtnMPO_OTA clsTxtMPO_OTA">CERRAR</button>                    
                </div>
                <br/>
            </div>
        </div>
    </div>
</div>
<div id="dialog-registrarMPO_OTA"></div>
<div id="dialog-eliminarMPO_OTA"></div>
<script type="text/javascript">
    inicializar_ota_mantenimientoProyectoOtass();        
</script>

