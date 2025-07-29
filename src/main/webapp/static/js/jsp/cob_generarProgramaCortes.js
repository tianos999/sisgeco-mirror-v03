function inicializar_cob_generarProgramaCortesSimple(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias,listaTipoServiceCAS){
    $(".op_2_GPCSIMPLE_Cob").hide();
    $("#txtNumProgramaCortesGPCSIMPLE_Cob").val("");
    crearComponentesGPCSIMPLE_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias,listaTipoServiceCAS);
    asignarEventosGPCSIMPLE_Cob();
}
function crearComponentesGPCSIMPLE_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias,listaTipoServiceCAS){
    
    crearTablaCategoriasGPCSIMPLE_Cob("#listCategoriasGPCSIMPLE_Cob");
    crearTablaZonaGPCSIMPLE_Cob("#listGPCSIMPLE_Cob");    
    
    $("#btn_generarProgCortesGPCSIMPLE_Cob").button();
    $("#btnGenerarPrevioProgramaCortesGPCSIMPLE_Cob").button();
    $("#btn_imprimirGPCSIMPLE_Cob").button();
    estilizaBoton("#btn_generarProgCortesGPCSIMPLE_Cob", BTN.GENERAR);
    estilizaBoton("#btnGenerarPrevioProgramaCortesGPCSIMPLE_Cob",BTN.BUSCAR);
    estilizaBoton("#btn_imprimirGPCSIMPLE_Cob",BTN.DESCARGAR_ARCHIVO);
    crearPeriodo( "#txtMesGPCSIMPLE_Cob",  "#txtHPeriodoGPCSIMPLE_Cob",  "#txtAnioGPCSIMPLE_Cob",  "#txtAnioGPCSIMPLE_Cob", objPeriodo, "#txt_idProvinciaGPCSIMPLE_Cob");
    crearDialogMensajeConfirmacion( "#dialog_generarProgramaCortes_Cob" , null, function(){
        generarProgramaCortesGPCSIMPLE_Cob();
    }, 
    null, "\u00BF DESEA GENERAR PROGRAMA DE CORTES ?");
    cargaDataAutoProvinciaDistritosGPCSIMPLE_Cob(listaProvincias,provinciaUsuario,distritoUsuario);
    $("#btn_generarProgCortesGPCSIMPLE_Cob").button('option','disabled',true);
    $("#btn_imprimirGPCSIMPLE_Cob").button('option','disabled',true);
    cargarListaCategoriaEnTablaGPCSIMPLE_Cob(listaCategorias,"#listCategoriasGPCSIMPLE_Cob");
    cargarServiceGPCSIMPLE_Cob(listaTipoServiceCAS);
}
function cargarListaCategoriaEnTablaGPCSIMPLE_Cob(listaCategorias,tabla){
    var listaCategoriasJson = JSON.parse(listaCategorias);
    for (var i in listaCategoriasJson) {
        listaCategoriasJson[i].idCateOculto=listaCategoriasJson[i].id;
        listaCategoriasJson[i].acc ="<input type='button' id='btn_GPCSIMPLE_Cob_"+listaCategoriasJson[i].id+"' class='btnTr' value="+listaCategoriasJson[i].id+">";
        listaCategoriasJson[i].desc = listaCategoriasJson[i].descripcion;
        listaCategoriasJson[i].sel = "SI";
    }

    $(tabla).clearGridData();
    $(tabla).jqGrid('setGridParam', {
        data: listaCategoriasJson
    });
    $(tabla).trigger('reloadGrid');
}
function tieneCategoriasSelecGPCSIMPLE_Cob() {
    var array = getCategoriasSeleccionadasGPCSIMPLE_Cob();
    return array.length > 0;
}
function getCategoriasSeleccionadasGPCSIMPLE_Cob() {
    var listaCategorias = $("#listCategoriasGPCSIMPLE_Cob").getGridParam('data');
    var array = [];
    for (var i in listaCategorias) {
        if (listaCategorias[i].sel === "SI") {
            var cate = {};
            cate.id = listaCategorias[i].id;
            array.push(cate);
        }
    }
    return array;
}
function crearTablaCategoriasGPCSIMPLE_Cob(tabla, pie){
    var c = ['ID','ID OCULTO','ID Cat','DESCRIPCI&Oacute;N', '&iquest;Select?'];
    var cm = [
        
    {
        name:'id',
        index:'id',
        width:1,
        align:'center',
        hidden:true
    },
    {
        name:'idCateOculto',
        index:'idCateOculto',
        width:1,
        align:'center',
        hidden:true
    },{
        name:'acc',
        index:'acc',
        width:1,
        align:'center'
    },{
        name:'desc',
        index:'desc',
        width:4,
        align:'center'
    },{
        name: 'sel',
        index: 'sel',
        width: 3,
        align: 'center',
        editable: true,
        sortable: false,
        edittype: "checkbox",
        editoptions: {
            value: "SI:NO",
            dataEvents: [dataEventsChkJqgrid(tabla, {
                    'id': '0',
                    'idCateOculto':'0',
                    'acc': '',
                    'desc': '',
                    'sel': ''
                }, function() {
                    //actualizarMontosCargosPorFacturarCC_Mac();
                })]
        }
    }];
    var lastSel;
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:250,       
        caption: 'Lista de Categorias',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        onSelectRow: function(id) {
            if (id && id !== lastSel) {
                jQuery(tabla).saveRow(lastSel, true, 'clientArray');
                jQuery(tabla).editRow(id, true);
            }
            lastSel = id;
        }
    //,rownumbers: true
    /*,gridComplete: function () {
        jQuery(tabla).tableDnDUpdate();
        }*/
    });
    $(tabla).trigger('reloadGrid');      
    $.addBtnImprimir(tabla);
    //jQuery(tabla).tableDnD({scrollAmount:0});    
    jQuery(tabla).jqGrid('gridDnD',
    {
        connectWith:'#listCategoriasGPCSIMPLE_Cob',
        beforedrop: function (ev, ui, getdata, $source, $target) {
            var acceptId = $(ui.draggable).attr("id");
            $(tabla).jqGrid('delRowData',acceptId);
        }        
    });
    
}

