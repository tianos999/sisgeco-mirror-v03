var requiereNumInscripcion_SAP = false;
var flagSeEncontroSuministro = false;
var flagIdProvinciaAutoseleccionado = false;
var flagIdDistritoAutoseleccionado = false;

function after_ready_mac_registrarProblema(listaTipoModalidadProblemaReclamo, listaTipoPrioridadAtencionProblema, listaProvincias, usuarioProvincia, usuarioDistrito, listaTipoProblema, listaTipoConocimientoProblema, listaTipoDocSolicitante, listaTipoSolicitanteProblema, listaProblema) {
    
    cargaDataAutoComp(listaTipoProblema, "#txtIdTipoProblema_SAP", "#txtDesTipoProblema_SAP", "txtIdProblema_SAP",
        function(idTipoProblema) {
            getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.PROBLEMA, idTipoProblema, "#txtIdProblema_SAP", "#txtDesProblema_SAP", "txtIdModAtencion_SAP",
                function(idTipoProblema) {                        
                        buscarTipoReclamoProblema_SAP(idTipoProblema);
                        saltoSiguiente("#txtIdProblema_SAP","#txtIdModAtencion_SAP");
                }, null, null);
                $("#txtIdProblema_SAP").focus();
            asignarValorAC("#txtIdPrioridadAtencion_SAP", "#txtDesPrioridadAtencion_SAP", "");
        }, 1, '9010'
    );
    
    $("#btnVerificarSuministro_SAP").button();
    $("#btnGuardarSolicitud_SAP").button();
    $("#btnImprimir_SAP").button();
    $("#btnNuevo_SAP").button();
    $("#btnVerProManObr_SAP").button();
    $("#btnBuscarCliente_SAP").button();
    $("#btnAceptarDireccion_SAP").button();
    estilizaBoton("#btnVerificarSuministro_SAP", BTN.BUSCAR);
    estilizaBoton("#btnGuardarSolicitud_SAP", BTN.ATENDER_ENVIAR);
    estilizaBoton("#btnImprimir_SAP", BTN.IMPRIMIR);
    estilizaBoton("#btnNuevo_SAP", BTN.NUEVO);
    estilizaBoton("#btnVerProManObr_SAP", BTN.BUSCAR);
    estilizaBoton("#btnBuscarCliente_SAP", BTN.BUSCAR);
    estilizaBoton("#btnAceptarDireccion_SAP", BTN.ACEPTAR);
    adcoui("#btnImprimir_SAP", false);
    $("#txtDireccionCompleta_SAP").attr("disabled", true);
    limitarCajaTexto("#txtBreveDescripcionProblema_SAP", 1024);
    
    saltoSiguiente("#txtIdTipoProblema_SAP", "#txtIdProblema_SAP");    
    saltoSiguiente("#txtIdProblema_SAP", "#txtIdModAtencion_SAP");    
    saltoSiguiente("#txtIdModAtencion_SAP", "#txtBreveDescripcionProblema_SAP");
    saltoSiguiente("#txtBreveDescripcionProblema_SAP", "#txtSolicitudNoAtendida_SAP");       
    saltoSiguiente("#txtSolicitudNoAtendida_SAP", "#txtNumSuministro_SAP");       
    saltoSiguiente("#txtIdTipoSolicitanteProblema_SAP", "#txtIdTipoDocumento_SAP");
    saltoSiguiente("#txtIdTipoDocumento_SAP", "#txtNumDocumento_SAP");
    saltoSiguiente("#txtNumDocumento_SAP", "#btnBuscarCliente_SAP");    
    saltoSiguiente("#txtNombres_SAP", "#txtApePaterno_SAP");
    saltoSiguiente("#txtApePaterno_SAP", "#txtApeMaterno_SAP");
    saltoSiguiente("#txtApeMaterno_SAP", "#txtRazSocial_SAP"); 
    saltoSiguiente("#txtRazSocial_SAP", "#txtTelefono_SAP");
    saltoSiguiente("#txtTelefono_SAP", "#txtEmail_SAP");        
    saltoSiguiente("#txtEmail_SAP", "#txtIdProvincia_SAP", null, null, function() {
        if (isNotVacio($("#txtEmail_SAP").val()) && !valida_email($("#txtEmail_SAP").val())) {
            $("#lblMsjeEmail_SAP").html("EMAIL NO V&Aacute;LIDO");
            $("#txtEmail_SAP").focus();
            return;
        } else $("#lblMsjeEmail_SAP").html("");        
    });    
    saltoSiguiente("#txtIdProvincia_SAP", "#txtIdDistrito_SAP");
    saltoSiguiente("#txtIdDistrito_SAP", "#txtBarrio_SAP");
    saltoSiguiente("#txtBarrio_SAP", "#txtCalle_SAP");    
    saltoSiguiente("#txtCalle_SAP", "#txtNumero_SAP");
    saltoSiguiente("#txtNumero_SAP", "#txtManzana_SAP");
    saltoSiguiente("#txtManzana_SAP", "#txtLote_SAP");
    saltoSiguiente("#txtLote_SAP", "#txtRef_SAP");    
    saltoSiguiente("#txtRef_SAP", "#btnAceptarDireccion_SAP");    
    saltoSiguiente("#btnAceptarDireccion_SAP", "#txtRef_SAP");    
    saltoSiguiente("#txtRef_SAP", "#btnGuardarSolicitud_SAP");    
    saltoSiguiente("#btnGuardarSolicitud_SAP", "#btnImprimir_SAP");

    //eventoClickSolAtePro(listaTipoReclamoProblemaOperacionalGeneral, listaTipoReclamoProblemaParticularOperacional, listaTipoReclamoProblemaParticularComercialNRF, listaTipoReclamoProblemaGeneralComercialNRF);
    eventoClickSolAtePro();
    
    /*listaTipoReclamoProblemaOperacionalGeneral.sort(sortById); listaTipoReclamoProblemaParticularOperacional.sort(sortById); listaTipoReclamoProblemaParticularComercialNRF.sort(sortById); listaTipoReclamoProblemaGeneralComercialNRF.sort(sortById);*/                    
    //CARGAR TODOS LOS PRIBLEMAS AL INCIAR LA PAGINA (LENTO)
    //getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.PROBLEMA_TODOS, null, "#txtIdTipoProblema_SAP2", "#txtDesTipoProblema_SAP2", "#txtNumSuministro_SAP",function(idProblema) { buscarTipoReclamoProblema_SAP(idProblema);}, null, null);
    //SE CARGA DESDE EL MAPA.XML
    cargaDataAutoComp(listaProblema, "#txtProblema_SAP", "#txtDescProblema_SAP", "#txtIdModAtencion_SAP",function(idProblema) { buscarTipoReclamoProblema_SAP(idProblema);}, 1, null);
    listaTipoPrioridadAtencionProblema.sort(sortById);        
    cargaDataAutoComp(listaTipoModalidadProblemaReclamo, "#txtIdModAtencion_SAP", "#txtDesModAtencion_SAP", "#txtIdPrioridadAtencion_SAP", null, 1, '8012');
    cargaDataAutoComp(listaTipoPrioridadAtencionProblema, "#txtIdPrioridadAtencion_SAP", "#txtDesPrioridadAtencion_SAP", "#txtNumSuministro_SAP", null, 1, '8015');
    cargaDataAutoComp(listaTipoConocimientoProblema, "#txtIdTipoConocimientoProblema_SAP", "#txtDesTipoConocimientoProblema_SAP", "#txtNumSuministro_SAP", 
        function(idTipoConocimiento){            
            if(idTipoConocimiento === ID_TIPO_CONOCIMIENTO_PROBLEMA.idTipoConocimietoProblema_OTRO){
                $("#txtTipoConocimientoProblemaOtro_SAP").show();
                saltoSiguiente("#txtIdTipoConocimientoProblema_SAP", "#txtTipoConocimientoProblemaOtro_SAP");
            }else{
                $("#txtTipoConocimientoProblemaOtro_SAP").val("");
                $("#txtTipoConocimientoProblemaOtro_SAP").hide();
                saltoSiguiente("#txtIdTipoConocimientoProblema_SAP", "#txtApePaterno_SAP");
            }
        }
    , 1, '9025');
    
    cargaDataAutoComp(listaTipoSolicitanteProblema, "#txtIdTipoSolicitanteProblema_SAP", "#txtDesTipoSolicitanteProblema_SAP", "#txtIdTipoDocumento_SAP", 
    function(id){
        if(id === TIPO_SOLICITANTE_RECLAMO.TITULAR_CONEXION) {
            if(flagSeEncontroSuministro) setMensaje("#mensajeVerificarNumSuministro_SAP", "EL TITULAR DEL SUMINISTRO ES UNA PERSONA JURIDICA, SE REQUIERE QUE SOLICITANTE SEA PERSONA NATURAL.", 3);
            else setMensaje("#mensajeVerificarNumSuministro_SAP", "TIPO DE SOLICITANTE 'TITULAR DE LA CONEXION' REQUIERE BUSCAR POR SUMINISTRO", 3);                                                   
            asignarValorAC("#txtIdTipoSolicitanteProblema_SAP", "#txtDesTipoSolicitanteProblema_SAP", "");
        }
        else setMensaje("#mensajeVerificarNumSuministro_SAP", "", 0);
    }
    , 1,  '8057', null);   
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvincia_SAP",
        descCompProvincia: "#txtDesProvincia_SAP",
        idCompDistrito: "#txtIdDistrito_SAP",
        descCompDistrito: "#txtDesDistrito_SAP",
        idCompSiguiente: "#txtBarrio_SAP"        
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    if($("#txtIdProvincia_SAP").val().length>0 && $("#txtIdDistrito_SAP").val().length>0){
         console.log('entrando');
         cargaZonasViasISSF_SAP($("#txtIdProvincia_SAP").val(), $("#txtIdDistrito_SAP").val(),obtenerZonasViasISSF_SAP);
    }
        
    crearDialogMensajeConfirmacion("#dialog-ConfirmarRegistrarProblema", null,
            function() {
                registrarProblema();
            }, null, "&#191; DESEA ENVIAR LA SOLICITUD A ATENCI&Oacute;N DE PROBLEMA?");
    buscaEscogeSuministro({
        input: "#txtNumSuministro_SAP",
        btn: "#btnVerificarSuministro_SAP"
    });    

   cargaDataListAuto(getListaManzanasMunicipalesSAP(),"#datalistManzanasMuniSAP","#txtManzana_SAP","#txtLote_SAP","8054",function(){
         verificarCambiosAC("#txtManzana_SAP", ["#txtDireccionCompleta_SAP"]);
    }); 
    /*
    cargaDataAutoComp(getProvinciasSAP(), "#txtIdProvincia_SAP", "#txtDesProvincia_SAP", "#txtIdDistrito_SAP", 
        function(idProvincia){
            console.log('aqui');
            obtenerDistritos(idProvincia, "0", "#txtIdDistrito_SAP", "#txtDesDistrito_SAP", "#txtNumZona_SAP", 
                function(idDistrito){
                    cargaZonasViasISSF_SAP(idProvincia, idDistrito,obtenerZonasViasISSF_SAP);
                }, null, true);
        });              
    */
    $("#btnVerProManObr_SAP").click(function (){
        verProgramaMantenimientoObras_SAP();
    });
    $("#btnVerProManObr_SAP").button("option", "disabled",true);
    
    cargaDatosCliente(listaTipoDocSolicitante, "#txtIdTipoDocumento_SAP","#txtDesDocumento_SAP","#txtNumDocumento_SAP","#btnBuscarCliente_SAP","#mensaje_SAP",".clDocCliSol_SAP",null,
        function(){}, 
        function(cliente, tipoDoc){                        
            $("#txtNombres_SAP").val(cliente.nombreCliente);
            $("#txtApePaterno_SAP").val(cliente.apellidoPaterno);
            $("#txtApeMaterno_SAP").val(cliente.apellidoMaterno);            
            $("#txtRazSocial_SAP").val(cliente.nombreCliente);                        
            $("#txtTelefono_SAP").val(cliente.telefonoCliente);
            $("#txtEmail_SAP").val(cliente.emailCliente);
            $(".clDatosSolicitanteTelefonoEmail_SAP").attr("disabled", false); //Para que siempre pida email y telefono
        },            
        function(tipoDoc){            
            var estado = tipoDoc === TIPO_DOCUMENTO.RUC;
            $("#txtNombres_SAP").attr("disabled",estado);
            $("#txtApePaterno_SAP").attr("disabled",estado);
            $("#txtApeMaterno_SAP").attr("disabled",estado);
            $("#txtRazSocial_SAP").attr("disabled",!estado);
            if(estado) $("#txtRazSocial_SAP").focus();
            else $("#txtNombres_SAP").focus();
            
        },".trPersonaSol_SAP",".trInstitucionSoliRRS_Mac",null,".clDatCliModiSol_SAP");
        
    $("#txtIdDistrito_SAP").blur();
    $("#txtIdTipoProblema_SAP").focus();
    
    if($("#txtIdProvincia_SAP").is(':disabled') && $.trim($("#txtIdProvincia_SAP").val()) !== '') flagIdProvinciaAutoseleccionado = true;    
    if($("#txtIdDistrito_SAP").is(':disabled') && $.trim($("#txtIdDistrito_SAP").val()) !== '') flagIdDistritoAutoseleccionado = true;    
    $("#txtProblema_SAP").focus();
}

