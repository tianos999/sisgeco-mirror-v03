var procesoAbrir;
var procesoTemporal;
var idArea;
var idCompSiguiente;
var relojMostrarUsuario;
var P_IGV = 98;
var P_RED = 95;
var P_TOT = 999999998;
var P_TOT_SIMU = 999999999;
var P_DIF = 999999999;

function compareDetalleRecibo_Fac(concepto1, concepto2) {
    var con1 = concepto1.numServicio;
    var con2 = concepto2.numServicio;
    if (concepto1.imponible === false) {
        con1 = con1 * 1000;
        if (concepto1.numServicio == P_IGV || concepto1.numServicio == P_RED) {
            con1 = con1 * 1000;
        }
    }
    if (concepto2.imponible === false) {
        con2 = con2 * 1000;
        if (concepto2.numServicio == P_IGV || concepto2.numServicio == P_RED) {
            con2 = con2 * 1000;
        }
    }
    return con1 - con2;
}

function cargaDataListAuto(listaMzn, datalist, destino, idSgte, idTablaTipo, funcion) {
    //$(destino).unbind();
    var listaManzanaMuni = listaMzn;
    var opt;

    saltoSiguienteDataList(destino, idSgte);

    for (var i in listaManzanaMuni)
    {
        opt += "<option>" + listaManzanaMuni[i].descripcion + "</option>";
    }
    $(datalist).html(opt);

    $(destino).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 27) {
            $(destino).val("");
        } else {
            tecla = event.keyCode;
            if (tecla == 115) {

            } else
            if (tecla == 113) {
                if ((idTablaTipo === undefined || idTablaTipo === null)) {
                    return;
                }
                if (idTablaTipo != null) {
                    getDataOT(idTablaTipo, function () {
                        $(destino).unbind();
                        $(destino).addClass("autocompleteBuscando");
                    }, function (dat) {
                        cargaDataListAuto(dat, datalist, destino, idSgte, idTablaTipo);
                    }, function (exito) {
                        $(destino).removeClass("autocompleteBuscando");
                        if (exito !== true) {
                            cargaDataListAuto(listaMzn, datalist, destino, idSgte, idTablaTipo);
                        }
                        $(destino).focus();
                    });
                }
            }
        }
        var encontro = false;
        $(destino).blur(function () {
            for (var x in listaManzanaMuni)
            {
                if (listaManzanaMuni[x].descripcion == $.trim($(destino).val())) {
                    encontro = true;
                }
            }
            if (!encontro) {
                $(destino).val("");
            }
        });
        if (funcion != null) {
            //estilosInicioBusquedaAC(idDestino, descDestino);
            funcion();
            //estilosFinBusquedaAC(idDestino, descDestino);
        }
    });
}

function cargaDataAutoComp(data, idDestino, descDestino, idSiguiente, funcionexe, minLen, idTablaTipo, funcionReg, otroCampo, casesensitive, txtActivaF4) {
    if (data === undefined || data === null || data === "") {
        return;
    }
    var dat = [];
    saltoSiguiente(idDestino, idSiguiente);
    var todos = false;
    var minLength = (minLen === null) ? 0 : minLen;
    var otroCampoAux;
    for (var i in data) {
        if (data[i].id === "-1") {
            todos = true;
        }
        var ob = {};
        var id = $.trim(data[i].id);
        var descripcion = data[i].descripcion;
        ob.value = id;
        ob.label = id + " | " + decodificaHtml(descripcion);
        if (otroCampo !== undefined && otroCampo !== null && otroCampo === true) {
            ob.label = id + " | " + decodificaHtml(descripcion);//+" | "+data[i].otroCampo;
            ob.otroCampo = data[i].otroCampo;
        }
        dat[i] = ob;
    }
    $(idDestino).autocomplete("destroy");

    if (casesensitive !== undefined && casesensitive !== null && casesensitive === true) {
        $(descDestino).addClass('autocompcasesensitive');
    } else {
        $(descDestino).addClass('autocomp');
    }

    $(idDestino).addClass('autocomp');
    $(idDestino).autocomplete({
        source: dat,
        selectFirst: true,
        autoFocus: false,
        delay: 0,
        minLength: minLength,
        select: function (event, ui) {
            $(idDestino).val($.trim((ui.item.label).split(' | ')[0]));
            $(descDestino).val((ui.item.label).split(' | ')[1]);
            if (funcionexe !== undefined && funcionexe !== null && funcionexe !== "")
            {
                if (otroCampo !== undefined && otroCampo !== null && otroCampo === true) {
                    funcionexe($.trim($.trim((ui.item.label).split(' | ')[0])), $.trim($.trim((ui.item.otroCampo))));
                } else {
                    funcionexe($.trim($.trim((ui.item.label).split(' | ')[0])));
                }
            }
            if (!$.browser.mozilla) {
                $(idSiguiente).focus();
            }
        },
        search: function (event, ui) {
            $(descDestino).val("");
        }
    });
    $(idDestino).autocomplete("flushCache");
    $(idDestino).focus(function () {
        this.select();
    });
    $(idDestino).blur(function () {
        if ($(descDestino).val().length == "0" || $(idDestino).val().length == "0") {
            $(descDestino).val("");
            $(idDestino).val("");
        }
    });
    $(idSiguiente).keypress(
            function (event) {
                var key = event.which || event.keyCode;
                if (event.shiftKey && key == 9) {
                    $(idSiguiente).val($.trim($(idSiguiente).val()));
                    $(idSiguiente).blur();
                    $(idDestino).focus();
                    return false;
                }
                return true;
            });
    $(idDestino).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;

        if (tecla == 13) {
            if ($(descDestino).val().length == "0" || $(idDestino).val().length == "0") {
                $(descDestino).val("");
                $(idDestino).val("");
            }
            $(idSiguiente).focus();
        } else if (tecla == 27) {
            $(descDestino).val("");
        } else if (tecla >= 48 && tecla <= 57) {
            if ($(idDestino).val().length + 1 >= minLength) {
                $(idDestino).autocomplete("search", $(idDestino).val() + String.fromCharCode(tecla));
            }
        } else {
            tecla = event.keyCode;
            //console.log(tecla);
            if (tecla == 113) {//keyCode=f2                
                var val = '';
                $(idDestino).autocomplete({
                    minLength: 0
                });
                $(idDestino).autocomplete("search", val);
                $(idDestino).autocomplete({
                    minLength: minLen
                });
            } else if (tecla == 115) {//keyCode=f4                
                if ((idTablaTipo === undefined || idTablaTipo === null) && (funcionReg === undefined || funcionReg === null)) {
                    return;
                }
                if (idTablaTipo != null) {// cuando la lista a recargar es de un objeto tipo                                        
                    if ($(txtActivaF4).val() === undefined || $(txtActivaF4).val() === null || $(txtActivaF4).val() === 'true') {
                        getDataOT(idTablaTipo, function () {
                            estilosInicioBusquedaAC(idDestino, descDestino);
                        }, function (dat) {
                            if (todos === true) {
                                agregaItemTodos(dat);
                            }
                            cargaDataAutoComp(dat, idDestino, descDestino, idSiguiente, funcionexe, minLen, idTablaTipo, null, null, null, txtActivaF4);
                        }, function (exito) {
                            estilosFinBusquedaAC(idDestino, descDestino);
                            if (exito !== true) {
                                cargaDataAutoComp(data, idDestino, descDestino, idSiguiente, funcionexe, minLen, idTablaTipo, null, null, null, txtActivaF4);
                            }
                            $(idDestino).focus();
                        });
                    }
                } else if (funcionReg != null) {// cuando la lista a recargar no es de un objeto tipo(tabla, etc)
                    estilosInicioBusquedaAC(idDestino, descDestino);
                    funcionReg();
                    estilosFinBusquedaAC(idDestino, descDestino);
                }
            }
        }
    });
}

//el parametro mostrarBotonClose se agrego porque algunos casos se desea mostrarlo y en otros no, porque al inicio no se mostraba
function crearDialog(dialog) {
    $(dialog.div).dialog({
        closeOnEscape: (dialog.escape !== undefined && dialog.escape !== null) ? dialog.escape : false,
        autoOpen: false,
        height: dialog.alto,
        width: dialog.ancho,
        resizable: false,
        modal: true,
        title: dialog.titulo,
        open: function () {
            if (dialog.mostrarBotonClose !== undefined && dialog.mostrarBotonClose !== null && dialog.mostrarBotonClose == true)
                $(".ui-dialog-titlebar-close").show();
            else
                $(".ui-dialog-titlebar-close").hide();
            if (dialog.funcionOpen !== null & dialog.funcionOpen !== '') {
                dialog.funcionOpen();
            } else {
                $(dialog.div).html(dialog.contenido);
            }
        },
        close: function () {
            if (dialog.funcionClose !== null && dialog.funcionClose !== undefined && dialog.funcionClose !== '') {
                dialog.funcionClose();
            }
        },
        buttons: dialog.botones
    });
}

function sortById(obj1, obj2) {
    return obj1.id - obj2.id;
}

function sortByArticulo(obj1, obj2) {
    return obj1.articulo - obj2.articulo;
}

function sortByDesc(obj1, obj2) {
    return obj1.descripcion > obj2.descripcion;
}

function estilosInicioBusquedaAC(idDestino, descDestino) {
    $(idDestino).autocomplete("destroy");
    $(idDestino).val("");
    $(descDestino).val("");
    adco(idDestino, true);
    $(descDestino).removeClass("lbFracaso");
    $(idDestino).focus();
    $(idDestino).addClass("autocompleteBuscando");
    adco(idDestino, false);
    $(idDestino).unbind();
}

function estilosFinBusquedaAC(idDestino, descDestino) {
    $(idDestino).removeClass("autocompleteBuscando");
    adco(idDestino, true);
}

function getDataOT(idTablaTipo, prev, autocomp, complete) {
    var exito = false;
    ajaxGeneral("obtenerListaOT.htm", {
        idTablaTipo: idTablaTipo
    }, function () {
        prev();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, dat) {
            dat = dat.replace(/\x60/g, '\xb4');
            var data = JSON.parse(dat);
            autocomp(data);
            //console.log("data : " + data.toSource());
            exito = true;
        }, function (error) {
            console.log(error);
        }, function (error) {
            console.log(error);
        }, true, true, true);
    }, function (a, b, errorThrow) {
        console.log(errorThrow);
    }, function () {
        complete(exito);
    }, false, true);
}

//para vias , zonas, materiales de la conexion y cualquier lista que devuelva una columna tipo o abreviatura
function cargaDataAutoCompConTipo(data, idDestino, descDestino, descTipo, idSiguiente, minLen, idTablaTipo, funcionReg, funcionExe, idTipoDestino) {
    saltoSiguiente(idDestino, idSiguiente);
    var minLength = (minLen === null) ? 0 : minLen;
    var dat = [];
    for (var i in data) {
        var ob = {};
        var id = $.trim(data[i].id);
        var descripcion = $.trim(data[i].descripcion);
        var idTipo = $.trim(data[i].idTipo);
        var tipo = $.trim(data[i].tipo);
        ob.value = id;
        ob.idTipo = idTipo;
        ob.label = id + " | " + tipo + " | " + decodificaHtml(descripcion);
        dat[i] = ob;
    }
    $(idDestino).autocomplete("destroy");
    $(descDestino).addClass('autocomp');
    $(idTipoDestino).addClass('autocomp');
    $(descTipo).addClass('autocomp');
    $(idDestino).addClass('autocomp');
    $(idDestino).autocomplete({
        source: dat,
        selectFirst: true,
        autoFocus: false,
        delay: 0,
        minLength: minLength,
        select: function (event, ui) {
            $(descDestino).val(ui.item.value);
            $(idDestino).val($.trim((ui.item.label).split(' | ')[0]));
            $(descTipo).val($.trim((ui.item.label).split(' | ')[1]));
            $(descDestino).val((ui.item.label).split(' | ')[2]);
            $(idTipoDestino).val(ui.item.idTipo);
            if ($.browser.mozilla) {
            } else {
                $(idSiguiente).focus();
            }
            if (funcionExe !== null && funcionExe !== undefined && funcionExe !== "")
                funcionExe($.trim((ui.item.label).split(' | ')[0]));
        },
        search: function (event, ui) {
            $(descTipo).val("");
            $(descDestino).val("");
        }
    });
    $(idDestino).autocomplete("flushCache");
    $(idDestino).focus(function () {
        this.select();
    });
    $(idDestino).blur(function () {
        if ($(descDestino).val().length == "0" || $(idDestino).val().length == "0") {
            $(descDestino).val("");
            $(idDestino).val("");
            $(descTipo).val("");
            $(idTipoDestino).val("");
        }
    });
    $(idDestino).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 13) {
            if ($(descDestino).val().length == "0" || $(idDestino).val().length == "0") {
                $(descDestino).val("");
                $(idDestino).val("");
            }
            $(idSiguiente).focus();
        } else if (tecla == 27) {
            $(descDestino).val("");
            $(idDestino).val("");
        } else
        if (tecla >= 48 && tecla <= 57) {
            if ($(idDestino).val().length + 1 >= minLength) {
                $(idDestino).autocomplete("search", $(idDestino).val() + String.fromCharCode(tecla));
            }
        } else {
            tecla = event.keyCode;
            if (tecla == 113) {
                var val = '';
                $(idDestino).autocomplete({
                    minLength: 0
                });
                $(idDestino).autocomplete("search", val);
                $(idDestino).autocomplete({
                    minLength: minLen
                });
            } else if (tecla == 115) {
                if ((idTablaTipo === undefined || idTablaTipo === null) && (funcionReg === undefined || funcionReg === null)) {
                    return;
                }
                if (idTablaTipo != null) {
                    getDataOT(idTablaTipo, function () {
                        estilosInicioBusquedaAC(idDestino, descDestino);
                    }, function (dat) {
                        cargaDataAutoCompConTipo(dat, idDestino, descDestino, descTipo, idSiguiente, minLen, idTablaTipo, funcionReg, idTipoDestino);
                    }, function (exito) {
                        estilosFinBusquedaAC(idDestino, descDestino);
                        if (exito !== true) {
                            cargaDataAutoComp(data, idDestino, descDestino, descTipo, idSiguiente, minLen, idTablaTipo, funcionReg);
                        }
                        $(idDestino).focus();
                    });
                } else if (funcionReg != null) {
                    estilosInicioBusquedaAC(idDestino, descDestino);
                    funcionReg();
                    estilosFinBusquedaAC(idDestino, descDestino);
                }
            }
        }
    });
}

function buscarAC(idComponente, valor) {
    var descripcion = "";
    if (valor !== "")
    {
        var data = $(idComponente).data("autocomplete").options.source;
        $.each(data, function (a, b) {
            if (valor == b.value) {
                descripcion = $.trim((b.label).split(' | ')[1]);
                return;
            }
        });
    }
    return descripcion;
}

function obtenerDataAC(idComponente) {
    var dataac = [];
    var data = $(idComponente).data("autocomplete").options.source;

    $.each(data, function (a, b) {
        var id = b.value;
        var desc = (b.label).split(' | ')[1];
        dataac.push({
            id: id,
            descripcion: desc
        });
    });

    return dataac;
}

/*
 *RECIBE UN IDCOMPONENTE QUE VA A SER EL ID DEL AUTOCOMPLETE, DESCCOMPONENTE QUE
 *VA A SER LA CAJA DE TEXTO DEPENDIENTE QUE RECIBE LO ESCOGIDO EN LA CAJA
 *Y UN VALOR A BUSCAR EN LA LISTA DEL AUTOCOMPLETE
 *SI AHY OCURRENCIAS EN LA LISTA SE ASIGNA AUTOMATICAMENTE AL AUTOCOMPLETE Y 
 *AL TEXT DEPENDIENTE SE ASIGNA LA DESCRIPCION CORRESPONDIENTE
 *flagDesc (true) SI LA BÚSQUEDA DEL VALOR ES LA DESCRIPCIÓN DEL OBJETO TIPO
 */
function asignarDescripcionAutocompletablePorId(idComponente, id) {
    var desc = null;
    var data = $(idComponente).data("autocomplete").options.source;
    $.each(data, function (a, b) {
        //$(idComponente).val(id);
        if (id.toString() == b.value) {
            desc = $.trim((b.label).split(' | ')[1]);
        }
    });
    return desc;
}

function asignarValorAC(idComponente, descComponente, valor, funcion, otroCampo, flagDesc) {
    if (valor !== null && valor !== undefined && valor !== "")
    {
        var exito = 0;
        var data = $(idComponente).data("autocomplete").options.source;
        $.each(data, function (a, b) {
            if (flagDesc) {
                var desc = $.trim((b.label).split(' | ')[1]);
                if (valor.toString() === desc.toString()) {
                    $(idComponente).val(b.value);
                    $(descComponente).val(desc);
                    if (funcion !== undefined && funcion !== null) {
                        if (otroCampo !== undefined && otroCampo !== null && otroCampo === true)
                            funcion($(idComponente).val(), $.trim(b.otroCampo));
                        else
                            funcion($(idComponente).val());
                    }
                    exito = 1;
                    return;
                }
            } else {
                $(idComponente).val(valor);
                if ($(idComponente).val() == b.value) {
                    $(descComponente).val($.trim((b.label).split(' | ')[1]));
                    if (funcion !== undefined && funcion !== null) {
                        if (otroCampo !== undefined && otroCampo !== null && otroCampo === true)
                            funcion($(idComponente).val(), $.trim(b.otroCampo));
                        else
                            funcion($(idComponente).val());
                    }
                    exito = 1;
                    return;
                }
            }
        });
        if (exito == 0) {
            $(idComponente).val("");
            $(descComponente).val("");
        }
    } else {
        $(idComponente).val("");
        $(descComponente).val("");
    }
}
//function asignarValorAC(idComponente, descComponente, valor,funcion){    
//    if(valor  !== "")
//    {
//        var exito =0;
//        var e = jQuery.Event("keypress", {
//            keyCode: 113
//        });
//        jQuery(idComponente).trigger(e);
//        var cont=0;
//        while(cont<10){
//            try{
//                var data = $(idComponente).data( "autocomplete" );
//                var opciones = data.options.source;
//                $(idComponente).focus().val(valor);
//                $.each(opciones, function(a,b){
//                    if($(idComponente).val()==b.value){
//                        $(descComponente).val($.trim((b.label).split(' | ')[1]));
//                        exito =1;
//                        return;
//                    } 
//                });
//                $("#ui-active-menuitem").click();
//                if(exito==0) {
//                    $(idComponente).val("");                    
//                }else{
//                    cont=10;
//                }
//            }catch(e){
//                losttime(1000);
//                cont++;
//            }  
//        }     
//    } 
//}
function losttime(time1) {
    var inicio = new Date().getTime();
    while ((new Date().getTime() - inicio) < time1) {
    }
}

function asignarValorACConTipo(idComponente, descComponente, descTipo, valor) {
    if (valor !== "")
    {
        var exito = 0;
        $(idComponente).val(valor);
        var data = $(idComponente).data("autocomplete").options.source;
        $.each(data, function (a, b) {
            if ($(idComponente).val() == b.value || $.trim((b.label).split(' | ')[1]) == $.trim($(idComponente).val())) {
                $(descComponente).val($.trim((b.label).split(' | ')[2]));
                $(descTipo).val($.trim((b.label).split(' | ')[1]));
                exito = 1;
                return;
            }
        });
        if (exito === 0) {
            $(idComponente).val("");
        }
    }
}

function autoSeleccionaProvinciaDistrito(data) {
    //nuevo parametro para funcion distrito: Object que contiene el nombre de los componentes para el autocomplete. Contiene los componentes
    //de ciclo, sector y manzanas. El cual se llamara data.componentes
    var componentes = (data.componentes == undefined || data.componentes == null) ? null : data.componentes;
    var funcionDistrito = (data.funcionDistrito == undefined || data.funcionDistrito == null) ? null : data.funcionDistrito(data.usuarioProvincia, componentes);
    var funcionAutoCompProvincia;
    /*
     * carga la data principal de las provincias
     */

    cargaDataAutoComp(data.listaProvincias, data.idCompProvincia, data.descCompProvincia, data.idCompDistrito,            
            funcionAutoCompProvincia = function (idProvincia) {
                if(!(data.funcionProvincia == undefined || data.funcionProvincia == null)) data.funcionProvincia(idProvincia);
                obtenerDistritos(idProvincia, data.usuarioDistrito, data.idCompDistrito, data.descCompDistrito, data.idCompSiguiente,
                        (data.funcionDistrito == undefined || data.funcionDistrito == null) ? null : data.funcionDistrito(idProvincia, componentes), data.booTodos,
                        null, data.funcionEnd !== null && data.funcionEnd !== undefined ? data.funcionEnd : null);
            }, 1, null, null);
    /*
     * Caso : Provincia - Distrito    
     */
    if (data.usuarioProvincia != 0 & data.usuarioDistrito != 0) {

        asignarValorAC(data.idCompProvincia, data.descCompProvincia, data.usuarioProvincia);
        obtenerDistritos(data.usuarioProvincia, data.usuarioDistrito, data.idCompDistrito, data.descCompDistrito, null,
                funcionDistrito, true, false);
        asignarValorAC(data.idCompDistrito, data.descCompDistrito, data.usuarioDistrito, funcionDistrito);
        $(data.idCompSiguiente).focus();
        if ((data.clickIguales != undefined || data.clickIguales != null) & data.clickIguales)
            $(data.idCompSiguiente).click();
        adco(data.idCompProvincia, false);
        adco(data.idCompDistrito, false);

    }
    /*
     * Caso : Provincia - todos los Distrito    
     */
    else if (data.usuarioProvincia != 0 & data.usuarioDistrito == 0) {
        asignarValorAC(data.idCompProvincia, data.descCompProvincia, data.usuarioProvincia, funcionAutoCompProvincia);

        if (data.compAutoFoco == undefined && !data.compAutoFoco) {
            $(data.idCompDistrito).focus();
        } else {
            $(data.compAutoFoco).bind("click");
            $(data.idCompDistrito).unbind("click");
        }
        adco(data.idCompProvincia, false);

    }
    /*
     * Caso : Empresa - toda la Empresa   
     */
    else {
        if (data.autoFoco == undefined)
            $(data.idCompProvincia).focus();
        else
            $(data.compAutoFoco).focus();
    }
}

function autoSeleccionaProvinciaDistritoTodos(data) {

    var funcionDistrito = (data.funcionDistrito == undefined || data.funcionDistrito == null) ? null : data.funcionDistrito(data.usuarioProvincia);
    var funcionAutoCompProvincia;
    /*
     * carga la data principal de las provincias
     */

    cargaDataAutoComp(data.listaProvincias, data.idCompProvincia, data.descCompProvincia, data.idCompDistrito,
            funcionAutoCompProvincia = function (idProvincia) {
                obtenerDistritosTodos(idProvincia, data.usuarioDistrito, data.idCompDistrito, data.descCompDistrito, data.idCompSiguiente,
                        (data.funcionDistrito == undefined || data.funcionDistrito == null) ? null : data.funcionDistrito(idProvincia), false);
            }, 1, null, null);
    /*
     * Caso : Provincia - Distrito    
     */
    if (data.usuarioProvincia != 0 & data.usuarioDistrito != 0) {

        asignarValorAC(data.idCompProvincia, data.descCompProvincia, data.usuarioProvincia);
        obtenerDistritosTodos(data.usuarioProvincia, data.usuarioDistrito, data.idCompDistrito, data.descCompDistrito, null,
                funcionDistrito, true, false);
        asignarValorAC(data.idCompDistrito, data.descCompDistrito, data.usuarioDistrito, funcionDistrito);
        $(data.idCompSiguiente).focus();
        if ((data.clickIguales != undefined || data.clickIguales != null) & data.clickIguales)
            $(data.idCompSiguiente).click();
        adco(data.idCompProvincia, false);
        adco(data.idCompDistrito, false);

    }
    /*
     * Caso : Provincia - todos los Distrito    
     */
    else if (data.usuarioProvincia != 0 & data.usuarioDistrito == 0) {
        asignarValorAC(data.idCompProvincia, data.descCompProvincia, data.usuarioProvincia, funcionAutoCompProvincia);

        if (data.compAutoFoco == undefined && !data.compAutoFoco) {
            $(data.idCompDistrito).focus();
        } else {
            $(data.compAutoFoco).bind("click");
            $(data.idCompDistrito).unbind("click");
        }
        adco(data.idCompProvincia, false);

    }
    /*
     * Caso : Empresa - toda la Empresa   
     */
    else {
        if (data.autoFoco == undefined)
            $(data.idCompProvincia).focus();
        else
            $(data.compAutoFoco).focus();
    }
}

