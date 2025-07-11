
var arrayComponentesAP_VMA;
function inicializarComponentesAsignacionPlazosUND(listaEstadoSituacional) {

    $("#btnBuscarAP_VMA").button();
    $("#btnNuevoAP_VMA").button();
    $("#btnRegistrarAP_VMA").button();
    $("#btnImprimirAP_VMA").button();
    estilizaBoton("#btnBuscarAP_VMA", BTN.BUSCAR);
    estilizaBoton("#btnNuevoAP_VMA", BTN.NUEVO);
    estilizaBoton("#btnRegistrarAP_VMA", BTN.GUARDAR);
    estilizaBoton("#btnImprimirAP_VMA", BTN.IMPRIMIR);
    // estilizaFileInput($("#archivoCartaAP_VMA"));
    // estilizaFileInput($("#archivoEntregadoAP_VMA"));
    $("#etiqueArchivoAP_VMA").hide();
    $("#camposArchivoAP_VMA").hide();
    $("#camposActaAP_VMA").hide();
    cargaDataAutoComp(listaEstadoSituacional, "#txtIdEstadoSituacionalAP_VMA", "#txtDescEstadoSituacionalAP_VMA", "#txtCbrDescargaRI_VMA", null, null, "9133");
    $("#btnBuscarAP_VMA").click(function () {
        if ($("#txtIdCorrAP_VMA").val().length == 0) {
            $("#mensajeAP_Vma").html("<span class='lbFracaso'>DEBE INGRESAR EL NUMERO DE UND</span>");
            $("#txtIdCorrAP_VMA").focus();
        } else {
            if ($("#rdControlDocumentacionAP_VMA").is(":checked") || $("#rdObstaculizacionMonitoreoAP_VMA").is(":checked")) {
                buscarUsuarioPotencialAP_VMA();
            }
            if ($("#rdControlAdecuacionAP_VMA").is(":checked")) {
                buscarUsuarioUndControlAdecuacionAP_VMA();
            }
        }

    });
    $("#btnRegistrarAP_VMA").click(function () {
        console.log(validarCamposAsignacionPlazo());
        if (validarCamposAsignacionPlazo()) {
            $("#dialog-ConfirmarRegistrarAsignacionPlazo_VMA").dialog("open");
        }
    });
    $("#btnNuevoAP_VMA").click(function () {
        limpiarCamposAPVMA();
    });
    $("#btnImprimirAP_VMA").click(function () {
        if ($("#txtHidCorrAsignacionPlazosAP_VMA").val() != "") {
            imprimirAsignacionPlazos();
        }
    });
    $("#txtFechaNotificacionAP_VMA").datepicker({
        firstDay: 1
    });
    $("#txtFechaNotificacionMaxAP_VMA").mask("Mm/yyyy");

    crearDialogMensajeConfirmacion("#dialog-ConfirmarRegistrarAsignacionPlazo_VMA", null, function () {
        registrarAsignacionPlazosUnd();
    }, null, "&#191;DESEA REGISTRAR LA ASIGNACION DE PLAZO&#63;");

}

function imprimirAsignacionPlazos() {
    var numInspeccionUnd = parseInt($("#txtHidCorrAsignacionPlazosAP_VMA").val());
    if (numInspeccionUnd.length === 0) {
        setMensaje("#mensajeAP_Vma", "NO HAY ASIGNACION DE PLAZO QUE IMPRIMIR!!!", 2);
        return;
    } else {
        setMensaje("#mensajeAP_Vma", "ASIGNACION DE PLAZOS IMPRESA CORRECTAMENTE", 2);
        $.download('imprimirAsignacionPlazoUnd.htm', 'filename=reporte&format=pdf&id_corr_asignacion_plazo=' + numInspeccionUnd, "btnImprimirRI_VMA", "mensajeAP_Vma", "GENERANDO IMPRESION", "ASIGNACION IMPRESA CORRECTAMENTE", "ECOEFICIENCIA");
    }
}

