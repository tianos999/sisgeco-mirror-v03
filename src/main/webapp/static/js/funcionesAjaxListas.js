/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/******************* PARA LISTAS AUTOCOMPLETABLES **************************/

function ajaxListaAutoComplete(url, dataPost, txtIdComp, txtDescComp, txtIdSiguiente, funcionExe, asyncrono, recargable, funcionVacio, otroCampo, funcionEnd, todos) {

    var frec = null;
    if (recargable == undefined || recargable == null || recargable == true) {
        frec = function () {
            ajaxListaAutoComplete(url, dataPost, txtIdComp, txtDescComp, txtIdSiguiente, funcionExe, false, recargable, funcionVacio, otroCampo);
        };
    } else {
        frec = null;
    }
    ajaxGeneral(url, dataPost, function () {
        estilosInicioBusquedaAC(txtIdComp, txtDescComp);
    }, function (datar) {
        try {

            var datarjson = JSON.parse(datar);
        } catch (e) {
            peticionAjaxSesionInvalida(datar);
            return;
        }
        if (todos) {
            datarjson.push({
                id: "0",
                descripcion: "TODOS"
            });
            datarjson.sort(sortById);
        }
        cargaDataAutoComp(datarjson, txtIdComp, txtDescComp, txtIdSiguiente, function (parametro, parametro2) {
            if (funcionExe !== undefined && funcionExe !== null && funcionExe !== "") {
                funcionExe(parametro, parametro2);
                $(txtIdComp).focus();
            }
        }, null, null, frec, otroCampo);
        estilosFinBusquedaAC(txtIdComp, txtDescComp);
        if (datar != '[]') {
        } else {
            $(txtDescComp).addClass("lbFracaso");
            $(txtDescComp).val(".:.ERROR.:.");
            if (funcionVacio != undefined && funcionVacio != null) {
                funcionVacio();
            }
        }
        //Fin
    }, function () {
    }, function () {
        $(txtIdComp).focus();
        if (funcionEnd !== undefined && funcionEnd !== null) {
            funcionEnd();
        }
    }, asyncrono);
}

function ajaxListaAutoCompleteTodos(url, dataPost, txtIdComp, txtDescComp, txtIdSiguiente, funcionExe, asyncrono, recargable, funcionVacio, otroCampo) {

    var frec = null;
    if (recargable == undefined || recargable == null || recargable == true) {
        frec = function () {
            ajaxListaAutoCompleteTodos(url, dataPost, txtIdComp, txtDescComp, txtIdSiguiente, funcionExe, false, recargable, funcionVacio, otroCampo);
        };
    } else {
        frec = null;
    }
    ajaxGeneral(url, dataPost, function () {
        estilosInicioBusquedaAC(txtIdComp, txtDescComp);
    }, function (datar) {
        try {

            var datarjson = JSON.parse(datar);
        } catch (e) {
            peticionAjaxSesionInvalida(datar);
            return;
        }
        cargaDataAutoComp(agregaItemTodos(datarjson), txtIdComp, txtDescComp, txtIdSiguiente, function (parametro, parametro2) {
            if (funcionExe !== undefined && funcionExe !== null && funcionExe !== "") {
                funcionExe(parametro, parametro2);
                $(txtIdComp).focus();
            }
        }, null, null, frec, otroCampo);
        estilosFinBusquedaAC(txtIdComp, txtDescComp);
        if (datar != '[]') {
        } else {
            $(txtDescComp).addClass("lbFracaso");
            $(txtDescComp).val(".:.ERROR.:.");
            if (funcionVacio != undefined && funcionVacio != null) {
                funcionVacio();
            }
        }
        //Fin
    }, function () {
    }, function () {
        $(txtIdComp).focus();
    }, asyncrono);
}
/*
 * @augments
 * booTodos : Si es true agrega a la lista item '0' de 'Todos Distritos' 
 */
function obtenerDistritos(idProvincia, idDistrito, txtIdDistrito, txtDescDistrito, txtIdSiguiente, funcion, booTodos, asyn, funcionEnd) {
    var data = {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        autoload: false,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };
    ajaxListaAutoComplete('obtenerDistritos.htm', data, txtIdDistrito, txtDescDistrito, txtIdSiguiente, funcion, asyn, false, null, null, funcionEnd);

}

function obtenerDistritosTodos(idProvincia, idDistrito, txtIdDistrito, txtDescDistrito, txtIdSiguiente, funcion, booTodos, asyn) {
    var data = {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        autoload: false,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };
    ajaxListaAutoCompleteTodos('obtenerDistritos.htm', data, txtIdDistrito, txtDescDistrito, txtIdSiguiente, funcion, asyn, false);

}

