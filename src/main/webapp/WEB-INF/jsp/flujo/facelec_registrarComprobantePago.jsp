<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<div id="divRegCompPago_FACELECT">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <form id="formRCP_FACELECT">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR COMPROBANTE DE PAGO ELECTRONICO</p>
                <hr/>
                <div  class="tdCent tdBot h20px mensaje" id="mensajeRCP_FACELECT"></div>
                <span class="lblInfo">EL COMPROBANTE SE REGISTRAR&Aacute; EN ${provincia} - ${distrito}</span>
                <hr />
                <!-- <br/>-->

                <div id="tabsRCP_FACELECTDatosIniciales">                    
                    <div class="w100 tdCent">
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w20"></th>
                                    <th class="w20"></th>
                                    <th class="w60"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr id="trNumSolicitudRCP_FACELECT">
                                    <td class="tdIzq">(*)N&Uacute;MERO DE SOLICITUD</td>
                                    <td colspan="2" class="tdIzq w100">
                                        <input type="text" id="txtNumSolicitudRCP_FACELECT" name="txtNumSolicitudRCP_FACELECT" value="${numSolicitud}" readonly class="w40" >
                                    </td>   
                                </tr>
                                <tr>
                                    <td class="tdIzq">(*)TIPO DE COMPROBANTE</td>
                                    <td colspan="2" class="tdIzq w100">
                                        <input type="text" id="txtIdTipoComRCP_FACELECT" name="txtIdTipoComRCP_FACELECT" class="w5" >
                                        <input type="text" id="txtDescTipoComRCP_FACELECT" name="txtDescTipoComRCP_FACELECT" class="w70" readonly>
                                    </td>
                                </tr>
                                <tr id="trDocumModRCP_FACELECT">
                                    <td class="tdIzq">(*)DOCUMENTO QUE MODIFICA (B&Uacute;SQ.AVANZ.F3)</td>
                                    <td class="tdIzq">
                                        <input type="text"  placeholder="Serie" id="txtSerieModRCP_FACELECT"  name="txtSerieModRCP_FACELECT" class="w30 textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car')" maxlength="4" >
                                        <input type="text"  placeholder="N&Uacute;MERO" id="txtNumModRCP_FACELECT" name="txtNumModRCP_FACELECT" class="w45" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="8">
                                    </td>
                                    <td class="tdIzq">
                                        <button type="button" id="btnBuscarDocModRCP_FACELECT" name="btnBuscarDocModRCP_FACELECT" class="w18" >BUSCAR</button>
                                        <input type="text" id="txtClienteDocModRCP_FACELECT" name="txtClienteDocModRCP_FACELECT" class="w65" readonly />
                                    </td>
                                </tr>
                                <tr id="trTipoOperacionRCP_FACELECT">
                                    <td class="tdIzq">(*)TIPO DE OPERACI&Oacute;N</td>
                                    <td colspan="2" class="tdIzq w100">
                                        <input type="text" id="txtIdTipoOpeRCP_FACELECT" name="txtIdTipoOpeRCP_FACELECT" class="w5 textUpper" >
                                        <input type="text" id="txtDescTipoOpeRCP_FACELECT" name="txtDescTipoOpeRCP_FACELECT" class="w70" readonly>
                                    </td>
                                </tr>
                                <tr id="trTipoNotaRCP_FACELECT">
                                    <td class="tdIzq">(*)MOTIVO DE NOTA</td>
                                    <td colspan="2" class="tdIzq w100">
                                        <input type="text" id="txtIdMotNotaRCP_FACELECT" name="txtIdMotNotaRCP_FACELECT" class="w5 textUpper" >
                                        <input type="text" id="txtDescMotNotaRCP_FACELECT" name="txtDescMotNotaRCP_FACELECT" class="w70" readonly>
                                    </td>
                                </tr>
                                <tr id="trSuministroRCP_FACELECT">
                                    <td class="tdIzq">SUMINISTRO</td>
                                    <td colspan="2" class="tdIzq w100">
                                        <input type="text" id="txtNumInscripcionRCP_FACELECT" name="txtNumInscripcionRCP_FACELECT" size="15" maxlength="9"  class="tdCent w70" value="${suministro}" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                                        <button type="button" id="btnBuscarSuministroRCP_FACELECT" name="btnBuscarSuministroRCP_FACELECT" >BUSCAR</button>
                                    </td>
                                </tr>
                                <tr id="trRetencionFormaPagoRCP_FACELECT">
                                    <td>
                                        <input type="checkbox" id="chkdetraccionRCP_FACELECT" name="chkdetraccionRCP_FACELECT" value="0" /><label for="chkdetraccionRCP_FACELECT"> SUJETO A DETRACCIÓN</label>
                                    </td>
                                    <td>        
                                        <input type="checkbox" id="chkpagocreditoRCP_FACELECT" name="chkpagocreditoRCP_FACELECT" value="0" /><label for="chkpagocreditoRCP_FACELECT"> PAGO AL CRÉDITO</label>
                                    </td>
                                    <td id="td_FechaVencimientoRCP_FACELECT">FECHA DE VENCIMIENTO&nbsp;<input style="width: 60px;" id="txt_FechaVencimientoRCP_FACELECT" type="text" readonly="" /></td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                    
                    <br>
                    <div id="tabsRCP_FACELECT" class="h380px w95" >
                        <ul>
                            <li><a id="tServRCP_FACELECT" href="#tabsServRCP_FACELECT">Detalle</a></li>                    
                            <li><a id="tSoliRCP_FACELECT" href="#tabsSoliRCP_FACELECT">Solicitante</a></li>
                             <li id="tliCuotaRCP_FACELECT"><a id="tCuotaRCP_FACELECT" href="#tabsCuotaRCP_FACELECT">Cuotas</a></li>
                        </ul>
                        <div id="tabsServRCP_FACELECT">
                            <c:import url="facelec_registroComprobantePagoDetalle.jsp"></c:import>                             
                            </div>                    
                            <div id="tabsSoliRCP_FACELECT">
                            <c:import url="facelec_registroComprobantePagoSolicitante.jsp"></c:import>    
                            </div>
                             <div id="tabsCuotaRCP_FACELECT">
                            <c:import url="facelec_registroComprobantePagoCuota.jsp"></c:import>                             
                            </div> 
                        </div>
                        <div>
                            <table class="w100"> 
                                <tr>
                                    <td class="tdMid">
                                        <div class="tdCent w100">  
                                            <button type="button" id="btnNuevoRCP_FACELECT" name="btnNuevoRCP_FACELECT">NUEVO</button>&nbsp;&nbsp;&nbsp;
                                            <button type="button" id="btnAceptarRCP_FACELECT" name="btnAceptarRCP_FACELECT"> GUARDAR </button>&nbsp;&nbsp;&nbsp;
                                            <button type="button" id="btnImpCompRCP_FACELECT" name="btnImpCompRCP_FACELECT" >IMPRIMIR COMPROBANTE </button>&nbsp;&nbsp;&nbsp;     
                                            <button type="button" id="btnSalirRCP_FACELECT" name="btnSalirRCP_FACELECT" >REGRESAR</button>                                        
                                        </div>
                                    </td> 
                                </tr>
                            </table>
                        </div>
                    </div>
                </form>
                <div>                
                    <input type="hidden" id="txtHIdProvinciaRCP_FACELECT" name="txtHIdProvinciaRCP_FACELECT" value="${idProvincia}"/>

                <input type="hidden" id="txtHIdDistritoRCP_FACELECT" name="txtHIdDistritoRCP_FACELECT" value="${idDistrito}"/>
                <input type="hidden" id="txtHIGVRCP_FACELECT" name="txtHIGVRCP_FACELECT" value="${igv}"/>
                <input type="hidden" id="txtHCostoRCP_FACELECT" name="txtHCostoRCP_FACELECT" value=""/>

                <input type="hidden" id="idFlujoRCP_FACELECT" name="idFlujoRCP_FACELECT" value="${flowExecutionUrl}"/>

                <input type="hidden" id="txtHIdServicioRCP_FACELECT" name="txtHIdServicioRCP_FACELECT" value=""/>
                <input type="hidden" id="txtHImponibleServicioRCP_FACELECT" name="txtHImponibleServicioRCP_FACELECT" value=""/>
                <input type="hidden" id="txtHIdTipoComRCP_FACELECT" name="txtHIdTipoComRCP_FACELECT" value=""/>
                <input type="hidden" id="txtHIdUbigeoSoliRCP_FACELECT" name="txtHIdUbigeoSoliRCP_FACELECT" value=""/>
                <input type="hidden" id="txtHIdModRCP_FACELECT" name="txtHIdModRCP_FACELECT" value=""/>
                <input type="hidden" id="txtHIdTipoOpeRCP_FACELECT" name="txtHIdTipoOpeRCP_FACELECT" value=""/>
                <input type="hidden" id="txtHIdMotNotaRCP_FACELECT" name="txtHIdMotNotaRCP_FACELECT" value=""/>
                <input type="hidden" id="txtHIdTipoDocModRCP_FACELECT" name="txtHIdTipoDocModRCP_FACELECT" value=""/>
                <input type="hidden" id="txtHNumInscripcionRCP_FACELECT" name="txtHNumInscripcionRCP_FACELECT" value="<c:out value="${suministro}"></c:out>"/>
                <input type="hidden" id="txtHNumSolicitudRCP_FACELECT" name="txtHNumSolicitudRCP_FACELECT" value="<c:out value="${numSolicitud}"></c:out>"/>
                <input type="hidden" id="txtHIdTipoDocumentoSolRCP_FACELECT" name="txtHIdTipoDocumentoSolRCP_FACELECT" value="<c:out value="${idTipoDocumentoSol}"></c:out>"/>
                <input type="hidden" id="txtHNumDocumentoSolRCP_FACELECT" name="txtHNumDocumentoSolRCP_FACELECT" value="<c:out value="${numDocumentoSol}"></c:out>"/>
                    <!--<input type="hidden" id="txtHSuministroRCP_FACELECT" name="txtHSuministroRCP_FACELECT" value=""/>-->
                    <input type="hidden" id="txtHServiciosRCP_FACELECT" name="txtHServiciosRCP_FACELECT" value="<c:out value="${servicios}"></c:out>"/>

                </div>   
            </div>
        </div>

        <div id="dialog-NuevoRCP_FACELECT"></div> 
        <div id="dialog-CancelarRCP_FACELECT"></div>
        <div id="dialog-GuardarRCP_FACELECT"></div>     
        <div id="dialog-BuscarSuministroRCP_FACELECT"></div> 
        <div id="dialog-TitularNoJuridicoRCP_FACELECT">
            EL TITULAR DEL PREDIO NO ES UNA PERSONA JURIDICA
        </div> 
    </div>
    <script>
        function getListaTipoDocRCP_FACELECT() {
            return ${listaTipoDocSolicitante};
        }
        function getListaUbigeos() {
            return ${listaUbigeos};
        }
        function getListaTipoComprobante() {
            return ${listaTipoComprobante};
        }
        function getListaTipoOperacion() {
            return ${listaTipoOperacion};
        }
        function getListaMotivoNotaDeb() {
            return ${listaMotivoNotaDeb};
        }
        function getListaMotivoNotaCred() {
            return ${listaMotivoNotaCred};
        }
        function getListaServiciosPorSolicitudRCP_FACELECT() {
            return ${servicios};
        }
        $(document).ready(function () {
            inicia_RCP_FACELECT();
            $("#txtIdTipoComRCP_FACELECT").focus();
        });
</script>