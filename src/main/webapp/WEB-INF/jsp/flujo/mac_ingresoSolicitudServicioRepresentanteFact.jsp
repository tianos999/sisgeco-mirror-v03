<div class="tdCent w100" id="divReprISSF_Mac">
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocReprISSF_Mac" name="txtIdTipoDocReprISSF_Mac" class="w25 tdCent textUpper clDocCliReprISSF_Mac tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocReprISSF_Mac" name="txtDescTipoDocReprISSF_Mac"  class="w65 textUpper clDocCliReprISSF_Mac " readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocReprISSF_Mac" name="txtDocReprISSF_Mac" class="w100 tdCent clDocCliReprISSF_Mac " onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteReprISSF_Mac" name="btnBuscarClienteReprISSF_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaReprISSF_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresReprISSF_Mac" name="txtNombresReprISSF_Mac" maxlength="80" class="w100 textUpper clDatCliReprISSF_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaReprISSF_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatReprISSF_Mac" name="txtApePatReprISSF_Mac" maxlength="30" class="w95 textUpper clDatCliReprISSF_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatReprISSF_Mac" name="txtApeMatReprISSF_Mac" maxlength="30" class="w100 textUpper clDatCliReprISSF_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="7"></td>
                <td></td>
            </tr>    
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellReprISSF_Mac" name="txtTelCellReprISSF_Mac" maxlength="10" class="w95 clDatCliReprISSF_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoReprISSF_Mac" name="txtTelFijoReprISSF_Mac" maxlength="10" class="w100 clDatCliReprISSF_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailReprISSF_Mac" name="txtEmailReprISSF_Mac" maxlength="100" class="w95 clDatCliReprISSF_Mac" tabindex="12" /></td>
                <td class="tdIzq"><label id="lblMsjeEmailReprISSF_Mac" class="lbFracaso"></label></td>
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
                <td class="tdIzq"><input type="text" tabindex="10" id="txtIdProvinciaReprISSF_Mac" name="txtIdProvinciaReprISSF_Mac" class="w15 clDirReprISSF_Mac tdCent textUpper clPDReprISSF_Mac clDatCliReprISSF_Mac" >
                    <input type="text" tabindex="11" id="txtDescProvinciaReprISSF_Mac" name="txtDescProvinciaReprISSF_Mac" class="w75 clDirReprISSF_Mac textUpper clPDReprISSF_Mac clDatCliReprISSF_Mac" readonly ></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text" tabindex="20" list="datalistManzanasMuniISSF_Mac" id="txtMznReprISSF_Mac" name="txtMznReprISSF_Mac" maxlength="6" class="w70 clDirReprISSF_Mac textUpper clDatCliReprISSF_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car')" ></td>                                    
                <td colspan="2" class="tdIzq"><input tabindex="23" type="checkbox" id="chkMismaProvDistReprISSF_Mac" name="chkMismaProvDistReprISSF_Mac" class="clDirReprISSF_Mac clDatCliReprISSF_Mac"><label for="chkMismaProvDistReprISSF_Mac">MISMA QUE SOLICITUD</label></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq"><input  tabindex="12" type="text" id="txtIdDistritoReprISSF_Mac" name="txtIdDistritoReprISSF_Mac"  class="w15 clDirReprISSF_Mac tdCent textUpper clPDReprISSF_Mac clDatCliReprISSF_Mac"  >
                    <input type="text" tabindex="13" id="txtDescDistritoReprISSF_Mac" name="txtDescDistritoReprISSF_Mac" class="w75 textUpper clPDReprISSF_Mac clDatCliReprISSF_Mac" readonly ></td>
                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" tabindex="21" id="txtLoteReprISSF_Mac" name="txtLoteReprISSF_Mac" maxlength="10" class="w80 clDirReprISSF_Mac textUpper clDatCliReprISSF_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td> 
                <td>REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea tabindex="24" rows="3" id="txtRefDirReprISSF_Mac" name="txtRefDirReprISSF_Mac" class="textUpper clDatCliReprISSF_Mac"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td class="tdIzq"><input type="text" tabindex="14" id="txtNumZonaReprISSF_Mac" name="txtNumZonaReprISSF_Mac" class="w15 clDirReprISSF_Mac tdCent textUpper clPDDepReprISSF_Mac clDatCliReprISSF_Mac"  >
                    <input type="text" tabindex="15" id="txtTipoZonaReprISSF_Mac" name="txtTipoZonaReprISSF_Mac" class="w15 textUpper clDirReprISSF_Mac clPDDepReprISSF_Mac clDatCliReprISSF_Mac" readonly >
                    <input type="text" tabindex="16" id="txtDescZonaReprISSF_Mac" name="txtDescZonaReprISSF_Mac" class="w55 textUpper clDirReprISSF_Mac clPDDepReprISSF_Mac clDatCliReprISSF_Mac" readonly >
                    <input type="hidden" id="txtIdZonaReprISSF_Mac" name="txtIdZonaReprISSF_Mac" class="textUpper clPDDepReprISSF_Mac clDirReprISSF_Mac clDatCliReprISSF_Mac" >
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" tabindex="22" id="txtNumeroReprISSF_Mac" name="txtNumeroReprISSF_Mac" maxlength="6" class="w80 clDatCliReprISSF_Mac textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" tabindex="17" id="txtNumViaReprISSF_Mac" name="txtNumViaReprISSF_Mac" class="w15  clDirReprISSF_Mac tdCent textUpper clPDDepReprISSF_Mac clDatCliReprISSF_Mac" >
                    <input type="text" tabindex="18" id="txtTipoViaReprISSF_Mac" name="txtTipoViaReprISSF_Mac" class="w15 clPDDepReprISSF_Mac clDatCliReprISSF_Mac" readonly >
                    <input type="text" tabindex="19" id="txtDescViaReprISSF_Mac" name="txtDescViaReprISSF_Mac" class="w55 clPDDepReprISSF_Mac clDatCliReprISSF_Mac" readonly >
                    <input type="hidden" id="txtIdViaReprISSF_Mac" name="txtIdViaReprISSF_Mac" class="clDirReprISSF_Mac clPDDepReprISSF_Mac clDatCliReprISSF_Mac" >
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirReprISSF_Mac" name="txtDirReprISSF_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirReprISSF_Mac" tabindex="25" name="btnAceptarDirReprISSF_Mac" class="w95" >ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
        </tbody>
    </table>    
    
</div>
