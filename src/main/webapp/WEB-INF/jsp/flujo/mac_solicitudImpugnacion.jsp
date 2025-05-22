<%-- 
    Document   : mac_solicitudImpugnacion
    Created on : 20/05/2021, 23:17:00
    Author     : Pk
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    </head>
    <body>
        <div id="divSolicitudesImpugnacion">
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">SOLICITUDES DE RECLAMO</p>
                    <table width="90%" align="center">
                        <tr>
                            <th>(*)PROVINCIA</th><th>(*)DISTRITO</th><th>(*)ESTADO ATENCION</th>
                        </tr>
                        <tr><td>
                                <input type="text"  id="txtIdProvinciaSI_Mac" name="txtIdProvinciaSI_Mac"  maxlength="3" size="5" class="tdCent" />
                                <input type="text"  id="txtDescProvinciaSI_Mac" name="txtDescProvinciaSI_Mac" readonly class="w60"/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdDistritoSI_Mac" name="txtIdDistritoSI_Mac"  maxlength="3" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescDistritoSI_Mac" name="txtDescDistritoSI_Mac" readonly class="w60"/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdEstadoAtencionSolicitudSI_Mac" name="txtIdEstadoAtencionSolicitudSI_Mac" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescEstadoAtencionSolicitudSI_Mac" name="txtDescEstadoAtencionSolicitudSI_Mac" size="20" readonly />
                            </td>
                            <td>     
                                <button type="button" id="btnBuscarSI_Mac" name="btnBuscarSI_Mac" >BUSCAR</button>
                                <input type="hidden" name="id_flujo_SI_Mac" id="id_flujo_SI_Mac" value="${flowExecutionUrl}" />
                            </td>
                        </tr>
                    </table>                            
                    <br/><hr/><div id="divMensajeSI_Mac" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA Y DISTRITO</span></div><hr/>                   
                    <br/>                    
                    <table id='tbSolicitudImpugnacionSI_Mac'></table><div id='pTbSolicitudImpugnacionSI_Mac'></div>                    
                    <br/> 
                    <div align="center"><button type="button" id="btnGenerarImpugnacionDesdeSolicitudSI_Mac" name="btnGenerarImpugnacionDesdeSolicitudSI_Mac" disabled="">GENERAR RECLAMOS</button></div>
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">DETALLE</p>
                    <hr/><div class="mensaje" id="mensajeDetalleSI_Mac"><span class="lbinfo"></span></div><hr/>                       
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
                            <td><label id="lblSolSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>
                            <td>Fecha</td>
                            <td><label id="lblFecSolSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>
                            <td>Titutar</td>
                            <td colspan="3"><label id="lblTitSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>Tip Sol</td>
                            <td colspan="3"><label id="lblTipSolSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>                            
                            <td>Dirección</td>
                            <td colspan="3"><label id="lblDirPreSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>                                
                        </tr>
                        <tr>
                            <td>Fundamento</td>
                            <td colspan="7"><label id="lblFunRecSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>Tip rec</td>
                            <td colspan="5"><label id="lblTipRecProSelSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>
                            <td>Req Ins</td>
                            <td>
                                <label id="lblReqInsSelSI_Mac" class="txtLabel clDetalleSI_Mac"></label>
                                <input type="checkbox" id="chkReqInsSelSI_Mac" hidden=""/>                        
                            </td>
                        </tr>                            
                        <tr>
                            <td>Tip rec final</td>
                            <td colspan="5"><label id="lblTipFinSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>
                            <td>Req Ins final</td>
                            <td><label id="lblReqInsFinSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>
                        </tr>                            
                        <tr>
                            <td>Suministro</td>
                            <td><label id="lblSumSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>
                            <td>Reclamo</td>
                            <td><label id="lblRecGenSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>
                            <td>Fecha</td>
                            <td><label id="lblFecRecGenSI_Mac" class="txtLabel clDetalleSI_Mac"></label></td>                            
                            <td>Sol Ver Pos</td>
                            <td><input type="checkbox" id="chkSolVerPosSI_Mac" hidden=""/></td>                            
                        </tr>
                        <tr><td></td></tr>
                        <tr><td colspan="8"><input id="txtObsAdiSI_Mac" maxlength="100" style="width: 99%" class="tdCent textUpper clDetalleSI_Mac" placeholder="Observación adicional(se anexará al campo fundamento. 100 caracteres como máximo)" <%--onkeydown="return eventCambiaTextoObservacion();"--%> /></td></tr>
                    </table>
                    <br/>
                    <div align="center"><button type="button" id="btnAgregarObsAdiSI_Mac" name="btnAgregarObsAdiSI_Mac">AGREGAR OBSERVACIÓN</button></div>

                    <p class="titulo1 ui-widget-header ui-corner-all">DOCUMENTOS</p>
                    <hr/><div class="mensaje" id="mensajeDocumentosCargadosSI_Mac"><span class="lbinfo"></span></div><hr/>
                    <br/>                        
                    <table>
                        <tr>                   
                            <td class="tdIzq tdTop">
                                <table id="tbRecibosSI_Mac"></table>
                                <div id="pTbRecibosSI_Mac"></div>
                            </td>                    
                            <td></td>
                            <td class="tdDer tdTop">
                                <table id="tbDocumentosAdjuntosSI_Mac"></table>
                                <div id="pTbDocumentosAdjuntosSI_Mac"></div>
                            </td>
                        </tr>
                    </table>
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">SEGUIMIENTO</p>
                    <hr/><div class="mensaje" id="mensajeSeguimientoSI_Mac"><span class="lbinfo"></span></div><hr/>
                    <br/>                        
                    <table>
                        <tr>                   
                            <td class="tdIzq tdTop">
                                <table id="tbSeguimientoSolicitudSI_Mac"></table>
                                <div id="pTbSeguimientoSolicitudSI_Mac"></div>
                            </td>                            
                        </tr>
                    </table>
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">DERIVAR</p>
                    <hr/><div class="mensaje" id="mensajeDerivarSI_Mac"><span class="lbinfo"></span></div><hr/>
                    <!--<br/>-->
                    <table class="w75 tdCent" style="padding-top: 20px">
                    <thead>
                        <tr>
                            <th class="w40"></th><th class="w10"></th><th class="w30"></th><th class="w20"></th>
                        </tr>	 
                    </thead>
                    <tbody> 
                        <tr>
                            <td  class="tdIzq tdMid" >(*)TAREA REALIZADA: </td>
                            <td colspan="2"><textarea tabindex="3" id="txtTareaAreaActualSI_Mac" rows="5" cols="50" name="txtTareaAreaActualSI_Mac" class="textUpper clDerivarSI_Mac" onkeydown="return permiteOnkeyDown(event,'all');" ></textarea>
                            </td>
                        </tr>
                        <tr><td class="tdIzq" >(*)FECHA DE TAREA REALIZADA: </td>
                            <td colspan="2"><input tabindex="4" type="text" id="txtfechaTareaRealizadaSI_Mac" style="width:98%; font-weight: bold" name="txtfechaTareaRealizadaSI_Mac" readonly class="clDerivarSI_Mac" /></td>  
                        </tr>                    
                        <tr>
                            <td class="tdIzq">(*)DERIVAR A: </td>
                            <td class="tdIzq"><input tabindex="5" type="text" id="txtIdAreaSiguienteSI_Mac" name="txtIdAreaSiguienteSI_Mac" class="w90 tdCent" maxlength="3" readonly/></td>
                            <td><input type="text" id="txtDescAreaSiguienteSI_Mac" name="txtDescAreaSiguienteSI_Mac"  style="width: 98%;"  maxlength="" readonly/></td>
                        </tr>

                        <tr>
                            <td  class="tdIzq tdMid">(*)TAREA A REALIZAR: </td>
                            <td colspan="2"><textarea tabindex="6"  id="txtTareaAreaSiguienteSI_Mac" rows="5" name="txtTareaAreaSiguienteSI_Mac" cols="50"  class="textUpper clDerivarSI_Mac" onkeydown="return permiteOnkeyDown(event,'all');"  ></textarea></td>
                        </tr>
                        <tr>
                            <td ><input id="txtmsg1CartaAS" name="txtmsg1CartaAS" type="hidden" /></td>
                            <td ><input id="txtmsg2CartaAS" name="txtmsg2CartaAS" type="hidden" /></td>
                        </tr>

                        <tr><td colspan="4"><p></p></td></tr>
                        <tr>
                            <td align="center" colspan="4">                                
                                <button type="button" id="btnAtenderSolicitudSI_Mac" name="btnAtenderSolicitudSI_Mac" tabindex="7">Derivar Solicitud</button>                                                          
                            </td>
                        <tr>
                            <td class="tdCent" colspan="4">
                                <input type="hidden" id="hddIdAreaSI_Mac" name="hddIdAreaSI_Mac" value="${idArea}" />
                                <input type="hidden" id="idFlujoSI_Mac" name="idFlujoSI_Mac" value="${flowExecutionUrl}" />      
                            </td>
                        </tr>
                    </tbody>
                    </table>
                            
                    <p class="titulo1 ui-widget-header ui-corner-all">ANULAR</p>
                    <hr/><div class="mensaje" id="mensajeAnularSI_Mac"><span class="lbinfo"></span></div><hr/>
                    <table>
                        <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                        <tr><td><textarea id="txtObservacionAnularSI_Mac" cols="60" rows="1" class="textUpper clAnularSI_Mac"></textarea></td></tr>
                        <tr><td class="tdCent"><button id="btnAnularSI_Mac">ANULAR</button></td></tr>
                    </table>

                    <p class="titulo1 ui-widget-header ui-corner-all">EMAIL</p>
                    <hr/><div class="mensaje" id="mensajeEnviarEmailSI_Mac"><span class="lbinfo"></span></div><hr/>
                    <table class="w70"
                           <thead>
                            <tr>
                                <th class="w30"></th><th class="w40"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>(*)EMAIL ORIGEN (Institucional)&nbsp;&nbsp;</td>
                                <td><input id="txtEmailOrigenSI_Mac" maxlength="50" class="textUpper tdCent" size="53"></td>
                            </tr>
                            <tr hidden="">
                                <td>(*)CONTRASEÑA&nbsp;&nbsp;</td>
                                <td>
                                    <input id="txtPasswordEmailOrigenSI_Mac" maxlength="50" class="tdCent" type="password">
                                    REPITA
                                    <input id="txtPasswordEmailOrigenRepSI_Mac" maxlength="50" class="tdCent" type="password">
                                </td>
                            </tr>
                            <tr>
                                <td>(*)EMAIL DESTINO&nbsp;&nbsp;</td>
                                <td><input id="txtEmailDestinoSI_Mac" maxlength="50" class="textUpper tdCent clEmailSI_Mac" size="53" disabled=""></td>
                            </tr>
                            <tr>
                                <td>(*)ASUNTO&nbsp;&nbsp;</td>
                                <td><input id="txtAsuntoSI_Mac" maxlength="50" class="tdCent clEmailSI_Mac" size="53"></td>
                            </tr>
                            <tr>
                                <td>(*)MENSAJE&nbsp;&nbsp;</td>
                                <td><textarea rows="10" id="txtMensajeSI_Mac" name="txtObservacionCP_Cat" class="clEmailSI_Mac" cols="50"></textarea></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td><input type="checkbox" id="chkDenSolRecSI_Mac" disabled=""/>&nbsp;DENEGAR SOLICTUD (SE DERIVARÁ A AREA CLIENTE Y SE DARÁ POR ATENDIDO)</td>
                            </tr>
                        </tbody>
                    </table>
                    <br/>
                    <div align="center"><button type="button" id="btnEnviarEmailSI_Mac" name="btnEnviarEmailSI_Mac">Enviar email</button></div>
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">RESULTADOS</p>
                    <hr/><div class="mensaje" id="mensajeResultadosSI_Mac"><span class="lbinfo"></span></div><hr/>
                    <br/>                        
                    <table>
                        <tr>                   
                            <td class="tdIzq tdTop">
                                <table id="tbResultadosSI_Mac"></table>
                                <div id="pTbResultadosSI_Mac"></div>
                            </td>                               
                        </tr>
                    </table>
                                        
                </div>
            </div>
        </div>
        <input type="hidden" name="idFlujoSolicitudImpugnacion" id="idFlujoSolicitudImpugnacion" value="${flowExecutionUrl}" />
        <input type="hidden" id="hddSelectionAllSI_Mac" name="hddSelectionAllSI_Mac"> 
        <input type="hidden" id="hddIdFilaSeleccionadaSI_Mac"> 
        <input type="hidden" id="hddFuncionLoadCargaDefectoSI_Mac"> 
        <!--<input type="hidden" id="hddEmailUsuarioSI_Mac" value="${emailUsuario}"/>-->
        <input type="hidden" id="hddEmailZonalSI_Mac" value="${emailZonal}"/>
        <input type="hidden" id="hddContrasenaEmailZonalSI_Mac" value='${contrasenaEmailZonal}'/>
        <input type="hidden" id="hddTipologiasSI_Mac"/>
        <input type="hidden" id="hddNumSolicitudSI_Mac"/>
        <div id="dialog_confirmarGenerarImpugnacionSI_Mac"></div>
        <div id="dialog_confirmarEnviarEmailSI_Mac"></div>
        <div id="dialog_derivarSolicitudSI_Mac"</div>
        <div id="dialog_anularSolicitudSI_Mac"</div>
        <script type="text/javascript">
            var datosSI_Mac = {
                listaProvincias: ${listaProvincias},
                usuarioProvincia: ${usuarioProvincia},
                usuarioDistrito: ${usuarioDistrito},
                usuarioZonal: '${usuarioZonal}',
                fechaActual: '${fechaActual.getFecha()}',
                listaTipoReclamoParticularComercialRF_Y_RVMA: JSON.parse('${listaTipoReclamoParticularComercialRF_Y_RVMA}'),
                listaEstadoAtencionSolicitud: ${listaEstadoAtencionSolicitud},
                listaTipoAreaSolicitud: ${listaTipoAreaSolicitud} 
            };
            ready_mac_solicitudImpugnacion();
            $(document).ready(function () {
                after_ready_mac_solicitudImpugnacion();
            });
        </script>
    </body>
</html>

