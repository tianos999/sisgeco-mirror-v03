
/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_sis_busquedaSeleccionReciboFacturacion(){
    crearComponentesBSRF_Sis();
    asignarEventosBSRF_Sis();
    iniciarBSRF_Sis();
}

function cargarTablaRecibosFacturacionBSRF_Sis(datar){
    $("#id_tabla_ReciboFacturacionBSRF_Sis").html("<table id='listaRecibosFacturacionBSRF_Sis'></table><div id='plistaRecibosFacturacionBSRF_Sis'></div>");
    jQuery("#listaRecibosFacturacionBSRF_Sis").jqGrid({        
        colNames:['IdCorrRecfac','Recibo', 'Serie','Codigo','Verificacion','Cliente','Direccion','Total','Fecha de Emision','Fecha de Venc.'],
        colModel:[
        {
            name:'idCorrRecfac',
            index:'idCorrRecfac',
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
            width:80, 
            align:'center'
        }
        ],
        data:datar,
        datatype: "local",
        width:650,
        height: '140px',
        rowNum: 10,
        rowList: [10,20,30],
        pager: "#plistaRecibosFacturacionBSRF_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false, 
        sortname: 'idCorrReFac',
        caption: "Tabla Recibos de facturacion",
        shrinkToFit:false,
        ondblClickRow:function(rowid, iRow, iCol, e){           
            $($("#txtHSerieRecFacBSRF_Sis").val()).val($("#listaRecibosFacturacionBSRF_Sis").getCell(iRow,2));
            $($("#txtHNumeroRecFacBSRF_Sis").val()).val($("#listaRecibosFacturacionBSRF_Sis").getCell(iRow,3));
            $($("#txtHVerificacionRecFacBSRF_Sis").val()).val($("#listaRecibosFacturacionBSRF_Sis").getCell(iRow,4));                        
            if($("#txtHIdBtnBSRF_Sis").val().length!==0){
                $($("#txtHIdBtnBSRF_Sis").val()).click();
            }            
            if($("#txtHIdSigBSRF_Sis").val().length!==0){
                $($("#txtHIdSigBSRF_Sis").val()).focus();
            }            
            $("#dialogo-seleccionReciboFacturacion").dialog("close");
//            limpiarDatosBSRF_Sis();
        }
        
    });
//    $.addBtnImprimir("#listaRecibosFacturacionBSRF_Sis");
    $.addBtnAtras("#listaRecibosFacturacionBSRF_Sis",null,function(){atrasBSRF_Sis();});
    $("#id_tabla_ReciboFacturacionBSRF_Sis").hide(); //para ocultarlo al momento de cargar
}

function cargarTablaSuministrosBSRF_Sis(datar){
    $("#id_tabla_SuministrosBSRF_Sis").html("<table id='listaSuministrosBSRF_Sis'></table><div id='plistaSuministrosBSRF_Sis'></div>");
    jQuery("#listaSuministrosBSRF_Sis").jqGrid({        
        colNames:['Suministro','Tipo Suministro', 'Cod. Catastral','Cliente', 'Direccion','Estado'],
        colModel:[
        {
            name:'num_inscripcion',
            index:'num_inscripcion',
            width:70,
            sorttype:"int",
            align:'center',
            key: true
        },
        {
            name:'tipo_suministro',
            index:'tipo_suministro',
            width:3,
            align:'center', 
            hidden:true
        },

        {
            name:'cod_catastral',
            index:'cod_catastral', 
            width:180, 
            align:'center'
        },

        {
            name:'nom_completo', 
            index:'nom_completo', 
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
            name:'habilitado', 
            index:'habilitado', 
            width:2, 
            align:'center', 
            hidden:true
        },
        ],
        data:datar,
        datatype: "local",
        width:650,
        height: '140px',
        rowNum: 10,
        rowList: [10],
        pager: "#plistaSuministrosBSRF_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false, 
        sortname: 'cod_catastral',
        caption: "Tabla de Suministros",
        shrinkToFit:false,
        multiselect: true,
        onSelectRow: function(id,status){
            if(status){
                buscarRecibosFacturacionBSRF_Sis(id, $("#listaSuministrosBSRF_Sis").getRowData());
            }            
        },
        beforeSelectRow: function(rowid, e) { 
            $("#listaSuministrosBSRF_Sis").jqGrid('resetSelection');return(true); 
        }
    });
    $.addBtnImprimir("#listaSuministrosBSRF_Sis");    
    $("#cb_listaSuministrosBSRF_Sis").hide();//Ocultar el checkbox de seleccionar todos
}