function obtenerLocalidades(idProvincia, idDistrito, txtIdLocalidad, txtDescLocalidad, txtIdSiguiente, funcion, booTodos, asyn) {
    var data = {
        id_provincia: idProvincia,
        id_distrito: idDistrito,
        autoload: false,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };
    ajaxListaAutoComplete('obtenerLocalidades.htm', data, txtIdLocalidad, txtDescLocalidad, txtIdSiguiente, funcion, asyn, false);
}

function obtenerLocalidadesAutoProvDist(idProvincia, idDistrito, txtIdLocalidad, txtDescLocalidad, txtIdSiguiente, funcion, booTodos) {
    var data = {
        id_provincia: idProvincia,
        id_distrito: idDistrito,
        autoload: false,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };

    ajaxGeneral('obtenerLocalidades.htm', data, function () {
        estilosInicioBusquedaAC(txtIdLocalidad, txtDescLocalidad);

    }, function (datar) {
        var data = JSON.parse(datar);

        cargaDataAutoComp(data, txtIdLocalidad, txtDescLocalidad, txtIdSiguiente, function (parametro, parametro2) {
            if (funcion !== undefined && funcion !== null && funcion !== "") {
                funcion(parametro, parametro2);
                $(txtIdLocalidad).focus();
            }
        }, null, null, null, null);

        estilosFinBusquedaAC(txtIdLocalidad, txtDescLocalidad);
        if (datar.length > 0) {
            asignarValorAC(txtIdLocalidad, txtDescLocalidad, data[0].id, function () {
                $(txtIdSiguiente).focus();
            });
        } else {
            $(txtDescLocalidad).addClass("lbFracaso");
            $(txtDescLocalidad).val(".:.ERROR.:.");
        }

    }, function () {
    }, function () {
    });


}

function obtenerMarcasMedidor(txtIdMarca, txtDescMarca, txtIdSiguiente, booTodos, funcion) {
    var data = {
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };
    ajaxListaAutoComplete('obtenerMarcas.htm', data, txtIdMarca, txtDescMarca, txtIdSiguiente, funcion, false);
}


function obtenerDistritosUsuario(idProvincia, txtIdDistrito, txtDescDistrito, txtIdSiguiente, funcion, asyn) {
    var data = {
        idProvincia: idProvincia
    };
    ajaxListaAutoComplete('obtenerDistritosUsuario.htm', data, txtIdDistrito, txtDescDistrito, txtIdSiguiente, funcion, asyn, false);
}

/**
 * Obtiene los sectores operacionales de un determinado distrito. Select de tabla TbSectorOperacional
 * @param {type} idProvincia
 * @param {type} idDistrito
 * @param {type} txtIdSector
 * @param {type} txtDescSector
 * @param {type} txtIdSiguiente
 * @param {type} funcion
 * @param {type} booTodos
 * @param {type} asyn
 * @returns {undefined}
 */
function obtenerSectoresOperacionales(idProvincia, idDistrito, txtIdSector, txtDescSector, txtIdSiguiente, funcion, booTodos, asyn) {
    var data = {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };
    ajaxListaAutoComplete('obtenerSectoresOperacionales.htm', data, txtIdSector, txtDescSector, txtIdSiguiente, funcion, asyn);
}

function obtenerSectorComercial(idProvincia, idDistrito, txtIdSector, txtDescSector, txtIdSiguiente, funcion, booTodos, asyn, funcionEnd) {
    var data = {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };
    ajaxListaAutoComplete('obtenerSectores.htm', data, txtIdSector, txtDescSector, txtIdSiguiente, funcion, asyn, null, null, null, funcionEnd);
}
function obtenerFuenteAbastecimiento(idProvincia, idDistrito, txtIdSector, txtDescSector, txtIdSiguiente, funcion, booTodos, asyn) {
    var data = {
        provincia: idProvincia,
        distrito: idDistrito,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };
    ajaxListaAutoComplete('obtenerSectorAgua.htm', data, txtIdSector, txtDescSector, txtIdSiguiente, funcion, asyn);
}
//function obtenerSituacionConexion(txtSitConexRep_Cat, funcion, booTodos , asyn){
//    var data={        
//        todos :(booTodos!== undefined && booTodos!== null)? booTodos :false
//    };
//    ajaxListaAutoComplete('obtenerSituacionConexion.htm',data,txtSitConexRep_Cat, funcion, asyn);
//}

function obtenerCiclos(idProvincia, idDistrito, txtIdCiclo, txtDescCiclo, txtIdSiguiente, funcion, booTodos, asyn) {
    var data = {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };
    ajaxListaAutoComplete('obtenerCiclos.htm', data, txtIdCiclo, txtDescCiclo, txtIdSiguiente, funcion, asyn);
}

