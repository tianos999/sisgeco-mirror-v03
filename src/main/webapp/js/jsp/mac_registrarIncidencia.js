/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function after_ready_mac_registrarIncidencia(listaTipoPrioridadIncidencia, listaProvincias, usuarioProvincia, usuarioDistrito, listaTipoIncidencia) {

    listaTipoPrioridadIncidencia.sort(sortById);

    cargaDataAutoComp(listaTipoPrioridadIncidencia, "#txtIdIncidenciaPrioridadTRI_Mac", "#txtDesIncidenciaPrioridadTRI_Mac", "#txtViaRI_Mac", null, 1, '9071');

    $("#btnVerificarSuministroRI_Mac").button();
    $("#btnGuardarIncidenciaRI_Mac").button();
    $("#btnNuevoRI_Mac").button();

    estilizaBoton("#btnVerificarSuministroRI_Mac", BTN.BUSCAR);
    estilizaBoton("#btnGuardarIncidenciaRI_Mac", BTN.ATENDER_ENVIAR);
    estilizaBoton("#btnNuevoRI_Mac", BTN.NUEVO);

    limitarCajaTexto("#txtBreveDescripcionIncidenciaRI_Mac", 1024);

    saltoSiguiente("#txtIdCorrTipoIncidenciaRI_Mac", "#txtNumSuministroRI_Mac");
    saltoSiguiente("#txtNumSuministroRI_Mac", "#btnVerificarSuministroRI_Mac");
    saltoSiguiente("#txtIdIncidenciaPrioridadTRI_Mac", "#txtDiasEstimadoSolucionRI_Mac");
    saltoSiguiente("#txtDiasEstimadoSolucionRI_Mac", "#txtViaRI_Mac");

    saltoSiguiente("#txtViaRI_Mac", "#txtNumeroRI_Mac");
    saltoSiguiente("#txtNumeroRI_Mac", "#txtManzanaRI_Mac");
    saltoSiguiente("#txtManzanaRI_Mac", "#txtLoteRI_Mac");
    saltoSiguiente("#txtLoteRI_Mac", "#txtZonaRI_Mac");
    saltoSiguiente("#txtZonaRI_Mac", "#txtIdProvinciaRI_Mac");
    saltoSiguiente("#txtIdProvinciaRI_Mac", "#txtIdDistritoRI_Mac");
    saltoSiguiente("#txtIdDistritoRI_Mac", "#txtReferenciaRI_Mac");
    saltoSiguiente("#txtReferenciaRI_Mac", "#txtBreveDescripcionIncidenciaRI_Mac");
    saltoSiguiente("#txtBreveDescripcionIncidenciaRI_Mac", "#btnGuardarIncidenciaRI_Mac");

    eventoClickIncidenciaINC();

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaRI_Mac",
        descCompProvincia: "#txtDesProvinciaRI_Mac",
        idCompDistrito: "#txtIdDistritoRI_Mac",
        descCompDistrito: "#txtDesDistritoRI_Mac",
        idCompSiguiente: "#txtReferenciaRI_Mac",
        compAutoFoco: false
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

    crearDialogMensajeConfirmacion("#dialog-ConfirmarRegistrarIncidencia", null,
            function () {
                registrarIncidencia();
            }, null, "&#191; DESEA REGISTRAR LA INCIDENCIA?");
    buscaEscogeSuministro({
        input: "#txtNumSuministroRI_Mac",
        btn: "#btnVerificarSuministroRI_Mac"
    });
    $("#txtIdTipoIncidenciaTRI_Mac").focus();

    cargaDataAutoComp(listaTipoIncidencia, "#txtIdTipoIncidenciaTRI_Mac", "#txtDesTipoIncidenciaTRI_Mac", "#txtIdCorrTipoIncidenciaRI_Mac",
            function (idTipoIncidenciaT) {
                getListaIncidenciasPorTipo(idTipoIncidenciaT, "#txtIdCorrTipoIncidenciaRI_Mac", "#txtDesCorrTipoIncidenciaRI_Mac", "#txtNumSuministroRI_Mac",
                        null, null, null);
                asignarValorAC("#txtIdIncidenciaPrioridadTRI_Mac", "#txtDesIncidenciaPrioridadTRI_Mac", "");
            }, 1, '9072'
            );
}

