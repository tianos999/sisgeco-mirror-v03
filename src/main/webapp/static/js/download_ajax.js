function urlpadredetodo() {
    return $("#hurlpadretodo").val();
}
/*
 *Esta funcion permite descargar los reportes, recibe 5 parametros: 
 *@param url = La direccion desde donde proviene el archivo.
 *@param data = Los parametros de datos que se desean enviar con la URL.
 *@param method = Especifica el metodo de envio de los parametros, por defecto es GET.
 *@param botonReporte =  Especifica el id del boton encargado de invocar el reporte, para habilitarlo y deshabilitarlo.
 *@param labelMensaje = Especifica el label donde se colocara un mensaje.
 */
jQuery.download = function(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError, tipoSalida) {
    url = "seguridadComercial/" + url;
    if (data.indexOf("format=pdf") !== -1) {
        crearDialogDescargaImpresion(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError, tipoSalida);
    } else {
        downloadReporteArchivo(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError);
    }
};
jQuery.downloadPOST = function (url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError) {
    downloadReporteArchivoPost("seguridadComercial/" + url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError);
};
jQuery.download_PDF_PRINTER = function(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError, tipoSalida) {
    url = "seguridadComercial/" + url;
    if (data.indexOf("format=pdf") !== -1) {
        crearDialogDescargaImpresionSinVisor(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError, tipoSalida);
    } else {
        downloadReporteArchivo(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError);
    }
};
function downloadReporteArchivoPost(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError){
        if (url && data) {
        //envia peticion
        $("#" + botonReporte).button('option', 'disabled', true);
        $("#" + labelMensaje).removeClass('lbFracaso');
        $("#" + labelMensaje).addClass('lbinfo2');
        var mensajeError = (typeof (textoMensajeError) == 'undefined' || textoMensajeError === null || textoMensajeError.toLowerCase() == 'undefined') ? "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE" : textoMensajeError;
        var mensajeExito = (typeof (textoMensajeExito) == 'undefined' || textoMensajeExito === null || textoMensajeExito.toLowerCase() == 'undefined') ? "REPORTE GENERADO SATISFACTORIAMENTE" : textoMensajeExito;
        var mensajeEspera = (typeof (textoMensajeEspera) == 'undefined' || textoMensajeEspera === null || textoMensajeEspera.toLowerCase() == 'undefined') ? "GENERANDO REPORTE ...(ESPERE POR FAVOR)" : textoMensajeEspera + "...(ESPERE POR FAVOR)";
        $("#" + labelMensaje).html("<span class=\u0027lbinfo2\u0027>" + mensajeEspera + "</span>");
        gotoElement("#" + labelMensaje);
        var form = $('<form></form>').attr('action', url).attr('method', 'post').attr("target","download_post_iframe");
        for (var key in data) {
            form.append($("<input></input>").attr('type', 'hidden').attr('name', key).attr('value', data[key]));
        }
        out = $('<iframe id="download_post_iframe" name="download_post_iframe" width="100" height="100" onload="verificaEstadoDescargaReporte(this,\u0027' + botonReporte + '\u0027,\u0027' + labelMensaje + '\u0027,\u0027' + mensajeExito + '\u0027,\u0027' + mensajeError + '\u0027);"></iframe>').appendTo('body');
        out.css('display', 'none');
        form.appendTo('body').submit();
        $("#divTipoSalida").dialog("close");
        $("#divTipoSalida").dialog("destroy");
        $("#divTipoSalida").remove();
        form.remove();
    }
   
}
function downloadReporteArchivo(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError) {
    if (url && data) {
        //data can be string of parameters or array/object        
        data = typeof data == 'string' ? data : jQuery.param(data);
        //envia peticion
        $("#" + botonReporte).button('option', 'disabled', true);
        $("#" + labelMensaje).removeClass('lbFracaso');
        $("#" + labelMensaje).addClass('lbinfo2');
        var mensajeError = (typeof (textoMensajeError) == 'undefined' || textoMensajeError === null || textoMensajeError.toLowerCase() == 'undefined') ? "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE" : textoMensajeError;
        var mensajeExito = (typeof (textoMensajeExito) == 'undefined' || textoMensajeExito === null || textoMensajeExito.toLowerCase() == 'undefined') ? "REPORTE GENERADO SATISFACTORIAMENTE" : textoMensajeExito;
        var mensajeEspera = (typeof (textoMensajeEspera) == 'undefined' || textoMensajeEspera === null || textoMensajeEspera.toLowerCase() == 'undefined') ? "GENERANDO REPORTE ...(ESPERE POR FAVOR)" : textoMensajeEspera + "...(ESPERE POR FAVOR)";
//        $("#" + labelMensaje).text(mensajeEspera);
        $("#" + labelMensaje).html("<span class=\u0027lbinfo2\u0027>" + mensajeEspera + "</span>");
        gotoElement("#" + labelMensaje);
        out = $('<iframe src=\u0027' + url + '?' + data + '\u0027 width="100" height="100" onload="verificaEstadoDescargaReporte(this,\u0027' + botonReporte + '\u0027,\u0027' + labelMensaje + '\u0027,\u0027' + mensajeExito + '\u0027,\u0027' + mensajeError + '\u0027);"></iframe>').appendTo('body');
        out.css('display', 'none');
        //$("#"+sbotonReporte).button('option','disabled',false);
        $("#divTipoSalida").dialog("close");
        $("#divTipoSalida").dialog("destroy");
        $("#divTipoSalida").remove();
    }
//    $("#" + botonReporte).button('option', 'disabled', true);
}
function downloadReporteVisor(botonReporte) {
    $("#divTipoSalida").dialog("close");
    $("#divTipoSalida").dialog("destroy");
    $("#divTipoSalida").remove();
    $("#" + botonReporte).button('option', 'disabled', false);
}
function downloadReporteImpresora(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError) {
    if (url) {
        data = typeof data == 'string' ? data : jQuery.param(data);
        var mensajeError = (typeof (textoMensajeError) == 'undefined' || textoMensajeError === null) ? "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE" : textoMensajeError;
        var mensajeExito = (typeof (textoMensajeExito) == 'undefined' || textoMensajeExito === null) ? "REPORTE GENERADO SATISFACTORIAMENTE" : textoMensajeExito;
        var mensajeEspera = (typeof (textoMensajeEspera) == 'undefined' || textoMensajeEspera === null) ? "GENERANDO REPORTE ...(ESPERE POR FAVOR)" : textoMensajeEspera + "...(ESPERE POR FAVOR)";
        var niframe = "iframe" + Math.floor(Math.random() * 10000);
        out = $('<iframe id=\u0027' + niframe + '\u0027  name=\u0027' + niframe + '\u0027 src=\u0027' + url + '\u0027 width="1200" height="1000"></iframe>').appendTo('body');
        $(out).css("position", "absolute");
        $(out).css("margin-top", "-99999999px");
        $(out).on("load", null, function() {
            var intervalo = setInterval(function() {
                if ($("#" + niframe).contents().find("#numPages").text().trim() !== "" && !$("#" + niframe).contents().find("#errorWrapper").is(":visible")) {
                    clearInterval(intervalo);
                    var intervalo2 = setInterval(function() {
                        if (window.frames[niframe].PDFView.testReadyPrint()) {
                            clearInterval(intervalo2);
                            $("#" + niframe).contents().find("#print").click();
                            setTimeout(function() {
                                $("#" + niframe).remove();
                            }, 900000);
                        }
                    }, 100);
                }
            }, 100);
        });
        $("#divTipoSalida").dialog("close");
        $("#divTipoSalida").dialog("destroy");
        $("#divTipoSalida").remove();
    }
    $("#" + botonReporte).button('option', 'disabled', false);
}
function crearDialogDescargaImpresion(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError) {
    var w = 350;
    var h = 140;
    var titulo = "SELECCIONE UN FORMATO DE PRESENTACI&Oacute;N";
    var reportevisor = urlpadredetodo() + "/visorpdf.htm?file=" + urlpadredetodo() + "/" + url + '?' + data;
    var impresorapdf = urlpadredetodo() + "/impresorapdf.htm?file=" + urlpadredetodo() + "/" + url + '?' + data;
    var dt = "<div id=\u0022divTipoSalida\u0022><table><tr><td><button id=\u0022btnTipoSalidaPDF\u0022 class=\u0022btnTipoSalidaXX\u0022 ";
    dt += "onclick=\u0022downloadReporteArchivo(";
    dt += "\u0027" + url + "\u0027,";
    dt += "\u0027" + data + "\u0027,";
    dt += "\u0027" + botonReporte + "\u0027,";
    dt += "\u0027" + labelMensaje + "\u0027,";
    dt += "\u0027" + textoMensajeEspera + "\u0027,";
    dt += "\u0027" + textoMensajeExito + "\u0027,";
    dt += "\u0027" + textoMensajeError + "\u0027";
    dt += ");\u0022><img src=\u0022resources/imagenes/pdflogoicono.png\u0022 class=\u0022imgTipoSalidaXX\u0022></button>";
    dt += "</td><td><a href=\u0022" + reportevisor + "\u0022 target=\u0022_blank\u0022><button id=\u0022btnTipoSalidaVISOR\u0022 ";
    dt += "class=\u0022btnTipoSalidaXX\u0022 onclick=\u0022downloadReporteVisor(\u0027" + botonReporte + "\u0027);\u0022><img src=\u0022resources/imagenes/pantallaicono.png\u0022 ";
    dt += "class=\u0022imgTipoSalidaXX\u0022></button></a></td><td><button id=\u0022btnTipoSalidaIMPRESORA\u0022 class=\u0022btnTipoSalidaXX\u0022";
    dt += "onclick=\u0022downloadReporteImpresora(";
    dt += "\u0027" + impresorapdf + "\u0027,";
    dt += "\u0027\u0027,";
    dt += "\u0027" + botonReporte + "\u0027,";
    dt += "\u0027" + labelMensaje + "\u0027,";
    dt += "\u0027" + textoMensajeEspera + "\u0027,";
    dt += "\u0027" + textoMensajeExito + "\u0027,";
    dt += "\u0027" + textoMensajeError + "\u0027";
    dt += ");\u0022><img src=\u0022resources/imagenes/impresoraicono.png\u0022 class=\u0022imgTipoSalidaXX\u0022>";
    dt += "</button></td></tr></table></div>";
    if ($("#divTipoSalida").length > 0) {
        $("#divTipoSalida").remove();
    }
    var divPreguntaTipoSalida = $(dt).appendTo('body');
    $("#divTipoSalida").dialog({
        closeOnEscape: false,
        autoOpen: false,
        height: h,
        width: w,
        resizable: false,
        modal: true,
        title: titulo,
        position: [($(window).width() / 2) - (w / 2), 150],
        close: function(event, ui) {
            $("#" + botonReporte).button('option', 'disabled', false);
        }
    });
    $("#divTipoSalida").dialog("open");
}
function crearDialogDescargaImpresionSinVisor(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError) {
    var w = 280;
    var h = 140;
    var titulo = "SELECCIONE UN FORMATO DE PRESENTACI&Oacute;N";
    var impresorapdf = urlpadredetodo() + "/impresorapdf.htm?file=" + urlpadredetodo() + "/" + url + '?' + data;
    var dt = "<div id=\u0022divTipoSalida\u0022><table align='center'><tr><td><button id=\u0022btnTipoSalidaPDF\u0022 class=\u0022btnTipoSalidaXX\u0022 ";
    dt += "onclick=\u0022downloadReporteArchivo(";
    dt += "\u0027" + url + "\u0027,";
    dt += "\u0027" + data + "\u0027,";
    dt += "\u0027" + botonReporte + "\u0027,";
    dt += "\u0027" + labelMensaje + "\u0027,";
    dt += "\u0027" + textoMensajeEspera + "\u0027,";
    dt += "\u0027" + textoMensajeExito + "\u0027,";
    dt += "\u0027" + textoMensajeError + "\u0027";
    dt += ");\u0022><img src=\u0022resources/imagenes/pdflogoicono.png\u0022 class=\u0022imgTipoSalidaXX\u0022></button>";
    dt += "</td><td></td colspan='3'><td><button id=\u0022btnTipoSalidaIMPRESORA\u0022 class=\u0022btnTipoSalidaXX\u0022";
    dt += "onclick=\u0022downloadReporteImpresora(";
    dt += "\u0027" + impresorapdf + "\u0027,";
    dt += "\u0027\u0027,";
    dt += "\u0027" + botonReporte + "\u0027,";
    dt += "\u0027" + labelMensaje + "\u0027,";
    dt += "\u0027" + textoMensajeEspera + "\u0027,";
    dt += "\u0027" + textoMensajeExito + "\u0027,";
    dt += "\u0027" + textoMensajeError + "\u0027";
    dt += ");\u0022><img src=\u0022resources/imagenes/impresoraicono.png\u0022 class=\u0022imgTipoSalidaXX\u0022>";
    dt += "</button></td></tr></table></div>";
    if ($("#divTipoSalida").length > 0) {
        $("#divTipoSalida").remove();
    }
    var divPreguntaTipoSalida = $(dt).appendTo('body');
    $("#divTipoSalida").dialog({
        closeOnEscape: false,
        autoOpen: false,
        height: h,
        width: w,
        resizable: false,
        modal: true,
        title: titulo,
        position: [($(window).width() / 2) - (w / 2), 150],
        close: function(event, ui) {
            $("#" + botonReporte).button('option', 'disabled', false);
        }
    });
    $("#divTipoSalida").dialog("open");
}

