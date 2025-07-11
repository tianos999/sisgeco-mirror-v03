/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

var listaDetalle = $("#tablaDetalleGM_Med").jqGrid("getGridParam","data");

function after_ready_cob_gestion_medicion(listaSituacionAgua, listaCategoria, listaFaseFacturacion, objPeriodo){
    crearComponentesGM_Med(listaSituacionAgua, listaCategoria, listaFaseFacturacion, objPeriodo);
    asignarEventosGM_Med();
    iniciarGM_Med();
}

function crearComponentesGM_Med(listaSituacionAgua, listaCategoria, listaFaseFacturacion, objPeriodo){
    $("#tabsGM_Med").crearTabs();
    $("#btnBuscarGM_Med").button();
    $("#btnImprimirTotalGM_Med").button();
    $("#btnGuardarDetalleGM_Med").button();
    $("#btnImprimirDetalleGM_Med").button();
    $("#btnImprimirSeguimientoGM_Med").button();
    $("#btnBuscarSeguimientoGM_Med").button();
    $("#btnProcesarGM_Med").button();
    $("#btnAgregarSuministrosGM_Med").button();
    estilizaBoton("#btnBuscarGM_Med", BTN.BUSCAR);
    estilizaBoton("#btnBuscarSeguimientoGM_Med", BTN.BUSCAR);
    estilizaBoton("#btnProcesarGM_Med", BTN.SUBIR_ARCHIVO);
    estilizaBoton("#btnAgregarSuministrosGM_Med", BTN.AGREGAR);
    estilizaFileInput($("#ficheroSuministroGestionMedicion"));
    var componentes = {
                idCompSector: "#txtIdSectorGM_Med",
                descCompSector: "#txtDescSectorGM_Med",
                idCompSigSector: "#txtIdCicloGM_Med",
                idCompCiclo: "#txtIdCicloGM_Med",
                descCompCiclo: "#txtDescCicloGM_Med",
                //idCompSigCiclo: "#txtIdEstadoPredioGM_Med"
//                idCompSigCiclo: "#txtNumZonaGM_Med" //,
                //idCompZona: "#txtNumZonaGM_Med", En Gestión medición se usará filtro zonas
                //descCompZona: "#txtDescZonaGM_Med",
                //idCompSigZona: "#txtIdSituacionConexionAguaGM_Med"
            };
    var lista_provincias_sin_todas = ((listaProvincias[0].id == 0) ? ((listaProvincias.slice()).splice(1, listaProvincias.length)) : (listaProvincias));
    autoSeleccionaProvinciaDistrito_GM_Med(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaGM_Med", "#txtDescProvinciaGM_Med", "#txtIdDistritoGM_Med", "#txtDescDistritoGM_Med", "#txtIdCicloGM_Med", funcionAutoCompDistritoCicloSector_GM_Med, componentes, false);
    
    //cargaDataAutoComp((agregaItemTodos(listaEstadoPredio)).sort(sortById), "#txtIdEstadoPredioGM_Med", "#txtDescEstadoPredioGM_Med", "#txtIdSituacionConexionAguaGM_Med", null, null, "3002");    
    cargaDataAutoComp(agregaItemTodos(listaSituacionAgua).sort(sortById), "#txtIdSituacionConexionAguaGM_Med", "#txtDescSituacionConexionAguaGM_Med", "#txtIdCategoriaGM_Med", null, null, "3003");
    //cargaDataAutoComp(agregaItemTodos(listaClaseCategoria).sort(sortById), "#txtIdClaseCategoriaGM_Med", "#txtDesClaseCategoriaGM_Med", "#txtIdModoConvenioGM_Med", null, null, "9029");    
    cargaDataAutoComp(agregaItemTodos(listaCategoria).sort(sortById), "#txtIdCategoriaGM_Med", "#txtDesCategoriaGM_Med", "#txtIdModoConvenioGM_Med");
    //cargaDataAutoComp(agregaItemTodos(listaModoConvenio).sort(sortById), "#txtIdModoConvenioGM_Med", "#txtDesModoConvenioGM_Med", "#txtVariacionGM_Med", null, null, "9030");
    cargaDataAutoComp(listaFaseFacturacion.sort(sortById), "#txtIdFaseFacturacionTGM_Med", "#txtDescFaseFacturacionTGM_Med", "#txtVariacionGM_Med", null, null, "9047");    
    
    crearTablaTotalGM_Med();
    creaTablaDetalleGM_Med();
    creaTablaSeguimientoGM_Med();
    
    /* Ya no hay dialog
     * crearDialogMensajeConfirmacion(
        "#dialog-detalleGM_Med", 
        function () {
           mostrarParametrosDetalleGM_Med();           
           buscarDetalleGM_Med();
        }, 
        function () {
            imprimirDetalleGM_Med();
        }, 
        function () {
            $("#dialog-detalleGM_Med").dialog("close");
        }, 
        null, 
        860, 
        590, 
        "IMPRIMIR", 
        "CERRAR", 
        false, 
        "DETALLE");
    */
    crearDialogMensajeConfirmacion( "#dialog_guardarDetalleGM_Med" , null, function(){
        guardarDetalleEjecucionGM_Med();
    }, null, "&#191; SEGURO DE GUARDAR DETALLE DE GESTI\xD3N DE COBRANZA ?");    

    //crearTablaSuministrosAceptados("#tablaSuministrosAceptadosGC_Cob", "#pTablaSuministrosAceptadosGC_Cob");
    
    crearPeriodo("#txtMesGM_Med", "#txtHPeriodoGM_Med", "#txtAnioGM_Med", "#txtHPeriodoGM_Med", objPeriodo, "#txtMes1GM_Med", null, 
        function(id){
            seleccionarPeriodosGM_Med(id, $("#txtAnioGM_Med").val(), objPeriodo.listaMes, objPeriodo.listaAnio);
            /*            
            $(".clPeriodoGM_Med").each(function(){
                console.log(this.id);
                
                var flagTxtEsMEs = (this.id.toString()).indexOf("Mes") !== -1;                        
                //cargaDataAutoComp(flagTxtEsMEs ? objPeriodo.listaMes : objPeriodo.listaAnio, "#"+this.id, "#txtHPeriodoGM_Med", null, null, null, flagTxtEsMEs ? '20002':'20001');        

                var periodoAnioActual = parseInt($("#txtAnioGM_Med").val()) - (parseInt(id) - parseInt($("#"+this.id).prop("defaultValue")) > 0 ? 0 : 1);
                var periodoMesActual = parseInt(id) >= 10 ? id : "0" + id;
                var periodoMesActualTxt = parseInt(periodoMesActual) - parseInt($("#"+this.id).prop("defaultValue"));                
                if(periodoMesActualTxt <= 0) periodoMesActualTxt = 12 - Math.abs(periodoMesActualTxt);        
                periodoMesActualTxt = periodoMesActualTxt >= 10 ? periodoMesActualTxt : "0" + periodoMesActualTxt;        
                asignarValorAC("#"+this.id, "#txtHPeriodoGM_Med", flagTxtEsMEs ? periodoMesActualTxt: periodoAnioActual);
                
            });
            */
        }
    );
    
    seleccionarPeriodosGM_Med(objPeriodo.periodo.mes, objPeriodo.periodo.anio, objPeriodo.listaMes, objPeriodo.listaAnio);
}

function asignarEventosGM_Med(){
    //saltoSiguiente("#txtIdCicloGM_Med", "#txtIdEstadoPredioGM_Med");
    saltoSiguiente("#txtIdCicloGM_Med", "#txtNumZonaGM_Med");
//    saltoSiguiente("#txtNumZonaGM_Med", "#txtIdSituacionConexionAguaGM_Med");
    saltoSiguiente("#txtIdSituacionConexionAguaGM_Med", "#txtIdClaseCategoriaGM_Med");
//    saltoSiguiente("#txtIdClaseCategoriaGM_Med", "#txtIdModoConvenioGM_Med");
//    saltoSiguiente("#txtIdModoConvenioGM_Med", "#txtDeudaMínimaGM_Med");
    saltoSiguiente("#txtVariacionGM_Med", "#btnBuscarGM_Med");
    saltoSiguiente("#txtIdGestionGM_Med", "#btnBuscarSeguimientoGM_Med");
    
    $("#btnBuscarGM_Med").click(function(){        
//        buscarTotalesGM_Med();
//        setMensaje("#mensajeAEN_Mac","","");
        if(!camposVaciosGM_Med())
        buscarTotalesGM_Med();
    });
    
    $("#btnImprimirTotalGM_Med").click(function(){  
        imprimirTotalesGM_Med();
    });
    
    $("#btnGuardarDetalleGM_Med").click(function(){  
        guardarDetalleVerificacionGM_Med();
    });
    
    $("#btnImprimirDetalleGM_Med").click(function(){  
        imprimirDetalleGM_Med();
    });
    
    $("#btnBuscarSeguimientoGM_Med").click(function(){
        if($.trim($("#txtIdGestionGM_Med").val()).length >0) buscarSeguimientoGM_Med()
        else setMensaje("#mensajeSeguimientoGM_Med", "DEBE INGRESAR UN VALOR.", MSG.FRACASO);            
    });
    
    $("#btnImprimirSeguimientoGM_Med").click(function(){  
        imprimirSeguimientoGM_Med();
    });
    
    buscaEscogeGestionCobranza({
        input: '#txtIdGestionGM_Med',
        btn: '#btnBuscarSeguimientoGM_Med'
    });
    
    $("#rdoFiltrosGM_Med").click(function(){        
        $("#mensajeGM_Med").html("<span class='lbinfo'>SELECCIONE FILTROS</span>");
        $("#div_archivoGM_Med").hide(100, function(){
            $("#div_filtrosGM_Med").fadeIn(100);
            $("#txtIdProvinciaGM_Med").focus();
        });
    });
    
    $("#rdoArchivoGM_Med").click(function(){                
        $("#mensajeGM_Med").html("<span class='lbinfo'>SELECCIONE ARCHIVO</span>");
        $("#div_filtrosGM_Med").hide(100, function(){
            $("#div_archivoGM_Med").fadeIn(100);
            $("#ficheroSuministroGestionMedicion").focus();
        });
    });
    
    $("#btnProcesarGM_Med").click(function(){
        var prueba = [
        {
            id:"#ficheroSuministroGestionMedicion",
            descripcion:"ARCHIVO"
        }
        ];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGM_Med").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            return;
        }
        var nombreArchivo = $("#ficheroSuministroGestionMedicion").val();
        var formatoArchivo = nombreArchivo.substring(nombreArchivo.lastIndexOf(".")+1,nombreArchivo.length);  
        if(formatoArchivo.toUpperCase()==="XLS"){
            $("#mensajeGM_Med").html("");                        
            uploadFileGM_Med();
            var codTipoAccion = $("#txtIdTipoCorteGPCMARCHIVO_Cob").val();
        }else{
            $("#mensajeGM_Med").html("<span class='lbFracaso'>FORMATO DE ARCHIVO INCORRECTO. DEBE SER EXTENSI\xD3N XLS.</span>");
        }
    });
        
    $("#btnAgregarSuministrosGM_Med").click(function(){        
        mostrarDetalleGM_Med(); 
    });    
}

