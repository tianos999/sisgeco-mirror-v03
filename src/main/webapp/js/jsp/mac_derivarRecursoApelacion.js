var globalApelacionAtender = null;
function inicializar_Sis_derivarRecursoApelacion(listaTipoAreaSolicitud, fechaActual){
    $("#rowEstablecimientoARA_Mac").hide();
    
    saltoSiguiente("#txtNumApelacionBuscarARA_Mac", "#btnBuscarApelacionARA_Mac", 'num');
    saltoSiguiente("#txtTareaAreaActualARA_Mac", "#txtfechaTareaRealizadaARA_Mac");
    saltoSiguiente("#txtfechaTareaRealizadaARA_Mac", "#txtIdAreaSiguienteARA_Mac");
    saltoSiguiente("#txtIdAreaSiguienteARA_Mac", "#txtTareaAreaSiguienteARA_Mac");
    saltoSiguiente("#txtTareaAreaSiguienteARA_Mac", "#btnAtenderApelacionARA_Mac");
    
    buscaEscogeDocumento({
        input:"#txtNumApelacionBuscarARA_Mac",
        btn:"#btnBuscarApelacionARA_Mac",
        tipo:TIPO_DOC_BED.APELACION
    });
    
    var area=$("#hddIdAreaARA_Mac").val();
    limitarCajaTexto("#txtTareaAreaActualARA_Mac", 100);
    limitarCajaTexto("#txtTareaAreaSiguienteARA_Mac", 100);
    $("#txtNumApelacionBuscarARA_Mac").focus();
    setNoComillasJQ("#txtTareaAreaActualARA_Mac");
    setNoComillasJQ("#txtTareaAreaSiguienteARA_Mac");
    $("#btnAtenderApelacionARA_Mac").button();
    estilizaBoton("#btnAtenderApelacionARA_Mac", BTN.ATENDER_ENVIAR);
    $("#btnBuscarApelacionARA_Mac").button();
    estilizaBoton("#btnBuscarApelacionARA_Mac", BTN.BUSCAR);  
    $("#btnNuevoApelacionARA_Mac").button();
    estilizaBoton("#btnNuevoApelacionARA_Mac", BTN.NUEVO);  
    $("#txtfechaTareaRealizadaARA_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual
    });
    deshabilitarARA_Mac(true);
    cargarListaAreaARA_Mac(area, listaTipoAreaSolicitud);
    
    crearDialogMensajeConfirmacion("#dialog-NuevoApelacionARA_Mac" , null, 
        function(){
            cargaDinamicoComercial($("#idFlujoARA_Mac").val(), "nuevaAtencion", "#divPadreAR_Fac",{
                idArea: $("#hddIdAreaARA_Mac").val()
            });
        }, null, "&#191; DESEA INGRESAR UNA NUEVA APELACI&Oacute;N?");

    crearDialogMensajeConfirmacion("#dialog-AtenderApelacionARA_Mac" , null, 
        function(){
            derivarRecursoApelacion();
        }, null, "&#191; Est&aacute; Seguro de derivar apelaci&oacute;n ?");
        
    deshabilitarDatosARA_Mac(true);        
        
    $("#btnNuevoApelacionARA_Mac").click(function(){
        $("#dialog-NuevoApelacionARA_Mac").dialog("open");
    }) ;
    
    $("#btnAtenderApelacionARA_Mac").click(function (){
        $("#mensajeARA_Mac").text("");
        var comp_atenderSolicitud = [
        {
            id:"#txtTareaAreaActualARA_Mac",
            descripcion:"TAREA_REALIZADA"
        },
        {
            id:"#txtfechaTareaRealizadaARA_Mac",
            descripcion:"FECHA_DE_TAREA_REALIZADA"
        },
        {
            id:"#txtIdAreaSiguienteARA_Mac",
            descripcion:"&Aacute;REA_DERIVACI&Oacute;N"
        },

        {
            id:"#txtTareaAreaSiguienteARA_Mac",
            descripcion:"TAREA_A_REALIZAR"
        },
        ];
        var mensaje = evaluarCamposVacios(comp_atenderSolicitud);
            
        if($.trim(mensaje).length!=0)
            $("#mensajeARA_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
        else{
            var areaDestino=$.trim($("#txtIdAreaSiguienteARA_Mac").val());                
            if(areaDestino==$.trim( $("#hddIdAreaARA_Mac").val())){
                $("#mensajeARA_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
                $("txtIdAreaSiguienteARA_Mac").focus();
            }else{
                $("#mensajeARA_Mac").html("");
                $("#dialog-AtenderApelacionARA_Mac" ).dialog("open");
            }             
        }                
    });
    $("#btnBuscarApelacionARA_Mac").click(function(){        
        $("#mensajeARA_Mac").text("");
        limpiarARA_Mac();
        if($("#txtNumApelacionBuscarARA_Mac").val()!=''){
            funcion_ajax_carga_datos_apelacion($("#txtNumApelacionBuscarARA_Mac").val(), $("#hddIdAreaARA_Mac").val());
        }
        else{
            $("#mensajeARA_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de APELACI&Oacute;N</span>"); 
            $("#txtNumApelacionBuscarARA_Mac").focus();
        }        
    });
    
    if(globalApelacionAtender!==undefined && globalApelacionAtender!=null && globalApelacionAtender!=''){
        $("#txtNumApelacionBuscarARA_Mac").val(globalApelacionAtender);
        setTimeout(function(){
            $("#btnBuscarApelacionARA_Mac").click()
        },T_SMALL);
        globalApelacionAtender='';
    }
}

function funcion_ajax_carga_datos_apelacion(numApelacion,idArea)
{
    if($.trim(numApelacion).length<1){
        return;
    }
    ajaxGeneral( "buscarDatosApelacionAtencion.htm", {
        numApelacion:numApelacion,
        idArea:idArea
    }, function(){
        $("#btnBuscarApelacionARA_Mac").blur();
        setMensaje("#mensajeARA_Mac","BUSCANDO...",1);                    
        $("#btnBuscarApelacionARA_Mac").button("option","disabled",true);
        $("#rowEstablecimientoARA_Mac").hide();
        deshabilitarARA_Mac(true);        
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                var datare = JSON.parse(datar);
                $("#mensajeARA_Mac").html(mensaje);
                $("#txtNumApelacionARA_Mac").val(numApelacion);
                $("#codCatastralARA_Mac").val(datare.codCatastral);
                $("#nomClienteARA_Mac").val(datare.nombreCliente);
                $("#desApelacionARA_Mac").val(datare.desReclamo);
                $("#direccionARA_Mac").val(datare.direccion);                 
                deshabilitarARA_Mac(false);                                            
                $("#btnBuscarApelacionARA_Mac").button("option","disabled",false);
                $("#txtTareaAreaActualARA_Mac").focus();   
            }, function(mensaje){
                $("#mensajeARA_Mac").html(mensaje);
                $("#txtNumApelacionBuscarARA_Mac").focus();
                $("#btnBuscarApelacionARA_Mac").button("option","disabled",false);
            }, function(mensaje){
                $("#mensajeARA_Mac").html(mensaje);
                $("#btnBuscarApelacionARA_Mac").button("option","disabled",false);
            });
    },   
    function(){
        $("#btnBuscarApelacionARA_Mac").button('option','disabled',false);
    }, 
    function(){
        $("#btnBuscarApelacionARA_Mac").button('option','disabled',false);
    });    
}

