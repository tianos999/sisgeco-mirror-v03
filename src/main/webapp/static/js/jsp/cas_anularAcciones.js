var reqNumInscripcionAnu_Accion_CAS = true;
var tablaAnularAcciones_CAS = "#listAccionesAnular_CAS";  
var pietablaAnularAcciones_CAS ="#plistAccionesAnular_CAS";
function inicializar_cas_anularAcciones(listaSistemasCAS, fechaActual,listaAccionesOcurrenciasCAS){
    $("#btnGuardarRegAnu_Accion_CAS").button();
    $("#btnLimpiarRegAnu_Accion_CAS").button();
    $("#btnCancelarRegAnu_Accion_CAS").button();
    $("#btn_buscarAccionesAnular_Anu_Accion_CAS").button();
    
    estilizaBoton("#btnGuardarRegAnu_Accion_CAS",BTN.GUARDAR);
    estilizaBoton("#btnLimpiarRegAnu_Accion_CAS",BTN.NUEVO);
    estilizaBoton("#btnCancelarRegAnu_Accion_CAS",BTN.CANCELAR);
    estilizaBoton("#btn_buscarAccionesAnular_Anu_Accion_CAS",BTN.BUSCAR);
    
    limitarCajaTexto("#txtMotivoRegAnu_Accion_CAS", 1024);
        
    $("#txtFechaRegAnu_Accion_CAS").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(dateText, inst){
            $("#txtFechaRegAnu_Accion_CAS").valid();
        }
    });
    
    $("#rbtNumInscripAnu_Accion_CAS").click(function(){
        if($("#rbtNumInscripAnu_Accion_CAS").is(":checked")){
            $( "#tdBotonBuscarAccionAnu_Accion_CAS" ).removeClass( "tdDer" );
            $( "#tdBotonBuscarAccionAnu_Accion_CAS" ).addClass( "tdCent" );
            $("#msjGuardaRegAnu_Accion_CAS").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N</span>");                        
            $(".opcion2_anular_accion").hide();
            $(".opcion1_anular_accion").show();
            $(".cajas_opcion2_AnuAccion_CAS").val("");
            $("#txtNumInsAnu_Accion_CAS").focus();
            crearTablaAccionesAnular_Anu_Accion_CAS();
        }
    });
    
    $("#rbtCodAccionAnu_Accion_CAS").click(function(){
        if($("#rbtCodAccionAnu_Accion_CAS").is(":checked")){
            $( "#tdBotonBuscarAccionAnu_Accion_CAS" ).removeClass( "tdCent" );
            $( "#tdBotonBuscarAccionAnu_Accion_CAS" ).addClass( "tdDer" );
            $("#msjGuardaRegAnu_Accion_CAS").html("<span class='lbinfo'>INGRESE &Aacute;REA, C&Oacute;DIGO DE ACCI&Oacute;N Y FECHA DE REGISTRO</span>");
            $(".opcion1_anular_accion").hide();
            $(".opcion2_anular_accion").show(); 
            $("#txtNumInsAnu_Accion_CAS").val("");
            $("#txtIdAreaRegAnu_Accion_CAS").focus();
            crearTablaAccionesAnular_Anu_Accion_CAS();
        }
    });
    
    $("#btnLimpiarRegAnu_Accion_CAS").click(function(){
        cargaDinamicoComercial($("#idFlujoAnu_Accion_CAS").val(),"recargar","#divPadreAnu_Accion_CAS");
    });
    
    $("#btnCancelarRegAnu_Accion_CAS").click(function(){
        $( "#dialog-ConfirmaCancelarAnularOcu" ).dialog('open');
    });
    
    $("#btn_buscarAccionesAnular_Anu_Accion_CAS").click(function(){
        var prueba =[];
        if($("#rbtNumInscripAnu_Accion_CAS").is(":checked")){
            prueba.push({
                id:"#txtNumInsAnu_Accion_CAS" , 
                descripcion : "SUMINISTRO"
            });
        }
        if($("#rbtCodAccionAnu_Accion_CAS").is(":checked")){
            prueba.push({
                id:"#txtIdAreaRegAnu_Accion_CAS",
                descripcion:"&Aacute;REA"
            },

            {
                id:"#txtIdAccionRegAnu_Accion_CAS",
                descripcion:"ACCI&Oacute;N"
            },

            {
                id:"#txtFechaRegAnu_Accion_CAS",
                descripcion:"FECHA"
            });
        }
        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#msjGuardaRegAnu_Accion_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            $("#msjGuardaRegAnu_Accion_CAS").html("");
            buscarAccionAnular(true);
        }
    });
    
    $("#btnGuardarRegAnu_Accion_CAS").click(function(){
        var prueba =[];
        if($("#rbtNumInscripAnu_Accion_CAS").is(":checked")){
            prueba.push({
                id:"#txtNumInsAnu_Accion_CAS" , 
                descripcion : "SUMINISTRO"
            });
        }
        if($("#rbtCodAccionAnu_Accion_CAS").is(":checked")){
            prueba.push({
                id:"#txtIdAreaRegAnu_Accion_CAS",
                descripcion:"&Aacute;REA"
            },

            {
                id:"#txtIdAccionRegAnu_Accion_CAS",
                descripcion:"ACCI&Oacute;N"
            },

            {
                id:"#txtFechaRegAnu_Accion_CAS",
                descripcion:"FECHA"
            });
        }
        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#msjGuardaRegAnu_Accion_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
          var data = $(tablaAnularAcciones_CAS).getGridParam('data');
            var contAccionesANular = 0;
            for(var i in data){
                if(data[i].isAnulada=="SI"){
                    contAccionesANular++;
                }
            }
            if(contAccionesANular===0){
                gotoHead();
                setMensaje("#msjGuardaRegAnu_Accion_CAS","NO HA SELECCIONADO ACCIONES PARA ANULAR",3);
            }else{
                prueba = [{id:"#txtMotivoRegAnu_Accion_CAS",descripcion:"MOTIVO_ANULACI&Oacute;N"}];
                mensaje = evaluarCamposVacios(prueba);
                if($.trim(mensaje).length!=0){
                    $("#msjGuardaRegAnu_Accion_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
                }else{
                    $("#msjGuardaRegAnu_Accion_CAS").html("");
                    $("#dialog-ConfirmaGuardarAnularOcu").dialog("open");
                }
            }
        }
    });
    
    verificarCambiosAC("#txtIdAreaRegAnu_Accion_CAS", ["#txtDescAreaRegAnu_Accion_CAS","#txtIdAccionRegAnu_Accion_CAS","#txtDescAccionRegAnu_Accion_CAS"]);
    cargaDataAutoComp(listaSistemasCAS, "#txtIdAreaRegAnu_Accion_CAS",  "#txtDescAreaRegAnu_Accion_CAS", "#txtIdAccionRegAnu_Accion_CAS", 
        function(){
        var idArea = $("#txtIdAreaRegAnu_Accion_CAS").val();
        var listaAccionesTmp = JSON.parse(listaAccionesOcurrenciasCAS);
        var listaAcciones= new Array();
        for(var i in listaAccionesTmp){
            listaAccionesTmp[i].descripcion=decodificaHtml(listaAccionesTmp[i].descripcion);
            if(listaAccionesTmp[i].idSis==idArea){
                var ob = new Object();
                ob.id=listaAccionesTmp[i].id;
                ob.descripcion=listaAccionesTmp[i].descripcion;
                ob.otroCampo=listaAccionesTmp[i].req_sumi;
                listaAcciones.push(ob);
            }
        }
        $("#txtIdAccionRegAnu_Accion_CAS").autocomplete( "destroy" );
        $("#txtIdAccionRegAnu_Accion_CAS").val("");
        $("#txtDescAccionRegAnu_Accion_CAS").val("");
        cargaDataAutoComp(listaAcciones, "#txtIdAccionRegAnu_Accion_CAS", "#txtDescAccionRegAnu_Accion_CAS", "#txtFechaRegAnu_Accion_CAS",
            function(idCodAccion,requiereSuministro){
                $("#txtNumInsAnu_Accion_CAS").val("");
                reqNumInscripcionAnu_Accion_CAS = (requiereSuministro==="true")?true:false;
            },null,null,null,true);
    });
    saltoSiguiente("#txtFechaRegAnu_Accion_CAS", "#txtNumInsAnu_Accion_CAS");
    saltoSiguiente("#txtNumInsAnu_Accion_CAS", "#btn_buscarAccionesAnular_Anu_Accion_CAS");
    saltoSiguiente("#txtMotivoRegAnu_Accion_CAS", "#btnGuardarRegAnu_Accion_CAS");
    
    buscaEscogeSuministro({
        input:'#txtNumInsAnu_Accion_CAS',
        btn:'#btn_buscarAccionesAnular_Anu_Accion_CAS'
    });
}
function buscarAccionAnular(mostrarMsjAnularAccion){
    var dataSend = {
        area: $.trim($("#txtIdAreaRegAnu_Accion_CAS").val())==""?"0":$("#txtIdAreaRegAnu_Accion_CAS").val(),
        cod_accion: $.trim($("#txtIdAccionRegAnu_Accion_CAS").val())==""?"0":$("#txtIdAccionRegAnu_Accion_CAS").val(),
        fecha_registro: $("#txtFechaRegAnu_Accion_CAS").val(),
        num_inscripcion: $.trim($("#txtNumInsAnu_Accion_CAS").val())==""?"0":$("#txtNumInsAnu_Accion_CAS").val()
    }
    
    ajaxGeneral("buscarAccionesAnular.htm", dataSend, 
        function(){
            adcoui("#btn_buscarAccionesAnular_Anu_Accion_CAS", false);
            $(tablaAnularAcciones_CAS).clearGridData();
            $(tablaAnularAcciones_CAS).setCaption("ACCIONES ANULAR");
            if(mostrarMsjAnularAccion)
                setMensaje("#msjGuardaRegAnu_Accion_CAS","BUSCANDO...",1);
        }, function(miData){
            ejecutarSuccessDefault(miData, function(msg,data){
                if(mostrarMsjAnularAccion)
                    $("#msjGuardaRegAnu_Accion_CAS").html(msg);
                var datare = JSON.parse(data);
                setListaATablaAnularAccion_CAS(datare);
                if(datare.length>0){
                    adcoui("#btnGuardarRegAnu_Accion_CAS", true);
                }
            }, function(msg){
                if(mostrarMsjAnularAccion)
                    $("#msjGuardaRegAnu_Accion_CAS").html(msg);
                adcoui("#btnGuardarRegAnu_Accion_CAS", false);
            }, function(msg){
                if(mostrarMsjAnularAccion)
                    $("#msjGuardaRegAnu_Accion_CAS").html(msg);
                adcoui("#btnGuardarRegAnu_Accion_CAS", false);
            });
        },function(){}, function(){
            adcoui("#btn_buscarAccionesAnular_Anu_Accion_CAS", true);
        }
        );
}
function setListaATablaAnularAccion_CAS(miData){
    for(var i in miData){
        miData[i].id = miData[i].idAccion;
        miData[i].isAnulada ="NO";
    }
    $(tablaAnularAcciones_CAS).jqGrid('setGridParam',{
        data:miData
    });
    $(tablaAnularAcciones_CAS).trigger('reloadGrid');
}
function cargarListaAccionesAA_Cas(listaSistemasCAS){
    var idArea = $("#txtIdAreaRegAnu_Accion_CAS").val();
    var listaAccionesTmp = listaSistemasCAS; 
    var listaAcciones= new Array();
    for(var i in listaAccionesTmp){
        listaAccionesTmp[i].descripcion=decodificaHtml(listaAccionesTmp[i].descripcion);
        if(listaAccionesTmp[i].idSis==idArea){
            var ob = new Object();
            ob.id=listaAccionesTmp[i].id;
            ob.descripcion=listaAccionesTmp[i].descripcion;
            listaAcciones.push(ob);
        }
    }
    $("#txtIdAccionRegAnu_Accion_CAS").autocomplete( "destroy" );
    $("#txtIdAccionRegAnu_Accion_CAS").val("");
    $("#txtDescAccionRegAnu_Accion_CAS").val("");
    cargaDataAutoComp(listaAcciones, "#txtIdAccionRegAnu_Accion_CAS", "#txtDescAccionRegAnu_Accion_CAS", "#txtFechaRegAnu_Accion_CAS",null, null, null, function(){
        cargarListaAccionesAA_Cas(listaSistemasCAS)
    });
}

