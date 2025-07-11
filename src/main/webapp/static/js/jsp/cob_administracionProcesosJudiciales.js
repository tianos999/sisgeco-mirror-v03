/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var tablaRecibosAPJ_Cob = "#listaRecibosAPJ_Cob";
var tablaProcesosAPJ_Cob = "#listaProcesosAPJ_Cob";
var tablaSeguimientoProcesosAPJ_Cob="#listaSeguimientoProcesosAPJ_Cob";
var tablaRecibosdelProcesoAPJ_Cob = "#listaRecibosdelProcesosAPJ_Cob";

var array_notas=new Array();
var array_notas_r;
function inicializar_mac_administracionProcesosJudiciales(lista_tipoDocumento){
    crearComponentesAPJ_Cob(lista_tipoDocumento);
    asignarEventosAPJ_Cob();
    iniciarAPJ_Cob();
    $("#txtNumInscripcionAPJ_Cob").focus();
}

function crearComponentesAPJ_Cob(lista_tipoDocumento){
    $("#btnRecargarAPJ_Cob").button();
    $("#btnBuscarAPJ_Cob").button();
    $("#btnCerrarAPJ_Cob").button();
    $("#btnGuardarProcesoAPJ_Cob").button();
    $("#btnGuardarNuevoEstadoAPJ_Cob").button();
    cargaDataAutoComp(lista_tipoDocumento, "#txtIdTipoDocReprAPJ_Cob", "#txtDescTipoDocReprAPJ_Cob","#txtComentarioSeguimientoAPJ_Cob");
    estilizaBoton("#btnBuscarAPJ_Cob", BTN.BUSCAR);
    estilizaBoton("#btnCerrarAPJ_Cob", BTN.CANCELAR);
    estilizaBoton("#btnGuardarProcesoAPJ_Cob", BTN.GUARDAR);
    estilizaBoton("#btnGuardarNuevoEstadoAPJ_Cob", BTN.GUARDAR);
    saltoSiguiente("#txt_cantidad_cuotasAPJ_Cob", "#btnCalcularAPJ_Cob");
    saltoSiguiente("#txtIdEstadoProcesoJudicialAPJ_Cob", "#txtComentarioSeguimientoAPJ_Cob");
    $("#btnCalcularAPJ_Cob").button("option","disabled",true);
    $("#btnGenerarNotaAPJ_Cob").button("option","disabled",true);
    $("#btnImprimirAPJ_Cob").button("option","disabled",true);
    crearTablaRecibosAPJ_Cob();
    crearTablaProcesosAPJ_Cob();
    crearTablaSeguimientoProcesosAPJ_Cob();
    crearTablaRecibosRelacionadosProcesosAPJ_Cob();
    $("#tabsRegistrarReclamoAPJ_Cob").tabs('select',0);
    $('#tabsRegistrarReclamoAPJ_Cob').tabs({
        disabled: [1,2,3]
    });
     buscaEscogeSuministro({
        input:'#txtNumInscripcionAPJ_Cob',
        btn:'#btnBuscarAPJ_Cob'
    });
    crearDialogMensajeConfirmacion("#dialog-guardarProcesoJudicialAPJ_Cob", null,function(){
        guardarProcesoJudicialAPJ_Cob();
        $("#dialog-guardarProcesoJudicialAPJ_Cob").dialog("close");
    },null,"&#191; DESEA GUARDAR EL NUEVO PROCESO JUDICIAL?");
    crearDialogMensajeConfirmacion("#dialog-guardarEstadoProcesoJudicialAPJ_Cob", null,function(){
        actualizarEstadoProceso_APJ_Cob();
        $("#dialog-guardarEstadoProcesoJudicialAPJ_Cob").dialog("close");
    },null,"&#191; DESEA ACTUALIZAR EL ESTADO DEL PROCESO JUDICIAL?");
    $("#dialog-consultarRecibosProcesoJudicialAPJ_Cob").dialog({
        closeOnEscape : false,
        autoOpen: false, 
        height: 350, 
        width: 500, 
        resizable: false,       
        modal: true,
        title: "RECIBOS RELACIONADOS AL PROCESO",
        open : function (){
            
        },
        buttons: [
        {
            text:"CERRAR",
            click:function(){
                
                $(this).dialog('close');
                
            }
        }                        
        ]        
    });
//    crearDialogMensajeConfirmacion("#dialog-consultarRecibosProcesoJudicialAPJ_Cob", null,function(){
//        $("#dialog-consultarRecibosProcesoJudicialAPJ_Cob").dialog("close");
//    },null,"&#191; DESEA ACTUALIZAR EL ESTADO DEL PROCESO JUDICIAL?");
//    
    
    
}

