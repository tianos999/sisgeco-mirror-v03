var dataAutoSeleccionaProvinciaDistritoGRS_COB;
function inicializar_generarReaperturasSuministro_COB(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,listaTipoServiceCAS){
        crearComponentesGRS_COB(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,listaTipoServiceCAS);
        asignarEventosGRS_COB();
        iniciarGRS_COB();
 }
 function crearComponentesGRS_COB(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,listaTipoServiceCAS){
    $("#btnGenerarPrevioGRS_COB").button();
    $("#btnReiniciarPrevioGRS_COB").button();
    $("#btnGenerarGRS_COB").button();
    $("#btnSuminSinSecGRS_COB").button();
    $("#btnCerrarGRS_COB").button();
    estilizaBoton("#btnGenerarPrevioGRS_COB",BTN.GENERAR);
    estilizaBoton("#btnGenerarGRS_COB",BTN.GENERAR);
    estilizaBoton("#btnReiniciarPrevioGRS_COB",BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnCerrarGRS_COB",BTN.CANCELAR);
    var fechaMinima = $.datepicker.parseDate('dd/mm/yy', fechaActualReaperturasSuministros_COB);
    fechaMinima.setDate(fechaMinima.getDate() - parseInt('4'));
    $("#txtFechaGRS_COB").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActualReaperturasSuministros_COB,
        minDate:fechaMinima
    });
    $("#txtFechaGRS_COB").mask("99/99/9999");
    crearDialogMensajeConfirmacion("#dialog-generarReaperturasSuministros_COB", null,
        function(){
            generarReaperturasSuministrosGRS_COB();
            $("#dialog-generarReaperturasSuministros_COB").dialog("close");
        },
        null,
        "&#191;Seguro que desea Generar Reaperturas a Suministros?");
     
    dataAutoSeleccionaProvinciaDistritoGRS_COB = {
        listaProvincias : listaProvinciasGenCarg,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaGRS_COB",
        descCompProvincia : "#txtDescProvinciaGRS_COB",
        idCompDistrito : "#txtIdDistritoGRS_COB",
        descCompDistrito : "#txtDescDistritoGRS_COB",
        idCompSiguiente: "#txtFechaGRS_COB",
        funcionDistrito : funcionAutoComDistritosGRS_COB
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoGRS_COB);
    cargaDataAutoComp(listaTipoServiceCAS,"#txtIdTipoServiceGRS_COB","#txtDescTipoServiceGRS_COB","#btnGenerarGRS_COB",null,null,"9011");
}
function funcionAutoComDistritosGRS_COB(idProvincia){
    return function(idDistrito){
    };
}
function asignarEventosGRS_COB(){
    saltoSiguiente("#txtIdProvinciaGRS_COB","#txtIdDistritoGRS_COB");
    saltoSiguiente("#txtIdDistritoGRS_COB","#txtFechaGRS_COB");
    saltoSiguiente("#txtFechaGRS_COB","#btnGenerarPrevioGRS_COB");
    $("#btnReiniciarPrevioGRS_COB").click(function(){
        cargaDinamicoComercial($("#id_flujo_GeneraReaperturasSuministros_COB").val(), "accionReiniciarReaperturasSuministrosCortadosAlDia", $("#div_generarReaperturasSuministro_COB"), {});
    });
    $("#btnGenerarPrevioGRS_COB").click(function(){
        vdPrevioGRS_COB();
    }); 
    
    $("#btnGenerarGRS_COB").click(function(){
        var prueba = [
        {
            id:"#txtIdProvinciaGRS_COB",
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoGRS_COB",
            descripcion:"DISTRITO"
        },
        {
            id:"#txtFechaGRS_COB",
            descripcion:"FECHA"
        },
        {
            id:"#txtIdTipoServiceGRS_COB",
            descripcion:"TIPO_SERVICE"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensa1GRS_COB").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdProvinciaGRS_COB").focus();
        }else{
            var c = 0;
            var dataObtenida = $("#list_tabla_PrevioReaperturasSuministrosGRS_COB").getGridParam('data');
            for(var i in dataObtenida) if (dataObtenida[i].sel == "SI") c++;
            console.log("C: " + c);
            if(c == 0) $("#mensa1GRS_COB").html("<span class='lbFracaso'> NO HA SELECCIONADO NINGUN SUMINISTRO </span>");
            else $("#dialog-generarReaperturasSuministros_COB").dialog("open");
        }
    });
    
}
function iniciarGRS_COB(){
    adcoui("#btnGenerarGRS_COB", false);
    $("#btnGenerarGRS_COB").hide();
    $(".tDTipoServiceGRS_COB").hide();
}
function vdPrevioGRS_COB(){
    var prueba = [
    {
        id:"#txtIdProvinciaGRS_COB",
        descripcion:"PROVINCIA"
    },

    {
        id:"#txtIdDistritoGRS_COB",
        descripcion:"DISTRITO"
    },

    {
        id:"#txtFechaGRS_COB",
        descripcion:"FECHA"
    }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if($.trim(mensaje).length!=0){
        $("#mensa1GRS_COB").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        $("#txtIdProvinciaGRS_COB").focus();
    }else{
        generarPrevioGRS_COB();
    }
}
function generarPrevioGRS_COB(){
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaGRS_COB").val();
    data.idDistrito = $("#txtIdDistritoGRS_COB").val();
    data.fechaPago = $("#txtFechaGRS_COB").val();
    ajaxGeneral("obtenerPrevioReaperturasSuministroGRS_COB.htm", data, function(){
        $("#btnGenerarGRS_COB").hide();
        $(".tDTipoServiceGRS_COB").hide();
        $("#btnGenerarPrevioGRS_COB").button("option","disabled",true);
        $("#btnGenerarGRS_COB").button("option","disabled",true);
        $("#btnReiniciarPrevioGRS_COB").button("option","disabled",true);
        $("#btnCerrarGRS_COB").button("option","disabled",true);
        $(".paramBusquedaGRS_COB").attr("disabled",true);
        $("#mensa1GRS_COB").html("<span class='lbinfo'>OBTENIENDO SUMINISTROS...</span>");
        $("#div_Tabla_PrevioReaperturasSuministros_GRS_COB").html(ajaxloadingTabla);
        asignarValorAC("#txtIdTipoServiceGRS_COB", "#txtDescTipoServiceGRS_COB", "");
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            $("#btnGenerarGRS_COB").show();
            $(".tDTipoServiceGRS_COB").show();
            $("#btnGenerarGRS_COB").button("option","disabled",false);
            $("#mensa1GRS_COB").html(msg);
            llenaTablaPrevioReaperturasSuministrosGRS_COB(datat);
            $("#txtIdTipoServiceGRS_COB").focus();
        }, function(msg){
            $("#mensa1GRS_COB").html(msg);
            $("#div_Tabla_PrevioReaperturasSuministros_GRS_COB").html("");   
        }, function(msg){
            $("#mensa1GRS_COB").html(msg);
            $("#div_Tabla_PrevioReaperturasSuministros_GRS_COB").html("");
        });
    }, function(){
        }, function(){
            $("#btnGenerarPrevioGRS_COB").button("option","disabled",false);
            $("#btnReiniciarPrevioGRS_COB").button("option","disabled",false);
            $("#btnCerrarGRS_COB").button("option","disabled",false);
            $("#btnReiniciarPrevioGRS_COB").focus();
        });
}
function llenaTablaPrevioReaperturasSuministrosGRS_COB(datar){
    for (var i in datar) {
        datar[i].sel = "NO";
    }
    var lastSel;
    $("#div_Tabla_PrevioReaperturasSuministros_GRS_COB").html("<table id='list_tabla_PrevioReaperturasSuministrosGRS_COB'></table><div id='plist_tabla_PrevioReaperturasSuministrosGRS_COB'></div>");
    jQuery("#list_tabla_PrevioReaperturasSuministrosGRS_COB").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray",
        width:'720',
        rowNum: 20,
        rowList: [20,40,50],
        colNames:['N\u00B0 Inscripci&oacute;n','Cod. Catastral','Cliente','Direcci&oacute;n','Medidor','Monto Pagado','Num. Ticket','Situac. Conexi&oacute;n', 'En OTASS', 'Seleccionar'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        colModel:[
        {
            name:'numInscripcion',
            index:'numInscripcion',
            width:50,
            align:'center',sorttype:"int",            
            key:true
        },
        {
            name:'codCatastral',
            index:'codCatastral',
            width:80,
            align:'center'            
        },
        {
            name:'nombreCliente',
            index:'nombreCliente',
            width:200,
            align:'left'
        },
        {
            name:'direccion',
            index:'direccion',
            width:210,
            align:'lect'
        },
        {
            name:'idMedidor',
            index:'idMedidor',
            width:70,
            align:'center'
        },
        {
            name:'montoCancelado',
            index:'montoCancelado',
            width:50,
            align:'center',
            formatter: 'number',
            formatoptions: {
                decimalPlaces: 2,
                decimalSeparator: "."
            }
        },
        {
            name:'numTicket',
            index:'numTicket',
            width:50,
            align:'center'
        },
        {
            name:'situacionActualConexAgua',
            index:'situacionActualConexAgua',
            width:50,
            align:'center'
        },
         {
            name:'suministroEnOtass',
            index:'suministroEnOtass',
            width:20,
            align:'center'
        },
        { name: 'sel', index: 'sel', width: 30, align: 'center', editable: true, sortable: false, edittype: "checkbox",            
            editoptions: {
                value: "SI:NO",
                dataEvents: [dataEventsChkJqgrid("#list_tabla_PrevioReaperturasSuministrosGRS_COB", {
                        'sel': '0',
                        'numInscripcion': '',
                        'codCatastral': '',
                        'nombreCliente': '',
                        'direccion': '',
                        'idMedidor': '',
                        'montoCancelado': '',
                        'numTicket': '',
                        'situacionActualConexAgua': '',
                        'suministroEnOtass': ''                        
                    }, function () { }
                )]
            }
        }        
        ],
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                jQuery("#list_tabla_PrevioReaperturasSuministrosGRS_COB").saveRow(lastSel, true, 'clientArray');
                jQuery("#list_tabla_PrevioReaperturasSuministrosGRS_COB").editRow(id, true);
            }
            lastSel = id
        },
        pager: "#plist_tabla_PrevioReaperturasSuministrosGRS_COB",
        viewrecords: true,
        caption: "Tabla Previo Reaperturas Suministros",
        shrinkToFit: false,
        scrollrows: true
    }).navGrid('#plist_tabla_PrevioReaperturasSuministrosGRS_COB', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#list_tabla_PrevioReaperturasSuministrosGRS_COB");
    $.addFuncBuscar("#list_tabla_PrevioReaperturasSuministrosGRS_COB");

}
function generarReaperturasSuministrosGRS_COB(){
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaGRS_COB").val();
    data.idDistrito = $("#txtIdDistritoGRS_COB").val();
    data.fechaPago = $("#txtFechaGRS_COB").val();
    data.idTipoService = $("#txtIdTipoServiceGRS_COB").val();
    var suministrosParaReaperturas_COB=[];
    var dataObtenida = $("#list_tabla_PrevioReaperturasSuministrosGRS_COB").getGridParam('data');
    for(var i in dataObtenida){
        if (dataObtenida[i].sel == "SI") {
            console.log("dataObtenida[i].numInscripcion : " + dataObtenida[i].numInscripcion);
            suministrosParaReaperturas_COB.push({
                    numIncripcion:dataObtenida[i].numInscripcion, 
                    idMedidor: dataObtenida[i].idMedidor
                });
        }
    }
    data.suministrosParaReaperturas_COB = JSON.stringify(suministrosParaReaperturas_COB);
    ajaxGeneral("generarReaperturasSuministrosGRS_COB.htm", data, function(){
        $("#btnGenerarGRS_COB").button("option","disabled",true);
        $("#btnReiniciarPrevioGRS_COB").button("option","disabled",true);
        $("#btnCerrarGRS_COB").button("option","disabled",true);
        $("#mensa1GRS_COB").html("<span class='lbinfo'>GENERANDO REAPERTURAS...</span>");
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensa1GRS_COB").html(msg);
        }, function(msg){
            $("#mensa1GRS_COB").html(msg);
            $("#btnGenerarGRS_COB").button("option","disabled",false);
        }, function(msg){
            $("#mensa1GRS_COB").html(msg);
            $("#btnGenerarGRS_COB").button("option","disabled",false);
        });
    }, function(){
        }, function(){
            $("#btnReiniciarPrevioGRS_COB").button("option","disabled",false);
            $("#btnCerrarGRS_COB").button("option","disabled",false);
            $("#btnReiniciarPrevioGRS_COB").focus();
        });
}