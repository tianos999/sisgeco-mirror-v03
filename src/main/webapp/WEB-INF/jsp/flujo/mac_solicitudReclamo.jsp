<%-- 
    Document   : mac_solicitudReclamo
    Created on : 17/08/2020, 01:54:27 AM
    Author     : Pk
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    </head>
    <body>
        <div id="divSolicitudesReclamos">
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">SOLICITUDES DE RECLAMO</p>
                    <table width="90%" align="center">
                        <tr>
                            <th>(*)PROVINCIA</th><th>(*)DISTRITO</th><th>(*)ESTADO ATENCION</th>
                        </tr>
                        <tr><td>
                                <input type="text"  id="txtIdProvinciaSR_Mac" name="txtIdProvinciaSR_Mac"  maxlength="3" size="5" class="tdCent" />
                                <input type="text"  id="txtDescProvinciaSR_Mac" name="txtDescProvinciaSR_Mac" readonly class="w60"/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdDistritoSR_Mac" name="txtIdDistritoSR_Mac"  maxlength="3" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescDistritoSR_Mac" name="txtDescDistritoSR_Mac" readonly class="w60"/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdEstadoAtencionSolicitudSR_Mac" name="txtIdEstadoAtencionSolicitudSR_Mac" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescEstadoAtencionSolicitudSR_Mac" name="txtDescEstadoAtencionSolicitudSR_Mac" size="20" readonly />
                            </td>
                            <td>     
                                <button type="button" id="btnBuscarSR_Mac" name="btnBuscarSR_Mac" >BUSCAR</button>
                                <input type="hidden" name="id_flujo_SR_Mac" id="id_flujo_SR_Mac" value="${flowExecutionUrl}" />
                            </td>
                        </tr>
                    </table>                            
                    <br/><hr/><div id="divMensajeSR_Mac" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA Y DISTRITO</span></div><hr/>                   
                    <br/>                    
                    <table id='tbSolicitudReclamoSR_Mac'></table><div id='pTbSolicitudReclamoSR_Mac'></div>                    
                    <br/> 
                    <div align="center"><button type="button" id="btnGenerarReclamoDesdeSolicitudSR_Mac" name="btnGenerarReclamoDesdeSolicitudSR_Mac" disabled="">GENERAR RECLAMOS</button></div>
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">DETALLE</p>
                    <hr/><div class="mensaje" id="mensajeDetalleSR_Mac"><span class="lbinfo"></span></div><hr/>                       
                    <br/>                    
                    <table style="width: 100%">
                        <thead>
                        <th style="width: 5%"></th>
                        <th style="width: 10%"></th>
                        <th style="width: 5%"></th>
                        <th style="width: 10%"></th>
                        <th style="width: 5%"></th>
                        <th style="width: 20%"></th>
                        <th style="width: 8%"></th>
                        <th style="width: 20%"></th>
                        </thead>
                        <tr>
                            <td>Solicitud</td>
                            <td><label id="lblSolSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>
                            <td>Fecha</td>
                            <td><label id="lblFecSolSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>
                            <td>Titutar</td>
                            <td colspan="3"><label id="lblTitSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>Tip Sol</td>
                            <td colspan="3"><label id="lblTipSolSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>                            
                            <td>Dirección</td>
                            <td colspan="3"><label id="lblDirPreSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>                                
                        </tr>
                        <tr>
                            <td>Fundamento</td>
                            <td colspan="7"><label id="lblFunRecSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>Tip rec</td>
                            <td colspan="5"><label id="lblTipRecProSelSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>
                            <td>Req Ins</td>
                            <td>
                                <label id="lblReqInsSelSR_Mac" class="txtLabel clDetalleSR_Mac"></label>
                                <input type="checkbox" id="chkReqInsSelSR_Mac" hidden=""/>                        
                            </td>
                        </tr>                            
                        <tr>
                            <td>Tip rec final</td>
                            <td colspan="5"><label id="lblTipFinSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>
                            <td>Req Ins final</td>
                            <td><label id="lblReqInsFinSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>                            
                        </tr>                            
                        <tr>
                            <td>Suministro</td>
                            <td><label id="lblSumSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>
                            <td>Reclamo</td>
                            <td><label id="lblRecGenSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>
                            <td>Fecha</td>
                            <td><label id="lblFecRecGenSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>
                            <td>Sol Ver Pos</td>
                            <td><input type="checkbox" id="chkSolVerPosSR_Mac" hidden=""/></td>                            
                        </tr>
                        <tr>
                            <td>Observacion</td>
                            <td colspan="7"><label id="lblObsSR_Mac" class="txtLabel clDetalleSR_Mac"></label></td>
                        </tr>
                        <tr><td></td></tr>
                        <tr><td colspan="8"><input id="txtObsAdiSR_Mac" maxlength="100" style="width: 99%" class="tdCent textUpper clDetalleSR_Mac" placeholder="Observación adicional(se anexará al campo fundamento. 100 caracteres como máximo)" <%--onkeydown="return eventCambiaTextoObservacion();"--%> /></td></tr>
                    </table>
                    <br/>
                    <div align="center"><button type="button" id="btnAgregarObsAdiSR_Mac" name="btnAgregarObsAdiSR_Mac">AGREGAR OBSERVACIÓN</button></div>

                    <p class="titulo1 ui-widget-header ui-corner-all">DOCUMENTOS</p>
                    <hr/><div class="mensaje" id="mensajeDocumentosCargadosSR_Mac"><span class="lbinfo"></span></div><hr/>
                    <br/>                        
                    <table>
                        <tr>                   
                            <td class="tdIzq tdTop">
                                <table id="tbRecibosSR_Mac"></table>
                                <div id="pTbRecibosSR_Mac"></div>
                            </td>                    
                            <td></td>
                            <td class="tdDer tdTop">
                                <table id="tbDocumentosAdjuntosSR_Mac"></table>
                                <div id="pTbDocumentosAdjuntosSR_Mac"></div>
                            </td>
                        </tr>
                    </table>
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">SEGUIMIENTO</p>
                    <hr/><div class="mensaje" id="mensajeSeguimientoSR_Mac"><span class="lbinfo"></span></div><hr/>
                    <br/>                        
                    <table>
                        <tr>                   
                            <td class="tdIzq tdTop">
                                <table id="tbSeguimientoSolicitudSR_Mac"></table>
                                <div id="pTbSeguimientoSolicitudSR_Mac"></div>
                            </td>                            
                        </tr>
                    </table>
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">DERIVAR</p>
                    <hr/><div class="mensaje" id="mensajeDerivarSR_Mac"><span class="lbinfo"></span></div><hr/>
                    
                    <table class="w75 tdCent" style="padding-top: 20px">
                    <thead>
                        <tr>
                            <th class="w40"></th><th class="w10"></th><th class="w30"></th><th class="w20"></th>
                        </tr>	 
                    </thead>
                    <tbody> 
                        <tr>
                            <td  class="tdIzq tdMid" >(*)TAREA REALIZADA: </td>
                            <td colspan="2"><textarea tabindex="3" id="txtTareaAreaActualSR_Mac" rows="5" cols="50" name="txtTareaAreaActualSR_Mac" class="textUpper clDerivarSR_Mac" onkeydown="return permiteOnkeyDown(event,'all');" ></textarea>
                            </td>
                        </tr>
                        <tr><td class="tdIzq" >(*)FECHA DE TAREA REALIZADA: </td>
                            <td colspan="2"><input tabindex="4" type="text" id="txtfechaTareaRealizadaSR_Mac" style="width:98%; font-weight: bold" name="txtfechaTareaRealizadaSR_Mac" readonly class="clDerivarSR_Mac" /></td>  
                        </tr>                    
                        <tr>
                            <td class="tdIzq">(*)DERIVAR A: </td>
                            <td class="tdIzq"><input tabindex="5" type="text" id="txtIdAreaSiguienteSR_Mac" name="txtIdAreaSiguienteSR_Mac" class="w90 tdCent" maxlength="3" readonly/></td>
                            <td><input type="text" id="txtDescAreaSiguienteSR_Mac" name="txtDescAreaSiguienteSR_Mac"  style="width: 98%;"  maxlength="" readonly/></td>
                        </tr>

                        <tr>
                            <td  class="tdIzq tdMid">(*)TAREA A REALIZAR: </td>
                            <td colspan="2"><textarea tabindex="6"  id="txtTareaAreaSiguienteSR_Mac" rows="5" name="txtTareaAreaSiguienteSR_Mac" cols="50"  class="textUpper clDerivarSR_Mac" onkeydown="return permiteOnkeyDown(event,'all');"  ></textarea></td>
                        </tr>
                        <tr>
                            <td ><input id="txtmsg1CartaAS" name="txtmsg1CartaAS" type="hidden" /></td>
                            <td ><input id="txtmsg2CartaAS" name="txtmsg2CartaAS" type="hidden" /></td>
                        </tr>

                        <tr><td colspan="4"><p></p></td></tr>
                        <tr>
                            <td align="center" colspan="4">                                
                                <button type="button" id="btnAtenderSolicitudSR_Mac" name="btnAtenderSolicitudSR_Mac" tabindex="7">Derivar Solicitud</button>                                                          
                            </td>
                        <tr>
                            <td class="tdCent" colspan="4">
                                <input type="hidden" id="hddIdAreaSR_Mac" name="hddIdAreaSR_Mac" value="${idArea}" />
                                <input type="hidden" id="idFlujoSR_Mac" name="idFlujoSR_Mac" value="${flowExecutionUrl}" />      
                            </td>
                        </tr>
                    </tbody>
                    </table>
                            
                    <p class="titulo1 ui-widget-header ui-corner-all">ANULAR</p>
                    <hr/><div class="mensaje" id="mensajeAnularSR_Mac"><span class="lbinfo"></span></div><hr/>
                    <table>
                        <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                        <tr><td><textarea id="txtObservacionAnularSR_Mac" cols="60" rows="1" class="textUpper clAnularSR_Mac"></textarea></td></tr>
                        <tr><td class="tdCent"><button id="btnAnularSR_Mac">ANULAR</button></td></tr>
                    </table>

                    <p class="titulo1 ui-widget-header ui-corner-all">EMAIL</p>
                    <hr/><div class="mensaje" id="mensajeEnviarEmailSR_Mac"><span class="lbinfo"></span></div><hr/>
                    <table class="w70"
                           <thead>
                            <tr>
                                <th class="w30"></th><th class="w40"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>(*)EMAIL ORIGEN (Institucional)&nbsp;&nbsp;</td>
                                <td><input id="txtEmailOrigenSR_Mac" maxlength="50" class="textUpper tdCent" size="53"></td>
                            </tr>
                            <tr hidden="">
                                <td>(*)CONTRASEÑA&nbsp;&nbsp;</td>
                                <td>
                                    <input id="txtPasswordEmailOrigenSR_Mac" maxlength="50" class="tdCent" type="password">
                                    REPITA
                                    <input id="txtPasswordEmailOrigenRepSR_Mac" maxlength="50" class="tdCent" type="password">
                                </td>
                            </tr>
                            <tr>
                                <td>(*)EMAIL DESTINO&nbsp;&nbsp;</td>
                                <td><input id="txtEmailDestinoSR_Mac" maxlength="50" class="textUpper tdCent clEmailSR_Mac" size="53" disabled=""></td>
                            </tr>
                            <tr>
                                <td>(*)ASUNTO&nbsp;&nbsp;</td>
                                <td><input id="txtAsuntoSR_Mac" maxlength="50" class="tdCent clEmailSR_Mac" size="53"></td>
                            </tr>
                            <tr>
                                <td>(*)MENSAJE&nbsp;&nbsp;</td>
                                <td><textarea rows="10" id="txtMensajeSR_Mac" name="txtObservacionCP_Cat" class="clEmailSR_Mac" cols="50"></textarea></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td><input type="checkbox" id="chkDenSolRecSR_Mac" disabled=""/>&nbsp;DENEGAR SOLICTUD (SE DERIVARÁ A AREA CLIENTE Y SE DARÁ POR ATENDIDO)</td>
                            </tr>
                        </tbody>
                    </table>
                    <br/>
                    <div align="center"><button type="button" id="btnEnviarEmailSR_Mac" name="btnEnviarEmailSR_Mac">Enviar email</button></div>
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">RESULTADOS</p>
                    <hr/><div class="mensaje" id="mensajeResultadosSR_Mac"><span class="lbinfo"></span></div><hr/>
                    <br/>                        
                    <table>
                        <tr>                   
                            <td class="tdIzq tdTop">
                                <table id="tbResultadosSR_Mac"></table>
                                <div id="pTbResultadosSR_Mac"></div>
                            </td>                               
                        </tr>
                    </table>
                                        
                </div>
            </div>
        </div>
        <input type="hidden" name="idFlujoSolicitudReclamo" id="idFlujoSolicitudReclamo" value="${flowExecutionUrl}" />
        <input type="hidden" id="hddSelectionAllSR_Mac" name="hddSelectionAllSR_Mac"> 
        <input type="hidden" id="hddIdFilaSeleccionadaSR_Mac"> 
        <input type="hidden" id="hddFuncionLoadCargaDefectoSR_Mac"> 
        <!--<input type="hidden" id="hddEmailUsuarioSR_Mac" value="${emailUsuario}"/>-->
        <input type="hidden" id="hddEmailZonalSR_Mac" value="${emailZonal}"/>
        <input type="hidden" id="hddContrasenaEmailZonalSR_Mac" value='${contrasenaEmailZonal}'/>
        <input type="hidden" id="hddTipologiasSR_Mac"/>
        <input type="hidden" id="hddNumSolicitudSR_Mac"/>
        <div id="dialog_confirmarGenerarReclamoSR_Mac"></div>
        <div id="dialog_confirmarEnviarEmailSR_Mac"></div>
        <div id="dialog_derivarSolicitudSR_Mac"</div>
        <div id="dialog_anularSolicitudSR_Mac"</div>
        <script type="text/javascript">
            var datosSR_Mac = {
                listaProvincias: ${listaProvincias},
                usuarioProvincia: ${usuarioProvincia},
                usuarioDistrito: ${usuarioDistrito},
                usuarioZonal: '${usuarioZonal}',
                fechaActual: '${fechaActual.getFecha()}',
                listaTipoReclamoParticularComercialRF_Y_RVMA: JSON.parse('${listaTipoReclamoParticularComercialRF_Y_RVMA}'),
                listaEstadoAtencionSolicitud: ${listaEstadoAtencionSolicitud},
                listaTipoAreaSolicitud: ${listaTipoAreaSolicitud} 
            };
            ready_mac_solicitudReclamo();
            $(document).ready(function () {
                after_ready_mac_solicitudReclamo();
            });
        </script>
    </body>
</html>

