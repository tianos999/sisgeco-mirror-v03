var TAB_ISSU_Sis = {
    SERVICIOS: 0,
    SOLICITANTE: 1,
    REPRESENTANTE: 2,
    COMPLEMENTARIOS: 3
};

function inicia_sis_ingresoSolicitudServicioUnico(sufijo) {
    crearComponentesISSU_Sis(sufijo);
    asignarEventosISSU_Sis(sufijo);
    cargarDatosInicioISSU_Sis(sufijo);
    iniciarISSU_Sis(sufijo);
}

function crearComponentesISSU_Sis(sufijo) {
    crearBotonesISSG_Sis(sufijo);
    estilizarBotonesISSG_Sis(sufijo);
    limitarCajasTextoISSG_Sis(sufijo);
    crearTabsISSU_Sis(sufijo);
    crearDialogosISSU_Sis(sufijo);
    crearComponentesSolicitantesISSU_Sis(sufijo);
}

function asignarEventosISSU_Sis(sufijo) {
    asignarSaltosISSU_Sis(sufijo);
    eventEscogeSuministroISSG_Sis(sufijo);
    eventTxtImporteISSU_Sis(sufijo);
    eventBtnImpRcbISSG_Sis(sufijo);
    eventChkTipoSoliISSG_Sis(sufijo, TAB_ISSU_Sis);
    eventBtnBuscarSuministroISSG_Sis(sufijo);
    eventBtnAceptarDirSoliISSG_Sis(sufijo);
    eventBtnAceptarDirReprISSG_Sis(sufijo);
    eventBtnAceptarISSG_Sis(sufijo, function(sufijo) {
        evaluarFormParaRegistrarISSU_Sis(sufijo);
    });
    eventBtnNuevoISSG_Sis(sufijo);
    eventBtnSalirISSG_Sis(sufijo);
    eventBtnImpSolISSG_Sis(sufijo);
    eventCambiosACSoliISSG_Sis(sufijo);
    eventCambiosACReprISSG_Sis(sufijo);
}

