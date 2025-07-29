
const TIPO_COM_FACTURA = "01";
const TIPO_COM_BOLETA = "03";
const TIPO_COM_NOTA_CREDITO = "07";
const TIPO_COM_NOTA_DEBITO = "08";
const TIPO_DOC_RUC = "6";
const TIPO_DOC_DNI = "1";
const TIPO_OPERACION_INCLUIR = 1;
const TIPO_OPERACION_EXCLUIR = 2;
const ID_MOTIVO_NOTA_PENALIDAD = "03";
const ID_MOTIVO_NOTA_AJUSTES = "13";
const TIPO_LISTA_SERVICIO = {
    todos: 1,
    factura: 2
};
var listaServiciosRCP_FACELECT = [];
var listaServiciosFacturaRCP_FACELECT = [];
var idCompCreadoRCP_FACELECT = null;
var serieCompCreadoRCP_FACELECT = null;
var numeroCompCreadoRCP_FACELECT = null;
function inicia_RCP_FACELECT() {
    crearComponentesRCP_FACELECT();
    asignarEventosRCPD_FACELECT();
    cargaServiciosRCP_FACELECT(TIPO_LISTA_SERVICIO.todos);
    crearAutoComplServiciosRCP_FACELECT(TIPO_LISTA_SERVICIO.factura);
    iniciarRCP_FACELECT();
    cargarDatosComprobantePorSolicitud_RCP_FACELECT();
}

function crearComponentesRCP_FACELECT() {
    $("#btnNuevoRCP_FACELECT").button();
    $("#btnAceptarRCP_FACELECT").button();
    $("#btnSalirRCP_FACELECT").button();
    $("#btnBuscarClienteSoliRCP_FACELECT").button();
    $("#btnBuscarDocModRCP_FACELECT").button();
    $("#btnAgregarRCPD_FACELECT").button();
    $("#btnAgregarCuotaRCPD_FACELECT").button();
    $("#btnImpCompRCP_FACELECT").button();
    $("#btnBuscarSuministroRCP_FACELECT").button();
    estilizaBoton("#btnNuevoRCP_FACELECT", BTN.NUEVO);
    estilizaBoton("#btnAceptarRCP_FACELECT", BTN.GUARDAR);
    estilizaBoton("#btnSalirRCP_FACELECT", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnBuscarClienteSoliRCP_FACELECT", BTN.BUSCAR);
    estilizaBoton("#btnBuscarDocModRCP_FACELECT", BTN.BUSCAR);
    estilizaBoton("#btnAgregarRCPD_FACELECT", BTN.AGREGAR);
    estilizaBoton("#btnAgregarCuotaRCPD_FACELECT", BTN.AGREGAR);
    estilizaBoton("#btnImpCompRCP_FACELECT", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarSuministroRCP_FACELECT", BTN.BUSCAR);

    $('#tabsRCP_FACELECT').crearTabs({
        selects: []
    });

    crearDialogInformacion("#dialog-TitularNoJuridicoRCP_FACELECT", null, 300, 120, "Cerrar", "Sisgeco");

    crearDialogMensajeConfirmacion("#dialog-BuscarSuministroRCP_FACELECT", null,
            function () {
                buscarSuministroRCPD_FACELECT();
            },
            null, '\u00BFDESEA CARGAR SUMINISTRO? EL BUSCAR EL SUMINISTRO IMPLICA DESHACER LOS CAMBIOS REALIZADOS EN EL SOLICITANTE.', 340);
    crearDialogMensajeConfirmacion("#dialog-NuevoRCP_FACELECT", null,
            function () {
                reiniciarFormRCP_FACELECT();
            },
            null, '\u00BFDESEA REGISTRAR UN NUEVO COMPROBANTE DE PAGO?');
    crearDialogMensajeConfirmacion("#dialog-GuardarRCP_FACELECT", null,
            function () {
                guardarComprobanteRCP_FACELECT();
            },
            null, '\u00BFDESEA GUARDAR EL COMPROBANTE DE PAGO ?');
    crearDialogMensajeConfirmacion("#dialog-CancelarRCP_FACELECT", null,
            function () {
                cargaDinamicoComercial($("#idFlujoRCP_FACELECT").val(), "atras", "#registrarComprobantePagoPadre");
            },
            null, '\u00BFDESEA TERMINAR EL REGISTRO DEL COMPROBANTE DE PAGO ?');
    cargaDataAutoComp(getListaUbigeos(), "#txtIdUbigeoSoliRCP_FACELECT", "#txtDescUbigeoSoliRCP_FACELECT", "#btnAceptarRCP_FACELECT",
            function (codigo, id) {
                $("#txtHIdUbigeoSoliRCP_FACELECT").val(id);
            }, 1, null, null, true);

    cargaDataAutoComp(getListaTipoOperacion(), "#txtIdTipoOpeRCP_FACELECT", "#txtDescTipoOpeRCP_FACELECT", "#txtIdServicioRCPD_FACELECT",
            function (id) {
                $("#txtHIdTipoOpeRCP_FACELECT").val(id);
            }, 1, null, null, true);

    cargaDataAutoComp(getListaTipoComprobante(), "#txtIdTipoComRCP_FACELECT", "#txtDescTipoComRCP_FACELECT", null,
            function (id) {
                cambioTipoCompRCP_FACELECT(id);
            }, 1, null, null);


    $("#txt_FechaVencimientoRCP_FACELECT").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        minDate: new Date(),
        onSelect: function () {

        }
    });

    $("#txt_FechaCuotaRCP_FACELECT").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        minDate: new Date(),
        onSelect: function () {

        }
    });

    $("#chkpagocreditoRCP_FACELECT").change(function () {
        if (this.checked) {
            $("#td_FechaVencimientoRCP_FACELECT").show();
            $("#tabsCuotaRCP_FACELECT").show();
            $("#tliCuotaRCP_FACELECT").show();
        } else {
            $("#td_FechaVencimientoRCP_FACELECT").hide();
            $("#tabsCuotaRCP_FACELECT").hide();
            $("#tliCuotaRCP_FACELECT").hide();
            $("#tabsRCP_FACELECT").tabs("option", "selected", 0);
        }
    });

    crearGridDetalleRCPD_FACELECT();
    crearGridDetalleCuotaRCPD_FACELECT();
}

function crearAutoTipoDocumentoSoliRCP_FACELECT(tipoComp) {
    removekeyPressEventsRCP_FACELECT("#txtIdTipoDocSoliRCP_FACELECT");
    cargaDataAutoComp(obtenerListaTipoDocSoliRCP_FACELECT(tipoComp), "#txtIdTipoDocSoliRCP_FACELECT", "#txtDescTipoDocSoliRCP_FACELECT", null,
            function (id) {
                setMaxLengthToTextNumDoc("#txtIdTipoDocSoliRCP_FACELECT", "#txtDocSoliRCP_FACELECT");
                cambioTipoDocumentoSoliRCP_FACELECT(id);
            }, 1, null, null);
    asignarTipoDocSoliDefaultRCP_FACELECT(tipoComp);
}

function obtenerListaTipoDocSoliRCP_FACELECT(tipoComp) {
    var lista;
    if (TIPO_COM_FACTURA === tipoComp) {
        lista = removeItemListRCP_FACELECT([TIPO_DOC_RUC], getListaTipoDocRCP_FACELECT(), TIPO_OPERACION_INCLUIR);
    } else if (TIPO_COM_BOLETA === tipoComp) {
        lista = removeItemListRCP_FACELECT([TIPO_DOC_RUC], getListaTipoDocRCP_FACELECT(), TIPO_OPERACION_EXCLUIR);
    } else {
        lista = getListaTipoDocRCP_FACELECT();
    }
    return lista;
}

function asignarTipoDocSoliDefaultRCP_FACELECT(tipoComp) {
    if (TIPO_COM_FACTURA === tipoComp) {
        asignarValorAC("#txtIdTipoDocSoliRCP_FACELECT", "#txtDescTipoDocSoliRCP_FACELECT", TIPO_DOC_RUC);
        verificarTipoDocCliente(TIPO_DOC_RUC, "#txtDocSoliRCP_FACELECT", ".trPersonaSoliRCP_FACELECT", ".trInstitucionSoliRCP_FACELECT");
        cambioTipoDocumentoSoliRCP_FACELECT(TIPO_DOC_RUC);
    } else if (TIPO_COM_BOLETA === tipoComp) {
        asignarValorAC("#txtIdTipoDocSoliRCP_FACELECT", "#txtDescTipoDocSoliRCP_FACELECT", TIPO_DOC_DNI);
        verificarTipoDocCliente(TIPO_DOC_DNI, "#txtDocSoliRCP_FACELECT", ".trPersonaSoliRCP_FACELECT", ".trInstitucionSoliRCP_FACELECT");
        cambioTipoDocumentoSoliRCP_FACELECT(TIPO_DOC_DNI);
    }
}

