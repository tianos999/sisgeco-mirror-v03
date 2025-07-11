function inicializar_cas_detallesSeguimientoCargaTrabajo(){
    crearComponentesDSCT_Cas();
    asignarEventosDSCT_Cas();
    iniciarDSTC_Cas();
}

function crearComponentesDSCT_Cas(){
    $("#btnAtrasDSCT_Cas").button();
    estilizaBoton("#btnAtrasDSCT_Cas", BTN.ATRAS_REGRESAR);
    crearTablaDetalleSegTrabajoDSCT_Cas();
}

function asignarEventosDSCT_Cas(){
    $("#btnAtrasDSCT_Cas").click(function(){
        cargaDinamicoComercial($("#idFlujoDSCT_Cas").val(),"regresar", $("#divSegumientoCargaTrabajoSCT_Cas"), {
            idProvinciaBusq: $("#txtHIdProvinciaBusqDSCT_Cas").val(),
            idDistritoBusq: $("#txtHIdDistritoBusqDSCT_Cas").val(),
            idArea: $("#txtHIdAreaDSCT_Cas").val(),
            idAccion: $("#txtHIdAccionDSCT_Cas").val(),
            fecha: $("#txtHFechaDSCT_Cas").val()
        });
    });
}

function crearTablaDetalleSegTrabajoDSCT_Cas(){
    $("#tbDetalleSegCargaTrabajoDSCT_Cas").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 740,
        rowNum: 20,
        rowList: [20, 50,100],
        colNames: ['Suministro','Cliente','Direcci\xF3n','Cod.', 'Acci\xF3n','Fec.Envio', 'F.Ejecucion', 'Fec.Registro', 'Cod.', 'Desc.Observ.', 'Observaciones'],
        colModel: [
            {name: 'numInscripcion',index: 'numInscripcion',width:2,align:'center'},
            {name: 'nombreCliente',index: 'nombreCliente',width:4,align:'left'},
            {name: 'direccion',index: 'direccion',width: 4,align: 'left'},
            {name: 'codTipoAccion',index: 'codTipoAccion',width: 1, align: 'center'},
            {name: 'descTipoAccion',index: 'descTipoAccion',width: 4,align: 'left',  resizable: false},
            {name: 'fechaEnvio',index: 'fechaEnvio',width: 2,align: 'center'},
            {name: 'fechaEjecucion',index: 'fechaEjecucion',width: 2,align: 'center'},
            {name: 'fechaRegistro',index: 'fechaRegistro',width: 2,align: 'center'},
            {name: 'codTipoObservacion',index: 'codTipoObservacion',width: 1,align: 'center'},
            {name: 'descTipoObservacion',index: 'descTipoObservacion',width: 3,align: 'left', resizable: false},
            {name: 'observacion',index: 'observacion',width: 3,align: 'left'}
        ],
        pager: "#pTbDetalleSegCargaTrabajoDSCT_Cas",
        viewrecords: true,
        hidegrid: false,
        sortable: false,
        caption: "DETALLES SEGUIMIENTO CARGA DE TRABAJO"
    });
    $.addFuncBuscar("#tbDetalleSegCargaTrabajoDSCT_Cas");
    $.addBtnImprimir("#tbDetalleSegCargaTrabajoDSCT_Cas");
}

function iniciarDSTC_Cas(){
    llenarTablaDetalleSegCargaTrabajoDSCT_Cas();
    ocultarColumnasTablaDetalleSegCargaTrabajoDSCT_Cas();
}

function llenarTablaDetalleSegCargaTrabajoDSCT_Cas(){    
    $("#tbDetalleSegCargaTrabajoDSCT_Cas").jqGrid('setGridParam',{
        data: listaDetalles
    });
    $("#tbDetalleSegCargaTrabajoDSCT_Cas").trigger('reloadGrid');
}

function ocultarColumnasTablaDetalleSegCargaTrabajoDSCT_Cas(){
    switch (idFiltroSeguimiento){
        case'3':case'5':case'7':case'10': $("#tbDetalleSegCargaTrabajoDSCT_Cas").hideCol(['codTipoObservacion','descTipoObservacion','observacion']); break;
        case'4': $("#tbDetalleSegCargaTrabajoDSCT_Cas").hideCol(['fechaEnvio','fechaRegistro','observacion']); break;
        case'6': $("#tbDetalleSegCargaTrabajoDSCT_Cas").hideCol(['fechaEjecucion','fechaRegistro','codTipoObservacion','descTipoObservacion','observacion']); break;
        case'8':case'9': $("#tbDetalleSegCargaTrabajoDSCT_Cas").hideCol(['fechaEnvio','fechaEjecucion','fechaRegistro','codTipoObservacion','descTipoObservacion','observacion']); break;
    }
}