function crearTablaZonaGPCSIMPLE_Cob(){
    
    $("#tablaZonasGPCSIMPLE_Cob").html("<table id='listZonasGPCSIMPLE_Cob'></table><div id='plistZonasGPCSIMPLE_Cob'></div>");
    jQuery("#listZonasGPCSIMPLE_Cob").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        width:300, 
        heigth:125,
        rowNum: 10,
        rowList: [5,10],
        colNames:['N&deg;','Tipo','Descripcion Zona','<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel:[
        {
            name:'id',
            index:'id', 
            width:2,
            sorttype:"int",
            align:'center'
        },

        {
            name:'tipoZona',
            index:'tipoZona', 
            width:2
        },  
        {
            name:'descZona',
            index:'descZona', 
            width:8,
            sorttype:"int",
            align:'center'
        },
        {
            name:'btnEliminar',
            index:'btnEliminar', 
            width:2,
            align:'center'
        }
        ],
        //pager: "#plistZonasGPCSIMPLE_Cob",
        viewrecords: true,

        caption: "Lista de zonas"
    });   
    $("#btnAgregarGPCSIMPLE_Cob").button("option","disabled",true);
    jQuery("#listZonasGPCSIMPLE_Cob").jqGrid('gridDnD',
    {
        connectWith:'#listZonasGPCSIMPLE_Cob',
        beforedrop: function (ev, ui, getdata, $source, $target) {
            var acceptId = $(ui.draggable).attr("id");
            $("#listZonasGPCSIMPLE_Cob").jqGrid('delRowData',acceptId);
        }        
    });
    
}

