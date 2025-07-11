
function inicializar_vma_registrarInspeccionUND(listaCIIU, listaEstadoPuntoMuestraVma) {
    $("#btnBuscarRI_VMA").button();
    $("#btnNuevoRI_VMA").button();
    $("#btnGuardarRI_VMA").button();
    $("#btnImprimirRI_VMA").button();
    estilizaBoton("#btnBuscarRI_VMA", BTN.BUSCAR);
    estilizaBoton("#btnNuevoRI_VMA", BTN.NUEVO);
    estilizaBoton("#btnGuardarRI_VMA", BTN.GUARDAR);
    estilizaBoton("#btnImprimirRI_VMA", BTN.IMPRIMIR);
    $("#txtFechaInspeccionRI_VMA").datepicker({
        firstDay: 1
    });
    $("#txtHoraInspeccionRIO_CAS").mask("Hn:Nn xy");
    saltoSiguiente("#txtIdCorrUsuarioPotencialRI_Vma", "#btnBuscarRI_VMA");
    listaCIIU.sort(sortById);
    cargaDataAutoComp(listaCIIU, "#txtIdCIIURI_VMA", "#txtDescCIIURI_VMA", "#txtPunto1RI_VMA", null, 3, null, function () {
        obtenerCIUU("#txtIdCIIURI_VMA", "#txtDescCIIURI_VMA", "#txtPunto1RI_VMA");
    });
    cargaDataAutoComp(listaEstadoPuntoMuestraVma, "#txtIdPuntoMuestra_VMA", "#txtDescPuntoMuestraRI_VMA", "#txtCbrDescargaRI_VMA", null, null, "9115");
    //estilizaFileInput($("#actaInspeccionRI_VMA"));
    $("#btnBuscarRI_VMA").click(function () {
        console.log('en buscar');
        if ($("#txtIdCorrUsuarioPotencialRI_Vma").val() == "" || $("#txtIdCorrUsuarioPotencialRI_Vma").val() == undefined) {
            setMensaje("#mensaRI_VMA", "DEBE INGRESAR N&#176; UND", 3);
            $("#txtIdCorrUsuarioPotencialRI_Vma").focus();
        } else {
            buscarUsuarioPotencialRI_VMA();
        }
    });
    $("#btnGuardarRI_VMA").click(function () {
        validadCampos();
    });

    $("#btnImprimirRI_VMA").click(function () {
        imprimirInspeccionRIUnd();
    });
    $("#btnNuevoRI_VMA").click(function () {
        limpiarCamposRegistroInspeccionVma();
    });

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarInspeccionRI_VMA", null, function () {
        guardarInspeccionUND();
    }, null, "&#191;DESEA REGISTRAR LA INSPECCI&#243;N?");
    $("#btnImprimirRI_VMA").button("option", "disabled", true);
    $("#btnGuardarRI_VMA").button("option", "disabled", true);
}

function validadCampos() {
    var compNotificarPotencialNPU_VMA = [
        {
            id: "#txtIdCorrUsuarioPotencialUndRI_VMA",
            descripcion: "ERROR_USUARIO_NOTIFICADO"
        },
        {
            id: "#txtFechaInspeccionRI_VMA",
            descripcion: "FECHA_INSPECCION"
        },
        {
            id: "#txtHoraInspeccionRIO_CAS",
            descripcion: "HORA_INSPECCION"
        },
        {
            id: "#txtInspeccionadorRI_VMA",
            descripcion: "INSPECCIONADO_POR"
        },
        {
            id: "#txtNombreComercialRI_VMA",
            descripcion: "REPRESENTANTE_ACTIVIDAD"
        },
        {
            id: "#txtRucRI_VMA",
            descripcion: "RUC"
        },
        {
            id: "#txtIdCIIURI_VMA",
            descripcion: "COD_CIIU"
        }
    ];
    var mensaje = evaluarCamposVacios(compNotificarPotencialNPU_VMA);
    if ($.trim(mensaje).length != 0) {
        $("#mensaRI_VMA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-ConfirmaGuardarInspeccionRI_VMA").dialog("open");
    }
}
function limpiarComponentesRI_VMA() {
    $(".rstFactibilidadRI_VMA").each(function () {
        $(this).val("");
    });
}


