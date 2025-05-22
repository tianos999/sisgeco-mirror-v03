/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var listaCategoriasVentaAguaVA_Mac;
var listaMotivoVentaAguaVA_Mac;
var listaTipoPagoVentaAguaVA_Mac;
var idProvinciaVA_Mac;
var idDistritoVA_Mac;
var idCategoriaVA_Mac;
var precioM3VA_Mac;
var listaConceptoVentaAguaVA_Mac = {
    COMERCIAL: "1",
    ZONAS_DESABASTECIDAS: "2",
    USUARIOS_DESABASTECIDOS: "3",
    RIEGO_DE_TERRENOS: "4"
};

function inicializar_mac_ventaAgua(listas, fechaActual) {
    crearComponentesVA_Mac(listas, fechaActual);
    asignarEventosVA_Mac();
    iniciarVA_Mac();
}

function crearComponentesVA_Mac(listas, fechaActual) {
    cargaDataAutoComp(listas.listaTipoVentaAgua, "#txtIdConceptoVentaVA_Mac", "#txtDescConceptoVentaVA_Mac", "#btnAceptarVA_Mac", function(a) {
        iniciarVA_Mac();
        setMensaje("#mensajeVA_Mac", "", 0);
        setMensaje("#motivoVA_Mac", "", 0);
        $("#tabsVA_Mac").tabs("option", "selected", 0);
        $('#tabsVA_Mac').tabs({
            disabled: [1,2]
        });
    }, 1);
    cargaDataAutoComp(listas.listaMotivoVentaAgua, "#txtIdMotivoVentaVA_Mac", "#txtDescMotivoVentaVA_Mac", "#txtIdCategoriaVA_Mac", null, 1);
    cargaDataAutoComp(listas.listaTipoPagoVentaAgua, "#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", "#txtNumZonaDesVA_Mac", null, 1);
    cargaDataAutoComp(listas.listaMedioDespacho, "#txtIdMedioDespachoVA_Mac", "#txtDescMedioDespachoVA_Mac", "#txtTarProVA_Mac", null, 1, '8035');
    cargaDataAutoComp($.grep(listas.listaTipoDocs, function(tipoDoc){return tipoDoc.id === TIPO_DOCUMENTO.DNI || tipoDoc.id === TIPO_DOCUMENTO.CARNET_EXTRANJERIA;}), "#txtIdTipoDocChoferVA_Mac", "#txtDescTipoDocChoferVA_Mac", "#txtDocChoferVA_Mac",function () {
                setMaxLengthToTextNumDoc("#txtIdTipoDocChoferVA_Mac", "#txtDocChoferVA_Mac");
            }, 1, null);

    saltoSiguiente("#txtNumZonaDesVA_Mac", "#txtNumViaDesVA_Mac");
    saltoSiguiente("#txtNumViaDesVA_Mac", "#txtReferenciaDestinoVA_Mac");
    saltoSiguiente("#txtReferenciaDestinoVA_Mac", "#btnRealizaVentaVA_Mac");

    listaTipoVentaAguaVA_Mac = listas.listaTipoVentaAgua;
    listaMotivoVentaAguaVA_Mac = listas.listaMotivoVentaAgua;
    listaTipoPagoVentaAguaVA_Mac = listas.listaTipoPagoVentaAgua;
    listaCategoriasVentaAguaVA_Mac = listas.listaCategorias;
    idProvinciaVA_Mac = "-1";
    idDistritoVA_Mac = "-1";
    idCategoriaVA_Mac = "-1";
    precioM3VA_Mac = null;

    $("#btnRecargarVA_Mac").button();
    estilizaBoton("#btnRecargarVA_Mac", BTN.NUEVO);
    $("#btnGetPrecioMotCatVA_Mac").button();
    estilizaBoton("#btnGetPrecioMotCatVA_Mac", BTN.BUSCAR);
    $("#btnBuscarInfoSuministroVA_Mac").button();
    estilizaBoton("#btnBuscarInfoSuministroVA_Mac", BTN.BUSCAR);
    $("#btnAceptarVA_Mac").button();
    estilizaBoton("#btnAceptarVA_Mac", BTN.ACEPTAR);
    $("#btnRealizaVentaVA_Mac").button();
    estilizaBoton("#btnRealizaVentaVA_Mac", BTN.ACEPTAR);
    $("#btnImpReciboVA_Mac").button();
    estilizaBoton("#btnImpReciboVA_Mac", BTN.IMPRIMIR);
    $("#btnImpSolicitudVA_Mac").button();
    estilizaBoton("#btnImpSolicitudVA_Mac", BTN.IMPRIMIR);
    $("#btnCerrarVA_Mac").button();
    estilizaBoton("#btnCerrarVA_Mac", BTN.CANCELAR);
    $("#btnAceptarDirSoliVA_Mac").button();
    estilizaBoton("#btnAceptarDirSoliVA_Mac", BTN.ACEPTAR);
    $("#btnRegresarVA_Mac").button();
    estilizaBoton("#btnRegresarVA_Mac", BTN.ATRAS_REGRESAR);
    $("#btnBuscarCisternaVA_Mac").button();
    estilizaBoton("#btnBuscarCisternaVA_Mac", BTN.BUSCAR);
    $("#btnBuscarChoferVA_Mac").button();
    estilizaBoton("#btnBuscarChoferVA_Mac", BTN.BUSCAR);

    crearDialogMensajeConfirmacion("#dialog-cierreVentaAgua", null, function() {
        cerrarPestania();
    }, null, "DESEA CERRAR EL VENTA DE AGUA");
    crearDialogMensajeConfirmacion("#dialog-realizaVentaAgua", null, function() {
        venderAguaVA_Mac();
    }, null, "DESEA REGISTRAR EL VENTA DE AGUA");
    crearDialogMensajeConfirmacion("#dialog-regresarVA_Mac", null, function () {
        cargaDinamicoComercial($("#idFlujoVA_Mac").val(), "atras", "#ventaAguaInicialPadre");
    }, null, '\u00BFDESEA REGRESAR A ELEGIR UNA NUEVA LOCALIDAD?');            
    crearDialogMensajeConfirmacion("#dialog-registrarCisternaVA_Mac", null, function () {
        registrarCisternaNoEncontradaVA_Mac();
    }, null, '\xBF EST\xC1 SEGURO QUE DESEA GUARDAR LOS DATOS DE LA CISTERNA NO ENCONTRADA \x3F');
    crearDialogMensajeConfirmacion("#dialog-registrarChoferVA_Mac", null, function () {
        registrarChoferNoEncontradoVA_Mac();
    }, null, '\xBF EST\xC1 SEGURO QUE DESEA GUARDAR LOS DATOS DEL CHOFER NO ENCONTRADO \x3F');

    cargaDataAutoComp(listas.listaProvincias, "#txtIdProvinciaSoliVA_Mac", "#txtDescProvinciaSoliVA_Mac", "#txtIdDistritoSoliVA_Mac",
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoSoliVA_Mac", "#txtDescDistritoSoliVA_Mac", "#txtNumZonaSoliVA_Mac",
                        function(idDistrito) {
                            $(".clPDDepSoliVA_Mac").attr("disabled", false);
                            obtenerZonas(idProvincia, idDistrito, "#txtNumZonaSoliVA_Mac", "#txtTipoZonaSoliVA_Mac", "#txtDescZonaSoliVA_Mac", "#txtNumViaSoliVA_Mac");
                            obtenerVias(idProvincia, idDistrito, "#txtNumViaSoliVA_Mac", "#txtTipoViaSoliVA_Mac", "#txtDescViaSoliVA_Mac", "#txtMznSoliVA_Mac");
                        }, null, true);
            });

    cargaDataAutoComp(listas.listaCategorias, "#txtIdCategoriaVA_Mac", "#txtDescCategoriaVA_Mac", "#txtFechaVencimientoVA_Mac", function(idCategoria) {
    }, null, null);
    $("#tabsVA_Mac").crearTabs();
    crearDatepickersVA_Mac(fechaActual);
}

function getListaAdmitidosVA_Mac(lista, admitidos) {
    var listaReturn = [];
    for (var i in lista) {
        adm:
                for (var j in admitidos) {
            if (lista[i].id == admitidos[j]) {
                listaReturn.push(lista[i]);
                break adm;
            }
        }
    }
    return listaReturn;
}

