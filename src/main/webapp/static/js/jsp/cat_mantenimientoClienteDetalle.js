function inicializar_cat_mantenimientoClienteDetalle(){
    $("#btnRegresarMCD_Cat").button();
    estilizaBoton("#btnRegresarMCD_Cat", BTN.ATRAS_REGRESAR);
    $("#btnGuardarMCD_Cat").button();
    estilizaBoton("#btnGuardarMCD_Cat", BTN.GUARDAR);
    $("#btnDarBajaMCD_Cat").button();
    estilizaBoton("#btnDarBajaMCD_Cat", BTN.ELIMINAR);
    $("#btnAceptarDirMCD_Cat").button();
    estilizaBoton("#btnAceptarDirMCD_Cat", BTN.ACEPTAR);
    $("#btnVerificarClienteMCD_Cat").button();
    estilizaBoton("#btnVerificarClienteMCD_Cat", BTN.BUSCAR);
    $("#btnNuevoClienteMCD_Cat").button();
    estilizaBoton("#btnNuevoClienteMCD_Cat", BTN.NUEVO);
    saltoSiguiente("#txtDocMCD_Cat","#txtNombresMCD_Cat");
    saltoSiguiente("#txtNombresMCD_Cat","#txtApePatMCD_Cat");
    saltoSiguiente("#txtApePatMCD_Cat","#txtApeMatMCD_Cat");
    saltoSiguiente("#txtApeMatMCD_Cat","#txtTelFijoMCD_Cat");
    saltoSiguiente("#txtTelFijoMCD_Cat","#txtTelCellMCD_Cat");
    saltoSiguiente("#txtTelCellMCD_Cat","#txtMailMCD_Cat");
    saltoSiguiente("#txtMailMCD_Cat","#chkRecbirEnCorreoMCD_Cat");
    saltoSiguiente("#chkRecbirEnCorreoMCD_Cat","#chkDescuentoPlanillaMCD_Cat");
    saltoSiguiente("#chkDescuentoPlanillaMCD_Cat","#txtIdProvinciaMCD_Cat");
    saltoSiguiente("#txtRazSocialMCD_Cat","#txtTelFijoMCD_Cat");
//    saltoSiguiente("#txtMznMCD_Cat","#txtLoteMCD_Cat");
    saltoSiguiente("#txtLoteMCD_Cat","#txtNumeroMCD_Cat"); 
    saltoSiguiente("#txtNumeroMCD_Cat","#txtRefDirMCD_Cat");    
    saltoSiguiente("#txtDocMCD_Cat", "#btnVerificarClienteMCD_Cat");
            
    saltoSiguiente("#txtIdDistritoMCD_Cat", "#txtNumZonaMCD_Cat");
    saltoSiguiente("#txtNumZonaMCD_Cat","#txtNumViaMCD_Cat");
    saltoSiguiente("#txtNumViaMCD_Cat","#txtMznMCD_Cat");
    saltoSiguiente("#txtNumeroMCD_Cat","#txtDepartamentoMCD_Cat");
    saltoSiguiente("#txtDepartamentoMCD_Cat","#txtRefDirMCD_Cat");
    saltoSiguiente("#txtRefDirMCD_Cat","#btnAceptarDirMCD_Cat");
    
    $("#btnRegresarMCD_Cat").click(function(){
        cargaDinamicoComercial($("#idFlujoMC_Cat").val(),"accionMantenimientoCliente","#div_mantenimientoClienteDetalleCat",null);
    });
    
    $("#btnGuardarMCD_Cat").click(function(){
        verificarDatosClienteMCD_Cat();
    });
    
    $("#btnAceptarDirMCD_Cat").click(function(){
        aceptarDireccionClienteMCD_Cat();
    });
    $("#btnVerificarClienteMCD_Cat").click(function(){
        buscarClienteMCD_Cat();
    });
    
    $("#btnNuevoClienteMCD_Cat").click(function(){
        $("#mensajeMCD_Cat").html("");
        $(".rstClienteMCD_Cat").each(function(){
            $(this).val("");
            $(this).attr("disabled",true);
        });
        $("#btnAceptarDirMCD_Cat").button("option","disabled",true);
        $("#txtIdTipoDocMCD_Cat").attr("disabled",false); 
        $("#txtDocMCD_Cat").attr("disabled",false);
        $("#txtDocMCD_Cat").focus();
        $("#btnVerificarClienteMCD_Cat").show();
        $("#btnNuevoClienteMCD_Cat").hide();
    });
    
    depCompDir("#txtDirMCD_Cat", [".rstClienteMCD_Cat"]);

}
function buscarClienteMCD_Cat(){
    if($("#txtIdTipoDocMCD_Cat").val().length==0){
        return;
    }
    var longitud = $("#txtDocMCD_Cat").attr("maxlength");
    if($("#txtDocMCD_Cat").val().length!=longitud){
        $("#mensajeMCD_Cat").html("<span class='lbFracaso'>DOCUMENTO INV&Aacute;LIDO, DEBE TENER "+longitud+" N&Uacute;MEROS</span>");
        $("#txtDocMCD_Cat").focus();
        return;
    }
    if($("#txtIdTipoDocMCD_Cat").val()==2){
        var RUCValido = validaRUC($.trim($("#txtDocMCD_Cat").val()));
        if(!RUCValido){
            $("#txtDocMCD_Cat").focus();
            $("#mensajeMCD_Cat").html("<span class='lbFracaso'>RUC INV&Aacute;LIDO</span>");
            return;
        } 
    }       
    funcion_buscar_cliente( $("#txtDocMCD_Cat").val(),$("#txtIdTipoDocMCD_Cat").val(),
        function(){
            $("#mensajeMCD_Cat").html("<span class='lbinfo'>VERIFICANDO ... </span>");
            $("#btnVerificarClienteMCD_Cat").button("option","disabled",true);
        },
        function(datar){
            ejecutarSuccessDefault(datar,
                function(mensaje, datar){
                    setMensaje("#mensajeMCD_Cat", "EL CLIENTE YA SE ENCUENTRA REGISTRADO. INGRESE OTRO NUM. DE DOCUMENTO",3);
                    //$("#mensajeMCD_Cat").html("<span class='lbFracaso'>EL CLIENTE YA SE ENCUENTRA REGISTRADO. INGRESE OTRO NUM. DE DOCUMENTO</span>");
                    $("#btnGuardarMCD_Cat").button("option","disabled",true);
                    $("#txtDocMCD_Cat").focus();                    
                },  function(){
                    setMensaje("#mensajeMCD_Cat", "COMPLETE DATOS PARA REGISTRAR CLIENTE",2);
                    //$("#mensajeMCD_Cat").html("<span class='lbinfo2'>COMPLETE DATOS PARA REGISTRAR CLIENTE</span>");
                    $("#btnGuardarMCD_Cat").button("option","disabled",false);
                    $("#btnVerificarClienteMCD_Cat").hide();
                    $("#btnNuevoClienteMCD_Cat").show();
                    $("#btnAceptarDirMCD_Cat").button("option","disabled",false);
                    $("#txtIdTipoDocMCD_Cat").attr("disabled",true);
                    $("#txtDocMCD_Cat").attr("disabled",true);
                    $(".rstClienteMCD_Cat").each(function(){
                        $(this).val("");
                        $(this).attr("disabled",false);
                    });
                    if($("#txtIdTipoDocMCD_Cat").val()=='2'){
                        $("#txtRazSocialMCD_Cat").focus();
                    }else{
                        $("#txtNombresMCD_Cat").focus();
                    }                    
                }, function(mensaje){
                    setMensaje("#mensajeMCD_Cat", mensaje,3);
                }, null , true);
        }, function(){
            
        }, function(){
            $("#btnVerificarClienteMCD_Cat").button("option","disabled",false);            
        });
}

