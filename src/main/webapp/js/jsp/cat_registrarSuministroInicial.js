/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var UNIFAMILIAR = 1;
var MULTIFAMILIAR_P = 2;
var MULTIFAMILIAR_AC = 3;
var MULTIFAMILIAR_S = 4;

function inicia_cat_registrarSuministroInicial(){  
    crearComponentesRSI_Cat();
    asignarEventosRSI_Cat();
    $("#btnSiguienteRSI_Cat").button("option","disabled",true);               
    $("#divSuministroRSI_Cat").hide();     
    $("#divSPRSI_Cat").hide();
    $("#txtNumContratoBuscarRSI_Cat").focus();             
    
    /*buscaEscogeContrato({
        input:"#txtNumContratoBuscarRSI_Cat",
        btn:"#btnBuscarContratoRSI_Cat"
    });*/
    
}

function crearComponentesRSI_Cat(){
    $("#btnSiguienteRSI_Cat").button();
    $("#btnBuscarContratoRSI_Cat").button();    
    saltoSiguiente("#txtNumContratoBuscarRSI_Cat","#btnBuscarContratoRSI_Cat",'num');    
    estilizaBoton("#btnBuscarContratoRSI_Cat", BTN.BUSCAR);    
    estilizaBoton("#btnSiguienteRSI_Cat", BTN.SIGUIENTE);
}

function asignarEventosRSI_Cat(){
    saltoSiguiente("#txtNumInsPadreSRSI_Cat", "#btnSiguienteRSI_Cat", 'num');
    
    $("#btnBuscarContratoRSI_Cat").click(function (){
        if($("#txtNumContratoBuscarRSI_Cat").val().length>0){
            $("#txtNumInsPadreSRSI_Cat").attr("disabled", false);            
            buscarContratoRSI_Cat();            
        }else{
            $("#txtNumContratoBuscarRSI_Cat").focus();
        }
    });        

    $("#btnSiguienteRSI_Cat").click(function(){
        evaluarSiguienteRSI_Cat();
    });
    
    $("#rdoUFRSI_Cat").change(function() {
        $("#divSPRSI_Cat").hide(200, function(){
            $("#divContratoRSI_Cat").fadeIn(200, function(){
                setMensaje("#mensajeRSI_Cat", "INGRESE N&Uacute;MERO DE CONTRATO", 1);
                $("#txtNumContratoBuscarRSI_Cat").focus();
            });                      
        });           
    });
    $("#rdoMFPRSI_Cat").change(function() {
        $("#divSPRSI_Cat").hide(200, function(){
            $("#divContratoRSI_Cat").fadeIn(200, function(){
                setMensaje("#mensajeRSI_Cat", "INGRESE N&Uacute;MERO DE CONTRATO", 1);
                $("#txtNumContratoBuscarRSI_Cat").focus();
            });                      
        });           
    });
    $("#rdoMFSRSI_Cat").change(function() { 
        $("#divContratoRSI_Cat").fadeIn(200); 
        $("#divSPRSI_Cat").fadeIn(200,function(){
            setMensaje("#mensajeRSI_Cat", "INGRESE N&Uacute;MERO DE CONTRATO", 1);                        
            var contrato = $("#txtNumContratoRSI_Cat").val();
            if($.trim(contrato).length==0){
                $("#txtNumInsPadreSRSI_Cat").attr("disabled", true);
                $("#txtNumContratoBuscarRSI_Cat").focus();
            }else{
                $("#txtNumInsPadreSRSI_Cat").attr("disabled", false);
                $("#txtNumInsPadreSRSI_Cat").focus();
            }            
        });        
    });   
    $("#rdoMFACRSI_Cat").change(function() {
        $("#divContratoRSI_Cat").hide(200, function(){
            $("#divSPRSI_Cat").fadeIn(200, function(){
                setMensaje("#mensajeRSI_Cat", "INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N", 1);
                $("#txtNumInsPadreSRSI_Cat").focus();
            });                      
        });              
    });
}

function buscarContratoRSI_Cat(){
    var numContr =$.trim($("#txtNumContratoBuscarRSI_Cat").val());
    var dataPost ={
        numContrato:numContr,
        tipoSuministro:obtenerTipoSuministroSelRSI_Cat()
    };
    var exito = false;
    ajaxGeneral("buscarContratoRegSuministro.htm", dataPost,
        function(){
            $("#btnBuscarContratoRSI_Cat").blur();
            $(".rstRSI_Cat").val("");
            $("#btnBuscarContratoRSI_Cat").button("option","disabled",true);
            setMensaje("#mensajeRSI_Cat", "BUSCANDO ...", 1);                 
            $("#btnSiguienteRSI_Cat").button("option","disabled",true);            
        }, 
        function(datare){
            ejecutarSuccessDefault(datare, 
                function(mensaje,datare){
                    $("#mensajeRSI_Cat").html(mensaje);
                    var datar = JSON.parse(datare);
                    exito = true;
                    $("#txtNumContratoRSI_Cat").val(numContr);
                    $("#txtNumFactibilidadRSI_Cat").val(datar.numFactibilidad);
                    $("#txtNumSolicitudRSI_Cat").val(datar.numSolicitud);
                    $("#txtNombreClienteRSI_Cat").val(datar.nombreCliente);
                    $("#txtDireccionPredioRSI_Cat").val(decodificaHtml(datar.direccionPredio));
                    $("#txtTipoServicioRSI_Cat").val(datar.descTipoServicio);
                    $("#txtTipoServicioContratoRSI_Cat").val(datar.descTipoServFact);
                    $("#btnSiguienteRSI_Cat").button("option","disabled",false);                    
                    $("#btnSiguienteRSI_Cat").focus();
                }, 
                function(mensaje){
                    setMensaje("#mensajeRSI_Cat", mensaje, 0);                     
                    $("#txtNumContratoBuscarRSI_Cat").focus();
                },
                function(mensaje){
                    setMensaje("#mensajeRSI_Cat", mensaje, 0); 
                    $("#txtNumContratoBuscarRSI_Cat").focus();
                });            
        },
        function(a,b,errorThrow){
            setMensaje("#mensajeRSI_Cat", errorThrow, 0); 
            $("#txtNumContratoBuscarRSI_Cat").focus();
        },
        function(){
            $("#btnBuscarContratoRSI_Cat").button("option","disabled",false);            
            if(exito){                
                if($("#rdoMFSRSI_Cat").is(":checked")){
                    $("#txtNumInsPadreSRSI_Cat").attr("disabled", false);
                    $("#txtNumInsPadreSRSI_Cat").focus();
                }
            }
        },
        null,"#registrarSuministroPadre" );    
}

