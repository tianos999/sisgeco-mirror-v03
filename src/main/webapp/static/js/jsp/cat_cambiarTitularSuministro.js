function inicializar_cat_cambiarTitularSuministro() {
    $("#btnNuevoSumiUsuarioCTS_Cat").button();
    estilizaBoton("#btnNuevoSumiUsuarioCTS_Cat", BTN.NUEVO);
    $("#btnBuscarSuminCTS_Cat").button();
    estilizaBoton("#btnBuscarSuminCTS_Cat", BTN.BUSCAR);
    $("#btnGuardarNuevoTitularCTS_Cat").button();
    estilizaBoton("#btnGuardarNuevoTitularCTS_Cat", BTN.GUARDAR);

    $("#btnBuscarClienteCTS_Cat").button();
    estilizaBoton("#btnBuscarClienteCTS_Cat", BTN.BUSCAR);
    $("#btnNuevoClienteCTS_Cat").button();
    estilizaBoton("#btnNuevoClienteCTS_Cat", BTN.NUEVO);
    saltoSiguiente("#txtBuscaClienteCTS_Cat", "#btnBuscarClienteCTS_Cat");

    saltoSiguiente("#txtNumInscripcionSumiUsuarioCTS_Cat", "#btnBuscarSuminCTS_Cat", "num");


    buscaEscogeSuministro({
        input: '#txtNumInscripcionSumiUsuarioCTS_Cat',
        btn: '#btnBuscarSuminCTS_Cat'
    });
    $("#btnBuscarSuminCTS_Cat").click(function () {
        var prueba = [
            {
                id: "#txtNumInscripcionSumiUsuarioCTS_Cat",
                descripcion: "NUM_INSCRIPCI&Oacute;N"
            }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if ($.trim(mensaje).length != 0) {
            $("#mensaSumiUsuarioCTS_Cat").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            $("#txtNumInscripcionSumiUsuarioCTS_Cat").focus();
            return;
        }
        var numInscripcion = $("#txtNumInscripcionSumiUsuarioCTS_Cat").val();
        obtenerTitularPropietarioSuministroCTS_Cat(numInscripcion);
    });

    $("#btnNuevoSumiUsuarioCTS_Cat").click(function () {
        $("#dialog-nuevoCTS_Cat").dialog("open");
    });

    $("#btnGuardarNuevoTitularCTS_Cat").click(function () {
        verificarGuardarTitularPropietarioSuministroCTS_Cat();
    });

    crearDialogMensajeConfirmacion("#dialog-nuevoCTS_Cat", null, function () {
        $("#dialog-nuevoCTS_Cat").dialog("close");
        recargarTitularPropietarioSuministroCTS_Cat();
        $("#txtNumInscripcionSumiUsuarioCTS_Cat").focus();
    }, null, "&#191; DESEA LIMPIAR EL FORMULARIO\x3F");

    crearDialogMensajeConfirmacion("#dialog-registrarCTS_Cat", null, function () {
        guardarTitularPropietarioSuministroCTS_Cat();
        $("#dialog-registrarCTS_Cat").dialog('close');
    }, null, "\xBFEST\xC1 SEGURO DE GUARDAR TITULAR DE SUMINISTRO\x3F <br> AL ACTUALIZAR EL TITULAR DEL SUMINISTRO, SE ACTUALIZAR\xC1 TAMBI\xC9N EL TITULAR DEL PREDIO Y EL RESPONSABLE DE LAS UNIDADES DE USO");

    $("#btnBuscarClienteCTS_Cat").click(function () {
        $("#mensaSumiUsuarioCTS_Cat").text("");
        var tam;
        var tipoDoc;
        tam = tamanioTipoDocCliente($("#txtIdTipoDocuActuCTS_Cat").val());
        tipoDoc = $("#txtIdTipoDocuActuCTS_Cat").val();
        var prueba = [{
                id: "#txtBuscaClienteCTS_Cat",
                descripcion: "NUM_DOC"
            }];
        var mensaje = evaluarCamposVacios(prueba);
        if ($.trim(mensaje).length != 0) {
            $("#mensaSumiUsuarioCTS_Cat").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            $("#txtBuscaClienteCTS_Cat").focus();
        } else {
            if ($("#txtBuscaClienteCTS_Cat").val().length >= tam)
                buscarClienteCTS_Cat($("#txtBuscaClienteCTS_Cat").val(), tipoDoc);
            else
                $("#mensaSumiUsuarioCTS_Cat").html("<span class='lbFracaso'> DEBE ESCRIBIR " + tam + " DIGITOS</span>")
        }
    });

    $("#btnNuevoClienteCTS_Cat").click(function () {
        $("#txtIdTipoDocuActuCTS_Cat").attr("disabled", false);
        $("#txtBuscaClienteCTS_Cat").attr("disabled", false);
        $("#btnNuevoClienteCTS_Cat").hide();
        $("#btnBuscarClienteCTS_Cat").show();
        $("#txtNombreRegRespCTS_Cat").val("");
        $("#txtDirCorrRegRespCTS_Cat").val("");
        $("#txtBuscaClienteCTS_Cat").focus();
    });

    $("#btnNuevoClienteCTS_Cat").hide();

}

function limpiarCTS_Cat() {
    $(".dsCTS_Cat").val("");
}

function limpiarDataClienteCTS_Cat() {
    $(".dataClienteCTS_cat").val("");
}

function obtenerTitularPropietarioSuministroCTS_Cat(numInscripcion) {
    var data = new Object();
    data.numInscri = numInscripcion;
    ajaxGeneral("buscarTitularSuministro.htm", data,
            function () {
                $("#btnBuscarSuminCTS_Cat").blur();
                setMensaje("#mensaSumiUsuarioCTS_Cat", "BUSCANDO...", 1);
                $("#btnBuscarSuminCTS_Cat").button("option", "disabled", true);
                $("#btnNuevoSumiUsuarioCTS_Cat").button("option", "disabled", true);
                limpiarCTS_Cat();
                limpiarDataClienteCTS_Cat();
                adcoui("#btnGuardarNuevoTitularCTS_Cat", false);
                adco("#txtIdTipoDocuActuCTS_Cat",false);
                adco("#txtBuscaClienteCTS_Cat",false);
            }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datat = JSON.parse(data);
            $("#txtDirCTS_Cat").val(decodificaHtml(datat.dirPredio));
            $("#txtCodCatCTS_Cat").val(datat.codCatastral);
            $("#txtNumInscripcionCTS_Cat").val(numInscripcion);
            asignarValorAC("#txtIdTipoDocuActuCTS_Cat", "#txtDescTipoDocuActuCTS_Cat", '1');
            maxlengthTipoDocCliente('1', "#txtBuscaClienteCTS_Cat");

            if (!datat.habilitado || datat.idTipoSumi == "3") {
                if (datat.idTipoSumi == "3") {
                    if (!datat.habilitado) {
                        msg = "<span class='lbFracaso'>" + "SUMINISTRO ES AREA COMUN Y ESTA ANULADO: " + $.trim(msg.split(">")[1]) + ">";
                    } else {
                        msg = "<span class='lbFracaso'>" + "SUMINISTRO ES AREA COMUN:  " + $.trim(msg.split(">")[1]) + ">";
                    }
                } else {
                    msg = "<span class='lbFracaso'>" + "SUMINISTRO ANULADO: " + $.trim(msg.split(">")[1]) + ">";
                }
                $("#btnNuevoSumiUsuarioCTS_Cat").button("option", "disabled", true);
            } else {
                $("#btnNuevoSumiUsuarioCTS_Cat").button("option", "disabled", false);
            }
            $("#mensaSumiUsuarioCTS_Cat").html(msg);
            var listaResponsables = datat.listaSumiUsu;
            buscarSuministroTitularPropietarioCTS_Cat(listaResponsables, numInscripcion, datat.habilitado);
        }, function (msg) {
            setMensaje("#mensaSumiUsuarioCTS_Cat", msg, 0);
            $("#listSumiUsuarios").clearGridData();
            $("#listSumiUsuarios").trigger('reloadGrid');
            $("#txtNumInscripcionSumiUsuarioCTS_Cat").focus();
        }, function (msg) {
            setMensaje("#mensaSumiUsuarioCTS_Cat", msg, 0);
            $("#listSumiUsuarios").clearGridData();
            $("#listSumiUsuarios").trigger('reloadGrid');
            $("#txtNumInscripcionSumiUsuarioCTS_Cat").focus();
        });
    }, function () {
    }, function () {
        $("#btnBuscarSuminCTS_Cat").button("option", "disabled", false);
    });
}

