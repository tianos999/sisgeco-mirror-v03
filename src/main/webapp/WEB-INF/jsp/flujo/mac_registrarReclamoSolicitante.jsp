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
                    <input type="text" id="txtIdTipoDocSoliRRS_Mac" name="txtIdTipoDocSoliRRS_Mac" class="w25 tdCent textUpper clDocCliSoliISS_RRS_Mac tdCent clSolicitanteRRS_Mac" >
                    <input type="text" id="txtDescTipoDocSoliRRS_Mac" name="txtDescTipoDocSoliRRS_Mac"  class="w65 textUpper clDocCliSoliISS_RRS_Mac clSolicitanteRRS_Mac" readonly >
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliRRS_Mac" name="txtDocSoliRRS_Mac" class="w100 tdCent clDocCliSoliISS_RRS_Mac clSolicitanteRRS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15"  ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliRRS_Mac" name="btnBuscarClienteSoliRRS_Mac" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaSoliRRS_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliRRS_Mac" name="txtNombresSoliRRS_Mac" maxlength="50" class="w100 textUpper clDatCliSoliISS_RRS_Mac clDatCliSoliSinTelEmaISS_RRS_Mac clSolicitanteRRS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliRRS_Mac">
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliRRS_Mac" name="txtApePatSoliRRS_Mac" maxlength="20" class="w95 textUpper clDatCliSoliISS_RRS_Mac clDatCliSoliSinTelEmaISS_RRS_Mac clSolicitanteRRS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliRRS_Mac" name="txtApeMatSoliRRS_Mac" maxlength="20" class="w100 textUpper clDatCliSoliISS_RRS_Mac clDatCliSoliSinTelEmaISS_RRS_Mac clSolicitanteRRS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliRRS_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliRRS_Mac" name="txtRazSocialSoliRRS_Mac" maxlength="50" class="w100 textUpper clDatCliSoliISS_RRS_Mac clDatCliSoliSinTelEmaISS_RRS_Mac clSolicitanteRRS_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" ></td>
                <td></td>
            </tr>
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliRRS_Mac" name="txtTelCellSoliRRS_Mac" maxlength="10" class="w95 clDatCliSoliISS_RRS_Mac clSolicitanteRRS_Mac clDatSolTelEmaRRS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"  ></td>
                <!--
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliRRS_Mac" name="txtTelFijoSoliRRS_Mac" maxlength="10" class="w100 clDatCliSoliISS_RRS_Mac clSolicitanteRRS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" ></td>
                -->
                <td class="tdIzq">E-MAIL</td>                
                <td class="tdIzq"><input type="text" id="txtEmailRRS_Mac" name="txtEmailRRS_Mac" size="49" maxlength="100" class="w95 clDatCliSoliISS_RRS_Mac clSolicitanteRRS_Mac clDatSolTelEmaRRS_Mac"></td>
                <td class="tdIzq" colspan="2"><label id="lblMsjeEmailRRS_Mac" class="lbFracaso"></label></td>
            </tr>                        
            <tr hidden="true">
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliRRS_Mac" name="txtTelFijoSoliRRS_Mac" maxlength="10" class="w100 clDatCliSoliISS_RRS_Mac clSolicitanteRRS_Mac clDatSolTelEmaRRS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" ></td>
            </tr>            
            <tr>
                <td class="tdCent" colspan="5">SOLICITANTE ACEPTA SER NOTIFACADO POR EMAIL&nbsp;<input type="checkbox" id="chkFlagAceptaNotificadoEmailRRS_Mac" name="chkFlagAceptaNotificadoEmailRRS_Mac"/></td>                
            </tr>
        </tbody>
    </table>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        $("#btnBuscarClienteSoliRRS_Mac").button();
        estilizaBoton("#btnBuscarClienteSoliRRS_Mac", BTN.BUSCAR);
        var listaTipoDoc = JSON.parse('${listaTipoDocSolicitante}');
        var listaTipoDocSoloDNICarnetExtranjeria=[listaTipoDoc[0],listaTipoDoc[2]];
//        var obj={};
//        obj.id=listaTipoDoc[0].id;
//        obj.descripcion=listaTipoDoc[0].descripcion;
//        listaTipoDocSoloDNI[0]=obj
        cargaDatosCliente(listaTipoDocSoloDNICarnetExtranjeria, "#txtIdTipoDocSoliRRS_Mac","#txtDescTipoDocSoliRRS_Mac","#txtDocSoliRRS_Mac","#btnBuscarClienteSoliRRS_Mac","#mensajeRR_Mac",".clDocCliSoliISS_RRS_Mac",".clDatCliSoliSinTelEmaISS_RRS_Mac",
        function(){        
            //            $("#btnAceptarDirSoliRRS_Mac").button("option","disabled",true);
            //            $("#chkMismaProvDistSoliRRS_Mac").attr("checked", false);
            //            $("#txtIdDistritoSoliRRS_Mac").autocomplete("destroy");            
            //            $("#chkMismaProvDistPredRRS_Mac").attr("disabled",true);
            //            $("#txtEstablecimientoSoliRRS_Mac").attr("disabled",true);
        }, 
        function(cliente,tipoDoc){
            llenarDatosClienteRR_Mac(cliente, tipoDoc);
        },            
        function(tipoDoc){
            var estado =tipoDoc===2;
            $("#txtNombresSoliRRS_Mac").attr("disabled",estado);
            $("#txtApePatSoliRRS_Mac").attr("disabled",estado);
            $("#txtApeMatSoliRRS_Mac").attr("disabled",estado);
            $("#txtRazSocialSoliRRS_Mac").attr("disabled",!estado);
            if(estado){
                $("#txtRazSocialSoliRRS_Mac").focus();
            }else{
                $("#txtNombresSoliRRS_Mac").focus();
            } 
            $(".clDatSolTelEmaRRS_Mac").attr("disabled", false);
        },".trPersonaSoliRRS_Mac",".trInstitucionSoliRRS_Mac", null,".clDatCliModificarSoliISS_RRS_Mac");
    });
</script>
