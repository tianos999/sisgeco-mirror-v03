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
                    <input type="text" id="txtIdTipoDocSoliISSC_Mac" name="txtIdTipoDocSoliISSC_Mac" class="w25 tdCent textUpper clDocCliSoliISSC_Mac tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocSoliISSC_Mac" name="txtDescTipoDocSoliISSC_Mac"  class="w65 textUpper clDocCliSoliISSC_Mac" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliISSC_Mac" name="txtDocSoliISSC_Mac" class="w100 tdCent clDocCliSoliISSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliISSC_Mac" name="btnBuscarClienteSoliISSC_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>                                
            <tr class="trPersonaSoliISSC_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliISSC_Mac" name="txtNombresSoliISSC_Mac" maxlength="80" class="w100 textUpper clDatCliSoliISSC_Mac clCliSoliISSC_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliISSC_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliISSC_Mac" name="txtApePatSoliISSC_Mac" maxlength="30" class="w95 textUpper clDatCliSoliISSC_Mac clCliSoliISSC_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliISSC_Mac" name="txtApeMatSoliISSC_Mac" maxlength="30" class="w100 textUpper clDatCliSoliISSC_Mac clCliSoliISSC_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="7"></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISSC_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliISSC_Mac" name="txtRazSocialSoliISSC_Mac" maxlength="80" class="w100 textUpper clDatCliSoliISSC_Mac clCliSoliISSC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISSC_Mac">
                <td class="tdIzq">(*)ESTABLECIMIENTO</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtEstablecimientoSoliISSC_Mac" name="txtEstablecimientoSoliISSC_Mac" maxlength="80" class="w100 textUpper clCliSoliISSC_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>            
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliISSC_Mac" name="txtTelCellSoliISSC_Mac" maxlength="10" class="w95 clDatCliSoliISSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliISSC_Mac" name="txtTelFijoSoliISSC_Mac" maxlength="10" class="w100 clDatCliSoliISSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailSolISSC_Mac" name="txtEmailSolISSC_Mac" maxlength="100" class="w95 clDatCliSoliISSC_Mac" tabindex="12" /></td>
                <td colspan="2" class="tdIzq"><label id="lblMsjeEmailSolISSC_Mac" class="lbFracaso"></label></td>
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
                    <input type="text" id="txtIdProvinciaSoliISSC_Mac" name="txtIdProvinciaSoliISSC_Mac" class="w15 tdCent textUpper clDirSoliISSC_Mac clPDSoliISSC_Mac clDatCliSoliISSC_Mac" tabindex="12">
                    <input type="text" id="txtDescProvinciaSoliISSC_Mac" name="txtDescProvinciaSoliISSC_Mac" class="w75 textUpper clPDSoliISSC_Mac clDatCliSoliISSC_Mac" readonly tabindex="13" >
                </td>

                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text"  id="txtMznSoliISSC_Mac" list ="datalistManzanasMuniISSC_Mac" name="txtMznSoliISSC_Mac" class="w70 clDirSoliISSC_Mac textUpper clDatCliSoliISSC_Mac"  tabindex="21">
                </td>
                <td colspan="2" class="tdIzq"></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoSoliISSC_Mac" name="txtIdDistritoSoliISSC_Mac"  class="w15 tdCent clDirSoliISSC_Mac textUpper clPDSoliISSC_Mac clDatCliSoliISSC_Mac"  tabindex="14">
                    <input type="text" id="txtDescDistritoSoliISSC_Mac" name="txtDescDistritoSoliISSC_Mac" class="w75 textUpper clPDSoliISSC_Mac clDatCliSoliISSC_Mac" readonly tabindex="15">
                </td>

                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteSoliISSC_Mac" name="txtLoteSoliISSC_Mac" maxlength="10" class="w80 clDirSoliISSC_Mac textUpper clDatCliSoliISSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="22"></td>
                <td>REFERENCIA</td>                                    
                <td class="tdIzq tdTop" rowspan="2"><textarea rows="3" id="txtRefDirSoliISSC_Mac" name="txtRefDirSoliISSC_Mac" class="textUpper clDatCliSoliISSC_Mac" tabindex="24"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq">
                    <input type="text" id="txtNumZonaSoliISSC_Mac" name="txtNumZonaSoliISSC_Mac" class="w15 tdCent textUpper clDirSoliISSC_Mac clPDDepSoliISSC_Mac clDatCliSoliISSC_Mac"  tabindex="16">
                    <input type="text" id="txtTipoZonaSoliISSC_Mac" name="txtTipoZonaSoliISSC_Mac" class="w15 textUpper clDirSoliISSC_Mac clPDDepSoliISSC_Mac clDatCliSoliISSC_Mac" readonly >
                    <input type="text" id="txtDescZonaSoliISSC_Mac" name="txtDescZonaSoliISSC_Mac" class="w55 textUpper clDirSoliISSC_Mac clPDDepSoliISSC_Mac clDatCliSoliISSC_Mac" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroSoliISSC_Mac" name="txtNumeroSoliISSC_Mac" maxlength="6" class="w80 clDatCliSoliISSC_Mac  textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="23"></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaSoliISSC_Mac" name="txtNumViaSoliISSC_Mac" class="w15 tdCent clDirSoliISSC_Mac textUpper clPDDepSoliISSC_Mac clDatCliSoliISSC_Mac" tabindex="18" >
                    <input type="text" id="txtTipoViaSoliISSC_Mac" name="txtTipoViaSoliISSC_Mac" class="w15 clPDDepSoliISSC_Mac clDirSoliISSC_Mac clDatCliSoliISSC_Mac" readonly >
                    <input type="text" id="txtDescViaSoliISSC_Mac" name="txtDescViaSoliISSC_Mac" class="w55 clPDDepSoliISSC_Mac clDirSoliISSC_Mac clDatCliSoliISSC_Mac" readonly >
                </td>
            </tr>

            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirSoliISSC_Mac" name="txtDirSoliISSC_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirSoliISSC_Mac" name="btnAceptarDirSoliISSC_Mac" class="w95" tabindex="25">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
            <tr><td>
                    <input type="hidden" id="txtIdZonaSoliISSC_Mac" name="txtIdZonaSoliISSC_Mac" class="textUpper clPDDepSoliISSC_Mac clDatCliSoliISSC_Mac" >
                    <input type="hidden" id="txtIdViaSoliISSC_Mac" name="txtIdViaSoliISSC_Mac" class="clPDDepSoliISSC_Mac clDatCliSoliISSC_Mac" >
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
                    <input type="checkbox" id="chkTipoSoliISSC_Mac" name="chkTipoSoliISSC_Mac"/>
                    <label for="chkTipoSoliISSC_Mac" class="tdIzq" >EXISTE UN REPRESENTANTE</label>
                </td>
            </tr>                                
        </tbody>
    </table>
</div>