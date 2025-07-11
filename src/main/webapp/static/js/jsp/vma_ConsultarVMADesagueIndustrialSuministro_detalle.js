var AGUA_DESAGUE = 1;
var AGUA = 2;
var DESAGUE = 3;

function inicia_adminDesagueIndustrialSuministro_CONSULTARDISD_VMA(lista, lista_estado_inspeccion, fechaActual, listaSituacionAguaDatComp, listaMarcoTapaAguaDatComp, listaMaterialDesagueDatComp, listaUbicacionCajaDesagueDatComp, listaEstado, listaTipoCaja, estadoInspeccion, listaTipoTomaMuestra) {

    crearComponentesCONSULTARDISD_VMA(lista, lista_estado_inspeccion, fechaActual, listaSituacionAguaDatComp, listaMarcoTapaAguaDatComp, listaMaterialDesagueDatComp, listaUbicacionCajaDesagueDatComp, listaEstado, listaTipoCaja, listaTipoTomaMuestra);
    asignarEventosCONSULTARDISD_VMA();
    console.log("estadoInspeccion: "+estadoInspeccion);
    $("#filaEstadoInspeccion_CONSULTARDISD_VMA").hide();
    if ($("#txtidInspeccionCONSULTARDISD_VMA").val() !== 'POR GENERAR'){
        mostrarInspeccionCONSULTARDISD_VMA($("#txtidInspeccionCONSULTARDISD_VMA").val());
        bloquear_CajasCONSULTARDISD_VMA(true);
    }else{
        setMensaje("#mensajeCONSULTARDISD_VMA", "LLENE LOS DATOS DE LA INSPECCI&Oacute;N DE DESAGUE INDUSTRIAL", 1);
        asignarValorAC("#txtidEstadoInspeccionCONSULTARDISD_VMA", "#txtDescEstadoInspeccionCONSULTARDISD_VMA", 1);
    }
    $("#tabsConsultarADI_Mac").crearTabs();
    $('#tabsConsultarADI_Mac').tabs("option", "selected", 0);
}

function crearComponentesCONSULTARDISD_VMA(lista_desagueIndustrial, lista_estado_inspeccion, fechaActual, listaSituacionAguaDatComp, listaMarcoTapaAguaDatComp, listaMaterialDesagueDatComp, listaUbicacionCajaDesagueDatComp, listaEstado, listaTipoCaja, listaTipoTomaMuestra) {

    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoCONSULTARDISD_VMA", null, function() {
        reiniciarCONSULTARDISD_VMA();
    }, null, "&#191;DESEA RECARGAR PARA BUSCAR CONEXIONES DE UN NUEVO SUMINISTRO?");
    $("#btnRegresarCONSULTARDISD_VMA").button();
    estilizaBoton("#btnBuscarCONSULTARDISD_VMA", BTN.BUSCAR);
    estilizaBoton("#btnCerrarCONSULTARDISD_VMA", BTN.CANCELAR);
    estilizaBoton("#btnRegresarCONSULTARDISD_VMA", BTN.ATRAS_REGRESAR);
    // cargaDataAutoComp(lista_desagueIndustrial, "#txtIdDesagueIndustrialCONSULTARDISD_VMA", "#txtDescDesagueIndustrialCONSULTARDISD_VMA","#txtidEstadoInspeccionCONSULTARDISD_VMA", null,null, "3003");
    cargaDataAutoComp(lista_estado_inspeccion, "#txtidEstadoInspeccionCONSULTARDISD_VMA", "#txtDescEstadoInspeccionCONSULTARDISD_VMA", "#txtFechaTomaResultadosCONSULTARDISD_VMA", null, null, "4014");
    cargaDataAutoComp(listaSituacionAguaDatComp, "#txtConexDesagueCONSULTARDISD_VMA", "#txtConexDesagueDescCONSULTARDISD_VMA", "#txt_marco_tapa_desague_CONSULTARDISD_VMA", null, null, "3003");
    cargaDataAutoComp(listaMarcoTapaAguaDatComp, "#txt_marco_tapa_desague_CONSULTARDISD_VMA", "#txt_marco_tapa_desague_desc_CONSULTARDISD_VMA", "#txt_material_desague_CONSULTARDISD_VMA", null, null, "3037");
    cargaDataAutoComp(listaMaterialDesagueDatComp, "#txt_material_desague_CONSULTARDISD_VMA", "#txt_material_desc_CONSULTARDISD_VMA", "#txt_ubicacion_desague_CONSULTARDISD_VMA", null, null, "3014");
    cargaDataAutoComp(listaUbicacionCajaDesagueDatComp, "#txt_ubicacion_desague_CONSULTARDISD_VMA", "#txt_ubicacion_desc_CONSULTARDISD_VMA", "#txtEstadoCajaDesagueCONSULTARDISD_VMA", null, null, "3027");
    cargaDataAutoComp(listaEstado, "#txtEstadoCajaDesagueCONSULTARDISD_VMA", "#txtEstadoCajaDesagueDescCONSULTARDISD_VMA", "#txt_tipo_caja_desague_CONSULTARDISD_VMA", null, null, "3041");
    cargaDataAutoComp(listaTipoCaja, "#txt_tipo_caja_desague_CONSULTARDISD_VMA", "#txt_tipo_caja_desc_desague_CONSULTARDISD_VMA", "#txt_tipo_toma_muestra_CONSULTARDISD_VMA", null, null, "3042");
    cargaDataAutoComp(listaTipoTomaMuestra, "#txt_tipo_toma_muestra_CONSULTARDISD_VMA", "#txt_tipo_toma_muestra_desc_desague_CONSULTARDISD_VMA", "#txtCostoInsInopinadaCONSULTARDISD_VMA", null, null, "9057");

    //registrarFechasDependientes("#txtFechaTomaResultadosCONSULTARDISD_VMA",null, null,null ,null, false);
    $("#txtFechaTomaResultadosCONSULTARDISD_VMA").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(dateText, inst) {
            $("#txtFechaTomaResultadosCONSULTARDISD_VMA").valid();
        }
    });
    $("#txtHoraInspeccionCONSULTARDISD_VMA").mask("Hn:Nn xy");
    $("#txtFechaComunicacionResultadoCONSULTARDISD_VMA").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(dateText, inst) {
            $("#txtFechaComunicacionResultadoCONSULTARDISD_VMA").valid();
        }
    });
}

