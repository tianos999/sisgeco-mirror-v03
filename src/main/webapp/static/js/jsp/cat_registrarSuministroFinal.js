/* 
 * @autor pk
 */
function inicializar_cat_registrarSuministroFinal(){
    $("#btnImprimir_guardoSuministro").button();
    $("#btnNuevo_guardoSuministro").button();
    estilizaBoton("#btnNuevo_guardoSuministro", BTN.NUEVO);
    estilizaBoton("#btnImprimir_guardoSuministro", BTN.IMPRIMIR);
    $("#btnNuevo_guardoSuministro").click(function(){
        cargaDinamicoComercial($("#idFlujoRSF_Cat").val(),"accionRegistrarSuministroUniFamiliar_guardo","#registrarSuministroPadre");  
    });
    
    $("#btnImprimir_guardoSuministro").click(function(){
        $("#msjRegistrarSumiFinal").text("");
        var numInscripcion=$("#txt_Imprime_Fic_CatRS").val();        
        $.download('ImprimirFichaCatastral.htm','filename=reporte&format=pdf&numInscripcion=' + numInscripcion,"btnImprimir_guardoSuministro","msjRegistrarSumiFinal",
            "GENERANDO FICHA CATASTRAL","FICHA CATASTRAL GENERADA CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR FICHA CATASTRAL");
    });
    
}
