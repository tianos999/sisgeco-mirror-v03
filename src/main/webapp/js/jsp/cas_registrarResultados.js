function inicializar_cas_registrarResultados(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado){
    $("#btnCerrarRRA_CAS").hide();
    $("#btnCargarRRA_CAS").button();
    estilizaBoton("#btnCargarRRA_CAS",BTN.SUBIR_ARCHIVO);
    
    $("#btnCargarRRA_CAS").click(function(){
        
        var prueba = [
        {
            id:"#archivoSubirFicheroResultadoAcciones",
            descripcion:"RUTA_ARCHIVO"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        $("#mensArchiProcesadoRRA_CAS").html("");
        $("#mensArchiSaveRRA_CAS").html(""); 
        if($.trim(mensaje).length!=0){
            $("#mensajeInfoRRA_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#archivoSubirFicheroResultadoAcciones").focus();
        }else{
            var nombreArchivo = $("#archivoSubirFicheroResultadoAcciones").val();
            var formatoArchivo = nombreArchivo.substring(nombreArchivo.lastIndexOf(".")+1,nombreArchivo.length);
            if(formatoArchivo.toUpperCase()=="XLS"){
                $("#divDialogRRA_CAS").dialog("destroy");
                $("#divDialogRRA_CAS").remove();
                uploadFicheroAvanceLecturasRRA_CAS();
            }else{
                $("#mensajeInfoRRA_CAS").html("<span class='lbFracaso'> FORMATO DE ARCHIVO INCORRECTO</span>");
            }
        }
    });
    
    estilizaFileInput($("#archivoSubirFicheroResultadoAcciones"));
    verMensajeSaveProcesadoCargarAvanceLecturasRRA_CAS(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado);
}

function uploadFicheroAvanceLecturasRRA_CAS(){
    $("#btnCargarRRA_CAS").button("option","disabled",true);
    $("#mensArchiSaveRRA_CAS").html("");
    var flujo = $("#flujoRRA_CAS").val();
    setMensaje("#mensajeInfoRRA_CAS", "PROCESANDO ARCHIVO...", 1);
    $.ajax_postup({
        url:flujo+"&_eventId=uploading",
        file_ele_ids:['archivoSubirFicheroResultadoAcciones'],
        success:function(datar){
            $("#divRRA_CAS").html('');
            $("#divRRA_CAS").html(datar);
                
        }
    });
}

function crearTablaInconsistenciaRRA_CAS(){
    var tabla = "#tablaInconsistenciasRRA_CAS";
    var pie = "#ptablaInconsistenciasRRA_CAS";
    var c = ['Id Accion','Num Suministro', 'Cod. Acci\xF3n','Error'];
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
        name:'codTipoAccion',
        index:'codTipoAccion',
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

function crearTablaFormatoRRA_CAS(){
    var tabla = "#tablaFormatoRRA_CAS";
    var pie = "#ptablaFormatoRRA_CAS";    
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

function verMensajeSaveProcesadoCargarAvanceLecturasRRA_CAS(isSave,isProcesado,mensajeGuardado,mensajeArchivoProcesado){
    if(isSave){
        $("#mensArchiSaveRRA_CAS").html("<span class='lbinfo2'>"+mensajeGuardado+"</span>"); 
    }else{
        $("#mensArchiSaveRRA_CAS").html("<span class='lbFracaso'>"+mensajeGuardado+"</span>");
    }
    if(isProcesado){
        $("#mensArchiProcesadoRRA_CAS").html("<span class='lbinfo2'>"+mensajeArchivoProcesado+"</span>");
    }else{
        $("#mensArchiProcesadoRRA_CAS").html("<span class='lbFracaso'>"+mensajeArchivoProcesado+"</span>");
    }
}