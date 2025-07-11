var nuevoConsuCronoFactu_Fac;
var fechaHoyConsuCronoFactu_Fac;
var datosCronCargConsuCronoFactu_Fac;
function inicializar_fac_consultarCronogramaFacturacion(periodo, fecha, listaProvincias,usuarioProvincia,usuarioDistrito){
    crearComponentesConsuCronoFactu_Fac(usuarioProvincia,usuarioDistrito,periodo);
    asignarEventosConsuCronoFactu_Fac(fecha, listaProvincias,usuarioProvincia,usuarioDistrito);
    iniciarConsuCronoFactu_Fac();
    nuevoConsuCronoFactu_Fac = true;
    fechaHoyConsuCronoFactu_Fac = fecha;
    adcoui("#btnImprimirConsuCronoFactu_Fac", false)
}

function crearComponentesConsuCronoFactu_Fac(usuarioProvincia,usuarioDistrito,periodo){
    $("#btnNuevoConsuCronoFactu_Fac").button();
    $("#btnImprimirConsuCronoFactu_Fac").button();
    $("#btnBuscarConsuCronoFactu_Fac").button();
    $("#btnCerrarConsuCronoFactu_Fac").button();
    
    estilizaBoton("#btnNuevoConsuCronoFactu_Fac", BTN.NUEVO);
    estilizaBoton("#btnImprimirConsuCronoFactu_Fac", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarConsuCronoFactu_Fac", BTN.BUSCAR);
    estilizaBoton("#btnCerrarConsuCronoFactu_Fac", BTN.CANCELAR);
    
    crearDialogMensajeConfirmacion("#dialog-nuevoConsuCronoFactu_Fac" ,null,
        function(){
            cargaDinamicoComercial($('#idFlujoConsuCronoFactu_Fac').val(), 'recargar', '#divConsultarCronogramaFact');
        }, 
        null, "\u00BF DESEA CONSULTAR UN NUEVO CRONOGRAMA DE FACTURACI&Oacute;N?");  
        
    crearDialogMensajeConfirmacion("#dialog-cerrarConsuCronoFactu_Fac" ,null,
        function(){
            cerrarPestania();
        }, 
        null, "\u00BF DESEA SALIR DE CONSULTAR CRONOGRAMA DE FACTURACI&Oacute;N?");        
    var siguiente = "";    
    if(usuarioProvincia == 0 && usuarioDistrito == 0){
        siguiente = "#txtIdProvinciaConsuCronoFactu_Fac";            
    }else{
        if(usuarioDistrito == 0){
            siguiente = "#txtIdDistritoConsuCronoFactu_Fac";    
        }else{
            siguiente = "#txtIdCicloConsuCronoFactu_Fac";    
        }
    }
    crearPeriodo("#txtIdMesConsuCronoFactu_Fac","#txtHPeriodoConsuCronoFactu_Fact","#txtIdAnioConsuCronoFactu_Fac", "#txtHPeriodoConsuCronoFactu_Fact",periodo, null, true);
}

function asignarEventosConsuCronoFactu_Fac(fecha, listaProvincias,usuarioProvincia,usuarioDistrito){
    saltoSiguiente("#txtIdCicloConsuCronoFactu_Fac", "#btnBuscarConsuCronoFactu_Fac");
    saltoSiguiente("#txtIdDistritoConsuCronoFactu_Fac", "#txtIdCicloConsuCronoFactu_Fac");    
    saltoSiguiente("#txtIdAnioConsuCronoFactu_Fac", "#txtIdMesConsuCronoFactu_Fac");    
    saltoSiguiente("#txtIdMesConsuCronoFactu_Fac", "#txtIdProvinciaConsuCronoFactu_Fac"); 
    
    saltoSiguiente("#txtFechaInicioCicloConsuCronoFactu_Fac", "#txtFechaFinCicloConsuCronoFactu_Fac");
    saltoSiguiente("#txtFechaFinCicloConsuCronoFactu_Fac", "#txtFechaInicioTLConsuCronoFactu_Fac");
    saltoSiguiente("#txtFechaInicioTLConsuCronoFactu_Fac", "#txtFechaFinTLConsuCronoFactu_Fac");
    saltoSiguiente("#txtFechaFinTLConsuCronoFactu_Fac", "#txtFechaFactConsuCronoFactu_Fac");   
    saltoSiguiente("#txtFechaFactConsuCronoFactu_Fac", "#txtFechaVencRecConsuCronoFactu_Fac");
    saltoSiguiente("#txtFechaVencRecConsuCronoFactu_Fac", "#txtFechaVencRecConvenioConsuCronoFactu_Fac");
    saltoSiguiente("#txtFechaVencRecConvenioConsuCronoFactu_Fac", "#txtFechaInicioCortesConsuCronoFactu_Fac");       
    saltoSiguiente("#txtFechaInicioCortesConsuCronoFactu_Fac", "#txtFechaInicioEmiRecibosConsuCronoFactu_Fac");
    saltoSiguiente("#txtFechaInicioEmiRecibosConsuCronoFactu_Fac", "#txtFechaFinCortesConsuCronoFactu_Fac");
    saltoSiguiente("#txtFechaInicioCortesConsuCronoFactu_Fac", "#txtFechaFinEmiRecibosConsuCronoFactu_Fac");
    
    $("#btnNuevoConsuCronoFactu_Fac").click(function(){
        $("#dialog-nuevoConsuCronoFactu_Fac").dialog("open");
    });
    $("#btnCerrarConsuCronoFactu_Fac").click(function(){
        $("#dialog-cerrarConsuCronoFactu_Fac").dialog("open");
    });
    
    $("#btnImprimirConsuCronoFactu_Fac").click(function(){
        var dataToSend = $.param(getDataCabeceraConsuCronoFactu_Fac());
        $.download('imprimirCronogramaFacturacion.htm','filename=DuplicadoContrato&format=pdf&'+dataToSend,"btnImprimirConsuCronoFactu_Fac","mensajeConsuCronoFactu_Fac","GENERANDO CRONOGRAMA", "CRONOGRAMA GENERADO SATISFACTORIAMENTE","OCURRIO UN ERROR AL GENERAR CRONOGRAMA");
    });
    
    $("#btnBuscarConsuCronoFactu_Fac").click(function(){
        evaluarBuscarConsuCronoFactu_Fac();
    });
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaConsuCronoFactu_Fac",
        descCompProvincia : "#txtDescProvinciaConsuCronoFactu_Fac",
        idCompDistrito : "#txtIdDistritoConsuCronoFactu_Fac",
        descCompDistrito : "#txtDescDistritoConsuCronoFactu_Fac",
        idCompSiguiente : "#txtIdCicloConsuCronoFactu_Fac",
        funcionDistrito : funcionDistritoAutoCompConsuCronoFactu_Fac
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function evaluarBuscarConsuCronoFactu_Fac(){
    
    var campos = [{
        id:"#txtIdAnioConsuCronoFactu_Fac",
        descripcion:"A&Ntilde;O"
    },{
        id:"#txtIdMesConsuCronoFactu_Fac",
        descripcion:"MES"
    },{
        id:"#txtIdProvinciaConsuCronoFactu_Fac",
        descripcion:"PROVINCIA"
    },{
        id:"#txtIdDistritoConsuCronoFactu_Fac",
        descripcion:"DISTRITO"
    },{
        id:"#txtIdCicloConsuCronoFactu_Fac", 
        descripcion:"CICLO"
    }];
    
    var mensaje = evaluarCamposVacios(campos);
    if(mensaje.length!==0){
        setMensaje("#mensajeConsuCronoFactu_Fac", "CAMPOS FALTANTES: "+mensaje, 3);
        return;
    }
    
    var dataPost = getDataConsultaConsuCronoFactu_Fac();
    var exito = false;
    var existeError = false;
    ajaxGeneral("buscarCronogramaFacturacion.htm", dataPost, function(){
        setMensaje("#mensajeConsuCronoFactu_Fac", "BUSCANDO CRONOGRAMA... ", 1);
        adcoui("#btnBuscarConsuCronoFactu_Fac", false);
        datosCronCargConsuCronoFactu_Fac = null;
        nuevoConsuCronoFactu_Fac = true;
        limpiarDatosConsuCronoFactu_Fac();
        setEstadosConsultaConsuCronoFactu_Fac(true);
        adcoui("#btnImprimirConsuCronoFactu_Fac",false);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            exito = true;
            nuevoConsuCronoFactu_Fac = false;
            data = JSON.parse(data);
            llenarDatosConsuCronoFactu_Fac(data);
            setEstadosConsultaConsuCronoFactu_Fac(false);
            llenarDatosCabeceraConsuCronoFactu_Fac();
            adcoui("#btnImprimirConsuCronoFactu_Fac",true);
            $("#txtFechaInicioCicloConsuCronoFactu_Fac").focus();            
            setMensaje("#mensajeConsuCronoFactu_Fac", mensaje, 2);
        }, function(error){
             setMensaje("#mensajeConsuCronoFactu_Fac", error, 3);
        }, function(error){
            setMensaje("#mensajeConsuCronoFactu_Fac", error, 3);
        });
    }, function(a,b,error){        
        setMensaje("#mensajeConsuCronoFactu_Fac", error, 3);
    }, function(){
        adcoui("#btnBuscarConsuCronoFactu_Fac", true);
    });
}

