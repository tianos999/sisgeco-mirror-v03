<%-- 
    Document   : mac_mantenimientoMedioProbatorioDetalle
    Created on : 06/03/2017, 04:29:45 PM
    Author     : Luis Gabriel 
--%>

<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla_MediosProbatorios_Mac">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMantMedioProbatorioDetalle_Mac">MANTENIENTO MEDIOS PROBATORIOS</p>
            <hr />
            <div id="mensaMedioProbatorioDetalle_Mac" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr /><br />
            <table class="w60">                
                <tr>
                    <td>(*) ID MEDIO PROBATORIO <input type="hidden" id="hddIdMedioProbatorioDetalle_Mac" name="hddIdMedioProbatorioDetalle_Mac" /></td>
                    <td><input type="text" id="txtIdMedioProbatorio_Mac" name="txtIdMedioProbatorio_Mac" disabled class="textUpper w65"  onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="20"/></td>
                </tr>
                <tr>
                    <td>(*) DESCRIPCI&Oacute;N</td>
                    <td><textarea id="txtDescripcionMedioProbatorio_Mac" name="txtDescripcionMedioProbatorio_Mac" rows="5" cols="25"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car_guion_coma')"/></td>
                </tr>
                <tr>
                    <td>RESPONSABLE </td>
                    <td><input type="text" id="txtResponsableMedioProbatorio_Mac" name="txtResponsableMedioProbatorio_Mac" class="w65"   maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car_guion_coma')" /></td>
                </tr>
                
                <tr></tr>
                <tr></tr>
                <tr></tr>
                <tr>
                    <td colspan="2" class="tdCent">
                        <button  type="button" id="btnNuevoMedioProbatorio_Mac" name="btnNuevoMedioProbatorio_Mac" >NUEVO</button>
                        <button  type="button" id="btnGuardaMedioProbatorio_Mac" name="btnGuardaMedioProbatorio_Mac" >GUARDAR</button>
                        <!--<button  type="button" id="btnEliminarMedioProbatorio_Mac" name="btnEliminarMedioProbatorio_Mac">ELIMINAR </button>-->
                        <button type="button" id="btnCancelarMedioProbatorio_Mac" name="btnCancelarMedioProbatorio_Mac" >REGRESAR</button>
                        <input type="hidden" name="idFlujoMantenimientoMedioProbatorioDetalle_Mac" id="idFlujoMantenimientoMedioProbatorioDetalle_Mac" value="${flowExecutionUrl}" />
                    </td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>
<div id="dialog-eliminarMedioProbatorio_Mac">
</div>
<div id="dialog-guardarMedioProbatorio_Mac">
</div>
<div id="dialog-ConfirmaNuevoMedioProbatorio_Mac" >
    <p class="tdCent" id="msjConfirmaNuevoMedioProbatorio_Mac"></p>
</div>
<script type="text/javascript">
    
    $(document).ready(function () {
         $("#btnEliminarMedioProbatorio_Mac").button();
    $("#btnGuardaMedioProbatorio_Mac").button();
    $("#btnCancelarMedioProbatorio_Mac").button();
    $("#btnNuevoMedioProbatorio_Mac").button();
    estilizaBoton("#btnGuardaMedioProbatorio_Mac", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMedioProbatorio_Mac", BTN.ELIMINAR);
    estilizaBoton("#btnCancelarMedioProbatorio_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnNuevoMedioProbatorio_Mac", BTN.NUEVO);
    
        after_ready_cal_mantenimientoMedioProbatorioDetalle('${idMedioProbatorio}', '${descripcionMedio}', '${responsableMedio}');
        
        if ($("#txtIdMedioProbatorio_Mac").val() == '') {
        $("#tituloMantMedioProbatorioDetalle_Mac").html("NUEVO MEDIO PROBATORIO");
        $("#btnEliminarMedioProbatorio_Mac").button('option', 'disabled', true);
        $("#txtIdMedioProbatorio_Mac").val("POR GENERAR");
        $("#txtIdMedioProbatorio_Mac").prop("disabled", true);
        $("#txtDescripcionMedioProbatorio_Mac").focus();
    } else {
        $("#txtIdMedioProbatorio_Mac").prop("disabled", true);
        $("#btnNuevoMedioProbatorio_Mac").hide();
        $("#txtDescripcionMedioProbatorio_Mac").focus();
    }
    $("#btnCancelarMedioProbatorio_Mac").click(function () {
        cargaDinamicoComercial($("#idFlujoMantenimientoMedioProbatorioDetalle_Mac").val(), "atras", "#div_Det_Tabla_MediosProbatorios_Mac", null);
    });
    $("#btnNuevoMedioProbatorio_Mac").click(function () {
        $("#dialog-ConfirmaNuevoMedioProbatorio_Mac").dialog("open");
    });
    $("#btnEliminarMedioProbatorio_Mac").click(function () {
        $("#dialog-eliminarMedioProbatorio_Mac").dialog("open");
    });
    });
    
    
function after_ready_cal_mantenimientoMedioProbatorioDetalle(idMedioProbatorio, descripcionMedio, responsableMedio) {
    $("#hddIdMedioProbatorioDetalle_Mac").val(idMedioProbatorio);
    $("#txtIdMedioProbatorio_Mac").val(idMedioProbatorio);
    $("#txtDescripcionMedioProbatorio_Mac").val(descripcionMedio);
    $("#txtResponsableMedioProbatorio_Mac").val(responsableMedio);

    saltoSiguiente("#txtIdMedioProbatorio_Mac", "#txtDescripcionMedioProbatorio_Mac");
    saltoSiguiente("#txtDescripcionMedioProbatorio_Mac", "#txtResponsableMedioProbatorio_Mac");
    saltoSiguiente("#txtResponsableMedioProbatorio_Mac", "#btnGuardaMedioProbatorio_Mac");
}
$("#btnGuardaMedioProbatorio_Mac").click(function () {
    var campos = [
        {
            id: "#txtIdMedioProbatorio_Mac",
            descripcion: "ID_MEDIO_PROBATORIO"
        },
        {
            id: "#txtDescripcionMedioProbatorio_Mac",
            descripcion: "DESCRIPCI&Oacute;N"
        }];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensaMedioProbatorioDetalle_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        $("#txtDesc_mantCCPD_Cal").focus();
    } else {
        $("#dialog-guardarMedioProbatorio_Mac").dialog("open");
    }
});
crearDialogMensajeConfirmacion("#dialog-guardarMedioProbatorio_Mac", null,
        function () {
            actualizarMedioProbatorioAjax($("#idFlujoMantenimientoMedioProbatorioDetalle_Mac").val());
            $("#dialog-guardarMedioProbatorio_Mac").dialog("close");
        },
        null,
        "&#191;Seguro que desea guardar el MEDIO PROBATORIO?");
crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoMedioProbatorio_Mac", null,
        function () {
            cargaDinamicoComercial($("#idFlujoMantenimientoMedioProbatorioDetalle_Mac").val(), "accionNuevoMantMedioProbatorio", "#div_Det_Tabla_MediosProbatorios_Mac", null);
        },
        null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVO MEDIO PROBATORIO ?");

$("#btnNuevoMedioProbatorio_Mac").click(function () {
    $("#dialog-ConfirmaNuevoMedioProbatorio_Mac").dialog("open");
});
function actualizarMedioProbatorioAjax(urlflow) {
    var data = new Object();
    var isUpdate = $.trim($("#hddIdMedioProbatorioDetalle_Mac").val()).length > 0 ? true : false;
    data.isUpdate = isUpdate;
    data.idMedioProbatorio = (data.isUpdate ? esn($.trim($("#txtIdMedioProbatorio_Mac").val())) : -1);
    data.descripcionMedio = $.trim($("#txtDescripcionMedioProbatorio_Mac").val());
    data.responsableMedio = $.trim($("#txtResponsableMedioProbatorio_Mac").val());

    ajaxGeneral("guardarMedioProbatorioMac.htm", data, function () {
        $("#mensaMedioProbatorioDetalle_Mac").html("<span class='lbinfo'>Guardando...</span>");
        $("#btnGuardaMedioProbatorio_Mac").button('option', 'disabled', true);
        $("#btnEliminarMedioProbatorio_Mac").button('option', 'disabled', true);
        adcoui("#btnCancelarMedioProbatorio_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {

            if (isUpdate) {
                $("#mensaMedioProbatorioDetalle_Mac").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
                gotoHead();
                setTimeout(function () {
                    $("#btnGuardaMedioProbatorio_Mac").button('option', 'disabled', false);
                    $("#btnEliminarMedioProbatorio_Mac").button('option', 'disabled', false);

                    cargaDinamicoComercial(urlflow, "atras", "#div_Det_Tabla_MediosProbatorios_Mac", null);
                }, T_NORMAL);
            } else {
                $("#mensaMedioProbatorioDetalle_Mac").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
                gotoHead();
                setTimeout(function () {
                    $("#btnGuardaMedioProbatorio_Mac").button('option', 'disabled', false);
                    $("#btnEliminarMedioProbatorio_Mac").button('option', 'disabled', false);

                    cargaDinamicoComercial(urlflow, "atras", "#div_Det_Tabla_MediosProbatorios_Mac", null);
                }, T_NORMAL);
            }
        }, function (msg) {
            $("#mensaMedioProbatorioDetalle_Mac").html(msg);
            $("#btnGuardaMedioProbatorio_Mac").button("option", "disabled", false);
        }, function (msg) {
            $("#mensaMedioProbatorioDetalle_Mac").html(msg);
            $("#btnGuardaMedioProbatorio_Mac").button("option", "disabled", false);
        });
    }, function () {

    }, function () {
        adcoui("#btnCancelarMedioProbatorio_Mac", true);
    });
}
</script>
