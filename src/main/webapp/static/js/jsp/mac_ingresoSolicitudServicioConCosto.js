var dataReprISSCC_Mac;
var existeReprISSCC_Mac = false;
var usarProvDistrSuministroISSCC_Mac = false;
var TAB_ISSCC_Mac = {
    SERVICIOS: 0,
    SOLICITANTE: 1,
    REPRESENTANTE: 2,
    PREDIO: 3,
    COMPLEMENTARIOS: 4
};
function inicia_ISSCC_Mac() {
    dataReprISSCC_Mac = null;
    existeReprISSCC_Mac = false;
    crearComponentesISSCC_Mac();
    asignarEventosISSCC_Mac();
    cargarDatosInicioISSCC_Mac();
    iniciarISSCC_Mac();
    crearDialogFactura_ISSCC();
}

function crearComponentesISSCC_Mac() {
    $("#btnNuevoISSCC_Mac").button();
    $("#btnAceptarISSCC_Mac").button();
    $("#btnImpSolISSCC_Mac").button();
    $("#btnSalirISSCC_Mac").button();
    $("#btnImpRcbISSCC_Mac").button();
    $("#btnBuscarSuministroISSCC_Mac").button();
    $("#btnBuscarClienteSoliISSCC_Mac").button();
    $("#btnBuscarClienteReprISSCC_Mac").button();
    $("#btnAceptarDirSoliISSCC_Mac").button();
    $("#btnAceptarDirReprISSCC_Mac").button();
    $("#btnAceptarDirPredISSCC_Mac").button();

    estilizaBoton("#btnNuevoISSCC_Mac", BTN.NUEVO);
    estilizaBoton("#btnAceptarISSCC_Mac", BTN.GUARDAR);
    estilizaBoton("#btnImpSolISSCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnImpRcbISSCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnSalirISSCC_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnBuscarSuministroISSCC_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteSoliISSCC_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteReprISSCC_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAceptarDirSoliISSCC_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnAceptarDirReprISSCC_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnAceptarDirPredISSCC_Mac", BTN.ACEPTAR);

    $('#tabsISSCC_Mac').crearTabs({
        selects: []
    });

    crearDialogMensajeConfirmacion("#dialog-BuscarSuministroISSCC_Mac", null,
            function() {
                buscarSuministroISSCC_Mac();
            },
            null, '\u00BFDESEA CARGAR SUMINISTRO? EL BUSCAR EL SUMINISTRO IMPLICA DESHACER LOS CAMBIOS REALIZADOS EN LA SOLICITUD ACTUAL.', 340);

    crearDialogMensajeConfirmacion("#dialog-NuevoISSCC_Mac", null,
            function() {
                reiniciarFormISSCC_Mac();
            },
            null, '\u00BFDESEA REALIZAR UNA NUEVA SOLICITUD DE SERVICIO?');

    crearDialogMensajeConfirmacion("#dialog-NuevoReprISSCC_Mac", null, function() {
        llenaCamposReprISSCC_Mac(null);
    }, null, '\u00BFSE ENCONTR&Oacute; UN REPRESENTANTE, DESEA CARGARLO O ASIGNAR UN NUEVO REPRESENTANTE?', null, null, "CARGAR", "ASIGNAR");

    crearDialogMensajeConfirmacion("#dialog-GuardarISSCC_Mac", null,
            function() {
                guardarSolicitudServicioISSCC_Mac();
            },
            null, '\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO CON COSTO ?');

    crearDialogMensajeConfirmacion("#dialog-CancelarISSCC_Mac", null,
            function() {
                cargaDinamicoComercial($("#idFlujoISSCC_Mac").val(), "atras", "#ingresarSolicitudServicioConCostoPadre");
            },
            null, '\u00BFDESEA TERMINAR EL REGISTRO DE LA SOLICITUD DE SERVICIO CON COSTO ?');

    limitarCajaTexto("#txtObservacionISSCC_Mac", 400);
    limitarCajaTexto("#txtRefDirSoliISSCC_Mac", 100);
    limitarCajaTexto("#txtRefDirReprISSCC_Mac", 100);

    cargaDatosCliente(getListaTipoDocISSCC_Mac(), "#txtIdTipoDocSoliISSCC_Mac", "#txtDescTipoDocSoliISSCC_Mac", "#txtDocSoliISSCC_Mac", "#btnBuscarClienteSoliISSCC_Mac", "#mensajeISSCC_Mac", ".clDocCliSoliISSCC_Mac", ".clDatCliSoliISSCC_Mac",
            function() {
                $("#btnAceptarDirSoliISSCC_Mac").button("option", "disabled", true);
                $("#txtIdDistritoSoliISSCC_Mac").autocomplete("destroy");
                $("#txtEstablecimientoSoliISSCC_Mac").attr("disabled", true);
            },
            function(cliente, tipoDoc) {
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellSoliISSCC_Mac").val(cliente.celularCliente);
                $("#txtTelFijoSoliISSCC_Mac").val(cliente.telefonoCliente);
                $("#txtIdProvinciaSoliISSCC_Mac").val(dir.idProvincia);
                $("#txtDescProvinciaSoliISSCC_Mac").val(dir.descProvincia);
                $("#txtIdDistritoSoliISSCC_Mac").val(dir.idDistrito);
                $("#txtDescDistritoSoliISSCC_Mac").val(dir.descDistrito);
                $("#txtNumZonaSoliISSCC_Mac").val(dir.numZona);
                $("#txtTipoZonaSoliISSCC_Mac").val(dir.tipoZona);
                $("#txtDescZonaSoliISSCC_Mac").val(dir.descZona);
                $("#txtNumViaSoliISSCC_Mac").val(dir.numVia);
                $("#txtTipoViaSoliISSCC_Mac").val(dir.tipoVia);
                $("#txtDescViaSoliISSCC_Mac").val(dir.descVia);
                $("#txtMznSoliISSCC_Mac").val(dir.manzana);
                $("#txtLoteSoliISSCC_Mac").val(dir.lote == "0" ? "" : dir.lote);
                $("#txtNumeroSoliISSCC_Mac").val(dir.numero == "0" ? "" : dir.numero);
                $("#txtRefDirSoliISSCC_Mac").val(dir.referencia);
                $("#txtDirSoliISSCC_Mac").val(dir.direccionCompleta);
                if (tipoDoc == 2) {
                    $("#txtRazSocialSoliISSCC_Mac").val(cliente.nombreCliente);
                    $("#txtEstablecimientoSoliISSCC_Mac").removeAttr("disabled");
                    $("#txtEstablecimientoSoliISSCC_Mac").removeAttr("readonly");
                    saltoSiguiente("#txtEstablecimientoSoliISSCC_Mac", "#chkUInidadInmoliariaSoliISSCC_Mac");
                    $("#txtEstablecimientoSoliISSCC_Mac").focus();
                }
                else {
                    $("#txtNombresSoliISSCC_Mac").val(cliente.nombreCliente);
                    $("#txtApePatSoliISSCC_Mac").val(cliente.apellidoPaterno);
                    $("#txtApeMatSoliISSCC_Mac").val(cliente.apellidoMaterno);
                    $("#chkUInidadInmoliariaSoliISSCC_Mac").focus();
                }
            },
            function(tipoDoc) {
                $("#btnAceptarDirSoliISSCC_Mac").button("option", "disabled", false);
                var estado = tipoDoc == 2;
                $("#txtNombresSoliISSCC_Mac").attr("disabled", estado);
                $("#txtApePatSoliISSCC_Mac").attr("disabled", estado);
                $("#txtApeMatSoliISSCC_Mac").attr("disabled", estado);
                $("#txtRazSocialSoliISSCC_Mac").attr("disabled", !estado);
                $("#txtEstablecimientoSoliISSCC_Mac").attr("disabled", true);
                if (estado) {
                    saltoSiguiente("#txtEstablecimientoSoliISSCC_Mac", "#txtTelCellSoliISSCC_Mac");
                    $("#txtRazSocialSoliISSCC_Mac").focus();
                }
                else {
                    $("#txtNombresSoliISSCC_Mac").focus();
                }
            }, ".trPersonaSoliISSCC_Mac", ".trInstitucionSoliISSCC_Mac");

    var arrListaTipoDocRepr = getListaTipoDocISSCC_Mac();
    arrListaTipoDocRepr.splice(1, 1);

    cargaDatosCliente(arrListaTipoDocRepr, "#txtIdTipoDocReprISSCC_Mac", "#txtDescTipoDocReprISSCC_Mac", "#txtDocReprISSCC_Mac", "#btnBuscarClienteReprISSCC_Mac", "#mensajeISSCC_Mac", ".clDocCliReprISSCC_Mac", ".clDatCliReprISSCC_Mac",
            function() {
                $("#btnAceptarDirReprISSCC_Mac").button("option", "disabled", true);
                estilizaBoton("#btnAceptarDirReprISSCC_Mac", BTN.ACEPTAR);
                $("#txtIdDistritoReprISSCC_Mac").autocomplete("destroy");
            },
            function(cliente, tipoDoc) {
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellReprISSCC_Mac").val(cliente.celularCliente);
                $("#txtTelFijoReprISSCC_Mac").val(cliente.telefonoCliente);
                $("#txtIdProvinciaReprISSCC_Mac").val(dir.idProvincia);
                $("#txtDescProvinciaReprISSCC_Mac").val(dir.descProvincia);
                $("#txtIdDistritoReprISSCC_Mac").val(dir.idDistrito);
                $("#txtDescDistritoReprISSCC_Mac").val(dir.descDistrito);
                $("#txtNumZonaReprISSCC_Mac").val(dir.numZona);
                $("#txtTipoZonaReprISSCC_Mac").val(dir.tipoZona);
                $("#txtDescZonaReprISSCC_Mac").val(dir.descZona);
                $("#txtNumViaReprISSCC_Mac").val(dir.numVia);
                $("#txtTipoViaReprISSCC_Mac").val(dir.tipoVia);
                $("#txtDescViaReprISSCC_Mac").val(dir.descVia);
                $("#txtMznReprISSCC_Mac").val(dir.manzana);
                $("#txtLoteReprISSCC_Mac").val(dir.lote == "0" ? "" : dir.lote);
                $("#txtNumeroReprISSCC_Mac").val(dir.numero == "0" ? "" : dir.numero);
                $("#txtRefDirReprISSCC_Mac").val(dir.referencia);
                $("#txtDirReprISSCC_Mac").val(dir.direccionCompleta);
                if (tipoDoc == 2) {
                    $("#txtRazSocialReprISSCC_Mac").val(cliente.nombreCliente);
                }
                else {
                    $("#txtNombresReprISSCC_Mac").val(cliente.nombreCliente);
                    $("#txtApePatReprISSCC_Mac").val(cliente.apellidoPaterno);
                    $("#txtApeMatReprISSCC_Mac").val(cliente.apellidoMaterno);
                }
            },
            function(tipoDoc) {
                $("#btnAceptarDirReprISSCC_Mac").button("option", "disabled", false);
                var estado = tipoDoc == 2;
                $("#txtNombresReprISSCC_Mac").attr("disabled", false);
                $("#txtApePatReprISSCC_Mac").attr("disabled", false);
                $("#txtApeMatReprISSCC_Mac").attr("disabled", false);
                $("#txtNombresReprISSCC_Mac").focus();
            }
    );


}

