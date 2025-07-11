/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var objRSP_Cat;
var datosCompletarPredio;
var datosCompletarSuministro;

function inicia_registrarSuministroPredio(objetoRSP_Cat){    
    objRSP_Cat = objetoRSP_Cat;
    datosCompletarPredio = objetoRSP_Cat.datosCompletarPredio;
    datosCompletarSuministro = objetoRSP_Cat.datosCompletarSuministro;
    crearComponentesRSP_Cat();
    asignarEventosRSP_Cat();
    $(".blockRSP_Cat").attr("disabled",true);
    $(".blockRSP_Cat").button("option","disabled",true);
    $(".blockCliRSP_Cat").attr("disabled",true);
    $(".blockClienteRSP_Cat").attr("disabled",true);
    limitarCajaTexto("#txtRefDirRSP_Cat", 100); 
    if(datosCompletarPredio!=null){
        autocompletarDatosPredio();
    }
    else{
        asignarValorAC("#txtIdEstadoPredioRSP_Cat", "#txtDescEstadoPredioRSP_Cat", objRSP_Cat.estadoPredioRSP);
        asignarValorAC("#txtIdTipoConstRSP_Cat", "#txtDescTipoConstRSP_Cat", objRSP_Cat.tipoConstruccionRSP);                          
    }
    $("#txtSubLoteRSP_Cat").focus();
}

function crearComponentesRSP_Cat(){
    $("#btnVerificarRSP_Cat").button();
    $("#btnAceptarDireccionRSP_Cat").button();
    $("#btnSiguienteRSP_Cat").button();
    $("#btnCancelarRSP_Cat").button();
    $("#btnLimpiarRSP_Cat").button();
    $("#btnBuscarClienteRSP_Cat").button();   
    
    estilizaBoton("#btnSiguienteRSP_Cat", BTN.SIGUIENTE);
    estilizaBoton("#btnCancelarRSP_Cat", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnAceptarDireccionRSP_Cat", BTN.ACEPTAR);
    
    cargaDataAutoComp(objRSP_Cat.listaEstadoPredioSPredio, "#txtIdEstadoPredioRSP_Cat", "#txtDescEstadoPredioRSP_Cat","#txtIdTipoConstRSP_Cat", null,null, "3002" );    
    cargaDataAutoComp(objRSP_Cat.listaTipoConstruccionSPredio, "#txtIdTipoConstRSP_Cat", "#txtDescTipoConstRSP_Cat", "#txtPisoDirRSP_Cat",null, null, "3016");  
    cargaDataAutoComp(objRSP_Cat.listaTipoDocumento, "#txtIdTipoDocTPRSP_Cat", "#txtDescTipoDocTPRSP_Cat", "#txtDocTPRSP_Cat",
        function(id){
            setMaxLengthToTextNumDoc("#txtIdTipoDocTPRSP_Cat", "#txtDocTPRSP_Cat");    
        },1, "3007"); 
        
    crearDialogMensajeConfirmacion("#dialog-ConfirmaCancelarRSP_Cat", null,function(){
        cargaDinamicoComercial($("#txtHFlujoRSP_Cat").val(),"accionCancelarPredioSuministro","#registrarSuministroPadre",{
            numPredio:0
        });
    },null,"&#191; DESEA SALIR DEL REGISTRO DEL PREDIO ?");    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarRSP_Cat", null,function(){
        guardarPredioRSP_Cat();
    },null,"&#191; DESEA GUARDAR EL PREDIO ?");    
}

