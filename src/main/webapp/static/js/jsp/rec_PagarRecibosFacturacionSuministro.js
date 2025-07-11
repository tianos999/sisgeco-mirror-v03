var total_PRFSFacturacion;
var IdTipoDocumentoSustento = new Array();
IdTipoDocumentoSustento[1] = "R Fact.";
IdTipoDocumentoSustento[2] = "R Col.";
IdTipoDocumentoSustento[3] = "N Cred.";
IdTipoDocumentoSustento[4] = "N Deb.";
IdTipoDocumentoSustento[5] = "N Pago.";
IdTipoDocumentoSustento[6] = "N Cob.";
var ultTipoPagoSel = TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO;
var flagPagarCualquierRecibo = false;
var idCorrSuministroAutorizacionPagoEspecial = null;

function inicia_rec_PagarReciboFacturacionSuministro(isCajeroCerrado, isUsuarioEsRecaudador, isCajaDiaAnteriorCerrada, listaTipoPagoRecibo, listaTipoPagoRecaudadorElect, listaRecaudadoresElectronicos) {
    verificarAccesoUsuarioHost(["#txtSuminitro_PRFS"], "#btnBuscarRecibo_PRFS", "#mensaje_PRFS");
    $("#btnBuscarRecibo_PRFS").button();
    $("#btnBuscarAvanzada_PRFS").button();
    $("#btnPagarRecibo_PRFS").button();
    estilizaBoton("#btnBuscarRecibo_PRFS", BTN.BUSCAR);
    estilizaBoton("#btnBuscarAvanzada_PRFS", BTN.BUSCAR);
    estilizaBoton("#btnPagarRecibo_PRFS", BTN.ACEPTAR);
    $("#txtImporteEntregado_PRFS").attr("disabled", true);
    $("#btnPagarRecibo_PRFS").button('option', 'disabled', true);
    $("#btnImprimirDuplicadoTicket_PRFS").button();
    estilizaBoton("#btnImprimirDuplicadoTicket_PRFS", BTN.IMPRIMIR);
    $("#btnImprimirDuplicadoTicket_PRFS").hide();
    cargaDataAutoComp(listaTipoPagoRecibo, "#txtIdTipoPago_PRFS", "#txtDescTipoPago_PRFS", "#txtImporteEntregado_PRFS", function (id) {
        seleccionarTipoPago_PRFS(id);
    }, 1, null, function () {
        obtenerTipoPagoRecibo("#txtIdTipoPago_PRFS", "#txtDescTipoPago_PRFS", "#txtImporteEntregado_PRFS");
    });
    cargaDataAutoComp(listaRecaudadoresElectronicos, "#txtDniRecaudador_PRFS", "#txtNombresRecaudador_PRFS", "#txtMotivoRegularizacion_PRFS", function (id) {
        seleccionarTipoPago_PRFS((id == '00000018' || id == '00000020' || id == '00000021') ? '13' : '1');
        calcularTipoPagoRecaudadorElectronico(id, "#txtIdTipoPago_PRFS", "#txtDescTipoPago_PRFS");
    }, null, null, function () {
        obtenerRecaudadoresElectronicos("#txtDniRecaudador_PRFS", "#txtNombresRecaudador_PRFS", "#txtSuminitro_PRFS");
    });
    $("#trEstablecimientoPRF").hide();
    $(".divSeleccionRecElect_PRFS").hide();

    creaTabla_PRFS();
    creaTablaAplicar_PRFS();
    $.addBtnImprimir("#tbDetalle_PRFS");

    crearDialogMensajeConfirmacion("#dialog-ConfirmarSeleccionReciboPagar_PRFS", null, function () {
        seleccionarRecibos_PRFS(true);//marcar los recibos anteriores
    },
            null, "NO PUEDE SELECCIONAR ESTE RECIBO, DEBE SELECCIONAR El(LOS) RECIBO(S) ANTERIOR(ES). \u00BFDESEA REALIZAR DICHA OPERACI\xD3N?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmarDeseleccionReciboPagar_PRFS", null, function () {
        seleccionarRecibos_PRFS(false);//desmarcar los recibos posteriores
    },
            null, "NO PUEDE DESELECCIONAR ESTE RECIBO, DEBE DESELECCIONAR El(LOS) RECIBO(S) POSTERIOR(ES). \u00BFDESEA REALIZAR DICHA OPERACI\xD3N?");

    crearDialogReapertura_PRFS();    
    crearTablaListaPagoMixto('#tbListTiposPagosPM_PRFS', obtenerListaTipoPagosPagoMixto($.grep(listaTipoPagoRecibo, function(tipoPago){
        return tipoPago.id.toString() !== TIPO_PAGO_RECIBO.PAGO_MIXTO.toString();
    })));
    crearDialogPagoMixto('#dialog-PagoMixto_PRFS', "#tbListTiposPagosPM_PRFS", "#txtImporteEntregado_PRFS", "#mensajePM_PRFS");

    saltoSiguiente("#txtSuminitro_PRFS", "#btnBuscarRecibo_PRFS", "num");
    saltoSiguiente("#txtMotivoRegularizacion_PRFS", "#txtSuminitro_PRFS");
    saltoSiguiente("#txtImporteEntregado_PRFS", "#btnPagarRecibo_PRFS", "num", 2, function () {
        calcularVuelto_PRFS();
    });
    saltoSiguiente("#txtNumOperacionPos_PRFS", "#txtImporteEntregado_PRFS", 'num'); 
    saltoSiguiente("#txtCodCheque_PRFS", "#txtImporteEntregado_PRFS"); 
    saltoSiguiente("#txtCodTransferencia_PRFS", "#txtImporteEntregado_PRFS"); 

    $("#btnBuscarRecibo_PRFS").click(function () {
        buscarRecibosPendientesSuministro_PRFS();
    });
    $("#btnBuscarAvanzada_PRFS").click(function () {
        $("#btnBuscarAvanzada_PRFS").button('option', 'disabled', true);
        var comp = {
            input: '#txtSuminitro_PRFS',
            btn: '#btnBuscarRecibo_PRFS'
        };
        busquedaAvanzadaButton(comp);
        $("#btnBuscarAvanzada_PRFS").button('option', 'disabled', false);
    });
    $("#btnPagarRecibo_PRFS").click(function () {
        var compEnvRec_PRFS = [
            {
                id: "#txtIdTipoPago_PRFS",
                descripcion: "TIPO_DE_PAGO"
            }
        ];
        var compHtml = {
            idTxtTipoPago: "#txtIdTipoPago_PRFS",
            idTxtNumOperacion : "#txtNumOperacionPos_PRFS",
            idTxtCodCheque : "#txtCodCheque_PRFS",
            idTxtCodTransferencia : "#txtCodTransferencia_PRFS",
            idTxtImporteEntregado: "#txtImporteEntregado_PRFS",
            chkRegularizarPago: "#chkRegularizarPago_PRFS",
            idTxtDNIRecaudador: "#txtDniRecaudador_PRFS",
            idTxtMotivoRegularizacion: "#txtMotivoRegularizacion_PRFS"
        };
        addComponentesComplementariosAlPagar(compEnvRec_PRFS, compHtml, true);
        var msjeCompEnv = evaluarCamposVacios(compEnvRec_PRFS);
        if(isNotVacio(msjeCompEnv.trim())){
            setMensaje("#mensaje_PRFS", "CAMPOS FALTANTES: "+msjeCompEnv, MSG.FRACASO);
            return;
        }
        var data = $("#tbDetalle_PRFS").getGridParam('data');
        var numRecibosPagar = 0;
        for (var i in data) {
            if (data[i].chk_recibo === "SI") {
                numRecibosPagar++;
            }
        }
        var importePagarGeneral = Number($("#txtTotalPagar_PRFS").val()).toFixed(2);
        if (importePagarGeneral < 0) {
            setMensaje("#mensaje_PRFS", "IMPORTE A PAGAR NO DEBE SER MENOR A CERO", 3);
            return;
        }
        if (numRecibosPagar === 0) {
            gotoHead();
            setMensaje("#mensaje_PRFS", "NO HA SELECCIONADO RECIBOS A PAGAR", 3);
        } else {            
            if(($("#txtIdTipoPago_PRFS").val() === TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO || $("#txtIdTipoPago_PRFS").val()===TIPO_PAGO_RECIBO.PAGO_MIXTO) && Number($("#txtTotalPagar_PRFS").val().substring($("#txtTotalPagar_PRFS").val().length-1))!==0){
                setMensaje("#mensaje_PRFS", "PROBLEMA EN LOS RECIBOS CON EL REDONDEO.", 3);
            }else{
                $("#mensaje_PRFS").html("");
                var mensajeConfirmacion = "\u00BFDESEA PAGAR EL RECIBO(S) DE FACTURACION DE ";
                mensajeConfirmacion += "<span style='font-size:20pt;color:red;'>" + $("#lblNumSuministro_PRFS").val() + "</span> - ";
                mensajeConfirmacion += "<span style='font-size:18pt;color:blue;'>" + $("#lblNumCliente_PRFS").val() + "</span> - ";
                mensajeConfirmacion += " UBICADO EN " + "<span style='font-size:18pt;color:red;'>" + $("#lblNumDireccion_PRFS").val() + "</span>?";
                $("#dialog-ConfirmarReciboPagar_PRFS").html(mensajeConfirmacion);
                $("#dialog-ConfirmarReciboPagar_PRFS").dialog("open");
            }            
        }

    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmarReciboPagar_PRFS", function () {
        $('#dialog-ConfirmarReciboPagar_PRFS').parent().find('.ui-dialog-buttonset button:eq(0)').blur();
    }, function () {
        pagarReciboFacturacion_PRFS();
    },
            null, "", 700);
    $("#txtSuminitro_PRFS").focus();

    if (eval(isCajeroCerrado)) {
        setMensaje("#mensaje_PRFS", "YA SE EFECTU&Oacute; CIERRE DE CAJA", 3);
        $("#btnBuscarRecibo_PRFS").button("option", "disabled", true);
        $("#btnBuscarAvanzada_PRFS").button("option", "disabled", true);
        $("#txtSuminitro_PRFS").attr("disabled", true);
        $("#txtImporteEntregado_PRFS").attr("disabled", true);
    } else {
        if (isUsuarioEsRecaudador != "true") {
            setMensaje("#mensaje_PRFS", isUsuarioEsRecaudador, 3);
            $("#btnBuscarRecibo_PRFS").button("option", "disabled", true);
            $("#btnBuscarAvanzada_PRFS").button("option", "disabled", true);
            $("#txtSuminitro_PRFS").attr("disabled", true);
            $("#txtImporteEntregado_PRFS").attr("disabled", true);
        } else {
            if (isCajaDiaAnteriorCerrada != "true") {
                setMensaje("#mensaje_PRFS", isCajaDiaAnteriorCerrada, 3);
                $("#btnBuscarRecibo_PRFS").button("option", "disabled", true);
                $("#btnBuscarAvanzada_PRFS").button("option", "disabled", true);
                $("#txtSuminitro_PRFS").attr("disabled", true);
                $("#txtImporteEntregado_PRFS").attr("disabled", true);
            }
        }

    }
    buscaEscogeSuministro({
        input: '#txtSuminitro_PRFS',
        btn: '#btnBuscarRecibo_PRFS'
    });

    $("#chkPagarTodosRecibos_PRFS").click(function () {
        //marcarTodosRecibos_PRFS($(this).is(":checked"));
        marcarTodosRecibos2_PRFS($(this).is(":checked"));
    });
    $("#chkAplicarTodasRebajas_PRFS").click(function () {
        //marcarTodosDocumentosAplicar_PRFS($(this).is(":checked"));
        marcarTodosDocumentosAplicar2_PRFS($(this).is(":checked"));
    });
    $("#chkRegularizarPago_PRFS").click(function () {
        mostrarSeleccionRecaudador_PRFS($(this).is(":checked"));
    });
    $("#btnImprimirDuplicadoTicket_PRFS").click(function () {
        adcoui("#btnImprimirDuplicadoTicket_PRFS", false);
        var idCorrTicket_PRFS = $("#idCorrTicketParaDuplicado_PRFS").val();
        setMensaje("#mensaje_PRFS", "IMPRIMIENDO DUPLICADO DE TICKET N\xB0 " + idCorrTicket_PRFS, MSG.INFO);
        imprimirTicket_PRFS(idCorrTicket_PRFS, true);
        setMensaje("#mensaje_PRFS", "DUPLICADO DE TICKET N\xB0 " + idCorrTicket_PRFS, MSG.INFO2);
        adcoui("#btnImprimirDuplicadoTicket_PRFS", true);
    });
    $("#btnVerDetallesPM_PRFS").click(function(){
        $("#dialog-PagoMixto_PRFS").dialog("open");
    });
    $(".divComplementoTP_PRFS").hide();
}

