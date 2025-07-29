var suministroGPCMARCHIVO_Cob=null;
function inicializar_cob_generarProgramaCortesManualPorArchivo(listaTipoServiceCAS,listaTipoAccionCorte,listaCasoAplicacionCorte){
    $("#btnGenerarGPCMARCHIVO_Cob").button();
    $("#btnImprimirGPCMARCHIVO_Cob").button();
    estilizaBoton("#btnGenerarGPCMARCHIVO_Cob", BTN.GENERAR);
    $("#btnProcesarGPCMARCHIVO_Cob").button(); 
    estilizaBoton("#btnProcesarGPCMARCHIVO_Cob", BTN.SUBIR_ARCHIVO);
    estilizaBoton("#btnImprimirGPCMARCHIVO_Cob",BTN.DESCARGAR_ARCHIVO);
    estilizaFileInput($("#archivoSubirFicheroProgramaCortesManual"));
    $("#btnProcesarGPCMARCHIVO_Cob").click(function(){
        var prueba = [
        {
            id:"#archivoSubirFicheroProgramaCortesManual",
            descripcion:"ARCHIVO"
        }
        ];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGPCMARCHIVO_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            return;
        }
        var nombreArchivo = $("#archivoSubirFicheroProgramaCortesManual").val();
        var formatoArchivo = nombreArchivo.substring(nombreArchivo.lastIndexOf(".")+1,nombreArchivo.length);  
        if(formatoArchivo.toUpperCase()=="XLS"){
            $("#mensajeGPCMARCHIVO_Cob").html("");
            uploadFileGPCMARCHIVO_Cob();
//            var sumi = getItemFromJQGRID("#tablaGPCMARCHIVO_Cob", numInscripcion);        
//            if(sumi !==null){
//                $("#mensajeGPCMARCHIVO_Cob").html("<span class='lbFracaso'>SUMINISTRO REPETIDO: NO SE ADMITE DUPLICIDAD </span>");
//                return;
//            }
            var codTipoAccion = $("#txtIdTipoCorteGPCMARCHIVO_Cob").val();
//        ajaxGeneral("verificaSuministroParaProgramaCorte.htm",{
//            numInscripcion:numInscripcion,
//            codTipoAccion: codTipoAccion
//        }, 
//        function(){
//            $("#mensajeGPCMARCHIVO_Cob").html("<span class='lbinfo'>BUSCANDO SUMINISTRO</span>");
//            $("#btnGenerarGPCMARCHIVO_Cob").button("option","disabled",true);
//            $("#btnProcesarGPCMARCHIVO_Cob").button("option","disabled",true);
//            $("#btnImprimirGPCMARCHIVO_Cob").button('option','disabled',true);
//        }, 
//        function(datare){
//            ejecutarSuccessDefault(datare,
//                function(mensaje,datar){                
//                    var data = JSON.parse(datar);
//                    data.id=data.numInscripcion;
//                    $("#mensajeGPCMARCHIVO_Cob").html(mensaje);
//                    data.idService=Number($("#txtIdTipoServiceGPCMARCHIVO_Cob").val());
//                    data.service=$("#txtDescTipoServiceGPCMARCHIVO_Cob").val();
//                    data.idCorte=Number($("#txtIdTipoCorteGPCMARCHIVO_Cob").val());
//                    data.corte=$("#txtDescTipoCorteGPCMARCHIVO_Cob").val();
//                },
//                function(mensaje){
//                    $("#mensajeGPCMARCHIVO_Cob").html(mensaje);
//                },
//                function(mensaje){
//                    $("#mensajeGPCMARCHIVO_Cob").html(mensaje);
//                });
//        },
//        function(a,b,errorThrow){
//            $("#mensajeGPCMARCHIVO_Cob").html(errorThrow);
//        }, 
//        function(){
//            $("#btnProcesarGPCMARCHIVO_Cob").button("option","disabled",false);
//            if($("#tablaGPCMARCHIVO_Cob").getGridParam('records')!==0){
//                $("#btnGenerarGPCMARCHIVO_Cob").button("option","disabled",false);
//            }
//        });
        }else{
            $("#mensajeGPCMARCHIVO_Cob").html("<span class='lbFracaso'>FORMATO DE ARCHIVO INCORRECTO</span>");
        }
    });
    $("#btnGenerarGPCMARCHIVO_Cob").click(function(){
        var validandoParametros =[
            {
                id:"#txtIdTipoServiceGPCMARCHIVO_Cob",
                descripcion:"SERVICE"
            },            
            {
                id:"#txtIdTipoCorteGPCMARCHIVO_Cob",
                descripcion:"CORTE"
            }
        ];
        if ($("#txtIdTipoCorteGPCMARCHIVO_Cob").val() == "500") {
            validandoParametros.push({
                id: "#txtIdCasoCorteGPCMARCHIVO_Cob",
                descripcion: "CASO_DE_APLICACION_DE_CIERRE_SIMPLE"
            });
            if ($("#txtIdCasoCorteGPCMARCHIVO_Cob").val() == "99") {
                validandoParametros.push({
                    id: "#txtOtroCasoCierreSimpleGPCMARCHIVO_Cob",
                    descripcion: "ESPECIFICACION_OTRO_CASO_DE_APLICACION_DE_CIERRE_SIMPLE"
                });
            }
        }
        var mensaje = evaluarCamposVacios(validandoParametros);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeGPCMARCHIVO_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            return;
        }
        $("#dialog-ConfirmaGenerarProgramaCortesAguaManualGPCMARCHIVO_Cob").dialog("open");
    });
    cargarServiceGPCMARCHIVO_Cob(listaTipoServiceCAS);
    cargarCorteGPCMARCHIVO_Cob(listaTipoAccionCorte);
    cargarCasosAplicacionCorteGPCMARCHIVO_Cob(listaCasoAplicacionCorte);

    $("#btnImprimirGPCMARCHIVO_Cob").click(function(){        
        $.download('GenerarReporte_ProgramaCortes.htm','filename=reporte&format=pdf&numPrograma='+$("#txtNumProgramaCortesGPCMARCHIVO_Cob").val(),'btnImprimirGPCMARCHIVO_Cob','mensajeGPCMARCHIVO_Cob');
    });
    $("#txtNumProgramaCortesGPCMARCHIVO_Cob").val("");
    $("#trCasoAplicacionCierreGPCMARCHIVO_Cob").hide();
    $("#txtOtroCasoCierreSimpleGPCMARCHIVO_Cob").hide();
}
function uploadFileGPCMARCHIVO_Cob(){
    $("#btnProcesarGPCMARCHIVO_Cob").button("option","disabled",true);
    setMensaje("#mensajeGPCMARCHIVO_Cob", "SUBIENDO Y VALIDANDO ARCHIVO...", 1);
    $("#mensajeOpGPCMARCHIVO_Cob").html("");
    $.ajax_postup({
        url:$("#flujoGPCMARCHIVO_Cob").val()+"&_eventId=uploading",
        file_ele_ids:['archivoSubirFicheroProgramaCortesManual'],            
        success:function(datar){                
            $("#cob_generarProgramaCortesManualPorArchivo").html('');
            $("#cob_generarProgramaCortesManualPorArchivo").html(datar);
        },
        fracaso:function(mensaje){                              
            setMensaje("#mensajeGPCMARCHIVO_Cob", mensaje, 3);
            $("#btnProcesarGPCMARCHIVO_Cob").button("option","disabled",false);
        }
    });
}
function cargarServiceGPCMARCHIVO_Cob(listaTipoServiceCAS){
    cargaDataAutoComp(listaTipoServiceCAS, "#txtIdTipoServiceGPCMARCHIVO_Cob", "#txtDescTipoServiceGPCMARCHIVO_Cob", "#txtIdTipoCorteGPCMARCHIVO_Cob",function(){
        cambiarServiceATablaSuministroGPCMARCHIVO_Cob();
    },null, "9011");
}
function cargarCorteGPCMARCHIVO_Cob(listaTipoCorteCAS){
    cargaDataAutoComp(listaTipoCorteCAS, "#txtIdTipoCorteGPCMARCHIVO_Cob", "#txtDescTipoCorteGPCMARCHIVO_Cob", "#txtNumInscripcionGPCMARCHIVO_Cob",function(id){
        cambiarCorteATablaSuministroGPCMARCHIVO_Cob();
        if (id == '500') {
            $("#trCasoAplicacionCierreGPCMARCHIVO_Cob").show();
        } else {
            $("#trCasoAplicacionCierreGPCMARCHIVO_Cob").hide();
        }
    });
}

