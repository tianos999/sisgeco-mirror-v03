<%-- 
    Document   : mantenimientoDetalleSectorAgua
    Created on : 2012, 02:45:51 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set value="${(sector eq null)? true:false}" var="esNuevo" ></c:set>
    <div id="divPadreSectorMSA_Cat">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMSA_CAT">MANTENIMIENTO DE SECTOR DE AGUA</p>        
                <hr/>        
                <div id="mensajeMSAD_Cat" class="mensaje">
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
                                    <input type="text" id="txtIdProvinciaMSAD_Cat" name="txtIdProvinciaMSAD_Cat" class="w20 tdCent" value="${sector.idProvincia}" <c:if test="${not esNuevo}">disabled</c:if>/>
                                <input type="text" id="txtDescProvinciaMSAD_Cat" name="txtDescProvinciaMSAD_Cat" class="w70" value="${sector.descripcionProvincia}" <c:if test="${not esNuevo}">disabled</c:if> <c:if test="${esNuevo}">readonly</c:if> />
                                </td>
                            </tr>
                            <tr>
                                <td>(*)DISTRITO</td>
                                <td>
                                        <input type="text" id="txtIdDistritoMSAD_Cat" name="txtIdDistritoMSAD_Cat" class="w20 tdCent" value="${sector.idDistrito}" <c:if test="${not esNuevo}">disabled</c:if>/>
                                <input type="text" id="txtDescDistritoMSAD_Cat" name="txtDescDistritoMSAD_Cat" class="w70" value="${sector.descripcionDistrito}" <c:if test="${not esNuevo}">disabled</c:if> <c:if test="${esNuevo}">readonly</c:if> />
                                </td>
                            </tr>
                            <tr>
                                <td>(*)NUM SECTOR</td>
                                <td>
                                        <input type="text" id="txtNumSectorMSAD_Cat" name="txtNumSectorMSAD_Cat" class="w20 tdCent" value="<c:out value="${sector.numSector}" default=""></c:out>" <c:if test="${not esNuevo}">disabled</c:if><c:if test="${esNuevo}">readonly</c:if> />
                                </td>
                            </tr>
                            <tr>
                                <td>(*)DESCRIPCI&Oacute;N</td>
                                <td>
                                            <textarea id="txtDescSectorMSAD_Cat" name="txtDescSectorMSAD_Cat" rows="2" class="w100 textUpper">${sector.descripcionSector}</textarea>
                            </td>
                        </tr>
                        <c:if test="${not esNuevo}">
                            <tr>
                                <td>(*)HABILITADO</td>
                                <td>
                                    <input type="checkbox" id="chkHabilitadoMSAD_Cat" name="chkHabilitadoMSAD_Cat" <c:if test="${sector.habilitado}"> checked </c:if> />
                                    <label id="lblHabilitadoMSAD_Cat" for="chkHabilitadoMSAD_Cat"><c:if test="${sector.habilitado}"> SI </c:if><c:if test="${not sector.habilitado}"> NO </c:if></label>
                                    </td>
                                </tr>    
                        </c:if>                        
                    </tbody>
                </table>
            </div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnGuardarMSAD_Cat" name="btnGuardarMSAD_Cat" >GUARDAR</button>
                <!--                <button type="button" class="tdCent" id="btnEliminarMSAD_Cat" name="btnEliminarMSAD_Cat" >ELIMINAR</button>-->
                <button type="button" class="tdCent" id="btnRegresarMSAD_Cat" name="btnRegresarMSAD_Cat" >REGRESAR</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMSAD_Cat" id="idFlujoMSAD_Cat" value="${flowExecutionUrl}" />
        <input type="hidden" name="esNuevoMSAD_Cat" id="esNuevoMSAD_Cat" value="${esNuevo}" />

        <div id="dialog-guardarMSAD_Cat">
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function() {
        inicia_cat_mantenimientoSectorAguaDetalle(${esNuevo},${listaProvincias},'${usuarioProvincia}','${usuarioDistrito}');        
    });
</script>