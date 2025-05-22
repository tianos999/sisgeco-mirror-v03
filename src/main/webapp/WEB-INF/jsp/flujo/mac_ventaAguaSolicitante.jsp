<%-- 
    Document   : mac_ventaAguaSolicitante
    Created on : 09/01/2013, 11:38:27 AM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<div class="tdCent">
    <table cellspacing="5">
        <thead>
            <tr><th class="w15"></th>
                <th class="w25"></th>
                <th class="w15"></th>
                <th class="w25"></th>
                <th class="w15"></th>                
            </tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocSoliVA_Mac" name="txtIdTipoDocSoliVA_Mac" class="w25 tdCent textUpper clDocCliSoliVA_Mac tdCent" />
                    <input type="text" id="txtDescTipoDocSoliVA_Mac" name="txtDescTipoDocSoliVA_Mac"  class="w65 textUpper clDocCliSoliVA_Mac" readonly />
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliVA_Mac" name="txtDocSoliVA_Mac" class="w100 tdCent clDocCliSoliVA_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" /></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliVA_Mac" name="btnBuscarClienteSoliVA_Mac" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaSoliVA_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliVA_Mac" name="txtNombresSoliVA_Mac" maxlength="50" class="w100 textUpper clDatCliSoliVA_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliVA_Mac">
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliVA_Mac" name="txtApePatSoliVA_Mac" maxlength="20" class="w95 textUpper clDatCliSoliVA_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliVA_Mac" name="txtApeMatSoliVA_Mac" maxlength="20" class="w100 textUpper clDatCliSoliVA_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliVA_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliVA_Mac" name="txtRazSocialSoliVA_Mac" maxlength="50" class="w100 textUpper clDatCliSoliVA_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" ></td>
                <td></td>
            </tr>
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliVA_Mac" name="txtTelCellSoliVA_Mac" maxlength="10" class="w95 clDatCliSoliVA_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"  ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliVA_Mac" name="txtTelFijoSoliVA_Mac" maxlength="10" class="w100 clDatCliSoliVA_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" ></td>
            </tr>
        </tbody>
    </table>
    <br>
    <hr>
    <p></p>
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th width="10%"></th><th width="35%"></th><th width="10%"></th><th width="10%"></th><th width="15%"></th><th width="20%"></th></tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)PROVINCIA</td>
                <td class="tdIzq"><input type="text" tabindex="10" id="txtIdProvinciaSoliVA_Mac" name="txtIdProvinciaSoliVA_Mac" class="w15 clDirSoliVA_Mac tdCent textUpper clPDSoliVA_Mac clDatCliSoliVA_Mac" />
                    <input type="text" tabindex="11" id="txtDescProvinciaSoliVA_Mac" name="txtDescProvinciaSoliVA_Mac" class="clDirSoliVA_Mac w75 textUpper clPDSoliVA_Mac clDatCliSoliVA_Mac" readonly /></td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq"><input type="text" tabindex="20" id="txtMznSoliVA_Mac" name="txtMznSoliVA_Mac" maxlength="6" class="w80 textUpper clDatCliSoliVA_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car')"/></td>                                    
                <td colspan="2" class="tdIzq"></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq"><input  tabindex="12" type="text" id="txtIdDistritoSoliVA_Mac" name="txtIdDistritoSoliVA_Mac"  class="clDirSoliVA_Mac w15 tdCent textUpper clPDSoliVA_Mac clDatCliSoliVA_Mac" /> 
                    <input type="text" tabindex="13" id="txtDescDistritoSoliVA_Mac" name="txtDescDistritoSoliVA_Mac" class="clDirSoliVA_Mac w75 textUpper clPDSoliVA_Mac clDatCliSoliVA_Mac" readonly ></td>
                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" tabindex="21" id="txtLoteSoliVA_Mac" name="txtLoteSoliVA_Mac" maxlength="6" class="clDirSoliVA_Mac w80 textUpper clDatCliSoliVA_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td> 
                <td>REFERENCIA</td>
                <td class="tdIzq tdTop" rowspan="2"><textarea tabindex="24" rows="3" id="txtRefDirSoliVA_Mac" name="txtRefDirSoliVA_Mac" class="textUpper clDatCliSoliVA_Mac"></textarea></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)ZONA</td>
                <td class="tdIzq"><input type="text" tabindex="14" id="txtNumZonaSoliVA_Mac" name="txtNumZonaSoliVA_Mac" class="clDirSoliVA_Mac w15 tdCent textUpper clPDDepSoliVA_Mac clDatCliSoliVA_Mac"  >
                    <input type="text" tabindex="15" id="txtTipoZonaSoliVA_Mac" name="txtTipoZonaSoliVA_Mac" class="clDirSoliVA_Mac w15 textUpper clPDDepSoliVA_Mac clDatCliSoliVA_Mac" readonly >
                    <input type="text" tabindex="16" id="txtDescZonaSoliVA_Mac" name="txtDescZonaSoliVA_Mac" class="w55 textUpper clPDDepSoliVA_Mac clDatCliSoliVA_Mac" readonly >
                    <input type="hidden" id="txtIdZonaSoliVA_Mac" name="txtIdZonaSoliVA_Mac" class="clDirSoliVA_Mac textUpper clPDDepSoliVA_Mac clDatCliSoliVA_Mac" >
                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" tabindex="22" id="txtNumeroSoliVA_Mac" name="txtNumeroSoliVA_Mac" maxlength="6" class="clDirSoliVA_Mac w80 clDatCliSoliVA_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                                                      
            </tr>
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" tabindex="17" id="txtNumViaSoliVA_Mac" name="txtNumViaSoliVA_Mac" class="clDirSoliVA_Mac w15  tdCent textUpper clPDDepSoliVA_Mac clDatCliSoliVA_Mac" >
                    <input type="text" tabindex="18" id="txtTipoViaSoliVA_Mac" name="txtTipoViaSoliVA_Mac" class="clDirSoliVA_Mac w15 clPDDepSoliVA_Mac clDatCliSoliVA_Mac" readonly >
                    <input type="text" tabindex="19" id="txtDescViaSoliVA_Mac" name="txtDescViaSoliVA_Mac" class="w55 clPDDepSoliVA_Mac clDatCliSoliVA_Mac" readonly >
                    <input type="hidden" id="txtIdViaSoliVA_Mac" name="txtIdViaSoliVA_Mac" class="clPDDepSoliVA_Mac clDatCliSoliVA_Mac" >
                </td>
            </tr>  
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirSoliVA_Mac" name="txtDirSoliVA_Mac" class="w100 textUpper " readonly></td> 
                <td><button type="button" id="btnAceptarDirSoliVA_Mac" tabindex="25" name="btnAceptarDirSoliVA_Mac" class="w95" >ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
        </tbody>
    </table>
    <br/>
    <table class="w100" cellspacing="5" >
        <thead>
            <tr><th width="10%"></th><th width="35%"></th><th width="10%"></th><th width="10%"></th><th width="15%"></th><th width="20%"></th></tr>
        </thead>
        <tbody>
                <tr>
                <caption> <div align="left"><b></b></div><hr></caption>
                </tr>
                <tr>
                    <td class="tdIzq"><label for="txtDirChoVA_Mac">OBSERVACI&Oacute;N (APARECER&Aacute; EN EL VALE)</label></td>
                    <td class="tdIzq" colspan="3">
                        <input type="text" id="txtObservacionVA_Mac" name="txtObservacionVA_Mac" class="w100 textUpper" maxlength="50" />
                    </td>                                    
                </tr>
        </tbody>
    </table> 
    <br/>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        $("#btnBuscarClienteSoliVA_Mac").button();
        estilizaBoton("#btnBuscarClienteSoliVA_Mac", BTN.BUSCAR);
        var listaTipoDoc = JSON.parse('${listaTipoDocSolicitante}');

        cargaDatosCliente(listaTipoDoc, "#txtIdTipoDocSoliVA_Mac", "#txtDescTipoDocSoliVA_Mac", "#txtDocSoliVA_Mac", "#btnBuscarClienteSoliVA_Mac", "#mensajeVA_Mac", ".clDocCliSoliVA_Mac", ".clDatCliSoliVA_Mac",
                function () {
                    $("#txtDirSoliVA_Mac").val("");
                    adcoui("#btnAceptarDirSoliVA_Mac", false);
                },
                function (cliente, tipoDoc) {
                    llenarDatosClienteVA_Mac(cliente);
                },
                function (tipoDoc) {
                    var estado = tipoDoc == 2;
                    adcoui("#btnAceptarDirSoliVA_Mac", true);
                    $("#txtNombresSoliVA_Mac").attr("disabled", estado);
                    $("#txtApePatSoliVA_Mac").attr("disabled", estado);
                    $("#txtApeMatSoliVA_Mac").attr("disabled", estado);
                    $("#txtRazSocialSoliVA_Mac").attr("disabled", !estado);
                    if (estado) {
                        $("#txtRazSocialSoliVA_Mac").focus();
                    } else {
                        $("#txtNombresSoliVA_Mac").focus();
                    }
                    //$(".clParaDecJur01").attr("disabled", false);
                    $("#txtDirSoliVA_Mac").val("");
                }, ".trPersonaSoliVA_Mac", ".trInstitucionSoliVA_Mac");
    });


</script>