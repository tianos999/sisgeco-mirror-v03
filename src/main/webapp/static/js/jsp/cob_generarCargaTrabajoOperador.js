var suministroGCTOPE_ARCHIVO_Cob=null;
function inicializar_cob_generarCargaTrabajoOperador(listaTipoMotivoCargaTrabajo){
    $("#btnGenerarGCTOPE_ARCHIVO_Cob").button();
    $("#btnImprimirGCTOPE_ARCHIVO_Cob").button();
    $("#btnProcesarGCTOPE_ARCHIVO_Cob").button();
    $("#btnBuscarTrabajadorGCTOPE_ARCHIVO_Cob").button();
    estilizaBoton("#btnGenerarGCTOPE_ARCHIVO_Cob", BTN.GENERAR);
    estilizaBoton("#btnProcesarGCTOPE_ARCHIVO_Cob", BTN.SUBIR_ARCHIVO);
    estilizaBoton("#btnImprimirGCTOPE_ARCHIVO_Cob",BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnBuscarTrabajadorGCTOPE_ARCHIVO_Cob", BTN.BUSCAR);
    estilizaFileInput($("#archivoSubirFicheroSuministroCargaTrabajoOperadorManual"));
    saltoSiguiente("#txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob", "#btnBuscarTrabajadorGCTOPE_ARCHIVO_Cob");
    $("#btnProcesarGCTOPE_ARCHIVO_Cob").click(function(){
        var prueba = [
        {
            id:"#archivoSubirFicheroSuministroCargaTrabajoOperadorManual",
            descripcion:"ARCHIVO"
        }
        ];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGCTOPE_ARCHIVO_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            return;
        }
        var nombreArchivo = $("#archivoSubirFicheroSuministroCargaTrabajoOperadorManual").val();
        var formatoArchivo = nombreArchivo.substring(nombreArchivo.lastIndexOf(".")+1,nombreArchivo.length);  
        if(formatoArchivo.toUpperCase()=="XLS"){
            $("#mensajeGCTOPE_ARCHIVO_Cob").html("");
            uploadFileGCTOPE_ARCHIVO_Cob();
        }else{
            $("#mensajeGCTOPE_ARCHIVO_Cob").html("<span class='lbFracaso'>FORMATO DE ARCHIVO INCORRECTO</span>");
        }
    });
    $("#btnGenerarGCTOPE_ARCHIVO_Cob").click(function(){
        var validandoParametros =[
            {
                id:"#txtIdTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob",
                descripcion:"MOTIVO"
            },            
            {
                id:"#txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob",
                descripcion:"DNI_DE_TRABAJADOR"
            },
            {
                id:"#txtNombreTrabajadorGCTOPE_ARCHIVO_Cob",
                 descripcion:"NOMBRE_DE_TRABAJADOR"
            }
        ];
        var mensaje = evaluarCamposVacios(validandoParametros);
        if($.trim(mensaje).length!=0){
            $("#mensajeGCTOPE_ARCHIVO_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            return;
        }
        $("#dialog-ConfirmaGenerarCargaTrabajoManualGCTOPE_ARCHIVO_Cob").dialog("open");
    });
    cargarMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob(listaTipoMotivoCargaTrabajo);
    $("#btnImprimirGCTOPE_ARCHIVO_Cob").click(function(){        
        $.download('GenerarReporte_CargaTrabajoOperador.htm','filename=reporte&format=pdf&numCargaTrabajo='+$("#txtNumCargaTrabajoOperadorGCTOPE_ARCHIVO_Cob").val(),'btnImprimirGCTOPE_ARCHIVO_Cob','mensajeGCTOPE_ARCHIVO_Cob');
    });
    $("#btnBuscarTrabajadorGCTOPE_ARCHIVO_Cob").click(function(){        
        var dni = $("#txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob").val();
        if(dni.length !=8){
            setMensaje("#mensajeGCTOPE_ARCHIVO_Cob", "EL DNI DEBE TENER 8 DIGITOS", 3);
            $("#txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob").focus();
            return;
        }
        ajaxGeneral("buscarTrabajadorEPS.htm",{
            dni_trabajador: dni
        }, 
        function(){
            $("#mensajeGCTOPE_ARCHIVO_Cob").html("<span class='lbinfo'>BUSCANDO TRABAJADOR EPS...</span>");
            $("#txtNombreTrabajadorGCTOPE_ARCHIVO_Cob").val("");
            $("#btnBuscarTrabajadorGCTOPE_ARCHIVO_Cob").button("option","disabled",true);
        }, 
        function(datare){
            ejecutarSuccessDefault(datare,
                function(mensaje,datar){
                    $("#mensajeGCTOPE_ARCHIVO_Cob").html(mensaje);
                    var dataUsuario = JSON.parse(datar);
                    $("#txtNombreTrabajadorGCTOPE_ARCHIVO_Cob").val(dataUsuario.apellidos+", "+dataUsuario.nombre);
                    $("#txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob").val(dataUsuario.idUsuario);
                },
                function(mensaje){
                    $("#mensajeGCTOPE_ARCHIVO_Cob").html(mensaje);
                },
                function(mensaje){
                    $("#mensajeGCTOPE_ARCHIVO_Cob").html(mensaje);
                });
        },
        function(a,b,errorThrow){
            $("#mensajeGCTOPE_ARCHIVO_Cob").html(errorThrow);
        }, 
        function(){
            $("#btnBuscarTrabajadorGCTOPE_ARCHIVO_Cob").button("option","disabled",false);
            $("#txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob").focus();
        });
    });
    $("#txtNumCargaTrabajoOperadorGCTOPE_ARCHIVO_Cob").val("");
}
function uploadFileGCTOPE_ARCHIVO_Cob(){
    $("#btnProcesarGCTOPE_ARCHIVO_Cob").button("option","disabled",true);
    setMensaje("#mensajeGCTOPE_ARCHIVO_Cob", "SUBIENDO Y VALIDANDO ARCHIVO...", 1);
    $("#mensajeOpGCTOPE_ARCHIVO_Cob").html("");
    $.ajax_postup({
        url:$("#flujoGCTOPE_ARCHIVO_Cob").val()+"&_eventId=uploading",
        file_ele_ids:['archivoSubirFicheroSuministroCargaTrabajoOperadorManual'],            
        success:function(datar){                
            $("#div_cob_generarCargaTrabajoOperador").html('');
            $("#div_cob_generarCargaTrabajoOperador").html(datar);
        },
        fracaso:function(mensaje){                              
            setMensaje("#mensajeGCTOPE_ARCHIVO_Cob", mensaje, 3);
            $("#btnProcesarGCTOPE_ARCHIVO_Cob").button("option","disabled",false);
        }
    });
}
function cargarMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob(listaTipoMotivoCargaTrabajo){
    cargaDataAutoComp(listaTipoMotivoCargaTrabajo, "#txtIdTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob", "#txtDescTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob", "#txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob",function(){
        cambiarServiceATablaSuministroGCTOPE_ARCHIVO_Cob();
    },null, "9085");
}
function generarProgramaCortesAguaManualGCTOPE_ARCHIVO_Cob(){
    var dataToSend= [];
    var dataTmp= [];
    var idTipoMotivoCargaTrabajo = $("#txtIdTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob").val();
    var dniTrabajador = $("#txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob").val();
    var nombreTrabajador = $("#txtNombreTrabajadorGCTOPE_ARCHIVO_Cob").val();
    dataTmp= eval($("#tablaGCTOPE_ARCHIVO_Cob").getGridParam('data'));        
    for(var i in dataTmp){
        dataToSend.push({
            numInscripcion:dataTmp[i].numInscripcion,
            idTipoMotivoCargaTrabajo:idTipoMotivoCargaTrabajo,
            dniTrabajador:dniTrabajador,
            nombreTrabajador:nombreTrabajador
        });
    }
    ajaxGeneral("generarCargaTrabajoOperador.htm",{
        data: JSON.stringify(dataToSend)
    }, 
    function(){
        $("#mensajeGCTOPE_ARCHIVO_Cob").html("<span class='lbinfo'>GENERANDO CARGA DE TRABAJO MANUAL...</span>");
        $("#btnGenerarGCTOPE_ARCHIVO_Cob").button("option","disabled",true);
        $("#btnProcesarGCTOPE_ARCHIVO_Cob").button("option","disabled",true);
        $("#btnImprimirGCTOPE_ARCHIVO_Cob").button('option','disabled',true);
        $("#txtNumCargaTrabajoOperadorGCTOPE_ARCHIVO_Cob").val("");
    }, 
    function(datare){
        ejecutarSuccessDefault(datare,
            function(mensaje,datar){
                $("#mensajeGCTOPE_ARCHIVO_Cob").html(mensaje);
                var datare = JSON.parse(datar);
                asignarValorAC("#txtIdTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob", "#txtDescTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob", "");
                $("#txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob").val("");
                $("#txtNombreTrabajadorGCTOPE_ARCHIVO_Cob").val("");
                $("#tablaGCTOPE_ARCHIVO_Cob").clearGridData();
                $("#txtNumCargaTrabajoOperadorGCTOPE_ARCHIVO_Cob").val(datare.numCargaTrabajo);
                $("#btnGenerarGCTOPE_ARCHIVO_Cob").button("option","disabled",true);
                $("#btnImprimirGCTOPE_ARCHIVO_Cob").button('option','disabled',false);
                $("#tablaGCTOPE_ARCHIVO_Cob").trigger('reloadGrid');
            },
            function(mensaje){
                $("#mensajeGCTOPE_ARCHIVO_Cob").html(mensaje);
            },
            function(mensaje){
                $("#mensajeGCTOPE_ARCHIVO_Cob").html(mensaje);
            });
    },
    function(a,b,errorThrow){
        $("#mensajeGCTOPE_ARCHIVO_Cob").html(errorThrow);
    }, 
    function(){
        $("#btnGenerarGCTOPE_ARCHIVO_Cob").button("option","disabled",true);
        $("#btnProcesarGCTOPE_ARCHIVO_Cob").button("option","disabled",false);
        $("#archivoSubirFicheroSuministroCargaTrabajoOperadorManual").focus();
    });
}

function delSuministroGCTOPE_ARCHIVO_Cob(id){
    $("#tablaGCTOPE_ARCHIVO_Cob").delRowData(id);
    $("#tablaGCTOPE_ARCHIVO_Cob").trigger('reloadGrid');
    if($("#tablaGCTOPE_ARCHIVO_Cob").getGridParam('records')===0){
        $("#btnGenerarGCTOPE_ARCHIVO_Cob").button("option","disabled",true);
    } 
}
    
function crearComponentesGCTOPE_ARCHIVO_Cob(){
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarCargaTrabajoManualGCTOPE_ARCHIVO_Cob", null,
        function(){
            generarProgramaCortesAguaManualGCTOPE_ARCHIVO_Cob();
        },
        null,"&iquest;EST\xC1 SEGURO DE GENERAR CARGA DE TRABAJO DE OPERADOR CON LOS SUMINISTROS SELECCIONADOS?");
    crearTablaSuministrosAptosCargaTrabajoGCTOPE_ARCHIVO_Cob();
    $("#btnGenerarGCTOPE_ARCHIVO_Cob").button("option","disabled",true);
    $("#btnImprimirGCTOPE_ARCHIVO_Cob").button('option','disabled',true);
}
function cambiarServiceATablaSuministroGCTOPE_ARCHIVO_Cob(){
    var data= [];        
    data= eval($("#tablaGCTOPE_ARCHIVO_Cob").getGridParam('data'));
    if(data!==undefined && data.length>0){
        var idTipoService=$("#txtIdTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob").val();
        var service= $("#txtDescTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob").val();
        for(var i in data){
             data[i].idService=idTipoService;
             data[i].service=service;
        }
        $("#tablaGCTOPE_ARCHIVO_Cob").clearGridData();
        $("#tablaGCTOPE_ARCHIVO_Cob").jqGrid('setGridParam',{
                data:data
        });
        $("#tablaGCTOPE_ARCHIVO_Cob").trigger('reloadGrid');
    }    
}
function cambiarCorteATablaSuministroGCTOPE_ARCHIVO_Cob(){
    var data= [];        
    data= eval($("#tablaGCTOPE_ARCHIVO_Cob").getGridParam('data'));
    if(data!==undefined && data.length>0){
        var idTipoCorte=$("#txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob").val();
        var corte= $("#txtNombreTrabajadorGCTOPE_ARCHIVO_Cob").val();
        for(var i in data){
             data[i].idCorte=idTipoCorte;
             data[i].corte=corte;
        }
        $("#tablaGCTOPE_ARCHIVO_Cob").clearGridData();
        $("#tablaGCTOPE_ARCHIVO_Cob").jqGrid('setGridParam',{
                data:data
        });
        $("#tablaGCTOPE_ARCHIVO_Cob").trigger('reloadGrid');
    }    
}
function archivoProcesadoGCTOPE_ARCHIVO_Cob(haySuministrosAptosCorte){
    if(haySuministrosAptosCorte){
        $("#txtIdTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob").focus();
        $("#btnGenerarGCTOPE_ARCHIVO_Cob").button("option","disabled",false);
    }else{
        $("#archivoSubirFicheroSuministroCargaTrabajoOperadorManual").focus();
        $("#btnGenerarGCTOPE_ARCHIVO_Cob").button("option","disabled",true);
    }
}