function asignarEventosISSCC_Mac() {
    saltoSiguiente("#txtNumInscripcionISSCC_Mac", "#btnBuscarSuministroISSCC_Mac", 'num');
    saltoSiguiente("#txtObservacionISSCC_Mac", "#txtImporteISSCC_Mac", 'car');

    // solicitante
    saltoSiguiente("#txtNombresSoliISSCC_Mac", "#txtApePatSoliISSCC_Mac", 'car');
    saltoSiguiente("#txtApePatSoliISSCC_Mac", "#txtApeMatSoliISSCC_Mac", 'car');
    saltoSiguiente("#txtApeMatSoliISSCC_Mac", "#txtTelCellSoliISSCC_Mac", 'car');
    saltoSiguiente("#txtRazSocialSoliISSCC_Mac", "#txtTelCellSoliISSCC_Mac", 'car');
    saltoSiguiente("#txtTelCellSoliISSCC_Mac", "#txtTelFijoSoliISSCC_Mac", 'car');
    saltoSiguiente("#txtTelFijoSoliISSCC_Mac", "#txtEmailSolISSCC_Mac", 'car');
    saltoSiguiente("#txtEmailSolISSCC_Mac", "#txtIdProvinciaSoliISSCC_Mac", null, null, function() {
        if (isNotVacio($("#txtEmailSolISSCC_Mac").val())) {
            if (!valida_email($("#txtEmailSolISSCC_Mac").val())) {
                $("#lblMsjeEmailSolISSCC_Mac").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailSolISSCC_Mac").focus();
                return;
            } else {
                $("#lblMsjeEmailSolISSCC_Mac").html("");
            }
        }
    });
    saltoSiguiente("#txtMznSoliISSCC_Mac", "#txtLoteSoliISSCC_Mac", 'car');
    saltoSiguiente("#txtLoteSoliISSCC_Mac", "#txtNumeroSoliISSCC_Mac", 'car', null, function() {
        var texto = $('#txtLoteSoliISSCC_Mac').val();
        if (texto.length == 1) {
            if (!isNaN(texto)) {
                if (texto > 0)
                    $('#txtLoteSoliISSCC_Mac').val('0' + texto);
                else
                    $('#txtLoteSoliISSCC_Mac').val('');
            }
        }
    });
    saltoSiguiente("#txtNumeroSoliISSCC_Mac", "#txtRefDirSoliISSCC_Mac");
    saltoSiguiente("#txtRefDirSoliISSCC_Mac", "#btnAceptarDirSoliISSCC_Mac", 'car');

    //representante
    saltoSiguiente("#txtNombresReprISSCC_Mac", "#txtApePatReprISSCC_Mac", 'car');
    saltoSiguiente("#txtApePatReprISSCC_Mac", "#txtApeMatReprISSCC_Mac", 'car');
    saltoSiguiente("#txtApeMatReprISSCC_Mac", "#txtTelCellReprISSCC_Mac", 'car');
    saltoSiguiente("#txtTelCellReprISSCC_Mac", "#txtTelFijoReprISSCC_Mac", 'car');
    saltoSiguiente("#txtTelFijoReprISSCC_Mac", "#txtEmailReprISSCC_Mac", 'car');
    saltoSiguiente("#txtEmailReprISSCC_Mac", "#txtIdProvinciaReprISSCC_Mac", 'car', null, function() {
        if (isNotVacio($("#txtEmailReprISSCC_Mac").val())) {
            if (!valida_email($("#txtEmailReprISSCC_Mac").val())) {
                $("#lblMsjeEmailReprISSCC_Mac").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailReprISSCC_Mac").focus();
                return;
            } else {
                $("#lblMsjeEmailReprISSCC_Mac").html("");
            }
        }
    });
    saltoSiguiente("#txtLoteReprISSCC_Mac", "#txtNumeroReprISSCC_Mac", 'car');
    saltoSiguiente("#txtNumeroReprISSCC_Mac", "#txtRefDirReprISSCC_Mac");
    saltoSiguiente("#txtRefDirReprISSCC_Mac", "#btnAceptarDirReprISSCC_Mac", 'car');

    //    registrarFechasDependientes("txt_fecha_vencimiento_ISSCC_Mac",null, null,null ,null, false);

    buscaEscogeSuministro({
        input: "#txtNumInscripcionISSCC_Mac",
        btn: "#btnBuscarSuministroISSCC_Mac"
    });

    saltoSiguiente("#txtImporteISSCC_Mac", "#txtIdServicioISSCC_Mac", 'num', 2, function() {
        var importe = $("#txtImporteISSCC_Mac").val();
        if (importe.length == 0) {
            setMensaje("#mensajeISSCC_Mac", "INGRESE EL COSTO DEL SERVICIO", 2);
            return;
        }
        actualizarMontosISSCC_Mac();
    });

    $("#btnImpRcbISSCC_Mac").click(function() {
        var numSolicitud = $("#txtNumSolISSCC_Mac").val();
        if (numSolicitud.length == 0) {
            setMensaje("#mensajeISSCC_Mac", "NO HAY RECIBO POR IMPRIMIR", MSG.INFO2);
            return;
        }
        setMensaje("#mensajeISSCC_Mac", "", MSG.INFO2);
        if ($("#txtHflagFacturaISSCC_Mac").val() == 'true') {
//            $.download('GenerarRep_Mac_Comprobante_NumSolitud.htm', 'filename=reporte&format=pdf&nro_solicitud=' + numSolicitud, "btnImpRcbISSCC_Mac", "mensajeISSCC_Mac", "GENERANDO COMPROBANTE", "COMPROBANTE GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR COMPROBANTE");
        } else {
            $.download('GenerarRep_Mac_Recibo_Solitud.htm', 'filename=reporte&format=pdf&nro_solicitud=' + numSolicitud, "btnImpRcbISSCC_Mac", "mensajeISSCC_Mac", "GENERANDO RECIBO", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
        }

    });

    $("#chkTipoSoliISSCC_Mac").change(function() {
        checkCambiaTieneRepresentanteISSCC_Mac();
    });

    $("#btnBuscarSuministroISSCC_Mac").click(function() {
        $("#txtNumInscripcionISSCC_Mac").val($.trim($("#txtNumInscripcionISSCC_Mac").val()));
        if ($("#txtNumInscripcionISSCC_Mac").val().length == 0 || !isNumeric($("#txtNumInscripcionISSCC_Mac").val())) {
            $("#txtNumInscripcionISSCC_Mac").focus();
            setMensaje("#mensajeISSCC_Mac", "SOLO N&Uacute;MEROS EN EL CAMPO SUMINISTRO", 3);
            return;
        }
        $("#dialog-BuscarSuministroISSCC_Mac").dialog("open");
    });

    $("#btnAceptarDirSoliISSCC_Mac").click(function() {
        var comp = [{
                id: "#txtNumZonaSoliISSCC_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaSoliISSCC_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSCC_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN SOLICITANTE: " + mensaje + "</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaSoliISSCC_Mac").val(), $("#txtDescZonaSoliISSCC_Mac").val(), $("#txtTipoViaSoliISSCC_Mac").val(),
                    $("#txtDescViaSoliISSCC_Mac").val(), $("#txtMznSoliISSCC_Mac").val(), $("#txtLoteSoliISSCC_Mac").val(), $("#txtNumeroSoliISSCC_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSCC_Mac").html("<span class='lbFracaso'>EN SOLICITANTE,  " + rptaDir.error + "</span>");
                $("#txtDirSoliISSCC_Mac").val("");
                gotoHead();
            }
            else {
                if (rptaDir.dir != null) {
                    $("#mensajeISSCC_Mac").html("");
                    $("#txtDirSoliISSCC_Mac").val(rptaDir.dir);
                }
            }
        }
    });

    $("#btnAceptarDirReprISSCC_Mac").click(function() {
        var comp = [{
                id: "#txtNumZonaReprISSCC_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaReprISSCC_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSCC_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN REPRESENTANTE: " + mensaje + "</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaReprISSCC_Mac").val(), $("#txtDescZonaReprISSCC_Mac").val(), $("#txtTipoViaReprISSCC_Mac").val(),
                    $("#txtDescViaReprISSCC_Mac").val(), $("#txtMznReprISSCC_Mac").val(), $("#txtLoteReprISSCC_Mac").val(), $("#txtNumeroReprISSCC_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSCC_Mac").html("<span class='lbFracaso'>REPRESENTANTE:  " + rptaDir.error + "</span>");
                $("#txtDirReprISSCC_Mac").val("");
            } else {
                if (rptaDir.dir != null) {
                    $("#mensajeISSCC_Mac").html("");
                    $("#txtDirReprISSCC_Mac").val(rptaDir.dir);
                }
            }
        }
    });
    
    $("#btnAceptarDirPredISSCC_Mac").click(function () {
        var comp = [{
                id: "#txtIdProvinciaPredISSCC_Mac",
                descripcion: "PROVINCIA"
            }, {
                id: "#txtIdDistritoPredISSCC_Mac",
                descripcion: "DISTRITO"
            }, {
                id: "#txtNumZonaPredISSCC_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaPredISSCC_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSCC_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN PREDIO: " + mensaje + "</span>");
        } else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaPredISSCC_Mac").val(), $("#txtDescZonaPredISSCC_Mac").val(), $("#txtTipoViaPredISSCC_Mac").val(),
                    $("#txtDescViaPredISSCC_Mac").val(), $("#txtMznPredISSCC_Mac").val(), $("#txtLotePredISSCC_Mac").val(), $("#txtNumeroPredISSCC_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSCC_Mac").html("<span class='lbFracaso'>EN PREDIO,  " + rptaDir.error + "</span>");
                $("#txtDirPredISSCC_Mac").val("");
                gotoHead();
            } else {
                if (rptaDir.dir != null) {
                    $("#mensajeISSCC_Mac").html("");
                    $("#txtDirPredISSCC_Mac").val(rptaDir.dir);
                }
            }
        }
    });

    $("#btnNuevoISSCC_Mac").click(function() {
        $("#dialog-NuevoISSCC_Mac").dialog('open');
    });

    $("#btnAceptarISSCC_Mac").click(function() {
        evaluarFormParaRegistrarISSCC_Mac();
    });

    $("#btnSalirISSCC_Mac").click(function() {
        $("#dialog-CancelarISSCC_Mac").dialog('open');
    });

    $("#btnImpSolISSCC_Mac").click(function() {
        var numSolicitud = $("#txtNumSolISSCC_Mac").val();
        if (numSolicitud.length == 0) {
            $("#msjISSCC_Mac").html("<span class='lbinfo2'> NO HAY SOLICITUD DE SERVICIO CON COSTO POR IMPRIMIR</span>");
            return;
        }
        var tipo = 2;
        $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm','filename=SolicitudServicio&tipo='+tipo+'&format=pdf&duplicado=false&nro_solicitud=' + numSolicitud,"btnImpSolISSCC_Mac","msjISSCC_Mac", "GENERANDO SOLICITUD","SOLICITUD GENERADA CORRECTAMENTE","OCURRIO UN ERROR EL GENERAR RECIBO");
//        $.downloadReporte("solicitudAccesoServicios.htm", {
//            numSolicitud: numSolicitud,
//            tipo: 2,
//            duplicado: false
//        });
    });

    verificarCambiosAC("#txtIdProvinciaSoliISSCC_Mac", ["#txtDescProvinciaSoliISSCC_Mac", "#txtIdDistritoSoliISSCC_Mac", "#txtDescDistritoSoliISSCC_Mac", ".clPDDepSoliISSCC_Mac", "#txtDirSoliISSCC_Mac"], null);
    verificarCambiosAC("#txtIdDistritoSoliISSCC_Mac", ["#txtDescDistritoSoliISSCC_Mac", ".clPDDepSoliISSCC_Mac", "#txtDirSoliISSCC_Mac"], null);
    verificarCambiosAC("#txtNumZonaSoliISSCC_Mac", ["#txtTipoZonaSoliISSCC_Mac", "#txtDescZonaSoliISSCC_Mac", "#txtDirSoliISSCC_Mac"], null);
    verificarCambiosAC("#txtNumViaSoliISSCC_Mac", ["#txtTipoViaSoliISSCC_Mac", "#txtDescViaSoliISSCC_Mac", "#txtDirSoliISSCC_Mac"], null);
    verificarCambiosAC("#txtMznSoliISSCC_Mac", ["#txtDirSoliISSCC_Mac"], null);
    verificarCambiosAC("#txtLoteSoliISSCC_Mac", ["#txtDirSoliISSCC_Mac"], null);
    verificarCambiosAC("#txtNumeroSoliISSCC_Mac", ["#txtDirSoliISSCC_Mac"], null);

    verificarCambiosAC("#txtIdProvinciaReprISSCC_Mac", ["#txtDescProvinciaReprISSCC_Mac", "#txtIdDistritoReprISSCC_Mac", "#txtDescDistritoReprISSCC_Mac", ".clPDDepReprISSCC_Mac", "#txtDirReprISSCC_Mac"]);
    verificarCambiosAC("#txtIdDistritoReprISSCC_Mac", ["#txtDescDistritoReprISSCC_Mac", ".clPDDepReprISSCC_Mac", "#txtDirReprISSCC_Mac"]);
    verificarCambiosAC("#txtNumZonaReprISSCC_Mac", ["#txtTipoZonaReprISSCC_Mac", "#txtDescZonaReprISSCC_Mac", "#txtDirReprISSCC_Mac"]);
    verificarCambiosAC("#txtNumViaReprISSCC_Mac", ["#txtTipoViaReprISSCC_Mac", "#txtDescViaReprISSCC_Mac", "#txtDirReprISSCC_Mac"]);
    verificarCambiosAC("#txtMznReprISSCC_Mac", ["#txtDirReprISSCC_Mac"]);
    verificarCambiosAC("#txtLoteReprISSCC_Mac", ["#txtDirReprISSCC_Mac"]);
    verificarCambiosAC("#txtNumeroReprISSCC_Mac", ["#txtDirReprISSCC_Mac"]);

    verificarCambiosAC("#txtIdProvinciaPredISSCC_Mac", ["#txtDescProvinciaPredISSCC_Mac", "#txtIdDistritoPredISSCC_Mac", "#txtDescDistritoPredISSCC_Mac", ".clDirPDISSCC_Mac", "#txtDirPredISSCC_Mac"]);
    verificarCambiosAC("#txtIdDistritoPredISSCC_Mac", ["#txtDescDistritoPredISSCC_Mac", ".clDirPDISSCC_Mac", "#txtDirPredISSCC_Mac"]);
    verificarCambiosAC("#txtNumZonaPredISSCC_Mac", ["#txtTipoZonaPredISSCC_Mac", "#txtDescZonaPredISSCC_Mac", "#txtDirPredISSCC_Mac"]);
    verificarCambiosAC("#txtNumViaPredISSCC_Mac", ["#txtTipoViaPredISSCC_Mac", "#txtDescViaPredISSCC_Mac", "#txtDirPredISSCC_Mac"]);
    verificarCambiosAC("#txtMznPredISSCC_Mac", ["#txtDirPredISSCC_Mac"]);
    verificarCambiosAC("#txtLotePredISSCC_Mac", ["#txtDirPredISSCC_Mac"]);
    verificarCambiosAC("#txtNumeroPredISSCC_Mac", ["#txtDirPredISSCC_Mac"]);

    depCompDir("#txtDirSoliISSCC_Mac", [".clDirSoliISSCC_Mac"]);
    depCompDir("#txtDirReprISSCC_Mac", [".clDirReprISSCC_Mac"]);
    depCompDir("#txtDirPredISSCC_Mac", [".clDirPredISSCC_Mac"]);
    
    $("#chkMismaProvDistPredISSCC_Mac").change(function () {
        if (valch("#chkMismaProvDistPredISSCC_Mac")) {//se copiaran los campos de solicitante
            $(".clPDDepPredISSCC_Mac").attr("disabled", true);
            $("#txtIdProvinciaPredISSCC_Mac").val($("#txtIdProvinciaSoliISSCC_Mac").val());
            $("#txtDescProvinciaPredISSCC_Mac").val($("#txtDescProvinciaSoliISSCC_Mac").val());
            $("#txtIdDistritoPredISSCC_Mac").val($("#txtIdDistritoSoliISSCC_Mac").val());
            $("#txtDescDistritoPredISSCC_Mac").val($("#txtDescDistritoSoliISSCC_Mac").val());
            $("#txtNumZonaPredISSCC_Mac").val($("#txtNumZonaSoliISSCC_Mac").val());
            $("#txtTipoZonaPredISSCC_Mac").val($("#txtTipoZonaSoliISSCC_Mac").val());
            $("#txtDescZonaPredISSCC_Mac").val($("#txtDescZonaSoliISSCC_Mac").val());
            $("#txtNumViaPredISSCC_Mac").val($("#txtNumViaSoliISSCC_Mac").val());
            $("#txtTipoViaPredISSCC_Mac").val($("#txtTipoViaSoliISSCC_Mac").val());
            $("#txtDescViaPredISSCC_Mac").val($("#txtDescViaSoliISSCC_Mac").val());
            $("#txtMznPredISSCC_Mac").val($("#txtMznSoliISSCC_Mac").val());
            $("#txtLotePredISSCC_Mac").val($("#txtLoteSoliISSCC_Mac").val());
            $("#txtNumeroPredISSCC_Mac").val($("#txtNumeroSoliISSCC_Mac").val());
            $("#txtRefDirPredISSCC_Mac").val($("#txtRefDirSoliISSCC_Mac").val());
            $("#txtDirPredISSCC_Mac").val($("#txtDirSoliISSCC_Mac").val());
            $("#btnAceptarDirPredISSCC_Mac").button("option", "disabled", true);
        } else {
            $(".clPDDepPredISSCC_Mac").attr("disabled", false);
            $(".clPDDepPredISSCC_Mac").val("");
            $("#btnAceptarDirPredISSCC_Mac").button("option", "disabled", false);
            $("#txtIdProvinciaPredISSCC_Mac").focus();
        }
    });
    saltoSiguiente("#txtMznPredISSCC_Mac","#txtLotePredISSCC_Mac");
    saltoSiguiente("#txtLotePredISSCC_Mac","#txtNumeroPredISSCC_Mac");
    saltoSiguiente("#txtNumeroPredISSCC_Mac","#btnAceptarDirPredISSCC_Mac");
}

