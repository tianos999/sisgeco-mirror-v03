/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var esNuevoMSD_Rec;
var admAdmMSD_Rec;
function inicializar_rec_mantenimientoSupervisoresDetalle(listas, esNuevo, admAdm){
    esNuevoMSD_Rec = esNuevo;
    admAdmMSD_Rec= admAdm;
    crearComponentesMSD_Rec(listas);
    asignarEventosMSD_Rec();
    iniciarMSD_Rec();    
}

function crearComponentesMSD_Rec(listas){
    $("#btnGuardarMSD_Rec").button();
    $("#btnRegresarMSD_Rec").button();
    $("#btnCancelarMSD_Rec").button();
    $("#btnBuscarUsuarioMSD_Rec").button();   
    
    estilizaBoton("#btnBuscarUsuarioMSD_Rec", BTN.BUSCAR);
    estilizaBoton("#btnGuardarMSD_Rec", BTN.GUARDAR);
    estilizaBoton("#btnRegresarMSD_Rec", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnCancelarMSD_Rec", BTN.CANCELAR);
    listas.oficinasRecaudacion.sort(sortById);
    var compSiguiente = (admAdmMSD_Rec==true ? "#chkAdminMSD_Rec":"#chkHabilitadoMSD_Rec");
    cargaDataAutoComp(listas.oficinasRecaudacion, "#txtIdOficinaMSD_Rec", "#txtDescOficinaMSD_Rec", compSiguiente,null,1,null,function(){
        getListaOficinasRecaudacionHabilitadas("#txtIdOficinaMSD_Rec", "#txtDescOficinaMSD_Rec", compSiguiente);
    });
    
    crearDialogMensajeConfirmacion("#dialog-registrarRecaudadorMSD_Rec", null,function(){
        registrarRecaudadorMSD_Rec();
        $("#dialog-registrarRecaudadorMSD_Rec").dialog("close");
    },null, "&#191; SEGURO QUE DESEA GUARDAR EL SUPERVISOR?");
}

function registrarRecaudadorMSD_Rec(){
    var dataToSend = getDataPostMSD_Rec();
    var url =(esNuevoMSD_Rec==true? "registrarSupervisor.htm":"actualizarSupervisor.htm");//"registrar_actualizar_Supervisor.htm";
    ajaxGeneral(url, dataToSend, function(){
        adcoui("#btnGuardarMSD_Rec", false);
        setMensaje("#mensajeMSD_Rec", "REGISTRANDO...", 1);
    },  function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            setMensaje("#mensajeMSD_Rec", mensaje, 2);
            setTimeout(function(){
                $("#btnRegresarMSD_Rec").click();
            }, T_NORMAL);
        }, function(mensaje){
            setMensaje("#mensajeMSD_Rec", mensaje, 1);
            adcoui("#btnGuardarMSD_Rec", true);
        }, function(mensaje){
            setMensaje("#mensajeMSD_Rec", mensaje, 1);
            adcoui("#btnGuardarMSD_Rec", true);
        });
    },  function(a,b, mensaje){
        setMensaje("#mensajeMSD_Rec", mensaje, 1);
        adcoui("#btnGuardarMSD_Rec", true);
    },  function(){        
        });
}

function asignarEventosMSD_Rec(){
    saltoSiguiente("#txtDniMSD_Rec", "#btnBuscarUsuarioMSD_Rec");    
    saltoSiguiente("#chkAdminMSD_Rec", "#chkHabilitadoMSD_Rec");
    saltoSiguiente("#chkHabilitadoMSD_Rec", "#btnGuardarMSD_Rec");
    
    $("#btnGuardarMSD_Rec").click(function (){
        verificarDatosMSD_Rec();
    });
        
    $("#txtDniMSD_Rec").blur(function(){
        var numeric = isNumeric($("#txtDniMSD_Rec").val());
        if(numeric !== true){
            $("#txtDniMSD_Rec").val("");  
        }
    });
        
    $("#btnRegresarMSD_Rec").click(function (){
        cargaDinamicoComercial($("#idFlujoMSD_Rec").val(),"regresar", $("#divPadreMSD_Rec"), { });
    });
    $("#btnCancelarMSD_Rec").click(function (){
        cerrarPestania();
    });
    $("#btnBuscarUsuarioMSD_Rec").click(function (){
        buscarUsuarioMSD_Red();
    });
}

