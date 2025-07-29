var numTabSelectMDNeg_Mac;
var arrayFechasDeshabilitadasMDNeg_Mac = [];
var fechaActualMDNeg_Mac;
function inicializar_mac_mantenimientoDiasNegociacion(listaProvincias,usuarioProvincia,usuarioDistrito,listaAnios,listaMes,ListaDiasSemana,fechaActual){    
    crearComponentesMDNeg_Mac();
    fechaActualMDNeg_Mac = fechaActual;
    asignarEventosMDNeg_Mac(listaAnios,listaMes,ListaDiasSemana);
    asignarProvinciaDistritosMDNeg_Mac(listaProvincias,usuarioProvincia,usuarioDistrito);    
}
function after_ready_mac_mantenimientoDiasNegociacion(){     
    seleccionarEventoTabMDNeg_Mac();
}
function asignarEventosMDNeg_Mac(listaAnios,listaMes,ListaDiasSemana){
    
    cargaDataAutoComp(listaMes, "#txtTodosDiasMesAnioMesMDNeg_Mac", "#txtDescTodosDiasMesAnioMesMDNeg_Mac", "#txtTodosDiasMesAnioAnioMDNeg_Mac"); 
    cargaDataAutoComp(listaAnios, "#txtTodosDiasMesAnioAnioMDNeg_Mac", "#txtDescTodosDiasMesAnioAnioMDNeg_Mac", "#btnAceptarDiasNegMDNeg_Mac"); 
    saltoSiguiente("#txtDeshabilitarDiasMesAnioDiasMDNeg_Mac","#txtDeshabilitarDiasMesAnioMesMDNeg_Mac","num");
    saltoSiguiente("#txtDeshabilitarDiasMesAnioMesMDNeg_Mac","#txtDeshabilitarDiasMesAnioAnioMDNeg_Mac","num");
    saltoSiguiente("#txtDeshabilitarDiasMesAnioAnioMDNeg_Mac", "#btnDeshabilitarDiasMesAnioMDNeg_Mac");
    saltoSiguiente("#txtNumNegociadoresMDNeg_Mac","#txtNumInspectoresMDNeg_Mac","num");
    saltoSiguiente("#txtNumInspectoresMDNeg_Mac","#btnNumInsNeg","num");
    saltoSiguiente("#txtDeshabilitarDiasEspecialAnioDiaMDNeg_Mac","#txtDeshabilitarDiasEspecialAnioAnioMDNeg_Mac","num");    
    cargaDataAutoComp(listaAnios, "#txtDeshabilitarDiasEspecialAnioAnioMDNeg_Mac", "#txtDescDeshabilitarDiasEspecialAnioAnioMDNeg_Mac", "#btnAceptarDiasNegMDNeg_Mac");     
    cargaDataAutoComp(listaAnios, "#txtTodosDiasAnioMDNeg_Mac", "#txtDescTodosDiasAnioMDNeg_Mac", "#btnAceptarDiasNegMDNeg_Mac");     
    cargaDataAutoComp(ListaDiasSemana, "#txtDeshabilitarDiasEspecialAnioDiaMDNeg_Mac", "#txtDescDeshabilitarDiasEspecialAnioDiaMDNeg_Mac", "#txtDeshabilitarDiasEspecialAnioAnioMDNeg_Mac"); 
    /*
     * Deshabilitar
     */
    reiniciaEventosCheckboxInicialesMDNeg_Mac();
    
    $("#rbDeshabilitarDiasMesAnioMDNeg_Mac").click(function(){
        limpiarComponentesMDNeg_Mac("deshabilitarMDNeg_Mac");
        $("#txtDeshabilitarDiasMesAnioDiasMDNeg_Mac").attr("disabled", false);
        $("#txtDeshabilitarDiasMesAnioMesMDNeg_Mac").attr("disabled", false);
        $("#txtDeshabilitarDiasMesAnioAnioMDNeg_Mac").attr("disabled", false);
        $("#txtDeshabilitarDiasMesAnioDiasMDNeg_Mac").focus();  
    });
    $("#rbDeshabilitarDiasEspecialAnioMDNeg_Mac").click(function(){
        limpiarComponentesMDNeg_Mac("deshabilitarMDNeg_Mac");
        $("#txtDeshabilitarDiasEspecialAnioDiaMDNeg_Mac").attr("disabled", false);
        $("#txtDeshabilitarDiasEspecialAnioAnioMDNeg_Mac").attr("disabled", false);
        $("#txtDeshabilitarDiasEspecialAnioDiaMDNeg_Mac").focus();  
    });
    /*
     * Habilitar
     */
   
    $("#rbTodosDiasAnioMDNeg_Mac").click(function(){
        limpiarComponentesMDNeg_Mac("habilitarMDNeg_Mac");
        $("#txtTodosDiasAnioMDNeg_Mac").attr("disabled", false);
        $("#chkTodosDiasAnioExceptoSabadosMDNeg_Mac").attr("disabled", false);
        $("#chkTodosDiasAnioExceptoDomingosMDNeg_Mac").attr("disabled", false);
        $("#txtTodosDiasAnioMDNeg_Mac").focus();   
    });
    $("#rbTodosDiasMesAnioMDNeg_Mac").click(function(){
        limpiarComponentesMDNeg_Mac("habilitarMDNeg_Mac");
        $("#txtTodosDiasMesAnioMesMDNeg_Mac").attr("disabled", false);
        $("#txtTodosDiasMesAnioAnioMDNeg_Mac").attr("disabled", false);
        $("#chkTodosDiasMesAnioExceptoSabadosMDNeg_Mac").attr("disabled", false);
        $("#chkTodosDiasMesAnioExceptoDomingosMDNeg_Mac").attr("disabled", false);
        $("#txtTodosDiasMesAnioMesMDNeg_Mac").focus();   
    });
    $("#rbTodosDiasDiaAnioMDNeg_Mac").click(function(){
        limpiarComponentesMDNeg_Mac("habilitarMDNeg_Mac");
        $("#txtTodosDiasDiaAnioDiasMDNeg_Mac").attr("disabled", false);
        $("#txtTodosDiasDiaAnioMesMDNeg_Mac").attr("disabled", false);
        $("#txtTodosDiasDiaAnioAnioMDNeg_Mac").attr("disabled", false);
        $("#txtTodosDiasDiaAnioDiasMDNeg_Mac").focus();   
    });
    
    $("#btnAceptarDiasNegMDNeg_Mac").click(function(){        
        preparaAntesGuardarMDNeg_Mac();
    });
    $("#btnMostrarDiasNegociacionMDNeg_Mac").click(function(){
        verificarHabilitarTabsMDNeg_Mac(true);
    });
 
    $("#btnDeshabilitarDiasMesAnioMDNeg_Mac").click(function(){ 
        var arregloEvaluar = [
        {
            id:"#txtDeshabilitarDiasMesAnioDiasMDNeg_Mac",
            descripcion:"D&Iacute;A"
        }
        ];
        var mensaje = evaluarCamposVacios(arregloEvaluar);
        if($.trim(mensaje).length!=0){
            $("#mensajeReporte_AS").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            //            var dia = formateaDiaMes($("#txtDeshabilitarDiasMesAnioDiasMDNeg_Mac").val());    
            //            var mes = formateaDiaMes($("#txtDeshabilitarDiasMesAnioMesMDNeg_Mac").val());    
            //            var anio = $("#txtDeshabilitarDiasMesAnioAnioMDNeg_Mac").val();
            //            var fecha = dia+'/'+mes+'/'+anio;
            //            var msj = esFechaValida(fecha, true, null, null);
            //            if(msj == ''){
            agregarFilaTablaMDNeg_Mac();
            $("#txtDeshabilitarDiasMesAnioDiasMDNeg_Mac").val("");
        //            }else{
        //                $("#mensajeReporte_AS").html("<span class='lbFracaso'>"+msj+"</span>");  
        //            }
            
        }
        
    });  
    $("#btnNumInsNeg").click(function(){ 
        var arregloEvaluar = [
        {
            id:"#txtNumNegociadoresMDNeg_Mac",
            descripcion:"N&Uacute;MERO_NEGOCIADORES"
        },
        {
            id:"#txtNumInspectoresMDNeg_Mac",
            descripcion:"N&Uacute;MERO_INSPECTORES"
        }
        ];
        var mensaje = evaluarCamposVacios(arregloEvaluar);
        if($.trim(mensaje).length!=0){
            $("#mensajeReporte_AS").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            $("#dialog_ModificarNumInspectoresNegociadoresMDNeg_Mac").dialog("open");  
        }
    });
    $("#divNumInsNeg").hide();
    
}
function reiniciaEventosCheckboxInicialesMDNeg_Mac(){
    if($("#rbDeshabilitarDiasMesAnioMDNeg_Mac").is(":checked")){
        limpiarComponentesMDNeg_Mac("deshabilitarMDNeg_Mac");
        $("#txtDeshabilitarDiasMesAnioDiasMDNeg_Mac").attr("disabled", false);
        $("#txtDeshabilitarDiasMesAnioMesMDNeg_Mac").attr("disabled", false);
        $("#txtDeshabilitarDiasMesAnioAnioMDNeg_Mac").attr("disabled", false);        
    }
    if($("#rbTodosDiasAnioMDNeg_Mac").is(":checked")){
        limpiarComponentesMDNeg_Mac("habilitarMDNeg_Mac");
        $("#txtTodosDiasAnioMDNeg_Mac").attr("disabled", false);
        $("#chkTodosDiasAnioExceptoSabadosMDNeg_Mac").removeAttr("checked");
        $("#chkTodosDiasAnioExceptoDomingosMDNeg_Mac").removeAttr("checked");
        $("#chkTodosDiasAnioExceptoSabadosMDNeg_Mac").attr("disabled", false);
        $("#chkTodosDiasAnioExceptoDomingosMDNeg_Mac").attr("disabled", false);
        $("#txtTodosDiasAnioMDNeg_Mac").focus();  
    }
    $("#chkTodosDiasAnioExceptoSabadosMDNeg_Mac")
    $("#chkTodosDiasAnioExceptoDomingosMDNeg_Mac")
    $("#chkTodosDiasMesAnioExceptoSabadosMDNeg_Mac")
    $("#chkTodosDiasMesAnioExceptoDomingosMDNeg_Mac")
    
}