function iniciarGM_Med(){
    
    //asignarValorAC("#txtIdEstadoPredioGM_Med","#txtDescEstadoPredioGM_Med", 1);
    //asignarValorAC("#txtNumZonaGM_Med","#txtDescZonaGM_Med", 1); Se debe esperar a cargar provincia distrito
    asignarValorAC("#txtIdSituacionConexionAguaGM_Med","#txtDescSituacionConexionAguaGM_Med", 1);
    //asignarValorAC("#txtIdClaseCategoriaGM_Med","#txtDesClaseCategoriaGM_Med", -1);
    asignarValorAC("#txtIdCategoriaGM_Med","#txtDesCategoriaGM_Med", -1);
//    asignarValorAC("#txtIdModoConvenioGM_Med","#txtDesModoConvenioGM_Med", -1);
    $("#div_archivoGM_Med").hide();
}

function autoSeleccionaProvinciaDistrito_GM_Med(listaProvincias, usuarioProvincia, usuarioDistrito, idCompProv, descCompProv, idCompDist,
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

function funcionAutoCompDistritoCicloSector_GM_Med(idProvincia, componentes) {
    return function (idDistrito) {
        if (componentes.idCompCiclo !== undefined && componentes.idCompCiclo !== null)
            obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, null, true);
        if (componentes.idCompSector !== undefined && componentes.idCompSector !== null)
            obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                function (idSectorComercial) {
                    if (componentes.idCompMzna !== undefined && componentes.idCompMzna !== null)
                        obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, null, true);
                    //if (componentes.idCompZona !== undefined && componentes.idCompZona !== null)
                    //    obtenerZonas(idProvincia, idDistrito,"#txtNumZonaGM_Med" ,"#txtDesTipoZonaGM_Med", "#txtDescZonaGM_Med", "#txtIdSituacionConexionAguaGM_Med", true, null);
                }
            , true);
        //En gestion medición no se usará filtros zonas
        if (componentes.idCompZona !== undefined && componentes.idCompZona !== null)
            obtenerZonas(idProvincia, idDistrito,"#txtNumZonaGM_Med" ,"#txtDesTipoZonaGM_Med", "#txtDescZonaGM_Med", "#txtIdSituacionConexionAguaGM_Med", true, null);
    };
}

