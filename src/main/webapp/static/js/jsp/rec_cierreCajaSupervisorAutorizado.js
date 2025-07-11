/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_rec_cierreCajaSupervisorAutorizado(listaOficinas, fechaActual){
    crearComponentesCCSA_Rec(listaOficinas, fechaActual);
    asignarEventosCCSA_Rec();    
    iniciarCCSA_Rec();
}

function crearComponentesCCSA_Rec(listaOficinas, fechaActual){       
    
        
    $("#btnAutorizarCCSA_Rec").button();
    $("#btnCancelarCCSA_Rec").button();    
    estilizaBoton("#btnAutorizarCCSA_Rec", BTN.ACEPTAR);
    estilizaBoton("#btnCancelarCCSA_Rec", BTN.CANCELAR);     
    
    crearDialogMensajeConfirmacion("#dialog-autorizarCCSA_Rec", null,function(){
        registrarAutorizacionCCSA_Rec();
        $("#dialog-autorizarCCSA_Rec").dialog("close");
    },null,"&#191;DESEA AUTORIZAR EL CIERRE DE CAJA DE OFICINA A UN DIA ANTERIOR A HOY?");
    
    crearDialogMensajeConfirmacion("#dialog-cerrarCCSA_Rec", null,function(){
        cerrarPestania();
        $("#dialog-cerrarCCSA_Rec").dialog("close");
    },null,"&#191; DESEA SALIR DE LA AUTORIZACION DE CIERRE DE CAJA?");
    
    if(listaOficinas!= null){
        listaOficinas.sort(sortByDesc);
    }
    cargaDataAutoComp(listaOficinas, "#txtIdOficinaCCSA_Rec", "#txtDescOficinaCCSA_Rec", "#txtFechaAutoCCSA_Rec",null,1,null,function(){
        getListaOficinasRecaudacionHabilitadas("#txtIdOficinaCCSA_Rec", "#txtDescOficinaCCSA_Rec", "#txtFechaAutoCCSA_Rec");
    });
    
    var split = fechaActual.split("/");
    var hoy = new Date(split[2],split[1]-1,split[0]);
    var dant = new Date(hoy.getTime() - (24*60*60*1000));
    $("#txtFechaAutoCCSA_Rec").datepicker({
        firstDay: 1, 
        maxDate: dant,
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy'
    });
    $("#txtFechaAutoCCSA_Rec").mask("99/99/9999");
}

function asignarEventosCCSA_Rec(){    
    $("#btnCancelarCCSA_Rec").click(function(){
        $("#dialog-cerrarCCSA_Rec").dialog("open");
    });
    $("#btnAutorizarCCSA_Rec").click(function(){
        evaluarDatosCCSA_Rec();
    });    
    saltoSiguiente("#txtFechaAutoCCSA_Rec", "#btnAutorizarCCSA_Rec");
}

function evaluarDatosCCSA_Rec(){
    var mensaje = evaluarCamposVacios([{
        id:"#txtDescOficinaCCSA_Rec", 
        descripcion:"RECAUDADOR"
    },{
        id:"#txtFechaAutoCCSA_Rec", 
        descripcion:"FECHA DE AUTORIZACION"
    }]);
    if(mensaje.length!=0){
        setMensaje("#mensajeCCSA_Rec", "CAMPOS FALTANTES: "+mensaje, 3);
        $("#txtDescOficinaCCSA_Rec").focus();
        return;
    }
    
    $("#dialog-autorizarCCSA_Rec").dialog("open");
}

function getDataPostCCSA_Rec (){
    return {
        idOficina:$("#txtIdOficinaCCSA_Rec").val(),
        descOficina:$("#txtDescOficinaCCSA_Rec").val(),
        fecha:$("#txtFechaAutoCCSA_Rec").val()
    };
}

function registrarAutorizacionCCSA_Rec (){
    var dataPost = getDataPostCCSA_Rec();
    var exito = false;
    ajaxGeneral("registrarAutorizacionOficina.htm", dataPost, function(){
        adcoui("#btnAutorizarCCSA_Rec", false);
        setMensaje("#mensajeCCSA_Rec", "", 1);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){                
            exito = true;
            setMensaje("#mensajeCCSA_Rec", mensaje, 1);
        }, function(mensaje){
            setMensaje("#mensajeCCSA_Rec", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeCCSA_Rec", mensaje, 3);
        });
    }, function(a,b,errorThrow){
        setMensaje("#mensajeCCSA_Rec", errorThrow, 3);
    }, function(){
        adcoui("#btnAutorizarCCSA_Rec", !exito);
    },  false);  
}

function iniciarCCSA_Rec(){
    $("#txtIdOficinaCCSA_Rec").focus();
}