
function inicializar_mac_cargarCuotasConvenioEncargado(crearTablas, crearTablaRechazadas,listaConvenioEncargatura){           
    $("#btnCerrarCCCE_Mac").hide();
    crearComponentesCCCE_Mac(crearTablas, crearTablaRechazadas,listaConvenioEncargatura);
    asignarEventosCCCE_Mac();    
    $("#btnCriticarLCM_Med").focus();
    $("#id_proyecto_CCCE_Mac").val("");
    
    
}

function recargarListaTipoConvenioEncargatura(){
    
    ajaxGeneral("buscarListaConvenioEncargatura.htm", {}, function(){}, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            var lista = JSON.parse(data);
            cargaDataAutoComp(lista, "#id_proyecto_CCCE_Mac", "#desc_proyecto_CCCE_Mac","#archivoSubirFicheroCuotasConvenio", null, null, null,recargarListaTipoConvenioEncargatura);            
        }, function(){
                
            }, function(){
                
            });
    }, function(){        
        }, function(){
            
        }, false);
}

function crearComponentesCCCE_Mac(crearTablas, crearTablaRechazadas,listaConvenioEncargatura){
    $("#btnCargarCCCE_Mac").button();    
    estilizaBoton("#btnCargarCCCE_Mac",BTN.SUBIR_ARCHIVO);   
    $("#btnDescargarFormatoCCCE_Mac").button();    
    estilizaBoton("#btnDescargarFormatoCCCE_Mac",BTN.DESCARGAR_ARCHIVO);   
    
    estilizaFileInput($("#archivoSubirFicheroCuotasConvenio"));
    cargaDataAutoComp(listaConvenioEncargatura,"#id_proyecto_CCCE_Mac","#desc_proyecto_CCCE_Mac","#archivoSubirFicheroCuotasConvenio",null,null,null,recargarListaTipoConvenioEncargatura);
    
    
    if(crearTablas){
        crearTablaParseLCM_Med("#tablaParseLCCCE_Mac","#ptablaParseLCCCE_Mac");
        crearTablaRepetidosLCM_Med("#tablaRepetidosLCCCE_Mac","#ptablaRepetidosLCCCE_Mac");
    }else if(crearTablaRechazadas){
        crearTablaRechazadasLCM_Med("#tablaRechazadosLCCCE_Mac","#tablaRechazadosLCCCE_Mac");
    } 
    
}

function asignarEventosCCCE_Mac(){
    $("#btnCargarCCCE_Mac").click(function(){
        
        var prueba = [            
        {
            id:"#archivoSubirFicheroCuotasConvenio",
            descripcion:"RUTA_ARCHIVO"
        }            
        ];
        var mensaje = evaluarCamposVacios(prueba);
        $("#mensArchiProcesadoCCCE_Mac").html("");
        $("#mensArchiSaveCCCE_Mac").html(""); 
        if($.trim(mensaje).length!=0){             
            $("#mensajeInfoCCCE_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#archivoSubirFicheroCuotasConvenio").focus();
        }else{            
            var nombreArchivo = $("#archivoSubirFicheroCuotasConvenio").val();
            var formatoArchivo = nombreArchivo.substring(nombreArchivo.lastIndexOf(".")+1,nombreArchivo.length);            
            if(formatoArchivo.toUpperCase()=="XLS"){                
                $("#divDialogCCCE_Mac").dialog("destroy");
                $("#divDialogCCCE_Mac").remove();  
                
                uploadFicheroCuotasConvenio();
                
            }else{
                $("#mensajeInfoCCCE_Mac").html("<span class='lbFracaso'> FORMATO DE ARCHIVO INCORRECTO</span>");
            }
        }
    });
    
    $("#btnDescargarFormatoCCCE_Mac").click(function(){
       $.downloadArchivoSistema(9001, "btnDescargarFormatoCCCE_Mac", "mensajeInfoCCCE_Mac"); 
    });
}

//function inicializar_mac_cargarCuotasConvenioEncargado(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado,listaConvenioEncargatura){
//    $("#btnCerrarCCCE_Mac").hide();
//    $("#btnCargarCCCE_Mac").button();    
//    estilizaBoton("#btnCargarCCCE_Mac",12);   
//      
//    $("#btnCargarCCCE_Mac").click(function(){
//        
//        var prueba = [            
//        {
//            id:"#archivoSubirFicheroCuotasConvenio",
//            descripcion:"RUTA_ARCHIVO"
//        }            
//        ];
//        var mensaje = evaluarCamposVacios(prueba);
//        $("#mensArchiProcesadoCCCE_Mac").html("");
//        $("#mensArchiSaveCCCE_Mac").html(""); 
//        if($.trim(mensaje).length!=0){             
//            $("#mensajeInfoCCCE_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
//            $("#archivoSubirFicheroCuotasConvenio").focus();
//        }else{            
//            var nombreArchivo = $("#archivoSubirFicheroCuotasConvenio").val();
//            var formatoArchivo = nombreArchivo.substring(nombreArchivo.lastIndexOf(".")+1,nombreArchivo.length);            
//            if(formatoArchivo.toUpperCase()=="XLS"){                
//                $("#divDialogCCCE_Mac").dialog("destroy");
//                $("#divDialogCCCE_Mac").remove();                
//                uploadFicheroCuotasConvenio();
//            }else{
//                $("#mensajeInfoCCCE_Mac").html("<span class='lbFracaso'> FORMATO DE ARCHIVO INCORRECTO</span>");
//            }
//        }
//    });   
//  
//    estilizaFileInput($("#archivoSubirFicheroCuotasConvenio"));
//    verMensajeSaveProcesadoCargarCuotasConvenios(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado);
//    
//    cargaDataAutoComp(listaConvenioEncargatura,"#id_proyecto_CCCE_Mac","#desc_proyecto_CCCE_Mac","#archivoSubirFicheroCuotasConvenio");
//}