function obtenerTipoSuministroSelRSI_Cat(){
    var tipoSuministro =  0;
    if($("#rdoUFRSI_Cat").is(':checked')){
        tipoSuministro = UNIFAMILIAR;
    }else if($("#rdoMFPRSI_Cat").is(':checked')){
        tipoSuministro = MULTIFAMILIAR_P;
    }else if($("#rdoMFSRSI_Cat").is(':checked')){
        tipoSuministro = MULTIFAMILIAR_S;
    }else if($("#rdoMFACRSI_Cat").is(':checked')){
        tipoSuministro = MULTIFAMILIAR_AC;
    }
    return tipoSuministro;
}

function evaluarSiguienteRSI_Cat(){    
    var tipoSuministro = obtenerTipoSuministroSelRSI_Cat();
    var numContrato = $("#txtNumContratoRSI_Cat").val();                 
    
    if(tipoSuministro == MULTIFAMILIAR_P || tipoSuministro == UNIFAMILIAR){
        siguienteRSI_Cat(tipoSuministro, numContrato, null,null);
    }else{
        if($("#txtNumInsPadreSRSI_Cat").val().length==0){
            setMensaje("#mensajeRSI_Cat", "DEBE LLENAR EL CAMPO DEL SUMINISTRO PADRE",3);
            $("#txtNumInsPadreSRSI_Cat").focus();
        }else{
            verificaMFPadre(tipoSuministro, numContrato);
        }
    }        
}

function siguienteRSI_Cat(tipoSuministro, numContrato, numInscripcionPadre, dataPredio){
    cargaDinamicoComercial($("#idFlujoRSI_Cat").val(), "accionRegistrarSuministro", "#registrarSuministroPadre",{
        tipoSuministro : tipoSuministro, 
        numContrato : numContrato,
        numInscripcionPadre:numInscripcionPadre,
//        datosCamposPredio: dataPredio!=null?JSON.stringify(dataPredio):null,
        numPredio: dataPredio!=null?dataPredio.idPredio:null
//        numPredio: dataPredio.numPredio
    });  
}
    
function verificaMFPadre(tipoSuministro, numContrato){    
    var numInscripcion= $("#txtNumInsPadreSRSI_Cat").val();
    var data = {
        numInscripcion : numInscripcion, 
        tipoSuministro : tipoSuministro, 
        numContrato : numContrato
    };
    var exito=false;
    ajaxGeneral("verificarSuministroPadre.htm", data, 
        function(){            
            setMensaje("#mensajeRSI_Cat", "BUSCANDO MULTIFAMILIAR PRINCIPAL...", 1);
            adcoui("#btnSiguienteRSI_Cat", false);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(mensaje,datare){
                    exito=true; 
                    setMensaje("#mensajeRSI_Cat", mensaje, 0); 
                    setTimeout(function(){                        
                        //                        var dataPredio = datare!=""?completarDataPredio_RSI(JSON.parse(datare)):null;
                        siguienteRSI_Cat(tipoSuministro, numContrato, numInscripcion,JSON.parse(datare));
                    }, T_NORMAL);                    
                }, 
                function(mensaje){
                    setMensaje("#mensajeRSI_Cat", mensaje, 0); 
                    $("#txtNumInsPadreSRSI_Cat").focus();
                }, 
                function(mensaje){
                    setMensaje("#mensajeRSI_Cat", mensaje, 0); 
                    $("#txtNumInsPadreSRSI_Cat").focus();
                }
                );                
        }, 
        function(a,b,errorThrow){
            setMensaje("#mensajeRSI_Cat", errorThrow, 0); 
            $("#txtNumInsPadreSRSI_Cat").focus();
        }, 
        function(){
            adcoui("#btnSiguienteRSI_Cat", !exito);
        }
        );                
}
function completarDataPredio_RSI(data){
    var dataCampos={
        numInscripcionPadre:$("#txtNumInsPadreSRSI_Cat").val(),
        sublote:data.idSubLote,
        estPredio:data.estadoPredio,
        tConst:data.idTipoConstruccion,
        dir:data.direccion,
        nDep:data.to_PredioDireccion.numDepartamento,
        piso:data.to_PredioDireccion.piso,
        ref:data.referencia,
        tDoc:data.idTipoDocTitular,
        nDoc:data.numDocTitular,
        nombres:data.idTipoDocTitular!='2'?data.nombreTitular:'',
        apePat:data.apPaternoTitular,
        apeMat:data.apMaternoTitular,
        rSocial:data.idTipoDocTitular=='2'?data.nombreTitular:'',
        numContrato:  $("#txtNumContratoBuscarRSI_Cat").val(),
        numPredio: data.idPredio
    };    
    return dataCampos;    
}