function crearVentanasRegAnu_Accion_CAS(){
    $("#dialog-ConfirmaCancelarAnularOcu" ).dialog( "destroy" );
    crearDialogMensajeConfirmacion("#dialog-ConfirmaCancelarAnularOcu", null,function(){
         cerrarPestania();
    },null,"&#191; DESEA SALIR DE ANULAR ACCI&Oacute;N ?");
    
    $("#dialog-ConfirmaGuardarAnularOcu" ).dialog( "destroy" );
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarAnularOcu", null,function(){
         confirmarAnularAccion();
    },null,"&#191; DESEA ANULAR ACCI&Oacute;N ?");
}
function crearTablaAccionesAnular_Anu_Accion_CAS(){
    $("#id_tabla_AccionesAnular_Anu_Accion_CAS").html("<table id='listAccionesAnular_CAS'></table><div id='plistAccionesAnular_CAS'></div>");
    var c = ['Id. Acci&oacute;n','Suministro','Nombre','Direcci&oacute;n','Acci&oacute;n','Fecha Registro','&#191Anular?'];
    var cm = [
        {
            name:'id',
            index:'id',
            key:true,
            width:1,sorttype:"int",
            hidden:true,
            align:'center'
        },

        {
            name:'numInscripcion',
            index:'numInscripcion',
            width:30,
            align:'center'
        },
        {
            name:'nombre',
            index:'nombre',
            width:80,
            align:'center'
        },
        {
            name:'direccion',
            index:'direccion',
            width:80,
            align:'center'
        },
        {
            name:'descTipoAccion',
            index:'descTipoAccion',
            width:80,
            align:'center'
        },

        {
            name:'fechaRegistro',
            index:'fechaRegistro',
            width:30,
            align:'center'
        },
        {
            name:'isAnulada',
            index:'isAnulada', 
            width:15,
            align:'center', 
            editable:true, 
            sortable:false,
            edittype:"checkbox", 
            editoptions: {
                value:"SI:NO",
                dataEvents:[dataEventsChkJqgrid(tablaAnularAcciones_CAS,{
                    'id':'0',
                    'numInscripcion':'',
                    'nombre':'',
                    'direccion':'',
                    'descTipoAccion':'',
                    'fechaRegistro':'',
                    'isAnulada':''
                })]
            }
        }
    ];
    
    var data = [];
    var lastSel;
    jQuery(tablaAnularAcciones_CAS).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: 'auto',
        width:720,
        rowNum:10,
        //        rownumbers: true,
        colNames:c,
        scrollrows : true,
        colModel:cm,
        pager: pietablaAnularAcciones_CAS,
        viewrecords: true,
        sortname: 'id',
        caption:"LISTADO DE ACCIONES",
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery(tablaAnularAcciones_CAS).saveRow(lastSel,true,'clientArray');
                jQuery(tablaAnularAcciones_CAS).editRow(id,true);
            }
            lastSel=id;
        },
        groupingView : {
            groupField : ['id']
        }
    });
    
    $.addBtnImprimir(tablaAnularAcciones_CAS);
}

