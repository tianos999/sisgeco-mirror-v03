/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_cal_mantenimientoParametroControlCalidad() {
    $("#btnNuevoParametroControlCalidad_Cal").button();
    estilizaBoton("#btnNuevoParametroControlCalidad_Cal", BTN.NUEVO);
    $("#btnNuevoParametroControlCalidad_Cal").click(function () {
        cargaDinamicoComercial($("#idFlujoMantenimientoParametroControlCalidad_Cal").val(), "accionAdministrarParametroControlCalidad", "#divMantTablaControlCalidadParametros_Cal");
    });
}
function CargarAdministrarParametroCC_Cal(codigoParametro, descripcion, unidad, idAnalisis, lmp, ecaA1, ecaA2, codigoSunass, codigoMinsa, frecuenciaDefecto) {
    cargaDinamicoComercial($("#idFlujoMantenimientoParametroControlCalidad_Cal").val(), 'accionAdministrarParametroControlCalidad', '#divMantTablaControlCalidadParametros_Cal', {
        codigoParametro: codigoParametro, descripcion: descripcion, unidad: unidad, idAnalisis: idAnalisis, lmp: lmp, codigoSunass: codigoSunass, frecuenciaDefecto: frecuenciaDefecto,
        ecaA1: ecaA1, ecaA2: ecaA2, codigoMinsa: codigoMinsa
    });
}

function crearTablaParametrosCC_Cal(tabla, pie) {
    var c = ['ID', 'COD.', 'DESCRIPCI&Oacute;N', 'UNIDAD', 'ID ANALISIS','TIPO AN&Aacute;LISIS', 'LMP', 'COD. SUNASS', 'COD. MINSA', 'ID FREC. DEFECTO','FREC. DEFECTO'];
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
            name: 'descripcion',
            index: 'descripcion',
            width: 150,
            align: 'center'
        },
        {
            name: 'unidad',
            index: 'unidad',
            width: 60,
            align: 'center'
        },
        {
            name: 'id_analisis',
            index: 'id_analisis',
            width: 80,
            align: 'center',
            hidden: true
        },
        {
            name: 'tipo_analisis',
            index: 'tipo_analisis',
            width: 120,
            align: 'center'
        },
        {
            name: 'lmp',
            index: 'lmp',
            width: 50,
            align: 'right'//,
//        formatter: 'number', formatoptions: { decimalPlaces: 3 }
        }, {
            name: 'cod_sunass',
            index: 'cod_sunass',
            width: 80,
            align: 'center'
        }, {
            name: 'cod_minsa',
            index: 'cod_minsa',
            width: 80,
            align: 'center'
        }, {
            name: 'frec_defecto',
            index: 'frec_defecto',
            width: 60,
            align: 'center',
            hidden: true
        }, {
            name: 'desc_frec_defecto',
            index: 'desc_frec_defecto',
            width: 80,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        caption: 'PARAMETROS',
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

function cargarTipoAnalisisFrecuenciasPCC_Cal() {
    var data = $("#listaParametrosCC_Cal").getGridParam('data');
    var arrayParametros = new Array();
    for (var i in data) {
        var objeto = data[i];
        objeto.tipo_analisis = buscarDescripcionDeListaById(listaTipoAnalisis, objeto.id_analisis);
        objeto.desc_frec_defecto = buscarDescripcionDeListaById(listaFrecuenciaDias, objeto.frec_defecto);
        arrayParametros.push(objeto);
    }
    $("#listaParametrosCC_Cal").setDataJQrid(arrayParametros);
    $("#listaParametrosCC_Cal").trigger("reloadGrid");
}
