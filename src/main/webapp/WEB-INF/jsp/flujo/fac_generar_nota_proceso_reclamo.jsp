<%-- 
    Document   : fac_generar_nota_proceso_reclamo
    Created on : 22/05/2013, 03:55:23 PM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreGeNotaReFacRe_fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR NOTA </p>
            <table class="w90">
                <!--
                <tr> 
                    <td class="tdCent"> PROVINCIA&nbsp;
                        <input type="text" id="txtIdProvinciaGeNotaReFacRe_fac" size="5" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                        <input type="text" id="txtDescProvinciaGeNotaReFacRe_fac" size="12" maxlength="8" readonly class="textUpper" />
                    &nbsp;&nbsp;&nbsp;&nbsp;
                        DISTRITO&nbsp;
                        <input type="text" id="txtIdDistritoGeNotaReFacRe_fac" size="5" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                        <input type="text" id="txtDescDistritoGeNotaReFacRe_fac" size="12" maxlength="8" readonly class="textUpper " /> 
                    </td>
                </tr>
                -->
                <tr>
                    <td class="tdCent" colspan="5">
                        <input type="radio" id="rdBuscarNumeroReclamoGeNotaReFacRe_fac" checked="" name="rdBuscarDocumentoGeNotaReFacRe_fac" />
                        <label for="rdBuscarNumeroReclamoGeNotaReFacRe_fac">N&deg; DE RECLAMO&nbsp;</label>
                        &nbsp;&nbsp;&nbsp;&nbsp;                        
                        <input type="radio" id="rdBuscarNumeroRecursoReconsideracionGeNotaReFacRe_fac" name="rdBuscarDocumentoGeNotaReFacRe_fac" />
                        <label for="rdBuscarNumeroRecursoReconsideracionGeNotaReFacRe_fac">N&deg; DE RECURSO DE RECONSIDERACI&Oacute;N&nbsp;</label>                        
                </tr>
                <tr>
                    <td class="tdCent" colspan="5">                   
                        <input type="radio" id="rdBuscarNumeroSolicitudAplicacionGeNotaReFacRe_fac" name="rdBuscarDocumentoGeNotaReFacRe_fac" />
                        <label for="rdBuscarNumeroSolicitudAplicacionGeNotaReFacRe_fac">N&deg; DE SOLICITUD DE APLICACI&Oacute;N&nbsp;</label>                                                                        
                        &nbsp;&nbsp;&nbsp;&nbsp;        
                        <input type="radio" id="rdBuscarNumeroQuejaGeNotaReFacRe_fac" name="rdBuscarDocumentoGeNotaReFacRe_fac" />
                        <label for="rdBuscarNumeroQuejaGeNotaReFacRe_fac">N&deg; DE QUEJA</label> 
                        </td>
                                                               
                    </td>
                </tr>
                <tr>
                    <td class="tdCent">
                    <input type="checkbox" id="chkClienteImpugnaGNRR_Mac"  name="chkClienteImpugnaGNRR_Mac" disabled="true"> <label for="chkClienteAusenteAcepta_Mac">CLIENTE NO IMPUGNARÁ (PARA RECLAMO FUNDADO CON CLIENTE AUSENTE O EN DESACUERDO)</label>
                    </td>
                </tr>
                <tr>
                    <td class="tdCent">
                        <input type="text" id="txtNumReclamoGeNotaReFacRe_fac" class="tdCent" size="20" maxlength="12" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                        &nbsp;&nbsp;&nbsp;&nbsp;
                        <button id="btnBuscarReclamoGeNotaReFacRe_fac">CONSULTAR</button>
                    </td>
                </tr>                
            </table>  
            <br/>
            <hr/>
            <div id="mensajeGeNotaReFacRe_fac" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE DOCUMENTO A CONSULTAR</span>
            </div>
            <hr/>
            <br/>            
            <table class="w95" cellspacing="3" id="tablaDatosGeNotaReFacRe_fac">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w25"></th>
                        <th class="w15"></th>
                        <th class="w20"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>N&uacute;mero reclamo</td>
                        <td><label id="lblNumReclamoGeNotaReFacRe_fac" class="txtLabel lblGeNotaReFacRe_fac"></label></td>
                        <td>N&uacute;mero suministro</td>
                        <td><label id="lblNumInscripcionGeNotaReFacRe_fac" class="txtLabel lblGeNotaReFacRe_fac"></label></td>
                        <td><label id="lbltextNQ">Negociaci&oacute;n</label></td>
                        <td><label id="lblNumNegociacionGeNotaReFacRe_fac" class="txtLabel lblGeNotaReFacRe_fac"></label></td>
                    </tr>
                    <tr>
                        <td>Estado reclamo</td>
                        <td><label id="lblEstadoReclamoGeNotaReFacRe_fac" class="txtLabel lblGeNotaReFacRe_fac"></label></td>
                        <td>Fecha reclamo</td>
                        <td>
                            <label id="lblFechaReclamoGeNotaReFacRe_fac" class="txtLabel lblGeNotaReFacRe_fac"></label>&nbsp;
                            <label id="lblHoraReclamo_Mac" class="txtLabel lblGeNotaReFacRe_fac"></label>
                        </td>
                        <td><label id="lblFechaNQ">Fecha negociaci&oacute;n</label></td>
                        <td>
                            <label id="lblFechaNegociacionGeNotaReFacRe_fac" class="txtLabel lblGeNotaReFacRe_fac"></label>&nbsp;
                            <label id="lblHoraNegociacionInicialGeNotaReFacRe_fac" class="txtLabel lblGeNotaReFacRe_fac"></label>
                        </td>
                    </tr>
                    <tr>
                        <td>Reclamante</td>
                        <td colspan="5">
                            <label id="lblReclamanteGeNotaReFacRe_fac" class="txtLabel  textUpper lblGeNotaReFacRe_fac"></label>
                        </td>
                    </tr>
                    <tr>
                        <td>Tipo problema</td>
                        <td colspan="5">
                            <label id="lblTipoProblemaGeNotaReFacRe_fac" class="txtLabel  textUpper lblGeNotaReFacRe_fac"></label>
                        </td>
                    </tr>
                    <tr>
                        <td>Fundamento reclamo</td>
                        <td colspan="5">
                            <label id="lblFundamentoReclamoGeNotaReFacRe_fac" class="txtLabel textUpper lblGeNotaReFacRe_fac"></label>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br/>
            <div id="tabsGeNotaReFacRe_fac" class="h380px w95" >
                
                <ul>
                    <li><a id="tRecibosGeNotaReFacRe_fac" href="#tabsRecibosGeNotaReFacRe_fac">Recibos</a></li>
                    <li><a id="tNotaCobranzaGeNotaReFacRe_fac" href="#tabsNotaCobranzaGeNotaReFacRe_fac">Recibos(Consumo Atribuible)</a></li>
                </ul>
                <div id="tabsRecibosGeNotaReFacRe_fac">
                    <%--<c:import url="fac_recibos_refacturados_a_generar_nota.jsp"/>--%>
                    <div class="w100 listaRecibos_GeNotaReFacRe_fac">
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w100"></th>                
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>
                                        <div >
                                            <table id="listGeNotaReFacRe_fac"></table>
                                            <div id="pListGeNotaReFacRe_fac"></div>                        
                                        </div>
                                    </td>
                                </tr>            
                            </tbody>
                        </table>
                    </div>
                </div>
                    <div id="tabsNotaCobranzaGeNotaReFacRe_fac">
                        <input type="checkbox" id="chkNoTieneSeparacionRecibos_GeNotaReFacRe_fac" name="chkNoTieneSeparacionRecibos_GeNotaReFacRe_fac" />
                        <label for="chkNoTieneSeparacionRecibos_GeNotaReFacRe_fac">NO SE GENERARÁ TRASLADO DE DEUDA A NUEVO SUMINISTRO</label>
                        <div class="w100 listaRecibosSeparar_GeNotaReFacRe_fac">
                            <table class="w100">
                                <thead>
                                    <tr>
                                        <th class="w100"></th>                
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td>
                                            <div >
                                                <table id="listRecibosSepararCA_GeNotaReFacRe_fac"></table>
                                                <div id="pListRecibosSepararCA_GeNotaReFacRe_fac"></div>                        
                                            </div>
                                        </td>
                                    </tr>            
                                </tbody>
                            </table>
                        </div>
                    </div>
            </div>
            <br/>
            <table border="0" width="95%" cellspacing="5">
                <thead>
                    <tr><th width="30%"><th width="50%"></th><th width="20%"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td colspan="3" class="tdCent">
                                <button  type="button" id="ejecutarReFacRe_fac" name="ejecutarReFacRe_fac" title="GENERAR NOTA" >EJECUTAR</button>
                            <button type="button" id="btnImprimirReciboNotaReFacRe_fac" name="btnImprimirReciboNota_RFI_Fac">IMPRIMIR NOTA + CUADRO + OFICIO</button>
                        </td>

                    </tr>
                </tbody>
            </table>
            <input type="hidden" name="txtHNumReclamo_NotaReFacRe_fac" id="txtHNumReclamo_NotaReFacRe_fac"/>
            <input type="hidden" name="txtHTipoDocumentoReFacRe_fac" id="txtHTipoDocumentoReFacRe_fac"/>
            <input type="hidden" name="txtHTipoReclamoProblemaReFacRe_fac" id="txtHTipoReclamoProblemaReFacRe_fac"/>
            <input type="hidden" id="idFlujoGeNotaReFacRe_fac" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<div id="dialog-refacturar_importes_NotaReFacRe_fac"></div>
<div id="dialog-separarRecibosCA_NotaReFacRe_fac"></div>
<div id="dialog-sinSepararRecibosCA_NotaReFacRe_fac"></div>
<script type="text/javascript">
    $(document).ready(function(){
        <%--datos innecesarios
        var listas = {
            listaProvinciasGenCarg:${listaProvinciasGenCarg},
            usuarioProvincia:  ${usuarioProvincia},
            usuarioDistrito:${usuarioDistrito}
        };
        --%>
        inicializar_fac_generar_nota_proceso_reclamo();
    });
</script>