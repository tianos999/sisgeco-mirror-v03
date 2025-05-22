<%-- 
    Document   : seg_mantenimientoNotificacionesSisgecoDetalle
    Created on : 12/06/2017, 04:06:33 AM
    Author     : Luis Gabriel 
--%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="divDetTablaNotificacionSisgeco_Seg">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMantenimientoNotificacionSisgeco_Seg">Mantenimiento de Notificaci&oacute;n</p>
            <hr />
            <div id="mensaMantDetaNotificacionesSisgeco_Seg" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr /><br />
            <table class="w60">                
                <tr>
                    <td>C&Oacute;DIGO <input type="hidden" id="hddIdNotificacion_mantNS_Seg" name="hddIdNotificacion_mantNS_Seg" /></td>
                    <td><input type="text" id="txtIdNotificacionSisgeco_mantNS_Seg" name="txtIdNotificacionSisgeco_mantNS_Seg" disabled class="textUpper w65"  onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="20"/></td>
                </tr>
                <tr>
                    <td>(*)TITULO </td>
                    <td><input type="text" id="txtTitulo_mantNS_Seg" name="txtTitulo_mantNS_Seg"  class="textUpper w65"  onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="35"/></td>
                </tr>
                <tr>
                    <td>(*)DESCRIPCI&Oacute;N </td>
                    <td><textarea id="txtDesc_mantNS_Seg" name="txtDesc_mantNS_Seg"  rows="3" cols="36"  maxlength="160" /></td>
                </tr>
                <tr>
                    <td>(*)FECHA INICIO </td>
                    <td><input type="text" id="txtFechaInicio_mantNS_Seg" name="txtFechaInicio_mantNS_Seg" class="w20"   maxlength="10" />
                        <input type="text" id="txtHoraInicio_mantNS_Seg" name="txtHoraInicio_mantNS_Seg" class="w20"   maxlength="8" /></td>
                </tr>
                <tr>
                    <td>(*)FECHA FIN </td>
                    <td><input type="text" id="txtFechaFin_mantNS_Seg" name="txtFechaFin_mantNS_Seg" class="w20"   maxlength="10" />
                        <input type="text" id="txtHoraFin_mantNS_Seg" name="txtHoraFin_mantNS_Seg" class="w20"   maxlength="8" /></td>
                </tr>
                <tr>
                    <td>OBSERVACI&Oacute;N </td>
                    <td><textarea id="txtObservacion_mantNS_Seg" name="txtObservacion_mantNS_Seg" class="textUpper" rows="3" cols="36"  maxlength="150" onkeydown="return permiteOnkeyDown(event, 'num_car')" /></td>
                </tr>
            </table>
            <div id="div_Rep_seg_Sistemas">
                <table align="center" cellspacing="5">
                    <tr>
                        <td><input type="checkbox" id="chk_seg_todos" name="chk_seg_todos" value="0" /><label for="chk_seg_todos"> TODOS</label></td>
                    </tr>
                    <c:set var="cont" value="1" />
                    <c:forEach items="${listaSistemas}" var="sistema">
                        <c:if test="${cont==1}">
                            <tr>
                            </c:if>
                            <td><input type="checkbox" class="chkSistema_seg" id="chk_seg_sistema_${sistema.numSistema}" name="chk_seg_sistema_${sistema.numSistema}" value="${sistema.numSistema}" /><label for="chk_seg_sistema_${sistema.numSistema}">${sistema.numSistema} - ${sistema.nombreSistema}</label></td>
                                <c:if test="${cont==3}">
                            </tr>
                        </c:if>
                        <c:set var="cont" value="${cont+1}" />
                        <c:if test="${cont==4}">
                            <c:set var="cont" value="1" />
                        </c:if>
                    </c:forEach>
                </table>
                <input type="hidden" id="txtSistemasConcatenados_seg" name="txtSistemasConcatenados_seg" value="" />
            </div>
            <br>
            <table
                <tr>
                    <td colspan="2" class="tdCent">
                        <button  type="button" id="btnNuevaNotificacionSisgeco_Seg" name="btnNuevaNotificacionSisgeco_Seg" >NUEVO</button>
                        <button  type="button" id="btnGuardarNotificacionSisgeco_Seg" name="btnGuardarNotificacionSisgeco_Seg" >GUARDAR</button>
                        <button type="button" id="btnCancelarNotificacionSisgeco_Seg" name="btnCancelarNotificacionSisgeco_Seg" >REGRESAR</button>
                        <input type="hidden" name="idFlujo_AdministrarNotificacionSisgeco_Seg" id="idFlujo_AdministrarNotificacionSisgeco_Seg" value="${flowExecutionUrl}" />
                    </td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>

