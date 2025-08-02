var dataAutoSeleccionaProvinciaDistritoGPL_Med;
function inicializar_med_GenerarPadronLecturas(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,isAbiertoPeriodoActual){    
    crearComponentesGPL_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito,objPeriodo,isAbiertoPeriodoActual);
    asignarEventosGPL_Med();
    iniciarGPL_Med();
}

function vdPrevioGPL_Fac(){
    var prueba = [
    {
        id:"#txtMesGPL_Med",
        descripcion:"MES"
    },

    {
        id:"#txtAnioGPL_Med",
        descripcion:"A&Ntilde;O"
    },
    {
        id:"#txtIdProvinciaGPL_Med",
        descripcion:"PROVINCIA"
    },

    {
        id:"#txtIdDistritoGPL_Med",
        descripcion:"DISTRITO"
    },

    {
        id:"#txtIdCicloGPL_Med",
        descripcion:"CICLO"
    }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if($.trim(mensaje).length!=0){
        $("#mensa1GPL_Med").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
//        $("#txtIdProvinciaGPL_Med").focus();
    }else{
        generarGPL_Med();
    }
}

function vdSuminSinSecGPL_Med(){
    var prueba = [
    {
        id:"#txtIdProvinciaGPL_Med",
        descripcion:"PROVINCIA"
    },

    {
        id:"#txtIdDistritoGPL_Med",
        descripcion:"DISTRITO"
    },

    {
        id:"#txtIdCicloGPL_Med",
        descripcion:"CICLO"
    }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if($.trim(mensaje).length!=0){
        $("#mensa1GPL_Med").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        $("#txtIdProvinciaGPL_Med").focus();
    }else{
        traerSuministrosSinSecuenciaLect();
    }
}

function asignarEventosGPL_Med(){
    saltoSiguiente("#txtIdProvinciaGPL_Med","#txtIdDistritoGPL_Med");
    saltoSiguiente("#txtIdDistritoGPL_Med","#txtIdCicloGPL_Med");
    saltoSiguiente("#txtIdCicloGPL_Med","#btnGenerarPrevioGPL_Med");
    $("#btnReiniciarPrevioGPL_Med").click(function(){
        cargaDinamicoComercial($("#id_flujo_GenerarPadronLecturas").val(), "accionReiniciarPrevio", $("#div_generarPadronLect"), {});
    });
    $("#btnGenerarPrevioGPL_Med").click(function(){
        vdPrevioGPL_Fac();
    });    
    $("#btnSuminSinSecGPL_Med").click(function(){
        vdSuminSinSecGPL_Med();
    });
    $("#btnGenerarGPL_Med").click(function(){
        $("#dialog-generarPadronLect").dialog("open");
    });
}

function iniciarGPL_Med(){
    adcoui("#btnGenerarGPL_Med", false);
    $("#btnSuminSinSecGPL_Med").hide();
    $("#btnGenerarGPL_Med").hide();
    $("#txtMesGPL_Med").focus();
}

function crearComponentesGPL_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,isAbiertoPeriodoActual){
    $("#btnGenerarPrevioGPL_Med").button();
    $("#btnReiniciarPrevioGPL_Med").button();
    $("#btnGenerarGPL_Med").button();
    $("#btnSuminSinSecGPL_Med").button();
    $("#btnCerrarGPL_Med").button();
    estilizaBoton("#btnGenerarPrevioGPL_Med",BTN.GENERAR);
    estilizaBoton("#btnGenerarGPL_Med",BTN.GENERAR);
    estilizaBoton("#btnSuminSinSecGPL_Med",BTN.BUSCAR);
    estilizaBoton("#btnReiniciarPrevioGPL_Med",BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnCerrarGPL_Med",BTN.CANCELAR);
    
    crearDialogInformacion("#dialog-PrevioSuministroGPL", null, 750, 445, "Cerrar","Lista de Suministros pertecientes a una ruta");
    
    crearDialogInformacion("#dialog-SuministroSinSecuenciaGPL", null, 750, 430, "Cerrar","Lista de Suministros que no tienen asignada una secuencia");
    
    crearDialogMensajeConfirmacion("#dialog-generarPadronLect", null,
        function(){
            confirmaGenerarPadronLecturas();
            $("#dialog-generarPadronLect").dialog("close");
        },
        null,
        "&#191;Seguro que desea Generar Padr&oacute;n de Lecturas?");
     
    dataAutoSeleccionaProvinciaDistritoGPL_Med = {
        listaProvincias : listaProvinciasGenCarg,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaGPL_Med",
        descCompProvincia : "#txtDescProvinciaGPL_Med",
        idCompDistrito : "#txtIdDistritoGPL_Med",
        descCompDistrito : "#txtDescDistritoGPL_Med",
        idCompSiguiente : "#txtIdCicloGPL_Med",
        funcionDistrito : funcionAutoComDistritosGPL_Med
    };
    var idSiguientePeriodo = usuarioProvincia==0?"#txtIdProvinciaGPL_Med":usuarioDistrito==0?"#txtIdDistritoGPL_Med":"#txtIdCicloGPL_Med";
    if(isAbiertoPeriodoActual){
        crearPeriodo("#txtMesGPL_Med", "#txtHPeriodoGPL_Med", "#txtAnioGPL_Med", "#txtHPeriodoGPL_Med", objPeriodo, idSiguientePeriodo);
    }else{
        $("#btnGenerarPrevioGPL_Med").button('option','disabled',true);
        setMensaje("#mensaGPL_Med", "NO SE HA ENCONTRADO UN PERIODO ABIERTO",3);
    }
    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoGPL_Med);
}
function funcionAutoComDistritosGPL_Med(idProvincia){
    return function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloGPL_Med", "#txtDescCicloGPL_Med", "#btnGenerarPrevioGPL_Med");
    };
}
function generarGPL_Med(){
    var data = new Object();
    data.mes = $("#txtMesGPL_Med").val();
    data.anio = $("#txtAnioGPL_Med").val();
    data.idProvincia = $("#txtIdProvinciaGPL_Med").val();
    data.idDistrito = $("#txtIdDistritoGPL_Med").val();
    data.idCiclo = $("#txtIdCicloGPL_Med").val();
    ajaxGeneral("obtenerPrevioRutasPadronLecturas.htm", data, function(){
        $("#btnGenerarPrevioGPL_Med").button("option","disabled",true);
        $("#btnGenerarGPL_Med").button("option","disabled",true);
        $("#btnSuminSinSecGPL_Med").button("option","disabled",true);
        $("#btnReiniciarPrevioGPL_Med").button("option","disabled",true);
        $("#btnCerrarGPL_Med").button("option","disabled",true);
        $("#mensa1GPL_Med").html("<span class='lbinfo'>OBTENIENDO SUMINISTROS</span>");
        $("#mensaje_tabla_PrevioRutas_GPL_Med").html("");
        $("#div_Tabla_PrevioRutas_GPL_Med").html(ajaxloadingTabla);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            $("#btnSuminSinSecGPL_Med").show();
            $("#btnGenerarGPL_Med").show();
            for(var i in  datat){
                datat[i].id_ruta_lectura='<input type=button class=btnTr id=btnGPL'+datat[i].id_ruta_lectura+' value='+datat[i].id_ruta_lectura+' onclick=mostrar_Suministros_Ruta('+datat[i].num_corr_ruta_lectura+');  />';
            }
            llenaTablaPrevioRutasPadronLecturas(datat);
//            bloqueoTxtGPL_Med(true);
            var miData = new Object();
            miData.idProvincia = $("#txtIdProvinciaGPL_Med").val();
            miData.idDistrito = $("#txtIdDistritoGPL_Med").val();
            miData.idCiclo = $("#txtIdCicloGPL_Med").val();
            ajaxGeneral("obtenerCantidadSuministros_SinSecuenciaLectura.htm", miData, function(){},
                function(datare){
                    ejecutarSuccessDefault(datare, function(msg1,data1){
                        $("#mensaGPL_Med").html(msg1);
                        $("#btnSuminSinSecGPL_Med").button("option","disabled",false);
                    }, function(msg1){
                        $("#mensaGPL_Med").html(msg1);
                        $("#btnGenerarGPL_Med").button("option","disabled",false);
                    }, function(msg1){
                        $("#mensaGPL_Med").html(msg1);
                    });
                }, function(){
                }, function(){
                });
            $("#mensa1GPL_Med").html("<span class='lbinfo2'>Haga Click en el Id Ruta para Consultar los Suministros</span>");
        }, function(msg){
            $("#mensa1GPL_Med").html(msg);
            $("#div_Tabla_PrevioRutas_GPL_Med").html("");   
//            autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoGPL_Med);
        }, function(msg){
            $("#mensa1GPL_Med").html(msg);
            $("#div_Tabla_PrevioRutas_GPL_Med").html("");
        });
    }, function(){
        }, function(){
            $("#btnGenerarPrevioGPL_Med").button("option","disabled",false);
            $("#btnReiniciarPrevioGPL_Med").button("option","disabled",false);
            $("#btnCerrarGPL_Med").button("option","disabled",false);
            $("#btnReiniciarPrevioGPL_Med").focus();
        });
}

