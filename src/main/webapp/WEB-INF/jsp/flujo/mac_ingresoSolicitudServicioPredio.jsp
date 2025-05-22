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
                <td><input type="text" id="txtIdProvinciaPredISS_Mac" name="txtIdProvinciaPredISS_Mac" class="w15 textUpper tdCent clDirPredISS_Cat" value="<c:out value="${idProvincia}"></c:out>" disabled />
                    <input type="text" id="txtDescProvinciaPredISS_Mac" name="txtDescProvinciaPredISS_Mac" class="w75 textUpper" readonly value="<c:out value="${provincia}"></c:out>" /></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text" list ="datalistManzanasMuniISS_Mac" id="txtMznPredISS_Mac" name="txtMznPredISS_Mac"  maxlength="6" class="w80 textUpper clPDDepPredISS_Mac clDirPredISS_Cat " onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                </td>          
                <td colspan="2" class="tdIzq"><input type="checkbox" id="chkMismaProvDistPredISS_Mac" name="chkMismaProvDistPredISS_Mac" disabled><label for="chkMismaProvDistPredISS_Mac">MISMA DE SOLICITANTE</label></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td><input type="text" id="txtIdDistritoPredISS_Mac" name="txtIdDistritoPredISS_Mac"  class="w15 textUpper tdCent clDirPredISS_Catt" value="<c:out value="${idDistrito}"></c:out>" disabled />
                    <input type="text" id="txtDescDistritoPredISS_Mac" name="txtDescDistritoPredISS_Mac" class="w75 textUpper clDirPredISS_Cat" readonly value="<c:out value="${distrito}"></c:out>" /></td>
                <td class="tdIzq">LOTE</td>
                <td  class="tdIzq"><input type="text" id="txtLotePredISS_Mac" name="txtLotePredISS_Mac" maxlength="6" class="w80 textUpper clPDDepPredISS_Mac clDirPredISS_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" /></td> 
                <td> REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea rows="3" id="txtRefDirPredISS_Mac" name="txtRefDirPredISS_Mac" class="textUpper clPDDepPredISS_Mac "></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td><input type="text" id="txtNumZonaPredISS_Mac" name="txtNumZonaPredISS_Mac" class="w15 textUpper clPDDepPredISS_Mac tdCent clDirPredISS_Cat" />
                    <input type="text" id="txtTipoZonaPredISS_Mac" name="txtTipoZonaPredISS_Mac" class="w15 textUpper clPDDepPredISS_Mac" readonly />
                    <input type="text" id="txtDescZonaPredISS_Mac" name="txtDescZonaPredISS_Mac" class="w55 textUpper clPDDepPredISS_Mac" readonly />
                    <input type="hidden" id="txtIdZonaPredISS_Mac" name="txtIdZonaPredISS_Mac" class="textUpper clPDDepPredISS_Mac" />
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroPredISS_Mac" name="txtNumeroPredISS_Mac" maxlength="6" class="w80 clPDDepPredISS_Mac clDirPredISS_Cat textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td><input type="text" id="txtNumViaPredISS_Mac" name="txtNumViaPredISS_Mac" class="w15 textUpper clPDDepPredISS_Mac tdCent clDirPredISS_Cat" />
                    <input type="text" id="txtTipoViaPredISS_Mac" name="txtTipoViaPredISS_Mac" class="w15 clPDDepPredISS_Mac" readonly  />
                    <input type="text" id="txtDescViaPredISS_Mac" name="txtDescViaPredISS_Mac" class="w55 clPDDepPredISS_Mac" readonly />
                    <input type="hidden" id="txtIdViaPredISS_Mac" name="txtIdViaPredISS_Mac" class="clPDDepPredISS_Mac" />
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirPredISS_Mac" name="txtDirPredISS_Mac" class="w100 textUpper clPDDepPredISS_Mac " readonly></td>
                <td><button type="button" id="btnAceptarDirPredISS_Mac" name="btnAceptarDirPredISS_Mac" class="w95">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>            
            <tr>                
                <td colspan="6">                    
                    CARACTERI&Iacute;STICAS
                    <hr/>
                    <br/>
                    (*)TIPO DE USO&nbsp;&nbsp;&nbsp;
                    <input type="text" id="txtIdCategoriaISS_Mac" name="txtCategoriaISS_Mac" size="5" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                    <input type="text" id="txtDescCategoriaISS_Mac" name="txtDescCategoriaISS_Mac" size="20" readonly class="rstUniUsoRF_Cat"/>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    (*)TIPO DE EDIFICACI&Oacute;N&nbsp;&nbsp;
                    <input type="text" id="txtIdEdificacionISS_Mac" name="txtIdEdificacionISS_Mac" size="5" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                    <input type="text" id="txtDescEdificacionISS_Mac" name="txtDescEdificacionISS_Mac" size="25" readonly class="rstUniUsoRF_Cat"/>
                    <p/>
                    <label class="tdMid">TIPO DE PREDIO:</label> 
                    <input class="tdMid" type="radio" id="rdoPredioInformalISS_Mac" name="rdoPredioISS_Mac" />
                    <label for="rdoPredioInformalISS_Mac" class="tdMid tdIzq" >(*)INFORMAL</label>&emsp;
                    <input class="tdMid" type="radio" id="rdoPredioFormalISS_Mac" name="rdoPredioISS_Mac" />
                    <label for="rdoPredioFormalISS_Mac" class="tdMid tdIzq" >(*)FORMAL</label>
                    &emsp;&emsp;
                    <label class="tdMid" id="lblPredioFormalISS_Mac">¿INSCRITO EN REGISTROS P&Uacute;BLICOS?</label>
                    &emsp;
                    <input class="tdMid" type="radio" id="rdoPredioFormalSiRPISS_Mac" name="rdoPredioFISS_Mac" />                    
                    <label class="tdMid tdIzq" id="lblPredioFormalSiRPISS_Mac" for="rdoPredioFormalSiRPISS_Mac">S&Iacute;</label>
                    &emsp;
                    <input class="tdMid" type="radio" id="rdoPredioFormalNoRPISS_Mac" name="rdoPredioFISS_Mac" />
                    <label class="tdMid tdIzq" id="lblPredioFormalNoRPISS_Mac" for="rdoPredioFormalNoRPISS_Mac">NO</label>
                </td>
            </tr>
            <tr>
                <td colspan="6">
                    <input class="tdMid" type="checkbox" id="rdoGranConsumoISS_Mac" name="rdoGranConsumoISS_Mac" />
                    <label class="tdMid tdIzq" for="rdoGranConsumoISS_Mac" >POSEE UNIDAD DE USO DE GRAN CONSUMO</label>&emsp;
                    <input type="checkbox" id="rdoPropiedadHorizontalISS_Mac" name="rdoPropiedadHorizontalISS_Mac" />
                    <label class="tdMid tdIzq" for="rdoPropiedadHorizontalISS_Mac" >PROPIEDAD HORIZONTAL</label>&emsp;
                </td>
            </tr>
        </tbody>
    </table>
</div>