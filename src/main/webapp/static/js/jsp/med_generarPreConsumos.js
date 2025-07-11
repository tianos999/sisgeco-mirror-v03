var llamadas_ajax_GPRECONSU=null;

function crearComponentesGPRECONSU_Med(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo,isAbiertoPeriodoActual){
    $("#btnProcesarGPRECONSU_Med").button();
    $("#btn_GenerarReporteGPRECONSU_Med").button();
    estilizaBoton("#btnProcesarGPRECONSU_Med", BTN.GENERAR);
    estilizaBoton("#btn_GenerarReporteGPRECONSU_Med",BTN.IMPRIMIR);
    
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGPRECONSU_Med",null,function(){
        $("#dialog-ConfirmaGPRECONSU_Med").dialog('close');
        generarConsumos_GPRECONSU_Med();
    }, null, "&#191; ESTA SEGURO DE GENERAR LOS PRECONSUMOS ?",350,150);
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaGPRECONSU_Med",
        descCompProvincia : "#txtDescProvinciaGPRECONSU_Med",
        idCompDistrito : "#txtIdDistritoGPRECONSU_Med",
        descCompDistrito : "#txtDescDistritoGPRECONSU_Med",            
        idCompSiguiente : "#txtIdCicloGPRECONSU_Med",
        funcionDistrito : funcionDistritosAutoCompMed_GPRECONSU
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    var idSiguientePeriodo = usuarioProvincia==0?"#txtIdProvinciaGPRECONSU_Med":usuarioDistrito==0?"#txtIdDistritoGPRECONSU_Med":"#txtIdCicloGPRECONSU_Med";
    if(isAbiertoPeriodoActual){
        crearPeriodo("#txtMesGPRECONSU_Med", "#txtHPeriodoGPRECONSU_Med", "#txtAnioGPRECONSU_Med", "#txtHPeriodoGPRECONSU_Med", objPeriodo, idSiguientePeriodo);    
    }else{
        $("#btnProcesarGPRECONSU_Med").button('option','disabled',true);
        $("#btn_GenerarReporteGPRECONSU_Med").button('option','disabled',true);
        setMensaje("#mensajeGPRECONSU_Med", "NO SE HA ENCONTRADO UN PERIODO ABIERTO",3);
        
    }
    
}

