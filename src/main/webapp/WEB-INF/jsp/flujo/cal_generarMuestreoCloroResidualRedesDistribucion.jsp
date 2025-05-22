<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divGMCRRD" style="display: none;">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR MUESTREO EN REDES DE DISTRIBUCION</p>
            <hr/>
            <div id="mensajeGMCRRD" class="mensaje">
                <span class="lbinfo">GENERACI&Oacute;N DE MUESTREO ALEATORIO</span>
            </div>
            <hr/>
            <div>
                <table class="w100" cellspacing="7">
                    <tbody>
                        <tr>
                            <td>PROV.&nbsp;
                                <input id="txt_idZonalGMCRRD" class="tdCent" type="text" tabindex="2" onkeypress="return (event, 'num_car')" maxlength="3" size="2" name="txt_idZonalGMCRRD">
                                <input id="txt_descZonalGMCRRD" class="textUpper" type="text" readonly="" size="10" maxlength="15" name="txt_descZonalGMCRRD">
                            </td>
                            <td>DIST.&nbsp;
                                <input id="txt_idLocalidadGMCRRD" class="tdCent" type="text" tabindex="2" onkeypress="return (event, 'num_car')" maxlength="3" size="2" name="txt_idLocalidadGMCRRD">
                                <input id="txt_descLocalidadGMCRRD" class="textUpper" type="text" readonly="" size="10" maxlength="15" name="txt_descLocalidadGMCRRD">
                            </td>
                            <td>FECHA INICIO&nbsp;<input style="width: 60px;" id="txt_FechaInicioGMCRRD" type="text" readonly="" /></td>
                            <td>FECHA FINAL&nbsp;<input style="width: 60px;" id="txt_FechaFinGMCRRD" type="text" readonly="" /></td>
                            <td>
                                <button id="btnBuscarGMCRRD">BUSCAR</button>
                            </td>
                        </tr>
                    </tbody>                    
                </table>                
            </div>
            <hr/>
            <br/>
            <div id="divGMCRRDC">
                <table id="tbDepPenGMCRRDC">
                </table>
                <div id="p_tbDepPenGMCRRDC"></div>
            </div>
            <br/>
            <br/>
            <div>
                <button id="btnTodosGMCRRD">Generar Todos</button>
                <button id="btnGuardarGMCRRD">Guardar</button>
            </div>
            <br/>
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGenerarTodosMCRRDC" ></div> 
<div id="dialog-ConfirmaGuardarGMCRRDC" ></div> 
<div id="dialog-ElegirTipoGeneradoGMCRRDC" ></div> 
<div id="dialog-AsignarMuestrasDefectoGMCRRDC" ></div>
<div id="puntosGMCRRDC" class="hidden" >
    <table id="tbpuntosGMCRRDC">
    </table>
    <div id="p_tbpuntosGMCRRDC"></div>
</div>
<div id="dialogo-siccalGMCRRDC" ></div> 
<div id="divProgressBarGMCRRD" style="display: none;"></div> 
<script>
    var user =${usuarioLogueadoDNI};
    $(document).ready(function () {
        inicializar_cal_generarMuestreoCloroResidualRedesDistribucion(${listaProvincias});
    });
</script>