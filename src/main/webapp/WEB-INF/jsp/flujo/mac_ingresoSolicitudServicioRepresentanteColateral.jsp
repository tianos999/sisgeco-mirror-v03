<div class="tdCent w100" id="divReprISSC_Mac">
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocReprISSC_Mac" name="txtIdTipoDocReprISSC_Mac" class="w25 tdCent textUpper clDocCliReprISSC_Mac tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocReprISSC_Mac" name="txtDescTipoDocReprISSC_Mac"  class="w65 textUpper clDocCliReprISSC_Mac" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocReprISSC_Mac" name="txtDocReprISSC_Mac" class="w100 tdCent clDocCliReprISSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteReprISSC_Mac" name="btnBuscarClienteReprISSC_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaReprISSC_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresReprISSC_Mac" name="txtNombresReprISSC_Mac" maxlength="80" class="w100 textUpper clDatCliReprISSC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaReprISSC_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatReprISSC_Mac" name="txtApePatReprISSC_Mac" maxlength="30" class="w95 textUpper clDatCliReprISSC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatReprISSC_Mac" name="txtApeMatReprISSC_Mac" maxlength="30" class="w100 textUpper clDatCliReprISSC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="7"></td>
                <td></td>
            </tr>    
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellReprISSC_Mac" name="txtTelCellReprISSC_Mac" maxlength="10" class="w95 clDatCliReprISSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoReprISSC_Mac" name="txtTelFijoReprISSC_Mac" maxlength="10" class="w100 clDatCliReprISSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailReprISSC_Mac" name="txtEmailReprISSC_Mac" maxlength="100" class="w95 clDatCliReprISSC_Mac" tabindex="12" /></td>
                <td class="tdIzq"><label id="lblMsjeEmailReprISSC_Mac" class="lbFracaso"></label></td>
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
                <td class="tdIzq"><input type="text" tabindex="10" id="txtIdProvinciaReprISSC_Mac" name="txtIdProvinciaReprISSC_Mac" class="w15 clDirReprISSC_Mac tdCent textUpper clPDReprISSC_Mac clDatCliReprISSC_Mac" >
                    <input type="text" tabindex="11" id="txtDescProvinciaReprISSC_Mac" name="txtDescProvinciaReprISSC_Mac" class="w75 clDirReprISSC_Mac textUpper clPDReprISSC_Mac clDatCliReprISSC_Mac" readonly ></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text" tabindex="20" list="datalistManzanasMuniISSC_Mac" id="txtMznReprISSC_Mac" name="txtMznReprISSC_Mac" maxlength="6" class="w70 clDirReprISSC_Mac textUpper clDatCliReprISSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car')" ></td>                                    
                <td colspan="2" class="tdIzq"></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq"><input  tabindex="12" type="text" id="txtIdDistritoReprISSC_Mac" name="txtIdDistritoReprISSC_Mac"  class="w15 clDirReprISSC_Mac tdCent textUpper clPDReprISSC_Mac clDatCliReprISSC_Mac"  >
                    <input type="text" tabindex="13" id="txtDescDistritoReprISSC_Mac" name="txtDescDistritoReprISSC_Mac" class="w75 textUpper clPDReprISSC_Mac clDatCliReprISSC_Mac" readonly ></td>
                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" tabindex="21" id="txtLoteReprISSC_Mac" name="txtLoteReprISSC_Mac" maxlength="6" class="w80 clDirReprISSC_Mac textUpper clDatCliReprISSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td> 
                <td>REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea tabindex="24" rows="3" id="txtRefDirReprISSC_Mac" name="txtRefDirReprISSC_Mac" class="textUpper clDatCliReprISSC_Mac"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td class="tdIzq"><input type="text" tabindex="14" id="txtNumZonaReprISSC_Mac" name="txtNumZonaReprISSC_Mac" class="w15 clDirReprISSC_Mac tdCent textUpper clPDDepReprISSC_Mac clDatCliReprISSC_Mac"  >
                    <input type="text" tabindex="15" id="txtTipoZonaReprISSC_Mac" name="txtTipoZonaReprISSC_Mac" class="w15 textUpper clDirReprISSC_Mac clPDDepReprISSC_Mac clDatCliReprISSC_Mac" readonly >
                    <input type="text" tabindex="16" id="txtDescZonaReprISSC_Mac" name="txtDescZonaReprISSC_Mac" class="w55 textUpper clDirReprISSC_Mac clPDDepReprISSC_Mac clDatCliReprISSC_Mac" readonly >
                    <input type="hidden" id="txtIdZonaReprISSC_Mac" name="txtIdZonaReprISSC_Mac" class="textUpper clPDDepReprISSC_Mac clDirReprISSC_Mac clDatCliReprISSC_Mac" >
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" tabindex="22" id="txtNumeroReprISSC_Mac" name="txtNumeroReprISSC_Mac" maxlength="10" class="w80 clDatCliReprISSC_Mac textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" tabindex="17" id="txtNumViaReprISSC_Mac" name="txtNumViaReprISSC_Mac" class="w15  clDirReprISSC_Mac tdCent textUpper clPDDepReprISSC_Mac clDatCliReprISSC_Mac" >
                    <input type="text" tabindex="18" id="txtTipoViaReprISSC_Mac" name="txtTipoViaReprISSC_Mac" class="w15 clPDDepReprISSC_Mac clDatCliReprISSC_Mac" readonly >
                    <input type="text" tabindex="19" id="txtDescViaReprISSC_Mac" name="txtDescViaReprISSC_Mac" class="w55 clPDDepReprISSC_Mac clDatCliReprISSC_Mac" readonly >
                    <input type="hidden" id="txtIdViaReprISSC_Mac" name="txtIdViaReprISSC_Mac" class="clDirReprISSC_Mac clPDDepReprISSC_Mac clDatCliReprISSC_Mac" >
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirReprISSC_Mac" name="txtDirReprISSC_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirReprISSC_Mac" tabindex="25" name="btnAceptarDirReprISSC_Mac" class="w95" >ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
        </tbody>
    </table>    
    
</div>
