/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var tablaPAC_Mac = "#listPAC_Mac";
var array_notas=new Array();
var array_notas;
var V_TAM_CONV_CONSIDERAR;
var V_TAM_CONV_BD;

function inicializar_mac_pagarAdelantadoConvenio(TAM){
    crearComponentesPAC_Mac();
    asignarEventosPAC_Mac();
    iniciarPAC_Mac(TAM);
    $("#txtNumConvenioPAC_Mac").focus();
}

function crearComponentesPAC_Mac(){
    $("#btnRecargarPAC_Mac").button();
    $("#btnBuscarPAC_Mac").button();
    $("#btnCalcularPAC_Mac").button();
    $("#btnGenerarNotaPAC_Mac").button();
    $("#btnImprimirPAC_Mac").button();
    $("#btnCerrarPAC_Mac").button();
    
      
    estilizaBoton("#btnBuscarPAC_Mac", BTN.BUSCAR);
    estilizaBoton("#btnRecargarPAC_Mac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnCalcularPAC_Mac", BTN.GENERAR);
    estilizaBoton("#btnCerrarPAC_Mac", BTN.CANCELAR);
    estilizaBoton("#btnGenerarNotaPAC_Mac", BTN.GENERAR);
    estilizaBoton("#btnImprimirPAC_Mac", BTN.IMPRIMIR);
    saltoSiguiente("#txt_cantidad_cuotasPAC_Mac", "#btnCalcularPAC_Mac",'num');
    
    $("#btnCalcularPAC_Mac").button("option","disabled",true);
    $("#btnGenerarNotaPAC_Mac").button("option","disabled",true);
    $("#btnImprimirPAC_Mac").button("option","disabled",true);
    crearTablaPAC_Mac();
    
}

function asignarEventosPAC_Mac(){
    $("#btnRecargarPAC_Mac").click(function(){
        cargaDinamicoComercial($("#idFlujoPAC_Mac").val(),"recargar","#divPadrePAC_Mac"); 
    });
    saltoSiguiente("#txtNumConvenioPAC_Mac","#btnBuscarPAC_Mac",'num');
    
    $("#btnBuscarPAC_Mac").click(function(){
        evaluarBusquedaConvenioPAC_Mac();
    });
    $("#btnCalcularPAC_Mac").click(function(){
        verificar_cuotas_PAC_Mac();
        //$('#btnVerCuotasPAC_Mac').removeAttr('disabled');
        $("#btnVerCuotasPAC_Mac").button("option","disabled",false);
    });    
    $("#btnCerrarPAC_Mac").click(function(){
        $("#dialog-CerrarPAC_Mac").dialog('open');
    });    
    $("#btnGenerarNotaPAC_Mac").click(function(){
        verificar_cuotas_generar_PAC_Mac();
    });
    $("#btnImprimirPAC_Mac").click(function(){               
        var array_json=JSON.stringify(array_notas) ;        
        $.download('GenerarRep_Mac_Nota_CodigoNota.htm','filename=reporte&format=pdf&id_convenio='+ $("#lblNumConvenioPAC_Mac").html()+'&id_notas='+encodeURIComponent(array_json) + '',"btnImprimirPAC_Mac","mensajePAC_Mac");
    });
    crearDialogMensajeConfirmacion("#dialog-GenerarPAC_Mac", null,function(){
        generar_nota_pagoPAC_Mac();
    },
    null,"&#191; CONFIRMA QUE DESEA GENERAR LA NOTA ?");
    crearDialogMensajeConfirmacion("#dialog-CerrarPAC_Mac", null,function(){
        cerrarPestania();
    },
    null,"&#191; DESEA CERRAR ?");   
}
function verificar_cuotas_generar_PAC_Mac(){
    var cantidad = $("#txt_numero_cuotasAC_Mac").val();
    if(cantidad.length<1){
        setMensaje("#mensajePAC_Mac","REALIZE EL CALCULO DE CUOTAS A PAGAR ", 3);
        $("#txt_cantidad_cuotasPAC_Mac").focus();
        return;
    }
    $("#dialog-GenerarPAC_Mac").dialog('open');    
}
function generar_nota_pagoPAC_Mac(){
    ajaxGeneral("generar_nota_pago_adelantado_cuotas_convenio.htm", {
        id_convenio:$("#lblNumConvenioPAC_Mac").html(),
        cant_cuotas:$("#txt_cantidad_cuotasPAC_Mac").val()
    }, function(){
        $("#btnGenerarNotaPAC_Mac").button("option","disabled",true);
    },  function(datar){
        ejecutarSuccessDefault(datar, function(msg,datat){
            $("#mensajePAC_Mac").html(msg);
            var dat=JSON.parse(datat);
            $("#btnGenerarNotaPAC_Mac").button("option","disabled",true);
            $("#btnImprimirPAC_Mac").button("option","disabled",false);
            array_notas=dat;
        //            $("#idcodigoPAC_Mac").val(dat.codigo);
        //            $("#idverificacionAC_Mac").val(dat.verificacion);
        //            
            
            
        }, function(msg){
            $("#mensajePAC_Mac").html(msg);
        }, function(msg){
            $("#mensajePAC_Mac").html(msg);
        });
    },  function(){},  function(){}, false);
}