function crearComponentesMDNeg_Mac(){
    
    $("#tabs_Gen_MantDiasNeg_Mac").crearTabs(); 
    $("#tabs_Gen_MantDiasNeg_Mac").tabs({
        disabled: [0,1,2]
    });
    
    $("#dialog-informacionDiaNEgociacionMDNeg_Mac").dialog({
        autoOpen:false,
        modal: true,
        title:"Informaci&oacute;n del D&iacute;a",
        buttons:{
            "Cerrar":function(){
                $(this).dialog("close");
            }
        }
            
    });
    
    $("#btnAceptarDiasNegMDNeg_Mac").button();
    $("#btnAceptarDiasNegMDNeg_Mac").button("option","disabled",true);    
    $("#btnDeshabilitarDiasMesAnioMDNeg_Mac").button();
    $("#btnMostrarDiasNegociacionMDNeg_Mac").button();
    $("#btnNumInsNeg").button();
    estilizaBoton("#btnNumInsNeg",BTN.EDITAR);
    estilizaBoton("#btnAceptarDiasNegMDNeg_Mac",BTN.GUARDAR);
    estilizaBoton("#btnDeshabilitarDiasMesAnioMDNeg_Mac",BTN.AGREGAR);
    
    crearDialogMensajeConfirmacion("#dialog_ConfirmarAgregarDiaMDNeg_Mac", null,function(){
        guardaDiaNegociacionMDNeg_Mac();
    },
    null,"&#191; DESEA ACTIVAR/HABILITAR D&Iacute;AS DE NEGOCIACI&Oacute;N ?");
    crearDialogMensajeConfirmacion("#dialog_ConfirmarDeshabilitarDiaMDNeg_Mac", null,function(){
        guardaDiaNegociacionMDNeg_Mac();
    },
    null,"&#191; DESEA DESHABILITAR D&Iacute;AS DE NEGOCIACI&Oacute;N  ?");
    
    crearDialogMensajeConfirmacion("#dialog_ModificarNumInspectoresNegociadoresMDNeg_Mac", null,function(){
        modificarNumInspectoresNegociadoresDiaNegociacionMDNeg_Mac();
    },
    null,"&#191; DESEA MODIFICAR LOS N&Uacute;MEROS DE NEGOCIADORES Y/O INSPECTORES?");
    
    $("#txtTodosDiasDiaAnioDiasMDNeg_Mac").datepicker({        
        changeMonth: true,
        changeYear: true,
        yearRange : "2005:2028"
    });
    
    $("#txtDeshabilitarDiasMesAnioDiasMDNeg_Mac").datepicker({        
        changeMonth: true,
        changeYear: true,
        yearRange : "2005:2028"
    });
    
    crearTablaMDNeg_Mac();
    
}
function limpiarComponentesMDNeg_Mac(clase){
    $("."+clase).each(function () {
        $(this).val("");
        $(this).attr("disabled", true);        
    });
    $("#chkTodosDiasAnioExceptoSabadosMDNeg_Mac").removeAttr("checked");
    $("#chkTodosDiasAnioExceptoDomingosMDNeg_Mac").removeAttr("checked");
    $("#chkTodosDiasAnioExceptoSabadosMDNeg_Mac").attr("disabled", true);
    $("#chkTodosDiasAnioExceptoDomingosMDNeg_Mac").attr("disabled", true);
    $("#listDeshabilitarDiasMesAnioMDNeg_Mac").clearGridData();
}
function verificarTabSelecMDNeg_Mac(){
    var selected = $('#tabs_Gen_MantDiasNeg_Mac').tabs('option', 'selected');
}
function seleccionarEventoTabMDNeg_Mac(){
    $('#tabs_Gen_MantDiasNeg_Mac').tabs({
        select: function(event,ui) {          
            numTabSelectMDNeg_Mac = ui.index;    
        }
    }); 
}
function arrayComponentesEvaluarMDNeg_Mac(){
    var  agregarHabilitar = [          
    {
        id:"#txtTodosDiasAnioMDNeg_Mac",
        descripcion:"A&Ntilde;O"
    },
    {
        id:"#txtTodosDiasMesAnioMesMDNeg_Mac",
        descripcion:"MES"
    },
    {
        id:"#txtTodosDiasMesAnioAnioMDNeg_Mac",
        descripcion:"A&Ntilde;O"
    },
    {
        id:"#txtTodosDiasDiaAnioDiasMDNeg_Mac",
        descripcion:"D&Iacute;A"
    }
    ];
    var deshabilitar=[
    {
        id:"#txtDeshabilitarDiasEspecialAnioDiaMDNeg_Mac",
        descripcion:"D&Iacute;A_ESPECIAL"
    },
    {
        id:"#txtDeshabilitarDiasEspecialAnioAnioMDNeg_Mac",
        descripcion:"A&Ntilde;O"
    }
    ];
    
    var componentesEvaluar=[];              
    switch (numTabSelectMDNeg_Mac) {
        case 0:
            break;
        case 1:
            componentesEvaluar = agregarHabilitar; 
            break;
        case 2:
            componentesEvaluar = deshabilitar;           
            break;
    }
    
    return componentesEvaluar;
}

