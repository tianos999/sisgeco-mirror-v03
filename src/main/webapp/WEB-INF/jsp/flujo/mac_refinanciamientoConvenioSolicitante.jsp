<%-- 
    Document   : mac_refinanciamientoConvenioSolicitante
    Created on : 11/01/2017, 09:00:33 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<div class="tdCent">
    <table cellspacing="5">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocSoliRCS_Mac" name="txtIdTipoDocSoliRCS_Mac" class="w25 tdCent textUpper clDocCliSoliISS_RCS_Mac tdCent" >
                    <input type="text" id="txtDescTipoDocSoliRCS_Mac" name="txtDescTipoDocSoliRCS_Mac"  class="w65 textUpper clDocCliSoliISS_RCS_Mac" readonly >
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliRCS_Mac" name="txtDocSoliRCS_Mac" class="w100 tdCent clDocCliSoliISS_RCS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15"  ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliRCS_Mac" name="btnBuscarClienteSoliRCS_Mac" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaSoliRCS_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliRCS_Mac" name="txtNombresSoliRCS_Mac" maxlength="50" class="w100 textUpper clDatCliSoliISS_RCS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliRCS_Mac">
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliRCS_Mac" name="txtApePatSoliRCS_Mac" maxlength="20" class="w95 textUpper clDatCliSoliISS_RCS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliRCS_Mac" name="txtApeMatSoliRCS_Mac" maxlength="20" class="w95 textUpper clDatCliSoliISS_RCS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliRCS_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliRCS_Mac" name="txtRazSocialSoliRCS_Mac" maxlength="50" class="w100 textUpper clDatCliSoliISS_RCS_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" ></td>
                <td></td>
            </tr>
            <tr>
                <td class="tdIzq">TEL. CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliRCS_Mac" name="txtTelCellSoliRCS_Mac" maxlength="10" class="w95 clDatCliSoliISS_RCS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"  ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliRCS_Mac" name="txtTelFijoSoliRCS_Mac" maxlength="10" class="w100 clDatCliSoliISS_RCS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" ></td>
            </tr>
            <tr class="trParaDecJur01_RCS_Mac">
                <td class="tdIzq">(*)TIPO FILIACI&Oacute;N</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoFiliacionSoliRCS_Mac" name="txtIdTipoFiliacionSoliRCS_Mac" class="w25 tdCent textUpper clParaDecJur01_RCS_Mac" >
                    <input type="text" id="txtDescTipoFiliacionSoliRCS_Mac" name="txtDescTipoFiliacionSoliRCS_Mac"  class="w65 textUpper " readonly >
                </td>
                <td class="tdIzq tdEspecifique_RCS_Mac">(*)ESPECIFIQUE</td>
                <td class="tdIzq tdEspecifique_RCS_Mac">
                    <input type="text" id="txtOtroTipoFiliacionSoliRCS_Mac" name="txtOtroTipoFiliacionSoliRCS_Mac" maxlength="20" class="w100 tdCent textUpper clParaDecJur01_RCS_Mac" onkeydown="return permiteOnkeyDown(event, 'car')">
                </td>
            </tr>
            <tr class="trParaDecJur01_RCS_Mac">
                <td class="tdIzq">(*)MOTIVO</td>
                <td class="tdIzq" colspan="4">
                    <textarea  id="txtMotivoRCS_Mac" name="txtMotivoRCS_Mac"  rows="2" cols="50" maxlength ="100" class="textUpper clParaDecJur01_RCS_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car');" tabindex="17" ></textarea>
                </td>
            </tr>
        </tbody>
    </table>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        $("#btnBuscarClienteSoliRCS_Mac").button();
        estilizaBoton("#btnBuscarClienteSoliRCS_Mac", BTN.BUSCAR);
        var listaTipoDoc = JSON.parse('${listaTipoDocSolicitante}');

        cargaDatosCliente($.grep(listaTipoDoc, function(tipoDoc){
            return tipoDoc.id !== TIPO_DOCUMENTO.RUC;
        }), "#txtIdTipoDocSoliRCS_Mac", "#txtDescTipoDocSoliRCS_Mac", "#txtDocSoliRCS_Mac", "#btnBuscarClienteSoliRCS_Mac", "#mensajeRCS_Mac", ".clDocCliSoliISS_RCS_Mac", ".clDatCliSoliISS_RCS_Mac", function () {
        }, function (cliente, tipoDoc) {
            llenarDatosClienteRCS_Mac(cliente, tipoDoc);
        }, function (tipoDoc) {
            var estado = tipoDoc == 2;
            $("#txtNombresSoliRCS_Mac").attr("disabled", estado);
            $("#txtApePatSoliRCS_Mac").attr("disabled", estado);
            $("#txtApeMatSoliRCS_Mac").attr("disabled", estado);
            $("#txtRazSocialSoliRCS_Mac").attr("disabled", !estado);
            if (estado) {
                $("#txtRazSocialSoliRCS_Mac").focus();
            } else {
                $("#txtNombresSoliRCS_Mac").focus();
            }
            $(".clParaDecJur01_RCS_Mac").attr("disabled", false);
        }, ".trPersonaSoliRCS_Mac", ".trInstitucionSoliRCS_Mac");
    });
</script>