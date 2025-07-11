function verificarEsBeneficiarioDeConexionMasivaISSG_Sis(sufijo){
    ajaxGeneral("obtenerProyectoConexionesDeBeneficiario.htm", {
        idTipoDocumentoT: $("#txtIdTipoDocSoli"+sufijo).val(),
        numDocumento: $("#txtDocSoli"+sufijo).val(),
        idProvincia: $("#txtHIdProvinciaSolicitud"+sufijo).val(),
        idDistrito: $("#txtHIdDistritoSolicitud"+sufijo).val()
    },
    function() {
        setMensaje("#mensaje"+sufijo, "VERIFICANDO SI SOLICITANTE ES BENEFICIARIO DE CONEXION MASIVA...", MSG.INFO);
        adcoui("#btnAceptar"+sufijo,false);
    },
    function(datare) {
        ejecutarSuccessDefault(datare,
            function(mensaje, datar) {
                var data = JSON.parse(datar);
                mostrarProyectosConexionMasivaISSG_Sis(data, sufijo);
                setMensaje("#mensaje"+sufijo, mensaje, MSG.INFO2);
                adcoui("#btnAceptar"+sufijo,true);
            },
            function(mensaje) {
                setMensaje("#mensaje"+sufijo, mensaje, 0);
            },
            function(mensaje) {
                setMensaje("#mensaje"+sufijo, mensaje, 0);
            });
    },
    function(a, b, errorThrow) {
        setMensaje("#mensaje"+sufijo, errorThrow, 0);
    },
    function() {
    }, false);    
}

function mostrarProyectosConexionMasivaISSG_Sis(data, sufijo){
    if(data.length > 1){
        setMensaje("#mensajeDialogPC"+sufijo, "SELECCIONE UN PROYECTO DE CONEXI\xD3N", MSG.INFO);
        setDataProyectoConexionesISSG_Sis(data);
        $("#listProyectoConexiones"+sufijo).jqGrid('setGridParam', {
            data: data
        });
        $("#listProyectoConexiones"+sufijo).trigger('reloadGrid');
        $("#dialog-ListaProyectoConexiones"+sufijo).dialog("open");
    }else{
        $("#txtHIdNumPredio"+sufijo).val(data[0].numPredio);
        $("#txtHIdTipoServicioPC"+sufijo).val(data[0].idTipoServicioT);
        cargarAutomaticamenteDatosBeneficiarioISSG_Sis(data[0].numPredio, sufijo);
    }    
}

function cargarAutomaticamenteDatosBeneficiarioISSG_Sis(numPredio, sufijo){
    $("#txtHIdNumPredio"+sufijo).val(numPredio);
    cargarDatosBeneficiarioPCISSG_Sis(sufijo);
}

function crearTablaProyectoConexionesISSG_Sis(sufijo){
    var lastSel;
    $("#listProyectoConexiones"+sufijo).jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        width: 590,
        height: "200px",
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['id','Id Proyecto', 'Nombre Proyecto', 'Servicio', 'IdServicio', 'numPredio','&iquest;Select?'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                hidden: true,
                key: true
            },
            {
                name: 'idCorrProyectoConexiones',
                index: 'idCorrProyectoConexiones',
                width: 3,
                align: 'center',                
                sortable: false
            },
            {
                name: 'nombreProyecto',
                index: 'nombreProyecto',
                width: 18,
                align: 'left',
                sortable: false
            },
            {
                name: 'descServicio',
                index: 'descServicio',
                width: 5,
                align: 'center',
                sortable: false
            },
            {
                name: 'idTipoServicioT',
                index: 'idTipoServicioT',
                hidden: true
            },
            {
                name: 'numPredio',
                index: 'numPredio',
                width: 3,
                align: 'center'
            },
            {
                name: 'seleccionado',
                index: 'seleccionado',
                width: 3,
                align: 'center',
                editable: true,
                sortable: false,
                edittype: "checkbox",
                editoptions: {
                    value: "SI:NO",    
                    dataEvents: [
                        {
                            type:'click',
                            fn:function(e) {
                                var proyecto = $("#listProyectoConexiones"+sufijo).getRowData(lastSel);
                                if($(e.target).is(':checked')){
                                    var msje = verificarSeleccionProyectoConexionISSG_Sis(proyecto, sufijo);
                                    if(!isNotVacio(msje.error)){
                                        if(isNotVacio(msje.ayuda)){
                                            setMensaje("#mensajeDialogPC"+sufijo, msje.ayuda, MSG.INFO);
                                        }else if(isNotVacio(msje.exito)){
                                            setMensaje("#mensajeDialogPC"+sufijo, msje.exito, MSG.INFO2);
                                            adcoui("#btnAceptarDPC"+sufijo, false);
                                            adcoui("#btnCerrarDPC"+sufijo, false);
                                            setTimeout(function(){                                                   
                                                cargarDatosBeneficiarioPCISSG_Sis(sufijo);
                                            }, T_NORMAL);
                                        }
                                    }else{
                                        mdch($(e.target), false);
                                        setMensaje("#mensajeDialogPC"+sufijo, msje.error, MSG.FRACASO);
                                    }
                                }else{
                                    setMensaje("#mensajeDialogPC"+sufijo, "", MSG.INFO);
                                }
                                $("#listProyectoConexiones"+sufijo).saveRow(lastSel,true,'clientArray');
                            }
                        },{
                            type:'blur',
                            fn:function(e) {
                                $("#listProyectoConexiones"+sufijo).saveRow(lastSel,true,'clientArray');
                            }
                        }]
                },
                search: false
            }
        ],
        onSelectRow: function(id) {
            if (id && id !== lastSel) {
                $("#listProyectoConexiones"+sufijo).saveRow(lastSel, true, 'clientArray');                
            }
            $("#listProyectoConexiones"+sufijo).editRow(id, true);
            lastSel = id;
        },
        viewrecords: true,
        hidegrid: false,
        caption: "Proyectos Conexiones Masivas",
        sortname: 'idCorrProyectoConexiones',
        pager: "#pListProyectoConexiones"+sufijo,
        loadtext: 'Cargando ... ',
        emptyrecords: 'No hay resultados'
    });
    $.addBtnImprimir("#listProyectoConexiones"+sufijo);
    $.addFuncBuscar("#listProyectoConexiones"+sufijo);
    $("#gbox_listProyectoConexiones"+sufijo).addClass("centro");
}