function asignarComportamientoVA_Mac(isCliente) {
    var idConcepto = $("#txtIdConceptoVentaVA_Mac").val();
    idProvinciaVA_Mac = "-1";
    idDistritoVA_Mac = "-1";
    idCategoriaVA_Mac = "-1";
    precioM3VA_Mac = null;
    resetViewDataVA_Mac();
    adcoui("#btnBuscarInfoSuministroVA_Mac", isCliente);
    adco("#txtNumInscripcionVA_Mac", isCliente);
    adcoui("#btnBuscarClienteSoliVA_Mac", !isCliente);
    adco(".clDocCliSoliVA_Mac", !isCliente);
    adco(".clDatCliSoliVA_Mac", false);
    adco("#txtDescTipoDocSoliVA_Mac", false);

    var listaMotivoVentaAgua;
    var listaTipoPagoVentaAgua;

    switch (idConcepto) {
        case listaConceptoVentaAguaVA_Mac.COMERCIAL:
            if (isCliente) {
                $("#trTipoPagoVA_Mac").html("(*)TIPO DE PAGO &nbsp;&nbsp;&nbsp;");
                listaTipoPagoVentaAgua = getListaAdmitidosVA_Mac(listaTipoPagoVentaAguaVA_Mac, ["1", "2"]);
                cargaDataAutoComp(listaTipoPagoVentaAgua, "#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", "#txtNumZonaDesVA_Mac", function(id) {
                    if (id == 2) {
                        $("#lblRangoVolAutoVA_Mac").html($("#lblHRangoVolAutoVA_Mac").html());
                    } else {
                        $("#lblRangoVolAutoVA_Mac").html("");
                    }
                }, 1);
                $("#trMotivoVentaVA_Mac").html("(*)MOTIVO COMPRA");
                adco("#txtIdMotivoVentaVA_Mac", true);
                listaMotivoVentaAgua = getListaAdmitidosVA_Mac(listaMotivoVentaAguaVA_Mac, ["1", "7"]);
                cargaDataAutoComp(listaMotivoVentaAgua, "#txtIdMotivoVentaVA_Mac", "#txtDescMotivoVentaVA_Mac", "#txtIdTipoPagoVA_Mac", function(idMotivo) {
                    eventMotivoVA_Mac(idMotivo);
                }, 1);
                asignarValorAC("#txtIdMotivoVentaVA_Mac", "#txtDescMotivoVentaVA_Mac", "1");
                $("#trCategoriaVA_Mac").html("(*)CATEGOR&Iacute;A&nbsp;&nbsp;");
                cargaDataAutoComp(listaCategoriasVentaAguaVA_Mac, "#txtIdCategoriaVA_Mac", "#txtDescCategoriaVA_Mac", "#txtFechaVencimientoVA_Mac", function(idCategoria) {}, null, null);
                adco("#txtIdCategoriaVA_Mac", false);
                adco("#txtPrecioVA_Mac", false);
                radco("#txtPrecioVA_Mac", true);
            } else {
                $("#trTipoPagoVA_Mac").html("(*)TIPO DE PAGO &nbsp;&nbsp;&nbsp;");
                listaTipoPagoVentaAgua = getListaAdmitidosVA_Mac(listaTipoPagoVentaAguaVA_Mac, ["1"]);
                cargaDataAutoComp(listaTipoPagoVentaAgua, "#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", "#txtNumZonaDesVA_Mac", null, 1);
                asignarValorAC("#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", "1");
                adco("#txtIdTipoPagoVA_Mac", false);
                $("#trMotivoVentaVA_Mac").html("(*)MOTIVO COMPRA");
                listaMotivoVentaAgua = getListaAdmitidosVA_Mac(listaMotivoVentaAguaVA_Mac, ["2", "3", "4"]);
                cargaDataAutoComp(listaMotivoVentaAgua, "#txtIdMotivoVentaVA_Mac", "#txtDescMotivoVentaVA_Mac", "#txtIdCategoriaVA_Mac", function(idMotivo) {
                    eventMotivoVA_Mac(idMotivo);
                }, 1);
                asignarValorAC("#txtIdMotivoVentaVA_Mac", "#txtDescMotivoVentaVA_Mac", "4", eventMotivoVA_Mac('4'));//Venta por defecto
                $("#trCategoriaVA_Mac").html("(*)CATEGOR&Iacute;A&nbsp;&nbsp;");
                //cargaDataAutoComp(listaCategoriasVentaAguaVA_Mac, "#txtIdCategoriaVA_Mac", "#txtDescCategoriaVA_Mac", "#txtFechaVencimientoVA_Mac", function(idCategoria) {}, null, null);
                adco("#txtIdCategoriaVA_Mac", false);
                adco("#txtPrecioVA_Mac", false);
                radco("#txtPrecioVA_Mac", true);
            }
            break;
        case listaConceptoVentaAguaVA_Mac.ZONAS_DESABASTECIDAS:
            $("#trTipoPagoVA_Mac").html("(*)TIPO DE PAGO &nbsp;&nbsp;&nbsp;");
            listaTipoPagoVentaAgua = getListaAdmitidosVA_Mac(listaTipoPagoVentaAguaVA_Mac, ["3"]);
            cargaDataAutoComp(listaTipoPagoVentaAgua, "#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", "#txtNumZonaDesVA_Mac", null, 1);
            asignarValorAC("#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", "3");
            adco("#txtIdTipoPagoVA_Mac", false);
            $("#trMotivoVentaVA_Mac").html("(*)MOTIVO COMPRA");
            adco("#txtIdMotivoVentaVA_Mac", false);
            listaMotivoVentaAgua = getListaAdmitidosVA_Mac(listaMotivoVentaAguaVA_Mac, ["1"]);
            cargaDataAutoComp(listaMotivoVentaAgua, "#txtIdMotivoVentaVA_Mac", "#txtDescMotivoVentaVA_Mac", "#txtIdCategoriaVA_Mac", function(idMotivo) {
                eventMotivoVA_Mac(idMotivo);
            }, 1);
            asignarValorAC("#txtIdMotivoVentaVA_Mac", "#txtDescMotivoVentaVA_Mac", "1");
            $("#trCategoriaVA_Mac").html("CATEGOR&Iacute;A&nbsp;&nbsp;");
            adco("#txtIdCategoriaVA_Mac", false);
            adco("#txtPrecioVA_Mac", false);
            radco("#txtPrecioVA_Mac", true);
            $(".trDestinoAguaVA_Mac").show();
            break;
        case listaConceptoVentaAguaVA_Mac.USUARIOS_DESABASTECIDOS:
            $("#trTipoPagoVA_Mac").html("(*)TIPO DE PAGO &nbsp;&nbsp;&nbsp;");
            listaTipoPagoVentaAgua = getListaAdmitidosVA_Mac(listaTipoPagoVentaAguaVA_Mac, ["3"]);
            cargaDataAutoComp(listaTipoPagoVentaAgua, "#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", "#txtNumZonaDesVA_Mac", null, 1);
            asignarValorAC("#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", "3");
            adco("#txtIdTipoPagoVA_Mac", false);
            $("#trMotivoVentaVA_Mac").html("(*)MOTIVO COMPRA");
            adco("#txtIdMotivoVentaVA_Mac", false);
            listaMotivoVentaAgua = getListaAdmitidosVA_Mac(listaMotivoVentaAguaVA_Mac, ["1"]);
            cargaDataAutoComp(listaMotivoVentaAgua, "#txtIdMotivoVentaVA_Mac", "#txtDescMotivoVentaVA_Mac", "#txtIdCategoriaVA_Mac", function(idMotivo) {
                eventMotivoVA_Mac(idMotivo);
            }, 1);
            asignarValorAC("#txtIdMotivoVentaVA_Mac", "#txtDescMotivoVentaVA_Mac", "1");
            $("#trCategoriaVA_Mac").html("(*)CATEGOR&Iacute;A&nbsp;&nbsp;");
            cargaDataAutoComp(listaCategoriasVentaAguaVA_Mac, "#txtIdCategoriaVA_Mac", "#txtDescCategoriaVA_Mac", "#txtFechaVencimientoVA_Mac", function(idCategoria) {
            }, null, null);
            adco("#txtIdCategoriaVA_Mac", false);
            adco("#txtPrecioVA_Mac", false);
            radco("#txtPrecioVA_Mac", true);
            $(".trDestinoAguaVA_Mac").show();
            break;
        case listaConceptoVentaAguaVA_Mac.RIEGO_DE_TERRENOS:
            $("#trTipoPagoVA_Mac").html("(*)TIPO DE PAGO &nbsp;&nbsp;&nbsp;");
            listaTipoPagoVentaAgua = getListaAdmitidosVA_Mac(listaTipoPagoVentaAguaVA_Mac, ["3"]);
            cargaDataAutoComp(listaTipoPagoVentaAgua, "#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", "#txtNumZonaDesVA_Mac", null, 1);
            asignarValorAC("#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", "3");
            adco("#txtIdTipoPagoVA_Mac", false);
            $("#trMotivoVentaVA_Mac").html("(*)MOTIVO COMPRA");
            listaMotivoVentaAgua = getListaAdmitidosVA_Mac(listaMotivoVentaAguaVA_Mac, ["5", "6", "8", "9", "10"]);
            cargaDataAutoComp(listaMotivoVentaAgua, "#txtIdMotivoVentaVA_Mac", "#txtDescMotivoVentaVA_Mac", "#txtIdCategoriaVA_Mac", function(idMotivo) {
                eventMotivoVA_Mac(idMotivo);
            }, 1);
            $("#trCategoriaVA_Mac").html("CATEGOR&Iacute;A&nbsp;&nbsp;");
            cargaDataAutoComp(listaCategoriasVentaAguaVA_Mac, "#txtIdCategoriaVA_Mac", "#txtDescCategoriaVA_Mac", "#txtFechaVencimientoVA_Mac", function(idCategoria) {
            }, null, null);
            adco("#txtIdCategoriaVA_Mac", false);
            adco("#txtPrecioVA_Mac", false);
            radco("#txtPrecioVA_Mac", true);
            $(".trDestinoAguaVA_Mac").show();
            break;
    }
    adcoui("#btnRealizaVentaVA_Mac", true);
    if (isCliente === true) {
        $("#txtNumInscripcionVA_Mac").focus();
    } else {
        $("#txtIdTipoDocSoliVA_Mac").focus();
    }
}

