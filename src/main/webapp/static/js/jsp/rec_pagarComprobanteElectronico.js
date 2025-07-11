function iniciarPagoComprobanteElectronico(){
    crearComponentesPCE_Rec();
    asignarEventosPCE_Rec();
}

function crearComponentesPCE_Rec(){
    $("#btnBuscarPCE_Rec").button();
    estilizaBoton("#btnBuscarPCE_Rec", BTN.BUSCAR);
    $("#btnPagarComprobantePCE_Rec").button();
    estilizaBoton("#btnPagarComprobantePCE_Rec", BTN.ACEPTAR);
    $("#btnImprimirDuplicadoTicketPCE_Rec").button();
    estilizaBoton("#btnImprimirDuplicadoTicketPCE_Rec", BTN.IMPRIMIR);    
    cargaDataAutoComp(datosPCE_Rec.listaTipoPagoRecibo, "#txtIdTipoPagoPCE_Rec", "#txtDescTipoPagoPCE_Rec", "#txtImporteEntregadoPCE_Rec", function(id){
        var compHtml = {
            clDivComplemento : ".divComplementoTPPCE_Rec",
            idTdComplemento : "#tdComplementariosPCE_Rec",
            idDivComplTarjeta : "#divComplemTarjetaPCE_Rec",
            idDivComplCheque : "#divComplemChequePCE_Rec",
            idDivComplTransferencia : "#divComplemTransferenciaPCE_Rec",
            idDivComplPagoMixto : "#divComplemPagoMixtoPCE_Rec",
            idTxtNumOperacion : "#txtNumOperacionPosPCE_Rec",
            idTxtCodCheque : "#txtCodChequePCE_Rec",
            idTxtCodTransferencia : "#txtCodTransferenciaPCE_Rec",
            idDivDialogPagoMixto : "#dialog-PagoMixtoPCE_Rec",
            idTxtImporteEntregado : "#txtImporteEntregadoPCE_Rec"
        };
        mostrarComplementariosAlPagar(id, compHtml);
    }, 1, null, function() {
        obtenerTipoPagoRecibo("#txtIdTipoPagoPCE_Rec", "#txtDescTipoPagoPCE_Rec", "#txtImporteEntregadoPCE_Rec");
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmarReciboPagarPCE_Rec", null, function() {
        pagarComprobanteElectronicoPCE_Rec();
    },null, "\u00BFDESEA REALIZAR EL PAGO DEL COMPROBANTE ELECTR\xD3NICO\x3F");
    crearTablaListaPagoMixto('#tbListTiposPagosPMPCE_Rec', obtenerListaTipoPagosPagoMixto($.grep(datosPCE_Rec.listaTipoPagoRecibo, function(tipoPago){
        return tipoPago.id.toString() !== TIPO_PAGO_RECIBO.PAGO_MIXTO.toString();
    })));
    crearDialogPagoMixto('#dialog-PagoMixtoPCE_Rec', "#tbListTiposPagosPMPCE_Rec", "#txtImporteEntregadoPCE_Rec", "#mensajePMPCE_Rec");
    $(".divComplementoTPPCE_Rec").hide();
    crearTablaComprobantesPCE_Rec();
}

function asignarEventosPCE_Rec(){
    saltoSiguiente("#txtSeriePCE_Rec", "#txtCodigoPCE_Rec");
    saltoSiguiente("#txtCodigoPCE_Rec", "#txtVerificacionPCE_Rec");
    saltoSiguiente("#txtVerificacionPCE_Rec", "#btnBuscarPCE_Rec"); 
    saltoSiguiente("#txtImporteEntregadoPCE_Rec", "#btnPagarComprobantePCE_Rec", "num", 2, function(){
        calcularVueltoPCE_Rec();
    });
    saltoSiguiente("#txtNumOperacionPosPCE_Rec", "#txtImporteEntregadoPCE_Rec", 'num'); 
    saltoSiguiente("#txtCodChequePCE_Rec", "#txtImporteEntregadoPCE_Rec"); 
    saltoSiguiente("#txtCodTransferenciaPCE_Rec", "#txtImporteEntregadoPCE_Rec");
    $("#btnBuscarPCE_Rec").click(function(){
        buscarComprobanteElectronicoPCE_Rec();
    });    
    $("#btnPagarComprobantePCE_Rec").click(function(){
        evaluarComponentesEnvioPCE_Rec();
    });
    $("#btnImprimirDuplicadoTicketPCE_Rec").click(function() {
        imprimirDuplicadoTicketPCE_Rec();
    });
    $("#btnVerDetallesPMPCE_Rec").click(function(){
        $("#dialog-PagoMixtoPCE_Rec").dialog("open");
    });
}