function camposVaciosGM_Med(){    
    var componentes = [
        {id:"#txtIdProvinciaGM_Med",descripcion:"PROVINCIA"},
        {id:"#txtIdDistritoGM_Med",descripcion:"DISTRITO"},
        {id:"#txtIdSectorGM_Med",descripcion:"SECTOR"},
        {id:"#txtMesGM_Med",descripcion:"MES_PERIODO"},
        {id:"#txtAnioGM_Med",descripcion:"AÑO_PERIODO"},
        {id:"#txtMes1GM_Med",descripcion:"MES_PERIODO_1"},
        {id:"#txtAnio1GM_Med",descripcion:"AÑO_PERIODO_1"},
        {id:"#txtMes2GM_Med",descripcion:"MES_PERIODO_2"},
        {id:"#txtAnio2GM_Med",descripcion:"AÑO_PERIODO_2"},
        {id:"#txtMes3GM_Med",descripcion:"MES_PERIODO_3"},
        {id:"#txtAnio3GM_Med",descripcion:"AÑO_PERIODO_3"},
        {id:"#txtMes4GM_Med",descripcion:"MES_PERIODO_4"},
        {id:"#txtAnio4GM_Med",descripcion:"AÑO_PERIODO_4"},
        {id:"#txtMes5GM_Med",descripcion:"MES_PERIODO_5"},
        {id:"#txtAnio5GM_Med",descripcion:"AÑO_PERIODO_5"},
        //{id:"#txtIdEstadoPredioGM_Med",descripcion:"ESTADO_PREDIO"},
//        {id:"#txtNumZonaGM_Med",descripcion:"ZONA"},
        {id:"#txtIdSituacionConexionAguaGM_Med",descripcion:"SITUACION_CONEXION"},
//        {id:"#txtIdClaseCategoriaGM_Med",descripcion:"CLASE_CATEGORIA"},
        {id:"#txtIdCategoriaGM_Med",descripcion:"CATEGORIA"}
//        {id:"#txtIdModoConvenioGM_Med",descripcion:"MODO_CONVENIO"}
];
    var mensaje = evaluarCamposVacios(componentes);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeGM_Med","CAMPOS FALTANTES: "+mensaje,MSG.FRACASO);
        return true;
    }
    return false;
}

function buscarTotalesGM_Med(){    
    ajaxGeneral("gestionMedicionConsumosTotales.htm",{
        idProvincia: $("#txtIdProvinciaGM_Med").val(),
        idDistrito: $("#txtIdDistritoGM_Med").val(),
        idSector: $("#txtIdSectorGM_Med").val(),
        idCiclo: $("#txtIdCicloGM_Med").val(),
        idFaseFacturacionT: $("#txtIdFaseFacturacionTGM_Med").val(),
        periodos: obtenerPeriodosTextoGM_Med(),
        //idEstadoPredioT: $("#txtIdEstadoPredioGM_Med").val(), Siempre mostrará los reales (1)
//        numZona: $("#txtNumZonaGM_Med").val(),
        idSituacionConaguaT : $("#txtIdSituacionConexionAguaGM_Med").val(),
//        idClaseCategoriaT: $("#txtIdClaseCategoriaGM_Med").val(),
//        idModoConvenioT: $("#txtIdModoConvenioGM_Med").val(),
        variacion: $("#txtVariacionGM_Med").val()        
//          idProvincia: 1, idDistrito: 1, idSector: -1, idCiclo: 0, idEstadoPredioT: -1, idSituacionConaguaT : -1, idClaseCategoriaT: 1, idModoConvenioT: 1
    },function(){        
        setMensaje("#mensajeGM_Med","CONSULTANDO...", 2);
        $("#tablaTotalesGM_Med").clearGridData();
        $("#tablaDetalleGM_Med").clearGridData();
        $("#btnImprimirDetalleGM_Med").button("option","disabled",true);
        adcoui("#btnBuscarGM_Med", false);
        $(".clLblDetalle").html("");        
        $("#tabsGM_Med").tabs({selected:[0]});
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            var gestionCobranzaTotales = JSON.parse(datare);
            llenarParametrosReporteTotales();
            agregarFilaTotalesTabla(gestionCobranzaTotales);
            $("#mensajeGM_Med").html(mensaje);            
            $("#tablaTotalesGM_Med").jqGrid('setGridParam',{data: gestionCobranzaTotales});
            $("#tablaTotalesGM_Med").trigger('reloadGrid');                        
            $("#btnGuardarDetalleGM_Med").button('option','disabled',false);
        },function(mensaje){
            $("#mensajeGM_Med").html(mensaje);            
        },function(mensaje){
            $("#mensajeGM_Med").html(mensaje);            
        });  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeGM_Med").html(mensaje);        
    },function(){
        adcoui("#btnBuscarGM_Med", true);                
    });
}

