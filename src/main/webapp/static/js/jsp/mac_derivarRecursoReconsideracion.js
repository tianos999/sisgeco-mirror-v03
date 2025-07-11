var globalReconsideracionAtender = null;
function inicializar_Mac_derivarRecursoReconsideracion(listaTipoAreaSolicitud, fechaActual){
    $("#rowEstablecimientoARR_Mac").hide();
    
    saltoSiguiente("#txtNumReconsideracionBuscarARR_Mac", "#btnBuscarReconsideracionARR_Mac", 'num');
    saltoSiguiente("#txtTareaAreaActualARR_Mac", "#txtfechaTareaRealizadaARR_Mac");
    saltoSiguiente("#txtfechaTareaRealizadaARR_Mac", "#txtIdAreaSiguienteARR_Mac");
    saltoSiguiente("#txtIdAreaSiguienteARR_Mac", "#txtTareaAreaSiguienteARR_Mac");
    saltoSiguiente("#txtTareaAreaSiguienteARR_Mac", "#btnAtenderReconsideracionARR_Mac");
    
    buscaEscogeDocumento({
        input:"#txtNumReconsideracionBuscarARR_Mac",
        btn:"#btnBuscarReconsideracionARR_Mac",
        tipo:TIPO_DOC_BED.RECONSIDERACION
    });
    
    var area=$("#hddIdAreaARR_Mac").val();
    limitarCajaTexto("#txtTareaAreaActualARR_Mac", 100);
    limitarCajaTexto("#txtTareaAreaSiguienteARR_Mac", 100);
    $("#txtNumReconsideracionBuscarARR_Mac").focus();
    setNoComillasJQ("#txtTareaAreaActualARR_Mac");
    setNoComillasJQ("#txtTareaAreaSiguienteARR_Mac");
    $("#btnAtenderReconsideracionARR_Mac").button();
    estilizaBoton("#btnAtenderReconsideracionARR_Mac", BTN.ATENDER_ENVIAR);
    $("#btnBuscarReconsideracionARR_Mac").button();
    estilizaBoton("#btnBuscarReconsideracionARR_Mac", BTN.BUSCAR);  
    $("#btnNuevoReconsideracionARR_Mac").button();
    estilizaBoton("#btnNuevoReconsideracionARR_Mac", BTN.NUEVO);  
    $("#txtfechaTareaRealizadaARR_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual
    });
    deshabilitarARR_Mac(true);
    cargarListaAreaARR_Mac(area, listaTipoAreaSolicitud);
    
    crearDialogMensajeConfirmacion("#dialog-NuevoReconsideracionARR_Mac" , null, 
        function(){
            cargaDinamicoComercial($("#idFlujoARR_Mac").val(), "nuevaAtencion", "#divPadreAR_Fac",{
                idArea: $("#hddIdAreaARR_Mac").val()
            });
        }, null, "&#191; DESEA INGRESAR UNA NUEVA RECONSIDERACI&Oacute;N?");

    crearDialogMensajeConfirmacion("#dialog-AtenderReconsideracionARR_Mac" , null, 
        function(){
            atenderReconsideracion();
        }, null, "&#191; Est&aacute; Seguro de derivar reconsideraci&oacute;n ?");
        
    deshabilitarDatosARR_Mac(true);        
        
    $("#btnNuevoReconsideracionARR_Mac").click(function(){
        $("#dialog-NuevoReconsideracionARR_Mac").dialog("open");
    }) ;
    
    $("#btnAtenderReconsideracionARR_Mac").click(function (){
        $("#mensajeARR_Mac").text("");
        var comp_atenderSolicitud = [
        {
            id:"#txtTareaAreaActualARR_Mac",
            descripcion:"TAREA_REALIZADA"
        },
        {
            id:"#txtfechaTareaRealizadaARR_Mac",
            descripcion:"FECHA_DE_TAREA_REALIZADA"
        },
        {
            id:"#txtIdAreaSiguienteARR_Mac",
            descripcion:"&Aacute;REA_DERIVACI&Oacute;N"
        },

        {
            id:"#txtTareaAreaSiguienteARR_Mac",
            descripcion:"TAREA_A_REALIZAR"
        },
        ];
        var mensaje = evaluarCamposVacios(comp_atenderSolicitud);
            
        if($.trim(mensaje).length!=0)
            $("#mensajeARR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
        else{
            var areaDestino=$.trim($("#txtIdAreaSiguienteARR_Mac").val());                
            if(areaDestino==$.trim( $("#hddIdAreaARR_Mac").val())){
                $("#mensajeARR_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
                $("txtIdAreaSiguienteARR_Mac").focus();
            }else{
                $("#mensajeARR_Mac").html("");
                $("#dialog-AtenderReconsideracionARR_Mac" ).dialog("open");
            }             
        }                
    });
    $("#btnBuscarReconsideracionARR_Mac").click(function(){        
        $("#mensajeARR_Mac").text("");
        limpiarARR_Mac();
        if($("#txtNumReconsideracionBuscarARR_Mac").val()!=''){
            funcion_ajax_carga_datos_reconsideracion($("#txtNumReconsideracionBuscarARR_Mac").val(), $("#hddIdAreaARR_Mac").val());
        }
        else{
            $("#mensajeARR_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de RECONSIDERACI&Oacute;N</span>"); 
            $("#txtNumReconsideracionBuscarARR_Mac").focus();
        }        
    });
    
    if(globalReconsideracionAtender!==undefined && globalReconsideracionAtender!=null && globalReconsideracionAtender!=''){
        $("#txtNumReconsideracionBuscarARR_Mac").val(globalReconsideracionAtender);
        setTimeout(function(){
            $("#btnBuscarReconsideracionARR_Mac").click()
        },T_SMALL);
        globalReconsideracionAtender='';
    }
}

function funcion_ajax_carga_datos_reconsideracion(numReconsideracion,idArea)
{
    if($.trim(numReconsideracion).length<1){
        return;
    }
    ajaxGeneral( "buscarDatosReconsideracionAtencion.htm", {
        numReconsideracion:numReconsideracion,
        idArea:idArea
    }, function(){
        $("#btnBuscarReconsideracionARR_Mac").blur();
        setMensaje("#mensajeARR_Mac","BUSCANDO...",1);                    
        $("#btnBuscarReconsideracionARR_Mac").button("option","disabled",true);
        $("#rowEstablecimientoARR_Mac").hide();
        deshabilitarARR_Mac(true);        
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                var datare = JSON.parse(datar);
                $("#mensajeARR_Mac").html(mensaje);
                $("#txtNumReconsideracionARR_Mac").val(numReconsideracion);
                $("#codCatastralARR_Mac").val(datare.codCatastral);
                $("#nomClienteARR_Mac").val(datare.nombreCliente);
                $("#desReconsideracionARR_Mac").val(datare.desReclamo);
                $("#direccionARR_Mac").val(datare.direccion);                 
                deshabilitarARR_Mac(false);                                            
                $("#btnBuscarReconsideracionARR_Mac").button("option","disabled",false);
                $("#txtTareaAreaActualARR_Mac").focus();   
            }, function(mensaje){
                $("#mensajeARR_Mac").html(mensaje);
                $("#txtNumReconsideracionBuscarARR_Mac").focus();
                $("#btnBuscarReconsideracionARR_Mac").button("option","disabled",false);
            }, function(mensaje){
                $("#mensajeARR_Mac").html(mensaje);
                $("#btnBuscarReconsideracionARR_Mac").button("option","disabled",false);
            });
    },   
    function(){
        $("#btnBuscarReconsideracionARR_Mac").button('option','disabled',false);
    }, 
    function(){
        $("#btnBuscarReconsideracionARR_Mac").button('option','disabled',false);
    });
    
}

