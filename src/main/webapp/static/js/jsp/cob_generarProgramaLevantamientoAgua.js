function inicializar_cob_generarProgramaLevantamientoAgua(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias, listaTipoServiceCAS){
    $(".op_2_GPLAgua_Cob").hide();
    $("#txtNumProgramaLevantamientoGPLAgua_Cob").val("");
    crearComponentesGPLAgua_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias,listaTipoServiceCAS);
    asignarEventosGPLAgua_Cob();
}
function crearComponentesGPLAgua_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias,listaTipoServiceCAS){
    
    crearTablaCategoriasGPLAgua_Cob("#listCategoriasGPLAgua_Cob");
    crearTablaZonaGPLAgua_Cob("#listGPLAgua_Cob");    
    
    $("#btn_generarProgCortesGPLAgua_Cob").button();
    $("#btnGenerarPrevioProgramaLevantamientoGPLAgua_Cob").button();
    $("#btn_imprimirGPLAgua_Cob").button();
    estilizaBoton("#btn_generarProgCortesGPLAgua_Cob", BTN.GENERAR);
    estilizaBoton("#btnGenerarPrevioProgramaLevantamientoGPLAgua_Cob",BTN.BUSCAR);
    estilizaBoton("#btn_imprimirGPLAgua_Cob",BTN.DESCARGAR_ARCHIVO);
    crearPeriodo( "#txtMesGPLAgua_Cob",  "#txtHPeriodoGPLAgua_Cob",  "#txtAnioGPLAgua_Cob",  "#txtAnioGPLAgua_Cob", objPeriodo, "#txt_idProvinciaGPLAgua_Cob");
    crearDialogMensajeConfirmacion( "#dialog_generarProgramaLevantamientoGPLAgua_Cob" , null, function(){
        generarProgramaLevantamientoGPLAgua_Cob();
    }, 
    null, "\u00BF DESEA GENERAR PROGRAMA DE LEVANTAMIENTOS ?");
    cargaDataAutoProvinciaDistritosGPLAgua_Cob(listaProvincias,provinciaUsuario,distritoUsuario);
    $("#btn_generarProgCortesGPLAgua_Cob").button('option','disabled',true);
    $("#btn_imprimirGPLAgua_Cob").button('option','disabled',true);
    cargarListaCategoriaEnTablaGPLAgua_Cob(listaCategorias,"#listCategoriasGPLAgua_Cob");
    cargarServiceGPLAgua_Cob(listaTipoServiceCAS);
}
function cargarListaCategoriaEnTablaGPLAgua_Cob(listaCategorias,tabla){
    var listaCategoriasJson = JSON.parse(listaCategorias);
    for (var i in listaCategoriasJson) {
        listaCategoriasJson[i].idCateOculto=listaCategoriasJson[i].id;
        listaCategoriasJson[i].acc ="<input type='button' id='btn_GPLAgua_Cob_"+listaCategoriasJson[i].id+"' class='btnTr' value="+listaCategoriasJson[i].id+">";
        listaCategoriasJson[i].desc = listaCategoriasJson[i].descripcion;
        listaCategoriasJson[i].sel = "SI";
    }

    $(tabla).clearGridData();
    $(tabla).jqGrid('setGridParam', {
        data: listaCategoriasJson
    });
    $(tabla).trigger('reloadGrid');
}
function tieneCategoriasSelecGPLAgua_Cob() {
    var array = getCategoriasSeleccionadasGPLAgua_Cob();
    return array.length > 0;
}
function getCategoriasSeleccionadasGPLAgua_Cob() {
    var listaCategorias = $("#listCategoriasGPLAgua_Cob").getGridParam('data');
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
function crearTablaCategoriasGPLAgua_Cob(tabla, pie){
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
        connectWith:'#listCategoriasGPLAgua_Cob',
        beforedrop: function (ev, ui, getdata, $source, $target) {
            var acceptId = $(ui.draggable).attr("id");
            $(tabla).jqGrid('delRowData',acceptId);
        }        
    });
    
}

function crearTablaZonaGPLAgua_Cob(){
    
    $("#tablaZonasGPLAgua_Cob").html("<table id='listZonasGPLAgua_Cob'></table><div id='plistZonasGPLAgua_Cob'></div>");
    jQuery("#listZonasGPLAgua_Cob").jqGrid({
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
        //pager: "#plistZonasGPLAgua_Cob",
        viewrecords: true,

        caption: "Lista de zonas"
    });   
    $("#btnAgregarGPLAgua_Cob").button("option","disabled",true);
    jQuery("#listZonasGPLAgua_Cob").jqGrid('gridDnD',
    {
        connectWith:'#listZonasGPLAgua_Cob',
        beforedrop: function (ev, ui, getdata, $source, $target) {
            var acceptId = $(ui.draggable).attr("id");
            $("#listZonasGPLAgua_Cob").jqGrid('delRowData',acceptId);
        }        
    });
    
}