function removeItemListRCP_FACELECT(ids, lista, tipo) {
    var nuevaLista = [];
    for (var i = 0; i < lista.length; i++) {
        if (tipo === TIPO_OPERACION_INCLUIR && $.inArray(String(lista[i].id), ids) >= 0) {
            nuevaLista.push(lista[i]);
        } else if (tipo === TIPO_OPERACION_EXCLUIR && $.inArray(String(lista[i].id), ids) < 0) {
            nuevaLista.push(lista[i]);
        }
    }
    return nuevaLista;
}

function cambioTipoDocumentoSoliRCP_FACELECT(tipoDoc) {
    var estado = tipoDoc === TIPO_DOC_RUC;
    $("#txtNombresSoliRCP_FACELECT").attr("disabled", estado);
    $("#txtApePatSoliRCP_FACELECT").attr("disabled", estado);
    $("#txtApeMatSoliRCP_FACELECT").attr("disabled", estado);
    $("#txtDirSoliRCP_FACELECT").attr("disabled", estado);

    if (estado) {
        $("#btnBuscarClienteSoliRCP_FACELECT").show();
        $(".trPersonaSoliRCP_FACELECT").hide();
        $(".trInstitucionSoliRCP_FACELECT").show();
        saltoSiguiente("#txtIdTipoDocSoliRCP_FACELECT", "#txtDocSoliRCP_FACELECT");
        saltoSiguiente("#txtDocSoliRCP_FACELECT", "#btnBuscarClienteSoliRCP_FACELECT");
    } else {
        $("#btnBuscarClienteSoliRCP_FACELECT").hide();
        $(".trPersonaSoliRCP_FACELECT").show();
        $(".trInstitucionSoliRCP_FACELECT").hide();
        saltoSiguiente("#txtIdTipoDocSoliRCP_FACELECT", "#txtDocSoliRCP_FACELECT");
        saltoSiguiente("#txtDocSoliRCP_FACELECT", "#txtNombresSoliRCP_FACELECT");
    }
    resetDatosSolicitanteRCP_FACELECT();
}

function asignarTipoDocumentoRUCPorDefectoRCP_FACELECT() {
    asignarValorAC("#txtIdTipoDocSoliRCP_FACELECT", "#txtDescTipoDocSoliRCP_FACELECT", TIPO_DOC_RUC);
    verificarTipoDocCliente(TIPO_DOC_RUC, "#txtDocSoliRCP_FACELECT", ".trPersonaSoliRCP_FACELECT", ".trInstitucionSoliRCP_FACELECT");
}

function resetDatosSolicitanteRCP_FACELECT() {
    $("#txtRazSocialSoliRCP_FACELECT").val("");
    $("#txtNombresSoliRCP_FACELECT").val("");
    $("#txtApePatSoliRCP_FACELECT").val("");
    $("#txtApeMatSoliRCP_FACELECT").val("");
    $("#txtDirSoliRCP_FACELECT").val("");
    $("#txtDescUbigeoSoliRCP_FACELECT").val("");
    $("#txtIdUbigeoSoliRCP_FACELECT").val("");
}

function limpiarNumInscripcionRCP_FACELECT() {
    $("#txtNumInscripcionRCP_FACELECT").val("");
    $("#txtHNumInscripcionRCP_FACELECT").val("");
}

function cambioTipoCompRCP_FACELECT(idTipo) {
    if (idTipo !== $("#txtHIdTipoComRCP_FACELECT").val()) {
        $("#txtHIdTipoComRCP_FACELECT").val(idTipo);
        if (esBoletaOFacturaRCP_FACELECT(idTipo)) {
            $("#trTipoOperacionRCP_FACELECT").show();
            $("#trDocumModRCP_FACELECT").hide();
            $("#trTipoNotaRCP_FACELECT").hide();
            $("#trRetencionFormaPagoRCP_FACELECT").show();
            saltosDocumentoNoModRCPD_FACELECT();
            crearAutoComplServiciosRCP_FACELECT(TIPO_LISTA_SERVICIO.todos);
        } else {
            $("#trRetencionFormaPagoRCP_FACELECT").hide();
            $("#trTipoOperacionRCP_FACELECT").hide();
            $("#trDocumModRCP_FACELECT").show();
            $("#trTipoNotaRCP_FACELECT").show();
            saltosDocumentoModRCPD_FACELECT();
            reloadAutoCompleServiciosRCP_FACELECT([], TIPO_LISTA_SERVICIO.factura);
            crearAutoComplMotNotaRCP_FACELECT(idTipo);
            asignarValorAC("#txtIdMotNotaRCP_FACELECT", "#txtDescMotNotaRCP_FACELECT", "01");
        }
        var numSolicitud = $("#txtHNumSolicitudRCP_FACELECT").val();
        if (!(numSolicitud !== "" && numSolicitud !== null)) {
            limpiarNumInscripcionRCP_FACELECT();
            cambiarEstadoSolicitanteRCPD_FACELECT(false);
            reiniciarFormDocModRCP_FACELECT();
        }
        crearAutoTipoDocumentoSoliRCP_FACELECT(idTipo);
        showHideSuministroBuscadorRCP_FACELECT(idTipo);
    }
}
function showHideSuministroBuscadorRCP_FACELECT(idTipo) {
    if (esFacturaRCP_FACELECT(idTipo)) {
        $("#trSuministroRCP_FACELECT").show();
    } else {
        $("#trSuministroRCP_FACELECT").hide();
    }
}

function reloadAutoCompleServiciosRCP_FACELECT(data, tipo) {
    setListaServiciosRCP_FACELECT(data, tipo);
    crearAutoComplServiciosRCP_FACELECT(tipo);
}

function crearGridDetalleRCPD_FACELECT() {
    var lastSel;
    $("#tbDetalleRCPD_FACELECT").jqGrid({
        datatype: "local",
        height: "auto",
        width: 500,
        rowNum: 10,
        rowList: [5, 10, 15],
        colNames: ['ID', 'IMPONIBLE', 'CANT.', 'DESCRIPCION', 'OBSERVACI&Oacute;N', 'PRECIO UNIT.', 'VALOR TOTAL', '<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel: [
            {
                name: 'idServicio',
                width: 10,
                hidden: true,
                key: true
            },
            {
                name: 'imponible',
                width: 10,
                hidden: true
            },
            {
                name: 'cantidad',
                index: 'cantidad',
                sortable: false,
                align: 'center',
                width: 15
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                sortable: false,
                align: 'center',
                width: 80
            },
            {
                name: 'observacion',
                index: 'observacion',
                sortable: false,
                align: 'center',
                width: 80,
                edittype: 'textarea',
                editable: true,
                classes: 'textUpper',
                editoptions: {
                    rows: 2,
                    cols: 17,
                    maxlength: 150,
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num_car_guion_coma");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    return false;
                                }
                                return p;
                            }
                        }, {
                            type: 'focus',
                            fn: function (e) {
                                $(e.target).select();
                            }
                        }, {
                            type: 'blur',
                            fn: function (e) {
                                $("#tbDetalleRCPD_FACELECT").saveRow(lastSel, true, 'clientArray');
                            }
                        }
                    ]
                }
            },
            {
                name: 'precioUni',
                index: 'precioUni',
                sortable: false,
                align: 'center',
                width: 80
            },
            {
                name: 'importe',
                index: 'importe',
                sortable: false,
                align: 'center',
                width: 80
            }, {
                name: 'btnEliminar',
                index: 'btnEliminar',
                width: 20,
                align: 'center',
                sortable: false
            }
        ],
        viewrecords: true,
        hidegrid: false,
        gridComplete: function () {
            $(".btnRCP_FACELECT120g").button();
        },
        onSelectRow: function (rowid, status, e) {
            if (status) {
                $("#tbDetalleRCPD_FACELECT").saveRow(lastSel, true, 'clientArray');
                $("#tbDetalleRCPD_FACELECT").editRow(rowid, true);
                lastSel = rowid;
            }
        }
    });
    cargarDataGridDetalleRCPD_FACELECT();
}

