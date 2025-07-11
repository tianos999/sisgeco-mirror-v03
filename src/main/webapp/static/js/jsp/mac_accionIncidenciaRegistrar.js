function inicializar_Mac_registrarAccionIncidencia(fechaActual) {

    saltoSiguiente("#txtNumIncidenciaBuscarAIR_Mac", "#btnBuscarIncidenciaAIR_Mac", 'num');
    saltoSiguiente("#txtAccionRealizadaAIR_Mac", "#txtfechaAccionRealizadaAIR_Mac");
    saltoSiguiente("#txtfechaAccionRealizadaAIR_Mac", "#btnRegistrarAccionIncidenciaAIR_Mac");

    limitarCajaTexto("#txtAccionRealizadaAIR_Mac", 100);

    $("#txtNumIncidenciaBuscarAIR_Mac").focus();
    setNoComillasJQ("#txtAccionRealizadaAIR_Mac");

    $("#btnRegistrarAccionIncidenciaAIR_Mac").button();
    estilizaBoton("#btnRegistrarAccionIncidenciaAIR_Mac", BTN.GUARDAR);
    $("#btnBuscarIncidenciaAIR_Mac").button();
    estilizaBoton("#btnBuscarIncidenciaAIR_Mac", BTN.BUSCAR);
    $("#btnNuevoAccionIncidenciaAIR_Mac").button();
    estilizaBoton("#btnRegistrarAccionIncidenciaAIR_Mac", BTN.NUEVO);

    $("#txtfechaAccionRealizadaAIR_Mac").datepicker({
        firstDay: 1,
        maxDate: fechaActual
    });
    deshabilitarAIR_Mac(true);

    crearDialogMensajeConfirmacion("#dialog-NuevoAccionIncidenciaAIR_Mac", null,
            function () {
                cargaDinamicoComercial($("#idFlujoAccionIncidencia_Mac").val(), "nuevoRegistrarAccionIncidencia", "#divPadreRegistrarAccionIncidenciaAIR_MAC");
            }, null, "&#191; DESEA REGISTRAR UNA NUEVA ACCI&Oacute;N?");

    crearDialogMensajeConfirmacion("#dialog-RegistrarAccionIncidenciaAIR_Mac", null,
            function () {
                registrarAccionIncidenciaAIR_MAC();
            }, null, "&#191; Est&aacute; Seguro de registrar la acci&oacute;n ?");

    deshabilitarDatosAIR_Mac(true);

    $("#btnNuevoAccionIncidenciaAIR_Mac").click(function () {
        $("#dialog-NuevoAccionIncidenciaAIR_Mac").dialog("open");
    });

    $("#btnRegistrarAccionIncidenciaAIR_Mac").click(function () {
        $("#mensajeAIR_Mac").text("");
        var comp_registrarAccionIncidencia = [
            {
                id: "#txtAccionRealizadaAIR_Mac",
                descripcion: "ACCION_REALIZADA"
            },
            {
                id: "#txtfechaAccionRealizadaAIR_Mac",
                descripcion: "FECHA_DE_ACCION_REALIZADA"
            }
        ];
        var mensaje = evaluarCamposVacios(comp_registrarAccionIncidencia);

        if ($.trim(mensaje).length != 0)
            $("#mensajeAIR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + " </span>");
        else {
            $("#mensajeAIR_Mac").html("");
            $("#dialog-RegistrarAccionIncidenciaAIR_Mac").dialog("open");
        }
    });
    $("#btnBuscarIncidenciaAIR_Mac").click(function () {
        $("#mensajeAIR_Mac").text("");
        limpiarAIR_Mac();
        if ($("#txtNumIncidenciaBuscarAIR_Mac").val() != '') {
            funcion_ajax_carga_datos_incidencia($("#txtNumIncidenciaBuscarAIR_Mac").val());
        } else {
            $("#mensajeAIR_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de INCIDENCIA</span>");
            $("#txtNumIncidenciaBuscarAIR_Mac").focus();
        }
    });
}

function funcion_ajax_carga_datos_incidencia(numIncidencia) {
    if ($.trim(numIncidencia).length < 1) {
        return;
    }
    ajaxGeneral("buscarDatosIncidencia.htm", {
        numIncidencia: numIncidencia
    }, function () {
        $("#btnBuscarIncidenciaAIR_Mac").blur();
        setMensaje("#mensajeAIR_Mac", "BUSCANDO...", 1);
        $("#btnBuscarIncidenciaAIR_Mac").button("option", "disabled", true);
        deshabilitarAIR_Mac(true);
    }, function (data) {
        ejecutarSuccessDefault(data,
                function (mensaje, datar) {
                    var datare = JSON.parse(datar);
                    $("#mensajeAIR_Mac").html(mensaje);
                    $("#txtNumIncidenciaAIR_Mac").val(numIncidencia);
                    $("#desIncidenciaAIR_Mac").val(datare.desIncidencia);
                    deshabilitarAIR_Mac(false);
                    $("#btnBuscarIncidenciaAIR_Mac").button("option", "disabled", false);
                    $("#txtAccionRealizadaAIR_Mac").focus();
                }, function (mensaje) {
            $("#mensajeAIR_Mac").html(mensaje);
            $("#txtNumIncidenciaBuscarAIR_Mac").focus();
            $("#btnBuscarIncidenciaAIR_Mac").button("option", "disabled", false);
        }, function (mensaje) {
            $("#mensajeAIR_Mac").html(mensaje);
            $("#btnBuscarIncidenciaAIR_Mac").button("option", "disabled", false);
        });
    },
            function () {
                $("#btnBuscarIncidenciaAIR_Mac").button('option', 'disabled', false);
            },
            function () {
                $("#btnBuscarIncidenciaAIR_Mac").button('option', 'disabled', false);
            });
}

function registrarAccionIncidenciaAIR_MAC() {
    var data = {
        numIncidencia: $("#txtNumIncidenciaAIR_Mac").val(),
        fechaAccionRealizada: $("#txtfechaAccionRealizadaAIR_Mac").val(),
        accionRealizada: $("#txtAccionRealizadaAIR_Mac").val(),
        incidenciaSolucionada: $("#chkIncidenciaSolucionadaAIR_MAC").is(":checked")
    };
    ajaxGeneral("registrarAccionIncidencia.htm", data, function () {
        adcoui("#btnRegistrarAccionIncidenciaAIR_Mac", false);
        adcoui("#btnBuscarIncidenciaAIR_Mac", false);
        setMensaje("#mensajeAIR_Mac", "REGISTRANDO ACCION DE INCIDENCIA...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeAIR_Mac").html(msg);
            $("#btnRegistrarAccionIncidenciaAIR_Mac").button("option", "disabled", true);
            $("#btnBuscarIncidenciaAIR_Mac").button("option", "disabled", true);
            $("#txtNumIncidenciaBuscarAIR_Mac").attr("disabled", true);
        }, function (msg) {
            setMensaje("#mensajeAIR_Mac", msg, 3);
            adcoui("#btnRegistrarAccionIncidenciaAIR_Mac", true);
        }, function (msg) {
            setMensaje("#mensajeAIR_Mac", msg, 3);
            adcoui("#btnRegistrarAccionIncidenciaAIR_Mac", true);
        });
    }, function (jqXHR, textStatus, errorThrown) {
        setMensaje("#mensajeAIR_Mac", errorThrown, 4);
        adcoui("#btnRegistrarAccionIncidenciaAIR_Mac", true);
        adcoui("#btnBuscarIncidenciaAIR_Mac", true);
    }, function () {
        $("#btnNuevoAccionIncidenciaAIR_Mac").focus();
    });
}


function deshabilitarAIR_Mac(valor) {
    $("#txtfechaAccionRealizadaAIR_Mac").attr("disabled", valor);
    $("#txtAccionRealizadaAIR_Mac").attr("disabled", valor);
    $("#btnRegistrarAccionIncidenciaAIR_Mac").button("option", "disabled", valor);
    $("#btnNuevoAccionIncidenciaAIR_Mac").button("option", "disabled", valor);
}
function deshabilitarDatosAIR_Mac(valor) {
    $("#txtNumIncidenciaAIR_Mac").attr("disabled", valor);
    $("#desIncidenciaAIR_Mac").attr("disabled", valor);
    $("#direccionIncidenciaAIR_Mac").attr("disabled", valor);
}

function limpiarAIR_Mac() {
    $("#divDataAPR_Mac input").val("");
    $("#txtfechaTareaRealizadaAPR_Mac").val("");
    $("#txtTareaAreaActualAPR_Mac").val("");
    $("#txtIdAreaSiguienteAPR_Mac").val("");
    $("#txtDescAreaSiguienteAPR_Mac").val("");
    $("#txtTareaAreaSiguienteAPR_Mac").val("");
    $("#txtfechaTareaRealizadaAPR_Mac").val("");
}