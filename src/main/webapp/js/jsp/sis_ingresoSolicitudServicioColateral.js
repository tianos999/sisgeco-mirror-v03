var TAB_ISSC_Sis = {
    SERVICIOS: 0,
    SOLICITANTE: 1,
    REPRESENTANTE: 2,
    COMPLEMENTARIOS: 3
};

var listaAsientoServicioValidadoLocalISSC_Sis = [];

function inicia_sis_ingresoSolicitudServicioColateral(sufijo) {
    crearComponentesISSC_Sis(sufijo);
    asignarEventosISSC_Sis(sufijo);
    cargarDatosInicioISSC_Sis(sufijo);
    iniciarISSC_Sis(sufijo);
}

function crearComponentesISSC_Sis(sufijo) {
    crearTablasISSC_Sis(sufijo);
    crearBotonesISSG_Sis(sufijo);
    estilizarBotonesISSG_Sis(sufijo);
    limitarCajasTextoISSG_Sis(sufijo);
    crearTabsISSC_Sis(sufijo);
    crearDialogosISSC_Sis(sufijo);
    crearComponentesSolicitantesISSC_Sis(sufijo);
}

function crearTablasISSC_Sis(sufijo) {
    cargarTablaServicioISSC_Sis("#listServicios" + sufijo);
    cargarTablaActividadesISSC_Sis("#listActividades" + sufijo);
}

function asignarEventosISSC_Sis(sufijo) {
    asignarSaltosISSC_Sis(sufijo);
    eventEscogeSuministroISSG_Sis(sufijo);
    eventBtnImpRcbISSG_Sis(sufijo);
    eventChkTipoSoliISSG_Sis(sufijo, TAB_ISSC_Sis);
    eventBtnBuscarSuministroISSG_Sis(sufijo);
    eventBtnAceptarDirSoliISSG_Sis(sufijo);
    eventBtnAceptarDirReprISSG_Sis(sufijo);
    eventBtnAceptarISSG_Sis(sufijo, function(sufijo) {
        evaluarFormParaRegistrarISSC_Sis(sufijo);
    });
    eventBtnNuevoISSG_Sis(sufijo);
    eventBtnSalirISSG_Sis(sufijo);
    eventBtnImpSolISSG_Sis(sufijo);
    eventCambiosACSoliISSG_Sis(sufijo);
    eventCambiosACReprISSG_Sis(sufijo);
    eventActividadesISSC_Sis(sufijo);
}

function eventActividadesISSC_Sis(sufijo) {
    $("input[id^='" + getIdActISSC_Sis(sufijo) + "']").bind('input change click', function(event) {
        if (!$(this).data("previousValue") || $(this).data("previousValue") !== $(this).val()) {
            verificaCantidadISSC_Sis(sufijo, event);
            $(this).data("previousValue", $(this).val());
        }
    });
}

