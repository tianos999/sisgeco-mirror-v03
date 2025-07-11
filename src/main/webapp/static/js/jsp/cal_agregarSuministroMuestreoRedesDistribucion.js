/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_cal_agregarSuministroMuestreoASM_Cal(){
    crearComponentesASM_Cal();
    asignarEventosASM_Cal();    
    iniciarASM_Cal();
}

function crearComponentesASM_Cal(){
    $("#btnBuscarASM_Cal").button();
    estilizaBoton("#btnBuscarASM_Cal", BTN.BUSCAR);
    $("#btnGuardarASM_Cal").button();
    estilizaBoton("#btnGuardarASM_Cal", BTN.ACEPTAR);
    $("#btnCerrarASM_Cal").button();
    estilizaBoton("#btnCerrarASM_Cal", BTN.CANCELAR);
    $("#btnNuevoASM_Cal").button();
    estilizaBoton("#btnNuevoASM_Cal", BTN.NUEVO);
    
    crearDialogMensajeConfirmacion("#dialog-confirmarASM_Cal",null,
        function(){
            guardarSuministroMuestreoASM_Cal();
        },
        null ,"&#191; DESEA GUARDAR EL SUMINISTRO EN MUESTREO ?" );
        
    crearDialogMensajeConfirmacion("#dialog-cancelarASM_Cal", null, function(){
        cerrarPestania();
    }, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A DE AGREGAR SUMINISTRO A MUESTREO ?"); 
    
    crearDialogMensajeConfirmacion("#dialog-confirmarNuevoASM_Cal", null, function(){
         cargaDinamicoComercial($("#txtHFlujoASM_Cal").val(), 'recargar', '#divPadreASM_Cal');
    }, null,"&#191; EST\xC1 SEGURO DE RECARGAR LA PESTA\xD1A ?"); 
    
    
}

function asignarEventosASM_Cal(){
    
    $("#btnBuscarASM_Cal").click(function(){        
        setMensaje("#mensajeASM_Cal","","");
        if($("#txtNumInscripcionASM_Cal").val().length==0){
            setMensaje("#mensajeASM_Cal","INGRESE N\xDAMERO DE DOCUMENTO",3);
            $("#txtNumInscripcionASM_Cal").focus();
            return;
        }else{
            buscarSuministroASM_Cal();            
        }      
    });
    $("#btnGuardarASM_Cal").click(function(){
        evaluarConfirmacionGuardadoASM_Cal();
    });
    
    $("#btnCerrarASM_Cal").click(function(){
        $("#dialog-cancelarASM_Cal").dialog("open");
    });
    
    $("#btnNuevoASM_Cal").click(function () {
        $("#dialog-confirmarNuevoASM_Cal").dialog("open");
    });
    saltoSiguiente("#txtNumInscripcionASM_Cal","#btnBuscarASM_Cal", 'num');
    
    buscaEscogeSuministro({
        input: "#txtNumInscripcionASM_Cal",
        btn: "#btnBuscarASM_Cal"
    });
    
    $("#txtNumInscripcionASM_Cal").on("focus", function () {
        $("#txtNumInscripcionASM_Cal").select();
    }); 
    
    $("#txtFechaInspeccionASM_Cal").datepicker({
        dateFormat: 'dd/mm/yy',
        minDate: getFecha(),
        onSelect: function () {
            $("#btnGuardarASM_Cal").focus();
        }
    });
    
}

function buscarSuministroASM_Cal(){
    var exito = false;
    ajaxGeneral("cargarInformacionSuministroParaMuestreo.htm",{
        numInscripcion: $("#txtNumInscripcionASM_Cal").val()
    },function(){
        limpiarDatosASM_Cal();
        setMensaje("#mensajeASM_Cal", "BUSCANDO SUMINISTRO " + $("#txtNumInscripcionASM_Cal").val() + " ...", 1);        
        adcoui("#btnBuscarASM_Cal", false);
        adcoui("#btnGuardarASM_Cal", false);
        setTimeout(function () {
            $("#txtFechaInspeccionASM_Cal").focus();
        }, 200);
        
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeASM_Cal").html(mensaje);
            var suministro= JSON.parse(datare);
            llenarDatosASM_Cal(suministro);
            exito = true;
        },function(mensaje){
            $("#mensajeASM_Cal").html(mensaje);
        },function(mensaje){
            $("#mensajeASM_Cal").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeASM_Cal").html(mensaje);
    },function(){
        adcoui("#btnBuscarASM_Cal", true);        
        adcoui("#btnGuardarASM_Cal", exito);
        $("#txtNumInscripcionASM_Cal").focus();
    });
}

function limpiarDatosASM_Cal() {
    $("#txtNombreClienteASM_Cal").val("");
    $("#txtDireccionPredioASM_Cal").val("");
    $("#txtCategoriaASM_Cal").val("");
    $("#txtCodCatastralASM_Cal").val("");
    $("#txtHabilitadoASM_Cal").val("");
    $("#txtFechaInspeccionASM_Cal").val("");
}

function iniciarASM_Cal(){
    $("#txtNumInscripcionASM_Cal").focus();
    adcoui("#btnGuardarASM_Cal", false);
}

function llenarDatosASM_Cal(objeto) {
    $("#txtProvinciaASM_Cal").val(objeto.provincia);
    $("#txtDistritoASM_Cal").val(objeto.distrito);
    $("#txtNombreClienteASM_Cal").val(objeto.nombre);
    $("#txtDireccionPredioASM_Cal").val(objeto.direccion);
    $("#txtCategoriaASM_Cal").val(getDescripcionCategoriasFromListTO(objeto.listaCategorias));
    $("#txtCodCatastralASM_Cal").val(objeto.cod_catastral);
    $("#txtHabilitadoASM_Cal").val(objeto.habilitado ? "HABILITADO" : "DESHABILITADO");
}

function evaluarConfirmacionGuardadoASM_Cal(){
    var campos = [
        {
            id: "#txtFechaInspeccionASM_Cal",
            descripcion: "FECHA_INSPECCI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeASM_Cal").html("<span class='lbFracaso'>CAMPO FALTANTE: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarASM_Cal").dialog("open");
    }
}

function guardarSuministroMuestreoASM_Cal(){    
    var exito = false;
    ajaxGeneral("guardarSuministroMuestreoRedesDistribucion.htm",{
        numInscripcion: $("#txtNumInscripcionASM_Cal").val(),
        fecha: $("#txtFechaInspeccionASM_Cal").val()
    },function(){
        setMensaje("#mensajeASM_Cal", "GUARDANDO SUMINISTRO " + $("#txtNumInscripcionASM_Cal").val() + " EN MUESTREO DE REDES DE DISTRIBUCI\xD3N...", 1);        
        adcoui("#btnBuscarASM_Cal", false);
        adcoui("#btnGuardarASM_Cal", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeASM_Cal").html(mensaje);            
            exito = true;
        },function(mensaje){
            $("#mensajeASM_Cal").html(mensaje);
        },function(mensaje){
            $("#mensajeASM_Cal").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeASM_Cal").html(mensaje);
    },function(){                
        $("#txtNumInscripcionASM_Cal").focus();
        adcoui("#btnBuscarASM_Cal", true);
        adcoui("#btnGuardarASM_Cal", !exito);
    });
}
