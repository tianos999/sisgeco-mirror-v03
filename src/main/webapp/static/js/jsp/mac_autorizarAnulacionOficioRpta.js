/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_autorizarAnulacionOficioRpta() {
    crearComponentesAAOR_Mac();
    asignarEventosAAOR_Mac();
    iniciarAAOR_Mac();
}

function crearComponentesAAOR_Mac() {
    $("#btnBuscarAAOR_Mac").button();
    estilizaBoton("#btnBuscarAAOR_Mac", BTN.BUSCAR);
    $("#btnAutorizarAAOR_Mac").button();
    estilizaBoton("#btnAutorizarAAOR_Mac", BTN.ACEPTAR);
    $("#btnCerrarAAOR_Mac").button();
    estilizaBoton("#btnCerrarAAOR_Mac", BTN.CANCELAR);
    $("#btnNuevoAAOR_Mac").button();
    estilizaBoton("#btnNuevoAAOR_Mac", BTN.NUEVO);

    crearDialogMensajeConfirmacion("#dialog-confirmarAAOR_Mac", null,
            function () {
                confirmarParametrosAAOR_Mac();
            },
            null, "&#191; DESEA AUTORIZAR LA ANULACI\xD3N DE OFICIO DE RESPUESTA ?");

    crearDialogMensajeConfirmacion("#dialog-cancelarAAOR_Mac", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A AUTORIZAR ANULACI\xD3N DE OFICIO DE RESPUESTA ?");
}

function asignarEventosAAOR_Mac() {

    $("#btnBuscarAAOR_Mac").click(function () {
        setMensaje("#mensajeAAOR_Mac", "", "");
        if ($("#txtNumSolicitudAAOR_Mac").val().length == 0) {
            setMensaje("#mensajeAAOR_Mac", "INGRESE N\xDAMERO DE SOLICITUD", 3);
            $("#txtNumSolicitudAAOR_Mac").focus();
            return;
        } else {
            buscarOficioRptaAAOR_Mac();
        }
    });
    $("#btnAutorizarAAOR_Mac").click(function () {
        evaluarConfirmacionParametrosAAOR_Mac();
    });

    $("#btnCerrarAAOR_Mac").click(function () {
        $("#dialog-cancelarAAOR_Mac").dialog("open");
    });

    saltoSiguiente("#txtNumSolicitudAAOR_Mac", "#btnBuscarAAOR_Mac", 'num');
    saltoSiguiente("#txtObservacionAAOR_Mac", "#btnAutorizarAAOR_Mac");

    buscaEscogeDocumento({
        input: "#txtNumSolicitudAAOR_Mac",
        btn: "#btnBuscarAAOR_Mac",
        tipo: TIPO_DOC_BED.SOLICITUD
    });

    $("#txtNumSolicitudAAOR_Mac").on("focus", function () {
        $("#txtNumSolicitudAAOR_Mac").select();
    });

}
var oficioRptaAOR_Mac;

function buscarOficioRptaAAOR_Mac() {
    var exito = false;
    ajaxGeneral("buscarOficioRptaBySolicitudParaAutorizarAnulacion.htm", {
        numSolicitud: $("#txtNumSolicitudAAOR_Mac").val()
    }, function () {
        limpiarDatosAAOR_Mac();
        setMensaje("#mensajeAAOR_Mac", "BUSCANDO OFICIO DE RESPUESTA DESDE SOLICITUD " + $("#txtNumSolicitudAAOR_Mac").val() + " ...", 1);
        adcoui("#btnBuscarAAOR_Mac", false);
        adcoui("#btnAutorizarAAOR_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAAOR_Mac").html(mensaje);
            var objetoOficio = JSON.parse(datare);
            oficioRptaAOR_Mac = objetoOficio;
            llenarDatosAAOR_Mac(objetoOficio);
            exito = true;
            $("#txtObservacionAAOR_Mac").focus();
        }, function (mensaje) {
            $("#mensajeAAOR_Mac").html(mensaje);
            $("#txtNumSolicitudAAOR_Mac").focus();
        }, function (mensaje) {
            $("#mensajeAAOR_Mac").html(mensaje);
            $("#txtNumSolicitudAAOR_Mac").focus();
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAAOR_Mac").html(mensaje);
    }, function () {
        adcoui("#btnBuscarAAOR_Mac", true);
        adcoui("#btnAutorizarAAOR_Mac", exito);
    });
}

function limpiarDatosAAOR_Mac() {
    $("#lblNumSolicitudAAOR_Mac").html("");
    $("#lblServiciosAAOR_Mac").html("");
    $("#lblFechaSolicitudAAOR_Mac").html("");
    $("#lblEstadoSolicitudAAOR_Mac").html("");
    $("#lblNumFactibilidadAAOR_Mac").html("");
    $("#lblFechaOficioRptaAAOR_Mac").html("");
    $("#lblFechaFactibilidadAAOR_Mac").html("");
    $("#lblNumOficioRptaAAOR_Mac").html("");
    $("#lblNumPreContratoAAOR_Mac").html("");
    $("#lblFechaOficioRptaAAOR_Mac").html("");
    $("#lblSolicitanteAAOR_Mac").html("");
    $("#txtHNumOficioRptaAAOR_Mac").val("");
    $("#lblAreaActualSolicitudAAOR_Mac").html("");
    $("#txtObservacionAAOR_Mac").val("");
}

function iniciarAAOR_Mac() {
    $("#txtNumSolicitudAAOR_Mac").focus();
    adcoui("#btnAutorizarAAOR_Mac", false);
}

function llenarDatosAAOR_Mac(objetoOficioRpta) {
    $("#lblNumSolicitudAAOR_Mac").html($("#txtNumSolicitudAAOR_Mac").val());
    $("#lblServiciosAAOR_Mac").html(objetoOficioRpta.servicios);
    $("#lblFechaSolicitudAAOR_Mac").html(objetoOficioRpta.fecha_solicitud);
    $("#lblEstadoSolicitudAAOR_Mac").html(objetoOficioRpta.desc_estado_solicitud);
    $("#lblNumFactibilidadAAOR_Mac").html(objetoOficioRpta.num_factibilidad);
    $("#lblFechaOficioRptaAAOR_Mac").html(objetoOficioRpta.fecha_oficio);
    $("#lblFechaFactibilidadAAOR_Mac").html(objetoOficioRpta.fecha_factibilidad);
    $("#lblNumOficioRptaAAOR_Mac").html(objetoOficioRpta.oficio);
    $("#lblNumPreContratoAAOR_Mac").html((objetoOficioRpta.contrato_pendiente == "0" ? "" : objetoOficioRpta.contrato_pendiente));
    $("#lblFechaOficioRptaAAOR_Mac").html(objetoOficioRpta.fecha_oficio);
    $("#lblSolicitanteAAOR_Mac").html(objetoOficioRpta.solicitante);
    $("#lblAreaActualSolicitudAAOR_Mac").html(objetoOficioRpta.desc_area_actual_solicitud);
    $("#txtHNumOficioRptaAAOR_Mac").val(objetoOficioRpta.oficio_numero);
    $("#txtHFlagSolicitudCambioTitularAAOR_Mac").val(objetoOficioRpta.flag_solicitud_cambio_titular);
}

function evaluarConfirmacionParametrosAAOR_Mac() {
    var campos = [
        {
            id: "#txtObservacionAAOR_Mac",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeAAOR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAAOR_Mac").dialog("open");
    }
}

function confirmarParametrosAAOR_Mac() {
    var exito = false;
    ajaxGeneral("autorizarAnulacionOficioRpta.htm", {
        numOficioRpta: $("#txtHNumOficioRptaAAOR_Mac").val(),
        numLocalOficioRpta: $("#lblNumOficioRptaAAOR_Mac").html().split("-")[0],
        anioOficioRpta: $("#lblNumOficioRptaAAOR_Mac").html().split("-")[1],
        observacion: $("#txtObservacionAAOR_Mac").val().toUpperCase(),
        numSolicitud: $("#lblNumSolicitudAAOR_Mac").html(),
        flagSolicitudCambioTitular: $("#txtHFlagSolicitudCambioTitularAAOR_Mac").html()
    }, function () {
        setMensaje("#mensajeAAOR_Mac", "AUTORIZANDO LA ANULACI\xD3N...", 1);
        adcoui("#btnBuscarAAOR_Mac", false);
        adcoui("#btnAutorizarAAOR_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAAOR_Mac").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeAAOR_Mac").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAAOR_Mac").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAAOR_Mac").html(mensaje);
    }, function () {
        $("#txtNumSolicitudAAOR_Mac").focus();
        adcoui("#btnBuscarAAOR_Mac", true);
        adcoui("#btnAutorizarAAOR_Mac", !exito);
    });
}
