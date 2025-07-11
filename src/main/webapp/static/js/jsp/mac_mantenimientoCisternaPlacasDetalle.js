/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_mantenimientoCisternaPlacasDetalle(){
    crearComponentesMCPD_Mac();
    asignarEventosMCPD_Mac();    
    iniciarMCPD_Mac();
}

function crearComponentesMCPD_Mac(){
    $("#btnGuardarMCPD_Mac").button();       
    $("#btnCancelarMCPD_Mac").button();
    $("#btnRegresarMCPD_Mac").button();
    estilizaBoton("#btnGuardarMCPD_Mac", BTN.GUARDAR);
    estilizaBoton("#btnRegresarMCPD_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnCancelarMCPD_Mac", BTN.CANCELAR);
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMCPD_Mac", null,
        function(){
            guardarCisternaPlacaMCPD_Mac();
        },null,"&#191; DESEA GUARDAR LA CISTERNA ?");
        
    cargaDataAutoComp(listasTOMCPD_Mac.listaTipoMedioDespacho, "#txtIdMedioDespachoMCPD_Mac", "#txtDescMedioDespachoMCPD_Mac", "#txtPlacaMCPD_Mac", null, 1, '8035');
    
    $("#txtFecEmisionCertifMCPD_Mac").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(date, ints){
            $("#txtFecCaducidadCertifMCPD_Mac").datepicker("option", "minDate", date);
            $("#txtFecEmisionCertifMCPD_Mac" ).datepicker( "hide" );
        }
    });
    $("#txtFecEmisionCertifMCPD_Mac").mask("99/99/9999");
    $("#txtFecCaducidadCertifMCPD_Mac").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy'
    });
    $("#txtFecCaducidadCertifMCPD_Mac").mask("99/99/9999");
}

function guardarCisternaPlacaMCPD_Mac(){
    var exito = false;
    ajaxGeneral("registrarCisterna.htm", {        
        esNuevo: esNuevaCisterna,
        toCisterna: getTOCisternaPlacaMCPD_Mac()
    }, function(){
        setMensaje("#mensajeMCPD_Mac", (esNuevaCisterna?"REGISTRANDO ":"ACTUALIZANDO ")+"LOS DATOS DE LA CISTERNA. ESPERE POR FAVOR...", MSG.INFO);
        bloquearBotonesMCPD_Cat(false);
        habilitarCajasMCPD_Mac(false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#mensajeMCPD_Mac").html(msg);
                exito = true;
                setTimeout(function(){
                    $("#btnRegresarMCPD_Mac").click();   
                },T_NORMAL);
            }, function(msg){
                $("#mensajeMCPD_Mac").html(msg);
            },  function(msg){
                $("#mensajeMCPD_Mac").html(msg);
            });        
    }, function(){}, function(){
        habilitarCajasMCPD_Mac(true);
        adcoui("#btnGuardarMCPD_Mac", !exito);
        adcoui("#btnRegresarMCPD_Mac", true);
        adcoui("#btnCancelarMCPD_Mac", true);
    },false);
}

function getTOCisternaPlacaMCPD_Mac(){
    return JSON.stringify({
        idCorrCisterna: esNuevaCisterna?-1:$("#idCisternaMCPD_Mac").val(),
        idTipoMedioDespachoT:$("#txtIdMedioDespachoMCPD_Mac").val().trim(),
        numeroPlaca:$("#txtPlacaMCPD_Mac").val().trim(),
        tarjetaPropiedad:$("#txtTarjetaPropiedadMCPD_Mac").val().trim(),        
        numCertificadoDesinfeccion:$("#txtNumCertifDesinfeccionMCPD_Mac").val().trim(),
        fecEmisionCert:$("#txtFecEmisionCertifMCPD_Mac").val(),
        fecCaducidadCert:$("#txtFecCaducidadCertifMCPD_Mac").val(),
        numAutorizacionSanitaria:$("#txtNumAutorizSanitariaMCPD_Mac").val().trim()
    });
}