function asignarEventosGPLAgua_Cob(){
    saltoSiguiente("#txt_idSectorGPLAgua_Cob", "#txtIdTipoServiceGPLAgua_Cob",'num');
    saltoSiguiente("#txtNumZonaGPLAgua_Cob", "#txtIdTipoServiceGPLAgua_Cob",'num');            
    saltoSiguiente("#txtCanLevantamientosGPLAgua_Cob", "#btnGenerarPrevioProgramaLevantamientoGPLAgua_Cob",'num');        
    saltoSiguiente("#radOpcDosGPLAgua_Cob", "#txtCanLevantamientosGPLAgua_Cob");        
    saltoSiguiente("#radOpcTresGPLAgua_Cob", "#txtCanLevantamientosGPLAgua_Cob");        
    saltoSiguiente("#radOpcOchoGPLAgua_Cob", "#txtCanLevantamientosGPLAgua_Cob");        

    $("#rbt_SectorGPLAgua_Cob").click(function(){
        if($("#rbt_SectorGPLAgua_Cob").is(":checked")){            
            $(".op_2_GPLAgua_Cob").hide();
            $(".op_1_GPLAgua_Cob").show();
            $(".clasCajasOp2GPLAgua_Cob").val("");
            $(".clasCajasOp2GPLAgua_Cob").val("");
            $("#btn_generarProgCortesGPLAgua_Cob").button('option','disabled',true);
            $("#txt_idDistritoGPLAgua_Cob").focus();
            $("#listZonasGPLAgua_Cob").clearGridData();
            $("#listTablaPrevioCortesGPLAgua_Cob").clearGridData();
        }
    }); 
    $("#rbtZonaGPLAgua_Cob").click(function(){        
        $(".op_1_GPLAgua_Cob").hide();
        $(".op_2_GPLAgua_Cob").show();
        $(".clasCajasOp1GPLAgua_Cob").val("");
        $(".clasCajasOp2GPLAgua_Cob").val("");
        $("#btn_generarProgCortesGPLAgua_Cob").button('option','disabled',true);
        $("#listTablaPrevioCortesGPLAgua_Cob").clearGridData();
        $("#txt_idDistritoGPLAgua_Cob").focus();
    });
    /*
    $("#chkPrioridadMesesAdeudadosGPLAgua_Cob").click(function(){        
        var label = $("label[for=chkPrioridadMesesAdeudadosGPLAgua_Cob]");
        $(label).removeClass();
        if($(this).is(":checked")){
            $(label).html("PRIORIDAD: SUMINISTROS CON MENOR N\xdaMERO DE MESES CORTADO");
            $(label).addClass("lbinfo2");
        }else{
            $(label).html("PRIORIDAD: SUMINISTROS CON MAYOR N\xdaMERO DE MESES CORTADO");
            $(label).addClass("lbFracaso");
        }
    });*/
    
    $("#btnGenerarPrevioProgramaLevantamientoGPLAgua_Cob").click(function(){
        var prueba = datosObligatoriosGPLAgua_Cob();
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGPLAgua_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");            
        }else{
            $("#mensajeGPLAgua_Cob").html("");
            if (tieneCategoriasSelecGPLAgua_Cob() === true) {
                setMensaje("#mensajeGPLAgua_Cob", "", MSG.FRACASO, true);
            } else {
                setMensaje("#mensajeGPLAgua_Cob", "SELECCIONE AL MENOS UNA CATEGOR\xEDA", MSG.FRACASO, true);
                return;
            }
            obtenerPrevioProgramaLevantamientoGPLAgua_Cob();
        }
    });    
    $("#btn_generarProgCortesGPLAgua_Cob").click(function(){
        var prueba = datosObligatoriosGPLAgua_Cob();
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGPLAgua_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");            
        }else{
            $("#mensajeGPLAgua_Cob").html("");
            if (tieneCategoriasSelecGPLAgua_Cob() === true) {
                setMensaje("#mensajeGPLAgua_Cob", "", MSG.FRACASO, true);
            } else {
                setMensaje("#mensajeGPLAgua_Cob", "SELECCIONE AL MENOS UNA CATEGOR\xEDA", MSG.FRACASO, true);
                return;
            }
            $("#dialog_generarProgramaLevantamientoGPLAgua_Cob").dialog("open");
        }
    });
    $("#btn_imprimirGPLAgua_Cob").click(function(){
        $.download('GenerarReporte_ProgramaLevantamiento.htm','filename=reporte&format=pdf&numPrograma='+$("#txtNumProgramaLevantamientoGPLAgua_Cob").val(),'btn_imprimirGPLAgua_Cob','mensajeGPLAgua_Cob');
    });
    
}
function datosObligatoriosGPLAgua_Cob(){
    var prueba =[
        {
            id:"#txtMesGPLAgua_Cob",
            descripcion:"MES"
        },
        {
            id:"#txtAnioGPLAgua_Cob",
            descripcion:"A&Ntilde;O"
        },
        {
            id:"#txt_idProvinciaGPLAgua_Cob",
            descripcion:"PROVINCIA"
        },
        {
            id:"#txt_idDistritoGPLAgua_Cob",
            descripcion:"DISTRITO"
        },
        {
            id:"#txtIdCicloGPLAgua_Cob",
            descripcion:"CICLO"
        },
        {
            id:"#txtCanLevantamientosGPLAgua_Cob",
            descripcion:"CANTIDAD_DE_LEVANTAMIENTOS"
        },,
        {
            id:"#txtIdTipoServiceGPLAgua_Cob",
            descripcion:"SERVICE"
        }
        ];
        if($("#rbt_SectorGPLAgua_Cob").is(":checked")){
            var miSector ={
                id:"#txt_idSectorGPLAgua_Cob",
                descripcion:"SECTOR"
            };
            prueba.push(miSector);
        }
        if($("#rbtZonaGPLAgua_Cob").is(":checked")){
            var miZona ={
                id:"#txtNumZonaGPLAgua_Cob",
                descripcion:"ZONA"
            };
            prueba.push(miZona);
            
        }
        return prueba;
}
function cargaDataAutoProvinciaDistritosGPLAgua_Cob(listaProvincias, usuarioProvincia, usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,         
        idCompProvincia : "#txt_idProvinciaGPLAgua_Cob",
        descCompProvincia : "#txt_descProvinciaGPLAgua_Cob",
        idCompDistrito : "#txt_idDistritoGPLAgua_Cob",        
        descCompDistrito : "#txt_descDistritoGPLAgua_Cob",
        idCompSiguiente : "#txtIdCicloGPLAgua_Cob",
        funcionDistrito : funcionDistritoAutoCompGPLAgua_Cob
            
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompGPLAgua_Cob(idProvincia){
    return function(idDistrito){
        obtenerZonas(idProvincia, idDistrito,"#txtNumZonaGPLAgua_Cob" ,"#txtTipoZonaGPLAgua_Cob", "#txtDescZonaGPLAgua_Cob", "#radOpcDosGPLAgua_Cob",
            false,function(idZona){
                llenarZonasGPLAgua_Cob(idZona);                
            });    
        obtenerSectorComercial(idProvincia, idDistrito, "#txt_idSectorGPLAgua_Cob", "#txt_descSectorGPLAgua_Cob", "#radOpcDosGPLAgua_Cob",null,true);
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloGPLAgua_Cob", "#txtDescCicloGPLAgua_Cob", "#txt_idSectorGPLAgua_Cob");
        $("#btn_generarProgCortesGPLAgua_Cob").button('option','disabled',true);
        $("#listTablaPrevioCortesGPLAgua_Cob").clearGridData();
    };
}

function llenarZonasGPLAgua_Cob(idZona){
    if(getItemFromJQGRID("#listZonasGPLAgua_Cob", idZona) !==null){
        $("#mensajeGPLAgua_Cob").html("<span class='lbFracaso'>ZONA YA AGREGADA</span>");
        return;
    }else $("#mensajeGPLAgua_Cob").html("");
    
    var arrayZona ={};
    //arrayZona.id= jQuery("#listZonasGPLAgua_Cob").getGridParam('data').length;
    arrayZona.id=$("#txtNumZonaGPLAgua_Cob").val();
    arrayZona.tipoZona= $("#txtTipoZonaGPLAgua_Cob").val();
    arrayZona.descZona=$("#txtDescZonaGPLAgua_Cob").val();    
    arrayZona.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btn_tbm_'"+arrayZona.id+" class='btnTr'onclick='eliminarRegistroTablaGPLAgua_Cob(\u0022"+arrayZona.id+"\u0022,\u0022listZonasGPLAgua_Cob\u0022)' ><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
    $("#listZonasGPLAgua_Cob").addRowData( arrayZona.id,arrayZona,"last");
    //$("#listZonasGPLAgua_Cob").addRowData($("#listServiciosISS_Mac").getGridParam('records'),tbServicio,"last");
    $("#listZonasGPLAgua_Cob").trigger('reloadGrid');
}

function eliminarRegistroTablaGPLAgua_Cob(id, listTabla){        
    jQuery("#"+listTabla).delRowData(id); 
    $("#"+listTabla).trigger('reloadGrid');
}
function getCategoriasSeleccionadasCadenaGPLAgua_Cob() {
    var listaCategorias = $("#listCategoriasGPLAgua_Cob").getGridParam('data');
    var cadena = "";
    for (var i in listaCategorias) {
        if (listaCategorias[i].sel === "SI") {
            cadena = cadena+","+listaCategorias[i].id;
        }
    }
    return cadena;
}
function obtenerPrevioProgramaLevantamientoGPLAgua_Cob(){
    var miData = new Object();
    miData.idProvincia=$("#txt_idProvinciaGPLAgua_Cob").val();
    miData.idDistrito=$("#txt_idDistritoGPLAgua_Cob").val();
    miData.idCiclo=$("#txtIdCicloGPLAgua_Cob").val();
    miData.anio=$("#txtAnioGPLAgua_Cob").val();
    miData.mes=$("#txtMesGPLAgua_Cob").val();
    miData.canLevantamientos=$("#txtCanLevantamientosGPLAgua_Cob").val();    
    //var arrayIdCat=jQuery("#listCategoriasGPLAgua_Cob").jqGrid('getCol','id',false);
    //miData.arrayIdCat=JSON.stringify(arrayIdCat);
    miData.cadenaIdCategorias=getCategoriasSeleccionadasCadenaGPLAgua_Cob();    
    miData.cadenaIdZonas=jQuery("#listZonasGPLAgua_Cob").jqGrid('getCol','id',false).toString();
    miData.opcionCasoLevantamiento=$("input[name=radOpcionesCasosGPLAgua_Cob]:checked").val();
            
    if($("#rbt_SectorGPLAgua_Cob").is(":checked")){        
        miData.idSector=$("#txt_idSectorGPLAgua_Cob").val();
        miData.numZona= 0;
    }
    if($("#rbtZonaGPLAgua_Cob").is(":checked")){
        miData.idSector=0;
        miData.numZona=0;//$("#txtNumZonaGPLAgua_Cob").val();
    }
    
    ajaxGeneral("buscarPrevioProgramaLevantamientoAgua.htm", miData,
        function(){
            $("#btn_generarProgCortesGPLAgua_Cob").button('option','disabled',true);
            $("#btnGenerarPrevioProgramaLevantamientoGPLAgua_Cob").button('option','disabled',true);
            $("#btn_imprimirGPLAgua_Cob").button('option','disabled',true);
            setMensaje("#mensajeGPLAgua_Cob", "OBTENIENDO PREVIO...", MSG.INFO);
            $("#txtNumProgramaLevantamientoGPLAgua_Cob").val("");
            llenaTablaPrevioPadronCortesGPLAgua_Cob("");
            $("#txtTotalCortesEncontradosGPLAgua_Cob").val("");
            $("#txtTotalCortesXGenerarGPLAgua_Cob").val("");
            $("#btn_imprimirGPLAgua_Cob").button('option','disabled',true);
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#mensajeGPLAgua_Cob").html(msg);
                var datat = JSON.parse(data);
                llenaTablaPrevioPadronCortesGPLAgua_Cob(datat);
                $("#btn_generarProgCortesGPLAgua_Cob").button('option','disabled',false);
            }, function(msg){
                $("#mensajeGPLAgua_Cob").html(msg);
            }, function(msg){
                $("#mensajeGPLAgua_Cob").html(msg);
            });
        },function(){}, function(){
            $("#btnGenerarPrevioProgramaLevantamientoGPLAgua_Cob").button('option','disabled',false);
        });
}
function llenaTablaPrevioPadronCortesGPLAgua_Cob(datar){
    var lastSel;
    $("#divTablaPrevioProgramaLevantamientoGPLAgua_Cob").html("<table id='listTablaPrevioCortesGPLAgua_Cob'></table><div id='plistTablaPrevioCortesGPLAgua_Cob'></div>");
    jQuery("#listTablaPrevioCortesGPLAgua_Cob").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray",
        width:'550',
        rowNum: 10,
        rowList: [10],
        colNames:['Suministro','Nombre','Direcci\xF3n','Meses Cortado','Categor\xEDa'],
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
                jQuery("#listTablaPrevioCortesGPLAgua_Cob").saveRow(lastSel,true,'clientArray');   
                jQuery("#listTablaPrevioCortesGPLAgua_Cob").editRow(id,true);
            }  
            lastSel=id;
        },

        pager: "#plistTablaPrevioCortesGPLAgua_Cob",
        viewrecords: true,
        caption: "Tabla previo cortes"
    }).navGrid('#plistTablaPrevioCortesGPLAgua_Cob', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#listTablaPrevioCortesGPLAgua_Cob");

}
function enviarSuministroParaCorteDesague(){
    var suministrosEnviar=[];
    var listaSuministrosParaCorte = $("#listTablaPrevioCortesGPLAgua_Cob").getGridParam('data');
    for(var i in listaSuministrosParaCorte){
        suministrosEnviar.push({
                numSuministro:listaSuministrosParaCorte[i].numSuministro
            });
    }
    return suministrosEnviar;
}
function generarProgramaLevantamientoGPLAgua_Cob(){
    
    var miData = new Object();
    miData.idProvincia=$("#txt_idProvinciaGPLAgua_Cob").val();
    miData.idDistrito=$("#txt_idDistritoGPLAgua_Cob").val();
    miData.idCiclo=$("#txtIdCicloGPLAgua_Cob").val();
    miData.anio=$("#txtAnioGPLAgua_Cob").val();
    miData.mes=$("#txtMesGPLAgua_Cob").val();
    miData.canLevantamientos=$("#txtCanLevantamientosGPLAgua_Cob").val();    
    miData.cadenaIdCategorias=getCategoriasSeleccionadasCadenaGPLAgua_Cob();    
    miData.cadenaIdZonas=jQuery("#listZonasGPLAgua_Cob").jqGrid('getCol','id',false).toString();
    miData.opcionCasoLevantamiento=$("input[name=radOpcionesCasosGPLAgua_Cob]:checked").val();
    miData.idTipoService=$("#txtIdTipoServiceGPLAgua_Cob").val();
    miData.SuministrosParaCorte=JSON.stringify(enviarSuministroParaCorteDesague());
    if($("#rbt_SectorGPLAgua_Cob").is(":checked")){        
        miData.idSector=$("#txt_idSectorGPLAgua_Cob").val();
        miData.numZona= 0;
    }
    if($("#rbtZonaGPLAgua_Cob").is(":checked")){
        miData.idSector=0;
        miData.numZona=0;//$("#txtNumZonaGPLAgua_Cob").val();
    }
    
    ajaxGeneral("generarProgramaLevantamientoAgua.htm", miData,
        function(){
            $("#btn_generarProgCortesGPLAgua_Cob").button('option','disabled',true);
            setMensaje("#mensajeGPLAgua_Cob", "GENERANDO...", MSG.INFO);
            $("#txtNumProgramaLevantamientoGPLAgua_Cob").val("");
            $("#txtTotalCortesEncontradosGPLAgua_Cob").val("");
            $("#txtTotalCortesXGenerarGPLAgua_Cob").val("");
            $("#btn_imprimirGPLAgua_Cob").button('option','disabled',true);
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#mensajeGPLAgua_Cob").html(msg);
                var datar = JSON.parse(data);
                $("#txtNumProgramaLevantamientoGPLAgua_Cob").val(datar.numPrograma);
                $("#txtTotalCortesEncontradosGPLAgua_Cob").val(datar.cantLevantamientosEncontrados);
                $("#txtTotalCortesXGenerarGPLAgua_Cob").val(datar.cantLevantamientosPorGenerar);
                $("#btn_imprimirGPLAgua_Cob").button('option','disabled',false);
            }, function(msg){
                $("#mensajeGPLAgua_Cob").html(msg);
            }, function(msg){
                $("#mensajeGPLAgua_Cob").html(msg);
            });
        },function(){}, function(){
            $("#btn_generarProgCortesGPLAgua_Cob").button('option','disabled',true);
        });
}

function habilitarCajasRangoGPLAgua_Cob(flag){
    radco("#txtRIDeudaGPLAgua_Cob", !flag);
    adco("#txtRIDeudaGPLAgua_Cob", flag);    
    radco("#txtRMDeudaGPLAgua_Cob", !flag);
    adco("#txtRMDeudaGPLAgua_Cob", flag);
    if(flag)$("#txtRIDeudaGPLAgua_Cob").focus();
}
function cargarServiceGPLAgua_Cob(listaTipoServiceCAS){
    cargaDataAutoComp(listaTipoServiceCAS, "#txtIdTipoServiceGPLAgua_Cob", "#txtDescTipoServiceGPLAgua_Cob", "#txtCanLevantamientosGPLAgua_Cob");
}