function getListaZonasSAP() {
    return "";
}
function getListaViasSAP() {
    return "";
}

function obtenerZV(){
     if($("#txtIdProvincia_SAP").val().length>0 && $("#txtIdDistrito_SAP").val().length>0){
         cargaZonasViasISSF_SAP($("#txtIdProvincia_SAP").val(), $("#txtIdDistrito_SAP").val(),obtenerZonasViasISSF_SAP);
     }
}
function cargaZonasViasISSF_SAP(t_idProvincia, t_idDistrito, funcionLLenado) {
      ajaxGeneral("obtenerZonasPorProvinciaDistrito.htm", {
        idProvincia:t_idProvincia,
        idDistrito: t_idDistrito, 
        todos: false
    },                     
    function(){
        setMensaje("#mensaje_SAP", "Cargando Zonas ...", 1);
    }, function(datar){                        
        ejecutarSuccessDefault(datar, 
            function(mensaje, data){                            
                getListaZonasSAP = function(){
                    return eval(data);
                }; 
                ajaxGeneral("obtenerViasPorProvinciaDistrito.htm", {
                    idProvincia:t_idProvincia,
                    idDistrito: t_idDistrito, 
                    todos: false
                }, 
                function(){
                    setMensaje("#mensaje_SAP", "Cargando Vias ...", 1);
                }, function(datar){
                    ejecutarSuccessDefault(datar, 
                        function(mensaje, data){
                            getListaViasSAP = function(){
                                return eval(data);
                            }
                            setMensaje("#mensaje_SAP", "Carga Completa", 2);
                            funcionLLenado();
                        }, 
                        function(mensaje){
                            setMensaje("#mensaje_SAP", ".: Error Al cargar Vias, no se puede continuar :.", 3);
                        }, function(mensaje){});
                }, function(){}, function(){}, true);
            }, 
            function(mensaje){
                setMensaje("#mensaje_SAP", ".: Error Al cargar Zonas, no se puede continuar :.", 3);
            }, function(mensaje){});
    }, function(){
        }, function(){}, true);
}  
  