function eventMotivoVA_Mac(idMotivo) { 
    var idConcepto = $("#txtIdConceptoVentaVA_Mac").val();
    var noCliente = valch("#rdoClienteNoVA_Mac");
    var listaCategoriasVentaAgua;
    $("#trCategoriaVA_Mac").html("(*)CATEGOR&Iacute;A&nbsp;&nbsp;");
    if (idConcepto == "1" && noCliente === true) {
        switch (idMotivo) {
            case "2":
                adco("#txtIdCategoriaVA_Mac", true);
                listaCategoriasVentaAgua = getListaAdmitidosVA_Mac(listaCategoriasVentaAguaVA_Mac, ["1", "2"]);
                cargaDataAutoComp(listaCategoriasVentaAgua, "#txtIdCategoriaVA_Mac", "#txtDescCategoriaVA_Mac", "#btnGetPrecioMotCatVA_Mac", function(idCategoria) {
                    resetTxtMontosVA_Mac();
                    idCategoriaVA_Mac = idCategoria;
                    getPrecioM3EnDistritoCategoriaVA_Mac();
                }, null, null);
                resetTxtMontosVA_Mac();
                $("#trCategoriaVA_Mac").html("(*)CATEGOR&Iacute;A&nbsp;&nbsp;");
                $("#txtIdCategoriaVA_Mac").val("");
                $("#txtDescCategoriaVA_Mac").val("");
                $(".csAutorizadoPorVA_Mac").show();
                saltoSiguiente("#txtCantidadVA_Mac", "#txtAutorizadoPorVA_Mac", "num");
                saltoSiguiente("#txtAutorizadoPorVA_Mac", "#txtNumZonaDesVA_Mac", "car");
                adcoui("#btnGetPrecioMotCatVA_Mac", true);
                break;
            case "3":
                adco("#txtIdCategoriaVA_Mac", false);
                $("#trCategoriaVA_Mac").html("CATEGOR&Iacute;A&nbsp;&nbsp;");
                $("#txtIdCategoriaVA_Mac").val("");
                $("#txtDescCategoriaVA_Mac").val("");
                adcoui("#btnGetPrecioMotCatVA_Mac", false);
                resetTxtMontosVA_Mac();
                adco("#txtPrecioVA_Mac", true);
                radco("#txtPrecioVA_Mac", false);
                setMensaje("#mensajeVA_Mac", "INGRESE EL PRECIO DEL M<sup>3</sup> DE AGUA Y LA PERSONA QUE HA AUTORIZADO LA EMISION", 1);
                saltoSiguiente("#txtCantidadVA_Mac", "#txtPrecioVA_Mac", "num");
                saltoSiguiente("#txtPrecioVA_Mac", "#txtAutorizadoPorVA_Mac", "num", 3);
                saltoSiguiente("#txtAutorizadoPorVA_Mac", "#txtNumZonaDesVA_Mac", "car");
                $("#txtPrecioVA_Mac").focus();
                $(".csAutorizadoPorVA_Mac").show();
                break;
            case "4":
                adco("#txtIdCategoriaVA_Mac", true);
                listaCategoriasVentaAgua = getListaAdmitidosVA_Mac(listaCategoriasVentaAguaVA_Mac, ["4"]);
                cargaDataAutoComp(listaCategoriasVentaAgua, "#txtIdCategoriaVA_Mac", "#txtDescCategoriaVA_Mac", "#btnGetPrecioMotCatVA_Mac", function(idCategoria) {
                    resetTxtMontosVA_Mac();
                    idCategoriaVA_Mac = idCategoria;
                    getPrecioM3EnDistritoCategoriaVA_Mac();
                }, null, null);
                resetTxtMontosVA_Mac();
                $(".csAutorizadoPorVA_Mac").hide();
                $("#trCategoriaVA_Mac").html("(*)CATEGOR&Iacute;A&nbsp;&nbsp;");
                $("#txtIdCategoriaVA_Mac").val("");
                $("#txtDescCategoriaVA_Mac").val("");
                saltoSiguiente("#txtCantidadVA_Mac", "#btnRealizaVentaVA_Mac", "num");
                adcoui("#btnGetPrecioMotCatVA_Mac", true);
                break;
            default:
                $(".csAutorizadoPorVA_Mac").hide();
                adcoui("#btnGetPrecioMotCatVA_Mac", false);
                break;
        }
    } else {
        if (idConcepto == 1 && !noCliente) {
            switch (idMotivo) {
                case "7":
                    asignarValorAC("#txtIdCategoriaVA_Mac", "#txtDescCategoriaVA_Mac", "4");//industrial si el motivo es construccion
                    getPrecioM3EnDistritoCategoriaVA_Mac();
                    setTimeout(function() {
                        adcoui("#btnGetPrecioMotCatVA_Mac", false);
                    }, 400);
                    break;
                default:
                    asignarValorAC("#txtIdCategoriaVA_Mac", "#txtDescCategoriaVA_Mac", idCategoriaVA_Mac);
                    $("#txtPrecioVA_Mac").val(Number(precioM3VA_Mac).toFixed(3));
                    break;
            }
        }
    }
}

function resetViewDataVA_Mac() {
    adcoui("#btnGetPrecioMotCatVA_Mac", false);

    $("#txtNumInscripcionVA_Mac").val("");
    $("#txtDirSoliVA_Mac").val("");
    $(".clDocCliSoliVA_Mac").val("");
    $(".clDatCliSoliVA_Mac").val("");
    $("#txtDocSoliVA_Mac").attr("readonly", false);
    adcoui("#btnAceptarDirSoliVA_Mac", false);
    $("#motivoVA_Mac").html("");
    mdch("#rdoTipoAguaPotVA_Mac", true);
    //    adco("#rdoTipoAguaDecVA_Mac", false);
    //    mdch("#rdoTipoAguaDecVA_Mac", false);
    $("#txtIdMotivoVentaVA_Mac").val("");
    $("#txtDescMotivoVentaVA_Mac").val("");
    radco("#txtIdMotivoVentaVA_Mac", false);
    adco("#txtIdMotivoVentaVA_Mac", true);
    $("#txtIdCategoriaVA_Mac").val("");
    $("#txtDescCategoriaVA_Mac").val("");
    radco("#txtIdCategoriaVA_Mac", false);
    adco("#txtIdCategoriaVA_Mac", true);
    $("#txtIdTipoPagoVA_Mac").val("");
    $("#txtDescTipoPagoVA_Mac").val("");
    $("#lblHRangoVolAutoVA_Mac").html("");
    $("#lblRangoVolAutoVA_Mac").html("");
    radco("#txtIdTipoPagoVA_Mac", false);
    adco("#txtIdTipoPagoVA_Mac", true);
    adco("#txtPrecioVA_Mac", true);
    radco("#txtPrecioVA_Mac", false);
    $(".csAutorizadoPorVA_Mac").hide();
    $("#trMotivoVentaVA_Mac").html("(*)MOTIVO COMPRA");
    $("#trCategoriaVA_Mac").html("(*)CATEGOR&Iacute;A&nbsp;&nbsp;");
    $("#trTipoPagoVA_Mac").html("(*)TIPO DE PAGO &nbsp;&nbsp;&nbsp;");
    resetTxtMontosVA_Mac();
}

