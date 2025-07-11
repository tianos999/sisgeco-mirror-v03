var realizoPagoPAC_Rec = false;
function iniciarPagoACuenta(){
    crearComponentesPAC_Rec();
    asignarEventosPAC_Rec();
}

function crearComponentesPAC_Rec(){
    $("#btnBuscarPAC_Rec").button();
    estilizaBoton("#btnBuscarPAC_Rec", BTN.BUSCAR);
    $("#btnPagoACuentaPAC_Rec").button();
    estilizaBoton("#btnPagoACuentaPAC_Rec", BTN.ACEPTAR);
    $("#btnImprimirDuplicadoTicketPAC_Rec").button();
    estilizaBoton("#btnImprimirDuplicadoTicketPAC_Rec", BTN.IMPRIMIR);    
    cargaDataAutoComp(datosPAC_Rec.listaTipoPagoRecibo, "#txtIdTipoPagoPAC_Rec", "#txtDescTipoPagoPAC_Rec", "#txtTotalPagarPAC_Rec", function(id){
        var compHtml = {
            clDivComplemento : ".divComplementoTPPAC_Rec",
            idTdComplemento : "#tdComplementariosPAC_Rec",
            idDivComplTarjeta : "#divComplemTarjetaPAC_Rec",
            idDivComplCheque : "#divComplemChequePAC_Rec",
            idDivComplTransferencia : "#divComplemTransferenciaPAC_Rec",
            idDivComplPagoMixto : "#divComplemPagoMixtoPAC_Rec",
            idTxtNumOperacion : "#txtNumOperacionPosPAC_Rec",
            idTxtCodCheque : "#txtCodChequePAC_Rec",
            idTxtCodTransferencia : "#txtCodTransferenciaPAC_Rec",
            idDivDialogPagoMixto : "#dialog-PagoMixtoPAC_Rec",
            idTxtImporteEntregado : "#txtImporteEntregadoPAC_Rec"
        };
        mostrarComplementariosAlPagar(id, compHtml);
    }, 1, null, function() {
        obtenerTipoPagoRecibo("#txtIdTipoPagoPAC_Rec", "#txtDescTipoPagoPAC_Rec", "#txtTotalPagarPAC_Rec");
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmarReciboPagarPAC_Rec", null, function() {
        realizarPagoACuentaPAC_Rec();
    },null, "\u00BFDESEA REALIZAR EL PAGO A CUENTA?");
    crearTablaListaPagoMixto('#tbListTiposPagosPMPAC_Rec', obtenerListaTipoPagosPagoMixto($.grep(datosPAC_Rec.listaTipoPagoRecibo, function(tipoPago){
        return tipoPago.id.toString() !== TIPO_PAGO_RECIBO.PAGO_MIXTO.toString();
    })));
    crearDialogPagoMixto('#dialog-PagoMixtoPAC_Rec', "#tbListTiposPagosPMPAC_Rec", "#txtImporteEntregadoPAC_Rec", "#mensajePMPAC_Rec");
    $(".divComplementoTPPAC_Rec").hide();
    crearTablaRecibosPAC_Rec();
    $("#divRecibosPAC_Rec").hide();
}

