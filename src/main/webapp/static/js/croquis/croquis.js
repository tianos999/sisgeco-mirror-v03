var c = new Object();//Croquis
c.o = new Object();//Objetos
c.o.p = ["predio"];
c.o.pr = ["predioref"];
c.o.td = ["tdesa"];
c.o.ta = ["tagua"];
c.o.t = ["texto"];
c.o.d = ["distancia"];
c.sep = '<div style="display:inline-block;width:10px;"></div>';

function fn_ver_png(id_div_croquis, id_div_salida, id_urld, visualizar) {
    var cambio, cambiados = new Array(), destino = "#" + id_div_salida;
    $("#" + id_div_croquis).find(".textAreaNR").each(function (i, v) {
        cambio = new Object();
        cambio.css = "transform";
        cambio.valcss = "";
        cambio.idjq = $(v);
        $(v).css(cambio.css, $(v).parent().parent().css(cambio.css));
        cambiados.push(cambio);
        cambio = new Object();
        cambio.css = "transform-origin";
        cambio.valcss = "";
        cambio.idjq = $(v);
        $(v).css(cambio.css, $(v).parent().parent().css(cambio.css));
        cambiados.push(cambio);

        cambio = new Object();
        cambio.css = "transform";
        cambio.valcss = $(v).parent().parent().css(cambio.css);
        cambio.idjq = $(v).parent().parent();
        $(v).parent().parent().css(cambio.css, "");
        cambiados.push(cambio);
        cambio = new Object();
        cambio.css = "transform-origin";
        cambio.valcss = $(v).parent().parent().css(cambio.css);
        cambio.idjq = $(v).parent().parent();
        $(v).parent().parent().css(cambio.css, "");
        cambiados.push(cambio);
    });
    $("#" + id_div_croquis).find(".distancia_textarea").each(function (i, v) {
        cambio = new Object();
        cambio.css = "transform";
        cambio.valcss = "";
        cambio.idjq = $(v);
        $(v).css(cambio.css, $(v).parent().parent().css(cambio.css));
        cambiados.push(cambio);
        cambio = new Object();
        cambio.css = "transform-origin";
        cambio.valcss = "";
        cambio.idjq = $(v);
        $(v).css(cambio.css, $(v).parent().parent().css(cambio.css));
        cambiados.push(cambio);
    });

    html2canvas($("#" + id_div_croquis), {
        onrendered: function (canvas) {
            for (var i in cambiados) {
                cambiados[i].idjq.css(cambiados[i].css, cambiados[i].valcss);
            }
            var url = canvas.toDataURL("image/png");
            var urld = url.substring("data:image/png;base64,".length);
            $("#" + id_urld).val(url);
            $(destino).html(urld);
            if (visualizar) {
                var w = window.open(url);
            }
        }
    });
    fijarScroll();
}

