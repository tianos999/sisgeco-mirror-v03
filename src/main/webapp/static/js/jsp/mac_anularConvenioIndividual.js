/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var tablaACI_Mac = "#listACI_Mac";
function inicializar_mac_anularConvenioIndividual() {
    crearComponentesACI_Mac();
    asignarEventosACI_Mac();
    iniciarACI_Mac();    
}

function crearComponentesACI_Mac() {
    $("#btnRecargarACI_Mac").button();
    $("#btnBuscarACI_Mac").button();
    $("#btnAnularACI_Mac").button();
    $("#btnCerrarACI_Mac").button();
    estilizaBoton("#btnBuscarACI_Mac", BTN.BUSCAR);
    estilizaBoton("#btnRecargarACI_Mac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnAnularACI_Mac", BTN.ELIMINAR);
    estilizaBoton("#btnCerrarACI_Mac", BTN.CANCELAR);
    crearTablaACI_Mac();
    crearDialogMensajeConfirmacion("#dialog-AnularACI_Mac", null, function () {
        anular_convenio_indivi_Mac();
        $("txtNumConvenioACI_Mac").focus();
    }, null, null, 350);
    crearDialogMensajeConfirmacion("#dialog-CerrarACI_Mac", null, function () {
        cerrarPestania();
    }, null, "&#191; DESEA SALIR DE ANULACION DE CONVENIO ?");
}

function asignarEventosACI_Mac() {
    $("#btnRecargarACI_Mac").click(function () {
        cargaDinamicoComercial($("#idFlujoACI_Mac").val(), "recargar", "#divPadreACI_Mac");
    });
    saltoSiguiente("#txtNumConvenioACI_Mac", "#btnBuscarACI_Mac", 'num');
    $("#btnBuscarACI_Mac").click(function () {
        evaluarBusquedaConvenioACI_Mac();
    });
    $("#btnAnularACI_Mac").click(function () {
        evaluarEliminacionConvenioACI_Mac();
        //        $("#dialog-AnularConvSum_Mac").dialog("open");
    });
    $("#btnCerrarACI_Mac").click(function () {
        $("#dialog-CerrarACI_Mac").dialog("open");
    });
}

function evaluarEliminacionConvenioACI_Mac() {
    var idTipoConvenio = $("#txtTipoConvenioACI_Mac").val();
    var descTipoConvenio = $("#lblTipoConvenioACI_Mac").html();
    var idCorrConvenio = $("#lblNumConvenioACI_Mac").html();
    var mensajeAnulacion = getMensajeAnularConvenioACI_Mac(idTipoConvenio, descTipoConvenio, idCorrConvenio);        
    $("#dialog-AnularACI_Mac").dialog('open');
    $("#dialog-AnularACI_Mac").html(mensajeAnulacion);
}

function evaluarBusquedaConvenioACI_Mac() {
    limpiarDatosACI_Mac();
    var convenio = $("#txtNumConvenioACI_Mac").val();
    if (convenio.length == 0) {
        setMensaje("#mensajeACI_Mac", "CAMPO FALTANTE: N&Uacute;MERO DE CONVENIO ", 3);
        $("#txtNumConvenioACI_Mac").focus();
        return;
    }
    buscarConvenioACI_Mac();
}

function buscarConvenioACI_Mac() {
    var dataToSend = {
        numConvenio: $("#txtNumConvenioACI_Mac").val()
    }
    ajaxGeneral("obtenerDataConvenio.htm", dataToSend,
            function () {
                adcoui("#btnBuscarACI_Mac", false);
                setMensaje("#mensajeACI_Mac", "CONSULTANDO", 1);
            }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            var d = JSON.parse(data);
            llenarDatosACI_Mac(d);
            if (d.estadoConvenio.id === "1") {
                adcoui("#btnAnularACI_Mac", true);
            }
            setMensaje("#mensajeACI_Mac", mensaje, 2);
        }, function (mensaje) {
            setMensaje("#mensajeACI_Mac", mensaje, 3);
            adcoui("#btnAnularACI_Mac", false);
        }, function (mensaje) {
            setMensaje("#mensajeACI_Mac", mensaje, 3);
            adcoui("#btnAnularACI_Mac", false);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeACI_Mac", errorThrow, 3);
    }, function () {
        adcoui("#btnBuscarACI_Mac", true);
        $("#txtNumConvenioACI_Mac").focus();
    });
}



