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
                <td class="tdIzq">(*)SERVICIO</td>
                <td class="tdIzq">
                    <input id="txtIdServicioRCPD_FACELECT" name="txtIdServicioRCPD_FACELECT" size="5" class="textUpper w5"/>                
                    <input id="txtDescServicioRCPD_FACELECT" name="txtDescServicioRCPD_FACELECT" size="79" class="textUpper w92" readonly/>
                </td>
            </tr>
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
                            <td class="tdIzq">(*)CANTIDAD</td>
                            <td class="tdIzq">
                                <input  type="text" id="txtCantidadRCPD_FACELECT" name="txtCantidadRCPD_FACELECT" class="tdDer" maxlength="10" onkeydown="return permiteOnkeyDown(event,'num');">
                            </td>
                            <td class="tdIzq">(*)VALOR UNITARIO (S/)</td>
                            <td class="tdIzq">
                                <input  type="text" id="txtImporteRCPD_FACELECT" name="txtImporteRCPD_FACELECT" class="tdDer" maxlength="10" onkeydown="return permiteOnkeyDown(event,'num');">
                            </td>
                            <td class="tdDer">
                                 <button type="button" id="btnAgregarRCPD_FACELECT" name="btnAgregarRCPD_FACELECT">AGREGAR</button>&nbsp;&nbsp;&nbsp;
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">OBSERVACI&Oacute;N</td>
                            <td colspan="4" class="tdIzq">
                                <textarea id="txtObservacionRCPD_FACELECT" cols="50" rows="2" class="w98 textUpper" maxlength="150"  onblur="maximalongitud2(this,150);" ></textarea>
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
    <table id="tbDetalleRCPD_FACELECT">
    </table>
</div>
<div class="w100 tdCent" >
    <div class="tdCent w100">
        <table class="w100">
            <tr>
                <td>
                    <div class="w100 tdDer" id="divMontosRCPD_FACELECT">
                        <table class="w35" align="right">
                            <thead>
                                <tr><th class="w45"></th><th class="w55"></th></tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>IMPORTE (S/)</td>
                                    <td class="tdCent"><input  type="text" id="txtImporteTotalRCPD_FACELECT" name="txtImporteTotalRCPD_FACELECT" class="w70 tdDer" maxlength="10" value="0.00" onkeydown="return permiteOnkeyDown(event,'num');" readonly></td>
                                </tr>
                                <tr>
                                    <td>IGV (${igv})(S/)</td>
                                    <td class="tdCent"><input  type="text" id="txtIGVRCPD_FACELECT" name="txtIGVRCPD_FACELECT" class="w70 tdDer" readonly disabled="" value="0.00"></td>
                                </tr>
                                <tr>
                                    <td>REDONDEO (S/)</td>
                                    <td class="tdCent">(&nbsp;<input  type="text" id="txtRedondeoRCPD_FACELECT" name="txtRedondeoRCPD_FACELECT" class="w70 tdDer" readonly disabled="" value="0.00">&nbsp;)</td>
                                </tr>
                                <tr>
                                    <td>TOTAL (S/)</td>
                                    <td class="tdCent"><input  type="text" id="txtTotalRCPD_FACELECT" name="txtTotalRCPD_FACELECT" class="w70 tdDer" readonly disabled="" value="0.00"></td>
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
