function inicializar_cat_buscarSuministroPorPredio(){
    $('#divInfoConDesague').hide();
    $('#divInfoConAgua').hide();
    
    saltoSiguiente('#txtIdDistritoBSP_Cat', '#txtNumZonaBSP_Cat');
    saltoSiguiente('#txtNumZonaBSP_Cat', '#txtNumViaBSP_Cat');
    saltoSiguiente('#txtNumViaBSP_Cat', '#txtMznBSP_Cat');
    saltoSiguiente('#txtMznBSP_Cat', '#txtLoteBSP_Cat');
    saltoSiguiente('#txtLoteBSP_Cat', '#txtNumeroBSP_Cat');
    saltoSiguiente('#txtNumeroBSP_Cat', '#btnBuscarPredioBSP_Cat');
    
    $("#btnBuscarPredioBSP_Cat").button();
    estilizaBoton("#btnBuscarPredioBSP_Cat", BTN.BUSCAR);
    
    $("#btnBuscarPredioBSP_Cat").click(function(){
        $("#btnBuscarPredioBSP_Cat").button("option","disabled",true);
        limpiaResultadosSuministros();
//        var data = new Object();
//        var tzona = $("#txtTipoZonaBSP_Cat").val();
//        var zona = $("#txtDescZonaBSP_Cat").val();
//        var tvia = $("#txtTipoViaBSP_Cat").val();
//        var via = $("#txtDescViaBSP_Cat").val();
//        var mzn = $("#txtMznBSP_Cat").val().toUpperCase();
//        var lote = $("#txtLoteBSP_Cat").val();
//        var numero = $("#txtNumeroBSP_Cat").val();
        
        var comDireccion = [
        {
            id:"#txtIdProvinciaBSP_Cat", 
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoBSP_Cat", 
            descripcion:"DISTRITO"
        },
        {
            id:"#txtNumZonaBSP_Cat", 
            descripcion:"ZONA"
        },
        {
            id:"#txtNumViaBSP_Cat", 
            descripcion:"V&Iacute;A"
        }
        ];
        var mensaje = evaluarCamposVacios(comDireccion);
//        if(zona.length == 0 && via.length == 0){            
//            mensaje += mensaje.length!=0?", ":"";
//            mensaje += "ZONA O V&Iacute;A";
//        }
        if($.trim(mensaje).length!=0){  
            $("#mensajeBSP_Cat").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
            $("#btnBuscarPredioBSP_Cat").button("option","disabled",false);
//            $("#txtIdProvinciaBSP_Cat").focus();
        }
        else{
            //            if(mzn.length == 0 && numero.length == 0){
            //                $("#mensajeBSP_Cat").html("<span class='lbFracaso'>DEBE COMPLETAR AL MENOS CAMPOS MANZANA O NUMERO </span>");
            //                $("#btnBuscarPredioBSP_Cat").button("option","disabled",false);
            //            }
            //            else
            //            {
            evaluarPredioPorDireccionBSP_Cat();

        //            }
        }
    });
    
}
function crearTablaBSPCat(){
    $("#tablaPredioBSP_Cat").html("<table id='listPredioBSP_Cat' class='w100'></table><div id='plistPredioBSP_Cat' class='w100'></div>");

    jQuery("#listPredioBSP_Cat").jqGrid({            
        datatype: "local",

        url: 'clientArray',
        cellsubmit:'clientArray',
        caption:'PREDIOS ENCONTRADOS',
        height: "auto",
        width:675,            
        rowNum: 5,
        rowList: [5,10],
        colNames:['N&deg; PREDIO','COD. CATASTRAL','DIRECCI&Oacute;N'],
        colModel:[
        {
            name:'numPredio',
            index:'numPredio',
            width:1,
            align:'center',
            sorttype:"int",
            key:true                        
        },
        {
            name:'codCatastral',
            index:'codCatastral',
            width:2,
            align:'center'                 
        },
        {
            name:'referencia',
            index:'referencia',
            width:6,
            align:'left'
        }
        ],
        pager: "#plistPredioBSP_Cat",
        viewrecords: true,
        sortname: 'sublote'            
    });     
    $.addBtnImprimir("#listPredioBSP_Cat");
    $("#gbox_listPredioBSP_Cat").addClass("center");    

}
function limpiaResultadosSuministros(){  
    $('#txtCodigoCatastral_Cat').val('');
    $('#txtEstadoPredio_Cat').val('');
    $('#txtTipoSuministro_Cat').val('');
    $('#txtNumSuministro_Cat').val('');
    $('#txtTitularSuministro_Cat').val('');
    $('#txtPoseeSuministro_Cat').val('');
    $('#txtTipoServicio_Cat').val('');
    $('#txtPoseeDeuda_Cat').val('');
    $('#txtMontoDeuda_Cat').val('');                    
    $('#txtCategoria_Cat').val('');        
    $('#divInfoConDesague').hide();
    $('#divInfoConAgua').hide();
}
function after_ready_cat_buscarSuministroPorPredio(listaProvincias,usuarioProvincia,usuarioDistrito,usuarioZonal){       
 
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,       
        idCompProvincia : "#txtIdProvinciaBSP_Cat",
        descCompProvincia : "#txtDescProvinciaBSP_Cat",
        idCompDistrito : "#txtIdDistritoBSP_Cat",
        descCompDistrito : "#txtDescDistritoBSP_Cat",   
        idCompSiguiente : "#txtNumZonaBSP_Cat",
        funcionDistrito : funcionAutoCompDistritoBSP_Cat
    }  
   
    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
        
    crearTablaBSPCat();
}

