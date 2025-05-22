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
                    <input type="text" id="txtIdTipoDocSoliISSCT_Mac" name="txtIdTipoDocSoliISSCT_Mac" class="w25 tdCent textUpper clDocCliSoliISSCT tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocSoliISSCT_Mac" name="txtDescTipoDocSoliISSCT_Mac"  class="w65 textUpper clDocCliSoliISSCT" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliISSCT_Mac" name="txtDocSoliISSCT_Mac" class="w100 tdCent clDocCliSoliISSCT" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliISSCT_Mac" name="btnBuscarClienteSoliISSCT_Mac" tabindex="4" >BUSCAR</button></td>
            </tr>                                
            <tr class="trPersonaSoliISSCT_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliISSCT_Mac" name="txtNombresSoliISSCT_Mac" maxlength="80" class="w100 textUpper clDatCliSoliISSCT" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliISSCT_Mac">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliISSCT_Mac" name="txtApePatSoliISSCT_Mac" maxlength="20" class="w95 textUpper clDatCliSoliISSCT" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliISSCT_Mac" name="txtApeMatSoliISSCT_Mac" maxlength="20" class="w100 textUpper clDatCliSoliISSCT" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="7"></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISSCT_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliISSCT_Mac" name="txtRazSocialSoliISSCT_Mac" maxlength="80" class="w100 textUpper clDatCliSoliISSCT" onkeydown="return permiteOnkeyDown(event, 'num_car_guion_coma')" tabindex="8"></td>                
                <td></td>
            </tr>
            <tr class="trInstitucionSoliISSCT_Mac">
                <td class="tdIzq">(*)ESTABLECIMIENTO</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtEstablecimientoSoliISSCT_Mac" name="txtEstablecimientoSoliISSCT_Mac" maxlength="80" class="w100 textUpper" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>            
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliISSCT_Mac" name="txtTelCellSoliISSCT_Mac" maxlength="10" class="w95 clDatCliSoliISSCT" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliISSCT_Mac" name="txtTelFijoSoliISSCT_Mac" maxlength="10" class="w100 clDatCliSoliISSCT" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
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
                <td class="tdIzq">
                    <input type="text" id="txtIdProvinciaSoliISSCT_Mac" name="txtIdProvinciaSoliISSCT_Mac" class="w15 clDirSoliISSCT_Cat tdCent textUpper clPDSoliISSCT_Mac clDatCliSoliISSCT" tabindex="12">
                    <input type="text" id="txtDescProvinciaSoliISSCT_Mac" name="txtDescProvinciaSoliISSCT_Mac" class="w75 clDirSoliISSCT_Cat textUpper clPDSoliISSCT_Mac clDatCliSoliISSCT" readonly tabindex="13" >
                </td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq"><input type="text" list ="datalistManzanasMuniISSCT_Mac" id="txtMznSoliISSCT_Mac" name="txtMznSoliISSCT_Mac" maxlength="6" class="w80 clDirSoliISSCT_Cat textUpper clDatCliSoliISSCT" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="21"></td>
                <td colspan="2" class="tdIzq"></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoSoliISSCT_Mac" name="txtIdDistritoSoliISSCT_Mac"  class="w15 clDirSoliISSCT_Cat tdCent textUpper clPDSoliISSCT_Mac clDatCliSoliISSCT"  tabindex="14">
                    <input type="text" id="txtDescDistritoSoliISSCT_Mac" name="txtDescDistritoSoliISSCT_Mac" class="w75 clDirSoliISSCT_Cat textUpper clPDSoliISSCT_Mac clDatCliSoliISSCT" readonly tabindex="15">
                </td>

                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteSoliISSCT_Mac" name="txtLoteSoliISSCT_Mac" maxlength="10" class="w80 clDirSoliISSCT_Cat textUpper clDatCliSoliISSCT" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="22"></td>
                <td>REFERENCIA</td>                                    
                <td class="tdIzq tdTop" rowspan="2"><textarea rows="3" id="txtRefDirSoliISSCT_Mac" name="txtRefDirSoliISSCT_Mac" class="textUpper clDatCliSoliISSCT" tabindex="24"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq"><input type="text" id="txtNumZonaSoliISSCT_Mac" name="txtNumZonaSoliISSCT_Mac" class="clDirSoliISSCT_Cat w15 tdCent textUpper clPDDepSoliISSCT_Mac clDatCliSoliISSCT"  tabindex="16">
                    <input type="text" id="txtTipoZonaSoliISSCT_Mac" name="txtTipoZonaSoliISSCT_Mac" class="clDirSoliISSCT_Cat w15 textUpper clPDDepSoliISSCT_Mac clDatCliSoliISSCT" readonly >
                    <input type="text" id="txtDescZonaSoliISSCT_Mac" name="txtDescZonaSoliISSCT_Mac" class="clDirSoliISSCT_Cat w55 textUpper clPDDepSoliISSCT_Mac clDatCliSoliISSCT" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroSoliISSCT_Mac" name="txtNumeroSoliISSCT_Mac" maxlength="6" class="clDirSoliISSCT_Cat w80 clDatCliSoliISSCT textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="23"></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaSoliISSCT_Mac" name="txtNumViaSoliISSCT_Mac" class="clDirSoliISSCT_Cat w15 tdCent textUpper clPDDepSoliISSCT_Mac clDatCliSoliISSCT" tabindex="18" >
                    <input type="text" id="txtTipoViaSoliISSCT_Mac" name="txtTipoViaSoliISSCT_Mac" class="clDirSoliISSCT_Cat w15 clPDDepSoliISSCT_Mac clDatCliSoliISSCT" readonly >
                    <input type="text" id="txtDescViaSoliISSCT_Mac" name="txtDescViaSoliISSCT_Mac" class="clDirSoliISSCT_Cat w55 clPDDepSoliISSCT_Mac clDatCliSoliISSCT" readonly >
                </td>
            </tr>
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirSoliISSCT_Mac" name="txtDirSoliISSCT_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirSoliISSCT_Mac" name="btnAceptarDirSoliISSCT_Mac" class="w95" tabindex="25">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
            <tr><td>
                    <input type="hidden" id="txtIdZonaSoliISSCT_Mac" name="txtIdZonaSoliISSCT_Mac" class="textUpper clPDDepSoliISSCT_Mac clDatCliSoliISSCT" >
                    <input type="hidden" id="txtIdViaSoliISSCT_Mac" name="txtIdViaSoliISSCT_Mac" class="clPDDepSoliISSCT_Mac clDatCliSoliISSCT" >
                </td>
            </tr>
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
                    <input type="checkbox" id="chkUInidadInmoliariaSoliISSCT_Mac" name="chkUInidadInmoliariaSoliISSCT_Mac"/>
                    <label for="chkUInidadInmoliariaSoliISSCT_Mac" class="tdIzq" >ES UNIDAD INMOBILIARIA</label>
                </td>
                <td class="tdIzq">
                    <div id="tdJPISSCT_Mac">
                        EXISTE JUNTA DE PROPIETARIOS
                        <input type="radio" id="rdoJuntaPropSiISSCT_Mac" name="rdoJuntaPropISSCT_Mac" />
                        <label for="rdoJuntaPropSiISSCT_Mac" class="tdIzq" >(*)S&Iacute;</label>&emsp;
                        <input type="radio" id="rdoJuntaPropNoISSCT_Mac" name="rdoJuntaPropISSCT_Mac" />
                        <label for="rdoJuntaPropNoISSCT_Mac" class="tdIzq" >(*)NO</label>&emsp;
                    </div>
                </td>
                <td class="tdDer">
                    <input type="checkbox" id="chkTipoSoliISSCT_Mac" name="chkTipoSoliISSCT_Mac"/>
                    <label for="chkTipoSoliISSCT_Mac" class="tdIzq" >EXISTE UN REPRESENTANTE</label>
                </td>
            </tr>                                
        </tbody>
    </table>
</div>