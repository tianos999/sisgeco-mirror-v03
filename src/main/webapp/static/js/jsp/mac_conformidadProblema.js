
function inicializar_mac_conformidadProblema(fechaActual, listaDiametroCondesa, listaTipoConductoAlcantarillado) {
    crearComponentesCP_Mac(fechaActual, listaDiametroCondesa, listaTipoConductoAlcantarillado);
    asignarEventosCP_Mac();
    iniciarCP_Mac();
}

function crearComponentesCP_Mac(fechaActual, listaDiametroCondesa, listaTipoConductoAlcantarillado) {
    $("#btnBuscarCP_Mac").button();
    estilizaBoton("#btnBuscarCP_Mac", BTN.BUSCAR);
    $("#btnNotEmaCP_Mac").button();
    estilizaBoton("#btnNotEmaCP_Mac", BTN.ACEPTAR);
    $("#btnNuevoCP_Mac").button();
    estilizaBoton("#btnNuevoCP_Mac", BTN.NUEVO);
    $("#btnConformidadCP_Mac").button();
    estilizaBoton("#btnConformidadCP_Mac", BTN.ACEPTAR);
    $("#btnCancelarCP_Mac").button();
    estilizaBoton("#btnCancelarCP_Mac", BTN.CANCELAR);
    buscaEscogeDocumento({
        input: "#txtNumProblemaCP_Mac",
        btn: "#btnBuscarCP_Mac",
        tipo: TIPO_DOC_BED.PROBLEMA
    });
    crearDialogMensajeConfirmacion("#dialog-NuevoCP_Mac", null, function () {
        iniciarCP_Mac();
    },
            null, "&#191; DESEA REALIZAR NUEVA CONSULTA DE PROBLEMA ?");

    crearDialogMensajeConfirmacion("#dialog-CancelarCP_Mac", null, function () {
        cerrarPestania();
    },
            null, "&#191; DESEA SALIR DE DAR CONFORMIDAD PROBLEMA ?");

    crearDialogMensajeConfirmacion("#dialog-ConformidadCP_Mac", null, function () {
        darConformidadNotificarProblemaCP_Mac();
    },
            null, "&#191; DESEA DAR LA CONFORMIDAD/NOTIFICAR EL PROBLEMA ?");
    $("#txtHoraSolucionadoCP_Mac").mask("Hn:Nn xy");

    cargaDataAutoComp(listaDiametroCondesa, "#txtIdDiametroCodesaCP_Mac", "#txtDescDiametroCodesaCP_Mac", "#txtMaterialRedCP_Mac", null, null, "3013");
    cargaDataAutoComp(listaTipoConductoAlcantarillado, "#txtIdTipoConductoAlcantarilladoCP_Mac", "#txtDescTipoConductoAlcantarilladoCP_Mac", "#txtIdDiametroCodesaCP_Mac", null, null, "9116");

}

function getDataPostCP_Mac() {
    return {
        numProblema: $("#lblNumProblemaCP_Mac").html(),
        dni: $("#txtDniCP_Mac").val(),
        nombre: $("#txtNombreCP_Mac").val().trim(),
        fechaSolucionado: $("#txtFechaSolucionadoCP_Mac").val().trim(),
        horaSolucionado: $("#txtHoraSolucionadoCP_Mac").val().trim(),
        observacion: $("#txtObservacionCP_Mac").val().trim(),
        codAccion: $("#codAccion_Mac").val(), //PARA SABER SI SE VA A ENVIAR CORREO O REGISTRAR SOLO CONFORMIDAD
        numOrdenServicio: $("#txtNumOrdSerCP_Mac").val().trim(),
        causaIncumplimentoPlazo: $("#txtCausaCP_Mac").val().trim(),
        justificacionIncumplimentoPlazo: $("#txtJustificacionCP_Mac").val().trim(),
        placaHidrojet:$("#txtPlacaHidrojetCP_Mac").val().trim(),
        metraje:$("#txtMetrajeCP_Mac").val().trim(), 
        tipoConducto:$("#txtIdTipoConductoAlcantarilladoCP_Mac").val().trim(),
        diametroRed:$("#txtIdDiametroCodesaCP_Mac").val().trim(),
        numBuzon:$("#txtNumBuzonesCP_Mac").val().trim(),
        materialRed:$("#txtMaterialCP_Mac").val().trim()
    };
}

