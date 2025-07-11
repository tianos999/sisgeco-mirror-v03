function inicializar_sis_visorReciboFacturacion() {
    crearTablaVRF_Sis();
}

function crearTablaVRF_Sis() {
    jQuery("#listDetalleVRF_Sis").jqGrid({
        data: {},
        datatype: "local",
        height: "auto",
        url: "clientArray",
        width: '650',
        rowNum: 20,
        rowList: [20, 50],
        colNames: ['ID CONCEPTO', 'CONCEPTO', 'NO IMPONIBLE', 'IMPORTE'],
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        colModel: [
            {
                name: 'id_cargo',
                index: 'id_cargo',
                width: 15,
                align: 'center',
                sortable: false
            },
            {
                name: 'cargo',
                index: 'cargo',
                width: 60,
                align: 'center',
                key: true,
                sortable: false
            },
            {
                name: 'no_imponible',
                index: 'no_imponible',
                width: 20,
                align: 'center',
                sortable: false
            },
            {
                name: 'monto',
                index: 'monto',
                width: 20,
                align: 'center',
                sortable: false
            }
        ],
        pager: "#plistDetalleVRF_Sis",
        viewrecords: true,
        groupingView: {
            groupField: ['id_cargo']
        },
        caption: "Tabla del Detalle del Recibo"
    });
    $.addBtnImprimir("#listDetalleVRF_Sis");
}

function limpiarVRF_Sis() {
    $("#listDetalleVRF_Sis").clearGridData();
    $("#txtHCorRecFacVRF_Sis").val("");
    $("#txtHCodRecFacVRF_Sis").val("");
    $("#txtHNumInscripcionFacVRF_Sis").val("");
}

function transformarListaDetalleVRF_Sis(mydata) {
    console.log(mydata);
    for (var i in mydata) {
        if (mydata[i].imponible === false && mydata[i].detalle === true) {
            mydata[i].no_imponible = '<div align=right >' + eval(mydata[i].monto).toFixed(2) + '</div>';
            mydata[i].monto = '';
        } else {
            mydata[i].no_imponible = '';
            mydata[i].monto = '<div align=right >' + eval(mydata[i].monto).toFixed(2) + '</div>';
        }
        if (mydata[i].detalle === false) {
            mydata[i].cargo = '<div align=right ><b>' + mydata[i].cargo + '</b></div>';
            mydata[i].monto = '<div align=right ><b>' + mydata[i].monto + '</b></div>';
        } else {
            mydata[i].cargo = '<div align=left >' + mydata[i].cargo + '</div>';
        }
    }
    return mydata;
}

function llenarTablaVRF_Sis(mydata) {
    var codRecFac = $("#txtHCodRecFacVRF_Sis").val();
    var numInscripcion = $("#txtHNumInscripcionVRF_Sis").val();
    mydata = transformarListaDetalleVRF_Sis(mydata);
    $("#listDetalleVRF_Sis").jqGrid('setGridParam', {
        data: mydata
    });
    $("#listDetalleVRF_Sis").setCaption("Tabla del Detalle del Recibo: " + codRecFac + ", Suministro: " + numInscripcion);
    $("#listDetalleVRF_Sis").trigger('reloadGrid');
}

function obtenerReciboFacturacionVRF_Sis() {
    var corRecFac = $("#txtHCorRecFacVRF_Sis").val();
    ajaxGeneral("cargarDetalleRecibos_x_Suministros.htm", {
        id_corr_recfac: corRecFac
    },
    function() {
        setMensaje("#mensajeVRF_Sis", "OBTENIENDO RECIBO DE FACTURACI&Oacute;N", MSG.INFO);
        $("#txtVolumenAguaVRF_Sis").html("");
        $("#txtVolumenDesagueVRF_Sis").html("");
        $("#txtOrigenConsumoVRF_Sis").html("");
        $("#txtPeriodoReciboFacturacionVRF_Sis").html("");
        $("#txtFechaEmisionVRF_Sis").html("");
        $("#txtFechaVencimientoVRF_Sis").html("");
        $("#listDetalleVRF_Sis").clearGridData();
        $("#listDetalleVRF_Sis").trigger('reloadGrid');
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(msg, data) {
                    var mydata = JSON.parse(data);
                    $("#txtVolumenAguaVRF_Sis").html(mydata.volumenAgua);
                    $("#txtVolumenDesagueVRF_Sis").html(mydata.volumenDesague);
                    $("#txtOrigenConsumoVRF_Sis").html(mydata.origenConsumo);
                    $("#txtPeriodoReciboFacturacionVRF_Sis").html(mydata.periodoReciboFacturacion);
                    $("#txtFechaEmisionVRF_Sis").html(mydata.fechaEmision);
                    $("#txtFechaVencimientoVRF_Sis").html(mydata.fechaVencimiento);
                    llenarTablaVRF_Sis(mydata.detalleCargos);
                    setMensaje("#mensajeVRF_Sis", msg, MSG.INFO2);
                },
                function(msg) {
                    setMensaje("#mensajeVRF_Sis", msg, MSG.FRACASO);
                }, function(msg) {
            setMensaje("#mensajeVRF_Sis", msg, MSG.FRACASO);
        });
    }, function() {
        setMensaje("#mensajeVRF_Sis", msg, MSG.FRACASO);
    }, function() {

    }, false);
}