function asignarEventosGPCSIMPLE_Cob(){
    saltoSiguiente("#txt_idSectorGPCSIMPLE_Cob", "#txtIdTipoServiceGPCSIMPLE_Cob",'num');
    saltoSiguiente("#txtNumZonaGPCSIMPLE_Cob", "#txtIdTipoServiceGPCSIMPLE_Cob",'num');            
    saltoSiguiente("#chkRangoDeudaGPCSIMPLE_Cob", "#txtCanCortesGPCSIMPLE_Cob");        
    saltoSiguiente("#txtCanCortesGPCSIMPLE_Cob", "#btnGenerarPrevioProgramaCortesGPCSIMPLE_Cob",'num');        
    saltoSiguiente("#radOpcIgualAGPCSIMPLE_Cob", "#txtNumMesesGPCSIMPLE_Cob");        
    saltoSiguiente("#radOpcMayorAGPCSIMPLE_Cob", "#txtNumMesesGPCSIMPLE_Cob");        
    saltoSiguiente("#radOpcMayorIgualAGPCSIMPLE_Cob", "#txtNumMesesGPCSIMPLE_Cob");        
    saltoSiguiente("#txtNumMesesGPCSIMPLE_Cob", "#chkRangoDeudaGPCSIMPLE_Cob", 'num');        
//    saltoSiguiente("#chkPrioridadMesesAdeudadosGPCSIMPLE_Cob", "#btn_generarProgCortesGPCSIMPLE_Cob");        
    saltoSiguiente("#txtRIDeudaGPCSIMPLE_Cob", "#txtRMDeudaGPCSIMPLE_Cob", 'num', 2);
    saltoSiguiente("#txtRMDeudaGPCSIMPLE_Cob", "#txtCanCortesGPCSIMPLE_Cob", 'num', 2, function(){
        //Verificar si los rangos son correctos
        if(Number($("#txtRIDeudaGPCSIMPLE_Cob").val())>Number($("#txtRMDeudaGPCSIMPLE_Cob").val())){
            setMensaje("#mensajeGPCSIMPLE_Cob", "ERROR: RANGO SUPERIOR DEBE SER MAYOR A RANGO INFERIOR", MSG.FRACASO);
            $("#txtRIDeudaGPCSIMPLE_Cob").focus();
        }
    });

    $("#rbt_SectorGPCSIMPLE_Cob").click(function(){
        if($("#rbt_SectorGPCSIMPLE_Cob").is(":checked")){            
            $(".op_2_GPCSIMPLE_Cob").hide();
            $(".op_1_GPCSIMPLE_Cob").show();
            $(".clasCajasOp2GPCSIMPLE_Cob").val("");
            $(".clasCajasOp2GPCSIMPLE_Cob").val("");
            $("#btn_generarProgCortesGPCSIMPLE_Cob").button('option','disabled',true);
            $("#txt_idDistritoGPCSIMPLE_Cob").focus();
            $("#listZonasGPCSIMPLE_Cob").clearGridData();
            $("#listTablaPrevioCortesGPCSIMPLE_Cob").clearGridData();
        }
    }); 
    $("#rbtZonaGPCSIMPLE_Cob").click(function(){        
        $(".op_1_GPCSIMPLE_Cob").hide();
        $(".op_2_GPCSIMPLE_Cob").show();
        $("#lbl_idLoteRngEMR_Fact").hide();
        $("#txt_idLoteRngEMR_Fact").hide();
        $(".clasCajasOp1GPCSIMPLE_Cob").val("");
        $(".clasCajasOp2GPCSIMPLE_Cob").val("");
        $("#btn_generarProgCortesGPCSIMPLE_Cob").button('option','disabled',true);
        $("#listTablaPrevioCortesGPCSIMPLE_Cob").clearGridData();
        $("#txt_idDistritoGPCSIMPLE_Cob").focus();
    });
    $("#chkPrioridadMesesAdeudadosGPCSIMPLE_Cob").click(function(){        
        var label = $("label[for=chkPrioridadMesesAdeudadosGPCSIMPLE_Cob]");
        $(label).removeClass();
        if($(this).is(":checked")){
            $(label).html("PRIORIDAD: SUMINISTROS CON MENOR N\xdaMERO DE MESES ADEUDADOS");
            $(label).addClass("lbinfo2");
        }else{
            $(label).html("PRIORIDAD: SUMINISTROS CON MAYOR N\xdaMERO DE MESES ADEUDADOS");
            $(label).addClass("lbFracaso");
        }
    });
    
    $("input[name=radOpcionesMesesGPCSIMPLE_Cob]").click(function(){
        $("#txtNumMesesGPCSIMPLE_Cob").focus();
    });
    $("#btnGenerarPrevioProgramaCortesGPCSIMPLE_Cob").click(function(){
        var prueba = datosObligatoriosGPCSIMPLE_Cob();
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!==0){
            $("#mensajeGPCSIMPLE_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");            
        }else{
            $("#mensajeGPCSIMPLE_Cob").html("");
            if (tieneCategoriasSelecGPCSIMPLE_Cob() === true) {
                setMensaje("#mensajeGPCSIMPLE_Cob", "", MSG.FRACASO, true);
            } else {
                setMensaje("#mensajeGPCSIMPLE_Cob", "SELECCIONE AL MENOS UNA CATEGOR\xEDA", MSG.FRACASO, true);
                return;
            }
            obtenerPrevioProgramaCortesGPCSIMPLE_Cob();
        }
    });    
    $("#btn_generarProgCortesGPCSIMPLE_Cob").click(function(){        
        var prueba = datosObligatoriosGPCSIMPLE_Cob();
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!==0){
            $("#mensajeGPCSIMPLE_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");            
        }else{
            $("#mensajeGPCSIMPLE_Cob").html("");
            if (tieneCategoriasSelecGPCSIMPLE_Cob() === true) {
                setMensaje("#mensajeGPCSIMPLE_Cob", "", MSG.FRACASO, true);
            } else {
                setMensaje("#mensajeGPCSIMPLE_Cob", "SELECCIONE AL MENOS UNA CATEGOR\xEDA", MSG.FRACASO, true);
                return;
            }
            $("#dialog_generarProgramaCortes_Cob").dialog("open");
        }
    });
    $("#btn_imprimirGPCSIMPLE_Cob").click(function(){        
        $.download('GenerarReporte_ProgramaCortes.htm','filename=reporte&format=pdf&numPrograma='+$("#txtNumProgramaCortesGPCSIMPLE_Cob").val(),'btn_imprimirGPCSIMPLE_Cob','mensajeGPCSIMPLE_Cob');
    });
    
    /*EVENTO PARA EL CHECK POR RANGO DE DEUDA*/
    $("#chkRangoDeudaGPCSIMPLE_Cob").click(function(){
       habilitarCajasRangoGPCSIMPLE_Cob($(this).is(":checked"));
    });
    $("#chkSoloSuministrosConConvenioGPCSIMPLE_Cob").click(function(){
        if($("#chkSoloSuministrosConConvenioGPCSIMPLE_Cob").is(":checked")){
            $("#txtNumMesesGPCSIMPLE_Cob").attr("value","");
            $("#txtNumMesesGPCSIMPLE_Cob").attr("min",1);
        }else{
            $("#txtNumMesesGPCSIMPLE_Cob").attr("value","");
            $("#txtNumMesesGPCSIMPLE_Cob").attr("min",2);
        }
    });
}
function datosObligatoriosGPCSIMPLE_Cob(){
    var prueba =[
        {
            id:"#txtMesGPCSIMPLE_Cob",
            descripcion:"MES"
        },
        {
            id:"#txtAnioGPCSIMPLE_Cob",
            descripcion:"A&Ntilde;O"
        },
        {
            id:"#txt_idProvinciaGPCSIMPLE_Cob",
            descripcion:"PROVINCIA"
        },
        {
            id:"#txt_idDistritoGPCSIMPLE_Cob",
            descripcion:"DISTRITO"
        },
        {
            id:"#txtIdCicloGPCSIMPLE_Cob",
            descripcion:"CICLO"
        },
        {
            id:"#txtNumMesesGPCSIMPLE_Cob",
            descripcion:"N\xB0_MESES_DEUDA"
        },
        {
            id:"#txtCanCortesGPCSIMPLE_Cob",
            descripcion:"CANTIDAD_DE_CORTES"
        },
        {
            id:"#txtIdTipoServiceGPCSIMPLE_Cob",
            descripcion:"SERVICE"
        }
        ];
        if($("#rbt_SectorGPCSIMPLE_Cob").is(":checked")){
            var miSector ={
                id:"#txt_idSectorGPCSIMPLE_Cob",
                descripcion:"SECTOR"
            };
            prueba.push(miSector);
        }
        if($("#rbtZonaGPCSIMPLE_Cob").is(":checked")){
            var miZona ={
                id:"#txtNumZonaGPCSIMPLE_Cob",
                descripcion:"ZONA"
            };
            prueba.push(miZona);
            
        }
        if($("#chkRangoDeudaGPCSIMPLE_Cob").is(":checked")){
            prueba.push({
                id:"#txtRIDeudaGPCSIMPLE_Cob",
                descripcion:"RANGO_INFERIOR"
            },{
                id:"#txtRMDeudaGPCSIMPLE_Cob",
                descripcion:"RANGO_SUPERIOR"
            });
            
        }
        return prueba;
}
function cargaDataAutoProvinciaDistritosGPCSIMPLE_Cob(listaProvincias, usuarioProvincia, usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,         
        idCompProvincia : "#txt_idProvinciaGPCSIMPLE_Cob",
        descCompProvincia : "#txt_descProvinciaGPCSIMPLE_Cob",
        idCompDistrito : "#txt_idDistritoGPCSIMPLE_Cob",        
        descCompDistrito : "#txt_descDistritoGPCSIMPLE_Cob",
        idCompSiguiente : "#txtIdCicloGPCSIMPLE_Cob",
        funcionDistrito : funcionDistritoAutoCompGPCSIMPLE_Cob
            
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompGPCSIMPLE_Cob(idProvincia){
    return function(idDistrito){
        obtenerZonas(idProvincia, idDistrito,"#txtNumZonaGPCSIMPLE_Cob" ,"#txtTipoZonaGPCSIMPLE_Cob", "#txtDescZonaGPCSIMPLE_Cob", "#radOpcIgualAGPCSIMPLE_Cob",
            false,function(idZona){
                llenarZonasGPCSIMPLE_Cob(idZona);                
            });    
        obtenerSectorComercial(idProvincia, idDistrito, "#txt_idSectorGPCSIMPLE_Cob", "#txt_descSectorGPCSIMPLE_Cob", "#radOpcIgualAGPCSIMPLE_Cob",null,true);
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloGPCSIMPLE_Cob", "#txtDescCicloGPCSIMPLE_Cob", "#txt_idSectorGPCSIMPLE_Cob");
        $("#btn_generarProgCortesGPCSIMPLE_Cob").button('option','disabled',true);
        $("#listTablaPrevioCortesGPCSIMPLE_Cob").clearGridData();
    };
}

function llenarZonasGPCSIMPLE_Cob(idZona){
    if(getItemFromJQGRID("#listZonasGPCSIMPLE_Cob", idZona) !==null){
        $("#mensajeGPCSIMPLE_Cob").html("<span class='lbFracaso'>ZONA YA AGREGADA</span>");
        return;
    }else $("#mensajeGPCSIMPLE_Cob").html("");
    
    var arrayZona ={};
    //arrayZona.id= jQuery("#listZonasGPCSIMPLE_Cob").getGridParam('data').length;
    arrayZona.id=$("#txtNumZonaGPCSIMPLE_Cob").val();
    arrayZona.tipoZona= $("#txtTipoZonaGPCSIMPLE_Cob").val();
    arrayZona.descZona=$("#txtDescZonaGPCSIMPLE_Cob").val();    
    arrayZona.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btn_tbm_'"+arrayZona.id+" class='btnTr'onclick='eliminarRegistroTablaGPCSIMPLE_Cob(\u0022"+arrayZona.id+"\u0022,\u0022listZonasGPCSIMPLE_Cob\u0022)' ><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
    $("#listZonasGPCSIMPLE_Cob").addRowData( arrayZona.id,arrayZona,"last");
    //$("#listZonasGPCSIMPLE_Cob").addRowData($("#listServiciosISS_Mac").getGridParam('records'),tbServicio,"last");
    $("#listZonasGPCSIMPLE_Cob").trigger('reloadGrid');
}

function eliminarRegistroTablaGPCSIMPLE_Cob(id, listTabla){        
    jQuery("#"+listTabla).delRowData(id); 
    $("#"+listTabla).trigger('reloadGrid');
}
function getCategoriasSeleccionadasCadenaGPCSIMPLE_Cob() {
    var listaCategorias = $("#listCategoriasGPCSIMPLE_Cob").getGridParam('data');
    var cadena = "";
    for (var i in listaCategorias) {
        if (listaCategorias[i].sel === "SI") {
            cadena = cadena+","+listaCategorias[i].id;
        }
    }
    return cadena;
}
function obtenerPrevioProgramaCortesGPCSIMPLE_Cob(){
    var soloSuministrosConConvenio = $("#chkSoloSuministrosConConvenioGPCSIMPLE_Cob").is(":checked");
    var miData = new Object();
    miData.idProvincia=$("#txt_idProvinciaGPCSIMPLE_Cob").val();
    miData.idDistrito=$("#txt_idDistritoGPCSIMPLE_Cob").val();
    miData.idCiclo=$("#txtIdCicloGPCSIMPLE_Cob").val();
    miData.anio=$("#txtAnioGPCSIMPLE_Cob").val();
    miData.mes=$("#txtMesGPCSIMPLE_Cob").val();
    miData.canCortes=$("#txtCanCortesGPCSIMPLE_Cob").val();    
    //var arrayIdCat=jQuery("#listCategoriasGPCSIMPLE_Cob").jqGrid('getCol','id',false);
    //miData.arrayIdCat=JSON.stringify(arrayIdCat);
    miData.cadenaIdCategorias=getCategoriasSeleccionadasCadenaGPCSIMPLE_Cob();    
    miData.cadenaIdZonas=jQuery("#listZonasGPCSIMPLE_Cob").jqGrid('getCol','id',false).toString();
//    miData.prioridadMesesAdeudados=valch("#chkPrioridadMesesAdeudadosGPCSIMPLE_Cob");
    miData.flagPorRangoDeuda=valch("#chkRangoDeudaGPCSIMPLE_Cob");
    miData.rangoInferior=$("#txtRIDeudaGPCSIMPLE_Cob").val();
    miData.rangoSuperior=$("#txtRMDeudaGPCSIMPLE_Cob").val();
    miData.opcionNumMeses=$("input[name=radOpcionesMesesGPCSIMPLE_Cob]:checked").val();
    miData.numMeses=$("#txtNumMesesGPCSIMPLE_Cob").val();
    miData.soloSuministrosConConvenio = soloSuministrosConConvenio;        
    if($("#rbt_SectorGPCSIMPLE_Cob").is(":checked")){        
        miData.idSector=$("#txt_idSectorGPCSIMPLE_Cob").val();
        miData.numZona= 0;
    }
    if($("#rbtZonaGPCSIMPLE_Cob").is(":checked")){
        miData.idSector=0;
        miData.numZona=0;//$("#txtNumZonaGPCSIMPLE_Cob").val();
    }
    
    ajaxGeneral("buscarPrevioProgramaCortesSimple.htm", miData,
        function(){
            $("#btn_generarProgCortesGPCSIMPLE_Cob").button('option','disabled',true);
            $("#btnGenerarPrevioProgramaCortesGPCSIMPLE_Cob").button('option','disabled',true);
            $("#btn_imprimirGPCSIMPLE_Cob").button('option','disabled',true);
            setMensaje("#mensajeGPCSIMPLE_Cob", "OBTENIENDO PREVIO...", MSG.INFO);
            $("#txtNumProgramaCortesGPCSIMPLE_Cob").val("");
            llenaTablaPrevioPadronCortesGPCSIMPLE_Cob("");
            $("#txtTotalCortesEncontradosGPCSIMPLE_Cob").val("");
            $("#txtTotalCortesXGenerarGPCSIMPLE_Cob").val("");
            $("#btn_imprimirGPCSIMPLE_Cob").button('option','disabled',true);
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#mensajeGPCSIMPLE_Cob").html(msg);
                var datat = JSON.parse(data);
                llenaTablaPrevioPadronCortesGPCSIMPLE_Cob(datat);
                $("#btn_generarProgCortesGPCSIMPLE_Cob").button('option','disabled',false);
            }, function(msg){
                $("#mensajeGPCSIMPLE_Cob").html(msg);
            }, function(msg){
                $("#mensajeGPCSIMPLE_Cob").html(msg);
            });
        },function(){}, function(){
            $("#btnGenerarPrevioProgramaCortesGPCSIMPLE_Cob").button('option','disabled',false);
        });
}
function llenaTablaPrevioPadronCortesGPCSIMPLE_Cob(datar){
    var lastSel;
    $("#divTablaPrevioProgramaCortesGPCSIMPLE_Cob").html("<table id='listTablaPrevioCortesGPCSIMPLE_Cob'></table><div id='plistTablaPrevioCortesGPCSIMPLE_Cob'></div>");
    jQuery("#listTablaPrevioCortesGPCSIMPLE_Cob").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray",
        width:'550',
        rowNum: 10,
        rowList: [10],
        colNames:['Suministro','Nombre','Direcci\xF3n','Meses Deuda','Categor\xEDa'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        sortname:'id_ruta_lectura',
        colModel:[
        {
            name:'numSuministro',
            index:'numSuministro',
            width:30,
            align:'center',
            sortable: false,
            key:true
        },
        {
            name:'nombreTitular',
            index:'nombreTitular',
            width:80,
            align:'left',
            sortable: false
        },
        {
            name:'direccionPredio',
            index:'direccionPredio',
            width:80,
            align:'left',
            sortable: false
        },
        {
            name:'numMesesDeuda',
            index:'numMesesDeuda',
            width:40,
            align:'center',
            sortable: false
        },
        {
            name:'descCategoria',
            index:'descCategoria',
            width:40,
            align:'center',
            sortable: false
        }
        ], 
        
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery("#listTablaPrevioCortesGPCSIMPLE_Cob").saveRow(lastSel,true,'clientArray');   
                jQuery("#listTablaPrevioCortesGPCSIMPLE_Cob").editRow(id,true);
            }  
            lastSel=id;
        },

        pager: "#plistTablaPrevioCortesGPCSIMPLE_Cob",
        viewrecords: true,
        caption: "Tabla previo cortes"
    }).navGrid('#plistTablaPrevioCortesGPCSIMPLE_Cob', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#listTablaPrevioCortesGPCSIMPLE_Cob");

}
function enviarSuministroParaCorteSimple(){
    var suministrosEnviar=[];
    var listaSuministrosParaCorte = $("#listTablaPrevioCortesGPCSIMPLE_Cob").getGridParam('data');
    for(var i in listaSuministrosParaCorte){
        suministrosEnviar.push({
                numSuministro:listaSuministrosParaCorte[i].numSuministro
            });
    }
    return suministrosEnviar;
}
function generarProgramaCortesGPCSIMPLE_Cob(){
    
    var miData = new Object();
    miData.idProvincia=$("#txt_idProvinciaGPCSIMPLE_Cob").val();
    miData.idDistrito=$("#txt_idDistritoGPCSIMPLE_Cob").val();
    miData.idCiclo=$("#txtIdCicloGPCSIMPLE_Cob").val();
    miData.anio=$("#txtAnioGPCSIMPLE_Cob").val();
    miData.mes=$("#txtMesGPCSIMPLE_Cob").val();
    miData.canCortes=$("#txtCanCortesGPCSIMPLE_Cob").val();    
    //var arrayIdCat=jQuery("#listCategoriasGPCSIMPLE_Cob").jqGrid('getCol','id',false);
    //miData.arrayIdCat=JSON.stringify(arrayIdCat);
    miData.cadenaIdCategorias=getCategoriasSeleccionadasCadenaGPCSIMPLE_Cob();    
    miData.cadenaIdZonas=jQuery("#listZonasGPCSIMPLE_Cob").jqGrid('getCol','id',false).toString();
//    miData.prioridadMesesAdeudados=valch("#chkPrioridadMesesAdeudadosGPCSIMPLE_Cob");
    miData.flagPorRangoDeuda=valch("#chkRangoDeudaGPCSIMPLE_Cob");
    miData.rangoInferior=$("#txtRIDeudaGPCSIMPLE_Cob").val();
    miData.rangoSuperior=$("#txtRMDeudaGPCSIMPLE_Cob").val();
    miData.opcionNumMeses=$("input[name=radOpcionesMesesGPCSIMPLE_Cob]:checked").val();
    miData.numMeses=$("#txtNumMesesGPCSIMPLE_Cob").val();
    miData.idTipoService=$("#txtIdTipoServiceGPCSIMPLE_Cob").val();
    miData.SuministrosParaCorte=JSON.stringify(enviarSuministroParaCorteSimple());
    if($("#rbt_SectorGPCSIMPLE_Cob").is(":checked")){        
        miData.idSector=$("#txt_idSectorGPCSIMPLE_Cob").val();
        miData.numZona= 0;
    }
    if($("#rbtZonaGPCSIMPLE_Cob").is(":checked")){
        miData.idSector=0;
        miData.numZona=0;//$("#txtNumZonaGPCSIMPLE_Cob").val();
    }
    
    ajaxGeneral("generarProgramaCortesSimple.htm", miData,
        function(){
            $("#btn_generarProgCortesGPCSIMPLE_Cob").button('option','disabled',true);
            setMensaje("#mensajeGPCSIMPLE_Cob", "GENERANDO...", MSG.INFO);
            $("#txtNumProgramaCortesGPCSIMPLE_Cob").val("");
            $("#txtTotalCortesEncontradosGPCSIMPLE_Cob").val("");
            $("#txtTotalCortesXGenerarGPCSIMPLE_Cob").val("");
            $("#btn_imprimirGPCSIMPLE_Cob").button('option','disabled',true);
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#mensajeGPCSIMPLE_Cob").html(msg);
                var datar = JSON.parse(data);
                $("#txtNumProgramaCortesGPCSIMPLE_Cob").val(datar.numPrograma);
                $("#txtTotalCortesEncontradosGPCSIMPLE_Cob").val(datar.cantCortesEncontrados);
                $("#txtTotalCortesXGenerarGPCSIMPLE_Cob").val(datar.cantCortesPorGenerar);
                $("#btn_imprimirGPCSIMPLE_Cob").button('option','disabled',false);
            }, function(msg){
                $("#mensajeGPCSIMPLE_Cob").html(msg);
            }, function(msg){
                $("#mensajeGPCSIMPLE_Cob").html(msg);
            });
        },function(){}, function(){
            $("#btn_generarProgCortesGPCSIMPLE_Cob").button('option','disabled',true);
        });
}
function habilitarCajasRangoGPCSIMPLE_Cob(flag){
    radco("#txtRIDeudaGPCSIMPLE_Cob", !flag);
    adco("#txtRIDeudaGPCSIMPLE_Cob", flag);    
    radco("#txtRMDeudaGPCSIMPLE_Cob", !flag);
    adco("#txtRMDeudaGPCSIMPLE_Cob", flag);
    if(flag)$("#txtRIDeudaGPCSIMPLE_Cob").focus();
}
function cargarServiceGPCSIMPLE_Cob(listaTipoServiceCAS){
    cargaDataAutoComp(listaTipoServiceCAS, "#txtIdTipoServiceGPCSIMPLE_Cob", "#txtDescTipoServiceGPCSIMPLE_Cob", "#txtCanCortesGPCSIMPLE_Cob");
}