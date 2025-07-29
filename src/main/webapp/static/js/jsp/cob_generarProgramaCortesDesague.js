function inicializar_cob_generarProgramaCortesDesague(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias, listaTipoServiceCAS){
    $(".op_2_GPCDesague_Cob").hide();
    $("#txtNumProgramaCortesGPCDesague_Cob").val("");
    crearComponentesGPCDesague_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias,listaTipoServiceCAS);
    asignarEventosGPCDesague_Cob();
}
function crearComponentesGPCDesague_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias,listaTipoServiceCAS){
    
    crearTablaCategoriasGPCDesague_Cob("#listCategoriasGPCDesague_Cob");
    crearTablaZonaGPCDesague_Cob("#listGPCDesague_Cob");    
    
    $("#btn_generarProgCortesGPCDesague_Cob").button();
    $("#btnGenerarPrevioProgramaCortesGPCDesague_Cob").button();
    $("#btn_imprimirGPCDesague_Cob").button();
    estilizaBoton("#btn_generarProgCortesGPCDesague_Cob", BTN.GENERAR);
    estilizaBoton("#btnGenerarPrevioProgramaCortesGPCDesague_Cob",BTN.BUSCAR);
    estilizaBoton("#btn_imprimirGPCDesague_Cob",BTN.DESCARGAR_ARCHIVO);
    crearPeriodo( "#txtMesGPCDesague_Cob",  "#txtHPeriodoGPCDesague_Cob",  "#txtAnioGPCDesague_Cob",  "#txtAnioGPCDesague_Cob", objPeriodo, "#txt_idProvinciaGPCDesague_Cob");
    crearDialogMensajeConfirmacion( "#dialog_generarProgramaCortesGPCDesague_Cob" , null, function(){
        generarProgramaCortesGPCDesague_Cob();
    }, 
    null, "\u00BF DESEA GENERAR PROGRAMA DE CORTES ?");
    cargaDataAutoProvinciaDistritosGPCDesague_Cob(listaProvincias,provinciaUsuario,distritoUsuario);
    $("#btn_generarProgCortesGPCDesague_Cob").button('option','disabled',true);
    $("#btn_imprimirGPCDesague_Cob").button('option','disabled',true);
    cargarListaCategoriaEnTablaGPCDesague_Cob(listaCategorias,"#listCategoriasGPCDesague_Cob");
    cargarServiceGPCDesague_Cob(listaTipoServiceCAS);
}
function cargarListaCategoriaEnTablaGPCDesague_Cob(listaCategorias,tabla){
    var listaCategoriasJson = JSON.parse(listaCategorias);
    for (var i in listaCategoriasJson) {
        listaCategoriasJson[i].idCateOculto=listaCategoriasJson[i].id;
        listaCategoriasJson[i].acc ="<input type='button' id='btn_GPCDesague_Cob_"+listaCategoriasJson[i].id+"' class='btnTr' value="+listaCategoriasJson[i].id+">";
        listaCategoriasJson[i].desc = listaCategoriasJson[i].descripcion;
        listaCategoriasJson[i].sel = "SI";
    }

    $(tabla).clearGridData();
    $(tabla).jqGrid('setGridParam', {
        data: listaCategoriasJson
    });
    $(tabla).trigger('reloadGrid');
}
function tieneCategoriasSelecGPCDesague_Cob() {
    var array = getCategoriasSeleccionadasGPCDesague_Cob();
    return array.length > 0;
}
function getCategoriasSeleccionadasGPCDesague_Cob() {
    var listaCategorias = $("#listCategoriasGPCDesague_Cob").getGridParam('data');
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
function crearTablaCategoriasGPCDesague_Cob(tabla, pie){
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
        connectWith:'#listCategoriasGPCDesague_Cob',
        beforedrop: function (ev, ui, getdata, $source, $target) {
            var acceptId = $(ui.draggable).attr("id");
            $(tabla).jqGrid('delRowData',acceptId);
        }        
    });
    
}