function cargarDatosInicioISSC_Sis(sufijo) {
    cargaDataAutoComp(getProvinciasISSU_Sis(), "#txtIdProvinciaSoli" + sufijo, "#txtDescProvinciaSoli" + sufijo, "#txtIdDistritoSoli" + sufijo,
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoSoli" + sufijo, "#txtDescDistritoSoli" + sufijo, "#txtNumZonaSoli" + sufijo,
                        function(idDistrito) {
                            $(".clPDDepSoli" + sufijo).attr("disabled", false);
                            obtenerZonasViasISSC_Sis(idProvincia, idDistrito, function() {
                                cargaZVDefaultSoliISSC_Sis(sufijo);
                            }, sufijo);
                            $("#txtNumZonaSoli" + sufijo).focus();
                        }, null, true);
            });

    cargaDataAutoComp(getProvinciasISSU_Sis(), "#txtIdProvinciaRepr" + sufijo, "#txtDescProvinciaRepr" + sufijo, "#txtIdDistritoRepr" + sufijo,
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoRepr" + sufijo, "#txtDescDistritoRepr" + sufijo, "#txtNumZonaRepr" + sufijo,
                        function(idDistrito) {
                            $(".clPDDepRepr" + sufijo).attr("disabled", false);
                            obtenerZonasViasISSC_Sis(idProvincia, idDistrito, function() {
                                cargaZVDefaultReprISSC_Sis(sufijo);
                            }, sufijo);
                            $("#txtNumZonaRepr" + sufijo).focus();
                        }, null, true);
            });

    cargaDataListAuto(getListaManzanasMunicipalesISSU_Sis(), "#datalistManzanasMuni" + sufijo, "#txtMznSoli" + sufijo, "#txtLoteSoli" + sufijo, "8054", function() {
        verificarCambiosAC("#txtMznSoli" + sufijo, ["#txtDirSoli" + sufijo]);
    });

    cargaDataListAuto(getListaManzanasMunicipalesISSU_Sis(), "#datalistManzanasMuni" + sufijo, "#txtMznRepr" + sufijo, "#txtLoteRepr" + sufijo, "8054", function() {
        verificarCambiosAC("#txtMznRepr" + sufijo, ["#txtDirRepr" + sufijo]);
    });
}

function reiniciarEstadosSoliReprISSC_Sis(sufijo) {
    adcoui("#btnBuscarClienteSoli" + sufijo, true);
    adcoui("#btnBuscarClienteRepr" + sufijo, true);
    adco(".clDatCompSoli" + sufijo, true);
    adco(".clDatCompRepr" + sufijo, true);
    adco(".clDatCliRepr" + sufijo, false);
    adcoui("#btnAceptarDirRepr" + sufijo, false);
    adco(".clDocCliSoli" + sufijo, true);
    adco(".clDocCliRepr" + sufijo, true);
    $("#btnBuscarClienteSoli" + sufijo).attr("value", "BUSCAR");
    $("#txtDocSoli" + sufijo).attr("readonly", false);
    mdch("#chkTipoSoli" + sufijo, false);
    adco("#chkTipoSoli" + sufijo, true);
    mdch("#chkTipoSoli" + sufijo, false);
}

function iniciarISSC_Sis(sufijo) {
    reiniciarEstadosSoliReprISSC_Sis(sufijo);
    adcoui("#btnBuscarSuministro" + sufijo, true);
    adcoui("#btnImpSol" + sufijo, false);
    adcoui("#btnImpRcb" + sufijo, false);
    adcoui("#btnAceptar" + sufijo, true);
    selTab("#tabs" + sufijo, TAB_ISSC_Sis.SERVICIOS);
    dhTabs("#tabs" + sufijo, [TAB_ISSC_Sis.REPRESENTANTE]);
    $("#txtNumSol" + sufijo).val("");
    $("#txtNumInscripcion" + sufijo).val("");
    $("#txtNumInscripcion" + sufijo).focus();
}

function evaluarFormParaRegistrarISSC_Sis(sufijo) {
    var evaluacion = evaluarPaginaISSC_Sis(sufijo);
    if (evaluacion.length > 0) {
        setMensaje("#mensaje" + sufijo, evaluacion, 3);
        return;
    }
    var ok = "\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO ?";
    var msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + ok + "</span></strong></p>";

    $("#dialog-Guardar" + sufijo).dialog('open');
    $("#dialog-Guardar" + sufijo).html(msj);
}

function reiniciarFormISSC_Sis(sufijo) {
    $("#form" + sufijo).get(0).reset();
    $("#txtHNumInscripcion" + sufijo).val("");
    $("#txtHIdBase" + sufijo).val("");
    adco("#txtNumInscripcion" + sufijo, true);
    adcoui("#btnBuscarSuministro" + sufijo, true);
    $("#mensaje" + sufijo).html("");
    iniciarISSC_Sis(sufijo);
    gotoHead();
    $("#txtLugarSol" + sufijo).html("SOLICITUD SE REGISTRAR&Aacute; EN " + $("#txtHDescProvinciaSolicitud" + sufijo).val() + " - " + $("#txtHDescDistritoSolicitud" + sufijo).val());
    $("#txtUsarProvDistrSuministro" + sufijo).val("false");
}