function asignarEventosAPJ_Cob(){
    $("#btnRecargarAPJ_Cob").click(function(){
        cargaDinamicoComercial($("#idFlujoAPJ_Cob").val(),"recargar","#divPadreAPJ_Cob"); 
    });
    saltoSiguiente("#txtNumInscripcionAPJ_Cob","#btnBuscarAPJ_Cob",'num');
    $("#btnBuscarAPJ_Cob").click(function(){
        evaluarBusquedaProcesoAPJ_Cob();
    });
    $("#btnGuardarNuevoEstadoAPJ_Cob").click(function(){   
        verificar_actualizarEstadoProceso_APJ_Cob();
    });    
    $("#btnGuardarProcesoAPJ_Cob").click(function(){
        verificar_cuotas_generar_APJ_Cob();
    });
    $("#btnCerrarAPJ_Cob").click(function(){
        cerrarPestania();
    });
    $("#btnImprimirAPJ_Cob").click(function(){
        $.download('GenerarRep_Mac_Nota_CodigoNota.htm','filename=reporte&format=pdf&id_convenio='+ $("#txt_num_convenio2_APJ_Cob").val()+'&id_notas='+JSON.stringify(array_notas_r) ,"btnImprimirAPJ_Cob","mensajeAPJ_Cob");
    });
}

function evaluarBusquedaProcesoAPJ_Cob(){    
    
    var num_inscrip = $("#txtNumInscripcionAPJ_Cob").val();
    if(num_inscrip.length<1){
        limpiarDatosAPJ_Cob();
        setMensaje("#mensajeAPJ_Cob","INGRESE EL N&Uacute;MERO DE INSCRIPCION ", 3);
        $("#txtNumInscripcionAPJ_Cob").focus();
        
        return;
    }
    buscarProcesosAPJ_Cob();    
}
function verificar_actualizarEstadoProceso_APJ_Cob(){
    var verificar_APJ_Cob = [{
        id:"#txtIdEstadoProcesoJudicialAPJ_Cob" , 
        descripcion : "ID_ESTADO_PROCESO"
    },{
        id:"#txtComentarioSeguimientoAPJ_Cob" , 
        descripcion : "COMENTARIO_ESTADO"
    }];
    var mensaje = evaluarCamposVacios(verificar_APJ_Cob);
    if($.trim(mensaje).length!=0){
        $("#mensajeAPJ_Cob").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }else{
        $("#dialog-guardarEstadoProcesoJudicialAPJ_Cob").dialog("open");
        
    }
}

function verificar_cuotas_generar_APJ_Cob(){
    var verificar_datos_APJ_Cob = [{
        id:"#txtComentarioAPJ_Cob" , 
        descripcion : "COMENTARIO_PROCESO"
    }];
    var mensaje = evaluarCamposVacios(verificar_datos_APJ_Cob);
    if($.trim(mensaje).length!=0){
        $("#mensajeAPJ_Cob").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }else{
        if(eval($("#txt_monto_pendientes2APJ_Cob").val())<=0){
            setMensaje("#mensajeAPJ_Cob", "EL MONTO TOTAL DEBE SER MAYOR QUE CERO", 3);
//            $("#mensajeAPJ_Cob").html("<span class='lbFracaso'>EL MONTO TOTAL DEBE SER MAYOR QUE CERO</span>");  
        }else{
            $("#dialog-guardarProcesoJudicialAPJ_Cob").dialog("open");
        }
    }
}

function guardarProcesoJudicialAPJ_Cob(){
    ajaxGeneral("guardar_proceso_judicial.htm", {
        comentario:$("#txtComentarioAPJ_Cob").val(),
        codigo_recibos:getRecibosSeleccionadosAPJ_Cob(),
        num_inscripcion:$("#txtNumInscripcion2APJ_Cob").val(),
        id_tipo_documento:$("#txtIdTipoDocReprAPJ_Cob").val(),
        id_cliente:$("#txtIdClienteAPJ_Cob").val()
    }, function(){
        $("#btnGuardarProcesoAPJ_Cob").button("option","disabled",true);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#mensajeAPJ_Cob").html(msg);
                setTimeout(function(){
                    $("#txtNumInscripcionAPJ_Cob").val($("#txtNumInscripcion2APJ_Cob").val());
                    buscarProcesosAPJ_Cob();
                    $("#tabsRegistrarReclamoAPJ_Cob").tabs('select',1);
                }, T_NORMAL);
            }, 
            function(msg){
                $("#mensajeAPJ_Cob").html(msg);
            }, 
            function(msg){
                $("#mensajeAPJ_Cob").html(msg);
            });
        
    }, function(){}, function(){}, false);
}

