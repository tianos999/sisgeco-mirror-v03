var clienteEncontrado = false;
function buscarSuministroISSG_Sis(sufijo, funcionExito) {
    var exito = false;
    ajaxGeneral("obtenerDatosSuministro.htm", {
        numInscripcion: $("#txtNumInscripcion" + sufijo).val()
    },
    function() {
        adcoui("#btnAceptar" + sufijo, false);
        adcoui("#btnBuscarSuministro" + sufijo, false);
        adcoui("#btnSalir" + sufijo, false);
        setMensaje("#mensaje" + sufijo, "BUSCANDO SUMINISTRO...", 1);
    },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(mensaje, datar) {
                            var data = JSON.parse(datar);
                            funcionExito(data, sufijo);
                            exito = true;
                            setMensaje("#mensaje" + sufijo, mensaje, 0);
                            solicitanteEsBeneficiarioDeConexionMasivaISSU_Sis(sufijo);
                        },
                        function(mensaje) {
                            setMensaje("#mensaje" + sufijo, mensaje, 0);
                            $("#txtNumInscripcion" + sufijo).focus();
                        },
                        function(mensaje) {
                            setMensaje("#mensaje" + sufijo, mensaje, 0);
                            $("#txtNumInscripcion" + sufijo).focus();
                        });
            },
            function(a, b, errorThrow) {
                setMensaje("#mensaje" + sufijo, errorThrow, 0);
            },
            function() {
                adco("#txtNumInscripcion" + sufijo, !exito);
                adcoui("#btnBuscarSuministro" + sufijo, !exito);
                adcoui("#btnAceptar" + sufijo, true);
                adcoui("#btnSalir" + sufijo, true);
            }
    );
}

function actualizarMontosISSG_Sis(sufijo) {
    var importe = Number(0);
    var igvH = $("#txtHIGV" + sufijo).val();
    var imp = $("#txtImporte" + sufijo).val();
    var red = "#txtRedondeo" + sufijo;
    var tot = "#txtTotal" + sufijo;
    var igv = "#txtIGV" + sufijo;

    $("#txtHCosto" + sufijo).val(imp);
    igvH = Number(igvH);
    importe = Number(redondea(imp, 2));
    var montos = getMontosCalculados(importe, igvH);

    $(igv).val(montos.igvR);
    $(red).val(montos.redondeo);
    $(tot).val(montos.total);
    $("#txtImporteCatRecu" + sufijo).val(imp);
}

function checkCambiaTieneRepresentanteISSG_Sis(sufijo, tabs) {
    if ($("#chkTipoSoli" + sufijo).is(":checked")) {
        dhTabs("#tabs" + sufijo, []);
    }
    else {
        dhTabs("#tabs" + sufijo, [tabs.REPRESENTANTE]);
    }
}

function getCompSoliISSG_Sis(sufijo) {
    var compSoli = [];
    compSoli.push({
        id: "#txtDocSoli" + sufijo,
        descripcion: "NUM_DOC"
    });

    if ($("#txtIdTipoDocSoli" + sufijo).val() !== TIPO_DOCUMENTO.RUC) {
        compSoli.push({
            id: "#txtNombresSoli" + sufijo,
            descripcion: "NOMBRES"
        }, {
            id: "#txtApePatSoli" + sufijo,
            descripcion: "APELLIDO_PATERNO"
        }, {
            id: "#txtApeMatSoli" + sufijo,
            descripcion: "APELLIDO_MATERNO"
        });
    } else {
        compSoli.push({
            id: "#txtRazSocialSoli" + sufijo,
            descripcion: "RAZON_SOCIAL"
        });
        if ($("#txtEstablecimientoSoli" + sufijo).is(":disabled") !== true)
        {
            compSoli.push({
                id: "#txtEstablecimientoSoli" + sufijo,
                descripcion: "ESTABLECIMIENTO"
            });
        }
    }
    return compSoli;
}

function getCompReprISSG_Sis(sufijo) {
    var compRepr = [
        {
            id: "#txtIdTipoDocRepr" + sufijo,
            descripcion: "TIPO_DOCUMENTO"
        },
        {
            id: "#txtDocRepr" + sufijo,
            descripcion: "NUM_DOC"
        },
        {
            id: "#txtNombresRepr" + sufijo,
            descripcion: "NOMBRES"
        },
        {
            id: "#txtApePatRepr" + sufijo,
            descripcion: "APELLIDO_PATERNO"
        },
        {
            id: "#txtApeMatRepr" + sufijo,
            descripcion: "APELLIDO_MATERNO"
        },
        {
            id: "#txtDirRepr" + sufijo,
            descripcion: "DIRECCI&Oacute;N"
        }];
    return compRepr;
}

function getComplementariosRecuperoISSG_Sis(sufijo) {
    var compRepr = [
        {
            id: "#txtIdMotivoRecupero" + sufijo,
            descripcion: "MOTIVO_RECUPERO"
        },
        {
            id: "#txtIdCategoriaRecu" + sufijo,
            descripcion: "CATEGORIA_RECUPERO"
        },
        {
            id: "#txtVolCatRecu" + sufijo,
            descripcion: "VOLUMEN_RECUPERO"
        },
        {
            id: "#txtImporteCatRecu" + sufijo,
            descripcion: "IMPORTE_RECUPERO"
        },
        {
            id: "#txtCantMesesCatRecu" + sufijo,
            descripcion: "CANTIDAD_MESES"
        }];
    return compRepr;
}