function cargaZVDefaultSoliISSC_Sis(sufijo) {
    cargaDataAutoCompConTipo(getListaZonasISSC_Sis(), "#txtNumZonaSoli" + sufijo, "#txtDescZonaSoli" + sufijo, "#txtTipoZonaSoli" + sufijo, "#txtNumViaSoli" + sufijo, 2, null, function() {
        obtenerZonas($("#txtIdProvinciaSoli" + sufijo).val(), $("#txtIdDistritoSoli" + sufijo).val(), "#txtNumZonaSoli" + sufijo, "#txtTipoZonaSoli" + sufijo, "#txtDescZonaSoli" + sufijo, "#txtNumViaSoli" + sufijo, false);
    });
    cargaDataAutoCompConTipo(getListaViasISSC_Sis(), "#txtNumViaSoli" + sufijo, "#txtDescViaSoli" + sufijo, "#txtTipoViaSoli" + sufijo, "#txtMznSoli" + sufijo, 2, null, function() {
        obtenerVias($("#txtIdProvinciaSoli" + sufijo).val(), $("#txtIdDistritoSoli" + sufijo).val(), "#txtNumViaSoli" + sufijo, "#txtTipoViaSoli" + sufijo, "#txtDescViaSoli" + sufijo, "#txtMznSoli" + sufijo, false);
    });
}

function cargaZVDefaultReprISSC_Sis(sufijo) {
    cargaDataAutoCompConTipo(getListaZonasISSC_Sis(), "#txtNumZonaRepr" + sufijo, "#txtDescZonaRepr" + sufijo, "#txtTipoZonaRepr" + sufijo, "#txtNumViaRepr" + sufijo, 2, null, function() {
        obtenerZonas($("#txtIdProvinciaRepr" + sufijo).val(), $("#txtIdDistritoRepr" + sufijo).val(), "#txtNumZonaRepr" + sufijo, "#txtTipoZonaRepr" + sufijo, "#txtDescZonaRepr" + sufijo, "#txtNumViaRepr" + sufijo, false);
    });
    cargaDataAutoCompConTipo(getListaViasISSC_Sis(), "#txtNumViaRepr" + sufijo, "#txtDescViaRepr" + sufijo, "#txtTipoViaRepr" + sufijo, "#txtMznRepr" + sufijo, 2, null, function() {
        obtenerVias($("#txtIdProvinciaRepr" + sufijo).val(), $("#txtIdDistritoRepr" + sufijo).val(), "#txtNumViaRepr" + sufijo, "#txtTipoViaRepr" + sufijo, "#txtDescViaRepr" + sufijo, "#txtMznRepr" + sufijo, false);
    });
}

function getListaZonasISSC_Sis() {
    return "";
}

function getListaViasISSC_Sis() {
    return "";
}

