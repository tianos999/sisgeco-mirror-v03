//FUNCIONES AJAX MAIN
/*function cargaDinamico(url,accion,idMed,clMed,diMed,numInscrip,numMoviMeMovi,numTabi,numPruebaC,contenedor,idTipoPlan,idProvincia,idDistrito,id_tabla,id_objeto,num_Detalle,est_Med,num_plan,idPrecinto,numMantenimiento,id_Marca,desc,id_modelo,fec_mov,nombreHC, direccionHC){
    $(contenedor).html(ajaxloading);
    $(contenedor).css("height", "750px");
    $.ajax({
        type: 'POST',
        async:false,
        data:{
            id:idMed,
            clMe:clMed,
            diMe:diMed,
            numInscri:numInscrip,
            numMoviMeMov:numMoviMeMovi,
            numTab:numTabi,
            numPrueba:numPruebaC,
            tipoPlan:idTipoPlan,
            provincia:idProvincia,
            distrito:idDistrito,
            idTabla:id_tabla,
            idObjeto:id_objeto,
            numDetalle:num_Detalle,
            estMed:est_Med,
            numPlan:num_plan,
            numPrecinto:idPrecinto,
            numMante:numMantenimiento,
            idMarca:id_Marca,
            desc:desc,
            idModelo:id_modelo,
            fecMovi:fec_mov,
            nombreHC:nombreHC,
            direccionHC: direccionHC
        },
        url: url+"&_eventId="+accion,
        success: function(datar){
            $(contenedor).html("<div align='center'>"+datar+"</div>");
            bloqueaContenedor(contenedor);
            if(numTabi !==null){
                $("#tabs_admin_med").tabs('option','selected',numTabi);
            }
        },
        complete:function(){
            $(contenedor).css("height", "auto");
            desbloqueaContenedor(contenedor);
        }
    });
}*/
/*
function cargaDinamicoAsyn(url,accion,idMed,clMed,diMed,numInscrip,numMoviMeMovi,numTabi,numPruebaC,contenedor,idTipoPlan,idProvincia,idDistrito,
    id_tabla,id_objeto,num_Detalle,est_Med,num_plan,idPrecinto,numMantenimiento,id_Marca,desc,id_modelo,fec_mov,nombreHC, direccionHC,assignment){
    $(contenedor).css("height", "750px");
    $(contenedor).html(ajaxloading);
    $.ajax({
        type: 'POST',
        async:true,
        data:{
            id:idMed,
            clMe:clMed,
            diMe:diMed,
            numInscri:numInscrip,
            numMoviMeMov:numMoviMeMovi,
            numTab:numTabi,
            numPrueba:numPruebaC,
            tipoPlan:idTipoPlan,
            provincia:idProvincia,
            distrito:idDistrito,
            idTabla:id_tabla,
            idObjeto:id_objeto,
            numDetalle:num_Detalle,
            estMed:est_Med,
            numPlan:num_plan,
            numPrecinto:idPrecinto,
            numMante:numMantenimiento,
            idMarca:id_Marca,
            desc:desc,
            idModelo:id_modelo,
            fecMovi:fec_mov,
            nombreHC:nombreHC,
            direccionHC: direccionHC,
            miTarea: assignment
        },
        url: url+"&_eventId="+accion,
        success: function(datar){
            $(contenedor).html("<div align='center'>"+datar+"</div>");
            bloqueaContenedor(contenedor);
            if(numTabi !==null) {
                $("#tabs_admin_med").tabs('option', 'selected',numTabi);
            }
        },
        complete:function(){
            $(contenedor).css("height", "auto");
            desbloqueaContenedor(contenedor);
        }
    });
}*/

//FUNCIONES AJAX DE REGISTRAR NUEVO MEDIDOR
function funcion_ajax_cargaMarcaModelo(marca,cbo_destino,s){
    if(marca !=-1){        
        ajaxGeneral("obtenerModelosDesdeMarca.htm", {
            marca:marca
        }, 
        function(){}, 
            function(datare){
                ejecutarSuccessDefault(datare, 
                    function(mensaje, datar){
                        var data = JSON.parse(datar);
                        var dataToHTML ="";
                        for(var i in data){
                            var d = data[i];
                            dataToHTML = dataToHTML + "<option value =\u0022"+d.modelo+"\u0022>"+$.trim(d.modelo)+"-"+$.trim(d.descripcion)+"</option>";
                        }
                        cbo_destino.html(dataToHTML);
                        if(s !==null){
                            cbo_destino.val(s);
                        }
                    }, 
                    function(fracaso){
                    //alert(fracaso);
                    }, 
                    function(exception){
                    //alert(exception);
                    }
                    );
            }, 
            function(jqXHR, textStatus, errorThrown){
            //alert(errorThrown);
            },
            function(){}
            );
    }
}

