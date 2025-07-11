function inicializar_cat_sumistrosSinSecuenciaReparto(listaProvincias,usuarioProvincia,usuarioDistrito, objPeriodo){
    crearComponentesSSR_CAT(objPeriodo);
    asignarEventosSSR_CAT(listaProvincias,usuarioProvincia,usuarioDistrito);    
}

function crearComponentesSSR_CAT(objPeriodo){
    $("#btnSuminSinSecRepartoSSR_CAT").button();
    estilizaBoton("#btnSuminSinSecRepartoSSR_CAT", BTN.BUSCAR);
    $("#btnSuminSinSecRepartoSSR_CAT").click(function(){
        obtenerSuminSinSecRepartoSSR_CAT();        
    });
}
function obtenerSuminSinSecRepartoSSR_CAT(){
    var prueba = [            
    {
        id:"#txtIdProvinciaSSR_CAT",
        descripcion:"PROVINCIA"
    },

    {
        id:"#txtIdDistritoSSR_CAT",
        descripcion:"DISTRITO"
    },

    {
        id:"#txtIdCicloSSR_CAT",
        descripcion:"CICLO"
    }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if($.trim(mensaje).length!=0){
        $("#mensajeReporteSSR_CAT").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        $("#txtIdDistritoSSR_CAT").focus();
    }else{
        traerSuministrosSinSecuenciaRepartoSSR_CAT();
    }
}
function asignarEventosSSR_CAT(listaProvincias,usuarioProvincia,usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaSSR_CAT",
        descCompProvincia : "#txtDescProvinciaSSR_CAT",
        idCompDistrito : "#txtIdDistritoSSR_CAT",
        descCompDistrito : "#txtDescDistritoSSR_CAT",
        idCompSiguiente : "#txtIdCicloSSR_CAT",
        funcionDistrito : funcionAutoCompDistritoSSR_CAT

    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}


function funcionAutoCompDistritoSSR_CAT(idProvincia){
    return  function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloSSR_CAT", "#txtDescCicloSSR_CAT", "#btnSuminSinSecRepartoSSR_CAT",null,false);
    };
}

function traerSuministrosSinSecuenciaRepartoSSR_CAT(){
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaSSR_CAT").val();
    data.idDistrito = $("#txtIdDistritoSSR_CAT").val();
    data.idCiclo = $("#txtIdCicloSSR_CAT").val();        
    ajaxGeneral("buscarSuministros_SinSecuenciaReparto.htm", data, function(){
        $("#btnSuminSinSecRepartoSSR_CAT").button("option","disabled",true);
        llenaTablaSuministrosSinSecuenciaRepartoSSR_CAT("");
        $("#mensajeReporteSSR_CAT").html("<span class='lbinfo'>OBTENIENDO SUMINISTROS SIN SECUENCIA DE REPARTO...</span>");
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            llenaTablaSuministrosSinSecuenciaRepartoSSR_CAT(datat);
            $("#mensajeReporteSSR_CAT").html(msg);
            $("#btnSuminSinSecRepartoSSR_CAT").button("option","disabled",false);
        }, function(msg){
            $("#mensajeReporteSSR_CAT").html(msg);
        }, function(msg){
            $("#mensajeReporteSSR_CAT").html(msg);
        });            
    }, function(){
    }, function(){
        $("#btnSuminSinSecRepartoSSR_CAT").button("option","disabled",false);
    });
}
function llenaTablaSuministrosSinSecuenciaRepartoSSR_CAT(datar){ 
    var lastSel1;
    $("#id_Tabla_SuministrosSinSecuenciaRepartoSSR_CAT").html("<br><br><table  width='80%' align='center' id='list_Tabla_SuministrosSinSecRepartoSSR_CAT'></table><div id='plist_Tabla_SuministrosSinSecRepartoSSR_CAT'></div>");
    jQuery("#list_Tabla_SuministrosSinSecRepartoSSR_CAT").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray1",
        width:'650',                
        rowNum: 10,
        rowList: [10,15],
        colNames:['Suministro','Cod. Catastral','Direccion'],
        cellsubmit:'clientArray1',
        editurl:'clientArray1', 

        colModel:[
        {
            name:'num_inscripcion',
            index:'num_inscripcion',
            width:15,
            sorttype:"int",
            align:'center',
            search:false

        },
        {
            name:'cod_catastral',
            index:'cod_catastral',
            width:20,
            align:'center',
            key:true,
            search:true
        },
        {
            name:'direccion',
            index:'direccion',
            width:60,
            align:'center',
            search:true
        }
        ],

        pager: "#plist_Tabla_SuministrosSinSecRepartoSSR_CAT",
        viewrecords: true,
        sortname: 'num_inscripcion',
        caption: "Tabla Suministros Asociados a una Ruta"
    });
    $("#list_Tabla_SuministrosSinSecRepartoSSR_CAT").jqGrid('filterToolbar', {
        stringResult: true, 
        searchOnEnter: true, 
        defaultSearch:'cn'
    });
    $("#list_Tabla_SuministrosSinSecRepartoSSR_CAT")[0].triggerToolbar();
    $.addBtnImprimir("#list_Tabla_SuministrosSinSecRepartoSSR_CAT");
}