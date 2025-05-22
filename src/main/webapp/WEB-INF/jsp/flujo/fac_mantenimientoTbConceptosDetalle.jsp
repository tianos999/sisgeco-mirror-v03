    <%-- 
    Document   : fac_mantenimientoTbCargo
    Created on : 2012, 04:58:09 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div id="divPadreMTbC_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE CONCEPTO</p>        
            <hr/>        
            <div id="mensajeMTbCD_Fac" class="mensaje">
                <span class="lbinfo">EDITE Y GUARDE EL CONCEPTO</span>
            </div>
            <hr/>
            <br/> 
            <div class="w40">
                <table cellspacing="5" class="w100">
                    <thead>
                        <tr>
                            <th class="w40"></th>
                            <th class="w60"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>CONCEPTO</td>
                            <td>
                                <input id="txtIdConceptoMTbCD_Fac" name="txtIdConceptoMTbCD_Fac" class="w40" disabled value="<c:if test="${concepto != null}">${concepto.idConcepto}</c:if> <c:if test="${concepto eq null}" >Por Generar</c:if>" >
                            </td>
                        </tr>
                        <tr>
                            <td>DESCRIPCI&Oacute;N(*)</td>
                            <td>

                                <textarea id="txtDescMTbCD_Fac" name="txtIdDescMTbCD_Fac" rows="1" class="w100 textUpper"><c:out value="${concepto.descripcion}"></c:out></textarea>
                            </td>
                        </tr>
                        <tr>
                            <td>MONTO(*)</td>
                            <td>
                                <input id="txtMontoMTbCD_Fac" name="txtMontoMTbCD_Fac" value="<c:out value="${concepto.monto}"></c:out>" class="w40" maxlength="7">
                            </td>
                        </tr>
                        <tr>
                            <td>IMPONIBLE</td>
                            <td>
                                <input type="checkbox" id="chkImponibleMTbCD_Fac" <c:if test="${concepto.imponible}"> checked </c:if> >
                                <label id="lblImponibleMTbCD_Fac" for="chkImponibleMTbCD_Fac"><c:if test="${concepto eq null}">NO</c:if><c:if test="${concepto ne null}"><c:if test="${concepto.imponible}">SI</c:if><c:if test="${not concepto.imponible}">NO</c:if></c:if></label>
                            </td>
                        </tr>
                        <tr>
                            <td>MONTO DEPENDIENTE</td>
                            <td>
                                <input type="checkbox" id="chkMontoDepMTbCD_Fac" <c:if test="${concepto.montoDependeFacturacion}"> checked </c:if>>
                                <label id="lblMontoDepMTbCD_Fac" for="chkMontoDepMTbCD_Fac"><c:if test="${concepto eq null}">NO</c:if><c:if test="${concepto ne null}"><c:if test="${concepto.montoDependeFacturacion}">SI</c:if><c:if test="${not concepto.montoDependeFacturacion}">NO</c:if></c:if></label>
                            </td>
                        </tr>
                        <tr>
                            <td>LIQUIDABLE</td>                            
                            <td>
                                <input type="checkbox" id="chkLiquidableMTbCD_Fac" <c:if test="${concepto.liquidable}"> checked </c:if>>
                                <label id="lblLiquidableMTbCD_Fac" for="chkLiquidableMTbCD_Fac"><c:if test="${concepto eq null}">NO</c:if><c:if test="${concepto ne null}"><c:if test="${concepto.liquidable}">SI</c:if><c:if test="${not concepto.liquidable}">NO</c:if></c:if></label>
                            </td>
                        </tr>                        
                    </tbody>
                </table>
            </div>
            <br/>
            <div>
                <button id="btnGuardarMTbCD_Fac">GUARDAR</button>
                <button id="btnHabilitarMTbCD_Fac"><c:if test="${concepto eq null}">DESHABILITAR</c:if><c:if test="${concepto ne null}"><c:if test="${concepto.flagHabilitado}">DESHABILITAR</c:if><c:if test="${not concepto.flagHabilitado}">HABILITAR</c:if></c:if></button>
                <button id="btnRegresarMTbCD_Fac">REGRESAR</button>                
            </div>
        </div>
        <input type="hidden" id="txtHFlujoMTbCD_Fac" name="txtHFlujoMTbCD_Fac" value="${flowExecutionUrl}"/>
        <div id="dialog-guardarMTbCD_Fac"></div>
        <div id="dialog-habilitarMTbCD_Fac">  <br/><br/>            
            <div id="mensajeDivhabilitarMTbCD_Fac" align="center">                
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        var nuevo = <c:if test="${concepto eq null}">true;</c:if> <c:if test="${concepto ne null}">false;</c:if>
        var habilitado = <c:if test="${concepto eq null}">true;</c:if><c:if test="${concepto ne null}"><c:if test="${concepto.flagHabilitado}">true;</c:if><c:if test="${not concepto.flagHabilitado}">false;</c:if></c:if>
        inicia_fac_mantenimientoTbConceptosDetalle(nuevo, habilitado);        
    });        
</script>