function obtenerRutasLectura(idProvincia, idDistrito, idSectorComercial, txtIdRutas, txtDescRutas, txtIdSiguiente, funcion, booTodos, asyn, funcionVacio) {
    var data = {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        idSectorComercial: idSectorComercial,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };
    ajaxListaAutoComplete('obtenerRutasLectura.htm', data, txtIdRutas, txtDescRutas, txtIdSiguiente, funcion, asyn, true, funcionVacio);
}

function obtenerRutasLecturaProvinciaDistrito(idProvincia, idDistrito, txtIdRutas, txtDescRutas, txtIdSiguiente, funcion, asyn, funcionVacio, otroCampo) {
    var data = {
        idProvincia: idProvincia,
        idDistrito: idDistrito
    };
    ajaxListaAutoComplete('obtenerRutasLecturaProvinciaDistrito.htm', data, txtIdRutas, txtDescRutas, txtIdSiguiente, funcion, asyn, true, funcionVacio, otroCampo);
}

function obtenerRutasReparto(idProvincia, idDistrito, idSectorComercial, txtIdRutaReparto, txtDescRutaReparto, txtIdSiguiente, funcion, booTodos, asyn, funcionVacio) {
    var data = {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        idSectorComercial: idSectorComercial,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };
    ajaxListaAutoComplete('obtenerRutasReparto.htm', data, txtIdRutaReparto, txtDescRutaReparto, txtIdSiguiente, funcion, asyn, true, funcionVacio);
}

function obtenerManzanas(idProvincia, idDistrito, idSector, txtIdManzana, txtDescManzana, txtIdSiguiente, funcion, booTodos, asyn) {
    ajaxGeneral('obtenerManzanas.htm', {
        id_provincia: idProvincia,
        id_distrito: idDistrito,
        id_sector: idSector,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    }, function () {
        $(txtIdManzana).autocomplete("destroy");
        $(txtIdManzana).val("");
        $(txtDescManzana).val("");
    }, function (datar) {
        cargaDataAutoComp(JSON.parse(datar), txtIdManzana, txtDescManzana, txtIdSiguiente, funcion, null, null, function () {
            obtenerManzanas(idProvincia, idDistrito, idSector, txtIdManzana, txtDescManzana, txtIdSiguiente, funcion, booTodos, asyn);
        });
    }, function () {
    }, function () {
    }, asyn);
}

function obtenerZonas(idProvincia, idDistrito, txtNumZona, txtTipoZona, txtDescZona, txtIdSiguiente, booTodos, funcionExe, txtIdTipoZona) {
    if (idProvincia == null || $.trim(idProvincia).length === 0 || idDistrito == null || $.trim(idDistrito).length === 0) {
        console.log("Provincia y Distrito deben seleccionarse para cargar las zonas");
        return;
    }
    ajaxGeneral("obtenerZonasPorProvinciaDistrito.htm", {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    },
            function () {
                $(txtNumZona).autocomplete("destroy");
                $(txtIdTipoZona).val("");
                $(txtTipoZona).val("");
                $(txtNumZona).val("");
                $(txtDescZona).val("");
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    cargaDataAutoCompConTipo(JSON.parse(data), txtNumZona, txtDescZona, txtTipoZona, txtIdSiguiente, 2, null, function () {
                        obtenerZonas(idProvincia, idDistrito, txtNumZona, txtTipoZona, txtDescZona, txtIdSiguiente, booTodos, null, txtIdTipoZona);
                    }, funcionExe, txtIdTipoZona);
                },
                function (mensaje) {
                }, function (mensaje) {
        }, true);
    }, function () {
    }, function () {
    }, false);
}

function obtenerZonasPorProvinciaDistritoSector(idProvincia, idDistrito, idSector, txtNumZona, txtTipoZona, txtDescZona, txtIdSiguiente, booTodos, funcionExe) {
    if (idProvincia == null || $.trim(idProvincia).length === 0 || idDistrito == null || $.trim(idDistrito).length === 0) {
        console.log("Provincia y Distrito deben seleccionarse para cargar las zonas");
        return;
    }
    ajaxGeneral("obtenerZonasPorProvinciaDistritoSector.htm", {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        idSector: idSector,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    },
            function () {
                $(txtNumZona).autocomplete("destroy");
                $(txtTipoZona).val("");
                $(txtNumZona).val("");
                $(txtDescZona).val("");
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    cargaDataAutoCompConTipo(JSON.parse(data), txtNumZona, txtDescZona, txtTipoZona, txtIdSiguiente, 2, null, function () {
                        obtenerZonas(idProvincia, idDistrito, txtNumZona, txtTipoZona, txtDescZona, txtIdSiguiente, booTodos);
                    }, funcionExe);
                },
                function (mensaje) {
                }, function (mensaje) {
        }, true);
    }, function () {
    }, function () {
    }, false);
}

