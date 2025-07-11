/* 
 * @autor pk
 */
function inicializar_cat_MantenimientoSectorComercial(){
    $("#btnNuevoSectorMSC_Cat").button();
    estilizaBoton("#btnNuevoSectorMSC_Cat", BTN.NUEVO);    
    $("#btnNuevoSectorMSC_Cat").click(function(){
        cargaDinamicoComercial($("#idFlujoMSC_Cat").val(), "accionNuevoSector", "#divPadreSectorMSC_Cat");                    
    });
}
function editarSectorMSC_Cat(idSector, idProvincia, idDistrito){               
        cargaDinamicoComercial($("#idFlujoMSC_Cat").val(),'accionEditarSector','#divPadreSectorMSC_Cat',{idSector:idSector, idProvincia:idProvincia, idDistrito:idDistrito});
    }