function registrarProblema() {
    var data = {        
        numSuministro: $.trim($("#txtHHNumeroSuministro_SAP").val()),
        modAtencion: $.trim($("#txtIdModAtencion_SAP").val()),
        prioridadAtencion: $.trim($("#txtIdPrioridadAtencion_SAP").val()),
        apePaterno: $.trim($("#txtApePaterno_SAP").val()),
        apeMaterno: $.trim($("#txtApeMaterno_SAP").val()),
        nombres: $.trim($("#txtNombres_SAP").val()),
        numDocumento: $.trim($("#txtNumDocumento_SAP").val()),
        razSocial: $.trim($("#txtRazSocial_SAP").val()),
        calle: $.trim($("#txtCalle_SAP").val()),
        numero: $.trim($("#txtNumero_SAP").val()),
        manzana: $.trim($("#txtManzana_SAP").val()),
        lote: $.trim($("#txtLote_SAP").val()),
        barrio: $.trim($("#txtBarrio_SAP").val()),
        idDistrito: $.trim($("#txtIdDistrito_SAP").val()),
        idProvincia: $.trim($("#txtIdProvincia_SAP").val()),
        numZona:$.trim($("#txtNumZona_SAP").val()),
        numVia:$.trim($("#txtNumVia_SAP").val()),
        direccionCompleta:$.trim($("#txtDireccionCompleta_SAP").val()),
        telefono: $.trim($("#txtTelefono_SAP").val()),
        email: $.trim($("#txtEmail_SAP").val()),
        idProblema: $.trim($("#txtProblema_SAP").val()),//$.trim($("#txtIdProblema_SAP").val()),        
        desProblema: esn($.trim($("#txtDesProblema_SAP").val())),
        breveDescripcionProblema: esn($.trim($("#txtBreveDescripcionProblema_SAP").val())),
//        referencia01: esn($.trim($("#txtEntreCalle01_SAP").val())), //++++++++++++++++++++++++++
//        referencia02: esn($.trim($("#txtEntreCalle02_SAP").val())),
        referencia: esn($.trim($("#txtRef_SAP").val())),
        idTipoConocimientoProblema: $.trim($("#txtIdTipoConocimientoProblema_SAP").val()),
        tipoConocimientoProblemaOtro: esn($.trim($("#txtTipoConocimientoProblemaOtro_SAP").val())),
        idTipoDocumentoT: $.trim($("#txtIdTipoDocumento_SAP").val()),
        idTipoSolicitanteProblemaT: $.trim($("#txtIdTipoSolicitanteProblema_SAP").val()),
        solicitudNoAtendida: $.trim($("#txtSolicitudNoAtendida_SAP").val())
    };
    ajaxGeneral("registrarProblema.htm", data, function() {
        setMensaje("#mensaje_SAP","REGISTRANDO SOLICITUD DE PROBLEMA...", 1);
        adcoui("#btnGuardarSolicitud_SAP", false);
    },
            function(datar) {
                ejecutarSuccessDefault(datar, function(mensaje, datar) {
                    var data = JSON.parse(datar);
                    $("#txtFecha_SAP").val(data.fecha);
                    $("#txtHora_SAP").val(data.hora);                    
                    $("#txtnumSolicitud_SAP").val(data.numSolicitud);
                    setMensaje("#mensaje_SAP", mensaje, 2);
                    setEnabledComponentes_SAP(false);
                    $(".clTxtId_SAP").attr("disabled", true);
                    adcoui("#btnImprimir_SAP", true);                    
                },
                        function(mensaje) {
                            setMensaje("#mensaje_SAP", mensaje, 3);
                            adcoui("#btnGuardarSolicitud_SAP", true);                          
                        },
                        function(mensaje) {
                            setMensaje("#mensaje_SAP", mensaje, 4);
                            adcoui("#btnGuardarSolicitud_SAP", true);                            
                        });
            },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISS_Mac", errorThrow, 4);
                adcoui("#btnGuardarSolicitud_SAP", true);                
            },
            function() {               
            });
}

