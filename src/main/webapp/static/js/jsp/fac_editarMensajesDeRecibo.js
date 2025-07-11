function inicia_fac_editarMensajesDeRecibo(listaProvincias, provinciaUsuario,distritoUsuario,objPeriodo){
    $("#div_2_EMR_Fact").hide();
    $("#div_3_EMR_Fact").hide();     
    $("#tablaCajaMensajesEMR_fac").hide();
    crearComponentesEMR_Fact(listaProvincias, provinciaUsuario, distritoUsuario,objPeriodo);    
    asignarEventosEMR_Fact(provinciaUsuario,distritoUsuario);    
    $("#txt_numInscripcionEMR_Fact").focus();
}

function setFocusCheckEMR_Fact(){
    var disabledprov = $("#txt_idProvinciaEMR_Fact").is(":disabled");
    var disableddist = $("#txt_idDistritoEMR_Fact").is(":disabled");
    var componente = "#txt_idProvinciaEMR_Fact";    
    if(disabledprov===true){
        componente = "#txt_idDistritoEMR_Fact";
    }
    if(disableddist===true){
        componente = "#txt_idSectorEMR_Fact";
    }
    $(componente).focus();
}

function asignarEventosEMR_Fact(provinciaUsuario,distritoUsuario){
    saltoSiguiente("#txt_idLoteEMR_Fact", "#txt_idSubLoteEMR_Fact",'num');
    saltoSiguiente("#txt_idManzanaEMR_Fact", "#txt_idLoteEMR_Fact",'num');    
    saltoSiguiente("#txt_numInscripcionEMR_Fact", "#btn_buscarRecibosEditarMensaje_EMR_Fact", 'num');
    saltoSiguiente("#txt_idLoteEMRango_Fact", "#btn_buscarRecibosEditarMensaje_EMR_Fact", 'num');
    buscaEscogeSuministro({
        input:'#txt_numInscripcionEMR_Fact',
        btn:'#btn_buscarRecibosEditarMensaje_EMR_Fact'
    });
    $("#rbtNumInscrip_emr").click(function(){
        if($("#rbtNumInscrip_emr").is(":checked")){
            $("#mensajeEMR_Fact").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N</span>");            
            $("#div_2_EMR_Fact").hide();
            $(".op_3_xZona_EMR_Fact").hide();
            $("#div_1_EMR_Fact").show();
            $(".clasCajasCodCatastral").val("");
            $("#tablaCajaMensajesEMR_fac").hide();
            $("#txt_numInscripcionEMR_Fact").focus();
            creaTablaEditarMensajesDeRecibo();
            $("#tablaCajaMensajesEMR_fac").hide();
        }
    }); 
    $("#rbtCodCatastral_emr").click(function(){
        $("#mensajeEMR_Fact").html("<span class='lbinfo'>SELECCIONE PAR&Aacute;METROS</span>");
        creaTablaEditarMensajesDeRecibo();
        $("#div_1_EMR_Fact").hide();
        $(".op_3_xZona_EMR_Fact").hide();
        $(".busq_1_2_EMR_Fact").show();
        $("#lblSectorEMR_Fact").text("SECTOR");
        $("#lblManzanaEMR_Fact").text("MANZANA");
        $("#lblLoteEMR_Fact").text("LOTE");
        saltoSiguiente("#txt_idLoteEMR_Fact", "#btn_buscarRecibosEditarMensaje_EMR_Fact", 'num');
        $("#lbl_idLoteRngEMR_Fact").hide();
        $("#txt_idLoteEMRango_Fact").hide();
        $("#div_2_EMR_Fact").show();
        $("#tablaCajaMensajesEMR_fac").hide();
        setFocusCheckEMR_Fact();
    });
    
    $("#rbtRangoCodCatastral_emr").click(function(){
        $("#mensajeEMR_Fact").html("<span class='lbinfo'>SELECCIONE PAR&Aacute;METROS</span>");
        creaTablaEditarMensajesDeRecibo();
        $("#lblSectorEMR_Fact").text("(*)SECTOR");
        $("#lblManzanaEMR_Fact").text("(*)MANZANA");
        $("#lblLoteEMR_Fact").text("(*)LOTE I");
        $("#lbl_idLoteRngEMR_Fact").text("(*)LOTE F");
        saltoSiguiente("#txt_idLoteEMR_Fact", "#txt_idLoteEMRango_Fact", 'num');
        $("#div_1_EMR_Fact").hide();
        $("#div_2_EMR_Fact").hide();
        $(".op_3_xZona_EMR_Fact").hide();
        $(".busq_1_2_EMR_Fact").show();
        $("#lbl_idLoteRngEMR_Fact").show();
        $("#txt_idLoteEMRango_Fact").show();    
        $("#div_2_EMR_Fact").show();
        $("#tablaCajaMensajesEMR_fac").hide();
        setFocusCheckEMR_Fact();
    });
    $("#rbtZona_emr").click(function(){
        $("#mensajeEMR_Fact").html("<span class='lbinfo'>SELECCIONE PAR&Aacute;METROS</span>");
        creaTablaEditarMensajesDeRecibo();
        $("#div_1_EMR_Fact").hide();
        $("#div_2_EMR_Fact").hide();
        $(".busq_1_2_EMR_Fact").hide();
        $(".op_3_xZona_EMR_Fact").show();
        $("#div_2_EMR_Fact").show();
        $(".clasCajasEMR_Fact").val("");
        $("#tablaCajaMensajesEMR_fac").hide();
        $("#txt_idDistritoEMR_Fact").focus();
    });
    $("#btn_buscarRecibosEditarMensaje_EMR_Fact").click(function(){
        var dataToCheck  = obtenerDataAVerificarEMR_Fact();
        var tipo_busq= dataToCheck.tipo_busq;
        var compPredio_AP_Cat = dataToCheck.compPredio_AP_Cat;        
        var mensaje = evaluarCamposVacios(compPredio_AP_Cat);
        if($.trim(mensaje).length!=0){
            $("#mensajeEMR_Fact").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
            return;
        }
        
        if(tipo_busq==3){
            var loteInicio= parseInt($("#txt_idLoteEMR_Fact").val());
            var loteFin= parseInt($("#txt_idLoteEMRango_Fact").val());
            if(loteInicio>=loteFin){
                $("#mensajeEMR_Fact").html("<span class='lbFracaso'>LOTE DE INICIO NO PUEDE SER MAYOR O IGUAL A LOTE DE FIN</span>");
                $("#txt_idLoteEMRango_Fact").focus();
                return;
            }           
        }     
        $("#txtHPeriodoMesEMR_Fact").val($("#txtMesEMR_Fact").val());
        var data={
            num_inscripcion:$("#txt_numInscripcionEMR_Fact").val(),
            periodo_anio:$("#txtAnioEMR_Fact").val(),
            periodo_mes:$("#txtMesEMR_Fact").val(),
            idProvincia:$("#txt_idProvinciaEMR_Fact").val()==''?provinciaUsuario:$.trim($("#txt_idProvinciaEMR_Fact").val()),
            idDistrito:$("#txt_idDistritoEMR_Fact").val()==''?distritoUsuario:$.trim($("#txt_idDistritoEMR_Fact").val()),
            idCiclo:$("#txtIdCicloEMR_Fact").val(),
            idSector:$("#txt_idSectorEMR_Fact").val()==''?"0":$.trim($("#txt_idSectorEMR_Fact").val()),
            idManzana:$("#txt_idManzanaEMR_Fact").val()==''?"0":$.trim($("#txt_idManzanaEMR_Fact").val()),
            idLote:$("#txt_idLoteEMR_Fact").val()==''?"0":$.trim($("#txt_idLoteEMR_Fact").val()),
            idSublote:$("#txt_idSubLoteEMR_Fact").val()==''?"0":$.trim($("#txt_idSubLoteEMR_Fact").val()),                
            idLote_f:$("#txt_idLoteEMRango_Fact").val()==''?"0":$.trim($("#txt_idLoteEMRango_Fact").val()),
            idSublote_f:$("#txt_idSubLoteEMRango_Fact").val()==''?"0":$.trim($("#txt_idSubLoteEMRango_Fact").val()),
            numZona:$("#txtNumZonaEMR_Fact").val()==''?"0":$.trim($("#txtNumZonaEMR_Fact").val()),
            tipo_busq_emf:tipo_busq
        }
        ajaxGeneral("buscarRecibosFacturacionEdicionMensajes.htm",data, function(){
            $("#btn_buscarRecibosEditarMensaje_EMR_Fact").blur();
            $("#mensajeEMR_Fact").html("<span class='lbinfo2'>CARGANDO DATOS...</span>");
            $("#btn_buscarRecibosEditarMensaje_EMR_Fact").button("option","disabled",true);
        },function(datar){
            ejecutarSuccessDefault(datar,function(msg,miData){
                $("#mensajeEMR_Fact").html(msg);
                var datat=JSON.parse(miData);
                if(datat.length>0){
                    for(var i in datat){
                        datat[i].numRecibo="<span class='lbinfo'>"+datat[i].numRecibo+"</span>";
                    }
                    cargaTablaEditarMensajesDeRecibo(datat);
                    $("#tablaCajaMensajesEMR_fac").hide();
                }               
            },function(msg){
                $("#mensajeEMR_Fact").html(msg);
                creaTablaEditarMensajesDeRecibo();
                if(tipo_busq=='1'){
                    $("#txt_numInscripcionEMR_Fact").focus();
                }else{
                    setFocusCheckEMR_Fact();
                }
            },function(msg){
                $("#mensajeEMR_Fact").html(msg);
            });
        }, function(){}, function(){
            $("#btn_buscarRecibosEditarMensaje_EMR_Fact").button("option","disabled",false);
        }, false); 
        
    });
    
    $("#btn_guardarMensajes_EMR_Fact").click(function(){        
        var data = $("#listMensajesRecibosFacturacion").getGridParam('data');
        var flag = false;
        if(!$("#txaMensajeBasicoEMR_fac").is(":disabled")){
            flag = true;
        }
        if(!$("#txaMensajeAvisoEMR_fac").is(":disabled")){
            flag = true;
        }
        if(!$("#txaMensajeEspecialEMR_fac").is(":disabled")){
            flag = true;
        }
        if(!$("#txaMensajeDirigidoEMR_fac").is(":disabled")){
            flag = true;
        }
        
        if(data!=null && flag){
            $("#mensajeEMR_Fact").html("");
            $("#dialog_editarMensajesDeRecibo_fac").dialog("open");                    
        }else{
            setMensaje("#mensajeEMR_Fact","NO HAY CAMBIOS QUE GUARDAR",3);
        }                
    });
}

