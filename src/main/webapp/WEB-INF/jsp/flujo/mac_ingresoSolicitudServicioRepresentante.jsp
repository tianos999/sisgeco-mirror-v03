<div class="tdCent w100" id="divReprISS_Mac">
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocReprISS_Mac" name="txtIdTipoDocReprISS_Mac" class="w25 tdCent textUpper clDocCliReprISS tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocReprISS_Mac" name="txtDescTipoDocReprISS_Mac"  class="w65 textUpper clDocCliReprISS" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocReprISS_Mac" name="txtDocReprISS_Mac" class="w100 tdCent clDocCliReprISS" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteReprISS_Mac" name="btnBuscarClienteReprISS_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaReprISS_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresReprISS_Mac" name="txtNombresReprISS_Mac" maxlength="80" class="w100 textUpper clDatCliReprISS" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaReprISS_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatReprISS_Mac" name="txtApePatReprISS_Mac" maxlength="30" class="w95 textUpper clDatCliReprISS" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatReprISS_Mac" name="txtApeMatReprISS_Mac" maxlength="30" class="w100 textUpper clDatCliReprISS" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="7"></td>
                <td></td>
            </tr>    
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellReprISS_Mac" name="txtTelCellReprISS_Mac" maxlength="10" class="w95 clDatCliReprISS" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoReprISS_Mac" name="txtTelFijoReprISS_Mac" maxlength="10" class="w100 clDatCliReprISS" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailReprISS_Mac" name="txtEmailReprISS_Mac" maxlength="100" class="w95 clDatCliReprISS" tabindex="12" /></td>
                <td class="tdIzq"><label id="lblMsjeEmailReprISS_Mac" class="lbFracaso"></label></td>
            </tr>
        </tbody>
    </table>
    <br>
    <hr>
    <p></p>
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th width="10%"></th><th width="35%"></th><th width="10%"></th><th width="20%"></th><th width="15%"></th><th width="20%"></th></tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)PROVINCIA</td>
                <td class="tdIzq"><input type="text" tabindex="10" id="txtIdProvinciaReprISS_Mac" name="txtIdProvinciaReprISS_Mac" class="w15 clDirReprISS_Cat tdCent textUpper clPDReprISS_Mac clDatCliReprISS" >
                    <input type="text" tabindex="11" id="txtDescProvinciaReprISS_Mac" name="txtDescProvinciaReprISS_Mac" class="w75 clDirReprISS_Cat textUpper clPDReprISS_Mac clDatCliReprISS" readonly ></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text" tabindex="20" list="datalistManzanasMuniISS_Mac" id="txtMznReprISS_Mac" name="txtMznReprISS_Mac" maxlength="6" class="w70 clDirReprISS_Cat textUpper clDatCliReprISS" onkeydown="return permiteOnkeyDown(event, 'num_car')" ></td>                                    
                <td colspan="2" class="tdIzq"><input tabindex="23" type="checkbox" id="chkMismaProvDistReprISS_Mac" name="chkMismaProvDistReprISS_Mac" class="clDirReprISS_Cat clDatCliReprISS"><label for="chkMismaProvDistReprISS_Mac">MISMA QUE SOLICITUD</label></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq"><input  tabindex="12" type="text" id="txtIdDistritoReprISS_Mac" name="txtIdDistritoReprISS_Mac"  class="w15 clDirReprISS_Cat tdCent textUpper clPDReprISS_Mac clDatCliReprISS"  >
                    <input type="text" tabindex="13" id="txtDescDistritoReprISS_Mac" name="txtDescDistritoReprISS_Mac" class="w75 textUpper clPDReprISS_Mac clDatCliReprISS" readonly ></td>
                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" tabindex="21" id="txtLoteReprISS_Mac" name="txtLoteReprISS_Mac" maxlength="6" class="w80 clDirReprISS_Cat textUpper clDatCliReprISS" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td> 
                <td>REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea tabindex="24" rows="3" id="txtRefDirReprISS_Mac" name="txtRefDirReprISS_Mac" class="textUpper clDatCliReprISS"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td class="tdIzq"><input type="text" tabindex="14" id="txtNumZonaReprISS_Mac" name="txtNumZonaReprISS_Mac" class="w15 clDirReprISS_Cat tdCent textUpper clPDDepReprISS_Mac clDatCliReprISS"  >
                    <input type="text" tabindex="15" id="txtTipoZonaReprISS_Mac" name="txtTipoZonaReprISS_Mac" class="w15 textUpper clDirReprISS_Cat clPDDepReprISS_Mac clDatCliReprISS" readonly >
                    <input type="text" tabindex="16" id="txtDescZonaReprISS_Mac" name="txtDescZonaReprISS_Mac" class="w55 textUpper clDirReprISS_Cat clPDDepReprISS_Mac clDatCliReprISS" readonly >
                    <input type="hidden" id="txtIdZonaReprISS_Mac" name="txtIdZonaReprISS_Mac" class="textUpper clPDDepReprISS_Mac clDirReprISS_Cat clDatCliReprISS" >
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" tabindex="22" id="txtNumeroReprISS_Mac" name="txtNumeroReprISS_Mac" maxlength="6" class="w80 clDatCliReprISS textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" tabindex="17" id="txtNumViaReprISS_Mac" name="txtNumViaReprISS_Mac" class="w15  clDirReprISS_Cat tdCent textUpper clPDDepReprISS_Mac clDatCliReprISS" >
                    <input type="text" tabindex="18" id="txtTipoViaReprISS_Mac" name="txtTipoViaReprISS_Mac" class="w15 clPDDepReprISS_Mac clDatCliReprISS" readonly >
                    <input type="text" tabindex="19" id="txtDescViaReprISS_Mac" name="txtDescViaReprISS_Mac" class="w55 clPDDepReprISS_Mac clDatCliReprISS" readonly >
                    <input type="hidden" id="txtIdViaReprISS_Mac" name="txtIdViaReprISS_Mac" class="clDirReprISS_Cat clPDDepReprISS_Mac clDatCliReprISS" >
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirReprISS_Mac" name="txtDirReprISS_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirReprISS_Mac" tabindex="25" name="btnAceptarDirReprISS_Mac" class="w95" >ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
        </tbody>
    </table>    
    
</div>
