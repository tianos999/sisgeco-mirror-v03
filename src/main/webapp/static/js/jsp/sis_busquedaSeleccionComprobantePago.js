/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


function inicializar_sis_busquedaSeleccionComprobantePago() {
    console.log("INICIANDO BUSCADOR");   
}

function after_ready_sis_busquedaSeleccionComprobantePago() {
    saltoSiguiente("#txt_serieBCP_Sis", "#txt_numeroBCP_Sis");
    saltoSiguiente("#txt_numeroBCP_Sis", "#txt_numDocClienteBCP_Sis", "num");
    saltoSiguiente("#txt_numDocClienteBCP_Sis", "#txt_nombreClienteBCP_Sis", "num");
    saltoSiguiente("#txt_nombreClienteBCP_Sis", "#btn_buscarComPagoBCP_Sis");

    $("#btn_buscarComPagoBCP_Sis").button();
    estilizaBoton("#btn_buscarComPagoBCP_Sis", BTN.BUSCAR);

    crearTablaComprobantesBCP_Sis();

    $("#btn_buscarComPagoBCP_Sis").click(function () {
        buscarComprobantesBCP_Sis();
    });
}

function crearTablaComprobantesBCP_Sis(datar) {
    $("#id_tabla_ComPagoBCP_Sis").html("<table id='listComPagoBCP_Sis'></table><div id='plistComPagoBCP_Sis'></div>");
    jQuery("#listComPagoBCP_Sis").jqGrid({
        colNames: ['Serie', 'N&uacute;mero', 'Doc. Cliente', 'Cliente', 'Direccion'],
        colModel: [
            {
                name: 'serie',
                index: 'serie',
                width: 70,
                align: 'center'
            },
            {
                name: 'numero',
                index: 'numero',
                width: 70,
                align: 'center',
            },

            {
                name: 'idCliente',
                index: 'idCliente',
                width: 70,
                align: 'center'
            },

            {
                name: 'nombreCliente',
                index: 'nombreCliente',
                width: 200,
                align: 'left'
            },

            {
                name: 'direccion',
                index: 'direccion',
                width: 200,
                align: 'left'
            }
        ],
        data: datar,
        datatype: "local",
        width: 650,
        height: '140px',
        rowNum: 10,
        rowList: [10],
        pager: "#plistComPagoBCP_Sis",
        viewrecords: true,
        scrollrows: true,
        hidegrid: false,
        sortname: 'numero',
        caption: "Tabla Comprobantes de Pago",
        shrinkToFit: false,
        ondblClickRow: function (rowid, iRow, iCol, e) {
            $($("#txtHIdInputSerieSelBCP_Sis").val()).val($("#listComPagoBCP_Sis").getCell(rowid, 0));//0 por ser primera columna
            $($("#txtHIdInputNumeroSelBCP_Sis").val()).val($("#listComPagoBCP_Sis").getCell(rowid, 1));
            if ($("#txtHIdBtnBCP_Sis").val().length !== 0) {
                $($("#txtHIdBtnBCP_Sis").val()).click();
            }
            if ($("#txtHIdSigBCP_Sis").val().length !== 0) {
                $($("#txtHIdSigBCP_Sis").val()).focus();
            }
            $("#dialogo-seleccionComprobantePago").dialog("close");
            limpiarDatosBCP_Sis(); 
        }
    });
    $.addBtnImprimir("#listComPagoBCP_Sis");
}

function limpiarDatosBCP_Sis() {
    $("#txtHIdInputSerieSelBCP_Sis").val("");
    $("#txtHIdInputNumeroSelBCP_Sis").val("");
    $("#txtHIdBtnBCP_Sis").val("");
    $("#txtHIdSigBCP_Sis").val("");
}
function buscarComprobantesBCP_Sis() {
    var data = {
        serie: $("#txt_serieBCP_Sis").val(),
        numero: $("#txt_numeroBCP_Sis").val(),
        numDocumento: $("#txt_numDocClienteBCP_Sis").val(),
        cliente: $("#txt_nombreClienteBCP_Sis").val(),
        tiposDocumento: $("#txtHTiposDocBCP_Sis").val()
    };
    ajaxGeneral("buscarComprobantePago_BCP.htm", data, function () {
        $("#btn_buscarComPagoBCP_Sis").blur();
        $("#mensajeBusquedaComPagoBCP_Sis").html("<span class='lbinfo'>BUSCANDO DATOS...</span>");
        $("#btn_buscarComPagoBCP_Sis").button("option", "disabled", true);
        $("#listComPagoBCP_Sis").clearGridData();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datat) {
            var data = JSON.parse(datat);
            $("#listComPagoBCP_Sis").jqGrid('setGridParam', {
                data: data
            });
            $("#listComPagoBCP_Sis").trigger('reloadGrid');
            $("#mensajeBusquedaComPagoBCP_Sis").html(msg);
        }, function (msg) {
            $("#mensajeBusquedaComPagoBCP_Sis").html(msg);
        }, function (msg) {
            $("#mensajeBusquedaComPagoBCP_Sis").html(msg);
        }, null, null, null, false);
    }, function () {}, function () {
        $("#btn_buscarComPagoBCP_Sis").button("option", "disabled", false);
    }, false);

}