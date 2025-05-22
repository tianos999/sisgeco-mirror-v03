/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_cat_autorizarAnulacionFactibilidad() {
    crearComponentesAAF_Cat();
    asignarEventosAAF_Cat();
    iniciarAAF_Cat();
}

function crearComponentesAAF_Cat() {
    $("#btnBuscarAAF_Cat").button();
    estilizaBoton("#btnBuscarAAF_Cat", BTN.BUSCAR);
    $("#btnAutorizarAAF_Cat").button();
    estilizaBoton("#btnAutorizarAAF_Cat", BTN.ACEPTAR);
    $("#btnCerrarAAF_Cat").button();
    estilizaBoton("#btnCerrarAAF_Cat", BTN.CANCELAR);
    $("#btnNuevoAAF_Cat").button();
    estilizaBoton("#btnNuevoAAF_Cat", BTN.NUEVO);

    crearDialogMensajeConfirmacion("#dialog-confirmarAAF_Cat", null,
            function () {
                confirmarParametrosAAF_Cat();
            },
            null, "&#191; DESEA AUTORIZAR LA ANULACI\xD3N DE FACTIBILIDAD ?");

    crearDialogMensajeConfirmacion("#dialog-cancelarAAF_Cat", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A AUTORIZAR ANULACI\xD3N DE FACTIBILIDAD ?");
}

function asignarEventosAAF_Cat() {

    $("#btnBuscarAAF_Cat").click(function () {
        setMensaje("#mensajeAAF_Cat", "", "");
        if ($("#txtNumSolicitudAAF_Cat").val().length == 0) {
            setMensaje("#mensajeAAF_Cat", "INGRESE N\xDAMERO DE DOCUMENTO", 3);
            $("#txtNumSolicitudAAF_Cat").focus();
            return;
        } else {
            buscarFactibilidadAAF_Cat();
        }
    });
    $("#btnAutorizarAAF_Cat").click(function () {
        evaluarConfirmacionParametrosAAF_Cat();
    });

    $("#btnCerrarAAF_Cat").click(function () {
        $("#dialog-cancelarAAF_Cat").dialog("open");
    });

    saltoSiguiente("#txtNumSolicitudAAF_Cat", "#btnBuscarAAF_Cat", 'num');
    saltoSiguiente("#txtObservacionAAF_Cat", "#btnAutorizarAAF_Cat");

    buscaEscogeDocumento({
        input: "#txtNumSolicitudAAF_Cat",
        btn: "#btnBuscarAAF_Cat",
        tipo: TIPO_DOC_BED.SOLICITUD
    });

    $("#txtNumSolicitudAAF_Cat").on("focus", function () {
        $("#txtNumSolicitudAAF_Cat").select();
    });

}

function buscarFactibilidadAAF_Cat() {
    var exito = false;
    ajaxGeneral("buscarFactibilidadBySolicitud.htm", {
        numSolicitud: $("#txtNumSolicitudAAF_Cat").val()
    }, function () {
        limpiarDatosAAF_Cat();
        setMensaje("#mensajeAAF_Cat", "BUSCANDO FACTIBILIDAD DESDE SOLICITUD " + $("#txtNumSolicitudAAF_Cat").val() + " ...", 1);
        adcoui("#btnBuscarAAF_Cat", false);
        adcoui("#btnAutorizarAAF_Cat", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAAF_Cat").html(mensaje);
            var objetoFactibilidad = JSON.parse(datare);
            llenarDatosAAF_Cat(objetoFactibilidad);
            exito = true;
            $("#txtObservacionAAF_Cat").focus();
        }, function (mensaje) {
            $("#mensajeAAF_Cat").html(mensaje);
            $("#txtNumSolicitudAAF_Cat").focus();
        }, function (mensaje) {
            $("#mensajeAAF_Cat").html(mensaje);
            $("#txtNumSolicitudAAF_Cat").focus();
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAAF_Cat").html(mensaje);
    }, function () {
        adcoui("#btnBuscarAAF_Cat", true);
        adcoui("#btnAutorizarAAF_Cat", exito);
    });
}

function limpiarDatosAAF_Cat() {
    $("#lblNumSolicitudAAF_Cat").html("");
    $("#lblServiciosAAF_Cat").html("");
    $("#lblFechaSolicitudAAF_Cat").html("");
    $("#lblEstadoSolicitudAAF_Cat").html("");
    $("#lblNumFactibilidadAAF_Cat").html("");
    $("#lblFechaFactibilidadAAF_Cat").html("");
    $("#lblSolicitanteAAF_Cat").html("");
    $("#lblSuministroAAF_Cat").html("");
    $("#lblAreaActualSolicitudAAF_Cat").html("");
    $("#txtObservacionAAF_Cat").val("");
}

function iniciarAAF_Cat() {
    $("#txtNumSolicitudAAF_Cat").focus();
    adcoui("#btnAutorizarAAF_Cat", false);
}

function llenarDatosAAF_Cat(objetoFactibilidad) {
    $("#lblNumSolicitudAAF_Cat").html($("#txtNumSolicitudAAF_Cat").val());
    $("#lblServiciosAAF_Cat").html(objetoFactibilidad.servicios);
    $("#lblFechaSolicitudAAF_Cat").html(objetoFactibilidad.fecha_solicitud);
    $("#lblEstadoSolicitudAAF_Cat").html(objetoFactibilidad.desc_estado_solicitud);
    $("#lblNumFactibilidadAAF_Cat").html(objetoFactibilidad.num_factibilidad);
    $("#lblFechaFactibilidadAAF_Cat").html(objetoFactibilidad.fecha_factibilidad);
    $("#lblSolicitanteAAF_Cat").html(objetoFactibilidad.solicitante);
    $("#lblSuministroAAF_Cat").html((objetoFactibilidad.num_inscripcion == "0") ? ("") : (objetoFactibilidad.num_inscripcion));
    $("#lblAreaActualSolicitudAAF_Cat").html(objetoFactibilidad.desc_area_actual_solicitud);
}

function evaluarConfirmacionParametrosAAF_Cat() {
    var campos = [
        {
            id: "#txtObservacionAAF_Cat",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeAAF_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAAF_Cat").dialog("open");
    }
}

function confirmarParametrosAAF_Cat() {
    var exito = false;
    ajaxGeneral("autorizarAnulacionFactibilidad.htm", {
        numFactibilidad: $("#lblNumFactibilidadAAF_Cat").html(),
        numSolicitud: $("#lblNumSolicitudAAF_Cat").html(),
        observacion: $("#txtObservacionAAF_Cat").val().toUpperCase()
    }, function () {
        setMensaje("#mensajeAAF_Cat", "AUTORIZANDO LA ANULACI\xD3N...", 1);
        adcoui("#btnBuscarAAF_Cat", false);
        adcoui("#btnAutorizarAAF_Cat", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAAF_Cat").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeAAF_Cat").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAAF_Cat").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAAF_Cat").html(mensaje);
    }, function () {
        adcoui("#btnBuscarAAF_Cat", true);
        adcoui("#btnAutorizarAAF_Cat", !exito);
        $("#txtNumSolicitudAAF_Cat").focus();
    });
}
