var esNuevoMantRespD_Mac;
function inicializar_mac_mantenimientoProblemaResponsableDetalle(esNuevo,listaProblema) {
    crearComponentesMantRespD_Mac();
    asignarEventosMantRespD_Mac();
    iniciarMantRespD_Mac(esNuevo);    
    esNuevoMantRespD_Mac = esNuevo;
    cargaDataAutoComp(listaProblema, "#txtNumProblemaMRP_Mac", "#txtDescProblemaMRP_Mac", "#txtDniMRP_Mac",function(idProblema) { buscarTipoReclamoProblema_PRD(idProblema);}, 1, null);
}

function crearComponentesMantRespD_Mac() {
    $("#btnGuardarMRP_Mac").button();
    $("#btnRegresarMRP_Mac").button();
    $("#btnCancelarMRP_Mac").button();
    $("#btnBuscarUsuarioMRP_Mac").button();

    estilizaBoton("#btnBuscarUsuarioMRP_Mac", BTN.BUSCAR);
    estilizaBoton("#btnGuardarMRP_Mac", BTN.GUARDAR);
    estilizaBoton("#btnRegresarMRP_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnCancelarMRP_Mac", BTN.CANCELAR);


    crearDialogMensajeConfirmacion("#dialog-registrarResponsableMRP_Mac", null, function () {
        registrarResponsableMantRespD_Mac();
        $("#dialog-registrarResponsableMRP_Mac").dialog("close");
    }, null, "&#191; SEGURO QUE DESEA GUARDAR EL RESPONSABLE?");
}

function registrarResponsableMantRespD_Mac() {
    var dataToSend = getDataPostMantRespD_Mac();
    ajaxGeneral("guardarResponsableProblema.htm", dataToSend, function () {
        adcoui("#btnGuardarMRP_Mac", false);
        setMensaje("#mensajeMRP_Mac", "GUARDANDO...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            setMensaje("#mensajeMRP_Mac", mensaje, 2);
            setTimeout(function () {
                $("#btnRegresarMRP_Mac").click();
            }, T_NORMAL);
        }, function (mensaje) {
            setMensaje("#mensajeMRP_Mac", mensaje, 1);
            adcoui("#btnGuardarMRP_Mac", true);
        }, function (mensaje) {
            setMensaje("#mensajeMRP_Mac", mensaje, 1);
            adcoui("#btnGuardarMRP_Mac", true);
        });
    }, function (a, b, mensaje) {
        setMensaje("#mensajeMRP_Mac", mensaje, 1);
        adcoui("#btnGuardarMRP_Mac", true);
    }, function () {
    }); 
}

function asignarEventosMantRespD_Mac() {
    saltoSiguiente("#txtDniMRP_Mac", "#btnBuscarUsuarioMRP_Mac");
    saltoSiguiente("#chkHabilitadoMRP_Mac", "#btnGuardarMRP_Mac");
    saltoSiguiente("#txtNombresMRP_Mac", "#txtIdProvinciaMRP_Mac");
    saltoSiguiente("#txtIdDistritoMRP_Mac", "#btnGuardarMRP_Mac");

    $("#btnGuardarMRP_Mac").click(function () {
        verificarDatosMantRespD_Mac();
    });

    $("#txtDniMRP_Mac").blur(function () {
        var numeric = isNumeric($("#txtDniMRP_Mac").val());
        if (numeric !== true) {
            $("#txtDniMRP_Mac").val("");
        }
    });

    $("#btnRegresarMRP_Mac").click(function () {
        cargaDinamicoComercial($("#idFlujoMRP_Mac").val(), "regresar", $("#divPadreMRP_Mac"), {});
    });

    $("#btnCancelarMRP_Mac").click(function () {
        cerrarPestania();
    });
    $("#btnBuscarUsuarioMRP_Mac").click(function () {
        buscarDniUsuarioMantRespD_Mac();
    });
}

