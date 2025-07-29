var tablaPruebasRQ_Mac = "#listaPruebasQuejasRQ_Mac";

function inicializar_mac_registrarQueja() {
    crearComponentesRQ_Mac();
    iniciarRQ_Mac();
    asignarEventosRQ_Mac();
}
function iniciarRQ_Mac() {
    adcoui("#btnRegistrarRQ_Mac", false);
    adcoui("#btnBuscarClienteSoliRQ_Mac", false);
    setMensaje("#mensajeRQ_Mac", "INGRESE N\xDAMERO RECLAMO", 1);
    $("#txtNumumeroRQ_Mac").focus();

}
function crearComponentesRQ_Mac() {
    $("#btnConsultarRQ_Mac").button();
    $("#btnRegistrarRQ_Mac").button();
    $("#btnRecargarRQ_Mac").button();
    $("#btnDescargarRQ_Mac").button();
    $("#btnAgregarPruenaRQ_Mac").button();
    $("#btnBuscarClienteSoliRQ_Mac").button();
    $("#btnAceptarDirRQ_Mac").button();
    estilizaBoton("#btnConsultarRQ_Mac", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarRQ_Mac", BTN.GUARDAR);
    estilizaBoton("#btnRecargarRQ_Mac", BTN.NUEVO);
    estilizaBoton("#btnDescargarRQ_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnAgregarPruenaRQ_Mac", BTN.AGREGAR);
    estilizaBoton("#btnBuscarClienteSoliRQ_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAceptarDirRQ_Mac", BTN.ACEPTAR);
    $("#tabsRegistrarQuejaRQ_Mac").tabs({disabled: []});
    $("#txt_fechaRQ_Mac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {

        }
    });
    crearTablaPruebasRQ_Mac();
    cargaDataAutoComp(getListaTipoDocumentoRQ_Mac(), "#txtIdTipoDocSoliRQ_Mac", "#txtDescTipoDocSoliRQ_Mac", "#btnBuscarClienteSoliRQ_Mac", null, 1, '8057', null);
    cargaDataAutoComp(getListaProvinciaRQ_Mac(), "#txtIdProvinciaRQ_Mac", "#txtDescProvinciaRQ_Mac", "#txtIdDistrito_SAP",
            function (idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoRQ_Mac", "#txtDescDistritoRQ_Mac", "#txtNumZonaRQ_Mac",
                        function (idDistrito) {
                            obtenerZonas(idProvincia, idDistrito, "#txtNumZonaRQ_Mac", "#txtTipoZonaRQ_Mac", "#txtDescZonaRQ_Mac", "#txtNumViaRQ_Mac");
                            obtenerVias(idProvincia, idDistrito, "#txtNumViaRQ_Mac", "#txtTipoViaRQ_Mac", "#txtDescViaRQ_Mac", "#txtMznRQ_Mac");
                        }, null, true);
            });
    cargaDataListAuto(getListaManzanasMunicipalesRQ_Mac(), "#datalistManzanasMuniRQ_Mac", "#txtMznRQ_Mac", "#txtLoteRQ_Mac", "8054", function () {
        verificarCambiosAC("#txtMznRQ_Mac", ["#txtDirRQ_Mac"]);
    });
    crearDialogMensajeConfirmacion("#dialog-nuevoRQ_Mac", null, function () {
        $("#dialog-nuevoRQ_Mac").dialog("close");
        recargarRegistrarQuejaRQ_Mac();
    }, null, "&#191; DESEA INGRESAR NUEVA QUEJA?");
    crearDialogMensajeConfirmacion("#dialog-registrarQuejaRQ_Mac", null, function () {
        registrarQuejaRQ_Mac();
    }, null, "&#191; DESEA REGISTRAR LA QUEJA?");
}
function asignarEventosRQ_Mac() {
    $("#rdoReclamoRQ_Mac").click(function () {
        cambiarTextoEtiqueta("reclamo");
        setMensaje("#etiquetaRP", "Datos reclamo", 0);
        setMensaje("#etiquetaRQ_Mac", "NUMERO RECLAMO", 0);
        $("#tabsRegistrarQuejaRQ_Mac").tabs('select', 0);
        setMensaje("#mensajeRQ_Mac", "INGRESE N\xDAMERO RECLAMO", 1);
        //activar $("#tabsRegistrarQuejaRQ_Mac").tabs({disabled: [1, 2]});
    });
    $("#rdoProblemaRQ_Mac").click(function () {
        cambiarTextoEtiqueta("problema");
        setMensaje("#etiquetaRP", "Datos problema", 0);
        setMensaje("#etiquetaRQ_Mac", "NUMERO PROBLEMA", 0);
        setMensaje("#mensajeRQ_Mac", "INGRESE N\xDAMERO PROBLEMA", 1);

    });
    $("#btnConsultarRQ_Mac").click(function () {
        var valor = $("#txtNumumeroRQ_Mac").val();
        if (valor.length == 0) {
            setMensaje("#mensajeRQ_Mac", "INGRESE NUMERO DE " + (($("#rdoReclamoRQ_Mac").is(":checked")) ? "RECLAMO" : "PROBLEMA"), 3);
        } else {
            ($("#rdoReclamoRQ_Mac").is(":checked")) ? busquedaProblemaReclamo('R', valor) : busquedaProblemaReclamo('P', valor);
            $("#tabsRegistrarQuejaRQ_Mac").tabs('select', 0);
            $("#tabsRegistrarQuejaRQ_Mac").tabs({disabled: []});
        }

    });
    $("#btnRegistrarRQ_Mac").click(function () {
        verificarDatosParaEnvio();
    });
    $("#btnAgregarPruenaRQ_Mac").click(function () {
        agregarPruebaRQ_Mac();
    });
    $("#btnBuscarClienteSoliRQ_Mac").click(function () {
        var eval = evaluarCamposVacios([
            {
                id: "#txtIdTipoDocSoliRQ_Mac",
                descripcion: "TIPO_DOCUMENTO_SOLICITANTE"
            },
            {
                id: "#txtDocSoliRQ_Mac",
                descripcion: "NUMERO_DOCUMENTO_SOLICITANTE"
            }
        ]);
        if (eval.length != 0) {
            setMensaje("#mensajeRQ_Mac", "FALTAN CAMPOS: " + eval, 3);
            return;
        } else {
            if ($("#etiButtonBuscar").html() == "BUSCAR") {
                var tipo = $("#txtIdTipoDocSoliRQ_Mac").val();
                var numDocumento = $("#txtDocSoliRQ_Mac").val();
                if (tipo == "1" && numDocumento.length == 8) {
                    buscarClienteRQ();
                } else if (tipo == "2" && numDocumento.length == 11) {
                    buscarClienteRQ();
                } else if (tipo == "3" && numDocumento.length == 12) {
                    buscarClienteRQ();
                } else if (tipo == "9") {
                    setMensaje("#mensajeRQ_Mac", "POR FAVOR ACTUALICE LOS DATOS DEL CLIENTE CON CATASTRO", 3);
                } else {
                    setMensaje("#mensajeRQ_Mac", "EL " + $("#txtDescTipoDocSoliRQ_Mac").val() + " INGRESADO ES INCORRECTO", 3);
                }
            } else {
                $("#etiButtonBuscar").text("BUSCAR");
                $(".clSolicitanteRQ_Mac").val("");
                $(".clSolicitanteRQ_Mac").attr("disabled", false);
                $(".clSolicitanteDocumentosRQ_Mac").val("");
                $(".clSolicitanteDocumentosRQ_Mac").attr("disabled", false);
                $(".clDirRQ_Mac").attr("disabled", false);
                $(".clDatCliRQ_Mac").val("");
                adcoui("#btnAceptarDirRQ_Mac", true);
            }
        }
    });
    $("#btnAceptarDirRQ_Mac").click(function () {
        var comp = [{
                id: "#txtNumZonaRQ_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaRQ_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0)
            $("#mensajeRQ_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN SOLICITANTE: " + mensaje + "</span>");
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaRQ_Mac").val(), $("#txtDescZonaRQ_Mac").val(), $("#txtTipoViaRQ_Mac").val(),
                    $("#txtDescViaRQ_Mac").val(), $("#txtMznRQ_Mac").val(), $("#txtLoteRQ_Mac").val(), $("#txtNumeroRQ_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeRQ_Mac").html("<span class='lbFracaso'>SOLICITANTE:  " + rptaDir.error + "</span>");
                $("#txtDirRQ_Mac").val("");
            } else {
                if (rptaDir.dir != null) {
                    $("#mensajeRQ_Mac").html("");
                    $("#txtDirRQ_Mac").val(rptaDir.dir);
                }
            }
        }
    });
    $("#btnDescargarRQ_Mac").click(function () {
        var numQueja = $("#txtIdCorrQuejaRQ_Mac").val();
        $.download('imprimirQueja.htm', 'filename=reporte&format=pdf&numQueja=' + numQueja, "btnDescargarRQ_Mac", "mensajeRQ_Mac", "GENERANDO REPORTE QUEJA","REPORTE GENERADO CORQECTAMENTE", "OCURQI&Oacute; UN ERQOR AL GENERAR REPORTE");
    });
    $("#btnRecargarRQ_Mac").click(function () {
        $("#dialog-nuevoRQ_Mac").dialog("open");
    });
    $("#rdoReclamoRQ_Mac").click();
    $(".clQuejaRQ_Mac").attr("disabled", true);
}