function cargarListaAreaARR_Mac(area, listaTipoAreaSolicitud){
    var dataTipoAreaSolicitud = listaTipoAreaSolicitud;
    var listaTipoAreaSolicitudObject = [];
    if(  area != "1" ) { 
        for(var i in dataTipoAreaSolicitud){
            if(dataTipoAreaSolicitud[i].id != "0"){
                listaTipoAreaSolicitudObject.push(dataTipoAreaSolicitud[i]);
            }
        }
    }else{ 
        listaTipoAreaSolicitudObject = dataTipoAreaSolicitud;
    }
    cargaDataAutoComp(listaTipoAreaSolicitudObject,"#txtIdAreaSiguienteARR_Mac","#txtDescAreaSiguienteARR_Mac","#txtTareaAreaSiguienteARR_Mac");     
}

function atenderReconsideracion(){
    var data = {
        numReconsideracion : $("#txtNumReconsideracionARR_Mac").val(),
        fechaTareaRealizada : $("#txtfechaTareaRealizadaARR_Mac").val(),
        idAreaActual : $("#hddIdAreaARR_Mac").val(),
        tareaAreaActual : $("#txtTareaAreaActualARR_Mac").val(),
        idAreaSiguiente : $("#txtIdAreaSiguienteARR_Mac").val(),
        tareaAreaSiguiente : $("#txtTareaAreaSiguienteARR_Mac").val()        
    };
    ajaxGeneral("derivarRecursoReconsideracion.htm", data, function(){              
        adcoui("#btnAtenderReconsideracionARR_Mac",false);
        adcoui("#btnBuscarReconsideracionARR_Mac",false);
        setMensaje("#mensajeARR_Mac", "ATENDIENDO RECONSIDERACI&Oacute;N...",1);    
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){                                     
            $("#mensajeARR_Mac").html(msg);
            $("#btnAtenderReconsideracionARR_Mac").button("option","disabled",true); 
            $("#btnBuscarReconsideracionARR_Mac").button("option","disabled",true); 
            $("#txtNumReconsideracionBuscarARR_Mac").attr("disabled",true);           
        }, function(msg){
            setMensaje("#mensajeARR_Mac", msg,3);
            adcoui("#btnAtenderReconsideracionARR_Mac",true);
        }, function(msg){
            setMensaje("#mensajeARR_Mac", msg,3);
            adcoui("#btnAtenderReconsideracionARR_Mac",true);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        setMensaje("#mensajeARR_Mac", errorThrown,4);        
        adcoui("#btnAtenderReconsideracionARR_Mac",true);
        adcoui("#btnBuscarReconsideracionARR_Mac",true);
    }, function(){
        $("#btnNuevoReconsideracionARR_Mac").focus();
    });
}


