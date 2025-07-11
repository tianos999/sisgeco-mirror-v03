function inicializar_ota_mantenimientoProyectoOtassBienesServicios(){
    crearComponentesMPOBS_OTA();
    asignatEventosMPOBS_OTA();
}
function crearComponentesMPOBS_OTA(){
    $("#btnNuevoMPOBS_OTA").button();
    $("#btnRegistrarMPOBS_OTA").button();
    $("#btnEliminarMPOBS_OTA").button();
    $("#btnLimpiarMPOBS_OTA").button();
    $("#btnCerrarMPOBS_OTA").button();

    estilizaBoton("#btnNuevoMPOBS_OTA", BTN.NUEVO);
    estilizaBoton("#btnRegistrarMPOBS_OTA", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMPOBS_OTA", BTN.ELIMINAR);
    estilizaBoton("#btnLimpiarMPOBS_OTA", BTN.NUEVO);
    estilizaBoton("#btnCerrarMPOBS_OTA", BTN.CANCELAR);

    crearTablaMPOBS_OTA("#tbBienesServiciosMPOBS_OTA","#pTbBienesServiciosMPOBS_OTA");
}
function asignatEventosMPOBS_OTA(){
    $("#btnNuevoMPOBS_OTA").click(function(){ nuevoMPOBS_OTA(); });
    $("#btnRegistrarMPOBS_OTA").click(function (){ verificarDatosMPOBS_OTA(); });
    $("#btnEliminarMPOBS_OTA").click(function (){ confirmarEliminarMPOBS_OTA(); });
    $("#btnLimpiarMPOBS_OTA").click(function (){ nuevoMPOBS_OTA(); });
    $("#btnCerrarMPOBS_OTA").click(function (){ cerrarDetalleMPOBS_OTA(); });

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listasMPOBS_OTA.listaProvincias,
        usuarioProvincia: listasMPOBS_OTA.usuarioProvincia,
        usuarioDistrito: listasMPOBS_OTA.usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaMPOBS_OTA",
        descCompProvincia: "#txtDescProvinciaMPOBS_OTA",
        idCompDistrito: "#txtIdDistritoMPOBS_OTA",
        descCompDistrito: "#txtDescDistritoMPOBS_OTA",
        //idCompSiguiente: "#",
        booTodos: true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

    crearDialogMensajeConfirmacion("#dialog-registrarMPOBS_OTA", null,function(){ registrarMPOBS_OTA(); $("#dialog-registrarMPOBS_OTA").dialog("close");},null, "&#191; SEGURO QUE DESEA GUARDAR?");
    crearDialogMensajeConfirmacion("#dialog-eliminarMPOBS_OTA", null,function(){ eliminarMPOBS_OTA(); $("#dialog-eliminarMPOBS_OTA").dialog("close");},null, "&#191; SEGURO QUE DESEA ELIMINAR?");
    
    cargaDataAutoComp(listasMPOBS_OTA.listaTipoBienServicio, "#txtIdTipoBienServicioTMPOBS_OTA", "#txtDesTipoBienServicioTMPOBS_OTA", "#txtIdProyectoOtassZonalMPOBS_OTA", null, 1, '9126', null);    
    cargaDataAutoComp(listasMPOBS_OTA.listaTipoUnidadMedidaMetaFisica, "#txtIdUnidadMedidaMetaFisicaTMPOBS_OTA", "#txtDesUnidadMedidaMetaFisicaTMPOBS_OTA", "#txtTotalMetaFinancieraMPOBS_OTA", null, 1, '9127', null);    
    cargaDataAutoComp(listasMPOBS_OTA.listaProyectoOtassZonal, "#txtIdProyectoOtassZonalMPOBS_OTA", "#txtDesProyectoOtassZonalMPOBS_OTA", "#txtTotalMetaFisicaMPOBS_OTA");    

    saltoSiguiente("#txtIdBienServicioMPOBS_OTA", "#txtIdTipoBienServicioTMPOBS_OTA");
    saltoSiguiente("#txtIdTipoBienServicioTMPOBS_OTA", "#txtDescripcionMPOBS_OTA");
    saltoSiguiente("#txtDescripcionMPOBS_OTA", "#txtTotalMetaFisicaMPOBS_OTA");
    saltoSiguiente("#txtTotalMetaFisicaMPOBS_OTA", "#btnRegistrarMPOBS_OTA");
}
function crearTablaMPOBS_OTA(tabla, pie){
    var c = ['Id Bien Servicio','Id Bien Servicio','Tipo Bien Servcio T','Descripcion','Proyecto','Total Meta Fisica','Total Meta Financiera'];
    var cm = [
        {name:'idBienServicio',index:'idBienServicio',width:3,align:'center',hidden:true,key:true},
        {name:'idBienServicioAux',index:'idBienServicioAux',width:2,align:'center'},
        {name:'desTipoBienServicioT',index:'desTipoBienServicioT',width:2,align:'center'},
        {name:'descripcion',index:'descripcion',width:5,align:'center'},
        {name:'nombreProyectoOtass',index:'nombreProyectoOtass',width:5,align:'center'},
        {name:'totalMetaFisica',index:'totalMetaFisica',width:2,align:'center'},
        {name:'totalMetaFinanciera',index:'totalMetaFinanciera',width:2,align:'center'}
    ];
    tableToGrid(tabla, {
        colNames:c,
        colModel:cm,
        width:700,
        caption: 'BIENES SERVICIOS',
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
function nuevoMPOBS_OTA(){
    mostrarFormularioDetalleMPOBS_OTA(["btnRegistrarMPOBS_OTA","REGISTRAR"]);
}
function mostrarFormularioDetalleMPOBS_OTA(btn){
    $("#btnNuevoMPOBS_OTA").hide();
    bajarPantallaParaDetalle("#tbBienesServiciosMPOBS_OTA");
    $("#divMPOBSD_OTA").show();
    limpiarFormulatioConClase("clsTxtMPOBS_OTA", "txtIdTipoBienServicioTMPOBS_OTA", null, ["mensajeDetalleMPOBS_OTA", "INGRESE DATOS"], btn);
}
function verificarDatosMPOBS_OTA(){
    var campos = [];
    campos.push({ id:"#txtIdTipoBienServicioTMPOBS_OTA", descripcion:"ID_TIPO_BIEN_SERVCIO_T"});
    campos.push({ id:"#txtDescripcionMPOBS_OTA", descripcion:"DESCRIPCION"});
    campos.push({ id:"#txtIdProyectoOtassZonalMPOBS_OTA", descripcion:"PROYECTO_ZONAL"});
    campos.push({ id:"#txtTotalMetaFisicaMPOBS_OTA", descripcion:"TOTAL_META_FISICA"});
    campos.push({ id:"#txtIdUnidadMedidaMetaFisicaTMPOBS_OTA", descripcion:"ID_UNIDAD_MEDIDA"});
    campos.push({ id:"#txtTotalMetaFinancieraMPOBS_OTA", descripcion:"TOTAL_META_FINANCIERA"});

    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeDetalleMPOBS_OTA", "CAMPOS FALTANTES: "+salida, MSG.FRACASO);
        return;
    }
    setMensaje("#mensajeDetalleMPOBS_OTA", "", 1);
    $("#dialog-registrarMPOBS_OTA").dialog("open");
}
function registrarMPOBS_OTA(){
    var data = {
        registrarActualizar: ($("#btnRegistrarMPOBS_OTA").attr("value") == "REGISTRAR")? 1 : 2, //1: REGISTRAR : ACTUALIZAR
        idBienServicio: $("#txtIdBienServicioMPOBS_OTA").html(),
        idTipoBienServcioT: $("#txtIdTipoBienServicioTMPOBS_OTA").val().toUpperCase(),
        descripcion: $("#txtDescripcionMPOBS_OTA").val().toUpperCase(),
        idProyectoOtassZonal: $("#txtIdProyectoOtassZonalMPOBS_OTA").val(),
        totalMetaFisica: $("#txtTotalMetaFisicaMPOBS_OTA").val().toUpperCase(),
        idUnidadMedidaMetaFisicaT: $("#txtIdUnidadMedidaMetaFisicaTMPOBS_OTA").val(),
        totalMetaFinanciera: $("#txtTotalMetaFinancieraMPOBS_OTA").val().toUpperCase()
    };
    ajaxGeneralMejorado(["mensajeDetalleMPOBS_OTA", "REGISTRANDO..."], ".clsBtnMPOBS_OTA", ["tbBienesServiciosMPOBS_OTA", data.registrarActualizar, data.idBienServicio], "registrarActualizarBienesServicios.htm", data, function(){},
        function(datar, lblMje){
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ $("#txtIdBienServicioMPOBS_OTA").html(JSON.parse(data).idBienServicio); ponerTextBoton("btnRegistrarMPOBS_OTA", "ACTUALIZAR");
        });});
}
function cargaDetalleMPOBS_OTA(idBienServicio){
    ajaxGeneralMejorado(["mensajeDetalleMPOBS_OTA", "CONSULTANDO..."], ".clsBtnMPOBS_OTA", null, "buscarBienesServicios.htm", {idBienServicio:idBienServicio},
        function(){ mostrarFormularioDetalleMPOBS_OTA(["btnRegistrarMPOBS_OTA","ACTUALIZAR"]);},
        function(datar, lblMje){ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                dataJson = JSON.parse(data);
                $("#txtIdBienServicioMPOBS_OTA").html(dataJson.idBienServicio);
                $("#txtIdTipoBienServicioTMPOBS_OTA").val(dataJson.idTipoBienServcioT);
                $("#txtDescripcionMPOBS_OTA").val(dataJson.descripcion);
                $("#txtTotalMetaFisicaMPOBS_OTA").val(dataJson.totalMetaFisica);
                $("#txtTotalMetaFinancieraMPOBS_OTA").val(dataJson.totalMetaFinanciera);
                ponerTextBoton("btnRegistrarMPOBS_OTA", "ACTUALIZAR");
        });});
}
function confirmarEliminarMPOBS_OTA(){
    $("#dialog-eliminarMPOBS_OTA").dialog("open");
}
function eliminarMPOBS_OTA(){
    ajaxGeneralMejorado(["mensajeDetalleMPOBS_OTA", "ELIMINANDO..."], ".clsBtnMPOBS_OTA", ["tbBienesServiciosMPOBS_OTA", 3], "eliminarBienesServicios.htm",  {idBienServicio: $("#txtIdBienServicioMPOBS_OTA").html()}, function(){},
        function(datar, lblMje){
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ ponerTextBoton("btnRegistrarMPOBS_OTA", "REGISTRAR"); });});
}
function cerrarDetalleMPOBS_OTA(){
    $("#divMPOBSD_OTA").hide();
    $("#btnNuevoMPOBS_OTA").show();
}