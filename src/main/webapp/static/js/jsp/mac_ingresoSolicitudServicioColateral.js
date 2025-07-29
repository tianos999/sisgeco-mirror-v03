var dataReprISSC_Mac;
var existeReprISSC_Mac = false;
var txtCantActISSC_Mac = "txtCantColISSC_Mac";
var listaAsientoServicioValidadoLocalISSC_Mac = [];
var usarProvDistrSuministroISSC_Mac = false;
var TAB_ISSC_Mac = {
    SERVICIOS: 0,
    SOLICITANTE: 1,
    REPRESENTANTE: 2,
    PREDIO: 3,
    COMPLEMENTARIOS: 4
};
function inicia_ISSC_Mac() {
    dataReprISSC_Mac = null;
    existeReprISSC_Mac = false;
    crearComponentesISSC_Mac();
    asignarEventosISSC_Mac();
    cargaDatosInicioISSC_Mac();
    iniciarISSC_Mac();  
    crearDialogFactura_ISSC();
}

function crearComponentesISSC_Mac() {
    $("#btnNuevoISSC_Mac").button();
    $("#btnAceptarISSC_Mac").button();
    $("#btnImpSolISSC_Mac").button();
    $("#btnSalirISSC_Mac").button();
    $("#btnImpRcbISSC_Mac").button();
    $("#btnAddServicioISSC_Mac").button();
    $("#btnBuscarSuministroISSC_Mac").button();
    $("#btnBuscarClienteSoliISSC_Mac").button();
    $("#btnBuscarClienteReprISSC_Mac").button();
    $("#btnAceptarDirSoliISSC_Mac").button();
    $("#btnAceptarDirReprISSC_Mac").button();
    $("#btnAceptarDirPredISSC_Mac").button();

    estilizaBoton("#btnNuevoISSC_Mac", BTN.NUEVO);
    estilizaBoton("#btnAceptarISSC_Mac", BTN.GUARDAR);
    estilizaBoton("#btnAddServicioISSC_Mac", BTN.AGREGAR);
    estilizaBoton("#btnImpSolISSC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnImpRcbISSC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnSalirISSC_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnBuscarSuministroISSC_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteSoliISSC_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteReprISSC_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAceptarDirSoliISSC_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnAceptarDirReprISSC_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnAceptarDirPredISSC_Mac", BTN.ACEPTAR);

    $('#tabsISSC_Mac').crearTabs({
        selects: []
    });

    crearDialogMensajeConfirmacion("#dialog-BuscarSuministroISSC_Mac", null,
            function() {
                buscarSuministroISSC_Mac();
            },
            null, '\u00BFDESEA CARGAR SUMINISTRO? EL BUSCAR EL SUMINISTRO IMPLICA DESHACER LOS CAMBIOS REALIZADOS EN LA SOLICITUD ACTUAL.', 340);

    crearDialogMensajeConfirmacion("#dialog-NuevoISSC_Mac", null,
            function() {
                reiniciarFormISSC_Mac();
            },
            null, '\u00BFDESEA REALIZAR UNA NUEVA SOLICITUD DE SERVICIO?');

    crearDialogMensajeConfirmacion("#dialog-NuevoReprISSC_Mac", null, function() {
        llenaCamposReprISSC_Mac(null);
    }, null, '\u00BFSE ENCONTR&Oacute; UN REPRESENTANTE, DESEA CARGARLO O ASIGNAR UN NUEVO REPRESENTANTE?', null, null, "CARGAR", "ASIGNAR");

    crearDialogMensajeConfirmacion("#dialog-GuardarISSC_Mac", null,
            function() {
                guardarSolicitudServicioISSC_Mac(false, false);
            },
            null, '\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO COLATERAL ?');

    crearDialogMensajeConfirmacion("#dialog-CancelarISSC_Mac", null,
            function() {
                cargaDinamicoComercial($("#idFlujoISSC_Mac").val(), "atras", "#ingresarSolicitudServicioColateralPadre");
            },
            null, '\u00BFDESEA TERMINAR EL REGISTRO DE LA SOLICITUD DE SERVICIO COLATERAL ?');

    limitarCajaTexto("#txtObservacionISSC_Mac", 400);
    limitarCajaTexto("#txtRefDirSoliISSC_Mac", 100);
    limitarCajaTexto("#txtRefDirReprISSC_Mac", 100);

    cargaDatosCliente(getListaTipoDocISSC_Mac(), "#txtIdTipoDocSoliISSC_Mac", "#txtDescTipoDocSoliISSC_Mac", "#txtDocSoliISSC_Mac", "#btnBuscarClienteSoliISSC_Mac", "#mensajeISSC_Mac", ".clDocCliSoliISSC_Mac", ".clDatCliSoliISSC_Mac",
            function() {
                $("#btnAceptarDirSoliISSC_Mac").button("option", "disabled", true);
                $("#txtIdDistritoSoliISSC_Mac").autocomplete("destroy");
                $("#txtEstablecimientoSoliISSC_Mac").attr("disabled", true);
            },
            function(cliente, tipoDoc) {
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellSoliISSC_Mac").val(cliente.celularCliente);
                $("#txtTelFijoSoliISSC_Mac").val(cliente.telefonoCliente);
                $("#txtIdProvinciaSoliISSC_Mac").val(dir.idProvincia);
                $("#txtDescProvinciaSoliISSC_Mac").val(dir.descProvincia);
                $("#txtIdDistritoSoliISSC_Mac").val(dir.idDistrito);
                $("#txtDescDistritoSoliISSC_Mac").val(dir.descDistrito);
                $("#txtNumZonaSoliISSC_Mac").val(dir.numZona);
                $("#txtTipoZonaSoliISSC_Mac").val(dir.tipoZona);
                $("#txtDescZonaSoliISSC_Mac").val(dir.descZona);
                $("#txtNumViaSoliISSC_Mac").val(dir.numVia);
                $("#txtTipoViaSoliISSC_Mac").val(dir.tipoVia);
                $("#txtDescViaSoliISSC_Mac").val(dir.descVia);
                $("#txtMznSoliISSC_Mac").val(dir.manzana);
                $("#txtLoteSoliISSC_Mac").val(dir.lote == "0" ? "" : dir.lote);
                $("#txtNumeroSoliISSC_Mac").val(dir.numero == "0" ? "" : dir.numero);
                $("#txtRefDirSoliISSC_Mac").val(dir.referencia);
                $("#txtDirSoliISSC_Mac").val(dir.direccionCompleta);
                if (tipoDoc == 2) {
                    $("#txtRazSocialSoliISSC_Mac").val(cliente.nombreCliente);
                    $("#txtEstablecimientoSoliISSC_Mac").removeAttr("disabled");
                    $("#txtEstablecimientoSoliISSC_Mac").removeAttr("readonly");
                    saltoSiguiente("#txtEstablecimientoSoliISSC_Mac", "#chkUInidadInmoliariaSoliISSC_Mac");
                    $("#txtEstablecimientoSoliISSC_Mac").focus();
                }
                else {
                    $("#txtNombresSoliISSC_Mac").val(cliente.nombreCliente);
                    $("#txtApePatSoliISSC_Mac").val(cliente.apellidoPaterno);
                    $("#txtApeMatSoliISSC_Mac").val(cliente.apellidoMaterno);
                    $("#chkUInidadInmoliariaSoliISSC_Mac").focus();
                }
            },
            function(tipoDoc) {
                $("#btnAceptarDirSoliISSC_Mac").button("option", "disabled", false);
                var estado = tipoDoc == 2;
                $("#txtNombresSoliISSC_Mac").attr("disabled", estado);
                $("#txtApePatSoliISSC_Mac").attr("disabled", estado);
                $("#txtApeMatSoliISSC_Mac").attr("disabled", estado);
                $("#txtRazSocialSoliISSC_Mac").attr("disabled", !estado);
                $("#txtEstablecimientoSoliISSC_Mac").attr("disabled", true);
                if (estado) {
                    saltoSiguiente("#txtEstablecimientoSoliISSC_Mac", "#txtTelCellSoliISSC_Mac");
                    $("#txtRazSocialSoliISSC_Mac").focus();
                }
                else {
                    $("#txtNombresSoliISSC_Mac").focus();
                }
            }, ".trPersonaSoliISSC_Mac", ".trInstitucionSoliISSC_Mac");

    var arrListaTipoDocRepr = getListaTipoDocISSC_Mac();
    arrListaTipoDocRepr.splice(1, 1);

    cargaDatosCliente(arrListaTipoDocRepr, "#txtIdTipoDocReprISSC_Mac", "#txtDescTipoDocReprISSC_Mac", "#txtDocReprISSC_Mac", "#btnBuscarClienteReprISSC_Mac", "#mensajeISSC_Mac", ".clDocCliReprISSC_Mac", ".clDatCliReprISSC_Mac",
            function() {
                $("#btnAceptarDirReprISSC_Mac").button("option", "disabled", true);
                estilizaBoton("#btnAceptarDirReprISSC_Mac", BTN.ACEPTAR);
                $("#txtIdDistritoReprISSC_Mac").autocomplete("destroy");
            },
            function(cliente, tipoDoc) {
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellReprISSC_Mac").val(cliente.celularCliente);
                $("#txtTelFijoReprISSC_Mac").val(cliente.telefonoCliente);
                $("#txtIdProvinciaReprISSC_Mac").val(dir.idProvincia);
                $("#txtDescProvinciaReprISSC_Mac").val(dir.descProvincia);
                $("#txtIdDistritoReprISSC_Mac").val(dir.idDistrito);
                $("#txtDescDistritoReprISSC_Mac").val(dir.descDistrito);
                $("#txtNumZonaReprISSC_Mac").val(dir.numZona);
                $("#txtTipoZonaReprISSC_Mac").val(dir.tipoZona);
                $("#txtDescZonaReprISSC_Mac").val(dir.descZona);
                $("#txtNumViaReprISSC_Mac").val(dir.numVia);
                $("#txtTipoViaReprISSC_Mac").val(dir.tipoVia);
                $("#txtDescViaReprISSC_Mac").val(dir.descVia);
                $("#txtMznReprISSC_Mac").val(dir.manzana);
                $("#txtLoteReprISSC_Mac").val(dir.lote == "0" ? "" : dir.lote);
                $("#txtNumeroReprISSC_Mac").val(dir.numero == "0" ? "" : dir.numero);
                $("#txtRefDirReprISSC_Mac").val(dir.referencia);
                $("#txtDirReprISSC_Mac").val(dir.direccionCompleta);
                if (tipoDoc == 2) {
                    $("#txtRazSocialReprISSC_Mac").val(cliente.nombreCliente);
                }
                else {
                    $("#txtNombresReprISSC_Mac").val(cliente.nombreCliente);
                    $("#txtApePatReprISSC_Mac").val(cliente.apellidoPaterno);
                    $("#txtApeMatReprISSC_Mac").val(cliente.apellidoMaterno);
                }
            },
            function(tipoDoc) {
                $("#btnAceptarDirReprISSC_Mac").button("option", "disabled", false);
                var estado = tipoDoc == 2;
                $("#txtNombresReprISSC_Mac").attr("disabled", false);
                $("#txtApePatReprISSC_Mac").attr("disabled", false);
                $("#txtApeMatReprISSC_Mac").attr("disabled", false);
                $("#txtNombresReprISSC_Mac").focus();
            }
    );

    crearTablaISSC_Mac();
    crearTablaActividadesISSC_Mac();

}

