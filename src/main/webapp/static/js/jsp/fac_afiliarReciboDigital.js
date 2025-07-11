function inicializar_fac_afiliarReciboDigital(listaTipoDocumentoReciboDigital, listaTipoSolicitanteReciboDigital) {
    crearComponentesAfiliarReciDigital_FAC(listaTipoDocumentoReciboDigital, listaTipoSolicitanteReciboDigital);
    asignarEventosAfiliarReciDigital_FAC();
    iniciarAfiliarReciDigital_FAC();
}
function crearComponentesAfiliarReciDigital_FAC(listaTipoDocumentoReciboDigital, listaTipoSolicitanteReciboDigital) {
    $("#btnRecargarAfiliarReciDigital_FAC").button();
    $("#btnCerrarAfiliarReciDigital_FAC").button();
    $("#btnBuscarAfiliarReciDigital_FAC").button();
    $("#btnBuscarAvanzadaAfiliarReciDigital_FAC").button();
    $("#btnRegistrarAfiliarReciDigital_FAC").button();
    $("#btnBuscarClienteAfiliarReciDigital_FAC").button();
    estilizaBoton("#btnBuscarAfiliarReciDigital_FAC", BTN.BUSCAR);
    estilizaBoton("#btnBuscarAvanzadaAfiliarReciDigital_FAC", BTN.BUSCAR);
    estilizaBoton("#btnRecargarAfiliarReciDigital_FAC", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnRegistrarAfiliarReciDigital_FAC", BTN.GUARDAR);
    estilizaBoton("#btnCerrarAfiliarReciDigital_FAC", BTN.CANCELAR);
    estilizaBoton("#btnBuscarClienteAfiliarReciDigital_FAC", BTN.BUSCAR);
    $("#trHidden_AfiliarReciDigital_FAC").hide();
    $(".tdParentesoTitular_AfiliarReciDigital_FAC").hide();
    saltoSiguiente("#txtNumInscripcionAfiliarReciDigital_FAC", "#btnBuscarAfiliarReciDigital_FAC", 'num');
    saltoSiguiente("#txtIdTipoSolicitanteAfiliarReciDigital_FAC", "#txtIdTipoDocumentoAfiliarReciDigital_FAC", null, null);
    saltoSiguiente("#txParentescoTitularAfiliarReciDigital_FAC", "#txtIdTipoDocumentoAfiliarReciDigital_FAC");
    saltoSiguiente("#txtIdTipoDocumentoAfiliarReciDigital_FAC", "#txtNumDocumentoAfiliarReciDigital_FAC");
    saltoSiguiente("#txtNumDocumentoAfiliarReciDigital_FAC", "#btnBuscarClienteAfiliarReciDigital_FAC");
    saltoSiguiente("#txtNombresAfiliarReciDigital_FAC", "#txtApePaternoAfiliarReciDigital_FAC");
    saltoSiguiente("#txtApePaternoAfiliarReciDigital_FAC", "#txtApeMaternoAfiliarReciDigital_FAC");
    saltoSiguiente("#txtApeMaternoAfiliarReciDigital_FAC", "#txtTelefonoFijoAfiliarReciDigital_FAC");
    saltoSiguiente("#txtTelefonoFijoAfiliarReciDigital_FAC", "#txtTelefonoCelularAfiliarReciDigital_FAC");
    saltoSiguiente("#txtTelefonoCelularAfiliarReciDigital_FAC", "#txtEmailAfiliarReciDigital_FAC");
    saltoSiguiente("#txtEmailAfiliarReciDigital_FAC", "#btnRegistrarAfiliarReciDigital_FAC", null, null, function() {
        if (isNotVacio($("#txtEmailAfiliarReciDigital_FAC").val()) && !valida_email($("#txtEmailAfiliarReciDigital_FAC").val())) {
            $("#mensajeAfiliarReciDigital_FAC").html("<span class='lbFracaso'>EMAIL NO V&Aacute;LIDO</span>");
            $("#txtEmailAfiliarReciDigital_FAC").focus();
            return;
        } else $("#mensajeAfiliarReciDigital_FAC").html("");        
    });
    buscaEscogeSuministro({
        input: '#txtNumInscripcionAfiliarReciDigital_FAC',
        btn: '#btnBuscarAfiliarReciDigital_FAC'
    });
    crearDialogMensajeConfirmacion("#dialog-cerrarAfiliarReciDigital_FAC", null, function () {
        cerrarPestania();
    }, null, "&#191;DESEA CERRAR LA VENTANA DE AFILIAR DEL RECIBO DIGITAL?");
    
    crearDialogMensajeConfirmacion("#dialog-registrarAfiliarReciDigital_FAC", null, function () {
        registrarAfiliacionReciboDigital_FAC();
    }, null, "&#191;SEGURO DE REGISTRAR LA AFILIACI\xF3N DEL RECIBO DIGITAL?");
    
    cargaDataAutoComp(listaTipoSolicitanteReciboDigital, "#txtIdTipoSolicitanteAfiliarReciDigital_FAC", "#txtDesTipoSolicitanteAfiliarReciDigital_FAC", "#txtIdTipoDocumentoAfiliarReciDigital_FAC", function(idTipoSolicitante){
        if(idTipoSolicitante === TIPO_SOLICITANTE_AFILIAR_RECIBO_DIGITAL.OTROS) {
            $(".tdParentesoTitular_AfiliarReciDigital_FAC").show();
            $("#txParentescoTitularAfiliarReciDigital_FAC").focus();
        } else {
             $(".tdParentesoTitular_AfiliarReciDigital_FAC").hide();
        }
    }, 1, '9143');
    
    cargaDatosCliente(listaTipoDocumentoReciboDigital, "#txtIdTipoDocumentoAfiliarReciDigital_FAC","#txtDesDocumentoAfiliarReciDigital_FAC","#txtNumDocumentoAfiliarReciDigital_FAC","#btnBuscarClienteAfiliarReciDigital_FAC","#mensajeAfiliarReciDigital_FAC",".clDocCli_AfiliacionReciboDigital_FAC",".clDatosSolicitante_AfiliacionReciboDigital_FAC",
        function(){}, 
        function(cliente, tipoDoc){                        
            $("#txtNombresAfiliarReciDigital_FAC").val(cliente.nombreCliente);
            $("#txtApePaternoAfiliarReciDigital_FAC").val(cliente.apellidoPaterno);
            $("#txtApeMaternoAfiliarReciDigital_FAC").val(cliente.apellidoMaterno);
            $("#txtNombresAfiliarReciDigital_FAC").attr("disabled",true);
            $("#txtApePaternoAfiliarReciDigital_FAC").attr("disabled",true);
            $("#txtApeMaternoAfiliarReciDigital_FAC").attr("disabled",true);
            $("#txtTelefonoFijoAfiliarReciDigital_FAC").attr("disabled",false);
            $("#txtTelefonoCelularAfiliarReciDigital_FAC").attr("disabled",false);
            $("#txtEmailAfiliarReciDigital_FAC").attr("disabled",false);
            $("#txtTelefonoFijoAfiliarReciDigital_FAC").focus();
        },            
        function(tipoDoc){
            $(".clDatosSolicitante_AfiliacionReciboDigital_FAC").attr("disabled",false);
            $("#txtNombresAfiliarReciDigital_FAC").focus();
        }, null, null, null, ".clDatosSolicitanteModificar_AfiliacionReciboDigital_FAC");
}

function asignarEventosAfiliarReciDigital_FAC() {
    $("#btnRecargarAfiliarReciDigital_FAC").click(function () {
        cargaDinamicoComercial($("#idFlujoAfiliarReciDigital_FAC").val(), "recargar", "#divPadreAfiliarReciDigital_FAC");
    });

    $("#btnCerrarAfiliarReciDigital_FAC").click(function () {
        $("#dialog-cerrarAfiliarReciDigital_FAC").dialog('open');
    });
    
    $("#btnBuscarAfiliarReciDigital_FAC").click(function () {
        if ($.trim($("#txtNumInscripcionAfiliarReciDigital_FAC").val()).length === 0) {
            $("#mensajeAfiliarReciDigital_FAC").html("<span class='lbFracaso'>INGRESE N\xDAMERO DE SUMINISTRO</span>");
            $("#txtNumInscripcionAfiliarReciDigital_FAC").focus();
            return;
        } else {
            buscarTbSuministroReciboDigitalParaAfiliar_AfiliarReciDigital_FAC($("#txtNumInscripcionAfiliarReciDigital_FAC").val());
        }
    });
    $("#btnBuscarAvanzadaAfiliarReciDigital_FAC").click(function () {
        $("#btnBuscarAvanzadaAfiliarReciDigital_FAC").button('option', 'disabled', true);
        var comp = {
            input: '#txtNumInscripcionAfiliarReciDigital_FAC',
            btn: '#btnBuscarAfiliarReciDigital_FAC'
        };
        busquedaAvanzadaButton(comp);
        $("#btnBuscarAvanzadaAfiliarReciDigital_FAC").button('option', 'disabled', false);
    });
    
    $("#btnRegistrarAfiliarReciDigital_FAC").click(function () {
        var comp_afiliarReciboDigital = [
        {   id:"#txtIdTipoSolicitanteAfiliarReciDigital_FAC", descripcion:"TIPO_DE_SOLICITANTE" },
        {   id:"#txtIdTipoDocumentoAfiliarReciDigital_FAC", descripcion:"TIPO_DE_DOCUMENTO" },
        {   id:"#txtNumDocumentoAfiliarReciDigital_FAC", descripcion:"N\xDAMERO_DE_DOCUMENTO" },
        {   id:"#txtNombresAfiliarReciDigital_FAC", descripcion:"NOMBRE" },
        {   id:"#txtApePaternoAfiliarReciDigital_FAC", descripcion:"APELLIDO_PATERNO" },
        {   id:"#txtApeMaternoAfiliarReciDigital_FAC", descripcion:"APELLIDO_MATERNO" },
        {   id:"#txtEmailAfiliarReciDigital_FAC", descripcion:"CORREO_ELECTR\xD3NICO" }
        ];
        var idTipoSolicitante = $("#txtIdTipoSolicitanteAfiliarReciDigital_FAC").val();
        if(idTipoSolicitante === TIPO_SOLICITANTE_AFILIAR_RECIBO_DIGITAL.OTROS) {
            comp_afiliarReciboDigital.push({id:"#txParentescoTitularAfiliarReciDigital_FAC", descripcion:"PARENTESCO_CON_EL_TITULAR"});
        }
        
        var mensaje = evaluarCamposVacios(comp_afiliarReciboDigital);
        if($.trim(mensaje).length != 0) {
            $("#mensajeAfiliarReciDigital_FAC").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
        } else {
            $("#dialog-registrarAfiliarReciDigital_FAC").dialog('open');
        }
    });
}

function iniciarAfiliarReciDigital_FAC() {
    adcoui("#btnRegistrarAfiliarReciDigital_FAC", false);
    $(".clFormularioDatos_AfiliacionReciboDigital_FAC").attr("disabled", true);
    $("#txtNumInscripcionAfiliarReciDigital_FAC").focus();
}

function buscarTbSuministroReciboDigitalParaAfiliar_AfiliarReciDigital_FAC(numSuministro) {
    ajaxGeneral("buscarTbSuministroParaAfiliarReciboDigital.htm", {
        numInscripcion: numSuministro
    },
    function () {
        setMensaje("#mensajeAfiliarReciDigital_FAC", "BUSCANDO SUMINISTRO AFILIADO AL RECIBO DIGITAL...", 1);
        $(".clAfiliacionReciboDigital_FAC").html("");
        $(".clFormularioDatos_AfiliacionReciboDigital_FAC").val("");
        $(".clDescripcionObjetoTipo_AfiliarReciDigital_FAC").val("");
        $(".tdParentesoTitular_AfiliarReciDigital_FAC").hide();
        adcoui("#btnBuscarAfiliarReciDigital_FAC", false);
        adcoui("#btnBuscarAvanzadaAfiliarReciDigital_FAC", false);
        adcoui("#btnRegistrarAfiliarReciDigital_FAC", false);
        resetButtonBuscar_AfiliacionReciboDigital_FAC("#btnBuscarClienteAfiliarReciDigital_FAC");
        $("#txtNumDocumentoAfiliarReciDigital_FAC").attr("readonly", false);
    },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (msg, datat) {
                            $("#mensajeAfiliarReciDigital_FAC").html(msg);
                            $("#txtNumInscripAfiliarReciDigital_FAC").val(numSuministro);
                            var datos = JSON.parse(datat);
                            llenarDatosAfiliarReciDigital_FAC(datos);
                            $(".clFormularioDatos_AfiliacionReciboDigital_FAC").attr("disabled", false);
                            $(".clDatosSolicitante_AfiliacionReciboDigital_FAC").attr("disabled", true);
                            $(".clDatosSolicitanteModificar_AfiliacionReciboDigital_FAC").attr("disabled", true);
                            $("#txtIdTipoSolicitanteAfiliarReciDigital_FAC").focus();
                            adcoui("#btnRegistrarAfiliarReciDigital_FAC", true);
                        },
                        function (msg) {
                            $("#mensajeAfiliarReciDigital_FAC").html(msg);
                            $("#txtNumInscripcionAfiliarReciDigital_FAC").focus();
                        },
                        function (msg) {
                            $("#mensajeAfiliarReciDigital_FAC").html(msg);
                            $("#txtNumInscripcionAfiliarReciDigital_FAC").focus();
                        });
            }, function () {
    }, function () {
        adcoui("#btnBuscarAfiliarReciDigital_FAC", true);
        adcoui("#btnBuscarAvanzadaAfiliarReciDigital_FAC", true);
    });

}

