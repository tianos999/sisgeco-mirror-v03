/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_eliminarReclamo() {
    crearComponentesER_MAC();
    asignarEventosER_MAC();
    iniciarER_MAC();
}

function crearComponentesER_MAC() {
    $("#btnBuscarER_MAC").button();
    estilizaBoton("#btnBuscarER_MAC", BTN.BUSCAR);
    $("#btnEliminarER_MAC").button();
    estilizaBoton("#btnEliminarER_MAC", BTN.ACEPTAR);
    $("#btnCerrarER_MAC").button();
    estilizaBoton("#btnCerrarER_MAC", BTN.CANCELAR);
    $("#btnNuevoER_MAC").button();
    estilizaBoton("#btnNuevoER_MAC", BTN.NUEVO);

    crearDialogMensajeConfirmacion("#dialog-confirmarER_MAC", null,
            function () {
                confirmarParametrosER_MAC();
            },
            null, "&#191; DESEA ELIMINAR EL RECLAMO RECLAMO?");

    crearDialogMensajeConfirmacion("#dialog-cancelarER_MAC", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A ELIMINAR RECLAMO?");
}

function asignarEventosER_MAC() {

    $("#btnBuscarER_MAC").click(function () {
        setMensaje("#mensajeER_MAC", "", "");
        if ($("#txtIdCorrReclamoER_MAC").val().length == 0) {
            setMensaje("#mensajeER_MAC", "INGRESE N\xDAMERO DE RECLAMO", 3);
            $("#txtIdCorrReclamoER_MAC").focus();
            return;
        } else {
            buscarAutorizacionReclamoEliminar();
        }
    });
    $("#btnEliminarER_MAC").click(function () {
        evaluarConfirmacionParametrosER_MAC();
    });

    $("#btnCerrarER_MAC").click(function () {
        $("#dialog-cancelarER_MAC").dialog("open");
    });

    $("#btnNuevoER_MAC").click(function () {
        cargaDinamicoComercial($("#txtHFlujoER_MAC").val(), 'recargar', '#divPadreER_MAC');
    });

    saltoSiguiente("#txtIdCorrReclamoER_MAC", "#btnBuscarER_MAC", 'num');

    buscaEscogeSuministro({
        input: "#txtIdCorrReclamoER_MAC",
        btn: "#btnBuscarER_MAC"
    });


}

function buscarAutorizacionReclamoEliminar() {
    var exito = false;
    ajaxGeneral("buscarAutorizacionReclamoEliminar.htm", {
        numReclamo: $("#txtIdCorrReclamoER_MAC").val()
    }, function () {
        limpiarDatosER_MAC();
        setMensaje("#mensajeER_MAC", "BUSCANDO RECLAMO...", 1);
        adcoui("#btnBuscarER_MAC", false);
        adcoui("#btnEliminarER_MAC", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeER_MAC").html(mensaje);
            var reclamo = JSON.parse(datare);
            llenarDatosER_MAC(reclamo);
            exito = true;
        }, function (mensaje) {
            $("#mensajeER_MAC").html(mensaje);
        }, function (mensaje) {
            $("#mensajeER_MAC").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeER_MAC").html(mensaje);
    }, function () {
        adcoui("#btnBuscarER_MAC", true);
        adcoui("#btnEliminarER_MAC", exito);
        $("#txtIdCorrReclamoER_MAC").focus();
    });
}

function limpiarDatosER_MAC() {
    $("#txtMotivoER_MAC").val("");
    $(".txtLabel").html("");
    $("#txtHNidCorrReclamoER_MAC").val("");

}

function iniciarER_MAC() {
    $("#txtIdCorrReclamoER_MAC").focus();
    adcoui("#btnEliminarER_MAC", false);
}

function llenarDatosER_MAC(reclamo) {
    $("#lblNumReclamoER_MAC").html($("#txtIdCorrReclamoER_MAC").val());
    $("#lblFechaReclamoER_MAC").html(new Date(reclamo.fechaReclamo.time).toLocaleDateString());
    $("#lblEstadoReclamoER_MAC").html(reclamo.idEstadoReclamoT);
    $("#lblNumInscripcionER_MAC").html(reclamo.numInscripcion);
    $("#lblTitularER_MAC").html(reclamo.idTipoSolicitanteReclamo);
    $("#lblTipoReclamoER_MAC").html(reclamo.idTipoReclamoT)
    $("#txtHNidCorrReclamoER_MAC").val($("#txtIdCorrReclamoER_MAC").val());
}

function evaluarConfirmacionParametrosER_MAC() {
    var campos = [
        {
            id: "#txtMotivoER_MAC",
            descripcion: "MOTIVO"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeER_MAC").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarER_MAC").dialog("open");
    }
}

function confirmarParametrosER_MAC() {
       
    var exito = false;
    ajaxGeneral("eliminarReclamo.htm", {
        numReclamo: $("#txtHNidCorrReclamoER_MAC").val(),
        motivo: esn($("#txtMotivoER_MAC").val())
    }, function () {
        setMensaje("#mensajeER_MAC", "ELIMINANDO RECLAMO...", 1);
        adcoui("#btnBuscarER_MAC", false);
        adcoui("#btnEliminarER_MAC", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeER_MAC").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeER_MAC").html(mensaje);
        }, function (mensaje) {
            $("#mensajeER_MAC").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeER_MAC").html(mensaje);
    }, function () {
        $("#txtIdCorrReclamoER_MAC").focus();
        adcoui("#btnBuscarER_MAC", true);
        adcoui("#btnEliminarER_MAC", !exito);
    });
}