function obtenerDataAVerificarEMR_Fact(){
    var dataCheck = {};
    dataCheck.compPredio_AP_Cat=[];
    dataCheck.compPredio_AP_Cat.push({
        id:"#txtMesEMR_Fact",
        descripcion:"MES"
    },{
        id:"#txtAnioEMR_Fact",
        descripcion:"A&Ntilde;O"
    });
    if($("#rbtNumInscrip_emr").is(":checked")){
        dataCheck.compPredio_AP_Cat.push({
            id:"#txt_numInscripcionEMR_Fact" , 
            descripcion : "NUM_INSCRIPCION"
        });
        dataCheck.tipo_busq=1;  
    }
    if($("#rbtCodCatastral_emr").is(":checked")){
        dataCheck.compPredio_AP_Cat.push(
        {
            id:"#txt_idProvinciaEMR_Fact" , 
            descripcion : "PROVINCIA"
        },

        {
            id:"#txt_idDistritoEMR_Fact" , 
            descripcion : "DISTRITO"
        },
        {
            id:"#txtIdCicloEMR_Fact",
            descripcion:"CICLO"
        });
        dataCheck.tipo_busq=2;
    }
    if($("#rbtRangoCodCatastral_emr").is(":checked")){
        dataCheck.compPredio_AP_Cat.push(
        {
            id:"#txt_idProvinciaEMR_Fact" , 
            descripcion : "PROVINCIA"
        },

        {
            id:"#txt_idDistritoEMR_Fact" , 
            descripcion : "DISTRITO"
        },
        {
            id:"#txtIdCicloEMR_Fact",
            descripcion:"CICLO"
        },
        {
            id:"#txt_idSectorEMR_Fact" , 
            descripcion : "SECTOR"
        });
    
        var mzn = $("#txt_idManzanaEMR_Fact").is(":disabled");
        if(mzn!==true){
            dataCheck.compPredio_AP_Cat.push({
                id:"#txt_idManzanaEMR_Fact" , 
                descripcion : "MANZANA"
            });
        }
    
        var lotei = $("#txt_idLoteEMR_Fact").is(":disabled");
        var lotef = $("#txt_idLoteEMRango_Fact").is(":disabled");
        if(lotei !== true && lotef !== true){
            dataCheck.compPredio_AP_Cat.push({
                id:"#txt_idLoteEMR_Fact" , 
                descripcion : "LOTE_INICIO"
            },                

            {
                id:"#txt_idLoteEMRango_Fact" , 
                descripcion : "LOTE_FIN"
            });
        }
        dataCheck.tipo_busq=3;
    }
    if($("#rbtZona_emr").is(":checked")){
        dataCheck.compPredio_AP_Cat.push(
        {
            id:"#txt_idProvinciaEMR_Fact" , 
            descripcion : "PROVINCIA"
        },

        {
            id:"#txt_idDistritoEMR_Fact" , 
            descripcion : "DISTRITO"
        },
        {
            id:"#txtIdCicloEMR_Fact",
            descripcion:"CICLO"
        },
        {
            id:"#txtNumZonaEMR_Fact",
            descripcion:"ZONA"
        });
        dataCheck.tipo_busq=4;
    }
    return dataCheck;
}

