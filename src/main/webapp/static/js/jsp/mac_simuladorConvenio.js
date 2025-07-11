function conservarSoloUnValorSCR_Mac(numero) {
    switch (numero) {
        case 1:
            if ($("#txtNumCuotasSCR_Mac").val().length > 0) {
                $("#txtCuotaFijaSCR_Mac").val("");
            }
            break;
        case 2:
            if ($("#txtCuotaFijaSCR_Mac").val().length > 0) {
                $("#txtNumCuotasSCR_Mac").val("");
            }
            break;
    }
}

function crearTablaSimulacionConvenio() {
    var c = ['id', 'NUM CUOTA', 'PERIODO', 'CAPITAL', 'INTERESES', 'MORA CALCULADA','MORA INCLUIDA','TOTAL CUOTA'];
    var cn = [
        {
            name: 'id',
            index: 'id',
            width: 1,
            align: 'center',
            sortable: false,
            hidden: true
        },
        {
            name: 'num_cuota',
            index: 'num_cuota',
            width: 100,
            align: 'center',
            sortable: true
        },
        {
            name: 'periodo',
            index: 'periodo',
            width: 100,
            align: 'center',
            sortable: false
        },
        {
            name: 'capital',
            index: 'capital',
            width: 100,
            align: 'center'
        },
        {
            name: 'intereses',
            index: 'intereses',
            width: 100,
            align: 'center'
        },
        {
            name: 'moraCalculada',
            index: 'moraCalculada',
            width: 160,
            align: 'center'
        },
        {
            name: 'moraIncluida',
            index: 'moraIncluida',
            width: 160,
            align: 'center'
        },
        {
            name: 'total_cuota',
            index: 'total_cuota',
            width: 150,
            align: 'center'
        }];

    jQuery("#tablaSimulacionConvenio").jqGrid({
        colNames: c,
        colModel: cn,
        width: 600,
        caption: 'RESULTADO DE SIMULACION DE CONVENIO',
        height: 'auto',
        sortname: 'id',
        sortorder: "asc",
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        pager: $("#ptablaSimulacionConvenio")
    });
    $("#tablaSimulacionConvenio").trigger('reloadGrid');
    $.addBtnImprimir("#tablaSimulacionConvenio");
}

function calcularSaldoAFinanciarSCR_Mac() {
    var monto = $.trim($("#txtMonto_SCR_Mac").val());
    var inicial = $.trim($("#txtMontoInicialSCR_Mac").val());
    if (monto != "" && inicial != "") {
        var resta = monto - inicial;
        $("#lblSaldoAFinanciarSCR_Mac").html(resta.toFixed(2));
        if (resta <= 0) {
            $("#mensaje_SCR_Mac").html("<span class='lbFracaso'>EL MONTO A NEGOCIAR DEBE SER MAYOR A CERO </span>");
            setTimeout(function () {
                $("#txtMonto_SCR_Mac").select();
                $("#txtMonto_SCR_Mac").focus();
                $("#txtMontoInicialSCR_Mac").val("");
            }, 200);
        }
        else {
            $("#lblNumCuotasSCR_Mac").html("POR GENERAR");
            $("#lblMontoCuotaSCR_Mac").html("POR GENERAR");
            $("#mensaje_SCR_Mac").html("<span class='lbinfo'></span>");
        }
    }
}

