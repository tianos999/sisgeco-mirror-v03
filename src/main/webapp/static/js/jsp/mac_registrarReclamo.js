var tablaRecibosRR_Mac = "#listRecibosRR_Mac";
var tablaPruebasRR_Mac = "#listaPruebasReclPrue_Mac";
var listasTipoReclamoComercialRF = [];
var listasTipoReclamoComercialNRF = [];
var listasTipoReclamoRelativoVMA = [];
var existeDiaNegociacion = false;
var existeDiaInspeccion = false;
var mensajeDiaInspeccionNegociacion = "NO EXISTE FECHA DE NEGOCIACION Y/O INSPECCION, PUEDE AGREGAR EN LA OPCION MANT. DIAS DE NEGOCIACION.";
var flagTipoDesechoIndustrial = false;
var vma3 = TIPO_RECLAMO_VMA.FACTOR_AJUSTE;
var vma4 = TIPO_RECLAMO_VMA.FACTOR_AJUSTE_IMPORTE_FACTURADO;
var vma69 = TIPO_RECLAMO_VMA.COSTOS_PRUEBA_INOPINADA_ANALISIS_OTRO_GASTO;
var vma91 = TIPO_RECLAMO_VMA.VMA_RECLAMO_COMERCIAL_RELATIVO_FACTURACION;
var rf31 = ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR;
var desEstadoSuministroHabilitado = "HABILITADO";
var desEstadoSuministroDeshabilitado = "DESHABILITADO";
var flagSuministroValidoParaReclamo = true;
var flagPredioFactibleDeuda;
var idProvinciaSuministroRR_Mac;
var idDistritoSuministroRR_Mac;
var descripcionProvinciaRR_Mac;
var descripcionDistritoRR_Mac;
var listasRecibos = [];
var flagTipologiaAnteriorFueFraccionamiento = false;

