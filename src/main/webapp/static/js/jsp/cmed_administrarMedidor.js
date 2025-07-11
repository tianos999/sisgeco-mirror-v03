function inicia_cmed_administrarMedidor(fechaActual){
    $('#tabs_admin_med').crearTabs();
    $("#txtCodMedidorAdm_Ad").keyup(function(event){
        if($("#txtCodMedidorAdm_Ad").val().length>=4){
            if($("#mensaAdm").val()!="BUSCANDO..." && $("#mensaAdm").val()!="Buscando..." && $("#mensaAdm").val()!="buscando...")
                $("#btnBuscarAdm_Ad").button("option","disabled", false);
        }
    });
    $("#btnBuscarAdm_Ad").button();
    $("#btnBusqAvanz_Ad").button();
    $("#btnActualizarM_Ad").button();
    $("#btnEliminarM_Ad").button();
    $("#btnNuevoMov_Ad").button();
    $("#btnNuevoPre_Ad").button();
    estilizaBoton("#btnBuscarAdm_Ad", BTN.BUSCAR);
    estilizaBoton("#btnBusqAvanz_Ad", BTN.BUSCAR);
    estilizaBoton("#btnActualizarM_Ad", BTN.EDITAR);
    estilizaBoton("#btnEliminarM_Ad", BTN.ELIMINAR);
    estilizaBoton("#btnNuevoMov_Ad", BTN.NUEVO);
    estilizaBoton("#btnNuevoPre_Ad", BTN.NUEVO);
    
    saltoSiguiente("#txtCodMedidorAdm_Ad", "#btnBuscarAdm_Ad");
    saltoSiguiente("#cmbMarca_Ad","#cmbModelo_Ad");
    saltoSiguiente("#cmbModelo_Ad","#cmbCondicion_Ad");
    saltoSiguiente("#cmbCondicion_Ad","#cmbClase_Ad");
    saltoSiguiente("#cmbClase_Ad","#cmbCapacidad_Ad");
    saltoSiguiente("#cmbCapacidad_Ad","#cmbProcedencia_Ad");
    saltoSiguiente("#cmbProcedencia_Ad","#cmbDiametro_Ad");
    saltoSiguiente("#cmbDiametro_Ad","#txtFecha_Ad");
    saltoSiguiente("#txtFecha_Ad","#cmbTipoMedicion_Ad");
    saltoSiguiente("#cmbTipoMedicion_Ad","#cmbEstadoConservacion_Ad");
    saltoSiguiente("#cmbEstadoConservacion_Ad","#cmbTipoUVM_Ad");
    saltoSiguiente("#cmbTipoUVM_Ad","#cmbTipoCertificadoAprobacion_Ad");
    saltoSiguiente("#cmbTipoCertificadoAprobacion_Ad","#cmbTipoFabricanteAD");
    saltoSiguiente("#cmbTipoFabricanteAD","#cmbTipoVerificacion_Ad");
    saltoSiguiente("#cmbAlcanceAD","#txtPmaAD");
    saltoSiguiente("#txtPmaAD","#txtTmaAD");
    saltoSiguiente("#txtTmaAD","#cmbSensibilidadAD");
    saltoSiguiente("#cmbSensibilidadAD","#cmbLugar_Ad");
    saltoSiguiente("#cmbLugar_Ad","#cmbFlujo_Ad");
    saltoSiguiente("#cmbFlujo_Ad","#cmbTipoLectura_Ad");
    saltoSiguiente("#cmbTipoLectura_Ad","#cmbTipo_Ad");
    saltoSiguiente("#cmbTipo_Ad","#cmbSubTipo_Ad");
    saltoSiguiente("#cmbSubTipo_Ad","#cmbEsfera_Ad");
    saltoSiguiente("#cmbEsfera_Ad","#cmbTransmision_Ad");
    saltoSiguiente("#cmbTransmision_Ad","#txtPrecinto_Ad");
    saltoSiguiente("#txtPrecinto_Ad","#cmbColor_Ad");
    saltoSiguiente("#cmbColor_Ad","#cmbMaterial_Ad");
    saltoSiguiente("#cmbMaterial_Ad","#btnActualizarM_Ad");
    saltoSiguiente("#cmbExtremos_Ad","#cmbColor_Ad");        
    
    saltoSiguiente("#txtLote_Ad","#cmbCondicion_Ad");
    
    saltoSiguiente("#cmbTipoVerificacion_Ad", "#cmbTipoSolicitanteVerificacion_Ad");
    saltoSiguiente("#cmbTipoSolicitanteVerificacion_Ad", "#txtCertificadoVerificacion_Ad");
    saltoSiguiente("#txtCertificadoVerificacion_Ad", "#txtFechaVerificacion_Ad");
    saltoSiguiente("#txtFechaVerificacion_Ad", "#txtErrorRelativoQPermanente_Ad");
    saltoSiguiente("#txtErrorRelativoQPermanente_Ad", "#txtErrorRelativoQTransicion_Ad");
    saltoSiguiente("#txtErrorRelativoQTransicion_Ad", "#txtErrorRelativoQMinimo_Ad");
    saltoSiguiente("#txtErrorRelativoQMinimo_Ad", "#cmbTipoResultadoVerificacion_Ad");
    saltoSiguiente("#cmbTipoResultadoVerificacion_Ad", "#cmbAlcanceAD");
    
    ejecutarAccionEnterComponente("#cmbMarca_Ad",function(){
        funcion_ajax_cargaMarcaModelo($("#cmbMarca_Ad").val(),$("#cmbModelo_Ad"));
    },"#cmbModelo_Ad");
    $("#btnBuscarAdm_Ad").click(function(){        
        if($("#txtCodMedidorAdm_Ad").val().length>=4){
            var codigoMedidor = $("#txtCodMedidorAdm_Ad").val();
            funcion_ajax_carga_datos_medidor(codigoMedidor,$("#administrarMedidorPadre"));    
        }
        else{
            $("#mensaAdm").html("<span class='lbinfo'>LA CANTIDAD M&Iacute;NIMA DE D&Iacute;GITOS DEL C&Oacute;DIGO DEL MEDIDOR ES 4</span>");
            $("#btnBuscarAdm_Ad").button("option","disabled", true);
            $("#txtCodMedidorAdm_Ad").focus();
        }
    });
    $("#btnBuscarAdm_Ad").button("option","disabled", true);
    $("#btnBusqAvanz_Ad").click( function(){
        cargaDinamicoComercial($("#idFlujo_AdminMedidor").val(), "accionBusquedaAvanzada", $("#administrarMedidorPadre"), {});
    });
    
    $("#btnNuevoPre_Ad").click(function(){
        var data = new Object();
        data.numPrecinto = "null";
        data.id = $("#divCodMedidor_Ad").val();
        data.clMe = $.trim($("#labelCliente_Ad").val().split("-")[1]);
        data.numInscri = $.trim($("#labelCliente_Ad").val().split("-")[0]);
        cargaDinamicoComercial($("#idFlujo_AdminMedidor").val(), "accionNuevoMedidorPrecinto", "#administrarMedidorPadre", data); 
    });
    
    $("#cmbMarca_Ad").change(function(){
        funcion_ajax_cargaMarcaModelo($("#cmbMarca_Ad").val(),$("#cmbModelo_Ad"));
    });        
    
    $("#btnNuevoMov_Ad").click(function(){        
        cargaDinamicoComercial($("#idFlujo_AdminMedidor").val(), "accionNuevoMedidorMovimiento", "#administrarMedidorPadre",  {
            numMoviMeMov:"-1", 
            id:$("#divCodMedidor_Ad").val(), 
            clMe:($("#labelCliente_Ad").val().split("-")[1]==="")?$("#labelCliente_Ad").val() :$.trim($("#labelCliente_Ad").val()) , 
            diMe:$("#labelDireccion_Ad").val(), 
            numInscri:$.trim($("#labelCliente_Ad").val().split("-")[0]), 
            estMed:$("#estadoMedidor_Ad").val().split('-')[0],
            idDiametroMedidor:$("#cmbDiametro_Ad").val()
        }
        );
    });

    creaTablaMovimientosAMCMED();
    creaTablaPrbsConstrAMCMED();
    creaTablaPlanesMattoAMCMED();
    creaTablaPrecintosAMCMED();
    crearDialogMensajeConfirmacion("#dialog-ConfirmElim", null, function(){
        eliminarMedidorAMCMED();
        $("#dialog-ConfirmElim").dialog( "close" );
        return false;            
    }, null, "\u00BF EST&Aacute; SEGURO QUE DESEA ELIMINAR EL MEDIDOR ?", 350);
    crearDialogMensajeConfirmacion("#dialog-ConfirmActualizar", null, function(){
        actualizarMedidorAMCMED();
        $("#dialog-ConfirmActualizar").dialog( "close" );
        return false;            
    }, null, "\u00BF EST&Aacute; SEGURO QUE DESEA ACTUALIZAR EL MEDIDOR ?", 350);
    habilita_deshabilita_nuevo_admin_medidor(false,false);    
    $("#btnActualizarM_Ad").button("option","disabled",true);    
    $("#btnEliminarM_Ad").button("option","disabled",true);    
    $("#btnNuevoMov_Ad").button("option","disabled",true);    
    $("#btnNuevoPre_Ad").button("option","disabled",true);    
    if($("#autobuscar_AdminMedidor").val()!=='null'){
        $("#txtCodMedidorAdm_Ad").val($("#autobuscar_AdminMedidor").val());
        setTimeout(function(){
            var codigoMedidor = $("#txtCodMedidorAdm_Ad").val();
            funcion_ajax_carga_datos_medidor(codigoMedidor,$("#administrarMedidorPadre"));                    
            ordenarCapacidad();
        }, T_SMALL);       
    }
    
    $("#txtFechaVerificacion_Ad").datepicker({
        showWeek: false,
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(dateText, inst){
            $("#txtFechaVerificacion_Ad").valid();
            $("#txtErrorRelativoQPermanente_Ad").focus();
        }
    });
}
function eliminarMedidorAMCMED(){
    ajaxGeneral("eliminarMedidor.htm", {
        codigoMedidor:$("#divCodMedidor_Ad").val()
    }, 
    function(){
        $("#mensaAdm").html("<span class='lbinfo'>ELIMINANDO MEDIDOR...</span>");
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje, datar){                                
                $("#btnActualizarM_Ad").button("option","disabled",true);
                $("#btnEliminarM_Ad").button("option","disabled",true);
                $("#mensaAdm").html(mensaje);
                reiniciaPantallaAMCMED();
            }, 
            function(fracaso){
                $("#mensaAdm").html(fracaso);                                
            },
            function(errorException){
                $("#mensaAdm").html(errorException);
            });
    }, 
    function(jqXHR, textStatus, errorThrown){
        $("#mensaAdm").html("<span class='lbExcpErr'>"+errorThrown+"</span>");                        
    }, 
    function(){
        }
        );
}
        