function crearGridDetalleCuotaRCPD_FACELECT() {
    var lastSel;
    $("#tbDetalleCuotaRCPD_FACELECT").jqGrid({
        datatype: "local",
        height: "auto",
        width: 500,
        rowNum: 100,
        rowList: [100, 150, 200],
        colNames: ['NUMERO', 'FECHA', 'MONTO', '<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel: [
            {
                name: 'numero',
                index: 'numero',
                sortable: false,
                align: 'center',
                key: true,
                width: 150
            },
            {
                name: 'fecha',
                index: 'fecha',
                sortable: false,
                align: 'center',
                width: 150
            },
            {
                name: 'monto',
                index: 'monto',
                sortable: false,
                align: 'center',
                width: 150
            }, {
                name: 'btnEliminarCuota',
                index: 'btnEliminarCuota',
                width: 50,
                align: 'center',
                sortable: false
            }
        ],
        viewrecords: true,
        hidegrid: false,
        gridComplete: function () {
            $(".btnCuotaRCP_FACELECT120g").button();
        },
        onSelectRow: function (rowid, status, e) {
            if (status) {
                $("#tbDetalleCuotaRCPD_FACELECT").saveRow(lastSel, true, 'clientArray');
                $("#tbDetalleCuotaRCPD_FACELECT").editRow(rowid, true);
                lastSel = rowid;
            }
        }
    });
    cargarDataGridDetalleCuotaRCPD_FACELECT();
}


function cargarDataGridDetalleRCPD_FACELECT(data) {
    $("#tbDetalleRCPD_FACELECT").clearGridData();
    $("#tbDetalleRCPD_FACELECT").setDataJQrid(data);
    $("#tbDetalleRCPD_FACELECT").trigger('reloadGrid');
}

function cargarDataGridDetalleCuotaRCPD_FACELECT(data) {
    $("#tbDetalleCuotaRCPD_FACELECT").clearGridData();
    $("#tbDetalleCuotaRCPD_FACELECT").setDataJQrid(data);
    $("#tbDetalleCuotaRCPD_FACELECT").trigger('reloadGrid');
}


function agregarItemGridDetalleRCPD_FACELECT(item) {
    var n = (jQuery('#tbDetalleRCPD_FACELECT').jqGrid('getGridParam', 'records'));
    item.btnEliminar = getBtnEliminarRCP_FACELECT(item.idServicio);
    $("#tbDetalleRCPD_FACELECT").jqGrid('addRowData', item.idServicio, item);
}

function agregarCuotaGridDetalleCuotaRCPD_FACELECT(cuota) {
    var n = (jQuery('#tbDetalleCuotaRCPD_FACELECT').jqGrid('getGridParam', 'records'));
    cuota.btnEliminarCuota = getBtnEliminarCuotaRCP_FACELECT(cuota.numero);
    $("#tbDetalleCuotaRCPD_FACELECT").jqGrid('addRowData', cuota.numero, cuota);
}


function getBtnEliminarRCP_FACELECT(n) {
    return '<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick="eliminarItemGridDetalleRCP_FACELECT(' + n + ');" class="btnRCP_FACELECT120g">\n\<img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>';
}


function getBtnEliminarCuotaRCP_FACELECT(n) {
    return '<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick="eliminarCuotaGridDetalleCuotaRCP_FACELECT(' + n + ');" class="btnCuotaRCP_FACELECT120g">\n\<img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>';
}


function eliminarItemGridDetalleRCP_FACELECT(n) {
    $("#tbDetalleRCPD_FACELECT").jqGrid('delRowData', n);
    actualizarTotalesRCP_FACELECT();
}

function eliminarCuotaGridDetalleCuotaRCP_FACELECT(n) {
    $("#tbDetalleCuotaRCPD_FACELECT").jqGrid('delRowData', n);
    actualizarNumerosCuotasRCPD_FACELECT();
}

function saltosDocumentoModRCPD_FACELECT() {
    saltoSiguiente("#txtIdTipoComRCP_FACELECT", "#txtSerieModRCP_FACELECT", 'car');
    saltoSiguiente("#txtSerieModRCP_FACELECT", "#txtNumModRCP_FACELECT", 'car');
    saltoSiguiente("#txtNumModRCP_FACELECT", "#btnBuscarDocModRCP_FACELECT");
}

function saltosDocumentoNoModRCPD_FACELECT() {
    saltoSiguiente("#txtIdTipoComRCP_FACELECT", "#txtIdTipoOpeRCP_FACELECT", 'car');
    saltoSiguiente("#txtIdTipoOpeRCP_FACELECT", "#txtIdServicioRCPD_FACELECT", 'car');
}

function asignarEventosRCPD_FACELECT() {
    // cabecera
    saltosDocumentoNoModRCPD_FACELECT();
    saltoSiguiente("#txtIdServicioRCPD_FACELECT", "#txtCantidadRCPD_FACELECT");
    saltoSiguiente("#txtCantidadRCPD_FACELECT", "#txtImporteRCPD_FACELECT");
    saltoSiguiente("#txtImporteRCPD_FACELECT", "#btnAgregarRCPD_FACELECT");
    saltoSiguiente("#txtImporteRCPD_FACELECT", "#txtObservacionRCPD_FACELECT");
    saltoSiguiente("#txtObservacionRCPD_FACELECT", "#btnAgregarRCPD_FACELECT");
    // solicitante

    saltoSiguiente("#txtNombresSoliRCP_FACELECT", "#txtApePatSoliRCP_FACELECT", 'car');
    saltoSiguiente("#txtApePatSoliRCP_FACELECT", "#txtApeMatSoliRCP_FACELECT", 'car');
    saltoSiguiente("#txtRazSocialSoliRCP_FACELECT", "#txtDirSoliRCP_FACELECT", 'car');
    saltoSiguiente("#txtApeMatSoliRCP_FACELECT", "#txtDirSoliRCP_FACELECT", 'car');
    saltoSiguiente("#txtDirSoliRCP_FACELECT", "#txtIdUbigeoSoliRCP_FACELECT", 'car');
    saltoSiguiente("#txtIdUbigeoSoliRCP_FACELECT", "#btnAceptarRCP_FACELECT", 'car');

    saltoSiguiente("#txtIdMotNotaRCP_FACELECT", "#txtIdServicioRCPD_FACELECT");

    // cuota
    saltoSiguiente("#txt_FechaCuotaRCP_FACELECT", "#txtMontoCuotaRCPD_FACELECT", 'car');
    saltoSiguiente("#txtMontoCuotaRCPD_FACELECT", "#btnAgregarCuotaRCPD_FACELECT", 'car');
    saltoSiguiente("#btnAgregarCuotaRCPD_FACELECT", "#txt_FechaCuotaRCP_FACELECT", 'car');

    $("#btnNuevoRCP_FACELECT").click(function () {
        $("#dialog-NuevoRCP_FACELECT").dialog('open');
    });
    $("#btnAceptarRCP_FACELECT").click(function () {
        evaluarFormParaRegistrarRCP_FACELECT();
    });
    $("#btnAgregarRCPD_FACELECT").click(function () {
        evaluarFormAgregarItemRCPD_FACELECT();
    });
    $("#btnAgregarCuotaRCPD_FACELECT").click(function () {
        evaluarFormCuotaAgregarRCPD_FACELECT();
    });
    $("#btnSalirRCP_FACELECT").click(function () {
        $("#dialog-CancelarRCP_FACELECT").dialog('open');
    });
    $("#btnBuscarDocModRCP_FACELECT").click(function () {
        evaluarBusquedaDocumModRCP_FACELECT();
    });

    $("#btnBuscarClienteSoliRCP_FACELECT").click(function () {
        evaluarFormParaBusquedaClienteRCP_FACELECT();
    });

    $("#btnImpCompRCP_FACELECT").click(function () {
        var tipoCompRCP_FACELECT = $("#txtHIdTipoComRCP_FACELECT").val();
        if (tipoCompRCP_FACELECT === "" || tipoCompRCP_FACELECT === null || idCompCreadoRCP_FACELECT === "" || idCompCreadoRCP_FACELECT === null) {
            setMensaje("#mensajeRCP_FACELECT", "NO HAY COMPROBANTE POR IMPRIMIR", MSG.INFO2);
            return;
        }
        setMensaje("#mensajeRCP_FACELECT", "", MSG.INFO2);
        $.download('GenerarRep_Comprobante_Pago.htm', 'filename=reporte&format=pdf&tipo_comprobante=' + tipoCompRCP_FACELECT + '&id_comprobante=' + idCompCreadoRCP_FACELECT + '&nombre_comprobante=' +
                obtenerNombreReporteComprobantePagoElect(tipoCompRCP_FACELECT, serieCompCreadoRCP_FACELECT, numeroCompCreadoRCP_FACELECT), "btnImpCompRCP_FACELECT", "mensajeRCP_FACELECT", "GENERANDO COMPROBANTE", "COMPROBANTE GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR COMPROBANTE");
    });

    $("#btnBuscarSuministroRCP_FACELECT").click(function () {
        $("#txtNumInscripcionRCP_FACELECT").val($.trim($("#txtNumInscripcionRCP_FACELECT").val()));
        if ($("#txtNumInscripcionRCP_FACELECT").val().length === 0 || !isNumeric($("#txtNumInscripcionRCP_FACELECT").val())) {
            $("#txtNumInscripcionRCP_FACELECT").focus();
            setMensaje("#mensajeRCP_FACELECT", "SOLO N&Uacute;MEROS EN EL CAMPO SUMINISTRO", 3);
            return;
        }
        $("#dialog-BuscarSuministroRCP_FACELECT").dialog("open");
    });

    buscaEscogeComprobantePago({
        inputSerie: "#txtSerieModRCP_FACELECT",
        inputNumero: "#txtNumModRCP_FACELECT",
        btn: "#btnBuscarDocModRCP_FACELECT",
        tiposDoc: '01|03'
    });

    buscaEscogeSuministro({
        input: "#txtNumInscripcionRCP_FACELECT",
        btn: "#btnBuscarSuministroRCP_FACELECT"
    });
}