function crearTablaTotalGM_Med(){
    $("#tablaTotalesGM_Med").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 740,
        rowNum: 20,
        rowList: [20, 50],
        colNames: ['Id Provincia', 'id Distrito', 'Provincia', 'Distrito', 'Sec.', 
            //'ID Categoria', 'Cat.', 
            'Ruta Lectura', 
            'C', '&#8710', '% &#8710', 'C', '&#8710', '% &#8710', 'C', '&#8710', '% &#8710', 'C', '&#8710', '% &#8710', 'C', '&#8710', '% &#8710', 'C', '&#8710', '% &#8710', 
            '&#8721; &#8710', '% &#8710', 'Sum.'],
        colModel: [
            {name: 'idProvincia', index: 'idProvincia', width:2, align:'center', hidden: true}, // 0
            {name: 'idDistrito', index: 'idDistrito', width:2, align:'center', hidden: true},
            {name: 'descripcionProvincia', index: 'descripcionProvincia', width:2, align:'center', hidden: true},
            {name: 'descripcionDistrito', index: 'descripcionDistrito', width:1, align:'center'},
            {name: 'idSector', index: 'idSector', width: 1, align: 'center', sorttype: 'int'},
            //{name: 'idCategoria', index: 'idCategoria', width:2, align:'center', hidden: true},
            //{name: 'descripcionCategoria', index: 'descripcionCategoria', width:1, align:'center'}, // 5            
            {name: 'rutaLectura', index: 'rutaLectura', width:1, align:'center'}, // 5            
            {name: 'sumatoriaConsumo5', index: 'sumatoriaConsumo5', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'},
            {name: 'sumatoriaVariacion5', index: 'sumatoriaVariacion5', width: 1.7, align: 'right', sorttype: 'numeric'},
            {name: 'porcentajeVariacion5', index: 'porcentajeVariacion5', width: 1.7, align: 'right', sorttype: 'numeric'},
            {name: 'sumatoriaConsumo4', index: 'sumatoriaConsumo4', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'},
            {name: 'sumatoriaVariacion4', index: 'sumatoriaVariacion4', width: 1.7, align: 'right', sorttype: 'numeric'}, // 10
            {name: 'porcentajeVariacion4', index: 'porcentajeVariacion4', width: 1.7, align: 'right', sorttype: 'numeric'},
            {name: 'sumatoriaConsumo3', index: 'sumatoriaConsumo3', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'},
            {name: 'sumatoriaVariacion3', index: 'sumatoriaVariacion3', width: 1.7, align: 'right', sorttype: 'numeric'},
            {name: 'porcentajeVariacion3', index: 'porcentajeVariacion3', width: 1.7, align: 'right', sorttype: 'numeric'},
            {name: 'sumatoriaConsumo2', index: 'sumatoriaConsumo2', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'},
            {name: 'sumatoriaVariacion2', index: 'sumatoriaVariacion2', width: 1.7, align: 'right', sorttype: 'numeric'},
            {name: 'porcentajeVariacion2', index: 'porcentajeVariacion2', width: 1.7, align: 'right', sorttype: 'numeric'},
            {name: 'sumatoriaConsumo1', index: 'sumatoriaConsumo1', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'},//15
            {name: 'sumatoriaVariacion1', index: 'sumatoriaVariacion1', width: 1.7, align: 'right', sorttype: 'numeric'},
            {name: 'porcentajeVariacion1', index: 'porcentajeVariacion1', width: 1.7, align: 'right', sorttype: 'numeric'},
            {name: 'sumatoriaConsumo', index: 'sumatoriaConsumo', width: 1.7, align: 'center', classes: 'btnTr', sorttype: 'int'}, 
            {name: 'sumatoriaVariacion', index: 'sumatoriaVariacion', width: 1.7, align: 'right', sorttype: 'numeric'},   
            {name: 'porcentajeVariacion', index: 'porcentajeVariacion', width: 1.7, align: 'right', sorttype: 'numeric'},
            {name: 'sumatoriaVariacionTotal', index: 'sumatoriaVariacionTotal', width: 1.7, align: 'right', sorttype: 'numeric'}, 
            {name: 'porcentajeVariacionTotal', index: 'porcentajeVariacionTotal', width: 1.7, align: 'right', sorttype: 'numeric'}, 
            {name: 'totalSuministro', index: 'totalSuministros', width: 1.7, align: 'right', sorttype: 'numeric'} // 20
        ],
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            console.log("rowid: " + rowid); console.log("iCol: " + iCol); console.log("cellContent: " + cellcontent);            
            cargarDetalleGM_Med(rowid, iCol, cellcontent);
                
        },
        pager: "#pTablaTotalGM_Med",
        viewrecords: true,
        hidegrid: false,
        //sortable: false,
        caption: "GESTION DE MEDICION"
    });
    insertarColumnaGrupoHeader("#tablaTotalesGM_Med",
        creaArrayGroupHeader(
            [
            "sumatoriaConsumo5",3,"Periodo 5",
            "sumatoriaConsumo4",3,"Periodo 4",
            "sumatoriaConsumo3",3,"Periodo 3",
            "sumatoriaConsumo2",3,"Periodo 2",
            "sumatoriaConsumo1",3,"Periodo 1",
            "sumatoriaConsumo",3,"Periodo Actual",
            "sumatoriaVariacionTotal",2,"Variacion Total"
            ])
    );
    
    $("#tablaTotalesGM_Med").trigger('reloadGrid');
    $.addBtnImprimir("#tablaTotalesGM_Med");
}

function cargarDetalleGM_Med(rowid, iCol, cellcontent){    
    var numeroFilas = $("#tablaTotalesGM_Med").getGridParam('data').length;
    if(esColumnaDetalle(iCol) && cellcontent>0){
        var detalleFila = $("#tablaTotalesGM_Med").getRowData(rowid);                        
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
        $("#hddIdProvinciaDetGM_Med").val(detalleFila.idProvincia);
        $("#hddIdDistritoDetGM_Med").val(detalleFila.idDistrito);
        $("#hddIdCategoriaDetGM_Med").val(detalleFila.idCategoria);
        $("#hddIdSectorDetGM_Med").val(detalleFila.idSector);
        $("#hddNumCasoDetGM_Med").val(numCaso);
        $("#hddDesCasoDetGM_Med").val(mensajeDetalle);        
        $("#hddFlagTotalizadoDetGM_Med").val(numeroFilas == rowid);        
        $("#hddParametrosDetGM_Med").val(
            "PROVINCIA: " + detalleFila.descripcionProvincia + " - " +
            "DISTRITO: " + detalleFila.descripcionDistrito + " - " +
            "CATEGORIA: " + detalleFila.descripcionCategoria + " <br/> " +
            "SECTOR: " + detalleFila.idSector + " - " +
//            "ZONA: " + ($("#txtDesTipoZonaGM_Med").val() + " " + $("#txtDescZonaGM_Med").val()) + " - " +
            "VARIACIÓN: " + $("#txtVariacionGM_Med").val() + " - " +
            "CASO: " + mensajeDetalle
        );
        
        $("#hddMensajeDetalleGM_Med").val(mensajeDetalle);                        
        mostrarDetalleGM_Med();        
        
    }else{
        if(cellcontent === '0')setMensaje("#mensajeGM_Med", "NO HAY DETALLE PARA MOSTRAR", MSG.FRACASO);
    } 
}

function creaTablaDetalleGM_Med() {    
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
    jQuery("#tablaDetalleGM_Med").jqGrid({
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
        pager: $("#pTablaDetalleGM_Med"),      
        loadComplete: function(){         
            //console.log("loadComplete");
            //if($("#hddSelectionAllGM_Med").val() === "true") {
                //console.log("#hddSelectionAllGM_Med.val(): " + $("#hddSelectionAllGM_Med").val());                
                $("#cb_"+($("#tablaDetalleGM_Med")[0].id)).attr('checked', $("#hddSelectionAllGM_Med").val() === "true");
                var ids = $("#tablaDetalleGM_Med").jqGrid('getDataIDs');                
                var numeroPaginas = $("#tablaDetalleGM_Med").getGridParam('lastpage');
                var numeroPaginaActual = $("#tablaDetalleGM_Med").getGridParam('page');
                var numeroFilasPorPagina= $("#tablaDetalleGM_Med").getGridParam('rowNum');
                
                for (var i=0; i < ids.length; i++) {                    
                    var indiceCalculado = Number(i+1) + Number(numeroFilasPorPagina*(numeroPaginaActual-1)) - 1;
                    if(listaDetalle[indiceCalculado].flagSeleccionado) $("#tablaDetalleGM_Med").jqGrid('setSelection',ids[i], true);                    
                }
            //}            
        },
        onSelectRow: function (id, status) {
//            console.log("onSelectRow" + " - " + id + " - " + status);
            if (id && id !== lastSel) {
                jQuery("#tablaDetalleGM_Med").saveRow(lastSel, true, 'clientArray');
                jQuery("#tablaDetalleGM_Med").editRow(id, true);
            }
            lastSel = id;            
            seleccionaDeseleccionaFilaTablaDetalleGM_Med(id, status);
        },
        onSelectAll: function(rowid, status){
//            console.log("onSelectAll" + " - " + rowid + " - " + status);
            $("#hddSelectionAllGM_Med").val(status);
            seleccionaDeseleccionaTodoTablaDetalleGM_Med(status);
        },
        ondblClickRow:function(rowid, iRow, iCol, e){
            console.log("rowid: " + rowid); console.log("iRow: " + iRow); console.log("iCol: " + iCol);
        } 
    });  
    $.addBtnImprimir("#tablaDetalleGM_Med");
    $.addFuncBuscar("#tablaDetalleGM_Med");
    $("#gbox_tablaDetalleGM_Med").addClass("centro");
    $("#tablaDetalleGM_Med").trigger('reloadGrid');
}

function creaTablaSeguimientoGM_Med() {    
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
    jQuery("#tablaSeguimientoGM_Med").jqGrid({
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
        pager: $("#pTablaSegumientoGM_Med"),      
        
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                jQuery("#tablaSeguimientoGM_Med").saveRow(lastSel, true, 'clientArray');
                jQuery("#tablaSeguimientoGM_Med").editRow(id, true);
            }
            lastSel = id;
        },
        ondblClickRow:function(rowid, iRow, iCol, e){
            console.log("rowid: " + rowid); console.log("iRow: " + iRow); console.log("iCol: " + iCol);
        } 
    });
    
    insertarColumnaGrupoHeader("#tablaSeguimientoGM_Med",
        creaArrayGroupHeader(
            [
            "numInscripcion",5,"INFORMACI\xD3N DEL CLIENTE",
            "mesesDeudaActual",4,"RESPUESTA"            
            ])
    );
    $.addBtnImprimir("#tablaSeguimientoGM_Med");
    $.addFuncBuscar("#tablaSeguimientoGM_Med");
    $("#gbox_tablaSeguimientoGM_Med").addClass("centro");
    $("#tablaSeguimientoGM_Med").trigger('reloadGrid');
}

