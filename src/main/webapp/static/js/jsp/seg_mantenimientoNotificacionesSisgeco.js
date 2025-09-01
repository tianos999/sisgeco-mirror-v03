function inicializar_mantenimientoNotificacionesSisgeco_Seg() {
    $("#btnNuevoNotificacionesSisgeco_Seg").button();
    estilizaBoton("#btnNuevoNotificacionesSisgeco_Seg", BTN.NUEVO);
    $("#btnNuevoNotificacionesSisgeco_Seg").click(function () {
        cargaDinamicoComercial($("#idFlujoMantenimientoNotificacionesSisgeco_Seg").val(), "accionAdministrarNotificacionSisgeco", "#divMantTablaMantenimientoNotificacionesSisgeco_Seg");
    });
}

function CargarAdministrarNotificacion_Seg(idNotificacionSisgeco, titulo, descripcion, fechaInicio, fechaFin, sistemas, observacion) {
    
	cargaDinamicoComercial($("#idFlujoMantenimientoNotificacionesSisgeco_Seg").val(), 'accionAdministrarNotificacionSisgeco', '#divMantTablaMantenimientoNotificacionesSisgeco_Seg', {
        idNotificacionSisgeco: idNotificacionSisgeco, titulo: titulo, descripcion: descripcion, fechaInicio: fechaInicio, fechaFin: fechaFin, sistemas: sistemas, observacion: observacion
    });
}

function crearTablaNotificaciones_Seg(tabla, pie) {
    var c = ['ID', 'COD.', 'TITULO', 'DESCRIPCI&Oacute;N', 'FECHA INICIO', 'FECHA FIN', 'SISTEMAS'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 3,
            align: 'center',
            hidden: true

        }, {
            name: 'id_btn',
            index: 'id_btn',
            width: 40,
            align: 'center',
            sorttype: 'int'

        }, {
            name: 'titulo',
            index: 'titulo',
            width: 80,
            align: 'center'
        }, {
            name: 'descripcion',
            index: 'descripcion',
            width: 360,
            align: 'center'
        },
        {
            name: 'fecha_inicio',
            index: 'fecha_inicio',
            width: 65,
            align: 'center'
        },
        {
            name: 'fecha_fin',
            index: 'fecha_fin',
            width: 65,
            align: 'center'
        },
        {
            name: 'sistemas',
            index: 'sistemas',
            width: 60,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 680,
        caption: 'NOTIFICACIONES',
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

function modificarFormatoNotificaciones_Seg() {
    var data = $("#listaNotificaciones_Seg").getGridParam('data');
    var arrayNotificaciones = new Array();
    for (var i in data) {
        var objeto = data[i];
        objeto.fecha_inicio = convierteFormatoTimestamp(data[i].fecha_inicio);
        objeto.fecha_fin = convierteFormatoTimestamp(data[i].fecha_fin);
        objeto.sistemas = (data[i].sistemas == "0" ? "TODOS" : data[i].sistemas);
        arrayNotificaciones.push(objeto);
    }
    $("#listaNotificaciones_Seg").setDataJQrid(arrayNotificaciones);
    $("#listaNotificaciones_Seg").trigger("reloadGrid");
}
