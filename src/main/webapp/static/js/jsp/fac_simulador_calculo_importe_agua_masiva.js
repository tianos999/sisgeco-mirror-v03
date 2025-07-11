var llamadas_ajax_SCIM=null;
function crearComponentesSCIM_Fac(objPeriodo){
    $("#btnPreFacturarSCIM_Fac").button();
    estilizaBoton("#btnPreFacturarSCIM_Fac", BTN.GENERAR);
    //$("#isPrefacturacion_SCIM_Fac").hide();
    $("#btnNuevoSCIM_Fac").button();
    $("#btnImprimirSCIM_Fac").button();
    estilizaBoton("#btnNuevoSCIM_Fac", BTN.NUEVO);
    estilizaBoton("#btnImprimirSCIM_Fac", BTN.IMPRIMIR);
    crearPeriodo("#txtMesSCIM_Fact","#txtHPeriodoSCIM_Fact","#txtAnioSCIM_Fact", "#txtHPeriodoSCIM_Fact",objPeriodo, null, true); 
    
    crearDialogMensajeConfirmacion("#dialog-generar_prefacturacion_SCIM_Fac", null,
        function(){
            $("#dialog-generar_prefacturacion_SCIM_Fac").dialog("close");
            simularSCIM_Fac();
        },
        null,
        "&#191; EST&Aacute; SEGURO DE PRE-FACTURAR LOS IMPORTES?");
        
    crearDialogMensajeConfirmacion("#dialog-eliminar_SCIM_Fac", null,
        function(){
            $("#dialog-eliminar_SCIM_Fac").dialog("close");
            eliminarPrefacturacionSCIM_Fac();            
        },
        null,
        "&#191; EST&Aacute; SEGURO DE ELIMINAR LA PRE-FACTURACION DE ESTE CICLO?");
    
}

