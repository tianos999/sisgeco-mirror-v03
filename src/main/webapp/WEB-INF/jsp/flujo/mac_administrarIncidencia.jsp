<%-- 
    Document   : mac_administrarIncidencia
    Created on : 28/09/2021
    Author     : Pk
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    </head>
    <body>
        <div id="divAdministrarIncidencia">
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">INCIDENCIAS</p>
                    <table width="90%" align="center">
                        <tr>
                            <th>(*)PROVINCIA</th><th>(*)DISTRITO</th><th>(*)ESTADO ATENCION</th>
                        </tr>
                        <tr><td>
                                <input type="text"  id="txtIdProvinciaAI_Mac" name="txtIdProvinciaAI_Mac"  maxlength="3" size="5" class="tdCent" />
                                <input type="text"  id="txtDescProvinciaAI_Mac" name="txtDescProvinciaAI_Mac" readonly class="w60"/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdDistritoAI_Mac" name="txtIdDistritoAI_Mac"  maxlength="3" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescDistritoAI_Mac" name="txtDescDistritoAI_Mac" readonly class="w60"/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdEstadoIncidenciaAI_Mac" name="txtIdEstadoIncidenciaAI_Mac" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescEstadoIncidenciaAI_Mac" name="txtDescEstadoIncidenciaAI_Mac" size="20" readonly />
                            </td>
                            <td>     
                                <button type="button" id="btnBuscarAI_Mac" name="btnBuscarAI_Mac" >BUSCAR</button>
                                <input type="hidden" name="id_flujo_AI_Mac" id="id_flujo_AI_Mac" value="${flowExecutionUrl}" />
                            </td>
                        </tr>
                    </table>                            
                    <br/><hr/><div id="divMensajeAI_Mac" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA Y DISTRITO</span></div><hr/>                   
                    <br/>                    
                    <table id='tbIncidenciaAI_Mac'></table><div id='pTbIncidenciaAI_Mac'></div>                    
                    <br/> 
                    <!--<div align="center"><button type="button" id="btnGenerarReporteAI_Mac" name="btnGenerarReporteAI_Mac" disabled="">GENERAR REPORTE</button></div>-->
                    <!--
                    <p class="titulo1 ui-widget-header ui-corner-all">DETALLE</p>
                    <hr/><div class="mensaje" id="mensajeDetalleAI_Mac"><span class="lbinfo"></span></div><hr/>                       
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
                            <td><label id="lblSolAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>
                            <td>Fecha</td>
                            <td><label id="lblFecSolAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>
                            <td>Titutar</td>
                            <td colspan="3"><label id="lblTitAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>Tip Sol</td>
                            <td colspan="3"><label id="lblTipSolAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>                            
                            <td>Dirección</td>
                            <td colspan="3"><label id="lblDirPreAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>                                
                        </tr>
                        <tr>
                            <td>Fundamento</td>
                            <td colspan="7"><label id="lblFunRecAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>Tip rec</td>
                            <td colspan="5"><label id="lblTipRecProSelAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>
                            <td>Req Ins</td>
                            <td>
                                <label id="lblReqInsSelAI_Mac" class="txtLabel clDetalleAI_Mac"></label>
                                <input type="checkbox" id="chkReqInsSelAI_Mac" hidden=""/>                        
                            </td>
                        </tr>                            
                        <tr>
                            <td>Tip rec final</td>
                            <td colspan="5"><label id="lblTipFinAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>
                            <td>Req Ins final</td>
                            <td><label id="lblReqInsFinAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>                            
                        </tr>                            
                        <tr>
                            <td>Suministro</td>
                            <td><label id="lblSumAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>
                            <td>Reclamo</td>
                            <td><label id="lblRecGenAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>
                            <td>Fecha</td>
                            <td><label id="lblFecRecGenAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>
                            <td>Sol Ver Pos</td>
                            <td><input type="checkbox" id="chkSolVerPosAI_Mac" hidden=""/></td>                            
                        </tr>
                        <tr>
                            <td>Observacion</td>
                            <td colspan="7"><label id="lblObsAI_Mac" class="txtLabel clDetalleAI_Mac"></label></td>
                        </tr>
                        <tr><td></td></tr>
                        <tr><td colspan="8"><input id="txtObsAdiAI_Mac" maxlength="100" style="width: 99%" class="tdCent textUpper clDetalleAI_Mac" placeholder="Observación adicional(se anexará al campo fundamento. 100 caracteres como máximo)" <%--onkeydown="return eventCambiaTextoObservacion();"--%> /></td></tr>
                    </table>
                    <br/>

                    <p class="titulo1 ui-widget-header ui-corner-all">DOCUMENTOS</p>
                    <hr/><div class="mensaje" id="mensajeDocumentosCargadosAI_Mac"><span class="lbinfo"></span></div><hr/>
                    <br/>                        
                    <table>
                        <tr>                   
                            <td class="tdIzq tdTop">
                                <table id="tbRecibosAI_Mac"></table>
                                <div id="pTbRecibosAI_Mac"></div>
                            </td>                    
                            <td></td>
                            <td class="tdDer tdTop">
                                <table id="tbDocumentosAdjuntosAI_Mac"></table>
                                <div id="pTbDocumentosAdjuntosAI_Mac"></div>
                            </td>
                        </tr>
                    </table>
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">SEGUIMIENTO</p>
                    <hr/><div class="mensaje" id="mensajeSeguimientoAI_Mac"><span class="lbinfo"></span></div><hr/>
                    <br/>                        
                    <table>
                        <tr>                   
                            <td class="tdIzq tdTop">
                                <table id="tbSeguimientoSolicitudAI_Mac"></table>
                                <div id="pTbSeguimientoSolicitudAI_Mac"></div>
                            </td>                            
                        </tr>
                    </table>
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">DERIVAR</p>
                    <hr/><div class="mensaje" id="mensajeDerivarAI_Mac"><span class="lbinfo"></span></div><hr/>
                    
                    <table class="w75 tdCent" style="padding-top: 20px">
                    <thead>
                        <tr>
                            <th class="w40"></th><th class="w10"></th><th class="w30"></th><th class="w20"></th>
                        </tr>	 
                    </thead>
                    <tbody> 
                        <tr>
                            <td  class="tdIzq tdMid" >(*)TAREA REALIZADA: </td>
                            <td colspan="2"><textarea tabindex="3" id="txtTareaAreaActualAI_Mac" rows="5" cols="50" name="txtTareaAreaActualAI_Mac" class="textUpper clDerivarAI_Mac" onkeydown="return permiteOnkeyDown(event,'all');" ></textarea>
                            </td>
                        </tr>
                        <tr><td class="tdIzq" >(*)FECHA DE TAREA REALIZADA: </td>
                            <td colspan="2"><input tabindex="4" type="text" id="txtfechaTareaRealizadaAI_Mac" style="width:98%; font-weight: bold" name="txtfechaTareaRealizadaAI_Mac" readonly class="clDerivarAI_Mac" /></td>  
                        </tr>                    
                        <tr>
                            <td class="tdIzq">(*)DERIVAR A: </td>
                            <td class="tdIzq"><input tabindex="5" type="text" id="txtIdAreaSiguienteAI_Mac" name="txtIdAreaSiguienteAI_Mac" class="w90 tdCent" maxlength="3" readonly/></td>
                            <td><input type="text" id="txtDescAreaSiguienteAI_Mac" name="txtDescAreaSiguienteAI_Mac"  style="width: 98%;"  maxlength="" readonly/></td>
                        </tr>

                        <tr>
                            <td  class="tdIzq tdMid">(*)TAREA A REALIZAR: </td>
                            <td colspan="2"><textarea tabindex="6"  id="txtTareaAreaSiguienteAI_Mac" rows="5" name="txtTareaAreaSiguienteAI_Mac" cols="50"  class="textUpper clDerivarAI_Mac" onkeydown="return permiteOnkeyDown(event,'all');"  ></textarea></td>
                        </tr>
                        <tr>
                            <td ><input id="txtmsg1CartaAS" name="txtmsg1CartaAS" type="hidden" /></td>
                            <td ><input id="txtmsg2CartaAS" name="txtmsg2CartaAS" type="hidden" /></td>
                        </tr>

                        <tr><td colspan="4"><p></p></td></tr>
                        <tr>
                            <td align="center" colspan="4">                                
                                <button type="button" id="btnAtenderSolicitudAI_Mac" name="btnAtenderSolicitudAI_Mac" tabindex="7">Derivar Solicitud</button>                                                          
                            </td>
                        <tr>
                            <td class="tdCent" colspan="4">
                                <input type="hidden" id="hddIdAreaAI_Mac" name="hddIdAreaAI_Mac" value="${idArea}" />
                                <input type="hidden" id="idFlujoAI_Mac" name="idFlujoAI_Mac" value="${flowExecutionUrl}" />      
                            </td>
                        </tr>
                    </tbody>
                    </table>
                            
                    <p class="titulo1 ui-widget-header ui-corner-all">ANULAR</p>
                    <hr/><div class="mensaje" id="mensajeAnularAI_Mac"><span class="lbinfo"></span></div><hr/>
                    <table>
                        <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                        <tr><td><textarea id="txtObservacionAnularAI_Mac" cols="60" rows="1" class="textUpper clAnularAI_Mac"></textarea></td></tr>
                        <tr><td class="tdCent"><button id="btnAnularAI_Mac">ANULAR</button></td></tr>
                    </table>

                    <p class="titulo1 ui-widget-header ui-corner-all">EMAIL</p>
                    <hr/><div class="mensaje" id="mensajeEnviarEmailAI_Mac"><span class="lbinfo"></span></div><hr/>
                    <table class="w70"
                           <thead>
                            <tr>
                                <th class="w30"></th><th class="w40"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>(*)EMAIL ORIGEN (Institucional)&nbsp;&nbsp;</td>
                                <td><input id="txtEmailOrigenAI_Mac" maxlength="50" class="textUpper tdCent" size="53"></td>
                            </tr>
                            <tr hidden="">
                                <td>(*)CONTRASEÑA&nbsp;&nbsp;</td>
                                <td>
                                    <input id="txtPasswordEmailOrigenAI_Mac" maxlength="50" class="tdCent" type="password">
                                    REPITA
                                    <input id="txtPasswordEmailOrigenRepAI_Mac" maxlength="50" class="tdCent" type="password">
                                </td>
                            </tr>
                            <tr>
                                <td>(*)EMAIL DESTINO&nbsp;&nbsp;</td>
                                <td><input id="txtEmailDestinoAI_Mac" maxlength="50" class="textUpper tdCent clEmailAI_Mac" size="53" disabled=""></td>
                            </tr>
                            <tr>
                                <td>(*)ASUNTO&nbsp;&nbsp;</td>
                                <td><input id="txtAsuntoAI_Mac" maxlength="50" class="tdCent clEmailAI_Mac" size="53"></td>
                            </tr>
                            <tr>
                                <td>(*)MENSAJE&nbsp;&nbsp;</td>
                                <td><textarea rows="10" id="txtMensajeAI_Mac" name="txtObservacionCP_Cat" class="clEmailAI_Mac" cols="50"></textarea></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td><input type="checkbox" id="chkDenSolRecAI_Mac" disabled=""/>&nbsp;DENEGAR SOLICTUD (SE DERIVARÁ A AREA CLIENTE Y SE DARÁ POR ATENDIDO)</td>
                            </tr>
                        </tbody>
                    </table>
                    <br/>
                    <div align="center"><button type="button" id="btnEnviarEmailAI_Mac" name="btnEnviarEmailAI_Mac">Enviar email</button></div>
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">RESULTADOS</p>
                    <hr/><div class="mensaje" id="mensajeResultadosAI_Mac"><span class="lbinfo"></span></div><hr/>
                    <br/>                        
                    <table>
                        <tr>                   
                            <td class="tdIzq tdTop">
                                <table id="tbResultadosAI_Mac"></table>
                                <div id="pTbResultadosAI_Mac"></div>
                            </td>                               
                        </tr>
                    </table>
                -->                
                </div>
            </div>
        </div>
        <input type="hidden" name="idFlujoIncidencia" id="idFlujoIncidencia" value="${flowExecutionUrl}" />
        <input type="hidden" id="hddSelectionAllAI_Mac" name="hddSelectionAllAI_Mac"> 
        <input type="hidden" id="hddIdFilaSeleccionadaAI_Mac"> 
        <input type="hidden" id="hddFuncionLoadCargaDefectoAI_Mac"> 
        <!--<input type="hidden" id="hddEmailUsuarioAI_Mac" value="${emailUsuario}"/>-->
        <input type="hidden" id="hddEmailZonalAI_Mac" value="${emailZonal}"/>
        <input type="hidden" id="hddContrasenaEmailZonalAI_Mac" value='${contrasenaEmailZonal}'/>
        <input type="hidden" id="hddTipologiasAI_Mac"/>
        <input type="hidden" id="hddNumSolicitudAI_Mac"/>
        <div id="dialog_confirmarGenerarReclamoAI_Mac"></div>
        <div id="dialog_confirmarEnviarEmailAI_Mac"></div>
        <div id="dialog_derivarSolicitudAI_Mac"</div>
        <div id="dialog_anularSolicitudAI_Mac"</div>
        <script type="text/javascript">
            var datosAI_Mac = {
                listaProvincias: ${listaProvincias},
                usuarioProvincia: ${usuarioProvincia},
                usuarioDistrito: ${usuarioDistrito},
                usuarioZonal: '${usuarioZonal}',
                fechaActual: '${fechaActual.getFecha()}',
                listaEstadoIncidencia: ${listaEstadoIncidencia},
                listaTipoAreaSolicitud: ${listaTipoAreaSolicitud} 
            };
            ready_mac_administrarIncidencia();
            $(document).ready(function () {
                after_ready_mac_administrarIncidencia();
            });
        </script>
    </body>
</html>