function asignarEventosCONSULTARDISD_VMA() {
    saltoSiguiente("#txtFechaTomaResultadosCONSULTARDISD_VMA", "#txtHoraInspeccionCONSULTARDISD_VMA");
    saltoSiguiente("#txtHoraInspeccionCONSULTARDISD_VMA", "#txtConexDesagueCONSULTARDISD_VMA");
    saltoSiguiente("#txtConexDesagueCONSULTARDISD_VMA", "#txt_marco_tapa_desague_CONSULTARDISD_VMA", 'num');
    saltoSiguiente("#txt_marco_tapa_desague_CONSULTARDISD_VMA", "#txt_material_desague_CONSULTARDISD_VMA", 'num');
    saltoSiguiente("#txt_material_desague_CONSULTARDISD_VMA", "#txt_ubicacion_desague_CONSULTARDISD_VMA", 'num');
    saltoSiguiente("#txt_ubicacion_desague_CONSULTARDISD_VMA", "#txtEstadoCajaDesagueCONSULTARDISD_VMA");
    saltoSiguiente("#txtEstadoCajaDesagueCONSULTARDISD_VMA", "#txt_tipo_caja_desague_CONSULTARDISD_VMA");
    saltoSiguiente("#txt_tipo_caja_desague_CONSULTARDISD_VMA", "#txt_tipo_toma_muestra_CONSULTARDISD_VMA");
    saltoSiguiente("#txt_tipo_toma_muestra_CONSULTARDISD_VMA", "#txtCostoInsInopinadaCONSULTARDISD_VMA");
    saltoSiguiente("#txtCostoInsInopinadaCONSULTARDISD_VMA", "#txtFechaComunicacionResultadoCONSULTARDISD_VMA");
    saltoSiguiente("#txtFechaComunicacionResultadoCONSULTARDISD_VMA", "#chkTrampaGrasa_CONSULTARDISD_VMA");
    saltoSiguiente("#chkTrampaGrasa_CONSULTARDISD_VMA", "#chkPuntoMuestreoGrasa_CONSULTARDISD_VMA");
    saltoSiguiente("#chkPuntoMuestreoGrasa_CONSULTARDISD_VMA", "#btnRegresarCONSULTARDISD_VMA");

    $("#btnRegresarCONSULTARDISD_VMA").click(function() {
        var data = {
            num_inscripcion: $("#txtnum_inscripcionCONSULTARDISD_VMA").val()
        };
        cargaDinamicoComercial($("#idFlujo_CONSULTARDISD_VMA").val(), "regresar", "#divAdminSumin_CDESAIND_VMA", data);
    });

    $("#txtHoraInspeccionCONSULTARDISD_VMA").keypress(function(event) {
        if (event.which == 13 || event.keyCode == 9) {
            if (validaHora(this, this.value, "#txtFormatoCONSULTARDISD_VMA")) {
                $("#txt_ayg_CONSULTARDISD_VMA").focus();
            } else {
                $("#txtHoraInspeccionCONSULTARDISD_VMA").focus();
            }
            return false;
        }
    });    
}