function asignarEventosISSC_Mac() {
    saltoSiguiente("#txtCantServicioISSC_Mac", "#btnAddServicioISSC_Mac");
    saltoSiguiente("#txtNumInscripcionISSC_Mac", "#btnBuscarSuministroISSC_Mac", 'num');
    saltoSiguiente("#txtObservacionISSC_Mac", "#txtImporteISSC_Mac", 'car');

    // solicitante
    saltoSiguiente("#txtNombresSoliISSC_Mac", "#txtApePatSoliISSC_Mac", 'car');
    saltoSiguiente("#txtApePatSoliISSC_Mac", "#txtApeMatSoliISSC_Mac", 'car');
    saltoSiguiente("#txtApeMatSoliISSC_Mac", "#txtTelCellSoliISSC_Mac", 'car');
    saltoSiguiente("#txtRazSocialSoliISSC_Mac", "#txtTelCellSoliISSC_Mac", 'car');
    saltoSiguiente("#txtTelCellSoliISSC_Mac", "#txtTelFijoSoliISSC_Mac", 'car');
    saltoSiguiente("#txtTelFijoSoliISSC_Mac", "#txtEmailSolISSC_Mac", 'car');
    saltoSiguiente("#txtEmailSolISSC_Mac", "#txtIdProvinciaSoliISSC_Mac", null, null, function() {
        if (isNotVacio($("#txtEmailSolISSC_Mac").val())) {
            if (!valida_email($("#txtEmailSolISSC_Mac").val())) {
                $("#lblMsjeEmailSolISSC_Mac").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailSolISSC_Mac").focus();
                return;
            } else {
                $("#lblMsjeEmailSolISSC_Mac").html("");
            }
        }
    });
    saltoSiguiente("#txtMznSoliISSC_Mac", "#txtLoteSoliISSC_Mac", 'car');
    saltoSiguiente("#txtLoteSoliISSC_Mac", "#txtNumeroSoliISSC_Mac", 'car', null, function() {
        var texto = $('#txtLoteSoliISSC_Mac').val();
        if (texto.length == 1) {
            if (!isNaN(texto)) {
                if (texto > 0)
                    $('#txtLoteSoliISSC_Mac').val('0' + texto);
                else
                    $('#txtLoteSoliISSC_Mac').val('');
            }
        }
    });
    saltoSiguiente("#txtNumeroSoliISSC_Mac", "#txtRefDirSoliISSC_Mac");
    saltoSiguiente("#txtRefDirSoliISSC_Mac", "#btnAceptarDirSoliISSC_Mac", 'car');

    //representante
    saltoSiguiente("#txtNombresReprISSC_Mac", "#txtApePatReprISSC_Mac", 'car');
    saltoSiguiente("#txtApePatReprISSC_Mac", "#txtApeMatReprISSC_Mac", 'car');
    saltoSiguiente("#txtApeMatReprISSC_Mac", "#txtTelCellReprISSC_Mac", 'car');
    saltoSiguiente("#txtTelCellReprISSC_Mac", "#txtTelFijoReprISSC_Mac", 'car');
    saltoSiguiente("#txtTelFijoReprISSC_Mac", "#txtEmailReprISSC_Mac", 'car');
    saltoSiguiente("#txtEmailReprISSC_Mac", "#txtIdProvinciaReprISSC_Mac", 'car', null, function() {
        if (isNotVacio($("#txtEmailReprISSC_Mac").val())) {
            if (!valida_email($("#txtEmailReprISSC_Mac").val())) {
                $("#lblMsjeEmailReprISSC_Mac").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailReprISSC_Mac").focus();
                return;
            } else {
                $("#lblMsjeEmailReprISSC_Mac").html("");
            }
        }
    });
    saltoSiguiente("#txtLoteReprISSC_Mac", "#txtNumeroReprISSC_Mac", 'car');
    saltoSiguiente("#txtNumeroReprISSC_Mac", "#txtRefDirReprISSC_Mac");
    saltoSiguiente("#txtRefDirReprISSC_Mac", "#btnAceptarDirReprISSC_Mac", 'car');

    //    registrarFechasDependientes("txt_fecha_vencimiento_ISSC_Mac",null, null,null ,null, false);

    buscaEscogeSuministro({
        input: "#txtNumInscripcionISSC_Mac",
        btn: "#btnBuscarSuministroISSC_Mac"
    });

    $("#btnAddServicioISSC_Mac").click(function() {
        var selected = $("#txtIdServicioISSC_Mac").val();
        if (selected.length == 0) {
            setMensaje("#mensajeISSC_Mac", "INGRESE EL SERVICIO", MSG.FRACASO);
            $("#txtIdServicioISSC_Mac").focus();
            return;
        }
        addServicioISSC_Mac(selected);
        adcoui("#btnAddServicioISSC_Mac", false);
        obtenerActividadesISSC_Mac(selected);
    });

    $("#btnImpRcbISSC_Mac").click(function() {
        var numSolicitud = $("#txtNumSolISSC_Mac").val();
        if (numSolicitud.length === 0) {
            setMensaje("#mensajeISSC_Mac", "NO HAY RECIBO POR IMPRIMIR", MSG.INFO2);
            return;
        }
        setMensaje("#mensajeISSC_Mac", "", MSG.INFO2);
        if ($("#txtHflagFacturaISSC_Mac").val() == 'true') {
//            $.download('GenerarRep_Mac_Comprobante_NumSolitud.htm', 'filename=reporte&format=pdf&nro_solicitud=' + numSolicitud, "btnImpRcbISSC_Mac", "mensajeISSC_Mac", "GENERANDO COMPROBANTE", "COMPROBANTE GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR COMPROBANTE");
        } else {
            $.download('GenerarRep_Mac_Recibo_Solitud.htm', 'filename=reporte&format=pdf&nro_solicitud=' + numSolicitud, "btnImpRcbISSC_Mac", "mensajeISSC_Mac", "GENERANDO RECIBO", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
        }
        

    });

    $("#chkTipoSoliISSC_Mac").change(function() {
        checkCambiaTieneRepresentanteISSC_Mac();
    });

    $("#btnBuscarSuministroISSC_Mac").click(function() {
        $("#txtNumInscripcionISSC_Mac").val($.trim($("#txtNumInscripcionISSC_Mac").val()));
        if ($("#txtNumInscripcionISSC_Mac").val().length == 0 || !isNumeric($("#txtNumInscripcionISSC_Mac").val())) {
            $("#txtNumInscripcionISSC_Mac").focus();
            setMensaje("#mensajeISSC_Mac", "SOLO N&Uacute;MEROS EN EL CAMPO SUMINISTRO", 3);
            return;
        }
        $("#dialog-BuscarSuministroISSC_Mac").dialog("open");
    });

    $("#btnAceptarDirSoliISSC_Mac").click(function() {
        var comp = [{
                id: "#txtNumZonaSoliISSC_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaSoliISSC_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSC_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN SOLICITANTE: " + mensaje + "</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaSoliISSC_Mac").val(), $("#txtDescZonaSoliISSC_Mac").val(), $("#txtTipoViaSoliISSC_Mac").val(),
                    $("#txtDescViaSoliISSC_Mac").val(), $("#txtMznSoliISSC_Mac").val(), $("#txtLoteSoliISSC_Mac").val(), $("#txtNumeroSoliISSC_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSC_Mac").html("<span class='lbFracaso'>EN SOLICITANTE,  " + rptaDir.error + "</span>");
                $("#txtDirSoliISSC_Mac").val("");
                gotoHead();
            }
            else {
                if (rptaDir.dir != null) {
                    $("#mensajeISSC_Mac").html("");
                    $("#txtDirSoliISSC_Mac").val(rptaDir.dir);
                }
            }
        }
    });
    
    $("#btnAceptarDirPredISSC_Mac").click(function() {
        var comp = [{
                id: "#txtIdProvinciaPredISSC_Mac",
                descripcion: "PROVINCIA"
            }, {
                id: "#txtIdDistritoPredISSC_Mac",
                descripcion: "DISTRITO"
            }, {
                id: "#txtNumZonaPredISSC_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaPredISSC_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSC_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN PREDIO: " + mensaje + "</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaPredISSC_Mac").val(), $("#txtDescZonaPredISSC_Mac").val(), $("#txtTipoViaPredISSC_Mac").val(),
                    $("#txtDescViaPredISSC_Mac").val(), $("#txtMznPredISSC_Mac").val(), $("#txtLotePredISSC_Mac").val(), $("#txtNumeroPredISSC_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSC_Mac").html("<span class='lbFracaso'>EN PREDIO,  " + rptaDir.error + "</span>");
                $("#txtDirPredISSC_Mac").val("");
                gotoHead();
            }
            else {
                if (rptaDir.dir != null) {
                    $("#mensajeISSC_Mac").html("");
                    $("#txtDirPredISSC_Mac").val(rptaDir.dir);
                }
            }
        }
    });

    $("#btnAceptarDirReprISSC_Mac").click(function() {
        var comp = [{
                id: "#txtNumZonaReprISSC_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaReprISSC_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSC_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN REPRESENTANTE: " + mensaje + "</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaReprISSC_Mac").val(), $("#txtDescZonaReprISSC_Mac").val(), $("#txtTipoViaReprISSC_Mac").val(),
                    $("#txtDescViaReprISSC_Mac").val(), $("#txtMznReprISSC_Mac").val(), $("#txtLoteReprISSC_Mac").val(), $("#txtNumeroReprISSC_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSC_Mac").html("<span class='lbFracaso'>REPRESENTANTE:  " + rptaDir.error + "</span>");
                $("#txtDirReprISSC_Mac").val("");
            } else {
                if (rptaDir.dir != null) {
                    $("#mensajeISSC_Mac").html("");
                    $("#txtDirReprISSC_Mac").val(rptaDir.dir);
                }
            }
        }
    });

    $("#btnNuevoISSC_Mac").click(function() {
        $("#dialog-NuevoISSC_Mac").dialog('open');
    });

    $("#btnAceptarISSC_Mac").click(function() {
        evaluarFormParaRegistrarISSC_Mac();
    });

    $("#btnSalirISSC_Mac").click(function() {
        $("#dialog-CancelarISSC_Mac").dialog('open');
    });

    $("#btnImpSolISSC_Mac").click(function() {
        var numSolicitud = $("#txtNumSolISSC_Mac").val();
        if (numSolicitud.length == 0) {
            $("#msjISSC_Mac").html("<span class='lbinfo2'> NO HAY SOLICITUD DE SERVICIO COLATERAL POR IMPRIMIR</span>");
            return;
        }
        var tipo = 2;
        $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm','filename=SolicitudServicio&tipo='+tipo+'&format=pdf&duplicado=false&nro_solicitud=' + numSolicitud,"btnImpSolISSC_Mac","msjISSC_Mac", "GENERANDO SOLICITUD","SOLICITUD GENERADA CORRECTAMENTE","OCURRIO UN ERROR EL GENERAR RECIBO");
//        $.downloadReporte("solicitudAccesoServicios.htm", {
//            numSolicitud: numSolicitud,
//            tipo: 2,
//            duplicado: false
//        });
    });

    verificarCambiosAC("#txtIdProvinciaSoliISSC_Mac", ["#txtDescProvinciaSoliISSC_Mac", "#txtIdDistritoSoliISSC_Mac", "#txtDescDistritoSoliISSC_Mac", ".clPDDepSoliISSC_Mac", "#txtDirSoliISSC_Mac"], null);
    verificarCambiosAC("#txtIdDistritoSoliISSC_Mac", ["#txtDescDistritoSoliISSC_Mac", ".clPDDepSoliISSC_Mac", "#txtDirSoliISSC_Mac"], null);
    verificarCambiosAC("#txtNumZonaSoliISSC_Mac", ["#txtTipoZonaSoliISSC_Mac", "#txtDescZonaSoliISSC_Mac", "#txtDirSoliISSC_Mac"], null);
    verificarCambiosAC("#txtNumViaSoliISSC_Mac", ["#txtTipoViaSoliISSC_Mac", "#txtDescViaSoliISSC_Mac", "#txtDirSoliISSC_Mac"], null);
    verificarCambiosAC("#txtMznSoliISSC_Mac", ["#txtDirSoliISSC_Mac"], null);
    verificarCambiosAC("#txtLoteSoliISSC_Mac", ["#txtDirSoliISSC_Mac"], null);
    verificarCambiosAC("#txtNumeroSoliISSC_Mac", ["#txtDirSoliISSC_Mac"], null);

    verificarCambiosAC("#txtIdProvinciaReprISSC_Mac", ["#txtDescProvinciaReprISSC_Mac", "#txtIdDistritoReprISSC_Mac", "#txtDescDistritoReprISSC_Mac", ".clPDDepReprISSC_Mac", "#txtDirReprISSC_Mac"]);
    verificarCambiosAC("#txtIdDistritoReprISSC_Mac", ["#txtDescDistritoReprISSC_Mac", ".clPDDepReprISSC_Mac", "#txtDirReprISSC_Mac"]);
    verificarCambiosAC("#txtNumZonaReprISSC_Mac", ["#txtTipoZonaReprISSC_Mac", "#txtDescZonaReprISSC_Mac", "#txtDirReprISSC_Mac"]);
    verificarCambiosAC("#txtNumViaReprISSC_Mac", ["#txtTipoViaReprISSC_Mac", "#txtDescViaReprISSC_Mac", "#txtDirReprISSC_Mac"]);
    verificarCambiosAC("#txtMznReprISSC_Mac", ["#txtDirReprISSC_Mac"]);
    verificarCambiosAC("#txtLoteReprISSC_Mac", ["#txtDirReprISSC_Mac"]);
    verificarCambiosAC("#txtNumeroReprISSC_Mac", ["#txtDirReprISSC_Mac"]);
    
    verificarCambiosAC("#txtIdProvinciaPredISSC_Mac", ["#txtDescProvinciaPredISSC_Mac", "#txtIdDistritoPredISSC_Mac", "#txtDescDistritoPredISSC_Mac", ".clDirPDISSC_Mac", "#txtDirPredISSC_Mac"]);
    verificarCambiosAC("#txtIdDistritoPredISSC_Mac", ["#txtDescDistritoPredISSC_Mac", ".clDirPDISSC_Mac", "#txtDirPredISSC_Mac"]);
    verificarCambiosAC("#txtNumZonaPredISSC_Mac", ["#txtTipoZonaPredISSC_Mac", "#txtDescZonaPredISSC_Mac", "#txtDirPredISSC_Mac"]);
    verificarCambiosAC("#txtNumViaPredISSC_Mac", ["#txtTipoViaPredISSC_Mac", "#txtDescViaPredISSC_Mac", "#txtDirPredISSC_Mac"]);
    verificarCambiosAC("#txtMznPredISSC_Mac", ["#txtDirPredISSC_Mac"]);
    verificarCambiosAC("#txtLotePredISSC_Mac", ["#txtDirPredISSC_Mac"]);
    verificarCambiosAC("#txtNumeroPredISSC_Mac", ["#txtDirPredISSC_Mac"]);

    depCompDir("#txtDirSoliISSC_Mac", [".clDirSoliISSC_Mac"]);
    depCompDir("#txtDirReprISSC_Mac", [".clDirReprISSC_Mac"]);
    depCompDir("#txtDirPredISSC_Mac", [".clDirPredISSC_Mac"]);
    
    $("#chkMismaProvDistPredISSC_Mac").change(function () {
        if (valch("#chkMismaProvDistPredISSC_Mac")) {//se copiaran los campos de solicitante
            $(".clPDDepPredISSC_Mac").attr("disabled", true);
            $("#txtIdProvinciaPredISSC_Mac").val($("#txtIdProvinciaSoliISSC_Mac").val());
            $("#txtDescProvinciaPredISSC_Mac").val($("#txtDescProvinciaSoliISSC_Mac").val());
            $("#txtIdDistritoPredISSC_Mac").val($("#txtIdDistritoSoliISSC_Mac").val());
            $("#txtDescDistritoPredISSC_Mac").val($("#txtDescDistritoSoliISSC_Mac").val());
            $("#txtNumZonaPredISSC_Mac").val($("#txtNumZonaSoliISSC_Mac").val());
            $("#txtTipoZonaPredISSC_Mac").val($("#txtTipoZonaSoliISSC_Mac").val());
            $("#txtDescZonaPredISSC_Mac").val($("#txtDescZonaSoliISSC_Mac").val());
            $("#txtNumViaPredISSC_Mac").val($("#txtNumViaSoliISSC_Mac").val());
            $("#txtTipoViaPredISSC_Mac").val($("#txtTipoViaSoliISSC_Mac").val());
            $("#txtDescViaPredISSC_Mac").val($("#txtDescViaSoliISSC_Mac").val());
            $("#txtMznPredISSC_Mac").val($("#txtMznSoliISSC_Mac").val());
            $("#txtLotePredISSC_Mac").val($("#txtLoteSoliISSC_Mac").val());
            $("#txtNumeroPredISSC_Mac").val($("#txtNumeroSoliISSC_Mac").val());
            $("#txtRefDirPredISSC_Mac").val($("#txtRefDirSoliISSC_Mac").val());
            $("#txtDirPredISSC_Mac").val($("#txtDirSoliISSC_Mac").val());
            $("#btnAceptarDirPredISSC_Mac").button("option", "disabled", true);
        } else {
            $(".clPDDepPredISSC_Mac").attr("disabled", false);
            $(".clPDDepPredISSC_Mac").val("");
            $("#btnAceptarDirPredISSC_Mac").button("option", "disabled", false);
            $("#txtIdProvinciaPredISSC_Mac").focus();
        }
    });
    
    saltoSiguiente("#txtMznPredISSC_Mac","#txtLotePredISSC_Mac");
    saltoSiguiente("#txtLotePredISSC_Mac","#txtNumeroPredISSC_Mac");
    saltoSiguiente("#txtNumeroPredISSC_Mac","#btnAceptarDirPredISSC_Mac");
    
}

