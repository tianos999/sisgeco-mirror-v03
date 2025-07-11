var AGUA_DESAGUE = 1;
var AGUA = 2;
var DESAGUE = 3;

function inicia_adminDesagueIndustrialSuministro_ADISD_VMA(lista, lista_estado_inspeccion, fechaActual, listaSituacionAguaDatComp, listaMarcoTapaAguaDatComp, listaMaterialDesagueDatComp, listaUbicacionCajaDesagueDatComp, listaEstado, listaTipoCaja, estadoInspeccion, listaTipoTomaMuestra) {

    crearComponentesADISD_VMA(lista, lista_estado_inspeccion, fechaActual, listaSituacionAguaDatComp, listaMarcoTapaAguaDatComp, listaMaterialDesagueDatComp, listaUbicacionCajaDesagueDatComp, listaEstado, listaTipoCaja, listaTipoTomaMuestra);
    asignarEventosADISD_VMA();
    console.log("estadoInspeccion: "+estadoInspeccion);
    //bloquear_CajasADISD_VMA(estadoInspeccion);
    $("#filaEstadoInspeccion").hide();
    if ($("#txtidInspeccionADISD_VMA").val() !== 'POR GENERAR'){
        mostrarInspeccionADISD_VMA($("#txtidInspeccionADISD_VMA").val());
        bloquear_CajasADISD_VMA(true);
    }else{
        setMensaje("#mensajeADISD_VMA", "LLENE LOS DATOS DE LA INSPECCI&Oacute;N DE DESAGUE INDUSTRIAL", 1);
        asignarValorAC("#txtidEstadoInspeccionADISD_VMA", "#txtDescEstadoInspeccionADISD_VMA", 1);
    }
    $("#tabsADI_Mac").crearTabs();
    $('#tabsADI_Mac').tabs("option", "selected", 0);
}

function crearComponentesADISD_VMA(lista_desagueIndustrial, lista_estado_inspeccion, fechaActual, listaSituacionAguaDatComp, listaMarcoTapaAguaDatComp, listaMaterialDesagueDatComp, listaUbicacionCajaDesagueDatComp, listaEstado, listaTipoCaja, listaTipoTomaMuestra) {

    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoADISD_VMA", null, function() {
        reiniciarADISD_VMA();
    }, null, "&#191;DESEA RECARGAR PARA BUSCAR CONEXIONES DE UN NUEVO SUMINISTRO?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarADISD_VMA", null,
            function() {
                $("#dialog-ConfirmaGuardarADISD_VMA").dialog("close");
                guardarInspeccionADISD_VMA();
            }, null, "&#191;ESTA SEGURO QUE DESEA ACTUALIZAR?");

    $("#btnRegresarADISD_VMA").button();
    $("#btnGuardarADISD_VMA").button();
    estilizaBoton("#btnGuardarADISD_VMA", BTN.GUARDAR);
    estilizaBoton("#btnBuscarADISD_VMA", BTN.BUSCAR);
    estilizaBoton("#btnCerrarADISD_VMA", BTN.CANCELAR);
    estilizaBoton("#btnRegresarADISD_VMA", BTN.ATRAS_REGRESAR);
    // cargaDataAutoComp(lista_desagueIndustrial, "#txtIdDesagueIndustrialADISD_VMA", "#txtDescDesagueIndustrialADISD_VMA","#txtidEstadoInspeccionADISD_VMA", null,null, "3003");
    cargaDataAutoComp(lista_estado_inspeccion, "#txtidEstadoInspeccionADISD_VMA", "#txtDescEstadoInspeccionADISD_VMA", "#txtFechaTomaResultadosADISD_VMA", null, null, "4014");
    cargaDataAutoComp(listaSituacionAguaDatComp, "#txtConexDesagueADISD_VMA", "#txtConexDesagueDescADISD_VMA", "#txt_marco_tapa_desague_SD_VMA", null, null, "3003");
    cargaDataAutoComp(listaMarcoTapaAguaDatComp, "#txt_marco_tapa_desague_SD_VMA", "#txt_marco_tapa_desague_desc_SD_VMA", "#txt_material_desague_SD_VMA", null, null, "3037");
    cargaDataAutoComp(listaMaterialDesagueDatComp, "#txt_material_desague_SD_VMA", "#txt_material_desc_SD_VMA", "#txt_ubicacion_desague_SD_VMA", null, null, "3014");
    cargaDataAutoComp(listaUbicacionCajaDesagueDatComp, "#txt_ubicacion_desague_SD_VMA", "#txt_ubicacion_desc_SD_VMA", "#txtEstadoCajaDesagueADISD_VMA", null, null, "3027");
    cargaDataAutoComp(listaEstado, "#txtEstadoCajaDesagueADISD_VMA", "#txtEstadoCajaDesagueDescADISD_VMA", "#txt_tipo_caja_desague_SD_VMA", null, null, "3041");
    cargaDataAutoComp(listaTipoCaja, "#txt_tipo_caja_desague_SD_VMA", "#txt_tipo_caja_desc_desague_SD_VMA", "#txt_tipo_toma_muestra_SD_VMA", null, null, "3042");
    cargaDataAutoComp(listaTipoTomaMuestra, "#txt_tipo_toma_muestra_SD_VMA", "#txt_tipo_toma_muestra_desc_desague_SD_VMA", "#txtCostoInsInopinadaADISD_VMA", null, null, "9057");

    //registrarFechasDependientes("#txtFechaTomaResultadosADISD_VMA",null, null,null ,null, false);
    $("#txtFechaTomaResultadosADISD_VMA").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(dateText, inst) {
            $("#txtFechaTomaResultadosADISD_VMA").valid();
        }
    });
    $("#txtHoraInspeccionADISD_VMA").mask("Hn:Nn xy");
    $("#txtFechaComunicacionResultadoADISD_VMA").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(dateText, inst) {
            $("#txtFechaComunicacionResultadoADISD_VMA").valid();
        }
    }); 
}