function iniciarISSCC_Mac() {
    existeReprISSCC_Mac = false;

    $("#mensajeISSCC_Mac").html("");
    $(".clServISSCC_Mac").attr("disabled", false);
    $(".clDatCompSoliISSCC_Mac").attr("disabled", false);
    $(".clDatCompReprISSCC_Mac").attr("disabled", false);
    $(".clDatCliReprISSCC_Mac").attr("disabled", true);

    $("#btnBuscarSuministroISSCC_Mac").button("option", "disabled", false);
    $("#btnAceptarDirReprISSCC_Mac").button("option", "disabled", true);
    $("#btnImpSolISSCC_Mac").button("option", "disabled", true);
    $("#btnImpRcbISSCC_Mac").button("option", "disabled", true);
    $("#btnNuevoISSCC_Mac").button("option", "disabled", true);
    $("#btnAceptarISSCC_Mac").button("option", "disabled", false);

    $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.SERVICIOS);
    $("#tabsISSCC_Mac").tabs({
        disabled: false
    });
    $("#tabsISSCC_Mac").tabs({
        disabled: [TAB_ISSCC_Mac.REPRESENTANTE, TAB_ISSCC_Mac.COMPLEMENTARIOS]
    });
    $(".clDocCliSoliISSCC_Mac").attr("disabled", false);

    $(".clDocCliReprISSCC_Mac").attr("disabled", false);
    $(".clDocCliReprISSCC_Mac").attr("disabled", false);
    $("#btnBuscarClienteSoliISSCC_Mac").attr("value", "BUSCAR");
    $("#txtDocSoliISSCC_Mac").attr("readonly", false);

    mdch("#chkTipoSoliISSCC_Mac", false);
    adco("#chkTipoSoliISSCC_Mac", true);
    mdch("#chkTipoSoliISSCC_Mac", false);

    $("#txtIdServicioISSCC_Mac").focus();

    $('#txtNumSolISSCC_Mac').val("");
    $('#txtDescZonalISSCC_Mac').val("");
    $('#txtNumInscripcionISSCC_Mac').val("");
}

