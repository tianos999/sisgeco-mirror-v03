function inicializar_sis_busqueda_suministro_unificada(listaProvincias_BSU,usuarioProvincia, usuarioDistrito,listaTipoDocumentoCliente, listaGrupos){
    $("#rbtNumInscripcion_BSU").click(function(){
        if($("#rbtNumInscripcion_BSU").is(":checked")){
            $("#mensajeBusquedaSuministro_BSU").html("<span class='lbinfo'>INGRESE SUMINISTRO</span>");
            $("#div_1_BusquedaSuministro_BSU").fadeIn();
            $("#div_2_BusquedaSuministro_BSU").hide();
            $("#div_3_BusquedaSuministro_BSU").hide();
            $("#div_4_BusquedaSuministro_BSU").hide();
            $("#div_5_BusquedaSuministro_BSU").hide();
            $("#txt_numInscripcion_BSU").focus();            
            $(".class_div2_BSU").val("");
            $(".class_div3_BSU").val("");
            $(".class_div4_BSU").val("");
            cargarTablaSuministros_BSU();
        }
    });
    $("#rbtCodCatastral_BSU").click(function(){
        if($("#rbtCodCatastral_BSU").is(":checked")){
            $("#mensajeBusquedaSuministro_BSU").html("<span class='lbinfo'>INGRESE C&Oacute;DIGO CATASTRAL</span>");
            $("#div_1_BusquedaSuministro_BSU").hide();
            $("#div_2_BusquedaSuministro_BSU").fadeIn();
            $("#div_3_BusquedaSuministro_BSU").hide();
            $("#div_4_BusquedaSuministro_BSU").hide();
            $("#div_5_BusquedaSuministro_BSU").hide();
            seleccionaProvinciaDistrito_BSU(listaProvincias_BSU,usuarioProvincia, usuarioDistrito);
            cargarTablaSuministros_BSU();
            $(".class_div1_BSU").val("");
            $(".class_div3_BSU").val("");
            $(".class_div4_BSU").val(""); 
            $(".class_div5_BSU").val(""); 
        }
    });
    $("#rbtDirecc_BSU").click(function(){
        if($("#rbtDirecc_BSU").is(":checked")){
            $("#mensajeBusquedaSuministro_BSU").html("<span class='lbinfo'>INGRESE NOMBRE Y/O DIRECCI&Oacute;N</span>");
            $("#div_1_BusquedaSuministro_BSU").hide();
            $("#div_2_BusquedaSuministro_BSU").hide();
            $("#div_3_BusquedaSuministro_BSU").fadeIn();
            $("#div_4_BusquedaSuministro_BSU").hide();
            $("#div_5_BusquedaSuministro_BSU").hide();
            $("#txtNombre_BSU").focus();
            cargarTablaSuministros_BSU();
            $(".class_div1_BSU").val("");
            $(".class_div2_BSU").val("");
            $(".class_div4_BSU").val("");
            $(".class_div5_BSU").val(""); 
        }
    });
    $("#rbtDocumento_BSU").click(function(){
        if($("#rbtDocumento_BSU").is(":checked")){
            $("#mensajeBusquedaSuministro_BSU").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DOCUMENTO</span>");
            $("#div_1_BusquedaSuministro_BSU").hide();
            $("#div_2_BusquedaSuministro_BSU").hide();
            $("#div_3_BusquedaSuministro_BSU").hide();
            $("#div_4_BusquedaSuministro_BSU").fadeIn();
            $("#div_5_BusquedaSuministro_BSU").hide();
            $("#txt_TipoDocumento_BSU").focus();
            cargarTablaSuministros_BSU();
            $(".class_div1_BSU").val("");
            $(".class_div2_BSU").val("");
            $(".class_div3_BSU").val("");
            $(".class_div5_BSU").val(""); 
        //            verificarTipoDocCliente(data.idTipoDocumento,"#txtDocReprISS_Mac",".trPersonaReprISS_Mac",".trInstitucionSoliISS_Mac");
        }
    });
    $("#rbtGrupo_BSU").click(function(){
        if($("#rbtGrupo_BSU").is(":checked")){
            $("#mensajeBusquedaSuministro_BSU").html("<span class='lbinfo'>INGRESE GRUPO</span>");
            $("#div_1_BusquedaSuministro_BSU").hide();
            $("#div_2_BusquedaSuministro_BSU").hide();
            $("#div_3_BusquedaSuministro_BSU").hide();
            $("#div_4_BusquedaSuministro_BSU").hide();
            $("#div_5_BusquedaSuministro_BSU").fadeIn();
            $("#txt_IdGrupo_BSU").focus();
            cargarTablaSuministros_BSU();
            $(".class_div1_BSU").val("");
            $(".class_div2_BSU").val("");
            $(".class_div3_BSU").val("");
            $(".class_div4_BSU").val(""); 
        }
    });
  
    $("#btn_buscarSuministro_BSU").click(function(){
        var tipo_busq=0;
        var compPredio__BSU;
        if($("#rbtNumInscripcion_BSU").is(":checked")){
            compPredio__BSU = [{
                id:"#txt_numInscripcion_BSU" , 
                descripcion : "NUM_INSCRIPCION"
            }];
            tipo_busq=1;  
        }
        if($("#rbtCodCatastral_BSU").is(":checked")){
            compPredio__BSU = [
            {
                id:"#txt_idProvincia_BSU" , 
                descripcion : "PROVINCIA"
            },

            {
                id:"#txt_idDistrito_BSU" , 
                descripcion : "DISTRITO"
            },

            {
                id:"#txt_idSector_BSU" , 
                descripcion : "SECTOR"
            },

            {
                id:"#txt_idManzana_BSU" , 
                descripcion : "MANZANA"
            }];
            tipo_busq=2;
        }
        
        if($("#rbtDirecc_BSU").is(":checked")){
            if($.trim($("#txtNombre_BSU").val()).length==0 && $.trim($("#txtDireccion_BSU").val()).length==0){
                compPredio__BSU = [
                {
                    id:"#txt_direccion_BSU" ,
                    descripcion : "INGRESE_AL_MENOS_UN_PARAMETRO_DE_BUSQUEDA"
                }];
            }            
            tipo_busq=3;
        }
        if($("#rbtDocumento_BSU").is(":checked")){
            compPredio__BSU = [
            {
                id:"#txt_TipoDocumento_BSU" ,
                descripcion : "TIPO_DOCUMENTO"
            },
            {
                id:"#txt_NumeroDocumento_BSU" ,
                descripcion : "N&Uacute;MERO_DOCUMENTO"
            }
            ];            
            tipo_busq=4;
        }
        if($("#rbtGrupo_BSU").is(":checked")){
            compPredio__BSU = [
            {
                id:"#txt_IdGrupo_BSU" ,
                descripcion : "GRUPO"
            }
          
            ];            
            tipo_busq=5;
        }
        var mensaje = evaluarCamposVacios(compPredio__BSU);
        if($.trim(mensaje).length!=0){
            $("#mensajeBusquedaSuministro_BSU").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            
            var data={
                numInscripcion:$("#txt_numInscripcion_BSU").val()==''?"0":$.trim($("#txt_numInscripcion_BSU").val()),
                idProvincia:$("#txt_idProvincia_BSU").val()==''?usuarioProvincia:$.trim($("#txt_idProvincia_BSU").val()),
                idDistrito:$("#txt_idDistrito_BSU").val()==''?usuarioDistrito:$.trim($("#txt_idDistrito_BSU").val()),
                idSector:$("#txt_idSector_BSU").val()==''?"0":$.trim($("#txt_idSector_BSU").val()),
                idManzana:$("#txt_idManzana_BSU").val()==''?"0":$.trim($("#txt_idManzana_BSU").val()),
                idLote:$("#txt_idLote_BSU").val()==''?"0":$.trim($("#txt_idLote_BSU").val()),
                idSublote:$("#txt_idSubLote_BSU").val()==''?"0":$.trim($("#txt_idSubLote_BSU").val()),
                nombreUsuarioSuministro:$.trim($("#txtNombre_BSU").val()),
                direccionSuministro:$.trim($("#txtDireccion_BSU").val()),
                tipoDocumento: $.trim($("#txt_TipoDocumento_BSU").val()),
                numeroDocumento: $.trim($("#txt_NumeroDocumento_BSU").val()),
                numeroGrupo: $.trim($("#txt_IdGrupo_BSU").val()),
                tipo_busq:tipo_busq
            }
            ajaxGeneral("buscarSuministro_BSU.htm",data, function(){
                $("#btn_buscarSuministro_BSU").blur();
                $("#mensajeBusquedaSuministro_BSU").html("<span class='lbinfo2'>BUSCANDO DATOS...</span>");
                $("#btn_buscarSuministro_BSU").button("option","disabled",true);
                $("#listSuministros_BSU").clearGridData();
            },function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    var data = JSON.parse(datat);
                    var isMax = data.isMax;
                    var listaT = data.lista;
                    var msj="";
                    if(eval(isMax)){
                        msj = ". EN LA TABLA SOLO SE MUESTRAN LOS 100 PRIMEROS, IMPRIMA EL REPORTE PARA "
                        + "OBTENER EL TOTAL DE SUMINISTROS</span>";
                        $("#mensajeBusquedaSuministro_BSU").html(msg.split("</span>")[0]+""+msj);
                    //$("#btnImprimirReporteCSCC_Cat").button("option","disabled",false);
                    }else{
                        $("#mensajeBusquedaSuministro_BSU").html(msg);
                    }
                    
                    for(var i in listaT){
                        if(listaT[i].habilitado){
                            listaT[i].habilitado = "ACTIVO";
                        }else{
                            listaT[i].habilitado = "ANULADO";
                        }
                    }
                    $("#listSuministros_BSU").jqGrid('setGridParam',{
                        data: listaT
                    });
                    $("#listSuministros_BSU").trigger('reloadGrid');                       
                },function(msg){
                    $("#mensajeBusquedaSuministro_BSU").html(msg);                    
                },function(msg){
                    $("#mensajeBusquedaSuministro_BSU").html(msg);
                });
            }, function(){}, function(){
                $("#btn_buscarSuministro_BSU").button("option","disabled",false);
                $("#txt_numInscripcion_BSU").focus();
            }, false); 
        }
          
    });
    cargaDataAutoComp(listaTipoDocumentoCliente, "#txt_TipoDocumento_BSU", "#txt_TipoDocumentoDesc_BSU", "#txt_NumeroDocumento_BSU", function(){
        setMaxLengthToTextNumDoc("#txt_TipoDocumento_BSU","#txt_NumeroDocumento_BSU");
    }, 1, '3007');
    cargaDataAutoComp(listaGrupos, "#txt_IdGrupo_BSU", "#txt_DescGrupo_BSU", "#btn_buscarSuministro_BSU",null,null,null,function(){
        obtenerGrupos( "#txt_IdGrupo_BSU", "#txt_DescGrupo_BSU", "#btn_buscarSuministro_BSU");
    });
