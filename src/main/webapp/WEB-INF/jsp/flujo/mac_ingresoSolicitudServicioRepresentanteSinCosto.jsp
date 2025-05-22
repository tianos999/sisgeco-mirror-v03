<div class="tdCent w100" id="divReprISSSC_Mac">
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocReprISSSC_Mac" name="txtIdTipoDocReprISSSC_Mac" class="w25 tdCent textUpper clDocCliReprISSSC_Mac tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocReprISSSC_Mac" name="txtDescTipoDocReprISSSC_Mac"  class="w65 textUpper clDocCliReprISSSC_Mac" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocReprISSSC_Mac" name="txtDocReprISSSC_Mac" class="w100 tdCent clDocCliReprISSSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteReprISSSC_Mac" name="btnBuscarClienteReprISSSC_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaReprISSSC_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresReprISSSC_Mac" name="txtNombresReprISSSC_Mac" maxlength="80" class="w100 textUpper clDatCliReprISSSC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaReprISSSC_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatReprISSSC_Mac" name="txtApePatReprISSSC_Mac" maxlength="30" class="w95 textUpper clDatCliReprISSSC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatReprISSSC_Mac" name="txtApeMatReprISSSC_Mac" maxlength="30" class="w100 textUpper clDatCliReprISSSC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="7"></td>
                <td></td>
            </tr>    
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellReprISSSC_Mac" name="txtTelCellReprISSSC_Mac" maxlength="10" class="w95 clDatCliReprISSSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoReprISSSC_Mac" name="txtTelFijoReprISSSC_Mac" maxlength="10" class="w100 clDatCliReprISSSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailReprISSSC_Mac" name="txtEmailReprISSSC_Mac" maxlength="100" class="w95 clDatCliReprISSSC_Mac" tabindex="12" /></td>
                <td class="tdIzq"><label id="lblMsjeEmailReprISSSC_Mac" class="lbFracaso"></label></td>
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
                <td class="tdIzq"><input type="text" tabindex="10" id="txtIdProvinciaReprISSSC_Mac" name="txtIdProvinciaReprISSSC_Mac" class="w15 clDirReprISSSC_Mac tdCent textUpper clPDReprISSSC_Mac clDatCliReprISSSC_Mac" >
                    <input type="text" tabindex="11" id="txtDescProvinciaReprISSSC_Mac" name="txtDescProvinciaReprISSSC_Mac" class="w75 clDirReprISSSC_Mac textUpper clPDReprISSSC_Mac clDatCliReprISSSC_Mac" readonly ></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text" tabindex="20" list="datalistManzanasMuniISSSC_Mac" id="txtMznReprISSSC_Mac" name="txtMznReprISSSC_Mac" maxlength="6" class="w70 clDirReprISSSC_Mac textUpper clDatCliReprISSSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car')" ></td>                                    
                <td colspan="2" class="tdIzq"></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq"><input  tabindex="12" type="text" id="txtIdDistritoReprISSSC_Mac" name="txtIdDistritoReprISSSC_Mac"  class="w15 clDirReprISSSC_Mac tdCent textUpper clPDReprISSSC_Mac clDatCliReprISSSC_Mac"  >
                    <input type="text" tabindex="13" id="txtDescDistritoReprISSSC_Mac" name="txtDescDistritoReprISSSC_Mac" class="w75 textUpper clPDReprISSSC_Mac clDatCliReprISSSC_Mac" readonly ></td>
                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" tabindex="21" id="txtLoteReprISSSC_Mac" name="txtLoteReprISSSC_Mac" maxlength="6" class="w80 clDirReprISSSC_Mac textUpper clDatCliReprISSSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td> 
                <td>REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea tabindex="24" rows="3" id="txtRefDirReprISSSC_Mac" name="txtRefDirReprISSSC_Mac" class="textUpper clDatCliReprISSSC_Mac"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td class="tdIzq"><input type="text" tabindex="14" id="txtNumZonaReprISSSC_Mac" name="txtNumZonaReprISSSC_Mac" class="w15 clDirReprISSSC_Mac tdCent textUpper clPDDepReprISSSC_Mac clDatCliReprISSSC_Mac"  >
                    <input type="text" tabindex="15" id="txtTipoZonaReprISSSC_Mac" name="txtTipoZonaReprISSSC_Mac" class="w15 textUpper clDirReprISSSC_Mac clPDDepReprISSSC_Mac clDatCliReprISSSC_Mac" readonly >
                    <input type="text" tabindex="16" id="txtDescZonaReprISSSC_Mac" name="txtDescZonaReprISSSC_Mac" class="w55 textUpper clDirReprISSSC_Mac clPDDepReprISSSC_Mac clDatCliReprISSSC_Mac" readonly >
                    <input type="hidden" id="txtIdZonaReprISSSC_Mac" name="txtIdZonaReprISSSC_Mac" class="textUpper clPDDepReprISSSC_Mac clDirReprISSSC_Mac clDatCliReprISSSC_Mac" >
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" tabindex="22" id="txtNumeroReprISSSC_Mac" name="txtNumeroReprISSSC_Mac" maxlength="6" class="w80 clDatCliReprISSSC_Mac textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" tabindex="17" id="txtNumViaReprISSSC_Mac" name="txtNumViaReprISSSC_Mac" class="w15  clDirReprISSSC_Mac tdCent textUpper clPDDepReprISSSC_Mac clDatCliReprISSSC_Mac" >
                    <input type="text" tabindex="18" id="txtTipoViaReprISSSC_Mac" name="txtTipoViaReprISSSC_Mac" class="w15 clPDDepReprISSSC_Mac clDatCliReprISSSC_Mac" readonly >
                    <input type="text" tabindex="19" id="txtDescViaReprISSSC_Mac" name="txtDescViaReprISSSC_Mac" class="w55 clPDDepReprISSSC_Mac clDatCliReprISSSC_Mac" readonly >
                    <input type="hidden" id="txtIdViaReprISSSC_Mac" name="txtIdViaReprISSSC_Mac" class="clDirReprISSSC_Mac clPDDepReprISSSC_Mac clDatCliReprISSSC_Mac" >
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirReprISSSC_Mac" name="txtDirReprISSSC_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirReprISSSC_Mac" tabindex="25" name="btnAceptarDirReprISSSC_Mac" class="w95" >ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
        </tbody>
    </table>    
    
</div>