function cargaDatosClienteSoliISSG_Sis(sufijo) {
    cargaDatosCliente(getListaTipoDocISSG_Sis(sufijo), "#txtIdTipoDocSoli" + sufijo, "#txtDescTipoDocSoli" + sufijo, "#txtDocSoli" + sufijo, "#btnBuscarClienteSoli" + sufijo, "#mensaje" + sufijo, ".clDocCliSoli" + sufijo, ".clDatCliSoli" + sufijo,
            function() {
                $("#btnAceptarDirSoli" + sufijo).button("option", "disabled", true);
                $("#txtIdDistritoSoli" + sufijo).autocomplete("destroy");
                $("#txtEstablecimientoSoli" + sufijo).attr("disabled", true);
            },
            function(cliente, tipoDoc) {
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellSoli" + sufijo).val(cliente.celularCliente);
                $("#txtTelFijoSoli" + sufijo).val(cliente.telefonoCliente);
                $("#txtIdProvinciaSoli" + sufijo).val(dir.idProvincia);
                $("#txtDescProvinciaSoli" + sufijo).val(dir.descProvincia);
                $("#txtIdDistritoSoli" + sufijo).val(dir.idDistrito);
                $("#txtDescDistritoSoli" + sufijo).val(dir.descDistrito);
                $("#txtNumZonaSoli" + sufijo).val(dir.numZona);
                $("#txtTipoZonaSoli" + sufijo).val(dir.tipoZona);
                $("#txtDescZonaSoli" + sufijo).val(dir.descZona);
                $("#txtNumViaSoli" + sufijo).val(dir.numVia);
                $("#txtTipoViaSoli" + sufijo).val(dir.tipoVia);
                $("#txtDescViaSoli" + sufijo).val(dir.descVia);
                $("#txtMznSoli" + sufijo).val(dir.manzana);
                $("#txtLoteSoli" + sufijo).val(dir.lote == "0" ? "" : dir.lote);
                $("#txtNumeroSoli" + sufijo).val(dir.numero == "0" ? "" : dir.numero);
                $("#txtRefDirSoli" + sufijo).val(dir.referencia);
                $("#txtDirSoli" + sufijo).val(dir.direccionCompleta);
                if (tipoDoc === TIPO_DOCUMENTO.RUC) {
                    $("#txtRazSocialSoli" + sufijo).val(cliente.nombreCliente);
                    $("#txtEstablecimientoSoli" + sufijo).removeAttr("disabled");
                    $("#txtEstablecimientoSoli" + sufijo).removeAttr("readonly");
                    saltoSiguiente("#txtEstablecimientoSoli" + sufijo, "#chkUInidadInmoliariaSoli" + sufijo);
                    $("#txtEstablecimientoSoli" + sufijo).focus();
                }
                else {
                    $("#txtNombresSoli" + sufijo).val(cliente.nombreCliente);
                    $("#txtApePatSoli" + sufijo).val(cliente.apellidoPaterno);
                    $("#txtApeMatSoli" + sufijo).val(cliente.apellidoMaterno);
                    $("#chkUInidadInmoliariaSoli" + sufijo).focus();
                }
                solicitanteEsBeneficiarioDeConexionMasivaISSU_Sis(sufijo);
                clienteEncontrado = true;
            },
            function(tipoDoc) {
                $("#btnAceptarDirSoli" + sufijo).button("option", "disabled", false);
                var estado = tipoDoc === TIPO_DOCUMENTO.RUC;
                $("#txtNombresSoli" + sufijo).attr("disabled", estado);
                $("#txtApePatSoli" + sufijo).attr("disabled", estado);
                $("#txtApeMatSoli" + sufijo).attr("disabled", estado);
                $("#txtRazSocialSoli" + sufijo).attr("disabled", !estado);
                $("#txtEstablecimientoSoli" + sufijo).attr("disabled", true);
                if (estado) {
                    saltoSiguiente("#txtEstablecimientoSoli" + sufijo, "#txtTelCellSoli" + sufijo);
                    $("#txtRazSocialSoli" + sufijo).focus();
                }
                else {
                    $("#txtNombresSoli" + sufijo).focus();
                }
                solicitanteEsBeneficiarioDeConexionMasivaISSU_Sis(sufijo);
                clienteEncontrado = false;
            }, ".trPersonaSoli" + sufijo, ".trInstitucionSoli" + sufijo);
}

function cargaDatosClienteReprISSG_Sis(sufijo) {
    var arrListaTipoDocRepr = getListaTipoDocISSG_Sis();
    arrListaTipoDocRepr.splice(1, 1);

    cargaDatosCliente(arrListaTipoDocRepr, "#txtIdTipoDocRepr" + sufijo, "#txtDescTipoDocRepr" + sufijo, "#txtDocRepr" + sufijo, "#btnBuscarClienteRepr" + sufijo, "#mensaje" + sufijo, ".clDocCliRepr" + sufijo, ".clDatCliRepr" + sufijo,
            function() {
                $("#btnAceptarDirRepr" + sufijo).button("option", "disabled", true);
                estilizaBoton("#btnAceptarDirRepr" + sufijo, BTN.ACEPTAR);
                $("#txtIdDistritoRepr" + sufijo).autocomplete("destroy");
            },
            function(cliente, tipoDoc) {
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellRepr" + sufijo).val(cliente.celularCliente);
                $("#txtTelFijoRepr" + sufijo).val(cliente.telefonoCliente);
                $("#txtIdProvinciaRepr" + sufijo).val(dir.idProvincia);
                $("#txtDescProvinciaRepr" + sufijo).val(dir.descProvincia);
                $("#txtIdDistritoRepr" + sufijo).val(dir.idDistrito);
                $("#txtDescDistritoRepr" + sufijo).val(dir.descDistrito);
                $("#txtNumZonaRepr" + sufijo).val(dir.numZona);
                $("#txtTipoZonaRepr" + sufijo).val(dir.tipoZona);
                $("#txtDescZonaRepr" + sufijo).val(dir.descZona);
                $("#txtNumViaRepr" + sufijo).val(dir.numVia);
                $("#txtTipoViaRepr" + sufijo).val(dir.tipoVia);
                $("#txtDescViaRepr" + sufijo).val(dir.descVia);
                $("#txtMznRepr" + sufijo).val(dir.manzana);
                $("#txtLoteRepr" + sufijo).val(dir.lote == "0" ? "" : dir.lote);
                $("#txtNumeroRepr" + sufijo).val(dir.numero == "0" ? "" : dir.numero);
                $("#txtRefDirRepr" + sufijo).val(dir.referencia);
                $("#txtDirRepr" + sufijo).val(dir.direccionCompleta);
                if (tipoDoc === TIPO_DOCUMENTO.RUC) {
                    $("#txtRazSocialRepr" + sufijo).val(cliente.nombreCliente);
                }
                else {
                    $("#txtNombresRepr" + sufijo).val(cliente.nombreCliente);
                    $("#txtApePatRepr" + sufijo).val(cliente.apellidoPaterno);
                    $("#txtApeMatRepr" + sufijo).val(cliente.apellidoMaterno);
                }
            },
            function(tipoDoc) {
                $("#btnAceptarDirRepr" + sufijo).button("option", "disabled", false);
                var estado = tipoDoc === TIPO_DOCUMENTO.RUC;
                $("#txtNombresRepr" + sufijo).attr("disabled", false);
                $("#txtApePatRepr" + sufijo).attr("disabled", false);
                $("#txtApeMatRepr" + sufijo).attr("disabled", false);
                $("#txtNombresRepr" + sufijo).focus();
            }
    );
}