function mostrarInspeccionCONSULTARDISD_VMA(id_inspeccion) {
    ajaxGeneral("cargarDetalle_InspeccionDesaIndusSuministro.htm", {
        id: id_inspeccion
    },
    function() {        
        $("#mensajeCONSULTARDISD_VMA").html("<span class='lbinfo2'>BUSCANDO SUMINISTRO...</span>");                              
    },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(msg, data) {
                            var datax = JSON.parse(data);
                            var tbDesIndIns = datax.tbDesIndIns;
                            var tbDesIndInsAne02 = datax.tbDesIndInsAne02;
                            $("#mensajeCONSULTARDISD_VMA").html(msg);
                            asignarValorAC("#txtidEstadoInspeccionCONSULTARDISD_VMA", "#txtDescEstadoInspeccionCONSULTARDISD_VMA", tbDesIndIns.idEstadoDesagueIndustrialInspeccionT);
                            llenarCamposDatosGenerales_CONSULTARDISD_VMA(tbDesIndIns);
                            if(tbDesIndInsAne02 == undefined || tbDesIndInsAne02 == null ){
                                setMensaje("#mensajeCONSULTARDISD_VMA", "INSPECCION NO TIENE DATOS EN ANEXO 02",3);
                            }else{
                                llenarCamposDatosAnexos_CONSULTARDISD_VMA(tbDesIndInsAne02);
                            }
                        },
                        function(msg) {$("#mensajeCONSULTARDISD_VMA").html(msg);}, 
                        function(msg) {$("#mensajeCONSULTARDISD_VMA").html(msg);}
                );
            },
            function() {},
            function() {}
    );
}
function bloquear_CajasCONSULTARDISD_VMA(boo) {
    adco("#txtFechaTomaResultadosCONSULTARDISD_VMA", !boo);    
    adco("#txtHoraInspeccionCONSULTARDISD_VMA", !boo);
    adco("#txt_dbo_CONSULTARDISD_VMA", !boo);
    adco("#txt_dqo_CONSULTARDISD_VMA", !boo);
    adco("#txt_ayg_CONSULTARDISD_VMA", !boo);
    adco("#txt_sst_CONSULTARDISD_VMA", !boo);
    adco("#txtConexDesagueCONSULTARDISD_VMA", !boo);
    adco("#txt_marco_tapa_desague_CONSULTARDISD_VMA", !boo);
    adco("#txt_material_desague_CONSULTARDISD_VMA", !boo);
    adco("#txt_ubicacion_desague_CONSULTARDISD_VMA", !boo);
    adco("#txtEstadoCajaDesagueCONSULTARDISD_VMA", !boo);
    adco("#txt_tipo_caja_desague_CONSULTARDISD_VMA", !boo);
    adco("#txt_tipo_toma_muestra_CONSULTARDISD_VMA", !boo);
    adco("#chkTrampaGrasa_CONSULTARDISD_VMA", !boo);
    adco("#chkPuntoMuestreoGrasa_CONSULTARDISD_VMA", !boo);
    adco("#chkCandidatoCorte_CONSULTARDISD_VMA", !boo);
    adco(".clCajasAne02", !boo);
    adco("#txtCostoInsInopinadaCONSULTARDISD_VMA",!boo);
   adco("#txtFechaComunicacionResultadoCONSULTARDISD_VMA", !boo);
}

function cargarValoresAutoComplete_CONSULTARDISD_VMA() {
    
    asignarValorAC("#txtConexDesagueCONSULTARDISD_VMA", "#txtConexDesagueDescCONSULTARDISD_VMA", $("#txtConexDesagueCONSULTARDISD_VMA").val());
    asignarValorAC("#txt_marco_tapa_desague_CONSULTARDISD_VMA", "#txt_marco_tapa_desague_desc_CONSULTARDISD_VMA", $("#txt_marco_tapa_desague_CONSULTARDISD_VMA").val());
    asignarValorAC("#txt_material_desague_CONSULTARDISD_VMA", "#txt_material_desc_CONSULTARDISD_VMA", $("#txt_material_desague_CONSULTARDISD_VMA").val());
    asignarValorAC("#txt_ubicacion_desague_CONSULTARDISD_VMA", "#txt_ubicacion_desc_CONSULTARDISD_VMA", $("#txt_ubicacion_desague_CONSULTARDISD_VMA").val());
    asignarValorAC("#txtEstadoCajaDesagueCONSULTARDISD_VMA", "#txtEstadoCajaDesagueDescCONSULTARDISD_VMA", $("#txtEstadoCajaDesagueCONSULTARDISD_VMA").val());
    asignarValorAC("#txt_tipo_caja_desague_CONSULTARDISD_VMA", "#txt_tipo_caja_desc_desague_CONSULTARDISD_VMA", $("#txt_tipo_caja_desague_CONSULTARDISD_VMA").val());
    asignarValorAC("#txt_tipo_toma_muestra_CONSULTARDISD_VMA", "#txt_tipo_toma_muestra_desc_desague_CONSULTARDISD_VMA", $("#txt_tipo_toma_muestra_CONSULTARDISD_VMA").val());
}

