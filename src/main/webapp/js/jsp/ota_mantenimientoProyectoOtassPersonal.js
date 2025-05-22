
function inicializar_ota_mantenimientoProyectoOtassPersonal(listaProyectoOtassZonal, listaTipoPersonalOtass, fechaActual){
    crearComponentesMPOP_OTA(fechaActual);
    asignatEventosMPOP_OTA();
}
function crearComponentesMPOP_OTA(){
    $("#btnNuevoMPOP_OTA").button();
    $("#btnBuscarMPOP_OTA").button(); 
    $("#btnRegistrarMPOP_OTA").button();
    $("#btnEliminarMPOP_OTA").button();
    $("#btnLimpiarMPOP_OTA").button();
    $("#btnCerrarMPOP_OTA").button();  
    
    estilizaBoton("#btnNuevoMPOP_OTA", BTN.NUEVO);    
    estilizaBoton("#btnBuscarMPOP_OTA", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarMPOP_OTA", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMPOP_OTA", BTN.ELIMINAR);
    estilizaBoton("#btnLimpiarMPOP_OTA", BTN.NUEVO);
    estilizaBoton("#btnCerrarMPOP_OTA", BTN.CANCELAR);    
    
    crearTablaMPOP_OTA("#tbProyectoOtassPersonalMPOP_OTA","#pTbProyectoOtassPersonalMPOP_OTA");

    $("#txtFechaInicioTrabajoMPOP_OTA").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: listasMPOP_OTA.fechaActual,
        onSelect: function () {
            $("#txtFechaFinTrabajoMPOP_OTA").datepicker("option", "minDate", $("#txtFechaInicioTrabajoMPOP_OTA").val());
        }
    });
    $("#txtFechaInicioTrabajoMPOP_OTA").mask("99/99/9999");
    
    $("#txtFechaFinTrabajoMPOP_OTA").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy'
    });
    $("#txtFechaFinTrabajoMPOP_OTA").mask("99/99/9999");
}
function asignatEventosMPOP_OTA(){    
    $("#btnNuevoMPOP_OTA").click(function(){ nuevoMPOP_OTA(); });    
    $("#btnRegistrarMPOP_OTA").click(function (){ verificarDatosMPOP_OTA(); });
    $("#btnEliminarMPOP_OTA").click(function (){ confirmarEliminarMPOP_OTA(); });
    $("#btnLimpiarMPOP_OTA").click(function (){ nuevoMPOP_OTA(); });
    $("#btnCerrarMPOP_OTA").click(function (){ cerrarDetalleMPOP_OTA(); });    
    $("#btnBuscarMPOP_OTA").click(function (){ buscarMPOP_OTA(); });
        
    crearDialogMensajeConfirmacion("#dialog-registrarMPOP_OTA", null,function(){ registrarMPOP_OTA(); $("#dialog-registrarMPOP_OTA").dialog("close"); },null, "&#191; SEGURO QUE DESEA GUARDAR?");
    crearDialogMensajeConfirmacion("#dialog-eliminarMPOP_OTA", null,function(){ eliminarMPOP_OTA(); $("#dialog-eliminarMPOP_OTA").dialog("close"); },null, "&#191; SEGURO QUE DESEA ELIMINAR?");
    
    cargaDataAutoComp(listasMPOP_OTA.listaProyectoOtassZonal, "#txtIdProyectoOtassZonalMPOP_OTA", "#txtDesProyectoOtassZonalMPOP_OTA", "#txtIdTipoPersonalTMPOP_OTA");
    cargaDataAutoComp(listasMPOP_OTA.listaTipoPersonal, "#txtIdTipoPersonalTMPOP_OTA", "#txtDesTipoPersonalTMPOP_OTA", "#txtIdSuperiorOtassMPOP_OTA", null, 1, '9117', null);    
    cargaDataAutoComp(listasMPOP_OTA.listaProyectoOtassPersonal, "#txtIdSuperiorOtassMPOP_OTA", "#txtNombreSuperiorOtassMPOP_OTA", "#txtFechaInicioTrabajoMPOP_OTA");

    saltoSiguiente("#txtDniMPOP_OTA", "#btnBuscarMPOP_OTA");        
    saltoSiguiente("#txtFechaInicioTrabajoMPOP_OTA", "#txtFechaFinTrabajoMPOP_OTA");            
    saltoSiguiente("#txtFechaFinTrabajoMPOP_OTA", "#txtFechaFinTrabajoMPOP_OTA");            
    saltoSiguiente("#txtFechaFinTrabajoMPOP_OTA", "#btnRegistrarMPOP_OTA");            
}
function crearTablaMPOP_OTA(tabla, pie){    
    var c = ['ID', 'ID PERSONA', 'NOMBRE', 'TIPO', 'PROYECTO', 'PROVINCIA', 'DISTRITO', 'ID SUPERIOR', 'HABILITADO'];
    var cm = [        
        {name:'id',index:'id',width:1,align:'center',key:true,hidden:true},
        {name:'idPersona',index:'idPersona',width:1,align:'center'},
        {name:'nombreCompleto',index:'nombreCompleto',width:2,align:'center'},
        {name:'desTipoPersonalT',index:'desTipoPersonalT',width:1,align:'center'},
        {name:'nombreProyectoOtass',index:'nombreProyectoOtass',width:1,align:'center'},
        {name:'desProvincia',index:'desProvincia',width:1,align:'center'},
        {name:'desDistrito',index:'desDistrito',width:1,align:'center'},
        {name:'idSuperior',index:'idSuperior',width:1,align:'center'},
        {name:'flagHabilitado',index:'flagHabilitado',width:1,align:'center',formatter: function(cellvalue) {return cellvalue=="false" ? "NO" : "SI";}, stype: 'select',searchoptions: { value: ":TODOS;true:SI;false:NO" }}
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:700,
        caption: 'Personal Otass',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 30, 
        rowList: [30,50,100], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');        
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}
function nuevoMPOP_OTA(){
    mostrarFormularioDetalleMPOP_OTA(["btnRegistrarMPOP_OTA","REGISTRAR"]);
}
function mostrarFormularioDetalleMPOP_OTA(btn){
    $("#btnNuevoMPOP_OTA").hide();
    bajarPantallaParaDetalle("#tbProyectoOtassPersonalMPOP_OTA"); 
    $("#divMPOPD_OTA").show();    
    limpiarFormulatioConClase("clsTxtMPOP_OTA", "txtDniMPOP_OTA", ["txtDniMPOP_OTA"], ["mensajeDetalleMPOP_OTA", "INGRESE DATOS"], btn);
    if(btn[1] == "ACTUALIZAR") $("#txtDniMPOP_OTA").attr('readonly', true);
}
function buscarMPOP_OTA(){    
    if($("#btnBuscarMPOP_OTA").attr("value") == "NUEVO"){
        limpiarFormulatioConClase("clsTxtMPOP_OTA", "txtDniMPOP_OTA", ["txtDniMPOP_OTA"], ["mensajeDetalleMPOP_OTA", "INGRESE DATOS"], ["btnBuscarMPOP_OTA", "BUSCAR"]);;
    }else{
        var dni = $("#txtDniMPOP_OTA").val();
        if(dni.length !=8){
            setMensaje("#mensajeDetalleMPOP_OTA", "EL ID PERSONA DEBE TENER 8 DIGITOS", MSG.FRACASOS, true);
            $("#txtDniMPOP_OTA").focus();
            return;
        }           
        ajaxGeneralMejorado(["mensajeDetalleMPOP_OTA", "BUSCANDO..."], ".clsBtnMPOP_OTA", null, "buscarUsuarioSisgeco.htm", {dni:dni}, function(){
        },  function(datar, lblMje){
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){                
                dataUsuario = JSON.parse(data);
                $("#txtNombresMPOP_OTA").html(dataUsuario.nombreCompletoUsuario);
                $("#txtDniMPOP_OTA").val(dataUsuario.idUsuario);
                $("#txtDniMPOP_OTA").attr('readonly', true);
                $("#txtIdProyectoOtassZonalMPOP_OTA").focus();
                ponerTextBoton("btnBuscarMPOP_OTA", "NUEVO");
            });
        });       
    }
}
function verificarDatosMPOP_OTA(){
    var campos = [];        
    campos.push({ id:"#txtDniMPOP_OTA", descripcion:"DNI"});    
    campos.push({ id:"#txtIdProyectoOtassZonalMPOP_OTA", descripcion:"PROYECTO"});
    campos.push({ id:"#txtIdTipoPersonalTMPOP_OTA", descripcion:"TIPO_PERSONAL"});
    campos.push({ id:"#txtFechaInicioTrabajoMPOP_OTA", descripcion:"FECHA_INICIO_TRABAJO"});
    campos.push({ id:"#txtFechaFinTrabajoMPOP_OTA", descripcion:"FECHA_FIN_TRABAJO"});
    
    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeDetalleMPOP_OTA", "CAMPOS FALTANTES: "+salida, MSG.FRACASO);
        return;
    }
    if($("#txtDniMPOP_OTA").val().length!= 8){
        setMensaje("#mensajeDetalleMPOP_OTA", "EL CAMPO DNI DENE CONTENER 8 DIGITOS", MSG.FRACASO);
        $("#txtDniMPOP_OTA").focus();
        return;
    }   
    if($("#txtNombresMPOP_OTA").html().length==0){
        setMensaje("#mensajeDetalleMPOP_OTA", "PRIMERO DEBE BUSCAR UN USUARIO VÁLIDO", MSG.FRACASO);
        $("#txtDniMPOP_OTA").focus();
        return;
    }  
    setMensaje("#mensajeDetalleMPOP_OTA", "", 1);
    $("#dialog-registrarMPOP_OTA").dialog("open");
}
function registrarMPOP_OTA(){
    var data = {        
        registrarActualizar: ($("#btnRegistrarMPOP_OTA").attr("value") == "REGISTRAR")? 1 : 2, //1: REGISTRAR : ACTUALIZAR        
        idPersona: $("#txtDniMPOP_OTA").val(),
        idProyectoOtassZonal: $("#txtIdProyectoOtassZonalMPOP_OTA").val(),        
        idTipoPersonalT: $("#txtIdTipoPersonalTMPOP_OTA").val(),
        idSuperior: $("#txtIdSuperiorOtassMPOP_OTA").val(),
        fechaInicioTrabajo: $("#txtFechaInicioTrabajoMPOP_OTA").val(),       
        fechaFinTrabajo: $("#txtFechaFinTrabajoMPOP_OTA").val(),
        flagHabilitado: $("#chbFlagHabilitadoMPOP_OTA").is(":checked")
    };    
    ajaxGeneralMejorado(["mensajeDetalleMPOP_OTA", "REGISTRANDO..."], ".clsBtnMPOP_OTA", ["tbProyectoOtassPersonalMPOP_OTA", data.registrarActualizar, data.idPersona], "registrarActualizarPersonaOtass.htm", data, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ ponerTextBoton("btnRegistrarMPOP_OTA", "ACTUALIZAR");
                //consultarPersonalOtassMPOP_OTA(); // CARGAMOS TODOS LOS DATOS A LA TABLA
                //consultarPersonaOtassMPOP_OTA($("#txtDniMPOP_OTA").val()); // CARGAMOS SOLO LA FILA INSERTADA
        });});       
}
function cargaDetalleMPOP_OTA(idPersona){
    console.log(idPersona);
    ajaxGeneralMejorado(["mensajeDetalleMPOP_OTA", "CONSULTANDO..."], ".clsBtnMPOP_OTA", null, "buscarPersonaOtass.htm", {dni:idPersona}, 
        function(){ mostrarFormularioDetalleMPOP_OTA(["btnRegistrarMPOP_OTA","ACTUALIZAR"]);}, 
        function(datar, lblMje){ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                dataUsuario = JSON.parse(data);
                $("#txtDniMPOP_OTA").val(dataUsuario.idUsuario);
//                $("#txtDniMPOP_OTA").attr('readonly', true);
                $("#txtNombresMPOP_OTA").html(dataUsuario.nombreCompletoUsuario);                
                asignarValorAC("#txtIdProyectoOtassZonalMPOP_OTA", "#txtDesProyectoOtassZonalMPOP_OTA", dataUsuario.idProyectoOtassZonal);
                asignarValorAC("#txtIdTipoPersonalTMPOP_OTA", "#txtDesTipoPersonalTMPOP_OTA", dataUsuario.idTipoPersonalT);
                asignarValorAC("#txtIdSuperiorOtassMPOP_OTA", "#txtNombreSuperiorOtassMPOP_OTA", dataUsuario.idSuperior);
                $("#txtFechaInicioTrabajoMPOP_OTA").val(dataUsuario.fechaInicioTrabajo);
                $("#txtFechaFinTrabajoMPOP_OTA").val(dataUsuario.fechaFinTrabajo);
                $("#txtFechaFinTrabajoMPOP_OTA").val(dataUsuario.fechaFinTrabajo);
                console.log("dataUsuario.flagHabilitado: " + dataUsuario.flagHabilitado);
                $("#chbFlagHabilitadoMPOP_OTA").attr("checked", dataUsuario.flagHabilitado);
                $("#divBtnEliminarPersonaMPOP_OTA").show();
                ponerTextBoton("btnRegistrarMPOP_OTA", "ACTUALIZAR");
        });});
}
function confirmarEliminarMPOP_OTA(){
    $("#dialog-eliminarMPOP_OTA").dialog("open");
}
function eliminarMPOP_OTA(){             
    ajaxGeneralMejorado(["mensajeDetalleMPOP_OTA", "ELIMINANDO..."], ".clsBtnMPOP_OTA", ["tbProyectoOtassPersonalMPOP_OTA", 3], "eliminarPersonaOtass.htm",  {idPersona: $("#txtDniMPOP_OTA").val()}, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ ponerTextBoton("btnRegistrarMPOP_OTA", "REGISTRAR"); });});      
}
function consultarPersonalOtassMPOP_OTA(){
    ajaxGeneralMejorado(["mensajeMPOP_OTA", "CONSULTANDO..."], null, ["tbProyectoOtassPersonalMPOP_OTA", 0], "consultarPersonalOtass.htm", null, function(){}, 
        function(datar, lblMje){ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});
}
function consultarPersonaOtassMPOP_OTA(idPersona){
    ajaxGeneralMejorado(["mensajeMPOP_OTA", "CONSULTANDO..."], null, ["tbProyectoOtassPersonalMPOP_OTA", 1], "consultarPersonaOtass.htm", {idPersona: idPersona}, function(){}, 
        function(datar, lblMje){ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});
}
function cerrarDetalleMPOP_OTA(){
    $("#divMPOPD_OTA").hide();
    $("#btnNuevoMPOP_OTA").show();
}

