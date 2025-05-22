function inicializarMantenimientoProyectoConexionDetalle(){
    crearComponentesMPCD_Cat();
    asignarEventosMPCD_Cat();    
}

function bloquearBotonesMPCD_Cat(boo){
    adcoui("#btnGuardarMPCD_Cat", boo);
    adcoui("#btnDarBajaMPCD_Cat", boo);
    adcoui("#btnRegresarMPCD_Cat", boo);
}
function afterReadyMantenimientoProyectoConexionDetalle(){    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : datosMPCD_Cat.listaProvincias,
        usuarioProvincia: datosMPCD_Cat.toProyectoConexiones === null?datosMPCD_Cat.usuarioProvincia:datosMPCD_Cat.toProyectoConexiones.idProvincia,
        usuarioDistrito: datosMPCD_Cat.toProyectoConexiones === null?datosMPCD_Cat.usuarioDistrito:datosMPCD_Cat.toProyectoConexiones.idDistrito,
        idCompProvincia : "#txtIdProvinciaMPCD_Cat",
        descCompProvincia : "#txtDescProvinciaMPCD_Cat",
        idCompDistrito : "#txtIdDistritoMPCD_Cat",
        descCompDistrito : "#txtDescDistritoMPCD_Cat",
        idCompSiguiente: "#txtFechaInicioMPCD_Cat"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);         
    
    if(datosMPCD_Cat.toProyectoConexiones !== null && datosMPCD_Cat.toProyectoConexiones !== undefined){
        $("#btnDarBajaMPCD_Cat").show();
        llenarCamposMPCD_Cat(datosMPCD_Cat.toProyectoConexiones);
    }else{
        $("#btnDarBajaMPCD_Cat").hide();
        $("#txtIdProyectoConexionMPCD_Cat").val("POR GENERAR");
        $("#txtHIdCorrProyectoConexionesMPCD_Cat").val("-1");
    }
    $("#txtNombreProyectoConexionMPCD_Cat").focus();
}

function crearComponentesMPCD_Cat(){
    $("#btnGuardarMPCD_Cat").button();
    estilizaBoton("#btnGuardarMPCD_Cat", BTN.GUARDAR);
    $("#btnDarBajaMPCD_Cat").button();
    estilizaBoton("#btnDarBajaMPCD_Cat", BTN.ELIMINAR);
    $("#btnRegresarMPCD_Cat").button();
    estilizaBoton("#btnRegresarMPCD_Cat", BTN.ATRAS_REGRESAR);
        
    $("#txtFechaInicioMPCD_Cat").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy'
    });
    $("#txtFechaFinMPCD_Cat").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy'
    });
    
    cargaDataAutoComp(datosMPCD_Cat.listaProvincias, "#txtIdProvinciaMPCD_Cat", "#txtDescProvinciaMPCD_Cat", "#txtIdDistritoMPCD_Cat",
        function(idProvincia){
            obtenerDistritos(idProvincia,datosMPCD_Cat.usuarioDistrito, "#txtIdDistritoMPCD_Cat", "#txtDescDistritoMPCD_Cat", "#txtFechaInicioMPCD_Cat");
        });
    cargaDataAutoComp(datosMPCD_Cat.listaTipoServicio, "#txtIdServicioMPCD_Cat", "#txtDescServicioMPCD_Cat", "#txtIdOrigenConexionMPCD_Cat", function(idTipoServicioT){
        seleccionarServicioMPCD_Cat(idTipoServicioT);
    }, null, '3006');
    cargaDataAutoComp($.grep(datosMPCD_Cat.listaOrigenConexionFisica, function(toOrigenCF){
        return toOrigenCF.id === ORIGEN_CONEXION_FISICA.VEGETATIVA_PROYECTO || toOrigenCF.id === ORIGEN_CONEXION_FISICA.ENDOGENA;
    }), "#txtIdOrigenConexionMPCD_Cat", "#txtDescOrigenConexionMPCD_Cat", "#txtCostoConexAguaMPCD_Cat", function(idOrigenConexion){
        seleccionarOrigenConexionMPCD_Cat(idOrigenConexion);
    });
    
    crearDialogMensajeConfirmacion("#dialogNuevoMPCD_Cat", null,function(){
        guardarProyectoConexionMPCD_Cat();
    },null,"\xBFDESEA GUARDAR EL PROYECTO DE CONEXI\xD3N?");
    crearDialogMensajeConfirmacion("#dialogDarBajaMPCD_Cat", null,function(){
//        darBajaRutaReparto_MRRD();
    },null,"\xBFDESEA DAR DE BAJA AL PROYECTO DE CONEXI\xD3N?");
}

