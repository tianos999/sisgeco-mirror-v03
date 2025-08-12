var arrayComponentes_CAL;
var arrayParameters_CAL;
var vez_clic_en_txt_fechaInicialCAL_REP_CAL = 0;//la primera vez no cargar el datepicker fecha
function inicializar_cal_reportes(listaPuntosCC, fechaActual) {

    $("#btnGenerarREP_CAL").button("option", "disabled", true);
    $("input[name=bREP_CAL]").click(function () {
        $("#list48REP_CAL").setSelection($(this).val());
    });

    $("#btnGenerarREP_CAL").click(function () {
        generarReporteCalidad();
    });
    $("#txt_fechaCAL_CAL").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy'
    });
    $("#txt_fechaInicialCAL_CAL").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual
        onSelect: function () {
            $("#txt_fechaFinalCAL_CAL").datepicker("option", "minDate", $("#txt_fechaInicialCAL_CAL").val());
            setTimeout(function () {
                $("#txt_fechaFinalCAL_CAL").focus();
            }, 100);
        }
    });
    $("#txt_fechaFinalCAL_CAL").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#btnGenerarREP_CAL").focus();
            }, 100);
        }
    });
    $("#txt_fechaProgramadaCAL_CAL").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy'
    });
    cargaDataAutoComp(listaMes, "#txt_id_mesRep_Cal", "#txt_desc_mesRep_Cal", "#txt_id_anioRep_Cal", function () {
        $("#txt_id_anioRep_Cal").focus();
    }, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anioRep_Cal", "#txt_desc_anioRep_Cal", "#div_Opciones_Fecha_Cal", function () {
        $("#btnGenerarREP_CAL").focus();
    }, null, "20001");
    cargaDataAutoComp(listaTrimestres, "#txt_id_trimestreRep_Cal", "#txt_desc_trimestreRep_Cal", "#txt_id_anioRep_Cal", function () {
        $("#txt_id_anioRep_Cal").focus();
    });
    cargaDataAutoComp(listaSemestres, "#txt_id_semestreRep_Cal", "#txt_desc_semestreRep_Cal", "#txt_id_anioRep_Cal", function () {
        $("#txt_id_anioRep_Cal").focus();
    });
    cargaDataAutoComp(listaZonales, "#txtIdZonalRep_Cal", "#txtDescZonalRep_Cal", "#txtIdLocalidadRep_Cal", null);
    cargaDataAutoComp(listaTipoFuentes, "#txtIdTipoInfraestructuraRep_Cal", "#txtDescTipoInfraestructuraRep_Cal", "#txtIdInfraestructuraRep_Cal",
            function (idTipoFuente) {//Tipo de infraestructura
                cargarInfraestructuras_CALREP($("#txtTipoLugar_Cal").val(), $("#txtIdProvinciaRep_Cal").val(), $("#txtIdDistritoRep_Cal").val(), $("#txtIdZonalRep_Cal").val(), idTipoFuente);
            }
    , null, '9020');


    var datos = JSON.parse(listaPuntosCC.data);
    cargaDataAutoComp(datos, "#txtIdPuntoRep_Cal", "#txtDescPuntoRep_Cal", "#div_FechaInicial_Cal", function () {
        $("#btnBuscarRegistrarIPF").focus();
    }, null, null);

    buscaEscogeSuministro({
        input: '#txtIdPuntoAleatorioRep_Cal'
    });

    $("#chkExcel_cal_todos").on("change", function () {
        if (valch("#chkExcel_cal_todos")) {
            mdch(".chkParametro_Cal", true);
        } else {
            mdch(".chkParametro_Cal", false);
        }
    });
    $(".chkParametro_Cal").on("change", function () {
        if (!valch($(this))) {
            mdch("#chkExcel_cal_todos", false);
        }
    });
}

function limpiarCamposInfraestructura_RepCal() {
    $("#txtIdTipoInfraestructuraRep_Cal").val("");
    $("#txtDescTipoInfraestructuraRep_Cal").val("");
    $("#txtIdInfraestructuraRep_Cal").val("");
    $("#txtDescInfraestructuraRep_Cal").val("");
}

