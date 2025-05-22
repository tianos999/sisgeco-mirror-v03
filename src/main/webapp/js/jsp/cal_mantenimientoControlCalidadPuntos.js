/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_cal_mantenimientoPuntoControlCalidad() {
    $("#btnNuevoPuntoControlCalidad_Cal").button();
    estilizaBoton("#btnNuevoPuntoControlCalidad_Cal", BTN.NUEVO);
    $("#btnNuevoPuntoControlCalidad_Cal").click(function () {
        cargaDinamicoComercial($("#idFlujoMantenimientoPuntoControlCalidad_Cal").val(), "accionAdministrarPuntoControlCalidad", "#divMantTablaControlCalidadPuntos_Cal");
    });
}
function CargarAdministrarPuntoCC_Cal(idCodigoPunto, idCategoriaPuntoT, idProvincia, descProvincia, idDistrito, descDistrito, numSectorComercial, numSectorAgua, numInscripcion, descripcion, direccion, codigoSiccal, codigoSunass) {
    cargaDinamicoComercial($("#idFlujoMantenimientoPuntoControlCalidad_Cal").val(), 'accionAdministrarPuntoControlCalidad', '#divMantTablaControlCalidadPuntos_Cal', {
        idCodigoPunto: idCodigoPunto, idCategoriaPuntoT: idCategoriaPuntoT, idProvincia: idProvincia, descProvincia: descProvincia, idDistrito: idDistrito, descDistrito: descDistrito, numSectorComercial: numSectorComercial,
        numSectorAgua: numSectorAgua, numInscripcion: numInscripcion, descripcion: descripcion, direccion: direccion, codigoSiccal: codigoSiccal, codigoSunass: codigoSunass
    });
}

function crearTablaPuntosCC_Cal(tabla, pie) {
    var c = ['ID', 'ID PUNTO.', 'CAT.', 'PROVINCIA', 'DISTRITO', 'SECT.CO.', 'SECT.AG.', 'NUM. INSC.', 'DESCRIPCI&Oacute;N', 'DIRECCI&Oacute;N', 'COD.SICCAL', 'COD.SUNASS'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 3,
            align: 'center',
            hidden: true

        }, {
            name: 'id_btn',
            index: 'id_btn',
            width: 45,
            align: 'center',
            sorttype: 'int'

        }, {
            name: 'id_categoria_punto_t',
            index: 'id_categoria_punto_t',
            width: 25,
            align: 'center'
        },
        {
            name: 'id_provincia',
            index: 'id_provincia',
            width: 45,
            align: 'center'
        },
        {
            name: 'id_distrito',
            index: 'id_distrito',
            width: 45,
            align: 'center'
        },
        {
            name: 'num_sector_comercial',
            index: 'num_sector_comercial',
            width: 27,
            align: 'center'
        },
        {
            name: 'num_sector_agua',
            index: 'num_sector_agua',
            width: 27,
            align: 'center'
        },
        {
            name: 'num_inscripcion',
            index: 'num_inscripcion',
            width: 45,
            align: 'center'
        },
        {
            name: 'descripcion',
            index: 'descripcion',
            width: 77,
            align: 'center'
        },
        {
            name: 'direccion',
            index: 'direccion',
            width: 78,
            align: 'center'
        },
        {
            name: 'codigo_siccal',
            index: 'codigo_siccal',
            width: 45,
            align: 'center'
        },
        {
            name: 'codigo_sunass',
            index: 'codigo_sunass',
            width: 45,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 750,
        caption: 'PUNTOS',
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


