var globalIncidenciaAtender = null;
function inicializar_Mac_derivarIncidencias(listaTipoAreaSolicitud, fechaActual){
    $("#rowEstablecimientoDI_Mac").hide();
    
    saltoSiguiente("#txtNumIncidenciaBuscarDI_Mac", "#btnBuscarIncidenciaDI_Mac", 'num');
    saltoSiguiente("#txtTareaAreaActualDI_Mac", "#txtfechaTareaRealizadaDI_Mac");
    saltoSiguiente("#txtfechaTareaRealizadaDI_Mac", "#txtIdAreaSiguienteDI_Mac");
    saltoSiguiente("#txtIdAreaSiguienteDI_Mac", "#txtTareaAreaSiguienteDI_Mac");
    saltoSiguiente("#txtTareaAreaSiguienteDI_Mac", "#btnAtenderIncidenciaDI_Mac");
    buscaEscogeDocumento({
        input:"#txtNumIncidenciaBuscarDI_Mac",
        btn:"#btnBuscarIncidenciaDI_Mac",
        tipo:TIPO_DOC_BED.INCIDENCIA
    });   
    
    var area=$("#hddIdAreaDI_Mac").val();
    limitarCajaTexto("#txtTareaAreaActualDI_Mac", 100);
    limitarCajaTexto("#txtTareaAreaSiguienteDI_Mac", 100);
    $("#txtNumIncidenciaBuscarDI_Mac").focus();
    setNoComillasJQ("#txtTareaAreaActualDI_Mac");
    setNoComillasJQ("#txtTareaAreaSiguienteDI_Mac");
    $("#btnAtenderIncidenciaDI_Mac").button();
    estilizaBoton("#btnAtenderIncidenciaDI_Mac", BTN.ATENDER_ENVIAR);
    $("#btnBuscarIncidenciaDI_Mac").button();
    estilizaBoton("#btnBuscarIncidenciaDI_Mac", BTN.BUSCAR);  
    $("#btnNuevoIncidenciaDI_Mac").button();
    estilizaBoton("#btnNuevoIncidenciaDI_Mac", BTN.NUEVO);  
    $("#txtfechaTareaRealizadaDI_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual
    });
    deshabilitarDI_Mac(true);
    cargarListaAreaDI_Mac(area, listaTipoAreaSolicitud);
    
    crearDialogMensajeConfirmacion("#dialog-NuevoIncidenciaDI_Mac" , null, 
        function(){
            cargaDinamicoComercial($("#idFlujoDI_Mac").val(), "nuevaAtencion", "#divDerivarIncidencias",{
                idArea: $("#hddIdAreaDI_Mac").val()
            });
        }, null, "&#191; DESEA INGRESAR UN NUEVA INCIDENCIA?");

    crearDialogMensajeConfirmacion("#dialog-AtenderIncidenciaDI_Mac" , null, 
        function(){
            derivarIncidencia();
        }, null, "&#191; Est&aacute; Seguro de derivar incidencia ?");
        
    deshabilitarDatosDI_Mac(true);        
        
    $("#btnNuevoIncidenciaDI_Mac").click(function(){
        $("#dialog-NuevoIncidenciaDI_Mac").dialog("open");
    }) ;
    
    $("#btnAtenderIncidenciaDI_Mac").click(function (){
        $("#mensajeDI_Mac").text("");
        var comp_atenderSolicitud = [
        {
            id:"#txtTareaAreaActualDI_Mac",
            descripcion:"TAREA_REALIZADA"
        },
        {
            id:"#txtfechaTareaRealizadaDI_Mac",
            descripcion:"FECHA_DE_TAREA_REALIZADA"
        },
        {
            id:"#txtIdAreaSiguienteDI_Mac",
            descripcion:"&Aacute;REA_DERIVACI&Oacute;N"
        },

        {
            id:"#txtTareaAreaSiguienteDI_Mac",
            descripcion:"TAREA_A_REALIZAR"
        },
        ];
        var mensaje = evaluarCamposVacios(comp_atenderSolicitud);
            
        if($.trim(mensaje).length!=0)
            $("#mensajeDI_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
        else{
            var areaDestino=$.trim($("#txtIdAreaSiguienteDI_Mac").val());                
            if(areaDestino==$.trim( $("#hddIdAreaDI_Mac").val())){
                $("#mensajeDI_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
                $("txtIdAreaSiguienteDI_Mac").focus();
            }else{
                $("#mensajeDI_Mac").html("");
                $("#dialog-AtenderIncidenciaDI_Mac" ).dialog("open");
            }             
        }                
    });
    $("#btnBuscarIncidenciaDI_Mac").click(function(){        
        $("#mensajeDI_Mac").text("");
        limpiarDI_Mac();
        if($("#txtNumIncidenciaBuscarDI_Mac").val()!=''){
            funcion_ajax_carga_datos_incidencia($("#txtNumIncidenciaBuscarDI_Mac").val(), $("#hddIdAreaDI_Mac").val());
        }
        else{
            $("#mensajeDI_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de INCIDENCIA</span>"); 
            $("#txtNumIncidenciaBuscarDI_Mac").focus();
        }        
    });
    
    if(globalIncidenciaAtender!==undefined && globalIncidenciaAtender!=null && globalIncidenciaAtender!=''){
        $("#txtNumIncidenciaBuscarDI_Mac").val(globalIncidenciaAtender);
        setTimeout(function(){
            $("#btnBuscarIncidenciaDI_Mac").click()
        },T_SMALL);
        globalIncidenciaAtender='';
    }
}

function funcion_ajax_carga_datos_incidencia(numIncidencia,idArea)
{
    if($.trim(numIncidencia).length===1) return;
    ajaxGeneral( "buscarDatosIncidenciaParaDerivar.htm", {
        numIncidencia:numIncidencia,
        idArea:idArea
    }, function(){
        $("#btnBuscarIncidenciaDI_Mac").blur();
        setMensaje("#mensajeDI_Mac","BUSCANDO...",1);                    
        $("#btnBuscarIncidenciaDI_Mac").button("option","disabled",true);
        $("#rowEstablecimientoDI_Mac").hide();
        deshabilitarDI_Mac(true);        
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                var datare = JSON.parse(datar);
                $("#mensajeDI_Mac").html(mensaje);
                $("#txtNumIncidenciaDI_Mac").val(numIncidencia);
                $("#codCatastralDI_Mac").val(datare.codCatastral);
                $("#nomClienteDI_Mac").val(datare.nombreCliente);
                $("#desIncidenciaDI_Mac").val(datare.desReclamo);
                $("#direccionDI_Mac").val(datare.direccion);                 
                deshabilitarDI_Mac(false);                                            
                $("#btnBuscarIncidenciaDI_Mac").button("option","disabled",false);
                $("#txtTareaAreaActualDI_Mac").focus();   
            }, function(mensaje){
                $("#mensajeDI_Mac").html(mensaje);
                $("#txtNumIncidenciaBuscarDI_Mac").focus();
                $("#btnBuscarIncidenciaDI_Mac").button("option","disabled",false);
            }, function(mensaje){
                $("#mensajeDI_Mac").html(mensaje);
                $("#btnBuscarIncidenciaDI_Mac").button("option","disabled",false);
            });
    },   
    function(){
        $("#btnBuscarIncidenciaDI_Mac").button('option','disabled',false);
    }, 
    function(){
        $("#btnBuscarIncidenciaDI_Mac").button('option','disabled',false);
    });    
}