function asignarEventosADISD_VMA() {
    saltoSiguiente("#txtFechaTomaResultadosADISD_VMA", "#txtHoraInspeccionADISD_VMA");
    saltoSiguiente("#txtHoraInspeccionADISD_VMA", "#txtConexDesagueADISD_VMA");
    saltoSiguiente("#txtConexDesagueADISD_VMA", "#txt_marco_tapa_desague_SD_VMA", 'num');
    saltoSiguiente("#txt_marco_tapa_desague_SD_VMA", "#txt_material_desague_SD_VMA", 'num');
    saltoSiguiente("#txt_material_desague_SD_VMA", "#txt_ubicacion_desague_SD_VMA", 'num');
    saltoSiguiente("#txt_ubicacion_desague_SD_VMA", "#txtEstadoCajaDesagueADISD_VMA");
    saltoSiguiente("#txtEstadoCajaDesagueADISD_VMA", "#txt_tipo_caja_desague_SD_VMA");
    saltoSiguiente("#txt_tipo_caja_desague_SD_VMA", "#txt_tipo_toma_muestra_SD_VMA");
    saltoSiguiente("#txt_tipo_toma_muestra_SD_VMA", "#txtCostoInsInopinadaADISD_VMA");
    saltoSiguiente("#txtCostoInsInopinadaADISD_VMA", "#txtFechaComunicacionResultadoADISD_VMA");
    saltoSiguiente("#txtFechaComunicacionResultadoADISD_VMA","#chkTrampaGrasa_VMA");
    saltoSiguiente("#chkTrampaGrasa_VMA", "#chkPuntoMuestreoGrasa_VMA");
    saltoSiguiente("#chkPuntoMuestreoGrasa_VMA", "#btnRegresarADISD_VMA");

    $("#btnGuardarADISD_VMA").click(function() {        
        if (evaluarCamposGuardarADISD_VMA())
            $("#dialog-ConfirmaGuardarADISD_VMA").dialog("open");
    });
    $("#btnRegresarADISD_VMA").click(function() {
        var data = {
            num_inscripcion: $("#txtnum_inscripcionADISD_VMA").val()
        };
        cargaDinamicoComercial($("#idFlujo_ADISD_VMA").val(), "regresar", "#divAdminSumin_ADIS_VMA", data);
    });

    $("#txtHoraInspeccionADISD_VMA").keypress(function(event) {
        if (event.which == 13 || event.keyCode == 9) {
            if (validaHora(this, this.value, "#txtFormatoADISD_VMA")) {
                $("#txt_ayg_ADISD_VMA").focus();
            } else {
                $("#txtHoraInspeccionADISD_VMA").focus();
            }
            return false;
        }
    });    
}

