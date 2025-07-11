/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_ope_autorizarEdicionFichaEcoeficiencia() {
    crearComponentesAEFE_ECO();
    asignarEventosAEFE_ECO();
    iniciarAEFE_ECO();
}

function crearComponentesAEFE_ECO() {
    $("#btnBuscarAEFE_ECO").button();
    estilizaBoton("#btnBuscarAEFE_ECO", BTN.BUSCAR);
    $("#btnAutorizarAEFE_ECO").button();
    estilizaBoton("#btnAutorizarAEFE_ECO", BTN.ACEPTAR);
    $("#btnCerrarAEFE_ECO").button();
    estilizaBoton("#btnCerrarAEFE_ECO", BTN.CANCELAR);
    $("#btnNuevoAEFE_ECO").button();
    estilizaBoton("#btnNuevoAEFE_ECO", BTN.NUEVO);
    crearDialogMensajeConfirmacion("#dialog-confirmarAEFE_ECO", null,
            function () {
                confirmarParametrosAEFE_ECO();
            },
            null, "&#191; DESEA AUTORIZAR EDICION DE LA FICHA ECOEFICIENCIA ?");

    crearDialogMensajeConfirmacion("#dialog-cancelarAEFE_ECO", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A AUTORIZAR EDICI\xD3N DE FICHA ECOEFICIENCIA ?");
}

function asignarEventosAEFE_ECO() {

    $("#btnBuscarAEFE_ECO").click(function () {
        setMensaje("#mensajeAEFE_ECO", "", "");
        if ($("#txtNumFichaAEFE_ECO").val().length == 0) {
            setMensaje("#mensajeAEFE_ECO", "INGRESE N\xDAMERO DE FICHA ECOEFICIENCIA", 3);
            $("#txtNumFichaAEFE_ECO").focus();
            return;
        } else {
            buscarAutorizacionFichaEcoeficenciaAEFE_ECO();
        }
    });
    $("#btnAutorizarAEFE_ECO").click(function () {
        evaluarConfirmacionParametrosAEFE_ECO();
    });

    $("#btnCerrarAEFE_ECO").click(function () {
        $("#dialog-cancelarAEFE_ECO").dialog("open");
    });

    $("#btnNuevoAEFE_ECO").click(function () {
        cargaDinamicoComercial($("#txtHFlujoAEFE_ECO").val(), 'recargar', '#divPadreAEFE_ECO');
    });

    saltoSiguiente("#txtNumInformeTecAEFE_ECO", "#btnBuscarAEFE_ECO", 'num');

    buscaEscogeSuministro({
        input: "#txtNumInformeTecAEFE_ECO",
        btn: "#btnBuscarAEFE_ECO"
    });

    checkChangeAutoIncluyentes("#chkReciboAEFE_ECO", "#chkActaAEFE_ECO", false);
    checkChangeAutoIncluyentes("#chkReciboAEFE_ECO", "#chkResolucionAEFE_ECO", false, true); // SIEMPRE DEBE EDITARSE RECIBO CON ACTA Y RESOLUCION
    if ($("#chkActaAEFE_ECO").click(function () { //No debe seleccionarse solo check recibos
        if (!$("#chkActaAEFE_ECO").is(":checked"))
            $("#chkReciboAEFE_ECO").attr("checked", false);
    }))
        ;

}

function buscarAutorizacionFichaEcoeficenciaAEFE_ECO() {
    var exito = false;
    ajaxGeneral("buscarAutorizacionFichaEcoeficencia.htm", {
        id_corr_ficha_ecoeficiencia: $("#txtNumFichaAEFE_ECO").val()
    }, function () {
        limpiarDatosAEFE_ECO();
        setMensaje("#mensajeAEFE_ECO", "BUSCANDO FICHA ECOEFICIENCIA...", 1);
        adcoui("#btnBuscarAEFE_ECO", false);
        $("#btnAutorizarAEFE_ECO").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAEFE_ECO").html(mensaje);
            var objetoFicha = JSON.parse(datare);
            llenarDatosAEFE_ECO(objetoFicha);
        }, function (mensaje) {
            $("#mensajeAEFE_ECO").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAEFE_ECO").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAEFE_ECO").html(mensaje);
    }, function () {
        adcoui("#btnBuscarAEFE_ECO", false);
        adcoui("#btnAutorizarAEFE_ECO", true);
        $("#txtNumInformeTecAEFE_ECO").focus();
    });
}

function limpiarDatosAEFE_ECO() {
    $("#lblNumFichaAEFE_ECO").html("");
    $("#lblMesAnioAEFE_ECO").html("");
    $("#lblResponsableAEFE_ECO").html("");
    $("#lblFechaRegistroAEFE_ECO").html("");
    $("#txtObservacionAEFE_ECO").val("");
}

function iniciarAEFE_ECO() {
    $("#txtNumInformeTecAEFE_ECO").focus();
    adcoui("#btnAutorizarAEFE_ECO", false);

}

function llenarDatosAEFE_ECO(objetoInforme) {
    $("#lblNumFichaAEFE_ECO").html(objetoInforme.idCorrFichaEcoeficiencia);
    $("#lblMesAnioAEFE_ECO").html(objetoInforme.mes + "-" + objetoInforme.anio);
    $("#lblResponsableAEFE_ECO").html(objetoInforme.nombreResponsable);
    $("#lblFechaRegistroAEFE_ECO").html(objetoInforme.fechaRegistro.substring(0, 10));
}

function evaluarConfirmacionParametrosAEFE_ECO() {
    var campos = [
        {
            id: "#txtObservacionAEFE_ECO",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeAEFE_ECO").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAEFE_ECO").dialog("open");
    }
}

function confirmarParametrosAEFE_ECO() {
    var exito = false;
    ajaxGeneral("autorizarEdicionFichaEcoeficiencia.htm", {
        id_corr_ficha_ecoeficiencia: $("#lblNumFichaAEFE_ECO").html(),
        observacion_autorizacion: $("#txtObservacionAEFE_ECO").val()
    }, function () {
        setMensaje("#mensajeAEFE_ECO", "AUTORIZANDO LA EDICI\xD3N...", 1);
        adcoui("#btnBuscarAEFE_ECO", false);
        adcoui("#btnAutorizarAEFE_ECO", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAEFE_ECO").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeAEFE_ECO").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAEFE_ECO").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAEFE_ECO").html(mensaje);
    }, function () {
        $("#txtNumInformeTecAEFE_ECO").focus();
        adcoui("#btnBuscarAEFE_ECO", true);
        adcoui("#btnAutorizarAEFE_ECO", !exito);
    });
}

