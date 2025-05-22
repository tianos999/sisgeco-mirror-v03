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
                    <input type="text" id="txtIdTipoDocSoliRCP_FACELECT" name="txtIdTipoDocSoliRCP_FACELECT" class="w25 tdCent textUpper tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocSoliRCP_FACELECT" name="txtDescTipoDocSoliRCP_FACELECT"  class="w65 textUpper" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliRCP_FACELECT" name="txtDocSoliRCP_FACELECT" class="w100 tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="11" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliRCP_FACELECT" name="btnBuscarClienteSoliRCP_FACELECT" tabindex="4" >BUSCAR</button></td>
            </tr>                                
            <tr class="trPersonaSoliRCP_FACELECT">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliRCP_FACELECT" name="txtNombresSoliRCP_FACELECT" maxlength="80" class="w100 textUpper" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliRCP_FACELECT">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliRCP_FACELECT" name="txtApePatSoliRCP_FACELECT" maxlength="30" class="w95 textUpper" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliRCP_FACELECT" name="txtApeMatSoliRCP_FACELECT" maxlength="30" class="w100 textUpper" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="7"></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliRCP_FACELECT">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliRCP_FACELECT" name="txtRazSocialSoliRCP_FACELECT" maxlength="50" class="w100 textUpper" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>          
        </tbody>
    </table>
    <br>
    <hr>
    <p></p>
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th width="10%"></th><th width="10%"></th><th width="80%"></th></tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)DIRECCI&Oacute;N</td>
                <td colspan="2" class="tdIzq"><input type="text" id="txtDirSoliRCP_FACELECT" name="txtDirSoliRCP_FACELECT" class="w95 textUpper " onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td> 
            </tr>
            <tr>
                <td class="tdIzq">(*)UBIGEO</td>
                <td class="tdIzq w100">
                    <input type="text" id="txtIdUbigeoSoliRCP_FACELECT" name="txtIdUbigeoSoliRCP_FACELECT" class="w5" >
                    <input type="text" id="txtDescUbigeoSoliRCP_FACELECT" name="txtDescUbigeoSoliRCP_FACELECT" class="w90" readonly >
                </td>
            </tr>
        </tbody>
    </table>
</div>