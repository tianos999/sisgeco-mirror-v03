<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="error" value="${mensaje!= null? true:false}" ></c:set>
    <div id="divPadreRCDCAJERO_Rec">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">REAPERTURA DE CAJA - RECAUDADOR</p>        
                <hr/>        
                <div id="mensajeRCDCAJERO_Rec" class="mensaje">
                <c:if test="${error eq true}">
                    <span class="lbFracaso">${mensaje}</span>
                </c:if>
                <c:if test="${error ne true}">
                    <c:if test="${reaperturaCaja.mensajeAlert eq null}">
                        <c:if test="${reaperturaCaja.cajaCerrada eq true}">
                            <span class="lbinfo">YA HA REALIZADO EL CIERRE DE CAJA DE HOY, PUEDE VISUALIZAR LOS REPORTES</span>
                        </c:if>
                        <c:if test="${reaperturaCaja.cajaCerrada ne true}">
                            <span class="lbinfo">VERIFIQUE LO RECAUDADO CON LOS MONTOS DEL SISTEMA PARA CERRAR CAJA</span>                        
                        </c:if>                    
                    </c:if>
                    <c:if test="${reaperturaCaja.mensajeAlert ne null}">
                        <span class="lbFracaso">${reaperturaCaja.mensajeAlert}</span>                       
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
                                    RECAUDADOR:
                                    <label id="lblDniRCDCAJERO_Rec" class="txtLabel">
                                        ${reaperturaCaja.recaudador.dni}
                                    </label>-
                                    <label id="lblNombresRCDCAJERO_Rec" class="txtLabel">
                                        ${reaperturaCaja.recaudador.nombres}
                                    </label>
                                </td>
                                <td>
                                    OFICINA:
                                    <label id="lblDniRCDCAJERO_Rec" class="txtLabel">
                                        ${reaperturaCaja.recaudador.oficinaRecaudacion.idOficinaRecaudacion}
                                    </label>-
                                    <label id="lblNombresRCDCAJERO_Rec" class="txtLabel">
                                        ${reaperturaCaja.recaudador.oficinaRecaudacion.descirpcion}
                                    </label>
                                </td>
                                <td>
                                    FECHA CIERRE:
                                    <label id="lblFechaRCDCAJERO_Rec" class="txtLabel">
                                        ${reaperturaCaja.fecha}                                        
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
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.cantRecibosPensiones}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.montoRecibosPensiones}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.subTotalRecibosPensiones}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetPenRCDCAJERO_Rec">ver detalle</button>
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
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.cantRecibosNotas}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.montoRecibosNotas}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.subTotalRecibosNotas}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetNotaRCDCAJERO_Rec">ver detalle</button>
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
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.cantRecibosColateralB}</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.cantRecibosColateralF}</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;=</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.cantRecibosColateralB + reaperturaCaja.cantRecibosColateralF}</label></td>         
                                    <td ></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.montoRecibosColateralB}</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.montoRecibosColateralF}</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;=</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.subTotalRecibosColateral}</label></td>                                     
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.subTotalRecibosColateral}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetColRCDCAJERO_Rec">ver detalle</button>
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
                    <hr>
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
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.cantRecibosSaneados}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.montoRecibosSaneados}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.subTotalRecibosSaneados}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetRecSanRCDCAJERO_Rec">ver detalle</button>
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
                                    <th class="w15"></th>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody> 
                                <tr>
                                    <td class="tdIzq">Cantidad:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.cantNotasCobranza}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.montoNotasCobranza}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.subTotalNotasCobranza}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetNotCobRCDCAJERO_Rec">ver detalle</button>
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
                                    <th class="w15"></th>
                                    <th class="w10"></th>
                                    <th class="w15"></th>
                                    <th class="w15"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody> 
                                <tr>
                                    <td class="tdIzq">Cantidad:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.cantComprobantesElectronicos}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdIzq">Monto:</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.montoComprobantesElectronicos}&nbsp;&nbsp;&nbsp;&nbsp;</label></td>
                                    <td class="tdDer">Sub Total (S/):</td>
                                    <td class="tdDer"><label class="txtLabel txtW12">${reaperturaCaja.subTotalComprobantesElectronicos}</label></td>
                                    <td class="tdCent">
                                        <button type="button" id="btnDetComprobElectrRCDCAJERO_Rec">ver detalle</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                     
                </div>
                <br/>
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
                                    <td class="tdDer "><label class="txtLabel txtW12">${reaperturaCaja.totalRecaudacion}</label></td>
                                    <td class="tdCent"></td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                <br/>
                <br/>
                <div>                                    
                    <c:if test="${reaperturaCaja.cajaCerrada eq true}">
                        <button id="btnReaperturarCajaRCDCAJERO_Rec" >REAPERTURAR CAJA</button>&nbsp;&nbsp;
                    </c:if>
                    <button id="btnCancelarRCDCAJERO_Rec" >CERRAR</button>
                </div>
            </c:if> 
            <input type="hidden" id="idFlujoRCDCAJERO_Rec" value="${flowExecutionUrl}">
            <input type="hidden" id="txtHFechaRCDCAJERO_Rec" value="${reaperturaCaja.fecha}">
        </div>
    </div>
</div>
<div id="dialog-reaperturarCajaDiariaRCDCAJERO_Rec_Rec"></div>
<div id="dialog-cerrarVentanaRCDCAJERO_Rec"></div>
<script type="text/javascript">
    $(document).ready(function(){
        var isCajaCerrada = <c:out value="${reaperturaCaja.cajaCerrada}" default="false"></c:out>;
        inicializar_rec_reaperturaCajaDiariaPorCajero(isCajaCerrada);
        
        $("#btnRecargarRCDCAJERO_Rec").click(function(){
            cargaDinamicoComercial($("#idFlujoRCDCAJERO_Rec").val(),"recargar","#divPadreRCDCAJERO_Rec"); 
        });
    });
</script>