function cargaServiciosISSCC_Mac() {
    ajaxGeneral("obtenerServiciosConCosto.htm", {}, function() {
        setMensaje("#mensajeISSCC_Mac", "Cargando Servicios CON costos...", 1);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    getListaServiciosISSCC_Mac = function() {
                        return eval(data);
                    };
                    setMensaje("#mensajeISSCC_Mac", "", 1);
                    cargaDataAutoComp(getListaServiciosISSCC_Mac(), "#txtIdServicioISSCC_Mac", "#txtDescServicioISSCC_Mac", "#txtIdAreaResISSCC_Mac", function(id) {
                        var tbServicio = {};
                        tbServicio = getItemFromLisObjtWithID(getListaServiciosISSCC_Mac(), id);
                        verificarActividadISSCC_Mac(tbServicio);
                    }, 2, null, function() {
                        cargaServiciosISSCC_Mac();
                    });
                },
                function(mensaje) {
                }, function(mensaje) {
        });
    }, function() {
    }, function() {
    }, true);

}

function verificarActividadISSCC_Mac(tbServicio) {
    try {
        var o = {
            numServicio: tbServicio.id,
            caption: "#mensajeISSCC_Mac",
            exito: function() {
                asignarValorAC("#txtIdAreaResISSCC_Mac", "#txtDescAreaResISSCC_Mac", tbServicio.area);
                verificarServISSCC_Mac(tbServicio);
                $("#txtIdAreaResISSCC_Mac").focus();
                $("#txtHIdServicioISSCC_Mac").val(tbServicio.id);
                $("#txtHIdAreaResISSCC_Mac").val(tbServicio.area);
                adcoui("#btnAceptarISSCC_Mac", true);
            },
            error: function() {
                $("#txtIdServicioISSCC_Mac").focus();
                adcoui("#btnAceptarISSCC_Mac", false);
                adcoui("#btnNuevoISSCC_Mac", true);
            },
            complete: function(servicio) {

            }
        };
        verificarAsientoActividad_Mac(o);
    } catch (e) {
        console.log(e);
    }
}

function cargarDatosInicioISSCC_Mac() {

    cargaServiciosISSCC_Mac();
    cargaDataAutoComp(getListaAreaInicialISSCC_Mac(), "#txtIdAreaResISSCC_Mac", "#txtDescAreaResISSCC_Mac", "#txtObservacionISSCC_Mac", function(id) {
        $("#txtHIdAreaResISSCC_Mac").val(id);
        $("#txtObservacionISSCC_Mac").focus();
    }, 1, "3032");

    cargaDataAutoComp(getProvinciasISSCC_Mac(), "#txtIdProvinciaSoliISSCC_Mac", "#txtDescProvinciaSoliISSCC_Mac", "#txtIdDistritoSoliISSCC_Mac",
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoSoliISSCC_Mac", "#txtDescDistritoSoliISSCC_Mac", "#txtNumZonaSoliISSCC_Mac",
                        function(idDistrito) {
                            $(".clPDDepSoliISSCC_Mac").attr("disabled", false);
                            obtenerZonasViasISSCC_Mac(idProvincia, idDistrito, cargaZVDefaultSoliISSCC_Mac);
                            $("#txtNumZonaSoliISSCC_Mac").focus();
                        }, null, true);
            });

    cargaDataAutoComp(getProvinciasISSCC_Mac(), "#txtIdProvinciaReprISSCC_Mac", "#txtDescProvinciaReprISSCC_Mac", "#txtIdDistritoReprISSCC_Mac",
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoReprISSCC_Mac", "#txtDescDistritoReprISSCC_Mac", "#txtNumZonaReprISSCC_Mac",
                        function(idDistrito) {
                            $(".clPDDepReprISSCC_Mac").attr("disabled", false);
                            obtenerZonasViasISSCC_Mac(idProvincia, idDistrito, cargaZVDefaultReprISSCC_Mac);
                            $("#txtNumZonaReprISSCC_Mac").focus();
                        }, null, true);
            });


    cargaDataListAuto(getListaManzanasMunicipalesISSCC_Mac(), "#datalistManzanasMuniISSCC_Mac", "#txtMznSoliISSCC_Mac", "#txtLoteSoliISSCC_Mac", "8054", function() {
        verificarCambiosAC("#txtMznSoliISSCC_Mac", ["#txtDirSoliISSCC_Mac"]);
    });

    cargaDataListAuto(getListaManzanasMunicipalesISSCC_Mac(), "#datalistManzanasMuniISSCC_Mac", "#txtMznReprISSCC_Mac", "#txtLoteReprISSCC_Mac", "8054", function() {
        verificarCambiosAC("#txtMznReprISSCC_Mac", ["#txtDirReprISSCC_Mac"]);
    });
   
    cargaDataAutoComp(getProvinciasISSCC_Mac(), "#txtIdProvinciaPredISSCC_Mac", "#txtDescProvinciaPredISSCC_Mac", "#txtIdDistritoPredISSCC_Mac",
            function (idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoPredISSCC_Mac", "#txtDescDistritoPredISSCC_Mac", "#txtNumZonaPredISSCC_Mac",
                        function (idDistrito) {
                            $(".clDirPDISSCC_Mac").attr("disabled", false);
                            obtenerZonasViasISSCC_Mac(idProvincia, idDistrito, cargaZVDefaultPredISSCC_Mac);
                            $("#txtNumZonaPredISSCC_Mac").focus();
                        }, null, true);
            });
}

function verificarServISSCC_Mac(tbServicio) {
    $("#txtImporteISSCC_Mac").val("");
    $("#txtHCostoISSCC_Mac").val("");
    $("#txtHIdBaseISSCC_Mac").val("");

    if (tbServicio.id == SERVICIOS.VENTA_BASES) {
        ajaxGeneral("viewComplementariosSolicitudServicio.htm", {
            numServicio: tbServicio.id.toString()
        }, function() {
        }, function(html, e) {
            $("#tabsCompISSCC_Mac").html(html);
            radco("#txtImporteISSCC_Mac", true);
            if (!$("#chkTipoSoliISSCC_Mac").is(":checked")) {
                $("#tabsISSCC_Mac").tabs({
                    disabled: [TAB_ISSCC_Mac.REPRESENTANTE]
                });
            }
        }, function() {
        }, function() {
        }, true);
    } else if (tbServicio.id == SERVICIOS.LUCRO_CESANTE || tbServicio.id == SERVICIOS.RECUPERO_CONSUMO_INDEBIDO_AGUA) {
        ajaxGeneral("viewComplementariosSolicitudServicio.htm", {
            numServicio: tbServicio.id.toString()
        }, function() {
        }, function(html, e) {
            $("#tabsCompISSCC_Mac").html(html);
            radco("#txtImporteISSCC_Mac", false);
            cargaComplementadiosLucroCesanteISSCC_Mac();
            if (!$("#chkTipoSoliISSCC_Mac").is(":checked")) {
                $("#tabsISSCC_Mac").tabs({
                    disabled: [TAB_ISSCC_Mac.REPRESENTANTE]
                });
            }
        }, function() {
        }, function() {
        }, true);
    }else {
        $("#tabsCompISSCC_Mac").html("");
        actualizarMontosISSCC_Mac();
        radco("#txtImporteISSCC_Mac", false);
        if ($("#chkTipoSoliISSCC_Mac").is(":checked")) {
            $("#tabsISSCC_Mac").tabs({
                disabled: [TAB_ISSCC_Mac.COMPLEMENTARIOS]
            });
        } else {
            $("#tabsISSCC_Mac").tabs({
                disabled: [TAB_ISSCC_Mac.REPRESENTANTE, TAB_ISSCC_Mac.COMPLEMENTARIOS]
            });
        }
    }

}
function cargaComplementadiosLucroCesanteISSCC_Mac(){
    var listaCategorias_ISSCC_Mac = getListaCategoriaISSCC_Mac();
    var listaMotivoRecupero_ISSCC_Mac = getListaMotivoRecuperoISSCC_Mac();
    cargaDataAutoComp(listaCategorias_ISSCC_Mac, "#txtIdCategoriaRecuISSCC_Mac", "#txtDescCategoriaISSCC_Mac", "#txtVolCatRecuISSCC_Mac",
                null, 1, null, null);
        cargaDataAutoComp(listaMotivoRecupero_ISSCC_Mac, "#txtIdMotivoRecuperoISSCC_Mac", "#txtDescMotivoRecuperoISSCC_Mac", "#txtIdCategoriaRecuISSCC_Mac",
                null, 1, '7003', null);
        saltoSiguiente("#txtVolCatRecuISSCC_Mac", "#txtImporteCatRecuISSCC_Mac", 'num', 2);
        saltoSiguiente("#txtImporteCatRecuISSCC_Mac", "#txtCantMesesCatRecuISSCC_Mac", 'num', 2);
}
function getListaServiciosISSCC_Mac() {
    return "";
}