function darConformidadNotificarProblemaCP_Mac() {
    var url = "darConformidadNotificarProblema.htm";
    var dataPost = getDataPostCP_Mac();
    var exito = false;
    ajaxGeneral(url, dataPost, function () {
        adcoui("#btnConformidadCP_Mac", false);
        adcoui("#btnNotEmaCP_Mac", false);
        setMensaje("#mensajeCP_Mac", $("#codAccion_Mac").val() === CODIGO_ACCION_ATENCION_PROBLEMA.REGISTRAR_CONFORMIDAD ? "REGISTRANDO ATENCION DEL PROBLEMA..." : "ENVIANDO EMAIL A CLIENTE INDICANDO ATENCION DEL PROBLEMA", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    exito = true;
                    setMensaje("#mensajeCP_Mac", mensaje, 2);
                }, function (mensajeError) {
            setMensaje("#mensajeCP_Mac", mensajeError, 3);
        }, function (mensajeError) {
            setMensaje("#mensajeCP_Mac", mensajeError, 3);
        });
    }, function (a, b, mensajeError) {
        setMensaje("#mensajeCP_Mac", mensajeError, 3);
    }, function () {
        if (!exito) {
            adcoui("#btnConformidadCP_Mac", true);
            adcoui("#btnNotEmaCP_Mac", true);
        } else {
            $("#btnNuevoCP_Mac").focus();
        }
    });
}

function asignarEventosCP_Mac() {
    saltoSiguiente("#txtNumOrdSerCP_Mac", "#txtFechaSolucionadoCP_Mac");
    saltoSiguiente("#txtFechaSolucionadoCP_Mac", "#txtHoraSolucionadoCP_Mac");
    saltoSiguiente("#txtHoraSolucionadoCP_Mac", "#txtDniCP_Mac");
    saltoSiguiente("#txtDniCP_Mac", "#txtNombreCP_Mac", 'doc');
    saltoSiguiente("#txtNombreCP_Mac", "#txtObservacionCP_Mac");
    saltoSiguiente("#txtObservacionCP_Mac", "#txtCausaCP_Mac");
    saltoSiguiente("#txtCausaCP_Mac", "#txtJustificacionCP_Mac");
    saltoSiguiente("#txtJustificacionCP_Mac", "#btnConformidadCP_Mac");
    $("#btnBuscarCP_Mac").click(function () {
        verificarDatosBuscarCP_Mac();
    });
    $("#btnNuevoCP_Mac").click(function () {
        $("#dialog-NuevoCP_Mac").dialog('open');
    });
    $("#btnConformidadCP_Mac").click(function () {
        $("#codAccion_Mac").val(CODIGO_ACCION_ATENCION_PROBLEMA.REGISTRAR_CONFORMIDAD);
        verificarDatosConformidadCP_Mac();
    });
    $("#btnNotEmaCP_Mac").click(function () {
        $("#codAccion_Mac").val(CODIGO_ACCION_ATENCION_PROBLEMA.ENVIAR_NOTIFICACION_EMAIL);
        verificarDatosConformidadCP_Mac();
    });
    $("#btnCancelarCP_Mac").click(function () {
        $("#dialog-CancelarCP_Mac").dialog('open');
    });
}

function verificarDatosConformidadCP_Mac() {
    var mensaje = evaluarCamposVacios([{
            id: "#txtFechaSolucionadoCP_Mac",
            descripcion: "FECHA"
        }, {
            id: "#txtHoraSolucionadoCP_Mac",
            descripcion: "HORA"
        }, {
            id: "#txtDniCP_Mac",
            descripcion: "DNI"
        }, {
            id: "#txtNombreCP_Mac",
            descripcion: "NOMBRES"
        }]);
    if ($.trim(mensaje).length != 0) {
        setMensaje("#mensajeCP_Mac", "CAMPOS FALTANTES:" + mensaje, 3);
        return;
    }
    var numProblema = $("#lblNumProblemaCP_Mac").html();
    if (numProblema.length == 0) {
        setMensaje("#mensajeCP_Mac", "INGRESE UN PROBLEMA Y CONSULTE SU ESTADO", 3);
        $("#txtNumProblemaCP_Mac").focus();
        return;
    }
    var dni = $("#txtDniCP_Mac").val();
    if (dni.length != 8) {
        setMensaje("#mensajeCP_Mac", "EL DNI DEBE TENER 8 DIGITOS", 3);
        return;
    }
    if ($("#idTipoProblemaReclamo").val() == 22 || $("#idTipoProblemaReclamo").val() == 39 || $("#idTipoProblemaReclamo").val() == 79) {
        return validarCamposHidrojet();
    }
    $("#dialog-ConformidadCP_Mac").dialog('open');
}