function preparaAntesGuardarMDNeg_Mac(){
    var arregloEvaluar = [];
    var arrayComponente = arrayComponentesEvaluarMDNeg_Mac();
    for(var i in arrayComponente){
        if(!$(arrayComponente[i].id).is(":disabled")){
            arregloEvaluar.push({
                id:arrayComponente[i].id,
                descripcion:arrayComponente[i].descripcion
            });
        }        
    }
    var mensaje = evaluarCamposVacios(arregloEvaluar);

    if($.trim(mensaje).length!=0){
        $("#mensajeReporte_AS").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }else {        
        switch (numTabSelectMDNeg_Mac) {     
            case 1:
                $("#dialog_ConfirmarAgregarDiaMDNeg_Mac").dialog("open");        
                break;
            case 2:
                if($("#rbDeshabilitarDiasMesAnioMDNeg_Mac").is(":checked")){
                    var numFila = jQuery("#listDeshabilitarDiasMesAnioMDNeg_Mac").jqGrid('getGridParam', 'records');
                    if(numFila == 0){
                        $("#mensajeReporte_AS").html("<span class='lbFracaso'>DEBE COMPLETAR LA TABLA DE D&Iacute;AS ESPECIALES</span>");   
                    }
                    else{
                        $("#dialog_ConfirmarDeshabilitarDiaMDNeg_Mac").dialog("open");
                    }
                }else{
                 
                    $("#dialog_ConfirmarDeshabilitarDiaMDNeg_Mac").dialog("open");     
                }
                                                  
                
                break;
        }  
    }
}
function guardaDiaNegociacionMDNeg_Mac(){  
    var url = '';
    var data = {};
    var dataProvinciaDistrito = "&corrLocalidad="+$("#txtIdLocalidadMDNeg_Mac").val();
    switch (numTabSelectMDNeg_Mac) {     
        case 1:
            url = "guardaDiaNegociacion.htm";
            data = $("#formTab2MDNeg_Mac").serialize()+dataProvinciaDistrito;  
            if($("#rbTodosDiasAnioMDNeg_Mac").is(":checked")){
                data += "&filtroSabados="+$("#chkTodosDiasAnioExceptoSabadosMDNeg_Mac").is(":checked")+"&filtroDomingos="+$("#chkTodosDiasAnioExceptoDomingosMDNeg_Mac").is(":checked");
            }else if($("#rbTodosDiasMesAnioMDNeg_Mac").is(":checked")){
                data += "&filtroSabados="+$("#chkTodosDiasMesAnioExceptoSabadosMDNeg_Mac").is(":checked")+"&filtroDomingos="+$("#chkTodosDiasMesAnioExceptoDomingosMDNeg_Mac").is(":checked");
            }else{
                data += "&filtroSabados=false&filtroDomingos=false";
            }
            break;
        case 2:
            url = "deshabilitaDiaNegociacion.htm";
            if($("#rbDeshabilitarDiasMesAnioMDNeg_Mac").is(":checked")){
                data = "fechas="+JSON.stringify(getDataFromTablaMDNeg_Mac())+dataProvinciaDistrito;                
            }else{
                data = $("#formTab3MDNeg_Mac").serialize()+dataProvinciaDistrito;
            }                          
            break;
    }        
   
    ajaxGeneral(url,data, function(){
        $("#btnAceptarDiasNegMDNeg_Mac").blur();
        $("#mensajeReporte_AS").html("<span class='lbinfo2'>GUARDANDO D&Iacute;AS...</span>");
        $("#btnAceptarDiasNegMDNeg_Mac").button("option","disabled",true);     
        $("#dialog_ConfirmarAgregarDiaMDNeg_Mac").dialog("close");
        
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,datat){                
            $("#mensajeReporte_AS").html(msg);       
            setTimeout(function(){                
                mostrarTodosDiasNegociacionDeshabilitadosMDNeg_Mac();
                seleccionaTabMDNeg();               
                $('#rbTodosDiasAnioMDNeg_Mac').attr('checked', true);                
                $('#rbDeshabilitarDiasMesAnioMDNeg_Mac').attr('checked', true);
                reiniciaEventosCheckboxInicialesMDNeg_Mac();
            },T_NORMAL);            
        },function(msg){
            $("#mensajeReporte_AS").html(msg);                    
        },function(msg){
            $("#mensajeReporte_AS").html(msg);
        });
    }, function(){}, function(){       
        
        }, false); 
}