function buscarComprobanteElectronicoPCE_Rec(){
    if(!hayCamposBusquedaVaciosPCE_Rec()){
        var exito = false;
        var codComprobante = $.trim($("#txtSeriePCE_Rec").val().toUpperCase())+"-"+$.trim($("#txtCodigoPCE_Rec").val())+"-"+$.trim($("#txtVerificacionPCE_Rec").val());;
        ajaxGeneral("buscarComprobanteElectronico.htm", {
            codComprobante: codComprobante
        },
        function() {
            $("#btnBuscarPCE_Rec").blur();        
            setMensaje("#mensajePCE_Rec", "BUSCANDO COMPROBANTE ELECTR\xD3NICO...", MSG.INFO);
            $("#txtHIdCorrTicketDuplicadoPCE_Rec").val("");
            $("#btnImprimirDuplicadoTicketPCE_Rec").hide();
            $(".divComplementoTPPCE_Rec").hide();
            limpiarCamposPCE_Rec();
            habilitarCompBusqPCE_Rec(false);
            habilitarComponentesPCE_Rec(false);
            limpiarComponentesPagoMixto("#tbListTiposPagosPMPCE_Rec", "#mensajePMPCE_Rec");
        }, function(datar) {
            ejecutarSuccessDefault(datar, function (mensaje, data) {
                setMensaje("#mensajePCE_Rec", mensaje, MSG.INFO2);
                var datare = JSON.parse(data);
                llenarDatosComprobanteElectronicoPCE_Rec(datare);
                llenarTablaComprobantesPCE_Rec(datare);
                exito = true;
            }, function (mensaje, data) {
                setMensaje("#mensajePCE_Rec", mensaje, MSG.FRACASO);
//                var datare = JSON.parse(data);
//                llenarDatosComprobanteElectronicoPCE_Rec(datare);
//                llenarTablaComprobantesPCE_Rec(datare);
            }, function (mensaje) {
                setMensaje("#mensajePCE_Rec", mensaje, MSG.EXCEPTION);
            });
        }, function() {
        }, function() {
            habilitarComponentesPCE_Rec(exito);
            habilitarCompBusqPCE_Rec(true);
            if(exito){
                asignarValorAC("#txtIdTipoPagoPCE_Rec", "#txtDescTipoPagoPCE_Rec", TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO);
                $("#txtIdTipoPagoPCE_Rec").focus();
            }else{
                $("#txtSeriePCE_Rec").focus();
            }
        });
    }    
}

function hayCamposBusquedaVaciosPCE_Rec(){
    setMensaje("#mensajePCE_Rec", "", MSG.INFO);
    var compBusq = [
        {
            id: "#txtSeriePCE_Rec",
            descripcion: "SERIE_COMPROBANTE"
        },{
            id: "#txtCodigoPCE_Rec",
            descripcion: "C\xD3DIGO_COMPROBANTE"        
        },{
            id: "#txtVerificacionPCE_Rec",
            descripcion: "VERFICACI\xD3N_COMPROBANTE"
        }
    ];
    var msje = evaluarCamposVacios(compBusq);
    if(isNotVacio(msje.trim())){
        setMensaje("#mensajePCE_Rec", "CAMPOS FALTANTES: "+msje, MSG.FRACASO);
        return true;
    }
    return false;
}

function llenarDatosComprobanteElectronicoPCE_Rec(toComprobante) {
    $("#txtNumComprobantePCE_Rec").val(toComprobante.nroComprobante);
    $("#txtFechaEmisionPCE_Rec").val(toComprobante.fechaEmision);
    $("#txtTipoComprobantePCE_Rec").val(toComprobante.tipoComprobante);
    $("#txtNombreClientePCE_Rec").val(toComprobante.nombreCliente);
    $("#txtNumInscripcionPCE_Rec").val(toComprobante.numInscripcion>0?toComprobante.numInscripcion:'---');
    $("#txtDireccionPCE_Rec").val(toComprobante.direccion);
    $("#txtAplicaDetraccionPCE_Rec").val(toComprobante.aplicaDetraccion);
    $("#txtTotalPagarPCE_Rec").val(toComprobante.totalAPagar.toFixed(2));
}

