/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

var listaDetalle = $("#tablaDetalleGC_Cob").jqGrid("getGridParam","data");

function after_ready_cob_gestion_cobranza(listaEstadoPredio, listaSituacionAgua, listaClaseCategoria, listaModoConvenio){
    crearComponentesGC_Cob(listaEstadoPredio, listaSituacionAgua, listaClaseCategoria, listaModoConvenio);
    asignarEventosGC_Cob();
    iniciarGC_Cob();
}

function crearComponentesGC_Cob(listaEstadoPredio, listaSituacionAgua, listaClaseCategoria, listaModoConvenio){
    $("#tabsGC_Cob").crearTabs();
    $("#btnBuscarGC_Cob").button();
    $("#btnImprimirTotalGC_Cob").button();
    $("#btnGuardarDetalleGC_Cob").button();
    $("#btnImprimirDetalleGC_Cob").button();
    $("#btnImprimirSeguimientoGC_Cob").button();
    $("#btnBuscarSeguimientoGC_Cob").button();
    $("#btnProcesarGC_Cob").button();
    $("#btnAgregarSuministrosGC_Cob").button();
    estilizaBoton("#btnBuscarGC_Cob", BTN.BUSCAR);
    estilizaBoton("#btnBuscarSeguimientoGC_Cob", BTN.BUSCAR);
    estilizaBoton("#btnProcesarGC_Cob", BTN.SUBIR_ARCHIVO);
    estilizaBoton("#btnAgregarSuministrosGC_Cob", BTN.AGREGAR);
    estilizaBoton("#btnImprimirTotalGC_Cob",BTN.IMPRIMIR);
    estilizaBoton("#btnImprimirDetalleGC_Cob",BTN.IMPRIMIR);
    estilizaBoton("#btnImprimirSeguimientoGC_Cob",BTN.IMPRIMIR);
    estilizaFileInput($("#ficheroSuministroGestionCobranza"));
    var componentes = {
                idCompSector: "#txtIdSectorGC_Cob",
                descCompSector: "#txtDescSectorGC_Cob",
                idCompSigSector: "#txtIdCicloGC_Cob",
                idCompCiclo: "#txtIdCicloGC_Cob",
                descCompCiclo: "#txtDescCicloGC_Cob",
                //idCompSigCiclo: "#txtIdEstadoPredioGC_Cob"
                idCompSigCiclo: "#txtNumZonaGC_Cob",
                idCompZona: "#txtNumZonaGC_Cob",
                descCompZona: "#txtDescZonaGC_Cob",
                idCompSigZona: "#txtIdSituacionConexionAguaGC_Cob"
            };
    var lista_provincias_sin_todas = ((listaProvincias[0].id == 0) ? ((listaProvincias.slice()).splice(1, listaProvincias.length)) : (listaProvincias));
    autoSeleccionaProvinciaDistrito_GC_Cob(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaGC_Cob", "#txtDescProvinciaGC_Cob", "#txtIdDistritoGC_Cob", "#txtDescDistritoGC_Cob", "#txtIdCicloGC_Cob", funcionAutoCompDistritoCicloSector_GC_Cob, componentes, false);
    
    //cargaDataAutoComp((agregaItemTodos(listaEstadoPredio)).sort(sortById), "#txtIdEstadoPredioGC_Cob", "#txtDescEstadoPredioGC_Cob", "#txtIdSituacionConexionAguaGC_Cob", null, null, "3002");    
    cargaDataAutoComp(agregaItemTodos(listaSituacionAgua).sort(sortById), "#txtIdSituacionConexionAguaGC_Cob", "#txtDescSituacionConexionAguaGC_Cob", "#txtIdClaseCategoriaGC_Cob", null, null, "3003");
    cargaDataAutoComp(agregaItemTodos(listaClaseCategoria).sort(sortById), "#txtIdClaseCategoriaGC_Cob", "#txtDesClaseCategoriaGC_Cob", "#txtIdModoConvenioGC_Cob", null, null, "9029");
    cargaDataAutoComp(agregaItemTodos(listaModoConvenio).sort(sortById), "#txtIdModoConvenioGC_Cob", "#txtDesModoConvenioGC_Cob", "#txtDeudaMinimaGC_Cob", null, null, "9030");
    
    crearTablaTotalGC_Cob();
    creaTablaDetalleGC_Cob();
    creaTablaSeguimientoGC_Cob();
    
    /* Ya no hay dialog
     * crearDialogMensajeConfirmacion(
        "#dialog-detalleGC_Cob", 
        function () {
           mostrarParametrosDetalleGC_Cob();           
           buscarDetalleGC_Cob();
        }, 
        function () {
            imprimirDetalleGC_Cob();
        }, 
        function () {
            $("#dialog-detalleGC_Cob").dialog("close");
        }, 
        null, 
        860, 
        590, 
        "IMPRIMIR", 
        "CERRAR", 
        false, 
        "DETALLE");
    */
    crearDialogMensajeConfirmacion( "#dialog_guardarDetalleGC_Cob" , null, function(){
        guardarDetalleEjecucionGC_Cob();
    }, null, "&#191; SEGURO DE GUARDAR DETALLE DE GESTI\xD3N DE COBRANZA ?");    
    
    //crearTablaSuministrosAceptados("#tablaSuministrosAceptadosGC_Cob", "#pTablaSuministrosAceptadosGC_Cob");
}

function asignarEventosGC_Cob(){
    //saltoSiguiente("#txtIdCicloGC_Cob", "#txtIdEstadoPredioGC_Cob");
    saltoSiguiente("#txtIdCicloGC_Cob", "#txtNumZonaGC_Cob");
    saltoSiguiente("#txtNumZonaGC_Cob", "#txtIdSituacionConexionAguaGC_Cob");
    saltoSiguiente("#txtIdSituacionConexionAguaGC_Cob", "#txtIdClaseCategoriaGC_Cob");
    saltoSiguiente("#txtIdClaseCategoriaGC_Cob", "#txtIdModoConvenioGC_Cob");
    saltoSiguiente("#txtIdModoConvenioGC_Cob", "#txtDeudaMínimaGC_Cob");
    saltoSiguiente("#txtDeudaMínimaGC_Cob", "#btnBuscarGC_Cob");
    saltoSiguiente("#txtIdGestionGC_Cob", "#btnBuscarSeguimientoGC_Cob");
    
    $("#btnBuscarGC_Cob").click(function(){        
//        buscarTotalesGC_Cob();
//        setMensaje("#mensajeAEN_Mac","","");
        if(!camposVaciosGC_Cob())
        buscarTotalesGC_Cob();
    });
    
    $("#btnImprimirTotalGC_Cob").click(function(){  
        imprimirTotalesGC_Cob();
    });
    
    $("#btnGuardarDetalleGC_Cob").click(function(){  
        guardarDetalleVerificacionGC_Cob();
    });
    
    $("#btnImprimirDetalleGC_Cob").click(function(){  
        imprimirDetalleGC_Cob();
    });
    
    $("#btnBuscarSeguimientoGC_Cob").click(function(){
        if($.trim($("#txtIdGestionGC_Cob").val()).length >0) buscarSeguimientoGC_Cob()
        else setMensaje("#mensajeSeguimientoGC_Cob", "DEBE INGRESAR UN VALOR.", MSG.FRACASO);            
    });
    
    $("#btnImprimirSeguimientoGC_Cob").click(function(){  
        imprimirSeguimientoGC_Cob();
    });
    
    buscaEscogeGestionCobranza({
        input: '#txtIdGestionGC_Cob',
        btn: '#btnBuscarSeguimientoGC_Cob'
    });
    
    $("#rdoFiltrosGC_Cob").click(function(){        
        $("#mensajeGC_Cob").html("<span class='lbinfo'>SELECCIONE FILTROS</span>");
        $("#div_archivoGC_Cob").hide(100, function(){
            $("#div_filtrosGC_Cob").fadeIn(100);
            $("#txtIdProvinciaGC_Cob").focus();
        });
    });
    
    $("#rdoArchivoGC_Cob").click(function(){                
        $("#mensajeGC_Cob").html("<span class='lbinfo'>SELECCIONE ARCHIVO</span>");
        $("#div_filtrosGC_Cob").hide(100, function(){
            $("#div_archivoGC_Cob").fadeIn(100);
            $("#ficheroSuministroGestionCobranza").focus();
        });
    });
    
    $("#btnProcesarGC_Cob").click(function(){
        var prueba = [
        {
            id:"#ficheroSuministroGestionCobranza",
            descripcion:"ARCHIVO"
        }
        ];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGC_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            return;
        }
        var nombreArchivo = $("#ficheroSuministroGestionCobranza").val();
        var formatoArchivo = nombreArchivo.substring(nombreArchivo.lastIndexOf(".")+1,nombreArchivo.length);  
        if(formatoArchivo.toUpperCase()==="XLS"){
            $("#mensajeGC_Cob").html("");                        
            uploadFileGC_Cob();
            var codTipoAccion = $("#txtIdTipoCorteGPCMARCHIVO_Cob").val();
        }else{
            $("#mensajeGC_Cob").html("<span class='lbFracaso'>FORMATO DE ARCHIVO INCORRECTO. DEBE SER EXTENSI\xD3N XLS.</span>");
        }
    });
    
    $("#btnAgregarSuministrosGC_Cob").click(function(){        
        mostrarDetalleGC_Cob(); 
    });
}

