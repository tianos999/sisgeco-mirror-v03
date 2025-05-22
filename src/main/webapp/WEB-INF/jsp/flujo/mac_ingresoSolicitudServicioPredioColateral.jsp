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
                <td><input type="text" id="txtIdProvinciaPredISSC_Mac" name="txtIdProvinciaPredISSC_Mac" class="w15 textUpper tdCent clDirPredISSC_Mac clDirPDISSC_Mac clPDDepPredISSC_Mac"  />
                    <input type="text" id="txtDescProvinciaPredISSC_Mac" name="txtDescProvinciaPredISSC_Mac" class="w75 textUpper clPDDepPredISSC_Mac" readonly  /></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text" list ="datalistManzanasMuniISSC_Mac" id="txtMznPredISSC_Mac" name="txtMznPredISSC_Mac"  maxlength="6" class="w80 textUpper clPDDepPredISSC_Mac clDirPredISSC_Mac " onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                </td>          
                <td colspan="2" class="tdIzq"><input type="checkbox" id="chkMismaProvDistPredISSC_Mac" name="chkMismaProvDistPredISSC_Mac" ><label for="chkMismaProvDistPredISSC_Mac">MISMA DE SOLICITANTE</label></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td><input type="text" id="txtIdDistritoPredISSC_Mac" name="txtIdDistritoPredISSC_Mac"  class="w15 textUpper tdCent clDirPredISSC_Mac clDirPDISSC_Mac clPDDepPredISSC_Mac"   />
                    <input type="text" id="txtDescDistritoPredISSC_Mac" name="txtDescDistritoPredISSC_Mac" class="w75 textUpper clDirPredISSC_Mac clPDDepPredISSC_Mac" readonly  /></td>
                <td class="tdIzq">LOTE</td>
                <td  class="tdIzq"><input type="text" id="txtLotePredISSC_Mac" name="txtLotePredISSC_Mac" maxlength="10" class="w80 textUpper clPDDepPredISSC_Mac clDirPredISSC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" /></td> 
                <td> REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea rows="3" id="txtRefDirPredISSC_Mac" name="txtRefDirPredISSC_Mac" class="textUpper clPDDepPredISSC_Mac "></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td><input type="text" id="txtNumZonaPredISSC_Mac" name="txtNumZonaPredISSC_Mac" class="w15 textUpper clPDDepPredISSC_Mac tdCent clDirPredISSC_Mac" />
                    <input type="text" id="txtTipoZonaPredISSC_Mac" name="txtTipoZonaPredISSC_Mac" class="w15 textUpper clPDDepPredISSC_Mac" readonly />
                    <input type="text" id="txtDescZonaPredISSC_Mac" name="txtDescZonaPredISSC_Mac" class="w55 textUpper clPDDepPredISSC_Mac" readonly />
                    <input type="hidden" id="txtIdZonaPredISSC_Mac" name="txtIdZonaPredISSC_Mac" class="textUpper clPDDepPredISSC_Mac" />
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroPredISSC_Mac" name="txtNumeroPredISSC_Mac" maxlength="6" class="w80 clPDDepPredISSC_Mac clDirPredISSC_Mac textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td><input type="text" id="txtNumViaPredISSC_Mac" name="txtNumViaPredISSC_Mac" class="w15 textUpper clPDDepPredISSC_Mac tdCent clDirPredISSC_Mac" />
                    <input type="text" id="txtTipoViaPredISSC_Mac" name="txtTipoViaPredISSC_Mac" class="w15 clPDDepPredISSC_Mac" readonly  />
                    <input type="text" id="txtDescViaPredISSC_Mac" name="txtDescViaPredISSC_Mac" class="w55 clPDDepPredISSC_Mac" readonly />
                    <input type="hidden" id="txtIdViaPredISSC_Mac" name="txtIdViaPredISSC_Mac" class="clPDDepPredISSC_Mac" />
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirPredISSC_Mac" name="txtDirPredISSC_Mac" class="w100 textUpper clPDDepPredISSC_Mac " readonly></td>
                <td><button type="button" id="btnAceptarDirPredISSC_Mac" name="btnAceptarDirPredISSC_Mac" class="w95">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>            
        </tbody>
    </table>
</div>