function inicializar_mac_registrarReclamo(listas) {
    crearComponentesRR_Mac(listas);
    asignarEventosRR_Mac(listas);
    iniciarRR_Mac();
}
function iniciarRR_Mac() {
    adcoui("#btnRegistrarRR_Mac", false);
    adcoui("#btnDescargarRR_Mac", false);
    adcoui("#btnConsultarRR_Mac", true);
    adcoui("#btnBuscarClienteSoliRRS_Mac", false);    
    limpiarFormularioRR_Mac();    
    setMensaje("#mensajeRR_Mac", "INGRESE N\xDAMERO DE INSCRIPCI\xD3N, TIPO DE SOLICITANTE", 1);
    gotoHead();
    $("#txtNumInscripcionRR_Mac").focus();    
}
function crearComponentesRR_Mac(listas) {
    $("#btnConsultarRR_Mac").button();
    $("#btnRecargarRR_Mac").button();
    $("#btnRegistrarRR_Mac").button();
    $("#btnDescargarRR_Mac").button();
    $("#btnAceptarDirRRDOPR_Mac").button();
    $("#btnAgregarPrbReclPrue_Mac").button();
    estilizaBoton("#btnConsultarRR_Mac", BTN.BUSCAR);
    estilizaBoton("#btnRecargarRR_Mac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnRegistrarRR_Mac", BTN.GUARDAR);
    estilizaBoton("#btnDescargarRR_Mac", BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnAceptarDirRRDOPR_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnAgregarPrbReclPrue_Mac", BTN.AGREGAR);
    saltoSiguiente("#txtNombresSoliRRS_Mac", "#txtApePatSoliRRS_Mac");
    saltoSiguiente("#txtApePatSoliRRS_Mac", "#txtApeMatSoliRRS_Mac");
    saltoSiguiente("#txtApeMatSoliRRS_Mac", "#txtTelCellSoliRRS_Mac");
    saltoSiguiente("#txtTelCellSoliRRS_Mac", "#txtEmailRRS_Mac");
    //saltoSiguiente("#txtTelFijoSoliRRS_Mac", "#txtEmailRRS_Mac");
    saltoSiguiente("#txtEmailRRS_Mac", "#tPredioSuministroRR_Mac", null, null, function () {
        if (isNotVacio($("#txtEmailRRS_Mac").val())) {
            if (!valida_email($("#txtEmailRRS_Mac").val())) {
                $("#lblMsjeEmailRRS_Mac").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailRRS_Mac").focus();
                return;
            } else {
                $("#lblMsjeEmailRRS_Mac").html("");
            }
        }
    });
    saltoSiguiente("#txtRazSocialSoliRRS_Mac", "#txtTelCellSoliRRS_Mac");
    saltoSiguiente("#txtOtroTipoFiliacionSoliRR_Mac", "#txtMotivoRR_Mac");
    saltoSiguiente("#txtMotivoRR_Mac", "#txtCantCuotasRR_Mac");
    saltoSiguiente("#txtOtroTipoCalidadSoliRR_Mac", "#chk_cate_dom1RR_Mac");
    saltoSiguiente("#txtIdReclamo_RRI", "#txtIdModAtencion_RR");
    saltoSiguiente("#txtMznRRDOPR_Mac", "#txtLoteRRDOPR_Mac");
    saltoSiguiente("#txtLoteRRDOPR_Mac", "#txtNumeroRRDOPR_Mac");
    saltoSiguiente("#txtNumeroRRDOPR_Mac", "#btnAceptarDirRRDOPR_Mac");
    saltoSiguiente("#txtPruebaReclPrue_Mac", "#btnAgregarPrbReclPrue_Mac");
    saltoSiguiente("#txtFundamentoReclamo_RR", "#chkCartilla_RR");
    saltoSiguiente("#chkCartilla_RR", "#chkSolicitaContrastacion_RR");
    saltoSiguiente("#chkSolicitaContrastacion_RR", "#btnRegistrarRR_Mac");

    limitarCajaTexto("#txtFundamentoReclamo_RR", 1024);

    $("#txtDescCategoriaRR_Mac").html("");
    listas.listaTipoReclamoParticularComercialRF.sort(sortById);
    listas.listaTipoReclamoParticularComercialNRF.sort(sortById);
    cargaDataAutoComp(listas.listaTipoReclamoParticularComercialRF, "#txtIdReclamo_RRI", "#txtDesReclamo_RRI", "#txtIdModAtencion_RR", 
        function (idTipoReclamoT, idSubtipoFacturacionT) {            
            f_selecciona_tipo_reclamo_RF(idTipoReclamoT, idSubtipoFacturacionT, listas.listaTipoReclamoParticularComercialRF);            
        }, null, null, function () {                 
            limpiarDatosTipoReclamoRR_Mac();
            getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.RECLAMO, TIPO_RECLAMO.PARTICULAR_COMERCIAL_RF, "#txtIdReclamo_RRI", "#txtDesReclamo_RRI", "#txtIdModAtencion_RR",             
                function(idTipoReclamoT, idSubtipoFacturacionT) {                
                    f_selecciona_tipo_reclamo_RF(idTipoReclamoT, idSubtipoFacturacionT, listas.listaTipoReclamoParticularComercialRF);                                        
                }
            );
        }, true);
    cargaDataAutoComp(listas.listaTipoSolicitanteReclamo, "#txtIdTipoSolicitanteRR_Mac", "#txtDescTipoSolicitanteRR_Mac", "#btnConsultarRR_Mac", null, 1, '8057', null);
    cargaDataAutoComp(listas.listaTipoModalidadProblemaReclamo, "#txtIdModAtencion_RR", "#txtDesModAtencion_RR", "#txtFundamentoReclamo_RR", null, 1, '8012');
    cargaDataAutoComp(listas.listaTipoFrecuenciaServicio, "#txtIdFrecuenciaServicio_RRDA", "#txtDesFrecuenciaServicio_RRDA", "#txtIdContinuidadServicio_RRDA", null, 1, '8060');
    cargaDataAutoComp(listas.listaTipoContinuidadServicio, "#txtIdContinuidadServicio_RRDA", "#txtDesContinuidadServicio_RRDA", "#btnRegistrarRR_Mac", null, 1, '8061');
    crearDialogMensajeConfirmacion("#dialog-registrarReclamoRR_Mac", null, function () {
        registrarReclamoRR_Mac();
        $("#dialog-registrarReclamoRR_Mac").dialog("close");
    }, null, "&#191; SEGURO QUE DESEA REGISTRAR EL RECLAMO? ");
    crearDialogMensajeConfirmacion("#dialog-diaNegociacionInspeccionRR_Mac", null, function () {
        registrarReclamoRR_Mac();
        $("#dialog-diaNegociacionInspeccionRR_Mac").dialog("close");
    }, null, mensajeDiaInspeccionNegociacion + " &#191;DESEA GUARDAR DE TODAS FORMAS EL RECLAMO?");
    crearDialogMensajeConfirmacion("#dialog-nuevoRR_Mac", null, function () {
        $("#dialog-nuevoRR_Mac").dialog("close");
        recargarRegistrarReclamoRR_Mac();
        $("#txtNumInscripcionRR_Mac").focus();
    }, null, "&#191; DESEA INGRESAR UN NUEVO RECLAMO?");
    $("#tabsRegistrarReclamoRR_Mac").tabs('select', 0);
    $('#tabsRegistrarReclamoRR_Mac').tabs({disabled: [1, 2, 3, 4, 5, 6]});
    crearTablaRecibosRR_Mac();
    crearTablaPruebasRR_Mac();   
    listasTipoReclamoComercialNRF = listas.listaTipoReclamoParticularComercialNRF;
    listasTipoReclamoComercialRF = listas.listaTipoReclamoParticularComercialRF;    
    listasTipoReclamoRelativoVMA = listas.listaTipoReclamoParticularRelativoVMA;
}
function verificarDiaNegociacionInspeccion() {
    var requiereInspeccion = $("#chkSolicitaInspeccion_RR").is(":checked");
    ajaxGeneral("verificarDiaNegociacionInspeccion.htm", {
        requiereInspeccion: requiereInspeccion,
        numInscripcion: $("#txtNumInscripcionRR_Mac").val()
    }, function () {
        setMensaje("#mensajeRR_Mac", "VERIFICANDO DIA DE NEGOCIACION E INSPECCION...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            var dat = JSON.parse(data);
            existeDiaNegociacion = dat.existeDiaNegociacion;
            existeDiaInspeccion = dat.existeDiaInspeccion;
            setMensaje("#mensajeRR_Mac", mensaje, 2);
            if (!existeDiaNegociacion || !existeDiaInspeccion) {
                mensajeDiaInspeccionNegociacion = "NO EXISTE FECHA DE"
                if (!existeDiaNegociacion)
                    mensajeDiaInspeccionNegociacion = mensajeDiaInspeccionNegociacion + " NEGOCIACION";
                if (requiereInspeccion && !existeDiaInspeccion) {
                    mensajeDiaInspeccionNegociacion = mensajeDiaInspeccionNegociacion + (mensajeDiaInspeccionNegociacion.indexOf("NEGOCIACION") != -1 ? " Y DE INSPECCION" : " INSPECCION");
                }
                if (mensajeDiaInspeccionNegociacion.indexOf("NEGOCIACION") == -1 && mensajeDiaInspeccionNegociacion.indexOf("INSPECCION") == -1) {
                    $("#dialog-registrarReclamoRR_Mac").dialog("open");
                } else {
                    mensajeDiaInspeccionNegociacion = mensajeDiaInspeccionNegociacion + " &#191;DESEA GUARDAR DE TODAS FORMAS EL RECLAMO?"
                    $("#dialog-diaNegociacionInspeccionRR_Mac").dialog("open");
                    $("#dialog-diaNegociacionInspeccionRR_Mac").html("<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + mensajeDiaInspeccionNegociacion + "</span></strong></p>");
                }

            } else {
                $("#dialog-registrarReclamoRR_Mac").dialog("open");
            }

        }, function (mensaje) {
            setMensaje("#mensajeRR_Mac", mensaje, 3);
        }, function (mensaje) {
            setMensaje("#mensajeRR_Mac", mensaje, 3);
        });
    }, function (a, b, error) {
        setMensaje("#mensajeRR_Mac", error, 4);
    }, function () {
    });
}
function recargarRegistrarReclamoRR_Mac() {
    cargaDinamicoComercial($("#idFlujoRR_Mac").val(), "recargar", "#divPadreRR_Mac");
}
function asignarEventosRR_Mac(listas) {
    saltoSiguiente("#txtNumInscripcionRR_Mac", "#txtIdTipoSolicitanteRR_Mac", 'num');
    saltoSiguiente("#txtIdTipoSolicitanteRR_Mac", "#btnConsultarRR_Mac", 'num');
    $("#btnRecargarRR_Mac").click(function () {
        $("#dialog-nuevoRR_Mac").dialog("open");
    });
    $("#btnConsultarRR_Mac").click(function () {        
        buscarSuministroRR_Mac();
    });
    $("#btnRegistrarRR_Mac").click(function () {
        verificarDatosRR_Mac();
    });

    $("#btnDescargarRR_Mac").click(function () {
        var numReclamo = $("#txtHHNumReclamoRR_Mac").val();          
        // $.download('GenerarRepMacReclamo.htm', 'filename=reporte&format=pdf&idCorrReclamo=' + numReclamo, "btnDescargarRR_Mac", "mensajeRR_Mac", "GENERANDO REPORTE RECLAMO", "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");        
       
        var urlsDataInformesFacturacion = { 
            url: 'informeFaturacionByIdCorrRecfacEnReclamo.htm',              
            data: 'filename=InformeFacturacion&format=pdf&idCorrReclamo=' + numReclamo
        };
        var urlsDataRecibos = { 
            url: 'duplicadoReciboFacturacionByIdCorrRecfacEnReclamo.htm',              
            data: 'filename=DuplicadoReciboFacturacion&format=pdf&idCorrReclamo=' + numReclamo
        };
        var urlsDataFormatoReclamo = {
            url: 'GenerarRepMacReclamo.htm', 
            data: 'filename=reporte&format=pdf&idCorrReclamo=' + numReclamo
        };         

        var urlsData = [];
        urlsData.push(urlsDataInformesFacturacion);
        urlsData.push(urlsDataRecibos);
        urlsData.push(urlsDataFormatoReclamo);            
        $.downloadVarios(urlsData, "btnDescargarRR_Mac", "mensajeRR_Mac", "GENERANDO REPORTE RECLAMO", "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");        
        
    });
    $("#btnAceptarDirRRDOPR_Mac").click(function () {
        var comp = [{
                id: "#txtNumZonaRRDOPR_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaRRDOPR_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeRR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN PREDIO: " + mensaje + "</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaRRDOPR_Mac").val(), $("#txtDescZonaRRDOPR_Mac").val(), $("#txtTipoViaRRDOPR_Mac").val(),
                    $("#txtDescViaRRDOPR_Mac").val(), $("#txtMznRRDOPR_Mac").val(), $("#txtLoteRRDOPR_Mac").val(), $("#txtNumeroRRDOPR_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeRR_Mac").html("<span class='lbFracaso'>PREDIO:  " + rptaDir.error + "</span>");
                $("#txtDirRRDOPR_Mac").val("");
            } else {
                if (rptaDir.dir != null) {
                    $("#mensajeRR_Mac").html("");
                    $("#txtDirRRDOPR_Mac").val(rptaDir.dir);
                }
            }
        }
    });
    $("#chkMismaProvDistRRDOPR_Mac").change(function () {
        evaluarCambioChkPDPredRRDOPR_Mac();
    });
    $("#btnAgregarPrbReclPrue_Mac").click(function () {
        agregarPruebaRR_Mac();
    });
    $("#txtNumInscripcionRR_Mac").focus();
    
    f_selecciona_tipo_reclamo_RF = function (idTipoReclamoT, idSubtipoFacturacionT, listaTipoReclamoParticularComercialRF) {        
        if (idSubtipoFacturacionT === ID_SUBTIPO_FACTURACION.CONSUMO_MEDIDO) {
            $(".css_contrastacion").show();            
        } else {
            $("#chkSolicitaContrastacion_RR").attr("checked", false);
            $(".css_contrastacion").hide();
        }
        if (idTipoReclamoT === ID_TIPO_RECLAMO_PROBLEMA.ASIGNACION_CONSUMO) {            
            $(".css_imprimir_formatos_adicionales").show();
        }else{
            $("#chkImprimirFormatosAdicionales_RR").attr("checked", false);
            $(".css_imprimir_formatos_adicionales").hide();
        }
        
        if (idTipoReclamoT === ID_TIPO_RECLAMO_PROBLEMA.NEGATIVA_INJUSTIFICADA_FRACCIONAMIENTO) {                        
            var listaRecibos = $(tablaRecibosRR_Mac).getGridParam('data');
            var listaRecibosTieneFraccionamiento = [];            
            for (var i in listaRecibos) if(listaRecibos[i].tieneCuotaFraccionamiento == true ) listaRecibosTieneFraccionamiento.push(listaRecibos[i]);            
            $(tablaRecibosRR_Mac).clearGridData();
            $(tablaRecibosRR_Mac).setDataJQrid(listaRecibosTieneFraccionamiento);
            $(tablaPruebasRR_Mac).trigger('reloadGrid');
            flagTipologiaAnteriorFueFraccionamiento = true;
        }else{
            if (flagTipologiaAnteriorFueFraccionamiento){
                $(tablaRecibosRR_Mac).clearGridData();
                $(tablaRecibosRR_Mac).setDataJQrid(listasRecibos);
                $(tablaPruebasRR_Mac).trigger('reloadGrid');            
            }
            flagTipologiaAnteriorFueFraccionamiento = false;
        }
        //NUEVA LOGICA PARA CONSUMO ATRIBUIBLE
        if (idTipoReclamoT === rf31) { // ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR
            // CONSUMO ATRIBUIBLE NO DEBE SELECCIONAR RECIBOS
            $('#tabsRegistrarReclamoRR_Mac').tabs({disabled: [5]});
        //VERIFICAMOS CONSISTENCIA DE SUMINISTRO Y PREDIO                                     
                var idEstadoPredio = $("#txtHHIdEstadoPredioTRR_Mac").val();                
                var flagTieneDeuda = $("#txtHHFlagTieneDeudaRR_Mac").val();                
                var situacionConeAgua = $("#txtHHIdSituacionConeAguaTRR_Mac").val();                
                var situacionConeDesague = $("#txtHHIdSituacionConeDesagueTRR_Mac").val();                
                var tiempoMesesConexionAgua = $("#txtHHTiempoMesesConexionAguaRR_Mac").val();                
                var tiempoMesesConexionDesague = $("#txtHHTiempoMesesConexionDesagueRR_Mac").val();
                //CASO POTENCIAL YA VALIDADO AL BUSCAR SUMINISTRO
                if(idEstadoPredio === ID_TIPO_PREDIO.FACTIBLE || idEstadoPredio === ID_TIPO_PREDIO.ANULADO)
                    if(flagTieneDeuda==="false") setDisponerRegistroReclamo(false, "SUMINISTRO CON PREDIO EN ESTADO " + $("#txtHDesEstadoPredioTRR_Mac").html() + " SIN DEUDA (" + $("#txtHSaldoRR_Mac").html() + "). CLIENTE DEBE SOLICITAR UNA NUEVA CONEXI\xD3N.");
                    //AUN PROCESO NO TERMINADO
                    //else setDisponerRegistroReclamo(true, "SUMINISTRO CON PREDIO EN ESTADO " + $("#txtHDesEstadoPredioTRR_Mac").html() + " CON DEUDA (" + $("#txtHSaldoRR_Mac").html() + ") . CLIENTE DEBE SOLICITAR UNA NUEVA CONEXI\xD3N Y SE DEBE REGISTRAR RECLAMO.", true);
                    else setDisponerRegistroReclamo(false, "SUMINISTRO CON PREDIO EN ESTADO " + $("#txtHDesEstadoPredioTRR_Mac").html() + " CON DEUDA (" + $("#txtHSaldoRR_Mac").html() + ") . CLIENTE DEBE SOLICITAR UNA NUEVA CONEXI\xD3N (NO HAY PROCEDIMIENTO PARA FACTIBLES CON DEUDA).");
                else {
                    if(idEstadoPredio === ID_TIPO_PREDIO.REAL){
                        if((situacionConeAgua === SITUACION_CONEXION.ACTIVA) || situacionConeDesague === SITUACION_CONEXION.ACTIVA){
                            if(flagTieneDeuda==="false")setDisponerRegistroReclamo(false, "SUMINISTRO CON PREDIO EN ESTADO " + $("#txtHDesEstadoPredioTRR_Mac").html() + " SIN DEUDA (" + $("#txtHSaldoRR_Mac").html() + ")  CON CONEXI\xD3N ACTIVA. CLIENTE DEBE SOLICITAR CAMBIO DE NOMBRE.");
                            else setDisponerRegistroReclamo(true, "SUMINISTRO VALIDO PARA REGISTRAR RECLAMO POR CONSUMO ATRIBUIBLE", false);
                        }else
                            if(((situacionConeAgua.length !== 0 && situacionConeAgua === SITUACION_CONEXION.CORTADA) || situacionConeAgua.length === 0) && ((situacionConeDesague.length !== 0 && situacionConeDesague === SITUACION_CONEXION.CORTADA) || situacionConeDesague.length === 0) && flagTieneDeuda === "false")
                                if(((tiempoMesesConexionAgua.length !== 0 &&  tiempoMesesConexionAgua <= 6) || tiempoMesesConexionAgua.length === 0) && ((tiempoMesesConexionDesague.length !== 0 && tiempoMesesConexionDesague <= 6 || tiempoMesesConexionDesague.length === 0)))
                                    setDisponerRegistroReclamo(false, "SUMINISTRO SIN DEUDA, CON CONEXIONES CORTADAS Y TIEMPO MENOR A 6 MESES. CLIENTE DEBE SOLICITAR CAMBIO DE NOMBRE.");
                                else
                                    setDisponerRegistroReclamo(false, "SUMINISTRO SIN DEUDA, CON CONEXIONES CORTADAS Y TIEMPO MAYOR A 6 MESES. CLIENTE DEBE SOLICITAR NUEVA CONEXI\xD3N.");
                            else setDisponerRegistroReclamo(true, "", false);                            
                    }
                    //setDisponerRegistroReclamo(true, "");
                }
            //}
        } else {
            $('#tabsRegistrarReclamoRR_Mac').tabs({disabled: []});
            setDisponerRegistroReclamo(true, "", false);
        }
                
        mostrarPlazoAtencionRR_Mac(listaTipoReclamoParticularComercialRF, idTipoReclamoT);
        mostrarFlagRequiereInspeccionRR_Mac();
    };
    
    f_seleccion_tipo_reclamo_VMA = function (idTipoReclamoT, listaTipoReclamoParticularRelativoVMA) {
        verificarReclamoReferidoAVMA_RR_Mac(idTipoReclamoT);
        mostrarPlazoAtencionRR_Mac(listaTipoReclamoParticularRelativoVMA, idTipoReclamoT);
        mostrarFlagRequiereInspeccionRR_Mac();
    };
    buscaEscogeSuministro({
        input: '#txtNumInscripcionRR_Mac',
        //        btn:'#btnConsultarRR_Mac',
        next: '#txtIdTipoSolicitanteRR_Mac'
    });
    clickComponentes_RR(listas.listaTipoReclamoParticularComercialNRF, listas.listaTipoReclamoParticularComercialRF, listas.listaTipoReclamoParticularRelativoVMA);
    /*
    $("#chkFlagAceptaNotificadoEmailRRS_Mac").click(function () {        
        if ($("#chkFlagAceptaNotificadoEmailRRS_Mac").is(":checked")) {
            if($("#txtEmailRRS_Mac").val().trim().length === 0){
                setMensaje("#mensajeRR_Mac", "DEBE HABER UN EMAIL VALIDO PARA PODER MARCAR ESA CASILLA", 3);
                $("#txtEmailRRS_Mac").attr("checked", false);
            }
        }
    });
    */
}
function verificarDatosRR_Mac() {
    var tabSeleccionado = $("#tabsRegistrarReclamoRR_Mac").tabs("option", "selected");
    //************** RECLAMO *******************
    campos = [
        {
            id: "#txtIdReclamo_RRI",
            descripcion: "TIPO_RECLAMO"
        }, {
            id: "#txtIdModAtencion_RR",
            descripcion: "MODO_ATENCI&Oacute;N"
        }, {
            id: "#txtFundamentoReclamo_RR",
            descripcion: "FUNDAMENTO_RECLAMO"
        }
    ];
    $("#tabsRegistrarReclamoRR_Mac").tabs({selected: 0});
    var salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length != 0) {
        setMensaje("#mensajeRR_Mac", "CAMPOS FALTANTES EN RECLAMO: " + salida, 3);
        return;
    }
    $("#tabsRegistrarReclamoRR_Mac").tabs({selected: tabSeleccionado});
    //************** SOLICITANTE *******************
    var campos = [];
    campos = [
        {
            id: "#txtIdTipoDocSoliRRS_Mac",
            descripcion: "TIPO_DOCUMENTO"
        },
        {
            id: "#txtDocSoliRRS_Mac",
            descripcion: "DOCUMENTO"
        }
    ];
    $("#tabsRegistrarReclamoRR_Mac").tabs({selected: 1});
    salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length != 0) {
        setMensaje("#mensajeRR_Mac", "CAMPOS FALTANTES EN SOLICITANTE: " + salida, 3);
        return;
    }
    $("#tabsRegistrarReclamoRR_Mac").tabs({selected: tabSeleccionado});
    var tipoDoc = $("#txtIdTipoDocSoliRRS_Mac").val();
    if (tipoDoc === "2") {
        campos = [
            {
                id: "#txtRazSocialSoliRRS_Mac",
                descripcion: "RAZON SOCIAL"
            }
        ];
    } else {
        campos = [
            {
                id: "#txtNombresSoliRRS_Mac",
                descripcion: "NOMBRES"
            },
            {
                id: "#txtApePatSoliRRS_Mac",
                descripcion: "APELLIDO_PATERNO"
            },
            {
                id: "#txtApeMatSoliRRS_Mac",
                descripcion: "APELLIDO_MATERNO"
            }
        ];
    }
    var emailIsObligatorio = false;
    if ($("#txtIdModAtencion_RR").val() == 3) {
        emailIsObligatorio = true;
        campos.push({
            id: "#txtEmailRRS_Mac",
            descripcion: "CORREO_ELECTRONICO"
        });
    }
    $("#tabsRegistrarReclamoRR_Mac").tabs({selected: 1});
    salida = evaluarCamposVacios(campos);

    if ($.trim(salida).length != 0) {
        setMensaje("#mensajeRR_Mac", "CAMPOS FALTANTES EN SOLICITANTE: " + salida, 3);
        return;
    }
    
    if($("#chkFlagAceptaNotificadoEmailRRS_Mac").is(":checked")){
        console.log("2");
        if($.trim($("#txtEmailRRS_Mac").val()).length == 0){
            console.log("3");
            salida = salida + "CORREO ELECTR&Oacute;NICO VACIacute;O";
            $("#txtEmailRRS_Mac").focus();
            gotoHead();
            $("#mensajeRR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + salida + " </span>");
            return;
        }
    } 
    
    if (emailIsObligatorio || ($.trim($("#txtEmailRRS_Mac").val()).length > 0)) {
        if (!valida_email($("#txtEmailRRS_Mac").val())) {
            salida = "";
            salida = salida + "CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
            $("#txtEmailRRS_Mac").focus();
            gotoHead();
            $("#mensajeRR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + salida + " </span>");
            return;
        }
    }
    $("#tabsRegistrarReclamoRR_Mac").tabs({selected: tabSeleccionado});
    //************** DOMICILIO PROCESAL *******************
    if ($("#txtIdReclamo_RRI").val() !== TIPO_RECLAMO_VMA.SOLICITUD_DECLARACION.toString()) {
        campos = [{
                id: "#txtDirRRDOPR_Mac",
                descripcion: "DOMICILIO_PROCESAL_(LLENE_LOS_CAMPOS_NECESARIOS_Y_ACEPTE_DIRECCI&Oacute;N)"
            }];
        $("#tabsRegistrarReclamoRR_Mac").tabs({selected: 3});
        salida = evaluarCamposVacios(campos);
        if ($.trim(salida).length != 0) {
            setMensaje("#mensajeRR_Mac", "CAMPOS FALTANTES EN DOMICILIO PROCESAL: " + salida, 3);
            return;
        }
        $("#tabsRegistrarReclamoRR_Mac").tabs({selected: tabSeleccionado});
    }
//************** TIPO SOLICITANTE *******************    
    campos = [{
            id: "#txtIdTipoSolicitanteRR_Mac",
            descripcion: "SOLICITANTE"
        }]
    salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length != 0) {
        setMensaje("#mensajeRR_Mac", "CAMPOS FALTANTES: " + salida, 3);
        return;
    }
    //************** PRUEBAS *******************    
    var dataList = $(tablaPruebasRR_Mac).getGridParam('data');
    if (dataList.length === 0) {
        setMensaje("#mensajeRR_Mac", "DEBE INGRESAR AL MENOS UNA PRUEBA", 3);
        $("#tabsRegistrarReclamoRR_Mac").tabs({selected: 4});
        $("#txtPruebaReclPrue_Mac").focus();
        return;
    }
    //************** RECIBOS *******************
    if ($("#rdoRelativoFactu_RRI").is(":checked") || $("#rdoRelativoVMA_RRI").is(":checked")) {
        var idReclamo = $("#txtIdReclamo_RRI").val();
        var isRF = $("#rdoRelativoFactu_RRI").is(":checked");
        var isRVMA = $("#rdoRelativoVMA_RRI").is(":checked");
        var tieneSeleccionados = tieneElementosSeleccRR_Mac();
        //if (tieneSeleccionados == false) {
        if ((isRF === true && tieneSeleccionados === false && idReclamo !== rf31) || (isRVMA === true && (idReclamo === vma3 || idReclamo === vma4 || idReclamo === vma69 || idReclamo === vma91) && tieneSeleccionados === false)) {
            $("#tabsRegistrarReclamoRR_Mac").tabs({selected: 5});
            setMensaje("#mensajeRR_Mac", "DEBE SELECCIONAR AL MENOS UN RECIBO DE LA TABLA", 3);
            return;
        }
    }
    verificarDiaNegociacionInspeccion();
    //$("#dialog-registrarReclamoRR_Mac").dialog("open");
}
function buscarSuministroRR_Mac() {
    var numInscripcion = $("#txtNumInscripcionRR_Mac").val();
    var idTipoSolicitante = $("#txtIdTipoSolicitanteRR_Mac").val();
    //limpiarDatosRR_Mac();
    iniciarRR_Mac();
    var eval = evaluarCamposVacios([
        {
            id: "#txtNumInscripcionRR_Mac",
            descripcion: "N&Uacute;MERO_DE_INSCRIPCI&Oacute;N"
        }, {
            id: "#txtIdTipoSolicitanteRR_Mac",
            descripcion: "TIPO_SOLICITANTE"
        }
    ]);

    if (eval.length != 0) {
        setMensaje("#mensajeRR_Mac", "FALTAN CAMPOS: " + eval, 3);
        return;
    }

    busquedaSuministroRR_Mac(numInscripcion, idTipoSolicitante);
}
function limpiarDatosRR_Mac() {    
    //$(".clReclamoInformacion_RR").attr("disabled", true);
    $('#tabsRegistrarReclamoRR_Mac').tabs({
        disabled: [1, 2, 3, 4, 5, 6]
    });
    //$("#chkMismaProvDistRRDOPR_Mac").attr("checked", false);
    //evaluarCambioChkPDPredRRDOPR_Mac();
    //limpiarDatosTipoReclamoRR_Mac();
}
function busquedaSuministroRR_Mac(numInscripcion, idTipoSolicitante) {
    var dataPost = {
        numInscripcion: numInscripcion,
        idTipoSolicitante: idTipoSolicitante,
        idTipoPlataformaT: TIPO_PLATAFORMA.SISGECO
    };
    //var exito = false;
    ajaxGeneral("buscarDataSuministroReclamo.htm", dataPost, function () {
        //limpiarDatosRR_Mac();
        idProvinciaSuministroRR_Mac = null;
        idDistritoSuministroRR_Mac = null;
        descripcionProvinciaRR_Mac = null;
        descripcionDistritoRR_Mac = null;
        adcoui("#btnConsultarRR_Mac", false);
        setMensaje("#mensajeRR_Mac", "BUSCANDO SUMINISTRO...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            //exito = true;
            
            var dat = JSON.parse(data);
            var header = dat.suministroHeader;
            var miCliente = dat.cliente;
            var predioSuministro = dat.predioSuministro;
            var listaReciboFacturacion = dat.listaReciboFacturacion;
            var categorias = dat.listaCategorias;
            var categoriaSuministro = getCategoriasFromListTO(categorias);
            setMensaje("#mensajeRR_Mac", mensaje, 2);
            llenarCabeceraRR_Mac(header);
            verificarEstadoSuministroRR_Mac(header, mensaje);          
            $("#txtHHFechaHoraInicioAtencionRR_Mac").val(dat.fechaHoraInicioAtencion);
            if(flagSuministroValidoParaReclamo){
                establecerDivTitularRR_Mac(idTipoSolicitante, miCliente);
                llenartablaRecibosRR_Mac(listaReciboFacturacion);
                asignaPredioSuministro(predioSuministro);
                $("#txtHHIdDocumentoTitularSumiRR_Mac").val(miCliente.tbClientePK.idCliente);
                $("#txtDescCategoriaRR_Mac").html(categoriaSuministro);
                //$(".clReclamoInformacion_RR").attr("disabled", false);
                adcoui("#btnRegistrarRR_Mac", true);
                $('#tabsRegistrarReclamoRR_Mac').tabs({
                    disabled: false
                });                                
                asignarValorAC("#txtIdModAtencion_RR", "#txtDesModAtencion_RR", "1");
                $("#txtIdReclamo_RRI").focus();
            }
        }, function (mensaje) {
            setMensaje("#mensajeRR_Mac", mensaje, 3);
            $('#tabsRegistrarReclamoRR_Mac').tabs({
                disabled: [1, 2, 3, 4, 5, 6]//falta limpiar fichas
            });
        }, function (mensaje) {
            setMensaje("#mensajeRR_Mac", mensaje, 4);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRR_Mac", errorThrow, 4);
    }, function () {
        adcoui("#btnConsultarRR_Mac", true);
    });
}

function llenarCabeceraRR_Mac(header) {    
    $("#txtHNumInscripcionRR_Mac").html(header.numInscripcion);
    $("#txtHDescTiposervicioRR_Mac").html(header.descTipoServicio);
    $("#txtHDescTipoSolicitanteRR_Mac").html($("#txtDescTipoSolicitanteRR_Mac").val());
    $("#txtHNombreRR_Mac").html(header.descTipoDocumentoT + " - "+ header.numeroDocumento +" - "+ header.nombreCliente);
    $("#txtHCodCatRR_Mac").html(header.codCatastral);
    $("#txtHDirRR_Mac").html(header.direccionPredio);
    $("#txtHCicloRR_Mac").html(header.ciclo);
    $("#txtHNumMedidorRR_Mac").html(header.numMedidor);    
    $("#txtHCategoriaRR_Mac").html(header.cadenaCategoriasAbreviatVigente);
    $("#txtHTipoSuministroRR_Mac").html(header.descTipoSuministro);
    $("#txtHSaldoRR_Mac").html((header.saldo.toFixed(2)));    
    $("#txtHHIdEstadoPredioTRR_Mac").val(header.idEstadoPredioT);
    $("#txtHDesEstadoPredioTRR_Mac").html(header.desEstadoPredioT);    
    $("#txtHHIdSituacionConeAguaTRR_Mac").val(header.idSituacionConeAguaT);
    $("#txtHSituacionConeAguaRR_Mac").html(header.situacionConeAgua);    
    $("#txtHHIdSituacionConeDesagueTRR_Mac").val(header.idSituacionConeDesagueT);
    $("#txtHSituacionConeDesagueRR_Mac").html(header.situacionConeDesague);
    $("#txtHEstadoSuministroRR_Mac").html(header.habilitado === true ? desEstadoSuministroHabilitado:desEstadoSuministroDeshabilitado);    
    $("#txtHHFlagTieneDeudaRR_Mac").val(header.flagTieneDeuda);    
    $("#txtHFechaConeAguaRR_Mac").html(header.fechaConexionAgua);
    $("#txtHFechaConeDesagueRR_Mac").html(header.fechaConexionDesague);
    $("#txtHHTiempoMesesConexionAguaRR_Mac").val(header.tiempoMesesConexionAgua);    
    $("#txtHHTiempoMesesConexionDesagueRR_Mac").val(header.tiempoMesesConexionDesague);
    $("#txtHHIdTipoSolicitanteRR_Mac").val($("#txtIdTipoSolicitanteRR_Mac").val());
    //if(flagSuministroValidoParaReclamo) $("#mensajeRR_Mac").html($("#mensajeRR_Mac").html() + (header.habilitado === false ? "<span class=\u0027lbFracaso\u0027>" + " PERO SE ENCUENTRA DESHABILITADO. SOLO SE PODR\xC1 REGISTRAR TIPOLOG\xCDA N\xB0 31." + "</span>" : ""));    
    flagTipoDesechoIndustrial = header.flagTipoDesechoIndustrial;
    
    
}
function clickComponentes_RR(listaTipoReclamoParticularComercialNRF, listaTipoReclamoParticularComercialRF, listaTipoReclamoParticularRelativoVMA) {
    $("#rdoRelativoFactu_RRI").click(function () {        
        if ($("#rdoRelativoFactu_RRI").is(":checked")) {
            $("#btnRegistrarRR_Mac").button("option", "disabled", false);
            setMensaje("#mensajeRR_Mac", "", 0);
            cargaDataAutoComp(listaTipoReclamoParticularComercialRF, "#txtIdReclamo_RRI", "#txtDesReclamo_RRI", "#txtIdModAtencion_RR", 
            function (idTipoReclamoT, idSubtipoFacturacionT) {                
                f_selecciona_tipo_reclamo_RF(idTipoReclamoT, idSubtipoFacturacionT, listaTipoReclamoParticularComercialRF);
                /*if (idSubtipoFacturacionT === ID_SUBTIPO_FACTURACION.CONSUMO_MEDIDO) {
                    $(".css_contrastacion").show();
                } else {
                    $("#chkRequiereContrastacion_RR").attr("checked", false);
                    $(".css_contrastacion").hide();
                }
                mostrarPlazoAtencionRR_Mac(listaTipoReclamoParticularComercialRF, idTipoReclamoT);
                mostrarFlagRequiereInspeccionRR_Mac();*/               
            }, null, null, function () {                
                limpiarDatosTipoReclamoRR_Mac();
                getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.RECLAMO, TIPO_RECLAMO.PARTICULAR_COMERCIAL_RF, "#txtIdReclamo_RRI", "#txtDesReclamo_RRI", "#txtIdModAtencion_RR",
                    function(idTipoReclamoT, idSubtipoFacturacionT) {                        
                        f_selecciona_tipo_reclamo_RF(idTipoReclamoT, idSubtipoFacturacionT, listaTipoReclamoParticularComercialRF);
                        /*if (idSubtipoFacturacionT === ID_SUBTIPO_FACTURACION.CONSUMO_MEDIDO) {
                            $(".css_contrastacion").show();
                        } else {
                            $("#chkRequiereContrastacion_RR").attr("checked", false);
                            $(".css_contrastacion").hide();
                        }
                        mostrarPlazoAtencionRR_Mac(listaTipoReclamoParticularComercialRF, idTipoReclamoT);
                        mostrarFlagRequiereInspeccionRR_Mac();*/
                    }
                );
            }, true);
            /*
            $("#listaRecibos_RR_Mac").show();
            $("#txtIdReclamo_RRI").val("");
            $("#txtDesReclamo_RRI").val("");
            $("#lblPlazoAtencion_RR").html("");
            $("#lblInspeccion_RR").html("");
            $("#txtIdReclamo_RRI").focus();
            mdch("#chkCartilla_RR", false);
            $(".css_entregaCartilla_RR").show();            
            */
            limpiarDatosTipoReclamoRR_Mac();
        }
    });
    /*NO DISPONIBLE
    $("#rdoNoRelativoFactu_RRI").click(function () {        
        $(".css_contrastacion").hide();
        $("#chkSolicitaContrastacion_RR").attr("checked", false);
        cargaDataAutoComp(listaTipoReclamoParticularComercialNRF, "#txtIdReclamo_RRI", "#txtDesReclamo_RRI", null, function (idTipoReclamoT) {
            mostrarPlazoAtencionRR_Mac(listaTipoReclamoParticularComercialNRF, idTipoReclamoT);
            mostrarFlagRequiereInspeccionRR_Mac();
        });        
        $("#listaRecibos_RR_Mac").hide();
        $("#txtIdReclamo_RRI").val("");
        $("#txtDesReclamo_RRI").val("");
        $("#lblPlazoAtencion_RR").html("");
        $("#lblInspeccion_RR").html("");
        $("#txtIdReclamo_RRI").focus();
    });
    */
    $("#rdoRelativoVMA_RRI").click(function () {
        if ($("#rdoRelativoVMA_RRI").is(":checked")) {
            $("#btnRegistrarRR_Mac").button("option", "disabled", false);
            setMensaje("#mensajeRR_Mac", "", 0);
            cargaDataAutoComp(listaTipoReclamoParticularRelativoVMA, "#txtIdReclamo_RRI", "#txtDesReclamo_RRI", "#txtIdModAtencion_RR", 
            function (idTipoReclamoT) {
                f_seleccion_tipo_reclamo_VMA(idTipoReclamoT, listaTipoReclamoParticularRelativoVMA);
                /*verificarReclamoReferidoAVMA_RR_Mac(idTipoReclamoT);
                mostrarPlazoAtencionRR_Mac(listaTipoReclamoParticularRelativoVMA, idTipoReclamoT);
                mostrarFlagRequiereInspeccionRR_Mac();*/
            }, null, null, function () {
                limpiarDatosTipoReclamoRR_Mac();
                getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.RECLAMO, TIPO_RECLAMO.PARTICULAR_RELATIVO_VMA, "#txtIdReclamo_RRI", "#txtDesReclamo_RRI", "#txtIdModAtencion_RR", 
                function(idTipoReclamoT) {
                        f_seleccion_tipo_reclamo_VMA(idTipoReclamoT, listaTipoReclamoParticularRelativoVMA);
                        /*verificarReclamoReferidoAVMA_RR_Mac(idTipoReclamoT);
                        mostrarPlazoAtencionRR_Mac(listaTipoReclamoParticularRelativoVMA, idTipoReclamoT);
                        mostrarFlagRequiereInspeccionRR_Mac();*/
                    }
                );
            });
            /*
            $("#listaRecibos_RR_Mac").show();
            $("#txtIdReclamo_RRI").val("");
            $("#txtDesReclamo_RRI").val("");
            $("#txtIdReclamo_RRI").focus();
            $("#lblPlazoAtencion_RR").html("");
            $("#lblInspeccion_RR").html("");
            mdch("#chkSolicitaContrastacion_RR", false);
            $(".css_contrastacion").hide();
            mdch("#chkCartilla_RR", false);
            $(".css_entregaCartilla_RR").show();
            */
            limpiarDatosTipoReclamoRR_Mac();
        }
    });

}
/*YA NO USADO
function recargarListaTipoReclamo_RRI() {    
    var url = "buscarListaTipoReclamoComercial.htm";
    var chkPart = valch("#rdoRelativoFactu_RRI");
    var chkPart1 = valch("#rdoNoRelativoFactu_RRI");
    var chkPart2 = valch("#rdoRelativoVMA_RRI");
    var tipoReclamoSeleccionado = 0;
    if (chkPart === true) {
        tipoReclamoSeleccionado = 1;
    } else
    if (chkPart1 === true) {
        tipoReclamoSeleccionado = 2;
    } else
    if (chkPart2 === true) {
        tipoReclamoSeleccionado = 4;
    }

    var miDataEnviar = {
        tipoReclamoSelect: tipoReclamoSeleccionado
    };
    ajaxGeneral(url, miDataEnviar, function () {
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            var lista = JSON.parse(data);
            lista.sort(sortById);
            cargaDataAutoComp(lista, "#txtIdReclamo_RRI", "#txtDesReclamo_RRI", "#txtIdModAtencion_RR", function (e) {                
                mostrarPlazoAtencionRR_Mac(lista, e);
                mostrarFlagRequiereInspeccionRR_Mac();
            }, null, null, recargarListaTipoReclamo_RRI);
        }, function () {

        }, function () {

        });
    }, function () {
    }, function () {

    }, false);
}
*/