function asignarEventosMPCD_Cat(){
    $("#btnRegresarMPCD_Cat").click(function(){
        cargaDinamicoComercial($("#idFlujoMPCD_Cat").val(), "accionAtrasAdminProyectoConexion", "#cat_mantProyectoConexionDetalle", {});
    });
    $("#btnGuardarMPCD_Cat").click(function(){        
        evaluarComponentesMCPD_Cat();
    });
    $("#btnDarBajaMPCD_Cat").click(function(){
        console.log("EN CONSTRUCCION...");
    });
    
    saltoSiguiente("#txtNombreProyectoConexionMPCD_Cat","#txtIdProvinciaMPCD_Cat");
    saltoSiguiente("#txtFechaInicioMPCD_Cat","#txtFechaFinMPCD_Cat");
    saltoSiguiente("#txtFechaFinMPCD_Cat","#txtIdServicioMPCD_Cat");
    saltoSiguiente("#txtCostoConexAguaMPCD_Cat","#txtCostoConexDesagueMPCD_Cat", "num", 2);
    saltoSiguiente("#txtCostoConexDesagueMPCD_Cat","#btnGuardarMPCD_Cat", "num", 2);
}

function evaluarComponentesMCPD_Cat(){
    var agregaCostoAgua = false; var agregaCostoDesague = false;
    switch ($("#txtIdServicioMPCD_Cat").val().trim()){
        case TIPOSERVICIO.AGUA_DESAGUE:
            agregaCostoAgua = agregaCostoDesague = true;
            break;
        case TIPOSERVICIO.AGUA:
            agregaCostoAgua = true;
            break;
        case TIPOSERVICIO.DESAGUE:
            agregaCostoDesague = true;
            break;
    }
    var  compMPCD_Cat = [
    {
        id:"#txtNombreProyectoConexionMPCD_Cat" , 
        descripcion : "NOMBRE_PROYECTO"
    },
    {
        id:"#txtIdProvinciaMPCD_Cat" , 
        descripcion : "PROVINCIA"
    },        
    {
        id:"#txtIdDistritoMPCD_Cat" , 
        descripcion : "DISTRITO"
    },            
    {
        id:"#txtFechaInicioMPCD_Cat" , 
        descripcion : "FECHA_INICIO"
    },
    {
        id:"#txtFechaFinMPCD_Cat" , 
        descripcion : "FECHA_FIN"
    },
    {
        id:"#txtIdServicioMPCD_Cat" , 
        descripcion : "SERVICIO"
    } ,
    {
        id:"#txtIdOrigenConexionMPCD_Cat" , 
        descripcion : "ORIGEN_CONEXI\xD3N_F\xCDSICA"
    }
    ];    
    if(agregaCostoAgua){
        compMPCD_Cat.push({
            id: "#txtCostoConexAguaMPCD_Cat",
            descripcion: "COSTO_CONEXI\xD3N_AGUA"
        });
    }
    if(agregaCostoDesague){
        compMPCD_Cat.push({
            id: "#txtCostoConexDesagueMPCD_Cat",
            descripcion: "COSTO_CONEXI\xD3N_DESAG\xDCE"
        });
    }

    var mensaje = evaluarCamposVacios(compMPCD_Cat);

    if($.trim(mensaje).length !== 0){
        setMensaje("#divMensajeMPCD_Cat", "CAMPOS FALTANTES: "+mensaje, MSG.FRACASO);
    }else{
        $("#dialogNuevoMPCD_Cat").dialog("open");   
    }
}

function guardarProyectoConexionMPCD_Cat(){
    var data={
        idCorrProyectoConexion: $("#txtHIdCorrProyectoConexionesMPCD_Cat").val(),
        nombreProyecto: $("#txtNombreProyectoConexionMPCD_Cat").val(),
        idProvincia: $("#txtIdProvinciaMPCD_Cat").val(),
        idDistrito: $("#txtIdDistritoMPCD_Cat").val(),
        idTipoServicioT: $("#txtIdServicioMPCD_Cat").val(),
        fechaInicio: $("#txtFechaInicioMPCD_Cat").val(),
        fechaFin: $("#txtFechaFinMPCD_Cat").val(),
        idOrigenConexionFisicaT: $("#txtIdOrigenConexionMPCD_Cat").val(),
        costoConexionAgua: $("#txtCostoConexAguaMPCD_Cat").val().trim()!==''?$("#txtCostoConexAguaMPCD_Cat").val():'0',
        costoConexionDesague: $("#txtCostoConexDesagueMPCD_Cat").val().trim()!==''?$("#txtCostoConexDesagueMPCD_Cat").val():'0'
    };
    ajaxGeneral("guardarProyectoConexion.htm", data, function(){
        setMensaje("#divMensajeMPCD_Cat", "GUARDANDO... ", MSG.INFO);
        bloquearBotonesMPCD_Cat(false);
    }, function(datar){
        ejecutarSuccessDefault(datar,function(msg,data){
            setMensaje("#divMensajeMPCD_Cat", msg, MSG.INFO2);
            setTimeout(function(){                
                cargaDinamicoComercial($("#idFlujoMPCD_Cat").val(), "accionAtrasAdminProyectoConexion", "#cat_mantProyectoConexionDetalle", {});
            },T_NORMAL);
        },function(msg,data){
            setMensaje("#divMensajeMPCD_Cat", msg, MSG.FRACASO);
        }, function(msg){
            setMensaje("#divMensajeMPCD_Cat", msg, MSG.EXCEPTION);
        });
    },function(){},function(){
        bloquearBotonesMPCD_Cat(true);
    },false);
}