function asignarEventosVA_Mac() {
    $("#rdoClienteSiVA_Mac").click(function() { 
        $("#tabsVA_Mac").tabs("select" , 0 );
        $("#tabsVA_Mac").tabs({disabled: [2]});        
        asignarComportamientoVA_Mac(true);
    });
    $("#rdoClienteNoVA_Mac").click(function() {
        $("#tabsVA_Mac").tabs({disabled: []});
        asignarComportamientoVA_Mac(false);
    });

    $("#btnRecargarVA_Mac").click(function() {
        var data = new Object();
        data.id_provincia= $("#txtHIdProvinciaVA_Mac").val();
        data.id_distrito= $("#txtHIdDistritoVA_Mac").val();
        data.provincia= $("#txtHDescProvinciaVA_Mac").val();
        data.distrito= $("#txtHDescDistritoVA_Mac").val();
        cargaDinamicoComercial($("#idFlujoVA_Mac").val(), "recargar", "#ventaAguaInicialPadre", data);
    });
    $("#btnAceptarVA_Mac").click(function() {
        iniciarVentaVA_Mac();
    });
    $("#btnRealizaVentaVA_Mac").click(function() {
        evaluarGuardarVA_Mac();
    });

    $("#btnRegresarVA_Mac").click(function() {
        $("#dialog-regresarVA_Mac").dialog('open');
    });

    $("#btnBuscarInfoSuministroVA_Mac").click(function() {
        var disabled = $("#txtNumInscripcionVA_Mac").attr("disabled");
        if (disabled) {
            $("#txtNumInscripcionVA_Mac").val("");
            $("#txtDirSoliVA_Mac").val("");
            $(".clDocCliSoliVA_Mac").val("");
            $(".clDatCliSoliVA_Mac").val("");
            $("#txtDocSoliVA_Mac").attr("readonly", false);
            adcoui("#btnAceptarDirSoliVA_Mac", false);
            $("#motivoVA_Mac").html("");
            adco("#txtNumInscripcionVA_Mac", true);
            $("#txtNumInscripcionVA_Mac").focus();
        } else {
            evaluarbuscarInfoSuministroVA_Mac();
        }
    });

    buscaEscogeSuministro({
        input: '#txtNumInscripcionVA_Mac',
        btn: '#btnBuscarInfoSuministroVA_Mac'
    });

    $("#txtPrecioVA_Mac").blur(calcularYAsignarTotalVA_Mac);
    $("#txtCantidadVA_Mac").blur(calcularYAsignarTotalVA_Mac);

    $("#btnImpReciboVA_Mac").click(function() {
        var numSolicitud = $("#txtHNumSolicitudVA_Mac").val();
        if (numSolicitud.length == 0) {
            setMensaje("#mensajeVA_Mac", "NO SE PUEDE IMPRIMIR RECIBO DEBIDO A QUE NO SE HA REGISTRADO SOLICITUD DE VENTA DE AGUA", 3);
        } else {
            $.download('GenerarRep_Mac_Recibo_Solitud.htm', 'filename=reporte&format=pdf&nro_solicitud=' + numSolicitud, "btnImpReciboVA_Mac", "mensajeVA_Mac", "GENERANDO RECIBO", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
        }
    });
    $("#btnImpSolicitudVA_Mac").click(function() {
        var numSolicitud = $("#txtHNumSolicitudVA_Mac").val();
        if (numSolicitud.length == 0) {
            setMensaje("#mensajeVA_Mac", "NO SE PUEDE IMPRIMIR SOLICITUD DEBIDO A QUE NO SE HA REGISTRADO SOLICITUD DE VENTA DE AGUA", 3);
        } else {
            var tipo = 2;
            $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm','filename=SolicitudServicio&tipo='+tipo+'&format=pdf&duplicado=false&nro_solicitud=' + numSolicitud,"btnImpSolicitudVA_Mac","mensajeVA_Mac", "GENERANDO SOLICITUD","SOLICITUD GENERADA CORRECTAMENTE","OCURRIO UN ERROR EL GENERAR RECIBO");
//            $.downloadReporte("solicitudAccesoServicios.htm", {
//                numSolicitud: numSolicitud,
//                tipo: 2,
//                duplicado: false
//            });
        }
    });
    $("#btnCerrarVA_Mac").click(function() {
        $("#dialog-cierreVentaAgua").dialog("open");
    });

    $("#btnAceptarDirSoliVA_Mac").click(function() {
        var comp = [{
                id: "#txtIdProvinciaSoliVA_Mac",
                descripcion: "PROVINCIA"
            }, {
                id: "#txtIdDistritoSoliVA_Mac",
                descripcion: "DISTRITO"
            }, {
                id: "#txtNumZonaSoliVA_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaSoliVA_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeVA_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN SOLICITANTE: " + mensaje + "</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaSoliVA_Mac").val(), $("#txtDescZonaSoliVA_Mac").val(), $("#txtTipoViaSoliVA_Mac").val(),
                    $("#txtDescViaSoliVA_Mac").val(), $("#txtMznSoliVA_Mac").val(), $("#txtLoteSoliVA_Mac").val(), $("#txtNumeroSoliVA_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeVA_Mac").html("<span class='lbFracaso'>EN SOLICITANTE,  " + rptaDir.error + "</span>");
                $("#txtDirSoliVA_Mac").val("");
                gotoHead();
            }
            else {
                if (rptaDir.dir != null) {
                    $("#mensajeVA_Mac").html("");
                    $("#txtDirSoliVA_Mac").val(rptaDir.dir);
                    idProvinciaVA_Mac = $("#txtIdProvinciaSoliVA_Mac").val();
                    idDistritoVA_Mac = $("#txtIdDistritoSoliVA_Mac").val();
                    $("#txtIdCompRegVA_Mac").focus();
                }
            }
        }
    });

    $("#btnGetPrecioMotCatVA_Mac").click(function() {

        var disabled = $("#txtIdCategoriaVA_Mac").attr("disabled");
        if (disabled) {
            resetTxtMontosVA_Mac();
            $("#txtIdCategoriaVA_Mac").val("");
            $("#txtDescCategoriaVA_Mac").val("");
            $("#txtIdCategoriaVA_Mac").attr("disabled", false);
            $("#txtIdCategoriaVA_Mac").focus();
        } else {
            var comp = [{
                    id: "#txtIdProvinciaSoliVA_Mac",
                    descripcion: "PROVINCIA"
                }, {
                    id: "#txtIdDistritoSoliVA_Mac",
                    descripcion: "DISTRITO"
                }, {
                    id: "#txtDirSoliVA_Mac",
                    descripcion: "DIRECCION"
                }, {
                    id: "#txtIdCategoriaVA_Mac",
                    descripcion: "CATEGORIA"
                }];
            var mensaje = evaluarCamposVacios(comp);
            if ($.trim(mensaje).length != 0) {
                $("#mensajeVA_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN SOLICITANTE: " + mensaje + ", COMPLETE Y ACEPTE DIRECCION</span>");
                return;
            }

            if ($("#txtIdProvinciaSoliVA_Mac").val() != idProvinciaVA_Mac || $("#txtIdDistritoSoliVA_Mac").val() != idDistritoVA_Mac) {
                $("#mensajeVA_Mac").html("<span class='lbFracaso'>UD. HA ESCOGIDO UNA PROVINCIA O DISTRITO DIFERENTE A LA QUE VA A BUSCAR</span>");
                return;
            }

            getPrecioM3EnDistritoCategoriaVA_Mac();
        }

    });
    
    $("#btnBuscarCisternaVA_Mac").click(function(){
        if($("#txtPlacaCisternaVA_Mac").is(":disabled")){
            adco("#txtPlacaCisternaVA_Mac", true);
            radco("#txtPlacaCisternaVA_Mac", false);
            $("#txtPlacaCisternaVA_Mac").focus();
        }else if(!hayCamposVaciosCisternaVA_Mac()){
            buscarCisternaVA_Mac();
        }        
    });
    
    $("#btnBuscarChoferVA_Mac").click(function(){
        if($("#txtIdTipoDocChoferVA_Mac").is(":disabled")){
            adco("#txtIdTipoDocChoferVA_Mac", true);
            radco("#txtIdTipoDocChoferVA_Mac", false);
            adco("#txtDocChoferVA_Mac", true);
            radco("#txtDocChoferVA_Mac", false);
            $("#txtIdTipoDocChoferVA_Mac").focus();
        }else if(!hayCamposVaciosChoferVA_Mac()){
            buscarChoferVA_Mac();
        }        
    });
    
    $("#chkRegistrarCisternaVA_Mac").click(function(){
        if (valch($(this))){
            if(!hayDatosVaciosCisternaVA_Mac()){
                $("#dialog-registrarCisternaVA_Mac").dialog("open");
            }else{
                mdch($(this), false);
            }
        }
    });
    
    $("#chkRegistrarChoferVA_Mac").click(function(){
        if (valch($(this))){
            if(!hayDatosVaciosChoferVA_Mac()){
                $("#dialog-registrarChoferVA_Mac").dialog("open");
            }else{
                mdch($(this), false);
            }
        }
    });

    saltoSiguiente("#rdoClienteSiVA_Mac", "#rdoClienteNoVA_Mac");
    saltoSiguiente("#txtPrecioVA_Mac", "#btnRealizaVentaVA_Mac", "num", 3, calcularYAsignarTotalVA_Mac);
    saltoSiguiente("#txtCantidadVA_Mac", "#txtPrecioVA_Mac", "num", 0, calcularYAsignarTotalVA_Mac);
    saltoSiguiente("#txtNumInscripcionVA_Mac", "#btnBuscarInfoSuministroVA_Mac", "num");

    saltoSiguiente("#txtNombresSoliVA_Mac", "#txtApePatSoliVA_Mac", 'car');
    saltoSiguiente("#txtApePatSoliVA_Mac", "#txtApeMatSoliVA_Mac", 'car');
    saltoSiguiente("#txtApeMatSoliVA_Mac", "#txtTelCellSoliVA_Mac", 'car');
    saltoSiguiente("#txtRazSocialSoliVA_Mac", "#txtTelCellSoliVA_Mac", 'car');
    saltoSiguiente("#txtTelCellSoliVA_Mac", "#txtTelFijoSoliVA_Mac", 'car');
    saltoSiguiente("#txtTelFijoSoliVA_Mac", "#txtIdProvinciaSoliVA_Mac", 'car');
    saltoSiguiente("#txtMznSoliVA_Mac", "#txtLoteSoliVA_Mac", 'car');
    saltoSiguiente("#txtLoteSoliVA_Mac", "#txtNumeroSoliVA_Mac", 'num');
    saltoSiguiente("#txtNumeroSoliVA_Mac", "#txtRefDirSoliVA_Mac", 'num');
    saltoSiguiente("#txtRefDirSoliVA_Mac", "#btnAceptarDirSoliVA_Mac", 'car');

    saltoSiguiente("#rdoTipoAguaPotVA_Mac", "#txtCantidadVA_Mac");
    //    saltoSiguiente("#rdoTipoAguaDecVA_Mac" , "#txtCantidadVA_Mac");


    limitarCajaTexto("#txtRefDirSoliVA_Mac", 100);
    depCompDir("#txtDirSoliVA_Mac", [".clDirSoliVA_Mac"]);
    buscaEscogeSuministro({
        input: "#txtNumInscripcionVA_Mac",
        btn: "#btnBuscarInfoSuministroVA_Mac"
    });

    saltoSiguiente("#txtNumCerDesinfeccionVA_Mac", "#txtFechaEmisionVA_Mac");
    saltoSiguiente("#txtFechaEmisionVA_Mac", "#txtFechaCaducidadVA_Mac");
    saltoSiguiente("#txtFechaCaducidadVA_Mac", "#txtIdTipoDocChoferVA_Mac");
    saltoSiguiente("#txtNomChoVA_Mac", "#txtApePatChoVA_Mac");
    saltoSiguiente("#txtApePatChoVA_Mac", "#txtApeMatChoVA_Mac");
    saltoSiguiente("#txtApeMatChoVA_Mac", "#txtDirChoVA_Mac");
    saltoSiguiente("#txtDirChoVA_Mac", "#txtLicChoVA_Mac");
    saltoSiguiente("#txtLicChoVA_Mac", "#txtTelChoVA_Mac");
    saltoSiguiente("#txtTelChoVA_Mac", "#btnRealizaVentaVA_Mac");
    saltoSiguiente("#txtTarProVA_Mac", "#txtAutSanVA_Mac");
    saltoSiguiente("#txtAutSanVA_Mac", "#txtNumCerDesinfeccionVA_Mac");
    saltoSiguiente("#txtPlacaCisternaVA_Mac", "#btnBuscarCisternaVA_Mac");
    saltoSiguiente("#txtDocChoferVA_Mac", "#btnBuscarChoferVA_Mac");
}

function evaluarbuscarInfoSuministroVA_Mac() {
    var eva = [{
            id: "#txtNumInscripcionVA_Mac",
            descripcion: "NUMERO_DE_INSCRIPCION"
        }, {
            id: "#txtIdConceptoVentaVA_Mac",
            descripcion: "TIPO_VENTA"
        }];
    var eval = evaluarCamposVacios(eva);
    if (eval.length !== 0) {
        $("#txtNumInscripcionVA_Mac").focus();
        setMensaje("#mensajeVA_Mac", "CAMPOS FALTANTES " + eval, 3);
        return;
    }
    buscarInfoSuministroVA_Mac();
}

function buscarInfoSuministroVA_Mac() {
    var numInscripcion = $("#txtNumInscripcionVA_Mac").val();
    ajaxGeneral("infoSuministroVentaAgua.htm",
            {
                numInscripcion: numInscripcion,
                idObjetoVenta: $("#txtIdConceptoVentaVA_Mac").val()
            },
    function() {
        adcoui("#btnBuscarInfoSuministroVA_Mac", false);
        setMensaje("#mensajeVA_Mac", "CONSULTANDO SUMINISTRO...", 1);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    var dataSuministro = JSON.parse(data);
                    var cliente = dataSuministro.cliente;
                    llenarDatosClienteVA_Mac(cliente);
                    $("#txtPrecioVA_Mac").val(Number(dataSuministro.precioM3).toFixed(3));
                    setMensaje("#motivoVA_Mac", "(*) " + dataSuministro.motivoTarifa, 1);
                    asignarValorAC("#txtIdCategoriaVA_Mac", "#txtDescCategoriaVA_Mac", dataSuministro.idCategoria);
                    idCategoriaVA_Mac = dataSuministro.idCategoria;
                    precioM3VA_Mac = dataSuministro.precioM3;
                    if (dataSuministro.idCategoria > 0) {
                        adco("#txtIdCategoriaVA_Mac", false);
                        radco("#txtIdCategoriaVA_Mac", true);
                    }
                    setMensaje("#mensajeVA_Mac", mensaje, 2);
                    adco("#txtNumInscripcionVA_Mac", false);
                    comprobarVentaAguaCredito(dataSuministro);
                }, function(error) {
            setMensaje("#mensajeVA_Mac", error, 3);
        }, function(error) {
            setMensaje("#mensajeVA_Mac", error, 3);
        });
    }, function(a, b, error) {
        setMensaje("#mensajeVA_Mac", error, 3);
    }, function() {
        adcoui("#btnBuscarInfoSuministroVA_Mac", true);
    }
    );
}

