function inicializar_mac_mantenimientoChoferDetalle() {
    crearComponentesMChD_Mac();
    asignarEventosMChD_Mac();
    iniciarMChD_Mac();
}

function crearComponentesMChD_Mac() {
    $("#btnGuardarMChD_Mac").button();
    estilizaBoton("#btnGuardarMChD_Mac", BTN.GUARDAR);
    $("#btnRegresarMChD_Mac").button();
    estilizaBoton("#btnRegresarMChD_Mac", BTN.ATRAS_REGRESAR);

    cargaDataAutoComp($.grep(listasTOMChD_Mac.listaTipoDocs, function (tipoDoc) {
        return tipoDoc.id === TIPO_DOCUMENTO.DNI || tipoDoc.id === TIPO_DOCUMENTO.CARNET_EXTRANJERIA;
    }), "#txtIdTipoDocMChD_Mac", "#txtDescTipoDocMChD_Mac", "#txtNumDocMChD_Mac", function () {
        setMaxLengthToTextNumDoc("#txtIdTipoDocMChD_Mac", "#txtNumDocMChD_Mac");
    }, 1, null);

    crearDialogMensajeConfirmacion("#dialog-registrarChoferMChD_Mac", null, function () {
        guardarChoferMChD_Mac();
    }, null, "\xBF EST\xC1 SEGURO QUE DESEA GUARDAR LOS DATOS DEL CHOFER \x3F");
}

function iniciarMChD_Mac() {
    prepararComponentesMChD_Mac();
    llenarFormularioMChD_Mac();
}

function prepararComponentesMChD_Mac() {
    adco("#txtIdTipoDocMChD_Mac", esNuevoChofer);
    radco("#txtIdTipoDocMChD_Mac", !esNuevoChofer);
    adco("#txtNumDocMChD_Mac", esNuevoChofer);
    radco("#txtNumDocMChD_Mac", !esNuevoChofer);
    if (esNuevoChofer) {
        $("#txtIdTipoDocMChD_Mac").focus();
    } else {
        $("#txtNombresMChD_Mac").focus();
    }
}

function llenarFormularioMChD_Mac() {
    if (!esNuevoChofer) {
        var chofer = JSON.parse(toChofer);
        asignarValorAC("#txtIdTipoDocMChD_Mac", "#txtDescTipoDocMChD_Mac", chofer.idTipoDocumentoT);
        $("#txtNumDocMChD_Mac").val(chofer.idChofer);
        $("#txtNombresMChD_Mac").val(chofer.nombreChofer);
        $("#txtApePatChoMChD_Mac").val(chofer.apellidoPaterno);
        $("#txtApeMatChoMChD_Mac").val(chofer.apellidoMaterno);
        $("#txtDirChoMChD_Mac").val(chofer.direccionChofer);
        $("#txtLicChoMChD_Mac").val(chofer.numLicencia);
        $("#txtTelChoMChD_Mac").val(chofer.telefonoChofer);
    }
}

function asignarEventosMChD_Mac() {
    saltoSiguiente("#txtNumDocMChD_Mac", "#txtNombresMChD_Mac");
    saltoSiguiente("#txtNombresMChD_Mac", "#txtApePatChoMChD_Mac");
    saltoSiguiente("#txtApePatChoMChD_Mac", "#txtApeMatChoMChD_Mac");
    saltoSiguiente("#txtApeMatChoMChD_Mac", "#txtDirChoMChD_Mac");
    saltoSiguiente("#txtDirChoMChD_Mac", "#txtLicChoMChD_Mac");
    saltoSiguiente("#txtLicChoMChD_Mac", "#txtTelChoMChD_Mac");
    saltoSiguiente("#txtTelChoMChD_Mac", "#btnGuardarMChD_Mac");

    $("#btnGuardarMChD_Mac").click(function () {
        evaluarComponentesEnviarMChD_Mac();
    });

    $("#btnRegresarMChD_Mac").click(function () {
        cargaDinamicoComercial($("#idFlujoMChD_Mac").val(), "regresar", $("#divPadreMantChofer_Mac"), {});
    });
}

