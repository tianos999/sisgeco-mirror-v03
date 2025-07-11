/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var esNuevoMND_Mac;
function inicializar_rec_mantenimientoNegociadoresDetalle( esNuevo){
    crearComponentesMND_Mac();
    asignarEventosMND_Mac();
    iniciarMND_Mac();
    esNuevoMND_Mac = esNuevo;
}

function crearComponentesMND_Mac(){
    $("#btnGuardarMND_Mac").button();
    $("#btnRegresarMND_Mac").button();
    $("#btnCancelarMND_Mac").button();
    $("#btnBuscarUsuarioMND_Mac").button();   
    
    estilizaBoton("#btnBuscarUsuarioMND_Mac", BTN.BUSCAR);
    estilizaBoton("#btnGuardarMND_Mac", BTN.GUARDAR);
    estilizaBoton("#btnRegresarMND_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnCancelarMND_Mac", BTN.CANCELAR);
    
    
    crearDialogMensajeConfirmacion("#dialog-registrarNegociadorMND_Mac", null,function(){
        registrarNegociadorMND_Mac();
        $("#dialog-registrarNegociadorMND_Mac").dialog("close");
    },null, "&#191; SEGURO QUE DESEA GUARDAR EL NEGOCIADOR?");
}

function registrarNegociadorMND_Mac(){
    var dataToSend = getDataPostMND_Mac();
    var url =(esNuevoMND_Mac==true? "registrarNegociador.htm":"actualizarNegociador.htm");//"registrar_actualizar_Negociador.htm";
    ajaxGeneral(url, dataToSend, function(){
        adcoui("#btnGuardarMND_Mac", false);
        setMensaje("#mensajeMND_Mac", "REGISTRANDO...", 1);
    },  function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            setMensaje("#mensajeMND_Mac", mensaje, 2);
            setTimeout(function(){
                $("#btnRegresarMND_Mac").click();
            }, T_NORMAL);
        }, function(mensaje){
            setMensaje("#mensajeMND_Mac", mensaje, 1);
            adcoui("#btnGuardarMND_Mac", true);
        }, function(mensaje){
            setMensaje("#mensajeMND_Mac", mensaje, 1);
            adcoui("#btnGuardarMND_Mac", true);
        });
    },  function(a,b, mensaje){
        setMensaje("#mensajeMND_Mac", mensaje, 1);
        adcoui("#btnGuardarMND_Mac", true);
    },  function(){        
        });
}

function asignarEventosMND_Mac(){
    saltoSiguiente("#txtDniMND_Mac", "#btnBuscarUsuarioMND_Mac");
    saltoSiguiente("#chkHabilitadoMND_Mac", "#btnGuardarMND_Mac");
    
    $("#btnGuardarMND_Mac").click(function (){
        verificarDatosMND_Mac();
    });
        
    $("#txtDniMND_Mac").blur(function(){
        var numeric = isNumeric($("#txtDniMND_Mac").val());
        if(numeric !== true){
            $("#txtDniMND_Mac").val("");  
        }
    });
        
    $("#btnRegresarMND_Mac").click(function (){
        cargaDinamicoComercial($("#idFlujoMND_Mac").val(),"regresar", $("#divPadreMND_Mac"), { });
    });
    $("#btnCancelarMND_Mac").click(function (){
        cerrarPestania();
    });
    $("#btnBuscarUsuarioMND_Mac").click(function (){
        buscarUsuarioMND_Mac();
    });
}

function buscarUsuarioMND_Mac(){    
    var readonly = $("#txtDniMND_Mac").attr('readonly');    
    if(readonly){
        $("#txtNombresMND_Mac").html("");
        $("#txtDniMND_Mac").val("");
        $("#txtDniMND_Mac").attr('readonly', false);
        $("#txtDniMND_Mac").focus();
    }else{
        var dni = $("#txtDniMND_Mac").val();
        if(dni.length !=8){
            setMensaje("#mensajeMND_Mac", "EL DNI DEBE TENER 8 DIGITOS", 3);
            $("#txtDniMND_Mac").focus();
            return;
        }
        buscarUsuarioSistema(dni, "#btnBuscarUsuarioMND_Mac","#mensajeMND_Mac", false, function(dataUsuario){
            
            dataUsuario = JSON.parse(dataUsuario);
            $("#txtNombresMND_Mac").html(dataUsuario.apellidos + " "+dataUsuario.nombre);
            $("#txtDniMND_Mac").val(dataUsuario.idUsuario);
            $("#txtDniMND_Mac").attr('readonly', true);
            
        }, function(){
            $("#txtDniMND_Mac").focus();
        });
    }
}

function getDataPostMND_Mac(){
    var data = {
        dni:esNuevoMND_Mac===true? $("#txtDniMND_Mac").val():$("#txtDniMND_Mac").html(),
        nombres:$("#txtNombresMND_Mac").html(),
        habilitado:valch("#chkHabilitadoMND_Mac")
    };
    return data;    
}

function verificarDatosMND_Mac(){
    var campos = [];
    if(esNuevoMND_Mac === true){
        campos.push({
            id:"#txtDniMND_Mac",
            descripcion:"DNI"
        });
    }
    
    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeMND_Mac", "CAMPOS FALTANTES: "+salida, 3);
        if(esNuevoMND_Mac=== true){
            $("#txtDniMND_Mac").focus();
        }else{
            $("#txtNombresMND_Mac").focus();
        }
        return;
    }
    if(esNuevoMND_Mac=== true){
        var dniLength = $("#txtDniMND_Mac").val().length;
        if(dniLength!= 8){
            setMensaje("#mensajeMND_Mac", "EL CAMPO DNI DENE CONTENER 8 DIGITOS", 3);
            $("#txtDniMND_Mac").focus();
            return;
        }   
        var nombreLength = $("#txtNombresMND_Mac").html().length;
        if(nombreLength==0){
            setMensaje("#mensajeMND_Mac", "DEBE BUSCAR UN USUARIO DEL SISTEMA COMERCIAL", 3);
            $("#txtDniMND_Mac").focus();
            return;
        }  
    }   
    setMensaje("#mensajeMND_Mac", "", 1);
    $("#dialog-registrarNegociadorMND_Mac").dialog("open");
}
    
function iniciarMND_Mac(){
    var dni_v = $("#txtDniMND_Mac").val();        
    
    evaluarCHKHabilitadoMND_Mac();
    if(dni_v.length>0){
        $("#chkHabilitadoMND_Mac").focus();
    }else{
        $("#txtDniMND_Mac").focus();
    }
}

function evaluarCHKHabilitadoMND_Mac(){    
    var ischk = valch("#chkHabilitadoMND_Mac");
    var mensaje = "NO";
    if(ischk === true){
        mensaje = "SI";
    }
    $("#idHabilitadoMND_Mac").html(mensaje);
}