function llenarCamposDatosGenerales_CONSULTARDISD_VMA(tbDesIndIns) {
    $("#txtIdInspeccionCONSULTARDISD_VMA").val(tbDesIndIns.idCorrDesagueIndustrialInspeccion);
    $("#txtFechaTomaResultadosCONSULTARDISD_VMA").val(tbDesIndIns.fechaInspeccion);
    $("#txtHoraInspeccionCONSULTARDISD_VMA").val(tbDesIndIns.horaInspeccion);
    $("#txt_dbo_CONSULTARDISD_VMA").val(tbDesIndIns.dbo);
    $("#txt_dqo_CONSULTARDISD_VMA").val(tbDesIndIns.dqo);
    $("#txt_ayg_CONSULTARDISD_VMA").val(tbDesIndIns.ayg);
    $("#txt_sst_CONSULTARDISD_VMA").val(tbDesIndIns.sst);
    $("#txtFactorAjusteCONSULTARDISD_VMA").val(tbDesIndIns.factorAjuste+" %");
    $("#txtFechaComunicacionResultadoCONSULTARDISD_VMA").val(tbDesIndIns.fechaComunicacionResultado);
}

function llenarCamposDatosAnexos_CONSULTARDISD_VMA(tbDesIndInsAne02){
    $("#txtCostoInsInopinadaCONSULTARDISD_VMA").val(tbDesIndInsAne02.costoInspeccionInopinada);
    $("#txtAluminioCONSULTARDISD_VMA").val(tbDesIndInsAne02.aluminio);
    $("#txtArsenicoCONSULTARDISD_VMA").val(tbDesIndInsAne02.arsenico);
    $("#txtBoroCONSULTARDISD_VMA").val(tbDesIndInsAne02.boro);
    $("#txtCadmioCONSULTARDISD_VMA").val(tbDesIndInsAne02.cadmio);
    $("#txtCianuroCONSULTARDISD_VMA").val(tbDesIndInsAne02.cianuro);
    $("#txtCobreCONSULTARDISD_VMA").val(tbDesIndInsAne02.cobre);
    $("#txtCromoExaCONSULTARDISD_VMA").val(tbDesIndInsAne02.cromoExavalente);
    $("#txtCromoTotCONSULTARDISD_VMA").val(tbDesIndInsAne02.cromoTotal);
    $("#txtManganesoCONSULTARDISD_VMA").val(tbDesIndInsAne02.manganeso);
    $("#txtMercurioCONSULTARDISD_VMA").val(tbDesIndInsAne02.mercurio);
    $("#txtNiquelCONSULTARDISD_VMA").val(tbDesIndInsAne02.niquel);
    $("#txtPlomoCONSULTARDISD_VMA").val(tbDesIndInsAne02.plomo);
    $("#txtSulfatosCONSULTARDISD_VMA").val(tbDesIndInsAne02.sulfatos);
    $("#txtSulfurosCONSULTARDISD_VMA").val(tbDesIndInsAne02.sulfuros);
    $("#txtZincCONSULTARDISD_VMA").val(tbDesIndInsAne02.zinc);
    $("#txtNitrogenoAmoCONSULTARDISD_VMA").val(tbDesIndInsAne02.nitrogenoAmoniacal);
    $("#txtPhCONSULTARDISD_VMA").val(tbDesIndInsAne02.ph);
    $("#txtSolidosSedCONSULTARDISD_VMA").val(tbDesIndInsAne02.solidosSedimentables);
    $("#txtTempCONSULTARDISD_VMA").val(tbDesIndInsAne02.temperatura);  
    $("#chkCandidatoCorte_CONSULTARDISD_VMA").attr("checked",tbDesIndInsAne02.flagCandidatoCorte);   
    console.log("flagCandidatoCorte: "+tbDesIndInsAne02.flagCandidatoCorte);
}