
/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_sis_busquedaSeleccionReciboColateral(){
    crearComponentesBSRC_Sis();
    asignarEventosBSRC_Sis();
    iniciarBSRC_Sis();
}

function cargarTablaSuministrosBSRC_Sis(datar){
    $("#id_tabla_ReciboColateralBSRC_Sis").html("<table id='listaRecibosColateralesBSRC_Sis'></table><div id='plistaRecibosColateralesBSRC_Sis'></div>");
    jQuery("#listaRecibosColateralesBSRC_Sis").jqGrid({        
        colNames:['IdCorrRecCol','Recibo', 'Serie','Codigo','Verificacion','Cliente','Direccion','Total','Fecha de Emision','Fecha de Venc.'],
        colModel:[
        {
            name:'idCorrRecCol',
            index:'idCorrRecCol',
            width:1,
            sorttype:"int",
            align:'center',
            hidden:true
        },
        {
            name:'codigoRecibo',
            index:'codigoRecibo',
            width:100,
            sorttype:"int",
            align:'center'            
        },
        {
            name:'reccolSerie',
            index:'reccolSerie',
            width:0,
            sorttype:"int",
            hidden:true
        },
        {
            name:'reccolCodigo',
            index:'reccolCodigo',
            width:0,
            sorttype:"int",
            hidden:true
        }, 
        {
            name:'reccolVerificacion',
            index:'reccolVerificacion',
            width:0,
            sorttype:"int",
            hidden:true
        },  
        {
            name:'nombreCompleto',
            index:'nombreCompleto', 
            width:180, 
            align:'center'
        },

        {
            name:'direccion', 
            index:'direccion', 
            width:180, 
            align:'left'
        },
        {
            name:'totalPendiente', 
            index:'totalPendiente', 
            width:70, 
            align:'center'
        },
        {
            name:'fechaEmision', 
            index:'fechaEmision', 
            width:1, 
            align:'center',
            hidden:true
        },
        {
            name:'fechaVencimiento', 
            index:'fechaVencimiento', 
            width:100, 
            align:'center'
        }
        ],
        data:datar,
        datatype: "local",
        width:650,
        height: '140px',
        rowNum: 10,
        rowList: [10,20,30],
        pager: "#plistaRecibosColateralesBSRC_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false, 
        sortname: 'idCorrRecCol',
        caption: "Tabla de Recibos Colaterales",
        shrinkToFit:false,
        ondblClickRow:function(rowid, iRow, iCol, e){           
            $($("#txtHSerieRecColBSRC_Sis").val()).val($("#listaRecibosColateralesBSRC_Sis").getCell(iRow,2));
            $($("#txtHNumeroRecColBSRC_Sis").val()).val($("#listaRecibosColateralesBSRC_Sis").getCell(iRow,3));
            $($("#txtHVerificacionRecColBSRC_Sis").val()).val($("#listaRecibosColateralesBSRC_Sis").getCell(iRow,4));                        
            if($("#txtHIdBtnBSRC_Sis").val().length!==0){
                $($("#txtHIdBtnBSRC_Sis").val()).click();
            }            
            if($("#txtHIdSigBSRC_Sis").val().length!==0){
                $($("#txtHIdSigBSRC_Sis").val()).focus();
            }            
            $("#dialogo-seleccionReciboColateral").dialog("close");
//            limpiarDatosBSRC_Sis();
        }
        
    });
    $.addBtnImprimir("#listaRecibosColateralBSRC_Sis");
}

function crearComponentesBSRC_Sis(){
    $("#btn_buscarReciboColateralBSRC_Sis").button();
    estilizaBoton("#btn_buscarReciboColateralBSRC_Sis", BTN.BUSCAR);
    
    cargaDataAutoComp(getListaTipoDocumentoBSRC_Sis(), "#txt_TipoDocumentoBSRC_Sis", "#txt_TipoDocumentoDescBSRC_Sis", "#txt_NumeroDocumentoBSRC_Sis", function(){
        setMaxLengthToTextNumDoc("#txt_TipoDocumentoBSRC_Sis","#txt_NumeroDocumentoBSRC_Sis");
    }, 1, '3007');
    
    cargarTablaSuministrosBSRC_Sis();
}

