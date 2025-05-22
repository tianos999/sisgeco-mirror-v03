<%-- 
    Document   : mac_mantenimientoLocalidadParametrosDetalle
    Created on : 18/02/2013, 03:12:43 PM
    Author     : test
--%>

<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="divMLPD_Mac">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">

            <%--<c:if test="${idCorrLocalidadParametro!='-1'}">--%>
            <c:if test="${tbLocalidadParametros!=null}">
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZAR LOCALIDAD PARAMETRO</p>
            </c:if>
            <%--<c:if test="${idCorrLocalidadParametro=='-1'}">--%>
            <c:if test="${tbLocalidadParametros==null}">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE LOCALIDAD PARAMETRO</p>
            </c:if>
            <hr /><div class="mensaje" id="mensajeMLPD_Mac"><span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR EL PARAMETRO</span></div><hr />
            <div class="w50" align="center">
                <br>                
                <table class="w100">
                    <thead>
                        <tr>
                            <th class="w50"></th>
                            <th class="w20"></th>
                            <th class="w20"></th>
                            <th class="w10"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>                            
                            <td>ID CORRELATIVO</td>
                            <td colspan="3">
                                <input type="text" class="txtLabel w50 tdIzq" disabled size="5" name="idCorrLocalidadMLPD_Mac" id="idCorrLocalidadMLPD_Mac" value='<c:out value="${tbLocalidadParametros.idCorrLocalidadParametro}" default="POR GENERAR"></c:out>'/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*) ID LOCALIDAD</td>
                            <td colspan="3">
                                <input type="text" id="txtIdLocalidadMLPD_Mac" name="txtIdLocalidadMLPD_Mac"  maxlength="4"  class="textUpper w15 tdCent" value='<c:out value="${tbLocalidadParametros.tbLocalidad.idCorrLocalidad}" default=""></c:out>' <c:if test="${tbLocalidadParametros!=null}">readonly=""</c:if>  <c:if test="${tbLocalidadParametros!=null}">disabled</c:if>/>
                                <input type="text" id="txtDesLocalidadMLPD_Mac" name="txtDesLocalidadMLPD_Mac" maxlength="10" readonly=""  class="textUpper w55" value='<c:out value="${tbLocalidadParametros.tbLocalidad.descripcionLocalidad}" default=""></c:out>'/>
                            </td>
                        </tr>      
                        <tr>
                            <th></th>
                            <th><strong>INICIO</strong></th>
                            <th><strong>FIN</strong></th>
                            <th></th>
                        </tr>                    
                        <tr>
                            <td>(*) HORARIO DE NEGOCIACION 01</td>
                            <td class="tdCent">
                                <input type="text" name="txtHorNeg01IniMLPD_Mac" id="txtHorNeg01IniMLPD_Mac" class="w80 textUpper" placeholder="hh:mm tt" 
                                       value='<fmt:formatDate type="time" value="${tbLocalidadParametros.horarioNegociacion01Inicio}" pattern="hh:mm a"></fmt:formatDate>' />
                            </td>
                            <td  class="tdCent"> 
                                <input type="text" name="txtHorNeg01FinMLPD_Mac" id="txtHorNeg01FinMLPD_Mac" class="w80 textUpper" placeholder="hh:mm tt"
                                       value='<fmt:formatDate type="time" value="${tbLocalidadParametros.horarioNegociacion01Fin}" pattern="hh:mm a"></fmt:formatDate>' />
                            </td>
                        </tr>                       
                        <tr>
                            <td>(*) HORARIO DE NEGOCIACION 02</td>
                            <td class="tdCent">
                                <input type="text" name="txtHorNeg02IniMLPD_Mac" id="txtHorNeg02IniMLPD_Mac" class="w80 textUpper" placeholder="hh:mm tt"
                                       value='<fmt:formatDate type="time" value="${tbLocalidadParametros.horarioNegociacion02Inicio}" pattern="hh:mm a"></fmt:formatDate>' /> 
                            </td>
                            <td class="tdCent">
                                <input type="text" name="txtHorNeg02FinMLPD_Mac" id="txtHorNeg02FinMLPD_Mac" class="w80 textUpper" placeholder="hh:mm tt"
                                       value='<fmt:formatDate type="time" value="${tbLocalidadParametros.horarioNegociacion02Fin}" pattern="hh:mm a"></fmt:formatDate>' />
                            </td>
                        </tr>                       
                        <tr>
                            <td>(*) HORARIO DE INSPECCION 01</td>
                            <td class="tdCent">
                                <input type="text" name="txtHorIns01IniMLPD_Mac" id="txtHorIns01IniMLPD_Mac" class="w80 textUpper" placeholder="hh:mm tt"
                                       value='<fmt:formatDate type="time" value="${tbLocalidadParametros.horarioInspeccion01Inicio}" pattern="hh:mm a"></fmt:formatDate>' />
                            </td>
                            <td class="tdCent">
                                <input type="text" name="txtHorIns01FinMLPD_Mac" id="txtHorIns01FinMLPD_Mac" class="w80 textUpper" placeholder="hh:mm tt"
                                       value='<fmt:formatDate type="time" value="${tbLocalidadParametros.horarioInspeccion01Fin}" pattern="hh:mm a"></fmt:formatDate>' />
                            </td>
                        </tr>                       
                        <tr>
                            <td>(*) HORARIO DE INSPECCION 02</td>
                            <td class="tdCent">
                                <input type="text" name="txtHorIns02IniMLPD_Mac" id="txtHorIns02IniMLPD_Mac" class="w80 textUpper" placeholder="hh:mm tt"
                                       value='<fmt:formatDate type="time" value="${tbLocalidadParametros.horarioInspeccion02Inicio}" pattern="hh:mm a"></fmt:formatDate>' />
                            </td>
                            <td class="tdCent">
                                <input type="text" name="txtHorIns02FinMLPD_Mac" id="txtHorIns02FinMLPD_Mac" class="w80 textUpper" placeholder="hh:mm tt"
                                       value='<fmt:formatDate type="time" value="${tbLocalidadParametros.horarioInspeccion02Fin}" pattern="hh:mm a"></fmt:formatDate>' />
                            </td>
                        </tr> 
                        <tr>
                            <td>(*) INTERVALO NEGOCIACIONES</td>
                            <td class="tdCent">
                                <input type="text" name="txtIntNegMLPD_Mac" id="txtIntNegMLPD_Mac" maxlength="4" class="w80 textUpper tdCent" 
                                       value='<c:out value="${tbLocalidadParametros.intervaloNegociaciones}" default=""></c:out>' onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                            <td class="tdIzq">(Minutos)</td>
                        </tr>                       
                        <tr>
                            <td>(*) INTERVALO INSPECCIONES</td>
                            <td class="tdCent">
                                <input type="text" name="txtIntInsMLPD_Mac" id="txtIntInsMLPD_Mac" maxlength="4" class="w80 textUpper tdCent" 
                                       value='<c:out value="${tbLocalidadParametros.intervaloInspecciones}" default=""></c:out>' onkeydown="return permiteOnkeyDown(event, 'num');"/>                                
                            </td>
                            <td class="tdIzq">(Minutos)</td>
                        </tr>    

                        </tbody>
                </table>
                <br>
                <div align="center">
                    <button type="button" class="tdCent" id="btnGuardarMLPD_Mac" name="btnGuardarMLPD_Mac" >GUARDAR</button>&nbsp;&nbsp;
                    <button type="button" class="tdCent" id="btnRegresarMLPD_Mac" name="btnRegresarMLPD_Mac" >REGRESAR</button>&nbsp;  &nbsp;                              
                    <button type="button" class="tdCent" id="btnCancelarMLPD_Mac" name="btnCancelarMLPD_Mac" >CERRAR</button>
                </div>
            </div>
        </div>
    </div>
</div>
<input type="hidden" name="idFlujoMLPD_Mac" id="idFlujoMLPD_Mac" value="${flowExecutionUrl}" />

<div id="dialog-ConfirmaGuardarMLPD_Mac">
</div>
<script type="text/javascript">    
    $(document).ready(function(){
        inicializar_mac_mantenimientoLocalidadParametrosDetalle(${listaLocalidad},${listaIdLocalidad});
    });    
</script>