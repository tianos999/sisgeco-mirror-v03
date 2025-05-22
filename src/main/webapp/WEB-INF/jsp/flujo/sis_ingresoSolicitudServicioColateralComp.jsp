<div class="tdCent w100">
    <table class="w100">
        <thead>
            <tr>
                <th class="w20"></th>  
                <th class="w85"></th>  
            </tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">
                    &Aacute;REA RESPONSABLE
                </td>
                <td class="tdIzq">
                    <input type="text" id="txtIdAreaRes${sufijo}" name="txtIdAreaRes${sufijo}" class="w10" readonly="" disabled="" value="${area.tbObjetoTipoPK.idObjetoTipo}" >
                    <input type="text" id="txtDescAreaRes${sufijo}" name="txtDescAreaRes${sufijo}" class="w40" readonly="" disabled="" value="${area.descripcion}">                                       
                </td>
            </tr>
            <tr>
                <td class="tdIzq">
                    OBSERVACIONES
                </td>
                <td class="tdIzq">
                    <textarea id="txtObservacion${sufijo}" name="txtObservacion${sufijo}" rows="2" cols="20" class="w80 textUpper" onkeydown="return permiteOnkeyDown(event, 'all');"></textarea>
                </td>
            </tr>
        </tbody>
    </table>
</div>              