function asignarEventosPAC_Rec(){
    saltoSiguiente("#txtSuminitroPAC_Rec", "#btnBuscarPAC_Rec", "num");
    saltoSiguiente("#txtTotalPagarPAC_Rec", "#txtImporteEntregadoPAC_Rec", "num", 2);
    saltoSiguiente("#txtImporteEntregadoPAC_Rec", "#btnPagoACuentaPAC_Rec", "num", 2, function(){
        calcularVueltoPAC_Rec();
    });
    saltoSiguiente("#txtNumOperacionPosPAC_Rec", "#txtTotalPagarPAC_Rec", 'num'); 
    saltoSiguiente("#txtCodChequePAC_Rec", "#txtTotalPagarPAC_Rec"); 
    saltoSiguiente("#txtCodTransferenciaPAC_Rec", "#txtTotalPagarPAC_Rec");
    buscaEscogeSuministro({
        input: '#txtSuminitroPAC_Rec',
        btn: '#btnBuscarPAC_Rec'
    });
    $("#btnBuscarPAC_Rec").click(function(){
        buscarSuministroPAC_Rec();
    });    
    $("#btnPagoACuentaPAC_Rec").click(function(){
        evaluarComponentesEnvioPAC_Rec();
    });
    $("#btnImprimirDuplicadoTicketPAC_Rec").click(function() {
        imprimirDuplicadoTicketPAC_Rec();
    });
    $("#btnVerDetallesPMPAC_Rec").click(function(){
        $("#dialog-PagoMixtoPAC_Rec").dialog("open");
    });
    $("#chkFlagRecibosPAC_Rec").click(function () {
        if (valch("#chkFlagRecibosPAC_Rec")) {
            $("#divRecibosPAC_Rec").show('slow');
        } else {
            $("#divRecibosPAC_Rec").hide('slow');
        }
    });
}
function crearTablaRecibosPAC_Rec() {
     var lastSel;
    $("#tblRecibosPAC_Rec").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 600,
        rowNum: 10,
        rowList: [5, 15, 25],
        colNames: ['Id', 'Recibo Fact.', 'Nota', 'Estado', 'Periodo', 'Fecha Venc.', 'Monto', 'Monto Pend.', 'VolumenFacturado', '&iquest;Select?'],
        colModel: [
            {name: 'id', index: 'id', width: 2, align: 'center', sortable: false, hidden: true, key: true},
            {name: 'reciboFact', index: 'reciboFact', width: 3, align: 'center', sortable: false},
            {name: 'reciboNota', index: 'reciboNota', width: 4, align: 'left', sortable: false, hidden: true},
            {name: 'estado', index: 'estado', width: 5, align: 'left', sortable: false},
            {name: 'periodoFact', index: 'periodoFact', width: 3, align: 'center', sortable: false},
            {name: 'fechaVencimiento', index: 'fechaVencimiento', width: 2, align: 'center', sortable: false},
            {name: 'montoTotal', index: 'montoTotal', width: 2, align: 'center', sortable: false},
            {name: 'montoPendiente', index: 'montoPendiente', width: 2, align: 'center', sortable: false, hidden: true},
            {name: 'volumenFacturado', index: 'volumenFacturado', width: 2, align: 'center', sortable: false, hidden: true},
            {name: 'sel', index: 'sel', width: 2, align: 'center', sortable: false,editable: true,   edittype: "checkbox",
                editoptions: {
                value: "SI:NO",
                dataEvents: [dataEventsChkJqgrid("#tblRecibosPAC_Rec", {
                        'id': '0',
                        'reciboPreferencia': '',
                        'reciboFact': '',
                        'reciboNota': '',
                        'estado': '',
                        'periodoFact': '',
                        'fechaVencimiento': '',
                        'montoTotal': '',
                        'montoPendiente': '',
                        'volumenFacturado': '',
                        'sel': ''
                    }, function () {
                        verificarSeleccionadoPAC_Rec();
                    })]
            }
        }
        ],
        pager: "#pTblRecibosPAC_Rec",
        viewrecords: true,
        hidegrid: false,
        caption: "RECIBOS PENDIENTES",
        sortname: 'id',
        sortorder: 'desc',
        onSelectRow: function (id) {
            if (id && id !== lastSel && !realizoPagoPAC_Rec) {
                jQuery($("#tblRecibosPAC_Rec")).saveRow(lastSel, true, 'clientArray');
                jQuery($("#tblRecibosPAC_Rec")).editRow(id, true);
            }
            lastSel = id;
        }
    });
   
    $("#tblRecibosPAC_Rec .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
}

function verificarSeleccionadoPAC_Rec() {
    var listaRecibos = $("#tblRecibosPAC_Rec").getGridParam('data');
    var cantSel = 0;
    var idCorrRecFac;
    for (var i in listaRecibos) {
        if (listaRecibos[i].sel === "SI") {
            idCorrRecFac = listaRecibos[i].id;
            cantSel++;
        }
    }
    if (cantSel > 1) {
        setMensaje("#mensajePAC_Rec", "SOLO DEBE SELECCIONAR UN RECIBO", MSG.FRACASO);
    } else {
        setMensaje("#mensajePAC_Rec", "INGRESE EL IMPORTE DE PAGO A CUENTA", MSG.INFO);
        $("#txtTotalPagarPAC_Rec").focus();
    }
    $("#hddIdCorrRecFacPAC_Rec").val(idCorrRecFac);
    adcoui("#btnPagoACuentaPAC_Rec", (cantSel <= 1));
}