function addServicioISSC_Mac(selected) {
    var tbServicio = {};
    tbServicio = getItemFromLisObjtWithID(getListaServiciosISSC_Mac(), selected);
    if (tbServicio !== null) {
        tbServicio.cantidad = 1;
        tbServicio.precio = tbServicio.precio;
        tbServicio.btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027  id=\u0027btnDelISSC_Mac\u0027" + selected + " onclick=\u0027eliminarFilaISSC_Mac(" + selected + ")\u0027 ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
        $("#listServiciosISSC_Mac").addRowData($("#listServiciosISSC_Mac").getGridParam('records'), tbServicio, "last");
        $("#listServiciosISSC_Mac").trigger('reloadGrid');
        asignarValorAC("#txtIdAreaResISSC_Mac", "#txtDescAreaResISSC_Mac", tbServicio.area);
        verificarServISSC_Mac();
        $("#btnAddServicioISSC_Mac").focus();
        $("#txtHIdServicioISSC_Mac").val(selected);
        $("#txtHIdAreaResISSC_Mac").val(tbServicio.area);
    }
}

function iniciarBotonesISSC_Mac() {
    adcoui("#btnBuscarSuministroISSC_Mac", true);
    adcoui("#btnAceptarDirReprISSC_Mac", false);
    adcoui("#btnImpSolISSC_Mac", false);
    adcoui("#btnImpRcbISSC_Mac", false);
    adcoui("#btnNuevoISSC_Mac", true);
    adcoui("#btnAceptarISSC_Mac", true);
}

function iniciarTabsISSC_Mac() {
    selTab("#tabsISSC_Mac", TAB_ISSC_Mac.SERVICIOS);
    dhTabs("#tabsISSC_Mac", [TAB_ISSC_Mac.SOLICITANTE, TAB_ISSC_Mac.REPRESENTANTE, TAB_ISSC_Mac.COMPLEMENTARIOS, TAB_ISSC_Mac.PREDIO]);
}

function limpiarListaActividadesISSC_Mac() {
    $("#listActividadesISSC_Mac").clearGridData();
    $("#listActividadesISSC_Mac").trigger('reloadGrid');
}

function limpiarListaServiciosISSC_Mac() {
    $("#listServiciosISSC_Mac").clearGridData();
    $("#listServiciosISSC_Mac").trigger('reloadGrid');
}

function limpiarSoliISSC_Mac() {
    $(".clDatCompSoliISSC_Mac").attr("disabled", false);
    $(".clDocCliSoliISSC_Mac").attr("disabled", false);
    $("#btnBuscarClienteSoliISSC_Mac").attr("value", "BUSCAR");
    $("#txtDocSoliISSC_Mac").attr("readonly", false);
    mdch("#chkTipoSoliISSC_Mac", false);
    adco("#chkTipoSoliISSC_Mac", true);
    mdch("#chkTipoSoliISSC_Mac", false);
    $('#txtNumSolISSC_Mac').val("");
}