function mostrarPlazoAtencionRR_Mac(lista, id) {    
    $("#lblPlazoAtencion_RR").html("");
    for (var i in lista) {
        if (lista[i].id == id) {
            $("#lblPlazoAtencion_RR").html(lista[i].plazoAtencionComoReclamo + " " + lista[i].descTipoDiasTReclamo);
            return;
        }
    }
}

function establecerDivTitularRR_Mac(idTipoSolicitante, cliente) {
    if (idTipoSolicitante == 1 && cliente != null) {
        var tipoDoc = cliente.tbClientePK.idTipoDocumentoT;
        var numDoc = cliente.tbClientePK.idCliente;
        verificarTipoDocCliente(tipoDoc, "#txtDocSoliRRS_Mac", ".trPersonaSoliRRS_Mac", ".trInstitucionSoliRRS_Mac");
        asignarValorAC("#txtIdTipoDocSoliRRS_Mac", "#txtDescTipoDocSoliRRS_Mac", tipoDoc);
        $("#txtDocSoliRRS_Mac").val(numDoc);
        llenarDatosClienteRR_Mac(cliente, tipoDoc);
        $(".clDocCliSoliISS_RRS_Mac").attr("disabled", true);
        $(".clDatCliSoliISS_RRS_Mac").attr("disabled", true);
        $(".clDatCliModificarSoliISS_RRS_Mac").attr("disabled", false);
        $("#txtNumInscripcionRR_Mac").focus();
        $(".clDatSolTelEmaRRS_Mac").attr("disabled", false); // para que siemrpe se pueda llenar telefonoy email
    } else {
        $(".clDocCliSoliISS_RRS_Mac").attr("disabled", false);
        adcoui("#btnBuscarClienteSoliRRS_Mac", true);
        $("#txtIdTipoDocSoliRRS_Mac").focus();
    }    
}
function llenarDatosClienteRR_Mac(cliente, tipoDoc) {
    $("#txtTelCellSoliRRS_Mac").val(cliente.celularCliente);
    $("#txtTelFijoSoliRRS_Mac").val(cliente.telefonoCliente);
    $("#txtEmailRRS_Mac").val(cliente.emailCliente);
    if (tipoDoc == "2") {
        $("#txtRazSocialSoliRRS_Mac").val(cliente.nombreCliente);
        $("#txtRazSocialSoliRRS_Mac").focus();
    }
    else {
        $("#txtNombresSoliRRS_Mac").val(cliente.nombreCliente);
        $("#txtApePatSoliRRS_Mac").val(cliente.apellidoPaterno);
        $("#txtApeMatSoliRRS_Mac").val(cliente.apellidoMaterno);
    }    
    $(".clDatSolTelEmaRRS_Mac").attr("disabled", false); // para que siemrpe se pueda llenar telefonoy email
}
function asignaPredioSuministro(predioSuministro) {

    $("#txtIdProvinciaRRDP_Mac").val(predioSuministro.idProvincia);
    $("#txtDescProvinciaRRDP_Mac").val(predioSuministro.descripcionProvincia);
    $("#txtIdDistritoRRDP_Mac").val(predioSuministro.idDistrito);
    $("#txtDescDistritoRRDP_Mac").val(predioSuministro.descripcionDistrito);
    $("#txtMznRRDP_Mac").val(predioSuministro.manzana);
    $("#txtLoteRRDP_Mac").val(predioSuministro.loteD);
    $("#txtNumZonaRRDP_Mac").val(predioSuministro.numZona);
    $("#txtTipoZonaRRDP_Mac").val(predioSuministro.idTipoZonaT);
    $("#txtDescZonaRRDP_Mac").val(predioSuministro.descripcionZona);
    $("#txtNumeroRRDP_Mac").val(predioSuministro.numeroMunicipal == 'S/N' ? "0" : predioSuministro.numeroMunicipal);
    $("#txtNumViaRRDP_Mac").val(predioSuministro.numVia);
    $("#txtTipoViaRRDP_Mac").val(predioSuministro.idTipoViaT);
    $("#txtDescViaRRDP_Mac").val(predioSuministro.descripcionVia);
    $("#txtDirRRDP_Mac").val(predioSuministro.direccion);
    //Domicilio Procesal
    idProvinciaSuministroRR_Mac = predioSuministro.idProvincia;
    idDistritoSuministroRR_Mac = predioSuministro.idDistrito;
    descripcionProvinciaRR_Mac = predioSuministro.descripcionProvincia;
    descripcionDistritoRR_Mac = predioSuministro.descripcionDistrito;
    $("#txtIdProvinciaRRDOPR_Mac").val(idProvinciaSuministroRR_Mac);
    $("#txtDescProvinciaRRDOPR_Mac").val(descripcionProvinciaRR_Mac);
    $("#txtIdDistritoRRDOPR_Mac").val(idDistritoSuministroRR_Mac);
    $("#txtDescDistritoRRDOPR_Mac").val(descripcionDistritoRR_Mac);
    var idProvincia = $("#txtIdProvinciaRRDOPR_Mac").val();
    var idDistrito = $("#txtIdDistritoRRDOPR_Mac").val();

    obtenerDistritos(idProvincia, '0', "#txtIdDistritoRRDOPR_Mac", "#txtDescDistritoRRDOPR_Mac", "#txtNumZonaRRDOPR_Mac",
            function (idDistrito) {
                obtenerZonas(idProvincia, idDistrito, "#txtNumZonaRRDOPR_Mac", "#txtTipoZonaRRDOPR_Mac", "#txtDescZonaRRDOPR_Mac", "#txtNumViaRRDOPR_Mac");
                obtenerVias(idProvincia, idDistrito, "#txtNumViaRRDOPR_Mac", "#txtTipoViaRRDOPR_Mac", "#txtDescViaRRDOPR_Mac", "#txtMznRRDOPR_Mac");
            }
    );
}
function registrarReclamoRR_Mac() {
    console.log("registrarReclamoRR_Mac");
    var dataPost = obtenerDataAEnviarRR_Mac();
    ajaxGeneral("registrarReclamo.htm", dataPost, function () {
        setMensaje("#mensajeRR_Mac", "REGISTRANDO RECLAMO...", 1);
        adcoui("#btnRecargarRR_Mac", false);
        adcoui("#btnRegistrarRR_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            setMensaje("#mensajeRR_Mac", mensaje, 2);
            $("#txtHNumReclamoRR_Mac").html(data);
            $("#txtHHNumReclamoRR_Mac").val(data);
            adcoui("#btnDescargarRR_Mac", true);
        }, function (mensaje) {
            setMensaje("#mensajeRR_Mac", mensaje, 3);
            adcoui("#btnRegistrarRR_Mac", true);
        }, function (mensaje) {
            setMensaje("#mensajeRR_Mac", mensaje, 3);
            adcoui("#btnRegistrarRR_Mac", true);
        });
    }, function (a, b, error) {
        setMensaje("#mensajeRR_Mac", error, 4);
        adcoui("#btnRegistrarRR_Mac", true);
    }, function () {
        adcoui("#btnRecargarRR_Mac", true);
    });
}