function verificar_cuotas_PAC_Mac(){
    var cantidad = $("#txt_cantidad_cuotasPAC_Mac").val();
    if(cantidad.length==0){      
        setMensaje("#mensajePAC_Mac","INGRESE EL N&Uacute;MERO DE CUOTAS A PAGAR ", 3);
        $("#txt_cantidad_cuotasPAC_Mac").focus();
        return;        
    }
    if(eval(cantidad)>eval($("#txt_cantidad_pendientesPAC_Mac").val()) || eval(cantidad)==0){
        $("#txt_cantidad_cuotasPAC_Mac").val("");
        setMensaje("#mensajePAC_Mac","EL N&Uacute;MERO DE CUOTAS DEBE SER MENOR O IGUAL AL NUMERO DE CUOTAS PENDIENTES", 3);
        $("#txt_cantidad_cuotasPAC_Mac").focus();
        return;
    }
    
    calcular_nuevos_montosPAC_Mac();
    
}
function calcular_nuevos_montosPAC_Mac(){
    ajaxGeneral("calcular_monto_pago_adelantado.htm", {
        id_convenio:$("#lblNumConvenioPAC_Mac").html(),
        cant_cuotas:$("#txt_cantidad_cuotasPAC_Mac").val()
    }, function(){
        $("#btnGenerarNotaPAC_Mac").button("option","disabled",true);
        $("#btnImprimirPAC_Mac").button("option","disabled",true);
    }, 
    function(datar){
        ejecutarSuccessDefault(datar,
            function(msg,datar){
                $("#mensajePAC_Mac").html(msg);
                var obj=JSON.parse(datar);
                $("#txt_numero_cuotasAC_Mac").val($("#txt_cantidad_cuotasPAC_Mac").val());
                $("#txt_monto_total_pagarPAC_Mac").val("S/ "+eval(obj.suma_cuotas).toFixed(2));
                $("#txt_monto_pendientePAC_Mac").val("S/ "+eval(obj.nuevo_pendiente).toFixed(2));
                $("#txt_igv_u_PAC_Mac").val("("+obj.igv_utilzado+"%)");
                $("#txt_igv_c_PAC_Mac").val("S/ "+eval(obj.igv_calculado).toFixed(2));
                $("#txt_monto_total_PAC_Mac").val("S/ "+eval(obj.monto_total).toFixed(2));
                
                $("#txtMontoTotalPendiente").val(eval(obj.nuevo_pendiente).toFixed(2));
                
                var dataTab = eval($(tablaPAC_Mac).getGridParam('data'));
                if(dataTab!=null){                         
                    var contador=0;
                    for(var i in dataTab){
                            
                        if(dataTab[i].id_estado_cuota=='0'&&contador<eval($("#txt_cantidad_cuotasPAC_Mac").val())){
                            dataTab[i].estado_cuota="<label style='color: blue'>POR PAGAR</label>";
                            contador++;
                        }else{
                            if(dataTab[i].id_estado_cuota=='0'){
                                dataTab[i].estado_cuota="<label style='color: red'>PENDIENTE</label>"; 
                            }
                        }
                            
            
                    }   
                    $(tablaPAC_Mac).jqGrid('setGridParam',{
                        data: dataTab
                    });
                    $(tablaPAC_Mac).trigger('reloadGrid');
                }
                $("#btnGenerarNotaPAC_Mac").focus();
                $("#btnGenerarNotaPAC_Mac").button("option","disabled",false);
                    
            }, function(msg){
                $("#mensajePAC_Mac").html(msg);
            }, function(msg){
                $("#mensajePAC_Mac").html(msg);
            })
        
        
    }, function(){}, function(){}, false)
}