function llenarDatosCabeceraConsuCronoFactu_Fac(){
    $("#lblAnioConsuCronoFactu_Fac").html($("#txtIdAnioConsuCronoFactu_Fac").val());
    $("#lblMesConsuCronoFactu_Fac").html($("#txtIdMesConsuCronoFactu_Fac").val());
    $("#lblIdProvinciaConsuCronoFactu_Fac").html($("#txtIdProvinciaConsuCronoFactu_Fac").val());
    $("#lblProvinciaConsuCronoFactu_Fac").html($("#txtDescProvinciaConsuCronoFactu_Fac").val());
    $("#lblIdDistritoConsuCronoFactu_Fac").html($("#txtIdDistritoConsuCronoFactu_Fac").val());
    $("#lblDistritoConsuCronoFactu_Fac").html($("#txtDescDistritoConsuCronoFactu_Fac").val());
    $("#lblIdCicloConsuCronoFactu_Fac").html($("#txtIdCicloConsuCronoFactu_Fac").val());
    $("#lblCicloConsuCronoFactu_Fac").html($("#txtDescCicloConsuCronoFactu_Fac").val());
}

function setEstadosConsultaConsuCronoFactu_Fac(modo){
    $("#divDatosConsuCronoFactu_Fac").find(":input").each(function(){        
        $(this).attr("disabled",modo);
    });
}

