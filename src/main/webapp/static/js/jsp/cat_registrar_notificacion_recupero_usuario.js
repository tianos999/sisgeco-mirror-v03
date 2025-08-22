var tipo_busq_RNRU_Cat = 0;
function inicializa_cat_registrar_notificacion_recupero_usuario(listaProvincias,usuarioProvincia, usuarioDistrito){
    $("#btnBuscarRNRU_Cat").click(function(){
        buscarUsuarioParaNotificarRecuperoRNRU_Cat(usuarioProvincia, usuarioDistrito); 
    });
    $("#btnGuardarRNRU_cat").click( function (){
        validarCamposParaRegistrarNotificacionRecuperoUsuarioRNRU_Cat();
    });    
    $("#btnImprimirRNRU_cat").click(function (){
        $.download('generarReporteNotificacionRecuperoUsuario.htm', 'filename=reporte&format=pdf&idCorrRecuperoDirecto=' + $("#txtidCorrRecuperoDirectoGeneradoRNRU_Cat").val(), "btnImprimirRNRU_cat", "mensajeRNRU_Cat", "GENERANDO REPORTE...(ESPERE POR FAVOR)", "REPORTE GENERADO CORRECTAMENTE");
    });
    crearComponentesRNRU_Cat(listaProvincias,usuarioProvincia, usuarioDistrito);
    buscaEscogeSuministro({
        input:"#txtNumInscripcionRNRU_Cat",
        btn:"#btnBuscarRNRU_Cat"
    });
    crearTablaResultadoBusquedaRNRU_Cat();
}
function buscarUsuarioParaNotificarRecuperoRNRU_Cat(usuarioProvincia, usuarioDistrito){
    var tipo_busq=0;
    var compPredio_NRU_Cat;
    if($("#rbtNumInscripcionRNRU_Cat").is(":checked")){
        compPredio_NRU_Cat = [{
            id:"#txtNumInscripcionRNRU_Cat" , 
            descripcion : "SUMINISTRO"
        }];
        tipo_busq=1;
    }else if($("#rbtCodCatastralRNRU_Cat").is(":checked")){
        compPredio_NRU_Cat = [
        {
            id:"#txt_idProvinciaRNRU_Cat" , 
            descripcion : "PROVINCIA"
        },

        {
            id:"#txt_idDistritoRNRU_Cat" , 
            descripcion : "DISTRITO"
        },

        {
            id:"#txt_idSectorRNRU_Cat" , 
            descripcion : "SECTOR"
        },

        {
            id:"#txt_idManzanaRNRU_Cat" , 
            descripcion : "MANZANA"
        }];
        tipo_busq=2;
        
    }
    var mensaje = evaluarCamposVacios(compPredio_NRU_Cat);
    if($.trim(mensaje).length!=0){
        $("#mensajeRNRU_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }else{
        var data={
            numSuministro:$("#txtNumInscripcionRNRU_Cat").val()==''?"0":$.trim($("#txtNumInscripcionRNRU_Cat").val()),
            idProvincia:$("#txt_idProvinciaRNRU_Cat").val()==''?usuarioProvincia:$.trim($("#txt_idProvinciaRNRU_Cat").val()),
            idDistrito:$("#txt_idDistritoRNRU_Cat").val()==''?usuarioDistrito:$.trim($("#txt_idDistritoRNRU_Cat").val()),
            idSector:$("#txt_idSectorRNRU_Cat").val()==''?"0":$.trim($("#txt_idSectorRNRU_Cat").val()),
            idManzana:$("#txt_idManzanaRNRU_Cat").val()==''?"0":$.trim($("#txt_idManzanaRNRU_Cat").val()),
            idLote:$("#txt_idLoteRNRU_Cat").val()==''?"0":$.trim($("#txt_idLoteRNRU_Cat").val()),
            idSublote:$("#txt_idSubLoteRNRU_Cat").val()==''?"0":$.trim($("#txt_idSubLoteRNRU_Cat").val()),
            tipo_busq:tipo_busq
        };
        ajaxGeneral("buscarUsuarioParaNotificarRecupero.htm",data, function(){
                $("#btnBuscarRNRU_Cat").blur();
                $("#mensajeRNRU_Cat").html("<span class='lbinfo'>BUSCANDO DATOS...</span>");
                $("#btnBuscarRNRU_Cat").button("option","disabled",true);
                $("#btnGuardarRNRU_cat").button("option","disabled",true);
                $("#btnImprimirRNRU_cat").button("option","disabled",true);
                $(".toEditRNRU_Cat").attr("readonly",true);
                $(".toModificarRNRU_Cat").attr("readonly",true);
                $(".toLimpiarRNRU_Cat").val("");
            },function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    $("#mensajeRNRU_Cat").html(msg);
                    var datap=JSON.parse(datat);
                    var dataT=datap.data;
                    var fila = 0;
                    for(var i in dataT){
                        if(fila%5==0){
                            fila = 0;
                        }
                        fila = fila + 1;
                        dataT[i].numSuministroAux = dataT[i].numSuministro;
                        dataT[i].numSuministro="<input type='button' class=btnTr name='btn"+dataT[i].numPredio+"_"+dataT[i].numSuministro+"_RNRU_Cat' id='btn"+dataT[i].numPredio+"_"+dataT[i].numSuministro+"_RNRU_Cat' value='"+dataT[i].numSuministro+"' onclick=asignarDatosCajasNotificacionRNRU("+fila+");  />";
                    }
                    $("#txtIdProvinciaUsuarioRNRU_Cat").val(datap.idProvincia);
                    $("#txtIdDistritoUsuarioRNRU_Cat").val(datap.idDistrito);
                    $("#listResultadoBusquedaRNRU_Cat").jqGrid('setGridParam',{
                        data: dataT
                    });
                    $("#listResultadoBusquedaRNRU_Cat").trigger('reloadGrid');
                    $("#id_tabla_ResultadoBusquedaRNRU_Cat").show();
                    $("#btnGuardarRNRU_cat").button("option","disabled",false);
                },function(msg){
                    $("#mensajeRNRU_Cat").html(msg);
                    crearTablaResultadoBusquedaRNRU_Cat();
                },function(msg){
                    $("#mensajeRNRU_Cat").html(msg);
                });
            }, function(){}, function(){
                $("#btnBuscarRNRU_Cat").button("option","disabled",false);
            }, false);
    }
}
function  asignarDatosCajasNotificacionRNRU(fila){
    var usuarioSeleccionado = jQuery("#listResultadoBusquedaRNRU_Cat").getRowData(fila);
    $("#txtNumSumiRNRU_cat").val(usuarioSeleccionado.numSuministroAux);
    $("#txtNombresUsuarioRNRU_cat").val(usuarioSeleccionado.nombreUsuario);
    $("#txtApPaternoUsuarioRNRU_cat").val(usuarioSeleccionado.apPaternoUsuario);
    $("#txtApMaternoUsuarioRNRU_cat").val(usuarioSeleccionado.apMaternoUsuario);
    $("#txtDireccionPredioRNRU_cat").val(usuarioSeleccionado.direccionPredio);
    var codCatastral = usuarioSeleccionado.codCatastral;
    $("#txtLotePredioUsuarioRNRU_Cat").val(codCatastral.split(".")[4]);
    $("#txtSubLotePredioUsuarioRNRU_Cat").val(codCatastral.split(".")[5]);
    $(".toModificarRNRU_Cat").attr("readonly",false);
    $("#txtNombresUsuarioRNRU_cat").focus();
}
function crearTablaResultadoBusquedaRNRU_Cat(){
    var lastSel;
    $("#id_tabla_ResultadoBusquedaRNRU_Cat").html("<table id='listResultadoBusquedaRNRU_Cat'></table><div id='plistResultadoBusquedaRNRU_Cat'></div>");    
    jQuery("#listResultadoBusquedaRNRU_Cat").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        width:720,
        rowNum: 5,
        rowList: [5],                        
        colNames:['Suministro','Suministro','Predio','Cod.Catastral','Est. Predio','Direccion','Titular','Nombre','Ap. Paterno','Ap. Materno'],
        colModel:[
        {
            name:'numSuministroAux',
            index:'numSuministroAux',
            width:1,
            hidden:true,
            align:'center'
        },
        {
            name:'numSuministro',
            index:'numSuministro',
            width:1,
            align:'center'
        },
        {
            name:'numPredio',
            index:'numPredio',
            width:1,
            hidden:true,
            align:'center'
        },
        {
            name:'codCatastral',
            index:'codCatastral',
            width:2,
            align:'center'
        },
        {
            name:'estadoPredio',
            index:'estadoPredio',
            width:1,
            align:'center'
        },
        {
            name:'direccionPredio',
            index:'direccionPredio',
            width:3
        },

        {
            name:'nombreCompletoUsuario',
            index:'nombreCompletoUsuario',
            width:3
        },
        {
            name:'nombreUsuario',
            index:'nombreUsuario',
            hidden:true,
            width:3
        },
        {
            name:'apPaternoUsuario',
            index:'apPaternoUsuario',
            hidden:true,
            width:2
        },
        {
            name:'apMaternoUsuario',
            index:'apMaternoUsuario',
            hidden:true,
            width:2
        }
        ],
        pager: "#plistResultadoBusquedaRNRU_Cat",
        viewrecords: true,
        
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery("#listResultadoBusquedaRNRU_Cat").saveRow(lastSel,true,'clientArray');   
                jQuery("#listResultadoBusquedaRNRU_Cat").editRow(id,true);
            }  
            lastSel=id;
        },
        modal: false,
        groupingView : {
            groupField : ['numSuministro']
        },
        caption: "USUARIOS ENCONTRADOS"
    }).navGrid('#plistResultadoBusquedaRNRU_Cat', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#listResultadoBusquedaRNRU_Cat");
}
function crearComponentesRNRU_Cat(listaProvincias,usuarioProvincia,usuarioDistrito){
    crearDialogMensajeConfirmacion("#dialog_confirmaRegistroNotificacionRecuperoUsuarioRNRU_Cat", null,function(){
        registrarNotificacionRecuperoUsuarioRNRU_Cat();
    },
    null,"&#191; CONFIRMA REGISTRO NOTIFICACI\xD3N RECUPERO DE USUARIO?");
    
    $("#rbtNumInscripcionRNRU_Cat").click(function(){
        if($("#rbtNumInscripcionRNRU_Cat").is(":checked")){
            $("#mensajeRNRU_Cat").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N</span>");            
            $("#div_2_RNRU_Cat").hide();
            $("#div_3_RNRU_Cat").hide();
            $(".toEditRNRU_Cat").attr("readonly",true);
            $(".toLimpiarRNRU_Cat").val("");
            var listaTipoRecuperoDirectoObservado = listaHechoObservadoRealizadoRNRU_Cat();
            crearTablaTipoRecuperoDirectoObservadoRNRU_Cat("#divTablaRecuperoDirectoObservadoRNRU_Cat","#listTipoRecuperoDirectoObservadoRNRU_Cat",listaTipoRecuperoDirectoObservado);
            $("#btnGuardarRNRU_cat").button("option","disabled",true);
            $("#div_1_RNRU_Cat").fadeIn();
            $("#div_botonBuscarRNRU_Cat").fadeIn();
            $("#txtNumInscripcionRNRU_Cat").focus();
            tipo_busq_RNRU_Cat = 1;
        }
    });
    $("#rbtCodCatastralRNRU_Cat").click(function(){
        if($("#rbtCodCatastralRNRU_Cat").is(":checked")){
            $("#mensajeRNRU_Cat").html("<span class='lbinfo'>INGRESE C&Oacute;DIGO CATASTRAL</span>");            
            $("#div_1_RNRU_Cat").hide();
            $("#div_3_RNRU_Cat").hide();
            $(".toEditRNRU_Cat").attr("readonly",true);
            $(".toLimpiarRNRU_Cat").val("");
            var listaTipoRecuperoDirectoObservado = listaHechoObservadoRealizadoRNRU_Cat();
            crearTablaTipoRecuperoDirectoObservadoRNRU_Cat("#divTablaRecuperoDirectoObservadoRNRU_Cat","#listTipoRecuperoDirectoObservadoRNRU_Cat",listaTipoRecuperoDirectoObservado);
            $("#btnGuardarRNRU_cat").button("option","disabled",true);
            $("#div_2_RNRU_Cat").fadeIn();
            $("#div_botonBuscarRNRU_Cat").fadeIn();
            tipo_busq_RNRU_Cat = 2;
            seleccionaProvinciaDistritoRNRU_Cat(listaProvincias,usuarioProvincia, usuarioDistrito);
        }
    });
    $("#rbtNoUsuarioEmpresaRNRU_Cat").click(function(){
        if($("#rbtNoUsuarioEmpresaRNRU_Cat").is(":checked")){
            $("#mensajeRNRU_Cat").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N</span>");            
            $("#div_1_RNRU_Cat").hide();
            $("#div_2_RNRU_Cat").hide();
            $("#div_botonBuscarRNRU_Cat").hide();
            $("#id_tabla_ResultadoBusquedaRNRU_Cat").hide();
            $(".toEditRNRU_Cat").attr("readonly",false);
            $(".toLimpiarRNRU_Cat").val("");
            var listaTipoRecuperoDirectoObservado = listaHechoObservadoRealizadoRNRU_Cat();
            crearTablaTipoRecuperoDirectoObservadoRNRU_Cat("#divTablaRecuperoDirectoObservadoRNRU_Cat","#listTipoRecuperoDirectoObservadoRNRU_Cat",listaTipoRecuperoDirectoObservado);
            $("#btnGuardarRNRU_cat").button("option","disabled",false);
            $("#div_3_RNRU_Cat").fadeIn();
            $("#txtNombresUsuarioRNRU_cat").focus();
            tipo_busq_RNRU_Cat = 3;
        }
    });
}
function seleccionaProvinciaDistritoRNRU_Cat(listaProvincias,usuarioProvincia, usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txt_idProvinciaRNRU_Cat",
        descCompProvincia : "#txt_descProvinciaRNRU_Cat",
        idCompDistrito : "#txt_idDistritoRNRU_Cat",
        descCompDistrito : "#txt_descDistritoRNRU_Cat",            
        idCompSiguiente : "#txt_idSectorRNRU_Cat",
        funcionDistrito : funcionAutoCompDistritoRNRU_Cat
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompDistritoRNRU_Cat(idProvincia){
    return  function(idDistrito){                
        obtenerSectorComercial(idProvincia, idDistrito,"#txt_idSectorRNRU_Cat", "#txt_descSectorRNRU_Cat", "#txt_idManzanaRNRU_Cat",
            function(idSectorComercial){
                obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txt_idManzanaRNRU_Cat", "#txt_descManzanaRNRU_Cat", "#txt_idLoteRNRU_Cat");
            });
    };
}
function alMenosUnHechoObservadoMarcadoRNRU_Cat(){
    var contador = 0;
    var dataListCompleta = $("#listTipoRecuperoDirectoObservadoRNRU_Cat").getGridParam('data');
    for (var i in dataListCompleta) {
        if (dataListCompleta[i].flagSeleccionado) {
            contador++;
        }
    }
    return contador;
}
function validarCamposParaRegistrarNotificacionRecuperoUsuarioRNRU_Cat(){
    var compPredio_NRU_Cat;
    compPredio_NRU_Cat = [{
        id:"#txtNombresUsuarioRNRU_cat" , 
        descripcion : "NOMBRE"
    },
    {
        id:"#txtApPaternoUsuarioRNRU_cat" , 
        descripcion : "APELLIDO_PATERNO"
    },
    {
        id:"#txtApMaternoUsuarioRNRU_cat" , 
        descripcion : "APELLIDO_MATERNO"
    },
    {
        id:"#txtDireccionPredioRNRU_cat" , 
        descripcion : "DIRECCI\xD3N"
    }];
    if(tipo_busq_RNRU_Cat==2){
        compPredio_NRU_Cat.push(
        {
            id:"#txt_idProvinciaRNRU_Cat" , 
            descripcion : "PROVINCIA"
        },

        {
            id:"#txt_idDistritoRNRU_Cat" , 
            descripcion : "DISTRITO"
        },

        {
            id:"#txt_idSectorRNRU_Cat" , 
            descripcion : "SECTOR"
        },

        {
            id:"#txt_idManzanaRNRU_Cat" , 
            descripcion : "MANZANA"
        });
    }
    if(alMenosUnHechoObservadoMarcadoRNRU_Cat()==0){
        $("#mensajeRNRU_Cat").html("<span class='lbFracaso'>POR LO MENOS DEBE MARCAR UN HECHO OBSERVADO/REALIZADO</span>");
        gotoHead();
        return;
    }
    var mensaje = evaluarCamposVacios(compPredio_NRU_Cat);
    if($.trim(mensaje).length!=0){
        $("#mensajeRNRU_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }else{
        $("#dialog_confirmaRegistroNotificacionRecuperoUsuarioRNRU_Cat").dialog('open');
    }
}
function registrarNotificacionRecuperoUsuarioRNRU_Cat(){
    var dataListCompleta = $("#listTipoRecuperoDirectoObservadoRNRU_Cat").getGridParam('data');
    var dataList = [];
    for (var i in dataListCompleta) {
        if (dataListCompleta[i].flagSeleccionado) {
            dataList.push(dataListCompleta[i].id);
        }
    }
    var data={
        numSuministro:$("#txtNumSumiRNRU_cat").val(),
        nombreUsuario:$("#txtNombresUsuarioRNRU_cat").val(),
        apPaternoUsuario:$("#txtApPaternoUsuarioRNRU_cat").val(),
        apMaternoUsuario:$("#txtApMaternoUsuarioRNRU_cat").val(),
        direccionPredio: $("#txtDireccionPredioRNRU_cat").val(),
        idProvincia:$("#txt_idProvinciaRNRU_Cat").val(),
        idDistrito:$("#txt_idDistritoRNRU_Cat").val(),
        idSector:$("#txt_idSectorRNRU_Cat").val(),
        idManzana:$("#txt_idManzanaRNRU_Cat").val(),
        idLote:$("#txtLotePredioUsuarioRNRU_Cat").val(),
        idSublote:$("#txtSubLotePredioUsuarioRNRU_Cat").val(),
        tipo_busq:tipo_busq_RNRU_Cat,
        listaHechoObservado: JSON.stringify(dataList)
    };
    ajaxGeneral("registrarNotificacionRecuperoUsuario.htm",data, function(){
            $("#btnGuardarRNRU_cat").blur();
            $("#mensajeRNRU_Cat").html("<span class='lbinfo'>REGISTRANDO NOTIFICACI\xD3N...</span>");
            $("#btnBuscarRNRU_Cat").button("option","disabled",true);
            $("#btnGuardarRNRU_cat").button("option","disabled",true);
            $("#btnImprimirRNRU_cat").button("option","disabled",true);
        },function(datar){
            ejecutarSuccessDefault(datar,function(msg,datat){
                $("#mensajeRNRU_Cat").html(msg);
                $("#txtidCorrRecuperoDirectoGeneradoRNRU_Cat").val(datat);
                $("#btnImprimirRNRU_cat").button("option","disabled",false);
            },function(msg){
                $("#mensajeRNRU_Cat").html(msg);
                $("#btnGuardarRNRU_cat").button("option","disabled",false);
                crearTablaResultadoBusquedaRNRU_Cat();
            },function(msg){
                $("#mensajeRNRU_Cat").html(msg);
                $("#btnGuardarRNRU_cat").button("option","disabled",false);
            });
        }, function(){}, function(){
            
        }, false);
}
function crearTablaTipoRecuperoDirectoObservadoRNRU_Cat(idDiv, idTabla, listDocAdjuntos) {
    var grid = idTabla.split("#", idTabla.length)[1];
    $(idDiv).html("<table id='" + grid + "'></table><div id='p" + grid + "'></div>");
    var c = ['id', 'Hecho observado/realizado', 'flagSeleccionado'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            key: true,
            hidden: true,
            align: 'center',
            sortable: false,
            sorttype: 'int'
        }, {
            name: 'tipoRecuperoDirecto',
            index: 'tipoRecuperoDirecto',
            width: 300,
            align: 'left',
            sortable: false,
            editable: true
        }, {
            name: 'flagSeleccionado',
            index: 'flagSeleccionado',
            hidden: true,
            sorttype: 'boolean'
        }];
    $(idTabla).jqGrid({
        data: listDocAdjuntos,
        colNames: c,
        colModel: cm,
        width: 300,
        caption: 'HECHO OBSERVADO/ REALIZADO',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 16,
        rowList: [16],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        align: 'center',
        multiselect: true,
        cmTemplate: {
            title: false
        },
        onSelectRow: function(id, status) {
            $(idTabla).setCell(id, 'flagSeleccionado', status);
        },
        onSelectAll: function(aRowids, status) {
            var list = $(idTabla).getCol('id');
            for (var i in list) {
                $(idTabla).setCell(list[i], 'flagSeleccionado', status);
            }
        }
    });
    $("#gview_" + grid + " > .ui-jqgrid-titlebar").hide();
    $(idTabla).trigger('reloadGrid');
}
function listaHechoObservadoRealizadoRNRU_Cat(){
    var listaTipoRecuperoDirectoObservado=[{
       id:TIPO_RECUPERO_DIRECTO.SERVICIO_AGUA_SIN_AUTORIZACION,
       tipoRecuperoDirecto:"USO DEL SERVICIO DE AGUA POTABLE SIN AUTORIZACI\xD3N DE LA EPS SEDACUSCO S.A.",
       flagSeleccionado: false
    },{
        id:TIPO_RECUPERO_DIRECTO.SERVICIO_DESAGUE_SIN_AUTORIZACION,
        tipoRecuperoDirecto:"USO DEL SERVICIO DE ALCANTARILLADO SIN AUTORIZACI\xD3N DE LA EPS SEDACUSCO S.A.",
        flagSeleccionado: false
    },{
        id:TIPO_RECUPERO_DIRECTO.BY_PASS,
        tipoRecuperoDirecto:"DETECCI\xD3N DE BY PASS",
        flagSeleccionado: false
    },{
        id:TIPO_RECUPERO_DIRECTO.CONEXION_PARALELA,
        tipoRecuperoDirecto:"DETECCI\xD3N PARALELA",
        flagSeleccionado: false
    },{
        id:TIPO_RECUPERO_DIRECTO.CONEXION_NO_AUTORIZADA_AGUA,
        tipoRecuperoDirecto:"DETECCI\xD3N DE CONEXI\xD3N NO AUTORIZADA DE AGUA POTABLE",
        flagSeleccionado: false
    },{
        id:TIPO_RECUPERO_DIRECTO.CONEXION_NO_AUTORIZADA_DESAGUE,
        tipoRecuperoDirecto:"DETECCI\xD3N DE CONEXI\xD3N NO AUTORIZADA DE ALCANTARILLADO",
        flagSeleccionado: false
    },{
        id:TIPO_RECUPERO_DIRECTO.CIERRE_SERVICIO_AGUA,
        tipoRecuperoDirecto:"CIERRE DEL SERVICIO DE AGUA POTABLE",
        flagSeleccionado: false
    },{
        id:TIPO_RECUPERO_DIRECTO.CIERRE_SERVICIO_DESAGUE,
        tipoRecuperoDirecto:"CIERRE DEL SERVICIO DE ALCANTARILLADO",
        flagSeleccionado: false
    },{
        id:TIPO_RECUPERO_DIRECTO.LEVANTAMIENTO_CONEXION_NO_AUTORIZADA_AGUA,
        tipoRecuperoDirecto:"LEVANTAMIENTO DE CONEXI\xD3N NO AUTORIZADA DE AGUA POTABLE",
        flagSeleccionado: false
    },{
        id:TIPO_RECUPERO_DIRECTO.LEVANTAMIENTO_CONEXION_NO_AUTORIZADA_DESAGUE,
        tipoRecuperoDirecto:"LEVANTAMIENTO DE CONEXI\xD3N NO AUTORIZADA DE ALCANTARILLADO",
        flagSeleccionado: false
    },{
        id:TIPO_RECUPERO_DIRECTO.AUTO_REAPERTURA_AGUA,
        tipoRecuperoDirecto:"AUTO - REAPERTURA AGUA POTABLE",
        flagSeleccionado: false
    },{
        id:TIPO_RECUPERO_DIRECTO.AUTO_REAPERTURA_DESAGUE,
        tipoRecuperoDirecto:"AUTO - REAPERTURA ALCANTARILLADO",
        flagSeleccionado: false
    }];
    return listaTipoRecuperoDirectoObservado;
}
function after_ready_cat_registrar_notificacion_recupero_usuario(){
    $("#div_2_RNRU_Cat").hide();
    $("#div_3_RNRU_Cat").hide();
    $("#id_tabla_ResultadoBusquedaRNRU_Cat").hide();
    saltoSiguiente("#txtNumInscripcionRNRU_Cat", "#btnBuscarRNRU_Cat",'num');
    saltoSiguiente("#txt_idLoteRNRU_Cat", "#txt_idSubLoteRNRU_Cat");
    saltoSiguiente("#txt_idSubLoteRNRU_Cat", "#btnBuscarRNRU_Cat");
    $("#btnBuscarRNRU_Cat").button();
    $("#btnGuardarRNRU_cat").button();
    $("#btnImprimirRNRU_cat").button();
    estilizaBoton("#btnGuardarRNRU_cat", BTN.GUARDAR);
    estilizaBoton("#btnImprimirRNRU_cat", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarRNRU_Cat", BTN.BUSCAR);
    $("#txtNumInscripcionRNRU_Cat").focus();
    var listaTipoRecuperoDirectoObservado = listaHechoObservadoRealizadoRNRU_Cat();
    crearTablaTipoRecuperoDirectoObservadoRNRU_Cat("#divTablaRecuperoDirectoObservadoRNRU_Cat","#listTipoRecuperoDirectoObservadoRNRU_Cat",listaTipoRecuperoDirectoObservado);
}