function funcion_ajax_carga_datos_medidor_Cons(medidorBuscado,contenedor){
    if(medidorBuscado.length<4){
        $("#mensaAdm_Cons").html("<span class='lbinfo'>LA CANTIDAD MINIMA DE DIGITOS DEL C&Oacute;DIGO DEL MEDIDOR ES 4</span>");
        return;
    }
    
    var dataPost = {
        id:medidorBuscado
    };
    ajaxGeneral("cargarMedidor_Cons.htm",dataPost, 
        function(){
            bloqueaContenedor(contenedor);
            $("#btnBuscarAdm_Cons").button('option','disabled',true);
            habilita_deshabilita_cons_medidor(false,false);
            $("#mensaAdm_Cons").html("<span class='lbinfo2'>BUSCANDO ... </span>");
            setMensaje("#mensajeCP_Med","BUSCANDO...",1);
        },
        function(datar){
            ejecutarSuccessDefault(datar, function(mensaje,datare){
                var datar=JSON.parse(datare);
                $("#mensaAdm_Cons").html(mensaje);
                $("#divCodMedidor_Cons").val(medidorBuscado);
                $("#estadoMedidor_Cons").val(datar.idEstadoMedidorT);
                $("#labelCliente_Cons").val(datar.ultimoCliente);
                $("#labelDireccion_Cons").val(datar.direccion);
                $("#cmbMarca_Cons").val(datar.idMarca);
                $("#proviSuminitroMedidor_Cons").val(datar.provincia);
                $("#distritoSuministroMedidor_Cons").val(datar.distrito);
                funcion_ajax_cargaMarcaModelo(datar.idMarca,$("#cmbModelo_Cons"),datar.idModelo);
                $("#cmbLugar_Cons").val(datar.idLugarFabricacionT);
                $("#cmbCondicion_Cons").val(datar.idCondicionIngresoT);
                $("#cmbDiametro_Cons").val(datar.idDiametroT);
                $("#txtLote_Cons").val(datar.lote);
                $("#cmbTipo_Cons").val(datar.idTipoMedidorT);
                $("#cmbSubTipo_Cons").val(datar.idSubtipoMedidorT);
                $("#cmbClase_Cons").val(datar.idClaseMedidorT);
                $("#cmbProcedencia_Cons").val(datar.idProcedenciaT);
                $("#cmbCapacidad_Cons").val(datar.idCapacidadMedidorT);
                $("#txtPrecinto_Cons").val(datar.numPrecinto);
                $("#cmbTransmision_Cons").val(datar.idTipoTransmisionT);
                $("#cmbExtremos_Cons").val(datar.idExtremosGT);
                $("#cmbEsfera_Cons").val(datar.idTipoEsferaT);
                $("#cmbColor_Cons").val(datar.idColorMedidorT);
                $("#cmbFlujo_Cons").val(datar.idSentidoFlujoT);
                $("#cmbMaterial_Cons").val(datar.idMaterialMedidorT);
                $("#cmbTipoMedicion_Cons").val(datar.idTipoMedicionMedi);
                $("#cmbTipoLectura_Cons").val(datar.idTipoLecturaT);
                $("#txtFecha_Cons").val(datar.anio);
                $("#cmbTipoUVM_Cons").val(datar.idTipoUvmT);
                $("#cmbTipoCertificadoAprobacion_Cons").val(datar.idTipoCertificadoAprobacionT);
                $("#t_tabs_2_Cons").html("Movimientos ("+datar.listaMovimientos.length+")");
                $("#t_tabs_3_Cons").html("Pruebas Contrastacion("+datar.listaPruebas.length+")");
                funcion_carga_tabla_movimientos_Cons(datar.listaMovimientos,medidorBuscado);
                funcion_carga_tabla_pruebas_Cons(datar.listaPruebas, medidorBuscado);
                habilita_deshabilita_cons_medidor(false);
                $("#btnActualizarM_Cons").button("option","disabled",false);
                $("#btnEliminarM_Cons").button("option","disabled",false);
                $("#btnNuevoMov_Cons").button("option","disabled",false);
                $("#btnNuevoPre_Cons").button("option","disabled",false);
                $("#cmbMarca_Cons").focus();
            }, function(mensaje){
                $("#mensaAdm_Cons").html(mensaje);
                funcion_reinicia_pantalla_Administra_medidor_Cons();
            }, function(mensaje){
                $("#mensaAdm_Cons").html(mensaje);
                funcion_reinicia_pantalla_Administra_medidor_Cons();
            });    
        }, function(){
            $("#btnBuscarAdm_Cons").button('option','disabled',false);
            funcion_reinicia_pantalla_Administra_medidor_Cons();
            desbloqueaContenedor(contenedor);
        },  function(){
            $("#btnBuscarAdm_Cons").button('option','disabled',false);
            desbloqueaContenedor(contenedor);
        },true);
      
}