function agregarFilaTablaMDNeg_Mac(){
    var listFechas = {};
    var numFila = jQuery("#listDeshabilitarDiasMesAnioMDNeg_Mac").jqGrid('getGridParam', 'records') + 1;
    listFechas.id = numFila;
    listFechas.fecha = $("#txtDeshabilitarDiasMesAnioDiasMDNeg_Mac").val();
    listFechas.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027  id='btnDelISS_Mac' onclick='eliminarFilaMDNeg_Mac("+numFila+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    $("#listDeshabilitarDiasMesAnioMDNeg_Mac").addRowData($("#listDeshabilitarDiasMesAnioMDNeg_Mac").getGridParam('records'),listFechas,"last");
    $("#listDeshabilitarDiasMesAnioMDNeg_Mac").trigger('reloadGrid');   
}
function eliminarFilaMDNeg_Mac(numFecha){     
    $("#listDeshabilitarDiasMesAnioMDNeg_Mac").delRowData(numFecha);
    $("#listDeshabilitarDiasMesAnioMDNeg_Mac").trigger('reloadGrid');         
  
}
function seleccionaTabMDNeg(){
    $("#tabs_Gen_MantDiasNeg_Mac").tabs({
        selected: 0
    });
}
function getDataFromTablaMDNeg_Mac(){
    var listTmp= [];
    listTmp = eval($("#listDeshabilitarDiasMesAnioMDNeg_Mac").getGridParam('data'));
    var list = [];
    for(var i in listTmp){
        var srv = {};
        srv.fecha = listTmp[i].fecha;
        list.push(srv);
    }
    return list;
}

