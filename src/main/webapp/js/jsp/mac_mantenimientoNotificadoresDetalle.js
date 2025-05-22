var esNuevoMantNotD_Mac;
function inicializar_mac_mantenimientoNotificadoresDetalle(esNuevo) {
    crearComponentesMantNotD_Mac();
    asignarEventosMantNotD_Mac();
    iniciarMantNotD_Mac();
    esNuevoMantNotD_Mac = esNuevo;
}

function crearComponentesMantNotD_Mac() {
    $("#btnGuardarMantNotD_Mac").button();
    $("#btnRegresarMantNotD_Mac").button();
    $("#btnCancelarMantNotD_Mac").button();
    $("#btnBuscarUsuarioMantNotD_Mac").button();

    estilizaBoton("#btnBuscarUsuarioMantNotD_Mac", BTN.BUSCAR);
    estilizaBoton("#btnGuardarMantNotD_Mac", BTN.GUARDAR);
    estilizaBoton("#btnRegresarMantNotD_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnCancelarMantNotD_Mac", BTN.CANCELAR);


    crearDialogMensajeConfirmacion("#dialog-registrarNotificadorMantNotD_Mac", null, function () {
        registrarNotificadorMantNotD_Mac();
        $("#dialog-registrarNotificadorMantNotD_Mac").dialog("close");
    }, null, "&#191; SEGURO QUE DESEA GUARDAR EL NOTIFICADOR?");
}

function registrarNotificadorMantNotD_Mac() {
    var dataToSend = getDataPostMantNotD_Mac();
    ajaxGeneral("guardarNotificador.htm", dataToSend, function () {
        adcoui("#btnGuardarMantNotD_Mac", false);
        setMensaje("#mensajeMantNotD_Mac", "GUARDANDO...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            setMensaje("#mensajeMantNotD_Mac", mensaje, 2);
            setTimeout(function () {
                $("#btnRegresarMantNotD_Mac").click();
            }, T_NORMAL);
        }, function (mensaje) {
            setMensaje("#mensajeMantNotD_Mac", mensaje, 1);
            adcoui("#btnGuardarMantNotD_Mac", true);
        }, function (mensaje) {
            setMensaje("#mensajeMantNotD_Mac", mensaje, 1);
            adcoui("#btnGuardarMantNotD_Mac", true);
        });
    }, function (a, b, mensaje) {
        setMensaje("#mensajeMantNotD_Mac", mensaje, 1);
        adcoui("#btnGuardarMantNotD_Mac", true);
    }, function () {
    });
}

function asignarEventosMantNotD_Mac() {
    saltoSiguiente("#txtDniMantNotD_Mac", "#btnBuscarUsuarioMantNotD_Mac");
    saltoSiguiente("#chkHabilitadoMantNotD_Mac", "#btnGuardarMantNotD_Mac");
    saltoSiguiente("#txtNombresMantNotD_Mac", "#txtIdProvinciaMantNotD_Mac");
    saltoSiguiente("#txtIdDistritoMantNotD_Mac", "#btnGuardarMantNotD_Mac");

    $("#btnGuardarMantNotD_Mac").click(function () {
        verificarDatosMantNotD_Mac();
    });

    $("#txtDniMantNotD_Mac").blur(function () {
        var numeric = isNumeric($("#txtDniMantNotD_Mac").val());
        if (numeric !== true) {
            $("#txtDniMantNotD_Mac").val("");
        }
    });

    $("#btnRegresarMantNotD_Mac").click(function () {
        cargaDinamicoComercial($("#idFlujoMantNotD_Mac").val(), "regresar", $("#divPadreMantNotD_Mac"), {});
    });
    $("#btnCancelarMantNotD_Mac").click(function () {
        cerrarPestania();
    });
    $("#btnBuscarUsuarioMantNotD_Mac").click(function () {
        buscarUsuarioMantNotD_Mac();
    });
}

function buscarUsuarioMantNotD_Mac() {
    $("#txtNombresMantNotD_Mac").val("");
    if ($("#btnBuscarUsuarioMantNotD_Mac").attr("value") == "BUSCAR") {//inicio busca
        var dni = $("#txtDniMantNotD_Mac").val();
        if (dni.length != 8) {
            setMensaje("#mensajeMantNotD_Mac", "EL DNI DEBE TENER 8 DIGITOS", 3);
            $("#txtDniMantNotD_Mac").focus();
            return;
        }
        var data = new Object();
        data.dni = dni;
        ajaxGeneral("buscarNotificador.htm", data, function () {//previa
            adco("#txtNombresMantNotD_Mac", false);
            adco("#txtDniMantNotD_Mac", false);
            adcoui("#btnBuscarUsuarioMantNotD_Mac", false);
            setMensaje("#mensajeMantNotD_Mac", "BUSCANDO NOTIFICADOR CON DNI N\BA " + dni, 1);
        }, function (datar) {//success
            ejecutarSuccessDefault(datar, function (msg, data) {//Éxito
                setMensaje("#mensajeMantNotD_Mac", "YA EXISTE NOTIFICADOR REGISTRADO CON DNI N\xBA " + dni, 3);
                adco("#txtDniMantNotD_Mac", true);
                adcoui("#btnBuscarUsuarioMantNotD_Mac", true);
                $("#txtDniMantNotD_Mac").focus();
            }, function (msg) {//Fracaso
                setMensaje("#mensajeMantNotD_Mac", "INGRESE APELLIDOS Y NOMBRES DE NOTIFICADOR", 1);
                adco("#txtNombresMantNotD_Mac", true);
                $("#txtNombresMantNotD_Mac").focus();
                $("#btnBuscarUsuarioMantNotD_Mac").attr("value", "NUEVO");
            }, function (msg) {//Error
                $("#mensajeMantNotD_Mac").html(msg);
            });
        }, function () {
        }, function () {
            adcoui("#btnBuscarUsuarioMantNotD_Mac", true);
        });
    } else {//habilita campo de DNI
        $("#btnBuscarUsuarioMantNotD_Mac").attr("value", "BUSCAR");
        adco("#txtDniMantNotD_Mac", true);
        $("#txtDniMantNotD_Mac").focus();

    }
}

