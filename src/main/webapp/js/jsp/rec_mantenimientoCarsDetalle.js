function inicializar_rec_mantenimientoCarsDetalle(){
    crearComponentesMCD_Rec();
    asignarEventosMCD_Rec();
    iniciarMCD_Rec();
}

function crearComponentesMCD_Rec(){
    $("#btnGuardarMCD_Rec").button();
    estilizaBoton("#btnGuardarMCD_Rec", BTN.GUARDAR);
    $("#btnRegresarMCD_Rec").button();
    estilizaBoton("#btnRegresarMCD_Rec", BTN.ATRAS_REGRESAR);
    $("#btnCancelarMCD_Rec").button();        
    estilizaBoton("#btnCancelarMCD_Rec", BTN.CANCELAR);    
    
    cargaDataAutoComp(listasTO.oficinas, "#txtIdOficinaMCD_Rec", "#txtDescOficinaMCD_Rec", "#chkHabilitadoMCD_Rec", null,1,null,function(){
        getListaOficinasRecaudacionHabilitadas("#txtIdOficinaMCD_Rec", "#txtDescOficinaMCD_Rec", "#chkHabilitadoMCD_Rec");
    });
    
    crearDialogMensajeConfirmacion("#dialog-registrarCarsMCD_Rec", null,function(){
        guardarCarsMCD_Rec();
    },null, "\xBF EST\xC1 SEGURO QUE DESEA GUARDAR EL CARS \x3F");
}

function iniciarMCD_Rec(){
    prepararComponentesMCD_Rec();
    llenarFormularioMCD_Rec();
}

function prepararComponentesMCD_Rec(){
    if(esNuevoCars){
        mdch("#chkHabilitadoMCD_Rec", true);
        adco("#chkHabilitadoMCD_Rec", false);
        $("#txtIdCarsMCD_Rec").val("POR GENERAR");
    }
    $("#txtNombreMCD_Rec").focus();
}

function asignarEventosMCD_Rec(){
    saltoSiguiente("#txtNombreMCD_Rec", "#txtIdOficinaMCD_Rec");
    saltoSiguiente("#chkHabilitadoMCD_Rec", "#btnGuardarMCD_Rec");
    if(esNuevoCars){
        saltoSiguiente("#txtIdOficinaMCD_Rec", "#btnGuardarMCD_Rec");
    }
    
    $("#btnGuardarMCD_Rec").click(function(){
        evaluarComponentesEnviarMCD_Rec();
    });
    $("#btnRegresarMCD_Rec").click(function(){
        cargaDinamicoComercial($("#idFlujoMCD_Rec").val(),"regresar", $("#divPadreMantCarsDet_Rec"), { });
    });
    $("#btnCancelarMCD_Rec").click(function(){
        cerrarPestania();
    });
    $("#chkHabilitadoMCD_Rec").click(function(){
        marcarCheckHabilitadoMCD_Rec($(this).is(":checked"));
    });
}

function guardarCarsMCD_Rec(){
    var msjeAntes = esNuevoCars?"REGISTRANDO NUEVO CARS.":"ACTUALIZANDO DATOS DEL CARS.";
    var exito = false;
    var toCars = getTOCarsMCD_Rec();
    ajaxGeneral("administrarDetalleCars.htm", {
        esNuevo: esNuevoCars,
        toCars: toCars
    },
    function() {
        setMensaje("#mensajeMCD_Rec", msjeAntes+" ESPERE POR FAVOR...", MSG.INFO);
        adcoui("#btnGuardarMCD_Rec", false);
        adcoui("#btnRegresarMCD_Rec", false);
        adcoui("#btnCancelarMCD_Rec", false);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeMCD_Rec", mensaje, MSG.INFO2);
                    exito = true;
                    setTimeout(function(){
                        $("#btnRegresarMCD_Rec").click();
                    }, T_NORMAL);
                }, function(mensaje) {
                    setMensaje("#mensajeMCD_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeMCD_Rec", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        adcoui("#btnRegresarMCD_Rec", true);
        adcoui("#btnCancelarMCD_Rec", true);
        adcoui("#btnGuardarMCD_Rec", !exito);
    });    
}

function evaluarComponentesEnviarMCD_Rec(){
    var compMCD_Rec = [];
    if(!esNuevoCars){
        compMCD_Rec.push({
           id: "#txtIdCarsMCD_Rec",
           descripcion: "ID_CARS"
        });
    }
    compMCD_Rec.push({
        id: "#txtNombreMCD_Rec",
        descripcion: "NOMBRE_CARS"
    },{
        id: "#txtIdOficinaMCD_Rec",
        descripcion: "OFICINA_RECAUDACI\xD3N"
    });
    var msjeMCD_Rec = evaluarCamposVacios(compMCD_Rec);
    if(isNotVacio(msjeMCD_Rec)){
        setMensaje("#mensajeMCD_Rec", "CAMPOS FALTANTES: "+msjeMCD_Rec, MSG.FRACASO);
        return;
    }
    $("#dialog-registrarCarsMCD_Rec").dialog("open");
}

function getTOCarsMCD_Rec(){
    return JSON.stringify({
        idCorrCars: esNuevoCars?-1:$("#txtIdCarsMCD_Rec").val(),
        nombre: $("#txtNombreMCD_Rec").val(),
        idCorrOficina: $("#txtIdOficinaMCD_Rec").val(),
        flagHabilitado: valch("#chkHabilitadoMCD_Rec")
    });
}

function marcarCheckHabilitadoMCD_Rec(modo){
    $("#lblHabilitadoMCD_Rec").html(modo?"SI":"NO");
}

function llenarFormularioMCD_Rec(){
    if(!esNuevoCars){
        var cars = JSON.parse(toCars);
        $("#txtIdCarsMCD_Rec").val(cars.idCorrCars);
        $("#txtNombreMCD_Rec").val(cars.nombre);
        asignarValorAC("#txtIdOficinaMCD_Rec", "#txtDescOficinaMCD_Rec", cars.idCorrOficina);
        mdch("#chkHabilitadoMCD_Rec", cars.flagHabilitado);
        marcarCheckHabilitadoMCD_Rec(valch("#chkHabilitadoMCD_Rec"));
    }    
}