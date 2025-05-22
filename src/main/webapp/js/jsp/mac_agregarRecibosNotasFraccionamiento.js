var tablaARNF_Mac = "#listARNF_Mac";
var tablaListaConvenioARNF_Mac = "#listaConvenioARNF_Mac";
var facturacionServiciosDone_ARNF_Mac;
var V_TAM_CONV_BD_ARNF_Mac;
var V_TAM_CONV_CONSIDERAR_ARNF_Mac;
var continuarRefARNF_Mac;
var ultimoSuministroFacturado_ARNF_Mac;
function inicializar_mac_agregarRecibosNotasFraccionamiento(listas, TAM, numInscripcion, tipoSolicitante) {
    crearComponentesARNF_Mac(listas);
    asignarEventosARNF_Mac();
    iniciarARNF_Mac(TAM);
    refrescarARNF_Mac(numInscripcion);
}

function crearComponentesARNF_Mac(listas) {
    $("#btnConsultarARNF_Mac").button();
    $("#btnObtenerImportesARNF_Mac").button();
    $("#btnRegistrarARNF_Mac").button();
    $("#btnDescargarARNF_Mac").button();
    $("#btnFacturarServiciosARNF_Mac").button();

    estilizaBoton("#btnConsultarARNF_Mac", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarARNF_Mac", BTN.GUARDAR);
    estilizaBoton("#btnObtenerImportesARNF_Mac", BTN.GENERAR);
    estilizaBoton("#btnDescargarARNF_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnFacturarServiciosARNF_Mac", BTN.GENERAR);
    saltoSiguiente("#txtNombresSoliARNF_Mac", "#txtApePatSoliARNF_Mac");
    saltoSiguiente("#txtApePatSoliARNF_Mac", "#txtApeMatSoliARNF_Mac");
    saltoSiguiente("#txtApeMatSoliARNF_Mac", "#txtTelCellSoliARNF_Mac");
    saltoSiguiente("#txtTelCellSoliARNF_Mac", "#txtTelFijoSoliARNF_Mac");
    saltoSiguiente("#txtTelFijoSoliARNF_Mac", "#txtIdTipoFiliacionSoliARNF_Mac");
    saltoSiguiente("#txtRazSocialSoliARNF_Mac", "#txtTelCellSoliARNF_Mac");
    saltoSiguiente("#txtOtroTipoFiliacionSoliARNF_Mac", "#txtMotivoARNF_Mac");
    saltoSiguiente("#txtMotivoARNF_Mac", "#txtCantCuotasARNF_Mac");
    $('#tabsGeneConveARNF_Mac').crearTabs({
        selects: [{
                index: 1,
                input: "#txtIdCategoriaARNF_Mac"
            }]
    });
    crearDialogosARNF_Mac();
    crearTablaARNF_Mac();
}

function crearDialogosARNF_Mac() {
    crearDialogMensajeConfirmacion("#dialog-agregarRecibosFraccionamientoARNF_Mac", null, function () {
        agregarRecibosFraccionamientoARNF_Mac();
        $("#dialog-agregarRecibosFraccionamientoARNF_Mac").dialog("close");
    }, null, "&#191; SEGURO QUE DESEA AGREGAR RECIBOS Y/O NOTAS AL FRACCIONAMIENTO?");
}

function obtenerDataAEnviarARNF_Mac() {
    var dataToJSON = {
        numInscripcion: $("#txtHNumInscripcionARNF_Mac").html(),
        idsRec: JSON.stringify(getSelRecARNF_Mac()),
        numFraccionamiento: $("#txtHNumFraccionamientoARNF_Mac").html(),
        nuevoNumeroCuotas: $("#txtNumCuotasARNF_Mac").val()
    };
    return dataToJSON;
}

function getSelRecARNF_Mac() {
    var data = $(tablaARNF_Mac).getGridParam('data');
    var idsRecFac = [];
    var idsRecNota = [];
    var idsRecCol = [];
    var idsRecNotaCobranza = [];
    for (var i in data) {
        if (data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.RECIBO_FACTURACION) {
            idsRecFac.push(data[i].id);
        }
        if (data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.NOTA) {
            idsRecNota.push(data[i].id);
        }
        if (data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.RECIBO_COLATERAL) {
            idsRecCol.push(data[i].id);
        }
        if (data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.NOTA_COBRANZA) {
            idsRecNotaCobranza.push(data[i].id);
        }
    }
    return {
        idsRecFac: idsRecFac,
        idsRecNota: idsRecNota,
        idsRecCol: idsRecCol,
        idsRecNotaCobranza: idsRecNotaCobranza
    };
}

function agregarRecibosFraccionamientoARNF_Mac() {
    var dataPost = obtenerDataAEnviarARNF_Mac();
    //metodo que agrega los recibos al fraccionamiento
    
    ajaxGeneral("agregandoReciboNotasAFraccionamientoPorDU.htm", dataPost, function () {
        setMensaje("#mensajeARNF_Mac", "AGREGANDO RECIBO Y/O NOTAS A FRACCIONAMIENTOI POR DU. ESPERE POR FAVOR ...", 1);
        adcoui("#btnRegistrarARNF_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            setMensaje("#mensajeARNF_Mac", mensaje, 2);
            $("#txtHNumFraccionamientoARNF_Mac").html(data);
            $("#txtHHNumConvenioARNF_Mac").val(data);
            adcoui("#btnDescargarARNF_Mac", true);
        }, function (mensaje) {
            setMensaje("#mensajeARNF_Mac", mensaje, 3);
            adcoui("#btnRegistrarARNF_Mac", true);
        }, function (mensaje) {
            setMensaje("#mensajeARNF_Mac", mensaje, 3);
            adcoui("#btnRegistrarARNF_Mac", true);
        });
    }, function (a, b, error) {
        setMensaje("#mensajeARNF_Mac", error, 4);
        adcoui("#btnRegistrarARNF_Mac", true);
    }, function () {
    });
}

