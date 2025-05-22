/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var nuevoRCF_Fac;
var fechaHoyRCF_Fac;
var datosCronCargRCF_Fac;
function inicializar_fac_registrarCronogramaFacturacion(periodo, fecha, listaProvincias,usuarioProvincia,usuarioDistrito){
    crearComponentesRCF_Fac(usuarioProvincia,usuarioDistrito,periodo);
    asignarEventosRCF_Fac(fecha, listaProvincias,usuarioProvincia,usuarioDistrito);
    iniciarRCF_Fac();
    nuevoRCF_Fac = true;
    fechaHoyRCF_Fac = fecha;
    adcoui("#btnImprimirRCF_Fac", false)
}

function crearComponentesRCF_Fac(usuarioProvincia,usuarioDistrito,periodo){
    $("#btnGuardarRCF_Fac").button();
    $("#btnNuevoRCF_Fac").button();
    $("#btnImprimirRCF_Fac").button();
    $("#btnBuscarRCF_Fac").button();
    $("#btnCerrarRCF_Fac").button();
    
    estilizaBoton("#btnNuevoRCF_Fac", BTN.NUEVO);
    estilizaBoton("#btnGuardarRCF_Fac", BTN.GUARDAR);
    estilizaBoton("#btnImprimirRCF_Fac", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarRCF_Fac", BTN.BUSCAR);
    estilizaBoton("#btnCerrarRCF_Fac", BTN.CANCELAR);
    
    crearDialogMensajeConfirmacion("#dialog-guardarRCF_Fac", null,
        function(){
            guardarProgramaFactRCF_Fac();            
        },
        null, "\u00BF SEGURO QUE DESEA GUARDAR EL PROGRAMA DE FACTURACI&Oacute;N?");
        
    crearDialogMensajeConfirmacion("#dialog-nuevoRCF_Fac" ,null,
        function(){
            cargaDinamicoComercial($('#idFlujoRCF_Fac').val(), 'recargar', '#divGenerarProgramaFact');
        }, 
        null, "\u00BF DESEA ADMINISTRAR UN NUEVO CRONOGRAMA DE FACTURACI&Oacute;N?");    
        
    crearDialogMensajeConfirmacion("#dialog-ingresoDatosCargadosRCF_Fac" ,null,
        function(){
            llenarDatosRCF_Fac(datosCronCargRCF_Fac);
            setEstadosConsultaRCF_Fac(false);
            llenarDatosCabeceraRCF_Fac();            
            $("#txtFechaInicioCicloRCF_Fac").focus();
            setMensaje("#mensajeRCF_Fac", "FECHAS CARGADAS. VERIFIQUE Y/O MODIFIQUE LAS FECHAS", 2);
        }, 
        function(){
            setEstadosConsultaRCF_Fac(false);
            llenarDatosCabeceraRCF_Fac();
            $("#txtFechaInicioCicloRCF_Fac").focus();   
            setMensaje("#mensajeRCF_Fac", "INGRESE LAS FECHAS CORRESPONDIENTES DEL CRONOGRAMA", 2);
            $("#dialog-ingresoDatosCargadosRCF_Fac").dialog("close");
        }, "CRONOGRAMA NO ENCONTRADO. <br> \u00BF DESEA CARGAR FECHAS APROXIMADAS EN RELACION AL CRONOGRAMA INMEDIATO ANTERIOR?");    
        
    crearDialogMensajeConfirmacion("#dialog-cerrarRCF_Fac" ,null,
        function(){
            cerrarPestania();
        }, 
        null, "\u00BF DESEA SALIR DE ADMINISTRAR CRONOGRAMA DE FACTURACI&Oacute;N?");        
    var siguiente = "";    
    if(usuarioProvincia == 0 && usuarioDistrito == 0){
        siguiente = "#txtIdProvinciaRCF_Fac";            
    }else{
        if(usuarioDistrito == 0){
            siguiente = "#txtIdDistritoRCF_Fac";    
        }else{
            siguiente = "#txtIdCicloRCF_Fac";    
        }
    }    
    //cargaDataAutoComp(listaAnio,"#txtIdAnioRCF_Fac" ,"#txtDescAnioRCF_Fac","#btnGenerarREP",null, null, "20001");
    //cargaDataAutoComp(listaMes,"#txtIdMesRCF_Fac" ,"#txtDescMesRCF_Fac",siguiente,null, null, "20002");    
    
    crearPeriodo("#txtIdMesRCF_Fac","#txtHPeriodoRCF_Fact","#txtIdAnioRCF_Fac", "#txtHPeriodoRCF_Fact",periodo, null, true); 
//    if(periodo !== null){
//        asignarValorAC("#txtIdAnioRCF_Fac", "#txtDescAnioRCF_Fac", periodo.anio);
//        asignarValorAC("#txtIdMesRCF_Fac", "#txtDescMesRCF_Fac", "0"+periodo.mes);  
//    }    
}

function asignarEventosRCF_Fac(fecha, listaProvincias,usuarioProvincia,usuarioDistrito){
    controlaFechasRCF_Fac(fecha);
    saltoSiguiente("#txtIdCicloRCF_Fac", "#btnBuscarRCF_Fac");
    saltoSiguiente("#txtIdDistritoRCF_Fac", "#txtIdCicloRCF_Fac");    
    saltoSiguiente("#txtIdAnioRCF_Fac", "#txtIdMesRCF_Fac");    
    saltoSiguiente("#txtIdMesRCF_Fac", "#txtIdProvinciaRCF_Fac"); 
    
    saltoSiguiente("#txtFechaInicioCicloRCF_Fac", "#txtFechaFinCicloRCF_Fac");
    saltoSiguiente("#txtFechaFinCicloRCF_Fac", "#txtFechaInicioTLRCF_Fac");
    saltoSiguiente("#txtFechaInicioTLRCF_Fac", "#txtFechaFinTLRCF_Fac");
    saltoSiguiente("#txtFechaFinTLRCF_Fac", "#txtFechaFactRCF_Fac");   
    saltoSiguiente("#txtFechaFactRCF_Fac", "#txtFechaVencRecRCF_Fac");
    saltoSiguiente("#txtFechaVencRecRCF_Fac", "#txtFechaVencRecConvenioRCF_Fac");
    saltoSiguiente("#txtFechaVencRecConvenioRCF_Fac", "#txtFechaInicioCortesRCF_Fac");       
    saltoSiguiente("#txtFechaInicioCortesRCF_Fac", "#txtFechaInicioEmiRecibosRCF_Fac");
    saltoSiguiente("#txtFechaInicioEmiRecibosRCF_Fac", "#txtFechaFinCortesRCF_Fac");
    saltoSiguiente("#txtFechaInicioCortesRCF_Fac", "#txtFechaFinEmiRecibosRCF_Fac");
    saltoSiguiente("#txtFechaFinEmiRecibosRCF_Fac", "#btnGuardarRCF_Fac");
    
    $("#btnGuardarRCF_Fac").click(function(){
        verificarDatosProgramaFactRCF_Fac();
    });
    $("#btnNuevoRCF_Fac").click(function(){
        $("#dialog-nuevoRCF_Fac").dialog("open");
    });
    $("#btnCerrarRCF_Fac").click(function(){
        $("#dialog-cerrarRCF_Fac").dialog("open");
    });
    
    $("#btnImprimirRCF_Fac").click(function(){
        var dataToSend = $.param(getDataCabeceraRCF_Fac());
        $.download('imprimirCronogramaFacturacion.htm','filename=DuplicadoContrato&format=pdf&'+dataToSend,"btnImprimirRCF_Fac","mensajeRCF_Fac","GENERANDO CRONOGRAMA", "CRONOGRAMA GENERADO SATISFACTORIAMENTE","OCURRIO UN ERROR AL GENERAR CRONOGRAMA");
    });
    
    $("#btnBuscarRCF_Fac").click(function(){
        evaluarBuscarRCF_Fac();
    });
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaRCF_Fac",
        descCompProvincia : "#txtDescProvinciaRCF_Fac",
        idCompDistrito : "#txtIdDistritoRCF_Fac",
        descCompDistrito : "#txtDescDistritoRCF_Fac",
        idCompSiguiente : "#txtIdCicloRCF_Fac",
        funcionDistrito : funcionDistritoAutoCompFac_RCF
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function evaluarBuscarRCF_Fac(){
    
    var campos = [{
        id:"#txtIdAnioRCF_Fac",
        descripcion:"A&Ntilde;O"
    },{
        id:"#txtIdMesRCF_Fac",
        descripcion:"MES"
    },{
        id:"#txtIdProvinciaRCF_Fac",
        descripcion:"PROVINCIA"
    },{
        id:"#txtIdDistritoRCF_Fac",
        descripcion:"DISTRITO"
    },{
        id:"#txtIdCicloRCF_Fac", 
        descripcion:"CICLO"
    }];
    
    var mensaje = evaluarCamposVacios(campos);
    if(mensaje.length!==0){
        setMensaje("#mensajeRCF_Fac", "CAMPOS FALTANTES: "+mensaje, 3);
        return;
    }
    
    var dataPost = getDataConsultaRCF_Fac();
    var exito = false;
    var existeError = false;
    ajaxGeneral("buscarCronogramaFacturacion.htm", dataPost, function(){
        setMensaje("#mensajeRCF_Fac", "BUSCANDO CRONOGRAMA... ", 1);
        adcoui("#btnBuscarRCF_Fac", false);
        datosCronCargRCF_Fac = null;
        nuevoRCF_Fac = true;
        limpiarDatosRCF_Fac();
        setEstadosConsultaRCF_Fac(true);
        adcoui("#btnImprimirRCF_Fac",false);
        adcoui("#btnGuardarRCF_Fac",false);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            exito = true;
            nuevoRCF_Fac = false;
            data = JSON.parse(data);
            llenarDatosRCF_Fac(data);
            setEstadosConsultaRCF_Fac(false);
            filtrarFechasEdicionRCF_Fac(data);
            llenarDatosCabeceraRCF_Fac();
            adcoui("#btnImprimirRCF_Fac",true);
            $("#txtFechaInicioCicloRCF_Fac").focus();            
            setMensaje("#mensajeRCF_Fac", mensaje, 2);
        }, function(error){
            var datare = JSON.parse(datar);
            if(datare.data!=""){
                nuevoRCF_Fac = true;
                exito = true;
                datosCronCargRCF_Fac = JSON.parse(datare.data);
                $("#dialog-ingresoDatosCargadosRCF_Fac").dialog("open");
            }else{
                existeError = ( error.indexOf("ERROR::"))!=-1? true:false;
                setMensaje("#mensajeRCF_Fac", error, 0);
            }
        }, function(error){
            setMensaje("#mensajeRCF_Fac", error, 0);
        });
    }, function(a,b,error){        
        setMensaje("#mensajeRCF_Fac", error, 0);
    }, function(){
        adcoui("#btnBuscarRCF_Fac", true);
        if(exito===false && existeError === false){
            setEstadosConsultaRCF_Fac(false);
            llenarDatosCabeceraRCF_Fac();
            $("#txtFechaInicioCicloRCF_Fac").focus();
            setMensaje("#mensajeRCF_Fac", "INGRESE LAS FECHAS PARA REGISTRAR EL NUEVO CRONOGRAMA DE FACTURACI&Oacute;N", 1);            
        }
    });
}

