var suministroGPCM_Cob=null;
function inicializar_cob_generarProgramaCortesManual(listaTipoServiceCAS,listaTipoAccionCorte,listaCasoAplicacionCorte){
    $("#btnGenerarGPCM_Cob").button();
    $("#btnImprimirGPCM_Cob").button();
    estilizaBoton("#btnGenerarGPCM_Cob", BTN.GENERAR);
    $("#btnAgregarGPCM_Cob").button(); 
    estilizaBoton("#btnAgregarGPCM_Cob", BTN.AGREGAR);
    estilizaBoton("#btnImprimirGPCM_Cob",BTN.DESCARGAR_ARCHIVO);
    buscaEscogeSuministro({
        input:'#txtNumInscripcionGPCM_Cob',
        btn:'#btnAgregarGPCM_Cob'
    });
    $("#btnAgregarGPCM_Cob").click(function(){
        var numInscripcion = $("#txtNumInscripcionGPCM_Cob").val();
        var prueba = [
        {
            id:"#txtIdTipoServiceGPCM_Cob",
            descripcion:"SERVICE"
        },            
        {
            id:"#txtIdTipoCorteGPCM_Cob",
            descripcion:"CORTE"
        },
        {
            id:"#txtNumInscripcionGPCM_Cob",
            descripcion:"SUMINISTRO"
        }
        ];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGPCM_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            return;
        }
            
        if(!isNumeric(trim(numInscripcion))){
            $("#mensajeGPCM_Cob").html("<span class='lbFracaso'>INGRESE SUMINISTRO</span>");
            $("#txtNumInscripcionGPCM_Cob").focus();
            return ;
        }
        var sumi = getItemFromJQGRID("#listGPCM_Cob", numInscripcion);        
        if(sumi !==null){
            $("#mensajeGPCM_Cob").html("<span class='lbFracaso'>SUMINISTRO REPETIDO: NO SE ADMITE DUPLICIDAD </span>");
            $("#txtNumInscripcionGPCM_Cob").focus();
            return;
        }
        var codTipoAccion = $("#txtIdTipoCorteGPCM_Cob").val();
        ajaxGeneral("verificaSuministroParaProgramaCorteLevantamiento.htm",{
            numInscripcion:numInscripcion,
            codTipoAccion: codTipoAccion
        }, 
        function(){
            $("#mensajeGPCM_Cob").html("<span class='lbinfo'>BUSCANDO SUMINISTRO</span>");
            $("#btnGenerarGPCM_Cob").button("option","disabled",true);
            $("#btnAgregarGPCM_Cob").button("option","disabled",true);
            $("#btnImprimirGPCM_Cob").button('option','disabled',true);
        }, 
        function(datare){
            ejecutarSuccessDefault(datare,
                function(mensaje,datar){                
                    var data = JSON.parse(datar);
                    data.id=data.numInscripcion;
                    $("#mensajeGPCM_Cob").html(mensaje);
                    data.idService=Number($("#txtIdTipoServiceGPCM_Cob").val());
                    data.service=$("#txtDescTipoServiceGPCM_Cob").val();
                    data.idCorte=Number($("#txtIdTipoCorteGPCM_Cob").val());
                    data.corte=$("#txtDescTipoCorteGPCM_Cob").val();
                    data.idCasoAplicacionCorte=Number($("#txtIdCasoCorteGPCM_Cob").val());
                    data.casoAplicacionCorte=$("#txtDescCasoCorteGPCM_Cob").val();
                    addSuministroGPCM_Cob(data);
                    $("#txtNumInscripcionGPCM_Cob").val("");
                },
                function(mensaje){
                    $("#mensajeGPCM_Cob").html(mensaje);
                },
                function(mensaje){
                    $("#mensajeGPCM_Cob").html(mensaje);
                });
        },
        function(a,b,errorThrow){
            $("#mensajeGPCM_Cob").html(errorThrow);
        }, 
        function(){
            $("#btnAgregarGPCM_Cob").button("option","disabled",false);
            if($("#listGPCM_Cob").getGridParam('records')!==0){
                $("#btnGenerarGPCM_Cob").button("option","disabled",false);
            }
            $("#txtNumInscripcionGPCM_Cob").focus();            
        });    
    });
    $("#btnGenerarGPCM_Cob").click(function () {
        if ($("#txtIdTipoCorteGPCM_Cob").val() == "500") {
            var campos = [
                {
                    id: "#txtIdCasoCorteGPCM_Cob",
                    descripcion: "CASO_DE_APLICACION_DE_CIERRE_SIMPLE"
                }
            ];
            if ($("#txtIdCasoCorteGPCM_Cob").val() == "99") {
                campos.push({
                    id: "#txtOtroCasoCierreSimpleGPCM_Cob",
                    descripcion: "ESPECIFICACION_OTRO_CASO_DE_APLICACION_DE_CIERRE_SIMPLE"

                });
            }
            var mensaje = evaluarCamposVacios(campos);
            if ($.trim(mensaje).length != 0) {
                $("#mensajeGPCM_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
                return;
            }
        }
        $("#dialog-ConfirmaGenerarProgramaCortesAguaManualGPCM_Cob").dialog("open");
    });   
    
    $("#txtNumInscripcionGPCM_Cob").focus(function(){
        $(this).select();
    }); 
    cargarServiceGPCM_Cob(listaTipoServiceCAS);
    cargarCorteGPCM_Cob(listaTipoAccionCorte);
    cargarCasosAplicacionCorteGPCM_Cob(listaCasoAplicacionCorte);
    saltoSiguiente("#txtNumInscripcionGPCM_Cob", "#btnAgregarGPCM_Cob", 'num');
    $("#btnImprimirGPCM_Cob").click(function(){        
        $.download('GenerarReporte_ProgramaCortes.htm','filename=reporte&format=pdf&numPrograma='+$("#txtNumProgramaCortesGPCM_Cob").val(),'btnImprimirGPCM_Cob','mensajeGPCM_Cob');
    });
    $("#txtNumProgramaCortesGPCM_Cob").val("");
    $("#trCasoAplicacionCierre").hide();
    $("#txtOtroCasoCierreSimpleGPCM_Cob").hide();

}

