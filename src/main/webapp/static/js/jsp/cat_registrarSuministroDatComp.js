/* 
 * @autor pk
 */

function after_ready_cat_registrarSuministroDatComp(tipoServicio,listas){
    
    if (tipoServicio == '1'){
        saltoSiguiente("#txtFechaConAguaDatCompRUF_Cat", "#txtIdCaratAguaDatComp_Cat");        
        cargaDataAutoComp(listas.listaSectorAgua, "#txtIdSectorAbasAguaDatComp_Cat", "#txtDescSectorAbasAguaDatComp_Cat","#txtIdTipoAbasDesagueDatComp_Cat", null,null, null, function(){
            obtenerSectorAgua_Cat("#txtIdSectorAbasAguaDatComp_Cat", "#txtDescSectorAbasAguaDatComp_Cat","#txtIdTipoAbasDesagueDatComp_Cat", listas.idProvincia, listas.idDistrito);
        });
        saltoSiguiente("#txtDistanciaCajaAguaAlPredioDatComp_Cat", "#txtLongAguaDatComp_Cat");
        saltoSiguiente("#txtLongAguaDatComp_Cat", "#txtFechaConDesaDatCompRUF_Cat");
        saltoSiguiente("#txtFechaConDesaDatCompRUF_Cat", "#txtIdCaratDesaDatComp_Cat");
        cargaDataAutoComp(listas.listaSectorDesague, "#txtIdSectorAbasDesagueDatComp_Cat", "#txtDescSectorAbasDesagueDatComp_Cat","#txtFechaConAguaDatCompRUF_Cat", null,null, null, function(){
            obtenerSectorDesague_Cat("#txtIdSectorAbasDesagueDatComp_Cat", "#txtDescSectorAbasDesagueDatComp_Cat","#txtFechaConAguaDatCompRUF_Cat", listas.idProvincia, listas.idDistrito);
        });
        saltoSiguiente("#txtDistanciaCajaDesagueAlPredioDatComp_Cat", "#txtLongDesaDatComp_Cat");
        saltoSiguiente("#txtLongDesaDatComp_Cat", "#btnGuardarSuministroRS_Cat");
    }
    if(tipoServicio == '2'){
        saltoSiguiente("#txtFechaConAguaDatCompRUF_Cat", "#txtIdCaratAguaDatComp_Cat");
        cargaDataAutoComp( listas.listaSectorAgua, "#txtIdSectorAbasAguaDatComp_Cat", "#txtDescSectorAbasAguaDatComp_Cat","#txtFechaConAguaDatCompRUF_Cat",null, null, null, function(){
            obtenerSectorAgua_Cat("#txtIdSectorAbasAguaDatComp_Cat", "#txtDescSectorAbasAguaDatComp_Cat","#txtFechaConAguaDatCompRUF_Cat", listas.idProvincia, listas.idDistrito);
        });
        saltoSiguiente("#txtDistanciaCajaAguaAlPredioDatComp_Cat", "#txtLongAguaDatComp_Cat");
        saltoSiguiente("#txtLongAguaDatComp_Cat", "#btnGuardarSuministroRS_Cat");
    }
    if(tipoServicio == '1' || tipoServicio == '2'){ 
        cargaDataAutoComp( listas.listaOCFDatComp, "#txtIdOCFConAguaDatComp_Cat", "#txtDescOCFConAguaDatComp_Cat", "#txtFechaConAguaDatCompRUF_Cat", null,null, "3038");
        cargaDataAutoComp( listas.listaTipoAbasteAguaDatComp, "#txtIdTipoAbasAguaDatComp_Cat", "#txtDescTipoAbasAguaDatComp_Cat", "#txtIdSectorAbasAguaDatComp_Cat", null,null, "3012");
        cargaDataAutoComp( listas.listaDiametroConAguaDatComp, "#txtIdDiamConAguaDatComp_Cat", "#txtDescDiamConAguaDatComp_Cat", "#txtIdCaratAguaDatComp_Cat",null, null, "3015");
        cargaDataAutoComp( listas.listaCaracConexAguaDatComp, "#txtIdCaratAguaDatComp_Cat", "#txtDescCaratAguaDatComp_Cat", "#txtIdMatAguaDatComp_Cat", null,null, "3021");
        cargaDataAutoComp( listas.listaSituacionAguaDatComp, "#txtIdSitActAguaDatComp_Cat", "#txtDescSitActAguaDatComp_Cat", "#txtIdMatAguaDatComp_Cat",null, null, "3003");
        cargaDataAutoComp( listas.listaMarcoTapaAguaDatComp, "#txtIdMarcoTapaAguaDatComp_Cat", "#txtDescMarcoTapaAguaDatComp_Cat", "#txtIdEntEjecAguaDatComp_Cat",null, null, "3037");
        cargaDataAutoComp( listas.listaMaterialConaguaDatComp, "#txtIdMatAguaDatComp_Cat", "#txtDescMatAguaDatComp_Cat", "#txtIdDiamRedAguaDatComp_Cat",null, null, "3011");
        cargaDataAutoComp( listas.listaDiametroRedConAguaDatComp, "#txtIdDiamRedAguaDatComp_Cat", "#txtDescDiamRedAguaDatComp_Cat", "#txtIdMatCajaAguaDatComp_Cat", null,null, "3029");
        cargaDataAutoComp( listas.listaMaterialCajaAguaDatComp, "#txtIdMatCajaAguaDatComp_Cat", "#txtDescMatCajaAguaDatComp_Cat", "#txtIdUbiCajaAguaDatComp_Cat", null,null, "3024");
        cargaDataAutoComp( listas.listaUbicacionCajaAguaDatComp, "#txtIdUbiCajaAguaDatComp_Cat", "#txtDescUbiCajaAguaDatComp_Cat", "#txtIdMarcoTapaAguaDatComp_Cat",null, null, "3026");
        cargaDataAutoComp( listas.listaEntidadesEjecutorasDatComp, "#txtIdEntEjecAguaDatComp_Cat", "#txtDescEntEjecAguaDatComp_Cat", "#txtDistanciaCajaAguaAlPredioDatComp_Cat", null,null, "3028");            
    }
    if(tipoServicio == '3'){
        saltoSiguiente("#txtFechaConDesaDatCompRUF_Cat", "#txtIdCaratDesaDatComp_Cat");
        cargaDataAutoComp( listas.listaSectorDesague, "#txtIdSectorAbasDesagueDatComp_Cat", "#txtDescSectorAbasDesagueDatComp_Cat","#txtFechaConDesaDatCompRUF_Cat", null,null, null, function(){
            obtenerSectorDesague_Cat("#txtIdSectorAbasDesagueDatComp_Cat", "#txtDescSectorAbasDesagueDatComp_Cat","#txtFechaConDesaDatCompRUF_Cat", listas.idProvincia, listas.idDistrito);
        });
        saltoSiguiente("#txtDistanciaCajaDesagueAlPredioDatComp_Cat", "#txtLongDesaDatComp_Cat");
        saltoSiguiente("#txtLongDesaDatComp_Cat", "#btnGuardarSuministroRS_Cat");
    }
    if(tipoServicio == '1' || tipoServicio == '3'){
        cargaDataAutoComp( listas.listaOCFDatComp , "#txtIdOCFConDesaDatComp_Cat", "#txtDescOCFConDesaDatComp_Cat", "#txtFechaConDesaDatCompRUF_Cat",null, null, "3038");
        cargaDataAutoComp( listas.listaTipoAbasteDesagueDatComp , "#txtIdTipoAbasDesagueDatComp_Cat", "#txtDescTipoAbasDesagueDatComp_Cat", "#txtIdSectorAbasDesagueDatComp_Cat",null, null, "3023");
        cargaDataAutoComp( listas.listaDiametroConDesaDatComp , "#txtIdDiamConDesaDatComp_Cat", "#txtDescDiamConDesaDatComp_Cat", "#txtIdCaratDesaDatComp_Cat",null, null, "3013");
        cargaDataAutoComp( listas.listaCaracConexDesagueDatComp , "#txtIdCaratDesaDatComp_Cat", "#txtDescCaratDesaDatComp_Cat", "#txtIdMatDesaDatComp_Cat",null, null, "3022");
        cargaDataAutoComp( listas.listaSituacionAguaDatComp , "#txtIdSitActDesaDatComp_Cat", "#txtDescSitActDesaDatComp_Cat", "#txtIdTipoDesADesaDatComp_Cat",null, null, "3003");
        cargaDataAutoComp( listas.listaTipoDesagueDatComp , "#txtIdTipoDesADesaDatComp_Cat", "#txtDescTipoDesADesaDatComp_Cat", "#txtIdMatDesaDatComp_Cat",null, null, "3031");
        cargaDataAutoComp( listas.listaMaterialDesagueDatComp , "#txtIdMatDesaDatComp_Cat", "#txtDescMatDesaDatComp_Cat", "#txtIdDiamRedDesaDatComp_Cat", null,null, "3014");
        cargaDataAutoComp( listas.listaDiametroRedConDesaDatComp , "#txtIdDiamRedDesaDatComp_Cat", "#txtDescDiamRedDesaDatComp_Cat", "#txtIdMatCajaDesaDatComp_Cat", null,null, "3030");
        cargaDataAutoComp( listas.listaMaterialCajaDesagueDatComp , "#txtIdMatCajaDesaDatComp_Cat", "#txtDescMatCajaDesaDatComp_Cat", "#txtIdUbiCajaDesaDatComp_Cat", null,null, "3025");
        cargaDataAutoComp( listas.listaUbicacionCajaDesagueDatComp , "#txtIdUbiCajaDesaDatComp_Cat", "#txtDescUbiCajaDesaDatComp_Cat", "#txtIdEntEjecDesaDatComp_Cat",null, null, "3027");
        cargaDataAutoComp( listas.listaEntidadesEjecutorasDatComp , "#txtIdEntEjecDesaDatComp_Cat", "#txtDescEntEjecDesaDatComp_Cat", "#txtMarcoTapaDesaDatComp_Cat",null, null, "3028")
        cargaDataAutoComp(listas.listaMarcoTapaAguaDatComp, "#txtMarcoTapaDesaDatComp_Cat", "#txtDescMarcoTapaDesaDatComp_Cat","#txtEstadoCajaDesagueDesaDatComp_Cat", null,null, "3037");
        cargaDataAutoComp(listas.listaEstadoDesagueDatComp, "#txtEstadoCajaDesagueDesaDatComp_Cat", "#txtDescEstadoCajaDesagueDesaDatComp_Cat","#txtTipoCajaDesagueDesaDatComp_Cat", null,null, "3041");
        cargaDataAutoComp(listas.listaTipoCajaDesagueDatComp, "#txtTipoCajaDesagueDesaDatComp_Cat", "#txtDescTipoCajaDesagueDesaDatComp_Cat","#txtDistanciaCajaDesagueAlPredioDatComp_Cat", null,null, "3042");
    }
}


