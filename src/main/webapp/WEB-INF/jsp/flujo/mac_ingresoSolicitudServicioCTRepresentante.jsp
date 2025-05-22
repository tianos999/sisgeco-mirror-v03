<div class="tdCent w100" id="divReprISSCT_Mac">
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocReprISSCT_Mac" name="txtIdTipoDocReprISSCT_Mac" class="w25 tdCent textUpper clDocCliReprISSCT tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocReprISSCT_Mac" name="txtDescTipoDocReprISSCT_Mac"  class="w65 textUpper clDocCliReprISSCT" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocReprISSCT_Mac" name="txtDocReprISSCT_Mac" class="w100 tdCent clDocCliReprISSCT" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" /></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteReprISSCT_Mac" name="btnBuscarClienteReprISSCT_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaReprISSCT_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresReprISSCT_Mac" name="txtNombresReprISSCT_Mac" maxlength="80" class="w100 textUpper clDatCliReprISSCT" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaReprISSCT_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatReprISSCT_Mac" name="txtApePatReprISSCT_Mac" maxlength="20" class="w95 textUpper clDatCliReprISSCT" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatReprISSCT_Mac" name="txtApeMatReprISSCT_Mac" maxlength="20" class="w100 textUpper clDatCliReprISSCT" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="7"></td>
                <td></td>
            </tr>    
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellReprISSCT_Mac" name="txtTelCellReprISSCT_Mac" maxlength="10" class="w95 clDatCliReprISSCT" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoReprISSCT_Mac" name="txtTelFijoReprISSCT_Mac" maxlength="10" class="w100 clDatCliReprISSCT" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
        </tbody>
    </table>
    <br>
    <hr>
    <p></p>
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th width="10%"></th><th width="35%"></th><th width="10%"></th><th width="10%"></th><th width="15%"></th><th width="20%"></th></tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)PROVINCIA</td>
                <td class="tdIzq"><input type="text" tabindex="10" id="txtIdProvinciaReprISSCT_Mac" name="txtIdProvinciaReprISSCT_Mac" class="w15 clDirReprISSCT_Cat tdCent textUpper clPDReprISSCT_Mac clDatCliReprISSCT" >
                    <input type="text" tabindex="11" id="txtDescProvinciaReprISSCT_Mac" name="txtDescProvinciaReprISSCT_Mac" class="clDirReprISSCT_Cat w75 textUpper clPDReprISSCT_Mac clDatCliReprISSCT" readonly ></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq"><input type="text" tabindex="20" id="txtMznReprISSCT_Mac" list ="datalistManzanasMuniISSCT_Mac" name="txtMznReprISSCT_Mac" maxlength="6" class="w80 textUpper clDirReprISSCT clDatCliReprISSCT" onkeydown="return permiteOnkeyDown(event, 'num_car')"/></td>
                <td colspan="2" class="tdIzq"></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq"><input  tabindex="12" type="text" id="txtIdDistritoReprISSCT_Mac" name="txtIdDistritoReprISSCT_Mac"  class="clDirReprISSCT_Cat w15 tdCent textUpper clPDReprISSCT_Mac clDatCliReprISSCT"  >
                    <input type="text" tabindex="13" id="txtDescDistritoReprISSCT_Mac" name="txtDescDistritoReprISSCT_Mac" class="clDirReprISSCT_Cat w75 textUpper clPDReprISSCT_Mac clDatCliReprISSCT" readonly ></td>
                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" tabindex="21" id="txtLoteReprISSCT_Mac" name="txtLoteReprISSCT_Mac" maxlength="10" class="clDirReprISSCT_Cat w80 textUpper clDatCliReprISSCT" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td> 
                <td>REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea tabindex="24" rows="3" id="txtRefDirReprISSCT_Mac" name="txtRefDirReprISSCT_Mac" class="textUpper clDatCliReprISSCT"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td class="tdIzq"><input type="text" tabindex="14" id="txtNumZonaReprISSCT_Mac" name="txtNumZonaReprISSCT_Mac" class="clDirReprISSCT_Cat w15 tdCent textUpper clPDDepReprISSCT_Mac clDatCliReprISSCT"  >
                    <input type="text" tabindex="15" id="txtTipoZonaReprISSCT_Mac" name="txtTipoZonaReprISSCT_Mac" class="clDirReprISSCT_Cat w15 textUpper clPDDepReprISSCT_Mac clDatCliReprISSCT" readonly >
                    <input type="text" tabindex="16" id="txtDescZonaReprISSCT_Mac" name="txtDescZonaReprISSCT_Mac" class="w55 textUpper clPDDepReprISSCT_Mac clDatCliReprISSCT" readonly >
                    <input type="hidden" id="txtIdZonaReprISSCT_Mac" name="txtIdZonaReprISSCT_Mac" class="clDirReprISSCT_Cat textUpper clPDDepReprISSCT_Mac clDatCliReprISSCT" >
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" tabindex="22" id="txtNumeroReprISSCT_Mac" name="txtNumeroReprISSCT_Mac" maxlength="6" class="clDirReprISSCT_Cat w80 clDatCliReprISSCT" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" tabindex="17" id="txtNumViaReprISSCT_Mac" name="txtNumViaReprISSCT_Mac" class="clDirReprISSCT_Cat w15  tdCent textUpper clPDDepReprISSCT_Mac clDatCliReprISSCT" >
                    <input type="text" tabindex="18" id="txtTipoViaReprISSCT_Mac" name="txtTipoViaReprISSCT_Mac" class="clDirReprISSCT_Cat w15 clPDDepReprISSCT_Mac clDatCliReprISSCT" readonly >
                    <input type="text" tabindex="19" id="txtDescViaReprISSCT_Mac" name="txtDescViaReprISSCT_Mac" class="w55 clPDDepReprISSCT_Mac clDatCliReprISSCT" readonly >
                    <input type="hidden" id="txtIdViaReprISSCT_Mac" name="txtIdViaReprISSCT_Mac" class="clPDDepReprISSCT_Mac clDatCliReprISSCT" >
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirReprISSCT_Mac" name="txtDirReprISSCT_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirReprISSCT_Mac" tabindex="25" name="btnAceptarDirReprISSCT_Mac" class="w95" >ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
        </tbody>
    </table>    
</div>