function mostrarFlagRequiereInspeccionRR_Mac() {
    $("#lblInspeccion_RR").html("");
    if (requiereInspeccionRR_Mac() === null) {
        $("#lblInspeccion_RR").html("OPCIONAL");
        $("#chkSolicitaInspeccion_RR").attr("checked", false);
        $(".css_inspeccion").show();
    } else {        
        if (requiereInspeccionRR_Mac()) {
            $("#lblInspeccion_RR").html("S&Iacute");
            $("#chkSolicitaInspeccion_RR").attr("checked", true);
        }
        else {
            $("#lblInspeccion_RR").html("NO");
            $("#chkSolicitaInspeccion_RR").attr("checked", false);            
        }
        $(".css_inspeccion").hide();
    }
}

function requiereInspeccionRR_Mac() {
    var ri= $("#rdoRelativoFactu_RRI").is(":checked") ?
            flagRequiereInspeccion($("#txtIdReclamo_RRI").val(), listasTipoReclamoComercialRF) :
            $("#rdoRelativoVMA_RRI").is(":checked") ?
            flagRequiereInspeccion($("#txtIdReclamo_RRI").val(), listasTipoReclamoRelativoVMA) :
            flagRequiereInspeccion($("#txtIdReclamo_RRI").val(), listasTipoReclamoComercialNRF);
    return ri;
}
function getReclamoRelativoFacturacionRR_Mac() {
    if ($("#rdoRelativoFactu_RRI").is(":checked")) {
        return true;
    }
    return false;
}
function obtenerDataAEnviarRR_Mac() {

    var tipoDoc = $("#txtIdTipoDocSoliRRS_Mac").val();
    var dataListCompleta = $(tablaPruebasRR_Mac).getGridParam('data');
    var dataList = [];
    for (var i in dataListCompleta) {
        var miObjetoPrueba = {};
        miObjetoPrueba.descripcion = dataListCompleta[i].descripcion
        dataList.push(miObjetoPrueba);
    }
    var listaRecibosFactu = $(tablaRecibosRR_Mac).getGridParam('data');
    var recibosSelecc = [];
    var idReclamo = $("#txtIdReclamo_RRI").val();
    if ($("#rdoRelativoFactu_RRI").is(":checked") || ($("#rdoRelativoVMA_RRI").is(":checked") && (idReclamo === vma3 || idReclamo === vma4 || idReclamo === vma69 || idReclamo === vma91))) {
        for (var j in listaRecibosFactu) {
            if (listaRecibosFactu[j].sel == "SI") {
                var miObjetoRecibo = {};
                miObjetoRecibo.id = listaRecibosFactu[j].id;
                miObjetoRecibo.reciboPreferencia = listaRecibosFactu[j].reciboPreferencia;
                miObjetoRecibo.reciboFact = listaRecibosFactu[j].reciboFact;
                miObjetoRecibo.reciboNota = listaRecibosFactu[j].reciboNota;
                miObjetoRecibo.estado = listaRecibosFactu[j].estado;
                miObjetoRecibo.idEstadoReciboT = listaRecibosFactu[j].idEstadoReciboT;
                miObjetoRecibo.periodoFact = listaRecibosFactu[j].periodoFact;
                miObjetoRecibo.fechaVencimiento = listaRecibosFactu[j].fechaVencimiento;
                miObjetoRecibo.montoTotal = listaRecibosFactu[j].montoTotal;
                miObjetoRecibo.volumenFacturado = listaRecibosFactu[j].volumenFacturado;
                recibosSelecc.push(miObjetoRecibo);
            }
        }
    }    
    var requiereDomicilioProcesal = isNotVacio($("#txtDirRRDOPR_Mac").val());//En caso no se registra el domicilio procesal es igual a la direccion del predio para el caso REFERIDO A VMA
    var dataToJSON = {
        idTipoPlataformaT: TIPO_PLATAFORMA.SISGECO,
        idCorrTipoReclamoProblema: $("#txtIdReclamo_RRI").val(),
        flagSolicitaContrastacion: $("#chkSolicitaContrastacion_RR").is(":checked"),
        flagEntregaCartilla: $("#chkCartilla_RR").is(":checked"),
        flagSolicitaInspeccion: $("#chkSolicitaInspeccion_RR").is(":checked"),
        flagImprimirFormatosAdicionales: $("#chkImprimirFormatosAdicionales_RR").is(":checked"),
        fundamentoReclamo: esn($("#txtFundamentoReclamo_RR").val()),
        idDocumentoIdentidadTitular: $("#txtHHIdDocumentoTitularSumiRR_Mac").val(),
        idTipoSolicitanteReclamo: $("#txtHHIdTipoSolicitanteRR_Mac").val(),
        numInscripcion: $("#txtHNumInscripcionRR_Mac").html(),
        idModalidadProblemaReclamo:$("#txtIdModAtencion_RR").val(),
        objSolicitante: JSON.stringify({
            numInscripcion: $("#txtHNumInscripcionRR_Mac").html(),
            idCliente: $("#txtDocSoliRRS_Mac").val(),
            idTipoDocumentoT: $("#txtIdTipoDocSoliRRS_Mac").val(),
            apellidoPaterno: esn($("#txtApePatSoliRRS_Mac").val()),
            apellidoMaterno: esn($("#txtApeMatSoliRRS_Mac").val()),
            nombreCliente: tipoDoc == 2 ? esn($("#txtRazSocialSoliRRS_Mac").val()) : esn($("#txtNombresSoliRRS_Mac").val()),
            razon_social: tipoDoc == 2 ? esn($("#txtRazSocialSoliRRS_Mac").val()) : null,
            emailCliente: esn($("#txtEmailRRS_Mac").val(), true),
            telefonoCliente: esn($("#txtTelCellSoliRRS_Mac").val()),
            celularCliente: esn($("#txtTelCellSoliRRS_Mac").val()),
            id_provincia: $("#txtIdProvinciaRRDP_Mac").val(),
            id_distrito: $("#txtIdDistritoRRDP_Mac").val(),
            via: ($("#txtTipoViaRRDP_Mac").val() + " " + $("#txtDescViaRRDP_Mac").val()),
            zona: ($("#txtTipoZonaRRDP_Mac").val() + " " + $("#txtDescZonaRRDP_Mac").val()),
            manzana: esn($("#txtMznRRDP_Mac").val()),
            lote: esn($("#txtLoteRRDP_Mac").val()),
            numero: esn($("#txtNumeroRRDP_Mac").val()),
            id_provincia_procesal: requiereDomicilioProcesal ? $("#txtIdProvinciaRRDOPR_Mac").val() : $("#txtIdProvinciaRRDP_Mac").val(),
            id_distrito_procesal: requiereDomicilioProcesal ? $("#txtIdDistritoRRDOPR_Mac").val() : $("#txtIdDistritoRRDP_Mac").val(),
            via_procesal: requiereDomicilioProcesal ? ($("#txtTipoViaRRDOPR_Mac").val() + " " + $("#txtDescViaRRDOPR_Mac").val()) : ($("#txtTipoViaRRDP_Mac").val() + " " + $("#txtDescViaRRDP_Mac").val()),
            zona_procesal: requiereDomicilioProcesal ? ($("#txtTipoZonaRRDOPR_Mac").val() + " " + $("#txtDescZonaRRDOPR_Mac").val()) : ($("#txtTipoZonaRRDP_Mac").val() + " " + $("#txtDescZonaRRDP_Mac").val()),
            manzana_procesal: requiereDomicilioProcesal ? esn($("#txtMznRRDOPR_Mac").val()) : esn($("#txtMznRRDP_Mac").val()),
            lote_procesal: requiereDomicilioProcesal ? esn($("#txtLoteRRDOPR_Mac").val()) : esn($("#txtLoteRRDP_Mac").val()),
            numero_procesal: requiereDomicilioProcesal ? esn($("#txtNumeroRRDOPR_Mac").val()) : esn($("#txtNumeroRRDP_Mac").val()),
            direccion_procesal: requiereDomicilioProcesal ? esn($("#txtDirRRDOPR_Mac").val()) : esn($("#txtDirRRDP_Mac").val()),
            email_procesal: esn($("#txtEmailRRS_Mac").val(), true),
            celular_procesal: esn($("#txtTelCellSoliRRS_Mac").val()),
            idTipoSolicitanteReclamoT: $("#txtHHIdTipoSolicitanteRR_Mac").val(),
            direccionPredio: $("#txtDirRRDP_Mac").val(),
            titularSuministro: esn($("#txtHNombreRR_Mac").html())
        }),
        pruebas: JSON.stringify(dataList),
        recibosSele: JSON.stringify(recibosSelecc),
        idTipoFrecuenciaServicio: $("#txtIdFrecuenciaServicio_RRDA").val(),
        idTipoContinuidadServicio: $("#txtIdContinuidadServicio_RRDA").val(),
        flagPredioFactibleDeuda: flagPredioFactibleDeuda,
        flagAceptaNotificadoEmail: $("#chkFlagAceptaNotificadoEmailRRS_Mac").is(":checked"),
        fechaHoraInicioAtencion: $("#txtHHFechaHoraInicioAtencionRR_Mac").val()
    };    
    return dataToJSON;
}
function tieneElementosSeleccRR_Mac() {
    var data = $(tablaRecibosRR_Mac).getGridParam('data');
    var array = [];
    for (var i in data) {        
        if (data[i].sel == "SI") {
            array.push(data[i].id);
        }
    }
    if (array.length > 0) {
        return true;
    }
    else {
        return false;
    }
}
//flagRequiereInspeccion A SISGECO.JS
function llenartablaRecibosRR_Mac(recibos) {
    for (var i in recibos) {
        if (recibos[i].reciboPreferencia == "1") {//rf
            recibos[i].id = recibos[i].idCorrRecFac;
            recibos[i].montoTotal = Number(recibos[i].montoTotal).toFixed(2);
            recibos[i].montoPendiente = Number(recibos[i].montoPendiente).toFixed(2);
            recibos[i].reciboFact = recibos[i].codigoRecibo;
            recibos[i].reciboNota = "";
        } else if (recibos[i].reciboPreferencia == "3") { //nota
            recibos[i].id = recibos[i].idCorrNota;
            recibos[i].montoTotal = Number(recibos[i].montoTotalNota).toFixed(2);
            recibos[i].montoPendiente = Number(recibos[i].montoPendienteNota).toFixed(2);
            recibos[i].reciboFact = recibos[i].codigoRecibo;
            recibos[i].reciboNota = recibos[i].codigoNota;
        }
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].periodoFact = recibos[i].anioFacturacion + "-" + (recibos[i].mesFacturacion < 10 ? "0" + recibos[i].mesFacturacion : recibos[i].mesFacturacion);
        recibos[i].tieneCuotaFraccionamiento = recibos[i].flagTieneCuotaFraccionamiento;
        recibos[i].sel = "NO";
    }
    var cant = recibos.length - 1;
    listasRecibos = recibos;
    $(tablaRecibosRR_Mac).setDataJQrid(recibos);
    $(tablaRecibosRR_Mac).setSelection(cant, true);
}
function actualizarMontoRR_Mac() {
    var montoTotal = 0.00;
    var listaRecibos = $(tablaRecibosRR_Mac).getGridParam('data');
    var cantSel = 0;

    for (var i in listaRecibos) {
        if (listaRecibos[i].sel == "SI") {
            montoTotal = parseFloat(montoTotal) + parseFloat(listaRecibos[i].montoTotal);
            cantSel++;
        }
    }
    montoTotal = Number(montoTotal).toFixed(2);
    $("#txtMontoAReclamarRR_Mac").html(montoTotal);
    $("#txtMontoAConvenirTRR_Mac").html(montoTotal);
    $("#txtCantRecibosRR_Mac").html(cantSel);
}
function evaluarCambioChkPDPredRRDOPR_Mac() {
    if ($("#chkMismaProvDistRRDOPR_Mac").is(":checked")) {
        $(".clDirDomicilioProcesalRRDOPR_Mac").attr("disabled", true);
        $("#txtIdDistritoRRDOPR_Mac").val($("#txtIdDistritoRRDP_Mac").val());
        $("#txtDescDistritoRRDOPR_Mac").val($("#txtDescDistritoRRDP_Mac").val());
        $("#txtNumZonaRRDOPR_Mac").val($("#txtNumZonaRRDP_Mac").val());
        $("#txtTipoZonaRRDOPR_Mac").val($("#txtTipoZonaRRDP_Mac").val());
        $("#txtDescZonaRRDOPR_Mac").val($("#txtDescZonaRRDP_Mac").val());
        $("#txtNumViaRRDOPR_Mac").val($("#txtNumViaRRDP_Mac").val());
        $("#txtTipoViaRRDOPR_Mac").val($("#txtTipoViaRRDP_Mac").val());
        $("#txtDescViaRRDOPR_Mac").val($("#txtDescViaRRDP_Mac").val());
        $("#txtMznRRDOPR_Mac").val($("#txtMznRRDP_Mac").val());
        $("#txtLoteRRDOPR_Mac").val($("#txtLoteRRDP_Mac").val());
        $("#txtNumeroRRDOPR_Mac").val($("#txtNumeroRRDP_Mac").val());
        $("#txtDirRRDOPR_Mac").val($("#txtDirRRDP_Mac").val());
        $("#btnAceptarDirRRDOPR_Mac").button("option", "disabled", true);
    } else {
        $(".clDirDomicilioProcesalRRDOPR_Mac").attr("disabled", false);
        $(".clDirDomicilioProcesalRRDOPR_Mac").val("");
        $("#btnAceptarDirRRDOPR_Mac").button("option", "disabled", false);
        $("#txtIdProvinciaRRDOPR_Mac").val(idProvinciaSuministroRR_Mac);
        $("#txtDescProvinciaRRDOPR_Mac").val(descripcionProvinciaRR_Mac);
        $("#txtIdDistritoRRDOPR_Mac").focus();
    }
}
function agregarPruebaRR_Mac() {
    var prueba = $("#txtPruebaReclPrue_Mac").val();
    if (prueba.length == 0) {
        setMensaje("#mensajeRR_Mac", "INGRESE PRUEBA", 3);
        $("#txtPruebaReclPrue_Mac").focus();
        return;
    }

    var data = $(tablaPruebasRR_Mac).getGridParam('data');
    var nextIndex = 1 + data.length;
    var btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delPruebaRR_Mac(" + nextIndex + ")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id: nextIndex,
        descripcion: prueba.toUpperCase(),
        eliminar: btnEliminar
    }
    data.push(obj);
    $(tablaPruebasRR_Mac).setDataJQrid(data);
    $("#txtPruebaReclPrue_Mac").val("");
    $("#txtPruebaReclPrue_Mac").focus();
}
function delPruebaRR_Mac(id) {
    $(tablaPruebasRR_Mac).delRowData(id);
    $(tablaPruebasRR_Mac).trigger('reloadGrid');
    $("#txtPruebaReclPrue_Mac").focus();
}
function crearTablaPruebasRR_Mac() {
    jQuery(tablaPruebasRR_Mac).jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        rownumbers: true,
        width: 650,
        rowNum: 5,
        rowList: [5, 10],
        caption: "LISTA DE PRUEBAS",
        colNames: ['Numero', 'Descripcion', 'Eliminar'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 2,
                sorttype: "int",
                align: 'center',
                hidden: true
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 20,
                align: 'left'
            },
            {
                name: 'eliminar',
                index: 'eliminar',
                width: 2,
                align: 'center'
            }
        ],
        pager: "#plistaPruebasReclPrue_Mac",
        viewrecords: true
    });
}

