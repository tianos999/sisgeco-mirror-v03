/* 
 * @autor pk
 */
function inicializar_cat_recorridoSolicitud(idArea) {
    $("#btnRegresarRS_Com").button();
    estilizaBoton("#btnRegresarRS_Com", BTN.ATRAS_REGRESAR);
    $("#btnRegresarRS_Com").click(function () {
        cargaDinamicoComercial($("#txtHFlujoRS_Com").val(), "accionregresarsolicitudrecorrido", $("#divPadreMAS_Com"), {
            idArea: idArea,
            idProvincia: $("#txtHIdProvinciaRS_Com").val(),
            descProvincia: $("#txtHdescProvinciaRS_Com").val(),
            idDistrito: $("#txtHIdDistritoRS_Com").val(),
            descDistrito: $("#txtHdescDistritoRS_Com").val(),
            fechaInicial: $("#txtHfechaInicialRS_Com").val(),
            fechaFinal: $("#txtHfechaFinalRS_Com").val(),
            numSol: $("#txtHnumSolRS_Com").val()
        });
    });
}
function after_ready_cat_recorridoSolicitud() {
    crearTablaRS_Com("#listRS_Com", "#plistRS_Com");
    $("#btnRegresarRS_Com").focus();
}


