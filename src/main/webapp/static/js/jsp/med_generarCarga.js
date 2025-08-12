var arrayGrupos =new Array();
function inicializar_med_generarCarga(idProvincia,idDistrito){
    $("#btnAtrasGC_Med").button();
    $("#btnGruposGC_Med").button();    
    $("#btnEnviarGC_Med").button();    
    
    $("#btnAtrasGC_Med").click(function(){
        cargaDinamicoComercial($("#id_flujo_generarCarga").val(),"accionAtrasCargaMedicion","#generarCargaInicialPadre",null);        
    });
    
    $("#btnGruposGC_Med").click(function(){
        $("#dialog-gruposGC_Med").dialog('open');
    });
    $("#btnEnviarGC_Med").click(function(){
        var dataToSendTmp = new Array();
        dataToSendTmp= eval($("#list_SuministrosGC_Med").getGridParam('data'));
        var dataToSend = new Array();
        for(var i in dataToSendTmp){
            if(dataToSendTmp[i].selc=="SI"){
                dataToSend.push(dataToSendTmp[i]);
            }
        }
        
        if(dataToSend.length>0){
            var dataSumToSend= JSON.stringify(dataToSend);
            var data = new Object();
            data.idProvincia = idProvincia;
            data.idDistrito = idDistrito;
            data.dataSum = JSON.stringify(dataToSend);
            ajaxGeneral("generarCargaServSuminSinMedCateNoDom.htm", data, function(){
                $("#mensaje_TablaSuministro_GC_Med").html("<span class='lbinfo2'>REGISTRANDO ... </span>");
                $("#btnEnviarGC_Med").button('option','disabled',true);                    
            }, function(datar){                    
                ejecutarSuccessDefault(datar, function(msg,data){
                    $("#mensaje_TablaSuministro_GC_Med").html(msg);
                        
                }, function(msg){
                    $("#mensaje_TablaSuministro_GC_Med").html(msg);
                    $("#btnEnviarGC_Med").button('option','disabled',false);
                }, function(msg){
                    $("#mensaje_TablaSuministro_GC_Med").html(msg);
                    $("#btnEnviarGC_Med").button('option','disabled',false);
                });            
            }, function(){

                }, function(){

                });
        }else{
    }
    
    });
}
function crearVentanasGC_Med(){
    $("#dialog-gruposGC_Med").dialog('destroy');
    $("#dialog-gruposGC_Med").dialog({
        autoOpen: false,
        height: 'auto',
        width: 450,
        modal: true,
        resizable: false,
        open: function(){
            $(".ui-dialog-titlebar-close").hide();            
        }, 
        closeOnEscape : false,
        buttons: {
            OK: function() {
                comprobarCambiosGruposGC_Med();
                $( this ).dialog( "close" );                
            },
            CANCELAR: function() {
                //seleccinar aquellos que tengan el grupo indicado                
                $("#list_GruposGC_Med").clearGridData();                
                $("#list_GruposGC_Med").jqGrid('setGridParam',{
                    data:arrayGrupos
                });
                $("#list_GruposGC_Med").trigger('reloadGrid');
                $( this ).dialog( "close" );                
            }
        },
        close: function() {

        }
    });
}

