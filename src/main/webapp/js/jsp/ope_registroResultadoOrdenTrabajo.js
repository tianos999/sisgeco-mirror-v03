
function inicializar_ope_registroResultadoOrdenTrabajo() {
    crearComponentesRROT_Ope();
    asignarEventosRROT_Ope();
    iniciarRROT_Ope();
}

function crearComponentesRROT_Ope() {
    $("#btnBuscarRROT_Ope").button();
    $("#btnGuardarRROT_Ope").button();
    $("#btnNuevoRROT_Ope").button();
    estilizaBoton("#btnBuscarRROT_Ope", BTN.BUSCAR);
    estilizaBoton("#btnGuardarRROT_Ope", BTN.GUARDAR);
    estilizaBoton("#btnNuevoRROT_Ope", BTN.NUEVO);

    crearDialogMensajeConfirmacion("#dialog-ConfirmaRROT_Ope", null,
            function () {
                registrarRROT_Ope();
            }, null, "&#191;ESTA SEGURO QUE DESEA REGISTRAR EL RESULTADO DE LA ORDEN DE SERVICIO?");
}

function asignarEventosRROT_Ope() {
    saltoSiguiente("#txtNumDocRROT_Ope", "#btnBuscarRROT_Ope", 'num');
    saltoSiguiente("#txtResultadoRROT_Ope", "#btnGuardarRROT_Ope");

    $("#btnBuscarRROT_Ope").click(function () {
        verificarBusquedaRROT_Ope();
    });
    $("#btnNuevoRROT_Ope").click(function () {
        reiniciarFormRROT_Ope();
    });

    $("#btnGuardarRROT_Ope").click(function () {
        verificarRegistroRROT_Ope();
    });

    $("#txtTipoDocSoliRROT_Ope").click(function () {
        $("#txtNumDocRROT_Ope").focus();
    });
    $("#txtTipoDocOrdenRROT_Ope").click(function () {
        $("#txtNumDocRROT_Ope").focus();
    });

    limitarCajaTexto("#txtResultadoRROT_Ope", 512);
}

function limpiarFormRROT_Ope() {
    $("#divDatosRROT_Ope label").html("");
    $("#txtResultadoRROT_Ope").val("");
    $("#txtNumDocRROT_Ope").focus();
    $("#lblDescripcionRROT_Ope").html("");
}
function reiniciarFormRROT_Ope() {
    limpiarFormRROT_Ope();
    $("#txtNumDocRROT_Ope").val("");
    adcoui("#btnBuscarRROT_Ope", true);
    adcoui("#btnNuevoRROT_Ope", true);
    adcoui("#btnGuardarRROT_Ope", false);
    mdch("#txtTipoDocSoliRROT_Ope", false);
    mdch("#txtTipoDocOrdenRROT_Ope", false);
    setMensaje("#mensajeRROT_Ope", "ELIJA DOCUMENTO E INGRESE EL N&Uacute;MERO CORRESPONDIENTE", MSG.INFO);
    $("#txtNumDocRROT_Ope").focus();

}



