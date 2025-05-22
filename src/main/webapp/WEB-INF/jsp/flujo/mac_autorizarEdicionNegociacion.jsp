
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAEN_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR EDICIÓN NEGOCIACION</p>
            <div class="tdCent h30px">
                <input type="radio" id="rdReclamoAEN_Mac" checked="" name="rdTipoBusquedaAEN_Mac" />
                <label for="rdReclamoAEN_Mac"> RECLAMO</label>
                &nbsp;&nbsp;
                <input type="radio" id="rdReconsideracionAEN_Mac" name="rdTipoBusquedaAEN_Mac" />
                <label for="rdReconsideracionAEN_Mac"> RECONSIDERACION</label>
                <br/><br/>
                N° DOCUMENTO&nbsp;
                <input type="text" id="txtNumDocumentoAEN_Mac" name="txtNumDocumentoAEN_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15" placeholder="B&Uacute;S. AVANZADA F3"/>
                &nbsp;
                <button type="button" id="btnBuscarAEN_Mac" name="btnBuscarAEN_Mac" >BUSCAR</button>
                <br/>
            </div>
            <br/><br/><br/>
            <hr/>
            <div id="mensajeAEN_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N° DOCUMENTO</span>
            </div>
            <hr/> 
            <div>
            <table class="w95" cellspacing="3" id="tablaDatosNegociacionAEN_Mac">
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
                        <td>N&uacute;mero documento</td>
                        <td><label id="lblNumDocumentoAEN_Mac" class="txtLabel"></label></td>
                        <td>Suministro</td>
                        <td><label id="lblNumInscripcionAEN_Mac" class="txtLabel"></label></td>
                        <td>N° negociaci&oacute;n</td>
                        <td><label id="lblNumNegociacionAEN_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>                       
                        <td>Fecha reclamo</td>
                        <td><label id="lblFechaReclamoAEN_Mac" class="txtLabel"></label></td>
                        <td>Estado reclamo</td>
                        <td><label id="lblEstadoReclamoAEN_Mac" class="txtLabel"></label></td>
                        <td>Fecha negociaci&oacute;n</td>
                        <td><label id="lblFechaNegociacionAEN_Mac" class="txtLabel"></label></td>
                    </tr>

                    <tr>
                        <td>Tipo reclamo</td>
                        <td colspan="3">
                            <label id="lblTipoReclamoAEN_Mac" class="txtLabel  textUpper"></label>
                        </td>
                        <td>N° Resolución</td>
                        <td colspan="3">
                            <label id="lblNumResolucionAEN_Mac" class="txtLabel textUpper"></label>
                        </td>
                    </tr>
                    <tr>
                        <td>Solicitante</td>
                        <td colspan="3">
                            <label id="lblSolicitanteAEN_Mac" class="txtLabel textUpper"></label>
                        </td> 
                        <td>Última autorización</td>
                        <td colspan="3">
                            <label id="lblUltimaAutorizacionAEN_Mac" class="txtLabel textUpper"></label>
                        </td>
                    </tr>
                </tbody>
            </table>
            </div>
            <br/>
            <div class="tdCent">
                <input type="checkbox" id="chkResolucionAEN_Mac" class="clChkResolucionAEN_Mac"/>
                <label for="chkResolucionAEN_Mac" class="clChkResolucionAEN_Mac">RESOLUCIÓN</label>                
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;                
                <input type="checkbox" id="chkActaAEN_Mac" class="clChkActaAEN_Mac"/>
                <label for="chkActaAEN_Mac" class="clChkActaAEN_Mac">ACTA</label>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <input type="checkbox" id="chkReciboAEN_Mac" class="clChkRecibosAEN_Mac"/>
                <label for="chkReciboAEN_Mac" class="clChkRecibosAEN_Mac">RECIBOS</label>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionAEN_Mac" cols="60" rows="1" class="textUpper"></textarea></td></tr>
            </table>
            <br/>
            <div>
                <button id="btnNuevoAEN_Mac" name="btnNuevoAEN_Mac">NUEVO</button>           
                <button id="btnAutorizarAEN_Mac">AUTORIZAR</button>           
                <button id="btnCerrarAEN_Mac">CERRAR</button>           
            </div>
        </div>
        
    </div>   
    <input type="hidden" id="txtHFlujoAEN_Mac" value="${flowExecutionUrl}"/>
    <input type="hidden" id="txtHNumNegociacionAEN_Mac"/>
    <div id="dialog-confirmarAEN_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAEN_Mac"></div>
</div>
<script type="text/javascript">
    var paramResolucion=${paramResolucion};
    var paramActa=${paramActa};
    var paramRecibo=${paramRecibo};
    $(document).ready(function(){            
        inicializar_mac_autorizarEdicionNegociacion();
    });
</script>