function funcion_carga_tabla_movimientos_Cons(datos_movimientos,medidorBuscado){
    $("#tabs-2_1_Cons").html("<table id='listMovimientos_Cons'></table><div id='plistMovimientos_Cons'></div>");
    var tamanio_datar=datos_movimientos.length;
    var idf=$("#idFlujo_Cons").val();
    for(var i in datos_movimientos){
        var ddd="<input type='button' class='btnTr'   value='"+datos_movimientos[i].numMovimiento+"'>";
        datos_movimientos[i].numMovimiento=ddd;
    }
    jQuery("#listMovimientos_Cons").jqGrid({
        data: datos_movimientos,
        datatype: "local",
        height: 'auto',
        width:680,
        rownumbers: true,
        rowNum: 10,
        rowList: [10,20,30],
        colNames:['Num. Movimiento','Motivo','TipoMovimiento','Fecha','Proyecto'],
        colModel:[
        {
            name:'numMovimiento',
            index:'numMovimiento',
            width:3,sorttype:"int",
            align:'center'
        },
        {
            name:'idMotivo',sorttype:"int",
            index:'idMotivo',
            width:4,
            align:'center'
        },

        {
            name:'idTipoMovimiento',
            index:'idTipoMovimiento',
            width:4,
            align:'center'
        },

        {
            name:'fecha',
            index:'fecha',
            width:3,
            align:'center'
        },

        {
            name:'proyecto',
            index:'proyecto',
            width:5
        }
        ],
        pager: "#plistMovimientos_Cons",
        viewrecords: true,
        sortname: 'NumMovimiento',
        groupingView : {
            groupField : ['NumMovimiento']
        },
        caption: "Lista de Movimientos - Medidor "+medidorBuscado
    });
    $.addBtnImprimir("#listMovimientos_Cons");
}

function funcion_ajax_buscar_avanzadaConsultar(codMedi,flujo){    
    var dataPost = {
        medi:codMedi
    };
    ajaxGeneral("busqAvanzada.htm",dataPost, function(){
        $("#btnBuscarBAC").button("option","disabled",true);
        setMensaje("#mensa1C","BUSCANDO...",1);                    
    },
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje,datas){
                var idf=flujo;
                var datar=JSON.parse(datas);
                $("#mensa1C").html(mensaje);
                $("#busquedaAvanzadaC").html("<table id='listBusqAvanzada_cons'></table><div id='plistBusqAvanzada_cons'></div>");
                var tamanio_datar=datar.length;
                for(var i in datar){
                    datar[i].medidor=
                    "<input type='button' class='btnTr' onclick='cargaDinamicoComercial(\u0022"+idf+"\u0022,\u0022cargarMedidor_Cons\u0022,\u0022#administrarMedidorPadre_Cons\u0022, {id:\u0022"+datar[i].medidor+"\u0022})' value='"+datar[i].medidor+"'>";
                }
                jQuery("#listBusqAvanzada_cons").jqGrid({
                    data: datar,
                    datatype: "local",
                    height: 'auto',
                    rowNum: 25,
                    rowList: [25],
                    colNames:['Medidor','Prov', 'Dist','N&deg; Insc.','Nombre','Fecha Inst','Fecha Regist.','Operador'],
                    colModel:[
                    {
                        name:'medidor',
                        index:'medidor',
                        width:90,
                        align:'center'
                    },
                    {
                        name:'Provincia',
                        index:'Provincia',
                        width:30,
                        align:'center'
                    },
                    {
                        name:'Distrito',
                        index:'Distrito',
                        width:30,
                        align:'center'
                    },
                    {
                        name:'numInscri',
                        index:'numInscri',
                        width:100,
                        align:'center'
                    },
                    {
                        name:'nombre',
                        index:'nombre',
                        width:200,
                        align:'left'
                    },
                    {
                        name:'fechaInst',
                        index:'fechaInst',
                        width:83,
                        align:'center'
                    },
                    {
                        name:'fechaReg',
                        index:'fechaReg',
                        width:83,
                        align:'center'
                    },
                    {
                        name:'operador',
                        index:'operador',
                        width:80,
                        align:'center'
                    }
                    ],
                    pager: "#plistBusqAvanzada_cons",
                    viewrecords: true,
                    sortname: 'medidor',

                    groupingView : {
                        groupField : ['medidor']
                    },
                    caption: "Lista de Medidores"
                });
                $.addBtnImprimir("#listBusqAvanzada_cons");
            }, function(mensaje){
                $("#mensa1C").html(mensaje);
                $("#listBusqAvanzada_cons").clearGridData();
                $("#listBusqAvanzada_cons").trigger('reloadGrid');
            }, function(mensaje){
                $("#mensa1C").html(mensaje);
                $("#listBusqAvanzada_cons").clearGridData();
                $("#listBusqAvanzada_cons").trigger('reloadGrid');
            });
    }, 
    function(){
        $("#mensaC").html("<p class='lbFracaso'>...Ocurri\xF3 algun error en la Transferencia !</p>");
        $("#btnBuscarBAC").button('option', 'disabled',false);
    }, 
    function(){
        $("#btnBuscarBAC").button('option', 'disabled',false);
    },true);


}
function funcion_ajax_guardar_movimiento(url,clMe1,diMe1,numInscri1,estMed1,idDiaMed1){
    var data = new Object();
    data.idMed = $("#lblCodMediMeMov").val();
    data.idMov= $("#numMoviMeMov").val();
    data.tipoMov= $("#txtIdTipoMeMov").val();
    data.fecha= $("#txtFechaMeMov").val();
    data.Motiv= $("#txtIdMotivoMeMov").val();
    data.proyecto= $("#txtProyectoMeMov").val();
    data.DocRef= $("#txtDocRefMeMov").val();
    
    ajaxGeneral("guardarMovimiento.htm", data, function(){
        $("#mensa_MeMov").html("<span class='lbinfo2'>GUARDANDO...</span>");
        $("#btnGuardarMeMov").button('option','disabled',true);
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){            
            $("#mensa_MeMov").html(msg);
            $("#id_CambioMovSeleccionadoMM_Cmed").val("false");
            if($.trim(data).length>0){
                cargaDinamicoComercial(url,"accionAtras1","#administrarMedidorPadre",{
                    id:$("#lblCodMediMeMov").val(),
                    clMe:clMe1,
                    diMe:diMe1,
                    numInscri:numInscri1, 
                    numMoviMeMov:data,
                    estMed:estMed1,
                    idDiametroMedidor:idDiaMed1
                });
            }
        }, function(msg){
            $("#mensa_MeMov").html(msg);            
        }, function(msg){
            $("#mensa_MeMov").html(msg);            
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensa_MeMov").html("<span class='lbFracaso'> "+textStatus+"</span>");
    }, function(){
        $("#btnGuardarMeMov").button('option','disabled',false);
    });
    
}


