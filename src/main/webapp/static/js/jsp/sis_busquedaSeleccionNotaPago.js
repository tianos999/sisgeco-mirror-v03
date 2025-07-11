
/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_sis_busquedaSeleccionNotaPago(){
    crearComponentesBSNP_Sis();
    asignarEventosBSNP_Sis();
    iniciarBSNP_Sis();
}

function cargarTablaSuministrosBSNP_Sis(datar){
    $("#id_tabla_NotaPagoBSNP_Sis").html("<table id='listaNotasPagoBSNP_Sis'></table><div id='plistaNotasPagoBSNP_Sis'></div>");
    jQuery("#listaNotasPagoBSNP_Sis").jqGrid({        
        colNames:['IdCorrNotPag','Nota', 'Serie','Codigo','Verificacion','Cliente','Direccion','Total','Fecha de Emision','Fecha de Venc.'],
        colModel:[
        {
            name:'idCorrNotPag',
            index:'idCorrNotPag',
            width:1,
            sorttype:"int",
            align:'center',
            hidden:true
        },
        {
            name:'codigoNota',
            index:'codigoNota',
            width:100,
            sorttype:"int",
            align:'center'            
        },
        {
            name:'notaSerie',
            index:'notaSerie',
            width:0,
            sorttype:"int",
            hidden:true
        },
        {
            name:'notaCodigo',
            index:'notaCodigo',
            width:0,
            sorttype:"int",
            hidden:true
        }, 
        {
            name:'notaVerificacion',
            index:'notaVerificacion',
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
            name:'totalNota', 
            index:'totalNota', 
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
        pager: "#plistaNotasPagoBSNP_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false, 
        sortname: 'idCorrNotPag',
        caption: "Tabla Notas de Pago",
        shrinkToFit:false,
        ondblClickRow:function(rowid, iRow, iCol, e){           
            $($("#txtHSerieNotPagBSNP_Sis").val()).val($("#listaNotasPagoBSNP_Sis").getCell(iRow,2));
            $($("#txtHNumeroNotPagBSNP_Sis").val()).val($("#listaNotasPagoBSNP_Sis").getCell(iRow,3));
            $($("#txtHVerificacionNotPagBSNP_Sis").val()).val($("#listaNotasPagoBSNP_Sis").getCell(iRow,4));                        
            if($("#txtHIdBtnBSNP_Sis").val().length!==0){
                $($("#txtHIdBtnBSNP_Sis").val()).click();
            }            
            if($("#txtHIdSigBSNP_Sis").val().length!==0){
                $($("#txtHIdSigBSNP_Sis").val()).focus();
            }            
            $("#dialogo-seleccionNotaPago").dialog("close");
            limpiarDatosBSNP_Sis();
        }
        
    });
    $.addBtnImprimir("#listaNotasPagoBSNP_Sis");
}

function crearComponentesBSNP_Sis(){
    $("#btn_buscarNotaPagoBSNP_Sis").button();
    estilizaBoton("#btn_buscarNotaPagoBSNP_Sis", BTN.BUSCAR);    
    
    cargaDataAutoComp(getListaTipoDocumentoBSNP_Sis(), "#txt_TipoDocumentoBSNP_Sis", "#txt_TipoDocumentoDescBSNP_Sis", "#txt_NumeroDocumentoBSNP_Sis", function(){
        setMaxLengthToTextNumDoc("#txt_TipoDocumentoBSNP_Sis","#txt_NumeroDocumentoBSNP_Sis");
    }, 1, '3007');
    
    cargarTablaSuministrosBSNP_Sis();
}

function asignarEventosBSNP_Sis(){
    saltoSiguiente("#txt_numSolicitudBSNP_Sis", "#btn_buscarNotaPagoBSNP_Sis",'num');
    saltoSiguiente("#txt_numInscripcionBSNP_Sis", "#btn_buscarNotaPagoBSNP_Sis",'num');
    saltoSiguiente("#txt_TipoDocumentoBSNP_Sis", "#txt_NumeroDocumentoBSNP_Sis");
    saltoSiguiente("#txt_NumeroDocumentoBSNP_Sis", "#btn_buscarNotaPagoBSNP_Sis");
    saltoSiguiente("#txtNombreBSNP_Sis", "#btn_buscarNotaPagoBSNP_Sis");
    saltoSiguiente("#txtDireccionBSNP_Sis", "#btn_buscarNotaPagoBSNP_Sis");
    
    $("#rbtNumSolicitudBSNP_Sis").click(function(){
        if($("#rbtNumSolicitudBSNP_Sis").is(":checked")){
            $("#mensajeBusquedaNotaPagoBSNP_Sis").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE SOLICITUD</span>");
            $("#div_1_BusquedaNotaPagoBSNP_Sis").fadeIn();
            $("#div_2_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_3_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_4_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_5_BusquedaNotaPagoBSNP_Sis").hide();
            $("#txt_numSolicitudBSNP_Sis").focus();
            $(".class_div2BSNP_Sis").val("");
            $(".class_div3BSNP_Sis").val("");
            $(".class_div4BSNP_Sis").val("");
            $(".class_div5BSNP_Sis").val("");
        }
    });
    $("#rbtNumInscripcionBSNP_Sis").click(function(){
        if($("#rbtNumInscripcionBSNP_Sis").is(":checked")){
            $("#mensajeBusquedaNotaPagoBSNP_Sis").html("<span class='lbinfo'>INGRESE N&Uacute;MERO INSCRIPCI&Oacute;N</span>");
            $("#div_1_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_2_BusquedaNotaPagoBSNP_Sis").fadeIn();
            $("#div_3_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_4_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_5_BusquedaNotaPagoBSNP_Sis").hide();
            $("#txt_numInscripcionBSNP_Sis").focus();            
            $(".class_div1BSNP_Sis").val("");
            $(".class_div3BSNP_Sis").val("");
            $(".class_div4BSNP_Sis").val("");
            $(".class_div5BSNP_Sis").val("");
        }
    });
    $("#rbtDocumentoBSNP_Sis").click(function(){
        if($("#rbtDocumentoBSNP_Sis").is(":checked")){
            $("#mensajeBusquedaNotaPagoBSNP_Sis").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DOCUMENTO</span>");
            $("#div_1_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_2_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_3_BusquedaNotaPagoBSNP_Sis").fadeIn();
            $("#div_4_BusquedaNotaPagoBSNP_Sis").hide();            
            $("#div_5_BusquedaNotaPagoBSNP_Sis").hide();            
            $("#txt_TipoDocumentoBSNP_Sis").focus();
            $(".class_div1BSNP_Sis").val("");
            $(".class_div2BSNP_Sis").val("");
            $(".class_div4BSNP_Sis").val("");
            $(".class_div5BSNP_Sis").val("");
        }
    });
    $("#rbtApellNombBSNP_Sis").click(function(){
        if($("#rbtApellNombBSNP_Sis").is(":checked")){
            $("#mensajeBusquedaNotaPagoBSNP_Sis").html("<span class='lbinfo'>INGRESE APELLIDOS Y NOMBRES. DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES</span>");
            $("#div_1_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_2_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_3_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_4_BusquedaNotaPagoBSNP_Sis").fadeIn();
            $("#div_5_BusquedaNotaPagoBSNP_Sis").hide();
            $("#txtNombreBSNP_Sis").focus();
            $(".class_div1BSNP_Sis").val("");
            $(".class_div2BSNP_Sis").val("");
            $(".class_div3BSNP_Sis").val(""); 
            $(".class_div5BSNP_Sis").val(""); 
        }
    });
    $("#rbtDireccBSNP_Sis").click(function(){
        if($("#rbtDireccBSNP_Sis").is(":checked")){
            $("#mensajeBusquedaNotaPagoBSNP_Sis").html("<span class='lbinfo'>INGRESE DIRECCI&Oacute;N. DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES</span>");
            $("#div_1_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_2_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_3_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_4_BusquedaNotaPagoBSNP_Sis").hide();
            $("#div_5_BusquedaNotaPagoBSNP_Sis").fadeIn();
            $("#txtDireccionBSNP_Sis").focus();
            $(".class_div1BSNP_Sis").val("");
            $(".class_div2BSNP_Sis").val("");
            $(".class_div3BSNP_Sis").val("");
            $(".class_div4BSNP_Sis").val("");
        }
    });
    
    $("#btn_buscarNotaPagoBSNP_Sis").click(function(){
        buscarNotaPagoBSNP_Sis();
    });
}

function iniciarBSNP_Sis(){
    $("#div_2_BusquedaNotaPagoBSNP_Sis").hide();
    $("#div_3_BusquedaNotaPagoBSNP_Sis").hide();
    $("#div_4_BusquedaNotaPagoBSNP_Sis").hide();
    $("#div_5_BusquedaNotaPagoBSNP_Sis").hide();    
}

function limpiarDatosBSNP_Sis(){
    $("#txtHIdInputSelBSNP_Sis").val("");
    $("#txtHSerieNotPagBSNP_Sis").val("");
    $("#txtHNumeroNotPagBSNP_Sis").val("");
    $("#txtHVerificacionNotPagBSNP_Sis").val("");
    $("#txtHIdBtnBSNP_Sis").val("");
    $("#txtHIdSigBSNP_Sis").val("");
    $("#txtHIdUltimoCheckBSNP_Sis").val($("input[name=miRadiotipoBSNP_Sis]:checked").attr("id"));
//    $("#listaNotasPagoBSNP_Sis").clearGridData();    
}

function buscarNotaPagoBSNP_Sis(){
    var tipo_busq=0;
    var compPredio_BSNP_Sis;
    if($("#rbtNumSolicitudBSNP_Sis").is(":checked")){
        compPredio_BSNP_Sis = [{
            id:"#txt_numSolicitudBSNP_Sis" , 
            descripcion : "NUM_SOLICITUD"
        }];
        tipo_busq=TIPO_BUSQUEDA.NUM_SOLICITUD;  
    }else
    if($("#rbtNumInscripcionBSNP_Sis").is(":checked")){
        compPredio_BSNP_Sis = [{
            id:"#txt_numInscripcionBSNP_Sis" , 
            descripcion : "NUM_INSCRIPCI\xD3N"
        }];
        tipo_busq=TIPO_BUSQUEDA.INCRIPCION;  
    }else
    if($("#rbtDocumentoBSNP_Sis").is(":checked")){
        compPredio_BSNP_Sis = [
        {
            id:"#txt_TipoDocumentoBSNP_Sis" ,
            descripcion : "TIPO_DOCUMENTO"
        },
        {
            id:"#txt_NumeroDocumentoBSNP_Sis" ,
            descripcion : "N&Uacute;MERO_DOCUMENTO"
        }
        ];            
        tipo_busq=TIPO_BUSQUEDA.NUM_DOCUMENTO;
    }else
    if($("#rbtApellNombBSNP_Sis").is(":checked")){
        compPredio_BSNP_Sis = [
        {
            id:"#txtNombreBSNP_Sis" ,
            descripcion : "APELLIDOS_NOMBRES"
        }
        ];            
        tipo_busq=TIPO_BUSQUEDA.APELLIDOS_NOMBRES;
    }else
    if($("#rbtDireccBSNP_Sis").is(":checked")){
        compPredio_BSNP_Sis = [
        {
            id:"#txtDireccionBSNP_Sis" ,
            descripcion : "DIRECCION"
        }];
        tipo_busq=TIPO_BUSQUEDA.DIRECCION;
    }

    var mensaje = evaluarCamposVacios(compPredio_BSNP_Sis,null,null,true);
    if($.trim(mensaje).length!=0){
        $("#mensajeBusquedaNotaPagoBSNP_Sis").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }else{
        if(tipo_busq==TIPO_BUSQUEDA.APELLIDOS_NOMBRES && $.trim($("#txtNombreBSNP_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ){
            setMensaje("#mensajeBusquedaNotaPagoBSNP_Sis", "EL PAR\xc1METRO DE B\xdaSQUEDA DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
            $('#txtNombreBSNP_Sis').focus();
        }else if(tipo_busq==TIPO_BUSQUEDA.DIRECCION && $.trim($("#txtDireccionBSNP_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ){
            setMensaje("#mensajeBusquedaNotaPagoBSNP_Sis", "EL PAR\xc1METRO DE B\xdaSQUEDA DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
            $("#txtDireccionBSNP_Sis").focus();
        }else{
            var data={
                numSolicitud:$("#txt_numSolicitudBSNP_Sis").val()==''?"-1":$.trim($("#txt_numSolicitudBSNP_Sis").val()),                
                numInscripcion:$("#txt_numInscripcionBSNP_Sis").val()==''?"0":$.trim($("#txt_numInscripcionBSNP_Sis").val()),                
                tipoDocumento: $.trim($("#txt_TipoDocumentoBSNP_Sis").val()),
                numeroDocumento: $.trim($("#txt_NumeroDocumentoBSNP_Sis").val()),
                nombre:$.trim($("#txtNombreBSNP_Sis").val()),
                direccion:$.trim($("#txtDireccionBSNP_Sis").val()),                
                anulados:$("#chkAnuladoBSNP_Sis").is(":checked"),
                tipo_busq:tipo_busq
            }
            ajaxGeneral("buscarNotaPagoBusquedaAvanzada.htm",data, function(){
                $("#btn_buscarNotaPagoBSNP_Sis").blur();
                $("#mensajeBusquedaNotaPagoBSNP_Sis").html("<span class='lbinfo2'>BUSCANDO DATOS...</span>");
                $("#btn_buscarNotaPagoBSNP_Sis").button("option","disabled",true);
                $("#listaNotasPagoBSNP_Sis").clearGridData();
            },function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    var data = JSON.parse(datat);
                    var isMax = data.isMax;
                    var listaT = data.lista;
                    var msj="";
                    if(eval(isMax)){
                        msj = ". EN LA TABLA SOLO SE MUESTRAN LOS 100 PRIMEROS, IMPRIMA EL REPORTE PARA "
                        + "OBTENER EL TOTAL DE NOTAS</span>";
                        $("#mensajeBusquedaNotaPagoBSNP_Sis").html(msg.split("</span>")[0]+""+msj);
                    }else{
                        $("#mensajeBusquedaNotaPagoBSNP_Sis").html(msg);
                    }     
                    $("#listaNotasPagoBSNP_Sis").jqGrid('setGridParam',{
                        data: listaT
                    });
                    $("#listaNotasPagoBSNP_Sis").trigger('reloadGrid');                       
                },function(msg){
                    $("#mensajeBusquedaNotaPagoBSNP_Sis").html(msg);                    
                },function(msg){
                    $("#mensajeBusquedaNotaPagoBSNP_Sis").html(msg);
                },null,null,null,false);
            }, function(){}, function(){
                $("#btn_buscarNotaPagoBSNP_Sis").button("option","disabled",false);
                $(compPredio_BSNP_Sis[0].id).focus();
            }, false); 
        }
    }
}