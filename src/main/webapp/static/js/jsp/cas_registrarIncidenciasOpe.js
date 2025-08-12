var reqNumInscripcion = true;
var valor = 0;
function inicializar_cas_registrarIncidenciaOperacional(listaProvincia, usuarioProvincia, usuarioDistrito) {
    $("#btnGuardarRegOcu_CAS").button();
    $("#btnLimpiarRegOcu_CAS").button();
    $("#btnCancelarRegOcu_CAS").button();
    estilizaBoton("#btnGuardarRegOcu_CAS", BTN.GUARDAR);
    estilizaBoton("#btnLimpiarRegOcu_CAS", BTN.NUEVO);
    estilizaBoton("#btnCancelarRegOcu_CAS", BTN.CANCELAR);

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincia,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaRIO_CAS",
        descCompProvincia: "#txtDescProvinciaRIO_CAS",
        idCompDistrito: "#txtIdDistritoRIO_CAS",
        descCompDistrito: "#txtDescDistritoRIO_CAS",
        idCompSiguiente: "#txtIdSectorRIO_CAS",
        funcionDistrito: obtenerSectoresOperacionalesGis
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

    cargaDataListAuto(getListaManzanasMunicipalesRIO_CAS(), "#datalistManzanasRIO_CAS", "#txtMznRIO_CAS", "#txtIdInfraestructuraRIO_CAS", "8054", function () {
    });

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarRIO_CAS", null,
            function () {
                 registrarOcurrencia();
            }, null, "&#191; DESEA GUARDAR LA INCIDENCIA OPERACIONAL?");

    $("#btnLimpiarRegOcu_CAS").click(function () {
        cargaDinamicoComercial($("#id_flujo_RegistrarOcurrencia_CAS").val(), "accionReiniciarRegistrarOcurrencia", $("#divPadreRegistrarOcurrencia_CAS"), {});
    });

    $("#btnImprimirRIO_CAS").click(function () {
        imprimirIncidenciaOperacional();
    });
    $("#btnGuardarInsidenciaRIO_CAS").click(function () {
        var prueba = [
            {
                id: "#txtIdProvinciaRIO_CAS",
                descripcion: "PROVINCIA"
            },
            {
                id: "#txtIdDistritoRIO_CAS",
                descripcion: "DISTRITO"
            }, {
                id: "#txtIdSectorRIO_CAS",
                descripcion: "SECTOR_OPERACIONAL"
            }, {
                id: "#txtMznRIO_CAS",
                descripcion: "MANZANA"
            }, {
                id: "#txtIdInfraestructuraRIO_CAS",
                descripcion: "INFRAESTRUCTURA"
            }, {
                id: "#txtNumZonaRIO_CAS",
                descripcion: "ZONA"
            }, {
                id: "#txtFechaIncidenciaRIO_CAS",
                descripcion: "FECHA_INCIDENCIA"
            }, {
                id: "#txtHoraInicioRIO_CAS",
                descripcion: "HORA_INICIO"
            }, {
                id: "#txtHoraFinRIO_CAS",
                descripcion: "HORA_FIN"
            }
        ];
        var mensaje = evaluarCamposVaciosITO(prueba);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeRIO_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            $("#dialog-ConfirmaGuardarRIO_CAS").dialog("open");
        }
    });
    $("#txtFechaIncidenciaRIO_CAS").datepicker({
        firstDay: 1
    });
    $("#txtHoraInicioRIO_CAS").mask("Hn:Nn xy");
    $("#txtHoraFinRIO_CAS").mask("Hn:Nn xy");
    $("#btnGuardarInsidenciaRIO_CAS").button();
    $("#btnImprimirRIO_CAS").button();
    $("#btnNuevoRIO_CAS").button();
    estilizaBoton("#btnGuardarInsidenciaRIO_CAS", BTN.ATENDER_ENVIAR);
    estilizaBoton("#btnImprimirRIO_CAS", BTN.IMPRIMIR);
    estilizaBoton("#btnNuevoRIO_CAS", BTN.NUEVO);
    $("#btnImprimirRIO_CAS").button('option', 'disabled', true);
    saltoSiguiente("#txtIdDistritoRIO_CAS", "#txtIdSectorRIO_CAS");
    saltoSiguiente("#txtIdSectorRIO_CAS", "#txtMznRIO_CAS");
    saltoSiguiente("#txtMznRIO_CAS", "#txtIdInfraestructuraRIO_CAS");
    saltoSiguiente("#txtIdInfraestructuraRIO_CAS", "#txtNumZonaRIO_CAS");
    saltoSiguiente("#txtNumZonaRIO_CAS", "#txtFechaIncidenciaRIO_CAS");
    saltoSiguiente("#txtFechaIncidenciaRIO_CAS", "#txtHoraInicioRIO_CAS");
    saltoSiguiente("#txtHoraInicioRIO_CAS", "#txtHoraFinRIO_CAS");
    saltoSiguiente("#txtHoraFinRIO_CAS", "#txtObservacionRIO_CAS");
    saltoSiguiente("#txtObservacionRIO_CAS", "#btnGuardarInsidenciaRIO_CAS");

}


