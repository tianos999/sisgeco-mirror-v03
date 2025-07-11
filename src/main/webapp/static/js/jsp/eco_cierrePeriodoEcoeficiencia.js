var periodo = null;

function inicializar_eco_mantenimientoPeriodoEcoeficiencia() {
    crearTablaPeriodoEcoeficiencia_ECO("#tablaPeriodoEcoeficiencia", "#ptablaPeriodoEcoeficiencia");
    cargarPeriodosEcoeficiencia();
    crearDialogMensajeConfirmacion("#dialog-ConfirmarCerrarPeriodoCPE_ECO", null, function () {
        RegistrarCierrePeriodoEcoeficiencia(periodo);
    }, null, "&#191;DESEA CERRAR EL PERIODO?");
}
function crearTablaPeriodoEcoeficiencia_ECO(tabla, pie) {
    var c = ['id', 'PERIODO', 'ESTADO'];
    var cm = [
        {
            name: 'idCorrPeriodoEcoeficiencia',
            index: 'idCorrPeriodoEcoeficiencia',
            width: 2,
            align: 'center',
            hidden: true
        },
        {
            name: 'periodo',
            index: 'periodo',
            width: 2,
            align: 'center',
            search: true
        },
        {
            name: 'flagCerrado',
            index: 'flagCerrado',
            width: 1,
            align: 'center',
            search: false
        }
    ];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 370,
        caption: 'PERIODOS',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 12,
        rowList: [12, 24, 36],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}

function cargarPeriodosEcoeficiencia() {
    ajaxGeneral("obtenerPeriodosEcoeficiencia.htm", "", function () {
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            exito = true;
            var datos = JSON.parse(data);
            for (var i in datos) {
                datos[i].periodo = datos[i].idPeriodoMes + "/" + datos[i].idPeriodoAnio;
                if (datos[i].flagCerrado) {
                    datos[i].flagCerrado = "CERRADO";
                } else {
                    datos[i].flagCerrado = "<input type=\u0027button\u0027 id=\u0027btnCerrarPeriodo" + i + "\u0027 class=\u0027btnTr\u0027 " + "onclick=\u0027confirmarCierrePeriodoEcoeficiencia(" + datos[i].idCorrPeriodoEcoeficiencia + ")\u0027 " + "value=\u0027CERRAR\u0027>";
                }
            }
            console.log(JSON.parse(data));
            $("#tablaPeriodoEcoeficiencia").clearGridData();
            $("#tablaPeriodoEcoeficiencia").setDataJQrid(datos);
            $("#tablaPeriodoEcoeficiencia").trigger('reloadGrid');
        }, function (msg) {
        });
    }, null, function () {

    });
}

function confirmarCierrePeriodoEcoeficiencia(idPeriodo) {
    periodo = idPeriodo;
    $("#dialog-ConfirmarCerrarPeriodoCPE_ECO").dialog("open");
}

function RegistrarCierrePeriodoEcoeficiencia(idPeriodo) {
    var data = {
        id_corr_ficha_ecoeficiencia: idPeriodo
    };
    ajaxGeneral("registrarCierrePeriodoEcoeficiencia.htm", data, function () {
        $("#mensajeCPE_ECO").html("<span class='lbinfo'>CERRANDO PERIODO ESPERE POR FAVOR...</span>");
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeCPE_ECO").html(msg);
            actualizarTablePeriodoEcoeficiencia(idPeriodo);
            gotoHead();
        }, function (msg) {
            $("#mensajeCPE_ECO").html(msg);
            // gotoHead();
        }, function (msg) {
            $("#mensajeCPE_ECO").html(msg);
            //gotoHead()
        });
    }, function () {}, function () {});
}

function actualizarTablePeriodoEcoeficiencia(idPeriodo) {
    var datos = $("#tablaPeriodoEcoeficiencia").getRowData();
    for (var i in datos) {
        if (datos[i].idCorrPeriodoEcoeficiencia == idPeriodo) {
            datos[i].flagCerrado = "CERRADO";
        }
    }
    $("#tablaPeriodoEcoeficiencia").clearGridData();
    $("#tablaPeriodoEcoeficiencia").setDataJQrid(datos);
    $("#tablaPeriodoEcoeficiencia").trigger('reloadGrid');
}