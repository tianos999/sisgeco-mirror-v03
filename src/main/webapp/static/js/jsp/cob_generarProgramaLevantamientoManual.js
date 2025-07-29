var suministroGPLM_Cob=null;
function inicializar_cob_generarProgramaLevantamientoManual(listaTipoServiceCAS,listaTipoAccionLevantamiento){
    $("#btnGenerarGPLM_Cob").button();
    $("#btnImprimirGPLM_Cob").button();
    estilizaBoton("#btnGenerarGPLM_Cob", BTN.GENERAR);
    $("#btnAgregarGPLM_Cob").button(); 
    estilizaBoton("#btnAgregarGPLM_Cob", BTN.AGREGAR);
    estilizaBoton("#btnImprimirGPLM_Cob",BTN.DESCARGAR_ARCHIVO);
    buscaEscogeSuministro({
        input:'#txtNumInscripcionGPLM_Cob',
        btn:'#btnAgregarGPLM_Cob'
    });
    $("#btnAgregarGPLM_Cob").click(function(){
        var numInscripcion = $("#txtNumInscripcionGPLM_Cob").val();
        var prueba = [
        {
            id:"#txtIdTipoServiceGPLM_Cob",
            descripcion:"SERVICE"
        },            
        {
            id:"#txtIdTipoCorteGPLM_Cob",
            descripcion:"LEVANTAMIENTO"
        },
        {
            id:"#txtNumInscripcionGPLM_Cob",
            descripcion:"SUMINISTRO"
        }
        ];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGPLM_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            return;
        }
            
        if(!isNumeric(trim(numInscripcion))){
            $("#mensajeGPLM_Cob").html("<span class='lbFracaso'>INGRESE SUMINISTRO</span>");
            $("#txtNumInscripcionGPLM_Cob").focus();
            return ;
        }
        var sumi = getItemFromJQGRID("#listGPLM_Cob", numInscripcion);        
        if(sumi !==null){
            $("#mensajeGPLM_Cob").html("<span class='lbFracaso'>SUMINISTRO REPETIDO: NO SE ADMITE DUPLICIDAD </span>");
            $("#txtNumInscripcionGPLM_Cob").focus();
            return;
        }
        var codTipoAccion = $("#txtIdTipoCorteGPLM_Cob").val();
        ajaxGeneral("verificaSuministroParaProgramaCorteLevantamiento.htm",{
            numInscripcion:numInscripcion,
            codTipoAccion: codTipoAccion
        }, 
        function(){
            $("#mensajeGPLM_Cob").html("<span class='lbinfo'>BUSCANDO SUMINISTRO</span>");
            $("#btnGenerarGPLM_Cob").button("option","disabled",true);
            $("#btnAgregarGPLM_Cob").button("option","disabled",true);
            $("#btnImprimirGPLM_Cob").button('option','disabled',true);
        }, 
        function(datare){
            ejecutarSuccessDefault(datare,
                function(mensaje,datar){                
                    var data = JSON.parse(datar);
                    data.id=data.numInscripcion;
                    $("#mensajeGPLM_Cob").html(mensaje);
                    data.idService=Number($("#txtIdTipoServiceGPLM_Cob").val());
                    data.service=$("#txtDescTipoServiceGPLM_Cob").val();
                    data.idCorte=Number($("#txtIdTipoCorteGPLM_Cob").val());
                    data.corte=$("#txtDescTipoCorteGPLM_Cob").val();
                    addSuministroGPLM_Cob(data);
                    $("#txtNumInscripcionGPLM_Cob").val("");
                },
                function(mensaje){
                    $("#mensajeGPLM_Cob").html(mensaje);
                },
                function(mensaje){
                    $("#mensajeGPLM_Cob").html(mensaje);
                });
        },
        function(a,b,errorThrow){
            $("#mensajeGPLM_Cob").html(errorThrow);
        }, 
        function(){
            $("#btnAgregarGPLM_Cob").button("option","disabled",false);
            if($("#listGPLM_Cob").getGridParam('records')!==0){
                $("#btnGenerarGPLM_Cob").button("option","disabled",false);
            }
            $("#txtNumInscripcionGPLM_Cob").focus();            
        });    
    });
    $("#btnGenerarGPLM_Cob").click(function(){
        $("#dialog-ConfirmaGenerarProgramaLevantamientoManualGPLM_Cob").dialog("open");
    });   
    
    $("#txtNumInscripcionGPLM_Cob").focus(function(){
        $(this).select();
    }); 
    cargarServiceGPLM_Cob(listaTipoServiceCAS);
    cargarCorteGPLM_Cob(listaTipoAccionLevantamiento);
    saltoSiguiente("#txtNumInscripcionGPLM_Cob", "#btnAgregarGPLM_Cob", 'num');
    $("#btnImprimirGPLM_Cob").click(function(){        
        $.download('GenerarReporte_ProgramaLevantamientos.htm','filename=reporte&format=pdf&numPrograma='+$("#txtNumProgramaLevantamientosGPLM_Cob").val(),'btnImprimirGPLM_Cob','mensajeGPLM_Cob');
    });
    $("#txtNumProgramaLevantamientosGPLM_Cob").val("");
}

