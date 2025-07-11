/* 
 * @autor pk
 */
function inicializar_cat_mantenimiento_grupos(){
    $("#btnNuevoGrupo").click(function(){
        cargaDinamicoComercial($("#id_flujo_Mant_Grupo").val(),"cargarAdminGrupo","#div_Mant_Tabla_Grupo",null);
    });
}
function after_ready_cat_mantenimiento_grupos(){
    $("#btnNuevoGrupo").button();
    estilizaBoton("#btnNuevoGrupo",BTN.NUEVO);
    crearTablaGrupo_Cat("#listGrupoMT_Cat","#plistGrupoMT_Cat");
}
function cargarVentAdminGrupo(numGrupo,descripcion,idProvi,idDistri,flagHabilitado){
    var data = new Object();
    data.numGrupo = numGrupo;
    data.idProvincia = idProvi;
    data.idDistrito = idDistri;
    data.descripcion = descripcion;
    data.flagHabilitado = flagHabilitado;
    cargaDinamicoComercial($("#id_flujo_Mant_Grupo").val(),"cargarAdminGrupo","#div_Mant_Tabla_Grupo",data);        
}


