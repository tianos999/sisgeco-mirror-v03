<div>
    <table>
        <tr>
            <td class="tdIzq" width="50px">Art&iacute;culo</td>
            <td class="tdIzq" width="40px"><input type="text" id="txtArticuloSAS_Mac" class="tdCent input_text_RRARS_MAC" name="txtArticuloSAS_Mac" size="2" disabled="disabled" onkeydown="return permiteOnkeyDown(event, 'num')" /> </td>
            <td class="tdCent" width="75px">Estado Art&iacute;culo</td>
            <td class="tdIzq" width="40px"><input type="text" id="txtEstadoArticuloSAS_Mac" name="txtEstadoArticuloSAS_Mac" size="2" disabled="disabled" class="textUpper clServISS_Mac tdCent autocomp ui-autocomplete-input input_text_RRARS_MAC" /> </td>
            <td class="tdIzq"><input type="text" id="txtDescEstadoArticuloSAS_Mac" name="txtDescEstadoArticuloSAS_Mac" size="15" disabled="disabled" class="textUpper clServISS_Mac autocomp ui-autocomplete-input input_text_RRARS_MAC" /> </td>
            <td></td>
        </tr>
        <tr>
            <td class="tdTop tdIzq" width="50px">Descripci&oacute;n</td>
            <td class="tdCent" colspan="5"><textarea rows="4" cols="85" id="txtAreaDescripcionSAS_Mac" name="txtAreaDescripcionSAS_Mac" disabled="disabled" class="input_text_RRARS_MAC"></textarea></td>
        </tr>
        <tr>
            <td class="tdDer" colspan="6">
                <button id="btnAgregarSAD_Mac" name="btnAgregarSAD_Mac" disabled="disabled" >AGREGAR</button>
            </td>
        </tr>
    </table>
    <br/>
    <table id="tablaDescripcionSA_Mac">
    </table>
    <table id="ptablaDescripcionSA_Mac">
    </table>
    <br>
    <div id="divRetornoReclamoSAS_Mac"><input class="tdMid" type="checkbox" id="chkRetornoReclamoSAS_Mac" name="chkRetornoReclamoSAS_Mac" value="0" /><label class="tdMid" for="chkRetornoReclamoSAS_Mac">VOLVER A REGISTRAR RECLAMO</label></div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializa_mac_registrarArticulosSolicitudApelacion();
    }); 
</script>