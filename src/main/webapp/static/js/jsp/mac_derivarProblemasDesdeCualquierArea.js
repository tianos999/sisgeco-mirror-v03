var listaTipoAreaSolicitudTodosDPDCA;

function inicializar_Mac_atenderProblemasDesdeCualquierArea(listaTipoAreaSolicitud, fechaActual){
    $("#mensajeDPDCA_Mac").html("<span class='lbinfo'>USTED TIENE PERMISO PARA DERIVAR DESDE "+
            ($("#derivarDesdeClienteDPDCA_Mac").val()=== "true" ? "CLIENTE": "") +
            ($("#derivarDesdeClienteDPDCA_Mac").val()=== "true" && $("#derivarDesdeOtrasAreasDPDCA_Mac").val()=== "true" ? " Y ": "") +
            ($("#derivarDesdeOtrasAreasDPDCA_Mac").val()=== "true" ? "OTRAS AREAS": "") +
    " </span>");
    
    $("#rowEstablecimientoDPDCA_Mac").hide();
    
    saltoSiguiente("#txtNumProblemaBuscarDPDCA_Mac", "#btnBuscarProblemaDPDCA_Mac", 'num');
    saltoSiguiente("#txtTareaAreaActualDPDCA_Mac", "#txtfechaTareaRealizadaDPDCA_Mac");
    saltoSiguiente("#txtfechaTareaRealizadaDPDCA_Mac", "#txtIdAreaSiguienteDPDCA_Mac");
    saltoSiguiente("#txtIdAreaSiguienteDPDCA_Mac", "#txtTareaAreaSiguienteDPDCA_Mac");
    saltoSiguiente("#txtTareaAreaSiguienteDPDCA_Mac", "#btnAtenderProblemaDPDCA_Mac");
    buscaEscogeDocumento({
        input:"#txtNumProblemaBuscarDPDCA_Mac",
        btn:"#btnBuscarProblemaDPDCA_Mac",
        tipo:TIPO_DOC_BED.PROBLEMA
    });   
    
    var area=$("#hddIdAreaDPDCA_Mac").val();
    limitarCajaTexto("#txtTareaAreaActualDPDCA_Mac", 100);
    limitarCajaTexto("#txtTareaAreaSiguienteDPDCA_Mac", 100);
    $("#txtNumProblemaBuscarDPDCA_Mac").focus();
    setNoComillasJQ("#txtTareaAreaActualDPDCA_Mac");
    setNoComillasJQ("#txtTareaAreaSiguienteDPDCA_Mac");
    $("#btnAtenderProblemaDPDCA_Mac").button();
    estilizaBoton("#btnAtenderProblemaDPDCA_Mac", BTN.ATENDER_ENVIAR);
    $("#btnBuscarProblemaDPDCA_Mac").button();
    estilizaBoton("#btnBuscarProblemaDPDCA_Mac", BTN.BUSCAR);  
    $("#btnNuevoProblemaDPDCA_Mac").button();
    estilizaBoton("#btnNuevoProblemaDPDCA_Mac", BTN.NUEVO);  
    $("#txtfechaTareaRealizadaDPDCA_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual
    });
    deshabilitarDPDCA_Mac(true);
    var area=$("#hddIdAreaDPDCA_Mac").val();
    listaTipoAreaSolicitudTodosDPDCA = listaTipoAreaSolicitud;
    cargarListaAreaDPDCA_Mac(listaTipoAreaSolicitudTodosDPDCA, $.grep(listaTipoAreaSolicitud,function(tarea){
        return tarea.id!=area;
    }));
    
    crearDialogMensajeConfirmacion("#dialog-NuevoProblemaDPDCA_Mac" , null, 
        function(){
            cargaDinamicoComercial($("#idFlujoDPDCA_Mac").val(), "nuevaAtencion", "#divDerivarProblemasDesdeCualquierArea",{
                idArea: area
            });
        }, null, "&#191; DESEA INGRESAR UN NUEVA PROBLEMA?");

    crearDialogMensajeConfirmacion("#dialog-DerivarProblemaDPDCA_Mac" , null, 
        function(){
            derivarProblemaDesdeCualquierArea();
        }, null, "&#191; Est&aacute; Seguro de derivar problema ?");            
        
    $("#btnNuevoProblemaDPDCA_Mac").click(function(){
        $("#dialog-NuevoProblemaDPDCA_Mac").dialog("open");
    }) ;
    
    $("#btnAtenderProblemaDPDCA_Mac").click(function (){
        $("#mensajeDPDCA_Mac").text("");
        var comp_atenderSolicitud = [
        {
            id:"#txtTareaAreaActualDPDCA_Mac",
            descripcion:"TAREA_REALIZADA"
        },
        {
            id:"#txtfechaTareaRealizadaDPDCA_Mac",
            descripcion:"FECHA_DE_TAREA_REALIZADA"
        },
        {
            id:"#txtIdAreaSiguienteDPDCA_Mac",
            descripcion:"&Aacute;REA_DERIVACI&Oacute;N"
        },

        {
            id:"#txtTareaAreaSiguienteDPDCA_Mac",
            descripcion:"TAREA_A_REALIZAR"
        },
        ];
        var mensaje = evaluarCamposVacios(comp_atenderSolicitud);
            
        if($.trim(mensaje).length!=0)
            $("#mensajeDPDCA_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
        else{
            var areaDestino=$.trim($("#txtIdAreaSiguienteDPDCA_Mac").val());                
            if(areaDestino==$.trim( $("#hddIdAreaDPDCA_Mac").val())){
                $("#mensajeDPDCA_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
                $("txtIdAreaSiguienteDPDCA_Mac").focus();
            }else{
                $("#mensajeDPDCA_Mac").html("");
                $("#dialog-DerivarProblemaDPDCA_Mac" ).dialog("open");
            }             
        }                
    });
    $("#btnBuscarProblemaDPDCA_Mac").click(function(){        
        $("#mensajeDPDCA_Mac").text("");
        limpiarDPDCA_Mac();
        if($("#txtNumProblemaBuscarDPDCA_Mac").val()!=''){
            funcion_ajax_carga_datos_problema_derivar_desde_cualquier_area($("#txtNumProblemaBuscarDPDCA_Mac").val(), $("#hddIdAreaDPDCA_Mac").val());
        }
        else{
            $("#mensajeDPDCA_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de PROBLEMA</span>"); 
            $("#txtNumProblemaBuscarDPDCA_Mac").focus();
        }        
    });        
}

function cargarListaAreaDPDCA_Mac(listaTipoAreaSolicitudTodos, listaTipoAreaSolicitud){    
    cargaDataAutoComp(listaTipoAreaSolicitudTodos,"#txtIdAreaActualDPDCA_Mac","#txtDescAreaActualDPDCA_Mac","#txtTareaAreaActualDPDCA_Mac");
    cargaDataAutoComp(listaTipoAreaSolicitud,"#txtIdAreaSiguienteDPDCA_Mac","#txtDescAreaSiguienteDPDCA_Mac","#txtTareaAreaSiguienteDPDCA_Mac");
}

function funcion_ajax_carga_datos_problema_derivar_desde_cualquier_area(numProblema,idArea){
    if($.trim(numProblema).length<1) return;    
    ajaxGeneral( "buscarDatosProblemaParaDerivarDesdeCualquierArea.htm", {
        numProblema:numProblema,
        areasPermitidas: ($("#derivarDesdeClienteDPDCA_Mac").val()=== "true" && $("#derivarDesdeOtrasAreasDPDCA_Mac").val()=== "true" ? "1": ($("#derivarDesdeClienteDPDCA_Mac").val()=== "true"? "2":"3"))
    }, function(){
        $("#btnBuscarProblemaDPDCA_Mac").blur();
        setMensaje("#mensajeDPDCA_Mac","BUSCANDO...",1);                    
        $("#btnBuscarProblemaDPDCA_Mac").button("option","disabled",true);
        $("#rowEstablecimientoDPDCA_Mac").hide();
        deshabilitarDPDCA_Mac(true);        
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                var datare = JSON.parse(datar);
                $("#mensajeDPDCA_Mac").html(mensaje);
                $("#txtNumProblemaDPDCA_Mac").val(numProblema);
                $("#codCatastralDPDCA_Mac").val(datare.codCatastral);
                $("#nomClienteDPDCA_Mac").val(datare.nombreCliente);
                $("#desProblemaDPDCA_Mac").val(datare.desReclamo);
                $("#direccionDPDCA_Mac").val(datare.direccion);                 
                asignarValorAC("#txtIdAreaActualDPDCA_Mac","#txtDescAreaActualDPDCA_Mac",datare.idAreaActualT);
                // SI EL AREA ACTUAL ES CLIENTE ENTONCES A LA UNICA AREA DONDE PUEDE SER DERIVADA ES A MAC (1)
                if(datare.idAreaActualT === '0')
                    cargaDataAutoComp(listaTipoAreaSolicitudTodosDPDCA.filter(function(e){
                        if(e.id === '1') return true; else return false;                    
                    }),"#txtIdAreaSiguienteDPDCA_Mac","#txtDescAreaSiguienteDPDCA_Mac","#txtTareaAreaSiguienteDPDCA_Mac");
                if(datare.idAreaActualT !== '1')
                    cargaDataAutoComp(listaTipoAreaSolicitudTodosDPDCA.filter(function(e){
                        if(e.id !== '0') return true; else return false;                    
                    }),"#txtIdAreaSiguienteDPDCA_Mac","#txtDescAreaSiguienteDPDCA_Mac","#txtTareaAreaSiguienteDPDCA_Mac");
                deshabilitarDPDCA_Mac(false);                                            
                $("#btnBuscarProblemaDPDCA_Mac").button("option","disabled",false);
                $("#txtTareaAreaActualDPDCA_Mac").focus();   
            }, function(mensaje){
                $("#mensajeDPDCA_Mac").html(mensaje);
                $("#txtNumProblemaBuscarDPDCA_Mac").focus();
                $("#btnBuscarProblemaDPDCA_Mac").button("option","disabled",false);
            }, function(mensaje){
                $("#mensajeDPDCA_Mac").html(mensaje);
                $("#btnBuscarProblemaDPDCA_Mac").button("option","disabled",false);
            });
    },   
    function(){
        $("#btnBuscarProblemaDPDCA_Mac").button('option','disabled',false);
    }, 
    function(){
        $("#btnBuscarProblemaDPDCA_Mac").button('option','disabled',false);
    });    
}

