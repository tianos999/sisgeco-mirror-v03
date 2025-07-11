/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_rec_cierres_Realizados(id_usuario) {
    crearComponentesCR_Rec();
    asignarEventosCR_Rec(id_usuario);
    iniciarCR_Rec(id_usuario);
}

function crearComponentesCR_Rec() {
    cargarCajasCerradasCR_Rec("#lista_cierres_CR_Rec", "#plista_cierres_CR_Rec");
    cargarCajasSinCerrarCR_Rec("#lista_cierres_pendientes_CR_Rec", "#plista_cierres_pendientes_CR_Rec")
    $("#btnBuscarCR_Rec").button();
    $("#btnRecargarCR_Rec").button();
    $("#btn_imprimir_CR_Rec").button();

    estilizaBoton("#btnBuscarCR_Rec", BTN.BUSCAR);
    estilizaBoton("#btnRecargarCR_Rec", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btn_imprimir_CR_Rec", BTN.IMPRIMIR);
    registrarFechasDependientes("fecha_CR_Rec", null, null, null, null, true);
    $("#fecha_CR_Rec").mask("99/99/9999");
    var f = new Date();
    $("#fecha_CR_Rec").val(convierteFormatoFecha(f, "dd/mm/yyyy"));
}

function asignarEventosCR_Rec(id) {
    $("#btnBuscarCR_Rec").click(function () {
        //cargaDinamicoComercial($("#idFlujoCR_Rec").val(),"nuevo", $("#divPadreCR_Rec"), { });
        buscar_cajasCR_Rec($("#dni_usuario_CR_Rec").val(), $("#fecha_CR_Rec").val());
    });
    $("#btn_imprimir_CR_Rec").click(function () {
        $.download('GenerarReporteCierreCajas_Cerradas_Pendientes.htm', 'filename=reporte&format=pdf&id_oficina=' + $("#id_oficina_CR_Rec").val() + '&fecha=' + $("#id_fecha_h_CR_Rec").val(), "btn_imprimir_CR_Rec", "mensajeMR_Rec");
    });
    $("#btnRecargarCR_Rec").click(function () {
        iniciarCR_Rec(id);
    });
    saltoSiguiente("#fecha_CR_Rec", "#btnBuscarCR_Rec");
}

function iniciarCR_Rec(id) {
    var f = new Date();
    var dateString = convierteFormatoFecha(f, "dd/mm/yyyy");
    buscar_cajasCR_Rec(id, dateString);
    $("#fecha_CR_Rec").focus();
}

function buscar_cajasCR_Rec(id, fec) {
    ajaxGeneral("buscar_CajerosCerrados_y_Pendientes.htm", {
        dni: id,
        fecha: fec
    }, function () {
        adcoui("#btnRecargarCR_Rec", false);
        adcoui("#btn_imprimir_CR_Rec", false);
        $("#lista_cierres_CR_Rec").clearGridData();
        $("#lista_cierres_CR_Rec").trigger('reloadGrid');
        $("#lista_cierres_pendientes_CR_Rec").clearGridData();
        $("#lista_cierres_pendientes_CR_Rec").trigger('reloadGrid');
        setMensaje("#mensajeMR_Rec", "OBTENIENDO INFORMACION...", 1);
    },
            function (datar) {
                ejecutarSuccessDefault(datar, function (msg, datat) {
                    $("#id_fecha_h_CR_Rec").val(fec);
                    $("#mensajeMR_Rec").html(msg);
                    var obj = JSON.parse(datat);
                    $("#monto_total_CR_Rec").val((obj.total).toFixed(2));
                    $("#monto_total2_CR_Rec").val((obj.total2).toFixed(2));

                    $("#id_oficina_CR_Rec").val(obj.id_oficina);
                    var lista_cierres = obj.data1;
                    if (lista_cierres != null) {
                        for (var i in lista_cierres) {
                            lista_cierres[i].total = (lista_cierres[i].total).toFixed(2);
                        }

                        $("#lista_cierres_CR_Rec").jqGrid('setGridParam', {
                            data: lista_cierres
                        });
                        $("#lista_cierres_CR_Rec").trigger('reloadGrid');
                    }

                    var lista_cierres2 = obj.data2;
                    if (lista_cierres2 != null) {
                        for (var i in lista_cierres2) {
                            lista_cierres2[i].total = (lista_cierres2[i].total).toFixed(2);
                        }

                        $("#lista_cierres_pendientes_CR_Rec").jqGrid('setGridParam', {
                            data: lista_cierres2
                        });
                        $("#lista_cierres_pendientes_CR_Rec").trigger('reloadGrid');
                    }

                    adcoui("#btnRecargarCR_Rec", true);
                    adcoui("#btn_imprimir_CR_Rec", true);

                }, function (msg) {
                    $("#mensajeMR_Rec").html(msg);
                }, function (msg) {
                    $("#mensajeMR_Rec").html(msg);
                });
            }, function () {
        adcoui("#btnRecargarCR_Rec", false);
        adcoui("#btn_imprimir_CR_Rec", false);
    }, function () {}, false);

}

function cargarDetalleCR_Rec(idRecaudador) {
    cargaDinamicoComercial($("#idFlujoCR_Rec").val(), "editar", $("#divPadreCR_Rec"), {
        idRecaudador: idRecaudador
    });
}

function cargarCajasCerradasCR_Rec(tabla, pie) {
    var c = ['DNI', 'Recaudador', 'Monto'];
    var cm = [{
            name: 'dni',
            index: 'dni',
            width: 2,
            align: 'center'
        }, {
            name: 'nombre',
            index: 'nombre',
            width: 7,
            align: 'left'
        }, {
            name: 'total',
            index: 'total',
            sorttype: 'float',
            width: 4,
            align: 'right',
            sortable: true
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 600,
        caption: 'RECAUDADORES QUE REALIZARON CIERRE DE CAJA',
        height: 'auto',
        sortname: 'total',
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
}

function cargarCajasSinCerrarCR_Rec(tabla, pie) {
    var c = ['DNI', 'Recaudador', 'Monto', 'Grupo'];
    var cm = [
        { name: 'dni', index: 'dni', width: 2, align: 'center', search: true }, 
        { name: 'nombre', index: 'nombre', width: 7, align: 'left', search: true }, 
        { name: 'total', index: 'total', width: 4, align: 'right', search: true, sorttype: 'float', sortable: true }, 
        { name: 'grupo', index: 'grupo', hidden: true }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 600,
        caption: 'RECAUDADORES HABILITADOS (INCLUYE LOS RECAUDADORES QUE NO EST\xC1N RECAUDANDO ESTE D\xCDA)',
        height: 'auto',
        sortname: 'total',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 15,
        rowList: [15, 30, 45],
        viewrecords: true,
        viewGrid: true,
        pager: pie,
        grouping: true,
        groupingView: {
            groupField: ['grupo'],
            groupColumnShow: [false],
            groupCollapse: true,
            groupText: ['<b>{0}</b>'],
            groupOrder: ['asc']
        },
        gridComplete: function () {
            jQuery('#lista_cierres_pendientes_CR_Rec').jqGrid('groupingToggle', 'lista_cierres_pendientes_CR_Recghead_0');
        }
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}