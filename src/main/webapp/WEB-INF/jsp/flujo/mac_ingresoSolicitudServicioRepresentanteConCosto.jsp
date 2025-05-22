<div class="tdCent w100" id="divReprISSCC_Mac">
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocReprISSCC_Mac" name="txtIdTipoDocReprISSCC_Mac" class="w25 tdCent textUpper clDocCliReprISSCC_Mac tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocReprISSCC_Mac" name="txtDescTipoDocReprISSCC_Mac"  class="w65 textUpper clDocCliReprISSCC_Mac" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocReprISSCC_Mac" name="txtDocReprISSCC_Mac" class="w100 tdCent clDocCliReprISSCC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteReprISSCC_Mac" name="btnBuscarClienteReprISSCC_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaReprISSCC_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresReprISSCC_Mac" name="txtNombresReprISSCC_Mac" maxlength="80" class="w100 textUpper clDatCliReprISSCC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaReprISSCC_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatReprISSCC_Mac" name="txtApePatReprISSCC_Mac" maxlength="30" class="w95 textUpper clDatCliReprISSCC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatReprISSCC_Mac" name="txtApeMatReprISSCC_Mac" maxlength="30" class="w100 textUpper clDatCliReprISSCC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="7"></td>
                <td></td>
            </tr>    
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellReprISSCC_Mac" name="txtTelCellReprISSCC_Mac" maxlength="10" class="w95 clDatCliReprISSCC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoReprISSCC_Mac" name="txtTelFijoReprISSCC_Mac" maxlength="10" class="w100 clDatCliReprISSCC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailReprISSCC_Mac" name="txtEmailReprISSCC_Mac" maxlength="100" class="w95 clDatCliReprISSCC_Mac" tabindex="12" /></td>
                <td class="tdIzq"><label id="lblMsjeEmailReprISSCC_Mac" class="lbFracaso"></label></td>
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
                <td class="tdIzq"><input type="text" tabindex="10" id="txtIdProvinciaReprISSCC_Mac" name="txtIdProvinciaReprISSCC_Mac" class="w15 clDirReprISSCC_Mac tdCent textUpper clPDReprISSCC_Mac clDatCliReprISSCC_Mac" >
                    <input type="text" tabindex="11" id="txtDescProvinciaReprISSCC_Mac" name="txtDescProvinciaReprISSCC_Mac" class="w75 clDirReprISSCC_Mac textUpper clPDReprISSCC_Mac clDatCliReprISSCC_Mac" readonly ></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text" tabindex="20" list="datalistManzanasMuniISSCC_Mac" id="txtMznReprISSCC_Mac" name="txtMznReprISSCC_Mac" maxlength="6" class="w70 clDirReprISSCC_Mac textUpper clDatCliReprISSCC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car')" ></td>                                    
                <td colspan="2" class="tdIzq"></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq"><input  tabindex="12" type="text" id="txtIdDistritoReprISSCC_Mac" name="txtIdDistritoReprISSCC_Mac"  class="w15 clDirReprISSCC_Mac tdCent textUpper clPDReprISSCC_Mac clDatCliReprISSCC_Mac"  >
                    <input type="text" tabindex="13" id="txtDescDistritoReprISSCC_Mac" name="txtDescDistritoReprISSCC_Mac" class="w75 textUpper clPDReprISSCC_Mac clDatCliReprISSCC_Mac" readonly ></td>
                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" tabindex="21" id="txtLoteReprISSCC_Mac" name="txtLoteReprISSCC_Mac" maxlength="6" class="w80 clDirReprISSCC_Mac textUpper clDatCliReprISSCC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td> 
                <td>REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea tabindex="24" rows="3" id="txtRefDirReprISSCC_Mac" name="txtRefDirReprISSCC_Mac" class="textUpper clDatCliReprISSCC_Mac"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td class="tdIzq"><input type="text" tabindex="14" id="txtNumZonaReprISSCC_Mac" name="txtNumZonaReprISSCC_Mac" class="w15 clDirReprISSCC_Mac tdCent textUpper clPDDepReprISSCC_Mac clDatCliReprISSCC_Mac"  >
                    <input type="text" tabindex="15" id="txtTipoZonaReprISSCC_Mac" name="txtTipoZonaReprISSCC_Mac" class="w15 textUpper clDirReprISSCC_Mac clPDDepReprISSCC_Mac clDatCliReprISSCC_Mac" readonly >
                    <input type="text" tabindex="16" id="txtDescZonaReprISSCC_Mac" name="txtDescZonaReprISSCC_Mac" class="w55 textUpper clDirReprISSCC_Mac clPDDepReprISSCC_Mac clDatCliReprISSCC_Mac" readonly >
                    <input type="hidden" id="txtIdZonaReprISSCC_Mac" name="txtIdZonaReprISSCC_Mac" class="textUpper clPDDepReprISSCC_Mac clDirReprISSCC_Mac clDatCliReprISSCC_Mac" >
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" tabindex="22" id="txtNumeroReprISSCC_Mac" name="txtNumeroReprISSCC_Mac" maxlength="6" class="w80 clDatCliReprISSCC_Mac textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" tabindex="17" id="txtNumViaReprISSCC_Mac" name="txtNumViaReprISSCC_Mac" class="w15  clDirReprISSCC_Mac tdCent textUpper clPDDepReprISSCC_Mac clDatCliReprISSCC_Mac" >
                    <input type="text" tabindex="18" id="txtTipoViaReprISSCC_Mac" name="txtTipoViaReprISSCC_Mac" class="w15 clPDDepReprISSCC_Mac clDatCliReprISSCC_Mac" readonly >
                    <input type="text" tabindex="19" id="txtDescViaReprISSCC_Mac" name="txtDescViaReprISSCC_Mac" class="w55 clPDDepReprISSCC_Mac clDatCliReprISSCC_Mac" readonly >
                    <input type="hidden" id="txtIdViaReprISSCC_Mac" name="txtIdViaReprISSCC_Mac" class="clDirReprISSCC_Mac clPDDepReprISSCC_Mac clDatCliReprISSCC_Mac" >
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirReprISSCC_Mac" name="txtDirReprISSCC_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirReprISSCC_Mac" tabindex="25" name="btnAceptarDirReprISSCC_Mac" class="w95" >ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
        </tbody>
    </table>    
    
</div>