function esLongitudDocumSoliValidaRCP_FACELECT(doc) {
    var longitud = $(doc).attr("maxlength");
    if (String($(doc).val().length) !== longitud) {
        $("#mensajeRCP_FACELECT").html("<span class='lbFracaso'>DOCUMENTO INV&Aacute;LIDO, DEBE TENER " + longitud + " N&Uacute;MEROS</span>");
        $(doc).focus();
        return false;
    }
    return true;
}

function evaluarFormParaBusquedaClienteRCP_FACELECT() {
    var cambioLabel = cambiaLabelBotonBuscarClientePorRuc_A_BUSCAR_RCP_FACELECT("#btnBuscarClienteSoliRCP_FACELECT", "#txtDocSoliRCP_FACELECT");
    if (cambioLabel) {
        return;
    }
    var tipoDoc = "#txtIdTipoDocSoliRCP_FACELECT";
    if ($(tipoDoc).val().length === 0) {
        $("#mensajeRCP_FACELECT").html("<span class='lbFracaso'>INGRESE EL TIPO DE DOCUMENTO</span>");
        $(tipoDoc).focus();
        return;
    }

    if ($(tipoDoc).val().length === 0) {
        $("#mensajeRCP_FACELECT").html("<span class='lbFracaso'>INGRESE EL N&Uacute;MERO DE DOCUMENTO</span>");
        $(tipoDoc).focus();
        return;
    }

    var doc = "#txtDocSoliRCP_FACELECT";
    if (!esLongitudDocumSoliValidaRCP_FACELECT(doc)) {
        return;
    }

    if ($(tipoDoc).val() === "6") {
        var RUCValido = validaRUC($.trim($(doc).val()));
        if (!RUCValido) {
            $("#mensajeRCP_FACELECT").html("<span class='lbFracaso'>RUC INV&Aacute;LIDO</span>");
            $(doc).focus();
            return;
        }
    }

    buscarClientePorRucRCP_FACELECT();
}

function iniciarRCP_FACELECT() {
    $("#mensajeRCP_FACELECT").html("");
    $("#btnNuevoRCP_FACELECT").button("option", "disabled", true);
    $("#btnAceptarRCP_FACELECT").button("option", "disabled", false);
    $("#btnImpCompRCP_FACELECT").button("option", "disabled", true);
    $("#txtIdTipoComRCP_FACELECT").attr("readonly", false);
    $("#tabsRCP_FACELECT").tabs({
        disabled: false
    });
    $("#btnBuscarClienteSoliRCP_FACELECT").attr("value", "BUSCAR");
    $("#txtDocSoliRCP_FACELECT").attr("readonly", false);
    $("#trDocumModRCP_FACELECT").hide();
    $("#trTipoOperacionRCP_FACELECT").hide();
    $("#trTipoNotaRCP_FACELECT").hide();
    $("#trSuministroRCP_FACELECT").hide();

    $("#txtHIdServicioRCP_FACELECT").val("");
    $("#txtHImponibleServicioRCP_FACELECT").val("");

    $("#txtHIdTipoComRCP_FACELECT").val("");
    $("#txtHIdUbigeoSoliRCP_FACELECT").val("");
    $("#txtHIdModRCP_FACELECT").val("");
    $("#txtHIdTipoDocModRCP_FACELECT").val("");
    $("#txtHIdTipoOpeRCP_FACELECT").val("");
    $("#txtHIdMotNotaRCP_FACELECT").val("");
    $("#txtRazSocialSoliRCP_FACELECT").attr("readonly", true);

    $(".trPersonaSoliRCP_FACELECT").hide();
    $(".trInstitucionSoliRCP_FACELECT").hide();
    $("#trRetencionFormaPagoRCP_FACELECT").hide();

    $("#td_FechaVencimientoRCP_FACELECT").hide();
    $("#tabsCuotaRCP_FACELECT").hide();
    $("#tliCuotaRCP_FACELECT").hide();

    $('#chkdetraccionRCP_FACELECT').prop('checked', false);
    $('#chkpagocreditoRCP_FACELECT').prop('checked', false);
    $("#tabsRCP_FACELECT").tabs("option", "selected", 0);

    idCompCreadoRCP_FACELECT = null;
    serieCompCreadoRCP_FACELECT = null;
    numeroCompCreadoRCP_FACELECT = null;
}

function cargaServiciosRCP_FACELECT(tipo) {
    if (tipo === TIPO_LISTA_SERVICIO.todos) {
        ajaxGeneral("obtenerServiciosParaComprobantePago.htm", {}, function () {
            setMensaje("#mensajeRCP_FACELECT", "Cargando Servicios ...", 1);
        }, function (datar) {
            ejecutarSuccessDefault(datar,
                    function (mensaje, data) {
                        setMensaje("#mensajeRCP_FACELECT", "", 1);
                        reloadAutoCompleServiciosRCP_FACELECT(eval(data), tipo);
                    },
                    function (mensaje) {
                    }, function (mensaje) {
            });
        }, function () {
        }, function () {
        }, true);
    } else {
        crearAutoComplServiciosRCP_FACELECT(tipo);
    }
}

function removekeyPressEventsRCP_FACELECT(id) {
    $(id).unbind("keypress");
}

function crearAutoComplServiciosRCP_FACELECT(tipo) {
    removekeyPressEventsRCP_FACELECT("#txtIdServicioRCPD_FACELECT");
    cargaDataAutoComp(getListaServiciosRCP_FACELECT(tipo), "#txtIdServicioRCPD_FACELECT", "#txtDescServicioRCPD_FACELECT", "#txtCantidadRCPD_FACELECT", function (id) {
        var tbServicio = {};
        tbServicio = getItemFromLisObjtWithID(getListaServiciosRCP_FACELECT(tipo), id);
        $("#txtHIdServicioRCP_FACELECT").val(id);
        $("#txtHImponibleServicioRCP_FACELECT").val(tbServicio.imponible);
    }, 2, null, function () {
        cargaServiciosRCP_FACELECT(tipo);
    });
}

function crearAutoComplMotNotaRCP_FACELECT(tipoNota) {
    removekeyPressEventsRCP_FACELECT("#txtIdTipoNotaRCP_FACELECT");
    cargaDataAutoComp((tipoNota === TIPO_COM_NOTA_CREDITO) ? getListaMotivoNotaCred() : getListaMotivoNotaDeb(), "#txtIdMotNotaRCP_FACELECT", "#txtDescMotNotaRCP_FACELECT", "#txtIdServicioRCPD_FACELECT", function (id) {
        $("#txtHIdMotNotaRCP_FACELECT").val(id);
        if (esNotaDebitoRCP_FACELECT(tipoNota) && id === ID_MOTIVO_NOTA_PENALIDAD) {
            reiniciarFormDocModRCP_FACELECT();
            crearAutoComplServiciosRCP_FACELECT(TIPO_LISTA_SERVICIO.todos);
        }
    }, 1, null, null);
}

function getListaServiciosRCP_FACELECT(tipo) {
    return tipo === TIPO_LISTA_SERVICIO.todos ? listaServiciosRCP_FACELECT : listaServiciosFacturaRCP_FACELECT;
}

function setListaServiciosRCP_FACELECT(lista, tipo) {
    if (tipo === TIPO_LISTA_SERVICIO.todos) {
        listaServiciosRCP_FACELECT = lista;
    } else {
        listaServiciosFacturaRCP_FACELECT = lista;
    }
}