function cargarInfraestructuras_CALREP(tipoBusqueda, idProvincia, idDistrito, idZonal, idTipoInfraestructura) {
    var lugarSeleccionado = true;
    switch (tipoBusqueda) {
        case '1':
            if (idProvincia == "") {
                $("#msjREP_CAL").html("<span class='lbFracaso'>SELECCIONE: PROVINCIA Y DISTRITO</span>");
                $("#txtIdProvinciaRep_Cal").focus();
                lugarSeleccionado = false;
                setTimeout(function () {
                    limpiarCamposInfraestructura_RepCal();
                }, 300);

            } else if (idDistrito == "") {
                $("#msjREP_CAL").html("<span class='lbFracaso'>SELECCIONE: DISTRITO</span>");
                $("#txtIdDistritoRep_Cal").focus();
                lugarSeleccionado = false;
                setTimeout(function () {
                    limpiarCamposInfraestructura_RepCal();
                }, 300);
            }
            break;
        case '2':
            if (idZonal == "") {
                $("#msjREP_CAL").html("<span class='lbFracaso'>SELECCIONE: ZONAL</span>");
                $("#txtIdZonalRep_Cal").focus();
                lugarSeleccionado = false;
                setTimeout(function () {
                    limpiarCamposInfraestructura_RepCal();
                }, 300);
            }
            break;
    }

    if (lugarSeleccionado) {
        /*metodosJava.obtenerListadoPuntosPorDistrito(tipoBusqueda, idProvincia, idDistrito, idZonal, idTipoInfraestructura, {
            callback: function (data) {
                var datajson = JSON.parse(decodificaHtml(data));
                var datos = JSON.parse(datajson.data);
                cargaDataAutoComp(datos, "#txtIdInfraestructuraRep_Cal", "#txtDescInfraestructuraRep_Cal", "#txtIdInfraestructuraRep_Cal", function () {
                }, null, null);
                $("#txtIdInfraestructuraRep_Cal").val('');
                $("#txtDescInfraestructuraRep_Cal").val('');
                if (datos != "") {
                    $("#txtIdInfraestructuraRep_Cal").focus();
                    $("#msjREP_CAL").html("<span class='lbinfo'>SE CARGARON INFRAESTRUCTURAS CORRECTAMENTE</span>");
                } else {
                    $("#txtIdTipoInfraestructuraRep_Cal").focus();
                    $("#msjREP_CAL").html("<span class='lbFracaso'>NO SE ENCONTRARON INFRAESTRUCTURAS </span>");
                }
            }
        });*/
		
		function obtenerListadoPuntosPorDistrito(data) {
            var datajson = JSON.parse(decodificaHtml(data));
            var datos = JSON.parse(datajson.data);
            cargaDataAutoComp(datos, "#txtIdInfraestructuraRep_Cal", "#txtDescInfraestructuraRep_Cal", "#txtIdInfraestructuraRep_Cal", function () {
            }, null, null);
            $("#txtIdInfraestructuraRep_Cal").val('');
            $("#txtDescInfraestructuraRep_Cal").val('');
            if (datos != "") {
                $("#txtIdInfraestructuraRep_Cal").focus();
                $("#msjREP_CAL").html("<span class='lbinfo'>SE CARGARON INFRAESTRUCTURAS CORRECTAMENTE</span>");
            } else {
                $("#txtIdTipoInfraestructuraRep_Cal").focus();
                $("#msjREP_CAL").html("<span class='lbFracaso'>NO SE ENCONTRARON INFRAESTRUCTURAS </span>");
            }
        }
		   
		const params = new URLSearchParams({
						tipoBusqueda:1, 
						idProvincia:$("#txt_idZonalPIPF").val(), 
						idDistrito:$("#txt_idLocalidadPIPF").val(), 
						idZonal:0, 
						categoriaPunto:$("#txt_idTipoFuentePIPF").val()
		  });

		  fetch(`/SistemaComercialEPS/api/metodos/listado-puntos-distrito?${params}`)
		    .then(response => {
		      if (!response.ok) {
		        throw new Error(`HTTP error! status: ${response.status}`);
		      }
		      return response.json();
		    })
		    .then(data => {
		      console.log('Resultado:', data);
			  obtenerListadoPuntosPorDistrito(data);
		    })
		    .catch(error => {
		      console.error('Error al hacer fetch:', error);
		    });
    }
}

