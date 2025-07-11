var tablaGeNotaReFacRe_fac = "#listGeNotaReFacRe_fac";
var tablaRecibosSepararCA_GeNotaReFacRe_fac = "#listRecibosSepararCA_GeNotaReFacRe_fac";
var flagClienteNoPresentePlazoVencidoImpugnar = null;

function inicializar_fac_generar_nota_proceso_reclamo() {
    //crearComponentesGeNotaReFacRe_fac(listas);
    crearComponentesGeNotaReFacRe_fac();
    asignarEventosGeNotaReFacRe_fac();
    iniciarGeNotaReFacRe_fac();
}
function crearComponentesGeNotaReFacRe_fac() {
    $("#tabsGeNotaReFacRe_fac").crearTabs();
    $("#tabsGeNotaReFacRe_fac").tabs({disabled:[0,1]});
    $("#btnBuscarReclamoGeNotaReFacRe_fac").button();
    //$("#btnRecargarGeNotaReFacRe_fac").button(); NO EXISTE BOTON RECARGAR
    $("#ejecutarReFacRe_fac").button();
    $("#btnImprimirReciboNotaReFacRe_fac").button();

    buscaEscogeDocumento({
        input: "#txtNumReclamoGeNotaReFacRe_fac",
        btn: "#btnBuscarReclamoGeNotaReFacRe_fac",
        tipo: TIPO_DOC_BED.RECLAMO
    });

    estilizaBoton("#ejecutarReFacRe_fac", BTN.GENERAR);
    estilizaBoton("#btnImprimirReciboNotaReFacRe_fac", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarReclamoGeNotaReFacRe_fac", BTN.BUSCAR);
//    estilizaBoton("#btnRecargarGeNotaReFacRe_fac", BTN.ACTUALIZAR_RECARGAR);

    $("#ejecutarReFacRe_fac").button("option", "disabled", true);
    $("#btnImprimirReciboNotaReFacRe_fac").hide();
    mdch("#chkNoTieneSeparacionRecibos_GeNotaReFacRe_fac", false);
    $("#listRecibosSepararCA_GeNotaReFacRe_fac").show();

    crearTablaGeNotaReFacRe_fac();
    crearTablaRecibosConsumoAtribuible_RFI_Fac();
    /* ID PROVINCIA E ID DISTRITO NO USADOS
    verificarCambiosAC("#txtIdProvinciaGeNotaReFacRe_fac", ["#txtDescProvinciaGeNotaReFacRe_fac", "#txtIdDistritoGeNotaReFacRe_fac", "#txtDescDistritoGeNotaReFacRe_fac"]);
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listas.listaProvinciasGenCarg,
        usuarioProvincia: listas.usuarioProvincia,
        usuarioDistrito: listas.usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaGeNotaReFacRe_fac",
        descCompProvincia: "#txtDescProvinciaGeNotaReFacRe_fac",
        idCompDistrito: "#txtIdDistritoGeNotaReFacRe_fac",
        descCompDistrito: "#txtDescDistritoGeNotaReFacRe_fac",
        idCompSiguiente: "#txtNumReclamoGeNotaReFacRe_fac",
        clickIguales: true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    */
   crearDialogMensajeConfirmacion("#dialog-refacturar_importes_NotaReFacRe_fac", null,
    function () {
        $("#dialog-refacturar_importes_NotaReFacRe_fac").dialog("close");
        generar_nota_recibos_refacturar_RFI_Fac();
    },
    null, "&#191; EST&Aacute; SEGURO DE GENERAR NOTA A LOS RECIBOS REFACTURADOS?");
   
    crearDialogMensajeConfirmacion("#dialog-separarRecibosCA_NotaReFacRe_fac", null,
    function () {
        $("#dialog-separarRecibosCA_NotaReFacRe_fac").dialog("close");
        generar_nota_recibos_refacturar_RFI_Fac();//Cambiar a nueva funcion
    },
    null, "&#191; EST&Aacute; SEGURO DE GENERAR NOTA(S) PARA SEPARACION DE RECIBOS?");
    
    crearDialogMensajeConfirmacion("#dialog-sinSepararRecibosCA_NotaReFacRe_fac", null,
    function () {
        $("#dialog-sinSepararRecibosCA_NotaReFacRe_fac").dialog("close");
        generar_nota_recibos_refacturar_RFI_Fac();//Cambiar a nueva funcion
    },
    null, "&#191; EST&Aacute; SEGURO DE FINALIZAR EL RECLAMO, POR CONSUMO ATRIBUIBLE A USUARIO ANTERIOR DEL SUMINISTRO, SIN REALIZAR SEPARACION DE DEUDA?");
}

function asignarEventosGeNotaReFacRe_fac() {

    $("#chkClienteImpugnaGNRR_Mac").change(function () {
        if ($(this).is(":checked"))
            $("#ejecutarReFacRe_fac").button("option", "disabled", false);
        else
            $("#ejecutarReFacRe_fac").button("option", "disabled", true);
    });
    
    $("#chkNoTieneSeparacionRecibos_GeNotaReFacRe_fac").change(function () {
        if ($(this).is(":checked"))
            $("#listRecibosSepararCA_GeNotaReFacRe_fac").hide();
        else
            $("#listRecibosSepararCA_GeNotaReFacRe_fac").show();
    });

    saltoSiguiente("#txtNumReclamoGeNotaReFacRe_fac", "#btnBuscarReclamoGeNotaReFacRe_fac", 'num');
//    $("#btnRecargarGeNotaReFacRe_fac").click(function () {
//        $("#dialog-nuevoNegociacionGeNotaReFacRe_fac").dialog("open");
//    });

    $("#btnBuscarReclamoGeNotaReFacRe_fac").click(function () {
        var numReclamo = $("#txtNumReclamoGeNotaReFacRe_fac").val();
        if (numReclamo.length == 0) {
            if ($("#rdBuscarNumeroReclamoGeNotaReFacRe_fac").is(":checked")) {
                setMensaje("#mensajeGeNotaReFacRe_fac", "CAMPO FALTANTE: N&Uacute;MERO DE RECLAMO", 3);
            } else if ($("#rdBuscarNumeroSolicitudAplicacionGeNotaReFacRe_fac").is(":checked")) {
                setMensaje("#mensajeGeNotaReFacRe_fac", "CAMPO FALTANTE: N&Uacute;MERO DE SOLICITUD DE APLICACI&Oacute;N", 3);
            } else {
                setMensaje("#mensajeGeNotaReFacRe_fac", "CAMPO FALTANTE: N&Uacute;MERO DE RECURSO DE RECONSIDERACI&Oacute;N", 3);
            }

            $("#txtNumReclamoGeNotaReFacRe_fac").focus();
            return;
        }
        buscarReclamoGeNotaReFacRe_fac();
    });

    $("#ejecutarReFacRe_fac").click(function () {
        verificarAntesEjecutar_RFI_Fac();        
    });
    $("#btnImprimirReciboNotaReFacRe_fac").click(function () {
        var tipo_documento = parseInt($("#txtHTipoDocumentoReFacRe_fac").val());
        var num_documento;
        switch (tipo_documento) {
            case 1:
            case 4:    
                num_documento = $("#lblNumNegociacionGeNotaReFacRe_fac").text();
                break;
            case 2:
            case 3:
                num_documento = $("#txtHNumReclamo_NotaReFacRe_fac").val();
                break;
        }
        var numReclamo = $("#lblNumReclamoGeNotaReFacRe_fac").text();
        $.download('generarCuadroAnaliticoRefacturacion.htm', 'filename=reporte&format=xls&tipoBusqueda=1&numReclamo=' + numReclamo, "btnImprimirReciboNotaReFacRe_fac", "mensajeGeNotaReFacRe_fac", "GENERANDO REPORTE","REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR CUADRO ANAL&Iacute;TICO");
        var urlsData = [{url: 'GenerarRep_Mac_Nota_Proceso_Reclamo.htm', data: 'filename=reporte&format=pdf&num_documento=' + num_documento + '&tipo_documento=' + tipo_documento},  {url: 'imprimirOficioRefacturacion.htm', data: 'filename=reporte&format=pdf&idCorrReclamo=' + numReclamo + '&duplicado=false'}];
        $.downloadVarios(urlsData, "btnImprimirReciboNotaReFacRe_fac", "mensajeGeNotaReFacRe_fac", "GENERANDO NOTA ", "REPORTE DE NOTA(S) GENERADO SATISFACTORIAMENTE", "OCURRI&Oacute; UN ERROR EL GENERAR NOTA");
    });
    $("#rdBuscarNum1eroReclamoGeNotaReFacRe_fac").click(function () {
        $("#txtNumReclamoGeNotaReFacRe_fac").focus();
        setMensaje("#mensajeGeNotaReFacRe_fac", "INGRESE N&Uacute;MERO DE RECLAMO", 1);
        setMensaje("#lbltextNQ", "Negociaci&oacute;n", 4);
        setMensaje("#lblFechaNQ", "Fecha negociaci&oacute;n", 4);
        buscaEscogeDocumento({
            input: "#txtNumReclamoGeNotaReFacRe_fac",
            btn: "#btnBuscarReclamoGeNotaReFacRe_fac",
            tipo: TIPO_DOC_BED.RECLAMO
        });
    });
    $("#rdBuscarNumeroSolicitudAplicacionGeNotaReFacRe_fac").click(function () {
        $("#txtNumReclamoGeNotaReFacRe_fac").focus();
        setMensaje("#mensajeGeNotaReFacRe_fac", "INGRESE N&Uacute;MERO DE SOLICITUD DE APLICACI&Oacute;N", 1);
        setMensaje("#lbltextNQ", "Negociaci&oacute;n", 4);
        setMensaje("#lblFechaNQ", "Fecha negociaci&oacute;n", 4);
        buscaEscogeDocumento({
            input: "#txtNumReclamoGeNotaReFacRe_fac",
            btn: "#btnBuscarReclamoGeNotaReFacRe_fac",
            tipo: TIPO_DOC_BED.APLICACION
        });        
    });
    $("#rdBuscarNumeroRecursoReconsideracionGeNotaReFacRe_fac").click(function () {
        $("#txtNumReclamoGeNotaReFacRe_fac").focus();
        setMensaje("#mensajeGeNotaReFacRe_fac", "INGRESE N&Uacute;MERO DE RECURSO DE RECONSIDERACI&Oacute;N", 1);
        setMensaje("#lbltextNQ", "Negociaci&oacute;n", 4);
        setMensaje("#lblFechaNQ", "Fecha negociaci&oacute;n", 4);
        buscaEscogeDocumento({
            input: "#txtNumReclamoGeNotaReFacRe_fac",
            btn: "#btnBuscarReclamoGeNotaReFacRe_fac",
            tipo: TIPO_DOC_BED.RECONSIDERACION
        });
    });
    $("#rdBuscarNumeroQuejaGeNotaReFacRe_fac").click(function () {
        $("#txtNumReclamoGeNotaReFacRe_fac").focus();
        setMensaje("#mensajeGeNotaReFacRe_fac", "INGRESE N&Uacute;MERO DE QUEJA", 1);
        setMensaje("#lbltextNQ", "Queja", 4);
        setMensaje("#lblFechaNQ", "Fecha Queja", 4);
        buscaEscogeDocumento({
            input: "#txtNumReclamoGeNotaReFacRe_fac",
            btn: "#btnBuscarReclamoGeNotaReFacRe_fac",
            tipo: TIPO_DOC_BED.QUEJA
        });
    });

}
function iniciarGeNotaReFacRe_fac() {
    adcoui("#btnBuscarReclamoGeNotaReFacRe_fac", true);
    $('#tabsGeNotaReFacRe_fac').tabs("option", "selected", 0);

    $("#tablaDatosGeNotaReFacRe_fac label").html("");
    $("#tabsGeNotaReFacRe_fac").find(":input").each(function () {
        $(this).val($(this).defaultValue);
    });
    $(tablaGeNotaReFacRe_fac).clearGridData();
    $(tablaRecibosSepararCA_GeNotaReFacRe_fac).clearGridData();
}
function crearTablaGeNotaReFacRe_fac() {
    var data = [];
    var lastSel;
    var boo = false;
    var c = ['id', 'Recibo', 'Estado', 'Estado Original', 'Periodo', 'Monto Fact.', 'Monto Refact.', 'Volumen Fact.', 'Volumen Refact.'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            width: 80,
            align: 'center',
            sortable: false,
            hidden: true,
            key: true
        }, {
            name: 'recibo',
            index: 'recibo',
            width: 100,
            align: 'center',
            sortable: false
        },
        {
            name: 'estado',
            index: 'estado',
            width: 80,
            align: 'center',
            sortable: false
        },
        {
            name: 'estadoOriginal',
            index: 'estadoOriginal',
            width: 100,
            align: 'center',
            sortable: false
        },
        {
            name: 'periodoFact',
            index: 'periodoFact',
            width: 70,
            align: 'center',
            sortable: false
        },
        {
            name: 'montoFacturado',
            index: 'montoFacturado',
            width: 60,
            align: 'right',
            sortable: false
        },
        {
            name: 'montoPendiente',
            index: 'montoPendiente',
            width: 60,
            align: 'right',
            sortable: false
        },
        {
            name: 'volFac',
            index: 'volFac',
            width: 60,
            align: 'right',
            sortable: false
        },
        {
            name: 'volRefac',
            index: 'volRefac',
            width: 60,
            align: 'right',
            sortable: false
        }
    ];

    jQuery(tablaGeNotaReFacRe_fac).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: '140px',
        width: 670,
        rowNum: 100000,
        //        rownumbers: true,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListGeNotaReFacRe_fac",
        viewrecords: true,
        sortname: 'periodoFact',
        caption: "LISTADO DE RECIBOS",
        groupingView: {
            groupField: ['numAuto']
        }
    });
    $.addBtnImprimir(tablaGeNotaReFacRe_fac);
}
function buscarReclamoGeNotaReFacRe_fac() {
    var url = "buscarRecibosParaRefacturarPorProcesoReclamo.htm";
    var buscarPorTipo = -1;
    if ($("#rdBuscarNumeroReclamoGeNotaReFacRe_fac").is(":checked")) {
        buscarPorTipo = 1;
    } else if ($("#rdBuscarNumeroRecursoReconsideracionGeNotaReFacRe_fac").is(":checked")) {
        buscarPorTipo = 2;
    } else if ($("#rdBuscarNumeroQuejaGeNotaReFacRe_fac").is(":checked")) {
        buscarPorTipo = 4;
    } else {
        buscarPorTipo = 3;
    }
    var numReclamo_Buscar = $("#txtNumReclamoGeNotaReFacRe_fac").val();
    var data = {
        numReclamo: numReclamo_Buscar,
        tipoDocumento: buscarPorTipo
    };
    ajaxGeneral(url, data, function () {
        adcoui("#btnBuscarReclamoGeNotaReFacRe_fac", false);
        setMensaje("#mensajeGeNotaReFacRe_fac", "BUSCANDO DOCUMENTO...", 1);
        $(".lblGeNotaReFacRe_fac").text("");
        $(tablaGeNotaReFacRe_fac).clearGridData();
        $("#txtHNumReclamo_NotaReFacRe_fac").val("");
        $("#ejecutarReFacRe_fac").button("option", "disabled", true);
        $("#btnImprimirReciboNotaReFacRe_fac").hide();
        $("#chkClienteImpugnaGNRR_Mac").attr("checked", false);
        $("#chkClienteImpugnaGNRR_Mac").attr("disabled", true);
        mdch("#chkNoTieneSeparacionRecibos_GeNotaReFacRe_fac", false);
        $("#listRecibosSepararCA_GeNotaReFacRe_fac").show();
        $(tablaRecibosSepararCA_GeNotaReFacRe_fac).clearGridData();

        $("#txtMontoNotaCobranzaGeNotaReFacRe_fac").val("");        
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            var dataJSON = JSON.parse(data);
            $("#txtHNumReclamo_NotaReFacRe_fac").val(numReclamo_Buscar);
            asignarDatosGeNotaReFacRe_fac(dataJSON);
            var listaReciboFacturacion = dataJSON.listaReciboDeReclamo;
            console.log("data.idTipoReclamoProblema: " + dataJSON.idTipoReclamoProblema);
            if (dataJSON.idTipoReclamoProblema == "31") {//Para consumo atribuible
                console.log("Es consumo atribuible");
                llenarTablaRecibosConsumoAtribuible_GeNotaReFacRe_fac(listaReciboFacturacion);
            } else {
                console.log("No es consumo atribuible");
                llenarTablaGeNotaReFacRe_fac(listaReciboFacturacion);
            }
            $("#ejecutarReFacRe_fac").button("option", "disabled", false);
            $("#txtHTipoDocumentoReFacRe_fac").val(buscarPorTipo);
            setMensaje("#mensajeGeNotaReFacRe_fac", mensaje, 2);            
            verificarTipoReclamo_RFI_Fac(dataJSON);            
            activarDesactivarPorFlagClientePresente(dataJSON.flagClienteNoPresentePlazoVencidoImpugnar);
        }, function (mensaje) {
            setMensaje("#mensajeGeNotaReFacRe_fac", mensaje, 3);
            $("#tabsGeNotaReFacRe_fac").tabs("option", "selected", 0);
            $("#tabsGeNotaReFacRe_fac").tabs({disabled:[0,1]});
        }, function (mensaje) {
            setMensaje("#mensajeGeNotaReFacRe_fac", mensaje, 4);
            $("#tabsGeNotaReFacRe_fac").tabs("option", "selected", 0);
            $("#tabsGeNotaReFacRe_fac").tabs({disabled:[0,1]});
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeGeNotaReFacRe_fac", errorThrow, 4);
    }, function () {
        adcoui("#btnBuscarReclamoGeNotaReFacRe_fac", true);
    });
}
function activarDesactivarPorFlagClientePresente(flagClienteNoPresentePlazoVencidoImpugnar) {       
    $("#chkClienteImpugnaGNRR_Mac").attr("disabled", (flagClienteNoPresentePlazoVencidoImpugnar===null)? true:flagClienteNoPresentePlazoVencidoImpugnar);
    $("#ejecutarReFacRe_fac").button("option", "disabled", (flagClienteNoPresentePlazoVencidoImpugnar===null)? false:!flagClienteNoPresentePlazoVencidoImpugnar);
    this.flagClienteNoPresentePlazoVencidoImpugnar = flagClienteNoPresentePlazoVencidoImpugnar;
}
function llenarTablaGeNotaReFacRe_fac(recibos) {
    for (var i in recibos) {
        recibos[i].id = recibos[i].idCorrRecFac;
        recibos[i].recibo = recibos[i].codigoRecibo;
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].periodoFact = recibos[i].anioFacturacion + "-" + (recibos[i].mesFacturacion < 10 ? "0" + recibos[i].mesFacturacion : recibos[i].mesFacturacion);
        recibos[i].montoFacturado = recibos[i].montoPendiente;
        recibos[i].montoPendiente = (recibos[i].montoTotal === -1 ? '' : Number(recibos[i].montoTotal).toFixed(2));
        recibos[i].volFac = recibos[i].volumenFacturado;
        recibos[i].volRefac = (recibos[i].volumenRefacturado === -1 ? '' : recibos[i].volumenRefacturado);
        recibos[i].estadoOriginal = recibos[i].descEstadoOriginalReciboT;
    }
    var cant = recibos.length - 1;
    $(tablaGeNotaReFacRe_fac).setDataJQrid(recibos);
    $(tablaGeNotaReFacRe_fac).setSelection(cant, true);
}