function limpiarReprISSC_Mac() {
    $(".clDatCompReprISSC_Mac").attr("disabled", false);
    $(".clDatCliReprISSC_Mac").attr("disabled", true);
    $(".clDocCliReprISSC_Mac").attr("disabled", false);
}

function limpiarCompISSC_Mac() {
    $("#txtIdAreaResISSC_Mac").val("");
    $("#txtDescAreaResISSC_Mac").val("");
    $("#txtObservacionISSC_Mac").val("");
}

function iniciarValoresISSC_Mac() {
    existeReprISSC_Mac = false;
    $("#mensajeISSC_Mac").html("");
    $('#txtNumInscripcionISSC_Mac').val("");
    $('#txtDescZonalISSC_Mac').val("");
    $(".clServISSC_Mac").attr("disabled", false);
}

function iniciarISSC_Mac() {
    adco("#txtIdServicioISSC_Mac", true);
    iniciarBotonesISSC_Mac();
    limpiarListaActividadesISSC_Mac();
    limpiarListaServiciosISSC_Mac();
    iniciarTabsISSC_Mac();
    limpiarSoliISSC_Mac();
    limpiarReprISSC_Mac();
    limpiarCompISSC_Mac();
    iniciarValoresISSC_Mac();
    $("#txtNumInscripcionISSC_Mac").focus();
    cargaZVDefaultPredISSC_Mac();
}

function cargaServiciosISSC_Mac() {
    ajaxGeneral("obtenerServiciosColaterales.htm", {}, function() {
        setMensaje("#mensajeISSC_Mac", "Cargando Servicios COLATERALES...", 1);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    getListaServiciosISSC_Mac = function() {
                        return eval(data);
                    };
                    setMensaje("#mensajeISSC_Mac", "", 1);
                    cargaDataAutoComp(getListaServiciosISSC_Mac(), "#txtIdServicioISSC_Mac", "#txtDescServicioISSC_Mac", "#btnAddServicioISSC_Mac", function(id) {
                    }, 2, null, function() {
                        cargaServiciosISSC_Mac();
                    });
                    $("#txtNumInscripcionISSC_Mac").focus();
                },
                function(mensaje) {
                }, function(mensaje) {
        });
    }, function() {
    }, function() {
    }, true);

}

function cargaDatosInicioISSC_Mac() {

    cargaServiciosISSC_Mac();
    cargaDataAutoComp(getListaAreaInicialISSC_Mac(), "#txtIdAreaResISSC_Mac", "#txtDescAreaResISSC_Mac", "#txtObservacionISSC_Mac", function(id) {
        $("#txtHIdAreaResISSC_Mac").val(id);
        $("#txtObservacionISSC_Mac").focus();
    }, 1, "3032");

    cargaDataAutoComp(getProvinciasISSC_Mac(), "#txtIdProvinciaSoliISSC_Mac", "#txtDescProvinciaSoliISSC_Mac", "#txtIdDistritoSoliISSC_Mac",
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoSoliISSC_Mac", "#txtDescDistritoSoliISSC_Mac", "#txtNumZonaSoliISSC_Mac",
                        function(idDistrito) {
                            $(".clPDDepSoliISSC_Mac").attr("disabled", false);
                            obtenerZonasViasISSC_Mac(idProvincia, idDistrito, cargaZVDefaultSoliISSC_Mac);
                            $("#txtNumZonaSoliISSC_Mac").focus();
                        }, null, true);
            });

    cargaDataAutoComp(getProvinciasISSC_Mac(), "#txtIdProvinciaReprISSC_Mac", "#txtDescProvinciaReprISSC_Mac", "#txtIdDistritoReprISSC_Mac",
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoReprISSC_Mac", "#txtDescDistritoReprISSC_Mac", "#txtNumZonaReprISSC_Mac",
                        function(idDistrito) {
                            $(".clPDDepReprISSC_Mac").attr("disabled", false);
                            obtenerZonasViasISSC_Mac(idProvincia, idDistrito, cargaZVDefaultReprISSC_Mac);
                            $("#txtNumZonaReprISSC_Mac").focus();
                        }, null, true);
            });

    cargaDataAutoComp(getProvinciasISSC_Mac(), "#txtIdProvinciaPredISSC_Mac", "#txtDescProvinciaPredISSC_Mac", "#txtIdDistritoPredISSC_Mac",
            function (idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoPredISSC_Mac", "#txtDescDistritoPredISSC_Mac", "#txtNumZonaPredISSC_Mac",
                        function (idDistrito) {
                            $(".clDirPDISSC_Mac").attr("disabled", false);
                            obtenerZonasViasISSC_Mac(idProvincia, idDistrito, cargaZVDefaultPredISSC_Mac);
                            $("#txtNumZonaPredISSC_Mac").focus();
                        }, null, true);
            });

    cargaDataListAuto(getListaManzanasMunicipalesISSC_Mac(), "#datalistManzanasMuniISSC_Mac", "#txtMznSoliISSC_Mac", "#txtLoteSoliISSC_Mac", "8054", function() {
        verificarCambiosAC("#txtMznSoliISSC_Mac", ["#txtDirSoliISSC_Mac"]);
    });

    cargaDataListAuto(getListaManzanasMunicipalesISSC_Mac(), "#datalistManzanasMuniISSC_Mac", "#txtMznReprISSC_Mac", "#txtLoteReprISSC_Mac", "8054", function() {
        verificarCambiosAC("#txtMznReprISSC_Mac", ["#txtDirReprISSC_Mac"]);
    });


}

function verificarServISSC_Mac() {
    $("#txtImporteISSC_Mac").val("0.00");
    if ($("#chkTipoSoliISSC_Mac").is(":checked")) {
        $("#tabsISSC_Mac").tabs({
            disabled: []
        });
    } else {
        $("#tabsISSC_Mac").tabs({
            disabled: [2]
        });
    }
}

function getListaServiciosISSC_Mac() {
    return "";
}

function evaluarFormParaRegistrarISSC_Mac() {
    var evaluacion = evaluarPaginaISSC_Mac();
    if (evaluacion.length > 0) {
        setMensaje("#mensajeISSC_Mac", evaluacion, 3);
        return;
    }
    var flagPersonaJuridica = ($("#txtIdTipoDocSoliISSC_Mac").val() == '2');
    var ok = "\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO COLATERAL?";
    var personaJuridica = "EL SOLICITANTE ES PERSONA JUR\u00CDDICA, </BR></BR>";
    var preguntarFactura = "\u00BFQU\u00C9 DOCUMENTO DESEA EMITIR: RECIBO COLATERAL O SOLICITAR FACTURA ELECTR&Oacute;NICA?";
    
    var msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" +(flagPersonaJuridica ? personaJuridica : "") + ok + " " + (flagPersonaJuridica ? preguntarFactura : "") + "</span></strong></p>";

    verificarFacturaISSC_Mac(msj);
}

function verificarFacturaISSC_Mac(mensaje) {
    var tipoDocSol = $("#txtIdTipoDocSoliISSC_Mac").val();
    if (tipoDocSol == '2') {
        $("#dialog-GuardarPreguntarFacturaISSC_Mac").text(mensaje);
        $("#dialog-GuardarPreguntarFacturaISSC_Mac").dialog('open');
        $("#dialog-GuardarPreguntarFacturaISSC_Mac").html(mensaje);
    } else {
//        $("#dialog-GuardarISSC_Mac").text(mensaje);
        $("#dialog-GuardarISSC_Mac").dialog('open');
        $("#dialog-GuardarISSC_Mac").html(mensaje);
    }
}

function cargarServiciosISSC_Mac() {
    cargaDataAutoComp(getListaServiciosISSC_Mac(), "#txtIdServicioISSC_Mac", "#txtDescServicioISSC_Mac", null, function(id) {
        $("#btnAddServicioISSC_Mac").focus();
    }, 2, null, function() {
        obtenerServiciosISSC_Mac();
        cargarServiciosISSC_Mac();
    });
}

function obtenerServiciosISSC_Mac() {
    ajaxGeneral("obtenerServiciosColaterales.htm", {}, function() {
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    getListaServiciosISSC_Mac = function() {
                        return eval(data);
                    };
                },
                function(mensaje) {
                }, function(mensaje) {
        });
    }, function() {
    }, function() {
    }, false);
}

function reiniciarFormISSC_Mac() {
    cargarServiciosISSC_Mac();
    limpiarListaAsientoServicioValidadoLocalISSC_Mac();
    $("#formISSC_Mac").get(0).reset();
    $("#txtHNumInscripcionISSC_Mac").val("");
    $("#txtHIdBaseISSC_Mac").val("");
    $("#txtNumInscripcionISSC_Mac").attr("disabled", false);
    adcoui("#btnBuscarClienteSoliISSC_Mac", true);
    adcoui("#btnBuscarSuministroISSC_Mac", true);
    adcoui("#btnAddServicioISSC_Mac", true);
    adcoui("#btnBuscarClienteReprISSC_Mac", true);
    iniciarISSC_Mac();
    actualizarPreciosISSC_Mac();
    gotoHead();
    //reiniciamos campos predio
    $(".clPDDepPredISSC_Mac").attr("disabled", false);
    $(".clPDDepPredISSC_Mac").val("");
    $("#btnAceptarDirPredISSC_Mac").button("option", "disabled", false);
    $("#txtIdProvinciaPredISSC_Mac").focus();
    $("#chkMismaProvDistPredISSC_Mac").attr("disabled", false);
    $("#txtLugarSolISSC_Mac").html("SOLICITUD SE REGISTRAR&Aacute; EN " + $("#txtHDescProvinciaSolicitudISSC_Mac").val() + " - " + $("#txtHDescDistritoSolicitudISSC_Mac").val());
    usarProvDistrSuministroISSC_Mac = false
}