function obtenerZonasViasISSC_Sis(t_idProvincia, t_idDistrito, funcionLLenado, sufijo) {
    ajaxGeneral("obtenerZonasPorProvinciaDistrito.htm", {
        idProvincia: t_idProvincia,
        idDistrito: t_idDistrito,
        todos: false
    },
    function() {
        setMensaje("#mensaje" + sufijo, "Cargando Zonas ...", 1);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    getListaZonasISSC_Sis = function() {
                        return eval(data);
                    };
                    ajaxGeneral("obtenerViasPorProvinciaDistrito.htm", {
                        idProvincia: t_idProvincia,
                        idDistrito: t_idDistrito,
                        todos: false
                    },
                    function() {
                        setMensaje("#mensaje" + sufijo, "Cargando Vias ...", 1);
                    }, function(datar) {
                        ejecutarSuccessDefault(datar,
                                function(mensaje, data) {
                                    getListaViasISSC_Sis = function() {
                                        return eval(data);
                                    }
                                    setMensaje("#mensaje" + sufijo, "Carga Completa", 2);
                                    funcionLLenado();
                                },
                                function(mensaje) {
                                    setMensaje("#mensaje" + sufijo, ".: Error Al cargar Vias, no se puede continuar :.", 3);
                                }, function(mensaje) {
                        });
                    }, function() {
                    }, function() {
                    }, true);
                },
                function(mensaje) {
                    setMensaje("#mensaje" + sufijo, ".: Error Al cargar Zonas, no se puede continuar :.", 3);
                }, function(mensaje) {
        });
    }, function() {
    }, function() {
    }, true);
}


function evaluarPaginaISSC_Sis(sufijo) {
    var evaluacion = getEvaluacionSuministroISSG_Sis(sufijo);
    if (evaluacion !== null) {
        return ejecutarEvaluacionISSG_Sis(evaluacion, sufijo);
    }
    evaluacion = getEvaluacionServiciosISSC_Sis(sufijo);
    if (evaluacion !== null) {
        return ejecutarEvaluacionISSG_Sis(evaluacion, sufijo);
    }
    evaluacion = getEvaluacionSolicitanteISSG_Sis(sufijo, TAB_ISSC_Sis);
    if (evaluacion !== null) {
        return ejecutarEvaluacionISSG_Sis(evaluacion, sufijo);
    }
    evaluacion = getEvaluacionRepresentanteISSG_Sis(sufijo, TAB_ISSC_Sis);
    if (evaluacion !== null) {
        return ejecutarEvaluacionISSG_Sis(evaluacion, sufijo);
    }
    return "";
}

function getIdActISSC_Sis(sufijo) {
    return "txtCantCol" + sufijo;
}

function getIdActJQISSC_Sis(sufijo) {
    return "#" + getIdActISSC_Sis(sufijo);
}

function getEvaluacionServiciosISSC_Sis(sufijo) {
    var evaluacion = {};
    if (tieneActividadesSeleccionadasISSC_Sis(sufijo) === false) {
        evaluacion.tab = TAB_ISSC_Sis.SERVICIOS;
        evaluacion.mensaje = "SELECCIONE AL MENOS UNA ACTIVIDAD";
        return evaluacion;
    }
    return null;
}

function tieneActividadesSeleccionadasISSC_Sis(sufijo) {
    var tieneSeleccion = false;
    $("input[id^='" + getIdActISSC_Sis(sufijo) + "']").each(function(id, input) {
        if (isNumeric($(input).val()) && Number($(input).val()) > 0) {
            tieneSeleccion = true;
        }
    });
    return tieneSeleccion;
}

function getDataFromServiciosISSC_Sis(sufijo) {
    var listTmp = [];
    listTmp = eval($("#listServicios" + sufijo).getGridParam('data'));
    var list = [];
    for (var i in listTmp) {
        var srv = {};
        srv.numServicio = listTmp[i].id;
        srv.cantidad = 1;
        srv.costo = -1;
        srv.listaActividades = JSON.stringify(getDataFromActividadesISSC_Sis(sufijo));
        list.push(srv);
    }
    return list;
}

function getDataFromActividadesISSC_Sis(sufijo) {
    var listaActividades = [];
    listaActividades = eval($("#listActividades" + sufijo).getGridParam('data'));
    var list = [];
    for (var i in listaActividades) {
        var cantidad = Number($(getIdActJQISSC_Sis(sufijo) + listaActividades[i].id).val());
        if (cantidad > 0) {
            var srv = {};
            srv.numServicio = listaActividades[i].id;
            srv.cantidad = cantidad;
            srv.costo = listaActividades[i].precio;
            list.push(srv);
        }
    }
    return list;
}

