/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_mac_autorizarRevertirFinalizarProcesoReclamo() {
    crearComponentesARFPR_MAC();
    asignarEventosARFPR_MAC();
    iniciarARFPR_MAC();
}

function crearComponentesARFPR_MAC() {
    $("#btnBuscarARFPR_MAC").button();
    estilizaBoton("#btnBuscarARFPR_MAC", BTN.BUSCAR);
    $("#btnAutorizarARFPR_MAC").button();
    estilizaBoton("#btnAutorizarARFPR_MAC", BTN.ACEPTAR);
    $("#btnCerrarARFPR_MAC").button();
    estilizaBoton("#btnCerrarARFPR_MAC", BTN.CANCELAR);
    $("#btnNuevoARFPR_MAC").button();
    estilizaBoton("#btnNuevoARFPR_MAC", BTN.NUEVO);

    crearDialogMensajeConfirmacion("#dialog-confirmarARFPR_MAC", null,
            function () {
                confirmarParametrosARFPR_MAC();
            },
            null, "&#191; DESEA AUTORIZAR LA REVERSI\xD3N DE LA FINALIZACI\xD3N DEL PROCESO DE RECLAMO?");

    crearDialogMensajeConfirmacion("#dialog-cancelarARFPR_MAC", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A AUTORIZAR REVERTIR FINALIZACI\xD3N DEL PROCESO DE RECLAMO?");
}

function asignarEventosARFPR_MAC() {

    $("#btnBuscarARFPR_MAC").click(function () {
        setMensaje("#mensajeARFPR_MAC", "", "");
        if ($("#txtIdCorrReclamoARFPR_MAC").val().length == 0) {
            setMensaje("#mensajeARFPR_MAC", "INGRESE N\xDAMERO DE RECLAMO", 3);
            $("#txtIdCorrReclamoARFPR_MAC").focus();
            return;
        } else {
            buscarReclamoParaAutorizarRevertirFinalizacion();
        }
    });
    $("#btnAutorizarARFPR_MAC").click(function () {
        evaluarConfirmacionParametrosARFPR_MAC();
    });

    $("#btnCerrarARFPR_MAC").click(function () {
        $("#dialog-cancelarARFPR_MAC").dialog("open");
    });

    $("#btnNuevoARFPR_MAC").click(function () {
        cargaDinamicoComercial($("#txtHFlujoARFPR_MAC").val(), 'recargar', '#divPadreARFPR_MAC');
    });

    saltoSiguiente("#txtIdCorrReclamoARFPR_MAC", "#btnBuscarARFPR_MAC", 'num');

    buscaEscogeSuministro({
        input: "#txtIdCorrReclamoARFPR_MAC",
        btn: "#btnBuscarARFPR_MAC"
    });


}

function buscarReclamoParaAutorizarRevertirFinalizacion() {
    var exito = false;
    ajaxGeneral("buscarReclamoParaAutorizarRevertirFinalizacion.htm", {
        numReclamo: $("#txtIdCorrReclamoARFPR_MAC").val()
    }, function () {
        limpiarDatosARFPR_MAC();
        setMensaje("#mensajeARFPR_MAC", "BUSCANDO RECLAMO...", 1);
        adcoui("#btnBuscarARFPR_MAC", false);
        adcoui("#btnAutorizarARFPR_MAC", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeARFPR_MAC").html(mensaje);
            var reclamo = JSON.parse(datare);
            llenarDatosARFPR_MAC(reclamo);
            exito = true;
            $("#txtMotivoARFPR_MAC").focus();
        }, function (mensaje) {
            $("#mensajeARFPR_MAC").html(mensaje);
        }, function (mensaje) {
            $("#mensajeARFPR_MAC").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeARFPR_MAC").html(mensaje);
        $("#txtIdCorrReclamoARFPR_MAC").focus();
    }, function () {
        adcoui("#btnBuscarARFPR_MAC", true);
        adcoui("#btnAutorizarARFPR_MAC", exito);
    });
}

function limpiarDatosARFPR_MAC() {
    $("#txtMotivoARFPR_MAC").val("");
    $(".txtLabel").html("");
    $("#txtHNidCorrReclamoARFPR_MAC").val("");

}

function iniciarARFPR_MAC() {
    $("#txtIdCorrReclamoARFPR_MAC").focus();
    adcoui("#btnAutorizarARFPR_MAC", false);
}

function llenarDatosARFPR_MAC(reclamo) {
    $("#lblNumReclamoARFPR_MAC").html($("#txtIdCorrReclamoARFPR_MAC").val());
    $("#lblFechaReclamoARFPR_MAC").html(new Date(reclamo.fechaReclamo.time).toLocaleDateString());
    $("#lblEstadoReclamoARFPR_MAC").html(reclamo.idEstadoReclamoT);
    $("#lblNumInscripcionARFPR_MAC").html(reclamo.numInscripcion);
    $("#lblTitularARFPR_MAC").html(reclamo.idTipoSolicitanteReclamo);
    $("#lblTipoReclamoARFPR_MAC").html(reclamo.idTipoReclamoT)
    $("#txtHNidCorrReclamoARFPR_MAC").val($("#txtIdCorrReclamoARFPR_MAC").val());
}

function evaluarConfirmacionParametrosARFPR_MAC() {
    var campos = [
        {
            id: "#txtMotivoARFPR_MAC",
            descripcion: "MOTIVO"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeARFPR_MAC").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarARFPR_MAC").dialog("open");
    }
}

function confirmarParametrosARFPR_MAC() {
       
    var exito = false;
    ajaxGeneral("autorizarReversionFinalizacionReclamo.htm", {
        numReclamo: $("#txtHNidCorrReclamoARFPR_MAC").val(),
        motivo: esn($("#txtMotivoARFPR_MAC").val())
    }, function () {
        setMensaje("#mensajeARFPR_MAC", "AUTORIZANDO LA REVERSI\xD3N DE LA FINALIZACI\xD3N DEL PROCESO DE RECLAMO", 1);
        adcoui("#btnBuscarARFPR_MAC", false);
        adcoui("#btnAutorizarARFPR_MAC", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeARFPR_MAC").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeARFPR_MAC").html(mensaje);
        }, function (mensaje) {
            $("#mensajeARFPR_MAC").html(mensaje);
        });
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeARFPR_MAC").html(mensaje);
    }, function () {
        $("#txtIdCorrReclamoARFPR_MAC").focus();
        adcoui("#btnBuscarARFPR_MAC", true);
        adcoui("#btnAutorizarARFPR_MAC", !exito);
    });
}