function getListaOficinasRecaudacionHabilitadas(idText, descText, siguiente, booTodos, funcionExe) {
    ajaxGeneral("obtenerListaOficinasRecaudacionHabilitadas.htm", null, function () {
        estilosInicioBusquedaAC(idText, descText);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, dat) {
            var data = JSON.parse(dat);
            data = (booTodos !== undefined && booTodos !== null && booTodos) ? agregaItemTodos(data) : data;
            data.sort(sortById);
            estilosFinBusquedaAC(idText, descText);
            cargaDataAutoComp(data, idText, descText, siguiente, funcionExe, 1, null, function () {
                getListaOficinasRecaudacionHabilitadas(idText, descText, siguiente, booTodos, funcionExe);
            });
        }, function (error) {
            console.log(error);
        }, function (error) {
            console.logalert(error);
        }, true, true, true);
    }, function (a, b, errorThrow) {
        console.log(errorThrow);
    }, function () {
    }, false);
}

function getListaBancosEmpresa(idText, descText, siguiente, funcionexe) {
    ajaxGeneral("obtenerListaBancosEmpresa.htm", null, function () {
        estilosInicioBusquedaAC(idText, descText);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, dat) {
            var data = JSON.parse(dat);
            data.sort(sortById);
            estilosFinBusquedaAC(idText, descText);
            cargaDataAutoComp(data, idText, descText, siguiente, funcionexe, 1, null, function () {
                getListaBancosEmpresa(idText, descText, siguiente, funcionexe);
            });
        }, function (error) {
            console.log(error);
        }, function (error) {
            console.logalert(error);
        }, true, true, true);
    }, function (a, b, errorThrow) {
        console.log(errorThrow);
    }, function () {
    }, false);
}

function getListaRecaudadoresPorSupervisor(idTxt, descTxt, nextTxt, dniSupervisor) {
    ajaxGeneral("obtenerRecaudadoresPorSupervisor.htm", {
        dniSupervisor: dniSupervisor
    }, function () {
    },
            function (datar) {
                ejecutarSuccessDefault(datar, function (mensaje, data) {
                    var dataRec = JSON.parse(data);
                    dataRec.sort(sortByDesc);
                    cargaDataAutoComp(dataRec, idTxt, descTxt, nextTxt, null, 1, null, function () {
                        getListaRecaudadoresPorSupervisor(idTxt, descTxt, nextTxt, dniSupervisor);
                    });
                }, function (mensaje) {
                }, function (mensaje) {
                });
            }, function (a, b, errorThrow) {
    }, function () {
    }, false);
}

function obtenerVias(idProvincia, idDistrito, txtNumVia, txtTipoVia, txtDescVia, txtIdSiguiente, booTodos) {
    if (idProvincia == null || $.trim(idProvincia).length === 0 || idDistrito == null || $.trim(idDistrito).length === 0) {
        console.log("Provincia y Distrito deben seleccionarse para cargar las vias");
        return;
    }
    ajaxGeneral("obtenerViasPorProvinciaDistrito.htm", {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    },
            function () {
                $(txtNumVia).autocomplete("destroy");
                $(txtTipoVia).val("");
                $(txtNumVia).val("");
                $(txtDescVia).val("");
            },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (mensaje, data) {
                            cargaDataAutoCompConTipo(JSON.parse(data), txtNumVia, txtDescVia, txtTipoVia, txtIdSiguiente, 2, null, function () {
                                obtenerVias(idProvincia, idDistrito, txtNumVia, txtTipoVia, txtDescVia, txtIdSiguiente, booTodos);
                            });
                        },
                        function (mensaje) {
                        }, function (mensaje) {
                }, true);
            }, function () {
    }, function () {
    }, false);
}

function obtenerConceptos(txtIdConcepto, txtDescConcepto, txtIdSiguiente) {
    ajaxGeneral("obtenerListaConceptos.htm", {}, function () {
    }, function (data) {
        var dd = JSON.parse(data);
        var d = JSON.parse(dd.data);
        cargaDataAutoComp(d, txtIdConcepto, txtDescConcepto, txtIdSiguiente, null, null, null,
                function () {
                    obtenerConceptos(txtIdConcepto, txtDescConcepto, txtIdSiguiente);
                });
    }, function () {
    }, function () {
    }, false);
}

