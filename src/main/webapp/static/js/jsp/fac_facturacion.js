var llamadas_ajax_PF=null;
function crearComponentesPre_Fac(objPeriodo){
    $("#btnPreFacturarPre_Fac").button();
    estilizaBoton("#btnPreFacturarPre_Fac", BTN.GENERAR);
    //$("#isPrefacturacion_Pre_Fac").hide();
    $("#btnEliminarPre_Fac").button();
    $("#btnReporteAsientosGeneradosPre_Fac").button();
    estilizaBoton("#btnEliminarPre_Fac", BTN.ELIMINAR);
    estilizaBoton("#btnReporteAsientosGeneradosPre_Fac", BTN.IMPRIMIR);
    crearPeriodo("#txtMesPre_Fact","#txtHPeriodoPre_Fact","#txtAnioPre_Fact", "#txtHPeriodoPre_Fact",objPeriodo, null, true); 
    
    crearDialogMensajeConfirmacion("#dialog-generar_prefacturacion_Pre_Fac", null,
        function(){
            $("#dialog-generar_prefacturacion_Pre_Fac").dialog("close");
            preFacturarPre_Fac();
        },
        null,
        "&#191; EST&Aacute; SEGURO DE PRE-FACTURAR LOS IMPORTES DE ESTE CICLO?");
        
    crearDialogMensajeConfirmacion("#dialog-eliminar_Pre_Fac", null,
        function(){
            $("#dialog-eliminar_Pre_Fac").dialog("close");
            eliminarPrefacturacionPre_Fac();            
        },
        null,
        "&#191; EST&Aacute; SEGURO DE ELIMINAR LA PRE-FACTURACION DE ESTE CICLO?");
        
    crearDialogMensajeConfirmacion("#dialog-facturar_Pre_Fac", null,
        function(){
            $("#dialog-facturar_Pre_Fac").dialog("close");
            FacturarPre_Fac();
        },
        null,
        "&#191; EST&Aacute; SEGURO DE FACTURAR DE ESTE CICLO?"); 
}