function aceptarDireccionClienteMCD_Cat(){
    var comp = [
    {
        id:"#txtIdProvinciaMCD_Cat",
        descripcion:"PROVINCIA"
    },

    {
        id:"#txtIdDistritoMCD_Cat",
        descripcion:"DISTRITO"
    },

    {
        id:"#txtNumZonaMCD_Cat",
        descripcion:"ZONA"
    },

    {
        id:"#txtNumViaMCD_Cat",
        descripcion:"V&Iacute;A"
    }
    ];
    var mensaje = evaluarCamposVacios(comp);
    if($.trim(mensaje).length!=0){  
        setMensaje("#mensajeMCD_Cat", "CAMPOS FALTANTES EN PREDIO: "+mensaje, 3);
        $("#txtDirMCD_Cat").val("");
    }
    else
    {
        var rptaDir = retonarEvaluarDireccionMCD_Cat();
        if(rptaDir.error!=null){
            setMensaje("#mensajeMCD_Cat", rptaDir.error, 3);            
            $("#txtDirMCD_Cat").val("");
            $("#btnAceptarDirMCD_Cat").focus();
        }else{
            if(rptaDir.dir!=null){
                $("#mensajeMCD_Cat").html("");
                $("#txtDirMCD_Cat").val(rptaDir.dir);
            }
        }
    }        
}