function cargarServiceGPCM_Cob(listaTipoServiceCAS){
    
    cargaDataAutoComp(listaTipoServiceCAS, "#txtIdTipoServiceGPCM_Cob", "#txtDescTipoServiceGPCM_Cob", "#txtIdTipoCorteGPCM_Cob",function(){
        cambiarServiceATablaSuministroGPCM_Cob();
    });
}
function cargarCorteGPCM_Cob(listaTipoCorteCAS){
    
    cargaDataAutoComp(listaTipoCorteCAS, "#txtIdTipoCorteGPCM_Cob", "#txtDescTipoCorteGPCM_Cob", "#txtIdCasoCorteGPCM_Cob",function(id){
        cambiarCorteATablaSuministroGPCM_Cob();
        if (id == '500') {
            $("#trCasoAplicacionCierre").show();
            $("#listGPCM_Cob").showCol("casoAplicacionCorte");
        } else {
            $("#trCasoAplicacionCierre").hide();
            $("#listGPCM_Cob").hideCol("casoAplicacionCorte");
        }
        
    });
}
function cargarCasosAplicacionCorteGPCM_Cob(listaCasoAplicacionCorte){
    
    cargaDataAutoComp(listaCasoAplicacionCorte, "#txtIdCasoCorteGPCM_Cob", "#txtDescCasoCorteGPCM_Cob", "#txtNumInscripcionGPCM_Cob",function(){
        cambiarCasoAplicacionCorteATablaSuministroGPCM_Cob();
    });
}

