/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function iniciaNMB_SEG(motivoBloqueo){
    $("#btnGuardaNMB_SEG").button();
    $("#btnRegresarNMB_SEG").button();
    estilizaBoton("#btnGuardaNMB_SEG",BTN.GUARDAR);
    estilizaBoton("#btnRegresarNMB_SEG",BTN.ATRAS_REGRESAR);
    
    inicializaComponentesNMB_SEG();
    $("#txtDescripcionNMB_SEG").focus();
}

function inicializaComponentesNMB_SEG(){
    $("#btnGuardaNMB_SEG").click(function(){
        verificaDatosNMB_SEG();
    });
    
    $("#btnRegresarNMB_SEG").click(function(){
        regresaNMB_SEG();
    });
    
    crearDialogMensajeConfirmacion("#dialog-GuardarNMB_SEG", null,
        function(){
            registraMotivoBloqueo(); // verifica para registrar
        },
        null,'\u00BFDESEA GUARDAR ESTE REGISTRO?');
    
}

function registraMotivoBloqueo(){
    
    var data= new Object();
    data.nroMotivoBloqueo =$("#txtNroNMB_SEG").val();
    data.descripcion = $("#txtDescripcionNMB_SEG").val().toUpperCase();
    data.isUpdate=$.trim($("#txtNroNMB_SEG").val()).length>0? true:false;
    ajaxGeneral("registraMotivoBloqueo.htm", data, function(){
        adco("#btnGuardaNMB_SEG",false);
        setMensaje("#mensajeNMB_SEG", "Registrando Motivo de Bloqueo", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,data){
            setMensaje($("#mensajeNMB_SEG"),mensaje,2);
            $("#txtNroNMB_SEG").val(data);
        }, function(mensaje){
            setMensaje($("#mensajeNMB_SEG"),mensaje,3);
        }, function(mensaje){
            setMensaje($("#mensajeNMB_SEG"),mensaje,3);
        })
    }, function(a,b, mensaje){
        setMensaje("#mensajeNMB_SEG", mensaje, 1);
        adcoui("#btnGuardaNMB_SEG", true);
    }, function(){
        adco("#btnGuardaNMB_SEG",true);
    })
}

function verificaDatosNMB_SEG(){
    if($.trim($("#txtDescripcionNMB_SEG").val()).length==0){
        setMensaje("#mensajeNMB_SEG", "FALTAN CAMPOS: DESCRIPCION DEL MOTIVO DE BLOQUEO", 3);
        return;
    }
    $( "#dialog-GuardarNMB_SEG").dialog('open');
}

function regresaNMB_SEG(){
    cargaDinamicoComercial($("#idFlujoNMB_SEG").val(),"regresa", $("#divPadreNMB_SEG"));
}