function crearComponentesEMR_Fact(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo){
    $("#btn_buscarRecibosEditarMensaje_EMR_Fact").button();
    $("#btn_guardarMensajes_EMR_Fact").button();
    estilizaBoton("#btn_buscarRecibosEditarMensaje_EMR_Fact", BTN.BUSCAR);
    estilizaBoton("#btn_guardarMensajes_EMR_Fact", BTN.GUARDAR);    
    creaTablaEditarMensajesDeRecibo();
    $("#txtHPeriodoMesEMR_Fact").val("");
    $("#txtHPeriodoAnioEMR_Fact").val("");
    crearPeriodo("#txtMesEMR_Fact", "#txtHPeriodoMesEMR_Fact", "#txtAnioEMR_Fact", "#txtHPeriodoAnioEMR_Fact", objPeriodo, "#txt_idProvinciaEMR_Fact");
    crearDialogMensajeConfirmacion( "#dialog_editarMensajesDeRecibo_fac" , null, function(){
        guardarMensajeReciboFacturacion(provinciaUsuario, distritoUsuario);
    }, 
    null, "\u00BF DESEA GUARDAR MENSAJE(S) ?"); 
    cargaDataAutoProvinciaDistritosFac_EMDE(listaProvincias,provinciaUsuario,distritoUsuario);
}