function llenarDatosClienteVA_Mac(cliente) {
    var clientePK = cliente.tbClientePK;
    $("#txtDocSoliVA_Mac").val(clientePK.idCliente);

    asignarValorAC("#txtIdTipoDocSoliVA_Mac", "#txtDescTipoDocSoliVA_Mac", clientePK.idTipoDocumentoT);

    $("#txtTelCellSoliVA_Mac").val(cliente.celularCliente);
    $("#txtTelFijoSoliVA_Mac").val(cliente.telefonoCliente);
    if (clientePK.idTipoDocumentoT == "2") {
        $("#txtRazSocialSoliVA_Mac").val(cliente.nombreCliente);
        $(".trInstitucionSoliVA_Mac").show();
        $("#txtRazSocialSoliVA_Mac").focus();
        $(".trPersonaSoliVA_Mac").hide();
        //$("#txtApeMatSoliVA_Mac").hide();
    }
    else {
        $(".trInstitucionSoliVA_Mac").hide();
        $(".trPersonaSoliVA_Mac").show();
        $("#txtNombresSoliVA_Mac").val(cliente.nombreCliente);
        $("#txtApePatSoliVA_Mac").val(cliente.apellidoPaterno);
        $("#txtApeMatSoliVA_Mac").val(cliente.apellidoMaterno);
        $("#txtIdCompRegVA_Mac").focus();
    }

    var dir = cliente.to_ClienteDireccion;
    idProvinciaVA_Mac = dir.idProvincia;
    idDistritoVA_Mac = dir.idDistrito;
    $("#txtIdProvinciaSoliVA_Mac").val(dir.idProvincia);
    $("#txtDescProvinciaSoliVA_Mac").val(dir.descProvincia);
    $("#txtIdDistritoSoliVA_Mac").val(dir.idDistrito);
    $("#txtDescDistritoSoliVA_Mac").val(dir.descDistrito);
    $("#txtNumZonaSoliVA_Mac").val(dir.numZona);
    $("#txtTipoZonaSoliVA_Mac").val(dir.tipoZona);
    $("#txtDescZonaSoliVA_Mac").val(dir.descZona);
    $("#txtNumViaSoliVA_Mac").val(dir.numVia);
    $("#txtTipoViaSoliVA_Mac").val(dir.tipoVia);
    $("#txtDescViaSoliVA_Mac").val(dir.descVia);
    $("#txtMznSoliVA_Mac").val(dir.manzana);
    $("#txtLoteSoliVA_Mac").val(dir.lote == "0" ? "" : dir.lote);
    $("#txtNumeroSoliVA_Mac").val(dir.numero == "0" ? "" : dir.numero);
    $("#txtRefDirSoliVA_Mac").val(dir.referencia);
    $("#txtDirSoliVA_Mac").val(dir.direccionCompleta);
}

function getPrecioM3EnDistritoCategoriaVA_Mac() {
    var idDistrito = $("#txtHIdDistritoVA_Mac").val();
    var idProvincia = $("#txtHIdProvinciaVA_Mac").val();
    if (idDistrito !== "" && idProvincia !== "") {
        var dataPost = {
            idProvincia: idProvincia,
            idDistrito: idDistrito,
            idCategoria: $("#txtIdCategoriaVA_Mac").val()
        };
        var url = "getPrecioM3EnDistritoCategoria.htm";
        ajaxGeneral(url, dataPost, function() {
            setMensaje("#mensajeVA_Mac", "OBTENIENDO PRECIO", 1);
            adcoui("#btnGetPrecioMotCatVA_Mac", false);
        }, function(datar) {
            ejecutarSuccessDefault(datar, function(mensaje, data) {
                setMensaje("#mensajeVA_Mac", mensaje, 2);
                $("#txtPrecioVA_Mac").val(data);
                adco("#txtIdCategoriaVA_Mac", false);
            }, function(mensaje) {
                setMensaje("#mensajeVA_Mac", mensaje, 3);
            }, function(mensaje) {
                setMensaje("#mensajeVA_Mac", mensaje, 3);
            });
        }, function(a, b, mensaje) {
            setMensaje("#mensajeVA_Mac", mensaje, 3);

        }, function() {
            adcoui("#btnGetPrecioMotCatVA_Mac", true);
        });
    } else {
        $("#tabsVA_Mac").tabs("option", "selected", 0);
        $("#txtIdTipoDocSoliVA_Mac").unbind('focus');
        $("#txtIdTipoDocSoliVA_Mac").focus();
        setMensaje("#mensajeVA_Mac", "PARA CONTINUAR ES NECESARIO COMPLETAR LOS DATOS DEL SOLICITANTE", 3);
    }
}

function iniciarVentaVA_Mac() {
    iniciarVA_Mac();
    setMensaje("#mensajeVA_Mac", "", 0);
    setMensaje("#motivoVA_Mac", "", 0);
    $("#tabsVA_Mac").tabs("option", "selected", 0);
    $('#tabsVA_Mac').tabs({
        disabled: [1,2]
    });
    var idConceptoVenta = $("#txtIdConceptoVentaVA_Mac").val();
    switch (idConceptoVenta) {
        case listaConceptoVentaAguaVA_Mac.COMERCIAL:
            adco("#rdoClienteSiVA_Mac", true);
            adco("#rdoClienteNoVA_Mac", true);
            setMensaje("#mensajeVA_Mac", "SELECCIONE SI EL SOLICITANTE ES CLIENTE ", 1);
            $("#rdoClienteSiVA_Mac").focus();
            break;
        case listaConceptoVentaAguaVA_Mac.ZONAS_DESABASTECIDAS:
            adco("#rdoClienteSiVA_Mac", true);
            adco("#rdoClienteNoVA_Mac", true);
            $("#rdoClienteSiVA_Mac").focus();
            setMensaje("#mensajeVA_Mac", "SELECCIONE SI EL SOLICITANTE ES CLIENTE ", 1);
            break;
        case listaConceptoVentaAguaVA_Mac.USUARIOS_DESABASTECIDOS:
            adco("#rdoClienteSiVA_Mac", true);
            adco("#rdoClienteNoVA_Mac", false);
            $("#rdoClienteSiVA_Mac").click();
            setMensaje("#mensajeVA_Mac", "INGRESE EL NUMERO DE INSCRIPCION DEL SUMINISTRO SOLICITANTE", 1);
            break;
        case listaConceptoVentaAguaVA_Mac.RIEGO_DE_TERRENOS:
            adco("#rdoClienteSiVA_Mac", false);
            adco("#rdoClienteNoVA_Mac", true);
            $("#rdoClienteNoVA_Mac").click();
            setMensaje("#mensajeVA_Mac", "INGRESE DATOS DEL SOLICITANTE", 1);
            break;
        default:
            $("#txtIdConceptoVentaVA_Mac").focus();
            setMensaje("#mensajeVA_Mac", "SELECCIONE UN CONCEPTO DE VENTA", 3);
            return;
    }

}

