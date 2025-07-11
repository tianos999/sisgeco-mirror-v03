function iniciar_cmed_administrarHistoricoMedidor(numMedidor,listaTipoMovHM,listaMotivoHM,listaTipoCaja,listaEstadoCaja,listaTipoUbicacionMedidor, fechaActual){
    
    saltoSiguiente("#fechaAHM", "#lecturaAHM");
    saltoSiguiente("#txt_codMedidorAHM", "#btnBuscarNumInscripcionAHM_Cmed");
    saltoSiguiente("#txtObsAHM", "#btnGuardarAHM");    
    saltoSiguiente("#lecturaAHM", "#flag_punterogirandoAHM", "num");
    saltoSiguiente("#flag_punterogirandoAHM", "#flag_precintoseguridadAHM");
    saltoSiguiente("#flag_precintoseguridadAHM", "#flag_visorlecturaAHM");
    saltoSiguiente("#flag_visorlecturaAHM", "#txtIdUbicacionACP");
    saltoSiguiente("#txtIdUbicacionACP", "#txtIdEstadoCajaACP");
    saltoSiguiente("#txtIdEstadoCajaACP", "#txtIdTipoCajaACP");
    saltoSiguiente("#txtIdTipoCajaACP", "#btnGuardarAHM");
    $("#flag_punterogirandoAHM").keypress(function(event){
        if(event.which==13){
            $("#flag_precintoseguridadAHM").focus();
            return false;
        }
    });
    $("#flag_precintoseguridadAHM").keypress(function(event){
        if(event.which==13){
            $("#flag_visorlecturaAHM").focus();
            return false;
        }
    });
    $("#flag_visorlecturaAHM").keypress(function(event){
        if(event.which==13){
            $("#txtIdUbicacionACP").focus();
            return false;
        }
    });    
    $('#flag_retAHM').attr('disabled',true);
    $("#btnGuardarAHM").click( function (){
        verificar_Guardar_AHM_Cmed();
    });    
    $("#btnEliminarAHM").click(function (){
        $("#dialog-elimAHM").dialog("open");
    });    
    $("#btnBuscarNumInscripcionAHM_Cmed").click(function (){
        buscarMedidorAHM_Cat();
    });
    $("#btnBuscarNumInscripcionAHM_Cmed").button();
    $("#btnGuardarAHM").button();
    $("#btnEliminarAHM").button();
    $("#btnCancelarAHM").button();
    estilizaBoton("#btnBuscarNumInscripcionAHM_Cmed", BTN.BUSCAR);
    estilizaBoton("#btnGuardarAHM", BTN.GUARDAR);
    estilizaBoton("#btnEliminarAHM", BTN.ELIMINAR);
    estilizaBoton("#btnCancelarAHM", BTN.ATRAS_REGRESAR);
    var numMed=numMedidor;
    if(numMed != ""){
        buscarMedidorAHM_Cat();
    }
    verifica_tipo_mov();    
    $("#fechaAHM").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(dateText, inst){
            $("#fechaAHM").valid();
//            $("#lecturaAHM").focus();
        }
    });
    $("#f1AHM").validate({
        rules:{
            fechaAHM:{
                dateITA: true
            }
        },
        messages:{
            fechaAHM: "Fecha Invalida"
        }
    });
    
    cargaDataAutoComp(listaTipoMovHM, "#txtIdTipoMovimientoACP","#txtDescTipoMovimientoACP", "#txtIdMotivoCambioACP",
        function(id){
            if(id=='R')   {
                $("#flag_retAHM").attr("checked",true);
            }else{
                $("#flag_retAHM").attr("checked",false);
            }
        });
    
    cargaDataAutoComp(listaMotivoHM, "#txtIdMotivoCambioACP","#txtDescMotivoCambioACP", "#fechaAHM",null, null,"401");
    cargaDataAutoComp(listaTipoCaja, "#txtIdTipoCajaACP","#txtDescTipoCajaACP", "#txtObsAHM",null, null,"403");
    cargaDataAutoComp(listaEstadoCaja, "#txtIdEstadoCajaACP","#txtDescEstadoCajaACP", "#txtIdTipoCajaACP",null, null,"404");
    cargaDataAutoComp(listaTipoUbicacionMedidor, "#txtIdUbicacionACP","#txtDescUbicacionACP", "#txtIdEstadoCajaACP", null,null,"120");
    
    crearDialogMensajeConfirmacion("#dialog-guardarMovimientoAHM_Cmed", null,
        function(){
            guardarMovimientoAHM_Cmed();
            $("#dialog-guardarMovimientoAHM_Cmed").dialog('close');
        },
        function(){
            $("#dialog-guardarMovimientoAHM_Cmed").dialog('close');
        },
        "\u00BF Seguro que desea guardar el detalle del medidor ?");        
    crearDialogMensajeConfirmacion("#dialog-elimAHM", null,
        function(){
            eliminarAHM();
            $("#dialog-elimAHM").dialog('close');
        },
        function(){
            $("#dialog-elimAHM").dialog('close');
        },
        "\u00BF  Seguro de eliminar el detalle del medidor ?");
}
function buscarMedidorAHM_Cat(){
    if($("#idMedAHM").val()!=$("#txt_codMedidorAHM").val().replace(/^\s*|\s*$/g,"")){
        var dataPost =  {
            id:$("#txt_codMedidorAHM").val().replace(/^\s*|\s*$/g,""),
            numInscr:$("#numInscripcionAHM").val()
        };
            
        ajaxGeneral('buscarMedidor_AdminHistMed.htm', dataPost, 
            function (){ 
                $("#btnBuscarNumInscripcionAHM_Cmed").button("option", "disabled",true);
                setMensaje("#mensajeAHM","BUSCANDO...",1);                            
            },
            function (datare){ 
                ejecutarSuccessDefault(datare,
                    function(mensaje,datar){
                        var mydata = JSON.parse(datar);
                        $("#mensajeAHM").html(mensaje);          
                        if(mydata.idMedidor.length>0){
                            $("#txt_codMedidorAHM").val(mydata.idMedidor.replace(/^\s*|\s*$/g,""));
                        }                    
                        $("#txt_marcaAHM").val(mydata.marca);
                        $("#txt_fec_frabAHM").val(mydata.fechaFabMedidor);
                        $("#txt_capacidadAHM").val(mydata.capacidad);
                        $("#txt_modeloAHM").val(mydata.modelo);
                        $("#txt_diametroAHM").val(decodificaHtml(mydata.diametro));
                        $("#txt_condicionAHM").val(mydata.condicion);
                        $("#btnGuardarAHM").button("option","disabled",false);
                        $("#txtIdMedidorAHCM").val(mydata.idMedidor.replace(/^\s*|\s*$/g,""));
                        cargaDataAutoComp(mydata.listaTipoHistTipoMov, "#txtIdTipoMovimientoACP","#txtDescTipoMovimientoACP", "#txtIdMotivoCambioACP",
                            function(id){
                                if(id=='R')   {
                                    $("#flag_retAHM").attr("checked",true);
                                }else{
                                    $("#flag_retAHM").attr("checked",false);
                                }
                            });
                        $("#txtIdTipoMovimientoACP").focus();                        
                    },
                    function(mensaje){
                        $("#mensajeAHM").html(mensaje);                    
                        $("#btnGuardarAHM").button("option","disabled",true);
                        $("#txtIdMedidorAHCM").val("");
                    },
                    function(mensaje){
                        $("#mensajeAHM").html(mensaje); 
                        $("#btnGuardarAHM").button("option","disabled",true);
                    }
                    );
                
            },
            function (a,b,errorThrow){
                $("#mensajeAHM").html(errorThrow);
            },
            function (){
                var desactivar = $("#miTareaAHM").val()=="U";
                desactivar = desactivar?desactivar:(trim($("#ultimoTipoMovAHM").val()).length>0 && trim($("#ultimoTipoMovAHM").val())!=='RETIRO DEFINITIVO');
                adcoui("#btnBuscarNumInscripcionAHM_Cmed",!desactivar);
                adco("#txt_codMedidorAHM",!desactivar);
                $("#btnBuscarNumInscripcionAHM_Cmed").blur();
            }
            );
    }
}
function funcion_regresar_HCM(){
    $("#txtIdMedidorAHCM").val("");
    $('#btnCancelarAHM').button('option','disabled',true);
    $('#btnGuardarAHM').button('option','disabled',true);
    $('#btnEliminarAHM').button('option','disabled',true);
    cargaDinamicoComercial($('#idFlujo_AdminHistoricoMedidor').val(), "regreHistMedidores", "#div_AdminHistMed",{
        numInscri:$("#numInscripcionAHM").val()
    });        
}
function verificar_Guardar_AHM_Cmed(){
    $("#mensajeAHM").html("");
    var comp_admHistMed = [
    {
        id:'#txtIdMedidorAHCM' , 
        descripcion:'CODIGO_MEDIDOR'
    },
    {
        id:'#txtIdTipoMovimientoACP' , 
        descripcion:'TIPO_MOVIMIENTO'
    },
    {
        id:'#fechaAHM', 
        descripcion: 'FECHA'
    },
    {
        id:'#txtIdMotivoCambioACP' , 
        descripcion:'MOTIVO_CAMBIO'
    },
    {
        id:'#lecturaAHM' , 
        descripcion:'LECTURA'
    },
    {
        id:'#txtIdUbicacionACP' , 
        descripcion:'UBICACION'
    },
    {
        id:'#txtIdEstadoCajaACP' , 
        descripcion:'ESTADO_DE_LA_CAJA'
    },
    {
        id:'#txtIdTipoCajaACP' , 
        descripcion:'TIPO_DE_CAJA'
    }
    
    ];      
    var mensaje = evaluarCamposVacios(comp_admHistMed);
    if($.trim(mensaje).length!=0){  
        $("#mensajeAHM").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+ "</span>");
    }else {
        $("#dialog-guardarMovimientoAHM_Cmed").dialog('open');
    }
}
    