function cargarTipoPagoReciboNormal_PRFS(valor) {
    if (valor) {
        cargaDataAutoComp(listaTipoPagoRecibo_PRFS, "#txtIdTipoPago_PRFS", "#txtDescTipoPago_PRFS", "#txtImporteEntregado_PRFS", function (id) {
            seleccionarTipoPago_PRFS(id);
        }, 1, null, function () {
            obtenerTipoPagoRecibo("#txtIdTipoPago_PRFS", "#txtDescTipoPago_PRFS", "#txtImporteEntregado_PRFS");
        });
    } else {
        cargaDataAutoComp(listaTipoPagoRecaudadorElect_PRFS, "#txtIdTipoPago_PRFS", "#txtDescTipoPago_PRFS", "#txtImporteEntregado_PRFS", function (id) {
            seleccionarTipoPago_PRFS(id);
        }, 1, null, function () {
            obtenerTipoPagoReciboRecaudorElectronico("#txtIdTipoPago_PRFS", "#txtDescTipoPago_PRFS", "#txtImporteEntregado_PRFS");
        });
    }
}

function crearDialogReapertura_PRFS() {
    crearDialog({
        div: "#dialog-EvaluacionReapertura_PRFS",
        escape: true,
        titulo: "SOLICITUD DE REAPERTURA",
        funcionOpen: null,
        ancho: 380,
        alto: 160,
        contenido: "<center><b>EL SUMINISTRO TIENE CONEXI&Oacute;N CORTADA Y PRESENTA S&Oacute;LO UN RECIBO PENDIENTE, </BR> &#191;DESEA SOLICITAR REAPERTURA?</BR></BR><label id='lblMensajeReapertura_PRFS'></label></b></center>",
        botones: [
            {
                text: "SI, PAGAR HOY",
                click: function () {
                    solicitarReaperturaPagoHoy_PRFS();
                }
            },
            {
                text: "SI, PROXIMO MES",
                click: function () {
                    solicitarReaperturaProxMes_PRFS();
                }
            }, {
                text: "NO, GRACIAS",
                click: function () {
                    noSolicitarReapertura_PRFS();
                }
            }
        ],
        funcionClose: function () {
            adBotonesDialogReapertura_PRFS(true);
        }
    });
}

