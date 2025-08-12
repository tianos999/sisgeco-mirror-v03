function inicializar_ota_mantenimientoProyectoOtassDocumentoSustento(){
    crearComponentesMPODS_OTA();
    asignatEventosMPODS_OTA();
}
function crearComponentesMPODS_OTA(){
    $("#btnNuevoMPODS_OTA").button();
    $("#btnRegistrarMPODS_OTA").button();
    $("#btnEliminarMPODS_OTA").button();
    $("#btnLimpiarMPODS_OTA").button();
    $("#btnCerrarMPODS_OTA").button();

    estilizaBoton("#btnNuevoMPODS_OTA", BTN.NUEVO);
    estilizaBoton("#btnRegistrarMPODS_OTA", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMPODS_OTA", BTN.ELIMINAR);
    estilizaBoton("#btnLimpiarMPODS_OTA", BTN.NUEVO);
    estilizaBoton("#btnCerrarMPODS_OTA", BTN.CANCELAR);
    estilizaFileInput($("#archivoMPODS_OTA"));
    
    crearTablaMPODS_OTA("#tbDocumentoSustentoMPODS_OTA","#pTbDocumentoSustentoMPODS_OTA");
    
    $("#txtFechaDocumentoSustentoMPODS_OTA").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: listasMPODS_OTA.fechaActual        
    });
    $("#txtFechaDocumentoSustentoMPODS_OTA").mask("99/99/9999");
    
    $("#txtFechaDocumentoOrigenMPODS_OTA").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: listasMPODS_OTA.fechaActual        
    });
    $("#txtFechaDocumentoSustentoMPODS_OTA").mask("99/99/9999");
    
}
function asignatEventosMPODS_OTA(){
    $("#btnNuevoMPODS_OTA").click(function(){ nuevoMPODS_OTA(); });
    $("#btnRegistrarMPODS_OTA").click(function (){ verificarDatosMPODS_OTA(); });
    $("#btnEliminarMPODS_OTA").click(function (){ confirmarEliminarMPODS_OTA(); });
    $("#btnLimpiarMPODS_OTA").click(function (){ nuevoMPODS_OTA(); });
    $("#btnCerrarMPODS_OTA").click(function (){ cerrarDetalleMPODS_OTA(); });

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listasMPODS_OTA.listaProvincias,
        usuarioProvincia: listasMPODS_OTA.usuarioProvincia,
        usuarioDistrito: listasMPODS_OTA.usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaMPODS_OTA",
        descCompProvincia: "#txtDescProvinciaMPODS_OTA",
        idCompDistrito: "#txtIdDistritoMPODS_OTA",
        descCompDistrito: "#txtDescDistritoMPODS_OTA",
        //idCompSiguiente: "#",
        booTodos: true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

    crearDialogMensajeConfirmacion("#dialog-registrarMPODS_OTA", null,function(){ registrarMPODS_OTA(); $("#dialog-registrarMPODS_OTA").dialog("close");},null, "&#191; SEGURO QUE DESEA GUARDAR?");
    crearDialogMensajeConfirmacion("#dialog-eliminarMPODS_OTA", null,function(){ eliminarMPODS_OTA(); $("#dialog-eliminarMPODS_OTA").dialog("close");},null, "&#191; SEGURO QUE DESEA ELIMINAR?");
    
    cargaDataAutoComp(listasMPODS_OTA.listaTipoDocumentoSustento, "#txtIdTipoDocumentoSustentoTMPODS_OTA", "#txtDesTipoDocumentoSustentoTMPODS_OTA", "#txtCodigoDocumentoSustentoMPODS_OTA", null, 1, '9124', null);    
    cargaDataAutoComp(listasMPODS_OTA.listaTipoDocumentoOrigen, "#txtIdTipoDocumentoOrigenTMPODS_OTA", "#txtDesTipoDocumentoOrigenTMPODS_OTA", "#txtCodigoDocumentoOrigenMPODS_OTA", null, 1, '9125', null);    
    
    saltoSiguiente("#txtMontoMPODS_OTA", "#txtDescripcionMPODS_OTA");
    saltoSiguiente("#txtDescripcionMPODS_OTA", "#txtUrlMPODS_OTA");
    saltoSiguiente("#txtUrlMPODS_OTA", "#btnRegistrarMPODS_OTA");
    
    $("#txtCodigoDocumentoSustentoMPODS_OTA").change(
	function(){
            console.log("pk");
        }
    );
}
function crearTablaMPODS_OTA(tabla, pie){
    var c = ['Id Doc.Sustento','Id Doc. Sustento','Tip. Doc. Sustento','Num. Doc. Sustento','Tip. Doc. Origen','Num. Doc. Origen','Num. Doc. Identidad', 'Nombres o Raz&oacute;n Social','Tipo Personal','Proyecto','Monto','Descripcion','Url','Fecha Registro','Id Meta Detalle'];
    var cm = [
        {name:'idDocumentoSustento',index:'idDocumentoSustento',width:1,align:'center',hidden:true,key:true},
        {name:'idDocumentoSustentoAux',index:'idDocumentoSustentoAux',width:30,align:'center'},
        {name:'desTipoDocumentoSustentoT',index:'desTipoDocumentoSustentoT',width:80,align:'center'},
        {name:'codigoDocumentoSustento',index:'codigoDocumentoSustento',width:80,align:'center'},
        {name:'desTipoDocumentoOrigenT',index:'desTipoDocumentoOrigenT',width:80,align:'center'},
        {name:'codigoDocumentoOrigen',index:'codigoDocumentoOrigen',width:80,align:'center'},
        {name:'numDocumentoIdentidad',index:'numDocumentoIdentidad',width:50,align:'center'},
        {name:'nombreRazonSocial',index:'nombreRazonSocial',width:100,align:'center'},
        {name:'desTipoPersonalT',index:'desTipoPersonalT',width:80,align:'center'},
        {name:'nombreProyectoOtass',index:'nombreProyectoOtass',width:50,align:'center'},
        {name:'monto',index:'monto',width:50,align:'center'},
        {name:'descripcion',index:'descripcion',width:170,align:'center'},        
        {name:'url',index:'url',width:30,align:'center'},
        {name:'fechaRegistro',index:'fechaRegistro',width:70,align:'center'},
        {name:'idMetaDetalle',index:'idMetaDetalle',width:50,align:'center',hidden:true}
    ];
    tableToGrid(tabla, {
        colNames:c,
        colModel:cm,
        width:700,
        caption: 'DOCUMENTO SUSTENTO',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit:'clientArray',
        rowNum: 10,
        rowList: [10,20,50,100],
        viewrecords: true,
        viewGrid:true,
        hidegrid: false,
        shrinkToFit: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla, 'pdf');    
    $.addBtnExportarExcelBasico(tabla, pie, 'XLS', 'Documentos sustento');
    $.addFuncBuscar(tabla);
}
function nuevoMPODS_OTA(){
    mostrarFormularioDetalleMPODS_OTA(["btnRegistrarMPODS_OTA","REGISTRAR"]);
}
function mostrarFormularioDetalleMPODS_OTA(btn){
    $("#btnNuevoMPODS_OTA").hide();
    bajarPantallaParaDetalle("#tbDocumentoSustentoMPODS_OTA");
    $("#divMPODSD_OTA").show();
    limpiarFormulatioConClase("clsTxtMPODS_OTA", "txtIdTipoDocumentoSustentoTMPODS_OTA", null, ["mensajeDetalleMPODS_OTA", "INGRESE DATOS"], btn);
}
function verificarDatosMPODS_OTA(){
    var campos = [];
    campos.push({ id:"#txtIdTipoDocumentoSustentoTMPODS_OTA", descripcion:"TIPO_DOCUMENTO_SUSTENTO" });
    campos.push({ id:"#txtCodigoDocumentoSustentoMPODS_OTA", descripcion:"CODIGO_DOCUMENTO_SUSTENTO" });
    campos.push({ id:"#txtIdTipoDocumentoOrigenTMPODS_OTA", descripcion:"TIPO_DOCUMENTO_ORIGEN" });
    campos.push({ id:"#txtCodigoDocumentoOrigenMPODS_OTA", descripcion:"CODIGO_DOCUMENTO_ORIGEN" });
    campos.push({ id:"#txtMontoMPODS_OTA", descripcion:"MONTO"} );
    campos.push({ id:"#txtDescripcionMPODS_OTA", descripcion:"DESCRIPCION"} );
//    campos.push({ id:"#txtIdMetaDetalleMPODS_OTA", descripcion:"ID_META_DETALLE"} );

    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeDetalleMPODS_OTA", "CAMPOS FALTANTES: "+salida, MSG.FRACASO);
        return;
    }
    setMensaje("#mensajeDetalleMPODS_OTA", "", 1);
    $("#dialog-registrarMPODS_OTA").dialog("open");
}

