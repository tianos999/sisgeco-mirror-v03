var tablaBusquedaPorCategoriaCEPS_Cat = "#listResultadosBusquedaPorCategoriaCEPS_Cat";
var tablaBusquedaPorSuministroCEPS_Cat = "#listResultadosBusquedaPorSuministroCEPS_Cat";
function inicializar_fac_simulador_consumo_eps(lista,listaAnio,listaMeses){
    crearComponentesCEPS_Cat(lista,listaAnio,listaMeses);
    asignarEventosCEPS_Cat();
    iniciarCEPS_Cat();
}
function crearComponentesCEPS_Cat(lista,listaAnio,listaMeses){
    $("#btnBuscarCEPS_Cat").button();
    $("#btnCalcularImporteCEPS_Cat").button();
    $("#btnCerrarCEPS_Cat").button();
    $("#btnRegistrarCEPS_Cat").button();
    $("#btnNuevoCEPS_Cat").button();
    $("#rbtCategoriCEPS_Cat").hide();
    $("#divRadio").hide();
    estilizaBoton("#btnCalcularImporteCEPS_Cat", BTN.GENERAR);
    estilizaBoton("#btnBuscarCEPS_Cat", BTN.BUSCAR);
    estilizaBoton("#btnCerrarCEPS_Cat", BTN.CANCELAR);
    estilizaBoton("#btnRegistrarCEPS_Cat", BTN.GUARDAR);
    estilizaBoton("#btnNuevoCEPS_Cat", BTN.NUEVO);
    cargaDataAutoComp(listaMeses, "#txt_id_mes_Cat", "#txt_desc_mes_Cat", "#txt_id_anio_Cat", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anio_Cat", "#txt_desc_anio_Cat", "#btnRegistrarCEPS_Cat", null, null, "20001");
    buscaEscogeSuministro({
        input:'#txtNumInscripcionCEPS_Cat',
        btn:'#btnBuscarCEPS_Cat'
    });
    $('#tabs_SimuladorCalculoImporteCEPS_Cat').crearTabs();
    $("#tabs_SimuladorCalculoImporteCEPS_Cat").css("display", "block");
    $("#tabs_SimuladorCalculoImporteCEPS_Cat").find(":input").val("");
    $("#tabs_SimuladorCalculoImporteCEPS_Cat").find(":input").attr("disabled", true);
    $("#tabs_SimuladorCalculoImporteCEPS_Cat").tabs('select',0);
    
    cargaDataAutoComp(lista.listaCategorias, "#txt_idCategoriCEPS_Cat", "#txt_descCategoriCEPS_Cat", "#btnBuscarCEPS_Cat",null,null,null,
     function(){
        obtenerCategorias("#txt_idCategoriCEPS_Cat", "#txt_descCategoriCEPS_Cat", "#btnBuscarCEPS_Cat");
    });    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: lista.listaProvincias,
        usuarioProvincia: lista.usuarioProvincia,
        usuarioDistrito: lista.usuarioDistrito,
        idCompProvincia : "#txt_idProvinciCEPS_Cat",
        descCompProvincia : "#txt_descProvinciCEPS_Cat",
        idCompDistrito : "#txt_idDistritoCEPS_Cat",
        descCompDistrito : "#txt_descDistritoCEPS_Cat",
        idCompSiguiente : "#txt_idCategoriCEPS_Cat",
        funcionDistrito : funcionAutoCompDistritoCEPS_Cat
    };
   crearDialogMensajeConfirmacion("#dialog-guardarCEPS_Cat", null,
        function(){
                registrarConsumo();
        },null,"&#191; DESEA GUARDAR EL CONSUMO DE AGUA?");
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    saltoSiguiente("#btnCalcularImporteCEPS_Cat", "#txt_id_mes_Cat");
    saltoSiguiente("#txt_id_mes_Cat", "#txt_id_anio_Cat");
    saltoSiguiente("#txt_id_anio_Cat", "#txtNumTrabajadoresCEPS_Cat");
    saltoSiguiente("#txtNumTrabajadoresCEPS_Cat", "#btnRegistrarCEPS_Cat");
    crearTablaCalculoPorCategoriaCEPS_Cat();
    crearTablaCalculoPorSuministroCEPS_Cat();
}
function funcionAutoCompDistritoCEPS_Cat(idProvincia){
    return  function(idDistrito){
        $("#txt_idCategoriCEPS_Cat").attr('disabled', false);
    }
}
function crearTablaCalculoPorCategoriaCEPS_Cat(){      
    var c = ['Categor&iacute;a','Consumo','Importe Agua','Importe Desag&uuml;e'];
    var cm = [
    {
        name:'categoria',
        index:'categoria',         
        width:4, 
        align:'center', 
        sortable:false
    },{
        name:'consumo',
        index:'consumo', 
        width:4, 
        align:'center', 
        sorttype:"int", 
        sortable:false,       
        key:true
    },{
        name:'importeAguaFacturado',
        index:'importeAguaFacturado',         
        width:6, 
        align:'center', 
        sortable:false
    },{
        name:'importeDesagueFacturado',
        index:'importeDesagueFacturado',         
        width:6, 
        align:'center', 
        sortable:false
    }];
    jQuery(tablaBusquedaPorCategoriaCEPS_Cat).jqGrid({
        data: [],
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: 'auto',
        width:450,
        rowNum:100,
        rowList:[100],
        colNames:c,        
        colModel:cm,
        viewrecords: true,
        sortname: 'consumo',
        caption:"IMPORTES CALCULADOS:",
        afterInsertRow:function (rowid,rowdata,rowelem){
            var color ='rgb(255,255,120)';
            $("#"+rowid).find('td').each(function(i){
                $(this).parent().css('background', color);
                switch(i){
                    case 1:
                    case 2:
                    case 3:
                        $(this).css('font-weight','bold');
                        $(this).css('font-size','13px');
                        break;
                }
            });            
        }
    });         
}
function reiniciarTablaCalculoPorCategoriaCEPS_Cat(){
    $(tablaBusquedaPorCategoriaCEPS_Cat).clearGridData();
    $(tablaBusquedaPorCategoriaCEPS_Cat).trigger('reloadGrid'); 
    $(tablaBusquedaPorCategoriaCEPS_Cat).setCaption("IMPORTES CALCULADOS: ");
}
function crearTablaCalculoPorSuministroCEPS_Cat(){      
    var c = ['Unid. Uso','Categor&iacute;a','Consumo','Importe Agua','Importe Desag&uuml;e','Cargo Fijo'];
    var cm = [
    {
        name:'numUnidadUso',
        index:'numUnidadUso', 
        width:4, 
        align:'center',
        hidden:true,
        sorttype:"int", 
        sortable:false,       
        key:true
    },
    {
        name:'categoria',
        index:'categoria',         
        width:4, 
        align:'center', 
        sortable:false
    },
    {
        name:'consumoProrrateado',
        index:'consumoProrrateado', 
        width:4, 
        align:'center', 
        sorttype:"int", 
        sortable:false,       
        key:true
    },
    {
        name:'importeAguaFacturado',
        index:'importeAguaFacturado',         
        width:6, 
        align:'center', 
        sortable:false
    },{
        name:'importeDesagueFacturado',
        index:'importeDesagueFacturado',         
        width:6, 
        align:'center', 
        sortable:false
    },
   {
        name:'cargoFijo',
        index:'cargoFijo',         
        width:6, 
        align:'center', 
        sortable:false
    }];
    jQuery(tablaBusquedaPorSuministroCEPS_Cat).jqGrid({
        data: [],
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: 'auto',
        width:450,
        rowNum:100,
        rowList:[100],
        colNames:c,        
        colModel:cm,
        viewrecords: true,
        sortname: 'numUnidadUso',
        caption:"IMPORTES CALCULADOS:",
        afterInsertRow:function (rowid,rowdata,rowelem){
            var color;
            if(rowdata.numUnidadUso==P_TOT_SIMU){
                color = 'rgb(119,187,255)';
            }else{
                color ='rgb(255,255,120)';
            }
            $("#"+rowid).find('td').each(function(i){
                $(this).parent().css('background', color);                                                            
            });   
            if(rowdata.numUnidadUso == P_TOT_SIMU){                    
                $("#"+rowid).find('td').each(function(i){
                    switch(i){
                        case 2:
                        case 3:
                        case 4:
                            $(this).css('font-weight','bold');
                            $(this).css('font-size','13px');
                            break;
                    }
                });                 
            }
        }
    });         
}

