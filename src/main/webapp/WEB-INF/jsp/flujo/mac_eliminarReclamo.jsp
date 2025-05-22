
<div id="divPadreER_MAC">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ELIMINAR RECLAMO</p>

            <div class="tdCent h30px">
                N° RECLAMO&nbsp;
                <input type="text" id="txtIdCorrReclamoER_MAC" name="txtIdCorrReclamoER_MAC" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15"/>
                &nbsp;
                <button type="button" id="btnBuscarER_MAC" name="btnBuscarER_MAC" >BUSCAR</button>
                <br/>
            </div>
            <hr/>

            <div id="mensajeER_MAC" class="mensaje">
                <span class="lbinfo">INGRESE N° RECLAMO</span>
            </div>
            <hr/> 
            <div>
                <table class="w75" cellspacing="3" id="tablaDatosNegociacionER_MAC">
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
                            <td><label id="lblNumReclamoER_MAC" class="txtLabel"></label></td>
                            <td>Fecha reclamo</td>
                            <td><label id="lblFechaReclamoER_MAC" class="txtLabel"></label></td>
                            <td>Estado reclamo</td>
                            <td><label id="lblEstadoReclamoER_MAC" class="txtLabel"></label></td>
                        </tr>

                        <tr>
                            <td>Tipo reclamo</td>
                            <td colspan="3">
                                <label id="lblTipoReclamoER_MAC" class="txtLabel  textUpper"></label>
                            </td>
                        </tr>
                        <tr>                       
                            <td>Suministro</td>
                            <td><label id="lblNumInscripcionER_MAC" class="txtLabel"></label></td>
                            <td>Titular</td>
                            <td colspan="3">
                                <label id="lblTitularER_MAC" class="txtLabel textUpper"></label>
                            </td> 
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) MOTIVO </strong></td></tr>
                <tr><td><textarea id="txtMotivoER_MAC" cols="60" rows="1" class="textUpper"></textarea></td></tr>
            </table>
            <br/>
            <div>
                <button id="btnNuevoER_MAC" name="btnNuevoER_MAC">NUEVO</button>           
                <button id="btnEliminarER_MAC">ELIMINAR</button>           
                <button id="btnCerrarER_MAC">CERRAR</button>           
            </div>
        </div>

    </div>   
    <input type="hidden" id="txtHNidCorrReclamoER_MAC"/>
    <div id="dialog-confirmarER_MAC" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <input type="hidden" id="txtHFlujoER_MAC" value="${flowExecutionUrl}"/>
    <div id="dialog-cancelarER_MAC"></div>
</div>

<script type="text/javascript">
    $(document).ready(function () {
        inicializar_mac_eliminarReclamo();
    });
</script>

