var reiniciaBusquedaAPC;
var generalListaProvincias  ;
var generalUsuarioProvincia;
var generalUsuarioDistrito ;
var generalObjPeriodo;

function inicializar_med_Asignar_Parametros_Critica_APC(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo){
    generalListaProvincias = listaProvinciasGenCarg;
    generalUsuarioProvincia = usuarioProvincia ;
    generalUsuarioDistrito =  usuarioDistrito;
    reiniciaBusquedaAPC=false;    
    generalObjPeriodo = objPeriodo;
    crearComponentesAPC_Med();    
    asignarEventosAPC_Med();
    iniciarAPC_Med();
}

function iniciarAPC_Med(){
    bloquearControles_APC(true);
    adcoui("#btnGuardarParametrosAPC_Med", false);
    saltoSiguiente("#txt_id_Porc_ArrAbaj_D1APC_Med","#txt_id_Porc_ArrAbaj_D2APC_Med");
    saltoSiguiente("#txt_id_Porc_ArrAbaj_D2APC_Med","#txt_id_Porc_ArrAbaj_CAPC_Med");
    saltoSiguiente("#txt_id_Porc_ArrAbaj_CAPC_Med","#txt_id_Porc_ArrAbaj_IAPC_Med");
    saltoSiguiente("#txt_id_Porc_ArrAbaj_IAPC_Med","#txt_id_Porc_ArrAbaj_EAPC_Med");
    saltoSiguiente("#txt_id_Porc_ArrAbaj_EAPC_Med","#txt_id_Porc_ArrAbaj_SAPC_Med");
    saltoSiguiente("#txt_id_Porc_ArrAbaj_SAPC_Med","#btnGuardarParametrosAPC_Med");
}

function crearComponentesAPC_Med(){
    $("#btnBuscarAPC_Med").button();
    estilizaBoton("#btnBuscarAPC_Med",BTN.BUSCAR);
    $("#btnGuardarParametrosAPC_Med").button();
    crearDialogMensajeConfirmacion("#dialog-guardarParametrosAPC_Med",null,function(){
        guardarAPC_Med();
    }, null, "SE GUARDAR&Aacute;N LOS PARAMETROS DEL CICLO DE MEDICI&Oacute;N");
    carga_Prov_Dist_Sec_Busca_APC();
    estilizaBoton("#btnGuardarParametrosAPC_Med",BTN.GUARDAR);
}

function decideBuscarAPC_Med(){
    if(!reiniciaBusquedaAPC){
        buscarAPC_Med();  
        $("#btnBuscarAPC_Med").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>NUEVA BUSQUEDA</span>");
    }else{
        bloquearCajasBusqueda_APC(false);
        carga_Prov_Dist_Sec_Busca_APC();
        $("#btnGuardarParametrosAPC_Med").button("option","disabled",true);
        $("#mensajeAPC_Med").html("<span class='lbinfo2'>INGRESE LOS CAMPOS PARA LA BUSQUEDA</span>");
        reiniciaBusquedaAPC=false;
        $("#btnBuscarAPC_Med").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>BUSCAR PARAMETROS</span>");
    }
}

