function inicializar_med_asignar_volumen_desague_fuente_propia(lista){
    crearComponentesAVDFP_Med(lista);
    asignarEventosAVDFP_Med();
    iniciarAVDFP_Med();
}

function getListaTipoVolumenPromedioAVDFP_Med(){
    return "";
}

function crearComponentesAVDFP_Med(lista){
    $("#btnBuscarAVDFP_Med").button();
    $("#btnAceptarAVDFP_Med").button();
    $("#btnCerrarAVDFP_Med").button();
    estilizaBoton("#btnAceptarAVDFP_Med", BTN.GUARDAR);
    estilizaBoton("#btnBuscarAVDFP_Med", BTN.BUSCAR);
    estilizaBoton("#btnCerrarAVDFP_Med", BTN.CANCELAR);
    buscaEscogeSuministro({
        input:'#txtNumInscripcionAVDFP_Med',
        btn:'#btnBuscarAVDFP_Med'
    });
    $('#tabs_AsignarVolumenSuministroAVDFP_Med').crearTabs();
    $("#tabs_AsignarVolumenSuministroAVDFP_Med").css("display", "block");
    $("#tabs_AsignarVolumenSuministroAVDFP_Med").find(":input").val("");
    $("#tabs_AsignarVolumenSuministroAVDFP_Med").find(":input").attr("disabled", true);
    $("#tabs_AsignarVolumenSuministroAVDFP_Med").tabs('select',0);
    getListaTipoVolumenPromedioAVDFP_Med = function(){
        var listaFiltrada = $.grep(lista.listaTipoVolumenPromedio, function (tipoPromedio) {
            return tipoPromedio.id === TIPO_VOLUMEN_PROMEDIO.PROMEDIO_AUTOMATICO || tipoPromedio.id === TIPO_VOLUMEN_PROMEDIO.PROMEDIO_ASIGNADO;
        });
        return listaFiltrada;
    };
    cargaDataAutoComp(getListaTipoVolumenPromedioAVDFP_Med(), "#txtIdTipoVolumenPromedioAAVDFP_Med", "#txtDescTipoVolumenPromedioAAVDFP_Med","#txtVolumenAsignarAAVDFP_Med", seleccionTipoPromedioAVDFP_Med,null, "4015");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarAVDFP_Med", null,
        function(){
            $("#dialog-ConfirmaGuardarAVDFP_Med").dialog("close");
            asignarVolumenSuministroAVDFP_Med();
        },null,"&#191;ESTA SEGURO QUE DESEA ASIGNAR VOLUMEN DESAG\xFCE A SUMINISTRO CON FUENTE PROPIA?");
}