function evaluarGuardarVA_Mac() {
    var compSoli = [];
    compSoli.push({
        id: "#txtDocSoliVA_Mac",
        descripcion: "NUM_DOC"
    });
    if ($("#txtIdTipoDocSoliVA_Mac").val() !== TIPO_DOCUMENTO.RUC) {
        compSoli.push({
            id: "#txtNombresSoliVA_Mac",
            descripcion: "NOMBRES"
        }, {
            id: "#txtApePatSoliVA_Mac",
            descripcion: "APELLIDO_PATERNO"
        }, {
            id: "#txtApeMatSoliVA_Mac",
            descripcion: "APELLIDO_MATERNO"
        });
    } else {
        compSoli.push({
            id: "#txtRazSocialSoliVA_Mac",
            descripcion: "RAZON_SOCIAL"
        });
    }
    compSoli.push({
        id: "#txtDirSoliVA_Mac",
        descripcion: "DIRECCI&Oacute;N"
    });

    if ($.trim(evaluarCamposVacios([{
            id: "#txtDirSoliVA_Mac",
            descripcion: "DIRECCION"
        }])).length !== 0) {
        $("#tabsVA_Mac").tabs("option", "selected", 0);
        setMensaje("#mensajeVA_Mac", "CAMPOS FALTANTES EN SOLICITANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N", MSG.FRACASO);
        return;
    }

    var mensajeSoli = evaluarCamposVacios(compSoli);
    if ($.trim(mensajeSoli).length !== 0) {
        $("#tabsVA_Mac").tabs("option", "selected", 0);
        setMensaje("#mensajeVA_Mac", "CAMPOS FALTANTES EN SOLICITANTE: " + mensajeSoli, MSG.FRACASO);
        return;
    }

    var campos = [];
    campos.push({
        id: "#txtCantidadVA_Mac",
        descripcion: "CANTIDAD"
    }, {
        id: "#txtPrecioVA_Mac",
        descripcion: "PRECIO_UNITARIO"
    }, {
        id: "#txtIdTipoPagoVA_Mac",
        descripcion: "TIPO_PAGO"
    });

    var idConceptoVenta = $("#txtIdConceptoVentaVA_Mac").val();
    var isCliente = valch("#rdoClienteSiVA_Mac");
    switch (idConceptoVenta) {
        case listaConceptoVentaAguaVA_Mac.COMERCIAL:
            if (isCliente === true) {
                campos.push({
                    id: "#txtIdCategoriaVA_Mac",
                    descripcion: "CATEGORIA"
                });
            } else {
                campos.push({
                    id: "#txtIdMotivoVentaVA_Mac",
                    descripcion: "MOTIVO_DE_COMPRA"
                });
                var motivo = $("#txtIdMotivoVentaVA_Mac").val();
                if (motivo == "2" || motivo == "3") {
                    campos.push({
                        id: "#txtAutorizadoPorVA_Mac",
                        descripcion: "PERSONA_QUE_HA_AUTORIZADO_LA_EMISION"
                    });
                }
                if (motivo !== "3") {
                    campos.push({
                        id: "#txtIdCategoriaVA_Mac",
                        descripcion: "CATEGORIA"
                    });
                }
            }
            break;
        case listaConceptoVentaAguaVA_Mac.ZONAS_DESABASTECIDAS:
            break;
        case listaConceptoVentaAguaVA_Mac.USUARIOS_DESABASTECIDOS:
            if (isCliente === true) {
                campos.push({
                    id: "#txtIdCategoriaVA_Mac",
                    descripcion: "CATEGORIA"
                });
            }
            break;
        case listaConceptoVentaAguaVA_Mac.RIEGO_DE_TERRENOS:
            if (isCliente === false) {
                campos.push({
                    id: "#txtIdMotivoVentaVA_Mac",
                    descripcion: "MOTIVO_DE_COMPRA"
                });
            }
            break;
        default:
            $("#txtIdConceptoVentaVA_Mac").focus();
            setMensaje("#mensajeVA_Mac", "SELECCIONE UN CONCEPTO DE VENTA", MSG.FRACASO);
            return;
    }

    mensajeSoli = evaluarCamposVacios(campos);
    if ($.trim(mensajeSoli).length !== 0) {
        $("#tabsVA_Mac").tabs("option", "selected", 1);
        setMensaje("#mensajeVA_Mac", "CAMPOS FALTANTES: " + mensajeSoli, MSG.FRACASO);
        return;
    }
    
    var cantidadM3 = Number($("#txtCantidadVA_Mac").val().trim());
    if(cantidadM3 <= 0){
        $("#tabsVA_Mac").tabs("option", "selected", 1);
        setMensaje("#mensajeVA_Mac", "LA CANTIDAD DE METROS C\xDABICOS DEBE SER MAYOR A CERO", MSG.FRACASO);
        $("#txtCantidadVA_Mac").focus();
        return;
    }
    
    if(hayDatosDestinoAguaVaciosVA_Mac(idConceptoVenta))return;

    //    var chkPot = valch("#rdoTipoAguaPotVA_Mac");
    ////    var chkDec = valch("#rdoTipoAguaDecVA_Mac");
    //    if(chkPot == false && chkDec == false){
    //        $("#tabsVA_Mac").tabs("option", "selected",1 );
    //        setMensaje("#mensajeVA_Mac","DEBE SELECCIONAR UN TIPO DE AGUA: POTABLE O DECANTADA ", 3);
    //        return;
    //    }        
    
    /*EVALUAR COMPLEMENTARIOS*/
    if ($("#rdoClienteNoVA_Mac").is(":checked")) { 
        if(hayDatosVaciosCisternaVA_Mac())return;
        if(hayDatosVaciosChoferVA_Mac())return;
    }
    //calcularYAsignarTotalVA_Mac();

    $("#dialog-realizaVentaAgua").dialog("open");
}

function resetTxtMontosVA_Mac() {
    var cero = Number(0);
    $("#txtCantidadVA_Mac").val(cero);
    var cero2 = cero.toFixed(2);
    $("#txtSubTotalVA_Mac").val(cero2);
    $("#txtIGVVA_Mac").val(cero2);
    $("#txtRedondeoVA_Mac").val(cero2);
    $("#txtTotalVA_Mac").val(cero2);
    var cero3 = cero.toFixed(2);
    $("#txtPrecioVA_Mac").val(cero3);
    adco("#txtPrecioVA_Mac", false);
    radco("#txtPrecioVA_Mac", true);
}

function iniciarVA_Mac() {
    $("#txtHNumSolicitudVA_Mac").val("");
    adco("#txtNumInscripcionVA_Mac", false);
    adcoui("#btnGetPrecioMotCatVA_Mac", false);
    adcoui("#btnRealizaVentaVA_Mac", false);
    adcoui("#btnImpReciboVA_Mac", false);
    adcoui("#btnImpSolicitudVA_Mac", false);
    adcoui("#btnBuscarClienteSoliVA_Mac", false);
    adcoui("#btnBuscarInfoSuministroVA_Mac", false);
    adcoui("#btnAceptarDirSoliVA_Mac", false);
    mdch("#rdoClienteSiVA_Mac", false);
    mdch("#rdoClienteNoVA_Mac", false);
    mdch("#rdoTipoAguaPotVA_Mac", true);
    adco("#rdoClienteSiVA_Mac", false);
    adco("#rdoClienteNoVA_Mac", false);
    adco(".clDocCliSoliVA_Mac", false);
    adco(".clDatCliSoliVA_Mac", false);
    $(".clDocCliSoliVA_Mac").val("");
    $(".clDatCliSoliVA_Mac").val("");
    $("#txtNumInscripcionVA_Mac").val("");
    $('#tabsVA_Mac').tabs({
        disabled: [1,2]
    });
    $(".csAutorizadoPorVA_Mac").hide();
    $("#tdRegistrarCisternaVA_Mac").hide();
    $("#tdRegistrarChoferVA_Mac").hide();
    $(".trDestinoAguaVA_Mac").hide();
    $("#txtDirSoliVA_Mac").val("");
    $("#lblHRangoVolAutoVA_Mac").html("");
    $("#lblRangoVolAutoVA_Mac").html("");
    resetTxtMontosVA_Mac();
    habilitarComponentesCisternaVA_Mac(false);
    habilitarComponentesChoferVA_Mac(false);    
    $("#txtIdConceptoVentaVA_Mac").focus();
}

function calcularYAsignarTotalVA_Mac() {
    var cantidad = Number($("#txtCantidadVA_Mac").val()).toFixed(0);
    $("#txtCantidadVA_Mac").val(cantidad);
    setMensaje("#mensajeVA_Mac", "", 0);
    if (cantidad === 0) {
        var cero = Number(0);
        asignarTotalVA_Mac(cero);
        $("#txtCantidadVA_Mac").focus();
        setMensaje("#mensajeVA_Mac", "CANTIDAD DEBE SER MAYOR A 1 m<sup>3</sup>", 3);
        return;
    }
    var precioUnitario = Number($("#txtPrecioVA_Mac").val()).toFixed(3);
    $("#txtPrecioVA_Mac").val(precioUnitario);
    var importe = Number(cantidad * precioUnitario);

    $("#txtSubTotalVA_Mac").val(importe.toFixed(2));
    if (importe == "NaN") {
        return;
    }
    asignarTotalVA_Mac(importe);
}

function asignarTotalVA_Mac(importe) {
    var igvH = $("#igvHVA_Mac").val();
    var imp = "#txtSubTotalVA_Mac";
    var red = "#txtRedondeoVA_Mac";
    var tot = "#txtTotalVA_Mac";
    var igv = "#txtIGVVA_Mac";

    var montos = getMontosCalculados(importe, igvH);

    $(imp).val(montos.importeR);
    $(igv).val(montos.igvR);
    $(red).val(montos.redondeo);
    $(tot).val(montos.total);
}

function venderAguaVA_Mac() {
    var exito = false;
    var url = "registrarSolicitudServicioVentaAgua.htm";
    ajaxGeneral(url, {
        objRegVtaAgua: getDataToSendVA_Mac()
    }, function() {
        setMensaje("#mensajeVA_Mac", "REGISTRANDO VENTA DE AGUA", MSG.INFO);
        adcoui("#btnRealizaVentaVA_Mac", false);
        $("#txtHNumSolicitudVA_Mac").val("");
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            exito = true;
            setMensaje("#mensajeVA_Mac", mensaje, MSG.INFO2);
            var existeRecibo = false;
            var numSolicitud;
            var sdata = String(data);
            var io = sdata.indexOf("&&&");
            if (io > 0) {
                existeRecibo = true;
                numSolicitud = sdata.substr(0, io);
            } else {
                numSolicitud = sdata;
            }
            $("#txtHNumSolicitudVA_Mac").val(numSolicitud);
            adcoui("#btnImpReciboVA_Mac", existeRecibo);
            adcoui("#btnImpSolicitudVA_Mac", true);
        }, function(error) {
            setMensaje("#mensajeVA_Mac", error, MSG.FRACASO);
        }, function(error) {
            setMensaje("#mensajeVA_Mac", error, MSG.FRACASO);
        });
    }, function(a, b, error) {
        setMensaje("#mensajeVA_Mac", error, MSG.EXCEPTION);
    }, function() {
        adcoui("#btnRealizaVentaVA_Mac", !exito);
    });

}

function getDataToSendVA_Mac() {
    return JSON.stringify({
        tbSolicitudDatosComplementariosSolicititante: getDatosSolicitanteVA_Mac(),
        tbSolicitudDatosComplementariosPredio: getDatosSolicitanteVA_Mac(),
        idConceptoVentaT: $("#txtIdConceptoVentaVA_Mac").val(),
        idTipoAgua: valch("#rdoTipoAguaPotVA_Mac") ? $("#rdoTipoAguaPotVA_Mac").val() : $("#rdoTipoAguaDecVA_Mac").val(),
        idCategoria: $("#txtIdCategoriaVA_Mac").val(),
        idMotivoVentaT: $("#txtIdMotivoVentaVA_Mac").val(),
        idTipoPagoT: $("#txtIdTipoPagoVA_Mac").val(),
        valesIguales: false,
        numInscripcion: $("#txtNumInscripcionVA_Mac").val(),
        cantidad: $("#txtCantidadVA_Mac").val(),
        cliente: valch("#rdoClienteSiVA_Mac"),
        precio: $("#txtPrecioVA_Mac").val(),
        autorizadoPor: esn($("#txtAutorizadoPorVA_Mac").val(), false),
        destinoNumZona: $("#txtNumZonaDesVA_Mac").val(),
        destinoNumVia: $("#txtNumViaDesVA_Mac").val(),
        destinoReferencia: esn($("#txtReferenciaDestinoVA_Mac").val(), false),
        observacion: esn($("#txtObservacionVA_Mac").val()),
        toCisterna: getDatosCisternaVA_Mac(),
        toChofer: getDatosChoferVA_Mac(),
        tbSolicitudServicioGenerada: getDatosSolicitudVA_Mac()
    });
}