function cargarDatosFromComprobanteRCP_FACELECT(data) {
    $("#txtHIdModRCP_FACELECT").val(data.id);
    $("#txtHIdTipoDocModRCP_FACELECT").val(data.idTipoComprobante);
    $("#txtClienteDocModRCP_FACELECT").val(data.serie + "-" + data.numero + "-" + data.idCliente + "-" + data.nombreCliente);
    $("#txtSerieModRCP_FACELECT").val(data.serie);
    $("#txtNumModRCP_FACELECT").val(data.numero);
    $("#txtHNumInscripcionRCP_FACELECT").val((data.numInscripcion == 0 ? "" : data.numInscripcion));
    reloadAutoCompleServiciosRCP_FACELECT(data.servicios, TIPO_LISTA_SERVICIO.factura);
}

function reiniciarFormDocModRCP_FACELECT() {
    $("#txtHIdModRCP_FACELECT").val("");
    $("#txtHIdTipoDocModRCP_FACELECT").val("");
    $("#txtClienteDocModRCP_FACELECT").val("");
    $("#txtSerieModRCP_FACELECT").val("");
    $("#txtNumModRCP_FACELECT").val("");
    $("#txtHNumInscripcionRCP_FACELECT").val("");
    cargarDataGridDetalleRCPD_FACELECT();
    actualizarTotalesRCP_FACELECT();
}

function evaluarBusquedaDocumModRCP_FACELECT() {
    var compSoli = [{
            id: "#txtSerieModRCP_FACELECT",
            descripcion: "SERIE_MODIFICA"
        },
        {
            id: "#txtNumModRCP_FACELECT",
            descripcion: "NUMERO_MODIFICA"
        }];

    var mensajeSoli = evaluarCamposVacios(compSoli);
    if ($.trim(mensajeSoli).length !== 0) {
        setMensaje("#mensajeRCP_FACELECT", "CAMPOS FALTANTES EN SOLICITANTE: " + mensajeSoli, 3);
        return;
    }
    buscarDocumentoRCP_FACELECT();
}
function buscarDocumentoRCP_FACELECT() {
    var exito = false;
    ajaxGeneral("obtenerDatosComprobantePagoElectParaGenerarleNota.htm", {
        idTipoNotaGenerar: $("#txtIdTipoComRCP_FACELECT").val(),
        serie: $("#txtSerieModRCP_FACELECT").val().toUpperCase(),
        numero: parseId($("#txtNumModRCP_FACELECT").val(), 8),
        incluirServicios: true,
        tiposDocumento: '01|03'
    },
            function () {
                setMensaje("#mensajeRCP_FACELECT", "BUSCANDO DOCUMENTO...", 1);
            },
            function (datare) {
                ejecutarSuccessDefault(datare,
                        function (mensaje, datar) {
                            var data = JSON.parse(datar);
                            (data.id !== $("#txtHIdModRCP_FACELECT").val()) && reiniciarFormDocModRCP_FACELECT();
                            cargarDatosFromComprobanteRCP_FACELECT(data);
                            setMensaje("#mensajeRCP_FACELECT", mensaje, 0);
                            exito = true;
                            $("#txtIdMotNotaRCP_FACELECT").focus();
                        },
                        function (mensaje) {
                            reiniciarFormDocModRCP_FACELECT();
                            setMensaje("#mensajeRCP_FACELECT", mensaje, 0);
                            $("#txtSerieModRCP_FACELECT").focus();
                        },
                        function (mensaje) {
                            reiniciarFormDocModRCP_FACELECT();
                            setMensaje("#mensajeRCP_FACELECT", mensaje, 0);
                            $("#txtSerieModRCP_FACELECT").focus();
                        });
            },
            function (a, b, errorThrow) {
                reiniciarFormDocModRCP_FACELECT();
                setMensaje("#mensajeRCP_FACELECT", errorThrow, 0);
                $("#txtSerieModRCP_FACELECT").focus();
            },
            function () {

            }
    );
}

function setClienteRucRCP_FACELECT(cliente) {
    var direccionCompleta = cliente.direccion + " " + cliente.departamento + " " + cliente.provincia + " " + cliente.distrito;
    $("#txtRazSocialSoliRCP_FACELECT").val(cliente.nombre);
    $("#txtDirSoliRCP_FACELECT").val(direccionCompleta);
    var cadena=cliente.numeroDocumento;
    if((cadena.substring(0,2))=='10'){
        $("#txtDirSoliRCP_FACELECT").attr("disabled", false); 
    }else{
        $("#txtDirSoliRCP_FACELECT").attr("disabled", true); 
    }
}

function buscarClientePorRucRCP_FACELECT() {
    var exito = false;
    ajaxGeneral("obtenerDatosClientePorRuc.htm", {
        ruc: $("#txtDocSoliRCP_FACELECT").val()
    },
            function () {
                adcoui("#btnBuscarClienteSoliRCP_FACELECT", false);
                $("#txtDirSoliRCP_FACELECT").attr("disabled", true);
                setMensaje("#mensajeRCP_FACELECT", "BUSCANDO CLIENTE...", 1);
            },
            function (datare) {
                ejecutarSuccessDefault(datare,
                        function (mensaje, datar) {
                            var data = JSON.parse(datar);
                            setClienteRucRCP_FACELECT(data);
                            setMensaje("#mensajeRCP_FACELECT", mensaje, 0);
                            if($("#txtDirSoliRCP_FACELECT").val() === "") {
                                $("#txtDirSoliRCP_FACELECT").attr("disabled", false);
                                $("#txtDirSoliRCP_FACELECT").focus();
                            }else {
                                $("#txtDocSoliRCP_FACELECT").attr("readonly", true);
                                $("#txtIdUbigeoSoliRCP_FACELECT").focus();
                            }
                            cambiaLabelBotonBuscarClientePorRuc_A_NUEVO_RCP_FACELECT("#btnBuscarClienteSoliRCP_FACELECT", "#txtDocSoliRCP_FACELECT");
                        },
                        function (mensaje) {
                            setMensaje("#mensajeRCP_FACELECT", mensaje, 0);
                            resetDatosSolicitanteRCP_FACELECT();
                            $("#txtDocSoliRCP_FACELECT").focus();
                        },
                        function (mensaje) {
                            setMensaje("#mensajeRCP_FACELECT", mensaje, 0);
                            resetDatosSolicitanteRCP_FACELECT();
                            $("#txtDocSoliRCP_FACELECT").focus();
                        });
            },
            function (a, b, errorThrow) {
                setMensaje("#mensajeRCP_FACELECT", errorThrow, 0);
                resetDatosSolicitanteRCP_FACELECT();
                $("#txtDocSoliRCP_FACELECT").focus();
            },
            function () {
                adcoui("#btnBuscarClienteSoliRCP_FACELECT", true);
            }
    );
}
function cambiaLabelBotonBuscarClientePorRuc_A_BUSCAR_RCP_FACELECT(btn, txtNroDocu) {
    if ($.trim($(btn).attr("value")) == "NUEVO") {
        resetDatosSolicitanteRCP_FACELECT();
        $(txtNroDocu).val("");
        $(btn).attr("value", "BUSCAR");
        $(btn).button({label: "BUSCAR"});
        estilizaBoton(btn, BTN.BUSCAR);
        $(txtNroDocu).attr("readonly", false);
        $(txtNroDocu).focus();
        return true;
    } else {
        return false;
    }
}
function cambiaLabelBotonBuscarClientePorRuc_A_NUEVO_RCP_FACELECT(btn, txtNroDocu) {
    if ($.trim($(btn).attr("value")) == "BUSCAR") {
        $(btn).attr("value", "NUEVO");
        $(btn).button({label: "NUEVO"});
        estilizaBoton(btn, BTN.NUEVO);
    }
}
function evaluarFormParaRegistrarRCP_FACELECT() {
    var evaluacion = evaluarPaginaRCP_FACELECT();
    if (evaluacion.length > 0) {
        setMensaje("#mensajeRCP_FACELECT", evaluacion, 3);
        return;
    }
    if (!esLongitudDocumSoliValidaRCP_FACELECT("#txtDocSoliRCP_FACELECT")) {
        return;
    }
    var ok = "\u00BFDESEA REGISTRAR EL COMPROBANTE DE PAGO ?";
    var msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + ok + "</span></strong></p>";
    $("#dialog-GuardarRCP_FACELECT").dialog('open');
    $("#dialog-GuardarRCP_FACELECT").html(msj);
}

function reiniciarFormRCP_FACELECT() {
    $("#formRCP_FACELECT").get(0).reset();
    $("#txtHNumInscripcionRCP_FACELECT").val("");
    $("#btnBuscarClienteSoliRCP_FACELECT").button("option", "disabled", false);
    iniciarRCP_FACELECT();
    cargarDataGridDetalleRCPD_FACELECT();
    cargarDataGridDetalleCuotaRCPD_FACELECT();
    asignarTipoDocumentoRUCPorDefectoRCP_FACELECT();
    habilitarComponentesFacturaConSolicitudRCP_FACELECT(false);
    limpiarComponentesFacturaConSolicitudRCP_FACELECT();
    gotoHead();
}

