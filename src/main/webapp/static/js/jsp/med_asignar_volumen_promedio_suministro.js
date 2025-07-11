function inicializar_med_asignar_volumen_promedio_suministro(lista){
    crearComponentesAVPS_Med(lista);
    asignarEventosAVPS_Med();
    iniciarAVPS_Med();
}

function getListaTipoVolumenPromedioAVPS_Med(){
    return "";
}

function crearComponentesAVPS_Med(lista){
    $("#btnBuscarAVPS_Med").button();
    $("#btnAceptarAVPS_Med").button();
    $("#btnCerrarAVPS_Med").button();
    estilizaBoton("#btnAceptarAVPS_Med", BTN.GUARDAR);
    estilizaBoton("#btnBuscarAVPS_Med", BTN.BUSCAR);
    estilizaBoton("#btnCerrarAVPS_Med", BTN.CANCELAR);
    buscaEscogeSuministro({
        input:'#txtNumInscripcionAVPS_Med',
        btn:'#btnBuscarAVPS_Med'
    });
    $('#tabs_AsignarVolumenSuministroAVPS_Med').crearTabs();
    $("#tabs_AsignarVolumenSuministroAVPS_Med").css("display", "block");
    $("#tabs_AsignarVolumenSuministroAVPS_Med").find(":input").val("");
    $("#tabs_AsignarVolumenSuministroAVPS_Med").find(":input").attr("disabled", true);
    $("#tabs_AsignarVolumenSuministroAVPS_Med").tabs('select',0);
    getListaTipoVolumenPromedioAVPS_Med = function(){
        var listaFiltrada = $.grep(lista.listaTipoVolumenPromedio, function (tipoPromedio) {
            return tipoPromedio.id === TIPO_VOLUMEN_PROMEDIO.PROMEDIO_AUTOMATICO || tipoPromedio.id === TIPO_VOLUMEN_PROMEDIO.PROMEDIO_ASIGNADO;
        });
        return listaFiltrada;
    };
    cargaDataAutoComp(getListaTipoVolumenPromedioAVPS_Med(), "#txtIdTipoVolumenPromedioAAVPS_Med", "#txtDescTipoVolumenPromedioAAVPS_Med","#txtVolumenAsignarAAVPS_Med", seleccionTipoPromedioAVPS_Med,null, "4015");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarAVPS_Med", null,
        function(){
            $("#dialog-ConfirmaGuardarAVPS_Med").dialog("close");
            asignarVolumenSuministroAVPS_Med();
        },null,"&#191;ESTA SEGURO QUE DESEA ASIGNAR VOLUMEN PROMEDIO A SUMINISTRO?");
}