function funcion_ajax_declarar_medidor_operativo(url){
    var data = new Object();
    data.medidor = $("#lblCodMediMeMov").val();
    data.numMovimiento=$('#numMoviMeMov').val();
    ajaxGeneral("declararMedidorOperativo.htm", data, function(){
        $("#mensa_MeMov").html("<span class='lbinfo2'>DECLARANDO OPERATIVO...</span>");
        $('#btnDecOpMeMov').button('option','disabled',true);
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){            
            $("#mensa_MeMov").html(msg+"<span class='lbinfo2'>, Regresando...</span>");
            setTimeout(function(){
                cargaDinamicoComercial(url,"accionAtras","#administrarMedidorPadre",{
                    id:$("#lblCodMediMeMov").val(),
                    numTab:1
                });
            },T_SMALL);           
        }, function(msg){
            $("#mensa_MeMov").html(msg);            
        }, function(msg){
            $("#mensa_MeMov").html(msg);            
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensa_MeMov").html("<span class='lbFracaso'> "+textStatus+"</span>");
    }, function(){
        $('#btnDecOpMeMov').button('option','disabled',false);
    });    
}
function funcion_reinicia_pantalla_administra_medidor(){
    habilita_deshabilita_nuevo_admin_medidor(false,false);
    $("#labelCliente_Ad").val("");
    $("#estadoMedidor_Ad").val("");
    $("#divCodMedidor_Ad").val("");
    $("#labelDireccion_Ad").val("");
    $("#frmMedidorAdministrado").get(0).reset();
    $("#cmbModelo_Ad").html("");
    $("#t_tabs_2").html("MOVIMIENTOS");
    $("#t_tabs_3").html("PRUEBAS DE CONTRASTACI?N");
    $("#t_tabs_4").html("PLANES DE MANTENIMIENTO");
    $("#t_tabs_5").html("PRECINTOS");
    $("#tabs-2_1").html("");
    $("#tabs-3_1").html("");
    $("#tabs-4_1").html("");
    $("#tabs-5_1").html("");
    $("#btnActualizarM").button("option","disabled",true);
    $("#btnEliminarM").button("option","disabled",true);
    $("#btnNuevoMov").button("option","disabled",true);
    $("#btnNuevoPre").button("option","disabled",true);
}

