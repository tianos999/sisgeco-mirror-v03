var reqNumInscripcion = true;
function inicializar_cas_registrarOcurrencia(listaSistemasCAS,fechaActual,listaAccionesOcurrenciasCAS,listaTipoServiceCAS){
    $("#btnGuardarRegOcu_CAS").button();
    $("#btnLimpiarRegOcu_CAS").button();
    $("#btnCancelarRegOcu_CAS").button();
    $("#btnReloadNumInsRegOcu_CAS").button();
    $("#btnReloadBuscaMedidorRegOcu_CAS").button();
    $("#btnReloadBuscaSolicitudRegOcu_CAS").button();
    
    estilizaBoton("#btnGuardarRegOcu_CAS",BTN.GUARDAR);
    estilizaBoton("#btnLimpiarRegOcu_CAS",BTN.NUEVO);
    estilizaBoton("#btnCancelarRegOcu_CAS",BTN.CANCELAR);
    estilizaBoton("#btnReloadNumInsRegOcu_CAS",BTN.BUSCAR);
    estilizaBoton("#btnReloadBuscaMedidorRegOcu_CAS",BTN.BUSCAR);
    estilizaBoton("#btnReloadBuscaSolicitudRegOcu_CAS",BTN.BUSCAR);
    
     limitarCajaTexto("#txtObsRegOcu_CAS", 100);
    buscaEscogeSuministro({
        input: '#txtNumInsRegOcu_CAS',
        btn: null
    });
    $("#btnLimpiarRegOcu_CAS").click(function(){
        cargaDinamicoComercial($("#id_flujo_RegistrarOcurrencia_CAS").val(), "accionReiniciarRegistrarOcurrencia", $("#divPadreRegistrarOcurrencia_CAS"), {});
    });
    
    $("#btnCancelarRegOcu_CAS").click(function(){
        $( "#dialog-ConfirmaCancelarRegOcu" ).dialog('open');
    });
    
    $("#btnReloadNumInsRegOcu_CAS").click(function(){
        $("#msjBuscaRegOcu_CAS").html("");
        $("#txtNumInsRegOcu_CAS" ).val("");
        $("#txtNombreRegOcu_CAS" ).val("");
        $("#txtDirRegOcu_CAS" ).val("");
        $("#txtCodCatRegOcu_CAS" ).val("");
        $("#btnReloadNumInsRegOcu_CAS").hide(250);
        $("#btnReloadBuscaMedidorRegOcu_CAS").click();
        $("#txtNumInsRegOcu_CAS").attr("readonly",false);
        $("#txtNumInsRegOcu_CAS").unbind();
        eventotxtNumInsRegOcu_CAS();
        $("#txtNumInsRegOcu_CAS" ).focus();
    });
    
    $("#btnReloadBuscaMedidorRegOcu_CAS").click(function(){
        $("#msjBuscaMedidorRegOcu_CAS").html("");
        $("#txtIdMedidorRegOcu_CAS" ).val("");
        $("#idMedidorEncontradoRegOcu_CAS").val("");
        $("#btnReloadBuscaMedidorRegOcu_CAS").hide(250);
        $("#txtIdMedidorRegOcu_CAS").attr("readonly",false);
        $("#txtIdMedidorRegOcu_CAS").unbind();
        eventotxtMedidorRegOcu_CAS();
        $("#txtIdMedidorRegOcu_CAS" ).focus();
    });
    $("#btnReloadBuscaSolicitudRegOcu_CAS").click(function(){
        $("#msjBuscaSolicitudRegOcu_CAS").html("");
        $("#txtNumSolRegOcu_CAS" ).val("");
        $("#idMedidorEncontradoRegOcu_CAS").val("");
        $("#btnReloadBuscaSolicitudRegOcu_CAS").hide(250);
        $("#txtNumSolRegOcu_CAS").attr("readonly",false);
        $("#txtNumSolRegOcu_CAS").unbind();
        eventotxtNumSolicitudOcu_CAS();
        $("#txtNumSolRegOcu_CAS" ).focus();
    });
    $("#chkOnlyNotificacionRegOcu_CAS").click(function(){
        asignarValorAC("#txtIdAreaRegOcu_CAS", "#txtDescAreaRegOcu_CAS", "");
        asignarValorAC("#txtIdAccionRegOcu_CAS", "#txtDescAccionRegOcu_CAS", "");
        $("#txtIdAreaRegOcu_CAS").focus();
    });
    $("#btnGuardarRegOcu_CAS").click(function(){

        var prueba = [
            {id:"#txtIdTipoServiceRegOcu_CAS",descripcion:"SERVICE"},
            {id:"#txtIdAreaRegOcu_CAS",descripcion:"\xC1REA"},
            {id:"#txtIdAccionRegOcu_CAS",descripcion:"ACCI&Oacute;N"},
            {id:"#txtFechaRegOcu_CAS",descripcion:"FECHA"},
            {id:"#txtNombreRegOcu_CAS",descripcion:"DATOS_DEL_CLIENTE"}
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#msjGuardaRegOcu_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            if(reqNumInscripcion){
                prueba = [{id:"#txtNumInsRegOcu_CAS",descripcion:"NUM_INSCRIPCION"}];
                mensaje = evaluarCamposVacios(prueba);
                if($.trim(mensaje).length!=0){
                    $("#msjGuardaRegOcu_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES EN DATOS DEL CLIENTE : "+mensaje+"</span>");
                }else{
                    $("#msjGuardaRegOcu_CAS").html("");
                    $("#dialog-ConfirmaGuardarRegOcu").dialog('open');
                }
            }else{
                $("#msjGuardaRegOcu_CAS").html("");
                $("#dialog-ConfirmaGuardarRegOcu").dialog('open');
            }
        }

    });
    verificarCambiosAC("#txtIdAreaRegOcu_CAS", ["#txtDescAreaRegOcu_CAS","#txtIdAccionRegOcu_CAS","#txtDescAccionRegOcu_CAS"]);
    cargaDataAutoComp(listaTipoServiceCAS,"#txtIdTipoServiceRegOcu_CAS","#txtDescTipoServiceRegOcu_CAS","#txtIdAreaRegOcu_CAS",null,null,"9011");
    cargaDataAutoComp(listaSistemasCAS, "#txtIdAreaRegOcu_CAS",  "#txtDescAreaRegOcu_CAS", "#txtIdAccionRegOcu_CAS", 
    function(){
        var idArea = $("#txtIdAreaRegOcu_CAS").val();
        var listaAccionesTmp = JSON.parse(listaAccionesOcurrenciasCAS);
        var listaAcciones= new Array();
        for(var i in listaAccionesTmp){
            listaAccionesTmp[i].descripcion=decodificaHtml(listaAccionesTmp[i].descripcion);
            if(listaAccionesTmp[i].idSis==idArea){
                var ob = new Object();
                if($("#chkOnlyNotificacionRegOcu_CAS").is(":checked")){
                    if(listaAccionesTmp[i].id===1140 || listaAccionesTmp[i].id===1141){
                        ob.id=listaAccionesTmp[i].id;
                        ob.descripcion=listaAccionesTmp[i].descripcion;
                        ob.otroCampo=listaAccionesTmp[i].req_sumi;
                        listaAcciones.push(ob);
                    }
                }else{
                    ob.id=listaAccionesTmp[i].id;
                    ob.descripcion=listaAccionesTmp[i].descripcion;
                    ob.otroCampo=listaAccionesTmp[i].req_sumi;
                    listaAcciones.push(ob);
                }                
            }
        }
        $("#txtIdAccionRegOcu_CAS").autocomplete( "destroy" );
        $("#txtIdAccionRegOcu_CAS").val("");
        $("#txtDescAccionRegOcu_CAS").val("");
        cargaDataAutoComp(listaAcciones, "#txtIdAccionRegOcu_CAS", "#txtDescAccionRegOcu_CAS", "#txtObsRegOcu_CAS",
            function(idCodAccion,requiereSuministro){
                reqNumInscripcion= (requiereSuministro==="true")?true:false;
                if(reqNumInscripcion){
                    $(".cls_ClienteRegOcu_CAS").attr("readonly",true);
                    $("#txtNumInsRegOcu_CAS").attr("readonly",false);
                    saltoSiguiente("#txtObsRegOcu_CAS", "#txtNumInsRegOcu_CAS");
                }else{
                    $(".cls_ClienteRegOcu_CAS").attr("readonly",true);
                    $("#txtNumInsRegOcu_CAS").attr("readonly",true);
                    saltoSiguiente("#txtObsRegOcu_CAS", "#txtNumSolRegOcu_CAS");
                }
                $("#txtNumInsRegOcu_CAS").val("");
                $("#txtIdMedidorRegOcu_CAS").attr("readonly",false);
                $("#txtNumSolRegOcu_CAS").attr("readonly",false);
                
                //VErificamos si es un servicio de cierre
                switch (idCodAccion) {
                    case '500':
                    case '502':
                    case '503':
                    case '504':
                    case '506':
                    case '509':
                    case '510':
                    case '709':
                    case '710':
                    case '720':
                    case '721':
                    case '722':
                    case '723':
                    case '724':
                    case '725':
                    case '726':
                    case '727':
                    case '728':
                    case '729':
                    case '730':
                    case '731':
                    case '732':
                    case '733':
                        $("#chkConCargo_CAS").prop("checked", true);
                        $(".clChkConCargo_CAS").show();
                        break;
                    default:
                        $(".clChkConCargo_CAS").hide();
                }
                    
            },null,null,null,true);
    });
    saltoSiguiente("#txtNombreRegOcu_CAS", "#txtDirRegOcu_CAS");
    saltoSiguiente("#txtDirRegOcu_CAS", "#txtIdMedidorRegOcu_CAS");
    saltoSiguiente("#txtNumSolRegOcu_CAS", "#txtIdMedidorRegOcu_CAS");
    saltoSiguiente("#txtFechaRegOcu_CAS", "#txtObsRegOcu_CAS");
    saltoSiguiente("#txtIdMedidorRegOcu_CAS", "#btnGuardarRegOcu_CAS");
}
function registrarOcurrencia(){
    var miData = {
        numInscripcion: $("#txtNumInsRegOcu_CAS").val(),
        codSistema: $("#txtIdAreaRegOcu_CAS").val(),
        codTipoAccion: $("#txtIdAccionRegOcu_CAS").val(),
        direccion: $("#txtDirRegOcu_CAS").val(),
        nombreCliente: $("#txtNombreRegOcu_CAS").val(),
        codCatastral: $("#txtCodCatRegOcu_CAS").val(),
        codMedidor: $("#txtIdMedidorRegOcu_CAS").val(),
        nroSolicitud: $("#txtNumSolRegOcu_CAS").val(),
        observacion: esn($("#txtObsRegOcu_CAS").val()),
        idTipoService: $("#txtIdTipoServiceRegOcu_CAS").val(),
        flagConCargo: $("#chkConCargo_CAS").is(":hidden") ? null: $("#chkConCargo_CAS").is(":checked")
    };

    ajaxGeneral("registrarOcurrencia.htm", miData,
    function(){
        $("#btnGuardarRegOcu_CAS").button('option','disabled',true);
        setMensaje("#msjGuardaRegOcu_CAS","GUARDANDO...",1);
    },
    function(data){
        ejecutarSuccessDefault(data, 
        function(mensaje, data){
            $("#msjGuardaRegOcu_CAS").html(mensaje);
            $("#btnLimpiarRegOcu_CAS").focus();
        }, 
        function(mensaje){ $("#msjGuardaRegOcu_CAS").html(mensaje);  },
        function(mensaje){ $("#msjGuardaRegOcu_CAS").html(mensaje); });

    },
    function(){
        $("#btnGuardarRegOcu_CAS").button('option','disabled',false);
    },
    function(){
        //gotoHead ();
    });
}
function eventotxtNumSolicitudOcu_CAS(){
    ejecutarAccionEnterComponente("#txtNumSolRegOcu_CAS", function(){        
        if($.trim($("#txtNumSolRegOcu_CAS").val()).length==0){
            $("#msjBuscaSolicitudRegOcu_CAS").html("");
            $("#txtIdMedidorRegOcu_CAS").focus();
            return;
        }
        var numSolicitud = $("#txtNumSolRegOcu_CAS").val();
        if(isNumeric(numSolicitud)){
            obtenerInfoSolicitudRegOcu_CAS(numSolicitud);
        }
    });
}
function obtenerInfoSolicitudRegOcu_CAS(numSolicitud){
    var dataPost =  {
            num_sol:numSolicitud
        };
    ajaxGeneral('buscarInfoSolicitud_RegOcuCAS.htm',dataPost, 
        function(){
            $("#numSolicitudEncontradoRegOcu_CAS").val("");
            $("#txtNumSolRegOcu_CAS").attr("readonly",true);
            $("#txtNumSolRegOcu_CAS").unbind();
            $("#msjBuscaSolicitudRegOcu_CAS").html("<span class='lbinfo2'> OBTENIENDO INFORMACI&Oacute;N DE SOLICITUD...</span>");
        },
        function(datare){
            ejecutarSuccessDefault(datare, function(msj,data){
                var mydata = JSON.parse(data);
                if(mydata.numSolicitud>0){
                    $("#numSolicitudEncontradoRegOcu_CAS").val(mydata.numSolicitud);
                    $("#txtNombreRegOcu_CAS").val(mydata.nombreCliente);
                    $("#txtDirRegOcu_CAS").val(mydata.direccion);
                    $("#txtCodCatRegOcu_CAS").val(mydata.codCatastral);                    
                }
                $("#msjBuscaSolicitudRegOcu_CAS").html(msj);
                $("#btnReloadBuscaSolicitudRegOcu_CAS").show(250);
                $("#btnGuardarRegOcu_CAS").button("option","disabled",false);
            }, function(msj){
                $("#txtNumSolRegOcu_CAS").attr("readonly",false);
                $("#msjBuscaSolicitudRegOcu_CAS").html(msj);
                eventotxtNumSolicitudOcu_CAS();
                $("#btnGuardarRegOcu_CAS").button("option","disabled",true);
            }, function(msj){
                $("#txtNumSolRegOcu_CAS").attr("readonly",false);
                $("#msjBuscaSolicitudRegOcu_CAS").html(msj);
                eventotxtNumSolicitudOcu_CAS();
                $("#btnGuardarRegOcu_CAS").button("option","disabled",true);
            },null,null,null,false);
        }, 
        function(jqXHR, textStatus, errorThrown){
            $("#msjBuscaSolicitudRegOcu_CAS").html("<span class='lbFracaso'> "+textStatus+"</span>");
        }, 
        function(){
            if($("#numSolicitudEncontradoRegOcu_CAS").val().length==0)
                $("#txtNumSolRegOcu_CAS").focus();
            else
                $("#txtIdMedidorRegOcu_CAS").focus();
        }
    );
}
function eventotxtNumInsRegOcu_CAS(){
    ejecutarAccionEnterComponente("#txtNumInsRegOcu_CAS", function(){
        var numInscripcion = $("#txtNumInsRegOcu_CAS").val();
        if(isNumeric(numInscripcion)){
            obtenerInfoSuministroRegOcu_CAS(numInscripcion);
        }
    });
}
function obtenerInfoSuministroRegOcu_CAS(numInscripcion){
    obtenerInfoSuministro(numInscripcion, 
        function(){
            $("#txtNumInsRegOcu_CAS").attr("readonly",true);
            $("#txtNumInsRegOcu_CAS").unbind();
            $("#msjBuscaRegOcu_CAS").html("<span class='lbinfo2'> OBTENIENDO INFORMACI&Oacute;N...</span>");
            $("#txtNombreRegOcu_CAS").val("");
            $("#txtDirRegOcu_CAS").val("");
            $("#txtCodCatRegOcu_CAS").val("");
            $("#txtNumSolRegOcu_CAS").val("");
        },
        function(datare){
            ejecutarSuccessDefault(datare, function(msj,data){
                var datar = JSON.parse(data);
                $("#msjBuscaRegOcu_CAS").html(msj);
                $("#txtNombreRegOcu_CAS").val(datar.nombre);
                $("#txtDirRegOcu_CAS").val(datar.direccion);
                $("#txtCodCatRegOcu_CAS").val(datar.cod_cat);
                $("#txtNumSolRegOcu_CAS").val("");
                $("#btnReloadNumInsRegOcu_CAS").show(250);
                $(".cls_ClienteRegOcu_CAS").attr("readonly",true);
            }, function(msj){
                $("#txtNumInsRegOcu_CAS").attr("readonly",false);
                $("#msjBuscaRegOcu_CAS").html(msj);
                eventotxtNumInsRegOcu_CAS();
            }, function(msj){
                $("#txtNumInsRegOcu_CAS").attr("readonly",false);
                $("#msjBuscaRegOcu_CAS").html(msj);
                eventotxtNumInsRegOcu_CAS();
            },null,null,null,false);
        }, 
        function(jqXHR, textStatus, errorThrown){
            $("#msjBuscaRegOcu_CAS").html("<span class='lbFracaso'> "+textStatus+"</span>");
        }, 
        function(){
            if($("#txtNombreRegOcu_CAS").val().length==0)
                $("#txtNumInsRegOcu_CAS").focus();
            else
                $("#txtNumSolRegOcu_CAS").focus();
        }
    );
}
function eventotxtMedidorRegOcu_CAS(){
    ejecutarAccionEnterComponente("#txtIdMedidorRegOcu_CAS", function(){
        var numInscripcion = $("#txtNumInsRegOcu_CAS").val();
        if($.trim($("#txtIdMedidorRegOcu_CAS").val()).length==0){
            $("#msjBuscaMedidorRegOcu_CAS").html("");
            $("#btnGuardarRegOcu_CAS").focus();
            $("#btnGuardarRegOcu_CAS").button("option","disabled",false);
            return;
        }
        obtenerInfoMedidorRegOcu_CAS(numInscripcion);
    });
}
function obtenerInfoMedidorRegOcu_CAS(numInscripcion){
    var dataPost =  {
            id:$("#txtIdMedidorRegOcu_CAS").val().replace(/^\s*|\s*$/g,""),
            numInscr:numInscripcion
        };
    ajaxGeneral('buscarInfoMedidor_RegOcuCAS.htm',dataPost, 
        function(){
            $("#idMedidorEncontradoRegOcu_CAS").val("");
            $("#txtIdMedidorRegOcu_CAS").attr("readonly",true);
            $("#txtIdMedidorRegOcu_CAS").unbind();
            $("#msjBuscaMedidorRegOcu_CAS").html("<span class='lbinfo2'> OBTENIENDO INFORMACI&Oacute;N...</span>");
        },
        function(datare){
            ejecutarSuccessDefault(datare, function(msj,data){
                var mydata = JSON.parse(data);
                if(mydata.idMedidor.length>0){
                    $("#idMedidorEncontradoRegOcu_CAS").val(mydata.idMedidor.replace(/^\s*|\s*$/g,""));
                }
                $("#msjBuscaMedidorRegOcu_CAS").html(msj);
                $("#btnReloadBuscaMedidorRegOcu_CAS").show(250);
                $("#btnGuardarRegOcu_CAS").button("option","disabled",false);
            }, function(msj){
                $("#txtIdMedidorRegOcu_CAS").attr("readonly",false);
                $("#msjBuscaMedidorRegOcu_CAS").html(msj);
                eventotxtMedidorRegOcu_CAS();
                $("#btnGuardarRegOcu_CAS").button("option","disabled",true);
            }, function(msj){
                $("#txtIdMedidorRegOcu_CAS").attr("readonly",false);
                $("#msjBuscaMedidorRegOcu_CAS").html(msj);
                eventotxtMedidorRegOcu_CAS();
                $("#btnGuardarRegOcu_CAS").button("option","disabled",true);
            },null,null,null,false);
        }, 
        function(jqXHR, textStatus, errorThrown){
            $("#msjBuscaMedidorRegOcu_CAS").html("<span class='lbFracaso'> "+textStatus+"</span>");
        }, 
        function(){
            if($("#idMedidorEncontradoRegOcu_CAS").val().length==0)
                $("#txtIdMedidorRegOcu_CAS").focus();
            else
                $("#btnGuardarRegOcu_CAS").focus();
        }
    );
}
function crearVentanasRegOcu_CAS(){
    $("#dialog-ConfirmaCancelarRegOcu" ).dialog( "destroy" );
    crearDialogMensajeConfirmacion("#dialog-ConfirmaCancelarRegOcu", null,function(){
         cerrarPestania();
    },null,"&#191; DESEA SALIR DEL REGISTRO DE OCURRENCIAS ?");
    
    $("#dialog-ConfirmaGuardarRegOcu" ).dialog( "destroy" );
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarRegOcu", null,function(){
         registrarOcurrencia();
    },null,"&#191; DESEA GUARDAR ACCI&Oacute;N ?");
    
}
function after_ready_cas_registrarOcurrencia(fechaActual){
    crearVentanasRegOcu_CAS();
    eventotxtNumInsRegOcu_CAS();
    eventotxtMedidorRegOcu_CAS();
    eventotxtNumSolicitudOcu_CAS();
    $("#btnLimpiarResetRegOcu").hide();
    $("#btnReloadNumInsRegOcu_CAS").hide();
    $("#btnReloadBuscaMedidorRegOcu_CAS").hide();
    $("#btnReloadBuscaSolicitudRegOcu_CAS").hide();
    $("#txtIdTipoServiceRegOcu_CAS").focus();
    $("#txtFechaRegOcu_CAS").val(fechaActual);
    $("#idMedidorEncontradoRegOcu_CAS").val("");
    $("#numSolicitudEncontradoRegOcu_CAS").val("");
    $("#txtNumInsRegOcu_CAS").attr("readonly",true);
    $("#txtIdMedidorRegOcu_CAS").attr("readonly",true);
    $("#txtNumSolRegOcu_CAS").attr("readonly",true);
}