function evaluarBusquedaConvenioPAC_Mac(){    
    limpiarDatosPAC_Mac();
    $("#txtCuotasPendOriginales").html("");
    $("#txtNCuotas").html("");
    var convenio = $("#txtNumConvenioPAC_Mac").val();
    if(convenio.length<1){
        setMensaje("#mensajePAC_Mac","INGRESE EL N&Uacute;MERO DE CONVENIO ", 3);
        $("#txtNumConvenioPAC_Mac").focus();
        return;
    }
    buscarConvenioPAC_Mac();    
    
}

function buscarConvenioPAC_Mac(){
    var dataToSend = {
        id_convenio : $("#txtNumConvenioPAC_Mac").val()
    }
    var url = "buscarCuotasConveniosPagoAdelantado.htm";
    var exito = false;
    ajaxGeneral(url, dataToSend, 
        function(){
            adcoui("#btnBuscarPAC_Mac", false);      
            setMensaje("#mensajePAC_Mac","BUSCANDO", 1);
        },function(datar){
            ejecutarSuccessDefault(datar, function(mensaje, data){                
                var d = JSON.parse(data);
                llenarDatosPAC_Mac(d);
                if(d.id_estado_convenio==2){
                    setMensaje("#mensajePAC_Mac",mensaje, 3);    
                }else{
                    exito= true;
                    setMensaje("#mensajePAC_Mac",mensaje, 2);    
                }                
                $("#txt_cantidad_cuotasPAC_Mac").focus();
                $("#btnCalcularPAC_Mac").button("option","disabled",false);
            }, function(mensaje){
                setMensaje("#mensajePAC_Mac",mensaje, 3); 
            },  function(mensaje){
                setMensaje("#mensajePAC_Mac",mensaje, 3); 
            });
        }, function(a,b,errorThrow){
            setMensaje("#mensajePAC_Mac",errorThrow, 3);            
        }, function(){
            if(exito === false){
                $("#txtNumConvenioPAC_Mac").focus();
            }
            adcoui("#btnBuscarPAC_Mac", true);
        });
}

function llenarDatosPAC_Mac(data, bandera){
    $(tablaPAC_Mac).jqGrid('setGridParam',{
        data: null
    });
    llenarCabeceraConvenio(data, "PAC_Mac");
    
    $("#txtTotalPAC_Mac").val(eval(data.total).toFixed(2));
    $("#txtSaldoPendientePAC_Mac").val(eval(data.saldoPendiente).toFixed(2));
    $("#txt_monto_pendientes2PAC_Mac").val("S/ "+data.saldoPendiente);
     
    var listaCuotas =data.listaCuotas;
    var cant_cuotas_pendientes=0;
    var i =1;
    var fecha_inicial="", band_fecha_inicial=0;
    if(listaCuotas!=null){                         
                
        for(var x in listaCuotas){
            listaCuotas[x].id = i++;
            listaCuotas[x].numero = listaCuotas[x].numero;
            listaCuotas[x].interes = listaCuotas[x].interes;
            listaCuotas[x].monto = Number(listaCuotas[x].cuotas).toFixed(2);            
            listaCuotas[x].id_estado_cuota = listaCuotas[x].estadoCuota.id;            
            listaCuotas[x].estado_cuota = listaCuotas[x].estadoCuota.descripcion;   
            listaCuotas[x].periodo = listaCuotas[x].fechaVencimiento;
            if(listaCuotas[x].id_estado_cuota=='0'){
                listaCuotas[x].estado_cuota="<label style='color: red'>"+listaCuotas[x].estadoCuota.descripcion+"</label>";
                cant_cuotas_pendientes++;
                band_fecha_inicial ++;
                if(band_fecha_inicial == 1){
                    fecha_inicial = listaCuotas[x].fechaVencimiento;
                }
            }
        }
        $("#idPeriodoPendienteInicial").val(fecha_inicial);
    
    }
    
    if(!bandera){
        $("#txt_cantidad_pendientesPAC_Mac").val(cant_cuotas_pendientes);
    }

    $(tablaPAC_Mac).jqGrid('setGridParam',{
        data: listaCuotas
    });
    $(tablaPAC_Mac).trigger('reloadGrid');
    $("#btnBuscarPAC_Mac").button("option","disabled",false);
    
    
}

