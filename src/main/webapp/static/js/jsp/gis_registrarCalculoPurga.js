
function iniciarRegistroCalculoPurga(listaProvincias, usuarioProvincia, usuarioDistrito, listaAnio, listaTipoTrabajo) {
    cargaDataAutoComp(listaAnio, "#txtIdAnioCP_GIS", "#txtDescAnioCP_GIS", "#txtFechaCP_GIS", null, null, "20001");
    cargaDataAutoComp(listaTipoTrabajo, "#txtIdTipoTrabajoCP_GIS", "#txtDescTipoTrabajoCP_GIS", "#txtLatitudCP_GIS");
    llenarProvinciaDistritoCalculoPurga(listaProvincias, usuarioProvincia, usuarioDistrito);
    $("#txtFechaCP_GIS").datepicker({
        firstDay: 1
    });
    $("#txtHoraInicioCP_GIS").mask("Hn:Nn:Nn");
    $("#txtHoraFinCP_GIS").mask("Hn:Nn:Nn");
    $("#btnRegistrarCP_GIS").button();
    $("#btnNuevoCP_GIS").button();
    $("#btnCalcularCP_GIS").button();
    estilizaBoton("#btnNuevoCP_GIS", BTN.NUEVO);
    estilizaBoton("#btnCalcularCP_GIS", BTN.ACEPTAR);
    estilizaBoton("#btnRegistrarCP_GIS", BTN.GUARDAR);
    $("#btnNuevoCP_GIS").click(function () {
        limpiarCamposRCP();
    });
    $("#btnRegistrarCP_GIS").click(function () {
        if (validarCamposRegistroCalculoPurga()) {
            $("#dialog-ConfirmarRegistrarCalculoPurgaCP_GIS").dialog("open");
        }
    });
    $("#btnCalcularCP_GIS").click(function () {
        if (validarCamposParaCalcularDatos()) {
            calcularDatosRCP();
        }
    });

    crearDialogMensajeConfirmacion("#dialog-ConfirmarRegistrarCalculoPurgaCP_GIS", null, function () {
        obtenerDatosRegistroCalculoPurga();
    }, null, "&#191;DESEA REGISTRAR EL C&aacute;LCULO DE PURGA&#63;");

    $("#txtLatitudCP_GIS").bind('keypress', function (e) {
        if (!soloNumeros(e)) {
            e.preventDefault();
        }
    });
    $("#txtLongitudCP_GIS").bind('keypress', function (e) {
        if (!soloNumeros(e)) {
            e.preventDefault();
        }
    });


}

function soloNumeros(e){
    var key = e.charCode;
    return key >= 48 && key <= 57  || key==45 || key==46;
}

function llenarProvinciaDistritoCalculoPurga(listaProvincias, usuarioProvincia, usuarioDistrito) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaCP_GIS",
        descCompProvincia: "#txtDesProvinciaCP_GIS",
        idCompDistrito: "#txtIdDistritoCP_GIS",
        descCompDistrito: "#txtDesDistritoCP_GIS",
        idCompSiguiente: "#txtIdAnioCP_GIS"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

}

function calcularDatosRCP() {
   setMensaje("#mensajeCP_GIS", "", 3);
    var a = new Date("February 12, 2014 " + $("#txtHoraFinCP_GIS").val());
    var b = new Date("February 12, 2014 " + $("#txtHoraInicioCP_GIS").val());
    //La diferencia se da en milisegundos así que debes dividir entre 1000
    var timePurga = ((a - b) / 1000) / 60;
    if (timePurga >= 0) {
        $("#txtTiempoPurgaCP_GIS").val(timePurga.toFixed(3));
        //calculando caudal
        var pot1 = Math.pow((($("#txtDiametroOrificioCP_GIS").val()) / 1000), 2);
        var pot2 = Math.pow(($("#txtPresionCP_GIS").val()) * 19.62, 0.5);
        var caudal = (0.75 * 0.7854 * pot1 * pot2).toFixed(3);
        $("#txtCaudalCP_GIS").val(caudal);
        //CALCULANDO VOLUMEN
        var volumen = ((timePurga * caudal) * 60).toFixed(3);
        $("#txtVolumenCP_GIS").val(volumen);
        //CAUDAL*TIEMPO DE PURGA*60
    } else {
        setMensaje("#mensajeCP_GIS", "LA HORA FIN ES MENOR A LA FECHA INICIO", 3);
        $("#txtHoraFinCP_GIS").focus();
        $("#txtTiempoPurgaCP_GIS").val("");
        $("#txtCaudalCP_GIS").val("");
        $("#txtVolumenCP_GIS").val("");
    }

}