function guardarMensajeReciboFacturacion(provinciaUsuario, distritoUsuario){
    var tipo_busq=0;
    var miData = new Object();
    miData.mensajeBasico=esn($.trim($("#txaMensajeBasicoEMR_fac").val()));
    miData.mensajeAviso=esn($.trim($("#txaMensajeAvisoEMR_fac").val()));
    miData.mensajeEspecial=esn($.trim($("#txaMensajeEspecialEMR_fac").val()));
    miData.mensajeDirigido=esn($.trim($("#txaMensajeDirigidoEMR_fac").val()));
    miData.periodo_anio = $("#txtHPeriodoAnioEMR_Fact").val();
    miData.periodo_mes = $("#txtHPeriodoMesEMR_Fact").val();
    var data = $("#listMensajesRecibosFacturacion").getGridParam('data');
    if($("#rbtNumInscrip_emr").is(":checked")){
        tipo_busq=1;
        for(var i in data){
            miData.idCorrRecibo=data[i].idCorrRecibo;
        }
    }
    if($("#rbtCodCatastral_emr").is(":checked")){
        tipo_busq=2;
        miData.idProvincia=$("#txt_idProvinciaEMR_Fact").val()==''?provinciaUsuario:$.trim($("#txt_idProvinciaEMR_Fact").val());
        miData.idDistrito=$("#txt_idDistritoEMR_Fact").val()==''?distritoUsuario:$.trim($("#txt_idDistritoEMR_Fact").val());
        miData.idCiclo = $("#txtIdCicloEMR_Fact").val();
        miData.idSector=$("#txt_idSectorEMR_Fact").val()==''?"0":$.trim($("#txt_idSectorEMR_Fact").val());
        miData.idManzana=$("#txt_idManzanaEMR_Fact").val()==''?"0":$.trim($("#txt_idManzanaEMR_Fact").val());
        miData.idLote=$("#txt_idLoteEMR_Fact").val()==''?"0":$.trim($("#txt_idLoteEMR_Fact").val());
        miData.idSublote=$("#txt_idSubLoteEMR_Fact").val()==''?"0":$.trim($("#txt_idSubLoteEMR_Fact").val());
    }
    if($("#rbtRangoCodCatastral_emr").is(":checked")){
        tipo_busq=3;
        miData.idProvincia=$("#txt_idProvinciaEMR_Fact").val()==''?provinciaUsuario:$.trim($("#txt_idProvinciaEMR_Fact").val());
        miData.idDistrito=$("#txt_idDistritoEMR_Fact").val()==''?distritoUsuario:$.trim($("#txt_idDistritoEMR_Fact").val());
        miData.idCiclo = $("#txtIdCicloEMR_Fact").val();
        miData.idSector=$("#txt_idSectorEMR_Fact").val()==''?"0":$.trim($("#txt_idSectorEMR_Fact").val());
        miData.idManzana=$("#txt_idManzanaEMR_Fact").val()==''?"0":$.trim($("#txt_idManzanaEMR_Fact").val());
        miData.idLote=$("#txt_idLoteEMR_Fact").val()==''?"0":$.trim($("#txt_idLoteEMR_Fact").val());
        miData.idSublote=$("#txt_idSubLoteEMR_Fact").val()==''?"0":$.trim($("#txt_idSubLoteEMR_Fact").val());            
        miData.idLote_f=$("#txt_idLoteEMRango_Fact").val()==''?"0":$.trim($("#txt_idLoteEMRango_Fact").val());
        miData.idSublote_f=$("#txt_idSubLoteEMRango_Fact").val()==''?"0":$.trim($("#txt_idSubLoteEMRango_Fact").val());
    }
    if($("#rbtZona_emr").is(":checked")){
        tipo_busq=4;
        miData.idProvincia=$("#txt_idProvinciaEMR_Fact").val()==''?provinciaUsuario:$.trim($("#txt_idProvinciaEMR_Fact").val());
        miData.idDistrito=$("#txt_idDistritoEMR_Fact").val()==''?distritoUsuario:$.trim($("#txt_idDistritoEMR_Fact").val());
        miData.idCiclo = $("#txtIdCicloEMR_Fact").val();
        miData.numZona = $("#txtNumZonaEMR_Fact").val()==''?"0":$.trim($("#txtNumZonaEMR_Fact").val());
    }
    miData.tipoSave=tipo_busq;
    ajaxGeneral("guardarMensajesReciboFacturacion.htm", miData,
        function(){
            $("#btn_guardarMensajes_EMR_Fact").button('option','disabled',true);
            $("#mensajeEMR_Fact").html("");
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#mensajeEMR_Fact").html(msg);
                $(".clasTextArea_fac_EMR").attr("disabled", true);
            }, function(msg){
                $("#mensajeEMR_Fact").html(msg);
            }, function(msg){
                $("#mensajeEMR_Fact").html(msg);
            });
        },function(){}, function(){
            $("#btn_guardarMensajes_EMR_Fact").button('option','disabled',false);
            gotoHead();
        });
}
    