function crearTablaPruebasRQ_Mac() {
    jQuery(tablaPruebasRQ_Mac).jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        rownumbers: true,
        width: 650,
        rowNum: 5,
        rowList: [5, 10],
        caption: "PRUEBAS O DOCUMENTOS",
        colNames: ['Numero', 'Descripcion', 'Eliminar'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 2,
                sorttype: "int",
                align: 'center',
                hidden: true
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 20,
                align: 'left'
            },
            {
                name: 'eliminar',
                index: 'eliminar',
                width: 2,
                align: 'center'
            }
        ],
        pager: "#plistaPruebasQuejasRQ_Mac",
        viewrecords: true
    });
}

function agregarPruebaRQ_Mac() {
    var prueba = $("#txtPruebaRQ_Mac").val();
    if (prueba.length == 0) {
        setMensaje("#mensajeRQ_Mac", "INGRESE PRUEBA", 3);
        $("#txtPruebaRQ_Mac").focus();
        return;
    }

    var data = $(tablaPruebasRQ_Mac).getGridParam('data');
    var nextIndex = 1 + data.length;
    var btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delPruebaRQ_Mac(" + nextIndex + ")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id: nextIndex,
        descripcion: prueba.toUpperCase(),
        eliminar: btnEliminar
    }
    data.push(obj);
    $(tablaPruebasRQ_Mac).setDataJQrid(data);
    $("#txtPruebaRQ_Mac").val("");
    $("#txtPruebaRQ_Mac").focus();
}