function guardarSolicitudServicioISSC_Sis(sufijo) {
    var arrayServicios = getDataFromServiciosISSC_Sis(sufijo);
    var data = getDataToSendISSG_Sis(sufijo, arrayServicios);

    var exito = false;
    var url = "registrarSolicitudServicioColateral.htm";
    ajaxGeneral(url, {
        datos: JSON.stringify(data)
    }, function() {
        $("#mensaje" + sufijo).html("<span class='lbinfo'>GUARDANDO...</span>");
        $("#txtIdCorrZonal" + sufijo).attr("disabled", true);
        $("#txtNumInscripcion" + sufijo).attr("disabled", true);
        $("#txtNumSolAnterior" + sufijo).attr("disabled", true);
        adcoui("#btnAceptar" + sufijo, false);
        adcoui("#btnBuscarSuministro" + sufijo, false);
        adcoui("#btnSalir" + sufijo, false);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    exito = true;
                    adcoui("#btnImpSol" + sufijo, true);
                    adcoui("#btnImpRcb" + sufijo, true);
                    var dataJSON = JSON.parse(data);
                    $("#txtNumSol" + sufijo).val(dataJSON.numSolicitud);
                    if (dataJSON.generaRecibo === true) {
                        adcoui("#btnImpRcb" + sufijo, true);
                    }
                    $("#mensaje" + sufijo).html(mensaje);

                    $("#btnImpSol" + sufijo).focus();
                }, function(mensaje) {
            $("#mensaje" + sufijo).html(mensaje);
            $("#btnAceptar" + sufijo).focus();
        }, function(mensaje) {
            $("#mensaje" + sufijo).html(mensaje);
            $("#btnAceptar" + sufijo).focus();
        });
    },
            function(a, b, errorThrow) {
                $("#mensaje" + sufijo).html(errorThrow);
            },
            function() {
                adcoui("#btnAceptar" + sufijo, !exito);
                adcoui("#btnBuscarSuministro" + sufijo, !exito);
                adcoui("#btnSalir" + sufijo, true);
            }
    );
}

function crearDialogosISSC_Sis(sufijo) {
    crearDialogMensajeConfirmacion("#dialog-BuscarSuministro" + sufijo, null,
            function() {
                buscarSuministroISSG_Sis(sufijo, function(data, sufijo) {
                    reiniciarEstadosSoliReprISSC_Sis(sufijo);
                    cargaDatosFromSuministroISSG_Sis(data, sufijo);
                    $("#txtObservacion" + sufijo).focus();
                });
            },
            null, '\u00BFDESEA CARGAR SUMINISTRO? EL BUSCAR EL SUMINISTRO CARGAR&Aacute; DATOS DEL TITULAR DEL SUMINISTRO.', 340);

    crearDialogMensajeConfirmacion("#dialog-Nuevo" + sufijo, null,
            function() {
                reiniciarFormISSC_Sis(sufijo);
            },
            null, '\u00BFDESEA REALIZAR UNA NUEVA SOLICITUD DE SERVICIO?');

    crearDialogMensajeConfirmacion("#dialog-Guardar" + sufijo, null,
            function() {
                guardarSolicitudServicioISSC_Sis(sufijo);
            },
            null, '\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO COLATERAL ?');

    crearDialogMensajeConfirmacion("#dialog-Cancelar" + sufijo, null,
            function() {
                cargaDinamicoComercial($("#idFlujo" + sufijo).val(), "atras", "#ingresarSolicitudServicioUnico" + sufijo);
            },
            null, '\u00BFDESEA SELECCIONAR UNA NUEVA LOCALIDAD DE ATENCI&Oacute;N ?');
}