function limpiarCamposRCP() {
    $(".textoPurga").val("");
    setMensaje("#mensajeCP_GIS", "INGRESE DATOS", 1);
}

function limpiarCamposParaCalcular(e) {
    $("#txtTiempoPurgaCP_GIS").val("");
    $("#txtCaudalCP_GIS").val("");
    $("#txtVolumenCP_GIS").val("");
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
            id: "#txtDiametroOrificioCP_GIS",
            descripcion: "DIAMETRO_ORIFICIO"
        },
        {
            id: "#txtPresionCP_GIS",
            descripcion: "PRESION"
        },
        {
            id: "#txtHoraInicioCP_GIS",
            descripcion: "HORA_INICIO"
        },
        {
            id: "#txtHoraFinCP_GIS",
            descripcion: "HORA_FIN"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeCP_GIS").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        return false;
    } else {
        $("#mensajeCP_GIS").html("");

        return true;
    }
}

function validarCamposRegistroCalculoPurga() {
    var prueba = [{
            id: "#txtIdProvinciaCP_GIS",
            descripcion: "PROVINCIA"
        },
        {
            id: "#txtIdDistritoCP_GIS",
            descripcion: "DISTRITO"
        },
        {
            id: "#txtIdAnioCP_GIS",
            descripcion: "PERIODO"
        },
        {
            id: "#txtFechaCP_GIS",
            descripcion: "FECHA"
        },
        {
            id: "#txtDireccionCP_GIS",
            descripcion: "DIRECCION"
        },
        {
            id: "#txtIdTipoTrabajoCP_GIS",
            descripcion: "TIPO_TRABAJO"
        },
        {
            id: "#txtLatitudCP_GIS",
            descripcion: "LATITUD"
        },
        {
            id: "#txtLongitudCP_GIS",
            descripcion: "LONGITUD"
        },
        {
            id: "#txtDiametroOrificioCP_GIS",
            descripcion: "DIAMETRO_ORIFICIO"
        },
        {
            id: "#txtPresionCP_GIS",
            descripcion: "PRESION"
        },
        {
            id: "#txtHoraInicioCP_GIS",
            descripcion: "HORA_INICIO"
        },
        {
            id: "#txtHoraFinCP_GIS",
            descripcion: "HORA_FIN"
        },
        {
            id: "#txtTiempoPurgaCP_GIS",
            descripcion: "TIEMPO_PURGA"
        },
        {
            id: "#txtCaudalCP_GIS",
            descripcion: "CAUDAL"
        },
        {
            id: "#txtVolumenCP_GIS",
            descripcion: "VOLUMEN"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeCP_GIS").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        return false;
    } else {
        $("#mensajeCP_GIS").html("");

        return true;
    }
}

function obtenerDatosRegistroCalculoPurga() {
    var dataToJSON = {
        idProvincia: $("#txtIdProvinciaCP_GIS").val(),
        idDistrito: $("#txtIdDistritoCP_GIS").val(),
        periodo: $("#txtIdAnioCP_GIS").val(),
        fecha: $("#txtFechaCP_GIS").val(),
        direccion: $("#txtDireccionCP_GIS").val(),
        tipoTrabajo: $("#txtIdTipoTrabajoCP_GIS").val(),
        latitud: $("#txtLatitudCP_GIS").val(),
        longitud: $("#txtLongitudCP_GIS").val(),
        diametroOrificio: $("#txtDiametroOrificioCP_GIS").val(),
        presion: $("#txtPresionCP_GIS").val(),
        horaInicio: $("#txtHoraInicioCP_GIS").val(),
        horaFin: $("#txtHoraFinCP_GIS").val(),
        tiempoPurga: $("#txtTiempoPurgaCP_GIS").val(),
        caudal: $("#txtCaudalCP_GIS").val(),
        volumen: $("#txtVolumenCP_GIS").val(),
        observacion: $("#txtObservacionCP_GIS").val()
    };
    ajaxGeneral("registrarCalculoPurga.htm", dataToJSON, function () {
        $("#mensajeCP_GIS").html("<span class='lbinfo'>REGISTRANDO CALCULO DE PURGA...</span>");
        $("#btnRegistrarCP_GIS").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeCP_GIS").html(msg);
            $("#btnRegistrarCP_GIS").button("option", "disabled", true);
            gotoHead();

        }, function (msg) {
            $("#mensajeCP_GIS").html(msg);
            $("#btnRegistrarCP_GIS").button("option", "disabled", false);
            // gotoHead();
        }, function (msg) {
            $("#btnRegistrarCP_GIS").button("option", "disabled", false);
            $("#mensajeCP_GIS").html(msg);
            //gotoHead()
        });
    }, function () {}, function () {});
}