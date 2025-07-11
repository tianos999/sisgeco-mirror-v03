/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var tablaCCS_Mac = "#listCCS_Mac";
function inicializar_mac_consultarConvenio(mostrarAnular) {
    crearComponentesCCS_Mac();
    asignarEventosCCS_Mac();
    iniciarCCS_Mac();
    $("#txtNumConvenioCCS_Mac").focus();
}

function crearComponentesCCS_Mac() {
    $("#btnRecargarCCS_Mac").button();
    $("#btnBuscarCCS_Mac").button();
    $("#btnAnularCCS_Mac").button();
    $("#btnCerrarCCS_Mac").button();
    estilizaBoton("#btnBuscarCCS_Mac", BTN.BUSCAR);
    estilizaBoton("#btnRecargarCCS_Mac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnAnularCCS_Mac", BTN.ELIMINAR);
    estilizaBoton("#btnCerrarCCS_Mac", BTN.CANCELAR);
    crearTablaCCS_Mac();
    crearTablaRecibosCCS_Mac();
    crearDialogMensajeConfirmacion("#dialog-CerrarCCS_Mac", null, function() {
        cerrarPestania();
    },
            null, "&#191; DESEA SALIR DE LA CONSULTA DE CONVENIOS ?");
    buscaEscogeConvenio({
        input: '#txtNumConvenioCCS_Mac',
        btn: '#btnBuscarCCS_Mac'
    });
    if(globalConvenioBuscar!==undefined && globalConvenioBuscar!=null && globalConvenioBuscar!=''){
        $("#txtNumConvenioCCS_Mac").val(globalConvenioBuscar);
        setTimeout(function(){
            $("#btnBuscarCCS_Mac").click();
        },T_SMALL);
        globalConvenioBuscar='';
    }
}

function asignarEventosCCS_Mac() {
    $("#btnRecargarCCS_Mac").click(function() {
        cargaDinamicoComercial($("#idFlujoCCS_Mac").val(), "recargar", "#divPadreCCS_Mac");
    });
    saltoSiguiente("#txtNumConvenioCCS_Mac", "#btnBuscarCCS_Mac", 'num');
    $("#btnBuscarCCS_Mac").click(function() {
        evaluarBusquedaConvenioCCS_Mac();
    });
    $("#btnCerrarCCS_Mac").click(function() {
        $("#dialog-CerrarCCS_Mac").dialog("open");
    });
}



function evaluarBusquedaConvenioCCS_Mac() {
    limpiarDatosCCS_Mac();
    var convenio = $("#txtNumConvenioCCS_Mac").val();
    if (convenio.length == 0) {
        setMensaje("#mensajeCCS_Mac", "CAMPO FALTANTE: N&Uacute;MERO DE CONVENIO ", 3);
        $("#txtNumConvenioCCS_Mac").focus();
        return;
    }
    buscarConvenioCCS_Mac();
}

function buscarConvenioCCS_Mac() {
    var dataToSend = {
        numConvenio: $("#txtNumConvenioCCS_Mac").val()
    };
    ajaxGeneral("obtenerDataConvenio.htm", dataToSend,
            function() {
                adcoui("#btnBuscarCCS_Mac", false);
                setMensaje("#mensajeCCS_Mac", "CONSULTANDO", 1);
                $("#listRecibosCCS_Mac").clearGridData();
            }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            var d = JSON.parse(data);
            llenarDatosCCS_Mac(d);
            if (d.estadoConvenio.id === "1") {
                adcoui("#btnAnularCCS_Mac", true);
            }
            setMensaje("#mensajeCCS_Mac", mensaje, 2);
        }, function(mensaje) {
            setMensaje("#mensajeCCS_Mac", mensaje, 3);
            adcoui("#btnAnularCCS_Mac", false);
        }, function(mensaje) {
            setMensaje("#mensajeCCS_Mac", mensaje, 3);
            adcoui("#btnAnularCCS_Mac", false);
        });
    }, function(a, b, errorThrow) {
        setMensaje("#mensajeCCS_Mac", errorThrow, 3);
    }, function() {
        adcoui("#btnBuscarCCS_Mac", true);
        $("#txtNumConvenioCCS_Mac").focus();
    });
}



function llenarDatosCCS_Mac(data) {
    var listaCuotas = data.listaCuotas;
    var listaRecibosConvenio = data.listaRecibosConvenio;
    llenarCabeceraConvenio(data, "CCS_Mac");
    $("#txtTotalCCS_Mac").val(Number(data.total).toFixed(2));
    $("#txtSaldoPendienteCCS_Mac").val(Number(data.saldoPendiente).toFixed(2));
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
    $(tablaCCS_Mac).jqGrid('setGridParam', {
        data: listaCuotas
    });
    $(tablaCCS_Mac).trigger('reloadGrid');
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
    $("#listRecibosCCS_Mac").jqGrid('setGridParam', {
        data: listaRecibosConvenio
    });
    $("#listRecibosCCS_Mac").trigger('reloadGrid');
}

function limpiarDatosCCS_Mac(mostrarAnular) {
    setMensaje("#mensajeCCS_Mac", "", 1);
    $("#divDatosCCS_Mac" + " label").html("");

    $("#txtTotalCCS_Mac").val("");
    $("#txtSaldoPendienteCCS_Mac").val("");
    $(tablaCCS_Mac).clearGridData();
    $(tablaCCS_Mac).trigger('reloadGrid');
}


function iniciarCCS_Mac() {
    adcoui("#btnAnularCCS_Mac", false);
}

function crearTablaCCS_Mac() {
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
        //    ,{
        //        name:'fechaCancelado',
        //        index:'fechaCancelado', 
        //        width:75,
        //        align:'center', 
        //        sortable:false
        //    }
    ];
    var data = [];
    //    var monto = 90;
    //    for (var i = 1; i<10;i++){
    //        data.push({
    //            id:i,
    //            numero:i,
    //            saldo:monto-(i*10),         
    //            amortizado:i*10,         
    //            interes:'00.00',
    //            igv:'00.00',
    //            cuotas:i*10,
    //            vencimiento:'05/0'+i+'/2012',
    //            estado:'N',
    //            fechaCancelado:'  /  /  '
    //        } );
    //    }

    jQuery(tablaCCS_Mac).jqGrid({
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
        pager: "#pListCCS_Mac",
        viewrecords: true,
        sortname: 'fecha',
        caption: "LISTADO DE CUOTAS",
        groupingView: {
            groupField: ['numAuto']
        },
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
                //caption: "RELACION DE RESPONSABLES DEL SUMINISTRO
    });
    $(tablaCCS_Mac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaCCS_Mac).setSelection(9, false);
    $(tablaCCS_Mac).resetSelection(9);
    $.addBtnImprimir(tablaCCS_Mac);
    $.addFuncBuscar(tablaCCS_Mac);
    $(tablaCCS_Mac).parents('div.ui-jqgrid-bdiv').css("max-height","250px");
}

function crearTablaRecibosCCS_Mac() {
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
    jQuery("#listRecibosCCS_Mac").jqGrid({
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
        pager: $("#pListRecibosCCS_Mac"),
        gridComplete: function() {
            var recs = $("#listRecibosCCS_Mac").getGridParam("records");
            if (recs == 0) {
                $("#divListaRecibosCCS_Mac").hide();
            }
            else {
                $("#divListaRecibosCCS_Mac").show();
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