function adBotonesDialogReapertura_PRFS(modo) {
    adButtonDialog({
        dialog: "#dialog-EvaluacionReapertura_PRFS",
        buttonText: "SI, PAGAR HOY",
        habilitado: modo
    });
    adButtonDialog({
        dialog: "#dialog-EvaluacionReapertura_PRFS",
        buttonText: "SI, PROXIMO MES",
        habilitado: modo
    });
    adButtonDialog({
        dialog: "#dialog-EvaluacionReapertura_PRFS",
        buttonText: "NO, GRACIAS",
        habilitado: modo
    });
}

function solicitarServicioReapertura_PRFS(sol) {
    var exito = false;
    ajaxGeneral(sol.URL, sol.dataPost, function () {
        setMensaje(sol.idLblMsg, "REGISTRANDO SOLICITUD...", MSG.INFO);
        adBotonesDialogReapertura_PRFS(false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            setMensaje("#mensaje_PRFS", mensaje, MSG.INFO2);
            imprimeReciboColateral_PRFS(JSON.parse(data));
            exito = true;
        }, function (mensaje) {
            setMensaje(sol.idLblMsg, mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje(sol.idLblMsg, mensaje, MSG.FRACASO);
        });
    }, function (a, b, error) {
        setMensaje(sol.idLblMsg, mensaje, MSG.EXCEPTION);
    }, function () {
        if (exito !== true) {
            adBotonesDialogReapertura_PRFS(true);
        } else {
            $("#dialog-EvaluacionReapertura_PRFS").dialog("close");
            if (sol.funcionExito !== undefined && sol.funcionExito !== null) {
                sol.funcionExito();
            }
        }
    });
}

function solicitarReaperturaProxMes_PRFS() {
    var solicitud = {
        numInscripcion: $("#lblNumSuministro_PRFS").val(),
        idLblMsg: "#lblMensajeReapertura_PRFS",
        dataPost: {
            numInscripcion: $("#lblNumSuministro_PRFS").val(),
            esCorteDrastico: $("#txtHEsCorteDrastico_PRFS").val() === 'true'
        },
        URL: "solicitudReaperturaProxMes.htm"
    };
    solicitarServicioReapertura_PRFS(solicitud);
}

function solicitarReaperturaPagoHoy_PRFS() {
    var solicitud = {
        numInscripcion: $("#lblNumSuministro_PRFS").val(),
        idLblMsg: "#lblMensajeReapertura_PRFS",
        dataPost: {
            numInscripcion: $("#lblNumSuministro_PRFS").val(),
            esCorteDrastico: $("#txtHEsCorteDrastico_PRFS").val() === 'true'
        },
        URL: "solicitudReaperturaSimple.htm"
    };
    solicitarServicioReapertura_PRFS(solicitud);
}

function noSolicitarReapertura_PRFS() {
    $("#dialog-EvaluacionReapertura_PRFS").dialog("close");
}

function imprimeReciboColateral_PRFS(data) {
    if (data.generaRecibo === true) {
        $.download('GenerarRep_Mac_Recibo_Solitud.htm', 'filename=reporte&format=pdf&nro_solicitud=' + data.numSolicitud, "", "", "", "", "");
        return;
    }
}

