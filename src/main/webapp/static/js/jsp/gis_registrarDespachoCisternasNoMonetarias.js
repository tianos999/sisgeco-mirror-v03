
function iniciarRegistroDespachoCisternaHidrojetNoMonetario(listaProvincias, usuarioProvincia, usuarioDistrito, listaAnio, listaTipoVehiculo) {
    cargaDataAutoComp(listaAnio, "#txtIdAnioDCNM_GIS", "#txtDescAnioDCNM_GIS", "#txtFechaDCNM_GIS", null, null, "20001");
    cargaDataAutoComp(listaTipoVehiculo, "#txtIdTipoVehiculoDCNM_GIS", "#txtDesTipoVehiculoDCNM_GIS", "#txtFechaDCNM_GIS", null, null, "9150");

    llenarProvinciaDistritoDespachoCisternaHidrojetNoMonetario(listaProvincias, usuarioProvincia, usuarioDistrito);
    $("#txtFechaDCNM_GIS").datepicker({
        firstDay: 1
    });
    $("#btnRegistrarDCNM_GIS").button();
    $("#btnNuevoDCNM_GIS").button();
    estilizaBoton("#btnNuevoDCNM_GIS", BTN.NUEVO);
    estilizaBoton("#btnRegistrarDCNM_GIS", BTN.GUARDAR);
    $("#btnNuevoDCNM_GIS").click(function () {
        limpiarCamposRDCNM();
    });
    $("#btnRegistrarDCNM_GIS").click(function () {
        if (validarCamposRegistroDespachoCisternaHidrojetNoMonetario()) {
            $("#dialog-ConfirmarRegistrarDespachoCisternaHidrojetNoMonetarioDCNM_GIS").dialog("open");
        }
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmarRegistrarDespachoCisternaHidrojetNoMonetarioDCNM_GIS", null, function () {
        obtenerDatosRegistroDespachoCisternaHidrojetNoMonetario();
    }, null, "&#191;DESEA REGISTRAR EL DESPACHO DE CISTERNA Y/O HIDROJET NO MONETARIA?");

    saltoSiguiente("#txtIdDistritoDCNM_GIS", "#txtFechaDCNM_GIS");
    saltoSiguiente("#txtIdAnioDCNM_GIS", "#txtFechaDCNM_GIS");
    saltoSiguiente("#txtFechaDCNM_GIS", "#txtPlacaVehiculoDCNM_GIS");
    saltoSiguiente("#txtPlacaVehiculoDCNM_GIS", "#txtCapacidadAlmacenamientoDCNM_GIS");
    saltoSiguiente("#txtCapacidadAlmacenamientoDCNM_GIS", "#txtSurtidorDCNM_GIS");
    saltoSiguiente("#txtSurtidorDCNM_GIS", "#txtDestinoDCNM_GIS");
    saltoSiguiente("#txtDestinoDCNM_GIS", "#txtLecturaInicialDCNM_GIS");
    saltoSiguiente("#txtLecturaInicialDCNM_GIS", "#txtLecturaFinalDCNM_GIS");
    saltoSiguiente("#txtLecturaFinalDCNM_GIS", "#txtVolumenDespachadoDCNM_GIS");
    saltoSiguiente("#txtVolumenDespachadoDCNM_GIS", "#txtObservacionDCNM_GIS");
    saltoSiguiente("#txtObservacionDCNM_GIS", "#btnRegistrarDCNM_GIS");
}

function llenarProvinciaDistritoDespachoCisternaHidrojetNoMonetario(listaProvincias, usuarioProvincia, usuarioDistrito) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaDCNM_GIS",
        descCompProvincia: "#txtDesProvinciaDCNM_GIS",
        idCompDistrito: "#txtIdDistritoDCNM_GIS",
        descCompDistrito: "#txtDesDistritoDCNM_GIS",
        idCompSiguiente: "#txtIdAnioDCNM_GIS"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

}


function limpiarCamposRDCNM() {
    $(".textoDespCist").val("");
    $("#btnRegistrarDCNM_GIS").button("option", "disabled", false);
    setMensaje("#mensajeDCNM_GIS", "INGRESE DATOS", 1);
}



function soloNumerosEnterosDecimales(e) {
    var key = e.charCode;
    if ((key >= 48 && key <= 57) || key == 46) {
        return key;
    }
    if (key == 45 && e.delegateTarget.textLength == 0) {
        return key;
    }
}