function guardarMovimientoAHM_Cmed(){                   
    if($("#lecturaAHM").val()==""){
        $("#lecturaAHM").val('0');
    }
    var dataPost= {
        id:$("#txtIdMedidorAHCM").val().replace(/^\s*|\s*$/g,""),
        numInscripcionAHM:$("#numInscripcionAHM").val(),
        numDetalle:$("#numDetalle").val(),
        cb_tipo_movAHM:$("#txtIdTipoMovimientoACP").val(),
        fechaAHM:$("#fechaAHM").val(),
        lecturaAHM:$("#lecturaAHM").val(),
        flag_retAHM:$('#flag_retAHM').attr('checked'),
        cmb_motivoAHM:$("#txtIdMotivoCambioACP").val(),
        ubicacionAHM:$("#txtIdUbicacionACP").val(),
        flag_punterogirandoAHM:$('#flag_punterogirandoAHM').attr('checked'),
        flag_precintoseguridadAHM:$('#flag_precintoseguridadAHM').attr('checked'),
        flag_visorlecturaAHM:$('#flag_visorlecturaAHM').attr('checked'),
        cb_tipocajaAHM:$("#txtIdTipoCajaACP").val(),
        cb_estadocajaAHM:$("#txtIdEstadoCajaACP").val(),
        txtObsAHM:$("#txtObsAHM").val()    
    };
                
    ajaxGeneral('guardarHistMed.htm', dataPost,
        function (){
            $("#mensajeAHM").html("<span class='lbinfo'>Guardando ...</label>");
            $("#btnGuardarAHM").button("option","disabled",true);
        },
        function(datare){
            //datare=datar;
            ejecutarSuccessDefault(datare,
                function(mensaje,datar){
                    $("#mensajeAHM").html(mensaje);
                    setTimeout(function(){
                        funcion_regresar_HCM()
                        },T_NORMAL);
                    
                },
                function(mensaje){ 
                    $("#mensajeAHM").html(mensaje);                       
                },
                function(mensaje){
                    $("#mensajeAHM").html(mensaje);
                }
                );    
        },
        function(){ },
        function() {
            $("#btnGuardarAHM").button("option","disabled",false);
        }
        );        
};
function eliminarAHM()
{
    var dataPost = {
        id:$("#txt_codMedidorAHM").val().replace(/^\s*|\s*$/g,""),
        numDetalle:$("#numDetalle").val()
    };
    ajaxGeneral("eliminarHistMed.htm", dataPost,
        function(){
            $("#btnEliminarAHM").button("option","disabled",true);
            $("#btnGuardarAHM").button("option","disabled",true);
        } , 
        function (datare){
            ejecutarSuccessDefault(datare, 
                function(mensaje, datar){
                    $("#mensajeAHM").html(mensaje);   
                    funcion_regresar_HCM();
                }, 
                function (mensaje){
                    $("#mensajeAHM").html(mensaje);   
                },
                function(mensaje){
                    $("#mensajeAHM").html(mensaje);   
                });
        }, 
        function (){
            $("#btnEliminarAHM").button("option","disabled",true);
        }, 
        function(){
            $("#btnEliminarAHM").button("option","disabled",false);
        }
        );
}