function asignarEventosBSRC_Sis(){
    saltoSiguiente("#txt_numSolicitudBSRC_Sis", "#btn_buscarReciboColateralBSRC_Sis",'num');
    saltoSiguiente("#txt_numInscripcionBSRC_Sis", "#btn_buscarReciboColateralBSRC_Sis",'num');
    saltoSiguiente("#txt_TipoDocumentoBSRC_Sis", "#txt_NumeroDocumentoBSRC_Sis");
    saltoSiguiente("#txt_NumeroDocumentoBSRC_Sis", "#btn_buscarReciboColateralBSRC_Sis");
    saltoSiguiente("#txtNombreBSRC_Sis", "#btn_buscarReciboColateralBSRC_Sis");
    saltoSiguiente("#txtDireccionBSRC_Sis", "#btn_buscarReciboColateralBSRC_Sis");
    
    $("#rbtNumSolicitudBSRC_Sis").click(function(){
        if($("#rbtNumSolicitudBSRC_Sis").is(":checked")){
            $("#mensajeBusquedaReciboColateralBSRC_Sis").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE SOLICITUD</span>");
            $("#div_1_BusquedaReciboColateralBSRC_Sis").fadeIn();
            $("#div_2_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_3_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_4_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_5_BusquedaReciboColateralBSRC_Sis").hide();
            $("#txt_numSolicitudBSRC_Sis").focus();            
            $(".class_div2BSRC_Sis").val("");
            $(".class_div3BSRC_Sis").val("");
            $(".class_div4BSRC_Sis").val("");
            $(".class_div5BSRC_Sis").val("");
        }
    });
    $("#rbtNumInscripcionBSRC_Sis").click(function(){
        if($("#rbtNumInscripcionBSRC_Sis").is(":checked")){
            $("#mensajeBusquedaReciboColateralBSRC_Sis").html("<span class='lbinfo'>INGRESE SUMINISTRO</span>");
            $("#div_1_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_2_BusquedaReciboColateralBSRC_Sis").fadeIn();
            $("#div_3_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_4_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_5_BusquedaReciboColateralBSRC_Sis").hide();
            $("#txt_numInscripcionBSRC_Sis").focus();            
            $(".class_div1BSRC_Sis").val("");
            $(".class_div3BSRC_Sis").val("");
            $(".class_div4BSRC_Sis").val("");
            $(".class_div5BSRC_Sis").val("");
        }
    });
    $("#rbtDocumentoBSRC_Sis").click(function(){
        if($("#rbtDocumentoBSRC_Sis").is(":checked")){
            $("#mensajeBusquedaReciboColateralBSRC_Sis").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DOCUMENTO</span>");
            $("#div_1_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_2_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_3_BusquedaReciboColateralBSRC_Sis").fadeIn();
            $("#div_4_BusquedaReciboColateralBSRC_Sis").hide();            
            $("#div_5_BusquedaReciboColateralBSRC_Sis").hide();            
            $("#txt_TipoDocumentoBSRC_Sis").focus();
            $(".class_div1BSRC_Sis").val("");
            $(".class_div2BSRC_Sis").val("");
            $(".class_div4BSRC_Sis").val("");
            $(".class_div5BSRC_Sis").val("");
        }
    });
    $("#rbtApellNombBSRC_Sis").click(function(){
        if($("#rbtApellNombBSRC_Sis").is(":checked")){
            $("#mensajeBusquedaReciboColateralBSRC_Sis").html("<span class='lbinfo'>INGRESE APELLIDOS Y NOMBRES. DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES</span>");
            $("#div_1_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_2_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_3_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_4_BusquedaReciboColateralBSRC_Sis").fadeIn();
            $("#div_5_BusquedaReciboColateralBSRC_Sis").hide();
            $("#txtNombreBSRC_Sis").focus();
            $(".class_div1BSRC_Sis").val("");
            $(".class_div2BSRC_Sis").val("");
            $(".class_div3BSRC_Sis").val(""); 
            $(".class_div5BSRC_Sis").val(""); 
        }
    });
    $("#rbtDireccBSRC_Sis").click(function(){
        if($("#rbtDireccBSRC_Sis").is(":checked")){
            $("#mensajeBusquedaReciboColateralBSRC_Sis").html("<span class='lbinfo'>INGRESE DIRECCI&Oacute;N. DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES</span>");
            $("#div_1_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_2_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_3_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_4_BusquedaReciboColateralBSRC_Sis").hide();
            $("#div_5_BusquedaReciboColateralBSRC_Sis").fadeIn();
            $("#txtDireccionBSRC_Sis").focus();
            $(".class_div1BSRC_Sis").val("");
            $(".class_div2BSRC_Sis").val("");
            $(".class_div3BSRC_Sis").val("");
            $(".class_div4BSRC_Sis").val("");
        }
    });
    
    $("#btn_buscarReciboColateralBSRC_Sis").click(function(){
        buscarReciboColateralBSRC_Sis();
    });
}