function obtenerCategorias(txtIdCategoria, txtDescCategoria, txtIdSiguiente, funcion, booTodos) {   //Se le agrego mas parametros para usar en el cargaDataAutoComp -- cpulache 
    ajaxGeneral("obtenerCategorias.htm", {
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    },
            function () {
                $(txtIdCategoria).autocomplete("destroy");
                $(txtDescCategoria).val("");
                $(txtIdCategoria).val("");
            }, function (datar) {
        cargaDataAutoComp(JSON.parse(datar), txtIdCategoria, txtDescCategoria, txtIdSiguiente,
                function (idCategoria) {
                    if (funcion !== undefined && funcion !== null && funcion !== "") {
                        funcion(idCategoria);
                    }
                }, null, null, function () {
            obtenerCategorias(txtIdCategoria, txtDescCategoria, txtIdSiguiente, funcion, booTodos);
        });
    }, function () {
    }, function () {
    }, false);
}

function obtenerTipoPagoRecibo(txtIdTipoPago, txtDescTipoPago, txtIdSiguiente, funcion) {
    ajaxGeneral("obtenerTipoPagoRecibo.htm", {},
            function () {
                $(txtIdTipoPago).autocomplete("destroy");
                $(txtDescTipoPago).val("");
                $(txtIdTipoPago).val("");
            }, function (datar) {
        cargaDataAutoComp(JSON.parse(datar), txtIdTipoPago, txtDescTipoPago, txtIdSiguiente,
                function (idCategoria) {
                    if (funcion !== undefined && funcion !== null && funcion !== "") {
                        funcion(idCategoria);
                    }
                }, null, null, function () {
            obtenerTipoPagoRecibo(txtIdTipoPago, txtDescTipoPago, txtIdSiguiente, funcion);
        });
    }, function () {
    }, function () {
    }, false);
}

function obtenerAmbitosTarifarios(txtIdAmbitoTarifario, txtDescAmbitoTarifario, txtIdSiguiente, funcion) {
    ajaxGeneral("obtenerAmbitosTarifarios.htm", {
    },
            function () {
                $(txtIdAmbitoTarifario).autocomplete("destroy");
                $(txtDescAmbitoTarifario).val("");
                $(txtIdAmbitoTarifario).val("");
            }, function (datar) {
        cargaDataAutoComp(JSON.parse(datar), txtIdAmbitoTarifario, txtDescAmbitoTarifario, txtIdSiguiente,
                function (txtIdAmbitoTarifario) {
                    if (funcion !== undefined && funcion !== null && funcion !== "") {
                        funcion(txtIdAmbitoTarifario);
                    }
                });
    }, function () {
    }, function () {
    }, false);
}

function obtenerCIUU(txtIdCiiu, txtDescCiiu, txtIdSiguiente) {
    cargaDataAutoComp([], txtIdCiiu, txtDescCiiu, txtIdSiguiente, null, 3);
    ajaxGeneral("obtenerCIUU.htm", {},
            function () {
            }, function (datar) {
        var dd = JSON.parse(datar);
        var d = JSON.parse(dd.data);
        cargaDataAutoComp(d, txtIdCiiu, txtDescCiiu, txtIdSiguiente, null, 3, null, function () {
            obtenerCIUU(txtIdCiiu, txtDescCiiu, txtIdSiguiente);
        });
    }, function () {
    }, function () {
    }, false
            );
}

function obtenerSectorAgua_Cat(txtIdSectorAgua, txtDescSectorAgua, idSiguiente, prov, dist) {
    ajaxGeneral("obtenerSectorAgua.htm", {
        provincia: prov,
        distrito: dist
    },
            function () {
                $(txtIdSectorAgua).autocomplete("destroy");
                $(txtDescSectorAgua).val("");
                $(txtIdSectorAgua).val("");
            }, function (datar) {
        cargaDataAutoComp(JSON.parse(datar), txtIdSectorAgua, txtDescSectorAgua, idSiguiente, null, null, null, function () {
            obtenerSectorAgua_Cat(txtIdSectorAgua, txtDescSectorAgua, idSiguiente, prov, dist)
        });
    }, function () {
    }, function () {
    }, false);

}

function obtenerSectorAguaBySectorCalidad_Cat(txtIdSectorAgua, txtDescSectorAgua, idSiguiente, idSectorCalidadAgua, funcionExito) {
    ajaxGeneral("obtenerSectorAguaBySectorCalidad.htm", {
        idSectorCalidadAgua: idSectorCalidadAgua
    }, function () {
        $(txtIdSectorAgua).autocomplete("destroy");
        $(txtDescSectorAgua).val("");
        $(txtIdSectorAgua).val("");
    }, function (datar) {
        cargaDataAutoComp(JSON.parse(datar), txtIdSectorAgua, txtDescSectorAgua, idSiguiente, null, null, null, function () {
            obtenerSectorAguaBySectorCalidad_Cat(txtIdSectorAgua, txtDescSectorAgua, idSiguiente, idSectorCalidadAgua, funcionExito);
        });
        if (funcionExito !== null && funcionExito !== undefined && funcionExito !== "") {
            funcionExito();
        }
    }, function () {
    }, function () {
    }, false);
}