function getRecibosSeleccionadosAPJ_Cob(){
    var dataTablaRecibosAPJ_Cob = new Array();
    dataTablaRecibosAPJ_Cob= eval($(tablaRecibosAPJ_Cob).getGridParam('data'));

    var array_recibos=new Array();
    var x=0;
    for(var i in dataTablaRecibosAPJ_Cob){
        if(dataTablaRecibosAPJ_Cob[i].select=="SI"){
            var obj={
                id_recibo:dataTablaRecibosAPJ_Cob[i].id_recibo
            }
            array_recibos[x++]=obj;
        }       
    }
    return JSON.stringify(array_recibos);
}
function actualizarEstadoProceso_APJ_Cob(){
    ajaxGeneral("actualizar_estado_proceso_judicial.htm", {
        id_proceso:$("#hdn_num_proceso_judicialAPJ_Cob").val(),
        id_estado:$("#txtIdEstadoProcesoJudicialAPJ_Cob").val(),
        comentario:$("#txtComentarioSeguimientoAPJ_Cob").val()
    }, function(){
        $("#btnGuardarNuevoEstadoAPJ_Cob").button("option","disabled",true);
    }, 
    function(datar){
        ejecutarSuccessDefault(datar,
            function(msg,datat){
                $("#mensajeAPJ_Cob").html(msg);
                
                setTimeout(function(){
                    editarProcesoAPJ_Cob($("#hdn_num_proceso_judicialAPJ_Cob").val());
                }, T_NORMAL);
                
                    
            }, function(msg){
                $("#mensajeAPJ_Cob").html(msg);
            }, function(msg){
                $("#mensajeAPJ_Cob").html(msg);
            })
        
        
    }, function(){}, function(){}, false)
}
function buscarProcesosAPJ_Cob(){
    var dataToSend = {
        num_inscripcion : $("#txtNumInscripcionAPJ_Cob").val()
    }
    ajaxGeneral("consultar_procesos_judiciales.htm", dataToSend, 
        function(){
            limpiarDatosAPJ_Cob();
            adcoui("#btnBuscarAPJ_Cob", false);      
            setMensaje("#mensajeAPJ_Cob","BUSCANDO", 1);
            $("#txtNumInscripcionAPJ_Cob").val("");
            $("#txt_cantidad_pendientesAPJ_Cob").val("0");
            $("#txt_monto_pendientes2APJ_Cob").val("0.00");
            
        },function(datar){
            ejecutarSuccessDefault(datar, function(mensaje, data){                
                var d = JSON.parse(data);
                llenarDatosAPJ_Cob(d);
                setMensaje("#mensajeAPJ_Cob",mensaje, 2);
                $("#txtComentarioAPJ_Cob").focus();
                $("#btnGuardarProcesoAPJ_Cob").button("option","disabled",false);
                
            }, function(mensaje){
                setMensaje("#mensajeAPJ_Cob",mensaje, 3); 
            },  function(mensaje){
                setMensaje("#mensajeAPJ_Cob",mensaje, 3); 
            });
        }, function(a,b,errorThrow){
            setMensaje("#mensajeAPJ_Cob",errorThrow, 3);
        }, function(){
            adcoui("#btnBuscarAPJ_Cob", true);
        });
}