function evaluarFormParaRegistrarISSCC_Mac() {
    var evaluacion = evaluarPaginaISSCC_Mac();
    if (evaluacion.length > 0) {
        setMensaje("#mensajeISSCC_Mac", evaluacion, 3);
        return;
    }
    var flagPersonaJuridica = (($("#txtIdTipoDocSoliISSCC_Mac").val() == '2') && ($("#txtIdServicioISSCC_Mac").val() == '10200' || $("#txtIdServicioISSCC_Mac").val() == '10201'));
    var personaJuridica = "EL SOLICITANTE ES PERSONA JUR\u00CDDICA, </BR></BR>";
    var preguntarFactura = "\u00BFQU\u00C9 DOCUMENTO DESEA EMITIR: RECIBO COLATERAL O SOLICITAR FACTURA ELECTR&Oacute;NICA?";
    var ok = "\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO CON COSTO?";
    var msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + (flagPersonaJuridica ? personaJuridica : "") + ok + " " + (flagPersonaJuridica ? preguntarFactura : "") +  "</span></strong></p>";

    verificarFacturaISSCC_Mac(msj, flagPersonaJuridica);
}

function verificarFacturaISSCC_Mac(mensaje, flagPersonaJuridica) {
    if (flagPersonaJuridica) {
        $("#dialog-GuardarPreguntarFacturaISSCC_Mac").text(mensaje);
        $("#dialog-GuardarPreguntarFacturaISSCC_Mac").dialog('open');
        $("#dialog-GuardarPreguntarFacturaISSCC_Mac").html(mensaje);
    } else {
        $("#dialog-GuardarISSCC_Mac").dialog('open');
        $("#dialog-GuardarISSCC_Mac").html(mensaje);
    }
}

function reiniciarFormISSCC_Mac() {
    $("#formISSCC_Mac").get(0).reset();
    $("#txtHNumInscripcionISSCC_Mac").val("");
    $("#txtHflagFacturaISSCC_Mac").val("");
    $("#txtHIdBaseISSCC_Mac").val("");
    $("#txtNumInscripcionISSCC_Mac").attr("disabled", false);
    $("#btnBuscarClienteSoliISSCC_Mac").button("option", "disabled", false);
    $("#btnBuscarSuministroISSCC_Mac").button("option", "disabled", false);
    $("#btnAddServicioISSCC_Mac").button("option", "disabled", false);
    $("#btnBuscarClienteReprISSCC_Mac").button("option", "disabled", false);
    iniciarISSCC_Mac();
    gotoHead();
    //reiniciamos campos predio
    $(".clPDDepPredISSCC_Mac").attr("disabled", false);
    $(".clPDDepPredISSCC_Mac").val("");
    $("#btnAceptarDirPredISSCC_Mac").button("option", "disabled", false);
    $("#txtIdProvinciaPredISSCC_Mac").focus();
    $("#chkMismaProvDistPredISSCC_Mac").attr("disabled", false);
    $("#txtLugarSolISSCC_Mac").html("SOLICITUD SE REGISTRAR&Aacute; EN " + $("#txtHDescProvinciaSolicitudISSCC_Mac").val() + " - " + $("#txtHDescDistritoSolicitudISSCC_Mac").val());
    usarProvDistrSuministroISSCC_Mac = false;
}