function buscarUsuarioPotencialRI_VMA() {
    limpiarCamposRegistroInspeccionVma();
    ajaxGeneral("verificarUsuarioPotencialVMA.htm", {
        idCorrUsuarioPotencial: $("#txtIdCorrUsuarioPotencialRI_Vma").val(),
        opcionVma: 2
    },
            function () {
                $("#btnBuscarRI_VMA").blur();
                $("#btnBuscarRI_VMA").button('option', 'disabled', true);
                $("#btnGuardarRI_VMA").button("option", "disabled", true);
                $("#mensajeReporteRI_VMA").html("");
                setMensaje("#mensaRI_VMA", "BUSCANDO...", 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare,
                function (mensaje, datare) {
                    var data = JSON.parse(datare);
                    $("#btnGuardarRI_VMA").button("option", "disabled", false);
                    if (data.idEstadoUsuarioVma == '2' && !valch("#chkSinNotificarRI_VMA")) {
                        $("#mensaRI_VMA").html(mensaje);
                        llenarDatosInspeccion(data);
                    } else if (data.idEstadoUsuarioVma == '2' && valch("#chkSinNotificarRI_VMA")) {
                        setMensaje("#mensaRI_VMA", "AUN NO SE HA NOTIFICADO ESTE USUARIO POR FAVOR DESMARQUE EL CHECK SIN NOTIFICAR ", 3);
                        $(".txtNotificar").val("");
                    } else if (data.idEstadoUsuarioVma > '2' && valch("#chkSinNotificarRI_VMA")) {
                        $("#mensaRI_VMA").html(mensaje);
                        llenarDatosInspeccion(data);
                    } else {
                        setMensaje("#mensaRI_VMA", "ESTE USUARIO NO SE PUEDE INSPECCIONAR PORQUE SE ENCUENTRA " + data.descEstadoUsuarioVma, 3);
                        $(".txtNotificar").val("");
                    }

                }, function (mensaje) {
            $("#txtIdCorrUsuarioPotencialRI_Vma").focus();
            $("#mensaRI_VMA").html(mensaje);
        }, function (mensaje) {
            $("#txtIdCorrUsuarioPotencialRI_Vma").focus();
            $("#mensaRI_VMA").html(mensaje);
        });
    },
            function (jqXHR, textStatus, mensaje) {
                $("#mensaRI_VMA").html(mensaje);
            },
            function () {
                $("#btnBuscarRI_VMA").button("option", "disabled", false);
            });
}

function obtenerDataParaRegistroInspeccion() {
    var data = {
        idCorrUsuarioPotencialUnd: $("#txtIdCorrUsuarioPotencialUndRI_VMA").val(),
        fechaInspeccion: $("#txtFechaInspeccionRI_VMA").val(),
        horaInspeccion: $("#txtHoraInspeccionRIO_CAS").val(),
        inspeccionadoPor: $("#txtInspeccionadorRI_VMA").val(),
        recepcionadoPor: $("#txtRecepcionadorRI_VMA").val(),
        numInscripcion: $("#lblSuministroRI_VMA").val(),
        nombreComercial: $("#txtNombreComercialRI_VMA").val(),
        rucCliente: $("#txtRucRI_VMA").val(),
        correo: $("#txtCorreoRI_VMA").val().toUpperCase(),
        codCiiu: $("#txtIdCIIURI_VMA").val(),
        descCiiu: $("#txtDescCIIURI_VMA").val(),
        ccPunto1: $("#txtPunto1RI_VMA").val(),
        ccPunto2: $("#txtPunto2RI_VMA").val(),
        ccPunto3: $("#txtPunto3RI_VMA").val(),
        ccPunto4: $("#txtPunto4RI_VMA").val(),
        idEstadoPuntoMuestra: $("#txtIdPuntoMuestra_VMA").val(),
        cbrDescarga: $("#txtCbrDescargaRI_VMA").val(),
        ptarDescarga: $("#txtPtarDescargaRI_VMA").val(),
        observacion: $("#txtObservacionRI_VMA").val().toUpperCase(),
        flagSinNotificar: valch("#chkSinNotificarRI_VMA"),
        actaInspeccion: JSON.stringify(objectFileBase64RegistrarInspeccion("actaInspeccionRI_VMA", "mensaRI_VMA", "nombreActaInspeccionRI_VMA"))

    };
    return data;
}

