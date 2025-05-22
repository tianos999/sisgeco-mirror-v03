var globalProblemaAtender = null;
function inicializar_Mac_atenderProblema(listaTipoAreaSolicitud, fechaActual){
    $("#rowEstablecimientoAPR_Mac").hide();
    
    saltoSiguiente("#txtNumProblemaBuscarAPR_Mac", "#btnBuscarProblemaAPR_Mac", 'num');
    saltoSiguiente("#txtTareaAreaActualAPR_Mac", "#txtfechaTareaRealizadaAPR_Mac");
    saltoSiguiente("#txtfechaTareaRealizadaAPR_Mac", "#txtIdAreaSiguienteAPR_Mac");
    saltoSiguiente("#txtIdAreaSiguienteAPR_Mac", "#txtTareaAreaSiguienteAPR_Mac");
    saltoSiguiente("#txtTareaAreaSiguienteAPR_Mac", "#btnAtenderProblemaAPR_Mac");
    buscaEscogeDocumento({
        input:"#txtNumProblemaBuscarAPR_Mac",
        btn:"#btnBuscarProblemaAPR_Mac",
        tipo:TIPO_DOC_BED.PROBLEMA
    });   
    
    var area=$("#hddIdAreaAPR_Mac").val();
    limitarCajaTexto("#txtTareaAreaActualAPR_Mac", 100);
    limitarCajaTexto("#txtTareaAreaSiguienteAPR_Mac", 100);
    $("#txtNumProblemaBuscarAPR_Mac").focus();
    setNoComillasJQ("#txtTareaAreaActualAPR_Mac");
    setNoComillasJQ("#txtTareaAreaSiguienteAPR_Mac");
    $("#btnAtenderProblemaAPR_Mac").button();
    estilizaBoton("#btnAtenderProblemaAPR_Mac", BTN.ATENDER_ENVIAR);
    $("#btnBuscarProblemaAPR_Mac").button();
    estilizaBoton("#btnBuscarProblemaAPR_Mac", BTN.BUSCAR);  
    $("#btnNuevoProblemaAPR_Mac").button();
    estilizaBoton("#btnNuevoProblemaAPR_Mac", BTN.NUEVO);  
    $("#txtfechaTareaRealizadaAPR_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual
    });
    deshabilitarAPR_Mac(true);
    cargarListaAreaAPR_Mac(area, listaTipoAreaSolicitud);
    
    crearDialogMensajeConfirmacion("#dialog-NuevoProblemaAPR_Mac" , null, 
        function(){
            cargaDinamicoComercial($("#idFlujoAPR_Mac").val(), "nuevaAtencion", "#divPadreAR_Fac",{
                idArea: $("#hddIdAreaAPR_Mac").val()
            });
        }, null, "&#191; DESEA INGRESAR UN NUEVA PROBLEMA?");

    crearDialogMensajeConfirmacion("#dialog-AtenderProblemaAPR_Mac" , null, 
        function(){
            atenderProblema();
        }, null, "&#191; Est&aacute; Seguro de derivar problema ?");
        
    deshabilitarDatosAPR_Mac(true);        
        
    $("#btnNuevoProblemaAPR_Mac").click(function(){
        $("#dialog-NuevoProblemaAPR_Mac").dialog("open");
    }) ;
    
    $("#btnAtenderProblemaAPR_Mac").click(function (){
        $("#mensajeAPR_Mac").text("");
        var comp_atenderSolicitud = [
        {
            id:"#txtTareaAreaActualAPR_Mac",
            descripcion:"TAREA_REALIZADA"
        },
        {
            id:"#txtfechaTareaRealizadaAPR_Mac",
            descripcion:"FECHA_DE_TAREA_REALIZADA"
        },
        {
            id:"#txtIdAreaSiguienteAPR_Mac",
            descripcion:"&Aacute;REA_DERIVACI&Oacute;N"
        },

        {
            id:"#txtTareaAreaSiguienteAPR_Mac",
            descripcion:"TAREA_A_REALIZAR"
        },
        ];
        var mensaje = evaluarCamposVacios(comp_atenderSolicitud);
            
        if($.trim(mensaje).length!=0)
            $("#mensajeAPR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
        else{
            var areaDestino=$.trim($("#txtIdAreaSiguienteAPR_Mac").val());                
            if(areaDestino==$.trim( $("#hddIdAreaAPR_Mac").val())){
                $("#mensajeAPR_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
                $("txtIdAreaSiguienteAPR_Mac").focus();
            }else{
                $("#mensajeAPR_Mac").html("");
                $("#dialog-AtenderProblemaAPR_Mac" ).dialog("open");
            }             
        }                
    });
    $("#btnBuscarProblemaAPR_Mac").click(function(){        
        $("#mensajeAPR_Mac").text("");
        limpiarAPR_Mac();
        if($("#txtNumProblemaBuscarAPR_Mac").val()!=''){
            funcion_ajax_carga_datos_problema($("#txtNumProblemaBuscarAPR_Mac").val(), $("#hddIdAreaAPR_Mac").val());
        }
        else{
            $("#mensajeAPR_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de PROBLEMA</span>"); 
            $("#txtNumProblemaBuscarAPR_Mac").focus();
        }        
    });
    
    if(globalProblemaAtender!==undefined && globalProblemaAtender!=null && globalProblemaAtender!=''){
        $("#txtNumProblemaBuscarAPR_Mac").val(globalProblemaAtender);
        setTimeout(function(){
            $("#btnBuscarProblemaAPR_Mac").click()
        },T_SMALL);
        globalProblemaAtender='';
    }
}

function funcion_ajax_carga_datos_problema(numProblema,idArea)
{
    if($.trim(numProblema).length===0) return;
    ajaxGeneral( "buscarDatosProblemaAtencion.htm", {
        numProblema:numProblema,
        idArea:idArea
    }, function(){
        $("#btnBuscarProblemaAPR_Mac").blur();
        setMensaje("#mensajeAPR_Mac","BUSCANDO...",1);                    
        $("#btnBuscarProblemaAPR_Mac").button("option","disabled",true);
        $("#rowEstablecimientoAPR_Mac").hide();
        deshabilitarAPR_Mac(true);        
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                var datare = JSON.parse(datar);
                $("#mensajeAPR_Mac").html(mensaje);
                $("#txtNumProblemaAPR_Mac").val(numProblema);
                $("#codCatastralAPR_Mac").val(datare.codCatastral);
                $("#nomClienteAPR_Mac").val(datare.nombreCliente);
                $("#desProblemaAPR_Mac").val(datare.desReclamo);
                $("#direccionAPR_Mac").val(datare.direccion);                 
                deshabilitarAPR_Mac(false);                                            
                $("#btnBuscarProblemaAPR_Mac").button("option","disabled",false);
                $("#txtTareaAreaActualAPR_Mac").focus();   
            }, function(mensaje){
                $("#mensajeAPR_Mac").html(mensaje);
                $("#txtNumProblemaBuscarAPR_Mac").focus();
                $("#btnBuscarProblemaAPR_Mac").button("option","disabled",false);
            }, function(mensaje){
                $("#mensajeAPR_Mac").html(mensaje);
                $("#btnBuscarProblemaAPR_Mac").button("option","disabled",false);
            });
    },   
    function(){
        $("#btnBuscarProblemaAPR_Mac").button('option','disabled',false);
    }, 
    function(){
        $("#btnBuscarProblemaAPR_Mac").button('option','disabled',false);
    });    
}