function asignarEventosGPRECONSU_Med(){
    saltoSiguiente("#txtIdDistritoGPRECONSU_Med","#txtIdCicloGPRECONSU_Med","");
    $("#btnProcesarGPRECONSU_Med").click(function(){
        var compGenerConsu_GPRECONSU_Med = [{
            id:"#txtIdProvinciaGPRECONSU_Med" , 
            descripcion : "ID_PROVINCIA"
        },
        {
            id:"#txtIdDistritoGPRECONSU_Med" , 
            descripcion : "ID_DISTRITO"
        },{
            id:"#txtIdCicloGPRECONSU_Med" , 
            descripcion : "ID_CICLO"
        },{
            id:"#txtMesGPRECONSU_Med" , 
            descripcion : "MES"
        },{
            id:"#txtAnioGPRECONSU_Med" , 
            descripcion : "A&Ntilde;O"
        }];
        var mensaje = evaluarCamposVacios(compGenerConsu_GPRECONSU_Med);
        if($.trim(mensaje).length!=0){
            $("#mensajeGPRECONSU_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdProvinciaGPRECONSU_Med").focus();
        }
        else {
            var data={
                id_provincia:$("#txtIdProvinciaGPRECONSU_Med").val(),
                id_distrito:$("#txtIdDistritoGPRECONSU_Med").val(),
                id_ciclo:$("#txtIdCicloGPRECONSU_Med").val(),
                mes:$("#txtMesGPRECONSU_Med").val(),
                anio:$("#txtAnioGPRECONSU_Med").val()
            };
            ajaxGeneral("verificarPreconsumosGenerados.htm", data, 
                function(){
                    $("#btnProcesarGPRECONSU_Med").button('option','disabled',true);
                    $("#btn_GenerarReporteGPRECONSU_Med").button('option','disabled',true);
                },
                function(datar){
                    ejecutarSuccessDefault(datar, function(msg,data){
                        $("#hdd_anio_GPRECONSU_Med").val($("#txtAnioGPRECONSU_Med").val());
                        $("#hdd_mes_GPRECONSU_Med").val($("#txtMesGPRECONSU_Med").val());
                        $("#hdd_id_provincia_GPRECONSU_Med").val($("#txtIdProvinciaGPRECONSU_Med").val());
                        $("#hdd_id_distrito_GPRECONSU_Med").val($("#txtIdDistritoGPRECONSU_Med").val());
                        $("#hdd_id_ciclo_GPRECONSU_Med").val($("#txtIdCicloGPRECONSU_Med").val());
                        
                        var obj=JSON.parse(data);
                        if(parseInt(obj.id_estado)==1){
                            $("#dialog-ConfirmaGPRECONSU_Med").dialog("open");
                        }
                        if(parseInt(obj.id_estado)==2){
                            $("#btnProcesarGPRECONSU_Med").button('option','disabled',true);
                            $("#btn_GenerarReporteGPRECONSU_Med").button('option','disabled',true);
                            $("#mensajeGPRECONSU_Med").html(msg);
                            $("#id_valor_avance_GPRECONSU_Med").html("<strong>"+obj.porc_avance+" % DEL PROCESO COMPLETADO</strong>");
                            $( "#id_avance_GPRECONSU_Med" ).progressbar({
                                value: obj.porc_avance
                            });
                            $("#id_avance_GPRECONSU_Med").show();
                            $("#id_valor_avance_GPRECONSU_Med").show();
                            activar_sincronizacion_progreso_GPRECONSU();
                        }
                        if(parseInt(obj.id_estado)==3){
                            $("#btnProcesarGPRECONSU_Med").button('option','disabled',true);
                            $("#btn_GenerarReporteGPRECONSU_Med").button('option','disabled',false);
                        }
                    },function(msg){
                        $("#id_avance_GPRECONSU_Med").hide();
                        $("#id_valor_avance_GPRECONSU_Med").hide();
                        $("#mensajeGPRECONSU_Med").html(msg);                        
                    },function(msg){
                        $("#mensajeGPRECONSU_Med").html(msg);
                    });
                },
                function(a,b,errorThrow){
                    $("#mensajeGPRECONSU_Med").html(errorThrow);
                }, 
                function(){
                    $("#btnProcesarGPRECONSU_Med").button('option','disabled',false);
                    $("#btnProcesarGPRECONSU_Med").blur();
                }, true
                );
        }
    });
    $("#btn_GenerarReporteGPRECONSU_Med").click(function(){
        $("#mensajeGPRECONSU_Med").text("");
        $.download('GenerarReporte_PreConsumosGeneradosUsuariosConMedicion.htm','filename=reporte&format=pdf&idProvincia='+$("#hdd_id_provincia_GPRECONSU_Med").val()+'&idDistrito='+$("#hdd_id_distrito_GPRECONSU_Med").val()+'&anio='+$("#hdd_anio_GPRECONSU_Med").val()+'&mes='+$("#hdd_mes_GPRECONSU_Med").val()+'&idCiclo='+$("#txtIdCicloGPRECONSU_Med").val(),'btn_GenerarReporteGPRECONSU_Med','mensajeGPRECONSU_Med',"GENERANDO REPORTE...","REPORTE GENERADO SATISFACTORIAMENTE");
    });
}

