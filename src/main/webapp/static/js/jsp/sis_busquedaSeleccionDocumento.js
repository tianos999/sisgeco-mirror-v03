/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var pruebas = [];

function inicializar_sis_busquedaSeleccionDocumento(listaTipoDocumentoCliente, fechaActual){    
    crearComponentesBSD_Sis(listaTipoDocumentoCliente, fechaActual);
    asignarEventosBSD_Sis();
    iniciarBSD_Sis();
}



function crearComponentesBSD_Sis(listaTipoDocumentoCliente, fechaActual){
    cargaDataAutoComp(listaTipoDocumentoCliente, "#txt_TipoDocumentoBSD_Sis", "#txt_TipoDocumentoDescBSD_Sis", "#txt_NumeroDocumentoBSD_Sis", function(){
        setMaxLengthToTextNumDoc("#txt_TipoDocumentoBSD_Sis","#txt_NumeroDocumentoBSD_Sis");
    }, 1, '3007'); 
    cargarTablaSuministrosBSD_Sis();
    $("#btnBuscarBSD_Sis").button();    
    estilizaBoton("#btnBuscarBSD_Sis", BTN.BUSCAR);   
    registrarFechasDependientes("txtFechaInicioBSD_Sis", "txtFechaFinBSD_Sis", null, null, fechaActual, true);
    
}

function asignarEventosBSD_Sis(){
    saltoSiguiente("#txt_TipoDocumentoBSD_Sis", "#txt_NumeroDocumentoBSD_Sis");
    saltoSiguiente("#txt_NumeroDocumentoBSD_Sis", "#btnBuscarBSD_Sis");
    $("#rbtDocumentoBSD_Sis").click(function(){
        if($("#rbtDocumentoBSD_Sis").prop("checked")===true){
            setMensaje("#mensajeBSD_Sis", "INGRESE N&Uacute;MERO DE DOCUMENTO", 1);
            $("#div_1_BSD_Sis").fadeIn();
            $("#div_2_BSD_Sis").hide();
            $("#div_3_BSD_Sis").hide();            
            $("#div_2_BSD_Sis :input").val("");
            $("#div_3_BSD_Sis :input").val("");            
            $("#txt_TipoDocumentoBSD_Sis").focus();
        }
    });
    $("#rbtSolicitanteBSD_Sis").click(function(){
        if($("#rbtSolicitanteBSD_Sis").prop("checked")===true){
            setMensaje("#mensajeBSD_Sis", "INGRESE NOMBRE DEL SOLICITANTE. DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES", 1);
            $("#div_1_BSD_Sis").hide();
            $("#div_2_BSD_Sis").fadeIn();
            $("#div_3_BSD_Sis").hide();            
            $("#div_1_BSD_Sis :input").val("");
            $("#div_3_BSD_Sis :input").val("");
            $("#txtNombreBSD_Sis").focus();
        }
    });
    $("#rbtFechasBSD_Sis").click(function(){
        if($("#rbtFechasBSD_Sis").prop("checked")===true){
            setMensaje("#mensajeBSD_Sis", "INGRESE RANGO FECHAS", 1);
            $("#div_1_BSD_Sis").hide();
            $("#div_2_BSD_Sis").hide();
            $("#div_3_BSD_Sis").fadeIn();
            $("#div_1_BSD_Sis :input").val("");
            $("#div_2_BSD_Sis :input").val("");
            $("#txtFechaInicioBSD_Sis").focus();
        }
    });  
  
    saltoSiguiente("#txtNombreBSD_Sis", "#btnBuscarBSD_Sis");
    
    $("#btnBuscarBSD_Sis").click(buscarDocumentoBSD_Sis);
}

