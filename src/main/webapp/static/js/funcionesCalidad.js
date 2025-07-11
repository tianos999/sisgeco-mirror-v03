sumaFecha = function (d, fecha)
{
    var aFecha = fecha.split('/');
    fecha = aFecha[2] + '/' + aFecha[1] + '/' + aFecha[0];
    fecha = new Date(fecha);
    fecha.setDate(fecha.getDate() + parseInt(d));
    var anno = fecha.getFullYear();
    var mes = fecha.getMonth() + 1;
    var dia = fecha.getDate();
    mes = (mes < 10) ? ("0" + mes) : mes;
    dia = (dia < 10) ? ("0" + dia) : dia;
    var fechaFinal = dia + "/" + mes + "/" + anno;
    return (fechaFinal);
}
obtenerIdDia = function (fecha) {
    var aFecha = fecha.split('/');
    fecha = aFecha[2] + '/' + aFecha[1] + '/' + aFecha[0];
    fecha = new Date(fecha);
    var anno = fecha.getFullYear();
    var mes = fecha.getMonth() + 1;
    var dia = fecha.getDate();
    return "" + anno + mes + dia;
}

function mostrarDialogo(opciones) {
    var divId = "div" + Math.floor(Math.random() * 10000);
    $('<div id="' + divId + '" />').appendTo('body');
    crearDialog({
        div: "#" + divId,
        escape: opciones.escape || true,
        alto: opciones.alto || 200,
        ancho: opciones.ancho || 250,
        titulo: opciones.titulo || "",
        contenido: opciones.contenido || "",
        funcionOpen: opciones.open || null,
        funcionClose: opciones.close || null,
        funcionAceptar: opciones.aceptar || null,
        cerrarDespuesOK: opciones.after || null,
        botones: [
            {
                text: "Aceptar",
                click: function () {
                    $("#" + divId).dialog("close");
                    $("#" + divId).dialog("destroy");
                    $("#" + divId).remove();
                }
            }
        ]
    });
    $("#" + divId).dialog("open");
}