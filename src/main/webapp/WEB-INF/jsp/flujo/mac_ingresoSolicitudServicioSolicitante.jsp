<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<div class="tdCent w100">
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocSoliISS_Mac" name="txtIdTipoDocSoliISS_Mac" class="w25 tdCent textUpper clDocCliSoliISS tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocSoliISS_Mac" name="txtDescTipoDocSoliISS_Mac"  class="w65 textUpper clDocCliSoliISS" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliISS_Mac" name="txtDocSoliISS_Mac" class="w100 tdCent clDocCliSoliISS" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliISS_Mac" name="btnBuscarClienteSoliISS_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>                                
            <tr class="trPersonaSoliISS_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliISS_Mac" name="txtNombresSoliISS_Mac" maxlength="80" class="w100 textUpper clDatCliSoliISS" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliISS_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliISS_Mac" name="txtApePatSoliISS_Mac" maxlength="30" class="w95 textUpper clDatCliSoliISS" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliISS_Mac" name="txtApeMatSoliISS_Mac" maxlength="30" class="w100 textUpper clDatCliSoliISS" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="7"></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISS_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliISS_Mac" name="txtRazSocialSoliISS_Mac" maxlength="50" class="w100 textUpper clDatCliSoliISS" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISS_Mac">
                <td class="tdIzq">(*)ESTABLECIMIENTO</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtEstablecimientoSoliISS_Mac" name="txtEstablecimientoSoliISS_Mac" maxlength="50" class="w100 textUpper" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>            
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliISS_Mac" name="txtTelCellSoliISS_Mac" maxlength="10" class="w95 clDatCliSoliISS" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliISS_Mac" name="txtTelFijoSoliISS_Mac" maxlength="10" class="w100 clDatCliSoliISS" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailSolISS_Mac" name="txtEmailSolISS_Mac" maxlength="100" class="w95 clDatCliSoliISS" tabindex="12" /></td>
                <td colspan="2" class="tdIzq"><label id="lblMsjeEmailSolISS_Mac" class="lbFracaso"></label></td>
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
                    <input type="text" id="txtIdProvinciaSoliISS_Mac" name="txtIdProvinciaSoliISS_Mac" class="w15 tdCent textUpper clDirSoliISS_Cat clPDSoliISS_Mac clDatCliSoliISS" tabindex="12">
                    <input type="text" id="txtDescProvinciaSoliISS_Mac" name="txtDescProvinciaSoliISS_Mac" class="w75 textUpper clPDSoliISS_Mac clDatCliSoliISS" readonly tabindex="13" >
                </td>

                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text"  id="txtMznSoliISS_Mac" list ="datalistManzanasMuniISS_Mac" name="txtMznSoliISS_Mac" class="w70 clDirSoliISS_Cat textUpper clDatCliSoliISS"  tabindex="21">
                </td>
                <td colspan="2" class="tdIzq"><input type="checkbox" id="chkMismaProvDistSoliISS_Mac" name="chkMismaProvDistSoliISS_Mac" class="clDatCliSoliISS" ><label for="chkMismaProvDistSoliISS_Mac">MISMA QUE SOLICITUD</label></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoSoliISS_Mac" name="txtIdDistritoSoliISS_Mac"  class="w15 tdCent clDirSoliISS_Cat textUpper clPDSoliISS_Mac clDatCliSoliISS"  tabindex="14">
                    <input type="text" id="txtDescDistritoSoliISS_Mac" name="txtDescDistritoSoliISS_Mac" class="w75 textUpper clPDSoliISS_Mac clDatCliSoliISS" readonly tabindex="15">
                </td>

                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteSoliISS_Mac" name="txtLoteSoliISS_Mac" maxlength="6" class="w80 clDirSoliISS_Cat textUpper clDatCliSoliISS" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="22"></td>
                <td>REFERENCIA</td>                                    
                <td class="tdIzq tdTop" rowspan="2"><textarea rows="3" id="txtRefDirSoliISS_Mac" name="txtRefDirSoliISS_Mac" class="textUpper clDatCliSoliISS" tabindex="24"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq">
                    <input type="text" id="txtNumZonaSoliISS_Mac" name="txtNumZonaSoliISS_Mac" class="w15 tdCent textUpper clDirSoliISS_Cat clPDDepSoliISS_Mac clDatCliSoliISS"  tabindex="16">
                    <input type="text" id="txtTipoZonaSoliISS_Mac" name="txtTipoZonaSoliISS_Mac" class="w15 textUpper clDirSoliISS_Cat clPDDepSoliISS_Mac clDatCliSoliISS" readonly >
                    <input type="text" id="txtDescZonaSoliISS_Mac" name="txtDescZonaSoliISS_Mac" class="w55 textUpper clDirSoliISS_Cat clPDDepSoliISS_Mac clDatCliSoliISS" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroSoliISS_Mac" name="txtNumeroSoliISS_Mac" maxlength="6" class="w80 clDatCliSoliISS  textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="23"></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaSoliISS_Mac" name="txtNumViaSoliISS_Mac" class="w15 tdCent clDirSoliISS_Cat textUpper clPDDepSoliISS_Mac clDatCliSoliISS" tabindex="18" >
                    <input type="text" id="txtTipoViaSoliISS_Mac" name="txtTipoViaSoliISS_Mac" class="w15 clPDDepSoliISS_Mac clDirSoliISS_Cat clDatCliSoliISS" readonly >
                    <input type="text" id="txtDescViaSoliISS_Mac" name="txtDescViaSoliISS_Mac" class="w55 clPDDepSoliISS_Mac clDirSoliISS_Cat clDatCliSoliISS" readonly >
                </td>
            </tr>

            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirSoliISS_Mac" name="txtDirSoliISS_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirSoliISS_Mac" name="btnAceptarDirSoliISS_Mac" class="w95" tabindex="25">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
            <tr><td>
                    <input type="hidden" id="txtIdZonaSoliISS_Mac" name="txtIdZonaSoliISS_Mac" class="textUpper clPDDepSoliISS_Mac clDatCliSoliISS" >
                    <input type="hidden" id="txtIdViaSoliISS_Mac" name="txtIdViaSoliISS_Mac" class="clPDDepSoliISS_Mac clDatCliSoliISS" >
                </td></tr>
        </tbody>
    </table>