var arrayParametrosPuntos_Cal = [];
function limpiar_puntos() {
    $("#txtIdPuntoRep_Cal").val("");
    $("#txtIdPuntoRep_Cal_H").val("");
    $("#txtDescPuntoRep_Cal").val("");
    $("#txtIdPuntoAleatorioRep_Cal").val("");
}
function cargar_div_puntos_Cal(sel) {
    $(".divTipoPunto_Cal").each(function () {
        $(this).hide();
    });
    limpiar_puntos();
    arrayParametrosPuntos_Cal = [];
    switch (sel) {
        case '1':
            $("#div_Rep_Cal_4").show();
            $("#div_Punto_Cal").show();
            $("#txtTipoPunto_Cal").val(sel);
            arrayParametrosPuntos_Cal = arrayParametrosPuntos_Cal.concat([{
                    "id": "#txtIdPuntoRep_Cal",
                    "descripcion": "PUNTO_FIJO",
                    "tipoDato": TIPO_DATO.STRING,
                    "key": "id_codigo_punto"
                }]);
            $("#txtIdPuntoRep_Cal").focus();
            break;
        case '2':
            $("#div_Rep_Cal_12").show();
            $("#div_PuntoAleatorio_Cal").show();
            $("#txtTipoPunto_Cal").val(sel);
            arrayParametrosPuntos_Cal = arrayParametrosPuntos_Cal.concat([{
                    "id": "#txtIdPuntoAleatorioRep_Cal",
                    "descripcion": "NUMERO_DE_INSCRIPCION",
                    "tipoDato": TIPO_DATO.LONG,
                    "key": "id_codigo_punto_aleatorio"
                }]);
            $("#txtIdPuntoAleatorioRep_Cal").focus();
            break;
    }
}
var arrayParametrosLugar_Cal = [];
function limpiar_lugares() {
    $("#txtIdProvinciaRep_Cal").val("");
    $("#txtDescProvinciaRep_Cal").val("");
    $("#txtIdDistritoRep_Cal").val("");
    $("#txtDescDistritoRep_Cal").val("");
    $("#txtIdZonalRep_Cal").val("");
    $("#txtDescZonalRep_Cal").val("");
}
function cargar_div_lugar_Cal(sel) {
    $(".divTipoLugar_Cal").each(function () {
        $(this).hide();
    });
    limpiar_lugares();
    arrayParametrosLugar_Cal = [];
    switch (sel) {
        case '1':
            $("#div_Rep_Cal_1").show();
            $("#div_Provincia_Cal").show();
            $("#div_Distrito_Cal").show();
            $("#txtTipoLugar_Cal").val(sel);
            arrayParametrosLugar_Cal = arrayParametrosLugar_Cal.concat([{
                    "id": "#txtIdProvinciaRep_Cal",
                    "descripcion": "PROVINCIA",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "id_provincia"
                }]);
            arrayParametrosLugar_Cal = arrayParametrosLugar_Cal.concat([{
                    "id": "#txtIdDistritoRep_Cal",
                    "descripcion": "DISTRITO",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "id_distrito"
                }]);
            $("#txtIdProvinciaRep_Cal").focus();
            break;
        case '2':
            $("#div_Rep_Cal_10").show();
            $("#div_Zonal_Cal").show();
            $("#txtTipoLugar_Cal").val(sel);
            arrayParametrosLugar_Cal = arrayParametrosLugar_Cal.concat([{
                    "id": "#txtIdZonalRep_Cal",
                    "descripcion": "ZONAL",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "id_zonal"
                }]);
            $("#txtIdZonalRep_Cal").focus();
            break;
    }
}
var arrayParametrosFechas_Cal = [];
function limpiar_fechas() {
    $("#txt_fechaInicialCAL_CAL").val("");
    $("#txt_fechaFinalCAL_CAL").val("");
    $("#txt_id_mesRep_Cal").val("");
    $("#txt_desc_mesRep_Cal").val("");
    $("#txt_id_trimestreRep_Cal").val("");
    $("#txt_desc_trimestreRep_Cal").val("");
    $("#txt_id_semestreRep_Cal").val("");
    $("#txt_desc_semestreRep_Cal").val("");
    $("#txt_id_anioRep_Cal").val("");
    $("#txt_desc_anioRep_Cal").val("");
}
function cargar_div_fechas_Cal(sel) {
    $(".divTipoFecha_Cal").each(function () {
        $(this).hide();
    });
    $(".tdTipoFecha_Cal").each(function () {
        $(this).hide();
    });
    limpiar_fechas();
    arrayParametrosFechas_Cal = [];
    switch (sel) {
        case '1':
            $("#div_Rep_Cal_5").show();
            $("#div_FechaInicial_Cal").show();
            $("#div_FechaFinal_Cal").show();
            $("#txtTipoFecha_Cal").val(sel);
            arrayParametrosFechas_Cal = arrayParametrosFechas_Cal.concat([{
                    "id": "#txt_fechaInicialCAL_CAL",
                    "descripcion": "FECHA_INICIAL",
                    "tipoDato": TIPO_DATO.DATE,
                    "key": "fecha_inicial"
                }]);
            arrayParametrosFechas_Cal = arrayParametrosFechas_Cal.concat([{
                    "id": "#txt_fechaFinalCAL_CAL",
                    "descripcion": "FECHA_FINAL",
                    "tipoDato": TIPO_DATO.DATE,
                    "key": "fecha_final"
                }]);
            if (vez_clic_en_txt_fechaInicialCAL_REP_CAL > 0) {
                $("#txt_fechaInicialCAL_CAL").focus();
            }
            vez_clic_en_txt_fechaInicialCAL_REP_CAL++;
            break;
        case '2':
            $("#div_Rep_Cal_8").show();
            $("#tdMes_Cal").show();
            $("#tdAnio_Cal").show();
            $("#txtTipoFecha_Cal").val(sel);
            arrayParametrosFechas_Cal = arrayParametrosFechas_Cal.concat([{
                    "id": "#txt_id_mesRep_Cal",
                    "descripcion": "MES",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "mes"
                }]);
            arrayParametrosFechas_Cal = arrayParametrosFechas_Cal.concat([{
                    "id": "#txt_id_anioRep_Cal",
                    "descripcion": "A&Ntilde;O",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "anio"
                }]);
            $("#txt_id_mesRep_Cal").focus();
            break;
        case '3':
            $("#div_Rep_Cal_8").show();
            $("#tdTrimestre_Cal").show();
            $("#tdAnio_Cal").show();
            $("#txtTipoFecha_Cal").val(sel);
            arrayParametrosFechas_Cal = arrayParametrosFechas_Cal.concat([{
                    "id": "#txt_id_trimestreRep_Cal",
                    "descripcion": "TRIMESTRE",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "trimestre"
                }]);
            arrayParametrosFechas_Cal = arrayParametrosFechas_Cal.concat([{
                    "id": "#txt_id_anioRep_Cal",
                    "descripcion": "A&Ntilde;O",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "anio"
                }]);
            $("#txt_id_trimestreRep_Cal").focus();
            break;
        case '4':
            $("#div_Rep_Cal_8").show();
            $("#tdSemestre_Cal").show();
            $("#tdAnio_Cal").show();
            $("#txtTipoFecha_Cal").val(sel);
            arrayParametrosFechas_Cal = arrayParametrosFechas_Cal.concat([{
                    "id": "#txt_id_semestreRep_Cal",
                    "descripcion": "SEMESTRE",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "semestre"
                }]);
            arrayParametrosFechas_Cal = arrayParametrosFechas_Cal.concat([{
                    "id": "#txt_id_anioRep_Cal",
                    "descripcion": "A&Ntilde;O",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "anio"
                }]);
            $("#txt_id_semestreRep_Cal").focus();
            break;
        case '5':
            $("#div_Rep_Cal_8").show();
            $("#tdAnio_Cal").show();
            $("#txtTipoFecha_Cal").val(sel);
            arrayParametrosFechas_Cal = arrayParametrosFechas_Cal.concat([{
                    "id": "#txt_id_anioRep_Cal",
                    "descripcion": "A&Ntilde;O",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "anio"
                }]);
            $("#txt_id_anioRep_Cal").focus();
            break;

    }
}
function seleccionarReporteREP_Cal(sel) {
    $("#msjREP_CAL").text("");
    $("#btnGenerarREP_CAL").button("option", "disabled", false);
    var componentes = {};
    $(".divReporteCal").find("input[type=text]").val("");
    $(".divReporteCal").each(function () {
        $(this).hide();
    });
    switch (sel) {
        case '1':
        case '2':
            $("#div_Rep_Cal_1").show();
            $("#div_Provincia_Cal").show();
            $("#div_Distrito_Cal").show();
            $("#div_Rep_Cal_2").show();
            $("#div_Fecha_Cal").show();
            $("#div_SectorComercial_Cal").show();
            completaValores_CAL([0, 1, 2]);
            arrayParameters_CAL = arrayComponentes_CAL;
            agregaComponentesNoObligatoriosCAL([0, 1, 2]);
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Cal",
                descCompProvincia: "#txtDescProvinciaRep_Cal",
                idCompDistrito: "#txtIdDistritoRep_Cal",
                descCompDistrito: "#txtDescDistritoRep_Cal",
                idComponenteSiguiente: "#txt_fechaCAL_CAL"
            };
            autoSeleccionaProvinciaDistrito_CalReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaCAL_CAL", componentes);
            saltoSiguiente("#txt_fechaCAL_CAL", "#txtIdSectorComercialRep_Cal");
            saltoSiguiente("#txtIdSectorComercialRep_Cal", "#btnGenerarREP_CAL");
            break;
        case '3':
            $("#div_Rep_Cal_1").show();
            $("#div_Provincia_Cal").show();
            $("#div_Distrito_Cal").show();
            $("#div_Rep_Cal_8").show();
            $("#tdMes_Cal").show();
            $("#tdAnio_Cal").show();
            $("#tdTrimestre_Cal").hide();
            $("#tdSemestre_Cal").hide();
            completaValores_CAL([0, 1, 9, 12]);
            arrayParameters_CAL = arrayComponentes_CAL;
            agregaComponentesNoObligatoriosCAL([0, 5]);
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Cal",
                descCompProvincia: "#txtDescProvinciaRep_Cal",
                idCompDistrito: "#txtIdDistritoRep_Cal",
                descCompDistrito: "#txtDescDistritoRep_Cal",
                idComponenteSiguiente: "#txt_id_mesRep_Cal"
            };
            autoSeleccionaProvinciaDistrito_CalReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mesRep_Cal", componentes);
            saltoSiguiente("#txtIdDistritoRep_Cal", "#txt_id_mesRep_Cal");
            saltoSiguiente("#txt_id_mesRep_Cal", "#tdAnio_Cal");
            saltoSiguiente("#tdAnio_Cal", "#btnGenerarREP_CAL");
            break;
        case '4':
            $("#div_Rep_Cal_4").show();
            $("#div_Punto_Cal").show();
            $("#div_Rep_Cal_5").show();
            $("#div_FechaInicial_Cal").show();
            $("#div_FechaFinal_Cal").show();
            $("#lbl_fecha_inicial_REP_CAL").html("(*)FECHA INICIAL :&nbsp;");
            $("#lbl_fecha_final_REP_CAL").html("(*)FECHA FINAL :&nbsp;");
            $("#txtIdPuntoRep_Cal").focus();
            completaValores_CAL([4, 5, 6]);
            arrayParameters_CAL = arrayComponentes_CAL;
            agregaComponentesNoObligatoriosCAL([3]);
            saltoSiguiente("#txtIdPuntoRep_Cal", "#txt_fechaInicialCAL_CAL");
            saltoSiguiente("#txt_fechaInicialCAL_CAL", "#txt_fechaFinalCAL_CAL");
            saltoSiguiente("#txt_fechaFinalCAL_CAL", "#btnGenerarREP_CAL");
            break;
        case '5':
        case '6':
            $("#div_Rep_Cal_6").show();
            $("#div_FechaProgramada_Cal").show();
            $("#txt_fechaProgramadaCAL_CAL").focus();
            completaValores_CAL([7]);
            arrayParameters_CAL = arrayComponentes_CAL;
            saltoSiguiente("#txt_fechaProgramadaCAL_CAL", "#btnGenerarREP_CAL");
            break;
        case '7':
        case '10':
            vez_clic_en_txt_fechaInicialCAL_REP_CAL = 0;
            $("#div_Rep_Cal_7").show();
            $("#div_Opciones_Fecha_Cal").show();
            $("#lbl_fecha_inicial_REP_CAL").html("(*)FECHA INICIAL :&nbsp;");
            $("#lbl_fecha_final_REP_CAL").html("(*)FECHA FINAL :&nbsp;");
            $("#div_Rep_Cal_9").show();
            $("#div_Opciones_Lugar_Cal").show();
            mdch("#rbtRadioRangoFechas_Cal", true);
            mdch("#rbtRadioProvinciaDistrito_Cal", true);
            $("#txtTipoFecha_Cal").val('1');
            $("#txtTipoLugar_Cal").val('1');
            cargar_div_fechas_Cal('1');
            cargar_div_lugar_Cal('1');
            completaValores_CAL([13, 14]);
            arrayParameters_CAL = arrayComponentes_CAL;
            agregaComponentesNoObligatoriosCAL([0, 4, 5, 6, 7]);
            var dataAutoSeleccionaProvinciaDistrito = {
                listaProvincias: listaTodasProvincias,
                usuarioProvincia: usuarioProvincia,
                usuarioDistrito: usuarioDistrito,
                idCompProvincia: "#txtIdProvinciaRep_Cal",
                descCompProvincia: "#txtDescProvinciaRep_Cal",
                idCompDistrito: "#txtIdDistritoRep_Cal",
                descCompDistrito: "#txtDescDistritoRep_Cal",
                idCompSiguiente: "#txt_fechaInicialCAL_CAL"
            };
            autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
            if (sel == '10') {
                $("#div_Rep_Cal_13").show();
                $("#div_tipoInfraestructura_Cal").show();
                $("#div_infraestructura_Cal").show();
                saltoSiguiente("#txtIdDistritoRep_Cal", "#txt_fechaInicialCAL_CAL");
                saltoSiguiente("#txtIdZonalRep_Cal", "#txt_fechaInicialCAL_CAL");
                saltoSiguiente("#txt_fechaFinalCAL_CAL", "#txtIdTipoInfraestructuraRep_Cal");
                saltoSiguiente("#txt_id_anioRep_Cal", "#txtIdTipoInfraestructuraRep_Cal");
                saltoSiguiente("#txtIdTipoInfraestructuraRep_Cal", "#txtIdInfraestructuraRep_Cal");
                saltoSiguiente("#txtIdInfraestructuraRep_Cal", "#btnGenerarREP_CAL");
                completaValores_CAL([13, 14, 17]);
                arrayParameters_CAL = arrayComponentes_CAL;
                agregaComponentesNoObligatoriosCAL([0, 4, 5, 6, 7, 10, 11, 12]);
            }
            break;
        case '8':
            $("#div_Rep_Cal_5").show();
            $("#lbl_fecha_inicial_REP_CAL").html("FECHA INICIAL :&nbsp;");
            $("#lbl_fecha_final_REP_CAL").html("FECHA FINAL :&nbsp;");
            $("#div_FechaInicial_Cal").show();
            $("#div_FechaFinal_Cal").show();
            //
            $("#div_Rep_Cal_11").show();
            $("#div_Opciones_Punto_Cal").show();
            mdch("#rbtRadioPuntoFijo_Cal", true);
            $("#txtTipoPunto_Cal").val('1');
            cargar_div_puntos_Cal('1');
            //
            completaValores_CAL([15]);
            arrayParameters_CAL = arrayComponentes_CAL;
            agregaComponentesNoObligatoriosCAL([3, 8, 9]);
            saltoSiguiente("#txtIdPuntoRep_Cal", "#txt_fechaInicialCAL_CAL");
            saltoSiguiente("#txtIdPuntoAleatorioRep_Cal", "#txt_fechaInicialCAL_CAL");
            saltoSiguiente("#txt_fechaInicialCAL_CAL", "#txt_fechaFinalCAL_CAL");
            saltoSiguiente("#txt_fechaFinalCAL_CAL", "#btnGenerarREP_CAL");
            break;
        case '9':
            $("#div_Rep_Cal_5").show();
            $("#lbl_fecha_inicial_REP_CAL").html("FECHA INICIAL :&nbsp;");
            $("#lbl_fecha_final_REP_CAL").html("FECHA FINAL :&nbsp;");
            $("#div_FechaInicial_Cal").show();
            $("#div_FechaFinal_Cal").show();
            //
            $("#div_Rep_Cal_11").show();
            $("#div_Opciones_Punto_Cal").show();
            $("#div_Rep_Cal_Parametros").show();
            mdch("#rbtRadioPuntoFijo_Cal", true);
            mdch(".chkParametro_Cal", false);
            $("#txtParametrosConcatenados_Cal").val("");
            $("#txtTipoPunto_Cal").val('1');
            cargar_div_puntos_Cal('1');
            //
            completaValores_CAL([15, 16]);
            arrayParameters_CAL = arrayComponentes_CAL;
            agregaComponentesNoObligatoriosCAL([3, 8, 9]);
            saltoSiguiente("#txtIdPuntoRep_Cal", "#txt_fechaInicialCAL_CAL");
            saltoSiguiente("#txtIdPuntoAleatorioRep_Cal", "#txt_fechaInicialCAL_CAL");
            saltoSiguiente("#txt_fechaInicialCAL_CAL", "#txt_fechaFinalCAL_CAL");
            saltoSiguiente("#txt_fechaFinalCAL_CAL", "#btnGenerarREP_CAL");
            break;

    }
}

