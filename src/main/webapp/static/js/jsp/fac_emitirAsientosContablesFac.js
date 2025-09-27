function inicializar_emitirAsientoContablesFac() {
    estilizaBoton("#btnExportarAsientosContables", BTN.GENERAR);

    //crearPeriodo("#txtMesAsientosContables", "#txtHPeriodoAsientosContables", "#txtAnioAsientosContables", "#txtHPeriodoAsientosContables", objPeriodo, null, true);

    $("#btnExportarAsientosContables").click(function () {
        emitirAsientoContablesFac();
    });
}

function emitirAsientoContablesFac() {

    let mes = parseInt($("#txtMesAsientosContables").val(), 10);
    let anio = parseInt($("#txtAnioAsientosContables").val(), 10);


    if (isNaN(mes) || isNaN(anio)) {
        setMensaje("#mensaje_AsientosContablesFAC", "Por favor ingrese mes y año válidos", 4);
        return;
    }

    if (mes < 1 || mes > 12) {
        setMensaje("#mensaje_AsientosContablesFAC", "El mes debe estar entre 1 y 12", 4);
        return;
    }

    if (anio < 1900 || anio > 2100) {
        setMensaje("#mensaje_AsientosContablesFAC", "Por favor ingrese un año válido", 4);
        return;
    }

    ajaxDescargarArchivo(
        "facturacion/exportar.htm",
        { mes: mes, anio: anio },
        () => {
        },
        (filename) => {

            let mensaje = "Asientos exportados correctamente"
            setMensaje("#mensaje_AsientosContablesFAC", mensaje, 2);
        },
        (xhr, textStatus, mensaje) => {
            // Error
            $("#mensaje_AsientosContablesFAC").html(mensaje);
        },
        () => {


        }
    );
}