function updateSelcSumGC_Med(objUp){
    //RECIBE UN OBJETO ACTUALIZAR num_grupo=num_grupo DE GRUPO Y SELC (SI NO)
    var dataUpSum = eval($("#list_SuministrosGC_Med").getGridParam('data'));
    for(var i in dataUpSum){
        for(var j in objUp){
            if(dataUpSum[i].num_grupo==objUp[j].num_grupo){
                dataUpSum[i].selc= objUp[j].selc;
                break;
            }
        }    
    }
    $("#list_SuministrosGC_Med").clearGridData();                
    $("#list_SuministrosGC_Med").jqGrid('setGridParam',{
        data:dataUpSum
    });
    $("#list_SuministrosGC_Med").trigger('reloadGrid');        
}
function comprobarCambiosGruposGC_Med(){
    //seleccinar aquellos que tengan el grupo indicado
    var dataUp  = new Array();        
    var dataOld = new Array();

    dataUp= eval($("#list_GruposGC_Med").getGridParam('data'));
    for(var i in arrayGrupos){
        var ob = new Object();
        ob.id= arrayGrupos[i].id.toString();
        ob.descripcion= arrayGrupos[i].descripcion;
        ob.selc= arrayGrupos[i].selc;
        dataOld[i]=ob;
    }
    //var dataUpSum = eval($("#list_SuministrosGC_Med").getGridParam('data'));
    var toUp= new Array();
    for(var i in dataUp){
        if(dataUp[i].selc!=dataOld[i].selc){                
            var obj = new Object();
            obj.num_grupo= dataUp[i].id;
            obj.selc= dataUp[i].selc; 
            toUp.push(obj);
        }
    }
    if(toUp.length>0){
        updateSelcSumGC_Med(toUp);
    }

    arrayGrupos =new Array();
    for(var i in dataUp){
        var ob = new Object();
        ob.id= dataUp[i].id.toString();
        ob.descripcion= dataUp[i].descripcion;
        ob.selc= dataUp[i].selc;
        arrayGrupos[i]=ob;
    }        
}
function llenaTablaGruposGC_Med(datar){
    var lastSel;               
    $("#tabla_GruposGC_Med").html("<table id='list_GruposGC_Med'></table><div id='plist_GruposGC_Med'></div>");
    jQuery("#list_GruposGC_Med").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto",
        url:"clientArray",
        width:350,                
        rowNum: 5,
        rowList: [5,10,15],
        colNames:['ID','GRUPO','AGREGAR'],            
        cellsubmit:'clientArray',
        editurl:'clientArray',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){ 
                jQuery("#list_GruposGC_Med").saveRow(lastSel,true,'clientArray'); 
                lastSel=id;                    
            }
            jQuery('#list_GruposGC_Med').editRow(id, true); 
        },
        colModel:[
        {
            name:'id',
            index:'id',
            width:1,
            align:'center',
            editable:false,sorttype:"int",
            key:true

        },
        {
            name:'descripcion',
            index:'descripcion',
            width:4,
            align:'left',
            editable:false, 
            editrules:{
                searchhidden:false
            }
        },{

            name:'selc',
            index:'selc',
            width:1,
            align:'left',
            editable:true, 
            edittype:"checkbox", 
            editoptions: {
                value:"SI:NO"
            }
        }
        ],              
        pager: "#plist_GruposGC_Med",            
        viewrecords: true,            
        caption: "GRUPOS OBTENIDOS"
    });    
    $.addFuncBuscar("#list_GruposGC_Med");    
    $("#list_GruposGC_Med")[0].triggerToolbar();
    $.addBtnImprimir("#list_GruposGC_Med");
}


