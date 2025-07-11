function inicializar_cob_generarNotaRegularizacionContabilidad() {
    crearComponentesGNRC_COB();
    asignarEventosGNRC_COB();
    iniciarGNRC_COB();
}

function crearComponentesGNRC_COB() {
    $("#btnRecargarGNRC_COB").button();
    $("#btnCerrarGNRC_COB").button();
    $("#btnBuscarGNRC_COB").button();
    estilizaBoton("#btnBuscarGNRC_COB", BTN.BUSCAR);
    estilizaBoton("#btnCerrarGNRC_COB", BTN.CANCELAR);
    estilizaBoton("#btnRecargarGNRC_COB", BTN.ACTUALIZAR_RECARGAR);

    saltoSiguiente("#txtNumInscripcionGNRC_COB", "#btnBuscarGNRC_COB", 'num');
    buscaEscogeSuministro({
        input: '#txtNumInscripcionGNRC_COB',
        btn: '#btnBuscarGNRC_COB'
    });
    crearDialogMensajeConfirmacion("#dialog-cerrarGNRC_COB", null, function () {
        cerrarPestania();
    }, null, "&#191;DESEA CERRAR LA VENTANA DE GENERAR NOTA REGULARIZACI\xD3N CONTABILIDAD?");

}

function asignarEventosGNRC_COB() {
    $("#btnRecargarGNRC_COB").click(function () {
        cargaDinamicoComercial($("#idFlujoGNRC_COB").val(), "recargar", "#divPadreGNRC_COB");
    });

    $("#btnCerrarGNRC_COB").click(function () {
        $("#dialog-cerrarGNRC_COB").dialog('open');
    });

    $("#btnBuscarGNRC_COB").click(function () {
        if ($.trim($("#txtNumInscripcionGNRC_COB").val()).length === 0) {
            $("#mensajeGNRC_COB").html("<span class='lbFracaso'>INGRESE N&Uacute;MERO DE SUMINISTRO</span>");
            $("#txtNumInscripcionGNRC_COB").focus();
            return;
        } else {
            buscar_CuentaCorriente_GNRC_COB($("#txtNumInscripcionGNRC_COB").val());
        }
    });
}

function iniciarGNRC_COB() {
    $("#txtNumInscripcionGNRC_COB").focus();
    $("#trEstablecimientoGNRC_COB").hide();
    $(".classTDSuministroPrincipalGNRC_COB").hide();
}