function cargarListaAreaDI_Mac(area, listaTipoAreaSolicitud){
    var dataTipoAreaSolicitud = listaTipoAreaSolicitud;
    imprimirConsolaElementosListaTipoOT(listaTipoAreaSolicitud);
    var listaTipoAreaSolicitudObject = [];
    if(  area != "1" ) {
        for(var i in dataTipoAreaSolicitud) if(dataTipoAreaSolicitud[i].id != "0") listaTipoAreaSolicitudObject.push(dataTipoAreaSolicitud[i]);
    } else listaTipoAreaSolicitudObject = dataTipoAreaSolicitud;    
    cargaDataAutoComp(listaTipoAreaSolicitudObject,"#txtIdAreaSiguienteDI_Mac","#txtDescAreaSiguienteDI_Mac","#txtTareaAreaSiguienteDI_Mac");     
}

function derivarIncidencia(){
    var data = {
        numIncidencia : $("#txtNumIncidenciaDI_Mac").val(),
        fechaTareaRealizada : $("#txtfechaTareaRealizadaDI_Mac").val(),
        idAreaActual : $("#hddIdAreaDI_Mac").val(),
        tareaAreaActual : $("#txtTareaAreaActualDI_Mac").val(),
        idAreaSiguiente : $("#txtIdAreaSiguienteDI_Mac").val(),
        tareaAreaSiguiente : $("#txtTareaAreaSiguienteDI_Mac").val()        
    };
    ajaxGeneral("derivarIncidencia.htm", data, function(){              
        adcoui("#btnAtenderIncidenciaDI_Mac",false);
        adcoui("#btnBuscarIncidenciaDI_Mac",false);
        setMensaje("#mensajeDI_Mac", "ATENDIENDO INCIDENCIA...",1);    
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){                                     
            $("#mensajeDI_Mac").html(msg);
            $("#btnAtenderIncidenciaDI_Mac").button("option","disabled",true); 
            $("#btnBuscarIncidenciaDI_Mac").button("option","disabled",true); 
            $("#txtNumIncidenciaBuscarDI_Mac").attr("disabled",true);           
        }, function(msg){
            setMensaje("#mensajeDI_Mac", msg,3);
            adcoui("#btnAtenderIncidenciaDI_Mac",true);
        }, function(msg){
            setMensaje("#mensajeDI_Mac", msg,3);
            adcoui("#btnAtenderIncidenciaDI_Mac",true);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        setMensaje("#mensajeDI_Mac", errorThrown,4);        
        adcoui("#btnAtenderIncidenciaDI_Mac",true);
        adcoui("#btnBuscarIncidenciaDI_Mac",true);
    }, function(){
        $("#btnNuevoIncidenciaDI_Mac").focus();
    });
}