function registrarIncidencia() {
    var data = {
        idCorrTipoIncidencia: $.trim($("#txtIdCorrTipoIncidenciaRI_Mac").val()),
        descripcionIncidencia: esn($.trim($("#txtBreveDescripcionIncidenciaRI_Mac").val())),
        numSuministro: $.trim($("#txtNumSuministroRI_Mac").val()),
        idIncidenciaPrioridadT: $.trim($("#txtIdIncidenciaPrioridadTRI_Mac").val()),
        diasEstimadoSolucion: $.trim($("#txtDiasEstimadoSolucionRI_Mac").val()),
        idProvincia: $.trim($("#txtIdProvinciaRI_Mac").val()),        
        idDistrito: $.trim($("#txtIdDistritoRI_Mac").val()),        
        zona: $.trim($("#txtZonaRI_Mac").val()),
        via: $.trim($("#txtViaRI_Mac").val()),
        manzana: $.trim($("#txtManzanaRI_Mac").val()),
        lote: $.trim($("#txtLoteRI_Mac").val()),        
        numero: $.trim($("#txtNumeroRI_Mac").val()),               
        referencia: esn($.trim($("#txtReferenciaRI_Mac").val())),        
    };
    ajaxGeneral("registrarIncidencia.htm", data, function () {
        setMensaje("#mensajeRI_Mac", "REGISTRANDO INCIDENCIA...", 1);
        adcoui("#btnGuardarIncidenciaRI_Mac", false);
    },
            function (datar) {
                ejecutarSuccessDefault(datar, function (msg, datar) {
                    var data = JSON.parse(datar);
                    $("#txtFecha_RINCD").val(data.fecha);
                    $("#txtHora_RINCD").val(data.hora);
                    $("#txtNumIncidenciaRI_Mac").val(data.numIncidencia);
                    setMensaje("#mensajeRI_Mac", msg, 2);
                    setEnabledComponentes_INC(false);
                    $(".clTxtId_SAP").attr("disabled", true);
                },
                        function (msg) {
                            setMensaje("#mensajeRI_Mac", msg, 3);
                            adcoui("#btnGuardarIncidenciaRI_Mac", true);
                        },
                        function (msg) {
                            setMensaje("#mensajeRI_Mac", msg, 3);
                            adcoui("#btnGuardarIncidenciaRI_Mac", true);
                        });
            },
            function (a, b, errorThrow) {
                setMensaje("#mensajeRI_Mac", errorThrow, 3);
                adcoui("#btnGuardarIncidenciaRI_Mac", true);

            },
            function () {
            });
}
var bol = false;
function verificarNumSuministro_INC() {
    if ($.trim($("#txtNumSuministroRI_Mac").val()) != "") {
        setMensaje("#mensajeVerificarNumSuministroRI_Mac", "", 0)
        ajaxGeneral("buscarSuministroRegistrarProblema.htm", {
            numSuministro: ($("#txtNumSuministroRI_Mac")).val()
        },
                function () {
                    adcoui("#btnVerificarSuministroRI_Mac", false);
                    setMensaje("#mensajeVerificarNumSuministroRI_Mac", "BUSCANDO SUMINISTRO...", 1);
                },
                function (datar) {
                    ejecutarSuccessDefault(datar, function (msg, data) {
                        dataCliente = JSON.parse(data);
                        $("#txtViaRI_Mac").val(dataCliente.to_ClienteDireccion.tipoVia + ' ' + dataCliente.to_ClienteDireccion.descVia);
                        $("#txtNumeroRI_Mac").val(dataCliente.to_ClienteDireccion.numero);
                        $("#txtManzanaRI_Mac").val(dataCliente.to_ClienteDireccion.manzana);
                        $("#txtLoteRI_Mac").val(dataCliente.to_ClienteDireccion.lote);
                        $("#txtZonaRI_Mac").val(dataCliente.to_ClienteDireccion.tipoZona + ' ' + dataCliente.to_ClienteDireccion.descZona);

                        $("#mensajeVerificarNumSuministroRI_Mac").html(msg);
                        $("#txtNumSuministroRI_Mac").attr("readonly", true);
                        $("#txtIdIncidenciaPrioridadTRI_Mac").focus();
                        $("#btnVerificarSuministroRI_Mac").attr("value", "otro");
                        $("#txtIdProvinciaRI_Mac").val(dataCliente.idProvincia);
                        $("#txtDesProvinciaRI_Mac").val(dataCliente.descripcionProvincia);
                        $("#txtIdDistritoRI_Mac").val(dataCliente.idDistrito);
                        $("#txtDesDistritoRI_Mac").val(dataCliente.descripcionDistrito);
                        bol = true;
                    },
                            function (msg) {
                                setMensaje("#mensajeVerificarNumSuministroRI_Mac", msg, 0);
                                $("#txtNumSuministroRI_Mac").focus();
                                bol = false;
                            },
                            function (msg) {
                                setMensaje("#mensajeVerificarNumSuministroRI_Mac", msg, 0);
                                $("#txtNumSuministroRI_Mac").focus();
                                bol = false
                            });
                },
                function (a, b, errorThrow) {
                    setMensaje("#mensajeRI_Mac", errorThrow, 0);
                },
                function () {
                    adcoui("#btnVerificarSuministroRI_Mac", true);
                });

    } else {
        setMensaje("#mensajeVerificarNumSuministroRI_Mac", "Ingrese un valor", 3)
        $("#txtNumSuministroRI_Mac").focus();
    }
}