function asignarComponentesSCIM_Fac(){
    $("#btnPreFacturarSCIM_Fac").click(function(){
            $("#dialog-generar_prefacturacion_SCIM_Fac").dialog("open");
    });
    
    $("#btnNuevoSCIM_Fac").click(function(){
        $("#txtMesSCIM_Fact").val("");
        $("#txtAnioSCIM_Fact").val("");
        $("#txtIdDistritoSCIM_Fac").val("");
        $("#txtIdProvinciaSCIM_Fac").val("");
        $("#txtDescProvinciaSCIM_Fac").val("");
        $("#txtDescDistritoSCIM_Fac").val("");
        $("#btnNuevoSCIM_Fac").button("option","disabled",false);
        $("#btnPreFacturarSCIM_Fac").button("option","disabled",false);   
        $("#btnImprimirSCIM_Fac").button("option","disabled",false); 
        $("#id_valor_avance_SCIM_Fac").hide();
    });
    
    
    $("#isPrefacturacion_SCIM_Fac").click(function(){
        if($("#isPrefacturacion_SCIM_Fac").is(":checked")){
            $("#btnNuevoSCIM_Fac").button("option","disabled","true");
            $("#btnImprimirSCIM_Fac").button("option","disabled","true"); 
        }else{
            $("#btnPreFacturarSCIM_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>PRE-FACTURAR</span>");
        }
    
    });
    
        
   $("#btnImprimirSCIM_Fac").click(function () {
       $.download('imprimirSimuladorMasivo.htm', 'filename=reporte&periodo_mes=' + $("#txtMesSCIM_Fact").val() +
               '&periodo_anio=' + $("#txtAnioSCIM_Fact").val()+'&provincia='+$("#txtIdProvinciaSCIM_Fac").val()+'&provincia_desc='+$("#txtDescProvinciaSCIM_Fac").val()+
               '&distrito='+$("#txtIdDistritoSCIM_Fac").val()+'&distrito_desc='+$("#txtDescDistritoSCIM_Fac").val(),'btnImprimirSCIM_Fac', "mensajeSCIM_Fac", "GENERANDO REPORTE",
                    "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });
    
}

function simularSCIM_Fac(){
        var data={
            id_provincia:$("#txtIdProvinciaSCIM_Fac").val(),
            id_distrito:$("#txtIdDistritoSCIM_Fac").val(),
         //   id_ciclo:$("#txtIdCicloSCIM_Fac").val(),
            mes:$("#txtMesSCIM_Fact").val(),
            anio:$("#txtAnioSCIM_Fact").val()                
        };
        generarSimulacionFacturacionSCIM_Fac(data);
}
function generarSimulacionFacturacionSCIM_Fac(data){
   var estado=false;
    ajaxGeneral("generarSimulacionFacturacion.htm", data,
        function(){
        }, 
        function(datar){
            ejecutarSuccessDefault(datar, function(msg,datat){
                $("#mensajeSCIM_Fac").html(msg);
                if("<span class='lbFracaso'>SIMULACION DE FACTURACI&Oacute;N YA SIDO GENERADA PARA ESTE DISTRITO EN ESTE PERIODO</span>"!=datat.mensaje){
                    activar_sincronizacion_progreso_SCIM(); 
                    estado=true;
                }else{
                    estado=false;
                }         
                $("#id_avance_SCIM_Fac").show();
                $("#id_valor_avance_SCIM_Fac").show();
                },function(msg){
                    $("#mensajeSCIM_Fac").html(msg);
                }, function(msg){
                    $("#mensajeSCIM_Fac").html(msg);
                });
        },
        function(){
        },
        function(){
            if(estado==false){
                 $("#btnNuevoSCIM_Fac").button("option","disabled",false);
                 $("#id_valor_avance_SCIM_Fac").hide();
            }else{
                $("#btnPreFacturarSCIM_Fac").button("option","disabled",true);
                $("#btnNuevoSCIM_Fac").button("option","disabled",true);
                $("#btnImprimirSCIM_Fac").button("option","disabled",true); 
            }
        },
        true);
}

function eliminarPrefacturacionSCIM_Fac(){
    var data={
        id_provincia:$("#txtIdProvinciaSCIM_Fac").val(),
        id_distrito:$("#txtIdDistritoSCIM_Fac").val(),
      //  id_ciclo:$("#txtIdCicloSCIM_Fac").val(),
        mes:$("#txtMesSCIM_Fact").val(),
        anio:$("#txtAnioSCIM_Fact").val()
    };
    ajaxGeneral("eliminarPreFacturacion.htm",data,
        function(){
            $("#mensajeSCIM_Fac").html("<span class='lbinfo2'>ELIMINANDO IMPORTES...<br/>ESTE PROCESO TOMARA ALGUNOS MINUTOS.ESPERE POR FAVOR...</span>");
            $("#btnPreFacturarSCIM_Fac").button("option","disabled",true);
            $("#btnNuevoSCIM_Fac").button("option","disabled",true);
            $("#btnImprimirSCIM_Fac").button("option","disabled",true); 
        },
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(msg,datat){
                    $("#mensajeSCIM_Fac").html(msg);
                    $("#btnPreFacturarSCIM_Fac").button("option","disabled",false);
                    $("#btnPreFacturarSCIM_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>PRE-FACTURAR</span>");
                    $("#btnNuevoSCIM_Fac").button("option","disabled",false); 
                    $("#btnImprimirSCIM_Fac").button("option","disabled",false); 
                    $("#isPrefacturacion_SCIM_Fac").attr("checked",false);
                    $("#isPrefacturacion_SCIM_Fac").attr("disabled",false);
                },
                function(msg){
                    $("#mensajeSCIM_Fac").html(msg);
                },
                function(msg){
                    $("#mensajeSCIM_Fac").html(msg);
                });
        },
        function(){
        },
        function(){  
        },true);
}

function inicializar_fac_simulacion(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo){
    $("#id_avance_SCIM_Fac").hide();
    $("#id_valor_avance_SCIM_Fac").hide();
    crearComponentesSCIM_Fac(objPeriodo);
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaSCIM_Fac",
        descCompProvincia : "#txtDescProvinciaSCIM_Fac",
        idCompDistrito : "#txtIdDistritoSCIM_Fac",
        descCompDistrito : "#txtDescDistritoSCIM_Fac"
     //   idCompSiguiente : "#txtIdCicloSCIM_Fac",
       // funcionDistrito : funcionDistritoAutoCompFac_SCIMFac
    };    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    $("#btnNuevoSCIM_Fac").button("option","disabled",false);
    $("#btnImprimirSCIM_Fac").button("option","disabled",false);
   // $("#btnPreFacturarSCIM_Fac").button("option","disabled",true);
    $(".ocultarCheckSCIM_Fac").hide();
    $("#txtMesSCIM_Fact").focus();
}
function funcionDistritoAutoCompFac_SCIMFac(idProvincia){   
    return  function(idDistrito){
        var exito= false;
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloSCIM_Fac", "#txtDescCicloSCIM_Fac", "#txtFechaInicioTLSCIM_Fac",
            function(idCiclo){
                ajaxGeneral("buscarEstadoComercialDistrito.htm", {
                    id_provincia:idProvincia,
                    id_distrito:idDistrito,
                    id_ciclo:idCiclo,
                    anio: $("#txtAnioSCIM_Fact").val(),
                    mes: $("#txtMesSCIM_Fact").val()
                }, function(){
                    desactivar_sincronizacion_progreso_SCIM();
                    $( "#id_avance_SCIM_Fac" ).progressbar({
                        value: parseInt(0)
                    });
                    $("#id_avance_SCIM_Fac").hide();
                    $("#id_valor_avance_SCIM_Fac").hide();
                }, function(datar){
                    ejecutarSuccessDefault(datar,
                        function(msg,datat){
                            $("#mensajeSCIM_Fac").html(msg);
                            var obj=JSON.parse(datat);
                            $("#txt_id_estado_SCIM_Fact").val(obj.estado);
                            if(parseInt(obj.estado)>30&&parseInt(obj.estado)<40){
                                if(obj.estado==31){
                                    exito= true;
                                    $("#btnPreFacturarSCIM_Fac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>PRE-FACTURAR</span>");
                                    estilizaBoton("#btnPreFacturarSCIM_Fac", BTN.GENERAR);
                                    $("#btnNuevoSCIM_Fac").button("option","disabled",false);
                                    $("#btnImprimirSCIM_Fac").button("option","disabled",false);
                                    $("#btnPreFacturarSCIM_Fac").button("option","disabled",false);
                                    $("#isPrefacturacion_SCIM_Fac").attr("checked",false);
                                    $("#isPrefacturacion_SCIM_Fac").attr("disabled",false);
                                    $("#isPrefacturacion_SCIM_Fac").focus();                                    
                                    $("#hdd_anioSCIM_Fac").val($("#txtAnioSCIM_Fact").val());
                                    $("#hdd_mesSCIM_Fac").val($("#txtMesSCIM_Fact").val());
                                    $("#hdd_id_provinciaSCIM_Fac").val($("#txtIdProvinciaSCIM_Fac").val());
                                    $("#hdd_id_distritoSCIM_Fac").val($("#txtIdDistritoSCIM_Fac").val());
                                    $("#hdd_id_cicloSCIM_Fac").val($("#txtIdCicloSCIM_Fac").val());
                                }else{
                                    if(obj.estado==32){
                                    
                                        $("#hdd_anioSCIM_Fac").val($("#txtAnioSCIM_Fact").val());
                                        $("#hdd_mesSCIM_Fac").val($("#txtMesSCIM_Fact").val());
                                        $("#hdd_id_provinciaSCIM_Fac").val($("#txtIdProvinciaSCIM_Fac").val());
                                        $("#hdd_id_distritoSCIM_Fac").val($("#txtIdDistritoSCIM_Fac").val());
                                        $("#hdd_id_cicloSCIM_Fac").val($("#txtIdCicloSCIM_Fac").val());
                                        $("#id_valor_avance_SCIM_Fac").html("<strong>"+obj.porcentaje+" % DEL PROCESO COMPLETADO</strong>");
                                        $( "#id_avance_SCIM_Fac" ).progressbar({
                                            value: parseInt(obj.porcentaje)
                                        });
                                        $("#id_avance_SCIM_Fac").show();
                                        $("#id_valor_avance_SCIM_Fac").show();
                                        $("#btnNuevoSCIM_Fac").button("option","disabled",true);
                                        $("#btnPreFacturarSCIM_Fac").button("option","disabled",true);
                                        $("#btnImprimirSCIM_Fac").button("option","disabled",true);
                                        activar_sincronizacion_progreso_SCIM();
                                    }else{
                                        if(obj.estado==34){
                                            $("#btnImprimirSCIM_Fac").button("option","disabled",true);
                                            $("#btnNuevoSCIM_Fac").button("option","disabled",true);
                                            $("#btnPreFacturarSCIM_Fac").button("option","disabled",true);
                                        }else{
                                            $("#hdd_anioSCIM_Fac").val($("#txtAnioSCIM_Fact").val());
                                            $("#hdd_mesSCIM_Fac").val($("#txtMesSCIM_Fact").val());
                                            $("#hdd_id_provinciaSCIM_Fac").val($("#txtIdProvinciaSCIM_Fac").val());
                                            $("#hdd_id_distritoSCIM_Fac").val($("#txtIdDistritoSCIM_Fac").val());
                                            $("#hdd_id_cicloSCIM_Fac").val($("#txtIdCicloSCIM_Fac").val());
                                    
                                            $("#isPrefacturacion_SCIM_Fac").attr("checked",true);
                                            $("#isPrefacturacion_SCIM_Fac").attr("disabled",true);
                                            $("#btnNuevoSCIM_Fac").button("option","disabled",false);
                                            $("#btnImprimirSCIM_Fac").button("option","disabled",false);
                                        }
                                    }
                                }
                            }else{
                                if(parseInt(obj.estado)>40&&parseInt(obj.estado)<50){
                                    if(obj.estado==41){
                                        exito= true;
                                        $("#hdd_anioSCIM_Fac").val($("#txtAnioSCIM_Fact").val());
                                        $("#hdd_mesSCIM_Fac").val($("#txtMesSCIM_Fact").val());
                                        $("#hdd_id_provinciaSCIM_Fac").val($("#txtIdProvinciaSCIM_Fac").val());
                                        $("#hdd_id_distritoSCIM_Fac").val($("#txtIdDistritoSCIM_Fac").val());
                                        $("#hdd_id_cicloSCIM_Fac").val($("#txtIdCicloSCIM_Fac").val());
                                    
                                        $("#isPrefacturacion_SCIM_Fac").attr("checked",true);
                                        $("#isPrefacturacion_SCIM_Fac").attr("disabled",true);
                                        $("#btnPreFacturarSCIM_Fac").button("option","disabled",true);
                                        $("#btnNuevoSCIM_Fac").button("option","disabled",true);
                                        $("#btnImprimirSCIM_Fac").button("option","disabled",true);
                                    }
                                }
                            }
                        },
                        function(msg){
                            $("#mensajeSCIM_Fac").html(msg);      
                            $("#btnPreFacturarSCIM_Fac").button("option","disabled",true);
                            $("#btnNuevoSCIM_Fac").button("option","disabled",true);
                            $("#btnImprimirSCIM_Fac").button("option","disabled",true);
                        },
                        function(msg){
                            $("#btnPreFacturarSCIM_Fac").button("option","disabled",true);
                            $("#btnNuevoSCIM_Fac").button("option","disabled",true);
                            $("#btnImprimirSCIM_Fac").button("option","disabled",true);    
                        });
                }, function(){}, function(){                    
                    
                }, false);
            });
    };
}

    function activar_sincronizacion_progreso_SCIM(){
    
    llamadas_ajax_SCIM= setInterval(function(){
        actualizar_barra_progreso_SCIM();
    }, 1000);
}
function desactivar_sincronizacion_progreso_SCIM(){
    clearInterval(llamadas_ajax_SCIM);
}
function actualizar_barra_progreso_SCIM(){
    if($("#txtIdProvinciaSCIM_Fac").val()==null||$("#txtIdProvinciaSCIM_Fac").val()==''||$("#txtIdProvinciaSCIM_Fac").val()==undefined){
        clearInterval(llamadas_ajax_SCIM);
    }else{
        var data={
            id_provincia:$("#txtIdProvinciaSCIM_Fac").val(),
            id_distrito:$("#txtIdDistritoSCIM_Fac").val(),
            mes:$("#txtMesSCIM_Fact").val(),
            anio:$("#txtAnioSCIM_Fact").val()
        };
        ajaxGeneral("consultarProgresoEstadoDistritoSimuladorFacturacion.htm", data, 
            function(){},
            function(datar){
                ejecutarSuccessDefault(datar, function(msg,data){
                    if(parseInt(data)>=0){
                        $( "#id_avance_SCIM_Fac" ).progressbar({
                            value: parseInt(data)
                        });
                        $("#id_valor_avance_SCIM_Fac").html("<strong>"+data+" % DEL PROCESO COMPLETADO</strong>");
                    }else{
                        
                        $( "#id_avance_SCIM_Fac" ).hide();
                        $("#mensajeSCIM_Fac").html("<span class='lbFracaso'>HA OCURRIDO UN ERROR EN LA PROCESO, REVISE SUS NOTIFICACIONES</span>");
                        $("#id_valor_avance_SCIM_Fac").html("");
                    }
                    
                    if(parseInt(data)==100){
                        var id_estado=parseInt($("#txt_id_estado_SCIM_Fact").val());
                            $( "#id_avance_SCIM_Fac" ).hide();
                            $("#mensajeSCIM_Fac").html("<span class='lbinfo2'>LA PRE-FACTURACION HA TERMINADO SATISFACTORIAMENTE</span>");
                            $("#id_valor_avance_SCIM_Fac").html("<strong>PROCESO COMPLETADO AL 100%</strong>");
                            desactivar_sincronizacion_progreso_SCIM();
                            $("#btnNuevoSCIM_Fac").button("option","disabled",false);
                            $("#btnImprimirSCIM_Fac").button("option","disabled",false);                            
                            $("#btnPreFacturarSCIM_Fac").button("option","disabled",true);
                            $("#txt_id_estado_SCIM_Fact").val('41');
                            $("#isPrefacturacion_SCIM_Fac").attr("checked",true);
                            $("#isPrefacturacion_SCIM_Fac").attr("disabled",true);              
                    }
                },function(msg){
                    $("#mensajeSCIM_Fac").html(msg);
                },function(msg){
                    $("#mensajeSCIM_Fac").html(msg);
                });
            },
            function(a,b,errorThrow){
                $("#mensajeSCIM_Fac").html(errorThrow);
            }, 
            function(){
                
            }, false
            );
    }
}