function iniciarGC_Cob(){
      //asignarValorAC("#txtIdEstadoPredioGC_Cob","#txtDescEstadoPredioGC_Cob", 1);
      //asignarValorAC("#txtNumZonaGC_Cob","#txtDescZonaGC_Cob", 1); Se debe esperar a cargar provincia distrito
      asignarValorAC("#txtIdSituacionConexionAguaGC_Cob","#txtDescSituacionConexionAguaGC_Cob", 1);
      asignarValorAC("#txtIdClaseCategoriaGC_Cob","#txtDesClaseCategoriaGC_Cob", -1);
      asignarValorAC("#txtIdModoConvenioGC_Cob","#txtDesModoConvenioGC_Cob", -1);
      $("#div_archivoGC_Cob").hide();
}

function autoSeleccionaProvinciaDistrito_GC_Cob(listaProvincias, usuarioProvincia, usuarioDistrito, idCompProv, descCompProv, idCompDist,
        descCompDist, idCompSiguiente, funcionDistrito, componentes, booTodos) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: idCompProv, //"#txtIdProvinciaRep_Cat",
        descCompProvincia: descCompProv, //"#txtDescProvinciaRep_Cat",
        idCompDistrito: idCompDist, //"#txtIdDistritoRep_Cat",        
        descCompDistrito: descCompDist, //"#txtDescDistritoRep_Cat",
        idCompSiguiente: idCompSiguiente,        
        funcionDistrito: funcionDistrito,
        componentes: componentes,
        booTodos: booTodos
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function funcionAutoCompDistritoCicloSector_GC_Cob(idProvincia, componentes) {
    return function (idDistrito) {
        if (componentes.idCompCiclo !== undefined && componentes.idCompCiclo !== null)
            obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, null, true);
        if (componentes.idCompSector !== undefined && componentes.idCompSector !== null)
            obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                function (idSectorComercial) {
                    if (componentes.idCompMzna !== undefined && componentes.idCompMzna !== null)
                        obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, null, true);
                    //if (componentes.idCompZona !== undefined && componentes.idCompZona !== null)
                    //    obtenerZonas(idProvincia, idDistrito,"#txtNumZonaGC_Cob" ,"#txtDesTipoZonaGC_Cob", "#txtDescZonaGC_Cob", "#txtIdSituacionConexionAguaGC_Cob", true, null);
                }
            , true);
        if (componentes.idCompZona !== undefined && componentes.idCompZona !== null)
            obtenerZonas(idProvincia, idDistrito,"#txtNumZonaGC_Cob" ,"#txtDesTipoZonaGC_Cob", "#txtDescZonaGC_Cob", "#txtIdSituacionConexionAguaGC_Cob", true, null);
    };
}

function camposVaciosGC_Cob(){    
    var componentes = [
        {id:"#txtIdProvinciaGC_Cob", descripcion:"PROVINCIA"},
        {id:"#txtIdDistritoGC_Cob",descripcion:"DISTRITO"},
        {id:"#txtIdSectorGC_Cob",descripcion:"SECTOR"},
        {id:"#txtIdCicloGC_Cob",descripcion:"CICLO"},
        //{id:"#txtIdEstadoPredioGC_Cob",descripcion:"ESTADO_PREDIO"},
        {id:"#txtNumZonaGC_Cob",descripcion:"ZONA"},
        {id:"#txtIdSituacionConexionAguaGC_Cob",descripcion:"SITUACION_CONEXION"},
        {id:"#txtIdClaseCategoriaGC_Cob",descripcion:"CLASE_CATEGORIA"},
        {id:"#txtIdModoConvenioGC_Cob",descripcion:"MODO_CONVENIO"}
];
    var mensaje = evaluarCamposVacios(componentes);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeGC_Cob","CAMPOS FALTANTES: "+mensaje,MSG.FRACASO);
        return true;
    }
    return false;
}

function buscarTotalesGC_Cob(){
    var recibosVencidos = $("#chkRecibosVencidosGC_Cob").is(":checked");
    ajaxGeneral("gestionCobranzaTotales.htm",{
        idProvincia: $("#txtIdProvinciaGC_Cob").val(),
        idDistrito: $("#txtIdDistritoGC_Cob").val(),
        idSector: $("#txtIdSectorGC_Cob").val(),
        idCiclo: $("#txtIdCicloGC_Cob").val(),
        //idEstadoPredioT: $("#txtIdEstadoPredioGC_Cob").val(), Siempre mostrará los reales (1)
        numZona: $("#txtNumZonaGC_Cob").val(),
        idSituacionConaguaT : $("#txtIdSituacionConexionAguaGC_Cob").val(),
        idClaseCategoriaT: $("#txtIdClaseCategoriaGC_Cob").val(),
        idModoConvenioT: $("#txtIdModoConvenioGC_Cob").val(),
        deudaMinima: $("#txtDeudaMinimaGC_Cob").val(),
        recibosVencidos: recibosVencidos
//          idProvincia: 1, idDistrito: 1, idSector: -1, idCiclo: 0, idEstadoPredioT: -1, idSituacionConaguaT : -1, idClaseCategoriaT: 1, idModoConvenioT: 1
    },function(){        
        setMensaje("#mensajeGC_Cob","CONSULTANDO...", 2);
        $("#tablaTotalesGC_Cob").clearGridData();
        $("#tablaDetalleGC_Cob").clearGridData();
        $("#btnImprimirDetalleGC_Cob").button("option","disabled",true);
        adcoui("#btnBuscarGC_Cob", false);
        $(".clLblDetalle").html("");        
        $("#tabsGC_Cob").tabs({selected:[0]});
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            var gestionCobranzaTotales = JSON.parse(datare);
            llenarParametrosReporteTotales();
            agregarFilaTotalesTabla(gestionCobranzaTotales);
            $("#mensajeGC_Cob").html(mensaje);            
            $("#tablaTotalesGC_Cob").jqGrid('setGridParam',{data: gestionCobranzaTotales});
            $("#tablaTotalesGC_Cob").trigger('reloadGrid');                        
            $("#btnGuardarDetalleGC_Cob").button('option','disabled',false);
        },function(mensaje){
            $("#mensajeGC_Cob").html(mensaje);            
        },function(mensaje){
            $("#mensajeGC_Cob").html(mensaje);            
        });  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeGC_Cob").html(mensaje);        
    },function(){
        adcoui("#btnBuscarGC_Cob", true);                
    });
}