function generarProgramaCortesAguaManualGPCM_Cob(){
    var dataToSend= [];
    var dataTmp= [];        
    dataTmp= eval($("#listGPCM_Cob").getGridParam('data'));
    var otroCasoCierreSimpleGPCM_Cob = $("#txtOtroCasoCierreSimpleGPCM_Cob").val();
    for(var i in dataTmp){
        dataToSend.push({
            numInscripcion:dataTmp[i].id,
            idService:dataTmp[i].idService,
            idCorte:dataTmp[i].idCorte,
            idCasoAplicacionCorte:dataTmp[i].idCasoAplicacionCorte,
            otroCasoCierreSimple:otroCasoCierreSimpleGPCM_Cob,
        });
    }
    ajaxGeneral("generarProgramaCortesAguaManual.htm",{
        data: JSON.stringify(dataToSend)
    }, 
    function(){
        $("#mensajeGPCM_Cob").html("<span class='lbinfo'>GENERANDO PROGRAMA DE CORTES MANUAL...</span>");
        $("#btnGenerarGPCM_Cob").button("option","disabled",true);
        $("#btnAgregarGPCM_Cob").button("option","disabled",true);
        $("#btnImprimirGPCM_Cob").button('option','disabled',true);
        $("#txtNumProgramaCortesGPCM_Cob").val("");
    }, 
    function(datare){
        ejecutarSuccessDefault(datare,
            function(mensaje,datar){
                $("#mensajeGPCM_Cob").html(mensaje);
                var datare = JSON.parse(datar);
                asignarValorAC("#txtIdTipoServiceGPCM_Cob", "#txtDescTipoServiceGPCM_Cob", "");
                asignarValorAC("#txtIdTipoCorteGPCM_Cob", "#txtDescTipoCorteGPCM_Cob", "");
                asignarValorAC("#txtIdCasoCorteGPCM_Cob", "#txtDescCasoCorteGPCM_Cob", "");
                $("#txtNumInscripcionGPCM_Cob").val("");                
                $("#txtOtroCasoCierreSimpleGPCM_Cob").val("");                
                $("#listGPCM_Cob").clearGridData();
                $("#txtNumProgramaCortesGPCM_Cob").val(datare.numPrograma);
                $("#btnGenerarGPCM_Cob").button("option","disabled",true);
                $("#btnImprimirGPCM_Cob").button('option','disabled',false);
                $("#listGPCM_Cob").trigger('reloadGrid');
            },
            function(mensaje){
                $("#mensajeGPCM_Cob").html(mensaje);
            },
            function(mensaje){
                $("#mensajeGPCM_Cob").html(mensaje);
            });
    },
    function(a,b,errorThrow){
        $("#mensajeGPCM_Cob").html(errorThrow);
    }, 
    function(){
        $("#btnGenerarGPCM_Cob").button("option","disabled",true);
        $("#btnAgregarGPCM_Cob").button("option","disabled",false);
        $("#txtIdTipoServiceGPCM_Cob").focus();
    });
}