function crearTablaSuministrosAptosCargaTrabajoGCTOPE_ARCHIVO_Cob(){
    var tabla = "#tablaGCTOPE_ARCHIVO_Cob";
    var pie = "#ptablaGCTOPE_ARCHIVO_Cob";
    var c = ['ID','Suministro','Cliente','<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'];
    var cm = [
        {
            name:'id',
            index:'id', 
            width:3,sorttype:"int",
            align:'center',
            hidden: true
        },
        {
            name:'numInscripcion',
            index:'numInscripcion', 
            width:6,sorttype:"int",
            align:'center'
        },

        {
            name:'nombre',
            index:'nombre', 
            width:25
        },
        {
            name:'btnEliminar',
            index:'btnEliminar', 
            width:3,
            align:'center'
        }
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:470,
        caption: 'SUMINISTROS PARA CARGA DE TRABAJO DE OPERADOR',
        height: 125,
        datatype: 'local',
        url: 'clientArray',
        cellsubmit:'clientArray',
        rowNum: 10,
        rowList: [5,10],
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


function crearTablaInconsistenciaGCTOPE_ARCHIVO_Cob(){
    var tabla = "#tablaInconsistenciasGCTOPE_ARCHIVO_Cob";
    var pie = "#ptablaInconsistenciasGCTOPE_ARCHIVO_Cob";
    var c = ['Num Suministro', 'Inconsistencia'];
    var cm = [
        {
            name:'numInscripcion',
            index:'numInscripcion',
            width:2,sorttype:"int",
            align:'center'
        },{
            name:'inconsistencia',
            index:'inconsistencia',
            width:10,
            align:'left'
        }
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:650,
        caption: 'REGISTROS CON ERRORES DE INCONSISTENCIA',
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


function crearTablaFormatoGCTOPE_ARCHIVO_Cob(){
    var tabla = "#tablaFormatoGCTOPE_ARCHIVO_Cob";
    var pie = "#ptablaFormatoGCTOPE_ARCHIVO_Cob";    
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
        caption: 'REGISTROS CON ERRORES DE FORMATO',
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

function after_ready_cob_generarCargaTrabajoOperador(haySuministrosAptosCargaTrabajo){
    crearComponentesGCTOPE_ARCHIVO_Cob();
    archivoProcesadoGCTOPE_ARCHIVO_Cob(haySuministrosAptosCargaTrabajo);
}