function editarProcesoAPJ_Cob(id_proc){
    ajaxGeneral("consultar_seguimiento_procesos_judicial.htm", {
        id_proceso:id_proc
    }, function(){},
        function(datar){
            ejecutarSuccessDefault(datar, function(msg,datat){
                var dat=JSON.parse(datat);
                var listaSeguimientos=dat.data1;
                if(listaSeguimientos!=null){
                    for(var i in listaSeguimientos){
                        if(listaSeguimientos[i].id_estado_proceso=='4'){
                            listaSeguimientos[i].estado_proceso="<label style='color: red'>"+listaSeguimientos[i].estado_proceso+"</label>";
                        }
                    }
                }
                $(tablaSeguimientoProcesosAPJ_Cob).clearGridData();
                $(tablaSeguimientoProcesosAPJ_Cob).jqGrid('setGridParam',{
                    data: listaSeguimientos
                });
                $(tablaSeguimientoProcesosAPJ_Cob).trigger('reloadGrid');
                if(parseInt(dat.cant_estados)>0){
                    cargaDataAutoComp(dat.lista_estado, "#txtIdEstadoProcesoJudicialAPJ_Cob", "#txtDescEstadoProcesoJudicialAPJ_Cob");
                    $("#btnGuardarNuevoEstadoAPJ_Cob").button("option","disabled",false);
                    limpiar_bloquear_controlesEstadoSeguimiento(true,false);
                    setMensaje("#mensajeAPJ_Cob","DETALLE ENCONTRADO", 2); 
                }else{
                    setMensaje("#mensajeAPJ_Cob","EL PROCESO SE ENCUENTRA DE BAJA. NO SE PUEDE CAMBIAR DE ESTADO", 3); 
                    limpiar_bloquear_controlesEstadoSeguimiento(true,true);
                }
                $("#hdn_num_proceso_judicialAPJ_Cob").val(id_proc);
                $("#txt_nro_proceso2APJ_Cob").html(id_proc);
                
                
            }, function(msg){
                setMensaje("#mensajeAPJ_Cob",msg, 3); 
            },  function(msg){
                setMensaje("#mensajeAPJ_Cob",msg, 3); 
            })
        }, function(a,b,errorThrow){
            setMensaje("#mensajeAPJ_Cob",errorThrow, 3);
        }, function(){
            $('#tabsRegistrarReclamoAPJ_Cob').tabs({
                disabled: false
            });
            $("#tabsRegistrarReclamoAPJ_Cob").tabs('select',2);
            $("#txtIdEstadoProcesoJudicialAPJ_Cob").focus();
        
        },false);
    
    
}

function consultarRecibosRelacionadosProcesoAPJ_Cob(id_proc){
    ajaxGeneral("consultar_Recibos_Relacionados_Proceso.htm", {
        id_proceso:id_proc
    }, function(){},
        function(datar){
            ejecutarSuccessDefault(datar, function(msg,datat){
                var dat=JSON.parse(datat);
                $(tablaRecibosdelProcesoAPJ_Cob).clearGridData();
                $(tablaRecibosdelProcesoAPJ_Cob).jqGrid('setGridParam',{
                    data: dat
                });
                $(tablaRecibosdelProcesoAPJ_Cob).trigger('reloadGrid');
                $("#dialog-consultarRecibosProcesoJudicialAPJ_Cob").dialog("open");
                
                
            }, function(msg){
                setMensaje("#mensajeAPJ_Cob",msg, 3); 
            },  function(msg){
                setMensaje("#mensajeAPJ_Cob",msg, 3); 
            })
        }, function(a,b,errorThrow){
            setMensaje("#mensajeAPJ_Cob",errorThrow, 3);
        }, function(){
            
        
        },false);
}


