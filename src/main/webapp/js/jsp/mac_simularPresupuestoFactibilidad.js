function inicializar_mac_simularPresupuestoFactibilidadSPF_Mac() {
    crearComponentesSPF_Mac();
    asignarEventosSPF_Mac();
}

function crearComponentesSPF_Mac() {
    $("#btnVerMapaSPF_Mac").button();
    $("#btnNuevoSPF_Mac").button();
    $("#btnGuardarPresupuestoSPF_Mac").button();
    $("#btnCerrarSPF_Mac").button();
    estilizaBoton("#btnVerMapaSPF_Mac", BTN.BUSCAR);
    estilizaBoton("#btnNuevoSPF_Mac", BTN.NUEVO);
    estilizaBoton("#btnGuardarPresupuestoSPF_Mac", BTN.GUARDAR);
    estilizaBoton("#btnCerrarSPF_Mac", BTN.CANCELAR);
    crearDialogMensajeConfirmacion("#dialog-confirmarSPF_Mac", null,
            function () {
//                confirmarParametrosSPF_Mac();
            },
            null, "&#191; DESEA GUARDAR SIMULACI\xD3N DE PRESUPUESTO DE FACTIBILIDAD ?");

    crearDialogMensajeConfirmacion("#dialog-cancelarSPF_Mac", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A SIMULACI\xD3N DE PRESUPUESTO DE FACTIBILIDAD ?");

}

function asignarEventosSPF_Mac() {
    $("#btnVerMapaSPF_Mac").click(function () {
        window.open("http://gisteco.epsgrau.pe/service?ope=propertySelection4Feasibility", "_blank", "resizable=no,top=20,left=20,width=1413,height=800");
        //window.open("http://gisteco.epsgrau.pe:7777/service?operacion=propertySelection4Feasibility", "_blank", "resizable=no,top=20,left=20,width=1413,height=800");
    });
}

function obtenerDatosGisSPF_Mac(data) {
    //Para Agua
    $("#txtLongitudaRedAgua").val(data.longitud_a_red_agua);
//    $("#txtDiametroConexionAgua").val(data.diametro_conexion_agua);
    $("#txtDiametroConexionRedAgua").val(data.diametro_red_agua);
    $("#txtTipoTerrenoAgua").val(data.tipo_terreno_red_agua);
    //Para Desagüe
    $("#txtLongitudaRedDesague").val(data.longitud_a_red_alcantarillado);
//    $("#txtDiametroConexionDesague").val(data.diametro_conexion_desague);
    $("#txtDiametroConexionRedDesague").val(data.diametro_red_alcantarillado);
    $("#txtTipoTerrenoDesague").val(data.tipo_terreno_red_alcantarillado);
}
