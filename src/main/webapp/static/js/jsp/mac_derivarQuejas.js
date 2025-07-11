function inicializar_Mac_derivarQuejas(listaTipoAreaSolicitud, fechaActual){
    $("#rowEstablecimientoDQ_Mac").hide();
    
    saltoSiguiente("#txtNumQuejaBuscarDQ_Mac", "#btnBuscarQuejaDQ_Mac", 'num');
    saltoSiguiente("#txtTareaAreaActualDQ_Mac", "#txtfechaTareaRealizadaDQ_Mac");
    saltoSiguiente("#txtfechaTareaRealizadaDQ_Mac", "#txtIdAreaSiguienteDQ_Mac");
    saltoSiguiente("#txtIdAreaSiguienteDQ_Mac", "#txtTareaAreaSiguienteDQ_Mac");
    saltoSiguiente("#txtTareaAreaSiguienteDQ_Mac", "#btnDerivarQuejaDQ_Mac");

    
    var area=$("#hddIdAreaDQ_Mac").val();
    limitarCajaTexto("#txtTareaAreaActualDQ_Mac", 100);
    limitarCajaTexto("#txtTareaAreaSiguienteDQ_Mac", 100);
    $("#txtNumQuejaBuscarDQ_Mac").focus();
    setNoComillasJQ("#txtTareaAreaActualDQ_Mac");
    setNoComillasJQ("#txtTareaAreaSiguienteDQ_Mac");
    $("#btnDerivarQuejaDQ_Mac").button();
    estilizaBoton("#btnDerivarQuejaDQ_Mac", BTN.ATENDER_ENVIAR);
    $("#btnBuscarQuejaDQ_Mac").button();
    estilizaBoton("#btnBuscarQuejaDQ_Mac", BTN.BUSCAR);  
    $("#btnNuevoQuejaDQ_Mac").button();
    estilizaBoton("#btnNuevoQuejaDQ_Mac", BTN.NUEVO);  
    $("#txtfechaTareaRealizadaDQ_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual
    });
    deshabilitarDQ_Mac(true);
    cargarListaAreaDQ_Mac(area, listaTipoAreaSolicitud);
    
    crearDialogMensajeConfirmacion("#dialog-NuevoQuejaDQ_Mac" , null, 
        function(){
            cargaDinamicoComercial($("#idFlujoDQ_Mac").val(), "nuevaAtencion", "#divPadreAR_Fac",{
                idArea: $("#hddIdAreaDQ_Mac").val()
            });
        }, null, "&#191; DESEA INGRESAR NUEVA QUEJA?");

    crearDialogMensajeConfirmacion("#dialog-DerivarQuejaDQ_Mac" , null, 
        function(){
            derivarQueja();
        }, null, "&#191; Est&aacute; Seguro de derivar queja ?");
        
    deshabilitarDatosDQ_Mac(true);        
        
    $("#btnNuevoQuejaDQ_Mac").click(function(){
        $("#dialog-NuevoQuejaDQ_Mac").dialog("open");
    }) ;
    
    $("#btnDerivarQuejaDQ_Mac").click(function (){
        $("#mensajeDQ_Mac").text("");
        var comp_atenderSolicitud = [
        {
            id:"#txtTareaAreaActualDQ_Mac",
            descripcion:"TAREA_REALIZADA"
        },
        {
            id:"#txtfechaTareaRealizadaDQ_Mac",
            descripcion:"FECHA_DE_TAREA_REALIZADA"
        },
        {
            id:"#txtIdAreaSiguienteDQ_Mac",
            descripcion:"&Aacute;REA_DERIVACI&Oacute;N"
        },

        {
            id:"#txtTareaAreaSiguienteDQ_Mac",
            descripcion:"TAREA_A_REALIZAR"
        }
        ];
        var mensaje = evaluarCamposVacios(comp_atenderSolicitud);
            
        if($.trim(mensaje).length!=0)
            $("#mensajeDQ_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
        else{
            var areaDestino=$.trim($("#txtIdAreaSiguienteDQ_Mac").val());                
            if(areaDestino==$.trim( $("#hddIdAreaDQ_Mac").val())){
                $("#mensajeDQ_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
                $("txtIdAreaSiguienteDQ_Mac").focus();
            }else{
                $("#mensajeDQ_Mac").html("");
                $("#dialog-DerivarQuejaDQ_Mac" ).dialog("open");
            }             
        }                
    });
    $("#btnBuscarQuejaDQ_Mac").click(function(){        
        $("#mensajeDQ_Mac").text("");
        limpiarDQ_Mac();
        if($("#txtNumQuejaBuscarDQ_Mac").val()!=''){
            obtenerDatosQueja($("#txtNumQuejaBuscarDQ_Mac").val(), $("#hddIdAreaDQ_Mac").val());
        }
        else{
            $("#mensajeDQ_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de RECLAMO</span>"); 
            $("#txtNumQuejaBuscarDQ_Mac").focus();
        }        
    });
}

function obtenerDatosQueja(numQueja,idArea)
{
    if($.trim(numQueja).length<1){
        return;
    }
    ajaxGeneral( "buscarDatosQuejaParaDerivar.htm", {
        numQueja:numQueja,
        idArea:1
    }, function(){
        $("#btnBuscarQuejaDQ_Mac").blur();
        setMensaje("#mensajeDQ_Mac","BUSCANDO...",1);                    
        $("#btnBuscarQuejaDQ_Mac").button("option","disabled",true);
        $("#rowEstablecimientoDQ_Mac").hide();
        deshabilitarDQ_Mac(true);        
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                var datare = JSON.parse(datar);
                console.log(datare);
                $("#mensajeDQ_Mac").html(mensaje);
                $("#txtNumQuejaDQ_Mac").val(datare.numQueja);
                $("#txtNumReclamoProblemaDQ_Mac").val(datare.numReclamoProblema);
                $("#txtNumInscripcionDQ_Mac").val(datare.numInscripcion);
                $("#argumentoDQ_Mac").val(datare.fundamentoQueja);
                $("#desReclamoProblemaDQ_Mac").val(datare.descripcionRecPro);                 
                $("#nomClienteDQ_Mac").val(datare.cliente);                 
                $("#direccionClienteDQ_Mac").val(datare.direccionCliente);
                (datare.tipoDocumentoQueja=="1")?cambiarEtiquetas('PROBLEMA'):cambiarEtiquetas('RECLAMO');  
                deshabilitarDQ_Mac(false);                                            
                $("#btnBuscarQuejaDQ_Mac").button("option","disabled",false);
                $("#txtTareaAreaActualDQ_Mac").focus();   
            }, function(mensaje){
                $("#mensajeDQ_Mac").html(mensaje);
                $("#txtNumQuejaBuscarDQ_Mac").focus();
                $("#btnBuscarQuejaDQ_Mac").button("option","disabled",false);
            }, function(mensaje){
                $("#mensajeDQ_Mac").html(mensaje);
                $("#btnBuscarQuejaDQ_Mac").button("option","disabled",false);
            });
    },   
    function(){
        $("#btnBuscarQuejaDQ_Mac").button('option','disabled',false);
    }, 
    function(){
        $("#btnBuscarQuejaDQ_Mac").button('option','disabled',false);
    });    
}

