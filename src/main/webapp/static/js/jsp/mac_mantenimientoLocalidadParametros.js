/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var listaIdLocalidad=[];
function inicio_mac_mantenimientoLocalidadParametros(){
    crearComponentesMLP_Mac();
    asignarEventosMLP_Mac();

}

function editarLocalidadParametrosMLP_Mac(idCorrLocalidadParametro){
    //alert("editar");
    //var idCorrLocalidad=idCorrLocalidadParametro;
    cargaDinamicoComercial($("#idFlujoMLP_Mac").val(),'accionEditarLocalidadParametros','#divPadreMLP_Mac', {
        idCorrLocalidadParametro:idCorrLocalidadParametro
    });
}

function crearComponentesMLP_Mac(){    
    crearTablaLocalidadParametroMLP_Mac('#listaLocalidadParametrosMLP_Mac', '#plistaLocalidadParametrosMLP_Mac');    
    $("#btnNuevoMLP_Mac").button();
    estilizaBoton("#btnNuevoMLP_Mac", BTN.NUEVO);    
}

function crearTablaLocalidadParametroMLP_Mac(tabla, pie){
    var c = ['ID Localidad Parametro','ID Localidad','Localidad',
    '1 Inicio','1 Fin',
    '2 Inicio','2 Fin',
    '1 Inicio','1 Fin',
    '2 Inicio','2 Fin',
    'Neg.', 'Ins.'];
        
    var cm = [{
        name:'idCorrLocalidadParametro',
        index:'idCorrLocalidadParametro',
        width:1,
        align:'center',
        hidden:true
    },{
        name:'idCorrLocalidad',
        index:'idCorrLocalidad',
        width:2,
        align:'center',
        hidden:true,
        sorttype:'int'
    },{
        name:'descLocalidad',
        index:'descLocalidad',
        width:2,
        align:'center'
        
    },{
        name:'horarioNegociacion01Inicio',
        index:'horarioNegociacion01Inicio',
        width:2,
        align:'center'
    },{
        name:'horarioNegociacion01Fin',
        index:'horarioNegociacion01Fin',
        width:2,
        align:'center'
    },{
        name:'horarioNegociacion02Inicio',
        index:'horarioNegociacion02Inicio',
        width:2,
        align:'center'
    },{
        name:'horarioNegociacion02Fin',
        index:'horarioNegociacion02Fin',
        width:2,
        align:'center'
    },{
        name:'horarioInspeccion01Inicio',
        index:'horarioInspeccion01Inicio',
        width:2,
        align:'center'
    },{
        name:'horarioInspeccion01Fin',
        index:'horarioInspeccion01Fin',
        width:2,
        align:'center'
    },{
        name:'horarioInspeccion02Inicio',
        index:'horarioInspeccion02Inicio',
        width:2,
        align:'center'
    },{
        name:'horarioInspeccion02Fin',
        index:'horarioInspeccion02Fin',
        width:2,
        align:'center'
    },{
        name:'intervaloNegociaciones',
        index:'intervaloNegociaciones',
        width:1,
        align:'center'
    },{
        name:'intervaloInspecciones',
        index:'intervaloInspecciones',
        width:1,
        align:'center'
    }
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:750,
        caption: 'PARAMETROS DE LOCALIDADES',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,        
        hidegrid: false,
        pager: pie,
        sortname:'idCorrLocalidad'
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
            
    insertarColumnaGrupoHeader("#listaLocalidadParametrosMLP_Mac",
    creaArrayGroupHeader(["horarioNegociacion01Inicio",4,"Horarios de negociaci\xf3n",
        "horarioInspeccion01Inicio",4,"Horarios de inspecci\xf3n",
        "intervaloNegociaciones",4,"Intervalo"]));    
}

function asignarEventosMLP_Mac(){
    $("#btnNuevoMLP_Mac").click(function(){
        obtenetListaIdLocalidad();
        cargaDinamicoComercial($("#idFlujoMLP_Mac").val(), "accionNuevoLocalidadParametros", "#divPadreMLP_Mac",{
            listaIdLocalidad:JSON.stringify(listaIdLocalidad)
        });                    
    });
}
function obtenetListaIdLocalidad(){
    var data = $("#listaLocalidadParametrosMLP_Mac").getGridParam('data');
    if(data.length>0)
        for(var i in data)
            listaIdLocalidad[i]=data[i].idCorrLocalidad;
    else
        listaIdLocalidad[0]=-1;
        
}