function asignarEventosRSP_Cat(){    
    saltoSiguiente("#txtSubLoteRSP_Cat","#btnVerificarRSP_Cat");     
    saltoSiguiente("#txtPisoDirRSP_Cat","#txtDepartamentoDirRSP_Cat",'num');
    saltoSiguiente("#txtDepartamentoDirRSP_Cat","#txtRefDirRSP_Cat"); 
    saltoSiguiente("#txtRefDirRSP_Cat","#btnAceptarDireccionRSP_Cat");
    saltoSiguiente("#txtNombresTPRSP_Cat","#txtApePatTPRSP_Cat");  
    saltoSiguiente("#txtApePatTPRSP_Cat","#txtApeMatTPRSP_Cat");
    saltoSiguiente("#txtApeMatTPRSP_Cat","#btnSiguienteRSP_Cat");  
    saltoSiguiente("#txtRazSocialTPRSP_Cat","#btnSiguienteRSP_Cat");
    saltoSiguiente("#txtDocTPRSP_Cat","#btnBuscarClienteRSP_Cat");
    $("#btnCancelarRSP_Cat").click(function(){
        $( "#dialog-ConfirmaCancelarRSP_Cat" ).dialog('open');
    });     
    //    $("#txtIdTipoDocTPRSP_Cat").keydown(function(event){
    //        $("#txtDocTPRSP_Cat").val("");
    //        $("#txtDescTipoDocTPRSP_Cat").val("");
    //        $(".blockCliRSP_Cat").attr("disabled",true);
    //        $(".blockCliRSP_Cat").val("");
    //        $("#txtDocTPRSP_Cat").attr("readonly",false);
    //        $("#btnBuscarClienteRSP_Cat").attr("value","BUSCAR");
    //    }); 
    $("#btnBuscarClienteRSP_Cat").click(function(){
        buscarClienteRSP_Cat();
    });  
    $("#btnAceptarDireccionRSP_Cat").click(function(){
        aceptarDireccionRSP_Cat();
    }); 
    $("#btnSiguienteRSP_Cat").click(function(){
        if(datosCompletarPredio!=null){            
            var sublote_actual = $("#txtSubLoteRSP_Cat").val();
            var sublote_antes = datosCompletarPredio.sublote;
            //            alert(sublote_actual+"-"+sublote_antes)
            if(sublote_actual != sublote_antes){
                existePredioPorCodigoCatastral(false);   
            }else{
                siguienteRSP_Cat();
            }
        }else{
            siguienteRSP_Cat();
        }   
    });      
    $("#btnVerificarRSP_Cat").click(function(){
        if(datosCompletarPredio!=null){
            var sublote = $("#txtSubLoteRSP_Cat").val();            
            if(datosCompletarPredio.sublote == sublote){
                $("#mensajeRSP_Cat").html("<span class='lbinfo'>PREDIO TIENE ESTE SUBLOTE</span>");
                $("#btnSiguienteRSP_Cat").attr("disabled", false);
            }else{
                verificarRSP_Cat();
            }
        }else{
            verificarRSP_Cat();
        }      
        
    });    
} 

function verificarRSP_Cat(){
    if($.trim($("#btnVerificarRSP_Cat").attr("value"))=="NUEVO"){
        $("#formRSP_Cat").get(0).reset();
        $("#mensajeRSP_Cat").html("<span class='lbinfo'>INGRESE EL SUBLOTE DEL PREDIO Y VERIFIQUE DISPONIBILIDAD</span>");
        $("#btnVerificarRSP_Cat").attr("value","VERIFICAR");
        $("#txtSubLoteRSP_Cat").button("option","disabled",false);
        inicioRSP_Cat();
        return;
    } 
    existePredioPorCodigoCatastral(true);
    
}

