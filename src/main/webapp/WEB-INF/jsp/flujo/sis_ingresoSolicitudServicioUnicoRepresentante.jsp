<div class="tdCent w100" id="divRepr${sufijo}">
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocRepr${sufijo}" name="txtIdTipoDocRepr${sufijo}" class="w25 tdCent textUpper clDocCliRepr${sufijo} tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocRepr${sufijo}" name="txtDescTipoDocRepr${sufijo}"  class="w65 textUpper clDocCliRepr${sufijo}" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocRepr${sufijo}" name="txtDocRepr${sufijo}" class="w100 tdCent clDocCliRepr${sufijo}" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteRepr${sufijo}" name="btnBuscarClienteRepr${sufijo}" tabindex="4" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaRepr${sufijo}">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresRepr${sufijo}" name="txtNombresRepr${sufijo}" maxlength="80" class="w100 textUpper clDatCliRepr${sufijo}" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaRepr${sufijo}">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatRepr${sufijo}" name="txtApePatRepr${sufijo}" maxlength="30" class="w95 textUpper clDatCliRepr${sufijo}" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatRepr${sufijo}" name="txtApeMatRepr${sufijo}" maxlength="30" class="w100 textUpper clDatCliRepr${sufijo}" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="7"></td>
                <td></td>
            </tr>    
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellRepr${sufijo}" name="txtTelCellRepr${sufijo}" maxlength="10" class="w95 clDatCliRepr${sufijo}" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoRepr${sufijo}" name="txtTelFijoRepr${sufijo}" maxlength="10" class="w100 clDatCliRepr${sufijo}" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailRepr${sufijo}" name="txtEmailRepr${sufijo}" maxlength="100" class="w95 clDatCliRepr${sufijo}" tabindex="12" /></td>
                <td class="tdIzq"><label id="lblMsjeEmailRepr${sufijo}" class="lbFracaso"></label></td>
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
                <td class="tdIzq"><input type="text" tabindex="10" id="txtIdProvinciaRepr${sufijo}" name="txtIdProvinciaRepr${sufijo}" class="w15 clDirRepr${sufijo} tdCent textUpper clPDRepr${sufijo} clDatCliRepr${sufijo}" >
                    <input type="text" tabindex="11" id="txtDescProvinciaRepr${sufijo}" name="txtDescProvinciaRepr${sufijo}" class="w75 clDirRepr${sufijo} textUpper clPDRepr${sufijo} clDatCliRepr${sufijo}" readonly ></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text" tabindex="20" list="datalistManzanasMuni${sufijo}" id="txtMznRepr${sufijo}" name="txtMznRepr${sufijo}" maxlength="6" class="w70 clDirRepr${sufijo} textUpper clDatCliRepr${sufijo}" onkeydown="return permiteOnkeyDown(event, 'num_car')" ></td>                                    
                <td colspan="2" class="tdIzq"></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq"><input  tabindex="12" type="text" id="txtIdDistritoRepr${sufijo}" name="txtIdDistritoRepr${sufijo}"  class="w15 clDirRepr${sufijo} tdCent textUpper clPDRepr${sufijo} clDatCliRepr${sufijo}"  >
                    <input type="text" tabindex="13" id="txtDescDistritoRepr${sufijo}" name="txtDescDistritoRepr${sufijo}" class="w75 textUpper clPDRepr${sufijo} clDatCliRepr${sufijo}" readonly ></td>
                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" tabindex="21" id="txtLoteRepr${sufijo}" name="txtLoteRepr${sufijo}" maxlength="6" class="w80 clDirRepr${sufijo} textUpper clDatCliRepr${sufijo}" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td> 
                <td>REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea tabindex="24" rows="3" id="txtRefDirRepr${sufijo}" name="txtRefDirRepr${sufijo}" class="textUpper clDatCliRepr${sufijo}"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td class="tdIzq"><input type="text" tabindex="14" id="txtNumZonaRepr${sufijo}" name="txtNumZonaRepr${sufijo}" class="w15 clDirRepr${sufijo} tdCent textUpper clPDDepRepr${sufijo} clDatCliRepr${sufijo}"  >
                    <input type="text" tabindex="15" id="txtTipoZonaRepr${sufijo}" name="txtTipoZonaRepr${sufijo}" class="w15 textUpper clDirRepr${sufijo} clPDDepRepr${sufijo} clDatCliRepr${sufijo}" readonly >
                    <input type="text" tabindex="16" id="txtDescZonaRepr${sufijo}" name="txtDescZonaRepr${sufijo}" class="w55 textUpper clDirRepr${sufijo} clPDDepRepr${sufijo} clDatCliRepr${sufijo}" readonly >
                    <input type="hidden" id="txtIdZonaRepr${sufijo}" name="txtIdZonaRepr${sufijo}" class="textUpper clPDDepRepr${sufijo} clDirRepr${sufijo} clDatCliRepr${sufijo}" >
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" tabindex="22" id="txtNumeroRepr${sufijo}" name="txtNumeroRepr${sufijo}" maxlength="6" class="w80 clDatCliRepr${sufijo} textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" tabindex="17" id="txtNumViaRepr${sufijo}" name="txtNumViaRepr${sufijo}" class="w15  clDirRepr${sufijo} tdCent textUpper clPDDepRepr${sufijo} clDatCliRepr${sufijo}" >
                    <input type="text" tabindex="18" id="txtTipoViaRepr${sufijo}" name="txtTipoViaRepr${sufijo}" class="w15 clPDDepRepr${sufijo} clDatCliRepr${sufijo}" readonly >
                    <input type="text" tabindex="19" id="txtDescViaRepr${sufijo}" name="txtDescViaRepr${sufijo}" class="w55 clPDDepRepr${sufijo} clDatCliRepr${sufijo}" readonly >
                    <input type="hidden" id="txtIdViaRepr${sufijo}" name="txtIdViaRepr${sufijo}" class="clDirRepr${sufijo} clPDDepRepr${sufijo} clDatCliRepr${sufijo}" >
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirRepr${sufijo}" name="txtDirRepr${sufijo}" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirRepr${sufijo}" tabindex="25" name="btnAceptarDirRepr${sufijo}" class="w95" >ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
        </tbody>
    </table>    
    
</div>