function after_ready_mac_simuladorCovenio(listaCategorias, tam, listaTipoConvenio) {
    $("#txtSuministro_SCR_Mac").focus();
    $("#btnObtenerImportesSCR_Mac").button();
    $("#btnLimpiarImportesSCR_Mac").button();
    $("#btnImprimirSimulacionConvenioSCR_Mac").button();
    $("#btnVerificarTipoConvenioSuministro_SC_MAC").button();

    saltoSiguiente("#txtSuministro_SCR_Mac", "#txtMonto_SCR_Mac");
//    saltoSiguiente("#txtIdTipoConvenio_SC_Mac", "#txtMonto_SCR_Mac");
//    saltoSiguiente("#btnVerificarTipoConvenioSuministro_SC_MAC", "#txtMonto_SCR_Mac");
    saltoSiguiente("#txtMonto_SCR_Mac", "#txtMontoInicialSCR_Mac");
    saltoSiguiente("#txtMontoInicialSCR_Mac", "#txtNumCuotasSCR_Mac");
    saltoSiguiente("#txtNumCuotasSCR_Mac", "#txtCuotaFijaSCR_Mac");
    saltoSiguiente("#txtCuotaFijaSCR_Mac", "#btnObtenerImportesSCR_Mac");

    estilizaBoton("#btnObtenerImportesSCR_Mac", BTN.GENERAR);
    estilizaBoton("#btnLimpiarImportesSCR_Mac", BTN.NUEVO);
    estilizaBoton("#btnImprimirSimulacionConvenioSCR_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerificarTipoConvenioSuministro_SC_MAC", BTN.BUSCAR);
    cargaDataAutoComp(listaCategorias, "#txtIdCategoriaSCR_Mac", "#txtDescCategoriaSCR_Mac", "#txtMontoInicialSCR_Mac");
    cargaDataAutoComp(listaTipoConvenio, "#txtIdTipoConvenio_SC_Mac", "#txtDescTipoConvenio_SC_Mac", "#btnVerificarTipoConvenioSuministro_SC_MAC", null, 1, '8010', null);
    crearTablaSimulacionConvenio();

    $("#btnObtenerImportesSCR_Mac").click(function () {
        var campos = [
            {
                id: "#txtMonto_SCR_Mac",
                descripcion: "MONTO"
            },
            {
                id: "#txtMontoInicialSCR_Mac",
                descripcion: "CUOTA_INICIAL"
            },
            {
                id: "#txtTasa_SCR_Mac",
                descripcion: "TASA"
            }
        ];
        var existeNumCuota = ($("#txtNumCuotasSCR_Mac").val() != "" ? true : false);
        var existeCuotaFija = ($("#txtCuotaFijaSCR_Mac").val() != "" ? true : false);
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length != 0) {
            $("#mensaje_SCR_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            if (existeNumCuota || existeCuotaFija) {
                $("#mensaje_SCR_Mac").html("<span class='lbinfo'>CALCULANDO CUOTAS</span>");
                calcularImportesConvenioSCR_Mac();
            } else {
                $("#txtNumCuotasSCR_Mac").focus();
                $("#mensaje_SCR_Mac").html("<span class='lbFracaso'> DEBE INGRESAR N&Uacute;MERO DE CUOTAS O CUOTA FIJA</span>");
            }
        }
    });
    $("#btnLimpiarImportesSCR_Mac").click(function () {
        $("#lblSaldoAFinanciarSCR_Mac").html("POR CALCULAR");
        $("#txtSuministro_SCR_Mac").val("");
        $("#txtMonto_SCR_Mac").val("");
        $("#txtMontoInicialSCR_Mac").val("");
        $("#txtNumCuotasSCR_Mac").val("");
        $("#txtCuotaFijaSCR_Mac").val("");
        limpiarDerechaSCR_Mac();
        limpiarDatosIntereMorarotioSCR_Mac();
        $("#txtSuministro_SCR_Mac").focus();
        adcoui("#btnImprimirSimulacionConvenioSCR_Mac", false);
    });
//    $("#lblTasaSCR_Mac").html(tam_tasaSCR_Mac);
    $("#txtTasa_SCR_Mac").val(tam_tasaSCR_Mac);