function evaluarCamposGuardarADISD_VMA() {    
    var verificar_ADISD_VMA = [
        {
            id: "#txtidEstadoInspeccionADISD_VMA",
            descripcion: "ID_ESTADO_INSPECCI\xD3N"
        },
        {
            id: "#txtFechaTomaResultadosADISD_VMA",
            descripcion: "FECHA_DE_TOMA_DE_MUESTRA"
        },
        {
            id: "#txtHoraInspeccionADISD_VMA",
            descripcion: "HORA_INSPECCI\xD3N"
        },
        {
            id: "#txt_nombres_apellidos_operador_ADISD_VMA",
            descripcion: "OPERADOR"
        },
        {
            id: "#txtConexDesagueADISD_VMA",
            descripcion: "CONEXION"
        },
        {
            id: "#txt_marco_tapa_desague_SD_VMA",
            descripcion: "MARCO_TAPA"
        },
        {
            id: "#txt_material_desague_SD_VMA",
            descripcion: "MATERIAL_CAJA"
        },
        {
            id: "#txt_ubicacion_desague_SD_VMA",
            descripcion: "UBICACION_CAJA"
        },
        {
            id: "#txtEstadoCajaDesagueADISD_VMA",
            descripcion: "ESTADO_CAJA"
        },
        {
            id: "#txt_tipo_caja_desague_SD_VMA",
            descripcion: "TIPO_CAJA"
        },
        {
            id: "#txt_tipo_toma_muestra_SD_VMA",
            descripcion: "TIPO_DE_TOMA_DE_MUESTRA"
        },
        {
            id: "#txtCostoInsInopinadaADISD_VMA",
            descripcion: "COSTO_INOPINADO"
        },
        {
            id: "#txt_dqo_ADISD_VMA",
            descripcion: "DQO"
        },
        {
            id: "#txt_ayg_ADISD_VMA",
            descripcion: "AYG"
        },
        {
            id: "#txt_sst_ADISD_VMA",
            descripcion: "SST"
        },
        {
            id: "#txtFechaComunicacionResultadoADISD_VMA",
            descripcion: "FECHA_DE_COMUNICACION_DE_RESULTADOS"
        }
    ];  
    verificar_ADISD_VMA = verificar_ADISD_VMA.concat([
        {id: "#txtAluminioADISD_VMA", descripcion: "ALUMINIO"},
        {id: "#txtArsenicoADISD_VMA", descripcion: "ARS\xC9NICO"},
        {id: "#txtBoroADISD_VMA", descripcion: "BORO"},
        {id: "#txtCadmioADISD_VMA", descripcion: "CADMIO"},
        {id: "#txtCianuroADISD_VMA", descripcion: "CIANURO"},
        {id: "#txtCobreADISD_VMA", descripcion: "COBRE"},
        {id: "#txtCromoExaADISD_VMA", descripcion: "COBRE_EXAVALENTE"},
        {id: "#txtCromoTotADISD_VMA", descripcion: "CROMO_TOTAL"},
        {id: "#txtManganesoADISD_VMA", descripcion: "MANGANESO"},
        {id: "#txtMercurioADISD_VMA", descripcion: "MERCURIO"},
        {id: "#txtNiquelADISD_VMA", descripcion: "NIQUEL"},
        {id: "#txtPlomoADISD_VMA", descripcion: "PLOMO"},
        {id: "#txtSulfatosADISD_VMA", descripcion: "SULFATOS"},
        {id: "#txtSulfurosADISD_VMA", descripcion: "SULFUROS"},
        {id: "#txtZincADISD_VMA", descripcion: "ZINC"},
        {id: "#txtNitrogenoAmoADISD_VMA", descripcion: "NITROGENO_AMONIACAL"},
        {id: "#txtPhADISD_VMA", descripcion: "PH"},
        {id: "#txtSolidosSedADISD_VMA", descripcion: "SOLIDOS_SEDIMENTALES"},
        {id: "#txtTempADISD_VMA", descripcion: "TEMPERATURA"}
    ]);    
    var mensaje = evaluarCamposVacios(verificar_ADISD_VMA);
    if ($.trim(mensaje).length !== 0) {
        setMensaje("#mensajeADISD_VMA", "CAMPOS FALTANTES: " + mensaje, 3);       
        return false;
    } else {
        setMensaje("#mensajeADISD_VMA", "", 0);        
        return true;
    }
}

