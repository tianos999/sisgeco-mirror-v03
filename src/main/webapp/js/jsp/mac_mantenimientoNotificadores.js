function inicializar_mac_mantenimientoNotificadores() {
    crearComponentesMantNot_Mac();
    asignarEventosMantNot_Mac();
    iniciarMantNot_Mac();
}

function crearComponentesMantNot_Mac() {
    cargarTablaTipoMantNot_Mac("#listMantNot_Mac", "#plistMantNot_Mac");
    $("#btnNuevoMantNot_Mac").button();
    estilizaBoton("#btnNuevoMantNot_Mac", BTN.NUEVO);
}

function asignarEventosMantNot_Mac() {
    $("#btnNuevoMantNot_Mac").click(function () {
        cargaDinamicoComercial($("#idFlujoMantNot_Mac").val(), "accionMostrarNotificadorDetalle", $("#divPadreMantNot_Mac"), {
            idTipoDocumentoT: 1, idNotificador: "-1"
        });
    });
}

function iniciarMantNot_Mac() {

}

function cargarDetalleMantNot_Mac(idNotificador) {
    cargaDinamicoComercial($("#idFlujoMantNot_Mac").val(), "accionMostrarNotificadorDetalle", $("#divPadreMantNot_Mac"), {
        idTipoDocumentoT: 1, idNotificador: idNotificador
    });
}

function cargarTablaTipoMantNot_Mac(tabla, pie) {
    var c = ['id', 'DNI', 'NOMBRES', 'PROVINCIA', 'DISTRITO', 'FECHA ALTA', '\xBFHABILITADO?'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            width: 2,
            align: 'center',
            hidden: true,
            search: false
        }, {
            name: 'idNotificador',
            index: 'idNotificador',
            width: 2,
            align: 'center',
            search: false
        }, {
            name: 'nombreNotificador',
            index: 'nombreNotificador',
            width: 7,
            align: 'left',
            search: true
        }, {
            name: 'descProvincia',
            index: 'descProvincia',
            width: 2,
            align: 'left',
            search: true
        }, {
            name: 'descDistrito',
            index: 'descDistrito',
            width: 2,
            align: 'left',
            search: true
        }, {
            name: 'fechaAlta',
            index: 'fechaAlta',
            width: 2,
            align: 'center',
            search: false
        }, {
            name: 'flagHabilitado',
            index: 'flagHabilitado',
            width: 2,
            align: 'center',
            search: false
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        caption: 'Mantenimiento Tablas de Notificadores',
        height: 'auto',
        sortname: 'nombreNotificador',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);

}