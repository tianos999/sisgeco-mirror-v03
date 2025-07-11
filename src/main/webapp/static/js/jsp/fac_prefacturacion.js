var llamadas_ajax_OnlyPF=null;
function crearComponentesOnlyPre_Fac(objPeriodo){
    $("#btnPreFacturarOnlyPre_Fac").button();
    estilizaBoton("#btnPreFacturarOnlyPre_Fac", BTN.GENERAR);
    //$("#isPrefacturacion_OnlyPre_Fac").hide();
    $("#btnEliminarOnlyPre_Fac").button();
    estilizaBoton("#btnEliminarOnlyPre_Fac", BTN.ELIMINAR);
    crearPeriodo("#txtMesOnlyPre_Fact","#txtHPeriodoOnlyPre_Fact","#txtAnioOnlyPre_Fact", "#txtHPeriodoOnlyPre_Fact",objPeriodo, null, true); 
    
    crearDialogMensajeConfirmacion("#dialog-generar_prefacturacion_OnlyPre_Fac", null,
        function(){
            $("#dialog-generar_prefacturacion_OnlyPre_Fac").dialog("close");
            preFacturarOnlyPre_Fac();
        },
        null,
        "&#191; EST&Aacute; SEGURO DE PRE-FACTURAR LOS IMPORTES DE ESTE CICLO?");
        
    crearDialogMensajeConfirmacion("#dialog-eliminar_OnlyPre_Fac", null,
        function(){
            $("#dialog-eliminar_OnlyPre_Fac").dialog("close");
            eliminarPrefacturacionOnlyPre_Fac();            
        },
        null,
        "&#191; EST&Aacute; SEGURO DE ELIMINAR LA PRE-FACTURACION DE ESTE CICLO?");
    
}