function getDatosCisternaVA_Mac(){
    return {
        idTipoMedioDespachoT: $("#txtIdMedioDespachoVA_Mac").val().trim(),
        numeroPlaca: $("#txtPlacaCisternaVA_Mac").val().trim(),
        tarjetaPropiedad: $("#txtTarProVA_Mac").val().trim(),
        numAutorizacionSanitaria: $("#txtAutSanVA_Mac").val().trim(),
        numCertificadoDesinfeccion: $("#txtNumCerDesinfeccionVA_Mac").val().trim(),
        fecEmisionCert: $("#txtFechaEmisionVA_Mac").val().trim(),
        fecCaducidadCert: $("#txtFechaCaducidadVA_Mac").val().trim()
    };
}

function getDatosChoferVA_Mac(){
    return {
        idTipoDocumentoT: $("#txtIdTipoDocChoferVA_Mac").val().trim(),
        idChofer: $("#txtDocChoferVA_Mac").val().trim(),
        nombreChofer: $("#txtNomChoVA_Mac").val().trim(),
        apellidoPaterno: $("#txtApePatChoVA_Mac").val().trim(),
        apellidoMaterno: $("#txtApeMatChoVA_Mac").val().trim(),
        telefonoChofer: $("#txtTelChoVA_Mac").val().trim(),
        numLicencia: $("#txtLicChoVA_Mac").val().trim(),
        direccionChofer: $("#txtDirChoVA_Mac").val().trim()
    };
}

function getDatosSolicitudVA_Mac(){
    return {
        idProvincia: $("#txtHIdProvinciaVA_Mac").val(),
        idDistrito: $("#txtHIdDistritoVA_Mac").val()
    };
}

function getDatosSolicitanteVA_Mac(){
    var tipoDoc = $("#txtIdTipoDocSoliVA_Mac").val();
    var objDatSol = {};
    if (tipoDoc === TIPO_DOCUMENTO.RUC) {
        objDatSol.nombre = esn($("#txtRazSocialSoliVA_Mac").val());
        objDatSol.apellidoPaterno = null;
        objDatSol.apellidoMaterno = null;
        objDatSol.nombreCompletoCliente = objDatSol.nombre;
    } else {
        objDatSol.nombre = esn($("#txtNombresSoliVA_Mac").val());
        objDatSol.apellidoMaterno = esn($("#txtApeMatSoliVA_Mac").val());
        objDatSol.apellidoPaterno = esn($("#txtApePatSoliVA_Mac").val());
        objDatSol.nombreCompletoCliente = objDatSol.apellidoPaterno + " " + objDatSol.apellidoMaterno + " " + objDatSol.nombre;
    }
    objDatSol.codigoCliente = esn($("#txtDocSoliVA_Mac").val());
    objDatSol.idTipoDocumentoT = esn($("#txtIdTipoDocSoliVA_Mac").val());
    objDatSol.celular = esn($("#txtTelCellSoliVA_Mac").val());
    objDatSol.telefono = esn($("#txtTelFijoSoliVA_Mac").val());
    objDatSol.idProvincia = esn($("#txtIdProvinciaSoliVA_Mac").val());
    objDatSol.idDistrito = esn($("#txtIdDistritoSoliVA_Mac").val());
    objDatSol.numZona = esn($("#txtNumZonaSoliVA_Mac").val());
    objDatSol.numVia = esn($("#txtNumViaSoliVA_Mac").val());
    objDatSol.manzana = esn($("#txtMznSoliVA_Mac").val().toUpperCase());
    objDatSol.lote = esn($("#txtLoteSoliVA_Mac").val());
    objDatSol.nroMunicipal = esn($("#txtNumeroSoliVA_Mac").val());
    objDatSol.direccion = esn($("#txtDirSoliVA_Mac").val());
    objDatSol.referencia = esn($("#txtRefDirSoliVA_Mac").val());
    return objDatSol;
}

function comprobarVentaAguaCredito(data) {
    var idConcepto = Number($("#txtIdConceptoVentaVA_Mac").val());
    $("#lblRangoVolAutoVA_Mac").html("");
    if (idConcepto == listaConceptoVentaAguaVA_Mac.COMERCIAL) {
        if (!data.flagVentaAguaCredito) {
            asignarValorAC("#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", listaTipoPagoVentaAguaVA_Mac[0].id);//elemento 0 solo al contado
            $("#lblHRangoVolAutoVA_Mac").html("");
            $("#lblRangoVolAutoVA_Mac").html("");
        } else {
            asignarValorAC("#txtIdTipoPagoVA_Mac", "#txtDescTipoPagoVA_Mac", "");
            var rango = "[" + data.volMinVentaAguaCredito + "," + data.volMaxVentaAguaCredito + "]";
            rango = rango.substr(0, 18);
            $("#lblHRangoVolAutoVA_Mac").html(rango);
            $("#lblRangoVolAutoVA_Mac").html("");
        }
        adco("#txtIdTipoPagoVA_Mac", data.flagVentaAguaCredito);
    }
}

function after_mac_ventaAgua(usuarioProvincia, usuarioDistrito) {
    var idPro = usuarioProvincia == 0 ? 1 : usuarioProvincia;
    var idDis = usuarioDistrito == 0 ? 1 : usuarioDistrito;
    obtenerZonas(idPro, idDis, "#txtNumZonaDesVA_Mac", "#txtTipoZonaDesVA_Mac", "#txtDescZonaDesVA_Mac", "#txtNumViaDesVA_Mac", "ok");
    obtenerVias(idPro, idDis, "#txtNumViaDesVA_Mac", "#txtTipoViaDesVA_Mac", "#txtDescViaDesVA_Mac", "#txtMznDesVA_Mac");
}

function habilitarComponentesCisternaVA_Mac(modo){
    adco("#txtIdMedioDespachoVA_Mac", modo);
    adco("#txtTarProVA_Mac", modo);
    adco("#txtAutSanVA_Mac", modo);
    adco("#txtNumCerDesinfeccionVA_Mac", modo);
    adco("#txtFechaEmisionVA_Mac", modo);
    adco("#txtFechaCaducidadVA_Mac", modo);
}

function habilitarComponentesChoferVA_Mac(modo){
    adco("#txtNomChoVA_Mac", modo);
    adco("#txtApePatChoVA_Mac", modo);
    adco("#txtApeMatChoVA_Mac", modo);
    adco("#txtLicChoVA_Mac", modo);
    adco("#txtTelChoVA_Mac", modo);
    adco("#txtDirChoVA_Mac", modo);
}

function habilitarCompBusqCisternaVA_Mac(modo){
    adco("#txtPlacaCisternaVA_Mac", modo);
    adcoui("#btnBuscarCisternaVA_Mac", modo);
}

function habilitarCompBusqChoferVA_Mac(modo){
    adco("#txtIdTipoDocChoferVA_Mac", modo);
    adco("#txtDocChoferVA_Mac", modo);
    adcoui("#btnBuscarChoferVA_Mac", modo);
}

function buscarCisternaVA_Mac(){
    var exito = false;
    var placa = $("#txtPlacaCisternaVA_Mac").val().trim().toUpperCase();
    ajaxGeneral("buscarCisternaPorPlaca.htm", {        
        placa: placa
    }, function(){
        setMensaje("#mensajeVA_Mac", "BUSCANDO CISTERNA CON PLACA "+placa+". ESPERE POR FAVOR...", MSG.INFO);
        limpiarComponentesCisternaVA_Mac();
        habilitarCompBusqCisternaVA_Mac(false);
        habilitarComponentesCisternaVA_Mac(false);
        $("#tdRegistrarCisternaVA_Mac").hide();
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                setMensaje("#mensajeVA_Mac", msg, MSG.INFO2);    
                llenarDatosCisternaVA_Mac(JSON.parse(datat));
                exito = true;
            }, function(msg){
                setMensaje("#mensajeVA_Mac", msg, MSG.FRACASO);
                $("#tdRegistrarCisternaVA_Mac").show();
                adco("#chkRegistrarCisternaVA_Mac", true);
                mdch("#chkRegistrarCisternaVA_Mac", false);
            },  function(msg){
                setMensaje("#mensajeVA_Mac", msg, MSG.EXCEPTION);
            });        
    }, function(){}, function(){
        habilitarComponentesCisternaVA_Mac(!exito);
        adcoui("#btnBuscarCisternaVA_Mac", true);
        adcoui("#txtPlacaCisternaVA_Mac", false);
        radco("#txtPlacaCisternaVA_Mac", true);
        if(!exito){
            $("#txtIdMedioDespachoVA_Mac").focus();
        }else{
            $("#txtIdTipoDocChoferVA_Mac").focus();
        }
    },false);    
}

function hayCamposVaciosCisternaVA_Mac(){
    var placa = $("#txtPlacaCisternaVA_Mac").val();
    if(!isNotVacio(placa)){
        setMensaje("#mensajeVA_Mac", "DEBE INGRESAR EL N\xDAMERO DE PLACA DE LA CISTERNA", MSG.FRACASO);
        $("#txtPlacaCisternaVA_Mac").focus();
        return true;
    }
    return false;
}

function hayCamposVaciosChoferVA_Mac(){
    var componentes = [
        {
            id: "#txtIdTipoDocChoferVA_Mac",
            descripcion: "TIPO_DOCUMENTO_CHOFER"
        },{
            id: "#txtDocChoferVA_Mac",
            descripcion: "N\xDAMERO_DOCUMENTO"
        }
    ];
    var mensaje = evaluarCamposVacios(componentes);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeVA_Mac", "CAMPOS FALTANTES: "+mensaje, MSG.FRACASO);
        return true;
    }
    var longitud = Number($("#txtDocChoferVA_Mac").attr("maxlength"));
    if ($("#txtDocChoferVA_Mac").val().length !== longitud) {
        setMensaje("#mensajeVA_Mac", "DOCUMENTO INV\xC1LIDO, DEBE TENER " + longitud + " N\xDAMEROS", MSG.FRACASO);
        $("#txtDocChoferVA_Mac").focus();
        return true;
    }
    return false;
}

