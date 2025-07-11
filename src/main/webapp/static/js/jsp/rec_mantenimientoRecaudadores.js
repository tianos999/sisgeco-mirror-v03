/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_rec_mantenimientoRecaudadores(){
    crearComponentesMR_Rec();
    asignarEventosMR_Rec();
    iniciarMR_Rec();
}

function crearComponentesMR_Rec(){
    cargarTablaTipoMR_Rec("#listMR_Rec","#plistMR_Rec");
    $("#btnNuevoMR_Rec").button();
    estilizaBoton("#btnNuevoMR_Rec", BTN.NUEVO);
}

function asignarEventosMR_Rec(){    
    $("#btnNuevoMR_Rec").click(function(){
        cargaDinamicoComercial($("#idFlujoMR_Rec").val(),"nuevo", $("#divPadreMR_Rec"), { });
    });
}
    
function iniciarMR_Rec(){
    
}

function cargarDetalleMR_Rec(idRecaudador){
    cargaDinamicoComercial($("#idFlujoMR_Rec").val(),"editar", $("#divPadreMR_Rec"), {
        idRecaudador : idRecaudador
    });
}

function cargarTablaTipoMR_Rec(tabla, pie){
    var c = ['ID','DNI','Recaudador','Provincia-Distrito','Oficina','Habilitado','Cars'];
    var cm = [{
        name:'id',
        index:'id',
        width:2,
        align:'center', 
        hidden:true, 
        search:false
    },{
        name:'dni',
        index:'dni',
        width:2,
        align:'center', 
        search:true
    },{
        name:'nombres',
        index:'nombres',
        width:7,
        align:'left', 
        search:true
    },{
        name:'descZona',
        index:'descZona',
        width:4,
        align:'center', 
        search:true
    },{
        name:'descOficina',
        index:'descOficina',
        width:4,
        align:'center', 
        search:true
    },{
        name:'habilitado',
        index:'habilitado',
        width:2,
        align:'center', 
        search:false
    },{
        name:'cars',
        index:'cars',
        width:2,
        align:'center', 
        search:false
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:600,
        caption: 'Mantenimiento Tablas de Recaudadores',
        height: 'auto', 
        sortname:'nombres',
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        
        pager: pie
    }); 
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}