function derivarProblemaDesdeCualquierArea(){
    var data = {
        numProblema : $("#txtNumProblemaDPDCA_Mac").val(),
        fechaTareaRealizada : $("#txtfechaTareaRealizadaDPDCA_Mac").val(),
        //idAreaActual : $("#hddIdAreaDPDCA_Mac").val(),
        idAreaActual : $("#txtIdAreaActualDPDCA_Mac").val(),
        tareaAreaActual : $("#txtTareaAreaActualDPDCA_Mac").val(),
        idAreaSiguiente : $("#txtIdAreaSiguienteDPDCA_Mac").val(),
        tareaAreaSiguiente : $("#txtTareaAreaSiguienteDPDCA_Mac").val(),
        areasPermitidas : ($("#derivarDesdeClienteDPDCA_Mac").val()=== "true" && $("#derivarDesdeOtrasAreasDPDCA_Mac").val()=== "true" ? "1": ($("#derivarDesdeClienteDPDCA_Mac").val()=== "true"? "2":"3"))
    };
    ajaxGeneral("derivarProblema.htm", data, function(){              
        adcoui("#btnAtenderProblemaDPDCA_Mac",false);
        adcoui("#btnBuscarProblemaDPDCA_Mac",false);
        setMensaje("#mensajeDPDCA_Mac", "ATENDIENDO PROBLEMA...",1);    
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){                                     
            $("#mensajeDPDCA_Mac").html(msg);
            $("#btnAtenderProblemaDPDCA_Mac").button("option","disabled",true); 
            $("#btnBuscarProblemaDPDCA_Mac").button("option","disabled",true); 
            $("#txtNumProblemaBuscarDPDCA_Mac").attr("disabled",true);           
        }, function(msg){
            setMensaje("#mensajeDPDCA_Mac", msg,3);
            adcoui("#btnAtenderProblemaDPDCA_Mac",true);
        }, function(msg){
            setMensaje("#mensajeDPDCA_Mac", msg,3);
            adcoui("#btnAtenderProblemaDPDCA_Mac",true);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        setMensaje("#mensajeDPDCA_Mac", errorThrown,4);        
        adcoui("#btnAtenderProblemaDPDCA_Mac",true);
        adcoui("#btnBuscarProblemaDPDCA_Mac",true);
    }, function(){
        $("#btnNuevoProblemaDPDCA_Mac").focus();
    });
}