function limpiarCamposPCE_Rec(){
    $("#txtNumComprobantePCE_Rec").val("");
    $("#txtFechaEmisionPCE_Rec").val("");
    $("#txtTipoComprobantePCE_Rec").val("");
    $("#txtNombreClientePCE_Rec").val("");
    $("#txtNumInscripcionPCE_Rec").val("");
    $("#txtDireccionPCE_Rec").val("");
    $("#txtAplicaDetraccionPCE_Rec").val("");
    $("#txtTotalPagarPCE_Rec").val("");
    $("#txtImporteEntregadoPCE_Rec").val("");
    $("#lblVueltoCalculadoPCE_Rec").html("");
    asignarValorAC("#txtIdTipoPagoPCE_Rec", "#txtDescTipoPagoPCE_Rec", "");
    $("#tbComprobantesPCE_Rec").clearGridData();
}

function calcularVueltoPCE_Rec(){
    $("#lblVueltoCalculadoPCE_Rec").html("");
    if ($("#txtImporteEntregadoPCE_Rec").val().trim().length !== 0)
    {
        var vuelto = $("#txtImporteEntregadoPCE_Rec").val() - $("#txtTotalPagarPCE_Rec").val();
        if (vuelto >= 0) {
            $("#lblVueltoCalculadoPCE_Rec").html(redondea(vuelto, 2));
            adcoui("#btnPagarComprobantePCE_Rec", true);
            setMensaje("#mensajePCE_Rec", "REVISE VUELTO", MSG.INFO2);
        }
        else{
            setMensaje("#mensajePCE_Rec", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", MSG.FRACASO);
            adcoui("#btnPagarComprobantePCE_Rec", false);
            $("#txtImporteEntregadoPCE_Rec").focus();
        }
    }
    else {
        adcoui("#btnPagarComprobantePCE_Rec", true);
        setMensaje("#mensajePCE_Rec", "PROCEDA A REALIZAR EL PAGO", MSG.INFO2);
    }
}

function habilitarComponentesPCE_Rec(modo){
    adco("#txtTotalPagarPCE_Rec", modo);
    adco("#txtImporteEntregadoPCE_Rec", modo);
    adcoui("#btnPagarComprobantePCE_Rec", modo);
    adco("#txtIdTipoPagoPCE_Rec", modo);
}

function habilitarCompBusqPCE_Rec(modo){
    adco(".cl_recibo_PC_Rec", modo);
    adcoui("#btnBuscarPCE_Rec", modo);
}

function afterReadyPagoComprobanteElectronico(){
    habilitarComponentesPCE_Rec(false);
    validarSituacionRecaudadoryCajaPCE_Rec();
    $("#txtSeriePCE_Rec").focus();
    $("#btnImprimirDuplicadoTicketPCE_Rec").hide();
}

function validarSituacionRecaudadoryCajaPCE_Rec(){
    if (datosPCE_Rec.isCajeroCerrado) {
        setMensaje("#mensajePCE_Rec", "YA SE EFECTU&Oacute; CIERRE DE CAJA", MSG.FRACASO);
        habilitarCompBusqPCE_Rec(false);
    } else {
        if (datosPCE_Rec.isUsuarioEsRecaudador !== "true") {
            setMensaje("#mensajePCE_Rec", datosPCE_Rec.isUsuarioEsRecaudador, MSG.FRACASO);
            habilitarCompBusqPCE_Rec(false);
        } else {
            if (datosPCE_Rec.isCajaDiaAnteriorCerrada !== "true") {
                setMensaje("#mensajePCE_Rec", datosPCE_Rec.isCajaDiaAnteriorCerrada, MSG.FRACASO);
                habilitarCompBusqPCE_Rec(false);
            }
        }
    }
}

function evaluarComponentesEnvioPCE_Rec(){
    if(!hayCamposEnvioVaciosPCE_Rec()){
        $("#dialog-ConfirmarReciboPagarPCE_Rec").dialog("open");
    }
}

function pagarComprobanteElectronicoPCE_Rec(){
    var exito = false;
    var comprobantes = obtenerComprobantesAPagarPCE_Rec();
    var compHtml = {
        idTxtTipoPago : "#txtIdTipoPagoPCE_Rec",
        idTxtMontoEntregado : "#txtImporteEntregadoPCE_Rec",
        idLblMontoVuelto : "#lblVueltoCalculadoPCE_Rec",
        idTxtNumOperacion : "#txtNumOperacionPosPCE_Rec",
        idTxtCodCheque : "#txtCodChequePCE_Rec",
        idTxtCodTransferencia : "#txtCodTransferenciaPCE_Rec",
        idTxtTotalPagar: "#txtTotalPagarPCE_Rec",
        idTablaPagoMixto: "#tbListTiposPagosPMPCE_Rec"
    };
    var datosPago = getDatosComponentesComplementariosAlPagar(compHtml);
    ajaxGeneral("pagarComprobanteElectronico.htm", {
        datosPago: JSON.stringify(datosPago),
        comprobantes: JSON.stringify(comprobantes)
    },
    function() {
        $("#btnPagarComprobantePCE_Rec").blur();        
        setMensaje("#mensajePCE_Rec", "REALIZANDO PAGO DE COMPROBANTE(S) ELECTR\xD3NICO(S)...", MSG.INFO);
        $("#txtHIdCorrTicketDuplicadoPCE_Rec").val("");
        $("#btnImprimirDuplicadoTicketPCE_Rec").hide();
        habilitarCompBusqPCE_Rec(false);
        habilitarComponentesPCE_Rec(false);
    }, function(datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            setMensaje("#mensajePCE_Rec", mensaje, MSG.INFO2);
            var datare = JSON.parse(data);
            $("#txtHIdCorrTicketDuplicadoPCE_Rec").val(datare.idCorrTicket);
            imprimirTicket(datare.idCorrTicket, false);
            $("#btnImprimirDuplicadoTicketPCE_Rec").show();
            exito = true;
            if (flagPendienteMarcacionMARD_Rec) {
                $("#btnContinuarMARD_Rec").click();
            }
        }, function (mensaje) {
            setMensaje("#mensajePCE_Rec", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajePCE_Rec", mensaje, MSG.EXCEPTION);
        });
    }, function() {
    }, function() {
        habilitarComponentesPCE_Rec(!exito);
        habilitarCompBusqPCE_Rec(true);
        $("#txtSeriePCE_Rec").focus();
    });         
}