function llenarTablaRecibosConsumoAtribuible_GeNotaReFacRe_fac(recibos) {
    for (var i in recibos) {
        if (recibos[i].reciboPreferencia == "1") {//rf
            recibos[i].id = recibos[i].idCorrRecFac;
            recibos[i].montoTotal = Number(recibos[i].montoTotal).toFixed(2);
            recibos[i].montoPendiente = Number(recibos[i].montoPendiente).toFixed(2);
            recibos[i].reciboFact = recibos[i].codigoRecibo;
            recibos[i].reciboNota = "";
        } else if (recibos[i].reciboPreferencia == "3") { //nota
            recibos[i].id = recibos[i].idCorrNota;
            recibos[i].montoTotal = Number(recibos[i].montoTotalNota).toFixed(2);
            recibos[i].montoPendiente = Number(recibos[i].montoPendienteNota).toFixed(2);
            recibos[i].reciboFact = recibos[i].codigoRecibo;
            recibos[i].reciboNota = recibos[i].codigoNota;
        }
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].periodoFact = recibos[i].anioFacturacion + "-" + (recibos[i].mesFacturacion < 10 ? "0" + recibos[i].mesFacturacion : recibos[i].mesFacturacion);
        recibos[i].sel = "NO";
    }
    var cant = recibos.length - 1;
    $(tablaRecibosSepararCA_GeNotaReFacRe_fac).setDataJQrid(recibos);
    $(tablaRecibosSepararCA_GeNotaReFacRe_fac).setSelection(cant, true);
}