function evaluarComponentesEnviarMChD_Mac() {
    var componentes = [{
            id: "#txtIdTipoDocMChD_Mac",
            descripcion: "TIPO_DOCUMENTO"
        }, {
            id: "#txtNumDocMChD_Mac",
            descripcion: "N\xDAMERO_DOCUMENTO"
        }, {
            id: "#txtNombresMChD_Mac",
            descripcion: "NOMBRES_CHOFER"
        }, {
            id: "#txtApePatChoMChD_Mac",
            descripcion: "APELLIDO_PATERNO"
        }, {
            id: "#txtApeMatChoMChD_Mac",
            descripcion: "APELLIDO_MATERNO"
        }, {
            id: "#txtLicChoMChD_Mac",
            descripcion: "LICENCIA_CONDUCIR"
        }
    ];
    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeMChD_Mac", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return;
    }
    if (esNuevoChofer) {
        var longitud = Number($("#txtNumDocMChD_Mac").attr("maxlength"));
        if ($("#txtNumDocMChD_Mac").val().length !== longitud) {
            setMensaje("#mensajeMChD_Mac", "DOCUMENTO INV\xC1LIDO, DEBE TENER " + longitud + " N\xDAMEROS", MSG.FRACASO);
            $("#txtNumDocMChD_Mac").focus();
            return;
        }
    }
    $("#dialog-registrarChoferMChD_Mac").dialog("open");
}

function guardarChoferMChD_Mac() {
    var msjeAntes = esNuevoChofer ? "REGISTRANDO NUEVO CHOFER." : "ACTUALIZANDO DATOS DEL CHOFER.";
    var exito = false;
    var toChofer = getTOChoferMChD_Mac();
    ajaxGeneral("administrarDetalleChofer.htm", {
        esNuevo: esNuevoChofer,
        toChofer: toChofer
    },
    function () {
        setMensaje("#mensajeMChD_Mac", msjeAntes + " ESPERE POR FAVOR...", MSG.INFO);
        habilitarComponentesChoferMChD_Mac(false);
        adcoui("#btnGuardarMChD_Mac", false);
        adcoui("#btnRegresarMChD_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensajeMChD_Mac", mensaje, MSG.INFO2);
                    exito = true;
                    setTimeout(function () {
                        $("#btnRegresarMChD_Mac").click();
                    }, T_NORMAL);
                }, function (mensaje) {
            setMensaje("#mensajeMChD_Mac", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeMChD_Mac", mensaje, MSG.EXCEPTION);
        });
    }, function () {
    }, function () {
        habilitarComponentesChoferMChD_Mac(true);
        adcoui("#btnRegresarMChD_Mac", true);
        adcoui("#btnGuardarMChD_Mac", !exito);
    });
}

function getTOChoferMChD_Mac() {
    return JSON.stringify({
        idTipoDocumentoT: $("#txtIdTipoDocMChD_Mac").val().trim(),
        idChofer: $("#txtNumDocMChD_Mac").val().trim(),
        nombreChofer: $("#txtNombresMChD_Mac").val().trim(),
        apellidoPaterno: $("#txtApePatChoMChD_Mac").val().trim(),
        apellidoMaterno: $("#txtApeMatChoMChD_Mac").val().trim(),
        telefonoChofer: $("#txtTelChoMChD_Mac").val().trim(),
        numLicencia: $("#txtLicChoMChD_Mac").val().trim(),
        direccionChofer: esn($("#txtDirChoMChD_Mac").val())
    });
}

function habilitarComponentesChoferMChD_Mac(modo) {
    if (esNuevoChofer) {
        adco("#txtIdTipoDocMChD_Mac", modo);
        adco("#txtNumDocMChD_Mac", modo);
    }
    adco("#txtNombresMChD_Mac", modo);
    adco("#txtApePatChoMChD_Mac", modo);
    adco("#txtApeMatChoMChD_Mac", modo);
    adco("#txtLicChoMChD_Mac", modo);
    adco("#txtTelChoMChD_Mac", modo);
    adco("#txtDirChoMChD_Mac", modo);
}