function funcion_reinicia_pantalla_Administra_medidor_Cons(){
    habilita_deshabilita_cons_medidor(false);
    $("#labelCliente_Cons").val("");
    $("#estadoMedidor_Cons").val("");
    $("#divCodMedidor_Cons").val("");
    $("#labelDireccion_Cons").val("");
    $("#proviSuminitroMedidor_Cons").val("");
    $("#distritoSuministroMedidor_Cons").val("");
    $("#frmMedidorAdministrado_Cons").get(0).reset();
    $("#cmbModelo_Cons").html("");
    $("#t_tabs_2_Cons").html("Movimientos");
    $("#t_tabs_3_Cons").html("Pruebas Contrastacion");
    $("#tabs-2_1_Cons").html("");
    $("#tabs-3_1_Cons").html("");    
    $("#btnNuevoMov_Cons").button("option","disabled",true);
    $("#btnNuevoPre_Cons").button("option","disabled",true);
}
//Funcion ---> funcionesSisgeco.js
//jQuery(function($)
//{
//    var o=['H','N','n','x','y','M','m','Y'];
//    $.mask.definitions[o[0]]='[01]';
//    $.mask.definitions[o[1]]='[012345]';
//    $.mask.definitions[o[2]]='[0123456789]';
//    $.mask.definitions[o[3]]='[apAP]';
//    $.mask.definitions[o[4]]='[mM]';
//    $.mask.definitions[o[5]]='[0,1]';
//    $.mask.definitions[o[6]]='[0123456789]';
//    $.mask.definitions[o[7]]='[0123456789]';
//});
//******************************
//Funciones de Menu
//*******************************
function habilita_deshabilita_nuevo_admin_medidor(valor,nuevo){
    //var valh= (valor===true) ? '': 'disabled';
    var valh= (valor===true) ? false: true;
    if(nuevo===true){
        $("#txtSerieNM").attr('disabled',valh);
        $("#txtLoteNM").attr('disabled',valh);
        $("#cmbCondicionNM").attr('disabled',valh);
        $("#cmbLugarNM").attr('disabled',valh);
        $("#txtAnioFabNM").attr('disabled',valh);
        $("#cmbProcedenciaNM").attr('disabled',valh);
        $("#cmbDiametroNM").attr('disabled',valh);
        $("#cmbTransmisionNM").attr('disabled',valh);
        $("#cmbEsferaNM").attr('disabled',valh);
        $("#cmbTipoMedicionNM").attr('disabled',valh);
        $("#cmbFlujoNM").attr('disabled',valh);
        $("#cmbTipoLecturaNM").attr('disabled',valh);
        $("#cmbModeloNM").attr('disabled',valh);
        $("#cmbTipoNM").attr('disabled',valh);
        $("#cmbSubTipoNM").attr('disabled',valh);
        $("#cmbClaseNM").attr('disabled',valh);
        $("#cmbCapacidadNM").attr('disabled',valh);
        $("#txtPrecintoNM").attr('disabled',valh);
        $("#cmbExtremosNM").attr('disabled',valh);
        $("#cmbColorNM").attr('disabled',valh);
        $("#cmbMaterialNM").attr('disabled',valh);
        $("#cmbMarcaNM").attr('disabled',valh);
        $("#cmbEstadoConservacionNM").attr('disabled',valh);
        $("#cmbTipoUVM_NM").attr('disabled',valh);
        $("#cmbTipoCertificadoAprobacionNM").attr('disabled',valh);
        $("#cmbTipoFabricanteNM").attr('disabled',valh);
        $("#cmbAlcanceNM").attr('disabled',valh);
        $("#txtPmaNM").attr('disabled',valh);
        $("#txtTmaNM").attr('disabled',valh);
        $("#cmbSensibilidadNM").attr('disabled',valh);
        $("#txtCertificadoVerificacionNM").attr('disabled',valh);
        $("#txtFechaVerificacionNM").attr('disabled',valh);
        $("#txtErrorRelativoQPermanenteNM").attr('disabled',valh);
        $("#txtErrorRelativoQTransicionNM").attr('disabled',valh);
        $("#txtErrorRelativoQMinimoNM").attr('disabled',valh);
        $("#cmbTipoResultadoVerificacionNM").attr('disabled',valh);
        $("#cmbTipoVerificacionNM").attr('disabled',valh);
        $("#cmbTipoSolicitanteVerificacionNM").attr('disabled',valh);
    }else{
        $("#txtSerie_Ad").attr('disabled',valh);
        $("#txtLote_Ad").attr('disabled',valh);
        $("#cmbCondicion_Ad").attr('disabled',valh);
        $("#cmbLugar_Ad").attr('disabled',valh);
        $("#txtFecha_Ad").attr('disabled',valh);
        $("#cmbProcedencia_Ad").attr('disabled',valh);
        $("#cmbDiametro_Ad").attr('disabled',valh);
        $("#cmbTransmision_Ad").attr('disabled',valh);
        $("#cmbEsfera_Ad").attr('disabled',valh);
        $("#cmbFlujo_Ad").attr('disabled',valh);
        $("#cmbTipoLectura_Ad").attr('disabled',valh);        
        $("#cmbModelo_Ad").attr('disabled',valh);
        $("#cmbTipo_Ad").attr('disabled',valh);
        $("#cmbSubTipo_Ad").attr('disabled',valh);
        $("#cmbClase_Ad").attr('disabled',valh);
        $("#cmbCapacidad_Ad").attr('disabled',valh);
        $("#txtPrecinto_Ad").attr('disabled',valh);
        $("#cmbExtremos_Ad").attr('disabled',valh);
        $("#cmbColor_Ad").attr('disabled',valh);
        $("#cmbMaterial_Ad").attr('disabled',valh);
        $("#cmbTipoMedicion_Ad").attr('disabled',valh);
        $("#cmbMarca_Ad").attr('disabled',valh);
        $("#cmbEstadoConservacion_Ad").attr('disabled',valh);
        $("#cmbTipoUVM_Ad").attr('disabled',valh);
        $("#cmbTipoCertificadoAprobacion_Ad").attr('disabled',valh);
        $("#cmbTipoFabricanteAD").attr('disabled',valh);
        $("#cmbAlcanceAD").attr('disabled',valh);
        $("#txtPmaAD").attr('disabled',valh);
        $("#txtTmaAD").attr('disabled',valh);
        $("#cmbSensibilidadAD").attr('disabled',valh);
        $("#txtCertificadoVerificacion_Ad").attr('disabled',valh);
        $("#txtFechaVerificacion_Ad").attr('disabled',valh);
        $("#txtErrorRelativoQPermanente_Ad").attr('disabled',valh);
        $("#txtErrorRelativoQTransicion_Ad").attr('disabled',valh);
        $("#txtErrorRelativoQMinimo_Ad").attr('disabled',valh);
        $("#cmbTipoResultadoVerificacion_Ad").attr('disabled',valh);
        $("#cmbTipoVerificacion_Ad").attr('disabled',valh);
        $("#cmbTipoSolicitanteVerificacion_Ad").attr('disabled',valh);
    }
}