function mostrarInspeccionADISD_VMA(id_inspeccion) {
    ajaxGeneral("cargarDetalle_InspeccionDesaIndusSuministro.htm", {
        id: id_inspeccion
    },
    function() {        
        $("#mensajeADISD_VMA").html("<span class='lbinfo2'>BUSCANDO SUMINISTRO...</span>");                              
    },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(msg, data) {
                            var datax = JSON.parse(data);
                            var tbDesIndIns = datax.tbDesIndIns;
                            var tbDesIndInsAne02 = datax.tbDesIndInsAne02;
                            $("#mensajeADISD_VMA").html(msg);
                            asignarValorAC("#txtidEstadoInspeccionADISD_VMA", "#txtDescEstadoInspeccionADISD_VMA", tbDesIndIns.idEstadoDesagueIndustrialInspeccionT);
                            llenarCamposDatosGenerales_ADISD(tbDesIndIns);
                            if(tbDesIndInsAne02 == undefined || tbDesIndInsAne02 == null ){
                                setMensaje("#mensajeADISD_VMA", "INSPECCION NO TIENE DATOS EN ANEXO 02",3);
                            }else{
                                llenarCamposDatosAnexos_ADISD(tbDesIndInsAne02);
                            }
                            
                            /*if (tbDesIndIns.idEstadoDesagueIndustrialInspeccionT !== '1') bloquear_CajasADISD_VMA(true);
                            else $("#btnGuardarADISD_VMA").button("option", "disabled", false);*/                            
                        },
                        function(msg) {$("#mensajeADISD_VMA").html(msg);}, 
                        function(msg) {$("#mensajeADISD_VMA").html(msg);}
                );
            },
            function() {},
            function() {}
    );
}
function bloquear_CajasADISD_VMA(boo) {
    radco("#txtFechaTomaResultadosADISD_VMA", boo);   
    radco("#txtFechaComunicacionResultadoADISD_VMA", boo); 
    radco("#txtHoraInspeccionADISD_VMA", boo);
    radco("#txt_dbo_ADISD_VMA", boo);
    radco("#txt_dqo_ADISD_VMA", boo);
    radco("#txt_ayg_ADISD_VMA", boo);
    radco("#txt_sst_ADISD_VMA", boo);
    adcoui("#btnGuardarADISD_VMA", !boo);
    adco("#txtConexDesagueADISD_VMA", !boo);
    adco("#txt_marco_tapa_desague_SD_VMA", !boo);
    adco("#txt_material_desague_SD_VMA", !boo);
    adco("#txt_ubicacion_desague_SD_VMA", !boo);
    adco("#txtEstadoCajaDesagueADISD_VMA", !boo);
    adco("#txt_tipo_caja_desague_SD_VMA", !boo);
    adco("#txt_tipo_toma_muestra_SD_VMA", !boo);
    adco("#chkTrampaGrasa_VMA", !boo);
    adco("#chkPuntoMuestreoGrasa_VMA", !boo);
    adco("#chkCandidatoCorte_VMA", boo);
    radco(".clCajasAne02", boo);
    //if(!boo)$("#txtFechaTomaResultadosADISD_VMA").focus();    
}

function actualizarADISD_VMA(id_inspeccion) {
    var data = {id: id_inspeccion};
    cargaDinamicoComercial($("#idFlujo_ADISD_VMA").val(), "accionActualizarInspeccionIndustrial", "#divAdminSumin_ADISD_VMA", data);
}