function getDataPostMantNotD_Mac() {
    var data = {
        dni: $("#txtDniMantNotD_Mac").val(),
        nombre: $("#txtNombresMantNotD_Mac").val().toUpperCase(),
        habilitado: valch("#chkHabilitadoMantNotD_Mac"),
        idProvincia: $("#txtIdProvinciaMantNotD_Mac").val(),
        idDistrito: $("#txtIdDistritoMantNotD_Mac").val(),
        isUpdate: !esNuevoMantNotD_Mac
    };
    return data;
}

function verificarDatosMantNotD_Mac() {
    var campos = [];
    if (esNuevoMantNotD_Mac === true) {
        campos.push({
            id: "#txtDniMantNotD_Mac",
            descripcion: "DNI"
        },{
           id: "#txtNombresMantNotD_Mac",
            descripcion: "APELLIDOS_Y_NOMBRES_NOTIFICADOR" 
        });
    }
    campos.push({
        id: "#txtIdProvinciaMantNotD_Mac",
        descripcion: "PROVINCIA"
    }, {
        id: "#txtIdDistritoMantNotD_Mac",
        descripcion: "DISTRITO"
    });
    var salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length != 0) {
        setMensaje("#mensajeMantNotD_Mac", "CAMPOS FALTANTES: " + salida, 3);
        return;
    }
    if (esNuevoMantNotD_Mac === true) {
        var dniLength = $("#txtDniMantNotD_Mac").val().length;
        if (dniLength != 8) {
            setMensaje("#mensajeMantNotD_Mac", "EL CAMPO DNI DENE CONTENER 8 DIGITOS", 3);
            $("#txtDniMantNotD_Mac").focus();
            return;
        }
    }
    setMensaje("#mensajeMantNotD_Mac", "", 1);
    $("#dialog-registrarNotificadorMantNotD_Mac").dialog("open");
}

function iniciarMantNotD_Mac() {
    var dni_v = $("#txtDniMantNotD_Mac").val();
    evaluarCHKHabilitadoMantNotD_Mac();
    if (dni_v.length > 0) {
        setTimeout(function () {
            $("#txtNombresMantNotD_Mac").focus();
        }, 400);
        adco("#txtDniMantNotD_Mac", false);
        $("#btnBuscarUsuarioMantNotD_Mac").attr("value", "NUEVO");
        $("#btnBuscarUsuarioMantNotD_Mac").hide();
        adco("#txtNombresMantNotD_Mac", true);
    } else {
        setTimeout(function () {
            $("#txtDniMantNotD_Mac").focus();
        });
        $("#btnBuscarUsuarioMantNotD_Mac").attr("value", "BUSCAR");
        $("#btnBuscarUsuarioMantNotD_Mac").show();
        adco("#txtNombresMantNotD_Mac", false);
    }
    if ($("#hddTienePermisoAgregarEditarMantNotD_Mac").val() !== "true") {//SI NO HAY PERMISO
        adco("#txtNombresMantNotD_Mac", false);
        adco("#txtIdProvinciaMantNotD_Mac", false);
        adco("#txtIdDistritoMantNotD_Mac", false);
        adco("#chkHabilitadoMantNotD_Mac", false);
    }
}

function evaluarCHKHabilitadoMantNotD_Mac() {
    var ischk = valch("#chkHabilitadoMantNotD_Mac");
    var mensaje = "NO";
    if (ischk === true) {
        mensaje = "SI";
    }
    $("#idHabilitadoMantNotD_Mac").html(mensaje);
}

function autoSeleccionaProvinciaDistritoMantNotD_Mac(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaMantNotD_Mac",
        descCompProvincia: "#txtDescProvinciaMantNotD_Mac",
        idCompDistrito: "#txtIdDistritoMantNotD_Mac",
        descCompDistrito: "#txtDescDistritoMantNotD_Mac",
        idCompSiguiente: idCompSiguiente
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}