function creaTablaEditarMensajesDeRecibo(){
    $("#tablaEditarMensajesRecibosFacturacion_fac").html("<table id='listMensajesRecibosFacturacion'></table><div id='plistMensajesRecibosFacturacion'></div>");
    jQuery("#listMensajesRecibosFacturacion").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        rowNum: 10,
        rowList: [10,20,30],
        colNames:['RECIBO','TOTAL RECIBO', 'N&deg; INSC.','NOMBRE','MBASIC','MAVIS','MESPEC','MDIRIG','IDCORRECIBO'],
        colModel:[
        {
            name:'numRecibo',
            index:'numRecibo',
            width:100, 
            align:'center'
        },
        {
            name:'importeTotalRecibo',
            index:'importeTotalRecibo',
            width:50,
            align:'center'
        },
        {
            name:'numInscripcion',
            index:'numInscripcion',
            width:100,
            sorttype:"int",
            align:'center'
        },
        {
            name:'nombreUsuario',
            index:'nombreUsuario',
            width:350,
            align:'left'
        },
        {
            name:'msjBasico',
            index:'msjBasico',
            width:1,
            align:'left',
            hidden:true
        },
        {
            name:'msjAviso',
            index:'msjAviso',
            width:1,
            align:'left',
            hidden:true
        },
        {
            name:'msjEspecial',
            index:'msjEspecial',
            width:1,
            align:'left',
            hidden:true
        },
        {
            name:'msjDirigido',
            index:'msjDirigido',
            width:1,
            align:'left',
            hidden:true
        },
        {
            name:'idCorrRecibo',
            index:'idCorrRecibo',
            width:1,
            align:'left',
            hidden:true
        }
        ],
        pager: "#plistMensajesRecibosFacturacion",
        viewrecords: true,
        onSelectRow: function(id){
            $(".clasTextArea_fac_EMR").attr("disabled", false);
            var rowSelected = $(this).getRowData(id);                
            $("#txaMensajeBasicoEMR_fac").val(rowSelected.msjBasico);
            $("#txaMensajeAvisoEMR_fac").val(rowSelected.msjAviso);            
            $("#txaMensajeEspecialEMR_fac").val(rowSelected.msjEspecial);            
            $("#txaMensajeDirigidoEMR_fac").val(rowSelected.msjDirigido);            
            $("#tablaCajaMensajesEMR_fac").show();
        },
        groupingView : {
            groupField : ['numRecibo']
        },
        caption: "LISTA DE RECIBOS DE FACTURACI&Oacute;N"
    });
    $.addBtnImprimir("#listMensajesRecibosFacturacion");
}
function cargaTablaEditarMensajesDeRecibo(miData){
    $("#listMensajesRecibosFacturacion").clearGridData();
    $("#listMensajesRecibosFacturacion").jqGrid('setGridParam',{
        data: miData
    });
    $("#listMensajesRecibosFacturacion").trigger('reloadGrid');
}