function cargarServiceGPLM_Cob(listaTipoServiceCAS){
    
    cargaDataAutoComp(listaTipoServiceCAS, "#txtIdTipoServiceGPLM_Cob", "#txtDescTipoServiceGPLM_Cob", "#txtIdTipoCorteGPLM_Cob",function(){
        cambiarServiceATablaSuministroGPLM_Cob();
    });
}
function cargarCorteGPLM_Cob(listaTipoCorteCAS){
    
    cargaDataAutoComp(listaTipoCorteCAS, "#txtIdTipoCorteGPLM_Cob", "#txtDescTipoCorteGPLM_Cob", "#txtNumInscripcionGPLM_Cob",function(){
        cambiarCorteATablaSuministroGPLM_Cob();
    });
}
function generarProgramaLevantamientoManualGPLM_Cob(){
    var dataToSend= [];
    var dataTmp= [];        
    dataTmp= eval($("#listGPLM_Cob").getGridParam('data'));        
    for(var i in dataTmp){
        dataToSend.push({
            numInscripcion:dataTmp[i].id,
            idService:dataTmp[i].idService,
            idCorte:dataTmp[i].idCorte
        });
    }
    ajaxGeneral("generarProgramaLevantamientoManual.htm",{
        data: JSON.stringify(dataToSend)
    }, 
    function(){
        $("#mensajeGPLM_Cob").html("<span class='lbinfo'>GENERANDO PROGRAMA DE LEVANTAMIENTO MANUAL...</span>");
        $("#btnGenerarGPLM_Cob").button("option","disabled",true);
        $("#btnAgregarGPLM_Cob").button("option","disabled",true);
        $("#btnImprimirGPLM_Cob").button('option','disabled',true);
        $("#txtNumProgramaLevantamientosGPLM_Cob").val("");
    }, 
    function(datare){
        ejecutarSuccessDefault(datare,
            function(mensaje,datar){
                $("#mensajeGPLM_Cob").html(mensaje);
                var datare = JSON.parse(datar);
                asignarValorAC("#txtIdTipoServiceGPLM_Cob", "#txtDescTipoServiceGPLM_Cob", "");
                asignarValorAC("#txtIdTipoCorteGPLM_Cob", "#txtDescTipoCorteGPLM_Cob", "");
                $("#txtNumInscripcionGPLM_Cob").val("");                
                $("#listGPLM_Cob").clearGridData();
                $("#txtNumProgramaLevantamientosGPLM_Cob").val(datare.numPrograma);
                $("#btnGenerarGPLM_Cob").button("option","disabled",true);
                $("#btnImprimirGPLM_Cob").button('option','disabled',false);
                $("#listGPLM_Cob").trigger('reloadGrid');
            },
            function(mensaje){
                $("#mensajeGPLM_Cob").html(mensaje);
            },
            function(mensaje){
                $("#mensajeGPLM_Cob").html(mensaje);
            });
    },
    function(a,b,errorThrow){
        $("#mensajeGPLM_Cob").html(errorThrow);
    }, 
    function(){
        $("#btnGenerarGPLM_Cob").button("option","disabled",true);
        $("#btnAgregarGPLM_Cob").button("option","disabled",false);
        $("#txtIdTipoServiceGPLM_Cob").focus();
    });
}

