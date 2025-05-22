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
                    <input type="text" id="txtIdTipoDocSoliGCS_Mac" name="txtIdTipoDocSoliGCS_Mac" class="w25 tdCent textUpper clDocCliSoliISS_GCS_Mac tdCent" >
                    <input type="text" id="txtDescTipoDocSoliGCS_Mac" name="txtDescTipoDocSoliGCS_Mac"  class="w65 textUpper clDocCliSoliISS_GCS_Mac" readonly >
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliGCS_Mac" name="txtDocSoliGCS_Mac" class="w100 tdCent clDocCliSoliISS_GCS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15"  ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliGCS_Mac" name="btnBuscarClienteSoliGCS_Mac" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaSoliGCS_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliGCS_Mac" name="txtNombresSoliGCS_Mac" maxlength="50" class="w100 textUpper clDatCliSoliISS_GCS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliGCS_Mac">
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliGCS_Mac" name="txtApePatSoliGCS_Mac" maxlength="20" class="w95 textUpper clDatCliSoliISS_GCS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliGCS_Mac" name="txtApeMatSoliGCS_Mac" maxlength="20" class="w95 textUpper clDatCliSoliISS_GCS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliGCS_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliGCS_Mac" name="txtRazSocialSoliGCS_Mac" maxlength="50" class="w100 textUpper clDatCliSoliISS_GCS_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" ></td>
                <td></td>
            </tr>
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliGCS_Mac" name="txtTelCellSoliGCS_Mac" maxlength="10" class="w95 clDatCliSoliISS_GCS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"  ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliGCS_Mac" name="txtTelFijoSoliGCS_Mac" maxlength="10" class="w100 clDatCliSoliISS_GCS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" ></td>
            </tr>
            <tr class="trParaDecJur01">
                <td class="tdIzq">(*)TIPO FILIACI&Oacute;N.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoFiliacionSoliGCS_Mac" name="txtIdTipoFiliacionSoliGCS_Mac" class="w25 tdCent textUpper clParaDecJur01" >
                    <input type="text" id="txtDescTipoFiliacionSoliGCS_Mac" name="txtDescTipoFiliacionSoliGCS_Mac"  class="w65 textUpper " readonly >
                </td>
                <td class="tdIzq tdEspecifique">(*)ESPECIFIQUE</td>
                <td class="tdIzq tdEspecifique">
                    <input type="text" id="txtOtroTipoFiliacionSoliGCS_Mac" name="txtOtroTipoFiliacionSoliGCS_Mac" maxlength="20" class="w100 tdCent textUpper clParaDecJur01" onkeydown="return permiteOnkeyDown(event, 'car')">
                </td>
            </tr>
            <tr class="trParaDecJur01">
                <td class="tdIzq">(*)MOTIVO.</td>
                <td class="tdIzq" colspan="4">
                    <textarea  id="txtMotivoGCS_Mac" name="txtMotivoGCS_Mac"  rows="2" cols="50" maxlength ="100" class="textUpper clParaDecJur01" onkeydown="return permiteOnkeyDown(event,'num_car');" tabindex="17" ></textarea>
                </td>
            </tr>
        </tbody>
    </table>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        $("#btnBuscarClienteSoliGCS_Mac").button();
        estilizaBoton("#btnBuscarClienteSoliGCS_Mac", BTN.BUSCAR);
        var listaTipoDoc = JSON.parse('${listaTipoDocSolicitante}');
        
        cargaDatosCliente(listaTipoDoc, "#txtIdTipoDocSoliGCS_Mac","#txtDescTipoDocSoliGCS_Mac","#txtDocSoliGCS_Mac","#btnBuscarClienteSoliGCS_Mac","#mensajeGCS_Mac",".clDocCliSoliISS_GCS_Mac",".clDatCliSoliISS_GCS_Mac",
        function(){
            //            $("#btnAceptarDirSoliGCS_Mac").button("option","disabled",true);
            //            $("#chkMismaProvDistSoliGCS_Mac").attr("checked", false);
            //            $("#txtIdDistritoSoliGCS_Mac").autocomplete("destroy");            
            //            $("#chkMismaProvDistPredGCS_Mac").attr("disabled",true);
            //            $("#txtEstablecimientoSoliGCS_Mac").attr("disabled",true);
        }, 
        function(cliente,tipoDoc){
            llenarDatosClienteGCS_Mac(cliente, tipoDoc);
        },            
        function(tipoDoc){
            var estado =tipoDoc==2;
            $("#txtNombresSoliGCS_Mac").attr("disabled",estado);
            $("#txtApePatSoliGCS_Mac").attr("disabled",estado);
            $("#txtApeMatSoliGCS_Mac").attr("disabled",estado);
            $("#txtRazSocialSoliGCS_Mac").attr("disabled",!estado);
            if(estado){
                $("#txtRazSocialSoliGCS_Mac").focus();
            }else{
                $("#txtNombresSoliGCS_Mac").focus();
            }
            $(".clParaDecJur01").attr("disabled", false);
        },".trPersonaSoliGCS_Mac",".trInstitucionSoliGCS_Mac");
    });
</script>