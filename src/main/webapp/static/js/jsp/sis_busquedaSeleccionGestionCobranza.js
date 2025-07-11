/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var componentes = [];
function inicializar_sis_busquedaSeleccionGestionCobranza(fechaActual){                
    $("#div_2_BSGC_Sis").hide();
    $("#div_3_BSGC_Sis").hide();
    $("#btnBuscarBSGC_Sis").button();    
    estilizaBoton("#btnBuscarBSGC_Sisxx", BTN.BUSCAR); 
    registrarFechasDependientes("txtFechaInicioBSGC_Sis", "txtFechaFinBSGC_Sis", null, null, fechaActual, true);
    
    cargarTablaGestionCobranzaDetalleBSGC_Sis();
    saltoSiguiente("#txtFechaInicioBSGC_Sis", "#txtFechaFinBSGC_Sis");
    saltoSiguiente("#txtFechaFinBSGC_Sis", "#btnBuscarBSGC_Sis");
    saltoSiguiente("#txtNombreArchivoBSGC_Sis", "#btnBuscarBSGC_Sis");
    
    $("#btnBuscarBSGC_Sis").click(function(){        
        buscarGestionCobranzaBSGC_Sis();
    });
        
    $("#rbtProvinciaDistritoBSGC_Sis").click(function(){
        if($("#rbtProvinciaDistritoBSGC_Sis").is(":checked")){
            $("#mensajeBSGC_Sis").html("<span class='lbinfo'>SELECCIONE PROVINCIA Y DISTRITO</span>");
            $("#div_2_BSGC_Sis").hide();
            $("#div_3_BSGC_Sis").hide();
            $("#div_1_BSGC_Sis").fadeIn();            
            $("#txtIdProvinciaBSGC_Sis").focus(); 
        }
    });
    
    $("#rbtFechasBSGC_Sis").click(function(){
        if($("#rbtFechasBSGC_Sis").is(":checked")){
            $("#mensajeBSGC_Sis").html("<span class='lbinfo'>SELECCIONE FECHA DE INICIO Y FECHA DE FIN</span>");
            $("#div_1_BSGC_Sis").hide();
            $("#div_3_BSGC_Sis").hide();
            $("#div_2_BSGC_Sis").fadeIn();            
            $("#txtFechaInicioBSGC_Sis").focus(); 
        }
    });
    
    $("#rbtArchivoBSGC_Sis").click(function(){
        if($("#rbtArchivoBSGC_Sis").is(":checked")){
            $("#mensajeBSGC_Sis").html("<span class='lbinfo'>INGRESE EL NOMBRE DEL ARCHIVO</span>");
            $("#div_1_BSGC_Sis").hide();            
            $("#div_2_BSGC_Sis").hide();
            $("#div_3_BSGC_Sis").fadeIn();
            $("#txtNombreArchivoBSGC_Sis").focus(); 
        }
    });
//    cargaDataAutoComp(listaTipoDocumentoCliente, "#txt_TipoDocumentoBSGC_Sis", "#txt_TipoDocumentoDescBSGC_Sis", "#txt_NumDocumentoBSGC_Sis", function(){
//        setMaxLengthToTextNumDoc("#txt_TipoDocumentoBSGC_Sis","#txt_NumDocumentoBSGC_Sis");
//    }, 1, '3007');

    autoSeleccionaProvinciaDistritoBSGC_Sis(listaProvincias, usuarioProvincia, usuarioDistrito, "#btnBuscarBSGC_Sis");

}

