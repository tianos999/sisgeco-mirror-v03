<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set value="${(sector eq null)? true:false}" var="esNuevo" ></c:set>
    <div id="divPadreSectorMSCA_Cat">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMSCA_Cat">MANTENIMIENTO DE SECTOR DE CALIDAD DE AGUA</p>        
                <hr/>        
                <div id="mensajeMSCAD_Cat" class="mensaje">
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
                                <td>(*)NUM SECTOR</td>
                                <td>
                                    <input type="text" id="txtNumSectorMSCAD_Cat" name="txtNumSectorMSCAD_Cat" class="w20 tdCent" value="<c:out value="${sector.numSector}" default=""></c:out>" <c:if test="${not esNuevo}">disabled</c:if><c:if test="${esNuevo}">readonly</c:if> />
                                </td>
                            </tr>
                            <tr>
                                <td>(*)PROVINCIA</td>
                                <td>
                                            <input type="text" id="txtIdProvinciaMSCAD_Cat" name="txtIdProvinciaMSCAD_Cat" class="w20 tdCent" value="${sector.idProvincia}" <c:if test="${not esNuevo}">disabled</c:if>/>
                                <input type="text" id="txtDescProvinciaMSCAD_Cat" name="txtDescProvinciaMSCAD_Cat" class="w70" value="${sector.descripcionProvincia}" <c:if test="${not esNuevo}">disabled</c:if> <c:if test="${esNuevo}">readonly</c:if> />
                                </td>
                            </tr>
                            <tr>
                                <td>(*)DISTRITO</td>
                                <td>
                                        <input type="text" id="txtIdDistritoMSCAD_Cat" name="txtIdDistritoMSCAD_Cat" class="w20 tdCent" value="${sector.idDistrito}" <c:if test="${not esNuevo}">disabled</c:if>/>
                                <input type="text" id="txtDescDistritoMSCAD_Cat" name="txtDescDistritoMSCAD_Cat" class="w70" value="${sector.descripcionDistrito}" <c:if test="${not esNuevo}">disabled</c:if> <c:if test="${esNuevo}">readonly</c:if> />
                                </td>
                            </tr>
                            <tr>
                                <td>N&Uacute;MERO SUNASS</td>
                                <td>
                                        <input type="text" id="txtNumSunassMSCAD_Cat" name="txtNumSunassMSCAD_Cat" class="w20 tdCent" value="<c:out value="${sector.numeroSunass}" default=""></c:out>" />
                                </td>
                            </tr>
                            <tr>
                                <td>(*)DESCRIPCI&Oacute;N</td>
                                <td>
                                    <textarea id="txtDescSectorMSCAD_Cat" name="txtDescSectorMSCAD_Cat" rows="2" class="w100 textUpper">${sector.descripcionSector}</textarea>
                            </td>
                        </tr>
                        <c:if test="${not esNuevo}">
                            <tr>
                                <td>(*)HABILITADO</td>
                                <td>
                                    <input type="checkbox" id="chkHabilitadoMSCAD_Cat" name="chkHabilitadoMSCAD_Cat" <c:if test="${sector.habilitado}"> checked </c:if> />
                                    <label id="lblHabilitadoMSCAD_Cat" for="chkHabilitadoMSCAD_Cat"><c:if test="${sector.habilitado}"> SI </c:if><c:if test="${not sector.habilitado}"> NO </c:if></label>
                                    </td>
                                </tr>    
                        </c:if>                        
                        <c:if test="${not esNuevo}">
                            <tr>
                                <td>(*)HABILITADO SUNASS</td>
                                <td>
                                    <input type="checkbox" id="chkHabilitadoSunassMSCAD_Cat" name="chkHabilitadoSunassMSCAD_Cat" <c:if test="${sector.habilitadoSunass}"> checked </c:if> />
                                    <label id="lblHabilitadoSunassMSCAD_Cat" for="chkHabilitadoSunassMSCAD_Cat"><c:if test="${sector.habilitadoSunass}"> SI </c:if><c:if test="${not sector.habilitadoSunass}"> NO </c:if></label>
                                    </td>
                                </tr>    
                        </c:if>                        
                    </tbody>
                </table>
            </div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnGuardarMSCAD_Cat" name="btnGuardarMSCAD_Cat" >GUARDAR</button>
                <button type="button" class="tdCent" id="btnRegresarMSCAD_Cat" name="btnRegresarMSCAD_Cat" >REGRESAR</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMSCAD_Cat" id="idFlujoMSCAD_Cat" value="${flowExecutionUrl}" />
        <input type="hidden" name="esNuevoMSCAD_Cat" id="esNuevoMSCAD_Cat" value="${esNuevo}" />

        <div id="dialog-guardarMSCAD_Cat">
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicia_cat_mantenimientoSectorCalidadAguaDetalle(${esNuevo},${listaProvincias}, '${usuarioProvincia}', '${usuarioDistrito}');
    });
</script>