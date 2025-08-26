/* 
 * @autor pk
 */
var idArea_;
var solpen_numSolicitud;
var tipoBusqueda_MAS_Com = 0;
var checkboxMarcadoTodasAreas_MAS_Com = false;
function inicializar_cat_monitorear_avance_solicitudes(idArea, numSolicitud) {
    $("#btnBuscarSolMAS_Com").button();
    $("#btnBuscarTodosMAS_Com").button();
    estilizaBoton("#btnBuscarSolMAS_Com", BTN.BUSCAR);
    estilizaBoton("#btnBuscarTodosMAS_Com", BTN.BUSCAR);
    saltoSiguiente("#txtNumSolMAS_Com", "#btnBuscarSolMAS_Com", 'num');
    $("#btnBuscarSolMAS_Com").click(function () {
        var numinsc = $.trim($('#txtNumSolMAS_Com').val());
        if (!isNumeric($.trim(numinsc))) {
            $("#txtNumSolMAS_Com").val("");
            $("#mensajeMAS_Com").html("<span class='lbFracaso'>INGRESAR N&Uacute;MERO DE SOLICITUD</span>");
            $("#txtNumSolMAS_Com").focus();
            return;
        }
        tipoBusqueda_MAS_Com = 1;
        buscarSolMAS(numinsc, 0, 0, "", "", valch("#chkBuscarTodasAreasMAS_Com"));
    });

    $("#btnBuscarTodosMAS_Com").click(function () {
        var idProvincia = $("#txtIdProvincia_MAS_Com").val();
        var idDistrito = $("#txtIdDistrito_MAS_Com").val();
        var fechaInicial = $("#txtFechaInicial_MAS_Com").val();
        var fechaFinal = $("#txtFechaFinal_MAS_Com").val();

        ///
        var campos = [
            {
                id: "#txtIdProvincia_MAS_Com",
                descripcion: "PROVINCIA"
            },
            {
                id: "#txtIdDistrito_MAS_Com",
                descripcion: "DISTRITO"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeMAS_Com").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            //$("#txtDesc_mantCCPD_Cal").focus();
        } else {
            tipoBusqueda_MAS_Com = 2;
            buscarSolMAS(-1, idProvincia, idDistrito, fechaInicial, fechaFinal, valch("#chkBuscarTodasAreasMAS_Com"));
        }
    });
    idArea_ = idArea;
    solpen_numSolicitud = numSolicitud;
    autoSeleccionaProvinciaDistrito_MAS_Com(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvincia_MAS_Com", "#txtDescProvincia_MAS_Com", "#txtIdDistrito_MAS_Com", "#txtDescDistrito_MAS_Com", "#txtFechaInicial_MAS_Com", null, null, true);
    $("#txtFechaInicial_MAS_Com").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual
        onSelect: function () {
            $("#txtFechaFinal_MAS_Com").datepicker("option", "minDate", $("#txtFechaInicial_MAS_Com").val());
            setTimeout(function () {
                $("#txtFechaFinal_MAS_Com").focus();
            }, 100);
        }
    });
    $("#txtFechaFinal_MAS_Com").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy'
    });
    saltoSiguiente("#txtFechaFinal_MAS_Com", "#btnBuscarTodosMAS_Com");
    if (checkboxMarcadoTodasAreas_MAS_Com) {
        mdch("#chkBuscarTodasAreasMAS_Com", true);
    } else {
        mdch("#chkBuscarTodasAreasMAS_Com", false);
    }
    if ($("#txtHIdProvinciaMAS_Com").val() != "" && $("#txtHIdDistritoMAS_Com").val() != "") {
        //var idArea = getIdAreaMAR_Mac();
        if (tipoBusqueda_MAS_Com == 1) {
            $("#txtNumSolMAS_Com").val($("#txtHnumSolMAS_Com").val());
            buscarSolMAS($("#txtHnumSolMAS_Com").val(), 0, 0, "", "", valch("#chkBuscarTodasAreasMAS_Com"));
        } else if (tipoBusqueda_MAS_Com == 2) {
            $("#txtNumSolMAS_Com").val("");
            buscarSolMAS(-1, $("#txtHIdProvinciaMAS_Com").val(), $("#txtHIdDistritoMAS_Com").val(), $("#txtHfechaInicialMAS_Com").val(), $("#txtHfechaFinalMAS_Com").val(), valch("#chkBuscarTodasAreasMAS_Com"));
        }
        $("#txtIdProvincia_MAS_Com").val($("#txtHIdProvinciaMAS_Com").val());
        $("#txtDescProvincia_MAS_Com").val($("#txtHdescProvinciaMAS_Com").val());
        $("#txtIdDistrito_MAS_Com").val($("#txtHIdDistritoMAS_Com").val());
        $("#txtDescDistrito_MAS_Com").val($("#txtHdescDistritoMAS_Com").val());
        $("#txtFechaInicial_MAS_Com").val($("#txtHfechaInicialMAS_Com").val());
        $("#txtFechaFinal_MAS_Com").val($("#txtHfechaFinalMAS_Com").val());
    }
}
function autoSeleccionaProvinciaDistrito_MAS_Com(listaProvincias, usuarioProvincia, usuarioDistrito, idCompProv, descCompProv, idCompDist,
        descCompDist, idCompSiguiente, opcParaFuncionDistrito, componentes, booTodos) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: idCompProv, //"#txtIdProvinciaRep_Cat",
        descCompProvincia: descCompProv, //"#txtDescProvinciaRep_Cat",
        idCompDistrito: idCompDist, //"#txtIdDistritoRep_Cat",        
        descCompDistrito: descCompDist, //"#txtDescDistritoRep_Cat",
        idCompSiguiente: idCompSiguiente,
        componentes: componentes,
        booTodos: booTodos
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function after_ready_cat_monitorear_avance_solicitudes() {
    crearTablaMAS_Com("#listSolPen_Com", "#plistSolPen_Com");
    $('#txtNumSolMAS_Com').focus();
}
function siguienteMAS_Com(numsol) {
    checkboxMarcadoTodasAreas_MAS_Com = valch("#chkBuscarTodasAreasMAS_Com");
    cargaDinamicoComercial($("#txtHFlujoMAS_Com").val(), "accioncargasolicitudrecorrido", "#divPadreMAS_Com", {
        numSol: numsol,
        idArea: idArea_,
        idProvincia: $("#txtIdProvincia_MAS_Com").val(),
        descProvincia: $("#txtDescProvincia_MAS_Com").val(),
        idDistrito: $("#txtIdDistrito_MAS_Com").val(),
        descDistrito: $("#txtDescDistrito_MAS_Com").val(),
        fechaInicial: $("#txtFechaInicial_MAS_Com").val(),
        fechaFinal: $("#txtFechaFinal_MAS_Com").val()
    });
}

