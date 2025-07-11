
function inicializar_cas_cargarAvanceMuestreo(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado){
    $("#btnCerrarCAM_CAS").hide();
    $("#btnCargarCAM_CAS").button();
    estilizaBoton("#btnCargarCAM_CAS",BTN.SUBIR_ARCHIVO);
    
    $("#btnCargarCAM_CAS").click(function(){
        
        var prueba = [
        {
            id:"#archivoSubirFicheroAvanceMuestreo",
            descripcion:"RUTA_ARCHIVO"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        $("#mensArchiProcesadoCAM_CAS").html("");
        $("#mensArchiSaveCAM_CAS").html(""); 
        if($.trim(mensaje).length!=0){
            $("#mensajeInfoCAM_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#archivoSubirFicheroAvanceMuestreo").focus();
        }else{
            var nombreArchivo = $("#archivoSubirFicheroAvanceMuestreo").val();
            var formatoArchivo = nombreArchivo.substring(nombreArchivo.lastIndexOf(".")+1,nombreArchivo.length);
            if(formatoArchivo.toUpperCase()=="XLS"){
                $("#divDialogCAM_CAS").dialog("destroy");
                $("#divDialogCAM_CAS").remove();
                uploadFicheroAvanceLecturasCAM_CAS();
            }else{
                $("#mensajeInfoCAM_CAS").html("<span class='lbFracaso'> FORMATO DE ARCHIVO INCORRECTO</span>");
            }
        }
    });
    
    estilizaFileInput($("#archivoSubirFicheroAvanceMuestreo"));
    verMensajeSaveProcesadoCargarAvanceLecturasCAM_CAS(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado);
}

function uploadFicheroAvanceLecturasCAM_CAS(){
    $("#btnCargarCAM_CAS").button("option","disabled",true);
    $("#mensArchiSaveCAM_CAS").html("");
    var flujo = $("#flujoCAM_CAS").val();
    setMensaje("#mensajeInfoCAM_CAS", "PROCESANDO ARCHIVO...", 1);
    $.ajax_postup({
        url:flujo+"&_eventId=uploading",
        file_ele_ids:['archivoSubirFicheroAvanceMuestreo'],
        success:function(datar){
            $("#divCAM_CAS").html('');
            $("#divCAM_CAS").html(datar);
                
        }
    });
}

function crearTablaInconsistenciaCAM_CAS(){
    var tabla = "#tablaInconsistenciasCAM_CAS";
    var pie = "#ptablaInconsistenciasCAM_CAS";
    var c = ['Id Muestreo Muestra','Num Suministro', 'Error'];
    var cm = [{
        name:'id',
        index:'id',
        width:2,
        key:true,
        align:'center'
    },{
        name:'numInscripcion',
        index:'numInscripcion',
        width:2,sorttype:"int",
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
    });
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

function crearTablaFormatoCAM_CAS(){
    var tabla = "#tablaFormatoCAM_CAS";
    var pie = "#ptablaFormatoCAM_CAS";    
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

function verMensajeSaveProcesadoCargarAvanceLecturasCAM_CAS(isSave,isProcesado,mensajeGuardado,mensajeArchivoProcesado){
    if(isSave){
        $("#mensArchiSaveCAM_CAS").html("<span class='lbinfo2'>"+mensajeGuardado+"</span>"); 
    }else{
        $("#mensArchiSaveCAM_CAS").html("<span class='lbFracaso'>"+mensajeGuardado+"</span>");
    }
    if(isProcesado){
        $("#mensArchiProcesadoCAM_CAS").html("<span class='lbinfo2'>"+mensajeArchivoProcesado+"</span>");
    }else{
        $("#mensArchiProcesadoCAM_CAS").html("<span class='lbFracaso'>"+mensajeArchivoProcesado+"</span>");
    }
}