function crearTablaMDNeg_Mac(){
    $("#tablaDeshabilitarDiasMesAnioMDNeg_Mac").html("<table id='listDeshabilitarDiasMesAnioMDNeg_Mac' class='w40'></table><div id='plistDeshabilitarDiasMesAnioMDNeg_Mac' class='w40'></div>");
    jQuery("#listDeshabilitarDiasMesAnioMDNeg_Mac").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        width:230,                
        rowNum: 3,
        rowList: [5],
        colNames:['id','Fecha', '<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel:[
        {
            name:'id',
            index:'id',
            sorttype:"int",
            width:1,
            align:'center',
            key:true
        },
        {
            name:'fecha',
            index:'fecha',
            width:5,
            align:'center',
            key:true
        },

        {
            name:'btnEliminar',
            index:'btnEliminar', 
            width:1,
            align:'center'
        }
        ],
        pager: "#plistDeshabilitarDiasMesAnioMDNeg_Mac",
        viewrecords: true,
        hidegrid: false          
    });     
}

function crearCalendarioMDNeg_Mac(){
    $("#calendarioMDNeg_Mac").datepicker({
        changeYear : true,
        changeMonth : true,
        yearRange : "2024:2028", 
        beforeShowDay: modificarDiasCalendarioMDNeg_Mac ,
        onSelect: function(date,i){
            muestraDialogoInformacionDiaNegociacionMDNeg_Mac(date);
        }
    });
    
    $("#calendarioMDNeg_Mac").datepicker( "setDate", fechaActualMDNeg_Mac );
    $("#calendarioMDNeg_Mac table tbody tr td a").removeClass("ui-state-highlight ui-state-active ui-state-default").blur();
  
    $("#calendarioMDNeg_Mac").datepicker("option",$.datepicker.regional['es'] );
    $("#calendarioMDNeg_Mac").css("display","inline");
   
}
function modificarDiasCalendarioMDNeg_Mac(date){      
   
    var dmy = formateaDiaMes(date.getDate()) + "/" + formateaDiaMes(date.getMonth()+1) + "/" + date.getFullYear();
    if ($.inArray(dmy, arrayFechasDeshabilitadasMDNeg_Mac) < 0) {
        return [false,"","D&iacute;a Bloqueado"];
    }
    return [true,".ui-state-active","D&iacute;a DesBloqueado"]; 
}

