var tablaBusquedaPorCategoriaSCIA_Fac = "#listResultadosBusquedaPorCategoriaSCIA_Fac";
var tablaBusquedaPorSuministroSCIA_Fac = "#listResultadosBusquedaPorSuministroSCIA_Fac";
function inicializar_fac_simulador_calculo_importe_agua(lista){
    crearComponentesSCIA_Fac(lista);
    asignarEventosSCIA_Fac();
    iniciarSCIA_Fac();
}
function crearComponentesSCIA_Fac(lista){
    $("#btnBuscarSCIA_Fac").button();
    $("#btnCalcularImporteSCIA_Fac").button();
    $("#btnCerrarSCIA_Fac").button();
    estilizaBoton("#btnCalcularImporteSCIA_Fac", BTN.GENERAR);
    estilizaBoton("#btnBuscarSCIA_Fac", BTN.BUSCAR);
    estilizaBoton("#btnCerrarSCIA_Fac", BTN.CANCELAR);
    buscaEscogeSuministro({
        input:'#txtNumInscripcionSCIA_Fac',
        btn:'#btnBuscarSCIA_Fac'
    });
    $('#tabs_SimuladorCalculoImporteSCIA_Fac').crearTabs();
    $("#tabs_SimuladorCalculoImporteSCIA_Fac").css("display", "block");
    $("#tabs_SimuladorCalculoImporteSCIA_Fac").find(":input").val("");
    $("#tabs_SimuladorCalculoImporteSCIA_Fac").find(":input").attr("disabled", true);
    $("#tabs_SimuladorCalculoImporteSCIA_Fac").tabs('select',0);
    
    cargaDataAutoComp(lista.listaCategorias, "#txt_idCategoriSCIA_Fac", "#txt_descCategoriSCIA_Fac", "#btnBuscarSCIA_Fac",null,null,null,
     function(){
        obtenerCategorias("#txt_idCategoriSCIA_Fac", "#txt_descCategoriSCIA_Fac", "#btnBuscarSCIA_Fac");
    });    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: lista.listaProvincias,
        usuarioProvincia: lista.usuarioProvincia,
        usuarioDistrito: lista.usuarioDistrito,
        idCompProvincia : "#txt_idProvinciSCIA_Fac",
        descCompProvincia : "#txt_descProvinciSCIA_Fac",
        idCompDistrito : "#txt_idDistritoSCIA_Fac",
        descCompDistrito : "#txt_descDistritoSCIA_Fac",
        idCompSiguiente : "#txt_idCategoriSCIA_Fac",
        funcionDistrito : funcionAutoCompDistritoSCIA_Fac
    }    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    crearTablaCalculoPorCategoriaSCIA_Fac();
    crearTablaCalculoPorSuministroSCIA_Fac();
}
function funcionAutoCompDistritoSCIA_Fac(idProvincia){
    return  function(idDistrito){
        $("#txt_idCategoriSCIA_Fac").attr('disabled', false);
    }
}
function crearTablaCalculoPorCategoriaSCIA_Fac(){      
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
    jQuery(tablaBusquedaPorCategoriaSCIA_Fac).jqGrid({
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
function reiniciarTablaCalculoPorCategoriaSCIA_Fac(){
    $(tablaBusquedaPorCategoriaSCIA_Fac).clearGridData();
    $(tablaBusquedaPorCategoriaSCIA_Fac).trigger('reloadGrid'); 
    $(tablaBusquedaPorCategoriaSCIA_Fac).setCaption("IMPORTES CALCULADOS: ");
}
function crearTablaCalculoPorSuministroSCIA_Fac(){      
    var c = ['Unid. Uso','Categor&iacute;a','Consumo','Importe Agua','Importe Desag&uuml;e'];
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
    }];
    jQuery(tablaBusquedaPorSuministroSCIA_Fac).jqGrid({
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
function reiniciarTablaCalculoPorSuministroSCIA_Fac(){
    $(tablaBusquedaPorSuministroSCIA_Fac).clearGridData();
    $(tablaBusquedaPorSuministroSCIA_Fac).trigger('reloadGrid'); 
    $(tablaBusquedaPorSuministroSCIA_Fac).setCaption("IMPORTES CALCULADOS: ");
}
function fillTableBusquedaPorCategoriaSCIA_Fac(dataRespuesta){
    var miListaResponse = [];
    miListaResponse.push(dataRespuesta);
    for( var i in miListaResponse){
        miListaResponse[i].importeAguaFacturado=Number(miListaResponse[i].importeAguaFacturado).toFixed(2);
        miListaResponse[i].importeDesagueFacturado=Number(miListaResponse[i].importeDesagueFacturado).toFixed(2);
    }
    $(tablaBusquedaPorCategoriaSCIA_Fac).setGridParam({
        data: miListaResponse
    });
    $(tablaBusquedaPorCategoriaSCIA_Fac).trigger('reloadGrid');
}
function fillTableBusquedaPorSuministroSCIA_Fac(dataRespuesta){
    var sumaImporteAguaFacturado = 0;
    var sumaImporteDesagueFacturado=0;
    var sumaConsumos = 0;
    for( var i in dataRespuesta){
        dataRespuesta[i].importeAguaFacturado=Number(dataRespuesta[i].importeAguaFacturado).toFixed(2);
        dataRespuesta[i].importeDesagueFacturado=Number(dataRespuesta[i].importeDesagueFacturado).toFixed(2);
        sumaImporteAguaFacturado = sumaImporteAguaFacturado +parseFloat(dataRespuesta[i].importeAguaFacturado);
        sumaImporteDesagueFacturado = sumaImporteDesagueFacturado +parseFloat(dataRespuesta[i].importeDesagueFacturado);
        sumaConsumos = sumaConsumos + dataRespuesta[i].consumoProrrateado;
    }
    dataRespuesta.push({
        importeAguaFacturado:Number(sumaImporteAguaFacturado).toFixed(2),
        importeDesagueFacturado:Number(sumaImporteDesagueFacturado).toFixed(2),
        consumoProrrateado:sumaConsumos,
        categoria:"<strong>TOTAL</strong>",
        numUnidadUso:P_TOT_SIMU
    });
    $(tablaBusquedaPorSuministroSCIA_Fac).setGridParam({
        data: dataRespuesta
    });
    $(tablaBusquedaPorSuministroSCIA_Fac).trigger('reloadGrid');
}
function calcularImporteSimuladoSCIA_Fac(tipo_busq){
    var data = new Object();
    if(tipo_busq===1){
        data.numInscripcion = $("#txtnum_inscripcionSCIA_Fac").val();
    }else{
        data.idProvincia = $("#txt_idProvinciSCIA_Fac").val();
        data.idDistrito = $("#txt_idDistritoSCIA_Fac").val();
        data.idCategoria = $("#txt_idCategoriSCIA_Fac").val();
    }    
    data.tipo_busq = tipo_busq;
    data.consumoAgua = $("#txtConsumoAguaSCIA_Fac").val();
    ajaxGeneral("simuladorCalcularImporte.htm", data,function(){
        $("#mensajeSCIA_Fac").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnCalcularImporteSCIA_Fac").button('option','disabled',true);
        $("#divTablaBusquedaPorSuministroSCIA_Fac").hide();
        $("#divTablaBusquedaPorCategoriaSCIA_Fac").hide();
        bloqueaContenedor("#divSimuladorCalculaImporteSCIA_Fac");
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,dataResponse){
            var dataRespuesta=JSON.parse(dataResponse);
            if(tipo_busq===1){
                fillTableBusquedaPorSuministroSCIA_Fac(dataRespuesta);
                $("#divTablaBusquedaPorSuministroSCIA_Fac").show();
            }else{
                fillTableBusquedaPorCategoriaSCIA_Fac(dataRespuesta);
                $("#divTablaBusquedaPorCategoriaSCIA_Fac").show();
            }
            $("#mensajeSCIA_Fac").html(msg);            
            $("#t_adAVPS_tabs_2").show();
            $('#tabs_SimuladorCalculoImporteSCIA_Fac').tabs('select',1);            
        }, function(msg){
            $("#mensajeSCIA_Fac").html(msg);
           
        }, function(msg){
            $("#mensajeSCIA_Fac").html(msg);
        });
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeSCIA_Fac").html(errorThrown);
        $("#btnCalcularImporteSCIA_Fac").button('option','disabled',false);
    }, function(){
        desbloqueaContenedor("#divSimuladorCalculaImporteSCIA_Fac");
        $("#btnCalcularImporteSCIA_Fac").button("option","disabled",false);
    },false);
}
function asignarEventosSCIA_Fac(){
    saltoSiguiente("#txtNumInscripcionSCIA_Fac", "#btnBuscarSCIA_Fac", 'num');    
    saltoSiguiente("#txtConsumoAguaSCIA_Fac", "#btnCalcularImporteSCIA_Fac", 'num');
    
    $("#rbtNumInscripcionSCIA_Fac").click(function(){
        if($("#rbtNumInscripcionSCIA_Fac").is(":checked")){
            $("#mensajeSCIA_Fac").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE INCRIPCI&Oacute;N</span>");
            limpiandoCajasDependientesSCIA_Fac();
            $("#busq_1_SCIA_Fac").fadeIn();
            $("#divDatosSCIA_Fac").fadeIn();
            $("#busq_2_SCIA_Fac").hide();            
            $("#txtNumInscripcionSCIA_Fac").focus();
        }
    });
    $("#rbtCategoriSCIA_Fac").click(function(){
        if($("#rbtCategoriSCIA_Fac").is(":checked")){
            $(".cajascalcularImporteSimuladoSCIA_Fac").val('');
            $("#txtNumInscripcionSCIA_Fac").val("");
            $("#mensajeSCIA_Fac").html("<span class='lbinfo'>INGRESE PROVINCIA, DISTRITO Y CATEGOR&Iacute;A</span>");
            $("#busq_2_SCIA_Fac").fadeIn();
            $("#busq_1_SCIA_Fac").hide();
            $("#divDatosSCIA_Fac").hide();
            enfocarCajaHabilitadSCIA_Fac();
            //seleccionaProvinciaDistrito(listaProvinciasPredio,usuarioProvincia, usuarioDistrito);
        }
    });
    $("#btnBuscarSCIA_Fac").click(function(){
        var miObjetoSCIA_Fac = validarCamposVaciosSCIA_Fac();        
        var mensaje = miObjetoSCIA_Fac.mensaje;
        if($.trim(mensaje).length!=0){
            $("#mensajeSCIA_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            buscarParaCalcularImporteSCIA_Fac(miObjetoSCIA_Fac.tipo_busqueda);
        }
    });
    
    $("#btnCalcularImporteSCIA_Fac").click(function(){
        var miObjetoSCIA_Fac = validarCamposVaciosSCIA_Fac();
        var mensaje = miObjetoSCIA_Fac.mensaje;
        if($.trim(mensaje).length!=0){
            $("#mensajeSCIA_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            $("#mensajeSCIA_Fac").html("");
            if(!evaluaCamposSCIA_Fac()){
                calcularImporteSimuladoSCIA_Fac(miObjetoSCIA_Fac.tipo_busqueda);
            }
        }
    });
    
     $("#btnCerrarSCIA_Fac").click(function(){
        cerrarPestania();
    });
}
function validarCamposVaciosSCIA_Fac(){
    var miObjetoSCIA_Fac = {};
    var tipo_busqSCIA_Fac = 0;
        var compSCIA_Fac;
        if($("#rbtNumInscripcionSCIA_Fac").is(":checked")){
            compSCIA_Fac = [{
                id:"#txtNumInscripcionSCIA_Fac" , 
                descripcion : "NUM_INSCRIPCI&Oacute;N"
            }];
            tipo_busqSCIA_Fac = 1;  
        }
        if($("#rbtCategoriSCIA_Fac").is(":checked")){
            compSCIA_Fac = [
            {
                id:"#txt_idProvinciSCIA_Fac" , 
                descripcion : "PROVINCIA"
            },

            {
                id:"#txt_idDistritoSCIA_Fac" , 
                descripcion : "DISTRITO"
            },

            {
                id:"#txt_idCategoriSCIA_Fac" , 
                descripcion : "CATEGOR&Iacute;A"
            }];
            tipo_busqSCIA_Fac = 2;
        }
        var mensaje = evaluarCamposVacios(compSCIA_Fac);
        miObjetoSCIA_Fac.tipo_busqueda = tipo_busqSCIA_Fac;
        miObjetoSCIA_Fac.mensaje = mensaje;
        return miObjetoSCIA_Fac;
}
function limpiandoCajasDependientesSCIA_Fac(){
    asignarValorAC("#txt_idCategoriSCIA_Fac", "#txt_descCategoriSCIA_Fac", "");
    if(!$("#txt_idProvinciSCIA_Fac").is(":disabled")){
        asignarValorAC("#txt_idProvinciSCIA_Fac", "#txt_descProvinciSCIA_Fac", "");
        return;
    }
    if(!$("#txt_idDistritoSCIA_Fac").is(":disabled")){
        asignarValorAC("#txt_idDistritoSCIA_Fac", "#txt_descDistritoSCIA_Fac", "");
        return;
    }
}
function enfocarCajaHabilitadSCIA_Fac(){
    if(!$("#txt_idProvinciSCIA_Fac").is(":disabled")){
        $("#txt_idProvinciSCIA_Fac").focus();
        return;
    }
    if(!$("#txt_idDistritoSCIA_Fac").is(":disabled")){
        $("#txt_idDistritoSCIA_Fac").focus();
        return;
    }else{
        $("#txt_idCategoriSCIA_Fac").attr('disabled', false);
        $("#txt_idCategoriSCIA_Fac").focus();
    }
}
function iniciarSCIA_Fac(){
    $("#btnCalcularImporteSCIA_Fac").button("option","disabled",true);
    $("#busq_2_SCIA_Fac").hide();    
    $("#txtNumInscripcionSCIA_Fac").focus();
    $("#txt_idCategoriSCIA_Fac").attr('disabled', true);
    $("#t_adAVPS_tabs_2").hide();
    $("#divTablaBusquedaPorSuministroSCIA_Fac").hide();
    $("#divTablaBusquedaPorCategoriaSCIA_Fac").hide();
}

function evaluaCamposSCIA_Fac(){
    var comCampos;
    comCampos = obteniendoCamposSCIA_Fac();
    var mensaje = evaluarCamposVacios(comCampos);
    if($.trim(mensaje).length!=0){
        $("#mensajeSCIA_Fac").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
        return true;
    }
    else{
        return false;
    }
}
function fillInfoSuministroEncontradoSCIA_Fac(dat){
    var header = JSON.parse(dat);
    $("#txtnum_inscripcionSCIA_Fac").val(header.numInscripcion);
    $("#txtNombreSCIA_Fac").val(header.dni_cliente+" - "+header.nombreCliente);
    $("#txtDirSCIA_Fac").val(header.direccionPredio);
    $("#txtCodCatSCIA_Fac").val(header.codCatastral);
    $("#txtTipoServicioSCIA_Fac").val(header.descTipoServicio);
    $("#txtTipoSuministroSCIA_Fac").val(header.descTipoSuministro);

    if(header.habilitado===true){
        $("#txtEstadoSuministroSCIA_Fac").val("ACTIVO");
    }else{
        $("#txtEstadoSuministroSCIA_Fac").val("ANULADO");
    }
}
function obteniendoCamposSCIA_Fac(){
    var comCampos = [
    {
        id:"#txtConsumoAguaSCIA_Fac", 
        descripcion:"CONSUMO_AGUA"
    }  
    ];
    return comCampos;
}

function buscarParaCalcularImporteSCIA_Fac(tipo_busq){
    var miUrl;
    var miData = new Object();
    if(tipo_busq===1){
        miUrl = "buscarSuministroParaConsulta.htm";
        miData.numInscripcion = $("#txtNumInscripcionSCIA_Fac").val();
    }else {
        miUrl = "buscarAmbitoTarifarioTarifaPorLocalidadCategoria.htm";
        miData.idProvincia = $("#txt_idProvinciSCIA_Fac").val();
        miData.idDistrito = $("#txt_idDistritoSCIA_Fac").val();
        miData.idCategoria = $("#txt_idCategoriSCIA_Fac").val();
    }
    miData.tipo_busq = tipo_busq;
    ajaxGeneral(miUrl, miData,
    function(){
        bloqueaContenedor("#divSimuladorCalculaImporteSCIA_Fac");
        $("#mensajeSCIA_Fac").html("<span class='lbinfo2'>BUSCANDO SUMINISTRO...</span>");
        $("#btnBuscarSCIA_Fac").button("option","disabled",true);
        $(".cajascalcularImporteSimuladoSCIA_Fac").val('');
        $("#formSCIA_Fac").get(0).reset();        
        $("#txtVolumenPromedioUltimoSuministroSCIA_Fac").val("");
        $("#btnCalcularImporteSCIA_Fac").button("option","disabled",true);        
        $("#t_adAVPS_tabs_2").hide();
        $("#divTablaBusquedaPorSuministroSCIA_Fac").hide();
        $("#divTablaBusquedaPorCategoriaSCIA_Fac").hide();
        reiniciarTablaCalculoPorCategoriaSCIA_Fac();
        reiniciarTablaCalculoPorSuministroSCIA_Fac();
        $('#tabs_SimuladorCalculoImporteSCIA_Fac').tabs('select',0);
    },
    function(datare){
        ejecutarSuccessDefault(datare,
            function(msg,dat){
                $("#mensajeSCIA_Fac").html(msg);
                if(tipo_busq===1){
                    fillInfoSuministroEncontradoSCIA_Fac(dat);
                }
                
                $("#formSCIA_Fac").find(":input").removeAttr("disabled");
                $("#btnCalcularImporteSCIA_Fac").button("option","disabled",false);
                $("#txtConsumoAguaSCIA_Fac").focus();
            },
            function(msg){
                $("#mensajeSCIA_Fac").html(msg);
                $("#formSCIA_Fac").find(":input").attr("disabled", "disabled");
            }, function(msg){
                $("#mensajeSCIA_Fac").html(msg);
            }
            );
    },
    function(){
        $("#formSCIA_Fac").find(":input").attr("disabled", "disabled");
    },
    function(){
        $("#btnBuscarSCIA_Fac").button("option","disabled",false);
        desbloqueaContenedor("#divSimuladorCalculaImporteSCIA_Fac");
    }
    );
}