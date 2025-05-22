function inicializar_cat_derivarSolicitudes(listaTipoAreaSolicitud, fechaActual){
    $("#rowEstablecimientoDS_Mac").hide();
    
    saltoSiguiente("#txtNumBuscarSolicitudDS_Mac", "#btnBuscarSolicitudDS_Mac", 'num');
    saltoSiguiente("#txtTareaAreaActualDS_Mac", "#txtfechaTareaRealizadaDS_Mac");
    saltoSiguiente("#txtfechaTareaRealizadaDS_Mac", "#txtIdAreaSiguienteDS_Mac");
    saltoSiguiente("#txtIdAreaSiguienteDS_Mac", "#txtTareaAreaSiguienteDS_Mac");
    saltoSiguiente("#txtTareaAreaSiguienteDS_Mac", "#btnAtenderSolicitudDS_Mac");
    buscaEscogeDocumento({
        input:"#txtNumBuscarSolicitudDS_Mac",
        btn:"#btnBuscarSolicitudDS_Mac",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
    //saltoSiguiente("#btnAtenderSolicitudDS_Mac", "#btnNuevoSolicitudDS_Mac");
    //saltoSiguiente("#btnNuevoSolicitudDS_Mac", "#txtNumBuscarSolicitudDS_Mac");
    
    var area=$("#hddIdAreaDS_Mac").val();
    limitarCajaTexto("#txtTareaAreaActualDS_Mac", 100);
    limitarCajaTexto("#txtTareaAreaSiguienteDS_Mac", 100);
    $("#txtNumBuscarSolicitudDS_Mac").focus();
    setNoComillasJQ("#txtTareaAreaActualDS_Mac");
    setNoComillasJQ("#txtTareaAreaSiguienteDS_Mac");
    $("#btnAtenderSolicitudDS_Mac").button();
    estilizaBoton("#btnAtenderSolicitudDS_Mac", BTN.ATENDER_ENVIAR);
    $("#btnBuscarSolicitudDS_Mac").button();
    estilizaBoton("#btnBuscarSolicitudDS_Mac", BTN.BUSCAR);  
    $("#btnNuevoSolicitudDS_Mac").button();
    estilizaBoton("#btnNuevoSolicitudDS_Mac", BTN.NUEVO);  
    $("#txtfechaTareaRealizadaDS_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual,
        defaultDate: fechaActual
    });
    if(area == undefined){
        $("#mensajeBuscarDS_Mac").html("NO SE ESPECIFIC&Oacute; &Aacute;REA");
        $("#btnBuscarSolicitudDS_Mac").button("option","disabled",true);
        return;
    }
    deshabilitarDS_Mac(true);
    cargarListaAreaDS_Mac(area, listaTipoAreaSolicitud);
    
    if(globalSolicitudAtender!==undefined && globalSolicitudAtender!=null && globalSolicitudAtender!=''){
        $("#txtNumBuscarSolicitudDS_Mac").val(globalSolicitudAtender);
        setTimeout(function(){
            $("#btnBuscarSolicitudDS_Mac").click()
        },T_SMALL);
        globalSolicitudAtender='';

    }
    crearDialogMensajeConfirmacion("#dialog-NuevoSolicitud" , null, 
        function(){
            cargaDinamicoComercial($("#idFlujoDS_Mac").val(), "accionNuevoAtenderSolicitudes", "#divDerivarSolicitudes",{
                idArea: $("#hddIdAreaDS_Mac").val()
            });
        }, null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVA SOLICITUD ?");

    crearDialogMensajeConfirmacion("#dialog-DerivarSolicitud" , null, 
        function(){
            derivarSolicitud();
        }, null, "&#191; Est&aacute; Seguro de derivar solicitud ?");

    crearDialogMensajeConfirmacion("#dialog-ImprimirCartaAS" , null, 
        function(){
            $("#dialog-HacerCartAS").dialog("open");
        }, null, "&#191; Desea hacer carta de respuesta ?");

    $("#dialog-HacerCartAS").dialog({
        autoOpen: false,
        height: 330,
        width: 450,
        modal: true,
        resizable: false,
        buttons: {
            Imprimir: function() {
                imprimirCartaAS();
                $( this ).dialog( "close" );
                return false;
            },
            Cancelar: function() {
                $( this ).dialog( "close" );
            }
        }
    });
    deshabilitarDatosDS_Mac(true);        
        
    $("#btnNuevoSolicitudDS_Mac").click(function(){
        $("#dialog-NuevoSolicitud").dialog("open");
    }) ;
    
    $("#btnAtenderSolicitudDS_Mac").click(function (){
        $("#mensajeBuscarDS_Mac").text("");
        var comp_derivarSolicitud = [
        {   id:"#txtTareaAreaActualDS_Mac", descripcion:"TAREA_REALIZADA" },
        {   id:"#txtfechaTareaRealizadaDS_Mac", descripcion:"FECHA_DE_TAREA_REALIZADA" },
        {   id:"#txtIdAreaSiguienteDS_Mac", descripcion:"&Aacute;REA_DERIVACI&Oacute;N" },
        {   id:"#txtTareaAreaSiguienteDS_Mac", descripcion:"TAREA_A_REALIZAR" }
        ];
        var mensaje = evaluarCamposVacios(comp_derivarSolicitud);           
        if($.trim(mensaje).length!=0) $("#mensajeBuscarDS_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
        else{
            var areaDestino=$.trim($("#txtIdAreaSiguienteDS_Mac").val());                
            if(areaDestino==$.trim( $("#hddIdAreaDS_Mac").val())){
                $("#mensajeBuscarDS_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
                $("txtIdAreaSiguienteDS_Mac").focus();
            }else{
                $("#mensajeBuscarDS_Mac").html("");
                $("#dialog-DerivarSolicitud" ).dialog("open");
            }             
        }                
    });
    $("#btnBuscarSolicitudDS_Mac").click(function(){
        globalSolicitudAtender='';
        $("#mensajeBuscarDS_Mac").text("");
        if($("#txtNumBuscarSolicitudDS_Mac").val()!=''){
            funcion_ajax_carga_datos_solicitud($("#txtNumBuscarSolicitudDS_Mac").val(), $("#hddIdAreaDS_Mac").val());
        }
        else{
            $("#mensajeBuscarDS_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de Solicitud</span>"); 
            $("#txtNumBuscarSolicitudDS_Mac").focus();
        }        
    });
}

function funcion_ajax_carga_datos_solicitud(numSolicitud, idArea){
    console.log("11");
    if ($.trim(numSolicitud).length < 1) return;    
    ajaxGeneral("cargarDatosSolicitudParaDerivar.htm", {
        numSolicitud: numSolicitud,
        idArea: idArea
    }, function () {
        $("#btnBuscarSolicitudDS_Mac").blur();
        setMensaje("#mensajeBuscarDS_Mac", "BUSCANDO...", 1);
        $("#btnBuscarSolicitudDS_Mac").button("option", "disabled", true);
        $("#rowEstablecimientoDS_Mac").hide();
        deshabilitarDS_Mac(true);
        limpiarDS_Mac();
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, datar) {
                    var datare = JSON.parse(datar);
                    $("#mensajeBuscarDS_Mac").html(mensaje);
                    $("#txtNumSolicitudDS_Mac").val(numSolicitud);
                    $("#estadoSolDS_Mac").val(datare.estadoSolicitud.descripcion);
                    $("#codCatastralDS_Mac").val(datare.codCatastral);
                    $("#nomClienteDS_Mac").val(datare.nombreCliente);
                    var desSer = datare.servSolicitado,
                            serviSep = "";
                    try {
                        desSer = JSON.parse(desSer);
                        for (var i = 0; i < desSer.length; i++) {
                            serviSep = serviSep + desSer[i].ds + "<br/>";
                        }
                        $("#servSolicitadoDS_Mac").html(serviSep);
                    } catch (e) {
                        $("#servSolicitadoDS_Mac").html(datare.servSolicitado);
                    }
                    $("#direccionDS_Mac").val(datare.direccion);
                    if (datare.descripcionEstablecimiento != null && $.trim(datare.descripcionEstablecimiento).length > 0) {
                        $("#establecimientoDS_Mac").val(datare.descripcionEstablecimiento);
                        $("#rowEstablecimientoDS_Mac").show();
                    }
                    deshabilitarDS_Mac(false);
                    $("#btnBuscarSolicitudDS_Mac").button("option", "disabled", false);
                    $("#txtTareaAreaActualDS_Mac").focus();
                }, function (mensaje) {
            $("#mensajeBuscarDS_Mac").html(mensaje);
            $("#txtNumBuscarSolicitudDS_Mac").focus();
            $("#btnBuscarSolicitudDS_Mac").button("option", "disabled", false);
        }, function (mensaje) {
            $("#mensajeBuscarDS_Mac").html(mensaje);
            $("#btnBuscarSolicitudDS_Mac").button("option", "disabled", false);
        });
    },
            function () {
                $("#btnBuscarSolicitudDS_Mac").button('option', 'disabled', false);
            },
            function () {
                $("#btnBuscarSolicitudDS_Mac").button('option', 'disabled', false);
            });
}

function cargarListaAreaDS_Mac(area, listaTipoAreaSolicitud){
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
    cargaDataAutoComp(listaTipoAreaSolicitudObject,"#txtIdAreaSiguienteDS_Mac","#txtDescAreaSiguienteDS_Mac","#txtTareaAreaSiguienteDS_Mac");
}

function imprimirCartaAS(){
    deshabilitarDatosDS_Mac(false);
    $("#txtmsg1CartaAS").val($("#txt_hacercartaAS_1").val());
    $("#txtmsg2CartaAS").val($("#txt_hacercartaAS_2").val());
    $("#msjReporteCarta").text("");        
    $.download('GenerarRep_Carta.htm','filename=reporte&format=pdf&txtNumSolicitudDS_Mac='+$("#txtNumSolicitudDS_Mac").val()+'&nomClienteDS_Mac='+$("#nomClienteDS_Mac").val()+'&codCatastralDS_Mac='+$("#codCatastralDS_Mac").val()+'&servSolicitadoDS_Mac='+$("#servSolicitadoDS_Mac").val()+'&direccionDS_Mac='+$("#direccionDS_Mac").val()+'&txtmsg1CartaAS='+$("#txtmsg1CartaAS").val()+'&txtmsg2CartaAS='+$("#txtmsg2CartaAS").val(),"btnAtenderSolicitudDS_Mac","msjReporteCarta");
    limpiarDS_Mac();   
    deshabilitarDS_Mac(true);
    deshabilitarDatosDS_Mac(true);
}
function derivarSolicitud(){
//    var data = new Object ();
//    data.numSolicitud = $("#txtNumSolicitudDS_Mac").val();
//    data.fechaTareaRealizada = $("#txtfechaTareaRealizadaDS_Mac").val();
//    data.idAreaActual = $("#hddIdAreaDS_Mac").val();
//    data.tareaAreaActual = $("#txtTareaAreaActualDS_Mac").val();
//    data.idAreaSiguiente = $("#txtIdAreaSiguienteDS_Mac").val();
//    data.tareaAreaSiguiente = $("#txtTareaAreaSiguienteDS_Mac").val();        
    ajaxGeneral("derivarSolicitud.htm", {
        numSolicitud : $("#txtNumSolicitudDS_Mac").val(),
        fechaTareaRealizada : $("#txtfechaTareaRealizadaDS_Mac").val(),
        idAreaActual : $("#hddIdAreaDS_Mac").val(),
        tareaAreaActual : $("#txtTareaAreaActualDS_Mac").val(),
        idAreaSiguiente : $("#txtIdAreaSiguienteDS_Mac").val(),
        tareaAreaSiguiente : $("#txtTareaAreaSiguienteDS_Mac").val()
    }, function(){              
        adcoui("#btnAtenderSolicitudDS_Mac",false);
        adcoui("#btnBuscarSolicitudDS_Mac",false);
        setMensaje("#mensajeBuscarDS_Mac", "DERIVANDO SOLICITUD...",1);    
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){                            
            if($("#btnBusTodSolMAS").length>0) $("#btnBusTodSolMAS").click();
            $("#mensajeBuscarDS_Mac").html(msg);
            $("#btnAtenderSolicitudDS_Mac").button("option","disabled",true); 
            $("#btnBuscarSolicitudDS_Mac").button("option","disabled",true); 
            $("#txtNumBuscarSolicitudDS_Mac").attr("disabled",true);
            if( $("#hddIdAreaDS_Mac").val()==1 && $("a:contains('SOLICITUDES PENDIENTES')").length>0) inicioSP_Mac();            
            $("#btnNuevoSolicitudDS_Mac").focus();
        }, function(msg){
            setMensaje("#mensajeBuscarDS_Mac", msg,3);
            adcoui("#btnAtenderSolicitudDS_Mac",true);
        }, function(msg){
            setMensaje("#mensajeBuscarDS_Mac", msg,3);
            adcoui("#btnAtenderSolicitudDS_Mac",true);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        setMensaje("#mensajeBuscarDS_Mac", errorThrown,4);        
        adcoui("#btnAtenderSolicitudDS_Mac",true);
        adcoui("#btnBuscarSolicitudDS_Mac",true);
    }, function(){
        $("#btnNuevoSolicitudDS_Mac").focus();
    });
}


function deshabilitarDS_Mac(valor)
{
    $("#txtfechaTareaRealizadaDS_Mac").attr("disabled", valor); 
    $("#txtTareaAreaActualDS_Mac").attr("disabled", valor); 
    $("#txtIdAreaSiguienteDS_Mac").attr("disabled", valor); 
    $("#txtTareaAreaSiguienteDS_Mac").attr("disabled", valor); 
    $("#txtfechaTareaRealizadaDS_Mac").attr("disabled", valor);     
    $("#btnAtenderSolicitudDS_Mac").button("option","disabled", valor);
    $("#btnNuevoSolicitudDS_Mac").button("option","disabled", valor);
}
function deshabilitarDatosDS_Mac(valor){
    $("#txtNumSolicitudDS_Mac").attr("disabled", valor); 
    $("#codCatastralDS_Mac").attr("disabled", valor); 
    $("#nomClienteDS_Mac").attr("disabled", valor); 
    $("#estadoSolDS_Mac").attr("disabled", valor); 
    
    $("#servSolicitadoDS_Mac").attr("disabled", valor); 
    $("#direccionDS_Mac").attr("disabled", valor); 
}

function limpiarDS_Mac() {
    $("#txtNumSolicitudDS_Mac").val(""); 
    $("#codCatastralDS_Mac").val(""); 
    $("#nomClienteDS_Mac").val(""); 
    $("#estadoSolDS_Mac").val("");     
    $("#servSolicitadoDS_Mac").html("");     
    $("#direccionDS_Mac").val("");        
    $("#txtfechaTareaRealizadaDS_Mac").val(""); 
    $("#txtTareaAreaActualDS_Mac").val(""); 
    $("#txtIdAreaSiguienteDS_Mac").val(""); 
    $("#txtDescAreaSiguienteDS_Mac").val(""); 
    $("#txtTareaAreaSiguienteDS_Mac").val(""); 
    $("#txtfechaTareaRealizadaDS_Mac").val(""); 
//    $("#txtNumBuscarSolicitudDS_Mac").val("");     
}