function validarCamposAsignacionPlazo() {
    //campos generales
    var sigue = false;
    var compAsignacionPlazos_VMA = [
        {
            id: "#txtnumCartaAP_VMA",
            descripcion: "NUM_CARTA"
        },
        {
            id: "#archivoCartaAP_VMA",
            descripcion: "ARCHIVO_CARTA"
        },
        {
            id: "#txtFechaNotificacionAP_VMA",
            descripcion: "FECHA_NOTIFICACION"
        },
        {
            id: "#txtObservacionAP_VMA",
            descripcion: "OBSERVACION"
        }
    ];
    var mensaje = evaluarCamposVacios(compAsignacionPlazos_VMA);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeAP_Vma").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        sigue = false;

    } else {
        if ($("#chkEntregaDocumentosAP_VMA").is(":checked")) {
            if ($("#archivoEntregadoAP_VMA").val() == "" || $("#archivoEntregadoAP_VMA").val() == undefined) {
                $("#mensajeAP_Vma").html("<span class='lbFracaso'>CAMPOS FALTANTES: ARCHIVO ADJUNTO</span>");
                sigue = false;
            } else {
                sigue = true;
            }
        } else if ($("#rdControlAdecuacionAP_VMA").is(":checked")) {
            if ($("#txtIdEstadoSituacionalAP_VMA").val() == "" || $("#txtIdEstadoSituacionalAP_VMA").val() == undefined) {
                $("#mensajeAP_Vma").html("<span class='lbFracaso'>CAMPOS FALTANTES: ESTADO_SITUACIONAL</span>");
                sigue = false;
            } else {
                sigue = true;
            }
        } else if ($("#rdObstaculizacionMonitoreoAP_VMA").is(":checked")) {
            if ($("#archivoActaEntregadoAP_VMA").val() == "" || $("#archivoActaEntregadoAP_VMA").val() == undefined) {
                $("#mensajeAP_Vma").html("<span class='lbFracaso'>CAMPOS FALTANTES: ARCHIVO ACTA</span>");
                sigue = false;
            } else {
                sigue = true;
            }
        } else if ($("#rdControlDocumentacionAP_VMA").is(":checked")) {
            if ($("#txtFechaNotificacionMaxAP_VMA").val() == "" || $("#txtFechaNotificacionMaxAP_VMA").val() == undefined) {
                $("#mensajeAP_Vma").html("<span class='lbFracaso'>CAMPOS FALTANTES: PLAZO MAXIMO</span>");
            } else {
                sigue = true;
            }
        }
    }
    return sigue;
}
//function limpiarArchiv() {
//    var inputImage = document.getElementById("archivoCartaAP_VMA");
//    inputImage.value = '';
//}

function desactivarCamposAP_vma() {
    if ($("#rdControlDocumentacionAP_VMA").is(":checked")) {
        $("#divEstadoSituacional").hide();
        activarCampoPlazoMaximo("visible");
        $("#camposActaAP_VMA").hide();
    } else if ($("#rdObstaculizacionMonitoreoAP_VMA").is(":checked")) {
        $("#plazoMaximos").css("display", "none");
        activarCampoPlazoMaximo("hidden");
        $("#camposActaAP_VMA").show();
    } else {
        $("#divEstadoSituacional").show();
        activarCampoPlazoMaximo("visible");
        $("#camposActaAP_VMA").hide();
    }
    $("#txtIdEstadoSituacionalAP_VMA").val('');
    $("#txtDescEstadoSituacionalAP_VMA").val('');
}

function activarCampoPlazoMaximo(estado) {
    $("#plazoMaximoLbl").css("visibility", estado);
    $("#plazoMaximoTxt").css("visibility", estado);

}

function activarCampoArchivo() {
    var inputImage = document.getElementById("archivoEntregadoAP_VMA");
    inputImage.value = '';
    if ($("#chkEntregaDocumentosAP_VMA").is(":checked")) {
        $("#etiqueArchivoAP_VMA").show();
        $("#camposArchivoAP_VMA").show();

    } else {
        $("#etiqueArchivoAP_VMA").hide();
        $("#camposArchivoAP_VMA").hide();
    }
}
function cambiarFechaNotificacion(valor) {
    var aFecha1 = valor.split('/');
    var fecha = new Date(aFecha1[1] + '/' + aFecha1[0] + '/' + aFecha1[2]);
    var dias = 0;
    if ($("#rdControlDocumentacionAP_VMA").is(":checked")) {
        dias = 30;
        console.log('pepeeeeee'+dias)
        obtenerFechaDiasHabiles(valor, dias);
    }
    if ($("#rdControlAdecuacionAP_VMA").is(":checked")) {
        dias = 60;
        fecha.setDate(fecha.getDate() + dias);
        var mes = fecha.getMonth() + 1;
        var dia = fecha.getDate();
        var fechaFormateada = ((dia < 10) ? ("0" + dia) : dia) + "/" + ((mes < 10) ? ("0" + mes) : mes) + "/" + fecha.getFullYear();
        $("#txtFechaNotificacionMaxAP_VMA").val(fechaFormateada);
    }

}

function obtenerFechaDiasHabiles(fecha, dias) {
    ajaxGeneral("obtenerFechaDiasHabiles.htm", {
        fechaNotificacion: fecha,
        dias: dias
    },
            function () {
                setMensaje("#mensajeAP_Vma", "OBTENIENDO FECHA...", 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare,
                function (mensaje, datare) {
                    $("#mensajeAP_Vma").html(mensaje);
                    $("#txtFechaNotificacionMaxAP_VMA").val(datare);
                }, function (mensaje) {
            $("#mensajeAP_Vma").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAP_Vma").html(mensaje);
        });
    },
            function (jqXHR, textStatus, mensaje) {
                $("#mensajeAP_Vma").html(mensaje);
            },
            function () {
            });
}



