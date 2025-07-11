function inicializar_med_levantarCriticasMasivo(crearTablas, crearTablaRechazadas){           
    crearComponentesLCM_Med(crearTablas, crearTablaRechazadas);
    asignarEventosLCM_Med();
    $("#btnCriticarLCM_Med").focus();
}

function crearComponentesLCM_Med(crearTablas, crearTablaRechazadas){
    $("#btnUploadLCM_Med").button();
    estilizaBoton("#btnUploadLCM_Med",BTN.SUBIR_ARCHIVO);
    estilizaFileInput($("#archivoSubirFicheroCriticas"));
    
    if(crearTablas){
        crearTablaParseLCM_Med("#tablaParseLCM_Med","#ptablaParseLCM_Med", getLecturasMalFormatoLCM_Med());
        crearTablaRepetidosLCM_Med("#tablaRepetidosLCM_Med","#ptablaRepetidosLCM_Med", getListaRepetidosLCM_Med());
    }else if(crearTablaRechazadas){
        crearTablaRechazadasLCM_Med("#tablaRechazadosLCM_Med","#ptablaRechazadosLCM_Med" ,getLecturasRechazadasLCM_Med());
    }
}

function crearTablaParseLCM_Med(tabla, pie, data){
    var c = ['Fila','Columna','Contenido','Observaci&oacute;n'];
    var cm = [
    {
        name:'fila',
        index:'fila', 
        width:1,sorttype:"int",
        align:'center',
        sortable:false
    },
    {
        name:'columna',
        index:'columna', 
        width:2,
        align:'center',
        sortable:false
    },
    {
        name:'contenido',
        index:'con', 
        width:4,
        align:'center',
        sortable:false
    },
    {
        name:'tipo',
        index:'tipo', 
        width:4,
        align:'center',
        sortable:false
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:380,
        data: data,
        caption: 'Formato Erroneo',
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

function crearTablaRepetidosLCM_Med(tabla, pie, data){
    var c = ['Num Inscripci&oacute;n','Num Inscripci&oacute;n'];
    var cm = [
    {
        name:'id',
        index:'id', 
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
        data: data,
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

function asignarEventosLCM_Med(){
    $("#btnUploadLCM_Med").click(function(){
        var prueba = [{
            id:"#archivoSubirFicheroCriticas",
            descripcion:"RUTA_ARCHIVO"
        }];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeLCM_Med").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#archivoSubirFicheroCriticas").focus();
        }else{
            var nombreArchivo = $("#archivoSubirFicheroCriticas").val();
            var formatoArchivo = nombreArchivo.substring(nombreArchivo.lastIndexOf(".")+1,nombreArchivo.length);  
            if(formatoArchivo.toUpperCase()=="XLS"){
                $("#mensajeLCM_Med").html("");
                $("#tablaParseLCM_Med").clearGridData();
                $("#tablaRepetidosLCM_Med").clearGridData();
                $("#tablaRechazadosLCM_Med").clearGridData();
                uploadFileLCM_Med();
            }else{
                $("#mensajeLCM_Med").html("<span class='lbFracaso'>FORMATO DE ARCHIVO INCORRECTO</span>");
            }
        }
    });    
}

function uploadFileLCM_Med(){
    $("#btnUploadLCM_Med").button("option","disabled",true);
    $("#btnCriticarLCM_Med").hide();
    setMensaje("#mensajeLCM_Med", "VALIDANDO ARCHIVO...", 1);
    $("#mensajeOpLCM_Med").html("");
    $.ajax_postup({
        url:$("#flujoLevCriticasMasivo").val()+"&_eventId=uploading", 
        tamanio : 1,
        file_ele_ids:['archivoSubirFicheroCriticas'],            
        success:function(datar){                
            $("#divPadreLCM_Med").html('');
            $("#divPadreLCM_Med").html(datar);
            $("#btnCriticarLCM_Med").focus();
        },
        fracaso:function(mensaje){                              
            setMensaje("#mensajeLCM_Med", mensaje, 3);
            $("#btnUploadLCM_Med").button("option","disabled",false);
            $("#btnCriticarLCM_Med").button("option","disabled",false);
        }
    });
}

function crearTablaRechazadasLCM_Med(tabla, pie,data){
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
        width:300,
        data: data,
        caption: 'CRITICAS NO LEVANTADAS',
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

//function criticarMasivoLCM_Med(){    
//    if($("#SeGuardoArchivoCriticaLevCriticasMasivo").val()==='true'){        
//        var data = new Object();
//        var exito = false;                
//        ajaxGeneral("guardarLecturasCritLevMasivo.htm", data, function(){
//            $("#mensajeOpLCM_Med").html("");                
//            $("#btnCriticarLCM_Med").hide(200,function(){});
//            $("#btnCriticarLCM_Med").unbind();
//            $("#btnUploadLCM_Med").button('option','disabled',true);
//            setMensaje("#mensajeLCM_Med", "ESPERE POR FAVOR. REGISTRANDO LECTURAS...", 1);
//        }, function(datar){            
//            ejecutarSuccessDefault(datar, function(msg,data){                
//                $("#mensajeLCM_Med").html(msg);
//                exito = true;
//            }, function(msg, data){
//                $("#mensajeLCM_Med").html(msg);                                      
//                var d = data.lecturasRechazadas;
//                var m = data.mapaMensajes;
//                var dataRechazadas = [];
//                for(var i in d){
//                    var id = "000000000000"+d[i].id;                    
//                    id= "<span id=\'"+id.substr(id.length-12, 12)+"\'>"+d[i].id+"</span>";
//                    dataRechazadas.push({
//                        id:id, 
//                        ms:m[d[i].ms]
//                    });                    
//                }
//                crearTablaRechazadasLCM_Med("#tablaRechazadasLCM_Med", dataRechazadas);                
//            }, function(msg){
//                $("#mensajeLCM_Med").html(msg);                    
//            });            
//        }, function(){
//
//            }, function(){                
//                $("#btnUploadLCM_Med").button('option','disabled',false);                             
//            });
//    }
//}
