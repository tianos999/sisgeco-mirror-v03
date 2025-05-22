function iniciar_rec_modificarAfiliacionDebitoAutomatico() {
    crearComponentesMADA_Rec();
    asignarEventosMADA_Rec();
    iniciarMADA_Rec();
}

function crearComponentesMADA_Rec() {
    $("#btnBuscarAfiliacionMADA_Rec").button();
    estilizaBoton("#btnBuscarAfiliacionMADA_Rec", BTN.BUSCAR);
    $("#btnGuardarMADA_Rec").button();
    estilizaBoton("#btnGuardarMADA_Rec", BTN.ACEPTAR);
    $("#btnCerrarMADA_Rec").button();
    estilizaBoton("#btnCerrarMADA_Rec", BTN.CANCELAR);
    
    crearDialogMensajeConfirmacion("#dialog-confirmarMADA_Rec", null,
            function () {
                confirmarParametrosMADA_Rec();
            },
            null, "&#191; DESEA MODIFICAR LA AFILIACI\xD3N A D\xC9BITO AUTOM\xC1TICO?");

    crearDialogMensajeConfirmacion("#dialog-cancelarMADA_Rec", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A MODIFICAR AFILIACI\xD3N A D\xC9BITO AUTOM\xC1TICO?");
}
function confirmarParametrosMADA_Rec() {
    var exito = false;

    ajaxGeneral("actualizarAfiliacionDebitoAutomatico.htm", {
        idCorrAfiliacion: $("#txtHNumAfiliacionMADA_Rec").val(),
        flagDesafiliacion: valch("#chkDesafiliarMADA_Rec"),
        descripcionDesafiliacion: $("#txtDescripcionDesafiliacionMADA_Rec").val().toUpperCase(),
        diaPago: ($("#txtDiaPagoMADA_Rec").val() != $("#txtHDiaPagoMADA_Rec").val() ? $("#txtDiaPagoMADA_Rec").val() : null),
        montoMaximo: ($("#txtMontoMaximoMADA_Rec").val() != $("#txtHMontoMaximoMADA_Rec").val() ? $("#txtMontoMaximoMADA_Rec").val() : null),
        celular: ($("#txtCelularMADA_Rec").val() != $("#txtHCelularMADA_Rec").val() ? $("#txtCelularMADA_Rec").val() : null),
        correo: ($("#txtCorreoMADA_Rec").val() != $("#txtHCorreoMADA_Rec").val() ? $("#txtCorreoMADA_Rec").val() : null)
    }, function () {
        setMensaje("#mensajeMADA_Rec", "ACTUALIZANDO AFILIACI\xD3N A D\xC9BITO AUTOM\xC1TICO...", 1);
        adcoui("#btnBuscarAfiliacionMADA_Rec", false);
        adcoui("#btnGuardarMADA_Rec", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeMADA_Rec").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeMADA_Rec").html(mensaje);
        }, function (mensaje) {
            $("#mensajeMADA_Rec").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeMADA_Rec").html(mensaje);
    }, function () {
        adcoui("#btnBuscarAfiliacionMADA_Rec", true);
        adcoui("#btnGuardarMADA_Rec", !exito);
        $("#txtSuministroMADA_Rec").focus();
    });
}
function iniciarMADA_Rec() {
    $("#txtSuministroMADA_Rec").focus();
    adcoui("#btnGuardarMADA_Rec", false);
    mdch("#chkDesafiliarMADA_Rec", false);
    $("#tdMotivoDesafiliacionMADA_Rec").hide();
}

function asignarEventosMADA_Rec() {
    saltoSiguiente("#txtSuministroMADA_Rec", "#btnBuscarAfiliacionMADA_Rec", "num");
    $("#btnBuscarAfiliacionMADA_Rec").click(function () {
        buscarAfiliacionMADA_Rec();
    });

    $("#btnGuardarMADA_Rec").click(function () {
        if (!hayCamposObligatoriosVaciosMADA_Rec()) {
            $("#dialog-confirmarMADA_Rec").dialog("open");
        }
    });

    $("#btnCerrarMADA_Rec").click(function () {
        $("#dialog-cancelarMADA_Rec").dialog("open");
    });

    $("#chkDesafiliarMADA_Rec").change(function () {
        if ($(this).is(":checked")) {
            $("#tdMotivoDesafiliacionMADA_Rec").show();
            $("#txtDescripcionDesafiliacionMADA_Rec").focus();
        } else {
            $("#tdMotivoDesafiliacionMADA_Rec").hide();
        }
        habilitarCampoEdicionAfiliacionMADA_Rec(!$(this).is(":checked"));
    });

    saltoSiguiente("#txtDiaPagoMADA_Rec", "#txtMontoMaximoMADA_Rec", 'num');
    saltoSiguiente("#txtMontoMaximoMADA_Rec", "#txtCelularMADA_Rec", 'num');
    saltoSiguiente("#txtCelularMADA_Rec", "#txtCorreoMADA_Rec", 'num');
    saltoSiguiente("#txtCorreoMADA_Rec", "#btnGuardarMADA_Rec", null, null, function () {
        if (!valida_email($("#txtCorreoMADA_Rec").val())) {
            $("#mensajeMADA_Rec").html("<span class='lbFracaso' >CORREO NO V\xC1LIDO</span>")
            $("#txtCorreoMADA_Rec").select();
            $("#txtCorreoMADA_Rec").focus();
        } else {
            setMensaje("#mensajeMADA_Rec", "", MSG.INFO);
        }
    });
    saltoSiguiente("#txtDescripcionDesafiliacionMADA_Rec", "#btnGuardarMADA_Rec");
}

function bloquearComponentesMADA_Rec(modo) {
    adco("#txtSuministroMADA_Rec", modo);
    adcoui("#btnBuscarAfiliacionMADA_Rec", modo);
}
function buscarAfiliacionMADA_Rec() {
    if (!hayCamposVaciosBusqMADA_Rec()) {
        var numInscripcion = $("#txtSuministroMADA_Rec").val();
        var exito = false;
        ajaxGeneral("buscarAfiliadoDebitoAutomatico.htm", {
            numInscripcion: numInscripcion
        }, function () {
            setMensaje("#mensajeMADA_Rec", "BUSCANDO AFILIACI\xD3N A D\xC9BITO AUTOM\xC1TICO DE SUMINISTRO " + numInscripcion + ". ESPERE POR FAVOR...", MSG.INFO);
            adcoui("#btnBuscarAfiliacionMADA_Rec", false);
            adcoui("#btnGuardarMADA_Rec", false);
            limpiarDatosAfiliacionMADA_Rec();
            habilitarCampoEdicionAfiliacionMADA_Rec(false);
            $("#tdMotivoDesafiliacionMADA_Rec").hide();
            mdch("#chkDesafiliarMADA_Rec", false);
        }, function (data) {
            ejecutarSuccessDefault(data, function (mensaje, datar) {
                var data = JSON.parse(datar);
                llenarDatosAfiliacionMADA_Rec(data);
                habilitarCampoEdicionAfiliacionMADA_Rec(true);
                $("#txtDiaPagoMADA_Rec").focus();
                setMensaje("#mensajeMADA_Rec", mensaje, MSG.INFO2);
                exito = true;
            }, function (mensaje) {
                setMensaje("#mensajeMADA_Rec", mensaje, MSG.FRACASO);
            }, function (mensaje) {
                setMensaje("#mensajeMADA_Rec", mensaje, MSG.EXCEPTION);
            });
        }, function () {
        }, function () {
            adcoui("#btnBuscarAfiliacionMADA_Rec", true);
            adcoui("#btnGuardarMADA_Rec", exito);
            if (exito) {
                $("#txtIdTipoPagoMADA_Rec").focus();
            } else {
                $("#txtSuministroMADA_Rec").focus();
            }
        });
    }
}

function hayCamposVaciosBusqMADA_Rec() {
    var compMADA_Rec = [
        {
            id: "#txtSuministroMADA_Rec",
            descripcion: "SUMINISTRO"
        }
    ];
    var mensaje = evaluarCamposVacios(compMADA_Rec);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeMADA_Rec", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function limpiarDatosAfiliacionMADA_Rec() {
    $(".datosAfiliacionMADA_Rec").val("");
    $("#txtDescripcionDesafiliacionMADA_Rec").val("");
    $("#txtHNumAfiliacionMADA_Rec").val("");
}

function llenarDatosAfiliacionMADA_Rec(afiliacion) {
    $("#txtHNumAfiliacionMADA_Rec").val(afiliacion.idCorrAfiliadoPagoProgramadoVisanet);
    $("#txtNumInscripcionMADA_Rec").val(afiliacion.numInscripcion);
    $("#txtDiaPagoMADA_Rec").val(afiliacion.diaPago);
    $("#txtHDiaPagoMADA_Rec").val(afiliacion.diaPago);
    $("#txtTarjetaAfiliadaMADA_Rec").val(afiliacion.numeroTarjeta);
    $("#txtMontoMaximoMADA_Rec").val(afiliacion.montoMaximo);
    $("#txtHMontoMaximoMADA_Rec").val(afiliacion.montoMaximo);
    $("#txtClienteMADA_Rec").val(afiliacion.descTipoDocumentoTarjetahabienteT + " " + afiliacion.idDocumentoTarjetahabiente + " - " + afiliacion.apellidoPaternoTarjetahabiente + " " + afiliacion.apellidoMaternoTarjetahabiente + " " + afiliacion.nombreTarjetahabiente);
    $("#txtVencimientoTarjetaMADA_Rec").val(afiliacion.vencimientoTarjeta);
    $("#txtCelularMADA_Rec").val(afiliacion.celularTarjetahabiente);
    $("#txtHCelularMADA_Rec").val(afiliacion.celularTarjetahabiente);
    $("#txtCorreoMADA_Rec").val(afiliacion.correoTarjetahabiente);
    $("#txtHCorreoMADA_Rec").val(afiliacion.correoTarjetahabiente);
    $("#txtFechaAfiliacionMADA_Rec").val(afiliacion.fechaAlta);
}


function habilitarCampoEdicionAfiliacionMADA_Rec(valor) {
    if (valor) {
        $("#txtDiaPagoMADA_Rec").removeClass("txtLabel");
        $("#txtMontoMaximoMADA_Rec").removeClass("txtLabel");
        $("#txtCelularMADA_Rec").removeClass("txtLabel");
        $("#txtCorreoMADA_Rec").removeClass("txtLabel");
    } else {
        $("#txtDiaPagoMADA_Rec").addClass("txtLabel");
        $("#txtMontoMaximoMADA_Rec").addClass("txtLabel");
        $("#txtCelularMADA_Rec").addClass("txtLabel");
        $("#txtCorreoMADA_Rec").addClass("txtLabel");
    }
    adco("#txtDiaPagoMADA_Rec", valor);
    adco("#txtMontoMaximoMADA_Rec", valor);
    adco("#txtCelularMADA_Rec", valor);
    adco("#txtCorreoMADA_Rec", valor);
}

function hayCamposObligatoriosVaciosMADA_Rec() {
    setMensaje("#mensajeMADA_Rec", "", MSG.INFO2);
    var componentes = [];
    if (valch("#chkDesafiliarMADA_Rec")) {//Desafiliacion
        componentes.push({
            id: "#txtDescripcionDesafiliacionMADA_Rec",
            descripcion: "DESCRIPCI\xD3N"
        });
        var mensaje = evaluarCamposVacios(componentes);
        if (isNotVacio(mensaje)) {
            setMensaje("#mensajeMADA_Rec", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
            return true;
        }
        return false;
    } else {//Modificacion
        if ($("#txtDiaPagoMADA_Rec").val() != $("#txtHDiaPagoMADA_Rec").val() && !($("#txtDiaPagoMADA_Rec").val() > 0 && $("#txtDiaPagoMADA_Rec").val() < 32)) {//Dia de Pago
            setMensaje("#mensajeMADA_Rec", "INGRESE D\xCDA DE D\xC9BITO V\xC1LIDO (ENTRE 1 Y 31)", MSG.FRACASO);
            $("#txtDiaPagoMADA_Rec").select();
            $("#txtDiaPagoMADA_Rec").focus();
            return true;
        }
        if ($("#txtMontoMaximoMADA_Rec").val() != $("#txtHMontoMaximoMADA_Rec").val() && !($("#txtMontoMaximoMADA_Rec").val() > 0)) {//Monto Maximo
            setMensaje("#mensajeMADA_Rec", "INGRESE MONTO M\xC1XIMO DE PAGO V\xC1LIDO", MSG.FRACASO);
            $("#txtMontoMaximoMADA_Rec").select();
            $("#txtMontoMaximoMADA_Rec").focus();
            return true;
        }
        if ($("#txtCelularMADA_Rec").val() != $("#txtHCelularMADA_Rec").val() && !($("#txtCelularMADA_Rec").val() > 0)) {//Numero de celular
            setMensaje("#mensajeMADA_Rec", "INGRESE N\xDAMERO DE CELULAR V\xC1LIDO", MSG.FRACASO);
            $("#txtCelularMADA_Rec").select();
            $("#txtCelularMADA_Rec").focus();
            return true;
        }
        if ($("#txtCorreoMADA_Rec").val() != $("#txtHCorreoMADA_Rec").val() && !valida_email($("#txtCorreoMADA_Rec").val())) {//Dia de Pago
            setMensaje("#mensajeMADA_Rec", "INGRESE CORREO V\xC1LIDO", MSG.FRACASO);
            $("#txtCorreoMADA_Rec").select();
            $("#txtCorreoMADA_Rec").focus();
            return true;
        }
        if ($("#txtDiaPagoMADA_Rec").val() == $("#txtHDiaPagoMADA_Rec").val() &&
                $("#txtMontoMaximoMADA_Rec").val() == $("#txtHMontoMaximoMADA_Rec").val() &&
                $("#txtCelularMADA_Rec").val() == $("#txtHCelularMADA_Rec").val() &&
                $("#txtCorreoMADA_Rec").val() == $("#txtHCorreoMADA_Rec").val()
                ) {//Dia de Pago
            setMensaje("#mensajeMADA_Rec", "NO SE DETECTARON CAMBIOS", MSG.FRACASO);
            return true;
        }
        return false;
    }
}