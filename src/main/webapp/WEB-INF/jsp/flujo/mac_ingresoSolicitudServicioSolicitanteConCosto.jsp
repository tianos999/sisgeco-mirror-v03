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
                    <input type="text" id="txtIdTipoDocSoliISSCC_Mac" name="txtIdTipoDocSoliISSCC_Mac" class="w25 tdCent textUpper clDocCliSoliISSCC_Mac tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocSoliISSCC_Mac" name="txtDescTipoDocSoliISSCC_Mac"  class="w65 textUpper clDocCliSoliISSCC_Mac" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliISSCC_Mac" name="txtDocSoliISSCC_Mac" class="w100 tdCent clDocCliSoliISSCC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliISSCC_Mac" name="btnBuscarClienteSoliISSCC_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>                                
            <tr class="trPersonaSoliISSCC_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliISSCC_Mac" name="txtNombresSoliISSCC_Mac" maxlength="80" class="w100 textUpper clDatCliSoliISSCC_Mac clCliSoliISSCC_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliISSCC_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliISSCC_Mac" name="txtApePatSoliISSCC_Mac" maxlength="30" class="w95 textUpper clDatCliSoliISSCC_Mac clCliSoliISSCC_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliISSCC_Mac" name="txtApeMatSoliISSCC_Mac" maxlength="30" class="w100 textUpper clDatCliSoliISSCC_Mac clCliSoliISSCC_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="7"></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISSCC_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliISSCC_Mac" name="txtRazSocialSoliISSCC_Mac" maxlength="80" class="w100 textUpper clDatCliSoliISSCC_Mac clCliSoliISSCC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISSCC_Mac">
                <td class="tdIzq">(*)ESTABLECIMIENTO</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtEstablecimientoSoliISSCC_Mac" name="txtEstablecimientoSoliISSCC_Mac" maxlength="80" class="w100 textUpper clCliSoliISSCC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>            
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliISSCC_Mac" name="txtTelCellSoliISSCC_Mac" maxlength="10" class="w95 clDatCliSoliISSCC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliISSCC_Mac" name="txtTelFijoSoliISSCC_Mac" maxlength="10" class="w100 clDatCliSoliISSCC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailSolISSCC_Mac" name="txtEmailSolISSCC_Mac" maxlength="100" class="w95 clDatCliSoliISSCC_Mac" tabindex="12" /></td>
                <td colspan="2" class="tdIzq"><label id="lblMsjeEmailSolISSCC_Mac" class="lbFracaso"></label></td>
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
                    <input type="text" id="txtIdProvinciaSoliISSCC_Mac" name="txtIdProvinciaSoliISSCC_Mac" class="w15 tdCent textUpper clDirSoliISSCC_Mac clPDSoliISSCC_Mac clDatCliSoliISSCC_Mac" tabindex="12">
                    <input type="text" id="txtDescProvinciaSoliISSCC_Mac" name="txtDescProvinciaSoliISSCC_Mac" class="w75 textUpper clPDSoliISSCC_Mac clDatCliSoliISSCC_Mac" readonly tabindex="13" >
                </td>

                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text"  id="txtMznSoliISSCC_Mac" list ="datalistManzanasMuniISSCC_Mac" name="txtMznSoliISSCC_Mac" class="w70 clDirSoliISSCC_Mac textUpper clDatCliSoliISSCC_Mac"  tabindex="21">
                </td>
                <td colspan="2" class="tdIzq"></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoSoliISSCC_Mac" name="txtIdDistritoSoliISSCC_Mac"  class="w15 tdCent clDirSoliISSCC_Mac textUpper clPDSoliISSCC_Mac clDatCliSoliISSCC_Mac"  tabindex="14">
                    <input type="text" id="txtDescDistritoSoliISSCC_Mac" name="txtDescDistritoSoliISSCC_Mac" class="w75 textUpper clPDSoliISSCC_Mac clDatCliSoliISSCC_Mac" readonly tabindex="15">
                </td>

                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteSoliISSCC_Mac" name="txtLoteSoliISSCC_Mac" maxlength="6" class="w80 clDirSoliISSCC_Mac textUpper clDatCliSoliISSCC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="22"></td>
                <td>REFERENCIA</td>                                    
                <td class="tdIzq tdTop" rowspan="2"><textarea rows="3" id="txtRefDirSoliISSCC_Mac" name="txtRefDirSoliISSCC_Mac" class="textUpper clDatCliSoliISSCC_Mac" tabindex="24"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq">
                    <input type="text" id="txtNumZonaSoliISSCC_Mac" name="txtNumZonaSoliISSCC_Mac" class="w15 tdCent textUpper clDirSoliISSCC_Mac clPDDepSoliISSCC_Mac clDatCliSoliISSCC_Mac"  tabindex="16">
                    <input type="text" id="txtTipoZonaSoliISSCC_Mac" name="txtTipoZonaSoliISSCC_Mac" class="w15 textUpper clDirSoliISSCC_Mac clPDDepSoliISSCC_Mac clDatCliSoliISSCC_Mac" readonly >
                    <input type="text" id="txtDescZonaSoliISSCC_Mac" name="txtDescZonaSoliISSCC_Mac" class="w55 textUpper clDirSoliISSCC_Mac clPDDepSoliISSCC_Mac clDatCliSoliISSCC_Mac" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroSoliISSCC_Mac" name="txtNumeroSoliISSCC_Mac" maxlength="6" class="w80 clDatCliSoliISSCC_Mac  textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="23"></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaSoliISSCC_Mac" name="txtNumViaSoliISSCC_Mac" class="w15 tdCent clDirSoliISSCC_Mac textUpper clPDDepSoliISSCC_Mac clDatCliSoliISSCC_Mac" tabindex="18" >
                    <input type="text" id="txtTipoViaSoliISSCC_Mac" name="txtTipoViaSoliISSCC_Mac" class="w15 clPDDepSoliISSCC_Mac clDirSoliISSCC_Mac clDatCliSoliISSCC_Mac" readonly >
                    <input type="text" id="txtDescViaSoliISSCC_Mac" name="txtDescViaSoliISSCC_Mac" class="w55 clPDDepSoliISSCC_Mac clDirSoliISSCC_Mac clDatCliSoliISSCC_Mac" readonly >
                </td>
            </tr>

            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirSoliISSCC_Mac" name="txtDirSoliISSCC_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirSoliISSCC_Mac" name="btnAceptarDirSoliISSCC_Mac" class="w95" tabindex="25">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
            <tr><td>
                    <input type="hidden" id="txtIdZonaSoliISSCC_Mac" name="txtIdZonaSoliISSCC_Mac" class="textUpper clPDDepSoliISSCC_Mac clDatCliSoliISSCC_Mac" >
                    <input type="hidden" id="txtIdViaSoliISSCC_Mac" name="txtIdViaSoliISSCC_Mac" class="clPDDepSoliISSCC_Mac clDatCliSoliISSCC_Mac" >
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
                    <input type="checkbox" id="chkTipoSoliISSCC_Mac" name="chkTipoSoliISSCC_Mac"/>
                    <label for="chkTipoSoliISSCC_Mac" class="tdIzq" >EXISTE UN REPRESENTANTE</label>
                </td>
            </tr>                                
        </tbody>
    </table>
</div>