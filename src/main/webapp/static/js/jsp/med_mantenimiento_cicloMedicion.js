function inicializar_med_mantenimiento_cicloMedicion(){
    
}
function cargarTablaCicloMedicion_med(tabla, pie){        
    var c = ['ID','Ciclo','Periodo','Descripci&oacute;n','Lugar','Cr&iacute;ticas','Cr&iacute;t. Levant.','At&iacute;picas','At&iacute;p. Levant.','Ciclo Cerrado'];
    var cm = [{
        name:'id',
        index:'id',
        width:40,
        align:'center', hidden:true
    },{
        name:'idCicloMedi',
        index:'idCicloMedi',
        width:60,sortable: false,
        align:'center'
    },{
        name:'period',
        index:'period',
        width:60,sortable: false,
        align:'center'
    },{
        name:'descrip',
        index:'descrip',sortable: false,
        width:120,
        align:'center'
    },{
        name:'lugar',
        index:'lugar',sortable: false,
        width:160,
        align:'center'
    },
    {
        name:'numCrit',
        index:'numCrit',sortable: false,
        width:60,
        align:'center'
    },
    {
        name:'numCriticasLeva',
        index:'numCriticasLeva',sortable: false,
        width:80,
        align:'center'
    },
    {
        name:'numAtip',
        index:'numAtip',sortable: false,
        width:60,
        align:'center'
    },
    {
        name:'numAtipicasLeva',
        index:'numAtipicasLeva',sortable: false,
        width:80,sorttype:"int",
        align:'center'
    },
    {
        name:'flagCie',
        index:'flagCie',sortable: false,
        width:100,
        align:'center'
    }
];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:650,
        caption: 'Mantenimiento Ciclos Medici&oacute;n',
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
  $(tabla).trigger('reloadGrid');  
  $.addBtnImprimir(tabla);
}
function after_ready_med_mantenimiento_cicloMedicion(tablaCicloMedi,ptablaCicloMedi){
    cargarTablaCicloMedicion_med(tablaCicloMedi,ptablaCicloMedi);
}