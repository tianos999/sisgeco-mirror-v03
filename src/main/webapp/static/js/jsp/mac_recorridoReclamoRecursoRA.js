/* 
 * @autor pk
 */
function inicializar_mac_recorridoReclamoRecursoRA(idArea, todos) {
    $("#btnRegresarRRRRA_Mac").button();
    estilizaBoton("#btnRegresarRRRRA_Mac", BTN.ATRAS_REGRESAR);
    $("#btnRegresarRRRRA_Mac").click(function () {
        cargaDinamicoComercial($("#txtHFlujoRRRRA_Mac").val(), "accionRegresarReclamoRecorrido", $("#divPadreMAR_Mac"), {
            idArea: idArea,
            todos: todos,
            numDoc: $("#txtHNumDocRRRRA_Mac").val(),
            tipDoc: $("#txtHTipDocRRRRA_Mac").val(),
            idProvincia: $("#txtHIdProvinciaRRRRA_Mac").val(),
            descProvincia: $("#txtHdescProvinciaRRRRA_Mac").val(),
            idDistrito: $("#txtHIdDistritoRRRRA_Mac").val(),
            descDistrito: $("#txtHdescDistritoRRRRA_Mac").val(),
            fechaInicial: $("#txtHfechaInicialRRRRA_Mac").val(),
            fechaFinal: $("#txtHfechaFinalRRRRA_Mac").val()
        });
    });
}
function after_ready_mac_recorridoReclamoRecursoRA() {
    crearTablaRRRRA_Mac("#listRRRRA_Mac", "#plistRRRRA_Mac");
    $("#btnRegresarRRRRA_Mac").focus();
}

function crearTablaRRRRA_Mac(tabla, pie) {
    var c = ['Fecha seguimiento', 'Area anterior', 'Tarea realizada', 'Fecha atencion', 'Area actual', 'Tarea pendiente'];
    var cm = [{
            name: 'fecSeg',
            index: 'fecSeg',
            width: 3,
            align: 'center',
            hidden: true,
            search: false
        },
        {
            name: 'areaAct',
            index: 'areaAct',
            width: 4,
            align: 'center'
        }, {
            name: 'tarAct',
            index: 'tarAct',
            width: 4,
            align: 'center'
        },
        {
            name: 'fecTar',
            index: 'fecTar',
            width: 3,
            align: 'center'
        },
        {
            name: 'areaSig',
            index: 'areaSig',
            width: 4,
            align: 'center'
        },
        {
            name: 'tarSig',
            index: 'tarSig',
            width: 4,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 730,
        caption: 'Seguimiento de documentos',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 15,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        //        sortname:'id',
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
}


