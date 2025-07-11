var listaTipoAreaSolicitudTodosDSDC;

function inicializar_mac_derivarSolicitudesDesdeCualquierArea(listaTipoAreaSolicitud, fechaActual){
    $("#mensajeDSDCA_Mac").html("<span class='lbinfo'>USTED TIENE PERMISO PARA DERIVAR DESDE "+
            ($("#derivarDesdeClienteDSDCA_Mac").val()=== "true" ? "CLIENTE": "") +
            ($("#derivarDesdeClienteDSDCA_Mac").val()=== "true" && $("#derivarDesdeOtrasAreasDSDCA_Mac").val()=== "true" ? " Y ": "") +
            ($("#derivarDesdeOtrasAreasDSDCA_Mac").val()=== "true" ? "OTRAS AREAS": "") +
    " </span>");
    
    $("#rowEstablecimientoDSDCA_Mac").hide();
    
    saltoSiguiente("#txtNumBuscarSolicitudDSDCA_Mac", "#btnBuscarSolicitudDSDCA_Mac", 'num');
    saltoSiguiente("#txtTareaAreaActualDSDCA_Mac", "#txtfechaTareaRealizadaDSDCA_Mac");
    saltoSiguiente("#txtfechaTareaRealizadaDSDCA_Mac", "#txtIdAreaSiguienteDSDCA_Mac");
    saltoSiguiente("#txtIdAreaSiguienteDSDCA_Mac", "#txtTareaAreaSiguienteDSDCA_Mac");
    saltoSiguiente("#txtTareaAreaSiguienteDSDCA_Mac", "#btnAtenderSolicitudDSDCA_Mac");
    buscaEscogeDocumento({
        input:"#txtNumBuscarSolicitudDSDCA_Mac",
        btn:"#btnBuscarSolicitudDSDCA_Mac",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
        
    limitarCajaTexto("#txtTareaAreaActualDSDCA_Mac", 100);
    limitarCajaTexto("#txtTareaAreaSiguienteDSDCA_Mac", 100);
    $("#txtNumBuscarSolicitudDSDCA_Mac").focus();
    setNoComillasJQ("#txtTareaAreaActualDSDCA_Mac");
    setNoComillasJQ("#txtTareaAreaSiguienteDSDCA_Mac");
    $("#btnAtenderSolicitudDSDCA_Mac").button();
    estilizaBoton("#btnAtenderSolicitudDSDCA_Mac", BTN.ATENDER_ENVIAR);
    $("#btnBuscarSolicitudDSDCA_Mac").button();
    estilizaBoton("#btnBuscarSolicitudDSDCA_Mac", BTN.BUSCAR);  
    $("#btnNuevoSolicitudDSDCA_Mac").button();
    estilizaBoton("#btnNuevoSolicitudDSDCA_Mac", BTN.NUEVO);  
    $("#txtfechaTareaRealizadaDSDCA_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual
    });   
    deshabilitarDSDCA_Mac(true);
    var area=$("#hddIdAreaDSDCA_Mac").val();
    listaTipoAreaSolicitudTodosDSDC = listaTipoAreaSolicitud;
    cargarListaAreaDSDCA_Mac(listaTipoAreaSolicitudTodosDSDC, $.grep(listaTipoAreaSolicitud,function(tarea){
        return tarea.id!=area;
    }));
    
    crearDialogMensajeConfirmacion("#dialog-NuevoSolicitudDesdeCliente" , null, 
        function(){
            cargaDinamicoComercial($("#idFlujoDSDCA_Mac").val(), "accionNuevoDerivarSolicitudDesdeCliente", "#divDerivarSolicitudDesdeCualquierArea",{
                idArea: area
            });
        }, null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVA SOLICITUD ?");

    crearDialogMensajeConfirmacion("#dialog-DerivarSolicitudDesdeCliente" , null, 
        function(){
            derivarSolicitudDesdeClienteDSDCA_Mac();
        }, null, "&#191; Est&aacute; Seguro de derivar solicitud ?");
          
    $("#btnNuevoSolicitudDSDCA_Mac").click(function(){
        $("#dialog-NuevoSolicitudDesdeCliente").dialog("open");
    }) ;
    
    $("#btnAtenderSolicitudDSDCA_Mac").click(function (){
        $("#mensajeDSDCA_Mac").text("");
        var comp_atenderSolicitud = [
        {
            id:"#txtTareaAreaActualDSDCA_Mac",
            descripcion:"TAREA_REALIZADA"
        },
        {
            id:"#txtfechaTareaRealizadaDSDCA_Mac",
            descripcion:"FECHA_DE_TAREA_REALIZADA"
        },
        {
            id:"#txtIdAreaSiguienteDSDCA_Mac",
            descripcion:"&Aacute;REA_DERIVACI&Oacute;N"
        },

        {
            id:"#txtTareaAreaSiguienteDSDCA_Mac",
            descripcion:"TAREA_A_REALIZAR"
        },
        ];
        var mensaje = evaluarCamposVacios(comp_atenderSolicitud);
            
        if($.trim(mensaje).length!=0)
            $("#mensajeDSDCA_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
        else{
            var areaDestino=$.trim($("#txtIdAreaSiguienteDSDCA_Mac").val());                
            if(areaDestino==$("#hddIdAreaDSDCA_Mac").val()){
                $("#mensajeDSDCA_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
                $("txtIdAreaSiguienteDSDCA_Mac").focus();
            }else{
                $("#mensajeDSDCA_Mac").html("");
                $("#dialog-DerivarSolicitudDesdeCliente" ).dialog("open");
            }             
        }                
    });
    $("#btnBuscarSolicitudDSDCA_Mac").click(function(){
        $("#mensajeDSDCA_Mac").text("");
        if($("#txtNumBuscarSolicitudDSDCA_Mac").val()!=''){
            funcion_ajax_carga_datos_solicitud_derivar_desde_cliente($("#txtNumBuscarSolicitudDSDCA_Mac").val());
        }
        else{
            $("#mensajeDSDCA_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de Solicitud</span>"); 
            $("#txtNumBuscarSolicitudDSDCA_Mac").focus();
        }        
    });
}

function cargarListaAreaDSDCA_Mac(listaTipoAreaSolicitudTodos, listaTipoAreaSolicitud){    
    cargaDataAutoComp(listaTipoAreaSolicitudTodos,"#txtIdAreaActualDSDCA_Mac","#txtDescAreaActualDSDCA_Mac","#txtTareaAreaActualDSDCA_Mac");
    cargaDataAutoComp(listaTipoAreaSolicitud,"#txtIdAreaSiguienteDSDCA_Mac","#txtDescAreaSiguienteDSDCA_Mac","#txtTareaAreaSiguienteDSDCA_Mac");
}

function funcion_ajax_carga_datos_solicitud_derivar_desde_cliente(numSolicitud){
    if($.trim(numSolicitud).length<1) return;    
    ajaxGeneral( "cargarDatosSolicitudParaDerivarDesdeCualquierArea.htm", {
        numSolicitud:numSolicitud,
        areasPermitidas: ($("#derivarDesdeClienteDSDCA_Mac").val()=== "true" && $("#derivarDesdeOtrasAreasDSDCA_Mac").val()=== "true" ? "1": ($("#derivarDesdeClienteDSDCA_Mac").val()=== "true"? "2":"3")) //areasPermitidas: 1; todas areas, 2: solo desde cliente, 3: solo de otras areas
    }, function(){
        $("#btnBuscarSolicitudDSDCA_Mac").blur();
        setMensaje("#mensajeDSDCA_Mac","BUSCANDO...",1);                    
        $("#btnBuscarSolicitudDSDCA_Mac").button("option","disabled",true);
        $("#rowEstablecimientoDSDCA_Mac").hide();
        deshabilitarDSDCA_Mac(true);
        limpiarDSDCA_Mac();
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, datar){
                var datare = JSON.parse(datar);
                $("#mensajeDSDCA_Mac").html(mensaje);
                $("#txtNumSolicitudDSDCA_Mac").val(numSolicitud);
                $("#estadoSolDSDCA_Mac").val(datare.estadoSolicitud.descripcion);
                $("#codCatastralDSDCA_Mac").val(datare.codCatastral);
                $("#nomClienteDSDCA_Mac").val(datare.nombreCliente);
                asignarValorAC("#txtIdAreaActualDSDCA_Mac","#txtDescAreaActualDSDCA_Mac",datare.idAreaActualT);
                // SI EL AREA ACTUAL ES CLIENTE ENTONCES A LA UNICA AREA DONDE PUEDE SER DERIVADA ES A MAC (1)
                if(datare.idAreaActualT === '0')
                    cargaDataAutoComp(listaTipoAreaSolicitudTodosDSDC.filter(function(e){
                        if(e.id === '1') return true; else return false;
                    }),"#txtIdAreaSiguienteDSDCA_Mac","#txtDescAreaSiguienteDSDCA_Mac","#txtTareaAreaSiguienteDSDCA_Mac");
                
                if(datare.idAreaActualT !== '1')
                    cargaDataAutoComp(listaTipoAreaSolicitudTodosDSDC.filter(function(e){
                        if(e.id !== '0') return true; else return false;
                    }),"#txtIdAreaSiguienteDSDCA_Mac","#txtDescAreaSiguienteDSDCA_Mac","#txtTareaAreaSiguienteDSDCA_Mac");                
                var desSer = datare.servSolicitado,
                serviSep="";   
                try{
                    desSer = JSON.parse(desSer);
                    for (var i in desSer) serviSep = serviSep  +desSer[i].ds+"<br/>";                   
                    $("#servSolicitadoDSDCA_Mac").html(serviSep); 
                }
                catch(e){
                    $("#servSolicitadoDSDCA_Mac").html(datare.servSolicitado);
                } 
                $("#direccionDSDCA_Mac").val(datare.direccion); 
                if(datare.descripcionEstablecimiento!=null && $.trim(datare.descripcionEstablecimiento).length>0){
                    $("#establecimientoDSDCA_Mac").val(datare.descripcionEstablecimiento);
                    $("#rowEstablecimientoDSDCA_Mac").show();
                }
                deshabilitarDSDCA_Mac(false);                                            
                $("#btnBuscarSolicitudDSDCA_Mac").button("option","disabled",false);
                $("#txtTareaAreaActualDSDCA_Mac").focus();   
            }, function(mensaje){
                $("#mensajeDSDCA_Mac").html(mensaje);
                $("#txtNumBuscarSolicitudDSDCA_Mac").focus();
                $("#btnBuscarSolicitudDSDCA_Mac").button("option","disabled",false);
            }, function(mensaje){
                $("#mensajeDSDCA_Mac").html(mensaje);
                $("#btnBuscarSolicitudDSDCA_Mac").button("option","disabled",false);
            });
    },   
    function(){
        $("#btnBuscarSolicitudDSDCA_Mac").button('option','disabled',false);
    }, 
    function(){
        $("#btnBuscarSolicitudDSDCA_Mac").button('option','disabled',false);
    });
}

function derivarSolicitudDesdeClienteDSDCA_Mac(){
    var data = new Object ();
    data.numSolicitud = $("#txtNumSolicitudDSDCA_Mac").val();
    data.fechaTareaRealizada = $("#txtfechaTareaRealizadaDSDCA_Mac").val();
    //data.idAreaActual = $("#hddIdAreaDSDCA_Mac").val();
    data.idAreaActual = $("#txtIdAreaActualDSDCA_Mac").val();
    data.tareaAreaActual = $("#txtTareaAreaActualDSDCA_Mac").val();
    data.idAreaSiguiente = $("#txtIdAreaSiguienteDSDCA_Mac").val();
    data.tareaAreaSiguiente = $("#txtTareaAreaSiguienteDSDCA_Mac").val();        
    data.areasPermitidas = ($("#derivarDesdeClienteDSDCA_Mac").val()=== "true" && $("#derivarDesdeOtrasAreasDSDCA_Mac").val()=== "true" ? "1": ($("#derivarDesdeClienteDSDCA_Mac").val()=== "true"? "2":"3"));
    ajaxGeneral("derivarSolicitud.htm", data, function(){              
        adcoui("#btnAtenderSolicitudDSDCA_Mac",false);
        adcoui("#btnBuscarSolicitudDSDCA_Mac",false);
        setMensaje("#mensajeDSDCA_Mac", "ATENDIENDO SOLICITUD...",1);    
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeDSDCA_Mac").html(msg);
            $("#btnAtenderSolicitudDSDCA_Mac").button("option","disabled",true); 
            $("#btnBuscarSolicitudDSDCA_Mac").button("option","disabled",true); 
            $("#txtNumBuscarSolicitudDSDCA_Mac").attr("disabled",true);
            $("#btnNuevoSolicitudDSDCA_Mac").focus();
        }, function(msg){
            setMensaje("#mensajeDSDCA_Mac", msg,3);
            adcoui("#btnAtenderSolicitudDSDCA_Mac",true);
        }, function(msg){
            setMensaje("#mensajeDSDCA_Mac", msg,3);
            adcoui("#btnAtenderSolicitudDSDCA_Mac",true);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        setMensaje("#mensajeDSDCA_Mac", errorThrown,4);        
        adcoui("#btnAtenderSolicitudDSDCA_Mac",true);
        adcoui("#btnBuscarSolicitudDSDCA_Mac",true);
    }, function(){
        $("#btnNuevoSolicitudDSDCA_Mac").focus();
    });
}


function deshabilitarDSDCA_Mac(valor)
{       
    $("#txtTareaAreaActualDSDCA_Mac").attr("disabled", valor); 
    $("#txtfechaTareaRealizadaDSDCA_Mac").attr("disabled", valor); 
    $("#txtIdAreaSiguienteDSDCA_Mac").attr("disabled", valor); 
    $("#txtTareaAreaSiguienteDSDCA_Mac").attr("disabled", valor);     
    $("#btnAtenderSolicitudDSDCA_Mac").button("option","disabled", valor);
    $("#btnNuevoSolicitudDSDCA_Mac").button("option","disabled", valor);
}

function limpiarDSDCA_Mac() {
    $("#txtNumSolicitudDSDCA_Mac").val(""); 
    $("#codCatastralDSDCA_Mac").val(""); 
    $("#nomClienteDSDCA_Mac").val(""); 
    $("#estadoSolDSDCA_Mac").val("");     
    $("#servSolicitadoDSDCA_Mac").html(""); 
    $("#direccionDSDCA_Mac").val("");        
    $("#txtfechaTareaRealizadaDSDCA_Mac").val(""); 
    $("#txtTareaAreaActualDSDCA_Mac").val(""); 
    $("#txtIdAreaSiguienteDSDCA_Mac").val(""); 
    $("#txtDescAreaSiguienteDSDCA_Mac").val(""); 
    $("#txtTareaAreaSiguienteDSDCA_Mac").val(""); 
    $("#txtfechaTareaRealizadaDSDCA_Mac").val(""); 
//    $("#txtNumBuscarSolicitudDSDCA_Mac").val("");    
}