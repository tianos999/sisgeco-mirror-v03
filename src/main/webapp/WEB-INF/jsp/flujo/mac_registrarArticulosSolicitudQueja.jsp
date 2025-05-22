<div>
    <table>
        <tr>
            <td class="tdIzq" width="50px">Art&iacute;culo</td>
            <td class="tdIzq" width="40px"><input type="text" id="txtArticuloASQ_Mac" class="tdCent input_text_RRQRS_MAC" name="txtArticuloASQ_Mac" size="2" disabled="disabled" onkeydown="return permiteOnkeyDown(event, 'num')" /> </td>
            <td class="tdCent" width="75px">Estado Art&iacute;culo</td>
            <td class="tdIzq" width="40px"><input type="text" id="txtEstadoArticuloASQ_Mac" name="txtEstadoArticuloASQ_Mac" size="2" disabled="disabled" class="textUpper clServISS_Mac tdCent autocomp ui-autocomplete-input input_text_RRQRS_MAC" /> </td>
            <td class="tdIzq"><input type="text" id="txtDescEstadoArticuloASQ_Mac" name="txtDescEstadoArticuloASQ_Mac" size="15" disabled="disabled" class="textUpper clServISS_Mac autocomp ui-autocomplete-input" /> </td>
            <td></td>
        </tr>
        <tr>
            <td class="tdTop tdIzq" width="50px">Descripci&oacute;n</td>
            <td class="tdCent" colspan="5"><textarea rows="4" cols="85" id="txtAreaDescripcionASQ_Mac" name="txtAreaDescripcionASQ_Mac" disabled="disabled" class="input_text_RRQRS_MAC"></textarea></td>
        </tr>
        <tr>
            <td class="tdDer" colspan="6">
                <button id="btnAgregarAQ_Mac" name="btnAgregarAQ_Mac" disabled="disabled" >AGREGAR</button>
            </td>
        </tr>
    </table>
    <br/>
    <table id="tablaDescripcionRQ_Mac">
    </table>
    <table id="ptablaDescripcionRQ_Mac">
    </table>
    <br>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializa_mac_registrarArticulosSolicitudQueja();
    }); 
</script>