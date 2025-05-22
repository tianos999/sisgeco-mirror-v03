<div>
    <table class="w90" cellspacing="3">
        <tr>
            <td class="tdCent" colspan="3">
                <table id="listDetalleRRQ_Mac"></table>                        
            </td>
        </tr>
    </table>
</div>
<div id="dialog-detalleReciboQRS_Mac">
    <br/>
    <div class="tdCent">
        <span id="mensajeReciboRQ_Mac" class="lbinfo">BUSCANDO...</span>
    </div>
    <table>                
        <tr>
            <td class="tdCent" colspan="3">
                <table id="listNotasRRQ_Mac"></table>                        
            </td>
        </tr>
        <tr>
            <td class="tdDer"  colspan="3">
                <label class="lbinfo" id="lblResultadoRQ_Mac">
                    SE GENERAR&Aacute; UNA                            
                </label>
                <label class="w50 lbinfo" id="lblResultadoNotaRQ_Mac"></label>              
            </td>
        </tr>
    </table> 
    <input type="hidden" id="txtHResultadoNotaRQ_Mac"/>
    <input type="hidden" id="txtHIdCorrRecFacQRS_Mac"/>
    <input type="hidden" id="txtHCodigoFacRQ_Mac"/>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializaRQ_Mac();
    });
</script>