function verificarNumSuministro_SAP() {

    if ($.trim($("#txtNumSuministro_SAP").val()) !== "") {
        setMensaje("#mensajeVerificarNumSuministro_SAP", "", 0);
        ajaxGeneral("buscarSuministroRegistrarProblema.htm", {
            numSuministro: $("#txtNumSuministro_SAP").val()
        },
        function() {
            adcoui("#btnVerificarSuministro_SAP", false);
            setMensaje("#mensajeVerificarNumSuministro_SAP", "BUSCANDO SUMINISTRO...", 1);
        },
                function(datar) {
                    ejecutarSuccessDefault(datar, function(msg, data) {
                        dataCliente = JSON.parse(data);                        
                        llenarNombres_SAP(dataCliente, msg);
                        llenarDireccion_SAP(dataCliente);
                        //$("#mensajeVerificarNumSuministro_SAP").html(msg);
                        $("#txtHHNumeroSuministro_SAP").val($("#txtNumSuministro_SAP").val());                        
                        flagSeEncontroSuministro = true;
                    },
                            function(msg) {
                                setMensaje("#mensajeVerificarNumSuministro_SAP", msg, 0);
                                $("#txtNumSuministro_SAP").focus();
                                flagSeEncontroSuministro = false;
                            },
                            function(msg) {
                                setMensaje("#mensajeVerificarNumSuministro_SAP", msg, 0);
                                $("#txtNumSuministro_SAP").focus();
                                flagSeEncontroSuministro = false;
                            });
                },
                function(a, b, errorThrow) {
                    setMensaje("#mensaje_SAP", errorThrow, 0);
                },
                function() {
                    adcoui("#btnVerificarSuministro_SAP", true);
                });

    } else {
        setMensaje("#mensajeVerificarNumSuministro_SAP", "Ingrese un valor", 3);
        $("#txtNumSuministro_SAP").focus();
    }
}

