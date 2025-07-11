/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var esNuevoMRD_Rec;
function inicializar_rec_mantenimientoRecaudadoresDetalle(listas, esNuevo){
    esNuevoMRD_Rec = esNuevo;
    crearComponentesMRD_Rec(listas);
    asignarEventosMRD_Rec();
    iniciarMRD_Rec();    
    if(esNuevoMRD_Rec){
        $("#chkHabilitadoMRD_Rec").attr("disabled", true);        
    }else{
        var checkCars = valch("#chkCarsMRD_Rec");
        adco("#txtIdCarsMRD_Rec", checkCars);
        radco("#txtIdCarsMRD_Rec", !checkCars);
        adco("#chkAdministradorCarsMDR_Rec", checkCars);
        if (!checkCars) {
            saltoSiguiente("#chkCarsMRD_Rec", "#txtIdGrupoRecaudadorMRD_Rec");
        }
    }
}

function crearComponentesMRD_Rec(listas){
    $("#btnGuardarMRD_Rec").button();
    $("#btnRegresarMRD_Rec").button();
    $("#btnCancelarMRD_Rec").button();
    $("#btnBuscarUsuarioMRD_Rec").button();    
    
    estilizaBoton("#btnBuscarUsuarioMRD_Rec", BTN.BUSCAR);
    estilizaBoton("#btnGuardarMRD_Rec", BTN.GUARDAR);
    estilizaBoton("#btnRegresarMRD_Rec", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnCancelarMRD_Rec", BTN.CANCELAR);    
    
    listas.oficinasRecaudacion.sort(sortById);
    
    cargaDataAutoComp(listas.oficinasRecaudacion, "#txtIdOficinaMRD_Rec", "#txtDescOficinaMRD_Rec", "#chkHabilitadoMRD_Rec", function(idCorrOficina){
        obtenerCarsPorOficina(idCorrOficina, "#txtIdCarsMRD_Rec", "#txtDescCarsMRD_Rec", "#chkAdministradorCarsMDR_Rec", null, null, null, null, null, function(){
            $("#chkCarsMRD_Rec").focus();
        });        
    },1,null,function(){
        getListaOficinasRecaudacionHabilitadas("#txtIdOficinaMRD_Rec", "#txtDescOficinaMRD_Rec", "#chkHabilitadoMRD_Rec", false, function (idCorrOficina) {
            obtenerCarsPorOficina(idCorrOficina, "#txtIdCarsMRD_Rec", "#txtDescCarsMRD_Rec", "#chkAdministradorCarsMDR_Rec", null, null, null, null, null, function () {
                $("#chkCarsMRD_Rec").focus();
            });
        });
    }); 
    
    cargaDataAutoComp(listas.gruposRecaudador, "#txtIdGrupoRecaudadorMRD_Rec", "#txtDescGrupoRecaudadorMRD_Rec", "#btnGuardarMRD_Rec", null, null, '9050');
    cargaDataAutoComp(listas.listaTipoRecaudadorElectronico, "#txtIdTipoRecaudadorElectronicoMRD_Rec", "#txtDescTipoRecaudadorElectronicoMRD_Rec", "#btnGuardarMRD_Rec", null, null, '9055');
    
    crearDialogMensajeConfirmacion("#dialog-registrarRecaudadorMRD_Rec", null,function(){
        registrarRecaudadorMRD_Rec();
        $("#dialog-registrarRecaudadorMRD_Rec").dialog("close");
    },null, "&#191; SEGURO QUE DESEA GUARDAR EL RECAUDADOR?");
}

function registrarRecaudadorMRD_Rec(){
    var dataToSend = getDataPostMRD_Rec();
    var url = (esNuevoMRD_Rec==true? "registrarRecaudador.htm":"actualizarRecaudador.htm");
    ajaxGeneral(url, dataToSend, function(){
        adcoui("#btnGuardarMRD_Rec", false);
        setMensaje("#mensajeMRD_Rec", "REGISTRANDO...", 1);
    },  function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){                
            setMensaje("#mensajeMRD_Rec", mensaje, 2);
            setTimeout(function(){
                $("#btnRegresarMRD_Rec").click();
            }, T_NORMAL);
        }, function(mensaje){
            setMensaje("#mensajeMRD_Rec", mensaje, 1);
            adcoui("#btnGuardarMRD_Rec", true);
        }, function(mensaje){
            setMensaje("#mensajeMRD_Rec", mensaje, 1);
            adcoui("#btnGuardarMRD_Rec", true);
        });
    },  function(a,b, mensaje){
        setMensaje("#mensajeMRD_Rec", mensaje, 1);
        adcoui("#btnGuardarMRD_Rec", true);
    },  function(){        
        });
}