//    $("#txtTasa_SCR_Mac").val(0.00);
    adcoui("#btnImprimirSimulacionConvenioSCR_Mac", false);
    buscaEscogeSuministro({
        input: '#txtSuministro_SCR_Mac'
    });

    $("#txtSuministro_SCR_Mac").on("focus", function () {
        $("#txtSuministro_SCR_Mac").select();
    });
    $("#txtMonto_SCR_Mac").on("focus", function () {
        $("#txtMonto_SCR_Mac").select();
    });
    $("#txtMontoInicialSCR_Mac").on("focus", function () {
        $("#txtMontoInicialSCR_Mac").select();
    });
    $("#txtNumCuotasSCR_Mac").on("focus", function () {
        $("#txtNumCuotasSCR_Mac").select();
    });
    $("#txtCuotaFijaSCR_Mac").on("focus", function () {
        $("#txtCuotaFijaSCR_Mac").select();
    });
}

function limpiarDerechaSCR_Mac() {
    $("#lblMinInicialSCR_Mac").html("SIN ESPECIFICAR");
    $("#lblMaxCuotasSCR_Mac").html("SIN ESPECIFICAR");
    $("#lblNumCuotasSCR_Mac").html("POR GENERAR");
    $("#lblMontoCuotaSCR_Mac").html("POR GENERAR");
    $("#tablaSimulacionConvenio").clearGridData();
    $("#mensaje_SCR_Mac").html("<span class='lbinfo'>INGRESE LOS DATOS</span>");
}

function limpiarDatosIntereMorarotioSCR_Mac() {
    $("#lblMoraCalculadaSCR_Mac").html("");
    $("#lblMoraIncluidaSCR_Mac").html("");
}

function interesMoratorioSuministroSCR_Mac(data) {
    if(data.numSuministro != null || data.numSuministro != undefined) {
        $("#lblMoraCalculadaSCR_Mac").html(Number(data.montoInteresMoratorioCalculadoSuministro).toFixed(2));
        $("#lblMoraIncluidaSCR_Mac").html(Number(data.montoInteresMoratorioIncluidoSuministro).toFixed(2));
    }
}

function calcularImportesConvenioSCR_Mac() {
    var existeNumCuota = ($("#txtNumCuotasSCR_Mac").val() != "" ? true : false);
    var existeCuotaFija = ($("#txtCuotaFijaSCR_Mac").val() != "" ? true : false);
    var saldoAFinanciar = Number($("#lblSaldoAFinanciarSCR_Mac").html());
//    var tasa = Number($("#lblTasaSCR_Mac").html());
    var tasa = Number($("#txtTasa_SCR_Mac").val());
    if (existeNumCuota) {// CALCULA CUOTA FIJA
        var numCuotas = Number($("#txtNumCuotasSCR_Mac").val());
        var montoCuotas = Number(redondea(calcularCuotaFijaConvenio_SISGECO(saldoAFinanciar, Number(numCuotas), Number(tasa)), 2));//Number(saldo/numCuotas);
        $("#lblNumCuotasSCR_Mac").html(numCuotas);
        $("#lblMontoCuotaSCR_Mac").html(montoCuotas.toFixed(2));
        $("#txtCuotaFijaSCR_Mac").val("");
    } else if (existeCuotaFija) { //CALCULA NUMERO DE CUOTAS A PARTIR DE  CUOTA FIJA
        var cuotaFija = Number($("#txtCuotaFijaSCR_Mac").val());
        if (tasa > (Number(cuotaFija) / saldoAFinanciar)) {
            $("#mensaje_SCR_Mac").html("<span class='lbFracaso'>ERROR AL CALCULAR NUMERO DE CUOTAS</span>");
            limpiarDerechaSCR_Mac();
            limpiarDatosIntereMorarotioSCR_Mac();
            $("#txtNumCuotasSCR_Mac").focus();
        } else {
            $("#mensaje_SCR_Mac").html("<span class='lbinfo'></span>");
            var numCuotasCalcular = redondea(calcularNumCuotasConvenio_SISGECO(saldoAFinanciar, Number(cuotaFija), Number(tasa)), 2);
            $("#lblNumCuotasSCR_Mac").html(numCuotasCalcular);
            $("#txtNumCuotasSCR_Mac").val("");
            $("#lblMontoCuotaSCR_Mac").html(cuotaFija.toFixed(2));
        }
    }
    generarSimulacionCuotasConvenio(Number($("#txtMonto_SCR_Mac").val()), Number($("#txtMontoInicialSCR_Mac").val()), saldoAFinanciar, Number($("#lblNumCuotasSCR_Mac").html()), Number($("#lblMontoCuotaSCR_Mac").html()), tasa);
}