jQuery.downloadArchivoSistema = function(numArchivo, botonReporte, labelMensaje) {
    //los parametro url y data son requeridos
    var url = "downloadArchivosSistema.htm";
    var textoMensajeError = "";
    var textoMensajeExito = "ARCHIVO DESCARGADO SATISFACTORIAMENTE";
    var textoMensajeEspera = "DESCARGANDO ARCHIVO ...(ESPERE POR FAVOR)";
    $.download(url, "numArchivo=" + numArchivo, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError);
};



function verificaEstadoDescargaReporte(iframe, botonReporte, labelMensaje, mensajeExito, mensajeError) {
    var rptadescargaif = iframe.contentDocument.body.innerHTML;
    if (rptadescargaif.length !== 0) {
        setTimeout(function() {
            $(iframe).remove();
        }, T_NORMAL);
        $("#" + labelMensaje).removeClass('lbinfo');
        $("#" + labelMensaje).addClass('lbFracaso');
        if (mensajeError == null || mensajeError == "") {
            mensajeError = rptadescargaif;
        }
//        $("#" + labelMensaje).text(mensajeError);
        $("#" + labelMensaje).html("<span class=\u0027lbFracaso\u0027>" + mensajeError + "</span>");
        $("#" + botonReporte).button('option', 'disabled', false);
        $("#" + botonReporte).blur();
    } else {
        setTimeout(function() {
            $(iframe).remove();
        }, T_NORMAL);
        $("#" + labelMensaje).removeClass('lbFracaso');
        $("#" + labelMensaje).addClass('lbinfo');
//        $("#" + labelMensaje).text(mensajeExito);
        $("#" + labelMensaje).html("<span class=\u0027lbinfo2\u0027>" + mensajeExito + "</span>");
        $("#" + botonReporte).button('option', 'disabled', false);
        $("#" + botonReporte).blur();
    }
}

