<%@page contentType="text/html" pageEncoding="utf-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<div id="divPadreMAS_Com" class="toggler" >
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all" id="tituloCabeceraMAS_Com">SOLICITUDES MOSTRADAS DESDE EL &Aacute;REA DE ${area.descripcion}</p>
        <table>
            <tr>
                <td colspan="5" class="tdCent">
                    INGRESE N&Uacute;MERO DE SOLICITUD &nbsp;
                    <input id="txtNumSolMAS_Com" type="text" maxlength="12" size="25" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" />
                    <button type="button" id="btnBuscarSolMAS_Com" >BUSCAR</button>
                </td>
            </tr>
            <tr>
                <td class="tdCent">(*) PROVINCIA</td>
                <td class="tdCent">(*) DISTRITO</td>
                <td class="tdCent">DESDE</td>
                <td class="tdCent">HASTA</td>
                <td class="tdCent"><input type="checkbox" id="chkBuscarTodasAreasMAS_Com" name="chkBuscarTodasAreasMAS_Com"/><label for="chkBuscarTodasAreasMAS_Com"> TODAS LAS &Aacute;REAS</label></td>
            </tr>
            <tr>
                <td>
                    <input type="text"  id="txtIdProvincia_MAS_Com" name="txtIdProvincia_MAS_Com" size="5" class="tdCent"/>
                    <input type="text"  id="txtDescProvincia_MAS_Com" name="txtDescProvincia_MAS_Com" size="15" readonly />
                </td>
                <td>
                    <input type="text"  id="txtIdDistrito_MAS_Com" name="txtIdDistrito_MAS_Com" size="5" class="tdCent"/>
                    <input type="text"  id="txtDescDistrito_MAS_Com" name="txtDescDistrito_MAS_Com" size="15" readonly />
                </td>
                <td>
                    <input type="text" id="txtFechaInicial_MAS_Com" size="10">
                </td>
                <td>
                    <input type="text" id="txtFechaFinal_MAS_Com" size="10">
                </td>
                <td>
                    <button type="button" id="btnBuscarTodosMAS_Com" >BUSCAR SOLICITUDES</button>
                </td>
            </tr>
        </table>
        <!--        <div class="tdCent h30px">
        
                    
                </div>-->
        <hr><div id="mensajeMAS_Com" style="vertical-align: middle;height: auto;display:inline-table">
            <%--<c:if test="${solicitudesPendientes.size()>0}"> --%>               
            <span class="lbinfo center">INGRESE N&Uacute;MERO DE SOLICITUD PARA BUSCAR O INGRESE PAR&Aacute;METROS DE B&uacute;SQUEDA</span>
            <%--</c:if>
        <c:if test="${solicitudesPendientes.size()==0}">
            <span class="lbinfo2">NO EXISTEN SOLICITUDES PENDIENTES</span>
        </c:if>--%>
        </div><hr>
        <br>
        <table id="listSolPen_Com">
            <!--<thead>
                <tr>
                    <th>id</th>
                    <th>estadoTiempoAtencion</th>
                    <th>acc</th>
                    <th>numInscripcion</th>
                    <th>tiempoAtencionCola</th>
                    <th>fechaRegistro</th>
                    <th>fechaSeguimiento</th>
                    <th>fechaVencimientoSolicitud</th>
                    <th>serviciosSolicitados</th>
                    <th>serviciosSolicitadosCompleto</th>
                    <th>idAreaActualTDesc</th>
                    <th>tareaAreaActual</th>
                    <th>idAreaSiguienteTDesc</th>
                    <th>tareaAreaSiguiente</th>
                    <th>descEstadoDocumento</th>
                    <th>codigo</th>
                </tr>
            </thead>            
            <tbody><!--
                <%--<c:set value="0000000000" var="pad"></c:set>
                <c:forEach items="${solicitudesPendientes}" var="solpen">
                    <tr>
                        <td>${solpen.numSolicitud}</td>
                        <td>${solpen.estadoTiempoAtencion}</td>
                        <td>                            
                            <c:set value="${pad}${solpen.numSolicitud}" var="order"></c:set>
                            <c:set value="${fn:substring(order,fn:length(order)-10,fn:length(order))}" var="order"></c:set>

                            <c:if test="${solpen.estadoTiempoAtencion==3}">
                                <c:set value="btnTr5" var="estilo"></c:set>
                            </c:if>
                            <c:if test="${solpen.estadoTiempoAtencion==2}">
                                <c:set value="btnTr4" var="estilo"></c:set>
                            </c:if>
                            <c:if test="${solpen.estadoTiempoAtencion==1}">
                                <c:set value="btnTr" var="estilo"></c:set>
                            </c:if>

                            <input type='button' style="cursor: pointer" class='${estilo}' id="btnDetalleMAS_Com_${order}"  onclick='siguienteMAS_Com(${solpen.numSolicitud});' value='${solpen.numSolicitud}'>
                        </td>
                        <td>${solpen.numInscripcion}</td>
                        <td>${solpen.tiempoAtencionCola}</td>
                        <td>${solpen.idAreaActualTDesc}</td>
                        <td>${solpen.tareaAreaActual}</td>
                        <td>${solpen.fechaRegistro}</td>
                        <td>${solpen.fechaSeguimiento}</td>
                        <td>${solpen.fechaVencimientoSolicitud}</td>
                        <td>${solpen.tareaAreaSiguiente}</td>
                        <td>
                            <button class='btnatend' id="btnAtenderMAS_Com_${solpen.numSolicitud}" type='button' onclick='atenderMAS_Com(${solpen.numSolicitud});'><img src='resources/imagenes/page-next.png' alt="->"/></button>
                        </td>
                    </tr>
                </c:forEach>--%>-->
            <!--</tbody>-->
        </table>
        <div id="plistSolPen_Com"></div>
        <input type="hidden" id="txtHFlujoMAS_Com" name="txtHFlujoMAS_Com" value="${flowExecutionUrl}"/>
        <input type="hidden" id="txtHIdAreaMAS_Com" name="txtHIdAreaMAS_Com" value="${idArea}"/>   
        <input type="hidden" id="txtHnumSolMAS_Com" name="txtHnumSolMAS_Com" value="${numSol}"/>   
        
        <input type="hidden" id="txtHIdProvinciaMAS_Com" name="txtHIdProvinciaMAS_Com" value="${idProvincia}"/>
        <input type="hidden" id="txtHdescProvinciaMAS_Com" name="txtHdescProvinciaMAS_Com" value="${descProvincia}"/>
        <input type="hidden" id="txtHIdDistritoMAS_Com" name="txtHIdDistritoMAS_Com" value="${idDistrito}"/>
        <input type="hidden" id="txtHdescDistritoMAS_Com" name="txtHdescDistritoMAS_Com" value="${descDistrito}"/>
        <input type="hidden" id="txtHfechaInicialMAS_Com" name="txtHfechaInicialMAS_Com" value="${fechaInicial}"/>
        <input type="hidden" id="txtHfechaFinalMAS_Com" name="txtHfechaFinalMAS_Com" value="${fechaFinal}"/>
    </div>
</div>
<script type="text/javascript">
    var listaProvincias =${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    inicializar_cat_monitorear_avance_solicitudes(${idArea}, "${solpen.numSolicitud}");
    $(document).ready(function () {
        after_ready_cat_monitorear_avance_solicitudes();
    });
</script>