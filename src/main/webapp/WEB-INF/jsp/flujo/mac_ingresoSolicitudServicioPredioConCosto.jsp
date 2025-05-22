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
                <td><input type="text" id="txtIdProvinciaPredISSCC_Mac" name="txtIdProvinciaPredISSCC_Mac" class="w15 textUpper tdCent clDirPredISSCC_Mac clDirPDISSCC_Mac clPDDepPredISSCC_Mac"  />
                    <input type="text" id="txtDescProvinciaPredISSCC_Mac" name="txtDescProvinciaPredISSCC_Mac" class="w75 textUpper clPDDepPredISSCC_Mac" readonly  /></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text" list ="datalistManzanasMuniISSCC_Mac" id="txtMznPredISSCC_Mac" name="txtMznPredISSCC_Mac"  maxlength="6" class="w80 textUpper clPDDepPredISSCC_Mac clDirPredISSCC_Mac " onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                </td>          
                <td colspan="2" class="tdIzq"><input type="checkbox" id="chkMismaProvDistPredISSCC_Mac" name="chkMismaProvDistPredISSCC_Mac" ><label for="chkMismaProvDistPredISSCC_Mac">MISMA DE SOLICITANTE</label></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td><input type="text" id="txtIdDistritoPredISSCC_Mac" name="txtIdDistritoPredISSCC_Mac"  class="w15 textUpper tdCent clDirPredISSCC_Mac clDirPDISSCC_Mac clPDDepPredISSCC_Mac"   />
                    <input type="text" id="txtDescDistritoPredISSCC_Mac" name="txtDescDistritoPredISSCC_Mac" class="w75 textUpper clDirPredISSCC_Mac clPDDepPredISSCC_Mac" readonly  /></td>
                <td class="tdIzq">LOTE</td>
                <td  class="tdIzq"><input type="text" id="txtLotePredISSCC_Mac" name="txtLotePredISSCC_Mac" maxlength="10" class="w80 textUpper clPDDepPredISSCC_Mac clDirPredISSCC_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" /></td> 
                <td> REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea rows="3" id="txtRefDirPredISSCC_Mac" name="txtRefDirPredISSCC_Mac" class="textUpper clPDDepPredISSCC_Mac "></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td><input type="text" id="txtNumZonaPredISSCC_Mac" name="txtNumZonaPredISSCC_Mac" class="w15 textUpper clPDDepPredISSCC_Mac tdCent clDirPredISSCC_Mac" />
                    <input type="text" id="txtTipoZonaPredISSCC_Mac" name="txtTipoZonaPredISSCC_Mac" class="w15 textUpper clPDDepPredISSCC_Mac" readonly />
                    <input type="text" id="txtDescZonaPredISSCC_Mac" name="txtDescZonaPredISSCC_Mac" class="w55 textUpper clPDDepPredISSCC_Mac" readonly />
                    <input type="hidden" id="txtIdZonaPredISSCC_Mac" name="txtIdZonaPredISSCC_Mac" class="textUpper clPDDepPredISSCC_Mac" />
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroPredISSCC_Mac" name="txtNumeroPredISSCC_Mac" maxlength="6" class="w80 clPDDepPredISSCC_Mac clDirPredISSCC_Mac textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td><input type="text" id="txtNumViaPredISSCC_Mac" name="txtNumViaPredISSCC_Mac" class="w15 textUpper clPDDepPredISSCC_Mac tdCent clDirPredISSCC_Mac" />
                    <input type="text" id="txtTipoViaPredISSCC_Mac" name="txtTipoViaPredISSCC_Mac" class="w15 clPDDepPredISSCC_Mac" readonly  />
                    <input type="text" id="txtDescViaPredISSCC_Mac" name="txtDescViaPredISSCC_Mac" class="w55 clPDDepPredISSCC_Mac" readonly />
                    <input type="hidden" id="txtIdViaPredISSCC_Mac" name="txtIdViaPredISSCC_Mac" class="clPDDepPredISSCC_Mac" />
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirPredISSCC_Mac" name="txtDirPredISSCC_Mac" class="w100 textUpper clPDDepPredISSCC_Mac " readonly></td>
                <td><button type="button" id="btnAceptarDirPredISSCC_Mac" name="btnAceptarDirPredISSCC_Mac" class="w95">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>            
        </tbody>
    </table>
</div>