function validarCamposHidrojet() {
    var mensaje = evaluarCamposVacios([{
            id: "#txtPlacaHidrojetCP_Mac",
            descripcion: "PLACA_HIDROJET"
        }, {
            id: "#txtMetrajeCP_Mac",
            descripcion: "METRAJE"
        }, {
            id: "#txtIdTipoConductoAlcantarilladoCP_Mac",
            descripcion: "TIPO_CONDUCTO"
        }, {
            id: "#txtIdDiametroCodesaCP_Mac",
            descripcion: "DIAMETRO_RED"
        }, {
            id: "#txtNumBuzonesCP_Mac",
            descripcion: "NUMERO_BUZON"
        }, {
            id: "#txtMaterialCP_Mac",
            descripcion: "MATERIAL_RED"
        }]);
    if ($.trim(mensaje).length != 0) {
        setMensaje("#mensajeCP_Mac", "CAMPOS FALTANTES:" + mensaje, 3);
        return;
    }
    $("#dialog-ConformidadCP_Mac").dialog('open');
}

function verificarDatosBuscarCP_Mac() {
    var numProblema = $("#txtNumProblemaCP_Mac").val();
    if (numProblema.length == 0) {
        setMensaje("#mensajeCP_Mac", "CAMPOS FALTANTES: NUMERO DE PROBLEMA", 3);
        $("#txtNumProblemaCP_Mac").focus();
        return;
    }
    buscarProblemaCP_Mac();
}

function buscarProblemaCP_Mac() {
    var numProblema = $("#txtNumProblemaCP_Mac").val();
    var url = "buscarDatosProblemaParaConformidad.htm";
    var exito = false;
    var error = true;
    ajaxGeneral(url, {
        numProblema: numProblema
    }, function () {
        adcoui("#btnBuscarCP_Mac", false);
        setMensaje("#mensajeCP_Mac", "BUSCANDO PROBLEMA...", 1);
        limpiarDataCP_Mac();
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    var dataProblema = JSON.parse(data);
                    error = false;
                    llenarDataCP_Mac(dataProblema);
                    if (dataProblema.flagHabilitaForm === false)
                        setMensaje("#mensajeCP_Mac", mensaje, 2);
                    else {
                        exito = true;
                        habilitarCamposCP_Mac(true);
                        activarBotonSegunCodigoAccionProblemaCP_Mac(dataProblema);
                        setMensaje("#mensajeCP_Mac", mensaje, 2);
                        $("#txtNumOrdSerCP_Mac").focus();
                    }
                }, function (mensajeError) {
            setMensaje("#mensajeCP_Mac", mensajeError, 3);
        }, function (mensajeError) {
            setMensaje("#mensajeCP_Mac", mensajeError, 3);
        });
    }, function (a, b, mensajeError) {
        setMensaje("#mensajeCP_Mac", mensajeError, 3);
    }, function () {
        if (exito === false) {
            $("#txtNumProblemaCP_Mac").focus();
        }
        if (error === true) {
            habilitarCamposCP_Mac(false);
        }
        adcoui("#btnBuscarCP_Mac", true);
    });
}

function activarBotonSegunCodigoAccionProblemaCP_Mac(dataProblema) {
    if (dataProblema.codigoAccionAtenderProblema.toString() === CODIGO_ACCION_ATENCION_PROBLEMA.REGISTRAR_CONFORMIDAD) {
        $("#btnConformidadCP_Mac").show();
    }
    if (dataProblema.codigoAccionAtenderProblema.toString() === CODIGO_ACCION_ATENCION_PROBLEMA.ENVIAR_NOTIFICACION_EMAIL) {
        $("#btnNotEmaCP_Mac").show();
    }
}
function habilitarCamposCP_Mac(mod) {
    if (mod === false) {
        $("#txtDniCP_Mac").val("");
        $("#txtNombreCP_Mac").val("");
        $("#txtFechaSolucionadoCP_Mac").val("");
        $("#txtHoraSolucionadoCP_Mac").val("");
        $("#txtObservacionCP_Mac").val("");
        $("#btnConformidadCP_Mac").hide();
        $("#btnNotEmaCP_Mac").hide();
        $("#txtNumOrdSerCP_Mac").val("");
        $("#txtCausaCP_Mac").val("");
        $("#txtJustificacionCP_Mac").val("");
    }
    adcoui("#btnConformidadCP_Mac", mod);
    adcoui("#btnNotEmaCP_Mac", mod);
    $("#txtDniCP_Mac").attr("disabled", !mod);
    $("#txtNombreCP_Mac").attr("disabled", !mod);
    $("#txtFechaSolucionadoCP_Mac").attr("disabled", !mod);
    $("#txtHoraSolucionadoCP_Mac").attr("disabled", !mod);
    $("#txtObservacionCP_Mac").attr("disabled", !mod);
    $("#txtNumOrdSerCP_Mac").attr("disabled", !mod);
    $("#txtCausaCP_Mac").attr("disabled", !mod);
    $("#txtJustificacionCP_Mac").attr("disabled", !mod);
}

