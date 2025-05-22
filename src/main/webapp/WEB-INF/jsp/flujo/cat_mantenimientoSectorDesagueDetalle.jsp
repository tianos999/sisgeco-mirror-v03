<%-- 
    Document   : mantenimientoDetalleSectorDesague
    Created on : 2012, 02:45:51 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set value="${(sector eq null)? true:false}" var="esNuevo" ></c:set>
    <div id="divPadreSectorMSD_Cat">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMSD_CAT">MANTENIMIENTO DE SECTOR DE DESAG&Uuml;E</p>        
                <hr/>        
                <div id="mensajeMSDD_Cat" class="mensaje">
                    <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
                </div>
                <hr/>
                <br/>            
                <div class="w40">
                    <table border="0" cellspacing="5">
                        <thead>
                            <tr>
                                <th class="w30"></th>
                                <th class="w70"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>(*)PROVINCIA</td>
                                <td>
                                    <input type="text" id="txtIdProvinciaMSDD_Cat" name="txtIdProvinciaMSDD_Cat" class="w20 tdCent" value="${sector.idProvincia}" <c:if test="${not esNuevo}">disabled</c:if>/>
                                <input type="text" id="txtDescProvinciaMSDD_Cat" name="txtDescProvinciaMSDD_Cat" class="w70" value="${sector.descripcionProvincia}" <c:if test="${not esNuevo}">disabled</c:if> <c:if test="${esNuevo}">readonly</c:if> />
                                </td>
                            </tr>
                            <tr>
                                <td>(*)DISTRITO</td>
                                <td>
                                        <input type="text" id="txtIdDistritoMSDD_Cat" name="txtIdDistritoMSDD_Cat" class="w20 tdCent" value="${sector.idDistrito}" <c:if test="${not esNuevo}">disabled</c:if>/>
                                <input type="text" id="txtDescDistritoMSDD_Cat" name="txtDescDistritoMSDD_Cat" class="w70" value="${sector.descripcionDistrito}" <c:if test="${not esNuevo}">disabled</c:if> <c:if test="${esNuevo}">readonly</c:if> />
                                </td>
                            </tr>
                            <tr>
                                <td>(*)NUM SECTOR</td>
                                <td>
                                        <input type="text" id="txtNumSectorMSDD_Cat" name="txtNumSectorMSDD_Cat" class="w20 tdCent" value="<c:out value="${sector.numSector}" ></c:out>" <c:if test="${not esNuevo}">disabled</c:if><c:if test="${esNuevo}">readonly</c:if> />
                                </td>
                            </tr>
                            <tr>
                                <td>(*)DESCRIPCI&Oacute;N</td>
                                <td>
                                            <textarea id="txtDescSectorMSDD_Cat" name="txtDescSectorMSDD_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" rows="2" class="w100 textUpper">${sector.descripcionSector}</textarea>
                            </td>
                        </tr>
                        <c:if test="${not esNuevo}">
                            <tr>
                                <td>(*)HABILITADO</td>
                                <td>
                                    <input type="checkbox" id="chkHabilitadoMSDD_Cat" name="chkHabilitadoMSDD_Cat" <c:if test="${sector.habilitado}"> checked </c:if> />
                                    <label id="lblHabilitadoMSDD_Cat" for="chkHabilitadoMSDD_Cat"><c:if test="${sector.habilitado}"> SI </c:if><c:if test="${not sector.habilitado}"> NO </c:if></label>
                                    </td>
                                </tr>    
                        </c:if>                        
                    </tbody>
                </table>
            </div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnGuardarMSDD_Cat" name="btnGuardarMSDD_Cat" >GUARDAR</button>
                <!--                <button type="button" class="tdCent" id="btnEliminarMSDD_Cat" name="btnEliminarMSDD_Cat" >ELIMINAR</button>-->
                <button type="button" class="tdCent" id="btnRegresarMSDD_Cat" name="btnRegresarMSDD_Cat" >REGRESAR</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMSDD_Cat" id="idFlujoMSDD_Cat" value="${flowExecutionUrl}" />
        <input type="hidden" name="esNuevoMSDD_Cat" id="esNuevoMSDD_Cat" value="${esNuevo}" />
        <!--        <div id="dialog-eliminarMSDD_Cat">
                </div>-->
        <div id="dialog-guardarMSDD_Cat">
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function() {
        inicia_cat_mantenimientoSectorDesagueDetalle(${esNuevo},${listaProvincias},'${usuarioProvincia}','${usuarioDistrito}');        
    });
</script>