function generarSimulacionCuotasConvenio(monto, cuotaInicial, saldoFinanciar, numCuotas, cuotaFija, tasa) {
    ajaxGeneral("generarSimulacionCuotasConvenio.htm", {
        cuotaInicial: cuotaInicial,
        saldoFinanciar: saldoFinanciar,
        numCuotas: numCuotas,
        cuotaFija: cuotaFija,
        tasa: tasa,
        numInscripcion: $("#txtSuministro_SCR_Mac").val()
    }, function () {
        $("#tablaSimulacionConvenio").clearGridData();
        setMensaje("#mensaje_SCR_Mac", "GENERANDO SIMULACI&Oacute;N DE CUOTAS DE CONVENIO ", 1);
        adcoui("#btnImprimirSimulacionConvenioSCR_Mac", false);
        limpiarDatosIntereMorarotioSCR_Mac();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            setMensaje("#mensaje_SCR_Mac", mensaje, 1);
            var objetoSimulacion = JSON.parse(datare);
            $("#tablaSimulacionConvenio").setDataJQrid(objetoSimulacion.listaSimulacionConvenio);
            $("#tablaSimulacionConvenio").trigger('reloadGrid');
            adcoui("#btnImprimirSimulacionConvenioSCR_Mac", true);
            interesMoratorioSuministroSCR_Mac(objetoSimulacion);
        }, function (mensaje) {
            $("#mensaje_SCR_Mac").html(mensaje);
        }, function (mensaje) {
            $("#mensaje_SCR_Mac").html(mensaje);
        });
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensaje_SCR_Mac").html(mensaje);
    }, function () {
    });
}

//function cargarValoresTablaConvenio(monto, cuotaInicial, saldoFinanciar, numCuotas, cuotaFija, tasa) {
//    $("#tablaSimulacionConvenio").clearGridData();
//    var cuotas = [];
//    var sumaCapital = 0;
//    if (numCuotas > 0 && cuotaFija > 0) {
//        var fecha = new Date();
//        var cuota = new Object();
//        cuota.id = "000";
//        cuota.numCuota = "CUOTA INICIAL";
//        cuota.periodo = ("00" + (fecha.getMonth() + 1)).slice(-2) + "/" + fecha.getFullYear();
//        cuota.capital = cuotaInicial.toFixed(2);
//        cuota.intereses = 0;
//        cuota.totalCuota = cuotaInicial.toFixed(2);
//        cuotas.push(cuota);
//        fecha.setMonth(fecha.getMonth() + 1);
//        var capital = saldoFinanciar;
//        for (var i = 0; i < numCuotas; i++) {
//            var cuota = new Object();
//            cuota.id = ("000" + (i + 1)).slice(-3);
//            cuota.numCuota = "CUOTA " + (i + 1);
//            cuota.periodo = ("00" + (fecha.getMonth() + 1)).slice(-2) + "/" + fecha.getFullYear();
//            if (i == (numCuotas - 1)) { //si es la ultima
//                cuota.capital = Number(saldoFinanciar - sumaCapital).toFixed(2);
//                cuota.intereses = Number(capital * tasa).toFixed(2);
//                cuota.totalCuota = Number(Number(cuota.capital) + Number(cuota.intereses)).toFixed(2);
//            } else {
//                cuota.intereses = Number(capital * tasa).toFixed(2);
//                cuota.totalCuota = Number(cuotaFija).toFixed(2);
//                cuota.capital = Number(cuota.totalCuota - cuota.intereses).toFixed(2);
//            }
//            capital = capital - cuota.capital;
//            fecha.setMonth(fecha.getMonth() + 1);
//            cuotas.push(cuota);
//            sumaCapital += Number(cuota.capital);
//        }
//        adcoui("#btnImprimirSimulacionConvenioSCR_Mac", true);
//    } else {
//        adcoui("#btnImprimirSimulacionConvenioSCR_Mac", false);
//    }
//    $("#tablaSimulacionConvenio").setDataJQrid(cuotas);
//    $("#tablaSimulacionConvenio").trigger('reloadGrid');
//}