function cargaTablaMovimientosAMCMED(datos_movimientos){        
    for(var i in datos_movimientos){
        var ddd="<input type='button' class='btnTr' onclick='cargaMovimiento(\u0022"+datos_movimientos[i].numMovimiento+"\u0022)'  value='"+datos_movimientos[i].numMovimiento+"'>";
        datos_movimientos[i].numMovimiento=ddd;
        datos_movimientos[i].descartado=datos_movimientos[i].descartado?"<input type='checkbox' checked onClick='this.checked= !this.checked'>":"<input type='checkbox' onClick='this.checked= !this.checked'>";
    }
    $("#listMovimientos").clearGridData();
    $("#listMovimientos").jqGrid('setGridParam',{
        data: datos_movimientos
    });
    $("#listMovimientos").trigger('reloadGrid');
}
    
function cargaPruebaContr(numPrueba){    
    var cliente="";
    var numInscrip= "";
    var a = $.trim($("#labelCliente_Ad").val()).split("-");
    if(a.length === 1){
        cliente=$.trim(a[0])  ;
        numInscrip=$.trim(a[0]);
    } else {
        cliente=$.trim(a[1])  ;
        numInscrip=$.trim(a[0]) ;
    }
    cargaDinamicoComercial($("#idFlujo_AdminMedidor").val(), "accionPruebaMedidor", "#administrarMedidorPadre",{
        numPrueba: numPrueba,
        id:$("#divCodMedidor_Ad").val(),
        clMe:cliente,
        numInscri:numInscrip,
        numMoviMeMov:null,
        fecMovi:null,
        idDiametroMedidor : $("#cmbDiametro_Ad").val()
    });
}
    
