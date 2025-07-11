function inicializar_cat_adminSumiUsuarioDetalle(numInscripcion){
    $("#btnBuscarClienteAcSU_Cat").button();
    estilizaBoton("#btnBuscarClienteAcSU_Cat", BTN.BUSCAR);
    $("#btnActuSumiUsuario").button();
    estilizaBoton("#btnActuSumiUsuario", BTN.GUARDAR);
    $("#btnCancelActuSuministroUsuario").button();
    estilizaBoton("#btnCancelActuSuministroUsuario", BTN.ATRAS_REGRESAR);
    $("#btnDeshabiSumiUsu" ).button();
    estilizaBoton("#btnDeshabiSumiUsu", BTN.ELIMINAR);
    $("#btnNuevoClienteAcSU_Cat").button();
    estilizaBoton("#btnNuevoClienteAcSU_Cat", BTN.NUEVO);
    saltoSiguiente("#txtBuscaClienteAcSU_Cat", "#btnBuscarClienteAcSU_Cat");
    $("#btnBuscarClienteAcSU_Cat").click(function(){
        $("#mensa_ActuSumiUsuario").text("");
        var tam;
        var tipoDoc;
        tam = tamanioTipoDocCliente( $("#txtIdTipoDocuActuSumiUsuario").val());
        tipoDoc = $("#txtIdTipoDocuActuSumiUsuario").val();
        var prueba = [{
            id:"#txtBuscaClienteAcSU_Cat",
            descripcion:"NUM_DOC"
        }];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensa_BuscaResAcSU_Cat").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtBuscaClienteAcSU_Cat").focus();
        }else{
            if($("#txtBuscaClienteAcSU_Cat").val().length >= tam)
                funcion_buscar_clienteAcSU($("#txtBuscaClienteAcSU_Cat").val(),tipoDoc);
            else
                $("#mensa_BuscaResAcSU_Cat").html("<span class='lbFracaso'> DEBE ESCRIBIR "+tam+" DIGITOS</span>")
        }
    });
    $("#btnNuevoClienteAcSU_Cat").click(function(){
        $("#txtIdTipoDocuActuSumiUsuario").attr("disabled",false);
        $("#txtBuscaClienteAcSU_Cat").attr("disabled",false);
        $("#btnNuevoClienteAcSU_Cat").hide();
        $("#btnBuscarClienteAcSU_Cat").show();
        $("#txtNombreRegRespAcSU_Cat").val("");
        $("#txtDirCorrRegRespAcSU_Cat").val("");
        $("#txtBuscaClienteAcSU_Cat").focus();
    });
    $("#btnCancelActuSuministroUsuario").click(function(){
        var data = new Object();
        data.numInscri=numInscripcion;
        cargaDinamicoComercial($("#id_flujo_UpdateSumiTitular").val(),"accionCancelarSuministroUsuario","#ActualiSumiUsuarioadmin", data);
    });
        
    $("#btnActuSumiUsuario").click(function(){
        var prueba = [ {
            id:"#txtIdTipoDocuActuSumiUsuario",
            descripcion:"TIPO_DOC"
        },  

        {
            id:"#txtBuscaClienteAcSU_Cat",
            descripcion:"NUM_DOC"
        },  

        {
            id:"#txtIdTipoResponsableAcSU_Cat",
            descripcion:"TIPO_RESPONSABLE"
        },  

        {
            id:"#txtNombreRegRespAcSU_Cat",
            descripcion:"NOMBRE_CLIENTE"
        },

        {
            id:"#txtDirCorrRegRespAcSU_Cat",
            descripcion:"DIRECCION_CLIENTE"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#mensa_BuscaResAcSU_Cat","CAMPOS FALTANTES: "+mensaje ,3)
            $("#txtIdTipoResponsableAcSU_Cat").focus();
            return;
        }
        var idTipoRespon = $("#txtHIdTipoRespon_ASUD_Cat").val();
        if($("#txtIdTipoResponsableAcSU_Cat").val()==idTipoRespon){
            setMensaje("#mensa_BuscaResAcSU_Cat","INGRESE OTRO TIPO DE RESPONSABLE" ,3)
            return;
        }        
        $( "#dialog-guardarSumiUsuario" ).dialog('open');
    });
    $("#btnDeshabiSumiUsu").click(function(){
        $( "#dialog-darBajaSumiUsuario" ).dialog('open');
    });
}
function limpiarAcSU_Cat(){
    $(".toEditAcSU_Cat").val("");
}

