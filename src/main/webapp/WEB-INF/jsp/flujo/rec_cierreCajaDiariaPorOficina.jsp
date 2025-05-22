<%-- 
    Document   : rec_cierreCajaDiariaPorOficina
    Created on : 2012, 09:20:15 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%--<jsp:useBean id="cierreCaja" scope="request" class="pojo.CierreCajaDiario"></jsp:useBean>--%>
<c:set var="error" value="${mensaje!= null? true:false}" ></c:set>
    <div id="divPadreCCDO_Rec">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">CIERRE DE CAJA DIARIO - OFICINA</p>        
                <hr/>        
                <div id="mensajeCCDO_Rec" class="mensaje">
                <c:if test="${error eq true}">
                    <span class="lbFracaso">${mensaje}</span>
                </c:if>                
                <c:if test="${error ne true}">
                    <c:if test="${cierreCaja.mensajeAlert eq null}">
                        <c:if test="${cierreCaja.cerrada eq true}">
                            <span class="lbinfo">YA HA REALIZADO EL DE CIERRE DE CAJA DE HOY, PUEDE VISUALIZAR LOS REPORTES</span>
                        </c:if>
                        <c:if test="${cierreCaja.cerrada ne true}">
                            <span class="lbinfo">VERIFIQUE LO RECAUDADO CON LOS MONTOS DEL SISTEMA PARA CERRAR CAJA</span>                        
                        </c:if>                    
                    </c:if>
                    <c:if test="${cierreCaja.mensajeAlert ne null}">
                        <span class="lbFracaso">${cierreCaja.mensajeAlert}</span>                       
                    </c:if>        
                </c:if>        
            </div>
            <hr/> 
            <br/>
            <c:if test="${error ne true}">
                <div class="w100">
                    <table class="w95" border="0">
                        <thead>
                            <tr>
                                <th class="w50"></th>
                                <th class="w30"></th>
                                <th class="w20"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>
                                    SUPERVISOR:
                                    <label id="lblDniCCDO_Rec" class="txtLabel">
                                        ${cierreCaja.supervisor.dniSupervisor}
                                    </label>-
                                    <label id="lblNombresCCDO_Rec" class="txtLabel">
                                        ${cierreCaja.supervisor.nombres}
                                    </label>
                                </td>
                                <td>                                    
                                    OFICINA:
                                    <label id="lblDniCCDO_Rec" class="txtLabel">
                                        ${cierreCaja.supervisor.oficinaRecaudacion.idOficinaRecaudacion}
                                    </label>-
                                    <label id="lblNombresCCDO_Rec" class="txtLabel">
                                        ${cierreCaja.supervisor.oficinaRecaudacion.descirpcion}
                                    </label>
                                </td>
                                <td>
                                    FECHA CIERRE:
                                    <label id="lblDniCCDO_Rec" class="txtLabel">
                                        ${cierreCaja.fecha}                                        
                                    </label>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <br/>

                <div class="w90 tdCent">
                    <div class="tdIzq">
                        <strong>
                            INGRESOS POR RECAUDACI&Oacute;N DE PENSIONES
                        </strong>
                    </div>
                    <hr/>
                    <div class="tdCent">
                        <table class="w95 center">
                            <thead>
                                <tr>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody>                                
                                <tr>
                                    <td class="tdIzq">Cantidad:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.cantRecibosPensiones}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.montoRecibosPensiones}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.subTotalRecibosPensiones}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetPenCCDO_Rec">ver detalle</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div> 
                </div>
                <br/>
                <div class="w90 tdCent">
                    <div class="tdIzq">
                        <strong>
                            INGRESOS POR RECAUDACI&Oacute;N DE NOTAS
                        </strong>
                    </div>
                    <hr/>
                    <div class="tdCent">
                        <table class="w95 center">
                            <thead>
                                <tr>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody>                                
                                <tr>
                                    <td class="tdIzq">Cantidad:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.cantRecibosNotas}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.montoRecibosNotas}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.subTotalRecibosNotas}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetNotaCCDO_Rec">ver detalle</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                     
                </div>
                <br/>
                <div class="w90 tdCent">
                    <div class="tdIzq">
                        <strong>
                            INGRESOS POR RECAUDACI&Oacute;N DE COLATERALES
                        </strong> 
                    </div>
                    <hr/>
                    <div class="tdCent">
                        <table class="w95 center">
                            <thead>
                                <tr>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody> 
                                <tr>
                                    <td ></td>
                                    <td class="tdCent">Recibos"B"</td>
                                    <td class="tdCent">Recibos"F"</td>
                                    <td class="tdCent">Total</td>
                                    <td ></td>
                                    <td ></td>
                                    <td></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Cantidad:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.cantRecibosColateralB}</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.cantRecibosColateralF}</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;=</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.cantRecibosColateralB + cierreCaja.cantRecibosColateralF}</label></td>         
                                    <td ></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.montoRecibosColateralB}</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.montoRecibosColateralF}</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;=</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.subTotalRecibosColateral}</label></td>                                     
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.subTotalRecibosColateral}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetColCCDO_Rec">ver detalle</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                     
                </div>
                <br/>
                <div class="w90 tdCent">
                    <div class="tdIzq">
                        <strong>
                            INGRESOS POR RECAUDACI&Oacute;N DE RECIBOS EN SANEAMIENTO
                        </strong>
                    </div>
                    <hr/>
                    <div class="tdCent">
                        <table class="w95 center">
                            <thead>
                                <tr>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody>                                
                                <tr>
                                    <td class="tdIzq">Cantidad:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.cantRecibosSaneados}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.montoRecibosSaneados}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.subTotalRecibosSaneados}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetRecSanCCDO_Rec">ver detalle</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                     
                </div>
                <br>
                <div class="w90 tdCent">
                    <div class="tdIzq">
                        <strong>
                            INGRESOS POR RECAUDACI&Oacute;N DE NOTAS DE COBRANZA
                        </strong>
                    </div>
                    <hr/>
                    <div class="tdCent">
                        <table class="w95 center">
                            <thead>
                                <tr>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody>                                
                                <tr>
                                    <td class="tdIzq">Cantidad:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.cantNotasCobranza}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.montoNotasCobranza}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.subTotalNotasCobranza}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetNotCobCCDO_Rec">ver detalle</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                     
                </div>
                <br>
                <div class="w90 tdCent">
                    <div class="tdIzq">
                        <strong>
                            INGRESOS POR RECAUDACI&Oacute;N DE COMPROBANTES ELECTR&Oacute;NICOS
                        </strong>
                    </div>
                    <hr/>
                    <div class="tdCent">
                        <table class="w95 center">
                            <thead>
                                <tr>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody>                                
                                <tr>
                                    <td class="tdIzq">Cantidad:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.cantComprobantesElectronicos}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.montoComprobantesElectronicos}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${cierreCaja.subTotalComprobantesElectronicos}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetComprElectrCCDO_Rec">ver detalle</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                     
                </div>
                <br>
                <div class="w90">
                    <hr>
                    <hr>
                    <div>
                        <table class="w95 center">
                            <thead>
                                <tr>
                                    <th class="w65"></th>
                                    <th class="w15"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody>                                
                                <tr>
                                    <td class="tdDer">TOTAL DE RECAUDACI&Oacute;N EN EL D&Iacute;A (S/):</td>
                                    <td class="tdDer "><label class="txtLabel txtW12">${cierreCaja.totalRecaudacion}</label></td>
                                    <td class="tdCent"></td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                <br/>
                <br/>
                <div>                                    
                    <c:if test="${cierreCaja.cerrada ne true}">
                        <button id="btnCerrarCajaCCDO_Rec" >CERRAR OFICINA</button>&nbsp;&nbsp;
                    </c:if>      
                    <button id="btnImprimirCCDO_Rec" >IMPRIMIR</button>&nbsp;&nbsp;
                    <button id="btnCancelarCCDO_Rec" >CERRAR</button>
                </div>
            </c:if>  
            <!--            <button id="btnRecargarCCDO_Rec" >RECARGAR</button>-->
            <input type="hidden" id="txtHIdOficinaCCDO_Rec" value="${cierreCaja.supervisor.oficinaRecaudacion.idOficinaRecaudacion}"/>
            <input type="hidden" id="txtHFechaCCDO_Rec" value="${cierreCaja.fecha}"/>

            <input type="hidden" id="idFlujoCCDO_Rec" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<div id="dialog-cerrarCajaDiariaCCDO_Rec"></div>
<div id="dialog-cerrarVentanaCCDO_Rec"></div>
<script type="text/javascript">
    $(document).ready(function(){
        var cerrado = <c:out value="${cierreCaja.cerrada}" default="false"></c:out>;
        inicializar_rec_cierreCajaDiariaPorOficina(cerrado);
        
        $("#btnRecargarCCDO_Rec").click(function(){
            cargaDinamicoComercial($("#idFlujoCCDO_Rec").val(),"recargar","#divPadreCCDO_Rec"); 
        });
    });
</script>