function creaTabla_PRFS() {
    var lastSel;
    jQuery("#tbDetalle_PRFS").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowNum: 10,
        rowList: [10],
        colNames: ['ID', 'TIPO', 'N\u00B0 Recibo', 'Periodo', 'Vencimiento', 'Monto', '\xBFCancelar?'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                key: true,
                hidden: true,
                width: 1,
                align: 'center'
            }, {
                name: 'tipoDocumentoSustento',
                index: 'tipoDocumentoSustento',
                key: true,
                width: 30,
                align: 'center'
            },
            {
                name: 'codigoRecibo',
                index: 'codigoRecibo',
                width: 100,
                align: "center",
                sortable: false
            },
            {
                name: 'periodoFacturacion',
                index: 'periodoFacturacion',
                width: 50,
                align: "center",
                sortable: false
            },
            {
                name: 'fechaVencimiento',
                index: 'fechaVencimiento',
                width: 70,
                align: "center",
                sortable: false
            },
            {
                name: 'montoTotal',
                index: 'montoTotal',
                width: 60,
                align: "right",
                sortable: false
            },
            {
                name: 'chk_recibo',
                index: 'chk_recibo',
                width: 65,
                align: 'center',
                editable: true,
                edittype: "checkbox",
                editoptions: {
                    value: "SI:NO",
                    dataEvents: [dataEventsChkJqgrid("#tbDetalle_PRFS", {
                            'id': '0',
                            'codigoRecibo': '',
                            'fechaVencimiento': '',
                            'montoTotal': '0.00',
                            'chk_recibo': ''
                        }, function (e) {
                            if (!$(e.target).is(':checked')) {
                                mdchChkPagarTodosRecibos_PRFS(false);
                            } else {
                                if (esUltimoRecibo_PRFS())
                                    mdchChkPagarTodosRecibos_PRFS(true);
                            }
                            actualizarImporteTotalPagar_PRFS();
                        })]
                },
                search: false
            }
        ],
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                $("#tbDetalle_PRFS").saveRow(lastSel, true, 'clientArray');
                lastSel = id;
            }
            var recibo = $("#tbDetalle_PRFS").getRowData(id);
            if (recibo.chk_recibo == 'NO') {
                if(flagPagarCualquierRecibo == true)
                    $("#tbDetalle_PRFS").editRow(id, true);
                else{
                    if (verificarSeleccionarRecibo(recibo, '1')) {//1: Seleccionar
                    $("#tbDetalle_PRFS").editRow(id, true);
                    } else {
                        $("#dialog-ConfirmarSeleccionReciboPagar_PRFS").dialog("open");
                    }
                }
            } else if (recibo.chk_recibo == 'SI') {
                if(flagPagarCualquierRecibo == true)
                    $("#tbDetalle_PRFS").editRow(id, true);
                else{
                    if (verificarSeleccionarRecibo(recibo, '0')) {//0: Deseleccionar
                    $("#tbDetalle_PRFS").editRow(id, true);
                    } else {
                        $("#dialog-ConfirmarDeseleccionReciboPagar_PRFS").dialog("open");
                    }
                }
            }            
        },
        viewrecords: true,
        pager: '#ptbDetalle_PRFS',
        loadtext: 'cargando',
        emptyrecords: 'No hay resultados',
        caption: "DOCUMENTOS PENDIENTES DE PAGO"
    });
}
function creaTablaAplicar_PRFS() {
    var lastSel;
    jQuery("#tbDetalleAplicar_PRFS").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowNum: 10,
        rowList: [10],
        colNames: ['ID', 'TIPO', 'N\u00B0 Recibo','Periodo', 'Monto', '\xBFAplicar?'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                key: true,
                hidden: true,
                width: 1,
                align: 'center'
            }, {
                name: 'tipoDocumentoSustento',
                index: 'tipoDocumentoSustento',
                key: true,
                width: 30,
                align: 'center'
            },
            {
                name: 'codigoRecibo',
                index: 'codigoRecibo',
                width: 100,
                align: "center",
                sortable: false
            },
            {
                name: 'periodoFacturacion',
                index: 'periodoFacturacion',
                width: 50,
                align: "center",
                sortable: false
            },
            {
                name: 'montoTotal',
                index: 'montoTotal',
                width: 60,
                align: "right",
                sortable: false
            },
            {
                name: 'chk_recibo',
                index: 'chk_recibo',
                width: 55,
                align: 'center',
                editable: true,
                edittype: "checkbox",
                editoptions: {
                    value: "SI:NO",
                    dataEvents: [dataEventsChkJqgrid("#tbDetalleAplicar_PRFS", {
                            'id': '0',
                            'codigoRecibo': '',
                            'fechaVencimiento': '',
                            'montoTotal': '0.00',
                            'chk_recibo': ''
                        }, function (e) {
                            if (!$(e.target).is(':checked')) {
                                mdchChkAplicarTodasRebajas_PRFS(false);
                            } else {
                                if (esUltimoRebaja_PRFS())
                                    mdchChkAplicarTodasRebajas_PRFS(true);
                            }
                            actualizarImporteTotalPagar_PRFS();
                        })]
                },
                search: false
            }
        ],
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                $("#tbDetalleAplicar_PRFS").saveRow(lastSel, true, 'clientArray');
                lastSel = id;
            }
            var recibo = $("#tbDetalleAplicar_PRFS").getRowData(id);
            if (recibo.chk_recibo == 'NO') {
//                if (verificarSeleccionarRecibo(recibo, '1')) {//1: Seleccionar
                $("#tbDetalleAplicar_PRFS").editRow(id, true);
//                } else {
                //$("#dialog-ConfirmarSeleccionReciboPagar_PRFS").dialog("open");
//                }
            } else if (recibo.chk_recibo == 'SI') {
//                if (verificarSeleccionarRecibo(recibo, '0')) {//0: Deseleccionar
                $("#tbDetalleAplicar_PRFS").editRow(id, true);
//                } else {
                //$("#dialog-ConfirmarDeseleccionReciboPagar_PRFS").dialog("open");
//                }
            }
        },
        viewrecords: true,
        pager: '#ptbDetalleAplicar_PRFS',
        loadtext: 'cargando',
        emptyrecords: 'No hay resultados',
        caption: "DOCUMENTOS DE APLICACI\xD3N"
    });
}
function buscarRecibosPendientesSuministro_PRFS() {
    $("#lblNumCliente_PRFS").val("");
    $("#lblNumSuministro_PRFS").val("");
    $("#lblNumDireccion_PRFS").val("");
    $("#lblcodCatastral_PRF").val("");
    $("#lblCategoriasSuministro_PRF").val("");
    $("#lblSituacionConeAguaSuministro_PRF").val("");
    $("#lblSituacionConeDesagueSuministro_PRF").val("");
    $("#txtImporteEntregado_PRFS").val("");
    $("#lblMontoRedondeo_PRFS").html("");
    $("#txtMontoRedondeo_PRFS").val("");
    $("#lblVueltoCalculado_PRFS").html("");
    $("#tbDetalle_PRFS").clearGridData();
    $("#tbDetalleAplicar_PRFS").clearGridData();
    var esRegularizacion = valch($("#chkRegularizarPago_PRFS"));
    var numSuministro = $("#txtSuminitro_PRFS").val();
    var camposObligatorios = [];
    camposObligatorios.push({
        id: "#txtSuminitro_PRFS",
        descripcion: "SUMINISTRO"
    });
    var mensaje = evaluarCamposVacios(camposObligatorios);
    if ($.trim(mensaje).length != 0) {
        $("#mensaje_PRFS").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        $("#txtSuminitro_PRFS").focusSelAll();
        return;
    }

    ajaxGeneral("buscarRecibosFacturacionPendientesSuministro.htm", {
        numSuministro: numSuministro
    },
    function () {
        $("#btnBuscarRecibo_PRFS").blur();
        $("#btnBuscarRecibo_PRFS").button("option", "disabled", true);
        $("#btnBuscarAvanzada_PRFS").button('option', 'disabled', true);
        adco("#txtImporteEntregado_PRFS", false);
        adco("#chkPagarTodosRecibos_PRFS", false);
        mdch("#chkPagarTodosRecibos_PRFS", false);
        adco("#chkAplicarTodasRebajas_PRFS", false);
        mdch("#chkAplicarTodasRebajas_PRFS", false);
        adcoui("#btnBuscarRecibo_PRFS", false);
        adcoui("#btnPagarRecibo_PRFS", false);
        if (!esRegularizacion) {
            $("#txtIdTipoPago_PRFS").val("");
            $("#txtDescTipoPago_PRFS").val("");
        }
        $("#txtTotalPagar_PRFS").val("");
        $("#txtIdTipoPago_PRFS").attr("disabled", true);
        $("#mensaje_PRFS").html('<span class="lbinfo">BUSCANDO RECIBO...</span>');
        $("#idCorrTicketParaDuplicado_PRFS").val("");
        $("#btnImprimirDuplicadoTicket_PRFS").hide();
        $(".divComplementoTP_PRFS").hide();
        limpiarComponentesPagoMixto("#tbListTiposPagosPM_PRFS", "#mensajePM_PRFS");
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {                                        
                    var datare = JSON.parse(data);
                    var dataHeader = datare.suministroHeader;
                    var listaDocumentosNegocioPendientes = new Array();
                    var listaDocumentosNegocioAplicables = new Array();                                       
                    flagPagarCualquierRecibo = datare.flagPagarCualquierRecibo;
                    idCorrSuministroAutorizacionPagoEspecial = datare.idCorrSuministroAutorizacionPagoEspecial;
                    setMensaje("#mensaje_PRFS", mensaje, 2);
                    llenarDatosHeader_PRFS(dataHeader);

                    $("#btnBuscarRecibo_PRFS").button("option", "disabled", false);
                    $("#txtIdTipoPago_PRFS").attr("disabled", false);
                    for (var i in datare.listaDocumentosNegocioPendientes) {
                        if (parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 1
                                || parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 4
                                || (parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 6 && Number(datare.listaDocumentosNegocioPendientes[i].monto) > 0)
                                ) {
                            datare.listaDocumentosNegocioPendientes[i].id = datare.listaDocumentosNegocioPendientes[i].idCorr;
                            datare.listaDocumentosNegocioPendientes[i].tipoDocumentoPagar = datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento;
                            datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento = IdTipoDocumentoSustento[datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento];
                            datare.listaDocumentosNegocioPendientes[i].codigoRecibo = datare.listaDocumentosNegocioPendientes[i].serie + "-" + datare.listaDocumentosNegocioPendientes[i].numero + "-" + datare.listaDocumentosNegocioPendientes[i].verificacion;
                            datare.listaDocumentosNegocioPendientes[i].periodoFacturacion = datare.listaDocumentosNegocioPendientes[i].mes + "/" + datare.listaDocumentosNegocioPendientes[i].anio;
                            datare.listaDocumentosNegocioPendientes[i].chk_recibo = 'NO';
                            datare.listaDocumentosNegocioPendientes[i].montoTotal = Number(datare.listaDocumentosNegocioPendientes[i].monto).toFixed(2);
                            listaDocumentosNegocioPendientes.push(datare.listaDocumentosNegocioPendientes[i]);
                        } else if (
                                parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 3
                                || (parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 6 && Number(datare.listaDocumentosNegocioPendientes[i].monto) < 0)
                                ) {
                            datare.listaDocumentosNegocioPendientes[i].id = datare.listaDocumentosNegocioPendientes[i].idCorr;
                            datare.listaDocumentosNegocioPendientes[i].tipoDocumentoPagar = datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento;
                            datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento = IdTipoDocumentoSustento[datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento];
                            datare.listaDocumentosNegocioPendientes[i].codigoRecibo = datare.listaDocumentosNegocioPendientes[i].serie + "-" + datare.listaDocumentosNegocioPendientes[i].numero + "-" + datare.listaDocumentosNegocioPendientes[i].verificacion;
                            datare.listaDocumentosNegocioPendientes[i].periodoFacturacion = datare.listaDocumentosNegocioPendientes[i].mes + "/" + datare.listaDocumentosNegocioPendientes[i].anio;
                            datare.listaDocumentosNegocioPendientes[i].chk_recibo = 'NO';
                            datare.listaDocumentosNegocioPendientes[i].montoTotal = Number(datare.listaDocumentosNegocioPendientes[i].monto).toFixed(2);
                            listaDocumentosNegocioAplicables.push(datare.listaDocumentosNegocioPendientes[i]);
                        }
                    }
                    $("#tbDetalle_PRFS").jqGrid('setGridParam', {
                        data: listaDocumentosNegocioPendientes
                    });
                    $("#tbDetalleAplicar_PRFS").jqGrid('setGridParam', {
                        data: listaDocumentosNegocioAplicables
                    });
                    $("#tbDetalle_PRFS").trigger('reloadGrid');
                    $("#tbDetalleAplicar_PRFS").trigger('reloadGrid');
                    adcoui("#btnPagarRecibo_PRFS", true);
                    adco("#txtImporteEntregado_PRFS", true);
                    radco("#txtImporteEntregado_PRFS", false);
                    adco("#chkPagarTodosRecibos_PRFS", true);
                    adco("#chkAplicarTodasRebajas_PRFS", true);
      
                    if (esRegularizacion) {
                        var recaudadorElectronico = $("#txtDniRecaudador_PRFS").val();
                        if (recaudadorElectronico !== '') {
                            $("#txtIdTipoPago_PRFS").attr("disabled", recaudadorElectronico !== '00000018');
                            seleccionarTipoPago_PRFS(recaudadorElectronico);
                        }
                    } else {
                        $("#txtIdTipoPago_PRFS").attr("disabled", false);
                        asignarValorAC("#txtIdTipoPago_PRFS", "#txtDescTipoPago_PRFS", ultTipoPagoSel, seleccionarTipoPago_PRFS(ultTipoPagoSel));
                    }
                    var montoTotal = 0.00;
                    if(ultTipoPagoSel!==null && ultTipoPagoSel !==undefined && ultTipoPagoSel === TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO)$("#txtIdTipoPago_PRFS").focus();
                    $("#chkPagarTodosRecibos_PRFS").attr('checked', 'true');
                    $("#chkAplicarTodasRebajas_PRFS").attr('checked', 'true');                    
                    marcarTodosRecibos2_PRFS($("#chkPagarTodosRecibos_PRFS").is(":checked"));
                    marcarTodosDocumentosAplicar2_PRFS($("#chkAplicarTodasRebajas_PRFS").is(":checked"));
                    //aplicarTodasRebajas_PRFS($("#chkPagarTodosRecibos_PRFS").is(":checked"));

                }, function (mensaje) {
            $("#mensaje_PRFS").html(mensaje);
            $("#txtSuminitro_PRFS").focus();
        }, function (mensaje) {
            $("#mensaje_PRFS").html(mensaje);
            $("#txtSuminitro_PRFS").focus();
        });
    }, function () {
    }, function () {
        $("#btnBuscarRecibo_PRFS").button("option", "disabled", false);
        $("#btnBuscarAvanzada_PRFS").button('option', 'disabled', false);
    });
}
function llenarDatosHeader_PRFS(dataHeader) {
    $("#lblNumSuministro_PRFS").val(dataHeader.numInscripcion);
    $("#lblNumCliente_PRFS").val(dataHeader.nombreCliente);
    $("#lblNumDireccion_PRFS").val(dataHeader.direccionPredio);
    $("#lblcodCatastral_PRF").val(dataHeader.codCatastral);
    $("#lblCategoriasSuministro_PRF").val(dataHeader.cadenaCategoriasAbreviatVigente);
    $("#lblSituacionConeAguaSuministro_PRF").val(dataHeader.situacionConeAgua);
    $("#lblSituacionConeDesagueSuministro_PRF").val(dataHeader.situacionConeDesague);
}
function pagarReciboFacturacion_PRFS() {
    $("#mensaje_PRFS").html('<span class="lbinfo">PAGANDO RECIBO...</span>');
    $("#btnBuscarRecibo_PRFS").blur();
    var recibosSelecc = [];
    var data = $("#tbDetalle_PRFS").getGridParam('data');
    var dataAplicables = $("#tbDetalleAplicar_PRFS").getGridParam('data');
    for (var i in data) {
        if (data[i].chk_recibo == "SI") {
            recibosSelecc.push({
                idCorr: data[i].id,
                tipoDoc: data[i].tipoDocumentoPagar
            });
        }
    }
    for (var i in dataAplicables) {
        if (dataAplicables[i].chk_recibo == "SI") {
            recibosSelecc.push({
                idCorr: dataAplicables[i].id,
                tipoDoc: dataAplicables[i].tipoDocumentoPagar
            });
        }
    }
    var recibos = JSON.stringify(recibosSelecc);
    var compHtml = {
        idTxtTipoPago : "#txtIdTipoPago_PRFS",
        idTxtTotalPagar : "#txtTotalPagar_PRFS",
        idTxtMontoRedondeo : "#txtMontoRedondeo_PRFS",
        idTxtMontoEntregado : "#txtImporteEntregado_PRFS",
        idLblMontoVuelto : "#lblVueltoCalculado_PRFS",
        idTxtNumOperacion : "#txtNumOperacionPos_PRFS",
        idTxtCodCheque : "#txtCodCheque_PRFS",
        idTxtCodTransferencia : "#txtCodTransferencia_PRFS",
        idTablaPagoMixto: "#tbListTiposPagosPM_PRFS",
        idChkRegularizarPago: "#chkRegularizarPago_PRFS",
        idTxtDniRecaudador: "#txtDniRecaudador_PRFS",
        idTxtMotivoRegularizacion: "#txtMotivoRegularizacion_PRFS",
        cantidadDocumentosPago: recibosSelecc.length
    };
    var datosPago = getDatosComponentesComplementariosAlPagar(compHtml);  
    
    ajaxGeneral("pagarRecibosFacturacionSuministro.htm", {
        recibos: recibos,
        datosPago: JSON.stringify(datosPago),
        idCorrSuministroAutorizacionPagoEspecial: idCorrSuministroAutorizacionPagoEspecial
    }, function () {
        adcoui("#btnBuscarRecibo_PRFS", false);
        adcoui("#btnPagarRecibo_PRFS", false);
        $("#idCorrTicketParaDuplicado_PRFS").val("");
        $("#btnImprimirDuplicadoTicket_PRFS").hide();
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, datar) {
                    var data = JSON.parse(datar);
                    $("#mensaje_PRFS").html(mensaje);
                    adco("#txtImporteEntregado_PRFS", false);
                    $(".cl_recibo_PRFS").val("");
                    $("#idCorrTicketParaDuplicado_PRFS").val(data.idCorrTicket);
                    imprimirTicket_PRFS(data.idCorrTicket, false);
                    evaluarSolicitaReapertura_PRFS(data);
                    $("#txtSuminitro_PRFS").focus();
                    $("#btnImprimirDuplicadoTicket_PRFS").show();
                    if (flagPendienteMarcacionMARD_Rec) {
                        $("#btnContinuarMARD_Rec").click();
                    }
                }, function (mensaje) {
            adcoui("#btnPagarRecibo_PRFS", true);
            $("#mensaje_PRFS").html(mensaje);
        }, function (mensaje) {
            adcoui("#btnPagarRecibo_PRFS", true);
            $("#mensaje_PRFS").html(mensaje);
        });
    }, function () {
    }, function () {
        adcoui("#btnBuscarRecibo_PRFS", true);
        $("#txtSuminitro_PRFS").focusSelAll();
        ultTipoPagoSel = $("#txtIdTipoPago_PRFS").val().trim();
    });
}