function registrarConsumo(){
     ajaxGeneral("registrarConsumo.htm", {
        numInscripcion : $("#txtnum_inscripcionCEPS_Cat").val(),
        mes: $('#txt_id_mes_Cat').val(),
        anio: $('#txt_id_anio_Cat').val(),
        numTrabajadores: $('#txtNumTrabajadoresCEPS_Cat').val(),
        consumoM3:$("#txtConsumoAguaCEPS_Cat").val(),
        importeAgua:$("#importeAgua").val(),
        importeDesague:$("#importeDesague").val(),
        cargoFijo:$("#cargoFijo").val(),
        observacion:$("#txtObservacionCEPS_Cat").val()
    }, function(){
        adcoui("#btnRegistrarCEPS_Cat", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){    
              //  $("#txtHidIdInformeOpe").val(datat);
                $("#mensajeCEPS_Cat").html(msg);
            }, function(msg){
                $("#mensajeCEPS_Cat").html(msg);
                adcoui("#btnRegistrarCEPS_Cat", true);
            },  function(msg){
                $("#mensajeCEPS_Cat").html(msg);
                adcoui("#btnRegistrarCEPS_Cat", true);
            });        
    }, function(){
        adcoui("#btnRegistrarCEPS_Cat", true);
    }, function(){},false);
}

