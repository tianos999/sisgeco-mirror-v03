function inicializar_mac_redactarCartaUsuario(listaModelosCartasUsuario){
    
    $("#btn_buscarSuministroParaCarta_RCU_Mac").click(function(){
        var compSumiCortesReaperturas_RCU_Mac;
        compSumiCortesReaperturas_RCU_Mac = [
        {
            id:"#txt_suministroRCU_Mac" , 
            descripcion : "N\u00b0_SUMINISTRO"
        },
        {
            id:"#txtIdModeloCartaUsuarioRCU_Mac" , 
            descripcion : "ASUNTO"
        }];
        var mensaje = evaluarCamposVacios(compSumiCortesReaperturas_RCU_Mac);
        if($.trim(mensaje).length!=0){
            $("#mensajeRCU_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            var numInscripcion = $("#txt_suministroRCU_Mac").val();
            var idModeloCarta = $("#txtIdModeloCartaUsuarioRCU_Mac").val();
            var data={
                numSuministro : numInscripcion,
                idModeloCartaUsuario : idModeloCarta,
                idProvinciaSeleccionado : $("#txtHIdProvinciaRCU_Mac").val(),
                idDistritoSeleccionado : $("#txtHIdDistritoRCU_Mac").val()
            };
            ajaxGeneral("buscarSuministroParaEmitirCarta.htm",data, function(){
                adcoui("#btn_buscarSuministroParaCarta_RCU_Mac", false);
                adcoui("#btnRegistrarCartaRCU_Mac", false);
                adcoui("#btnImprimirCartaRCU_Mac", false);
                adcoui("#btnRegresarRCU_Mac", false);
                $("#hddNumCorrCarta_RCU_Mac").val("");
                $("#hddNumInscripcion_RCU_Mac").val("");
                $("#mensajeRCU_Mac").html("<span class='lbinfo2'>BUSCANDO DATOS...</span>");
            },function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    $("#mensajeRCU_Mac").html(msg);
                    var miDatare = JSON.parse(datat);
                    var miData = miDatare.miTOCartaUsuarioParametros;
                    $("#txtNro_RCU_Mac").val(numInscripcion);
                    $("#txtNombre_RCU_Mac").val(miData.nombre);
                    $("#txtCodCat_RCU_Mac").val(miData.codCatastral);
                    $("#txtDir_RCU_Mac").val(miData.direccion);
                    adcoui("#btnRegistrarCartaRCU_Mac", true);
                    $("#hddNumInscripcion_RCU_Mac").val($("#txt_suministroRCU_Mac").val());
                    $("#txtHidModeloCartaUsuario").val($("#txtIdModeloCartaUsuarioRCU_Mac").val());
                    llenarParametrosCartaUsuarioRCU_Mac(miData.tO_CartaUsuarioParametros);
                },function(msg){
                    $("#mensajeRCU_Mac").html(msg);
                    $("#btn_buscarSuministroParaCarta_RCU_Mac").button("option","disabled",false);
                    $("#btnRegresarRCU_Mac").button("option","disabled",false);
                },function(msg){
                    $("#mensajeRCU_Mac").html(msg);
                    $("#btn_buscarSuministroParaCarta_RCU_Mac").button("option","disabled",false);
                    $("#btnRegresarRCU_Mac").button("option","disabled",false);
                });
            }, function(){}, function(){
                $("#btn_buscarSuministroParaCarta_RCU_Mac").button("option","disabled",false);
                $("#btnRegresarRCU_Mac").button("option","disabled",false);                
            }, false);
        }
          
    });
    $("#btnRegistrarCartaRCU_Mac").click(function(){
        if(!validarCartaUsuario_RCU_Mac()) return;
        $("#dialog-registrarCartaRCU_Mac").dialog("open");
    });
    
    $("#btnImprimirCartaRCU_Mac").click(function(){
        imprimirCartaUsuario_RCU_Mac('btnImprimirCartaRCU_Mac');
    });
    $("#btnRecargarRCU_Mac").click(function(){
        $("#dialog-nuevoRCU_Mac").dialog("open");
    });
    $("#btnRegresarRCU_Mac").click(function(){
        $("#dialog-regresarRCU_Mac").dialog("open");
    });
    cargaDataAutoComp(listaModelosCartasUsuario, "#txtIdModeloCartaUsuarioRCU_Mac", "#txtDescModeloCartaUsuarioRCU_Mac", "#btn_buscarSuministroParaCarta_RCU_Mac", function(){});
}
function recargarRedactarCartaUsuario_RCU_Mac(){
    var data={        
        id_provincia:$("#txtHIdProvinciaRCU_Mac").val(),
        id_distrito:$("#txtHIdDistritoRCU_Mac").val(),
        provincia:$("#txtHProvinciaRCU_Mac").val(),
        distrito:$("#txtHDistritoRCU_Mac").val(),
    };
    cargaDinamicoComercial($("#idFlujo_RCU_Mac").val(),"recargar","#miDiv_RCU_Mac",data);
}
function validarCartaUsuario_RCU_Mac(){
    var campos = [];
    var modeloCarta =$("#txtIdModeloCartaUsuarioRCU_Mac").val();
    var cuerpoCarta = $("#divCuerpoCartaPCU_Mac").text();
    switch(modeloCarta){
        case TIPO_MODELO_CARTA.CAMBIO_CATEGORIA :
        case TIPO_MODELO_CARTA.MANIPULACION_MEDIDOR_2DA_VEZ:
        case TIPO_MODELO_CARTA.VANDALIZACION_MEDIDOR_2DA_VEZ:
        case TIPO_MODELO_CARTA.SUSTRACCION_MEDIDOR_2DA_VEZ:
        case TIPO_MODELO_CARTA.APERSONARSE_REINGRESO_RECLAMO:
        case TIPO_MODELO_CARTA.INGRESO_RECLAMO:
        case TIPO_MODELO_CARTA.REPROGRAMACION_AUDIENCIA_PARTES:
        case TIPO_MODELO_CARTA.REPROGRAMACION_INSPECCIONES:
        case TIPO_MODELO_CARTA.RESULTADO_INSPECCION_INOPINADA:
        case TIPO_MODELO_CARTA.OBSERVACION_ESTADO_CONEXIONES:
        case TIPO_MODELO_CARTA.OBSERVACION_USO_SERVICIOS:
            if ($.trim(cuerpoCarta).length == 0 || cuerpoCarta.indexOf("*") > -1) {
                setMensaje("#mensajeRCU_Mac", "DEBE EDITAR LAS PARTES SE\xD1ALADAS CON ASTERISCO (*)", 3);
                $("#divCuerpoCartaPCU_Mac").focus();
                return false;
            }
            break;
    }
    
    return true;
}
function imprimirCartaUsuario_RCU_Mac(boton){
    var numCorrCarta = $("#hddNumCorrCarta_RCU_Mac").val();
    $.download('generarReporteCartaUsuario.htm','filename=reporte&format=pdf&numCarta='+numCorrCarta,boton,"mensajeRRA_Mac",  "GENERANDO CARTA...(ESPERE POR FAVOR)","CARTA GENERADA CORRECTAMENTE","ERROR AL GENERAR CARTA");
}
function registrarCartaUsuario_RCU_Mac(){
    var dataPost = getDataPostRCU_Mac();
    var url = "registrarCartaUsuario.htm";    
    var exito = false;
    ajaxGeneral(url, dataPost, function(){        
        adcoui("#btn_buscarSuministroParaCarta_RCU_Mac", false);
        $("#hddNumCorrCarta_RCU_Mac").val("");
        adcoui("#btnRecargarRCU_Mac", false);
        adcoui("#btnRegistrarCartaRCU_Mac", false);
        adcoui("#btnImprimirCartaRCU_Mac", false);
        setMensaje("#mensajeRCU_Mac", "REGISTRANDO CARTA A USUARIO...", 1);               
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            var miToRegistro = JSON.parse(data);
            exito = true;            
            setMensaje("#mensajeRCU_Mac", mensaje, 2);
            $("#lblCabeceraCartaRemiPCU_Mac").html(miToRegistro.cabeceraCarta);
            $("#hddNumCorrCarta_RCU_Mac").val(miToRegistro.idCorrCartaUsuario);
            $("#lblRecApelacionRRA_Mac").html(data);  
            adcoui("#btnImprimirCartaRCU_Mac", true);
        }, function(mensaje){
            setMensaje("#mensajeRCU_Mac", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeRCU_Mac", mensaje, 4);
        });         
    }, function(a,b,errorThrow){
        setMensaje("#mensajeRCU_Mac", errorThrow, 4);
    }, function(){
        adcoui("#btnRecargarRCU_Mac", true);
        adcoui("#btnRegistrarCartaRCU_Mac", !exito);
    });  
}
function getDataPostRCU_Mac(){
    return {
        numInscripcion:$("#hddNumInscripcion_RCU_Mac").val(),
        nombreDestinatario:$("#txtNomPdteTrassCartaRemiPCU_Mac").text(),
        direccionDestino:$("#txtDireccionPerdioCartaRemiPCU_Mac").text(),
        asuntoCarta:$("#lblAsuntoCartaPCU_Mac").text(),
        referenciaCarta : $("#lblReferenciaCartaPCU_Mac").text(),
        cuerpoCarta: $("#divCuerpoCartaPCU_Mac").html(),//.replace(/\t/g,"").replace(/\n/g,"|")
        idProvincia: $("#txtHIdProvinciaRCU_Mac").val(),
        idDistrito: $("#txtHIdDistritoRCU_Mac").val(),
        idModeloCartaUsuario: $("#txtHidModeloCartaUsuario").val()
    };

}