function cargaDataAutoProvinciaDistritosFac_EMDE(listaProvincias, usuarioProvincia, usuarioDistrito){    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,         
        idCompProvincia : "#txt_idProvinciaEMR_Fact",
        descCompProvincia : "#txt_descProvinciaEMR_Fact",
        idCompDistrito : "#txt_idDistritoEMR_Fact",        
        descCompDistrito : "#txt_descDistritoEMR_Fact",
        idCompSiguiente : "#txtIdCicloEMR_Fact",
        funcionDistrito : funcionDistritoAutoCompFac_EMDE
            
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompFac_EMDE(idProvincia){   
    return function(idDistrito){
        $("#txt_idProvinciaEMRango_Fact").val($("#txt_idProvinciaEMR_Fact").val());
        $("#txt_descProvinciaEMRango_Fact").val($("#txt_descProvinciaEMR_Fact").val());
        $("#txt_idDistritoEMRango_Fact").val($("#txt_idDistritoEMR_Fact").val());
        $("#txt_descDistritoEMRango_Fact").val($("#txt_descDistritoEMR_Fact").val());
        obtenerZonas(idProvincia, idDistrito,"#txtNumZonaEMR_Fact" ,"#txtTipoZonaEMR_Fact", "#txtDescZonaEMR_Fact", "#btn_buscarRecibosEditarMensaje_EMR_Fact");        
        obtenerSectorComercial(idProvincia, idDistrito,"#txt_idSectorEMR_Fact", "#txt_descSectorEMR_Fact", "#txt_idManzanaEMR_Fact",
            function(idSectorComercial){
                var estado = true;
                if(idSectorComercial == 0){                                  
                    adco("#txt_idManzanaEMR_Fact", false);
                    adco("#txt_descManzanaEMR_Fact", false);
                    adco("#txt_idLoteEMR_Fact", false);
                    adco("#txt_idLoteEMRango_Fact", false);
                    $("#txt_idManzanaEMR_Fact").val("");
                    $("#txt_descManzanaEMR_Fact").val("");
                    $("#txt_idLoteEMR_Fact").val("");
                    $("#txt_idLoteEMRango_Fact").val("");
                    $("#btn_buscarRecibosEditarMensaje_EMR_Fact").focus();                    
                }else{
                    adco("#txt_idManzanaEMR_Fact", true); 
                    adco("#txt_descManzanaEMR_Fact", true);
                    adco("#txt_idLoteEMR_Fact", true);
                    adco("#txt_idLoteEMRango_Fact", true);                    
                    obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txt_idManzanaEMR_Fact", "#txt_descManzanaEMR_Fact", "#txt_idLoteEMR_Fact",
                        function(idManzana){                            
                            if(idManzana == 0){                                  
                                adco("#txt_idLoteEMR_Fact", false);
                                adco("#txt_idLoteEMRango_Fact", false);
                                $("#txt_idLoteEMR_Fact").val("");
                                $("#txt_idLoteEMRango_Fact").val("");
                                $("#btn_buscarRecibosEditarMensaje_EMR_Fact").focus();                    
                            }else{
                                adco("#txt_idLoteEMR_Fact", true);
                                adco("#txt_idLoteEMRango_Fact", true);
                            }                            
                        }, true);
                }                                
            }, true);
            obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloEMR_Fact", "#txtDescCicloEMR_Fact", "#txt_idSectorEMR_Fact");
    }
}