function evaluarSolicitaReapertura_PRFS(data) {
    if (data.puedeSolicitarReapertura === true) {
        $("#txtHEsCorteDrastico_PRFS").val(data.esCorteDrastico);
        $("#dialog-EvaluacionReapertura_PRFS").dialog("open");
    }
}

function actualizarImporteTotalPagar_PRFS() {
    var montoTotal = 0.00;
    var listaRecibos = $("#tbDetalle_PRFS").getGridParam('data');
    var listaAplicables = $("#tbDetalleAplicar_PRFS").getGridParam('data');
    var cantSel = 0;

    for (var i in listaRecibos) {
        if (listaRecibos[i].chk_recibo == "SI") {
            //console.log(" Number(montoTotal) + Number(listaRecibos[i].montoTotal):" + Number(montoTotal) + " / " + Number(listaRecibos[i].montoTotal));
            montoTotal = Number((Number(montoTotal) + Number(listaRecibos[i].montoTotal)).toFixed(2));            
            cantSel++;
        }
    }
    for (var i in listaAplicables) {
        if (listaAplicables[i].chk_recibo == "SI") {            
            montoTotal = Number((Number(montoTotal) + Number(listaAplicables[i].montoTotal)).toFixed(2));            
            cantSel++;
        }
    }    
//    console.log("tipo_pago: " + $("#txtIdTipoPago_PRFS").val());
    if($("#txtIdTipoPago_PRFS").val() === TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO || $("#txtIdTipoPago_PRFS").val()===TIPO_PAGO_RECIBO.PAGO_MIXTO){
        $("#txtTotalPagar_PRFS").val(redondeaMonto(montoTotal));
        $("#lblMontoRedondeo_PRFS").html("(" + obtenerRedondeo(montoTotal) + ")");
        $("#txtMontoRedondeo_PRFS").val(obtenerRedondeo(montoTotal));        
    }else{
        $("#txtTotalPagar_PRFS").val(montoTotal.toFixed(2));
        $("#lblMontoRedondeo_PRFS").html("(0.00)");
        $("#txtMontoRedondeo_PRFS").val(0);        
    }            
    calcularVuelto_PRFS();
    
}