function asignarDatosGeNotaReFacRe_fac(data) {
    $("#lblNumNegociacionGeNotaReFacRe_fac").html(data.numNegociacion);
    $("#lblNumInscripcionGeNotaReFacRe_fac").html(data.numInscripcion);
    $("#lblHoraNegociacionInicialGeNotaReFacRe_fac").html(data.horaIniNegociacion);
    $("#lblNumReclamoGeNotaReFacRe_fac").html(data.numReclamo);
    $("#lblFundamentoReclamoGeNotaReFacRe_fac").html(data.fundamentoReclamo);
    $("#lblFechaReclamoGeNotaReFacRe_fac").html(data.fechaReclamo);
    $("#lblFechaNegociacionGeNotaReFacRe_fac").html(data.fechaNegociacion);
    $("#lblHoraReclamo_Mac").html(data.horaReclamo);
    $("#lblEstadoReclamoGeNotaReFacRe_fac").html(data.descEstadoReclamo);
    $("#lblTipoProblemaGeNotaReFacRe_fac").html(data.idTipoReclamoProblema + " - " + data.descTipoReclamoProblema);
    if (data.idTipoDocumentoT === "1") {
        $("#lblReclamanteGeNotaReFacRe_fac").html(data.idCliente + " - " + data.nombres + " " + data.apPaterno + " " + data.apMaterno);
    } else if (data.idTipoDocumentoT === "2") {
        $("#lblReclamanteGeNotaReFacRe_fac").html(data.idCliente + " - " + data.razonSocial);
    }
}
function generar_nota_recibos_refacturar_RFI_Fac() {
    var data = {
        numDocumentoReclamo: $("#txtHNumReclamo_NotaReFacRe_fac").val(),
        tipoDocumento: $("#txtHTipoDocumentoReFacRe_fac").val(),
        clienteImpugna: (flagClienteNoPresentePlazoVencidoImpugnar === null) ? null : !$("#chkClienteImpugnaGNRR_Mac").is(":checked"),
        tipoReclamoProblema: $("#txtHTipoReclamoProblemaReFacRe_fac").val(),
        numRecibos: (valch("#chkNoTieneSeparacionRecibos_GeNotaReFacRe_fac") ? "" : recibosSeleccionadosCAGeNotaReFacRe_fac()),
        flagSinSeparacionDeuda: valch("#chkNoTieneSeparacionRecibos_GeNotaReFacRe_fac")
    };
    ajaxGeneral("generarNotasRecibosFacturacionPorProcesoReclamo.htm", data,
            function () {
                $("#ejecutarReFacRe_fac").button("option", "disabled", true);
                $("#mensajeGeNotaReFacRe_fac").html("<span class='lbinfo'>" + ($("#txtHTipoReclamoProblemaReFacRe_fac").val()===ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR? "GENERANDO SEPARACI\xD3N DE LA DEUDA":"GENERANDO NOTAS A RECIBOS REFACTURADOS") +"...</span>");
                $("#btnImprimirReciboNotaReFacRe_fac").hide();
                $("#btnBuscarReclamoGeNotaReFacRe_fac").button("option", "disabled", true);
            },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (msg, datare) {
                            $("#mensajesRFI_Fac").html(msg);
                            if($("#txtHTipoReclamoProblemaReFacRe_fac").val()!==ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR) $("#btnImprimirReciboNotaReFacRe_fac").show();
                            //$("#ejecutarReFacRe_fac").button("option","disabled",false);
                            $("#mensajeGeNotaReFacRe_fac").html(msg);
                            $("#btnBuscarReclamoGeNotaReFacRe_fac").button("option", "disabled", false);
                        }, function (msg) {
                    $("#mensajeGeNotaReFacRe_fac").html(msg);
                    $("#ejecutarReFacRe_fac").button("option", "disabled", false);
                    $("#btnBuscarReclamoGeNotaReFacRe_fac").button("option", "disabled", false);
                }, function (msg) {
                    $("#mensajeGeNotaReFacRe_fac").html(msg);
                    $("#ejecutarReFacRe_fac").button("option", "disabled", false);
                    $("#btnBuscarReclamoGeNotaReFacRe_fac").button("option", "disabled", false);
                });
            },
            function () {
            },
            function () {
            }, true);

}
function verificarAntesEjecutar_RFI_Fac(){
    if ($("#txtHTipoReclamoProblemaReFacRe_fac").val() === ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR) {
        if (valch("#chkNoTieneSeparacionRecibos_GeNotaReFacRe_fac")) {
            $("#dialog-sinSepararRecibosCA_NotaReFacRe_fac").dialog("open");
        } else {
            if (tieneRecibosCASeleccionadoGeNotaReFacRe_fac()) {
                $("#dialog-separarRecibosCA_NotaReFacRe_fac").dialog("open");
            } else {
                setMensaje("#mensajeGeNotaReFacRe_fac", "DEBE SELECCIONAR POR LO MENOS UN RECIBO O SELECCIONAR LA CASILLA 'NO SE GENERAR\xC1 TRASLADO DE DEUDA A NUEVO SUMINISTRO'", 3);
            }
        }

    } else {
        var numRecibos = $("#listGeNotaReFacRe_fac").jqGrid('getGridParam', 'data').length;
        if(numRecibos > 0){
            $("#dialog-refacturar_importes_NotaReFacRe_fac").dialog("open");
        }else{        
            setMensaje("#mensajeGeNotaReFacRe_fac","NO HAY RECIBOS QUE REFACTURAR", 3);
        }
    }
}

