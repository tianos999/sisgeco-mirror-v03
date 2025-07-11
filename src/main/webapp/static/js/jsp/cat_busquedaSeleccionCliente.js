var pruebas = [];

function iniciar_cat_busquedaSeleccionCliente(){
    
    $("#btnBuscarBSD_Cat").button();    
    estilizaBoton("#btnBuscarBSD_Cat", BTN.BUSCAR);
    cargarTablaClientesBSD_Sis();
    iniciarBSD_Cat();
    asignarEventosBSD_Cat();
}

function iniciarBSD_Cat(){    
    $("#div_2_BSD_Cat").hide();
    saltoSiguiente("#txt_NombreClienteBSD_Cat", "#btnBuscarBSD_Cat");
    saltoSiguiente("#txt_DireccionBSD_Cat", "#btnBuscarBSD_Cat");
}

function cargarTablaClientesBSD_Sis(datar){    
    jQuery("#listClientes_Sis").jqGrid({        
        colNames:['Id Tipo. Doc','Tipo Doc.','N\xB0 Docum.','Nombres','Apellidos', 'Direcci&oacute;n'],
        colModel:[
        {
            name:'idtipodocumentot',
            index:'idtipodocumentot',
            sorttype:"String",
            hidden: true
        },
        {
            name:'tipodocumento',
            index:'tipodocumento',
            width:95,
            sorttype:"String",
            align:'center'
        },
        {
            name:'idcliente',
            index:'idcliente',
            width:85,
            sorttype:"String",
            align:'center'
        },
        {
            name:'nombres',
            index:'nombres', 
            width:100, 
            sorttype:"String",
            align:'left'
        },

        {
            name:'apellidos', 
            index:'apellidos', 
            width:140, 
            sorttype:"String",
            align:'left'
        },

        {
            name:'direccion', 
            index:'direccion', 
            width:200, 
            sorttype:"String",
            align:'left'
        }
        ],
        data:datar,
        datatype: "local",
        width:650,
        height: '140px',
        rowNum: 100,
        rowList: [100],
        pager: "#plistClientes_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false, 
        sortname: 'nombres',
        caption: "Clientes",
        shrinkToFit:false,
        ondblClickRow:function(rowid, iRow, iCol, e){           
            $($("#txtHIdInputSelBSCl_Sis").val()).val($("#listClientes_Sis").getCell(iRow,2));//2 por ser tercera columna
            asignarValorAC($("#txtHIdInputTipDocSelBSCl_Sis").val(),$("#txtHIdInputDescTipDocSelBSCl_Sis").val(), $("#listClientes_Sis").getCell(iRow,0),
                function(){
                    setMaxLengthToTextNumDoc($("#txtHIdInputTipDocSelBSCl_Sis").val(), $("#txtHIdInputSelBSCl_Sis").val());
                    var longitud = $($("#txtHIdInputSelBSCl_Sis").val()).attr("maxlength");
                    if($($("#txtHIdInputSelBSCl_Sis").val()).val().length >longitud){
                        $($("#txtHIdInputSelBSCl_Sis").val()).val("");
                    }
                }
            );
            if($("#txtHIdBtnBSCl_Sis").val().length!==0){
                $($("#txtHIdBtnBSCl_Sis").val()).click();
            }            
            if($("#txtHIdSigBSCl_Sis").val().length!==0){
                $($("#txtHIdSigBSCl_Sis").val()).focus();
            }
            $("#dialogo-seleccionCliente").dialog("close");
            //limpiarDatosBSD_Sis();
        }        
    });
    $.addBtnImprimir("#listClientes_Sis");
}