function cargaZVDefaultSoliISSCC_Mac() {
    cargaDataAutoCompConTipo(getListaZonasISSCC_Mac(), "#txtNumZonaSoliISSCC_Mac", "#txtDescZonaSoliISSCC_Mac", "#txtTipoZonaSoliISSCC_Mac", "#txtNumViaSoliISSCC_Mac", 2, null, function() {
        obtenerZonas($("#txtIdProvinciaSoliISSCC_Mac").val(), $("#txtIdDistritoSoliISSCC_Mac").val(), "#txtNumZonaSoliISSCC_Mac", "#txtTipoZonaSoliISSCC_Mac", "#txtDescZonaSoliISSCC_Mac", "#txtNumViaSoliISSCC_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSCC_Mac(), "#txtNumViaSoliISSCC_Mac", "#txtDescViaSoliISSCC_Mac", "#txtTipoViaSoliISSCC_Mac", "#txtMznSoliISSCC_Mac", 2, null, function() {
        obtenerVias($("#txtIdProvinciaSoliISSCC_Mac").val(), $("#txtIdDistritoSoliISSCC_Mac").val(), "#txtNumViaSoliISSCC_Mac", "#txtTipoViaSoliISSCC_Mac", "#txtDescViaSoliISSCC_Mac", "#txtMznSoliISSCC_Mac", false);
    });
}


function cargaZVDefaultReprISSCC_Mac() {
    cargaDataAutoCompConTipo(getListaZonasISSCC_Mac(), "#txtNumZonaReprISSCC_Mac", "#txtDescZonaReprISSCC_Mac", "#txtTipoZonaReprISSCC_Mac", "#txtNumViaReprISSCC_Mac", 2, null, function() {
        obtenerZonas($("#txtIdProvinciaReprISSCC_Mac").val(), $("#txtIdDistritoReprISSCC_Mac").val(), "#txtNumZonaReprISSCC_Mac", "#txtTipoZonaReprISSCC_Mac", "#txtDescZonaReprISSCC_Mac", "#txtNumViaReprISSCC_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSCC_Mac(), "#txtNumViaReprISSCC_Mac", "#txtDescViaReprISSCC_Mac", "#txtTipoViaReprISSCC_Mac", "#txtMznReprISSCC_Mac", 2, null, function() {
        obtenerVias($("#txtIdProvinciaReprISSCC_Mac").val(), $("#txtIdDistritoReprISSCC_Mac").val(), "#txtNumViaReprISSCC_Mac", "#txtTipoViaReprISSCC_Mac", "#txtDescViaReprISSCC_Mac", "#txtMznReprISSCC_Mac", false);
    });
}

function cargaZVDefaultPredISSCC_Mac() {
    cargaDataAutoCompConTipo(getListaZonasISSCC_Mac(), "#txtNumZonaPredISSCC_Mac", "#txtDescZonaPredISSCC_Mac", "#txtTipoZonaPredISSCC_Mac", "#txtNumViaPredISSCC_Mac", 2, null, function () {
        obtenerZonas($("#txtIdProvinciaPredISSCC_Mac").val(), $("#txtIdDistritoPredISSCC_Mac").val(), "#txtNumZonaPredISSCC_Mac", "#txtTipoZonaPredISSCC_Mac", "#txtDescZonaPredISSCC_Mac", "#txtNumViaPredISSCC_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSCC_Mac(), "#txtNumViaPredISSCC_Mac", "#txtDescViaPredISSCC_Mac", "#txtTipoViaPredISSCC_Mac", "#txtMznPredISSCC_Mac", 2, null, function () {
        obtenerVias($("#txtIdProvinciaPredISSCC_Mac").val(), $("#txtDescViaPredISSCC_Mac").val(), "#txtNumViaPredISSCC_Mac", "#txtTipoViaPredISSCC_Mac", "#txtDescViaPredISSCC_Mac", "#txtMznPredISSCC_Mac", false);
    });
}

function getListaServiciosISSCC_Mac() {
    return "";
}

function getListaZonasISSCC_Mac() {
    return "";
}

function getListaViasISSCC_Mac() {
    return "";
}

function obtenerZonasViasISSCC_Mac(t_idProvincia, t_idDistrito, funcionLLenado) {
    ajaxGeneral("obtenerZonasPorProvinciaDistrito.htm", {
        idProvincia: t_idProvincia,
        idDistrito: t_idDistrito,
        todos: false
    },
    function() {
        setMensaje("#mensajeISSCC_Mac", "Cargando Zonas ...", 1);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    getListaZonasISSCC_Mac = function() {
                        return eval(data);
                    };
                    ajaxGeneral("obtenerViasPorProvinciaDistrito.htm", {
                        idProvincia: t_idProvincia,
                        idDistrito: t_idDistrito,
                        todos: false
                    },
                    function() {
                        setMensaje("#mensajeISSCC_Mac", "Cargando Vias ...", 1);
                    }, function(datar) {
                        ejecutarSuccessDefault(datar,
                                function(mensaje, data) {
                                    getListaViasISSCC_Mac = function() {
                                        return eval(data);
                                    }
                                    setMensaje("#mensajeISSCC_Mac", "Carga Completa", 2);
                                    funcionLLenado();
                                },
                                function(mensaje) {
                                    setMensaje("#mensajeISSCC_Mac", ".: Error Al cargar Vias, no se puede continuar :.", 3);
                                }, function(mensaje) {
                        });
                    }, function() {
                    }, function() {
                    }, true);
                },
                function(mensaje) {
                    setMensaje("#mensajeISSCC_Mac", ".: Error Al cargar Zonas, no se puede continuar :.", 3);
                }, function(mensaje) {
        });
    }, function() {
    }, function() {
    }, true);
}

function checkCambiaTieneRepresentanteISSCC_Mac() {
    if ($("#chkTipoSoliISSCC_Mac").is(":checked")) {
        $("#tabsISSCC_Mac").tabs({
            disabled: false
        });
        if (existeReprISSCC_Mac === true) {
            $("#tabsISSCC_Mac").tabs({
                disabled: [5]
            });
            $("#dialog-NuevoReprISSCC_Mac").dialog("open");
        }
    }
    else {
        $("#tabsISSCC_Mac").tabs({
            disabled: false
        });
        $("#tabsISSCC_Mac").tabs({
            disabled: [TAB_ISSCC_Mac.REPRESENTANTE]
        });
    }
}

function evaluarPaginaISSCC_Mac() {
    //EN SERVICIOS    
    if (!isNotVacio($("#txtDescServicioISSCC_Mac").val())) {
        $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.SERVICIOS);
        $("#txtIdServicioISSCC_Mac").focus();
        return "NO SE HA ELEGIDO SERVICIO";
    }

    if ($("#txtDescAreaResISSCC_Mac").val().length === 0) {
        $("#txtIdAreaResISSCC_Mac").focus();
        $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.SERVICIOS);
        return "INGRESE AREA RESPONSABLE";
    }

    if ($("#txtIdServicioISSCC_Mac").val() == SERVICIOS.VENTA_BASES) {
        if ($("#txtImporteISSCC_Mac").val().length === 0) {
            $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.COMPLEMENTARIOS);
            return "SELECCIONE LA BASE EN VENTA";
        }
    } else if($("#txtIdServicioISSCC_Mac").val() == SERVICIOS.LUCRO_CESANTE){
        if ($("#txtIdMotivoRecuperoISSCC_Mac").val().length === 0) {
            $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.COMPLEMENTARIOS);
            $("#txtIdMotivoRecuperoISSCC_Mac").focus();
            return "INGRESE MOTIVO DE RECUPERO";
        }
        if ($("#txtIdCategoriaRecuISSCC_Mac").val().length === 0) {
            $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.COMPLEMENTARIOS);
            $("#txtIdCategoriaRecuISSCC_Mac").focus();
            return "INGRESE CATEGOR\xCDA";
        }
        if ($("#txtVolCatRecuISSCC_Mac").val().length === 0) {
            $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.COMPLEMENTARIOS);
            $("#txtVolCatRecuISSCC_Mac").focus();
            return "INGRESE VOLUMEN";
        }
        if ($("#txtImporteCatRecuISSCC_Mac").val().length === 0) {
            $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.COMPLEMENTARIOS);
            $("#txtImporteCatRecuISSCC_Mac").focus();
            return "INGRESE IMPORTE";
        }
        if ($("#txtCantMesesCatRecuISSCC_Mac").val().length === 0) {
            $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.COMPLEMENTARIOS);
            $("#txtCantMesesCatRecuISSCC_Mac").focus();
            return "INGRESE CANTIDAD DE MESES";
        }
    } else {
        if ($("#txtImporteISSCC_Mac").val().length === 0) {
            $("#txtImporteISSCC_Mac").focus();
            $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.SERVICIOS);
            return "INGRESE EL COSTO DEL SERVICIO";
        }
    }

    if ($("#txtImporteISSCC_Mac").val() !== $("#txtHCostoISSCC_Mac").val()) {
        $("#txtImporteISSCC_Mac").focus();
        return "INGRESE EL COSTO DEL SERVICIO NUEVAMENTE";
    }

    //EN SOLICITANTE
    var compSoli = [];
    compSoli.push({
        id: "#txtDocSoliISSCC_Mac",
        descripcion: "NUM_DOC"
    });

    if ($("#txtIdTipoDocSoliISSCC_Mac").val() != 2) {
        compSoli.push({
            id: "#txtNombresSoliISSCC_Mac",
            descripcion: "NOMBRES"
        }, {
            id: "#txtApePatSoliISSCC_Mac",
            descripcion: "APELLIDO_PATERNO"
        }, {
            id: "#txtApeMatSoliISSCC_Mac",
            descripcion: "APELLIDO_MATERNO"
        });
    } else {
        compSoli.push({
            id: "#txtRazSocialSoliISSCC_Mac",
            descripcion: "RAZON_SOCIAL"
        });
        if ($("#txtEstablecimientoSoliISSCC_Mac").is(":disabled") !== true)
        {
            compSoli.push({
                id: "#txtEstablecimientoSoliISSCC_Mac",
                descripcion: "ESTABLECIMIENTO"
            });
        }
    }

    var mensajeSoli = evaluarCamposVacios(compSoli);
    if ($.trim(mensajeSoli).length !== 0) {
        $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.SOLICITANTE);
        return "CAMPOS FALTANTES EN SOLICITANTE: " + mensajeSoli;
    }

    if ($("#txtIdTipoDocSoliISSCC_Mac").val() == 2) {
        if (!$("#chkTipoSoliISSCC_Mac").is(":checked")) {
            $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.SOLICITANTE);
            return "SOLICITANTE: EL SOLICITANTE NO ES PERSONA NATURAL, NECESITA INGRESAR EL REPRESENTANTE";
        }
    }

    if (isNotVacio($("#txtEmailSolISSCC_Mac").val())) {
        if (!valida_email($("#txtEmailSolISSCC_Mac").val())) {
            var salida = "";
            salida = salida + "CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
            $("#txtEmailSolISSCC_Mac").focus();
            return "" + salida;
        }
    }

    if ($.trim(evaluarCamposVacios([{
            id: "#txtDirSoliISSCC_Mac",
            descripcion: "DIRECCI&Oacute;N"
        }])).length !== 0) {
        $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.SOLICITANTE);
        $("#txtIdProvinciaSoliISSCC_Mac").val();
        return "CAMPOS FALTANTES EN SOLICITANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
    }

    //EN REPRESENTANTE        
    if ($("#chkTipoSoliISSCC_Mac").is(":checked")) {
        if ($.trim(evaluarCamposVacios([{
                id: "#txtDirReprISSCC_Mac",
                descripcion: "DIRECCION"
            }])).length !== 0) {
            return "CAMPOS FALTANTES EN REPRESENTANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
        }

        if (isNotVacio($("#txtEmailReprISSCC_Mac").val())) {
            if (!valida_email($("#txtEmailReprISSCC_Mac").val())) {
                var salida = "";
                salida = salida + "CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
                $("#txtEmailReprISSCC_Mac").focus();
                return "" + salida;
            }
        }

        var compRepr = [
            {
                id: "#txtIdTipoDocReprISSCC_Mac",
                descripcion: "TIPO_DOCUMENTO"
            },
            {
                id: "#txtDocReprISSCC_Mac",
                descripcion: "NUM_DOC"
            },
            {
                id: "#txtNombresReprISSCC_Mac",
                descripcion: "NOMBRES"
            },
            {
                id: "#txtApePatReprISSCC_Mac",
                descripcion: "APELLIDO_PATERNO"
            },
            {
                id: "#txtApeMatReprISSCC_Mac",
                descripcion: "APELLIDO_MATERNO"
            },
            {
                id: "#txtDirReprISSCC_Mac",
                descripcion: "DIRECCI&Oacute;N"
            }];

        var mensajeRepr = evaluarCamposVacios(compRepr);
        if ($.trim(mensajeRepr).length !== 0) {
            $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.REPRESENTANTE);
            return "CAMPOS FALTANTES EN REPRESENTANTE: " + mensajeRepr;
        }
    }
      //EN PREDIO
    if ($.trim(evaluarCamposVacios([{
            id: "#txtDirPredISSCC_Mac",
            descripcion: "DIRECCI&Oacute;N"
        }])).length !== 0) {
        $("#tabsISSCC_Mac").tabs("option", "selected", TAB_ISSCC_Mac.PREDIO);
        $("#txtIdProvinciaPredISSCC_Mac").val();
        return "CAMPOS FALTANTES EN PREDIO: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
    }
    return "";
}

function getIdTipoSolicitanteISSCC_Mac() {
    var idTipoSolicitanteT;
    if ($("#chkTipoSoliISSCC_Mac").is(":checked")) {
        idTipoSolicitanteT = TIPO_SOLICITANTE.REPRESENTANTE;

    } else {
        idTipoSolicitanteT = TIPO_SOLICITANTE.TITULAR;
    }
    return idTipoSolicitanteT;
}

function getDataFromServiciosISSCC_Mac() {
    var list = [{
            numServicio: $("#txtHIdServicioISSCC_Mac").val(),
            cantidad: 1,
            costo: $("#txtHCostoISSCC_Mac").val()
        }];
    return list;
}

function getDataRecupero_ISSCC_Mac() {
    var recupero = {};
    recupero.idCategoria = $("#txtIdCategoriaRecuISSCC_Mac" ).val();
    recupero.importe = Number($("#txtImporteCatRecuISSCC_Mac").val()).toString();
    recupero.volumen = Number($("#txtVolCatRecuISSCC_Mac").val()).toString();
    recupero.cantidadMeses = Number($("#txtCantMesesCatRecuISSCC_Mac").val()).toString();
    recupero.idMotivoRecuperoT = $("#txtIdMotivoRecuperoISSCC_Mac").val();
    recupero.idModalidadPagoT = MODALIDAD_PAGO_RECUPERO.GENER_COLAT;
    return recupero;
}

