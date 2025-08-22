function inicializar_fac_actualizarAfiliacionesVisanet() {
    crearComponentesAAVPP_Fac();
    asignarEventosAAVPP_Fac();
    iniciarAAVPP_Fac();
}

function iniciarAAVPP_Fac() {
    adcoui("#btnAfiliarConTokenAAVPP_Fac", true);
    adcoui("#btnActualizarAfiliacionesAAVPP_Fac", true);
    adcoui("#btnCalcularEnviarCargosAAVPP_Fac", true);
    adcoui("#btnActualizarAfiliacionesAAVPP_Fac", true);
    adcoui("#btnPagarSuministrosAAVPP_Fac", true);
    gotoHead();
}

function crearComponentesAAVPP_Fac() {
    $("#btnAfiliarConTokenAAVPP_Fac").button();
    estilizaBoton("#btnAfiliarConTokenAAVPP_Fac", BTN.ACEPTAR);
    $("#btnActualizarAfiliacionesAAVPP_Fac").button();
    estilizaBoton("#btnActualizarAfiliacionesAAVPP_Fac", BTN.ACEPTAR);
    $("#btnCalcularEnviarCargosAAVPP_Fac").button();
    estilizaBoton("#btnCalcularEnviarCargosAAVPP_Fac", BTN.ACEPTAR);
    $("#btnPagarSuministrosAAVPP_Fac").button();
    estilizaBoton("#btnPagarSuministrosAAVPP_Fac", BTN.ACEPTAR);
    $("#btnPagarSuministrosAAVPP_Fac").button();
    estilizaBoton("#btnPagarSuministrosAAVPP_Fac", BTN.ACEPTAR);

    crearDialogMensajeConfirmacion("#dialog-afiliarConTokenAAVPP_Fac", null, function () {
        afiliarConTokenAAVPP_Fac();
    }, null, "\xBFEST\xC1 ESTA SEGURO DE AFILIAR CON TOKEN \x3F");

    crearDialogMensajeConfirmacion("#dialog-actualizarAfiliacionesAAVPP_Fac", null, function () {
        actualizarAfiliacionesAAVPP_Fac();
    }, null, "\xBFEST\xC1 SEGURO DE ACTUALIZAR AFILIACIONES \x3F");
    crearDialogMensajeConfirmacion("#dialog-calcularEnviarCargosAAVPP_Fac", null, function () {
        calcularEnviarCargosAAVPP_Fac();
    }, null, "\xBFEST\xC1 SEGURO DE CALCULAR Y ENVIAR CARGOS \x3F");
    crearDialogMensajeConfirmacion("#dialog-pagarSuministrosAAVPP_Fac", null, function () {
        pagarSuministrosAAVPP_Fac();
    }, null, "\xBFEST\xC1 PAGAR SUMINISTROS \x3F");
    
}

function asignarEventosAAVPP_Fac() {
    
    $("#btnAfiliarConTokenAAVPP_Fac").click(function () {
        $("#dialog-afiliarConTokenAAVPP_Fac").dialog("open");
    });

    $("#btnActualizarAfiliacionesAAVPP_Fac").click(function () {
        $("#dialog-actualizarAfiliacionesAAVPP_Fac").dialog("open");
    });

    $("#btnCalcularEnviarCargosAAVPP_Fac").click(function () {
        $("#dialog-calcularEnviarCargosAAVPP_Fac").dialog("open");
    });

    $("#btnPagarSuministrosAAVPP_Fac").click(function () {
        $("#dialog-pagarSuministrosAAVPP_Fac").dialog("open");
    });
}

