var globalProblemaAtender = null;
function inicializar_Mac_derivarProblemas(listaTipoAreaSolicitud, fechaActual){
    $("#rowEstablecimientoDP_Mac").hide();
    
    saltoSiguiente("#txtNumProblemaBuscarDP_Mac", "#btnBuscarProblemaDP_Mac", 'num');
    saltoSiguiente("#txtTareaAreaActualDP_Mac", "#txtfechaTareaRealizadaDP_Mac");
    saltoSiguiente("#txtfechaTareaRealizadaDP_Mac", "#txtIdAreaSiguienteDP_Mac");
    saltoSiguiente("#txtIdAreaSiguienteDP_Mac", "#txtTareaAreaSiguienteDP_Mac");
    saltoSiguiente("#txtTareaAreaSiguienteDP_Mac", "#btnAtenderProblemaDP_Mac");
    buscaEscogeDocumento({
        input:"#txtNumProblemaBuscarDP_Mac",
        btn:"#btnBuscarProblemaDP_Mac",
        tipo:TIPO_DOC_BED.PROBLEMA
    });   
    
    var area=$("#hddIdAreaDP_Mac").val();
    limitarCajaTexto("#txtTareaAreaActualDP_Mac", 100);
    limitarCajaTexto("#txtTareaAreaSiguienteDP_Mac", 100);
    $("#txtNumProblemaBuscarDP_Mac").focus();
    setNoComillasJQ("#txtTareaAreaActualDP_Mac");
    setNoComillasJQ("#txtTareaAreaSiguienteDP_Mac");
    $("#btnAtenderProblemaDP_Mac").button();
    estilizaBoton("#btnAtenderProblemaDP_Mac", BTN.ATENDER_ENVIAR);
    $("#btnBuscarProblemaDP_Mac").button();
    estilizaBoton("#btnBuscarProblemaDP_Mac", BTN.BUSCAR);  
    $("#btnNuevoProblemaDP_Mac").button();
    estilizaBoton("#btnNuevoProblemaDP_Mac", BTN.NUEVO);  
    $("#txtfechaTareaRealizadaDP_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual
    });
    deshabilitarDP_Mac(true);
    cargarListaAreaDP_Mac(area, listaTipoAreaSolicitud);
    
    crearDialogMensajeConfirmacion("#dialog-NuevoProblemaDP_Mac" , null, 
        function(){
            cargaDinamicoComercial($("#idFlujoDP_Mac").val(), "nuevaAtencion", "#divDerivarProblemas",{
                idArea: $("#hddIdAreaDP_Mac").val()
            });
        }, null, "&#191; DESEA INGRESAR UN NUEVA PROBLEMA?");

    crearDialogMensajeConfirmacion("#dialog-AtenderProblemaDP_Mac" , null, 
        function(){
            derivarProblema();
        }, null, "&#191; Est&aacute; Seguro de derivar problema ?");
        
    deshabilitarDatosDP_Mac(true);        
        
    $("#btnNuevoProblemaDP_Mac").click(function(){
        $("#dialog-NuevoProblemaDP_Mac").dialog("open");
    }) ;
    
    $("#btnAtenderProblemaDP_Mac").click(function (){
        $("#mensajeDP_Mac").text("");
        var comp_atenderSolicitud = [
        {
            id:"#txtTareaAreaActualDP_Mac",
            descripcion:"TAREA_REALIZADA"
        },
        {
            id:"#txtfechaTareaRealizadaDP_Mac",
            descripcion:"FECHA_DE_TAREA_REALIZADA"
        },
        {
            id:"#txtIdAreaSiguienteDP_Mac",
            descripcion:"&Aacute;REA_DERIVACI&Oacute;N"
        },

        {
            id:"#txtTareaAreaSiguienteDP_Mac",
            descripcion:"TAREA_A_REALIZAR"
        },
        ];
        var mensaje = evaluarCamposVacios(comp_atenderSolicitud);
            
        if($.trim(mensaje).length!=0)
            $("#mensajeDP_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
        else{
            var areaDestino=$.trim($("#txtIdAreaSiguienteDP_Mac").val());                
            if(areaDestino==$.trim( $("#hddIdAreaDP_Mac").val())){
                $("#mensajeDP_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
                $("txtIdAreaSiguienteDP_Mac").focus();
            }else{
                $("#mensajeDP_Mac").html("");
                $("#dialog-AtenderProblemaDP_Mac" ).dialog("open");
            }             
        }                
    });
    $("#btnBuscarProblemaDP_Mac").click(function(){        
        $("#mensajeDP_Mac").text("");
        limpiarDP_Mac();
        if($("#txtNumProblemaBuscarDP_Mac").val()!=''){
            funcion_ajax_carga_datos_problema($("#txtNumProblemaBuscarDP_Mac").val(), $("#hddIdAreaDP_Mac").val());
        }
        else{
            $("#mensajeDP_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de PROBLEMA</span>"); 
            $("#txtNumProblemaBuscarDP_Mac").focus();
        }        
    });
    
    if(globalProblemaAtender!==undefined && globalProblemaAtender!=null && globalProblemaAtender!=''){
        $("#txtNumProblemaBuscarDP_Mac").val(globalProblemaAtender);
        setTimeout(function(){
            $("#btnBuscarProblemaDP_Mac").click()
        },T_SMALL);
        globalProblemaAtender='';
    }
}

function funcion_ajax_carga_datos_problema(numProblema,idArea)
{
    if($.trim(numProblema).length===0) return;
    ajaxGeneral( "buscarDatosProblemaParaDerivar.htm", {
        numProblema:numProblema,
        idArea:idArea
    }, function(){
        $("#btnBuscarProblemaDP_Mac").blur();
        setMensaje("#mensajeDP_Mac","BUSCANDO...",1);                    
        $("#btnBuscarProblemaDP_Mac").button("option","disabled",true);
        $("#rowEstablecimientoDP_Mac").hide();
        deshabilitarDP_Mac(true);        
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                var datare = JSON.parse(datar);
                $("#mensajeDP_Mac").html(mensaje);
                $("#txtNumProblemaDP_Mac").val(numProblema);
                $("#codCatastralDP_Mac").val(datare.codCatastral);
                $("#nomClienteDP_Mac").val(datare.nombreCliente);
                $("#desProblemaDP_Mac").val(datare.desReclamo);
                $("#direccionDP_Mac").val(datare.direccion);                 
                deshabilitarDP_Mac(false);                                            
                $("#btnBuscarProblemaDP_Mac").button("option","disabled",false);
                $("#txtTareaAreaActualDP_Mac").focus();   
            }, function(mensaje){
                $("#mensajeDP_Mac").html(mensaje);
                $("#txtNumProblemaBuscarDP_Mac").focus();
                $("#btnBuscarProblemaDP_Mac").button("option","disabled",false);
            }, function(mensaje){
                $("#mensajeDP_Mac").html(mensaje);
                $("#btnBuscarProblemaDP_Mac").button("option","disabled",false);
            });
    },   
    function(){
        $("#btnBuscarProblemaDP_Mac").button('option','disabled',false);
    }, 
    function(){
        $("#btnBuscarProblemaDP_Mac").button('option','disabled',false);
    });    
}

