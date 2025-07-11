var tablaVCONVENIO_SIS = "#listVCONVENIO_SIS";
function inicializar_sis_visorConvenio() {
    crearComponentesVCONVENIO_SIS();
}

function crearComponentesVCONVENIO_SIS() {
    crearTablaVCONVENIO_SIS();
    crearTablaRecibosVCONVENIO_SIS();
}

function buscarConvenioVCONVENIO_SIS() {
    var dataToSend = {
        numConvenio: $("#txtHNumConvenioVCONVENIO_SIS").val()
    };
    ajaxGeneral("obtenerDataConvenio.htm", dataToSend,
            function() {
                setMensaje("#mensajeVCONVENIO_SIS", "CONSULTANDO", 1);
                $("#listRecibosVCONVENIO_SIS").clearGridData();
            }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            var d = JSON.parse(data);
            llenarDatosVCONVENIO_SIS(d);
            setMensaje("#mensajeVCONVENIO_SIS", mensaje, 2);
        }, function(mensaje) {
            setMensaje("#mensajeVCONVENIO_SIS", mensaje, 3);
        }, function(mensaje) {
            setMensaje("#mensajeVCONVENIO_SIS", mensaje, 3);
        });
    }, function(a, b, errorThrow) {
        setMensaje("#mensajeVCONVENIO_SIS", errorThrow, 3);
    }, function() {
    });
}

function llenarDatosVCONVENIO_SIS(data) {
    var listaCuotas = data.listaCuotas;
    var listaRecibosConvenio = data.listaRecibosConvenio;
    llenarCabeceraConvenio(data, "VCONVENIO_SIS");
    $("#txtTotalVCONVENIO_SIS").val(Number(data.total).toFixed(2));
    $("#txtSaldoPendienteVCONVENIO_SIS").val(Number(data.saldoPendiente).toFixed(2));
    var i = 1;
    for (var x in listaCuotas) {

        listaCuotas[x].id = i++;
        listaCuotas[x].estado = listaCuotas[x].estadoCuota.descripcion;
        listaCuotas[x].saldo = Number(listaCuotas[x].saldo).toFixed(2);
        listaCuotas[x].interes = Number(listaCuotas[x].interes).toFixed(2);
        listaCuotas[x].igv = Number(listaCuotas[x].igv).toFixed(2);
        listaCuotas[x].cuotas = Number(listaCuotas[x].cuotas).toFixed(2);
        listaCuotas[x].amortizado = Number(listaCuotas[x].amortizado).toFixed(2);

    }
    $(tablaVCONVENIO_SIS).jqGrid('setGridParam', {
        data: listaCuotas
    });
    $(tablaVCONVENIO_SIS).trigger('reloadGrid');
    var totalMontoOriginal = 0;
    var totalMontoPendiente = 0;
    var contadorRecibos = 0;
    for (var i in listaRecibosConvenio) {
        listaRecibosConvenio[i].pendiente = (listaRecibosConvenio[i].pendiente == true ? "SI" : "NO");
        listaRecibosConvenio[i].monto_original = (listaRecibosConvenio[i].monto_original.toFixed(2));
        listaRecibosConvenio[i].monto_nuevo = (listaRecibosConvenio[i].monto_nuevo.toFixed(2));
        listaRecibosConvenio[i].numero = ++contadorRecibos;
        totalMontoOriginal += Number(listaRecibosConvenio[i].monto_original);
        totalMontoPendiente += Number(listaRecibosConvenio[i].monto_nuevo);
    }
    if (listaRecibosConvenio.length > 0) {
        listaRecibosConvenio.push({id: 'total', pendiente: 'TOTAL', monto_original: totalMontoOriginal.toFixed(2), monto_nuevo: totalMontoPendiente.toFixed(2)});
    }
    $("#listRecibosVCONVENIO_SIS").jqGrid('setGridParam', {
        data: listaRecibosConvenio
    });
    $("#listRecibosVCONVENIO_SIS").trigger('reloadGrid');
}

function limpiarDatosVCONVENIO_SIS() {
    setMensaje("#mensajeVCONVENIO_SIS", "", 1);
    $("#divDatosVCONVENIO_SIS" + " label").html("");

    $("#txtTotalVCONVENIO_SIS").val("");
    $("#txtSaldoPendienteVCONVENIO_SIS").val("");
    $(tablaVCONVENIO_SIS).clearGridData();
    $(tablaVCONVENIO_SIS).trigger('reloadGrid');
    $("#txtHNumConvenioVCONVENIO_SIS").val("");
    $("#txtHIdAnexoVCONVENIO_SIS").val("");
    $("#txtHNumInscripcionVCONVENIO_SIS").val("");
}

