<div class="tdCent w100">
    <table class="w100" cellspacing="0">
        <thead>
            <tr>
                <th class="w20"/>
                <th class="w80"/>
            </tr>
        </thead>
        <tbody>
            <tr>
                <table class="w100" cellspacing="0">
                    <thead>
                        <tr>
                            <th class="w20"/>
                            <th class="w20"/>
                            <th class="w20"/>
                            <th class="w20"/>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">(*)FECHA DE LA CUOTA</td>
                            <td class="tdIzq">
                                <input style="width: 60px;" id="txt_FechaCuotaRCP_FACELECT" type="text" readonly="" class="tdDer"/>
                            </td>
                            <td class="tdIzq">(*)MONTO DE LA CUOTA (S/)</td>
                            <td class="tdIzq">
                                <input  type="text" id="txtMontoCuotaRCPD_FACELECT" name="txtMontoCuotaRCPD_FACELECT" class="tdDer" maxlength="10" onkeydown="return permiteOnkeyDown(event,'num');">
                            </td>
                            <td class="tdDer">
                                 <button type="button" id="btnAgregarCuotaRCPD_FACELECT" name="btnAgregarCuotaRCPD_FACELECT">AGREGAR</button>&nbsp;&nbsp;&nbsp;
                            </td>
                        </tr>
                    </tbody>
                </table>
            </tr>
        </tbody>
    </table>
</div>
<br>
<div>
    <table id="tbDetalleCuotaRCPD_FACELECT">
    </table>
</div>