function cargarListaAreaDP_Mac(area, listaTipoAreaSolicitud){
//    console.log("areas: " + listaTipoAreaSolicitud.toString());
//    imprimirConsolaElementosListaTipoOT(listaTipoAreaSolicitud);
    var dataTipoAreaSolicitud = listaTipoAreaSolicitud;
    var listaTipoAreaSolicitudObject = [];
    if(  area != "1" ){
        for(var i in dataTipoAreaSolicitud) if(dataTipoAreaSolicitud[i].id != "0") listaTipoAreaSolicitudObject.push(dataTipoAreaSolicitud[i]);                    
    } else listaTipoAreaSolicitudObject = dataTipoAreaSolicitud;    
    cargaDataAutoComp(listaTipoAreaSolicitudObject,"#txtIdAreaSiguienteDP_Mac","#txtDescAreaSiguienteDP_Mac","#txtTareaAreaSiguienteDP_Mac");     
}

function derivarProblema(){
    var data = {
        numProblema : $("#txtNumProblemaDP_Mac").val(),
        fechaTareaRealizada : $("#txtfechaTareaRealizadaDP_Mac").val(),
        idAreaActual : $("#hddIdAreaDP_Mac").val(),
        tareaAreaActual : $("#txtTareaAreaActualDP_Mac").val(),
        idAreaSiguiente : $("#txtIdAreaSiguienteDP_Mac").val(),
        tareaAreaSiguiente : $("#txtTareaAreaSiguienteDP_Mac").val()        
    };
    ajaxGeneral("derivarProblema.htm", data, function(){              
        adcoui("#btnAtenderProblemaDP_Mac",false);
        adcoui("#btnBuscarProblemaDP_Mac",false);
        setMensaje("#mensajeDP_Mac", "ATENDIENDO PROBLEMA...",1);    
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){                                     
            $("#mensajeDP_Mac").html(msg);
            $("#btnAtenderProblemaDP_Mac").button("option","disabled",true); 
            $("#btnBuscarProblemaDP_Mac").button("option","disabled",true); 
            $("#txtNumProblemaBuscarDP_Mac").attr("disabled",true);           
        }, function(msg){
            setMensaje("#mensajeDP_Mac", msg,3);
            adcoui("#btnAtenderProblemaDP_Mac",true);
        }, function(msg){
            setMensaje("#mensajeDP_Mac", msg,3);
            adcoui("#btnAtenderProblemaDP_Mac",true);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        setMensaje("#mensajeDP_Mac", errorThrown,4);        
        adcoui("#btnAtenderProblemaDP_Mac",true);
        adcoui("#btnBuscarProblemaDP_Mac",true);
    }, function(){
        $("#btnNuevoProblemaDP_Mac").focus();
    });
}


