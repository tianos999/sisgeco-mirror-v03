function inicializar_mac_anularConvenioAutomatico(listaProvincias,usuarioProvincia,usuarioDistrito,listaSituacionDatComp, objPeriodo){
    after_ready_mac_anularConvenioAutomatico();
    crearComponentesACA_Mac(listaSituacionDatComp);
    asignarEventosACA_Mac(listaProvincias,usuarioProvincia,usuarioDistrito, objPeriodo);
    $("#btnBuscarConveniosAnularACA_Mac").click(function(){
        var tipo_busq=0;
        var compPredio__BSU;
        compPredio__BSU = [{
            id:"#txtIdProvinciaACA_Mac",
            descripcion:"PROVINCIA"
        },{
            id:"#txtIdDistritoACA_Mac",
            descripcion:"DISTRITO"
        },
        {
            id:"#txtIdCicloACA_Mac",
            descripcion:"CICLO"
        },{
            id:"#txtIdSituacionACA_Mac" ,
            descripcion : "SITUACION_DE_LA_CONEXION"
        }];        
        var mensaje = evaluarCamposVacios(compPredio__BSU);
        if($.trim(mensaje).length!=0){
            $("#mensajeACA_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            
            var data={
                idProvincia:$("#txtIdProvinciaACA_Mac").val(),
                idDistrito:$("#txtIdDistritoACA_Mac").val(),
                idCiclo:$("#txtIdCicloACA_Mac").val(),
                idSituacionConexion:$("#txtIdSituacionACA_Mac").val(),
                anio:$("#txtAnioACA_Mac").val(),
                mes:$("#txtMesACA_Mac").val()
            }
            ajaxGeneral("buscarConveniosParaAnularAutomatico.htm",data, function(){
                $("#btnBuscarConveniosAnularACA_Mac").blur();
                $("#mensajeACA_Mac").html("<span class='lbinfo2'>BUSCANDO DATOS...</span>");
                $("#btnBuscarConveniosAnularACA_Mac").button("option","disabled",true);
                $("#listSuministrosACA_Mac").clearGridData();
                $("#btnAnularACA_Mac").hide();
                $("#btnImprimirReporteACA_Mac").hide();
            },function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    var miData = JSON.parse(datat);
                    $("#mensajeACA_Mac").html(msg);                    
                    $("#btnAnularACA_Mac").show();
                    $("#listSuministrosACA_Mac").jqGrid('setGridParam',{
                        data: miData
                    });
                    $("#listSuministrosACA_Mac").trigger('reloadGrid');                       
                },function(msg){
                    $("#mensajeACA_Mac").html(msg);                    
                },function(msg){
                    $("#mensajeACA_Mac").html(msg);
                });
            }, function(){}, function(){
                $("#btnBuscarConveniosAnularACA_Mac").button("option","disabled",false);
            }, false); 
        }
          
    });
    $("#btnAnularACA_Mac").click(function(){
        $("#dialog_confirmaAnulacion_convenio_auto").dialog("open");
    });
    $("#btnImprimirReporteACA_Mac").click(function(){
        generarReporteConveniosAnuladosAutomatico();
    });
}
function crearComponentesACA_Mac(listaSituacionDatComp){
    cargaDataAutoComp(listaSituacionDatComp, "#txtIdSituacionACA_Mac", "#txtDescSituacionACA_Mac","#btnBuscarConveniosAnularACA_Mac");
    crearDialogMensajeConfirmacion("#dialog_confirmaAnulacion_convenio_auto", null,function(){
        anular_convenio_auto_Mac();
    },
    null,"&#191; CONFIRMA ANULACION DE CONVENIOS ?");
}
function anular_convenio_auto_Mac(){
    var arrayConvenioAnular = [];
    var data = $("#listSuministrosACA_Mac").getGridParam('data');    
    for(var i in data){
        arrayConvenioAnular.push(data[i].id_cor_convenio);
    }
    ajaxGeneral("anularConveniosAutomatico.htm", {
        listaConvenioAnular:arrayConvenioAnular
    },
    function(){
        $("#btnBuscarConveniosAnularACA_Mac").button('option','disabled',true);
        $("#btnAnularACA_Mac").button('option','disabled',true);
        $("#mensajeACA_Mac").html("<span class='lbinfo2'>ANULANDO CONVENIOS...</span>");
    }, function(dataRecibida){
        ejecutarSuccessDefault(dataRecibida, function(msg,data){
            $("#mensajeACA_Mac").html(msg);
            $("#btnImprimirReporteACA_Mac").show();
        }, function(msg){
            $("#mensajeACA_Mac").html(msg);
            $("#btnAnularACA_Mac").button("option","disabled",false);
        }, function(msg){
            $("#mensajeACA_Mac").html(msg);
            $("#btnAnularACA_Mac").button("option","disabled",false);
        });            
    },function(){}, function(){
        $("#btnBuscarConveniosAnularACA_Mac").button('option','disabled',false);
    });
}
function cargarTablaSuministrosanularConvenioAutomaticoACA_Mac(datar){
    $("#id_tabla_AnularConvenioAutomaticoACA_Mac").html("<table id='listSuministrosACA_Mac'></table><div id='plistSuministrosACA_Mac'></div>");
    jQuery("#listSuministrosACA_Mac").jqGrid({
        data:datar,
        datatype: "local",
        height: 'auto',
        width:680,
        rowNum: 10,
        rowList: [10],
        colNames:['Suministro','Cod. Catastral','Cliente', 'Direccion','Convenio','Tipo Conv.'],
        colModel:[
        {
            name:'num_inscripcion',
            index:'num_inscripcion',
            width:1,
            align:'center'
        },
        
        {
            name:'cod_catastral',
            index:'cod_catastral', 
            width:3, 
            align:'center'
        },

        {
            name:'nom_completo', 
            index:'nom_completo', 
            width:5, 
            align:'left'
        },

        {
            name:'direccion', 
            index:'direccion', 
            width:5, 
            align:'left'
        },
        {
            name:'id_cor_convenio',
            index:'id_cor_convenio',
            width:3,
            sorttype:"int",
            align:'center'
        },
        {
            name:'tipo_convenio',
            index:'tipo_convenio',
            width:3,
            align:'center'
        }
        ],
        pager: "#plistSuministrosACA_Mac",
        viewrecords: true,
        hidegrid: false, 
        sortname: 'cod_catastral',
        caption: "Tabla Suministros"
    });
    $.addBtnImprimir("#listSuministrosACA_Mac");
}
function asignarEventosACA_Mac(listaProvincias,usuarioProvincia,usuarioDistrito, objPeriodo){
    crearPeriodo( "#txtMesACA_Mac",  "#txtHPeriodoAca_Mac",  "#txtAnioACA_Mac",  "#txtAnioACA_Mac", objPeriodo, "#txtIdProvinciaACA_Mac");
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaACA_Mac",
        descCompProvincia : "#txtDescProvinciaACA_Mac",
        idCompDistrito : "#txtIdDistritoACA_Mac",
        descCompDistrito : "#txtDescDistritoACA_Mac",
        idCompSiguiente : "#txtIdCicloACA_Mac",
        funcionDistrito : funcionAutoCompDistritoACA_Mac

    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompDistritoACA_Mac(idProvincia){
    return  function(idDistrito){        
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloACA_Mac", "#txtDescCicloACA_Mac", "#txtIdSituacionACA_Mac",null,false);
    };
}
function after_ready_mac_anularConvenioAutomatico(){
    $("#btnBuscarConveniosAnularACA_Mac").button();
    $("#btnAnularACA_Mac").button();
    $("#btnImprimirReporteACA_Mac").button();
    estilizaBoton("#btnBuscarConveniosAnularACA_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAnularACA_Mac", BTN.GENERAR);
    estilizaBoton("#btnImprimirReporteACA_Mac", BTN.IMPRIMIR);
    $("#btnAnularACA_Mac").hide();
    $("#btnImprimirReporteACA_Mac").hide();
    cargarTablaSuministrosanularConvenioAutomaticoACA_Mac();
}
function generarReporteConveniosAnuladosAutomatico(){
    $.download('ReporteConveniosAnulados.htm','filename=reporte&format=pdf&idProvincia=' + $("#txtIdProvinciaACA_Mac").val()+'&idDistrito='+ $("#txtIdDistritoACA_Mac").val()+'&idCiclo='+ $("#txtIdCicloACA_Mac").val()+'&idSituacionConexion='+ $("#txtIdSituacionACA_Mac").val(),"btnImprimirReporteACA_Mac","mensajeACA_Mac");    
}