function obtenerSectorCalidadAgua_Cat(txtIdSectorCalidadAgua, txtDescSectorCalidadAgua, idSiguiente, prov, dist, funcionRecargar) {
    ajaxGeneral("obtenerSectorCalidadAgua.htm", {
        provincia: prov,
        distrito: dist
    }, function () {
        $(txtIdSectorCalidadAgua).autocomplete("destroy");
        $(txtDescSectorCalidadAgua).val("");
        $(txtIdSectorCalidadAgua).val("");
    }, function (datar) {
        cargaDataAutoComp(JSON.parse(datar), txtIdSectorCalidadAgua, txtDescSectorCalidadAgua, idSiguiente, funcionRecargar, null, null, function () {
            obtenerSectorCalidadAgua_Cat(txtIdSectorCalidadAgua, txtDescSectorCalidadAgua, idSiguiente, prov, dist, funcionRecargar);
        });
    }, function () {
    }, function () {
    }, false);
}

function obtenerSectorDesague_Cat(txtIdSectorDesague, txtDescSectorDesague, idSiguiente, prov, dist) {
    ajaxGeneral("obtenerSectorDesague.htm", {
        provincia: prov,
        distrito: dist
    },
            function () {
                $(txtIdSectorDesague).autocomplete("destroy");
                $(txtIdSectorDesague).val("");
                $(txtDescSectorDesague).val("");
            }, function (datar) {
        cargaDataAutoComp(JSON.parse(datar), txtIdSectorDesague, txtDescSectorDesague, idSiguiente, null, null, null, function () {
            obtenerSectorDesague_Cat(txtIdSectorDesague, txtDescSectorDesague, idSiguiente, prov, dist);
        });
    }, function () {
    }, function () {
    }, false);
}


function obtenerGrupos(txtIdGrupo, txtDescGrupo, txtIdSiguiente, todos) {
    var toSend = {
        todos: false
    };
    if (todos !== undefined && todos !== null) {
        toSend.todos = todos;
    }
    ajaxGeneral("obtenerGrupos.htm", toSend, function () {
        $(txtIdGrupo).autocomplete("destroy");
        $(txtIdGrupo).val("");
        $(txtDescGrupo).val("");
    }, function (datar) {
        var dd = JSON.parse(datar);
        var d = JSON.parse(dd.data);
        cargaDataAutoComp(d, txtIdGrupo, txtDescGrupo, txtIdSiguiente, null, null, null, function () {
            obtenerGrupos(txtIdGrupo, txtDescGrupo, txtIdSiguiente, todos);
        });
    }, function () {
    }, function () {
    }, false);
}

function obtenerUsuariosSistema(txtIdUsuario, txtDescUsuario, txtIdSiguiente, lbMensaje) {
    ajaxGeneral("listaTodosUsuarios.htm", null, function () {
    },
            function (data) {
                try {
                    var data1 = JSON.parse(data);
                    cargaDataAutoComp(JSON.parse(data1.data), txtIdUsuario, txtDescUsuario, txtIdSiguiente, null, null, null, function () {
                        obtenerUsuariosSistema(txtIdUsuario, txtDescUsuario, txtIdSiguiente);
                    });
                    $(lbMensaje).html("<span class='lbinfo2'>" + data1.mensaje + "</span>");
                } catch (e) {
                    $(lbMensaje).html(msjErrorJSONData);
                    return;
                }

                if (usuarioMsjRpta !== null && usuarioMsjRpta.length > 0) {
                    $("#txtDNI_ALEENVMEN").val(usuarioMsjRpta);
                    $("#txtDNI_ALEENVMEN").autocomplete("search", usuarioMsjRpta);
                    usuarioMsjRpta = null;
                }

            }, function () {
    }, function () {
    }, false);
}

function obtenerUsuariosHabilitados(txtIdUsuario, txtDescUsuario, txtIdSiguiente, funcionexe) {
    ajaxGeneral("obtenerUsuariosHabilitados.htm", null, function () {
    },
            function (data) {
                try {
                    cargaDataAutoComp(JSON.parse(data), txtIdUsuario, txtDescUsuario, txtIdSiguiente, funcionexe, null, null, function () {
                        obtenerUsuariosHabilitados(txtIdUsuario, txtDescUsuario, txtIdSiguiente, funcionexe);
                    });
                } catch (e) {
                    return;
                }
            }, function () {
    }, function () {
    }, false);
}