function llenarDataCP_Mac(dataProblema) {
    $("#lblDniCP_Mac").html(dataProblema.dniSolicitante);
    $("#lblNombreCP_Mac").html(dataProblema.nombreSolicitante);
    $("#lblDireccionCP_Mac").html(dataProblema.direccionSolicitante);
    $("#lblPendienteCP_Mac").html(dataProblema.pendiente === true ? "SI" : "NO");
    $("#lblModoReclamoCP_Mac").html(dataProblema.modalidadReclamo);
    $("#lblFechaCP_Mac").html(dataProblema.fecha);
    $("#lblPlazoCP_Mac").html(dataProblema.plazoAtencion);
    $("#lblNumSuministroCP_Mac").html(dataProblema.numInscripcion);
    $("#lblDescripcionCP_Mac").html(dataProblema.descripcionProblema);
    $("#lblTipoReclamoCP_Mac").html(dataProblema.tipoReclamoProblema);
    $("#lblNumProblemaCP_Mac").html(dataProblema.idProblema);
    $("#txtFechaSolucionadoCP_Mac").val(dataProblema.fechaSolucionado);
    $("#txtHoraSolucionadoCP_Mac").val(dataProblema.horaSolucionado);
    $("#txtDniCP_Mac").val(dataProblema.dniOperador);
    $("#txtNombreCP_Mac").val(dataProblema.nombreOperador);
    $("#txtObservacionCP_Mac").val(dataProblema.observacion);
    $("#txtRptCP_Cat").val(dataProblema.observacionSolicitante);
    $("#txtNumOrdSerCP_Mac").val(dataProblema.numOrdenServicio);
    $("#txtCausaCP_Mac").val(dataProblema.causaIncumplimentoPlazo);
    $("#txtJustificacionCP_Mac").val(dataProblema.justificacionIncumplimentoPlazo);
    $("#txtFechaSolucionadoCP_Mac").datepicker("destroy");
    $("#txtFechaSolucionadoCP_Mac").datepicker({
        firstDay: 1,
        minDate: new Date(dataProblema.fecha)
    });
    //activar hidrojet
    $("#idTipoProblemaReclamo").val(dataProblema.idTipoReclamoProblema);
    if (dataProblema.idTipoReclamoProblema == 22 || dataProblema.idTipoReclamoProblema == 39 || dataProblema.idTipoReclamoProblema == 79) {
        $(".clHidrojet").show();
    } else {
        $(".clHidrojet").hide();
    }
}

function limpiarDataCP_Mac() {
    $("#lblDniCP_Mac").html("");
    $("#lblNombreCP_Mac").html("");
    $("#lblDireccionCP_Mac").html("");
    $("#lblPendienteCP_Mac").html("");
    $("#lblModoReclamoCP_Mac").html("");
    $("#lblFechaCP_Mac").html("");
    $("#lblPlazoCP_Mac").html("");
    $("#lblNumSuministroCP_Mac").html("");
    $("#lblDescripcionCP_Mac").html("");
    $("#lblTipoReclamoCP_Mac").html("");
    $("#lblNumProblemaCP_Mac").html("");
    $("#txtObservacionCP_Mac").html("");
    $("#txtNumOrdSerCP_Mac").html("");
    $("#txtCausaCP_Mac").html("");
    $("#txtJustificacionCP_Mac").html("");
    $("#txtPlacaHidrojetCP_Mac").val("");
    $("#txtMetrajeCP_Mac").val("");
    $("#txtIdTipoConductoAlcantarilladoCP_Mac").val("");
    $("#txtDescTipoConductoAlcantarilladoCP_Mac").val("");
    $("#txtIdDiametroCodesaCP_Mac").val("");
    $("#txtDescDiametroCodesaCP_Mac").val("");
    $("#txtNumBuzonesCP_Mac").val("");
    $("#txtMaterialCP_Mac").val("");
    $("#idTipoProblemaReclamo").val("");
}

function iniciarCP_Mac() {
    $("#txtNumProblemaCP_Mac").val("");
    habilitarCamposCP_Mac(false);
    limpiarDataCP_Mac();
    setMensaje("#mensajeCP_Mac", "INGRESE NUMERO DE PROBLEMA A CONSULTAR", 1);
    $("#txtNumProblemaCP_Mac").focus();
    $(".clHidrojet").hide();
}