function llenarDatosCabeceraRCF_Fac(){
    $("#lblAnioRCF_Fac").html($("#txtIdAnioRCF_Fac").val());
    $("#lblMesRCF_Fac").html($("#txtIdMesRCF_Fac").val());
    $("#lblIdProvinciaRCF_Fac").html($("#txtIdProvinciaRCF_Fac").val());
    $("#lblProvinciaRCF_Fac").html($("#txtDescProvinciaRCF_Fac").val());
    $("#lblIdDistritoRCF_Fac").html($("#txtIdDistritoRCF_Fac").val());
    $("#lblDistritoRCF_Fac").html($("#txtDescDistritoRCF_Fac").val());
    $("#lblIdCicloRCF_Fac").html($("#txtIdCicloRCF_Fac").val());
    $("#lblCicloRCF_Fac").html($("#txtDescCicloRCF_Fac").val());
}

function setEstadosConsultaRCF_Fac(modo){
    $("#divDatosRCF_Fac").find(":input").each(function(){        
        $(this).attr("disabled",modo);
    });
    adcoui("#btnGuardarRCF_Fac", !modo);    
//    adcoui("#btnBuscarRCF_Fac", modo);
}

function limpiarDatosRCF_Fac(){
    $("#divDatosRCF_Fac").find(":input").each(function(){        
        $(this).val("");
    });
    $("#lblAnioRCF_Fac").html("");
    $("#lblMesRCF_Fac").html("");
    $("#lblIdProvinciaRCF_Fac").html("");
    $("#lblProvinciaRCF_Fac").html("");
    $("#lblIdDistritoRCF_Fac").html("");
    $("#lblDistritoRCF_Fac").html("");
    $("#lblIdCicloRCF_Fac").html("");
    $("#lblCicloRCF_Fac").html("");
}