function buscarDniUsuarioMantRespD_Mac() {
    if ($("#btnBuscarUsuarioMRP_Mac").attr("value") == "BUSCAR") {//inicio busca
        $("#txtNombresMRP_Mac").val("");
        var dni = $("#txtDniMRP_Mac").val();
        if (dni.length != 8) {
            setMensaje("#mensajeMRP_Mac", "EL DNI DEBE TENER 8 DIGITOS", 3);
            $("#txtDniMRP_Mac").focus();
            return;
        }
        var data = new Object();
        data.dni = dni;
        ajaxGeneral("buscarUsuarioSistema.htm", data, function () {//previa
            adco("#txtDniMRP_Mac", false);
            adcoui("#btnBuscarUsuarioMRP_Mac", false);
            setMensaje("#mensajeMRP_Mac", "BUSCANDO RESPONSABLE CON DNI N\BA " + dni, 1);
        }, function (datar) {//success
            ejecutarSuccessDefault(datar, function (msg, data) {//exito
                var dataUsuario = JSON.parse(data);
                setMensaje("#mensajeMRP_Mac", "USUARIO ENCONTRADO DNI N\xBA " + dni, 1);
                adco("#txtDniMRP_Mac", false);
                $("#txtDniMRP_Mac").focus();
                adcoui("#btnBuscarUsuarioMRP_Mac", true);
                $("#txtNombresMRP_Mac").val(dataUsuario.apellidos + " " + dataUsuario.nombre);
                $("#btnBuscarUsuarioMRP_Mac").attr("value", "NUEVO");
            }, function (msg) {//Fracaso
                setMensaje("#mensajeMRP_Mac", "USUARIO NO EXISTE", 3);
                $("#btnBuscarUsuarioMRP_Mac").attr("value", "NUEVO");
                adco("#txtDniMRP_Mac", true);
                // $("#txtNombresMRP_Mac").focus();
            }, function (msg) {//Error
                $("#mensajeMRP_Mac").html(msg);
            });
        }, function () {
        }, function () {
            adcoui("#btnBuscarUsuarioMRP_Mac", true);
        });
    } else {//habilita campo de DNI
        $("#btnBuscarUsuarioMRP_Mac").attr("value", "BUSCAR");
        adco("#txtDniMRP_Mac", true);
        $("#txtDniMRP_Mac").focus();
        $("#txtNombresMRP_Mac").val('');
    }

}

function getDataPostMantRespD_Mac() {
    var data = {
        idCorrProblemaResponsable:$("#txtIdCorrResponsableMRP_Mac").val(),
        idCorrTipoReclamoProblema:$("#txtNumProblemaMRP_Mac").val(),
        dniResponsable: $("#txtDniMRP_Mac").val(),
        nombreResponsable: $("#txtNombresMRP_Mac").val().toUpperCase(),
        idProvincia: $("#txtIdProvinciaMRP_Mac").val(),
        idDistrito: $("#txtIdDistritoMRP_Mac").val(),
        telefonoResponsable:$("#txtTelefonoMRP_Mac").val(),
        isUpdate: !esNuevoMantRespD_Mac
    };
    return data;
}

function verificarDatosMantRespD_Mac() {
    var campos = [];
    campos.push({
        id: "#txtNumProblemaMRP_Mac",
        descripcion: "NO_PROBLEMA"
    }, {
        id: "#txtDniMRP_Mac",
        descripcion: "DNI"
    }, {
        id: "#txtNombresMRP_Mac",
        descripcion: "APELLIDOS_Y_NOMBRES_RESPONSABLE"
    }, {
        id: "#txtIdProvinciaMRP_Mac",
        descripcion: "PROVINCIA"
    }, {
        id: "#txtIdDistritoMRP_Mac",
        descripcion: "DISTRITO"
    });
    var salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length != 0) {
        setMensaje("#mensajeMRP_Mac", "CAMPOS FALTANTES: " + salida, 3);
        return;
    }
    setMensaje("#mensajeMRP_Mac", "", 1);
    $("#dialog-registrarResponsableMRP_Mac").dialog("open");
}

function iniciarMantRespD_Mac(esNuevo) {
    var dni_v = $("#txtDniMRP_Mac").val();
    evaluarSiEsRegistroNuevo(esNuevo);
    if (dni_v.length > 0) {
        setTimeout(function () {
            $("#txtNombresMRP_Mac").focus();
        }, 400);
        adco("#txtDniMRP_Mac", false);
        $("#btnBuscarUsuarioMRP_Mac").attr("value", "NUEVO");
        $("#btnBuscarUsuarioMRP_Mac").show();
    } else {
        setTimeout(function () {
            $("#txtDniMRP_Mac").focus();
        });
        $("#btnBuscarUsuarioMRP_Mac").attr("value", "BUSCAR");
        $("#btnBuscarUsuarioMRP_Mac").show();

    }
}

function evaluarSiEsRegistroNuevo(estado) {
    adco("#txtNombresMRP_Mac", estado);
    adco("#txtNumProblemaMRP_Mac", estado);
    adco("#txtIdProvinciaMRP_Mac", estado);
    adco("#txtIdDistritoMRP_Mac", estado);
}

function autoSeleccionaProvinciaDistritoMantResponsableD_Mac(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaMRP_Mac",
        descCompProvincia: "#txtDescProvinciaMRP_Mac",
        idCompDistrito: "#txtIdDistritoMRP_Mac",
        descCompDistrito: "#txtDescDistritoMRP_Mac",
        idCompSiguiente: idCompSiguiente
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function buscarTipoReclamoProblema_PRD(idCorrTipoReclamoProblema) {    
    //if(flagTipoReclamoOk_SAP===true){
    var data = {idCorrTipoReclamoProblema: idCorrTipoReclamoProblema};
    ajaxGeneral("buscarTipoReclamoProblema.htm", data, function() {
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            var tipoReclamoProblema = JSON.parse(data);                                  
        }, function() {
        }, function() { 
        });
    }, function() {
    }, function() {
    }, false);
    //}else setEnabledComponentes_SAP(false);
}