function crearTablaTotalGC_Cob(){
    $("#tablaTotalesGC_Cob").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 740,
        rowNum: 20,
        rowList: [20, 50],
        colNames: ['Id Provincia', 'id Distrito', 'Provincia', 'Distrito', 'Sector', 'ID Categoria', 'Cat.', 'Sum.', 'Deuda', 'Sum.', 'Deuda', 'Sum.', 'Deuda', 'Sum.', 'Deuda', 'Sum.', 'Deuda', 'Jud S', 'Jud D', 'Total Suministo', 'Total Deuda'],
        colModel: [
            {name: 'idProvincia', index: 'idProvincia', width:2, align:'center', hidden: true}, // 0
            {name: 'idDistrito', index: 'idDistrito', width:2, align:'center', hidden: true},
            {name: 'descripcionProvincia', index: 'descripcionProvincia', width:2, align:'center', hidden: true},
            {name: 'descripcionDistrito', index: 'descripcionDistrito', width:2, align:'center'},
            {name: 'idSector', index: 'idSector', width: 1.5, align: 'center', sorttype: 'int'},
            {name: 'idCategoria', index: 'idCategoria', width:2, align:'center', hidden: true},
            {name: 'descripcionCategoria', index: 'descripcionCategoria', width:2.5, align:'center'}, // 5            
            {name: 'unMS', index: 'unMS', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'},
            {name: 'unMD', index: 'unMD', width: 2, align: 'right', sorttype: 'numeric'},
            {name: 'dosMS', index: 'dosMS', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'},
            {name: 'dosMD', index: 'dosMD', width: 2, align: 'right', sorttype: 'numeric'}, // 10
            {name: 'tresMS', index: 'tresMS', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'},
            {name: 'tresMD', index: 'tresMD', width: 2, align: 'right', sorttype: 'numeric'},
            {name: 'cuatroASeisMS', index: 'cuatroASeisMS', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'},
            {name: 'cuatroASeisMD', index: 'cuatroASeisMD', width: 2, align: 'right', sorttype: 'numeric'},
            {name: 'masDeSeisMS', index: 'masDeSeisMS', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'},//15
            {name: 'masDeSeisMD', index: 'masDeSeisMD', width: 2, align: 'right', sorttype: 'numeric'},
            {name: 'judicialS', index: 'judicialS', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'}, 
            {name: 'judicialD', index: 'judicialD', width: 2, align: 'right', sorttype: 'numeric'},
            {name: 'totalS', index: 'totalS', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'},
            {name: 'totalD', index: 'totalD', width: 2, align: 'right', sorttype: 'numeric'} //20         
        ],
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            console.log("rowid: " + rowid); console.log("iCol: " + iCol); console.log("cellContent: " + cellcontent);            
            cargarDetalleGC_Cob(rowid, iCol, cellcontent);
                
        },
        pager: "#pTablaTotalGC_Cob",
        viewrecords: true,
        hidegrid: false,
        //sortable: false,
        caption: "GESTION DE COBRANZA"
    });
    insertarColumnaGrupoHeader("#tablaTotalesGC_Cob",
        creaArrayGroupHeader(
            [
            "unMS",2,"1 mes",
            "dosMS",2,"2 meses",
            "tresMS",2,"3 meses",
            "cuatroASeisMS",2,"4 a 6 meses",
            "masDeSeisMS",2,"Mayor a 6 meses"
            ])
    );
    
    $("#tablaTotalesGC_Cob").trigger('reloadGrid');
    $.addBtnImprimir("#tablaTotalesGC_Cob");
}

function cargarDetalleGC_Cob(rowid, iCol, cellcontent){    
    var numeroFilas = $("#tablaTotalesGC_Cob").getGridParam('data').length;
    if(esColumnaDetalle(iCol) && cellcontent>0){
        var detalleFila = $("#tablaTotalesGC_Cob").getRowData(rowid);                        
        var mensajeDetalle = "";
        var numCaso;
        switch (iCol){
            case 7:
                mensajeDetalle = "SUMINISTROS CON 1 MES DE DEUDA";
                numCaso = 1; // 11: cuando el valor seleccionado es el totalizado                                    
                break;
            case 9:
                mensajeDetalle = "SUMINISTROS CON 2 MESES DE DEUDA";                
                numCaso = 2;
                break;
            case 11:
                mensajeDetalle = "SUMINISTROS CON 3 MESES DE DEUDA";
                numCaso = 3;
                break;
            case 13:
                mensajeDetalle = "SUMINISTROS CON 4 A 6 MESES DE DEUDA";
                numCaso = 4;
                break;
            case 15:
                mensajeDetalle = "SUMINISTROS CON MAS DE 6 MESES DE DEUDA";
                numCaso = 5;
                break;            
            case 17:
                mensajeDetalle = "SUMINISTROS CON RECIBO EN JUDICIAL";
                numCaso = 6;
                break;            
            case 19:
                mensajeDetalle = "TODOS LOS SUMINISTROS";
                numCaso = 7;
                break;            
        }        
        $("#hddIdProvinciaDetGC_Cob").val(detalleFila.idProvincia);
        $("#hddIdDistritoDetGC_Cob").val(detalleFila.idDistrito);
        $("#hddIdCategoriaDetGC_Cob").val(detalleFila.idCategoria);
        $("#hddIdSectorDetGC_Cob").val(detalleFila.idSector);
        $("#hddNumCasoDetGC_Cob").val(numCaso);
        $("#hddDesCasoDetGC_Cob").val(mensajeDetalle);        
        $("#hddFlagTotalizadoDetGC_Cob").val(numeroFilas == rowid);        
        $("#hddParametrosDetGC_Cob").val(
            "PROVINCIA: " + detalleFila.descripcionProvincia + " - " +
            "DISTRITO: " + detalleFila.descripcionDistrito + " - " +
            "CATEGORIA: " + detalleFila.descripcionCategoria + " <br/> " +
            "SECTOR: " + detalleFila.idSector + " - " +
            "ZONA: " + ($("#txtDesTipoZonaGC_Cob").val() + " " + $("#txtDescZonaGC_Cob").val()) + " - " +
            "DEUDA MINIMA: " + $("#txtDeudaMinimaGC_Cob").val() + " - " +
            "CASO: " + mensajeDetalle
        );
        
        $("#hddMensajeDetalleGC_Cob").val(mensajeDetalle);                        
        mostrarDetalleGC_Cob();        
        
    }else{
        if(cellcontent === '0')setMensaje("#mensajeGC_Cob", "NO HAY DETALLE PARA MOSTRAR", MSG.FRACASO);
    } 
}

function creaTablaDetalleGC_Cob() {    
    var c = ['Seleccionado', 'Suminisro', 'Cod. Cat.', 'Id Cliente', 'Cliente', 'Direccion Predio', 'Medidor', 'Mes. Deu.', 'Mon. Deu.', 'Mon. Inc.', 'Mon Reb.', 'Saldo']; //, 'Ult. Imp. Cierre'];
    var cn = [
        {name: 'flagSeleccionado', index: 'flagSeleccionado', width: 10, hidden: true},
        {name: 'numInscripcion', index: 'numInscripcion', width: 60, align: 'center', search:true},
        {name: 'codCatastral', index: 'codCatastral', width: 90, align: 'center', search:true, sorttable:false},
        {name: 'idCliente', index: 'idCliente', width: 50, align: 'center', search:true},               
        {name: 'nombreCliente', index: 'nombreCliente', width: 170, align: 'center', search:true},
        {name: 'direccionPredio', index: 'direccionPredio', width: 170, align: 'center', search:true},
        {name: 'idMedidor', index: 'idMedidor', width: 70, align: 'center', search:true},
        {name: 'mesesDeuda', index: 'mesesDeuda', width: 50, align: 'center', search:true, sorttype: 'int'},
        {name: 'montoDeuda', index: 'montoDeuda', width: 50, align: 'right', search:true, sorttype: 'number'},
        {name: 'montoIncremento', index: 'montoIncremento', width: 50, align: 'right', search:true, sorttype: 'number'},
        {name: 'montoRebaja', index: 'montoRebaja', width: 50, align: 'right', search:true, sorttype: 'number'},
        {name: 'saldo', index: 'saldo', width: 50, align: 'right', search:true, sorttype: 'number'} //,
//        {name: 'ultimoImpedimentoCierre', index: 'ultimoImpedimentoCierre', width: 73, align: 'center', search:true}
    ];
    var lastSel;
    jQuery("#tablaDetalleGC_Cob").jqGrid({
        colNames: c,
        colModel: cn,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        width: 740,
        height: 300,
        rowNum: 20, 
        rowList: [10,20,30],
        caption: 'Detalle',
        //sortname: 'codCatastral',
        //sortorder: 'asc',        
        scrollrows: false,
        viewrecords: true,
        viewGrid: true,
        multiselect: true,
        pager: $("#pTablaDetalleGC_Cob"),      
        loadComplete: function(){         
            //console.log("loadComplete");
            //if($("#hddSelectionAllGC_Cob").val() === "true") {
                //console.log("#hddSelectionAllGC_Cob.val(): " + $("#hddSelectionAllGC_Cob").val());                
                $("#cb_"+($("#tablaDetalleGC_Cob")[0].id)).attr('checked', $("#hddSelectionAllGC_Cob").val() === "true");
                var ids = $("#tablaDetalleGC_Cob").jqGrid('getDataIDs'); // IDS DE LAS FILAS QUE SE VEN EN LA PAGINA                
                var numeroPaginas = $("#tablaDetalleGC_Cob").getGridParam('lastpage');
                var numeroPaginaActual = $("#tablaDetalleGC_Cob").getGridParam('page');
                var numeroFilasPorPagina= $("#tablaDetalleGC_Cob").getGridParam('rowNum');
                
                for (var i=0; i < ids.length; i++) {                    
                    var indiceCalculado = Number(i+1) + Number(numeroFilasPorPagina*(numeroPaginaActual-1)) - 1;
                    if(listaDetalle[indiceCalculado].flagSeleccionado) $("#tablaDetalleGC_Cob").jqGrid('setSelection',ids[i], true);                    
                }
            //}            
        },
        onSelectRow: function (id, status) {
//            console.log("onSelectRow" + " - " + id + " - " + status);
            if (id && id !== lastSel) {
                jQuery("#tablaDetalleGC_Cob").saveRow(lastSel, true, 'clientArray');
                jQuery("#tablaDetalleGC_Cob").editRow(id, true);
            }
            lastSel = id;            
            seleccionaDeseleccionaFilaTablaDetalleGC_Cob(id, status);
        },
        onSelectAll: function(rowid, status){
//            console.log("onSelectAll" + " - " + rowid + " - " + status);
            $("#hddSelectionAllGC_Cob").val(status);
            seleccionaDeseleccionaTodoTablaDetalleGC_Cob(status);
        },
        ondblClickRow:function(rowid, iRow, iCol, e){
            console.log("rowid: " + rowid); console.log("iRow: " + iRow); console.log("iCol: " + iCol);
        } 
    });  
    $.addBtnImprimir("#tablaDetalleGC_Cob");
    $.addFuncBuscar("#tablaDetalleGC_Cob");
    $("#gbox_tablaDetalleGC_Cob").addClass("centro");
    $("#tablaDetalleGC_Cob").trigger('reloadGrid');
}

function creaTablaSeguimientoGC_Cob() {    
    var c = ['Suminisro', 'Id Cliente','Nombre Cliente', 'Mes. Deu. Inicial', 'Saldo Inicial', 'Mes. Deu. Actual', 'Saldo Actual', 'Deuda cancelada', 'Eficiencia'];
    var cn = [
        {name: 'numInscripcion', index: 'numInscripcion', width: 50, align: 'center', search:true},
        {name: 'idCliente', index: 'idCliente', width: 50, align: 'center', search:true},
        {name: 'nombreCliente', index: 'nombreCliente', width: 150, align: 'center', search:true},
//        {name: 'direccionPredio', index: 'direccionPredio', width: 100, align: 'center', search:true},
        {name: 'mesesDeudaInicial', index: 'mesesDeudaInicial', width: 75, align: 'center', search:true, sorttype: 'int'},
        {name: 'saldoInicial', index: 'saldoInicial', width: 75, align: 'right', search:true, sorttype: 'number'},
        {name: 'mesesDeudaActual', index: 'mesesDeudaActual', width: 75, align: 'center', search:true, sorttype: 'int'},
        {name: 'saldoActual', index: 'saldoActual', width: 75, align: 'right', search:true, sorttype: 'number'},
        {name: 'deudaCancelada', index: 'deudaCancelada', width: 75, align: 'right', search:true, sorttype: 'number'},
        {name: 'eficienciaIndividual', index: 'eficienciaIndividual', width: 70, align: 'right', search:true, sorttype: 'number'}        
    ];
    var lastSel;
    jQuery("#tablaSeguimientoGC_Cob").jqGrid({
        colNames: c,
        colModel: cn,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        width: 740,
        height: 300,
        rowNum: 20, 
        rowList: [10,20,30],
        caption: 'SEGUIMIENTO',
        //sortname: 'codCatastral',
        //sortorder: 'asc',        
        scrollrows: false,
        viewrecords: true,
        viewGrid: true,
        pager: $("#pTablaSegumientoGC_Cob"),      
        
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                jQuery("#tablaSeguimientoGC_Cob").saveRow(lastSel, true, 'clientArray');
                jQuery("#tablaSeguimientoGC_Cob").editRow(id, true);
            }
            lastSel = id;
        },
        ondblClickRow:function(rowid, iRow, iCol, e){
            console.log("rowid: " + rowid); console.log("iRow: " + iRow); console.log("iCol: " + iCol);
        } 
    });
    
    insertarColumnaGrupoHeader("#tablaSeguimientoGC_Cob",
        creaArrayGroupHeader(
            [
            "numInscripcion",5,"INFORMACI\xD3N DEL CLIENTE",
            "mesesDeudaActual",4,"RESPUESTA"            
            ])
    );
    $.addBtnImprimir("#tablaSeguimientoGC_Cob");
    $.addFuncBuscar("#tablaSeguimientoGC_Cob");
    $("#gbox_tablaSeguimientoGC_Cob").addClass("centro");
    $("#tablaSeguimientoGC_Cob").trigger('reloadGrid');
}

function mostrarParametrosDetalleGC_Cob(){
    $("#lblProvinciaGC_Cob").html($("#txtDescProvinciaGC_Cob").val());
    $("#lblDistritoGC_Cob").html($("#txtDescDistritoGC_Cob").val());
    $("#lblSectorGC_Cob").html($("#txtDescSectorGC_Cob").val());
    $("#lblCicloGC_Cob").html($("#txtDescCicloGC_Cob").val());
    //$("#lblEstadoPredioGC_Cob").html($("#txtDescEstadoPredioGC_Cob").val());
    $("#lblZonaGC_Cob").html($("#txtDesTipoZonaGC_Cob").val() + " " + $("#txtDescZonaGC_Cob").val());
    $("#lblSituacionConexionAguaGC_Cob").html($("#txtDescSituacionConexionAguaGC_Cob").val());
    $("#lblClaseCategoriaGC_Cob").html($("#txtDesClaseCategoriaGC_Cob").val()); 
    $("#lblModoConvenioGC_Cob").html($("#txtDesModoConvenioGC_Cob").val());
    $("#lblDeudaMinimaGC_Cob").html($("#txtDeudaMinimaGC_Cob").val());
    $("#lblNumCasoGC_Cob").html($("#hddNumCasoDetGC_Cob").val());
}

function esColumnaDetalle(idCol){
    var isColDetalle = false;
    var colDetalle = [7,9,11,13,15,17,19]; //Columnas de número de suministro que se puede ver el detalle
    for (i = 0; i < colDetalle.length; i++)
        if(colDetalle[i]===idCol) isColDetalle = true;                        
    return isColDetalle;
}

function llenarParametrosReporteTotales(){
    $("#hddIdProvinciaTotGC_Cob").val( $("#txtIdProvinciaGC_Cob").val());
    $("#hddIdDistritoTotGC_Cob").val($("#txtIdDistritoGC_Cob").val());
    $("#hddIdSectorTotGC_Cob").val($("#txtIdSectorGC_Cob").val());
    $("#hddIdCicloTotGC_Cob").val($("#txtIdCicloGC_Cob").val());
    //$("#hddIdEstadoPredioTotGC_Cob").val($("#txtIdEstadoPredioGC_Cob").val());
    $("#hddNumZonaGC_Cob").val($("#txtNumZonaGC_Cob").val());
//    $("#hddIdTipoZonaGC_Cob").val($("#txtIdTipoZonaGC_Cob").val());
    $("#hddIdSituacionConaguaTotGC_Cob").val($("#txtIdSituacionConexionAguaGC_Cob").val());
    $("#hddIdClaseCategoriaTotGC_Cob").val($("#txtIdClaseCategoriaGC_Cob").val()); 
    $("#hddIdModoConvenioTotGC_Cob").val($("#txtIdModoConvenioGC_Cob").val());
    $("#hddDeudaMinimaTotGC_Cob").val($("#txtDeudaMinimaGC_Cob").val());
    $("#hddParametrosTotGC_Cob").val(
            "PROVINCIA: " + $("#txtDescProvinciaGC_Cob").val() + " - " +
            "DISTRITO: " + $("#txtDescDistritoGC_Cob").val() + " - " +
            "SECTOR: " + $("#txtDescSectorGC_Cob").val() + " - " +
            "CICLO: " + $("#txtDescCicloGC_Cob").val() + " - " +
            //"ESTADO PREDIO: " + $("#txtDescEstadoPredioGC_Cob").val() + "- " +
            "ZONA: " + $("#txtDesTipoZonaGC_Cob").val() + " " + $("#txtDescZonaGC_Cob").val() + " <br/> " +
            "SITUACION CONEXION AGUA: " + $("#txtDescSituacionConexionAguaGC_Cob").val() + " - " +
            "CLASE CATEGORIA: " + $("#txtDesClaseCategoriaGC_Cob").val() + " - " +
            "MODO CONVENIO: " + $("#txtDesModoConvenioGC_Cob").val() + " - " + 
            "DEUDA MINIMA: " + $("#txtDeudaMinimaGC_Cob").val()
    );    
}

function buscarDetalleGC_Cob(){    
    var recibosVencidos = $("#chkRecibosVencidosGC_Cob").is(":checked");
    ajaxGeneral("gestionCobranzaDetalle.htm",{
        idProvincia: $("#hddIdProvinciaDetGC_Cob").val(),
        idDistrito: $("#hddIdDistritoDetGC_Cob").val(),
        idCategoria: $("#hddIdCategoriaDetGC_Cob").val(),
        idSector: $("#hddIdSectorDetGC_Cob").val(),        
        numCaso: $("#hddNumCasoDetGC_Cob").val(),
        flagTotalizado: $("#hddFlagTotalizadoDetGC_Cob").val(),
        flagArchivo: $("#rdoArchivoGC_Cob").is(":checked"),
        suministros: ($("#rdoArchivoGC_Cob").is(":checked") ? JSON.stringify(obtenerSuministrosTablaArchivoGC_Cob()) : null), //obtenerSuministrosTablaArchivoGC_Cob
        recibosVencidos: recibosVencidos
    },function(){        
        setMensaje("#mensajeDetalleGC_Cob", "CARGANDO DETALLE...", MSG.INFO);
        $("#tablaDetalleGC_Cob").clearGridData();        
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            var gestionCobranzaDetalle = JSON.parse(datare);
            setMensaje("#mensajeDetalleGC_Cob", $("#rdoArchivoGC_Cob").is(":checked") ? "SE CARGARON SUMINISTROS CORRECTAMENTE" : $("#hddMensajeDetalleGC_Cob").val(), MSG.INFO2);//ya se carga al abrir el dialog           
            listaDetalle = gestionCobranzaDetalle;
            $("#tablaDetalleGC_Cob").jqGrid('setGridParam',{data: gestionCobranzaDetalle});
            $("#tablaDetalleGC_Cob").trigger('reloadGrid');
            $("#btnGuardarDetalleGC_Cob").button('option','disabled',false);
            //llenarParametrosReporteDetalle(); Ya se setea parametros cuando se selecciona
        },function(mensaje){
            $("#mensajeDetalleGC_Cob").html(mensaje);            
        },function(mensaje){
            $("#mensajeDetalleGC_Cob").html(mensaje);            
        });  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeDetalleGC_Cob").html(mensaje);        
    },function(){
        
    });    
}