//PARA PODER ENVIAR EL BASE64 DE UN ARCHIVO EN UN METODO DE ENVIO  DE DATOS USANDO AJAX, DENTRO DE LA FUNCION ONLOAD SE DEBE LLAMA A LA FUNCION AJAX DONDE SE ENCIARAN LOS DATOS Y DONDE SE PODRA RECIBIR EL ARCHIVOBASE64, 
//SI SE QUIERE CARGAR EL ARCHIVO Y LUEGO LLAMAR AL AJAX EL VALOR DE archivoBase64 SERA NULO.

/*var archivoBase64;
function registrarMPODS_OTA_0(){    
    var archivos = document.getElementById('archivoMPODS_OTA').files;
    if (!archivos.length) { alert('Seleccione Archivo!'); return; }
    var archivo = archivos[0];
    var reader = new FileReader();
    reader.onload = function(event){
        archivoBase64 = event.target.result;
        console.log("archivoBase64_1: " + archivoBase64);        
        registrarMPODS_OTA();
    };
    console.log("archivoBase64_2: " + archivoBase64);   
    reader.readAsDataURL(archivo);
    console.log("archivoBase64_3: " + archivoBase64);
}*/
function registrarMPODS_OTA(){    
    var data = {
        registrarActualizar: ($("#btnRegistrarMPODS_OTA").attr("value") == "REGISTRAR")? 1 : 2, //1: REGISTRAR : ACTUALIZAR
        idDocumentoSustento: $("#txtIdDocumentoSustentoMPODS_OTA").html(),        
        idTipoDocumentoSustentoT: $("#txtIdTipoDocumentoSustentoTMPODS_OTA").val(),
        codigoDocumentoSustento: $("#txtCodigoDocumentoSustentoMPODS_OTA").val().toUpperCase(),
        fechaDocumentoSustento: $("#txtFechaDocumentoSustentoMPODS_OTA").val(),        
        idTipoDocumentoOrigenT: $("#txtIdTipoDocumentoOrigenTMPODS_OTA").val(),
        codigoDocumentoOrigen: $("#txtCodigoDocumentoOrigenMPODS_OTA").val().toUpperCase(),        
        fechaDocumentoOrigen: $("#txtFechaDocumentoOrigenMPODS_OTA").val(),        
        descripcion: $("#txtDescripcionMPODS_OTA").val().toUpperCase(),
        monto: $("#txtMontoMPODS_OTA").val(),
        idMetaDetalle: $("#txtIdMetaDetalleMPODS_OTA").val(),
        idBienServicioDetalle: $("#txtIdBienServicioDetalleMPODS_OTA").val()
//        ,archivo: archivoBase64 // SI QUEREMOS MANDAR EL ARCHIVO BASE 64 POR JSON USANDO EL ONLOAD DEL ARCHIVO
    };
    
    var formData = new FormData();
    formData.append('registrarActualizar', ($("#btnRegistrarMPODS_OTA").attr("value") == "REGISTRAR")? 1 : 2);
    formData.append('idDocumentoSustento', $("#txtIdDocumentoSustentoMPODS_OTA").html());
    formData.append('idTipoDocumentoSustentoT', $("#txtIdTipoDocumentoSustentoTMPODS_OTA").val());
    formData.append('codigoDocumentoSustento', $("#txtCodigoDocumentoSustentoMPODS_OTA").val().toUpperCase());
    formData.append('fechaDocumentoSustento', $("#txtFechaDocumentoSustentoMPODS_OTA").val());
    formData.append('idTipoDocumentoOrigenT', $("#txtIdTipoDocumentoOrigenTMPODS_OTA").val());
    formData.append('codigoDocumentoOrigen', $("#txtCodigoDocumentoOrigenMPODS_OTA").val().toUpperCase());
    formData.append('fechaDocumentoOrigen', $("#txtFechaDocumentoOrigenMPODS_OTA").val());
    formData.append('monto', $("#txtMontoMPODS_OTA").val().toUpperCase());
    formData.append('descripcion', $("#txtDescripcionMPODS_OTA").val().toUpperCase());
    formData.append('idMetaDetalle', $("#txtIdMetaDetalleMPODS_OTA").val());
    formData.append('idBienServicioDetalle', $("#txtIdBienServicioDetalleMPODS_OTA").val());
    
    var arcvhivos = document.getElementById("archivoMPODS_OTA").files;
    if (!arcvhivos.length) { setMensaje('#'+"mensajeDetalleMPODS_OTA", 'SUBA ARCHIVO...', MSG.FRACASO); return; }
    var arcvhivo = arcvhivos[0];
    formData.append('archivo', arcvhivo);
    
    ajaxGeneralMejorado(["mensajeDetalleMPODS_OTA", "REGISTRANDO..."], ".clsBtnMPODS_OTA", ["tbDocumentoSustentoMPODS_OTA", data.registrarActualizar, data.idDocumentoSustento], "registrarActualizarDocumentoSustento.htm", formData, function(){},
        function(datar, lblMje){
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ $("#txtIdDocumentoSustentoMPODS_OTA").html(JSON.parse(data).idDocumentoSustento); ponerTextBoton("btnRegistrarMPODS_OTA", "ACTUALIZAR");
        });});
}
function cargaDetalleMPODS_OTA(idDocumentoSustento){
    ajaxGeneralMejorado(["mensajeDetalleMPODS_OTA", "CONSULTANDO..."], ".clsBtnMPODS_OTA", null, "buscarDocumentoSustento.htm", {idDocumentoSustento:idDocumentoSustento},
        function(){ mostrarFormularioDetalleMPODS_OTA(["btnRegistrarMPODS_OTA","ACTUALIZAR"]);},
        function(datar, lblMje){ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                dataJson = JSON.parse(data);
                $("#txtIdDocumentoSustentoMPODS_OTA").html(dataJson.idDocumentoSustento);
                asignarValorAC("#txtIdTipoDocumentoSustentoTMPODS_OTA", "#txtDesTipoDocumentoSustentoTMPODS_OTA", dataJson.idTipoDocumentoSustentoT);
                $("#txtCodigoDocumentoSustentoMPODS_OTA").val(dataJson.codigoDocumentoSustento);                
                $("#txtFechaDocumentoSustentoMPODS_OTA").val(dataJson.fechaDocumentoSustento);                
                asignarValorAC("#txtIdTipoDocumentoOrigenTMPODS_OTA", "#txtDesTipoDocumentoOrigenTMPODS_OTA", dataJson.idTipoDocumentoOrigenT);
                $("#txtCodigoDocumentoOrigenMPODS_OTA").val(dataJson.codigoDocumentoOrigen);
                $("#txtFechaDocumentoOrigenMPODS_OTA").val(dataJson.fechaDocumentoOrigen);
                $("#txtMontoMPODS_OTA").val(dataJson.monto);
                $("#txtDescripcionMPODS_OTA").val(dataJson.descripcion);
                $("#txtIdMetaDetalleMPODS_OTA").val(dataJson.idMetaDetalle);
                $("#txtIdBienServicioDetalleMPODS_OTA").val(dataJson.idBienServicioDetalle);
                ponerTextBoton("btnRegistrarMPODS_OTA", "ACTUALIZAR");
        });});
}
function confirmarEliminarMPODS_OTA(){
    $("#dialog-eliminarMPODS_OTA").dialog("open");
}
function eliminarMPODS_OTA(){
    ajaxGeneralMejorado(["mensajeDetalleMPODS_OTA", "ELIMINANDO..."], ".clsBtnMPODS_OTA", ["tbDocumentoSustentoMPODS_OTA", 3], "eliminarDocumentoSustento.htm",  {idDocumentoSustento: $("#txtIdDocumentoSustentoMPODS_OTA").html()}, function(){},
        function(datar, lblMje){
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ ponerTextBoton("btnRegistrarMPODS_OTA", "REGISTRAR"); });});
}
function cerrarDetalleMPODS_OTA(){
    $("#divMPODSD_OTA").hide();
    $("#btnNuevoMPODS_OTA").show();
}
function cargarUltimoDocumentoSustentoMPODS_OTA(idMetaDetalle, idBienServicioDetalle){
    
    ajaxGeneralMejorado(["mensajeDetalleMPODS_OTA", "CONSULTANDO..."], ".clsBtnMPODS_OTA", null, "buscarUltimoDocumentoSustento.htm", {idMetaDetalle:idMetaDetalle, idBienServicioDetalle:idBienServicioDetalle},
        function(){ $("#txtIdMetaDetalleMPODS_OTA").val(idMetaDetalle); $("#txtIdBienServicioDetalleMPODS_OTA").val(idBienServicioDetalle); },
        function(datar, lblMje){ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                console.log("======= buscarUltimoDocumentoSustento");
                dataJson = JSON.parse(data);                 
                asignarValorAC("#txtIdTipoDocumentoOrigenTMPODS_OTA", "#txtDesTipoDocumentoOrigenTMPODS_OTA", dataJson.idTipoDocumentoOrigenT);
                $("#txtCodigoDocumentoOrigenMPODS_OTA").val(dataJson.codigoDocumentoOrigen);
                $("#txtFechaDocumentoOrigenMPODS_OTA").val(dataJson.fechaDocumentoOrigen);                                
        });});
}
function UltimoDocumentoSustentoMPODS_OTA_2(idMetaDetalle, idBienServicioDetalle, idTipoDocumentoOrigenT, codigoDocumentoOrigen, fechaDocumentoOrigen){
    
    $("#txtIdMetaDetalleMPODS_OTA").val(idMetaDetalle);
    $("#txtIdBienServicioDetalleMPODS_OTA").val(idBienServicioDetalle);
    asignarValorAC("#txtIdTipoDocumentoOrigenTMPODS_OTA", "#txtDesTipoDocumentoOrigenTMPODS_OTA", idTipoDocumentoOrigenT);
    $("#txtCodigoDocumentoOrigenMPODS_OTA").val(codigoDocumentoOrigen);
    $("#txtFechaDocumentoOrigenMPODS_OTA").val(fechaDocumentoOrigen);
}