/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_sis_busquedaSeleccionSuministro(listaProvinciasBSS_Sis,usuarioProvincia, usuarioDistrito,listaTipoDocumentoCliente, listaGrupos,listaProvinciasEmpresa){
    $("#rbtNumInscripcionBSS_Sis").click(function(){
        if($("#rbtNumInscripcionBSS_Sis").is(":checked")){
            $("#mensajeBusquedaSuministroBSS_Sis").html("<span class='lbinfo'>INGRESE SUMINISTRO</span>");
            $("#div_1_BusquedaSuministroBSS_Sis").fadeIn();
            $("#div_2_BusquedaSuministroBSS_Sis").hide();
            $("#div_3_BusquedaSuministroBSS_Sis").hide();
            $("#div_4_BusquedaSuministroBSS_Sis").hide();
            $("#div_5_BusquedaSuministroBSS_Sis").hide();
            $("#txt_numInscripcionBSS_Sis").focus();            
            $(".class_div2BSS_Sis").val("");
            $(".class_div3BSS_Sis").val("");
            $(".class_div4BSS_Sis").val("");
//            cargarTablaSuministrosBSS_Sis();
        }
    });
    $("#rbtCodCatastralBSS_Sis").click(function(){
        if($("#rbtCodCatastralBSS_Sis").is(":checked")){
            $("#mensajeBusquedaSuministroBSS_Sis").html("<span class='lbinfo'>INGRESE C&Oacute;DIGO CATASTRAL</span>");
            $("#div_1_BusquedaSuministroBSS_Sis").hide();
            $("#div_2_BusquedaSuministroBSS_Sis").fadeIn();
            $("#div_3_BusquedaSuministroBSS_Sis").hide();
            $("#div_4_BusquedaSuministroBSS_Sis").hide();
            $("#div_5_BusquedaSuministroBSS_Sis").hide();
            seleccionaProvinciaDistritoBSS_Sis(listaProvinciasBSS_Sis,usuarioProvincia, usuarioDistrito);
//            cargarTablaSuministrosBSS_Sis();
            $(".class_div1BSS_Sis").val("");
            $(".class_div3BSS_Sis").val("");
            $(".class_div4BSS_Sis").val(""); 
            $(".class_div5BSS_Sis").val(""); 
        }
    });
    $("#rbtDireccBSS_Sis").click(function(){
        if($("#rbtDireccBSS_Sis").is(":checked")){
            $("#mensajeBusquedaSuministroBSS_Sis").html("<span class='lbinfo'>INGRESE NOMBRE Y/O DIRECCI&Oacute;N. DEBEN TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES</span>");
            $("#div_1_BusquedaSuministroBSS_Sis").hide();
            $("#div_2_BusquedaSuministroBSS_Sis").hide();
            $("#div_3_BusquedaSuministroBSS_Sis").fadeIn();
            $("#div_4_BusquedaSuministroBSS_Sis").hide();
            $("#div_5_BusquedaSuministroBSS_Sis").hide();
            $("#txtIdProvinciaBusquedaNombreDireccionBSS_Sis").focus();
//            $("#txtNombreBSS_Sis").focus();
//            cargarTablaSuministrosBSS_Sis();
            $(".class_div1BSS_Sis").val("");
            $(".class_div2BSS_Sis").val("");
            $(".class_div4BSS_Sis").val("");
            $(".class_div5BSS_Sis").val(""); 
        }
    });
    $("#rbtDocumentoBSS_Sis").click(function(){
        if($("#rbtDocumentoBSS_Sis").is(":checked")){
            $("#mensajeBusquedaSuministroBSS_Sis").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DOCUMENTO</span>");
            $("#div_1_BusquedaSuministroBSS_Sis").hide();
            $("#div_2_BusquedaSuministroBSS_Sis").hide();
            $("#div_3_BusquedaSuministroBSS_Sis").hide();
            $("#div_4_BusquedaSuministroBSS_Sis").fadeIn();
            $("#div_5_BusquedaSuministroBSS_Sis").hide();
            $("#txt_TipoDocumentoBSS_Sis").focus();
//            cargarTablaSuministrosBSS_Sis();
            $(".class_div1BSS_Sis").val("");
            $(".class_div2BSS_Sis").val("");
            $(".class_div3BSS_Sis").val("");
            $(".class_div5BSS_Sis").val(""); 
        //            verificarTipoDocCliente(data.idTipoDocumento,"#txtDocReprISS_Mac",".trPersonaReprISS_Mac",".trInstitucionSoliISS_Mac");
        }
    });
    $("#rbtGrupoBSS_Sis").click(function(){
        if($("#rbtGrupoBSS_Sis").is(":checked")){
            $("#mensajeBusquedaSuministroBSS_Sis").html("<span class='lbinfo'>INGRESE GRUPO</span>");
            $("#div_1_BusquedaSuministroBSS_Sis").hide();
            $("#div_2_BusquedaSuministroBSS_Sis").hide();
            $("#div_3_BusquedaSuministroBSS_Sis").hide();
            $("#div_4_BusquedaSuministroBSS_Sis").hide();
            $("#div_5_BusquedaSuministroBSS_Sis").fadeIn();
            $("#txt_IdGrupoBSS_Sis").focus();
//            cargarTablaSuministrosBSS_Sis();
            $(".class_div1BSS_Sis").val("");
            $(".class_div2BSS_Sis").val("");
            $(".class_div3BSS_Sis").val("");
            $(".class_div4BSS_Sis").val(""); 
        }
    });
  
    $("#btn_buscarSuministroBSS_Sis").click(function(){
        var tipo_busq=0;
        var compPredio_BSS_Sis;
        if($("#rbtNumInscripcionBSS_Sis").is(":checked")){
            compPredio_BSS_Sis = [{
                id:"#txt_numInscripcionBSS_Sis" , 
                descripcion : "SUMINISTRO"
            }];
            tipo_busq=TIPO_BUSQUEDA.INCRIPCION;  
        }else
        if($("#rbtCodCatastralBSS_Sis").is(":checked")){
            compPredio_BSS_Sis = [
            {
                id:"#txt_idProvinciaBSS_Sis" , 
                descripcion : "PROVINCIA"
            },

            {
                id:"#txt_idDistritoBSS_Sis" , 
                descripcion : "DISTRITO"
            },

            {
                id:"#txt_idSectorBSS_Sis" , 
                descripcion : "SECTOR"
            },

            {
                id:"#txt_idManzanaBSS_Sis" , 
                descripcion : "MANZANA"
            }];
            tipo_busq=TIPO_BUSQUEDA.NUM_CATASTRAL;
        }else        
        if($("#rbtDireccBSS_Sis").is(":checked")){
            if($.trim($("#txtNombreBSS_Sis").val()).length==0 && $.trim($("#txtDireccionBSS_Sis").val()).length==0){
                compPredio_BSS_Sis = [
                {
                    id:"#txtNombreBSS_Sis" ,
                    descripcion : "INGRESE_AL_MENOS_UN_PARAMETRO_DE_BUSQUEDA"
                }];
            }            
            tipo_busq=TIPO_BUSQUEDA.NOMBRE_DIRECCION;
        }else
        if($("#rbtDocumentoBSS_Sis").is(":checked")){
            compPredio_BSS_Sis = [
            {
                id:"#txt_TipoDocumentoBSS_Sis" ,
                descripcion : "TIPO_DOCUMENTO"
            },
            {
                id:"#txt_NumeroDocumentoBSS_Sis" ,
                descripcion : "N&Uacute;MERO_DOCUMENTO"
            }
            ];            
            tipo_busq=TIPO_BUSQUEDA.NUM_DOCUMENTO;
        }else
        if($("#rbtGrupoBSS_Sis").is(":checked")){
            compPredio_BSS_Sis = [
            {
                id:"#txt_IdGrupoBSS_Sis" ,
                descripcion : "GRUPO"
            }
          
            ];            
            tipo_busq=TIPO_BUSQUEDA.GRUPO;
        }
        var mensaje = evaluarCamposVacios(compPredio_BSS_Sis,null,null,true);
        if($.trim(mensaje).length!=0){
            $("#mensajeBusquedaSuministroBSS_Sis").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            if(tipo_busq==TIPO_BUSQUEDA.NOMBRE_DIRECCION){
                compPredio_BSS_Sis = [//Para evitar un valor nulo en la funcionComplete del ajaxGeneral
                {
                    id:"#txtNombreBSS_Sis" ,
                    descripcion : "INGRESE_AL_MENOS_UN_PARAMETRO_DE_BUSQUEDA"
                }];
                if($.trim($("#txtNombreBSS_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ && $.trim($("#txtDireccionBSS_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ){
                    setMensaje("#mensajeBusquedaSuministroBSS_Sis", "EL(LOS) PAR\xc1METRO(S) DE B\xdaSQUEDA DEBEN TENER M\xcdNIMO "+NUMEROCARACTERESMINIMOBUSQ+" CARACTERES",3,true);
                    ($.trim($("#txtNombreBSS_Sis").val()).length<NUMEROCARACTERESMINIMOBUSQ && $.trim($("#txtNombreBSS_Sis").val()).length>0)?$('#txtNombreBSS_Sis').focus():$("#txtDireccionBSS_Sis").focus();
                    return;
                }
            }//else{
                var data={
                    numInscripcion:$("#txt_numInscripcionBSS_Sis").val()==''?"0":$.trim($("#txt_numInscripcionBSS_Sis").val()),
                    idProvincia:$("#txt_idProvinciaBSS_Sis").val()==''?usuarioProvincia:$.trim($("#txt_idProvinciaBSS_Sis").val()),
                    idDistrito:$("#txt_idDistritoBSS_Sis").val()==''?usuarioDistrito:$.trim($("#txt_idDistritoBSS_Sis").val()),
                    idSector:$("#txt_idSectorBSS_Sis").val()==''?"0":$.trim($("#txt_idSectorBSS_Sis").val()),
                    idManzana:$("#txt_idManzanaBSS_Sis").val()==''?"0":$.trim($("#txt_idManzanaBSS_Sis").val()),
                    idLote:$("#txt_idLoteBSS_Sis").val()==''?"0":$.trim($("#txt_idLoteBSS_Sis").val()),
                    idSublote:$("#txt_idSubLoteBSS_Sis").val()==''?"0":$.trim($("#txt_idSubLoteBSS_Sis").val()),
                    nombreUsuarioSuministro:$.trim($("#txtNombreBSS_Sis").val()),
                    direccionSuministro:$.trim($("#txtDireccionBSS_Sis").val()),
                    tipoDocumento: $.trim($("#txt_TipoDocumentoBSS_Sis").val()),
                    numeroDocumento: $.trim($("#txt_NumeroDocumentoBSS_Sis").val()),
                    numeroGrupo: $.trim($("#txt_IdGrupoBSS_Sis").val()),
                    anulados:$("#chkAnuladoBSS_Sis").prop("checked"),
                    idProvinciaBusqueda:$.trim($("#txtIdProvinciaBusquedaNombreDireccionBSS_Sis").val()),
                    idDistritoBusqueda:$.trim($("#txtIdDistritoBusquedaNombreDireccionBSS_Sis").val()),
                    tipo_busq:tipo_busq
                };
                ajaxGeneral("buscarSuministro_BSU.htm",data, function(){
                    $("#btn_buscarSuministroBSS_Sis").blur();
                    $("#mensajeBusquedaSuministroBSS_Sis").html("<span class='lbinfo'>BUSCANDO DATOS...</span>");
                    $("#btn_buscarSuministroBSS_Sis").button("option","disabled",true);
                    $("#listSuministrosBSS_Sis").clearGridData();
                },function(datar){
                    ejecutarSuccessDefault(datar,function(msg,datat){
                        var data = JSON.parse(datat);
                        var isMax = data.isMax;
                        var listaT = data.lista;
                        var msj="";
                        if(eval(isMax)){
                            msj = ". EN LA TABLA SOLO SE MUESTRAN LOS 100 PRIMEROS, IMPRIMA EL REPORTE PARA "
                            + "OBTENER EL TOTAL DE SUMINISTROS</span>";
                            $("#mensajeBusquedaSuministroBSS_Sis").html(msg.split("</span>")[0]+""+msj);
                        //$("#btnImprimirReporteCSCC_Cat").button("option","disabled",false);
                        }else{
                            $("#mensajeBusquedaSuministroBSS_Sis").html(msg);
                        }

                        for(var i in listaT){
                            if(listaT[i].habilitado){
                                listaT[i].habilitado = "ACTIVO";
                            }else{
                                listaT[i].habilitado = "ANULADO";
                            }
                        }
                        $("#listSuministrosBSS_Sis").jqGrid('setGridParam',{
                            data: listaT
                        });
                        $("#listSuministrosBSS_Sis").trigger('reloadGrid');                       
                    },function(msg){
                        $("#mensajeBusquedaSuministroBSS_Sis").html(msg);                    
                    },function(msg){
                        $("#mensajeBusquedaSuministroBSS_Sis").html(msg);
                    },null,null,null,false);
                }, function(){}, function(){
                    $("#btn_buscarSuministroBSS_Sis").button("option","disabled",false);
                    $(compPredio_BSS_Sis[0].id).focus();
                }, false); 
            //}
        }
          
    });
    cargaDataAutoComp(listaTipoDocumentoCliente, "#txt_TipoDocumentoBSS_Sis", "#txt_TipoDocumentoDescBSS_Sis", "#txt_NumeroDocumentoBSS_Sis", function(){
        setMaxLengthToTextNumDoc("#txt_TipoDocumentoBSS_Sis","#txt_NumeroDocumentoBSS_Sis");
    }, 1, '3007');
    cargaDataAutoComp(listaGrupos, "#txt_IdGrupoBSS_Sis", "#txt_DescGrupoBSS_Sis", "#btn_buscarSuministroBSS_Sis",null,null,null,
        function(){obtenerGrupos("#txt_IdGrupoBSS_Sis", "#txt_DescGrupoBSS_Sis", "#btn_buscarSuministroBSS_Sis",false,true);}
    );
//    $("#txt_IdGrupoBSS_Sis").keypress(function(event){   
//            var tecla = event.keyCode;
//            if(tecla == 115){
//                actualizarListaRutasLecturaRS_Cat(suministroRS_Cat.to_predio.idProvi, suministroRS_Cat.to_predio.idDistri, suministroRS_Cat.to_predio.sectorComercial);       
//            }        
//        });
    cargaDataAutoComp(listaProvinciasEmpresa, "#txtIdProvinciaBusquedaNombreDireccionBSS_Sis", "#txtDescProvinciaBusquedaNombreDireccionBSS_Sis", "#txtIdDistritoBusquedaNombreDireccionBSS_Sis", 
        function(idProvincia){
            obtenerDistritos(idProvincia, 0, "#txtIdDistritoBusquedaNombreDireccionBSS_Sis","#txtDescDistritoBusquedaNombreDireccionBSS_Sis", "#txtNombreBSS_Sis", null);
        }, 1, null, null);
    verificarCambiosAC("#txtIdProvinciaBusquedaNombreDireccionBSS_Sis", ["#txtDescProvinciaBusquedaNombreDireccionBSS_Sis","#txtIdDistritoBusquedaNombreDireccionBSS_Sis", "#txtDescDistritoBusquedaNombreDireccionBSS_Sis"]);
}
function cargarTablaSuministrosBSS_Sis(datar){
    $("#id_tabla_SuministrosBSS_Sis").html("<table id='listSuministrosBSS_Sis'></table><div id='plistSuministrosBSS_Sis'></div>");
    jQuery("#listSuministrosBSS_Sis").jqGrid({        
        colNames:['Suministro','Tipo Suministro','Cod. Catastral','Cliente', 'Direccion','Estado'],
        colModel:[
        {
            name:'num_inscripcion',
            index:'num_inscripcion',
            width:70,
            sorttype:"int",
            align:'center'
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
        }
        ],
        data:datar,
        datatype: "local",
        width:650,
        height: '140px',
        rowNum: 10,
        rowList: [10],
        pager: "#plistSuministrosBSS_Sis",
        viewrecords: true,
        scrollrows : true,
        hidegrid: false, 
        sortname: 'cod_catastral',
        caption: "Tabla Suministros",
        shrinkToFit:false,
        ondblClickRow:function(rowid, iRow, iCol, e){           
            $($("#txtHIdInputSelBSS_Sis").val()).val($("#listSuministrosBSS_Sis").getCell(iRow,0));//0 por ser primera columna
            if($("#txtHIdBtnBSS_Sis").val().length!==0){
                $($("#txtHIdBtnBSS_Sis").val()).click();
            }            
            if($("#txtHIdSigBSS_Sis").val().length!==0){
                $($("#txtHIdSigBSS_Sis").val()).focus();
            }            
            $("#dialogo-seleccionSuministro").dialog("close");
            limpiarDatosBSS_Sis();
        }        
    });
    $.addBtnImprimir("#listSuministrosBSS_Sis");
}
function after_ready_sis_busquedaSeleccionSuministro(){
    $("#div_2_BusquedaSuministroBSS_Sis").hide();
    $("#div_3_BusquedaSuministroBSS_Sis").hide();
    $("#div_4_BusquedaSuministroBSS_Sis").hide();
    $("#div_5_BusquedaSuministroBSS_Sis").hide();

    saltoSiguiente("#txt_numInscripcionBSS_Sis", "#btn_buscarSuministroBSS_Sis",'num');
    saltoSiguiente("#txt_idLoteBSS_Sis", "#txt_idSubLoteBSS_Sis");
    saltoSiguiente("#txt_idSubLoteBSS_Sis", "#btn_buscarSuministroBSS_Sis");
    saltoSiguiente("#txt_direccionBSS_Sis", "#btn_buscarSuministroBSS_Sis");
    saltoSiguiente("#txtNombreBSS_Sis", "#txtDireccionBSS_Sis");
    saltoSiguiente("#txtDireccionBSS_Sis", "#btn_buscarSuministroBSS_Sis");
    saltoSiguiente("#txt_TipoDocumentoBSS_Sis", "#txt_NumeroDocumentoBSS_Sis");
    saltoSiguiente("#txt_NumeroDocumentoBSS_Sis", "#btn_buscarSuministroBSS_Sis");
    saltoSiguiente("#txt_IdGrupoBSS_Sis", "#btn_buscarSuministroBSS_Sis");
    $("#btn_buscarSuministroBSS_Sis").button();
    estilizaBoton("#btn_buscarSuministroBSS_Sis", BTN.BUSCAR);
    $("#txt_numInscripcionBSS_Sis").keypress(function(e){
        if((e.which || e.keyCode)== 27){
            $("#dialogo-seleccionSuministro").dialog("close");
            $($("#txtHIdInputSelBSS_Sis").val()).focus();
        }
    })

    cargarTablaSuministrosBSS_Sis();
}
function seleccionaProvinciaDistritoBSS_Sis(listaProvinciasSumistro,usuarioProvincia, usuarioDistrito){
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasSumistro,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txt_idProvinciaBSS_Sis",
        descCompProvincia : "#txt_descProvinciaBSS_Sis",
        idCompDistrito : "#txt_idDistritoBSS_Sis",
        descCompDistrito : "#txt_descDistritoBSS_Sis",            
        idCompSiguiente : "#txt_idSectorBSS_Sis",
        funcionDistrito : funcionAutoCompDistritoBSS_Sis
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompDistritoBSS_Sis(idProvincia){
    return  function(idDistrito){                
        obtenerSectorComercial(idProvincia, idDistrito,"#txt_idSectorBSS_Sis", "#txt_descSectorBSS_Sis", "#txt_idManzanaBSS_Sis",
            function(idSectorComercial){
                obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txt_idManzanaBSS_Sis", "#txt_descManzanaBSS_Sis", "#txt_idLoteBSS_Sis");
            });
    };
}

function limpiarDatosBSS_Sis(){
    $("#txtHIdInputSelBSS_Sis").val("");
    $("#txtHIdSigBSS_Sis").val("");
    $("#txtHIdBtnSigBSS_Sis").val("");
    $("#txtHIdUltimoCheckBSS_Sis").val($("input[name=miRadiotipoBSS_Sis]:checked").attr("id"));
//    $("#listSuministrosBSS_Sis").clearGridData();    
}