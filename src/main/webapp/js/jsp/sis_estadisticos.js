/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var arrayComponentesEstadisticos;
var arrParamEstadist;
function after_ready_estadisticos(listaAnio, listaMes, zonal, listaTipoBusquedaEmpresarial, listaTipoNotaCreditoDebito, listaZonales, listaLocalidad) {
    creaTablaListadoEstadisticos();
    asigna_eventos_estadisticos(listaAnio, listaMes, zonal, listaTipoBusquedaEmpresarial, listaTipoNotaCreditoDebito, listaZonales, listaLocalidad);
}
function asigna_eventos_estadisticos(listaAnio, listaMes, zonal, listaTipoBusquedaEmpresarial, listaTipoNotaCreditoDebito, listaZonales, listaLocalidad) {
    $("#btnGenerarEstadisticos").button();
    cargaDataAutoComp(listaMes, "#txtIdMesEstadisticos", "#txtDescMesEstadisticos", "#txtIdAnioEstadisticos", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txtIdAnioEstadisticos", "#txtDescAnioEstadisticos", "#btnGenerarEstadisticos", null, null, "20001");
    cargaDataAutoComp(listaMes, "#txtIdMesInicialEstadisticos", "#txtDescMesInicialEstadisticos", "#txtIdAnioInicialEstadisticos", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txtIdAnioInicialEstadisticos", "#txtDescAnioInicialEstadisticos", "#txtIdMesFinalEstadisticos", null, null, "20001");
    cargaDataAutoComp(listaMes, "#txtIdMesFinalEstadisticos", "#txtDescMesFinalEstadisticos", "#txtIdAnioFinalEstadisticos", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txtIdAnioFinalEstadisticos", "#txtDescAnioFinalEstadisticos", "#btnGenerarEstadisticos", null, null, "20001");
    cargaDataAutoComp(listaTipoNotaCreditoDebito, "#txtIdTipoNotaEstadisticos", "#txtDescTipoNotaEstadistico", "#txtIdTipoBusquedaEmpresarialEstadisticos");
    cargaDataAutoComp(listaZonales, "#txtIdZonalEstadisticos", "#txtDescZonalEstadistico", "#txtIdMesEstadisticos");
    cargaDataAutoComp(listaLocalidad, "#txtIdLocalidadEstadisticos", "#txtDescLocalidadEstadistico", "#txtIdMesEstadisticos");
//    cargaDataAutoComp(listaTipoBusquedaEmpresarial, "#txtIdTipoBusquedaEmpresarialEstadisticos", "#txtDescTipoBusquedaEmpresarialEstadisticos", "#txtIdProvinciaEstadisticos", function (idTipo) {
//        mostrarOcultarSegunBusquedaEmpresarial(idTipo);
//
//    });
    estilizaBoton("#btnGenerarEstadisticos", BTN.GENERAR);
    $(".divEstadisticos").each(function () {
        $(this).hide();
    });
    $("input[name=bESTADISTICOS]").click(function () {
        $("#list48Estadisticos").setSelection($(this).val());
    });

}
var arrayComponentesLugarEst = [];
function cargar_div_tipoBusqueda_Est(sel) {
    $(".divTipoBusquedaLugarEst").hide();
    arrayComponentesLugarEst = [];
    var nroreporte = $("input[name=bESTADISTICOS]:checked").val();
    $("#divSectorOperacionalEst").hide();
    switch (sel) {
        case TIPOBUSQUEDAEMPRESARIAL.EMPRESA:
            if (nroreporte === '19' || nroreporte === '20') {
                $("#txtIdTipoNotaEstadisticos").focus();
            } else {
                $("#txtIdMesEstadisticos").focus();
            }
            break;
        case TIPOBUSQUEDAEMPRESARIAL.ZONAL:
            asignarValorAC("#txtIdZonalEstadisticos", "#txtDescZonalEstadistico", "");
            $("#divZonalEst").show();
            $("#txtIdZonalEstadisticos").focus();
            arrayComponentesLugarEst = arrayComponentesLugarEst.concat([{
                    "id": "#txtIdZonalEstadisticos",
                    "descripcion": "ZONAL",
                    "tipoDato": TIPO_DATO.LONG,
                    "key": "id_zonal"
                }]);
            break;
        case TIPOBUSQUEDAEMPRESARIAL.LOCALIDAD:
            $("#divLocalidadEst").show();
            $("#txtIdLocalidadEstadisticos").focus();
            asignarValorAC("#txtIdLocalidadEstadisticos", "#txtDescLocalidadEstadistico", "");
            arrayComponentesLugarEst = arrayComponentesLugarEst.concat([{
                    "id": "#txtIdLocalidadEstadisticos",
                    "descripcion": "LOCALIDAD",
                    "tipoDato": TIPO_DATO.LONG,
                    "key": "id_localidad"
                }]);
            break;
        case TIPOBUSQUEDAEMPRESARIAL.PROVINCIA:
            $("#divProvinciaEst").show();
            $("#divDistritoEst").show();
            arrayComponentesLugarEst = arrayComponentesLugarEst.concat([{
                    "id": "#txtIdProvinciaEstadisticos",
                    "descripcion": "PROVINCIA",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "id_provincia"
                },
                {
                    "id": "#txtIdDistritoEstadisticos",
                    "descripcion": "DISTRITO",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key": "id_distrito"
                }
            ]);
            if (nroreporte === '26') {
                $("#divSectorOperacionalEst").show();
                arrayComponentesLugarEst.push({
                    id: "#txtIdSectOperGerEst",
                    descripcion: "SECTOR_OPERACIONAL",
                    tipoDato: TIPO_DATO.INTEGER,
                    key: "id_sector_operacional"
                });
            }
            $("#txtIdProvinciaEstadisticos").focus();
            break;
    }
    $("#txtTipoBusquedaEst").val(sel);
}

function seleccionarReporteEstadisticos(sel) {
    adcoui("#btnGenerarEstadisticos", true);
    $(".divEstadisticos").each(function () {
        $(this).hide();
    });
    $(".divEstadisticos").find("input[type=text]").val("");
    $("#msjEstadisticos").html("");
    $("#divEstadisticosTipoNotaMesAnio").show();
    $("#divOpcionesTipoBusquedaEst").show();
    $("#divEstadisticosTipoBusqueda").show();
    $(".itemBusquedaEst").show();
    $("#divMesAnioEst").show();
    mdch("#rbtRadioTodaEmpresaEst", true);
    mdch("#chkExcelEst_Ger", false);
    switch (sel) {
        case '15':
//            $("#divOpcionesTipoBusquedaEst").hide();
//            $("#divEstadisticosTipoBusqueda").hide();
            $("#divEstadisticosExcel").show();
//            $(".itemBusquedaEst").hide();
//            completaValoresEstadisticos([2]);
//            arrParamEstadist = arrayComponentesEstadisticos;
//            addCompNoObligatEstadist([3]);            
//            $("#txtTipoBusquedaEst").val(-1);
//            $("#txtIdMesEstadisticos").focus();
            saltoSiguiente("#txtIdZonalEstadisticos", "#txtIdMesEstadisticos");
            saltoSiguiente("#txtIdLocalidadEstadisticos", "#txtIdMesEstadisticos");
            saltoSiguiente("#txtIdDistritoEstadisticos", "#txtIdMesEstadisticos");
            completaValoresEstadisticos([2, 6]);
            arrParamEstadist = arrayComponentesEstadisticos;
            addCompNoObligatEstadist([0, 1, 3, 4, 5]);
            autoSeleccionaProvinciaDistrito_Estadisticos(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdMesEstadisticos", true);
            cargar_div_tipoBusqueda_Est('1');
            break;
        case '19':
        case '20':
        case '28':
            $("#divTipoNotaEst").show();
            completaValoresEstadisticos([2, 3, 6]);
            arrParamEstadist = arrayComponentesEstadisticos;
            addCompNoObligatEstadist([0, 1, 3, 4, 5]);
            autoSeleccionaProvinciaDistrito_Estadisticos(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdTipoNotaEstadisticos", true);
            saltoSiguiente("#txtIdTipoNotaEstadisticos", "#txtIdMesEstadisticos");
            saltoSiguiente("#txtIdZonalEstadisticos", "#txtIdTipoNotaEstadisticos");
            saltoSiguiente("#txtIdLocalidadEstadisticos", "#txtIdTipoNotaEstadisticos");
            saltoSiguiente("#txtIdDistritoEstadisticos", "#txtIdTipoNotaEstadisticos");
            cargar_div_tipoBusqueda_Est('1');
            $("#txtIdTipoNotaEstadisticos").focus();
            break;
        case '2':
        case '26':
        case '27':
        case '30':
        case '31':
            $("#divEstadisticosExcel").show();
            completaValoresEstadisticos([2, 6]);
            arrParamEstadist = arrayComponentesEstadisticos;
            addCompNoObligatEstadist([0, 1, 2, 3, 4, 5]);
            var componentes = {
                idCompSectOper: "#txtIdSectOperGerEst",
                descCompSectOper: "#txtDescSectOperEst",
                idCompSigSectOper: "#txtIdMesEstadisticos"
            };
            autoSeleccionaProvinciaDistrito_Estadisticos(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdMesEstadisticos", true, componentes);
            cargar_div_tipoBusqueda_Est('1');
            break;
        case '6':
            saltoSiguiente("#txtIdZonalEstadisticos", "#txtIdMesEstadisticos");
            saltoSiguiente("#txtIdLocalidadEstadisticos", "#txtIdMesEstadisticos");
            saltoSiguiente("#txtIdDistritoEstadisticos", "#txtIdMesEstadisticos");
            completaValoresEstadisticos([2, 6]);
            arrParamEstadist = arrayComponentesEstadisticos;
            addCompNoObligatEstadist([0, 1, 3, 4, 5, 6]);
            autoSeleccionaProvinciaDistrito_Estadisticos(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdMesEstadisticos", true);
            cargar_div_tipoBusqueda_Est('1');
            $("#divSoloAgua").show();
            break;
        case '32':
            $("#divOpcionesTipoBusquedaEst").hide();
            $("#divMesAnioEst").show();
            $("#divEstadisticosExcel").show();
            completaValoresEstadisticos([2]);
            arrParamEstadist = arrayComponentesEstadisticos;
            break;
        default:
            saltoSiguiente("#txtIdZonalEstadisticos", "#txtIdMesEstadisticos");
            saltoSiguiente("#txtIdLocalidadEstadisticos", "#txtIdMesEstadisticos");
            saltoSiguiente("#txtIdDistritoEstadisticos", "#txtIdMesEstadisticos");
            completaValoresEstadisticos([2, 6]);
            arrParamEstadist = arrayComponentesEstadisticos;
            addCompNoObligatEstadist([0, 1, 3, 4, 5]);
            autoSeleccionaProvinciaDistrito_Estadisticos(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdMesEstadisticos", true);
            cargar_div_tipoBusqueda_Est('1');
            break;
    }
}

function creaTablaListadoEstadisticos() {
    var mydata = [
        {
            id: "1",
            invdate: "Estad&iacute;stica de Conexiones Por Mes",
            name: "<input  type=radio id=b1ESTADISTICOS name=bESTADISTICOS value='1' onclick='habilitarEstadisticos()' />"
        },
        {
            id: "2",
            invdate: "Estad&iacute;stica MENSUAL DE CONVENIOS DE FACILIDADES DE PAGO POR PLAZO PACTADO",
            name: "<input  type=radio id=b2ESTADISTICOS name=bESTADISTICOS value='2' onclick='habilitarEstadisticos()' />"
        },
        {
            id: "3",
            invdate: "Estad&iacute;stica Mensual De Reclamos",
            name: "<input  type=radio id=b3ESTADISTICOS name=bESTADISTICOS value='3' onclick='habilitarEstadisticos()' />"
        },
        {
            id: "4",
            invdate: "Estad&iacute;stica MENSUAL DE SERVICIOS POR TIPO",
            name: "<input  type=radio id=b4ESTADISTICOS name=bESTADISTICOS value='4' onclick='habilitarEstadisticos()' />"
        },
        {
            id: "5",
            invdate: "Estad&iacute;stica DE UNIDADES DE USO",
            name: "<input  type=radio id=b5ESTADISTICOS name=bESTADISTICOS value='5' onclick='habilitarEstadisticos()' />"
        },
        {
            id: "6",
            invdate: "Estructura de consumos",
            name: "<input  type=radio id=b6ESTADISTICOS name=bESTADISTICOS value='6' onclick='habilitarEstadisticos()' />"
        },
        {
            id: "7",
            invdate: "FACTURACI\xD3N BRUTA - VENTAS TOTALES DEL MES",
            name: "<input  type=radio id=b7ESTADISTICOS name=bESTADISTICOS value='7' onclick='habilitarEstadisticos()' />"
        },
        {
            id: "8",
            invdate: "ESTAD\xEDSTICA COLATERALES por MES",
            name: "<input  type=radio id=b8ESTADISTICOS name=bESTADISTICOS value='8' onclick='habilitarEstadisticos()' />"
        },
        {
            id: "9",
            invdate: "FACTURACI\xD3N NETA - VENTAS TOTALES DEL MES",
            name: "<input  type=radio id=b9ESTADISTICOS name=bESTADISTICOS value='9' onclick='habilitarEstadisticos()' />"
        }, /* SE PASO A REPORTES GERENCIAL 10 11
         {
         id:"10",
         invdate:"INGRESOS DIARIOS A NIVEL DE LOCALIDADES",
         name:"<input  type=radio id=b10ESTADISTICOS name=bESTADISTICOS value='10' onclick='habilitarEstadisticos()' />"
         },
         {
         id:"11",
         invdate:"INGRESOS DIARIOS A NIVEL EN LOCALIDADES",
         name:"<input  type=radio id=b11ESTADISTICOS name=bESTADISTICOS value='11' onclick='habilitarEstadisticos()' />"
         },*/
//    {
//        id:"12",
//        invdate:"RESUMEN DE NOTAS DE ABONO EMITIDAS EN EL MES",
//        name:"<input  type=radio id=b12ESTADISTICOS name=bESTADISTICOS value='12' onclick='habilitarEstadisticos()' />"
//    },
//    {
//        id:"13",
//        invdate:"RESUMEN DE NOTAS DE CARGO EMITIDAS EN EL MES",
//        name:"<input  type=radio id=b13ESTADISTICOS name=bESTADISTICOS value='13' onclick='habilitarEstadisticos()' />"
//    },
        {
            id: "14",
            invdate: "ESTAD&Iacute;STICA MENSUAL DE RECLAMOS POR TIPO",
            name: "<input  type=radio id=b14ESTADISTICOS name=bESTADISTICOS value='14' onclick='habilitarEstadisticos()' />"
        },
        {
            id: "15",
            invdate: "RESUMEN DE COBRANZA TOTAL DEL MES",
            name: "<input  type=radio id=b15ESTADISTICOS name=bESTADISTICOS value='15' onclick='habilitarEstadisticos()' />"
        },
//    {
//        id:"16",
//        invdate:"PROVISION DE COBRANZA DUDOSA",
//        name:"<input  type=radio id=b16ESTADISTICOS name=bESTADISTICOS value='16' onclick='habilitarEstadisticos()' />"
//    },
        {
            id: "17",
            invdate: "DETALLE DE RECIBOS EN CONVENIO",
            name: "<input  type=radio id=b17ESTADISTICOS name=bESTADISTICOS value='17' onclick='habilitarEstadisticos()' />"
        }/*,
         {
         id:"18",
         invdate:"DETALLE VENTAS DE COLATERALES",
         name:"<input  type=radio id=b18ESTADISTICOS name=bESTADISTICOS value='18' onclick='habilitarEstadisticos()' />"
         }*/,
        {
            id: "19",
            invdate: "RESUMEN/DETALLE DE NOTAS DEL MES",
            name: "<input  type=radio id=b19ESTADISTICOS name=bESTADISTICOS value='19' onclick='habilitarEstadisticos()' />"
        },
        {
            id: "20",
            invdate: "RESUMEN DE NOTAS EMITIDAS EN EL MES",
            name: "<input  type=radio id=b20ESTADISTICOS name=bESTADISTICOS value='20' onclick='habilitarEstadisticos()' />"
        },
        {
            id: "21",
            invdate: "CONCILIACI\xd3N DE CUENTAS POR COBRAR POR PERIODO",
            name: "<input  type=radio id=b21ESTADISTICOS name=bESTADISTICOS value='21' onclick='habilitarEstadisticos()' />"
        }/*, SE PASO A REPORTES GERENCIAL 22 23 24 25 26
         {
         id:"22",
         invdate:"TICKETS DE RECAUDACI\xd3N DE LOS CARS",
         name:"<input  type=radio id=b22ESTADISTICOS name=bESTADISTICOS value='22' onclick='habilitarEstadisticos()' />"
         },
         {
         id:"23",
         invdate:"INGRESO DIARIOS POR ZONALES - METAS COMERCIALES",
         name:"<input  type=radio id=b23ESTADISTICOS name=bESTADISTICOS value='23' onclick='habilitarEstadisticos()' />"
         },
         {
         id:"24",
         invdate:"DETALLE COBRANZA DIARIA POR ZONALES",
         name:"<input  type=radio id=b24ESTADISTICOS name=bESTADISTICOS value='24' onclick='habilitarEstadisticos()' />"
         },
         {
         id:"25",
         invdate:"AN\xc1LISIS DE RECAUDACI\xd3N SOBRE FACTURACI\xd3N",
         name:"<input  type=radio id=b25ESTADISTICOS name=bESTADISTICOS value='25' onclick='habilitarEstadisticos()' />"
         }*/, {
            id: "26",
            invdate: "USUARIOS POR SECTOR OPERACIONAL",
            name: "<input  type=radio id=b26ESTADISTICOS name=bESTADISTICOS value='26' onclick='habilitarEstadisticos()' />"
        }, {
            id: "27",
            invdate: "FACTURACI\xd3N ELECTRONICA BRUTA",
            name: "<input  type=radio id=b27ESTADISTICOS name=bESTADISTICOS value='27' onclick='habilitarEstadisticos()' />"
        }, {
            id: "28",
            invdate: "NOTA DE CR&Eacute;DITO-D&Eacute;BITO ELECTRONICOS",
            name: "<input  type=radio id=b28ESTADISTICOS name=bESTADISTICOS value='28' onclick='habilitarEstadisticos()' />"
        }, {
            id: "29",
            invdate: "CONCILIACI\xd3N DE FACTURAS ELECTRONICAS POR COBRAR POR PERIODO",
            name: "<input  type=radio id=b29ESTADISTICOS name=bESTADISTICOS value='29' onclick='habilitarEstadisticos()' />"
        }, {
            id: "30",
            invdate: "UNIDADES DE USO TOTALES",
            name: "<input  type=radio id=b30ESTADISTICOS name=bESTADISTICOS value='30' onclick='habilitarEstadisticos()' />"
        }, {
            id: "31",
            invdate: "CONVENIOS POR FRACCIONAMIENTO",
            name: "<input  type=radio id=b31ESTADISTICOS name=bESTADISTICOS value='31' onclick='habilitarEstadisticos()' />"
        }, {
            id: "32",
            invdate: "CONSUMO ATRIBUIBLE",
            name: "<input  type=radio id=b32ESTADISTICOS name=bESTADISTICOS value='32' onclick='habilitarEstadisticos()' />"
        }
    ];
    jQuery("#list48Estadisticos").jqGrid({
        data: mydata,
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowNum: 30,
        rowList: [30],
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
                width: 400,
                align: 'left',
                classes: 'textUpper'
            },
            {
                name: 'name',
                index: 'name',
                width: 200,
                align: 'center',
                editable: true
            }
        ],
        // pager: "#plist48REP_CAT",
        viewrecords: true,
        sortname: 'id',
        groupingView: {
            groupField: ['name']
        },
        onSelectRow: function (rowid, status, e) {
//            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];
            var idRadio = $("#list48Estadisticos input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                seleccionarReporteEstadisticos(rowid);
            }
        }
    });
}
function autoSeleccionaProvinciaDistrito_Estadisticos(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente, booTodos, componentes) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaEstadisticos",
        descCompProvincia: "#txtDescProvinciaEstadisticos",
        idCompDistrito: "#txtIdDistritoEstadisticos",
        descCompDistrito: "#txtDescDistritoEstadisticos",
        idCompSiguiente: idCompSiguiente,
        booTodos: booTodos,
        funcionDistrito: funcionAutoCompDistrito_Estadisticos,
        componentes: componentes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function completaValoresEstadisticos(arrComponentes, flagAdd) {
//    if (!flagAdd || flagAdd == null || flagAdd == undefined) {
    arrayComponentesEstadisticos = [];
//    }
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayComponentesEstadisticos = arrayComponentesEstadisticos.concat([{
                        id: "#txtIdProvinciaEstadisticos",
                        descripcion: "PROVINCIA",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_provincia"
                    }]);
                break;
            case 1:
                arrayComponentesEstadisticos = arrayComponentesEstadisticos.concat([{
                        id: "#txtIdDistritoEstadisticos",
                        descripcion: "DISTRITO",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_distrito"
                    }]);
                break;

            case 2:
                arrayComponentesEstadisticos = arrayComponentesEstadisticos.concat([{
                        id: "#txtIdMesEstadisticos",
                        descripcion: "MES",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "mes"
                    }, {
                        id: "#txtIdAnioEstadisticos",
                        descripcion: "A&NtildeO",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "anio"
                    }]);
                break;
            case 3:
                arrayComponentesEstadisticos = arrayComponentesEstadisticos.concat([{
                        id: "#txtIdTipoNotaEstadisticos",
                        descripcion: "TIPO_NOTA",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "P_TIPO_NOTA"
                    }]);
                break;
            case 4:
                arrayComponentesEstadisticos = arrayComponentesEstadisticos.concat([{
                        id: "#txtIdZonalEstadisticos",
                        descripcion: "ZONAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "P_ZONAL"
                    }]);
                break;
            case 5:
                arrayComponentesEstadisticos = arrayComponentesEstadisticos.concat([{
                        id: "#txtIdLocalidadEstadisticos",
                        descripcion: "LOCALIDAD",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "P_LOCALIDAD"
                    }]);
                break;
            case 6:
                arrayComponentesEstadisticos = arrayComponentesEstadisticos.concat([{
                        id: "#txtTipoBusquedaEst",
                        descripcion: "TIPO_B\xDASQUEDA",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "tipo_busqueda"
                    }]);
                break;
            case 7:
                arrayComponentesEstadisticos = arrayComponentesEstadisticos.concat([{
                        id: "#txtIdMesInicialEstadisticos",
                        descripcion: "MES_INICIAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "mesInicial"
                    }, {
                        id: "#txtIdAnioInicialEstadisticos",
                        descripcion: "A&NtildeO_INICIAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "anioInicial"
                    }, {
                        id: "#txtIdMesFinalEstadisticos",
                        descripcion: "MES_FINAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "mesFinal"
                    }, {
                        id: "#txtIdAnioFinalEstadisticos",
                        descripcion: "A&NtildeO_FINAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "anioFinal"
                    }]);
                break;
            case 8:
                arrayComponentesEstadisticos = arrayComponentesEstadisticos.concat([{
                        id: "#txtIdSectOper_SE",
                        descripcion: "SECTOR_OPERACIONAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_sector_operacional"
                    }]);
                break;
        }
    }
}
function habilitarEstadisticos() {
    $("#msjEstadisticos").text("");
    $("#btnGenerarEstadisticos").button("option", "disabled", false);
}
function unirCamposEst(arrayAnterior, valor) {
    return ((valor > -1) ? arrayComponentesLugarEst.concat(arrayAnterior) : arrayAnterior);
}
function generarEstadisticos() {
    $("#msjEstadisticos").text("");
    //trabajar aqui
    var mensaje = evaluarCamposVacios(unirCamposEst(arrayComponentesEstadisticos, $("#txtTipoBusquedaEst").val()), null, true);
    if (isNotVacio(mensaje)) {
        setMensaje("#msjEstadisticos", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    } else {
        descargarEstadisticos();
    }
}

function descargarEstadisticos() {
    var numero_reporte = $('input[name=bESTADISTICOS]:checked').attr('value');
    var dataReport = {
        filename: "reporte",
        format: $("#chkExcelEst_Ger").is(":checked") ? "xls" : "pdf",
        nro_rep: numero_reporte,
        parametros: serializeParametrosRequest(unirCamposEst(arrParamEstadist, $("#txtTipoBusquedaEst").val()))
    };
    console.log(dataReport);
    $.download('generarEstadisticos.htm', $.param(dataReport), "btnGenerarEstadisticos", "msjEstadisticos", "GENERANDO ESTADISTICO",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
}

function funcionAutoCompDistrito_Estadisticos(idProvincia, componentes) {
    return function (idDistrito) {
        if (componentes !== null && componentes !== undefined && componentes.idCompSectOper !== undefined && componentes.idCompSectOper !== null)
            obtenerSectoresOperacionales(idProvincia, idDistrito, componentes.idCompSectOper, componentes.descCompSectOper, componentes.idCompSigSectOper, null, true);
    };
}

function addCompNoObligatEstadist(arrComponentes) {
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrParamEstadist = arrParamEstadist.concat([{
                        id: "#txtDescProvinciaEstadisticos",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_provincia"
                    }]);
                break;
            case 1:
                arrParamEstadist = arrParamEstadist.concat([{
                        id: "#txtDescDistritoEstadisticos",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_distrito"
                    }]);
                break;
            case 2:
                arrParamEstadist = arrParamEstadist.concat([{
                        id: "#txtDescSectOperEst",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_sector_operacional"
                    }]);
                break;
            case 3:
                arrParamEstadist = arrParamEstadist.concat([{
                        id: "#txtDescMesEstadisticos",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_mes"
                    }]);
                break;
            case 4:
                arrParamEstadist = arrParamEstadist.concat([{
                        id: "#txtDescZonalEstadistico",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_zonal"
                    }]);
                break;
            case 5:
                arrParamEstadist = arrParamEstadist.concat([{
                        id: "#txtDescLocalidadEstadistico",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_localidad"
                    }]);
                break;
            case 6:
                arrParamEstadist = arrParamEstadist.concat([{
                        id: "#chkSoloAguaEst_Ger",
                        tipoDato: TIPO_DATO.BOOLEAN,
                        key: "flag_agua",
                        tipoComp: "checkbox"
                    }]);
                break;
        }
    }
}