/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_cat_anularFactibilidad() {
    crearComponentesAnularFact_Cat();
    asignarEventosAnularFact_Cat();
    iniciarAnularFact_Cat();
}

function crearComponentesAnularFact_Cat() {
    $("#btnBuscarAnularFact_Cat").button();
    estilizaBoton("#btnBuscarAnularFact_Cat", BTN.BUSCAR);
    $("#btnAnularAnularFact_Cat").button();
    estilizaBoton("#btnAnularAnularFact_Cat", BTN.ACEPTAR);
    $("#btnCerrarAnularFact_Cat").button();
    estilizaBoton("#btnCerrarAnularFact_Cat", BTN.CANCELAR);
    $("#btnNuevoAnularFact_Cat").button();
    estilizaBoton("#btnNuevoAnularFact_Cat", BTN.NUEVO);

    crearDialogMensajeConfirmacion("#dialog-confirmarAnularFact_Cat", null,
            function () {
                confirmarParametrosAnularFact_Cat();
            },
            null, "&#191; DESEA ANULAR FACTIBILIDAD ?");

    crearDialogMensajeConfirmacion("#dialog-cancelarAnularFact_Cat", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A ANULAR FACTIBILIDAD ?");
}

function asignarEventosAnularFact_Cat() {

    $("#btnBuscarAnularFact_Cat").click(function () {
        setMensaje("#mensajeAnularFact_Cat", "", "");
        if ($("#txtNumSolicitudAnularFact_Cat").val().length == 0) {
            setMensaje("#mensajeAnularFact_Cat", "INGRESE N\xDAMERO DE DOCUMENTO", 3);
            $("#txtNumSolicitudAnularFact_Cat").focus();
            return;
        } else {
            buscarFactibilidadAnularFact_Cat();
        }
    });
    $("#btnAnularAnularFact_Cat").click(function () {
        evaluarConfirmacionParametrosAnularFact_Cat();
    });

    $("#btnCerrarAnularFact_Cat").click(function () {
        $("#dialog-cancelarAnularFact_Cat").dialog("open");
    });

    saltoSiguiente("#txtNumSolicitudAnularFact_Cat", "#btnBuscarAnularFact_Cat", 'num');
    saltoSiguiente("#txtObservacionAnularFact_Cat", "#btnAnularAnularFact_Cat");

    buscaEscogeDocumento({
        input: "#txtNumSolicitudAnularFact_Cat",
        btn: "#btnBuscarAnularFact_Cat",
        tipo: TIPO_DOC_BED.SOLICITUD
    });

    $("#txtNumSolicitudAnularFact_Cat").on("focus", function () {
        $("#txtNumSolicitudAnularFact_Cat").select();
    });

}

function buscarFactibilidadAnularFact_Cat() {
    var exito = false;
    ajaxGeneral("buscarFactibilidadParaAnularBySolicitud.htm", {
        numSolicitud: $("#txtNumSolicitudAnularFact_Cat").val()
    }, function () {
        limpiarDatosAnularFact_Cat();
        setMensaje("#mensajeAnularFact_Cat", "BUSCANDO FACTIBILIDAD DESDE SOLICITUD " + $("#txtNumSolicitudAnularFact_Cat").val() + " ...", 1);
        adcoui("#btnBuscarAnularFact_Cat", false);
        adcoui("#btnAnularAnularFact_Cat", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAnularFact_Cat").html(mensaje);
            var objetoFactibilidad = JSON.parse(datare);
            llenarDatosAnularFact_Cat(objetoFactibilidad);
            exito = true;
            $("#txtObservacionAnularFact_Cat").focus();
        }, function (mensaje) {
            $("#mensajeAnularFact_Cat").html(mensaje);
            $("#txtNumSolicitudAnularFact_Cat").focus();
        }, function (mensaje) {
            $("#mensajeAnularFact_Cat").html(mensaje);
            $("#txtNumSolicitudAnularFact_Cat").focus();
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAnularFact_Cat").html(mensaje);
    }, function () {
        adcoui("#btnBuscarAnularFact_Cat", true);
        adcoui("#btnAnularAnularFact_Cat", exito);
    });
}

function limpiarDatosAnularFact_Cat() {
    $("#lblNumSolicitudAnularFact_Cat").html("");
    $("#lblServiciosAnularFact_Cat").html("");
    $("#lblFechaSolicitudAnularFact_Cat").html("");
    $("#lblEstadoSolicitudAnularFact_Cat").html("");
    $("#lblNumFactibilidadAnularFact_Cat").html("");
    $("#lblFechaFactibilidadAnularFact_Cat").html("");
    $("#lblSolicitanteAnularFact_Cat").html("");
    $("#lblSuministroAnularFact_Cat").html("");
    $("#lblAreaActualSolicitudAnularFact_Cat").html("");
    $("#txtObservacionAnularFact_Cat").val("");
}

function iniciarAnularFact_Cat() {
    $("#txtNumSolicitudAnularFact_Cat").focus();
    adcoui("#btnAnularAnularFact_Cat", false);
}

function llenarDatosAnularFact_Cat(objetoFactibilidad) {
    $("#lblNumSolicitudAnularFact_Cat").html($("#txtNumSolicitudAnularFact_Cat").val());
    $("#lblServiciosAnularFact_Cat").html(objetoFactibilidad.servicios);
    $("#lblFechaSolicitudAnularFact_Cat").html(objetoFactibilidad.fecha_solicitud);
    $("#lblEstadoSolicitudAnularFact_Cat").html(objetoFactibilidad.desc_estado_solicitud);
    $("#lblNumFactibilidadAnularFact_Cat").html(objetoFactibilidad.num_factibilidad);
    $("#lblFechaFactibilidadAnularFact_Cat").html(objetoFactibilidad.fecha_factibilidad);
    $("#lblSolicitanteAnularFact_Cat").html(objetoFactibilidad.solicitante);
    $("#lblSuministroAnularFact_Cat").html((objetoFactibilidad.num_inscripcion == "0") ? ("") : (objetoFactibilidad.num_inscripcion));
    $("#lblAreaActualSolicitudAnularFact_Cat").html(objetoFactibilidad.desc_area_actual_solicitud);
}

function evaluarConfirmacionParametrosAnularFact_Cat() {
    var campos = [
        {
            id: "#txtObservacionAnularFact_Cat",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeAnularFact_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAnularFact_Cat").dialog("open");
    }
}

function confirmarParametrosAnularFact_Cat() {
    var exito = false;
    ajaxGeneral("anularFactibilidad.htm", {
        numFactibilidad: $("#lblNumFactibilidadAnularFact_Cat").html(),
        numSolicitud: $("#lblNumSolicitudAnularFact_Cat").html(),
        observacion: $("#txtObservacionAnularFact_Cat").val().toUpperCase()
    }, function () {
        setMensaje("#mensajeAnularFact_Cat", "ANULANDO FACTIBILIDAD " + $("#lblNumFactibilidadAnularFact_Cat").html() + " ...", 1);
        adcoui("#btnBuscarAnularFact_Cat", false);
        adcoui("#btnAnularAnularFact_Cat", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAnularFact_Cat").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeAnularFact_Cat").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAnularFact_Cat").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAnularFact_Cat").html(mensaje);
    }, function () {
        console.log("error");
        $("#txtNumSolicitudAnularFact_Cat").focus();
        adcoui("#btnBuscarAnularFact_Cat", true);
        adcoui("#btnAnularAnularFact_Cat", !exito);
    });
}