function crearTabsISSC_Sis(sufijo) {
    $("#tabs" + sufijo).crearTabs({
        selects: [{
                index: TAB_ISSC_Sis.SERVICIOS,
                input: "#txtObservacion" + sufijo,
                event: function() {
                    $("#txtObservacion" + sufijo).focus();
                }
            }, {
                index: TAB_ISSC_Sis.SOLICITANTE,
                input: "#txtIdTipoDocSoli" + sufijo,
                event: function() {
                    $("#txtIdTipoDocSoli" + sufijo).focus();
                }
            }, {
                index: TAB_ISSC_Sis.REPRESENTANTE,
                input: "#txtIdTipoDocRepr" + sufijo,
                event: function() {
                    $("#txtIdTipoDocRepr" + sufijo).focus();
                }
            }
        ]
    });
}

function crearComponentesSolicitantesISSC_Sis(sufijo) {
    cargaDatosClienteSoliISSG_Sis(sufijo);
    cargaDatosClienteReprISSG_Sis(sufijo);
}

function asignarSaltosISSC_Sis(sufijo) {
    saltoSiguiente("#txtNumInscripcion" + sufijo, "#btnBuscarSuministro" + sufijo, 'num');
    saltoSiguienteSoliISSG_Sis(sufijo);
    saltoSiguienteReprISSG_Sis(sufijo);
}


function verificaCantidadISSC_Sis(sufijo, event) {
    var txtNumber = "#" + event.target.id;
    var max = $(txtNumber).attr("max");
    var min = $(txtNumber).attr("min");
    var value = $(txtNumber).val();
    if (value > max) {
        setMensaje("#mensaje" + sufijo, "LA CANTIDAD INGRESADA DEBE ESTAR ENTRE [" + min + " , " + max + "]", MSG.FRACASO, false);
        resetCantidadISSC_Sis(txtNumber);
        actualizarDependientesISSC_Sis(sufijo);
        return;
    }
    if (value > 0) {
        var numServicio = txtNumber.replace(getIdActJQISSC_Sis(sufijo), "");
        verificarActividadISSC_Sis(sufijo, numServicio);
    }
    actualizarDependientesISSC_Sis(sufijo);
}

function resetCantidadISSC_Sis(txtNumber) {
    $(txtNumber).val("0");
    $(txtNumber).focus();
    $(txtNumber).select();
}

function actualizarDependientesISSC_Sis(sufijo) {
    actualizarPreciosISSC_Sis(sufijo);
    actualizarObsISSC_Sis(sufijo);
    activarComponentesVistaISSC_Sis(sufijo);
}

function actualizarPreciosISSC_Sis(sufijo) {
    var dataTmp = [];
    var importe = Number(0);
    var igvH = $("#txtHIGV" + sufijo).val();
    var imp = "#txtImporte" + sufijo;
    var red = "#txtRedondeo" + sufijo;
    var tot = "#txtTotal" + sufijo;
    var igv = "#txtIGV" + sufijo;

    dataTmp = eval($("#listActividades" + sufijo).getGridParam('data'));
    igvH = Number(igvH);
    $("input[id^='" + getIdActISSC_Sis(sufijo) + "']").each(function(id, input) {
        if (isNumeric($(input).val())) {
            importe = importe + Number(dataTmp[id].precio * $(input).val());
        }
    });
    importe = Number(redondea(importe, 2));
    var montos = getMontosCalculados(importe, igvH);
    $(imp).val(montos.importeR);
    $(igv).val(montos.igvR);
    $(red).val(montos.redondeo);
    $(tot).val(montos.total);
}

function actualizarObsISSC_Sis(sufijo) {
    var listaServicios = eval($("#listServicios" + sufijo).getGridParam("data"));
    var listaActividades = eval($("#listActividades" + sufijo).getGridParam('data'));
    var msjObservacion = "";
    if (listaServicios.length > 0) {
        msjObservacion = "SERVICIO SOLICITADO: ";
        for (var i in listaServicios) {
            msjObservacion = msjObservacion + " " + listaServicios[i].descripcion + ", ";
        }
    }
    if (listaActividades.length > 0) {
        msjObservacion = msjObservacion + "\u000A" + "ACTIVIDADES AGREGADAS: ";
        for (var i in listaActividades) {
            if (Number($(getIdActJQISSC_Sis(sufijo) + listaActividades[i].id).val()) > 0) {
                msjObservacion = msjObservacion + " " + listaActividades[i].descripcion + ", ";
            }
        }
    }
    $("#txtObservacion" + sufijo).val(msjObservacion);
}

