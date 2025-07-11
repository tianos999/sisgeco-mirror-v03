/* 
 * @autor Luis Gabriel
 */
function inicializar_mac_mantenimientoTasasMunicipales(listaProvinciasForZonas, usuarioProvincia, usuarioDistrito, usuarioZonal) {
    $("#btnNuevoAdminTasMun_Mac").button();
    $("#btnMostrarAdminTasMun_Mac").button();
    estilizaBoton("#btnMostrarAdminTasMun_Mac", BTN.BUSCAR);
    estilizaBoton("#btnNuevoAdminTasMun_Mac", BTN.NUEVO);
    $("#btnMostrarAdminTasMun_Mac").click(function () {
        var datos = [
            {
                id: "#txtIdProvinciaAdminTasMun_Mac",
                descripcion: "PROVINCIA"
            },
            {
                id: "#txtIdDistritoAdminTasMun_Mac",
                descripcion: "DISTRITO"
            }
        ];
        var mensaje = evaluarCamposVacios(datos);
        if ($.trim(mensaje).length !== 0) {
            $("#mensaAdminTasMun_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            var idProvincia = $("#txtIdProvinciaAdminTasMun_Mac").val();
            var idDistrito = $("#txtIdDistritoAdminTasMun_Mac").val();
            obtenerTasasMunicipalesByProviDistri_Mac(idProvincia, idDistrito);
        }
    });
    cargaDataAutoComp(listaProvinciasForZonas, "#txtIdProvinciaAdminTasMun_Mac", "#txtDescProvinciaAdminTasMun_Mac", "#txtIdDistritoAdminTasMun_Mac",
            function (idProvincia) {
                obtenerDistritos(idProvincia, usuarioDistrito, "#txtIdDistritoAdminTasMun_Mac", "#txtDescDistritoAdminTasMun_Mac", "#btnMostrarAdminTasMun_Mac");
            });
    var dataAutoSeleccionaProvinciaDistrito = {
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        usuarioZonal: usuarioZonal,
        idCompProvincia: "#txtIdProvinciaAdminTasMun_Mac",
        descCompProvincia: "#txtDescProvinciaAdminTasMun_Mac",
        idCompDistrito: "#txtIdDistritoAdminTasMun_Mac",
        descCompDistrito: "#txtDescDistritoAdminTasMun_Mac",
        idCompSiguiente: "#btnMostrarAdminTasMun_Mac"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    $("#btnNuevoAdminTasMun_Mac").click(function () {
        var datos = [
            {
                id: "#txtIdProvinciaAdminTasMun_Mac",
                descripcion: "PROVINCIA"
            },
            {
                id: "#txtIdDistritoAdminTasMun_Mac",
                descripcion: "DISTRITO"
            }
        ];
        var mensaje = evaluarCamposVacios(datos);
        if ($.trim(mensaje).length !== 0) {
            $("#mensaAdminTasMun_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            nuevaTasaByProvinciaDistritoMac();
        }
    });
    crearTablaTasasMunicipales_Mac();
}

function after_ready_cat_mantenimientoTasasMunicipales(idPreProvincia, descPreProvincia, idPreDistrito, descPreDistrito) {
    $("#btnNuevoAdminTasMun_Mac").hide();
    console.log("idPreProvincia = " + idPreProvincia);
    console.log("idPreDistrito = " + idPreDistrito);
    if (idPreProvincia != "" && idPreDistrito != "") {
        $("#txtIdProvinciaAdminTasMun_Mac").val(idPreProvincia);
        $("#txtIdDistritoAdminTasMun_Mac").val(idPreDistrito);
        $("#txtDescProvinciaAdminTasMun_Mac").val(descPreProvincia);
        $("#txtDescDistritoAdminTasMun_Mac").val(descPreDistrito);
        obtenerTasasMunicipalesByProviDistri_Mac($("#txtIdProvinciaAdminTasMun_Mac").val(), $("#txtIdDistritoAdminTasMun_Mac").val());
        cargarDistritoForTasasMunicipalesMac();//para que cargar todos los distritos
//        $("#txtIdDistritoAdminTasMun_Mac").focus();
    }
}
function nuevaTasaByProvinciaDistritoMac() {
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaAdminTasMun_Mac").val();
    data.idDistrito = $("#txtIdDistritoAdminTasMun_Mac").val();
    data.descProvincia = $("#txtDescProvinciaAdminTasMun_Mac").val();
    data.descDistrito = $("#txtDescDistritoAdminTasMun_Mac").val();
    data.idCorrTasaMunicipal = -1;
    cargaDinamicoComercial($("#id_flujo_AdminTasMun_Mac").val(), "accionMantenimientoTasasMunicipalesDetalle", "#adminTasasMunicipalesMac", data);
}
function obtenerTasasMunicipalesByProviDistri_Mac(idProvincia, idDistrito) {
    var data = new Object();
    data.idProvi = idProvincia;
    data.idDistri = idDistrito;
    ajaxGeneral("buscarTasasMunicipalesByProvinciaDistrito.htm", data, function () {
        $("#btnMostrarAdminTasMun_Mac").blur();
        $("#btnNuevoAdminTasMun_Mac").hide();
        $("#listTasasMunicipalesProviDistrito").clearGridData();
        $("#listTasasMunicipalesProviDistrito").trigger('reloadGrid');
        setMensaje("#mensaAdminTasMun_Mac", "BUSCANDO...", MSG.INFO);
        $("#btnMostrarAdminTasMun_Mac").button("option", "disabled", true);
        $("#btnNuevoAdminTasMun_Mac").button("option", "disabled", true);
        limpiarAdminTasMuns_Mac();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datat = JSON.parse(data);
            $("#mensaAdminTasMun_Mac").html(msg);
            cargarTablaTasasMunicipalesByProvinciaDistrito(datat);
        }, function (msg) {
            $("#mensaAdminTasMun_Mac").html(msg);
        }, function (msg) {
            $("#mensaSumiUsuario").html(msg);
        });
    }, function () {

    }, function () {
        $("#btnMostrarAdminTasMun_Mac").button("option", "disabled", false);
        $("#btnNuevoAdminTasMun_Mac").show();
        $("#btnNuevoAdminTasMun_Mac").button("option", "disabled", false);
    });
}
function limpiarAdminTasMuns_Mac() {
    $(".dsAdminTasMun_Mac").val("");
}
function cargarTablaTasasMunicipalesByProvinciaDistrito(datos) {
    if (datos !== null) {
        $("#txtIdProvinciaAdminTasMun_Mac").val($("#txtIdProvinciaAdminTasMun_Mac").val());
        $("#txtIdDistritoAdminTasMun_Mac").val($("#txtIdDistritoAdminTasMun_Mac").val());
        $("#txtDescProvinciaAdminTasMun_Mac").val($("#txtDescProvinciaAdminTasMun_Mac").val());
        $("#txtDescDistritoAdminTasMun_Mac").val($("#txtDescDistritoAdminTasMun_Mac").val());

        for (var i in datos) {
            datos[i].idCorrTasaMunicipalAux = datos[i].idCorrTasaMunicipal;
            datos[i].idCorrTasaMunicipal = "<input type=\u0027button\u0027 id=\u0027btn_tbm_" + i + "\u0027 class=\u0027btnTr\u0027 "
                    + "onclick=\u0027mostrarDetalleTasaMunicipalSeleccionada(" + datos[i].idCorrTasaMunicipal + ")\u0027 "
                    + "value=\u0027" + datos[i].idCorrTasaMunicipal + "\u0027>";
            datos[i].provinciaDistrito = "" + datos[i].descProvincia + "-" + datos[i].descDistrito;

        }
        $("#listTasasMunicipalesProviDistrito").jqGrid('setGridParam', {
            data: datos
        });
        $("#listTasasMunicipalesProviDistrito").trigger('reloadGrid');
    }
}

function crearTablaTasasMunicipales_Mac() {
    $("#listTasasMunicipalesProviDistrito").jqGrid({
        datatype: "local",
        height: 'auto',
        width: '700',
        rowNum: 15,
        rowList: [15],
        colNames: ['ID TASA', 'ID TASA AUX', 'DESCRIPCION TASA', 'ID PROVINCIA', 'ID DISTRITO', 'DESC. PROVINCIA', 'DESC. DISTRITO', 'PRECIO', 'HABILITADO', 'PROVINCIA-DISTRITO'],
        colModel: [
            {
                name: 'idCorrTasaMunicipal',
                index: 'idCorrTasaMunicipal',
                width: 7,
                search: false
            },
            {
                name: 'idCorrTasaMunicipalAux',
                index: 'idCorrTasaMunicipalAux',
                width: 7,
                search: false,
                hidden: true,
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 30,
                search: true
            },
            {
                name: 'idProvincia',
                index: 'idProvincia',
                sorttype: "int",
                width: 2,
                hidden: true,
                search: false
            },
            {
                name: 'idDistrito',
                index: 'idDistrito',
                sorttype: "int",
                width: 2,
                hidden: true,
                search: false
            },
            {
                name: 'descProvincia',
                index: 'descProvincia',
                width: 2,
                align: 'center',
                hidden: true,
                search: false
            },
            {
                name: 'descDistrito',
                index: 'descDistrito',
                width: 2,
                align: 'center',
                hidden: true,
                search: false
            },
            {
                name: 'precio',
                index: 'precio',
                width: 8,
                align: 'right'
            },
            {
                name: 'habilitado',
                index: 'habilitado',
                width: 10,
                align: 'center'
            },
            {
                name: 'provinciaDistrito',
                index: 'provinciaDistrito',
                width: 20,
                align: 'center',
                search: false
            }
        ],
        pager: "#plistTasasMunicipalesProviDistrito",
        viewrecords: true,
        caption: "RELACI&Oacute;N DE TASAS MUNICIPALES POR PROVINCIA-DISTRITO"
    });
    $.addBtnImprimir("#listTasasMunicipalesProviDistrito");
    $.addFuncBuscar("#listTasasMunicipalesProviDistrito");
}

function mostrarDetalleTasaMunicipalSeleccionada(idCorrTasaMunicipal) {
//    $("#txtHIdCorrTasMunInsertar").val(idCorrTasaMunicipal);
    var listaTasas = $("#listTasasMunicipalesProviDistrito").getGridParam('data');
    var tasa;
    for (var i in listaTasas) {
        if (listaTasas[i].idCorrTasaMunicipalAux === idCorrTasaMunicipal) {
            tasa = listaTasas[i];
            break;
        }
    }
    var data = new Object();
    data.idCorrTasaMunicipal = tasa.idCorrTasaMunicipalAux;
    data.idProvincia = tasa.idProvincia;
    data.descProvincia = tasa.descProvincia;
    data.idDistrito = tasa.idDistrito;
    data.descDistrito = tasa.descDistrito;
    data.descripcion = tasa.descripcion;
    data.precio = tasa.precio;
    data.habilitado = (tasa.habilitado === "SI" ? true : false);
    cargaDinamicoComercial($("#id_flujo_AdminTasMun_Mac").val(), "accionMantenimientoTasasMunicipalesDetalle", "#adminTasasMunicipalesMac", data);
}

function cargarDistritoForTasasMunicipalesMac() {
    var idProvincia = $("#txtIdProvinciaAdminTasMun_Mac").val();
    var idDistrito = $("#txtIdDistritoAdminTasMun_Mac").val();
    obtenerDistritos(idProvincia, idDistrito, "#txtIdDistritoAdminTasMun_Mac", "#txtDescDistritoAdminTasMun_Mac", "#btnMostrarAdminTasMun_Mac",
            null, false, false, function () {
                asignarValorAC("#txtIdDistritoAdminTasMun_Mac", "#txtDescDistritoAdminTasMun_Mac", idDistrito);
            });
}