function cargarListaAreaAPR_Mac(area, listaTipoAreaSolicitud){
    var dataTipoAreaSolicitud = listaTipoAreaSolicitud;
    var listaTipoAreaSolicitudObject = [];
    if(  area != "1" )
        for(var i in dataTipoAreaSolicitud) if(dataTipoAreaSolicitud[i].id != "0") listaTipoAreaSolicitudObject.push(dataTipoAreaSolicitud[i]);        
    else listaTipoAreaSolicitudObject = dataTipoAreaSolicitud;    
    cargaDataAutoComp(listaTipoAreaSolicitudObject,"#txtIdAreaSiguienteAPR_Mac","#txtDescAreaSiguienteAPR_Mac","#txtTareaAreaSiguienteAPR_Mac");     
}

function atenderProblema(){
    var data = {
        numProblema : $("#txtNumProblemaAPR_Mac").val(),
        fechaTareaRealizada : $("#txtfechaTareaRealizadaAPR_Mac").val(),
        idAreaActual : $("#hddIdAreaAPR_Mac").val(),
        tareaAreaActual : $("#txtTareaAreaActualAPR_Mac").val(),
        idAreaSiguiente : $("#txtIdAreaSiguienteAPR_Mac").val(),
        tareaAreaSiguiente : $("#txtTareaAreaSiguienteAPR_Mac").val()        
    };
    ajaxGeneral("atenderProblema.htm", data, function(){              
        adcoui("#btnAtenderProblemaAPR_Mac",false);
        adcoui("#btnBuscarProblemaAPR_Mac",false);
        setMensaje("#mensajeAPR_Mac", "ATENDIENDO PROBLEMA...",1);    
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){                                     
            $("#mensajeAPR_Mac").html(msg);
            $("#btnAtenderProblemaAPR_Mac").button("option","disabled",true); 
            $("#btnBuscarProblemaAPR_Mac").button("option","disabled",true); 
            $("#txtNumProblemaBuscarAPR_Mac").attr("disabled",true);           
        }, function(msg){
            setMensaje("#mensajeAPR_Mac", msg,3);
            adcoui("#btnAtenderProblemaAPR_Mac",true);
        }, function(msg){
            setMensaje("#mensajeAPR_Mac", msg,3);
            adcoui("#btnAtenderProblemaAPR_Mac",true);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        setMensaje("#mensajeAPR_Mac", errorThrown,4);        
        adcoui("#btnAtenderProblemaAPR_Mac",true);
        adcoui("#btnBuscarProblemaAPR_Mac",true);
    }, function(){
        $("#btnNuevoProblemaAPR_Mac").focus();
    });
}


