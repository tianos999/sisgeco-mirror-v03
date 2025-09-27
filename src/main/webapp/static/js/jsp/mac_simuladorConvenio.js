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
    $("#txtTasa_SCR_Mac").val(tam_tasaSCR_Mac);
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

function imprimirSimulacionCuotasConvenio() {
    var suministro = $("#txtSuministro_SCR_Mac").val();
    var montoTotal = $("#txtMonto_SCR_Mac").val();
    var cuotaInicial = $("#txtMontoInicialSCR_Mac").val();
    var saldoFinanciar = $("#lblSaldoAFinanciarSCR_Mac").html();
    var numCuotas = $("#lblNumCuotasSCR_Mac").html();
    var cuotaFija = $("#lblMontoCuotaSCR_Mac").html();
    var tasa = Number($("#txtTasa_SCR_Mac").val());
    $.download('imprimirSimulacionConvenio.htm', 'filename=reporte&format=pdf&suministro=' + suministro + '&montoTotal=' + montoTotal + '&cuotaInicial=' + cuotaInicial +
            "&saldoFinanciar=" + saldoFinanciar + "&numCuotas=" + numCuotas + "&cuotaFija=" + cuotaFija + "&tasa=" + tasa, "btnImprimirSimulacionConvenioSCR_Mac", "mensaje_SCR_Mac", "DESCARGANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL DESCARGAR REPORTE");
}