function crearTablaVCONVENIO_SIS() {
    var c = ['id', 'Num', 'Saldo', 'Amortiz.', 'Interes', 'IGV', 'Cuotas', 'Vencimiento', 'Estado Cuota','Recibo','Estado Recibo'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            width: 75,
            align: 'center',
            sortable: false,
            hidden: true,
            key: true
        }, {
            name: 'numero',
            index: 'numero',
            width: 33,
            sorttype: "int",
            align: 'center',
            sortable: false,
            search:true
        },
        {
            name: 'saldo',
            index: 'saldo',
            width: 55,
            sorttype: "float",
            align: 'right',
            sortable: false,
            search:true
        },
        {
            name: 'amortizado',
            index: 'amortizado',
            width: 55,
            align: 'right',
            sortable: false,
            search:true
        },
        {
            name: 'interes',
            index: 'interes',
            width: 55,
            sorttype: "float",
            align: 'right',
            sortable: false,
            search:true
        },
        {
            name: 'igv',
            index: 'igv',
            width: 55,
            align: 'right',
            sortable: false,
            hidden: true,
            search:true
        },
        {
            name: 'cuotas',
            index: 'cuotas',
            width: 55,
            sorttype: "int",
            align: 'right',
            sortable: false,
            search:true
        },
        {
            name: 'fechaVencimiento',
            index: 'fechaVencimiento',
            width: 65,
            align: 'center',
            sortable: false,
            search:true
        }, {
            name: 'estado',
            index: 'estado',
            width: 80,
            align: 'center',
            sortable: false,
            search:true
        }, {
            name: 'recibo',
            index: 'recibo',
            width: 100,
            align: 'center',
            sortable: false,
            search:true
        }, {
            name: 'estadoRecibo',
            index: 'estadoRecibo',
            width: 80,
            align: 'center',
            sortable: false,
            search:true
        }
    ];
    var data = [];
    jQuery(tablaVCONVENIO_SIS).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: 'auto',
        width: 700,
        rowNum: 100000,
        //        rownumbers: true,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListVCONVENIO_SIS",
        viewrecords: true,
        sortname: 'fecha',
        caption: "LISTADO DE CUOTAS",
        groupingView: {
            groupField: ['numAuto']
        },
        shrinkToFit: true,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
                //caption: "RELACION DE RESPONSABLES DEL SUMINISTRO
    });
    $(tablaVCONVENIO_SIS + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaVCONVENIO_SIS).setSelection(9, false);
    $(tablaVCONVENIO_SIS).resetSelection(9);
    $.addBtnImprimir(tablaVCONVENIO_SIS);
    $.addFuncBuscar(tablaVCONVENIO_SIS);
    $(tablaVCONVENIO_SIS).parents('div.ui-jqgrid-bdiv').css("max-height","250px");
}

function crearTablaRecibosVCONVENIO_SIS() {
    var c = ['id','N\xB0', 'Recibo', 'Tipo Recibo','Fecha Emisi\xF3n', 'Pendiente', 'Monto Pend. Original', 'Monto Pend. Nuevo'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            width: 75,
            align: 'center',
            sortable: false,
            hidden: true,
            key: true
        }, {
            name: 'numero',
            index: 'numero',
            width: 40,
            align: 'center'
        
        }, {
            name: 'recibo',
            index: 'recibo',
            width: 140,
            align: 'center'
        },
        {
            name: 'tipo_recibo',
            index: 'tipo_recibo',
            width: 140,
            align: 'center'
        },
        {
            name: 'fecha_emision',
            index: 'fecha_emision',
            width: 80,
            align: 'center'
        },
        {
            name: 'pendiente',
            index: 'pendiente',
            width: 70,
            align: 'center'
        },
        {
            name: 'monto_original',
            index: 'monto_original',
            width: 100,
            align: 'right'            
        },
        {
            name: 'monto_nuevo',
            index: 'monto_nuevo',
            width: 100,
            align: 'right'
        }
    ];
    jQuery("#listRecibosVCONVENIO_SIS").jqGrid({
        colNames: c,
        colModel: cm,
        width: 700,
        caption: "RECIBOS EN CONVENIO",
        height: 'auto',
        sortorder: "asc",
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        viewrecords: false,
        viewGrid: true,
        pager: $("#pListRecibosVCONVENIO_SIS"),
        gridComplete: function() {
            var recs = $("#listRecibosVCONVENIO_SIS").getGridParam("records");
            if (recs == 0) {
                $("#divListaRecibosVCONVENIO_SIS").hide();
            }
            else {
                $("#divListaRecibosVCONVENIO_SIS").show();
            }
        },
        afterInsertRow: function (rowid, rowdata, rowelem) {
            if (rowdata.id == 'total') {
                $("#" + rowid).find('td').each(function (i) {
                    $(this).css('font-weight', 'bold');
                    $(this).css('font-size', '13px');
                });
                $("#" + rowid).find('td').each(function (i) {
                    $(this).parent().css('background', 'rgb(119,187,255)');
                });
            }
        },
        pgtext: null
    });
}