function reiniciarTablaCalculoPorSuministroCEPS_Cat(){
    $(tablaBusquedaPorSuministroCEPS_Cat).clearGridData();
    $(tablaBusquedaPorSuministroCEPS_Cat).trigger('reloadGrid'); 
    $(tablaBusquedaPorSuministroCEPS_Cat).setCaption("IMPORTES CALCULADOS: ");
}
function fillTableBusquedaPorCategoriaCEPS_Cat(dataRespuesta){
    var miListaResponse = [];
    miListaResponse.push(dataRespuesta);
    for( var i in miListaResponse){
        miListaResponse[i].importeAguaFacturado=Number(miListaResponse[i].importeAguaFacturado).toFixed(2);
        miListaResponse[i].importeDesagueFacturado=Number(miListaResponse[i].importeDesagueFacturado).toFixed(2);
    }
    $(tablaBusquedaPorCategoriaCEPS_Cat).setGridParam({
        data: miListaResponse
    });
    $(tablaBusquedaPorCategoriaCEPS_Cat).trigger('reloadGrid');
}
function fillTableBusquedaPorSuministroCEPS_Cat(dataRespuesta){
    var sumaImporteAguaFacturado = 0;
    var sumaImporteDesagueFacturado=0;
    var sumacargoFijo=0;
    var sumaConsumos = 0;
    for( var i in dataRespuesta){
        $("#importeAgua").val(Number((dataRespuesta[i].importeAguaFacturado).toFixed(2)));
        $("#importeDesague").val(Number(dataRespuesta[i].importeDesagueFacturado).toFixed(2));
        $("#cargoFijo").val(Number(dataRespuesta[i].cargoFijo).toFixed(2));
        $("#total").val(Number((dataRespuesta[i].importeAguaFacturado).toFixed(2))+""+Number(dataRespuesta[i].importeDesagueFacturado).toFixed(2));
        dataRespuesta[i].importeAguaFacturado=Number(dataRespuesta[i].importeAguaFacturado).toFixed(2);
        dataRespuesta[i].importeDesagueFacturado=Number(dataRespuesta[i].importeDesagueFacturado).toFixed(2);
        dataRespuesta[i].cargoFijo=Number(dataRespuesta[i].cargoFijo).toFixed(2);
        sumaImporteAguaFacturado = sumaImporteAguaFacturado +parseFloat(dataRespuesta[i].importeAguaFacturado);
        sumaImporteDesagueFacturado = sumaImporteDesagueFacturado +parseFloat(dataRespuesta[i].importeDesagueFacturado);
        sumacargoFijo=sumacargoFijo+parseFloat(dataRespuesta[i].cargoFijo);
        sumaConsumos = sumaConsumos + dataRespuesta[i].consumoProrrateado;
    }
    dataRespuesta.push({
        importeAguaFacturado:Number(sumaImporteAguaFacturado).toFixed(2),
        importeDesagueFacturado:Number(sumaImporteDesagueFacturado).toFixed(2),
        cargoFijo:Number(sumacargoFijo).toFixed(2),
        consumoProrrateado:sumaConsumos,
        categoria:"<strong>TOTAL</strong>",
        numUnidadUso:P_TOT_SIMU
    });
    $(tablaBusquedaPorSuministroCEPS_Cat).setGridParam({
        data: dataRespuesta
    });
    $(tablaBusquedaPorSuministroCEPS_Cat).trigger('reloadGrid');
}
function calcularImporteSimuladoCEPS_Cat(tipo_busq){
    var data = new Object();
    if(tipo_busq===1){
        data.numInscripcion = $("#txtnum_inscripcionCEPS_Cat").val();
    }else{
        data.idProvincia = $("#txt_idProvinciCEPS_Cat").val();
        data.idDistrito = $("#txt_idDistritoCEPS_Cat").val();
        data.idCategoria = $("#txt_idCategoriCEPS_Cat").val();
    }    
    data.tipo_busq = tipo_busq;
    data.consumoAgua = $("#txtConsumoAguaCEPS_Cat").val();
    ajaxGeneral("simuladorCalcularImporte.htm", data,function(){
        $("#mensajeCEPS_Cat").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnCalcularImporteCEPS_Cat").button('option','disabled',true);
        $("#divTablaBusquedaPorSuministroCEPS_Cat").hide();
        $("#divTablaBusquedaPorCategoriaCEPS_Cat").hide();
        bloqueaContenedor("#divSimuladorCalculaImporteCEPS_Cat");
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,dataResponse){
            var dataRespuesta=JSON.parse(dataResponse);
            if(tipo_busq===1){
                fillTableBusquedaPorSuministroCEPS_Cat(dataRespuesta);
                $("#divTablaBusquedaPorSuministroCEPS_Cat").show();
            }else{
                fillTableBusquedaPorCategoriaCEPS_Cat(dataRespuesta);
                $("#divTablaBusquedaPorCategoriaCEPS_Cat").show();
            }
            $("#mensajeCEPS_Cat").html(msg);            
            $("#t_adAVPS_tabs_2").show();
            $('#tabs_SimuladorCalculoImporteCEPS_Cat').tabs('select',1);            
        }, function(msg){
            $("#mensajeCEPS_Cat").html(msg);
           
        }, function(msg){
            $("#mensajeCEPS_Cat").html(msg);
        });
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeCEPS_Cat").html(errorThrown);
        $("#btnCalcularImporteCEPS_Cat").button('option','disabled',false);
    }, function(){
        desbloqueaContenedor("#divSimuladorCalculaImporteCEPS_Cat");
        $("#btnCalcularImporteCEPS_Cat").button("option","disabled",false);
    },false);
}
function asignarEventosCEPS_Cat(){
    saltoSiguiente("#txtNumInscripcionCEPS_Cat", "#btnBuscarCEPS_Cat", 'num');    
    saltoSiguiente("#txtConsumoAguaCEPS_Cat", "#btnCalcularImporteCEPS_Cat", 'num');
    
    $("#rbtNumInscripcionCEPS_Cat").click(function(){
        if($("#rbtNumInscripcionCEPS_Cat").is(":checked")){
            $("#mensajeCEPS_Cat").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE INCRIPCI&Oacute;N</span>");
            limpiandoCajasDependientesCEPS_Cat();
            $("#busq_1_CEPS_Cat").fadeIn();
            $("#divDatosCEPS_Cat").fadeIn();
          //  $("#busq_2_CEPS_Cat").hide();            
            $("#txtNumInscripcionCEPS_Cat").focus();
        }
    });
    $("#rbtCategoriCEPS_Cat").click(function(){
        if($("#rbtCategoriCEPS_Cat").is(":checked")){
            $(".cajascalcularImporteSimuladoCEPS_Cat").val('');
            $("#txtNumInscripcionCEPS_Cat").val("");
            $("#mensajeCEPS_Cat").html("<span class='lbinfo'>INGRESE PROVINCIA, DISTRITO Y CATEGOR&Iacute;A</span>");
            $("#busq_2_CEPS_Cat").fadeIn();
            $("#busq_1_CEPS_Cat").hide();
            $("#divDatosCEPS_Cat").hide();
            enfocarCajaHabilitadCEPS_Cat();
            //seleccionaProvinciaDistrito(listaProvinciasPredio,usuarioProvincia, usuarioDistrito);
        }
    });
    $("#btnBuscarCEPS_Cat").click(function(){
        var miObjetoCEPS_Cat = validarCamposVaciosCEPS_Cat();        
        var mensaje = miObjetoCEPS_Cat.mensaje;
        if($.trim(mensaje).length!=0){
            $("#mensajeCEPS_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            buscarParaCalcularImporteCEPS_Cat(miObjetoCEPS_Cat.tipo_busqueda);
        }
    });
    
    $("#btnCalcularImporteCEPS_Cat").click(function(){
        var miObjetoCEPS_Cat = validarCamposVaciosCEPS_Cat();
        var mensaje = miObjetoCEPS_Cat.mensaje;
        if($.trim(mensaje).length!=0){
            $("#mensajeCEPS_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            $("#mensajeCEPS_Cat").html("");
            if(!evaluaCamposCEPS_Cat()){
                adco("#txtConsumoAguaCEPS_Cat",false);
                calcularImporteSimuladoCEPS_Cat(miObjetoCEPS_Cat.tipo_busqueda);
            }
        }
    });
    
     $("#btnCerrarCEPS_Cat").click(function(){
        cerrarPestania();
    });
    $("#btnNuevoCEPS_Cat").click(function(){
         $("#t_adAVPS_tabs_2").hide();
         $("#btnCalcularImporteCEPS_Cat").button("option","disabled",true); 
         $("#btnRegistrarCEPS_Cat").button("option","disabled",false); 
         $("#txtConsumoAguaCEPS_Cat").val("");
         $("#txtObservacionCEPS_Cat").val("");
         $(".txtLabel").val("");
         adco("#txtConsumoAguaCEPS_Cat",true);
         $("#txt_id_mes_Cat").val("");
         $("#txt_desc_mes_Cat").val("");
         $("#txt_id_anio_Cat").val("");
         $("#txt_desc_anio_Cat").val("");
         $("#txtNumTrabajadoresCEPS_Cat").val("");
         $("#mensajeCEPS_Cat").html("");
    })
    $("#btnRegistrarCEPS_Cat").click(function(){
        var prueba = [        
        {
            id:"#txt_id_mes_Cat",
            descripcion:"MES"
        },
        {
            id:"#txt_id_anio_Cat",
            descripcion:"ANIO"
        },{
            id:"#txtNumTrabajadoresCEPS_Cat",
            descripcion:"NUM_TRABAJADORES"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeCEPS_Cat").html("<span class='lbinfo2'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }
        else if($("#txtNumTrabajadoresCEPS_Cat").val()<1){
              $("#mensajeCEPS_Cat").html("<span class='lbFracaso'>NRO DE TRABAJADORES TIENE QUE SER MAYOR QUE CERO "+mensaje+"</span>");  
        }
        else{
            $("#dialog-guardarCEPS_Cat").dialog("open");
        }
    });
}
function validarCamposVaciosCEPS_Cat(){
    var miObjetoCEPS_Cat = {};
    var tipo_busqCEPS_Cat = 0;
        var compCEPS_Cat;
        if($("#rbtNumInscripcionCEPS_Cat").is(":checked")){
            compCEPS_Cat = [{
                id:"#txtNumInscripcionCEPS_Cat" , 
                descripcion : "NUM_INSCRIPCI&Oacute;N"
            }];
            tipo_busqCEPS_Cat = 1;  
        }
        if($("#rbtCategoriCEPS_Cat").is(":checked")){
            compCEPS_Cat = [
            {
                id:"#txt_idProvinciCEPS_Cat" , 
                descripcion : "PROVINCIA"
            },

            {
                id:"#txt_idDistritoCEPS_Cat" , 
                descripcion : "DISTRITO"
            },

            {
                id:"#txt_idCategoriCEPS_Cat" , 
                descripcion : "CATEGOR&Iacute;A"
            }];
            tipo_busqCEPS_Cat = 2;
        }
        var mensaje = evaluarCamposVacios(compCEPS_Cat);
        miObjetoCEPS_Cat.tipo_busqueda = tipo_busqCEPS_Cat;
        miObjetoCEPS_Cat.mensaje = mensaje;
        return miObjetoCEPS_Cat;
}
function limpiandoCajasDependientesCEPS_Cat(){
    asignarValorAC("#txt_idCategoriCEPS_Cat", "#txt_descCategoriCEPS_Cat", "");
    if(!$("#txt_idProvinciCEPS_Cat").is(":disabled")){
        asignarValorAC("#txt_idProvinciCEPS_Cat", "#txt_descProvinciCEPS_Cat", "");
        return;
    }
    if(!$("#txt_idDistritoCEPS_Cat").is(":disabled")){
        asignarValorAC("#txt_idDistritoCEPS_Cat", "#txt_descDistritoCEPS_Cat", "");
        return;
    }
}
function enfocarCajaHabilitadCEPS_Cat(){
    if(!$("#txt_idProvinciCEPS_Cat").is(":disabled")){
        $("#txt_idProvinciCEPS_Cat").focus();
        return;
    }
    if(!$("#txt_idDistritoCEPS_Cat").is(":disabled")){
        $("#txt_idDistritoCEPS_Cat").focus();
        return;
    }else{
        $("#txt_idCategoriCEPS_Cat").attr('disabled', false);
        $("#txt_idCategoriCEPS_Cat").focus();
    }
}
function iniciarCEPS_Cat(){
    $("#btnCalcularImporteCEPS_Cat").button("option","disabled",true);
    $("#busq_2_CEPS_Cat").hide();    
    $("#txtNumInscripcionCEPS_Cat").focus();
   // $("#txt_idCategoriCEPS_Cat").attr('disabled', true);
    $("#t_adAVPS_tabs_2").hide();
    $("#divTablaBusquedaPorSuministroCEPS_Cat").show();
    $("#divTablaBusquedaPorCategoriaCEPS_Cat").hide();
    $(".campo_oculto").hide();
}

function evaluaCamposCEPS_Cat(){
    var comCampos;
    comCampos = obteniendoCamposCEPS_Cat();
    var mensaje = evaluarCamposVacios(comCampos);
    if($.trim(mensaje).length!=0){
        $("#mensajeCEPS_Cat").html("<span class='lbinfo2'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
        return true;
    }
    else{
        return false;
    }
}
function fillInfoSuministroEncontradoCEPS_Cat(dat){
    var header = JSON.parse(dat);
    $("#txtnum_inscripcionCEPS_Cat").val(header.numInscripcion);
    $("#txtNombreCEPS_Cat").val(header.dni_cliente+" - "+header.nombreCliente);
    $("#txtDirCEPS_Cat").val(header.direccionPredio);
    $("#txtCodCatCEPS_Cat").val(header.codCatastral);
    $("#txtTipoServicioCEPS_Cat").val(header.descTipoServicio);
    $("#txtTipoSuministroCEPS_Cat").val(header.descTipoSuministro);
    adco(".campo_registro",true);
    if(header.habilitado===true){
        $("#txtEstadoSuministroCEPS_Cat").val("ACTIVO");
    }else{
        $("#txtEstadoSuministroCEPS_Cat").val("ANULADO");
    }
}
function obteniendoCamposCEPS_Cat(){
    var comCampos = [
    {
        id:"#txtConsumoAguaCEPS_Cat", 
        descripcion:"CONSUMO_AGUA"
    }  
    ];
    return comCampos;
}

function buscarParaCalcularImporteCEPS_Cat(tipo_busq){
    var miUrl;
    var miData = new Object();
    if(tipo_busq===1){
        miUrl = "buscarSuministroParaConsulta.htm";
        miData.numInscripcion = $("#txtNumInscripcionCEPS_Cat").val();
    }else {
        miUrl = "buscarAmbitoTarifarioTarifaPorLocalidadCategoria.htm";
        miData.idProvincia = $("#txt_idProvinciCEPS_Cat").val();
        miData.idDistrito = $("#txt_idDistritoCEPS_Cat").val();
        miData.idCategoria = $("#txt_idCategoriCEPS_Cat").val();
    }
    miData.tipo_busq = tipo_busq;
    ajaxGeneral(miUrl, miData,
    function(){
        bloqueaContenedor("#divSimuladorCalculaImporteCEPS_Cat");
        $("#mensajeCEPS_Cat").html("<span class='lbinfo2'>BUSCANDO SUMINISTRO...</span>");
        $("#btnBuscarCEPS_Cat").button("option","disabled",true);
        $(".cajascalcularImporteSimuladoCEPS_Cat").val('');
        $("#formCEPS_Cat").get(0).reset();        
        $("#txtVolumenPromedioUltimoSuministroCEPS_Cat").val("");
        $("#btnCalcularImporteCEPS_Cat").button("option","disabled",true);        
        $("#t_adAVPS_tabs_2").show();
        $("#divTablaBusquedaPorSuministroCEPS_Cat").hide();
        $("#divTablaBusquedaPorCategoriaCEPS_Cat").hide();
        reiniciarTablaCalculoPorCategoriaCEPS_Cat();
        reiniciarTablaCalculoPorSuministroCEPS_Cat();
        $('#tabs_SimuladorCalculoImporteCEPS_Cat').tabs('select',0);
    },
    function(datare){
        ejecutarSuccessDefault(datare,
            function(msg,dat){
                $("#mensajeCEPS_Cat").html(msg);
                if(tipo_busq===1){
                    fillInfoSuministroEncontradoCEPS_Cat(dat);
                }
                
                $("#formCEPS_Cat").find(":input").removeAttr("disabled");
                $("#btnCalcularImporteCEPS_Cat").button("option","disabled",false);
                $("#txtConsumoAguaCEPS_Cat").focus();
            },
            function(msg){
                $("#mensajeCEPS_Cat").html(msg);
                $("#formCEPS_Cat").find(":input").attr("disabled", "disabled");
            }, function(msg){
                $("#mensajeCEPS_Cat").html(msg);
            }
            );
    },
    function(){
        $("#formCEPS_Cat").find(":input").attr("disabled", "disabled");
    },
    function(){
        $("#btnBuscarCEPS_Cat").button("option","disabled",false);
        desbloqueaContenedor("#divSimuladorCalculaImporteCEPS_Cat");
    }
    );
}