function llenarCamposMPCD_Cat(toProyectoConexion){
    $("#txtHIdCorrProyectoConexionesMPCD_Cat").val(toProyectoConexion.idCorrProyectoConexiones),
    $("#txtIdProyectoConexionMPCD_Cat").val(toProyectoConexion.idCorrProyectoConexiones),
    $("#txtNombreProyectoConexionMPCD_Cat").val(toProyectoConexion.nombreProyecto);
    $("#txtIdProvinciaMPCD_Cat").val(toProyectoConexion.idProvincia);
    $("#txtIdDistritoMPCD_Cat").val(toProyectoConexion.idDistrito);
    asignarValorAC("#txtIdServicioMPCD_Cat", "#txtDescServicioMPCD_Cat", toProyectoConexion.idTipoServicioT, function(idServicio){
        seleccionarServicioMPCD_Cat(idServicio);
    });
    asignarValorAC("#txtIdOrigenConexionMPCD_Cat", "#txtDescOrigenConexionMPCD_Cat", toProyectoConexion.idOrigenConexionFisicaT, function(idOrigenConexion){
        seleccionarOrigenConexionMPCD_Cat(idOrigenConexion);
    });
    $("#txtFechaInicioMPCD_Cat").val(toProyectoConexion.fechaInicio);
    $("#txtFechaFinMPCD_Cat").val(toProyectoConexion.fechaFin);
    $("#txtCostoConexAguaMPCD_Cat").val(toProyectoConexion.costoConexionAgua.toFixed(2));
    $("#txtCostoConexDesagueMPCD_Cat").val(toProyectoConexion.costoConexionDesague.toFixed(2));
}

function seleccionarServicioMPCD_Cat(idTipoServicioT){
    switch (idTipoServicioT){
        case TIPOSERVICIO.AGUA_DESAGUE:
            radco("#txtCostoConexAguaMPCD_Cat", false);
            radco("#txtCostoConexDesagueMPCD_Cat", false);
            adco("#txtCostoConexAguaMPCD_Cat", true);
            adco("#txtCostoConexDesagueMPCD_Cat", true);
            break;
        case TIPOSERVICIO.AGUA:
            radco("#txtCostoConexAguaMPCD_Cat", false);
            radco("#txtCostoConexDesagueMPCD_Cat", true);
            adco("#txtCostoConexAguaMPCD_Cat", true);
            adco("#txtCostoConexDesagueMPCD_Cat", false);
            break;
        case TIPOSERVICIO.DESAGUE:
            radco("#txtCostoConexAguaMPCD_Cat", true);
            radco("#txtCostoConexDesagueMPCD_Cat", false);
            adco("#txtCostoConexAguaMPCD_Cat", false);
            adco("#txtCostoConexDesagueMPCD_Cat", true);
            break;
    }
}

function seleccionarOrigenConexionMPCD_Cat(idOrigenConexion){
    var idTipoServicioT = $("#txtIdServicioMPCD_Cat").val();
    var servicioAgua = false, servicioDesague = false;
    switch (idTipoServicioT){
        case TIPOSERVICIO.AGUA_DESAGUE:
            servicioAgua = servicioDesague = true;
            break;
        case TIPOSERVICIO.AGUA:
            servicioAgua = true;
            break;
        case TIPOSERVICIO.DESAGUE:
            servicioDesague = true;
            break;
    }
    switch (idOrigenConexion){
        case ORIGEN_CONEXION_FISICA.VEGETATIVA_PROYECTO:                        
            if(servicioAgua){
                $("#txtCostoConexAguaMPCD_Cat").val("0.00");
                adco("#txtCostoConexAguaMPCD_Cat", false);
                radco("#txtCostoConexAguaMPCD_Cat", true);
            }
            if(servicioDesague){
                $("#txtCostoConexDesagueMPCD_Cat").val("0.00");
                adco("#txtCostoConexDesagueMPCD_Cat", false);
                radco("#txtCostoConexDesagueMPCD_Cat", true);            
            }            
            break;
        case ORIGEN_CONEXION_FISICA.ENDOGENA:
            if(servicioAgua){
                $("#txtCostoConexAguaMPCD_Cat").val("");            
                adco("#txtCostoConexAguaMPCD_Cat", true);
                radco("#txtCostoConexAguaMPCD_Cat", false);
            }
            if(servicioDesague){
                $("#txtCostoConexDesagueMPCD_Cat").val("");
                adco("#txtCostoConexDesagueMPCD_Cat", true);
                radco("#txtCostoConexDesagueMPCD_Cat", false);            
            }            
            break;
        default:
            setMensaje("#divMensajeMPCD_Cat", "ORIGEN DE CONEXI\xD3N F\xCDSICA SELECCIONADO NO CONTEMPLADO PARA CONEXIONES MASIVAS", MSG.FRACASO);
            break;
    }
}