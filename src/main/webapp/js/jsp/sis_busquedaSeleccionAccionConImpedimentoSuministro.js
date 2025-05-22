function inicializar_sis_busquedaSeleccionAccionConImpedimentoSuministro(listaTipoDocumentoCliente){
    $("#rbtNumInscripcionBSAIS_Sis").click(function(){
        if($("#rbtNumInscripcionBSAIS_Sis").is(":checked")){
            $("#mensajeBusquedaSuministroBSAIS_Sis").html("<span class='lbinfo'>INGRESE SUMINISTRO</span>");
            $("#div_1_BusquedaSuministroBSAIS_Sis").fadeIn();
            $("#div_3_BusquedaSuministroBSAIS_Sis").hide();
            $("#div_4_BusquedaSuministroBSAIS_Sis").hide();
            $("#txt_numInscripcionBSAIS_Sis").focus();
            $(".class_div3BSAIS_Sis").val("");
            $(".class_div4BSAIS_Sis").val("");
//            cargarTablaSuministrosBSAIS_Sis();
        }
    });
    $("#rbtDireccBSAIS_Sis").click(function(){
        if($("#rbtDireccBSAIS_Sis").is(":checked")){
            $("#mensajeBusquedaSuministroBSAIS_Sis").html("<span class='lbinfo'>INGRESE NOMBRE. DEBEN TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES</span>");
            $("#div_1_BusquedaSuministroBSAIS_Sis").hide();
            $("#div_3_BusquedaSuministroBSAIS_Sis").fadeIn();
            $("#div_4_BusquedaSuministroBSAIS_Sis").hide();
            $("#txtNombreBSAIS_Sis").focus();
//            cargarTablaSuministrosBSAIS_Sis();
            $(".class_div1BSAIS_Sis").val("");
            $(".class_div4BSAIS_Sis").val("");
        }
    });
    $("#rbtDocumentoBSAIS_Sis").click(function(){
        if($("#rbtDocumentoBSAIS_Sis").is(":checked")){
            $("#mensajeBusquedaSuministroBSAIS_Sis").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DOCUMENTO</span>");
            $("#div_1_BusquedaSuministroBSAIS_Sis").hide();
            $("#div_3_BusquedaSuministroBSAIS_Sis").hide();
            $("#div_4_BusquedaSuministroBSAIS_Sis").fadeIn();
            $("#txt_TipoDocumentoBSAIS_Sis").focus();
//            cargarTablaSuministrosBSAIS_Sis();
            $(".class_div1BSAIS_Sis").val("");
            $(".class_div3BSAIS_Sis").val("");
        //            verificarTipoDocCliente(data.idTipoDocumento,"#txtDocReprISS_Mac",".trPersonaReprISS_Mac",".trInstitucionSoliISS_Mac");
        }
    });
  
    $("#btn_buscarSuministroBSAIS_Sis").click(function(){
        var tipo_busq=0;
        var compPredio_BSAIS_Sis;
        if($("#rbtNumInscripcionBSAIS_Sis").is(":checked")){
            compPredio_BSAIS_Sis = [{
                id:"#txt_numInscripcionBSAIS_Sis" , 
                descripcion : "SUMINISTRO"
            }];
            tipo_busq=TIPO_BUSQUEDA.INCRIPCION;  
        }else
        if($("#rbtDireccBSAIS_Sis").is(":checked")){
            if($.trim($("#txtNombreBSAIS_Sis").val()).length==0 ){
                compPredio_BSAIS_Sis = [
                {
                    id:"#txtNombreBSAIS_Sis" ,
                    descripcion : "INGRESE_AL_MENOS_UN_PARAMETRO_DE_BUSQUEDA"
                }];
            }
            tipo_busq=TIPO_BUSQUEDA.NOMBRE_DIRECCION;
        }else
        if($("#rbtDocumentoBSAIS_Sis").is(":checked")){
            compPredio_BSAIS_Sis = [
            {
                id:"#txt_TipoDocumentoBSAIS_Sis" ,
                descripcion : "TIPO_DOCUMENTO"
            },
            {
                id:"#txt_NumeroDocumentoBSAIS_Sis" ,
                descripcion : "N&Uacute;MERO_DOCUMENTO"
            }
            ];
            tipo_busq=TIPO_BUSQUEDA.NUM_DOCUMENTO;
        }
        var mensaje = evaluarCamposVacios(compPredio_BSAIS_Sis,null,null,true);
        if($.trim(mensaje).length!=0){
            $("#mensajeBusquedaSuministroBSAIS_Sis").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            if(tipo_busq==TIPO_BUSQUEDA.NOMBRE_DIRECCION){
                compPredio_BSAIS_Sis = [//Para evitar un valor nulo en la funcionComplete del ajaxGeneral
                {
                    id:"#txtNombreBSAIS_Sis" ,
                    descripcion : "INGRESE_AL_MENOS_UN_PARAMETRO_DE_BUSQUEDA"
                }];
                if($.trim($("#txtNombreBSAIS_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ && $.trim($("#txtDireccionBSAIS_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ){
                    setMensaje("#mensajeBusquedaSuministroBSAIS_Sis", "EL(LOS) PAR\xc1METRO(S) DE B\xdaSQUEDA DEBEN TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
                    ($.trim($("#txtNombreBSAIS_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ && $.trim($("#txtNombreBSAIS_Sis").val()).length>0)?$('#txtNombreBSAIS_Sis').focus():$("#txtDireccionBSAIS_Sis").focus();
                    return;
                }
            }//else{
                var data={
                    numInscripcion:$("#txt_numInscripcionBSAIS_Sis").val()==''?"0":$.trim($("#txt_numInscripcionBSAIS_Sis").val()),
                    nombreUsuarioSuministro:$.trim($("#txtNombreBSAIS_Sis").val()),
                    tipoDocumento: $.trim($("#txt_TipoDocumentoBSAIS_Sis").val()),
                    numeroDocumento: $.trim($("#txt_NumeroDocumentoBSAIS_Sis").val()),
                    anulados:$("#chkAnuladoBSAIS_Sis").prop("checked"),
                    tipo_busq:tipo_busq
                };
                ajaxGeneral("buscarAccionesConImpedimentoSuministro.htm",data, function(){
                    $("#btn_buscarSuministroBSAIS_Sis").blur();
                    $("#mensajeBusquedaSuministroBSAIS_Sis").html("<span class='lbinfo2'>BUSCANDO DATOS...</span>");
                    $("#btn_buscarSuministroBSAIS_Sis").button("option","disabled",true);
                    $("#listSuministrosBSAIS_Sis").clearGridData();
                },function(datar){
                    ejecutarSuccessDefault(datar,function(msg,datat){
                        var data = JSON.parse(datat);
                        var isMax = data.isMax;
                        var listaT = data.lista;
                        var msj="";
                        if(eval(isMax)){
                            msj = ". EN LA TABLA SOLO SE MUESTRAN LOS 100 PRIMEROS, IMPRIMA EL REPORTE PARA "
                            + "OBTENER EL TOTAL DE SUMINISTROS</span>";
                            $("#mensajeBusquedaSuministroBSAIS_Sis").html(msg.split("</span>")[0]+""+msj);
                        //$("#btnImprimirReporteCSCC_Cat").button("option","disabled",false);
                        }else{
                            $("#mensajeBusquedaSuministroBSAIS_Sis").html(msg);
                        }

                        for(var i in listaT){
                            if(listaT[i].habilitado){
                                listaT[i].habilitado = "ACTIVO";
                            }else{
                                listaT[i].habilitado = "ANULADO";
                            }
                        }
                        $("#listSuministrosBSAIS_Sis").jqGrid('setGridParam',{
                            data: listaT
                        });
                        $("#listSuministrosBSAIS_Sis").trigger('reloadGrid');
                    },function(msg){
                        $("#mensajeBusquedaSuministroBSAIS_Sis").html(msg);
                    },function(msg){
                        $("#mensajeBusquedaSuministroBSAIS_Sis").html(msg);
                    },null,null,null,false);
                }, function(){}, function(){
                    $("#btn_buscarSuministroBSAIS_Sis").button("option","disabled",false);
                    $(compPredio_BSAIS_Sis[0].id).focus();
                }, false);
            //}
        }
          
    });
    cargaDataAutoComp(listaTipoDocumentoCliente, "#txt_TipoDocumentoBSAIS_Sis", "#txt_TipoDocumentoDescBSAIS_Sis", "#txt_NumeroDocumentoBSAIS_Sis", function(){
        setMaxLengthToTextNumDoc("#txt_TipoDocumentoBSAIS_Sis","#txt_NumeroDocumentoBSAIS_Sis");
    }, 1, '3007');
}
function cargarTablaSuministrosBSAIS_Sis(datar){
    $("#id_tabla_SuministrosBSAIS_Sis").html("<table id='listSuministrosBSAIS_Sis'></table><div id='plistSuministrosBSAIS_Sis'></div>");
    jQuery("#listSuministrosBSAIS_Sis").jqGrid({
        colNames:['Id. Acci\xF3n','Suministro','Cliente', 'Direcci\xF3n','Tipo Acci\xF3n','Tipo Impedimento','Fecha Registro','Fecha Impedimento','Estado'],
        colModel:[
        {
            name:'idAccion',
            index:'idAccion',
            width:70,
            sorttype:"int",
            align:'center'
        },{
            name:'num_inscripcion',
            index:'num_inscripcion',
            width:70,
            sorttype:"int",
            align:'center'
        },

        {
            name:'nombre', 
            index:'nombre', 
            width:180, 
            align:'left'
        },

        {
            name:'direccion', 
            index:'direccion', 
            width:180, 
            align:'left'
        },
        {
            name:'descripcionTipoAccion', 
            index:'descripcionTipoAccion', 
            width:180, 
            align:'left'
        },{
            name:'descripcionTipoImpedimento', 
            index:'descripcionTipoImpedimento', 
            width:180, 
            align:'left'
        },
        {
            name:'fechaRegistro',
            index:'fechaRegistro',
            width:70,
            align:'center'
        },
        {
            name:'fechaEjecucion',
            index:'fechaEjecucion',
            width:70,
            align:'center'
        },{
            name:'habilitado', 
            index:'habilitado', 
            width:2, 
            align:'center', 
            hidden:true
        }
        ],
        data:datar,
        datatype: "local",
        width:650,
        height: '140px',
        rowNum: 10,
        rowList: [10],
        pager: "#plistSuministrosBSAIS_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false,
        caption: "Tabla Acciones",
        shrinkToFit:false,
        ondblClickRow:function(rowid, iRow, iCol, e){
            $($("#txtHIdInputSelBSAIS_Sis").val()).val($("#listSuministrosBSAIS_Sis").getCell(iRow,0));
            if($("#txtHIdBtnBSAIS_Sis").val().length!==0){
                $($("#txtHIdBtnBSAIS_Sis").val()).click();
            }
            if($("#txtHIdSigBSAIS_Sis").val().length!==0){
                $($("#txtHIdSigBSAIS_Sis").val()).focus();
            }
            $("#dialogo-seleccionAccionConImpedimetoSuministro").dialog("close");
            limpiarDatosBSAIS_Sis();
        }
    });
    $.addBtnImprimir("#listSuministrosBSAIS_Sis");
}
function after_ready_sis_busquedaSeleccionSuministroBSAIS_Sis(){
    $("#div_3_BusquedaSuministroBSAIS_Sis").hide();
    $("#div_4_BusquedaSuministroBSAIS_Sis").hide();

    saltoSiguiente("#txt_numInscripcionBSAIS_Sis", "#btn_buscarSuministroBSAIS_Sis",'num');
    saltoSiguiente("#txtNombreBSAIS_Sis", "#btn_buscarSuministroBSAIS_Sis");
    saltoSiguiente("#txt_TipoDocumentoBSAIS_Sis", "#txt_NumeroDocumentoBSAIS_Sis");
    saltoSiguiente("#txt_NumeroDocumentoBSAIS_Sis", "#btn_buscarSuministroBSAIS_Sis");
    $("#btn_buscarSuministroBSAIS_Sis").button();
    estilizaBoton("#btn_buscarSuministroBSAIS_Sis", BTN.BUSCAR);
    $("#txt_numInscripcionBSAIS_Sis").keypress(function(e){
        if((e.which || e.keyCode)== 27){
            $("#dialogo-seleccionAccionConImpedimetoSuministro").dialog("close");
            $($("#txtHIdInputSelBSAIS_Sis").val()).focus();
        }
    });

    cargarTablaSuministrosBSAIS_Sis();
}
function limpiarDatosBSAIS_Sis(){
    $("#txtHIdInputSelBSAIS_Sis").val("");
    $("#txtHIdSigBSAIS_Sis").val("");
    $("#txtHIdBtnSigBSAIS_Sis").val("");
    $("#txtHIdUltimoCheckBSAIS_Sis").val($("input[name=miRadiotipoBSAIS_Sis]:checked").attr("id"));
    $("#listSuministrosBSAIS_Sis").clearGridData();
}