function setDataProyectoConexionesISSG_Sis(data){
    for(var i in data){
        data[i].seleccionado = 'NO';
        data[i].id = data[i].idCorrProyectoConexiones+''+data[i].numPredio;
    }
}

function verificarSeleccionProyectoConexionISSG_Sis(proyecto, sufijo){
    var listaProyectos = $("#listProyectoConexiones"+sufijo).getGridParam('data');
    var mensajes = {};
    var proyectoSeleccionado = obtenerProyectoSeleccionadoISSG_Sis(listaProyectos);        
    if(proyectoSeleccionado !== null){
        var servicioFaltante = proyectoSeleccionado.idTipoServicioT === TIPOSERVICIO.AGUA ? TIPOSERVICIO.DESAGUE : TIPOSERVICIO.AGUA;
        if(proyecto.numPredio.toString() !== proyectoSeleccionado.numPredio.toString()){
            mensajes.error = "DEBE SELECCIONAR UN PROYECTO QUE BENEFICIE AL MISMO PREDIO";
        }else if(proyecto.idTipoServicioT.toString() !== servicioFaltante.toString()){
            mensajes.error = "EL PROYECTO SELECCIONADO NO OTORGA EL SERVICIO FALTANTE";
        }else{
            $("#txtHIdNumPredio"+sufijo).val(proyecto.numPredio);
            $("#txtHIdTipoServicioPC"+sufijo).val(TIPOSERVICIO.AGUA_DESAGUE);
            mensajes.exito = "ESPERE SE PROCEDER\xC1 A CARGAR LOS DATOS DEL BENEFICIARIO. Cargando...";
        }
    }else if(proyecto.idTipoServicioT.toString() === TIPOSERVICIO.AGUA_DESAGUE){
        $("#txtHIdNumPredio"+sufijo).val(proyecto.numPredio);
        $("#txtHIdTipoServicioPC"+sufijo).val(proyecto.idTipoServicioT);
        mensajes.exito = "ESPERE SE PROCEDER\xC1 A CARGAR LOS DATOS DEL BENEFICIARIO. Cargando...";
    }else{
        mensajes.ayuda = "PUEDE SELECCIONAR OTRO PROYECTO QUE OTORGE EL SERVICIO FALTANTE Y QUE BENEFICIE AL MISMO PREDIO";
    }
    
    return mensajes;
}

function obtenerProyectoSeleccionadoISSG_Sis(listaProyectos){
    for(var i in listaProyectos){
        if(listaProyectos[i].seleccionado === 'SI'){
            return listaProyectos[i];
        }
    }
    return null;
}

function cargarDatosBeneficiarioAPartirProyectoSelISSG_Sis(sufijo){
    var listaProyectos = $("#listProyectoConexiones"+sufijo).getGridParam('data');
    var proyectoSeleccionado = obtenerProyectoSeleccionadoISSG_Sis(listaProyectos);
    if(proyectoSeleccionado !== null){
        $("#txtHIdNumPredio"+sufijo).val(proyectoSeleccionado.numPredio);
        $("#txtHIdTipoServicioPC"+sufijo).val(proyectoSeleccionado.idTipoServicioT);
        cargarDatosBeneficiarioPCISSG_Sis(sufijo);
    }else{
        setMensaje("#mensajeDialogPC"+sufijo, "DEBE SELECCIONAR AL MENOS UN PROYECTO DE LA LISTA", MSG.FRACASO);
    }
}

