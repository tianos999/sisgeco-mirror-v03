
function inicializar_ota_mantenimientoProyectoOtassPersonalMetas(listaProyectoOtassZonal, listaTipoPersonalOtass, fechaActual){
    crearComponentesMPOPM_OTA(fechaActual);
    asignatEventosMPOPM_OTA(listaProyectoOtassZonal, listaTipoPersonalOtass);
}
function crearComponentesMPOPM_OTA(fechaActual){
    $("#btnBuscarMPOPM_OTA").button(); 
    $("#btnNuevaMetaMPOPM_OTA").button();
    $("#btnGuardarMPOPM_OTA").button();
    $("#btnEliminarMPOPM_OTA").button();
    $("#btnCerrarMPOPM_OTA").button();
    $("#buscarPersonaMPOPM_OTA").button(); 
    
    estilizaBoton("#btnBuscarMPOPM_OTA", BTN.BUSCAR);
    estilizaBoton("#btnNuevaMetaMPOPM_OTA", BTN.NUEVO);
    estilizaBoton("#buscarPersonaMPOPM_OTA", BTN.BUSCAR);
    estilizaBoton("#btnGuardarMPOPM_OTA", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMPOPM_OTA", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnCerrarMPOPM_OTA", BTN.CANCELAR);
    
    crearTablaMetasTotalMPOPM_OTA("#tbProyectoOtassPersonalMetasTotalMPOPM_OTA","#pTbProyectoOtassPersonalMetasTotalMPOPM_OTA");
    crearTablaMetasPersonalMPOPM_OTA("#tbProyectoOtassPersonalMetasMPOPM_OTA","#pTbProyectoOtassPersonalMetaMPOPM_OTA");
    crearTablaMetasPersonalDetalleMPOPM_OTA("#tbProyectoOtassPersonalMetaDetalleMPOPM_OTA","#pTbProyectoOtassPersonalMetaDetalleMPOPM_OTA");
    crearTablaMetasBienesServiciosMPOPM_OTA("#tbProyectoOtassBienesServicioMetasMPOPM_OTA","#pTbProyectoOtassBienesServicioMetasMPOPM_OTA");
    crearTablaSaldoMPOPM_OTA("#tbProyectoOtassSaldoMPOPM_OTA","#pTbProyectoOtassSaldoMPOPM_OTA");
    crearTablaEstadoSituacionalFinanciero1MPOPM_OTA("#tbEstadoSituacionalFinanciero1MPOPM_OTA","#pTbEstadoSituacionalFinanciero1MPOPM_OTA");
    crearTablaEstadoSituacionalFinanciero2MPOPM_OTA("#tbEstadoSituacionalFinanciero2MPOPM_OTA","#pTbEstadoSituacionalFinanciero2MPOPM_OTA");
    crearTablaEstadoSituacionalFinanciero3MPOPM_OTA("#tbEstadoSituacionalFinanciero3MPOPM_OTA","#pTbEstadoSituacionalFinanciero3MPOPM_OTA");
    
    $("#tabs_MPOPM_OTA").crearTabs();
}
function asignatEventosMPOPM_OTA(listaProyectoOtassZonal, listaTipoPersonalOtass){
    var idProvincia = $("#txtIdProvinciaMPOPM_OTA").val();
    var idDistrito = $("#txtIdDistritoMPOPM_OTA").val();    
    var idProyectoOtass = $("#txtIdProyectoOtassMPOPM_OTA").val();
    if(idProvincia.trim() !== "" && idDistrito.trim() !== "" && idProyectoOtass.trim() !== "") buscarMetasMPOPM_OTA(idProvincia, idDistrito, idProyectoOtass);
    
    $("#btnBuscarMPOPM_OTA").click(function () { verificarCamposBuscarMPOPM_OTA(); });     
    $("#btnNuevaMetaMPOPM_OTA").click(function(){ nuevaMetaMPOPM_OTA(); });
//    $("#btnNuevaMetaMPOPM_OTA").click(function(){ testMPOPM_OTA(); });
    $("#buscarPersonaMPOPM_OTA").click(function (){ buscarPersonaMPOPM_OTA(); });
    $("#btnGuardarMPOPM_OTA").click(function (){ verificarDatosMPOPM_OTA(); });
    $("#btnCerrarMPOPM_OTA").click(function (){ cerrarDetalleMPOPM_OTA(); });
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listasMPOPM_OTA.listaProvincias,
        usuarioProvincia: listasMPOPM_OTA.usuarioProvincia,
        usuarioDistrito: listasMPOPM_OTA.usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaMPOPM_OTA",
        descCompProvincia: "#txtDescProvinciaMPOPM_OTA",
        idCompDistrito: "#txtIdDistritoMPOPM_OTA",
        descCompDistrito: "#txtDescDistritoMPOPM_OTA",
        idCompSiguiente: "#txtIdProyectoOtassMPOPM_OTA",
        booTodos: true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    
    cargaDataAutoComp(agregaItemTodasIntervenciones(listasMPOPM_OTA.listaProyectoOtass).sort(sortById), "#txtIdProyectoOtassMPOPM_OTA", "#txtDesProyectoOtassMPOPM_OTA", "#txtIdActividadMPOPM_OTA");        
    crearDialogMensajeConfirmacion("#dialog-registrarPersonaMPOPM_OTA", null,function(){ registrarPersonaMPOPM_OTA(); $("#dialog-registrarPersonaMPOPM_OTA").dialog("close"); },null, "&#191; SEGURO QUE DESEA GUARDAR?");
    
//    cargaDataAutoComp(listaProyectoOtassZonal, "#txtIdProyectoOtassZonalMPOPM_OTA", "#txtDesProyectoOtassZonalMPOPM_OTA", "#txtIdTipoPersonalOtassMPOPM_OTA");
//    cargaDataAutoComp(listaTipoPersonalOtass, "#txtIdTipoPersonalOtassMPOPM_OTA", "#txtDesTipoPersonalOtassMPOPM_OTA", "#txtFechaInicioTrabajoMPOPM_OTA", null, 1, '9117', null);    

    saltoSiguiente("#txtDniMPOPM_OTA", "#buscarPersonaMPOPM_OTA");        
    saltoSiguiente("#txtFechaInicioTrabajoMPOPM_OTA", "#txtFechaFinTrabajoMPOPM_OTA");            
    saltoSiguiente("#txtFechaFinTrabajoMPOPM_OTA", "#txtFechaFinTrabajoMPOPM_OTA");
    
    asignarValorAC("#txtIdProvinciaMPOPM_OTA","#txtDescProvinciaMPOPM_OTA", "0");
    $("#txtIdDistritoMPOPM_OTA").val("0");
    $("#txtDescDistritoMPOPM_OTA").val("EMPRESA");
    asignarValorAC("#txtIdProyectoOtassMPOPM_OTA","#txtDesProyectoOtassMPOPM_OTA", "0");
}
function verificarCamposBuscarMPOPM_OTA() {   
    var campos = [        
//        {id: "#txtIdProvinciaMPOPM_OTA", descripcion: "PROVINCIA"},
//        {id: "#txtIdDistritoMPOPM_OTA", descripcion: "DISTRITO"},
        {id: "#txtIdProyectoOtassMPOPM_OTA", descripcion: "ID_PROYECTO"}
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length !== 0) setMensaje("#mensajeMPOPM_OTA", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    else {        
        var idProvincia = $("#txtIdProvinciaMPOPM_OTA").val();
        var idDistrito = $("#txtIdDistritoMPOPM_OTA").val();        
        var idProyectoOtass = $("#txtIdProyectoOtassMPOPM_OTA").val();
        buscarMetasMPOPM_OTA(idProvincia, idDistrito, idProyectoOtass);
    }    
}
function crearTablaMetasTotalMPOPM_OTA(tabla, pie){    
    var c = ['ID', 'META FISICA PROGRAMADA', 'AVANCE FISICO EJECUTADO', 'META FINANCIERA PROGRAMADA', 'AVANCE FINANCIERO EJECUTADO'];
    var cm = [                
        {name:'id',index:'id',width:150,align:'center',key:true,hidden:true},
        {name:'metaFisicaProgramada',index:'metaFisicaProgramada',width:150,align:'center',formatter:'number',formatoptions:{thousandsSeparator: ' ',decimalPlaces: 0,defaultValue: '0'}},
        {name:'metaFisicaEjecutada',index:'metaFisicaEjecutada',width:150,align:'center',formatter:'number',formatoptions:{thousandsSeparator: ' ',decimalPlaces: 0,defaultValue: '0'}},
        {name:'metaFinancieraProgramada',index:'metaFinancieraProgramada',width:150,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutada',index:'metaFinancieraEjecutada',width:150,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}}        
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:730,
        caption: 'Metas Personal Otass Total',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 30, 
        rowList: [30,50,100], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false
//        ,pager: pie
    });
    $(tabla).trigger('reloadGrid');        
}
var subgrid = "";
function crearTablaMetasPersonalMPOPM_OTA(tabla, pie){
    // para veridficar los datos antes de enviar
    $.extend($.jgrid.defaults, {
        ajaxRowOptions: {
            beforeSend: function (postdata, objeto1) {
//                        console.log('Before Row Send: ' + postdata);
                 console.log(postdata.data);
                var data = JSON.stringify(postdata);
                var myArray = Object.values(postdata);
                console.log(postdata); 
                console.log(data);                                                                
                console.log(myArray);                               
            }
        }
    });
    
    var c = ['ID META AUX', 'ID META', 'ID PERSONA', 'NOMBRES', 'TIPO PERSONAL', 'PROYECTO', 'PROVINCIA', 'DISTRITO', 'ID SUPERIOR', 'T. M. FIS.', 'T. M. FIN.', 'HABILITADO'];
    var cm = [        
        {name:'idMeta',index:'idMeta',width:1,align:'center',key:true,hidden:true},
        {name:'idMetaAux',index:'idMetaAux',width:1,align:'center',hidden:true},        
        {name:'idPersona',index:'idPersona',width:1,align:'center'},
        {name:'nombreCompleto',index:'nombreCompleto',width:2,align:'center'},
        {name:'desTipoPersonalT',index:'desTipoPersonalT',width:1,align:'center'},
        {name:'nombreProyectoOtass',index:'nombreProyectoOtass',width:1,align:'center'},
        {name:'desProvincia',index:'desProvincia',width:1,align:'center',hidden:true},
        {name:'desDistrito',index:'desDistrito',width:1,align:'center',hidden:true},
        {name:'idSuperior',index:'idSuperior',width:1,align:'center'},
        {name:'totalMetaFisica',index:'totalMetaFisica',width:1,align:'center',formatter:'number',formatoptions:{thousandsSeparator: ' ',decimalPlaces: 0,defaultValue: '0'}},
        {name:'totalMetaFinanciera',index:'totalMetaFinanciera',width:1,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'flagHabilitado',index:'flagHabilitado',width:1,align:'center',formatter: function(cellvalue) {return cellvalue=="false" ? "NO" : "SI";}, stype: 'select',searchoptions: { value: ":TODOS;true:SI;false:NO" }}
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm,
        width:730,
        caption: 'Metas Personal Otass',
        height: 'auto', 
//        url: 'seguridadComercial/consultarMetasJQG.htm',
//        datatype: 'JSON',         
        url: '',
        datatype: 'local',         
        cellsubmit:'clientArray', 
        rowNum: 30, 
        rowList: [30,50,100], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        pager: pie,
        subGrid: true,
        //cellEdit: true, // AL CARGA TODAS LAS CELAS MARCDAS COMO editable: true SON EDITABLES, SI SE QUITA NO SON EDITABLES HASTA QUE SE LE INDIQUE
        subGridRowExpanded: function(subgrid_id, row_id) { 
            var lastsel3;
            var subgrid_table_id = subgrid_id+"_t";
            subgrid = subgrid_table_id;
            var pager_id = "p_"+subgrid_table_id;
            $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
            jQuery("#"+subgrid_table_id).jqGrid({
                    url: 'seguridadComercial/buscarMetaDetalles.htm?idMeta='+row_id+'&jqgrid='+true,
                    datatype: 'JSON',
                    colNames: ['ID', 'N&deg; ENTR.', 'M. FIS. PRO.', 'AVA. FIS.', 'M. FIN. FRO.', 'AVA. FIN.', '% AVANCE', 'FEC. INI.', 'FEC. FIN', 'PAGO', 'DOC. SUS.'],
                    colModel: [                            
                            {name:'idMetaDetalle',index:'idMetaDetalle',width:50,align:'center',key:true,hidden:true},
                            {name:'entregable',index:'entregable',width:60,align:'center'},
                            {name:'metaFisica',index:'metaFisica',width:60,align:'center',editable:true,formatter:'number',formatoptions:{thousandsSeparator: ' ',decimalPlaces: 0,defaultValue: '0'}},
                            {name:'avanceFisico',index:'avanceFisico',width:60,align:'center',formatter:'number',formatoptions:{thousandsSeparator: ' ',decimalPlaces: 0,defaultValue: '0'}},
                            {name:'metaFinanciera',index:'metaFinanciera',width:60,align:'center',editable:true,formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
                            {name:'avanceFinanciero',index:'avanceFinanciero',width:60,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
                            {name:'porcentajeAvance',index:'porcentajeAvance',width:60,align:'center'},
//                            {name:'diasPlazo',index:'diasPlazo',width:90,align:'center',editable:true}
                            {name:'fechaInicio',index:'fechaInicio',width:60,align:'center',editable:true,sorttype:"date"},
                            {name:'fechaFin',index:'fechaFin',width:60,align:'center',editable:true,sorttype:"date"},
                            {name:'montoPago',index:'montoPago',width:60,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
                            {name:'url',index:'url',width:60,align:'center'},
                    ],
                    rowNum:20,
//                    rownumbers:true,
                    pager: pager_id,
                    height: '100%',
                    loadComplete: function(data){ // FUCNION PARA CARGAR DATA DE buscarMetaDetalles USANDO VERSION 4.4.3
//                        console.log("loadComplete");                        
//                        console.log("data: " + data);
//                        $("#"+subgrid_table_id).addRowData($("#"+subgrid_table_id).getGridParam('records') + 1, data,'last');
//                        $("#"+subgrid_table_id).trigger('reloadGrid');
                    },
                    editurl:'seguridadComercial/registrarActualizarMetaDetalle.htm?idMeta='+row_id+'&jqgrid='+true+'&idMetaDetalle='+null //ADD ROW
                    ,onSelectRow: function (id, status, e) {
                        console.log("onSelectRow: " + id);
                        if(id && id!==lastsel3){
                            jQuery(this).jqGrid('restoreRow',lastsel3);
                            jQuery(this).jqGrid('editRow',id,true,pickdates);
                            lastsel3=id;
                        }
                        //DEL ROW
                        var rowData = $(this).getRowData(id);
                        var idMetaDetalle = rowData.idMetaDetalle;                        
//                        console.log("onSelectRow: idMetaDetalle: " + idMetaDetalle);
                        var editUrl = 'seguridadComercial/registrarActualizarMetaDetalle.htm?idMeta='+row_id+'&idMetaDetalle='+idMetaDetalle+'&jqgrid='+true;
                        $(this).jqGrid('setGridParam', {editurl: editUrl});
                    }
            });
//            jQuery("#"+subgrid_table_id).on("blur", "td[role='gridcell']", function () {
//                console.log('BLUR');
//                var rowId = $(this).closest('tr.jqgrow').attr('id');
//                var colName = $(this).attr('aria-describedby').split('_')[1];
//                var cellValue = $(this).text();
//                console.log("Celda fuera de foco:", "Fila", rowId, "Columna", colName, "Valor", cellValue);
//            });

            jQuery("#"+subgrid_table_id).jqGrid('navGrid',"#"+pager_id,{edit:false,add:false,del:true}, {}, {}
                ,
                {                    
                    onclickSubmit: function (params, postdata) {
                        console.log('Eliminando fila:')                        
                        console.log('params.oper:' + params.oper + " | postadata: " + postdata);
                        var editUrl = 'seguridadComercial/eliminarMetaDetalle.htm?idMetaDetalle='+postdata;
                        $(this).jqGrid('setGridParam', {editurl: editUrl});
//                        return {processing: false}; // o false si no quieres procesar la eliminación                    
                    }                 
                }
            ); 
            
            jQuery("#"+subgrid_table_id).jqGrid('inlineNav',"#"+pager_id
                ,
                { // SE DEBE USAR CON LA VERSION 4.4.3 PARA CARGAR LA DATA DESPUÉS HACER DEL EDITURL
                    editParams : {
                        keys: true,
                        aftersavefunc: function(rowId, response){                            
                            console.log('rowId: ', rowId);
                            console.log('Fila editada: ', response.responseText);
                            var result = JSON.parse(response.responseText);                        
                            //var dataj = JSON.parse(result.data);
                            $("#"+subgrid_table_id).addRowData($("#"+subgrid_table_id).getGridParam('records') + 1, result,'last');
                            $("#"+subgrid_table_id).trigger('reloadGrid');
                        }
                    },
                    addParams: {
                        useFormatter: false,
                        addRowParams: {
                            keys: true,
//                                oneditfunc: null,
//                                successfunc: null,
//                                url: 'URL_de_tu_servidor', // Aquí deberías proporcionar la URL de tu servidor para la inserción
//                                extraparam: {},
                            aftersavefunc: function(rowid, response) {
//                                console.log('Fila insertada. Respuesta del servidor:', response.responseText);
                                var result = JSON.parse(response.responseText);                        
                                //var dataj = JSON.parse(result.data);
                                $("#"+subgrid_table_id).addRowData($("#"+subgrid_table_id).getGridParam('records') + 1, result,'last');
                                $("#"+subgrid_table_id).trigger('reloadGrid');
                            }
//                                ,errorfunc: null,
//                                afterrestorefunc: null,
//                                restoreAfterError: true,
//                                mtype: 'POST',
//                                focusField: 0,
                        }
                    }
                }
            );
             
	}
    });    
    $(tabla).trigger('reloadGrid'); // SE USA PARA QUE CARGE EL ID DE COLUMNA QUE SE ASIGNO A LA COLUMNA FUNCIONE        
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);        
}
function pickdates(id){
        console.log(id);
        console.log(subgrid);
	jQuery("#"+id+"_fechaInicio","#"+subgrid).datepicker({dateFormat:"dd/mm/yy"});
	jQuery("#"+id+"_fechaFin","#"+subgrid).datepicker({dateFormat:"dd/mm/yy"});
}
// PRIMERA TABLA USADA PARA MOSTRAR DETALLES DE LA META SELECCIONADA
function crearTablaMetasPersonalDetalleMPOPM_OTA(tabla, pie){    
    var c = ['ID META DETALLE', 'META FISICA', 'AVANCE FISICO', 'META FINANCIERA', 'AVANCE FINANCIERO', '% AVANCE', 'DIAS PLAZO'];
    var cm = [        
        {name:'idMetaDetalle',index:'idMetaDetalle',width:1,align:'center',key:true},
        {name:'metaFisica',index:'metaFisica',width:1,align:'center'},
        {name:'avanceFisico',index:'avanceFisico',width:1,align:'center'},
        {name:'metaFinanciera',index:'metaFinanciera',width:1,align:'center'},
        {name:'avanceFinanciero',index:'avanceFinanciero',width:1,align:'center'},
        {name:'porcentajeAvance',index:'porcentajeAvance',width:1,align:'center'},
        {name:'diasPlazo',index:'diasPlazo',width:1,align:'center'}
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:700,
        caption: 'Detalle Metas Personal Otass',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        pager: pie        
    });
    $(tabla).trigger('reloadGrid');        
    $.addBtnImprimir(tabla);
}
//var subgrid2 = "";
function crearTablaMetasBienesServiciosMPOPM_OTA(tabla, pie){
    var c = ['Id Bien Servicio','Id Bien Servicio','Tipo Bien Servicio','Descripcion','Proyecto','Tot. Meta Fis.','Tot. Meta Fin.'];
    var cm = [
        {name:'idBienServicio',index:'idBienServicio',width:2,align:'center',hidden:false,key:true},
        {name:'idBienServicioAux',index:'idBienServicioAux',width:2,align:'center',hidden:true},
        {name:'desTipoBienServcioT',index:'desTipoBienServcioT',width:2,align:'center'},
        {name:'descripcion',index:'descripcion',width:5,align:'center'},
        {name:'nombreProyectoOtass',index:'nombreProyectoOtass',width:3,align:'center'},
        {name:'totalMetaFisica',index:'totalMetaFisica',width:2,align:'center'},
        {name:'totalMetaFinanciera',index:'totalMetaFinanciera',width:2,align:'center'}
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm,
        width:730,
        caption: 'Bienes Servicios',
        height: 'auto',          
        url: '',
        datatype: 'local',         
        cellsubmit:'clientArray', 
        rowNum: 30, 
        rowList: [30,50,100], 
        viewrecords: true, 
        viewGrid: true,
        hidegrid: false,
        pager: pie,
        subGrid: true,
        subGridRowExpanded: function(subgrid_id, row_id) { 
            //var lastsel3;
            var subgrid_table_id = subgrid_id+"_t";
            subgrid2 = subgrid_table_id;
            var pager_id = "p_"+subgrid_table_id;
            $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
            jQuery("#"+subgrid_table_id).jqGrid({
                    url: 'seguridadComercial/buscarBienesServiciosMetaDetalles.htm?idBienServicio='+row_id+'&jqgrid='+true,
                    datatype: 'JSON',
                    colNames: ['ID', 'N\xB0 ENTR.', 'N\xB0 RUC', 'PROVEEDOR','M. FIS. PRO.', /*'AVA. FIS.',*/ 'M. FIN. FRO.', /*'AVA. FIN.', '% AVANCE',*/ 'FEC. INI.', 'FEC. FIN', 'PAGO', 'DOC. SUS.'],
                    colModel: [                            
                            {name:'idBienServicioDetalle',index:'idBienServicioDetalle',width:50,align:'center',key:true,hidden:true},
                            {name:'entregable',index:'entregable',width:60,align:'center'},
                            {name:'numDocumento',index:'numDocumento',width:60,align:'center',editable:true},
                            {name:'nombreProveedor',index:'nombreProveedor',width:150,align:'center',editable:true},
                            {name:'metaFisica',index:'metaFisica',width:70,align:'center',editable:true,formatter:'number',formatoptions:{thousandsSeparator: ' ',decimalPlaces: 0,defaultValue: '0'}},
//                            {name:'avanceFisico',index:'avanceFisico',width:60,align:'center',formatter:'number',formatoptions:{thousandsSeparator: ' ',decimalPlaces: 0,defaultValue: '0'}},
                            {name:'metaFinanciera',index:'metaFinanciera',width:70,align:'center',editable:true,formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
//                            {name:'avanceFinanciero',index:'avanceFinanciero',width:60,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
//                            {name:'porcentajeAvance',index:'porcentajeAvance',width:60,align:'center'},//                            {name:'diasPlazo',index:'diasPlazo',width:90,align:'center',editable:true}
                            {name:'fechaInicio',index:'fechaInicio',width:60,align:'center',editable:true,sorttype:"date"},
                            {name:'fechaFin',index:'fechaFin',width:60,align:'center',editable:true,sorttype:"date"},
                            {name:'montoPago',index:'montoPago',width:60,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
                            {name:'url',index:'url',width:50,align:'center',edittype:'text'}
                    ],
                    rowNum:20,
                    pager: pager_id,
                    height: '100%',
                    loadComplete: function(data){},
                    editurl:'seguridadComercial/registrarActualizarBienesServiciosMetaDetalle.htm?idBienServicio='+row_id+'&jqgrid='+true+'&idBienServicioDetalle='+null //ADD ROW
                    ,onSelectRow: function (id, status, e) {
                        console.log("onSelectRow: " + id);
//                        if(id && id!==lastsel3){
//                            jQuery(this).jqGrid('restoreRow',lastsel3);
//                            jQuery(this).jqGrid('editRow',id,true,pickdates2);
//                            lastsel3=id;
//                        }
                        //DEL ROW
                        var rowData = $(this).getRowData(id);
                        var idBienServicioDetalle = rowData.idBienServicioDetalle;                        
                        var editUrl = 'seguridadComercial/registrarActualizarBienesServiciosMetaDetalle.htm?idBienServicio='+row_id+'&idBienServicioDetalle='+idBienServicioDetalle+'&jqgrid='+true;
                        $(this).jqGrid('setGridParam', {editurl: editUrl});
                    }
            });
            jQuery("#"+subgrid_table_id).jqGrid('navGrid',"#"+pager_id,{edit:false,add:false,del:true}, {}, {}
                ,
                {                    
                    onclickSubmit: function (params, postdata) {
                        console.log('Eliminando fila:')                        
                        console.log('params.oper:' + params.oper + " | postadata: " + postdata);
                        var editUrl = 'seguridadComercial/eliminarBienesServiciosMetaDetalle.htm?idBienServicioDetalle='+postdata;
                        $(this).jqGrid('setGridParam', {editurl: editUrl});
//                        return {processing: false}; // o false si no quieres procesar la eliminación                    
                    }                 
                }
            ); 
            
            jQuery("#"+subgrid_table_id).jqGrid('inlineNav',"#"+pager_id
                ,
                { // SE DEBE USAR CON LA VERSION 4.4.3 PARA CARGAR LA DATA DESPUÉS HACER DEL EDITURL
                    editParams : {
                        keys: true,
                        aftersavefunc: function(rowId, response){                            
                            console.log('rowId: ', rowId);
                            console.log('Fila editada: ', response.responseText);
                            var result = JSON.parse(response.responseText);                                                    
                            $("#"+subgrid_table_id).addRowData($("#"+subgrid_table_id).getGridParam('records') + 1, result,'last');
                            $("#"+subgrid_table_id).trigger('reloadGrid');
                        }
                    },
                    addParams: {
                        useFormatter: false,
                        addRowParams: {
                            keys: true,
                            aftersavefunc: function(rowid, response) {
                                var result = JSON.parse(response.responseText);                                                        
                                $("#"+subgrid_table_id).addRowData($("#"+subgrid_table_id).getGridParam('records') + 1, result,'last');
                                $("#"+subgrid_table_id).trigger('reloadGrid');
                            }
                        }
                    }
                }
            );
             
	}                
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}
function pickdates2(id){
        console.log(id);
        console.log(subgrid2);
	jQuery("#"+id+"_fechaInicio","#"+subgrid).datepicker({dateFormat:"dd/mm/yy"});
	jQuery("#"+id+"_fechaFin","#"+subgrid).datepicker({dateFormat:"dd/mm/yy"});
}
function crearTablaSaldoMPOPM_OTA(tabla, pie){
    var c = ['Id Saldo','Id Saldo','Tipo Saldo','Tipo Personal','Tipo Bien/Servicio','Proyecto','Descripcion','Total Meta Fisica','Und. Medida','Total Meta Financiera'];
    var cm = [
        {name:'idSaldo',index:'idSaldo',width:1,align:'center',hidden:false,key:true},
        {name:'idSaldoAux',index:'idSaldoAux',width:1,align:'center',hidden:true},
        {name:'desTipoSaldoT',index:'desTipoSaldoT',width:3,align:'center'},
        {name:'desTipoPersonalT',index:'desTipoPersonalT',width:3,align:'center'},
        {name:'desTipoBienServicioT',index:'desTipoBienServicioT',width:3,align:'center'},
        {name:'nombreProyectoOtass',index:'nombreProyectoOtass',width:3,align:'center'},
        {name:'descripcion',index:'descripcion',width:5,align:'center'},
        {name:'totalMetaFisica',index:'totalMetaFisica',width:2,align:'center'},
        {name:'desUnidadMedidaMetaFisicaT',index:'desUnidadMedidaMetaFisicaT',width:2,align:'center'},
        {name:'totalMetaFinanciera',index:'totalMetaFinanciera',width:2,align:'center'}
    ];
    tableToGrid(tabla, {
        colNames:c,
        colModel:cm,
        width:700,
        caption: 'SALDO',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit:'clientArray',
        rowNum: 10,
        rowList: [10,15,20],
        viewrecords: true,
        viewGrid:true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}
function crearTablaEstadoSituacionalFinanciero1MPOPM_OTA(tabla, pie){    
    var c = ['ID INTERVENCION', 'INTERVENCION', 'DENOMINACION', 'META FINANCIERA PROGRAMADA', 'META FINANCIERA COMPROMETIDA', 'META FINANCIERA EJECUTADA', '% AVANCE FINANCIERO'];
    var cm = [        
        {name:'idProyectoOtass',index:'idProyectoOtass',width:1,align:'center',key:true,hidden:true},
        {name:'nombreProyectoOtass',index:'nombreProyectoOtass',width:1,align:'center'},
        {name:'descripcion',index:'descripcion',width:3,align:'center'},
        {name:'metaFinancieraProgramada',index:'metaFinancieraProgramada  ',width:1,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraComprometida',index:'metaFinancieraComprometida',width:1,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutada',index:'metaFinancieraEjecutada',width:1,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvance',index:'porcentajeAvance',width:1,align:'center'}
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:730,
        caption: 'Estado Situacional Financiero 1 (TOTAL)',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');        
    $.addBtnImprimir(tabla);
}
function crearTablaEstadoSituacionalFinanciero2MPOPM_OTA(tabla, pie){    
    var c = [
        'ID INTERVENCION', 'INTERVENCION', 'DENOMINACION', 'META FIN. (DU)', 'META FIN. TRANS.' , 'SALDO',
        'META FIN. PRO.', 'META FIN. EJE.', '% AVA.', 'AVA. ACUMULADO', '% AVA. ACUMULADO',
        'META FIN. PRO.', 'META FIN. EJE.', '% AVA.', 'AVA. ACUMULADO', '% AVA. ACUMULADO',
        'META FIN. PRO.', 'META FIN. EJE.', '% AVA.', 'AVA. ACUMULADO', '% AVA. ACUMULADO',
        'META FIN. PRO.', 'META FIN. EJE.', '% AVA.', 'AVA. ACUMULADO', '% AVA. ACUMULADO',
        'TOT. FIN. EJE.', 'TOT. % AVA.'
    ];
    var cm = [        
        {name:'idProyectoOtass',index:'idProyectoOtass',width:0,align:'center',key:true,hidden:true},
        {name:'nombreProyectoOtass',index:'nombreProyectoOtass',width:100,align:'center'},
        {name:'descripcion',index:'descripcion',width:150,align:'center'},
        {name:'metaFinancieraProgramada',index:'metaFina0ncieraProgramada',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},        
        {name:'metaFinancieraTransferida',index:'metaFinancieraTransferida',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},        
        
        {name:'saldo',index:'saldo',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},        
        
        {name:'metaFinancieraProgramadaSeptiembre',index:'metaFinancieraProgramadaSeptiembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutadaSeptiembre',index:'metaFinancieraEjecutadaSeptiembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceSeptiembre',index:'poporcentajeAvanceSeptiembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'avanceAcumuladoSeptiembre',index:'avanceAcumuladoSeptiembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAcumuladoSeptiembre',index:'porcentajeAvanceAcumuladoSeptiembre',align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        
        {name:'metaFinancieraProgramadaOctubre',index:'metaFinancieraProgramadaOctubre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutadaOctubre',index:'metaFinancieraEjecutadaOctubre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},        
        {name:'porcentajeAvanceOctubre',index:'poporcentajeAvanceOctubre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'avanceAcumuladoOctubre',index:'avanceAcumuladoOctubre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAcumuladoOctubre',index:'porcentajeAvanceAcumuladoOctubre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        
        {name:'metaFinancieraProgramadaNoviembre',index:'metaFinancieraProgramadaNoviembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutadaNoviembre',index:'metaFinancieraEjecutadaNoviembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceNoviembre',index:'poporcentajeAvanceNoviembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'avanceAcumuladoNoviembre',index:'avanceAcumuladoNoviembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAcumuladoNoviembre',index:'porcentajeAvanceAcumuladoNoviembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        
        {name:'metaFinancieraProgramadaDiciembre',index:'metaFinancieraProgramadaDiciembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutadaDiciembre',index:'metaFinancieraEjecutadaDiciembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceDiciembre',index:'poporcentajeAvanceDiciembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'avanceAcumuladoDiciembre',index:'avanceAcumuladoDiciembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAcumuladoDiciembre',index:'porcentajeAvanceAcumuladoDiciembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        
        {name:'totalFinancieroEjecutado',index:'totalFinancieroEjecutado',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'totalPorcentajeAvance',index:'totalPorcentajeAvance',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:730,
        caption: 'Estado Situacional Financiero 2 (Año 2023)',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        shrinkToFit: false,
        pager: pie
    });
    insertarColumnaGrupoHeader(tabla,
        creaArrayGroupHeader(
            [
            "metaFinancieraProgramadaSeptiembre",5,"SEPTIEMBRE 2023",
            "metaFinancieraProgramadaOctubre",5,"OCTUBRE 2023",
            "metaFinancieraProgramadaNoviembre",5,"NOVIEMBRE 2023",
            "metaFinancieraProgramadaDiciembre",5,"DICIEMBRE 2023"            
            ])
    );
    $(tabla).trigger('reloadGrid');        
    jQuery(tabla).navGrid($(tabla).getGridParam('pager'), { edit: false, add: false, del: false, search: false, refresh: false });
    $.addBtnExportar(tabla,pie,'PDF', function(labelBoton){ exportarReporteMPOPM_Estadistico_2_OTA(labelBoton); }); 
    $.addBtnExportar(tabla,pie,'XLS', function(labelBoton){ exportarReporteMPOPM_Estadistico_2_OTA(labelBoton); }); 
    
// LOS SIGUIENTE METODOD YA SE PASARON A UN MÉTODO    
//    $(tabla).navButtonAdd(pie, {
//        caption: "PDF",
//        buttonicon: "ui-icon-document",
//        onClickButton: function () {
//            if($(tabla).getGridParam("reccount")>0) exportarReporteMPOPM_OTA('pdf');
//        },
//        position: "last"
//    });
//    $(tabla).navButtonAdd(pie, {
//        caption: "XLS",
//        buttonicon: "ui-icon-calculator",
//        onClickButton: function () {
//            if($(tabla).getGridParam("reccount")>0) exportarReporteMPOPM_OTA('xls');
//        },
//        position: "last"
//    });
}
//function exportarReporteMPOPM_OTA(tabla){
//    var wb = XLSX.utils.table_to_book(document.getElementById(tabla));
//    XLSX.writeFile(wb, "SheetJSTable.xlsx");
//}

function crearTablaEstadoSituacionalFinanciero3MPOPM_OTA(tabla, pie){    
    var c = [
        'ID INTERVENCION', 'INTERVENCION', 'DENOMINACION', 'META FIN. (DU)', 'META FIN. TRANS.' , 'SALDO',
        'META FIN. PRO.', 'META FIN. EJE.', '% AVA.', 'AVA. ACUMULADO', '% AVA. ACUMULADO',
        'META FIN. PRO.', 'META FIN. EJE.', '% AVA.', 'AVA. ACUMULADO', '% AVA. ACUMULADO',
        'META FIN. PRO.', 'META FIN. EJE.', '% AVA.', 'AVA. ACUMULADO', '% AVA. ACUMULADO',
        'META FIN. PRO.', 'META FIN. EJE.', '% AVA.', 'AVA. ACUMULADO', '% AVA. ACUMULADO',
        'META FIN. PRO.', 'META FIN. EJE.', '% AVA.', 'AVA. ACUMULADO', '% AVA. ACUMULADO',
        'META FIN. PRO.', 'META FIN. EJE.', '% AVA.', 'AVA. ACUMULADO', '% AVA. ACUMULADO',
        'META FIN. PRO.', 'META FIN. EJE.', '% AVA.', 'AVA. ACUMULADO', '% AVA. ACUMULADO',
        'TOT. FIN. EJE.', 'TOT. % AVA.'
    ];
    var cm = [        
        {name:'idProyectoOtass',index:'idProyectoOtass',width:0,align:'center',key:true,hidden:true},
        {name:'nombreProyectoOtass',index:'nombreProyectoOtass',width:100,align:'center'},
        {name:'descripcion',index:'descripcion',width:150,align:'center'},
        {name:'metaFinancieraProgramada',index:'metaFina0ncieraProgramada',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},        
        {name:'metaFinancieraTransferida',index:'metaFinancieraTransferida',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},        
        
        {name:'saldo',index:'saldo',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},        
        
        {name:'metaFinancieraProgramadaJunio',index:'metaFinancieraProgramadaJunio',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutadaJunio',index:'metaFinancieraEjecutadaJunio',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceJunio',index:'poporcentajeAvanceJunio',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'avanceAcumuladoJunio',index:'avanceAcumuladoJunio',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAcumuladoJunio',index:'porcentajeAvanceAcumuladoJunio',align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        
        {name:'metaFinancieraProgramadaJulio',index:'metaFinancieraProgramadaJulio',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutadaJulio',index:'metaFinancieraEjecutadaJulio',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},        
        {name:'porcentajeAvanceJulio',index:'poporcentajeAvanceJulio',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'avanceAcumuladoJulio',index:'avanceAcumuladoJulio',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAcumuladoJulio',index:'porcentajeAvanceAcumuladoJulio',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        
        {name:'metaFinancieraProgramadaAgosto',index:'metaFinancieraProgramadaAgosto',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutadaAgosto',index:'metaFinancieraEjecutadaAgosto',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAgosto',index:'poporcentajeAvanceAgosto',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'avanceAcumuladoAgosto',index:'avanceAcumuladoAgosto',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAcumuladoAgosto',index:'porcentajeAvanceAcumuladoAgosto',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        
        
        {name:'metaFinancieraProgramadaSeptiembre',index:'metaFinancieraProgramadaSeptiembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutadaSeptiembre',index:'metaFinancieraEjecutadaSeptiembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceSeptiembre',index:'poporcentajeAvanceSeptiembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'avanceAcumuladoSeptiembre',index:'avanceAcumuladoSeptiembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAcumuladoSeptiembre',index:'porcentajeAvanceAcumuladoSeptiembre',align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        
        {name:'metaFinancieraProgramadaOctubre',index:'metaFinancieraProgramadaOctubre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutadaOctubre',index:'metaFinancieraEjecutadaOctubre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},        
        {name:'porcentajeAvanceOctubre',index:'poporcentajeAvanceOctubre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'avanceAcumuladoOctubre',index:'avanceAcumuladoOctubre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAcumuladoOctubre',index:'porcentajeAvanceAcumuladoOctubre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        
        {name:'metaFinancieraProgramadaNoviembre',index:'metaFinancieraProgramadaNoviembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutadaNoviembre',index:'metaFinancieraEjecutadaNoviembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceNoviembre',index:'poporcentajeAvanceNoviembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'avanceAcumuladoNoviembre',index:'avanceAcumuladoNoviembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAcumuladoNoviembre',index:'porcentajeAvanceAcumuladoNoviembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        
        {name:'metaFinancieraProgramadaDiciembre',index:'metaFinancieraProgramadaDiciembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'metaFinancieraEjecutadaDiciembre',index:'metaFinancieraEjecutadaDiciembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceDiciembre',index:'poporcentajeAvanceDiciembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'avanceAcumuladoDiciembre',index:'avanceAcumuladoDiciembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'porcentajeAvanceAcumuladoDiciembre',index:'porcentajeAvanceAcumuladoDiciembre',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        
        {name:'totalFinancieroEjecutado',index:'totalFinancieroEjecutado',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'totalPorcentajeAvance',index:'totalPorcentajeAvance',width:100,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:730,
        caption: 'Estado Situacional Financiero 3 (Año 2024)',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        shrinkToFit: false,
        pager: pie
    });
    insertarColumnaGrupoHeader(tabla,
        creaArrayGroupHeader(
            [
            "metaFinancieraProgramadaSeptiembre",5,"JUNIO 2024",
            "metaFinancieraProgramadaOctubre",5,"JULIO 2024",
            "metaFinancieraProgramadaNoviembre",5,"AGOSTO 2024",
            "metaFinancieraProgramadaDiciembre",5,"SEPTIEMBRE 2024",
            "metaFinancieraProgramadaDiciembre",5,"OCTUBRE 2024",        
            "metaFinancieraProgramadaDiciembre",5,"NOVIEMBRE 2024",            
            "metaFinancieraProgramadaDiciembre",5,"DICIEMBRE 2024"           
            ])
    );
    $(tabla).trigger('reloadGrid');        
    jQuery(tabla).navGrid($(tabla).getGridParam('pager'), { edit: false, add: false, del: false, search: false, refresh: false });
    $.addBtnExportar(tabla,pie,'PDF', function(labelBoton){ exportarReporteMPOPM_Estadistico_3_OTA(labelBoton); }); 
    $.addBtnExportar(tabla,pie,'XLS', function(labelBoton){ exportarReporteMPOPM_Estadistico_3_OTA(labelBoton); }); 
}
function exportarReporteMPOPM_Estadistico_2_OTA(extension){
    var idProvincia= $("#txtIdProvinciaMPOPM_OTA").val();
    var idDistrito= $("#txtIdDistritoMPOPM_OTA").val();
    var idProyectoOtass = $("#txtIdProyectoOtassMPOPM_OTA").val();
    var fileName = 'REPORTE DE ESTADO SITUACIONAL FINANCIERO DEL PLAN DE INTEVENCIONES';
    $.download('exportarReporteEstadisticoEstadoSituacionalFinaciero2.htm','fileName='+fileName+'&format='+extension+'&idProvincia='+idProvincia+'&idDistrito='+ idDistrito +'&idProyectoOtass='+idProyectoOtass, null, "mensajeMPOPM_OTA", "EXPORTANDO...", "SE EXPORTO CORRECTAMENTE", "OCURRIO UN ERROR AL INTENTAR EXPORTAR");
}
function exportarReporteMPOPM_Estadistico_3_OTA(extension){
    var idProvincia= $("#txtIdProvinciaMPOPM_OTA").val();
    var idDistrito= $("#txtIdDistritoMPOPM_OTA").val();
    var idProyectoOtass = $("#txtIdProyectoOtassMPOPM_OTA").val();
    var fileName = 'REPORTE DE ESTADO SITUACIONAL FINANCIERO DEL PLAN DE INTEVENCIONES';
    $.download('exportarReporteEstadisticoEstadoSituacionalFinaciero3.htm','fileName='+fileName+'&format='+extension+'&idProvincia='+idProvincia+'&idDistrito='+ idDistrito +'&idProyectoOtass='+idProyectoOtass, null, "mensajeMPOPM_OTA", "EXPORTANDO...", "SE EXPORTO CORRECTAMENTE", "OCURRIO UN ERROR AL INTENTAR EXPORTAR");
}
function buscarMetasMPOPM_OTA(idProvincia, idDistrito, idProyectoOtass){
    
    var data = {        
        idProvincia: idProvincia,        
        idDistrito: idDistrito,
        idProyectoOtass: idProyectoOtass       
    }
    
    ajaxGeneralMejorado(["mensajeMPOPM_OTA", "BUSCANDO TOTALES..."], ".clsBtnMPOPM_OTA", ["tbProyectoOtassPersonalMetasTotalMPOPM_OTA", 2, 1], "buscarMetasTotal.htm", data, function(){}, 
    function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});  
            
    ajaxGeneralMejorado(["mensajeMPOPM_OTA", "BUSCANDO METAS DEL PERSONAL..."], ".clsBtnMPOPM_OTA", ["tbProyectoOtassPersonalMetasMPOPM_OTA", 0], "buscarMetas.htm", data, function(){}, 
    function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});  
    
    ajaxGeneralMejorado(["mensajeMPOPM_OTA", "BUSCANDO METAS DE BIENES Y SERVICIOS..."], ".clsBtnMPOPM_OTA", ["tbProyectoOtassBienesServicioMetasMPOPM_OTA", 0], "buscarBienesServiciosMetas.htm", data, function(){}, 
    function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});  
    
    ajaxGeneralMejorado(["mensajeMPOPM_OTA", "BUSCANDO SALDO..."], ".clsBtnMPOPM_OTA", ["tbProyectoOtassSaldoMPOPM_OTA", 0], "buscarSaldos.htm", data, function(){}, 
    function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});  
    
    ajaxGeneralMejorado(["mensajeMPOPM_OTA", "BUSCANDO SITUACION FINANCIERA 1 (TOTAL)..."], ".clsBtnMPOPM_OTA", ["tbEstadoSituacionalFinanciero1MPOPM_OTA", 0], "estadisticosEstadoSituacionalFinanciero1.htm", data, function(){}, 
    function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});}); 
    
    ajaxGeneralMejorado(["mensajeMPOPM_OTA", "BUSCANDO SITUACION FINANCIERA 2 (AÑO 2023)..."], ".clsBtnMPOPM_OTA", ["tbEstadoSituacionalFinanciero2MPOPM_OTA", 0], "estadisticosEstadoSituacionalFinanciero2.htm", data, function(){}, 
    function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});  
    
    ajaxGeneralMejorado(["mensajeMPOPM_OTA", "BUSCANDO SITUACION FINANCIERA 3 (AÑO 2024)..."], ".clsBtnMPOPM_OTA", ["tbEstadoSituacionalFinanciero3MPOPM_OTA", 0], "estadisticosEstadoSituacionalFinanciero3.htm", data, function(){}, 
    function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});  
}
function nuevaMetaMPOPM_OTA(){
    console.log("nuevaMetaMPOPM_OTA");
    $("#btnNuevaMetaMPOPM_OTA").hide();
    bajarPantallaParaDetalle("#tbProyectoOtassPersonalMetasMPOPM_OTA"); 
    $("#divMPOPMD_OTA").show();    
    limpiarFormulatioConClase("clsTxtMPOPM_OTA", "txtDniMPOPM_OTA", ["txtDniMPOPM_OTA"], ["mensajeDetalleMPOPM_OTA", "INGRESE DATOS"]);;        
}
function buscarPersonaMPOPM_OTA(){    
    if($("#buscarPersonaMPOPM_OTA").attr("value") == "NUEVO"){
        limpiarFormulatioConClase("clsTxtMPOPM_OTA", "txtDniMPOPM_OTA",["txtDniMPOPM_OTA"], ["mensajeDetalleMPOPM_OTA", "INGRESE DATOS"]);;
    }else{
        var dni = $("#txtDniMPOPM_OTA").val();
        if(dni.length !=8){
            setMensaje("#mensajeDetalleMPOPM_OTA", "EL ID PERSONA DEBE TENER 8 DIGITOS", 3, true);
            $("#txtDniMPOPM_OTA").focus();
            return;
        }           
        ajaxGeneralMejorado(["mensajeDetalleMPOPM_OTA", "BUSCANDO..."], ".clsBtnMPOPM_OTA", null, "buscarPersonaOtass.htm", {dni:dni}, function(){
        },  function(datar, lblMje){
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){                
                dataUsuario = JSON.parse(data);
                $("#txtDniMPOPM_OTA").val(dataUsuario.idUsuario);
                $("#txtDniMPOPM_OTA").attr('readonly', true);
                $("#txtNombresMPOPM_OTA").html(dataUsuario.nombreCompletoUsuario);                                
                $("#txtIdProyectoOtassZonalMPOPM_OTA").focus();
                ponerTextBoton("#buscarPersonaMPOPM_OTA", "NUEVO");
            });
        });       
    }
}
function verificarDatosMPOPM_OTA(){
    var campos = [];        
    campos.push({ id:"#txtDniMPOPM_OTA", descripcion:"DNI"});    
    campos.push({ id:"#txtIdProyectoOtassZonalMPOPM_OTA", descripcion:"PROYECTO"});
    campos.push({ id:"#txtIdTipoPersonalOtassMPOPM_OTA", descripcion:"TIPO_PERSONAL"});
    
    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeDetalleMPOPM_OTA", "CAMPOS FALTANTES: "+salida, 3);
        return;
    }
    if($("#txtDniMPOPM_OTA").val().length!= 8){
        setMensaje("#mensajeDetalleMPOPM_OTA", "EL CAMPO DNI DENE CONTENER 8 DIGITOS", 3);
        $("#txtDniMPOPM_OTA").focus();
        return;
    }   
    if($("#txtNombresMPOPM_OTA").html().length==0){
        setMensaje("#mensajeDetalleMPOPM_OTA", "PRIMERO DEBE BUSCAR UN USUARIO VÁLIDO", 3);
        $("#txtDniMPOPM_OTA").focus();
        return;
    }  
    setMensaje("#mensajeDetalleMPOPM_OTA", "", 1);
    $("#dialog-registrarPersonaMPOPM_OTA").dialog("open");
}

function registrarPersonaMPOPM_OTA(){
    var data = {
        dni: $("#txtDniMPOPM_OTA").val(),
        idProyectoOtassZonal: $("#txtIdProyectoOtassZonalMPOPM_OTA").val(),        
        idTipoPersonalOtass: $("#txtIdTipoPersonalOtassMPOPM_OTA").val(),
        fechaInicioTrabajo: $("#txtFechaInicioTrabajoMPOPM_OTA").val(),       
        fechaFinTrabajo: $("#txtFechaFinTrabajoMPOPM_OTA").val()        
    };    
    ajaxGeneralMejorado(["mensajeDetalleMPOPM_OTA", "REGISTRANDO..."], ".clsBtnMPOPM_OTA", null, "registrarPersonaOtass.htm", data, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                consultarPersonalOtass();
        });});       
}
function consultarPersonalOtassMPOPM_OTA(){
    ajaxGeneralMejorado(["mensajeMPOPM_OTA", "CONSULTANDO..."], null, null, "consultarPersonalOtass.htm", data, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                var listaPersonalOtass = data.listaPersonalOtass;
                $("#tbProyectoOtassPersonalMetasMPOPM_OTA").jqGrid('setGridParam', { data: listaPersonalOtass });
                $("#tbProyectoOtassPersonalMetasMPOPM_OTA").trigger('reloadGrid');
        });});
}
function cerrarDetalleMPOPM_OTA(){
    $("#divMPOPMD_OTA").hide();
    $("#btnNuevaMetaMPOPM_OTA").show();
}
function cargarDetalleMPOPM_OTA(idMeta){
    ajaxGeneralMejorado(["mensajeMPOPM_OTA", "BUSCANDO..."], null, null, "buscarMetaDetalles.htm", {jqgrid:false, idMeta:idMeta}, function(){},
        function(datar, lblMje){
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){                
                var listaMetaDetalle = JSON.parse(data);
                $("#divTbProyectoOtassPersonalMetaDetalleMPOPM_OTA").show();
                $("#tbProyectoOtassPersonalMetaDetalleMPOPM_OTA").clearGridData();
                $("#tbProyectoOtassPersonalMetaDetalleMPOPM_OTA").jqGrid('setGridParam', { data: listaMetaDetalle });
                $("#tbProyectoOtassPersonalMetaDetalleMPOPM_OTA").trigger('reloadGrid');
        });});
}

function testMPOPM_OTA(){
    row = {
        idMeta: 1, 
        idMetaAux : 1, 
        idPersona : "45062626",
        nombreCompleto : "NILSON BARRIOS", 
        desTipoPersonalT : "JEFE", 
        nombreProyectoOtass : "INTERVENCION 1"
    };
    
    $("#tbProyectoOtassPersonalMetasMPOPM_OTA").addRowData($("#tbProyectoOtassPersonalMetasMPOPM_OTA").getGridParam('records') + 1, row,'last');                  
    $("#tbProyectoOtassPersonalMetasMPOPM_OTA").trigger('reloadGrid');
}

function cargaMantenimientoDocumentoSustentoDePersonaMPOPM_OTA(idMetaDetalle) {
    if (!crearTabNuevo('accionMantenimientoProyectoOtassDocumentoSustento', 'MANTENIMIENTO DOCUMENTO SUSTENTO', AREA.OTASS)) {
        var arr = $("a:contains('MANTENIMIENTO DOCUMENTO SUSTENTO')");
        if (arr !== undefined && arr != null && arr.length != 0) {            
            $("#btnNuevoMPODS_OTA").click();
            // $("#txtIdMetaDetalleMPODS_OTA").val(idMetaDetalle);
            //cargarDatosAnterioresMPODS_OTA(idMetaDetalle, null, idTipoDocumentoOrigenT, codigoDocumentoOrigen, fechaDocumentoOrigen);
            cargarUltimoDocumentoSustentoMPODS_OTA(idMetaDetalle, null);
            $(arr[0]).click();            
        }
    }else{
        setTimeout(function () {
            $("#btnNuevoMPODS_OTA").click();
            // $("#txtIdMetaDetalleMPODS_OTA").val(idMetaDetalle);
            //cargarDatosAnterioresMPODS_OTA(idMetaDetalle, null, idTipoDocumentoOrigenT, codigoDocumentoOrigen, fechaDocumentoOrigen);
            cargarUltimoDocumentoSustentoMPODS_OTA(idMetaDetalle, null);
        }, T_NORMAL);          
    }
}

function cargaMantenimientoDocumentoSustentoDeBienServicioMPODS_OTA(idBienServicioDetalle) {
    if (!crearTabNuevo('accionMantenimientoProyectoOtassDocumentoSustento', 'MANTENIMIENTO DOCUMENTO SUSTENTO', AREA.OTASS)) {
        var arr = $("a:contains('MANTENIMIENTO DOCUMENTO SUSTENTO')");
        if (arr !== undefined && arr != null && arr.length != 0) {            
            $("#btnNuevoMPODS_OTA").click();
            // $("#txtIdBienServicioDetalleMPODS_OTA").val(idBienServicioDetalle);
            cargarUltimoDocumentoSustentoMPODS_OTA(null, idBienServicioDetalle);
            $(arr[0]).click();
        }
    }else{
        setTimeout(function () {
            $("#btnNuevoMPODS_OTA").click();
            // $("#txtIdBienServicioDetalleMPODS_OTA").val(idBienServicioDetalle);
            cargarUltimoDocumentoSustentoMPODS_OTA(null, idBienServicioDetalle);
        }, T_NORMAL);          
    }
}