function llenarDatosGNRC_COB(datos) {
    $("#txtNumInscripcion2GNRC_COB").html(datos.num_inscrip);
    $("#txtCodCatGNRC_COB").html(datos.cod_catastral);
    $("#txtNumContratoGNRC_COB").html(datos.contrato);
    $("#txtDireccionGNRC_COB").html(datos.direccion);
    $("#txtEstadoGNRC_COB").html(datos.servicio_activo);
    $("#txtNombreGNRC_COB").html(datos.tipo_documento + " - " + datos.nro_cliente + " - " + datos.nombre);
    $("#txtTipoServicioGNRC_COB").html(datos.tipo_servicio);
    $("#txtTipoSuministroGNRC_COB").html(datos.tipo_suministro);
    $("#txtSituacionGNRC_COB").html(datos.habilitado);
    $("#txtSituConeAguaGNRC_COB").html(datos.situConeAgua);
    $("#txtSituConeDesaGNRC_COB").html(datos.situConeDesague);
    $("#txtEstadoFacturacionGNRC_COB").html(datos.estadoFacturacion);
    $("#txtEstadoTomaLecturaGNRC_COB").html(datos.estadoTomaLectura);
    $("#txtEstadoPredioGNRC_COB").html(datos.estadoPredio);
    $("#txtNumMedidorGNRC_COB").html(datos.numMedidor);
    $("#txtCategoriasGNRC_COB").html(datos.categorias);
    $("#txtVolPromGNRC_COB").html(datos.volumenPromedio === -1 ? "SIN VOL.PROM." : Number(datos.volumenPromedio).toFixed(2));
    if(datos.numInscripcionPadre !== undefined && datos.numInscripcionPadre !== null){
        $("#txtNumInscripcionPadre2GNRC_COB").html(datos.numInscripcionPadre);
        $(".classTDSuministroPrincipalGNRC_COB").show();
    }else{
        $(".classTDSuministroPrincipalGNRC_COB").hide();
    }
    if(datos.establecimientoSuministro !== undefined && datos.establecimientoSuministro !== null){
        $("#txtEstablecimientoGNRC_COB").html(datos.establecimientoSuministro);
        $("#trEstablecimientoGNRC_COB").show();
    }else{
        $("#trEstablecimientoGNRC_COB").hide();
    }
    if (!isNaN(datos.saldoFavor)) {
        $("#txtSaldoFavorGNRC_COB").html(Number(datos.saldoFavor).toFixed(2));
    } else {
        $("#txtSaldoFavorGNRC_COB").html(datos.saldoFavor);
    }
    $("#txtCicloGNRC_COB").html(datos.ciclo);
    $("#txtGrupoSuministroGNRC_COB").html(datos.grupoSuministro);
    $("#txtMesesDeudaSuministroGNRC_COB").html(datos.mesesDeudaSuministro);
    $("#txtTipoEstratoSocioEconomicoSuministroGNRC_COB").html(datos.tipoEstratoSocioEconomico);
    $("#txtEnConsumoAtribuibleGNRC_COB").html(datos.enConsumoAtribuible);
    $("#txtSuministroSubsidiadoGNRC_COB").html(datos.suministroSubsidiado);
    $("#txtFechaVigenciaSubsidioGNRC_COB").html(datos.fechaVigenciaSubsidio);
    $("#txtNumeroFactibilidadGNRC_COB").html(datos.numFactibilidad);
    $("#txtPredioHabitadoGNRC_COB").html(datos.predioHabitado);
    $("#txtEnProyectoOTASSGNRC_COB").html(datos.enProyectoOtass);
    $("#txtInstitucionEducativaGNRC_COB").html(datos.esInstitucionEducativa);
    $("#txtFacturacionVMAGNRC_COB").html(datos.facturacionVMA);
    //OBTENIENDO SALDO CTA CTE
    var saldoCtaCte = null;
    var lista_cuenta_corriente = datos.data;
    if (lista_cuenta_corriente !== null) {
        var tamanioListaCtaCte = lista_cuenta_corriente.length
        var j = 0;
        for (var i in lista_cuenta_corriente) {
            if(j == (tamanioListaCtaCte -1)){
                saldoCtaCte = eval(lista_cuenta_corriente[i].saldo).toFixed(2);
                break;
            }
            j = j + 1;
        }
    }
    $("#txtSaldoCtaCteGNRC_COB").val(saldoCtaCte);
    var montos = datos.montos;
    //Negociables
    $("#lblMPensionesGNRC_COB").html(Number(montos.recibosFacturacion).toFixed(2));
    $("#lblMNotasGNRC_COB").html(Number(montos.recibosNota).toFixed(2));
    $("#lblMCuotasFactGNRC_COB").html(Number(montos.cuotasFacturadas).toFixed(2));
    $("#lblMNotasCobranzaGNRC_COB").html(Number(montos.notasCobranza).toFixed(2));
    var montoNegociable = Number(parseFloat(montos.recibosNota) + parseFloat(montos.recibosFacturacion) + parseFloat(montos.cuotasFacturadas) + parseFloat(montos.notasCobranza)).toFixed(2);
    $("#lblMNegoGNRC_COB").html(montoNegociable);
    //No negociables
    $("#lblMJudicialesGNRC_COB").html(Number(montos.recibosJudicial).toFixed(2));
    $("#lblMReclamoGNRC_COB").html(Number(montos.recibosReclamo).toFixed(2));
    var montoNONegociable = Number(parseFloat(montos.recibosJudicial) + parseFloat(montos.recibosReclamo)).toFixed(2);
    $("#lblMNoNegoGNRC_COB").html(montoNONegociable);
    //convenios
    $("#lblMConvConexionGNRC_COB").html(Number(montos.cuotasPendientesConvConexion).toFixed(2));
    $("#lblMConvDeudaGNRC_COB").html(Number(montos.cuotasPendientesConvDeuda).toFixed(2));
    var montoConvenios = Number(parseFloat(montos.cuotasPendientesConvConexion) + parseFloat(montos.cuotasPendientesConvDeuda)).toFixed(2);
    $("#lblMConvGNRC_COB").html(montoConvenios);
    //saneamiento
    var montoSaneamiento = Number(montos.recibosSaneamiento).toFixed(2);
    $("#lblMSaneamientoGNRC_COB").html(montoSaneamiento);
    //Responsabilidad de Pago
    var montoResponsabilidadPago = Number(montos.recibosResponsabilidadPago).toFixed(2);
    $("#lblMResponsabilidadPagoGNRC_COB").html(montoResponsabilidadPago);
    //cargos a facturar
    $("#lblMCargosFactGNRC_COB").html(Number(montos.cargosPorFacturar).toFixed(2));
    //TOTAL DEUDA
    var totalDeuda = Number(parseFloat(montoNegociable)+parseFloat(montoNONegociable)+parseFloat(montoConvenios)+parseFloat(montoSaneamiento)).toFixed(2);
    $("#txtTotalDeudaGNRC_COB").val(totalDeuda);
    //SIN DETALLE
    var sinDetalle = Number(Math.abs(parseFloat(saldoCtaCte) - parseFloat(totalDeuda))).toFixed(2);
    $("#txtSinDetalleGNRC_COB").val(sinDetalle);
}