/*
 *VERIFICA SI ES QUE HAY CAMBIOS EN UN AUTOCOMPLETE, 
 *RECIBE UN PARAMETRO CON EL ID DE LA CAJA DE TEXTO DEL AUTOCOMPLETE
 *Y UN ARRAY DE LAS CAJAS DE TEXTO QUE DEPENDE DE ESTA
 *SI SE DETECTA CAMBIOS EN EL TEXTO LIMPIARA LAS CAJAS DEPENDIENTES
 *
 *ACTUALIZACION: LIMPIA TAMBIEN PARA CUANDO SE PRESIONE LA TECLA SUP(46 para keydown)
 */
function verificarCambiosAC(idIndependiente, dependientes, funcion) {
    $(idIndependiente).keydown(function (event) {
        for (var i in dependientes) {
            if (event.which == 8 || event.which >= 48 || event.which == 46) {
                $(dependientes[i]).val("");
            }
        }
        if (funcion !== undefined && funcion !== null) {
            funcion(dependientes);
        }
    });

}
/*
 *CIERRA LA PESTANIA SELECCIONADA
 */
function cerrarPestania() {
    var arr = $(".ui-tabs-selected").children();
    $(arr[1]).click();
    gotoHead();
}

function redondea(sVal, nDec) {
    var n = parseFloat(sVal);
    var s = "0.00";
    if (!isNaN(n)) {
        n = Math.round(n * Math.pow(10, nDec)) / Math.pow(10, nDec);
        s = String(n);
        s += (s.indexOf(".") == -1 ? "." : "") + String(Math.pow(10, nDec)).substr(1);
        s = s.substr(0, s.indexOf(".") + nDec + 1);
    }
    return s;
}

function getMontosCalculados(importe, igv) {
    var montos = {};
    montos.importeR = Number(redondea(importe, 2));
    montos.igvR = Number(redondea(importe * igv, 2));
    montos.total = Number(redondeaMonto(redondea(montos.igvR + importe, 2)));
    montos.redondeo = Number(redondea(montos.igvR + importe - montos.total, 2));

    montos.importeR = montos.importeR.toFixed(2);
    montos.igvR = montos.igvR.toFixed(2);
    montos.total = montos.total.toFixed(2);
    montos.redondeo = montos.redondeo.toFixed(2);
    return montos;
}

function calcularCuotaFijaConvenio_SISGECO(montoAPlazo, numCuotas, tasa) {
    var cuotaFija;
    if (tasa > 0) {
        var v1 = 1 + tasa;
        var v2 = Math.pow(v1, numCuotas);
        cuotaFija = (montoAPlazo * tasa * v2) / (v2 - 1);
    } else {
        cuotaFija = montoAPlazo / numCuotas;
    }
    return cuotaFija;
}

function calcularNumCuotasConvenio_SISGECO(montoAPlazo, cuotaFija, tasa) {
    var numCuotas;
    if (tasa > 0) {
        var uno_tasa = 1 + tasa;
        var valor = cuotaFija / (montoAPlazo * tasa);
        var valor_neo = valor / (valor - 1);
        numCuotas = Math.log(valor_neo) / Math.log(uno_tasa); // Logaritmo natural
    } else {
        numCuotas = montoAPlazo / cuotaFija;
    }
    return Math.round(numCuotas);
}
/*
 *REDONDEA SEGUN LO ESTABLECIDO EN EL ARTICULO 50 
 *DE LA LEY ORGANICA DEL BANCO CENTRAL DE RESERVA 
 *DEL PERU 
 **/
function redondeaMontoCircularAnterior(monto) {
    var a = monto;
    var h = (((parseInt(a * 10, 10)) + ((((a * 10) - (parseInt(a * 10, 10))) * 10) < 5 ? 0.00 : 0.50)) / 10);
    return redondea(h, 2);
}
function esMontoTotalConRedondeoAnterior(monto) {
    var a = monto;
    var h = (((a * 10) - (parseInt(a * 10, 10))) * 10);
    if (h === 5) {
        return true;
    } else {
        return false;
    }
}
function redondeaMonto(monto) {
    var a = monto;
    //var h = (((parseInt(a * 10, 10)) + ((((a * 10) - (parseInt(a * 10, 10))) * 10) < 5 ? 0.00 : 0.50)) / 10);
    var h = (parseInt(a * 10, 10)) / 10;//CIRCULAR No. 0033-2018-BCRP del 31/10/2018.
    return redondea(h, 2);
}
function obtenerRedondeoCircularAnterior(monto) {//CIRCULAR No. 0033-2018-BCRP del 31/10/2018.
    var a = monto;
    var h = (Math.round(a * 100)) % 10;
    h = Math.abs(h) >= 5 ? (h - 5) : h;
    h = -(h / 100);
    return redondea(h, 2);
}
function obtenerRedondeo(monto) {//CIRCULAR No. 0033-2018-BCRP del 31/10/2018.
    var a = monto;
    var h = (Math.round(a * 100)) % 10;
    h = -(h / 100);
    return redondea(h, 2);
}
/*
 *DEVUELVE UN STRING CON LA FECHA FORMATEADA
 */

function getFecha() {
    var fecha = new Date();
    return fecha.getDate() + "/" + (fecha.getMonth() + 1) + "/" + fecha.getFullYear();
}

/*
 *RECIBE 5 PARAMETROS
 * PROVINCIA(*), DISTRITO(*)
 * ZONA(*), VIA(*), MANZANA, LOTE Y N&Uacute;MERO , (*) NECESARIOS
 * Y DEVUELVE UN OBJETO EN EL CUAL SI NO ES NULO EL obj.error 
 * MOSTRARA EL MENSAJE DE ERROR, SI DEVUELVE EL OBJ.DIR NO NULO
 * ENTONCES MOSTRARA LA DIRECCION 
 */
function evaluaDireccion(tzona, zona, tvia, via, mzn, lote, numero, departamento, piso) {
    var nulos = "";
    var objRpta = {};
    var msjNoResolv = "NO SE PUEDE RESOLVER EN DIRECCI&Oacute;N DEL PREDIO: MZN Y LOTE O SOLO N&Uacute;MERO ";
    objRpta.error = null;
    objRpta.dir = null;
    if (zona === null || tzona === null || $.trim(tzona).length === 0 || $.trim(zona).length === 0) {
        nulos = "ZONA";
    }
    if (via === null || tvia === null || $.trim(via).length === 0 || $.trim(tvia).length === 0) {
        if (nulos.length > 0) {
            nulos = nulos + " Y VIA";
        } else {
            nulos = "VIA";
        }
    }
    if (nulos.length > 0) {
        objRpta.error = "CAMPOS NULOS O VAC&Iacute;OS: " + nulos;
        return objRpta;
    }

    if (tzona === null || tvia === null || zona === null || via === null || mzn === null || lote === null || numero === null) {
        objRpta.error = "EXISTEN CAMPOS NULOS";
        return objRpta;
    }
    tzona = $.trim(tzona);
    tvia = $.trim(tvia);
    zona = $.trim(zona);
    via = $.trim(via);
    mzn = $.trim(mzn);
    lote = $.trim(lote);
    numero = $.trim(numero);
    var dep = "";
    var pis = "";
    if (departamento !== null && $.trim(departamento).length > 0) {
        dep = " Dep. " + departamento;
    }
    if (piso !== null && $.trim(piso).length > 0) {
        pis = " Pis. " + piso;
    }

    if (mzn.length === 0 && lote.length === 0 && numero.length === 0) {
        objRpta.error = "DATOS NECESARIOS PARA DIRECCI&Oacute;N: MANZANA Y LOTE O SOLO N&Uacute;MERO ";
        return objRpta;
    }

    if (numero.length > 0) {
        if ((mzn.length > 0 && lote.length > 0)) {
            objRpta.dir = tvia + " " + via + " N&deg; " + numero + " - " + tzona + " " + zona + " MZ. " + mzn + " LT. " + lote + pis + dep;
            objRpta.dir = decodificaHtml(objRpta.dir);
            objRpta.dir = objRpta.dir.toUpperCase();
            return objRpta;
        } else if (mzn.length === 0 && lote.length === 0) {
            objRpta.dir = tvia + " " + via + " N&deg; " + numero + " - " + tzona + " " + zona + pis + dep;
            objRpta.dir = decodificaHtml(objRpta.dir);
            objRpta.dir = objRpta.dir.toUpperCase();
            return objRpta;
        } else {
            objRpta.error = msjNoResolv;
            return objRpta;
        }
    } else {
        if (mzn.length > 0 && lote.length > 0) {
            objRpta.dir = tvia + " " + via + " - " + tzona + " " + zona + " MZ. " + mzn + " LT. " + lote + pis + dep;
            objRpta.dir = decodificaHtml(objRpta.dir);
            objRpta.dir = objRpta.dir.toUpperCase();
            return objRpta;
        } else {
            objRpta.error = msjNoResolv;
            return objRpta;
        }
    }
}

function evaluaDireccionFicha(tzona, zona, tvia, via, numMunicipal, mzn, lote, block, piso, numero) {
    var nulos = "";
    var objRpta = {};
    var msjNoResolv = "NO SE PUEDE RESOLVER EN DIRECCI&Oacute;N DEL PREDIO: MZN Y LOTE O SOLO N&Uacute;MERO ";
    objRpta.error = null;
    objRpta.dir = null;
    if (zona === null || tzona === null || $.trim(tzona).length === 0 || $.trim(zona).length === 0) {
        nulos = "ZONA";
    }
    if (via === null || tvia === null || $.trim(via).length === 0 || $.trim(tvia).length === 0) {
        if (nulos.length > 0) {
            nulos = nulos + " Y VIA";
        } else {
            nulos = "VIA";
        }
    }
    if (nulos.length > 0) {
        objRpta.error = "CAMPOS NULOS O VAC&Iacute;OS: " + nulos;
        return objRpta;
    }

    if (tzona === null || tvia === null || zona === null || via === null || mzn === null || lote === null || numMunicipal === null) {
        objRpta.error = "EXISTEN CAMPOS NULOS";
        return objRpta;
    }
    tzona = $.trim(tzona);
    tvia = $.trim(tvia);
    zona = $.trim(zona);
    via = $.trim(via);
    mzn = $.trim(mzn);
    lote = $.trim(lote);
    numMunicipal = $.trim(numMunicipal);
    var bl = "";
    var pis = "";
    var num = "";

    if (block !== null && $.trim(block).length > 0) {
        bl = " Block " + block;
    }
    if (piso !== null && $.trim(piso).length > 0) {
        pis = " Pis. " + piso;
    }
    if (numero !== null && $.trim(numero).length > 0) {
        num = " Num. " + numero;
    }
    if (mzn.length === 0 && lote.length === 0 && numMunicipal.length === 0) {
        objRpta.error = "DATOS NECESARIOS PARA DIRECCI&Oacute;N: MANZANA Y LOTE O SOLO N&Uacute;MERO ";
        return objRpta;
    }

    if (numMunicipal.length > 0) {
        if ((mzn.length > 0 && lote.length > 0)) {
            objRpta.dir = tvia + " " + via + " N&deg; " + numMunicipal + " - " + tzona + " " + zona + " MZ. " + mzn + " LT. " + lote + bl + pis + num;
            objRpta.dir = decodificaHtml(objRpta.dir);
            objRpta.dir = objRpta.dir.toUpperCase();
            return objRpta;
        } else if (mzn.length === 0 && lote.length === 0) {
            objRpta.dir = tvia + " " + via + " N&deg; " + numMunicipal + " - " + tzona + " " + zona + bl + pis + num;
            objRpta.dir = decodificaHtml(objRpta.dir);
            objRpta.dir = objRpta.dir.toUpperCase();
            return objRpta;
        } else {
            objRpta.error = msjNoResolv;
            return objRpta;
        }
    } else {
        if (mzn.length > 0 && lote.length > 0) {
            objRpta.dir = tvia + " " + via + " - " + tzona + " " + zona + " MZ. " + mzn + " LT. " + lote + bl + pis + num;
            objRpta.dir = decodificaHtml(objRpta.dir);
            objRpta.dir = objRpta.dir.toUpperCase();
            return objRpta;
        } else {
            objRpta.error = msjNoResolv;
            return objRpta;
        }
    }
}
/*
 *RECIBE UN ID PARA BUSCARLO EN UN ARREGLO DE OBJETOS DONDE ID 
 *ES UN CAMPO CLAVE DE UN REGISTRO, DEVUELVE EL OBJETO O NULL 
 *SI NO LO ENCUENTRA
 */
function getItemFromLisObjtWithID(lista, id) {
    for (var i in lista) {
        if ($.trim(lista[i].id) == $.trim(id)) {
            return lista[i];
        }
    }
    return null;
}

function depCompDir(dir, arrayComp) {
    for (var i in arrayComp) {
        $(arrayComp[i]).keypress(
                function (event) {
                    $(dir).val("");
                }
        );
    }
}

$.fn.setDataJQrid = function (data) {
    //    $(tabla).clearGridData();
    $(this).jqGrid('setGridParam', {
        data: data
    });
    $(this).trigger('reloadGrid');
}

$.fn.crearTabs = function (options) {
    $(this).tabs({
        show: function (event, ui) {
            if (options != undefined && options != null) {
                var selects = options.selects;
                if (selects != undefined && selects != null) {
                    for (var i in selects) {
                        if (selects[i].index == ui.index) {
                            $(selects[i].input).focus();
                            var fun = selects[i].event;
                            if (fun != undefined && fun != null) {
                                fun();
                            }
                            return;
                        }
                    }
                }
            }
            var div = "#" + ui.panel.id;
            var input = $(div + " input,textarea,select").not("[readonly]").not("[disabled]").filter(":visible:first");
            $(input).focus();
        }
    });
};

/*
 *RECIBE UN ID PARA BUSCARLO EN UN JQRID
 *DONDE LA CLAVE ES ID, DEVUELVE EL OBJETO 
 *O NULL SI NO LO ENCUENTRA
 */
function getItemFromJQGRID(idJQGRID, id) {
    var lista = [];
    lista = eval($(idJQGRID).getGridParam('data'));
    return getItemFromLisObjtWithID(lista, id);
}



jQuery.addFuncBuscar = function (tabla) {
    $(tabla).setGridParam({
        ignoreCase: true
    });
    $(tabla).jqGrid('filterToolbar', {
        stringResult: true,
        searchOnEnter: false,
        defaultSearch: 'cn'
    });
};
jQuery.addBtnImprimir = function (tabla, labelBoton, divEncabezado) {
    var pager = $(tabla).getGridParam('pager');
    jQuery(tabla)
            .navGrid(pager, {
                edit: false,
                add: false,
                del: false,
                search: false,
                refresh: false
            })
            .navButtonAdd(pager, {
                caption: (labelBoton === null || labelBoton === undefined) ? "Imprimir" : labelBoton, 
                buttonicon: "ui-icon-print",
                onClickButton: function () {
                    $.imprimirJQGrid(tabla, divEncabezado);
                },
                position: "last"
            });
};
jQuery.addLabelImprimir = function (tabla, labelBoton, divEncabezado) {
    var pager = $(tabla).getGridParam('pager');
    jQuery(tabla)
            .navGrid(pager, {
                edit: false,
                add: false,
                del: false,
                search: false,
                refresh: false
            })
            .navButtonAdd(pager, {
                caption: (labelBoton === null || labelBoton === undefined) ? "Imprimir: " : "",
                buttonicon: "ui-icon-blank",
                position: "last"
            });
};
jQuery.addBtnExportar = function (tabla, pie, labelBoton, funcion) {    
    $(tabla).navButtonAdd(pie, {
        caption: labelBoton,
        buttonicon: (labelBoton == 'PDF') ? "ui-icon-document" : ((labelBoton == 'XLS')? "ui-icon-calculator": "ui-icon-document"),
        onClickButton: function () {
            if($(tabla).getGridParam("reccount")>0) funcion(labelBoton);
        },
        position: "last"
    });
};
jQuery.addBtnExportarExcelBasico = function (tabla, pie, labelBoton, nombreArchivoExcel) {    
    $(tabla).navButtonAdd(pie, {
        caption: labelBoton,
        buttonicon: (labelBoton == 'PDF') ? "ui-icon-document" : ((labelBoton == 'XLS')? "ui-icon-calculator": "ui-icon-document"),
        onClickButton: function () {
            if($(tabla).getGridParam("reccount")>0) exportarExcelBasico(tabla.replace("#",""), nombreArchivoExcel);
        },
        position: "last"
    });
};
function exportarExcelBasico(tabla, nombreArchivoExcel){
    var wb = XLSX.utils.table_to_book(document.getElementById(tabla));
    XLSX.writeFile(wb, nombreArchivoExcel + ".xlsx");
}
jQuery.addBtnAtras = function (tabla, b, funcionAtras) {
    var pager = $(tabla).getGridParam('pager');
    jQuery(tabla)
            .navGrid(pager, {
                edit: false,
                add: false,
                del: false,
                search: false,
                refresh: false
            })
            .navButtonAdd(pager, {
                caption: (b === null || b === undefined) ? "Atr\xE1s" : "",
                buttonicon: "ui-icon-arrowreturnthick-1-w",
                onClickButton: function () {
                    if (funcionAtras !== null && funcionAtras !== undefined)
                        funcionAtras();
                },
                position: "last",
                left: "40px"
            });
};
//jQuery.add
/*
 *RECIBE UN ID PARA BUSCARLO EN UN JQRID
 *DONDE LA CLAVE ES numRecibo, DEVUELVE EL OBJETO 
 *O NULL SI NO LO ENCUENTRA. USADO UNICAMENTE EN rec_pagarReciboFacturacionCheque
 
 function getItemFromJQGRID_NUMREC(idJQGRID, id){
 var lista = [];
 lista= eval($(idJQGRID).getGridParam('data'));
 for(var i in lista){
 if($.trim(lista[i].numRecibo) == $.trim(id)){
 return lista[i];
 }   
 }
 return null;    
 }
 */
/*
 *ASIGNA LO MAXIMO DE CARACTERES
 *PERMITIDOS EN UNA CAJA DE TEXTO
 *EL CUAL SE PASA COMO PARAMETROS EL INDP EL CUAL NOS DIRA 
 *QUE DOCUMENTO SE HA ELEGIDO Y ACORDE A ESO SE ASIGNARA UN
 *TAMANIO AL TEXT DEPTEXFIELD*/

function setMaxLengthToTextNumDoc(IndepTextField, DepTextField) {
    var tam = tamanioTipoDocCliente($(IndepTextField).val());
    $(DepTextField).attr("maxlength", tam);
}


function getCategoriasFromListTO(listaTO_ObjetoTipo) {
    var tmpCat = [];
    $.each(listaTO_ObjetoTipo, function (i, ot1) {
        var str = ot1.tipo;
        tmpCat.push(str);
    });
    return tmpCat.join(", ");

}
function getDescripcionCategoriasFromListTO(listaTO_ObjetoTipo) {
    var tmpCat = [];
    $.each(listaTO_ObjetoTipo, function (i, ot1) {
        var str = ot1.descripcion;
        tmpCat.push(str);
    });
    return tmpCat.join(", ");
}
function getCategoriasWithCantUnidUsoFromListTO(listaTO_ObjetoTipo, cantUnidadUso) {
    var tmpCat = [];
    $.each(listaTO_ObjetoTipo, function (i, ot1) {
        var str = ot1.tipo + '/' + cantUnidadUso;
        tmpCat.push(str);
    });
    return tmpCat.join(", ");
}

function ajaxGeneral(url, dataPost, funcionAntes, funcionSuccess, funcionError, funcionComplete, async, noghexception) {
    var mensaje = "";
    $.ajax({
        type: 'POST',
        url: "seguridadComercial/" + url,
        async: (async !== undefined && async !== null && async !== '') ? async : true,
        data: dataPost,
        beforeSend: function () {
            funcionAntes();
        },
        success: function (datare) {
            funcionSuccess(datare);
        },
        error: function (jqXHR, textStatus, errorThrown) {
            if (jqXHR.status == 404) errorThrown = "RECURSO " + errorThrown;            
            if (jqXHR.status == 500) errorThrown = "RECURSO " + errorThrown;            
            var mensaje = "<span class='lbExcpErr'>" + errorThrown + "</span>";
            funcionError(jqXHR, textStatus, mensaje);
            if (noghexception !== undefined && noghexception === true)return;            
            gotoHead();
        },
        complete: function () {
            funcionComplete();
        }
    });
}

function ajaxGeneralMejorado(arrMje, clsBtn, tablaParaLlenar, url, dataPost, funcionAntes, funcionSuccess, funcionError, funcionComplete, async, noghexception) {
    console.log("FORM DATA: " + (dataPost instanceof FormData));
    
    var ajaxOptions  = {
    type: 'POST',
    url: url.indexOf("servicioWeb/") !== -1 ? url : "seguridadComercial/" + url, // PARA USAR EL SERVICIO DE IMPRIMIR TICKETS
    async: (async !== undefined && async !== null && async !== '') ? async : true,
    data: dataPost,        
    beforeSend: function () {
        if(funcionAntes!=null) funcionAntes();
        setMensaje("#"+arrMje[0], arrMje[1], 1);           
        if(clsBtn != null) $(clsBtn).button('option','disabled', true);
    },
    success: function (datare) {
        if(funcionSuccess!=null) funcionSuccess(datare, "#"+arrMje[0]);        
        if(tablaParaLlenar != null && JSON.parse(datare).id == 1) {             
            var data = JSON.parse(JSON.parse(datare).data);            
            console.log(data);            
            //if(tablaParaLlenar[1] == 1 || tablaParaLlenar[1] == 2) var data = JSON.parse(JSON.parse(datare).data);
            //data = JSON.parse(data.data);
            if(tablaParaLlenar[1] == 0) $("#"+tablaParaLlenar[0]).clearGridData(); // [1] 0: limpiar para agregar todo, 1: agregar nueva fila, 2: actualizar fila 3: eliminar una fiLa
            if(tablaParaLlenar[1] == 0) $("#"+tablaParaLlenar[0]).jqGrid('setGridParam', { data: data });            
            if(tablaParaLlenar[1] == 1) $("#"+tablaParaLlenar[0]).addRowData($("#"+tablaParaLlenar[0]).getGridParam('records') + 1, data,'last');
            if(tablaParaLlenar[1] == 2) {                    
                $("#"+tablaParaLlenar[0]).delRowData(tablaParaLlenar[2]); // PARA ELIMINAR DATOS DE TABLA DE UNA SOLA FILA
                $("#"+tablaParaLlenar[0]).addRowData($("#"+tablaParaLlenar[0]).getGridParam('records') + 1, data,'last');
            }              
            if(tablaParaLlenar[1] == 3) $("#"+tablaParaLlenar[0]).delRowData(data);              
            $("#"+tablaParaLlenar[0]).trigger('reloadGrid');
        }
    },
    error: function (jqXHR, textStatus, errorThrown) {
        if (jqXHR.status == 404) errorThrown = "RECURSO " + errorThrown;            
        if (jqXHR.status == 500) errorThrown = "RECURSO " + errorThrown;            
        var mensaje = "<span class='lbExcpErr'>" + errorThrown + "</span>";
        setMensaje("#"+arrMje[0], mensaje, 0);
        if (funcionError!=null) funcionError(jqXHR, textStatus, mensaje);
        if (noghexception !== undefined && noghexception === true)return;                        
        gotoHead();
    },
    complete: function () {
        if(funcionComplete!=null) funcionComplete();
        if(clsBtn != null) $(clsBtn).button('option','disabled', false);
    }
    };
    if(dataPost instanceof FormData){
        ajaxOptions.processData = false;
        ajaxOptions.contentType = false;
    }
    $.ajax(ajaxOptions);
    
//    $.ajax({
//        type: 'POST',
//        url: "seguridadComercial/" + url,
//        async: (async !== undefined && async !== null && async !== '') ? async : true,
//        data: dataPost,        
//        beforeSend: function () {
//            funcionAntes();
//            setMensaje(arrMje[0], arrMje[1], 1);           
//            if(tablaParaLlenar != null) $("#"+tablaParaLlenar).clearGridData();
//            if(clsBtn != null) $(clsBtn).button('option','disabled', true);
//        },
//        success: function (datare) {
//            funcionSuccess(datare, arrMje[0]);
//            if(tablaParaLlenar != null) {
//                console.log("XXX");
//                var datar = JSON.parse(datare);
//                var lista = JSON.parse(datar.data);
//                $("#"+tablaParaLlenar).jqGrid('setGridParam', { data: lista });
//                $("#"+tablaParaLlenar).trigger('reloadGrid');
//            }
//        },
//        error: function (jqXHR, textStatus, errorThrown) {
//            if (jqXHR.status == 404) errorThrown = "RECURSO " + errorThrown;            
//            if (jqXHR.status == 500) errorThrown = "RECURSO " + errorThrown;            
//            var mensaje = "<span class='lbExcpErr'>" + errorThrown + "</span>";
//            setMensaje(arrMje[0], mensaje, 0);
//            if (funcionError!=null) funcionError(jqXHR, textStatus, mensaje);
//            if (noghexception !== undefined && noghexception === true)return;                        
//            gotoHead();
//        },
//        complete: function () {
//            if(funcionComplete!=null) funcionComplete();
//            if(clsBtn != null) $(clsBtn).button('option','disabled', false);
//        }
//    });
}