function llenarTablaRecibosPAC_Rec(recibos) {
    for (var i in recibos) {
        recibos[i].id = recibos[i].idCorrRecFac;
        recibos[i].montoTotal = Number(recibos[i].montoTotal).toFixed(2);
        recibos[i].montoPendiente = Number(recibos[i].montoPendiente).toFixed(2);
        recibos[i].reciboFact = recibos[i].codigoRecibo;
        recibos[i].reciboNota = "";
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].periodoFact = recibos[i].anioFacturacion + "-" + (recibos[i].mesFacturacion < 10 ? "0" + recibos[i].mesFacturacion : recibos[i].mesFacturacion);
        recibos[i].sel = "NO";
    }
    $("#tblRecibosPAC_Rec").clearGridData();
    $("#tblRecibosPAC_Rec").setDataJQrid(recibos);
    $("#tblRecibosPAC_Rec").trigger('reloadGrid');
}

function buscarSuministroPAC_Rec(){
    if(!hayCamposBusquedaVaciosPAC_Rec()){
        var exito = false;
        var suministro = $("#txtSuminitroPAC_Rec").val();
        ajaxGeneral("buscarSuministroPagoACuenta.htm", {
            suministro: suministro
        },
        function() {
            $("#btnBuscarPAC_Rec").blur();        
            setMensaje("#mensajePAC_Rec", "BUSCANDO SUMINISTRO...", MSG.INFO);
            $("#idCorrTicketParaDuplicadoPAC_Rec").val("");
            $("#btnImprimirDuplicadoTicketPAC_Rec").hide();
            $(".divComplementoTPPAC_Rec").hide();
            $("#txtHMontoRecPendAnt").val("");
            limpiarCamposSuministroPAC_Rec();
            habilitarCompBusqPAC_Rec(false);
            habilitarComponentesPAC_Rec(false);
            limpiarComponentesPagoMixto("#tbListTiposPagosPMPAC_Rec", "#mensajePMPAC_Rec");
            $("#tblRecibosPAC_Rec").clearGridData();
            realizoPagoPAC_Rec = false;
        }, function(datar) {
            ejecutarSuccessDefault(datar,
                    function(mensaje, data) {
                        setMensaje("#mensajePAC_Rec", mensaje, MSG.INFO2);
                        var datare = JSON.parse(data);
                        llenarDatosSuministroPAC_Rec(datare.suministroHeader);
                        llenarMontosPagosSuministroPAC_Rec(datare.montosPagosSuministro);
                        llenarTablaRecibosPAC_Rec(datare.listaRecibosPendientesFacturacion);
                        exito = true;
                    }, function(mensaje) {
                        setMensaje("#mensajePAC_Rec", mensaje, MSG.FRACASO);
                    }, function(mensaje) {
                        setMensaje("#mensajePAC_Rec", mensaje, MSG.EXCEPTION);                        
            });
        }, function() {
        }, function() {
            habilitarComponentesPAC_Rec(exito);
            habilitarCompBusqPAC_Rec(true);
            if(exito){
                asignarValorAC("#txtIdTipoPagoPAC_Rec", "#txtDescTipoPagoPAC_Rec", TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO);
                $("#txtIdTipoPagoPAC_Rec").focus();
            }else{
                $("#txtSuminitroPAC_Rec").focus();
            }
        });
    }    
}

function hayCamposBusquedaVaciosPAC_Rec(){
    var compBusq = [
        {
            id: "#txtSuminitroPAC_Rec",
            descripcion: "SUMINISTRO"
        }
    ];
    var msje = evaluarCamposVacios(compBusq);
    if(isNotVacio(msje.trim())){
        setMensaje("#mensajePAC_Rec", "CAMPOS FALTANTES: "+msje, MSG.FRACASO);
        return true;
    }
    
    return false;
}

function llenarDatosSuministroPAC_Rec(toSuministro) {
    $("#lblNumSuministroPAC_Rec").val(toSuministro.numInscripcion);
    $("#lblNumClientePAC_Rec").val(toSuministro.nombreCliente);
    $("#lblNumDireccionPAC_Rec").val(toSuministro.direccionPredio);
    $("#lblcodCatastralPAC_Rec").val(toSuministro.codCatastral);    
}

function limpiarCamposSuministroPAC_Rec(){
    $("#lblNumSuministroPAC_Rec").val("");
    $("#lblNumClientePAC_Rec").val("");
    $("#lblNumDireccionPAC_Rec").val("");
    $("#lblcodCatastralPAC_Rec").val("");
    $("#txtTotalPagarPAC_Rec").val("");
    $("#txtImporteEntregadoPAC_Rec").val("");
    $("#lblVueltoCalculadoPAC_Rec").html("");
    asignarValorAC("#txtIdTipoPagoPAC_Rec", "#txtDescTipoPagoPAC_Rec", "");
}