function retonarEvaluarDireccionMCD_Cat(){
    var tzona= $("#txtTipoZonaMCD_Cat").val();
    var zona= $("#txtDescZonaMCD_Cat").val();
    var tvia= $("#txtTipoViaMCD_Cat").val();
    var via= $("#txtDescViaMCD_Cat").val();
    var mzn= $("#txtMznMCD_Cat").val();
    var lote= $("#txtLoteMCD_Cat").val();
    var numero= $("#txtNumeroMCD_Cat").val();
    var dep =$("#txtDepartamentoMCD_Cat").val();
    var rptaDir = evaluaDireccion(tzona, zona, tvia, via, mzn, lote, numero,dep);
    return rptaDir;
}

function verificarDatosClienteMCD_Cat(){
    var compClienteMCD_Cat = [
    {
        id:"#txtIdTipoDocMCD_Cat" , 
        descripcion : "TIPO_DOC"
    },

    {
        id:"#txtDescTipoDocMCD_Cat" , 
        descripcion : "DESC_TIPO_DOC"
    },

    {
        id:"#txtDocMCD_Cat" , 
        descripcion : "NUM_DOC"
    }
    ];
    if($("#txtIdTipoDocMCD_Cat").val() == 2){
        compClienteMCD_Cat= compClienteMCD_Cat.concat(
        {
            id:"#txtRazSocialMCD_Cat" , 
            descripcion : "RAZ&Oacute;N.SOCIAL"
        });
    }else
    {
        compClienteMCD_Cat= compClienteMCD_Cat.concat(
        {
            id:"#txtNombresMCD_Cat" , 
            descripcion : "NOMBRES"
        }, {
            id:"#txtApePatMCD_Cat" , 
            descripcion : "AP.PATERNO"
        },{
            id:"#txtApeMatMCD_Cat" , 
            descripcion : "AP.MATERNO"
        });
    }
    
    
    compClienteMCD_Cat= compClienteMCD_Cat.concat(
    {
        id:"#txtIdProvinciaMCD_Cat",
        descripcion:"PROVINCIA"
    },

    {
        id:"#txtIdDistritoMCD_Cat",
        descripcion:"DISTRITO"
    },

    {
        id:"#txtNumZonaMCD_Cat",
        descripcion:"ZONA"
    },

    {
        id:"#txtNumViaMCD_Cat",
        descripcion:"V&Iacute;A"
    }
    );    

    var mensaje = evaluarCamposVacios(compClienteMCD_Cat);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeMCD_Cat", "CAMPOS FALTANTES: "+mensaje, 3)
    }        
    else
    {
        var rptaDir = retonarEvaluarDireccionMCD_Cat();
        if(rptaDir.error!=null){
            $("#txtDirMCD_Cat").val("");
            $("#mensajeMCD_Cat").html("<span class='lbFracaso'>"+rptaDir.error+". RESUELVA Y ACEPTE DIRECCI&Oacute;N</span>");     
            gotoHead();
        }else{
            if(rptaDir.dir!=null){
                if($("#txtDirMCD_Cat").val()!=rptaDir.dir){
                    $("#mensajeMCD_Cat").html("<span class='lbFracaso'>ERROR : DIRECCI&Oacute;N MODIFICADA. RESUELVA Y ACEPTE DIRECCI&Oacute;N</span>");     
                    gotoHead();
                }else{
                    var mlSoli = $("#txtDocMCD_Cat").attr("maxlength");
                    if(mlSoli !=$("#txtDocMCD_Cat").val().length ){
                        $("#mensajeMCD_Cat").html( "<span class='lbFracaso'>ERROR : DOCUMENTO DEBE TENER: "+mlSoli+" D&Iacute;GITOS</span>");
                    }else
                        $("#dialog-ConfirmaGuardarClienteMCD_Cat").dialog("open");
                }
            }
        }            
    }
}