function ejecutarSuccessDefaultMejorado(lblMje, datar, funcionExito, funcionFracaso, funcionErrorException, noghexito, noghfracaso, noghexception, sube) {
    var mensaje = "";
    try {
        if (datar.indexOf("LA SESI&Oacute;N HA TERMINADO") === -1) {
            var datare = JSON.parse(datar);
            switch (datare.id) {
                case 1:
                    mensaje = "<span class='lbinfo2'>" + datare.mensaje + "</span>";
                    if(funcionExito!=null) funcionExito(mensaje, datare.data);
                    setMensaje(lblMje, mensaje, 0);
                    if (noghexito !== undefined && noghexito === true) {
                        break;
                    }
                    break;
                case 2:
                    mensaje = "<span class='lbFracaso'>" + datare.mensaje + "</span>";
                    if(funcionFracaso!=null) funcionFracaso(mensaje, datare.data);
                    setMensaje(lblMje, mensaje, 0);
                    if (noghfracaso !== undefined && noghfracaso === true) {
                        break;
                    }
                    break;
                case 3:
                    mensaje = "<span class='lbExcpErr'>" + datare.mensaje + "</span>";
                    if(funcionErrorException!=null) funcionErrorException(mensaje);
                    setMensaje(lblMje, mensaje, 0);
                    if (noghexception !== undefined && noghexception === true) {
                        break;
                    }
                    break;
            }
            if (sube !== undefined && sube !== null && sube === true)
                gotoHead();
        } else {
            mensajeSesionExpirada();
            //window.location.href="redirectSession.htm";
        }
    } catch (ex) {
        console.log("error: " + ex);
        mensaje = msjErrorJSONData;
        if(funcionErrorException!=null) funcionErrorException(mensaje);
        setMensaje(lblMje, mensaje, 0);
    }
}

function ejecutarSuccessDefault(datar, funcionExito, funcionFracaso, funcionErrorException, noghexito, noghfracaso, noghexception, sube) {
    var mensaje = "";
    try {
        if (datar.indexOf("LA SESI&Oacute;N HA TERMINADO") === -1) {
            var datare = JSON.parse(datar);
            switch (datare.id) {
                case 1:
                    mensaje = "<span class='lbinfo2'>" + datare.mensaje + "</span>";
                    funcionExito(mensaje, datare.data);
                    if (noghexito !== undefined && noghexito === true) {
                        break;
                    }
                    break;
                case 2:
                    mensaje = "<span class='lbFracaso'>" + datare.mensaje + "</span>";
                    funcionFracaso(mensaje, datare.data);
                    if (noghfracaso !== undefined && noghfracaso === true) {
                        break;
                    }
                    break;
                case 3:
                    mensaje = "<span class='lbExcpErr'>" + datare.mensaje + "</span>";
                    funcionErrorException(mensaje);
                    if (noghexception !== undefined && noghexception === true) {
                        break;
                    }
                    break;
            }
            if (sube !== undefined && sube !== null && sube === true)
                gotoHead();
        } else {
            mensajeSesionExpirada();
            //window.location.href="redirectSession.htm";
        }
    } catch (ex) {
        console.log("error: " + ex);
        mensaje = msjErrorJSONData;
        funcionErrorException(mensaje);
    }
}
function mensajeSesionExpirada() {
    $("#dialog-redirect-sesion-terminada").dialog("destroy");
    $("#dialog-redirect-sesion-terminada").dialog({
        autoOpen: true,
        height: 160,
        width: 280,
        modal: true,
        resizable: false,
        open: function (event, ui) {
            $($(this)).parent().children().children('.ui-dialog-titlebar-close').hide();
        },
        buttons: {
            Aceptar: function () {
                $(this).dialog("close");
                location = "redirectSession.htm";
                return false;
            }
        }
    });
    $("#dialog-redirect-sesion-terminada").dialog("open");
}
function peticionAjaxSesionInvalida(datar) {
    if (datar.indexOf("LA SESI&Oacute;N HA TERMINADO") > -1) {
        mensajeSesionExpirada();
        //window.location.href="redirectSession.htm";
    }
}

function adButtonDialog(options) {
    console.log(options);
    var buttons = $(options.dialog).dialog("option", "buttons");
    $.each(buttons, function (buttonIndex, button) {
        if (button.text === options.buttonText) {
            console.log(button);
            button.disabled = !options.habilitado;
        }
    });
    $(options.dialog).dialog("option", "buttons", buttons);
}