function limpiarDatosConsuCronoFactu_Fac(){
    $("#divDatosConsuCronoFactu_Fac").find(":input").each(function(){        
        $(this).val("");
    });
    $("#lblAnioConsuCronoFactu_Fac").html("");
    $("#lblMesConsuCronoFactu_Fac").html("");
    $("#lblIdProvinciaConsuCronoFactu_Fac").html("");
    $("#lblProvinciaConsuCronoFactu_Fac").html("");
    $("#lblIdDistritoConsuCronoFactu_Fac").html("");
    $("#lblDistritoConsuCronoFactu_Fac").html("");
    $("#lblIdCicloConsuCronoFactu_Fac").html("");
    $("#lblCicloConsuCronoFactu_Fac").html("");
}

function llenarDatosConsuCronoFactu_Fac(data){
    $("#txtFechaInicioTLConsuCronoFactu_Fac").val(data.fechaInicioTomaLecturas);
    $("#txtFechaFinTLConsuCronoFactu_Fac").val(data.fechaFinTomaLecturas);
    $("#txtFechaFactConsuCronoFactu_Fac").val(data.fechaFacturacion);
    $("#txtFechaInicioCortesConsuCronoFactu_Fac").val(data.fechaInicioCortes);
    $("#txtFechaFinCortesConsuCronoFactu_Fac").val(data.fechaFinCortes);
    $("#txtFechaInicioCicloConsuCronoFactu_Fac").val(data.fechaInicioCiclo);
    $("#txtFechaFinCicloConsuCronoFactu_Fac").val(data.fechaFinCiclo);
    $("#txtFechaVencRecConsuCronoFactu_Fac").val(data.fechaVencimientoRecibos);
    $("#txtFechaVencRecConvenioConsuCronoFactu_Fac").val(data.fechaVencimientoRecibosConvenio);
    $("#txtFechaInicioEmiRecibosConsuCronoFactu_Fac").val(data.fechaInicioEmisionRecibos);
    $("#txtFechaFinEmiRecibosConsuCronoFactu_Fac").val(data.fechaFinEmisionRecibos);
}

function getDataConsultaConsuCronoFactu_Fac(){
    return {
        anio:$("#txtIdAnioConsuCronoFactu_Fac").val(), 
        mes:$("#txtIdMesConsuCronoFactu_Fac").val(), 
        idProvincia:$("#txtIdProvinciaConsuCronoFactu_Fac").val(),
        idDistrito:$("#txtIdDistritoConsuCronoFactu_Fac").val(), 
        idCiclo:$("#txtIdCicloConsuCronoFactu_Fac").val()  
    };
}

function getDataCabeceraConsuCronoFactu_Fac(){
    return {
        idProvincia: $("#lblIdProvinciaConsuCronoFactu_Fac").html(),
        idDistrito: $("#lblIdDistritoConsuCronoFactu_Fac").html(),
        idCiclo: $("#lblIdCicloConsuCronoFactu_Fac").html(),
        anio: $("#lblAnioConsuCronoFactu_Fac").html(),
        mes: $("#lblMesConsuCronoFactu_Fac").html()
    };
}

function iniciarConsuCronoFactu_Fac(){
    $("#mensajeConsuCronoFactu_Fac").html("<span  class='lbinfo'>INGRESE PERIODO, PROVINCIA, DISTRITO Y CICLO PARA BUSCAR UN CRONOGRAMA</span>");
    setEstadosConsultaConsuCronoFactu_Fac(true);    
}

function funcionDistritoAutoCompConsuCronoFactu_Fac(idProvincia){
    return function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloConsuCronoFactu_Fac", "#txtDescCicloConsuCronoFactu_Fac", "#btnBuscarConsuCronoFactu_Fac");
    };
}