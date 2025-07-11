var globalReclamoAtender = null;
function inicializar_Mac_derivarReclamos(listaTipoAreaSolicitud, fechaActual){
    $("#rowEstablecimientoAR_Mac").hide();
    
    saltoSiguiente("#txtNumReclamoBuscarAR_Mac", "#btnBuscarReclamoAR_Mac", 'num');
    saltoSiguiente("#txtTareaAreaActualAR_Mac", "#txtfechaTareaRealizadaAR_Mac");
    saltoSiguiente("#txtfechaTareaRealizadaAR_Mac", "#txtIdAreaSiguienteAR_Mac");
    saltoSiguiente("#txtIdAreaSiguienteAR_Mac", "#txtTareaAreaSiguienteAR_Mac");
    saltoSiguiente("#txtTareaAreaSiguienteAR_Mac", "#btnDerivarReclamoAR_Mac");
    buscaEscogeDocumento({
        input:"#txtNumReclamoBuscarAR_Mac",
        btn:"#btnBuscarReclamoAR_Mac",
        tipo:TIPO_DOC_BED.RECLAMO
    });
    buscaEscogeDocumento({
        input:"#txtNumReclamoBuscarAR_Mac",
        btn:"#btnBuscarReclamoAR_Mac",
        tipo:TIPO_DOC_BED.RECLAMO
    });
    
    
    var area=$("#hddIdAreaAR_Mac").val();
    limitarCajaTexto("#txtTareaAreaActualAR_Mac", 100);
    limitarCajaTexto("#txtTareaAreaSiguienteAR_Mac", 100);
    $("#txtNumReclamoBuscarAR_Mac").focus();
    setNoComillasJQ("#txtTareaAreaActualAR_Mac");
    setNoComillasJQ("#txtTareaAreaSiguienteAR_Mac");
    $("#btnDerivarReclamoAR_Mac").button();
    estilizaBoton("#btnDerivarReclamoAR_Mac", BTN.ATENDER_ENVIAR);
    $("#btnBuscarReclamoAR_Mac").button();
    estilizaBoton("#btnBuscarReclamoAR_Mac", BTN.BUSCAR);  
    $("#btnNuevoReclamoAR_Mac").button();
    estilizaBoton("#btnNuevoReclamoAR_Mac", BTN.NUEVO);  
    $("#txtfechaTareaRealizadaAR_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual
    });
    deshabilitarAR_Mac(true);
    cargarListaAreaAR_Mac(area, listaTipoAreaSolicitud);
    
    crearDialogMensajeConfirmacion("#dialog-NuevoReclamoAR_Mac" , null, 
        function(){
            cargaDinamicoComercial($("#idFlujoAR_Mac").val(), "nuevaAtencion", "#divPadreAR_Fac",{
                idArea: $("#hddIdAreaAR_Mac").val()
            });
        }, null, "&#191; DESEA INGRESAR UN NUEVO RECLAMO?");

    crearDialogMensajeConfirmacion("#dialog-DerivarReclamoAR_Mac" , null, 
        function(){
            derivarReclamo();
        }, null, "&#191; Est&aacute; Seguro de derivar reclamo ?");
        
    deshabilitarDatosAR_Mac(true);        
        
    $("#btnNuevoReclamoAR_Mac").click(function(){
        $("#dialog-NuevoReclamoAR_Mac").dialog("open");
    }) ;
    
    $("#btnDerivarReclamoAR_Mac").click(function (){
        $("#mensajeAR_Mac").text("");
        var comp_atenderSolicitud = [
        {
            id:"#txtTareaAreaActualAR_Mac",
            descripcion:"TAREA_REALIZADA"
        },
        {
            id:"#txtfechaTareaRealizadaAR_Mac",
            descripcion:"FECHA_DE_TAREA_REALIZADA"
        },
        {
            id:"#txtIdAreaSiguienteAR_Mac",
            descripcion:"&Aacute;REA_DERIVACI&Oacute;N"
        },

        {
            id:"#txtTareaAreaSiguienteAR_Mac",
            descripcion:"TAREA_A_REALIZAR"
        },
        ];
        var mensaje = evaluarCamposVacios(comp_atenderSolicitud);
            
        if($.trim(mensaje).length!=0)
            $("#mensajeAR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
        else{
            var areaDestino=$.trim($("#txtIdAreaSiguienteAR_Mac").val());                
            if(areaDestino==$.trim( $("#hddIdAreaAR_Mac").val())){
                $("#mensajeAR_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
                $("txtIdAreaSiguienteAR_Mac").focus();
            }else{
                $("#mensajeAR_Mac").html("");
                $("#dialog-DerivarReclamoAR_Mac" ).dialog("open");
            }             
        }                
    });
    $("#btnBuscarReclamoAR_Mac").click(function(){        
        $("#mensajeAR_Mac").text("");
        limpiarAR_Mac();
        if($("#txtNumReclamoBuscarAR_Mac").val()!=''){
            funcion_ajax_carga_datos_reclamo($("#txtNumReclamoBuscarAR_Mac").val(), $("#hddIdAreaAR_Mac").val());
        }
        else{
            $("#mensajeAR_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de RECLAMO</span>"); 
            $("#txtNumReclamoBuscarAR_Mac").focus();
        }        
    });
    
    if(globalReclamoAtender!==undefined && globalReclamoAtender!=null && globalReclamoAtender!=''){
        $("#txtNumReclamoBuscarAR_Mac").val(globalReclamoAtender);
        setTimeout(function(){
            $("#btnBuscarReclamoAR_Mac").click()
        },T_SMALL);
        globalReclamoAtender='';
    }
}

function funcion_ajax_carga_datos_reclamo(numReclamo,idArea)
{
    if($.trim(numReclamo).length<1){
        return;
    }
    ajaxGeneral( "buscarDatosReclamoParaDerivar.htm", {
        numReclamo:numReclamo,
        idArea:idArea
    }, function(){
        $("#btnBuscarReclamoAR_Mac").blur();
        setMensaje("#mensajeAR_Mac","BUSCANDO...",1);                    
        $("#btnBuscarReclamoAR_Mac").button("option","disabled",true);
        $("#rowEstablecimientoAR_Mac").hide();
        deshabilitarAR_Mac(true);        
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                var datare = JSON.parse(datar);
                $("#mensajeAR_Mac").html(mensaje);
                $("#txtNumReclamoAR_Mac").val(numReclamo);
                $("#codCatastralAR_Mac").val(datare.codCatastral);
                $("#nomClienteAR_Mac").val(datare.nombreCliente);
                $("#desReclamoAR_Mac").val(datare.desReclamo);   
                $("#direccionAR_Mac").val(datare.direccion);                 
                deshabilitarAR_Mac(false);                                            
                $("#btnBuscarReclamoAR_Mac").button("option","disabled",false);
                $("#txtTareaAreaActualAR_Mac").focus();   
            }, function(mensaje){
                $("#mensajeAR_Mac").html(mensaje);
                $("#txtNumReclamoBuscarAR_Mac").focus();
                $("#btnBuscarReclamoAR_Mac").button("option","disabled",false);
            }, function(mensaje){
                $("#mensajeAR_Mac").html(mensaje);
                $("#btnBuscarReclamoAR_Mac").button("option","disabled",false);
            });
    },   
    function(){
        $("#btnBuscarReclamoAR_Mac").button('option','disabled',false);
    }, 
    function(){
        $("#btnBuscarReclamoAR_Mac").button('option','disabled',false);
    });    
}