function llenarDatosRCF_Fac(data){
    $("#txtFechaInicioTLRCF_Fac").val(data.fechaInicioTomaLecturas);
    $("#txtFechaFinTLRCF_Fac").val(data.fechaFinTomaLecturas);
    $("#txtFechaFactRCF_Fac").val(data.fechaFacturacion);
    $("#txtFechaInicioCortesRCF_Fac").val(data.fechaInicioCortes);
    $("#txtFechaFinCortesRCF_Fac").val(data.fechaFinCortes);
    $("#txtFechaInicioCicloRCF_Fac").val(data.fechaInicioCiclo);
    $("#txtFechaFinCicloRCF_Fac").val(data.fechaFinCiclo);
    $("#txtFechaVencRecRCF_Fac").val(data.fechaVencimientoRecibos);
    $("#txtFechaVencRecConvenioRCF_Fac").val(data.fechaVencimientoRecibosConvenio);
    $("#txtFechaInicioEmiRecibosRCF_Fac").val(data.fechaInicioEmisionRecibos);
    $("#txtFechaFinEmiRecibosRCF_Fac").val(data.fechaFinEmisionRecibos);
}

function filtrarFechasEdicionRCF_Fac(data){
    var fechaHoy = parseDate(fechaHoyRCF_Fac);
    var fecha= null;
    
    fecha= parseDate(data.fechaInicioTomaLecturas);
    if((fecha - fechaHoy) < 0){
        $("#txtFechaInicioTLRCF_Fac").attr("disabled", true);
        $("#txtFechaInicioTLRCF_Fac").datepicker('disable');
    }else{
        $("#txtFechaInicioTLRCF_Fac").attr("disabled", false);
        $("#txtFechaInicioTLRCF_Fac").datepicker('enable');
    }
    fecha= parseDate(data.fechaFinTomaLecturas);
    if((fecha - fechaHoy) < 0){
        $("#txtFechaFinTLRCF_Fac").attr("disabled", true);
        $("#txtFechaFinTLRCF_Fac").datepicker('disable');
    }else{
        $("#txtFechaFinTLRCF_Fac").attr("disabled", false);
        $("#txtFechaFinTLRCF_Fac").datepicker('enable');
    }
    fecha= parseDate(data.fechaFacturacion);
    if((fecha - fechaHoy) < 0){
        $("#txtFechaFactRCF_Fac").attr("disabled", true);
        $("#txtFechaFactRCF_Fac").datepicker('disable');
    }else{
        $("#txtFechaFactRCF_Fac").attr("disabled", false);
        $("#txtFechaFactRCF_Fac").datepicker('enable');
    }
    fecha= parseDate(data.fechaInicioCortes);
    if((fecha - fechaHoy) < 0){
        $("#txtFechaInicioCortesRCF_Fac").attr("disabled", true);
        $("#txtFechaInicioCortesRCF_Fac").datepicker('disable');
    }else{
        $("#txtFechaInicioCortesRCF_Fac").attr("disabled", false);
        $("#txtFechaInicioCortesRCF_Fac").datepicker('enable');
    }
    fecha= parseDate(data.fechaFinCortes);
    if((fecha - fechaHoy) < 0){
        $("#txtFechaFinCortesRCF_Fac").attr("disabled", true);
        $("#txtFechaFinCortesRCF_Fac").datepicker('disable');
    }else{
        $("#txtFechaFinCortesRCF_Fac").attr("disabled", false);
        $("#txtFechaFinCortesRCF_Fac").datepicker('enable');
    }
    fecha= parseDate(data.fechaInicioCiclo);
    if((fecha - fechaHoy) < 0){
        $("#txtFechaInicioCicloRCF_Fac").attr("disabled", true);
        $("#txtFechaInicioCicloRCF_Fac").datepicker('disable');
    }else{
        $("#txtFechaInicioCicloRCF_Fac").attr("disabled", false);
        $("#txtFechaInicioCicloRCF_Fac").datepicker('enable');
    }
    fecha= parseDate(data.fechaFinCiclo);
    if((fecha - fechaHoy) < 0){
        $("#txtFechaFinCicloRCF_Fac").attr("disabled", true);
        $("#txtFechaFinCicloRCF_Fac").datepicker('disable');
    }else{
        $("#txtFechaFinCicloRCF_Fac").attr("disabled", false);
        $("#txtFechaFinCicloRCF_Fac").datepicker('enable');
    }
    fecha= parseDate(data.fechaVencimientoRecibos);
    if((fecha - fechaHoy) < 0){
        $("#txtFechaVencRecRCF_Fac").attr("disabled", true);
        $("#txtFechaVencRecRCF_Fac").datepicker('disable');
    }else{
        $("#txtFechaVencRecRCF_Fac").attr("disabled", false);
        $("#txtFechaVencRecRCF_Fac").datepicker('enable');
    }
    fecha= parseDate(data.fechaVencimientoRecibosConvenio);
    if((fecha - fechaHoy) < 0){
        $("#txtFechaVencRecConvenioRCF_Fac").attr("disabled", true);
        $("#txtFechaVencRecConvenioRCF_Fac").datepicker('disable');
    }else{
        $("#txtFechaVencRecConvenioRCF_Fac").attr("disabled", false);
        $("#txtFechaVencRecConvenioRCF_Fac").datepicker('enable');
    }
    fecha= parseDate(data.fechaInicioEmisionRecibos);
    if((fecha - fechaHoy) < 0){
        $("#txtFechaInicioEmiRecibosRCF_Fac").attr("disabled", true);
        $("#txtFechaInicioEmiRecibosRCF_Fac").datepicker('disable');
    }else{
        $("#txtFechaInicioEmiRecibosRCF_Fac").attr("disabled", false);
        $("#txtFechaInicioEmiRecibosRCF_Fac").datepicker('enable');
    }
    fecha= parseDate(data.fechaFinEmisionRecibos);
    if((fecha - fechaHoy) < 0){
        $("#txtFechaFinEmiRecibosRCF_Fac").attr("disabled", true);
        $("#txtFechaFinEmiRecibosRCF_Fac").datepicker( "option", "showOn");
    }else{
        $("#txtFechaFinEmiRecibosRCF_Fac").attr("disabled", false);
        $("#txtFechaFinEmiRecibosRCF_Fac").datepicker('enable');
    }
}

