<%-- 
    Document   : mac_solicitud_aplicacion
    Created on : 31/05/2013, 09:11:24 AM
    Author     : cesar
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div id="divPadre_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO SOLICITUD DE APLICACI&Oacute;N</p> 
            <div>
                <table class="w100">

                    <tr>                        
                        <td colspan="3" class="tdCent">
                            N&deg; DE RESOLUCI&Oacute;N SUNASS&nbsp;&nbsp;&nbsp;
                            <input type="text" id="txtNroResolucionSUNASSSA_Mac" maxlength="10" class="tdCent" size="10" onkeydown="return permiteOnkeyDown(event,'num');" />
                            &nbsp;&nbsp;&nbsp; A&Ntilde;O&nbsp;&nbsp;&nbsp;
                            <input type="text" id="txtIdAnioSA_Mac" name="txtIdAnioSA_Mac" size="5" maxlength="4"  class="textUpper tdCent" />
                            &nbsp;&nbsp;&nbsp;<button type="button" id="btnBuscarSA_Mac">BUSCAR</button>
                        </td>                        
                    </tr>
                </table>
            </div>
            <hr/>
            <div id="msjSA_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE RECURSO  DE APELACI&Oacute;N</span>
            </div>
            <hr/>

            <center>
            
            <table class="w90" cellspacing="3">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>                        
                        <td>N&deg; Reclamo</td>
                        <td><label id="lblNumReclamoSA_Mac" class="txtLabel textSA_Mac"></label></td>
                        <td>Suministro</td>
                        <td><label id="lblNumInscripcionSA_Mac" class="txtLabel textSA_Mac"></label></td>
                        <td>N&deg; Apelacion</td>
                        <td><label id="lblNumApelacionSA_Mac" class="txtLabel textSA_Mac"></label></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td>Estado Reclamo</td>
                        <td><label id="lblEstadoReclamoSA_Mac" class="txtLabel textSA_Mac"></label></td>
                        <td>Resol. Apelada.</td>
                        <td><label id="lblResImpugSA_Mac" class="txtLabel textSA_Mac"></label></td>
                        <!--td>Fec. Notificaci&oacute;n</td>
                        <td><label id="lblFechaNotificaSA_Mac" class="txtLabel textSA_Mac"></label></td-->
                        <td>&nbsp;</td>
                        <td>&nbsp;</td>
                    </tr>
                    <tr>
                        <td>Solicitante</td>
                        <td colspan="3">
                            <label id="lblSolicitanteSA_Mac" class="txtLabel textUpper textSA_Mac"></label>
                        </td>
                        <!--td>Fec. M&aacute;x. Notifica</td>
                        <td><label id="lblFechaMaxNotificaSA_Mac" class="txtLabel textSA_Mac"></label></td-->
                        <td>&nbsp;</td>
                        <td>&nbsp;</td>
                    </tr>
                    <tr>
                        <td>Tipo Problema</td>
                        <td colspan="5">
                            <label id="lblTipoProblemaSA_Mac" class="txtLabel  textUpper textSA_Mac"></label>
                        </td>
                    </tr>
                </tbody>
            </table>
            
            </center>
                
            <hr/>
            <br/>
            <table class="w90">                
                <tr>
                    <td>CONTENIDO</td>
                    <td colspan="4">
                        <textarea id="txtContenidoSA_Mac" cols="80" rows="4" class="textUpper textSA_Mac"></textarea>
                    </td>
                </tr>
            </table>
            <br/>
            <table id="listReFacSa_Mac"></table>
            <div id="pListReFacSa_Mac"></div>                      
            <br/>
            <table class="w90">    
                <tr>
                    <td>
                        <label for="chkEstablecerPromedioSA_Mac">ESTABLECE PROMEDIO</label>
                        <input type="checkbox" id="chkEstablecerPromedioSA_Mac" />
                    </td>
                    <td>METROS C&Uacute;BICOS</td>
                    <td>
                        <input type="text" id="txtMetrosCubicosSA_MAc" size="10" disabled="" maxlength="3" class="tdCent txtEstablecePromSa_MAc" onkeydown="return permiteOnkeyDown(event, 'num');"  />
                    </td>
                    <td>
                        PERIODOS DE FACTURACI&Oacute;N
                    </td>
                    <td>
                        <input type="text" id="txtPeridosFactuacionSA_MAc" size="10" disabled="" maxlength="3" class="tdCent txtEstablecePromSa_MAc" onkeydown="return permiteOnkeyDown(event, 'num');"  />
                    </td>                    
                </tr>
            </table>
            <br/>
            <button type="button" id="btnGuardarSA_Mac" disabled="">GUARDAR</button>
            <input type="hidden" id="hddDescAnioSA_Mac" />
            <input type="hidden" id="hddDescMesSA_Mac" />
            <input type="hidden" id="hddIdMesSA_Mac" />
            <input type="hidden" id="hddIdTipoReclamoProblemaSA_Mac" />
        </div>        
    </div>
</div>
<div id="dialog-ConfirmaGuardarSA_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N">       
</div>
<div id="dialog-detalleReciboSA_Mac">
    <br/>
    <div class="tdCent">
        <span id="mensajeReciboSA_Mac" class="lbinfo">BUSCANDO...</span>
    </div>
    <table>                
        <tr>
            <td class="tdCent" colspan="3">
                <table id="listDetalleSA_Mac"></table>                        
            </td>
        </tr>
        <tr>
            <td class="tdDer"  colspan="3">
                <label class="lbinfo" id="lblResultadoSA_Mac">
                    SE GENERAR&Aacute; UNA                            
                </label>
                <label class="w50 lbinfo" id="lblResultadoNotaSA_Mac"></label>              
            </td>
        </tr>
    </table>    
</div>
<input type="hidden" id="txtHResultadoNotaSA_Mac"/>
<input type="hidden" id="txtHIdCorrRecFacSA_Mac"/>
<input type="hidden" id="txtHCodigoFacSA_Mac"/>

<input type="hidden" id="hddNroApelacionSA_Mac" />
<input type="hidden" id="hddanioResolucionSunassApelacionSA_Mac" />
<input type="hidden" id="hidFechaHoraInicioAtencionSA_Mac">
<script type="text/javascript">
    var objPeriodo = {
                periodo:{ 
                    mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                    anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
                },
                listaMes : JSON.parse('${listaMes}'),
                listaAnio: JSON.parse('${listaAnio}')
            };
    inicializaSA_Mac(objPeriodo);
</script>
