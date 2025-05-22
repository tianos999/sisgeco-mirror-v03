<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div id="jspDatosAdicionalesGCS_Mac">
    <div class="tdIzq">
        (*)TIPO CALIDAD SOLIC.
        &nbsp;
        <input type="text" id="txtIdTipoCalidadSoliGCS_Mac" size="5" maxlength="5" class="tdCent textUpper " >
        <input type="text" id="txtDescTipoCalidadSoliGCS_Mac" size="15"  class="textUpper " readonly >
        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

        <label id="lblOtroTipoCalidadSoliGCS_Mac">(*)ESPECIFIQUE</label>
        <input type="text" id="txtOtroTipoCalidadSoliGCS_Mac" size="20" maxlength="20" class="textUpper" onkeydown="return permiteOnkeyDown(event, 'car')">
    </div>
    <br/>
    <strong>SELECCIONE CATEGOR&Iacute;A(S) DEL SUMINISTRO</strong>
    <div>        
        <table>
            <thead>
                <tr><th class="w15"/>
                    <th class="w15"/>
                    <th class="w15"/>
                    <th class="w15"/>
                    <th class="w15"/>
                    <th class="w15"/>
            </thead>
            <tbody>
                <tr>
                    <td class="tdIzq" >
                        <input type="checkbox" id="chk_cate_dom1GCS_Mac" name="chk_cate_dom1GCS_Mac" class="checkCateGCS_Mac"/>
                        <label for="chk_cate_dom1GCS_Mac"class="lbCheckRadio"> DOMESTICA I </label>
                    </td>
                    <td class="tdIzq" >
                        <input type="checkbox" id="chk_cate_dom2GCS_Mac" name="chk_cate_dom2GCS_Mac" class="checkCateGCS_Mac"/>
                        <label for="chk_cate_dom2GCS_Mac" class="lbCheckRadio">DOMESTICA II </label>
                    </td>
                    <td class="tdIzq" >
                        <input type="checkbox" id="chk_cate_comerGCS_Mac" name="chk_cate_comerGCS_Mac" class="checkCateGCS_Mac" />
                        <label for="chk_cate_comerGCS_Mac" class="lbCheckRadio"> COMERCIAL</label> 
                    </td>
                    <td class="tdIzq" >
                        <input type="checkbox" id="chk_cate_induGCS_Mac" name="chk_cate_induGCS_Mac"  class="checkCateGCS_Mac"/>
                        <label for="chk_cate_induGCS_Mac" class="lbCheckRadio"> INDUSTRIAL </label>
                    </td>
                    <td class="tdIzq" >
                        <input type="checkbox" id="chk_cate_estaGCS_Mac" name="chk_cate_estaGCS_Mac" class="checkCateGCS_Mac" />
                        <label for="chk_cate_estaGCS_Mac" class="lbCheckRadio"> ESTATAL </label>
                    </td>
                    <td class="tdIzq" >
                        <input type="checkbox" id="chk_cate_sociGCS_Mac" name="chk_cate_sociGCS_Mac"  class="checkCateGCS_Mac"/>
                        <label for="chk_cate_sociGCS_Mac" class="lbCheckRadio"> SOCIAL </label>
                    </td>
                </tr>            
            </tbody>
        </table>
    </div>
</div>
