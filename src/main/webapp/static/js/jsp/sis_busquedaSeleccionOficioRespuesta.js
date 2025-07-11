/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var pruebas = [];
function inicializar_mac_OficioRespuestaInicial(listaTipoDocumentos){
    
    $("#btnBuscarOR_Mac").button();    
    $("#div_2_OR_Mac").hide();
    estilizaBoton("#btnBuscarOR_Mac", BTN.BUSCAR); 
    
    cargarTablaOficioRespuestaOR_Mac();
    
    saltoSiguiente("#txt_NumDocumentoOR_Mac", "#btnBuscarOR_Mac");
    
    saltoSiguiente("#txtNombreOR_Mac", "#btnBuscarOR_Mac");
    
    
    $("#btnBuscarOR_Mac").click(buscarOficioRespuestaOR_Mac);
    
    $("#rbtDocumentoOR_Mac").click(function(){
        if($("#rbtDocumentoOR_Mac").is(":checked")){
            $("#mensajeOR_Mac").html("<span class='lbinfo'>INGRESE TIPO DOCUMENTO Y N&Uacute;MERO DE DOCUMENTO</span>");
            $("#div_2_OR_Mac").hide();            
            $("#div_1_OR_Mac").fadeIn();
            $("#txt_TipoDocumentoOR_Mac").focus();
        }
    });
    $("#rbtSolicitanteOR_Mac").click(function(){
        if($("#rbtSolicitanteOR_Mac").is(":checked")){
            $("#mensajeOR_Mac").html("<span class='lbinfo'>INGRESE NOMBRE DEL SOLICITANTE. DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES</span>");
            $("#div_1_OR_Mac").hide();
            $("#div_2_OR_Mac").fadeIn();
            $("#txtNombreOR_Mac").focus();
        }
    });
    
    cargaDataAutoComp(listaTipoDocumentos, "#txt_TipoDocumentoOR_Mac", "#txt_TipoDocumentoDescOR_Mac", "#txt_NumDocumentoOR_Mac", function(){
        setMaxLengthToTextNumDoc("#txt_TipoDocumentoOR_Mac","#txt_NumDocumentoOR_Mac");
    }, 1, '3007');
    
}


function cargarTablaOficioRespuestaOR_Mac(datar){
    jQuery("#listOR_Mac").jqGrid({        
        colNames:['N&uacute;m. Oficio.','id Zonal','Zonal','Nombre Solicitante','Doc. Solicitante'],
        colModel:[
        {
            name:'oficioNumero',
            index:'oficioNumero',
            width:70,
            sorttype:"String",
            align:'center'
        },
        
        {
            name:'idCorrZonal',
            index:'idCorrZonal',
            sorttype:"Long",
            hidden: true
        },
        
        {
            name:'descripcionZonal',
            index:'descripcionZonal',
            width:160,
            sorttype:"String",
            align:'center'
        },
        
        {
            name:'nombreSolicitante', 
            index:'nombreSolicitante',
            width:250, 
            align:'left'
        },

        {
            name:'numCodigoCliente', 
            index:'numCodigoCliente', 
            width:100, 
            align:'center'
        }
        ],
        data:datar,
        datatype: "local",
        width:600,
        height: '140px',
        rowNum: 10,
        rowList: [10],
        pager: "#plistBSD_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false, 
        sortname: 'oficioNumero',
        caption: "Tabla de Oficios de Respuesta",
        shrinkToFit:false,
        ondblClickRow:function(rowid, iRow, iCol, e){
            $($("#txtHIdInputSelOR_Mac").val()).val($("#listOR_Mac").getCell(iRow,0));//0 por ser primera columna
            asignarValorAC($("#txtHIdCorrZonalOR_Mac").val(), $("#txtHDescZonalOR_Mac").val(), $("#listOR_Mac").getCell(iRow,1));
            if($("#txtHIdBtnOR_Mac").val().length!==0){
                $($("#txtHIdBtnOR_Mac").val()).click();
            }            
            if($("#txtHIdSigOR_Mac").val().length!==0){
                $($("#txtHIdSigOR_Mac").val()).focus();
            }            
            $("#dialogo-seleccionOficioRespuesta").dialog("close");
//            limpiarDatosOR_Mac();            
        }        
    });
    //$.addBtnImprimir("#listBSC_Sis");
}

