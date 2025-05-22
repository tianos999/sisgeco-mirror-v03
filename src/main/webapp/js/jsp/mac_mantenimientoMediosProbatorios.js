/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_cal_mantenimientoMedioProbatorio() {
    $("#btnNuevoMedioProbatorio_Mac").button();
    estilizaBoton("#btnNuevoMedioProbatorio_Mac", BTN.NUEVO);
    $("#btnNuevoMedioProbatorio_Mac").click(function () {
        cargaDinamicoComercial($("#idFlujoMantenimientoMedioProbatorio_Mac").val(), "accionAdministrarMedioProbatorioDetalle", "#divMantTablaMantenimientoMediosProbatorios_Mac");
    });
}
function CargarAdministrarMedioProbatorio_Mac(idMedioProbatorio, descripcionMedioProbatorio, responsableMedioProbatorio) {
    cargaDinamicoComercial($("#idFlujoMantenimientoMedioProbatorio_Mac").val(), 'accionAdministrarMedioProbatorioDetalle', '#divMantTablaMantenimientoMediosProbatorios_Mac', {
        idMedioProbatorio: idMedioProbatorio, descripcionMedio: descripcionMedioProbatorio, responsableMedio: responsableMedioProbatorio
    });
}

function crearTablaMediosProbatorios_Mac(tabla, pie) {
    var c = ['ID', 'ID MEDIO', 'DESCRIPCION', 'RESPONSABLE'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 3,
            align: 'center',
            hidden: true

        }, {
            name: 'id_btn',
            index: 'id_btn',
            width: 50,
            align: 'center',
            sorttype: 'int'

        }, {
            name: 'descripcion',
            index: 'descripcion',
            width: 400,
            align: 'left'
        },
        {
            name: 'responsable',
            index: 'responsable',
            width: 150,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 600,
        caption: 'MEDIOS PROBATORIOS',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        sortname: 'id_btn',
        hidegrid: false,
        pager: pie
    })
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


