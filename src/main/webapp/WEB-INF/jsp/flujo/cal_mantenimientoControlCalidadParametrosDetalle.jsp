<%-- 
    Document   : cal_mantenimientoControlCalidadParametrosDetalle
    Created on : 06/06/2016, 09:37:35 AM
    Author     : Luis Gabriel 
--%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla_Parametros_Control_Calidad">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMP_CAL">Mantenimiento de P&aacute;rametros</p>
            <hr />
            <div id="mensaParameMantDetaParametroCC_Cal" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr /><br />
            <table class="w60">                
                <tr>
                    <td>C&Oacute;DIGO <input type="hidden" id="hddCodigoParametro_mantCCPD_Cal" name="hddCodigoParametro_mantCCPD_Cal" /></td>
                    <td><input type="text" id="txtCodigoParametro_mantCCPD_Cal" name="txtCodigoParametro_mantCCPD_Cal" disabled class="textUpper w65"  onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="20"/></td>
                </tr>
                <tr>
                    <td>(*)DESCRIPCI&Oacute;N </td>
                    <td><textarea id="txtDesc_mantCCPD_Cal" name="txtDesc_mantCCPD_Cal" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car')"/></td>
                </tr>
                <tr>
                    <td>UNIDAD </td>
                    <td><input type="text" id="txtUnidad_mantCCPD_Cal" name="txtUnidad_mantCCPD_Cal" class="w65"   maxlength="100" /></td>
                </tr>
                <tr>
                    <td>(*)ID AN&Aacute;LISIS </td>
                    <td class="inLine">
                        <input type="text" id="txtIdAnalisis_mantCCPD_Cal" name="txtIdAnalisis_mantCCPD_Cal" class="textUpper w15" size="5" class="tdCent" />
                        <input type="text" id="txtDescAnalisis_mantCCPD_Cal" name="txtDescAnalisis_mantCCPD_Cal" class="textUpper w50" readonly  maxlength="100" />

                    </td>
                </tr>
                <tr>
                    <td>LMP </td>
                    <td><input type="text" id="txtLmp_mantCCPD_Cal" name="txtLmp_mantCCPD_Cal" class="textUpper w65"   maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num')"  /></td>
                </tr>
                <tr>
                    <td>ECA CATEGORIA A1 </td>
                    <td><input type="text" id="txtEcaA1_mantCCPD_Cal" name="txtEcaA1_mantCCPD_Cal" class="textUpper w65"   maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num')"  /></td>
                </tr>
                <tr>
                    <td>ECA CATEGORIA A2 </td>
                    <td><input type="text" id="txtEcaA2_mantCCPD_Cal" name="txtEcaA2_mantCCPD_Cal" class="textUpper w65"   maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num')"  /></td>
                </tr>
                <tr>
                    <td>C&Oacute;DIGO SUNASS </td>
                    <td><input type="text" id="txtCodigoSunass_mantCCPD_Cal" name="txtCodigoSunass_mantCCPD_Cal" class="textUpper w65"   maxlength="10" /></td>
                </tr>
                <tr>
                    <td>C&Oacute;DIGO MINSA </td>
                    <td><input type="text" id="txtCodigoMinsa_mantCCPD_Cal" name="txtCodigoMinsa_mantCCPD_Cal" class="textUpper w65"   maxlength="10" /></td>
                </tr>
                <tr>
                    <td>(*)FRECUENCIA POR DEFECTO</td>
                    <td>
                        <input type="text" id="txtIdFrecuenciaDias_mantCCPD_Cal" name="txtIdFrecuenciaDias_mantCCPD_Cal" class="textUpper w15" size="5" class="tdCent" />
                        <input type="text" id="txtDescFrecuenciaDias_mantCCPD_Cal" name="txtDescFrecuenciaDias_mantCCPD_Cal" class="textUpper w50" readonly  maxlength="100" />
                    </td>
                </tr>

                <tr></tr>
                <tr></tr>
                <tr></tr>
                <tr></tr>
                <tr>
                    <td colspan="2" class="tdCent">
                        <button  type="button" id="btnNuevoParametroCC_Cal" name="btnNuevoParametroCC_Cal" >NUEVO</button>
                        <button  type="button" id="btnGuardaParametroCC_Cal" name="btnGuardaParametroCC_Cal" >GUARDAR</button>
                        <!--                        <button  type="button" id="btnEliminarParametroCC_Cal" name="btnEliminarParametros">ELIMINAR </button>-->
                        <button type="button" id="btnCancelarParametroCC_Cal" name="btnCancelarParametroCC_Cal" >REGRESAR</button>
                        <input type="hidden" name="id_flujo_AdmParametroCC_Cal" id="id_flujo_AdmParametroCC_Cal" value="${flowExecutionUrl}" />
                    </td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>
<div id="dialog-eliminarParametroCC_Cal">
</div>
<div id="dialog-guardarParametroCC_Cal">
</div>
<div id="dialog-ConfirmaNuevoParametroCC_Cal" >
    <p class="tdCent" id="msjConfirmaNuevoParametroCC_Cal"></p>
