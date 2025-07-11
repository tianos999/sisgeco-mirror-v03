/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_rec_reaperturaCajaRecaudadorAutorizado(listaUsuarios, fechaActual){
    crearComponentesRCRA_Rec(listaUsuarios, fechaActual);
    asignarEventosRCRA_Rec();    
    iniciarRCRA_Rec();
}

function ponerIdDescListaRCRA_Rec(listaUsuarios){
    for(var i in listaUsuarios){
        listaUsuarios[i].id = listaUsuarios[i].dni;
        listaUsuarios[i].descripcion = listaUsuarios[i].nombres;
    }  
    return listaUsuarios;
}

function crearComponentesRCRA_Rec(listaUsuarios, fechaActual){   
    
    if (listaUsuarios!=null)
    {
        listaUsuarios = ponerIdDescListaRCRA_Rec(listaUsuarios);
        listaUsuarios.sort(sortByDesc);
        $("#btnAutorizarRCRA_Rec").button();
        $("#btnCancelarRCRA_Rec").button();    
        estilizaBoton("#btnAutorizarRCRA_Rec", BTN.ACEPTAR);
        estilizaBoton("#btnCancelarRCRA_Rec", BTN.CANCELAR);     
    
        crearDialogMensajeConfirmacion("#dialog-autorizarRCRA_Rec", null,function(){
            registrarAutorizacionReaperturaCajaRCRA_Rec();
            $("#dialog-autorizarRCRA_Rec").dialog("close");
        },null,"&#191;DESEA AUTORIZAR AL RECAUDADOR REALIZAR LA REAPERTURA DE CAJA?");
    
        crearDialogMensajeConfirmacion("#dialog-cerrarRCRA_Rec", null,function(){
            cerrarPestania();
            $("#dialog-cerrarRCRA_Rec").dialog("close");
        },null,"&#191; DESEA SALIR DE LA AUTORIZACION DE REAPERTURA DE CAJA?");
    
        var dniSupervisor = $("#txtHIdDniAutoRCRA_Rec").val();
        cargaDataAutoComp(listaUsuarios, "#txtIdDniAutoRCRA_Rec", "#txtDescDniAutoRCRA_Rec", "#txtFechaAutoRCRA_Rec", null, 1, null, function(){        
            getListaRecaudadoresPorSupervisor("#txtIdDniAutoRCRA_Rec", "#txtDescDniAutoRCRA_Rec", "#txtFechaAutoRCRA_Rec",dniSupervisor)
        });    
    
        var split = fechaActual.split("/");
        var hoy = new Date(split[2],split[1]-1,split[0]);
        $("#txtFechaAutoRCRA_Rec").datepicker({
            firstDay: 1,
            minDate: hoy,
            maxDate: hoy,
            onSelect:function(){
                $("#btnAutorizarRCRA_Rec").focus();
            }
        });
    }
}

function asignarEventosRCRA_Rec(){    
    $("#btnCancelarRCRA_Rec").click(function(){
        $("#dialog-cerrarRCRA_Rec").dialog("open");
    });
    $("#btnAutorizarRCRA_Rec").click(function(){
        evaluarDatosRCRA_Rec();
    });    
}

function evaluarDatosRCRA_Rec(){
    var mensaje = evaluarCamposVacios([{
        id:"#txtDescDniAutoRCRA_Rec", 
        descripcion:"RECAUDADOR"
    },{
        id:"#txtFechaAutoRCRA_Rec", 
        descripcion:"FECHA DE AUTORIZACION"
    }]);
    if(mensaje.length!=0){
        setMensaje("#mensajeRCRA_Rec", "CAMPOS FALTANTES: "+mensaje, 3);
        $("#txtDescDniAutoRCRA_Rec").focus();
        return;
    }
    
    $("#dialog-autorizarRCRA_Rec").dialog("open");
}

function getDataPostRCRA_Rec (){
    return {
        dniRecaudador:$("#txtIdDniAutoRCRA_Rec").val(),
        fecha:$("#txtFechaAutoRCRA_Rec").val()
    };
}

function registrarAutorizacionReaperturaCajaRCRA_Rec (){
    var dataPost = getDataPostRCRA_Rec();
    var exito = false;
    ajaxGeneral("registrarAutorizacionReaperturaCajaRecaudador.htm", dataPost, function(){
        adcoui("#btnAutorizarRCRA_Rec", false);
        setMensaje("#mensajeRCRA_Rec", "", 1);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){                
            exito = true;
            setMensaje("#mensajeRCRA_Rec", mensaje, 1);
        }, function(mensaje){
            setMensaje("#mensajeRCRA_Rec", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeRCRA_Rec", mensaje, 3);
        });
    }, function(a,b,errorThrow){
        setMensaje("#mensajeRCRA_Rec", errorThrow, 3);
    }, function(){
        adcoui("#btnAutorizarRCRA_Rec", !exito);
    },  false);  
}

function iniciarRCRA_Rec(){
    $("#txtIdDniAutoRCRA_Rec").focus();
}