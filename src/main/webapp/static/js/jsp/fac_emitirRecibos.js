function inicializar_fac_emitirRecibos(listaProvincias,usuarioProvincia,usuarioDistrito, objPeriodo){
    crearComponentesER_Fac(objPeriodo);
    asignarEventosER_Fac(listaProvincias,usuarioProvincia,usuarioDistrito);    
}

function crearComponentesER_Fac(objPeriodo){
    crearPeriodo("#txtMesER_Fac", "#txtHPeriodoER_Fac", "#txtAnioER_Fac", "#txtHPeriodoER_Fac", objPeriodo, "#txtIdProvinciaER_Fac");
    $("#btnEmitirRecibosER_Fac").button();
    $("#btnSuminSinSecRepartoER_Fac").button();
    estilizaBoton("#btnEmitirRecibosER_Fac", BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnSuminSinSecRepartoER_Fac", BTN.BUSCAR);
    $("#btnSuminSinSecRepartoER_Fac").hide();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEmitirRecibosER_Fac", null,
        function(){
            generarReporteER_Fac();
            $("#dialog-ConfirmaEmitirRecibosER_Fac").dialog("close");
        },
        null, "&#191; Seguro que desea Emitir REcibos ?");    
    $("#btnEmitirRecibosER_Fac").click(function(){
        verificarDatosER_Fac();
    });
    $("#btnSuminSinSecRepartoER_Fac").click(function(){
        obtenerSuminSinSecRepartoER_Fac();        
    });
    $("#dialog-SuministroSinSecuenciaRepartoER_Fac" ).dialog( "destroy" );
    $("#dialog-SuministroSinSecuenciaRepartoER_Fac" ).dialog({
        autoOpen: false,
        height: 300,
        width: 700,
        modal: true,            
        resizable: false,
        buttons: {
            Cancelar: function() {
                $( this ).dialog( "close" );
            }
        }
    });
}
function obtenerSuminSinSecRepartoER_Fac(){
    var prueba = [            
    {
        id:"#txtIdProvinciaER_Fac",
        descripcion:"PROVINCIA"
    },

    {
        id:"#txtIdDistritoER_Fac",
        descripcion:"DISTRITO"
    },

    {
        id:"#txtIdCicloER_Fac",
        descripcion:"CICLO"
    },

    {
        id:"#txtIdSectorER_Fac",
        descripcion:"SECTOR"
    }            
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if($.trim(mensaje).length!=0){
        $("#mensajeReporteER_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        $("#txtIdDistritoER_Fac").focus();
    }else{
        traerSuministrosSinSecuenciaRepartoER_Fac();
    }
}
function asignarEventosER_Fac(listaProvincias,usuarioProvincia,usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaER_Fac",
        descCompProvincia : "#txtDescProvinciaER_Fac",
        idCompDistrito : "#txtIdDistritoER_Fac",
        descCompDistrito : "#txtDescDistritoER_Fac",
        idCompSiguiente : "#txtIdCicloER_Fac",
        funcionDistrito : funcionAutoCompDistritoFac_ER

    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}


function funcionAutoCompDistritoFac_ER(idProvincia){
    return  function(idDistrito){
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorER_Fac", "#txtDescSectorER_Fac", "#btnEmitirRecibosER_Fac",null,true,true);
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloER_Fac", "#txtDescCicloER_Fac", "#txtIdSectorER_Fac",null,false);
    };
}

function verificarDatosER_Fac(){    
    $("#mensajeReporteER_Fac").html("");
    var compRegUniFam = [
    {
        id:"#txtMesER_Fac",
        descripcion:"MES"
    },{
        id:"#txtAnioER_Fac",
        descripcion:"A&Ntilde;O"
    },
    {
        id:"#txtIdProvinciaER_Fac",
        descripcion:"PROVINCIA"
    },{
        id:"#txtIdDistritoER_Fac",
        descripcion:"DISTRITO"
    },

    {
        id:"#txtIdCicloER_Fac",
        descripcion:"CICLO"
    },

    {
        id:"#txtIdSectorER_Fac",
        descripcion:"SECTOR"
    }
    ];
    var mensaje = evaluarCamposVacios(compRegUniFam);
    if($.trim(mensaje).length!=0) {
        $("#mensajeReporteER_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
    }
    else{
        $("#mensajeReporteER_Fac").html("");
        $("#dialog-ConfirmaEmitirRecibosER_Fac").dialog("open");
    }
}

function generarReporteER_Fac(){
    $("#mensajeReporteER_Fac").text("");
    $("#btnEmitirRecibosER_Fac").button("option","disabled",true);
    var midatita = {
        idProvincia: $("#txtIdProvinciaER_Fac").val(),
        idDistrito: $("#txtIdDistritoER_Fac").val(),
        idCiclo: $("#txtIdCicloER_Fac").val(),
        mes: $("#txtMesER_Fac").val(),
        anio: $("#txtAnioER_Fac").val(),
        idSector: $("#txtIdSectorER_Fac").val()
    };
    var param = $.param(midatita);
    ajaxGeneral("buscarEstadoDistritoPeriodo.htm",midatita, function(){
        $("#btnSuminSinSecRepartoER_Fac").hide();
        },function(datar){
            ejecutarSuccessDefault(datar,function(msg,miData){
                ajaxGeneral("obtenerCantidadSuministros_SinSecuenciaReparto.htm", midatita, function(){        
                    },
                        function(datare){
                            ejecutarSuccessDefault(datare, function(msg1,data1){
                                 $.download('emitirRecibos.htm','filename=reporte&format=tar&' + param,"btnEmitirRecibosER_Fac","mensajeReporteER_Fac",
                                "GENERANDO RECIBOS...","RECIBOS GENERADOS CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR RECIBOS");
                            }, function(msg1){
                                $("#mensajeReporteER_Fac").html(msg1);
                                 $("#btnEmitirRecibosER_Fac").button("option","disabled",false);
                                 $("#btnSuminSinSecRepartoER_Fac").show();
                            }, function(msg1){
                                $("#mensajeReporteER_Fac").html(msg1);
                                $("#btnEmitirRecibosER_Fac").button("option","disabled",false);
                            });
                        }, function(){
                        }, function(){
                    });
            },function(msg){
                $("#mensajeReporteER_Fac").html(msg);
                $("#btnEmitirRecibosER_Fac").button("option","disabled",false);
            },function(msg){
                $("#mensajeReporteER_Fac").html(msg);
                $("#btnEmitirRecibosER_Fac").button("option","disabled",false);
            });
        }, function(){}, function(){
        }); 
        
        
}
function traerSuministrosSinSecuenciaRepartoER_Fac(){
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaER_Fac").val();
    data.idDistrito = $("#txtIdDistritoER_Fac").val();
    data.idCiclo = $("#txtIdCicloER_Fac").val();        
    ajaxGeneral("buscarSuministros_SinSecuenciaReparto.htm", data, function(){
        $("#btnSuminSinSecRepartoER_Fac").button("option","disabled",true);        
        $("#mensajeReporteER_Fac").html("<span class='lbinfo'>OBTENIENDO SUMINISTROS SIN SECUENCIA DE REPARTO...</span>");
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            llenaTablaSuministrosSinSecuenciaRepartoER_Fac(datat);
            $("#dialog-SuministroSinSecuenciaRepartoER_Fac").dialog("open");
            $("#mensajeReporteER_Fac").html(msg);
            $("#btnSuminSinSecRepartoER_Fac").button("option","disabled",false);
        }, function(msg){
            $("#mensajeReporteER_Fac").html(msg);
        }, function(msg){
            $("#mensajeReporteER_Fac").html(msg);
        });            
    }, function(){
    }, function(){
    });
}
function llenaTablaSuministrosSinSecuenciaRepartoER_Fac(datar){ 
    var lastSel1;
    $("#id_Tabla_SuministrosSinSecuenciaRepartoER_Fac").html("<br><br><table  width='80%' align='center' id='list_Tabla_SuministrosSinSecRepartoER_Fac'></table><div id='plist_Tabla_SuministrosSinSecRepartoER_Fac'></div>");
    jQuery("#list_Tabla_SuministrosSinSecRepartoER_Fac").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray1",
        width:'650',                
        rowNum: 10,
        rowList: [10,15],
        colNames:['Suministro','Cod. Catastral','Direccion'],
        cellsubmit:'clientArray1',
        editurl:'clientArray1', 

        colModel:[
        {
            name:'num_inscripcion',
            index:'num_inscripcion',
            width:15,
            sorttype:"int",
            align:'center',
            search:false

        },
        {
            name:'cod_catastral',
            index:'cod_catastral',
            width:20,
            align:'center',
            key:true,
            search:true
        },
        {
            name:'direccion',
            index:'direccion',
            width:60,
            align:'center',
            search:true
        }
        ],

        pager: "#plist_Tabla_SuministrosSinSecRepartoER_Fac",
        viewrecords: true,
        sortname: 'num_inscripcion',
        caption: "Tabla Suministros Asociados a una Ruta"
    });
    $("#list_Tabla_SuministrosSinSecRepartoER_Fac").jqGrid('filterToolbar', {
        stringResult: true, 
        searchOnEnter: true, 
        defaultSearch:'cn'
    });
    $("#list_Tabla_SuministrosSinSecRepartoER_Fac")[0].triggerToolbar();
    $.addBtnImprimir("#list_Tabla_SuministrosSinSecRepartoER_Fac");
}