<div id="dialog-eliminarNotificacionSisgeco_Seg">
</div>
<div id="dialog-guardarNotificacionSisgeco_Seg">
</div>
<div id="dialog-ConfirmaNuevaNotificacion_Seg" >
    <p class="tdCent" id="msjConfirmaNuevaNotificacion_Seg"></p>
</div>
<script type="text/javascript">

    $(document).ready(function () {
        $("#btnGuardarNotificacionSisgeco_Seg").button();
        $("#btnCancelarNotificacionSisgeco_Seg").button();
        $("#btnNuevaNotificacionSisgeco_Seg").button();
        estilizaBoton("#btnGuardarNotificacionSisgeco_Seg", BTN.GUARDAR);
        estilizaBoton("#btnCancelarNotificacionSisgeco_Seg", BTN.ATRAS_REGRESAR);
        estilizaBoton("#btnNuevaNotificacionSisgeco_Seg", BTN.NUEVO);
        after_ready_mantenimientoNotificaciones_Seg('${idNotificacionSisgeco}', '${titulo}', '${descripcion}', '${fechaInicio}', '${fechaFin}', '${sistemas}', '${observacion}');

        if ($("#txtIdNotificacionSisgeco_mantNS_Seg").val() == '') {
            $("#tituloMantenimientoNotificacionSisgeco_Seg").html("NUEVA NOTIFICACI&Oacute;N");
            $("#txtIdNotificacionSisgeco_mantNS_Seg").parent().parent().hide();
            $("#txtTitulo_mantNS_Seg").focus();
        } else {
            $("#btnNuevaNotificacionSisgeco_Seg").hide();
        }
        $("#btnCancelarNotificacionSisgeco_Seg").click(function () {
            cargaDinamicoComercial($("#idFlujo_AdministrarNotificacionSisgeco_Seg").val(), "atras", "#divDetTablaNotificacionSisgeco_Seg", null);
        });
        $("#btnNuevaNotificacionSisgeco_Seg").click(function () {
            $("#dialog-ConfirmaNuevaNotificacion_Seg").dialog("open");
        });
        $("#txtFechaInicio_mantNS_Seg").datepicker({
            minDate: new Date(),
            dateFormat: 'dd/mm/yy',
            onSelect: function () {
                setTimeout(function () {
                    $("#txtHoraInicio_mantNS_Seg").focus();
                }, 100);
            }});
        $("#txtFechaFin_mantNS_Seg").datepicker({
            minDate: new Date(),
            dateFormat: 'dd/mm/yy',
            onSelect: function () {
                setTimeout(function () {
                    $("#txtHoraFin_mantNS_Seg").focus();
                }, 100);
            }});
        $("#txtHoraInicio_mantNS_Seg").mask("Hn:Nn xy");
        $("#txtHoraFin_mantNS_Seg").mask("Hn:Nn xy");
    });

    function after_ready_mantenimientoNotificaciones_Seg(idNotificacion, titulo, descripcion, fechaInicio, fechaFin, sistemas, observacion) {
        $("#hddIdNotificacion_mantNS_Seg").val(idNotificacion);
        $("#txtIdNotificacionSisgeco_mantNS_Seg").val(idNotificacion);
        $("#txtTitulo_mantNS_Seg").val(titulo);
        $("#txtDesc_mantNS_Seg").val(descripcion);
        $("#txtFechaInicio_mantNS_Seg").val((convierteFormatoTimestamp(fechaInicio)).split(" ")[0]);
        $("#txtHoraInicio_mantNS_Seg").val((convierteFormatoTimestamp(fechaInicio)).split(" ")[1] + " " + (convierteFormatoTimestamp(fechaInicio)).split(" ")[2]);
        $("#txtFechaFin_mantNS_Seg").val((convierteFormatoTimestamp(fechaFin)).split(" ")[0]);
        $("#txtHoraFin_mantNS_Seg").val((convierteFormatoTimestamp(fechaFin)).split(" ")[1] + " " + (convierteFormatoTimestamp(fechaFin)).split(" ")[2]);
        $("#txtObservacion_mantNS_Seg").val(observacion);

        saltoSiguiente("#txtTitulo_mantNS_Seg", "#txtDesc_mantNS_Seg");
        saltoSiguiente("#txtDesc_mantNS_Seg", "#txtFechaInicio_mantNS_Seg");
        saltoSiguiente("#txtFechaInicio_mantNS_Seg", "#txtHoraInicio_mantNS_Seg");
        saltoSiguiente("#txtHoraInicio_mantNS_Seg", "#txtFechaFin_mantNS_Seg");
        saltoSiguiente("#txtFechaInicio_mantNS_Seg", "#txtHoraFin_mantNS_Seg");
        saltoSiguiente("#txtHoraFin_mantNS_Seg", "#txtObservacion_mantNS_Seg");
        saltoSiguiente("#txtObservacion_mantNS_Seg", "#btnGuardarNotificacionSisgeco_Seg");
        console.log(sistemas);
        var sis = sistemas.split(",");
        if (sis[0] == "0") {
            mdch("#chk_seg_todos", true);
            mdch(".chkSistema_seg", true);
        } else {
            for (var i = 0; i <= sis.length; i++) {
                mdch("#chk_seg_sistema_" + sis[i], true);
            }
        }
    }
    $("#btnGuardarNotificacionSisgeco_Seg").click(function () {
        $("#txtSistemasConcatenados_seg").val(sistemas_seleccionados_NSD_Seg());
        var campos = [
            {
                id: "#txtTitulo_mantNS_Seg",
                descripcion: "TITULO"
            },
            {
                id: "#txtDesc_mantNS_Seg",
                descripcion: "DESCRIPCI&Oacute;N"
            },
            {
                id: "#txtFechaInicio_mantNS_Seg",
                descripcion: "FECHA_INICIO"
            },
            {
                id: "#txtHoraInicio_mantNS_Seg",
                descripcion: "HORA_INICIO"
            },
            {
                id: "#txtFechaFin_mantNS_Seg",
                descripcion: "FECHA_FIN"
            },
            {
                id: "#txtHoraFin_mantNS_Seg",
                descripcion: "HORA_FIN"
            },
            {
                id: "#txtSistemasConcatenados_seg",
                descripcion: "SISTEMA(S)"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length != 0) {
            $("#mensaMantDetaNotificacionesSisgeco_Seg").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            $("#dialog-guardarNotificacionSisgeco_Seg").dialog("open");
        }
    });
    crearDialogMensajeConfirmacion("#dialog-guardarNotificacionSisgeco_Seg", null,
            function () {
                actualizarNotificacionAjax_Seg($("#idFlujo_AdministrarNotificacionSisgeco_Seg").val());
                $("#dialog-guardarNotificacionSisgeco_Seg").dialog("close");
            },
            null,
            "&#191;Seguro que desea guardar la notificaci&oacute;n?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevaNotificacion_Seg", null,
            function () {
                cargaDinamicoComercial($("#idFlujo_AdministrarNotificacionSisgeco_Seg").val(), "accionNuevaNotificacionSisgeco_Seg", "#divDetTablaNotificacionSisgeco_Seg", null);
            },
            null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVA NOTIFICACI&Oacute;N ?");

    $("#btnNuevaNotificacionSisgeco_Seg").click(function () {
        $("#dialog-ConfirmaNuevaNotificacion_Seg").dialog("open");
    });

    function actualizarNotificacionAjax_Seg(urlflow) {
        var data = new Object();
        data.idNotificacionSisgeco = esn($.trim($("#txtIdNotificacionSisgeco_mantNS_Seg").val()));
        data.titulo = esn($.trim($("#txtTitulo_mantNS_Seg").val()));
        data.descripcion = $.trim($("#txtDesc_mantNS_Seg").val());
        data.fechaInicio = ($.trim($("#txtFechaInicio_mantNS_Seg").val()) + " " + $.trim($("#txtHoraInicio_mantNS_Seg").val())).toLowerCase();
        data.fechaFin = ($.trim($("#txtFechaFin_mantNS_Seg").val()) + " " + $.trim($("#txtHoraFin_mantNS_Seg").val())).toLowerCase();
        data.sistemas = esn($.trim($("#txtSistemasConcatenados_seg").val()));
        data.observacion = esn($.trim($("#txtObservacion_mantNS_Seg").val()));
        var isUpdate = $.trim($("#hddIdNotificacion_mantNS_Seg").val()).length > 0 ? true : false;
        data.isUpdate = isUpdate;
        ajaxGeneral("guardarNotificacionesSisgeco_Seg.htm", data, function () {
            $("#mensaMantDetaNotificacionesSisgeco_Seg").html("<span class='lbinfo'>Guardando...</span>");
            $("#btnGuardarNotificacionSisgeco_Seg").button('option', 'disabled', true);
            adcoui("#btnCancelarNotificacionSisgeco_Seg", false);
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {
                if (isUpdate) {
                    $("#mensaMantDetaNotificacionesSisgeco_Seg").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
                    gotoHead();
                    setTimeout(function () {
                        $("#btnGuardarNotificacionSisgeco_Seg").button('option', 'disabled', false);
                        cargaDinamicoComercial(urlflow, "atras", "#divDetTablaNotificacionSisgeco_Seg", null);
                    }, T_NORMAL);
                } else {
                    $("#mensaMantDetaNotificacionesSisgeco_Seg").html(msg);
                    gotoHead();
                }
            }, function (msg) {
                $("#mensaMantDetaNotificacionesSisgeco_Seg").html(msg);
                $("#btnGuardarNotificacionSisgeco_Seg").button("option", "disabled", false);
            }, function (msg) {
                $("#mensaMantDetaNotificacionesSisgeco_Seg").html(msg);
                $("#btnGuardarNotificacionSisgeco_Seg").button("option", "disabled", false);
            });
        }, function () {

        }, function () {
            adcoui("#btnCancelarNotificacionSisgeco_Seg", true);
        });
    }

    function sistemas_seleccionados_NSD_Seg() {
        var texto = "";
        var cantidad = 0;
        if ($("#chk_seg_todos").is(":checked")) {
            var texto = "0";
        } else {
            $(".chkSistema_seg").each(function (index, value) {
                if ($(this).is(":checked")) {
                    if (cantidad == 0) {
                        cantidad++;
                        texto = texto + $(this).val();
                    } else {
                        texto = texto + "," + $(this).val();
                    }
                }
            });
        }
        return ((texto == "") ? "" : texto);
    }

    $("#chk_seg_todos").on("change", function () {
        if (valch("#chk_seg_todos")) {
            mdch(".chkSistema_seg", true);
        } else {
            mdch(".chkSistema_seg", false);
        }
    });

    $(".chkSistema_seg").on("change", function () {
        if (!valch($(this))) {
            mdch("#chk_seg_todos", false);
        }
    });

</script>