function validarCamposParaCalcularDatos() {
    var prueba = [
        {
            id: "#txtDiametroOrificioDCNM_GIS",
            descripcion: "DIAMETRO_ORIFICIO"
        },
        {
            id: "#txtPresionDCNM_GIS",
            descripcion: "PRESION"
        },
        {
            id: "#txtHoraInicioDCNM_GIS",
            descripcion: "HORA_INICIO"
        },
        {
            id: "#txtHoraFinDCNM_GIS",
            descripcion: "HORA_FIN"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeDCNM_GIS").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        return false;
    } else {
        $("#mensajeDCNM_GIS").html("");

        return true;
    }
}

function validarCamposRegistroDespachoCisternaHidrojetNoMonetario() {
    var prueba = [{
            id: "#txtIdProvinciaDCNM_GIS",
            descripcion: "PROVINCIA"
        },
        {
            id: "#txtIdDistritoDCNM_GIS",
            descripcion: "DISTRITO"
        },
        {
            id: "#txtIdAnioDCNM_GIS",
            descripcion: "PERIODO"
        },
        {
            id: "#txtFechaDCNM_GIS",
            descripcion: "FECHA"
        },
        {
            id: "#txtPlacaVehiculoDCNM_GIS",
            descripcion: "PLACA_VEHICULO"
        },
        {
            id: "#txtCapacidadAlmacenamientoDCNM_GIS",
            descripcion: "CAPACIDAD_ALMACENAMIENTO"
        },
        {
            id: "#txtSurtidorDCNM_GIS",
            descripcion: "SURTIDOR"
        },
        {
            id: "#txtDestinoDCNM_GIS",
            descripcion: "DESTINO"
        },
        {
            id: "#txtLecturaInicialDCNM_GIS",
            descripcion: "LECTURA_INICIAL"
        },
        {
            id: "#txtLecturaFinalDCNM_GIS",
            descripcion: "LECTURA_FINAL"
        },
        {
            id: "#txtVolumenDespachadoDCNM_GIS",
            descripcion: "VOLUMEN_DESPACHADO"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeDCNM_GIS").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        return false;
    } else {
        $("#mensajeDCNM_GIS").html("");

        return true;
    }
}

function obtenerDatosRegistroDespachoCisternaHidrojetNoMonetario() {
    var dataToJSON = {
        idProvincia: $("#txtIdProvinciaDCNM_GIS").val(),
        idDistrito: $("#txtIdDistritoDCNM_GIS").val(),
        periodo: $("#txtIdAnioDCNM_GIS").val(),
        fecha: $("#txtFechaDCNM_GIS").val(),
        tipoVehiculo: $("#txtIdTipoVehiculoDCNM_GIS").val(),
        placaVehiculo: $("#txtPlacaVehiculoDCNM_GIS").val(),
        capacidadAlmacenamiento: $("#txtCapacidadAlmacenamientoDCNM_GIS").val(),
        surtidor: $("#txtSurtidorDCNM_GIS").val(),
        destino: $("#txtDestinoDCNM_GIS").val(),
        lecturaInicial: $("#txtLecturaInicialDCNM_GIS").val(),
        lecturaFinal: $("#txtLecturaFinalDCNM_GIS").val(),
        volumenDespachado: $("#txtVolumenDespachadoDCNM_GIS").val(),
        observacion: $("#txtObservacionDCNM_GIS").val()
    };
    ajaxGeneral("registrarDespachoCisternaHidrojetNoMonetario.htm", dataToJSON, function () {
        $("#mensajeDCNM_GIS").html("<span class='lbinfo'>REGISTRANDO DESPACHO DE CISTERNA NO MONETARIA...</span>");
        $("#btnRegistrarDCNM_GIS").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeDCNM_GIS").html(msg);
            $("#btnRegistrarDCNM_GIS").button("option", "disabled", true);
            gotoHead();

        }, function (msg) {
            $("#mensajeDCNM_GIS").html(msg);
            $("#btnRegistrarDCNM_GIS").button("option", "disabled", false);
            // gotoHead();
        }, function (msg) {
            $("#btnRegistrarDCNM_GIS").button("option", "disabled", false);
            $("#mensajeDCNM_GIS").html(msg);
            //gotoHead()
        });
    }, function () {}, function () {});
}