function guardarSolicitudServicioISSCC_Mac(formFactura, flagFactura) {

    var data = {};
    var arrayServicios = getDataFromServiciosISSCC_Mac();
    var objDatSoli = getDataFromSoliISSCC_Mac();
    var objDatRepr = getDataFromReprISSCC_Mac();
    var objDatPred = getDataFromPredISSCC_Mac();
    var objDatRecupero = getDataRecupero_ISSCC_Mac();
    data.idProvincia = usarProvDistrSuministroISSCC_Mac ? $("#txtIdProvinciaPredISSCC_Mac").val() : $("#txtHIdProvinciaSolicitudISSCC_Mac").val();
    data.idDistrito = usarProvDistrSuministroISSCC_Mac ? $("#txtIdDistritoPredISSCC_Mac").val() : $("#txtHIdDistritoSolicitudISSCC_Mac").val();
    data.idTipoSolicitanteT = getIdTipoSolicitanteISSCC_Mac();
    data.observacion = $("#txtObservacionISSCC_Mac").val();
    data.areaDerivar = $("#txtHIdAreaResISSCC_Mac").val();
    data.datosComplementariosSolicitante = objDatSoli;
    if ($("#chkTipoSoliISSCC_Mac").is(":checked")) {
        data.datosComplementariosRepresentante = objDatRepr;
    }
    data.datosComplementariosPredio = objDatPred;
    data.listaServicios = arrayServicios;
    data.numInscripcion = $("#txtHNumInscripcionISSCC_Mac").val();
    data.idBase = $("#txtHIdBaseISSCC_Mac").val();
    data.solicitudRecuperoConsumoIndebido = objDatRecupero;
    data.flagFactura = flagFactura;
    var exito = false;
    var url = "registrarSolicitudServicioConCosto.htm";
    ajaxGeneral(url, {
        datos: JSON.stringify(data)
    }, function() {
        $("#mensajeISSCC_Mac").html("<span class='lbinfo'>GUARDANDO...</span>");
        $("#btnAceptarISSCC_Mac").button("option", "disabled", true);
        $("#txtIdCorrZonalISSCC_Mac").attr("disabled", true);
        $("#txtNumInscripcionISSCC_Mac").attr("disabled", true);
        $("#txtNumSolAnteriorISSCC_Mac").attr("disabled", true);
        $("#btnBuscarXNumContratoISSCC_Mac").button("option", "disabled", true);
        $("#btnBuscarSuministroISSCC_Mac").button("option", "disabled", true);
        $("#btnBuscarSolAnteriorISSCC_Mac").button("option", "disabled", true);
        $("#btnSalirISSCC_Mac").button("option", "disabled", true);
        $("#txtHflagFacturaISSCC_Mac").val(flagFactura);
        if (formFactura) {
            adBotonesDialogPreguntarFacturaISSCC(false);
        }
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    exito = true;
                    adcoui("#btnImpSolISSCC_Mac", true);
                    adcoui("#btnImpRcbISSCC_Mac", !flagFactura);
                    var dataJSON = JSON.parse(data);
                    $("#txtNumSolISSCC_Mac").val(dataJSON.numSolicitud);
                    if (dataJSON.generaRecibo === true) {
                        adcoui("#btnImpRcbISSCC_Mac", !flagFactura);
                    }
                    $("#mensajeISSCC_Mac").html(mensaje);

                    $("#btnImpSolISSCC_Mac").focus();
                }, function(mensaje) {
            $("#mensajeISSCC_Mac").html(mensaje);
            $("#btnAceptarISSCC_Mac").focus();
        }, function(mensaje) {
            $("#mensajeISSCC_Mac").html(mensaje);
            $("#btnAceptarISSCC_Mac").focus();
        });
    },
            function(a, b, errorThrow) {
                $("#mensajeISSCC_Mac").html(errorThrow);
            },
            function() {
                if (formFactura) {
                    if (exito) {
                        $("#dialog-GuardarPreguntarFacturaISSCC_Mac").dialog("close");
                    } else {
                        adBotonesDialogPreguntarFacturaISSCC(true);
                    }
                }
                $("#btnAceptarISSCC_Mac").button("option", "disabled", exito);
                $("#btnBuscarXNumContratoISSCC_Mac").button("option", "disabled", exito);
                $("#btnBuscarSuministroISSCC_Mac").button("option", "disabled", exito);
                $("#btnBuscarSolAnteriorISSCC_Mac").button("option", "disabled", exito);
                $("#btnNuevoISSCC_Mac").button("option", "disabled", !exito);
                $("#btnSalirISSCC_Mac").button("option", "disabled", false);
            }
    );
}

function getDataFromPredISSCC_Mac() {
    var objDatComp = new Object();
    objDatComp.nombre = "";
    objDatComp.establecimiento = "";
    objDatComp.apeMat = "";
    objDatComp.apePat = "";
    objDatComp.tipoComp = "3";

    objDatComp.codigo = "";
    objDatComp.dir = $("#txtDirPredISSCC_Mac").val();
    objDatComp.dist = $("#txtIdDistritoPredISSCC_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaPredISSCC_Mac").val();
    objDatComp.tipoDoc = "";
    objDatComp.lote = $("#txtLotePredISSCC_Mac").val();
    objDatComp.mzn = $("#txtMznPredISSCC_Mac").val();
    objDatComp.numMun = $("#txtNumeroPredISSCC_Mac").val();
    objDatComp.numVia = $("#txtNumViaPredISSCC_Mac").val();
    objDatComp.numZona = $("#txtNumZonaPredISSCC_Mac").val();
    objDatComp.telcel = "";
    objDatComp.telfijo = "";
    objDatComp.email = "";
    objDatComp.ref = $("#txtRefDirPredISSCC_Mac").val();
    return objDatComp;
}

function getDataFromSoliISSCC_Mac() {
    var objDatComp = {};
    if ($("#txtIdTipoDocSoliISSCC_Mac").val() == 2) {
        objDatComp.nombre = $("#txtRazSocialSoliISSCC_Mac").val();
        objDatComp.establecimiento = $("#txtEstablecimientoSoliISSCC_Mac").val();
        objDatComp.apeMat = "";
        objDatComp.apePat = "";
    } else {
        objDatComp.nombre = $("#txtNombresSoliISSCC_Mac").val();
        objDatComp.apeMat = $("#txtApeMatSoliISSCC_Mac").val();
        objDatComp.apePat = $("#txtApePatSoliISSCC_Mac").val();
        objDatComp.establecimiento = "";
    }
    objDatComp.apeMat = $("#txtApeMatSoliISSCC_Mac").val();
    objDatComp.apePat = $("#txtApePatSoliISSCC_Mac").val();
    objDatComp.codigo = $("#txtDocSoliISSCC_Mac").val();
    objDatComp.dir = $("#txtDirSoliISSCC_Mac").val();
    objDatComp.dist = $("#txtIdDistritoSoliISSCC_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaSoliISSCC_Mac").val();
    objDatComp.tipoComp = "1";
    objDatComp.tipoDoc = $("#txtIdTipoDocSoliISSCC_Mac").val();
    objDatComp.lote = $("#txtLoteSoliISSCC_Mac").val();
    objDatComp.mzn = $("#txtMznSoliISSCC_Mac").val();
    objDatComp.numMun = $("#txtNumeroSoliISSCC_Mac").val();
    objDatComp.numVia = $("#txtNumViaSoliISSCC_Mac").val();
    objDatComp.numZona = $("#txtNumZonaSoliISSCC_Mac").val();
    objDatComp.telcel = $("#txtTelCellSoliISSCC_Mac").val();
    objDatComp.telfijo = $("#txtTelFijoSoliISSCC_Mac").val();
    objDatComp.email = $("#txtEmailSolISSCC_Mac").val();
    objDatComp.ref = $("#txtRefDirSoliISSCC_Mac").val();
    return objDatComp;
}

function getDataFromReprISSCC_Mac() {
    var objDatComp = {};
    objDatComp.apeMat = $("#txtApeMatReprISSCC_Mac").val();
    objDatComp.apePat = $("#txtApePatReprISSCC_Mac").val();
    objDatComp.codigo = $("#txtDocReprISSCC_Mac").val();
    objDatComp.dir = $("#txtDirReprISSCC_Mac").val();
    objDatComp.dist = $("#txtIdDistritoReprISSCC_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaReprISSCC_Mac").val();
    objDatComp.tipoComp = "2";
    objDatComp.tipoDoc = $("#txtIdTipoDocReprISSCC_Mac").val();
    objDatComp.lote = $("#txtLoteReprISSCC_Mac").val();
    objDatComp.mzn = $("#txtMznReprISSCC_Mac").val();
    objDatComp.nombre = $("#txtNombresReprISSCC_Mac").val();
    objDatComp.numMun = $("#txtNumeroReprISSCC_Mac").val();
    objDatComp.numVia = $("#txtNumViaReprISSCC_Mac").val();
    objDatComp.numZona = $("#txtNumZonaReprISSCC_Mac").val();
    objDatComp.telcel = $("#txtTelCellReprISSCC_Mac").val();
    objDatComp.telfijo = $("#txtTelFijoReprISSCC_Mac").val();
    objDatComp.email = $("#txtEmailReprISSCC_Mac").val();
    objDatComp.ref = $("#txtRefDirReprISSCC_Mac").val();
    return objDatComp;
}
//
function buscarSuministroISSCC_Mac() {
    var exito = false;
    ajaxGeneral("obtenerDatosSuministro.htm", {
        numInscripcion: $("#txtNumInscripcionISSCC_Mac").val()
    },
    function() {
        $("#btnBuscarSuministroISSCC_Mac").button("option", "disabled", true);
        $("#btnAceptarISSCC_Mac").button("option", "disabled", true);
        $("#btnSalirISSCC_Mac").button("option", "disabled", true);
        setMensaje("#mensajeISSCC_Mac", "BUSCANDO SUMINISTRO...", 1);
    },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(mensaje, datar) {
                            var data = JSON.parse(datar);
                            reiniciarFormISSCC_Mac();
                            cargaDatosFromSuministroISSCC_Mac(data);
                            setMensaje("#mensajeISSCC_Mac", mensaje, 0);
                            exito = true;
                            $("#txtIdServicioISSCC_Mac").focus();
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSCC_Mac", mensaje, 0);
                            $("#txtNumInscripcionISSCC_Mac").focus();
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSCC_Mac", mensaje, 0);
                            $("#txtNumInscripcionISSCC_Mac").focus();
                        });
            },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISSCC_Mac", errorThrow, 0);
            },
            function() {
                $("#btnBuscarSuministroISSCC_Mac").button("option", "disabled", exito);
                $("#txtNumInscripcionISSCC_Mac").attr("disabled", exito);
                $("#btnNuevoISSCC_Mac").button("option", "disabled", !exito);
                $("#btnAceptarISSCC_Mac").button("option", "disabled", false);
                $("#btnSalirISSCC_Mac").button("option", "disabled", false);
            }
    );
}

