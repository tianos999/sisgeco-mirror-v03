/* 
 * @autor pk
 */
function inicializar_mac_mantenimientoServicio(){
    $("#btnNuevoServMS_Mac").click(function(){        
        cargaDinamicoComercial($("#idFlujoMS_Mac").val(), "accionNuevoServicioDetalle", "#divPadreMS_Mac", {});
    });    
}
function actualizarServicioMS_Mac(numServicio){        
    cargaDinamicoComercial($("#idFlujoMS_Mac").val(), "accionAdministrarServicioDetalle", "#divPadreMS_Mac", {
        numServicio:numServicio
    });
}
function after_ready_mac_mantenimientoServicio(){
    $("#btnNuevoServMS_Mac").button();
    estilizaBoton("#btnNuevoServMS_Mac",BTN.NUEVO);
    crearTablaServiciosMS_Mac("#listaServiciosMS_Mac","#plistaServiciosMS_Mac");
}

function crearTablaServiciosMS_Mac(tabla, pie){
    var c = ['Id','Num Servicio','Servicio', 'Area','Precio','Genera Pago'];
    var cm = [{
        name:'id',
        index:'id',
        width:3,
        align:'center', 
        hidden:true
    },{
        name:'acc',
        index:'acc',
        width:3,
        align:'center'
    },{
        name:'desc',
        index:'desc',
        width:8,
        align:'left'
    },{
        name:'area',
        index:'area',
        sorttype:"int",
        width:2,
        align:'center'
    },
    {
        name:'precio',
        index:'precio',
        width:2,
        align:'center'
    },{
        name:'pago',
        index:'pago',
        width:2,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:650,
        caption: 'Servicios',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        
        hidegrid: false,
        pager: pie
    });
    $(tabla).navGrid(pie, {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
    $(tabla)[0].triggerToolbar();
    $.addBtnImprimir(tabla);
}