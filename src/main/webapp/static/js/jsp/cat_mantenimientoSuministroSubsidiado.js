/* 
 * @autor EYLER CRUZ
 */
function inicializar_cat_mantenimientoSuministroSubsidiado() {
    crearTablaSuministroSubsidiado("#listaSuministroSubsidiados", "#plistaSuministroSubsidiados");
    $("#btnNuevoMSS_Cat").button();
    estilizaBoton("#btnNuevoMSS_Cat", BTN.NUEVO);
    $("#btnNuevoMSS_Cat").click(function () {
        cargaDinamicoComercial($("#idFlujoMSS_Cat").val(), "accionAdministrarSuministroSubsidiadoDetalle", "#divPadreMSS_Cat", {
            idCorrSuministroSubsidiado:0
        });
    });
}

 function actualizar_MSS(idCorrSuministroSubsidiado) {
 cargaDinamicoComercial($("#idFlujoMSS_Cat").val(), "accionAdministrarSuministroSubsidiadoDetalle", "#divPadreMSS_Cat", {
 idCorrSuministroSubsidiado: idCorrSuministroSubsidiado
 
 });
 }


function cargarDetalle_MSS(numero) {
    
}

function crearTablaSuministroSubsidiado(tabla, pie) {
       

    var c = ['id', 'suministro', 'titular', 'direccion', 'fecha Vigencia'];
    var cm = [
        {
            name: 'idCorrSuministroSubsidiado',
            index: 'idCorrSuministroSubsidiado',
            width: 1,
            align: 'center'

        }, {
            name: 'numInscripcion',
            index: 'numInscripcion',
            width: 1,
            align: 'center'

        }, {
            name: 'nombreTitularSuministro',
            index: 'nombreTitularSuministro',
            width: 2,
            align: 'left'

        }, {
            name: 'direccionTitularSuministro',
            index: 'direccionTitularSuministro',
            width: 2,
            align: 'left'

        }, {
            name: 'fechaVigencia',
            index: 'fechaVigencia',
            width: 1,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        caption: 'Suministro',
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