function agregarItemRCPD_FACELECT() {
    $("#txtImporteRCPD_FACELECT").val(redondea($("#txtImporteRCPD_FACELECT").val(), 3));
    var precioU = parseFloat($("#txtImporteRCPD_FACELECT").val());
    var cantidad = parseFloat($("#txtCantidadRCPD_FACELECT").val());
    var importe = Number(redondea(precioU * cantidad, 2));
    var item = {
        idServicio: $("#txtHIdServicioRCP_FACELECT").val(),
        imponible: $("#txtHImponibleServicioRCP_FACELECT").val(),
        descripcion: $("#txtDescServicioRCPD_FACELECT").val(),
        observacion: $("#txtObservacionRCPD_FACELECT").val().toUpperCase(),
        precioUni: precioU,
        cantidad: cantidad,
        importe: importe
    };
    agregarItemGridDetalleRCPD_FACELECT(item);
    resetDetalleFormItemRCPD_FACELECT();
    actualizarTotalesRCP_FACELECT();
}

function agregarCuotaRCPD_FACELECT() {
    var monto = parseFloat($("#txtMontoCuotaRCPD_FACELECT").val());
    var fechaCuota = $("#txt_FechaCuotaRCP_FACELECT").val();
    var cuota = {
        numero: obtenerUltimoNumeroCuotaRCPD_FACELECT(),
        fecha: fechaCuota,
        monto: monto
    };
    $("#txt_FechaCuotaRCP_FACELECT").datepicker("option", "minDate", fechaCuota);
    $("#txt_FechaVencimientoRCP_FACELECT").datepicker("option", "minDate", fechaCuota);
    agregarCuotaGridDetalleCuotaRCPD_FACELECT(cuota);
    resetCuotaFormRCPD_FACELECT();
}


function actualizarTotalesRCP_FACELECT() {
    var total = Number(0);
    var subTotal = Number(0);
    var igvTotal = Number(0);
    var igvH = $("#txtHIGVRCP_FACELECT").val();
    var igvR;
    var redondeo;
    var red = "#txtRedondeoRCPD_FACELECT";
    var tot = "#txtTotalRCPD_FACELECT";
    var igv = "#txtIGVRCPD_FACELECT";
    var sTotal = "#txtImporteTotalRCPD_FACELECT";
    igvH = Number(igvH);
    var lista = obtenerDataTablaDetalleRCPD_FACELECT();
    for (var i in lista) {
        var servicio = lista[i];
        subTotal = Number(subTotal + servicio.importe);
        if (servicio.imponible === 'true') {
            igvR = Number(redondea(servicio.importe * igvH, 2));
            total = Number(redondeaMonto(total + Number(redondeaMonto(redondea(igvR + servicio.importe, 2)))));
            igvTotal = igvTotal + igvR;
        } else {
            total = Number(redondeaMonto(total + servicio.importe));
        }
    }
    var totalGeneral = Number(redondeaMonto(redondea(igvTotal + subTotal, 2)));
    redondeo = Number(redondea(igvTotal + subTotal - totalGeneral, 2));
    redondeo = redondeo.toFixed(2);
    total = totalGeneral.toFixed(2);
    subTotal = subTotal.toFixed(2);
    igvTotal = igvTotal.toFixed(2);
    $(igv).val(igvTotal);
    $(red).val(redondeo);
    $(tot).val(total);
    $(sTotal).val(subTotal);
}

function resetDetalleFormItemRCPD_FACELECT() {
    $("#txtHIdServicioRCP_FACELECT").val("");
    $("#txtHImponibleServicioRCP_FACELECT").val("");
    $("#txtDescServicioRCPD_FACELECT").val("");
    $("#txtImporteRCPD_FACELECT").val("");
    $("#txtCantidadRCPD_FACELECT").val("");
    $("#txtIdServicioRCPD_FACELECT").val("");
    $("#txtObservacionRCPD_FACELECT").val("");
    $("#txtIdServicioRCPD_FACELECT").focus();
}

function resetCuotaFormRCPD_FACELECT() {
    $("#txt_FechaCuotaRCP_FACELECT").val("");
    $("#txtMontoCuotaRCPD_FACELECT").val("");
    $("#txt_FechaCuotaRCP_FACELECT").focus();
}

function evaluarFormAgregarItemRCPD_FACELECT() {
    var evaluacion = evaluarItemRCPD_FACELECT();
    if (evaluacion.length > 0) {
        setMensaje("#mensajeRCP_FACELECT", evaluacion, 3);
        return;
    }
    agregarItemRCPD_FACELECT();
}

function evaluarFormCuotaAgregarRCPD_FACELECT() {
    if (!isNotVacio($("#txt_FechaCuotaRCP_FACELECT").val())) {
        $("#txt_FechaCuotaRCP_FACELECT").focus();
        setMensaje("#mensajeRCP_FACELECT", "DEBE SELECCIONAR LA FECHA DE LA CUOTA", 3);
        return;
    }
    if (!isNotVacio($("#txtMontoCuotaRCPD_FACELECT").val()) === 0) {
        $("#txtMontoCuotaRCPD_FACELECT").focus();
        setMensaje("#mensajeRCP_FACELECT", "EL MONTO DE LA CUOTA DEBE SER MAYOR A 0", 3);
        return;
    }
    if (parseFloat($("#txtMontoCuotaRCPD_FACELECT").val()) === 0) {
        $("#txtMontoCuotaRCPD_FACELECT").focus();
        setMensaje("#mensajeRCP_FACELECT", "EL MONTO DE LA CUOTA DEBE SER MAYOR A 0", 3);
        return;
    }
    agregarCuotaRCPD_FACELECT();
}

function evaluarItemRCPD_FACELECT() {
//EN SERVICIOS    
    if (!isNotVacio($("#txtIdServicioRCPD_FACELECT").val())) {
        $("#txtIdServicioRCPD_FACELECT").focus();
        return "NO SE HA ELEGIDO SERVICIO";
    }

    if (esItemRepetidoRCPD_FACELECT()) {
        $("#txtIdServicioRCPD_FACELECT").focus();
        return "YA SE AGREGO EL SERVICIO SELECCIONADO";
    }

    if (!isNotVacio($("#txtCantidadRCPD_FACELECT").val())) {
        $("#txtCantidadRCPD_FACELECT").focus();
        return "INGRESE LA CANTIDAD DEL SERVICIO";
    }

    if (!isNotVacio($("#txtImporteRCPD_FACELECT").val())) {
        $("#txtImporteRCPD_FACELECT").focus();
        return "INGRESE EL IMPORTE DEL SERVICIO";
    }

    if (parseFloat($("#txtCantidadRCPD_FACELECT").val()) === 0) {
        $("#txtCantidadRCPD_FACELECT").focus();
        return "LA CANTIDAD DEBE SER MAYOR A 0";
    }
    validandoTipoComprobanteGenerarRCPD_FACELECT();
    return "";
}
function validandoTipoComprobanteGenerarRCPD_FACELECT(){
    var idTipoComprobante = $("#txtIdTipoComRCP_FACELECT").val();
    var idMotivoNota = $("#txtIdMotNotaRCP_FACELECT").val();
    if(idTipoComprobante === TIPO_COM_NOTA_CREDITO) {
        if(idMotivoNota === ID_MOTIVO_NOTA_AJUSTES){
            if (parseFloat($("#txtImporteRCPD_FACELECT").val()) < 0) {
                $("#txtImporteRCPD_FACELECT").focus();
                return "EL IMPORTE DEBE SER MAYOR O IGUAL A 0";
            }
        }
    } else{
        if (parseFloat($("#txtImporteRCPD_FACELECT").val()) === 0) {
            $("#txtImporteRCPD_FACELECT").focus();
            return "EL IMPORTE DEBE SER MAYOR A 0";
        }
    }
}
function obtenerDataTablaDetalleRCPD_FACELECT() {
    $("#tbDetalleRCPD_FACELECT").trigger('reloadGrid');
    return $("#tbDetalleRCPD_FACELECT").getGridParam('data');
}
function esItemRepetidoRCPD_FACELECT() {
    var lista = obtenerDataTablaDetalleRCPD_FACELECT();
    for (var i in lista) {
        if (lista[i].idServicio === $("#txtHIdServicioRCP_FACELECT").val()) {
            return true;
        }
    }
    return false;
}