function getDataConsultaRCF_Fac(){
    return {
        anio:$("#txtIdAnioRCF_Fac").val(), 
        mes:$("#txtIdMesRCF_Fac").val(), 
        idProvincia:$("#txtIdProvinciaRCF_Fac").val(),
        idDistrito:$("#txtIdDistritoRCF_Fac").val(), 
        idCiclo:$("#txtIdCicloRCF_Fac").val()  
    };
}

function getDataCabeceraRCF_Fac(){
    return {
        idProvincia: $("#lblIdProvinciaRCF_Fac").html(),
        idDistrito: $("#lblIdDistritoRCF_Fac").html(),
        idCiclo: $("#lblIdCicloRCF_Fac").html(),
        anio: $("#lblAnioRCF_Fac").html(),
        mes: $("#lblMesRCF_Fac").html()
    };
}

function guardarProgramaFactRCF_Fac(){    
    var dataPost={
        idProvincia: $("#lblIdProvinciaRCF_Fac").html(),
        idDistrito: $("#lblIdDistritoRCF_Fac").html(),
        idCiclo: $("#lblIdCicloRCF_Fac").html(),
        anio: $("#lblAnioRCF_Fac").html(),
        mes: $("#lblMesRCF_Fac").html(),
        fecha_inicio_toma_lecturas: $("#txtFechaInicioTLRCF_Fac").val(),
        fecha_fin_toma_lecturas: $("#txtFechaFinTLRCF_Fac").val(),
        fecha_facturacion: $("#txtFechaFactRCF_Fac").val(),
        fecha_inicio_cortes: $("#txtFechaInicioCortesRCF_Fac").val(),
        fecha_fin_cortes: $("#txtFechaFinCortesRCF_Fac").val(),
        fecha_inicio_ciclo: $("#txtFechaInicioCicloRCF_Fac").val(),
        fecha_fin_ciclo: $("#txtFechaFinCicloRCF_Fac").val(),     
        fecha_venc_recibos : $("#txtFechaVencRecRCF_Fac").val(),
        fecha_venc_recibos_convenio : $("#txtFechaVencRecConvenioRCF_Fac").val(),
        fecha_inicio_emision_recibos : $("#txtFechaInicioEmiRecibosRCF_Fac").val(),
        fecha_fin_emision_recibos : $("#txtFechaFinEmiRecibosRCF_Fac").val()
    };
    
    var url = (nuevoRCF_Fac===true)?"registrarProgramaFacturacion.htm":"actualizarProgramaFacturacion.htm";
    
    ajaxGeneral(url, dataPost, function(){
        adcoui("#btnGuardarRCF_Fac", false);
        setMensaje("#mensajeRCF_Fac", "GUARDANDO CRONOGRAMA... ", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje,data){
                $("#mensajeRCF_Fac").html(mensaje);
                adcoui("#btnImprimirRCF_Fac",true);
                nuevoRCF_Fac = false;
            },
            function(mensaje){
                $("#mensajeRCF_Fac").html(mensaje);
                $("#btnGuardarRCF_Fac").button("option","disabled",false) ;
            }, 
            function(mensaje){
                $("#mensajeRCF_Fac").html(mensaje);
                $("#btnGuardarRCF_Fac").button("option","disabled",false) ;
            });
    }, function(){            
        }, 
        function(){
            adcoui("#btnGuardarRCF_Fac", true);
        });
           
}

