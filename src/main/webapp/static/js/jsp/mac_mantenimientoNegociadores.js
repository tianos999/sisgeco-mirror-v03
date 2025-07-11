/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_rec_mantenimientoNegociadores(){
    crearComponentesMN_Mac();
    asignarEventosMN_Mac();
    iniciarMN_Mac();
}

function crearComponentesMN_Mac(){
    cargarTablaTipoMN_Mac("#listMN_Mac","#plistMN_Mac");
    $("#btnNuevoMN_Mac").button();
    estilizaBoton("#btnNuevoMN_Mac", BTN.NUEVO);
}

function asignarEventosMN_Mac(){    
    $("#btnNuevoMN_Mac").click(function(){
        cargaDinamicoComercial($("#idFlujoMN_Mac").val(),"accionMostrarNegociadorDetalle", $("#divPadreMN_Mac"), {
            idNegociador : "-1"
        });
    });    
}
    
function iniciarMN_Mac(){
    
}

function cargarDetalleMN_Mac(idNegociador){
    cargaDinamicoComercial($("#idFlujoMN_Mac").val(),"accionMostrarNegociadorDetalle", $("#divPadreMN_Mac"), {
        idNegociador : idNegociador
    });
}

function cargarTablaTipoMN_Mac(tabla, pie){
    var c = ['id','DNI','NOMBRES','HABILITADO','FECHA'];
    var cm = [
    {
        name:'id',
        index:'id',
        width:2,
        align:'center', 
        hidden:true, 
        search:false
    },{
        name:'dniNegociador',
        index:'dniNegociador',
        width:2,
        align:'center', 
        search:false
    },{
        name:'nombres',
        index:'nombres',
        width:7,
        align:'left', 
        search:true
    },{
        name:'flagHabilitado',
        index:'flagHabilitado',
        width:2,
        align:'center', 
        search:false
    },{
        name:'fechaAlta',
        index:'fechaAlta',
        width:2,
        align:'center', 
        search:false
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:600,
        caption: 'Mantenimiento Tablas de Negociadores',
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