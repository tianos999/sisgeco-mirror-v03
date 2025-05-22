function inicializar_sis_visorNotaCobranza() {
    crearTablaVNOTACOBRANZA_Sis();
    crearComponentesVNOTACOBRANZA_Sis();
}
function crearComponentesVNOTACOBRANZA_Sis(){
}
function crearTablaVNOTACOBRANZA_Sis() {
    jQuery("#listDetalleVNOTACOBRANZA_Sis").jqGrid({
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
        pager: "#plistDetalleVNOTACOBRANZA_Sis",
        viewrecords: true,
        groupingView: {
            groupField: ['id_cargo']
        },
        caption: "Tabla del Detalle del Recibo"
    });
    $.addBtnImprimir("#listDetalleVNOTACOBRANZA_Sis");
}

function limpiarVNOTACOBRANZA_Sis() {
    $("#listDetalleVNOTACOBRANZA_Sis").clearGridData();
    $("#txtHCorRecFacVNOTACOBRANZA_Sis").val("");
    $("#txtHCodRecFacVNOTACOBRANZA_Sis").val("");
    $("#txtHNumInscripcionFacVNOTACOBRANZA_Sis").val("");
}

function transformarListaDetalleVNOTACOBRANZA_Sis(mydata) {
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

function llenarTablaVNOTACOBRANZA_Sis(mydata) {
    var codRecFac = $("#txtHCodRecFacVNOTACOBRANZA_Sis").val();
    var numInscripcion = $("#txtHNumInscripcionVNOTACOBRANZA_Sis").val();
    mydata = transformarListaDetalleVNOTACOBRANZA_Sis(mydata);
    $("#listDetalleVNOTACOBRANZA_Sis").jqGrid('setGridParam', {
        data: mydata
    });
    $("#listDetalleVNOTACOBRANZA_Sis").setCaption("Tabla del Detalle de Nota: " + codRecFac + ", Suministro: " + numInscripcion);
    $("#listDetalleVNOTACOBRANZA_Sis").trigger('reloadGrid');
}

function obtenerVNOTACOBRANZA_Sis() {
    var idCorrTbNotaCobranza = $("#txtHCorRecFacVNOTACOBRANZA_Sis").val();
    ajaxGeneral("cargarDetalleNotaCobranza_x_idCorrNcob.htm", {
        idCorrNcob: idCorrTbNotaCobranza
    },
    function() {
        setMensaje("#mensajeVNOTACOBRANZA_Sis", "OBTENIENDO NOTA DE COBRANZAR", MSG.INFO);
        $("#txtOrigenNotaCobranzaVNOTACOBRANZA_Sis").html("");
        $("#txtObservacionVNOTACOBRANZA_Sis").html("");
        $("#listDetalleVNOTACOBRANZA_Sis").clearGridData();
        $("#listDetalleVNOTACOBRANZA_Sis").trigger('reloadGrid');
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(msg, data) {
                    var mydata = JSON.parse(data);
                    $("#txtOrigenNotaCobranzaVNOTACOBRANZA_Sis").html(mydata.origenNotaCobranza);
                    $("#txtObservacionVNOTACOBRANZA_Sis").html(mydata.observacionNotaCobranza);
                    llenarTablaVNOTACOBRANZA_Sis(mydata.detalleCargos);
                    setMensaje("#mensajeVNOTACOBRANZA_Sis", msg, MSG.INFO2);
                },
                function(msg) {
                    setMensaje("#mensajeVNOTACOBRANZA_Sis", msg, MSG.FRACASO);
                }, function(msg) {
            setMensaje("#mensajeVNOTACOBRANZA_Sis", msg, MSG.FRACASO);
        });
    }, function() {
        setMensaje("#mensajeVNOTACOBRANZA_Sis", msg, MSG.FRACASO);
    }, function() {

    }, false);
}