function llenarNombres_SAP(dataCliente, mensaje) {
    
    var idTipoDocumento = dataCliente.tbClientePK.idTipoDocumentoT;            
    if (idTipoDocumento !== null) {

        switch (idTipoDocumento)
        {
            case TIPO_DOCUMENTO.DNI://dni
                $("#txtRazSocial_SAP").val("");
                $("#tdRazonSocial_SAP").hide();
                $("#txtNumDocumento_SAP").val(dataCliente.tbClientePK.idCliente);                
                $("#txtApePaterno_SAP").val(dataCliente.apellidoPaterno);
                $("#txtApeMaterno_SAP").val(dataCliente.apellidoMaterno);
                $("#txtNombres_SAP").val(dataCliente.nombreCliente);
                asignarValorAC("#txtIdTipoSolicitanteProblema_SAP", "#txtDesTipoSolicitanteProblema_SAP", TIPO_SOLICITANTE_RECLAMO.TITULAR_CONEXION);    
                asignarValorAC("#txtIdTipoDocumento_SAP", "#txtDesDocumento_SAP", idTipoDocumento);
                //$(".clDatosSuministroSinNombresYApellidos_SAP").attr("disabled", true);
                $(".clDatosSolicitanteTipoSolicitante_SAP").attr("disabled", true);
                $(".clDatosSolicitanteTipoDocumentoMumeroDocumento_SAP").attr("disabled", true);
                $(".clDatosSolicitanteTelefonoEmail_SAP").attr("disabled", false);
                $(".clDatosSolicitanteDireccion_SAP").attr("disabled", true);
                $("#mensajeVerificarNumSuministro_SAP").html(mensaje);
                $("#btnBuscarCliente_SAP").button("option","disabled", true);
                $("#txtNombres_SAP").focus();
                //$(".clDatosSolicitanteNombresApelllidos_SAP").attr("disabled", true);                
                break;
            /*
            case '2'://ruc
                $("#txtNumDocumento_SAP").val("");
                $("#txtRazSocial_SAP").val(data.nombreCliente);
                $("#txtApePaterno_SAP").val("");
                $("#txtApeMaterno_SAP").val("");
                $("#txtNombres_SAP").val("");
                $("#tdRazonSocial_SAP").show();
                break;
            */
            default:
                $("#txtRazSocial_SAP").val("");
                $("#txtApePaterno_SAP").val("");
                $("#txtApeMaterno_SAP").val("");
                $("#txtNombres_SAP").val("");
                $("#tdRazonSocial_SAP").hide();
                //$(".clDatosSolicitanteDireccion_SAP").attr("disabled", true);
                $("#btnBuscarCliente_SAP").button("option","disabled", false);
//              setMensaje("#mensajeVerificarNumSuministro_SAP", "SUMINISTRO ENCONTRADO PERO TITULAR NO ES PERSONA NATURAL, TIPO SOLICITANTE DEBE SER DIFERENTE A '1'.", 3);
                $("#txtIdTipoSolicitanteProblema_SAP").focus();
                if(TIPO_DOCUMENTO.RUC === idTipoDocumento){
                    setMensaje("#mensajeVerificarNumSuministro_SAP", "SUMINISTRO ENCONTRADO, TITULAR ES PERSONA JURIDICA, TIPO SOLICITANTE DEBE SER REPRESENTANTE", 2);
                    asignarValorAC("#txtIdTipoSolicitanteProblema_SAP", "#txtDesTipoSolicitanteProblema_SAP", TIPO_SOLICITANTE_RECLAMO.REPRESENTANTE_LEGAL);
                    $("#txtIdTipoSolicitanteProblema_SAP").attr("disabled", true);
                    $("#txtIdTipoDocumento_SAP").focus();
                }else
                    if(TIPO_DOCUMENTO.CORRE_PRO_DIS === idTipoDocumento){
                        setMensaje("#mensajeVerificarNumSuministro_SAP", "SUMINISTRO ENCONTRADO, TITULAR ESTA REGISTRADO CON CORR-PRO-DIS. INGRESE UNN DNI VALIDO.", 2);
                        $("#txtIdTipoSolicitanteProblema_SAP").focus();
                    }else setMensaje("#mensajeVerificarNumSuministro_SAP", "SUMINISTRO ENCONTRADO. ", 2);
        }
    }
}

function llenarDireccion_SAP(dataCliente) {
    
    $("#txtCalle_SAP").val(dataCliente.to_ClienteDireccion.tipoVia + ' ' + dataCliente.to_ClienteDireccion.descVia);
    $("#txtNumero_SAP").val(dataCliente.to_ClienteDireccion.numero);
    $("#txtManzana_SAP").val(dataCliente.to_ClienteDireccion.manzana);
    $("#txtLote_SAP").val(dataCliente.to_ClienteDireccion.lote);
    $("#txtBarrio_SAP").val(dataCliente.to_ClienteDireccion.tipoZona + ' ' + dataCliente.to_ClienteDireccion.descZona);
    $("#txtTelefono_SAP").val(dataCliente.telefonoCliente);
    $("#txtEmail_SAP").val(dataCliente.emailCliente); 
    $("#txtNumZona_SAP").val(dataCliente.to_ClienteDireccion.numZona);
    $("#txtTipoZona_SAP").val(dataCliente.to_ClienteDireccion.tipoZona);
    $("#txtDescZona_SAP").val(dataCliente.to_ClienteDireccion.descZona);
    $("#txtNumVia_SAP").val(dataCliente.to_ClienteDireccion.numVia);
    $("#txtTipoVia_SAP").val(dataCliente.to_ClienteDireccion.tipoVia); 
    $("#txtDescVia_SAP").val(dataCliente.to_ClienteDireccion.descVia); 
    $("#txtDireccionCompleta_SAP").val(dataCliente.to_ClienteDireccion.direccionCompleta);
    $("#txtNumSuministro_SAP").attr("disabled", true);    
    $("#btnVerificarSuministro_SAP").attr("value", "OTRO");
    $("#txtIdProvincia_SAP").val(dataCliente.idProvincia);
    $("#txtDesProvincia_SAP").val(dataCliente.descripcionProvincia);
    $("#txtIdDistrito_SAP").val(dataCliente.idDistrito);
    $("#txtDesDistrito_SAP").val(dataCliente.descripcionDistrito);
    if(!flagIdProvinciaAutoseleccionado) $("#txtIdProvincia_SAP").attr("disabled", true);
    if(!flagIdDistritoAutoseleccionado) $("#txtIdDistrito_SAP").attr("disabled", true);
    adcoui("#btnAceptarDireccion_SAP", false);
}