function asignarVolumenSuministroAVDFP_Med(){
    var data = new Object();
    data.numInscripcion = $("#txtnum_inscripcionAVDFP_Med").val();        
    data.tipoVolumen = $("#txtIdTipoVolumenPromedioAAVDFP_Med").val();    
//    data.duracionAsignacion = $("#txtDuracionAsignacionAAVDFP_Med").val();
    data.motivoPromedioAsignado = esn($("#txtMotivoAAVDFP_Med").val());
    if(data.tipoVolumen==1){
        var input = $("#txtVolumenPromedioUltimoSuministroAVDFP_Med").val();
        var numeric = isNumeric(input);
        data.volumenAsignar = isNumeric(numeric)===true? $("#txtVolumenPromedioUltimoSuministroAVDFP_Med").val():-1;
    }else{
        data.volumenAsignar = $("#txtVolumenAsignarAAVDFP_Med").val();
    }
    
    ajaxGeneral("asignarVolumenDesagueSuministroFuentePropia.htm", data,function(){
        $("#mensajeAVDFP_Med").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnAceptarAVDFP_Med").button('option','disabled',true);
        bloqueaContenedor("#divAsignarVolumenSuministroAVDFP_Med");
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeAVDFP_Med").html(msg);            
            $("#txtVolumenPromedioUltimoSuministroAVDFP_Med").val(data.volumenAsignar);
        }, function(msg){
            $("#mensajeAVDFP_Med").html(msg);
           
        }, function(msg){
            $("#mensajeAVDFP_Med").html(msg);
        });
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeAVDFP_Med").html(errorThrown);
        $("#btnAceptarAVDFP_Med").button('option','disabled',false);
    }, function(){
        desbloqueaContenedor("#divAsignarVolumenSuministroAVDFP_Med");
        $("#btnAceptarAVDFP_Med").button("option","disabled",false);
    },false);
}
function asignarEventosAVDFP_Med(){
    saltoSiguiente("#txtNumInscripcionAVDFP_Med", "#btnBuscarAVDFP_Med", 'num');
    saltoSiguiente("#txtVolumenAsignarAAVDFP_Med", "#txtMotivoAAVDFP_Med", 'num',null,null,true);
//    saltoSiguiente("#txtDuracionAsignacionAAVDFP_Med", "#txtMotivoAAVDFP_Med", 'num');
    saltoSiguiente("#txtMotivoAAVDFP_Med", "#btnAceptarAVDFP_Med");
    $("#btnBuscarAVDFP_Med").click(function(){
        if(validaDatosAVDFP_Med()){
            muestraSuministroParaAsignarVolumenAVDFP_Med();
        }
    });
    
    $("#btnAceptarAVDFP_Med").click(function(){
        if(!evaluaCamposAVDFP_Med()){
            if($("#txtIdTipoVolumenPromedioAAVDFP_Med").val()==="2"){
                if($("#txtVolumenAsignarAAVDFP_Med").val()<=0){
                    $("#mensajeAVDFP_Med").html("<span class='lbFracaso'> VOLUMEN A ASIGNAR DEBE SER MAYOR A CERO</span>");
                    $("#txtVolumenAsignarAAVDFP_Med").focus();
                    return;
                }
                /*
                if($("#txtDuracionAsignacionAAVDFP_Med").val()<=0){
                    $("#mensajeAVDFP_Med").html("<span class='lbFracaso'> NUMERO DE MESES DEBE SER MAYOR A CERO</span>");
                    $("#txtDuracionAsignacionAAVDFP_Med").focus();
                    return;
                }
                */
            }else{
                //                $("#txtVolumenAsignarAAVDFP_Med").val($("#txtVolumenPromedioUltimoSuministroAVDFP_Med").val());
//                $("#txtDuracionAsignacionAAVDFP_Med").val("0");
            }
            $("#mensajeAVDFP_Med").html("");
            $("#dialog-ConfirmaGuardarAVDFP_Med").dialog("open");
        }
    });
    
    $("#btnCerrarAVDFP_Med").click(function(){
        cerrarPestania();
    });
}

function iniciarAVDFP_Med(){
    $("#btnAceptarAVDFP_Med").button('option','disabled',true);
    $("#txtNumInscripcionAVDFP_Med").focus();
}

function evaluaCamposAVDFP_Med(){
    var comCampos;
    comCampos = obteniendoCamposAVDFP_Med();
    var mensaje = evaluarCamposVacios(comCampos);
    if($.trim(mensaje).length!=0){
        $("#mensajeAVDFP_Med").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
        return true;
    }
    else{
        return false;
    }
}

function obteniendoCamposAVDFP_Med(){
    var comCampos = [
    {
        id:"#txtVolumenAsignarAAVDFP_Med", 
        descripcion:"VOLUMEN_ASIGNAR"
    },

    {
        id:"#txtIdTipoVolumenPromedioAAVDFP_Med", 
        descripcion:"TIPO_VOLUMEN_PROMEDIO"
    },     
    /*
    {
        id:"#txtDuracionAsignacionAAVDFP_Med", 
        descripcion:"DURACI&Oacute;N"
    },
    */
    {
        id:"#txtMotivoAAVDFP_Med", 
        descripcion:"MOTIVO"
    }  
    ];
    return comCampos;
}

function validaDatosAVDFP_Med(){
    setMensaje("#mensajeAVDFP_Med","",0);
    var numInscripcion = $("#txtNumInscripcionAVDFP_Med").val();
    if($.trim(numInscripcion).length==0){
        setMensaje("#mensajeAVDFP_Med","INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N",3);
        $("#txtNumInscripcionAVDFP_Med").focus();
        return false;
    }
    if(!isNumeric(numInscripcion)){
        setMensaje("#mensajeAVDFP_Med","CAMPO FALTANTE: N&Uacute;MERO DE INSCRIPCI&Oacute;N",3);
        $("#txtNumInscripcionAVDFP_Med").focus();
        return false;
    }
    return true;
}