function asignarComponentesPre_Fac(){
    $("#btnPreFacturarPre_Fac").click(function(){
        if($("#isPrefacturacion_Pre_Fac").is(":checked")){
            $("#dialog-facturar_Pre_Fac").dialog("open");
        }else{
            $("#dialog-generar_prefacturacion_Pre_Fac").dialog("open");
        }
    });
    $("#btnReporteAsientosGeneradosPre_Fac").click(function(){
        $.download('GenerarReporte_AsientoContablesFacturacion.htm','filename=reporte&format=pdf&idProvincia='+$("#txtIdProvinciaPre_Fac").val()+'&idDistrito='+$("#txtIdDistritoPre_Fac").val()+'&anio='+$("#txtAnioPre_Fact").val()+'&mes='+$("#txtMesPre_Fact").val()+'&idCiclo='+$("#txtIdCicloPre_Fac").val(),'btnReporteAsientosGeneradosPre_Fac','mensajePre_Fac');
    });
    $("#btnEliminarPre_Fac").click(function(){
        var compPaginaJSP = [
        {
            id:"#txtMesPre_Fact",
            descripcion:"MES"
        },{
            id:"#txtAnioPre_Fact",
            descripcion:"A&Ntile;O"
        },
        {
            id:"#txtIdProvinciaPre_Fac",
            descripcion:"PROVINCIA"
        },{
            id:"#txtIdDistritoPre_Fac",
            descripcion:"DISTRITO"
        },

        {
            id:"#txtIdCicloPre_Fac",
            descripcion:"CICLO"
        }
        ];
        var mensaje = evaluarCamposVacios(compPaginaJSP);
        if($.trim(mensaje).length!=0) {
            $("#mensajePre_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        }
        else{
            $("#dialog-eliminar_Pre_Fac").dialog("open");
        }
        
    });
    
    
    $("#isPrefacturacion_Pre_Fac").click(function(){
        if($("#isPrefacturacion_Pre_Fac").is(":checked")){
            $("#btnEliminarPre_Fac").button("option","disabled","true");
            $("#btnPreFacturarPre_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>FACTURAR</span>");
        }else{
            $("#btnPreFacturarPre_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>PRE-FACTURAR</span>");
        }
    
    });
}

function preFacturarPre_Fac(){
    if(!$("#isPrefacturacion_Pre_Fac").is(":checked")){
         
        var data={
            id_provincia:$("#txtIdProvinciaPre_Fac").val(),
            id_distrito:$("#txtIdDistritoPre_Fac").val(),
            id_ciclo:$("#txtIdCicloPre_Fac").val(),
            mes:$("#txtMesPre_Fact").val(),
            anio:$("#txtAnioPre_Fact").val()                
        };
        ajaxGeneral("verificarPreFacturacion.htm",data,
            function(){
                $("#mensajePre_Fac").html("<span class='lbinfo2'>PROCESANDO...</span>");
                $("#btnPreFacturarPre_Fac").button("option","disabled",true);
            }, 
            function(datar){
                ejecutarSuccessDefault(datar,
                    function(msg,datat){
                        $("#mensajePre_Fac").html(msg);
                        generarPreFacturacion(data);
                        $("#hdd_anioPre_Fac").val($("#txtAnioPre_Fact").val());
                        $("#hdd_mesPre_Fac").val($("#txtMesPre_Fact").val());
                        $("#hdd_id_provinciaPre_Fac").val($("#txtIdProvinciaPre_Fac").val());
                        $("#hdd_id_distritoPre_Fac").val($("#txtIdDistritoPre_Fac").val());
                        $("#hdd_id_cicloPre_Fac").val($("#txtIdCicloPre_Fac").val());
                        $("#id_valor_avance_Pre_Fac").html("<strong>CARGANDO DATOS PREVIOS PARA LA GENERACION DE IMPORTES</strong>");
                        $("#id_avance_Pre_Fac").progressbar({
                            value: 0
                        });
                        $("#id_avance_Pre_Fac").show();
                        $("#id_valor_avance_Pre_Fac").show();
                        activar_sincronizacion_progreso_PF();
                    },
                    function(msg){
                        $("#mensajePre_Fac").html(msg);
                    },
                    function(msg){
                        $("#mensajePre_Fac").html(msg);
                    });
            },
            function(){},
            function(){},false);
    }
    else{
       
}
    
}

function FacturarPre_Fac(){
     
    if($("#isPrefacturacion_Pre_Fac").is(":checked")){
         
        var data={
            id_provincia:$("#hdd_id_provinciaPre_Fac").val(),
            id_distrito:$("#hdd_id_distritoPre_Fac").val(),
            id_ciclo:$("#hdd_id_cicloPre_Fac").val(),
            mes:$("#hdd_mesPre_Fac").val(),
            anio:$("#hdd_anioPre_Fac").val()                
        };
        ajaxGeneral("verificarFacturacion.htm",data,
            function(){
                $("#mensajePre_Fac").html("<span class='lbinfo2'>PROCESANDO...</span>");
                $("#btnPreFacturarPre_Fac").button("option","disabled",true);
                $("#btnEliminarPre_Fac").button("option","disabled",true);
                $("#idListaConceptosSinAsientoPre_Fac").html("");
            }, 
            function(datar){
                ejecutarSuccessDefault(datar,
                    function(msg,datat){
                        $("#mensajePre_Fac").html(msg);
                        generarFacturacion(data);
                        $("#hdd_anioPre_Fac").val($("#txtAnioPre_Fact").val());
                        $("#hdd_mesPre_Fac").val($("#txtMesPre_Fact").val());
                        $("#hdd_id_provinciaPre_Fac").val($("#txtIdProvinciaPre_Fac").val());
                        $("#hdd_id_distritoPre_Fac").val($("#txtIdDistritoPre_Fac").val());
                        $("#hdd_id_cicloPre_Fac").val($("#txtIdCicloPre_Fac").val());
                        $("#id_valor_avance_Pre_Fac").html("<strong>CARGANDO DATOS PREVIOS PARA LA GENERACION DE IMPORTES</strong>");
                        $("#id_avance_Pre_Fac").progressbar({
                            value: 0
                        });
                        $("#id_avance_Pre_Fac").show();
                        $("#id_valor_avance_Pre_Fac").show();
                        activar_sincronizacion_progreso_PF();
                    },
                    function(msg,datat){
                        $("#mensajePre_Fac").html(msg);                        
                        if(datat!=""){
                            var listaConceptosSinAsiento = JSON.parse(datat);
                            llenaTablaConceptosSinAsientoPreFac(listaConceptosSinAsiento);
                        }
                        
                    },
                    function(msg){
                        $("#mensajePre_Fac").html(msg);
                    });
            },
            function(){},
            function(){},false);
    }else{
       
}
    
}

function generarPreFacturacion(data){
    ajaxGeneral("generarPreFacturacion.htm", data, 
        function(){
        }, 
        function(datar){
            ejecutarSuccessDefault(datar, function(msg,datat){
                //$("#mensajePre_Fac").html(msg);
                },function(msg){
                    $("#mensajePre_Fac").html(msg);
                }, function(msg){
                    $("#mensajePre_Fac").html(msg);
                });
        },
        function(){},
        function(){
            $("#btnPreFacturarPre_Fac").button("option","disabled",true);
        },
        true);
}

function generarFacturacion(data){
    ajaxGeneral("generarFacturacion.htm", data, 
        function(){
            $("#btnPreFacturarPre_Fac").button("option","disabled",true);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar, function(msg,datat){
                //$("#mensajePre_Fac").html(msg);                
                },function(msg){
                    $("#mensajePre_Fac").html(msg);
                }, function(msg){
                    $("#mensajePre_Fac").html(msg);
                });
        },
        function(){},
        function(){
            $("#btnPreFacturarPre_Fac").button("option","disabled",true);
        },
        true);
}

function eliminarPrefacturacionPre_Fac(){
    var data={
        id_provincia:$("#txtIdProvinciaPre_Fac").val(),
        id_distrito:$("#txtIdDistritoPre_Fac").val(),
        id_ciclo:$("#txtIdCicloPre_Fac").val(),
        mes:$("#txtMesPre_Fact").val(),
        anio:$("#txtAnioPre_Fact").val()
    };
    ajaxGeneral("eliminarPreFacturacion.htm",data,
        function(){
            $("#mensajePre_Fac").html("<span class='lbinfo2'>ELIMINANDO IMPORTES...<br/>ESTE PROCESO TOMARA ALGUNOS MINUTOS.ESPERE POR FAVOR...</span>");
            $("#btnPreFacturarPre_Fac").button("option","disabled",true);
            $("#btnEliminarPre_Fac").button("option","disabled",true);
        },
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(msg,datat){
                    $("#mensajePre_Fac").html(msg);
                    $("#btnPreFacturarPre_Fac").button("option","disabled",false);
                    $("#btnPreFacturarPre_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>PRE-FACTURAR</span>");
                    $("#btnEliminarPre_Fac").button("option","disabled",false);
                    $("#isPrefacturacion_Pre_Fac").attr("checked",false);
                    $("#isPrefacturacion_Pre_Fac").attr("disabled",false);
                },
                function(msg){
                    $("#mensajePre_Fac").html(msg);
                },
                function(msg){
                    $("#mensajePre_Fac").html(msg);
                });
        },
        function(){
        },
        function(){
            
            
        },true);
}

