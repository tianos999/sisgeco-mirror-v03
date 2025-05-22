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
                    <input type="text" id="txtIdTipoDocSoli${sufijo}" name="txtIdTipoDocSoli${sufijo}" class="w25 tdCent textUpper clDocCliSoli${sufijo} tdCent" tabindex="1" >
                    <input type="text" id="txtDescTipoDocSoli${sufijo}" name="txtDescTipoDocSoli${sufijo}"  class="w65 textUpper clDocCliSoli${sufijo}" readonly tabindex="2">
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoli${sufijo}" name="txtDocSoli${sufijo}" class="w100 tdCent clDocCliSoli${sufijo}" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoli${sufijo}" name="btnBuscarClienteSoli${sufijo}" tabindex="4" >BUSCAR</button></td>
            </tr>                                
            <tr class="trPersonaSoli${sufijo}">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoli${sufijo}" name="txtNombresSoli${sufijo}" maxlength="80" class="w100 textUpper clDatCliSoli${sufijo} clCliSoli${sufijo}" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="5"></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoli${sufijo}">                
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoli${sufijo}" name="txtApePatSoli${sufijo}" maxlength="30" class="w95 textUpper clDatCliSoli${sufijo} clCliSoli${sufijo}" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="6"></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoli${sufijo}" name="txtApeMatSoli${sufijo}" maxlength="30" class="w100 textUpper clDatCliSoli${sufijo} clCliSoli${sufijo}" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="7"></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoli${sufijo}">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoli${sufijo}" name="txtRazSocialSoli${sufijo}" maxlength="50" class="w100 textUpper clDatCliSoli${sufijo} clCliSoli${sufijo}" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>
            <tr class="trInstitucionSoli${sufijo}">
                <td class="tdIzq">(*)ESTABLECIMIENTO</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtEstablecimientoSoli${sufijo}" name="txtEstablecimientoSoli${sufijo}" maxlength="50" class="w100 textUpper clCliSoli${sufijo}" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="8"></td>                
                <td></td>
            </tr>            
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoli${sufijo}" name="txtTelCellSoli${sufijo}" maxlength="10" class="w95 clDatCliSoli${sufijo}" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoli${sufijo}" name="txtTelFijoSoli${sufijo}" maxlength="10" class="w100 clDatCliSoli${sufijo}" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
            </tr>
            <tr>
                <td class="tdIzq">EMAIL</td>
                <td class="tdIzq"><input type="text" id="txtEmailSol${sufijo}" name="txtEmailSol${sufijo}" maxlength="100" class="w95 clDatCliSoli${sufijo}" tabindex="12" /></td>
                <td colspan="2" class="tdIzq"><label id="lblMsjeEmailSol${sufijo}" class="lbFracaso"></label></td>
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
                    <input type="text" id="txtIdProvinciaSoli${sufijo}" name="txtIdProvinciaSoli${sufijo}" class="w15 tdCent textUpper clDirSoli${sufijo} clPDSoli${sufijo} clDatCliSoli${sufijo}" tabindex="12">
                    <input type="text" id="txtDescProvinciaSoli${sufijo}" name="txtDescProvinciaSoli${sufijo}" class="w75 textUpper clPDSoli${sufijo} clDatCliSoli${sufijo}" readonly tabindex="13" >
                </td>

                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text"  id="txtMznSoli${sufijo}" list ="datalistManzanasMuni${sufijo}" name="txtMznSoli${sufijo}" class="w70 clDirSoli${sufijo} textUpper clDatCliSoli${sufijo}"  tabindex="21">
                </td>
                <td colspan="2" class="tdIzq"></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoSoli${sufijo}" name="txtIdDistritoSoli${sufijo}"  class="w15 tdCent clDirSoli${sufijo} textUpper clPDSoli${sufijo} clDatCliSoli${sufijo}"  tabindex="14">
                    <input type="text" id="txtDescDistritoSoli${sufijo}" name="txtDescDistritoSoli${sufijo}" class="w75 textUpper clPDSoli${sufijo} clDatCliSoli${sufijo}" readonly tabindex="15">
                </td>

                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteSoli${sufijo}" name="txtLoteSoli${sufijo}" maxlength="6" class="w80 clDirSoli${sufijo} textUpper clDatCliSoli${sufijo}" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="22"></td>
                <td>REFERENCIA</td>                                    
                <td class="tdIzq tdTop" rowspan="2"><textarea rows="3" id="txtRefDirSoli${sufijo}" name="txtRefDirSoli${sufijo}" class="textUpper clDatCliSoli${sufijo}" tabindex="24"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq">
                    <input type="text" id="txtNumZonaSoli${sufijo}" name="txtNumZonaSoli${sufijo}" class="w15 tdCent textUpper clDirSoli${sufijo} clPDDepSoli${sufijo} clDatCliSoli${sufijo}"  tabindex="16">
                    <input type="text" id="txtTipoZonaSoli${sufijo}" name="txtTipoZonaSoli${sufijo}" class="w15 textUpper clDirSoli${sufijo} clPDDepSoli${sufijo} clDatCliSoli${sufijo}" readonly >
                    <input type="text" id="txtDescZonaSoli${sufijo}" name="txtDescZonaSoli${sufijo}" class="w55 textUpper clDirSoli${sufijo} clPDDepSoli${sufijo} clDatCliSoli${sufijo}" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroSoli${sufijo}" name="txtNumeroSoli${sufijo}" maxlength="6" class="w80 clDatCliSoli${sufijo}  textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="23"></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaSoli${sufijo}" name="txtNumViaSoli${sufijo}" class="w15 tdCent clDirSoli${sufijo} textUpper clPDDepSoli${sufijo} clDatCliSoli${sufijo}" tabindex="18" >
                    <input type="text" id="txtTipoViaSoli${sufijo}" name="txtTipoViaSoli${sufijo}" class="w15 clPDDepSoli${sufijo} clDirSoli${sufijo} clDatCliSoli${sufijo}" readonly >
                    <input type="text" id="txtDescViaSoli${sufijo}" name="txtDescViaSoli${sufijo}" class="w55 clPDDepSoli${sufijo} clDirSoli${sufijo} clDatCliSoli${sufijo}" readonly >
                </td>
            </tr>

            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirSoli${sufijo}" name="txtDirSoli${sufijo}" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirSoli${sufijo}" name="btnAceptarDirSoli${sufijo}" class="w95" tabindex="25">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
            <tr><td>
                    <input type="hidden" id="txtIdZonaSoli${sufijo}" name="txtIdZonaSoli${sufijo}" class="textUpper clPDDepSoli${sufijo} clDatCliSoli${sufijo}" >
                    <input type="hidden" id="txtIdViaSoli${sufijo}" name="txtIdViaSoli${sufijo}" class="clPDDepSoli${sufijo} clDatCliSoli${sufijo}" >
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
                    <input type="checkbox" id="chkTipoSoli${sufijo}" name="chkTipoSoli${sufijo}"/>
                    <label for="chkTipoSoli${sufijo}" class="tdIzq" >EXISTE UN REPRESENTANTE</label>
                </td>
            </tr>                                
        </tbody>
    </table>
</div>