function crearTablaZonaGPCDesague_Cob(){
    
    $("#tablaZonasGPCDesague_Cob").html("<table id='listZonasGPCDesague_Cob'></table><div id='plistZonasGPCDesague_Cob'></div>");
    jQuery("#listZonasGPCDesague_Cob").jqGrid({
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
        //pager: "#plistZonasGPCDesague_Cob",
        viewrecords: true,

        caption: "Lista de zonas"
    });   
    $("#btnAgregarGPCDesague_Cob").button("option","disabled",true);
    jQuery("#listZonasGPCDesague_Cob").jqGrid('gridDnD',
    {
        connectWith:'#listZonasGPCDesague_Cob',
        beforedrop: function (ev, ui, getdata, $source, $target) {
            var acceptId = $(ui.draggable).attr("id");
            $("#listZonasGPCDesague_Cob").jqGrid('delRowData',acceptId);
        }        
    });
    
}

function asignarEventosGPCDesague_Cob(){
    saltoSiguiente("#txt_idSectorGPCDesague_Cob", "#txtIdTipoServiceGPCDesague_Cob",'num');
    saltoSiguiente("#txtNumZonaGPCDesague_Cob", "#txtIdTipoServiceGPCDesague_Cob",'num');            
    saltoSiguiente("#chkRangoDeudaGPCDesague_Cob", "#txtCanCortesGPCDesague_Cob");        
    saltoSiguiente("#txtCanCortesGPCDesague_Cob", "#btnGenerarPrevioProgramaCortesGPCDesague_Cob",'num');        
    saltoSiguiente("#radOpcIgualAGPCDesague_Cob", "#txtNumMesesGPCDesague_Cob");        
    saltoSiguiente("#radOpcMayorAGPCDesague_Cob", "#txtNumMesesGPCDesague_Cob");        
    saltoSiguiente("#radOpcMayorIgualAGPCDesague_Cob", "#txtNumMesesGPCDesague_Cob");        
    saltoSiguiente("#txtNumMesesGPCDesague_Cob", "#chkRangoDeudaGPCDesague_Cob", 'num');        
//    saltoSiguiente("#chkPrioridadMesesAdeudadosGPCDesague_Cob", "#btn_generarProgCortesGPCDesague_Cob");        
    saltoSiguiente("#txtRIDeudaGPCDesague_Cob", "#txtRMDeudaGPCDesague_Cob", 'num', 2);
    saltoSiguiente("#txtRMDeudaGPCDesague_Cob", "#txtCanCortesGPCDesague_Cob", 'num', 2, function(){
        //Verificar si los rangos son correctos
        if(Number($("#txtRIDeudaGPCDesague_Cob").val())>Number($("#txtRMDeudaGPCDesague_Cob").val())){
            setMensaje("#mensajeGPCDesague_Cob", "ERROR: RANGO SUPERIOR DEBE SER MAYOR A RANGO INFERIOR", MSG.FRACASO);
            $("#txtRIDeudaGPCDesague_Cob").focus();
        }
    });

    $("#rbt_SectorGPCDesague_Cob").click(function(){
        if($("#rbt_SectorGPCDesague_Cob").is(":checked")){            
            $(".op_2_GPCDesague_Cob").hide();
            $(".op_1_GPCDesague_Cob").show();
            $(".clasCajasOp2GPCDesague_Cob").val("");
            $(".clasCajasOp2GPCDesague_Cob").val("");
            $("#btn_generarProgCortesGPCDesague_Cob").button('option','disabled',true);
            $("#txt_idDistritoGPCDesague_Cob").focus();
            $("#listZonasGPCDesague_Cob").clearGridData();
            $("#listTablaPrevioCortesGPCDesague_Cob").clearGridData();
        }
    }); 
    $("#rbtZonaGPCDesague_Cob").click(function(){        
        $(".op_1_GPCDesague_Cob").hide();
        $(".op_2_GPCDesague_Cob").show();
        $(".clasCajasOp1GPCDesague_Cob").val("");
        $(".clasCajasOp2GPCDesague_Cob").val("");
        $("#btn_generarProgCortesGPCDesague_Cob").button('option','disabled',true);
        $("#listTablaPrevioCortesGPCDesague_Cob").clearGridData();
        $("#txt_idDistritoGPCDesague_Cob").focus();
    });
    $("#chkPrioridadMesesAdeudadosGPCDesague_Cob").click(function(){        
        var label = $("label[for=chkPrioridadMesesAdeudadosGPCDesague_Cob]");
        $(label).removeClass();
        if($(this).is(":checked")){
            $(label).html("PRIORIDAD: SUMINISTROS CON MENOR N\xdaMERO DE MESES CORTADO");
            $(label).addClass("lbinfo2");
        }else{
            $(label).html("PRIORIDAD: SUMINISTROS CON MAYOR N\xdaMERO DE MESES CORTADO");
            $(label).addClass("lbFracaso");
        }
    });
    
    $("input[name=radOpcionesMesesGPCDesague_Cob]").click(function(){
        $("#txtNumMesesGPCDesague_Cob").focus();
    });
    $("#btnGenerarPrevioProgramaCortesGPCDesague_Cob").click(function(){
        var prueba = datosObligatoriosGPCDesague_Cob();
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGPCDesague_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");            
        }else{
            $("#mensajeGPCDesague_Cob").html("");
            if (tieneCategoriasSelecGPCDesague_Cob() === true) {
                setMensaje("#mensajeGPCDesague_Cob", "", MSG.FRACASO, true);
            } else {
                setMensaje("#mensajeGPCDesague_Cob", "SELECCIONE AL MENOS UNA CATEGOR\xEDA", MSG.FRACASO, true);
                return;
            }
            obtenerPrevioProgramaCortesGPCDesague_Cob();
        }
    });    
    $("#btn_generarProgCortesGPCDesague_Cob").click(function(){
        var prueba = datosObligatoriosGPCDesague_Cob();
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGPCDesague_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");            
        }else{
            $("#mensajeGPCDesague_Cob").html("");
            if (tieneCategoriasSelecGPCDesague_Cob() === true) {
                setMensaje("#mensajeGPCDesague_Cob", "", MSG.FRACASO, true);
            } else {
                setMensaje("#mensajeGPCDesague_Cob", "SELECCIONE AL MENOS UNA CATEGOR\xEDA", MSG.FRACASO, true);
                return;
            }
            $("#dialog_generarProgramaCortesGPCDesague_Cob").dialog("open");
        }
    });
    $("#btn_imprimirGPCDesague_Cob").click(function(){
        $.download('GenerarReporte_ProgramaCortes.htm','filename=reporte&format=pdf&numPrograma='+$("#txtNumProgramaCortesGPCDesague_Cob").val(),'btn_imprimirGPCDesague_Cob','mensajeGPCDesague_Cob');
    });
    
    /*EVENTO PARA EL CHECK POR RANGO DE DEUDA*/
    $("#chkRangoDeudaGPCDesague_Cob").click(function(){
       habilitarCajasRangoGPCDesague_Cob($(this).is(":checked"));
    });
}
function datosObligatoriosGPCDesague_Cob(){
    var prueba =[
        {
            id:"#txtMesGPCDesague_Cob",
            descripcion:"MES"
        },
        {
            id:"#txtAnioGPCDesague_Cob",
            descripcion:"A&Ntilde;O"
        },
        {
            id:"#txt_idProvinciaGPCDesague_Cob",
            descripcion:"PROVINCIA"
        },
        {
            id:"#txt_idDistritoGPCDesague_Cob",
            descripcion:"DISTRITO"
        },
        {
            id:"#txtIdCicloGPCDesague_Cob",
            descripcion:"CICLO"
        },
        {
            id:"#txtCanCortesGPCDesague_Cob",
            descripcion:"CANTIDAD_DE_CORTES"
        },,
        {
            id:"#txtIdTipoServiceGPCDesague_Cob",
            descripcion:"SERVICE"
        }
        ];
        if($("#rbt_SectorGPCDesague_Cob").is(":checked")){
            var miSector ={
                id:"#txt_idSectorGPCDesague_Cob",
                descripcion:"SECTOR"
            };
            prueba.push(miSector);
        }
        if($("#rbtZonaGPCDesague_Cob").is(":checked")){
            var miZona ={
                id:"#txtNumZonaGPCDesague_Cob",
                descripcion:"ZONA"
            };
            prueba.push(miZona);
            
        }
        if($("#chkRangoDeudaGPCDesague_Cob").is(":checked")){
            prueba.push({
                id:"#txtRIDeudaGPCDesague_Cob",
                descripcion:"RANGO_INFERIOR"
            },{
                id:"#txtRMDeudaGPCDesague_Cob",
                descripcion:"RANGO_SUPERIOR"
            });
            
        }
        return prueba;
}
function cargaDataAutoProvinciaDistritosGPCDesague_Cob(listaProvincias, usuarioProvincia, usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,         
        idCompProvincia : "#txt_idProvinciaGPCDesague_Cob",
        descCompProvincia : "#txt_descProvinciaGPCDesague_Cob",
        idCompDistrito : "#txt_idDistritoGPCDesague_Cob",        
        descCompDistrito : "#txt_descDistritoGPCDesague_Cob",
        idCompSiguiente : "#txtIdCicloGPCDesague_Cob",
        funcionDistrito : funcionDistritoAutoCompGPCDesague_Cob
            
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompGPCDesague_Cob(idProvincia){
    return function(idDistrito){
        obtenerZonas(idProvincia, idDistrito,"#txtNumZonaGPCDesague_Cob" ,"#txtTipoZonaGPCDesague_Cob", "#txtDescZonaGPCDesague_Cob", "#radOpcIgualAGPCDesague_Cob",
            false,function(idZona){
                llenarZonasGPCDesague_Cob(idZona);                
            });    
        obtenerSectorComercial(idProvincia, idDistrito, "#txt_idSectorGPCDesague_Cob", "#txt_descSectorGPCDesague_Cob", "#radOpcIgualAGPCDesague_Cob",null,true);
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloGPCDesague_Cob", "#txtDescCicloGPCDesague_Cob", "#txt_idSectorGPCDesague_Cob");
        $("#btn_generarProgCortesGPCDesague_Cob").button('option','disabled',true);
        $("#listTablaPrevioCortesGPCDesague_Cob").clearGridData();
    };
}

function llenarZonasGPCDesague_Cob(idZona){
    if(getItemFromJQGRID("#listZonasGPCDesague_Cob", idZona) !==null){
        $("#mensajeGPCDesague_Cob").html("<span class='lbFracaso'>ZONA YA AGREGADA</span>");
        return;
    }else $("#mensajeGPCDesague_Cob").html("");
    
    var arrayZona ={};
    //arrayZona.id= jQuery("#listZonasGPCDesague_Cob").getGridParam('data').length;
    arrayZona.id=$("#txtNumZonaGPCDesague_Cob").val();
    arrayZona.tipoZona= $("#txtTipoZonaGPCDesague_Cob").val();
    arrayZona.descZona=$("#txtDescZonaGPCDesague_Cob").val();    
    arrayZona.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btn_tbm_'"+arrayZona.id+" class='btnTr'onclick='eliminarRegistroTablaGPCDesague_Cob(\u0022"+arrayZona.id+"\u0022,\u0022listZonasGPCDesague_Cob\u0022)' ><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
    $("#listZonasGPCDesague_Cob").addRowData( arrayZona.id,arrayZona,"last");
    //$("#listZonasGPCDesague_Cob").addRowData($("#listServiciosISS_Mac").getGridParam('records'),tbServicio,"last");
    $("#listZonasGPCDesague_Cob").trigger('reloadGrid');
}

function eliminarRegistroTablaGPCDesague_Cob(id, listTabla){        
    jQuery("#"+listTabla).delRowData(id); 
    $("#"+listTabla).trigger('reloadGrid');
}
function getCategoriasSeleccionadasCadenaGPCDesague_Cob() {
    var listaCategorias = $("#listCategoriasGPCDesague_Cob").getGridParam('data');
    var cadena = "";
    for (var i in listaCategorias) {
        if (listaCategorias[i].sel === "SI") {
            cadena = cadena+","+listaCategorias[i].id;
        }
    }
    return cadena;
}
function obtenerPrevioProgramaCortesGPCDesague_Cob(){
    var miData = new Object();
    miData.idProvincia=$("#txt_idProvinciaGPCDesague_Cob").val();
    miData.idDistrito=$("#txt_idDistritoGPCDesague_Cob").val();
    miData.idCiclo=$("#txtIdCicloGPCDesague_Cob").val();
    miData.anio=$("#txtAnioGPCDesague_Cob").val();
    miData.mes=$("#txtMesGPCDesague_Cob").val();
    miData.canCortes=$("#txtCanCortesGPCDesague_Cob").val();    
    //var arrayIdCat=jQuery("#listCategoriasGPCDesague_Cob").jqGrid('getCol','id',false);
    //miData.arrayIdCat=JSON.stringify(arrayIdCat);
    miData.cadenaIdCategorias=getCategoriasSeleccionadasCadenaGPCDesague_Cob();    
    miData.cadenaIdZonas=jQuery("#listZonasGPCDesague_Cob").jqGrid('getCol','id',false).toString();
//    miData.prioridadMesesAdeudados=valch("#chkPrioridadMesesAdeudadosGPCDesague_Cob");
    miData.flagPorRangoDeuda=valch("#chkRangoDeudaGPCDesague_Cob");
    miData.rangoInferior=$("#txtRIDeudaGPCDesague_Cob").val();
    miData.rangoSuperior=$("#txtRMDeudaGPCDesague_Cob").val();
    miData.opcionNumMeses=$("input[name=radOpcionesMesesGPCDesague_Cob]:checked").val();
    miData.numMeses=$("#txtNumMesesGPCDesague_Cob").val();
            
    if($("#rbt_SectorGPCDesague_Cob").is(":checked")){        
        miData.idSector=$("#txt_idSectorGPCDesague_Cob").val();
        miData.numZona= 0;
    }
    if($("#rbtZonaGPCDesague_Cob").is(":checked")){
        miData.idSector=0;
        miData.numZona=0;//$("#txtNumZonaGPCDesague_Cob").val();
    }
    
    ajaxGeneral("buscarPrevioProgramaCortesDesague.htm", miData,
        function(){
            $("#btn_generarProgCortesGPCDesague_Cob").button('option','disabled',true);
            $("#btnGenerarPrevioProgramaCortesGPCDesague_Cob").button('option','disabled',true);
            $("#btn_imprimirGPCDesague_Cob").button('option','disabled',true);
            setMensaje("#mensajeGPCDesague_Cob", "OBTENIENDO PREVIO...", MSG.INFO);
            $("#txtNumProgramaCortesGPCDesague_Cob").val("");
            llenaTablaPrevioPadronCortesGPCDesague_Cob("");
            $("#txtTotalCortesEncontradosGPCDesague_Cob").val("");
            $("#txtTotalCortesXGenerarGPCDesague_Cob").val("");
            $("#btn_imprimirGPCDesague_Cob").button('option','disabled',true);
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#mensajeGPCDesague_Cob").html(msg);
                var datat = JSON.parse(data);
                llenaTablaPrevioPadronCortesGPCDesague_Cob(datat);
                $("#btn_generarProgCortesGPCDesague_Cob").button('option','disabled',false);
            }, function(msg){
                $("#mensajeGPCDesague_Cob").html(msg);
            }, function(msg){
                $("#mensajeGPCDesague_Cob").html(msg);
            });
        },function(){}, function(){
            $("#btnGenerarPrevioProgramaCortesGPCDesague_Cob").button('option','disabled',false);
        });
}
function llenaTablaPrevioPadronCortesGPCDesague_Cob(datar){
    var lastSel;
    $("#divTablaPrevioProgramaCortesGPCDesague_Cob").html("<table id='listTablaPrevioCortesGPCDesague_Cob'></table><div id='plistTablaPrevioCortesGPCDesague_Cob'></div>");
    jQuery("#listTablaPrevioCortesGPCDesague_Cob").jqGrid({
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
                jQuery("#listTablaPrevioCortesGPCDesague_Cob").saveRow(lastSel,true,'clientArray');   
                jQuery("#listTablaPrevioCortesGPCDesague_Cob").editRow(id,true);
            }  
            lastSel=id;
        },

        pager: "#plistTablaPrevioCortesGPCDesague_Cob",
        viewrecords: true,
        caption: "Tabla previo cortes"
    }).navGrid('#plistTablaPrevioCortesGPCDesague_Cob', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#listTablaPrevioCortesGPCDesague_Cob");

}
function enviarSuministroParaCorteDesague(){
    var suministrosEnviar=[];
    var listaSuministrosParaCorte = $("#listTablaPrevioCortesGPCDesague_Cob").getGridParam('data');
    for(var i in listaSuministrosParaCorte){
        suministrosEnviar.push({
                numSuministro:listaSuministrosParaCorte[i].numSuministro
            });
    }
    return suministrosEnviar;
}
function generarProgramaCortesGPCDesague_Cob(){
    
    var miData = new Object();
    miData.idProvincia=$("#txt_idProvinciaGPCDesague_Cob").val();
    miData.idDistrito=$("#txt_idDistritoGPCDesague_Cob").val();
    miData.idCiclo=$("#txtIdCicloGPCDesague_Cob").val();
    miData.anio=$("#txtAnioGPCDesague_Cob").val();
    miData.mes=$("#txtMesGPCDesague_Cob").val();
    miData.canCortes=$("#txtCanCortesGPCDesague_Cob").val();    
    //var arrayIdCat=jQuery("#listCategoriasGPCDesague_Cob").jqGrid('getCol','id',false);
    //miData.arrayIdCat=JSON.stringify(arrayIdCat);
    miData.cadenaIdCategorias=getCategoriasSeleccionadasCadenaGPCDesague_Cob();    
    miData.cadenaIdZonas=jQuery("#listZonasGPCDesague_Cob").jqGrid('getCol','id',false).toString();
//    miData.prioridadMesesAdeudados=valch("#chkPrioridadMesesAdeudadosGPCDesague_Cob");
    miData.flagPorRangoDeuda=valch("#chkRangoDeudaGPCDesague_Cob");
    miData.rangoInferior=$("#txtRIDeudaGPCDesague_Cob").val();
    miData.rangoSuperior=$("#txtRMDeudaGPCDesague_Cob").val();
    miData.opcionNumMeses=$("input[name=radOpcionesMesesGPCDesague_Cob]:checked").val();
    miData.numMeses=$("#txtNumMesesGPCDesague_Cob").val();
    miData.idTipoService=$("#txtIdTipoServiceGPCDesague_Cob").val();
    miData.SuministrosParaCorte=JSON.stringify(enviarSuministroParaCorteDesague());
    if($("#rbt_SectorGPCDesague_Cob").is(":checked")){        
        miData.idSector=$("#txt_idSectorGPCDesague_Cob").val();
        miData.numZona= 0;
    }
    if($("#rbtZonaGPCDesague_Cob").is(":checked")){
        miData.idSector=0;
        miData.numZona=0;//$("#txtNumZonaGPCDesague_Cob").val();
    }
    
    ajaxGeneral("generarProgramaCortesDesague.htm", miData,
        function(){
            $("#btn_generarProgCortesGPCDesague_Cob").button('option','disabled',true);
            setMensaje("#mensajeGPCDesague_Cob", "GENERANDO...", MSG.INFO);
            $("#txtNumProgramaCortesGPCDesague_Cob").val("");
            $("#txtTotalCortesEncontradosGPCDesague_Cob").val("");
            $("#txtTotalCortesXGenerarGPCDesague_Cob").val("");
            $("#btn_imprimirGPCDesague_Cob").button('option','disabled',true);
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#mensajeGPCDesague_Cob").html(msg);
                var datar = JSON.parse(data);
                $("#txtNumProgramaCortesGPCDesague_Cob").val(datar.numPrograma);
                $("#txtTotalCortesEncontradosGPCDesague_Cob").val(datar.cantCortesEncontrados);
                $("#txtTotalCortesXGenerarGPCDesague_Cob").val(datar.cantCortesPorGenerar);
                $("#btn_imprimirGPCDesague_Cob").button('option','disabled',false);
            }, function(msg){
                $("#mensajeGPCDesague_Cob").html(msg);
            }, function(msg){
                $("#mensajeGPCDesague_Cob").html(msg);
            });
        },function(){}, function(){
            $("#btn_generarProgCortesGPCDesague_Cob").button('option','disabled',true);
        });
}

function habilitarCajasRangoGPCDesague_Cob(flag){
    radco("#txtRIDeudaGPCDesague_Cob", !flag);
    adco("#txtRIDeudaGPCDesague_Cob", flag);    
    radco("#txtRMDeudaGPCDesague_Cob", !flag);
    adco("#txtRMDeudaGPCDesague_Cob", flag);
    if(flag)$("#txtRIDeudaGPCDesague_Cob").focus();
}
function cargarServiceGPCDesague_Cob(listaTipoServiceCAS){
    cargaDataAutoComp(listaTipoServiceCAS, "#txtIdTipoServiceGPCDesague_Cob", "#txtDescTipoServiceGPCDesague_Cob", "#txtCanCortesGPCDesague_Cob");
}