function addSuministroGPLM_Cob(suministro){
    suministro.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btnDelAGM_Mac'"+suministro.id+" onclick='delSuministroGPLM_Cob("+suministro.id+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    $("#listGPLM_Cob").addRowData(0,suministro,"first");
    $("#listGPLM_Cob").trigger('reloadGrid');
    $("#btnGenerarGPLM_Cob").button("option","disabled",false);                     
}

function delSuministroGPLM_Cob(id){    
    $("#listGPLM_Cob").delRowData(id);
    $("#listGPLM_Cob").trigger('reloadGrid');
    if($("#listGPLM_Cob").getGridParam('records')===0){
        $("#btnGenerarGPLM_Cob").button("option","disabled",true);
    } 
}
    
function crearComponentesGPLM_Cob(){
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarProgramaLevantamientoManualGPLM_Cob", null,
        function(){
            generarProgramaLevantamientoManualGPLM_Cob();
        },
        null,"&iquest;EST\xC1 SEGURO DE GENERAR PROGRAMA DE LEVANTAMIENTO CON LOS SUMINISTROS SELECCIONADOS?");
    $("#tablaGPLM_Cob").html("<table id='listGPLM_Cob'></table><div id='plistGPLM_Cob'></div>");
    jQuery("#listGPLM_Cob").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        width:470, 
        heigth:125,
        rowNum: 10,
        rowList: [5,10],
        colNames:['N&deg; Inscripci&oacute;n','Cliente','Id. Service','Service','Id. Levantamiento','Levantamiento','<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel:[
        {
            name:'id',
            index:'id', 
            width:6,sorttype:"int",
            align:'center'
        },

        {
            name:'nombre',
            index:'nombre', 
            width:25
        },

        {
            name:'idService',
            index:'idService', 
            width:4,sorttype:"int",
            align:'center',
            hidden:true
        },

        {
            name:'service',
            index:'service', 
            width:10,
            align:'left'
        },
        {
            name:'idCorte',
            index:'idCorte', 
            width:4,sorttype:"int",
            align:'center',
            hidden:true
        },

        {
            name:'corte',
            index:'corte', 
            width:20,
            align:'left'
        },
        {
            name:'btnEliminar',
            index:'btnEliminar', 
            width:3,
            align:'center'
        }
        ],
        pager: "#plistGPLM_Cob",
        viewrecords: true,

        caption: "SUMINISTROS PARA PROGRAMA DE LEVANTAMIENTOS"
    });   
    $("#btnGenerarGPLM_Cob").button("option","disabled",true);
    $("#btnImprimirGPLM_Cob").button('option','disabled',true);
}
function cambiarServiceATablaSuministroGPLM_Cob(){
     var data= [];        
    data= eval($("#listGPLM_Cob").getGridParam('data'));
    if(data.length>0){
        var idTipoService=$("#txtIdTipoServiceGPLM_Cob").val();
        var service= $("#txtDescTipoServiceGPLM_Cob").val();
        for(var i in data){
             data[i].idService=idTipoService;
             data[i].service=service;
        }
        $("#listGPLM_Cob").clearGridData();
        $("#listGPLM_Cob").jqGrid('setGridParam',{
                data:data
        });
        $("#listGPLM_Cob").trigger('reloadGrid');
    }    
}
function cambiarCorteATablaSuministroGPLM_Cob(){
     var data= [];        
    data= eval($("#listGPLM_Cob").getGridParam('data'));
    if(data.length>0){
        var idTipoCorte=$("#txtIdTipoCorteGPLM_Cob").val();
        var corte= $("#txtDescTipoCorteGPLM_Cob").val();
        for(var i in data){
             data[i].idCorte=idTipoCorte;
             data[i].corte=corte;
        }
        $("#listGPLM_Cob").clearGridData();
        $("#listGPLM_Cob").jqGrid('setGridParam',{
                data:data
        });
        $("#listGPLM_Cob").trigger('reloadGrid');
    }    
}
function after_ready_cob_generarProgramaLevantamientoManual(){
    crearComponentesGPLM_Cob();
    $("#txtIdTipoServiceGPLM_Cob").focus();
}