function crearDialogMensajeConfirmacion(divDialog, funcionOpen, funcionAceptar, funcionCancelar, mensaje, width, height, aceptar, cancelar, cerrarDespuesOK, miTitulo) {
    var w = (width !== null && width !== '') ? width : 320;
    var h = (height !== null && height !== '') ? height : 140;
    var titulo = (miTitulo !== undefined && miTitulo !== null && miTitulo !== '') ? miTitulo : "MENSAJE DE CONFIRMACI&Oacute;N";
    var Aceptar = (aceptar !== undefined && aceptar !== null && aceptar !== '') ? aceptar : "Aceptar";
    var Cancelar = (cancelar !== undefined && cancelar !== null && cancelar !== '') ? cancelar : "Cancelar";
    $(divDialog).dialog({
        closeOnEscape: false,
        autoOpen: false,
        height: h,
        width: w,
        resizable: false,
        modal: true,
//        show: {
//            effect: "scale",
//            duration: 300
//        },
        title: titulo,
        open: function () {
            $(".ui-dialog-titlebar-close").hide();
            if (funcionOpen !== null & funcionOpen !== '') {
                funcionOpen();
                /*arreglar PK, verificar funciones que afecten*/
                //$(divDialog).html("<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>"+mensaje+"</span></strong></p>");
            } else {
                $(divDialog).html("<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + mensaje + "</span></strong></p>");
            }
        },
        buttons: [
            {
                id: "btn" + divDialog.split("-")[1] + "_aceptar",
                text: Aceptar,
                click: function () {
                    if (funcionAceptar !== null & funcionAceptar !== '') {
                        funcionAceptar();
                    }
                    if (cerrarDespuesOK == undefined || cerrarDespuesOK == null || cerrarDespuesOK === true) {
//                        $(divDialog).dialog("option", "hide", '');
                        $(this).dialog('close');
                    }
                }
            },
            {
                id: "btn" + divDialog.split("-")[1] + "_cancelar",
                text: Cancelar,
                click: function () {
                    if (funcionCancelar !== null & funcionCancelar !== '') {
                        funcionCancelar();
                    }
                    if (cerrarDespuesOK == undefined || cerrarDespuesOK == null || cerrarDespuesOK === true) {
//                        $(divDialog).dialog("option", "hide", {effect: "drop", duration: 500});
                        $(this).dialog('close');
                    }
                }
            }
        ]
    });
}

function crearDialogMensajeConfirmacionTresOpciones(divDialog, funcionOpen, funcionSi, funcionNo, mensaje, width, height, si, no, cerrarDespuesOK, miTitulo, cancelar, funcionCancelar) {
    var w = (width !== null && width !== '') ? width : 400;
    var h = (height !== null && height !== '') ? height : 140;
    var titulo = (miTitulo !== undefined && miTitulo !== null && miTitulo !== '') ? miTitulo : "MENSAJE DE CONFIRMACI&Oacute;N";
    var Si = (si !== undefined && si !== null && si !== '') ? si : "Si";
    var No = (no !== undefined && no !== null && no !== '') ? no : "No";
    var Cancelar = (cancelar !== undefined && cancelar !== null && cancelar !== '') ? cancelar : "Cancelar";
    $(divDialog).dialog({
        closeOnEscape: false,
        autoOpen: false,
        height: h,
        width: w,
        resizable: false,
        modal: true,
//        show: {
//            effect: "scale",
//            duration: 300
//        },
        title: titulo,
        open: function () {
            $(".ui-dialog-titlebar-close").hide();
            if (funcionOpen !== null & funcionOpen !== '') {
                funcionOpen();
                //$(divDialog).html("<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>"+mensaje+"</span></strong></p>");
            } else {
                $(divDialog).html("<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + mensaje + "</span></strong></p>");
            }
        },
        buttons: [
            {
                text: Si,
                click: function () {
                    if (funcionSi !== null & funcionSi !== '') {
                        funcionSi();
                    }
                    if (cerrarDespuesOK == undefined || cerrarDespuesOK == null || cerrarDespuesOK === true) {
//                        $(divDialog).dialog("option", "hide", '');
                        $(this).dialog('close');
                    }
                }
            },
            {
                text: No,
                click: function () {
                    if (funcionNo !== null & funcionNo !== '') {
                        funcionNo();
                    }
                    if (cerrarDespuesOK == undefined || cerrarDespuesOK == null || cerrarDespuesOK === true) {
//                        $(divDialog).dialog("option", "hide", '');
                        $(this).dialog('close');
                    }
                }
            },
            {
                text: Cancelar,
                click: function () {
                    if (funcionCancelar !== null & funcionCancelar !== '') {
                        funcionCancelar();
                    }
                    if (cerrarDespuesOK == undefined || cerrarDespuesOK == null || cerrarDespuesOK === true) {
//                        $(divDialog).dialog("option", "hide", {effect: "drop", duration: 500});
                        $(this).dialog('close');
                    }
                }
            }
        ]
    });
}
function crearDialogInformacion(divDialog, funcionOpen, width, height, cancelar, miTitulo) {
    var w = (width !== null && width !== '') ? width : 320;
    var h = (height !== null && height !== '') ? height : 140;
    var titulo = (miTitulo !== undefined && miTitulo !== null && miTitulo !== '') ? miTitulo : "MENSAJE DE INFORMACI&Oacute;N";
    var Cancelar = (cancelar !== undefined && cancelar !== null && cancelar !== '') ? cancelar : "Cancelar";
    $(divDialog).dialog({
        closeOnEscape: false,
        autoOpen: false,
        height: h,
        width: w,
        resizable: false,
        modal: true,
        title: titulo,
        open: function () {
            $(".ui-dialog-titlebar-close").hide();
            if (funcionOpen !== null & funcionOpen !== '') {
                funcionOpen();
            }
        },
        buttons: [
            {
                text: Cancelar,
                click: function () {
                    $(this).dialog('close');
                }
            }
        ]
    });
}
function bloqueaContenedorProgressBar(contenedor, divProgressBar) {
    var idProgressBar = divProgressBar.replace("#", "");
    $(divProgressBar).css({"width": "420px", "margin": "auto"});
    $(divProgressBar).html("<center><p style='color:#0489B1;font-size:12px;font-weight: bold;' id='" + idProgressBar + "_mensaje'>Cargando...</p></center><center><div id='" + idProgressBar + "_progressbar'></div></center>");
    $(divProgressBar + "_progressbar").progressbar({value: false});
    $(contenedor).block({message: $(divProgressBar),
        fadeIn: 0,
        fadeOut: 600,
        css: {
            padding: 10,
            margin: 0,
            width: '60%',
            top: '20%',
            left: '20%',
            textAlign: 'center',
            color: '#000',
            border: '1px solid #FFF',
            backgroundColor: '#FFF',
            'border-radius': '8px',
            cursor: 'wait'
        }
    });
}
function desbloqueaContenedorProgressBar(contenedor) {
    setTimeout(function () {
        $(contenedor).unblock();
    }, 1000);
}
function setValorMensajeProgressBar(divProgressBar, valor, mensaje) {
    $(divProgressBar + "_progressbar").progressbar("value", valor);
    if (mensaje != null && mensaje != undefined) {
        $(divProgressBar + "_mensaje").html("TOTAL COMPLETADO " + valor.toFixed() + " % [ " + mensaje + " ]");
    } else {
        $(divProgressBar + "_mensaje").html("COMPLETADO " + valor.toFixed() + " % ");
    }
}
function isNumeric(input)
{
    return (input - 0) == input && input.length > 0;
}

function isNotVacio(valor) {
    if (($.trim(valor)).length > 0) {
        return true;
    } else {
        return false;
    }

}

function validaRUC(ruc) {
    var rpta = false;
    /*metodosJava.validarRUC(ruc, {
        callback: function (data) {
            rpta = data;
        },
        async: false
    });*/
	function validarRUC(data) {
		rpta = data;
	}
  
	
    return 	fetch(`/SistemaComercialEPS/api/metodos/validarruc/${ruc}`)
	    .then(response => {
	      if (!response.ok) {
	        throw new Error(`HTTP error! status: ${response.status}`);
	      }
	      return response.json();
	    })
	    .then(data => {
	      console.log('Resultado:', data);
		  validarRUC(data);
		  return data;  // Aquí regresas el resultado de la API
	    })
	    .catch(error => {
	      console.error('Error al hacer fetch:', error);
	    });
}

function obtenerfechaAPartirDeNumeroDeDias(numDias) {
    var rpta = "";
    /*metodosJava.obtenerfechaAPartirDeNumeroDeDias(numDias, {
        callback: function (data) {
            rpta = data;
        },
        async: false
    });*/
	function obtenerfechaAPartirDeNumeroDeDias(data) {
        rpta = data;
    }
	return fetch(`/api/metodos/obtenerfecha/${numDias}`)
	    .then(response => {
	        if (!response.ok) {
	            throw new Error(`HTTP error! status: ${response.status}`);
	        }
	        return response.json();
	    })
	    .then(data => {
			obtenerfechaAPartirDeNumeroDeDias(data);
	        return data;  // Aquí regresas el resultado de la API
	    })
	    .catch(error => {
	        console.error('Error al obtener la fecha:', error);
	        throw error;  // Opcionalmente puedes manejar el error aquí
	    });
}

function isMontoValidoPagoChequeTransferencia(montoPago) {

}

/*
 *ID ACTUAL ES EL NÚMERO DE DOCUMENTO, ID SIGUIENTE ES EL SIGUIENTE CAMPO DONDE VA A QUEDAR EL FOCO
 *idTipo es el CAMPO QUE ME DICE QUE TIPO DE DOCUMENTO HA ELEGIDO SEA DNI, RUC, CARNET EXTRANJERIA U OTRO
 *funcionError recibe un mensaje que puede manejarse idMensajeError devuelve la funcion
 *funcionExito funcion que devuelve el tipo de documento y el numero de documento para que la funcion se dispare y poder manejarla
 **/
function saltoSiguienteNumDoc(idActual, idSiguiente, idTipo, funcionError, funcionExito, filtro) {
    $(idActual).keypress(
            function (event) {
                var key = event.which || event.keyCode;
                if (key == 13 || key == 9) {
                    var longitud = parseInt($(idActual).attr("maxlength"), 10);
                    if (longitud != $(idActual).val().length) {
                        $(idActual).focus();
                        funcionError("DOCUMENTO INV&Aacute;LIDO, DEBE TENER " + longitud + " N&Uacute;MEROS");
                        return false;
                    }
                    if (filtro !== null) {
                        filtroCarNum(filtro, idActual);
                    }
                    var tipoDoc = $.trim($(idTipo).val());
                    var idCliente = $.trim($(idActual).val());
                    if (tipoDoc == "2") {
                        var RUCValido = validaRUC($.trim($(idActual).val()));
                        if (!RUCValido) {
                            $(idActual).focus();
                            funcionError("RUC INV&Aacute;LIDO");
                            return false;
                        }
                    } else {
                        $(idSiguiente).focus();
                    }
                    funcionExito(tipoDoc, idCliente);
                    return false;
                }
                return true;
            }
    );
    if (filtro !== null) {
        switch (filtro) {
            case 'car':
                $(idActual).blur(function () {
                    setNoComillasJQ(idActual);
                });
                break;
            case 'num':
                $(idActual).blur(function () {
                    setSoloNumerosJQ(idActual);
                });
                break;
        }
    }

}

function cargaDatosCliente(listaTipoDoc, tipoDoc, descTipoDoc, doc, btn, mensajeDiv, claseDocCli, claseDatCli, fCarga, exitoCliente, noExitoCliente, rowPerNat, rowPerJur, fCambio, claseDatCliModi) {
    saltoSiguiente(doc, btn, 'doc');
    $(rowPerJur).hide();
    cargaDataAutoComp(listaTipoDoc, tipoDoc, descTipoDoc, doc,
            function (id) {
                setMaxLengthToTextNumDoc(tipoDoc, doc);
                verificarTipoDocCliente(id, doc, rowPerNat, rowPerJur);
                jQuery.isFunction(fCambio) && fCambio(id);
            }, 1, null);//quitado tabla tipo 3007 para que no acualice

    $(claseDatCli).attr("disabled", true);
    $(claseDatCliModi).attr("disabled", true);
    fCarga();
    $(btn).click(function () {
        if ($.trim($(btn).attr("value")) == "NUEVO") {
            $(claseDatCli).attr("disabled", true);
            $(claseDatCliModi).attr("disabled", true);
            $(claseDocCli).attr("disabled", false);
            $(doc).attr("readonly", false);
            $(claseDatCli).val("");
            $(claseDatCliModi).val("");
            $(btn).attr("value", "BUSCAR");
            $(btn).button({label: "BUSCAR"});
            estilizaBoton(btn, BTN.BUSCAR);
            $(doc).focus();
            fCarga();
            return;
        }

        if ($(tipoDoc).val().length === 0) {
            $(mensajeDiv).html("<span class='lbFracaso'>INGRESE EL TIPO DE DOCUMENTO</span>");
            $(tipoDoc).focus();
            return;
        }

        if ($(tipoDoc).val().length === 0) {
            $(mensajeDiv).html("<span class='lbFracaso'>INGRESE EL N&Uacute;MERO DE DOCUMENTO</span>");
            $(tipoDoc).focus();
            return;
        }

        var longitud = $(doc).attr("maxlength");
        if ($(doc).val().length != longitud) {
            console.log($(doc).val().length + " - " + longitud);
            $(mensajeDiv).html("<span class='lbFracaso'>DOCUMENTO INV&Aacute;LIDO, DEBE TENER " + longitud + " N&Uacute;MEROS</span>");
            $(doc).focus();
            return;
        }

        if ($(tipoDoc).val() == TIPO_DOCUMENTO.RUC || $(tipoDoc).val() == 6) {
            var RUCValido = validaRUC($.trim($(doc).val()));
            if (!RUCValido) {
                $(mensajeDiv).html("<span class='lbFracaso'>RUC INV&Aacute;LIDO</span>");
                $(doc).focus();
                return;
            }
        }

        var exito = false;
        ajaxGeneral("buscarClientePK.htm", {
            idCliente: $(doc).val(),
            tipoDocumento: $(tipoDoc).val()
        },
                function () {
                    $(claseDatCli).attr("disabled", true);
                    $(claseDocCli).attr("disabled", true);
                    $(claseDatCliModi).attr("disabled", true);
                    $(claseDatCli).val("");
                    $(claseDatCliModi).val("");
                    $(btn).button("option", "disabled", true);
                    $(mensajeDiv).html("<span class='lbinfo'>BUSCANDO CLIENTE...</span>");
                },
                function (datar) {
                    ejecutarSuccessDefault(datar,
                            function (mensaje, data) {
                                exito = true;
                                var datare = JSON.parse(data);
                                $(mensajeDiv).html(mensaje);
                                if (datare.informadoInfocorp) {
                                    $("#dialogo-informadoInfocorp").dialog("open");
                                }
                                exitoCliente(datare, $(tipoDoc).val());
                            },
                            function (mensaje) {
                                $(mensajeDiv).html("<span class='lbinfo'>" + mensaje + "</span>");
                            },
                            function (mensaje) {
                                $(mensajeDiv).html(mensaje);
                            }, true
                            );
                },
                function (a, b, errorThrow) {
                    $(mensajeDiv).html(errorThrow);
                },
                function () {
                    $(btn).button("option", "disabled", false);
                    $(claseDocCli).attr("disabled", true);
                    $(claseDatCli).attr("disabled", exito);
                    $(claseDatCliModi).attr("disabled", false);
                    $(doc).attr("readonly", true);
                    $(btn).attr("value", "NUEVO");
                    $(btn).button({label: "NUEVO"});
                    estilizaBoton(btn, BTN.NUEVO);
                    if (!exito) {
                        noExitoCliente($(tipoDoc).val());
                    } else {
                        $("#btnSiguienteRSP_Cat").focus();
                    }
                }
        );
    });
}


function  agregaItemTodos(data) {
    return (data).concat({
        "id": "-1",
        "descripcion": "TODOS"
    });
}
function  agregaItemTodasIntervenciones(data) {
    return (data).concat({
        "id": "0",
        "descripcion": "TODAS LAS INTERVENCIONES"
    });
}
function  agregaItemTodasCategorias(data) {
    return (data).concat({
        "id": "-1",
        "descripcion": "TODAS LAS CATEGOR\xCDAS"
    });
}
verificarCambiosAC("#txtIdDistritoAGM_Cat", ["#txtDescDistritoAGM_Cat", "#txtIdGrupoAGM_Cat", "#txtDescGrupoAGM_Cat", "#txtNumInscripcionAGM_Cat"],
        function () {
            $("#txtNumInscripcionAGM_Cat").attr("readonly", true);
            $("#btnAgregarAGM_Cat").button("option", "disabled", true);
            $("#txtIdGrupoAGM_Cat").attr("readonly", true);
        });


function registrarFechasDependientes(fecha1, fecha2, fecha3, funcion, fecha, max) {
    var inputFechas = "#".concat(fecha1);
    if (fecha2 != undefined && fecha2 != null)
        inputFechas = inputFechas.concat(",#".concat(fecha2));
    if (fecha3 != undefined && fecha3 != null)
        inputFechas = inputFechas.concat(",#".concat(fecha3));
    var f = new Date;
    var dates;
    if (fecha != undefined && fecha != null) {
        f = fecha;
    }
    var cMax = {
        changeMonth: true,
        changeYear: true,
        numberOfMonths: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: f,
        onSelect: function (selectedDate) {
            if (this.id == fecha1) {
                var dateMin = $("#" + fecha1).datepicker("getDate");
                dates.not(this).datepicker("option", "minDate", dateMin);
            }
            if (funcion != undefined && funcion != null)
                funcion(selectedDate, this);
        }
    };
    var cMin = {
        changeMonth: true,
        changeYear: true,
        numberOfMonths: 1,
        dateFormat: 'dd/mm/yy',
        minDate: f,
        onSelect: function (selectedDate) {
            if (this.id == fecha1) {
                var dateMin = $("#" + fecha1).datepicker("getDate");
                dates.not(this).datepicker("option", "minDate", dateMin);
            }
            if (funcion != undefined && funcion != null)
                funcion(selectedDate, this);
        }
    };
    var dt;
    if (max != undefined && max != null && max === true) {
        dt = cMax;
    } else {
        dt = cMin;
    }
    dates = $(inputFechas).datepicker(dt);
}
function estilizaFileInput(objeto) {
    $(objeto).filestyle({
        image: "imagenes/examinar.png",
        imageheight: 20,
        imagewidth: 25,
        width: 100
    });
}

/*  
 * @constructor 
 * @param idDiv: Id del div donde se pondra el mensaje
 * @param texto: Texto a mostrar de mensaje
 * @param tipoMensaje: * 
 * @param 1(info)
 * @param 2(info2)
 * @param 3(Fracaso)
 * @param 4(Exception)
 * @param noSubir: Flag para ejecutar gotoHead()
 * @description
 * Pone el texto <span>texto</span> segun el tipo de mensaje en el div. 
 */
function setMensaje(idDiv, texto, tipoMensaje, noSubir) {
    switch (tipoMensaje) {
        case 0:
            $(idDiv).html("<span>" + texto + "</span>");
            break;
        case 1:
            $(idDiv).html("<span class=\u0027lbinfo\u0027>" + texto + "</span>");//azul
            break;
        case 2:
            $(idDiv).html("<span class=\u0027lbinfo2\u0027>" + texto + "</span>");//verde
            break;
        case 3:
            if (!noSubir) gotoHead();
            $(idDiv).html("<span class=\u0027lbFracaso\u0027>" + texto + "</span>");//rojo
            break;
        case 4:
            if (!noSubir) gotoHead();
            $(idDiv).html("<span class=\u0027lbError\u0027>" + texto + "</span>");//granate
            break;
        default:
            gotoHead();
            $(idDiv).html("TIPO MENSAJE NO ESPECIFICADO");
            break;
    }
}



function verificarTipoDocCliente(tipoDoc, txtDoc, trClienteNatural, trClienteRUC) {    
    //if ($.trim(tipoDoc).length > 0) {
    maxlengthTipoDocCliente(tipoDoc, txtDoc);
    switch ($.trim(tipoDoc)) {
        case "1":
            $(trClienteRUC).hide();
            $(trClienteNatural).show();
            break;
        case "2":
            $(trClienteRUC).show();
            $(trClienteNatural).hide();
            break;
        case "6":
            $(trClienteRUC).show();
            $(trClienteNatural).hide();
            break;
        case "3":
            $(trClienteRUC).hide();
            $(trClienteNatural).show();
            break;
        case "9":
            $(trClienteRUC).hide();
            $(trClienteNatural).show();
            break;
        case "7":
            $(trClienteRUC).hide();
            $(trClienteNatural).show();
            break;
        case "4":
            $(trClienteRUC).hide();
            $(trClienteNatural).show();
            break;
            //}
    }
}

function maxlengthTipoDocCliente(tipoDoc, txtIdDoc) {
    var tam = tamanioTipoDocCliente(tipoDoc);
    if ($(txtIdDoc).val().length > tam) {
        $(txtIdDoc).val("");
    }
    $(txtIdDoc).attr("maxlength", tam);
}
function tamanioTipoDocCliente(idTipoDocu) {
    var tam = 0;
    switch ($.trim(idTipoDocu)) {
        case "1":
            tam = 8;
            break;
        case "2":
            tam = 11;
            break;
        case "6":
            tam = 11;
            break;
        case "7":
            tam = 11;
            break;
        case "3":
            tam = 9;//SEGÚN MIGRACIONES
            break;
        case "4":
            tam = 12;
            break;
        case "9":
            tam = 15;
            break;
    }
    return parseInt(tam);
}

function funcion_buscar_cliente(idCliente, idTipoDocumento, funcionAntes, funcionSuccess, funcionError, funcionComplete) {
    var parametros = {
        idCliente: idCliente,
        tipoDocumento: idTipoDocumento
    };
    ajaxGeneral("buscarClientePK.htm", parametros, funcionAntes, funcionSuccess, funcionError, funcionComplete);
}

function crearTablaMAS_Com(tabla, pie) {
    var c = ['N\u00B0 Solicitud', 'Estado Tiempo Atencion', 'N\u00B0 Solicitud', 'Suministro', 'D&iacute;as', 'Fecha Registro', 'Fecha Seguimiento', 'Fecha Vencimiento', 'Serv. Solicitados', 'Serv. Solicitados Completo', 'Area Anterior', 'Tarea Realizada', 'Area Actual', 'Tarea Pendiente', 'Estado', 'Derivar'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 1.5,
            align: 'center',
            hidden: true,
            search: false,
            key: true
        }, {
            name: 'estadoTiempoAtencion',
            index: 'estadoTiempoAtencion',
            width: 2,
            align: 'center',
            hidden: true,
            search: false
        }, {
            name: 'acc',
            index: 'acc',
            width: 50,
            align: 'center'
        }, {
            name: 'numInscripcion',
            index: 'numInscripcion',
            sorttype: "int",
            width: 60,
            align: 'center'
        }, {
            name: 'tiempoAtencionCola',
            index: 'tiempoAtencionCola',
            width: 30,
            align: 'center'
        },
        {
            name: 'fechaRegistro',
            index: 'fechaRegistro',
            width: 55,
            align: 'center'
        }, {
            name: 'fechaSeguimiento',
            index: 'fechaSeguimiento',
            width: 55,
            align: 'center'
        },
        //agregue este campo
        {
            name: 'fechaVencimientoSolicitud',
            index: 'fechaVencimientoSolicitud',
            width: 55,
            align: 'center'
        },
        {
            name: 'serviciosSolicitados',
            index: 'serviciosSolicitados',
            width: 80,
            align: 'center'
        },
        {
            name: 'serviciosSolicitadosCompleto',
            index: 'serviciosSolicitadosCompleto',
            width: 66,
            hidden: true
        },
        {
            name: 'idAreaActualTDesc',
            index: 'idAreaActualTDesc',
            width: 70,
            align: 'center'
        }, //agregue este campo 
        {
            name: 'tareaAreaActual',
            index: 'tareaAreaActual',
            width: 80,
            align: 'left'
        },
        {
            name: 'idAreaSiguienteTDesc',
            index: 'idAreaSiguienteTDesc',
            width: 70,
            align: 'center'
        },
        //    {
        //        name:'fechaTareaRealizada',
        //        index:'fechaTareaRealizada',
        //        width:2, 
        //        align:'center'
        //    },
        {
            name: 'tareaAreaSiguiente',
            index: 'tareaAreaSiguiente',
            width: 80,
            align: 'center'
        }, {
            name: 'descEstadoDocumento',
            index: 'descEstadoDocumento',
            width: 50,
            align: 'center'
        }, {
            name: 'codigo',
            index: 'codigo',
            width: 30,
            align: 'center',
            search: false
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 750,
        caption: 'Solicitudes',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 15,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        sortname: 'tiempoAtencionCola',
        sortorder: 'desc',
        pager: pie,
        gridComplete: function () {
            cambiarTitle($("#listSolPen_Com").jqGrid('getGridParam', 'data'), 'listSolPen_Com', 'id', 'serviciosSolicitados', 'serviciosSolicitadosCompleto');
        }
    });
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
    $(tabla)[0].triggerToolbar();
}

function crearTablaRS_Com(tabla, pie) {
    var c = ['Fecha seguimiento', 'Area anterior', 'Tarea realizada', 'Fecha atencion', 'Area actual', 'Tarea pendiente'];
    var cm = [{
            name: 'fecSeg',
            index: 'fecSeg',
            width: 3,
            align: 'center',
            hidden: true,
            search: false
        },
        {
            name: 'areaAct',
            index: 'areaAct',
            width: 4,
            align: 'center'
        }, {
            name: 'tarAct',
            index: 'tarAct',
            width: 4,
            align: 'center'
        },
        {
            name: 'fecTar',
            index: 'fecTar',
            width: 3,
            align: 'center'
        },
        {
            name: 'areaSig',
            index: 'areaSig',
            width: 4,
            align: 'center'
        },
        {
            name: 'tarSig',
            index: 'tarSig',
            width: 4,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 730,
        caption: 'Seguimiento de solicitudes',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 15,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        //        sortname:'id',
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
}
function arrancaInicial() {
    $('#tabs_procesos').tabs({
        closable: true,
        collapsible: false,
        remote: false
    });
    $('#tabs_procesos ul li a').each(function (i) {
        var link = $(this).attr("href");
        if (link == '#') {
            $(this).hide();
        }
    });
    $("#ulliPC").width(300);
    $('.fg-button').hover(function () {
        $(this).removeClass('ui-state-default').addClass('ui-state-focus');
    }, function () {
        $(this).removeClass('ui-state-focus').addClass('ui-state-default');
    });
    //    $('#menuControlMedidores').myMenu({
    //        content: $('#menuControlMedidores').next().html(), 
    //        flyOut: true
    //    //        width: 180
    //    });
    //    $('#menuCatastro').myMenu({
    //        content: $('#menuCatastro').next().html(), 
    //        flyOut: true,
    //        //        width: 180,
    //        widthHijo :  210
    //    });
    //    $('#menuCobranza').myMenu({
    //        content: $('#menuCobranza').next().html(), 
    //        flyOut: true,
    //        width: 200,
    //        widthHijo :  240
    //    });
    //    $('#menuFacturacion').myMenu({
    //        content: $('#menuFacturacion').next().html(), 
    //        flyOut: true,
    //        //        width: 200,
    //        widthHijo :  232
    //    });
    //    $('#menuMedicion').myMenu({
    //        content: $('#menuMedicion').next().html(), 
    //        flyOut: true,
    //        //width: 280
    //        widthHijo :  220
    //    });
    //    $('#menuRecaudacion').myMenu({
    //        content: $('#menuRecaudacion').next().html(), 
    //        flyOut: true
    //    //        width: 170
    //    });
    //    $('#menuCAS').myMenu({
    //        content: $('#menuCAS').next().html(), 
    //        flyOut: true
    //    //        width: 180
    //    });
    $('#menuModulos').myMenu({
        content: $('#menuModulos').next().html(),
        flyOut: true,
        width: 180,
        widthHijo: 280
    });
//    $('#menuOI').myMenu({
//        content: $('#menuOI').next().html(), 
//        flyOut: true,
//        width: 180,
//        widthHijo :  150
//    });
//    $('#menuOperaciones').myMenu({
//        content: $('#menuOperaciones').next().html(), 
//        flyOut: true
//    //        width: 180
//    });
//    $('#menuSeguridad').myMenu({
//        content: $('#menuSeguridad').next().html(), 
//        flyOut: true
//    //        width: 180
//    });
    crearDialog({
        escape: true,
        div: "#dialogo-informadoInfocorp",
        alto: 120,
        ancho: 300,
        titulo: "USUARIO REPORTADO A INFOCORP",
        contenido: "USUARIO POSEE DEUDA CON LA EPS Y HA SIDO REPORTADO A INFOCORP!",
        funcionOpen: null,
        funcionClose: null,
        funcionAceptar: null,
        cerrarDespuesOK: null,
        botones: [
            {
                text: "Aceptar",
                click: function () {
                    $("#dialogo-informadoInfocorp").dialog("close");
                }
            }

        ]
    });
    cargarNotificacionesSISGECO();
}
function crearTabNuevo(accion, titulo, idAreaSol, funcionAdd) {
    procesoAbrir = accion;
    procesoTemporal = titulo;
    idArea = idAreaSol;
    var crearTabNuevo = true;
    var $tabs = $('#tabs_procesos').tabs({
        add: function (event, ui) {
            $tabs.tabs('select', '#' + ui.panel.id);
            if (funcionAdd != undefined)
                funcionAdd(ui);
            else {
                var parametros = {
                    idArea: idArea
                };
                cargaDinamicoComercial_nuevoTab($("#idFlujo_Inicial").val(), procesoAbrir, null, $(ui.panel), "div", parametros);
            }
        },
        select: function (event, ui) {
            var ll = $tabs.tabs("length");
            for (var ii = 0; ii < ll; ii++) {
                $tabs.tabs('url', ii, null);
            }
        },
        remove: function (event, ui) {
        }
    });
    $('#tabs_procesos ul li a').each(function (i) {
        if (this.text == procesoTemporal) {
            crearTabNuevo = false;
            $tabs.tabs('select', this.hash);
            return false;
        }
    });
    if (crearTabNuevo == true) {
        $('#tabs_procesos').tabs("add", 'a', titulo);
    }
    return crearTabNuevo;
}

function clonarObjeto(obj) {
    if (obj == null || typeof (obj) != 'object')
        return obj;
    var temp = obj.constructor();
    for (var key in obj)
        temp[key] = clonarObjeto(obj[key]);
    return temp;

}

function crearPeriodo(txtMes, txtDescMes, txtAnio, txtDescAnio, objPeriodo, compSiguiente, habilitado, funcionExeMes, funcionFinal) {
    cargaDataAutoComp(objPeriodo.listaMes, txtMes, txtDescMes, txtAnio, funcionExeMes, null, '20002');
    cargaDataAutoComp(objPeriodo.listaAnio, txtAnio, txtDescAnio, compSiguiente, null, null, '20001');
    if (habilitado != undefined && habilitado != null && habilitado === false) {
        $(txtMes).attr("disabled", true);
        $(txtMes).addClass("txtLabel");
        $(txtAnio).attr("disabled", true);
        $(txtAnio).addClass("txtLabel");
    }
    if (objPeriodo.periodo != undefined && objPeriodo.periodo != null) {
        var mes = parseInt(objPeriodo.periodo.mes) >= 10 ? objPeriodo.periodo.mes : "0" + objPeriodo.periodo.mes;
        asignarValorAC(txtMes, txtDescMes, mes, null);
        asignarValorAC(txtAnio, txtDescAnio, objPeriodo.periodo.anio, null);
    }
}

function funcion_ajax_carga_datos_Solicitud(numSolicitud, idArea)
{
    if ($.trim(numSolicitud).length < 1) {
        return;
    }
    ajaxGeneral("cargarDatos_Solicitud.htm", {
        numSolicitud: numSolicitud,
        idArea: idArea
    }, function () {
        $("#btnBuscarSolicitud_AS").blur();
        setMensaje("#mensajeBuscar_AS", "BUSCANDO...", 1);
        $("#btnBuscarSolicitud_AS").button("option", "disabled", true);
        $("#rowEstablecimiento_AS").hide();
        deshabilitarAS_Cat(true);
        limpiarAS_Cat();
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, datar) {
                    var datare = JSON.parse(datar);
                    $("#mensajeBuscar_AS").html(mensaje);
                    $("#txtNumSolicitud_AS").val(numSolicitud);
                    $("#estadoSol_AS").val(datare.estadoSolicitud.descripcion);
                    $("#codCatastral_AS").val(datare.codCatastral);
                    $("#nomCliente_AS").val(datare.nombreCliente);
                    var desSer = datare.servSolicitado,
                            serviSep = "";
                    try {
                        desSer = JSON.parse(desSer);
                        for (var i = 0; i < desSer.length; i++) {
                            serviSep = serviSep + desSer[i].ds + "<br/>";
                        }
                        $("#servSolicitado_AS").html(serviSep);
                    } catch (e) {
                        $("#servSolicitado_AS").html(datare.servSolicitado);
                    }
                    $("#direccion_AS").val(datare.direccion);
                    if (datare.descripcionEstablecimiento != null && $.trim(datare.descripcionEstablecimiento).length > 0) {
                        $("#establecimiento_AS").val(datare.descripcionEstablecimiento);
                        $("#rowEstablecimiento_AS").show();
                    }
                    deshabilitarAS_Cat(false);
                    $("#btnBuscarSolicitud_AS").button("option", "disabled", false);
                    $("#txtTareaAreaActual_AS").focus();
                }, function (mensaje) {
            $("#mensajeBuscar_AS").html(mensaje);
            $("#txtNumBuscarSolicitud_AS").focus();
            $("#btnBuscarSolicitud_AS").button("option", "disabled", false);
        }, function (mensaje) {
            $("#mensajeBuscar_AS").html(mensaje);
            $("#btnBuscarSolicitud_AS").button("option", "disabled", false);
        });
    },
            function () {
                $("#btnBuscarSolicitud_AS").button('option', 'disabled', false);
            },
            function () {
                $("#btnBuscarSolicitud_AS").button('option', 'disabled', false);
            });
}


function buscarUsuarioSistema(dni, btnEvent, divMensaje, lock, funcionExito, funcionFracaso) {
    var dataToSend = {
        dni: dni
    };
    var url = "buscarUsuarioSistema.htm";
    ajaxGeneral(url, dataToSend, function () {
        adcoui(btnEvent, false);
        setMensaje(divMensaje, "BUSCANDO USUARIO...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            setMensaje(divMensaje, mensaje, 2);
            adcoui(btnEvent, true);
            funcionExito(data);
        }, function (mensaje) {
            setMensaje(divMensaje, mensaje, 1);
            funcionFracaso(mensaje);
            adcoui(btnEvent, true);
        }, function (mensaje) {
            setMensaje(divMensaje, mensaje, 1);
            funcionFracaso(mensaje);
            adcoui(btnEvent, true);
        });
    }, function (a, b, mensaje) {
        funcionFracaso(mensaje);
        setMensaje(divMensaje, mensaje, 1);
        adcoui(btnEvent, true);
    }, function () {
        adcoui(btnEvent, !lock);
    });
}
function esFechaValida(fecha, validarTodaFecha, validarMesAnio, validarSoloAnio) {
    var dia, mes, anio;
    var msj = "";
    if (validarTodaFecha != null && validarTodaFecha != undefined && validarTodaFecha) {
        if (fecha != undefined && fecha != "") {
            //01/01/2012
            dia = fecha.substring(0, 2);
            mes = fecha.substring(3, 5);
            anio = fecha.substring(6);
            var numDiasMes = validarSoloMes(mes, anio);
            if (numDiasMes == 0) {
                msj = "VERIFIQUE FORMATO MES ERRONEO";
            } else if (!validarDiaMes(dia, numDiasMes)) {
                msj = "D&Iacute;A NO CORRESPONDE AL MES";
            } else if (!validarAnio(anio)) {
                msj = "FORMATO DE A&Ntilde;O ERRONEO";
            }
        }
    } else if (validarMesAnio != null && validarMesAnio != undefined && validarMesAnio) {
        mes = fecha.substring(0, 2);
        anio = fecha.substring(3);
        if (validarSoloMes(mes, anio) == 0) {
            msj = "VERIFIQUE FORMATO MES ERRONEO";
        } else if (!validarAnio(anio)) {
            msj = "FORMATO DE A&Ntilde;O ERRONEO";
        }
    } else if (validarSoloAnio != null && validarSoloAnio != undefined && validarSoloAnio) {
        anio = fecha;
        if (!validarAnio(anio)) {
            msj = "FORMATO DE A&Ntilde;O ERRONEO";
        }
    }
    return msj;
}
function validarSoloMes(in_mes, in_anio) {
    var mes = parseInt(in_mes);
    var anio = parseInt(in_anio);
    switch (mes) {
        case 1:
        case 3:
        case 5:
        case 7:
        case 8:
        case 10:
        case 12:
            return 31;
            break;
        case 4:
        case 6:
        case 9:
        case 11:
            return 30;
            break;
        case 2:
            if ((anio % 100 != 0) && ((anio % 4 == 0) || (anio % 400 == 0))) {
                return 29
            } else {
                return 28
            }
            ;
            break;
        default:
            return 0;

    }
}
function validarDiaMes(in_dia, in_numDiasMes) {
    if (in_dia > in_numDiasMes || in_dia == 0) {
        return false;
    }
    return true;
}
function validarAnio(in_anio) {
    return in_anio.length == 4 ? true : false;
}
function formateaDiaMes(diames) {
    return diames < 10 ? "0" + diames : diames;
}
function nombresDiasSemana() {
    return [{
            "id": 1,
            "descripcion": "LUNES"
        }, {
            "id": 2,
            "descripcion": "MARTES"
        }, {
            "id": 3,
            "descripcion": "MIERCOLES"
        }, {
            "id": 4,
            "descripcion": "JUEVES"
        }, {
            "id": 5,
            "descripcion": "VIERNES"
        }, {
            "id": 6,
            "descripcion": "SABADO"
        }, {
            "id": 7,
            "descripcion": "DOMINGO"
        }];
}
/*
 *T O F SI UN RECLAMO A PARTIR DE SU ID RECLAMO COMPARADO EN LA LISTA DE LOS TIPOS DE RECLAMO 
 *AL QUE PERTENECE REQUIERE INSPECCION
 *
 **/
function flagRequiereInspeccion(IdTipoReclamo, lista) {
    for (var i in lista) {
        if (IdTipoReclamo == lista[i].id) {
            if (lista[i].flagRequiereInspeccionOpcional)
                return null;
            else
                return lista[i].flagRequiereInspeccion;
        }
    }
    return false;
}

//SIMULA EVENTO DE PRESIONAR TECLA EN UNA CAJA, RECIBE EL EVENTO A SIMULAR, LA CAJA Y LA TECLA. USO ESPECIFICO PARA SIMULAR EVENTO KEYPRESS PASANDO
//COMO LA TECLA A SIMULAR
function simularPulsacionTeclaEnCaja(tipoEvento, input, tecla) {
    var e = $.Event(tipoEvento);
    e.keyCode = tecla;
    $(input).trigger(e);
}

var AREA = {
    CLIENTE: 0,
    MAC: 1,
    COORDINACION_REDES: 2,
    CATASTRO: 3,
    MEDICION: 4,
    FACTURACION: 5,
    COBRANZA: 6,
    CONTABILIDAD: 9,
    RECAUDACION: 10,
    MEDIDORES: 13,
    CAS: 14,
    ANALISIS_CONSUMO: 15,
    VMA: 17,
    OTASS: 19,
    TESORERIA: 24,
    FACTURACION_E: 29,
    COORDINACION_PRODUCCION_DISTRIBUCION: 30,
    GIS: 31
};

jQuery(function ($)
{
    var o = ['H', 'N', 'n', 'x', 'y', 'M', 'm', 'Y'];
    $.mask.definitions[o[0]] = '[01]';
    $.mask.definitions[o[1]] = '[012345]';
    $.mask.definitions[o[2]] = '[0123456789]';
    $.mask.definitions[o[3]] = '[apAP]';
    $.mask.definitions[o[4]] = '[mM]';
    $.mask.definitions[o[5]] = '[0,1]';
    $.mask.definitions[o[6]] = '[0123456789]';
    $.mask.definitions[o[7]] = '[0123456789]';
});
function iniciaRelojUsuario() {
    iniciarRelojMostrar(T_RELOJ);
}
function iniciarRelojMostrar(delay) {
    relojMostrarUsuario = setInterval(function () {
        relojMostrar();
    }, delay);
}
function relojMostrar() {
    var hora = parseInt($("#horaServAplicacion").val()); //horaActual.getHours();
    var minutos = parseInt($("#minutosServAplicacion").val()); //horaActual.getMinutes();
    var segundos = parseInt($("#segundosServAplicacion").val()); //horaActual.getSeconds();
    segundos++;
    if (segundos == 60) {
        segundos = 0;
        minutos++;
    }
    if (minutos == 60) {
        minutos = 0;
        hora++;
    }
    if (hora == 24) {
        hora = 0;
    }
    var str_segundos = new String(segundos);
    if (str_segundos.length == 1) {
        segundos = "0" + segundos;
    }
    var str_minutos = new String(minutos);
    if (str_minutos.length == 1) {
        minutos = "0" + minutos;
    }
    var str_horas = new String(hora);
    if (str_horas.length == 1) {
        hora = "0" + hora;
    }
    $("#horaServAplicacion").val(hora);
    $("#minutosServAplicacion").val(minutos);
    $("#segundosServAplicacion").val(segundos);
    var horaImprimible = hora + ":" + minutos + ":" + segundos;
    $("#relojInicialSisgeco").text(horaImprimible);
}