function calcularVueltoPAC_Rec(){
    $("#lblVueltoCalculadoPAC_Rec").html("");
    if ($("#txtImporteEntregadoPAC_Rec").val().trim().length !== 0)
    {
        var vuelto = $("#txtImporteEntregadoPAC_Rec").val() - $("#txtTotalPagarPAC_Rec").val();
        if (vuelto >= 0) {
            $("#lblVueltoCalculadoPAC_Rec").html(redondea(vuelto, 2));
            adcoui("#btnPagoACuentaPAC_Rec", true);
            setMensaje("#mensajePAC_Rec", "REVISE VUELTO", MSG.INFO2);
        }
        else{
            setMensaje("#mensajePAC_Rec", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", MSG.FRACASO);
            adcoui("#btnPagoACuentaPAC_Rec", false);
            $("#txtImporteEntregadoPAC_Rec").focus();
        }
    }
    else {
        adcoui("#btnPagoACuentaPAC_Rec", true);
        setMensaje("#mensajePAC_Rec", "PROCEDA A REALIZAR EL PAGO", MSG.INFO2);
    }
}

function habilitarComponentesPAC_Rec(modo){
    adco("#txtTotalPagarPAC_Rec", modo);
    adco("#txtImporteEntregadoPAC_Rec", modo);
    adcoui("#btnPagoACuentaPAC_Rec", modo);   
    adco("#txtIdTipoPagoPAC_Rec", modo);
}

function habilitarCompBusqPAC_Rec(modo){
    adco("#txtSuminitroPAC_Rec", modo);
    adcoui("#btnBuscarPAC_Rec", modo);
}

function afterReadyPagoACuenta(){
    habilitarComponentesPAC_Rec(false);
    validarSituacionRecaudadoryCajaPAC_Rec();
    $("#txtSuminitroPAC_Rec").focus();
    $("#btnImprimirDuplicadoTicketPAC_Rec").hide();
}

function validarSituacionRecaudadoryCajaPAC_Rec(){
    if (datosPAC_Rec.isCajeroCerrado) {
        setMensaje("#mensajePAC_Rec", "YA SE EFECTU&Oacute; CIERRE DE CAJA", MSG.FRACASO);
        habilitarCompBusqPAC_Rec(false);
    } else {
        if (datosPAC_Rec.isUsuarioEsRecaudador !== "true") {
            setMensaje("#mensajePAC_Rec", datosPAC_Rec.isUsuarioEsRecaudador, MSG.FRACASO);
            habilitarCompBusqPAC_Rec(false);
        } else {
            if (datosPAC_Rec.isCajaDiaAnteriorCerrada !== "true") {
                setMensaje("#mensajePAC_Rec", datosPAC_Rec.isCajaDiaAnteriorCerrada, MSG.FRACASO);
                habilitarCompBusqPAC_Rec(false);
            }
        }
    }
}

function evaluarComponentesEnvioPAC_Rec(){
    if(!hayCamposEnvioVaciosPAC_Rec() && esMontoValidoPagoACtaPAC_Rec()){
        $("#dialog-ConfirmarReciboPagarPAC_Rec").dialog("open");
    }
}

function realizarPagoACuentaPAC_Rec(){
    var exito = false;
    var compHtml = {
        idTxtTipoPago : "#txtIdTipoPagoPAC_Rec",
        idTxtMontoEntregado : "#txtImporteEntregadoPAC_Rec",
        idLblMontoVuelto : "#lblVueltoCalculadoPAC_Rec",
        idTxtNumOperacion : "#txtNumOperacionPosPAC_Rec",
        idTxtCodCheque : "#txtCodChequePAC_Rec",
        idTxtCodTransferencia : "#txtCodTransferenciaPAC_Rec",
        idTxtTotalPagar: "#txtTotalPagarPAC_Rec",
        idTablaPagoMixto: "#tbListTiposPagosPMPAC_Rec"
    };
    var datosPago = getDatosComponentesComplementariosAlPagar(compHtml);
    datosPago.num_inscripcion= $("#lblNumSuministroPAC_Rec").val();
    datosPago.idCorrRecFac = $("#hddIdCorrRecFacPAC_Rec").val();
    ajaxGeneral("realizarPagoACuenta.htm", {
        data: JSON.stringify(datosPago)
    },
    function() {
        $("#btnPagoACuentaPAC_Rec").blur();        
        setMensaje("#mensajePAC_Rec", "REALIZANDO PAGO A CUENTA...", MSG.INFO);
        $("#idCorrTicketParaDuplicadoPAC_Rec").val("");
        $("#btnImprimirDuplicadoTicketPAC_Rec").hide();
        habilitarCompBusqPAC_Rec(false);
        habilitarComponentesPAC_Rec(false);
        realizoPagoPAC_Rec = false;
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajePAC_Rec", mensaje, MSG.INFO2);
                    var datare = JSON.parse(data);
                    $("#idCorrTicketParaDuplicadoPAC_Rec").val(datare.idCorrTicket);
                    imprimirTicket(datare.idCorrTicket,false);                        
                    $("#btnImprimirDuplicadoTicketPAC_Rec").show();
                    exito = true;
                    if (flagPendienteMarcacionMARD_Rec) {
                        $("#btnContinuarMARD_Rec").click();
                    }
                }, function(mensaje) {
                    setMensaje("#mensajePAC_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajePAC_Rec", mensaje, MSG.EXCEPTION);
        });
    }, function() {
    }, function() {
        habilitarComponentesPAC_Rec(!exito);
        realizoPagoPAC_Rec = exito;
        habilitarCompBusqPAC_Rec(true);
        $("#txtSuminitroPAC_Rec").focus();
    });         
}