function existePredioPorCodigoCatastral(hacernuevo){
    var exito=false;
    var compCodCat = [{
        id:"#txtSubLoteRSP_Cat",
        descripcion:"SUBLOTE"
    }];               
    var mensaje = evaluarCamposVacios(compCodCat);
    if($.trim(mensaje).length!=0){
        $("#mensajeRSP_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+ "</span>");
    }else {
        var data= {
            provincia : objRSP_Cat.predioRSP.idProvincia,
            distrito :objRSP_Cat.predioRSP.idDistrito, 
            sector : objRSP_Cat.predioRSP.idSectorComercial,
            manzana : objRSP_Cat.predioRSP.idManzana,
            lote : objRSP_Cat.predioRSP.lote,
            sublote : $("#txtSubLoteRSP_Cat").val()
        };            
        ajaxGeneral("existePredioPorCodigoCatastral.htm", data, 
            function(){
                $("#btnVerificarRSP_Cat").button("option","disabled",true);
                $("#mensajeRSP_Cat").html("<span class='lbinfo'>VERIFICANDO...</span>");
            }, 
            function(datar){                
                ejecutarSuccessDefault(datar, 
                    function(mensaje,data){
                        $("#mensajeRSP_Cat").html(mensaje);
                        exito=true;
                        $(".blockRSP_Cat").attr("disabled",false);
                        $(".blockRSP_Cat").button("option","disabled",false);
                        $(".blockClienteRSP_Cat").attr("disabled",false);
                        $("#txtIdEstadoPredioRSP_Cat").focus();
                    }, function(mensaje){
                        $("#mensajeRSP_Cat").html(mensaje);
                        $("#btnSiguienteRSP_Cat").focus();                   
                    }, function(mensaje){
                        $("#mensajeRSP_Cat").html(mensaje);
                    })
            },
            function(a,b,errorThrow){
                $("#mensajeRSP_Cat").html(errorThrow);
            }, 
            function(){
                $("#btnVerificarRSP_Cat").button("option","disabled",false);
                if(exito){
                    if(hacernuevo){
                        $("#btnVerificarRSP_Cat").attr("value","   NUEVO   ");
                        $("#txtSubLoteRSP_Cat").attr("disabled",true);
                    }else{
                        $("#btnSiguienteRSP_Cat").button("option","disabled",false);
                        siguienteRSP_Cat();
                    }                    
                }
                $(".blockRSP_Cat").button("option","disabled",!exito);
                if(!exito){
                    $("#txtSubLoteRSP_Cat").focus();
                }
            }
            );
    }
}

function siguienteRSP_Cat(){
    var campos = [{
        id:"#txtIdEstadoPredioRSP_Cat",
        descripcion:"ESTADO_PREDIO"
    },{
        id:"#txtIdTipoConstRSP_Cat",
        descripcion:"TIPO_COSTRUCCION"
    }];               
    var mensaje0 = evaluarCamposVacios(campos);
    if($.trim(mensaje0).length!=0){
        $("#mensajeRSP_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES DATOS BASICOS: "+mensaje0+"</span>");
        return;
    }
    if($.trim($("#txtDepartamentoDirRSP_Cat").val()).length==0){
        $("#mensajeRSP_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES EN DIRECCION: DEPARTAMENTO, ACTUALICE Y ACEPTE LA DIRECCION DEL PREDIO</span>");
        $("#txtDepartamentoDirRSP_Cat").focus();
        return;
    }
    var dirAntes = $("#txtDireccionRSP_Cat").val();
    var rptaDir = getDireccionRSP_Cat();        
    if(dirAntes!=rptaDir.dir){
        $("#mensajeRSP_Cat").html("<span class='lbFracaso'>ACTUALICE Y ACEPTE LA DIRECCION DEL PREDIO</span>");
        $("#btnAceptarDireccionRSP_Cat").focus();
        return;
    }         
    var comp1 = [{
        id:"#txtIdTipoDocTPRSP_Cat",
        descripcion:"TIPO_DOCUMENTO"
    },{
        id:"#txtDocTPRSP_Cat",
        descripcion:"NUM_DOCUMENTO"
    }];               
    var mensaje1 = evaluarCamposVacios(comp1);
    if($.trim(mensaje1).length!=0){
        $("#mensajeRSP_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES EN TITULAR PREDIO: "+mensaje1+"</span>");
        $("#txtIdTipoDocTPRSP_Cat").focus();
        return;
    }
    var comp2= new Array();
    if($("#txtIdTipoDocTPRSP_Cat").val()==2){
        comp2.push({
            id:"#txtRazSocialTPRSP_Cat",
            descripcion:"RAZON_SOCIAL"
        });
    }
    else{
        comp2.push({
            id:"#txtNombresTPRSP_Cat",
            descripcion:"NOMBRES"
        },{
            id:"#txtApePatTPRSP_Cat",
            descripcion:"APELLIDO_PATERNO"
        },{
            id:"#txtApeMatTPRSP_Cat",
            descripcion:"APELLIDO_MATERNO"
        });
    }
    var mensaje2 = evaluarCamposVacios(comp2);
    if($.trim(mensaje2).length!=0){
        $("#mensajeRSP_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES EN TITULAR PREDIO: "+mensaje2+"</span>");
        $("#txtNombresTPRSP_Cat").focus();
        return;
    }
    $("#dialog-ConfirmaGuardarRSP_Cat" ).dialog('open');
}

function aceptarDireccionRSP_Cat(){
    $("#txtDireccionRSP_Cat").val("");
    $("#mensajeRSP_Cat").html("");
    var compCodCat = [{
        id:"#txtDepartamentoDirRSP_Cat",
        descripcion:"DEPARTAMENTO"
    }];               
    var mensaje = evaluarCamposVacios(compCodCat);
    if($.trim(mensaje).length!=0){  
        $("#mensajeRSP_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES DIRECCI&Oacute;N: "+mensaje+ "</span>");
        $("#txtDepartamentoDirRSP_Cat").focus();
    }else {            
        var rptaDir = getDireccionRSP_Cat();
        if(rptaDir.error!=null){
            $("#mensajeRSP_Cat").html("<span class='lbFracaso'>ERROR EN PREDIO: "+rptaDir.error+". RESUELVA Y ACEPTE DIRECCI&Oacute;N</span>");
        }else{
            if(rptaDir.dir!=null){
                $("#txtDireccionRSP_Cat").val(rptaDir.dir);
                $("#mensajeRSP_Cat").html("<span class='lbinfo2'>DIRECCI&Oacute;N ACEPTADA, BUSQUE O REGISTRE EL TITULAR DEL PREDIO</span>");
                $("#txtIdTipoDocTPRSP_Cat").focus();
            }
        }            
    }       
}

function buscarClienteRSP_Cat(){
    var tipoDoc="#txtIdTipoDocTPRSP_Cat";
    var doc="#txtDocTPRSP_Cat";
    var desc="";
    var mensajeDiv="#mensajeRSP_Cat";
    if($.trim($("#btnBuscarClienteRSP_Cat").attr("value"))=="NUEVO"){
        $(".blockCliRSP_Cat").attr("disabled",true);
        $(doc).attr("readonly",false);
        $(".blockCliRSP_Cat").val("");
        $("#btnBuscarClienteRSP_Cat").attr("value","BUSCAR");
        $(doc).focus();
        return;
    }    
        
    if($(tipoDoc).val().length==0){
        return;
    }
    var longitud = $(doc).attr("maxlength");
    if($(doc).val().length!=longitud){
        $(mensajeDiv).html("<span class='lbFracaso'>DOCUMENTO INV&Aacute;LIDO, DEBE TENER "+longitud+" N&Uacute;MEROS</span>");
        $(doc).focus();
        return;
    }
    if($(tipoDoc).val()==2){
        var RUCValido = validaRUC($.trim($(doc).val()));
        if(!RUCValido){
            $(doc).focus();
            $(mensajeDiv).html("<span class='lbFracaso'>RUC INV&Aacute;LIDO</span>");
            return;
        } 
    }        
    var exito=false;
    ajaxGeneral("buscarClientePK.htm", {
        idCliente:$(doc).val(), 
        tipoDocumento:$(tipoDoc).val()
    }, 
    function(){
        setMensaje(mensajeDiv,"BUSCANDO...",1);                    
        $(".blockCliRSP_Cat").attr("disabled",true);
        $(".blockClienteRSP_Cat").attr("disabled",true);
        $(".blockCliRSP_Cat").val("");
    }, 
    function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, data){
                exito=true;
                var datare = JSON.parse(data);
                $(mensajeDiv).html("<span class='lbinfo2'>CLIENTE ENCONTRADO, 'SIGUIENTE' PARA IR A REGISTRAR SUMINISTRO</span>");
                if($(tipoDoc).val()=='2'){
                    $("#txtRazSocialTPRSP_Cat").val(datare.nombreCliente);
                }else{
                    $("#txtNombresTPRSP_Cat").val(datare.nombreCliente);
                    $("#txtApePatTPRSP_Cat").val(datare.apellidoPaterno);
                    $("#txtApeMatTPRSP_Cat").val(datare.apellidoMaterno);
                }                    
            }, 
            function(mensaje){
                $(mensajeDiv).html(mensaje);
            }, 
            function(mensaje){
                $(mensajeDiv).html(mensaje);
            }
            );
    }, 
    function(a,b,errorThrow){
        $(mensajeDiv).html(errorThrow);
    }, 
    function(){
        $(".blockClienteRSP_Cat").attr("disabled",false);
        $(".blockCliRSP_Cat").attr("disabled",exito);
        $(doc).attr("readonly",true);
        $("#btnBuscarClienteRSP_Cat").attr("value"," NUEVO ");
        if(!exito){
            $(mensajeDiv).html("<span class='lbinfo2'>CLIENTE NO ENCONTRADO, INGRESE LOS DATOS DEL TITULAR DEL PREDIO</span>"); 
            var estado = $(tipoDoc).val()==2?true:false;            
            $("#txtRazSocialTPRSP_Cat").attr("disabled", !estado);
            $("#txtNombresTPRSP_Cat").attr("disabled", estado);
            $("#txtApePatTPRSP_Cat").attr("disabled", estado);
            $("#txtApeMatTPRSP_Cat").attr("disabled", estado);
            if(estado) $("#txtRazSocialTPRSP_Cat").focus(); else $("#txtNombresTPRSP_Cat").focus();
        }
        else{
            $("#btnSiguienteRSP_Cat").focus();
        }
    }
    );        
}

