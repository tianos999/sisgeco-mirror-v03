function inicializar_ger_mantenimientoPeriodos(){
    $("#btnNuevoPeriodo").button();
    estilizaBoton("#btnNuevoPeriodo", BTN.NUEVO);
    crearTablaPeriodos_Cat("#tablaPeriodos","#ptablaPeriodos");
    $("#btnNuevoPeriodo").click(function(){
        var data = new Object();
        cargaDinamicoComercial($("#id_flujo_Mant_Periodo").val(),"cargarAdminPeriodo","#div_Mant_Periodo",data);
    });
}
function crearTablaPeriodos_Cat(tabla, pie){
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
function cargarVentAdminPeriodo(anio,mes,tasa,cerrado ){
    var data = new Object();
    data.anio = anio;
    data.mes = mes;
    data.tasa = tasa;
    data.cerrado = cerrado;
    cargaDinamicoComercial($("#id_flujo_Mant_Periodo").val(),"cargarAdminPeriodo","#div_Mant_Periodo",data);
}