function addSuministroGPCM_Cob(suministro){
    suministro.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btnDelAGM_Mac'"+suministro.id+" onclick='delSuministroGPCM_Cob("+suministro.id+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    $("#listGPCM_Cob").addRowData(0,suministro,"first");
    $("#listGPCM_Cob").trigger('reloadGrid');
    $("#btnGenerarGPCM_Cob").button("option","disabled",false);                     
}

function delSuministroGPCM_Cob(id){    
    $("#listGPCM_Cob").delRowData(id);
    $("#listGPCM_Cob").trigger('reloadGrid');
    if($("#listGPCM_Cob").getGridParam('records')===0){
        $("#btnGenerarGPCM_Cob").button("option","disabled",true);
    } 
}
    
function crearComponentesGPCM_Cob(){
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarProgramaCortesAguaManualGPCM_Cob", null,
        function(){
            generarProgramaCortesAguaManualGPCM_Cob();
        },
        null,"&iquest;EST\xC1 SEGURO DE GENERAR PROGRAMA DE CORTES CON LOS SUMINISTROS SELECCIONADOS?");
    $("#tablaGPCM_Cob").html("<table id='listGPCM_Cob'></table><div id='plistGPCM_Cob'></div>");
    jQuery("#listGPCM_Cob").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        width:470, 
        heigth:125,
        rowNum: 10,
        rowList: [5,10],
        colNames:['N&deg; Inscripci&oacute;n','Cliente','Id. Service','Service','Id. Corte','Corte','Id. Caso Aplicacion Cierre','Caso Aplicacion Cierre','<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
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
            name:'idCasoAplicacionCorte',
            index:'idCasoAplicacionCorte', 
            width:4,sorttype:"int",
            align:'center',
            hidden:true
        },

        {
            name:'casoAplicacionCorte',
            index:'casoAplicacionCorte', 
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
        pager: "#plistGPCM_Cob",
        viewrecords: true,

        caption: "SUMINISTROS PARA PROGRAMA DE CORTES"
    });   
    $("#btnGenerarGPCM_Cob").button("option","disabled",true);
    $("#btnImprimirGPCM_Cob").button('option','disabled',true);
}
function cambiarServiceATablaSuministroGPCM_Cob(){
     var data= [];        
    data= eval($("#listGPCM_Cob").getGridParam('data'));
    if(data.length>0){
        var idTipoService=$("#txtIdTipoServiceGPCM_Cob").val();
        var service= $("#txtDescTipoServiceGPCM_Cob").val();
        for(var i in data){
             data[i].idService=idTipoService;
             data[i].service=service;
        }
        $("#listGPCM_Cob").clearGridData();
        $("#listGPCM_Cob").jqGrid('setGridParam',{
                data:data
        });
        $("#listGPCM_Cob").trigger('reloadGrid');
    }    
}
function cambiarCorteATablaSuministroGPCM_Cob(){
     var data= [];        
    data= eval($("#listGPCM_Cob").getGridParam('data'));
    if(data.length>0){
        var idTipoCorte=$("#txtIdTipoCorteGPCM_Cob").val();
        var corte= $("#txtDescTipoCorteGPCM_Cob").val();
        for(var i in data){
             data[i].idCorte=idTipoCorte;
             data[i].corte=corte;
        }
        $("#listGPCM_Cob").clearGridData();
        $("#listGPCM_Cob").jqGrid('setGridParam',{
                data:data
        });
        $("#listGPCM_Cob").trigger('reloadGrid');
    }    
}

function cambiarCasoAplicacionCorteATablaSuministroGPCM_Cob() {
    var data = [];
    data = eval($("#listGPCM_Cob").getGridParam('data'));
    var idCasoAplicacionCorte = $("#txtIdCasoCorteGPCM_Cob").val();
    var casoAplicacionCorte = $("#txtDescCasoCorteGPCM_Cob").val();
    if (data.length > 0) {
        for (var i in data) {
            data[i].idCasoAplicacionCorte = idCasoAplicacionCorte;
            data[i].casoAplicacionCorte = casoAplicacionCorte;
        }
        $("#listGPCM_Cob").clearGridData();
        $("#listGPCM_Cob").jqGrid('setGridParam', {
            data: data
        });
        $("#listGPCM_Cob").trigger('reloadGrid');
    }
    if (idCasoAplicacionCorte == '99') {
        $("#txtOtroCasoCierreSimpleGPCM_Cob").show();
        $("#txtOtroCasoCierreSimpleGPCM_Cob").focus();
        $("#txtOtroCasoCierreSimpleGPCM_Cob").select();
        $("#txtDescCasoCorteGPCM_Cob").removeClass('w100');
        $("#txtDescCasoCorteGPCM_Cob").addClass('w25');
    } else {
        $("#txtOtroCasoCierreSimpleGPCM_Cob").hide();
        $("#txtDescCasoCorteGPCM_Cob").removeClass('w25');
        $("#txtDescCasoCorteGPCM_Cob").addClass('w100');
    }
}

function after_ready_cob_generarProgramaCortesManual(){
    crearComponentesGPCM_Cob();
    $("#txtIdTipoServiceGPCM_Cob").focus();
}