function asignarComponentesOnlyPre_Fac(){
    $("#btnPreFacturarOnlyPre_Fac").click(function(){
        if($("#isPrefacturacion_OnlyPre_Fac").is(":checked")){
        }else{
            $("#dialog-generar_prefacturacion_OnlyPre_Fac").dialog("open");
        }
    });
    
    $("#btnEliminarOnlyPre_Fac").click(function(){
        var compPaginaJSP = [
        {
            id:"#txtMesOnlyPre_Fact",
            descripcion:"MES"
        },{
            id:"#txtAnioOnlyPre_Fact",
            descripcion:"A&Ntile;O"
        },
        {
            id:"#txtIdProvinciaOnlyPre_Fac",
            descripcion:"PROVINCIA"
        },{
            id:"#txtIdDistritoOnlyPre_Fac",
            descripcion:"DISTRITO"
        },

        {
            id:"#txtIdCicloOnlyPre_Fac",
            descripcion:"CICLO"
        }
        ];
        var mensaje = evaluarCamposVacios(compPaginaJSP);
        if($.trim(mensaje).length!=0) {
            $("#mensajeOnlyPre_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        }
        else{
            $("#dialog-eliminar_OnlyPre_Fac").dialog("open");
        }
        
    });
    
    
    $("#isPrefacturacion_OnlyPre_Fac").click(function(){
        if($("#isPrefacturacion_OnlyPre_Fac").is(":checked")){
            $("#btnEliminarOnlyPre_Fac").button("option","disabled","true");
        }else{
            $("#btnPreFacturarOnlyPre_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>PRE-FACTURAR</span>");
        }
    
    });
}

function preFacturarOnlyPre_Fac(){
    if(!$("#isPrefacturacion_OnlyPre_Fac").is(":checked")){
         
        var data={
            id_provincia:$("#txtIdProvinciaOnlyPre_Fac").val(),
            id_distrito:$("#txtIdDistritoOnlyPre_Fac").val(),
            id_ciclo:$("#txtIdCicloOnlyPre_Fac").val(),
            mes:$("#txtMesOnlyPre_Fact").val(),
            anio:$("#txtAnioOnlyPre_Fact").val()                
        };
        ajaxGeneral("verificarPreFacturacion.htm",data,
            function(){
                $("#mensajeOnlyPre_Fac").html("<span class='lbinfo2'>PROCESANDO...</span>");
                $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",true);
            }, 
            function(datar){
                ejecutarSuccessDefault(datar,
                    function(msg,datat){
                        $("#mensajeOnlyPre_Fac").html(msg);
                        generarPreFacturacionOnlyPre_Fac(data);
                        $("#hdd_anioOnlyPre_Fac").val($("#txtAnioOnlyPre_Fact").val());
                        $("#hdd_mesOnlyPre_Fac").val($("#txtMesOnlyPre_Fact").val());
                        $("#hdd_id_provinciaOnlyPre_Fac").val($("#txtIdProvinciaOnlyPre_Fac").val());
                        $("#hdd_id_distritoOnlyPre_Fac").val($("#txtIdDistritoOnlyPre_Fac").val());
                        $("#hdd_id_cicloOnlyPre_Fac").val($("#txtIdCicloOnlyPre_Fac").val());
                        $("#id_valor_avance_OnlyPre_Fac").html("<strong>CARGANDO DATOS PREVIOS PARA LA GENERACION DE IMPORTES</strong>");
                        $("#id_avance_OnlyPre_Fac").progressbar({
                            value: 0
                        });
                        $("#id_avance_OnlyPre_Fac").show();
                        $("#id_valor_avance_OnlyPre_Fac").show();
                        activar_sincronizacion_progreso_OnlyPF();
                    },
                    function(msg){
                        $("#mensajeOnlyPre_Fac").html(msg);
                    },
                    function(msg){
                        $("#mensajeOnlyPre_Fac").html(msg);
                    });
            },
            function(){},
            function(){},false);
    }
    else{
       
    }
    
}
function generarPreFacturacionOnlyPre_Fac(data){
    ajaxGeneral("generarPreFacturacion.htm", data, 
        function(){
        }, 
        function(datar){
            ejecutarSuccessDefault(datar, function(msg,datat){
                //$("#mensajeOnlyPre_Fac").html(msg);
                },function(msg){
                    $("#mensajeOnlyPre_Fac").html(msg);
                }, function(msg){
                    $("#mensajeOnlyPre_Fac").html(msg);
                });
        },
        function(){},
        function(){
            $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",true);
        },
        true);
}

function eliminarPrefacturacionOnlyPre_Fac(){
    var data={
        id_provincia:$("#txtIdProvinciaOnlyPre_Fac").val(),
        id_distrito:$("#txtIdDistritoOnlyPre_Fac").val(),
        id_ciclo:$("#txtIdCicloOnlyPre_Fac").val(),
        mes:$("#txtMesOnlyPre_Fact").val(),
        anio:$("#txtAnioOnlyPre_Fact").val()
    };
    ajaxGeneral("eliminarPreFacturacion.htm",data,
        function(){
            $("#mensajeOnlyPre_Fac").html("<span class='lbinfo2'>ELIMINANDO IMPORTES...<br/>ESTE PROCESO TOMARA ALGUNOS MINUTOS.ESPERE POR FAVOR...</span>");
            $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",true);
            $("#btnEliminarOnlyPre_Fac").button("option","disabled",true);
        },
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(msg,datat){
                    $("#mensajeOnlyPre_Fac").html(msg);
                    $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",false);
                    $("#btnPreFacturarOnlyPre_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>PRE-FACTURAR</span>");
                    $("#btnEliminarOnlyPre_Fac").button("option","disabled",false);
                    $("#isPrefacturacion_OnlyPre_Fac").attr("checked",false);
                    $("#isPrefacturacion_OnlyPre_Fac").attr("disabled",false);
                },
                function(msg){
                    $("#mensajeOnlyPre_Fac").html(msg);
                },
                function(msg){
                    $("#mensajeOnlyPre_Fac").html(msg);
                });
        },
        function(){
        },
        function(){
            
            
        },true);
}