function llenaTablaPrevioRutasPadronLecturas(datar){ 
    var lastSel;
    $("#div_Tabla_PrevioRutas_GPL_Med").html("<table id='list_tabla_PrevioRutasPadronLecturas'></table><div id='plist_tabla_PrevioRutasPadronLecturas'></div>");
    jQuery("#list_tabla_PrevioRutasPadronLecturas").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray",
        width:'550',
        rowNum: 10,
        rowList: [10],
        colNames:['Id Ruta','N\u00B0 Ruta','Sector','Ruta','Cant Suministros'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        sortname:'id_ruta_lectura',
        colModel:[
        {
            name:'id_ruta_lectura',
            index:'id_ruta_lectura',
            width:20,
            align:'center',sorttype:"int",
            search:false,
            key:true
        },
        {
            name:'num_ruta_antes',
            index:'num_ruta_antes',
            width:30,sorttype:"int",
            align:'center',
            search:true
        },
        {
            name:'id_sector',
            index:'id_sector',
            width:30,
            align:'center',sorttype:"int",
            search:true
        },
        {
            name:'descripcion',
            index:'descripcion',
            width:30,
            align:'center'
        },
        {
            name:'cant_suministros',
            index:'cant_suministros',sorttype:"int",
            width:30,
            align:'center'
        }
        ], 
        
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery("#list_tabla_PrevioRutasPadronLecturas").saveRow(lastSel,true,'clientArray');   
                jQuery("#list_tabla_PrevioRutasPadronLecturas").editRow(id,true);
            }  
            lastSel=id
        },

        pager: "#plist_tabla_PrevioRutasPadronLecturas",
        viewrecords: true,
        caption: "Tabla Suministros Asociados a una Ruta"
    }).navGrid('#plist_tabla_PrevioRutasPadronLecturas', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#list_tabla_PrevioRutasPadronLecturas");

}
function mostrar_Suministros_Ruta(numRuta){
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaGPL_Med").val();
    data.idDistrito = $("#txtIdDistritoGPL_Med").val();
    data.idCiclo = $("#txtIdCicloGPL_Med").val();
    data.idRuta = numRuta;
    ajaxGeneral("obtenerPrevioSuministrosPadronLecturas.htm", data, function(){
        $("#mensa1GPL_Med").html("<span class='lbinfo'>OBTENIENDO SUMINISTROS</span>");
        $("#mensaGPL_Med").html("CARGANDO ...");
        $("#mensaje_tabla_PrevioRutas_GPL_Med").html("");
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data); 
            mostrarTablaPrevioSuministrosPadronLecturas(datat);
            $("#lblRutaGPL").html("RUTA :"+numRuta);
            $("#dialog-PrevioSuministroGPL").dialog("open");
            $("#mensaje_tabla_PrevioRutas_GPL_Med").html(msg);
        }, function(msg){
            $("#mensaje_tabla_PrevioRutas_GPL_Med").html(msg);
        }, function(msg){
            $("#mensaje_tabla_PrevioRutas_GPL_Med").html(msg);
        });
    }, function(){

        }, function(){
            $("#mensaGPL_Med").html("");
        });
}

