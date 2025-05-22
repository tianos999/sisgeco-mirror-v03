function inicia_cmed_consultaHistoricoMedidorCliente(){   
    $("#buscar_CHMC").button();
    estilizaBoton("#buscar_CHMC", BTN.BUSCAR);
    saltoSiguiente("#txtNroMedidorBuscar_CHMC", "#buscar_CHMC","car");    
    $("#buscar_CHMC").click(function(){
        isNotVacio($("#txtNroMedidorBuscar_CHMC").val())?funcion_ajax_carga_Historio_Medidor_CHMC($("#txtNroMedidorBuscar_CHMC").val()):$("#txtNroMedidorBuscar_CHMC").focus();
    });
    if($("#autobuscar_CHMCC_Cmed").val()!==''){
        $("#txtNroMedidorBuscar_CHMC").val($("#autobuscar_CHMCC_Cmed").val());
        funcion_ajax_carga_Historio_Medidor_CHMC($("#autobuscar_CHMCC_Cmed").val());
    }
    $(".etiquetasOcultar_CHMC").hide();
    $("#tdEsMedidorRobado_CHMC").hide();
}
function cargarTablaHistorico_CHMCC_Cmed(data){
    jQuery("#listadot_CHMC").jqGrid({
        data: data,
        datatype: "local",
        height: 'auto',
        rowNum: 10,
        rowList: [10,20,30],
        colNames:['N\u00B0','N\u00B0 Inscripci&oacute;n','Tipo Mov.','Fecha Inst','Motivo','Lct.Ini.','Ret Def','Rta Lct','Usuario','Fch. Proceso'],
        colModel:[
        {
            name:'numDetalle',
            index:'numDetalle',
            align:'center',
            sorttype:"int",
            width:50
        },
        {
            name:'numIscripcion', 
            index:'numIscripcion',
            width:90, 
            align:'center'
        },
        {
            name:'idTipoMovT',
            index:'idTipoMovT',
            width:90, 
            align:'center'
        },
        {
            name:'fechaInstalacion',
            index:'fechaInstalacion',
            align:'center', 
            width:80
        },
        {
            name:'idMotivoT',
            index:'idMotivoT', 
            width:80, 
            align:'center'
        },
        {
            name:'lecturaInicial', 
            index:'lecturaInicial', 
            width:50,
            align:'center'
        },
        {
            name:'flagDefinitivo',
            index:'flagDefinitivo', 
            width:50, 
            align:'center'
        },
        {
            name:'rutaLectura', 
            index:'rutaLectura',
            width:45,
            align:'center'
        } ,
{
            name:'usuario', 
            index:'usuario', 
            width:110, 
            align:'center'
        },
        {
            name:'fechaProceso', 
            index:'fechaProceso',
            width:80, 
            align:'center'
        }
        ],
        pager: "#listado_CHMCList",
        viewrecords: true,
        groupingView : {
            groupField : ['numDetalle']
        },
        caption: ""
    });
    $.addBtnImprimir("#listadot_CHMC");
    
}
function funcion_ajax_carga_Historio_Medidor_CHMC(numMedidor){
    
    var exito = false;
    if(numMedidor.length>=1){
        $("#listadoHistorico_CHMC").html("<table id='listadot_CHMC'></table><div id='listado_CHMCList'></div>");             
        ajaxGeneral('CargaHistMedidorCliente.htm', {
            txtNroMedidor_CHMC:$.trim(numMedidor)
        },
        function (){                   
            bloqueaContenedor($("#div_AdminMedHist_CHMC"));
            setMensaje("#mensajes_CHMC","BUSCANDO...",1);                        
            $("#numDetalle_CHMCC_Cmed").val("");
            $("#idTipoMovT_CHMCC_Cmed").val("");
            $("#txtNroIns_CHMC").val("");
            $("#idMedidor_CHMCC_Cmed").val("");
            limpiarEtiquetasInformacion_CHMC();
            $(".etiquetasOcultar_CHMC").hide();
            $("#tdEsMedidorRobado_CHMC").hide();
            $("#tdEsMedidorRobado_CHMC label").html("");
            $("#buscar_CHMC").button("option","disabled",true);
        },
        function(datare){
            ejecutarSuccessDefault(datare,
                function (mensaje, datare){
                    var da= JSON.parse(datare);
                    exito = true;
                    $("#mensajes_CHMC").html(mensaje);
                    $("#txtNroIns_CHMC").val(da.numeroSuministro);
                    $("#txtNombre_CHMC").val(da.nombreTitularSuministro);
                    $("#txtDir_CHMC").val(da.direccionSuministro);
                    $("#txt_marca_CHMC").val(da.marca);
                    $("#txt_anio_frab_CHMC").val(da.anioFabMedidor);
                    $("#txt_capacidad_CHMC").val(da.capacidad);
                    $("#txt_modelo_CHMC").val(da.modelo);
                    $("#txt_diametro_CHMC").val(decodificaHtml(da.diametro));
                    $("#txt_condicion_CHMC").val(da.condicion);
                    if(da.esMedidorRobado){
                        $("#tdEsMedidorRobado_CHMC").show();
                        $("#tdEsMedidorRobado_CHMC label").html("* MEDIDOR HA SIDO REPORTADO COMO ROBADO");
                    }
                    if(!isNaN(da.numeroSuministro)){
                        $(".etiquetasOcultar_CHMC").show();
                    }
                    var datat=da.listaSuministrosHistorico;                    
                    for(var i in datat){
                        datat[i].numDetalle="<input type='button' class='btnTr' disabled value='"+datat[i].numDetalle+"'  />";                         
                        if(datat[i].flagDefinitivo===true) {
                            datat[i].flagDefinitivo="<input type='checkbox' checked='checked' onClick='this.checked= !this.checked'>";            
                        }
                        else{
                            datat[i].flagDefinitivo="<input type='checkbox' onClick='this.checked= !this.checked'>";
                        }
                    }
                    cargarTablaHistorico_CHMCC_Cmed(datat);
                },
                function (mensaje){
                    $("#mensajes_CHMC").html(mensaje);
                    limpiarEtiquetasInformacion_CHMC();
                },
                function (mensaje){
                    $("#mensajes_CHMC").html(mensaje);
                    limpiarEtiquetasInformacion_CHMC();
                });
        },function (){
            desbloqueaContenedor($("#div_AdminMedHist_CHMC"));
        },
        function (){
            desbloqueaContenedor($("#div_AdminMedHist_CHMC"));
            $("#buscar_CHMC").button("option","disabled",false);
            if(exito===true){
                $("#buscar_CHMC").blur();
            }else{
                $("#txtNroMedidorBuscar_CHMC").focus();
            }
        },true
        );
    }
}
function limpiarEtiquetasInformacion_CHMC(){
    $("#txtNroIns_CHMC").val("");
    $("#txtNombre_CHMC").val("");
    $("#txtDir_CHMC").val("");
    $("#txt_marca_CHMC").val("");
    $("#txt_anio_frab_CHMC").val("");
    $("#txt_capacidad_CHMC").val("");
    $("#txt_modelo_CHMC").val("");
    $("#txt_diametro_CHMC").val("");
    $("#txt_condicion_CHMC").val("");
}