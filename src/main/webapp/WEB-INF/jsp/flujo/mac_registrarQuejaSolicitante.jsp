<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<div class="tdCent">
    <table cellspacing="3">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocSoliRQ_Mac" name="txtIdTipoDocSoliRQ_Mac" class="w25 tdCent textUpper clDocCliSoliISS_RQ_Mac tdCent clSolicitanteDocumentosRQ_Mac" >
                    <input type="text" id="txtDescTipoDocSoliRQ_Mac" name="txtDescTipoDocSoliRQ_Mac"  class="w65 textUpper clDocCliSoliISS_RQ_Mac clSolicitanteDocumentosRQ_Mac" readonly >
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliRQ_Mac" name="txtDocSoliRQ_Mac" class="w100 tdCent clDocCliSoliISS_RQ_Mac clSolicitanteDocumentosRQ_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15"  ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliRQ_Mac" name="btnBuscarClienteSoliRQ_Mac" ><label id="etiButtonBuscar">BUSCAR</label></button></td>
            </tr>
            <tr class="trPersonaSoliRQ_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliRQ_Mac" name="txtNombresSoliRQ_Mac" maxlength="50" class="w100 textUpper clDatCliSoliISS_RQ_Mac clDatCliSoliSinTelEmaISS_RQ_Mac clSolicitanteRQ_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliRQ_Mac">
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliRQ_Mac" name="txtApePatSoliRQ_Mac" maxlength="20" class="w95 textUpper clDatCliSoliISS_RQ_Mac clDatCliSoliSinTelEmaISS_RQ_Mac clSolicitanteRQ_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliRQ_Mac" name="txtApeMatSoliRQ_Mac" maxlength="20" class="w100 textUpper clDatCliSoliISS_RQ_Mac clDatCliSoliSinTelEmaISS_RQ_Mac clSolicitanteRQ_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliRQ_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliRQ_Mac" name="txtRazSocialSoliRQ_Mac" maxlength="50" class="w100 textUpper clDatCliSoliISS_RQ_Mac clDatCliSoliSinTelEmaISS_RQ_Mac clSolicitanteRQ_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" ></td>
                <td></td>
            </tr>
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliRQ_Mac" name="txtTelCellSoliRQ_Mac" maxlength="10" class="w95 clDatCliSoliISS_RQ_Mac clDatCliRQ_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"  ></td>
                <!--
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliRQ_Mac" name="txtTelFijoSoliRQ_Mac" maxlength="10" class="w100 clDatCliSoliISS_RQ_Mac clSolicitanteRQ_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" ></td>
                -->
                <td class="tdIzq">E-MAIL</td>                
                <td class="tdIzq"><input type="text" id="txtEmailRQ_Mac" name="txtEmailRQ_Mac" size="49" maxlength="100" class="w95 clDatCliSoliISS_RQ_Mac clDatCliRQ_Mac "></td>
                <td class="tdIzq" colspan="2"><label id="lblMsjeEmailRQ_Mac" class="lbFracaso"></label></td>
            </tr>                        
            <tr hidden="true">
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliRQ_Mac" name="txtTelFijoSoliRQ_Mac" maxlength="10" class="w100 clDatCliSoliISS_RQ_Mac  clDatSolTelEmaRQ_Mac clDatCliRQ_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" ></td>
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
                    <input type="text" id="txtIdProvinciaRQ_Mac" name="txtIdProvinciaRQ_Mac" class="w15 tdCent textUpper clDirRQ_Mac clPDRQ_Mac clDatCliRQ_Mac" tabindex="12">
                    <input type="text" id="txtDescProvinciaRQ_Mac" name="txtDescProvinciaRQ_Mac" class="w75 textUpper clPDRQ_Mac clDatCliRQ_Mac" readonly tabindex="13" >
                </td>

                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq">
                    <input type="text"  id="txtMznRQ_Mac" list ="datalistManzanasMuniRQ_Mac" name="txtMznRQ_Mac" class="w80 clDirRQ_Mac textUpper clDatCliRQ_Mac"  tabindex="21">
                </td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoRQ_Mac" name="txtIdDistritoRQ_Mac"  class="w15 tdCent clDirRQ_Mac textUpper clPDRQ_Mac clDatCliRQ_Mac"  tabindex="14">
                    <input type="text" id="txtDescDistritoRQ_Mac" name="txtDescDistritoRQ_Mac" class="w75 textUpper clPDRQ_Mac clDatCliRQ_Mac" readonly tabindex="15">
                </td>

                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteRQ_Mac" name="txtLoteRQ_Mac" maxlength="10" class="w80 clDirRQ_Mac textUpper clDatCliRQ_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="22"></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq">
                    <input type="text" id="txtNumZonaRQ_Mac" name="txtNumZonaRQ_Mac" class="w15 tdCent textUpper clDirRQ_Mac clPDDepRQ_Mac clDatCliRQ_Mac"  tabindex="16">
                    <input type="text" id="txtTipoZonaRQ_Mac" name="txtTipoZonaRQ_Mac" class="w15 textUpper clDirRQ_Mac clPDDepRQ_Mac clDatCliRQ_Mac" readonly >
                    <input type="text" id="txtDescZonaRQ_Mac" name="txtDescZonaRQ_Mac" class="w55 textUpper clDirRQ_Mac clPDDepRQ_Mac clDatCliRQ_Mac" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroRQ_Mac" name="txtNumeroRQ_Mac" maxlength="6" class="w80 clDatCliRQ_Mac clDirRQ_Mac textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="23"></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaRQ_Mac" name="txtNumViaRQ_Mac" class="w15 tdCent clDirRQ_Mac textUpper clPDDepRQ_Mac clDatCliRQ_Mac" tabindex="18" >
                    <input type="text" id="txtTipoViaRQ_Mac" name="txtTipoViaRQ_Mac" class="w15 clPDDepRQ_Mac clDirRQ_Mac clDatCliRQ_Mac" readonly >
                    <input type="text" id="txtDescViaRQ_Mac" name="txtDescViaRQ_Mac" class="w55 clPDDepRQ_Mac clDirRQ_Mac clDatCliRQ_Mac" readonly >
                </td>
            </tr>

            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirRQ_Mac" name="txtDirRQ_Mac" class="w100 textUpper clDatCliRQ_Mac" readonly></td> 
                <td><button type="button" id="btnAceptarDirRQ_Mac" name="btnAceptarDirRQ_Mac" class="w95" tabindex="25">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
            <tr><td>
                    <input type="hidden" id="txtIdZonaRQ_Mac" name="txtIdZonaRQ_Mac" class="textUpper clPDDepRQ_Mac clDatCliRQ_Mac" >
                    <input type="hidden" id="txtIdViaRQ_Mac" name="txtIdViaRQ_Mac" class="clPDDepRQ_Mac clDatCliRQ_Mac" >
                </td></tr>
        </tbody>
    </table>
    <datalist id="datalistManzanasMuniRQ_Mac" >
        
    </datalist>
</div>
<script type="text/javascript">
      
</script>
