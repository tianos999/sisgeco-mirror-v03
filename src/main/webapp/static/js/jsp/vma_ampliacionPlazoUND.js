/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_ampliacion_plazos_vma() {
    crearComponentesAMP_VMA();
    asignarEventosAMP_VMA();
}

function crearComponentesAMP_VMA() {
    $("#btnBuscarAMP_VMA").button();
    estilizaBoton("#btnBuscarAMP_VMA", BTN.BUSCAR);
    $("#btnAutorizarAMP_VMA").button();
    estilizaBoton("#btnAutorizarAMP_VMA", BTN.ACEPTAR);
    $("#btnCerrarAMP_VMA").button();
    estilizaBoton("#btnCerrarAMP_VMA", BTN.CANCELAR);
    $("#btnNuevoAMP_VMA").button();
    estilizaBoton("#btnNuevoAMP_VMA", BTN.NUEVO);
    crearDialogMensajeConfirmacion("#dialog-confirmarAMP_VMA", null,
            function () {
                confirmarParametrosAMP_VMA();
            },
            null, "&#191; DESEA AMPLIAR LA FECHA DEL UND " + $("#lblNumUndAMP_VMA").html() + "?");

    crearDialogMensajeConfirmacion("#dialog-cancelarAMP_VMA", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A AMPLIACION DE PLAZO UND ?");
    $("#txtFechaAmpliacionAMP_VMA").datepicker({
        firstDay: 1,
        minDate: new Date()
    });
    $("#txtFechaAmpliacionAMP_VMA").mask("Mm/yyyy");
    $("#txtNumAsignacionAMP_VMA").focus();
    saltoSiguiente("#txtNumAsignacionAMP_VMA", "#btnBuscarAMP_VMA");
    saltoSiguiente("#txtFechaAmpliacionAMP_VMA", "#txtObservacionAMP_VMA");
    saltoSiguiente("#txtObservacionAMP_VMA", "#btnAutorizarAMP_VMA");
    adcoui("#btnAutorizarAMP_VMA", false);
}

function asignarEventosAMP_VMA() {

    $("#btnBuscarAMP_VMA").click(function () {
        setMensaje("#mensajeAMP_VMA", "", "");
        if ($("#txtNumAsignacionAMP_VMA").val().length == 0) {
            setMensaje("#mensajeAMP_VMA", "INGRESE N\xDAMERO DE DE ASIGNACION DE PLAZO", 3);
            $("#txtNumAsignacionAMP_VMA").focus();
            return;
        } else {
            buscarAmpliacionPlazoAMP_VMA();
        }
    });
    $("#btnAutorizarAMP_VMA").click(function () {
        evaluarConfirmacionParametrosAMP_VMA();
    });

    $("#btnCerrarAMP_VMA").click(function () {
        $("#dialog-cancelarAMP_VMA").dialog("open");
    });

    $("#btnNuevoAMP_VMA").click(function () {
        $("#txtNumAsignacionAMP_VMA").val("");
        $("#txtNumAsignacionAMP_VMA").focus();
        limpiarDatosAMP_VMA();
    });

    saltoSiguiente("#txtNumInformeTecAMP_VMA", "#btnBuscarAMP_VMA", 'num');

    buscaEscogeSuministro({
        input: "#txtNumInformeTecAMP_VMA",
        btn: "#btnBuscarAMP_VMA"
    });

    checkChangeAutoIncluyentes("#chkReciboAMP_VMA", "#chkActaAMP_VMA", false);
    checkChangeAutoIncluyentes("#chkReciboAMP_VMA", "#chkResolucionAMP_VMA", false, true); // SIEMPRE DEBE EDITARSE RECIBO CON ACTA Y RESOLUCION
    if ($("#chkActaAMP_VMA").click(function () { //No debe seleccionarse solo check recibos
        if (!$("#chkActaAMP_VMA").is(":checked"))
            $("#chkReciboAMP_VMA").attr("checked", false);
    }))
        ;

}

function buscarAmpliacionPlazoAMP_VMA() {
    var exito = false;
    ajaxGeneral("buscarAsignacionPlazoUnd.htm", {
        numAsignacionPlazo: $("#txtNumAsignacionAMP_VMA").val()
    }, function () {
        limpiarDatosAMP_VMA();
        setMensaje("#mensajeAMP_VMA", "BUSCANDO ASIGNACION DE PLAZO...", 1);
         adcoui("#btnBuscarAMP_VMA", false);
        $("#btnAutorizarAMP_VMA").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAMP_VMA").html(mensaje);
            var objeto = JSON.parse(datare);
            llenarDatosAMP_VMA(objeto);
            adcoui("#btnBuscarAMP_VMA", false);
            adcoui("#btnAutorizarAMP_VMA", true);
            adco("#txtNumAsignacionAMP_VMA", false);
            $("#txtFechaAmpliacionAMP_VMA").focus();
            console.log('a');
        }, function (mensaje) {
            $("#mensajeAMP_VMA").html(mensaje);
            $("#btnAutorizarAMP_VMA").button("option", "disabled", true);
            adcoui("#btnBuscarAMP_VMA", true);
            console.log('b');
        }, function (mensaje) {
            $("#mensajeAMP_VMA").html(mensaje);
            $("#btnAutorizarAMP_VMA").button("option", "disabled", true);
            console.log('c');
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAMP_VMA").html(mensaje);
        $("#btnAutorizarAMP_VMA").button("option", "disabled", true);
        console.log('1');
    }, function () {
        //adcoui("#btnBuscarAMP_VMA", false);
    });
}

function limpiarDatosAMP_VMA() {
    $(".fieldAPUND").html("");
    $("#txtFechaAmpliacionAMP_VMA").val("");
    $("#txtObservacionAMP_VMA").val("");
    setMensaje("#mensajeAMP_VMA", "INGRESE N&deg; DE ASIGNACION PLAZO", 1);
    adcoui("#btnAutorizarAMP_VMA", false);
    $("#txtHNumAmpliacionAMP_VMA").val("");
    adcoui("#btnBuscarAMP_VMA", true);
     adco("#txtNumAsignacionAMP_VMA", true);
}

function llenarDatosAMP_VMA(data) {
    var fecha = new Date(data.fechaNotificacion.time);
    $("#lblNumUndAMP_VMA").html(data.idCorrUsuarioPotencialVMA);
    $("#lblNumCartaAMP_VMA").html(data.numCarta);
    $("#lblFechaNotificacionAMP_VMA").html((new Date(data.fechaNotificacion.time)).toLocaleDateString());
    $("#lblFechaPlazoMaximoAMP_VMA").html((new Date(data.fechaPlazoMaximoNotificacion.time)).toLocaleDateString());
    $("#txtHNumAmpliacionAMP_VMA").val(data.idCorrUsuarioPotencialAmpliacionPlazos);
}

function evaluarConfirmacionParametrosAMP_VMA() {
    var campos = [
        {
            id: "#txtObservacionAMP_VMA",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeAMP_VMA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAMP_VMA").dialog("open");
    }
}

function confirmarParametrosAMP_VMA() {
    var exito = false;
    ajaxGeneral("ampliarPlazoUnd.htm", {
        id_corr_ampliacion_plazo_und: $("#txtHNumAmpliacionAMP_VMA").val(),
        fecha_ampliacion: $("#txtFechaAmpliacionAMP_VMA").val(),
        observacion_autorizacion: $("#txtObservacionAMP_VMA").val()
    }, function () {
        setMensaje("#mensajeAMP_VMA", "AMPLIANDO PLAZO...", 1);
        // adcoui("#btnBuscarAMP_VMA", false);
        adcoui("#btnAutorizarAMP_VMA", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAMP_VMA").html(mensaje);
             adcoui("#btnAutorizarAMP_VMA", false); 
        }, function (mensaje) {
            $("#mensajeAMP_VMA").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAMP_VMA").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAMP_VMA").html(mensaje);
    }, function () {
      //  adcoui("#btnBuscarAMP_VMA", true);
      //  adcoui("#btnAutorizarAMP_VMA", !exito);
    });
}

