<%-- 
    Document   : mac_ventaAguaConsultarRecuperoPendiente
    Created on : 03/06/2013, 04:32:56 PM
    Author     : pjatoche
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%--<jsp:useBean id="recupero" scope="page" class="pojo.TableBeanBinding_RecuperosPendientes" ></jsp:useBean>--%>
<div id="divPadreVACRP_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTA DE VENTA DE AGUA POTABLE AL CR&Eacute;DITO PENDIENTE</p>
            <div class="w100">
                <table class="w100">                    
                    <tbody>
                        <tr>
                            <td colspan="2" class="w100 tdCent lblInfo lblBold" id="mensajeVACRP_Mac">
                                <c:if test="${listaRecuperos.isEmpty()}">
                                    NO EXISTEN RECUPEROS PENDIENTES
                                </c:if>
                            </td>
                        </tr>
                        <tr>
                            <td class="w50 tdIzq">&emsp;${usuarioDescProvincia} - ${usuarioZonal}</td>
                            <td class="w50 tdDer"><button id="btnNuevoVACRP_Mac">BUSCAR TODOS</button> &emsp;</td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <div>
                <table border="1" id="tablaVACRP_Mac" >
                    <thead>
                        <tr>
                            <th>codigoVenta</th>
                            <th>numSolicitud</th>
                            <th>numInscripcion</th>
                            <th>idProvincia</th>
                            <th>descProvincia</th>
                            <th>idDistrito</th>
                            <th>descDistrito</th>
                            <th>cantidad</th>
                            <th>precioM3</th>
                            <th>idConcepto</th>
                            <th>descConcepto</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="recupero" items="${listaRecuperos}" >
                            <tr>
                                <td>${recupero.idCorrCompraVales}</td>
                                <td>${recupero.numSolicitud}</td>
                                <td>${recupero.numInscripcion}</td>
                                <td>${recupero.idProvincia}</td>
                                <td>${recupero.descProvincia}</td>
                                <td>${recupero.idDistrito}</td>
                                <td>${recupero.descDistrito}</td>
                                <td>${recupero.cantidadM3}</td>
                                <td>${recupero.precioM3}</td>
                                <td>${recupero.idConcepto}</td>
                                <td>${recupero.descConcepto}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div id="ptablaVACRP_Mac"></div>
            </div>  
        </div>   
    </div>   
    <input type="hidden" id="txtHFlujoVACRP_Mac" value="${flowExecutionUrl}"/>
</div>
<script type="text/javascript">
    $(document).ready(function(){                          
        inicializar_mac_ventaAguaConsultarRecuperoPendiente();
    });
</script>