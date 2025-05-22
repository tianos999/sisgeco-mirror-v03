
<div id="divPadreARFPR_MAC">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR REVERTIR FINALIZACI&Oacute;N DE PROCESO DE RECLAMO</p>

            <div class="tdCent h30px">
                N° RECLAMO&nbsp;
                <input type="text" id="txtIdCorrReclamoARFPR_MAC" name="txtIdCorrReclamoARFPR_MAC" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15"/>
                &nbsp;
                <button type="button" id="btnBuscarARFPR_MAC" name="btnBuscarARFPR_MAC" >BUSCAR</button>
                <br/>
            </div>
            <hr/>

            <div id="mensajeARFPR_MAC" class="mensaje">
                <span class="lbinfo">INGRESE N° RECLAMO</span>
            </div>
            <hr/> 
            <div>
                <table class="w75" cellspacing="3" id="tablaDatosNegociacionARFPR_MAC">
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
                            <td>N&uacute;mero reclamo</td>
                            <td><label id="lblNumReclamoARFPR_MAC" class="txtLabel"></label></td>
                            <td>Fecha reclamo</td>
                            <td><label id="lblFechaReclamoARFPR_MAC" class="txtLabel"></label></td>
                            <td>Estado reclamo</td>
                            <td><label id="lblEstadoReclamoARFPR_MAC" class="txtLabel"></label></td>
                        </tr>

                        <tr>
                            <td>Tipo reclamo</td>
                            <td colspan="3">
                                <label id="lblTipoReclamoARFPR_MAC" class="txtLabel  textUpper"></label>
                            </td>
                        </tr>
                        <tr>                       
                            <td>Suministro</td>
                            <td><label id="lblNumInscripcionARFPR_MAC" class="txtLabel"></label></td>
                            <td>Titular</td>
                            <td colspan="3">
                                <label id="lblTitularARFPR_MAC" class="txtLabel textUpper"></label>
                            </td> 
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) MOTIVO </strong></td></tr>
                <tr><td><textarea id="txtMotivoARFPR_MAC" cols="60" rows="4" class="textUpper"></textarea></td></tr>
            </table>
            <br/>
            <div>
                <button id="btnNuevoARFPR_MAC" name="btnNuevoARFPR_MAC">NUEVO</button>           
                <button id="btnAutorizarARFPR_MAC">AUTORIZAR</button>           
                <button id="btnCerrarARFPR_MAC">CERRAR</button>           
            </div>
        </div>

    </div>   
    <input type="hidden" id="txtHNidCorrReclamoARFPR_MAC"/>
    <input type="hidden" id="txtHFlujoARFPR_MAC" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmarARFPR_MAC" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarARFPR_MAC"></div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_mac_mac_autorizarRevertirFinalizarProcesoReclamo();
    });
</script>