function imprimirTotalesGC_Cob(){
    
    var data = $("#tablaTotalesGC_Cob").getGridParam('data');    
    if (data.length === 0) {
        setMensaje("#mensajeGC_Cob","TABLA VAC\xCDA.", 3);
        return;
    }
    
    var arrayParametersGC_Cob = [
        { id: "#hddIdProvinciaTotGC_Cob", descripcion: "ID_PROVINCIA", tipoDato: TIPO_DATO.INTEGER, key: "id_provincia" },
        { id: "#hddIdDistritoTotGC_Cob", descripcion: "ID_DISTRITO", tipoDato: TIPO_DATO.INTEGER, key: "id_distrito" },
        { id: "#hddIdSectorTotGC_Cob", descripcion: "ID_SECTOR", tipoDato: TIPO_DATO.INTEGER, key: "id_sector" },
        { id: "#hddIdCicloTotGC_Cob", descripcion: "ID_CICLO", tipoDato: TIPO_DATO.INTEGER, key: "id_ciclo" },
        //{ id: "#hddIdEstadoPredioTotGC_Cob", descripcion: "ID_ESTADO_PREDIO", tipoDato: TIPO_DATO.STRING, key: "id_estado_predio_t" },
        { id: "#hddNumZonaGC_Cob", descripcion: "NUM_ZONA", tipoDato: TIPO_DATO.INTEGER, key: "num_zona" },
        { id: "#hddIdSituacionConaguaTotGC_Cob", descripcion: "ID_SITUACION_CONAGUA", tipoDato: TIPO_DATO.STRING, key: "id_situacion_conaga_t" },
        { id: "#hddIdClaseCategoriaTotGC_Cob", descripcion: "ID_CLASE_CATEGORIA", tipoDato: TIPO_DATO.STRING, key: "id_clase_categoria_t" },
        { id: "#hddIdModoConvenioTotGC_Cob", descripcion: "ID_MODO_CONVENIO", tipoDato: TIPO_DATO.STRING, key: "id_modo_convenio_t" },
        { id: "#hddDeudaMinimaTotGC_Cob", descripcion: "DEUDA_MINIMA", tipoDato: TIPO_DATO.BIGDECIMAL, key: "deuda_minima" },
        { id: "#chkExcelTotalGC_Cob", descripcion: "FLAG_EXCEL", tipoDato: TIPO_DATO.BOOLEAN, key: "flag_excel", tipoComp: "checkbox"},
        { id: "#hddParametrosTotGC_Cob", descripcion: "PARAMETROS_TOTALES", tipoDato: TIPO_DATO.STRING, key: "parametros_totales"},
        { id: "#chkRecibosVencidosGC_Cob", descripcion: "RECIBOS_VENCIDOS", tipoDato: TIPO_DATO.BOOLEAN, key: "recibos_vencidos", tipoComp: "checkbox"}
    ];
    var dataReport = {        
        format: ($("#chkExcelTotalGC_Cob").is(":checked") ? "xls" : "pdf"),        
        parametros: serializeParametrosRequest(arrayParametersGC_Cob)
    };    
    $.download('generarReporteGestionCobranzaTotales.htm', $.param(dataReport), "btnImprimirTotalGC_Cob", "mensajeGC_Cob", "GENERANDO REPORTE...", "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");    
}