function buscarUsuarioPotencialAP_VMA() {
    ajaxGeneral("verificarUsuarioPotencialVMA.htm", {
        idCorrUsuarioPotencial: $("#txtIdCorrAP_VMA").val(),
        idEstadoUsuarioPotencial: 4
    },
            function () {
                $("#btnBuscarAP_VMA").blur();
                $("#btnBuscarAP_VMA").button('option', 'disabled', false);
                setMensaje("#mensajeAP_Vma", "BUSCANDO...", 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare,
                function (mensaje, datare) {
                    var data = JSON.parse(datare);
                    $("#btnBuscarAP_VMA").button("option", "disabled", true);
                    $("#btnRegistrarAP_VMA").button("option", "disabled", false);
                    adco("#rdControlDocumentacionAP_VMA", false);
                    adco("#rdControlAdecuacionAP_VMA", false);
                    adco("#rdObstaculizacionMonitoreoAP_VMA", false);
                    llenarDatosUsuarioUndAP(data);
                    $("#mensajeAP_Vma").html(mensaje);
                }, function (mensaje) {
            $("#mensajeAP_Vma").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAP_Vma").html(mensaje);
            $("#btnRegistrarAP_VMA").button("option", "disabled", true);
            $("#btnBuscarAP_VMA").button("option", "disabled", false);
            adco("#rdControlDocumentacionAP_VMA", true);
            adco("#rdControlAdecuacionAP_VMA", true);
            adco("#rdObstaculizacionMonitoreoAP_VMA", true);
        });
    },
            function (jqXHR, textStatus, mensaje) {
                $("#mensajeAP_Vma").html(mensaje);
                $("#btnRegistrarAP_VMA").button("option", "disabled", true);
                $("#btnBuscarAP_VMA").button("option", "disabled", false);
            },
            function () {
                $("#btnBuscarAP_VMA").button("option", "disabled", true);
            });
}


function buscarUsuarioUndControlAdecuacionAP_VMA() {
    ajaxGeneral("obtenerUndAPControlDocumentacion.htm", {
        idCorrUsuarioPotencial: $("#txtIdCorrAP_VMA").val()
    },
            function () {
                $("#btnBuscarAP_VMA").blur();
                $("#btnBuscarAP_VMA").button('option', 'disabled', false);
                setMensaje("#mensajeAP_Vma", "BUSCANDO...", 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare,
                function (mensaje, datare) {
                    var data = JSON.parse(datare);
                    llenarDatosUsuarioUndAP(data);
                    $("#btnRegistrarAP_VMA").button("option", "disabled", false);
                    $("#btnBuscarAP_VMA").button("option", "disabled", true);
                    $("#mensajeAP_Vma").html(mensaje);
                    adco("#rdControlDocumentacionAP_VMA", false);
                    adco("#rdControlAdecuacionAP_VMA", false);
                    adco("#rdObstaculizacionMonitoreoAP_VMA", false);
                }, function (mensaje) {
            $("#mensajeAP_Vma").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAP_Vma").html(mensaje);
            $("#btnRegistrarAP_VMA").button("option", "disabled", true);
            $("#btnBuscarAP_VMA").button("option", "disabled", false);
            adco("#rdControlDocumentacionAP_VMA", true);
            adco("#rdControlAdecuacionAP_VMA", true);
            adco("#rdObstaculizacionMonitoreoAP_VMA", true);
        });
    },
            function (jqXHR, textStatus, mensaje) {
                $("#mensajeAP_Vma").html(mensaje);
                $("#btnRegistrarAP_VMA").button("option", "disabled", true);
                $("#btnBuscarAP_VMA").button("option", "disabled", false);
            },
            function () {
                   $("#btnBuscarAP_VMA").button("option", "disabled", false);
            });
}

function llenarDatosUsuarioUndAP(data) {
    $("#lblSuministroAP_VMA").val(data.numInscripcion);
    $("#lblCategoriaAP_VMA").val(data.descCategoria);
    $("#lblTitularAP_VMA").val(data.titular);
    $("#lblDireccionAP_VMA").val(data.direccion);
    $("#lblDescEstadoAP_VMA").val(data.descEstadoUsuarioVma);
    $("#lblCiiuAP_VMA").val(data.codCiiu + "-" + data.descCiiu);
    $("#lblNumUndAP_VMA").val(data.idCorrUsuarioPotencialVMA);
    $("#txtHidCorrAsignacionPlazosAP_VMA").val(data.idCorrUsuarioPotencialVMA);
}