/*
 *Esta funcion permite descargar los reportes, recibe 5 parametros: 
 *@param url = La direccion desde donde proviene el archivo.
 *@param data = Los parametros de datos que se desean enviar con la URL.
 */
jQuery.downloadReporteNP = function(url, data) {
    url = "reportes/" + url;
    var form = "<form id=\u0027formRep\u0027 action=\u0027" + url + "\u0027 method=\u0027POST\u0027 target=\u0027_blank\u0027></form>";
    $(form).appendTo('body');
    var indices = Object.keys(data);
    $.each(indices, function(a, b) {
        var input = "<input name=\u0027" + b + "\u0027 value=\u0027" + data[b] + "\u0027>";
        $(input).appendTo("#formRep");
    });
    $("#formRep").css('display', 'none');
    $("#formRep").submit();
    $("#formRep").remove();
    $("#formRep").jqprint();
};
jQuery.downloadReporte = function(url, data, esTicket) {
    url = "reportes/" + url;
    $.ajax({
        url: url,
        data: data,
        type: 'GET',
        success: function(datar) {
            var randomDivImpresion = Math.floor(Math.random());
            var nombreDivImpresion = 'recibeImpresion' + randomDivImpresion;
            var div_impresion = '<div id="' + nombreDivImpresion + '"></div>';
            $(div_impresion).appendTo('body');
            $("#" + nombreDivImpresion).html((esTicket===true)?("<pre>"+corrigeFormatoTicket(datar)+"</pre>"):datar);
            $("#" + nombreDivImpresion).jqprint();
            $("#" + nombreDivImpresion).remove();
        }
    });
};
//queda quitar _test
jQuery.downloadVarios = function (urlsData, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError, tipoSalida) {
    for (var i in urlsData) {
        var data = urlsData[i].data;
        if (data.indexOf("format=pdf") !== -1) {
            crearDialogDescargaImpresion_test(JSON.stringify(urlsData), botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError, tipoSalida);
            break;
        } else {
            downloadReporteArchivo("seguridadComercial/" + urlsData[i].url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError);
        }
    }
};
//cambiar _test 
jQuery.download_test = function (url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError, tipoSalida) {
    if (data.indexOf("format=pdf") !== -1) {
        var urls = [{url: url, data: data}];
        crearDialogDescargaImpresion_test(JSON.stringify(urls), botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError, tipoSalida);
    } else {
        downloadReporteArchivo("seguridadComercial/" + url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError);
    }
};

