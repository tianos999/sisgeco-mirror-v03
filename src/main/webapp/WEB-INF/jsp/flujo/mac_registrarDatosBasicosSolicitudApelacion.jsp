<div>
    <table>
        <tr>
            <td class="tdTop tdIzq">&nbsp;N&uacute;mero</td>
            <td class="tdTop tdIzq"><input type="text" id="txtNumeroSAS_Mac" name="txtNumeroSAS_Mac" class="tdCent" size="8" disabled="disabled" onkeydown="return permiteOnkeyDown(event, 'num')" /> </td>
            <td class="tdTop tdIzq">A&ntilde;o</td>
            <td class="tdTop tdIzq"><input type="text" id="txtAnioSAS_Mac" class="tdCent" name="txtAnioSAS_Mac" size="8" disabled="disabled" onkeydown="return permiteOnkeyDown(event, 'num')" /> </td>            
            <td class="tdTop tdIzq">Fecha de Emisi&oacute;n</td>
            <td class="tdTop tdIzq"><input type="text" id="txtFechaEmisionRAS_Mac" class="tdCent" name="txtFechaEmisionRAS_Mac" disabled="disabled" align="center" size="12"/></td>            
        </tr>
    </table>
    <table>
        <tr>
            <td class="tdTop tdIzq">Complemento</td>
            <td class="tdTop tdIzq"><textarea rows="7" cols="67" id="txtComplementoSAS_Mac" name="txtComplementoSAS_Mac" disabled="disabled"></textarea></td>            
        </tr>
    </table>
</div>
<script type="text/javascript">
    
    $("#txtFechaEmisionRAS_Mac").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',

        onSelect: function(dateText, inst){}
    });
    
saltoSiguiente("#txtNumeroSAS_Mac", "#txtAnioSAS_Mac");
saltoSiguiente("#txtAnioSAS_Mac", "#txtFechaEmisionRAS_Mac");
saltoSiguiente("#txtFechaEmisionRAS_Mac", "#txtComplementoSAS_Mac");
saltoSiguiente("#txtComplementoSAS_Mac", "#btnRegistrarRARS_mac");

</script>