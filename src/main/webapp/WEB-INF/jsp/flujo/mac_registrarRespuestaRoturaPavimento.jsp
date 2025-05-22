<%-- 
    Document   : mac_autorizarRoturaPavimento
    Created on : 19/05/2014, 08:50:55 AM
    Author     : cpulachev
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divPadreRRRP_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR RESPUESTA MUNICIPAL AUTORIZACI&Oacute;N DE ROTURA DEL PAVIMENTO</p>
            <div class="tdCent h30px">
                <label for="txtNumCartaRRRP_Mac">N&deg; CARTA</label>
                <input  type="text" id="txtNumCartaRRRP_Mac" name="txtNumCartaRRRP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="18" class="tdCent" maxlength="15"/>
                <input type="text" id="txtIdCorrZonalRRRP_Mac" name="txtIdCorrZonalRRRP_Mac" size="5" class="tdCent h15px" />
                <input type="text" id="txtDescZonalRRRP_Mac" name="txtDescZonalRRRP_Mac" size="25" class="tdIzq h15px" disabled placeholder="SELECCIONE ZONAL"/>
                <button  type="button" id="btnBuscarRRRP_Mac" name="btnBuscarRRRP_Mac" >BUSCAR</button>
            </div>
            <hr/>
            <div id="mensajeRRRP_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE CARTA ENVIADA A LA MUNICIPALIDAD</span>
            </div>
            <hr/> 
            <div>
                <table class="w90 tdCent" cellspacing="3">
                    <thead>
                        <tr>
                            <th class="w20"></th>
                            <th class="w30"></th>
                            <th class="w20"></th>
                            <th class="w30"></th>
                        </tr>
                    </thead>
                    <tr>
                        <td class="tdIzq">N&deg; CARTA</td>
                        <td class="tdIzq"><input type="text" id="txtCorrCartaRRRP_Mac" name="txtCorrCartaRRRP_Mac" class="tdIzq txtLabel" disabled /></td>                        
                        <td class="tdIzq">N&deg; OFICIO</td>
                        <td class="tdIzq"><input type="text" id="txtNumOficioRRRP_Mac" name="txtNumOficioRRRP_Mac" class="tdIzq txtLabel" disabled /></td>                        
                    </tr>
                    <tr>
                        <td class="tdIzq">SERVICIOS SOLICITADOS</td>
                        <td class="tdIzq"><input type="text" id="txtServiciosSolicitadosRRRP_Mac" name="txtServiciosSolicitadosRRRP_Mac" class="tdIzq txtLabel" disabled/></td>
                        <td class="tdIzq">N&deg; SOLICITUD</td>
                        <td class="tdIzq"><input type="text" id="txtNumSolicitudRRRP_Mac" name="txtNumSolicitudRRRP_Mac" class="tdIzq txtLabel" disabled/></td>                        
                    </tr>
                    <tr>                        
                        <td class="tdIzq">SOLICITANTE</td>
                        <td class="tdIzq" colspan="3"><input type="text" id="txtSolicitanteRRRP_Mac" name="txtSolicitanteRRRP_Mac" class="tdIzq txtLabel" disabled/></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">DIRECCI&Oacute;N</td>
                        <td class="tdIzq" colspan="3"><input type="text" id="txtDireccionPredioRRRP_Mac" name="txtDireccionPredioRRRP_Mac" class="tdIzq txtLabel" disabled /></td>
                    </tr>
                    <tr class="h15px"><td colspan="4"></td></tr>
                </table>
            </div>
            <div>
                <table class="w80 tdCent" cellspacing="3">
                    <thead>
                        <tr>
                            <th class="w40"></th>
                            <th class="w60"></th>
                        </tr>
                    </thead>
                    <tr>
                        <td colspan="2" class="tdCent">
                            <div class="tdIzq w100"><strong>DATOS DOCUMENTO MUNICIPALIDAD</strong><hr/></div>
                        </td>
                    </tr>
                    <tr class="h10px"><td colspan="2"></td></tr>
                    <tr>
                        <td class="tdDer">
                            <label for="txtDocumentoMunicipalidadRRRP_Mac">(*) N&deg; DOCUMENTO MUNICIPALIDAD</label>                        
                        </td>
                        <td class="tdIzq">
                            <input type="text" id="txtDocumentoMunicipalidadRRRP_Mac" name="txtDocumentoMunicipalidadRRRP_Mac" maxlength="30" size="60" class="tdCent"
                                   title="Ingrese el N&uacute;mero Documento de la Municipalidad respondiendo a Carta de Rotura Pavimento" disabled/>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdDer">
                            <label for="txtFechaDocumentoMunicipalidadRRRP_Mac">(*) FECHA DOCUMENTO MUNICIPALIDAD</label>
                        </td>
                        <td class="tdIzq">
                            <input type="text" id="txtFechaDocumentoMunicipalidadRRRP_Mac" name="txtFechaDocumentoMunicipalidadRRRP_Mac" size="30" class="tdCent"
                                   title="Ingrese la Fecha del Documento de la Municipalidad respondiendo a Carta de Rotura Pavimento" disabled readonly/>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdDer">
                            <label for="txtObservacionRRRP_Mac">OBSERVACI&Oacute;N</label>
                        </td>
                        <td class="tdIzq">
                            <textarea id="txtObservacionRRRP_Mac" cols="60" rows="1" class="textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion_coma')"></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdCent" colspan="2">
                            <input type="checkbox" id="chkAutorizarRoturaPavimento" name="chkAutorizarRoturaPavimento" disabled/>&ensp;<label for="chkAutorizarRoturaPavimento">AUTORIZAR ROTURA DE PAVIMENTO</label>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdCent" colspan="2">
                            <label id="lblMensajeRRRP_Mac" ></label>
                        </td>
                    </tr>
                </table>                
            </div>
            <br/>
            <div>
                <button id="btnGuardarRRRP_Mac">GUARDAR</button>           
                <button id="btnCerrarRRRP_Mac">CERRAR</button>           
            </div>
        </div>
    </div>
    <div id="dialog-confirmaRRRP_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-CancelarRRRP_Mac"></div>
    <input type="hidden" id="txtHOficioNumeroRRRP_Mac" name="txtHOficioNumeroRRRP_Mac"/>
    <input type="hidden" id="txtHOficioAnioRRRP_Mac" name="txtHOficioAnioRRRP_Mac"/>
    <input type="hidden" id="txtHCorrCartaRRRP_Mac" name="txtHCorrCartaRRRP_Mac"/>
</div>
<script type="text/javascript">
    $().ready(function(){            
        inicializar_mac_registrarRespuestaRoturaPavimento('${fechaActual.getFecha()}',${listaZonales});
    });
</script>