function guardarInspeccionUND() {
    var data = obtenerDataParaRegistroInspeccion();
    ajaxGeneral("registrarUsuarioPotencialIspeccionadoVMA.htm", data, function () {
        $("#mensaRI_VMA").html("<span class='lbinfo'>INSPECCIONANDO USUARIO ESPERE POR FAVOR...</span>");
        $("#btnGuardarRI_VMA").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensaRI_VMA").html("<span class='lbFracaso'>" + msg + "</span>");
            $("#txtHidIdInspeccion").val(data);
            $("#btnGuardarRI_VMA").button("option", "disabled", true);
            $("#btnImprimirRI_VMA").button("option", "disabled", false);
            gotoHead();
        }, function (msg) {
            $("#mensaRI_VMA").html(msg);
            $("#btnGuardarRI_VMA").button("option", "disabled", false);
            $("#btnImprimirRI_VMA").button("option", "disabled", true);
            gotoHead();
        }, function (msg) {
            $("#mensaRI_VMA ").html(msg);
            gotoHead()
        });
    }, function () {}, function () {});
}
function llenarDatosInspeccion(datos) {
    $("#txtIdCorrUsuarioPotencialUndRI_VMA").val(datos.idCorrUsuarioPotencialVMA);
    $("#lblSuministroRI_VMA").val(datos.numInscripcion);
    $("#lblCategoriaRI_VMA").val(datos.descCategoria);
    $("#lblTitularRI_VMA").val(datos.titular);
    $("#lblDireccionRI_VMA").val(datos.direccion);
    $("#txtNombreComercialRI_VMA").val(datos.nombreComercial);
    $("#txtIdCIIURI_VMA").val(datos.codCiiu);
    $("#txtDescCIIURI_VMA").val(datos.descCiiu);
    adco("#chkSinNotificarRI_VMA", false);
    $("#btnGuardarRI_VMA").button("option", "disabled", false);

}

function imprimirInspeccionRIUnd() {
    var numInspeccionUnd = parseInt($("#txtHidIdInspeccion").val());
    if (numInspeccionUnd.length === 0) {
        setMensaje("#mensaRI_VMA", "NO HAY INSPECCION UND QUE IMPRIMIR", 2);
        return;
    } else {
        setMensaje("#mensaRI_VMA", "FORMATO ANEXO 3 IMPRESO CORRECTAMENTE", 2);
        $.download('imprimirInspeccionUnd.htm', 'filename=reporte&format=pdf&numInspeccionUnd=' + numInspeccionUnd, "btnImprimirRI_VMA", "mensaRI_VMA", "GENERANDO IMPRESION", "FORMATO ANEXO 3 IMPRESO CORRECTAMENTE", "INSPECCION");
    }
}

function limpiarCamposRegistroInspeccionVma() {
    //$("#txtIdCorrUsuarioPotencialRI_Vma").val("");
    adco("#chkSinNotificarRI_VMA", true);
    $("#btnImprimirRI_VMA").button("option", "disabled", true);
    $("#btnGuardarRI_VMA").button("option", "disabled", true);
    $(".txtRegistrarInspeccion").val("");
    $("#actaInspeccionRI_VMA").val("");
    setMensaje("#mensaRI_VMA", "INGRESE NUMERO DE UND", 1);
    gotoHead();
}
//CARGAR ARCHIVO
function transformFileToBase64RegistrarInspeccion(valor) {
    var archivos = document.getElementById(valor).files;
    var archivo = archivos[0];
    var reader = new FileReader();
    reader.onload = function (event) {
        document.getElementById('nombreActaInspeccionRI_VMA').value = reader.result;
    };
    reader.readAsDataURL(archivo);
}

function objectFileBase64RegistrarInspeccion(idFile, lblMsj, cajaTextoBase64) {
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