function buscarSuministroTitularPropietarioCTS_Cat(listaResponsables, numInscripcion, habilitado) {
    if (listaResponsables != null) {
        var hayResponsable = false;
        for (var i in listaResponsables) {
            var responsable = listaResponsables[i];
            if (responsable.idTipoResponsable == TIPO_RESPONSABLE.PROPIETARIO) {
                hayResponsable = true;
                $("#txtNombreTitularCTS_Cat").val(responsable.nombreRes);
                $("#txtDocumentoTitularCTS_Cat").val(responsable.descTipoDocumento + " " + responsable.numDocu);
                $("#txtNumUsuarioCTS_Cat").val(responsable.numAuto);
            }
        }
    }

    if (hayResponsable) {
        var numDocIgualNumInsc = Number(responsable.numDocu) == Number(numInscripcion);
        var idTipoDocumentoIsNine = responsable.tipoDocu === TIPO_DOCUMENTO.CORRE_PRO_DIS;
        adcoui("#btnBuscarClienteCTS_Cat", (habilitado && numDocIgualNumInsc && idTipoDocumentoIsNine));
        if (!idTipoDocumentoIsNine) {
            setMensaje("#mensaSumiUsuarioCTS_Cat", 'TIPO DE DOCUMENTO DE TITULAR NO ES CORRE.PRO-DIS.', MSG.FRACASO);
        } else if (!numDocIgualNumInsc) {
            setMensaje("#mensaSumiUsuarioCTS_Cat", 'N\xDAMERO DE DOCUMENTO DE TITULAR NO ES IGUAL A N\xDAMERO DE INSCRIPCI\xD3N', MSG.FRACASO);
        } else {
            adco("#txtIdTipoDocuActuCTS_Cat", true);
            adco("#txtBuscaClienteCTS_Cat", true);
            $("#btnBuscarClienteCTS_Cat").show();
            $("#btnNuevoClienteCTS_Cat").hide();
            $("#txtBuscaClienteCTS_Cat").focus();
        }
    }
}