function mostrarTodosDiasNegociacionDeshabilitadosMDNeg_Mac(){
    var data = {
        corrLocalidad : $("#txtIdLocalidadMDNeg_Mac").val()
    }
    arrayFechasDeshabilitadasMDNeg_Mac = [];
    ajaxGeneral("mostrarTodosDiasNegociacion.htm",data, function(){
        $("#btnAceptarDiasNegMDNeg_Mac").blur();
        $("#mensajeReporte_AS").html("<span class='lbinfo2'>BUSCANDO D&Iacute;AS DESHABILTADOS...</span>");
        $("#btnAceptarDiasNegMDNeg_Mac").button("option","disabled",true);       
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,datat){
            var miData = JSON.parse(datat);
            $("#mensajeReporte_AS").html(msg);            
            for(var i in miData){                
                arrayFechasDeshabilitadasMDNeg_Mac.push(miData[i].fecha);    
            }  
        },function(msg){
            $("#mensajeReporte_AS").html(msg);                    
        },function(msg){
            $("#mensajeReporte_AS").html(msg);
        });
    }, function(){}, function(){
        $("#btnAceptarDiasNegMDNeg_Mac").button("option","disabled",false);
    }, false);
    
    crearCalendarioMDNeg_Mac();
}
function evaluaFormatoFechaHabilitarMDNeg_Mac(){
    var resultado = true;
    var msj = '';
    var dia, mes, anio, fecha;
    if($("#rbTodosDiasAnioMDNeg_Mac").is(":checked")){
        anio = $("#txtTodosDiasAnioMDNeg_Mac").val();
        msj = esFechaValida(anio, null, null, true);        
    }else if($("#rbTodosDiasMesAnioMDNeg_Mac").is(":checked")){
        mes = formateaDiaMes($("#txtTodosDiasMesAnioMesMDNeg_Mac").val());    
        anio = $("#txtTodosDiasMesAnioAnioMDNeg_Mac").val();
        fecha = mes+'/'+anio;
        msj = esFechaValida(fecha, null, true, null);   
    }else if($("#rbTodosDiasDiaAnioMDNeg_Mac").is(":checked")){
        dia = formateaDiaMes($("#txtTodosDiasDiaAnioDiasMDNeg_Mac").val());    
        mes = formateaDiaMes($("#txtTodosDiasDiaAnioMesMDNeg_Mac").val());    
        anio = $("#txtTodosDiasDiaAnioAnioMDNeg_Mac").val();
        fecha = dia+'/'+mes+'/'+anio;
        msj = esFechaValida(fecha, true, null, null);   
    }
    if(msj != ''){
        $("#mensajeReporte_AS").html("<span class='lbFracaso'>"+msj+"</span>");  
        resultado = false;
    }
    return resultado;
        
}
function evaluaFormatoFechaDeshabilitarMDNeg_Mac(){
    var anio, msj;
    var resultado = true;
    if($("#rbDeshabilitarDiasEspecialAnioMDNeg_Mac").is(":checked")){
        anio = $("#txtDeshabilitarDiasEspecialAnioAnioMDNeg_Mac").val();
        msj = esFechaValida(anio, null, null, true);        
    }
    if(msj != ''){
        $("#mensajeReporte_AS").html("<span class='lbFracaso'>"+msj+"</span>");  
        resultado = false;
    }
    return resultado;
}
function asignarProvinciaDistritosMDNeg_Mac(listaProvincias,usuarioProvincia,usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaMDNeg_Mac",
        descCompProvincia : "#txtDescProvinciaMDNeg_Mac",
        idCompDistrito : "#txtIdDistritoMDNeg_Mac",
        descCompDistrito : "#txtDescDistritoMDNeg_Mac",
        idCompSiguiente : "#txtIdLocalidadMDNeg_Mac",
        funcionDistrito: funcionAutoCompDistrito_MDN
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito); 
}

