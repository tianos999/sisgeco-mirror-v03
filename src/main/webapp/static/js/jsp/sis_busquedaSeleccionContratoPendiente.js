/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var pruebas = [];
function inicializar_sis_busquedaSeleccionContratoPendiente(listaTipoDocumentoCliente){
    
    $("#btnBuscarBSC_Sis").button();    
    $("#div_2_BSC_Sis").hide();
    estilizaBoton("#btnBuscarBSC_Sis", BTN.BUSCAR); 
    
    cargarTablaContratoPendienteBSC_Sis();
    saltoSiguiente("#txt_NumDocumentoBSC_Sis", "#btnBuscarBSC_Sis");
    saltoSiguiente("#txtNombreBSC_Sis", "#btnBuscarBSC_Sis");
    
    $("#btnBuscarBSC_Sis").click(buscarContratoBSC_Sis);
    
    $("#rbtDocumentoBSC_Sis").click(function(){
        if($("#rbtDocumentoBSC_Sis").is(":checked")){
            $("#mensajeBSC_Sis").html("<span class='lbinfo'>INGRESE TIPO DOCUMENTO Y N&Uacute;MERO DE DOCUMENTO</span>");
            $("#div_2_BSC_Sis").hide();            
            $("#div_1_BSC_Sis").fadeIn();
            $("#txt_TipoDocumentoBSC_Sis").focus(); 
        }
    });
    $("#rbtSolicitanteBSC_Sis").click(function(){
        if($("#rbtSolicitanteBSC_Sis").is(":checked")){
            $("#mensajeBSC_Sis").html("<span class='lbinfo'>INGRESE NOMBRE DEL SOLICITANTE. DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES</span>");
            $("#div_1_BSC_Sis").hide();
            $("#div_2_BSC_Sis").fadeIn();
            $("#txtNombreBSC_Sis").focus(); 
        }
    });
    cargaDataAutoComp(listaTipoDocumentoCliente, "#txt_TipoDocumentoBSC_Sis", "#txt_TipoDocumentoDescBSC_Sis", "#txt_NumDocumentoBSC_Sis", function(){
        setMaxLengthToTextNumDoc("#txt_TipoDocumentoBSC_Sis","#txt_NumDocumentoBSC_Sis");
    }, 1, '3007');    
}


function cargarTablaContratoPendienteBSC_Sis(datar){    
    jQuery("#listBSC_Sis").jqGrid({        
        colNames:['N&uacute;m. Contrato.','Nombre Solicitante','Documento Solicitante'],
        colModel:[
        {
            name:'numeroContrato',
            index:'numeroContrato',
            width:85,
            sorttype:"int",
            align:'center'
        },
        
        {
            name:'nombreSolicitante', 
            index:'nombreSolicitante', 
            width:280, 
            align:'left'
        },

        {
            name:'documentoSolicitante', 
            index:'documentoSolicitante', 
            width:170, 
            align:'center'
        }
        ],
        data:datar,
        datatype: "local",
        width:550,
        height: '140px',
        rowNum: 10,
        rowList: [10],
        pager: "#plistBSD_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false, 
        sortname: 'numeroContrato',
        caption: "Tabla de Contratos",
        shrinkToFit:false,
        ondblClickRow:function(rowid, iRow, iCol, e){           
            $($("#txtHIdInputSelBSC_Sis").val()).val($("#listBSC_Sis").getCell(iRow,0));//0 por ser primera columna
            if($("#txtHIdBtnBSC_Sis").val().length!==0){
                $($("#txtHIdBtnBSC_Sis").val()).click();
            }            
            if($("#txtHIdSigBSC_Sis").val().length!==0){
                $($("#txtHIdSigBSC_Sis").val()).focus();
            }            
            $("#dialogo-seleccionContrato").dialog("close");
//            limpiarDatosBSC_Sis();
        }        
    });
    //$.addBtnImprimir("#listBSC_Sis");
}

function limpiarDatosBSC_Sis(){
    $("#txtHIdInputSelBSC_Sis").val("");
    $("#txtHIdBtnBSC_Sis").val("");
    $("#txtHIdSigBSC_Sis").val("");
    $("#txtHIdUltimoCheckBSC_Sis").val($("input[name=miRadiotipoBSC_Sis]:checked").attr("id"));
//    $("#listBSC_Sis").clearGridData();
}

function buscarContratoBSC_Sis(){
    var evaluacion = evaluaBusquedaBSC_Sis();
    var tipoBusqueda = getTipoBusqBSC_Sis();
    
    var dataToSend = {
        tipoBusqueda:tipoBusqueda,
        idTipoDocumentoT:$("#txt_TipoDocumentoBSC_Sis").val(),
        numDocumento:$("#txt_NumDocumentoBSC_Sis").val(),
        nombreSolicitante:$("#txtNombreBSC_Sis").val()
    }
    
    if(evaluacion===true){
        ajaxGeneral("buscarContratoPendiente.htm",dataToSend, function(){
            adcoui("#btnBuscarBSC_Sis", false);
            setMensaje("#mensajeBSC_Sis", "BUSCANDO DATOS...", 1);
            $("#listBSC_Sis").clearGridData();
        },function(datar){            
            ejecutarSuccessDefault(datar,function(msg,datat){ 
                
                var listaT = JSON.parse(datat);
                if(listaT.length===0){
                    setMensaje("#mensajeBSC_Sis", "NO SE ENCONTRARON COINCIDENCIAS", 2);
                }else{
                    setMensaje("#mensajeBSC_Sis", "SE HA ENCONTRADO "+listaT.length+ " COINCIDENCIA(S)", 2);    
                }                
                $("#listBSC_Sis").jqGrid('setGridParam',{
                    data: formatearListaContratosPendientes(listaT)
                });
                $("#listBSC_Sis").trigger('reloadGrid');                       
            },function(msg){
                setMensaje("#mensajeBSC_Sis", msg, 3);                
            },function(msg){
                setMensaje("#mensajeBSC_Sis", msg, 4);
            });
        }, function(){}, function(){
            adcoui("#btnBuscarBSC_Sis", true);
            $(pruebas[0].id).focus();
        }, false); 
    }
}

function getTipoBusqBSC_Sis(){
    return $("input[name='miRadiotipoBSC_Sis']:checked").val();
}


function evaluaBusquedaBSC_Sis(){
    var tipoBusqueda = $('input[name=miRadiotipoBSC_Sis]:checked').val();
    pruebas = [];
    if(tipoBusqueda  == 1){
        pruebas.push({
            id:"#txt_TipoDocumentoBSC_Sis", 
            descripcion:"TIPO_DOCUMENTO"
        },{
            id:"#txt_NumDocumentoBSC_Sis", 
            descripcion:"N\xDAMERO_DOCUMENTO"
        });
    }else if(tipoBusqueda  == 2){
        pruebas.push({
            id:"#txtNombreBSC_Sis", 
            descripcion:"NOMBRE_SOLICITANTE"
        });
    }
    var mensaje = evaluarCamposVacios(pruebas,null,null,true);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeBSC_Sis", "CAMPOS FALTANTES: "+mensaje,3,true);
        return false;
    }else{
        if(tipoBusqueda  == 2 && $.trim($("#txtNombreBSC_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ){
            setMensaje("#mensajeBSC_Sis", "EL CAMPO DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
            $('#txtNombreBSC_Sis').focus();
            return false;
        }
        return true;
    }
}

function formatearListaContratosPendientes(listaT){
    for(var i in listaT){
        listaT[i].documentoSolicitante = listaT[i].descTipoDocumentoT + ": " + listaT[i].numDocumento;
    }
    return listaT;
}