function hayCamposEnvioVaciosPAC_Rec(){
    if(!isNotVacio($("#lblNumSuministroPAC_Rec").val().trim())){
        setMensaje("#mensajePAC_Rec", "NO HA REALIZADO LA B\xDASQUEDA DEL SUMINISTRO", MSG.FRACASO);
        $("#txtSuminitroPAC_Rec").focus();
        return true;
    }
    var compEnvPAC_Rec = [
        {
            id: "#txtIdTipoPagoPAC_Rec",
            descripcion: "TIPO_DE_PAGO"
        }
    ];
    var compHtml = {
        idTxtTipoPago: "#txtIdTipoPagoPAC_Rec",
        idTxtNumOperacion : "#txtNumOperacionPosPAC_Rec",
        idTxtCodCheque : "#txtCodChequePAC_Rec",
        idTxtCodTransferencia : "#txtCodTransferenciaPAC_Rec",
        idTxtImporteEntregado : "#txtImporteEntregadoPAC_Rec"
    };
    addComponentesComplementariosAlPagar(compEnvPAC_Rec, compHtml);
    compEnvPAC_Rec.push({
            id: "#txtTotalPagarPAC_Rec",
            descripcion: "IMPORTE_PAGO_A_CUENTA"
        });
    var msjeCompEnv = evaluarCamposVacios(compEnvPAC_Rec);
    if(isNotVacio(msjeCompEnv.trim())){
        setMensaje("#mensajePAC_Rec", "CAMPOS FALTANTES: "+msjeCompEnv, MSG.FRACASO);
        return true;
    }
    return false;
}

function imprimirDuplicadoTicketPAC_Rec(){
    adcoui("#btnImprimirDuplicadoTicketPAC_Rec", false);
    var idCorrTicketPAC_Rec = $("#idCorrTicketParaDuplicadoPAC_Rec").val();
    setMensaje("#mensajePAC_Rec", "IMPRIMIENDO DUPLICADO DE TICKET N\xB0 " + idCorrTicketPAC_Rec, MSG.INFO);
    imprimirTicket(idCorrTicketPAC_Rec,true);
    setMensaje("#mensajePAC_Rec", "DUPLICADO DE TICKET N\xB0 " + idCorrTicketPAC_Rec, MSG.INFO2);
    adcoui("#btnImprimirDuplicadoTicketPAC_Rec", true);
}

function llenarMontosPagosSuministroPAC_Rec(montosPagosSuministro){
    $("#txtHMontoRecPendAnt").val(montosPagosSuministro.montoRecPendAnt);
}

function esMontoValidoPagoACtaPAC_Rec(){
    var montoTope = Number($("#txtHMontoRecPendAnt").val());
    var montoPagar = Number($("#txtTotalPagarPAC_Rec").val());    
    if(montoPagar >= montoTope){
        setMensaje("#mensajePAC_Rec", "EXISTE RECIBO PENDIENTE POR "+montoTope+" QUE PUEDE SER PAGADO CON EL MONTO INGRESADO. IR A PAGAR RECIBOS FACTURACI\xD3N SUMINISTRO", MSG.FRACASO);
        return false;
    }else{
        return true;
    }
}