function guardarPredioRSP_Cat(){     
    var dataCampos={
        numInscripcionPadre:objRSP_Cat.numInscripcionPadreRSP,
        sublote:$("#txtSubLoteRSP_Cat").val(),
        estPredio:$("#txtIdEstadoPredioRSP_Cat").val(),
        tConst:$("#txtIdTipoConstRSP_Cat").val(),
        dir:$("#txtDireccionRSP_Cat").val(),
        nDep:$("#txtDepartamentoDirRSP_Cat").val(),
        piso:$("#txtPisoDirRSP_Cat").val(),
        ref:$("#txtRefDirRSP_Cat").val(),
        tDoc:$("#txtIdTipoDocTPRSP_Cat").val(),
        nDoc:$("#txtDocTPRSP_Cat").val(),
        nombres:$("#txtNombresTPRSP_Cat").val(),
        apePat:$("#txtApePatTPRSP_Cat").val(),
        apeMat:$("#txtApeMatTPRSP_Cat").val(),
        rSocial:$("#txtRazSocialTPRSP_Cat").val(),
        numContrato:  objRSP_Cat.numContrato ,
        numPredio: $("#idNumPredio").val()
    };
    var exito=false;
    ajaxGeneral("guardarPredioDesdeSuministroPadre.htm", dataCampos, 
        function(){
            $("#btnSiguienteRSP_Cat").button("option","disabled",true);
        }, 
        function(datar){                
            ejecutarSuccessDefault(datar, 
                function(mensaje, datare){                    
                    exito=true;
                    $("#mensajeRSP_Cat").html(mensaje+"<span class='lbinfo2'>, SERA REDIRIGIDO A REGISTRAR EL SUMINISTRO</span>");                   
                    var param={
                        dataCamposPredio: JSON.stringify(dataCampos),
                        dataCamposSuministro: JSON.stringify(datosCompletarSuministro),
                        numInscripcionPadre:objRSP_Cat.numInscripcionPadreRSP, 
                        numPredioPadre:objRSP_Cat.predioRSP.numPredio, 
                        numPredio:datare , 
                        tipoSuministro:  objRSP_Cat.tipoSuministro,
                        numContrato:  objRSP_Cat.numContrato                       
                    };
                    setTimeout(function(){
                        cargaDinamicoComercial($("#txtHFlujoRSP_Cat").val(),"accionRegistrarSuministroSec","#registrarSuministroPadre", param);
                    },T_NORMAL);
                }, 
                function(mensaje){
                    $("#mensajeRSP_Cat").html(mensaje);
                }, 
                function(mensaje){
                    $("#mensajeRSP_Cat").html(mensaje);                    
                }
                )
        },
        function(a,b,errorThrow){
            $("#mensajeRSP_Cat").html(errorThrow);
        }, 
        function(){
            $("#btnSiguienteRSP_Cat").button("option","disabled",exito);
        }
        );        
}

