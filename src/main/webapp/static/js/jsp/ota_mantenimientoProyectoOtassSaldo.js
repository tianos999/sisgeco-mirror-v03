function inicializar_ota_mantenimientoProyectoOtassSaldo(){
    crearComponentesMPOS_OTA();
    asignatEventosMPOS_OTA();    
}
function crearComponentesMPOS_OTA(){
    $("#btnNuevoMPOS_OTA").button();
    $("#btnRegistrarMPOS_OTA").button();
    $("#btnEliminarMPOS_OTA").button();
    $("#btnLimpiarMPOS_OTA").button();
    $("#btnCerrarMPOS_OTA").button();

    estilizaBoton("#btnNuevoMPOS_OTA", BTN.NUEVO);
    estilizaBoton("#btnRegistrarMPOS_OTA", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMPOS_OTA", BTN.ELIMINAR);
    estilizaBoton("#btnLimpiarMPOS_OTA", BTN.NUEVO);
    estilizaBoton("#btnCerrarMPOS_OTA", BTN.CANCELAR);

    crearTablaMPOS_OTA("#tbSaldoMPOS_OTA","#pTbSaldoMPOS_OTA");
}
function asignatEventosMPOS_OTA(){
    $("#btnNuevoMPOS_OTA").click(function(){ nuevoMPOS_OTA(); });
    $("#btnRegistrarMPOS_OTA").click(function (){ verificarDatosMPOS_OTA(); });
    $("#btnEliminarMPOS_OTA").click(function (){ confirmarEliminarMPOS_OTA(); });
    $("#btnLimpiarMPOS_OTA").click(function (){ nuevoMPOS_OTA(); });
    $("#btnCerrarMPOS_OTA").click(function (){ cerrarDetalleMPOS_OTA(); });

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listasMPOS_OTA.listaProvincias,
        usuarioProvincia: listasMPOS_OTA.usuarioProvincia,
        usuarioDistrito: listasMPOS_OTA.usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaMPOS_OTA",
        descCompProvincia: "#txtDescProvinciaMPOS_OTA",
        idCompDistrito: "#txtIdDistritoMPOS_OTA",
        descCompDistrito: "#txtDescDistritoMPOS_OTA",
        //idCompSiguiente: "#",
        booTodos: true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

    crearDialogMensajeConfirmacion("#dialog-registrarMPOS_OTA", null,function(){ registrarMPOS_OTA(); $("#dialog-registrarMPOS_OTA").dialog("close");},null, "&#191; SEGURO QUE DESEA GUARDAR?");
    crearDialogMensajeConfirmacion("#dialog-eliminarMPOS_OTA", null,function(){ eliminarMPOS_OTA(); $("#dialog-eliminarMPOS_OTA").dialog("close");},null, "&#191; SEGURO QUE DESEA ELIMINAR?");    
    cargaDataAutoComp(listasMPOS_OTA.listaTipoSaldo, "#txtIdTipoSaldoTMPOS_OTA", "#txtDesTipoSaldoTMPOS_OTA", "#txtIdTipoPersonalTMPOS_OTA", 
    function(id){
        mostrarOcultarCamposMPOS_OTA(id);
    }, 1, '9128', null);        
    cargaDataAutoComp(listasMPOS_OTA.listaTipoPersonal, "#txtIdTipoPersonalTMPOS_OTA", "#txtDesTipoPersonalTMPOS_OTA", "#txtIdTipoBienServicioTMPOS_OTA", null, 1, '9117', null);    
    cargaDataAutoComp(listasMPOS_OTA.listaTipoBienServicio, "#txtIdTipoBienServicioTMPOS_OTA", "#txtDesTipoBienServicioTMPOS_OTA", "#txtIdProyectoOtassZonalMPOS_OTA", null, 1, '9126', null);    
    cargaDataAutoComp(listasMPOS_OTA.listaProyectoOtassZonal, "#txtIdProyectoOtassZonalMPOS_OTA", "#txtDesProyectoOtassZonalMPOS_OTA", "#txtDescripcionMPOS_OTA");    
    cargaDataAutoComp(listasMPOS_OTA.listaTipoUnidadMedidaMetaFisica, "#txtIdUnidadMedidaMetaFisicaTMPOS_OTA", "#txtDesUnidadMedidaMetaFisicaTMPOS_OTA", "#txtTotalMetaFinancieraMPOBS_OTA", null, 1, '9127', null);

    saltoSiguiente("#txtIdSaldoMPOS_OTA", "#txtIdTipoSaldoTMPOS_OTA");
    saltoSiguiente("#txtIdTipoSaldoTMPOS_OTA", "#txtDescripcionMPOS_OTA");
    saltoSiguiente("#txtDescripcionMPOS_OTA", "#txtTotalMetaFisicaMPOS_OTA");
    saltoSiguiente("#txtTotalMetaFisicaMPOS_OTA", "#btnRegistrarMPOS_OTA");
}
function mostrarOcultarCamposMPOS_OTA(id){
        if(id=="1"){ // personal
            $("#tdTipoPersonal").show();
            $("#tdTipoBienServicio").hide();            
            asignarValorAC("#txtIdTipoBienServicioTMPOS_OTA", "#txtDesTipoBienServicioTMPOS_OTA", "");            
            $("#tdUnidadMedidaMetaFisica").hide();            
            asignarValorAC("#txtIdUnidadMedidaMetaFisicaTMPOS_OTA", "#txtDesUnidadMedidaMetaFisicaTMPOS_OTA", "");
        } else{
            if(id=="2"){ // bien / servicio
                $("#tdTipoPersonal").hide();
                asignarValorAC("#txtIdTipoPersonalTMPOS_OTA", "#txtDesTipoPersonalTMPOS_OTA", "");
                $("#tdTipoBienServicio").show();
                $("#tdUnidadMedidaMetaFisica").show();            
            } else{
                $("#tdTipoPersonal").hide();
                asignarValorAC("#txtIdTipoPersonalTMPOS_OTA", "#txtDesTipoPersonalTMPOS_OTA", "");
                $("#tdTipoBienServicio").hide();
                asignarValorAC("#txtIdTipoBienServicioTMPOS_OTA", "#txtDesTipoBienServicioTMPOS_OTA", "");            
                $("#tdUnidadMedidaMetaFisica").hide();
                asignarValorAC("#txtIdUnidadMedidaMetaFisicaTMPOS_OTA", "#txtDesUnidadMedidaMetaFisicaTMPOS_OTA", "");
            }
        } 
}
function crearTablaMPOS_OTA(tabla, pie){
    var c = ['Id Saldo','Id Saldo','Tipo Saldo','Tipo Personal','Tipo Bien/Servicio','Proyecto','Descripcion','Total Meta Fisica','Und. Medida','Total Meta Financiera'];
    var cm = [
        {name:'idSaldo',index:'idSaldo',width:3,align:'center',hidden:true,key:true},
        {name:'idSaldoAux',index:'idSaldoAux',width:1,align:'center'},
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
function nuevoMPOS_OTA(){
    mostrarFormularioDetalleMPOS_OTA(["btnRegistrarMPOS_OTA","REGISTRAR"]);
}
function mostrarFormularioDetalleMPOS_OTA(btn){
    $("#btnNuevoMPOS_OTA").hide();
    bajarPantallaParaDetalle("#tbSaldoMPOS_OTA");
    $("#divMPOSD_OTA").show();
    limpiarFormulatioConClase("clsTxtMPOS_OTA", "txtIdTipoSaldoTMPOS_OTA", null, ["mensajeDetalleMPOS_OTA", "INGRESE DATOS"], btn);
}
function verificarDatosMPOS_OTA(){
    var campos = [];
    if($("#txtIdTipoSaldoTMPOS_OTA").val() == 1){
        campos.push({ id:"#txtIdTipoPersonalTMPOS_OTA", descripcion:"TIPO_PERSONAL"});
    } else{
        if($("#txtIdTipoSaldoTMPOS_OTA").val() == 2){
            campos.push({ id:"#txtIdTipoBienServicioTMPOS_OTA", descripcion:"TIPO_BIEN_SERVCIO"});            
            campos.push({ id:"#txtIdUnidadMedidaMetaFisicaTMPOS_OTA", descripcion:"UNIDAD_MEDIDA_META_FISICA"});            
        }
    }
    campos.push({ id:"#txtIdTipoSaldoTMPOS_OTA", descripcion:"TIPO_SALDO"});
    campos.push({ id:"#txtIdProyectoOtassZonalMPOS_OTA", descripcion:"TIPO_PROYECTO_ZONAL"});
    campos.push({ id:"#txtDescripcionMPOS_OTA", descripcion:"DESCRIPCION"});
    campos.push({ id:"#txtTotalMetaFisicaMPOS_OTA", descripcion:"TOTAL_META_FISICA"});
    campos.push({ id:"#txtTotalMetaFinancieraMPOS_OTA", descripcion:"TOTAL_META_FINANCIERA"});    

    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeDetalleMPOS_OTA", "CAMPOS FALTANTES: "+salida, MSG.FRACASO);
        return;
    }
    setMensaje("#mensajeDetalleMPOS_OTA", "", 1);
    $("#dialog-registrarMPOS_OTA").dialog("open");
}
function registrarMPOS_OTA(){
    var data = {
        registrarActualizar: ($("#btnRegistrarMPOS_OTA").attr("value") == "REGISTRAR")? 1 : 2, //1: REGISTRAR : ACTUALIZAR
        idSaldo: $("#txtIdSaldoMPOS_OTA").html(),
        idTipoSaldoT: $("#txtIdTipoSaldoTMPOS_OTA").val(),
        idTipoPersonalT: $("#txtIdTipoPersonalTMPOS_OTA").val(),
        idTipoBienServicioT: $("#txtIdTipoBienServicioTMPOS_OTA").val(),
        idProyectoOtassZonal: $("#txtIdProyectoOtassZonalMPOS_OTA").val(),
        descripcion: $("#txtDescripcionMPOS_OTA").val().toUpperCase(),
        totalMetaFisica: $("#txtTotalMetaFisicaMPOS_OTA").val(),
        idUnidadMedidaMetaFisicaT: $("#txtIdUnidadMedidaMetaFisicaTMPOS_OTA").val(),
        totalMetaFinanciera: $("#txtTotalMetaFinancieraMPOS_OTA").val()
    };
    ajaxGeneralMejorado(["mensajeDetalleMPOS_OTA", "REGISTRANDO..."], ".clsBtnMPOS_OTA", ["tbSaldoMPOS_OTA", data.registrarActualizar, data.idSaldo], "registrarActualizarSaldo.htm", data, function(){},
        function(datar, lblMje){
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ $("#txtIdSaldoMPOS_OTA").html(JSON.parse(data).idSaldo); ponerTextBoton("btnRegistrarMPOS_OTA", "ACTUALIZAR");
        });});
}
function cargaDetalleMPOS_OTA(idSaldo){
    ajaxGeneralMejorado(["mensajeDetalleMPOS_OTA", "CONSULTANDO..."], ".clsBtnMPOS_OTA", null, "buscarSaldo.htm", {idSaldo:idSaldo},
        function(){ mostrarFormularioDetalleMPOS_OTA(["btnRegistrarMPOS_OTA","ACTUALIZAR"]);},
        function(datar, lblMje){ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                dataJson = JSON.parse(data);
                $("#txtIdSaldoMPOS_OTA").html(dataJson.idSaldo);
                asignarValorAC("#txtIdTipoSaldoTMPOS_OTA", "#txtDesTipoSaldoTMPOS_OTA", dataJson.idTipoSaldoT);
                asignarValorAC("#txtIdTipoPersonalTMPOS_OTA", "#txtDesTipoPersonalTMPOS_OTA", dataJson.idTipoPersonalT);
                asignarValorAC("#txtIdTipoBienServicioTMPOS_OTA", "#txtDesTipoBienServicioTMPOS_OTA", dataJson.idTipoBienServicioT);                                
                asignarValorAC("#txtIdProyectoOtassZonalMPOS_OTA", "#txtDesProyectoOtassZonalMPOS_OTA", dataJson.idProyectoOtassZonal);
                $("#txtDescripcionMPOS_OTA").val(dataJson.descripcion);
                $("#txtTotalMetaFisicaMPOS_OTA").val(dataJson.totalMetaFisica);
                asignarValorAC("#txtIdUnidadMedidaMetaFisicaTMPOS_OTA", "#txtDesUnidadMedidaMetaFisicaTMPOS_OTA", dataJson.idUnidadMedidaMetaFisicaT);
                $("#txtTotalMetaFinancieraMPOS_OTA").val(dataJson.totalMetaFinanciera);
                mostrarOcultarCamposMPOS_OTA(dataJson.idTipoSaldoT)
                ponerTextBoton("btnRegistrarMPOS_OTA", "ACTUALIZAR");                
        });});
}
function confirmarEliminarMPOS_OTA(){
    $("#dialog-eliminarMPOS_OTA").dialog("open");
}
function eliminarMPOS_OTA(){
    ajaxGeneralMejorado(["mensajeDetalleMPOS_OTA", "ELIMINANDO..."], ".clsBtnMPOS_OTA", ["tbSaldoMPOS_OTA", 3], "eliminarSaldo.htm",  {idSaldo: $("#txtIdSaldoMPOS_OTA").html()}, function(){},
        function(datar, lblMje){
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ ponerTextBoton("btnRegistrarMPOS_OTA", "REGISTRAR"); });});
}
function cerrarDetalleMPOS_OTA(){
    $("#divMPOSD_OTA").hide();
    $("#btnNuevoMPOS_OTA").show();
}