function mostrarParametrosDetalleGM_Med(){
    $("#lblProvinciaGM_Med").html($("#txtDescProvinciaGM_Med").val());
    $("#lblDistritoGM_Med").html($("#txtDescDistritoGM_Med").val());
    $("#lblSectorGM_Med").html($("#txtDescSectorGM_Med").val());
    $("#lblCicloGM_Med").html($("#txtDescCicloGM_Med").val());
    //$("#lblEstadoPredioGM_Med").html($("#txtDescEstadoPredioGM_Med").val());
//    $("#lblZonaGM_Med").html($("#txtDesTipoZonaGM_Med").val() + " " + $("#txtDescZonaGM_Med").val());
    $("#lblSituacionConexionAguaGM_Med").html($("#txtDescSituacionConexionAguaGM_Med").val());
    $("#lblClaseCategoriaGM_Med").html($("#txtDesClaseCategoriaGM_Med").val()); 
    $("#lblModoConvenioGM_Med").html($("#txtDesModoConvenioGM_Med").val());
    $("#lblVariacionGM_Med").html($("#txtVariacionGM_Med").val());
    $("#lblNumCasoGM_Med").html($("#hddNumCasoDetGM_Med").val());
}

function esColumnaDetalle(idCol){
    var isColDetalle = false;
    var colDetalle = [7,9,11,13,15,17,19]; //Columnas de número de suministro que se puede ver el detalle
    for (i = 0; i < colDetalle.length; i++)
        if(colDetalle[i]===idCol) isColDetalle = true;                        
    return isColDetalle;
}

function llenarParametrosReporteTotales(){
    $("#hddIdProvinciaTotGM_Med").val( $("#txtIdProvinciaGM_Med").val());
    $("#hddIdDistritoTotGM_Med").val($("#txtIdDistritoGM_Med").val());
    $("#hddIdSectorTotGM_Med").val($("#txtIdSectorGM_Med").val());
    $("#hddIdCicloTotGM_Med").val($("#txtIdCicloGM_Med").val());
    //$("#hddIdEstadoPredioTotGM_Med").val($("#txtIdEstadoPredioGM_Med").val());
//    $("#hddNumZonaGM_Med").val($("#txtNumZonaGM_Med").val());
//    $("#hddIdTipoZonaGM_Med").val($("#txtIdTipoZonaGM_Med").val());
    $("#hddIdSituacionConaguaTotGM_Med").val($("#txtIdSituacionConexionAguaGM_Med").val());
//    $("#hddIdClaseCategoriaTotGM_Med").val($("#txtIdClaseCategoriaGM_Med").val()); 
//    $("#hddIdModoConvenioTotGM_Med").val($("#txtIdModoConvenioGM_Med").val());
    $("#hddVariacionTotGM_Med").val($("#txtVariacionGM_Med").val());
    $("#hddParametrosTotGM_Med").val(
            "PROVINCIA: " + $("#txtDescProvinciaGM_Med").val() + " - " +
            "DISTRITO: " + $("#txtDescDistritoGM_Med").val() + " - " +
            "SECTOR: " + $("#txtDescSectorGM_Med").val() + " - " +
            "CICLO: " + $("#txtDescCicloGM_Med").val() + " - " +
            //"ESTADO PREDIO: " + $("#txtDescEstadoPredioGM_Med").val() + "- " +
//            "ZONA: " + $("#txtDesTipoZonaGM_Med").val() + " " + $("#txtDescZonaGM_Med").val() + " <br/> " +
            "SITUACION CONEXION AGUA: " + $("#txtDescSituacionConexionAguaGM_Med").val() + " - " +
            "CLASE CATEGORIA: " + $("#txtDesClaseCategoriaGM_Med").val() + " - " +
            "MODO CONVENIO: " + $("#txtDesModoConvenioGM_Med").val() + " - " + 
            "VARIACION: " + $("#txtVariacionGM_Med").val()
    );    
}

function buscarDetalleGM_Med(){    
    
    ajaxGeneral("gestionCobranzaDetalle.htm",{
        idProvincia: $("#hddIdProvinciaDetGM_Med").val(),
        idDistrito: $("#hddIdDistritoDetGM_Med").val(),
        idCategoria: $("#hddIdCategoriaDetGM_Med").val(),
        idSector: $("#hddIdSectorDetGM_Med").val(),        
        numCaso: $("#hddNumCasoDetGM_Med").val(),
        flagTotalizado: $("#hddFlagTotalizadoDetGM_Med").val(),
        flagArchivo: $("#rdoArchivoGC_Cat").is(":checked"),
        suministros: ($("#rdoArchivoGC_Cat").is(":checked") ? JSON.stringify(obtenerSuministrosTablaArchivoGM_Med()) : null) //obtenerSuministrosTablaArchivoGM_Med
    },function(){        
        setMensaje("#mensajeDetalleGM_Med", "CARGANDO DETALLE...", MSG.INFO);
        $("#tablaDetalleGM_Med").clearGridData();        
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            var gestionCobranzaDetalle = JSON.parse(datare);
            setMensaje("#mensajeDetalleGM_Med", $("#rdoArchivoGC_Cat").is(":checked") ? "SE CARGARON SUMINISTROS CORRECTAMENTE" : $("#hddMensajeDetalleGM_Med").val(), MSG.INFO2);//ya se carga al abrir el dialog           
            listaDetalle = gestionCobranzaDetalle;
            $("#tablaDetalleGM_Med").jqGrid('setGridParam',{data: gestionCobranzaDetalle});
            $("#tablaDetalleGM_Med").trigger('reloadGrid');
            $("#btnGuardarDetalleGM_Med").button('option','disabled',false);
            //llenarParametrosReporteDetalle(); Ya se setea parametros cuando se selecciona
        },function(mensaje){
            $("#mensajeDetalleGM_Med").html(mensaje);            
        },function(mensaje){
            $("#mensajeDetalleGM_Med").html(mensaje);            
        });  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeDetalleGM_Med").html(mensaje);        
    },function(){
        
    });    
}