function after_ready_cat_cambiarTitularSuministro(listaTipoDocu) {
    $("#txtNumInscripcionSumiUsuarioCTS_Cat").focus();
    cargaDataAutoComp(listaTipoDocu, "#txtIdTipoDocuActuCTS_Cat", "#txtDescTipoDocuActuCTS_Cat", "#txtBuscaClienteCTS_Cat",
            function (idTipoDoc) {
                maxlengthTipoDocCliente(idTipoDoc, "#txtBuscaClienteCTS_Cat");
            }, null, "3007");
}

function recargarTitularPropietarioSuministroCTS_Cat() {
    cargaDinamicoComercial($("#idFlujoCTS_Cat").val(), "accionRecargarCambiarTitularSuministro", "#cambiarTitularSuministroPadre");
}

function buscarClienteCTS_Cat(valor, tipoDoc) {
    var data = new Object();
    data.idCliente = valor;
    data.tipoDocumento = tipoDoc;
    ajaxGeneral("buscarClientePK.htm", data, function () {
        setMensaje("#mensaSumiUsuarioCTS_Cat", "BUSCANDO...", 1);
        $("#btnBuscarClienteCTS_Cat").button("option", "disabled", true);
        $("#btnBuscarClienteCTS_Cat").blur();
        $("#btnGuardarNuevoTitularCTS_Cat").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datat = JSON.parse(data);
            $("#mensaSumiUsuarioCTS_Cat").html("<span class='lbinfo2'>CLIENTE ENCONTRADO</span>");
            $("#txtNombreRegRespCTS_Cat").val(datat.nombreCompletoCliente);
            $("#txtDirCorrRegRespCTS_Cat").val(decodificaHtml(datat.to_ClienteDireccion.direccionCompleta));
            $("#btnGuardarNuevoTitularCTS_Cat").button("option", "disabled", false);
            $("#txtIdTipoResponsableCTS_Cat").attr('disabled', false);
            $("#txtIdTipoDocuActuCTS_Cat").attr("disabled", true);
            $("#txtBuscaClienteCTS_Cat").attr("disabled", true);
            $("#btnGuardarNuevoTitularCTS_Cat").focus();
            $("#btnNuevoClienteCTS_Cat").show();
            $("#btnBuscarClienteCTS_Cat").hide();
            $("#txtIdProvinciaCTS_Cat").val(datat.to_ClienteDireccion.idProvincia);
            $("#txtIdDistritoCTS_Cat").val(datat.to_ClienteDireccion.idDistrito);
        }, function (msg) {
            $("#mensaSumiUsuarioCTS_Cat").html(msg);
            $("#txtBuscaClienteCTS_Cat").focus();
        }, function (msg) {
            $("#mensaSumiUsuarioCTS_Cat").html(msg);
            $("#txtBuscaClienteCTS_Cat").focus();
        });
    }, function (jqXHR, textStatus, errorThrown) {
        $("#mensaSumiUsuarioCTS_Cat").html("<span class='lbFracaso'> " + textStatus + "</span>");
    }, function () {
        $("#btnBuscarClienteCTS_Cat").button("option", "disabled", false);
    });
}

