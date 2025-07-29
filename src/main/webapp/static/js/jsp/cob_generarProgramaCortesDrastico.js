function inicializar_cob_generarProgramaCortesDrastico(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias,listaTipoServiceCAS){
    $(".op_2_GPCDRASTICO_Cob").hide();
    $("#txtNumProgramaCortesGPCDRASTICO_Cob").val("");
    crearComponentesGPCDRASTICO_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias,listaTipoServiceCAS);
    asignarEventosGPCDRASTICO_Cob();
}
function crearComponentesGPCDRASTICO_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo,listaCategorias,listaTipoServiceCAS){
    
    crearTablaCategoriasGPCDRASTICO_Cob("#listCategoriasGPCDRASTICO_Cob");
    crearTablaZonaGPCDRASTICO_Cob("#listGPCDRASTICO_Cob");    
    
    $("#btn_generarProgCortesGPCDRASTICO_Cob").button();
    $("#btnGenerarPrevioProgramaCortesGPCDRASTICO_Cob").button();
    $("#btn_imprimirGPCDRASTICO_Cob").button();
    estilizaBoton("#btn_generarProgCortesGPCDRASTICO_Cob", BTN.GENERAR);
    estilizaBoton("#btnGenerarPrevioProgramaCortesGPCDRASTICO_Cob",BTN.BUSCAR);
    estilizaBoton("#btn_imprimirGPCDRASTICO_Cob",BTN.DESCARGAR_ARCHIVO);
    crearPeriodo( "#txtMesGPCDRASTICO_Cob",  "#txtHPeriodoGPCDRASTICO_Cob",  "#txtAnioGPCDRASTICO_Cob",  "#txtAnioGPCDRASTICO_Cob", objPeriodo, "#txt_idProvinciaGPCDRASTICO_Cob");
    crearDialogMensajeConfirmacion( "#dialog_generarProgramaCortesGPCDRASTICO_Cob" , null, function(){
        generarProgramaCortesGPCDRASTICO_Cob();
    }, 
    null, "\u00BF DESEA GENERAR PROGRAMA DE CORTES ?");
    cargaDataAutoProvinciaDistritosGPCDRASTICO_Cob(listaProvincias,provinciaUsuario,distritoUsuario);
    $("#btn_generarProgCortesGPCDRASTICO_Cob").button('option','disabled',true);
    $("#btn_imprimirGPCDRASTICO_Cob").button('option','disabled',true);
    cargarListaCategoriaEnTablaGPCDRASTICO_Cob(listaCategorias,"#listCategoriasGPCDRASTICO_Cob");
    cargarServiceGPCDRASTICO_Cob(listaTipoServiceCAS);
}
function cargarListaCategoriaEnTablaGPCDRASTICO_Cob(listaCategorias,tabla){
    var listaCategoriasJson = JSON.parse(listaCategorias);
    for (var i in listaCategoriasJson) {
        listaCategoriasJson[i].idCateOculto=listaCategoriasJson[i].id;
        listaCategoriasJson[i].acc ="<input type='button' id='btn_GPCDRASTICO_Cob_"+listaCategoriasJson[i].id+"' class='btnTr' value="+listaCategoriasJson[i].id+">";
        listaCategoriasJson[i].desc = listaCategoriasJson[i].descripcion;
        listaCategoriasJson[i].sel = "SI";
    }

    $(tabla).clearGridData();
    $(tabla).jqGrid('setGridParam', {
        data: listaCategoriasJson
    });
    $(tabla).trigger('reloadGrid');
}
function tieneCategoriasSelecGPCDRASTICO_Cob() {
    var array = getCategoriasSeleccionadasGPCDRASTICO_Cob();
    return array.length > 0;
}
function getCategoriasSeleccionadasGPCDRASTICO_Cob() {
    var listaCategorias = $("#listCategoriasGPCDRASTICO_Cob").getGridParam('data');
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
function crearTablaCategoriasGPCDRASTICO_Cob(tabla, pie){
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
        connectWith:'#listCategoriasGPCDRASTICO_Cob',
        beforedrop: function (ev, ui, getdata, $source, $target) {
            var acceptId = $(ui.draggable).attr("id");
            $(tabla).jqGrid('delRowData',acceptId);
        }        
    });
    
}