function asignarEventosMRD_Rec(){
    saltoSiguiente("#txtDniMRD_Rec", "#btnBuscarUsuarioMRD_Rec");
    saltoSiguiente("#txtIdOficinaMRD_Rec", "#chkHabilitadoMRD_Rec");
    saltoSiguiente("#chkHabilitadoMRD_Rec", "#chkCarsMRD_Rec");
    saltoSiguiente("#chkCarsMRD_Rec", "#txtIdCarsMRD_Rec");
    saltoSiguiente("#txtIdCarsMRD_Rec", "#chkAdministradorCarsMDR_Rec");
    saltoSiguiente("#chkAdministradorCarsMDR_Rec", "#txtIdGrupoRecaudadorMRD_Rec");
    saltoSiguiente("#txtIdGrupoRecaudadorMRD_Rec", "#btnGuardarMRD_Rec");
    
    $("#btnGuardarMRD_Rec").click(function (){
        verificarDatosMRD_Rec();
    });
        
    $("#txtDniMRD_Rec").blur(function(){
        var numeric = isNumeric($("#txtDniMRD_Rec").val());
        if(numeric !== true){
            $("#txtDniMRD_Rec").val("");  
        }
    });
        
    $("#btnRegresarMRD_Rec").click(function (){
        cargaDinamicoComercial($("#idFlujoMRD_Rec").val(),"regresar", $("#divPadreMRD_Rec"), { });
    });
    $("#btnCancelarMRD_Rec").click(function (){
        cerrarPestania();
    });
    
    $("#btnBuscarUsuarioMRD_Rec").click(function (){
        buscarUsuarioMRD_Red();
    });
    
    $("#chkCarsMRD_Rec").click(function(){
        habilitarComponentesCarsMRD_Rec($(this).is(":checked"));
    });
    
}

function buscarUsuarioMRD_Red(){    
    var readonly = $("#txtDniMRD_Rec").attr('readonly');    
    if(readonly){
        $("#txtNombresMRD_Rec").html("");
        $("#txtDniMRD_Rec").val("");
        $("#txtDniMRD_Rec").attr('readonly', false);
        $("#txtDniMRD_Rec").focus();
    }else{
        var dni = $("#txtDniMRD_Rec").val();
        if(dni.length !=8){
            setMensaje("#mensajeMRD_Rec", "EL DNI DEBE TENER 8 DIGITOS", 3);
            $("#txtDniMRD_Rec").focus();
            return;
        }
        buscarUsuarioSistema(dni, "#btnBuscarUsuarioMRD_Rec","#mensajeMRD_Rec", false, function(dataUsuario){
            dataUsuario = JSON.parse(dataUsuario);
            $("#txtNombresMRD_Rec").html(dataUsuario.apellidos+", "+dataUsuario.nombre);
            $("#txtDniMRD_Rec").val(dataUsuario.idUsuario);
            $("#txtDniMRD_Rec").attr('readonly', true);
            $("#txtIdOficinaMRD_Rec").focus();
        }, function(){
            $("#txtDniMRD_Rec").focus();
        });
    }
}

function getDataPostMRD_Rec(){
    var data = {
        dni:esNuevoMRD_Rec===true? $("#txtDniMRD_Rec").val():$("#txtDniMRD_Rec").html(),
        nombres:$("#txtNombresMRD_Rec").html(),
        idOficina:$("#txtIdOficinaMRD_Rec").val(),    
        habilitado:valch("#chkHabilitadoMRD_Rec"),
        cars:valch("#chkCarsMRD_Rec"),
        idCorrCars: $("#txtIdCarsMRD_Rec").val(),
        administradorCars: valch("#chkAdministradorCarsMDR_Rec"),
        idGrupoRecaudador: ($("#txtIdGrupoRecaudadorMRD_Rec").val() === "" ? 0 : $("#txtIdGrupoRecaudadorMRD_Rec").val())
    };
    return data;    
}

