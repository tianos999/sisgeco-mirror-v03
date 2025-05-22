var llamadas_ajax_GC=null;

function crearComponentesGC_Med(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo,isAbiertoPeriodoActual){
    $("#btnProcesarGC_Med").button();   
    estilizaBoton("#btnProcesarGC_Med", BTN.GENERAR);
    
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGC_Med",null,function(){
        $("#dialog-ConfirmaGC_Med").dialog('close');
        generarConsumos_GC_Med();
    }, null, "&iquest;EST&Aacute; CONFORME CON LAS LECTURAS?.<br/> NO SE PODRA REPETIR ESTE PROCESO <br/> &#191; ESTA SEGURO DE GENERAR LOS CONSUMOS ?",350,150);
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaGC_Med",
        descCompProvincia : "#txtDescProvinciaGC_Med",
        idCompDistrito : "#txtIdDistritoGC_Med",
        descCompDistrito : "#txtDescDistritoGC_Med",            
        idCompSiguiente : "#txtIdCicloGC_Med",
        funcionDistrito : funcionDistritosAutoCompMed_GC
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    var idSiguientePeriodo = usuarioProvincia==0?"#txtIdProvinciaGC_Med":usuarioDistrito==0?"#txtIdDistritoGC_Med":"#txtIdCicloGC_Med";
    if(isAbiertoPeriodoActual){
        crearPeriodo("#txtMesGC_Med", "#txtHPeriodoGC_Med", "#txtAnioGC_Med", "#txtHPeriodoGC_Med", objPeriodo, idSiguientePeriodo);    
    }else{
        $("#btnProcesarGC_Med").button('option','disabled',true);
        setMensaje("#mensajeGC_Med", "NO SE HA ENCONTRADO UN PERIODO ABIERTO",3);
        
    }
    
}

function asignarEventosGC_Med(){
    saltoSiguiente("#txtIdDistritoGC_Med","#txtIdCicloGC_Med","");
    //    saltoSiguiente("#txtIdCicloGC_Med","#btnProcesarGC_Med","");    
    
    $("#btnProcesarGC_Med").click(function(){
        var compGenerConsu_GC_Med = [{
            id:"#txtIdProvinciaGC_Med" , 
            descripcion : "ID_PROVINCIA"
        },
        {
            id:"#txtIdDistritoGC_Med" , 
            descripcion : "ID_DISTRITO"
        },{
            id:"#txtIdCicloGC_Med" , 
            descripcion : "ID_CICLO"
        },{
            id:"#txtMesGC_Med" , 
            descripcion : "MES"
        },{
            id:"#txtAnioGC_Med" , 
            descripcion : "A&Ntilde;O"
        }];
        var mensaje = evaluarCamposVacios(compGenerConsu_GC_Med);
        if($.trim(mensaje).length!=0){
            $("#mensajeGC_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdProvinciaGC_Med").focus();
        }
        else {
            var data={
                id_provincia:$("#txtIdProvinciaGC_Med").val(),
                id_distrito:$("#txtIdDistritoGC_Med").val(),
                id_ciclo:$("#txtIdCicloGC_Med").val(),
                mes:$("#txtMesGC_Med").val(),
                anio:$("#txtAnioGC_Med").val()
            };
            ajaxGeneral("verificarCierreCicloMedicion.htm", data, 
                function(){
                    $("#btnProcesarGC_Med").button('option','disabled',true);
                },
                function(datar){
                    ejecutarSuccessDefault(datar, function(msg,data){
                        $("#hdd_anio_GC_Med").val($("#txtAnioGC_Med").val());
                        $("#hdd_mes_GC_Med").val($("#txtMesGC_Med").val());
                        $("#hdd_id_provincia_GC_Med").val($("#txtIdProvinciaGC_Med").val());
                        $("#hdd_id_distrito_GC_Med").val($("#txtIdDistritoGC_Med").val());
                        $("#hdd_id_ciclo_GC_Med").val($("#txtIdCicloGC_Med").val());
                        
                        var obj=JSON.parse(data);
                        if(parseInt(obj.id_estado)==1){
                            $("#dialog-ConfirmaGC_Med").dialog("open");
                        }
                        if(parseInt(obj.id_estado)==2){
                            $("#btnProcesarGC_Med").button('option','disabled',true);
                            $("#mensajeGC_Med").html(msg);
                            $("#id_valor_avance_GC_Med").html("<strong>"+obj.porc_avance+" % DEL PROCESO COMPLETADO</strong>");
                            $( "#id_avance_GC_Med" ).progressbar({
                                value: obj.porc_avance
                            });
                            $("#id_avance_GC_Med").show();
                            $("#id_valor_avance_GC_Med").show();
                            activar_sincronizacion_progreso_GC();
                        }
                    },function(msg){
                        $("#id_avance_GC_Med").hide();
                        $("#id_valor_avance_GC_Med").hide();
                        $("#mensajeGC_Med").html(msg);                        
                    },function(msg){
                        $("#mensajeGC_Med").html(msg);
                    });
                },
                function(a,b,errorThrow){
                    $("#mensajeGC_Med").html(errorThrow);
                }, 
                function(){
                    $("#btnProcesarGC_Med").button('option','disabled',false);
                    $("#btnProcesarGC_Med").blur();
                }, true
                );
        }
    });
}