function deshabilitarDPDCA_Mac(valor){
    $("#txtfechaTareaRealizadaDPDCA_Mac").attr("disabled", valor); 
    $("#txtTareaAreaActualDPDCA_Mac").attr("disabled", valor); 
    $("#txtIdAreaSiguienteDPDCA_Mac").attr("disabled", valor); 
    $("#txtTareaAreaSiguienteDPDCA_Mac").attr("disabled", valor); 
    $("#txtfechaTareaRealizadaDPDCA_Mac").attr("disabled", valor); 
    $("#btnAtenderProblemaDPDCA_Mac").button("option","disabled", valor);
    $("#btnNuevoProblemaDPDCA_Mac").button("option","disabled", valor);
}

function limpiarDPDCA_Mac() {
    $("#divDataDPDCA_Mac input").val("");    
    $("#txtfechaTareaRealizadaDPDCA_Mac").val(""); 
    $("#txtTareaAreaActualDPDCA_Mac").val(""); 
    $("#txtIdAreaSiguienteDPDCA_Mac").val(""); 
    $("#txtDescAreaSiguienteDPDCA_Mac").val(""); 
    $("#txtTareaAreaSiguienteDPDCA_Mac").val(""); 
    $("#txtfechaTareaRealizadaDPDCA_Mac").val(""); 
}