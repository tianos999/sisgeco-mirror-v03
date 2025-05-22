
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRN_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR NOTIFICACIÓN</p>
            <div>
                <div hidden="true">
                <br/>
                PROVINCIA&nbsp;
                <input type="text" id="txtIdProvinciaRN_Mac" size="5" maxlength="4"  class="textUpper tdCent"/>
                <input type="text" id="txtDescProvinciaRN_Mac" size="12" maxlength="8" readonly class="textUpper" />
                &nbsp;&nbsp;
                DISTRITRO&nbsp;
                <input type="text" id="txtIdDistritoRN_Mac" size="5" maxlength="4"  class="textUpper tdCent"/>
                <input type="text" id="txtDescDistritoRN_Mac" size="12" maxlength="8" readonly class="textUpper " /> 
                <br/>
                </div>
                <br/>
                DOCUMENTO A NOTIFICAR&nbsp;
                <input type="text" id="txtIdTipoDocumentoNotificarTRN_Mac" size="5" maxlength="4"  class="textUpper tdCent"/>
                <input type="text" id="txtDesDocumentoNotificarRN_Mac" size="40" maxlength="40" readonly class="textUpper " /> 
                <br/><br/>                
                <!--
                <input type="radio" id="rdReclamoRN_Mac" checked="" name="rdTipoBusquedaRN_Mac" />
                <label for="rdReclamoRN_Mac"> RECLAMO</label>
                &nbsp;&nbsp;
                <input type="radio" id="rdReconsideracionRN_Mac" name="rdTipoBusquedaRN_Mac" />
                <label for="rdReconsideracionRN_Mac"> RECONSIDERACION</label>
                <br/><br/>
                -->
                <label class="consumoAtipicoRNMac" >MES</label>
                <input class="consumoAtipicoRNMac tdCent" size="2" type="text" id="txtIdMesRN_Mac" name="txtIdMesRN_Mac" />
                <input class="consumoAtipicoRNMac" type="hidden" id="txtDescMesRN_Mac" name="txtDescMesRN_Mac" disabled/>
                <label class="consumoAtipicoRNMac" >A&Ntilde;O</label>
                <input class="consumoAtipicoRNMac tdCent" size="5" type="text" id="txtIdAnioRN_Mac" name="txtIdAnioRN_Mac" />
                <input class="consumoAtipicoRNMac" type="hidden" id="txtDescAnioRN_Mac" name="txtDescAnioRN_Mac" disabled />
                
                N°&nbsp;
                <input type="text" id="txtNumDocumentoRN_Mac" name="txtNumDocumentoRN_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="20" class="tdCent" maxlength="15" placeholder="B&Uacute;S. AVANZADA F3"/>
                &nbsp;
                <button type="button" id="btnBuscarRN_Mac" name="btnBuscarRN_Mac" >BUSCAR</button>
                <br/>
            </div>
            <br/>
            <hr/>
            <div id="mensajeRN_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N° DOCUMENTO</span>
            </div>
            <hr/> 
            <div id="divReclamoReconsideracionRN_Mac" class="clRegistrarNotificacion">
                <table class="w95" cellspacing="3" id="tablaDatosNegociacionRN_Mac">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>                        
                            <td>N&uacute;mero Documento</td>
                            <td><label id="lblNumDocumentoRN_Mac" class="txtLabel"></label></td>
                            <td>Fecha Reclamo</td>
                            <td><label id="lblFechaReclamoRN_Mac" class="txtLabel"></label>&nbsp;<label id="lblHoraReclamo_Mac" class="txtLabel"></label></td>
                            <td>Estado Reclamo</td>
                            <td><label id="lblEstadoReclamoRN_Mac" class="txtLabel"></label></td>                                                                        
                        </tr>
                        <tr>                       
                            <td>Suministro</td>
                            <td><label id="lblNumInscripcionRN_Mac" class="txtLabel"></label></td>
                            <td>Acta de negociaci&oacute;n</td>
                            <td><label id="lblNumNegociacionRN_Mac" class="txtLabel"></label></td>
                            <td>Fecha negociaci&oacute;n</td>
                            <td><label id="lblFechaNegociacionRN_Mac" class="txtLabel"></label></td>
                        </tr>

                        <tr>
                            <td>Tipo reclamo</td>
                            <td colspan="3">
                                <label id="lblTipoReclamoRN_Mac" class="txtLabel  textUpper"></label>
                            </td>
                            <td>N° Resolución</td>
                            <td colspan="3">
                                <label id="lblNumResolucionRN_Mac" class="txtLabel textUpper"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>Solicitante</td>
                            <td colspan="3">
                                <label id="lblSolicitanteRN_Mac" class="txtLabel textUpper"></label>
                            </td>
                            <td>Fecha Resolución</td>
                            <td colspan="3">
                                <label id="lblFechaResolucionRN_Mac" class="txtLabel textUpper"></label>
                            </td>
                            <!--<td>Última autorización</td>
                            <td colspan="3">
                                <label id="lblUltimaAutorizacionRN_Mac" class="txtLabel textUpper"></label>
                            </td>-->
                        </tr>
                    </tbody>
                </table>                
            </div>
            <div id="divConsumoAtipicoRN_Mac" class="clRegistrarNotificacion">
                <table class="w95" cellspacing="3" id="tablaDatosConsumoAtipicoRN_Mac">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>                        
                            <td>Suministro</td>
                            <td><label id="lblSuministroRN_Mac" class="txtLabel clDatNot"></label></td>
                            <td>Mes/A&ntilde;o</td>
                            <td colspan="3"><label id="lblMesAnioRN_Mac" class="txtLabel textUpper clDatNot"></label>
                                <label type="hidden" id="hddIdMesConsumoAtipicoRN_Mac" class="clDatNot fgoculto"></label>
                                <label type="hidden" id="hddIdAnioConsumoAtipicoRN_Mac" class="clDatNot fgoculto"></label>
                            </td> 
                        </tr>
                        <tr>                       
                            <td>DNI/CE</td>
                            <td><label id="lblDniCeRN_Mac" class="txtLabel clDatNot"></label>
                                <label id="hddIdTipoDocumentoRN_Mac" class="clDatNot fgoculto"></label>
                                <label id="hddDescTipoDocumentoRN_Mac" class="clDatNot fgoculto"></label>
                            </td>
                            <td>Nombre Usuario</td>
                            <td colspan="3"><label id="lblNombreUsuarioRN_Mac" class="txtLabel textUpper clDatNot"></label></td>  
                        </tr>
                        <tr>
                            <td>Direcci&oacute;n</td>
                            <td colspan="5"><label id="lblDireccionRN_Mac" class="txtLabel textUpper clDatNot"></label></td>
                        </tr>
                        <tr>
                            <td>Fecha Determinaci&oacute;n</td>
                            <td><label id="lblFechaDeterminacionRN_Mac" class="txtLabel clDatNot"></label></td>
                            <td>Fecha Verificaci&oacute;n</td>
                            <td><label id="lblFechaVerificacionRN_Mac" class="txtLabel clDatNot"></label></td>
                        </tr>
                    </tbody>
                </table>                
            </div>
            <div id="divFactibilidadRN_Mac" class="clRegistrarNotificacion">
                <table class="w95" cellspacing="3" id="tablaDatosNegociacionRN_Mac">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>                        
                            <td>N&uacute;mero Documento</td>
                            <td><label id="lblNumSolicituddRN_Mac" class="txtLabel"></label></td>
                            <td>Fecha solicitud</td>
                            <td><label id="lblFechaFactibilidadRN_Mac" class="txtLabel"></label></td>
                            <td>Estado reclamo</td>
                            <td><label id="lblEstadoReclamoRN_Mac" class="txtLabel"></label></td>                                                                        
                        </tr>                        
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="divNotificacionesRN_Mac" style="width: auto;">
                <p class="titulo1 ui-widget-header ui-corner-all">NOTIFICACIONES</p>  
                <hr/>
                <div id="mensajeNotRN_Mac" class="mensaje">
                    <span class="lbinfo">NOTIFICACIONES REALIZADAS</span>
                </div>
                <hr/>
                <br>
                <div class="w100" align="center" >
                    <table class="w70 tdCent">
                        <!--<input type="text" size="20" id="txtIdCorrActividadRN_Mac" name="txtIdCorrActividadRN_Mac" class="tdIzq" disabled readonly hidden="true"/>-->                        
                        <!--<tr class="tdIzq">
                            <td>(*) N&Uacute;MERO VISITA</td>
                            <td>
                                <input type="text" size="5" id="txtNumeroVisitaRN_Mac" name="txtNumeroVisitaRN_Mac" class="tdIzq clDatNot" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                            </td>
                        </tr>-->
                        <tr class="tdIzq normalRNMac">
                            <td>(*) NOTIFICADO EN SEDE</td>
                            <td>
                                <input type="checkbox" id="chkFlagNotificacionEnSedeRN_Mac" class="tdIzq clDatNot"/>
                            </td>
                        </tr>
                        <tr class="tdIzq normalRNMac">
                            <td>(*) PREDIO DESOCUPADO</td>
                            <td>
                                <input type="checkbox" id="chkFlagPredioDesocupadoRN_Mac" class="tdIzq clDatNot"/>
                            </td>
                        </tr>
                        <tr class="tdIzq normalRNMac">
                            <td>(*) PREDIO EQUIVOCADO</td>
                            <td>
                                <input type="checkbox" id="chkFlagPredioEquivocadoRN_Mac" class="tdIzq clDatNot"/>
                            </td>
                        </tr>
                        <tr class="tdIzq normalRNMac">
                            <td>(*) PREDIO INEXISTENTE</td>
                            <td>
                                <input type="checkbox" id="chkFlagPredioInexistenteRN_Mac" class="tdIzq clDatNot"/>
                            </td>
                        </tr>
                        <tr class="tdIzq">
                            <td>(*) FECHA NOTIFICACI&Oacute;N</td>
                            <td>
                                <input type="text" size="11" id="txtFechaNotificacionRN_Mac" name="txtFechaNotificacionRN_Mac" class="tdIzq clDatNot" readonly="true" />
                            </td>
                        </tr>
                        <tr class="tdIzq ocultoAtipico">
                            <td>(*) HORA NOTIFICACI&Oacute;N</td>
                            <td>
                                <input type="text" size="15" id="txtHoraNotificacionRN_Mac" name="txtHoraNotificacionRN_Mac" class="tdIzq clDatNot textUpper" />
                            </td>
                        </tr>
                        <tr class="tdIzq ocultoAtipico">
                            <td>(*) ID USUARIO NOTIFICACI&Oacute;N</td>
                            <td>
                                <input type="text" size="15" id="txtIdUsuarioNotificacionRN_Mac" name="txtIdUsuarioNotificacionRN_Mac" class="tdCent clDatNot" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num_car');"/>
                            </td>
                        </tr>
                        <tr class="tdIzq ocultoAtipico">
                            <td>(*) USUARIO NOTIFICACI&Oacute;N</td>
                            <td>
                                <input type="text" size="35" id="txtNombreUsuarioNotificacionRN_Mac" name="txtNombreUsuarioNotificacionRN_Mac" class="tdIzq textUpper clDatNot" onkeydown="return permiteOnkeyDown(event, 'car');" readonly="true"/>
                            </td>
                        </tr>
                        <tr class="tdIzq">
                            <td>(*) TIPO ENTREGA NOTIFICACI&Oacute;N</td>
                            <td>
                                <input type="text" id="txtIdTipoEntregaNotificacionRN_Mac" name="txtIdTipoEntregaNotificacionRN_Mac" class="textUpper clDatNot tdCent" size="5" class="tdCent clDatNot"/>
                                <input type="text" id="txtDesTipoEntregaNotificacionRN_Mac" name="txtDesTipoEntregaNotificacionRN_Mac" class="textUpper clDatNot" readonly  maxlength="20" size="17"/>
                            </td>
                        </tr>
                        <tr class="tdIzq ocultoAtipico">
                            <td>(*) TIPO FILIACI&Oacute;N</td>
                            <td>
                                <input type="text" id="txtIdTipoFiliacionTRN_Mac" name="txtIdTipoFiliacionTRN_Mac" class="tdCent textUpper clDatNot" size="5" class="tdCent clDatNot" />
                                <input type="text" id="txtDesTipoFiliacionRN_Mac" name="txtDesTipoFiliacionRN_Mac" class="textUpper clDatNot" readonly  maxlength="20" size="17"/>
                                <input type="text" id="txtDesTipoFiliacionAuxRN_Mac" name="txtDesTipoFiliacionAuxRN_Mac" class="textUpper clDatNot"  maxlength="100" size="25" hidden="true"/>
                            </td>
                        </tr>
                        <tr class="tdIzq">
                            <td>(*) TIPO DOCUMENTO</td>
                            <td>
                                <input type="text" id="txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac" name="txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac" class="tdCent textUpper clDatNot" size="5">
                                <input type="text" id="txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac" name="txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac"  class="tdCent textUpper clDatNot" readonly size="17">
                            </td>
                        </tr>
                        <tr class="tdIzq">
                            <td>(*) ID CLIENTE RECEPCI&Oacute;N</td>
                            <td>
                                <input type="text" size="15" id="txtIdClienteRecepcionNotificacionRN_Mac" name="txtIdClienteRecepcionNotificacionRN_Mac" class="tdCent clDatNot" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                            </td>
                        </tr>
                        <tr class="tdIzq">
                            <td>(*) CLIENTE RECEPCI&Oacute;N</td>
                            <td>
                                <input type="text" size="49" id="txtNombreClienteRecepcionNotificacionRN_Mac" name="txtNombreClienteRecepcionNotificacionRN_Mac" class="tdIzq textUpper clDatNot"  onkeydown="return permiteOnkeyDown(event, 'car');"/>
                            </td>
                        </tr>
                        <tr class="tdIzq">
                            <td>(*) N° C&Eacute;DULA NOTIFICACI&Oacute;N</td>
                            <td>
                                <input type="text" size="15" id="txtNumeroCedulaNotificacionRN_Mac" name="txtNumeroCedulaNotificacionRN_Mac" class="tdIzq textUpper clDatNot" onkeydown="return permiteOnkeyDown(event, 'num_car');"/>
                            </td>
                        </tr>
                        <tr class="tdIzq consumoAtipicoRNMac">
                            <td>(*) FECHA PROGRAMADA PARA INSPECCI&Oacute;N</td>
                            <td>
                                <input type="text" size="15" id="txtFechaProgramadaInspeccionRN_Mac" name="txtFechaProgramadaInspeccionRN_Mac" class="tdIzq textUpper clDatNot" onkeydown="return permiteOnkeyDown(event, 'num_car');" readonly="true"/>
                            </td>
                        </tr>
                        <tr class="tdIzq consumoAtipicoRNMac">
                            <td>(*) HORA PROGRAMADA (Rango 2 horas)</td>
                            <td>
                                <input type="text" size="15" id="txtHoraProgramadaInspeccionRN_Mac" name="txtHoraProgramadaInspeccionRN_Mac" class="tdIzq textUpper clDatNot" onkeydown="return permiteOnkeyDown(event, 'num_car');"/>
                            </td>
                        </tr>
                        <tr class="tdIzq ocultoAtipico">
                            <td>CARACTER&Iacute;STICA FACHADA</td>
                            <td>
                                <textarea id="txtCaracteristicaFachadaRN_Mac" name="txtCaracteristicaFachadaRN_Mac" class="textUpper clDatNot" rows="3" cols="29"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'all');"></textarea>
                            </td>
                        </tr>
                        <tr class="tdIzq ocultoAtipico">
                            <td>N° SUMINISTRO ENERG&Iacute;A EL&Eacute;CTRICA</td>
                            <td>                                
                                <input type="text" size="33" id="txtNumSuministroEnergiaElectricaRN_Mac" name="txtNumSuministroEnergiaElectricaRN_Mac" class="tdIzq textUpper clDatNot" onkeydown="return permiteOnkeyDown(event, 'num_car');"/>
                            </td>
                        </tr>
                        <tr class="tdIzq ocultoAtipico">
                            <td>OBSERVACI&Oacute;N</td>
                            <td>
                                <textarea id="txtObservacionNotificacionRN_Mac" name="txtObservacionNotificacionRN_Mac" class="textUpper clDatNot" rows="3" cols="29"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'all');"></textarea>
                            </td>
                        </tr>
                        <tr class="tdIzq">
                            <td><br/><br/></td>                            
                            <td>
                                <button id="btnAgregarNotificacionRN_Mac">AGREGAR NOTIFICACI&Oacute;N</button>
                            </td>
                            <td><br/><br/></td>                            
                        </tr>

                    </table>
                    <br/>
                    <table id="tablaNotificacionesRN_Mac"></table><div id="pTablaNotificacionesRN_Mac"></div>
                </div>                  
            </div>
            <br/>
            <div>
                <button id="btnNuevoRN_Mac">NUEVO</button>
                <button id="btnRegistrarRN_Mac">REGISTRAR</button>
                <!--<button id="btnImprimirDocumentoNotificadoRN_Mac">IMPRIMIR DOCUMENTO NOTIFICADO</button>-->
                <button id="btnImprimirCedulaNotificacionRN_Mac">IMPRIMIR C&Eacute;DULA</button>
                <button id="btnCerrarRN_Mac">CERRAR</button>           
            </div>  
            <input type="hidden" id="txtHFlujoRN_Mac" value="${flowExecutionUrl}"/>
            <!--<input type="hidden" id="txtHNumNegociacionRN_Mac"/>-->
            <input type="hidden" id="txtHIdTipoDocumentoNotificarTRN_Mac"/>
            <input type="hidden" id="txtHIdCorrDocumentoNotificarTRN_Mac"/>
            <input type="hidden" id="txtHIdProvinciaRN_Mac"/>
            <input type="hidden" id="txtHIdDistritoRN_Mac"/>
            <input type="hidden" id="txtHFlagNotificacionEnSedeRN_Mac"/>
            <input type="hidden" id="txtHActivaF4RN_Mac"/>
            <input type="hidden" id="txtHIdTipoDocumentoClienteReclamoRN_Mac"/>
            <input type="hidden" id="txtHIdClienteReclamoRN_Mac"/>
            <input type="hidden" id="txtHNombreClienteReclamoRN_Mac"/>
            <input type="hidden" id="txtHFlagEnSedeRN_Mac"/>
            <div id="dialog-confirmarRN_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
            <div id="dialog-cancelarRN_Mac"></div> 
        </div>        
    </div>
</div>
<script type="text/javascript">
    var listaTipoEntregaNotificacion = ${listaTipoEntregaNotificacion};
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    var listaDocumentoNotificar = ${listaDocumentoNotificar};
    var listaNotificador = ${listaNotificador};
    var listaTipoFiliacion = ${listaTipoFiliacion};
    var listaTipoDocumento = ${listaTipoDocumento};
    var usuarioLogueadoDNI = '${usuarioLogueadoDNI}';
    var listaMes = JSON.parse('${listaMes}');
    var listaAnio = JSON.parse('${listaAnio}');
    $("#btnNuevoRN_Mac").click(function(){
        cargaDinamicoComercial($("#txtHFlujoRN_Mac").val(), 'recargar', '#divPadreRN_Mac');
    });
    $(document).ready(function(){            
        inicializar_mac_registrarNotificacion();
    });
</script>