function cargaMovimiento(numMoviMeMov){
    var cliente="";
    var numInscrip= "";
    var a = $.trim($("#labelCliente_Ad").val()).split("-");
    if(a.length === 1){
        cliente=$.trim(a[0])  ;
        numInscrip=$.trim(a[0]);
    } else {
        cliente=$.trim(a[1])  ;
        numInscrip=$.trim(a[0]) ;
    }
    cargaDinamicoComercial($("#idFlujo_AdminMedidor").val(), "accionNuevoMedidorMovimiento", "#administrarMedidorPadre",{
        numMoviMeMov: numMoviMeMov,
        id:$("#divCodMedidor_Ad").val(),
        clMe:cliente,
        diMe:addslashes($("#labelDireccion_Ad").val()),
        numInscri:numInscrip,
        estMed:$("#estadoMedidor_Ad").val().split('-')[0],
        idDiametroMedidor: $("#cmbDiametro_Ad").val()
    });        
}

function cargaPrecinto(numPrecinto){
    cargaDinamicoComercial($("#idFlujo_AdminMedidor").val(), "accionNuevoMedidorPrecinto", "#administrarMedidorPadre", {
        numPrecinto:numPrecinto,
        id:$("#divCodMedidor_Ad").val(),
        clMe:$.trim($("#labelCliente_Ad").val().split("-")[1]),
        numInscri: $.trim($("#labelCliente_Ad").val().split("-")[0])
    });        
}
    
