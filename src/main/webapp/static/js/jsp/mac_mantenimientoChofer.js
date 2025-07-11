function inicializar_mac_mantenimientoChoferes(){
    crearComponentesMCh_Mac();
    asignarEventosMCh_Mac();
    iniciarMCh_Mac();
}

function crearComponentesMCh_Mac(){
    crearTablaChoferesMCh_Mac();
    $("#btnNuevoMCh_Mac").button();
    estilizaBoton("#btnNuevoMCh_Mac", BTN.NUEVO);
}

function crearTablaChoferesMCh_Mac(){
    $("#listChofersMCh_Mac").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 700,
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['IdTipoDoc','Num.Doc.','Tipo Doc.', 'Ap.Paterno', 'Ap.Materno', 'Nombres', 'Lic.Conducir', 'Tel\xE9fono', 'Direcci\xF3n'],
        colModel: [
            {name: 'idTipoDocumentoT', index: 'idTipoDocumentoT', hidden: true},
            {name: 'idChofer', index: 'idChofer', key: true, align: 'center', width: 2, classes: 'btnTr'},
            {name: 'descTipoDocumentoT', index: 'descTipoDocumentoT', align: 'center', width: 2},            
            {name: 'apellidoPaterno', index: 'apellidoPaterno', align: 'left', width: 3},
            {name: 'apellidoMaterno', index: 'apellidoMaterno', align: 'left', width: 3},
            {name: 'nombreChofer', index: 'nombreChofer', align: 'left', width: 3},
            {name: 'numLicencia', index: 'numLicencia', align: 'center', width: 2},
            {name: 'telefonoChofer', index: 'telefonoChofer', align: 'center', width: 2},            
            {name: 'direccionChofer', index: 'direccionChofer', align: 'left', width: 4}            
        ],
        pager: "#pListChofersMCh_Mac",
        viewrecords: true,
        hidegrid: false,
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            if(iCol === 1){
                var toChofer = $("#listChofersMCh_Mac").getRowData(rowid);
                editarChoferMCh_Mac(toChofer.idTipoDocumentoT, toChofer.idChofer);
            }            
        },
        caption: "LISTA DE CHOFERES"
    });
    $.addFuncBuscar("#listChofersMCh_Mac");
}

function asignarEventosMCh_Mac(){
    $("#btnNuevoMCh_Mac").click(function(){
        cargaDinamicoComercial($("#idFlujoMCh_Mac").val(),"nuevo", $("#divPadreMantChofer_Mac"), {});
    });
}

function iniciarMCh_Mac(){
    llenarTablaChoferesMCh_Mac();
}

function llenarTablaChoferesMCh_Mac(){
    var lista = listasTOMCh_Mac.listaChoferes;
    if(lista !== null && lista !== undefined && lista.length > 0){
        $("#listChofersMCh_Mac").jqGrid('setGridParam',{data: lista});
        $("#listChofersMCh_Mac").trigger('reloadGrid');
    }
}

function editarChoferMCh_Mac(idTipoDocT, numDoc){
    cargaDinamicoComercial($("#idFlujoMCh_Mac").val(),'editar','#divPadreMantChofer_Mac',{
        idTipoDocT: idTipoDocT,
        numDoc: numDoc
    });
}