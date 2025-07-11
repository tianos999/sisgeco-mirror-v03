/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */


function inicializaRolPre(){
    inicializaComponentesARP_SEG();
    
}

function inicializaComponentesARP_SEG(){
    $("#btnNuevo_ARP").button();
    $("#btnSalir_ARP").button();
    estilizaBoton("#btnNuevo_ARP",BTN.NUEVO);
    estilizaBoton("#btnSalir_ARP",BTN.CANCELAR);
    creaTablaRolesPre($("#tab_rolP_Seg"),$("#pListRolesPre"));
    saltoSiguiente("#desRolPreNRP_SEG", "#btnGuardaNRP_SEG");
    saltoSiguiente("#btnAddRolesNRP_SEG","#txtIdRolNRP_SEG");
    $("#btnNuevo_ARP").click(function(){
        cargaPantallaNuevoRolPre();
    });
    
    $("#btnSalir_ARP").click(function(){
        cerrarPestania();
    });
}

function creaTablaRolesPre(tabla,pie){
    var c = ['IdRol','Nro Rol','Descripcion'];
    var cn = [   
     
    {    
        name:'idRolHide',
        index:'idRolHide',
        width:1,
        align:'center', 
        sorttype:'int',
        hidden:true
    },
    {    
        name:'idRolPre',
        index:'idRolPre',
        width:1,
        align:'center'
    },
    {    
        name:'descripcionRolPre',
        index:'descripcionRolPre',
        width:3,
        align:'center'
    }];

    tableToGrid(tabla, {
        colNames:c, 
        colModel:cn, 
        width:400,
        caption: 'Lista de Roles Predeterminados',
        height: 'auto', 
        sortname:'idRolHide',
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

function cargaPantallaNuevoRolPre(){
    cargaDinamicoComercial($("#idFlujo_ARP").val(),"nuevoRolPre", $("#admRol_Seg"),{ });    
}
function cargarDetalleRolPredeteminado(nroRolPredeterminado){
    
    cargaDinamicoComercial($("#idFlujo_ARP").val(),"editaRolPre", $("#admRol_Seg"),{
        nroRolPredeterminado:nroRolPredeterminado
    });    
}