function fn_crear(objeto, id_div_croquis, id_div_mensaje, croquismd) {
    var n = new Object(), njq;
    if (objeto === c.o.p[0]) {
        if (!fn_existe_predio(id_div_croquis)) {
            n.id04 = "img_croquis_casa_element_" + Math.floor(Math.random() * 100000);
            n.html += '<img id = "' + n.id04 + '" class="objetocroquis predio" src = "resources/imagenes/croquis/casa.png" />';
            fn_muestra_nuevo_elemento(n.html, n.id04, id_div_croquis);
            fn_div_croquis_casa(n, croquismd);
            mensaje_croquis("Predio creado Correctamente", id_div_mensaje);
        } else {
            mensaje_croquis("Ya existe el Predio dentro del Croquis", id_div_mensaje, 2);
        }
    } else if (objeto === c.o.pr[0]) {
        n.id04 = "img_croquis_casaref_element_" + Math.floor(Math.random() * 100000);
        n.html += '<img id = "' + n.id04 + '" class="objetocroquis predioref" src = "resources/imagenes/croquis/predioref.png" />';
        fn_muestra_nuevo_elemento(n.html, n.id04, id_div_croquis);
        fn_div_croquis_casa(n, croquismd);
        mensaje_croquis("Predio de Referencia creado correctamente", id_div_mensaje);
    } else if (objeto === c.o.td[0]) {
        n.id01 = "div_croquis_tubo_desague_drag" + Math.floor(Math.random() * 100000);
        n.id02 = "div_croquis_tubo_desague_resize" + Math.floor(Math.random() * 100000);
        n.id03 = "div_croquis_tubo_desague_element" + Math.floor(Math.random() * 100000);
        n.html = '<div id="' + n.id01 + '" class="objetocroquis tdesa">';
        //        n.html += '<div id = "' + n.id02 + '" >';
        n.html += '<img id = "' + n.id03 + '" src = "resources/imagenes/croquis/tubo_desague.png" width = "120" height = "15" / >';
        //        n.html += '</div>';
        n.html += '</div>';
        fn_muestra_nuevo_elemento(n.html, n.id01, id_div_croquis);
        fn_div_croquis_tubo_desague(n, croquismd);
        mensaje_croquis("Tuberia Desague creada correctamente", id_div_mensaje);
    } else if (objeto === c.o.ta[0]) {
        n.id01 = "div_croquis_tubo_agua_drag" + Math.floor(Math.random() * 100000);
        n.id02 = "div_croquis_tubo_agua_resize" + Math.floor(Math.random() * 100000);
        n.id03 = "div_croquis_tubo_agua_element" + Math.floor(Math.random() * 100000);
        n.html = '<div id="' + n.id01 + '" class="objetocroquis tagua">';
        //        n.html += '<div id = "' + n.id02 + '" >';
        n.html += '<img id = "' + n.id03 + '" src = "resources/imagenes/croquis/tubo_agua.png" width = "120" height = "15" / >';
        //        n.html += '</div>';
        n.html += '</div>';
        fn_muestra_nuevo_elemento(n.html, n.id01, id_div_croquis);
        fn_div_croquis_tubo_agua(n, croquismd);
        mensaje_croquis("Tuberia Agua creada correctamente", id_div_mensaje);
    } else if (objeto === c.o.t[0]) {
        n.id01 = "div_croquis_anotacion_drag" + Math.floor(Math.random() * 100000);
        n.id02 = "div_croquis_anotacion_resize" + Math.floor(Math.random() * 100000);
        n.id03 = "txt_croquis_anotacion_element" + Math.floor(Math.random() * 100000);
        n.id04 = "img_croquis_rotacion" + Math.floor(Math.random() * 100000);
        n.html = '<div id="' + n.id01 + '" class="objetocroquis texto">';
        n.html += '<div id = "' + n.id02 + '" >';
        n.html += '<div>';
        n.html += '<textarea id = "' + n.id03 + '" class="textAreaNR" placeholder="Ref." cols="10" rows="1" style="width: 100%;height: 17px;"></textarea>';
        n.html += '<div style="margin-top:0px;" class="menurg">';
        n.html += '<img class="nada" src="resources/imagenes/croquis/mover16x16.png" style="cursor: pointer" />';
        n.html += c.sep;
        n.html += '<img id="' + n.id04 + '" src="resources/imagenes/croquis/rotarizq16x15.png" style="cursor: pointer" />';
        n.html += '</div>';
        n.html += '</div>';
        n.html += '</div>';
        fn_muestra_nuevo_elemento(n.html, n.id01, id_div_croquis);
        fn_div_croquis_cuadro_texto(n, croquismd);
        fn_rotable_simple_click(n.id04, $("#" + n.id03).parent().parent().attr("id"));
        mensaje_croquis("Cuadro de Texto creado correctamente", id_div_mensaje);
        $("#" + n.id03).bind("focus", function (event) {
            $("#" + n.id03).parent().find(".menurg").css("opacity", "1");
        });
        $("#" + n.id03).bind("blur", function (event) {
            $("#" + n.id03).parent().find(".menurg").css("opacity", "0");
        });
        $("#" + n.id03).focus();
    } else if (objeto === c.o.d[0]) {
        n.id01 = "div_croquis_distancia_drag" + Math.floor(Math.random() * 100000);
        n.id02 = "div_croquis_distancia_resize" + Math.floor(Math.random() * 100000);
        n.id03 = "txt_croquis_distancia_element" + Math.floor(Math.random() * 100000);
        n.id04 = "img_croquis_rotacion" + Math.floor(Math.random() * 100000);
        n.html = '<div id="' + n.id01 + '" class="objetocroquis distancia">';
        n.html += '<div id = "' + n.id02 + '" class="distancia_flecha">';
        n.html += '<div class="txt_croquis_distancia_element_padre">';
        n.html += '<textarea id = "' + n.id03 + '" class="distancia_textarea" placeholder="XXX m" /></textarea>';
        n.html += '<div style="margin-top:0px;" class="menurg">';
        n.html += '<img src="resources/imagenes/croquis/mover16x16.png" style="cursor: pointer" />';
        n.html += c.sep;
        n.html += '<img id="' + n.id04 + '" src="resources/imagenes/croquis/rotarizq16x15.png" style="cursor: pointer" />';
        n.html += '</div>';
        n.html += '</div>';
        n.html += '</div>';
        fn_muestra_nuevo_elemento(n.html, n.id01, id_div_croquis);
        fn_div_croquis_distancia(n, croquismd);
        fn_rotable_simple_click(n.id04, $("#" + n.id03).parent().parent().attr("id"));
        mensaje_croquis("Distancia creada correctamente", id_div_mensaje);
    }
}
function fn_muestra_nuevo_elemento(html, id, id_div_croquis) {
    var njq = $(html);
    njq.css("display", "none");
    njq.css("position", "absolute");
    njq.appendTo($("#" + id_div_croquis));
    $("#" + id).css("top", (100 + Math.floor(Math.random() * 100)) + "px");
    $("#" + id).css("left", (100 + Math.floor(Math.random() * 100)) + "px");
    njq.show(500);
}
function fn_rotable_simple_click(source, destino) {
    destino = destino || source;
    $("#" + source).click(function (event) {
        var ang = parseInt($("#" + destino).attr("angulo") || 0) - 90;
        ang = (ang === -360) ? 0 : ang;
        $("#" + destino).rotate(ang);
        //        var ancho = $("#" + destino).css("width"), alto = $("#" + destino).css("height");
        if (ang === -90 || ang === -270) {
            $("#" + destino).find("textarea").each(function (i, v) {
                $(v).css("cursor", "vertical-text");
                $(v).focus();
            });
        } else {
            $("#" + destino).find("textarea").each(function (i, v) {
                $(v).css("cursor", "auto");
                $(v).focus();
            });
        }
        $("#" + destino).attr("angulo", ang);
    });
}
function fn_rotable_complex_click(source, destino, croquismd) {
    destino = destino || source;
    $("#" + source).click(function (event) {
        var ang = parseInt($("#" + destino).attr("angulo") || 0) + 90, ov = new Object(), njq;
        ang = (ang === 180) ? 0 : ang;
        $("#" + destino).attr("angulo", ang);
        ov.imagen = $("#" + destino).find("img");
        ov.padre = ov.imagen.parent();
        ov.abuelo = ov.padre.parent();
        ov.id = ov.imagen.attr("id");
        ov.ancho = $(ov.imagen).css("width");
        ov.alto = $(ov.imagen).css("height");
        ov.nimagen = $(ov.imagen).attr("src");
        if (ang === 90) {
            ov.nimagen = ov.nimagen.substring(0, ov.nimagen.indexOf(".png")) + "v.png";
            ov.handles = 'n,s';
        } else {
            ov.nimagen = ov.nimagen.substring(0, ov.nimagen.indexOf("v.png")) + ".png";
            ov.handles = 'w,e';
        }
        ov.nimagehtml = '<img src="' + ov.nimagen + '" id="' + ov.id + '" />';
        ov.abuelo.html("");
        ov.abuelo.css("width", ov.alto).css("height", ov.ancho);
        njq = $(ov.nimagehtml).appendTo(ov.abuelo);
        fn_eliminar_croquis(njq, croquismd);
        njq.css("width", ov.alto).css("height", ov.ancho);
        $("#" + ov.id).resizable({
            aspectRatio: false,
            handles: ov.handles
        });
    });
}
function fn_div_croquis_casa(ids, croquismd) {
    $("#" + ids.id04).draggable();
    fn_eliminar_croquis("#" + ids.id04, croquismd);
    fn_rotable_simple_click(ids.id04);
}
function fn_div_croquis_tubo_desague(ids, croquismd) {
    $("#" + ids.id03).resizable({
        aspectRatio: false,
        handles: 'e,w'
    });
    $("#" + ids.id01).draggable();
    fn_rotable_complex_click(ids.id01, ids.id01, croquismd);
    fn_eliminar_croquis("#" + ids.id03, croquismd);
}
function fn_div_croquis_tubo_agua(ids, croquismd) {
    $("#" + ids.id03).resizable({
        aspectRatio: false,
        handles: 'e,w'
    });
    $("#" + ids.id01).draggable();
    fn_rotable_complex_click(ids.id01, ids.id01, croquismd);
    fn_eliminar_croquis("#" + ids.id03, croquismd);
}
function fn_div_croquis_cuadro_texto(ids, croquismd) {
    $("#" + ids.id02).resizable({
        aspectRatio: false,
        handles: 'e,w'
    });
    $("#" + ids.id01).draggable();
    //    $("#" + ids.id03).autosize();
    fn_eliminar_croquis("#" + ids.id03, croquismd);
}
function fn_div_croquis_distancia(ids, croquismd) {
    $("#" + ids.id02).resizable({
        aspectRatio: false,
        handles: 'e,w'
    });
    $("#" + ids.id01).draggable();
    fn_eliminar_croquis("#" + ids.id03, croquismd);
}
function fn_existe_predio(id_div_croquis) {
    return $("#" + id_div_croquis + " .predio").length === 1;
}
function mensaje_croquis(mensaje, id_div_mensaje, tipo) {
    tipo = tipo || 3;
    switch (tipo) {
        case 1:
        {
            tipo = "red";
            break;
        }
        case 2:
        {
            tipo = "green";
            break;
        }
        case 3:
        {
            tipo = "blue";
            break;
        }
    }
    $("#" + id_div_mensaje).css("color", tipo);
    $("#" + id_div_mensaje).html(mensaje);
}
function fn_eliminar_croquis(o, croquismd) {
    $(o).contextMenu(croquismd, {
        menuStyle: {
            "border-radius": '5px 5px 5px 5px',
            "background-color": "rgb(238, 238, 238)",
            "width": '100px'
        },
        itemStyle: {
            font: "Monospace",
            "font-size": "13px",
            border: 'none',
            padding: '1px'
        },
        itemHoverStyle: {
            color: '#fff',
            backgroundColor: 'rgb(51, 153, 255)',
            "border-radius": '5px 5px 5px 5px',
            border: 'none'
        },
        bindings: {
            'eliminar': function (t) {
                //                alert('Trigger was ' + t.id + '\nAction was Delete');
                if ($(t).hasClass("objetocroquis")) {
                    $(t).remove();
                } else {
                    $(t).closest("div.objetocroquis").remove();
                }
            }
        }
    });
}

function fijarScroll() {
    var scrollPosition = [
        self.pageXOffset || document.documentElement.scrollLeft || document.body.scrollLeft,
        self.pageYOffset || document.documentElement.scrollTop || document.body.scrollTop
    ];

    $('html,body').animate({
        scrollTop: scrollPosition[1] + 'px'
    }, 200);
}