function obtenerDataPostMCD_Cat(){
    var dataPost={};
    dataPost.idCliente =$("#txtDocMCD_Cat").val();
    dataPost.tipoDoc =$("#txtIdTipoDocMCD_Cat").val();
    dataPost.nombres = $("#txtNombresMCD_Cat").val();
    dataPost.apPaterno= $("#txtApePatMCD_Cat").val();
    dataPost.apMaterno= $("#txtApeMatMCD_Cat").val();
    dataPost.telefono= $("#txtTelFijoMCD_Cat").val();
    dataPost.celular= $("#txtTelCellMCD_Cat").val();
    dataPost.email= $("#txtMailMCD_Cat").val();
    dataPost.idProvincia= $("#txtIdProvinciaMCD_Cat").val();
    dataPost.idDistrito= $("#txtIdDistritoMCD_Cat").val();
    dataPost.numZona= $("#txtNumZonaMCD_Cat").val();
    dataPost.numVia= $("#txtNumViaMCD_Cat").val();
    dataPost.manzana= $("#txtMznMCD_Cat").val();
    dataPost.lote= $("#txtLoteMCD_Cat").val();
    dataPost.numMunicipal= $("#txtNumeroMCD_Cat").val();
    dataPost.direccion= $("#txtDirMCD_Cat").val();
    dataPost.isNuevo= $("#hddIsNuevoMCD_Cat").val();
    dataPost.referencia= $("#txtRefDirMCD_Cat").val();
    dataPost.flagDesctPlani=valch("#chkDescuentoPlanillaMCD_Cat");
    dataPost.nroDepartamento= $("#txtDepartamentoMCD_Cat").val();
    dataPost.flagReciMail=valch("#chkRecbirEnCorreoMCD_Cat");
    dataPost.observacion= $("#txtObservacionMCD_Cat").val();
    return dataPost;
}