function imprimirDetalleGC_Cob(){        
    
    var data = $("#tablaDetalleGC_Cob").getGridParam('data');    
    if (data.length === 0) {
        setMensaje("#mensajeDetalleGC_Cob","TABLA VAC\xCDA.", 3);
        return;
    }
    
    var arrayParametersGC_Cob = [
        { id: "#hddIdProvinciaDetGC_Cob", descripcion: "ID_PROVINCIA", tipoDato: TIPO_DATO.INTEGER, key: "id_provincia"},
        { id: "#hddIdDistritoDetGC_Cob", descripcion: "ID_DISTRITO", tipoDato: TIPO_DATO.INTEGER, key: "id_distrito"},
        { id: "#hddIdCategoriaDetGC_Cob", descripcion: "ID_CATEGORIA", tipoDato: TIPO_DATO.INTEGER, key: "id_categoria"},
        { id: "#hddIdSectorDetGC_Cob", descripcion: "ID_SECTOR", tipoDato: TIPO_DATO.INTEGER, key: "id_sector"},
        { id: "#hddNumCasoDetGC_Cob", descripcion: "NUM_CASO", tipoDato: TIPO_DATO.INTEGER, key: "num_caso"},
        { id: "#chkExcelDetalleGC_Cob", descripcion: "FLAG_EXCEL", tipoDato: TIPO_DATO.BOOLEAN, key: "flag_excel", tipoComp: "checkbox"},
        { id: "#hddParametrosDetGC_Cob", descripcion: "PARAMETROS_DETALLE", tipoDato: TIPO_DATO.STRING, key: "parametros_detalle"},
        { id: "#hddIdGestionCobranzaGC_Cob", descripcion: "ID_GESTION_COBRANZA", tipoDato: TIPO_DATO.LONG, key: "id_gestion_cobranza"},
        { id: "#chkRecibosVencidosGC_Cob", descripcion: "RECIBOS_VENCIDOS", tipoDato: TIPO_DATO.BOOLEAN, key: "recibos_vencidos", tipoComp: "checkbox"}
    ];
    var dataReport = {        
        format: ($("#chkExcelDetalleGC_Cob").is(":checked") ? "xls" : "pdf"),        
        parametros: serializeParametrosRequest(arrayParametersGC_Cob)
    };
    $.download('generarReporteGestionCobranzaDetalle.htm', $.param(dataReport), "", "mensajeDetalleGC_Cob", "GENERANDO REPORTE...", "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");    
}

