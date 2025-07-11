/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_ventaAguaConsultarRecuperoPendiente(){
    crearComponentesVACRP_Mac();
    asignarEventosVACRP_Mac();    
    iniciarVACRP_Mac();
}

function crearComponentesVACRP_Mac(){
    $("#btnNuevoVACRP_Mac").button();
    estilizaBoton("#btnNuevoVACRP_Mac", BTN.BUSCAR);
}

function asignarEventosVACRP_Mac(){
    $("#btnNuevoVACRP_Mac").click(function(){
        cargaDinamicoComercial($("#txtHFlujoVACRP_Mac").val(), 'recargar', '#divPadreVACRP_Mac');
    });
}

function iniciarVACRP_Mac(){
    crearTablaVACRP_Mac("#tablaVACRP_Mac", "#ptablaVACRP_Mac")
}


function crearTablaVACRP_Mac(tabla, pie){    
    var c = ['Codigo Venta', 'Solicitud','Suministro','Provincia', 'Provincia','Distrito','Distrito','Cantidad','Precio','Concepto','Concepto'];
    var cm =[ {
        name:'codigoVenta',
        index:'codigoVenta',
        sorttype:"int",
        key:true,
        width:1,
        align:'center'
    },{
        name:'numSolicitud',
        index:'numSolicitud',
        sorttype:"int",
        width:1,
        align:'center'
    },{
        name:'numInscripcion',
        index:'numInscripcion',
        sorttype:"int",
        width:1,
        align:'center'
    },{
        name:'idProvincia',
        index:'idProvincia',
        sorttype:"int",
        hidden:true, 
        width:1,
        align:'center'
    },{
        name:'descProvincia',
        index:'descProvincia',
        width:1,
        align:'center'
    },{
        name:'idDistrito',
        index:'idDistrito',
        sorttype:"int",
        hidden:true, 
        width:1,
        align:'center'
    },{
        name:'descDistrito',
        index:'descDistrito',
        width:1,
        align:'center'
    },{
        name:'cantidad',
        index:'cantidad',
        sorttype:"int",
        width:1,
        align:'right'
    },{
        name:'precioM3',
        index:'precioM3',
        width:1,
        align:'right'
    },{
        name:'idConcepto',
        index:'idConcepto',
        sorttype:"int",
        hidden:true, 
        width:1,
        align:'center'
    },{
        name:'descConcepto',
        index:'descConcepto',
        width:3,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:740,
        caption: 'RECUPEROS PENDIENTES',
        height: 'auto', 
        sortname:'codigoVenta',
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