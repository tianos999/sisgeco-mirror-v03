/* 
 * @autor EYLER CRUZ
 */
function inicializarMacMantenimientoProblemaResponsable() {
    crearComponentesMantResponsables_Mac();
    asignarEventosMantResp_Mac();
}

function crearComponentesMantResponsables_Mac() {
    crearTablaResponsableMRP_Mac("#listaMantResponsableMRP_Mac", "#plistaMantResponsableMRP_Mac");
    $("#btnNuevoResponsableMRP_Mac").button();
    estilizaBoton("#btnNuevoResponsableMRP_Mac", BTN.NUEVO);
}

function cargarDetalleMantResponsable_Mac(idCorrProblemaResponsable) {
    cargaDinamicoComercial($("#idFlujoMRP_Mac").val(), "accionMostrarProblemaResponsableDetalle", $("#divPadreMRP_Mac"), {
         idCorrResponsable: idCorrProblemaResponsable
    });
}

function asignarEventosMantResp_Mac() {
    $("#btnNuevoResponsableMRP_Mac").click(function () {
        cargaDinamicoComercial($("#idFlujoMRP_Mac").val(), "accionMostrarProblemaResponsableDetalle", $("#divPadreMRP_Mac"), {
            idCorrResponsable: 0
        });
    });
}

function crearTablaResponsableMRP_Mac(tabla, pie) {
    var c = ['id', 'provincia', 'distrito', 'nombre', 'Problema'];
    var cm = [
        {
            name: 'idCorrResponsable',
            index: 'idCorrResponsable',
            width: 1,
            align: 'center',
            search: false
        }, {
            name: 'descProvincia',
            index: 'descProvincia',
            width: 1,
            align: 'center'
        }, {
            name: 'descDistrito',
            index: 'descDistrito',
            width: 2,
            align: 'center'
        }, {
            name: 'nombres',
            index: 'nombres',
            width: 3,
            align: 'center'
        }, {
            name: 'descripcionProblema',
            index: 'descripcionProblema',
            width: 5,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 850,
        caption: 'Responsable',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).navGrid(pie, {
        search: true,
        edit: false,
        add: false,
        del: false,
        searchtext: "Buscar"
    });
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
    $(tabla)[0].triggerToolbar();
    $.addBtnImprimir(tabla);
}