function hayCamposEnvioVaciosPCE_Rec(){
    setMensaje("#mensajePCE_Rec", "", MSG.INFO);
    var comprobantes = $("#tbComprobantesPCE_Rec").getGridParam('data');
    if(comprobantes===null || comprobantes===undefined || comprobantes.length === 0){
        setMensaje("#mensajePCE_Rec", "NO HA REALIZADO LA B\xDASQUEDA DEL COMPROBANTE ELECTR\xD3NICO", MSG.FRACASO);
        $("#txtSeriePCE_Rec").focus();
        return true;
    }
    var nrocomprobpagar = 0;
    for (var i in comprobantes) {
        if (comprobantes[i].flagCancelar === 'SI') {
            nrocomprobpagar++;
        }
    }
    if (nrocomprobpagar === 0) {
        setMensaje("#mensajePCE_Rec", "NO HAY COMPROBANTES ELECTR\xD3NICOS SELECCIONADOS PARA PAGAR", MSG.FRACASO);
        return true;
    }
    var totalPagar = Number($("#txtTotalPagarPCE_Rec").val()).toFixed(2);
    if (totalPagar < 0) {
        setMensaje("#mensajePCE_Rec", "IMPORTE A PAGAR NO DEBE SER MENOR A CERO", MSG.FRACASO);
        return true;
    }
    var compEnvPCE_Rec = [
        {
            id: "#txtIdTipoPagoPCE_Rec",
            descripcion: "TIPO_DE_PAGO"
        }
    ];
    var compHtml = {
        idTxtTipoPago: "#txtIdTipoPagoPCE_Rec",
        idTxtNumOperacion : "#txtNumOperacionPosPCE_Rec",
        idTxtCodCheque : "#txtCodChequePCE_Rec",
        idTxtCodTransferencia : "#txtCodTransferenciaPCE_Rec",
        idTxtImporteEntregado : "#txtImporteEntregadoPCE_Rec"
    };
    addComponentesComplementariosAlPagar(compEnvPCE_Rec, compHtml);  
    var msjeCompEnv = evaluarCamposVacios(compEnvPCE_Rec);
    if(isNotVacio(msjeCompEnv.trim())){
        setMensaje("#mensajePCE_Rec", "CAMPOS FALTANTES: "+msjeCompEnv, MSG.FRACASO);
        return true;
    }
    return false;
}