function asignarEventosBSD_Cat(){
    $("#rbtNombreBSD_Cat").click(function(){
        if($("#rbtNombreBSD_Cat").prop("checked")===true){
            setMensaje("#mensajeBSD_Cat", "INGRESE NOMBRE. DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES", 1);
            $("#div_2_BSD_Cat").hide();            
            $("#div_1_BSD_Cat").fadeIn();
            $("#div_2_BSD_Cat :input").val("");
            $("#txt_NombreClienteBSD_Cat").focus();
        }
    });
    $("#rbtDireccionBSD_Cat").click(function(){
        if($("#rbtDireccionBSD_Cat").prop("checked")===true){
            setMensaje("#mensajeBSD_Cat", "INGRESE DIRECCI&Oacute;N. DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES", 1);
            $("#div_1_BSD_Cat").hide();
            $("#div_2_BSD_Cat").fadeIn();
            $("#div_1_BSD_Cat :input").val("");
            $("#txt_DireccionBSD_Cat").focus();
        }
    });    
    $("#btnBuscarBSD_Cat").click(buscarClienteBSD_Cat);
}

function buscarClienteBSD_Cat(){
    var evaluacion = evaluaBusquedaClienteBSD_Cat();
    var tipoBusqueda = getTipoBusqClienteBSD_Cat();
    var dataToSend = {
        tipoBusqueda:tipoBusqueda,
        nombreCliente:$("#txt_NombreClienteBSD_Cat").val(),
        direccion:$("#txt_DireccionBSD_Cat").val()
    }
    if(evaluacion===true){
        ajaxGeneral("getCliente.htm",dataToSend, function(){
            adcoui("#btnBuscarBSD_Cat", false);
            setMensaje("#mensajeBSD_Cat", "BUSCANDO DATOS...", 1);
            $("#listClientes_Sis").clearGridData();
        },function(datar){
            ejecutarSuccessDefault(datar,function(msg,datat){                   
                var listaT = JSON.parse(datat);
                if(listaT.length===0){
                    setMensaje("#mensajeBSD_Cat", "NO SE ENCONTRARON COINCIDENCIAS", 2);
                }else{
                    setMensaje("#mensajeBSD_Cat", "SE HA ENCONTRADO "+listaT.length+ " COINCIDENCIA(S)", 2);    
                }
                $("#listClientes_Sis").jqGrid('setGridParam',{
                    data: listaT
                });
                $("#listClientes_Sis").trigger('reloadGrid');
            },function(msg){
                setMensaje("#mensajeBSD_Cat", msg, 3); 
            },function(msg){
                setMensaje("#mensajeBSD_Cat", msg, 4);
            });
        }, function(){}, function(){
            adcoui("#btnBuscarBSD_Cat", true); 
            $(pruebas[0].id).focus();
        }, false); 
    }
}

function evaluaBusquedaClienteBSD_Cat(){
    var tipoBusqueda = $('input[name=miRadiotipoBSD_Cat]:checked').val();
    pruebas = [];
    if(tipoBusqueda  == 1){
        pruebas.push({
            id:"#txt_NombreClienteBSD_Cat", 
            descripcion:"NOMBRE_CLIENTE"
        });
    }else if(tipoBusqueda  == 2){
        pruebas.push({
            id:"#txt_DireccionBSD_Cat",
            descripcion:"DIRECCION"
        });
    }
    var mensaje = evaluarCamposVacios(pruebas,null,null,true);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeBSD_Cat", "CAMPOS FALTANTES: "+mensaje,3,true);
        return false;
    }else{
        if(tipoBusqueda==1 && $.trim($('#txt_NombreClienteBSD_Cat').val()).length<NUMEROCARACTERESMINIMOBUSQ){
            setMensaje("#mensajeBSD_Cat", "EL PAR\xc1METRO DE B\xdaSQUEDA DEBE TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
            $('#txt_NombreClienteBSD_Cat').focus();
            return false;
        }
        return true;
    }
}

function getTipoBusqClienteBSD_Cat(){
    return $("input[name='miRadiotipoBSD_Cat']:checked").val();
}

function limpiarDatosBSCl_Sis(){
    $("#txtHIdInputSelBSCl_Sis").val("");
    $("#txtHIdInputTipDocSelBSCl_Sis").val("");
    $("#txtHIdInputDescTipDocSelBSCl_Sis").val("");
    $("#txtHIdBtnBSCl_Sis").val("");
    $("#txtHIdSigBSCl_Sis").val("");
    $("#txtHIdUltimoCheckBSCl_Sis").val($("input[name=miRadiotipoBSD_Cat]:checked").attr("id"));
//    $("#listClientes_Sis").clearGridData();
}