function funcion_buscar_clienteAcSU(valor,tipoDoc){
    var data = new Object();
    data.idCliente = valor;
    data.tipoDocumento=tipoDoc;
    ajaxGeneral("buscarClientePK.htm", data, function(){
        setMensaje("#mensa_BuscaResAcSU_Cat","BUSCANDO...",1);
        $("#btnBuscarClienteAcSU_Cat").button("option","disabled",true);
        $("#btnBuscarClienteAcSU_Cat").blur();
        $("#btnActuSumiUsuario").button("option","disabled",true);
        adcoui("#btnCancelActuSuministroUsuario",false);
        limpiarAcSU_Cat();
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            $("#mensa_BuscaResAcSU_Cat").html("<span class='lbinfo2'>CLIENTE ENCONTRADO</span>");                
            $("#txtNombreRegRespAcSU_Cat").val(datat.nombreCompletoCliente);
            $("#txtDirCorrRegRespAcSU_Cat").val(decodificaHtml(datat.to_ClienteDireccion.direccionCompleta));                
            $("#btnActuSumiUsuario").button("option","disabled",false);
            $("#txtIdTipoResponsableAcSU_Cat").attr('disabled',false);
            $("#txtIdTipoDocuActuSumiUsuario").attr("disabled",true);
            $("#txtBuscaClienteAcSU_Cat").attr("disabled",true);
            $("#txtIdTipoResponsableAcSU_Cat").focus();
            $("#btnNuevoClienteAcSU_Cat").show();
            $("#btnBuscarClienteAcSU_Cat").hide();
        }, function(msg){
            $("#mensa_BuscaResAcSU_Cat").html(msg);                
            $("#txtBuscaClienteAcSU_Cat").focus();
        }, function(msg){
            $("#mensa_BuscaResAcSU_Cat").html(msg);                
            $("#txtBuscaClienteAcSU_Cat").focus();
        });        
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensa_BuscaResAcSU_Cat").html("<span class='lbFracaso'> "+textStatus+"</span>");
    }, function(){
        $("#btnBuscarClienteAcSU_Cat").button("option","disabled",false);
        adcoui("#btnCancelActuSuministroUsuario",true);
    });
}