function FechaActual() {
    var dateActual = new Date();
    var dia = new String(dateActual.getDate());
    if (dia.length === 1)
        dia = "0" + dia;
    var mes = new String(dateActual.getMonth() + 1);
    if (mes.length === 1)
        mes = "0" + mes;
    var anio = new String(dateActual.getFullYear());

    return dia + '/' + mes + '/' + anio;
}

function horaActual() {
    var hora = parseInt($("#horaServAplicacion").val()); //horaActual.getHours();
    var minutos = parseInt($("#minutosServAplicacion").val()); //horaActual.getMinutes();
    var segundos = parseInt($("#segundosServAplicacion").val()); //horaActual.getSeconds();
    var ampm = hora < 12 ? "am" : "pm";
    segundos++;
    if (segundos == 60) {
        segundos = 0;
        minutos++;
    }
    if (minutos == 60) {
        minutos = 0;
        hora++;
    }
//    if (hora == 24) {
//        hora = 0;
//    }
    hora = (hora == 24) ? 0 : (hora > 12 ? hora - 12 : hora);

    var str_segundos = new String(segundos);
    if (str_segundos.length == 1) {
        segundos = "0" + segundos;
    }
    var str_minutos = new String(minutos);
    if (str_minutos.length == 1) {
        minutos = "0" + minutos;
    }
    var str_horas = new String(hora);
    if (str_horas.length == 1) {
        hora = "0" + hora;
    }

    return hora + ":" + minutos + " " + ampm;
}

function crearDiagSelSum(tipoDialogo, comp) {
    switch (tipoDialogo) {
        case TIPO_DIALOGO.DIALOG_SUMINISTRO:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionSuministro", "#dialogo-seleccionSuministro", null, function () {
            }, function () {
            }, function () {
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: "#dialogo-seleccionSuministro",
                    alto: 435,
                    ancho: 700,
                    titulo: "B&Uacute;SQUEDA DE SUMINISTRO",
                    contenido: contenido,
                    funcionOpen: function () {
                    },
                    funcionClose: function () {
                        var input = $("#txtHIdInputSelBSS_Sis").val();
                        var next = $("#txtHIdSigBSS_Sis").val();
                        limpiarDatosBSS_Sis();
                        if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                            input = next;
                        }
                        $(input).focus();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $("#dialogo-seleccionSuministro").dialog("close");
                            }
                        }

                    ]
                });
                //Simular presionar tecla f3 para abrir solo la primera vez
                //simularPulsacionTeclaEnCaja('keypress', comp.input, '114');
                cargarDialogSelSum_DIALOG_SUMINISTRO(comp);
            });
            break;
        case TIPO_DIALOGO.DIALOG_DOCUMENTO:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionDocumento", "#dialogo-seleccionDocumento", null, function () {
            }, function () {
            }, function () {
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: "#dialogo-seleccionDocumento",
                    alto: 415,
                    ancho: 700,
                    titulo: "B&Uacute;SQUEDA DE DOCUMENTO",
                    contenido: contenido,
                    funcionOpen: function () {
                    },
                    funcionClose: function () {
                        var input = $("#txtHIdInputSelBSD_Sis").val();
                        var next = $("#txtHIdSigBSD_Sis").val();
                        limpiarDatosBSD_Sis();
                        if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                            input = next;
                        }
                        $(input).focus();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $("#dialogo-seleccionDocumento").dialog("close");
                            }
                        }

                    ]
                });
                //Simular presionar tecla f3 para abrir solo la primera vez
//                simularPulsacionTeclaEnCaja('keypress', comp.input, '114');
                cargarDialogSelSum_DIALOG_DOCUMENTO(comp);
            });
            break;
        case TIPO_DIALOGO.DIALOG_CONTRATO:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionContrato", "#dialogo-seleccionContrato", null, function () {
            }, function () {
            }, function () {
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: "#dialogo-seleccionContrato",
                    alto: 415,
                    ancho: 700,
                    titulo: "B&Uacute;SQUEDA DE CONTRATO",
                    contenido: contenido,
                    funcionOpen: function () {
                    },
                    funcionClose: function () {
                        var input = $("#txtHIdInputSelBSC_Sis").val();
                        var next = $("#txtHIdSigBSC_Sis").val();
                        limpiarDatosBSC_Sis();
                        if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                            input = next;
                        }
                        $(input).focus();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $("#dialogo-seleccionContrato").dialog("close");
                            }
                        }

                    ]
                });
                //Simular presionar tecla f3 para abrir solo la primera vez
                simularPulsacionTeclaEnCaja('keypress', comp.input, '114');
            });
            break;
        case TIPO_DIALOGO.DIALOG_CLIENTE:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionCliente", "#dialogo-seleccionCliente", null, function () {
            }, function () {
            }, function () {
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: "#dialogo-seleccionCliente",
                    alto: 425,
                    ancho: 700,
                    titulo: "B&Uacute;SQUEDA DE CLIENTE",
                    contenido: contenido,
                    funcionOpen: function () {
                    },
                    funcionClose: function () {
                        var input = $("#txtHIdInputSelBSCl_Sis").val();
                        var next = $("#txtHIdSigBSCl_Sis").val();
                        limpiarDatosBSCl_Sis();
                        if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                            input = next;
                        }
                        $(input).focus();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $("#dialogo-seleccionCliente").dialog("close");
                            }
                        }

                    ]
                });
                //Simular presionar tecla f3 para abrir solo la primera vez
                simularPulsacionTeclaEnCaja('keypress', comp.input, '114');
            });
            break;
        case TIPO_DIALOGO.DIALOG_OFICIO_RPTA:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionOficioRespuesta", "#dialogo-seleccionOficioRespuesta", null, function () {
            }, function () {
            }, function () {
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: "#dialogo-seleccionOficioRespuesta",
                    alto: 415,
                    ancho: 700,
                    titulo: "B&Uacute;SQUEDA DE OFICIO RESPUESTA",
                    contenido: contenido,
                    funcionOpen: function () {
                    },
                    funcionClose: function () {
                        var input = $("#txtHIdInputSelOR_Mac").val();
                        var next = $("#txtHIdSigOR_Mac").val();
                        limpiarDatosOR_Mac();
                        if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                            input = next;
                        }
                        $(input).focus();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $("#dialogo-seleccionOficioRespuesta").dialog("close");
                            }
                        }

                    ]
                });
                //Simular presionar tecla f3 para abrir solo la primera vez
                simularPulsacionTeclaEnCaja('keypress', comp.input, '114');
            });
            break;
        case TIPO_DIALOGO.DIALOG_CONVENIO:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionConvenio", "#dialogo-seleccionConvenio", null, function () {
            }, function () {
            }, function () {
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: "#dialogo-seleccionConvenio",
                    alto: 425,
                    ancho: 700,
                    titulo: "B&Uacute;SQUEDA DE CONVENIO",
                    contenido: contenido,
                    funcionOpen: function () {
                    },
                    funcionClose: function () {
                        var input = $("#txtHIdInputSelBSConv_Sis").val();
                        var next = $("#txtHIdSigBSConv_Sis").val();
                        limpiarDatosBSConv_Sis();
                        if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                            input = next;
                        }
                        $(input).focus();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $("#dialogo-seleccionConvenio").dialog("close");
                            }
                        }

                    ]
                });
                //Simular presionar tecla f3 para abrir solo la primera vez
                simularPulsacionTeclaEnCaja('keypress', comp.input, '114');
            });
            break;
        case TIPO_DIALOGO.DIALOG_RECIBO_FACTURACION:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionReciboFacturacion", "#dialogo-seleccionReciboFacturacion", null, function () {
            }, function () {
            }, function () {
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: "#dialogo-seleccionReciboFacturacion",
                    alto: 435,
                    ancho: 700,
                    titulo: "B&Uacute;SQUEDA DE RECIBO DE FACTURACION",
                    contenido: contenido,
                    funcionOpen: function () {
                    },
                    funcionClose: function () {
                        var input = $("#txtHIdInputSelBSRF_Sis").val();
                        var next = $("#txtHIdSigBSRF_Sis").val();
                        limpiarDatosBSRF_Sis();
                        if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                            input = next;
                        }
                        $(input).focus();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $("#dialogo-seleccionReciboFacturacion").dialog("close");
                            }
                        }

                    ]
                });
                //Simular presionar tecla f3 para abrir solo la primera vez
                simularPulsacionTeclaEnCaja('keypress', comp.input, '114');
            });
            break;
        case TIPO_DIALOGO.DIALOG_RECIBO_COLATERAL:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionReciboColateral", "#dialogo-seleccionReciboColateral", null, function () {
            }, function () {
            }, function () {
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: "#dialogo-seleccionReciboColateral",
                    alto: 425,
                    ancho: 700,
                    titulo: "B&Uacute;SQUEDA DE RECIBOS COLATERALES",
                    contenido: contenido,
                    funcionOpen: function () {
                    },
                    funcionClose: function () {
                        var input = $("#txtHIdInputSelBSRC_Sis").val();
                        var next = $("#txtHIdSigBSRC_Sis").val();
                        limpiarDatosBSRC_Sis();
                        if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                            input = next;
                        }
                        $(input).focus();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $("#dialogo-seleccionReciboColateral").dialog("close");
                            }
                        }

                    ]
                });
                //Simular presionar tecla f3 para abrir solo la primera vez
                simularPulsacionTeclaEnCaja('keypress', comp.input, '114');
            });
            break;
        case TIPO_DIALOGO.DIALOG_NOTA_PAGO:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionNotaPago", "#dialogo-seleccionNotaPago", null, function () {
            }, function () {
            }, function () {
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: "#dialogo-seleccionNotaPago",
                    alto: 425,
                    ancho: 700,
                    titulo: "B&Uacute;SQUEDA DE NOTAS DE PAGO",
                    contenido: contenido,
                    funcionOpen: function () {
                    },
                    funcionClose: function () {
                        var input = $("#txtHIdInputSelBSNP_Sis").val();
                        var next = $("#txtHIdSigBSNP_Sis").val();
                        limpiarDatosBSNP_Sis();
                        if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                            input = next;
                        }
                        $(input).focus();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $("#dialogo-seleccionNotaPago").dialog("close");
                            }
                        }

                    ]
                });
                //Simular presionar tecla f3 para abrir solo la primera vez
                simularPulsacionTeclaEnCaja('keypress', comp.input, '114');
            });
            break;
        case TIPO_DIALOGO.DIALOG_ACCION_CON_IMPEDIMENTO_SUMINISTRO:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionAccionConImpedimentoSuministro", "#dialogo-seleccionAccionConImpedimetoSuministro", null, function ()
            {
            }, function ()
            {
            },
                    function () {
                        var contenido = '';
                        crearDialog({
                            escape: true,
                            div: "#dialogo-seleccionAccionConImpedimetoSuministro",
                            alto: 435,
                            ancho: 700,
                            titulo: "B&Uacute;SQUEDA DE ACCIONES CON IMPEDIMENTOS",
                            contenido: contenido,
                            funcionOpen: function () {
                            },
                            funcionClose: function () {
                                var input = $("#txtHIdInputSelBSAIS_Sis").val();
                                var next = $("#txtHIdSigBSAIS_Sis").val();
                                limpiarDatosBSS_Sis();
                                if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                                    input = next;
                                }
                                $(input).focus();
                            },
                            funcionAceptar: null,
                            cerrarDespuesOK: null,
                            botones: [
                                {
                                    text: "Cancelar",
                                    click: function () {
                                        $("#dialogo-seleccionAccionConImpedimetoSuministro").dialog("close");
                                    }
                                }

                            ]
                        });
                        //Simular presionar tecla f3 para abrir solo la primera vez
                        simularPulsacionTeclaEnCaja('keypress', comp.input, '114');
                    });
            break;
        case TIPO_DIALOGO.DIALOG_VISOR_RECIBO_FACTURACION:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionVisorReciboFacturacion", comp.dialogo, null,
                    function () {
                    }, function () {
            }, function () {
                console.log("cc" + comp.dialogo);
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: comp.dialogo,
                    alto: 430,
                    ancho: 750,
                    titulo: "DETALLE DE RECIBO DE FACTURACI&Oacute;N",
                    contenido: contenido,
                    funcionOpen: function () {
                        obtenerReciboFacturacionVRF_Sis();
                    },
                    funcionClose: function () {
                        limpiarVRF_Sis();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $(comp.dialogo).dialog("close");
                            }
                        }

                    ]
                });
                $("#txtHCorRecFacVRF_Sis").val(comp.corRecFac);
                $("#txtHCodRecFacVRF_Sis").val(comp.codRecFac);
                $("#txtHNumInscripcionVRF_Sis").val(comp.numInscripcion);
                $(comp.dialogo).dialog('open');
            });
            break;
        case TIPO_DIALOGO.DIALOG_VISOR_NOTA:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionVisorNota", comp.dialogo, null,
                    function () {
                    }, function () {
            }, function () {
                console.log("cc" + comp.dialogo);
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: comp.dialogo,
                    alto: 430,
                    ancho: 750,
                    titulo: "DETALLE DE NOTA",
                    contenido: contenido,
                    funcionOpen: function () {
                        obtenerVNOTA_Sis();
                    },
                    funcionClose: function () {
                        limpiarVNOTA_Sis();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $(comp.dialogo).dialog("close");
                            }
                        }

                    ]
                });
                $("#txtHCorRecFacVNOTA_Sis").val(comp.corRecFac);
                $("#txtHCodRecFacVNOTA_Sis").val(comp.codRecFac);
                $("#txtHNumInscripcionVNOTA_Sis").val(comp.numInscripcion);
                $(comp.dialogo).dialog('open');
            });
            break;
        case TIPO_DIALOGO.DIALOG_COMPROBANTE_PAGO:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionComprobantePago", "#dialogo-seleccionComprobantePago", null, function () {
            }, function () {
            }, function () {
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: "#dialogo-seleccionComprobantePago",
                    alto: 400,
                    ancho: 700,
                    titulo: "B&Uacute;SQUEDA DE COMPROBANTE DE PAGO",
                    contenido: contenido,
                    funcionOpen: function () {
                    },
                    funcionClose: function () {
                        var input = $("#txtHIdInputSerieSelBCP_Sis").val();
                        var next = $("#txtHIdSigBCP_Sis").val();
                        limpiarDatosBSS_Sis();
                        if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                            input = next;
                        }
                        $(input).focus();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $("#dialogo-seleccionComprobantePago").dialog("close");
                            }
                        }

                    ]
                });
                //Simular presionar tecla f3 para abrir solo la primera vez
                simularPulsacionTeclaEnCaja('keypress', comp.inputSerie, '114');
            });
            break;
        case TIPO_DIALOGO.DIALOG_GESTION_COBRANZA:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaGestionCobranza", "#dialogo-seleccionGestionCobranza", null, function () {
            }, function () {
            }, function () {
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: "#dialogo-seleccionGestionCobranza",
                    alto: 500,
                    ancho: 780,
                    titulo: "B&Uacute;SQUEDA DE GESTI\xF3N DE COBRANZA",
                    contenido: contenido,
                    funcionOpen: function () {
                    },
                    funcionClose: function () {
                        var input = $("#txtHIdInputSelBSGC_Sis").val();
                        var next = $("#txtHIdSigBSGC_Sis").val();
                        limpiarDatosBSGC_Sis();
                        if (next !== undefined && next !== null && next.length > 0 && $(input).val().length !== 0) {
                            input = next;
                        }
                        $(input).focus();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $("#dialogo-seleccionGestionCobranza").dialog("close");
                            }
                        }

                    ]
                });
                //Simular presionar tecla f3 para abrir solo la primera vez
                simularPulsacionTeclaEnCaja('keypress', comp.input, '114');
            });
            break;
        case TIPO_DIALOGO.DIALOG_VISOR_NOTA_COBRANZA:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionVisorNotaCobranza", comp.dialogo, null,
                    function () {
                    }, function () {
            }, function () {
                console.log("cc" + comp.dialogo);
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: comp.dialogo,
                    alto: 430,
                    ancho: 750,
                    titulo: "DETALLE DE NOTA DE COBRANZA",
                    contenido: contenido,
                    funcionOpen: function () {
                        obtenerVNOTACOBRANZA_Sis();
                    },
                    funcionClose: function () {
                        limpiarVNOTACOBRANZA_Sis();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $(comp.dialogo).dialog("close");
                            }
                        }

                    ]
                });
                $("#txtHCorRecFacVNOTACOBRANZA_Sis").val(comp.corRecFac);
                $("#txtHCodRecFacVNOTACOBRANZA_Sis").val(comp.codRecFac);
                $("#txtHNumInscripcionVNOTACOBRANZA_Sis").val(comp.numInscripcion);
                $(comp.dialogo).dialog('open');
            });
            break;
        case TIPO_DIALOGO.DIALOG_VISOR_CONVENIO:
            cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionVisorConvenio", comp.dialogo, null,
                    function () {
                    }, function () {
            }, function () {
                console.log("cc" + comp.dialogo);
                var contenido = '';
                crearDialog({
                    escape: true,
                    div: comp.dialogo,
                    alto: 430,
                    ancho: 750,
                    titulo: "DETALLE DE CONVENIO",
                    contenido: contenido,
                    funcionOpen: function () {
                        buscarConvenioVCONVENIO_SIS();
                    },
                    funcionClose: function () {
                        limpiarDatosVCONVENIO_SIS();
                    },
                    funcionAceptar: null,
                    cerrarDespuesOK: null,
                    botones: [
                        {
                            text: "Cancelar",
                            click: function () {
                                $(comp.dialogo).dialog("close");
                            }
                        }

                    ]
                });
                $("#txtHNumConvenioVCONVENIO_SIS").val(comp.corRecFac);
                $("#txtHIdAnexoVCONVENIO_SIS").val(comp.codRecFac);
                $("#txtHNumInscripcionVCONVENIO_SIS").val(comp.numInscripcion);
                $(comp.dialogo).dialog('open');
            });
            break;
    }
}


//BUSQUEDAS AVANZADAS.

/**
 *@description Muestra una ventana para búsqueda y selección de un número de inscripción.
 *@param comp con atributos:
 **<ul>
 *<li><strong>input</strong>:(not null) "#" Identificador de la caja de texto donde se pondrá el número de inscripción</li>
 *<li><strong>btn</strong>:(nullable) "#" Identificador del botón, que una vez escogido el suministro se lanzará el evento click</li>
 *<li><strong>next</strong>:(nullable) "#" Identificador de un componente al cual se quiera pasar el foco luego de la selección</li>
 *</ul>
 **/
function buscaEscogeComprobantePago(comp) {
    var inputSerie = comp.inputSerie;
    var inputNumero = comp.inputNumero;
    $(inputSerie).keypress(function (event) {
        keyPressbuscaEscogeComprobantePago(event, comp);
    });
    $(inputNumero).keypress(function (event) {
        keyPressbuscaEscogeComprobantePago(event, comp);
    });
}

function obtenerNombreReporteComprobantePagoElect(tipoComp, serie, numero) {
    return '20102762925-' + tipoComp + '-' + serie + '-' + numero;
}
function keyPressbuscaEscogeComprobantePago(event, comp) {
    var tecla = event.charCode || event.keyCode;
    if (tecla == 114) { //f3{            
        if ($.trim($("#dialogo-seleccionComprobantePago").html()) == "") {
            crearDiagSelSum(TIPO_DIALOGO.DIALOG_COMPROBANTE_PAGO, comp);
        } else {
            $("#txtHTiposDocBCP_Sis").val(comp.tiposDoc);
            $("#txtHIdInputSerieSelBCP_Sis").val(comp.inputSerie);
            $("#txtHIdInputNumeroSelBCP_Sis").val(comp.inputNumero);
            if (comp.btn !== undefined && comp.btn !== null) {
                $("#txtHIdBtnBCP_Sis").val(comp.btn);
            }
            if (comp.next !== undefined && comp.next !== null) {
                $("#txtHIdSigBCP_Sis").val(comp.next);
            }
            $("#dialogo-seleccionComprobantePago").dialog("open");
            $("#txt_serieBCP_Sis").focus();
            $("#btn_buscarComPagoBCP_Sis").click();
        }
        return false;
    }
}

function buscaEscogeSuministro(comp) {
    var input = comp.input;
    var combinacion_teclas = {17: false, 51: false};
    $(input).keydown(function (event) {
        var tecla = event.charCode || event.keyCode;       
        if (tecla in combinacion_teclas) {
           combinacion_teclas[tecla] = true;                      
            if (combinacion_teclas[17] && combinacion_teclas[51]) { //ctrl + 3
            combinacion_teclas[17] = false; combinacion_teclas[51] = false;            
            //if (tecla == 114) { //f3{            
                if ($.trim($("#dialogo-seleccionSuministro").html()) == "") {                    
                    crearDiagSelSum(TIPO_DIALOGO.DIALOG_SUMINISTRO, comp);
                } else {                    
                    cargarDialogSelSum_DIALOG_SUMINISTRO(comp);
                    /*
                    $("#txtHIdInputSelBSS_Sis").val(comp.input);
                    if (comp.btn !== undefined && comp.btn !== null) {
                        $("#txtHIdBtnBSS_Sis").val(comp.btn);
                    }
                    if (comp.next !== undefined && comp.next !== null) {
                        $("#txtHIdSigBSS_Sis").val(comp.next);
                    }
                    $("#dialogo-seleccionSuministro").dialog("open");
                    if ($("#txtHIdUltimoCheckBSS_Sis").val() === undefined || $("#txtHIdUltimoCheckBSS_Sis").val().length === 0) {
                        $("#txt_numInscripcionBSS_Sis").focus();
                    } else {
                        $("#" + $("#txtHIdUltimoCheckBSS_Sis").val()).click();
                    }
                    */
                }
                return false;
            }
        }
    });
}

function cargarDialogSelSum_DIALOG_SUMINISTRO(comp){
    $("#txtHIdInputSelBSS_Sis").val(comp.input);
    if (comp.btn !== undefined && comp.btn !== null) {
        $("#txtHIdBtnBSS_Sis").val(comp.btn);
    }
    if (comp.next !== undefined && comp.next !== null) {
        $("#txtHIdSigBSS_Sis").val(comp.next);
    }
    $("#dialogo-seleccionSuministro").dialog("open");
    if ($("#txtHIdUltimoCheckBSS_Sis").val() === undefined || $("#txtHIdUltimoCheckBSS_Sis").val().length === 0) {
        $("#txt_numInscripcionBSS_Sis").focus();
    } else {
        $("#" + $("#txtHIdUltimoCheckBSS_Sis").val()).click();
    }
}
function busquedaAvanzadaButton(comp) {
    if ($.trim($("#dialogo-seleccionSuministro").html()) == "") {
        crearDiagSelSum(TIPO_DIALOGO.DIALOG_SUMINISTRO, comp);
    } else {
        $("#txtHIdInputSelBSS_Sis").val(comp.input);
        if (comp.btn !== undefined && comp.btn !== null) {
            $("#txtHIdBtnBSS_Sis").val(comp.btn);
        }
        if (comp.next !== undefined && comp.next !== null) {
            $("#txtHIdSigBSS_Sis").val(comp.next);
        }
        $("#dialogo-seleccionSuministro").dialog("open");
        if ($("#txtHIdUltimoCheckBSS_Sis").val() === undefined || $("#txtHIdUltimoCheckBSS_Sis").val().length === 0) {
            $("#txt_numInscripcionBSS_Sis").focus();
        } else {
            $("#" + $("#txtHIdUltimoCheckBSS_Sis").val()).click();
        }
    }
    return false;
}