function cargarCasosAplicacionCorteGPCMARCHIVO_Cob(listaCasoAplicacionCorte){
    cargaDataAutoComp(listaCasoAplicacionCorte, "#txtIdCasoCorteGPCMARCHIVO_Cob", "#txtDescCasoCorteGPCMARCHIVO_Cob", "#btnGenerarGPCMARCHIVO_Cob",function(){
        cambiarCasoAplicacionCorteATablaSuministroGPCMARCHIVO_Cob();
    });
}
function generarProgramaCortesAguaManualGPCMARCHIVO_Cob(){
    var dataToSend= [];
    var dataTmp= [];
    var idService = $("#txtIdTipoServiceGPCMARCHIVO_Cob").val();
    var idCorte = $("#txtIdTipoCorteGPCMARCHIVO_Cob").val();
    var idCasoAplicacionCorte = $("#txtIdCasoCorteGPCMARCHIVO_Cob").val();
    dataTmp = eval($("#tablaGPCMARCHIVO_Cob").getGridParam('data'));
    var otroCasoCierreSimpleGPCMARCHIVO_Cob = $("#txtOtroCasoCierreSimpleGPCMARCHIVO_Cob").val();
    for (var i in dataTmp) {
        dataToSend.push({
            numInscripcion: dataTmp[i].numInscripcion,
            idService: idService,
            idCorte: idCorte,
            idCasoAplicacionCorte: idCasoAplicacionCorte,
            otroCasoCierreSimple: otroCasoCierreSimpleGPCMARCHIVO_Cob
        });
    }
    ajaxGeneral("generarProgramaCortesAguaManual.htm",{
        data: JSON.stringify(dataToSend)
    }, 
    function(){
        $("#mensajeGPCMARCHIVO_Cob").html("<span class='lbinfo'>GENERANDO PROGRAMA DE CORTES MANUAL...</span>");
        $("#btnGenerarGPCMARCHIVO_Cob").button("option","disabled",true);
        $("#btnProcesarGPCMARCHIVO_Cob").button("option","disabled",true);
        $("#btnImprimirGPCMARCHIVO_Cob").button('option','disabled',true);
        $("#txtNumProgramaCortesGPCMARCHIVO_Cob").val("");
    }, 
    function(datare){
        ejecutarSuccessDefault(datare,
            function(mensaje,datar){
                $("#mensajeGPCMARCHIVO_Cob").html(mensaje);
                var datare = JSON.parse(datar);
                asignarValorAC("#txtIdTipoServiceGPCMARCHIVO_Cob", "#txtDescTipoServiceGPCMARCHIVO_Cob", "");
                asignarValorAC("#txtIdTipoCorteGPCMARCHIVO_Cob", "#txtDescTipoCorteGPCMARCHIVO_Cob", "");
                $("#tablaGPCMARCHIVO_Cob").clearGridData();
                $("#txtNumProgramaCortesGPCMARCHIVO_Cob").val(datare.numPrograma);
                $("#btnGenerarGPCMARCHIVO_Cob").button("option","disabled",true);
                $("#btnImprimirGPCMARCHIVO_Cob").button('option','disabled',false);
                $("#tablaGPCMARCHIVO_Cob").trigger('reloadGrid');
            },
            function(mensaje){
                $("#mensajeGPCMARCHIVO_Cob").html(mensaje);
            },
            function(mensaje){
                $("#mensajeGPCMARCHIVO_Cob").html(mensaje);
            });
    },
    function(a,b,errorThrow){
        $("#mensajeGPCMARCHIVO_Cob").html(errorThrow);
    }, 
    function(){
        $("#btnGenerarGPCMARCHIVO_Cob").button("option","disabled",true);
        $("#btnProcesarGPCMARCHIVO_Cob").button("option","disabled",false);
        $("#archivoSubirFicheroProgramaCortesManual").focus();
    });
}