function completaValores_CAL(arrComponentes) {
    arrayComponentes_CAL = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txtIdProvinciaRep_Cal",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_provincia"
                    }]);
                break;
            case 1:
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txtIdDistritoRep_Cal",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_distrito"
                    }]);
                break;
            case 2:
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txt_fechaCAL_CAL",
                        "descripcion": "FECHA",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha"
                    }]);
                break;
            case 3:
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txtIdSectorComercialRep_Cal",
                        "descripcion": "SECTOR_COMERCIAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_sector_comercial"
                    }]);
                break;
            case 4:
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txtIdPuntoRep_Cal",
                        "descripcion": "PUNTO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_codigo_punto"
                    }]);
                break;
            case 5:
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txt_fechaInicialCAL_CAL",
                        "descripcion": "FECHA_INICIAL",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_inicial"
                    }]);
                break;
            case 6:
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txt_fechaFinalCAL_CAL",
                        "descripcion": "FECHA_FINAL",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_final"
                    }]);
                break;
            case 7:
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txt_fechaProgramadaCAL_CAL",
                        "descripcion": "FECHA_PROGRAMADA",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_programada"
                    }]);
                break;
            case 8://id_zonal
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txtIdZonalRep_Cal",
                        "descripcion": "ZONAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "zonal"
                    }]);
                break;
            case 9://id_mes
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txt_id_mesRep_Cal",
                        "descripcion": "MES",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes"
                    }]);
                break;
            case 10://id_trimestre
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txt_id_trimestreRep_Cal",
                        "descripcion": "TRIMESTRE",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "trimestre"
                    }]);
                break;
            case 11://id_semestre
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txt_id_semestreRep_Cal",
                        "descripcion": "SEMESTRE",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "semestre"
                    }]);
                break;
            case 12://anio
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txt_id_anioRep_Cal",
                        "descripcion": "A&Ntilde;O",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }]);
                break;
            case 13://tipo fecha
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txtTipoFecha_Cal",
                        "descripcion": "TIPO_FECHA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "tipo_fecha"
                    }]);
                break;
            case 14://tipo lugar
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txtTipoLugar_Cal",
                        "descripcion": "TIPO_LUGAR",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "tipo_lugar"
                    }]);
                break;
            case 15://tipo lugar
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txtTipoPunto_Cal",
                        "descripcion": "TIPO_PUNTO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "tipo_punto"
                    }]);
                break;
            case 16://lista parametros
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txtParametrosConcatenados_Cal",
                        "descripcion": "SELECCIONE_PARAMETRO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "lista_parametros"
                    }]);
                break;
            case 17://lista parametros
                arrayComponentes_CAL = arrayComponentes_CAL.concat([{
                        "id": "#txtIdTipoInfraestructuraRep_Cal",
                        "descripcion": "SELECCIONE_TIPO_INFRAESTRUCTURA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_tipo_infraestructura"
                    }]);
                break;
        }
    }
}
function limpia_espacios(id) {
    return $.trim(id);
}