function buscar_CuentaCorriente_GNRC_COB(num_inscripc) {
    ajaxGeneral("buscarCuentaCorrienteSuministro.htm", {
        numInscripcion: num_inscripc
    },
    function () {
        setMensaje("#mensajeGNRC_COB", "BUSCANDO SUMINISTRO... ", 1);
        $("#btnBuscarGNRC_COB").button('option', 'disabled', true);
        $("#divDatosGNRC_COB label").html("");
        $("#divMontosGNRC_COB label").html("");
        $("#txtSaldoCtaCteGNRC_COB").val("");
        $("#txtTotalDeudaGNRC_COB").val("");
        $("#txtSinDetalleGNRC_COB").val("");
    },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (msg, datat) {
                            $("#mensajeGNRC_COB").html(msg);
                            $("#txtNumInscripGNRC_COB").val(num_inscripc);
                            var datos = JSON.parse(datat);
                            llenarDatosGNRC_COB(datos);

                            var lista_cuenta_corriente = datos.data;
                            if (lista_cuenta_corriente !== null) {
                                for (var i in lista_cuenta_corriente) {
                                    var le = "";
                                    if (lista_cuenta_corriente[i].estadoProceso === "1") {
                                        le = " <spam style='color:red'> - PJ(" + lista_cuenta_corriente[i].idProceso + ")</spam>";
                                    }

                                    if (lista_cuenta_corriente[i].flagSaneado) {
                                        le = le + " <spam style='color:red'> - S</spam>";
                                    }
                                    lista_cuenta_corriente[i].id = lista_cuenta_corriente[i].id_corr;
                                    //lista_cuenta_corriente[i].concepto_cuenta = "<a target='new' href='seguridadComercial/ctacte/"+lista_cuenta_corriente[i].id_corr+".htm'>"+lista_cuenta_corriente[i].concepto_cuenta+"</a>";
                                    //lista_cuenta_corriente[i].concepto_cuenta = "" ;
                                    lista_cuenta_corriente[i].estado_anexo = lista_cuenta_corriente[i].estado_anexo + le;
                                    lista_cuenta_corriente[i].cargo = eval(lista_cuenta_corriente[i].cargo).toFixed(2);
                                    lista_cuenta_corriente[i].abono = eval(lista_cuenta_corriente[i].abono).toFixed(2);
                                    lista_cuenta_corriente[i].saldo = eval(lista_cuenta_corriente[i].saldo).toFixed(2);
                                    lista_cuenta_corriente[i].flagSaneadoOculto = lista_cuenta_corriente[i].flagSaneado;
                                    lista_cuenta_corriente[i].flagJudicialOculto = lista_cuenta_corriente[i].flagJudicial;
                                    lista_cuenta_corriente[i].flagSaneado = lista_cuenta_corriente[i].flagSaneado ? "<input type='checkbox' checked onClick='this.checked= !this.checked'>" : "<input type='checkbox' onClick='this.checked= !this.checked'>";
                                    lista_cuenta_corriente[i].flagJudicial = lista_cuenta_corriente[i].flagJudicial ? "<input type='checkbox' checked onClick='this.checked= !this.checked'>" : "<input type='checkbox' onClick='this.checked= !this.checked'>";
                                }
                                lista_cuenta_corriente.sort(sortById);
                                lista_cuenta_corriente.reverse();
                            //$("#txtNumInscripcionGNRC_COB").val(''); 
                            }
                            $("#txtNumInscripcionGNRC_COB").focus();

                        },
                        function (msg) {
                            $("#mensajeGNRC_COB").html(msg);
                            $("#txtNumInscripcionGNRC_COB").focus();
                        },
                        function (msg) {
                            $("#mensajeGNRC_COB").html(msg);
                            $("#txtNumInscripcionGNRC_COB").focus();
                        });
            }, function () {
    }, function () {
        $("#btnBuscarGNRC_COB").button('option', 'disabled', false);
    });

}