function inicializar_fac_facturacion(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo){
    $("#id_avance_Pre_Fac").hide();
    $("#id_valor_avance_Pre_Fac").hide();
    crearComponentesPre_Fac(objPeriodo);
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaPre_Fac",
        descCompProvincia : "#txtDescProvinciaPre_Fac",
        idCompDistrito : "#txtIdDistritoPre_Fac",
        descCompDistrito : "#txtDescDistritoPre_Fac",
        idCompSiguiente : "#txtIdCicloPre_Fac",
        funcionDistrito : funcionDistritoAutoCompFac_PreFac
    };    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    $("#btnEliminarPre_Fac").button("option","disabled",true);
    $("#btnReporteAsientosGeneradosPre_Fac").button("option","disabled",true);
    $("#btnPreFacturarPre_Fac").button("option","disabled",true);
    $("#txtMesPre_Fact").focus();
}
function funcionDistritoAutoCompFac_PreFac(idProvincia){
    return  function(idDistrito){
        var exito= false;
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloPre_Fac", "#txtDescCicloPre_Fac", "#txtFechaInicioTLPre_Fac",
            function(idCiclo){
                ajaxGeneral("buscarEstadoComercialDistrito.htm", {
                    id_provincia:idProvincia,
                    id_distrito:idDistrito,
                    id_ciclo:idCiclo,
                    anio: $("#txtAnioPre_Fact").val(),
                    mes: $("#txtMesPre_Fact").val()
                }, function(){
                    desactivar_sincronizacion_progreso_PF();
                    $( "#id_avance_Pre_Fac" ).progressbar({
                        value: parseInt(0)
                    });
                    $("#id_avance_Pre_Fac").hide();
                    $("#id_valor_avance_Pre_Fac").hide();
                }, function(datar){
                    ejecutarSuccessDefault(datar,
                        function(msg,datat){
                            $("#mensajePre_Fac").html(msg);
                            var obj=JSON.parse(datat);
                            $("#txt_id_estado_Pre_Fact").val(obj.estado);
                            if(parseInt(obj.estado)>30&&parseInt(obj.estado)<40){
                                if(obj.estado==31){
                                    exito= true;
                                    $("#btnPreFacturarPre_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>PRE-FACTURAR</span>");
                                    estilizaBoton("#btnPreFacturarPre_Fac", BTN.GENERAR);
                                    $("#btnEliminarPre_Fac").button("option","disabled",true);
                                    $("#btnReporteAsientosGeneradosPre_Fac").button("option","disabled",true);
                                    $("#btnPreFacturarPre_Fac").button("option","disabled",false);
                                    $("#isPrefacturacion_Pre_Fac").attr("checked",false);
                                    $("#isPrefacturacion_Pre_Fac").attr("disabled",false);
                                    $("#isPrefacturacion_Pre_Fac").focus();                                    
                                    $("#hdd_anioPre_Fac").val($("#txtAnioPre_Fact").val());
                                    $("#hdd_mesPre_Fac").val($("#txtMesPre_Fact").val());
                                    $("#hdd_id_provinciaPre_Fac").val($("#txtIdProvinciaPre_Fac").val());
                                    $("#hdd_id_distritoPre_Fac").val($("#txtIdDistritoPre_Fac").val());
                                    $("#hdd_id_cicloPre_Fac").val($("#txtIdCicloPre_Fac").val());
                                }else{
                                    if(obj.estado==32){
                                    
                                        $("#hdd_anioPre_Fac").val($("#txtAnioPre_Fact").val());
                                        $("#hdd_mesPre_Fac").val($("#txtMesPre_Fact").val());
                                        $("#hdd_id_provinciaPre_Fac").val($("#txtIdProvinciaPre_Fac").val());
                                        $("#hdd_id_distritoPre_Fac").val($("#txtIdDistritoPre_Fac").val());
                                        $("#hdd_id_cicloPre_Fac").val($("#txtIdCicloPre_Fac").val());
                                        $("#id_valor_avance_Pre_Fac").html("<strong>"+obj.porcentaje+" % DEL PROCESO COMPLETADO</strong>");
                                        $( "#id_avance_Pre_Fac" ).progressbar({
                                            value: parseInt(obj.porcentaje)
                                        });
                                        $("#id_avance_Pre_Fac").show();
                                        $("#id_valor_avance_Pre_Fac").show();
                                        $("#btnEliminarPre_Fac").button("option","disabled",true);
                                        $("#btnReporteAsientosGeneradosPre_Fac").button("option","disabled",true);
                                        $("#btnPreFacturarPre_Fac").button("option","disabled",true);
                                        activar_sincronizacion_progreso_PF();
                                    }else{
                                        if(obj.estado==34){
                                            
                                            $("#btnEliminarPre_Fac").button("option","disabled",true);
                                            $("#btnReporteAsientosGeneradosPre_Fac").button("option","disabled",true);
                                            $("#btnPreFacturarPre_Fac").button("option","disabled",true);
                                        }else{
                                            $("#hdd_anioPre_Fac").val($("#txtAnioPre_Fact").val());
                                            $("#hdd_mesPre_Fac").val($("#txtMesPre_Fact").val());
                                            $("#hdd_id_provinciaPre_Fac").val($("#txtIdProvinciaPre_Fac").val());
                                            $("#hdd_id_distritoPre_Fac").val($("#txtIdDistritoPre_Fac").val());
                                            $("#hdd_id_cicloPre_Fac").val($("#txtIdCicloPre_Fac").val());
                                    
                                            $("#isPrefacturacion_Pre_Fac").attr("checked",true);
                                            $("#isPrefacturacion_Pre_Fac").attr("disabled",true);
                                            $("#btnEliminarPre_Fac").button("option","disabled",false);
                                            $("#btnPreFacturarPre_Fac").button("option","disabled",false);
                                        
                                            $("#btnPreFacturarPre_Fac").focus();
                                            $("#btnPreFacturarPre_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>FACTURAR</span>");
                                        
                                        }
                                    }
                                }
                            }else{
                                if(parseInt(obj.estado)>40&&parseInt(obj.estado)<50){
                                    if(obj.estado==41){
                                        exito= true;
                                        $("#hdd_anioPre_Fac").val($("#txtAnioPre_Fact").val());
                                        $("#hdd_mesPre_Fac").val($("#txtMesPre_Fact").val());
                                        $("#hdd_id_provinciaPre_Fac").val($("#txtIdProvinciaPre_Fac").val());
                                        $("#hdd_id_distritoPre_Fac").val($("#txtIdDistritoPre_Fac").val());
                                        $("#hdd_id_cicloPre_Fac").val($("#txtIdCicloPre_Fac").val());
                                    
                                        $("#isPrefacturacion_Pre_Fac").attr("checked",true);
                                        $("#isPrefacturacion_Pre_Fac").attr("disabled",true);
                                        $("#btnEliminarPre_Fac").button("option","disabled",false);
                                        $("#btnPreFacturarPre_Fac").button("option","disabled",false);
                                        
                                        $("#btnPreFacturarPre_Fac").focus();
                                        $("#btnPreFacturarPre_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>FACTURAR</span>");
                                    }
                                    if(obj.estado==42){
                                        $("#hdd_anioPre_Fac").val($("#txtAnioPre_Fact").val());
                                        $("#hdd_mesPre_Fac").val($("#txtMesPre_Fact").val());
                                        $("#hdd_id_provinciaPre_Fac").val($("#txtIdProvinciaPre_Fac").val());
                                        $("#hdd_id_distritoPre_Fac").val($("#txtIdDistritoPre_Fac").val());
                                        $("#hdd_id_cicloPre_Fac").val($("#txtIdCicloPre_Fac").val());
                                        $("#id_valor_avance_Pre_Fac").html("<strong>"+obj.porcentaje+" % DEL PROCESO COMPLETADO</strong>");
                                        $( "#id_avance_Pre_Fac" ).progressbar({
                                            value: parseInt(obj.porcentaje)
                                        });
                                        $("#id_avance_Pre_Fac").show();
                                        $("#id_valor_avance_Pre_Fac").show();
                                        $("#btnEliminarPre_Fac").button("option","disabled",true);
                                        $("#btnReporteAsientosGeneradosPre_Fac").button("option","disabled",true);
                                        $("#btnPreFacturarPre_Fac").button("option","disabled",true);
                                        activar_sincronizacion_progreso_PF();
                                    }
                                    if(obj.estado==43){
                                        $("#btnEliminarPre_Fac").button("option","disabled",true);
                                        $("#btnReporteAsientosGeneradosPre_Fac").button("option","disabled",true);
                                        $("#btnPreFacturarPre_Fac").button("option","disabled",true);
                                    }
                                }
                            }
                        },
                        function(msg){
                            $("#mensajePre_Fac").html(msg);      
                            $("#btnPreFacturarPre_Fac").button("option","disabled",true);
                            $("#btnEliminarPre_Fac").button("option","disabled",true);
                            $("#btnReporteAsientosGeneradosPre_Fac").button("option","disabled",true);
                        },
                        function(msg){
                            $("#btnPreFacturarPre_Fac").button("option","disabled",true);
                            $("#btnEliminarPre_Fac").button("option","disabled",true);
                            $("#btnReporteAsientosGeneradosPre_Fac").button("option","disabled",true);
                        });
                }, function(){}, function(){                    
                    
                }, false);
            });
    };
}