function imprimirTotalesGM_Med(){
    
    var data = $("#tablaTotalesGM_Med").getGridParam('data');    
    if (data.length === 0) {
        setMensaje("#mensajeGM_Med","TABLA VAC\xCDA.", 3);
        return;
    }
    
    var arrayParametersGM_Med = [
        { id: "#hddIdProvinciaTotGM_Med", descripcion: "ID_PROVINCIA", tipoDato: TIPO_DATO.INTEGER, key: "id_provincia" },
        { id: "#hddIdDistritoTotGM_Med", descripcion: "ID_DISTRITO", tipoDato: TIPO_DATO.INTEGER, key: "id_distrito" },
        { id: "#hddIdSectorTotGM_Med", descripcion: "ID_SECTOR", tipoDato: TIPO_DATO.INTEGER, key: "id_sector" },
        { id: "#hddIdCicloTotGM_Med", descripcion: "ID_CICLO", tipoDato: TIPO_DATO.INTEGER, key: "id_ciclo" },
        //{ id: "#hddIdEstadoPredioTotGM_Med", descripcion: "ID_ESTADO_PREDIO", tipoDato: TIPO_DATO.STRING, key: "id_estado_predio_t" },
        { id: "#hddNumZonaGM_Med", descripcion: "NUM_ZONA", tipoDato: TIPO_DATO.INTEGER, key: "num_zona" },
        { id: "#hddIdSituacionConaguaTotGM_Med", descripcion: "ID_SITUACION_CONAGUA", tipoDato: TIPO_DATO.STRING, key: "id_situacion_conaga_t" },
//        { id: "#hddIdClaseCategoriaTotGM_Med", descripcion: "ID_CLASE_CATEGORIA", tipoDato: TIPO_DATO.STRING, key: "id_clase_categoria_t" },
//        { id: "#hddIdModoConvenioTotGM_Med", descripcion: "ID_MODO_CONVENIO", tipoDato: TIPO_DATO.STRING, key: "id_modo_convenio_t" },
        { id: "#hddVariacionTotGM_Med", descripcion: "VARIACION", tipoDato: TIPO_DATO.BIGDECIMAL, key: "variacion" },
        { id: "#chkExcelTotalGM_Med", descripcion: "FLAG_EXCEL", tipoDato: TIPO_DATO.BOOLEAN, key: "flag_excel", tipoComp: "checkbox"},
        { id: "#hddParametrosTotGM_Med", descripcion: "PARAMETROS_TOTALES", tipoDato: TIPO_DATO.STRING, key: "parametros_totales"}
    ];
    var dataReport = {        
        format: ($("#chkExcelTotalGM_Med").is(":checked") ? "xls" : "pdf"),        
        parametros: serializeParametrosRequest(arrayParametersGM_Med)
    };    
    $.download('generarReporteGestionCobranzaTotales.htm', $.param(dataReport), "btnImprimirTotalGM_Med", "mensajeGM_Med", "GENERANDO REPORTE...", "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");    
}

function imprimirDetalleGM_Med(){        
    
    var data = $("#tablaDetalleGM_Med").getGridParam('data');    
    if (data.length === 0) {
        setMensaje("#mensajeDetalleGM_Med","TABLA VAC\xCDA.", 3);
        return;
    }
    
    var arrayParametersGM_Med = [
        { id: "#hddIdProvinciaDetGM_Med", descripcion: "ID_PROVINCIA", tipoDato: TIPO_DATO.INTEGER, key: "id_provincia"},
        { id: "#hddIdDistritoDetGM_Med", descripcion: "ID_DISTRITO", tipoDato: TIPO_DATO.INTEGER, key: "id_distrito"},
        { id: "#hddIdCategoriaDetGM_Med", descripcion: "ID_CATEGORIA", tipoDato: TIPO_DATO.INTEGER, key: "id_categoria"},
        { id: "#hddIdSectorDetGM_Med", descripcion: "ID_SECTOR", tipoDato: TIPO_DATO.INTEGER, key: "id_sector"},
        { id: "#hddNumCasoDetGM_Med", descripcion: "NUM_CASO", tipoDato: TIPO_DATO.INTEGER, key: "num_caso"},
        { id: "#chkExcelDetalleGM_Med", descripcion: "FLAG_EXCEL", tipoDato: TIPO_DATO.BOOLEAN, key: "flag_excel", tipoComp: "checkbox"},
        { id: "#hddParametrosDetGM_Med", descripcion: "PARAMETROS_DETALLE", tipoDato: TIPO_DATO.STRING, key: "parametros_detalle"},
        { id: "#hddIdGestionCobranzaGM_Med", descripcion: "ID_GESTION_COBRANZA", tipoDato: TIPO_DATO.LONG, key: "id_gestion_cobranza"}
    ];
    var dataReport = {        
        format: ($("#chkExcelDetalleGM_Med").is(":checked") ? "xls" : "pdf"),        
        parametros: serializeParametrosRequest(arrayParametersGM_Med)
    };
    $.download('generarReporteGestionCobranzaDetalle.htm', $.param(dataReport), "", "mensajeDetalleGM_Med", "GENERANDO REPORTE...", "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");    
}

function guardarDetalleVerificacionGM_Med(){
   /* 
   var data = $("#tablaDetalleGM_Med").getGridParam('data');      
   if(data.length === 0){
        setMensaje("#mensajeDetalleGM_Med","TABLA VAC\xCDA.", 3);        
        return;
   }else $("#dialog_guardarDetalleGM_Med").dialog("open");
   */
    
   var data = $("#tablaDetalleGM_Med").getGridParam('data');   
   var suministrosSeleccionados = $("#tablaDetalleGM_Med").getGridParam('selarrrow');   
   if(data.length === 0 || suministrosSeleccionados.length === 0){
        if(data.length === 0) setMensaje("#mensajeDetalleGM_Med","TABLA VAC\xCDA.", 3);
        else setMensaje("#mensajeDetalleGM_Med","NO HAY NING\xDAN SUMINISTRO SELECCIONADO.", 3, true);
        return;
   }else $("#dialog_guardarDetalleGM_Med").dialog("open");                      
   
}

function guardarDetalleEjecucionGM_Med(){
    
    var miData = new Object();
    miData.idTipoGestionCobranzaT=1; // 1: 2: notificacion 
    miData.idProvincia=$("#hddIdProvinciaTotGM_Med").val();    
    miData.idDistrito=$("#hddIdDistritoTotGM_Med").val();
    miData.idSector=$("#hddIdSectorTotGM_Med").val();
    miData.idCiclo=$("#hddIdCicloTotGM_Med").val();    
    miData.numZona=$("#hddNumZonaGM_Med").val();
//    miData.idTipoZonaT=$("#hddIdTipoZonaGM_Med").val();    
    miData.idSituacionConaguaT=$("#hddIdSituacionConaguaTotGM_Med").val();    
//    miData.idClaseCategoriaT=$("#hddIdClaseCategoriaTotGM_Med").val();
//    miData.idModoConvenioT=$("#hddIdModoConvenioTotGM_Med").val();
    miData.variacion=$("#hddVariacionTotGM_Med").val();
    miData.idProvinciaDet=$("#hddIdProvinciaDetGM_Med").val();    
    miData.idDistritoDet=$("#hddIdDistritoDetGM_Med").val();
    miData.idCategoriaDet=$("#hddIdCategoriaDetGM_Med").val();
    miData.idSectorDet=$("#hddIdSectorDetGM_Med").val();
    miData.numCaso=$("#hddNumCasoDetGM_Med").val();    
    miData.desCaso=$("#hddDesCasoDetGM_Med").val();
    miData.flagTotalizado=$("#hddFlagTotalizadoDetGM_Med").val();
    miData.flagArchivo=$("#rdoArchivoGC_Cat").is(":checked");
    miData.nombreArchivo= $("#rdoArchivoGC_Cat").is(":checked")?$("#hddNombreArchivoGM_Med").val():"";
    miData.suministros=JSON.stringify(obtenerSuministrosSeleccionadosTablaDetalleGM_Med("#tablaDetalleGM_Med")); //obtenerSuministrosSeleccionadosTablaDetalleGM_Med
    
    ajaxGeneral("gestionCobranzaDetalleGuardar.htm", miData,
        function(){
            $("#btnGuardarDetalleGM_Med").button('option','disabled',true);
            setMensaje("#mensajeDetalleGM_Med", "GUARDANDO...", MSG.INFO);            
        }, function(datar){
            ejecutarSuccessDefault(datar, function(msg,data){
                var idDetalle = JSON.parse(data);
                $("#mensajeDetalleGM_Med").html(msg);
                $("#hddIdGestionCobranzaGM_Med").val(idDetalle);                
                $("#btnGuardarDetalleGM_Med").button("option", "disabled", true);
                $("#btnImprimirDetalleGM_Med").button("option", "disabled", false);
            }, function(msg){                
                $("#mensajeDetalleGM_Med").html(msg);
                $("#btnGuardarDetalleGM_Med").button('option','disabled',false);
            }, function(msg){
                $("#mensajeDetalleGM_Med").html(msg);
                $("#btnGuardarDetalleGM_Med").button('option','disabled',false);
            });
        },function(jqXHR, textStatus, mensaje){
            $("#mensajeSeguimientoGM_Med").html(mensaje);
            $("#btnGuardarDetalleGM_Med").button('option','disabled',false);
        },function(){            
        });
}