function crearTablaRepetidosCCCE_Mac(tabla, pie){
    var c = ['Num Inscripci&oacute;n','Num Inscripci&oacute;n'];
    var cm = [
    {
        name:'id',
        index:'id', sorttype:"int",
        width:1,
        align:'center', 
        key:true, 
        hidden:true
    },{
        name:'hid',
        index:'hid', 
        width:1,
        align:'center', 
        sortable:true        
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:150,
        caption: 'Suministros Repetidos',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,  
        sortname: 'hid',
        gridComplete: function(){             
            var ids = $(tabla).getDataIDs(); 
            for(var i=0;i<ids.length;i++){ 
                var cl = $.trim(ids[i]);
                var id = "000000000000".concat(cl);                 
                id= "<span id=\'"+id.substr(id.length-12, 12)+"\'>"+cl+"</span>";                                
                $(tabla).setRowData(ids[i],{
                    hid:id
                }) ;
            } 
        },
        pager: pie
    });        
    $(tabla).trigger('reloadGrid');   
    $.addBtnImprimir(tabla);
}

function crearTablaRechazadasLCM_Med(tabla,pie){
    var c = ['NUM INSCRIPCI&Oacute;N','MOTIVO'];
    var cm = [
    {
        name:'id',
        index:'id', 
        width:3,
        align:'center'        
    },
    {
        name:'ms',
        index:'ms', 
        width:14,
        align:'center',
        search:false        
    }];
    
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:450,
        caption: 'SUMINISTROS SIN GENERACI&Oacute;N DE CONVENIOS',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,  
        sortname: 'id',
        pager: pie
    });            
    $.addFuncBuscar(tabla);    
    $(tabla)[0].triggerToolbar();  
    $(tabla).trigger('reloadGrid');   
    $.addBtnImprimir(tabla);
}




function uploadFicheroCuotasConvenio(){
    $("#btnCargarCCCE_Mac").button("option","disabled",true); 
    $("#mensArchiSaveCCCE_Mac").html("");                
    var flujo = $("#flujoCCCE_Mac").val();
    setMensaje("#mensajeInfoCCCE_Mac", "PROCESANDO ARCHIVO", 1);    
    $.ajax_postup({
        url:flujo+"&_eventId=uploading",
        tamanio : 1,
        file_ele_ids:['archivoSubirFicheroCuotasConvenio','id_proyecto_CCCE_Mac'],            
        success:function(datar){                
            $("#divCCCE_Mac").html('');
            $("#divCCCE_Mac").html(datar);
                
        }
    });
}

function crearTablaInconsistenciaCCCE_Mac(){
    var tabla = "#tablaInconsistenciasCCCE_Mac";
    var pie = "#ptablaInconsistenciasCCCE_Mac";    
    var c = ['Id Lectura','Num Inscripci&oacute;n', 'Error'];
    var cm = [{
        name:'id',
        index:'id',
        width:2,
        key:true,
        align:'center'
    },{
        name:'numInscripcion',
        index:'numInscripcion',
        width:2,
        align:'center'
    },{
        name:'error',
        index:'error',
        width:10,
        align:'left'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:650,
        caption: 'Registros con errores de inconsistencia',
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
        rownumbers:true
    })
    $(tabla).navGrid(pie, {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addFuncBuscar(tabla);            
    $(tabla).trigger('reloadGrid');   
    $.addBtnImprimir(tabla);
}

function crearTablaFormatoCCCE_Mac(){
    var tabla = "#tablaFormatoCCCE_Mac";
    var pie = "#ptablaFormatoCCCE_Mac";    
    var c = ['Fila','Columna','Contenido','Debe ser'];
    var cm = [{
        name:'fila',
        index:'fila',
        width:1,
        key:true,
        align:'center'
    },{
        name:'columna',
        index:'columna',
        width:2,
        key:true,
        align:'center'
    },{
        name:'contenido',
        index:'contenido',
        width:5,        
        align:'center'
    },{
        name:'debeser',
        index:'debeser',
        width:2,        
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:450,
        caption: 'Registros con errores de formato',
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
        rownumbers:true
    })
    $(tabla).navGrid(pie, {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addFuncBuscar(tabla);          
    $(tabla).trigger('reloadGrid');   
    $.addBtnImprimir(tabla);
}

function verMensajeSaveProcesadoCargarCuotasConvenios(isSave,isProcesado,mensajeGuardado,mensajeArchivoProcesado){
    if(isSave){
        $("#mensArchiSaveCCCE_Mac").html("<span class='lbinfo2'>"+mensajeGuardado+"</span>"); 
    }else{
        $("#mensArchiSaveCCCE_Mac").html("<span class='lbFracaso'>"+mensajeGuardado+"</span>");
    }
    if(isProcesado){
        $("#mensArchiProcesadoCCCE_Mac").html("<span class='lbinfo2'>"+mensajeArchivoProcesado+"</span>");
    }else{
        $("#mensArchiProcesadoCCCE_Mac").html("<span class='lbFracaso'>"+mensajeArchivoProcesado+"</span>");
    }    
}