//queda
function downloadReportePorTipo(tipoDescarga, urlsData, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError) {
    switch (tipoDescarga) {
        case '1'://descarga
            for (var i in urlsData) {
                var url = "seguridadComercial/" + urlsData[i].url;
                var data = urlsData[i].data;
                downloadReporteArchivo(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError);
            }
            break;
        case '2'://visor
            downloadReporteVisor(botonReporte);
            for (var i in urlsData) {
                var url = "seguridadComercial/" + urlsData[i].url;
                var data = urlsData[i].data;
                window.open(urlpadredetodo() + "/visorpdf.htm?file=" + urlpadredetodo() + "/" + url + '?' + data, '_blank');
            }
            break;
        case '3'://impresora
            for (var i in urlsData) {
                var url = "seguridadComercial/" + urlsData[i].url;
                var data = urlsData[i].data;
                downloadReporteImpresora(urlpadredetodo() + "/impresorapdf.htm?file=" + urlpadredetodo() + "/" + url + '?' + data, '', botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError);
            }
            break;
    }
}
//quitar _test
function crearDialogDescargaImpresion_test(urlsData, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError) {
    var w = 350;
    var h = 140;
    var titulo = "SELECCIONE UN FORMATO DE PRESENTACI&Oacute;N";
    var dt = "<div id=\u0022divTipoSalida\u0022><table><tr><td><button id=\u0022btnTipoSalidaPDF\u0022 class=\u0022btnTipoSalidaXX\u0022 ";
    dt += "onclick=\u0022downloadReportePorTipo(\u00271\u0027,";
    dt += setNoComillasT(urlsData) + ",";
    dt += "\u0027" + botonReporte + "\u0027,";
    dt += "\u0027" + labelMensaje + "\u0027,";
    dt += "\u0027" + textoMensajeEspera + "\u0027,";
    dt += "\u0027" + textoMensajeExito + "\u0027,";
    dt += "\u0027" + textoMensajeError + "\u0027";
    dt += ");\u0022><img src=\u0022resources/imagenes/pdflogoicono.png\u0022 class=\u0022imgTipoSalidaXX\u0022></button>";
    dt += "</td><td><a href='#'><button id=\u0022btnTipoSalidaVISOR\u0022 ";
    dt += "class=\u0022btnTipoSalidaXX\u0022 onclick=\u0022downloadReportePorTipo(\u00272\u0027," + setNoComillasT(urlsData) + ",\u0027" + botonReporte + "\u0027);\u0022><img src=\u0022resources/imagenes/pantallaicono.png\u0022 ";
    dt += "class=\u0022imgTipoSalidaXX\u0022></button></a></td><td><button id=\u0022btnTipoSalidaIMPRESORA\u0022 class=\u0022btnTipoSalidaXX\u0022";
    dt += "onclick=\u0022downloadReportePorTipo(\u00273\u0027,";
    dt += setNoComillasT(urlsData) + ",";
    dt += "\u0027" + botonReporte + "\u0027,";
    dt += "\u0027" + labelMensaje + "\u0027,";
    dt += "\u0027" + textoMensajeEspera + "\u0027,";
    dt += "\u0027" + textoMensajeExito + "\u0027,";
    dt += "\u0027" + textoMensajeError + "\u0027";
    dt += ");\u0022><img src=\u0022resources/imagenes/impresoraicono.png\u0022 class=\u0022imgTipoSalidaXX\u0022>";
    dt += "</button></td></tr></table></div>";
    if ($("#divTipoSalida").length > 0) {
        $("#divTipoSalida").remove();
    }
    var divPreguntaTipoSalida = $(dt).appendTo('body');
    $("#divTipoSalida").dialog({
        closeOnEscape: false,
        autoOpen: false,
        height: h,
        width: w,
        resizable: false,
        modal: true,
        title: titulo,
        position: [($(window).width() / 2) - (w / 2), 150],
        close: function (event, ui) {
            $("#" + botonReporte).button('option', 'disabled', false);
        }
    });
    $("#divTipoSalida").dialog("open");
}