function cargarListaAreaDQ_Mac(area, listaTipoAreaSolicitud){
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
    cargaDataAutoComp(listaTipoAreaSolicitudObject,"#txtIdAreaSiguienteDQ_Mac","#txtDescAreaSiguienteDQ_Mac","#txtTareaAreaSiguienteDQ_Mac");     
}

function derivarQueja(){
    var data = {
        numQueja : $("#txtNumQuejaDQ_Mac").val(),
        fechaTareaRealizada : $("#txtfechaTareaRealizadaDQ_Mac").val(),
        idAreaActual : $("#hddIdAreaDQ_Mac").val(),
        tareaAreaActual : $("#txtTareaAreaActualDQ_Mac").val(),
        idAreaSiguiente : $("#txtIdAreaSiguienteDQ_Mac").val(),
        tareaAreaSiguiente : $("#txtTareaAreaSiguienteDQ_Mac").val()        
    };
    ajaxGeneral("derivarQueja.htm", data, function(){              
        adcoui("#btnDerivarQuejaDQ_Mac",false);
        adcoui("#btnBuscarQuejaDQ_Mac",false);
        setMensaje("#mensajeDQ_Mac", "ATENDIENDO RECLAMO...",1);    
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeDQ_Mac").html(msg);
            $("#btnDerivarQuejaDQ_Mac").button("option","disabled",true); 
            $("#btnBuscarQuejaDQ_Mac").button("option","disabled",true); 
            $("#txtNumQuejaBuscarDQ_Mac").attr("disabled",true);            
        }, function(msg){
            setMensaje("#mensajeDQ_Mac", msg,3);
            adcoui("#btnDerivarQuejaDQ_Mac",true);
        }, function(msg){
            setMensaje("#mensajeDQ_Mac", msg,3);
            adcoui("#btnDerivarQuejaDQ_Mac",true);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        setMensaje("#mensajeDQ_Mac", errorThrown,4);        
        adcoui("#btnDerivarQuejaDQ_Mac",true);
        adcoui("#btnBuscarQuejaDQ_Mac",true);
    }, function(){
        $("#btnNuevoQuejaDQ_Mac").focus();
    });
}


function deshabilitarDQ_Mac(valor)
{
    $("#txtfechaTareaRealizadaDQ_Mac").attr("disabled", valor); 
    $("#txtTareaAreaActualDQ_Mac").attr("disabled", valor); 
    $("#txtIdAreaSiguienteDQ_Mac").attr("disabled", valor); 
    $("#txtTareaAreaSiguienteDQ_Mac").attr("disabled", valor); 
    $("#txtfechaTareaRealizadaDQ_Mac").attr("disabled", valor); 
    $("#btnDerivarQuejaDQ_Mac").button("option","disabled", valor);
    $("#btnNuevoQuejaDQ_Mac").button("option","disabled", valor);
}
function deshabilitarDatosDQ_Mac(valor){
    $("#txtNumQuejaDQ_Mac").attr("disabled", valor); 
    $("#codCatastralDQ_Mac").attr("disabled", valor); 
    $("#nomClienteDQ_Mac").attr("disabled", valor); 
    $("#desQuejaDQ_Mac").attr("disabled", valor); 
    $("#direccionDQ_Mac").attr("disabled", valor); 
}

function limpiarDQ_Mac() {
    $("#divDataDQ_Mac input").val("");    
    $("#txtfechaTareaRealizadaDQ_Mac").val(""); 
    $("#txtTareaAreaActualDQ_Mac").val(""); 
    $("#txtIdAreaSiguienteDQ_Mac").val(""); 
    $("#txtDescAreaSiguienteDQ_Mac").val(""); 
    $("#txtTareaAreaSiguienteDQ_Mac").val(""); 
    $("#txtfechaTareaRealizadaDQ_Mac").val(""); 
}