function asignarEventosMCPD_Mac(){
    saltoSiguiente("#txtPlacaMCPD_Mac","#txtTarjetaPropiedadMCPD_Mac");   
    saltoSiguiente("#txtTarjetaPropiedadMCPD_Mac","#txtNumCertifDesinfeccionMCPD_Mac");   
    saltoSiguiente("#txtNumCertifDesinfeccionMCPD_Mac","#txtFecEmisionCertifMCPD_Mac");   
    saltoSiguiente("#txtFecEmisionCertifMCPD_Mac","#txtFecCaducidadCertifMCPD_Mac");   
    saltoSiguiente("#txtFecCaducidadCertifMCPD_Mac","#txtNumAutorizSanitariaMCPD_Mac");   
    saltoSiguiente("#txtNumAutorizSanitariaMCPD_Mac","#btnGuardarMCPD_Mac");   
    
    $("#btnGuardarMCPD_Mac").click(function(){
        var data = [
        {
            id:"#txtIdMedioDespachoMCPD_Mac",
            descripcion:"TIPO_MEDIO_DESPACHO"
        },{
            id:"#txtPlacaMCPD_Mac",
            descripcion:"N\xDAMERO_PLACA"
        },{
            id:"#txtTarjetaPropiedadMCPD_Mac",
            descripcion:"TARJETA_PROPIEDAD"
        },{
            id:"#txtNumCertifDesinfeccionMCPD_Mac",
            descripcion:"N\xDAMERO_CERTIFICADO_DESINFECCI\xD3N"
        },{
            id:"#txtFecEmisionCertifMCPD_Mac",
            descripcion:"FECHA_EMISI\xD3N_CERTIFICADO_DESINFECCI\xD3N"
        },{
            id:"#txtFecCaducidadCertifMCPD_Mac",
            descripcion:"FECHA_CADUCIDAD_CERTIFICADO_DESINFECCI\xD3N"        
        },{
            id:"#txtNumAutorizSanitariaMCPD_Mac",
            descripcion:"N\xDAMERO_AUTORIZACI\xD3N_SANITARIA"
        }
        ];
        if(!esNuevaCisterna){
            data.push({
                id:"#idCisternaMCPD_Mac",
                descripcion:"ID_CISTERNA"
            });
        }
        
        var mensaje = evaluarCamposVacios(data);
        if(isNotVacio(mensaje)){  
            setMensaje("#mensajeMCPD_Mac", "CAMPOS FALTANTES: "+mensaje, MSG.FRACASO);
        }else{            
            $("#dialog-ConfirmaGuardarMCPD_Mac").dialog("open");                         
        }
    });    
    
    $("#btnCancelarMCPD_Mac").click(function(){
        cerrarPestania();
    });
    $("#btnRegresarMCPD_Mac").click(function(){        
        cargaDinamicoComercial($("#idFlujoMCPD_Mac").val(),"accionMantenimientoCisternaPlacas","#divPadreMCP_Mac",{});        
    });
}

function iniciarMCPD_Mac(){    
    llenarFormularioCisternaMCPD_Cat();
    prepararCamposActualizarMCPD_Cat();
    $("#txtIdMedioDespachoMCPD_Mac").focusEnd();
}

function habilitarCajasMCPD_Mac(modo){
    $("#divFormularioRegCisternaMCPD_Mac input[type=text]").attr("disabled", !modo);
    $("#divFormularioRegCisternaMCPD_Mac input[type=text]").attr("readonly", !modo);
    radco("#txtDescMedioDespachoMCPD_Mac", true);
}

function bloquearBotonesMCPD_Cat(modo){
    adcoui("#btnGuardarMCPD_Mac", modo);
    adcoui("#btnRegresarMCPD_Mac", modo);
    adcoui("#btnCancelarMCPD_Mac", modo);
}

function prepararCamposActualizarMCPD_Cat(){
    if(!esNuevaCisterna){        
        $("#txtFecCaducidadCertifMCPD_Mac").datepicker("option", "minDate", $("#txtFecEmisionCertifMCPD_Mac").val());
    }
}

function llenarFormularioCisternaMCPD_Cat(){
    if(!esNuevaCisterna){
        var cisterna = JSON.parse(toCisterna);
        $("#idCisternaMCPD_Mac").val(cisterna.idCorrCisterna);
        asignarValorAC("#txtIdMedioDespachoMCPD_Mac", "#txtDescMedioDespachoMCPD_Mac", cisterna.idTipoMedioDespachoT);
        $("#txtPlacaMCPD_Mac").val(cisterna.numeroPlaca);
        $("#txtTarjetaPropiedadMCPD_Mac").val(cisterna.tarjetaPropiedad);
        $("#txtNumCertifDesinfeccionMCPD_Mac").val(cisterna.numCertificadoDesinfeccion);
        $("#txtFecEmisionCertifMCPD_Mac").val(cisterna.fecEmisionCert);
        $("#txtFecCaducidadCertifMCPD_Mac").val(cisterna.fecCaducidadCert);
        $("#txtNumAutorizSanitariaMCPD_Mac").val(cisterna.numAutorizacionSanitaria);
    }else{
        $("#idCisternaMCPD_Mac").val('POR GENERAR');
    }
}