function cargarListaAreaAR_Mac(area, listaTipoAreaSolicitud){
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
    cargaDataAutoComp(listaTipoAreaSolicitudObject,"#txtIdAreaSiguienteAR_Mac","#txtDescAreaSiguienteAR_Mac","#txtTareaAreaSiguienteAR_Mac");     
}

function derivarReclamo(){
    var data = {
        numReclamo : $("#txtNumReclamoAR_Mac").val(),
        fechaTareaRealizada : $("#txtfechaTareaRealizadaAR_Mac").val(),
        idAreaActual : $("#hddIdAreaAR_Mac").val(),
        tareaAreaActual : $("#txtTareaAreaActualAR_Mac").val(),
        idAreaSiguiente : $("#txtIdAreaSiguienteAR_Mac").val(),
        tareaAreaSiguiente : $("#txtTareaAreaSiguienteAR_Mac").val()        
    };
    ajaxGeneral("derivarReclamo.htm", data, function(){              
        adcoui("#btnDerivarReclamoAR_Mac",false);
        adcoui("#btnBuscarReclamoAR_Mac",false);
        setMensaje("#mensajeAR_Mac", "ATENDIENDO RECLAMO...",1);    
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeAR_Mac").html(msg);
            $("#btnDerivarReclamoAR_Mac").button("option","disabled",true); 
            $("#btnBuscarReclamoAR_Mac").button("option","disabled",true); 
            $("#txtNumReclamoBuscarAR_Mac").attr("disabled",true);            
        }, function(msg){
            setMensaje("#mensajeAR_Mac", msg,3);
            adcoui("#btnDerivarReclamoAR_Mac",true);
        }, function(msg){
            setMensaje("#mensajeAR_Mac", msg,3);
            adcoui("#btnDerivarReclamoAR_Mac",true);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        setMensaje("#mensajeAR_Mac", errorThrown,4);        
        adcoui("#btnDerivarReclamoAR_Mac",true);
        adcoui("#btnBuscarReclamoAR_Mac",true);
    }, function(){
        $("#btnNuevoReclamoAR_Mac").focus();
    });
}


function deshabilitarAR_Mac(valor)
{
    $("#txtfechaTareaRealizadaAR_Mac").attr("disabled", valor); 
    $("#txtTareaAreaActualAR_Mac").attr("disabled", valor); 
    $("#txtIdAreaSiguienteAR_Mac").attr("disabled", valor); 
    $("#txtTareaAreaSiguienteAR_Mac").attr("disabled", valor); 
    $("#txtfechaTareaRealizadaAR_Mac").attr("disabled", valor); 
    $("#btnDerivarReclamoAR_Mac").button("option","disabled", valor);
    $("#btnNuevoReclamoAR_Mac").button("option","disabled", valor);
}
function deshabilitarDatosAR_Mac(valor){
    $("#txtNumReclamoAR_Mac").attr("disabled", valor); 
    $("#codCatastralAR_Mac").attr("disabled", valor); 
    $("#nomClienteAR_Mac").attr("disabled", valor); 
    $("#desReclamoAR_Mac").attr("disabled", valor); 
    $("#direccionAR_Mac").attr("disabled", valor); 
}

function limpiarAR_Mac() {
    $("#divDataAR_Mac input").val("");    
    $("#txtfechaTareaRealizadaAR_Mac").val(""); 
    $("#txtTareaAreaActualAR_Mac").val(""); 
    $("#txtIdAreaSiguienteAR_Mac").val(""); 
    $("#txtDescAreaSiguienteAR_Mac").val(""); 
    $("#txtTareaAreaSiguienteAR_Mac").val(""); 
    $("#txtfechaTareaRealizadaAR_Mac").val(""); 
}