function cargaZVDefaultSoliISSC_Mac() {
    cargaDataAutoCompConTipo(getListaZonasISSC_Mac(), "#txtNumZonaSoliISSC_Mac", "#txtDescZonaSoliISSC_Mac", "#txtTipoZonaSoliISSC_Mac", "#txtNumViaSoliISSC_Mac", 2, null, function() {
        obtenerZonas($("#txtIdProvinciaSoliISSC_Mac").val(), $("#txtIdDistritoSoliISSC_Mac").val(), "#txtNumZonaSoliISSC_Mac", "#txtTipoZonaSoliISSC_Mac", "#txtDescZonaSoliISSC_Mac", "#txtNumViaSoliISSC_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSC_Mac(), "#txtNumViaSoliISSC_Mac", "#txtDescViaSoliISSC_Mac", "#txtTipoViaSoliISSC_Mac", "#txtMznSoliISSC_Mac", 2, null, function() {
        obtenerVias($("#txtIdProvinciaSoliISSC_Mac").val(), $("#txtIdDistritoSoliISSC_Mac").val(), "#txtNumViaSoliISSC_Mac", "#txtTipoViaSoliISSC_Mac", "#txtDescViaSoliISSC_Mac", "#txtMznSoliISSC_Mac", false);
    });
}

function cargaZVDefaultPredISSC_Mac() {
    cargaDataAutoCompConTipo(getListaZonasISSC_Mac(), "#txtNumZonaPredISSC_Mac", "#txtDescZonaPredISSC_Mac", "#txtTipoZonaPredISSC_Mac", "#txtNumViaPredISSC_Mac", 2, null, function () {
        obtenerZonas($("#txtIdProvinciaPredISSC_Mac").val(), $("#txtIdDistritoPredISSC_Mac").val(), "#txtNumZonaPredISSC_Mac", "#txtTipoZonaPredISSC_Mac", "#txtDescZonaPredISSC_Mac", "#txtNumViaPredISSC_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSC_Mac(), "#txtNumViaPredISSC_Mac", "#txtDescViaPredISSC_Mac", "#txtTipoViaPredISSC_Mac", "#txtMznPredISSC_Mac", 2, null, function () {
        obtenerVias($("#txtIdProvinciaPredISSC_Mac").val(), $("#txtDescViaPredISSC_Mac").val(), "#txtNumViaPredISSC_Mac", "#txtTipoViaPredISSC_Mac", "#txtDescViaPredISSC_Mac", "#txtMznPredISSC_Mac", false);
    });
}


function cargaZVDefaultReprISSC_Mac() {
    cargaDataAutoCompConTipo(getListaZonasISSC_Mac(), "#txtNumZonaReprISSC_Mac", "#txtDescZonaReprISSC_Mac", "#txtTipoZonaReprISSC_Mac", "#txtNumViaReprISSC_Mac", 2, null, function() {
        obtenerZonas($("#txtIdProvinciaReprISSC_Mac").val(), $("#txtIdDistritoReprISSC_Mac").val(), "#txtNumZonaReprISSC_Mac", "#txtTipoZonaReprISSC_Mac", "#txtDescZonaReprISSC_Mac", "#txtNumViaReprISSC_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSC_Mac(), "#txtNumViaReprISSC_Mac", "#txtDescViaReprISSC_Mac", "#txtTipoViaReprISSC_Mac", "#txtMznReprISSC_Mac", 2, null, function() {
        obtenerVias($("#txtIdProvinciaReprISSC_Mac").val(), $("#txtIdDistritoReprISSC_Mac").val(), "#txtNumViaReprISSC_Mac", "#txtTipoViaReprISSC_Mac", "#txtDescViaReprISSC_Mac", "#txtMznReprISSC_Mac", false);
    });
}

function getListaServiciosISSC_Mac() {
    return "";
}

function getListaZonasISSC_Mac() {
    return "";
}

function getListaViasISSC_Mac() {
    return "";
}

function obtenerZonasViasISSC_Mac(t_idProvincia, t_idDistrito, funcionLLenado) {
    ajaxGeneral("obtenerZonasPorProvinciaDistrito.htm", {
        idProvincia: t_idProvincia,
        idDistrito: t_idDistrito,
        todos: false
    },
    function() {
        setMensaje("#mensajeISSC_Mac", "Cargando Zonas ...", 1);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    getListaZonasISSC_Mac = function() {
                        return eval(data);
                    };
                    ajaxGeneral("obtenerViasPorProvinciaDistrito.htm", {
                        idProvincia: t_idProvincia,
                        idDistrito: t_idDistrito,
                        todos: false
                    },
                    function() {
                        setMensaje("#mensajeISSC_Mac", "Cargando Vias ...", 1);
                    }, function(datar) {
                        ejecutarSuccessDefault(datar,
                                function(mensaje, data) {
                                    getListaViasISSC_Mac = function() {
                                        return eval(data);
                                    }
                                    funcionLLenado();
                                    setMensaje("#mensajeISSC_Mac", "Carga Completa", 2);
                                },
                                function(mensaje) {
                                    setMensaje("#mensajeISSC_Mac", ".: Error Al cargar Vias, no se puede continuar :.", 3);
                                }, function(mensaje) {
                        });
                    }, function() {
                    }, function() {
                    }, true);
                },
                function(mensaje) {
                    setMensaje("#mensajeISSC_Mac", ".: Error Al cargar Zonas, no se puede continuar :.", 3);
                }, function(mensaje) {
        });
    }, function() {
    }, function() {
    }, true);
}

function checkCambiaTieneRepresentanteISSC_Mac() {
    if ($("#chkTipoSoliISSC_Mac").is(":checked")) {
        $("#tabsISSC_Mac").tabs({
            disabled: false
        });
        if (existeReprISSC_Mac === true) {
            $("#tabsISSC_Mac").tabs({
                disabled: [5]
            });
            $("#dialog-NuevoReprISSC_Mac").dialog("open");
        }
    }
    else {
        $("#tabsISSC_Mac").tabs({
            disabled: false
        });
        $("#tabsISSC_Mac").tabs({
            disabled: [2]
        });
    }
}

function tieneActividadesSeleccionadasISSC_Mac(){
    var tieneSeleccion = false;
    $("input[id^='txtCantColISSC_Mac']").each(function(id, input) {
        if (isNumeric($(input).val()) && Number($(input).val())>0) {
            tieneSeleccion =  true;
        }
    });
    return tieneSeleccion;
}

function evaluarPaginaISSC_Mac() {
    //EN SERVICIOS    
    if (!isNotVacio($("#txtDescServicioISSC_Mac").val())) {
        $("#tabsISSC_Mac").tabs("option", "selected", 0);
        $("#txtIdServicioISSC_Mac").focus();
        return "NO SE HA ELEGIDO SERVICIO";
    }

    if ($("#txtDescAreaResISSC_Mac").val().length === 0) {
        $("#txtIdAreaResISSC_Mac").focus();
        $("#tabsISSC_Mac").tabs("option", "selected", 0);
        return "INGRESE AREA RESPONSABLE";
    }

    if (tieneActividadesSeleccionadasISSC_Mac() === false) {
        $("#txtIdServicioISSC_Mac").focus();
        return "SELECCIONE AL MENOS UNA ACTIVIDAD";
    }

    //EN SOLICITANTE
    var compSoli = [];
    compSoli.push({
        id: "#txtDocSoliISSC_Mac",
        descripcion: "NUM_DOC"
    });

    if ($("#txtIdTipoDocSoliISSC_Mac").val() != 2) {
        compSoli.push({
            id: "#txtNombresSoliISSC_Mac",
            descripcion: "NOMBRES"
        }, {
            id: "#txtApePatSoliISSC_Mac",
            descripcion: "APELLIDO_PATERNO"
        }, {
            id: "#txtApeMatSoliISSC_Mac",
            descripcion: "APELLIDO_MATERNO"
        });
    } else {
        compSoli.push({
            id: "#txtRazSocialSoliISSC_Mac",
            descripcion: "RAZON_SOCIAL"
        });
        if ($("#txtEstablecimientoSoliISSC_Mac").is(":disabled") !== true)
        {
            compSoli.push({
                id: "#txtEstablecimientoSoliISSC_Mac",
                descripcion: "ESTABLECIMIENTO"
            });
        }
    }

    var mensajeSoli = evaluarCamposVacios(compSoli);
    if ($.trim(mensajeSoli).length !== 0) {
        $("#tabsISSC_Mac").tabs("option", "selected", 1);
        return "CAMPOS FALTANTES EN SOLICITANTE: " + mensajeSoli;
    }

    if ($("#txtIdTipoDocSoliISSC_Mac").val() == 2) {
        if (!$("#chkTipoSoliISSC_Mac").is(":checked")) {
            $("#tabsISSC_Mac").tabs("option", "selected", 1);
            return "SOLICITANTE: EL SOLICITANTE NO ES PERSONA NATURAL, NECESITA INGRESAR EL REPRESENTANTE";
        }
    }

    if (isNotVacio($("#txtEmailSolISSC_Mac").val())) {
        if (!valida_email($("#txtEmailSolISSC_Mac").val())) {
            var salida = "";
            salida = salida + "CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
            $("#txtEmailSolISSC_Mac").focus();
            return "" + salida;
        }
    }

    if ($.trim(evaluarCamposVacios([{
            id: "#txtDirSoliISSC_Mac",
            descripcion: "DIRECCI&Oacute;N"
        }])).length !== 0) {
        $("#tabsISSC_Mac").tabs("option", "selected", 1);
        $("#txtIdProvinciaSoliISSC_Mac").val();
        return "CAMPOS FALTANTES EN SOLICITANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
    }
    
    //EN REPRESENTANTE        
    if ($("#chkTipoSoliISSC_Mac").is(":checked")) {
        if ($.trim(evaluarCamposVacios([{
                id: "#txtDirReprISSC_Mac",
                descripcion: "DIRECCION"
            }])).length !== 0) {
            return "CAMPOS FALTANTES EN REPRESENTANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
        }

        if (isNotVacio($("#txtEmailReprISSC_Mac").val())) {
            if (!valida_email($("#txtEmailReprISSC_Mac").val())) {
                var salida = "";
                salida = salida + "CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
                $("#txtEmailReprISSC_Mac").focus();
                return "" + salida;
            }
        }

        var compRepr = [
            {
                id: "#txtIdTipoDocReprISSC_Mac",
                descripcion: "TIPO_DOCUMENTO"
            },
            {
                id: "#txtDocReprISSC_Mac",
                descripcion: "NUM_DOC"
            },
            {
                id: "#txtNombresReprISSC_Mac",
                descripcion: "NOMBRES"
            },
            {
                id: "#txtApePatReprISSC_Mac",
                descripcion: "APELLIDO_PATERNO"
            },
            {
                id: "#txtApeMatReprISSC_Mac",
                descripcion: "APELLIDO_MATERNO"
            },
            {
                id: "#txtDirReprISSC_Mac",
                descripcion: "DIRECCI&Oacute;N"
            }];

        var mensajeRepr = evaluarCamposVacios(compRepr);
        if ($.trim(mensajeRepr).length !== 0) {
            $("#tabsISSC_Mac").tabs("option", "selected", 2);
            return "CAMPOS FALTANTES EN REPRESENTANTE: " + mensajeRepr;
        }
    }
    //EN PREDIO
    if ($.trim(evaluarCamposVacios([{
            id: "#txtDirPredISSC_Mac",
            descripcion: "DIRECCI&Oacute;N"
        }])).length !== 0) {
        $("#tabsISSC_Mac").tabs("option", "selected", 3);
        $("#txtIdProvinciaPredISSC_Mac").val();
        return "CAMPOS FALTANTES EN PREDIO: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
    }
    return "";
}

function getIdTipoSolicitanteISSC_Mac() {
    var idTipoSolicitanteT;
    if ($("#chkTipoSoliISSC_Mac").is(":checked")) {
        idTipoSolicitanteT = TIPO_SOLICITANTE.REPRESENTANTE;

    } else {
        idTipoSolicitanteT = TIPO_SOLICITANTE.TITULAR;
    }
    return idTipoSolicitanteT;
}

function getDataFromServiciosISSC_Mac() {
    var listTmp = [];
    listTmp = eval($("#listServiciosISSC_Mac").getGridParam('data'));
    var list = [];
    for (var i in listTmp) {
        var srv = {};
        srv.numServicio = listTmp[i].id;
        srv.cantidad = 1;
        srv.costo = listTmp[i].precio;
        srv.listaActividades = JSON.stringify(getDataFromActividadesISSC_Mac());
        list.push(srv);
    }
    return list;
}

function getDataFromActividadesISSC_Mac() {
    var listaActividades = [];
    listaActividades = eval($("#listActividadesISSC_Mac").getGridParam('data'));
    var list = [];
    var flagSolicitaFactAgua = false;
    var flagSolicitaFactDesague = false;
    var flagFactAguaDesague = false;
    //Exclusivamente para Factibilidades
//    if (listaActividades[i].id == "10265" || listaActividades[i].id == "10266" || listaActividades[i].id == "10262" || listaActividades[i].id == "10261" || listaActividades[i].id == "10263" || listaActividades[i].id == "10264") {
        for (var i in listaActividades) {
            var cantidad = Number($("#" + txtCantActISSC_Mac + listaActividades[i].id).val());
            if (cantidad > 0) {
                if (listaActividades[i].id == "10265" || listaActividades[i].id == "10261" || listaActividades[i].id == "10263")
                {
                    flagSolicitaFactAgua = true;
                }
                if (listaActividades[i].id == "10266" || listaActividades[i].id == "10262" || listaActividades[i].id == "10264")
                {
                    flagSolicitaFactDesague = true;
                }
            }
        }
//    }
    flagFactAguaDesague = (flagSolicitaFactAgua && flagSolicitaFactDesague);
    //FIn Exclusivamente para Factibilidades
    for (var i in listaActividades) {
        var cantidad = Number($("#" + txtCantActISSC_Mac + listaActividades[i].id).val());
        if (cantidad > 0) {
            var srv = {};
            srv.numServicio = listaActividades[i].id;
            srv.cantidad = cantidad;
            srv.costo = (flagFactAguaDesague && listaActividades[i].tserv == TIPOSERVICIO.AGUA ? listaActividades[i].precio : (flagSolicitaFactAgua && listaActividades[i].tserv == TIPOSERVICIO.DESAGUE ? 0 : listaActividades[i].precio));
            list.push(srv);
        }
    }
    return list;
}


function guardarSolicitudServicioISSC_Mac(formFactura, flagFactura) {

    var data = {};
    var arrayServicios = getDataFromServiciosISSC_Mac();
    var objDatSoli = getDataFromSoliISSC_Mac();
    var objDatRepr = getDataFromReprISSC_Mac();
    var objDatPred = getDataFromPredISSC_Mac();

    data.idProvincia = usarProvDistrSuministroISSC_Mac ? $("#txtIdProvinciaPredISSC_Mac").val() : $("#txtHIdProvinciaSolicitudISSC_Mac").val();
    data.idDistrito = usarProvDistrSuministroISSC_Mac ? $("#txtIdDistritoPredISSC_Mac").val() : $("#txtHIdDistritoSolicitudISSC_Mac").val();
    data.idTipoSolicitanteT = getIdTipoSolicitanteISSC_Mac();
    data.observacion = $("#txtObservacionISSC_Mac").val();
    data.areaDerivar = $("#txtHIdAreaResISSC_Mac").val();
    data.documentosCompletos = true;
    data.datosComplementariosSolicitante = objDatSoli;
    if ($("#chkTipoSoliISSC_Mac").is(":checked")) {
        data.datosComplementariosRepresentante = objDatRepr;
    }
    data.datosComplementariosPredio = objDatPred;
    data.listaServicios = arrayServicios;
    data.numInscripcion = $("#txtHNumInscripcionISSC_Mac").val();
    data.flagFactura = flagFactura;

    var exito = false;
    var url = "registrarSolicitudServicioColateral.htm";
    ajaxGeneral(url, {
        datos: JSON.stringify(data)
    }, function() {
        $("#mensajeISSC_Mac").html("<span class='lbinfo'>GUARDANDO...</span>");
        $("#btnAceptarISSC_Mac").button("option", "disabled", true);
        $("#txtIdCorrZonalISSC_Mac").attr("disabled", true);
        $("#txtNumInscripcionISSC_Mac").attr("disabled", true);
        $("#txtNumSolAnteriorISSC_Mac").attr("disabled", true);
        $("#btnBuscarXNumContratoISSC_Mac").button("option", "disabled", true);
        $("#btnBuscarSuministroISSC_Mac").button("option", "disabled", true);
        $("#btnBuscarSolAnteriorISSC_Mac").button("option", "disabled", true);
        $("#btnSalirISSC_Mac").button("option", "disabled", true);
        $("#txtHflagFacturaISSC_Mac").val(flagFactura);
        if (formFactura) {
            adBotonesDialogPreguntarFacturaISSC(false);
        }
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    exito = true;
                    adcoui("#btnImpSolISSC_Mac", true);
                    adcoui("#btnImpRcbISSC_Mac", !flagFactura);
                    var dataJSON = JSON.parse(data);
                    $("#txtNumSolISSC_Mac").val(dataJSON.numSolicitud);
                    if (dataJSON.generaRecibo === true) {
                        adcoui("#btnImpRcbISSC_Mac", !flagFactura);
                    }
                    $("#mensajeISSC_Mac").html(mensaje);

                    $("#btnImpSolISSC_Mac").focus();
                }, function(mensaje) {
            $("#mensajeISSC_Mac").html(mensaje);
            $("#btnAceptarISSC_Mac").focus();
        }, function(mensaje) {
            $("#mensajeISSC_Mac").html(mensaje);
            $("#btnAceptarISSC_Mac").focus();
        });
    },
            function(a, b, errorThrow) {
                $("#mensajeISSC_Mac").html(errorThrow);
            },
            function() {
                if (formFactura) {
                    if (exito) {
                        $("#dialog-GuardarPreguntarFacturaISSC_Mac").dialog("close");
                    } else {
                        adBotonesDialogPreguntarFacturaISSC(true);
                    }
                }
                adcoui("#btnAceptarISSC_Mac", !exito);
                adcoui("#btnBuscarXNumContratoISSC_Mac", !exito);
                adcoui("#btnBuscarSuministroISSC_Mac", !exito);
                adcoui("#btnBuscarSolAnteriorISSC_Mac", !exito);
                adcoui("#btnSalirISSC_Mac", true);
            }
    );
}