function mostrarTablaPrevioSuministrosPadronLecturas(datar){ 
    var lastSel1;
    $("#id_Tabla_SuministrosGPL").html("<table  width='80%' align='center' id='list_Tabla_SuministrosGPL'></table><div id='plist_Tabla_SuministrosGPL'></div>");
    jQuery("#list_Tabla_SuministrosGPL").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray1",
        width:'650',
        rowNum: 10,
        rowList: [10,15],
        colNames:['Sec Lectura','N\u00B0 Inscrip','Nombre Cliente','Direccion','Id Medidor'],
        cellsubmit:'clientArray1',
        editurl:'clientArray1', 

        colModel:[
        {
            name:'sec_lectura',
            index:'sec_lectura',
            width:6,
            align:'center',
            search:false

        },
        {
            name:'num_inscripcion',
            index:'num_inscripcion',
            width:20,
            align:'center',
            key:true,
            search:true
        },
        {
            name:'nombre_cliente',
            index:'nombre_cliente',
            width:40,
            align:'center',
            search:true
        },
        {
            name:'direccion',
            index:'direccion',
            width:40,
            align:'center'
        },
        {
            name:'id_medidor',
            index:'id_medidor',
            width:22,
            align:'center'
        }
        ], 
        
        onSelectRow: function(id1){
            if(id1 && id1!==lastSel1){
                jQuery("#list_Tabla_SuministrosGPL").saveRow(lastSel1,true,'clientArray1');
                lastSel1=id1
            }
            jQuery("#list_Tabla_SuministrosGPL").editRow(id1,true);

        },

        pager: "#plist_Tabla_SuministrosGPL",
        viewrecords: true,
        caption: "Tabla Suministros Asociados a una Ruta"
    });
    $.addFuncBuscar("#list_Tabla_SuministrosGPL");
    $("#list_Tabla_SuministrosGPL")[0].triggerToolbar();
    $.addBtnImprimir("#list_Tabla_SuministrosGPL");
}
function confirmaGenerarPadronLecturas(){
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaGPL_Med").val();
    data.idDistrito = $("#txtIdDistritoGPL_Med").val();
    data.idCiclo = $("#txtIdCicloGPL_Med").val();
    data.mes = $("#txtMesGPL_Med").val();
    data.anio = $("#txtAnioGPL_Med").val();
    $("#btnGenerarGPL_Med").button("option","disabled",true);
    $("#btnReiniciarPrevioGPL_Med").button("option","disabled",true);
    $("#btnGenerarGPL_Med").button("option","disabled",true);
    $("#btnSuminSinSecGPL_Med").button("option","disabled",true);
    ajaxGeneral("generarPadronLecturas.htm", data, function(){
        $("#btnGenerarPrevioGPL_Med").button("option","disabled",true);
        $("#mensa1GPL_Med").html("<span class='lbinfo'>ESPERE POR FAVOR. GENERANDO PADR&Oacute;N...</span>");
        $("#mensaGPL_Med").html("<p align='center'><img src='resources/imagenes/loading_process.gif'></p>");
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensa1GPL_Med").html(msg);
            $("#mensaGPL_Med").html("");

        }, function(msg){
            $("#mensa1GPL_Med").html(msg);
            $("#mensaGPL_Med").html("");
        }, function(msg){
            $("#mensa1GPL_Med").html(msg);
            $("#mensaGPL_Med").html("");
        });
    }, function(){

        }, function(){
            $("#btnGenerarGPL_Med").button("option","disabled",false);
            $("#btnSuminSinSecGPL_Med").button("option","disabled",true);
            $("#btnGenerarGPL_Med").button("option","disabled",false);
            $("#btnReiniciarPrevioGPL_Med").button("option","disabled",false);
            
        });
}
function traerSuministrosSinSecuenciaLect(){
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaGPL_Med").val();
    data.idDistrito = $("#txtIdDistritoGPL_Med").val();
    data.idCiclo = $("#txtIdCicloGPL_Med").val();
    ajaxGeneral("buscarSuministros_SinSecuenciaLectura.htm", data, function(){
        $("#btnSuminSinSecGPL_Med").button("option","disabled",true);
        $("#btnGenerarGPL_Med").button("option","disabled",true);
        $("#btnGenerarGPL_Med").button("option","disabled",true);
        $("#btnReiniciarPrevioGPL_Med").button("option","disabled",true);
        $("#btnGenerarPrevioGPL_Med").button("option","disabled",true);
        $("#mensa1GPL_Med").html("<span class='lbinfo'>OBTENIENDO SUMINISTROS SIN SECUENCIA DE LECTURA</span>");
        $("#mensaGPL_Med").html("");
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            llenaTablaSuministrosSinSecuenciaLectura(datat);
            $("#dialog-SuministroSinSecuenciaGPL").dialog("open");
            $("#mensa1GPL_Med").html(msg);
            $("#btnSuminSinSecGPL_Med").button("option","disabled",false);
        }, function(msg){
            $("#mensa1GPL_Med").html(msg);
            $("#btnGenerarGPL_Med").button("option","disabled",false);
        }, function(msg){
            $("#mensa1GPL_Med").html(msg);
        });
    }, function(){

        }, function(){
            $("#btnReiniciarPrevioGPL_Med").button("option","disabled",false);
            $("#btnGenerarPrevioGPL_Med").button("option","disabled",false);
        });
}
function llenaTablaSuministrosSinSecuenciaLectura(datar){ 
    var lastSel1;
    $("#id_Tabla_SuministrosSinSecuenciaGPL").html("<br><br><table  width='80%' align='center' id='list_Tabla_SuministrosSinSecGPL'></table><div id='plist_Tabla_SuministrosSinSecGPL'></div>");
    jQuery("#list_Tabla_SuministrosSinSecGPL").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray1",
        width:'650',
        rowNum: 10,
        rowList: [10,15],
        colNames:['N\u00B0 Inscrip','Cod. Catastral','Direccion','Id Medidor'],
        cellsubmit:'clientArray1',
        editurl:'clientArray1', 

        colModel:[
        {
            name:'num_inscripcion',
            index:'num_inscripcion',
            width:15,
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
        },
        {
            name:'id_medidor',
            index:'id_medidor',
            width:20,
            align:'center'
        }
        ], 
        
        onSelectRow: function(id1){
            if(id1 && id1!==lastSel1){
                jQuery("#list_Tabla_SuministrosSinSecGPL").saveRow(lastSel1,true,'clientArray1');   
                lastSel1=id1;
            }
            jQuery("#list_Tabla_SuministrosSinSecGPL").editRow(id1,true);

        },

        pager: "#plist_Tabla_SuministrosSinSecGPL",
        viewrecords: true,
        caption: "Tabla Suministros Asociados a una Ruta"
    });
    $("#list_Tabla_SuministrosSinSecGPL").jqGrid('filterToolbar', {
        stringResult: true, 
        searchOnEnter: true, 
        defaultSearch:'cn'
    });    
    $("#list_Tabla_SuministrosSinSecGPL")[0].triggerToolbar();
    $.addBtnImprimir("#list_Tabla_SuministrosSinSecGPL");
}
function bloqueoTxtGPL_Med(boo){
    $("#txtMesGPL_Med").attr("disabled",boo);
    $("#txtAnioGPL_Med").attr("disabled",boo);
    $("#txtIdProvinciaGPL_Med").attr("disabled",boo);
    $("#txtIdDistritoGPL_Med").attr("disabled",boo);
    $("#txtIdCicloGPL_Med").attr("disabled",boo);
}