function imprimirSimulacionCuotasConvenio() {
    var suministro = $("#txtSuministro_SCR_Mac").val();
    var montoTotal = $("#txtMonto_SCR_Mac").val();
    var cuotaInicial = $("#txtMontoInicialSCR_Mac").val();
    var saldoFinanciar = $("#lblSaldoAFinanciarSCR_Mac").html();
    var numCuotas = $("#lblNumCuotasSCR_Mac").html();
    var cuotaFija = $("#lblMontoCuotaSCR_Mac").html();
    var tasa = Number($("#txtTasa_SCR_Mac").val());
    //var cuotas = JSON.stringify($("#tablaSimulacionConvenio").getGridParam('data'));
    $.download('imprimirSimulacionConvenio.htm', 'filename=reporte&format=pdf&suministro=' + suministro + '&montoTotal=' + montoTotal + '&cuotaInicial=' + cuotaInicial +
            "&saldoFinanciar=" + saldoFinanciar + "&numCuotas=" + numCuotas + "&cuotaFija=" + cuotaFija + "&tasa=" + tasa, "btnImprimirSimulacionConvenioSCR_Mac", "mensaje_SCR_Mac", "DESCARGANDO REPORTE...",
            //$.download('imprimirSimulacionConvenio.htm', 'filename=reporte&format=pdf&suministro=' + suministro + '&montoTotal=' + montoTotal + '&cuotas=' + encodeURIComponent(cuotas), "btnImprimirSimulacionConvenioSCR_Mac", "mensaje_SCR_Mac", "DESCARGANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL DESCARGAR REPORTE");
}

//function evaluarConvenioSC_Mac() {
//    var dataPost = {
//        numInscripcion: $("#txtSuministro_SCR_Mac").val(),
//        idTipoSolicitanteConvenio: 1
//    };
//    var exito = false;
//    var url = "verificarDisponibilidadConvenio.htm";
//    ajaxGeneral(url, dataPost, function () {
//        adcoui("#btnVerificarTipoConvenioSuministro_SC_MAC", false);
//        setMensaje("#mensaje_SCR_Mac", "VERIFICANDO DISPONIBILIDAD...", 1);
//    }, function (datar) {
//        ejecutarSuccessDefault(datar, function (mensaje, data) {
//            exito = true;
//            var datare = JSON.parse(data);
//            setMensaje("#mensaje_SCR_Mac", mensaje, 2);
//            asignarParametrosGCS_Mac(datare);
//            $("#lblMinInicialSCR_Mac").html(datare.cuotaInicialMinima);
//            console.log(datare.cuotaInicialMinima);
//            $("#lblMaxCuotasSCR_Mac").html(datare.numeroCuotasMaximo);
//            console.log(datare.numeroCuotasMaximo);
//        }, function (mensaje) {
//            setMensaje("#mensaje_SCR_Mac", mensaje, 3);
//        }, function (mensaje) {
//            setMensaje("#mensaje_SCR_Mac", mensaje, 4);
//        });
//    }, function (a, b, errorThrow) {
//        setMensaje("#mensaje_SCR_Mac", errorThrow, 4);
//    }, function () {
//        adcoui("#btnVerificarTipoConvenioSuministro_SC_MAC", true);
//    });
//}