function guardarDetalleVerificacionGC_Cob(){
   /* 
   var data = $("#tablaDetalleGC_Cob").getGridParam('data');      
   if(data.length === 0){
        setMensaje("#mensajeDetalleGC_Cob","TABLA VAC\xCDA.", 3);        
        return;
   }else $("#dialog_guardarDetalleGC_Cob").dialog("open");
   */
    
   var data = $("#tablaDetalleGC_Cob").getGridParam('data');   
   var suministrosSeleccionados = $("#tablaDetalleGC_Cob").getGridParam('selarrrow');   
   if(data.length === 0 || suministrosSeleccionados.length === 0){
        if(data.length === 0) setMensaje("#mensajeDetalleGC_Cob","TABLA VAC\xCDA.", 3);
        else setMensaje("#mensajeDetalleGC_Cob","NO HAY NING\xDAN SUMINISTRO SELECCIONADO.", 3, true);
        return;
   }else $("#dialog_guardarDetalleGC_Cob").dialog("open");                      
   
}

function guardarDetalleEjecucionGC_Cob(){
    var recibosVencidos = $("#chkRecibosVencidosGC_Cob").is(":checked");
    var miData = new Object();
    miData.idTipoGestionCobranzaT=1; // 1: 2: notificacion 
    miData.idProvincia=$("#hddIdProvinciaTotGC_Cob").val();    
    miData.idDistrito=$("#hddIdDistritoTotGC_Cob").val();
    miData.idSector=$("#hddIdSectorTotGC_Cob").val();
    miData.idCiclo=$("#hddIdCicloTotGC_Cob").val();    
    miData.numZona=$("#hddNumZonaGC_Cob").val();
//    miData.idTipoZonaT=$("#hddIdTipoZonaGC_Cob").val();    
    miData.idSituacionConaguaT=$("#hddIdSituacionConaguaTotGC_Cob").val();    
    miData.idClaseCategoriaT=$("#hddIdClaseCategoriaTotGC_Cob").val();
    miData.idModoConvenioT=$("#hddIdModoConvenioTotGC_Cob").val();
    miData.deudaMinima=$("#hddDeudaMinimaTotGC_Cob").val();
    miData.idProvinciaDet=$("#hddIdProvinciaDetGC_Cob").val();    
    miData.idDistritoDet=$("#hddIdDistritoDetGC_Cob").val();
    miData.idCategoriaDet=$("#hddIdCategoriaDetGC_Cob").val();
    miData.idSectorDet=$("#hddIdSectorDetGC_Cob").val();
    miData.numCaso=$("#hddNumCasoDetGC_Cob").val();    
    miData.desCaso=$("#hddDesCasoDetGC_Cob").val();
    miData.flagTotalizado=$("#hddFlagTotalizadoDetGC_Cob").val();
    miData.flagArchivo=$("#rdoArchivoGC_Cob").is(":checked");
    miData.nombreArchivo= $("#rdoArchivoGC_Cob").is(":checked")?$("#hddNombreArchivoGC_Cob").val():"";
    miData.suministros=JSON.stringify(obtenerSuministrosSeleccionadosTablaDetalleGC_Cob("#tablaDetalleGC_Cob")); //obtenerSuministrosSeleccionadosTablaDetalleGC_Cob
    miData.recibosVencidos = recibosVencidos;
    ajaxGeneral("gestionCobranzaDetalleGuardar.htm", miData,
        function(){
            $("#btnGuardarDetalleGC_Cob").button('option','disabled',true);
            setMensaje("#mensajeDetalleGC_Cob", "GUARDANDO...", MSG.INFO);            
        }, function(datar){
            ejecutarSuccessDefault(datar, function(msg,data){
                var idDetalle = JSON.parse(data);
                $("#mensajeDetalleGC_Cob").html(msg);
                $("#hddIdGestionCobranzaGC_Cob").val(idDetalle);                
                $("#btnGuardarDetalleGC_Cob").button("option", "disabled", true);
                $("#btnImprimirDetalleGC_Cob").button("option", "disabled", false);
            }, function(msg){                
                $("#mensajeDetalleGC_Cob").html(msg);
                $("#btnGuardarDetalleGC_Cob").button('option','disabled',false);
            }, function(msg){
                $("#mensajeDetalleGC_Cob").html(msg);
                $("#btnGuardarDetalleGC_Cob").button('option','disabled',false);
            });
        },function(jqXHR, textStatus, mensaje){
            $("#mensajeSeguimientoGC_Cob").html(mensaje);
            $("#btnGuardarDetalleGC_Cob").button('option','disabled',false);
        },function(){            
        });
}