function verificarDatosMRD_Rec(){
    var campos = [];
    if(esNuevoMRD_Rec === true){
        campos.push({
            id:"#txtDniMRD_Rec",
            descripcion:"DNI"
        });
    }
    campos.push({
        id: "#txtIdOficinaMRD_Rec",
        descripcion: "OFICINA_RECAUDACI\xD3N"
    });
    if(valch("#chkCarsMRD_Rec")){
        campos.push({
           id:"#txtIdCarsMRD_Rec",
           descripcion:"CARS"
        });
    }
    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeMRD_Rec", "CAMPOS FALTANTES: "+salida, 3);
//        if(esNuevoMRD_Rec=== true){
//            $("#txtDniMRD_Rec").focus();
//        }else{
//            $("#txtIdOficinaMRD_Rec").focus();
//        }
        return;
    }
    if(esNuevoMRD_Rec=== true){
        var dniLength = $("#txtDniMRD_Rec").val().length;
        if(dniLength!= 8){
            setMensaje("#mensajeMRD_Rec", "EL CAMPO DNI DEBE CONTENER 8 DIGITOS", 3);
            $("#txtDniMRD_Rec").focus();
            return;
        }
        var nombreLength = $("#txtNombresMRD_Rec").html().length;
        if(nombreLength== 0){
            setMensaje("#mensajeMRD_Rec", "DEBE BUSCAR UN USUARIO DEL SISTEMA COMERCIAL", 3);
            $("#txtDniMRD_Rec").focus();
            return;
        }        
    }   
    setMensaje("#mensajeMRD_Rec", "", 1);
    $("#dialog-registrarRecaudadorMRD_Rec").dialog("open");
}
    
function iniciarMRD_Rec(){
    var oficina = $("#txtIdOficinaMRD_Rec").val();            
    asignarValorAC("#txtIdOficinaMRD_Rec", "#txtDescOficinaMRD_Rec", oficina, function(oficina){
        var idCorrCars = $("#txtIdCarsMRD_Rec").val();
        obtenerCarsPorOficina(oficina, "#txtIdCarsMRD_Rec", "#txtDescCarsMRD_Rec", "#chkAdministradorCarsMDR_Rec", null, null, null, null, null, function(){
            asignarValorAC("#txtIdCarsMRD_Rec", "#txtDescCarsMRD_Rec", idCorrCars);            
            $("#txtIdOficinaMRD_Rec").focus();
        });                
    });
    var idGrupoRecaudador = $("#txtIdGrupoRecaudadorMRD_Rec").val();
    asignarValorAC("#txtIdGrupoRecaudadorMRD_Rec", "#txtDescGrupoRecaudadorMRD_Rec", idGrupoRecaudador);
    evaluarCHKHabilitadoMRD_Rec();    
    if(esNuevoMRD_Rec===true){
        $("#txtDniMRD_Rec").focus();
    }else{        
        evaluarCHKCarsMRD_Rec();
        if(valch("#chkCarsMRD_Rec"))evaluarCHKAdministradorCarsMRD_Rec();
        evaluarCHKRecaudadorElectronicoMRD_Rec();
        $("#txtIdOficinaMRD_Rec").focus();
    }
    var idTipoRecaudadorElectronico = $("#txtIdTipoRecaudadorElectronicoMRD_Rec").val();
    asignarValorAC("#txtIdTipoRecaudadorElectronicoMRD_Rec", "#txtDescTipoRecaudadorElectronicoMRD_Rec", idTipoRecaudadorElectronico);
    if(valch("#chkRecaudadorElectronicoMRD_Rec")){
        $(".classIdTipoRecaudadorElectronicoMRD_Rec").show();
    }else{
        $(".classIdTipoRecaudadorElectronicoMRD_Rec").hide();
    }
}

function evaluarCHKHabilitadoMRD_Rec(){    
    var ischk = valch("#chkHabilitadoMRD_Rec");
    var mensaje = "NO";
    if(ischk === true){
        mensaje = "SI";
    }
    $("#idHabilitadoMRD_Rec").html(mensaje);
}

function evaluarCHKAdministradorCarsMRD_Rec(){   
    $("#lblAdministradorCarsMRD_Rec").html(valch("#chkAdministradorCarsMDR_Rec")?"SI":"NO");
}

function evaluarCHKRecaudadorElectronicoMRD_Rec(){   
    $("#lblRecaudadorElectronicoMRD_Rec").html(valch("#chkRecaudadorElectronicoMRD_Rec")?"SI":"NO");
}

function evaluarCHKCarsMRD_Rec(){    
    var ischk = valch("#chkCarsMRD_Rec");
    var mensaje = "NO";
    if(ischk === true){
        mensaje = "SI";
    }
    $("#idCarsMRD_Rec").html(mensaje);
}

function habilitarComponentesCarsMRD_Rec(modo){
    adco("#txtIdCarsMRD_Rec", modo);
    radco("#txtIdCarsMRD_Rec", !modo);
    adco("#chkAdministradorCarsMDR_Rec", modo);
    $("#lblMensajeCarsMRD_Rec").html(modo?'INDIQUE A QUE CARS PERTENECE':'');
    $("#lblAdministradorCarsMRD_Rec").html('');
    $("#txtIdCarsMRD_Rec").focus();
    if(!modo){
        asignarValorAC("#txtIdCarsMRD_Rec", "#txtDescCarsMRD_Rec", '');
        mdch("#chkAdministradorCarsMDR_Rec", false);
    }
}