function limpiarDatosOR_Mac(){
    $("#txtHIdInputSelOR_Mac").val("");
    $("#txtHIdBtnOR_Mac").val("");
    $("#txtHIdSigOR_Mac").val("");
    $("#txtHIdCorrZonalOR_Mac").val("");
    $("#txtHDescZonalOR_Mac").val("");
    $("#txtHIdUltimoCheckOR_Mac").val($("input[name=miRadiotipoOR_Mac]:checked").attr("id"));
//    $("#listOR_Mac").clearGridData();    
}

function buscarOficioRespuestaOR_Mac(){
    var evaluacion = evaluaBusquedaOR_Mac();
    var tipoBusqueda = getTipoBusqOR_Mac();
    
    var dataToSend = {
        tipoBusqueda:tipoBusqueda,
        idTipoDoc:$("#txt_TipoDocumentoOR_Mac").val(),
        numDoc:$("#txt_NumDocumentoOR_Mac").val(),
        nombres:$("#txtNombreOR_Mac").val()
    }
    
    if(evaluacion===true){
        ajaxGeneral("buscarOficioRespuesta.htm",dataToSend, function(){
            adcoui("#btnBuscarOR_Mac", false);
            setMensaje("#mensajeOR_Mac", "BUSCANDO DATOS...", 1);
            $("#listOR_Mac").clearGridData();
        },function(datar){
            ejecutarSuccessDefault(datar,function(msg,datat){
                var listaT = JSON.parse(datat);
                if(listaT.length===0){
                    setMensaje("#mensajeOR_Mac", "NO SE ENCONTRARON COINCIDENCIAS", 2);
                }else{
                    setMensaje("#mensajeOR_Mac", "SE HA ENCONTRADO "+listaT.length+ " COINCIDENCIA(S)", 2);    
                }                
                $("#listOR_Mac").jqGrid('setGridParam',{
                    data: listaT
                });
                $("#listOR_Mac").trigger('reloadGrid');                       
            },function(msg){
                setMensaje("#mensajeOR_Mac", msg, 3);                
            },function(msg){
                setMensaje("#mensajeOR_Mac", msg, 4);
            });
        }, function(){}, function(){
            adcoui("#btnBuscarOR_Mac", true);
            $(pruebas[0].id).focus();
        }, false); 
    }
}

function getTipoBusqOR_Mac(){
    return $("input[name='miRadiotipoOR_Mac']:checked").val();
}


function evaluaBusquedaOR_Mac(){
    var tipoBusqueda = $('input[name=miRadiotipoOR_Mac]:checked').val();    
    pruebas = [];
    if(tipoBusqueda  == 1){
        pruebas.push({
            id:"#txt_TipoDocumentoOR_Mac", 
            descripcion:"TIPO_DOCUMENTO"
        },{
            id:"#txt_NumDocumentoOR_Mac", 
            descripcion:"NUMERO_DOCUMENTO"
        });
    }else if(tipoBusqueda  == 2){
        pruebas.push({
            id:"#txtNombreOR_Mac", 
            descripcion:"NOMBRE_SOLICITANTE"
        });
    }
    var mensaje = evaluarCamposVacios(pruebas,null,null,true);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeOR_Mac", "CAMPOS FALTANTES: "+mensaje,3,true);
        return false;
    }else{
        if(tipoBusqueda  == 2 && $.trim($("#txtNombreOR_Mac").val()).length<NUMEROCARACTERESMINIMOBUSQ){
            setMensaje("#mensajeOR_Mac", "EL CAMPO DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
            $('#txtNombreOR_Mac').focus();
            return false;
        }
        return true;
    }
}