function actualizarAfiliacionesAAVPP_Fac() {
    var exito = false;
    ajaxGeneral("actualizarAfiliacionesPagoProgramado.htm", {},
            function () {
                setMensaje("#mensajeAAVPP_Fac", "ACTUALIZANDO AFILIACIONES, ESPERE POR FAVOR...", MSG.INFO);
                adcoui("#btnActualizarAfiliacionesAAVPP_Fac", false);
                bloqueaContenedor($("#divPadreAAVPP_Fac"));
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
//                    var datar = JSON.parse(data);
                    setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.INFO2);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.EXCEPTION);
        });
    }, function () {
        desbloqueaContenedor($("#divPadreAAVPP_Fac"));
    }, function () {
        adcoui("#btnActualizarAfiliacionesAAVPP_Fac", true);
        desbloqueaContenedor($("#divPadreAAVPP_Fac"));
    });
}

//Trabajando aqui
function afiliarConTokenAAVPP_Fac() {
    var exito = false;
    ajaxGeneral("afiliarConTokenPagoProgramado.htm", {},
            function () {
                setMensaje("#mensajeAAVPP_Fac", "AFILIANDO CON TOKEN, ESPERE POR FAVOR...", MSG.INFO);
                adcoui("#btnAfiliarConTokenAAVPP_Fac", false);
                bloqueaContenedor($("#divPadreAAVPP_Fac"));
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    var datar = JSON.parse(data);
                    openTokenizacionVisanet(datar.idPedido, datar.sessionKey, datar.merchantId, datar.userToken);
                    setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.INFO2);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.EXCEPTION);
        });
    }, function () {
        desbloqueaContenedor($("#divPadreAAVPP_Fac"));
    }, function () {
        adcoui("#btnAfiliarConTokenAAVPP_Fac", true);
        desbloqueaContenedor($("#divPadreAAVPP_Fac"));
    });
}

function calcularEnviarCargosAAVPP_Fac() {
    var exito = false;
    ajaxGeneral("creacionCargosPagoProgramado.htm", {},
            function () {
                setMensaje("#mensajeAAVPP_Fac", "CREANDO CARGOS, ESPERE POR FAVOR...", MSG.INFO);
                adcoui("#btnCalcularEnviarCargosAAVPP_Fac", false);
                bloqueaContenedor($("#divPadreAAVPP_Fac"));
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
//                    var datar = JSON.parse(data);
                    setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.INFO2);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.EXCEPTION);
        });
    }, function () {
        desbloqueaContenedor($("#divPadreAAVPP_Fac"));
    }, function () {
        adcoui("#btnCalcularEnviarCargosAAVPP_Fac", true);
        desbloqueaContenedor($("#divPadreAAVPP_Fac"));
    });
}

function pagarSuministrosAAVPP_Fac() {
    var exito = false;
    ajaxGeneral("pagarSuministrosPagoProgramado.htm", {},
            function () {
                setMensaje("#mensajeAAVPP_Fac", "PAGANDO SUMINISTROS, ESPERE POR FAVOR...", MSG.INFO);
                adcoui("#btnPagarSuministrosAAVPP_Fac", false);
                bloqueaContenedor($("#divPadreAAVPP_Fac"));
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
//                    var datar = JSON.parse(data);
                    setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.INFO2);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeAAVPP_Fac", mensaje, MSG.EXCEPTION);
        });
    }, function () {
        desbloqueaContenedor($("#divPadreAAVPP_Fac"));
    }, function () {
        adcoui("#btnPagarSuministrosAAVPP_Fac", true);
        desbloqueaContenedor($("#divPadreAAVPP_Fac"));
    });
}

function openTokenizacionVisanet(idPedido, sessionKey, merchantId, userToken) {
    VisanetCheckout.configure({
        sessiontoken: sessionKey,
        channel: 'paycard',
        merchantid: merchantId,
        formbuttoncolor: '#28b62c',
        merchantname: 'EPS SEDACUSCO S.A.',
        purchasenumber: idPedido,
        amount: '0.01',
        cardholdername: 'EPS',
        cardholderlastname: 'GRAU',
        expirationminutes: '20',
        timeouturl: '#',
        usertoken: userToken,
        action: '#',
        complete: function (params) {
            console.log("complete test....", params);
            alert(JSON.stringify(params));
        }
    });
    VisanetCheckout.open();
}