function funcionAutoCompDistrito_MDN(idProvincia){
    
    return function(idDistrito){            
        //obtenerLocalidades(idProvincia, idDistrito, "#txtIdLocalidadMDNeg_Mac", "#txtDescLocalidadMDNeg_Mac", "#btnMostrarDiasNegociacionMDNeg_Mac", null, false, null)         ;
        obtenerLocalidadesAutoProvDist(idProvincia,idDistrito,"#txtIdLocalidadMDNeg_Mac", "#txtDescLocalidadMDNeg_Mac", "#btnMostrarDiasNegociacionMDNeg_Mac", null, false);
    }
}

function verificarHabilitarTabsMDNeg_Mac(EventoBotonOCalendario){    
    //SeleccionaBotonCalendario Boton=true, calendario=false
    var arregloEvaluar = [
    {
        id:"#txtIdProvinciaMDNeg_Mac",
        descripcion:"PROVINCIA"
    },
    {
        id:"#txtIdDistritoMDNeg_Mac",
        descripcion:"DISTRITO"
    },
    {
        id:"#txtIdLocalidadMDNeg_Mac",
        descripcion:"LOCALIDAD"
    }
    ];
    var mensaje = evaluarCamposVacios(arregloEvaluar);
    if($.trim(mensaje).length!=0){
        $("#mensajeReporte_AS").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        return false;
    }else{
        if(EventoBotonOCalendario){
        mostrarTodosDiasNegociacionDeshabilitadosMDNeg_Mac();                            
        $('#tabs_Gen_MantDiasNeg_Mac').tabs('enable', 0);
        $('#tabs_Gen_MantDiasNeg_Mac').tabs('enable', 1);
        $('#tabs_Gen_MantDiasNeg_Mac').tabs('enable', 2);
        seleccionaTabMDNeg();
        $("#btnAceptarDiasNegMDNeg_Mac").button("option","disabled",false);
        return true;
        }else return true;
    }
 
}
function muestraDialogoInformacionDiaNegociacionMDNeg_Mac(date){
    //    $("#dialog-informacionDiaNEgociacionMDNeg_Mac").dialog("open");
    //    $("#txtDlgFechaNegociacion").blur();
    //    $("#txtDlgFechaNegociacion").val(date);
    $("#divNumInsNeg").show();
    $("#txtFechaNumInsNegDNeg_Mac").val(date);
    $("#txtNumNegociadoresMDNeg_Mac").focus();
    if(!verificarHabilitarTabsMDNeg_Mac(false))return;
    buscarDiaNegociacionMDNeg_Mac();
}
function buscarDiaNegociacionMDNeg_Mac(){
    console.log("buscarDiaNegociacion: ");
    var data = {
        corrLocalidad: $("#txtIdLocalidadMDNeg_Mac").val(),
        fecha: $("#txtFechaNumInsNegDNeg_Mac").val()        
    };         
    ajaxGeneral("buscarDiaNegociacion.htm",data, function(){
        $("#btnNumInsNeg").blur();
        $("#mensajeReporte_AS").html("<span class='lbinfo2'>BUSCANDO D&Iacute;AS...</span>");
        $("#btnNumInsNeg").button("option","disabled",true);       
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,datat){                
            $("#mensajeReporte_AS").html(msg);   
            var data = JSON.parse(datat);
            $("#txtNumNegociadoresMDNeg_Mac").val(data.numNegociadores);
            $("#txtNumInspectoresMDNeg_Mac").val(data.numInspectores);
        },function(msg){
            $("#mensajeReporte_AS").html(msg);                    
        },function(msg){
            $("#mensajeReporte_AS").html(msg);
        });
    }, function(){}, function(){       
        $("#btnNumInsNeg").button("option","disabled",false);
    }, false); 
}
function modificarNumInspectoresNegociadoresDiaNegociacionMDNeg_Mac(){  
    var data = {
        corrLocalidad: $("#txtIdLocalidadMDNeg_Mac").val(),
        fecha: $("#txtFechaNumInsNegDNeg_Mac").val(),
        numInspectores: $("#txtNumInspectoresMDNeg_Mac").val(),
        numNegociadores: $("#txtNumNegociadoresMDNeg_Mac").val(),
        flagAsignarInsNegPorDiaMes: $("#rbInsNegPorDiaMDNeg_Mac").is(":checked")//dia=true
    };         
    ajaxGeneral("modificarNumInpectoresNegociadores.htm",data, function(){
        $("#btnNumInsNeg").blur();
        $("#mensajeReporte_AS").html("<span class='lbinfo2'>MODIFICANDO D&Iacute;AS...</span>");
        $("#btnNumInsNeg").button("option","disabled",true);       
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,datat){                
            $("#mensajeReporte_AS").html(msg);  
            setTimeout(function(){                
                //mostrarTodosDiasNegociacionDeshabilitadosMDNeg_Mac();
                seleccionaTabMDNeg();               
                $('#rbTodosDiasAnioMDNeg_Mac').attr('checked', true);                
                $('#rbDeshabilitarDiasMesAnioMDNeg_Mac').attr('checked', true);
                //$("#divNumInsNeg").hide();
                //reiniciaEventosCheckboxInicialesMDNeg_Mac();
            },T_NORMAL);             
        },function(msg){
            $("#mensajeReporte_AS").html(msg);                    
        },function(msg){
            $("#mensajeReporte_AS").html(msg);
        });
    }, function(){}, function(){       
        $("#btnNumInsNeg").button("option","disabled",false); 
    }, false); 
}