</div>
<script type="text/javascript">
    var listaTipoAnalisis =${listaTipoAnalisis};
    var listaFrecuenciaDias =${listaFrecuenciaDias};
    $(document).ready(function () {
        $("#btnEliminarParametroCC_Cal").button();
        $("#btnGuardaParametroCC_Cal").button();
        $("#btnCancelarParametroCC_Cal").button();
        $("#btnNuevoParametroCC_Cal").button();
        estilizaBoton("#btnGuardaParametroCC_Cal", BTN.GUARDAR);
        estilizaBoton("#btnEliminarParametroCC_Cal", BTN.ELIMINAR);
        estilizaBoton("#btnCancelarParametroCC_Cal", BTN.ATRAS_REGRESAR);
        estilizaBoton("#btnNuevoParametroCC_Cal", BTN.NUEVO);
after_ready_cal_mantenimientoParametroDetalleCC('${codigoParametro}', '${descripcion}', '${unidad}', '${idAnalisis}', '${lmp}','${ecaA1}','${ecaA2}','${codigoSunass}','${codigoMinsa}', '${frecuenciaDefecto}');
        cargaDataAutoComp(listaTipoAnalisis, "#txtIdAnalisis_mantCCPD_Cal", "#txtDescAnalisis_mantCCPD_Cal", "#txtLmp_mantCCPD_Cal",null,null,'9021');
        cargaDataAutoComp(listaFrecuenciaDias, "#txtIdFrecuenciaDias_mantCCPD_Cal", "#txtDescFrecuenciaDias_mantCCPD_Cal", "#btnGuardaParametroCC_Cal");

        if ($("#txtCodigoParametro_mantCCPD_Cal").val() == '') {
            $("#tituloMP_CAL").html("NUEVO PAR&Aacute;METRO");
            $("#btnEliminarParametroCC_Cal").button('option', 'disabled', true);
            $("#txtCodigoParametro_mantCCPD_Cal").parent().parent().hide();
            $("#txtDesc_mantCCPD_Cal").focus();
        } else {
            $("#btnNuevoParametroCC_Cal").hide();
        }
        $("#btnCancelarParametroCC_Cal").click(function () {
            cargaDinamicoComercial($("#id_flujo_AdmParametroCC_Cal").val(), "atras", "#div_Det_Tabla_Parametros_Control_Calidad", null);
        });
        $("#btnNuevoParametroCC_Cal").click(function () {
            $("#dialog-ConfirmaNuevoParametroCC_Cal").dialog("open");
        });

        $("#btnEliminarParametroCC_Cal").click(function () {
            $("#dialog-eliminarParametroCC_Cal").dialog("open");
        });

    });

 function after_ready_cal_mantenimientoParametroDetalleCC(codigoParametro, descripcion, unidad, idAnalisis, lmp, ecaA1, ecaA2, codigoSunass, codigoMinsa ,frecuenciaDefecto ) {
        $("#hddCodigoParametro_mantCCPD_Cal").val(codigoParametro);
        $("#txtCodigoParametro_mantCCPD_Cal").val(codigoParametro);
        $("#txtDesc_mantCCPD_Cal").val(descripcion);
        $("#txtUnidad_mantCCPD_Cal").val(unidad);
        $("#txtIdAnalisis_mantCCPD_Cal").val(idAnalisis);
        $("#txtDescAnalisis_mantCCPD_Cal").val(buscarDescripcionDeListaById(listaTipoAnalisis, idAnalisis));
        $("#txtLmp_mantCCPD_Cal").val(lmp);
        $("#txtEcaA1_mantCCPD_Cal").val(ecaA1);
        $("#txtEcaA2_mantCCPD_Cal").val(ecaA2);
        $("#txtCodigoSunass_mantCCPD_Cal").val(codigoSunass);
        $("#txtCodigoMinsa_mantCCPD_Cal").val(codigoMinsa);
        $("#txtIdFrecuenciaDias_mantCCPD_Cal").val(convertirDiasACodigoFrecuencia(frecuenciaDefecto));
        $("#txtDescFrecuenciaDias_mantCCPD_Cal").val(buscarDescripcionDeListaById(listaFrecuenciaDias,convertirDiasACodigoFrecuencia(frecuenciaDefecto)));

        saltoSiguiente("#txtDesc_mantCCPD_Cal", "#txtUnidad_mantCCPD_Cal");
        saltoSiguiente("#txtUnidad_mantCCPD_Cal", "#txtIdAnalisis_mantCCPD_Cal");
        saltoSiguiente("#txtIdAnalisis_mantCCPD_Cal", "#txtLmp_mantCCPD_Cal");
        saltoSiguiente("#txtLmp_mantCCPD_Cal", "#txtEcaA1_mantCCPD_Cal");
        saltoSiguiente("#txtEcaA1_mantCCPD_Cal", "#txtEcaA2_mantCCPD_Cal");
        saltoSiguiente("#txtEcaA2_mantCCPD_Cal", "#txtCodigoSunass_mantCCPD_Cal");
        saltoSiguiente("#txtCodigoSunass_mantCCPD_Cal", "#txtCodigoMinsa_mantCCPD_Cal");
        saltoSiguiente("#txtCodigoMinsa_mantCCPD_Cal", "#txtIdFrecuenciaDias_mantCCPD_Cal");
        saltoSiguiente("#txtIdFrecuenciaDias_mantCCPD_Cal", "#btnGuardaParametroCC_Cal");
    }
    $("#btnGuardaParametroCC_Cal").click(function () {
        var campos = [
            {
                id: "#txtDesc_mantCCPD_Cal",
                descripcion: "DESCRIPCI&Oacute;N"
            },
            {
                id: "#txtIdAnalisis_mantCCPD_Cal",
                descripcion: "ID_AN&Aacute;LISIS"
            },
            {
                id: "#txtIdFrecuenciaDias_mantCCPD_Cal",
                descripcion: "FRECUENCIA_D&Iacute;AS_POR_DEFECTO"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length != 0) {
            $("#mensaParameMantDetaParametroCC_Cal").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            $("#txtDesc_mantCCPD_Cal").focus();
        } else {
            $("#dialog-guardarParametroCC_Cal").dialog("open");
        }
    });
    crearDialogMensajeConfirmacion("#dialog-guardarParametroCC_Cal", null,
            function () {
                actualizar_ParametrosAjax($("#id_flujo_AdmParametroCC_Cal").val());
                $("#dialog-guardarParametroCC_Cal").dialog("close");
            },
            null,
            "&#191;Seguro que desea guardar el PAr&Aacute;metro?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoParametroCC_Cal", null,
            function () {
                cargaDinamicoComercial($("#id_flujo_AdmParametroCC_Cal").val(), "accionNuevoMantParametroCC", "#div_Det_Tabla_Parametros_Control_Calidad", null);
            },
            null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVO PAR&Aacute;METRO ?");

    $("#btnNuevoParametroCC_Cal").click(function () {
        $("#dialog-ConfirmaNuevoParametroCC_Cal").dialog("open");
    });
    
    function actualizar_ParametrosAjax(urlflow) {
        var data = new Object();
        data.codigoParametro = esn($.trim($("#txtCodigoParametro_mantCCPD_Cal").val()));
        data.descripcion = esn($.trim($("#txtDesc_mantCCPD_Cal").val()));
        data.unidad = esn($.trim($("#txtUnidad_mantCCPD_Cal").val()),true);
        data.idAnalisis = esn($.trim($("#txtIdAnalisis_mantCCPD_Cal").val()));
        data.lmp = esn($.trim($("#txtLmp_mantCCPD_Cal").val()));
        data.ecaA1 = esn($.trim($("#txtEcaA1_mantCCPD_Cal").val()));
        data.ecaA2 = esn($.trim($("#txtEcaA2_mantCCPD_Cal").val()));
        data.codigoSunass = esn($.trim($("#txtCodigoSunass_mantCCPD_Cal").val()));
        data.codigoMinsa = esn($.trim($("#txtCodigoMinsa_mantCCPD_Cal").val()));
        data.frecuenciaDefecto = esn($.trim($("#txtIdFrecuenciaDias_mantCCPD_Cal").val()));
        var isUpdate = $.trim($("#hddCodigoParametro_mantCCPD_Cal").val()).length > 0 ? true : false;
        data.isUpdate = isUpdate;
        ajaxGeneral("guardarParametroControlCalidad.htm", data, function () {
            $("#mensaParameMantDetaParametroCC_Cal").html("<span class='lbinfo'>Guardando...</span>");
            $("#btnGuardaParametroCC_Cal").button('option', 'disabled', true);
            $("#btnEliminarParametroCC_Cal").button('option', 'disabled', true);
            adcoui("#btnCancelarParametroCC_Cal", false);
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {

                if (isUpdate) {
                    $("#mensaParameMantDetaParametroCC_Cal").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
                    gotoHead();
                    setTimeout(function () {
                        $("#btnGuardaParametroCC_Cal").button('option', 'disabled', false);
                        $("#btnEliminarParametroCC_Cal").button('option', 'disabled', false);

                        cargaDinamicoComercial(urlflow, "atras", "#div_Det_Tabla_Parametros_Control_Calidad", null);
                    }, T_NORMAL);
                } else {
                    $("#mensaParameMantDetaParametroCC_Cal").html(msg);
                    gotoHead();
                }
            }, function (msg) {
                $("#mensaParameMantDetaParametroCC_Cal").html(msg);
                $("#btnGuardaParametroCC_Cal").button("option", "disabled", false);
            }, function (msg) {
                $("#mensaParameMantDetaParametroCC_Cal").html(msg);
                $("#btnGuardaParametroCC_Cal").button("option", "disabled", false);
            });
        }, function () {

        }, function () {
            adcoui("#btnCancelarParametroCC_Cal", true);
        });
    }

</script>