function cargarDatosInicioISSU_Sis(sufijo) {
    cargaDataAutoComp(getProvinciasISSU_Sis(), "#txtIdProvinciaSoli" + sufijo, "#txtDescProvinciaSoli" + sufijo, "#txtIdDistritoSoli" + sufijo,
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoSoli" + sufijo, "#txtDescDistritoSoli" + sufijo, "#txtNumZonaSoli" + sufijo,
                        function(idDistrito) {
                            $(".clPDDepSoli" + sufijo).attr("disabled", false);
                            obtenerZonasViasISSU_Sis(idProvincia, idDistrito, function() {
                                cargaZVDefaultSoliISSU_Sis(sufijo);
                            }, sufijo);
                            $("#txtNumZonaSoli" + sufijo).focus();
                        }, null, true);
            });

    cargaDataAutoComp(getProvinciasISSU_Sis(), "#txtIdProvinciaRepr" + sufijo, "#txtDescProvinciaRepr" + sufijo, "#txtIdDistritoRepr" + sufijo,
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoRepr" + sufijo, "#txtDescDistritoRepr" + sufijo, "#txtNumZonaRepr" + sufijo,
                        function(idDistrito) {
                            $(".clPDDepRepr" + sufijo).attr("disabled", false);
                            obtenerZonasViasISSU_Sis(idProvincia, idDistrito, function() {
                                cargaZVDefaultReprISSU_Sis(sufijo);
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

function reiniciarEstadosSoliReprISSU_Sis(sufijo) {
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

function iniciarISSU_Sis(sufijo) {
    adcoui("#btnBuscarSuministro" + sufijo, true);

    adcoui("#btnImpSol" + sufijo, false);
    adcoui("#btnImpRcb" + sufijo, false);
    adcoui("#btnAceptar" + sufijo, true);

    mdch("#rdoGenCola" + sufijo, false);
    mdch("#rdoCargNvaFact" + sufijo, false);

    selTab("#tabs" + sufijo, TAB_ISSU_Sis.SERVICIOS);
    dhTabs("#tabs" + sufijo, [TAB_ISSU_Sis.REPRESENTANTE]);

    $("#txtNumSol" + sufijo).val("");
    $("#txtNumInscripcion" + sufijo).val("");
    $("#txtNumInscripcion" + sufijo).focus();
    if(solicitaRecuperoUsuariosDirectoISSU_Sis(sufijo)){
        crearDialogProyectoConexionesISSG_Sis(sufijo);
        crearTablaProyectoConexionesISSG_Sis(sufijo);
    }
        
    adcoui("#btnBuscarClienteSoli" + sufijo, true);
    $("#txtIdTipoDocSoli" + sufijo).attr("disabled", false);
    $("#txtDocSoli" + sufijo).attr("disabled", false);
    $("#txtDocSoli" + sufijo).attr("readonly", false);
}

function evaluarFormParaRegistrarISSU_Sis(sufijo) {
    var evaluacion = evaluarPaginaISSU_Sis(sufijo);
    if (evaluacion.length > 0) {
        setMensaje("#mensaje" + sufijo, evaluacion, 3);
        return;
    }
    var ok = "\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO ?";
    var msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + ok + "</span></strong></p>";

    $("#dialog-Guardar" + sufijo).dialog('open');
    $("#dialog-Guardar" + sufijo).html(msj);
}

function reiniciarFormISSU_Sis(sufijo) {
    $("#form" + sufijo).get(0).reset();
    $("#txtHNumInscripcion" + sufijo).val("");
    $("#txtHIdBase" + sufijo).val("");
    adco("#txtNumInscripcion" + sufijo, true);
    adcoui("#btnBuscarSuministro" + sufijo, true);
    $("#mensaje" + sufijo).html("");
    iniciarISSU_Sis(sufijo);
    gotoHead();
    console.log("inicio");
    $("#txtLugarSol" + sufijo).html("SOLICITUD SE REGISTRAR&Aacute; EN " + $("#txtHDescProvinciaSolicitud" + sufijo).val() + " - " + $("#txtHDescDistritoSolicitud" + sufijo).val());
    $("#txtUsarProvDistrSuministro" + sufijo).val("false");
}


function cargaZVDefaultSoliISSU_Sis(sufijo) {
    cargaDataAutoCompConTipo(getListaZonasISSU_Sis(), "#txtNumZonaSoli" + sufijo, "#txtDescZonaSoli" + sufijo, "#txtTipoZonaSoli" + sufijo, "#txtNumViaSoli" + sufijo, 2, null, function() {
        obtenerZonas($("#txtIdProvinciaSoli" + sufijo).val(), $("#txtIdDistritoSoli" + sufijo).val(), "#txtNumZonaSoli" + sufijo, "#txtTipoZonaSoli" + sufijo, "#txtDescZonaSoli" + sufijo, "#txtNumViaSoli" + sufijo, false);
    });
    cargaDataAutoCompConTipo(getListaViasISSU_Sis(), "#txtNumViaSoli" + sufijo, "#txtDescViaSoli" + sufijo, "#txtTipoViaSoli" + sufijo, "#txtMznSoli" + sufijo, 2, null, function() {
        obtenerVias($("#txtIdProvinciaSoli" + sufijo).val(), $("#txtIdDistritoSoli" + sufijo).val(), "#txtNumViaSoli" + sufijo, "#txtTipoViaSoli" + sufijo, "#txtDescViaSoli" + sufijo, "#txtMznSoli" + sufijo, false);
    });
}


function cargaZVDefaultReprISSU_Sis(sufijo) {
    cargaDataAutoCompConTipo(getListaZonasISSU_Sis(), "#txtNumZonaRepr" + sufijo, "#txtDescZonaRepr" + sufijo, "#txtTipoZonaRepr" + sufijo, "#txtNumViaRepr" + sufijo, 2, null, function() {
        obtenerZonas($("#txtIdProvinciaRepr" + sufijo).val(), $("#txtIdDistritoRepr" + sufijo).val(), "#txtNumZonaRepr" + sufijo, "#txtTipoZonaRepr" + sufijo, "#txtDescZonaRepr" + sufijo, "#txtNumViaRepr" + sufijo, false);
    });
    cargaDataAutoCompConTipo(getListaViasISSU_Sis(), "#txtNumViaRepr" + sufijo, "#txtDescViaRepr" + sufijo, "#txtTipoViaRepr" + sufijo, "#txtMznRepr" + sufijo, 2, null, function() {
        obtenerVias($("#txtIdProvinciaRepr" + sufijo).val(), $("#txtIdDistritoRepr" + sufijo).val(), "#txtNumViaRepr" + sufijo, "#txtTipoViaRepr" + sufijo, "#txtDescViaRepr" + sufijo, "#txtMznRepr" + sufijo, false);
    });
}

function getListaZonasISSU_Sis() {
    return "";
}

function getListaViasISSU_Sis() {
    return "";
}

function obtenerZonasViasISSU_Sis(t_idProvincia, t_idDistrito, funcionLLenado, sufijo) {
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
                    getListaZonasISSU_Sis = function() {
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
                                    getListaViasISSU_Sis = function() {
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

function evaluarPaginaISSU_Sis(sufijo) {
    var evaluacion = getEvaluacionSuministroISSG_Sis(sufijo);
    if (evaluacion !== null) {
        return ejecutarEvaluacionISSG_Sis(evaluacion, sufijo);
    }
    if (eval($("#txtHIsSinCosto" + sufijo).val()) === false) {
        evaluacion = getEvaluacionServiciosISSU_Sis(sufijo);
        if (evaluacion !== null) {
            return ejecutarEvaluacionISSG_Sis(evaluacion, sufijo);
        }
    }
    evaluacion = getEvaluacionSolicitanteISSG_Sis(sufijo, TAB_ISSU_Sis);
    if (evaluacion !== null) {
        return ejecutarEvaluacionISSG_Sis(evaluacion, sufijo);
    }
    evaluacion = getEvaluacionRepresentanteISSG_Sis(sufijo, TAB_ISSU_Sis);
    if (evaluacion !== null) {
        return ejecutarEvaluacionISSG_Sis(evaluacion, sufijo);
    }
    evaluacion = getEvaluacionComplementariosISSG_Sis(sufijo, TAB_ISSU_Sis);
    if (evaluacion !== null) {
        return ejecutarEvaluacionISSG_Sis(evaluacion, sufijo);
    }
    evaluacion = getEvaluacionBenefeciarioConexionMasivaISSG_Sis(sufijo, TAB_ISSU_Sis);
    if(evaluacion !== null){
        return ejecutarEvaluacionISSG_Sis(evaluacion, sufijo);
    }
    return "";
}

function getEvaluacionServiciosISSU_Sis(sufijo) {
    var evaluacion = {};
    if ($("#txtImporte" + sufijo).val().length === 0) {
        evaluacion.tab = TAB_ISSU_Sis.SERVICIOS;
        evaluacion.input = "#txtImporte" + sufijo;
        evaluacion.mensaje = "INGRESE EL COSTO DEL SERVICIO";
        return evaluacion;
    }

    if ($("#txtImporte" + sufijo).val() !== $("#txtHCosto" + sufijo).val()) {
        evaluacion.tab = TAB_ISSU_Sis.SERVICIOS;
        evaluacion.input = "#txtImporte" + sufijo;
        evaluacion.mensaje = "INGRESE EL COSTO DEL SERVICIO NUEVAMENTE";
        return evaluacion;
    }
    return null;
}

function getDataFromServiciosISSU_Sis(sufijo) {
    var costo = (eval($("#txtHIsSinCosto" + sufijo).val()) === true) ? 0 : $("#txtHCosto" + sufijo).val();
    var list = [{
            numServicio: $("#txtHIdServicio" + sufijo).val(),
            cantidad: 1,
            costo: costo
        }];
    return list;
}

function guardarSolicitudServicioISSU_Sis(sufijo) {
    var arrayServicios = getDataFromServiciosISSU_Sis(sufijo);
    var data = getDataToSendISSG_Sis(sufijo, arrayServicios);

    var exito = false;
    var url = "registrarSolicitudServicioConCosto.htm";
    if (eval($("#txtHIsSinCosto" + sufijo).val()) === true) {
        url = "registrarSolicitudServicioSinCosto.htm";
        console.log("REGISTRANDO SOLICTUD SIN COSTO");
    }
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
                    var dataJSON = JSON.parse(data);
                    adcoui("#btnImpRcb" + sufijo, dataJSON.generaRecibo);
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

function crearDialogosISSU_Sis(sufijo) {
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
                reiniciarFormISSU_Sis(sufijo);
            },
            null, '\u00BFDESEA REALIZAR UNA NUEVA SOLICITUD DE SERVICIO?');

    crearDialogMensajeConfirmacion("#dialog-Guardar" + sufijo, null,
            function() {
                guardarSolicitudServicioISSU_Sis(sufijo);
            },
            null, '\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO CON COSTO ?');

    crearDialogMensajeConfirmacion("#dialog-Cancelar" + sufijo, null,
            function() {
                cargaDinamicoComercial($("#idFlujo" + sufijo).val(), "atras", "#ingresarSolicitudServicioUnico" + sufijo);
            },
            null, '\u00BFDESEA SELECCIONAR UNA NUEVA LOCALIDAD DE ATENCI&Oacute;N ?');
}

function crearTabsISSU_Sis(sufijo) {
    $("#tabs" + sufijo).crearTabs({
        selects: [{
                index: TAB_ISSU_Sis.SERVICIOS,
                input: "#txtObservacion" + sufijo,
                event: function() {
                    $("#txtObservacion" + sufijo).focus();
                }
            }, {
                index: TAB_ISSU_Sis.SOLICITANTE,
                input: "#txtIdTipoDocSoli" + sufijo,
                event: function() {
                    $("#txtIdTipoDocSoli" + sufijo).focus();
                }
            }, {
                index: TAB_ISSU_Sis.REPRESENTANTE,
                input: "#txtIdTipoDocRepr" + sufijo,
                event: function() {
                    $("#txtIdTipoDocRepr" + sufijo).focus();
                }
            }
        ]
    });
}

function crearComponentesSolicitantesISSU_Sis(sufijo) {
    cargaDatosClienteSoliISSG_Sis(sufijo);
    cargaDatosClienteReprISSG_Sis(sufijo);
}

function asignarSaltosISSU_Sis(sufijo) {
    saltoSiguiente("#txtNumInscripcion" + sufijo, "#btnBuscarSuministro" + sufijo, 'num');
    saltoSiguiente("#txtObservacion" + sufijo, "#txtImporte" + sufijo, 'car');
    saltoSiguienteSoliISSG_Sis(sufijo);
    saltoSiguienteReprISSG_Sis(sufijo);
}

function eventTxtImporteISSU_Sis(sufijo) {
    saltoSiguiente("#txtImporte" + sufijo, "#txtObservacion" + sufijo, 'num', 2, function() {
        var importe = $("#txtImporte" + sufijo).val();
        if (importe.length === 0) {
            setMensaje("#mensaje" + sufijo, "INGRESE EL COSTO DEL SERVICIO", 2);
            $("#txtRedondeo" + sufijo).val("0.00");
            $("#txtTotal" + sufijo).val("0.00");
            $("#txtIGV" + sufijo).val("0.00");
            return;
        }
        actualizarMontosISSG_Sis(sufijo);
    });
}

function solicitaRecuperoUsuariosDirectoISSU_Sis(sufijo){
    return ($("#txtHIdServicio"+sufijo).val().toString() === SERVICIOS.RECUPERO_USUARIOS_NOTIFICADOS.toString() || $("#txtHIdServicio"+sufijo).val().toString() === SERVICIOS.INCORPORACION_CONEXION_MASIVA);
}

function solicitanteEsBeneficiarioDeConexionMasivaISSU_Sis(sufijo){
    var continuar = solicitaRecuperoUsuariosDirectoISSU_Sis(sufijo);
    if(continuar){
        verificarEsBeneficiarioDeConexionMasivaISSG_Sis(sufijo);
    }
}