function cargaTablaPrbsConstrAMCMED(datos_pruebas){        
    for(var i in datos_pruebas){
        datos_pruebas[i].numPrueba="<input type='button' class='btnTr' onclick='cargaPruebaContr(\u0022"+datos_pruebas[i].numPrueba+"\u0022)'  value='"+datos_pruebas[i].numPrueba+"'>";
        if(datos_pruebas[i].flagManipulado===true)
            datos_pruebas[i].flagManipulado="<input type='checkbox' checked onClick='this.checked= !this.checked'>";
        else
            datos_pruebas[i].flagManipulado="<input type='checkbox' onClick='this.checked= !this.checked'>";
        if(datos_pruebas[i].flagSegundaPrueba===true)
            datos_pruebas[i].flagSegundaPrueba="<input type='checkbox' checked onClick='this.checked= !this.checked'>";
        else
            datos_pruebas[i].flagSegundaPrueba="<input type='checkbox' onClick='this.checked= !this.checked'>";
    }
    $("#listPrbContrt").clearGridData();
    $("#listPrbContrt").jqGrid('setGridParam',{
        data: datos_pruebas
    });
    $("#listPrbContrt").trigger('reloadGrid');
}
    
function cargaTablaPlanesMattoAMCMED(datos_planes){ 
    for(var i in datos_planes){
        if(datos_planes[i].ejecutado===true)
            datos_planes[i].ejecutado="<input type='checkbox' checked onClick='this.checked= !this.checked'>";
        else
            datos_planes[i].ejecutado="<input type='checkbox' onClick='this.checked= !this.checked'>";
            
    }
    $("#listMant").clearGridData();
    $("#listMant").jqGrid('setGridParam',{
        data: datos_planes
    });
    $("#listMant").trigger('reloadGrid');
}
    
function cargaTablaPrecintosAMCMED(datos_precintos){  
    for(var i in datos_precintos){
        datos_precintos[i].idPrecinto ="<input type='button' class='btnTr' onclick='cargaPrecinto(\u0022"+datos_precintos[i].idPrecinto+"\u0022)'  value='"+datos_precintos[i].idPrecinto+"'>";
    }
    $("#listPrecintos").clearGridData();
    $("#listPrecintos").jqGrid('setGridParam',{
        data: datos_precintos
    });
    $("#listPrecintos").trigger('reloadGrid');
}
    
