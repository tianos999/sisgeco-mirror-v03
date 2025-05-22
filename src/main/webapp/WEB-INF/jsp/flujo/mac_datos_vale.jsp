
<div id="tabsdivInfoDatosVale_Mac" class="w95 tdIzq" >
    <!--div class="tdIzq">
        <label>DATOS DEL VALE</label>
    </div-->
    <table class="w100" cellspacing="5">
        <thead>
            <tr>
                <th class="w25"></th>
                <th class="w20"></th>
                <th class="w20"></th>
                <th class="w35"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td>                                
                    <label for="chkValesIgualesEV_Mac">(*)Vales Iguales</label>
                </td>
                <td colspan="3">
                    <input type="checkbox" id="chkValesIgualesEV_Mac" name="chkValesIgualesEV_Mac" value="ON" />
                </td>
            </tr>
            <tr>
                <td>(*)Cantidad (Vales)</td>
                <td>                                
                    <input type="text" id="txtCantidadValesEV_Mac" disabled readonly value="1"  onkeydown="return permiteOnkeyDown(event, 'num')" size="10" maxlength="10" />
                </td>
                <td>(*)Pozo</td>
                <td>
                    <input type="text" id="txtIdPozoEV_Mac" class="w20 tdCent" maxlength="5" />
                    <input type="text" id="txtDescPozoEV_Mac" class="w70" maxlength="18" disabled readonly/>
                </td>
            </tr>
            <tr>
                <td>(*)Cantidad(m<sup>3</sup>)</td>
                <td>
                    <input type="text" id="txtCantidadM3EV_Mac"  onkeydown="return permiteOnkeyDown(event, 'num')" size="10" maxlength="10" /> 
                </td>
                <td>(*)Medio Despacho</td>
                <td>
                    <input type="text" id="txtIdMedioDespachoEV_Mac" class="w20 tdCent" maxlength="5" />
                    <input type="text" id="txtDescMedioDespachoEV_Mac" class="w70 " maxlength="18" disabled />
                </td>
            </tr>
            <tr>
                <td>&nbsp;&nbsp;&nbsp;Importe (S/ x m<sup>3</sup>)</td>
                <td class="lblInfo">
                    <input  id="txtImportexM3EV_Mac" class="w75 tdDer" value="0.00"  disabled readonly/>
                </td>
                <td id="lblPlacaCisterna">&nbsp;&nbsp;&nbsp;Placa Cisterna</td>
                <td>                                
                    <input type="text" id="txtIdCisternaEV_Mac" class="w20 tdCent" maxlength="5">
                    <input type="text" id="txtDescCisternaEV_Mac" class="w70 textUpper" maxlength="9" disabled readonly>
                </td>
            </tr>    
            <tr>
                <td>&nbsp;&nbsp;&nbsp;Importe Total(S/x)</td>
                <td class="lblInfo">
                    <input  id="txtTotalValeEV_Mac" class="w75 tdDer" value="0.00" disabled readonly/>
                </td>
                <td>&nbsp;&nbsp;&nbsp;Fecha Caducidad</td>
                <td>
                    <input type="text" id="txtNumDiasCaducidadEV_Mac" class="w15 tdCent" disabled readonly onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="3" title="&iquest;En cu&aacute;ntos d&iacute;as vencer&aacute; el vale&quest;"/>
                    <input type="text" id="txtFechaCaducidadEV_Mac" class="w50" disabled readonly />
                </td>
            </tr>
        </tbody>
    </table>                
</div>  