function obtenerListaMateriales(idDestino, descDestino, descTipo, idSiguiente, minLen) {
    ajaxGeneral("obtenerListaMateriales.htm", null, function () {
    },
            function (data) {
                try {

                } catch (e) {
                    $(lbMensaje).html(msjErrorJSONData);
                    return;
                }
            }, function () {
    }, function () {
    }, false);
}

function getListaTOProyectoConexiones(lista) {
    var listaTO = new Array();
    for (var i in lista) {
        var to = {
            id: lista[i].idCorrProyectoConexiones,
            descripcion: lista[i].nombreProyecto
        };
        listaTO.push(to);
    }
    return listaTO;
}

function getListaReclamoProblemaPorTipo(reclamoProblema, idTipoReclamoProblema, txtProblema, txtDesProblema, txtIdSiguiente, funcionSelect, funcionVacio, funcionEnd, todos) {
    var data = {
        reclamoProblema: reclamoProblema, // si lo que se quiere es lista de reclamos(1) o problemas(2). 
        idTipoReclamoProblema: idTipoReclamoProblema
    };
    ajaxListaAutoComplete('getListaReclamoProblemaPorTipo.htm', data, txtProblema, txtDesProblema, txtIdSiguiente, funcionSelect, false, true, funcionVacio, true, funcionEnd, todos);
}

function obtenerCarsPorOficina(idCorrOficina, txtIdOficina, txtDescOficina, txtIdSiguiente, funcion, asyn, recargable, funcionVacio, otroCampo, funcionEnd) {
    ajaxListaAutoComplete('obtenerCarsPorOficina.htm', {idCorrOficina: idCorrOficina},
            txtIdOficina, txtDescOficina, txtIdSiguiente, funcion, asyn, recargable, funcionVacio, otroCampo, funcionEnd);
}

function obtenerCisternasPorMedioDespacho(idTipoMedioDespachoT, txtIdOficina, txtDescOficina, txtIdSiguiente, funcion, asyn, recargable, funcionVacio, otroCampo, funcionEnd) {
    ajaxListaAutoComplete('obtenerCisternasPorMedioDespacho.htm', {idTipoMedioDespachoT: idTipoMedioDespachoT},
            txtIdOficina, txtDescOficina, txtIdSiguiente, funcion, asyn, recargable, funcionVacio, otroCampo, funcionEnd);
}

function getListaReclamoMedioProbatorio(idMedioProbatorio, desMedioProbatorio, txtIdSiguiente, funcion, funcionVacio, funcionEnd) {
    ajaxListaAutoComplete('getListaReclamoMedioProbatorio.htm', null, idMedioProbatorio, desMedioProbatorio, txtIdSiguiente, funcion, true, true, funcionVacio, true, funcionEnd);
}

function getListaNotificador(idNotificador, nombreNotificador, txtIdSiguiente, funcion, funcionVacio, funcionEnd) {
    ajaxListaAutoComplete('getListaNotificador.htm', null, idNotificador, nombreNotificador, txtIdSiguiente, funcion, true, true, funcionVacio, true, funcionEnd);
}

function getListaNotificadorPorProvincia(idProvincia, idNotificador, nombreNotificador, txtIdSiguiente, funcion, funcionVacio, funcionEnd) {
    var data = {
        idProvincia: idProvincia
    };
    ajaxListaAutoComplete('getListaNotificadorPorProvincia.htm', data, idNotificador, nombreNotificador, txtIdSiguiente, funcion, true, true, funcionVacio, true, funcionEnd);
}