function crearTablaRecibosRR_Mac() {
    var c = ['id', 'preferencia', 'Recibo Fact.', 'Nota', 'Cuota Fracc.', 'Estado', 'Periodo', 'Fecha Venc.', 'Monto', 'Monto Pend.', 'VolumenFacturado', '&iquest;Select?'];
    var cm = [
        { name: 'id', index: 'id', width: 100, align: 'center', sortable: false, hidden: true, key: true },
        { name: 'reciboPreferencia', index: 'reciboPreferencia', width: 100, align: 'center', sortable: false, hidden: true, key: true }, 
        { name: 'reciboFact', index: 'reciboFact', width: 150, align: 'center', sortable: false }, 
        { name: 'reciboNota', index: 'reciboNota', width: 100, align: 'center', sortable: false, hidden: true }, // NO SE VA A MOSTRAR EN LA TABLA POR QUE SOLO ENTRAN LOS RECIBOS DE FACTURACION  NO PAGAGADOS
        { name: 'tieneCuotaFraccionamiento', index: 'tieneCuotaFraccionamiento', width: 100, align: 'center', sortable: false, hidden: true },
        { name: 'estado', index: 'estado', width: 150, /*90*/ align: 'center', sortable: false },
        { name: 'periodoFact', index: 'periodoFact', width: 100, /*60*/ align: 'center', sortable: false },
        { name: 'fechaVencimiento', index: 'fechaVencimiento', width: 100, /*70*/ align: 'center', sortable: false },
        { name: 'montoTotal', index: 'montoTotal', width: 90, align: 'right', sortable: false },
        { name: 'montoPendiente', index: 'montoPendiente', width: 80, align: 'right', sortable: false, hidden: true }, // NO SE VA A MOSTRAR EN LA TABLA POR QUE SOLO ENTRAN LOS RECIBOS DE FACTURACION  NO PAGAGADOS
        { name: 'volumenFacturado', index: 'volumenFacturado', width: 80, align: 'right', sortable: false, hidden: true },        
        { name: 'sel', index: 'sel', width: 50, align: 'center', editable: true, sortable: false, edittype: "checkbox",
            editoptions: {
                value: "SI:NO",
                dataEvents: [dataEventsChkJqgrid(tablaRecibosRR_Mac, {
                        'id': '0',
                        'reciboPreferencia': '',
                        'reciboFact': '',
                        'reciboNota': '',
                        'estado': '',
                        'periodoFact': '',
                        'fechaVencimiento': '',
                        'montoTotal': '',
                        'montoPendiente': '',
                        'volumenFacturado': '',
                        'sel': ''
                    }, function () {
                        actualizarMontoRR_Mac();
                    })]
            }
        }];
    var data = [];
    var lastSel;
    jQuery(tablaRecibosRR_Mac).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: '180px',
        width: 670,
        rowNum: 100000,
        //        rownumbers: true,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListRecibosRR_Mac",
        viewrecords: true,
        sortname: 'periodoFact',
        sortorder: 'desc',
        caption: "LISTADO DE RECIBOS",
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                jQuery(tablaRecibosRR_Mac).saveRow(lastSel, true, 'clientArray');
                jQuery(tablaRecibosRR_Mac).editRow(id, true);
            }
            lastSel = id
        },
        groupingView: {
            groupField: ['numAuto']
        },
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
    });
    $(tablaRecibosRR_Mac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaRecibosRR_Mac).setSelection(9, false);
    $(tablaRecibosRR_Mac).resetSelection(9);
    $.addBtnImprimir(tablaRecibosRR_Mac);
    $("#gbox_listRR_Mac").addClass("centro");
}