function llenarDatosAPJ_Cob(data){
    
    $("#lblNumInscripcionAPJ_Cob").html(data.num_inscripcion);
    $("#lblCodCatastralAPJ_Cob").html(data.cod_catastral);
    $("#lblDireccionAPJ_Cob").html(data.direccion);
    $("#lblNombreAPJ_Cob").html(data.id_cliente+"-"+data.nombre);
    $("#txtComentarioAPJ_Cob").val();
    $("#txt_cantidad_procesosAPJ_Cob").html("("+data.cant_procesos+")");
    $("#txtIdTipoDocReprAPJ_Cob").val(data.id_tipo_doc);
    $("#txtIdClienteAPJ_Cob").val(data.id_cliente);
    $("#txtNumInscripcion2APJ_Cob").val(data.num_inscripcion);
    $('#tabsRegistrarReclamoAPJ_Cob').tabs({
        disabled: false
    });
    $('#tabsRegistrarReclamoAPJ_Cob').tabs({
        disabled: [2]
    });
    var listaProcesos =data.data1;
    if(listaProcesos!=null){
        for(var i in listaProcesos){
            listaProcesos[i].cantidad="<input type='button' class=btnTr name='btn_cantidad_"+listaProcesos[i].id_proceso+"_APJ_Cob' id='btn_cantidad_"+listaProcesos[i].id_proceso+"_APJ_Cob' value='"+listaProcesos[i].cantidad+"' onclick=consultarRecibosRelacionadosProcesoAPJ_Cob("+listaProcesos[i].id_proceso+");  />";
            listaProcesos[i].id_proceso="<input type='button' class=btnTr name='btn"+listaProcesos[i].id_proceso+"_APJ_Cob' id='btn"+listaProcesos[i].id_proceso+"_APJ_Cob' value='"+listaProcesos[i].id_proceso+"' onclick=editarProcesoAPJ_Cob(this.value);  />";
            
        } 
        $(tablaProcesosAPJ_Cob).clearGridData();
        $(tablaProcesosAPJ_Cob).jqGrid('setGridParam',{
            data: listaProcesos
        });
        $(tablaProcesosAPJ_Cob).trigger('reloadGrid');
    }
    var listaRecibos =data.data2;
    
    if(listaRecibos!=null){
                
        for(var i in listaRecibos){
            listaRecibos[i].id=listaRecibos[i].cod_recibo;
            listaRecibos[i].total_pendiente=eval(listaRecibos[i].total_pendiente).toFixed(2);
            if($.trim(listaRecibos[i].total_nota).length>0){
                listaRecibos[i].total_nota=eval(listaRecibos[i].total_nota).toFixed(2);
            }
                
            
            
            if(listaRecibos[i].id_estado=='1'||listaRecibos[i].id_estado=='5'||listaRecibos[i].id_estado=='6'){
                listaRecibos[i].estado="<label style='color: red'>"+listaRecibos[i].estado+"</label>";
                listaRecibos[i].select=!eval(listaRecibos[i].select)?"SI":"NO";
            }
            
            
        }   
        $("#listaRecibosAPJ_Cob").clearGridData();
        $("#listaRecibosAPJ_Cob").jqGrid('setGridParam',{
            data: listaRecibos
        });
        $("#listaRecibosAPJ_Cob").trigger('reloadGrid');
    
    }

}

function limpiarDatosAPJ_Cob(){    
    $("#tabsRegistrarReclamoAPJ_Cob").tabs('select',0);
    $('#tabsRegistrarReclamoAPJ_Cob').tabs({
        disabled: false
    });
    $('#tabsRegistrarReclamoAPJ_Cob').tabs({
        disabled: [2]
    });
    setMensaje("#mensajeAPJ_Cob","", 1);
    $("#lblNumInscripcionAPJ_Cob").html("");
//    $("#lblNumConvenioAPJ_Cob").html("");
//    $("#lblFechaConvenioAPJ_Cob").html("");
//    $("#lblFFinanciamientoAPJ_Cob").html("");
//    $("#lblNumCuotasAPJ_Cob").html("");    
    $("#lblNombreAPJ_Cob").html("");
    $("#lblCodCatastralAPJ_Cob").html("");
    $("#lblDocumentoAPJ_Cob").html("");
    $("#lblDireccionAPJ_Cob").html("");    
    $("#txtTotalAPJ_Cob").val("");
    $("#txtSaldoPendienteAPJ_Cob").val("");    
    $(tablaRecibosAPJ_Cob).clearGridData();
    $(tablaRecibosAPJ_Cob).trigger('reloadGrid');
    $(tablaProcesosAPJ_Cob).clearGridData();
    $(tablaProcesosAPJ_Cob).trigger('reloadGrid');
    $(tablaSeguimientoProcesosAPJ_Cob).clearGridData();
    $(tablaSeguimientoProcesosAPJ_Cob).trigger('reloadGrid');
    $("#txtIdEstadoProcesoJudicialAPJ_Cob").val("");
    $("#txtDescEstadoProcesoJudicialAPJ_Cob").val("");
    $("#txtComentarioSeguimientoAPJ_Cob").val("");
    $("#txt_cantidad_procesosAPJ_Cob").html("");
    $("#btnGuardarProcesoAPJ_Cob").button("option","disabled",true);
    $("#txtComentarioAPJ_Cob").val("");
    
}
function limpiar_bloquear_controlesEstadoSeguimiento(boo_limpiar,boo_bloquear){
    if(boo_limpiar){
        $("#txtIdEstadoProcesoJudicialAPJ_Cob").val("");
        $("#txtDescEstadoProcesoJudicialAPJ_Cob").val("");
        $("#txtComentarioSeguimientoAPJ_Cob").val("");
    }
    $("#txtIdEstadoProcesoJudicialAPJ_Cob").attr("readonly", boo_bloquear);
    $("#txtComentarioSeguimientoAPJ_Cob").attr("readonly", boo_bloquear);
    $("#btnGuardarNuevoEstadoAPJ_Cob").button("option","disabled",boo_bloquear);
    
}

