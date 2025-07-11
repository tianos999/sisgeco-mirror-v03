function inicializar_sis_busquedaSeleccionConvenio(listaProvinciasBSConv_Sis,usuarioProvincia, usuarioDistrito,listaTipoDocumentoCliente){
    $("#rbtNumInscripcionBSConv_Sis").click(function(){
        if($("#rbtNumInscripcionBSConv_Sis").is(":checked")){
            $("#mensajeBusquedaSuministroBSConv_Sis").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N</span>");
            $("#div_1_BusquedaSuministroBSConv_Sis").fadeIn();            
            $("#div_3_BusquedaSuministroBSConv_Sis").hide();
            $("#div_4_BusquedaSuministroBSConv_Sis").hide();            
            $("#txt_numInscripcionBSConv_Sis").focus();            
            $(".class_div2BSConv_Sis").val("");
            $(".class_div3BSConv_Sis").val("");
            $(".class_div4BSConv_Sis").val("");
            cargarTablaSuministrosBSConv_Sis();
        }
    });
    
    $("#rbtDireccBSConv_Sis").click(function(){
        if($("#rbtDireccBSConv_Sis").is(":checked")){
            $("#mensajeBusquedaSuministroBSConv_Sis").html("<span class='lbinfo'>INGRESE NOMBRE Y/O DIRECCI&Oacute;N. DEBEN TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES</span>");
            $("#div_1_BusquedaSuministroBSConv_Sis").hide();            
            $("#div_3_BusquedaSuministroBSConv_Sis").fadeIn();
            $("#div_4_BusquedaSuministroBSConv_Sis").hide();            
            $("#txtNombreBSConv_Sis").focus();
            cargarTablaSuministrosBSConv_Sis();
            $(".class_div1BSConv_Sis").val("");
            $(".class_div2BSConv_Sis").val("");
            $(".class_div4BSConv_Sis").val("");
            $(".class_div5BSConv_Sis").val(""); 
        }
    });
    $("#rbtDocumentoBSConv_Sis").click(function(){
        if($("#rbtDocumentoBSConv_Sis").is(":checked")){
            $("#mensajeBusquedaSuministroBSConv_Sis").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DOCUMENTO</span>");
            $("#div_1_BusquedaSuministroBSConv_Sis").hide();            
            $("#div_3_BusquedaSuministroBSConv_Sis").hide();
            $("#div_4_BusquedaSuministroBSConv_Sis").fadeIn();            
            $("#txt_TipoDocumentoBSConv_Sis").focus();
            cargarTablaSuministrosBSConv_Sis();
            $(".class_div1BSConv_Sis").val("");
            $(".class_div2BSConv_Sis").val("");
            $(".class_div3BSConv_Sis").val("");
            $(".class_div5BSConv_Sis").val(""); 
        //            verificarTipoDocCliente(data.idTipoDocumento,"#txtDocReprISS_Mac",".trPersonaReprISS_Mac",".trInstitucionSoliISS_Mac");
        }
    });
    
  
    $("#btn_buscarSuministroBSConv_Sis").click(function(){
        var tipo_busq=0;
        var compPredio_BSConv_Sis;
        if($("#rbtNumInscripcionBSConv_Sis").is(":checked")){
            compPredio_BSConv_Sis = [{
                id:"#txt_numInscripcionBSConv_Sis" , 
                descripcion : "NUM_INSCRIPCION"
            }];
            tipo_busq=1;  
        }
        
        if($("#rbtDireccBSConv_Sis").is(":checked")){
            if($.trim($("#txtNombreBSConv_Sis").val()).length==0 && $.trim($("#txtDireccionBSConv_Sis").val()).length==0){
                compPredio_BSConv_Sis = [
                {
                    id:"#txtNombreBSConv_Sis" ,
                    descripcion : "INGRESE_AL_MENOS_UN_PARAMETRO_DE_BUSQUEDA"
                }];
            }            
            tipo_busq=3;
        }
        
        if($("#rbtDocumentoBSConv_Sis").is(":checked")){
            compPredio_BSConv_Sis = [
            {
                id:"#txt_TipoDocumentoBSConv_Sis" ,
                descripcion : "TIPO_DOCUMENTO"
            },
            {
                id:"#txt_NumeroDocumentoBSConv_Sis" ,
                descripcion : "N&Uacute;MERO_DOCUMENTO"
            }
            ];            
            tipo_busq=4;
        }
        
        
        var mensaje = evaluarCamposVacios(compPredio_BSConv_Sis,null,null,true);
        if($.trim(mensaje).length!=0){
            $("#mensajeBusquedaSuministroBSConv_Sis").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            if(tipo_busq==3){
                compPredio_BSConv_Sis = [//Para evitar un valor nulo en la funcionComplete del ajaxGeneral
                {
                    id:"#txtNombreBSConv_Sis" ,
                    descripcion : "INGRESE_AL_MENOS_UN_PARAMETRO_DE_BUSQUEDA"
                }];
                if(($.trim($("#txtNombreBSConv_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ && $.trim($("#txtDireccionBSConv_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ)){
                    setMensaje("#mensajeBusquedaSuministroBSConv_Sis", "EL(LOS) PAR\xc1METRO(S) DE B\xdaSQUEDA DEBEN TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,false);
                    ($.trim($("#txtNombreBSConv_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ && $.trim($("#txtNombreBSConv_Sis").val()).length>0)?$('#txtNombreBSConv_Sis').focus():$("#txtDireccionBSConv_Sis").focus();   
                    return;
                }                
            }//else{
                var data={
                    numInscripcion:$("#txt_numInscripcionBSConv_Sis").val()==''?"0":$.trim($("#txt_numInscripcionBSConv_Sis").val()),                    
                    nombreUsuarioSuministro:$.trim($("#txtNombreBSConv_Sis").val()),
                    direccionSuministro:$.trim($("#txtDireccionBSConv_Sis").val()),
                    tipoDocumento: $.trim($("#txt_TipoDocumentoBSConv_Sis").val()),
                    numeroDocumento: $.trim($("#txt_NumeroDocumentoBSConv_Sis").val()),                    
                    anulados:$("#chkAnuladoBSConv_Sis").prop("checked"),
                    tipo_busq:tipo_busq
                }
                ajaxGeneral("buscarConvenio_BSC.htm",data, function(){
                    $("#btn_buscarSuministroBSConv_Sis").blur();
                    $("#mensajeBusquedaSuministroBSConv_Sis").html("<span class='lbinfo2'>BUSCANDO DATOS...</span>");
                    $("#btn_buscarSuministroBSConv_Sis").button("option","disabled",true);
                    $("#listConveniosBSConv_Sis").clearGridData();
                },function(datar){
                    ejecutarSuccessDefault(datar,function(msg,datat){
                        var data = JSON.parse(datat);
                        var isMax = data.isMax;
                        var listaT = data.lista;
                        var msj="";
                        if(eval(isMax)){
                            msj = ". EN LA TABLA SOLO SE MUESTRAN LOS 100 PRIMEROS, IMPRIMA EL REPORTE PARA "
                            + "OBTENER EL TOTAL DE SUMINISTROS</span>";
                            $("#mensajeBusquedaSuministroBSConv_Sis").html(msg.split("</span>")[0]+""+msj);
                        //$("#btnImprimirReporteCSCC_Cat").button("option","disabled",false);
                        }else{
                            $("#mensajeBusquedaSuministroBSConv_Sis").html(msg);
                        }

                        for(var i in listaT){
                            if(listaT[i].habilitado){
                                listaT[i].habilitado = "ACTIVO";
                            }else{
                                listaT[i].habilitado = "ANULADO";
                            }
                        }
                        $("#listConveniosBSConv_Sis").jqGrid('setGridParam',{
                            data: listaT
                        });
                        $("#listConveniosBSConv_Sis").trigger('reloadGrid');                       
                    },function(msg){
                        $("#mensajeBusquedaSuministroBSConv_Sis").html(msg);                    
                    },function(msg){
                        $("#mensajeBusquedaSuministroBSConv_Sis").html(msg);
                    });
                }, function(){}, function(){
                    $("#btn_buscarSuministroBSConv_Sis").button("option","disabled",false);
                    $(compPredio_BSConv_Sis[0].id).focus();
                }, false); 
            //}
        }
          
    });
    cargaDataAutoComp(listaTipoDocumentoCliente, "#txt_TipoDocumentoBSConv_Sis", "#txt_TipoDocumentoDescBSConv_Sis", "#txt_NumeroDocumentoBSConv_Sis", function(){
        setMaxLengthToTextNumDoc("#txt_TipoDocumentoBSConv_Sis","#txt_NumeroDocumentoBSConv_Sis");
    }, 1, '3007');
    
}
function cargarTablaSuministrosBSConv_Sis(datar){
    $("#id_tabla_SuministrosBSConv_Sis").html("<table id='listConveniosBSConv_Sis'></table><div id='plistConveniosBSConv_Sis'></div>");
    jQuery("#listConveniosBSConv_Sis").jqGrid({        
        colNames:['N&ordm; Convenio','Fecha Celebraci&oacute;n','Fecha T&eacute;rmino','Tipo', 'Estado','Provincia','Distrito'],
        colModel:[
        {
            name:'idCorrConvenios',
            index:'idCorrConvenios',
            width:70,
            sorttype:"int",
            align:'center'
        },
        {
            name:'fechaCelebracion',
            index:'fechaCelebracion',
            width:100,
            align:'center'
        },

        {
            name:'fechaTermino',
            index:'fechaTermino', 
            width:100, 
            align:'center'
        },

        {
            name:'tipoConvenioT', 
            index:'tipoConvenioT', 
            width:100, 
            align:'left'
        },

        {
            name:'estadoConvenioT', 
            index:'estadoConvenioT', 
            width:100, 
            align:'left'
        },
        {
            name:'descProvincia', 
            index:'descProvincia', 
            width:100, 
            align:'left'
        },
        {
            name:'descDistrito', 
            index:'descDistrito', 
            width:100, 
            align:'left'
        },
        ],
        data:datar,
        datatype: "local",
        width:650,
        height: '140px',
        rowNum: 10,
        rowList: [10],
        pager: "#plistConveniosBSConv_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false, 
        sortname: 'cod_catastral',
        caption: "Tabla Convenios",
        shrinkToFit:false,
        ondblClickRow:function(rowid, iRow, iCol, e){           
            $($("#txtHIdInputSelBSConv_Sis").val()).val($("#listConveniosBSConv_Sis").getCell(iRow,0));//0 por ser primera columna
            if($("#txtHIdBtnBSConv_Sis").val().length!==0){
                $($("#txtHIdBtnBSConv_Sis").val()).click();
            }            
            if($("#txtHIdSigBSConv_Sis").val().length!==0){
                $($("#txtHIdSigBSConv_Sis").val()).focus();
            }            
            $("#dialogo-seleccionConvenio").dialog("close");
            limpiarDatosBSConv_Sis();
        }
        
    });
    $.addBtnImprimir("#listConveniosBSConv_Sis");
}
function after_ready_sis_busquedaSeleccionConvenio(){    
    $("#div_3_BusquedaSuministroBSConv_Sis").hide();
    $("#div_4_BusquedaSuministroBSConv_Sis").hide();

    saltoSiguiente("#txt_numInscripcionBSConv_Sis", "#btn_buscarSuministroBSConv_Sis",'num');    
    saltoSiguiente("#txt_direccionBSConv_Sis", "#btn_buscarSuministroBSConv_Sis");
    saltoSiguiente("#txtNombreBSConv_Sis", "#txtDireccionBSConv_Sis");
    saltoSiguiente("#txtDireccionBSConv_Sis", "#btn_buscarSuministroBSConv_Sis");
    saltoSiguiente("#txt_TipoDocumentoBSConv_Sis", "#txt_NumeroDocumentoBSConv_Sis");
    saltoSiguiente("#txt_NumeroDocumentoBSConv_Sis", "#btn_buscarSuministroBSConv_Sis");    
    $("#btn_buscarSuministroBSConv_Sis").button();
    estilizaBoton("#btn_buscarSuministroBSConv_Sis", BTN.BUSCAR);
    $("#txt_numInscripcionBSConv_Sis").keypress(function(e){
        if((e.which || e.keyCode)== 27){
            $("#dialogo-seleccionConvenio").dialog("close");
            $($("#txtHIdInputSelBSConv_Sis").val()).focus();
        }
    });

    cargarTablaSuministrosBSConv_Sis();
}

function limpiarDatosBSConv_Sis(){
    $("#txtHIdInputSelBSConv_Sis").val("");
    $("#txtHIdBtnBSConv_Sis").val("");
    $("#txtHIdSigBSConv_Sis").val("");
    $("#txtHIdUltimoCheckBSConv_Sis").val($("input[name=miRadiotipoBSConv_Sis]:checked").attr("id"));
//    $("#listConveniosBSConv_Sis").clearGridData();    
}