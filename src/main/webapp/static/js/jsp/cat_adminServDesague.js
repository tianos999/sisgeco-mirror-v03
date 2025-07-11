function inicializar_cat_adminServDesague(listaSectorDesague,listaSituacionAguaDatComp,
    listaCaracConexDesagueDatComp,listaMaterialDesagueDatComp,
    listaDiametroConDesaDatComp,listaMaterialCajaDesagueDatComp,
    listaUbicacionCajaDesagueDatComp,listaTipoAbasteDesagueDatComp,
    listaTipoDesagueDatComp,listaEntidadesEjecutorasDatComp,listaOrigenConexionFisicaDatComp, listaDiametroRedConDesaDatComp, 
    listaMarcoTapaDesagueDatComp, listaEstadoDesagueDatComp, listaTipoCajaDesagueDatComp){        
    $("#btnAgregarDASS_Cat").button();
    estilizaBoton("#btnAgregarDASS_Cat", BTN.GUARDAR);
    $("#btnAgregarDASS_Cat").click(function(){
        if(!evaluaCamposDASS_Cat()){
            setMensaje("#mensajeASS_Cat","",0);
            $("#dialog-ConfirmaGuardarDASS_Cat").dialog("open");
        }        
    });    
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarDASS_Cat", null,
        guardarConexionDASS_Cat,null,"&#191; ESTA SEGURO QUE DESEA GUARDAR LA CONEXI&Oacute;N?");
    saltoSiguiente("#txtIdEntidadDASS_Cat", "#btnAgregarDASS_Cat");
    saltoSiguiente("#txtIdLongitudDASS_Cat", "#txtIdMaterialCajaDASS_Cat",'num');
    
    cargaDataAutoComp(listaSectorDesague, "#txtIdSectorDASS_Cat", "#txtDescSectorDASS_Cat", "#txtIdSituacionDASS_Cat", null,null, null, function(){
        obtenerSectorDesague_Cat("#txtIdSectorDASS_Cat", "#txtDescSectorDASS_Cat", "#txtIdSituacionDASS_Cat",  $("#txtIdProvinciaDASS_Cat").val(), $("#txtIdDistritoDASS_Cat").val());
    });
    cargaDataAutoComp(listaSituacionAguaDatComp, "#txtIdSituacionDASS_Cat", "#txtDescSituacionDASS_Cat","#txtIdCaracteristicaDASS_Cat");
    cargaDataAutoComp(listaCaracConexDesagueDatComp, "#txtIdCaracteristicaDASS_Cat", "#txtDescCaracteristicaDASS_Cat","#txtIdMaterialDASS_Cat",null,null,"3022");
    cargaDataAutoComp(listaMaterialDesagueDatComp, "#txtIdMaterialDASS_Cat", "#txtDescMaterialDASS_Cat","#txtIdDiametroRedDASS_Cat",null,null,"3014");
    cargaDataAutoComp(listaDiametroRedConDesaDatComp, "#txtIdDiametroRedDASS_Cat", "#txtDescDiametroRedDASS_Cat","#txtIdLongitudDASS_Cat",null,null,"3030");        
    cargaDataAutoComp(listaMaterialCajaDesagueDatComp, "#txtIdMaterialCajaDASS_Cat", "#txtDescMaterialCajaDASS_Cat","#txtIdUbicacionCajaDASS_Cat",null,null,"3025");
    cargaDataAutoComp(listaUbicacionCajaDesagueDatComp, "#txtIdUbicacionCajaDASS_Cat", "#txtDescUbicacionCajaDASS_Cat","#txtIdDiametroDASS_Cat",null,null,"3027");
    cargaDataAutoComp(listaDiametroConDesaDatComp, "#txtIdDiametroDASS_Cat", "#txtDescDiametroDASS_Cat","#txtIdTipoDesagueDASS_Cat",null,null,"3013");
    cargaDataAutoComp(listaTipoAbasteDesagueDatComp, "#txtIdTipoDesagueDASS_Cat", "#txtDescTipoDesagueDASS_Cat","#txtIdTipoDesechoDASS_Cat",null,null,"3023");
    cargaDataAutoComp(listaTipoDesagueDatComp, "#txtIdTipoDesechoDASS_Cat", "#txtDescTipoDesechoDASS_Cat","#txtIdEntidadDASS_Cat",null,null,"3031");
    cargaDataAutoComp(listaEntidadesEjecutorasDatComp, "#txtIdEntidadDASS_Cat", "#txtDescEntidadDASS_Cat","#txtIdOrigenConexionDASS_Cat",null,null,"3028");
    cargaDataAutoComp(listaOrigenConexionFisicaDatComp, "#txtIdOrigenConexionDASS_Cat", "#txtDescOrigenConexionDASS_Cat","#txtFechaConDesaDASS_Cat",null,null,"3038");
    cargaDataAutoComp(listaMarcoTapaDesagueDatComp, "#txtMarcoTapaDesaDASS_Cat", "#txtDescMarcoTapaDesaDASSComp_Cat","#txtEstadoCajaDesagueDesaDASSComp_Cat", null,null, "3037");
    cargaDataAutoComp(listaEstadoDesagueDatComp, "#txtEstadoCajaDesagueDesaDASSComp_Cat", "#txtDescEstadoCajaDesagueDesaDASSComp_Cat","#txtTipoCajaDesagueDesaDASSComp_Cat", null,null, "3041");
    cargaDataAutoComp(listaTipoCajaDesagueDatComp, "#txtTipoCajaDesagueDesaDASSComp_Cat", "#txtDescTipoCajaDesagueDesaDASSComp_Cat","#btnAgregarDASS_Cat", null,null, "3042");
    saltoSiguiente("#txtFechaConDesaDASS_Cat", "#txtMarcoTapaDesaDASS_Cat");
    $("#txtFechaConDesaDASS_Cat").datepicker({
        firstDay: 1 , 
        maxDate:getFechaActualDASS_Cat()
    });
    llenarDatosFactibilidadDesague();
}
function guardarConexionDASS_Cat(){
    var dataDesague = new Object();
    dataDesague.numInscripcion = $("#txtNumInscripcionASS_Cat").val();
    dataDesague.numSector = $("#txtIdSectorDASS_Cat").val();
    dataDesague.idSituacion = $("#txtIdSituacionDASS_Cat").val();
    dataDesague.idCaracteristica = $("#txtIdCaracteristicaDASS_Cat").val();
    dataDesague.idMaterial = $("#txtIdMaterialDASS_Cat").val();
    dataDesague.idDiametroRed = $("#txtIdDiametroRedDASS_Cat").val();
    dataDesague.idLongitud = $("#txtIdLongitudDASS_Cat").val();
    dataDesague.idMaterialCaja = $("#txtIdMaterialCajaDASS_Cat").val();
    dataDesague.idUbicacionCaja = $("#txtIdUbicacionCajaDASS_Cat").val();
    dataDesague.idDiametro = $("#txtIdDiametroDASS_Cat").val();
    dataDesague.idTipoDesague = $("#txtIdTipoDesagueDASS_Cat").val();
    dataDesague.idTipoDesecho = $("#txtIdTipoDesechoDASS_Cat").val();
    dataDesague.idEntidad = $("#txtIdEntidadDASS_Cat").val();
    dataDesague.idOrigenConexFisica = $("#txtIdOrigenConexionDASS_Cat").val();
    dataDesague.idMarcoTapaT = $("#txtMarcoTapaDesaDASS_Cat").val();
    dataDesague.idEstadoCajaDesagueT = $("#txtEstadoCajaDesagueDesaDASSComp_Cat").val();
    dataDesague.idTipoCajaDesagueT = $("#txtTipoCajaDesagueDesaDASSComp_Cat").val();
    dataDesague.fechaConexionDesague = $("#txtFechaConDesaDASS_Cat").val();
    dataDesague.flagIndependizacion=valch("#chkIndependizacionDASS_Cat");
    dataDesague.numPapeletaInscripcionDes=$("#txtNumPapeletaInscripcionDASSComp_Cat").val();
    var exito = false;
    ajaxGeneral("crearConexionDesague.htm", dataDesague,function(){
        setMensaje("#mensajeASS_Cat", "Guardando...", 1);
        $("#btnAgregarDASS_Cat").button('option','disabled',true);              
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            setMensaje("#mensajeASS_Cat", msg, 0);                
            exito = true;
        }, function(msg){
            setMensaje("#mensajeASS_Cat", msg, 0);
        }, function(msg){
            setMensaje("#mensajeASS_Cat", msg, 0);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        setMensaje("#mensajeASS_Cat", errorThrown, 0);
    }, function(){         
        $("#btnAgregarDASS_Cat").button('option','disabled',exito);
    });
}
function evaluaCamposDASS_Cat(){
    var comCampos = [
    {
        id:"#txtIdSectorDASS_Cat", 
        descripcion:"SECTOR_DESAGUE"
    },

    {
        id:"#txtIdSituacionDASS_Cat", 
        descripcion:"SITUACION_DESAGUE"
    },     

    {
        id:"#txtIdCaracteristicaDASS_Cat", 
        descripcion:"CARACTERISTICA_DESAGUE"
    },

    {
        id:"#txtIdMaterialDASS_Cat", 
        descripcion:"MATERIAL_DESAGUE"
    },

    {
        id:"#txtIdDiametroRedDASS_Cat", 
        descripcion:"DIAMETRO_RED_DESAGUE"
    },

    {
        id:"#txtIdLongitudDASS_Cat", 
        descripcion:"LONGITUD_DESAGUE"
    },

    {
        id:"#txtIdMaterialCajaDASS_Cat", 
        descripcion:"MATERIAL_CAJA_DESAGUE"
    },

    {
        id:"#txtIdUbicacionCajaDASS_Cat", 
        descripcion:"UBICACION_CAJA_DESAGUE"
    },

    {
        id:"#txtIdDiametroDASS_Cat", 
        descripcion:"DIAMETRO_CONEXION_DESAGUE"
    },

    {
        id:"#txtIdTipoDesagueDASS_Cat", 
        descripcion:"TIPO_DESAGUE"
    },

    {
        id:"#txtIdTipoDesechoDASS_Cat", 
        descripcion:"TIPO_DESECHO_DESAGUE"
    },

    {
        id:"#txtIdEntidadDASS_Cat", 
        descripcion:"TIPO_ENTIDAD_DESAGUE"
    },

    {
        id:"#txtIdOrigenConexionDASS_Cat", 
        descripcion:"ORIGEN_CONEXION_FISICA"
    },
    {
        id:"#txtFechaConDesaDASS_Cat", 
        descripcion:"FECHA_CONEXI\xD3N_DESAG\xDCE"
    }
    ];        
    var mensaje = evaluarCamposVacios(comCampos);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeASS_Cat","CAMPOS FALTANTES: "+mensaje ,3);
        gotoHead();
        $("#txtIdSectorDASS_Cat").focus();
        return true;
    }
    return false
}
function after_ready_cat_adminServDesague(){
    $("#txtIdSectorDASS_Cat").focus();
}
function llenarDatosFactibilidadDesague(){
    asignarValorAC("#txtIdSituacionDASS_Cat", "#txtDescSituacionDASS_Cat", SITUACION_CONEXION.ACTIVA);    
    asignarValorAC("#txtIdDiametroDASS_Cat", "#txtDescDiametroDASS_Cat",factibilidad.idCodesaDiametro);
    asignarValorAC( "#txtIdOrigenConexionDASS_Cat", "#txtDescOrigenConexionDASS_Cat",factibilidad.idOrigenConexionDesague);
    asignarValorAC( "#txtIdTipoDesechoDASS_Cat", "#txtDescTipoDesechoDASS_Cat",factibilidad.idTipoDesague);
    asignarValorAC( "#txtIdDiametroRedDASS_Cat", "#txtDescDiametroRedDASS_Cat",factibilidad.idDiametroRedCondesa);
    $('#txtIdLongitudDASS_Cat').val(factibilidad.codesaLongitud);
}