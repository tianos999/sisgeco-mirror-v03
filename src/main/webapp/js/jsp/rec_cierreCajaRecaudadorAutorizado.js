/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_rec_cierreCajaRecaudadorAutorizado(listaUsuarios, fechaActual){
    crearComponentesCCRA_Rec(listaUsuarios, fechaActual);
    asignarEventosCCRA_Rec();    
    iniciarCCRA_Rec();
}

function ponerIdDescListaCCRA_Rec(listaUsuarios){
    for(var i in listaUsuarios){
        listaUsuarios[i].id = listaUsuarios[i].dni;
        listaUsuarios[i].descripcion = listaUsuarios[i].nombres;
    }  
    return listaUsuarios;
}

function crearComponentesCCRA_Rec(listaUsuarios, fechaActual){   
    
    if (listaUsuarios!=null)
    {
        listaUsuarios = ponerIdDescListaCCRA_Rec(listaUsuarios);
        listaUsuarios.sort(sortByDesc);
        $("#btnAutorizarCCRA_Rec").button();
        $("#btnCancelarCCRA_Rec").button();    
        estilizaBoton("#btnAutorizarCCRA_Rec", BTN.ACEPTAR);
        estilizaBoton("#btnCancelarCCRA_Rec", BTN.CANCELAR);     
    
        crearDialogMensajeConfirmacion("#dialog-autorizarCCRA_Rec", null,function(){
            registrarAutorizacionCCRA_Rec();
            $("#dialog-autorizarCCRA_Rec").dialog("close");
        },null,"&#191;DESEA AUTORIZAR AL RECAUDADOR REALIZAR EL CIERRE DE CAJA A UN DIA ANTERIOR A HOY?");
    
        crearDialogMensajeConfirmacion("#dialog-cerrarCCRA_Rec", null,function(){
            cerrarPestania();
            $("#dialog-cerrarCCRA_Rec").dialog("close");
        },null,"&#191; DESEA SALIR DE LA AUTORIZACION DE CIERRE DE CAJA?");
    
        var dniSupervisor = $("#txtHIdDniAutoCCRA_Rec").val();
        cargaDataAutoComp(listaUsuarios, "#txtIdDniAutoCCRA_Rec", "#txtDescDniAutoCCRA_Rec", "#txtFechaAutoCCRA_Rec", null, 1, null, function(){        
            getListaRecaudadoresPorSupervisor("#txtIdDniAutoCCRA_Rec", "#txtDescDniAutoCCRA_Rec", "#txtFechaAutoCCRA_Rec",dniSupervisor)
        });    
    
        var split = fechaActual.split("/");
        var hoy = new Date(split[2],split[1]-1,split[0]);
        var dant = new Date(hoy.getTime() - (24*60*60*1000));
        $("#txtFechaAutoCCRA_Rec").datepicker({
            firstDay: 1, 
            maxDate: dant ,
            onSelect:function(){
                $("#btnAutorizarCCRA_Rec").focus();
            }
        });
    }
}

function asignarEventosCCRA_Rec(){    
    $("#btnCancelarCCRA_Rec").click(function(){
        $("#dialog-cerrarCCRA_Rec").dialog("open");
    });
    $("#btnAutorizarCCRA_Rec").click(function(){
        evaluarDatosCCRA_Rec();
    });    
}

function evaluarDatosCCRA_Rec(){
    var mensaje = evaluarCamposVacios([{
        id:"#txtDescDniAutoCCRA_Rec", 
        descripcion:"RECAUDADOR"
    },{
        id:"#txtFechaAutoCCRA_Rec", 
        descripcion:"FECHA DE AUTORIZACION"
    }]);
    if(mensaje.length!=0){
        setMensaje("#mensajeCCRA_Rec", "CAMPOS FALTANTES: "+mensaje, 3);
        $("#txtDescDniAutoCCRA_Rec").focus();
        return;
    }
    
    $("#dialog-autorizarCCRA_Rec").dialog("open");
}

function getDataPostCCRA_Rec (){
    return {
        dniRecaudador:$("#txtIdDniAutoCCRA_Rec").val(),
        fecha:$("#txtFechaAutoCCRA_Rec").val()
    };
}

function registrarAutorizacionCCRA_Rec (){
    var dataPost = getDataPostCCRA_Rec();
    var exito = false;
    ajaxGeneral("registrarAutorizacionRecaudador.htm", dataPost, function(){
        adcoui("#btnAutorizarCCRA_Rec", false);
        setMensaje("#mensajeCCRA_Rec", "", 1);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){                
            exito = true;
            setMensaje("#mensajeCCRA_Rec", mensaje, 1);
        }, function(mensaje){
            setMensaje("#mensajeCCRA_Rec", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeCCRA_Rec", mensaje, 3);
        });
    }, function(a,b,errorThrow){
        setMensaje("#mensajeCCRA_Rec", errorThrow, 3);
    }, function(){
        adcoui("#btnAutorizarCCRA_Rec", !exito);
    },  false);  
}

function iniciarCCRA_Rec(){
    $("#txtIdDniAutoCCRA_Rec").focus();
}