function obtenerSectoresOperacionalesGis(provincia) {
    return function (idDistrito) {
        var data = {
            idProvincia: provincia,
            idDistrito: idDistrito
        };
        ajaxGeneral("obtenerSectorOperacionalGis.htm", data, function () {
            setMensaje("#mensajeRIO_CAS", "BUSCANDO USUARIOS POTENCIALES UND, ESPERE POR FAVOR...", 1);
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {
                exito = true;
                var datare = JSON.parse(data);
                cargaDataAutoComp(datare, "#txtIdSectorRIO_CAS", "#txtDescSectorRIO_CAS", "#txtMznRIO_CAS", null, 1, "");
                $("#mensajeRIO_CAS").html(msg);

            }, function (msg, data) {
                $("#mensajeRIO_CAS").html(msg);
            }, function (msg) {
                $("#mensajeRIO_CAS").html(msg);
            });
        }, null, function () {
            obtenerInfraestructurasGis($("#txtIdProvinciaRIO_CAS").val(), $("#txtIdDistritoRIO_CAS").val());
            obtenerZonasViasRIO_Mac();
        });
    };


}
function obtenerInfraestructurasGis(idProvincia, idDistrito) {
    var data = {
        idProvincia: idProvincia,
        idDistrito: idDistrito
    };
    ajaxGeneral("obtenerInfraestructurasGis.htm", data, function () {
        setMensaje("#mensajeRIO_CAS", "BUSCANDO USUARIOS POTENCIALES UND, ESPERE POR FAVOR...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            console.log(datare);
            var datare = JSON.parse(data);
            cargaDataAutoComp(datare, "#txtIdInfraestructuraRIO_CAS", "#txtDescInfraestructuraRIO_CAS", "#txtNumZonaRIO_CAS", null, 1, "");
            $("#mensajeRIO_CAS").html(msg);
        }, function (msg, data) {
            $("#mensajeRIO_CAS").html(msg);
        }, function (msg) {
            $("#mensajeRIO_CAS").html(msg);
        });
    }, null, function () {

    });
}


function obtenerZonasViasRIO_Mac() {
    ajaxGeneral("obtenerZonasPorProvinciaDistrito.htm", {
        idProvincia: $("#txtIdProvinciaRIO_CAS").val(),
        idDistrito: $("#txtIdDistritoRIO_CAS").val(),
        todos: false
    },
            function () {
                setMensaje("#mensajeRIO_CAS", "Cargando Zonas ...", 1);
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    cargaDataAutoCompConTipo(JSON.parse(data), "#txtNumZonaRIO_CAS", "#txtDescZonaRIO_CAS", "#txtTipoZonaRIO_CAS", "#txtFechaIncidenciaRIO_CAS", 2, null, function () {
                    });
                },
                function (mensaje) {
                    setMensaje("#mensajeRIO_CAS", ".: Error Al cargar Zonas, no se puede continuar :.", 3);
                }, function (mensaje) {
        });
    }, function () {
    }, function () {
    }, true);
}

function registrarOcurrencia() {
    var miData = {
        idProvincia: $("#txtIdProvinciaRIO_CAS").val(),
        idDistrito: $("#txtIdDistritoRIO_CAS").val(),
        idSector: $("#txtIdSectorRIO_CAS").val(),
        descSectorRIO_CAS: $("#txtDescSectorRIO_CAS").val(),
        txtMznRIO_CAS: $("#txtMznRIO_CAS").val(),
        idInfraestructura: $("#txtIdInfraestructuraRIO_CAS").val(),
        descInfraestrutura: $("#txtDescInfraestructuraRIO_CAS").val(),
        fechaIncidencia: $("#txtFechaIncidenciaRIO_CAS").val().trim(),
        horaInicio: $("#txtHoraInicioRIO_CAS").val(),
        horaFin: $("#txtHoraFinRIO_CAS").val(),
        observacion: $("#txtObservacionRIO_CAS").val()
    };

    ajaxGeneral("guardarIncidenciaOperacional.htm", miData,
            function () {
                $("#btnGuardarInsidenciaRIO_CAS").button('option', 'disabled', true);
                setMensaje("#msjGuardaRegOcu_CAS", "GUARDANDO...", 1);
            },
            function (data) {
                ejecutarSuccessDefault(data,
                        function (mensaje, data) {
                            $("#txtHidIdIncidenciaOperacionalRIO_CAS").val(data);
                            $("#mensajeRIO_CAS").html(mensaje);
                            $("#btnLimpiarRegOcu_CAS").focus();
                            $("#btnImprimirRIO_CAS").button('option', 'disabled', false);
                        },
                        function (mensaje) {
                            $("#mensajeRIO_CAS").html(mensaje);
                        },
                        function (mensaje) {
                            $("#mensajeRIO_CAS").html(mensaje);
                        });
            },
            function () {
                $("#btnGuardarInsidenciaRIO_CAS").button('option', 'disabled', true);
                $("#btnImprimirRIO_CAS").button('option', 'disabled', true);

            },
            function () {
                //gotoHead ();
            });
}

function imprimirIncidenciaOperacional() {
    var numIncidencia = parseInt($("#txtHidIdIncidenciaOperacionalRIO_CAS").val()); //   txtNumeroReclamoITO_OPE
    if (numIncidencia.length === 0) {
        setMensaje("#mensajeRIO_CAS", "NO HAY INCIDENCIA OPERACIONAL QUE IMPRIMIR", 2);
        return;
    } else {
        $("#mensajeRIO_CAS").html("");
        setMensaje("#mensajeRIO_CAS", "SE GENERO CORRECTAMENTE LA INCIDENCIA NRO " + numIncidencia, 2);
        $.download('GenerarRepIncidenciaOperacional.htm', 'filename=reporte&format=pdf&numIncidencia=' + numIncidencia, "btnImprimirRIO_CAS", "mensajeRIO_CAS", "GENERANDO REPORTE DE INCIDENCIA OPERACIONAL", "REPORTE DE INCIDENCIA OPERACIONAL GENERADO CORRECTAMENTE", "INCIDENCIA OPERACIONAL");
    }
}