function verificarTipoReclamo_RFI_Fac(data) {
    $("#txtHTipoReclamoProblemaReFacRe_fac").val(data.idTipoReclamoProblema.toString());
    $("#tabsGeNotaReFacRe_fac").tabs({disabled: []});
    if (data.idTipoReclamoProblema.toString() === ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR) {
        console.log("ES CA");
        $("#tabsGeNotaReFacRe_fac").tabs("option", "selected", 1);
        $("#tabsGeNotaReFacRe_fac").tabs({disabled: [0]});
    } else {
        console.log("NO ES CA");
        $("#tabsGeNotaReFacRe_fac").tabs("option", "selected", 0);
        $("#tabsGeNotaReFacRe_fac").tabs({disabled: [1]});
    }
}

function crearTablaRecibosConsumoAtribuible_RFI_Fac() {
    var c = ['id', 'preferencia', 'Recibo Fact.', 'Nota', 'Estado', 'Periodo', 'Fecha Venc.', 'Monto', 'Monto Pend.', 'VolumenFacturado', '&iquest;Pasar?'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            width: 100,
            align: 'center',
            sortable: false,
            hidden: true,
            key: true
        },
        {
            name: 'reciboPreferencia',
            index: 'reciboPreferencia',
            width: 100,
            align: 'center',
            sortable: false,
            hidden: true,
            key: true
        }, {
            name: 'reciboFact',
            index: 'reciboFact',
            width: 120,
            align: 'center',
            sortable: false
        }, {
            name: 'reciboNota',
            index: 'reciboNota',
            width: 100,
            align: 'center',
            sortable: false,
            hidden: true // NO SE VA A MOSTRAR EN LA TABLA POR QUE SOLO ENTRAN LOS RECIBOS DE FACTURACION  NO PAGAGADOS
        },
        {
            name: 'estado',
            index: 'estado',
            width: 150, //90
            align: 'center',
            sortable: false
        },
        {
            name: 'periodoFact',
            index: 'periodoFact',
            width: 100, //60
            align: 'center',
            sortable: false
        },
        {
            name: 'fechaVencimiento',
            index: 'fechaVencimiento',
            width: 100, //70
            align: 'center',
            sortable: false
        },
        {
            name: 'montoTotal',
            index: 'montoTotal',
            width: 90,
            align: 'right',
            sortable: false
        },
        {
            name: 'montoPendiente',
            index: 'montoPendiente',
            width: 80,
            align: 'right',
            sortable: false,
            hidden: true // NO SE VA A MOSTRAR EN LA TABLA POR QUE SOLO ENTRAN LOS RECIBOS DE FACTURACION  NO PAGAGADOS
        },
        {
            name: 'volumenFacturado',
            index: 'volumenFacturado',
            width: 80,
            align: 'right',
            sortable: false,
            hidden: true
        },
        {
            name: 'sel',
            index: 'sel',
            width: 50,
            align: 'center',
            editable: true,
            sortable: false,
            edittype: "checkbox",
            editoptions: {
                value: "SI:NO",
                dataEvents: [dataEventsChkJqgrid(tablaRecibosSepararCA_GeNotaReFacRe_fac, {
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
                        actualizarMontoRR_Mac();
                    })]
            }
        }];
    var data = [];
    var lastSel;
    jQuery(tablaRecibosSepararCA_GeNotaReFacRe_fac).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: '180px',
        width: 670,
        rowNum: 100000,
        //        rownumbers: true,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListRecibosRR_Mac",
        viewrecords: true,
        sortname: 'periodoFact',
        sortorder: 'desc',
        caption: "LISTADO DE RECIBOS",
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                jQuery(tablaRecibosSepararCA_GeNotaReFacRe_fac).saveRow(lastSel, true, 'clientArray');
                jQuery(tablaRecibosSepararCA_GeNotaReFacRe_fac).editRow(id, true);
            }
            lastSel = id
        },
        groupingView: {
            groupField: ['numAuto']
        },
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
    });
    $(tablaRecibosSepararCA_GeNotaReFacRe_fac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaRecibosSepararCA_GeNotaReFacRe_fac).setSelection(9, false);
    $(tablaRecibosSepararCA_GeNotaReFacRe_fac).resetSelection(9);
    $.addBtnImprimir(tablaRecibosSepararCA_GeNotaReFacRe_fac);
}

function tieneRecibosCASeleccionadoGeNotaReFacRe_fac() {
    var data = $(tablaRecibosSepararCA_GeNotaReFacRe_fac).getGridParam('data');
    var array = [];
    for (var i in data) {
        if (data[i].sel == "SI") {
            array.push(data[i].id);
        }
    }
    if (array.length > 0) {
        return true;
    } else {
        return false;
    }
}

function recibosSeleccionadosCAGeNotaReFacRe_fac() {
    var data = $(tablaRecibosSepararCA_GeNotaReFacRe_fac).getGridParam('data');
    var idsRecibos = "";
    for (var i in data) {
        if (data[i].sel == "SI") {
            if (idsRecibos === "") {
                idsRecibos = idsRecibos + data[i].id;
            } else {
                idsRecibos = idsRecibos + "," + data[i].id;
            }
        }
    }
    return idsRecibos;
}