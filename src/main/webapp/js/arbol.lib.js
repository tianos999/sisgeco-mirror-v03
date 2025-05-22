/*
 *@Autor CMOP
 * convierte un div en arbol, requiere:
 * @elemento = El id del div que se convertira en arbol
 * @datos = Un Array de datos, con el formato {id,nombre,padre}
 * @rezagados = un valor booleano que indica si se deben dibujar aquellos items que no encontraron estructura en el arbol
 * controlOut y controOutMax, sirve para controlar que si no existe un padre requerido por algun item, solo se intente
 * buscar un numero limitado de veces, ya que es un metodo recursivo el que se utiliza en la busqueda.
 */
function crearArbol(elemento, datos, rezagados) {
    var arbol_padre = elemento, totales = datos.length, contador = 0, divtemp = "", padreTemporal, controlOut = 0, controOutMax = 100;
    $(arbol_padre).hide();
    $(arbol_padre).css("text-align","left");
    $(arbol_padre).css("padding-top","10px");
    /*
     * Primero se crean todos los nodos que no tienen padre
     */
    for (var ii in datos) {
        if (datos[ii].padre === -1) {
            divtemp = '<div id=\'div_' + datos[ii].id + '\' class=\'noseleccionable normal\'>' + '<input type=\'checkbox\' id=\'check_' + datos[ii].id + '\'>' + datos[ii].nombre + '</div>';
            $(divtemp).appendTo(arbol_padre);
            datos[ii].dibujado = true;
            contador++;
        }
    }
    /*
     * Luego se crean los Hijos
     */
    while (contador < totales && controlOut < controOutMax) {
        for (var i in datos) {
            if (!(datos[i].dibujado || false)) {
                divtemp = '<div id=\'div_' + datos[i].id + '\' class=\'noseleccionable normal\'>' + '<input type=\'checkbox\' id=\'check_' + datos[i].id + '\'>' + datos[i].nombre + '</div>';
                padreTemporal = "#" + 'div_' + datos[i].padre;
                if ($(padreTemporal).length > 0) {
                    $(padreTemporal).addClass("minimizable");
                    $(divtemp).appendTo(padreTemporal);
                    $(padreTemporal).attr("estado", "maximizado");
                    datos[i].dibujado = true;
                    contador++;
                }
            }
        }
        controlOut++;
    }
    /*
     * Si por alguna razon quedaran items sin dibujar, estos se agregaran al arbol principal
     */
    if (rezagados) {
        for (var iii in datos) {
            if (!(datos[iii].dibujado || false)) {
                divtemp = '<div id=\'div_' + datos[iii].id + '\' class=\'noseleccionable normal\'>' + '<input type=\'checkbox\' id=\'check_' + datos[iii].id + '\'>' + datos[iii].nombre + '</div>';
                $(divtemp).appendTo(arbol_padre);
                datos[iii].dibujado = true;
                contador++;
            }
        }
    }
    $(arbol_padre + " input[type=checkbox]").click(function(event) {
        click_marcar_desmarcar(this, event);
    });
    $(arbol_padre+" div").each(function(indice, valor) {
        var margenPadre = $(valor).parent().css("margin-left");
        margenPadre = parseInt(margenPadre.substring(0, margenPadre.length - 2)) + 2;
        $(valor).css("margin-left", margenPadre + "px");
        $(valor).css("margin-top", "-5px");
        $(valor).click(function(event) {
            if ($(valor).attr("estado") === "maximizado") {
                $(valor).children("div").each(function(indice2, valor2) {
                    $(valor2).hide();
                });
                $(valor).attr("estado", "minimizado");
                $(valor).removeClass("minimizable");
                $(valor).addClass("maximizable");
            } else if ($(valor).attr("estado") === "minimizado") {
                $(valor).children("div").each(function(indice2, valor2) {
                    $(valor2).show();
                });
                $(valor).attr("estado", "maximizado");
                $(valor).removeClass("maximizable");
                $(valor).addClass("minimizable");
            }
            event.stopPropagation();
        });
    });
    $(arbol_padre).fadeIn();
}
function click_marcar_desmarcar(elementoCheck, event, flag_nuevo_estado, flag_recursivo) {
    var nuevoEstado = false;
    var recursivo = flag_recursivo || false;
    if (flag_nuevo_estado !== undefined && flag_nuevo_estado !== null) {
        nuevoEstado = flag_nuevo_estado;
    } else {
        nuevoEstado = $(elementoCheck).is(":checked");
    }
    var hermanos = $(buscarHermanosDiv($(elementoCheck).parent()));
    var hijos = buscarHijosDiv($(elementoCheck).parent());
    var hermanosMarcados = buscarMarcados(hermanos);
    var padresCheck = buscarPadresCheck(elementoCheck);

    if (hijos.length > 0 && !recursivo) {
        event.stopPropagation();
        event.preventDefault();
    } else {
        if (nuevoEstado === true) {
            $(padresCheck).each(function(indice, elementoNuevo) {
                $(elementoNuevo).attr("checked", true);
            });
        } else {
            $(elementoCheck).attr("checked", false);
            if (hermanosMarcados.length === 0) {
                if (padresCheck.length > 0) {
                    click_marcar_desmarcar(padresCheck[0], null, nuevoEstado, true);
                }
            }
        }
    }
}
function buscarHermanosDiv(elemento) {
    var padreDiv = $(elemento).parent();
    var padreDivHijos = padreDiv.children("div");
    var padreDivHijosExcluyendo = padreDivHijos.not($(elemento));
    return padreDivHijosExcluyendo;
}
function buscarHijosDiv(elemento) {
    return $(elemento).children("div").not($(elemento));
}
function buscarPadresCheck(elemento) {
    var rpta = new Array();
    var padres = $(elemento).parentsUntil("#arbol", "div").not($(elemento).parent());
    for (var i = 0; i < padres.length; i++) {
        rpta.push($(padres[i]).children().first());
    }
    return rpta;
}
function buscarMarcados(elementos) {
    var rpta = new Array();
    $(elementos).each(function(indice, elemento) {
        var primerHijo = $(elemento).children().first();
        if ($(primerHijo).is(":checked")) {
            rpta.push(elemento);
        }
    });
    return rpta;
}
function devolverTodosMarcados(div_arbol) {
    var temp = $(div_arbol + " input:checkbox:checked");
    var rpta = new Array(), id = "";
    for (var i = 0; i < temp.length; i++) {
        id = $(temp[i]).attr("id");
        id = id.substring(6);
        rpta.push(id);
    }
    return rpta;
}

function marcarSeleccionado(rol) {
    var id = "#check_" + rol;
    if ($(id).length > 0) {
        var hijo = buscarHijosDiv($(id).parent());
        if (hijo.length === 0) {
            $(id).attr("checked", true);
            click_marcar_desmarcar($(id), null, true, null);
        }
    }
}
function desmarcarSeleccionado(rol){
    var id = "#check_" + rol;
    if ($(id).length > 0) {
        var hijo = buscarHijosDiv($(id).parent());
        if (hijo.length === 0) {
            $(id).attr("checked", true);
            click_marcar_desmarcar($(id), null, false, null);
        }
    }
}