function activarComponentesVistaISSC_Sis(sufijo) {
    dhTabs("#tabs" + sufijo, [TAB_ISSC_Sis.REPRESENTANTE]);
}

function verificarActividadISSC_Sis(sufijo, numServicio) {
    try {
        var o = {
            numServicio: numServicio,
            caption: "#mensaje" + sufijo,
            exito: function() {
            },
            error: function() {
                resetCantidadISSC_Sis(getIdActJQISSC_Sis(sufijo) + numServicio);
            },
            complete: function(servicio) {
            }
        };
        verificarAsientoActividadISSC_Sis(o);
    } catch (e) {
        console.log(e);
    }
}

function verificarAsientoActividadISSC_Sis(options) {
    ajaxGeneral("validarAsientoDeServicio.htm", {
        numServicio: options.numServicio
    }, function() {
        setMensaje(options.caption, "VALIDANDO ASIENTOS...", MSG.INFO);
    }, function(datare) {
        ejecutarSuccessDefault(datare,
                function(mensaje, datar) {
                    setMensaje(options.caption, mensaje, MSG.INFO2);
                    options.exito();
                },
                function(mensaje) {
                    setMensaje(options.caption, mensaje, MSG.FRACASO);
                    options.error();
                },
                function(mensaje) {
                    setMensaje(options.caption, mensaje, MSG.FRACASO);
                    options.error();
                });
    }, function(a, b, errorThrow) {
        setMensaje(options.caption, errorThrow, MSG.EXCEPTION);
        options.error();
    }, function() {
    }, false);
}

function cargarTablaServicioISSC_Sis(tabla) {
    var c = ['N&deg;', 'Servicio', 'Cant.', 'Cliente', 'Tiempo'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 2,
            align: 'left',
            key: true,
            sortable: false
        },
        {
            name: 'descripcion',
            index: 'descripcion',
            width: 18,
            align: 'left',
            sortable: false
        },
        {
            name: 'cantidad',
            index: 'cantidad',
            width: 2,
            sorttype: "int",
            align: 'left',
            hidden: true,
            sortable: false
        },
        {
            name: 'descTipoCliente',
            index: 'descTipoCliente',
            width: 6,
            align: 'left',
            sortable: false
        },
        {
            name: 'tiempo',
            index: 'tiempo',
            width: 4,
            align: 'center',
            sortable: false
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        caption: 'Servicios',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 1,
        rowList: [1],
        viewrecords: true,
        viewGrid: true
    });
    $(tabla).trigger('reloadGrid');
}

function cargarTablaActividadesISSC_Sis(tabla) {
    var c = ['N&deg;', 'Actividad', 'Costo', 'Cantidad'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 2,
            align: 'left',
            key: true,
            sortable: false
        },
        {
            name: 'descripcion',
            index: 'descripcion',
            width: 18,
            align: 'left',
            sortable: false
        },
        {
            name: 'precio',
            index: 'precio',
            width: 4,
            sorttype: "int",
            align: 'right',
            formatter: 'number',
            formatoptions: {
                decimalPlaces: 2,
                decimalSeparator: "."
            },
            sortable: false
        },
        {
            name: 'cantidad',
            index: 'cantidad',
            width: 4,
            align: 'left',
            sortable: false
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 450,
        caption: 'Actividades',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 100,
        rowList: [100],
        viewrecords: true,
        viewGrid: true
    });
    $(tabla).trigger('reloadGrid');
}