function llenarDatosAfiliarReciDigital_FAC(datos) {
    $("#lblClienteAfiliarReciDigital_FAC").html(datos.nombreCliente);
    $("#lblNumInscripcionAfiliarReciDigital_FAC").html(datos.numInscripcion);
    $("#lblDireccionAfiliarReciDigital_FAC").html(datos.direccionPredio);
    $("#lblEstadoSuministroAfiliarReciDigital_FAC").html(datos.habilitado == true ? "HABILITADO" : "DESHABILITADO");
    $("#lblCategoriaSuministroAfiliarReciDigital_FAC").html(datos.descCategoria);
    $("#lblCodigoCatastralAfiliarReciDigital_FAC").html(datos.codCatastral);
}

function registrarAfiliacionReciboDigital_FAC() {
    ajaxGeneral("afiliarSuministroAlReciboDigital.htm", {
        numSuministro:$("#lblNumInscripcionAfiliarReciDigital_FAC").html(),
        idTipoSolicitante:$("#txtIdTipoSolicitanteAfiliarReciDigital_FAC").val(),
        parentescoConElTitular:$("#txParentescoTitularAfiliarReciDigital_FAC").val().toUpperCase(),
        idTipoDocumento:$("#txtIdTipoDocumentoAfiliarReciDigital_FAC").val(),
        numeroDocumento:$("#txtNumDocumentoAfiliarReciDigital_FAC").val(),
        nombres:$("#txtNombresAfiliarReciDigital_FAC").val().toUpperCase(),
        apellidoPaterno:$("#txtApePaternoAfiliarReciDigital_FAC").val().toUpperCase(),
        apellidoMaterno:$("#txtApeMaternoAfiliarReciDigital_FAC").val().toUpperCase(),
        telefonoFijo:$("#txtTelefonoFijoAfiliarReciDigital_FAC").val(),
        telefonoCelular:$("#txtTelefonoCelularAfiliarReciDigital_FAC").val(),
        correoElectronico:$("#txtEmailAfiliarReciDigital_FAC").val().toLowerCase()
    }, function(){        
        $("#mensajeAfiliarReciDigital_FAC").html("<span class='lbinfo'>REGISTRANDO AFILIACI\xF3N...</span>");
        adcoui("#btnRegistrarAfiliarReciDigital_FAC", false);
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){      
            $("#mensajeAfiliarReciDigital_FAC").html(msg);            
        }, function(msg){
            $("#mensajeAfiliarReciDigital_FAC").html(msg);
            adcoui("#btnRegistrarAfiliarReciDigital_FAC", true);
        }, function(msg){
            $("#mensajeAfiliarReciDigital_FAC").html(msg);
            adcoui("#btnRegistrarAfiliarReciDigital_FAC", true);
        });            
    }, function(){
    }, function(){
    });
}

function resetButtonBuscar_AfiliacionReciboDigital_FAC(btn) {
    $(btn).attr("value", "BUSCAR");
    $(btn).button({label: "BUSCAR"});
    estilizaBoton(btn, BTN.BUSCAR);
}