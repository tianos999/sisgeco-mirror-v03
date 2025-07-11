/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_rec_mantenimientoSupervisores(){
    crearComponentesMS_Rec();
    asignarEventosMS_Rec();
    iniciarMS_Rec();
}

function crearComponentesMS_Rec(){
    cargarTablaTipoMS_Rec("#listMS_Rec","#plistMS_Rec");
    $("#btnNuevoMS_Rec").button();
    estilizaBoton("#btnNuevoMS_Rec", BTN.NUEVO);
}

function asignarEventosMS_Rec(){    
    $("#btnNuevoMS_Rec").click(function(){
        cargaDinamicoComercial($("#idFlujoMS_Rec").val(),"accionMostrarSupervisorDetalle", $("#divPadreMS_Rec"), {idSupervisor : "-1"});
    });    
}
    
function iniciarMS_Rec(){
    
}

function cargarDetalleMS_Rec(idSupervisor){
    cargaDinamicoComercial($("#idFlujoMS_Rec").val(),"accionMostrarSupervisorDetalle", $("#divPadreMS_Rec"), {
        idSupervisor : idSupervisor
    });
}

function cargarTablaTipoMS_Rec(tabla, pie){
    var c = ['ID','DNI','Supervisor','Provincia-Distrito','Oficina','Habilitado'];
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
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:600,
        caption: 'Mantenimiento Tablas de Supervisores',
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