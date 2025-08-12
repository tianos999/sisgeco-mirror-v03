/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_autorizarEliminarRevertirReclamo() {
    crearComponentesAER_MAC();
    asignarEventosAER_MAC();
    iniciarAER_MAC();
}

function crearComponentesAER_MAC() {
    $("#btnBuscarAER_MAC").button();
    estilizaBoton("#btnBuscarAER_MAC", BTN.BUSCAR);
    $("#btnAutorizarAER_MAC").button();
    estilizaBoton("#btnAutorizarAER_MAC", BTN.ACEPTAR);
    $("#btnCerrarAER_MAC").button();
    estilizaBoton("#btnCerrarAER_MAC", BTN.CANCELAR);
    $("#btnNuevoAER_MAC").button();
    estilizaBoton("#btnNuevoAER_MAC", BTN.NUEVO);

    crearDialogMensajeConfirmacion("#dialog-confirmarAER_MAC", null,
            function () {
                confirmarParametrosAER_MAC();
            },
            null, "&#191; DESEA AUTORIZAR LA ELIMINACION DEL RECLAMO?");

    crearDialogMensajeConfirmacion("#dialog-cancelarAER_MAC", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A AUTORIZAR ELIMINAR RECLAMO?");
}

function asignarEventosAER_MAC() {

    $("#btnBuscarAER_MAC").click(function () {
        setMensaje("#mensajeAER_MAC", "", "");
        if ($("#txtIdCorrReclamoAER_MAC").val().length == 0) {
            setMensaje("#mensajeAER_MAC", "INGRESE N\xDAMERO DE RECLAMO", 3);
            $("#txtIdCorrReclamoAER_MAC").focus();
            return;
        } else {
            buscarReclamoEliminar();
        }
    });
    $("#btnAutorizarAER_MAC").click(function () {
        evaluarConfirmacionParametrosAER_MAC();
    });

    $("#btnCerrarAER_MAC").click(function () {
        $("#dialog-cancelarAER_MAC").dialog("open");
    });

    $("#btnNuevoAER_MAC").click(function () {
        cargaDinamicoComercial($("#txtHFlujoAER_MAC").val(), 'recargar', '#divPadreAER_MAC');
    });

    saltoSiguiente("#txtIdCorrReclamoAER_MAC", "#btnBuscarAER_MAC", 'num');

    buscaEscogeSuministro({
        input: "#txtIdCorrReclamoAER_MAC",
        btn: "#btnBuscarAER_MAC"
    });


}

function buscarReclamoEliminar() {
    var exito = false;
    ajaxGeneral("buscarReclamoEliminar.htm", {
        numReclamo: $("#txtIdCorrReclamoAER_MAC").val()
    }, function () {
        limpiarDatosAER_MAC();
        setMensaje("#mensajeAER_MAC", "BUSCANDO RECLAMO...", 1);
        adcoui("#btnBuscarAER_MAC", false);
        adcoui("#btnAutorizarAER_MAC", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAER_MAC").html(mensaje);
            var reclamo = JSON.parse(datare);
            llenarDatosAER_MAC(reclamo);
            exito = true;
        }, function (mensaje) {
            $("#mensajeAER_MAC").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAER_MAC").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAER_MAC").html(mensaje);
    }, function () {
        adcoui("#btnBuscarAER_MAC", true);
        adcoui("#btnAutorizarAER_MAC", exito);
        $("#txtIdCorrReclamoAER_MAC").focus();
    });
}

function limpiarDatosAER_MAC() {
    $("#txtMotivoAER_MAC").val("");
    $(".txtLabel").html("");
    $("#txtHNidCorrReclamoAER_MAC").val("");

}

function iniciarAER_MAC() {
    $("#txtIdCorrReclamoAER_MAC").focus();
    adcoui("#btnAutorizarAER_MAC", false);
}

function llenarDatosAER_MAC(reclamo) {
    $("#lblNumReclamoAER_MAC").html($("#txtIdCorrReclamoAER_MAC").val());
    $("#lblFechaReclamoAER_MAC").html(new Date(reclamo.fechaReclamo.time).toLocaleDateString());
    $("#lblEstadoReclamoAER_MAC").html(reclamo.idEstadoReclamoT);
    $("#lblNumInscripcionAER_MAC").html(reclamo.numInscripcion);
    $("#lblTitularAER_MAC").html(reclamo.idTipoSolicitanteReclamo);
    $("#lblTipoReclamoAER_MAC").html(reclamo.idTipoReclamoT)
    $("#txtHNidCorrReclamoAER_MAC").val($("#txtIdCorrReclamoAER_MAC").val());
}

function evaluarConfirmacionParametrosAER_MAC() {
    var campos = [
        {
            id: "#txtMotivoAER_MAC",
            descripcion: "MOTIVO"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeAER_MAC").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAER_MAC").dialog("open");
    }
}

function confirmarParametrosAER_MAC() {
       
    var exito = false;
    ajaxGeneral("autorizarReclamoEliminar.htm", {
        numReclamo: $("#txtHNidCorrReclamoAER_MAC").val(),
        motivo: esn($("#txtMotivoAER_MAC").val())
    }, function () {
        setMensaje("#mensajeAER_MAC", "AUTORIZANDO LA ELIMINACION DEL RECLAMO", 1);
        adcoui("#btnBuscarAER_MAC", false);
        adcoui("#btnAutorizarAER_MAC", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAER_MAC").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeAER_MAC").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAER_MAC").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAER_MAC").html(mensaje);
    }, function () {
        $("#txtIdCorrReclamoAER_MAC").focus();
        adcoui("#btnBuscarAER_MAC", true);
        adcoui("#btnAutorizarAER_MAC", !exito);
    });
}