function confirmarAnularAccion(){
    var miData ={
        motivoAnulacion: esn($("#txtMotivoRegAnu_Accion_CAS").val())
    };
    var accionesSelecc=[];
    var data = $(tablaAnularAcciones_CAS).getGridParam('data');
    for(var i in data){
        if(data[i].isAnulada=="SI"){
            accionesSelecc.push({
                id:data[i].id
            });
        }
    }
    miData.accionesSelecc= JSON.stringify(accionesSelecc);
    ajaxGeneral("anularAcciones.htm", miData, 
        function(){
            $("#btnGuardarRegAnu_Accion_CAS").button('option','disabled',true);
            $("#msjGuardaRegAnu_Accion_CAS").empty();
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#msjGuardaRegAnu_Accion_CAS").html(msg);
                buscarAccionAnular(false);
                $("#txtMotivoRegAnu_Accion_CAS").val("");
            }, function(msg,dataFracaso){
                $("#msjGuardaRegAnu_Accion_CAS").html(msg);
                $("#btnGuardarRegAnu_Accion_CAS").button("option","disabled",false);
            }, function(msg){
                $("#msjGuardaRegAnu_Accion_CAS").html(msg);
                $("#btnGuardarRegAnu_Accion_CAS").button("option","disabled",false);
            });
            
        },function(){}, function(){}
        );
}

function after_ready_cas_anularAcciones(){
    crearVentanasRegAnu_Accion_CAS();
    $("#btnLimpiarResetRegAnu_Accion_CAS").hide();
    $("#txtIdAreaRegAnu_Accion_CAS").focus();
    $(".opcion2_anular_accion").hide();
    crearTablaAccionesAnular_Anu_Accion_CAS();
    $("#txtNumInsAnu_Accion_CAS").focus();
}