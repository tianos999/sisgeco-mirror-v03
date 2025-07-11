function inicializar_detalle_gestion_medidores() {
    crearComponentesGMD_CMed();
    asignarEventosGMD_CMed();
    iniciarGMD_CMed();
}

function crearComponentesGMD_CMed(){
    $("#btnAtrasGMD_CMed").button();
    estilizaBoton("#btnAtrasGMD_CMed", BTN.ATRAS_REGRESAR);
    crearTablaDetalleGestionMedidoresGMD_CMed();
}

function asignarEventosGMD_CMed(){
    $("#btnAtrasGMD_CMed").click(function(){
        cargaDinamicoComercial($("#idFlujoGMD_CMed").val(),"regresar", $("#divGestionMedidoresGM_CMed"), {
            idProvinciaBusq: $("#txtHIdProvinciaBusqGMD_CMed").val(),
            idDistritoBusq: $("#txtHIdDistritoBusqGMD_CMed").val(),
            idSectorBusq: $("#txtHIdSectorBusqGMD_CMed").val()
        });
    });
}

function crearTablaDetalleGestionMedidoresGMD_CMed(){
    $("#tbGestionMedidoresDetalleGMD_CMed").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 740,
        rowNum: 20,
        rowList: [20, 50,100],
        colNames: ['Suministro','Cliente','Direcci\xF3n','Medidor', 'Toma Lect.', 'F.Instalac.','Diam.Medidor'],
        colModel: [
            {name: 'numInscripcion',index: 'numInscripcion',width:1,align:'center'},
            {name: 'nombreCliente',index: 'nombreCliente',width:4,align:'left'},
            {name: 'direccion',index: 'direccion',width: 4,align: 'left'},
            {name: 'numMedidor',index: 'numMedidor',width: 2, align: 'center'},
            {name: 'estadoTomaLectura',index: 'estadoTomaLectura',width: 2, align: 'center'},
            {name: 'fechaInstalacion',index: 'fechaInstalacion',width: 2,align: 'center',  resizable: false},
            {name: 'diametroMedidor',index: 'diametroMedidor',width: 2,align: 'center'}
        ],
        pager: "#pTbGestionMedidoresDetalleGMD_CMed",
        viewrecords: true,
        hidegrid: false,
        sortable: false,
        caption: "DETALLES GESTI\xD3N MEDIDORES"
    });
    $.addFuncBuscar("#tbGestionMedidoresDetalleGMD_CMed");
    $.addBtnImprimir("#tbGestionMedidoresDetalleGMD_CMed");
}

function iniciarGMD_CMed(){
    llenarTablaDetalleGestionMedidoresGMD_CMed();
    setMensaje("#mensajeGMD_CMed", "SE ENCONTRARON "+datosGMD_CMed.detalles.length+" CONEXION(ES). REVISE LA INFORMACI\xD3N", MSG.INFO2);
}

function llenarTablaDetalleGestionMedidoresGMD_CMed(){    
    $("#tbGestionMedidoresDetalleGMD_CMed").jqGrid('setGridParam',{
        data: datosGMD_CMed.detalles
    });
    $("#tbGestionMedidoresDetalleGMD_CMed").trigger('reloadGrid');
}