function crearComponentesBSRF_Sis(){
    $("#btn_buscarReciboFacturacionBSRF_Sis").button();
    estilizaBoton("#btn_buscarReciboFacturacionBSRF_Sis", BTN.BUSCAR);
    
    cargaDataAutoComp(getListaTipoDocumentoBSRF_Sis(), "#txt_TipoDocumentoBSRF_Sis", "#txt_TipoDocumentoDescBSRF_Sis", "#txt_NumeroDocumentoBSRF_Sis", function(){
        setMaxLengthToTextNumDoc("#txt_TipoDocumentoBSRF_Sis","#txt_NumeroDocumentoBSRF_Sis");
    }, 1, '3007');
    cargaDataAutoComp(getListaGruposBSRF_Sis(), "#txt_IdGrupoBSRF_Sis", "#txt_DescGrupoBSRF_Sis", "#btn_buscarReciboFacturacionBSRF_Sis",null,null,null,
        function(){obtenerGrupos("#txt_IdGrupoBSRF_Sis", "#txt_DescGrupoBSRF_Sis", "#btn_buscarReciboFacturacionBSRF_Sis",false,true)}
    );
    
    cargarTablaSuministrosBSRF_Sis();
    cargarTablaRecibosFacturacionBSRF_Sis();
}

function asignarEventosBSRF_Sis(){
    saltoSiguiente("#txt_numInscripcionBSRF_Sis", "#btn_buscarReciboFacturacionBSRF_Sis",'num');
    saltoSiguiente("#txt_idLoteBSRF_Sis", "#txt_idSubLoteBSRF_Sis");
    saltoSiguiente("#txt_idSubLoteBSRF_Sis", "#btn_buscarReciboFacturacionBSRF_Sis");
    saltoSiguiente("#txt_TipoDocumentoBSRF_Sis", "#txt_NumeroDocumentoBSRF_Sis");
    saltoSiguiente("#txt_NumeroDocumentoBSRF_Sis", "#btn_buscarReciboFacturacionBSRF_Sis");
    saltoSiguiente("#txtNombreBSRF_Sis", "#txtDireccionBSRF_Sis");
    saltoSiguiente("#txtDireccionBSRF_Sis", "#btn_buscarReciboFacturacionBSRF_Sis");
    
    $("#rbtNumInscripcionBSRF_Sis").click(function(){
        if($("#rbtNumInscripcionBSRF_Sis").is(":checked")){
            $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N</span>");
            $("#div_1_BusquedaReciboFacturacionBSRF_Sis").fadeIn();
            $("#div_2_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_3_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_4_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_5_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#txt_numInscripcionBSRF_Sis").focus();            
            $(".class_div2BSRF_Sis").val("");
            $(".class_div3BSRF_Sis").val("");
            $(".class_div4BSRF_Sis").val("");
            $(".class_div5BSRF_Sis").val("");
        }
    });
    $("#rbtCodCatastralBSRF_Sis").click(function(){
        if($("#rbtCodCatastralBSRF_Sis").is(":checked")){
            $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html("<span class='lbinfo'>INGRESE C&Oacute;DIGO CATASTRAL</span>");
            $("#div_1_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_2_BusquedaReciboFacturacionBSRF_Sis").fadeIn();
            $("#div_3_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_4_BusquedaReciboFacturacionBSRF_Sis").hide();            
            $("#div_5_BusquedaReciboFacturacionBSRF_Sis").hide();            
            seleccionaProvinciaDistritoBSRF_Sis(getListaProvinciasBSRF_Sis(),getUsuarioProvinciaBSRF_Sis(), getUsuarioDistritoBSRF_Sis());
            $(".class_div1BSRF_Sis").val("");
            $(".class_div3BSRF_Sis").val("");
            $(".class_div4BSRF_Sis").val("");
            $(".class_div5BSRF_Sis").val("");
        }
    });
    $("#rbtDireccBSRF_Sis").click(function(){
        if($("#rbtDireccBSRF_Sis").is(":checked")){
            $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html("<span class='lbinfo'>INGRESE NOMBRE Y/O DIRECCI&Oacute;N. DEBEN TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES</span>");
            $("#div_1_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_2_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_3_BusquedaReciboFacturacionBSRF_Sis").fadeIn();
            $("#div_4_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_5_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#txtNombreBSRF_Sis").focus();
            $(".class_div1BSRF_Sis").val("");
            $(".class_div2BSRF_Sis").val("");
            $(".class_div4BSRF_Sis").val(""); 
            $(".class_div5BSRF_Sis").val(""); 
        }
    });
    $("#rbtDocumentoBSRF_Sis").click(function(){
        if($("#rbtDocumentoBSRF_Sis").is(":checked")){
            $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DOCUMENTO</span>");
            $("#div_1_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_2_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_3_BusquedaReciboFacturacionBSRF_Sis").hide();            
            $("#div_4_BusquedaReciboFacturacionBSRF_Sis").fadeIn();
            $("#div_5_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#txt_TipoDocumentoBSRF_Sis").focus();
            $(".class_div1BSRF_Sis").val("");
            $(".class_div2BSRF_Sis").val("");
            $(".class_div3BSRF_Sis").val("");
            $(".class_div5BSRF_Sis").val("");
        }
    });
    $("#rbtGrupoBSRF_Sis").click(function(){
        if($("#rbtGrupoBSRF_Sis").is(":checked")){
            $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html("<span class='lbinfo'>INGRESE GRUPO</span>");
            $("#div_1_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_2_BusquedaReciboFacturacionBSRF_Sis").hide();
            $("#div_3_BusquedaReciboFacturacionBSRF_Sis").hide();            
            $("#div_4_BusquedaReciboFacturacionBSRF_Sis").hide();            
            $("#div_5_BusquedaReciboFacturacionBSRF_Sis").fadeIn();
            $("#txt_IdGrupoBSRF_Sis").focus();
            $(".class_div1BSRF_Sis").val("");
            $(".class_div2BSRF_Sis").val("");
            $(".class_div3BSRF_Sis").val("");
            $(".class_div4BSRF_Sis").val("");
        }
    });
    
    $("#btn_buscarReciboFacturacionBSRF_Sis").click(function(){
        buscarSuministrosBSRF_Sis();
    });
}