function obtenerZonasViasISSF_SAP(){
        cargaDataAutoCompConTipo(getListaZonasSAP(), "#txtNumZona_SAP", "#txtDescZona_SAP", "#txtTipoZona_SAP", "#txtNumVia_SAP", 2, null, function() {
        obtenerZonas($("#txtIdProvincia_SAP").val(),$("#txtIdDistrito_SAP").val() ,"#txtNumZona_SAP", "#txtTipoZona_SAP", "#txtDescZona_SAP", "#txtNumVia_SAP", false);
        });
        cargaDataAutoCompConTipo(getListaViasSAP(), "#txtNumVia_SAP", "#txtDescVia_SAP", "#txtTipoVia_SAP", "#txtManzana_SAP", 2, null, function() {
            obtenerVias($("#txtIdProvincia_SAP").val(),$("#txtIdDistrito_SAP").val(), "#txtNumVia_SAP", "#txtTipoVia_SAP", "#txtDescVia_SAP", "#txtManzana_SAP", false);
        });        
}

function eventoClickSolAtePro() {

    $("#btnGuardarSolicitud_SAP").click(function(){        
        validadDatos_SAP();
    });
    $("#btnAceptarDireccion_SAP").click(function(){  
           $("#txtCalle_SAP").val($("#txtTipoVia_SAP").val()+" "+$("#txtDescVia_SAP").val());
           $("#txtBarrio_SAP").val($("#txtTipoZona_SAP").val()+" "+$("#txtDescZona_SAP").val());
           var comp = [
               { id: "#txtIdProvincia_SAP", descripcion: "PROVINCIA"}, 
               { id: "#txtIdDistrito_SAP", descripcion: "DISTRITO"}, 
               { id: "#txtNumZona_SAP", descripcion: "ZONA" }, 
               { id: "#txtNumVia_SAP", descripcion: "V&Iacute;A"}
           ];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) $("#mensaje_SAP").html("<span class='lbFracaso'>CAMPOS FALTANTES EN DIRECCION DEL SOLICITANTE: " + mensaje + "</span>");
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZona_SAP").val(), $("#txtDescZona_SAP").val(), $("#txtTipoVia_SAP").val(), $("#txtDescVia_SAP").val(), $("#txtManzana_SAP").val(), $("#txtLote_SAP").val(), $("#txtNumero_SAP").val());
            if (rptaDir.error != null) {
                $("#mensaje_SAP").html("<span class='lbFracaso'>EN DIRECCION DEL SOLICITANTE,  " + rptaDir.error + "</span>");
                $("#txtDireccionCompleta_SAP").val("");
                gotoHead();
            } else {
                if (rptaDir.dir != null) {
                    $("#mensaje_SAP").html("");
                    $("#txtDireccionCompleta_SAP").val(rptaDir.dir);
                }
            }
        }
    });
    
    $("#btnVerificarSuministro_SAP").click(function(){        
        if(flagSeEncontroSuministro){
            $("#txtNumSuministro_SAP").attr("disabled", false);
            $("#txtNumSuministro_SAP").focus();
            $("#btnVerificarSuministro_SAP").attr("value", "VERIFICAR");
            //$(".clDatosSuministroSinNombresYApellidos_SAP").attr("disabled", false);
            $(".clDatosSolicitanteTipoSolicitante_SAP").attr("disabled", false);
            $(".clDatosSolicitanteTipoDocumentoMumeroDocumento_SAP").attr("disabled", false);
            $(".clDatosSolicitanteTelefonoEmail_SAP").attr("disabled", false);
            $(".clDatosSolicitanteDireccion_SAP").attr("disabled", false);                        
            //$(".clDatosSuministroSinNombresYApellidos_SAP").val("");
            $(".clDatosSolicitanteTipoSolicitante_SAP").val("");
            $(".clDatosSolicitanteTipoDocumentoMumeroDocumento_SAP").val("");
            $(".clDatosSolicitanteTelefonoEmail_SAP").val("");
            $(".clDatosSolicitanteDireccion_SAP").val("");
            //$(".clDatosSuministroSoloNombresYApellidos_SAP").val("");
            $(".clDatosSolicitanteNombresApelllidos_SAP").val("");
            asignarValorAC("#txtIdTipoSolicitanteProblema_SAP", "#txtDesTipoSolicitanteProblema_SAP", '');
            asignarValorAC("#txtIdTipoDocumento_SAP", "#txtDesDocumento_SAP", '');
            $("#txtHHNumeroSuministro_SAP").val("");            
            $("#btnBuscarCliente_SAP").button("option", "disabled", false);
            if(!flagIdProvinciaAutoseleccionado){
                $("#txtIdProvincia_SAP").attr("disabled", false);
                asignarValorAC("#txtIdProvincia_SAP", "#txtDesProvincia_SAP", '');
            }                
            if(!flagIdDistritoAutoseleccionado){
                $("#txtIdDistrito_SAP").attr("disabled", false);
                asignarValorAC("#txtIdDistrito_SAP", "#txtDesDistrito_SAP", '');
            }                
            flagSeEncontroSuministro=false;
        }
        else verificarNumSuministro_SAP();        
    });
    
    $("#btnImprimir_SAP").click(function() {        
        $.download('imprimirSolicitudAtencionProblema.htm', 'filename=reporte&format=pdf&idCorrProblema=' + $("#txtnumSolicitud_SAP").val()/* + '&idTipoProblema=' + $("#txtIdTipoProblema_SAP").val()*/, "btnImprimir_SAP", "mensaje_SAP", "GENERANDO REPORTE", "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });
    $("#btnNuevo_SAP").click(function(){
        cargaDinamicoComercial($("#txtIdFlujoSAP_reclamos").val(),"nuevoRegistrarProblema","#divRegistrarProblema");
    });
    
    verificarCambiosAC("#txtManzana_SAP", ["#txtDireccionCompleta_SAP"]);
    verificarCambiosAC("#txtLote_SAP", ["#txtDireccionCompleta_SAP"]);
    verificarCambiosAC("#txtNumero_SAP", ["#txtDireccionCompleta_SAP"]);
}

function mostrarPlazoAtencion_SAP(tipoReclamoProblema) {
    $("#lblPlazoAtencion_SAP").html("");
    var flagTipoReclamo;
    if (tipoReclamoProblema.plazoAtencionComoProblema == -1 || tipoReclamoProblema.idTipoDiasTProblema == "-1") {// DIAS DE ATENCION NULLO O VACIO
        flagTipoReclamo = false;
        $("#btnGuardarSolicitud_SAP").button("option", "disabled", true);
        if (tipoReclamoProblema.plazoAtencionComoProblema == -1 && tipoReclamoProblema.idTipoDiasTProblema == "-1")
            setMensaje("#mensaje_SAP", "TIPO DE PROBLEMA SIN D\xCDAS DE ATENCI\xD3N Y SIN TIPO DE D\xCDA V\xC1LIDO. VERIFICAR...", 3)
        else {
            if (tipoReclamoProblema.plazoAtencionComoProblema == -1)
                setMensaje("#mensaje_SAP", "TIPO DE PROBLEMA SELECCIONADO NO TIENE D\xCDAS DE ATENCI\xD3N. VERIFICAR.", 3);
            if (tipoReclamoProblema.idTipoDiasTProblema == -1)
                setMensaje("#mensaje_SAP", "TIPO DE PROBLEMA SELECCIONADO NO TIENE TIPO DE D\xCDA V\xC1LIDO. VERIFICAR.", 3);
            $("#txtNumSuministro_SAP").attr("disabled", true);
            $("#btnVerificarSuministro_SAP").button("option", "disabled", true);
        }
        asignarValorAC("#txtIdPrioridadAtencion_SAP", "#txtDesPrioridadAtencion_SAP", "");
    }
    else {
        flagTipoReclamo = true;
        var idPrioridadAtencion = "1";
        $("#btnGuardarSolicitud_SAP").button("option", "disabled", false);        
        $("#btnVerificarSuministro_SAP").button("option", "disabled", false);
        setMensaje("#mensaje_SAP", "", 0);
        if(tipoReclamoProblema.idTipoDiasTProblema === ID_TIPO_DIAS.INMEDIATO) idPrioridadAtencion = ID_PRIORIDAD_ATENCION.MUYURGENTE; // INMEDIATO / MUY URGENTE
        if(tipoReclamoProblema.idTipoDiasTProblema === ID_TIPO_DIAS.HORAS) idPrioridadAtencion = ID_PRIORIDAD_ATENCION.URGENTE; // HORAS / URGENTE
        if(tipoReclamoProblema.idTipoDiasTProblema === ID_TIPO_DIAS.DIAS_CALENDARIO) idPrioridadAtencion = ID_PRIORIDAD_ATENCION.NORMAL; // DIAS CALENDARIO / NORMAL
        if(tipoReclamoProblema.idTipoDiasTProblema === ID_TIPO_DIAS.DIAS_HABILES) idPrioridadAtencion = ID_PRIORIDAD_ATENCION.NORMAL; // DIAS HABILES / NORMAL       
        asignarValorAC("#txtIdPrioridadAtencion_SAP", "#txtDesPrioridadAtencion_SAP", idPrioridadAtencion);
    }

    $("#lblPlazoAtencion_SAP").html(tipoReclamoProblema.plazoAtencionComoProblema + " " + tipoReclamoProblema.descTipoDiasTProblema);    
    $("#lblRequiereNumInscripcion_SAP").html(tipoReclamoProblema.flagRequiereNumInscripcion?"SI":"NO");        
    if(tipoReclamoProblema.idTipoProblemaT === TIPO_PROBLEMA.GENERAL_OPERACIONAL || tipoReclamoProblema.idTipoProblemaT === TIPO_PROBLEMA.GENERAL_COMERCIAL_NRF || tipoReclamoProblema.idTipoProblemaT === TIPO_PROBLEMA.GENERAL_COMERCIAL_RF)
        $("#lblFormato_SAP").html("06");               
    if(tipoReclamoProblema.idTipoProblemaT === TIPO_PROBLEMA.PARTICULAR_OPERACIONAL || tipoReclamoProblema.idTipoProblemaT === TIPO_PROBLEMA.PARTICULAR_COMERCIAL_NRF)
        $("#lblFormato_SAP").html("01");               
    
    return flagTipoReclamo;
}

function buscarTipoReclamoProblema_SAP(idCorrTipoReclamoProblema) {    
    //if(flagTipoReclamoOk_SAP===true){
    var data = {idCorrTipoReclamoProblema: idCorrTipoReclamoProblema};
    ajaxGeneral("buscarTipoReclamoProblema.htm", data, function() {
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            var tipoReclamoProblema = JSON.parse(data);            
            if(mostrarPlazoAtencion_SAP(tipoReclamoProblema)===true){
                //setEnabledComponentes_SAP(true);
                var flagRequiereNumInscripcion = tipoReclamoProblema.flagRequiereNumInscripcion;
                requiereNumInscripcion_SAP = flagRequiereNumInscripcion;
            }//else setEnabledComponentes_SAP(false);                        
        }, function() {
        }, function() { 
        });
    }, function() {
    }, function() {
    }, false);
    //}else setEnabledComponentes_SAP(false);
}

