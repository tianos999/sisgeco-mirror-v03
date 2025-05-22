function inicializar_ger_consultarPeriodoTAM(){
    crearTablaPeriodos_CPERI_TAM("#tablaPeriodos_CPERI_TAM","#ptablaPeriodos_CPERI_TAM");
}
function crearTablaPeriodos_CPERI_TAM(tabla, pie){
    var c = ['A\xD1O','MES','PERIODO','TASA','CERRADO'];
    var cm = [
        {
            name:'anio',
            index:'anio',
            width:2,
            align:'center', 
            hidden:true
        },

        {
            name:'mes',
            index:'mes',
            width:2,
            align:'center',
            hidden:true
        },

        {
            name:'periodo',
            index:'periodo',
            width:2,
            align:'left',
            search:true
        },
        {
            name:'tasa',
            index:'tasa',
            width:2,
            align:'center'
        },
        {
            name:'cerrado',
            index:'cerrado',
            width:1,
            align:'center',
            search:false
        }
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:670,
        caption: 'PERIODOS',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 12, 
        rowList: [12,24,36], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}