function obtenerUsuariosSistemaByProvinciaDistrito(txtIdUsuario, txtDescUsuario, txtIdSiguiente, idProvincia, idDistrito, lbMensaje, booTodos) {
    var datos = {
        idProvincia: idProvincia, idDistrito: idDistrito
    };
    ajaxGeneral("listaUsuariosByProvinciaDistrito.htm", datos, function () {
        $(lbMensaje).html("<span class='lbinfo'>CARGANDO USUARIOS...</span>");
    },
            function (data) {
                try {
                    var data1 = JSON.parse(data);
                    var lista = new Array();
                    booTodos = (booTodos !== undefined && booTodos !== null) ? booTodos : false;
                    if (booTodos) {
                        var listaTmp = new Array();
                        listaTmp.push({
                            id: "-1",
                            descripcion: "TODOS"
                        });
                        lista = listaTmp.concat(JSON.parse(data1.data));
                    } else {
                        lista = JSON.parse(data1.data);
                    }
                    console.log(lista);
                    cargaDataAutoComp(lista, txtIdUsuario, txtDescUsuario, txtIdSiguiente, null, null, null, function () {
                        obtenerUsuariosSistemaByProvinciaDistrito(txtIdUsuario, txtDescUsuario, txtIdSiguiente, idProvincia, idDistrito);
                    });
                    $(lbMensaje).html("<span class='lbinfo2'>" + data1.mensaje + "</span>");
                    asignarValorAC(txtIdUsuario, txtDescUsuario, "");
                } catch (e) {
                    $(lbMensaje).html(msjErrorJSONData);
                    return;
                }

                if (usuarioMsjRpta !== null && usuarioMsjRpta.length > 0) {
                    $("#txtDNI_ALEENVMEN").val(usuarioMsjRpta);
                    $("#txtDNI_ALEENVMEN").autocomplete("search", usuarioMsjRpta);
                    usuarioMsjRpta = null;
                }

            }, function () {
    }, function () {
    }, false);
}

function getListaEncuestador(idEncuestador, nombreEncuestador, txtIdSiguiente, funcion, funcionVacio, funcionEnd) {
    ajaxListaAutoComplete('getListaEncuestador.htm', null, idEncuestador, nombreEncuestador, txtIdSiguiente, funcion, true, true, funcionVacio, true, funcionEnd);
}

function getListaSupervisorEncuesta(idSupervisorEncuesta, nombreSupervisorEncuesta, txtIdSiguiente, funcion, funcionVacio, funcionEnd) {
    ajaxListaAutoComplete('getListaSupervisorEncuesta.htm', null, idSupervisorEncuesta, nombreSupervisorEncuesta, txtIdSiguiente, funcion, true, true, funcionVacio, true, funcionEnd);
}

function getListaIncidenciasPorTipo(idTipoIncidenciaT, txtIncidencia, txtDesIncidencia, txtIdSiguiente, funcion, funcionVacio, funcionEnd, todos) {
    var data = {
        idTipoIncidenciaT: idTipoIncidenciaT
    };
    ajaxListaAutoComplete('getListaIncidenciasPorTipo.htm', data, txtIncidencia, txtDesIncidencia, txtIdSiguiente, funcion, true, true, funcionVacio, true, funcionEnd, todos);
}

function obtenerTipoPagoReciboRecaudorElectronico(txtIdTipoPago, txtDescTipoPago, txtIdSiguiente, funcion) {
    ajaxGeneral("obtenerTipoPagoReciboRecaudadorElect.htm", {},
            function () {
                $(txtIdTipoPago).autocomplete("destroy");
                $(txtDescTipoPago).val("");
                $(txtIdTipoPago).val("");
            }, function (datar) {
        cargaDataAutoComp(JSON.parse(datar), txtIdTipoPago, txtDescTipoPago, txtIdSiguiente,
                function (idCategoria) {
                    if (funcion !== undefined && funcion !== null && funcion !== "") {
                        funcion(idCategoria);
                    }
                }, null, null, function () {
            obtenerTipoPagoReciboRecaudorElectronico(txtIdTipoPago, txtDescTipoPago, txtIdSiguiente, funcion);
        });
    }, function () {
    }, function () {
    }, false);
}

function obtenerRecaudadoresElectronicos(txtDniRecaudador, txtNombresRecaudador, txtIdSiguiente, funcion) {
    ajaxGeneral("obtenerRecaudadoresElectronicos.htm", {},
            function () {
                $(txtDniRecaudador).autocomplete("destroy");
                $(txtNombresRecaudador).val("");
                $(txtDniRecaudador).val("");
            }, function (datar) {
        cargaDataAutoComp(JSON.parse(datar), txtDniRecaudador, txtNombresRecaudador, txtIdSiguiente,
                function (idCategoria) {
                    if (funcion !== undefined && funcion !== null && funcion !== "") {
                        funcion(idCategoria);
                    }
                }, null, null, function () {
            obtenerRecaudadoresElectronicos(txtDniRecaudador, txtNombresRecaudador, txtIdSiguiente, funcion);
        });
    }, function () {
    }, function () {
    }, false);
}
function buscarActividadesOtassParaAutoCom(idProyectoOtass, txtIdActividadOtass, txtDesActividadOtass, txtIdSiguiente, funcionExe, asyn, recargable) {
    ajaxListaAutoComplete('buscarActividadesOtassParaAutoCom.htm', {idProyectoOtass: idProyectoOtass}, txtIdActividadOtass, txtDesActividadOtass, txtIdSiguiente, funcionExe, true, true, null, true);
}