function iniciarBSRC_Sis(){
    $("#div_2_BusquedaReciboColateralBSRC_Sis").hide();
    $("#div_3_BusquedaReciboColateralBSRC_Sis").hide();
    $("#div_4_BusquedaReciboColateralBSRC_Sis").hide();    
    $("#div_5_BusquedaReciboColateralBSRC_Sis").hide();    
}

function limpiarDatosBSRC_Sis(){
    $("#txtHSerieRecColBSRC_Sis").val("");
    $("#txtHNumeroRecColBSRC_Sis").val("");
    $("#txtHVerificacionRecColBSRC_Sis").val("");
    $("#txtHIdInputSelBSRC_Sis").val("");
    $("#txtHIdBtnBSRC_Sis").val("");
    $("#txtHIdSigBSRC_Sis").val("");
    $("#txtHIdUltimoCheckBSRC_Sis").val($("input[name=miRadiotipoBSRC_Sis]:checked").attr("id"));
//    $("#listaRecibosColateralesBSRC_Sis").clearGridData();    
}

function buscarReciboColateralBSRC_Sis(){
    var tipo_busq=0;
    var compPredio_BSRC_Sis;
    if($("#rbtNumSolicitudBSRC_Sis").is(":checked")){
        compPredio_BSRC_Sis = [{
            id:"#txt_numSolicitudBSRC_Sis" , 
            descripcion : "NUM_SOLICITUD"
        }];
        tipo_busq=TIPO_BUSQUEDA.NUM_SOLICITUD;
    }else
    if($("#rbtNumInscripcionBSRC_Sis").is(":checked")){
        compPredio_BSRC_Sis = [{
            id:"#txt_numInscripcionBSRC_Sis" , 
            descripcion : "NUM_INSCRIPCI\xD3N"
        }];
        tipo_busq=TIPO_BUSQUEDA.INCRIPCION;
    }else
    if($("#rbtDocumentoBSRC_Sis").is(":checked")){
        compPredio_BSRC_Sis = [
        {
            id:"#txt_TipoDocumentoBSRC_Sis" ,
            descripcion : "TIPO_DOCUMENTO"
        },
        {
            id:"#txt_NumeroDocumentoBSRC_Sis" ,
            descripcion : "N&Uacute;MERO_DOCUMENTO"
        }
        ];            
        tipo_busq=TIPO_BUSQUEDA.NUM_DOCUMENTO;
    }else
    if($("#rbtApellNombBSRC_Sis").is(":checked")){
        compPredio_BSRC_Sis = [
        {
            id:"#txtNombreBSRC_Sis" ,
            descripcion : "APELLIDOS_NOMBRES"
        }
        ];            
        tipo_busq=TIPO_BUSQUEDA.APELLIDOS_NOMBRES;
    }else
    if($("#rbtDireccBSRC_Sis").is(":checked")){
        compPredio_BSRC_Sis = [
        {
            id:"#txtDireccionBSRC_Sis" ,
            descripcion : "DIRECCION"
        }];
        tipo_busq=TIPO_BUSQUEDA.DIRECCION;
    }

    var mensaje = evaluarCamposVacios(compPredio_BSRC_Sis,null,null,true);
    if($.trim(mensaje).length!=0){
        $("#mensajeBusquedaReciboColateralBSRC_Sis").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }else{
        if(tipo_busq==TIPO_BUSQUEDA.APELLIDOS_NOMBRES && $.trim($("#txtNombreBSRC_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ){
            setMensaje("#mensajeBusquedaReciboColateralBSRC_Sis", "EL PAR\xc1METRO DE B\xdaSQUEDA DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
            $('#txtNombreBSRC_Sis').focus();
        }else if(tipo_busq==TIPO_BUSQUEDA.DIRECCION && $.trim($("#txtDireccionBSRC_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ){
            setMensaje("#mensajeBusquedaReciboColateralBSRC_Sis", "EL PAR\xc1METRO DE B\xdaSQUEDA DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
            $("#txtDireccionBSRC_Sis").focus();
        }else{
            var data={
                numSolicitud:$("#txt_numSolicitudBSRC_Sis").val()==''?"0":$.trim($("#txt_numSolicitudBSRC_Sis").val()),                
                numInscripcion:$("#txt_numInscripcionBSRC_Sis").val()==''?"0":$.trim($("#txt_numInscripcionBSRC_Sis").val()),                
                tipoDocumento: $.trim($("#txt_TipoDocumentoBSRC_Sis").val()),
                numeroDocumento: $.trim($("#txt_NumeroDocumentoBSRC_Sis").val()),
                nombre:$.trim($("#txtNombreBSRC_Sis").val()),
                direccion:$.trim($("#txtDireccionBSRC_Sis").val()),                
                anulados:$("#chkAnuladoBSRC_Sis").is(":checked"),
                tipo_busq:tipo_busq
            }
            ajaxGeneral("buscarReciboColateralBusquedaAvanzada.htm",data, function(){
                $("#btn_buscarReciboColateralBSRC_Sis").blur();
                $("#mensajeBusquedaReciboColateralBSRC_Sis").html("<span class='lbinfo2'>BUSCANDO DATOS...</span>");
                $("#btn_buscarReciboColateralBSRC_Sis").button("option","disabled",true);
                $("#listaRecibosColateralesBSRC_Sis").clearGridData();
            },function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    var data = JSON.parse(datat);
                    var isMax = data.isMax;
                    var listaT = data.lista;
                    var msj="";
                    if(eval(isMax)){
                        msj = ". EN LA TABLA SOLO SE MUESTRAN LOS 100 PRIMEROS, IMPRIMA EL REPORTE PARA "
                        + "OBTENER EL TOTAL DE RECIBOS COLATERALES</span>";
                        $("#mensajeBusquedaReciboColateralBSRC_Sis").html(msg.split("</span>")[0]+""+msj);
                    }else{
                        $("#mensajeBusquedaReciboColateralBSRC_Sis").html(msg);
                    }      

                    $("#listaRecibosColateralesBSRC_Sis").jqGrid('setGridParam',{
                        data: listaT
                    });
                    $("#listaRecibosColateralesBSRC_Sis").trigger('reloadGrid');                       
                },function(msg){
                    $("#mensajeBusquedaReciboColateralBSRC_Sis").html(msg);                    
                },function(msg){
                    $("#mensajeBusquedaReciboColateralBSRC_Sis").html(msg);
                },null,null,null,false);
            }, function(){}, function(){
                $("#btn_buscarReciboColateralBSRC_Sis").button("option","disabled",false);
                $(compPredio_BSRC_Sis[0].id).focus();
            }, false); 
        }
    }
}