function deshabilitarDP_Mac(valor){
    $("#txtfechaTareaRealizadaDP_Mac").attr("disabled", valor); 
    $("#txtTareaAreaActualDP_Mac").attr("disabled", valor); 
    $("#txtIdAreaSiguienteDP_Mac").attr("disabled", valor); 
    $("#txtTareaAreaSiguienteDP_Mac").attr("disabled", valor); 
    $("#txtfechaTareaRealizadaDP_Mac").attr("disabled", valor); 
    $("#btnAtenderProblemaDP_Mac").button("option","disabled", valor);
    $("#btnNuevoProblemaDP_Mac").button("option","disabled", valor);
}
function deshabilitarDatosDP_Mac(valor){
    $("#txtNumProblemaDP_Mac").attr("disabled", valor); 
    $("#codCatastralDP_Mac").attr("disabled", valor); 
    $("#nomClienteDP_Mac").attr("disabled", valor); 
    $("#desProblemaDP_Mac").attr("disabled", valor); 
    $("#direccionDP_Mac").attr("disabled", valor); 
}

function limpiarDP_Mac() {
    $("#divDataDP_Mac input").val("");    
    $("#txtfechaTareaRealizadaDP_Mac").val(""); 
    $("#txtTareaAreaActualDP_Mac").val(""); 
    $("#txtIdAreaSiguienteDP_Mac").val(""); 
    $("#txtDescAreaSiguienteDP_Mac").val(""); 
    $("#txtTareaAreaSiguienteDP_Mac").val(""); 
    $("#txtfechaTareaRealizadaDP_Mac").val(""); 
}