function iniciarRCF_Fac(){
    $("#mensajeRCF_Fac").html("<span  class='lbinfo'>INGRESE PERIODO, PROVINCIA, DISTRITO Y CICLO PARA BUSCAR UN CRONOGRAMA</span>");
    setEstadosConsultaRCF_Fac(true);    
}
        
function verificarDatosProgramaFactRCF_Fac(){
    $("#mensajeRCF_Fac").html("");
    var compRegUniFam = [
    {
        id:"#txtIdAnioRCF_Fac",
        descripcion:"A&Ntilde;O_PERIODO"
    },{
        id:"#txtIdMesRCF_Fac",
        descripcion:"MES_PERIODO"
    },{
        id:"#txtIdProvinciaRCF_Fac",
        descripcion:"PROVINCIA"
    },{
        id:"#txtIdDistritoRCF_Fac",
        descripcion:"DISTRITO"
    },{
        id:"#txtIdCicloRCF_Fac",
        descripcion:"CICLO"
    },{
        id:"#txtFechaInicioCicloRCF_Fac",
        descripcion:"FECHA_INICIO_CICLO"
    },{
        id:"#txtFechaFinCicloRCF_Fac",
        descripcion:"FECHA_FIN_CICLO"
    },{
        id:"#txtFechaInicioTLRCF_Fac",
        descripcion:"FECHA_INICIO_TOMA_LECTURA"
    },{
        id:"#txtFechaFinTLRCF_Fac",
        descripcion:"FECHA_FIN_TOMA_LECTURA"
    },{
        id:"#txtFechaInicioCortesRCF_Fac",
        descripcion:"FECHA_INICIO_CORTES"
    },{
        id:"#txtFechaFinCortesRCF_Fac",
        descripcion:"FECHA_FIN_CORTES"
    },{
        id:"#txtFechaFactRCF_Fac",
        descripcion:"FECHA_FACTURACION"
    },{
        id:"#txtFechaFactRCF_Fac",
        descripcion:"FECHA_VENCIMIENTO_RECIBOS"   
    },
    {
        id:"#txtFechaVencRecConvenioRCF_Fac",
        descripcion:"FECHA_VENCIMIENTO_RECIBOS_EN_CONVENIO"   
    },{
        id:"#txtFechaInicioEmiRecibosRCF_Fac",
        descripcion:"FECHA_INCIO_EMISION_RECIBOS"   
    },
    {
        id:"#txtFechaFinEmiRecibosRCF_Fac",
        descripcion:"FECHA_FIN_EMISION_RECIBOS"   
    }];
    var mensaje = evaluarCamposVacios(compRegUniFam);
    if($.trim(mensaje).length!=0) {
        $("#mensajeRCF_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
    } else if(fechasDeVencimientoDeRecibosValidas()){
        $("#dialog-guardarRCF_Fac").dialog("open");
    }
}
function funcionDistritoAutoCompFac_RCF(idProvincia){
    return function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloRCF_Fac", "#txtDescCicloRCF_Fac", "#btnBuscarRCF_Fac");
    }
}

