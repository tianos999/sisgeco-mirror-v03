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
                    <input type="text" id="txtIdTipoDocSoliISSF_Mac" name="txtIdTipoDocSoliISSF_Mac" class="w25 tdCent textUpper clDocCliSoliISSF_Mac tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocSoliISSF_Mac" name="txtDescTipoDocSoliISSF_Mac"  class="w65 textUpper clDocCliSoliISSF_Mac" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliISSF_Mac" name="txtDocSoliISSF_Mac" class="w100 tdCent clDocCliSoliISSF_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliISSF_Mac" name="btnBuscarClienteSoliISSF_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>                                
            <tr class="trPersonaSoliISSF_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliISSF_Mac" name="txtNombresSoliISSF_Mac" maxlength="80" class="w100 textUpper clDatCliSoliISSF_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliISSF_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliISSF_Mac" name="txtApePatSoliISSF_Mac" maxlength="30" class="w95 textUpper clDatCliSoliISSF_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliISSF_Mac" name="txtApeMatSoliISSF_Mac" maxlength="30" class="w100 textUpper clDatCliSoliISSF_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="7"></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISSF_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliISSF_Mac" name="txtRazSocialSoliISSF_Mac" maxlength="80" class="w100 textUpper clDatCliSoliISSF_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISSF_Mac">
                <td class="tdIzq">(*)ESTABLECIMIENTO</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtEstablecimientoSoliISSF_Mac" name="txtEstablecimientoSoliISSF_Mac" maxlength="80" class="w100 textUpper" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>
            <tr>
                <td class="tdIzq">TEL. CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliISSF_Mac" name="txtTelCellSoliISSF_Mac" maxlength="10" class="w95 clDatCliSoliISSF_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL. FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliISSF_Mac" name="txtTelFijoSoliISSF_Mac" maxlength="10" class="w100 clDatCliSoliISSF_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailSolISSF_Mac" name="txtEmailSolISSF_Mac" maxlength="100" class="w95 clDatCliSoliISSF_Mac" tabindex="12" /></td>
                <td colspan="2" class="tdIzq"><label id="lblMsjeEmailSolISSF_Mac" class="lbFracaso"></label></td>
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
                    <input type="text" id="txtIdProvinciaSoliISSF_Mac" name="txtIdProvinciaSoliISSF_Mac" class="w15 tdCent textUpper clDirSoliISSF_Mac clPDSoliISSF_Mac clDatCliSoliISSF_Mac" tabindex="12">
                    <input type="text" id="txtDescProvinciaSoliISSF_Mac" name="txtDescProvinciaSoliISSF_Mac" class="w75 textUpper clPDSoliISSF_Mac clDatCliSoliISSF_Mac" readonly tabindex="13" >
                </td>

                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text"  id="txtMznSoliISSF_Mac" list ="datalistManzanasMuniISSF_Mac" name="txtMznSoliISSF_Mac" class="w70 clDirSoliISSF_Mac textUpper clDatCliSoliISSF_Mac"  tabindex="21">
                </td>
                <td colspan="2" class="tdIzq"><input type="checkbox" id="chkMismaProvDistSoliISSF_Mac" name="chkMismaProvDistSoliISSF_Mac" class="clDatCliSoliISSF_Mac" ><label for="chkMismaProvDistSoliISSF_Mac">MISMA QUE SOLICITUD</label></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoSoliISSF_Mac" name="txtIdDistritoSoliISSF_Mac"  class="w15 tdCent clDirSoliISSF_Mac textUpper clPDSoliISSF_Mac clDatCliSoliISSF_Mac"  tabindex="14">
                    <input type="text" id="txtDescDistritoSoliISSF_Mac" name="txtDescDistritoSoliISSF_Mac" class="w75 textUpper clPDSoliISSF_Mac clDatCliSoliISSF_Mac" readonly tabindex="15">
                </td>

                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteSoliISSF_Mac" name="txtLoteSoliISSF_Mac" maxlength="10" class="w80 clDirSoliISSF_Mac textUpper clDatCliSoliISSF_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="22"></td>
                <td>REFERENCIA</td>                                    
                <td class="tdIzq tdTop" rowspan="2"><textarea rows="3" id="txtRefDirSoliISSF_Mac" name="txtRefDirSoliISSF_Mac" class="textUpper clDatCliSoliISSF_Mac" tabindex="24"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq">
                    <input type="text" id="txtNumZonaSoliISSF_Mac" name="txtNumZonaSoliISSF_Mac" class="w15 tdCent textUpper clDirSoliISSF_Mac clPDDepSoliISSF_Mac clDatCliSoliISSF_Mac"  tabindex="16">
                    <input type="text" id="txtTipoZonaSoliISSF_Mac" name="txtTipoZonaSoliISSF_Mac" class="w15 textUpper clDirSoliISSF_Mac clPDDepSoliISSF_Mac clDatCliSoliISSF_Mac" readonly >
                    <input type="text" id="txtDescZonaSoliISSF_Mac" name="txtDescZonaSoliISSF_Mac" class="w55 textUpper clDirSoliISSF_Mac clPDDepSoliISSF_Mac clDatCliSoliISSF_Mac" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroSoliISSF_Mac" name="txtNumeroSoliISSF_Mac" maxlength="6" class="w80 clDatCliSoliISSF_Mac  textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="23"></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaSoliISSF_Mac" name="txtNumViaSoliISSF_Mac" class="w15 tdCent clDirSoliISSF_Mac textUpper clPDDepSoliISSF_Mac clDatCliSoliISSF_Mac" tabindex="18" >
                    <input type="text" id="txtTipoViaSoliISSF_Mac" name="txtTipoViaSoliISSF_Mac" class="w15 clPDDepSoliISSF_Mac clDirSoliISSF_Mac clDatCliSoliISSF_Mac" readonly >
                    <input type="text" id="txtDescViaSoliISSF_Mac" name="txtDescViaSoliISSF_Mac" class="w55 clPDDepSoliISSF_Mac clDirSoliISSF_Mac clDatCliSoliISSF_Mac" readonly >
                </td>
            </tr>

            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirSoliISSF_Mac" name="txtDirSoliISSF_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirSoliISSF_Mac" name="btnAceptarDirSoliISSF_Mac" class="w95" tabindex="25">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
            <tr><td>
                    <input type="hidden" id="txtIdZonaSoliISSF_Mac" name="txtIdZonaSoliISSF_Mac" class="textUpper clPDDepSoliISSF_Mac clDatCliSoliISSF_Mac" >
                    <input type="hidden" id="txtIdViaSoliISSF_Mac" name="txtIdViaSoliISSF_Mac" class="clPDDepSoliISSF_Mac clDatCliSoliISSF_Mac" >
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
                    <input type="checkbox" id="chkUInidadInmoliariaSoliISSF_Mac" name="chkUInidadInmoliariaSoliISSF_Mac" />
                    <label for="chkUInidadInmoliariaSoliISSF_Mac" class="tdIzq" >ES UNIDAD INMOBILIARIA</label>
                </td>
                <td class="tdIzq">
                    <div id="tdJPISSF_Mac">
                        EXISTE JUNTA DE PROPIETARIOS
                        <input type="radio" id="rdoJuntaPropSiISSF_Mac" name="rdoJuntaPropISSF_Mac" />
                        <label for="rdoJuntaPropSiISSF_Mac" class="tdIzq" >(*)S&Iacute;</label>&emsp;
                        <input type="radio" id="rdoJuntaPropNoISSF_Mac" name="rdoJuntaPropISSF_Mac" />
                        <label for="rdoJuntaPropNoISSF_Mac" class="tdIzq" >(*)NO</label>&emsp;
                    </div>
                </td>
                <td class="tdDer">
                    <input type="checkbox" id="chkTipoSoliISSF_Mac" name="chkTipoSoliISSF_Mac"/>
                    <label for="chkTipoSoliISSF_Mac" class="tdIzq" >EXISTE UN REPRESENTANTE</label>
                </td>
            </tr>                                
        </tbody>
    </table>
</div>