function cargaDatosFromSuministroISSCC_Mac(data) {
    var numInscripcion = data.numInscripcion;
    $("#txtNumInscripcionISSCC_Mac").val(numInscripcion);
    $("#txtHNumInscripcionISSCC_Mac").val(numInscripcion);
    $("#txtNumInscripcionISSCC_Mac").attr("disabled", true);
    $("#btnNuevoISSCC_Mac").button("option", "disabled", false);

    var dataTitular = data.titular;    
    dataTitular.descEstablecimiento = data.descripcionEstablecimientoCliente;
    //var dataPredio = data.direccionPredio;
    var dataDireccionTitular = data.direccionTitular;
    llenaCamposSoliISSCC_Mac(dataTitular, dataDireccionTitular);
     llenarDatosPredio_ISSCC_Mac(data.direccionPredio);
    dhTabs("#tabsISSCC_Mac", [TAB_ISSCC_Mac.REPRESENTANTE,TAB_ISSCC_Mac.COMPLEMENTARIOS]);
}

function llenaCamposSoliISSCC_Mac(dataTitular, dataDireccionTitular) {

    $("#txtDocSoliISSCC_Mac").val(dataTitular.tbClientePK.idCliente);
    asignarValorAC("#txtIdTipoDocSoliISSCC_Mac", "#txtDescTipoDocSoliISSCC_Mac", dataTitular.tbClientePK.idTipoDocumentoT);
    if (dataTitular.tbClientePK.idTipoDocumentoT === TIPO_DOCUMENTO.RUC) {
        $("#txtRazSocialSoliISSCC_Mac").val(dataTitular.nombreCompletoCliente);
        $("#txtEstablecimientoSoliISSCC_Mac").val(dataTitular.descEstablecimiento);
    }
    else {
        $("#txtNombresSoliISSCC_Mac").val(dataTitular.nombreCliente);
        $("#txtApePatSoliISSCC_Mac").val(dataTitular.apellidoPaterno);
        $("#txtApeMatSoliISSCC_Mac").val(dataTitular.apellidoMaterno);
    }

    $("#txtTelCellSoliISSCC_Mac").val(dataTitular.celularCliente);
    $("#txtTelFijoSoliISSCC_Mac").val(dataTitular.telefonoCliente);
    $("#txtEmailSolISSCC_Mac").val(dataTitular.emailCliente);    
    
    $("#txtIdProvinciaSoliISSCC_Mac").val(dataDireccionTitular.idProvincia);
    $("#txtDescProvinciaSoliISSCC_Mac").val(dataDireccionTitular.descProvincia);
    $("#txtIdDistritoSoliISSCC_Mac").val(dataDireccionTitular.idDistrito);
    $("#txtDescDistritoSoliISSCC_Mac").val(dataDireccionTitular.descDistrito);
    $("#txtNumZonaSoliISSCC_Mac").val(dataDireccionTitular.numZona);
    $("#txtTipoZonaSoliISSCC_Mac").val(dataDireccionTitular.tipoZona);
    $("#txtDescZonaSoliISSCC_Mac").val(dataDireccionTitular.descZona);
    $("#txtNumViaSoliISSCC_Mac").val(dataDireccionTitular.numVia);
    $("#txtTipoViaSoliISSCC_Mac").val(dataDireccionTitular.tipoVia);
    $("#txtDescViaSoliISSCC_Mac").val(dataDireccionTitular.descVia);
    $("#txtMznSoliISSCC_Mac").val(dataDireccionTitular.manzana);
    $("#txtLoteSoliISSCC_Mac").val(dataDireccionTitular.lote == "0" ? "" : dataDireccionTitular.lote);
    $("#txtNumeroSoliISSCC_Mac").val(dataDireccionTitular.numero == "0" ? "" : dataDireccionTitular.numero);
    $("#txtRefDirSoliISSCC_Mac").val(dataDireccionTitular.referencia);
    $("#txtDirSoliISSCC_Mac").val(dataDireccionTitular.direccionCompleta);

    verificarTipoDocCliente(dataTitular.tbClientePK.idTipoDocumentoT, "#txtDocSoliISSCC_Mac", ".trPersonaSoliISSCC_Mac", ".trInstitucionSoliISSCC_Mac");

    $(".clDatCliSoliISSCC_Mac").attr("disabled", false);
    adcoui("#btnAceptarDirSoliISSCC_Mac", true);
    $(".clDocCliSoliISSCC_Mac").attr("disabled", true);
    $(".clCliSoliISSCC_Mac").attr("disabled", true);
    $("#btnBuscarClienteSoliISSCC_Mac").button("option", "disabled", true);
}

function actualizarMontosISSCC_Mac() {
    var importe = Number(0);
    var igvH = $("#txtHIGVISSCC_Mac").val();
    var imp = $("#txtImporteISSCC_Mac").val();
    var red = "#txtRedondeoISSCC_Mac";
    var tot = "#txtTotalISSCC_Mac";
    var igv = "#txtIGVISSCC_Mac";

    $("#txtHCostoISSCC_Mac").val(imp);
    igvH = Number(igvH);
    importe = Number(redondea(imp, 2));
    var montos = getMontosCalculados(importe, igvH);

    //    $(imp).val(montos.importeR);
    $(igv).val(montos.igvR);
    $(red).val(montos.redondeo);
    $(tot).val(montos.total);
}

function llenarDatosPredio_ISSCC_Mac(direccionPredio) {
    $(".clPDDepPredISSCC_Mac").attr("disabled", true);
    $("#chkMismaProvDistPredISSCC_Mac").attr("disabled", true);
    $("#txtIdProvinciaPredISSCC_Mac").val(direccionPredio.idProvincia);
    $("#txtDescProvinciaPredISSCC_Mac").val(direccionPredio.descProvincia);
    $("#txtIdDistritoPredISSCC_Mac").val(direccionPredio.idDistrito);
    $("#txtDescDistritoPredISSCC_Mac").val(direccionPredio.descDistrito);
    $("#txtNumZonaPredISSCC_Mac").val(direccionPredio.numZona);
    $("#txtTipoZonaPredISSCC_Mac").val(direccionPredio.tipoZona);
    $("#txtDescZonaPredISSCC_Mac").val(direccionPredio.descZona);
    $("#txtNumViaPredISSCC_Mac").val(direccionPredio.numVia);
    $("#txtTipoViaPredISSCC_Mac").val(direccionPredio.tipoVia);
    $("#txtDescViaPredISSCC_Mac").val(direccionPredio.descVia);
    $("#txtMznPredISSCC_Mac").val(direccionPredio.manzana);
    $("#txtLotePredISSCC_Mac").val(direccionPredio.lote);
    $("#txtNumeroPredISSCC_Mac").val(direccionPredio.numero);
    $("#txtRefDirPredISSCC_Mac").val(direccionPredio.referencia);
    $("#txtDirPredISSCC_Mac").val(direccionPredio.direccionCompleta);
    $("#btnAceptarDirPredISSCC_Mac").button("option", "disabled", true);
    //cambiamos mensaje de lugar de registro de solicitud
    if (direccionPredio.idProvincia != $("#txtHIdProvinciaSolicitudISSCC_Mac").val() || direccionPredio.idDistrito != $("#txtHIdDistritoSolicitudISSCC_Mac").val()) {
        usarProvDistrSuministroISSCC_Mac = true;
        $("#txtLugarSolISSCC_Mac").html("AL SELECCIONAR SUMINISTRO, LA <strong>SOLICITUD SE REGISTRAR&Aacute; EN " + direccionPredio.descProvincia + " - " + direccionPredio.descDistrito + "</strong>");
    }
}

function crearDialogFactura_ISSCC() {
    crearDialog({
        div: "#dialog-GuardarPreguntarFacturaISSCC_Mac",
        escape: true,
        titulo: "SOLICITUD DE SERVICIO CON COSTO",
        funcionOpen: null,
        ancho: 480,
        alto: 200,
        contenido: "<center>EL SOLICITANTE ES PERSONA JUR&Iacute;DICA, </BR> &#191; DESEA GUARDAR LA SOLICITUD DE SERVICIO CON COSTO? &#191; QU\xC9 DOCUMENTO DESEA EMITIR: RECIBO COLATERAL O SOLICITAR FACTURA ELECTR&Oacute;NICA?</BR></BR><label id='lblMensajePreguntaFacturaISSCC'></label></center>",
        botones: [
            {
                text: "SI, RECIBO COLATERAL",
                click: function () {
                    guardarSolicitudServicioISSCC_Mac(true, false);
                }
            },
            {
                text: "SI, SOLICITAR FACTURA ELECTRONICA",
                click: function () {
                    guardarSolicitudServicioISSCC_Mac(true, true);
                }
            }, {
                text: "NO, CANCELAR",
                click: function () {
                    $("#dialog-GuardarPreguntarFacturaISSCC_Mac").dialog('close');
                }
            }
        ],
        funcionClose: function() {
            adBotonesDialogPreguntarFacturaISSCC(true);
        }
    });
}

function adBotonesDialogPreguntarFacturaISSCC(modo) {
    adButtonDialog({
        dialog: "#dialog-GuardarPreguntarFacturaISSCC_Mac",
        buttonText: "SI, RECIBO COLATERAL",
        habilitado: modo
    });
    adButtonDialog({
        dialog: "#dialog-GuardarPreguntarFacturaISSCC_Mac",
        buttonText: "SI, SOLICITAR FACTURA ELECTRONICA",
        habilitado: modo
    });
    adButtonDialog({
        dialog: "#dialog-GuardarPreguntarFacturaISSCC_Mac",
        buttonText: "NO, CANCELAR",
        habilitado: modo
    });
}