function deshabilitarAPR_Mac(valor){
    $("#txtfechaTareaRealizadaAPR_Mac").attr("disabled", valor); 
    $("#txtTareaAreaActualAPR_Mac").attr("disabled", valor); 
    $("#txtIdAreaSiguienteAPR_Mac").attr("disabled", valor); 
    $("#txtTareaAreaSiguienteAPR_Mac").attr("disabled", valor); 
    $("#txtfechaTareaRealizadaAPR_Mac").attr("disabled", valor); 
    $("#btnAtenderProblemaAPR_Mac").button("option","disabled", valor);
    $("#btnNuevoProblemaAPR_Mac").button("option","disabled", valor);
}
function deshabilitarDatosAPR_Mac(valor){
    $("#txtNumProblemaAPR_Mac").attr("disabled", valor); 
    $("#codCatastralAPR_Mac").attr("disabled", valor); 
    $("#nomClienteAPR_Mac").attr("disabled", valor); 
    $("#desProblemaAPR_Mac").attr("disabled", valor); 
    $("#direccionAPR_Mac").attr("disabled", valor); 
}

function limpiarAPR_Mac() {
    $("#divDataAPR_Mac input").val("");    
    $("#txtfechaTareaRealizadaAPR_Mac").val(""); 
    $("#txtTareaAreaActualAPR_Mac").val(""); 
    $("#txtIdAreaSiguienteAPR_Mac").val(""); 
    $("#txtDescAreaSiguienteAPR_Mac").val(""); 
    $("#txtTareaAreaSiguienteAPR_Mac").val(""); 
    $("#txtfechaTareaRealizadaAPR_Mac").val(""); 
}