function crearTablaZonaGPCDRASTICO_Cob(){
    
    $("#tablaZonasGPCDRASTICO_Cob").html("<table id='listZonasGPCDRASTICO_Cob'></table><div id='plistZonasGPCDRASTICO_Cob'></div>");
    jQuery("#listZonasGPCDRASTICO_Cob").jqGrid({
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
        //pager: "#plistZonasGPCDRASTICO_Cob",
        viewrecords: true,

        caption: "Lista de zonas"
    });   
    $("#btnAgregarGPCDRASTICO_Cob").button("option","disabled",true);
    jQuery("#listZonasGPCDRASTICO_Cob").jqGrid('gridDnD',
    {
        connectWith:'#listZonasGPCDRASTICO_Cob',
        beforedrop: function (ev, ui, getdata, $source, $target) {
            var acceptId = $(ui.draggable).attr("id");
            $("#listZonasGPCDRASTICO_Cob").jqGrid('delRowData',acceptId);
        }        
    });
    
}

function asignarEventosGPCDRASTICO_Cob(){
    saltoSiguiente("#txt_idSectorGPCDRASTICO_Cob", "#txtIdTipoServiceGPCDRASTICO_Cob",'num');
    saltoSiguiente("#txtNumZonaGPCDRASTICO_Cob", "#txtIdTipoServiceGPCDRASTICO_Cob",'num');            
    saltoSiguiente("#chkRangoDeudaGPCDRASTICO_Cob", "#txtCanCortesGPCDRASTICO_Cob");        
    saltoSiguiente("#txtCanCortesGPCDRASTICO_Cob", "#btnGenerarPrevioProgramaCortesGPCDRASTICO_Cob",'num');        
    saltoSiguiente("#radOpcIgualAGPCDRASTICO_Cob", "#txtNumMesesGPCDRASTICO_Cob");        
    saltoSiguiente("#radOpcMayorAGPCDRASTICO_Cob", "#txtNumMesesGPCDRASTICO_Cob");        
    saltoSiguiente("#radOpcMayorIgualAGPCDRASTICO_Cob", "#txtNumMesesGPCDRASTICO_Cob");        
    saltoSiguiente("#txtNumMesesGPCDRASTICO_Cob", "#chkRangoDeudaGPCDRASTICO_Cob", 'num');        
//    saltoSiguiente("#chkPrioridadMesesAdeudadosGPCDRASTICO_Cob", "#btn_generarProgCortesGPCDRASTICO_Cob");        
    saltoSiguiente("#txtRIDeudaGPCDRASTICO_Cob", "#txtRMDeudaGPCDRASTICO_Cob", 'num', 2);
    saltoSiguiente("#txtRMDeudaGPCDRASTICO_Cob", "#txtCanCortesGPCDRASTICO_Cob", 'num', 2, function(){
        //Verificar si los rangos son correctos
        if(Number($("#txtRIDeudaGPCDRASTICO_Cob").val())>Number($("#txtRMDeudaGPCDRASTICO_Cob").val())){
            setMensaje("#mensajeGPCDRASTICO_Cob", "ERROR: RANGO SUPERIOR DEBE SER MAYOR A RANGO INFERIOR", MSG.FRACASO);
            $("#txtRIDeudaGPCDRASTICO_Cob").focus();
        }
    });

    $("#rbt_SectorGPCDRASTICO_Cob").click(function(){
        if($("#rbt_SectorGPCDRASTICO_Cob").is(":checked")){            
            $(".op_2_GPCDRASTICO_Cob").hide();
            $(".op_1_GPCDRASTICO_Cob").show();
            $(".clasCajasOp2GPCDRASTICO_Cob").val("");
            $(".clasCajasOp2GPCDRASTICO_Cob").val("");
            $("#btn_generarProgCortesGPCDRASTICO_Cob").button('option','disabled',true);
            $("#txt_idDistritoGPCDRASTICO_Cob").focus();
            $("#listZonasGPCDRASTICO_Cob").clearGridData();
            $("#listTablaPrevioCortesGPCDRASTICO_Cob").clearGridData();
        }
    }); 
    $("#rbtZonaGPCDRASTICO_Cob").click(function(){        
        $(".op_1_GPCDRASTICO_Cob").hide();
        $(".op_2_GPCDRASTICO_Cob").show();
        $(".clasCajasOp1GPCDRASTICO_Cob").val("");
        $(".clasCajasOp2GPCDRASTICO_Cob").val("");
        $("#btn_generarProgCortesGPCDRASTICO_Cob").button('option','disabled',true);
        $("#listTablaPrevioCortesGPCDRASTICO_Cob").clearGridData();
        $("#txt_idDistritoGPCDRASTICO_Cob").focus();
    });
    $("#chkPrioridadMesesAdeudadosGPCDRASTICO_Cob").click(function(){        
        var label = $("label[for=chkPrioridadMesesAdeudadosGPCDRASTICO_Cob]");
        $(label).removeClass();
        if($(this).is(":checked")){
            $(label).html("PRIORIDAD: SUMINISTROS CON MENOR N\xdaMERO DE MESES CORTADO");
            $(label).addClass("lbinfo2");
        }else{
            $(label).html("PRIORIDAD: SUMINISTROS CON MAYOR N\xdaMERO DE MESES CORTADO");
            $(label).addClass("lbFracaso");
        }
    });
    
    $("input[name=radOpcionesMesesGPCDRASTICO_Cob]").click(function(){
        $("#txtNumMesesGPCDRASTICO_Cob").focus();
    });
    $("#btnGenerarPrevioProgramaCortesGPCDRASTICO_Cob").click(function(){
        var prueba = datosObligatoriosGPCDRASTICO_Cob();
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGPCDRASTICO_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");            
        }else{
            $("#mensajeGPCDRASTICO_Cob").html("");
            if (tieneCategoriasSelecGPCDRASTICO_Cob() === true) {
                setMensaje("#mensajeGPCDRASTICO_Cob", "", MSG.FRACASO, true);
            } else {
                setMensaje("#mensajeGPCDRASTICO_Cob", "SELECCIONE AL MENOS UNA CATEGOR\xEDA", MSG.FRACASO, true);
                return;
            }
            obtenerPrevioProgramaCortesGPCDRASTICO_Cob();
        }
    });    
    $("#btn_generarProgCortesGPCDRASTICO_Cob").click(function(){        
        var prueba = datosObligatoriosGPCDRASTICO_Cob();
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGPCDRASTICO_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");            
        }else{
            $("#mensajeGPCDRASTICO_Cob").html("");
            if (tieneCategoriasSelecGPCDRASTICO_Cob() === true) {
                setMensaje("#mensajeGPCDRASTICO_Cob", "", MSG.FRACASO, true);
            } else {
                setMensaje("#mensajeGPCDRASTICO_Cob", "SELECCIONE AL MENOS UNA CATEGOR\xEDA", MSG.FRACASO, true);
                return;
            }
            $("#dialog_generarProgramaCortesGPCDRASTICO_Cob").dialog("open");
        }
    });
    $("#btn_imprimirGPCDRASTICO_Cob").click(function(){        
        $.download('GenerarReporte_ProgramaCortes.htm','filename=reporte&format=pdf&numPrograma='+$("#txtNumProgramaCortesGPCDRASTICO_Cob").val(),'btn_imprimirGPCDRASTICO_Cob','mensajeGPCDRASTICO_Cob');
    });
    
    /*EVENTO PARA EL CHECK POR RANGO DE DEUDA*/
    $("#chkRangoDeudaGPCDRASTICO_Cob").click(function(){
       habilitarCajasRangoGPCDRASTICO_Cob($(this).is(":checked"));
    });
}
function datosObligatoriosGPCDRASTICO_Cob(){
    var prueba =[
        {
            id:"#txtMesGPCDRASTICO_Cob",
            descripcion:"MES"
        },
        {
            id:"#txtAnioGPCDRASTICO_Cob",
            descripcion:"A&Ntilde;O"
        },
        {
            id:"#txt_idProvinciaGPCDRASTICO_Cob",
            descripcion:"PROVINCIA"
        },
        {
            id:"#txt_idDistritoGPCDRASTICO_Cob",
            descripcion:"DISTRITO"
        },
        {
            id:"#txtIdCicloGPCDRASTICO_Cob",
            descripcion:"CICLO"
        },
        {
            id:"#txtCanCortesGPCDRASTICO_Cob",
            descripcion:"CANTIDAD_DE_CORTES"
        },
        {
            id:"#txtIdTipoServiceGPCDRASTICO_Cob",
            descripcion:"SERVICE"
        }
        ];
        if($("#rbt_SectorGPCDRASTICO_Cob").is(":checked")){
            var miSector ={
                id:"#txt_idSectorGPCDRASTICO_Cob",
                descripcion:"SECTOR"
            };
            prueba.push(miSector);
        }
        if($("#rbtZonaGPCDRASTICO_Cob").is(":checked")){
            var miZona ={
                id:"#txtNumZonaGPCDRASTICO_Cob",
                descripcion:"ZONA"
            };
            prueba.push(miZona);
            
        }
        if($("#chkRangoDeudaGPCDRASTICO_Cob").is(":checked")){
            prueba.push({
                id:"#txtRIDeudaGPCDRASTICO_Cob",
                descripcion:"RANGO_INFERIOR"
            },{
                id:"#txtRMDeudaGPCDRASTICO_Cob",
                descripcion:"RANGO_SUPERIOR"
            });
            
        }
        return prueba;
}
function cargaDataAutoProvinciaDistritosGPCDRASTICO_Cob(listaProvincias, usuarioProvincia, usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,         
        idCompProvincia : "#txt_idProvinciaGPCDRASTICO_Cob",
        descCompProvincia : "#txt_descProvinciaGPCDRASTICO_Cob",
        idCompDistrito : "#txt_idDistritoGPCDRASTICO_Cob",        
        descCompDistrito : "#txt_descDistritoGPCDRASTICO_Cob",
        idCompSiguiente : "#txtIdCicloGPCDRASTICO_Cob",
        funcionDistrito : funcionDistritoAutoCompGPCDRASTICO_Cob
            
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompGPCDRASTICO_Cob(idProvincia){
    return function(idDistrito){
        obtenerZonas(idProvincia, idDistrito,"#txtNumZonaGPCDRASTICO_Cob" ,"#txtTipoZonaGPCDRASTICO_Cob", "#txtDescZonaGPCDRASTICO_Cob", "#radOpcIgualAGPCDRASTICO_Cob",
            false,function(idZona){
                llenarZonasGPCDRASTICO_Cob(idZona);                
            });    
        obtenerSectorComercial(idProvincia, idDistrito, "#txt_idSectorGPCDRASTICO_Cob", "#txt_descSectorGPCDRASTICO_Cob", "#radOpcIgualAGPCDRASTICO_Cob",null,true);
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloGPCDRASTICO_Cob", "#txtDescCicloGPCDRASTICO_Cob", "#txt_idSectorGPCDRASTICO_Cob");
        $("#btn_generarProgCortesGPCDRASTICO_Cob").button('option','disabled',true);
        $("#listTablaPrevioCortesGPCDRASTICO_Cob").clearGridData();
    };
}

function llenarZonasGPCDRASTICO_Cob(idZona){
    if(getItemFromJQGRID("#listZonasGPCDRASTICO_Cob", idZona) !==null){
        $("#mensajeGPCDRASTICO_Cob").html("<span class='lbFracaso'>ZONA YA AGREGADA</span>");
        return;
    }else $("#mensajeGPCDRASTICO_Cob").html("");
    
    var arrayZona ={};
    //arrayZona.id= jQuery("#listZonasGPCDRASTICO_Cob").getGridParam('data').length;
    arrayZona.id=$("#txtNumZonaGPCDRASTICO_Cob").val();
    arrayZona.tipoZona= $("#txtTipoZonaGPCDRASTICO_Cob").val();
    arrayZona.descZona=$("#txtDescZonaGPCDRASTICO_Cob").val();    
    arrayZona.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btn_tbm_'"+arrayZona.id+" class='btnTr'onclick='eliminarRegistroTablaGPCDRASTICO_Cob(\u0022"+arrayZona.id+"\u0022,\u0022listZonasGPCDRASTICO_Cob\u0022)' ><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
    $("#listZonasGPCDRASTICO_Cob").addRowData( arrayZona.id,arrayZona,"last");
    //$("#listZonasGPCDRASTICO_Cob").addRowData($("#listServiciosISS_Mac").getGridParam('records'),tbServicio,"last");
    $("#listZonasGPCDRASTICO_Cob").trigger('reloadGrid');
}

function eliminarRegistroTablaGPCDRASTICO_Cob(id, listTabla){        
    jQuery("#"+listTabla).delRowData(id); 
    $("#"+listTabla).trigger('reloadGrid');
}
function getCategoriasSeleccionadasCadenaGPCDRASTICO_Cob() {
    var listaCategorias = $("#listCategoriasGPCDRASTICO_Cob").getGridParam('data');
    var cadena = "";
    for (var i in listaCategorias) {
        if (listaCategorias[i].sel === "SI") {
            cadena = cadena+","+listaCategorias[i].id;
        }
    }
    return cadena;
}
function obtenerPrevioProgramaCortesGPCDRASTICO_Cob(){
    var miData = new Object();
    miData.idProvincia=$("#txt_idProvinciaGPCDRASTICO_Cob").val();
    miData.idDistrito=$("#txt_idDistritoGPCDRASTICO_Cob").val();
    miData.idCiclo=$("#txtIdCicloGPCDRASTICO_Cob").val();
    miData.anio=$("#txtAnioGPCDRASTICO_Cob").val();
    miData.mes=$("#txtMesGPCDRASTICO_Cob").val();
    miData.canCortes=$("#txtCanCortesGPCDRASTICO_Cob").val();    
    //var arrayIdCat=jQuery("#listCategoriasGPCDRASTICO_Cob").jqGrid('getCol','id',false);
    //miData.arrayIdCat=JSON.stringify(arrayIdCat);
    miData.cadenaIdCategorias=getCategoriasSeleccionadasCadenaGPCDRASTICO_Cob();    
    miData.cadenaIdZonas=jQuery("#listZonasGPCDRASTICO_Cob").jqGrid('getCol','id',false).toString();
//    miData.prioridadMesesAdeudados=valch("#chkPrioridadMesesAdeudadosGPCDRASTICO_Cob");
    miData.flagPorRangoDeuda=valch("#chkRangoDeudaGPCDRASTICO_Cob");
    miData.rangoInferior=$("#txtRIDeudaGPCDRASTICO_Cob").val();
    miData.rangoSuperior=$("#txtRMDeudaGPCDRASTICO_Cob").val();
    miData.opcionNumMeses=$("input[name=radOpcionesMesesGPCDRASTICO_Cob]:checked").val();
    miData.numMeses=$("#txtNumMesesGPCDRASTICO_Cob").val();
            
    if($("#rbt_SectorGPCDRASTICO_Cob").is(":checked")){        
        miData.idSector=$("#txt_idSectorGPCDRASTICO_Cob").val();
        miData.numZona= 0;
    }
    if($("#rbtZonaGPCDRASTICO_Cob").is(":checked")){
        miData.idSector=0;
        miData.numZona=0;//$("#txtNumZonaGPCDRASTICO_Cob").val();
    }
    
    ajaxGeneral("buscarPrevioProgramaCortesDrastico.htm", miData,
        function(){
            $("#btn_generarProgCortesGPCDRASTICO_Cob").button('option','disabled',true);
            $("#btnGenerarPrevioProgramaCortesGPCDRASTICO_Cob").button('option','disabled',true);
            $("#btn_imprimirGPCDRASTICO_Cob").button('option','disabled',true);
            setMensaje("#mensajeGPCDRASTICO_Cob", "OBTENIENDO PREVIO...", MSG.INFO);
            $("#txtNumProgramaCortesGPCDRASTICO_Cob").val("");
            llenaTablaPrevioPadronCortesGPCDRASTICO_Cob("");
            $("#txtTotalCortesEncontradosGPCDRASTICO_Cob").val("");
            $("#txtTotalCortesXGenerarGPCDRASTICO_Cob").val("");
            $("#btn_imprimirGPCDRASTICO_Cob").button('option','disabled',true);
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#mensajeGPCDRASTICO_Cob").html(msg);
                var datat = JSON.parse(data);
                llenaTablaPrevioPadronCortesGPCDRASTICO_Cob(datat);
                $("#btn_generarProgCortesGPCDRASTICO_Cob").button('option','disabled',false);
            }, function(msg){
                $("#mensajeGPCDRASTICO_Cob").html(msg);
            }, function(msg){
                $("#mensajeGPCDRASTICO_Cob").html(msg);
            });
        },function(){}, function(){
            $("#btnGenerarPrevioProgramaCortesGPCDRASTICO_Cob").button('option','disabled',false);
        });
}
function llenaTablaPrevioPadronCortesGPCDRASTICO_Cob(datar){
    var lastSel;
    $("#divTablaPrevioProgramaCortesGPCDRASTICO_Cob").html("<table id='listTablaPrevioCortesGPCDRASTICO_Cob'></table><div id='plistTablaPrevioCortesGPCDRASTICO_Cob'></div>");
    jQuery("#listTablaPrevioCortesGPCDRASTICO_Cob").jqGrid({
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
                jQuery("#listTablaPrevioCortesGPCDRASTICO_Cob").saveRow(lastSel,true,'clientArray');   
                jQuery("#listTablaPrevioCortesGPCDRASTICO_Cob").editRow(id,true);
            }  
            lastSel=id;
        },

        pager: "#plistTablaPrevioCortesGPCDRASTICO_Cob",
        viewrecords: true,
        caption: "Tabla previo cortes"
    }).navGrid('#plistTablaPrevioCortesGPCDRASTICO_Cob', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#listTablaPrevioCortesGPCDRASTICO_Cob");

}
function enviarSuministroParaCorteDrastico(){
    var suministrosEnviar=[];
    var listaSuministrosParaCorte = $("#listTablaPrevioCortesGPCDRASTICO_Cob").getGridParam('data');
    for(var i in listaSuministrosParaCorte){
        suministrosEnviar.push({
                numSuministro:listaSuministrosParaCorte[i].numSuministro
            });
    }
    return suministrosEnviar;
}
function generarProgramaCortesGPCDRASTICO_Cob(){
    
    var miData = new Object();
    miData.idProvincia=$("#txt_idProvinciaGPCDRASTICO_Cob").val();
    miData.idDistrito=$("#txt_idDistritoGPCDRASTICO_Cob").val();
    miData.idCiclo=$("#txtIdCicloGPCDRASTICO_Cob").val();
    miData.anio=$("#txtAnioGPCDRASTICO_Cob").val();
    miData.mes=$("#txtMesGPCDRASTICO_Cob").val();
    miData.canCortes=$("#txtCanCortesGPCDRASTICO_Cob").val();    
    //var arrayIdCat=jQuery("#listCategoriasGPCDRASTICO_Cob").jqGrid('getCol','id',false);
    //miData.arrayIdCat=JSON.stringify(arrayIdCat);
    miData.cadenaIdCategorias=getCategoriasSeleccionadasCadenaGPCDRASTICO_Cob();    
    miData.cadenaIdZonas=jQuery("#listZonasGPCDRASTICO_Cob").jqGrid('getCol','id',false).toString();
//    miData.prioridadMesesAdeudados=valch("#chkPrioridadMesesAdeudadosGPCDRASTICO_Cob");
    miData.flagPorRangoDeuda=valch("#chkRangoDeudaGPCDRASTICO_Cob");
    miData.rangoInferior=$("#txtRIDeudaGPCDRASTICO_Cob").val();
    miData.rangoSuperior=$("#txtRMDeudaGPCDRASTICO_Cob").val();
    miData.opcionNumMeses=$("input[name=radOpcionesMesesGPCDRASTICO_Cob]:checked").val();
    miData.numMeses=$("#txtNumMesesGPCDRASTICO_Cob").val();
    miData.idTipoService=$("#txtIdTipoServiceGPCDRASTICO_Cob").val();
    miData.SuministrosParaCorte=JSON.stringify(enviarSuministroParaCorteDrastico());
    if($("#rbt_SectorGPCDRASTICO_Cob").is(":checked")){        
        miData.idSector=$("#txt_idSectorGPCDRASTICO_Cob").val();
        miData.numZona= 0;
    }
    if($("#rbtZonaGPCDRASTICO_Cob").is(":checked")){
        miData.idSector=0;
        miData.numZona=0;//$("#txtNumZonaGPCDRASTICO_Cob").val();
    }
    
    ajaxGeneral("generarProgramaCortesDrastico.htm", miData,
        function(){
            $("#btn_generarProgCortesGPCDRASTICO_Cob").button('option','disabled',true);
            setMensaje("#mensajeGPCDRASTICO_Cob", "GENERANDO...", MSG.INFO);
            $("#txtNumProgramaCortesGPCDRASTICO_Cob").val("");
            $("#txtTotalCortesEncontradosGPCDRASTICO_Cob").val("");
            $("#txtTotalCortesXGenerarGPCDRASTICO_Cob").val("");
            $("#btn_imprimirGPCDRASTICO_Cob").button('option','disabled',true);
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#mensajeGPCDRASTICO_Cob").html(msg);
                var datar = JSON.parse(data);
                $("#txtNumProgramaCortesGPCDRASTICO_Cob").val(datar.numPrograma);
                $("#txtTotalCortesEncontradosGPCDRASTICO_Cob").val(datar.cantCortesEncontrados);
                $("#txtTotalCortesXGenerarGPCDRASTICO_Cob").val(datar.cantCortesPorGenerar);
                $("#btn_imprimirGPCDRASTICO_Cob").button('option','disabled',false);
            }, function(msg){
                $("#mensajeGPCDRASTICO_Cob").html(msg);
            }, function(msg){
                $("#mensajeGPCDRASTICO_Cob").html(msg);
            });
        },function(){}, function(){
            $("#btn_generarProgCortesGPCDRASTICO_Cob").button('option','disabled',true);
        });
}

function habilitarCajasRangoGPCDRASTICO_Cob(flag){
    radco("#txtRIDeudaGPCDRASTICO_Cob", !flag);
    adco("#txtRIDeudaGPCDRASTICO_Cob", flag);    
    radco("#txtRMDeudaGPCDRASTICO_Cob", !flag);
    adco("#txtRMDeudaGPCDRASTICO_Cob", flag);
    if(flag)$("#txtRIDeudaGPCDRASTICO_Cob").focus();
}
function cargarServiceGPCDRASTICO_Cob(listaTipoServiceCAS){
    cargaDataAutoComp(listaTipoServiceCAS, "#txtIdTipoServiceGPCDRASTICO_Cob", "#txtDescTipoServiceGPCDRASTICO_Cob", "#txtCanCortesGPCDRASTICO_Cob");
}