function llenarDatosACI_Mac(data) {
    var listaCuotas = data.listaCuotas;
    llenarCabeceraConvenio(data, "ACI_Mac");
    $("#txtTotalACI_Mac").val(Number(data.total).toFixed(2));
    $("#txtSaldoPendienteACI_Mac").val(Number(data.saldoPendiente).toFixed(2));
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
    $(tablaACI_Mac).jqGrid('setGridParam', {
        data: listaCuotas
    });
    $(tablaACI_Mac).trigger('reloadGrid');
}

function limpiarDatosACI_Mac() {
    setMensaje("#mensajeACI_Mac", "", 1);
    $("#divDatosACI_Mac" + " label").html("");

    $("#txtTotalACI_Mac").val("");
    $("#txtSaldoPendienteACI_Mac").val("");
    $(tablaACI_Mac).clearGridData();
    $(tablaACI_Mac).trigger('reloadGrid');
}

function anular_convenio_indivi_Mac() {
    var dataToSend = {
        numConvenio: $("#txtNumConvenioACI_Mac").val()
    };

    ajaxGeneral("anularConvenioIndividual.htm", dataToSend,
            function () {
                adcoui("#btnAnularACI_Mac", false);
                setMensaje("#mensajeACI_Mac", "ANULANDO CONVENIO...", 1);
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {
            $("#mensajeACI_Mac").html(msg);
            adcoui("#btnAnularACI_Mac", true);
        }, function (msg) {
            $("#mensajeACI_Mac").html(msg);
            adcoui("#btnAnularACI_Mac", false);
        }, function (msg) {
            $("#mensajeACA_Mac").html(msg);
            adcoui("#btnAnularACI_Mac", false);
        });
    }, function () {
    }, function () {
        adcoui("#btnAnularACI_Mac", true);
    });
}

function iniciarACI_Mac() {
    adcoui("#btnAnularACI_Mac", false);
    $("#txtNumConvenioACI_Mac").focus();
}

function crearTablaACI_Mac() {

    var c = ['id', 'Num', 'Saldo', 'Amortiz.', 'Interes', 'IGV', 'Cuotas', 'Vencimiento', 'Estado'];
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
            width: 60,
            sorttype: "int",
            align: 'center',
            sortable: false
        },
        {
            name: 'saldo',
            index: 'saldo',
            width: 80,
            sorttype: "float",
            align: 'right',
            sortable: false
        },
        {
            name: 'amortizado',
            index: 'amortizado',
            width: 80,
            align: 'right',
            sortable: false
        },
        {
            name: 'interes',
            index: 'interes',
            width: 80,
            sorttype: "float",
            align: 'right',
            sortable: false
        },
        {
            name: 'igv',
            index: 'igv',
            width: 80,
            align: 'right',
            sortable: false
        },
        {
            name: 'cuotas',
            index: 'cuotas',
            width: 80,
            sorttype: "int",
            align: 'right',
            sortable: false
        },
        {
            name: 'fechaVencimiento',
            index: 'fechaVencimiento',
            width: 80,
            align: 'center',
            sortable: false
        }, {
            name: 'estado',
            index: 'estado',
            width: 100,
            align: 'center',
            sortable: false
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

    jQuery(tablaACI_Mac).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: '200px',
        width: 700,
        rowNum: 100000,
        //        rownumbers: true,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListACI_Mac",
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
    $(tablaACI_Mac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaACI_Mac).setSelection(9, false);
    $(tablaACI_Mac).resetSelection(9);
    $.addBtnImprimir(tablaACI_Mac);
}

function getMensajeAnularConvenioACI_Mac(idTipoConvenio, descTipoConvenio, idCorrConvenio) {
    switch (idTipoConvenio) {
        case TIPO_CONVENIO.CONEXION_AGUA:
        case TIPO_CONVENIO.CONEXION_DESAGUE:
        case TIPO_CONVENIO.CONEXION_AGUA_DESAGUE:
            return "<span style='font-size:15pt;color:blue;'>EL CONVENIO " + descTipoConvenio + " N\xB0 " + idCorrConvenio + " SER\xC1 ANULADO, POR FAVOR DEBE HABER REVISADO SI ES OPORTUNO. \xBF EST\xC1 SEGURO DE CONTINUAR \x3F </span>";
        default:
            return "</br><span style='font-size:11pt;color:black;'><b>SE PROCEDER\xC1 ANULAR EL CONVENIO N\xB0 " + idCorrConvenio + ". \xBF EST\xC1 SEGURO DE CONTINUAR \x3F </b></span>";
    }
}