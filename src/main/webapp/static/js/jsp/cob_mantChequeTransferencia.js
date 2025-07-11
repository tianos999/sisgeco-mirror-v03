function inicializar_cob_mantChequesTransferencias(){
    crearComponentesMChT_Cob();
    asignarEventosMChT_Cob();
    iniciarMChT_Cob();
}

function crearComponentesMChT_Cob(){
    $("#btnBuscarMChT_Cob").button();
    estilizaBoton("#btnBuscarMChT_Cob", BTN.BUSCAR);
    $("#btnNuevoMChT_Cob").button();
    estilizaBoton("#btnNuevoMChT_Cob", BTN.NUEVO);   
    $("#txtFechaRegistroMChT_Cob").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaRegistroMChT_Cob").mask("99/99/9999");
    cargaDataAutoComp(listasTOMChT.listaTipoChequeTransferencia, "#txtIdTipoChequeMChT_Cob",  "#txtDescTipoChequeMChT_Cob", "#txtIdBancoMChT_Cob", null, null, "5007");
    cargaDataAutoComp(listasTOMChT.listaTipoChequeTransferencia, "#txtIdTipoChequeNMChT_Cob", "#txtDescTipoChequeNMChT_Cob","#btnSiguienteNMChT_Cob", null, null, "5007");
    cargaDataAutoComp(listasTOMChT.listaBancosEmpresa,"#txtIdBancoMChT_Cob","#txtDescBancoMChT_Cob","#txtFechaRegistroMChT_Cob", null, 1, null, function(){
        getListaBancosEmpresa("#txtIdBancoMChT_Cob","#txtDescBancoMChT_Cob","#txtFechaRegistroMChT_Cob");
    });
    crearTablaChequesTransfMChT_Cob();
    crearDialogNuevoMChT_Cob();
    estilizaBoton("#btnSiguienteNMChT_Cob", BTN.SIGUIENTE);
}

function iniciarMChT_Cob() {
    $("#txtIdTipoChequeMChT_Cob").focus();
    $("#radCodigoGeneradoMChT_Cob").click();
    var tipoBusqueda = $("#txtHtipoBusqMChT_Cob").val();
    if (tipoBusqueda != "") {
        switch (tipoBusqueda) {
            case "1":
                $("#radCodigoGeneradoMChT_Cob").click();
                $("#txtCodigoGeneradoMChT_Cob").val($("#txtHcodigoBusqMChT_Cob").val());
                break;
            case "2":
                $("#radOtrosParametrosMChT_Cob").click();
                asignarValorAC("#txtIdTipoChequeMChT_Cob", "#txtDescTipoChequeMChT_Cob", $("#txtHIdTipoDocBusqMChT_Cob").val());
                asignarValorAC("#txtIdBancoMChT_Cob", "#txtDescBancoMChT_Cob", $("#txtHIdBancoBusqMChT_Cob").val());
                $("#txtFechaRegistroMChT_Cob").val($("#txtHfechaBusqMChT_Cob").val());
                $("#txtDniRecaudadorMChT_Cob").val($("#txtHdniRecaudadorBusqMChT_Cob").val());
                break;
            default :
        }
        $("#btnBuscarMChT_Cob").click();
    }
}

function asignarEventosMChT_Cob(){
    $("input[name=radOpcBusquedaMChT_Cob]").click(function(){
        mostrarCompBusqMChT_Cob($(this).val());
    });
    $("#btnNuevoMChT_Cob").click(function(){
        $("#dialogNuevoMChT_Cob").dialog("open");
    });
    $("#btnBuscarMChT_Cob").click(function(){
        if(!hayCompBusqVaciosMChT_Cob()){
            buscarChequesTransferenciasMChT_Cob();
        }
    });
    saltoSiguiente("#txtFechaRegistroMChT_Cob", "#txtDniRecaudadorMChT_Cob");
    saltoSiguiente("#txtDniRecaudadorMChT_Cob", "#btnBuscarMChT_Cob");
    saltoSiguiente("#txtCodigoGeneradoMChT_Cob", "#btnBuscarMChT_Cob");
}

function mostrarCompBusqMChT_Cob(opcion){
    $(".divComponentesMChT_Cob").hide();
    setMensaje("#mensajeMChT_Cob", "INDIQUE LOS PAR\xC1METROS REQUERIDOS PARA REALIZAR LA B\xDAQUEDA", MSG.INFO);
    switch (opcion){
        case "1":            
            $("#divCompCodGeneradoMChT_Cob").show();
            $("#txtCodigoGeneradoMChT_Cob").focus();
            break;
        case "2":
            $("#divCompOtrosParametrosMChT_Cob").show();
            $("#txtIdTipoChequeMChT_Cob").focus();
            break;
    }
}

