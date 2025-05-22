<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divMantConsumosExtrasMCE_Ger">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE CONSUMOS EXTRAS</p>
            <div class="w80">
                <table>
                    <tr>
                        <td class="tdCent"><strong>Mes (*)</strong></td>
                        <td class="tdCent"><strong>Año (*)</strong></td>
                        <td class="tdCent"><strong>Provincia (*)</strong></td>
                        <td class="tdCent"><strong>Motivo (*)</strong></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td><input type="text" id="txtMes_MCE_GER" name="txtMes_MCE_GER" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" /></td>
                        <td><input type="text" id="txtAnio_MCE_GER" name="txtAnio_MCE_GER" size="4" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" /></td>
                    <input type="hidden" id="hddPeriodo_MCE_GER"/>
                        <td><input type="text" id="txtIdProvincia_MCE_GER" name="txtIdProvincia_MCE_GER" size="2" class="tdCent" />
                            <input type="text" id="txtDescProvincia_MCE_GER" name="txtDescProvincia_MCE_GER" size="15" class="tdCent" disabled /></td>
                        <td><input type="text" id="txtIdMotivo_MCE_GER" name="txtIdMotivo_MCE_GER" size="2" class="tdCent" />
                            <input type="text" id="txtDescMotivo_MCE_GER" name="txtDescMotivo_MCE_GER" size="15" class="tdCent" disabled /></td>
                        <td><button type="button" id="btnBuscarMCE_Ger" name="btnBuscarMCE_Ger">BUSCAR</button></td>
                    </tr>
                </table>
            </div>
            <br/>
            <hr/>
            <div id="mensajeMCE_Ger" class="mensaje">
                <span class="lbinfo">INDIQUE EL PERIODO, PROVINCIA Y MOTIVO PARA CONSULTAR LOS CONSUMOS EXTRAS</span>
            </div>            
            <hr/>
            <br/>
            <div >
                <table id="tbConsumosExtrasMCE_Ger"></table>
                <div id="pTbConsumosExtrasMCE_Ger"></div>
            </div>
            <br/>
            <div class="tdCent">
                <button type="button" id="btnNuevoMCE_Ger" name="btnNuevoMCE_Ger">RECARGAR</button>
                <button type="button" id="btnEditarMCE_Ger" name="btnEditarMCE_Ger">EDITAR</button>
                <button type="button" id="btnCancelarMCE_Ger" name="btnCancelarMCE_Ger">CANCELAR</button>
                <button type="button" id="btnGuardarMCE_Ger" name="btnGuardarMCE_Ger">GUARDAR</button>
                </div>
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaRecargarMCE_Ger" ></div> 
<div id="dialog-ConfirmaGuardarMCE_Ger" ></div> 
<input type="hidden" id="txtHPeriodoMCE_Ger" name="txtHPeriodoMCE_Ger"/>
<input type="hidden" name="txtHIdFlujoMCE_Ger" id="txtHIdFlujoMCE_Ger" value="${flowExecutionUrl}" />
<input type="hidden" name="txtHAccionMCE_Ger" id="txtHAccionMCE_Ger"/>
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_ger_mantenimientoConsumosExtras(${listaMes},${listaAnio},${listaProvincias},${listaMotivoConsumo});        
    });
</script>