function evaluaBusquedaBSD_Sis(){
    var tipoBusqueda = $('input[name=miRadiotipoBSD_Sis]:checked').val();
    pruebas = [];
    if(tipoBusqueda  == 1){
        pruebas.push({
            id:"#txtNombreBSD_Sis", 
            descripcion:"NOMBRE_SOLICITANTE"
        });
    }else if(tipoBusqueda  == 2){
        pruebas.push({
            id:"#txt_TipoDocumentoBSD_Sis", 
            descripcion:"TIPO_DOCUMENTO"
        },{
            id:"#txt_NumeroDocumentoBSD_Sis", 
            descripcion:"NUMERO_DOCUMENTO"
        });
    }else if(tipoBusqueda  == 3){
        pruebas.push({
            id:"#txtFechaInicioBSD_Sis", 
            descripcion:"FECHA_INICIO"
        },{
            id:"#txtFechaFinBSD_Sis", 
            descripcion:"FECHA_FIN"
        });
    }
    var mensaje = evaluarCamposVacios(pruebas,null,null,true);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeBSD_Sis", "CAMPOS FALTANTES: "+mensaje,3,true);
        return false;
    }else{
        if(tipoBusqueda==1 && $.trim($('#txtNombreBSD_Sis').val()).length<NUMEROCARACTERESMINIMOBUSQ){
            setMensaje("#mensajeBSD_Sis", "EL PAR\xc1METRO DE B\xdaSQUEDA DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
            $('#txtNombreBSD_Sis').focus();
            return false;
        }
        return true;
    }
}

function buscarDocumentoBSD_Sis(){
    var evaluacion = evaluaBusquedaBSD_Sis();
    var tipoBusqueda = getTipoBusqBSD_Sis();
    var dataToSend = {
        documentoBusqueda:$("#txtHTipoDocBusqBSD_Sis_Sol").val(),
        tipoBusqueda:tipoBusqueda,
        idTipoDocumento:$("#txt_TipoDocumentoBSD_Sis").val(),
        numDocumento:$("#txt_NumeroDocumentoBSD_Sis").val(),
        nombres:$("#txtNombreBSD_Sis").val(),
        anulados:$("#chkAnuladoBSD_Sis").prop("checked"),
        fechaMay:$("#txtFechaFinBSD_Sis").val(),
        fechaMen:$("#txtFechaInicioBSD_Sis").val()
    }
    if(evaluacion===true){
        ajaxGeneral("buscarDocumento.htm",dataToSend, function(){
            adcoui("#btnBuscarBSD_Sis", false);
            setMensaje("#mensajeBSD_Sis", "BUSCANDO DATOS...", 1);
            $("#listBSD_Sis").clearGridData();
        },function(datar){
            ejecutarSuccessDefault(datar,function(msg,datat){   
                var listaT = JSON.parse(datat);
                if(listaT.length===0){
                    setMensaje("#mensajeBSD_Sis", "NO SE ENCONTRARON COINCIDENCIAS", 2);
                }else{
                    setMensaje("#mensajeBSD_Sis", "SE HA ENCONTRADO "+listaT.length+ " COINCIDENCIA(S)", 2);    
                }                
                $("#listBSD_Sis").jqGrid('setGridParam',{
                    data: listaT
                });
                $("#listBSD_Sis").trigger('reloadGrid');                       
            },function(msg){
                setMensaje("#mensajeBSD_Sis", msg, 3);                
            },function(msg){
                setMensaje("#mensajeBSD_Sis", msg, 4);
            });
        }, function(){}, function(){
            adcoui("#btnBuscarBSD_Sis", true);
            $(pruebas[0].id).focus();
        }, false); 
    }
}

function iniciarBSD_Sis(){    
    $("#div_2_BSD_Sis").hide();
    $("#div_3_BSD_Sis").hide();    
    $("#txt_TipoDocumentoBSD_Sis").focus();
}


function getTipoBusqBSD_Sis(){
    return $("input[name='miRadiotipoBSD_Sis']:checked").val();
}

/**
 *@augments
 *@param tipoDocumento (TIPO_DOC_BED.*) 
 */
