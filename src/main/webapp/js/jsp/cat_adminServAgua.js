function inicializar_cat_adminServAgua(listaSectorAgua,listaSituacionAguaDatComp,
listaCaracConexAguaDatComp,listaMaterialConaguaDatComp,
listaDiametroConAguaDatComp,listaMaterialCajaAguaDatComp,listaUbicacionCajaAguaDatComp,
listaMarcoTapaAguaDatComp,listaTipoAbasteAguaDatComp,
listaEntidadesEjecutorasDatComp,listaOrigenConexionFisicaDatComp, listaDiametroRedConAguaDatComp){
    $("#btnAgregarAASS_Cat").button();
    estilizaBoton("#btnAgregarAASS_Cat", BTN.GUARDAR);
    $("#btnAgregarAASS_Cat").click(function(){
        if(!evaluaCamposAASS_Cat()){
            setMensaje("#mensajeASS_Cat","",0);
            $("#dialog-ConfirmaGuardarAASS_Cat").dialog("open");
        }        
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarAASS_Cat", null,
    guardarConexionAASS_Cat ,null,"&#191; ESTA SEGURO QUE DESEA GUARDAR LA CONEXI&Oacute;N?");
    saltoSiguiente("#txtIdLongitudAASS_Cat", "#btnAgregarAASS_Cat", 'num', 0);    
    
    cargaDataAutoComp(listaSectorAgua, "#txtIdSectorAASS_Cat", "#txtDescSectorAASS_Cat", "#txtIdDiametroAASS_Cat",null, null, null, function(){
        obtenerSectorAgua_Cat("#txtIdSectorAASS_Cat", "#txtDescSectorAASS_Cat", "#txtIdDiametroAASS_Cat", $("#txtIdProvinciaAASS_Cat").val(), $("#txtIdDistritoAASS_Cat").val());
    });
    
    cargaDataAutoComp(listaSituacionAguaDatComp, "#txtIdSituacionAASS_Cat", "#txtDescSituacionAASS_Cat","#txtIdMaterialAASS_Cat",null, null, "3003");
    cargaDataAutoComp(listaCaracConexAguaDatComp, "#txtIdCaracteristicaAASS_Cat", "#txtDescCaracteristicaAASS_Cat","#txtIdSituacionAASS_Cat", null,null, "3021");
    cargaDataAutoComp(listaMaterialConaguaDatComp, "#txtIdMaterialAASS_Cat", "#txtDescMaterialAASS_Cat","#txtIdDiametroRedAASS_Cat", null,null, "3011");
    cargaDataAutoComp(listaDiametroRedConAguaDatComp, "#txtIdDiametroRedAASS_Cat", "#txtDescDiametroRedAASS_Cat","#txtIdMaterialCajaAASS_Cat",null, null, "3029");        
    cargaDataAutoComp(listaMaterialCajaAguaDatComp, "#txtIdMaterialCajaAASS_Cat", "#txtDescMaterialCajaAASS_Cat","#txtIdUbicacionCajaAASS_Cat", null,null, "3024");
    cargaDataAutoComp(listaUbicacionCajaAguaDatComp, "#txtIdUbicacionCajaAASS_Cat", "#txtDescUbicacionCajaAASS_Cat","#txtIdMarcoTapaAASS_Cat", null,null, "3026");
    cargaDataAutoComp(listaMarcoTapaAguaDatComp, "#txtIdMarcoTapaAASS_Cat", "#txtDescMarcoTapaAASS_Cat","#txtIdEntidadAASS_Cat",null, null, "3037");
    cargaDataAutoComp(listaDiametroConAguaDatComp, "#txtIdDiametroAASS_Cat", "#txtDescDiametroAASS_Cat","#txtIdCaracteristicaAASS_Cat",null, null, "3015");
    cargaDataAutoComp(listaTipoAbasteAguaDatComp, "#txtIdTipoAbasAASS_Cat", "#txtDescTipoAbasAASS_Cat","#txtIdSectorAASS_Cat",null, null, "3012");
    cargaDataAutoComp(listaEntidadesEjecutorasDatComp, "#txtIdEntidadAASS_Cat", "#txtDescEntidadAASS_Cat","#txtIdOrigenConexionAASS_Cat", null,null, "3028");
    cargaDataAutoComp(listaOrigenConexionFisicaDatComp, "#txtIdOrigenConexionAASS_Cat", "#txtDescOrigenConexionAASS_Cat","#txtFechaConAguaAASS_Cat",null, null, "3038");
    saltoSiguiente("#txtFechaConAguaAASS_Cat", "#txtIdLongitudAASS_Cat");
    $("#txtFechaConAguaAASS_Cat").datepicker({
        firstDay: 1 , 
        maxDate:getFechaActualAASS_Cat()
    });
    
    llenarDatosFactibilidadAgua();
}


function guardarConexionAASS_Cat(){
    var dataAgua = new Object();
    dataAgua.numInscripcion = $("#txtNumInscripcionASS_Cat").val();
    dataAgua.numSector = $("#txtIdSectorAASS_Cat").val();
    dataAgua.idSituacion = $("#txtIdSituacionAASS_Cat").val();
    dataAgua.idCaracteristica = $("#txtIdCaracteristicaAASS_Cat").val();
    dataAgua.idMaterial = $("#txtIdMaterialAASS_Cat").val();
    dataAgua.idDiametroRed = $("#txtIdDiametroRedAASS_Cat").val();
    dataAgua.idLongitud = $("#txtIdLongitudAASS_Cat").val();
    dataAgua.idMaterialCaja = $("#txtIdMaterialCajaAASS_Cat").val();
    dataAgua.idUbicacionCaja = $("#txtIdUbicacionCajaAASS_Cat").val();
    dataAgua.idDiametro = $("#txtIdDiametroAASS_Cat").val();
    dataAgua.idTipoAbas = $("#txtIdTipoAbasAASS_Cat").val();
    dataAgua.idEntidad = $("#txtIdEntidadAASS_Cat").val();
    dataAgua.idMarcoTapa= $("#txtIdMarcoTapaAASS_Cat").val();   
    dataAgua.idOrigenConexFisica = $("#txtIdOrigenConexionAASS_Cat").val();
    dataAgua.fechaConexionAgua = $("#txtFechaConAguaAASS_Cat").val();
    dataAgua.flagIndependizacion=valch("#chkIndependizacionDASS_Cat");
    dataAgua.numPapeletaInscripcion=$("#txtNumPapeletaInscripcionAASS_Cat").val();
    var exito = false;
    ajaxGeneral("crearConexionAgua.htm", dataAgua,function(){
        setMensaje("#mensajeASS_Cat", "Guardando...", 1);
        $("#btnAgregarAASS_Cat").button('option','disabled',true);              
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
        $("#btnAgregarAASS_Cat").button('option','disabled',exito);
    });

}

function evaluaCamposAASS_Cat(){
    var comCampos = [
        {id:"#txtIdSectorAASS_Cat", descripcion:"SECTOR_AGUA"},
        {id:"#txtIdSituacionAASS_Cat", descripcion:"SITUACION_AGUA"},     
        {id:"#txtIdCaracteristicaAASS_Cat", descripcion:"CARACTERISTICA_AGUA"},
        {id:"#txtIdMaterialAASS_Cat", descripcion:"MATERIAL_AGUA"},
        {id:"#txtIdDiametroRedAASS_Cat", descripcion:"DIAMETRO_RED_AGUA"},
        {id:"#txtIdLongitudAASS_Cat", descripcion:"LONGITUD_AGUA"},
        {id:"#txtIdMaterialCajaAASS_Cat", descripcion:"MATERIAL_CAJA_AGUA"},
        {id:"#txtIdUbicacionCajaAASS_Cat", descripcion:"UBICACION_CAJA_AGUA"},
        {id:"#txtIdDiametroAASS_Cat", descripcion:"DIAMETRO_CONEXION_AGUA"},
        {id:"#txtIdTipoAbasAASS_Cat", descripcion:"TIPO_ABASTECIMIENTO_AGUA"},
        {id:"#txtIdEntidadAASS_Cat", descripcion:"TIPO_ENTIDAD_AGUA"},
        {id:"#txtIdOrigenConexionAASS_Cat", descripcion:"ORIGEN_CONEXION_FISICA"},
        {id:"#txtFechaConAguaAASS_Cat", descripcion:"FECHA_CONEXI\xD3N_AGUA"}
    ];
    var mensaje = evaluarCamposVacios(comCampos);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeASS_Cat","CAMPOS FALTANTES: "+mensaje ,3);
        gotoHead();
        $("#txtIdTipoAbasAASS_Cat").focus();
        return true;
    }
    return false
}
function after_ready_cat_adminServAgua(){
    $("#txtIdTipoAbasAASS_Cat").focus();
}

function llenarDatosFactibilidadAgua(){
    asignarValorAC( "#txtIdSituacionAASS_Cat", "#txtDescSituacionAASS_Cat", SITUACION_CONEXION.ACTIVA);
    asignarValorAC( "#txtIdDiametroAASS_Cat", "#txtDescDiametroAASS_Cat",factibilidad.idCoaguaDiametro);
    asignarValorAC( "#txtIdDiametroRedAASS_Cat", "#txtDescDiametroRedAASS_Cat",factibilidad.idDiametroRedConagua);
    asignarValorAC( "#txtIdOrigenConexionAASS_Cat", "#txtDescOrigenConexionAASS_Cat",factibilidad.idOrigenConexionAgua);
    $('#txtIdLongitudAASS_Cat').val(factibilidad.coaguaLongitud);
}