function limpiarDatosPAC_Mac(){    
    setMensaje("#mensajePAC_Mac","", 1);
    $("#divDatosPAC_Mac label").html("");
    $("#divDatosPAC_Mac input").val("");
    $("#divMontosPAC_Mac input").val("");
    //    $("#lblNumInscripcionPAC_Mac").html("");
    //    $("#lblNumConvenioPAC_Mac").html("");
    //    $("#lblFechaConvenioPAC_Mac").html("");
    //    $("#lblFFinanciamientoPAC_Mac").html("");
    //    $("#lblNumCuotasPAC_Mac").html("");    
    //    $("#lblNombrePAC_Mac").html("");
    //    $("#lblDocumentoPAC_Mac").html("");
    //    $("#lblDireccionPAC_Mac").html(""); 
    
    //    $("#txtTotalPAC_Mac").val("");
    //    $("#txtSaldoPendientePAC_Mac").val("");    
    $(tablaPAC_Mac).clearGridData();
    $(tablaPAC_Mac).trigger('reloadGrid');
}

function iniciarPAC_Mac(TAM){
    
    V_TAM_CONV_BD=TAM;
    
    $("#btnVerCuotasPAC_Mac").button();    
    $("#txt_cantidad_cuotasPAC_Mac").keyup(function(){
        cargarCuotas();
    });    
    
    $("#btnVerCuotasPAC_Mac").click(function(){
        verCuotasPAC_Mac();
    });
    
    $("#rd_cuotas_pendientes").click(function(){
        cargarCuotas();
    });
    
}

function verCuotasPAC_Mac(){
    var numInscripcion;
    numInscripcion = $("#lblNumInscripcionPAC_Mac").html();       
    var dataPost = {
        numInscripcion : numInscripcion
    };
    
    var url ="obtenerListaCategorias.htm";
    ajaxGeneral(url, dataPost, 
        function(){
            setMensaje("#mensajePAC_Mac", "VERIFICANDO ...", 1);
        }, 
        function(datar){ 
            ejecutarSuccessDefault(datar, function(mensaje, data){                
                exito = true;
                setMensaje("#mensajePAC_Mac", mensaje, 2);
                var dat=JSON.parse(data);
                V_TAM_CONV_CONSIDERAR = V_TAM_CONV_BD;//asignarTAM_SegunCategoria(dat.listCategorias,V_TAM_CONV_BD);//V_TAM_CONV_BD;
                verCuotasConveniosPAC_Mac();
            }, function(mensaje){
                setMensaje("#mensajePAC_Mac", mensaje, 3);
            }, function(mensaje){
                setMensaje("#mensajePAC_Mac", mensaje, 4);
            });         
        }, function(a,b,errorThrow){
            setMensaje("#mensajePAC_Mac", errorThrow, 4);
        }, function(){
            
        });
}


function verCuotasConveniosPAC_Mac(){
    var numCuotas, saldo;
    var dataToSend;
    var opcion = $('input:radio[name=rdMantNumCuotas]:checked').val();
        if(opcion == 1){
            numCuotas = $("#txt_cantidad_pendientesPAC_Mac").val();
            saldo = $("#txtMontoTotalPendiente").val();
            var montoCuotas = redondea(calcularCuotaFijaConvenio_SISGECO(saldo,Number(numCuotas),Number(V_TAM_CONV_CONSIDERAR)),2);//Number(saldo/numCuotas);
            dataToSend = {
                opcion : 1,
                num_convenio : $("#txtNumConvenioPAC_Mac").val(),
                tam : V_TAM_CONV_CONSIDERAR,
                amortizacion: saldo,
                cant_cuotas : numCuotas,
                cuotaFija : montoCuotas,
                periodo_inicial : $("#idPeriodoPendienteInicial").val()
            }
        }
        else if(opcion == 2){
            dataToSend = {
                opcion : 2,
                num_convenio : $("#txtNumConvenioPAC_Mac").val(),
                cant_cuotas_pagar : $("#txtNCuotas").html()
            }
        }
       
        ajaxGeneral("verCuotasConvenios.htm", dataToSend, 
            function(){
                adcoui("#btnBuscarPAC_Mac", false);      
                setMensaje("#mensajePAC_Mac","BUSCANDO", 1);
            },function(datar){
                ejecutarSuccessDefault(datar, function(mensaje, data){                
                    var d = JSON.parse(data);
                    llenarDatosPAC_Mac(d, true);
                    if(d.id_estado_convenio==2){
                        setMensaje("#mensajePAC_Mac",mensaje, 3);    
                    }else{
                        exito= true;
                        setMensaje("#mensajePAC_Mac",mensaje, 2);    
                    }
                    $("#txt_cantidad_cuotasPAC_Mac").focus();
                    $("#btnCalcularPAC_Mac").button("option","disabled",false);
                }, function(mensaje){
                    setMensaje("#mensajePAC_Mac",mensaje, 3); 
                },  function(mensaje){
                    setMensaje("#mensajePAC_Mac",mensaje, 3); 
                });
            }, function(a,b,errorThrow){
                setMensaje("#mensajePAC_Mac",errorThrow, 3);            
            }, function(){
                if(exito === false){
                    $("#txtNumConvenioPAC_Mac").focus();
                }
                adcoui("#btnBuscarPAC_Mac", true);
            });
}