function darBajaSumiUsuarioAcSU(){        
    var data = new Object ();
    data.idSuministro = $("#txtdivNumInscripAcSU_Cat").val();
    data.numAuto =$("#txtNumSumiUsuarioAcSU_Cat").val();

    ajaxGeneral("darBajaSumiUsuario.htm", data, function(){
        $("#btnDeshabiSumiUsu").button('option','disabled',true);
        $("#btnActuSumiUsuario").button('option','disabled',true);
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){                
            $("#btnActuSumiUsuario").button('option','disabled',true);                    
            $("#mensa_BuscaResAcSU_Cat").html(msg);
            $("#btnActuSumiUsuario").button('option','disabled',true);
        }, function(msg){
            $("#mensa_BuscaResAcSU_Cat").html(msg);
            $("#btnDeshabiSumiUsu").button('option','disabled',false);
            $("#btnActuSumiUsuario").button('option','disabled',false);
        }, function(msg){
            $("#mensa_BuscaResAcSU_Cat").html(msg);
            $("#btnDeshabiSumiUsu").button('option','disabled',false);
            $("#btnActuSumiUsuario").button('option','disabled',false);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensa_BuscaResAcSU_Cat").html("<span class='lbFracaso'> "+textStatus+"</span>");
        $("#btnDeshabiSumiUsu").button('option','disabled',false);
        $("#btnActuSumiUsuario").button('option','disabled',true);
    }, function(){

        });

}
function guardarSumiUsuarioAcSU(provincia,distrito){            
    var data = new Object();
    data.idProvincia = provincia;
    data.idDistrito = distrito;
    data.numInscri= $("#txtdivNumInscripAcSU_Cat").val();
    data.numSumiUsu = $("#txtNumSumiUsuarioAcSU_Cat").val();
    data.idTipoResponsable= $("#txtIdTipoResponsableAcSU_Cat").val();
    data.idTipoDocu = $("#txtIdTipoDocuActuSumiUsuario").val();
    data.idCliente = $("#txtBuscaClienteAcSU_Cat").val();

    ajaxGeneral("actualizarSuministroUsuario.htm", data, function(){
        $("#mensa_BuscaResAcSU_Cat").html("<span class='lbinfo2'>GUARDANDO...</span>");
        $("#btnBuscarDatSumRUF_Cat").button("option","disabled",true);
        $("#btnActuSumiUsuario").button("option","disabled",true);            
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){                
            $("#btnBuscarClienteAcSU_Cat").button('option','disabled',true);                
            $("#txtBuscaClienteAcSU_Cat").attr('disabled',true);
            $("#btnDeshabiSumiUsu").button('option','disabled',true);                
            $("#mensa_BuscaResAcSU_Cat").html(msg);
            $("#btnActuSumiUsuario").button('option','disabled',true);
        }, function(msg){
            $("#mensa_BuscaResAcSU_Cat").html(msg);
            $("#btnActuSumiUsuario").button('option','disabled',false);
        }, function(msg){
            $("#mensa_BuscaResAcSU_Cat").html(msg);
            $("#btnActuSumiUsuario").button('option','disabled',false);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensa_BuscaResAcSU_Cat").html("<span class='lbFracaso'> "+textStatus+"</span>");
    }, function(){

        });
}
function after_ready_cat_adminSumiUsuarioDetalle(listaTipoDocu,listaTipoResponsableDatSum,
    numSumiUsuario,numInscripcion,nombreCliente,fec_alt,nombreResp,idTipoRespon,
    idCliente,dirResp,tipoDocu,provincia,distrito){
    
    $("#txtHIdTipoRespon_ASUD_Cat").val(idTipoRespon);
    
    cargaDataAutoComp(listaTipoDocu, "#txtIdTipoDocuActuSumiUsuario", "#txtDescTipoDocuActuSumiUsuario", "#txtBuscaClienteAcSU_Cat",
        function(idTipoDoc){
            maxlengthTipoDocCliente(idTipoDoc,"#txtBuscaClienteAcSU_Cat");
        }, null, "3007");
    crearDialogMensajeConfirmacion("#dialog-darBajaSumiUsuario", null,
        function(){
            darBajaSumiUsuarioAcSU();
            $("#dialog-darBajaSumiUsuario").dialog("close");
        },
        null,
        "&#191; EST&Aacute; SEGURO DE DAR DE BAJA AL RESPONSABLE? ?");
    crearDialogMensajeConfirmacion("#dialog-guardarSumiUsuario", null,
        function(){
            guardarSumiUsuarioAcSU(provincia,distrito);
            $("#dialog-guardarSumiUsuario").dialog("close");
        },
        null,
        "&#191; EST&Aacute; SEGURO DE GUARDAR RESPONSABLE ?");
    //$("#btnBuscarClienteAcSU_Cat").button("option","disabled",true);    
    cargaDataAutoComp(listaTipoResponsableDatSum,"#txtIdTipoResponsableAcSU_Cat","#txtDescTipoResponsableAcSU_Cat","#btnActuSumiUsuario",null, null, "3010");
    $("#txtIdTipoResponsableAcSU_Cat").attr('disabled',true);
    $("#btnNuevoClienteAcSU_Cat").hide();
    if(numSumiUsuario!=""){
        $("#txtdivNumInscripAcSU_Cat").val(numInscripcion);
        $("#txtnomClienteUltAcSU_Cat").val(nombreCliente);                
        $("#txtNumSumiUsuarioAcSU_Cat").val(numSumiUsuario);           
        $("#txtFecha_AltaAcSU_Cat").val(fec_alt);            
        $("#txtNombreRegRespAcSU_Cat").val(nombreResp);
        $("#txtIdTipoResponsableAcSU_Cat").val(idTipoRespon);                            
        $("#txtDirCorrRegRespAcSU_Cat").val(decodificaHtml(dirResp));            
        $("#btnActuSumiUsuario").button("option","disabled",true);            
        $("#txtIdTipoDocuActuSumiUsuario").attr('disabled',true);            
        $("#txtBuscaClienteAcSU_Cat").attr('disabled',true);
        $("#txtBuscaClienteAcSU_Cat").val(idCliente);
        asignarValorAC("#txtIdTipoResponsableAcSU_Cat", "#txtDescTipoResponsableAcSU_Cat", idTipoRespon);
        asignarValorAC("#txtIdTipoDocuActuSumiUsuario","#txtDescTipoDocuActuSumiUsuario",tipoDocu);
        adcoui("#btnDeshabiSumiUsu", flagDarDeBajaUsuarioAcSU_Cat(idTipoRespon, tipoDocu, idCliente));
        $("#btnBuscarClienteAcSU_Cat").button("option","disabled",true);            
//        if($.trim(idTipoRespon)==1){
//            $("#btnDeshabiSumiUsu").button("option","disabled",true);
//        }
        $("#mensa_BuscaResAcSU_Cat").html("<span class='lbinfo2'>RESPONSABLE ENCONTRADO</span>");
    }else{
        $("#btnActuSumiUsuario").button("option","disabled",true);
        $("#btnDeshabiSumiUsu").button("option","disabled",true);
        $("#txtNumSumiUsuarioAcSU_Cat").val("POR GENERAR");  
        $("#btnNuevoClienteAcSU_Cat").click();
        $("#txtnomClienteUltAcSU_Cat").val(nombreCliente);
        $("#txtdivNumInscripAcSU_Cat").val(numInscripcion);
        $("#txtIdTipoDocuActuSumiUsuario").focus();            
    }
}

function flagDarDeBajaUsuarioAcSU_Cat(idTipoResponsableT, idTipoDocT, numDocumento){
    var numInscripcion = $("#txtdivNumInscripAcSU_Cat").val();
    if(idTipoResponsableT === TIPO_RESPONSABLE.PROPIETARIO){
        return idTipoDocT === TIPO_DOCUMENTO.CORRE_PRO_DIS && Number(numDocumento) === Number(numInscripcion);
    }
    return true;
}