var tablaBusquedaPorCategoriaSCISS_SIS = "#listResultadosBusquedaPorCategoriaSCISS_SIS";
var tablaBusquedaPorSuministroSCISS_SIS = "#listResultadosBusquedaPorSuministroSCISS_SIS";
function inicializar_sis_simulador_calculo_importe_servicios_saneamiento(lista){
    crearComponentesSCISS_SIS(lista);
    asignarEventosSCISS_SIS();
    iniciarSCISS_SIS();
}
function crearComponentesSCISS_SIS(lista){
    $("#btnBuscarSCISS_SIS").button();
    $("#btnCalcularImporteSCISS_SIS").button();
    $("#btnCerrarSCISS_SIS").button();
    estilizaBoton("#btnCalcularImporteSCISS_SIS", BTN.GENERAR);
    estilizaBoton("#btnBuscarSCISS_SIS", BTN.BUSCAR);
    estilizaBoton("#btnCerrarSCISS_SIS", BTN.CANCELAR);
    buscaEscogeSuministro({
        input:'#txtNumInscripcionSCISS_SIS',
        btn:'#btnBuscarSCISS_SIS'
    });
    $('#tabs_SimuladorCalculoImporteSCISS_SIS').crearTabs();
    $("#tabs_SimuladorCalculoImporteSCISS_SIS").css("display", "block");
    $("#tabs_SimuladorCalculoImporteSCISS_SIS").find(":input").val("");
    $("#tabs_SimuladorCalculoImporteSCISS_SIS").find(":input").attr("disabled", true);
    $("#tabs_SimuladorCalculoImporteSCISS_SIS").tabs('select',0);
    
    cargaDataAutoComp(lista.listaCategorias, "#txt_idCategoriSCISS_SIS", "#txt_descCategoriSCISS_SIS", "#btnBuscarSCISS_SIS",null,null,null,
     function(){
        obtenerCategorias("#txt_idCategoriSCISS_SIS", "#txt_descCategoriSCISS_SIS", "#btnBuscarSCISS_SIS");
    });    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: lista.listaProvincias,
        usuarioProvincia: lista.usuarioProvincia,
        usuarioDistrito: lista.usuarioDistrito,
        idCompProvincia : "#txt_idProvinciSCISS_SIS",
        descCompProvincia : "#txt_descProvinciSCISS_SIS",
        idCompDistrito : "#txt_idDistritoSCISS_SIS",
        descCompDistrito : "#txt_descDistritoSCISS_SIS",
        idCompSiguiente : "#txt_idCategoriSCISS_SIS",
        funcionDistrito : funcionAutoCompDistritoSCISS_SIS
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    crearTablaCalculoPorCategoriaSCISS_SIS();
    crearTablaCalculoPorSuministroSCISS_SIS();
}
function funcionAutoCompDistritoSCISS_SIS(idProvincia){
    return  function(idDistrito){
        $("#txt_idCategoriSCISS_SIS").attr('disabled', false);
    };
}
function crearTablaCalculoPorCategoriaSCISS_SIS(){      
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
    jQuery(tablaBusquedaPorCategoriaSCISS_SIS).jqGrid({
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
function reiniciarTablaCalculoPorCategoriaSCISS_SIS(){
    $(tablaBusquedaPorCategoriaSCISS_SIS).clearGridData();
    $(tablaBusquedaPorCategoriaSCISS_SIS).trigger('reloadGrid'); 
    $(tablaBusquedaPorCategoriaSCISS_SIS).setCaption("IMPORTES CALCULADOS: ");
}
function crearTablaCalculoPorSuministroSCISS_SIS(){      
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
    jQuery(tablaBusquedaPorSuministroSCISS_SIS).jqGrid({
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
function reiniciarTablaCalculoPorSuministroSCISS_SIS(){
    $(tablaBusquedaPorSuministroSCISS_SIS).clearGridData();
    $(tablaBusquedaPorSuministroSCISS_SIS).trigger('reloadGrid'); 
    $(tablaBusquedaPorSuministroSCISS_SIS).setCaption("IMPORTES CALCULADOS: ");
}
function fillTableBusquedaPorCategoriaSCISS_SIS(dataRespuesta){
    var miListaResponse = [];
    miListaResponse.push(dataRespuesta);
    for( var i in miListaResponse){
        miListaResponse[i].importeAguaFacturado=Number(miListaResponse[i].importeAguaFacturado).toFixed(2);
        miListaResponse[i].importeDesagueFacturado=Number(miListaResponse[i].importeDesagueFacturado).toFixed(2);
    }
    $(tablaBusquedaPorCategoriaSCISS_SIS).setGridParam({
        data: miListaResponse
    });
    $(tablaBusquedaPorCategoriaSCISS_SIS).trigger('reloadGrid');
}
function fillTableBusquedaPorSuministroSCISS_SIS(dataRespuesta){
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
    $(tablaBusquedaPorSuministroSCISS_SIS).setGridParam({
        data: dataRespuesta
    });
    $(tablaBusquedaPorSuministroSCISS_SIS).trigger('reloadGrid');
}
function calcularImporteSimuladoSCISS_SIS(tipo_busq){
    var data = new Object();
    if(tipo_busq===1){
        data.numInscripcion = $("#txtnum_inscripcionSCISS_SIS").val();
    }else{
        data.idProvincia = $("#txt_idProvinciSCISS_SIS").val();
        data.idDistrito = $("#txt_idDistritoSCISS_SIS").val();
        data.idCategoria = $("#txt_idCategoriSCISS_SIS").val();
    }    
    data.tipo_busq = tipo_busq;
    data.consumoAgua = $("#txtConsumoAguaSCISS_SIS").val();
    ajaxGeneral("simuladorCalcularImporte.htm", data,function(){
        $("#mensajeSCISS_SIS").html("<span class='lbinfo2'>Calculando...</span>");
        $("#btnCalcularImporteSCISS_SIS").button('option','disabled',true);
        $("#divTablaBusquedaPorSuministroSCISS_SIS").hide();
        $("#divTablaBusquedaPorCategoriaSCISS_SIS").hide();
        bloqueaContenedor("#divSimuladorCalculaImporteSCISS_SIS");
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,dataResponse){
            var dataRespuesta=JSON.parse(dataResponse);
            if(tipo_busq===1){
                fillTableBusquedaPorSuministroSCISS_SIS(dataRespuesta);
                $("#divTablaBusquedaPorSuministroSCISS_SIS").show();
            }else{
                fillTableBusquedaPorCategoriaSCISS_SIS(dataRespuesta);
                $("#divTablaBusquedaPorCategoriaSCISS_SIS").show();
            }
            $("#mensajeSCISS_SIS").html(msg);            
            $("#t_adAVPS_tabs_2").show();
            $('#tabs_SimuladorCalculoImporteSCISS_SIS').tabs('select',1);            
        }, function(msg){
            $("#mensajeSCISS_SIS").html(msg);
           
        }, function(msg){
            $("#mensajeSCISS_SIS").html(msg);
        });
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeSCISS_SIS").html(errorThrown);
        $("#btnCalcularImporteSCISS_SIS").button('option','disabled',false);
    }, function(){
        desbloqueaContenedor("#divSimuladorCalculaImporteSCISS_SIS");
        $("#btnCalcularImporteSCISS_SIS").button("option","disabled",false);
    },false);
}
function asignarEventosSCISS_SIS(){
    saltoSiguiente("#txtNumInscripcionSCISS_SIS", "#btnBuscarSCISS_SIS", 'num');    
    saltoSiguiente("#txtConsumoAguaSCISS_SIS", "#btnCalcularImporteSCISS_SIS", 'num');
    
    $("#rbtNumInscripcionSCISS_SIS").click(function(){
        if($("#rbtNumInscripcionSCISS_SIS").is(":checked")){
            $("#mensajeSCISS_SIS").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE INCRIPCI&Oacute;N</span>");
            limpiandoCajasDependientesSCISS_SIS();
            $("#busq_1_SCISS_SIS").fadeIn();
            $("#divDatosSCISS_SIS").fadeIn();
            $("#busq_2_SCISS_SIS").hide();            
            $("#txtNumInscripcionSCISS_SIS").focus();
        }
    });
    $("#rbtCategoriSCISS_SIS").click(function(){
        if($("#rbtCategoriSCISS_SIS").is(":checked")){
            $(".cajascalcularImporteSimuladoSCISS_SIS").val('');
            $("#txtNumInscripcionSCISS_SIS").val("");
            $("#mensajeSCISS_SIS").html("<span class='lbinfo'>INGRESE PROVINCIA, DISTRITO Y CATEGOR&Iacute;A</span>");
            $("#busq_2_SCISS_SIS").fadeIn();
            $("#busq_1_SCISS_SIS").hide();
            $("#divDatosSCISS_SIS").hide();
            enfocarCajaHabilitadSCISS_SIS();
            //seleccionaProvinciaDistrito(listaProvinciasPredio,usuarioProvincia, usuarioDistrito);
        }
    });
    $("#btnBuscarSCISS_SIS").click(function(){
        var miObjetoSCISS_SIS = validarCamposVaciosSCISS_SIS();        
        var mensaje = miObjetoSCISS_SIS.mensaje;
        if($.trim(mensaje).length!=0){
            $("#mensajeSCISS_SIS").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            buscarParaCalcularImporteSCISS_SIS(miObjetoSCISS_SIS.tipo_busqueda);
        }
    });
    
    $("#btnCalcularImporteSCISS_SIS").click(function(){
        var miObjetoSCISS_SIS = validarCamposVaciosSCISS_SIS();
        var mensaje = miObjetoSCISS_SIS.mensaje;
        if($.trim(mensaje).length!=0){
            $("#mensajeSCISS_SIS").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            $("#mensajeSCISS_SIS").html("");
            if(!evaluaCamposSCISS_SIS()){
                calcularImporteSimuladoSCISS_SIS(miObjetoSCISS_SIS.tipo_busqueda);
            }
        }
    });
    
     $("#btnCerrarSCISS_SIS").click(function(){
        cerrarPestania();
    });
}
function validarCamposVaciosSCISS_SIS(){
    var miObjetoSCISS_SIS = {};
    var tipo_busqSCISS_SIS = 0;
        var compSCISS_SIS;
        if($("#rbtNumInscripcionSCISS_SIS").is(":checked")){
            compSCISS_SIS = [{
                id:"#txtNumInscripcionSCISS_SIS" , 
                descripcion : "NUM_INSCRIPCI&Oacute;N"
            }];
            tipo_busqSCISS_SIS = 1;  
        }
        if($("#rbtCategoriSCISS_SIS").is(":checked")){
            compSCISS_SIS = [
            {
                id:"#txt_idProvinciSCISS_SIS" , 
                descripcion : "PROVINCIA"
            },

            {
                id:"#txt_idDistritoSCISS_SIS" , 
                descripcion : "DISTRITO"
            },

            {
                id:"#txt_idCategoriSCISS_SIS" , 
                descripcion : "CATEGOR&Iacute;A"
            }];
            tipo_busqSCISS_SIS = 2;
        }
        var mensaje = evaluarCamposVacios(compSCISS_SIS);
        miObjetoSCISS_SIS.tipo_busqueda = tipo_busqSCISS_SIS;
        miObjetoSCISS_SIS.mensaje = mensaje;
        return miObjetoSCISS_SIS;
}
function limpiandoCajasDependientesSCISS_SIS(){
    asignarValorAC("#txt_idCategoriSCISS_SIS", "#txt_descCategoriSCISS_SIS", "");
    if(!$("#txt_idProvinciSCISS_SIS").is(":disabled")){
        asignarValorAC("#txt_idProvinciSCISS_SIS", "#txt_descProvinciSCISS_SIS", "");
        return;
    }
    if(!$("#txt_idDistritoSCISS_SIS").is(":disabled")){
        asignarValorAC("#txt_idDistritoSCISS_SIS", "#txt_descDistritoSCISS_SIS", "");
        return;
    }
}
function enfocarCajaHabilitadSCISS_SIS(){
    if(!$("#txt_idProvinciSCISS_SIS").is(":disabled")){
        $("#txt_idProvinciSCISS_SIS").focus();
        return;
    }
    if(!$("#txt_idDistritoSCISS_SIS").is(":disabled")){
        $("#txt_idDistritoSCISS_SIS").focus();
        return;
    }else{
        $("#txt_idCategoriSCISS_SIS").attr('disabled', false);
        $("#txt_idCategoriSCISS_SIS").focus();
    }
}
function iniciarSCISS_SIS(){
    $("#btnCalcularImporteSCISS_SIS").button("option","disabled",true);
    $("#busq_2_SCISS_SIS").hide();    
    $("#txtNumInscripcionSCISS_SIS").focus();
    $("#txt_idCategoriSCISS_SIS").attr('disabled', true);
    $("#t_adAVPS_tabs_2").hide();
    $("#divTablaBusquedaPorSuministroSCISS_SIS").hide();
    $("#divTablaBusquedaPorCategoriaSCISS_SIS").hide();
}

function evaluaCamposSCISS_SIS(){
    var comCampos;
    comCampos = obteniendoCamposSCISS_SIS();
    var mensaje = evaluarCamposVacios(comCampos);
    if($.trim(mensaje).length!=0){
        $("#mensajeSCISS_SIS").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
        return true;
    }
    else{
        return false;
    }
}
function fillInfoSuministroEncontradoSCISS_SIS(dat){
    var header = JSON.parse(dat);
    $("#txtnum_inscripcionSCISS_SIS").val(header.numInscripcion);
    $("#txtNombreSCISS_SIS").val(header.dni_cliente+" - "+header.nombreCliente);
    $("#txtDirSCISS_SIS").val(header.direccionPredio);
    $("#txtCodCatSCISS_SIS").val(header.codCatastral);
    $("#txtTipoServicioSCISS_SIS").val(header.descTipoServicio);
    $("#txtTipoSuministroSCISS_SIS").val(header.descTipoSuministro);

    if(header.habilitado===true){
        $("#txtEstadoSuministroSCISS_SIS").val("ACTIVO");
    }else{
        $("#txtEstadoSuministroSCISS_SIS").val("ANULADO");
    }
}
function obteniendoCamposSCISS_SIS(){
    var comCampos = [
    {
        id:"#txtConsumoAguaSCISS_SIS", 
        descripcion:"CONSUMO_AGUA"
    }  
    ];
    return comCampos;
}

function buscarParaCalcularImporteSCISS_SIS(tipo_busq){
    var miUrl;
    var miData = new Object();
    if(tipo_busq===1){
        miUrl = "buscarSuministroParaConsulta.htm";
        miData.numInscripcion = $("#txtNumInscripcionSCISS_SIS").val();
    }else {
        miUrl = "buscarAmbitoTarifarioTarifaPorLocalidadCategoria.htm";
        miData.idProvincia = $("#txt_idProvinciSCISS_SIS").val();
        miData.idDistrito = $("#txt_idDistritoSCISS_SIS").val();
        miData.idCategoria = $("#txt_idCategoriSCISS_SIS").val();
    }
    miData.tipo_busq = tipo_busq;
    ajaxGeneral(miUrl, miData,
    function(){
        bloqueaContenedor("#divSimuladorCalculaImporteSCISS_SIS");
        $("#mensajeSCISS_SIS").html("<span class='lbinfo2'>BUSCANDO SUMINISTRO...</span>");
        $("#btnBuscarSCISS_SIS").button("option","disabled",true);
        $(".cajascalcularImporteSimuladoSCISS_SIS").val('');
        $("#formSCISS_SIS").get(0).reset();        
        $("#txtVolumenPromedioUltimoSuministroSCISS_SIS").val("");
        $("#btnCalcularImporteSCISS_SIS").button("option","disabled",true);        
        $("#t_adAVPS_tabs_2").hide();
        $("#divTablaBusquedaPorSuministroSCISS_SIS").hide();
        $("#divTablaBusquedaPorCategoriaSCISS_SIS").hide();
        reiniciarTablaCalculoPorCategoriaSCISS_SIS();
        reiniciarTablaCalculoPorSuministroSCISS_SIS();
        $('#tabs_SimuladorCalculoImporteSCISS_SIS').tabs('select',0);
    },
    function(datare){
        ejecutarSuccessDefault(datare,
            function(msg,dat){
                $("#mensajeSCISS_SIS").html(msg);
                if(tipo_busq===1){
                    fillInfoSuministroEncontradoSCISS_SIS(dat);
                }
                
                $("#formSCISS_SIS").find(":input").removeAttr("disabled");
                $("#btnCalcularImporteSCISS_SIS").button("option","disabled",false);
                $("#txtConsumoAguaSCISS_SIS").focus();
            },
            function(msg){
                $("#mensajeSCISS_SIS").html(msg);
                $("#formSCISS_SIS").find(":input").attr("disabled", "disabled");
            }, function(msg){
                $("#mensajeSCISS_SIS").html(msg);
            }
            );
    },
    function(){
        $("#formSCISS_SIS").find(":input").attr("disabled", "disabled");
    },
    function(){
        $("#btnBuscarSCISS_SIS").button("option","disabled",false);
        desbloqueaContenedor("#divSimuladorCalculaImporteSCISS_SIS");
    }
    );
}