function mostrarDetalleGM_Med(){
        $("#tabsGM_Med").tabs({selected:[1]});
        if($("#rdoArchivoGC_Cat").is(":checked")) $("#hddParametrosDetGM_Med").val("ARCHIVO " + $("#hddNombreArchivoGM_Med").val());
        else mostrarParametrosDetalleGM_Med();
        buscarDetalleGM_Med();
        //imprimirDetalleGM_Med();
}

function obtenerSuministrosParaSeguimientoGM_Med(){
    var suministros=[];
    var listaSuministros = $("#tablaDetalleGM_Med").getGridParam('data');
    for(var i in listaSuministros){
        suministros.push({
                numSuministro : listaSuministros[i].numInscripcion
            });
    }
    return suministros;
}

function buscarSeguimientoGM_Med(){        
    ajaxGeneral("gestionCobranzaSeguimiento.htm",{        
        idGestionCobranza: $("#txtIdGestionGM_Med").val()
    },function(){        
        setMensaje("#mensajeSeguimientoGM_Med", "BUSCANDO SEGUIMIENTO...", MSG.INFO);
        $("#tablaSeguimientoGM_Med").clearGridData();
        $("#btnBuscarSeguimientoGM_Med").button('option','disabled',true);
        $(".clLblSeguimiento").html("");
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,data){
            var to_GestionCobranzaSeguimientoLista = JSON.parse(data);
            setMensaje("#mensajeSeguimientoGM_Med", mensaje, MSG.INFO2);
            llenarParametrosDetalleSeguimiento(to_GestionCobranzaSeguimientoLista);
            $("#tablaSeguimientoGM_Med").jqGrid('setGridParam',{data: to_GestionCobranzaSeguimientoLista});
            $("#tablaSeguimientoGM_Med").trigger('reloadGrid');            
            
        },function(mensaje){
            $("#mensajeSeguimientoGM_Med").html(mensaje);            
        },function(mensaje){
            $("#mensajeSeguimientoGM_Med").html(mensaje);            
        });  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeSeguimientoGM_Med").html(mensaje);        
    },function(){
        $("#btnBuscarSeguimientoGM_Med").button('option','disabled',false);        
    });    
}