function activar_sincronizacion_progreso_GC(){
    llamadas_ajax_GC= setInterval(function(){
        actualizar_barra_progreso_GC();
    }, 3000);
}
function desactivar_sincronizacion_progreso_GC(){
    clearInterval(llamadas_ajax_GC);
}
function actualizar_barra_progreso_GC(){
    if($("#hdd_id_provincia_GC_Med").val()==null||$("#hdd_id_provincia_GC_Med").val()==''||$("#hdd_id_provincia_GC_Med").val()==undefined){
        clearInterval(llamadas_ajax_GC);
    }else{
        var data={
            id_provincia:$("#hdd_id_provincia_GC_Med").val(),
            id_distrito:$("#hdd_id_distrito_GC_Med").val(),
            id_ciclo:$("#hdd_id_ciclo_GC_Med").val(),
            mes:$("#hdd_mes_GC_Med").val(),
            anio:$("#hdd_anio_GC_Med").val()
        };
        ajaxGeneral("consultar_progreso_estado_distrito.htm", data, 
            function(){},
            function(datar){
                ejecutarSuccessDefault(datar, function(msg,data){
                    if(parseInt(data)>=0){
                        $( "#id_avance_GC_Med" ).progressbar({
                            value: parseInt(data)
                        });
                        $("#id_valor_avance_GC_Med").html("<strong>"+data+" % DEL PROCESO COMPLETADO</strong>");
                        if(parseInt(data)==100){
                        
                            $( "#id_avance_GC_Med" ).hide();
                            $("#mensajeGC_Med").html("<span class='lbinfo2'>PROCESO DE GENERACION DE CONSUMOS TERMINADO SATISFACTORIAMENTE</span>");
                            $("#id_valor_avance_GC_Med").html("<strong>PROCESO COMPLETADO AL 100%</strong>");
                            desactivar_sincronizacion_progreso_GC();
                        }
                    } else{
                        $( "#id_avance_GC_Med" ).hide();
                        $("#mensajeGC_Med").html("<span class='lbFracaso'>HA OCURRIDO UN ERROR EN LA PROCESO, REVISE SUS NOTIFICACIONES</span>");
                        $("#id_valor_avance_GC_Med").html("");
                        
                    }
                    
                },function(msg){
                    $("#mensajeGC_Med").html(msg);
                },function(msg){
                    $("#mensajeGC_Med").html(msg);
                });
            },
            function(a,b,errorThrow){
                $("#mensajeGC_Med").html(errorThrow);
            }, 
            function(){
                
            }, false
            );
    }
}


function inicializar_med_generarConsumos(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo,isAbiertoPeriodoActual){
    $("#id_avance_GC_Med").hide();
    $("#id_valor_avance_GC_Med").hide();
    crearComponentesGC_Med(listaProvincias, usuarioProvincia, usuarioDistrito, objPeriodo,isAbiertoPeriodoActual);
    asignarEventosGC_Med();
    $("#txtMesGC_Med").focus();
}
function funcionDistritosAutoCompMed_GC(idProvincia){
    return function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloGC_Med", "#txtDescCicloGC_Med", "#btnProcesarGC_Med");
    };
}
function generarConsumos_GC_Med(){     
    
    var data={
        id_provincia:$("#txtIdProvinciaGC_Med").val(),
        id_distrito:$("#txtIdDistritoGC_Med").val(),
        id_ciclo:$("#txtIdCicloGC_Med").val(),
        mes:$("#txtMesGC_Med").val(),
        anio:$("#txtAnioGC_Med").val()
    };
    var exito=false;
    ajaxGeneral("generarConsumos.htm", data, 
        function(){
            $("#btnProcesarGC_Med").button('option','disabled',true);
            $("#mensajeGC_Med").html("<span class='lbinfo'>GENERANDO CONSUMOS.ESPERE POR FAVOR...</span>");
        }, 
        function(datar){
            ejecutarSuccessDefault(datar,function(msg,data){
                $("#mensajeGC_Med").html(msg);
                exito=true;
                $("#id_valor_avance_GC_Med").html("<strong>CARGANDO DATOS PREVIOS PARA LA GENERACION DE CONSUMOS</strong>");
                $( "#id_avance_GC_Med" ).progressbar({
                    value: 0
                });
                $("#id_avance_GC_Med").show();
                $("#id_valor_avance_GC_Med").show();
                activar_sincronizacion_progreso_GC();
                $("#btnProcesarGC_Med").button('option','disabled',true);
            },function(msg){
                $("#mensajeGC_Med").html(msg);
            },function(msg){
                $("#mensajeGC_Med").html(msg);
            });
        },
        function(a,b,errorThrow){
            $("#mensajeGC_Med").html(errorThrow);
        },
        function(){
            
        },false
        );
}