function deshabilitarDI_Mac(valor){
    $("#txtfechaTareaRealizadaDI_Mac").attr("disabled", valor); 
    $("#txtTareaAreaActualDI_Mac").attr("disabled", valor); 
//    $("#txtIdAreaSiguienteDI_Mac").attr("disabled", valor); 
    $("#txtTareaAreaSiguienteDI_Mac").attr("disabled", valor); 
    $("#txtfechaTareaRealizadaDI_Mac").attr("disabled", valor); 
    $("#btnAtenderIncidenciaDI_Mac").button("option","disabled", valor);
    $("#btnNuevoIncidenciaDI_Mac").button("option","disabled", valor);
}
function deshabilitarDatosDI_Mac(valor){
    $("#txtNumIncidenciaDI_Mac").attr("disabled", valor); 
    $("#codCatastralDI_Mac").attr("disabled", valor); 
    $("#nomClienteDI_Mac").attr("disabled", valor); 
    $("#desIncidenciaDI_Mac").attr("disabled", valor); 
    $("#direccionDI_Mac").attr("disabled", valor); 
}

function limpiarDI_Mac() {
    $("#divDataDI_Mac input").val("");    
    $("#txtfechaTareaRealizadaDI_Mac").val(""); 
    $("#txtTareaAreaActualDI_Mac").val(""); 
    $("#txtIdAreaSiguienteDI_Mac").val(""); 
    $("#txtDescAreaSiguienteDI_Mac").val(""); 
    $("#txtTareaAreaSiguienteDI_Mac").val(""); 
    $("#txtfechaTareaRealizadaDI_Mac").val(""); 
}