function asignarVolumenSuministroAVPS_Med(){
    var data = new Object();
    data.numInscripcion = $("#txtnum_inscripcionAVPS_Med").val();        
    data.tipoVolumen = $("#txtIdTipoVolumenPromedioAAVPS_Med").val();    
//    data.duracionAsignacion = $("#txtDuracionAsignacionAAVPS_Med").val();
    data.motivoPromedioAsignado = $("#txtMotivoAAVPS_Med").val();
    if(data.tipoVolumen==1){
        var input = $("#txtVolumenPromedioUltimoSuministroAVPS_Med").val();
        var numeric = isNumeric(input);
        data.volumenAsignar = isNumeric(numeric)===true? $("#txtVolumenPromedioUltimoSuministroAVPS_Med").val():-1;
    }else{
        data.volumenAsignar = $("#txtVolumenAsignarAAVPS_Med").val();
    }
    
    ajaxGeneral("asignarVolumenSuministro.htm", data, function () {
        $("#mensajeAVPS_Med").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnAceptarAVPS_Med").button('option', 'disabled', true);
        bloqueaContenedor("#divAsignarVolumenSuministroAVPS_Med");
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeAVPS_Med").html(msg);
            $("#txtVolumenPromedioUltimoSuministroAVPS_Med").val(data.volumenAsignar);
            $("#btnAceptarAVPS_Med").button('option', 'disabled', true);//
        }, function (msg) {
            $("#mensajeAVPS_Med").html(msg);
            $("#btnAceptarAVPS_Med").button("option", "disabled", false);
        }, function (msg) {
            $("#mensajeAVPS_Med").html(msg);
            $("#btnAceptarAVPS_Med").button("option", "disabled", false);
        });
    }, function (jqXHR, textStatus, errorThrown) {
        $("#mensajeAVPS_Med").html(errorThrown);
        $("#btnAceptarAVPS_Med").button('option', 'disabled', false);
    }, function () {
        desbloqueaContenedor("#divAsignarVolumenSuministroAVPS_Med");
    }, false);
}
function asignarEventosAVPS_Med(){
    saltoSiguiente("#txtNumInscripcionAVPS_Med", "#btnBuscarAVPS_Med", 'num');
    saltoSiguiente("#txtVolumenAsignarAAVPS_Med", "#txtMotivoAAVPS_Med", 'num',null,null,true);
//    saltoSiguiente("#txtDuracionAsignacionAAVPS_Med", "#txtMotivoAAVPS_Med", 'num');
    saltoSiguiente("#txtMotivoAAVPS_Med", "#btnAceptarAVPS_Med");
    $("#btnBuscarAVPS_Med").click(function(){
        if(validaDatosAVPS_Med()){
            muestraSuministroParaAsignarVolumenAVPS_Med();
        }
    });
    
    $("#btnAceptarAVPS_Med").click(function(){
        if(!evaluaCamposAVPS_Med()){
            if($("#txtIdTipoVolumenPromedioAAVPS_Med").val()==="2"){
                if($("#txtVolumenAsignarAAVPS_Med").val()<=0){
                    $("#mensajeAVPS_Med").html("<span class='lbFracaso'> VOLUMEN A ASIGNAR DEBE SER MAYOR A CERO</span>");
                    $("#txtVolumenAsignarAAVPS_Med").focus();
                    return;
                }
                /*
                if($("#txtDuracionAsignacionAAVPS_Med").val()<=0){
                    $("#mensajeAVPS_Med").html("<span class='lbFracaso'> NUMERO DE MESES DEBE SER MAYOR A CERO</span>");
                    $("#txtDuracionAsignacionAAVPS_Med").focus();
                    return;
                }
                */
            }else{
                //                $("#txtVolumenAsignarAAVPS_Med").val($("#txtVolumenPromedioUltimoSuministroAVPS_Med").val());
//                $("#txtDuracionAsignacionAAVPS_Med").val("0");
            }
            $("#mensajeAVPS_Med").html("");
            $("#dialog-ConfirmaGuardarAVPS_Med").dialog("open");
        }
    });
    
    $("#btnCerrarAVPS_Med").click(function(){
        cerrarPestania();
    });
}

function iniciarAVPS_Med(){
    $("#btnAceptarAVPS_Med").button('option','disabled',true);
    $("#txtNumInscripcionAVPS_Med").focus();
}

function evaluaCamposAVPS_Med(){
    var comCampos;
    comCampos = obteniendoCamposAVPS_Med();
    var mensaje = evaluarCamposVacios(comCampos);
    if($.trim(mensaje).length!=0){
        $("#mensajeAVPS_Med").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
        return true;
    }
    else{
        return false;
    }
}

function obteniendoCamposAVPS_Med(){
    var comCampos = [
    {
        id:"#txtVolumenAsignarAAVPS_Med", 
        descripcion:"VOLUMEN_ASIGNAR"
    },
    {
        id:"#txtIdTipoVolumenPromedioAAVPS_Med", 
        descripcion:"TIPO_VOLUMEN_PROMEDIO"
    },
    /*
    {
        id:"#txtDuracionAsignacionAAVPS_Med", 
        descripcion:"DURACI&Oacute;N"
    },
    */
    {
        id:"#txtMotivoAAVPS_Med", 
        descripcion:"MOTIVO"
    }  
    ];
    return comCampos;
}

function validaDatosAVPS_Med(){
    setMensaje("#mensajeAVPS_Med","",0);
    var numInscripcion = $("#txtNumInscripcionAVPS_Med").val();
    if($.trim(numInscripcion).length==0){
        setMensaje("#mensajeAVPS_Med","INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N",3);
        $("#txtNumInscripcionAVPS_Med").focus();
        return false;
    }
    if(!isNumeric(numInscripcion)){
        setMensaje("#mensajeAVPS_Med","CAMPO FALTANTE: N&Uacute;MERO DE INSCRIPCI&Oacute;N",3);
        $("#txtNumInscripcionAVPS_Med").focus();
        return false;
    }
    return true;
}