function getDataFromPredISSC_Mac() {
    var objDatComp = new Object();
    objDatComp.nombre = "";
    objDatComp.establecimiento = "";
    objDatComp.apeMat = "";
    objDatComp.apePat = "";
    objDatComp.tipoComp = "3";

    objDatComp.codigo = "";
    objDatComp.dir = $("#txtDirPredISSC_Mac").val();
    objDatComp.dist = $("#txtIdDistritoPredISSC_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaPredISSC_Mac").val();
    objDatComp.tipoDoc = "";
    objDatComp.lote = $("#txtLotePredISSC_Mac").val();
    objDatComp.mzn = $("#txtMznPredISSC_Mac").val();
    objDatComp.numMun = $("#txtNumeroPredISSC_Mac").val();
    objDatComp.numVia = $("#txtNumViaPredISSC_Mac").val();
    objDatComp.numZona = $("#txtNumZonaPredISSC_Mac").val();
    objDatComp.telcel = "";
    objDatComp.telfijo = "";
    objDatComp.email = "";
    objDatComp.ref = $("#txtRefDirPredISSC_Mac").val();
    return objDatComp;
}

function getDataFromSoliISSC_Mac() {
    var objDatComp = {};
    if ($("#txtIdTipoDocSoliISSC_Mac").val() == 2) {
        objDatComp.nombre = $("#txtRazSocialSoliISSC_Mac").val();
        objDatComp.establecimiento = $("#txtEstablecimientoSoliISSC_Mac").val();
        objDatComp.apeMat = "";
        objDatComp.apePat = "";
    } else {
        objDatComp.nombre = $("#txtNombresSoliISSC_Mac").val();
        objDatComp.apeMat = $("#txtApeMatSoliISSC_Mac").val();
        objDatComp.apePat = $("#txtApePatSoliISSC_Mac").val();
        objDatComp.establecimiento = "";
    }
    objDatComp.apeMat = $("#txtApeMatSoliISSC_Mac").val();
    objDatComp.apePat = $("#txtApePatSoliISSC_Mac").val();
    objDatComp.codigo = $("#txtDocSoliISSC_Mac").val();
    objDatComp.dir = $("#txtDirSoliISSC_Mac").val();
    objDatComp.dist = $("#txtIdDistritoSoliISSC_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaSoliISSC_Mac").val();
    objDatComp.tipoComp = "1";
    objDatComp.tipoDoc = $("#txtIdTipoDocSoliISSC_Mac").val();
    objDatComp.lote = $("#txtLoteSoliISSC_Mac").val();
    objDatComp.mzn = $("#txtMznSoliISSC_Mac").val();
    objDatComp.numMun = $("#txtNumeroSoliISSC_Mac").val();
    objDatComp.numVia = $("#txtNumViaSoliISSC_Mac").val();
    objDatComp.numZona = $("#txtNumZonaSoliISSC_Mac").val();
    objDatComp.telcel = $("#txtTelCellSoliISSC_Mac").val();
    objDatComp.telfijo = $("#txtTelFijoSoliISSC_Mac").val();
    objDatComp.email = $("#txtEmailSolISSC_Mac").val();
    objDatComp.ref = $("#txtRefDirSoliISSC_Mac").val();
    return objDatComp;
}