function delPruebaRQ_Mac(id) {
    $(tablaPruebasRQ_Mac).delRowData(id);
    $(tablaPruebasRQ_Mac).trigger('reloadGrid');
    $("#txtPruebaRQ_Mac").focus();
}

function verificarDatosParaEnvio() {
    var eval = evaluarCamposVacios([
        {
            id: "#txtFundamentoQuejaRQ_Mac",
            descripcion: "FUNDAMENTO_QUEJA"
        },
        {
            id: "#txtDirRQ_Mac",
            descripcion: "DEBE_ACEPTAR_DIRECCION_SOLICITANTE"
        }
    ]);
    if (eval.length != 0) {
        setMensaje("#mensajeRQ_Mac", "FALTAN CAMPOS: " + eval, 3);
        return;
    }
    $("#dialog-registrarQuejaRQ_Mac" ).dialog("open");
}

function buscarClienteRQ() {
    var tipoDocumento = $("#txtIdTipoDocSoliRQ_Mac").val();
    var idCliente = $("#txtDocSoliRQ_Mac").val();
    var dataPost = {
        tipoDocumento: tipoDocumento,
        idCliente: idCliente
    };
    //var exito = false;
    ajaxGeneral("buscarClientePK.htm", dataPost, function () {
        // adcoui("#btnConsultarRQ_Mac", false);
        setMensaje("#mensajeRQ_Mac", "BUSCANDO DATOS...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            var dat = JSON.parse(data);
            setMensaje("#mensajeRQ_Mac", mensaje, 2);
            $("#txtApePatSoliRQ_Mac").val(dat.apellidoPaterno);
            $("#txtApeMatSoliRQ_Mac").val(dat.apellidoMaterno);
            $("#txtNombresSoliRQ_Mac").val(dat.nombreCliente);
            $("#txtTelCellSoliRQ_Mac").val(dat.telefonoCliente);
            $("#txtEmailRQ_Mac").val(dat.emailCliente);
            $(".clSolicitanteDocumentosRQ_Mac").attr("disabled", true);
            $(".clSolicitanteRQ_Mac").attr("disabled", true);
            $("#etiButtonBuscar").text("NUEVO");
        }, function (mensaje) {
            setMensaje("#mensajeRQ_Mac", mensaje, 3);
            $("#etiButtonBuscar").text("NUEVO");
            $(".clSolicitanteDocumentosRQ_Mac").attr("disabled", true);
            $(".clSolicitanteRQ_Mac").val("");
            $(".clSolicitanteRQ_Mac").attr("disabled", false);

        }, function (mensaje) {
            setMensaje("#mensajeRQ_Mac", mensaje, 4);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRQ_Mac", errorThrow, 4);
    }, function () {
        adcoui("#btnBuscarClienteSoliRQ_Mac", true);
    });

}

function obtenerDatosParaEnvio() {
    var dataListCompleta = $(tablaPruebasRQ_Mac).getGridParam('data');
    var dataList = [];
    for (var i in dataListCompleta) {
        var miObjetoPrueba = {};
        miObjetoPrueba.descripcion = dataListCompleta[i].descripcion;
        miObjetoPrueba.idTipoDocumentoAdjuntoT = null;
        miObjetoPrueba.nombreArchivo = null;
        miObjetoPrueba.url = null;
        miObjetoPrueba.contentType = null;
        miObjetoPrueba.extension = null;
        dataList.push(miObjetoPrueba);
    }
    var dataToJSON = {
        idProvincia: $("#hidIdProvinciaRQ_Mac").val(),
        idDistrito: $("#hidIdDistritoRQ_Mac").val(),
        numInscripcion: $("#txt_suministroRQ_Mac").val(),
        idCorrProblemaReclamo: $("#txtIdCorrProblemaReclamoRQ_Mac").val(),        
        fundamentoProblemaReclamo: $("#txtFundamentoProblemaReclamoRQ_Mac").val(),
        fundamento: $("#txtFundamentoQuejaRQ_Mac").val().toUpperCase(),
        idTipoDocumentoQuejaT: $("#rdoProblemaRQ_Mac").is(":checked")?"1":"2",
        idEstadoProblemaReclamo:$("#txtIdEstadoProblemaReclamoRQ_Mac").val(),
        idCorrTipoReclamoProblema: $("#txtIdCorrTipoReclamoProblemaRQ_Mac").val(),
        idTipoPlataformaT:"1",
        flagAceptaNotificadoEmail:null,
        objSolicitante: JSON.stringify({
            idTipoDocumentoSolicitanteT: $("#txtIdTipoDocSoliRQ_Mac").val(),
            idSolicitante: $("#txtDocSoliRQ_Mac").val(),
            nombreSolicitante: $("#txtNombresSoliRQ_Mac").val(),
            apellidoPaternoSolicitante: $("#txtApePatSoliRQ_Mac").val(),
            apellidoMaternoSolicitante: $("#txtApeMatSoliRQ_Mac").val(),
            telefonoCelularSolicitante: $("#txtTelCellSoliRQ_Mac").val(),            
            emailSolicitante: $("#txtEmailRQ_Mac").val(),            
            id_provincia: $("#txtIdProvinciaRQ_Mac").val(),
            id_distrito: $("#txtIdDistritoRQ_Mac").val(),
            num_zona: $("#txtNumZonaRQ_Mac").val(),
            tipo_zona: $("#txtTipoZonaRQ_Mac").val(),
            descripcion_zona: $("#txtDescZonaRQ_Mac").val(),
            zona: $("#txtTipoZonaRQ_Mac").val() + " " + $("#txtDescZonaRQ_Mac").val(),
            num_via: $("#txtNumViaRQ_Mac").val(),
            tipo_via: $("#txtTipoViaRQ_Mac").val(),
            descripcion_via: $("#txtDescViaRQ_Mac").val(),
            via: $("#txtTipoViaRQ_Mac").val() + " " + $("#txtDescViaRQ_Mac").val(),
            manzana: $("#txtMznRQ_Mac").val(),
            lote: $("#txtLoteRQ_Mac").val(),
            numero: $("#txtNumeroRQ_Mac").val(),
            direccion_solicitante: $("#txtDirRQ_Mac").val()
        }),
        pruebas: JSON.stringify(dataList)
    };
    return dataToJSON;
}


function recargarRegistrarQuejaRQ_Mac() {
    cargaDinamicoComercial($("#idFlujoRQ_Mac").val(), "nuevoRegistrarQueja", "#divPadreRQ_Mac");
}

function limpiarDatosRQ_Mac() {
    $(".clSolicitanteRQ_Mac").attr("disabled", true);
    $('#tabsRegistrarQuejaRQ_Mac').tabs({
        //  disabled: [1, 2, 3, 4, 5, 6]
    });
    //$("#chkMismaProvDistRQDOPR_Mac").attr("checked", false);
    //evaluarCambioChkPDPredRQDOPR_Mac();
    //limpiarDatosTipoQuejaRQ_Mac();
}

function busquedaProblemaReclamo(tipoPR, idCorrPR) {
    var dataPost = {
        tipoProblemaReclamo: tipoPR,
        idProblemaReclamo: idCorrPR,
        opcion: 1 //para registro queja
    };
    //var exito = false;
    ajaxGeneral("buscarDataProblemaReclamo.htm", dataPost, function () {
        // adcoui("#btnConsultarRQ_Mac", false);
        setMensaje("#mensajeRQ_Mac", "BUSCANDO DATOS...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            var dat = JSON.parse(data);
            setMensaje("#mensajeRQ_Mac", mensaje, 2);
            console.log(dat);
            llenarDatosProblemaReclamo(dat);
            adcoui("#btnRegistrarRQ_Mac", true);
        }, function (mensaje) {
            setMensaje("#mensajeRQ_Mac", mensaje, 3);
        }, function (mensaje) {
            setMensaje("#mensajeRQ_Mac", mensaje, 4);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRQ_Mac", errorThrow, 4);
    }, function () {
        adcoui("#btnConsultarRQ_Mac", true);
    });
}

function llenarDatosProblemaReclamo(datos) {
    $("#txtIdCorrProblemaReclamoRQ_Mac").val(datos.idCorrProblemaReclamo);
    $("#txtIdEstadoProblemaReclamoRQ_Mac").val(datos.idEstadoProblemaReclamo);
    $("#txt_estadoProblemaReclamoRQ_Mac").val(datos.descEstadoProblemaReclamo);
    $("#txt_suministroRQ_Mac").val(datos.numInscripcion);
    $("#txt_fechaRQ_Mac").val(datos.fechaProblemaReclamo);
    $("#txtIdTipoDocSoliRQ_Mac").val(datos.idTipoCliente);
    $("#txtDescTipoDocSoliRQ_Mac").val(datos.descTipoCliente);
    $("#txtDocSoliRQ_Mac").val(datos.numDocumento);
    $("#txtApePatSoliRQ_Mac").val(datos.apellidoPaterno);
    $("#txtApeMatSoliRQ_Mac").val(datos.apellidoMaterno);
    $("#txtNombresSoliRQ_Mac").val(datos.nombreCliente);
    $("#txtTelCellSoliRQ_Mac").val(datos.celularCliente);
    $("#txtEmailRQ_Mac").val(datos.emailCliente);
    $("#txtTipologiaDescRQ_Mac").val(datos.descTipoProblemaReclamo);
    $("#txtFundamentoProblemaReclamoRQ_Mac").val(datos.fundamentoProblemaReclamo);
    $("#txtIdCorrTipoReclamoProblemaRQ_Mac").val(datos.idCorrTipoReclamoProblema);    
    $("#hidIdProvinciaRQ_Mac").val(datos.idProvincia);
    $("#hidIdDistritoRQ_Mac").val(datos.idDistrito);
    if(datos.numInscripcion!=null){
        $("#txtIdProvinciaRQ_Mac").val(datos.idProvinciaSuministro);
        $("#txtDescProvinciaRQ_Mac").val(datos.descProvinciaSuministro);
        $("#txtIdDistritoRQ_Mac").val(datos.idDistritoSuministro);
        $("#txtDescDistritoRQ_Mac").val(datos.descDistritoSuministro);
        $("#txtNumZonaRQ_Mac").val(datos.numZonaSuministro);
        $("#txtTipoZonaRQ_Mac").val(datos.tipoZonaSuministro);
        $("#txtDescZonaRQ_Mac").val(datos.descZonaSuministro);
        $("#txtNumViaRQ_Mac").val(datos.numViaSuministro);
        $("#txtTipoViaRQ_Mac").val(datos.tipoViaSuministro);
        $("#txtDescViaRQ_Mac").val(datos.descViaSuministro);
        $("#txtMznRQ_Mac").val(datos.manzanaSuministro);
        $("#txtLoteRQ_Mac").val(datos.loteSuministro);
        $("#txtNumeroRQ_Mac").val(datos.numeroSuministro);
        $("#txtDirRQ_Mac").val(datos.direccionSuministro);
        adcoui("#btnAceptarDirRQ_Mac", false);
        $(".clDirRQ_Mac").attr("disabled", true); 
    }
    if (datos.numDocumento != null) {
        $(".clSolicitanteRQ_Mac").attr("disabled", true);
        $(".clSolicitanteDocumentosRQ_Mac").attr("disabled", true);
        adcoui("#btnBuscarClienteSoliRQ_Mac", true);
        $("#etiButtonBuscar").text("NUEVO");
    } else {
        $(".clSolicitanteRQ_Mac").attr("disabled", false);
        $(".clSolicitanteDocumentosRQ_Mac").attr("disabled", false);
        $("#btnBuscarClienteSoliRQ_Mac").text("BUSCAR");
        adcoui("#etiButtonBuscar", true);
    }

}

function cambiarTextoEtiqueta(tipo) {
    $("#txt_numPR_Mac").text("Numero de " + tipo);
    $("#txt_fecha_Mac").text("Fecha de " + tipo);
    $("#etiquetaTipologia").text("Tipologia de " + tipo);
    $("#etiquetaFundamento").text("Fundamento del " + tipo);
    $("#etiquetaRQ_Mac").text("Ingrese numero de " + tipo);
    $("#btnRegistrar").text("REGISTRAR QUEJA DE " + tipo);
    $("#btnDescargar").text("IMPRIMIR QUEJA DE " + tipo);
}

function registrarQuejaRQ_Mac() {
    var dataPost = obtenerDatosParaEnvio();
    ajaxGeneral("registrarQueja.htm", dataPost, function () {
        setMensaje("#mensajeRQ_Mac", "REGISTRANDO QUEJA...", 1);
        adcoui("#btnRegistrarRQ_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            setMensaje("#mensajeRQ_Mac", mensaje, 2);
            $("#txtIdCorrQuejaRQ_Mac").html(data);
            $("#txtIdCorrQuejaRQ_Mac").val(data);
            adcoui("#btnDescargarRQ_Mac", true);
            adcoui("#btnRegistrarRQ_Mac", false);
        }, function (mensaje) {
            setMensaje("#mensajeRQ_Mac", mensaje, 3);
            adcoui("#btnRegistrarRQ_Mac", true);
        }, function (mensaje) {
            setMensaje("#mensajeRQ_Mac", mensaje, 3);
            adcoui("#btnRegistrarRQ_Mac", true);
        });
    }, function (a, b, error) {
        setMensaje("#mensajeRQ_Mac", error, 4);
        adcoui("#btnRegistrarRQ_Mac", true);
    }, function () {
        adcoui("#btnRecargarRQ_Mac", true);
    });
}