function obtenerDataTablaDetalleCuotaRCPD_FACELECT() {
    $("#tbDetalleCuotaRCPD_FACELECT").trigger('reloadGrid');
    return $("#tbDetalleCuotaRCPD_FACELECT").getGridParam('data');
}
function obtenerUltimoNumeroCuotaRCPD_FACELECT() {
    var lista = obtenerDataTablaDetalleCuotaRCPD_FACELECT();
    var numCuota = 0;
    for (var i in lista) {
        numCuota = lista[i].numero;
    }
    return ++numCuota;
}
function actualizarNumerosCuotasRCPD_FACELECT() {
    var lista = obtenerDataTablaDetalleCuotaRCPD_FACELECT();
    var data = new Array();
    var cuota;
    var numCuota = 1;
    var fechaUltimaCuota = new Date();
    for (var i in lista) {
        cuota = new Object();
        cuota.numero = numCuota;
        cuota.fecha = lista[i].fecha;
        cuota.monto = lista[i].monto;
        cuota.btnEliminarCuota = getBtnEliminarCuotaRCP_FACELECT(numCuota);
        fechaUltimaCuota = lista[i].fecha;
        numCuota++;
        data.push(cuota);
    }
    $("#txt_FechaCuotaRCP_FACELECT").datepicker("option", "minDate", fechaUltimaCuota);
    $("#txt_FechaVencimientoRCP_FACELECT").datepicker("option", "minDate", fechaUltimaCuota);
    cargarDataGridDetalleCuotaRCPD_FACELECT();
}

function esBoletaOFacturaRCP_FACELECT(idTipo) {
    return (idTipo === TIPO_COM_FACTURA || idTipo === TIPO_COM_BOLETA);
}

function esNotaDebitoRCP_FACELECT(idTipo) {
    return idTipo === TIPO_COM_NOTA_DEBITO;
}
function esFacturaRCP_FACELECT(idTipo) {
    return idTipo === TIPO_COM_FACTURA;
}

function evaluarPaginaRCP_FACELECT() {

    if (!isNotVacio($("#txtDescTipoComRCP_FACELECT").val())) {
        $("#txtIdTipoComRCP_FACELECT").focus();
        return "NO SE HA ELEGIDO EL TIPO DE COMPROBANTE";
    }

    if (!esBoletaOFacturaRCP_FACELECT($("#txtHIdTipoComRCP_FACELECT").val()) && (!esNotaDebitoRCP_FACELECT($("#txtHIdTipoComRCP_FACELECT")) && $("#txtHIdMotNotaRCP_FACELECT").val() !== ID_MOTIVO_NOTA_PENALIDAD) && !isNotVacio($("#txtHIdModRCP_FACELECT").val())) {
        $("#txtSerieModRCP_FACELECT").focus();
        return "DEBE SELECCIONAR EL DOCUMENTO AL QUE MODIFICA";
    }

    if (!esBoletaOFacturaRCP_FACELECT($("#txtHIdTipoComRCP_FACELECT").val()) && !isNotVacio($("#txtHIdMotNotaRCP_FACELECT").val())) {
        $("#txtIdMotNotaRCP_FACELECT").focus();
        return "DEBE SELECCIONAR EL MOTIVO DE LA NOTA";
    }

    if (esBoletaOFacturaRCP_FACELECT($("#txtHIdTipoComRCP_FACELECT").val()) && !isNotVacio($("#txtHIdTipoOpeRCP_FACELECT").val())) {
        $("#txtIdTipoOpeRCP_FACELECT").focus();
        return "DEBE SELECCIONAR EL TIPO DE OPERACION";
    }

    if (obtenerDataTablaDetalleRCPD_FACELECT().length === 0) {
        $("#txtIdServicioRCPD_FACELECT").focus();
        return "DEBE ELEGIR ALMENOS UN SERVICIO";
    }

//EN SOLICITANTE
    var compSoli = [];
    compSoli.push({
        id: "#txtDocSoliRCP_FACELECT",
        descripcion: "NUM_DOC"
    });
    if ($("#txtIdTipoDocSoliRCP_FACELECT").val() !== TIPO_DOC_RUC) {
        compSoli.push({
            id: "#txtNombresSoliRCP_FACELECT",
            descripcion: "NOMBRES"
        }, {
            id: "#txtApePatSoliRCP_FACELECT",
            descripcion: "APELLIDO_PATERNO"
        }, {
            id: "#txtApeMatSoliRCP_FACELECT",
            descripcion: "APELLIDO_MATERNO"
        });
    } else {
        compSoli.push({
            id: "#txtRazSocialSoliRCP_FACELECT",
            descripcion: "RAZON_SOCIAL"
        });
    }

    var mensajeSoli = evaluarCamposVacios(compSoli);
    if ($.trim(mensajeSoli).length !== 0) {
        $("#tabsRCP_FACELECT").tabs("option", "selected", 1);
        return "CAMPOS FALTANTES EN SOLICITANTE: " + mensajeSoli;
    }

    var mensajeSoliDir = evaluarCamposVacios([{
            id: "#txtDirSoliRCP_FACELECT",
            descripcion: "DIRECCI&Oacute;N"
        }, {
            id: "#txtIdUbigeoSoliRCP_FACELECT",
            descripcion: "UBIGEO"
        }]);
    if ($.trim(mensajeSoliDir).length !== 0) {
        $("#tabsRCP_FACELECT").tabs("option", "selected", 1);
        return "CAMPOS FALTANTES EN SOLICITANTE: " + mensajeSoliDir;
    }

    if (esBoletaOFacturaRCP_FACELECT($("#txtHIdTipoComRCP_FACELECT").val()) && $("#chkpagocreditoRCP_FACELECT").is(':checked') && !isNotVacio($("#txt_FechaVencimientoRCP_FACELECT").val())) {
        $("#txt_FechaVencimientoRCP_FACELECT").focus();
        return "DEBE SELECCIONAR LA FECHA DE VENCIMIENTO";
    }

    if ($("#chkpagocreditoRCP_FACELECT").is(':checked') && obtenerDataTablaDetalleCuotaRCPD_FACELECT().length === 0) {
        $("#txtIdServicioRCPD_FACELECT").focus();
        return "DEBE INGRESAR AL MENOS UNA CUOTA";
    }
    return "";
}

function getDataFromServiciosRCP_FACELECT() {
    var servicios = [];
    var lista = obtenerDataTablaDetalleRCPD_FACELECT();
    for (var i in lista) {
        servicios.push({
            numServicio: lista[i].idServicio,
            cantidad: lista[i].cantidad,
            costo: lista[i].precioUni,
            observacion: lista[i].observacion,
            imponible: lista[i].imponible
        });
    }
    return servicios;
}

function getDataFromCuotasRCP_FACELECT() {
    var cuotas = [];
    var lista = obtenerDataTablaDetalleCuotaRCPD_FACELECT();
    for (var i in lista) {
        cuotas.push({
            numCouta: lista[i].numero,
            montoCuota: lista[i].monto,
            fechaCuota: lista[i].fecha
        });
    }
    return cuotas;
}

function obtenerNombreClienteRCP_FACELECT() {
    var resp = $("#txtRazSocialSoliRCP_FACELECT").val();
    if ($("#txtIdTipoDocSoliRCP_FACELECT").val() !== TIPO_DOC_RUC) {
        resp = $("#txtNombresSoliRCP_FACELECT").val() + " " + $("#txtApePatSoliRCP_FACELECT").val() + " " + $("#txtApeMatSoliRCP_FACELECT").val();
    }
    return resp;
}
function obtenerDataRCP_FACELECT() {
    var data = {};
    data.idTipoComprobante = $("#txtHIdTipoComRCP_FACELECT").val();
    data.idProvinciaGenera = $("#txtHIdProvinciaRCP_FACELECT").val();
    data.idDistritoGenera = $("#txtHIdDistritoRCP_FACELECT").val();
    data.idTipoDocumentoCliente = $("#txtIdTipoDocSoliRCP_FACELECT").val();
    data.idCliente = $("#txtDocSoliRCP_FACELECT").val();
    data.nombreCompletoCliente = obtenerNombreClienteRCP_FACELECT();
    data.direccionCliente = $("#txtDirSoliRCP_FACELECT").val();
    data.idUbigeo = $("#txtHIdUbigeoSoliRCP_FACELECT").val();
    data.listaServicios = getDataFromServiciosRCP_FACELECT();
    data.redondeo = $("#txtRedondeoRCPD_FACELECT").val();
    data.igv = $("#txtIGVRCPD_FACELECT").val();
    data.total = $("#txtTotalRCPD_FACELECT").val();
    data.importe = $("#txtImporteTotalRCPD_FACELECT").val();
    data.igvUtilizado = $("#txtHIGVRCP_FACELECT").val();
    data.idComprobanteAfectado = $("#txtHIdModRCP_FACELECT").val();
    data.idTipoDocCompAfectado = $("#txtHIdTipoDocModRCP_FACELECT").val();
    data.idTipoOperacion = $("#txtHIdTipoOpeRCP_FACELECT").val();
    data.idMotivoNota = $("#txtHIdMotNotaRCP_FACELECT").val();
    data.descripcionMotivo = $("#txtDescMotNotaRCP_FACELECT").val();
    data.numInscripcion = $("#txtHNumInscripcionRCP_FACELECT").val();
    data.numSolicitud = $("#txtHNumSolicitudRCP_FACELECT").val();
    data.esSujetoDetraccion = false;
    data.esPagoCredito = false;
    if (esBoletaOFacturaRCP_FACELECT($("#txtHIdTipoComRCP_FACELECT").val())) {
        data.esSujetoDetraccion = $("#chkdetraccionRCP_FACELECT").is(':checked');
        data.esPagoCredito = $("#chkpagocreditoRCP_FACELECT").is(':checked');

        if (data.esPagoCredito) {
            data.fechaVencimiento = $("#txt_FechaVencimientoRCP_FACELECT").val();
            data.listaCuotas = getDataFromCuotasRCP_FACELECT();
        }
    }

    return data;
}