function registrarAsignacionPlazosUnd() {
    var data = {
        idTipoControl: ($("#rdControlDocumentacionAP_VMA").is(":checked")) ? 1 : ($("#rdControlAdecuacionAP_VMA").is(":checked") ? 2 : 3),
        idCorrUsuarioPotencialUnd: $("#txtHidCorrAsignacionPlazosAP_VMA").val(),
        fechaNotificacion: $("#txtFechaNotificacionAP_VMA").val(),
        fechaPlazoMaximoNotificacion: $("#txtFechaNotificacionMaxAP_VMA").val(),
        numCarta: $("#txtnumCartaAP_VMA").val(),
        archivoCarta: JSON.stringify(objectFileBase64AsignacionPlazos("archivoCartaAP_VMA", "mensajeAP_Vma", "nombreArchivoCartaAP_VMA")),
        flagEntregaDocumentos: $("#chkEntregaDocumentosAP_VMA").is(":checked"),
        archivoEntregado: ($("#chkEntregaDocumentosAP_VMA").is(":checked")) ? (JSON.stringify(objectFileBase64AsignacionPlazos("archivoEntregadoAP_VMA", "mensajeAP_Vma", "nombreEntregadoAP_VMA"))) : "",
        idEstadoSituacional: $("#txtIdEstadoSituacionalAP_VMA").val(),
        archivoActa: JSON.stringify(objectFileBase64AsignacionPlazos("archivoActaEntregadoAP_VMA", "mensajeAP_Vma", "nombreEntregadoActaAP_VMA")),
        observacion: $("#txtObservacionAP_VMA").val()
    };
    ajaxGeneral("registrarAsignacionPlazoUnd.htm", data, function () {
        $("#mensajeAP_Vma").html("<span class='lbinfo'>GUARDANDO ASIGNACION DE PLAZO...</span>");
        $("#btnRegistrarAP_VMA").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeAP_Vma").html("<span class='lbFracaso'>" + msg + "</span>");
            $("#btnRegistrarAP_VMA").button("option", "disabled", true);
            $("#btnImprimirAP_VMA").button("option", "disabled", false);
            var inspeccion = JSON.parse(data);
            $("#txtHidCorrAsignacionPlazosAP_VMA").val(inspeccion);
        }, function (msg) {
            $("#mensajeAP_Vma").html(msg);
            $("#btnRegistrarAP_VMA").button("option", "disabled", false);
            // gotoHead();
        }, function (msg) {
            $("#mensajeAP_Vma").html(msg);
            $("#btnRegistrarAP_VMA").button("option", "disabled", false);
            //gotoHead()
        });
    }, function () {}, function () {});
}

function limpiarCamposAPVMA() {
    $("#btnRegistrarAP_VMA").button("option", "disabled", true);
    $("#btnBuscarAP_VMA").button("option", "disabled", false);
    $("#btnImprimirAP_VMA").button("option", "disabled", true);
    $(".fieldAP").val("");
    $(".txtAP").val("");
    $("#archivoCartaAP_VMA").val("");
    mdch("#chkEntregaDocumentosAP_VMA", false);
    $("#archivoEntregadoAP_VMA").val("");
    $("#camposArchivoAP_VMA").hide();
    setMensaje("#mensajeAP_Vma", "INGRESE NUM UND", 1);
    adco("#rdControlDocumentacionAP_VMA", true);
    adco("#rdControlAdecuacionAP_VMA", true);
    adco("#rdObstaculizacionMonitoreoAP_VMA", true);
}
function transformFileToBase64AsignacionPlazos(valor) {
    var archivos = document.getElementById(valor).files;
    var archivo = archivos[0];
    var reader = new FileReader();
    reader.onload = function (event) {
        if (valor == "archivoCartaAP_VMA") {
            document.getElementById('nombreArchivoCartaAP_VMA').value = reader.result;
        } else if (valor == "archivoEntregadoAP_VMA") {
            document.getElementById('nombreEntregadoAP_VMA').value = reader.result;
        } else {
            document.getElementById('nombreEntregadoActaAP_VMA').value = reader.result;
        }
    };
    reader.readAsDataURL(archivo);
}

function objectFileBase64AsignacionPlazos(idFile, lblMsj, cajaTextoBase64) {
    var archivos = document.getElementById(idFile).files;
    if (!archivos.length) {
        setMensaje('#' + lblMsj, 'CARGUE ARCHIVO', MSG.FRACASO);
        return;
    }
    var archivo = archivos[0];
    var fileTransformToBase64 = {};
    var valorCajaTexto = document.getElementById(cajaTextoBase64).value;
    fileTransformToBase64.archivoBase64 = valorCajaTexto;
    fileTransformToBase64.nombreArchivo = archivo.name;
    fileTransformToBase64.extension = archivo.name.split('.').pop();
    fileTransformToBase64.contentType = archivo.type;
    return fileTransformToBase64;
}