function verificarGuardarTitularPropietarioSuministroCTS_Cat() {
    var prueba = [{
            id: "#txtIdTipoDocuActuCTS_Cat",
            descripcion: "TIPO_DOC"
        },
        {
            id: "#txtBuscaClienteCTS_Cat",
            descripcion: "NUM_DOC"
        },
        {
            id: "#txtNumInscripcionCTS_Cat",
            descripcion: "NUM_INSCRIPCION"
        },
        {
            id: "#txtNombreRegRespCTS_Cat",
            descripcion: "NOMBRE_CLIENTE"
        },
        {
            id: "#txtDirCorrRegRespCTS_Cat",
            descripcion: "DIRECCION_CLIENTE"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length != 0) {
        setMensaje("#mensaSumiUsuarioCTS_Cat", "CAMPOS FALTANTES: " + mensaje, 3)
        return;
    }
    $("#dialog-registrarCTS_Cat").dialog('open');
}

function guardarTitularPropietarioSuministroCTS_Cat() {
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaCTS_Cat").val();
    data.idDistrito = $("#txtIdDistritoCTS_Cat").val();
    data.numInscri = $("#txtNumInscripcionCTS_Cat").val();
    data.numSumiUsu = $("#txtNumUsuarioCTS_Cat").val();
    data.idTipoResponsable = TIPO_RESPONSABLE.PROPIETARIO;
    data.idTipoDocu = $("#txtIdTipoDocuActuCTS_Cat").val();
    data.idCliente = $("#txtBuscaClienteCTS_Cat").val();

    ajaxGeneral("reemplazarTitularSuministro.htm", data, function () {
        $("#mensaSumiUsuarioCTS_Cat").html("<span class='lbinfo2'>GUARDANDO...</span>");
        $("#btnBuscarSuminCTS_Cat").button("option", "disabled", true);
        $("#btnGuardarNuevoTitularCTS_Cat").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#btnBuscarClienteCTS_Cat").button('option', 'disabled', true);
            $("#txtBuscaClienteCTS_Cat").attr('disabled', true);
            $("#mensaSumiUsuarioCTS_Cat").html(msg);
            $("#btnGuardarNuevoTitularCTS_Cat").button('option', 'disabled', true);
            $("#btnBuscarSuminCTS_Cat").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensaSumiUsuarioCTS_Cat").html(msg);
            $("#btnGuardarNuevoTitularCTS_Cat").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensaSumiUsuarioCTS_Cat").html(msg);
            $("#btnGuardarNuevoTitularCTS_Cat").button('option', 'disabled', false);
        });
    }, function (jqXHR, textStatus, errorThrown) {
        $("#mensaSumiUsuarioCTS_Cat").html("<span class='lbFracaso'> " + textStatus + "</span>");
    }, function () {

    });
}