function cargarListaAreaARA_Mac(area, listaTipoAreaSolicitud){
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
    cargaDataAutoComp(listaTipoAreaSolicitudObject,"#txtIdAreaSiguienteARA_Mac","#txtDescAreaSiguienteARA_Mac","#txtTareaAreaSiguienteARA_Mac");     
}

function derivarRecursoApelacion(){
    var data = {
        numApelacion : $("#txtNumApelacionARA_Mac").val(),
        fechaTareaRealizada : $("#txtfechaTareaRealizadaARA_Mac").val(),
        idAreaActual : $("#hddIdAreaARA_Mac").val(),
        tareaAreaActual : $("#txtTareaAreaActualARA_Mac").val(),
        idAreaSiguiente : $("#txtIdAreaSiguienteARA_Mac").val(),
        tareaAreaSiguiente : $("#txtTareaAreaSiguienteARA_Mac").val()        
    };
    ajaxGeneral("derivarRecursoApelacion.htm", data, function(){              
        adcoui("#btnAtenderApelacionARA_Mac",false);
        adcoui("#btnBuscarApelacionARA_Mac",false);
        setMensaje("#mensajeARA_Mac", "ATENDIENDO APELACI&Oacute;N...",1);    
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){                                     
            $("#mensajeARA_Mac").html(msg);
            $("#btnAtenderApelacionARA_Mac").button("option","disabled",true); 
            $("#btnBuscarApelacionARA_Mac").button("option","disabled",true); 
            $("#txtNumApelacionBuscarARA_Mac").attr("disabled",true);           
        }, function(msg){
            setMensaje("#mensajeARA_Mac", msg,3);
            adcoui("#btnAtenderApelacionARA_Mac",true);
        }, function(msg){
            setMensaje("#mensajeARA_Mac", msg,3);
            adcoui("#btnAtenderApelacionARA_Mac",true);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        setMensaje("#mensajeARA_Mac", errorThrown,4);        
        adcoui("#btnAtenderApelacionARA_Mac",true);
        adcoui("#btnBuscarApelacionARA_Mac",true);
    }, function(){
        $("#btnNuevoApelacionARA_Mac").focus();
    });
}


function deshabilitarARA_Mac(valor){
    $("#txtfechaTareaRealizadaARA_Mac").attr("disabled", valor); 
    $("#txtTareaAreaActualARA_Mac").attr("disabled", valor); 
    $("#txtIdAreaSiguienteARA_Mac").attr("disabled", valor); 
    $("#txtTareaAreaSiguienteARA_Mac").attr("disabled", valor); 
    $("#txtfechaTareaRealizadaARA_Mac").attr("disabled", valor); 
    $("#btnAtenderApelacionARA_Mac").button("option","disabled", valor);
    $("#btnNuevoApelacionARA_Mac").button("option","disabled", valor);
}
function deshabilitarDatosARA_Mac(valor){
    $("#txtNumApelacionARA_Mac").attr("disabled", valor); 
    $("#codCatastralARA_Mac").attr("disabled", valor); 
    $("#nomClienteARA_Mac").attr("disabled", valor); 
    $("#desApelacionARA_Mac").attr("disabled", valor); 
    $("#direccionARA_Mac").attr("disabled", valor); 
}

function limpiarARA_Mac() {
    $("#divDataARA_Mac input").val("");    
    $("#txtfechaTareaRealizadaARA_Mac").val(""); 
    $("#txtTareaAreaActualARA_Mac").val(""); 
    $("#txtIdAreaSiguienteARA_Mac").val(""); 
    $("#txtDescAreaSiguienteARA_Mac").val(""); 
    $("#txtTareaAreaSiguienteARA_Mac").val(""); 
    $("#txtfechaTareaRealizadaARA_Mac").val("");    
}