function verificarRegistroRROT_Ope() {

    var prueba = [
        {
            id: "#txtResultadoRROT_Ope",
            descripcion: "RESULTADO"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length != 0) {
        setMensaje("#mensajeRROT_Ope", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    } else {
        $("#dialog-ConfirmaRROT_Ope").dialog("open");
    }
}

function verificarBusquedaRROT_Ope() {
    var tipoDoc = $("input:radio[name=txtTipoDocRROT_Ope]:checked").val();
    var mensaje = (tipoDoc === undefined) ? "ELIJA UN CRITERIO DE B&Uacute;SQUEDA" : "";

    if ($.trim(mensaje).length != 0) {
        setMensaje("#mensajeRROT_Ope", mensaje, MSG.FRACASO);
        limpiarFormRROT_Ope();
        $("#txtTipoDocSoliRROT_Ope").focus();
        return;
    }

    var compRutaCrit_MTSD = [{
            id: "#txtNumDocRROT_Ope",
            descripcion: "N&Uacute;MERO_DE_DOCUMENTO"
        }];
    mensaje = evaluarCamposVacios(compRutaCrit_MTSD);

    if ($.trim(mensaje).length != 0) {
        setMensaje("#mensajeRROT_Ope", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        limpiarFormRROT_Ope();
        $("#txtNumDocRROT_Ope").focus();
        return;
    }

    var valida = isNumeric($("#txtNumDocRROT_Ope").val());
    if (valida) {
        consultarRROT_Ope();
    } else {
        setMensaje("#mensajeRROT_Ope", "EL N&Uacute;MERO DE DOCUMENTO SOLO DEBE CONTENER N&Uacute;MEROS", MSG.FRACASO);
        limpiarFormRROT_Ope();
        $("#txtNumDocRROT_Ope").focus();
    }
}

function consultarRROT_Ope() {
    var exito = false;
    var documento = "";

    var data = {
        tipoDoc: $("input:radio[name=txtTipoDocRROT_Ope]:checked").val(),
        numDoc: $("#txtNumDocRROT_Ope").val()
    };
    if (data.tipoDoc === "1") {
        documento = "SOLICITUD DE PROBLEMA";
    } else {
        documento = "ORDEN DETRABAJO";
    }
    ajaxGeneral("buscarProblemaParaResultado.htm", data,
            function () {
                limpiarFormRROT_Ope();
                adcoui("#btnBuscarRROT_Ope", false);
                setMensaje("#mensajeRROT_Ope", "BUSCANDO " + documento, MSG.INFO);
                adcoui("#btnGuardarRROT_Ope", false);
            },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (mensaje, datare) {
                            exito = true;
                            var hc = JSON.parse(datare);
                            llenarCamposRROT_Ope(hc);
                            $("#mensajeRROT_Ope").html(mensaje);
                            adcoui("#btnGuardarRROT_Ope", true);
                            $("#txtResultadoRROT_Ope").focus();
                        }, function (mensaje) {
                    $("#mensajeRROT_Ope").html(mensaje);
                }, function (mensaje) {
                    $("#mensajeRROT_Ope").html(mensaje);
                });
            },
            function (a, b, errorThrow) {
                $("#mensajeRROT_Ope").html(errorThrow);
            },
            function () {
                adcoui("#btnBuscarRROT_Ope", true);
                if (!exito) {
                    $("#txtNumDocRROT_Ope").focus()
                }
            });
}

function registrarRROT_Ope() {
    var exito = false;
    var resultado = trim($("#txtResultadoRROT_Ope").val());
    ajaxGeneral("registrarResultadoOrdenTrabajo.htm", {
        numOrden: $("#lblOrdenRROT_Ope").html(),
        resultado: resultado
    },
    function () {
        adcoui("#btnBuscarRROT_Ope", false);
        setMensaje("#mensajeRROT_Ope", "REGISTRANDO EL RESULTADO DE LA ORDEN DE TRABAJO", MSG.INFO);
        adcoui("#btnGuardarRROT_Ope", false);
    },
            function (datar) {
                ejecutarSuccessDefault(datar
                        , function (mensaje, datare) {
                            exito = true;
                            $("#mensajeRROT_Ope").html(mensaje);
                            $("#txtNumDocRROT_Ope").focus();
                        }
                , function (mensaje) {
                    $("#mensajeRROT_Ope").html(mensaje);
                }
                , function (mensaje) {
                    $("#mensajeRROT_Ope").html(mensaje);
                }
                );
            },
            function (a, b, errorThrow) {
                $("#mensajeRROT_Ope").html(errorThrow);
            },
            function () {
                adcoui("#btnBuscarRROT_Ope", true);
                adcoui("#btnGuardarRROT_Ope", !exito);
            }
    );
}

function llenarCamposRROT_Ope(dataReclamo) {
    $("#lblDniRROT_Ope").html(dataReclamo.dniSolicitante);
    $("#lblNombreRROT_Ope").html(dataReclamo.nombreSolicitante);
    $("#lblDireccionRROT_Ope").html(dataReclamo.direccionSolicitante);
    $("#lblPendienteRROT_Ope").html(dataReclamo.pendiente === true ? "SI" : "NO");
    $("#lblModoReclamoRROT_Ope").html(dataReclamo.modalidadReclamo);
    $("#lblFechaRROT_Ope").html(dataReclamo.fecha);
    $("#lblPlazoRROT_Ope").html(dataReclamo.plazoAtencion);
    $("#lblNumSuministroRROT_Ope").html(dataReclamo.numInscripcion);
    $("#lblDescripcionRROT_Ope").html(dataReclamo.descripcionProblema);
    $("#lblTipoReclamoRROT_Ope").html(dataReclamo.tipoReclamoProblema);
    $("#lblNumProblemaRROT_Ope").html(dataReclamo.idProblema);
    $("#lblOrdenRROT_Ope").html(dataReclamo.idCorrOrdenTrabajo);

}

function iniciarRROT_Ope() {
    adcoui("#btnGuardarRROT_Ope", false);
    $("#txtNumDocRROT_Ope").focus();
}