function habilita_deshabilita_cons_medidor(valor){
    var valh= (valor===true) ? '': 'disabled';    
    $("#txtSerie_Cons").attr('disabled',valh);
    $("#txtLote_Cons").attr('disabled',valh);
    $("#cmbCondicion_Cons").attr('disabled',valh);
    $("#cmbLugar_Cons").attr('disabled',valh);
    $("#txtFecha_Cons").attr('disabled',valh);
    $("#cmbProcedencia_Cons").attr('disabled',valh);
    $("#cmbDiametro_Cons").attr('disabled',valh);
    $("#cmbTransmision_Cons").attr('disabled',valh);
    $("#cmbEsfera_Cons").attr('disabled',valh);
    $("#cmbFlujo_Cons").attr('disabled',valh);
    $("#cmbTipoLectura_Cons").attr('disabled',valh);
    $("#cmbModelo_Cons").attr('disabled',valh);
    $("#cmbTipo_Cons").attr('disabled',valh);
    $("#cmbSubTipo_Cons").attr('disabled',valh);
    $("#cmbClase_Cons").attr('disabled',valh);
    $("#cmbCapacidad_Cons").attr('disabled',valh);
    $("#txtPrecinto_Cons").attr('disabled',valh);
    $("#cmbExtremos_Cons").attr('disabled',valh);
    $("#cmbColor_Cons").attr('disabled',valh);
    $("#cmbMaterial_Cons").attr('disabled',valh);
    $("#cmbMarca_Cons").attr('disabled',valh);
    $("#cmbTipoMedicion_Cons").attr('disabled',valh);
    $("#cmbTipoUVM_Cons").attr('disabled',valh);
    $("#cmbTipoCertificadoAprobacion_Cons").attr('disabled',valh);
}