function mostrarDetalleGC_Cob(){
        $("#tabsGC_Cob").tabs({selected:[1]});
        if($("#rdoArchivoGC_Cob").is(":checked")) $("#hddParametrosDetGC_Cob").val("ARCHIVO " + $("#hddNombreArchivoGC_Cob").val());
        else mostrarParametrosDetalleGC_Cob();
        buscarDetalleGC_Cob();
        //imprimirDetalleGC_Cob();
}

function obtenerSuministrosParaSeguimientoGC_Cob(){
    var suministros=[];
    var listaSuministros = $("#tablaDetalleGC_Cob").getGridParam('data');
    for(var i in listaSuministros){
        suministros.push({
                numSuministro : listaSuministros[i].numInscripcion
            });
    }
    return suministros;
}

function buscarSeguimientoGC_Cob(){
    var recibosVencidos = $("#chkRecibosVencidosGC_Cob").is(":checked");
    ajaxGeneral("gestionCobranzaSeguimiento.htm",{        
        idGestionCobranza: $("#txtIdGestionGC_Cob").val(),
        recibosVencidos: recibosVencidos
    },function(){        
        setMensaje("#mensajeSeguimientoGC_Cob", "BUSCANDO SEGUIMIENTO...", MSG.INFO);
        $("#tablaSeguimientoGC_Cob").clearGridData();
        $("#btnBuscarSeguimientoGC_Cob").button('option','disabled',true);
        $(".clLblSeguimiento").html("");
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,data){
            var to_GestionCobranzaSeguimientoLista = JSON.parse(data);
            setMensaje("#mensajeSeguimientoGC_Cob", mensaje, MSG.INFO2);
            llenarParametrosDetalleSeguimiento(to_GestionCobranzaSeguimientoLista);
            $("#tablaSeguimientoGC_Cob").jqGrid('setGridParam',{data: to_GestionCobranzaSeguimientoLista});
            $("#tablaSeguimientoGC_Cob").trigger('reloadGrid');            
            
        },function(mensaje){
            $("#mensajeSeguimientoGC_Cob").html(mensaje);            
        },function(mensaje){
            $("#mensajeSeguimientoGC_Cob").html(mensaje);            
        });  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeSeguimientoGC_Cob").html(mensaje);        
    },function(){
        $("#btnBuscarSeguimientoGC_Cob").button('option','disabled',false);        
    });    
}