function crearDatepickersVA_Mac(fechaActual){
    $("#txtFechaEmisionVA_Mac").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(date, ints){
            $("#txtFechaCaducidadVA_Mac").datepicker("option", "minDate", date);
            $("#txtFechaEmisionVA_Mac" ).datepicker( "hide" );
        }
    });
    $("#txtFechaEmisionVA_Mac").mask("99/99/9999");
    $("#txtFechaCaducidadVA_Mac").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy'
    });
    $("#txtFechaCaducidadVA_Mac").mask("99/99/9999");
}

function llenarDatosCisternaVA_Mac(toCisterna){
    asignarValorAC("#txtIdMedioDespachoVA_Mac", "#txtDescMedioDespachoVA_Mac", toCisterna.idTipoMedioDespachoT);
    $("#txtTarProVA_Mac").val(toCisterna.tarjetaPropiedad);
    $("#txtAutSanVA_Mac").val(toCisterna.numAutorizacionSanitaria);
    $("#txtNumCerDesinfeccionVA_Mac").val(toCisterna.numCertificadoDesinfeccion);
    $("#txtFechaEmisionVA_Mac").val(toCisterna.fecEmisionCert);
    $("#txtFechaCaducidadVA_Mac").val(toCisterna.fecCaducidadCert);
    $("#txtFechaCaducidadVA_Mac").datepicker("option", "minDate", toCisterna.fecEmisionCert);
}

function llenarDatosChoferVA_Mac(toChofer){
    $("#txtNomChoVA_Mac").val(toChofer.nombreChofer);
    $("#txtApePatChoVA_Mac").val(toChofer.apellidoPaterno);
    $("#txtApeMatChoVA_Mac").val(toChofer.apellidoMaterno);
    $("#txtLicChoVA_Mac").val(toChofer.numLicencia);
    $("#txtTelChoVA_Mac").val(toChofer.telefonoChofer);
    $("#txtDirChoVA_Mac").val(toChofer.direccionChofer);
}

function limpiarComponentesCisternaVA_Mac(){
    asignarValorAC("#txtIdMedioDespachoVA_Mac", "#txtDescMedioDespachoVA_Mac", "");
    $("#txtTarProVA_Mac").val("");
    $("#txtAutSanVA_Mac").val("");
    $("#txtNumCerDesinfeccionVA_Mac").val("");
    $("#txtFechaEmisionVA_Mac").val("");
    $("#txtFechaCaducidadVA_Mac").val("");
}

function limpiarComponentesChoferVA_Mac(){
    $("#txtNomChoVA_Mac").val("");
    $("#txtApePatChoVA_Mac").val("");
    $("#txtApeMatChoVA_Mac").val("");
    $("#txtLicChoVA_Mac").val("");
    $("#txtTelChoVA_Mac").val("");
    $("#txtDirChoVA_Mac").val("");
}

function buscarChoferVA_Mac(){
    var exito = false;
    var idTipoDocT = $("#txtIdTipoDocChoferVA_Mac").val().trim().toUpperCase();
    var idChofer = $("#txtDocChoferVA_Mac").val().trim().toUpperCase();
    ajaxGeneral("buscarChoferPorCodigo.htm", {        
        idTipoDocT: idTipoDocT,
        idChofer: idChofer
    }, function(){
        setMensaje("#mensajeVA_Mac", "BUSCANDO CHOFER. ESPERE POR FAVOR...", MSG.INFO);
        limpiarComponentesChoferVA_Mac();
        habilitarCompBusqChoferVA_Mac(false);
        habilitarComponentesChoferVA_Mac(false);
        $("#tdRegistrarChoferVA_Mac").hide();
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                setMensaje("#mensajeVA_Mac", msg, MSG.INFO2);    
                llenarDatosChoferVA_Mac(JSON.parse(datat));
                exito = true;
            }, function(msg){
                setMensaje("#mensajeVA_Mac", msg, MSG.FRACASO);
                $("#tdRegistrarChoferVA_Mac").show();
                adco("#chkRegistrarChoferVA_Mac", true);
                mdch("#chkRegistrarChoferVA_Mac", false);
            },  function(msg){
                setMensaje("#mensajeVA_Mac", msg, MSG.EXCEPTION);
            });        
    }, function(){}, function(){
        habilitarComponentesChoferVA_Mac(!exito);
        adcoui("#btnBuscarChoferVA_Mac", true);
        adcoui("#txtIdTipoDocChoferVA_Mac", false);
        radco("#txtIdTipoDocChoferVA_Mac", true);
        adcoui("#txtDocChoferVA_Mac", false);
        radco("#txtDocChoferVA_Mac", true);
        if(!exito){
            $("#txtNomChoVA_Mac").focus();
        }else{
            $("#btnRealizaVentaVA_Mac").focus();
        }
    },false);    
}

function hayDatosDestinoAguaVaciosVA_Mac(idConceptoVentaT){
    var numZona = $("#txtNumZonaDesVA_Mac").val();
    var numVia = $("#txtNumViaDesVA_Mac").val();
    var referencia = $("#txtReferenciaDestinoVA_Mac").val();
    if(idConceptoVentaT!==listaConceptoVentaAguaVA_Mac.COMERCIAL){
        if(!isNotVacio(referencia) && !isNotVacio(numZona) && !isNotVacio(numVia)){
            setMensaje("#mensajeVA_Mac", "DEBE INDICAR AL MENOS UN DATO DE LA REFERENCIA DE LA VENTA", MSG.FRACASO);
            $("#txtNumZonaDesVA_Mac").focus();
            return true;
        }
    }    
    return false;
}

function hayDatosVaciosCisternaVA_Mac(){    
        var camposCisterna = [{
            id: "#txtPlacaCisternaVA_Mac",
            descripcion: "PLACA_CISTERNA"
        },{
            id: "#txtIdMedioDespachoVA_Mac",
            descripcion: "TIPO_MEDIO_DESPACHO"
        },{
            id: "#txtTarProVA_Mac",
            descripcion: "TARJETA_PROPIEDAD"
        },{
            id: "#txtAutSanVA_Mac",
            descripcion: "AUTORIZACI\xD3N_SANITARIA"
        },{
            id: "#txtNumCerDesinfeccionVA_Mac",
            descripcion: "N\xB0_CERTIFICADO_DESINFECCI\xD3N"
        },{
            id: "#txtFechaEmisionVA_Mac",
            descripcion: "FECHA_EMISI\xDAN"
        },{
            id: "#txtFechaCaducidadVA_Mac",
            descripcion: "FECHA_CADUCIDAD"
        }];        
        var mensaje = evaluarCamposVacios(camposCisterna);
        if ($.trim(mensaje).length !== 0) {
            $("#tabsVA_Mac").tabs("option", "selected", 2);
            setMensaje("#mensajeVA_Mac", "CAMPOS FALTANTES DE LA CISTERNA: " + mensaje, 3);
            return true;
        }
        return false;
}

function hayDatosVaciosChoferVA_Mac(){
    var camposChofer = [{
            id: "#txtIdTipoDocChoferVA_Mac" ,
            descripcion: "TIPO_DOCUMENTO"
        },{
            id: "#txtDocChoferVA_Mac",
            descripcion: "DOCUMENTO_CHOFER"
        },{
            id: "#txtNomChoVA_Mac",
            descripcion: "NOMBRE_CHOFER"
        },{
            id: "#txtApePatChoVA_Mac",
            descripcion: "APELLIDO_PATERNO_CHOFER"
        },{
            id: "#txtApeMatChoVA_Mac",
            descripcion: "APELLIDO_MATERNO_CHOFER"
        },{
            id: "#txtLicChoVA_Mac",
            descripcion: "LICENCIA"
        }
        ];
        var mensaje = evaluarCamposVacios(camposChofer);
        if ($.trim(mensaje).length !== 0) {
            $("#tabsVA_Mac").tabs("option", "selected", 2);
            setMensaje("#mensajeVA_Mac", "CAMPOS FALTANTES DEL CHOFER: " + mensaje, 3);
            return true;
        }
        return false;
}

function registrarCisternaNoEncontradaVA_Mac(){
    var exito = false;
    ajaxGeneral("registrarCisterna.htm", {        
        esNuevo: true,
        toCisterna: JSON.stringify(getDatosCisternaVA_Mac())
    }, function(){
        setMensaje("#mensajeVA_Mac", " REGISTRANDO DATOS DE LA CISTERNA NO ENCONTRADA. ESPERE POR FAVOR...", MSG.INFO);
        habilitarComponentesCisternaVA_Mac(false);
        adcoui("#btnBuscarCisternaVA_Mac", false);
        adco("#chkRegistrarCisternaVA_Mac", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#mensajeVA_Mac").html(msg);
                exito = true;
            }, function(msg){
                $("#mensajeVA_Mac").html(msg);
            },  function(msg){
                $("#mensajeVA_Mac").html(msg);
            });        
    }, function(){}, function(){
        habilitarComponentesCisternaVA_Mac(!exito);
        adcoui("#btnBuscarCisternaVA_Mac", true);
        adcoui("#chkRegistrarCisternaVA_Mac", !exito);
    },false);
}

function registrarChoferNoEncontradoVA_Mac() {
    var exito = false;
    ajaxGeneral("administrarDetalleChofer.htm", {
        esNuevo: true,
        toChofer: JSON.stringify(getDatosChoferVA_Mac())
    },
    function () {
        setMensaje("#mensajeVA_Mac", "REGISTRANDO DATOS DEL CHOFER NO ENCONTRADO. ESPERE POR FAVOR...", MSG.INFO);
        habilitarComponentesChoferVA_Mac(false);
        adcoui("#btnBuscarChoferVA_Mac", false);
        adco("#chkRegistrarChoferVA_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar,
            function (mensaje, data) {
                setMensaje("#mensajeVA_Mac", mensaje, MSG.INFO2);
                exito = true;
            }, function (mensaje) {
                setMensaje("#mensajeVA_Mac", mensaje, MSG.FRACASO);
            }, function (mensaje) {
                setMensaje("#mensajeVA_Mac", mensaje, MSG.EXCEPTION);
            });
    }, function () {
    }, function () {
        habilitarComponentesChoferVA_Mac(!exito);
        adcoui("#btnBuscarChoferVA_Mac", true);
        adco("#chkRegistrarChoferVA_Mac", !exito);
    });
}