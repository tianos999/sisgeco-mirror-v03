function inicializar_mac_duplicados(listaZonales, listaDocumentoNotificar) {
    saltoSiguiente("#txt_codigoreciboDUP1", "#txt_codigoreciboDUP2");
    saltoSiguiente("#txt_codigoreciboDUP2", "#txt_codigoreciboDUP3");

    $("#btnImprimirDOCDUP_Mac").click(function () {
        buscarDuplicadoDUP_Mac();
    });
    cargarZonalesDUP_Mac(listaZonales, listaDocumentoNotificar);
}
function buscarDuplicadoDUP_Mac() {
    var mensaje = "", camp = [], numDuplicado = "", anio_doc = 0, anexoDocumento = "", idCorrZonal = 0, idTipoDocumentoNotificarT = 0;
    var opcionDuplicado = $("#hddOpcionDUP_Mac").val();
    switch (opcionDuplicado) {
        case '4':
            var NumOficio = trim($("#txtOficioDUP_Mac").val());
            var oficio_numero = Number(NumOficio.split("-")[0]);
            anio_doc = Number(NumOficio.split("-")[1]);
            if (!isNaN(oficio_numero) && !isNaN(anio_doc) && oficio_numero > 0 && anio_doc > 0) {
                numDuplicado = oficio_numero;
            } else {
                mensaje = "N&Uacute;MERO DE OFICIO INCORRECTO";
                $("#txtOficioDUP_Mac").focus();
            }
            camp = [{
                    id: "#txtOficioDUP_Mac",
                    descripcion: "OFICIO_RESPUESTA"
                }, {
                    id: "#txtIdCorrZonalDUP_Mac",
                    descripcion: "ZONAL"
                }];
            idCorrZonal = $("#txtIdCorrZonalDUP_Mac").val();
            break;
        case '6':
            camp = [{
                    id: "#txt_codigoreciboDUP1",
                    descripcion: "SERIE"
                }, {
                    id: "#txt_codigoreciboDUP2",
                    descripcion: "N&Uacute;MERO"
                }, {
                    id: "#txt_codigoreciboDUP3",
                    descripcion: "VERIFICACI&Oacute;N"
                }
            ];
            break;
        case '2':
        case '7':
        case '8':
            camp = [{
                    id: "#txtNumContratoDUP_Mac",
                    descripcion: "CONTRATO_SUMINISTRO"
                }];
            break;
        case '10':
            camp = [{
                    id: "#txtConvenioDUP_Mac",
                    descripcion: "NRO_CONVENIO"
                }];
            break;
        case '11':
        case '13':
        case '20':
            camp = [{
                    id: "#txtNumReclamoDUP_Mac",
                    descripcion: "NRO_RECLAMO"
                }];
            break;
        case '12':
            camp = [{
                    id: "#txtNumProblemaDUP_Mac",
                    descripcion: "NRO_PROBLEMA"
                }];
            break;
        case '14':
            if ($("#radPorReclamoDUP_Mac").is(":checked")) {
                camp = [{
                        id: "#txtNumReclamoDUP_Mac",
                        descripcion: "NRO_RECLAMO"
                    }];
                anexoDocumento = $("#radPorReclamoDUP_Mac").val();
            } else if ($("#radPorReconsideracionDUP_Mac").is(":checked")) {
                camp = [{
                        id: "#txtNumReconsideracionDUP_Mac",
                        descripcion: "NRO_RECONSIDERACION"
                    }];
                anexoDocumento = $("#radPorReconsideracionDUP_Mac").val();
            }
            break;
        case '17':
            camp = [{
                    id: "#txtNumReclamoDUP_Mac",
                    descripcion: "NRO_RECLAMO"
                }];
            anexoDocumento = $("#radPorReclamoDUP_Mac").val();
            break;
        case '15':
            camp = [{
                    id: "#txtNumReconsideracionDUP_Mac",
                    descripcion: "NRO_RECONSIDERACION"
                }];
            break;
        case '16':
            camp = [{
                    id: "#txtNumApelacionDUP_Mac",
                    descripcion: "NRO_APELACION"
                }];
            break;
        case '19':
            if ($("#radPorResolucionSunassRS_DUP_Mac").is(":checked")) {
                var numResolucion = trim($("#txtNumResolucionSunassDUP_Mac").val());
                var resolucion_numero = Number(numResolucion.split("-")[0]);
                var anio_doc = Number(numResolucion.split("-")[1]);
                if (!isNaN(resolucion_numero) && !isNaN(anio_doc) && resolucion_numero > 0 && anio_doc > 0) {
                    numDuplicado = resolucion_numero;
                } else {
                    mensaje = "N&Uacute;MERO DE RESOLUCI&Oacute;N INCORRECTO";
                    $("#txtNumResolucionSunassDUP_Mac").focus();
                }

                camp = [{
                        id: "#txtNumResolucionSunassDUP_Mac",
                        descripcion: "NRO_RESOLUCION_SUNASS"
                    }];
                anexoDocumento = $("#radPorResolucionSunassRS_DUP_Mac").val();
            } else if ($("#radPorApelacionRS_DUP_Mac").is(":checked")) {
                camp = [{
                        id: "#txtNumApelacionDUP_Mac",
                        descripcion: "NRO_APELACION"
                    }];
                anexoDocumento = $("#radPorApelacionRS_DUP_Mac").val();
            } else if ($("#radPorReclamoRS_DUP_Mac").is(":checked")) {
                camp = [{
                        id: "#txtNumReclamoDUP_Mac",
                        descripcion: "NRO_RECLAMO"
                    }];
                anexoDocumento = $("#radPorReclamoRS_DUP_Mac").val();
            }
            //fin

            break;
        case '21':
            camp = [{
                    id: "#txtIdTipoDocumentoNotificarTDUP_Mac",
                    descripcion: "TIPO_DOCUMENTO_NOTIFICADO"
                },
                {
                    id: "#txtNumReclamoReconsideracionDUP_Mac",
                    descripcion: "NUMERO_DOCUMENTO"
                }
            ];
            idTipoDocumentoNotificarT = $("#txtIdTipoDocumentoNotificarTDUP_Mac").val();
            numDuplicado = $("#txtNumReclamoReconsideracionDUP_Mac").val();
            break;
        case '22':
            if ($("#radPorNumInformeTecOpe_DUP_Mac").is(":checked")) {
                camp = [{
                    id: "#txtNumInformeTecOpeDUP_Mac",
                    descripcion: "NRO_INFORME_TEC_OPE"
                }];
                anexoDocumento = $("#radPorNumInformeTecOpe_DUP_Mac").val();
            } else if($("#radPorReclamoTecOpe_DUP_Mac").is(":checked")) {
                camp = [{
                        id: "#txtNumReclamoDUP_Mac",
                        descripcion: "NRO_RECLAMO"
                    }];
                anexoDocumento = $("#radPorReclamoTecOpe_DUP_Mac").val();
            }
            
            break;
        case '23':
            camp = [{
                    id: "#txtNumQuejaDUP_Mac",
                    descripcion: "NRO_QUEJA"
                }];
            break;    
        default:
            camp = [{
                    id: "#txtNumeroDUP_Mac",
                    descripcion: "NUM_SOLICITUD"
                }];
    }
    mensaje = mensaje == "" ? evaluarCamposVacios(camp) : mensaje;
    if ($.trim(mensaje).length != 0) {
        setMensaje("#msjDuplicadosDUP_Mac", "CAMPOS FALTANTES: " + mensaje, 3, true);
        return;
    }
    if (numDuplicado == "") {
        for (var i in camp) {
            numDuplicado += $.trim($(camp[i].id).val()) + "-";//Se concatena el valor de duplicado por el caso cuando se busca el recibo colateral 
        }
        numDuplicado = numDuplicado.substr(0, numDuplicado.length - 1);
    }
    ajaxGeneral("buscarDuplicado.htm", {
        numDuplicado: numDuplicado,
        anioDocumento: anio_doc, //se usa para anio de oficio y anio de resolucion de sunass
        opcionDuplicado: opcionDuplicado,
        idCorrZonal: idCorrZonal,
        idTipoDocumentoNotificarT: idTipoDocumentoNotificarT,
        anexoDocumento: anexoDocumento
    },
            function () {
                $("#btnBuscarNumeroDUP_Mac").blur();
                $("#btnBuscarNumeroDUP_Mac").button("btnBuscarNumeroDUP_Mac", "btnBuscarNumeroDUP_Mac", true);
//        $("#hddtipoServicio_Mac").val("");
                setMensaje("#msjDuplicadosDUP_Mac", "BUSCANDO...", 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare, function (mensaje, datar) {
            $("#msjDuplicadosDUP_Mac").html(mensaje);
            $("#hddNumDup_Mac").val(numDuplicado);
            $("#hddAnioDup_Mac").val(anio_doc);
//            $("#hddtipoServicio_Mac").val(datar);
            imprimirDuplicado_DUP_Mac(datar);
            $(camp[0].id).focus();
        }, function (mensaje) {
            $("#msjDuplicadosDUP_Mac").html(mensaje);
            $(camp[0].id).focus();
        }, function (mensaje) {
            $("#msjDuplicadosDUP_Mac").html(mensaje);
            $(camp[0].id).focus();
        });
    }, function () {
        $(camp[0].id).focus();
    }, function () {
        $(camp[0].id).focus();
    });
}
function after_ready_mac_duplicados() {
    $(".divOpcionesDuplicadoMac").hide();
    $("#divNumDocumento").show();
    $("#txtOficioDUP_Mac").mask("9999-9999", {
        placeholder: "0"
    });
    $("#txtNumResolucionSunassDUP_Mac").mask("99999-9999", {
        placeholder: "0"
    });
    crearTablaDuplicados_Mac("#listDuplicados_Mac");
    var listDocAdjuntos = [{
            id: DOCUMENTOS_ADJUNTOS.MODELO_CONTRATO,
            docAdjunto: "MODELO DE CONTRATO",
            flagAdjunto: false
        }, {
            id: DOCUMENTOS_ADJUNTOS.PRESUPUESTO_CONEXION_AGUA,
            docAdjunto: "PRESUPUESTO DE CONEXI\xD3N DE AGUA",
            flagAdjunto: false
        }, {
            id: DOCUMENTOS_ADJUNTOS.PRESUPUESTO_CONEXION_DESAGUE,
            docAdjunto: "PRESUPUESTO DE CONEXI\xD3N DE DESAG\xDCE",
            flagAdjunto: false
        }, {
            id: DOCUMENTOS_ADJUNTOS.SOLICITUD_ROTURA_PAVIMENTO,
            docAdjunto: "SOLICITUD DE ROTURA DE PAVIMENTO",
            flagAdjunto: false
        }, {
            id: DOCUMENTOS_ADJUNTOS.FACTIBILIDAD,
            docAdjunto: "FACTIBILIDAD",
            flagAdjunto: false
        } 
        , {
            id: DOCUMENTOS_ADJUNTOS.CERTIFICADO_FACTIBILIDAD,
            docAdjunto: "CERTIFICADO DE FACTIBILIDAD",
            flagAdjunto: false
        }];
    crearTablaDocumentosAdjuntosDup_Mac("#divTablaDocumentosAdjuntosDUP_Mac", "#listDocumentosAdjuntosDUP_Mac", listDocAdjuntos);

    $("input[name=radDuplicados_Mac]").click(function () {
        if ($("#hddOpcionDUP_Mac").val() != $(this).val())
            $("#listDuplicados_Mac").setSelection($(this).val());
    });

    $("#radPorReclamoDUP_Mac").click(function () {
        $("#divNumReclamo").show();
        $("#divNumReconsideracion").hide();
        $("#txtNumReclamoDUP_Mac").focus();
    });
    $("#radPorReconsideracionDUP_Mac").click(function () {
        $("#divNumReclamo").hide();
        $("#divNumReconsideracion").show();
        $("#txtNumReconsideracionDUP_Mac").focus();
    });
    $("#radPorResolucionSunassRS_DUP_Mac").click(function () {
        $("#divNumReclamo").hide();
        $("#divNumApelacion").hide();
        $("#divNumResolucionSunass").show();
        $("#txtNumResolucionSunassDUP_Mac").focus();
    });
    $("#radPorApelacionRS_DUP_Mac").click(function () {
        $("#divNumReclamo").hide();
        $("#divNumResolucionSunass").hide();
        $("#divNumApelacion").show();
        $("#txtNumApelacionDUP_Mac").focus();
    });
    $("#radPorReclamoRS_DUP_Mac").click(function () {
        $("#divNumResolucionSunass").hide();
        $("#divNumApelacion").hide();
        $("#divNumReclamo").show();
        $("#txtNumReclamoDUP_Mac").focus();
    });
    $("#radPorNumInformeTecOpe_DUP_Mac").click(function () {
        $("#divNumReclamo").hide();
        $("#divInformeTecOpe").show();
        $("#txtNumInformeTecOpeDUP_Mac").focus();
    });
    $("#radPorReclamoTecOpe_DUP_Mac").click(function () {
        $("#divInformeTecOpe").hide();
        $("#divNumReclamo").show();
        $("#txtNumReclamoDUP_Mac").focus();
    });

    $("#hddDivDup_Mac").hide();
    $("#gbox_listDuplicados_Mac").addClass("center");
    $("#btnBuscarNumeroDUP_Mac").button();
    estilizaBoton("#btnBuscarNumeroDUP_Mac", BTN.BUSCAR);
    $("#btnImprimirDOCDUP_Mac").button();
    estilizaBoton("#btnImprimirDOCDUP_Mac", BTN.IMPRIMIR);
    $("#btnBusqAvanzSolicitudDUP_Mac").button();
    estilizaBoton("#btnBusqAvanzSolicitudDUP_Mac", BTN.BUSCAR);
    $("#btnBusqAvanzOficioDUP_Mac").button();
    estilizaBoton("#btnBusqAvanzOficioDUP_Mac", BTN.BUSCAR);
    $("#btnBusqAvanzReclamoDUP_Mac").button();
    estilizaBoton("#btnBusqAvanzReclamoDUP_Mac", BTN.BUSCAR);
    $("#btnBusqAvanzProblemaDUP_Mac").button();
    estilizaBoton("#btnBusqAvanzProblemaDUP_Mac", BTN.BUSCAR);
    $("#btnBusqAvanzReconsideracionDUP_Mac").button();
    estilizaBoton("#btnBusqAvanzReconsideracionDUP_Mac", BTN.BUSCAR);
    $("#btnBusqAvanzApelacionDUP_Mac").button();
    estilizaBoton("#btnBusqAvanzApelacionDUP_Mac", BTN.BUSCAR);
    saltoSiguiente("#txtNumeroDUP_Mac", "#btnImprimirDOCDUP_Mac", 'num');
    saltoSiguiente("#txtOficioDUP_Mac", "#txtIdCorrZonalDUP_Mac");
    saltoSiguiente("#cb_listDocumentosAdjuntosDUP_Mac", "#btnImprimirDOCDUP_Mac");
    saltoSiguiente("#txt_codigoreciboDUP3", "#btnImprimirDOCDUP_Mac");
    saltoSiguiente("#txtNumContratoDUP_Mac", "#btnImprimirDOCDUP_Mac", "num");
    saltoSiguiente("#txtConvenioDUP_Mac", "#btnImprimirDOCDUP_Mac", "num");
    saltoSiguiente("#txtNumReclamoDUP_Mac", "#btnImprimirDOCDUP_Mac", "num");
    saltoSiguiente("#txtNumProblemaDUP_Mac", "#btnImprimirDOCDUP_Mac", "num");
    saltoSiguiente("#txtNumReconsideracionDUP_Mac", "#btnImprimirDOCDUP_Mac", "num");
    saltoSiguiente("#txtNumApelacionDUP_Mac", "#btnImprimirDOCDUP_Mac", "num");
    saltoSiguiente("#txtNumResolucionSunassDUP_Mac", "#btnImprimirDOCDUP_Mac");
//    $("#hddOpcionDUP_Mac").val(1);
    $("#txtNumeroDUP_Mac").focus();
    buscarSolicitudFS_Mac();
    buscaEscogeDocumento({
        input: "#txtNumeroDUP_Mac",
        btn: "#btnImprimirDOCDUP_Mac",
        tipo: TIPO_DOC_BED.SOLICITUD
    });
    buscaEscogeDocumento({
        input: "#txtNumReclamoDUP_Mac",
        btn: "#btnImprimirDOCDUP_Mac",
        tipo: TIPO_DOC_BED.RECLAMO
    });
    buscaEscogeDocumento({
        input: "#txtNumProblemaDUP_Mac",
        btn: "#btnImprimirDOCDUP_Mac",
        tipo: TIPO_DOC_BED.PROBLEMA
    });
    buscaEscogeDocumento({
        input: "#txtNumReconsideracionDUP_Mac",
        btn: "#btnImprimirDOCDUP_Mac",
        tipo: TIPO_DOC_BED.RECONSIDERACION
    });
    buscaEscogeDocumento({
        input: "#txtNumApelacionDUP_Mac",
        btn: "#btnImprimirDOCDUP_Mac",
        tipo: TIPO_DOC_BED.APELACION
    });
    buscaEscogeOficioRespuesta({
        input: '#txtOficioDUP_Mac',
        next: '#cb_listDocumentosAdjuntosDUP_Mac',
        idCorrZonal: "#txtIdCorrZonalDUP_Mac",
        descZonal: "#txtDescZonalDUP_Mac"
    });
    $("#radPorReclamoDUP_Mac").val(ANEXO_DOCUMENTO.RECLAMO);
    $("#radPorReconsideracionDUP_Mac").val(ANEXO_DOCUMENTO.RECURSO_RECONSIDERACION);
    $("#radPorResolucionSunassRS_DUP_Mac").val(ANEXO_DOCUMENTO.RESOLUCION_SUNASS);
    $("#radPorApelacionRS_DUP_Mac").val(ANEXO_DOCUMENTO.RECURSO_APELACION);
    $("#radPorReclamoRS_DUP_Mac").val(ANEXO_DOCUMENTO.RECLAMO);
    $("#radPorNumInformeTecOpe_DUP_Mac").val(ANEXO_DOCUMENTO.INFORME_TECNICO_OPERACIONAL);
    $("#radPorReclamoTecOpe_DUP_Mac").val(ANEXO_DOCUMENTO.RECLAMO);
    $("#listDuplicados_Mac").setSelection(1);
    $("#pruebaWO1").click(function () {
        $.download_test('imprimirOficioRefacturacion.htm', 'filename=reporte&format=pdf&idCorrReclamo=85368&duplicado=true', "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE OFICIO DE REFACTURACION", "OCURRIO UN ERROR AL GENERAR DUPLICADO");
    });
    $("#pruebaWO2").click(function () {
        var urlsData = [{url: 'imprimirOficioRefacturacion.htm', data: 'filename=reporte&format=pdf&idCorrReclamo=85365&duplicado=false'
            }, {url: 'imprimirOficioRefacturacion.htm', data: 'filename=reporte&format=pdf&idCorrReclamo=85368&duplicado=false'
            }];
        $.downloadVarios(urlsData, "btnImprimirReciboNotaReFacRe_fac", "msjDuplicadosDUP_Mac", "GENERANDO NOTA ",
                "REPORTE DE NOTA(S) GENERADO SATISFACTORIAMENTE", "OCURRI&Oacute; UN ERROR EL GENERAR NOTA");

    });

    $("#btnBusqAvanzSolicitudDUP_Mac").click(function () {
        $("#btnBusqAvanzSolicitudDUP_Mac").button('option', 'disabled', true);
        var comp = {
            input: '#txtNumeroDUP_Mac',
            btn: '#btnImprimirDOCDUP_Mac',
            tipo: TIPO_DOC_BED.SOLICITUD
        };
        busquedaAvanzadaDocumentoButton(comp);
        $("#btnBusqAvanzSolicitudDUP_Mac").button('option', 'disabled', false);
    });

    $("#btnBusqAvanzOficioDUP_Mac").click(function () {
        $("#btnBusqAvanzOficioDUP_Mac").button('option', 'disabled', true);
        var comp = {
            input: '#txtOficioDUP_Mac',
            next: '#cb_listDocumentosAdjuntosDUP_Mac',
            idCorrZonal: "#txtIdCorrZonalDUP_Mac",
            descZonal: "#txtDescZonalDUP_Mac"
        };
        busquedaAvanzadaOficioRptaButton(comp);
        $("#btnBusqAvanzOficioDUP_Mac").button('option', 'disabled', false);
    });

    $("#btnBusqAvanzReclamoDUP_Mac").click(function () {
        $("#btnBusqAvanzReclamoDUP_Mac").button('option', 'disabled', true);
        var comp = {
            input: '#txtNumReclamoDUP_Mac',
            btn: '#btnImprimirDOCDUP_Mac',
            tipo: TIPO_DOC_BED.RECLAMO
        };
        busquedaAvanzadaDocumentoButton(comp);
        $("#btnBusqAvanzReclamoDUP_Mac").button('option', 'disabled', false);
    });

    $("#btnBusqAvanzProblemaDUP_Mac").click(function () {
        $("#btnBusqAvanzProblemaDUP_Mac").button('option', 'disabled', true);
        var comp = {
            input: '#txtNumProblemaDUP_Mac',
            btn: '#btnImprimirDOCDUP_Mac',
            tipo: TIPO_DOC_BED.PROBLEMA
        };
        busquedaAvanzadaDocumentoButton(comp);
        $("#btnBusqAvanzProblemaDUP_Mac").button('option', 'disabled', false);
    });

    $("#btnBusqAvanzReconsideracionDUP_Mac").click(function () {
        $("#btnBusqAvanzReconsideracionDUP_Mac").button('option', 'disabled', true);
        var comp = {
            input: '#txtNumReconsideracionDUP_Mac',
            btn: '#btnImprimirDOCDUP_Mac',
            tipo: TIPO_DOC_BED.RECONSIDERACION
        };
        busquedaAvanzadaDocumentoButton(comp);
        $("#btnBusqAvanzReconsideracionDUP_Mac").button('option', 'disabled', false);
    });

    $("#btnBusqAvanzApelacionDUP_Mac").click(function () {
        $("#btnBusqAvanzApelacionDUP_Mac").button('option', 'disabled', true);
        var comp = {
            input: '#txtNumApelacionDUP_Mac',
            btn: '#btnImprimirDOCDUP_Mac',
            tipo: TIPO_DOC_BED.APELACION
        };
        busquedaAvanzadaDocumentoButton(comp);
        $("#btnBusqAvanzApelacionDUP_Mac").button('option', 'disabled', false);
    });

}
function imprimirDuplicado_DUP_Mac(datar) {
    var numDup = $("#hddNumDup_Mac").val();
    var numAnio = $("#hddAnioDup_Mac").val();
//    var tipoServicio = $("#hddtipoServicio_Mac").val();    
    switch ($("#hddOpcionDUP_Mac").val()) {
        case '1':
        {
            var tipoServicio = datar.length === 0 ? 0 : datar;
            console.log("tipoServicio: " + tipoServicio);
            if (tipoServicio == "127"
                    || tipoServicio == "307"
                    || tipoServicio.toString() === SERVICIOS.FACT_AGUA_1a3UU.toString()
                    || tipoServicio.toString() === SERVICIOS.FACT_AGUA_4a100UU.toString()
                    || tipoServicio.toString() === SERVICIOS.FACT_AGUA_101a500UU.toString()
                    || tipoServicio.toString() === SERVICIOS.FACT_AGUA_500aMasUU.toString()
                    || tipoServicio.toString() === SERVICIOS.DERECHO_INSCRIPCION_CONEXIONES_MASIVAS.toString()
                    || tipoServicio.toString() === SERVICIOS.REAPERTURA_CONEXIONES_NUEVOS_USUARIOS.toString()
                    || tipoServicio.toString() === SERVICIOS.FACT_DESA_1a3UU.toString()
                    || tipoServicio.toString() === SERVICIOS.FACT_DESA_4a100UU.toString()
                    || tipoServicio.toString() === SERVICIOS.FACT_DESA_101a500UU.toString()
                    || tipoServicio.toString() === SERVICIOS.FACT_DESA_500aMasUU.toString()) {
                $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm', 'filename=DuplicadoSolicitud&tipo=1&format=pdf&duplicado=true&numServicio=' + tipoServicio + '&nro_solicitud=' + numDup, "btnImpSolISS_Mac", "msjDuplicadosDUP_Mac", "GENERANDO SOLICITUD", "SOLICITUD GENERADA CORRECTAMENTE", "OCURRIO UN ERROR EL GENERAR RECIBO");
                //$.downloadReporte("solicitudAccesoServicios.htm", {numSolicitud:numDup,tipo:1,duplicado:true});
            } else {
                $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm', 'filename=DuplicadoSolicitud&numServicio=' + tipoServicio + '&tipo=2&format=pdf&duplicado=true&nro_solicitud=' + numDup, "btnImpSolISS_Mac", "msjDuplicadosDUP_Mac", "GENERANDO SOLICITUD", "SOLICITUD GENERADA CORRECTAMENTE", "OCURRIO UN ERROR EL GENERAR RECIBO");
                //$.downloadReporte("solicitudAccesoServicios.htm", {numSolicitud:numDup,tipo:2,duplicado:true});
            }
            break;
        }
        case '2':
        {
            $.download('GenerarRep_Mac_ContratoSuministro.htm', 'filename=DuplicadoContrato&format=pdf&duplicado=true&nro_contrato=' + numDup, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO CONTRATO", "CONTRATO GENERADO SATISFACTORIAMENTE", "OCURRIO UN ERROR EL GENERAR CONTRATO");
            break;
        }
        case '3':
        {
            $.download('GenerarRep_Mac_Recibo_Solitud.htm', 'filename=DuplicadoReciboColateral&format=pdf&duplicado=true&nro_solicitud=' + numDup, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO RECIBO", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
            break;
        }
        case '4':
        {
            var listDocAdjuntos = $("#listDocumentosAdjuntosDUP_Mac").getRowData();
            var dataReport = {
                filename: 'DuplicadoOficioRespuesta',
                format: 'pdf',
                duplicado: true,
                tipo_documento: 'OFICIO',
                num_oficio: datar,
                anio_oficio: numAnio,
                listDocAdjuntos: JSON.stringify(listDocAdjuntos)
            };
            $.download('GenerarRep_Mac_OficioRpta.htm', $.param(dataReport), "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO OFICIO DE RESPUESTA", "OFICIO DE RESPUESTA GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR OFICIO DE RESPUESTA");
            break;
        }
        case '5':
        {
            $.download('GenerarRep_Cat_Factibilidad.htm', 'filename=DuplicadoFactibilidad&format=pdf&duplicado=true&numFactibilidad=' + datar, "btnImpSolISS_Mac", "msjDuplicadosDUP_Mac", "GENERANDO FACTIBILIDAD", "FACTIBILIDAD GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR FACTIBILIDAD");
            /*            $.downloadReporte("factibilidadServicios.htm", {
             //                numFactibilidad:$("#hddtipoServicio_Mac").val(),//se usa $("#hddtipoServicio_Mac").val() para reutilizar esa caja que se llena al momento de buscar duplicado
             numFactibilidad: datar,
             duplicado: true
             });*/
            break;
        }
        case '6':
        {
            $.download('GenerarRep_Mac_Recibo_Numero.htm', 'filename=DuplicadoReciboColateral&format=pdf&duplicado=true&nro_recibo=' + numDup, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO RECIBO", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
            break;
        }
        case '7':
        {
            //$.download('GenerarRep_Mac_ConvenioFactibilidadSuministro.htm','filename=DuplicadoConvenioFactibilidadl&format=pdf&duplicado=true&nro_contrato='+numDup,"btnImprimirDOCDUP_Mac","msjDuplicadosDUP_Mac","GENERANDO CONVENIO","CONVENIO GENERADO CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR CONVENIO");  
            $.download('GenerarRep_Mac_ConvenioPagoExtractoJudicialFactibilidadSuministro.htm', 'filename=DuplicadoConvenioFactibilidadl&format=pdf&duplicado=true&nro_contrato=' + numDup, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO CONVENIO", "CONVENIO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR CONVENIO");
            break;
        }
        case '8':
        {
            $.download('GenerarRep_Mac_Nota.htm', 'filename=DuplicadoConvenioFactibilidadl&format=pdf&duplicado=true&nro_contrato=' + numDup, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO CONVENIO", "NOTA GENERADA CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR NOTA");
            break;
        }
        case '9':
        {
            $.download('GenerarRep_Mac_OficioRpta.htm', 'filename=DuplicadoCertificadoFactibilidadl&format=pdf&duplicado=true&num_solicitud=' + numDup + '&tipo_documento=CERTIFICADO', "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE CERTIFICADO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR EL DUPLICADO");
            break;
        }
        case '10':
        {
            $.download('GenerarRepMacConvenio.htm', 'filename=DuplicadoCertificadoFactibilidadl&format=pdf&duplicado=true&idCorrConvenio=' + numDup + '&idTipoConvenio=' + TIPO_CONVENIO.POR_DEUDA,
                    "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE CONVENIO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR EL DUPLICADO");
            break;
        }
        case '11':
        {
            $.download('GenerarRepMacFormato7.htm', 'filename=DuplicadoFormato7&format=pdf&duplicado=true&tipoDocumento=1&idCorrDocumento=' + numDup, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE FORMATO 7 GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR EL DUPLICADO");
            break;
        }
        case '12':
        {
            $.download('imprimirSolicitudAtencionProblema.htm', 'filename=DuplicadoProblema&format=pdf&duplicado=true&idCorrProblema=' + numDup /*+ '&idTipoProblema=' + datar*/, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE PROBLEMA GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR EL DUPLICADO");
            break;
        }
        case '13':
        {                        
//             $.download('GenerarRepMacReclamo.htm', 'filename=DuplicadoReclamo&format=pdf&duplicado=true&idCorrReclamo=' + numDup, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE RECLAMO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR EL DUPLICADO");            
            // TEST IMPRESION RECIBOS
            // $.download('duplicadoReciboFacturacionBySuministroPeriodo.htm', 'filename=DuplicadoReciboFacturacion&format=pdf&numSuministro=' + 76055394+'&idPeriodoAnio='+2024+'&idPeriodoMes='+02, "btnImprimirDRF_Fac", "mensajeDRF_Fac", "GENERANDO RECIBO FACTURACI\xD3N", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
            // $.download('duplicadoReciboFacturacionByIdCorrRecfac.htm', 'filename=DuplicadoReciboFacturacion&format=pdf&id_corr_recfac=' + 25876528, "btnImprimirDRF_Fac", "mensajeDRF_Fac", "GENERANDO RECIBO FACTURACI\xD3N", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
            // $.download('duplicadoReciboFacturacionByIdCorrRecfacEnReclamo.htm', 'filename=DuplicadoReciboFacturacion&format=pdf&idCorrReclamo=' + 00256401, "btnImprimirDRF_Fac", "mensajeDRF_Fac", "GENERANDO RECIBO FACTURACI\xD3N", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
            
                        
            var urlsDataInformesFacturacion = { 
                url: 'informeFaturacionByIdCorrRecfacEnReclamo.htm',              
                data: 'filename=InformeFacturacion&format=pdf&idCorrReclamo=' + numDup
            };
                                                
           // http://localhost:8080/SISGECO/seguridadComercial/informeFaturacionByIdCorrRecfacEnReclamo.htm?filename=InformeFacturacion&format=pdf&idCorrReclamo=271862&visorpdf
                                                
            var urlsDataRecibos = {
                url: 'duplicadoReciboFacturacionByIdCorrRecfacEnReclamo.htm',  
                data: 'filename=DuplicadoReciboFacturacion&format=pdf&idCorrReclamo=' + numDup
            };
            
            // http://localhost:8080/SISGECO/seguridadComercial/duplicadoReciboFacturacionByIdCorrRecfacEnReclamo.htm?filename=DuplicadoReciboFacturacion&format=pdf&idCorrReclamo=271862&visorpdf
            
            var urlsDataFormatoReclamo = {
                url: 'GenerarRepMacReclamo.htm', 
                data: 'filename=DuplicadoReclamo&format=pdf&duplicado=true&idCorrReclamo=' + numDup
            }; 
            
            // http://localhost:8080/SISGECO/seguridadComercial/GenerarRepMacReclamo.htm?filename=DuplicadoReclamo&format=pdf&duplicado=true&idCorrReclamo=271862&visorpdf
            
            var urlsData = [];
            urlsData.push(urlsDataInformesFacturacion);
            urlsData.push(urlsDataRecibos);
            urlsData.push(urlsDataFormatoReclamo);            
            $.downloadVarios(urlsData, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE RECLAMO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR EL DUPLICADO");            
            break;
        }
        case '14':
        {
            $.download('generarReporteNegociacion.htm', 'filename=DuplicadoNegociacion&format=pdf&duplicado=true&numNegociacion=' + datar, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE NEGOCIACION GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR EL DUPLICADO");
            break;
        }
        case '15':
        {//Reconsideracion
            $.download('generarReporteFormato8Sunass.htm', 'filename=DuplicadoReconsideracion&format=pdf&duplicado=true&numRecurso=' + numDup + '&esExtemporaneo=' + datar, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE RECONSIDERACION GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR EL DUPLICADO");
            break;
        }
        case '16':
        {//Apelacion
            $.download('generarReporteFormato9Sunass.htm', 'filename=DuplicadoReconsideracion&format=pdf&duplicado=true&numRecurso=' + numDup + '&esExtemporaneo=' + datar, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE APELACION GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR EL DUPLICADO");
            break;
        }
        case '17':
        {
            $.download('generarActaExtrajudicial.htm', 'filename=DuplicadoActaExtrajudicial&format=pdf&duplicado=true&numActaExtrajudicial=' + datar, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE ACTA EXTRAJUDICIAL GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR EL DUPLICADO");
            break;
        }
        case '18':
            $.download('GenerarRep_Mac_Vale.htm', 'filename=reporte&format=pdf&idCorrValesSeparadosComa=' + datar, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE VALES GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR DUPLICADO");
            break;
        case '19':
            $.download('imprimirResolucionSunass.htm', 'filename=reporte&format=pdf&idCorrReclamo=' + datar, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE RESOLUCION DE SUNASS GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR DUPLICADO");
            break;
        case '20':
            $.download('imprimirOficioRefacturacion.htm', 'filename=reporte&format=pdf&idCorrReclamo=' + numDup + '&duplicado=true', "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE OFICIO DE REFACTURACION", "OCURRIO UN ERROR AL GENERAR DUPLICADO");
            break;
        case '21':
            var IdTipoDocumentoNotificarT = $("#txtIdTipoDocumentoNotificarTDUP_Mac").val();
            var idCorrDocumentoNotificarT = datar;
            $.download('imprimirCedulaNotificacion.htm', 'filename=reporte&format=pdf&idTipoDocumentoNotificarT=' + IdTipoDocumentoNotificarT + '&idCorrDocumentoNotificarT=' + idCorrDocumentoNotificarT + '&duplicado=true', "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE CEDULA DE NOTIFICACION", "OCURRIO UN ERROR AL GENERAR DUPLICADO");
            break;
        case '22':
            $.download('imprimirInformeTecnicoOperacional.htm', 'filename=reporte&format=pdf&duplicado=true'+ '&numReclamo='+datar, "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE INFORME TECNICO OPERACIONAL14D", "OCURRIO UN ERROR AL GENERAR DUPLICADO");
            break;
        case '23':
            var numQueja = $('#txtNumQuejaDUP_Mac').val();
            $.download('imprimirQueja.htm', 'filename=reporte&format=pdf&numQueja=' + numQueja + '&duplicado=true', "btnImprimirDOCDUP_Mac", "msjDuplicadosDUP_Mac", "GENERANDO DUPLICADO", "DUPLICADO DE QUEJA", "OCURRIO UN ERROR AL GENERAR DUPLICADO");
            break;
    }
}

function cargarZonalesDUP_Mac(listaZonales, listaDocumentoNotificar) {
    cargaDataAutoComp(listaZonales, "#txtIdCorrZonalDUP_Mac", "#txtDescZonalDUP_Mac", "#cb_listDocumentosAdjuntosDUP_Mac");
    cargaDataAutoComp(listaDocumentoNotificar, "#txtIdTipoDocumentoNotificarTDUP_Mac", "#txtDesDocumentoNotificarTDUP_Mac", "#cb_listDocumentosAdjuntosDUP_Mac");
}

function seleccionarReporteDUP_Mac(numDuplicado) {
    var msje = "";
    $(".tdTop").find("p").remove();
    $("#hddOpcionDUP_Mac").val(numDuplicado);
    $(".divOpcionesDuplicadoMac").hide();
    switch (Number(numDuplicado)) {
        case 1:
            $("#divNumDocumento").show();
            $("#txtNumeroDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE SOLICITUD PARA IMPRIMIR DUPLICADO DE LA SOLICITUD DE SERVICIO";
            break;
        case 2:
            $("#divNumContrato").show();
            $("#txtNumContratoDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE CONTRATO PARA IMPRIMIR DUPLICADO DEL CONTRATO";
            break;
        case 3:
            $("#divNumDocumento").show();
            $("#txtNumeroDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE SOLICITUD PARA IMPRIMIR DUPLICADO DE RECIBO COLATERAL";
            break;
        case 4:
            $("#divNumOficio").show();
            //        $("#txtOficioDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE OFICIO PARA IMPRIMIR DUPLICADO DE OFICIO DE RESPUESTA";
            break;
        case 5:
            $("#divNumDocumento").show();
            $("#txtNumeroDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE SOLICITUD PARA IMPRIMIR DUPLICADO DE FACTIBILIDAD";
            break;
        case 6:
            $("#divReciboColateral").show();
            $("#txt_codigoreciboDUP1").focus();
            msje = "INGRESE N&Uacute;MERO DE RECIBO PARA IMPRIMIR DUPLICADO DE RECIBO COLATERAL";
            break;
        case 7:
            $("#divNumContrato").show();
            $("#txtNumContratoDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE CONTRATO DE SUMINISTRO PARA IMPRIMIR DUPLICADO DE CONVENIO DE FACTIBILIDAD";
            break;
        case 8:
            $("#divNumContrato").show();
            $("#txtNumContratoDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE CONTRATO DE PARA IMPRIMIR DUPLICADO DE NOTA DE PAGO POR CONVENIO DE NUEVA CONEXI\xD3N";
            break;
        case 9:
            $("#divNumDocumento").show();
            $("#txtNumeroDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE SOLICITUD DE CERTIFICADO DE FACTIBILIDAD PARA IMPRIMIR EL CERTIFICADO";
            break;
        case 10:
            $("#divNumConvenio").show();
            $("#txtConvenioDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE CONVENIO PARA IMPRIMIR LA DECLARACION JURADA";
            break;
        case 11:
            $("#divNumReclamo").show();
            $("#txtNumReclamoDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE RECLAMO PARA IMPRIMIR FORMATO 7";
            break;
        case 12:
            $("#divNumProblema").show();
            $("#txtNumProblemaDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE PROBLEMA PARA IMPRIMIR DUPLICADO";
            break;
        case 13:
            $("#divNumReclamo").show();
            $("#txtNumReclamoDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE RECLAMO PARA IMPRIMIR DUPLICADO";
            break;
        case 14:
            $("#divOpcionesDupNegociacionMac").show();
            mdch("#radPorReclamoDUP_Mac", true);
            $("#divOpcionesDupNegociacionMac").after("<p></p>");
            $("#divNumReclamo").show();
            $("#txtNumReclamoDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE RECLAMO O RECONSIDERACI\xD3N PARA IMPRIMIR DUPLICADO DE NEGOCIACI\xD3N";
            break;
        case 15:
            $("#divNumReconsideracion").show();
            $("#txtNumReconsideracionDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE RECONSIDERACI\xD3N PARA IMPRIMIR DUPLICADO";
            break;
        case 16:
            $("#divNumApelacion").show();
            $("#txtNumApelacionDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE APELACI\xD3N PARA IMPRIMIR DUPLICADO";
            break;
        case 17:
//            $("#divOpcionesDupNegociacionMac").show();
//            mdch("#radPorReclamoDUP_Mac", true);
//            $("#divOpcionesDupNegociacionMac").after("<p></p>");
            $("#divNumReclamo").show();
            $("#txtNumReclamoDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE RECLAMO PARA IMPRIMIR DUPLICADO DE ACTA EXTRAJUDICIAL";
            break;
        case 18:
            $("#divNumDocumento").show();
            $("#txtNumeroDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE SOLICITUD DE VENTA DE AGUA PARA IMPRIMIR DUPLICADO DE VALES";
            break;
        case 19:
            $("#divOpcionesDupResolucionSunassMac").show();
            mdch("#radPorResolucionSunassRS_DUP_Mac", true);
            $("#divOpcionesDupResolucionSunassMac").after("<p></p>");
            $("#divNumResolucionSunass").show();
            $("#txtNumResolucionSunassDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE RESOLUCI&Oacute;N DE SUNASS PARA IMPRIMIR DUPLICADO";
            break;
        case 20:
            $("#divNumReclamo").show();
            $("#txtNumReclamoDUP_Mac").focus();
            msje = "INGRESE N&Uacute;MERO DE RECLAMO";
            break;
        case 21:
            $("#divCedulaNotificacion").show();
            $("#txtIdTipoDocumentoNotificarTDUP_Mac").focus();
            msje = "SELECCIONE EL TIPO DE DOCUMENTO NOTIFICADO";
            break;
        case 22:
            $("#divOpcionesDupInformeTecOpe_DUP_Mac").show();
            mdch("#radPorNumInformeTecOpe_DUP_Mac", true);
            $("#divOpcionesDupInformeTecOpe_DUP_Mac").after("<p></p>");
            $("#divInformeTecOpe").show();
            $("#txtNumInformeTecOpeDUP_Mac").focus();
            msje = "INGRESE NUMERO INFORME TECNICO OPERACIONAL";
            break;
        case 23:
            $("#divQueja").show();
            $("#txtNumQuejaDUP_Mac").focus();
            msje = "INGRESE NUMERO DE QUEJA";
            break;
    }
    setMensaje("#msjDuplicadosDUP_Mac", msje, 1, true);
}