function muestraSuministroParaAsignarVolumenAVDFP_Med(){
    var exito = false;
    ajaxGeneral("buscarSuministroParaAsignarVolumenDesagueSuministroFuentePropia.htm", {
        numInscripcion:$("#txtNumInscripcionAVDFP_Med").val()
    },
    function(){
        bloqueaContenedor("#divAsignarVolumenSuministroAVDFP_Med");
        $("#mensajeAVDFP_Med").html("<span class='lbinfo2'>BUSCANDO SUMINISTRO...</span>");
        $("#btnBuscarAVDFP_Med").button("option","disabled",true);
        $(".cajasAsignarVolumenSuministroAVDFP_Med").val('');
        $("#formAAVDFP_Med").get(0).reset();
        $("#txtVolumenPromedioUltimoSuministroAVDFP_Med").val("");
        $("#btnAceptarAVDFP_Med").button('option','disabled',true);
    },
    function(datare){
        ejecutarSuccessDefault(datare,
            function(msg,dat){
                $("#mensajeAVDFP_Med").html(msg);
                var datar=JSON.parse(dat);
                var header = datar.suministroHeader;
                $("#txtnum_inscripcionAVDFP_Med").val(header.numInscripcion);
                $("#txtNombreAVDFP_Med").val(header.dni_cliente+" - "+header.nombreCliente);
                $("#txtDirAVDFP_Med").val(header.direccionPredio);
                $("#txtCodCatAVDFP_Med").val(header.codCatastral);
                $("#txtTipoServicioAVDFP_Med").val(header.descTipoServicio);
                $("#txtTipoSuministroAVDFP_Med").val(header.descTipoSuministro);
                
                if(header.habilitado===true){
                    $("#txtEstadoSuministroAVDFP_Med").val("ACTIVO");
                }else{
                    $("#txtEstadoSuministroAVDFP_Med").val("ANULADO");
                }
                
                $("#txtVolumenAsignarAAVDFP_Med").val(datar.volumenPromedioUlt);
                if(datar.volumenPromedioUlt =="-1"){
                    $("#txtVolumenPromedioUltimoSuministroAVDFP_Med").val("");
                }else{
                    $("#txtVolumenPromedioUltimoSuministroAVDFP_Med").val(datar.volumenPromedioUlt);    
                }                
//                $("#txtDuracionAsignacionAAVDFP_Med").val(datar.volumenPromedioAsignadoDuracion);                
                $("#formAAVDFP_Med").find(":input").removeAttr("disabled");
                asignarValorAC("#txtIdTipoVolumenPromedioAAVDFP_Med", "#txtDescTipoVolumenPromedioAAVDFP_Med", datar.idTipoVolumenPromedio, seleccionTipoPromedioAVDFP_Med);
                $("#btnAceptarAVDFP_Med").button('option','disabled',false);
                exito = true;
                
            },
            function(msg){
                $("#mensajeAVDFP_Med").html(msg);
                $("#formAAVDFP_Med").find(":input").attr("disabled", "disabled");
            }, function(msg){
                $("#mensajeAVDFP_Med").html(msg);
            }
            );
    },
    function(){
        $("#formAAVDFP_Med").find(":input").attr("disabled", "disabled");
    },
    function(){
        $("#btnBuscarAVDFP_Med").button("option","disabled",false);
        desbloqueaContenedor("#divAsignarVolumenSuministroAVDFP_Med");
        if(exito===true){
            $("#txtIdTipoVolumenPromedioAAVDFP_Med").focus();
        }
    }
    );
}

function seleccionTipoPromedioAVDFP_Med(id){
    var AUTO= 1;
    if(id==AUTO){          
        $("#txtIdTipoVolumenPromedioAAVDFP_Med").autocomplete('destroy');
        cargaDataAutoComp(getListaTipoVolumenPromedioAVDFP_Med(), "#txtIdTipoVolumenPromedioAAVDFP_Med", "#txtDescTipoVolumenPromedioAAVDFP_Med","#txtMotivoAAVDFP_Med", seleccionTipoPromedioAVDFP_Med,null, "4015");        
        adco("#txtVolumenAsignarAAVDFP_Med", false);
        $("#txtVolumenAsignarAAVDFP_Med").val("PROX. FACT.");
    }else{                
        $("#txtIdTipoVolumenPromedioAAVDFP_Med").autocomplete('destroy');
        cargaDataAutoComp(getListaTipoVolumenPromedioAVDFP_Med(), "#txtIdTipoVolumenPromedioAAVDFP_Med", "#txtDescTipoVolumenPromedioAAVDFP_Med","#txtVolumenAsignarAAVDFP_Med", seleccionTipoPromedioAVDFP_Med,null, "4015");
        adco("#txtVolumenAsignarAAVDFP_Med", true);
        if(isNumeric($("#txtVolumenPromedioUltimoSuministroAVDFP_Med").val())){
            $("#txtVolumenAsignarAAVDFP_Med").val($("#txtVolumenPromedioUltimoSuministroAVDFP_Med").val());    
        }else{
            $("#txtVolumenAsignarAAVDFP_Med").val("");    
        }        
    }
}