function deshabilitarARR_Mac(valor){
    $("#txtfechaTareaRealizadaARR_Mac").attr("disabled", valor); 
    $("#txtTareaAreaActualARR_Mac").attr("disabled", valor); 
    $("#txtIdAreaSiguienteARR_Mac").attr("disabled", valor); 
    $("#txtTareaAreaSiguienteARR_Mac").attr("disabled", valor); 
    $("#txtfechaTareaRealizadaARR_Mac").attr("disabled", valor); 
    $("#btnAtenderReconsideracionARR_Mac").button("option","disabled", valor);
    $("#btnNuevoReconsideracionARR_Mac").button("option","disabled", valor);
}
function deshabilitarDatosARR_Mac(valor){
    $("#txtNumReconsideracionARR_Mac").attr("disabled", valor); 
    $("#codCatastralARR_Mac").attr("disabled", valor); 
    $("#nomClienteARR_Mac").attr("disabled", valor); 
    $("#desReconsideracionARR_Mac").attr("disabled", valor); 
    $("#direccionARR_Mac").attr("disabled", valor); 
}

function limpiarARR_Mac() {
    $("#divDataARR_Mac input").val("");    
    $("#txtfechaTareaRealizadaARR_Mac").val(""); 
    $("#txtTareaAreaActualARR_Mac").val(""); 
    $("#txtIdAreaSiguienteARR_Mac").val(""); 
    $("#txtDescAreaSiguienteARR_Mac").val(""); 
    $("#txtTareaAreaSiguienteARR_Mac").val(""); 
    $("#txtfechaTareaRealizadaARR_Mac").val(""); 
}