//    $("#txt_IdGrupo_BSU").keypress(function(event){   
//            var tecla = event.keyCode;
//            if(tecla == 115){
//                actualizarListaRutasLecturaRS_Cat(suministroRS_Cat.to_predio.idProvi, suministroRS_Cat.to_predio.idDistri, suministroRS_Cat.to_predio.sectorComercial);       
//            }        
//        });
}
function cargarTablaSuministros_BSU(datar){
    $("#id_tabla_Suministros_BSU").html("<table id='listSuministros_BSU'></table><div id='plistSuministros_BSU'></div>");
    jQuery("#listSuministros_BSU").jqGrid({
        data:datar,
        datatype: "local",
        height: 'auto',
        width:700,
        rowNum: 10,
        rowList: [10],
        colNames:['Suministro','Tipo Suministro','Cod. Catastral','Cliente', 'Direccion','Estado'],
        colModel:[
        {
            name:'num_inscripcion',
            index:'num_inscripcion',
            width:2,
            sorttype:"int",
            align:'center'
        },

        {
            name:'tipo_suministro',
            index:'tipo_suministro',
            width:3,
            align:'center'
        },

        {
            name:'cod_catastral',
            index:'cod_catastral', 
            width:4, 
            align:'center'
        },

        {
            name:'nom_completo', 
            index:'nom_completo', 
            width:6, 
            align:'left'
        },

        {
            name:'direccion', 
            index:'direccion', 
            width:6, 
            align:'left'
        },
        {
            name:'habilitado', 
            index:'habilitado', 
            width:2, 
            align:'center'
        },
        ],
        pager: "#plistSuministros_BSU",
        viewrecords: true,
        hidegrid: false, 
        sortname: 'cod_catastral',
        caption: "Tabla Suministros"
    });
    $.addBtnImprimir("#listSuministros_BSU");
}
function after_ready_sis_busqueda_suministro_unificada(){
    $("#div_2_BusquedaSuministro_BSU").hide();
    $("#div_3_BusquedaSuministro_BSU").hide();
    $("#div_4_BusquedaSuministro_BSU").hide();
    $("#div_5_BusquedaSuministro_BSU").hide();

    saltoSiguiente("#txt_numInscripcion_BSU", "#btn_buscarSuministro_BSU",'num');
    saltoSiguiente("#txt_idLote_BSU", "#txt_idSubLote_BSU");
    saltoSiguiente("#txt_idSubLote_BSU", "#btn_buscarSuministro_BSU");
    saltoSiguiente("#txt_direccion_BSU", "#btn_buscarSuministro_BSU");
    saltoSiguiente("#txtNombre_BSU", "#txtDireccion_BSU");
    saltoSiguiente("#txtDireccion_BSU", "#btn_buscarSuministro_BSU");
    saltoSiguiente("#txt_TipoDocumento_BSU", "#txt_NumeroDocumento_BSU");
    saltoSiguiente("#txt_NumeroDocumento_BSU", "#btn_buscarSuministro_BSU");
    saltoSiguiente("#txt_IdGrupo_BSU", "#btn_buscarSuministro_BSU");
    $("#btn_buscarSuministro_BSU").button();
    estilizaBoton("#btn_buscarSuministro_BSU", BTN.BUSCAR);
    buscaEscogeSuministro({
        input:"#txt_numInscripcion_BSU",
        btn:"#btn_buscarSuministro_BSU"
    });
    cargarTablaSuministros_BSU();
    $("#txt_numInscripcion_BSU").focus(); 
}
function seleccionaProvinciaDistrito_BSU(listaProvinciasSumistro,usuarioProvincia, usuarioDistrito){
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasSumistro,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txt_idProvincia_BSU",
        descCompProvincia : "#txt_descProvincia_BSU",
        idCompDistrito : "#txt_idDistrito_BSU",
        descCompDistrito : "#txt_descDistrito_BSU",            
        idCompSiguiente : "#txt_idSector_BSU",
        funcionDistrito : funcionAutoCompDistrito_BSU
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompDistrito_BSU(idProvincia){
    return  function(idDistrito){                
        obtenerSectorComercial(idProvincia, idDistrito,"#txt_idSector_BSU", "#txt_descSector_BSU", "#txt_idManzana_BSU",
            function(idSectorComercial){
                obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txt_idManzana_BSU", "#txt_descManzana_BSU", "#txt_idLote_BSU");
            });
    }
}