function iniciarBSRF_Sis(){
    $("#div_2_BusquedaReciboFacturacionBSRF_Sis").hide();
    $("#div_3_BusquedaReciboFacturacionBSRF_Sis").hide();
    $("#div_4_BusquedaReciboFacturacionBSRF_Sis").hide();    
    $("#div_5_BusquedaReciboFacturacionBSRF_Sis").hide(); 
    mdch("#chkSoloPendientesBSRF_Sis", true);
}

function limpiarDatosBSRF_Sis(){
    $("#txtHIdInputSelBSRF_Sis").val("");
    $("#txtHIdBtnBSRF_Sis").val("");
    $("#txtHIdSigBSRF_Sis").val("");
    $("#txtHSerieRecFacBSRF_Sis").val("");
    $("#txtHNumeroRecFacBSRF_Sis").val("");
    $("#txtHVerificacionRecFacBSRF_Sis").val("");
    $("#txtHIdUltimoCheckBSRF_Sis").val($("input[name=miRadiotipoBSRF_Sis]:checked").attr("id"));
    $("#listaRecibosFacturacionBSRF_Sis").clearGridData();    
//    $("#listaSuministrosBSRF_Sis").clearGridData();    
}

function buscarSuministrosBSRF_Sis(){
    var tipo_busq=0;
    var compPredio_BSRF_Sis;
    if($("#rbtNumInscripcionBSRF_Sis").is(":checked")){
        compPredio_BSRF_Sis = [{
            id:"#txt_numInscripcionBSRF_Sis" , 
            descripcion : "SUMINISTRO"
        }];
        tipo_busq=TIPO_BUSQUEDA.INCRIPCION;  
    }else
    if($("#rbtCodCatastralBSRF_Sis").is(":checked")){
        compPredio_BSRF_Sis = [
        {
            id:"#txt_idProvinciaBSRF_Sis" , 
            descripcion : "PROVINCIA"
        },

        {
            id:"#txt_idDistritoBSRF_Sis" , 
            descripcion : "DISTRITO"
        },

        {
            id:"#txt_idSectorBSRF_Sis" , 
            descripcion : "SECTOR"
        },

        {
            id:"#txt_idManzanaBSRF_Sis" , 
            descripcion : "MANZANA"
        }];            
        tipo_busq=TIPO_BUSQUEDA.NUM_CATASTRAL;
    }else
    if($("#rbtDireccBSRF_Sis").is(":checked")){
        if($.trim($("#txtNombreBSRF_Sis").val()).length==0 && $.trim($("#txtDireccionBSRF_Sis").val()).length==0){
            compPredio_BSRF_Sis = [
            {
                id:"#txtNombreBSRF_Sis" ,
                descripcion : "INGRESE_AL_MENOS_UN_PARAMETRO_DE_BUSQUEDA"
            }];
        }                     
        tipo_busq=TIPO_BUSQUEDA.NOMBRE_DIRECCION;
    }else
    if($("#rbtDocumentoBSRF_Sis").is(":checked")){
        compPredio_BSRF_Sis = [
        {
            id:"#txt_TipoDocumentoBSRF_Sis" ,
            descripcion : "TIPO_DOCUMENTO"
        },
        {
            id:"#txt_NumeroDocumentoBSRF_Sis" ,
            descripcion : "N&Uacute;MERO_DOCUMENTO"
        }
        ];            
        tipo_busq=TIPO_BUSQUEDA.NUM_DOCUMENTO;
    }else
    if($("#rbtGrupoBSRF_Sis").is(":checked")){
        compPredio_BSRF_Sis = [
        {
            id:"#txt_IdGrupoBSRF_Sis" ,
            descripcion : "GRUPO"
        }

        ];            
        tipo_busq=TIPO_BUSQUEDA.GRUPO;
    }

    var mensaje = evaluarCamposVacios(compPredio_BSRF_Sis,null,null,true);
    if($.trim(mensaje).length!=0){
        $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }else{
        if(tipo_busq==TIPO_BUSQUEDA.NOMBRE_DIRECCION){
            compPredio_BSRF_Sis = [//Para evitar un valor nulo en la funcionComplete del ajaxGeneral
            {
                id:"#txtNombreBSRF_Sis" ,
                descripcion : "INGRESE_AL_MENOS_UN_PARAMETRO_DE_BUSQUEDA"
            }];
            if($.trim($("#txtNombreBSRF_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ && $.trim($("#txtDireccionBSRF_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ){
                setMensaje("#mensajeBusquedaReciboFacturacionBSRF_Sis", "EL(LOS) PAR\xc1METRO(S) DE B\xdaSQUEDA DEBEN TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
                ($.trim($("#txtNombreBSRF_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ && $.trim($("#txtNombreBSRF_Sis").val()).length>0)?$('#txtNombreBSRF_Sis').focus():$("#txtDireccionBSRF_Sis").focus();
                return;
            }
        }//else{
            var data={
                numInscripcion:$("#txt_numInscripcionBSRF_Sis").val()==''?"0":$.trim($("#txt_numInscripcionBSRF_Sis").val()),
                idProvincia:$("#txt_idProvinciaBSRF_Sis").val()==''?getUsuarioProvinciaBSRF_Sis():$.trim($("#txt_idProvinciaBSRF_Sis").val()),
                idDistrito:$("#txt_idDistritoBSRF_Sis").val()==''?getUsuarioDistritoBSRF_Sis():$.trim($("#txt_idDistritoBSRF_Sis").val()),
                idSector:$("#txt_idSectorBSRF_Sis").val()==''?"0":$.trim($("#txt_idSectorBSRF_Sis").val()),
                idManzana:$("#txt_idManzanaBSRF_Sis").val()==''?"0":$.trim($("#txt_idManzanaBSRF_Sis").val()),
                idLote:$("#txt_idLoteBSRF_Sis").val()==''?"0":$.trim($("#txt_idLoteBSRF_Sis").val()),
                idSublote:$("#txt_idSubLoteBSRF_Sis").val()==''?"0":$.trim($("#txt_idSubLoteBSRF_Sis").val()),
                tipoDocumento: $.trim($("#txt_TipoDocumentoBSRF_Sis").val()),
                numeroDocumento: $.trim($("#txt_NumeroDocumentoBSRF_Sis").val()),
                nombreUsuarioSuministro:$.trim($("#txtNombreBSRF_Sis").val()),
                direccionSuministro:$.trim($("#txtDireccionBSRF_Sis").val()),                
                numeroGrupo: $.trim($("#txt_IdGrupoBSRF_Sis").val()),
                anulados:$("#chkAnuladoBSRF_Sis").is(":checked"),
                tipo_busq:tipo_busq
            }
            ajaxGeneral("buscarSuministro_BSU.htm",data, function(){
                $("#btn_buscarReciboFacturacionBSRF_Sis").blur();
                $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html("<span class='lbinfo'>BUSCANDO SUMINISTROS...</span>");
                $("#btn_buscarReciboFacturacionBSRF_Sis").button("option","disabled",true);
                $("#listaSuministrosBSRF_Sis").clearGridData();
                $("#id_tabla_SuministrosBSRF_Sis").hide();
                $("#id_tabla_ReciboFacturacionBSRF_Sis").hide();
                $("#id_tabla_SuministrosBSRF_Sis").show();
//                $("#divTablasBusqAvanzBSRF_Sis").html(ajaxloading);
            },function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    var data = JSON.parse(datat);
                    var isMax = data.isMax;
                    var listaT = data.lista;
                    var msj="";
                    if(eval(isMax)){
                        msj = ". EN LA TABLA SOLO SE MUESTRAN LOS 100 PRIMEROS SUMINISTROS</span>";
                        $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html(msg.split("</span>")[0]+""+msj);
                    }else{
                        $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html(msg);
                    }                              
                    $("#listaSuministrosBSRF_Sis").jqGrid('setGridParam',{
                        data: listaT
                    });
                    $("#listaSuministrosBSRF_Sis").trigger('reloadGrid'); 
                    if(listaT.length==1){
                        $("#listaSuministrosBSRF_Sis").setSelection(listaT[0].num_inscripcion);
                    }                 
                },function(msg){
                    $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html(msg);                    
                },function(msg){
                    $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html(msg);
                },null,null,null,false);
            }, function(){}, function(){
                $("#btn_buscarReciboFacturacionBSRF_Sis").button("option","disabled",false);
                $("#divTablasBusqAvanzBSRF_Sis").html("");                
                $(compPredio_BSRF_Sis[0].id).focus();
            }, false); 
        //}
    }
}
function seleccionaProvinciaDistritoBSRF_Sis(listaProvinciasSumistro,usuarioProvincia, usuarioDistrito){
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasSumistro,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txt_idProvinciaBSRF_Sis",
        descCompProvincia : "#txt_descProvinciaBSRF_Sis",
        idCompDistrito : "#txt_idDistritoBSRF_Sis",
        descCompDistrito : "#txt_descDistritoBSRF_Sis",            
        idCompSiguiente : "#txt_idSectorBSRF_Sis",
        funcionDistrito : funcionAutoCompDistritoBSRF_Sis
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompDistritoBSRF_Sis(idProvincia){
    return  function(idDistrito){                
        obtenerSectorComercial(idProvincia, idDistrito,"#txt_idSectorBSRF_Sis", "#txt_descSectorBSRF_Sis", "#txt_idManzanaBSRF_Sis",
            function(idSectorComercial){
                obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txt_idManzanaBSRF_Sis", "#txt_descManzanaBSRF_Sis", "#txt_idLoteBSRF_Sis");
            });
    }
}

function buscarRecibosFacturacionBSRF_Sis(numInscripcion,listaSuministros){
    ajaxGeneral("buscarReciboFacturacion_BSRF.htm",{
        numInscripcion: numInscripcion,
        anulados:$("#chkAnuladoBSRF_Sis").is(":checked"),
        soloRecibosPendientes: valch("#chkSoloPendientesBSRF_Sis")
    }, function(){
        $("#btn_buscarReciboFacturacionBSRF_Sis").blur();
        $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html("<span class='lbinfo2'>BUSCANDO RECIBOS DE FACTURACI\xD3N...</span>");
        $("#btn_buscarReciboFacturacionBSRF_Sis").button("option","disabled",true);
//        $("#listaSuministrosBSRF_Sis").clearGridData();
        $("#id_tabla_SuministrosBSRF_Sis").hide();
        $("#listaRecibosFacturacionBSRF_Sis").clearGridData();
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,datat){
            var data = JSON.parse(datat);
            var isMax = data.isMax;
            var listaT = data.lista;
            var msj="";
            if(eval(isMax)){
                msj = ". EN LA TABLA SOLO SE MUESTRAN LOS 100 RECIBOS DE FACTURACI\xD3N</span>";
                $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html(msg.split("</span>")[0]+""+msj);
            }else{
                $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html(msg);
            }      
            $("#listaRecibosFacturacionBSRF_Sis").setCaption("RECIBOS DE FACTURACI\xD3N DEL SUMINISTRO "+numInscripcion);
            $("#id_tabla_ReciboFacturacionBSRF_Sis").show();
            $("#listaRecibosFacturacionBSRF_Sis").jqGrid('setGridParam',{
                data: listaT
            });
            $("#listaRecibosFacturacionBSRF_Sis").trigger('reloadGrid');                       
        },function(msg){
            /*$("#id_tabla_SuministrosBSRF_Sis").show();
            $("#listaSuministrosBSRF_Sis").jqGrid('setGridParam',{
                data: listaSuministros
            });
            $("#listaSuministrosBSRF_Sis").trigger('reloadGrid');*/
            atrasBSRF_Sis();
            $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html(msg.split("</span>")[0]+". EL SUMINISTRO "+numInscripcion+" NO TIENE RECIBOS DE FACTURACI\xD3N PENDIENTES"); 
//            $("#listaSuministrosBSRF_Sis").setSelection(numInscripcion);
        },function(msg){
            $("#mensajeBusquedaReciboFacturacionBSRF_Sis").html(msg);
        },null,null,null,false);
    }, function(){}, function(){
        $("#btn_buscarReciboFacturacionBSRF_Sis").button("option","disabled",false);
    }, false); 
}
function atrasBSRF_Sis(){    
    $("#id_tabla_ReciboFacturacionBSRF_Sis").hide();
    $("#id_tabla_SuministrosBSRF_Sis").show();
}