function llenarParametrosDetalleSeguimiento(to_GestionCobranzaSeguimientoLista){
    //En todo el resulset se trate datos generales(parametros). Se obtiene el primero ([0]) para acceder a él
    $("#hddIdGestionCobranzaSegGM_Med").val($("#txtIdGestionGM_Med").val());    
    
    if(to_GestionCobranzaSeguimientoLista[0].flagArchivo){
                
        $("#lblProvinciaDetalleSegGM_Med").html("");    
        $("#lblDistritoDetalleSegGM_Med").html("");
        $("#lblSectorDetalleSegGM_Med").html("");
        $("#lblZonaSegGM_Med").html("");
        $("#lblCategoriaDetalleSegGM_Med").html("");        
        $("#lblVariacionDetalleSegGM_Med").html("");
        $("#lblDesCasoDetalleSegGM_Med").html("");
//        $("#lblFechaRegistroDetalleSegGM_Med").html("");    
//        $("#lblEficienciaTotalSegGM_Med").html("");    
        $("#lblNombreArchivoSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].nombreArchivo);

        $("#hddParametrosSegGM_Med").val(
            "ARCHIVO: " +  to_GestionCobranzaSeguimientoLista[0].nombreArchivo + " - " +
            "FECHA REGISTRO: " + to_GestionCobranzaSeguimientoLista[0].fechaRegistro
        );

    }else{        
        $("#lblProvinciaDetalleSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].desProvincia);
        $("#lblDistritoDetalleSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].desDistrito);
        $("#lblSectorDetalleSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].idSector);
        $("#lblZonaSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].zona);
        $("#lblCategoriaDetalleSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].desCategoria);        
        $("#lblVariacionDetalleSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].variacion);
        $("#lblDesCasoDetalleSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].desCaso);
//        $("#lblFechaRegistroDetalleSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].fechaRegistro);    
//        $("#lblEficienciaTotalSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].eficienciaTotal);    

        $("#hddParametrosSegGM_Med").val(
            "ID GESTIÓN: " +  $("#hddIdGestionCobranzaSegGM_Med").val() + " - " +
            "PROVINCIA: " + to_GestionCobranzaSeguimientoLista[0].desProvincia + " - " +
            "DISTRITO: " + to_GestionCobranzaSeguimientoLista[0].desDistrito + " - " +
            "SECTOR: " + to_GestionCobranzaSeguimientoLista[0].idSector + " - " +
            "ZONA: " + to_GestionCobranzaSeguimientoLista[0].zona + " <br/> " +        
            "CATEGORIA: " + to_GestionCobranzaSeguimientoLista[0].desCategoria + " - " +
            "VARIACION: " + to_GestionCobranzaSeguimientoLista[0].variacion + " - " +        
            "CASO: " + to_GestionCobranzaSeguimientoLista[0].desCaso + " - " + 
            "FECHA REGISTRO: " + to_GestionCobranzaSeguimientoLista[0].fechaRegistro
        );
    }
    $("#lblFechaRegistroDetalleSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].fechaRegistro);
    $("#lblEficienciaTotalSegGM_Med").html(to_GestionCobranzaSeguimientoLista[0].eficienciaTotal);
}

function imprimirSeguimientoGM_Med(){        
    
    var data = $("#tablaSeguimientoGM_Med").getGridParam('data');    
    if (data.length === 0) {
        setMensaje("#mensajeSeguimientoGM_Med","TABLA VAC\xCDA.", 3);
        return;
    }
    
    var arrayParametersGM_Med = [
//        { id: "#hddIdProvinciaDetGM_Med", descripcion: "ID_PROVINCIA", tipoDato: TIPO_DATO.INTEGER, key: "id_provincia"},
//        { id: "#hddIdDistritoDetGM_Med", descripcion: "ID_DISTRITO", tipoDato: TIPO_DATO.INTEGER, key: "id_distrito"},
        { id: "#chkExcelDetalleGM_Med", descripcion: "FLAG_EXCEL", tipoDato: TIPO_DATO.BOOLEAN, key: "flag_excel", tipoComp: "checkbox"},
        { id: "#hddIdGestionCobranzaSegGM_Med", descripcion: "ID_GESTION_COBRANZA", tipoDato: TIPO_DATO.LONG, key: "id_gestion_cobranza"},
        { id: "#hddParametrosSegGM_Med", descripcion: "PARAMETROS_DETALLE", tipoDato: TIPO_DATO.STRING, key: "parametros_seguimiento"}
    ];
    var dataReport = {        
        format: ($("#chkExcelSeguimientoGM_Med").is(":checked") ? "xls" : "pdf"),        
        parametros: serializeParametrosRequest(arrayParametersGM_Med)
    };
    $.download('generarReporteGestionCobranzaSeguimiento.htm', $.param(dataReport), "", "mensajeSeguimientoGM_Med", "GENERANDO REPORTE...", "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");    
}

function agregarFilaTotalesTabla(gestionCobranzaTotales){
    var cantidadFilas = gestionCobranzaTotales.length;        
    gestionCobranzaTotales.push({
        idProvincia: $("#hddIdProvinciaTotGM_Med").val(),
        idDistrito: $("#hddIdDistritoTotGM_Med").val(),
        idCategoria: -1, //no se puede tomar valor del campo Clase Categoria, es diferente a idCategoria
        idSector: $("#hddIdSectorTotGM_Med").val(),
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

function uploadFileGM_Med(){
    $("#btnProcesarGM_Med").button("option","disabled",true);
    setMensaje("#mensajeGM_Med", "SUBIENDO Y VALIDANDO ARCHIVO...", 1);
//    $("#mensajeOpGPCMARCHIVO_Cob").html("");
    $.ajax_postup({
        url:$("#flujoGM_Med").val()+"&_eventId=uploading",
        file_ele_ids:['ficheroSuministroGestionMedicion'],            
        success:function(datar){                
            $("#divGM_Med").html('');
            $("#divGM_Med").html(datar);
        },
        fracaso:function(mensaje){                              
            setMensaje("#mensajeGM_Med", mensaje, 3);
            $("#btnProcesarGM_Med").button("option","disabled",false);
        }
    });
}

function delSuministroGM_Med(id){
    $("#tablaSuministrosAceptadosGM_Med").delRowData(id);
    $("#tablaSuministrosAceptadosGM_Med").trigger('reloadGrid');
    if($("#tablaSuministrosAceptadosGM_Med").getGridParam('records')===0){
//        $("#btnGenerarGPCMARCHIVO_Cob").button("option","disabled",true);
    } 
}

function clickCheckFiltrosGM_Med(mensaje, colorMensaje){    
    setMensaje("#mensajeGM_Med", mensaje, colorMensaje);    
    $("#div_filtrosGM_Med").hide();
    $("#div_archivoGM_Med").show();    
}
//Primera version
//function obtenerSuministrosSeleccionadosTablaDetalleGM_Med(tabla){
//    var suministros=[];
//    var listaSuministrosSeleccionados = jQuery(tabla).jqGrid('getGridParam','selarrrow');    
//        for(var i in listaSuministrosSeleccionados){
//            suministros.push({
//                numSuministro : $(tabla).getRowData(listaSuministrosSeleccionados[i]).numInscripcion
//            });        
//        }
//        return suministros;    
//}

function obtenerSuministrosSeleccionadosTablaDetalleGM_Med(){
    var suministros=[];    
    for(var i in listaDetalle){
        if(listaDetalle[i].flagSeleccionado) suministros.push({numSuministro : listaDetalle[i].numInscripcion});
    }
    return suministros;  
}

function obtenerSuministrosTablaArchivoGM_Med(){
    var suministros=[];
    var listaSuministros = $("#tablaSuministrosAceptadosGM_Med").getGridParam('data');
    for(var i in listaSuministros) suministros.push({numSuministro : listaSuministros[i].numInscripcion});    
    return suministros;  
}

function seleccionaDeseleccionaTodoTablaDetalleGM_Med(check){
    
    for(var i in listaDetalle) listaDetalle[i].flagSeleccionado = check;  
    //console.log("listaDetalle: " + listaDetalle.toSource());
    
//    var c = 0;
//    for(var i in listaDetalle){
//        if(listaDetalle[i].flagSeleccionado) c++;
//    }    
//    console.log("cantidadSeleccionados1: " + c);
    
}

function seleccionaDeseleccionaFilaTablaDetalleGM_Med(numeroFila, check){
        
    /* primera version */
    /*
    var fila = $("#tablaDetalleGM_Med").getRowData(numeroFila);
    var numInscripcion = fila.numInscripcion;
    for(var i in listaDetalle)
        if(listaDetalle[i].numInscripcion.toString() === numInscripcion) listaDetalle[i].flagSeleccionado = check;           
    //console.log("listaDetalle: " + listaDetalle.toSource());
    */
    
    var numeroPaginas = $("#tablaDetalleGM_Med").getGridParam('lastpage');
    var numeroPaginaActual = $("#tablaDetalleGM_Med").getGridParam('page');
    var numeroFilasPorPagina= $("#tablaDetalleGM_Med").getGridParam('rowNum');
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

function seleccionarPeriodosGM_Med(mesActual, anioActual, listaMes, listaAnio){
    // objPeriodo.listaMes objPeriodo.listaAnio objPeriodo.periodo.anio objPeriodo.periodo.mes
    $(".clPeriodoGM_Med").each(function(){
        
        var flagTxtEsMEs = (this.id.toString()).indexOf("Mes") !== -1;                        
        cargaDataAutoComp(flagTxtEsMEs ? listaMes : listaAnio, "#"+this.id, "#txtHPeriodoGM_Med", null, null, null, flagTxtEsMEs ? '20002':'20001');        
        
        var periodoAnioActual = anioActual - (parseInt(mesActual) - parseInt($("#"+this.id).prop("defaultValue")) > 0 ? 0 : 1);
        var periodoMesActual = parseInt(mesActual) >= 10 ? mesActual : "0" + mesActual;
        var periodoMesActualTxt = parseInt(periodoMesActual) - parseInt($("#"+this.id).prop("defaultValue"));                
        if(periodoMesActualTxt <= 0) periodoMesActualTxt = 12 - Math.abs(periodoMesActualTxt);        
        periodoMesActualTxt = periodoMesActualTxt >= 10 ? periodoMesActualTxt : "0" + periodoMesActualTxt;        
        asignarValorAC("#"+this.id, "#txtHPeriodoGM_Med", flagTxtEsMEs ? periodoMesActualTxt: periodoAnioActual);
        
    });
}

function obtenerPeriodosTextoGM_Med(){
    var periodosTxt = "";
    $(".clPeriodosGM_Med").each(function(){    
        periodosTxt = periodosTxt + $("#"+this.id).val() + ",";        
    });
    return periodosTxt;
}


