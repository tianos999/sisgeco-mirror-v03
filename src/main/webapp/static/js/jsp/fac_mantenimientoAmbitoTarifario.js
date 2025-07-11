function inicializar_fac_mantenimientoAmbitoTarifario(){
    $("#btnNuevoMAT_Fac").button();
    estilizaBoton("#btnNuevoMAT_Fac", BTN.NUEVO);
    $("#btnNuevoMAT_Fac").click(function(){
        cargaDinamicoComercial($("#idFlujoMAT_Fac").val(), "accionNuevoAmbitoTarifario", "#divMAT_Fac");                    
    });
}
function cargaAmbitoTarifarioMAT_Fac(idAmbitoTarifario){
    cargaDinamicoComercial($("#idFlujoMAT_Fac").val(),'accionEditarAmbitoTarifario','#divMAT_Fac',{idAmbitoTarifario: idAmbitoTarifario});
}
function after_ready_fac_mantenimientoAmbitoTarifario(){
    crearTablaMAT_Fac("#listAmbitoTarifaMAT_Fac","#plistAmbitoTarifaMAT_Fac");
}