function verificarReclamoReferidoAVMA_RR_Mac(idTipoReclamoT) {    
    if (idTipoReclamoT.toString() === TIPO_RECLAMO_VMA.SOLICITUD_DECLARACION.toString()) {
        $('#tabsRegistrarReclamoRR_Mac').tabs({disabled: [6]});
        mdch("#chkCartilla_RR", false);
        //$(".css_entregaCartilla_RR").hide();
    } else {
        $('#tabsRegistrarReclamoRR_Mac').tabs({disabled: []});
        //$(".css_entregaCartilla_RR").show();              
        if (idTipoReclamoT === vma3 || idTipoReclamoT === vma4 || idTipoReclamoT === vma69 || idTipoReclamoT === vma91) {            
            if (flagTipoDesechoIndustrial === false) {                
                setMensaje("#mensajeRR_Mac", "EL SUMINISTRO NO TIENE TIPO DE DESECHO INDUSTRIAL. TIPO DE RECLAMO SELECCIONADO NO CORRESPONDE.", 3);
                $("#btnRegistrarRR_Mac").button("option", "disabled", true);
            }
            else {
                $("#btnRegistrarRR_Mac").button("option", "disabled", false);
                setMensaje("#mensajeRR_Mac", "", 0);
            }
            $('#tabsRegistrarReclamoRR_Mac').tabs({disabled: []});
        } else {            
            $("#btnRegistrarRR_Mac").button("option", "disabled", false);
            setMensaje("#mensajeRR_Mac", "", 0);
            $('#tabsRegistrarReclamoRR_Mac').tabs({disabled: [5]});
        }        
    }
}