function asignarEventosARNF_Mac() {
    saltoSiguiente("#txtNumInscripcionARNF_Mac", "#btnConsultarARNF_Mac", 'num');

    //registrar
    $("#btnRegistrarARNF_Mac").click(function () {
        verificarDatosARNF_Mac();
    });
    //consultar
    $("#btnConsultarARNF_Mac").click(function () {
       validar_campos_para_obtener_RecibosNotas();
    });

    //descargar
    $("#btnDescargarARNF_Mac").click(function () {
        var numConvenio = $("#txtHHNumConvenioARNF_Mac").val();
        $.download('GenerarRepMacConvenio.htm', 'filename=reporte&format=pdf&idCorrConvenio=' + numConvenio + '&idTipoConvenio=' + TIPO_CONVENIO.POR_DECRETO_URGENCIA, "btnDescargarARNF_Mac", "mensajeARNF_Mac", "GENERANDO REPORTE CONVENIO",
                "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });

}

function verificarDatosARNF_Mac() {
    setMensaje("#mensajeARNF_Mac", "", MSG.INFO, true);
    var campos = [
        {
            id: "#txtNumCuotasARNF_Mac",
            descripcion: "N&Uacute;MERO_DE_CUOTAS"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeARNF_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        $("#txtNumCuotasARNF_Mac").focus();
        return;
    }
    var cantidadCuotas = Number($("#txtNumCuotasARNF_Mac").val());
    var cantidadMaximaCuotasAElegir = Number($("#txtHHNumCuotasARNF_Mac").val());
    var numCuotasPendientes = Number($("#txtHHNumCuotasPendientesARNF_Mac").val());
    if (cantidadCuotas < numCuotasPendientes) {
        setMensaje("#mensajeARNF_Mac", "CANTIDAD DE CUOTAS NO DEBE SER MENOR QUE "+numCuotasPendientes+". DEBIDO A QUE ESA ES LA CANTIDAD DE CUOTAS PENDIENTES ACTUAL.", MSG.FRACASO, true);
        $("#txtNumCuotasARNF_Mac").focus();
        return;
    }
    if(cantidadCuotas > cantidadMaximaCuotasAElegir) {
        setMensaje("#mensajeARNF_Mac", "CANTIDAD DE CUOTAS NO DEBE SER MAYOR QUE "+cantidadMaximaCuotasAElegir, MSG.FRACASO, true);
        $("#txtNumCuotasARNF_Mac").focus();
        return;
    }
    $("#dialog-agregarRecibosFraccionamientoARNF_Mac").dialog("open");
}


function validar_campos_para_obtener_RecibosNotas() {
    var eval = evaluarCamposVacios([
        {
            id: "#txtNumInscripcionARNF_Mac",
            descripcion: "N&Uacute;MERO_DE_INSCRIPCI&Oacute;N"
        }
    ]);
    if (eval.length !== 0) {
        setMensaje("#mensajeARNF_Mac", "FALTAN CAMPOS: " + eval, MSG.FRACASO);
        return;
    }
    if ($.trim($("#btnConsultarARNF_Mac").attr("value")) === "NUEVO") {
        adcoui("#btnRegistrarARNF_Mac", false);
        adcoui("#btnDescargarARNF_Mac", false);
        $("#btnConsultarARNF_Mac").button({
            label: "CONSULTAR"
        });
        $("#btnConsultarARNF_Mac").attr("value", "CONSULTAR");
            limpiarValoresARNF_Mac();
        //  limpiarDatosParametrosARNF_Mac();
        setMensaje("#mensajeARNF_Mac", "", MSG.INFO);
        $("#txtNumInscripcionARNF_Mac").val("");
        $("#txtNumInscripcionARNF_Mac").focus();
        adco("#txtNumInscripcionARNF_Mac", true);
        adco("#txtNumCuotasARNF_Mac", false);
        return;
    } else {
        adco("#txtNumInscripcionARNF_Mac", false);
        adco("#txtNumCuotasARNF_Mac", true);
        var numInscripcion = $("#txtNumInscripcionARNF_Mac").val();
        $("#btnConsultarARNF_Mac").button({
            label: "NUEVO"
        });
        $("#btnConsultarARNF_Mac").attr("value", "NUEVO");
        consultarRecibosNotasARNF_Mac(numInscripcion);
    }
}


//traer la data para llenar la tabla de recibos y los datos del suministro
function consultarRecibosNotasARNF_Mac(numInscripcion) {
    var dataPost = {
        numInscripcion: numInscripcion
    };
    var url = "evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU.htm";
    ajaxGeneral(url, dataPost, function () {
        adcoui("#btnConsultarARNF_Mac", false);
        adcoui("#btnRegistrarARNF_Mac", false);
        $("#lblOtroTipoCalidadSoliARNF_Mac").hide();
        setMensaje("#mensajeARNF_Mac", "VERIFICANDO RECIBOS DISPONIBLES...", MSG.INFO);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            setMensaje("#mensajeARNF_Mac", mensaje, MSG.INFO2);
            var dat = JSON.parse(data);
            var listaReciboFacturacion = dat.listaReciboFacturacion;
            llenarCabeceraARNF_Mac(dat);
            llenarTablas_ARNF_Mac(listaReciboFacturacion);
            adcoui("#btnRegistrarARNF_Mac", true);
            adcoui("#btnObtenerImportesARNF_Mac", true);

        }, function (mensaje) {
            setMensaje("#mensajeARNF_Mac", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeARNF_Mac", mensaje, MSG.EXCEPTION);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeARNF_Mac", errorThrow, MSG.EXCEPTION);
    }, function () {
        adcoui("#btnConsultarARNF_Mac", true);
        $("#txtNumInscripcionARNF_Mac").focus();
    });
}

function llenarTablas_ARNF_Mac(recibos) {
    /*Tabla de Recibos*/
    for (var i in recibos) {
        recibos[i].id = recibos[i].idCorrRecFac;
        recibos[i].montoTotal = Number(recibos[i].montoTotal).toFixed(2);
        recibos[i].montoPendiente = Number(recibos[i].montoPendiente).toFixed(2);
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].periodoFact = recibos[i].anioFacturacion + "-" + (recibos[i].mesFacturacion < 10 ? "0" + recibos[i].mesFacturacion : recibos[i].mesFacturacion);
    }
    var cant = recibos.length - 1;
    
    $(tablaARNF_Mac).setDataJQrid(recibos);
    $(tablaARNF_Mac).setSelection(cant, true);

   
}


function llenarCabeceraARNF_Mac(datos) {
    var cliente = datos.cliente;
    var suministro=datos.suministroHeader;
    $("#txtHNumInscripcionARNF_Mac").html(suministro.numInscripcion);
    $("#txtHDescTipoSolicitanteARNF_Mac").html(cliente.apellidoPaterno+" "+cliente.apellidoMaterno+" "+cliente.nombreCliente);
    $("#txtHNumFraccionamientoARNF_Mac").html(datos.idCorrFraccionamientoAgregarRecibos);
    $("#txtHNombreARNF_Mac").html(suministro.nombreCliente);
    $("#txtHCodCatARNF_Mac").html(suministro.codCatastral);
    $("#txtMontoAConvenirARNF_Mac").html(datos.totalDeuda);
    $("#txtHDirARNF_Mac").html(suministro.direccionPredio);
    $("#txtNumCuotasARNF_Mac").val(datos.cuotasMaximasAGenerar);
    $("#txtHHNumCuotasARNF_Mac").val(datos.cuotasMaximasAGenerar);
    $("#txtHHNumCuotasPendientesARNF_Mac").val(datos.numCuotasPendientesFraccionamiento);
}


function limpiarValoresARNF_Mac() {
    $(".clDatCabecera_ARNF_Mac").html("");
    $(tablaARNF_Mac).clearGridData();
    $("#txtMontoAConvenirARNF_Mac").html("0.00");
    $("#txtNumCuotasARNF_Mac").val("");
    $("#txtHHNumCuotasARNF_Mac").val("");
    $("#txtHHNumCuotasPendientesARNF_Mac").val("");
    setMensaje("#mensajeARNF_Mac", "INGRESE SUMINISTRO", 1);
}
function iniciarARNF_Mac(TAM) {
    adcoui("#btnRegistrarARNF_Mac", false);
    adcoui("#btnDescargarARNF_Mac", false);
    adcoui("#btnObtenerImportesARNF_Mac", false);
    adcoui("#btnConsultarARNF_Mac", true);
    adco("#txtNumCuotasARNF_Mac", false);
    $("#txtNumInscripcionARNF_Mac").val("");
    $("#txtDescTipoConvenioARNF_Mac").val("");
    $("#txtIdTipoSolicitanteARNF_Mac").val("");
    $("#txtDescTipoSolicitanteARNF_Mac").val("");

    $("#txtHHNumConvenioARNF_Mac").val("");
    $(tablaARNF_Mac).clearGridData();
    gotoHead();
    V_TAM_CONV_BD_ARNF_Mac = TAM;
    setMensaje("#mensajeARNF_Mac", "INGRESE NUMERO DE INSCRIPCION", 1);
    $("#txtNumInscripcionARNF_Mac").focus();
    //La variable debe iniciar nuevamente en false
    continuarRefARNF_Mac = false;
}

function crearTablaARNF_Mac() {
    var c = ['id', 'preferencia', 'Recibo', 'Tipo Documento', 'Estado', 'Periodo', 'Fecha Venc.', 'Monto', 'Monto Pend.'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            width: 100,
            align: 'center',
            sortable: false,
            hidden: true,
            sortype: 'int',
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
            name: 'codigoRecibo',
            index: 'codigoRecibo',
            width: 100,
            align: 'center',
            sortable: false
        }, {
            name: 'descTipoDocumentoSustentoT',
            index: 'descTipoDocumentoSustentoT',
            width: 70,
            align: 'center',
            sortable: false
        },
        {
            name: 'estado',
            index: 'estado',
            width: 170,
            align: 'left',
            sortable: false
        },
        {
            name: 'periodoFact',
            index: 'periodoFact',
            width: 60,
            align: 'center',
            sortable: false
        },
        {
            name: 'fechaVencimiento',
            index: 'fechaVencimiento',
            width: 70,
            align: 'center',
            sortable: false
        },
        {
            name: 'montoTotal',
            index: 'montoTotal',
            width: 80,
            align: 'right',
            sortable: false
        },
        {
            name: 'montoPendiente',
            index: 'montoPendiente',
            width: 80,
            align: 'right',
            sortable: false
        }];
    var data = [];
    jQuery(tablaARNF_Mac).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: 'auto',
        width: 685,
        rowNum: 100000,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListARNF_Mac",
        viewrecords: true,
        sortname: 'periodoFact',
        sortorder: 'asc',
        caption: "LISTADO DE RECIBOS",
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
    });
    $(tablaARNF_Mac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaARNF_Mac).setSelection(9, false);
    $(tablaARNF_Mac).resetSelection(9);
    $.addBtnImprimir(tablaARNF_Mac);
    $("#gbox_listARNF_Mac").addClass("centro");
}


function refrescarARNF_Mac(numInscripcion) {
    if ($.trim(numInscripcion) !== '' ) {
        $("#txtNumInscripcionARNF_Mac").val(numInscripcion);
        $("#btnConsultarARNF_Mac").click();
        $("#tabsGeneConveARNF_Mac").tabs({
            selected: 1
        });
        $("#btnConsultarARNF_Mac").focus();
    } else {
        console.log("numInscripcion y/o tipoSolicitante vacios");
    }
}