function getDataFromReprISSC_Mac() {
    var objDatComp = {};
    objDatComp.apeMat = $("#txtApeMatReprISSC_Mac").val();
    objDatComp.apePat = $("#txtApePatReprISSC_Mac").val();
    objDatComp.codigo = $("#txtDocReprISSC_Mac").val();
    objDatComp.dir = $("#txtDirReprISSC_Mac").val();
    objDatComp.dist = $("#txtIdDistritoReprISSC_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaReprISSC_Mac").val();
    objDatComp.tipoComp = "2";
    objDatComp.tipoDoc = $("#txtIdTipoDocReprISSC_Mac").val();
    objDatComp.lote = $("#txtLoteReprISSC_Mac").val();
    objDatComp.mzn = $("#txtMznReprISSC_Mac").val();
    objDatComp.nombre = $("#txtNombresReprISSC_Mac").val();
    objDatComp.numMun = $("#txtNumeroReprISSC_Mac").val();
    objDatComp.numVia = $("#txtNumViaReprISSC_Mac").val();
    objDatComp.numZona = $("#txtNumZonaReprISSC_Mac").val();
    objDatComp.telcel = $("#txtTelCellReprISSC_Mac").val();
    objDatComp.telfijo = $("#txtTelFijoReprISSC_Mac").val();
    objDatComp.email = $("#txtEmailReprISSC_Mac").val();
    objDatComp.ref = $("#txtRefDirReprISSC_Mac").val();
    return objDatComp;
}
//
function buscarSuministroISSC_Mac() {
    var exito = false;
    ajaxGeneral("obtenerDatosSuministro.htm", {
        numInscripcion: $("#txtNumInscripcionISSC_Mac").val()
    },
    function() {
        $("#btnBuscarSuministroISSC_Mac").button("option", "disabled", true);
        $("#btnAceptarISSC_Mac").button("option", "disabled", true);
        $("#btnSalirISSC_Mac").button("option", "disabled", true);
        setMensaje("#mensajeISSC_Mac", "BUSCANDO SUMINISTRO...", 1);
    },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(mensaje, datar) {
                            var data = JSON.parse(datar);
                            reiniciarFormISSC_Mac();
                            cargaDatosFromSuministroISSC_Mac(data);
                            setMensaje("#mensajeISSC_Mac", mensaje, 0);
                            exito = true;
                            $("#txtIdServicioISSC_Mac").focus();
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSC_Mac", mensaje, 0);
                            $("#txtNumInscripcionISSC_Mac").focus();
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSC_Mac", mensaje, 0);
                            $("#txtNumInscripcionISSC_Mac").focus();
                        });
            },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISSC_Mac", errorThrow, 0);
            },
            function() {
                adcoui("#btnBuscarSuministroISSC_Mac", !exito);
                adcoui("#txtNumInscripcionISSC_Mac", !exito);
                adcoui("#btnAceptarISSC_Mac", true);
                adcoui("#btnSalirISSC_Mac", true);
            }
    );
}

function cargaDatosFromSuministroISSC_Mac(data) {
    var numInscripcion = data.numInscripcion;
    $("#txtNumInscripcionISSC_Mac").val(numInscripcion);
    $("#txtHNumInscripcionISSC_Mac").val(numInscripcion);
    $("#txtNumInscripcionISSC_Mac").attr("disabled", true);

    var dataTitular = data.titular;
    //dataTitular.dt = data.direccionTitular;
    dataTitular.descEstablecimiento = data.descripcionEstablecimientoCliente;
    //var dataPredio = data.direccionPredio;
    var dataDireccionTitular = data.direccionTitular;
    llenaCamposSoliISSC_Mac(dataTitular, dataDireccionTitular);
    llenarDatosPredio_ISSC_Mac(data.direccionPredio);
    dhTabs("#tabsISSC_Mac", [TAB_ISSC_Mac.REPRESENTANTE]);
}

function llenaCamposSoliISSC_Mac(dataTitular, dataDireccionTitular) {

    $("#txtDocSoliISSC_Mac").val(dataTitular.tbClientePK.idCliente);
    asignarValorAC("#txtIdTipoDocSoliISSC_Mac", "#txtDescTipoDocSoliISSC_Mac", dataTitular.tbClientePK.idTipoDocumentoT);
    if (dataTitular.tbClientePK.idTipoDocumentoT === TIPO_DOCUMENTO.RUC) {
        $("#txtRazSocialSoliISSC_Mac").val(dataTitular.nombreCompletoCliente);
        $("#txtEstablecimientoSoliISSC_Mac").val(dataTitular.descEstablecimiento);
    }
    else {
        $("#txtNombresSoliISSC_Mac").val(dataTitular.nombreCliente);
        $("#txtApePatSoliISSC_Mac").val(dataTitular.apellidoPaterno);
        $("#txtApeMatSoliISSC_Mac").val(dataTitular.apellidoMaterno);
    }

    $("#txtTelCellSoliISSC_Mac").val(dataTitular.celularCliente);
    $("#txtTelFijoSoliISSC_Mac").val(dataTitular.telefonoCliente);
    $("#txtEmailSolISSC_Mac").val(dataTitular.emailCliente);

    $("#txtIdProvinciaSoliISSC_Mac").val(dataDireccionTitular.idProvincia);
    $("#txtDescProvinciaSoliISSC_Mac").val(dataDireccionTitular.descProvincia);
    $("#txtIdDistritoSoliISSC_Mac").val(dataDireccionTitular.idDistrito);
    $("#txtDescDistritoSoliISSC_Mac").val(dataDireccionTitular.descDistrito);
    $("#txtNumZonaSoliISSC_Mac").val(dataDireccionTitular.numZona);
    $("#txtTipoZonaSoliISSC_Mac").val(dataDireccionTitular.tipoZona);
    $("#txtDescZonaSoliISSC_Mac").val(dataDireccionTitular.descZona);
    $("#txtNumViaSoliISSC_Mac").val(dataDireccionTitular.numVia);
    $("#txtTipoViaSoliISSC_Mac").val(dataDireccionTitular.tipoVia);
    $("#txtDescViaSoliISSC_Mac").val(dataDireccionTitular.descVia);
    $("#txtMznSoliISSC_Mac").val(dataDireccionTitular.manzana);
    $("#txtLoteSoliISSC_Mac").val(dataDireccionTitular.lote == "0" ? "" : dataDireccionTitular.lote);
    $("#txtNumeroSoliISSC_Mac").val(dataDireccionTitular.numero == "0" ? "" : dataDireccionTitular.numero);
    $("#txtRefDirSoliISSC_Mac").val(dataDireccionTitular.referencia);
    $("#txtDirSoliISSC_Mac").val(dataDireccionTitular.direccionCompleta);

    verificarTipoDocCliente(dataTitular.tbClientePK.idTipoDocumentoT, "#txtDocSoliISSC_Mac", ".trPersonaSoliISSC_Mac", ".trInstitucionSoliISSC_Mac");

    $(".clDatCliSoliISSC_Mac").attr("disabled", false);
    adcoui("#btnAceptarDirSoliISSC_Mac", true);
    $(".clDocCliSoliISSC_Mac").attr("disabled", true);
    $(".clCliSoliISSC_Mac").attr("disabled", true);
    $("#btnBuscarClienteSoliISSC_Mac").button("option", "disabled", true);
}

function actualizarPreciosISSC_Mac() {
    var dataTmp = [];
    var importe = Number(0);
    var igvH = $("#txtHIGVISSC_Mac").val();
    var imp = "#txtImporteISSC_Mac";
    var red = "#txtRedondeoISSC_Mac";
    var tot = "#txtTotalISSC_Mac";
    var igv = "#txtIGVISSC_Mac";

    dataTmp = eval($("#listActividadesISSC_Mac").getGridParam('data'));
    igvH = Number(igvH);
    $("input[id^='" + txtCantActISSC_Mac + "']").each(function(id, input) {
        if (isNumeric($(input).val())) {
            if (dataTmp[id].id == "10265" || dataTmp[id].id == "10266" || dataTmp[id].id == "10262" || dataTmp[id].id == "10261" || dataTmp[id].id == "10263" || dataTmp[id].id == "10264") {
                if (importe <= 0) {
                    importe = importe + Number(dataTmp[id].precio * $(input).val());
                }
            } else {
                importe = importe + Number(dataTmp[id].precio * $(input).val());
            }
        }
    });
    importe = Number(redondea(importe, 2));
    var montos = getMontosCalculados(importe, igvH);
    $(imp).val(montos.importeR);
    $(igv).val(montos.igvR);
    $(red).val(montos.redondeo);
    $(tot).val(montos.total);
}

function actualizarObsISSC_Mac() {
    var listaServicios = eval($("#listServiciosISSC_Mac").getGridParam("data"));
    var listaActividades = eval($("#listActividadesISSC_Mac").getGridParam('data'));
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
            if (Number($("#" + txtCantActISSC_Mac + listaActividades[i].id).val()) > 0) {
                msjObservacion = msjObservacion + " " + listaActividades[i].descripcion + ", ";
            }
        }
    }
    $("#txtObsISSC_Mac").val(msjObservacion);
}

function crearTablaISSC_Mac() {
    jQuery("#listServiciosISSC_Mac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: "auto",
        width: 650,
        rowNum: 3,
        rowList: [3, 5],
        colNames: ['N&deg;', 'Servicio', 'Cant.', 'Cliente', 'Tiempo', '<img src=\u0027resources/imagenes/delete_icon.png\u0027/>', 'Costo'],
        colModel: [
            {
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
            },
            {
                name: 'btnEliminar',
                index: 'btnEliminar',
                width: 2,
                align: 'center',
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
                sortable: false,
                hidden: true
            }
        ],
        //        pager: "#plistServiciosISSC_Mac",
        viewrecords: true,
        hidegrid: false,
        caption: "Servicios",
        sortname: 'sublote'
    });
    $.addBtnImprimir("#listServiciosISSC_Mac");
}



function crearTablaActividadesISSC_Mac() {
    jQuery("#listActividadesISSC_Mac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: "auto",
        width: 450,
        rowNum: 50,
        //        rowList: [3,5],
        colNames: ['N&deg;', 'Actividad', 'Costo', 'Cantidad'],
        colModel: [
            {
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
            }
        ],
        //        pager: "#plistActividadesISSC_Mac",
        viewrecords: true,
        caption: "Actividades",
        hidegrid: false,
        sortname: 'sublote'
    });
}

function obtenerActividadesISSC_Mac(numServicio) {
    $("#listActividadesISSC_Mac").clearGridData();
    ajaxGeneral("obtenerActividadesPorServicio.htm", {
        numServicio: numServicio
    },
    function() {
        setMensaje("#mensajeISSC_Mac", "BUSCANDO ACTVIDADES ASOCIADAS...", MSG.INFO);
    },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(mensaje, datar) {
                            var data = JSON.parse(datar);
                            llenarListaActividadesISSC_Mac(data);
                            setMensaje("#mensajeISSC_Mac", mensaje, MSG.INFO2);
                            if (data.length > 0) {
                                var txtPrim = '#' + txtCantActISSC_Mac + data[0].id;
                                $(txtPrim).focusSelAll();
                            }
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSC_Mac", mensaje, 0);
                            $("#txtNumContratoISSC_Mac").focus();
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSC_Mac", mensaje, 0);
                            $("#txtNumContratoISSC_Mac").focus();
                        });
            },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISSC_Mac", errorThrow, 0);
            },
            function() {
            }, false);

}