function delSuministroGPCMARCHIVO_Cob(id){
    $("#tablaGPCMARCHIVO_Cob").delRowData(id);
    $("#tablaGPCMARCHIVO_Cob").trigger('reloadGrid');
    if($("#tablaGPCMARCHIVO_Cob").getGridParam('records')===0){
        $("#btnGenerarGPCMARCHIVO_Cob").button("option","disabled",true);
    } 
}
    
function crearComponentesGPCMARCHIVO_Cob(){
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarProgramaCortesAguaManualGPCMARCHIVO_Cob", null,
        function(){
            generarProgramaCortesAguaManualGPCMARCHIVO_Cob();
        },
        null,"&iquest;EST\xC1 SEGURO DE GENERAR PROGRAMA DE CORTES CON LOS SUMINISTROS SELECCIONADOS?");
    crearTablaSuministrosAptosCorteGPCMARCHIVO_Cob();
    $("#btnGenerarGPCMARCHIVO_Cob").button("option","disabled",true);
    $("#btnImprimirGPCMARCHIVO_Cob").button('option','disabled',true);
}
function cambiarServiceATablaSuministroGPCMARCHIVO_Cob(){
    var data= [];        
    data= eval($("#tablaGPCMARCHIVO_Cob").getGridParam('data'));
    if(data!==undefined && data.length>0){
        var idTipoService=$("#txtIdTipoServiceGPCMARCHIVO_Cob").val();
        var service= $("#txtDescTipoServiceGPCMARCHIVO_Cob").val();
        for(var i in data){
             data[i].idService=idTipoService;
             data[i].service=service;
        }
        $("#tablaGPCMARCHIVO_Cob").clearGridData();
        $("#tablaGPCMARCHIVO_Cob").jqGrid('setGridParam',{
                data:data
        });
        $("#tablaGPCMARCHIVO_Cob").trigger('reloadGrid');
    }    
}
function cambiarCorteATablaSuministroGPCMARCHIVO_Cob(){
    var data= [];        
    data= eval($("#tablaGPCMARCHIVO_Cob").getGridParam('data'));
    if(data!==undefined && data.length>0){
        var idTipoCorte=$("#txtIdTipoCorteGPCMARCHIVO_Cob").val();
        var corte= $("#txtDescTipoCorteGPCMARCHIVO_Cob").val();
        for(var i in data){
             data[i].idCorte=idTipoCorte;
             data[i].corte=corte;
        }
        $("#tablaGPCMARCHIVO_Cob").clearGridData();
        $("#tablaGPCMARCHIVO_Cob").jqGrid('setGridParam',{
                data:data
        });
        $("#tablaGPCMARCHIVO_Cob").trigger('reloadGrid');
    }
}