function atenderMAS_Com(numsol) {
    globalSolicitudAtender = numsol;
    var idArea = $("#txtHIdAreaMAS_Com").val();
    if (!crearTabNuevo('accionDerivarSolicitudes', 'DERIVAR SOLICITUDES', idArea)) {
        var arr = $("a:contains('DERIVAR SOLICITUDES')");
        if (arr !== undefined && arr != null && arr.length != 0) {
            $("#txtNumBuscarSolicitud_AS").val(numsol);
            setTimeout(function () {
                $("#btnBuscarSolicitud_AS").click();
            }, T_SMALL);
            $(arr[0]).click();
        }
    }
}
function buscarSolMAS(numinsc, idProvincia, idDistrito, fechaInicial, fechaFinal, todos) {
    
    ajaxGeneral("listasolpencat.htm", {
        insc: numinsc,
        idAreaSig: idArea_,
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        fechaInicial: fechaInicial,
        fechaFinal: fechaFinal,
        todos: todos
    },
    function () {
        $("#btnBuscarSolMAS_Com").button("option", "disabled", true);
        $("#btnBuscarTodosMAS_Com").button("option", "disabled", true);
        $("#listSolPen_Com").clearGridData();
        $("#listSolPen").trigger('reloadGrid');
        setMensaje("#mensajeMAS_Com", "CARGANDO SOLICITUDES ...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    var dataJson = JSON.parse(data);
                    var cantSolInconsistenciaFecha = 0;
                    var mjeInconsistenciaFecha = "";//cuando taco<0
                    for (var i in dataJson) {
                        var n = dataJson[i].numSolicitud;
                        var id = "000000000000" + n;
                        id = id.substr(id.length - 12, 12);

                        var taco = dataJson[i].tiempoAtencionCola;
                        var estiloInconsistenciaFecha = (taco < 0) ? "btnTr6" : "btnTr3";
                        if (taco < 0)
                            cantSolInconsistenciaFecha++;
                        var estilo = (dataJson[i].estadoTiempoAtencion == 3) ? "btnTr5" : (dataJson[i].estadoTiempoAtencion == 2) ? "btnTr4" : "btnTr";
                        dataJson[i].codigo = '<button class=\u0027btnatend\u0027 id=\u0027btnAtenderMAS_Com_solpen_numSolicitud\u0027 type=\u0027button\u0027 onclick=\u0027atenderMAS_Com(' + dataJson[i].numSolicitud + ');\u0027 ><img src=\u0027resources/imagenes/page-next.png\u0027/></button>';
                        dataJson[i].acc = "<input type='button' class='" + estilo + "' id=\u0027btnDetalleMAS_Com_solpen_numSolicitud" + id + "\u0027  value='" + n + "' onclick='siguienteMAS_Com(" + n + ");'>";
                        dataJson[i].tiempoAtencionCola = "<label class='" + estiloInconsistenciaFecha + "'>" + dataJson[i].tiempoAtencionCola + "</label>";
                        dataJson[i].id = n;
                        dataJson[i].serviciosSolicitadosCompleto = dataJson[i].serviciosSolicitados;
                        dataJson[i].serviciosSolicitados = recortarTexto(dataJson[i].serviciosSolicitados, 35);
                    }
                    mjeInconsistenciaFecha = ((cantSolInconsistenciaFecha > 0) ? "</br><span class='lbFracaso'>EXISTEN " + cantSolInconsistenciaFecha + " SOLICITUD(ES) CON N&deg; DE D&Iacute;AS NEGATIVO POR TENER FECHA DE REGISTRO MAYOR A LA FECHA ACTUAL</span>" : "");
                    $("#mensajeMAS_Com").html(mensaje + mjeInconsistenciaFecha);
                    $("#listSolPen_Com").jqGrid('setGridParam', {
                        data: dataJson
                    });
                    $("#listSolPen_Com").trigger('reloadGrid');
                    checkboxMarcadoTodasAreas_MAS_Com = false;

                },
                function (mensaje) {
                    $("#mensajeMAS_Com").html(mensaje);
                },
                function (mensaje) {
                    $("#mensajeMAS_Com").html(mensaje);
                }
        );
    }, function (a, b, errorThrow) {
        $("#mensajeMAS_Com").html(errorThrow);
    }, function () {
        $("#btnBuscarSolMAS_Com").button("option", "disabled", false);
        $("#btnBuscarTodosMAS_Com").button("option", "disabled", false);
        $("#txtNumSolMAS_Com").focus();
    });
}