function guardarInspeccionADISD_VMA() {

    ajaxGeneral("guardarInspeccionDesagueIndustrial.htm", {
        num_inscripcion: $("#txtnum_inscripcionADISD_VMA").val(),
        fecha_inspeccion: $("#txtFechaTomaResultadosADISD_VMA").val(),
        hora_inspeccion: $("#txtHoraInspeccionADISD_VMA").val(),
        //estado_inspeccion:$("#txtidEstadoInspeccionADISD_VMA").val(),
        ayg: $("#txt_ayg_ADISD_VMA").val(),
        dbo: $("#txt_dbo_ADISD_VMA").val(),
        dqo: $("#txt_dqo_ADISD_VMA").val(),
        sst: $("#txt_sst_ADISD_VMA").val(),
        id: $("#txtidInspeccionADISD_VMA").val(),
        conexion: $("#txtConexDesagueADISD_VMA").val(),
        marcoTapa: $("#txt_marco_tapa_desague_SD_VMA").val(),
        material: $("#txt_material_desague_SD_VMA").val(),
        ubicacion: $("#txt_ubicacion_desague_SD_VMA").val(),
        estadoCaja: $("#txtEstadoCajaDesagueADISD_VMA").val(),
        tipoCaja: $("#txt_tipo_caja_desague_SD_VMA").val(),
        idTipoTomaMuestra: $("#txt_tipo_toma_muestra_SD_VMA").val(),
        trampaGrasa: $("#chkTrampaGrasa_VMA").is(":checked"),
        existePuntoMuestreo: $("#chkPuntoMuestreoGrasa_VMA").is(":checked"),
        dni_operador: $("#txt_dni_operador_ADISD_VMA").val(),
        nombres_apellidos_operador: $("#txt_nombres_apellidos_operador_ADISD_VMA").val(),
        costoInspeccionInopinada: $("#txtCostoInsInopinadaADISD_VMA").val(),
        fecha_comunicacion_resultados:$("#txtFechaComunicacionResultadoADISD_VMA").val(),
        aluminio: $("#txtAluminioADISD_VMA").val(),
        arsenico: $("#txtArsenicoADISD_VMA").val(),
        boro: $("#txtBoroADISD_VMA").val(),
        cadmio: $("#txtCadmioADISD_VMA").val(),
        cianuro: $("#txtCianuroADISD_VMA").val(),
        cobre: $("#txtCobreADISD_VMA").val(),
        cromoExavalente: $("#txtCromoExaADISD_VMA").val(),
        cromoTotal: $("#txtCromoTotADISD_VMA").val(),
        manganeso: $("#txtManganesoADISD_VMA").val(),
        mercurio: $("#txtMercurioADISD_VMA").val(),
        niquel: $("#txtNiquelADISD_VMA").val(),
        plomo: $("#txtPlomoADISD_VMA").val(),
        sulfatos: $("#txtSulfatosADISD_VMA").val(),
        sulfuros: $("#txtSulfurosADISD_VMA").val(),
        zinc: $("#txtZincADISD_VMA").val(),
        nitrogenoAmoniacal: $("#txtNitrogenoAmoADISD_VMA").val(),
        ph: $("#txtPhADISD_VMA").val(),
        solidosSedimentables: $("#txtSolidosSedADISD_VMA").val(),
        temperatura: $("#txtTempADISD_VMA").val()
    }, function() {
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(msg, datat) {
            $("#mensajeADISD_VMA").html(msg);
            $("#btnGuardarADISD_VMA").button("option", "disabled", true);
            var miDatare = JSON.parse(datat);
            $("#txtidInspeccionADISD_VMA").val(miDatare.idInspeccion);
            $("#txtFactorAjusteADISD_VMA").val(miDatare.factorAjuste+" %");
            bloquear_CajasADISD_VMA(true);
        }, function(msg) {
            $("#mensajeADISD_VMA").html(msg);
        }, function(msg) {
            $("#mensajeADISD_VMA").html(msg);
        });
    }, 
    function() {}, 
    function() {},
    true);
}
function cargarValoresAutoComplete_ADISD() {
    
    asignarValorAC("#txtConexDesagueADISD_VMA", "#txtConexDesagueDescADISD_VMA", $("#txtConexDesagueADISD_VMA").val());
    asignarValorAC("#txt_marco_tapa_desague_SD_VMA", "#txt_marco_tapa_desague_desc_SD_VMA", $("#txt_marco_tapa_desague_SD_VMA").val());
    asignarValorAC("#txt_material_desague_SD_VMA", "#txt_material_desc_SD_VMA", $("#txt_material_desague_SD_VMA").val());
    asignarValorAC("#txt_ubicacion_desague_SD_VMA", "#txt_ubicacion_desc_SD_VMA", $("#txt_ubicacion_desague_SD_VMA").val());
    asignarValorAC("#txtEstadoCajaDesagueADISD_VMA", "#txtEstadoCajaDesagueDescADISD_VMA", $("#txtEstadoCajaDesagueADISD_VMA").val());
    asignarValorAC("#txt_tipo_caja_desague_SD_VMA", "#txt_tipo_caja_desc_desague_SD_VMA", $("#txt_tipo_caja_desague_SD_VMA").val());
    asignarValorAC("#txt_tipo_toma_muestra_SD_VMA", "#txt_tipo_toma_muestra_desc_desague_SD_VMA", $("#txt_tipo_toma_muestra_SD_VMA").val());
}