function iniciarAPJ_Cob(){
    
}


function actualizarMontoAPJ_Cob(){
    
    var montoTotal = 0.00;
    var listaRecibos = $(tablaRecibosAPJ_Cob).getGridParam('data');
    var cantSel = 0;
    
    for(var i in listaRecibos){
        if(listaRecibos[i].select=="SI"){
            if ($.trim(listaRecibos[i].cod_nota).length != 0) {
                montoTotal = parseFloat(montoTotal) + (parseFloat(listaRecibos[i].total_pendiente) - parseFloat(listaRecibos[i].total_nota));
            }else{
                montoTotal = parseFloat(montoTotal)+parseFloat(listaRecibos[i].total_pendiente);
            }
            cantSel++;
        }
    }    
    montoTotal = Number(montoTotal).toFixed(2);
    $("#txt_monto_pendientes2APJ_Cob").val(montoTotal);
    $("#txt_cantidad_pendientesAPJ_Cob").val(cantSel);
    
}

function crearTablaRecibosAPJ_Cob(){  
    
    var c = ['id','Periodo','Id.Recibo','Cod.Rrecibo','Monto(S/)','IdEstado','Estado','Fec.Vencimiento','CodNota','Monto_Nota(S/)','&iquest;Select?'];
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
        name:'periodo',
        index:'periodo',
        width:1, 
        align:'center', 
        sortable:false
    },{
        name:'id_recibo',
        index:'id_recibo', 
        width:3, 
        align:'center',
        hidden:true
    },{
        name:'cod_recibo',
        index:'cod_recibo', 
        width:3, 
        sorttype:"int",
        align:'center'
    },
    {
        name:'total_pendiente', 
        index:'total_pendiente',
        width:2,
        sorttype:"int",
        align:'center', 
        sortable:false
    },
    {
        name:'id_estado',
        index:'id_estado',
        width:3, 
        align:'center', 
        sortable:false,
        hidden:true
    },
    {
        name:'estado',
        index:'estado',
        width:2, 
        align:'center', 
        sortable:false
    },
    {
        name:'fec_vencimiento',
        index:'fec_vencimiento',
        width:2, 
        align:'center', 
        sortable:false
    },
    {
        name:'cod_nota',
        index:'cod_nota',
        width:3, 
        align:'center', 
        sortable:false
    },
    {
        name:'total_nota',
        index:'total_nota',
        width:2, 
        align:'center', 
        sortable:false
    },
    {
        name:'select',
        index:'select',
        width:1, 
        align:'center',
        editable:true, 
        sortable:false,
        edittype:"checkbox", 
        editoptions: {
            value:"SI:NO",
            dataEvents:[dataEventsChkJqgrid(tablaRecibosAPJ_Cob,{
                'id':'0',
                'periodo':'',
                'cod_recibo':'',
                'total_pendiente':'',
                'id_estado':'',
                'estado':'',
                'fec_vencimiento':'',
                'select':''
            }, function(){
                actualizarMontoAPJ_Cob();
            })]
        }
    }
    
  
    ];
    var data = [];
    var lastSel;
    jQuery(tablaRecibosAPJ_Cob).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: '200px',
        width:650,
        rowNum:100000,
        scrollrows : true,
        //        rownumbers: true,
        colNames:c,
        // scrollrows : true,
        colModel:cm,
        pager: "#plistaRecibosAPJ_Cob",
        viewrecords: true,
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery(tablaRecibosAPJ_Cob).saveRow(lastSel,true,'clientArray');   
                jQuery(tablaRecibosAPJ_Cob).editRow(id,true);
            }  
            lastSel=id;
        },
        // shrinkToFit:false,
        pgbuttons: false,
        forceFit:false,
        pgtext: null,
        modal: false,
        caption:"LISTADO DE RECIBOS PENDIENTES",
        groupingView : {
            groupField : ['numAuto']
        }
    
    });         
    
    $.addBtnImprimir(tablaRecibosAPJ_Cob);
}