function imprimirDuplicadoTicketPCE_Rec(){
    adcoui("#btnImprimirDuplicadoTicketPCE_Rec", false);
    var idCorrTicketPCE_Rec = $("#txtHIdCorrTicketDuplicadoPCE_Rec").val();
    setMensaje("#mensajePCE_Rec", "IMPRIMIENDO DUPLICADO DE TICKET N\xB0 " + idCorrTicketPCE_Rec, MSG.INFO);
    imprimirTicket(idCorrTicketPCE_Rec,true);
    setMensaje("#mensajePCE_Rec", "DUPLICADO DE TICKET N\xB0 " + idCorrTicketPCE_Rec, MSG.INFO2);
    adcoui("#btnImprimirDuplicadoTicketPCE_Rec", true);
}

function crearTablaComprobantesPCE_Rec(){
    var lastSel;
    $("#tbComprobantesPCE_Rec").jqGrid({
        datatype: "local",
        height: 'auto',
        width:'500',
        rowNum: 10,
        rowList: [10],
        colNames:['IdComprobante','IdTipo','Tipo','N\xB0 Comprobante', 'Fec. Emisi\xF3n', 'Monto', '\xBFCancelar\x3F'],
        colModel:[
            {name:'idCorrComprobante', index:'idCorrComprobante', hidden: true, key: true},
            {name:'idTipoComprobanteT', index:'idTipoComprobanteT', hidden: true},
            {name:'descTipoComprobanteT', index:'descTipoComprobanteT', width:2, align:"center", sortable:false},
            {name:'nroComprobante', index:'nroComprobante', width:3, align:"center", sortable:false},
            {name:'fechaEmision', index:'fechaEmision', width:3, align:"center", sortable:false},
            {name:'totalPendiente', index:'totalPendiente', sorttype:'float', width:3, align:"right", sortable:false},
            {name: 'flagCancelar', index: 'flagCancelar', width: 2, align: "center", sortable: false, editable: false, edittype: "checkbox", editoptions: {
                    value: "SI:NO",
                    dataEvents: [
                        {
                            type: 'click',
                            fn: function (e) {
                                $("#tbComprobantesPCE_Rec").saveRow(lastSel, true, 'clientArray');
                                if (!$(e.target).is(':checked')) {
//                                    mdchChkMarcarTodasOficinasCarsGCD_Rec(false);
                                } else {
//                                    if (esUltimaOficinaCarsGCD_Rec())
//                                        mdchChkMarcarTodasOficinasCarsGCD_Rec(true);
                                }
                            }
                        },
                        {
                            type: 'blur',
                            fn: function (e) {
                                $("#tbComprobantesPCE_Rec").saveRow(lastSel, true, 'clientArray');
                            }
                        }]
                },
                search: false}
        ],
        onSelectRow: function (rowid, status, e) { 
            $(this).saveRow(lastSel,true,'clientArray');
            if(status) {
                $(this).editRow(rowid, true);
            }      
            lastSel = rowid;
        },
        viewrecords: true,
        pager: "#pTbComprobantesPCE_Rec",
        loadtext:'cargando',
        emptyrecords: 'No hay resultados',
        caption: "COMPROBANTES ELECTR\xD3NICOS" 
    });
    $.addBtnImprimir("#tbComprobantesPCE_Rec"); 
}

function llenarTablaComprobantesPCE_Rec(toComprobante) {
    var comprobPendiente = toComprobante.comprobantePendiente;
    var listaComprobantesNotas = toComprobante.listaComprobantesNotas;
    comprobPendiente.flagCancelar = 'SI';
    comprobPendiente.totalPendiente = comprobPendiente.totalPendiente.toFixed(2);
    var lista = [];
    lista.push(comprobPendiente);
    if (listaComprobantesNotas !== null && listaComprobantesNotas !== undefined) {
        for(var comprobNota in listaComprobantesNotas){
            listaComprobantesNotas[comprobNota].flagCancelar = 'SI';
            listaComprobantesNotas[comprobNota].totalPendiente = listaComprobantesNotas[comprobNota].totalPendiente.toFixed(2);
            lista.push(listaComprobantesNotas[comprobNota]);
        }
    }        
    $("#tbComprobantesPCE_Rec").jqGrid('setGridParam', {data: lista});
    $("#tbComprobantesPCE_Rec").trigger('reloadGrid');
}

function obtenerComprobantesAPagarPCE_Rec(){
    var lista = $("#tbComprobantesPCE_Rec").getGridParam('data');
    var comprobantes = [];
    for (var i in lista) {
        comprobantes.push({
            idCorrComprobante: lista[i].idCorrComprobante,
            idTipoComprobanteT: lista[i].idTipoComprobanteT
        });
    }
    return comprobantes;
}