function guardarComprobanteRCP_FACELECT() {
    var exito = false;
    var url = "registrarComprobantePagoElect.htm";
    ajaxGeneral(url, {
        datos: JSON.stringify(obtenerDataRCP_FACELECT())
    }, function () {
        $("#mensajeRCP_FACELECT").html("<span class='lbinfo'>GUARDANDO...</span>");
        $("#btnAceptarRCP_FACELECT").button("option", "disabled", true);
        $("#btnSalirRCP_FACELECT").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    exito = true;
                    $("#mensajeRCP_FACELECT").html(mensaje);
                    adcoui("#btnImpCompRCP_FACELECT", true);
                    $("#txtIdTipoComRCP_FACELECT").attr("readonly", true);
                    var dataArray = data.split(",");
                    idCompCreadoRCP_FACELECT = dataArray[0];
                    serieCompCreadoRCP_FACELECT = dataArray[1];
                    numeroCompCreadoRCP_FACELECT = dataArray[2];
                }, function (mensaje) {
            $("#mensajeRCP_FACELECT").html(mensaje);
            $("#btnAceptarRCP_FACELECT").focus();
        }, function (mensaje) {
            $("#mensajeRCP_FACELECT").html(mensaje);
            $("#btnAceptarRCP_FACELECT").focus();
        });
    },
            function (a, b, errorThrow) {

                $("#mensajeRCP_FACELECT").html(errorThrow);
            },
            function () {
                $("#btnAceptarRCP_FACELECT").button("option", "disabled", exito);
                $("#btnNuevoRCP_FACELECT").button("option", "disabled", !exito);
                $("#btnSalirRCP_FACELECT").button("option", "disabled", false);
            }
    );
}



function cargaDatosFromSuministroRCPD_FACELECT(data) {
    var dataTitular = data.titular;
    if (dataTitular.tbClientePK.idTipoDocumentoT !== TIPO_DOCUMENTO.RUC) {
        $("#dialog-TitularNoJuridicoRCP_FACELECT").dialog('open');
        setMensaje("#mensajeRCP_FACELECT", "", 1);
        limpiarNumInscripcionRCP_FACELECT();
        return;
    }
    $("#txtDocSoliRCP_FACELECT").val(dataTitular.tbClientePK.idCliente);
    asignarTipoDocSoliDefaultRCP_FACELECT(TIPO_DOC_RUC);
    $("#txtHNumInscripcionRCP_FACELECT").val($("#txtNumInscripcionRCP_FACELECT").val());
    cambiarEstadoSolicitanteRCPD_FACELECT(true);
    evaluarFormParaBusquedaClienteRCP_FACELECT();
}

function cambiarEstadoSolicitanteRCPD_FACELECT(estado) {
    $("#txtIdTipoDocSoliRCP_FACELECT").attr("disabled", estado);
    $("#txtDocSoliRCP_FACELECT").attr("disabled", estado);
    $("#txtNumInscripcionRCP_FACELECT").attr("disabled", estado);
    $("#btnBuscarSuministroRCP_FACELECT").button("option", "disabled", estado);
}

function buscarSuministroRCPD_FACELECT() {
    ajaxGeneral("obtenerDatosSuministro.htm", {
        numInscripcion: $("#txtNumInscripcionRCP_FACELECT").val()
    },
            function () {
                $("#btnBuscarSuministroRCP_FACELECT").button("option", "disabled", true);
                setMensaje("#mensajeRCP_FACELECT", "BUSCANDO SUMINISTRO...", 1);
            },
            function (datare) {
                ejecutarSuccessDefault(datare,
                        function (mensaje, datar) {
                            var data = JSON.parse(datar);
                            cargaDatosFromSuministroRCPD_FACELECT(data);
                        },
                        function (mensaje) {
                            setMensaje("#mensajeRCP_FACELECT", mensaje, 0);
                            $("#txtNumInscripcionRCP_FACELECT").focus();
                        },
                        function (mensaje) {
                            setMensaje("#mensajeRCP_FACELECT", mensaje, 0);
                            $("#txtNumInscripcionRCP_FACELECT").focus();
                        });
            },
            function (a, b, errorThrow) {
                setMensaje("#mensajeRCP_FACELECT", errorThrow, 0);
            }, function () {

    }
    );
}


function cargarDatosComprobantePorSolicitud_RCP_FACELECT() {
    var numSolicitud = $("#txtHNumSolicitudRCP_FACELECT").val();
    if (numSolicitud !== "" && numSolicitud !== null) {
        habilitarComponentesFacturaConSolicitudRCP_FACELECT(true);
        asignarValorAC("#txtIdTipoComRCP_FACELECT", "#txtDescTipoComRCP_FACELECT", '01');
        cambioTipoCompRCP_FACELECT('01');
        asignarValorAC("#txtIdTipoOpeRCP_FACELECT", "#txtDescTipoOpeRCP_FACELECT", '01');
        $("#txtHIdTipoOpeRCP_FACELECT").val('01');
        $("#txtDocSoliRCP_FACELECT").val($("#txtHNumDocumentoSolRCP_FACELECT").val());
        $("#btnBuscarClienteSoliRCP_FACELECT").click();
        $("#txtIdUbigeoSoliRCP_FACELECT").focus();
        var servicios = getListaServiciosPorSolicitudRCP_FACELECT();
        var ss = new Array();
        for (var i in servicios) {
            var servicio = servicios[i];
            if (servicio.precio > 0) {
                var obj = new Object();
                obj.idServicio = servicio.numServicio;
                obj.cantidad = servicio.cantidad;
                obj.descripcion = servicio.descripcion;
                obj.importe = Number(redondea((servicio.precio * servicio.cantidad), 2));
                obj.imponible = servicio.imponible + "";
                obj.observacion = "";
                obj.precioUni = Number(redondea(servicio.precio, 2));
                ss.push(obj);
            }
        }
        cargarDataGridDetalleRCPD_FACELECT(ss);
        actualizarTotalesRCP_FACELECT();
    } else {
        habilitarComponentesFacturaConSolicitudRCP_FACELECT(false);
    }
}

function habilitarComponentesFacturaConSolicitudRCP_FACELECT(valor) {
    if (valor) {
        $("#trNumSolicitudRCP_FACELECT").show();
    } else {
        $("#trNumSolicitudRCP_FACELECT").hide();
    }
    adco("#txtNumInscripcionRCP_FACELECT", !valor);
    adcoui("#btnBuscarSuministroRCP_FACELECT", !valor);
    adco("#txtIdTipoComRCP_FACELECT", !valor);
    adco("#txtIdTipoOpeRCP_FACELECT", !valor);
    adco("#txtIdServicioRCPD_FACELECT", !valor);
    adco("#txtCantidadRCPD_FACELECT", !valor);
    adco("#txtImporteRCPD_FACELECT", !valor);
    adco("#txtObservacionRCPD_FACELECT", !valor);
    adcoui("#btnAgregarRCPD_FACELECT", !valor);
    adco("#txtIdTipoDocSoliRCP_FACELECT", !valor);
}

function limpiarComponentesFacturaConSolicitudRCP_FACELECT() {
    $("#txtHNumInscripcionRCP_FACELECT").val("");
    $("#txtHNumSolicitudRCP_FACELECT").val("");
    $("#txtHIdTipoDocumentoSolRCP_FACELECT").val("");
    $("#txtHNumDocumentoSolRCP_FACELECT").val("");
    $("#txtHServiciosRCP_FACELECT").val("");
}