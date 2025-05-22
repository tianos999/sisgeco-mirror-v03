/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function iniciaMMB_SEG(){
    $("#btnNuevoMMB_SEG").button();
    $("#btnSalirMMB_SEG").button();
    estilizaBoton($("#btnNuevoMMB_SEG"),BTN.NUEVO);
    estilizaBoton($("#btnSalirMMB_SEG"),BTN.CANCELAR);
    creaComponentesMMB_SEG();
}

function creaComponentesMMB_SEG(){
    creatablaMMB_SEG("#tablaMMB_SEG","#pLstaMMB_SEG");
    $("#btnNuevoMMB_SEG").click(function(){
        cargaPantallaNuevo_MMB_SEG();
        });
    $("#btnSalirMMB_SEG").click(function(){
        cerrarPestania();
    });
    
}
function creatablaMMB_SEG(tabla,pie){
    var c=['nro','N° Motivo de Bloqueo','Descripcion'];
    var cn=[
    {    
        name:'idMotivoBloqueoH',
        index:'idMotivoBloqueo',
        width:1,
        align:'center', 
        sorttype:'int',
        hidden:true
    },      
    {    
        name:'idMotivoBloqueo',
        index:'idMotivoBloqueo',
        width:3,
        align:'center'
        
    },
    {    
        name:'desMotivoBloqueo',
        index:'desMotivoBloqueo',
        width:3,
        align:'center' 
        
    },
    ];
    
    tableToGrid(tabla,{
        colNames:c, 
        colModel:cn, 
        width:400,
        caption: 'Motivos de Bloqueos',
        height: 'auto', 
        sortname:'idMotivoBloqueoH',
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
}

function cargaPantallaNuevo_MMB_SEG(){
    cargaDinamicoComercial($("#idFlujoMMB_SEG").val(),"nuevoMotivoBloqueo", $("#divPadreMMB_SEG"),{ });  
}
         
function cargarDetallemotivoBloqueo_SEG(numMotivoBloqueo_MMB){
    cargaDinamicoComercial($("#idFlujoMMB_SEG").val(), "editaMotivoBloqueo",  $("#divPadreMMB_SEG"),{ numMotivoBloqueo:numMotivoBloqueo_MMB});
}