function autoSeleccionaProvinciaDistritoBSGC_Sis(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaBSGC_Sis",
        descCompProvincia: "#txtDesProvinciaBSGC_Sis",
        idCompDistrito: "#txtIdDistritoBSGC_Sis",
        descCompDistrito: "#txtDesDistritoBSGC_Sis",
        idCompSiguiente: idCompSiguiente
//        funcionDistrito: funcionAutoCompListaOficinas_RecReportes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}


function cargarTablaGestionCobranzaDetalleBSGC_Sis(datar){    
    jQuery("#listBSGC_Sis").jqGrid({        
        colNames:['Id', 'Fecha', 'Provincia', 'Distrito', 'Categoria', 'Sector', 'Usuario', 'Tot. Sum.', 'Tot. Deu.', 'Archivo', 'Nombre Arc.'],
        colModel:[
        {
            name:'idGestionCobranza',
            index:'idGestionCobranza',
            width:30,
            sorttype:"int",
            align:'center'
        },        
        {
            name:'fechaRegistro', 
            index:'fechaRegistro', 
            width:60, 
            align:'center'
        },        
        {
            name:'desProvinciaDetalle', 
            index:'desProvinciaDetalle', 
            width:70, 
            align:'center'
        },        
        {
            name:'desDistritoDetalle', 
            index:'desDistritoDetalle', 
            width:70, 
            align:'center'
        },                
        {
            name:'desCategoriaDetalle', 
            index:'desCategoriaDetalle', 
            width:60, 
            align:'center'
        },        
        {
            name:'idSectorDetalle', 
            index:'idSectorDetalle', 
            width:40, 
            align:'center'
        },        
        {
            name:'usuario', 
            index:'usuario', 
            width:120, 
            align:'center'
        },        
        {
            name:'totalSuministro', 
            index:'totalSuministro', 
            width:60, 
            align:'center'
        },        
        {
            name:'totalDeuda', 
            index:'totalDeuda', 
            width:60, 
            align:'center'
        },        
        {
            name:'flagArchivo', 
            index:'flagArchivo', 
            width:40, 
            align:'center'
        },
        {
            name:'nombreArchivo', 
            index:'nombreArchivo', 
            width:70, 
            align:'center'
        }
        ],
        data:datar,
        datatype: "local",
        width:750,
        height: '140px',
        rowNum: 10,
        rowList: [10],
        pager: "#plistBSGC_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false, 
        sortname: 'id_gestion',
        caption: "Gesti\xf3n de cobranza",
        shrinkToFit:false,
        ondblClickRow:function(rowid, iRow, iCol, e){           
            $($("#txtHIdInputSelBSGC_Sis").val()).val($("#listBSGC_Sis").getCell(iRow,0));//0 por ser primera columna
            if($("#txtHIdBtnBSGC_Sis").val().length!==0){
                $($("#txtHIdBtnBSGC_Sis").val()).click();
            }            
            if($("#txtHIdSigBSGC_Sis").val().length!==0){
                $($("#txtHIdSigBSGC_Sis").val()).focus();
            }            
            $("#dialogo-seleccionGestionCobranza").dialog("close");
//            limpiarDatosBSGC_Sis();
        }        
    });
    //$.addBtnImprimir("#listBSGC_Sis");
}

function limpiarDatosBSGC_Sis(){
    $("#txtHIdInputSelBSGC_Sis").val("");
    $("#txtHIdBtnBSGC_Sis").val("");
    $("#txtHIdSigBSGC_Sis").val("");
    $("#txtHIdUltimoCheckBSGC_Sis").val($("input[name=miRadiotipoBSGC_Sis]:checked").attr("id"));
//    $("#listBSGC_Sis").clearGridData();
}

function buscarGestionCobranzaBSGC_Sis(){        
    var evaluacion = evaluaBusquedaBSGC_Sis();
    var tipoBusqueda = $("input[name='miRadiotipoBSGC_Sis']:checked").val();
    
    var dataToSend = {
        tipoBusqueda:tipoBusqueda,
        idProvincia:$("#txtIdProvinciaBSGC_Sis").val(),
        idDistrito:$("#txtIdDistritoBSGC_Sis").val(),
        fechaInicio:$("#txtFechaInicioBSGC_Sis").val(),
        fechaFin:$("#txtFechaFinBSGC_Sis").val(),
        nombreArchivo:$("#txtNombreArchivoBSGC_Sis").val()
    };
    
    if(evaluacion===true){
        ajaxGeneral("gestionCobranzaBuscar.htm",dataToSend, function(){
            adcoui("#btnBuscarBSGC_Sis", false);
            setMensaje("#mensajeBSGC_Sis", "BUSCANDO DATOS...", 1);
            $("#listBSGC_Sis").clearGridData();
        },function(datar){            
            ejecutarSuccessDefault(datar,function(msg,datat){                 
                var listaT = JSON.parse(datat);              
                $("#listBSGC_Sis").jqGrid('setGridParam',{
                    data: formatearListaUsuarioGeneracion(listaT)
                });
                $("#listBSGC_Sis").trigger('reloadGrid');                       
                setMensaje("#mensajeBSGC_Sis", msg, 1);
            },function(msg){
                setMensaje("#mensajeBSGC_Sis", msg, 3);                
            },function(msg){
                setMensaje("#mensajeBSGC_Sis", msg, 4);
            });
        }, function(){}, function(){
            adcoui("#btnBuscarBSGC_Sis", true);
            $(componentes[0].id).focus();
        }, false); 
    }
}

function evaluaBusquedaBSGC_Sis(){    
    var tipoBusqueda = $('input[name=miRadiotipoBSGC_Sis]:checked').val();
    componentes = [];
    if(tipoBusqueda  == 1){
        componentes.push({
            id:"#txtIdProvinciaBSGC_Sis", 
            descripcion:"ID_PROVINCIA"
        },{
            id:"#txtIdDistritoBSGC_Sis", 
            descripcion:"ID_DISTRITO"
        });

    }else if(tipoBusqueda  == 2){
        componentes.push({
            id:"#txtFechaInicioBSGC_Sis", 
            descripcion:"FECHA_INICIO"
        },{
            id:"#txtFechaFinBSGC_Sis", 
            descripcion:"FECHA_FIN"
        });
    }
    var mensaje = evaluarCamposVacios(componentes,null,null,true);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeBSGC_Sis", "CAMPOS FALTANTES: "+mensaje,3,true);
        return false;
    }
    else{
//        if(tipoBusqueda  == 2 && $.trim($("#txtNombreBSGC_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ){
//            setMensaje("#mensajeBSGC_Sis", "EL CAMPO DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
//            $('#txtNombreBSGC_Sis').focus();
//            return false;
//        }
        return true;
    }
}

function formatearListaUsuarioGeneracion(listaT){
    for(var i in listaT){
        listaT[i].usuario = listaT[i].idUsuarioGeneracion + " - " + listaT[i].nombreUsuarioGeneracion;
        listaT[i].flagArchivo = listaT[i].flagArchivo == true ? "SI" : "NO" ;
    }
    return listaT;
}