function cambiarCasoAplicacionCorteATablaSuministroGPCMARCHIVO_Cob() {
    var idCasoAplicacionCorte = $("#txtIdCasoCorteGPCMARCHIVO_Cob").val();
    if (idCasoAplicacionCorte == '99') {
        $("#txtOtroCasoCierreSimpleGPCMARCHIVO_Cob").show();
        $("#txtOtroCasoCierreSimpleGPCMARCHIVO_Cob").focus();
        $("#txtOtroCasoCierreSimpleGPCMARCHIVO_Cob").select();
        $("#txtDescCasoCorteGPCMARCHIVO_Cob").removeClass('w100');
        $("#txtDescCasoCorteGPCMARCHIVO_Cob").addClass('w25');
    } else {
        $("#txtOtroCasoCierreSimpleGPCMARCHIVO_Cob").hide();
        $("#txtDescCasoCorteGPCMARCHIVO_Cob").removeClass('w25');
        $("#txtDescCasoCorteGPCMARCHIVO_Cob").addClass('w100');
    }
}

function archivoProcesadoGPCMARCHIVO_Cob(haySuministrosAptosCorte){
    if(haySuministrosAptosCorte){
        $("#txtIdTipoServiceGPCMARCHIVO_Cob").focus();
        $("#btnGenerarGPCMARCHIVO_Cob").button("option","disabled",false);
    }else{
        $("#archivoSubirFicheroProgramaCortesManual").focus();
        $("#btnGenerarGPCMARCHIVO_Cob").button("option","disabled",true);
    }
}

function crearTablaSuministrosAptosCorteGPCMARCHIVO_Cob(){
    var tabla = "#tablaGPCMARCHIVO_Cob";
    var pie = "#ptablaGPCMARCHIVO_Cob";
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
        caption: 'SUMINISTROS PARA PROGRAMA DE CORTES',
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


function crearTablaInconsistenciaGPCMARCHIVO_Cob(){
    var tabla = "#tablaInconsistenciasGPCMARCHIVO_Cob";
    var pie = "#ptablaInconsistenciasGPCMARCHIVO_Cob";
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


function crearTablaFormatoGPCMARCHIVO_Cob(){
    var tabla = "#tablaFormatoGPCMARCHIVO_Cob";
    var pie = "#ptablaFormatoGPCMARCHIVO_Cob";    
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

function after_ready_cob_generarProgramaCortesManualPorArchivo(haySuministrosAptosCorte){
    crearComponentesGPCMARCHIVO_Cob();
    archivoProcesadoGPCMARCHIVO_Cob(haySuministrosAptosCorte);
}