function getDireccionRSP_Cat(){
    var tzona= $("#txtTipoZonaDirRSP_Cat").val();
    var zona= $("#txtDescZonaDirRSP_Cat").val();
    var tvia= $("#txtTipoViaDirRSP_Cat").val();
    var via= $("#txtDescViaDirRSP_Cat").val();
    var mzn= $("#txtMznDirRSP_Cat").val();
    var lote= $("#txtLoteDirRSP_Cat").val();
    var numero= $("#txtNumeroDirRSP_Cat").val();
    var departamento =$("#txtDepartamentoDirRSP_Cat").val();
    var rptaDir = evaluaDireccion(tzona, zona, tvia, via, mzn, lote, numero, departamento);
    return rptaDir;
}     

function autocompletarDatosPredio(){
    $("#idNumPredio").val(datosCompletarPredio.numPredio);
    $("#txtSubLoteRSP_Cat").val(datosCompletarPredio.sublote);
    $("#txtDepartamentoDirRSP_Cat").val(datosCompletarPredio.nDep);
    $("#txtDireccionRSP_Cat").val(datosCompletarPredio.dir);
    asignarValorAC("#txtIdEstadoPredioRSP_Cat", "#txtDescEstadoPredioRSP_Cat", datosCompletarPredio.estPredio);
    asignarValorAC("#txtIdTipoConstRSP_Cat", "#txtDescTipoConstRSP_Cat", datosCompletarPredio.tConst);
    asignarValorAC("#txtIdTipoDocTPRSP_Cat", "#txtDescTipoDocTPRSP_Cat", datosCompletarPredio.tDoc);
    $("#txtDocTPRSP_Cat").val(datosCompletarPredio.nDoc); 
    if(datosCompletarPredio.tDoc=='2'){
        $("#txtRazSocialTPRSP_Cat").val(datosCompletarPredio.rSocial);
        $("#txtRazSocialTPRSP_Cat").attr("disabled", false);
    }else{
        $("#txtNombresTPRSP_Cat").val(datosCompletarPredio.nombres);
        $("#txtApePatTPRSP_Cat").val(datosCompletarPredio.apePat);
        $("#txtApeMatTPRSP_Cat").val(datosCompletarPredio.apeMat);
        $("#txtNombresTPRSP_Cat").attr("disabled", false);
        $("#txtApePatTPRSP_Cat").attr("disabled", false);
        $("#txtApeMatTPRSP_Cat").attr("disabled", false);
    }         
    $(".blockRSP_Cat").attr("disabled",false);
    $(".blockRSP_Cat").button("option","disabled",false);
    $(".blockClienteRSP_Cat").attr("disabled",false);
}

