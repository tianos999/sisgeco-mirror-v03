<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<jsp:useBean  id="base" scope="request" class="to.TO_BasesEnVenta"></jsp:useBean> 
    <div id="divMBVD_Mac">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${base ne null}">
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZAR BASE EN VENTA</p>
            </c:if>
            <c:if test="${base eq null}">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE BASE EN VENTA</p>
            </c:if>
            <hr /><div class="mensaje" id="mensajeMBVD_Mac"><span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR LA BASE EN VENTA</span></div><hr />
            <div class="w60 center">
                <%--><h2>Id oficina</h2><c:out value="${id_oficina}"></c:out>--%>
                <table>
                    <thead>
                        <tr><th class="w30"></th><th class="w65"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>Id Base</td>
                            <td>                              
                                <input type="text" class="txtLabel w50 tdIzq" disabled size="30" name="txtIdBaseMBVD_Mac" id="txtIdBaseMBVD_Mac" value="<c:out value="${base.idCorrTbBasesEnVenta}" default="POR GENERAR"></c:out>" />
                            </td>
                        </tr>                                                             
                        <tr>
                            <td class="tdTop">Descripci&oacute;n</td>
                            <td >
                                <textarea type="text" name="txtDescripcionMBVD_Mac" id="txtDescripcionMBVD_Mac" class="w100 textUpper" maxlength="256" rows="4"><c:out value="${base.descripcion}" default=""></c:out></textarea>
                            </td>
                        </tr>
                        <tr>
                            <td>Costo</td>
                            <td>                              
                                <input type="text" class="tdCent" size="10" maxlength="10" name="txtPrecioMBVD_Mac" id="txtPrecioMBVD_Mac" value="<c:out value="${base.precioSinIgv}" default=""></c:out>" onkeydown="return permiteOnkeyDown(event, 'num')"/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="chkHabilitadoMBVD_Mac">Habilitado</label>
                            </td>
                            <td >
                                <input type="checkbox" id="chkHabilitadoMBVD_Mac" onclick="evaluarCHKHabilitadoMBVD_Mac()" <c:if  test="${base.flagHabilitado}">checked=""</c:if> >
                                <label id="idHabilitadoMBVD_Mac" for="chkHabilitadoMBVD_Mac"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br>
                <div>
                    <button type="button" class="tdCent" id="btnGuardarMBVD_Mac" name="btnGuardarMBVD_Mac" >GUARDAR</button>&nbsp;&nbsp;
                    <button type="button" class="tdCent" id="btnRegresarMBVD_Mac" name="btnRegresarMBVD_Mac" >REGRESAR</button>&nbsp;  &nbsp;                              
                    <button type="button" class="tdCent" id="btnCancelarMBVD_Mac" name="btnCancelarMBVD_Mac" >CERRAR</button>
                </div>
            </div>
        </div>
    </div>
</div>
<input type="hidden" name="idFlujoMBVD_Mac" id="idFlujoMBVD_Mac" value="${flowExecutionUrl}" />

<div id="dialog-ConfirmaGuardarMBVD_Mac">
</div>
<div id="dialog-ConfirmaDarBajaMBVD_Mac">
</div>
<script type="text/javascript">
    inicializar_mac_mantenimientoBasesVentaDetalle();    
    $(document).ready(function(){
        after_ready_mac_mantenimientoBasesVentaDetalle();
        $("#txtDescripcionMBVD_Mac").focus();
    });
</script>