function setTipoDocumentoBSD_Sis(tipoDocumento){
    var data = {};
    switch(tipoDocumento){
        case TIPO_DOC_BED.SOLICITUD:
            data.tituloTabla = "Tabla de Solicitudes de Servicio";
            data.columna = "N&uacute;m. Solicitud";
            data.mensaje = "SOLICITUD";
            break;
        case TIPO_DOC_BED.PROBLEMA:
            data.tituloTabla = "Tabla de Problema";
            data.columna = "N&uacute;m. Problema";
            data.mensaje = "PROBLEMA";
            break;
        case TIPO_DOC_BED.RECLAMO:
            data.tituloTabla = "Tabla de Reclamos";
            data.columna = "N&uacute;m. Reclamo";
            data.mensaje = "RECLAMO";
            break;
        case TIPO_DOC_BED.RECONSIDERACION:
            data.tituloTabla = "Tabla de Recursos de Reconsideraci&oacute;n";
            data.columna = "N&uacute;m. Recons.";
            data.mensaje = "RECONSIDERACI&Oacute;N";
            break;
        case TIPO_DOC_BED.NEGOCIACION:
            data.tituloTabla = "Tabla de Negociaci&oacute;n";
            data.columna = "N&uacute;m. Negociaci&oacute;n";
            data.mensaje = "NEGOCIACI&Oacute;N";
            break;
        case TIPO_DOC_BED.APELACION:
            data.tituloTabla = "Tabla de Recursos de Apelaci&oacute;n";
            data.columna = "N&uacute;m. Apelaci&oacute;n";
            data.mensaje = "APELACI&Oacute;N";
            break;
        case TIPO_DOC_BED.APLICACION:
            data.tituloTabla = "Tabla de Solicitudes de Aplicaci&oacute;n";
            data.columna = "N&uacute;m. Aplicaci&oacute;n";
            data.mensaje = "APLICACI&Oacute;N";
            break;
        /*case TIPO_DOC_BED.CONTRATO:
            data.tituloTabla = "Tabla de Contrato";
            data.columna = "N&uacute;m. Contrato";
            data.mensaje = "CONTRATO";
            break;*/
    }
    setMensaje("#mensajeBSD_Sis", data.mensaje, 1);
    $("#listBSD_Sis").setCaption(data.tituloTabla);
    $("#listBSD_Sis").jqGrid("setLabel","numDocumento",data.columna);
    $("#listBSD_Sis").jqGrid('clearGridData');
    $("#txtHTipoDocBusqBSD_Sis_Sol").val(tipoDocumento);
}

function cargarTablaSuministrosBSD_Sis(datar){    
    jQuery("#listBSD_Sis").jqGrid({        
        colNames:['N&uacute;m. Doc.','Estado','Solicitante','Documento', 'Fecha Emisi&oacute;n'],
        colModel:[
        {
            name:'numDocumento',
            index:'numDocumento',
            width:85,
            sorttype:"int",
            align:'center'
        },
        {
            name:'descEstadoDocumento',
            index:'descEstadoDocumento', 
            width:165, 
            align:'center'
        },

        {
            name:'nombreSolicitante', 
            index:'nombreSolicitante', 
            width:240, 
            align:'left'
        },

        {
            name:'numDocumentoSolicitante', 
            index:'numDocumentoSolicitante', 
            width:120, 
            align:'center'
        },
        {
            name:'fechaEmision', 
            index:'fechaEmision', 
            width:2, 
            align:'center', 
            hidden:true
        },
        ],
        data:datar,
        datatype: "local",
        width:650,
        height: '140px',
        rowNum: 100,
        rowList: [100],
        pager: "#plistBSD_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false, 
        sortname: 'numDocumento',
        caption: "Documento",
        shrinkToFit:false,
        ondblClickRow:function(rowid, iRow, iCol, e){           
            $($("#txtHIdInputSelBSD_Sis").val()).val($("#listBSD_Sis").getCell(iRow,0));//0 por ser primera columna
            if($("#txtHIdBtnBSD_Sis").val().length!==0){
                $($("#txtHIdBtnBSD_Sis").val()).click();
            }            
            if($("#txtHIdSigBSD_Sis").val().length!==0){
                $($("#txtHIdSigBSD_Sis").val()).focus();
            }            
            $("#dialogo-seleccionDocumento").dialog("close");
            limpiarDatosBSD_Sis();
        }        
    });
    $.addBtnImprimir("#listBSD_Sis");
}

function limpiarDatosBSD_Sis(){
    $("#txtHIdInputSelBSD_Sis").val("");
    $("#txtHIdSigBSD_Sis").val("");
    $("#txtHIdBtnBSD_Sis").val("");
    $("#txtHIdUltimoCheckBSD_Sis").val($("input[name=miRadiotipoBSD_Sis]:checked").attr("id"));
//    $("#listBSD_Sis").clearGridData();    
}