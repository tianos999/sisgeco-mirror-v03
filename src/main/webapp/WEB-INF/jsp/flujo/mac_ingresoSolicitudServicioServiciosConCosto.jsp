<div class="tdCent w100">
    <table class="w100" cellspacing="5">
        <thead>
            <tr>
                <th class="w20"/>
                <th class="w80"/>
            </tr>
        </thead>
        <tbody>
            <tr>                
                <td class="tdIzq">(*)SERVICIO</td>
                <td class="tdIzq">
                    <input id="txtIdServicioISSCC_Mac" name="txtIdServicioISSCC_Mac" size="5" class="textUpper clServISSCC_Mac"/>                
                    <input id="txtDescServicioISSCC_Mac" name="txtDescServicioISSCC_Mac" size="70" class="textUpper clServISSCC_Mac" readonly/>
                </td>
            </tr>
            <tr>
                <td class="tdIzq">
                    (*)&Aacute;REA RESPONSABLE
                </td>
                <td class="tdIzq">
                    <input type="text" id="txtIdAreaResISSCC_Mac" name="txtIdAreaResISSCC_Mac" size="5"/>
                    <input type="text" id="txtDescAreaResISSCC_Mac" name="txtDescAreaResISSCC_Mac" size="70" readonly/>
                </td>
            </tr>
            <tr > 
                <td class="tdIzq">OBSERVACI&Oacute;N</td>
                <td class="tdIzq">
                    <textarea type="text" cols="86" id="txtObservacionISSCC_Mac" name="txtObservacionISSCC_Mac" class="textUpper" onkeydown="return permiteOnkeyDown(event, 'all')"></textarea>
                </td>                
            </tr>
        </tbody>
    </table>
</div>
<div class="w100 tdCent" >
    <div class="tdCent w100">
        <table class="w100">
            <tr>
                <td>
                    <div class="w100 tdDer" id="divMontosISSCC_Mac">
                        <table class="w35" align="right">
                            <thead>
                                <tr><th class="w45"></th><th class="w55"></th></tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>IMPORTE (S/)</td>
                                    <td class="tdCent"><input  type="text" id="txtImporteISSCC_Mac" name="txtImporteISSCC_Mac" class="w70 tdDer" maxlength="10" onkeydown="return permiteOnkeyDown(event,'num');"></td>
                                </tr>
                                <tr>
                                    <td>IGV (${igv})(S/)</td>
                                    <td class="tdCent"><input  type="text" id="txtIGVISSCC_Mac" name="txtIGVISSCC_Mac" class="w70 tdDer" readonly disabled="" value="0.00"></td>
                                </tr>
                                <tr>
                                    <td>REDONDEO (S/)</td>
                                    <td class="tdCent">(&nbsp;<input  type="text" id="txtRedondeoISSCC_Mac" name="txtRedondeoISSCC_Mac" class="w70 tdDer" readonly disabled="" value="0.00">&nbsp;)</td>
                                </tr>
                                <tr>
                                    <td>TOTAL (S/)</td>
                                    <td class="tdCent"><input  type="text" id="txtTotalISSCC_Mac" name="txtTotalISSCC_Mac" class="w70 tdDer" readonly disabled="" value="0.00"></td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                                                        
                </td>                                                              
            </tr> 
            <tr><td><br /></td></tr>
        </table>
    </div>
    <br>
</div>