function funcionAutoCompDistritoBSP_Cat(id_provincia){
    return function(id_distrito){
        obtenerZonas(id_provincia, id_distrito,"#txtNumZonaBSP_Cat", "#txtTipoZonaBSP_Cat", "#txtDescZonaBSP_Cat", "#txtNumViaBSP_Cat" );
        obtenerVias(id_provincia, id_distrito,"#txtNumViaBSP_Cat", "#txtTipoViaBSP_Cat",  "#txtDescViaBSP_Cat", "#txtMznBSP_Cat");
    };
}
function evaluarPredioPorDireccionBSP_Cat(){
    $("#mensajeBSP_Cat").html(""); 
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaBSP_Cat").val();
    data.idDistrito = $("#txtIdDistritoBSP_Cat").val();
    data.idZona = $("#txtNumZonaBSP_Cat").val();
    data.idVia = $("#txtNumViaBSP_Cat").val(); 
    data.manzana = $("#txtMznBSP_Cat").val();
    data.lote = $("#txtLoteBSP_Cat").val();
    data.numero = $("#txtNumeroBSP_Cat").val();
      
    //    if(numero.length>0){                    
    //        data.manzana  = "";
    //        data.lote = -1;
    //        data.numero = numero;
    //    }else if(lote.length>0){
    //        data.numero = -1;
    //        data.lote = lote;
    //        data.manzana = mzn;
    //    }
    //    else{
    //        data.numero = -1;
    //        data.lote = -1;
    //        data.manzana = mzn;         
    //    }
    var camposDireccion ;
    if($.trim(data.lote).length > 0){
        if($.trim(data.idVia).length<=0) data.idVia=-1;
        data.numero = -1;
        
        camposDireccion = [
        {
            id:"#txtNumZonaBSP_Cat", 
            descripcion:"ZONA"
        },
        {
            id:"#txtMznBSP_Cat", 
            descripcion:"MANZANA"
        }

        
        ];
    }
    else if($.trim(data.manzana).length > 0){
        if($.trim(data.idVia).length<=0) data.idVia=-1;
        data.numero = -1;
        
        camposDireccion = [
        {
            id:"#txtNumZonaBSP_Cat", 
            descripcion:"ZONA"
        }
        ];
    }
    else if($.trim(data.numero).length > 0){
        data.lote = -1;
        data.manzana = -1;
        data.idZona = -1;
        
        camposDireccion = [
        {
            id:"#txtNumViaBSP_Cat", 
            descripcion:"VIA"
        }
        ];         
    }else{
        data.lote = -1;
        data.manzana = -1;
        data.numero = -1;
        if($.trim(data.idZona).length <= 0)  data.idZona = -1;
        if ( $.trim(data.idVia).length <= 0 )  data.idVia = -1;
    }
    var mensaje = evaluarCamposVacios(camposDireccion);
    if($.trim(mensaje).length!=0){  
        $("#mensajeBSP_Cat").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
        $("#btnBuscarPredioBSP_Cat").button("option","disabled",false);
    }else{
        buscarPredioPorDireccionBSP_Cat(data);
    }       
    
}
function buscarPredioPorDireccionBSP_Cat(data){
    ajaxGeneral("buscarPredioPorDireccion.htm", data, function(){
        $("#listPredioBSP_Cat").clearGridData();
        setMensaje("#mensajeBSP_Cat","BUSCANDO...",1);                    
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){ 
            var datat = JSON.parse(data);
            if(datat.length == 0){
                $("#mensajeBSP_Cat").html("<span class='lbinfo>NO SE ENCONTRO COINCIDENCIAS</span>");    
            }
            else{
                $("#listPredioBSP_Cat").clearGridData();                            
                for(var i in datat){
                    datat[i].numPredio=
                    "<input type='button' class='btnTr' onclick='cargaPredio("+datat[i].numPredio+")' value='"+datat[i].numPredio+"'>";
                }
                $("#listPredioBSP_Cat").jqGrid('setGridParam',{
                    data:datat
                });
                $("#mensajeBSP_Cat").html("<span class='lbinfo2'>SE ENCONTR&Oacute; "+datat.length+" COINCIDENCIA(S)</span>");    
            }
            $("#listPredioBSP_Cat").trigger('reloadGrid');
        }, function(msg){
            $("#mensajeBSP_Cat").html(msg);
        }, function(msg){
            $("#mensajeBSP_Cat").html(msg);
        });            
    }, function(){

        }, function(){
            //desbloqueaContenedor("#tablaPredioBSP_Cat");
            $("#btnBuscarPredioBSP_Cat").button("option","disabled",false);
            $("#txtIdProvinciaBSP_Cat").focus()
        });
}