function crearTablaProcesosAPJ_Cob(){  
    
    var c = ['id','id_estado','Estado','Fec.Registro','Comentario','monto','cant_recibos'];
    var cm = [
    {
        name:'id_proceso',
        index:'id_proceso', 
        width:1, 
        align:'center', 
        sortable:false,
        key:true
    },{
        name:'id_estado_proceso',
        index:'id_estado_proceso',
        width:1, 
        align:'center', 
        sortable:false,
        hidden:true
    },{
        name:'estado_proceso',
        index:'estado_proceso',
        width:2, 
        align:'center', 
        sortable:false
    },{
        name:'fec_registro',
        index:'fec_registro', 
        width:1, 
        align:'center'
    },
    {
        name:'comentario', 
        index:'comentario',
        width:4,
        sorttype:"int",
        align:'center', 
        sortable:false
    },
    {
        name:'monto_total', 
        index:'monto_total',
        width:2,
        align:'center', 
        sortable:false
    },
    {
        name:'cantidad', 
        index:'cantidad',
        width:2,
        sorttype:"int",
        align:'center', 
        sortable:false
    }
  
    ];
    var data = [];
  
    jQuery(tablaProcesosAPJ_Cob).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: '150px',
        width:650,
        rowNum:100000,
        colNames:c,
        colModel:cm,
        pager: "#plistaProcesosAPJ_Cob",
        viewrecords: true,
        sortname: 'fecha',
        caption:"LISTADO DE PROCESOS",
        groupingView : {
            groupField : ['id_proceso']
        }
    
    });         
    
    $.addBtnImprimir(tablaProcesosAPJ_Cob);
}



function crearTablaSeguimientoProcesosAPJ_Cob(){  
    
    var c = ['N&deg; Seguimiento','Fecha','id_Estado','Estado','Comentario'];
    var cm = [
    {
        name:'nro_seguimiento',
        index:'nro_seguimiento', 
        width:1, 
        align:'center', 
        sortable:true,
        sorttype:"int",
        key:true
    },{
        name:'fecha',
        index:'fecha',
        width:1, 
        align:'center', 
        sortable:false,
        hidden:true
    },{
        name:'id_estado_proceso',
        index:'id_estado_proceso',
        width:2, 
        align:'center', 
        sortable:false,
        hidden:true
    },{
        name:'estado_proceso',
        index:'estado_proceso',
        width:2, 
        align:'center', 
        sortable:false
    },{
        name:'comentario',
        index:'comentario', 
        width:3, 
        align:'center'
    }  
    ];
    var data = [];
  
    jQuery(tablaSeguimientoProcesosAPJ_Cob).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: '100px',
        width:500,
        rowNum:100000,
        colNames:c,
        colModel:cm,
        pager: "#plistaSeguimientoProcesosAPJ_Cob",
        viewrecords: true,
        sortname: 'fecha',
        sortorder:'desc',
        caption:"Seguimiento del Proceso",
        groupingView : {
            groupField : ['id_proceso']
        }
    
    });         
    
    
}


function crearTablaRecibosRelacionadosProcesosAPJ_Cob(){  
    
    var c = ['id','Periodo','Cod_Recibo','Monto Recibo(S/)','Cod_Nota','Monto_Nota(S/)'];
    var cm = [
    {
        name:'id',
        index:'id', 
        width:1, 
        align:'center', 
        sortable:true,
        sorttype:"int",
        key:true,
        hidden:true
    },{
        name:'periodo',
        index:'periodo',
        width:1, 
        align:'center', 
        sortable:false
    },{
        name:'cod_recibo',
        index:'cod_recibo',
        width:2, 
        align:'center', 
        sortable:false
    },{
        name:'monto_recibo',
        index:'monto_recibo', 
        width:3, 
        align:'center'
    } ,
    {
        name:'cod_nota',
        index:'cod_nota',
        width:2, 
        align:'center', 
        sortable:false
    },{
        name:'monto_nota',
        index:'monto_nota', 
        width:3, 
        align:'center'
    } 
    ];
    var data = [];
  
    jQuery(tablaRecibosdelProcesoAPJ_Cob).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: '100px',
        width:400,
        rowNum:100000,
        colNames:c,
        colModel:cm,
        pager: "#plistaRecibosdelProcesosAPJ_Cob",
        viewrecords: true,
        sortname: 'fecha',
        sortorder:'desc',
        caption:"Recibos Relacionados al Proceso",
        groupingView : {
            groupField : ['id_proceso']
        }
    
    });         
    
    
}