/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicia_administrarRoles(){
    $("#btnNuevo_ADR").button();
    $("#btnSalir_ADR").button();
    estilizaBoton("#btnNuevo_ADR",BTN.NUEVO);
    estilizaBoton("#btnSalir_ADR" ,BTN.CANCELAR);
    saltoSiguiente("#txtIdStma_ADR", "#txtNomRol_ADR");
    saltoSiguiente("#txtNomRol_ADR", "#chkSubRol");
    crearComponentesADR();
         
    $("#txtIdStma_ADR").focus();
}

function crearComponentesADR(){
    
    creaTablaRoles($("#tablaRoles_ADR"), $("#plistRoles_ADR"));
    $("#btnNuevo_ADR").click(function(){
        cargaPantallaNvoRol();
    })
    
    $("#btnSalir_ADR").click(function(){
        cerrarPestania();
    })
    
}

function cargaPantallaNvoRol(){

    cargaDinamicoComercial($("#idFlujo_Rol").val(),"nuevoRol", $("#divAdmRol_ADR"));    
}

function creaTablaRoles(tabla,pie){

    var c = ['N\xB0 de Rol','Descripci&oacute;n','Rol Padre', 'IdSistema'];
    var cn = [
    {
        name:'numRol',
        index:'numRol',
        width:1,
        align:'center',
        search: false,
        sorttype: function(a){
            return parseInt($(a).text());
        }
    },
    {
        name:'desRol',
        index:'desRol',
        width:3,
        align:'center',
        search:true
    },
    {
        name:'desRolPadre',
        index:'desRolPadre',
        width:3,
        align:'center',
        search: true
    },
    
    {
        name:'desSistema',
        index:'desSistema',
        width:3,
        align:'center',
        search: true
    }    
    ];
        
    tableToGrid(tabla, {
        datatype: "local",
        caption:'Lista de Roles',
        width:600,
        height:'auto',
        rowNum: 10,
        rowList: [10],
        viewrecords: true,
        view:true,
        colNames:c,
        colModel:cn,
        sortname:'numRol',
        sortorder:'asc',
        hidegrid: false,        
        pager:pie,
        scroll:false
    });
    $(tabla).trigger("reloadGrid"); 
    $.addFuncBuscar(tabla);
}


function cargarDetalleRol_ADR(numRol){
    cargaDinamicoComercial($("#idFlujoADR").val(),"editaRol", $("#divAdmRol_ADR"), {
        numRol : numRol
    });
}