function verifica_tipo_mov()
{
    $('#flag_retAHM').attr('disabled',true);
    if($("#txtIdTipoMovimientoACP").val()=='R')
    {
        $('#flag_retAHM').attr('checked',true);
        $('#lbRetDef').css('color', '');
        $("#cargandoAHM").html("Retiro definitivo retirar\u00E1 el Medidor definitivamente en el SICI.");
    }
    else{
        $('#flag_retAHM').attr('checked','');
        $('#lbRetDef').css('color', '#aaa');
        $("#cargandoAHM").html("");
    }
}

function ejecutaTareita(miTareita,detalleHistMedidor){
    if(miTareita=="U"){
        try{
            var miDatar=JSON.parse(detalleHistMedidor);
        }
        catch(ex){
            $("#msgAHM").html(msjErrorJSONData);
            return;
        }
        if(miDatar != "null"){
            $("#txt_codMedidorAHM").val(miDatar.idMedidor);
            $("#txtIdMedidorAHCM").val($("#txt_codMedidorAHM").val());
            $("#idMedAHM").val(miDatar.idMedidor);
            $("#txt_marcaAHM").val(decodificaHtml(miDatar.marca));
            $("#txt_fec_frabAHM").val(miDatar.fechaFabMedidor);
            $("#txt_capacidadAHM").val(decodificaHtml(miDatar.capacidad));            
            $("#txt_modeloAHM").val(decodificaHtml(miDatar.modelo));
            $("#txt_diametroAHM").val(decodificaHtml(miDatar.diametro));           
            $("#txt_condicionAHM").val(miDatar.condicion);    
            $("#fechaAHM").val(miDatar.fechaRegistro);
            asignarValorAC("#txtIdTipoMovimientoACP", "#txtDescTipoMovimientoACP", miDatar.tipoMovimiento);
            $("#txtIdTipoMovimientoACP").attr('disabled',true);
            $("#lecturaAHM").val(miDatar.lectura);            
            asignarValorAC("#txtIdUbicacionACP", "#txtDescUbicacionACP", miDatar.ubicacion);
            $("#flag_retAHM").attr('checked',miDatar.retirado=="true"?true:false);
            $("#flag_retAHM").attr('disabled',$("#txtIdTipoMovimientoACP").val()=='I');
            $("#flag_punterogirandoAHM").attr('checked',miDatar.puntero=="true"?true:false);
            $("#flag_precintoseguridadAHM").attr('checked',miDatar.precinto=="true"?true:false);
            $("#flag_visorlecturaAHM").attr('checked',miDatar.visor=="true"?true:false);
            asignarValorAC("#txtIdTipoCajaACP", "#txtDescTipoCajaACP", miDatar.tipoCaja);
            asignarValorAC("#txtIdEstadoCajaACP", "#txtDescEstadoCajaACP", miDatar.estadoCaja);
            $("#txtObsAHM").val(miDatar.obser);
            asignarValorAC("#txtIdMotivoCambioACP", "#txtDescMotivoCambioACP", miDatar.motivo);
            $("#btnBuscarNumInscripcionAHM_Cmed").button("option","disabled",true);
            $("#txt_codMedidorAHM").attr("disabled",true);
            $("#mensajeAHM").html("<br />");
        }
    }else{
        $("#mensajeAHM").html("<span class='lbinfo'>Ingrese C&Oacute;digo de medidor</span>")
        $("#txt_codMedidorAHM").focus();
    }
    $("#btnEliminarAHM").button("option","disabled",$("#idMedAHM").val()=='');
    $("#btnGuardarAHM").button("option","disabled",$("#idMedAHM").val()=='');
}