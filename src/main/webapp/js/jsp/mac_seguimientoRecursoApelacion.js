/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_mac_seguimientoRecursoApelacion() {
    $("#btnBusRecSRA_Mac").button();
//    $("#btnRegresarMAS_Mac").button();  
    saltoSiguiente("#txtCodRecSRA_Mac", "#btnBusRecSRA_Mac", 'num');
    buscaEscogeDocumento({
        input: "#txtCodRecSRA_Mac",
        btn: "#btnBusRecSRA_Mac",
        tipo: TIPO_DOC_BED.APELACION
    });
    estilizaBoton("#btnBusRecSRA_Mac", BTN.BUSCAR);
    $("#btnBusRecSRA_Mac").click(function () {
        buscarRecSRA_Mac($.trim($('#txtCodRecSRA_Mac').val()))
    });

    buscaEscogeDocumento({
        input: "#txtCodRecSRA_Mac",
        btn: "#btnBusRecSRA_Mac",
        tipo: TIPO_DOC_BED.APELACION
    });

}
function after_ready_mac_seguimientoRecursoApelacion() {
    creartablaSRA_Mac();
    $("#txtCodRecSRA_Mac").focus();
}
function buscarRecSRA_Mac(numRec) {
    var solonum = /^[0-9]/;
    if ($.trim(numRec) == '' || !numRec.match(solonum) || $.trim(numRec) == '-1') {
        $("#txtCodRecSRA_Mac").focus();
        return;
    }

    ajaxGeneral("listaRecorridoRecursoApelacion.htm", {
        numRec: numRec
    },
    function () {
        $("#btnBusRecSRA_Mac").blur();
        $("#tablaApelacion_Mac").clearGridData();
        $("#txtFechaApelacionSRA_Mac").val("");
        $("#txtNombreClienteSRA_Mac").val("");
        $("#txtDireccionClienteSRA_Mac").val("");
        $("#txtNumDiasTrasncSRA_Mac").val("");
        $("#txtEstadoApelacionSRA_Mac").val("");
        $("#txtSuministroSRA_Mac").val("");
        $("#mensajeSRA_Mac").html("");
        $("#btnBusRecSRA_Mac").button('option', 'disabled', true);
        $("#mensajeSRA_Mac").html("<span class='lbinfo'>Buscando Recorrido de la APELACI&Oacute;N...</span>");
    },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (mensaje, datar) {
                            var data = JSON.parse(datar);
                            $("#txtFechaApelacionSRA_Mac").val(data.fecha);
                            $("#txtNombreClienteSRA_Mac").val(data.codigo + " - " + data.cliente);
                            $("#txtDireccionClienteSRA_Mac").val(data.direccion);
                            $("#txtNumDiasTrasncSRA_Mac").val(data.numDiasTransc + ' D\xcdA(S)');
                            $("#txtEstadoApelacionSRA_Mac").val(data.desEstadoReclamo);
                            $("#txtSuministroSRA_Mac").val(data.numInscripcion);
                            $("#mensajeSRA_Mac").html(mensaje);
                            $("#tablaApelacion_Mac").setDataJQrid(data.lista);
                        },
                        function (mensaje) {
                            $("#mensajeSRA_Mac").html(mensaje);
                        },
                        function (mensaje) {
                            $("#mensajeSRA_Mac").html(mensaje);
                        });

            }, function () {
    }, function () {
        $("#btnBusRecSRA_Mac").button('option', 'disabled', false);
        $("#txtCodRecSRA_Mac").focus();
    });
}

function creartablaSRA_Mac() {
    $("#divTablaSRA_Mac").html("<table id='tablaApelacion_Mac'></table><div id='ptablaApelacion_Mac'></div>");

    $("#tablaApelacion_Mac").jqGrid({
        datatype: "local",
        caption: 'Recorrido de la Apelaci&oacute;n',
        height: 'auto',
        width: 730,
        rowNum: 10,
        rowList: [10, 20, 30],
        viewrecords: true,
        view: true,
        colNames: ['idCorrSeguimientoReclamos','Fecha Seguimiento', 'Area Anterior', 'Tarea Actual', 'Fecha Atencion', 'Area Actual', 'Tarea Siguiente','Usuario'],
        colModel: [
            {
                name: 'idCorrSeguimientoReclamos',
                index: 'idCorrSeguimientoReclamos',
                key: true,
                hidden: true
            },
            {
                name: 'fechaSeguimiento',
                index: 'fechaSeguimiento',
                width: 60,
                align: 'center'
            },
            {
                name: 'idAreaActualTDesc',
                index: 'idAreaActualTDesc',
                width: 80,
                align: 'center'
            },
            {
                name: 'tareaAreaActual',
                index: 'tareaAreaActual',
                width: 200,
                align: 'left'
            },
            {
                name: 'fechaTareaRealizada',
                index: 'fechaTareaRealizada',
                width: 60,
                align: 'center'
            },
            {
                name: 'idAreaSiguienteTDesc',
                index: 'idAreaSiguienteTDesc',
                width: 80,
                align: 'center'
            },
            {
                name: 'tareaAreaSiguiente',
                index: 'tareaAreaSiguiente',
                width: 200,
                align: 'left'
            },
            {
                name: 'idUsuario',
                index: 'idUsuario',
                width: 50,
                align: 'left'
            }],
        pager: "#ptablaApelacion_Mac",
        gridComplete:function (){
            cambiarTitle($("#tablaApelacion_Mac").jqGrid('getGridParam','data'), 'tablaApelacion_Mac','idCorrSeguimientoReclamos', 'idUsuario', 'desUsuario');    
        }
    }).navGrid("#ptablaApelacion_Mac", {
        view: true,
        edit: false,
        add: false,
        search: false,
        del: false,
        refresh: false
    }, {}, {}, {}, {}, {
        jqModal: false,
        width: 600,
        overlay: false
    });
    $.addBtnImprimir("#tablaApelacion_Mac");
}