function buscarUsuarioMSD_Red(){    
    var readonly = $("#txtDniMSD_Rec").attr('readonly');    
    if(readonly){
        $("#txtNombresMSD_Rec").html("");
        $("#txtDniMSD_Rec").val("");
        $("#txtDniMSD_Rec").attr('readonly', false);
        $("#txtDniMSD_Rec").focus();
    }else{
        var dni = $("#txtDniMSD_Rec").val();
        if(dni.length !=8){
            setMensaje("#mensajeMSD_Rec", "EL DNI DEBE TENER 8 DIGITOS", 3);
            $("#txtDniMSD_Rec").focus();
            return;
        }
        buscarUsuarioSistema(dni, "#btnBuscarUsuarioMSD_Rec","#mensajeMSD_Rec", false, function(dataUsuario){
            dataUsuario = JSON.parse(dataUsuario);
            $("#txtNombresMSD_Rec").html(dataUsuario.nombre+" "+dataUsuario.apellidos);
            $("#txtDniMSD_Rec").val(dataUsuario.idUsuario);
            $("#txtDniMSD_Rec").attr('readonly', true);
            $("#txtIdOficinaMSD_Rec").focus();
        }, function(){
            $("#txtDniMSD_Rec").focus();
        });
    }
}

function getDataPostMSD_Rec(){
    var data = {
        dni:esNuevoMSD_Rec===true? $("#txtDniMSD_Rec").val():$("#txtDniMSD_Rec").html(),
        nombres:$("#txtNombresMSD_Rec").html(),
        idOficina:$("#txtIdOficinaMSD_Rec").val(),
        admAdm:admAdmMSD_Rec,
        administrar:valch("#chkAdminMSD_Rec"),
        habilitado:valch("#chkHabilitadoMSD_Rec")
    };
    return data;    
}

function verificarDatosMSD_Rec(){
    var campos = [];
    if(esNuevoMSD_Rec === true){
        campos.push({
            id:"#txtDniMSD_Rec",
            descripcion:"DNI"
        });
    }
    campos.push({
        id:"#txtIdOficinaMSD_Rec",
        descripcion:"OFICINA"
    });
    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeMSD_Rec", "CAMPOS FALTANTES: "+salida, 3);
//        if(esNuevoMSD_Rec=== true){
//            $("#txtDniMSD_Rec").focus();
//        }else{
//            $("#txtNombresMSD_Rec").focus();
//        }
        return;
    }
    if(esNuevoMSD_Rec=== true){
        var dniLength = $("#txtDniMSD_Rec").val().length;
        if(dniLength!= 8){
            setMensaje("#mensajeMSD_Rec", "EL CAMPO DNI DENE CONTENER 8 DIGITOS", 3);
            $("#txtDniMSD_Rec").focus();
            return;
        }   
        var nombreLength = $("#txtNombresMSD_Rec").html().length;
        if(nombreLength==0){
            setMensaje("#mensajeMSD_Rec", "DEBE BUSCAR UN USUARIO DEL SISTEMA COMERCIAL", 3);
            $("#txtDniMSD_Rec").focus();
            return;
        }  
    }   
    setMensaje("#mensajeMSD_Rec", "", 1);
    $("#dialog-registrarRecaudadorMSD_Rec").dialog("open");
}
    
function iniciarMSD_Rec(){
    var oficina = $("#txtIdOficinaMSD_Rec").val();        
    asignarValorAC("#txtIdOficinaMSD_Rec", "#txtDescOficinaMSD_Rec", oficina);
    evaluarCHKHabilitadoMSD_Rec();
    evaluarCHKAdminMSD_Rec();
    if(esNuevoMSD_Rec===true){
        $("#txtDniMSD_Rec").focus();
    }else{
        $("#txtIdOficinaMSD_Rec").focus();
    }
}

function evaluarCHKHabilitadoMSD_Rec(){    
    var ischk = valch("#chkHabilitadoMSD_Rec");
    var mensaje = "NO";
    if(ischk === true){
        mensaje = "SI";
    }
    $("#idHabilitadoMSD_Rec").html(mensaje);
}

function evaluarCHKAdminMSD_Rec(){    
    var ischk = valch("#chkAdminMSD_Rec");
    var mensaje = "NO";
    if(ischk === true){
        mensaje = "SI";
    }
    $("#idAdminMSD_Rec").html(mensaje);
}