function busquedaAvanzadaDocumentoButton(comp) {
    if ($.trim($("#dialogo-seleccionDocumento").html()) == "") {
        crearDiagSelSum(TIPO_DIALOGO.DIALOG_DOCUMENTO, comp);
    } else {
        $("#txtHIdInputSelBSD_Sis").val(comp.input);
        if (comp.btn !== undefined && comp.btn !== null) {
            $("#txtHIdBtnBSD_Sis").val(comp.btn);
        }
        if (comp.next !== undefined && comp.next !== null) {
            $("#txtHIdSigBSD_Sis").val(comp.next);
        }
        setTipoDocumentoBSD_Sis(comp.tipo);
        $("#dialogo-seleccionDocumento").dialog("open");
        if ($("#txtHIdUltimoCheckBSD_Sis").val() === undefined || $("#txtHIdUltimoCheckBSD_Sis").val().length === 0) {
            $("#txt_TipoDocumentoBSD_Sis").focus();
        } else {
            $("#" + $("#txtHIdUltimoCheckBSD_Sis").val()).click();
        }
    }
    return false;
}

function buscaEscogeConvenio(comp) {
    var input = comp.input;
    $(input).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 114) { //f3{            
            if ($.trim($("#dialogo-seleccionConvenio").html()) == "") {
                crearDiagSelSum(TIPO_DIALOGO.DIALOG_CONVENIO, comp);
            } else {
                $("#txtHIdInputSelBSConv_Sis").val(comp.input);
                if (comp.btn !== undefined && comp.btn !== null) {
                    $("#txtHIdBtnBSConv_Sis").val(comp.btn);
                }
                if (comp.next !== undefined && comp.next !== null) {
                    $("#txtHIdSigBSConv_Sis").val(comp.next);
                }
                $("#dialogo-seleccionConvenio").dialog("open");
                if ($("#txtHIdUltimoCheckBSConv_Sis").val() === undefined || $("#txtHIdUltimoCheckBSConv_Sis").val().length === 0) {
                    $("#txt_numInscripcionBSConv_Sis").focus();
                } else {
                    $("#" + $("#txtHIdUltimoCheckBSConv_Sis").val()).click();
                }
            }
            return false;
        }
    });
}
function buscaEscogeOficioRespuesta(comp) {

    var input = comp.input;
    $(input).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 114) { //f3{                       
            if ($.trim($("#dialogo-seleccionOficioRespuesta").html()) == "") {
                crearDiagSelSum(TIPO_DIALOGO.DIALOG_OFICIO_RPTA, comp);
            } else {
                $("#txtHIdInputSelOR_Mac").val(comp.input);
                $("#txtHIdCorrZonalOR_Mac").val(comp.idCorrZonal);
                $("#txtHDescZonalOR_Mac").val(comp.descZonal);
                if (comp.btn !== undefined && comp.btn !== null) {
                    $("#txtHIdBtnOR_Mac").val(comp.btn);
                }
                if (comp.next !== undefined && comp.next !== null) {
                    $("#txtHIdSigOR_Mac").val(comp.next);
                }
                $("#dialogo-seleccionOficioRespuesta").dialog("open");
                if ($("#txtHIdUltimoCheckOR_Mac").val() === undefined || $("#txtHIdUltimoCheckOR_Mac").val().length === 0) {
                    $("#txt_TipoDocumentoOR_Mac").focus();
                } else {
                    $("#" + $("#txtHIdUltimoCheckOR_Mac").val()).click();
                }
            }
            return false;
        }
    });
}

function busquedaAvanzadaOficioRptaButton(comp) {
    if ($.trim($("#dialogo-seleccionOficioRespuesta").html()) == "") {
        crearDiagSelSum(TIPO_DIALOGO.DIALOG_OFICIO_RPTA, comp);
    } else {
        $("#txtHIdInputSelOR_Mac").val(comp.input);
        $("#txtHIdCorrZonalOR_Mac").val(comp.idCorrZonal);
        $("#txtHDescZonalOR_Mac").val(comp.descZonal);
        if (comp.btn !== undefined && comp.btn !== null) {
            $("#txtHIdBtnOR_Mac").val(comp.btn);
        }
        if (comp.next !== undefined && comp.next !== null) {
            $("#txtHIdSigOR_Mac").val(comp.next);
        }
        $("#dialogo-seleccionOficioRespuesta").dialog("open");
        if ($("#txtHIdUltimoCheckOR_Mac").val() === undefined || $("#txtHIdUltimoCheckOR_Mac").val().length === 0) {
            $("#txt_TipoDocumentoOR_Mac").focus();
        } else {
            $("#" + $("#txtHIdUltimoCheckOR_Mac").val()).click();
        }
    }
    return false;
}

function buscaEscogeContrato(comp) {
    var input = comp.input;
    $(input).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 114) { //f3{            
            if ($.trim($("#dialogo-seleccionContrato").html()) == "") {
                crearDiagSelSum(TIPO_DIALOGO.DIALOG_CONTRATO, comp);
            } else {
                $("#txtHIdInputSelBSC_Sis").val(comp.input);
                if (comp.btn !== undefined && comp.btn !== null) {
                    $("#txtHIdBtnBSC_Sis").val(comp.btn);
                }
                if (comp.next !== undefined && comp.next !== null) {
                    $("#txtHIdSigBSC_Sis").val(comp.next);
                }
                $("#dialogo-seleccionContrato").dialog("open");
                if ($("#txtHIdUltimoCheckBSC_Sis").val() === undefined || $("#txtHIdUltimoCheckBSC_Sis").val().length === 0) {
                    $("#txt_TipoDocumentoBSC_Sis").focus();
                } else {
                    $("#" + $("#txtHIdUltimoCheckBSC_Sis").val()).click();
                }
            }
            return false;
        }
    });
}
function buscaEscogeDocumento(comp) {    
    var input = comp.input;
    var combinacion_teclas = {17: false, 51: false};
    $(input).keydown(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla in combinacion_teclas) {
           combinacion_teclas[tecla] = true;                      
            if (combinacion_teclas[17] && combinacion_teclas[51]) { //ctrl + 3
            combinacion_teclas[17] = false; combinacion_teclas[51] = false;
//        if (tecla == 114) { //f3{            
                if ($.trim($("#dialogo-seleccionDocumento").html()) == "") {
                    crearDiagSelSum(TIPO_DIALOGO.DIALOG_DOCUMENTO, comp);
                } else {
                    cargarDialogSelSum_DIALOG_DOCUMENTO(comp);
                    /*
                    $("#txtHIdInputSelBSD_Sis").val(comp.input);
                    if (comp.btn !== undefined && comp.btn !== null) {
                        $("#txtHIdBtnBSD_Sis").val(comp.btn);
                    }
                    if (comp.next !== undefined && comp.next !== null) {
                        $("#txtHIdSigBSD_Sis").val(comp.next);
                    }
                    setTipoDocumentoBSD_Sis(comp.tipo);
                    $("#dialogo-seleccionDocumento").dialog("open");
                    if ($("#txtHIdUltimoCheckBSD_Sis").val() === undefined || $("#txtHIdUltimoCheckBSD_Sis").val().length === 0) {
                        $("#txt_TipoDocumentoBSD_Sis").focus();
                    } else {
                        $("#" + $("#txtHIdUltimoCheckBSD_Sis").val()).click();
                    }
                    */
                }
                return false;
            }
        }
    });
}
function cargarDialogSelSum_DIALOG_DOCUMENTO(comp){
    $("#txtHIdInputSelBSD_Sis").val(comp.input);
    if (comp.btn !== undefined && comp.btn !== null) {
        $("#txtHIdBtnBSD_Sis").val(comp.btn);
    }
    if (comp.next !== undefined && comp.next !== null) {
        $("#txtHIdSigBSD_Sis").val(comp.next);
    }
    setTipoDocumentoBSD_Sis(comp.tipo);
    $("#dialogo-seleccionDocumento").dialog("open");
    if ($("#txtHIdUltimoCheckBSD_Sis").val() === undefined || $("#txtHIdUltimoCheckBSD_Sis").val().length === 0) {
        $("#txt_TipoDocumentoBSD_Sis").focus();
    } else {
        $("#" + $("#txtHIdUltimoCheckBSD_Sis").val()).click();
}    
}
function buscaEscogeCliente(comp) {
    var input = comp.input;
    $(input).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 114) { //f3            
            if ($.trim($("#dialogo-seleccionCliente").html()) == "") {
                crearDiagSelSum(TIPO_DIALOGO.DIALOG_CLIENTE, comp);
            } else {
                $("#txtHIdInputSelBSCl_Sis").val(comp.input);
                $("#txtHIdInputTipDocSelBSCl_Sis").val(comp.idTipoDoc);
                $("#txtHIdInputDescTipDocSelBSCl_Sis").val(comp.descTipoDoc);
                if (comp.btn !== undefined && comp.btn !== null) {
                    $("#txtHIdBtnBSCl_Sis").val(comp.btn);
                }
                if (comp.next !== undefined && comp.next !== null) {
                    $("#txtHIdSigBSCl_Sis").val(comp.next);
                }
                $("#dialogo-seleccionCliente").dialog("open");
                if ($("#txtHIdUltimoCheckBSCl_Sis").val() === undefined || $("#txtHIdUltimoCheckBSCl_Sis").val().length === 0) {
                    $("#txt_NombreClienteBSD_Cat").focus();
                } else {
                    $("#" + $("#txtHIdUltimoCheckBSCl_Sis").val()).click();
                }
            }
            return false;
        }
    });
}
function buscaEscogeReciboFacturacion(comp) {
    var input = comp.input;
    $(input).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 114) { //f3{            
            if ($.trim($("#dialogo-seleccionReciboFacturacion").html()) == "") {
                crearDiagSelSum(TIPO_DIALOGO.DIALOG_RECIBO_FACTURACION, comp);
            } else {
                $("#txtHIdInputSelBSRF_Sis").val(comp.input);
                $("#txtHSerieRecFacBSRF_Sis").val(comp.serieRecFac);
                $("#txtHNumeroRecFacBSRF_Sis").val(comp.numeroRecFac);
                $("#txtHVerificacionRecFacBSRF_Sis").val(comp.verificacionRecFac);
                if (comp.btn !== undefined && comp.btn !== null) {
                    $("#txtHIdBtnBSRF_Sis").val(comp.btn);
                }
                if (comp.next !== undefined && comp.next !== null) {
                    $("#txtHIdSigBSRF_Sis").val(comp.next);
                }
                $("#dialogo-seleccionReciboFacturacion").dialog("open");
                if ($("#txtHIdUltimoCheckBSRF_Sis").val() === undefined || $("#txtHIdUltimoCheckBSRF_Sis").val().length === 0) {
                    $("#txt_numInscripcionBSRF_Sis").focus();
                } else {
                    $("#" + $("#txtHIdUltimoCheckBSRF_Sis").val()).click();
                }
            }
            return false;
        }
    });
}
function buscaEscogeReciboColateral(comp) {
    var input = comp.input;
    $(input).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 114) { //f3{            
            if ($.trim($("#dialogo-seleccionReciboColateral").html()) == "") {
                crearDiagSelSum(TIPO_DIALOGO.DIALOG_RECIBO_COLATERAL, comp);
            } else {
                $("#txtHIdInputSelBSRC_Sis").val(comp.input);
                $("#txtHSerieRecColBSRC_Sis").val(comp.serieRecCol);
                $("#txtHNumeroRecColBSRC_Sis").val(comp.numeroRecCol);
                $("#txtHVerificacionRecColBSRC_Sis").val(comp.verificacionRecCol);
                if (comp.btn !== undefined && comp.btn !== null) {
                    $("#txtHIdBtnBSRC_Sis").val(comp.btn);
                }
                if (comp.next !== undefined && comp.next !== null) {
                    $("#txtHIdSigBSRC_Sis").val(comp.next);
                }
                $("#dialogo-seleccionReciboColateral").dialog("open");
                if ($("#txtHIdUltimoCheckBSRC_Sis").val() === undefined || $("#txtHIdUltimoCheckBSRC_Sis").val().length === 0) {
                    $("#txt_numSolicitudBSRC_Sis").focus();
                } else {
                    $("#" + $("#txtHIdUltimoCheckBSRC_Sis").val()).click();
                }
            }
            return false;
        }
    });
}
function buscaEscogeNotaPago(comp) {
    var input = comp.input;
    $(input).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 114) { //f3{            
            if ($.trim($("#dialogo-seleccionNotaPago").html()) == "") {
                crearDiagSelSum(TIPO_DIALOGO.DIALOG_NOTA_PAGO, comp);
            } else {
                $("#txtHIdInputSelBSNP_Sis").val(comp.input);
                $("#txtHSerieNotPagBSNP_Sis").val(comp.serieNotPag);
                $("#txtHNumeroNotPagBSNP_Sis").val(comp.numeroNotPag);
                $("#txtHVerificacionNotPagBSNP_Sis").val(comp.verificacionNotPag);
                if (comp.btn !== undefined && comp.btn !== null) {
                    $("#txtHIdBtnBSNP_Sis").val(comp.btn);
                }
                if (comp.next !== undefined && comp.next !== null) {
                    $("#txtHIdSigBSNP_Sis").val(comp.next);
                }
                $("#dialogo-seleccionNotaPago").dialog("open");
                if ($("#txtHIdUltimoCheckBSNP_Sis").val() === undefined || $("#txtHIdUltimoCheckBSNP_Sis").val().length === 0) {
                    $("#txt_numSolicitudBSNP_Sis").focus();
                } else {
                    $("#" + $("#txtHIdUltimoCheckBSNP_Sis").val()).click();
                }
            }
            return false;
        }
    });
}

function buscaEscogeBaseEnVenta(comp) {
    var input = comp.input;
    var dialog = "#dialogo-seleccionBaseEnVenta";

    $(input).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 114) { //f3{ 
            if ($.trim($("#dialogo-seleccionBaseEnVenta").html()) == "") {
                crearDiagSelSum(TIPO_DIALOGO.DIALOG_BASE_EN_VENTA, comp);
            } else {
                $("#txtHIdInputSelBSNP_Sis").val(comp.input);
                $("#txtHSerieNotPagBSNP_Sis").val(comp.serieNotPag);
                $("#txtHNumeroNotPagBSNP_Sis").val(comp.numeroNotPag);
                $("#txtHVerificacionNotPagBSNP_Sis").val(comp.verificacionNotPag);
                if (comp.btn !== undefined && comp.btn !== null) {
                    $("#txtHIdBtnBSNP_Sis").val(comp.btn);
                }
                if (comp.next !== undefined && comp.next !== null) {
                    $("#txtHIdSigBSNP_Sis").val(comp.next);
                }
                $("#dialogo-seleccionBaseEnVenta").dialog("open");
                if ($("#txtHIdUltimoCheckBSNP_Sis").val() === undefined || $("#txtHIdUltimoCheckBSNP_Sis").val().length === 0) {
                    $("#txt_numSolicitudBSNP_Sis").focus();
                } else {
                    $("#" + $("#txtHIdUltimoCheckBSNP_Sis").val()).click();
                }
            }
            return false;
        }
    });
    crearDiagSelSum(TIPO_DIALOGO.DIALOG_BASE_EN_VENTA, comp);
    $(dialog).dialog("open");
}


function buscaEscogeAccionConImpedimentoSuministro(comp) {
    var input = comp.input;
    $(input).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 114) { //f3{            
            if ($.trim($("#dialogo-seleccionAccionConImpedimetoSuministro").html()) == "") {
                crearDiagSelSum(TIPO_DIALOGO.DIALOG_ACCION_CON_IMPEDIMENTO_SUMINISTRO, comp);
            } else {
                $("#txtHIdInputSelBSAIS_Sis").val(comp.input);
                if (comp.btn !== undefined && comp.btn !== null) {
                    $("#txtHIdBtnBSAIS_Sis").val(comp.btn);
                }
                if (comp.next !== undefined && comp.next !== null) {
                    $("#txtHIdSigBSAIS_Sis").val(comp.next);
                }
                $("#dialogo-seleccionAccionConImpedimetoSuministro").dialog("open");
                if ($("#txtHIdUltimoCheckBSAIS_Sis").val() === undefined || $("#txtHIdUltimoCheckBSAIS_Sis").val().length === 0) {
                    $("#txt_numInscripcionBSAIS_Sis").focus();
                } else {
                    $("#" + $("#txtHIdUltimoCheckBSAIS_Sis").val()).click();
                }
            }
            return false;
        }
    });
}

function buscaEscogeGestionCobranza(comp) {
    var input = comp.input;
    $(input).keypress(function (event) {
        var tecla = event.charCode || event.keyCode;
        if (tecla == 114) { //f3{ 
            console.log("comp.input: " + comp.input);
            console.log("comp.btn: " + comp.btn);
            if ($.trim($("#dialogo-seleccionGestionCobranza").html()) == "") {
                crearDiagSelSum(TIPO_DIALOGO.DIALOG_GESTION_COBRANZA, comp);
            } else {
                $("#txtHIdInputSelBSGC_Sis").val(comp.input);
                if (comp.btn !== undefined && comp.btn !== null) {
                    $("#txtHIdBtnBSGC_Sis").val(comp.btn);
                }
                if (comp.next !== undefined && comp.next !== null) {
                    $("#txtHIdSigBSGC_Sis").val(comp.next);
                }
                $("#dialogo-seleccionGestionCobranza").dialog("open");
                if ($("#txtHIdUltimoCheckBSGC_Sis").val() === undefined || $("#txtHIdUltimoCheckBSGC_Sis").val().length === 0) {
                    $("#txtIdProvinciaBSGC_Sis").focus();
                } else {
                    $("#" + $("#txtHIdUltimoCheckBSGC_Sis").val()).click();
                }
            }
            return false;
        }
    });
}

function abrirVisorNota(comp) {
    comp.dialogo = "#dialogo-visorNota";
    if ($.trim($(comp.dialogo).html()) === "") {
        crearDiagSelSum(TIPO_DIALOGO.DIALOG_VISOR_NOTA, comp);
    } else {
        $("#txtHCorRecFacVNOTA_Sis").val(comp.corRecFac);
        $("#txtHCodRecFacVNOTA_Sis").val(comp.codRecFac);
        $("#txtHNumInscripcionVNOTA_Sis").val(comp.numInscripcion);
        $(comp.dialogo).dialog('open');
    }
    return false;
}
function abrirVisorReciboFacturacion(comp) {
    comp.dialogo = "#dialogo-visorReciboFacturacion";
    if ($.trim($(comp.dialogo).html()) === "") {
        crearDiagSelSum(TIPO_DIALOGO.DIALOG_VISOR_RECIBO_FACTURACION, comp);
    } else {
        $("#txtHCorRecFacVRF_Sis").val(comp.corRecFac);
        $("#txtHCodRecFacVRF_Sis").val(comp.codRecFac);
        $("#txtHNumInscripcionVRF_Sis").val(comp.numInscripcion);
        $(comp.dialogo).dialog('open');
    }
    return false;
}
function abrirVisorNotaCobranza(comp) {
    comp.dialogo = "#dialogo-visorNotaCobranza";
    if ($.trim($(comp.dialogo).html()) === "") {
        crearDiagSelSum(TIPO_DIALOGO.DIALOG_VISOR_NOTA_COBRANZA, comp);
    } else {
        $("#txtHCorRecFacVNOTACOBRANZA_Sis").val(comp.corRecFac);
        $("#txtHCodRecFacVNOTACOBRANZA_Sis").val(comp.codRecFac);
        $("#txtHNumInscripcionVNOTACOBRANZA_Sis").val(comp.numInscripcion);
        $(comp.dialogo).dialog('open');
    }
    return false;
}
function abrirVisorConvenio(comp) {
    comp.dialogo = "#dialogo-visorConvenio";
    if ($.trim($(comp.dialogo).html()) === "") {
        crearDiagSelSum(TIPO_DIALOGO.DIALOG_VISOR_CONVENIO, comp);
    } else {
        $("#txtHNumConvenioVCONVENIO_SIS").val(comp.corRecFac);
        $("#txtHIdAnexoVCONVENIO_SIS").val(comp.codRecFac);
        $("#txtHNumInscripcionVCONVENIO_SIS").val(comp.numInscripcion);
        $(comp.dialogo).dialog('open');
    }
    return false;
}

//Funcion serializa los parametros para enviar al controlador. Uso especifico en reportes
//Recibe un array de objectos , cada objeto debe tener como elemento un id que identifica el id del componente
function serializeParametrosRequest(arrayParameters) {
    var arrayParametersRpta = [];
    var element = {};
    if (arrayParameters !== null || arrayParameters !== undefined || arrayParameters.length !== 0) {
        for (var i in arrayParameters) {
            if (arrayParameters[i].id !== null || arrayParameters[i].id !== undefined) {
                element = {
                    key: arrayParameters[i].key,
                    value: getValToRequest(arrayParameters[i]),
                    tipoDato: arrayParameters[i].tipoDato
                };
                arrayParametersRpta.push(element);
            }
        }
    }
    return JSON.stringify(arrayParametersRpta);
}

function getValToRequest(item) {
    var value = null;
    if (item.tipoComp === undefined || item.tipoComp === null) {
        if (item.tipoDato === TIPO_DATO.STRING) {
            if ($(item.id).val() !== undefined && $(item.id).val() !== null && $(item.id).val().length > 0) {
                return  value = $(item.id).val();
            }
        } else {
            return value = $(item.id).val();
        }
    } else if (item.tipoDato === TIPO_DATO.BOOLEAN) {
        return value = $(item.id).is(":checked");
    } else {
        return value = $(item.id).val();
    }
    return value;
}

function asignarTAM_SegunCategoria(listCategorias, TAM) {
    var V_TAM_CONSIDERAR = TAM;
    for (var i in listCategorias) {
        switch (listCategorias[i].id) { // SI TIENE AL MENOS UNA UNIDAD DE USO DE CLASE RESIDENCIAL, YA NO SE LE COBRARÁ INTERÉS
            case CATEGORIA.DOMESTICA_1:
            case CATEGORIA.DOMESTICA_2:
            case CATEGORIA.SOCIAL:
                V_TAM_CONSIDERAR = "0.00"; // SI DISPUSO DEJAR AFECTO A INTERÉS A TODAS LAS CATEGORÍAS SEGÚN DOCUMENTO DE GERENCIA COMERCIAL
                /*SE ELIMINAN INTERÉS POR DISPOSICIÓN DE DIRECTORIO A PARTIR DEL 3 JULIO DEL 2019 hasta el 31 de julio 2019*/
                break;
        }
    }
    return V_TAM_CONSIDERAR;
}

//(divDialog, funcionOpen , funcionAceptar, funcionCancelar, mensaje, width, height, aceptar, cancelar, cerrarDespuesOK,miTitulo){
//function fn_alertaSesionTerminarold(mensaje) {
//    var divid = "divsesale", dmen = "divsesalemen";
//    if ($("#" + divid).length === 0) {
//        var t = 60;
//        var intervalo = setInterval(function() {
//            try {
//                $("#"+dmen).text("LA SESI\xD3N ESTA POR TERMINAR EN " + t-- + " SEGUNDOS");
//            } catch (e) {
//            }
//            if (t === 0) {
//                clearInterval(intervalo);
//                fn_bye();
//            }
//        }, 1000);
//        var divHtml = "<button id='invdivsesale' rel='#"+divid+"' style='display:none;'></button><div id='" + divid + "' class='alertasesionmodal'><div id='" +
//                dmen + "'></div><button id='dmencs'>CERRAR SESION</button><button id='dmenms'>MANTENER SESION</button></div>",
//                divjq = $(divHtml).appendTo("body");
//
//        $("#dmencs").click(function(){
//            clearInterval(intervalo);
//            fn_bye();
////            $("#" + divid).dialog("close");
////            $("#" + divid).dialog("destroy");
//        });
//        $("#dmenms").click(function(){
//            clearInterval(intervalo);
//            fn_revalidate();            
//            $("#" + divid).dialog("close");
//            $("#" + divid).dialog("destroy");
//            $("#" + divid).remove();
//        });
//        
////        crearDialogMensajeConfirmacion("#" + divid, null, function() {
////            $("#" + divid).dialog("close");
////            $("#" + divid).dialog("destroy");
////            clearInterval(intervalo);
////            fn_bye();
////        }, function() {
////            fn_revalidate();
////            clearInterval(intervalo);
////            $("#" + divid).dialog("close");
////            $("#" + divid).dialog("destroy");
////            $("#" + divid).remove();
////        }, "<div id='divSesionAlertaMensaje'></div>",
////                300, 150,
////                "CERRAR SESI\xD3N", "MANTENER SESI\xD3N", "SISGECO");
////        $("#" + divid).dialog("open");
//        var dialog = document.getElementById(divid); 
//        dialog.open();
//    }
//}

