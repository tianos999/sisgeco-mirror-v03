<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<div class="tdCent w100">
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocSoliISSSC_Mac" name="txtIdTipoDocSoliISSSC_Mac" class="w25 tdCent textUpper clDocCliSoliISSSC_Mac tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocSoliISSSC_Mac" name="txtDescTipoDocSoliISSSC_Mac"  class="w65 textUpper clDocCliSoliISSSC_Mac" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliISSSC_Mac" name="txtDocSoliISSSC_Mac" class="w100 tdCent clDocCliSoliISSSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliISSSC_Mac" name="btnBuscarClienteSoliISSSC_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>                                
            <tr class="trPersonaSoliISSSC_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliISSSC_Mac" name="txtNombresSoliISSSC_Mac" maxlength="80" class="w100 textUpper clDatCliSoliISSSC_Mac clCliSoliISSSC_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliISSSC_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliISSSC_Mac" name="txtApePatSoliISSSC_Mac" maxlength="30" class="w95 textUpper clDatCliSoliISSSC_Mac clCliSoliISSSC_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliISSSC_Mac" name="txtApeMatSoliISSSC_Mac" maxlength="30" class="w100 textUpper clDatCliSoliISSSC_Mac clCliSoliISSSC_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="7"></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISSSC_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliISSSC_Mac" name="txtRazSocialSoliISSSC_Mac" maxlength="80" class="w100 textUpper clDatCliSoliISSSC_Mac clCliSoliISSSC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISSSC_Mac">
                <td class="tdIzq">(*)ESTABLECIMIENTO</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtEstablecimientoSoliISSSC_Mac" name="txtEstablecimientoSoliISSSC_Mac" maxlength="80" class="w100 textUpper clCliSoliISSSC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>            
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliISSSC_Mac" name="txtTelCellSoliISSSC_Mac" maxlength="10" class="w95 clDatCliSoliISSSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliISSSC_Mac" name="txtTelFijoSoliISSSC_Mac" maxlength="10" class="w100 clDatCliSoliISSSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailSolISSSC_Mac" name="txtEmailSolISSSC_Mac" maxlength="100" class="w95 clDatCliSoliISSSC_Mac" tabindex="12" /></td>
                <td colspan="2" class="tdIzq"><label id="lblMsjeEmailSolISSSC_Mac" class="lbFracaso"></label></td>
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
                <td class="tdIzq">
                    <input type="text" id="txtIdProvinciaSoliISSSC_Mac" name="txtIdProvinciaSoliISSSC_Mac" class="w15 tdCent textUpper clDirSoliISSSC_Mac clPDSoliISSSC_Mac clDatCliSoliISSSC_Mac" tabindex="12">
                    <input type="text" id="txtDescProvinciaSoliISSSC_Mac" name="txtDescProvinciaSoliISSSC_Mac" class="w75 textUpper clPDSoliISSSC_Mac clDatCliSoliISSSC_Mac" readonly tabindex="13" >
                </td>

                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text"  id="txtMznSoliISSSC_Mac" list ="datalistManzanasMuniISSSC_Mac" name="txtMznSoliISSSC_Mac" class="w70 clDirSoliISSSC_Mac textUpper clDatCliSoliISSSC_Mac"  tabindex="21">
                </td>
                <td colspan="2" class="tdIzq"></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoSoliISSSC_Mac" name="txtIdDistritoSoliISSSC_Mac"  class="w15 tdCent clDirSoliISSSC_Mac textUpper clPDSoliISSSC_Mac clDatCliSoliISSSC_Mac"  tabindex="14">
                    <input type="text" id="txtDescDistritoSoliISSSC_Mac" name="txtDescDistritoSoliISSSC_Mac" class="w75 textUpper clPDSoliISSSC_Mac clDatCliSoliISSSC_Mac" readonly tabindex="15">
                </td>

                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteSoliISSSC_Mac" name="txtLoteSoliISSSC_Mac" maxlength="10" class="w80 clDirSoliISSSC_Mac textUpper clDatCliSoliISSSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="22"></td>
                <td>REFERENCIA</td>                                    
                <td class="tdIzq tdTop" rowspan="2"><textarea rows="3" id="txtRefDirSoliISSSC_Mac" name="txtRefDirSoliISSSC_Mac" class="textUpper clDatCliSoliISSSC_Mac" tabindex="24"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq">
                    <input type="text" id="txtNumZonaSoliISSSC_Mac" name="txtNumZonaSoliISSSC_Mac" class="w15 tdCent textUpper clDirSoliISSSC_Mac clPDDepSoliISSSC_Mac clDatCliSoliISSSC_Mac"  tabindex="16">
                    <input type="text" id="txtTipoZonaSoliISSSC_Mac" name="txtTipoZonaSoliISSSC_Mac" class="w15 textUpper clDirSoliISSSC_Mac clPDDepSoliISSSC_Mac clDatCliSoliISSSC_Mac" readonly >
                    <input type="text" id="txtDescZonaSoliISSSC_Mac" name="txtDescZonaSoliISSSC_Mac" class="w55 textUpper clDirSoliISSSC_Mac clPDDepSoliISSSC_Mac clDatCliSoliISSSC_Mac" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroSoliISSSC_Mac" name="txtNumeroSoliISSSC_Mac" maxlength="6" class="w80 clDatCliSoliISSSC_Mac  textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="23"></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaSoliISSSC_Mac" name="txtNumViaSoliISSSC_Mac" class="w15 tdCent clDirSoliISSSC_Mac textUpper clPDDepSoliISSSC_Mac clDatCliSoliISSSC_Mac" tabindex="18" >
                    <input type="text" id="txtTipoViaSoliISSSC_Mac" name="txtTipoViaSoliISSSC_Mac" class="w15 clPDDepSoliISSSC_Mac clDirSoliISSSC_Mac clDatCliSoliISSSC_Mac" readonly >
                    <input type="text" id="txtDescViaSoliISSSC_Mac" name="txtDescViaSoliISSSC_Mac" class="w55 clPDDepSoliISSSC_Mac clDirSoliISSSC_Mac clDatCliSoliISSSC_Mac" readonly >
                </td>
            </tr>

            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirSoliISSSC_Mac" name="txtDirSoliISSSC_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirSoliISSSC_Mac" name="btnAceptarDirSoliISSSC_Mac" class="w95" tabindex="25">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
            <tr><td>
                    <input type="hidden" id="txtIdZonaSoliISSSC_Mac" name="txtIdZonaSoliISSSC_Mac" class="textUpper clPDDepSoliISSSC_Mac clDatCliSoliISSSC_Mac" >
                    <input type="hidden" id="txtIdViaSoliISSSC_Mac" name="txtIdViaSoliISSSC_Mac" class="clPDDepSoliISSSC_Mac clDatCliSoliISSSC_Mac" >
                </td></tr>
        </tbody>
    </table>
</div>
<div class="tdIzq w100">
    <table class="w100">
        <thead>      
            <tr>
                <th class="w100"></th>
            </tr>
        </thead>
        <tbody>
            <tr>                
                <td class="tdDer">
                    <input type="checkbox" id="chkTipoSoliISSSC_Mac" name="chkTipoSoliISSSC_Mac"/>
                    <label for="chkTipoSoliISSSC_Mac" class="tdIzq" >EXISTE UN REPRESENTANTE</label>
                </td>
            </tr>                                
        </tbody>
    </table>
</div>