function inicializar_fac_prefacturacion(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo){
    $("#id_avance_OnlyPre_Fac").hide();
    $("#id_valor_avance_OnlyPre_Fac").hide();
    crearComponentesOnlyPre_Fac(objPeriodo);
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaOnlyPre_Fac",
        descCompProvincia : "#txtDescProvinciaOnlyPre_Fac",
        idCompDistrito : "#txtIdDistritoOnlyPre_Fac",
        descCompDistrito : "#txtDescDistritoOnlyPre_Fac",
        idCompSiguiente : "#txtIdCicloOnlyPre_Fac",
        funcionDistrito : funcionDistritoAutoCompFac_OnlyPreFac
    };    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    $("#btnEliminarOnlyPre_Fac").button("option","disabled",true);
    $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",true);
    $(".ocultarCheckOnlyPre_Fac").hide();
    $("#txtMesOnlyPre_Fact").focus();
}
function funcionDistritoAutoCompFac_OnlyPreFac(idProvincia){    
    return  function(idDistrito){
        var exito= false;
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloOnlyPre_Fac", "#txtDescCicloOnlyPre_Fac", "#txtFechaInicioTLOnlyPre_Fac",
            function(idCiclo){
                ajaxGeneral("buscarEstadoComercialDistrito.htm", {
                    id_provincia:idProvincia,
                    id_distrito:idDistrito,
                    id_ciclo:idCiclo,
                    anio: $("#txtAnioOnlyPre_Fact").val(),
                    mes: $("#txtMesOnlyPre_Fact").val()
                }, function(){
                    desactivar_sincronizacion_progreso_OnlyPF();
                    $( "#id_avance_OnlyPre_Fac" ).progressbar({
                        value: parseInt(0)
                    });
                    $("#id_avance_OnlyPre_Fac").hide();
                    $("#id_valor_avance_OnlyPre_Fac").hide();
                }, function(datar){
                    ejecutarSuccessDefault(datar,
                        function(msg,datat){
                            $("#mensajeOnlyPre_Fac").html(msg);
                            var obj=JSON.parse(datat);
                            $("#txt_id_estado_OnlyPre_Fact").val(obj.estado);
                            if(parseInt(obj.estado)>30&&parseInt(obj.estado)<40){
                                if(obj.estado==31){
                                    exito= true;
                                    $("#btnPreFacturarOnlyPre_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>PRE-FACTURAR</span>");
                                    estilizaBoton("#btnPreFacturarOnlyPre_Fac", BTN.GENERAR);
                                    $("#btnEliminarOnlyPre_Fac").button("option","disabled",true);
                                    $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",false);
                                    $("#isPrefacturacion_OnlyPre_Fac").attr("checked",false);
                                    $("#isPrefacturacion_OnlyPre_Fac").attr("disabled",false);
                                    $("#isPrefacturacion_OnlyPre_Fac").focus();                                    
                                    $("#hdd_anioOnlyPre_Fac").val($("#txtAnioOnlyPre_Fact").val());
                                    $("#hdd_mesOnlyPre_Fac").val($("#txtMesOnlyPre_Fact").val());
                                    $("#hdd_id_provinciaOnlyPre_Fac").val($("#txtIdProvinciaOnlyPre_Fac").val());
                                    $("#hdd_id_distritoOnlyPre_Fac").val($("#txtIdDistritoOnlyPre_Fac").val());
                                    $("#hdd_id_cicloOnlyPre_Fac").val($("#txtIdCicloOnlyPre_Fac").val());
                                }else{
                                    if(obj.estado==32){
                                    
                                        $("#hdd_anioOnlyPre_Fac").val($("#txtAnioOnlyPre_Fact").val());
                                        $("#hdd_mesOnlyPre_Fac").val($("#txtMesOnlyPre_Fact").val());
                                        $("#hdd_id_provinciaOnlyPre_Fac").val($("#txtIdProvinciaOnlyPre_Fac").val());
                                        $("#hdd_id_distritoOnlyPre_Fac").val($("#txtIdDistritoOnlyPre_Fac").val());
                                        $("#hdd_id_cicloOnlyPre_Fac").val($("#txtIdCicloOnlyPre_Fac").val());
                                        $("#id_valor_avance_OnlyPre_Fac").html("<strong>"+obj.porcentaje+" % DEL PROCESO COMPLETADO</strong>");
                                        $( "#id_avance_OnlyPre_Fac" ).progressbar({
                                            value: parseInt(obj.porcentaje)
                                        });
                                        $("#id_avance_OnlyPre_Fac").show();
                                        $("#id_valor_avance_OnlyPre_Fac").show();
                                        $("#btnEliminarOnlyPre_Fac").button("option","disabled",true);
                                        $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",true);
                                        activar_sincronizacion_progreso_OnlyPF();
                                    }else{
                                        if(obj.estado==34){
                                            
                                            $("#btnEliminarOnlyPre_Fac").button("option","disabled",true);
                                            $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",true);
                                        }else{
                                            $("#hdd_anioOnlyPre_Fac").val($("#txtAnioOnlyPre_Fact").val());
                                            $("#hdd_mesOnlyPre_Fac").val($("#txtMesOnlyPre_Fact").val());
                                            $("#hdd_id_provinciaOnlyPre_Fac").val($("#txtIdProvinciaOnlyPre_Fac").val());
                                            $("#hdd_id_distritoOnlyPre_Fac").val($("#txtIdDistritoOnlyPre_Fac").val());
                                            $("#hdd_id_cicloOnlyPre_Fac").val($("#txtIdCicloOnlyPre_Fac").val());
                                    
                                            $("#isPrefacturacion_OnlyPre_Fac").attr("checked",true);
                                            $("#isPrefacturacion_OnlyPre_Fac").attr("disabled",true);
                                            $("#btnEliminarOnlyPre_Fac").button("option","disabled",false);
                                        }
                                    }
                                }
                            }else{
                                if(parseInt(obj.estado)>40&&parseInt(obj.estado)<50){
                                    if(obj.estado==41){
                                        exito= true;
                                        $("#hdd_anioOnlyPre_Fac").val($("#txtAnioOnlyPre_Fact").val());
                                        $("#hdd_mesOnlyPre_Fac").val($("#txtMesOnlyPre_Fact").val());
                                        $("#hdd_id_provinciaOnlyPre_Fac").val($("#txtIdProvinciaOnlyPre_Fac").val());
                                        $("#hdd_id_distritoOnlyPre_Fac").val($("#txtIdDistritoOnlyPre_Fac").val());
                                        $("#hdd_id_cicloOnlyPre_Fac").val($("#txtIdCicloOnlyPre_Fac").val());
                                    
                                        $("#isPrefacturacion_OnlyPre_Fac").attr("checked",true);
                                        $("#isPrefacturacion_OnlyPre_Fac").attr("disabled",true);
                                        $("#btnEliminarOnlyPre_Fac").button("option","disabled",false);
                                        $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",true);
                                    }
                                }
                            }
                        },
                        function(msg){
                            $("#mensajeOnlyPre_Fac").html(msg);      
                            $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",true);
                            $("#btnEliminarOnlyPre_Fac").button("option","disabled",true);
                        },
                        function(msg){
                            $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",true);
                            $("#btnEliminarOnlyPre_Fac").button("option","disabled",true);
                        });
                }, function(){}, function(){                    
                    
                }, false);
            });
    };
}

