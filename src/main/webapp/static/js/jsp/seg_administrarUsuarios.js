/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */


function inicia_administrarUsuarios(){
    $("#btnNuevo_ADU").button();
    $("#btnSalir_ADU").button();
    estilizaBoton("#btnNuevo_ADU", BTN.NUEVO);
    estilizaBoton("#btnSalir_ADU", BTN.CANCELAR);
    creaComponentesADU();
}

function creaComponentesADU(){
    creaTablaUsu("#listUsu_IUS","#plistUsuario");
    $("#btnNuevo_ADU").click(function(){
        cargaPantallaNvoUsu();
    })    ;
    $("#btnSalir_ADU").click(function(){
        cerrarPestania();
    })    ;
}
function creaTablaUsu(tabla,pie){
     
    var c = ['Id Usuario','Tipo Usuario','Nombres', 'Apellidos', 'Entidad','\xBFHabilitado\x3F'];
    var cn = [   
        
     {    
        name:'idUsuario',
        index:'idUsuario',
        width:2,
        align:'center', 
        sorttype:'int'
    },
    {    
        name:'tipoUsuario',
        index:'tipoUsuario',
        width:3,
        align:'center', 
        sorttype:'int'     
    },
   
    {
        name:'nombres',
        index:'nombres',
        width:4,
        align:'center'       
    },      
    {
        name:'apellidos',
        index:'apellidos',
        width:4,
        align:'center'
      
    },

    {
        name:'entidad',
        index:'entidad',
        width:3,
        align:'center'
    },
    
    {
        name:'habilitado',
        index:'habilitado',
        width:2,
        align:'center',
        search:false
        
    }
    ];
    
     tableToGrid(tabla, {
        colNames:c, 
        colModel:cn, 
        width:600,
        caption: 'Lista de Usuarios',
        height: 'auto', 
        sortname:'idUsuario',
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

   
}

function cargaPantallaNvoUsu(){
    cargaDinamicoComercial($("#idFlujoADU").val(),"nuevoUsu", $("#divAdmUsu_ADU"),{ });    
}



function cargarDetalle_IUS(idUsuario){
    
    cargaDinamicoComercial($("#idFlujoADU").val(),"editarUsu", $("#divAdmUsu_ADU"), {
        idUsuario : idUsuario
    });
}