function llenarCamposDatosGenerales_ADISD(tbDesIndIns) {
    $("#txtIdInspeccionADISD_VMA").val(tbDesIndIns.idCorrDesagueIndustrialInspeccion);
    $("#txtFechaTomaResultadosADISD_VMA").val(tbDesIndIns.fechaInspeccion);
    $("#txtHoraInspeccionADISD_VMA").val(tbDesIndIns.horaInspeccion);
    $("#txt_dbo_ADISD_VMA").val(tbDesIndIns.dbo);
    $("#txt_dqo_ADISD_VMA").val(tbDesIndIns.dqo);
    $("#txt_ayg_ADISD_VMA").val(tbDesIndIns.ayg);
    $("#txt_sst_ADISD_VMA").val(tbDesIndIns.sst);
    $("#txtFactorAjusteADISD_VMA").val(tbDesIndIns.factorAjuste+" %");
    $("#txtFechaComunicacionResultadoADISD_VMA").val(tbDesIndIns.fechaComunicacionResultado);
}

function llenarCamposDatosAnexos_ADISD(tbDesIndInsAne02){
    $("#txtCostoInsInopinadaADISD_VMA").val(tbDesIndInsAne02.costoInspeccionInopinada);
    $("#txtAluminioADISD_VMA").val(tbDesIndInsAne02.aluminio);
    $("#txtArsenicoADISD_VMA").val(tbDesIndInsAne02.arsenico);
    $("#txtBoroADISD_VMA").val(tbDesIndInsAne02.boro);
    $("#txtCadmioADISD_VMA").val(tbDesIndInsAne02.cadmio);
    $("#txtCianuroADISD_VMA").val(tbDesIndInsAne02.cianuro);
    $("#txtCobreADISD_VMA").val(tbDesIndInsAne02.cobre);
    $("#txtCromoExaADISD_VMA").val(tbDesIndInsAne02.cromoExavalente);
    $("#txtCromoTotADISD_VMA").val(tbDesIndInsAne02.cromoTotal);
    $("#txtManganesoADISD_VMA").val(tbDesIndInsAne02.manganeso);
    $("#txtMercurioADISD_VMA").val(tbDesIndInsAne02.mercurio);
    $("#txtNiquelADISD_VMA").val(tbDesIndInsAne02.niquel);
    $("#txtPlomoADISD_VMA").val(tbDesIndInsAne02.plomo);
    $("#txtSulfatosADISD_VMA").val(tbDesIndInsAne02.sulfatos);
    $("#txtSulfurosADISD_VMA").val(tbDesIndInsAne02.sulfuros);
    $("#txtZincADISD_VMA").val(tbDesIndInsAne02.zinc);
    $("#txtNitrogenoAmoADISD_VMA").val(tbDesIndInsAne02.nitrogenoAmoniacal);
    $("#txtPhADISD_VMA").val(tbDesIndInsAne02.ph);
    $("#txtSolidosSedADISD_VMA").val(tbDesIndInsAne02.solidosSedimentables);
    $("#txtTempADISD_VMA").val(tbDesIndInsAne02.temperatura);  
    $("#chkCandidatoCorte_VMA").attr("checked",tbDesIndInsAne02.flagCandidatoCorte);   
    console.log("flagCandidatoCorte: "+tbDesIndInsAne02.flagCandidatoCorte);
}

