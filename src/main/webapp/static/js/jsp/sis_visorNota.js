function inicializar_sis_visorNota() {
    crearTablaVNOTA_Sis();
    crearComponentesVNOTA_Sis();
}
function crearComponentesVNOTA_Sis(){
    $("#btnVerDuplicadoNotaVNOTA_Sis").button();
    estilizaBoton("#btnVerDuplicadoNotaVNOTA_Sis", BTN.IMPRIMIR);
    $("#btnVerDuplicadoNotaVNOTA_Sis").click(function () {
        var idCorrTbNota =$("#txtHCorRecFacVNOTA_Sis").val();
        $.download_PDF_PRINTER('GenerarRep_Fact_Nota.htm', 'filename=DuplicadoNota&format=pdf&duplicado=true&id_corr_nota=' + idCorrTbNota, "btnVerDuplicadoNotaVNOTA_Sis", "mensajeVNOTA_Sis", "GENERANDO NOTA", "NOTA CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR NOTA");
    });
}
function crearTablaVNOTA_Sis() {
    jQuery("#listDetalleVNOTA_Sis").jqGrid({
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
        pager: "#plistDetalleVNOTA_Sis",
        viewrecords: true,
        groupingView: {
            groupField: ['id_cargo']
        },
        caption: "Tabla del Detalle del Recibo"
    });
    $.addBtnImprimir("#listDetalleVNOTA_Sis");
}

function limpiarVNOTA_Sis() {
    $("#listDetalleVNOTA_Sis").clearGridData();
    $("#txtHCorRecFacVNOTA_Sis").val("");
    $("#txtHCodRecFacVNOTA_Sis").val("");
    $("#txtHNumInscripcionFacVNOTA_Sis").val("");
}

function transformarListaDetalleVNOTA_Sis(mydata) {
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

function llenarTablaVNOTA_Sis(mydata) {
    var codRecFac = $("#txtHCodRecFacVNOTA_Sis").val();
    var numInscripcion = $("#txtHNumInscripcionVNOTA_Sis").val();
    mydata = transformarListaDetalleVNOTA_Sis(mydata);
    $("#listDetalleVNOTA_Sis").jqGrid('setGridParam', {
        data: mydata
    });
    $("#listDetalleVNOTA_Sis").setCaption("Tabla del Detalle de Nota: " + codRecFac + ", Suministro: " + numInscripcion);
    $("#listDetalleVNOTA_Sis").trigger('reloadGrid');
}

function obtenerVNOTA_Sis() {
    var idCorrTbNota = $("#txtHCorRecFacVNOTA_Sis").val();
    ajaxGeneral("cargarDetalleNota_x_idCorrTbNota.htm", {
        idCorrTbNota: idCorrTbNota
    },
    function() {
        setMensaje("#mensajeVNOTA_Sis", "OBTENIENDO NOTA", MSG.INFO);
        $("#txtVolumenAguaVNOTA_Sis").html("");
        $("#txtVolumenDesagueVNOTA_Sis").html("");
        $("#txtOrigenConsumoVNOTA_Sis").html("");
        $("#txtNumReciboFacturacionVNOTA_Sis").html("");
        $("#txtPeriodoReciboFacturacionVNOTA_Sis").html("");
        $("#txtVolumenRebajadoAguaVNOTA_Sis").html("");
        $("#txtVolumenRebajadoDesagueVNOTA_Sis").html("");
        $("#listDetalleVNOTA_Sis").clearGridData();
        $("#listDetalleVNOTA_Sis").trigger('reloadGrid');
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(msg, data) {
                    var mydata = JSON.parse(data);
                    $("#txtVolumenAguaVNOTA_Sis").html(mydata.volumenAgua);
                    $("#txtVolumenDesagueVNOTA_Sis").html(mydata.volumenDesague);
                    $("#txtOrigenConsumoVNOTA_Sis").html(mydata.origenConsumo);
                    $("#txtNumReciboFacturacionVNOTA_Sis").html(mydata.numeroReciboFacturacion);
                    $("#txtPeriodoReciboFacturacionVNOTA_Sis").html(mydata.periodoReciboFacturacion);
                    $("#txtVolumenRebajadoAguaVNOTA_Sis").html(mydata.volumenAguaRebajado);
                    $("#txtVolumenRebajadoDesagueVNOTA_Sis").html(mydata.volumenDesagueRebajado);
                    llenarTablaVNOTA_Sis(mydata.detalleCargos);
                    setMensaje("#mensajeVNOTA_Sis", msg, MSG.INFO2);
                },
                function(msg) {
                    setMensaje("#mensajeVNOTA_Sis", msg, MSG.FRACASO);
                }, function(msg) {
            setMensaje("#mensajeVNOTA_Sis", msg, MSG.FRACASO);
        });
    }, function() {
        setMensaje("#mensajeVNOTA_Sis", msg, MSG.FRACASO);
    }, function() {

    }, false);
}