function hayCompBusqVaciosMChT_Cob(){
    var opcion = $("input[name=radOpcBusquedaMChT_Cob]:checked").val();
    var componentes = [];
    switch (opcion){
        case "1":
            componentes = [{
                id:"#txtCodigoGeneradoMChT_Cob",
                descripcion:"C\xD3DIGO_GENERADO"
            }];
            break;
        case "2":
            componentes = [{
                id:"#txtIdTipoChequeMChT_Cob",
                descripcion:"TIPO"
            },{
                id: "#txtFechaRegistroMChT_Cob",
                descripcion: "FECHA_REGISTRO"
            }];
            break;
    }
    var mensaje = evaluarCamposVacios(componentes);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeMChT_Cob","CAMPOS FALTANTES: "+mensaje,MSG.FRACASO);
        return true;
    }
    return false;
}

function crearTablaChequesTransfMChT_Cob(){
    $("#tbChequesTransfMChT_Cob").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 740,
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['C\xF3digo','Banco','Cheque','N\xB0 Operac.','Cta.Cte','Fec.Emisi\xF3n','Fec.Registro','Monto', 'Regist.Por','Usuario Regist.','Estado'],
        colModel: [
            {name: 'codigoGenerado',index: 'codigoGenerado',width:2, align: 'center', key:true, classes: 'btnTr'},
            {name: 'descBanco',index: 'descBanco',width:4, align: 'left'},
            {name: 'codigoCheque',index: 'codigoCheque',width: 3,align: 'center'},
            {name: 'numOperacion',index: 'numOperacion',width: 3,align: 'center'},
            {name: 'numCuentaBancoCtaCte',index: 'numCuentaBancoCtaCte',width: 3,align: 'center'},
            {name: 'fechaEmision',index: 'fechaEmision',width: 2,align: 'center'},                        
            {name: 'fechaRegistro',index: 'fechaRegistro',width: 2,align: 'center'},                        
            {name: 'monto',index: 'monto',width: 2,align: 'right'},
            {name: 'dniUsuarioRegistro',index: 'dniUsuarioRegistro',width: 2,align: 'center'},
            {name: 'datosUsuarioRegistro',index: 'datosUsuarioRegistro',hidden:true}  ,          
            {name: 'descEstadoChequeT', index: 'descEstadoChequeT', width: 2, align: 'center'}            
        ],
        gridComplete: function(){
            setTitleTablaChequesTransMChT_Cob($("#tbChequesTransfMChT_Cob").getRowData());
        },
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            detallarChequeTransfMChT_Cob(iCol, cellcontent);
        },
        pager: "#pTbChequesTransfMChT_Cob",
        viewrecords: true,
        hidegrid: false,
        caption: "LISTA DE CHEQUES TRANSFERENCIAS"
    });
}