function llenaTablaSuministrosGC_Med(datar){
    var lastSel;
    $("#tabla_SuministrosGC_Med").html("<table id='list_SuministrosGC_Med'></table><div id='plist_SuministrosGC_Med'></div>");
    jQuery("#list_SuministrosGC_Med").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray",
        width:'730',                
        rowNum: 10,
        rowList: [10,15,20,25],
        colNames:['NRO INSCRIP','COD CATAST','NOMBRE','DIRECCION','GRUPO','AGREGAR'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        sortname:'nom_cli',
        colModel:[
        {
            name:'num_inscr',
            index:'num_inscr',
            width:2,
            align:'center',
            key:true
        },
        {
            name:'cod_cat',
            index:'cod_cat',
            width:2,
            align:'left'
        },
        {
            name:'nom_cli',
            index:'nom_cli',
            width:4,
            align:'left',
            search:true, 
            editrules:{
                searchhidden:false
            }
        },
        {
            name:'dir',
            index:'dir',
            width:5,
            align:'left'
        },
        {
            name:'num_grupo',
            index:'num_grupo',
            width:1,
            align:'center',
            search:false
        }, 
        {                
            name:'selc',
            index:'selc',
            width:1,
            align:'center',
            editable:true, 
            edittype:"checkbox", 
            editoptions: {
                value:"SI:NO"
            },
            search:false
        }
        ], 
         
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery("#list_SuministrosGC_Med").saveRow(lastSel,true,'clientArray');   
                jQuery("#list_SuministrosGC_Med").editRow(id,true);
            }  
            lastSel=id
        },
        modal: false,
        pager: "#plist_SuministrosGC_Med",
        viewrecords: true,            
        caption: "SUMINISTROS OBTENIDOS"
    }).navGrid('#plist_SuministrosGC_Med', {
        search:true, 
        view:true,
        edit:false, 
        add:false, 
        del:false,         
        searchtext:"Buscar",
        modal:false
    },{},{},{},{
        closeOnEscape: true,
        multipleSearch:true, 
        overlay:false
    });
    $.addFuncBuscar("#list_SuministrosGC_Med");    
    $("#list_SuministrosGC_Med")[0].triggerToolbar();
    $.addBtnImprimir("#list_SuministrosGC_Med");

}
function obtenerSuministrosGenCarg(idProvincia,idDistrito){
    var data = new Object();
    data.idProvincia= idProvincia;
    data.idDistrito = idDistrito;
    ajaxGeneral("obtenerSuministrosSinMedidoresCateNoDomestica.htm", data, function(){
        $("#mensaje_TablaSuministro_GC_Med").html("<span class='lbinfo2'>OBTENIENDO SUMINISTROS</span>");
        $("#tabla_SuministrosGC_Med").html(ajaxloadingTabla);
        $("#btnAtrasGC_Med").button('option','disabled',true);
        $("#btnGruposGC_Med").button('option','disabled',true);
        $("#btnEnviarGC_Med").button('option','disabled',true);                   
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaje_TablaSuministro_GC_Med").html(msg);                
            var arraySumin =new Array();
            var midata=JSON.parse(data);
            for(var i in  midata){
                var obj = new Object();
                obj.num_inscr= midata[i].num_inscr;
                obj.cod_cat= midata[i].cod_cat;
                obj.nom_cli= midata[i].nom_cli;
                obj.dir= decodificaHtml(midata[i].dir);
                obj.num_grupo= midata[i].num_grupo;
                obj.selc= 'NO';
                arraySumin[i]=obj;                    
            }
            llenaTablaSuministrosGC_Med(arraySumin);
            $("#btnAtrasGC_Med").button('option','disabled',false);
            $("#btnGruposGC_Med").button('option','disabled',false);
            $("#btnEnviarGC_Med").button('option','disabled',false);

        }, function(msg){
            $("#mensaje_TablaSuministro_GC_Med").html(msg);
            $("#btnAtrasGC_Med").button('option','disabled',false);
            $("#btnGruposGC_Med").button('option','disabled',true);
            $("#btnEnviarGC_Med").button('option','disabled',true);
            var arraySumin =new Array();
            llenaTablaSuministrosGC_Med(arraySumin);
        }, function(msg){
            $("#mensaje_TablaSuministro_GC_Med").html(msg);
            $("#btnAtrasGC_Med").button('option','disabled',false);
            $("#btnGruposGC_Med").button('option','disabled',true);
            $("#btnEnviarGC_Med").button('option','disabled',true);
        });            
    }, function(){

        }, function(){

        });

}
function after_ready_med_generarCarga(listaGruposGenCarg,idProvincia,idDistrito){
    crearVentanasGC_Med();
    var dataGruposTmp = eval(listaGruposGenCarg);
    for(var i in dataGruposTmp){
        var ob = new Object();
        ob.id= dataGruposTmp[i].id.toString();
        ob.descripcion= dataGruposTmp[i].descripcion;
        ob.selc= 'NO';
        arrayGrupos[i]=ob;
    }
    llenaTablaGruposGC_Med(arrayGrupos);            
    obtenerSuministrosGenCarg(idProvincia,idDistrito);
}