function fn_alertaSesionTerminar(mensaje) {
    console.log("fn_alertaSesionTerminar" + mensaje);
    var divid = "divsesale", divHtml = "<div id=" + divid + "></div>";
    if ($("#" + divid).length === 0) {
        var t = 60;
        var intervalo;
        Modal.open({
            width: '300px',
            height: '80px',
            hideclose: true,
            title: '<b>&iexcl; ALERTA DE CIERRE DE SESION &#33;</b>',
            content: '<div id="dmodal"><center><div id="dmensc">La sesion terminara en ' + t-- + ' segundos</div><div><p><button id="btnMS" onclick="fn_revalidate()">Mantener Sesion</button></p></center></div></div>',
            openCallback: function () {
                $(divHtml).appendTo("body");
                intervalo = setInterval(function () {
                    try {
                        Modal.center({});
                        document.getElementById("dmensc").innerHTML = 'La sesion terminara en ' + t-- + ' segundos';
                        document.getElementById("modal-header").className = 'blink';
                    } catch (e) {
                    }
                    if (t === 0) {
                        clearInterval(intervalo);
                        Modal.close();
                        fn_bye();
                    }
                }, 1000);
            },
            closeCallback: function () {
                console.log("Invocada funcion de cierre modal");
                clearInterval(intervalo);
                $("#" + divid).remove();
            },
            lock: true,
            hideclose: true
        });
    }
}

function fn_alertaProblemaConectividad(mensaje) {
    if ($("#div_cierre_sesion").html() != "salir_enlace") {
        console.log("fn_alertaProblemaConectividad" + mensaje);
        var divid = "divproblemaconectividad", divHtml = "<div id=" + divid + "></div>";
        if ($("#" + divid).length === 0) {
            var t = 60;
            var intervalo;
            Modal.open({
                width: '300px',
                height: '80px',
                hideclose: true,
                title: '<b>&iexcl; PROBLEMA DE CONECTIVIDAD DETECTADO &#33;</b>',
                content: '<div id="dmodal"><center><div id="dmensc">Existe un problema con la conectividad o su acceso a Internet</div><div><p><button onclick="fn_bye();">Aceptar</button></p></center></div></div>',
                openCallback: function () {
                    $(divHtml).appendTo("body");
                },
                closeCallback: function () {
                    $("#" + divid).remove();
                },
                lock: true,
                hideclose: true
            });
        }
    }
}

function fn_revalidate() {
    Modal.close();
    $.ajax({
        url: "seguridadComercial/revalidarsesion.htm",
        type: 'POST',
        success: function (data) {
            console.log(data);
        }
    });
}
function fn_bye() {
//    $("#refresco_cerrartab_cerrarventana_au").val("1");//Se hizo click en cerrar sesion
    window.onbeforeunload = null;
    window.location = 'login.htm';
}
function imprimirTicketSegundaVersion(idCorrTicket, duplicado) {
    console.log("imprimirTicket");
    ajaxGeneralMejorado(["", ""], null, null, "servicioWeb/imprimirTicket/"+idCorrTicket+".htm", null, function(){}, 
    function(datar, lblMje){ 
        ejecutarSuccessDefaultMejorado(lblMje, datar, 
            function(mensaje, data){ console.log("EXITO: " + mensaje); },
            function(mensaje, data){ 
                console.log("FRACASO: " + mensaje); 
                imprimirTicketPrimeraVersion(idCorrTicket,duplicado); },
            function(mensaje){ 
                console.log("EXCEPCION: " + mensaje); 
                imprimirTicketPrimeraVersion(idCorrTicket,duplicado); }
    );}
    );     
}
// FUNCION imprimirTicketPrimeraVersion
function imprimirTicket(idCorrTicket, duplicado) {
    $.get("reportes/ticket.htm?idCorrTicket=" + idCorrTicket + "&duplicado=" + duplicado, function (data) {
//        console.log("JSP_TICKET: " + data)
        var rpta = document.getElementById("imprenta").imprimir2(corrigeFormatoTicket(data));
        if (rpta == "NOPE") {
            $("#dialog-sisgeco-ticketera-mensaje").text("No se ha podido Imprimir");
            crearDialogInformacion("#dialog-sisgeco-ticketera", null, 300, 200, "Cerrar", "Sisgeco");
            $("#dialog-sisgeco-ticketera").dialog("open");
            //console.log("No se ha podido Imprimir");
        } else if (rpta == "IMPOK") {
            console.log("Impresion Satisfactoria");
        } else {
            $("#dialog-sisgeco-ticketera-mensaje").text(rpta);
            crearDialogInformacion("#dialog-sisgeco-ticketera", null, 300, 200, "Cerrar", "Sisgeco");
            $("#dialog-sisgeco-ticketera").dialog("open");
        }
    });
}
//METODOS USADO PARA IMPRIMIR SIN RENGLONES EN BLANCO POR IMPRESORA: jQuery.downloadReporte
function corrigeFormatoTicket(data) {
    var cadena = $("<div/>").html(data).text().trim(), temp1, temp2;
    var tok = cadena.split("\n"), temp = '';
    var ticket = "";
    for (var i in tok) {
        //console.log(i);
        if ($.trim(tok[i]) != '') {
            temp = $.trim(tok[i]);
            if (i >= 0 && i <= 4 || i == 12) {
                temp = (function centrar(palabra, tambase) {
                    var rpta = '', base = '';
                    for (var k = 0; k < tambase; k++) {
                        base += ' ';
                    }
                    var a = (base.length - palabra.length) / 2;
                    for (var i = 0, j = 0; i < base.length; i++) {
                        if (i >= a && i < (a + palabra.length)) {
                            rpta += palabra.charAt(j++);
                        } else {
                            rpta += base.charAt(i);
                        }
                    }
                    return rpta;
                }(temp, 39));
            } else if (i == 14) {
                temp1 = temp.substring(0, 27);
                temp2 = $.trim(temp.substring(27, 40));
                temp2 = (function derecha(palabra, tambase) {
                    var rpta = '';
                    var base = "";
                    for (var k = 0; k < tambase; k++) {
                        base += ' ';
                    }
                    var a = base.length - palabra.length;
                    for (var i = 0, j = 0; i < base.length; i++) {
                        if (i >= a && i < (a + palabra.length)) {
                            rpta += palabra.charAt(j++);
                        } else {
                            rpta += base.charAt(i);
                        }
                    }
                    return rpta;
                }(temp2, 12));
                temp = temp1 + temp2;
            }
            temp = temp.substring(0, 39) + "\n";
            //temp = temp + "\n";
            //console.log(temp);
            ticket = ticket + temp;
            //document.getElementById("imprenta").imprimir2(temp);
        }
    }
    ticket = ticket + "\n \n \n \n \n \n \n \n \n";
    return ticket;
}
function contenidoMixtoParaNota(conceptos) {
    var esNotaCredito = false;
    var esNotaDebito = false;
    var diferenciaMontoNuevoMonto = 0;
    for (var i in conceptos) {
        if (conceptos[i].numServicio != P_IGV && conceptos[i].numServicio != P_RED && conceptos[i].numServicio != P_TOT && conceptos[i].numServicio != P_DIF) {
            diferenciaMontoNuevoMonto = conceptos[i].monto - conceptos[i].nuevoMonto;
            if (diferenciaMontoNuevoMonto < 0) {
                esNotaCredito = true;
            }
            if (diferenciaMontoNuevoMonto > 0) {
                esNotaDebito = true;
            }
        }
    }
    if (esNotaCredito && esNotaDebito) {
        return true;
    } else {
        return false;
    }
}

function esConceptoParaRefacturar(idConcepto) {
    var listConceptosExcluidos = [];
    listConceptosExcluidos.push(CONCEPTOS.CUOTA_CONVENIO);
    listConceptosExcluidos.push(CONCEPTOS.FONAVI);
    listConceptosExcluidos.push(CONCEPTOS.REDONDEO);
    listConceptosExcluidos.push(CONCEPTOS.IGV);
    listConceptosExcluidos.push(CONCEPTOS.TOTAL);
    listConceptosExcluidos.push(CONCEPTOS.DIFERENCIA);
    listConceptosExcluidos.push(CONCEPTOS.CUOTA_FRACCIONAMIENTO);
    listConceptosExcluidos.push(CONCEPTOS.DESCUENTOS_POR_MORA_CALCULADA);
    listConceptosExcluidos.push(CONCEPTOS.DESCUENTOS_POR_MORA_INCLUIDA);
    listConceptosExcluidos.push(CONCEPTOS.INTERES_POR_MORA_CALCULADA);
    listConceptosExcluidos.push(CONCEPTOS.INTERES_POR_MORA_INCLUIDA);
    for (var i in listConceptosExcluidos) {
        if (listConceptosExcluidos[i].toString() === idConcepto.toString()) {
            return false;
        }
    }
    return true;
}

function esServicioParaRoturaPavimento(idServicio) {
    var listServiciosRotura = [];
    listServiciosRotura.push(SERVICIOS.ROTURA_REPOSICON_PAVIMENTO_ASFALTICO);
    listServiciosRotura.push(SERVICIOS.ROTURA_REPOSICON_PAVIMENTO_CONCRETO);
    listServiciosRotura.push(SERVICIOS.ROTURA_REPOSICON_PAVIMENTO_MIXTO_ASFALTO_CONCRETO);
    listServiciosRotura.push(SERVICIOS.ROTURA_REPOSICON_VEREDAS_CONCRETO);
    listServiciosRotura.push(SERVICIOS.ROTURA_REPOSICON_SARDINEL);
    listServiciosRotura.push(SERVICIOS.ROTURA_PAVIMENTO_ASFALTICO);
    listServiciosRotura.push(SERVICIOS.ROTURA_PAVIMENTO_CONCRETO);
    listServiciosRotura.push(SERVICIOS.ROTURA_PAVIMENTO_MIXTO_ASFALTO_CONCRETO);
    listServiciosRotura.push(SERVICIOS.ROTURA_VEREDAS_CONCRETO);
    listServiciosRotura.push(SERVICIOS.ROTURA_SARDINEL);
    for (var i in listServiciosRotura) {
        if (listServiciosRotura[i].toString() === idServicio.toString()) {
            return true;
        }
    }
    return false;
}
function cambiarComillaSimple(idTexto) {
    $(idTexto).on("keydown", function (e) {
        if (e.keyCode == 222) {
            e.keyCode = 65;
            e.charCode = 0;
            e.preventDefault();
            $(idTexto).val($(idTexto).val() + '\xB4');
        }
    });
}

/***
 * Muestra en las opciones de pagar los complementarios por tipo de pago
 * @param {type} idTipoPago
 * @param {type} compHtml
 * @returns {undefined}
 */
function mostrarComplementariosAlPagar(idTipoPago, compHtml) {
    var clDivComplemento = compHtml.clDivComplemento;
    var idTdComplemento = compHtml.idTdComplemento;
    var idDivComplTarjeta = compHtml.idDivComplTarjeta;
    var idDivComplCheque = compHtml.idDivComplCheque;
    var idDivComplTransferencia = compHtml.idDivComplTransferencia;
    var idTxtNumOperacion = compHtml.idTxtNumOperacion;
    var idTxtCodCheque = compHtml.idTxtCodCheque;
    var idTxtCodTransferencia = compHtml.idTxtCodTransferencia;
    var idDivDialogPagoMixto = compHtml.idDivDialogPagoMixto;
    var idDivComplPagoMixto = compHtml.idDivComplPagoMixto;
    var idTxtImporteEntregado = compHtml.idTxtImporteEntregado;
    $(clDivComplemento).hide();
    $(idTdComplemento + " input[type=text]").val("");
    adco(idTxtImporteEntregado, true);
    radco(idTxtImporteEntregado, false);
    $(idTxtImporteEntregado).val("");
    $(idTxtImporteEntregado).blur();
    switch (idTipoPago) {
        case TIPO_PAGO_RECIBO.TARJETA_VISA:
        case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
            $(idDivComplTarjeta).show();
            $(idTxtNumOperacion).focus();
            break;
        case TIPO_PAGO_RECIBO.CHEQUE:
            $(idDivComplCheque).show();
            $(idTxtCodCheque).focus();
            break;
        case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
            $(idDivComplTransferencia).show();
            $(idTxtCodTransferencia).focus();
            break;
        case TIPO_PAGO_RECIBO.PAGO_MIXTO:
            $(idDivDialogPagoMixto).dialog('open');
            $(idDivComplPagoMixto).show();
            break;
    }
}

/***
 * agregar los componentes complementarios obligatotios a lista de componentes a evaluar
 * @param {type} arrayComp
 * @param {type} compHtml
 * @returns {undefined}
 */
function addComponentesComplementariosAlPagar(arrayComp, compHtml, flagPermiteRegularizacion) {
    var idTxtTipoPago = compHtml.idTxtTipoPago;
    var idTxtNumOperacion = compHtml.idTxtNumOperacion;
    var idTxtCodCheque = compHtml.idTxtCodCheque;
    var idTxtCodTransferencia = compHtml.idTxtCodTransferencia;
    var idTxtImporteEntregado = compHtml.idTxtImporteEntregado;
    var idTipoPago = $(idTxtTipoPago).val();
    switch (idTipoPago) {
        case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
        case TIPO_PAGO_RECIBO.TARJETA_VISA:
            arrayComp.push({
                id: idTxtNumOperacion,
                descripcion: "N\xDAMERO_DE_OPERACI\xD3N_POS"
            });
            break;
        case TIPO_PAGO_RECIBO.CHEQUE:
            arrayComp.push({
                id: idTxtCodCheque,
                descripcion: "C\xD3DIGO_CHEQUE"
            });
            break;
        case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
            arrayComp.push({
                id: idTxtCodTransferencia,
                descripcion: "C\xD3DIGO_TRANSFERENCIA"
            });
            break;
        case TIPO_PAGO_RECIBO.PAGO_MIXTO:
            arrayComp.push({
                id: idTxtImporteEntregado,
                descripcion: "REVISE_EL_MONTO_DEL_PAGO_MIXTO"
            });
            break;
    }
    
    if (flagPermiteRegularizacion !== undefined) {
        if (flagPermiteRegularizacion) {
            var chkRegularizarPago = compHtml.chkRegularizarPago;
            var idTxtDNIRecaudador = compHtml.idTxtDNIRecaudador;
            if (valch(chkRegularizarPago)) {
                arrayComp.push({
                    id: idTxtDNIRecaudador,
                    descripcion: "RECAUDADOR_ELECTRONICO"
                });
            }
        }
    } 
}

/***
 * obtener los datos de los componentes complementarios al pagar
 * @param {type} compHtml
 * @returns {String}
 */
function getDatosComponentesComplementariosAlPagar(compHtml) {
    var idTxtTipoPago = compHtml.idTxtTipoPago;
    var idTxtTotalPagar = compHtml.idTxtTotalPagar;
    var idTxtMontoRedondeo = compHtml.idTxtMontoRedondeo;
    var idTxtMontoEntregado = compHtml.idTxtMontoEntregado;
    var idLblMontoVuelto = compHtml.idLblMontoVuelto;
    var idTxtNumOperacion = compHtml.idTxtNumOperacion;
    var idTxtCodCheque = compHtml.idTxtCodCheque;
    var idTxtCodTransferencia = compHtml.idTxtCodTransferencia;
    var idChkRegularizarPago = compHtml.idChkRegularizarPago;
    var idTxtDniRecaudador = compHtml.idTxtDniRecaudador;
    var idTxtMotivoRegularizacion = compHtml.idTxtMotivoRegularizacion;
    var idTablaPagoMixto = compHtml.idTablaPagoMixto;
    var idTipoPagoT = $.trim($(idTxtTipoPago).val());
    var cantidadDocumentosPago = compHtml.cantidadDocumentosPago;
    var datos = {
        idTipoPagoT: idTipoPagoT,
        totalAPagar: $.trim($(idTxtTotalPagar).val()),
        montoRedondeo: $.trim($(idTxtMontoRedondeo).val()),
        numOperacionPos: $.trim($(idTxtNumOperacion).val()),
        montoEntregado: $.trim($(idTxtMontoEntregado).val()),
        montoVuelto: $.trim($(idLblMontoVuelto).html()),
        codCheque: idTipoPagoT === TIPO_PAGO_RECIBO.CHEQUE ? $.trim($(idTxtCodCheque).val()) : $.trim($(idTxtCodTransferencia).val()),
        listaDetallesRecaudacion: obtenerDetallesPagoMixto(idTablaPagoMixto),
        idMedioPagoT: MEDIO_PAGO.VENTANILLA,
        cantidadDocumentosPago: cantidadDocumentosPago,
        flagRegularizarPago: valch(idChkRegularizarPago),
        dniRecaudador: $.trim($(idTxtDniRecaudador).val()),
        motivoRegularizacion: $.trim($(idTxtMotivoRegularizacion).val())
    };    
    return datos;
}

function crearDialogPagoMixto(divDialog, idTablaListaTipoPago, idTxtImporteEntregado, divMensaje) {
    crearDialog({
        div: divDialog,
        escape: true,
        titulo: "PAGO MIXTO",
        ancho: 600,
        alto: 300,
        funcionOpen: null,
        mostrarBotonClose: true,
        botones: [
            {
                text: "ACEPTAR",
                click: function () {
                    if (hayComponentesObligatoriosVaciosPagoMixto(idTablaListaTipoPago)) {
                        setMensaje(divMensaje, "FALTA INGRESAR DETALLE PARA ALGUNOS TIPOS DE PAGO CUYO MONTO INGRESADO ES MAYOR A CERO", MSG.FRACASO);
                    } else {
                        confirmarTotalPagoMixto(divDialog, idTablaListaTipoPago, idTxtImporteEntregado, divMensaje);
                    }
                }
            }, {
                text: "CERRAR",
                click: function () {
                    $(this).dialog("close");
                }
            }]
    });
}

function crearTablaListaPagoMixto(idTabla, listaTipoPagos) {
    var lastSel;
    var lastIdTipoPago;
    $(idTabla).jqGrid({
        datatype: "local",
        data: listaTipoPagos,
        height: 'auto',
        width: 550,
        colNames: ['Id', 'Id Tipo', 'Tipo Pago', 'Monto', '', 'Detalle', 'Opcion'],
        colModel: [
            {name: 'id', index: 'id', key: true, hidden: true},
            {name: 'idTipoPago', index: 'idTipoPago', width: 2, align: 'center', sortable: false},
            {name: 'descTipoPago', index: 'descTipoPago', width: 9, align: 'center', sortable: false},
            {name: 'monto', index: 'monto', width: 5, align: 'right', formatter: 'number', sortable: false, editable: true, //editrules:{required:true},
                editoptions: {
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    if (lastIdTipoPago === TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO) {
                                        $(idTabla).saveRow(lastSel, true, 'clientArray');
                                    } else {
                                        $('#' + lastSel + '_detalle').focus();
                                    }
                                    actualizarTotalPagoMixto(idTabla);
                                    return false;
                                }
                                return p;
                            }
                        }, {
                            type: 'blur',
                            fn: function (e) {
                                if (lastIdTipoPago === TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO) {
                                    $(idTabla).saveRow(lastSel, true, 'clientArray');
                                    actualizarTotalPagoMixto(idTabla);
                                } else {
                                    $('#' + lastSel + '_detalle').focus();
                                }
                            }
                        }
                    ]
                }
            },
            {name: 'label', index: 'label', width: 5, align: 'right', sortable: false},
            {name: 'detalle', index: 'detalle', width: 5, align: 'center', sortable: false, classes: 'textUpper', editable: true,
                editoptions: {
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var permitidos = "num_car";
                                if (lastIdTipoPago === TIPO_PAGO_RECIBO.TARJETA_VISA || lastIdTipoPago === TIPO_PAGO_RECIBO.TARJETA_MASTERCARD) {
                                    permitidos = "num";
                                }
                                var p = permiteOnkeyDown(e, permitidos);
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    $(idTabla).saveRow(lastSel, true, 'clientArray');
                                    actualizarTotalPagoMixto(idTabla);
                                }
                                return p;
                            }
                        }, {
                            type: 'blur',
                            fn: function (e) {
                                $(idTabla).saveRow(lastSel, true, 'clientArray');
                                actualizarTotalPagoMixto(idTabla);
                            }
                        }, {
                            type: 'keyup',
                            fn: function (e) {
                                if (lastIdTipoPago === TIPO_PAGO_RECIBO.CHEQUE) {
                                    verificarExpresionOnKeyUp('#' + lastSel + '_detalle', '^((C)|(CH)|(CH)\\d{1,6})$');
                                } else if (lastIdTipoPago === TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA) {
                                    verificarExpresionOnKeyUp('#' + lastSel + '_detalle', '^((T)|(TR)|(TR)\\d{1,6})$');
                                }
                            }
                        }
                    ]
                }
            }, {
                name: 'opcion', index: 'opcion', width: 2, align: 'center', sortable: false
            }
        ],
        viewrecords: true,
        hidegrid: false,
        caption: "TIPOS DE PAGO",
        onSelectRow: function (rowid, status, e) {
            if (status && rowid !== P_TOT.toString()) {
                $(idTabla).saveRow(lastSel, true, 'clientArray');
                $(idTabla).editRow(rowid, true);
                lastSel = rowid;
                lastIdTipoPago = $(idTabla).getCell(rowid, 'idTipoPago');
            }
        },
        afterInsertRow: function (rowid, rowdata, rowelem) {
            if (rowid === P_TOT) {
                var color = 'rgb(119,187,255)';
                $(idTabla).setCell(rowid, 'idTipoPago', rowdata.idTipoPago, {'background': color, 'font-weight': 'bold', 'font-size': '12px'});
                $(idTabla).setCell(rowid, 'descTipoPago', rowdata.descTipoPago, {'background': color, 'font-weight': 'bold', 'font-size': '12px'});
                $(idTabla).setCell(rowid, 'monto', rowdata.monto, {'background': color, 'font-weight': 'bold', 'font-size': '12px'});
                $(idTabla).setCell(rowid, 'label', rowdata.label, {'background': color, 'font-weight': 'bold', 'font-size': '12px'});
                $(idTabla).setCell(rowid, 'detalle', rowdata.detalle, {'background': color, 'font-weight': 'bold', 'font-size': '12px'});
            }
        },
        gridComplete: function () {
            $(".btnPagoMixto").button();
        }, sortname: 'id'
    });
}

function obtenerListaTipoPagosPagoMixto(listaTipoPagos) {
    var lista = [];
    var tipoPago;
    var label;
    var opcion;
    for (var i in listaTipoPagos) {
        tipoPago = listaTipoPagos[i];
        switch (tipoPago.id.toString()) {
            case TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO:
                label = '';
                break;
            case TIPO_PAGO_RECIBO.CHEQUE:
                label = '<b>Cod. Cheque</b>';
                break;
            case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
                label = '<b>Cod. Transferencia</b>';
                break;
            case TIPO_PAGO_RECIBO.TARJETA_VISA:
            case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
                label = '<b>Num. Operaci\xF3n</b>';
                break;
        }
        if (tipoPago.id.toString() !== TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO) {
            opcion = '<button class="btnPagoMixto" onclick="agregarTipoPagoPM(' + tipoPago.id + ', this);" title="Clic para agregar" ><img src=\u0027imagenes/agregar.png\u0027/ width=\u002714px\u0027 height=\u002714px\u0027 ></button>';
        }
        var cadena = "00" + tipoPago.id + "0";
        lista.push({
            id: cadena.substr(cadena.length - 3, cadena.length),
            idTipoPago: tipoPago.id,
            descTipoPago: tipoPago.descripcion,
            label: label,
            monto: 0,
            opcion: opcion
        });
    }
    lista.push({
        id: P_TOT,
        idTipoPago: '',
        descTipoPago: 'TOTAL PAGO MIXTO',
        monto: 0,
        opcion: ''
    });
    return lista;
}

