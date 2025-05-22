function inicializar_cat_conexionesAguaCA_Cat() {
    $("#btnActualizarCA_Cat").button();
    estilizaBoton("#btnActualizarCA_Cat", BTN.ACTUALIZAR_RECARGAR);
    $("#btnActualizarCA_Cat").click(function () {
        actualizarConexionesAguaCA_Cat();
    });
}

function crearTablaConexionesAguaCA_Cat(tabla, pie) {
    var c = ['N\xB0', 'ID_NOMBRE_PROVINCIA', 'ID PROV.', 'ID DIST.', 'PROVINCIA', 'DISTRITO', 'ACTIVAS', 'CORTADAS', 'TOTAL', 'ACTIVAS (%)', 'CORTADAS (%)'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 20,
            align: 'center',
            sorttype: 'int',
            hidden: true
        }, {
            name: 'idDescProvincia',
            index: 'idDescProvincia',
            width: 40,
            align: 'center',
            hidden: true
        }, {
            name: 'idProvincia',
            index: 'idProvincia',
            width: 40,
            align: 'center',
            hidden: true

        }, {
            name: 'idDistrito',
            index: 'idDistrito',
            width: 40,
            align: 'center',
            hidden: true
        },
        {
            name: 'descProvincia',
            index: 'descProvincia',
            width: 100,
            align: 'left',
            hidden: true
        },
        {
            name: 'descDistrito',
            index: 'descDistrito',
            width: 200,
            align: 'left'
        },
        {
            name: 'activas',
            index: 'activas',
            width: 70,
            align: 'right'
        },
        {
            name: 'inactivas',
            index: 'inactivas',
            width: 70,
            align: 'right'
        },
        {
            name: 'total',
            index: 'total',
            width: 70,
            align: 'right'
        },
        {
            name: 'porcActivas',
            index: 'porcActivas',
            width: 80,
            align: 'center'
        },
        {
            name: 'porcInactivas',
            index: 'porcInactivas',
            width: 80,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        caption: 'CONEXIONES DE AGUA',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 35,
        rowList: [35],
        viewrecords: true,
        viewGrid: true,
        sortname: 'id',
        hidegrid: false,
        pager: pie,
        grouping: true,
        groupingView: {
            groupField: ['idDescProvincia'],
            groupColumnShow: [false],
            groupCollapse: false
        }
    });
    $(tabla).navGrid(pie, {
        edit: false,
        add: false,
        del: false
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
}

function ponerValorPorcentaje() {
    var lista = $("#listaConexionesAguaCA_Cat").getGridParam('data');
    var numActivasPiura = 0;
    var numActivasMorropon = 0;
    var numActivasPaita = 0;
    var numActivasSullana = 0;
    var numActivasTalara = 0;
    var numInactivasPiura = 0;
    var numInactivasMorropon = 0;
    var numInactivasPaita = 0;
    var numInactivasSullana = 0;
    var numInactivasTalara = 0;
    var numActivasEmpresa = 0;
    var numInactivasEmpresa = 0;

    for (var i in lista) {
        lista[i].descDistrito = "\xA0\xA0\xA0\xA0\xA0\xA0\xA0\xA0\xA0\xA0" + lista[i].idDistrito + " - " + lista[i].descDistrito;
        lista[i].porcActivas = "" + Number(lista[i].porcActivas).toFixed(2) + " %";
        lista[i].porcInactivas = "" + Number(lista[i].porcInactivas).toFixed(2) + " %";
        switch (lista[i].idProvincia.toString()) {
            case '1'://Piura
                numActivasPiura = numActivasPiura + Number(lista[i].activas);
                numInactivasPiura = numInactivasPiura + Number(lista[i].inactivas);
                break;
            case '4'://Morropon
                numActivasMorropon = numActivasMorropon + Number(lista[i].activas);
                numInactivasMorropon = numInactivasMorropon + Number(lista[i].inactivas);
                break;
            case '5'://Paita
                numActivasPaita = numActivasPaita + Number(lista[i].activas);
                numInactivasPaita = numInactivasPaita + Number(lista[i].inactivas);
                break;
            case '6'://Sullana
                numActivasSullana = numActivasSullana + Number(lista[i].activas);
                numInactivasSullana = numInactivasSullana + Number(lista[i].inactivas);
                break;
            case '7'://Talara
                numActivasTalara = numActivasTalara + Number(lista[i].activas);
                numInactivasTalara = numInactivasTalara + Number(lista[i].inactivas);
                break;
            default :
                console.log("lista[" + i + "].idProvincia = " + lista[i].idProvincia);
                console.log("Provincia Desconocida");
                break;
        }
    }
    numActivasEmpresa = numActivasPiura + numActivasMorropon + numActivasPaita + numActivasSullana + numActivasTalara;
    numInactivasEmpresa = numInactivasPiura + numInactivasMorropon + numInactivasPaita + numInactivasSullana + numInactivasTalara;
    lista.push(obtenerTotalCA_Cat('<b>1 - PIURA</b>', '1', '<b>TOTAL PIURA</b>', numActivasPiura, numInactivasPiura));
    lista.push(obtenerTotalCA_Cat('<b>4 - MORROPON</b>', '1', '<b>TOTAL MORROPON</b>', numActivasMorropon, numInactivasMorropon));
    lista.push(obtenerTotalCA_Cat('<b>5 - PAITA</b>', '1', '<b>TOTAL PAITA</b>', numActivasPaita, numInactivasPaita));
    lista.push(obtenerTotalCA_Cat('<b>6 - SULLANA</b>', '1', '<b>TOTAL SULLANA</b>', numActivasSullana, numInactivasSullana));
    lista.push(obtenerTotalCA_Cat('<b>7 - TALARA</b>', '1', '<b>TOTAL TALARA</b>', numActivasTalara, numInactivasTalara));
    lista.push(obtenerTotalCA_Cat('<b>TOTAL EMPRESA</b>', 99, 'TOTAL EMPRESA', numActivasEmpresa, numInactivasEmpresa));
    $("#listaConexionesAguaCA_Cat").jqGrid('setGridParam', {
        data: lista
    });
    $("#listaConexionesAguaCA_Cat").trigger('reloadGrid');
}

function obtenerTotalCA_Cat(idDescProvincia, idProvincia, titulo, activas, inactivas) {
    var total = new Object();
    total.id = 99;
    total.idDescProvincia = idDescProvincia;
    total.idProvincia = idProvincia;
    total.descProvincia = titulo;
    total.idDistrito = 99;
    total.descDistrito = "\xA0\xA0\xA0\xA0\xA0\xA0\xA0\xA0\xA0\xA0" + titulo;
    total.activas = activas;
    total.inactivas = inactivas;
    total.total = activas + inactivas;
    total.porcActivas = "" + ((activas / (total.total)) * 100).toFixed(2) + " %";
    total.porcInactivas = "" + ((inactivas / (total.total)) * 100).toFixed(2) + " %";
    return total;
}
var dataaaa;
function actualizarConexionesAguaCA_Cat() {
    ajaxGeneral("actualizarConexionesAgua.htm", {}, function () {
        $("#btnActualizarCA_Cat").blur();
        $("#mensajeADR_Cat").html("<span class='lbinfo'>ACTUALIZANDO...</span>");
        $("#btnActualizarCA_Cat").button("option", "disabled", true);
        $("#listaConexionesAguaCA_Cat").clearGridData();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datat) {
            $("#mensajeADR_Cat").html(msg);
            var datap = JSON.parse(datat);
            actualizarTablaConexionesAguaCA_Cat(datap);
            dataaaa = datap;
            $("#btnActualizarCA_Cat").button("option", "disabled", false);
        }, function (msg) {
            $("#mensajeADR_Cat").html(msg);
        }, function (msg) {
            $("#mensajeADR_Cat").html(msg);
        });
    }, function () {
    }, function () {
    }, false);
}
var datosP;
function actualizarTablaConexionesAguaCA_Cat(datos) {

    for (var i in datos) {
        datos[i].idDescProvincia = '<b>' + datos[i].idProvincia + ' - ' + datos[i].descProvincia + '</b>';
    }
    $("#listaConexionesAguaCA_Cat").jqGrid('setGridParam', {
        data: datos
    });
    datosP = datos;
    $("#listaConexionesAguaCA_Cat").trigger('reloadGrid');
    ponerValorPorcentaje();
}