function habilita_desabilitaCamposAnalisisEstadistico(){
    var valh= (isVacioCampoInscripcion()===true) ? '': 'disabled';
    $("#cmbProvinciaAC").attr('disabled',valh);
    $("#cmbSectorAC").attr('disabled',valh);
    $("#cmbDistritoAC").attr('disabled',valh);
    $("#cmbZonaAC").attr('disabled',valh);
    $("#cmbCategoriaAC").attr('disabled',valh);
    $("#cmbViaAC").attr('disabled',valh);
    $("#cmbGruposAC").attr('disabled',valh);
    $("#cmbProbAC").attr('disabled',valh);
    $("#txtVolPromAC").attr('disabled',valh);
    $("#txtFechInstAC").attr('disabled',valh);
}
function isVacioCampoInscripcion(){
    var cad= $("#txtNumInscripcionacConsultar").attr('value');    
    return cad.length===0;
}
function funcion_carga_tabla_pruebas_Cons(datos_pruebas,medidorBuscado){
    $("#tabs-3_1_Cons").html("<table id='listPrbContrt_Cons'></table><div id='plistPrbContrt_Cons'></div>");
    var idf2=$("#idFlujo_Cons").val();
    var tamanio_datar=datos_pruebas.length;
    for(var i in datos_pruebas){
        datos_pruebas[i].numPrueba="<input type='button' class='btnTr' id='btnRepConsMedidor' name='btnRepConsMedidor'  value='"+datos_pruebas[i].numPrueba+"' onclick='return generarActaContratacionReport("+datos_pruebas[i].numPrueba+");'>";
        if(datos_pruebas[i].flagManipulado===true)
        {
            datos_pruebas[i].flagManipulado="<input type='checkbox' checked onClick='this.checked= !this.checked'>";
        }
        else
        {
            datos_pruebas[i].flagManipulado="<input type='checkbox' onClick='this.checked= !this.checked'>";
        }
    }
    jQuery("#listPrbContrt_Cons").jqGrid({
        data: datos_pruebas,
        datatype: "local",
        height: 'auto',
        rowNum: 10,
        width:680,
        rownumbers:true,
        rowList: [10,20,30],
        colNames:['Reporte N&deg; Prueba','Resultado', 'Fecha','Tipo Prueba','Manipulado','Operador'],
        colModel:[
        {
            name:'numPrueba',
            index:'numPrueba',
            width:3,
            align:'center'
        },

        {
            name:'idResultadoT',
            index:'idResultadoT',
            width:3,
            align:'center'
        },

        {
            name:'fecha',
            index:'fecha',
            width:2,
            align:'center'
        },

        {
            name:'idTipoPruebaT',
            index:'idTipoPruebaT',
            width:5,
            align:'center'
        },

        {
            name:'flagManipulado',
            index:'flagManipulado',
            width:2,
            align:'center'
        },

        {
            name:'idOperador',
            index:'idOperador',
            width:5,
            align:'center'
        }
        ],
        pager: "#plistPrbContrt_Cons",
        viewrecords: true,
        sortname: 'numPrueba',
        groupingView : {
            groupField : ['numPrueba']
        },
        caption: "Lista de Pruebas de Contrastaci\xF3n - Medidor "+medidorBuscado
    });
    $.addBtnImprimir("#listPrbContrt_Cons");
}
function funcion_ajax_carga_datos_medidor(medidorBuscado,contenedor){
    
    var exito = false;
    if(medidorBuscado.length<4){
        $("#txtCodMedidorAdm_Ad").focus();
        return;
    }

    ajaxGeneral("cargarMedidor.htm", {
        codigoMedidor:medidorBuscado
    },
    function(){                    
        reiniciaPantallaAMCMED();
        setMensaje("#mensaAdm","BUSCANDO...",1);                    
        bloqueaContenedor(contenedor);
        $("#btnBuscarAdm_Ad").button('option','disabled',true);
        habilita_deshabilita_nuevo_admin_medidor(false,false);
    }, 
    function(datare){                    
        ejecutarSuccessDefault(datare, 
            function(mensaje, data){                                            
                var datar=JSON.parse(data);
                var esMedidorRobado = datar.esMedidorRobado;
                mensaje=esMedidorRobado?mensaje.split("</")[0]+". PERO HA SIDO REPORTADO COMO ROBADO </span>":mensaje;
                $("#mensaAdm").html(mensaje); 
                $("#divCodMedidor_Ad").val(medidorBuscado);                
                $("#estadoMedidor_Ad").val(datar.idEstadoMedidorT);
                $("#labelCliente_Ad").val(datar.ultimoCliente);
                $("#labelDireccion_Ad").val(decodificaHtml(datar.direccion));
                $("#proviSuminitroMedidor_Ad").val(datar.provincia);
                $("#distritoSuministroMedidor_Ad").val(datar.distrito);
                $("#cmbMarca_Ad").val(datar.idMarca);
                funcion_ajax_cargaMarcaModelo(datar.idMarca,$("#cmbModelo_Ad"),datar.idModelo);
                $("#cmbLugar_Ad").val(datar.idLugarFabricacionT);
                $("#cmbCondicion_Ad").val(datar.idCondicionIngresoT);
                $("#cmbDiametro_Ad").val(datar.idDiametroT);
                $("#txtLote_Ad").val(datar.lote);
                $("#cmbTipo_Ad").val(datar.idTipoMedidorT);
                $("#cmbSubTipo_Ad").val(datar.idSubtipoMedidorT);
                $("#cmbClase_Ad").val(datar.idClaseMedidorT);
                $("#cmbProcedencia_Ad").val(datar.idProcedenciaT);
                $("#cmbCapacidad_Ad").val(datar.idCapacidadMedidorT);
                $("#txtPrecinto_Ad").val(datar.numPrecinto);
                $("#cmbTransmision_Ad").val(datar.idTipoTransmisionT);
                $("#cmbExtremos_Ad").val(datar.idExtremosGT);
                $("#cmbEsfera_Ad").val(datar.idTipoEsferaT);
                $("#cmbColor_Ad").val(datar.idColorMedidorT);
                $("#cmbFlujo_Ad").val(datar.idSentidoFlujoT);
                $("#cmbTipoMedicion_Ad").val(datar.idTipoMedicionMedi);
                $("#cmbMaterial_Ad").val(datar.idMaterialMedidorT);
                $("#cmbTipoLectura_Ad").val(datar.idTipoLecturaT);
                $("#txtFecha_Ad").val(datar.anio);
                $("#txtFechaRegistroM_Ad").val(datar.fecRegistro);
                $("#cmbEstadoConservacion_Ad").val(datar.idEstadoConservacionT);
                $("#cmbTipoUVM_Ad").val(datar.idTipoUvmT);
                $("#cmbTipoCertificadoAprobacion_Ad").val(datar.idTipoCertificadoAprobacionT);
                $("#cmbTipoFabricanteAD").val(datar.idFabricanteMedidorT);
                $("#cmbAlcanceAD").val(datar.idAlcanceMedidorT);
                $("#txtPmaAD").val(datar.pmaMedidor);
                $("#txtTmaAD").val(datar.tmaMedidor);
                $("#cmbSensibilidadAD").val(datar.idSensibilidadMedidorT);
                $("#txtCertificadoVerificacion_Ad").val(datar.nroCertificadoVerificacion);
                $("#txtFechaVerificacion_Ad").val(datar.fechaVerificacion);
                $("#txtErrorRelativoQPermanente_Ad").val(datar.errorRelativoQPermanente);
                $("#txtErrorRelativoQTransicion_Ad").val(datar.errorRelativoQTransicion);
                $("#txtErrorRelativoQMinimo_Ad").val(datar.errorRelativoQMinimo);
                $("#cmbTipoResultadoVerificacion_Ad").val(datar.idResultadoT);
                $("#cmbTipoVerificacion_Ad").val(datar.idTipoVerificacionMedidor);
                $("#cmbTipoSolicitanteVerificacion_Ad").val(datar.idTipoSolicitanteVerificacionMedidor);
                
                $("#t_tabs_2").append("(" +datar.listaMovimientos.length+")");
                $("#t_tabs_3").append("("+datar.listaPruebas.length+")");
                $("#t_tabs_4").append("("+datar.listaMantenimiento.length+")");
                $("#t_tabs_5").append("("+datar.listaPrecintos.length+")");
                cargaTablaMovimientosAMCMED(datar.listaMovimientos); 
                cargaTablaPrbsConstrAMCMED(datar.listaPruebas);
                cargaTablaPlanesMattoAMCMED(datar.listaMantenimiento);                            
                cargaTablaPrecintosAMCMED(datar.listaPrecintos);
                habilita_deshabilita_nuevo_admin_medidor(true,false);  
                $("#btnActualizarM_Ad").button("option","disabled",esMedidorRobado);
                $("#btnEliminarM_Ad").button("option","disabled",esMedidorRobado);
                $("#btnNuevoMov_Ad").button("option","disabled",esMedidorRobado);
                $("#btnNuevoPre_Ad").button("option","disabled",esMedidorRobado);
                $("#cmbMarca_Ad").focus();        
                exito = true;
            }, function(fracaso){
                $("#mensaAdm").html(fracaso);                           
                $("#btnBuscarAdm_Ad").blur();
            },function(errorExcepcion){
                $("#mensaAdm").html(errorExcepcion);
            }
            );
    }, 
    function(jqXHR, textStatus, errorThrown){                    
        $("#mensaAdm").html("<span class='lbExcpErr'>"+errorThrown+"</span>");
    }, 
    function(){
        $("#btnBuscarAdm_Ad").button("option","disabled",false);
        $("#btnBuscarAdm_Ad").blur();  
        desbloqueaContenedor("#administrarMedidorPadre");
        if(exito===false){$("#txtCodMedidorAdm_Ad").focus();}
    }
    );
}