function imprimirTicket_PRFS(idCorrTicket, duplicado) {
    imprimirTicket(idCorrTicket, duplicado);
}
/*  METODO REEMPLAZADO POR marcarTodosRecibos2_PRFS
function marcarTodosRecibos_PRFS(flag) {
    var montoTotal = 0.00;
    var montoAplicar = getMontoTotalAplicar_PRFS();
    var lista = $("#tbDetalle_PRFS").getGridParam('data');
    if (flag) {
        for (var i in lista) {
            lista[i].chk_recibo = 'SI';
            montoTotal = parseFloat(montoTotal) + parseFloat(lista[i].montoTotal);
        }
        $("#ptbDetalle_PRFS #last").click();
    } else {
        for (var j in lista) {
            lista[j].chk_recibo = 'NO';
        }
        $("#ptbDetalle_PRFS #first").click();
    }
    $("#tbDetalle_PRFS").trigger('reloadGrid');    
    $("#txtTotalPagar_PRFS").val(Number(montoTotal - montoAplicar).toFixed(2));
    calcularVuelto_PRFS();
}*/
function marcarTodosRecibos2_PRFS(flag){  //Mejora de funcion marcarTodosRecibos_PRFS, se usa actualizarImporteTotalPagar_PRFS como unica funcion de calculo de montos
    var lista = $("#tbDetalle_PRFS").getGridParam('data');
    if (flag) {
        for (var i in lista) lista[i].chk_recibo = 'SI';                    
        $("#ptbDetalle_PRFS #last").click();
    } else {
        for (var j in lista) lista[j].chk_recibo = 'NO';       
        $("#ptbDetalle_PRFS #first").click();
    }
    $("#tbDetalle_PRFS").trigger('reloadGrid');
    actualizarImporteTotalPagar_PRFS();
}
/* METODO REEMPLAZADO POR marcarTodosDocumentosAplicar2_PRFS
function marcarTodosDocumentosAplicar_PRFS(flag) {
    var montoTotal = 0.00;
    var montoRecibos = getMontoTotalRecibos_PRFS();
    var lista = $("#tbDetalleAplicar_PRFS").getGridParam('data');
    if (flag) {
        for (var i in lista) {
            lista[i].chk_recibo = 'SI';
            montoTotal = parseFloat(montoTotal) + parseFloat(lista[i].montoTotal);
        }
    } else {
        for (var j in lista) {
            lista[j].chk_recibo = 'NO';
        }
    }
    $("#tbDetalleAplicar_PRFS").trigger('reloadGrid');    
    $("#txtTotalPagar_PRFS").val(Number(montoRecibos + montoTotal).toFixed(2));
    calcularVuelto_PRFS();
}*/
function marcarTodosDocumentosAplicar2_PRFS(flag) {  //Mejora de funcion marcarTodosDocumentosAplicar_PRFS, se usa actualizarImporteTotalPagar_PRFS como unica funcion de calculo de montos  
    var lista = $("#tbDetalleAplicar_PRFS").getGridParam('data');
    if (flag) {
        for (var i in lista) lista[i].chk_recibo = 'SI';
    } else {
        for (var j in lista) lista[j].chk_recibo = 'NO';        
    }    
    $("#tbDetalleAplicar_PRFS").trigger('reloadGrid');
    actualizarImporteTotalPagar_PRFS();
}