function activar_sincronizacion_progreso_OnlyPF(){
    
    llamadas_ajax_OnlyPF= setInterval(function(){
        actualizar_barra_progreso_OnlyPF();
    }, 1000);
}
function desactivar_sincronizacion_progreso_OnlyPF(){
    clearInterval(llamadas_ajax_OnlyPF);
}
function actualizar_barra_progreso_OnlyPF(){
    if($("#hdd_id_provinciaOnlyPre_Fac").val()==null||$("#hdd_id_provinciaOnlyPre_Fac").val()==''||$("#hdd_id_provinciaOnlyPre_Fac").val()==undefined){
        clearInterval(llamadas_ajax_OnlyPF);
    }else{
        var data={
            id_provincia:$("#hdd_id_provinciaOnlyPre_Fac").val(),
            id_distrito:$("#hdd_id_distritoOnlyPre_Fac").val(),
            id_ciclo:$("#hdd_id_cicloOnlyPre_Fac").val(),
            mes:$("#hdd_mesOnlyPre_Fac").val(),
            anio:$("#hdd_anioOnlyPre_Fac").val()
        };
        ajaxGeneral("consultar_progreso_estado_distrito.htm", data, 
            function(){},
            function(datar){
                ejecutarSuccessDefault(datar, function(msg,data){
                    if(parseInt(data)>=0){
                        $( "#id_avance_OnlyPre_Fac" ).progressbar({
                            value: parseInt(data)
                        });
                        $("#id_valor_avance_OnlyPre_Fac").html("<strong>"+data+" % DEL PROCESO COMPLETADO</strong>");
                    }else{
                        
                        $( "#id_avance_OnlyPre_Fac" ).hide();
                        $("#mensajeOnlyPre_Fac").html("<span class='lbFracaso'>HA OCURRIDO UN ERROR EN LA PROCESO, REVISE SUS NOTIFICACIONES</span>");
                        $("#id_valor_avance_OnlyPre_Fac").html("");
                    }
                    
                    if(parseInt(data)==100){
                        var id_estado=parseInt($("#txt_id_estado_OnlyPre_Fact").val());
                        if(id_estado>30&&id_estado<40){
                            $( "#id_avance_OnlyPre_Fac" ).hide();
                            $("#mensajeOnlyPre_Fac").html("<span class='lbinfo2'>LA PRE-FACTURACION HA TERMINADO SATISFACTORIAMENTE</span>");
                            $("#id_valor_avance_OnlyPre_Fac").html("<strong>PROCESO COMPLETADO AL 100%</strong>");
                            desactivar_sincronizacion_progreso_OnlyPF();
                            $("#btnEliminarOnlyPre_Fac").button("option","disabled",false);
                            $("#btnPreFacturarOnlyPre_Fac").button("option","disabled",true);
                            $("#txt_id_estado_OnlyPre_Fact").val('41');
                            $("#isPrefacturacion_OnlyPre_Fac").attr("checked",true);
                            $("#isPrefacturacion_OnlyPre_Fac").attr("disabled",true);
                        }
                    }
                },function(msg){
                    $("#mensajeOnlyPre_Fac").html(msg);
                },function(msg){
                    $("#mensajeOnlyPre_Fac").html(msg);
                });
            },
            function(a,b,errorThrow){
                $("#mensajeOnlyPre_Fac").html(errorThrow);
            }, 
            function(){
                
            }, false
            );
    }
}