function activar_sincronizacion_progreso_GPRECONSU(){
    llamadas_ajax_GPRECONSU= setInterval(function(){
        actualizar_barra_progreso_GPRECONSU();
    }, 3000);
}
function desactivar_sincronizacion_progreso_GPRECONSU(){
    clearInterval(llamadas_ajax_GPRECONSU);
}
function actualizar_barra_progreso_GPRECONSU(){
    if($("#hdd_id_provincia_GPRECONSU_Med").val()==null||$("#hdd_id_provincia_GPRECONSU_Med").val()==''||$("#hdd_id_provincia_GPRECONSU_Med").val()==undefined){
        clearInterval(llamadas_ajax_GPRECONSU);
    }else{
        var data={
            id_provincia:$("#hdd_id_provincia_GPRECONSU_Med").val(),
            id_distrito:$("#hdd_id_distrito_GPRECONSU_Med").val(),
            id_ciclo:$("#hdd_id_ciclo_GPRECONSU_Med").val(),
            mes:$("#hdd_mes_GPRECONSU_Med").val(),
            anio:$("#hdd_anio_GPRECONSU_Med").val()
        };
        ajaxGeneral("consultar_progreso_estado_distrito.htm", data, 
            function(){},
            function(datar){
                ejecutarSuccessDefault(datar, function(msg,data){
                    if(parseInt(data)>=0){
                        $( "#id_avance_GPRECONSU_Med" ).progressbar({
                            value: parseInt(data)
                        });
                        $("#id_valor_avance_GPRECONSU_Med").html("<strong>"+data+" % DEL PROCESO COMPLETADO</strong>");
                        if(parseInt(data)==100){
                        
                            $( "#id_avance_GPRECONSU_Med" ).hide();
                            $("#mensajeGPRECONSU_Med").html("<span class='lbinfo2'>PROCESO DE GENERACION DE CONSUMOS TERMINADO SATISFACTORIAMENTE</span>");
                            $("#id_valor_avance_GPRECONSU_Med").html("<strong>PROCESO COMPLETADO AL 100%</strong>");
                            $("#btn_GenerarReporteGPRECONSU_Med").button('option','disabled',false);
                            desactivar_sincronizacion_progreso_GPRECONSU();
                        }
                    } else{
                        $( "#id_avance_GPRECONSU_Med" ).hide();
                        $("#mensajeGPRECONSU_Med").html("<span class='lbFracaso'>HA OCURRIDO UN ERROR EN LA PROCESO, REVISE SUS NOTIFICACIONES</span>");
                        $("#id_valor_avance_GPRECONSU_Med").html("");
                        
                    }
                    
                },function(msg){
                    $("#mensajeGPRECONSU_Med").html(msg);
                },function(msg){
                    $("#mensajeGPRECONSU_Med").html(msg);
                });
            },
            function(a,b,errorThrow){
                $("#mensajeGPRECONSU_Med").html(errorThrow);
            }, 
            function(){
                
            }, false
            );
    }
}


function inicializar_med_generarPreConsumos(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo,isAbiertoPeriodoActual){
    $("#id_avance_GPRECONSU_Med").hide();
    $("#id_valor_avance_GPRECONSU_Med").hide();
    crearComponentesGPRECONSU_Med(listaProvincias, usuarioProvincia, usuarioDistrito, objPeriodo,isAbiertoPeriodoActual);
    asignarEventosGPRECONSU_Med();
    $("#btn_GenerarReporteGPRECONSU_Med").button('option','disabled',true);
    $("#txtMesGPRECONSU_Med").focus();
}
function funcionDistritosAutoCompMed_GPRECONSU(idProvincia){
    return function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloGPRECONSU_Med", "#txtDescCicloGPRECONSU_Med", "#btnProcesarGPRECONSU_Med");
    };
}
function generarConsumos_GPRECONSU_Med(){
    
    var data={
        id_provincia:$("#txtIdProvinciaGPRECONSU_Med").val(),
        id_distrito:$("#txtIdDistritoGPRECONSU_Med").val(),
        id_ciclo:$("#txtIdCicloGPRECONSU_Med").val(),
        mes:$("#txtMesGPRECONSU_Med").val(),
        anio:$("#txtAnioGPRECONSU_Med").val()
    };
    var exito=false;
    ajaxGeneral("generacionPreConsumosUsuariosConMedicion.htm", data, 
        function(){
            $("#btnProcesarGPRECONSU_Med").button('option','disabled',true);
            $("#btn_GenerarReporteGPRECONSU_Med").button('option','disabled',true);
            $("#mensajeGPRECONSU_Med").html("<span class='lbinfo'>GENERANDO CONSUMOS.ESPERE POR FAVOR...</span>");
        }, 
        function(datar){
            ejecutarSuccessDefault(datar,function(msg,data){
                $("#mensajeGPRECONSU_Med").html(msg);
                exito=true;
                $("#id_valor_avance_GPRECONSU_Med").html("<strong>CARGANDO DATOS PREVIOS PARA LA GENERACION DE CONSUMOS</strong>");
                $( "#id_avance_GPRECONSU_Med" ).progressbar({
                    value: 0
                });
                $("#id_avance_GPRECONSU_Med").show();
                $("#id_valor_avance_GPRECONSU_Med").show();
                activar_sincronizacion_progreso_GPRECONSU();
                $("#btnProcesarGPRECONSU_Med").button('option','disabled',true);
                $("#btn_GenerarReporteGPRECONSU_Med").button('option','disabled',true);
            },function(msg){
                $("#mensajeGPRECONSU_Med").html(msg);
            },function(msg){
                $("#mensajeGPRECONSU_Med").html(msg);
            });
        },
        function(a,b,errorThrow){
            $("#mensajeGPRECONSU_Med").html(errorThrow);
        },
        function(){
            
        },false
        );
}