function verificarSeleccionarRecibo(recibo, opcion) {
    var listaRecibos = $("#tbDetalle_PRFS").getGridParam('data');
    var mesRecibo = Number(recibo.periodoFacturacion.split("/")[0]);
    var anioRecibo = Number(recibo.periodoFacturacion.split("/")[1]);
    var mesReciboAux, anioReciboAux, flagPagoAux;
    $("#txtMesReciboSeleccionado_PRFS").val(mesRecibo);
    $("#txtAnioReciboSeleccionado_PRFS").val(anioRecibo);
    if (opcion == '1') {
        for (var i in listaRecibos) {
            mesReciboAux = Number(listaRecibos[i].periodoFacturacion.split("/")[0]);
            anioReciboAux = Number(listaRecibos[i].periodoFacturacion.split("/")[1]);
            flagPagoAux = listaRecibos[i].chk_recibo;
            if (anioRecibo > anioReciboAux) {
                if (flagPagoAux == "NO") {
                    return false;
                }
            } else if (anioRecibo == anioReciboAux) {
                if (mesRecibo > mesReciboAux) {
                    if (flagPagoAux == "NO") {
                        return false;
                    }
                }
            }
        }
    } else if (opcion == '0') {
        for (var j in listaRecibos) {
            mesReciboAux = Number(listaRecibos[j].periodoFacturacion.split("/")[0]);
            anioReciboAux = Number(listaRecibos[j].periodoFacturacion.split("/")[1]);
            flagPagoAux = listaRecibos[j].chk_recibo;
            if (anioRecibo < anioReciboAux) {
                if (flagPagoAux == 'SI') {
                    return false;
                }
            } else if (anioRecibo == anioReciboAux) {
                if (mesRecibo < mesReciboAux) {
                    if (flagPagoAux == 'SI') {
                        return false;
                    }
                }
            }
        }
    }
    return true;
}