function cargarDatosBeneficiarioPCISSG_Sis(sufijo){
    ajaxGeneral("obtenerDatosBeneficiarioProyectoConexiones.htm", {
        numPredio: $("#txtHIdNumPredio"+sufijo).val()
    },
    function() {
        setMensaje("#mensaje"+sufijo, "CARGANDO DATOS DEL BENEFICIARIO DE CONEXION MASIVA...", MSG.INFO);        
    },
    function(datare) {
        ejecutarSuccessDefault(datare,
            function(mensaje, datar) {
                var data = JSON.parse(datar);
                llenarDatosBeneficiarioConexionMasivaISSG_Sis(data, clienteEncontrado, sufijo);
                setMensaje("#mensaje"+sufijo, mensaje, MSG.INFO2);
            },
            function(mensaje) {
                setMensaje("#mensaje"+sufijo, mensaje, 0);
            },
            function(mensaje) {
                setMensaje("#mensaje"+sufijo, mensaje, 0);
            });
    },
    function(a, b, errorThrow) {
        setMensaje("#mensaje"+sufijo, errorThrow, 0);
    },
    function() {
        adcoui("#btnAceptarDPC"+sufijo, true);
        adcoui("#btnCerrarDPC"+sufijo, true);
        if($("#dialog-ListaProyectoConexiones"+sufijo).dialog("isOpen"))$("#dialog-ListaProyectoConexiones"+sufijo).dialog("close");
    }, false);
}

function llenarDatosBeneficiarioConexionMasivaISSG_Sis(data, clienteEncontrado, sufijo){
    if(!clienteEncontrado){        
        if (data.idTipoDocumentoT === TIPO_DOCUMENTO.RUC) {
            $("#txtRazSocialSoli"+sufijo).val(data.nombres);
            $("#txtEstablecimientoSoli"+sufijo).removeAttr("disabled");
            $("#txtEstablecimientoSoli"+sufijo).removeAttr("readonly");
            $("#txtEstablecimientoSoli"+sufijo).focus();
        }
        else {
            $("#txtNombresSoli"+sufijo).val(data.nombres);
            $("#txtApePatSoli"+sufijo).val(data.apellidoPaterno);
            $("#txtApeMatSoli"+sufijo).val(data.apellidoMaterno);
            $("#chkUInidadInmoliariaSoli"+sufijo).focus();
        }
    }
    var toDir = data.toDireccion;
    $("#txtIdProvinciaSoli" + sufijo).val(toDir.idProvincia);
    $("#txtDescProvinciaSoli" + sufijo).val(toDir.descProvincia);
    $("#txtIdDistritoSoli" + sufijo).val(toDir.idDistrito);
    $("#txtDescDistritoSoli" + sufijo).val(toDir.descDistrito);
    $("#txtNumZonaSoli" + sufijo).val(toDir.numZona);
    $("#txtTipoZonaSoli" + sufijo).val(toDir.tipoZona);
    $("#txtDescZonaSoli" + sufijo).val(toDir.descZona);
    $("#txtNumViaSoli" + sufijo).val(toDir.numVia);
    $("#txtTipoViaSoli" + sufijo).val(toDir.tipoVia);
    $("#txtDescViaSoli" + sufijo).val(toDir.descVia);
    $("#txtMznSoli"+sufijo).val(toDir.manzana);
    $("#txtLoteSoli"+sufijo).val(toDir.lote == "0" ? "" : toDir.lote);
    $("#txtNumeroSoli"+sufijo).val(toDir.numero == "0" ? "" : toDir.numero);
    $("#txtRefDirSoli"+sufijo).val(toDir.referencia);
    $("#txtDirSoli"+sufijo).val(toDir.direccionCompleta);    
}

function crearDialogProyectoConexionesISSG_Sis(sufijo){
    crearDialog({
        div: "#dialog-ListaProyectoConexiones"+sufijo,
        escape: true,
        titulo: "PROYECTOS DE CONEXIONES MASIVAS",
        funcionOpen: null,
        ancho: 650,
        alto: 430,
        mostrarBotonClose: true,
        botones: [{
            id: "btnAceptarDPC"+sufijo,
            text: "ACEPTAR",
            click: function(){
                    cargarDatosBeneficiarioAPartirProyectoSelISSG_Sis(sufijo);
            }
        },{
            id: "btnCerrarDPC"+sufijo,
            text: "CERRAR",
            click: function() {
                $("#dialog-ListaProyectoConexiones"+sufijo).dialog("close");
            }
        }]
    });
}