function cargarCuotas(){
    
    var cant_cuotas_pendientes, cant_cuotas_pagar, cuotas_pendientes_originales, cuotas_pendientes=0;
    cant_cuotas_pendientes = $("#txt_cantidad_pendientesPAC_Mac").val();
    cant_cuotas_pagar = $("#txt_cantidad_cuotasPAC_Mac").val();

    cuotas_pendientes_originales = cant_cuotas_pendientes;
    $("#txtCuotasPendOriginales").html(cuotas_pendientes_originales);
    $("#txtNCuotas").html(cuotas_pendientes);
    
    cuotas_pendientes = cant_cuotas_pendientes - cant_cuotas_pagar;
    if(cuotas_pendientes>=0){
        $("#txtNCuotas").html(cuotas_pendientes);
        setMensaje("#mensajePAC_Mac","", 1);
    }
    else{
        setMensaje("#mensajePAC_Mac","LAS CUOTAS A PAGAR DEBEN SE MENORES A LAS CUOTAS PENDIENTES", 3);
    }
}

function crearTablaPAC_Mac(){  
    
    var c = ['id','Num', 'Interes', 'Monto','IdEstado','Estado','Periodo'];
    var cm = [
    {
        name:'id',
        index:'id', 
        width:1, 
        align:'center', 
        sortable:false,
        hidden:true,
        key:true
    },{
        name:'numero',
        index:'numero', 
        width:50, 
        sorttype:"int",
        align:'center', 
        sortable:false
    },{
        name:'interes',
        index:'interes', 
        width:50, 
        sorttype:"int",
        align:'center', 
        sortable:false
    },
    {
        name:'monto', 
        index:'monto',
        width:105,
        sorttype:"int",
        align:'center', 
        sortable:false
    },
    {
        name:'id_estado_cuota',
        index:'id_estado_cuota',
        width:150, 
        align:'center', 
        sortable:false,
        hidden:true
    },
    {
        name:'estado_cuota',
        index:'estado_cuota',
        width:140, 
        align:'center', 
        sortable:false
    },
    {
        name:'periodo',
        index:'periodo',
        width:90, 
        align:'center', 
        sortable:false
    }
  
    ];
    var data = [];
  
    jQuery(tablaPAC_Mac).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: '240px',
        width:500,
        rowNum:100000,
        colNames:c,
        colModel:cm,
        scrollrows : true,
        shrinkToFit:false,
        pgbuttons: false,
        forceFit:false,
        pgtext: null ,
        pager: "#pListPAC_Mac",
        viewrecords: true,
        sortname: 'numero',
        caption:"LISTADO DE CUOTAS",
        groupingView : {
            groupField : ['numAuto']
        }
    });         
    $(tablaPAC_Mac +" .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative", 
        "margin": "0em" , 
        padding:"0" ,  
        "overflow-x":"hidden",  
        "overflow-y":"visible", 
        "text-align":"left"
    });
    $(tablaPAC_Mac).setSelection(9, false);
    $(tablaPAC_Mac).resetSelection(9);    
    $("#gbox_listPAC_Mac").addClass("centro");
    $.addBtnImprimir(tablaPAC_Mac);
}