function llenarListaActividadesISSC_Mac(data) {
    for (var i in data) {
        var txtId = txtCantActISSC_Mac + data[i].id;
        if (data[i].flag_cantidad === true && data[i].uniMedCant === true) {
            data[i].cantidad = "<input type=\u0027number\u0027 max=\u00279999\u0027 min=\u00270\u0027 id=\u0027" + txtId + "\u0027 class=\u0027tdCent\u0027 maxlength=\u00274\u0027  value=\u00270\u0027 style=\u0027width: 40px\u0027  onkeydown=\"return permiteOnkeyDown(event, \'num\')\"/><spam class=\u0027lbinfo\u0027>&#9650;</spam>";

        } else {
            data[i].cantidad = "<input type=\u0027number\u0027 max=\u00271\u0027 min=\u00270\u0027 id=\u0027" + txtId + "\u0027 class=\u0027tdCent\u0027 maxlength=\u00274\u0027  value=\u00270\u0027 style=\u0027width: 40px\u0027  onkeydown=\"return permiteOnkeyDown(event, \'num\')\"/>";
        }
    }
    $("#listActividadesISSC_Mac").jqGrid('setGridParam', {
        datatype: 'local',
        data: data
    }).trigger("reloadGrid");


    for (var ii = 0; ii < data.length; ii++) {
        var txtAct = txtCantActISSC_Mac + data[ii].id;
        var txtPost = "";
        if (ii + 1 === data.length) {
            txtPost = txtCantActISSC_Mac + data[0].id;
        } else {
            txtPost = txtCantActISSC_Mac + data[ii + 1].id;
        }

//        saltoSiguiente("#" + txtAct, "#" + txtPost, 'num', 0, null, false, true);

        $("#" + txtAct).bind('input change click', function(e) {
            console.log(e);
            if (!$(this).data("previousValue") || $(this).data("previousValue") !== $(this).val()) {
                verificaCantidadISSC_Mac(e);
                $(this).data("previousValue", $(this).val());
            }
        });
    }
}

function addAsientoServicioValidadoLocalISSC_Mac(servicio) {
    listaAsientoServicioValidadoLocalISSC_Mac.push(servicio);
}

function getServicioAsientoVerificadoISSC_Mac(numServicio) {
    for (var i in listaAsientoServicioValidadoLocalISSC_Mac) {
        if (listaAsientoServicioValidadoLocalISSC_Mac[i].numServicio === numServicio) {
            return listaAsientoServicioValidadoLocalISSC_Mac[i];
        }
    }
    return null;
}

function limpiarListaAsientoServicioValidadoLocalISSC_Mac() {
    listaAsientoServicioValidadoLocalISSC_Mac = [];
}

function resetCantidadISSC_Mac(txtNumber) {
    $(txtNumber).val("0");
    $(txtNumber).focus();
    $(txtNumber).select();
}

function verificaCantidadISSC_Mac(e) {
    var txtNumber = "#" + e.target.id;
    var max = $(txtNumber).attr("max");
    var min = $(txtNumber).attr("min");
    var value = $(txtNumber).val();
    if (value > max) {
        setMensaje("#mensajeISSC_Mac", "LA CANTIDAD INGRESADA DEBE ESTAR ENTRE [" + min + " , " + max + "]", MSG.FRACASO, false);
        resetCantidadISSC_Mac(txtNumber);
        actualizarDependientesISSC_Mac();
        return;
    }
    if (value > 0) {
        var numServicio = txtNumber.replace("#" + txtCantActISSC_Mac, "");
        var servicioValidado = getServicioAsientoVerificadoISSC_Mac(numServicio);
        if (servicioValidado === null) {
            verificarActividadISSC_Mac(numServicio);
        } else if (servicioValidado.resultado === true) {
            setMensaje("#mensajeISSC_Mac", mensajeServicioAsiento.OK, MSG.INFO2, false);
        } else {
            setMensaje("#mensajeISSC_Mac", mensajeServicioAsiento.NO_OK, MSG.FRACASO, false);
            resetCantidadISSC_Mac(txtNumber);
        }
    }
    actualizarDependientesISSC_Mac();
}

function actualizarDependientesISSC_Mac() {
    actualizarPreciosISSC_Mac();
    actualizarObsISSC_Mac();
    activarComponentesVistaISSC_Mac();
}

function verificarActividadISSC_Mac(numServicio) {
    try {
        var o = {
            numServicio: numServicio,
            caption: "#mensajeISSC_Mac",
            exito: function() {
            },
            error: function() {
                resetCantidadISSC_Mac("#" + txtCantActISSC_Mac + numServicio);
            },
            complete: function(servicio) {
                addAsientoServicioValidadoLocalISSC_Mac(servicio);
            }
        };
        verificarAsientoActividad_Mac(o);
    } catch (e) {
        console.log(e);
    }
}



function activarComponentesVistaISSC_Mac() {
    dhTabs("#tabsISSC_Mac", [TAB_ISSC_Mac.REPRESENTANTE]);
}

function eliminarFilaISSC_Mac(numServicio) {
    var dataTmp = [];
    $("#listServiciosISSC_Mac").delRowData(numServicio);
    $("#listServiciosISSC_Mac").trigger('reloadGrid');
    dataTmp = eval($("#listServiciosISSC_Mac").getGridParam('data'));
    if (dataTmp.length === 0) {
        $("#txtIdAreaResISSC_Mac").val("");
        $("#txtDescAreaResISSC_Mac").val("");
    }
    vaciarListaActividadesISSC_Mac();
    actualizarPreciosISSC_Mac();
    actualizarObsISSC_Mac();
    adcoui("#btnAddServicioISSC_Mac", true);
    setMensaje("#mensajeISSC_Mac", "INGRESE EL SERVICIO Y LUEGO SUS ACTIVIDADES", MSG.INFO2);
    $("#txtIdServicioISSC_Mac").focus();
}

function vaciarListaActividadesISSC_Mac() {
    $("input[id^='" + txtCantActISSC_Mac + "']").val("0");
    $("input[id^='" + txtCantActISSC_Mac + "']").unbind();
    $("#listActividadesISSC_Mac").clearGridData();
    $("#listActividadesISSC_Mac").trigger('reloadGrid');
}

function llenarDatosPredio_ISSC_Mac(direccionPredio) {
    $(".clPDDepPredISSC_Mac").attr("disabled", true);
    $("#chkMismaProvDistPredISSC_Mac").attr("disabled", true);
    $("#txtIdProvinciaPredISSC_Mac").val(direccionPredio.idProvincia);
    $("#txtDescProvinciaPredISSC_Mac").val(direccionPredio.descProvincia);
    $("#txtIdDistritoPredISSC_Mac").val(direccionPredio.idDistrito);
    $("#txtDescDistritoPredISSC_Mac").val(direccionPredio.descDistrito);
    $("#txtNumZonaPredISSC_Mac").val(direccionPredio.numZona);
    $("#txtTipoZonaPredISSC_Mac").val(direccionPredio.tipoZona);
    $("#txtDescZonaPredISSC_Mac").val(direccionPredio.descZona);
    $("#txtNumViaPredISSC_Mac").val(direccionPredio.numVia);
    $("#txtTipoViaPredISSC_Mac").val(direccionPredio.tipoVia);
    $("#txtDescViaPredISSC_Mac").val(direccionPredio.descVia);
    $("#txtMznPredISSC_Mac").val(direccionPredio.manzana);
    $("#txtLotePredISSC_Mac").val(direccionPredio.lote);
    $("#txtNumeroPredISSC_Mac").val(direccionPredio.numero);
    $("#txtRefDirPredISSC_Mac").val(direccionPredio.referencia);
    $("#txtDirPredISSC_Mac").val(direccionPredio.direccionCompleta);
    $("#btnAceptarDirPredISSC_Mac").button("option", "disabled", true);
    //cambiamos mensaje de lugar de registro de solicitud
    if (direccionPredio.idProvincia != $("#txtHIdProvinciaSolicitudISSC_Mac").val() || direccionPredio.idDistrito != $("#txtHIdDistritoSolicitudISSC_Mac").val()) {
        usarProvDistrSuministroISSC_Mac = true;
        $("#txtLugarSolISSC_Mac").html("AL SELECCIONAR SUMINISTRO, LA <strong>SOLICITUD SE REGISTRAR&Aacute; EN " + direccionPredio.descProvincia + " - " + direccionPredio.descDistrito + "</strong>");
    }
    
}

function crearDialogFactura_ISSC() {
    crearDialog({
        div: "#dialog-GuardarPreguntarFacturaISSC_Mac",
        escape: true,
        titulo: "SOLICITUD DE SERVICIO COLATERAL",
        funcionOpen: null,
        ancho: 480,
        alto: 200,
        contenido: "<center>EL SOLICITANTE ES PERSONA JUR&Iacute;DICA, </BR> &#191; DESEA GUARDAR LA SOLICITUD DE SERVICIO COLATERAL? &#191; QU\xC9 DOCUMENTO DESEA EMITIR: RECIBO COLATERAL O SOLICITAR FACTURA ELECTR&Oacute;NICA?</BR></BR><label id='lblMensajePreguntaFacturaISSC'></label></center>",
        botones: [
            {
                text: "SI, RECIBO COLATERAL",
                click: function () {
                    guardarSolicitudServicioISSC_Mac(true, false);
                }
            },
            {
                text: "SI, SOLICITAR FACTURA ELECTRONICA",
                click: function () {
                    guardarSolicitudServicioISSC_Mac(true, true);
                }
            }, {
                text: "NO, CANCELAR",
                click: function () {
                    $("#dialog-GuardarPreguntarFacturaISSC_Mac").dialog('close');
                }
            }
        ],
        funcionClose: function() {
            adBotonesDialogPreguntarFacturaISSC(true);
        }
    });
}


function adBotonesDialogPreguntarFacturaISSC(modo) {
    adButtonDialog({
        dialog: "#dialog-GuardarPreguntarFacturaISSC_Mac",
        buttonText: "SI, RECIBO COLATERAL",
        habilitado: modo
    });
    adButtonDialog({
        dialog: "#dialog-GuardarPreguntarFacturaISSC_Mac",
        buttonText: "SI, SOLICITAR FACTURA ELECTRONICA",
        habilitado: modo
    });
    adButtonDialog({
        dialog: "#dialog-GuardarPreguntarFacturaISSC_Mac",
        buttonText: "NO, CANCELAR",
        habilitado: modo
    });
}
