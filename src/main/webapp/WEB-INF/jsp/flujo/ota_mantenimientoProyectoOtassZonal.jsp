
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="divMPOZ_OTA">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA DE PROYECTOS ZONAL</p>            
            <hr />            
            <div id="mensajeMPOZ_OTA" class="mensaje "><span class='lbinfo2'> SE OBTUVIERON <c:out default="0" value="${proyectosOtassZonal.size()}"></c:out> PROYECTO(S) ZONAL</span>
            </div>                
            <hr />
            <br>
            <table id="listaProyectosOtassMPOZ_OTA">
                <thead>
                    <tr>
                        <th>idProyectoOtassZonal</th>                        
                        <th>idProyectoOtassZonalAux</th>                        
                        <th>desProvincia</th>
                        <th>desDistrito</th>                                                
                        <th>descripcionCorta</th>                      
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${proyectosOtassZonal}" var="proyectoOtassZonal">
                        <tr>
                            <td>${proyectoOtassZonal.idProyectoOtassZonal}</td>
                            <td>
                                <input type='button' class='btnTr' id='btnIdMPOZ_OTA_${proyectoOtassZonal.idProyectoOtassZonal}' onclick='cargaDetalleMPOZ_OTA(${proyectoOtassZonal.idProyectoOtassZonal})' value='${proyectoOtassZonal.idProyectoOtassZonal}'>                            
                            </td>                            
                            <td>${proyectoOtassZonal.desProvincia}</td>                        
                            <td>${proyectoOtassZonal.desDistrito}</td>                                                    
                            <td>${proyectoOtassZonal.tbProyectoOtass.descripcionCorta}</td>                            
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistaProyectosOtassMPOZ_OTA"></div>          
            <br>
            <div> <button type="button" id="btnNuevoMPOZ_OTA" name="btnNuevoMPOZ_OTA">NUEVO PROYECTO OTASS ZONAL</button> </div>            
            
            <!--=============== DETALLE =====================-->
            
            <div id="divMPOZD_OTA" hidden class="clsDivDet">
                <p class="titulo1 ui-widget-header ui-corner-all">DETALLE DE PROYECTO OTASS ZONAL</p>
                <hr/><div class="mensaje" id="mensajeDetalleMPOZ_OTA"><span class="lbinfo"></span></div><hr />
                <br>
                <table class="w50" border="0" cellspacing="6">
                    <thead>
                        <tr>
                            <th class="w40"></th>
                            <th class="w15"></th>
                            <th class="w70"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)ID PROYECTO ZONAL</td>
                            <td colspan="2">                                
                                <label id="txtIdProyectoOtassZonalMPOZ_OTA" class="txtLabel clsTxtMPOZ_OTA"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td><input type="text"  id="txtIdProvinciaMPOZ_OTA" size="5" class="tdCent clsTxtMPOZ_OTA" /></td>
                            <td><input type="text"  id="txtDesProvinciaMPOZ_OTA" readonly class="clsTxtMPOZ_OTA"/></td>                            
                        </tr> 
                        <tr>
                            <td>(*)DISTRITO</td>
                            <td><input type="text"  id="txtIdDistritoMPOZ_OTA" size="5" class="tdCent clsTxtMPOZ_OTA"/></td>
                            <td><input type="text"  id="txtDesDistritoMPOZ_OTA" readonly class="clsTxtMPOZ_OTA"/></td>
                        </tr> 
                        <tr>
                            <td>(*)ID PROYECTO</td>
                            <td><input type="text" id="txtIdProyectoOtassMPOZ_OTA" class="tdCent clsTxtMPOZ_OTA" size="5"></td>
                            <td><input type="text" id="txtDesProyectoOtassMPOZ_OTA" class="clsTxtMPOZ_OTA" readonly></td>
                        </tr>                        
                    </tbody>
                </table>
                <br/>
                <div>
                    <button type="button" id="btnRegistrarMPOZ_OTA" class="clsBtnMPOZ_OTA clsTxtMPOZ_OTA">REGISTRAR</button>
                    <button type="button" id="btnEliminarMPOZ_OTA" class="clsBtnMPOZ_OTA clsTxtMPOZ_OTA">ELIMINAR</button>
                    <button type="button" id="btnLimpiarMPOZ_OTA" class="clsBtnMPOZ_OTA clsTxtMPOZ_OTA">LIMPIAR</button>
                    <button type="button" id="btnCerrarMPOZ_OTA" class="clsBtnMPOZ_OTA clsTxtMPOZ_OTA">CERRAR</button>
                </div>
                <br/>
            </div>
        </div>
    </div>
</div>
<div id="dialog-registrarMPOZ_OTA"></div>
<div id="dialog-eliminarMPOZ_OTA"></div>
<script type="text/javascript">
    var listasMPOZ_OTA = {
        listaProvincias: ${listaProvincias},
        usuarioProvincia: ${usuarioProvincia},
        usuarioDistrito: ${usuarioDistrito},
        usuarioZonal: '${usuarioZonal}',        
        listaProyectoOtass: ${listaProyectoOtass}
    };
    inicializar_ota_mantenimientoProyectoOtassZonal();        
</script>