function controlaFechasRCF_Fac(fecha){
    registrarFechasDependientes("txtFechaInicioCicloRCF_Fac",null, null,null ,fecha, false);
    registrarFechasDependientes("txtFechaInicioTLRCF_Fac","txtFechaFinTLRCF_Fac",null, null, fecha, false);
    registrarFechasDependientes("txtFechaFinTLRCF_Fac","txtFechaFactRCF_Fac",null, null, fecha, false);
    registrarFechasDependientes("txtFechaFactRCF_Fac","txtFechaVencRecConvenioRCF_Fac",null, null, fecha, false);
    registrarFechasDependientes("txtFechaVencRecConvenioRCF_Fac","txtFechaVencRecRCF_Fac",null, null, fecha, false);
    registrarFechasDependientes("txtFechaInicioCortesRCF_Fac","txtFechaFinCortesRCF_Fac",null, null, fecha, false);
    registrarFechasDependientes("txtFechaFinCortesRCF_Fac","txtFechaFinCicloRCF_Fac",null, null, fecha, false);
    registrarFechasDependientes("txtFechaInicioEmiRecibosRCF_Fac","txtFechaFinEmiRecibosRCF_Fac",null, null, fecha, false);
    registrarFechasDependientes("txtFechaInicioCicloRCF_Fac","txtFechaInicioTLRCF_Fac",null, null, fecha, false);
    
}
function saltoSiguienteFecha(idComponente){
    $(idComponente).attr("disabled", false);
    $(idComponente).attr("readonly",true);
//    $(idComponente).focus();
}

function fechasDeVencimientoDeRecibosValidas() {
    var fechaFacturacion = parseDate($("#txtFechaFactRCF_Fac").val());
    var fechaVencimientoRecibos = parseDate($("#txtFechaVencRecRCF_Fac").val());
    var fechaVencimientoRecibosConConvenios = parseDate($("#txtFechaVencRecConvenioRCF_Fac").val());
    if((fechaVencimientoRecibos - fechaFacturacion) < 0){
        setMensaje("#mensajeRCF_Fac", "\"FECHA VENC. RECIBOS\" NO DEBE SER MENOR A FECHA DE FACTURACI\xD3N", 3);
        return false;
    }
    if((fechaVencimientoRecibosConConvenios - fechaFacturacion) < 0){
        setMensaje("#mensajeRCF_Fac", "\"FECHA VENC. RECIBOS 2 MESES\" NO DEBE SER MENOR A FECHA DE FACTURACI\xD3N", 3);
        return false;
    }
    return true;
}