function eventoClickIncidenciaINC() {
    $("#btnGuardarIncidenciaRI_Mac").click(function () {
        validadDatos_INC();
    });
    $("#btnVerificarSuministroRI_Mac").click(function () {
        if (bol) {
            $("#txtNumSuministroRI_Mac").attr("readonly", false);
            $("#txtNumSuministroRI_Mac").focus();
            $("#btnVerificarSuministroRI_Mac").attr("value", "Verificar");
            bol = false;
        } else
            verificarNumSuministro_INC();
    });
    $("#btnNuevoRI_Mac").click(function () {
        cargaDinamicoComercial($("#txtIdFlujoINC_incidencias").val(), "nuevoRegistrarIncidencia", "#divRegistrarIncidencia");
    });
}

function validadDatos_INC() {
    var datObligatorio = [
        {
            id: "#txtIdTipoIncidenciaTRI_Mac",
            descripcion: "TIPO_INCIDENCIA"
        },
        {
            id: "#txtIdCorrTipoIncidenciaRI_Mac",
            descripcion: "INCIDENCIA"
        },
        {
            id: "#txtIdIncidenciaPrioridadTRI_Mac",
            descripcion: "PRIORIDAD_DE_INCIDENCIA"
        },
        {
            id: "#txtDiasEstimadoSolucionRI_Mac",
            descripcion: "TIEMPO_ESTIMADO_SOLUCION"
        },
        {
            id: "#txtViaRI_Mac",
            descripcion: "VIA(CALLE/JIRON/AVENIDA)"
        },
        {
            id: "#txtZonaRI_Mac",
            descripcion: "ZONA(URBANIZACION/BARRIO)"
        },
        {
            id: "#txtIdDistritoRI_Mac",
            descripcion: "DISTRITO"
        },
        {
            id: "#txtDesCorrTipoIncidenciaRI_Mac",
            descripcion: "DESCRIPCION_TIPO_INCIDENCIA"
        },
        {
            id: "#txtBreveDescripcionIncidenciaRI_Mac",
            descripcion: "BREVE_DESCRIPCION_DE_LA_INCIDENCIA"
        }
    ];
    var mensaje = evaluarCamposVacios(datObligatorio);

    if ($.trim(mensaje).length != 0) {
        $("#mensajeRI_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + " </span>");
        return;
    }

    if (bol === false && $.trim($("#txtNumSuministroRI_Mac").val()).length > 0) {
        setMensaje("#mensajeRI_Mac", "VERIFIQUE NUMERO DE SUMINISTRO", 3);
        gotoHead();
        return;
    }
    $("#dialog-ConfirmarRegistrarIncidencia").dialog("open");
}

function setEnabledComponentes_INC(b) {
    $(".clTxtRI_Mac").attr("disabled", !b);
    adcoui("#btnVerificarSuministroRI_Mac", b);
}