function mensajitoRCU_Mac(){
    $("#mensajeRCU_Mac").html( "<span class='lbFracaso'> PREDIO ANULADO</span>");
}
function llenarParametrosCartaUsuarioRCU_Mac(parametros){
    $("#lblCabeceraCartaRemiPCU_Mac").html(parametros.cabeceraCarta);
    $("#lblAsuntoCartaPCU_Mac").html(parametros.asuntoCarta);
    $("#lblReferenciaCartaPCU_Mac").html(parametros.referenciaCarta);
    $("#txtNomPdteTrassCartaRemiPCU_Mac").html(parametros.nombreTitularSuministro);
    //$("#txtProfPdteTrassCartaRemiPCU_Mac").val(parametros.profesionPdteTrass);
    //$("#txtEsEncPdteTrassCartaRemiPCU_Mac").val("Presidente del Tribunal Administrativo - SUNASS"+(parametros.esEncargadoPdteTrass?" (e)":""));
    $("#txtDireccionPerdioCartaRemiPCU_Mac").html(parametros.direccionSuministro);
    $("#divCuerpoCartaPCU_Mac").html(parametros.cuerpoCarta);
}
function after_ready_mac_redactarCartaUsuario(){
    saltoSiguiente("#txt_suministroRCU_Mac", "#txtIdModeloCartaUsuarioRCU_Mac");
    $("#btn_buscarSuministroParaCarta_RCU_Mac").button();
    $("#btnRegistrarCartaRCU_Mac").button();
    $("#btnImprimirCartaRCU_Mac").button();
    $("#btnRecargarRCU_Mac").button();
    $("#btnRegresarRCU_Mac").button();
    estilizaBoton("#btn_buscarSuministroParaCarta_RCU_Mac", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarCartaRCU_Mac", BTN.GUARDAR);
    estilizaBoton("#btnImprimirCartaRCU_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnRecargarRCU_Mac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnRegresarRCU_Mac", BTN.ATRAS_REGRESAR);
    $("#tabs_RCU_Mac").crearTabs();
    adcoui("#btnRegistrarCartaRCU_Mac", false);
    adcoui("#btnImprimirCartaRCU_Mac", false);
    buscaEscogeSuministro({
        input:"#txt_suministroRCU_Mac",
        btn:null
    });
    crearDialogMensajeConfirmacion("#dialog-registrarCartaRCU_Mac", null,function(){
        registrarCartaUsuario_RCU_Mac();
        $("#dialog-registrarCartaRCU_Mac").dialog("close");
    },null,"&#191; DESEA REGISTRAR CARTA A USUARIO?");
    crearDialogMensajeConfirmacion("#dialog-nuevoRCU_Mac", null, function() {
        $("#dialog-nuevoRCU_Mac").dialog("close");
        recargarRedactarCartaUsuario_RCU_Mac();
        $("#txt_suministroRCU_Mac").focus();
    }, null, "&#191; DESEA INGRESAR UNA NUEVA CARTA A USUARIO?");
    crearDialogMensajeConfirmacion("#dialog-regresarRCU_Mac", null,
            function() {
                cargaDinamicoComercial($("#idFlujo_RCU_Mac").val(), "atras", "#ingresarRedactarCartaUsuario", {
                    id_provincia: $("#txtHIdProvinciaRCU_Mac").val(),
                    id_distrito: $("#txtHIdDistritoRCU_Mac").val(),
                    distrito: $("#txtHDistritoRCU_Mac").val(),
                    provincia: $("#txtHProvinciaRCU_Mac").val()
                });
            },
    null, '\u00BFDESEA VOLVER ATRAS?');
    $("#txt_suministroRCU_Mac").focus();
}