function eventBtnImpRcbISSG_Sis(sufijo) {
    $("#btnImpRcb" + sufijo).click(function() {
        var numSolicitud = $("#txtNumSol" + sufijo).val();
        if (numSolicitud.length === 0) {
            setMensaje("#mensaje" + sufijo, "NO HAY RECIBO POR IMPRIMIR", MSG.INFO2);
            return;
        }
        setMensaje("#mensaje" + sufijo, "", MSG.INFO2);
        $.download('GenerarRep_Mac_Recibo_Solitud.htm', 'filename=reporte&format=pdf&nro_solicitud=' + numSolicitud, "btnImpRcb" + sufijo, "mensaje" + sufijo, "GENERANDO RECIBO", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");

    });
}

function eventBtnBuscarSuministroISSG_Sis(sufijo) {
    $("#btnBuscarSuministro" + sufijo).click(function() {
        $("#txtNumInscripcion" + sufijo).val($.trim($("#txtNumInscripcion" + sufijo).val()));
        if ($("#txtNumInscripcion" + sufijo).val().length === 0 || !isNumeric($("#txtNumInscripcion" + sufijo).val())) {
            $("#txtNumInscripcion" + sufijo).focus();
            setMensaje("#mensaje" + sufijo, "SOLO N&Uacute;MEROS EN EL CAMPO SUMINISTRO", 3);
            return;
        }
        $("#dialog-BuscarSuministro" + sufijo).dialog("open");
    });
}

function eventChkTipoSoliISSG_Sis(sufijo, tabs) {
    $("#chkTipoSoli" + sufijo).change(function() {
        checkCambiaTieneRepresentanteISSG_Sis(sufijo, tabs);
    });
}

function eventBtnAceptarDirSoliISSG_Sis(sufijo) {
    $("#btnAceptarDirSoli" + sufijo).click(function() {
        var comp = [{
                id: "#txtNumZonaSoli" + sufijo,
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaSoli" + sufijo,
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length !== 0) {
            $("#mensaje" + sufijo).html("<span class='lbFracaso'>CAMPOS FALTANTES EN SOLICITANTE: " + mensaje + "</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaSoli" + sufijo).val(), $("#txtDescZonaSoli" + sufijo).val(), $("#txtTipoViaSoli" + sufijo).val(),
                    $("#txtDescViaSoli" + sufijo).val(), $("#txtMznSoli" + sufijo).val(), $("#txtLoteSoli" + sufijo).val(), $("#txtNumeroSoli" + sufijo).val());
            if (rptaDir.error !== null) {
                $("#mensaje" + sufijo).html("<span class='lbFracaso'>EN SOLICITANTE,  " + rptaDir.error + "</span>");
                $("#txtDirSoli" + sufijo).val("");
                gotoHead();
            }
            else {
                if (rptaDir.dir !== null) {
                    $("#mensaje" + sufijo).html("");
                    $("#txtDirSoli" + sufijo).val(rptaDir.dir);
                }
            }
        }
    });
}

function eventBtnAceptarDirReprISSG_Sis(sufijo) {
    $("#btnAceptarDirRepr" + sufijo).click(function() {
        var comp = [{
                id: "#txtNumZonaRepr" + sufijo,
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaRepr" + sufijo,
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length !== 0) {
            $("#mensaje" + sufijo).html("<span class='lbFracaso'>CAMPOS FALTANTES EN REPRESENTANTE: " + mensaje + "</span>");
        }
        else {
            var rptaDir = evaluaDireccion($("#txtTipoZonaRepr" + sufijo).val(), $("#txtDescZonaRepr" + sufijo).val(), $("#txtTipoViaRepr" + sufijo).val(),
                    $("#txtDescViaRepr" + sufijo).val(), $("#txtMznRepr" + sufijo).val(), $("#txtLoteRepr" + sufijo).val(), $("#txtNumeroRepr" + sufijo).val());
            if (rptaDir.error !== null) {
                $("#mensaje" + sufijo).html("<span class='lbFracaso'>REPRESENTANTE:  " + rptaDir.error + "</span>");
                $("#txtDirRepr" + sufijo).val("");
            } else {
                if (rptaDir.dir !== null) {
                    $("#mensaje" + sufijo).html("");
                    $("#txtDirRepr" + sufijo).val(rptaDir.dir);
                }
            }
        }
    });
}

function eventBtnAceptarISSG_Sis(sufijo, funcion) {
    $("#btnAceptar" + sufijo).click(function() {
        funcion(sufijo);
    });
}

function eventBtnNuevoISSG_Sis(sufijo) {
    $("#btnNuevo" + sufijo).click(function() {
        $("#dialog-Nuevo" + sufijo).dialog('open');
    });
}

function eventBtnSalirISSG_Sis(sufijo) {
    $("#btnSalir" + sufijo).click(function() {
        $("#dialog-Cancelar" + sufijo).dialog('open');
    });
}

function eventBtnImpSolISSG_Sis(sufijo) {
    $("#btnImpSol" + sufijo).click(function() {
        var numSolicitud = $("#txtNumSol" + sufijo).val();
        if (numSolicitud.length === 0) {
            $("#msj" + sufijo).html("<span class='lbinfo2'> NO HAY SOLICITUD DE SERVICIO POR IMPRIMIR</span>");
            return;
        }
        var tipo = 2;
        var nombreBoton = "btnImpSol" + sufijo;
        var mensajeLabel = "msj" + sufijo;
        $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm','filename=SolicitudServicio&tipo='+tipo+'&format=pdf&duplicado=false&nro_solicitud=' + numSolicitud,nombreBoton,mensajeLabel, "GENERANDO SOLICITUD","SOLICITUD GENERADA CORRECTAMENTE","OCURRIO UN ERROR EL GENERAR RECIBO");
//        $.downloadReporte("solicitudAccesoServicios.htm", {
//            numSolicitud: numSolicitud,
//            tipo: 2,
//            duplicado: false
//        });
    });

}

function eventCambiosACSoliISSG_Sis(sufijo) {
    verificarCambiosAC("#txtIdProvinciaSoli" + sufijo, ["#txtDescProvinciaSoli" + sufijo, "#txtIdDistritoSoli" + sufijo, "#txtDescDistritoSoli" + sufijo, ".clPDDepSoli" + sufijo, "#txtDirSoli" + sufijo], null);
    verificarCambiosAC("#txtIdDistritoSoli" + sufijo, ["#txtDescDistritoSoli" + sufijo, ".clPDDepSoli" + sufijo, "#txtDirSoli" + sufijo], null);
    verificarCambiosAC("#txtNumZonaSoli" + sufijo, ["#txtTipoZonaSoli" + sufijo, "#txtDescZonaSoli" + sufijo, "#txtDirSoli" + sufijo], null);
    verificarCambiosAC("#txtNumViaSoli" + sufijo, ["#txtTipoViaSoli" + sufijo, "#txtDescViaSoli" + sufijo, "#txtDirSoli" + sufijo], null);
    verificarCambiosAC("#txtMznSoli" + sufijo, ["#txtDirSoli" + sufijo], null);
    verificarCambiosAC("#txtLoteSoli" + sufijo, ["#txtDirSoli" + sufijo], null);
    verificarCambiosAC("#txtNumeroSoli" + sufijo, ["#txtDirSoli" + sufijo], null);
    depCompDir("#txtDirSoli" + sufijo, [".clDirSoli" + sufijo]);
}

function eventCambiosACReprISSG_Sis(sufijo) {
    verificarCambiosAC("#txtIdProvinciaRepr" + sufijo, ["#txtDescProvinciaRepr" + sufijo, "#txtIdDistritoRepr" + sufijo, "#txtDescDistritoRepr" + sufijo, ".clPDDepRepr" + sufijo, "#txtDirRepr" + sufijo]);
    verificarCambiosAC("#txtIdDistritoRepr" + sufijo, ["#txtDescDistritoRepr" + sufijo, ".clPDDepRepr" + sufijo, "#txtDirRepr" + sufijo]);
    verificarCambiosAC("#txtNumZonaRepr" + sufijo, ["#txtTipoZonaRepr" + sufijo, "#txtDescZonaRepr" + sufijo, "#txtDirRepr" + sufijo]);
    verificarCambiosAC("#txtNumViaRepr" + sufijo, ["#txtTipoViaRepr" + sufijo, "#txtDescViaRepr" + sufijo, "#txtDirRepr" + sufijo]);
    verificarCambiosAC("#txtMznRepr" + sufijo, ["#txtDirRepr" + sufijo]);
    verificarCambiosAC("#txtLoteRepr" + sufijo, ["#txtDirRepr" + sufijo]);
    verificarCambiosAC("#txtNumeroRepr" + sufijo, ["#txtDirRepr" + sufijo]);
    depCompDir("#txtDirRepr" + sufijo, [".clDirRepr" + sufijo]);
}

function eventEscogeSuministroISSG_Sis(sufijo) {
    buscaEscogeSuministro({
        input: "#txtNumInscripcion" + sufijo,
        btn: "#btnBuscarSuministro" + sufijo
    });
}

function crearBotonesISSG_Sis(sufijo) {
    $("#btnNuevo" + sufijo).button();
    $("#btnAceptar" + sufijo).button();
    $("#btnImpSol" + sufijo).button();
    $("#btnSalir" + sufijo).button();
    $("#btnImpRcb" + sufijo).button();
    $("#btnBuscarSuministro" + sufijo).button();
    $("#btnBuscarClienteSoli" + sufijo).button();
    $("#btnBuscarClienteRepr" + sufijo).button();
    $("#btnAceptarDirSoli" + sufijo).button();
    $("#btnAceptarDirRepr" + sufijo).button();
}

function estilizarBotonesISSG_Sis(sufijo) {
    estilizaBoton("#btnNuevo" + sufijo, BTN.NUEVO);
    estilizaBoton("#btnAceptar" + sufijo, BTN.GUARDAR);
    estilizaBoton("#btnImpSol" + sufijo, BTN.IMPRIMIR);
    estilizaBoton("#btnImpRcb" + sufijo, BTN.IMPRIMIR);
    estilizaBoton("#btnSalir" + sufijo, BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnBuscarSuministro" + sufijo, BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteSoli" + sufijo, BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteRepr" + sufijo, BTN.BUSCAR);
    estilizaBoton("#btnAceptarDirSoli" + sufijo, BTN.ACEPTAR);
    estilizaBoton("#btnAceptarDirRepr" + sufijo, BTN.ACEPTAR);
}

function limitarCajasTextoISSG_Sis(sufijo) {
    limitarCajaTexto("#txtObservacion" + sufijo, 400);
    limitarCajaTexto("#txtRefDirSoli" + sufijo, 100);
    limitarCajaTexto("#txtRefDirRepr" + sufijo, 100);
}

function saltoSiguienteSoliISSG_Sis(sufijo) {
    saltoSiguiente("#txtNombresSoli" + sufijo, "#txtApePatSoli" + sufijo, 'car');
    saltoSiguiente("#txtApePatSoli" + sufijo, "#txtApeMatSoli" + sufijo, 'car');
    saltoSiguiente("#txtApeMatSoli" + sufijo, "#txtTelCellSoli" + sufijo, 'car');
    saltoSiguiente("#txtRazSocialSoli" + sufijo, "#txtTelCellSoli" + sufijo, 'car');
    saltoSiguiente("#txtTelCellSoli" + sufijo, "#txtTelFijoSoli" + sufijo, 'car');
    saltoSiguiente("#txtTelFijoSoli" + sufijo, "#txtEmailSol" + sufijo, 'car');
    saltoSiguiente("#txtEmailSol" + sufijo, "#txtIdProvinciaSoli" + sufijo, null, null, function() {
        if (isNotVacio($("#txtEmailSol" + sufijo).val())) {
            if (!valida_email($("#txtEmailSol" + sufijo).val())) {
                $("#lblMsjeEmailSol" + sufijo).html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailSol" + sufijo).focus();
                return;
            } else {
                $("#lblMsjeEmailSol" + sufijo).html("");
            }
        }
    });
    saltoSiguiente("#txtMznSoli" + sufijo, "#txtLoteSoli" + sufijo, 'car');
    saltoSiguiente("#txtLoteSoli" + sufijo, "#txtNumeroSoli" + sufijo, 'car', null, function() {
        var texto = $("#txtLoteSoli" + sufijo).val();
        if (texto.length === 1) {
            if (!isNaN(texto)) {
                if (texto > 0)
                    $("#txtLoteSoli" + sufijo).val('0' + texto);
                else
                    $("#txtLoteSoli" + sufijo).val('');
            }
        }
    });

    saltoSiguiente("#txtNumeroSoli" + sufijo, "#txtRefDirSoli" + sufijo);
    saltoSiguiente("#txtRefDirSoli" + sufijo, "#btnAceptarDirSoli" + sufijo, 'car');
}

function saltoSiguienteReprISSG_Sis(sufijo) {
    saltoSiguiente("#txtNombresRepr" + sufijo, "#txtApePatRepr" + sufijo, 'car');
    saltoSiguiente("#txtApePatRepr" + sufijo, "#txtApeMatRepr" + sufijo, 'car');
    saltoSiguiente("#txtApeMatRepr" + sufijo, "#txtTelCellRepr" + sufijo, 'car');
    saltoSiguiente("#txtTelCellRepr" + sufijo, "#txtTelFijoRepr" + sufijo, 'car');
    saltoSiguiente("#txtTelFijoRepr" + sufijo, "#txtEmailRepr" + sufijo, 'car');
    saltoSiguiente("#txtEmailRepr" + sufijo, "#txtIdProvinciaRepr" + sufijo, 'car', null, function() {
        if (isNotVacio($("#txtEmailRepr" + sufijo).val())) {
            if (!valida_email($("#txtEmailRepr" + sufijo).val())) {
                $("#lblMsjeEmailRepr" + sufijo).html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailRepr" + sufijo).focus();
                return;
            } else {
                $("#lblMsjeEmailRepr" + sufijo).html("");
            }
        }
    });
    saltoSiguiente("#txtLoteRepr" + sufijo, "#txtNumeroRepr" + sufijo, 'car');
    saltoSiguiente("#txtNumeroRepr" + sufijo, "#txtRefDirRepr" + sufijo);
    saltoSiguiente("#txtRefDirRepr" + sufijo, "#btnAceptarDirRepr" + sufijo, 'car');
}

function getDataFromPredISSG_Sis(sufijo) {
    var objDatComp = getDataFromSoliISSG_Sis(sufijo);
    objDatComp.nombre = "";
    objDatComp.establecimiento = "";
    objDatComp.apeMat = "";
    objDatComp.apePat = "";
    objDatComp.tipoComp = "3";
    return objDatComp;
}

function getDataRecuperoISSG_Sis(sufijo) {
    var recupero = {};
    recupero.idCategoria = $("#txtIdCategoriaRecu" + sufijo).val();
    recupero.importe = Number($("#txtImporteCatRecu" + sufijo).val()).toString();
    recupero.volumen = Number($("#txtVolCatRecu" + sufijo).val()).toString();
    recupero.cantidadMeses = Number($("#txtCantMesesCatRecu" + sufijo).val()).toString();
    recupero.idMotivoRecuperoT = $("#txtIdMotivoRecupero" + sufijo).val();
    recupero.idModalidadPagoT = getModalidadPagoRecuperoISSG_Sis(sufijo);
    return recupero;
}

function getModalidadPagoRecuperoISSG_Sis(sufijo) {
    if (valch("#rdoGenCola" + sufijo) === false && valch("#rdoCargNvaFact" + sufijo) === false) {
        return MODALIDAD_PAGO_RECUPERO.DEFAULT;
    }
    if (valch("#rdoGenCola" + sufijo) === true) {
        return MODALIDAD_PAGO_RECUPERO.GENER_COLAT;
    }
    if (valch("#rdoCargNvaFact" + sufijo) === true) {
        return MODALIDAD_PAGO_RECUPERO.CARGO_PROX_FACT;
    }
}



function getDataFromSoliISSG_Sis(sufijo) {
    var objDatComp = {};
    if ($("#txtIdTipoDocSoli" + sufijo).val() === TIPO_DOCUMENTO.RUC) {
        objDatComp.nombre = $("#txtRazSocialSoli" + sufijo).val();
        objDatComp.establecimiento = $("#txtEstablecimientoSoli" + sufijo).val();
        objDatComp.apeMat = "";
        objDatComp.apePat = "";
    } else {
        objDatComp.nombre = $("#txtNombresSoli" + sufijo).val();
        objDatComp.apeMat = $("#txtApeMatSoli" + sufijo).val();
        objDatComp.apePat = $("#txtApePatSoli" + sufijo).val();
        objDatComp.establecimiento = "";
    }
    objDatComp.apeMat = $("#txtApeMatSoli" + sufijo).val();
    objDatComp.apePat = $("#txtApePatSoli" + sufijo).val();
    objDatComp.codigo = $("#txtDocSoli" + sufijo).val();
    objDatComp.dir = $("#txtDirSoli" + sufijo).val();
    objDatComp.dist = $("#txtIdDistritoSoli" + sufijo).val();
    objDatComp.prov = $("#txtIdProvinciaSoli" + sufijo).val();
    objDatComp.tipoComp = "1";
    objDatComp.tipoDoc = $("#txtIdTipoDocSoli" + sufijo).val();
    objDatComp.lote = $("#txtLoteSoli" + sufijo).val();
    objDatComp.mzn = $("#txtMznSoli" + sufijo).val();
    objDatComp.numMun = $("#txtNumeroSoli" + sufijo).val();
    objDatComp.numVia = $("#txtNumViaSoli" + sufijo).val();
    objDatComp.numZona = $("#txtNumZonaSoli" + sufijo).val();
    objDatComp.telcel = $("#txtTelCellSoli" + sufijo).val();
    objDatComp.telfijo = $("#txtTelFijoSoli" + sufijo).val();
    objDatComp.email = $("#txtEmailSol" + sufijo).val();
    objDatComp.ref = $("#txtRefDirSoli" + sufijo).val();
    return objDatComp;
}

function getDataFromReprISSG_Sis(sufijo) {
    var objDatComp = {};
    objDatComp.apeMat = $("#txtApeMatRepr" + sufijo).val();
    objDatComp.apePat = $("#txtApePatRepr" + sufijo).val();
    objDatComp.codigo = $("#txtDocRepr" + sufijo).val();
    objDatComp.dir = $("#txtDirRepr" + sufijo).val();
    objDatComp.dist = $("#txtIdDistritoRepr" + sufijo).val();
    objDatComp.prov = $("#txtIdProvinciaRepr" + sufijo).val();
    objDatComp.tipoComp = "2";
    objDatComp.tipoDoc = $("#txtIdTipoDocRepr" + sufijo).val();
    objDatComp.lote = $("#txtLoteRepr" + sufijo).val();
    objDatComp.mzn = $("#txtMznRepr" + sufijo).val();
    objDatComp.nombre = $("#txtNombresRepr" + sufijo).val();
    objDatComp.numMun = $("#txtNumeroRepr" + sufijo).val();
    objDatComp.numVia = $("#txtNumViaRepr" + sufijo).val();
    objDatComp.numZona = $("#txtNumZonaRepr" + sufijo).val();
    objDatComp.telcel = $("#txtTelCellRepr" + sufijo).val();
    objDatComp.telfijo = $("#txtTelFijoRepr" + sufijo).val();
    objDatComp.email = $("#txtEmailRepr" + sufijo).val();
    objDatComp.ref = $("#txtRefDirRepr" + sufijo).val();
    return objDatComp;
}


function getIdTipoSolicitanteISSG_Sis(sufijo) {
    var idTipoSolicitanteT;
    if ($("#chkTipoSoli" + sufijo).is(":checked")) {
        idTipoSolicitanteT = TIPO_SOLICITANTE.REPRESENTANTE;
    } else {
        idTipoSolicitanteT = TIPO_SOLICITANTE.TITULAR;
    }
    return idTipoSolicitanteT;
}

function getDataToSendISSG_Sis(sufijo, listaServicios) {
    var dataToSend = {};
    var objDatSoli = getDataFromSoliISSG_Sis(sufijo);
    var objDatRepr = getDataFromReprISSG_Sis(sufijo);
    var objDatPred = getDataFromPredISSG_Sis(sufijo);
    var objDatRecupero = getDataRecuperoISSG_Sis(sufijo);
    var idBase = $("#txtHIdBase" + sufijo).val();
    dataToSend.idProvincia = $("#txtUsarProvDistrSuministro" + sufijo).val() == "true" ? $("#txtIdProvinciaSoli" + sufijo).val() : $("#txtHIdProvinciaSolicitud" + sufijo).val();
    dataToSend.idDistrito = $("#txtUsarProvDistrSuministro" + sufijo).val() == "true" ? $("#txtIdDistritoSoli" + sufijo).val() : $("#txtHIdDistritoSolicitud" + sufijo).val();
    dataToSend.idTipoSolicitanteT = getIdTipoSolicitanteISSG_Sis(sufijo);
    dataToSend.numInscripcion = $("#txtHNumInscripcion" + sufijo).val();
    dataToSend.areaDerivar = $("#txtHIdAreaRes" + sufijo).val();
    if (valch("#chkTipoSoli" + sufijo)) dataToSend.datosComplementariosRepresentante = objDatRepr;    
    dataToSend.documentosCompletos = true;
    dataToSend.datosComplementariosSolicitante = objDatSoli;
    dataToSend.datosComplementariosPredio = objDatPred;
    dataToSend.observacion = $("#txtObservacion" + sufijo).val();
    if (idBase !== undefined) dataToSend.idBase = idBase;    
    dataToSend.listaServicios = listaServicios;
    dataToSend.solicitudRecuperoConsumoIndebido = objDatRecupero;    
    dataToSend.numPredio = $("#txtHIdNumPredio"+sufijo).val();
    dataToSend.idTipoServicioT = $("#txtHIdTipoServicioPC"+sufijo).val();
    return dataToSend;
}

function getEvaluacionSolicitanteISSG_Sis(sufijo, tabs) {
    var evaluacion = {tab: tabs.SOLICITANTE};
    var compSoli = getCompSoliISSG_Sis(sufijo);
    var mensajeSoli = evaluarCamposVacios(compSoli);
    if ($.trim(mensajeSoli).length !== 0) {
        evaluacion.mensaje = "CAMPOS FALTANTES EN SOLICITANTE: " + mensajeSoli;
        return evaluacion;
    }
    if (!($("#txtIdServicio" + sufijo).val() === SERVICIOS.REAPERTURA_SIMPLE_CONEXION_AGUA)) {
        if ($("#txtIdTipoDocSoli" + sufijo).val() === TIPO_DOCUMENTO.RUC && !$("#chkTipoSoli" + sufijo).is(":checked")) {
            evaluacion.mensaje = "SOLICITANTE: EL SOLICITANTE NO ES PERSONA NATURAL, NECESITA INGRESAR EL REPRESENTANTE";
            return evaluacion;
        }
    }
    if (isNotVacio($("#txtEmailSol" + sufijo).val()) && !valida_email($("#txtEmailSol" + sufijo).val())) {
        evaluacion.input = "#txtEmailSol" + sufijo;
        evaluacion.mensaje = "CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
        return evaluacion;
    }

    if ($.trim(evaluarCamposVacios([{
            id: "#txtDirSoli" + sufijo,
            descripcion: "DIRECCI&Oacute;N"
        }])).length !== 0) {
        evaluacion.mensaje = "CAMPOS FALTANTES EN SOLICITANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
        return evaluacion;
    }
    return null;
}

function getEvaluacionRepresentanteISSG_Sis(sufijo, tabs) {
    var evaluacion = {tab: tabs.REPRESENTANTE};
    if (!$("#chkTipoSoli" + sufijo).is(":checked")) {
        return null;
    }

    var compRepr = getCompReprISSG_Sis(sufijo);
    var mensajeRepr = evaluarCamposVacios(compRepr);
    if ($.trim(mensajeRepr).length !== 0) {
        evaluacion.mensaje = "CAMPOS FALTANTES EN REPRESENTANTE: " + mensajeRepr;
        return evaluacion;
    }

    if (isNotVacio($("#txtEmailRepr" + sufijo).val()) && !valida_email($("#txtEmailRepr" + sufijo).val())) {
        evaluacion.input = "#txtEmailRepr" + sufijo;
        evaluacion.mensaje = "CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
        return evaluacion;
    }

    if ($.trim(evaluarCamposVacios([{
            id: "#txtDirRepr" + sufijo,
            descripcion: "DIRECCI&Oacute;N"
        }])).length !== 0) {
        evaluacion.mensaje = "CAMPOS FALTANTES EN REPRESENTANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
        return evaluacion;
    }
    return null;
}

function getEvaluacionSuministroISSG_Sis(sufijo) {
    var evaluacion = {};
    var soloSuministro = eval($("#txtHSoloSuministro" + sufijo).val());
    if (soloSuministro === true && isNumeric($("#txtHNumInscripcion" + sufijo).val()) === false) {
        evaluacion.input = "#txtNumInscripcion"+sufijo;
        evaluacion.mensaje = "INGRESE UN N&Uacute;MERO DE INSCRIPCI&Oacute;N Y PRESIONE EL BOT&Oacute;N BUSCAR";
        return evaluacion;
    }
    return null;
}

function getEvaluacionComplementariosISSG_Sis(sufijo, tabs) {
    var evaluacion = {tab: tabs.COMPLEMENTARIOS};
    var numServicio = $("#txtIdServicio" + sufijo).val();
    if (numServicio === SERVICIOS.RECUPERO_CONSUMO_INDEBIDO_AGUA) {
        var compRepr = getComplementariosRecuperoISSG_Sis(sufijo);
        var mensajeRepr = evaluarCamposVacios(compRepr);
        if ($.trim(mensajeRepr).length !== 0) {
            evaluacion.mensaje = "CAMPOS FALTANTES EN COMPLEMENTARIOS: " + mensajeRepr;
            return evaluacion;
        }
    }
    if (numServicio === SERVICIOS.CONSUMO_AGUA_NO_FACTURADO) {
        var compRepr = getComplementariosRecuperoISSG_Sis(sufijo);
        var mensajeRepr = evaluarCamposVacios(compRepr);
        if ($.trim(mensajeRepr).length !== 0) {
            evaluacion.mensaje = "CAMPOS FALTANTES EN COMPLEMENTARIOS: " + mensajeRepr;
            return evaluacion;
        }

        if (getModalidadPagoRecuperoISSG_Sis(sufijo) === MODALIDAD_PAGO_RECUPERO.DEFAULT) {
            evaluacion.mensaje = "ELEGIR UN MODALIDAD DE PAGO: GENERACI&Oacute;N DE COLATERAL O CARGO EN LA SIGUIENTE FACTURACI&Oacute;N" + mensajeRepr;
            return evaluacion;
        }
    }
    return null;
}

function getEvaluacionBenefeciarioConexionMasivaISSG_Sis(sufijo, tabs) {
    var evaluacion = {tab: tabs.SOLICITANTE};
    if(solicitaRecuperoUsuariosDirectoISSU_Sis(sufijo)){
        if(!isNotVacio($("#txtHIdNumPredio"+sufijo).val())){
            evaluacion.input = "#txtIdTipoDocSoli"+sufijo;
            evaluacion.mensaje = "EL SOLICITANTE INGRESADO NO ES BENEFICIARIO DE NING\xDAN PROYECTO DE CONEXI\xD3N MASIVA EN ESTE DISTRITO";
            return evaluacion;
        }
    }
    return null;
}

function ejecutarEvaluacionISSG_Sis(evaluacion, sufijo) {
    if (evaluacion.tab !== undefined && evaluacion.tab !== null)
        selTab("#tabs" + sufijo, evaluacion.tab);
    if (evaluacion.input !== undefined && evaluacion.input !== null)
        $(evaluacion.input).focus();
    return evaluacion.mensaje;
}

function llenaCamposSoliISSG_Sis(dataTitular, dataPredio, sufijo) {
    $("#txtDocSoli" + sufijo).val(dataTitular.tbClientePK.idCliente);
    asignarValorAC("#txtIdTipoDocSoli" + sufijo, "#txtDescTipoDocSoli" + sufijo, dataTitular.tbClientePK.idTipoDocumentoT);
    if (dataTitular.tbClientePK.idTipoDocumentoT === TIPO_DOCUMENTO.RUC) {
        $("#txtRazSocialSoli" + sufijo).val(dataTitular.nombreCompletoCliente);
        $("#txtEstablecimientoSoli" + sufijo).val(dataTitular.descEstablecimiento);
    }
    else {
        $("#txtNombresSoli" + sufijo).val(dataTitular.nombreCliente);
        $("#txtApePatSoli" + sufijo).val(dataTitular.apellidoPaterno);
        $("#txtApeMatSoli" + sufijo).val(dataTitular.apellidoMaterno);
    }
    
    $("#txtTelCellSoli" + sufijo).val(dataTitular.celularCliente);
    $("#txtTelFijoSoli" + sufijo).val(dataTitular.telefonoCliente);
    $("#txtEmailSol" + sufijo).val(dataTitular.emailCliente);

    $("#txtIdProvinciaSoli" + sufijo).val(dataPredio.idProvincia);
    $("#txtDescProvinciaSoli" + sufijo).val(dataPredio.descProvincia);
    $("#txtIdDistritoSoli" + sufijo).val(dataPredio.idDistrito);
    $("#txtDescDistritoSoli" + sufijo).val(dataPredio.descDistrito);
    $("#txtNumZonaSoli" + sufijo).val(dataPredio.numZona);
    $("#txtTipoZonaSoli" + sufijo).val(dataPredio.tipoZona);
    $("#txtDescZonaSoli" + sufijo).val(dataPredio.descZona);
    $("#txtNumViaSoli" + sufijo).val(dataPredio.numVia);
    $("#txtTipoViaSoli" + sufijo).val(dataPredio.tipoVia);
    $("#txtDescViaSoli" + sufijo).val(dataPredio.descVia);
    $("#txtMznSoli" + sufijo).val(dataPredio.manzana);
    $("#txtLoteSoli" + sufijo).val(dataPredio.lote == "0" ? "" : dataPredio.lote);
    $("#txtNumeroSoli" + sufijo).val(dataPredio.numero == "0" ? "" : dataPredio.numero);
    $("#txtRefDirSoli" + sufijo).val(dataPredio.referencia);
    $("#txtDirSoli" + sufijo).val(dataPredio.direccionCompleta);

    verificarTipoDocCliente(dataTitular.tbClientePK.idTipoDocumentoT, "#txtDocSoli" + sufijo, ".trPersonaSoli" + sufijo, ".trInstitucionSoli" + sufijo);

    $(".clDatCliSoli" + sufijo).attr("disabled", false);
    adcoui("#btnAceptarDirSoli" + sufijo, true);
    $(".clDocCliSoli" + sufijo).attr("disabled", true);
    $(".clCliSoli" + sufijo).attr("disabled", true);
    $("#btnBuscarClienteSoli" + sufijo).button("option", "disabled", true);
    //cambiamos mensaje de lugar de registro de solicitud
    if (dataPredio.idProvincia != $("#txtHIdProvinciaSolicitud" + sufijo).val() || dataPredio.idDistrito != $("#txtHIdDistritoSolicitud" + sufijo).val()) {
        $("#txtUsarProvDistrSuministro" + sufijo).val("true");
        $("#txtLugarSol" + sufijo).html("AL SELECCIONAR SUMINISTRO, LA <strong>SOLICITUD SE REGISTRAR&Aacute; EN " + dataPredio.descProvincia + " - " + dataPredio.descDistrito + "</strong>");
    }
}

function cargaDatosFromSuministroISSG_Sis(data, sufijo) {
    var numInscripcion = data.numInscripcion;
    $("#txtNumInscripcion" + sufijo).val(numInscripcion);
    $("#txtHNumInscripcion" + sufijo).val(numInscripcion);
    $("#txtNumInscripcion" + sufijo).attr("disabled", true);

    var dataTitular = data.titular;
    dataTitular.dt = data.direccionTitular;
    dataTitular.descEstablecimiento = data.descripcionEstablecimientoCliente;
    var dataPredio = data.direccionPredio;
    llenaCamposSoliISSG_Sis(dataTitular, dataPredio, sufijo);
}
