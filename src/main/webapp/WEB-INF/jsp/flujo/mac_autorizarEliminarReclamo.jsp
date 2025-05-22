
<div id="divPadreAER_MAC">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR ELIMINACIÓN DE RECLAMO</p>

            <div class="tdCent h30px">
                N° RECLAMO&nbsp;
                <input type="text" id="txtIdCorrReclamoAER_MAC" name="txtIdCorrReclamoAER_MAC" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15"/>
                &nbsp;
                <button type="button" id="btnBuscarAER_MAC" name="btnBuscarAER_MAC" >BUSCAR</button>
                <br/>
            </div>
            <hr/>

            <div id="mensajeAER_MAC" class="mensaje">
                <span class="lbinfo">INGRESE N° RECLAMO</span>
            </div>
            <hr/> 
            <div>
                <table class="w75" cellspacing="3" id="tablaDatosNegociacionAER_MAC">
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
                            <td><label id="lblNumReclamoAER_MAC" class="txtLabel"></label></td>
                            <td>Fecha reclamo</td>
                            <td><label id="lblFechaReclamoAER_MAC" class="txtLabel"></label></td>
                            <td>Estado reclamo</td>
                            <td><label id="lblEstadoReclamoAER_MAC" class="txtLabel"></label></td>
                        </tr>

                        <tr>
                            <td>Tipo reclamo</td>
                            <td colspan="3">
                                <label id="lblTipoReclamoAER_MAC" class="txtLabel  textUpper"></label>
                            </td>
                        </tr>
                        <tr>                       
                            <td>Suministro</td>
                            <td><label id="lblNumInscripcionAER_MAC" class="txtLabel"></label></td>
                            <td>Titular</td>
                            <td colspan="3">
                                <label id="lblTitularAER_MAC" class="txtLabel textUpper"></label>
                            </td> 
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) MOTIVO </strong></td></tr>
                <tr><td><textarea id="txtMotivoAER_MAC" cols="60" rows="1" class="textUpper"></textarea></td></tr>
            </table>
            <br/>
            <div>
                <button id="btnNuevoAER_MAC" name="btnNuevoAER_MAC">NUEVO</button>           
                <button id="btnAutorizarAER_MAC">AUTORIZAR</button>           
                <button id="btnCerrarAER_MAC">CERRAR</button>           
            </div>
        </div>

    </div>   
    <input type="hidden" id="txtHNidCorrReclamoAER_MAC"/>
    <input type="hidden" id="txtHFlujoAER_MAC" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmarAER_MAC" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAER_MAC"></div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_mac_autorizarEliminarRevertirReclamo();
    });
</script>