function habilitarREP_CAL() {
    $("#msjREP_CAL").text("");
    $("#btnGenerarREP_CAL").button("option", "disabled", false);
}
function unirCampos(array, numero_reporte) {
    var arrayNuevo = array;
    switch (numero_reporte) {
        case '7':
        case '10':
            arrayNuevo = array.concat(arrayParametrosFechas_Cal).concat(arrayParametrosLugar_Cal);
            break;
        case '8':
        case '9':
            $("#txtParametrosConcatenados_Cal").val(concatenar_checkbox_seleccionados());
            arrayNuevo = array.concat(arrayParametrosPuntos_Cal);
            break;
    }
    return arrayNuevo;
}
function generarReporteCalidad() {
    $("#msjREP_CAL").val("");
    $("#txtIdProvinciaRep_Cal_H").val($("#txtIdProvinciaRep_Cal").val());
    $("#txtIdDistritoRep_Cal_H").val($("#txtIdDistritoRep_Cal").val());
    var numero_reporte = $('input[name=bREP_CAL]:checked').attr('value');
    var mensaje = evaluarCamposVacios(unirCampos(arrayComponentes_CAL, numero_reporte), null, true);
    if ($.trim(mensaje).length != 0) {
        $("#msjREP_CAL").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#msjREP_CAL").html("<span class='lbinfo2'>GENERANDO REPORTE</span>");
        $("#btnGenerarREP_CAL").button("option", "disabled", true);
        var dataReport = {
            filename: "reporte",
            format: "pdf",
            nro_reporte: numero_reporte,
            parametros: serializeParametrosRequest(unirCampos(arrayParameters_CAL, numero_reporte))
        };
        $.download('GenerarReporteCalidad.htm', $.param(dataReport), "btnGenerarREP_CAL", "msjREP_CAL", "GENERANDO REPORTE",
                "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
        $("#btnGenerarREP_CAL").button("option", "disabled", true);
    }
}
function after_ready_cal_reportes(listaProvincias,mydataReportesCalidad) {
    jQuery("#list48REP_CAL").jqGrid({
        data: mydataReportesCalidad,
        datatype: "local",
        height: 'auto',
        width: 650,
        rowNum: 25,
        rowList: [25],
        colNames: ['No', 'Tipo de Reporte', 'Reporte'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 25,
                sorttype: "int",
                align: 'center'
            },
            {
                name: 'invdate',
                index: 'invdate',
                width: 500,
                align: 'left',
                classes: 'textUpper'
            },
            {
                name: 'name',
                index: 'name',
                width: 125,
                align: 'center',
                editable: true
            }
        ],
        pager: "#plist48REP_CAL",
        viewrecords: true,
        sortname: 'id',
        groupingView: {
            groupField: ['name']
        },
        onSelectRow: function (rowid, status, e) {
//            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];
            var idRadio = $("#list48REP_CAL input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                seleccionarReporteREP_Cal(rowid);
            }
        }
    });
    $.addBtnImprimir("#list48REP_CAL");
    $("#btnGenerarREP_CAL").button();
    $("#btnGenerarREP_CAL").button("option", "disabled", true);

    estilizaBoton("#btnGenerarREP_CAL", BTN.GENERAR);
    $(".divReporteCal").each(function () {
        $(this).hide();
    });
}