function activar_sincronizacion_progreso_PF(){
    
    llamadas_ajax_PF= setInterval(function(){
        actualizar_barra_progreso_PF();
    }, 1000);
}
function desactivar_sincronizacion_progreso_PF(){
    clearInterval(llamadas_ajax_PF);
}
function actualizar_barra_progreso_PF(){
    if($("#hdd_id_provinciaPre_Fac").val()==null||$("#hdd_id_provinciaPre_Fac").val()==''||$("#hdd_id_provinciaPre_Fac").val()==undefined){
        clearInterval(llamadas_ajax_PF);
    }else{
        var data={
            id_provincia:$("#hdd_id_provinciaPre_Fac").val(),
            id_distrito:$("#hdd_id_distritoPre_Fac").val(),
            id_ciclo:$("#hdd_id_cicloPre_Fac").val(),
            mes:$("#hdd_mesPre_Fac").val(),
            anio:$("#hdd_anioPre_Fac").val()
        };
        ajaxGeneral("consultar_progreso_estado_distrito.htm", data, 
            function(){},
            function(datar){
                ejecutarSuccessDefault(datar, function(msg,data){
                    if(parseInt(data)>=0){
                        $( "#id_avance_Pre_Fac" ).progressbar({
                            value: parseInt(data)
                        });
                        $("#id_valor_avance_Pre_Fac").html("<strong>"+data+" % DEL PROCESO COMPLETADO</strong>");
                    }else{
                        
                        $( "#id_avance_Pre_Fac" ).hide();
                        $("#mensajePre_Fac").html("<span class='lbFracaso'>HA OCURRIDO UN ERROR EN LA PROCESO, REVISE SUS NOTIFICACIONES</span>");
                        $("#id_valor_avance_Pre_Fac").html("");
                    }
                    
                    if(parseInt(data)==100){
                        var id_estado=parseInt($("#txt_id_estado_Pre_Fact").val());
                        if(id_estado>30&&id_estado<40){
                            $( "#id_avance_Pre_Fac" ).hide();
                            $("#mensajePre_Fac").html("<span class='lbinfo2'>LA PRE-FACTURACION HA TERMINADO SATISFACTORIAMENTE</span>");
                            $("#id_valor_avance_Pre_Fac").html("<strong>PROCESO COMPLETADO AL 100%</strong>");
                            desactivar_sincronizacion_progreso_PF();
                            $("#btnEliminarPre_Fac").button("option","disabled",false);
                            $("#btnPreFacturarPre_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>FACTURAR</span>");
                            $("#btnPreFacturarPre_Fac").button("option","disabled",false);
                            $("#txt_id_estado_Pre_Fact").val('41');
                            $("#isPrefacturacion_Pre_Fac").attr("checked",true);
                            $("#isPrefacturacion_Pre_Fac").attr("disabled",true);
                        }
                        if(id_estado>40&&id_estado<50){
                            
                            $( "#id_avance_Pre_Fac" ).hide();
                            $("#mensajePre_Fac").html("<span class='lbinfo2'>LA FACTURACION HA TERMINADO SATISFACTORIAMENTE, GENERANDO ASIENTOS CONTABLES...</span>");
                            $("#id_valor_avance_Pre_Fac").html("<strong>PROCESO COMPLETADO AL 100%</strong>");
                            $("#btnEliminarPre_Fac").button("option","disabled",true);
                            $("#btnPreFacturarPre_Fac").button("option","disabled",true);
                            desactivar_sincronizacion_progreso_PF();
                            generandoAsientosContables();
                        }
                                        
                       
                        
                        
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
function generandoAsientosContables(){
     var data={
            id_provincia:$("#hdd_id_provinciaPre_Fac").val(),
            id_distrito:$("#hdd_id_distritoPre_Fac").val(),
            id_ciclo:$("#hdd_id_cicloPre_Fac").val(),
            mes:$("#hdd_mesPre_Fac").val(),
            anio:$("#hdd_anioPre_Fac").val()
        };
    
    ajaxGeneral("generarAsientosContablesRecibosFacturacion.htm", data, 
            function(){},
            function(datar){
                ejecutarSuccessDefault(datar, function(msg,data){
                    $("#mensajePre_Fac").html("<span class='lbinfo2'>GENERACION DE ASIENTOS CONTABLES TERMINADA SATISFACTORIAMENTE. "+data+"</span>");
                    $("#btnReporteAsientosGeneradosPre_Fac").button("option","disabled",false);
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
                
            }
            );
}
function llenaTablaConceptosSinAsientoPreFac(datar){ 
    $("#idListaConceptosSinAsientoPre_Fac").html("<table id='lisTablaConceptoSinAsiento'></table><div id='plisTablaConceptoSinAsiento'></div>");
    jQuery("#lisTablaConceptoSinAsiento").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray",
        width:'300',
        rowNum: 10,
        rowList: [10],
        colNames:['Id Concepto','Descripcion'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        sortname:'idConcepto',
        colModel:[
        {
            name:'idConcepto',
            index:'idConcepto',
            width:20,
            align:'center',sorttype:"int",
            search:false,
            key:true
        },        
        {
            name:'descripcion',
            index:'descripcion',
            width:50,
            align:'left'
        }],

        pager: "#plisTablaConceptoSinAsiento",
        viewrecords: true,
        caption: "Tabla Conceptos Sin Asiento Contable"
    }).navGrid('#plisTablaConceptoSinAsiento', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#lisTablaConceptoSinAsiento");

}