function llenarParametrosDetalleSeguimiento(to_GestionCobranzaSeguimientoLista){
    //En todo el resulset se trate datos generales(parametros). Se obtiene el primero ([0]) para acceder a él
    $("#hddIdGestionCobranzaSegGC_Cob").val($("#txtIdGestionGC_Cob").val());    
    
    if(to_GestionCobranzaSeguimientoLista[0].flagArchivo){
                
        $("#lblProvinciaDetalleSegGC_Cob").html("");    
        $("#lblDistritoDetalleSegGC_Cob").html("");
        $("#lblSectorDetalleSegGC_Cob").html("");
        $("#lblZonaSegGC_Cob").html("");
        $("#lblCategoriaDetalleSegGC_Cob").html("");        
        $("#lblDeudaMinimaDetalleSegGC_Cob").html("");
        $("#lblDesCasoDetalleSegGC_Cob").html("");
//        $("#lblFechaRegistroDetalleSegGC_Cob").html("");    
//        $("#lblEficienciaTotalSegGC_Cob").html("");    
        $("#lblNombreArchivoSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].nombreArchivo);

        $("#hddParametrosSegGC_Cob").val(
            "ARCHIVO: " +  to_GestionCobranzaSeguimientoLista[0].nombreArchivo + " - " +
            "FECHA REGISTRO: " + to_GestionCobranzaSeguimientoLista[0].fechaRegistro
        );

    }else{        
        $("#lblProvinciaDetalleSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].desProvincia);
        $("#lblDistritoDetalleSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].desDistrito);
        $("#lblSectorDetalleSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].idSector);
        $("#lblZonaSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].zona);
        $("#lblCategoriaDetalleSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].desCategoria);        
        $("#lblDeudaMinimaDetalleSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].deudaMinima);
        $("#lblDesCasoDetalleSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].desCaso);
//        $("#lblFechaRegistroDetalleSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].fechaRegistro);    
//        $("#lblEficienciaTotalSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].eficienciaTotal);    

        $("#hddParametrosSegGC_Cob").val(
            "ID GESTIÓN: " +  $("#hddIdGestionCobranzaSegGC_Cob").val() + " - " +
            "PROVINCIA: " + to_GestionCobranzaSeguimientoLista[0].desProvincia + " - " +
            "DISTRITO: " + to_GestionCobranzaSeguimientoLista[0].desDistrito + " - " +
            "SECTOR: " + to_GestionCobranzaSeguimientoLista[0].idSector + " - " +
            "ZONA: " + to_GestionCobranzaSeguimientoLista[0].zona + " <br/> " +        
            "CATEGORIA: " + to_GestionCobranzaSeguimientoLista[0].desCategoria + " - " +
            "DEUDA MINIMA: " + to_GestionCobranzaSeguimientoLista[0].deudaMinima + " - " +        
            "CASO: " + to_GestionCobranzaSeguimientoLista[0].desCaso + " - " + 
            "FECHA REGISTRO: " + to_GestionCobranzaSeguimientoLista[0].fechaRegistro
        );
    }
    $("#lblFechaRegistroDetalleSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].fechaRegistro);
    $("#lblEficienciaTotalSegGC_Cob").html(to_GestionCobranzaSeguimientoLista[0].eficienciaTotal);
}

function imprimirSeguimientoGC_Cob(){        
    
    var data = $("#tablaSeguimientoGC_Cob").getGridParam('data');    
    if (data.length === 0) {
        setMensaje("#mensajeSeguimientoGC_Cob","TABLA VAC\xCDA.", 3);
        return;
    }
    
    var arrayParametersGC_Cob = [
//        { id: "#hddIdProvinciaDetGC_Cob", descripcion: "ID_PROVINCIA", tipoDato: TIPO_DATO.INTEGER, key: "id_provincia"},
//        { id: "#hddIdDistritoDetGC_Cob", descripcion: "ID_DISTRITO", tipoDato: TIPO_DATO.INTEGER, key: "id_distrito"},
        { id: "#chkExcelDetalleGC_Cob", descripcion: "FLAG_EXCEL", tipoDato: TIPO_DATO.BOOLEAN, key: "flag_excel", tipoComp: "checkbox"},
        { id: "#hddIdGestionCobranzaSegGC_Cob", descripcion: "ID_GESTION_COBRANZA", tipoDato: TIPO_DATO.LONG, key: "id_gestion_cobranza"},
        { id: "#hddParametrosSegGC_Cob", descripcion: "PARAMETROS_DETALLE", tipoDato: TIPO_DATO.STRING, key: "parametros_seguimiento"},
        { id: "#chkRecibosVencidosGC_Cob", descripcion: "RECIBOS_VENCIDOS", tipoDato: TIPO_DATO.BOOLEAN, key: "recibos_vencidos", tipoComp: "checkbox"}
    ];
    var dataReport = {        
        format: ($("#chkExcelSeguimientoGC_Cob").is(":checked") ? "xls" : "pdf"),        
        parametros: serializeParametrosRequest(arrayParametersGC_Cob)
    };
    $.download('generarReporteGestionCobranzaSeguimiento.htm', $.param(dataReport), "", "mensajeSeguimientoGC_Cob", "GENERANDO REPORTE...", "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");    
}

function agregarFilaTotalesTabla(gestionCobranzaTotales){
    var cantidadFilas = gestionCobranzaTotales.length;        
    gestionCobranzaTotales.push({
        idProvincia: $("#hddIdProvinciaTotGC_Cob").val(),
        idDistrito: $("#hddIdDistritoTotGC_Cob").val(),
        idCategoria: -1, //no se puede tomar valor del campo Clase Categoria, es diferente a idCategoria
        idSector: $("#hddIdSectorTotGC_Cob").val(),
        descripcionDistrito: "<strong>TOTAL</strong>",
        descripcionCategoria: "<strong>TODOS</strong>",
        unMS: gestionCobranzaTotales[0].totalUnMS,
        unMD: gestionCobranzaTotales[0].totalUnMD,
        dosMS: gestionCobranzaTotales[0].totalDosMS,
        dosMD: gestionCobranzaTotales[0].totalDosMD,
        tresMS: gestionCobranzaTotales[0].totalTresMS,
        tresMD: gestionCobranzaTotales[0].totalTresMD,
        cuatroASeisMS: gestionCobranzaTotales[0].totalCuatroASeisMS,
        cuatroASeisMD: gestionCobranzaTotales[0].totalCuatroASeisMD,
        masDeSeisMS: gestionCobranzaTotales[0].totalMasDeSeisMS,
        masDeSeisMD: gestionCobranzaTotales[0].totalMasDeSeisMD,
        judicialS: gestionCobranzaTotales[0].totalJudicialS,
        judicialD: gestionCobranzaTotales[0].totalJudicialD,
        totalS: gestionCobranzaTotales[0].totalizadoS,
        totalD: gestionCobranzaTotales[0].totalizadoD
    }); 
}

function uploadFileGC_Cob(){
    $("#btnProcesarGC_Cob").button("option","disabled",true);
    setMensaje("#mensajeGC_Cob", "SUBIENDO Y VALIDANDO ARCHIVO...", 1);
//    $("#mensajeOpGPCMARCHIVO_Cob").html("");
    $.ajax_postup({
        url:$("#flujoGC_Cob").val()+"&_eventId=uploading",
        file_ele_ids:['ficheroSuministroGestionCobranza'],            
        success:function(datar){                
            $("#divGC_Cob").html('');
            $("#divGC_Cob").html(datar);
        },
        fracaso:function(mensaje){                              
            setMensaje("#mensajeGC_Cob", mensaje, 3);
            $("#btnProcesarGC_Cob").button("option","disabled",false);
        }
    });
}

function delSuministroGC_Cob(id){
    $("#tablaSuministrosAceptadosGC_Cob").delRowData(id);
    $("#tablaSuministrosAceptadosGC_Cob").trigger('reloadGrid');
    if($("#tablaSuministrosAceptadosGC_Cob").getGridParam('records')===0){
//        $("#btnGenerarGPCMARCHIVO_Cob").button("option","disabled",true);
    } 
}

function clickCheckFiltrosGC_Cob(mensaje, colorMensaje){    
    setMensaje("#mensajeGC_Cob", mensaje, colorMensaje);    
    $("#div_filtrosGC_Cob").hide();
    $("#div_archivoGC_Cob").show();    
}
//Primera version
//function obtenerSuministrosSeleccionadosTablaDetalleGC_Cob(tabla){
//    var suministros=[];
//    var listaSuministrosSeleccionados = jQuery(tabla).jqGrid('getGridParam','selarrrow');    
//        for(var i in listaSuministrosSeleccionados){
//            suministros.push({
//                numSuministro : $(tabla).getRowData(listaSuministrosSeleccionados[i]).numInscripcion
//            });        
//        }
//        return suministros;    
//}

function obtenerSuministrosSeleccionadosTablaDetalleGC_Cob(){
    var suministros=[];    
    for(var i in listaDetalle){
        if(listaDetalle[i].flagSeleccionado) suministros.push({numSuministro : listaDetalle[i].numInscripcion});
    }
    return suministros;  
}

function obtenerSuministrosTablaArchivoGC_Cob(){
    var suministros=[];
    var listaSuministros = $("#tablaSuministrosAceptadosGC_Cob").getGridParam('data');
    for(var i in listaSuministros) suministros.push({numSuministro : listaSuministros[i].numInscripcion});    
    return suministros;  
}

function seleccionaDeseleccionaTodoTablaDetalleGC_Cob(check){
    
    for(var i in listaDetalle) listaDetalle[i].flagSeleccionado = check;  
    //console.log("listaDetalle: " + listaDetalle.toSource());
    
//    var c = 0;
//    for(var i in listaDetalle){
//        if(listaDetalle[i].flagSeleccionado) c++;
//    }    
//    console.log("cantidadSeleccionados1: " + c);
    
}

function seleccionaDeseleccionaFilaTablaDetalleGC_Cob(numeroFila, check){
        
    /* primera version */
    /*
    var fila = $("#tablaDetalleGC_Cob").getRowData(numeroFila);
    var numInscripcion = fila.numInscripcion;
    for(var i in listaDetalle)
        if(listaDetalle[i].numInscripcion.toString() === numInscripcion) listaDetalle[i].flagSeleccionado = check;           
    //console.log("listaDetalle: " + listaDetalle.toSource());
    */
    
    var numeroPaginas = $("#tablaDetalleGC_Cob").getGridParam('lastpage');
    var numeroPaginaActual = $("#tablaDetalleGC_Cob").getGridParam('page');
    var numeroFilasPorPagina= $("#tablaDetalleGC_Cob").getGridParam('rowNum');
    var indiceCalculado = Number(numeroFila) + Number(numeroFilasPorPagina*(numeroPaginaActual-1)) - 1;
    //console.log("numeroPaginas: " + numeroPaginas + " - numeroPaginaActual:" + numeroPaginaActual + " - numeroFilasPorPagina: " + numeroFilasPorPagina + " - indiceCalculado: "+ indiceCalculado);
    listaDetalle[indiceCalculado].flagSeleccionado = check;
    
//    console.log("Seleccionados: ");
//    var c = 0;
//    for(var i in listaDetalle) {
//        if(listaDetalle[i].flagSeleccionado) {
//            console.log("i: " + i + " - "+ listaDetalle[i].toSource());
//            c++;
//        }        
//    }
//    console.log("cantidadSeleccionados2: " + c);    
}