function autoSeleccionaProvinciaDistrito_CalReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente, componentes) {

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: componentes.idCompProvincia,
        descCompProvincia: componentes.descCompProvincia,
        idCompDistrito: componentes.idCompDistrito,
        descCompDistrito: componentes.descCompDistrito,
        idCompSiguiente: idCompSiguiente,
        funcionDistrito: funcionAutoCompDistrito_CalReportes,
        componentes: componentes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function funcionAutoCompDistrito_CalReportes(idProvincia, componentes) {
    return function (idDistrito) {
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorComercialRep_Cal", "#txtDescSectorComercialRep_Cal", "#btnGenerarREP_CAL",
                function (idSectorComercial) {
                    setTimeout(function () {
                        $("#btnGenerarREP_CAL").focus();
                    }, 100);

                });
        setTimeout(function () {
            $("#txt_fechaCAL_CAL").focus();
        }, 100);
    };
}

//SIN USO
function agregaComponentesNoObligatoriosCAL(arrComponentes) {
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txtDescProvinciaRep_Cal",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_provincia",
                        "tipoComp": "input"
                    }, {
                        "id": "#txtDescDistritoRep_Cal",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_distrito",
                        "tipoComp": "input"
                    }]);
                break;
            case 1:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txtIdSectorComercialRep_Cal",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_sector_comercial",
                        "tipoComp": "input"
                    }]);
                break;
            case 2:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txtDescSectorComercialRep_Cal",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_sector_comercial",
                        "tipoComp": "input"
                    }]);
                break;
            case 3:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txtDescPuntoRep_Cal",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_punto",
                        "tipoComp": "input"
                    }]);
                break;
            case 4:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txtDescZonalRep_Cal",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_zonal",
                        "tipoComp": "input"
                    }]);
                break;
            case 5:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txt_desc_mesRep_Cal",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_mes",
                        "tipoComp": "input"
                    }]);
                break;
            case 6:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txt_desc_trimestreRep_Cal",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_trimestre",
                        "tipoComp": "input"
                    }]);
                break;
            case 7:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txt_desc_semestreRep_Cal",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_semestre",
                        "tipoComp": "input"
                    }]);
                break;
            case 8:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txt_fechaInicialCAL_CAL",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_inicial",
                        "tipoComp": "input"
                    }]);
                break;
            case 9:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txt_fechaFinalCAL_CAL",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_final",
                        "tipoComp": "input"
                    }]);
                break;
            case 10:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txtDescTipoInfraestructuraRep_Cal",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_tipo_infraestructura",
                        "tipoComp": "input"
                    }]);
                break;
            case 11:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txtIdInfraestructuraRep_Cal",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_infraestructura",
                        "tipoComp": "input"
                    }]);
                break;
            case 12:
                arrayParameters_CAL = arrayParameters_CAL.concat([{
                        "id": "#txtDescInfraestructuraRep_Cal",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_infraestructura",
                        "tipoComp": "input"
                    }]);
                break;
        }
    }
}
function concatenar_checkbox_seleccionados() {
    var texto = "";
    var cantidad = 0;
    $(".chkParametro_Cal").each(function (index, value) {
        if ($(this).is(":checked")) {
            if (cantidad == 0) {
                cantidad++;
                texto = texto + $(this).val();
            } else {
                texto = texto + "," + $(this).val();
            }
        }
    });
    return ((texto == "") ? ("") : ("(" + texto + ")"));
}
