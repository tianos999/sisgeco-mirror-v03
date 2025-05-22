<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="w100">    
    <table class="w100" colspan="5">
        <thead>
            <tr><th width="10%"></th><th width="35%"></th><th width="10%"></th><th width="10%"></th><th width="15%"></th><th width="20%"></th></tr>
        </thead>
        <tbody>            
            <tr>
                <td class="tdIzq">(*)PROVINCIA</td>
                <td><input type="text" id="txtIdProvinciaPredISSSC_Mac" name="txtIdProvinciaPredISSSC_Mac" class="w15 textUpper tdCent clDirPredISSSC_Mac clDirPDISSSC_Mac clPDDepPredISSSC_Mac"  />
                    <input type="text" id="txtDescProvinciaPredISSSC_Mac" name="txtDescProvinciaPredISSSC_Mac" class="w75 textUpper clPDDepPredISSSC_Mac" readonly  /></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text" list ="datalistManzanasMuniISSSC_Mac" id="txtMznPredISSSC_Mac" name="txtMznPredISSSC_Mac"  maxlength="6" class="w80 textUpper clPDDepPredISSSC_Mac clDirPredISSSC_Mac " onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                </td>          
                <td colspan="2" class="tdIzq"><input type="checkbox" id="chkMismaProvDistPredISSSC_Mac" name="chkMismaProvDistPredISSSC_Mac" ><label for="chkMismaProvDistPredISSSC_Mac">MISMA DE SOLICITANTE</label></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td><input type="text" id="txtIdDistritoPredISSSC_Mac" name="txtIdDistritoPredISSSC_Mac"  class="w15 textUpper tdCent clDirPredISSSC_Mac clDirPDISSSC_Mac clPDDepPredISSSC_Mac"   />
                    <input type="text" id="txtDescDistritoPredISSSC_Mac" name="txtDescDistritoPredISSSC_Mac" class="w75 textUpper clDirPredISSSC_Mac clPDDepPredISSSC_Mac" readonly  /></td>
                <td class="tdIzq">LOTE</td>
                <td  class="tdIzq"><input type="text" id="txtLotePredISSSC_Mac" name="txtLotePredISSSC_Mac" maxlength="10" class="w80 textUpper clPDDepPredISSSC_Mac clDirPredISSSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" /></td> 
                <td> REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea rows="3" id="txtRefDirPredISSSC_Mac" name="txtRefDirPredISSSC_Mac" class="textUpper clPDDepPredISSSC_Mac "></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td><input type="text" id="txtNumZonaPredISSSC_Mac" name="txtNumZonaPredISSSC_Mac" class="w15 textUpper clPDDepPredISSSC_Mac tdCent clDirPredISSSC_Mac" />
                    <input type="text" id="txtTipoZonaPredISSSC_Mac" name="txtTipoZonaPredISSSC_Mac" class="w15 textUpper clPDDepPredISSSC_Mac" readonly />
                    <input type="text" id="txtDescZonaPredISSSC_Mac" name="txtDescZonaPredISSSC_Mac" class="w55 textUpper clPDDepPredISSSC_Mac" readonly />
                    <input type="hidden" id="txtIdZonaPredISSSC_Mac" name="txtIdZonaPredISSSC_Mac" class="textUpper clPDDepPredISSSC_Mac" />
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroPredISSSC_Mac" name="txtNumeroPredISSSC_Mac" maxlength="6" class="w80 clPDDepPredISSSC_Mac clDirPredISSSC_Mac textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td><input type="text" id="txtNumViaPredISSSC_Mac" name="txtNumViaPredISSSC_Mac" class="w15 textUpper clPDDepPredISSSC_Mac tdCent clDirPredISSSC_Mac" />
                    <input type="text" id="txtTipoViaPredISSSC_Mac" name="txtTipoViaPredISSSC_Mac" class="w15 clPDDepPredISSSC_Mac" readonly  />
                    <input type="text" id="txtDescViaPredISSSC_Mac" name="txtDescViaPredISSSC_Mac" class="w55 clPDDepPredISSSC_Mac" readonly />
                    <input type="hidden" id="txtIdViaPredISSSC_Mac" name="txtIdViaPredISSSC_Mac" class="clPDDepPredISSSC_Mac" />
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirPredISSSC_Mac" name="txtDirPredISSSC_Mac" class="w100 textUpper clPDDepPredISSSC_Mac " readonly></td>
                <td><button type="button" id="btnAceptarDirPredISSSC_Mac" name="btnAceptarDirPredISSSC_Mac" class="w95">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>            
        </tbody>
    </table>
</div>