function seleccionarRecibos_PRFS(flag) {
    var mesRecibo = Number($("#txtMesReciboSeleccionado_PRFS").val());
    var anioRecibo = Number($("#txtAnioReciboSeleccionado_PRFS").val());
    var listaRecibos = $("#tbDetalle_PRFS").getGridParam('data');
    var mesReciboAux, anioReciboAux, montoTotal, flagPagoAux;
    if (flag) {
        montoTotal = 0.00;
        for (var i in listaRecibos) {
            mesReciboAux = Number(listaRecibos[i].periodoFacturacion.split("/")[0]);
            anioReciboAux = Number(listaRecibos[i].periodoFacturacion.split("/")[1]);
            if (anioRecibo > anioReciboAux) {
                listaRecibos[i].chk_recibo = 'SI';
                montoTotal = parseFloat(montoTotal) + parseFloat(listaRecibos[i].montoTotal);
            } else if (anioRecibo == anioReciboAux) {
                if (mesRecibo >= mesReciboAux) {
                    listaRecibos[i].chk_recibo = 'SI';
                    montoTotal = parseFloat(montoTotal) + parseFloat(listaRecibos[i].montoTotal);
                }
            }
        }
        if (esUltimoRecibo_PRFS())
            mdchChkPagarTodosRecibos_PRFS(true);
    } else {
        montoTotal = parseFloat($("#txtTotalPagar_PRFS").val());
        for (var j in listaRecibos) {
            mesReciboAux = Number(listaRecibos[j].periodoFacturacion.split("/")[0]);
            anioReciboAux = Number(listaRecibos[j].periodoFacturacion.split("/")[1]);
            flagPagoAux = listaRecibos[j].chk_recibo;
            if (anioRecibo < anioReciboAux) {
                if (flagPagoAux == 'SI') {
                    listaRecibos[j].chk_recibo = 'NO';
                    montoTotal = parseFloat(montoTotal) - parseFloat(listaRecibos[j].montoTotal);
                }
            } else if (anioRecibo == anioReciboAux) {
                if (mesRecibo <= mesReciboAux) {
                    if (flagPagoAux == 'SI') {
                        listaRecibos[j].chk_recibo = 'NO';
                        montoTotal = parseFloat(montoTotal) - parseFloat(listaRecibos[j].montoTotal);
                    }
                }
            }
        }
        mdchChkPagarTodosRecibos_PRFS(false);
    }
    $("#tbDetalle_PRFS").trigger('reloadGrid');
    $("#txtTotalPagar_PRFS").val(Number(montoTotal).toFixed(2));
    calcularVuelto_PRFS();
}

/*Deseleccionar el chechk PAGAR TODOS RECIBOS*/
function mdchChkPagarTodosRecibos_PRFS(op) {
    mdch("#chkPagarTodosRecibos_PRFS", op);
}

function mdchChkAplicarTodasRebajas_PRFS(op) {
    mdch("#chkAplicarTodasRebajas_PRFS", op);
}

function esUltimoRecibo_PRFS() {
    var listaRecibos = $("#tbDetalle_PRFS").getGridParam('data');
    var cantSeleccionados = 0;
    for (var i in listaRecibos) {
        if (listaRecibos[i].chk_recibo === 'SI')
            cantSeleccionados++;
    }
    return cantSeleccionados === listaRecibos.length;
}

function esUltimoRebaja_PRFS() {
    var listaRebajas = $("#tbDetalleAplicar_PRFS").getGridParam('data');
    var cantSeleccionados = 0;
    for (var i in listaRebajas) {
        if (listaRebajas[i].chk_recibo === 'SI')
            cantSeleccionados++;
    }
    return cantSeleccionados === listaRebajas.length;
}

function getMontoTotalAplicar_PRFS() {
    var lDocAplicar = $("#tbDetalleAplicar_PRFS").getGridParam('data');
    var tAplicar = 0.00;
    for (var i in lDocAplicar) {
        if (lDocAplicar[i].chk_recibo === 'SI') {
            tAplicar = parseFloat(tAplicar) - parseFloat(lDocAplicar[i].montoTotal);
        }
    }
    return tAplicar;
}

function getMontoTotalRecibos_PRFS() {
    var lRecibos = $("#tbDetalle_PRFS").getGridParam('data');
    var tRecibos = 0.00;
    for (var i in lRecibos) {
        if (lRecibos[i].chk_recibo === 'SI') {
            tRecibos = parseFloat(tRecibos) + parseFloat(lRecibos[i].montoTotal);
        }
    }
    return tRecibos;
}

function calcularVuelto_PRFS(){
    $("#lblVueltoCalculado_PRFS").html("");
    if (trim($("#txtImporteEntregado_PRFS").val()).length !== 0)
    {
        var vuelto = $("#txtImporteEntregado_PRFS").val() - $("#txtTotalPagar_PRFS").val();        
        if (vuelto >= 0) {
            $("#lblVueltoCalculado_PRFS").html(redondea(vuelto, 2));
            $("#btnPagarRecibo_PRFS").button('option', 'disabled', false);
            setMensaje("#mensaje_PRFS", "REVISE VUELTO", 2);
        }else {
            setMensaje("#mensaje_PRFS", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", 3);
            $("#btnPagarRecibo_PRFS").button('option', 'disabled', true);
            $("#txtImporteEntregado_PRFS").focus();
        }
    }else {
        $("#btnPagarRecibo_PRFS").button('option', 'disabled', false);
        setMensaje("#mensaje_PRFS",  "PROCEDA A REALIZAR EL PAGO. " +  (flagPagarCualquierRecibo ? "SUMINISTRO TIENE AUTORIZACI\xD3N PARA PAGO ESPECIAL.":""), 2);
    }
}

function seleccionarTipoPago_PRFS(id){
    var compHtml = {
        clDivComplemento : ".divComplementoTP_PRFS",
        idTdComplemento : "#tdComplementarios_PRFS",
        idDivComplTarjeta : "#divComplemTarjeta_PRFS",
        idDivComplCheque : "#divComplemCheque_PRFS",
        idDivComplTransferencia : "#divComplemTransferencia_PRFS",
        idDivComplPagoMixto : "#divComplemPagoMixto_PRFS",
        idTxtNumOperacion : "#txtNumOperacionPos_PRFS",
        idTxtCodCheque : "#txtCodCheque_PRFS",
        idTxtCodTransferencia : "#txtCodTransferencia_PRFS",
        idDivDialogPagoMixto : "#dialog-PagoMixto_PRFS",
        idTxtImporteEntregado : "#txtImporteEntregado_PRFS"
    };
   mostrarComplementariosAlPagar(id, compHtml);
   actualizarImporteTotalPagar_PRFS();
}

function mostrarSeleccionRecaudador_PRFS(flag) {
    seleccionarTipoPago_PRFS('1');
    asignarValorAC("#txtDniRecaudador_PRFS", "#txtNombresRecaudador_PRFS", '');
    asignarValorAC("#txtIdTipoPago_PRFS", "#txtDescTipoPago_PRFS", '');
    $("#txtMotivoRegularizacion_PRFS").val('');
    if (flag) {
        cargarTipoPagoReciboNormal_PRFS(false);
        $(".divSeleccionRecElect_PRFS").fadeIn();
        $("#txtDniRecaudador_PRFS").focus();
    } else {
        cargarTipoPagoReciboNormal_PRFS(true);
        $(".divSeleccionRecElect_PRFS").fadeOut();
        $("#txtSuminitro_PRFS").focus();
    }
}