function buscarChequesTransferenciasMChT_Cob(){
    var opcion = $("input[name=radOpcBusquedaMChT_Cob]:checked").val();
    var codGenerado = $.trim($("#txtCodigoGeneradoMChT_Cob").val()).toUpperCase();
    var idTipoChtT = $.trim($("#txtIdTipoChequeMChT_Cob").val());
    var idCorrBanco = $.trim($("#txtIdBancoMChT_Cob").val());            
    var fecRegistro = $.trim($("#txtFechaRegistroMChT_Cob").val());            
    var dniRecaudador = $.trim($("#txtDniRecaudadorMChT_Cob").val());
    ajaxGeneral("buscarChequesTransferencias.htm", {
        opcion: opcion,
        codGenerado: codGenerado,
        idTipoChtT: idTipoChtT,
        idCorrBanco: idCorrBanco,
        fecRegistro: fecRegistro,
        dniRecaudador: dniRecaudador
    },
    function() {
        setMensaje("#mensajeMChT_Cob", "BUSCANDO CHEQUES Y/O TRANSFERENCIAS. ESPERE POR FAVOR...", MSG.INFO);
        habilitarCompBusqMChT_Cob(false);
        limpiarTablaChequesTransfMChT_Cob();
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeMChT_Cob", mensaje, MSG.INFO2);
                    var lista = JSON.parse(data);
                    llenarTablaChequesTransfMChT_Cob(lista);
                    mostrarColumnasTablaChTrMChT_Cob(opcion, getTipoChTrTMChT_Cob(opcion, lista, idTipoChtT));
                }, function(mensaje) {
                    setMensaje("#mensajeMChT_Cob", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeMChT_Cob", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        habilitarCompBusqMChT_Cob(true);
    });    
}

function habilitarCompBusqMChT_Cob(modo){
    adco(".divComponentesMChT_Cob input", modo);
    adco(".radOpcBusquedaMChT_Cob", modo);
    adcoui("#btnBuscarMChT_Cob", modo);
}

function limpiarTablaChequesTransfMChT_Cob(){
    $("#tbChequesTransfMChT_Cob").clearGridData();
}

function llenarTablaChequesTransfMChT_Cob(lista){
    setListaChequesTransfMChT_Cob(lista);
    $("#tbChequesTransfMChT_Cob").jqGrid('setGridParam',{
        data: lista
    });
    $("#tbChequesTransfMChT_Cob").trigger('reloadGrid');
}

function setListaChequesTransfMChT_Cob(lista){
    for(var i in lista){
        lista[i].monto = lista[i].monto.toFixed(2);
    }
}

function mostrarColumnasTablaChTrMChT_Cob(opcion, idTipoChTrT){
    switch (idTipoChTrT){
        case TIPOCHEQUETRANSFERENCIA.CHEQUE:
            $("#tbChequesTransfMChT_Cob").showCol('codigoCheque');
            $("#tbChequesTransfMChT_Cob").hideCol('numOperacion');
            $("#tbChequesTransfMChT_Cob").hideCol('numCuentaBancoCtaCte');
            break;
        case TIPOCHEQUETRANSFERENCIA.TRANSFERENCIA:
            $("#tbChequesTransfMChT_Cob").hideCol('codigoCheque');
            $("#tbChequesTransfMChT_Cob").showCol('numOperacion');
            $("#tbChequesTransfMChT_Cob").showCol('numCuentaBancoCtaCte');
            break;
    }
    if(opcion === "1"){
        $("#tbChequesTransfMChT_Cob").showCol('fechaRegistro');
        $("#tbChequesTransfMChT_Cob").hideCol('fechaEmision');
    }else{
        $("#tbChequesTransfMChT_Cob").hideCol('fechaRegistro');
        $("#tbChequesTransfMChT_Cob").showCol('fechaEmision');
    }
}

function getTipoChTrTMChT_Cob(opcion, data, idTipoChtT){
    var idTipoChTrT;
    switch (opcion){
        case "1":
            var toCheque = data[0];
            idTipoChTrT = toCheque.idTipoChequeTransferencia;
            break;
        case "2":
            idTipoChTrT = idTipoChtT;
            break;
    }
    return idTipoChTrT;
}

function setTitleTablaChequesTransMChT_Cob(lista){
    for(var i in lista){
        $("#tbChequesTransfMChT_Cob").setCell(lista[i].codigoGenerado, 'dniUsuarioRegistro', lista[i].dniUsuarioRegistro, null, {title: lista[i].datosUsuarioRegistro});
    }    
}

function crearDialogNuevoMChT_Cob(){
    crearDialog({
        div: "#dialogNuevoMChT_Cob",
        escape: true,
        titulo: "NUEVO CHEQUE - TRANSFERENCIA",
        ancho: 380,
        alto: 155,
        funcionOpen: function(){
            abrirFormularioNuevoMChT_Cob();
        },
        mostrarBotonClose: true,
        botones: [
            {
                id: "btnSiguienteNMChT_Cob",
                text: "SIGUIENTE",
                click: function () {
                    if(!hayCamposVaciosCargarFormMChT_Cob()){
                        cargarFormularioRegistroMChT_Cob();
                    }
                }
            }]
    });
}

function hayCamposVaciosCargarFormMChT_Cob(){
    var compFormulario = [
        {
            id:"#txtIdTipoChequeNMChT_Cob" , 
            descripcion : "TIPO"
        }        
    ];    
    var mensaje = evaluarCamposVacios(compFormulario);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeFIMChT_Cob", "DEBE INDICAR EL TIPO DE PAGO A REGISTRAR. REVISE POR FAVOR.", MSG.FRACASO);
        return true;
    }
    return false;
}

function abrirFormularioNuevoMChT_Cob(){
    setMensaje("#mensajeFIMChT_Cob", "SELECCIONE EL TIPO DE PAGO A REGISTRAR", MSG.INFO);
    $("#txtIdTipoChequeNMChT_Cob").focus();
}

function cargarFormularioRegistroMChT_Cob() {
    $("#dialogNuevoMChT_Cob").dialog('close');
    cargaDinamicoComercial($("#idFlujoMChT_Cob").val(),"nuevo", "#divMantChequeTransferenciaMChT_Cob", {
        idTipoChtT: $("#txtIdTipoChequeNMChT_Cob").val()
    });
}

function detallarChequeTransfMChT_Cob(iCol, cellcontent) {
    if (iCol === 0) {
        var codGenerado = cellcontent;
        cargaDinamicoComercial($("#idFlujoMChT_Cob").val(), "detallar", "#divMantChequeTransferenciaMChT_Cob", {
            codigoGenerado: codGenerado,
            tipoBusq: (valch("#radCodigoGeneradoMChT_Cob") ? 1 : 2),
            codigoBusq: $("#txtCodigoGeneradoMChT_Cob").val(),
            idTipoDocBusq: $("#txtIdTipoChequeMChT_Cob").val(),
            idBancoBusq: $("#txtIdBancoMChT_Cob").val(),
            fechaBusq: $("#txtFechaRegistroMChT_Cob").val(),
            dniRecaudadorBusq: $("#txtDniRecaudadorMChT_Cob").val()
        });
    }
}