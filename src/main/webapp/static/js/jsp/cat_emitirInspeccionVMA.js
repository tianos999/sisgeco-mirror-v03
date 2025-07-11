function inicializar_cat_emitirInspeccionVMA(){
    $("#btnBuscarEIVMA_Cat").button();
    estilizaBoton("#btnBuscarEIVMA_Cat", BTN.BUSCAR);    
    $("#btnImprimirEIVMA_Cat").button();
    estilizaBoton("#btnImprimirEIVMA_Cat", BTN.IMPRIMIR);    
    
    buscaEscogeSuministro({
        input:"#txtNumInscripcEIVMA_Cat",
        btn:"#btnBuscarEIVMA_Cat"
    });
    
    $("#btnBuscarEIVMA_Cat").click(function(){
        if(isNotVacio($("#txtNumInscripcEIVMA_Cat").val())){
            buscarSuministroEmitirInspeccionVMA();
        }else{
            $("#txtNumInscripcEIVMA_Cat").focus();
            setMensaje("#mensajeEIVMA_Cat", "ERROR: INGRESE N\xDAMERO DE INSCRIPCI\xD3N", 3);
        }
    });    
    
    $("#btnImprimirEIVMA_Cat").click(function(){
        imprimirFormatoInspeccionEIVMA();
    });
    
    saltoSiguiente("#txtNumInscripcEIVMA_Cat", "#btnBuscarEIVMA_Cat");
}

function buscarSuministroEmitirInspeccionVMA(){
    ajaxGeneral("buscarSuministroEmitirInspeccionVMA.htm",  {
        numInscripcion:$("#txtNumInscripcEIVMA_Cat").val()
    },
    function(){
        adcoui("#btnBuscarEIVMA_Cat", false);
        adcoui("#btnImprimirEIVMA_Cat", false);
        limpiarCamposEIVMA();
        setMensaje("#mensajeEIVMA_Cat","BUSCANDO...",1);                            
    }, function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje, datare){
                var datar=JSON.parse(datare);
                $("#mensajeEIVMA_Cat").html(mensaje);
                $("#txtNumInscripcionEIVMA_Cat").val(datar.numInscripcion);
                $("#lblTipoServicioEFF_Cat").val(datar.descTipoServicio);
                $("#txtNombreTitularEIVMA_Cat").val(datar.nombreCliente);
                $("#txtTipoSuministroEIVMA_Cat").val(datar.idTipoSuministro+" - "+datar.descTipoSuministro);
                $("#txtNDireccionEIVMA_Cat").val(datar.direccionPredio);
                $("#txtTipoServicioEIVMA_Cat").val(datar.idTipoServicio+" - "+datar.descTipoServicio);
                $("#btnImprimirEIVMA_Cat").button("option","disabled",false);
                $("#btnImprimirEIVMA_Cat").focus();
            }, function(mensaje){
                $("#txtNumInscripcEIVMA_Cat").focus();
                $("#mensajeEIVMA_Cat").html(mensaje);
            }, function(mensaje){
                $("#txtNumInscripcEIVMA_Cat").focus();
                $("#mensajeEIVMA_Cat").html(mensaje);
            });
    }, 
    function(jqXHR, textStatus, mensaje){
        $("#mensajeEIVMA_Cat").html(mensaje);
    }, 
    function(){ 
        $("#btnBuscarEIVMA_Cat").button("option","disabled",false); 
    });
}

function limpiarCamposEIVMA(){
    $("#txtNumInscripcionEIVMA_Cat").val("");
    $("#lblTipoServicioEFF_Cat").val("");
    $("#txtNombreTitularEIVMA_Cat").val("");
    $("#txtTipoSuministroEIVMA_Cat").val("");
    $("#txtNDireccionEIVMA_Cat").val("");
    $("#txtTipoServicioEIVMA_Cat").val("");    
}

function imprimirFormatoInspeccionEIVMA(){
    var numInscripcion= $("#txtNumInscripcionEIVMA_Cat").val();        
    if(!isNotVacio(numInscripcion)){
        setMensaje("#mensajeEIVMA_Cat", "NO SE ENCONTR\xD3 N\xDAMERO DE INSCRIPCI\xD3N", 3);
        return;
    }
    $.download('GenerarRep_Cat_Formato_Inspeccion_VMA.htm','filename=reporte&format=pdf&numInscripcion=' + numInscripcion,"btnImprimirEIVMA_Cat","mensajeEIVMA_Cat", "GENERANDO FORMATO INSPECCION VMA","FORMATO INSPECCION VMA GENERADO CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR EL FORMATO INSPECCION VMA");
}