function validadDatos_SAP() {
    var datObligatorio = [
        /*
        {
            id: "#txtIdProblema_SAP",
            descripcion: "TIPO_DE_PROBLEMA"
        },
                {
            id: "#txtDesProblema_SAP",
            descripcion: "DESCRIPCION_DEL_PROBLEMA"
        },*/
        {
            id: "#txtIdModAtencion_SAP",
            descripcion: "MODALIDAD_DE_ATENCION"
        },
        {
            id: "#txtIdPrioridadAtencion_SAP",
            descripcion: "PRIORIDAD_DE_ATENCION"
        },
        {
            id: "#txtIdTipoSolicitanteProblema_SAP",
            descripcion: "TIPO_SOLICITANTE"
        },
        {
            id: "#txtIdTipoDocumento_SAP",
            descripcion: "TIPO_DOCUMENTO"
        },
        {
            id: "#txtApePaterno_SAP",
            descripcion: "APELLIDO_PATERNO"
        },
        {
            id: "#txtApeMaterno_SAP",
            descripcion: "APELLIDO_MATERNO"
        },
        {
            id: "#txtNombres_SAP",
            descripcion: "NOMBRE"
        },
        {
            id: "#txtNumDocumento_SAP",
            descripcion: "NUMERO_DOCUMENTO"
        },
        {
            id: "#txtNumVia_SAP",
            descripcion: "VIA"
        },
        {
            id: "#txtNumZona_SAP",
            descripcion: "ZONA"
        },
        {
            id: "#txtIdDistrito_SAP",
            descripcion: "DISTRITO"
        },
        /*{
            id: "#txtTelefono_SAP",
            descripcion: "TELEFONO"
        },*/
        {
            id: "#txtBreveDescripcionProblema_SAP",
            descripcion: "BREVE_DESCRIPCION_DEL_PROBLEMA"
        }
    ];
    var mensaje = evaluarCamposVacios(datObligatorio);
    //valida o solo numero o solo mz y lote
    if ($("#txtNumero_SAP").val() == "") {
        if ($("#txtManzana_SAP").val() == "" && $("#txtLote_SAP").val() == "") {
            mensaje = mensaje + ", NUMERO O SOLO MANZANA O LOTE";
        } else {
            if ($("#txtManzana_SAP").val() == "")
                mensaje = mensaje + ", MANZANA";
            if ($("#txtLote_SAP").val() == "")
                mensaje = mensaje + ", LOTE";
        }
    }
    //    if($("#rdoTip2_SAP").is(":checked")){
    if ($.trim($("#txtNumSuministro_SAP").val()).length == 0 && requiereNumInscripcion_SAP) {
        mensaje = "NUMERO DE SUMINISTRO" + ((mensaje == "") ? "" : ", ") + mensaje;
        if ($.trim($("#txtIdProblema_SAP").val()) == "")
            $("#txtIdProblema_SAP").focus();
        else
            $("#txtNumSuministro_SAP").focus()
        gotoHead();
    }
    //    }

    if ($("#txtIdModAtencion_SAP").val() == 3) {

        if ($.trim($("#txtEmail_SAP").val()) == "") {
            if (mensaje == "") {
                $("#txtEmail_SAP").focus();
                gotoHead();
            }
            mensaje = mensaje + ((mensaje == "") ? "" : ", ") + "E-MAIL";
        }
        else {
            if (!valida_email($("#txtEmail_SAP").val())) {
                if (mensaje == "") {
                    $("#txtEmail_SAP").focus();
                    gotoHead();
                }
                mensaje = mensaje + ((mensaje == "") ? "" : ", ") + "E-MAIL NO V&Aacute;LIDO";
            }
        }
    } else {

        if ($.trim($("#txtEmail_SAP").val()) != "") {
            if (!valida_email($("#txtEmail_SAP").val())) {
                if (mensaje == "") {
                    $("#txtEmail_SAP").focus();
                    gotoHead();
                }
                mensaje = mensaje + ((mensaje == "") ? "" : ", ") + "E-MAIL NO V&Aacute;LIDO";
            }
        }
    }
    if ($.trim(mensaje).length != 0) {
        $("#mensaje_SAP").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + " </span>");
        return;
    }

    if (flagSeEncontroSuministro === false && $.trim($("#txtNumSuministro_SAP").val()).length > 0) {
        setMensaje("#mensaje_SAP", "VERIFIQUE NUMERO DE SUMINISTRO", 3);
        gotoHead();
        return;
    }
    $("#dialog-ConfirmarRegistrarProblema").dialog("open");
}

