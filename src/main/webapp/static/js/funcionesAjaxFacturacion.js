//FUNCIONES AJAX MAIN
function crearTablaMSCDD_Fac(){
    $("#tablaMSCDD_Fac").html("<table id='listMSCDD_Fac' class='w100'></table><div id='plistMSCDD_Fac' class='w100'></div>");
    jQuery("#listMSCDD_Fac").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        width:350,                
        rowNum: 5,
        rowList: [5,10],
        colNames:['Diametro','Valor Asignado','<img src=\u0027imagenes/edit.gif\u0027/>','<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel:[            
        {
            name:'diametro',
            index:'diametro',sorttype:"int",
            width:10,
            align:'left'
        },

        {
            name:'valasig',sorttype:"int",
            index:'valasig',
            width:10,
            align:'left'
        },

        {
            name:'edit',
            index:'edit',
            width:4,
            align:'center',
            sortable:false
        },            

        {
            name:'del',
            index:'del',
            width:4,
            align:'center', 
            sortable:false
        }            
        ],
        pager: "#plistMSCDD_Fac",
        viewrecords: true,
        sortname: 'diametro',
        hidegrid: false,
        caption:"DIAMETROS ASIGNADOS"
    });       
    $.addBtnImprimir("#listMSCDD_Fac");
}
//FUNCION crearTablaGrupo_Cat PASO DONDE DEBERIA IR: funcionesAjaxCatastro.js
/*function crearTablaGrupo_Cat(tabla, pie){
    var c = ['ID','NUM GRUPO','DESCRIPCI&Oacute;N'];
    var cm = [
    {
        name:'id',
        index:'id',
        width:3,
        align:'center', 
        hidden:true
    },
    {
        name:'idGrupo',
        index:'idGrupo', 
        width:5,
        align:'center'
    },
    {
        name:'descripcion',
        index:'descripcion', 
        width:20
    }
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:650,
        caption: 'GRUPOS',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 15, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        pager: pie
    });
   $(tabla).trigger('reloadGrid');        
}
*/
function crearTablaMC_Fac(data){
    $("#divTablaCategoriaMC_Fac").html("<table id='listCategoriasMC_Fac' class='w100'></table><div id='plistCategoriasMC_Fac' class='w100'></div>");               
    jQuery("#listCategoriasMC_Fac").jqGrid({ 
        data: data,
        datatype: "local",            
        url: 'clientArray',
        cellsubmit:'clientArray',
        caption:'CATEGORIAS',
        height: "auto",
        width:720,            
        rowNum: 10,
        rowList: [5,10,15],
        colNames:['CATEGOR&Iacute;A','DESCRIPCI&Oacute;N','CLASE','ABRV', 'VOL. MINIMO','VOL. ASIGNADOS'],
        colModel:[
        {
            name:'idCat',
            index:'idCat',
            width:3,
            align:'center'                 
        },
        {
            name:'descripcion',
            index:'descripcion',
            width:5,
            align:'left'                  
        },
        {
            name:'descClaseUnidUso',
            index:'descClaseUnidUso',
            width:3,
            align:'center'
        },
        {
            name:'abreviatura',
            index:'abreviatura',
            width:2,
            align:'left'
        },
        {
            name:'volumenMinimo',
            index:'volumenMinimo',
            width:2,
            align:'center'
        },
        {
            name:'volumenesAsignados',
            index:'volumenesAsignados',
            width:4,
            align:'center',
            sortable:false
        }
        ],
        pager: "#plistCategoriasMC_Fac",
        hidegrid: false,
        viewrecords: true                   
    });    
    $.addBtnImprimir("#listCategoriasMC_Fac");
}


function crearTablaMDAT_Fac(data){    
    $("#divTablaAmbitoTarifaMDAT_Fac").html("<table id='listDistritoAmbitoTarifa_Fac' class='w100'></table><div id='plistDistritoAmbitoTarifa_Fac' class='w100'></div>");               
    jQuery("#listDistritoAmbitoTarifa_Fac").jqGrid({ 
        data: data,
        datatype: "local",            
        url: 'clientArray',
        cellsubmit:'clientArray',
        caption:'AMBITOS TARIFARIOS',
        height: "auto",
        width:400,            
        rowNum: 10,
        rowList: [5,10],
        colNames:['ID','DESCRIPCI&Oacute;N'],
        colModel:[
        {
            name:'idAmbitoTarifario',
            index:'idAmbitoTarifario',
            width:5,
            align:'center'                 
        },       
        {
            name:'descripcion',
            index:'descripcion',
            width:20,
            align:'center'
        }
        ],
        pager: "#plistDistritoAmbitoTarifa_Fac",
        hidegrid: false,
        viewrecords: true            
    });   
    $.addBtnImprimir("#listDistritoAmbitoTarifa_Fac");
}

    

//FIN MANTENIMIENTO AMBITO TARIFARIO RANGO

//AMBITO CATEGORIA
function crearTablaMAT_Fac(tabla, pie){    
    var c = ['ID','ID AMBITO','CARGO FIJO','DESCRIPCI&Oacute;N'];
    var cm = [{
        name:'id',
        index:'id',
        width:3,
        align:'center', 
        hidden:true
    },{
        name:'acc',
        index:'acc',
        width:2,
        align:'center'
    },{
        name:'carfijo',
        index:'carfijo',
        width:2,
        align:'center'
    },{
        name:'desc',
        index:'desc',
        width:5,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:500,
        caption: 'Ambitos Tarifarios',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');        
    $.addBtnImprimir(tabla);
}
// FIN AMBITO CATEGORIA

// CONSULTA AVANCE CONSUMO IMPORTE


// FIN CONSULTA AVANCE CONSUMO IMPORTE