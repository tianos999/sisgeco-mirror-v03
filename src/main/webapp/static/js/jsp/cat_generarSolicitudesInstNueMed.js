function inicializar_cat_generarSolicitudesInstNueMed(){
    $("#btnSiguienteGSINM_Cat").button();
    estilizaBoton("#btnSiguienteGSINM_Cat", BTN.SIGUIENTE);
    $("#btnCancelarGSINM_Cat").button();
    estilizaBoton("#btnCancelarGSINM_Cat", BTN.CANCELAR);
    $("#btnSiguienteGSINM_Cat").click(function(){
        cargaDinamicoCat($("#flujoGenerarSolicitudesInstNueMed").val(),"accionSiguienteGSINM","#cat_generarSolInstNueMedPadre");
    });
    $("#btnCancelarGSINM_Cat").click(function(){
    });
}