function creaTablaMovimientosAMCMED(){
    $("#tabs-2_1").html("<table id='listMovimientos'></table><div id='plistMovimientos'></div>");
    jQuery("#listMovimientos").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        width:680,
        height: "auto",
        rownumbers:true,
        rowNum: 5,
        rowList: [5,10],
        colNames:['N&deg;','Motivo','Tipo Movimiento','Fecha','&iquest;Descartado?','Proyecto'],
        colModel:[{
            name:'numMovimiento',
            index:'numMovimiento',
            width:1,
            sorttype:"int",
            align:'center'
            
        },

        {
            name:'idMotivo',
            index:'idMotivo',
            width:3,
            align:'center'
        },

        {
            name:'descTipoMovimiento',
            index:'descTipoMovimiento',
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
            name:'descartado',
            index: 'descartado',
            width: 2,
            align: 'center'
        },
        {
            name:'proyecto',
            index:'proyecto',
            width:5
        }
        ],
        pager: "#plistMovimientos",
        viewrecords: true,
        sortname: 'numMovimiento',
        groupingView : {
            groupField : ['NumMovimiento']
        },
        caption: "LISTA DE MOVIMIENTOS DEL MEDIDOR"
    });    
    $.addBtnImprimir("#listMovimientos");
}
    
function creaTablaPrbsConstrAMCMED(){
    $("#tabs-3_1").html("<table id='listPrbContrt'></table><div id='plistPrbContrt'></div>");
    jQuery("#listPrbContrt").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        width:680,
        rownumbers:true,
        rowNum: 5,
        rowList: [5,10],
        colNames:['N&deg;','2da Prueba','Resultado', 'Fecha','Tipo Prueba','Manipulado','Operador'],
        colModel:[{
            name:'numPrueba',
            index:'numPrueba',
            width:1,
            sorttype:"int",
            align:'center'
        },

        {
            name:'flagSegundaPrueba',
            index:'flagSegundaPrueba',
            width:2,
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
            width:4,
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
            width:2,
            align:'center',
            sorttype:'int'
        }
        ],
        pager: "#plistPrbContrt",
        viewrecords: true,
        sortname: 'numPrueba',
        groupingView : {
            groupField : ['numPrueba']
        },
        caption: "LISTA DE PRUEBAS DE CONTRASTACI\u00D3N"
    });    
    $.addBtnImprimir("#listPrbContrt");
}
    
function creaTablaPlanesMattoAMCMED(){
    $("#tabs-4_1").html("<table id='listMant' width='100%'></table><div id='plistMant'></div>");
    jQuery("#listMant").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        width:680,
        rownumbers:true,
        rowNum: 10,
        rowList: [10,20],
        colNames:['N&deg;','Tipo Plan','Cant.','Ejecutado','Fecha','N&deg; Inscrip.','Nombre'],
        colModel:[
        {
            name:'numPlanMantenimiento',
            index:'numPlanMantenimiento',
            width:1,
            sorttype:"int",
            align:'center'
        },

        {
            name:'tipoPlanT',
            index:'tipoPlanT',
            width:3,
            align:'center'
        },
        {
            name:'cantidad',
            index:'cantidad', 
            width:1,
            align:'center'
        },

        {
            name:'ejecutado',
            index:'ejecutado',
            width:1,
            align:'center'
        },

        {
            name:'fecha',
            index:'fecha',
            width:2,
            align:'center'
        },

        {
            name:'numInscrip',
            index:'numInscrip',
            width:2,
            align:'center'
        },

        {
            name:'nombre',
            index:'nombre',
            width:5
        }
        ],
        pager: "#plistMant",
        viewrecords: true,
        //sortname: 'numPlanMantenimiento',
        groupingView : {
            groupField : ['numPlanMantenimiento']
        },
        caption: "LISTA DE PLANES DE MANTENIMIENTO"
    });
    $.addBtnImprimir("#listMant");
}
    