function agregarTipoPagoPM(tipoPago, elemento) {
    var idTabla = elemento.parentElement.parentElement.parentElement.parentElement.id;
    var lista = $("#" + idTabla).getGridParam('data');
    var contTipo = 0;
    for (var i in lista) {
        if (lista[i].idTipoPago == tipoPago) {
            contTipo++;
        }
    }
    if (contTipo >= 10) {
        console.log("HA EXCEDIDO EL LIMITE(10)");
    } else {
        var nuevoTipo = new Object();
        var descripcion;
        var label;
        var cadena;
        switch (tipoPago.toString()) {
            case TIPO_PAGO_RECIBO.CHEQUE:
                descripcion = 'CHEQUE';
                label = '<b>Cod. Cheque</b>';
                cadena = ("0" + tipoPago) + contTipo;
                break;
            case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
                label = '<b>Cod. Transferencia</b>';
                descripcion = 'TRANFERENCIA ELECTRONICA';
                cadena = ("0" + tipoPago) + contTipo;
                break;
            case TIPO_PAGO_RECIBO.TARJETA_VISA:
                label = '<b>Num. Operaci\xF3n</b>';
                descripcion = 'TARJETA VISA';
                cadena = ("" + tipoPago) + contTipo;
                break;
            case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
                label = '<b>Num. Operaci\xF3n</b>';
                descripcion = 'TARJETA MASTERCARD';
                cadena = ("" + tipoPago) + contTipo;
                break;
        }
        nuevoTipo.id = cadena;
        nuevoTipo.idTipoPago = tipoPago;
        nuevoTipo.descTipoPago = descripcion;
        nuevoTipo.label = label;
        nuevoTipo.monto = 0;
        lista.push(nuevoTipo);
        nuevoTipo.opcion = '<button class="btnPagoMixto" onclick="eliminarTipoPagoPM(\'' + nuevoTipo.id + '\', this);" title="Clic para eliminar" ><img src=\u0027imagenes/delete_icon.png\u0027/ width=\u002714px\u0027 height=\u002714px\u0027 ></button>';
        $("#" + idTabla).setDataJQrid(lista);
        $("#" + idTabla).trigger('reloadGrid');
        $(".btnPagoMixto").button();
    }
}

function eliminarTipoPagoPM(id, elemento) {
    var idTabla = elemento.parentElement.parentElement.parentElement.parentElement.id;
    $("#" + idTabla).jqGrid('delRowData', id);
    actualizarTotalPagoMixto("#" + idTabla);
    $(".btnPagoMixto").button();
}

function actualizarTotalPagoMixto(idTabla) {
    var lista = $(idTabla).getGridParam("data");
    var total = 0.00;
    var tipoPago;
    for (var i in lista) {
        tipoPago = lista[i];
        if (tipoPago.id.toString() !== P_TOT.toString()) {
            total += Number(tipoPago.monto);
        }
    }
    $(idTabla).setCell(P_TOT, 'monto', total);
}

function hayComponentesObligatoriosVaciosPagoMixto(idTabla) {
    var lista = $(idTabla).getGridParam("data");
    var tipoPago;
    for (var i in lista) {
        tipoPago = lista[i];
        if (tipoPago.id !== P_TOT && tipoPago.idTipoPago.toString() !== TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO && tipoPago.monto > 0 && !isNotVacio(tipoPago.detalle)) {
            return true;
        }
    }
    return false;
}

function confirmarTotalPagoMixto(divDialog, idTabla, idTxtImporteEntregado, divMensaje) {
    var totalPM = Number($(idTabla).getRowData(P_TOT).monto);
    if (totalPM > 0) {
        $(idTxtImporteEntregado).val(totalPM.toFixed(2));
        $(idTxtImporteEntregado).blur();
        adco(idTxtImporteEntregado, false);
        radco(idTxtImporteEntregado, true);
        $(divDialog).dialog("close");
    } else {
        setMensaje(divMensaje, 'EL TOTAL DEL PAGO MIXTO DEBE SER MAYOR A CERO', MSG.FRACASO);
    }
}

function obtenerDetallesPagoMixto(idTabla) {
    var lista = $(idTabla).getGridParam('data');
    var tipoPago;
    var detalles = [];
    for (var i in lista) {
        tipoPago = lista[i];
        if (tipoPago.id !== P_TOT && tipoPago.monto > 0) {
            detalles.push({
                idTipoPago: tipoPago.idTipoPago,
                monto: tipoPago.monto.toString(),
                detalle: tipoPago.detalle
            });
        }
    }
    return detalles;
}

function limpiarComponentesPagoMixto(idTabla, divMensaje) {
    var lista = $(idTabla).getGridParam('data');
    //Eliminamos los agregados
    lista.splice(6, (lista.length - 1));
    for (var i in lista) {
        lista[i].monto = 0.00;
        lista[i].detalle = '';
    }
    $(idTabla).jqGrid('setGridParam', {
        data: lista
    });
    $(idTabla).trigger('reloadGrid');
    setMensaje(divMensaje, 'INGRESE LOS MONTOS Y DETALLES DE CADA TIPO DE PAGO', MSG.INFO);
}

//funcion para modificar title de columna de los jqgrid 
function cambiarTitle(lista, nombreTabla, nombreIndice, nombreColumnaEditada, nombreCampodeLista) {
    for (var i = 0; i < lista.length; i++) {
        $("#" + nombreTabla + "").setCell(lista[i][nombreIndice], nombreColumnaEditada, lista[i][nombreColumnaEditada], null, {title: "" + lista[i][nombreCampodeLista]});
    }
}

function setToolTipTabla(nombreTabla, text) { // set title:false columns    
    var ids = $("#" + nombreTabla).jqGrid('getDataIDs');
    for (var i = 0; i < ids.length; i++) {
        var id = ids[i];
        var rowData = $("#" + nombreTabla).jqGrid('getRowData', id); //valores por fila
        $('#' + id, $("#" + nombreTabla)[0]).attr('title', text);
    }
}

function buscarDescripcionDeListaById(lista, id) {
    var idEncontrado = "";
    if (lista != null && lista != "" && lista != undefined && id != null && id != "" && id != undefined) {
        for (var i = 0; i < lista.length; i++) {
            if (Number(lista[i].id) == Number($.trim(id))) {
                idEncontrado = lista[i].descripcion;
            }
        }
    }
    return idEncontrado;
}
function buscarIdDeListaByDescripcion(lista, descripcion) {
    var idEncontrado = "";
    if (lista != null && lista != "" && lista != undefined && descripcion != null && descripcion != "" && descripcion != undefined) {
        for (var i = 0; i < lista.length; i++) {
            if (lista[i].descripcion == descripcion) {
                idEncontrado = lista[i].id;
                break;
            }
        }
    }
    return idEncontrado;
}
function quitarElementosDeListaById(lista, listaIds) {
    var lista_copia = lista.slice(0);
    for (var k = 0; k < listaIds.length; k++) {
        for (var i = 0; i < lista_copia.length; i++) {
            if (lista_copia[i].id == listaIds[k]) {
                lista_copia.splice(i, 1);
            }
        }
    }
    return lista_copia;
}

function convertirDiasACodigoFrecuencia(cantidadDias) {
    var codFrecuencia = -1;
    if (cantidadDias != "" && cantidadDias != null && cantidadDias != undefined) {
        switch ($.trim(cantidadDias)) {
            case '1':
                codFrecuencia = 1;
                break;
            case '7':
                codFrecuencia = 2;
                break;
            case '15':
                codFrecuencia = 3;
                break;
            case '30':
                codFrecuencia = 4;
                break;
            case '60':
                codFrecuencia = 5;
                break;
            case '90':
                codFrecuencia = 6;
                break;
            case '180':
                codFrecuencia = 7;
                break;
            case '365':
                codFrecuencia = 8;
                break;
            default :
                codFrecuencia = -1;
                break;
        }
    }
    return codFrecuencia;
}
function recortarTexto(texto, cantidad) {
    if (texto.length <= cantidad) {
        return texto;
    } else {
        return texto.substring(0, cantidad) + "...";
    }
}

function calcularCantidadDias(fechaMenor, fechaMayor) {
    var aFecha1 = fechaMenor.split('/');
    var aFecha2 = fechaMayor.split('/');
    var fFecha1 = Date.UTC(aFecha1[2], aFecha1[1] - 1, aFecha1[0]);
    var fFecha2 = Date.UTC(aFecha2[2], aFecha2[1] - 1, aFecha2[0]);
    var dif = fFecha2 - fFecha1;
    var dias = Math.floor(dif / (1000 * 60 * 60 * 24));
    return dias;
}

function campoTieneLongitudCorrectaCampo(campo) {
    var longitud = $(campo).attr("maxlength");
    return ($(campo).val().length.toString() === longitud);
}

function cerrarDialogNotificacion(elemento) {
    $(elemento).parent().parent().dialog('destroy').remove();
}

function cargarNotificacionesSISGECO() {
    var data = new Object();
    ajaxGeneral("buscarNotificacionesSisgeco.htm", data, function () {
        $("#div-notificaciones").html("");
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var notificaciones = JSON.parse(data);
            var h = 0;
            for (var i in notificaciones) {//creamos
                $("#div-notificaciones").append("<div id='div_notificacion_" + i + "' title='NOTIFICACI&Oacute;N SISGECO' class='notificacion'><p><strong>" + notificaciones[i].titulo + "</strong> | " + notificaciones[i].descripcion + "<br><center><button class='btnNotificacionSisgeco' onclick='cerrarDialogNotificacion(this);' >ACEPTAR</button></center></p></div>");
                $("#div_notificacion_" + i).dialog({position: "right bottom", height: 132, width: 270, hide: "clip", close: function ()
                    {
                        $(this).dialog('destroy').remove();
                    }});
            }
            var h2 = 140;
            for (var i in notificaciones) {//ubicamos
                var top = $("#div_notificacion_" + i).parent().position().top;
                if (top - h > 0) {
                    $("#div_notificacion_" + i).parent().css({top: top - h, left: $("#div_notificacion_" + i).parent().position().left, position: "absolute", display: "none"});
                    $("#div_notificacion_" + i).parent().fadeIn("slow");
                } else {
                    $("#div_notificacion_" + i).parent().css({top: top + h2, left: $("#div_notificacion_" + i).parent().position().left, position: "absolute", display: "none"});
                    $("#div_notificacion_" + i).parent().fadeIn("slow");
                    h2 = h2 + 140;
                }
                h = h + 140;
            }
            $(".btnNotificacionSisgeco").button();
            estilizaBoton(".btnNotificacionSisgeco", BTN.ACEPTAR);
        }, function (msg) {
        }, function (msg) {
        });
    }, function () {
    }, function () {
    });

}

//METODOS GENERALIZADOS PARA REGISTRAR FACTBILIDAD Y SIMULAR PRESUPUESTO

function crearTablaTipoPavimento(tabla) {

    var c = ['Tipo de pavimento', 'M2', 'Tipo de pavimento', 'M2'];
    var cm = [{
            name: 'tipoPavimentoAgua',
            index: 'tipoPavimentoAgua',
            width: 6,
            sortable: false,
            align: 'center'
        }, {
            name: 'm2agua',
            index: 'm2agua',
            width: 1,
            sortable: false,
            align: 'center'
        }, {
            name: 'tipoPavimentoDesague',
            index: 'tipoPavimentoDesague',
            width: 6,
            sortable: false,
            align: 'center'
        }, {
            name: 'm2desague',
            index: 'm2desague',
            sortable: false,
            width: 1,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 500,
        //caption: 'Tipo de Pavimento',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        //rowList: [10,15,20], 
        viewrecords: true,
        viewGrid: true,
        hidegrid: false
                //pager: pie
    });

    insertarColumnaGrupoHeader(tabla, creaArrayGroupHeader(["tipoPavimentoAgua", 2, "AGUA POTABLE"]));
    insertarColumnaGrupoHeader(tabla, creaArrayGroupHeader(["tipoPavimentoDesague", 2, "ALCANTARILLADO"]));
}

function crearTablaTipoTerreno(tabla) {
    var c = ['Tipo de Terreno', 'l(m)', 'a(m)', 'h(m)', 'Tipo de Terreno', 'l(m)', 'a(m)', 'h(m)'];
    var cm = [{
            name: 'tipoTerrenoAgua',
            index: 'tipoTerrenoAgua',
            width: 3,
            sortable: false,
            align: 'center'
        }, {
            name: 'l(m)agua',
            index: 'l(m)agua',
            width: 1,
            sortable: false,
            align: 'center'
        }, {
            name: 'a(m)agua',
            index: 'a(m)agua',
            width: 1,
            sortable: false,
            align: 'center'
        }, {
            name: 'h(m)agua',
            index: 'h(m)agua',
            width: 1,
            sortable: false,
            align: 'center'
        }, {
            name: 'tipoTerrenoDesague',
            index: 'tipoTerrenoAgua',
            width: 3,
            sortable: false,
            align: 'center'
        }, {
            name: 'l(m)desague',
            index: 'l(m)desague',
            width: 1,
            sortable: false,
            align: 'center'
        }, {
            name: 'a(m)desague',
            index: 'a(m)desague',
            width: 1,
            sortable: false,
            align: 'center'
        }, {
            name: 'h(m)desague',
            index: 'h(m)desague',
            width: 1,
            sortable: false,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 500,
        //caption: 'Tipo de Pavimento',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        viewrecords: true,
        viewGrid: true,
        hidegrid: false
    });
}

function crearTablaMovimientoTierras(tabla) {
    var c = ['Movimiento de Tierras', 'M3', 'Movimiento de Tierras', 'M3'];
    var cm = [{
            name: 'movimientoTierraAgua',
            index: 'movimientoTierraAgua',
            width: 6,
            sortable: false,
            align: 'center'
        }, {
            name: 'm2agua',
            index: 'm2agua',
            width: 1,
            sortable: false,
            align: 'center'
        }, {
            name: 'movimientoTierraDesague',
            index: 'movimientoTierraDesague',
            width: 6,
            sortable: false,
            align: 'center'
        }, {
            name: 'm2desague',
            index: 'm2desague',
            width: 1,
            sortable: false,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 500,
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        viewrecords: true,
        viewGrid: true,
        hidegrid: false
    });
}

function habilitarAguaTipoTerreno(idTipoTerreno, txtDatosTecnicosAguaTipoTerrenoNormal, txtDatosTecnicosAguaTipoTerrenoRocoso, txtDatosTecnicosAguaTipoTerrenoSemiRocoso, txtAguaMovimientoTierra) {
    //txtDatosTecnicosAguaTipoTerrenoNormal = ".txtDatosTecnicosAguaTipoTerrenoNormal"
    //txtDatosTecnicosAguaTipoTerrenoRocoso = ".txtDatosTecnicosAguaTipoTerrenoRocoso"
    //txtDatosTecnicosAguaTipoTerrenoSemiRocoso = ".txtDatosTecnicosAguaTipoTerrenoSemiRocoso"
    //txtAguaMovimientoTierra = ".txtAguaMovimientoTierraRF_Cat"
    $(txtDatosTecnicosAguaTipoTerrenoNormal).hide();
    $(txtDatosTecnicosAguaTipoTerrenoRocoso).hide();
    $(txtDatosTecnicosAguaTipoTerrenoSemiRocoso).hide();
    $(txtAguaMovimientoTierra).val("");
    switch (idTipoTerreno) {
        case TIPO_TERRENO.TERRENO_NORMAL:
            $(txtDatosTecnicosAguaTipoTerrenoNormal).show();
            $(txtDatosTecnicosAguaTipoTerrenoRocoso).val("");
            $(txtDatosTecnicosAguaTipoTerrenoSemiRocoso).val("");
            break;
        case TIPO_TERRENO.TERRENO_SEMIROCOSO:
            $(txtDatosTecnicosAguaTipoTerrenoSemiRocoso).show();
            $(txtDatosTecnicosAguaTipoTerrenoNormal).val("");
            $(txtDatosTecnicosAguaTipoTerrenoRocoso).val("");
            break;
        case TIPO_TERRENO.TERRENO_ROCOSO:
            $(txtDatosTecnicosAguaTipoTerrenoRocoso).show();
            $(txtDatosTecnicosAguaTipoTerrenoNormal).val("");
            $(txtDatosTecnicosAguaTipoTerrenoSemiRocoso).val("");
            break;
    }
}
function habilitarDesagueTipoTerreno(idTipoTerreno, txtDatosTecnicosDesagueTipoTerrenoNormal, txtDatosTecnicosDesagueTipoTerrenoRocoso, txtDatosTecnicosDesagueTipoTerrenoSemiRocoso, txtDesagueMovimientoTierra) {
    //txtDatosTecnicosDesagueTipoTerrenoNormal = ".txtDatosTecnicosDesagueTipoTerrenoNormal"
    //txtDatosTecnicosDesagueTipoTerrenoRocoso = ".txtDatosTecnicosDesagueTipoTerrenoRocoso"
    //txtDatosTecnicosDesagueTipoTerrenoSemiRocoso = ".txtDatosTecnicosDesagueTipoTerrenoSemiRocoso"
    //txtDesagueMovimientoTierra = ".txtDesagueMovimientoTierraRF_Cat"
    $(txtDatosTecnicosDesagueTipoTerrenoNormal).hide();
    $(txtDatosTecnicosDesagueTipoTerrenoRocoso).hide();
    $(txtDatosTecnicosDesagueTipoTerrenoSemiRocoso).hide();
    $(txtDesagueMovimientoTierra).val("");
    switch (idTipoTerreno) {
        case TIPO_TERRENO.TERRENO_NORMAL:
            $(txtDatosTecnicosDesagueTipoTerrenoNormal).show();
            $(txtDatosTecnicosDesagueTipoTerrenoRocoso).val("");
            $(txtDatosTecnicosDesagueTipoTerrenoSemiRocoso).val("");
            break;
        case TIPO_TERRENO.TERRENO_SEMIROCOSO:
            $(txtDatosTecnicosDesagueTipoTerrenoSemiRocoso).show();
            $(txtDatosTecnicosDesagueTipoTerrenoNormal).val("");
            $(txtDatosTecnicosDesagueTipoTerrenoRocoso).val("");
            break;
        case TIPO_TERRENO.TERRENO_ROCOSO:
            $(txtDatosTecnicosDesagueTipoTerrenoRocoso).show();
            $(txtDatosTecnicosDesagueTipoTerrenoNormal).val("");
            $(txtDatosTecnicosDesagueTipoTerrenoSemiRocoso).val("");
            break;
    }
}

function lpad(n, width, z) {
    z = z || '0';
    n = n + '';
    return n.length >= width ? n : new Array(width - n.length + 1).join(z) + n;
}

function crearTablaSuministrosAceptados(tabla, pie) {
//    var tabla = "#tablaGPCMARCHIVO_Cob";
//    var pie = "#ptablaGPCMARCHIVO_Cob";
    var c = ['ID', 'Suministro', 'Cod. Catastral', 'Cliente', 'Direcci\xF3n', '<img src=\u0027imagenes/delete_icon.png\u0027/>'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            width: 2,
            sorttype: "int",
            align: 'center',
            hidden: true
        },
        {
            name: 'numInscripcion',
            index: 'numInscripcion',
            width: 2,
            sorttype: "int",
            align: 'center'
        },
        {
            name: 'codigoCatastral',
            index: 'codigoCatastral',
            width: 3
        },
        {
            name: 'nombreCliente',
            index: 'nombreCliente',
            width: 10
        },
        {
            name: 'direccionPredio',
            index: 'direccionPredio',
            width: 10
        },
        {
            name: 'btnEliminar',
            index: 'btnEliminar',
            width: 2,
            align: 'center'
        }
    ];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 750,
        caption: 'SUMINISTROS CARGADOS A PARTIR DE ARCHIVO',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [5, 10],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        pager: pie,
        rownumbers: true
    });
    $(tabla).navGrid(pie, {
        search: true,
        edit: false,
        add: false,
        del: false,
        searchtext: "Buscar"
    });
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
}

function crearTablaSuministrosInconsistentes(tabla, pie) {
    //var tabla = "#tablaInconsistenciasGPCMARCHIVO_Cob";
    //var pie = "#ptablaInconsistenciasGPCMARCHIVO_Cob";
    var c = ['Num Suministro', 'Inconsistencia'];
    var cm = [
        {
            name: 'numInscripcion',
            index: 'numInscripcion',
            width: 2, sorttype: "int",
            align: 'center'
        }, {
            name: 'inconsistencia',
            index: 'inconsistencia',
            width: 10,
            align: 'left'
        }
    ];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        caption: 'SUMINISTROS CON INCONSISTENCIAS',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        pager: pie,
        rownumbers: true
    });
    $(tabla).navGrid(pie, {
        search: true,
        edit: false,
        add: false,
        del: false,
        searchtext: "Buscar"
    });
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
}
function crearTablaSuministrosConMalFormato(tabla, pie) {
//    var tabla = "#tablaFormatoGPCMARCHIVO_Cob";
//    var pie = "#ptablaFormatoGPCMARCHIVO_Cob";       
    var c = ['Fila', 'Columna', 'Contenido', 'Debe ser'];
    var cm = [{
            name: 'fila',
            index: 'fila',
            width: 1,
            key: true,
            align: 'center'
        }, {
            name: 'columna',
            index: 'columna',
            width: 2,
            key: true,
            align: 'center'
        }, {
            name: 'contenido',
            index: 'contenido',
            width: 5,
            align: 'center'
        }, {
            name: 'debeser',
            index: 'debeser',
            width: 2,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 450,
        caption: 'SUMINISTROS CON MAL FORMATO',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        pager: pie,
        rownumbers: true
    });
    $(tabla).navGrid(pie, {
        search: true,
        edit: false,
        add: false,
        del: false,
        searchtext: "Buscar"
    });
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
}

function campoRegExp(idCampo, cadenaExpReg) {
    var er = new RegExp(cadenaExpReg, "i");
    var valor = $.trim($(idCampo).val());
    return er.test(valor);
}

function verificarExpresionOnKeyUp(idCampo, cadenaExpReg) {
    var er = new RegExp(cadenaExpReg, "i");
    var valor = $.trim($(idCampo).val());
    if (!er.test(valor)) {
        $(idCampo).val(valor.substring(0, (valor.length - 1)));
    } else {
        $(idCampo).val(valor.toUpperCase());
    }
}

function calcularTipoPagoRecaudadorElectronico(valor, txtIdTipoPago, txtDescTipoPago) {
    switch (valor) {
        case '00000018':
            asignarValorAC(txtIdTipoPago, txtDescTipoPago, '');
            break;
        case '00000020':
        case '00000021':
            asignarValorAC(txtIdTipoPago, txtDescTipoPago, 13);
            break;
        case '00000022':
            asignarValorAC(txtIdTipoPago, txtDescTipoPago, 17);
            break;
        case '00000024':
            asignarValorAC(txtIdTipoPago, txtDescTipoPago, 18);
            break;
        case '00000025':
            asignarValorAC(txtIdTipoPago, txtDescTipoPago, 19);
            break;
        case '00000026':
            asignarValorAC(txtIdTipoPago, txtDescTipoPago, 20);
            break;
        case '00000027':
            asignarValorAC(txtIdTipoPago, txtDescTipoPago, 21);
            break;    
        default :
            asignarValorAC(txtIdTipoPago, txtDescTipoPago, '');
    }
    $(txtIdTipoPago).attr("disabled", valor != '00000018');

}

function bajarPantallaParaDetalle(nombreTabla){
    var filas=(jQuery(nombreTabla).jqGrid('getGridParam', 'reccount')==0)?1:jQuery(nombreTabla).jqGrid('getGridParam', 'reccount');
    var pix=filas*60;
    $('html,body').animate({
        scrollTop:pix+'px'
    }, 100);
}
