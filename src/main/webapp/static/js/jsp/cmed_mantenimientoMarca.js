function inicia_cmed_mantenimientoMarca(){
    $("#btnNuevaMarcaMM").button();
    $("#btnNuevaMarcaMM").click(function(){
        cargaDinamicoComercial($("#id_flujo_MM").val(),"cargarAdminMarca","#div_Det_Tabla_Marca");
    });
    cargarTablaMarcas_Cmed("#tablaMarca", "#ptablaMarca");
}
function cargarTablaMarcas_Cmed(tabla, pie){
    estilizaBoton("#btnNuevaMarcaMM", BTN.NUEVO);
    var c = ['ID','ID','DESCRIPCI&Oacute;N'];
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
        width:4,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:400,
        caption: 'Mantenimiento Marcas',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        
        pager: pie
    });
    $.addFuncBuscar(tabla);    
    $(tabla).trigger('reloadGrid');        
    $.addBtnImprimir(tabla);
}    

function cargarVentAdminMarca(idM,descM ){
    cargaDinamicoComercial($("#id_flujo_MM").val(),"cargarAdminMarca","#div_Det_Tabla_Marca",{
        idMarca:idM, 
        desc: descM
    });
}