function limpiarDatosTipoReclamoRR_Mac(){    
    $(".clReclamoInformacion_RR").html("");//limpia solo los label: lblPlazoAtencion_RR, lblInspeccion_RR
    $("#txtIdReclamo_RRI").val("");
    $("#txtDesReclamo_RRI").val("");
    $(".clReclamoInformacionTDCheck_RR").hide();
    $(".clReclamoInformacionCheckVariables_RR").attr("checked",false);
    $("#txtIdReclamo_RRI").focus();
}

function setDisponerRegistroReclamo(b, mensaje, flagPredioFactibleDeuda){    
    setMensaje("#mensajeRR_Mac", mensaje, b?2:3, true);        
    flagSuministroValidoParaReclamo = b;
    $(".clReclamoInformacion_RR").attr("disabled", !b);
    adcoui("#btnRegistrarRR_Mac", b);
    if(!b) $("#txtFundamentoReclamo_RR").focus;
    else $("#txtNumInscripcionRR_Mac").focus;
    this.flagPredioFactibleDeuda = flagPredioFactibleDeuda;
}

function verificarEstadoSuministroRR_Mac(header, mensajeOriginal){    
    if(header.habilitado === true){ 
        if(header.idEstadoPredioT !== ID_TIPO_PREDIO.REAL) setDisponerRegistroReclamo(false, "SUMINISTRO HABILITADO CON PREDIO EN ESTADO " + header.desEstadoPredioT + " . VERIFIQUE CON \xC1REA DE COBRANZA (INCONSISTENCIA).");        
        else setDisponerRegistroReclamo(true, mensajeOriginal);
    }else
        if(header.idEstadoPredioT !== ID_TIPO_PREDIO.FACTIBLE && header.idEstadoPredioT !== ID_TIPO_PREDIO.ANULADO) {
            setDisponerRegistroReclamo(false, "SUMINISTRO DESHABILITADO CON PREDIO EN ESTADO " + header.desEstadoPredioT + ". VERIFIQUE CON \xC1REA DE COBRANZA (INCONSISTENCIA).");
        }
        else {
            //SI ES DESHABILITADO CON PREDIO FACTIBLE O ANULADO SE PUEDE REGISTAR SOLO RECLAMO DE TIPO 31, CONSUMO ATRIBUIBLE 
            //UPDATE: SE DEBE AUTORIZAR REGISTRO DE RECLAMO DE SUMINISTROS CON PREDIO
            //setDisponerRegistroReclamo(true, "SUMINISTRO DESHABILITADO CON PREDIO EN ESTADO " + header.desEstadoPredioT + " SOLO PUEDE REGISTRARSE TIPO RECLAMO 31.");
            if(header.idEstadoPredioT === ID_TIPO_PREDIO.ANULADO)
                asignarValorAC("#txtIdReclamo_RRI", "#txtDesReclamo_RRI", rf31, 
                function(idTipoReclamoT, idSubtipoFacturacionT) {                
                    f_selecciona_tipo_reclamo_RF(idTipoReclamoT, idSubtipoFacturacionT, listasTipoReclamoComercialRF);
                    $("#txtIdReclamo_RRI").attr("disabled", true);
                }, true);
            else setDisponerRegistroReclamo(true, mensajeOriginal);
        }
    
}
function limpiarFormularioRR_Mac(){    
    $(".clDatosCabeceraRR_Mac").html("");
    $("#txtHNumReclamoRR_Mac").html("POR GENERAR");
    $(".clDatosOcultosRR_Mac").val("");    
    $(".clReclamoInformacion_RR").val("");
    $(".clReclamoInformacion_RR").html("");
    $(".clReclamoInformacion_RR").attr("disabled", true);
    $(".clReclamoInformacionTDCheck_RR").hide();
    $(".clReclamoInformacionCheck_RR").attr("checked",false);
    $(".clDocCliSoliISS_RRS_Mac").val("");
    $(".clDocCliSoliISS_RRS_Mac").attr("disabled", false);    
    $(".clSolicitanteRRS_Mac").val("");    
    $(".clDirPredioSuministroRRDP_Mac").val("");
    $(".clDirDomicilioProcesalRRDOPR_Mac").val("");
    $("#chkMismaProvDistRRDOPR_Mac").attr("checked", false);
    $(".clPruebaReclPrueRRP_Mac").val("");        
    $(".clInfoDatosAbatecimientoRRDA_Mac").val("");            
    $("#txtMontoAReclamarRR_Mac").html("0.00");
    $("#txtMontoAConvenirTRR_Mac").html("0.00");
    $("#txtCantRecibosRR_Mac").html("0");
    $(tablaPruebasRR_Mac).clearGridData();
    $(tablaRecibosRR_Mac).clearGridData();
    $('#tabsRegistrarReclamoRR_Mac').tabs({ disabled: [1, 2, 3, 4, 5, 6] });
    $(".clDatSolTelEmaRRS_Mac").attr("disabled", true);    
}