</div>
<div class="tdIzq w100">
    <table class="w100">
        <thead>      
            <tr>
                <th class="w25"></th>
                <th class="w45"></th>
                <th class="w30"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">
                    <input type="checkbox" id="chkUInidadInmoliariaSoliISS_Mac" name="chkUInidadInmoliariaSoliISS_Mac" />
                    <label for="chkUInidadInmoliariaSoliISS_Mac" class="tdIzq" >ES UNIDAD INMOBILIARIA</label>
                </td>
                <td class="tdIzq">
                    <div id="tdJPISS_Mac">
                        EXISTE JUNTA DE PROPIETARIOS
                        <input type="radio" id="rdoJuntaPropSiISS_Mac" name="rdoJuntaPropISS_Mac" />
                        <label for="rdoJuntaPropSiISS_Mac" class="tdIzq" >(*)S&Iacute;</label>&emsp;
                        <input type="radio" id="rdoJuntaPropNoISS_Mac" name="rdoJuntaPropISS_Mac" />
                        <label for="rdoJuntaPropNoISS_Mac" class="tdIzq" >(*)NO</label>&emsp;
                    </div>
                </td>
                <td class="tdDer">
                    <input type="checkbox" id="chkTipoSoliISS_Mac" name="chkTipoSoliISS_Mac"/>
                    <label for="chkTipoSoliISS_Mac" class="tdIzq" >EXISTE UN REPRESENTANTE</label>
                </td>
            </tr>                                
        </tbody>
    </table>
</div>