function evaluarDatosBuscarAPC_Med(){
    var comp_APC = [
    {
        id:"#txtMesAPC_Med" , 
        descripcion : "MES"
    },
    {
        id:"#txtAnioAPC_Med" , 
        descripcion : "A&Ntilde;O"
    },{
        id:"#txtIdProvinciaAPC_Med" , 
        descripcion : "ID_PROVINCIA"
    },
    {
        id:"#txtIdDistritoAPC_Med" , 
        descripcion : "ID_DISTRITO"
    },
    {
        id:"#txtIdCicloAPC_Med" , 
        descripcion : "ID_CICLO"
    }
    ];
    var mensaje = evaluarCamposVacios(comp_APC);
    if($.trim(mensaje).length!=0){
        $("#mensajeAPC_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }
    else{
        decideBuscarAPC_Med();        
    }  
}

function evaluarDatosGuardarAPC_Med(){
    var comp_APC = [
    {
        id:"#txt_id_Porc_ArrAbaj_D1APC_Med" ,
        descripcion : "PORC_DOMESTICA_1"
    },
    {
        id:"#txt_id_Porc_ArrAbaj_D2APC_Med" ,
        descripcion : "PORC_DOMESTICA_2"
    },
    {
        id:"#txt_id_Porc_ArrAbaj_CAPC_Med" ,
        descripcion : "PORC_COMERCIAL"
    },
    {
        id:"#txt_id_Porc_ArrAbaj_IAPC_Med" ,
        descripcion : "PORC_INSDUSTRIAL"
    },
    {
        id:"#txt_id_Porc_ArrAbaj_SAPC_Med" ,
        descripcion : "PORC_SOCIAL"
    },
    {
        id:"#txt_id_Porc_ArrAbaj_EAPC_Med" ,
        descripcion : "PORC_ESTATAL"
    }
    ];
    var mensaje = evaluarCamposVacios(comp_APC);
    if($.trim(mensaje).length!=0){
        $("#mensajeAPC_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }
    else{
        $("#dialog-guardarParametrosAPC_Med").dialog("open");
    }
}

function asignarEventosAPC_Med(){
    saltoSiguiente("#txtIdDistritoAPC_Med", "#txtIdCicloAPC_Med");
    saltoSiguiente("#txtIdCicloAPC_Med", "#btnBuscarAPC_Med");
    $("#btnBuscarAPC_Med").click(function(){
        evaluarDatosBuscarAPC_Med();
    });   
    
    $("#btnGuardarParametrosAPC_Med").click(function(){
        evaluarDatosGuardarAPC_Med();
    });    
}


function carga_Prov_Dist_Sec_Busca_APC() {    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : generalListaProvincias,
        usuarioProvincia : generalUsuarioProvincia,
        usuarioDistrito: generalUsuarioDistrito,
        idCompProvincia : "#txtIdProvinciaAPC_Med",
        descCompProvincia : "#txtDescProvinciaAPC_Med",
        idCompDistrito : "#txtIdDistritoAPC_Med",
        descCompDistrito : "#txtDescDistritoAPC_Med",         
        idCompSiguiente: "#txtIdCicloAPC_Med",
        funcionDistrito : funcionDistritoAutoCompMed_APC
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    var idSiguientePeriodo = generalUsuarioProvincia==0?"#txtIdProvinciaAPC_Med":generalUsuarioDistrito==0?"#txtIdDistritoAPC_Med":"#txtIdCicloAPC_Med";
    crearPeriodo("#txtMesAPC_Med", "#txtHPeriodoAPC_Med", "#txtAnioAPC_Med", "#txtHPeriodoAPC_Med", generalObjPeriodo, idSiguientePeriodo);
}

function funcionDistritoAutoCompMed_APC(idProvincia){
    return function(idDistrito){        
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloAPC_Med", "#txtDescCicloAPC_Med", "#btnBuscarAPC_Med");
    };
}

function bloquearControles_APC(boo){
    $("#txt_id_Porc_ArrAbaj_D1APC_Med").attr("disabled",boo);
    $("#txt_id_Porc_ArrAbaj_D2APC_Med").attr("disabled",boo);
    $("#txt_id_Porc_ArrAbaj_CAPC_Med").attr("disabled",boo);
    $("#txt_id_Porc_ArrAbaj_IAPC_Med").attr("disabled",boo);
    $("#txt_id_Porc_ArrAbaj_EAPC_Med").attr("disabled",boo);
    $("#txt_id_Porc_ArrAbaj_SAPC_Med").attr("disabled",boo);
    
}

function bloquearCajasBusqueda_APC(boo){
    $("#txtMesAPC_Med").attr("disabled",boo);
    $("#txtAnioAPC_Med").attr("disabled",boo);
    $("#txtIdProvinciaAPC_Med").attr("disabled",boo);
    $("#txtIdDistritoAPC_Med").attr("disabled",boo);
    $("#txtIdCicloAPC_Med").attr("disabled",boo);
    if(boo==false){
        $("#txtIdProvinciaAPC_Med").val('');
        $("#txtDescProvinciaAPC_Med").val('');
        $("#txtIdDistritoAPC_Med").val('');
        $("#txtDescDistritoAPC_Med").val('');
        $("#txtIdCicloAPC_Med").val('');
        $("#txtDescCicloAPC_Med").val('');
        $("#txtIdProvinciaAPC_Med").focus();
        
        $("#txt_id_Porc_ArrAbaj_D1APC_Med").val('');
        $("#txt_id_Porc_ArrAbaj_D2APC_Med").val('');
        $("#txt_id_Porc_ArrAbaj_CAPC_Med").val('');
        $("#txt_id_Porc_ArrAbaj_IAPC_Med").val('');
        $("#txt_id_Porc_ArrAbaj_EAPC_Med").val('');
        $("#txt_id_Porc_ArrAbaj_SAPC_Med").val('');
    }
}

function buscarAPC_Med(){
    var data={
        idProvincia:$("#txtIdProvinciaAPC_Med").val(),
        idDistrito:$("#txtIdDistritoAPC_Med").val(),
        idCiclo:$("#txtIdCicloAPC_Med").val(),
        anio:$("#txtAnioAPC_Med").val(),
        mes:$("#txtMesAPC_Med").val()
    }
    ajaxGeneral("buscarParametros_CicloMedicion.htm", data, function(){
        adcoui("#btnGuardarParametrosAPC_Med", false);
        adcoui("#btnBuscarAPC_Med", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msj,datat){
                $("#mensajeAPC_Med").html(msj);
                var obj=JSON.parse(datat);
                $("#txt_id_Porc_ArrAbaj_D1APC_Med").val(obj.d1);
                $("#txt_id_Porc_ArrAbaj_D2APC_Med").val(obj.d2);
                $("#txt_id_Porc_ArrAbaj_CAPC_Med").val(obj.comercial);
                $("#txt_id_Porc_ArrAbaj_IAPC_Med").val(obj.industrial);
                $("#txt_id_Porc_ArrAbaj_EAPC_Med").val(obj.estatal);
                $("#txt_id_Porc_ArrAbaj_SAPC_Med").val(obj.social);                
                reiniciaBusquedaAPC=true;
                bloquearCajasBusqueda_APC(true);
                if(eval(obj.is_cerrado)){
                    bloquearControles_APC(true);
                }else{
                    bloquearControles_APC(false);
                    adcoui("#btnGuardarParametrosAPC_Med", true);
                    $("#txt_id_Porc_ArrAbaj_D1APC_Med").focus();
                }                
            },function(msj){
                $("#btnBuscarAPC_Med").button("option","disabled",false);
                $("#mensajeAPC_Med").html(msj);
            }, function(msj){
                $("#mensajeAPC_Med").html(msj);
            });
        
    }, function(){},function(){        
        adcoui("#btnBuscarAPC_Med", true);
    },true);
}

function guardarAPC_Med(){
    var data={ 
        idProvincia:$("#txtIdProvinciaAPC_Med").val(),
        idDistrito:$("#txtIdDistritoAPC_Med").val(),
        idCiclo:$("#txtIdCicloAPC_Med").val(),
        anio:$("#txtAnioAPC_Med").val(),
        mes:$("#txtMesAPC_Med").val(),
        domestica1:$("#txt_id_Porc_ArrAbaj_D1APC_Med").val(),
        domestica2:$("#txt_id_Porc_ArrAbaj_D2APC_Med").val(),
        social:$("#txt_id_Porc_ArrAbaj_SAPC_Med").val(),
        estatal:$("#txt_id_Porc_ArrAbaj_EAPC_Med").val(),
        comercial:$("#txt_id_Porc_ArrAbaj_CAPC_Med").val(),
        industrial:$("#txt_id_Porc_ArrAbaj_IAPC_Med").val()
    }
    ajaxGeneral("guardarParametros_CicloMedicion.htm", data, 
        function(){
            $("#btnGuardarParametrosAPC_Med").button("option","disabled",true);
            $("#btnBuscarAPC_Med").button("option","disabled",true);
        }, function(datat){
            ejecutarSuccessDefault(datat, function(msj,dat){
                $("#mensajeAPC_Med").html(msj);
                $("#btnGuardarParametrosAPC_Med").button("option","disabled",true);
                $("#btnBuscarAPC_Med").button("option","disabled",false);
            },function(msj){
                $("#mensajeAPC_Med").html(msj);
            }, function(msj){
                $("#mensajeAPC_Med").html(msj);
            })
        },function(){}, function(){}, false)
}