function actualizarMedidor(){
    var prueba = [
        {
            id:"#cmbMarca_Ad",
            descripcion:"MARCA"
        },

        {
            id:"#cmbModelo_Ad",
            descripcion:"MODELO"
        },

        {
            id:"#cmbCondicion_Ad",
            descripcion:"CONDICION"
        },            

        {
            id:"#cmbClase_Ad",
            descripcion:"CLASE"
        },

        {
            id:"#cmbCapacidad_Ad",
            descripcion:"CAPACIDAD"
        },

        {
            id:"#cmbProcedencia_Ad",
            descripcion:"PROCEDENCIA"
        },

        {
            id:"#cmbDiametro_Ad",
            descripcion:"DI&Aacute;METRO"
        },

        {
            id:"#txtFecha_Ad",
            descripcion:"FECHA"
        },

        {
            id:"#cmbTipoMedicion_Ad",
            descripcion:"TIPO_MEDICION_MEDIDOR"
        },

        {
            id:"#cmbEstadoConservacion_Ad",
            descripcion:"ESTADO_CONSERVACION"
        },
        {
            id:"#cmbTipoUVM_Ad",
            descripcion:"TIPO_UNIDAD_VERIFICACI\xD3N_METROL\xD3GICA"
        },
        {
            id:"#cmbTipoCertificadoAprobacion_Ad",
            descripcion:"TIPO_CERTIFICADO_APROBACI\xD3N_MODELO"
        },
        {
            id:"#cmbTipoVerificacion_Ad",
            descripcion:"TIPO_VERIFICACI\xF3N"
        },
        {
            id:"#cmbTipoSolicitanteVerificacion_Ad",
            descripcion:"TIPO_SOLICITANTE_DE_VERIFICACI\xF3N"
        },
        {
            id: "#txtCertificadoVerificacion_Ad",
            descripcion: "CERTIFICADO_VERIFICACI\xF3N"
        },
        {
            id: "#txtFechaVerificacion_Ad",
            descripcion: "FECHA_VERIFICACI\xF3N"
        },
        {
            id: "#txtErrorRelativoQPermanente_Ad",
            descripcion: "ERROR_RELATIVO_QPERMANENTE"
        },
        {
            id: "#txtErrorRelativoQTransicion_Ad",
            descripcion: "ERROR_RELATIVO_QTRANSICI\xF3N"
        },
        {
            id: "#txtErrorRelativoQMinimo_Ad",
            descripcion: "ERROR_RELATIVO_QM\xEDNIMO"
        },
        {
            id: "#cmbTipoResultadoVerificacion_Ad",
            descripcion: "RESULTADO_VERIFICACI\xF3N_INICIAL"
        }
    ];        
    var mensaje = evaluarCamposVacios(prueba,"-1");
    if($.trim(mensaje).length!==0){
        $("#mensaAdm").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");                
    }else{
        $('#dialog-ConfirmActualizar').dialog('open');
    }            
}
function ordenarCapacidad(){
    var my_options = $("select#cmbCapacidad_Ad option");
    my_options.sort(function(a,b) {
        if (a.text > b.text) return 1;
        else if (a.text < b.text) return -1;
        else return 0;
    });
    $("#cmbCapacidad_Ad").empty().append( my_options );
    $("#cmbCapacidad_Ad").val("-1");
}
function reiniciaPantallaAMCMED(){
    habilita_deshabilita_nuevo_admin_medidor(false,false);
    $("#labelCliente_Ad").val("");
    $("#estadoMedidor_Ad").val("");
    $("#divCodMedidor_Ad").val("");
    $("#labelDireccion_Ad").val("");
    $("#proviSuminitroMedidor_Ad").val("");
    $("#distritoSuministroMedidor_Ad").val("");
    $("#frmMedidorAdministrado").get(0).reset();
    $("#cmbModelo_Ad").html("");
    $("#t_tabs_2").html("Movimientos");
    $("#t_tabs_3").html("Pruebas de Contrastaci&oacute;n");
    $("#t_tabs_4").html("Planes de Mantenimiento");
    $("#t_tabs_5").html("Precintos");
    cargaTablaMovimientosAMCMED([]);
    cargaTablaPrbsConstrAMCMED([]);
    cargaTablaPlanesMattoAMCMED([]);        
    cargaTablaPrecintosAMCMED([]);
    $("#btnActualizarM_Ad").button("option","disabled",true);
    $("#btnEliminarM_Ad").button("option","disabled",true);
    $("#btnNuevoMov_Ad").button("option","disabled",true);
    $("#btnNuevoPre_Ad").button("option","disabled",true);  
}
function creaTablaPrecintosAMCMED(){
    $("#tabs-5_1").html("<table id='listPrecintos'></table><div id='plistPrecintos'></div>");
    jQuery("#listPrecintos").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        rowNum: 5,
        rownumbers: true,
        width:680,
        rowList: [5,10],
        colNames:['Cod.Precinto','Fecha','Motivo Cambio'],
        colModel:[
        {
            name:'idPrecinto',
            index:'idPrecinto',
            width:2,
            sorttype:"int",
            align:'center'
        },

        {
            name:'fecha',
            index:'fecha',
            width:3,
            align:'center'
        },

        {
            name:'motivoCambio',
            index:'motivoCambio',
            width:5
        }
        ],
        pager: "#plistPrecintos",
        viewrecords: true,
        sortname: 'idPrecinto',
        groupingView : {
            groupField : ['idPrecinto']
        },
        caption: "LISTA DE PRECINTOS"
    });
     $.addBtnImprimir("#listPrecintos");
}
function actualizarMedidorAMCMED(){                        
    ajaxGeneral("actualizarMedidor.htm", {
        id:$("#divCodMedidor_Ad").val(),
        idMarca:$("#cmbMarca_Ad").val(),
        idModelo:$("#cmbModelo_Ad").val(),
        Condicion:$("#cmbCondicion_Ad").val(),
        tipoMedi:$("#cmbTipo_Ad").val(),
        Lugar:$("#cmbLugar_Ad").val(),
        subTipo:$("#cmbSubTipo_Ad").val(),
        clase:$("#cmbClase_Ad").val(),
        proceden:$("#cmbProcedencia_Ad").val(),
        capaci:$("#cmbCapacidad_Ad").val(),
        diam:$("#cmbDiametro_Ad").val(),
        Transmi:$("#cmbTransmision_Ad").val(),
        esfer:$("#cmbEsfera_Ad").val(),
        color:$("#cmbColor_Ad").val(),
        flujo:$("#cmbFlujo_Ad").val(),
        materi:$("#cmbMaterial_Ad").val(),
        tipoLectura:$("#cmbTipoLectura_Ad").val(),
        fecha:$("#txtFecha_Ad").val(),
        precin:$("#txtPrecinto_Ad").val(),
        lote:$("#txtLote_Ad").val(),
        idTipoMediMedidor:$("#cmbTipoMedicion_Ad").val(),
        idEstadoConservacion:$("#cmbEstadoConservacion_Ad").val(),
        idTipoUVM:$("#cmbTipoUVM_Ad").val(),
        idTipoCertificadoAprobacion:$("#cmbTipoCertificadoAprobacion_Ad").val(),
        fabricante: $("#cmbTipoFabricanteAD").val(),
        alcance: $("#cmbAlcanceAD").val(),
        pma: $("#txtPmaAD").val(),
        tma: $("#txtTmaAD").val(),
        sensibilidad: $("#cmbSensibilidadAD").val(),
        nroCertificadoVerificacion: $("#txtCertificadoVerificacion_Ad").val(),
        fechaVerificacion: $("#txtFechaVerificacion_Ad").val(),
        errorRelativoQPermanente: $("#txtErrorRelativoQPermanente_Ad").val(),
        errorRelativoQTransicion: $("#txtErrorRelativoQTransicion_Ad").val(),
        errorRelativoQMinimo: $("#txtErrorRelativoQMinimo_Ad").val(),
        idTipoResultadoVerificacion: $("#cmbTipoResultadoVerificacion_Ad").val(),
        idTipoVerificacionMedidor: $("#cmbTipoVerificacion_Ad").val(),
        idTipoSolicitanteVerificacionMedidor: $("#cmbTipoSolicitanteVerificacion_Ad").val()
    }, 
    function(){
        $("#btnActualizarM_Ad").button("option","disabled",true);
        $("#mensaAdm").html("<span class='lbinfo'>ACTUALIZANDO MEDIDOR...</span>");
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje, datare){                    
                $("#mensaAdm").html(mensaje);
            }, function(fracaso){
                $("#mensaAdm").html(fracaso);
            },function(errorExcepcion){
                $("#mensaAdm").html(errorExcepcion);
            });
    }, 
    function(jqXHR, textStatus, errorThrown){
        $("#mensaAdm").html("<span class='lbinfo'>"+errorThrown+"</span>");
    }, 
    function(){
        $("#btnActualizarM_Ad").button("option","disabled",false);
    }
    );
};