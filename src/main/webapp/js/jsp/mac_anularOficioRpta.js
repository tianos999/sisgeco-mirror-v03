/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_anularOficioRpta() {
    crearComponentesAnularOR_Mac();
    asignarEventosAnularOR_Mac();
    iniciarAnularOR_Mac();
}

function crearComponentesAnularOR_Mac() {
    $("#btnBuscarAnularOR_Mac").button();
    estilizaBoton("#btnBuscarAnularOR_Mac", BTN.BUSCAR);
    $("#btnAnularAnularOR_Mac").button();
    estilizaBoton("#btnAnularAnularOR_Mac", BTN.ACEPTAR);
    $("#btnCerrarAnularOR_Mac").button();
    estilizaBoton("#btnCerrarAnularOR_Mac", BTN.CANCELAR);
    $("#btnNuevoAnularOR_Mac").button();
    estilizaBoton("#btnNuevoAnularOR_Mac", BTN.NUEVO);

    crearDialogMensajeConfirmacion("#dialog-confirmarAnularOR_Mac", null,
            function () {
                confirmarParametrosAnularOR_Mac();
            },
            null, "&#191; DESEA ANULAR OFICIO DE RESPUESTA ?");

    crearDialogMensajeConfirmacion("#dialog-cancelarAnularOR_Mac", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A ANULAR OFICIO DE RESPUESTA ?");
}

function asignarEventosAnularOR_Mac() {

    $("#btnBuscarAnularOR_Mac").click(function () {
        setMensaje("#mensajeAnularOR_Mac", "", "");
        if ($("#txtNumSolicitudAnularOR_Mac").val().length == 0) {
            setMensaje("#mensajeAnularOR_Mac", "INGRESE N\xDAMERO DE SOLICITUD", 3);
            $("#txtNumSolicitudAnularOR_Mac").focus();
            return;
        } else {
            buscarOficioRptaAnularOR_Mac();
        }
    });
    $("#btnAnularAnularOR_Mac").click(function () {
        evaluarConfirmacionParametrosAnularOR_Mac();
    });

    $("#btnCerrarAnularOR_Mac").click(function () {
        $("#dialog-cancelarAnularOR_Mac").dialog("open");
    });

    saltoSiguiente("#txtNumSolicitudAnularOR_Mac", "#btnBuscarAnularOR_Mac", 'num');
    saltoSiguiente("#txtObservacionAnularOR_Mac", "#btnAnularAnularOR_Mac");

    buscaEscogeDocumento({
        input: "#txtNumSolicitudAnularOR_Mac",
        btn: "#btnBuscarAnularOR_Mac",
        tipo: TIPO_DOC_BED.SOLICITUD
    });

    $("#txtNumSolicitudAnularOR_Mac").on("focus", function () {
        $("#txtNumSolicitudAnularOR_Mac").select();
    });

}
var oficioRptaAOR_Mac;

function buscarOficioRptaAnularOR_Mac() {
    var exito = false;
    ajaxGeneral("buscarOficioRptaParaAnularBySolicitud.htm", {
        numSolicitud: $("#txtNumSolicitudAnularOR_Mac").val()
    }, function () {
        limpiarDatosAnularOR_Mac();
        setMensaje("#mensajeAnularOR_Mac", "BUSCANDO OFICIO DE RESPUESTA DESDE SOLICITUD " + $("#txtNumSolicitudAnularOR_Mac").val() + " ...", 1);
        adcoui("#btnBuscarAnularOR_Mac", false);
        adcoui("#btnAnularAnularOR_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAnularOR_Mac").html(mensaje);
            var objetoOficio = JSON.parse(datare);
            oficioRptaAOR_Mac = objetoOficio;
            llenarDatosAnularOR_Mac(objetoOficio);
            exito = true;
            $("#txtObservacionAnularOR_Mac").focus();
        }, function (mensaje) {
            $("#mensajeAnularOR_Mac").html(mensaje);
            $("#txtNumSolicitudAnularOR_Mac").focus();
        }, function (mensaje) {
            $("#mensajeAnularOR_Mac").html(mensaje);
            $("#txtNumSolicitudAnularOR_Mac").focus();
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAnularOR_Mac").html(mensaje);
    }, function () {
        adcoui("#btnBuscarAnularOR_Mac", true);
        adcoui("#btnAnularAnularOR_Mac", exito);
    });
}

function limpiarDatosAnularOR_Mac() {
    $("#lblNumSolicitudAnularOR_Mac").html("");
    $("#lblServiciosAnularOR_Mac").html("");
    $("#lblFechaSolicitudAnularOR_Mac").html("");
    $("#lblEstadoSolicitudAnularOR_Mac").html("");
    $("#lblNumFactibilidadAnularOR_Mac").html("");
    $("#lblFechaOficioRptaAnularOR_Mac").html("");
    $("#lblFechaFactibilidadAnularOR_Mac").html("");
    $("#lblNumOficioRptaAnularOR_Mac").html("");
    $("#lblNumPreContratoAnularOR_Mac").html("");
    $("#lblFechaOficioRptaAnularOR_Mac").html("");
    $("#lblSolicitanteAnularOR_Mac").html("");
    $("#txtHNumOficioRptaAnularOR_Mac").val("");
    $("#lblAreaActualSolicitudAnularOR_Mac").html("");
    $("#txtObservacionAnularOR_Mac").val("");
}

function iniciarAnularOR_Mac() {
    $("#txtNumSolicitudAnularOR_Mac").focus();
    adcoui("#btnAnularAnularOR_Mac", false);
}

function llenarDatosAnularOR_Mac(objetoOficioRpta) {
    $("#lblNumSolicitudAnularOR_Mac").html($("#txtNumSolicitudAnularOR_Mac").val());
    $("#lblServiciosAnularOR_Mac").html(objetoOficioRpta.servicios);
    $("#lblFechaSolicitudAnularOR_Mac").html(objetoOficioRpta.fecha_solicitud);
    $("#lblEstadoSolicitudAnularOR_Mac").html(objetoOficioRpta.desc_estado_solicitud);
    $("#lblNumFactibilidadAnularOR_Mac").html(objetoOficioRpta.num_factibilidad);
    $("#lblFechaOficioRptaAnularOR_Mac").html(objetoOficioRpta.fecha_oficio);
    $("#lblFechaFactibilidadAnularOR_Mac").html(objetoOficioRpta.fecha_factibilidad);
    $("#lblNumOficioRptaAnularOR_Mac").html(objetoOficioRpta.oficio);
    $("#lblNumPreContratoAnularOR_Mac").html((objetoOficioRpta.contrato_pendiente == "0" ? "" : objetoOficioRpta.contrato_pendiente));
    $("#lblFechaOficioRptaAnularOR_Mac").html(objetoOficioRpta.fecha_oficio);
    $("#lblSolicitanteAnularOR_Mac").html(objetoOficioRpta.solicitante);
    $("#lblAreaActualSolicitudAnularOR_Mac").html(objetoOficioRpta.desc_area_actual_solicitud);
    $("#txtHNumOficioRptaAnularOR_Mac").val(objetoOficioRpta.oficio_numero);
}

function evaluarConfirmacionParametrosAnularOR_Mac() {
    var campos = [
        {
            id: "#txtObservacionAnularOR_Mac",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeAnularOR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAnularOR_Mac").dialog("open");
    }
}

function confirmarParametrosAnularOR_Mac() {
    var exito = false;
    ajaxGeneral("anularOficioRpta.htm", {
        numOficioRpta: $("#txtHNumOficioRptaAnularOR_Mac").val(),
        numLocalOficioRpta: $("#lblNumOficioRptaAnularOR_Mac").html().split("-")[0],
        anioOficioRpta: $("#lblNumOficioRptaAnularOR_Mac").html().split("-")[1],
        observacion: $("#txtObservacionAnularOR_Mac").val().toUpperCase(),
        numSolicitud: $("#lblNumSolicitudAnularOR_Mac").html()
    }, function () {
        setMensaje("#mensajeAnularOR_Mac", "ANULANDO OFICIO DE RESPUESTA " + $("#lblNumOficioRptaAnularOR_Mac").html() + " ...", 1);
        adcoui("#btnBuscarAnularOR_Mac", false);
        adcoui("#btnAnularAnularOR_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAnularOR_Mac").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeAnularOR_Mac").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAnularOR_Mac").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAnularOR_Mac").html(mensaje);
    }, function () {
        $("#txtNumSolicitudAnularOR_Mac").focus();
        adcoui("#btnBuscarAnularOR_Mac", true);
        adcoui("#btnAnularAnularOR_Mac", !exito);
    });
}