function guardarClienteMCD_Cat(){
    if($("#txtIdTipoDocMCD_Cat").val()=="2"){
        $("#txtNombresMCD_Cat").val($("#txtRazSocialMCD_Cat").val());
    }
    var dataPost=obtenerDataPostMCD_Cat();
    var exito=false;
    ajaxGeneral('guardarCliente.htm',dataPost ,
        function(){
            setMensaje("#mensajeMCD_Cat", "Guardando ...", 1);
            adcoui("#btnGuardarMCD_Cat", false);
            adcoui("#btnVerificarClienteMCD_Cat", false);       
            adcoui("#btnAceptarDirMCD_Cat", false);    
            adcoui("#btnRegresarMCD_Cat", false);            
        },
        function(datar){                
            ejecutarSuccessDefault(datar,
                function(mensaje , datar){
                    exito=true;
                    setMensaje("#mensajeMCD_Cat", mensaje,0);
                    $(".rstClienteMCD_Cat").each(function(){
                        $(this).attr("disabled",true);
                    });
                    setTimeout(function(){
                        cargaDinamicoComercial($("#idFlujoMC_Cat").val(),"accionMantenimientoCliente","#div_mantenimientoClienteDetalleCat",null);
                    }, T_NORMAL);
                },
                function(mensaje){
                    setMensaje("#mensajeMCD_Cat", mensaje,0);
                },
                function(mensaje){
                    setMensaje("#mensajeMCD_Cat", mensaje,0);
                });
        },
        function(a,b,errorThrow){
            $("#mensajeMCD_Cat").html(errorThrow);
        },
        function(){
            adcoui("#btnGuardarMCD_Cat", !exito);
            adcoui("#btnVerificarClienteMCD_Cat", !exito);       
            adcoui("#btnAceptarDirMCD_Cat", !exito);    
            adcoui("#btnRegresarMCD_Cat", !exito);      
        }
        );
}   
function cargaDatosClienteMCD_Cat(idClienteConsul,tipoDocConsul){
    var idCliente  = idClienteConsul;
    var tipoDoc = tipoDocConsul;    
    if(idCliente != '')
    {
        var dataPost = {
            idCliente :idCliente, 
            tipoDocumento : tipoDoc
        };
        ajaxGeneral('buscarClientePK.htm',dataPost ,
            function(){
                setMensaje("#mensajeMCD_Cat","BUSCANDO...",1);    
                bloqueaContenedor("#div_mantenimientoClienteDetalleCat");
            },
            function(datar){
                ejecutarSuccessDefault(datar,
                    function(mensaje , datar){
                        $("#mensajeMCD_Cat").html(mensaje);
                        var objCliente = JSON.parse(datar);
                        $(".rstClienteMCD_Cat").each(function(){
                            $(this).attr("disabled",false);
                        });
                        asignarValorAC("#txtIdTipoDocMCD_Cat", "#txtDescTipoDocMCD_Cat",objCliente.tbClientePK.idTipoDocumentoT, function(tipoDoc){
                            verificarTipoDocCliente(tipoDoc,"#txtDocMCD_Cat","#trClienteNaturalMCD_Cat","#trClienteRUCMCD_Cat");
                        });
                        $("#txtDocMCD_Cat").val(objCliente.tbClientePK.idCliente);
                        if(tipoDoc=="2"){
                            $("#txtRazSocialMCD_Cat").val(objCliente.nombreCliente);
                        }else{
                            $("#txtNombresMCD_Cat").val(objCliente.nombreCliente);
                            $("#txtApePatMCD_Cat").val(objCliente.apellidoPaterno);
                            $("#txtApeMatMCD_Cat").val(objCliente.apellidoMaterno);
                        }
                        $("#txtTelFijoMCD_Cat").val(objCliente.telefonoCliente);
                        $("#txtTelCellMCD_Cat").val(objCliente.celularCliente);
                        $("#txtMailMCD_Cat").val(objCliente.emailCliente);
                        $("#chkRecbirEnCorreoMCD_Cat").attr("checked",objCliente.recibirEnCorreo);
                        $("#chkDescuentoPlanillaMCD_Cat").attr("checked",objCliente.flagDescuentoPlanilla);
                        $("#txtObservacionMCD_Cat").val(objCliente.observacion);
                        if(objCliente.to_ClienteDireccion != null ){
                            var idProvincia = objCliente.to_ClienteDireccion.idProvincia;
                            var idDistrito = objCliente.to_ClienteDireccion.idDistrito;
                            asignarValorAC("#txtIdProvinciaMCD_Cat", "#txtDescProvinciaMCD_Cat", idProvincia, function(){
                                obtenerDistritos(idProvincia, '0',"#txtIdDistritoMCD_Cat", "#txtDescDistritoMCD_Cat", "#txtNumZonaMCD_Cat"
                                    , null, false, true);
                                obtenerZonas(idProvincia, idDistrito,"#txtNumZonaMCD_Cat", "#txtTipoZonaMCD_Cat", "#txtDescZonaMCD_Cat", "#txtNumViaMCD_Cat" );
                                obtenerVias(idProvincia, idDistrito,"#txtNumViaMCD_Cat", "#txtTipoViaMCD_Cat",  "#txtDescViaMCD_Cat", "#txtMznMCD_Cat");
                                $("#txtDescProvinciaMCD_Cat").val(objCliente.to_ClienteDireccion.descProvincia);
                                $("#txtIdDistritoMCD_Cat").val(objCliente.to_ClienteDireccion.idDistrito);
                                $("#txtDescDistritoMCD_Cat").val(objCliente.to_ClienteDireccion.descDistrito);
                                $("#txtNumZonaMCD_Cat").val(objCliente.to_ClienteDireccion.numZona);
                                $("#txtTipoZonaMCD_Cat").val(objCliente.to_ClienteDireccion.tipoZona);
                                $("#txtDescZonaMCD_Cat").val(objCliente.to_ClienteDireccion.descZona);
                                //$("#txtDepartamentoMCD_Cat").val(objCliente.to_ClienteDireccion.departamento!=0?objCliente.to_ClienteDireccion.departamento:"");
                                $("#txtDepartamentoMCD_Cat").val(objCliente.to_ClienteDireccion.departamento);
                                $("#txtNumViaMCD_Cat").val(objCliente.to_ClienteDireccion.numVia);
                                $("#txtTipoViaMCD_Cat").val(objCliente.to_ClienteDireccion.tipoVia);
                                $("#txtDescViaMCD_Cat").val(objCliente.to_ClienteDireccion.descVia);
                                $("#txtMznMCD_Cat").val(objCliente.to_ClienteDireccion.manzana);
                                //$("#txtLoteMCD_Cat").val(objCliente.to_ClienteDireccion.lote!=0?objCliente.to_ClienteDireccion.lote:"");
                                $("#txtLoteMCD_Cat").val(objCliente.to_ClienteDireccion.lote);
                                //$("#txtNumeroMCD_Cat").val(objCliente.to_ClienteDireccion.numero!=0?objCliente.to_ClienteDireccion.numero:"");
                                $("#txtNumeroMCD_Cat").val(objCliente.to_ClienteDireccion.numero);
                                $("#txtRefDirMCD_Cat").val(objCliente.to_ClienteDireccion.referencia);
                                $("#txtDirMCD_Cat").val(objCliente.to_ClienteDireccion.direccionCompleta);
                            });
                        }
                    },
                    function(mensaje){
                        $("#mensajeMCD_Cat").html(mensaje);
                    },
                    function(mensaje){
                        $("#mensajeMCD_Cat").html(mensaje);
                    }
                    );
            },
            function(){ },
            function(){
                desbloqueaContenedor("#div_mantenimientoClienteDetalleCat");
            }
            );
    }
}
function after_ready_cat_mantenimientoClienteDetalle(listaTipoDocumentoCliente,listaProvincias,usuarioDistrito,idClienteConsul,tipoDocConsul, listaManzanaMunicipal){
    cargaDataAutoComp(listaTipoDocumentoCliente, "#txtIdTipoDocMCD_Cat", "#txtDescTipoDocMCD_Cat", "#txtDocMCD_Cat", function(idTipo){
        verificarTipoDocCliente(idTipo,"#txtDocMCD_Cat","#trClienteNaturalMCD_Cat","#trClienteRUCMCD_Cat");
    }, null, '3007');
    cargaDataAutoComp(listaProvincias, "#txtIdProvinciaMCD_Cat", "#txtDescProvinciaMCD_Cat", "#txtIdDistritoMCD_Cat",
        function(id_provincia){
            obtenerDistritos(id_provincia,usuarioDistrito,"#txtIdDistritoMCD_Cat", "#txtDescDistritoMCD_Cat", "#txtNumZonaMCD_Cat"
                , function(id_distrito){
                    obtenerZonas(id_provincia, id_distrito,"#txtNumZonaMCD_Cat", "#txtTipoZonaMCD_Cat", "#txtDescZonaMCD_Cat", "#txtNumViaMCD_Cat" );
                    obtenerVias(id_provincia, id_distrito,"#txtNumViaMCD_Cat", "#txtTipoViaMCD_Cat",  "#txtDescViaMCD_Cat", "#txtMznMCD_Cat");
                });     
        });
    cargaDataListAuto(listaManzanaMunicipal,"#datalistManzanasMuniMCD_Cat","#txtMznMCD_Cat","#txtLoteMCD_Cat","8054");
    $("#formMCD_Cat").validate({
        rules: {
            txtMailMCD_Cat: {
                required: true,
                email: true
            }
        }, 
        messages: {
            txtMailMCD_Cat: "<span class='lbFracaso>'Email invalido</span>"
        }
    });
    $("#btnVerificarClienteMCD_Cat").hide();
    $("#btnNuevoClienteMCD_Cat").hide();
    $(".rstClienteMCD_Cat").each(function(){
        $(this).attr("disabled",true);
    });   
    if(eval($("#hddIsNuevoMCD_Cat").val())!= true)
    {
        cargaDatosClienteMCD_Cat(idClienteConsul,tipoDocConsul);
    }
    else
    {
        $("#tituloMCD_CAT").html("NUEVO CLIENTE");
        $("#btnVerificarClienteMCD_Cat").show();
        $("#txtIdTipoDocMCD_Cat").attr("disabled",false);
        $("#txtDocMCD_Cat").attr("disabled",false);
        $("#btnAceptarDirMCD_Cat").button("option","disabled",true);
        asignarValorAC("#txtIdTipoDocMCD_Cat", "#txtDescTipoDocMCD_Cat",1, function(tipoDoc){
            verificarTipoDocCliente(tipoDoc,"#txtDocMCD_Cat","#trClienteNaturalMCD_Cat","#trClienteRUCMCD_Cat");
        });
        $("#txtDocMCD_Cat").focus();
        $("#btnGuardarMCD_Cat").button("option","disabled",true);
    }
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarClienteMCD_Cat", null,
        function(){
            guardarClienteMCD_Cat();
        },null,"&#191;EST&Aacute; SEGURO QUE DESEA GUARDAR EL CLIENTE?");

}