function setEnabledComponentes_SAP(b) {
    $(".clTxt_SAP").attr("disabled", !b);    
    $(".clDatosSolicitanteNombresApelllidos_SAP").attr("disabled", true);    
    $(".clDatosSolicitanteTipoSolicitante_SAP").attr("disabled", true);
    $(".clDatosSolicitanteTipoDocumentoMumeroDocumento_SAP").attr("disabled", true);
    $(".clDatosSolicitanteTelefonoEmail_SAP").attr("disabled", true);
    $(".clDatosSolicitanteDireccion_SAP").attr("disabled", true);
    adcoui("#btnVerificarSuministro_SAP", b);
}

function verProgramaMantenimientoObras_SAP(){        
    if(!crearTabNuevo('accionProgramaMantenimientoObras','CONSULTAR PROGRAMA DE MANTENIMIENTO Y OBRAS', AREA.COORDINACION_REDES)){        
        var arr= $("a:contains('CONSULTAR PROGRAMA DE MANTENIMIENTO Y OBRAS')");
        if(arr!==undefined && arr!==null && arr.length!==0){                        
            setTimeout(function(){
                $("#btnMostrarMPMYO_MAC").click();
            },T_SMALL);
            $(arr[0]).click();
        }   
    }else {
        setTimeout(function(){ $("#btnMostrarMPMYO_MAC").click();},T_SMALL);        
    }             
}