function muestraSuministroParaAsignarVolumenAVPS_Med(){
    var exito = false;
    ajaxGeneral("buscarSuministroParaAsignarVolumen.htm", {
        numInscripcion:$("#txtNumInscripcionAVPS_Med").val()
    },
    function(){
        bloqueaContenedor("#divAsignarVolumenSuministroAVPS_Med");
        $("#mensajeAVPS_Med").html("<span class='lbinfo2'>BUSCANDO SUMINISTRO...</span>");
        $("#btnBuscarAVPS_Med").button("option","disabled",true);
        $(".cajasAsignarVolumenSuministroAVPS_Med").val('');
        $("#formAAVPS_Med").get(0).reset();
        $("#txtVolumenPromedioUltimoSuministroAVPS_Med").val("");
        $("#btnAceptarAVPS_Med").button('option','disabled',true);
    },
    function(datare){
        ejecutarSuccessDefault(datare,
            function(msg,dat){
                $("#mensajeAVPS_Med").html(msg);
                var datar=JSON.parse(dat);
                var header = datar.suministroHeader;
                $("#txtnum_inscripcionAVPS_Med").val(header.numInscripcion);
                $("#txtNombreAVPS_Med").val(header.dni_cliente+" - "+header.nombreCliente);
                $("#txtDirAVPS_Med").val(header.direccionPredio);
                $("#txtCodCatAVPS_Med").val(header.codCatastral);
                $("#txtTipoServicioAVPS_Med").val(header.descTipoServicio);
                $("#txtTipoSuministroAVPS_Med").val(header.descTipoSuministro);
                
                if(header.habilitado===true){
                    $("#txtEstadoSuministroAVPS_Med").val("ACTIVO");
                }else{
                    $("#txtEstadoSuministroAVPS_Med").val("ANULADO");
                }
                
                $("#txtVolumenAsignarAAVPS_Med").val(datar.volumenPromedioUlt);
                if(datar.volumenPromedioUlt =="-1"){
                    $("#txtVolumenPromedioUltimoSuministroAVPS_Med").val("");
                }else{
                    $("#txtVolumenPromedioUltimoSuministroAVPS_Med").val(datar.volumenPromedioUlt);    
                }                
//                $("#txtDuracionAsignacionAAVPS_Med").val(datar.volumenPromedioAsignadoDuracion);                
                $("#formAAVPS_Med").find(":input").removeAttr("disabled");
                asignarValorAC("#txtIdTipoVolumenPromedioAAVPS_Med", "#txtDescTipoVolumenPromedioAAVPS_Med", datar.idTipoVolumenPromedio, seleccionTipoPromedioAVPS_Med);
                $("#btnAceptarAVPS_Med").button('option','disabled',false);
                exito = true;
                
            },
            function(msg){
                $("#mensajeAVPS_Med").html(msg);
                $("#formAAVPS_Med").find(":input").attr("disabled", "disabled");
            }, function(msg){
                $("#mensajeAVPS_Med").html(msg);
            }
            );
    },
    function(){
        $("#formAAVPS_Med").find(":input").attr("disabled", "disabled");
    },
    function(){
        $("#btnBuscarAVPS_Med").button("option","disabled",false);
        desbloqueaContenedor("#divAsignarVolumenSuministroAVPS_Med");
        if(exito===true){
            $("#txtIdTipoVolumenPromedioAAVPS_Med").focus();
        }
    }
    );
}

function seleccionTipoPromedioAVPS_Med(id){
    var AUTO= 1;
    if(id==AUTO){          
        $("#txtIdTipoVolumenPromedioAAVPS_Med").autocomplete('destroy');
        cargaDataAutoComp(getListaTipoVolumenPromedioAVPS_Med(), "#txtIdTipoVolumenPromedioAAVPS_Med", "#txtDescTipoVolumenPromedioAAVPS_Med","#txtMotivoAAVPS_Med", seleccionTipoPromedioAVPS_Med,null, "4015");        
        adco("#txtVolumenAsignarAAVPS_Med", false);
        $("#txtVolumenAsignarAAVPS_Med").val("PROX. FACT.");
    }else{                
        $("#txtIdTipoVolumenPromedioAAVPS_Med").autocomplete('destroy');
        cargaDataAutoComp(getListaTipoVolumenPromedioAVPS_Med(), "#txtIdTipoVolumenPromedioAAVPS_Med", "#txtDescTipoVolumenPromedioAAVPS_Med","#txtVolumenAsignarAAVPS_Med", seleccionTipoPromedioAVPS_Med,null, "4015");
        adco("#txtVolumenAsignarAAVPS_Med", true);
        if(isNumeric($("#txtVolumenPromedioUltimoSuministroAVPS_Med").val())){
            $("#txtVolumenAsignarAAVPS_Med").val($("#txtVolumenPromedioUltimoSuministroAVPS_Med").val());    
        }else{
            $("#txtVolumenAsignarAAVPS_Med").val("");    
        }        
    }
}