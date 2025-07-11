function inicializar_tes_devolucionCheque(){
    crearComponentesChDev_Tes();
    asignarEventosChDev_Tes();
    iniciarChDev_Tes();
}
 
function crearComponentesChDev_Tes(){
    $("#btnBuscarChequeChDev_Tes").button();
    estilizaBoton("#btnBuscarChequeChDev_Tes", BTN.BUSCAR);
    $("#btnNuevoChDev_Tes").button();
    estilizaBoton("#btnNuevoChDev_Tes", BTN.NUEVO);
    $("#btnBuscarNumSolicitudChDev_Tes").button()
    estilizaBoton("#btnBuscarNumSolicitudChDev_Tes", BTN.BUSCAR);
    $("#btnRegistrarChequeChDev_Tes").button()
    estilizaBoton("#btnRegistrarChequeChDev_Tes", BTN.GUARDAR);
    
    $("#txtFechaRegistroChDev_Tes").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaRegistroChDev_Tes").mask("99/99/9999");
    cargaDataAutoComp(listaBancosEmpresa,"#txtIdBancoChDev_Tes","#txtDescBancoChDev_Tes","#txtFechaRegistroChDev_Tes", null, 1, null, function(){
        getListaBancosEmpresa("#txtIdBancoChDev_Tes","#txtDescBancoChDev_Tes","#txtFechaRegistroChDev_Tes");
    });
    cargaDataAutoComp(listaBancosEmpresa,"#txtIdBancoRegChDev_Tes","#txtDescBancoRegChDev_Tes","#txtFechaRegistroChDev_Tes", null, 1, null, function(){
        getListaBancosEmpresa("#txtIdBancoChDev_Tes","#txtDescBancoChDev_Tes","#txtFechaRegistroChDev_Tes");
    });
    crearTablaChequesTransfChDev_Tes();
//    crearDialogNuevoChDev_Tes();
    estilizaBoton("#btnSiguienteNChDev_Tes", BTN.SIGUIENTE);
}

function iniciarChDev_Tes() {
    $("#txtIdTipoChequeChDev_Tes").focus();
    $("#radNumSolicitudChDev_Tes").click();
    var tipoBusqueda = $("#txtHtipoBusqChDev_Tes").val();
    if (tipoBusqueda != "") {
        switch (tipoBusqueda) {
            case "1":
                $("#radCodigoGeneradoChDev_Tes").click();
                $("#txtCodigoGeneradoChDev_Tes").val($("#txtHcodigoBusqChDev_Tes").val());
                break;
            case "2":
                $("#radOtrosParametrosChDev_Tes").click();
                asignarValorAC("#txtIdTipoChequeChDev_Tes", "#txtDescTipoChequeChDev_Tes", $("#txtHIdTipoDocBusqChDev_Tes").val());
                asignarValorAC("#txtIdBancoChDev_Tes", "#txtDescBancoChDev_Tes", $("#txtHIdBancoBusqChDev_Tes").val());
                $("#txtFechaRegistroChDev_Tes").val($("#txtHfechaBusqChDev_Tes").val());
                $("#txtDniRecaudadorChDev_Tes").val($("#txtHdniRecaudadorBusqChDev_Tes").val());
                break;
            default :
        }
        $("#btnBuscarChequeChDev_Tes").click();
    }
}

function asignarEventosChDev_Tes(){
    $("input[name=radOpcBusquedaChDev_Tes]").click(function(){
        console.log("readio button" + this);
        mostrarCompBusqChDev_Tes($(this).val());
    });
    $("#btnNuevoChDev_Tes").click(function(){
//        $("#dialogNuevoChDev_Tes").dialog("open");
    });
    $("#btnBuscarChequeChDev_Tes").click(function(){
        if(!hayCompBusqVaciosChDev_Tes()) buscarChequesTransferenciasChDev_Tes();        
    });
    $("#btnBuscarNumSolicitudChDev_Tes").click(function(){
        if(!hayCompBusqVaciosBuscarSolicitudDevolucionChequeChDev_Tes()) buscarSolicitudDevolucionChequeChDev_Tes();       
    });
    saltoSiguiente("#txtFechaRegistroChDev_Tes", "#txtDniRecaudadorChDev_Tes");
    saltoSiguiente("#txtDniRecaudadorChDev_Tes", "#btnBuscarChequeChDev_Tes");
    saltoSiguiente("#txtCodigoGeneradoChDev_Tes", "#btnBuscarChequeChDev_Tes");
}

function mostrarCompBusqChDev_Tes(opcion){
    $(".divComponentesChDev_Tes").hide();
    setMensaje("#mensajeChDev_Tes", "INDIQUE LOS PAR\xC1METROS REQUERIDOS PARA REALIZAR LA B\xDAQUEDA", MSG.INFO);
    switch (opcion){
        case "1":            
            $("#divCompNumSolicitudChDev_Tes").show();
            $("#txtNumSolicitudChDev_Tes").focus();
            break;
        case "2":
            $("#divCompCodGeneradoChDev_Tes").show();
            $("#txtCodigoGeneradoChDev_Tes").focus();
            break;
        case "3":
            $("#divCompOtrosParametrosChDev_Tes").show();
            $("#txtIdTipoChequeChDev_Tes").focus();
            break;
    }
}

function hayCompBusqVaciosChDev_Tes(){
    var opcion = $("input[name=radOpcBusquedaChDev_Tes]:checked").val();
    var componentes = [];
    switch (opcion){
        case "1":
            componentes = [{
                id:"#txtCodigoGeneradoChDev_Tes",
                descripcion:"C\xD3DIGO_GENERADO"
            }];
            break;
        case "2":
            componentes = [{
                id:"#txtIdTipoChequeChDev_Tes",
                descripcion:"TIPO"
            },{
                id: "#txtFechaRegistroChDev_Tes",
                descripcion: "FECHA_REGISTRO"
            }];
            break;
    }
    var mensaje = evaluarCamposVacios(componentes);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeChDev_Tes","CAMPOS FALTANTES: "+mensaje,MSG.FRACASO);
        return true;
    }
    return false;
}

function hayCompBusqVaciosBuscarSolicitudDevolucionChequeChDev_Tes(){
        
    var mensaje = evaluarCamposVacios([{
        id:"#txtNumSolicitudRegChDev_Tes",
        descripcion:"NUMERO_DE_SOLICITUD"
    }]);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeRegChDev_Tes","CAMPOS FALTANTES: "+mensaje, MSG.FRACASO, false);
        return true;
    }
    return false;
}

function crearTablaChequesTransfChDev_Tes(){
    $("#tbChequesTransfChDev_Tes").jqGrid({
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
            setTitleTablaChequesTransChDev_Tes($("#tbChequesTransfChDev_Tes").getRowData());
        },
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            detallarChequeTransfChDev_Tes(iCol, cellcontent);
        },
        pager: "#pTbChequesTransfChDev_Tes",
        viewrecords: true,
        hidegrid: false,
        caption: "LISTA DE CHEQUES TRANSFERENCIAS"
    });
}

function buscarSolicitudDevolucionChequeChDev_Tes(){
        
    ajaxGeneral("buscarSolicitudDevolucionCheque.htm", {
        numSolicitud: $.trim($("#txtNumSolicitudRegChDev_Tes").val())
    },
    function() {
        setMensaje("#mensajeRegChDev_Tes", "BUSCANDO SOLICITUD DE DEVOLUCION POR CHEQUE..", MSG.INFO);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
            function(mensaje, data) {
                console.log("exito");
                setMensaje("#mensajeRegChDev_Tes", mensaje, MSG.INFO2);
                var datos = JSON.parse(data);                    
            }, function(mensaje) {
                setMensaje("#mensajeRegChDev_Tes", mensaje, MSG.FRACASO);
                console.log("FRACASO");
            }, function(mensaje) {
                setMensaje("#mensajeRegChDev_Tes", mensaje, MSG.EXCEPTION);
                console.log("EXCEPCION");
        });
    }, function() {
    }, function() {
    });    
}

function buscarChDev_Tes(){
    var opcion = $("input[name=radOpcBusquedaChDev_Tes]:checked").val();
    var codGenerado = $.trim($("#txtCodigoGeneradoChDev_Tes").val()).toUpperCase();
    var idTipoChtT = $.trim($("#txtIdTipoChequeChDev_Tes").val());
    var idCorrBanco = $.trim($("#txtIdBancoChDev_Tes").val());            
    var fecRegistro = $.trim($("#txtFechaRegistroChDev_Tes").val());            
    var dniRecaudador = $.trim($("#txtDniRecaudadorChDev_Tes").val());
    ajaxGeneral("buscarChequesTransferencias.htm", {
        opcion: opcion,
        codGenerado: codGenerado,
        idTipoChtT: idTipoChtT,
        idCorrBanco: idCorrBanco,
        fecRegistro: fecRegistro,
        dniRecaudador: dniRecaudador
    },
    function() {
        setMensaje("#mensajeChDev_Tes", "BUSCANDO CHEQUES Y/O TRANSFERENCIAS. ESPERE POR FAVOR...", MSG.INFO);
        habilitarCompBusqChDev_Tes(false);
        limpiarTablaChequesTransfChDev_Tes();
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeChDev_Tes", mensaje, MSG.INFO2);
                    var lista = JSON.parse(data);
                    llenarTablaChequesTransfChDev_Tes(lista);
                    mostrarColumnasTablaChTrChDev_Tes(opcion, getTipoChTrTChDev_Tes(opcion, lista, idTipoChtT));
                }, function(mensaje) {
                    setMensaje("#mensajeChDev_Tes", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeChDev_Tes", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        habilitarCompBusqChDev_Tes(true);
    });    
}

function habilitarCompBusqChDev_Tes(modo){
    adco(".divComponentesChDev_Tes input", modo);
    adco(".radOpcBusquedaChDev_Tes", modo);
    adcoui("#btnBuscarChequeChDev_Tes", modo);
}

function limpiarTablaChequesTransfChDev_Tes(){
    $("#tbChequesTransfChDev_Tes").clearGridData();
}

function llenarTablaChequesTransfChDev_Tes(lista){
    setListaChequesTransfChDev_Tes(lista);
    $("#tbChequesTransfChDev_Tes").jqGrid('setGridParam',{
        data: lista
    });
    $("#tbChequesTransfChDev_Tes").trigger('reloadGrid');
}

function setListaChequesTransfChDev_Tes(lista){
    for(var i in lista){
        lista[i].monto = lista[i].monto.toFixed(2);
    }
}

function mostrarColumnasTablaChTrChDev_Tes(opcion, idTipoChTrT){
    switch (idTipoChTrT){
        case TIPOCHEQUETRANSFERENCIA.CHEQUE:
            $("#tbChequesTransfChDev_Tes").showCol('codigoCheque');
            $("#tbChequesTransfChDev_Tes").hideCol('numOperacion');
            $("#tbChequesTransfChDev_Tes").hideCol('numCuentaBancoCtaCte');
            break;
        case TIPOCHEQUETRANSFERENCIA.TRANSFERENCIA:
            $("#tbChequesTransfChDev_Tes").hideCol('codigoCheque');
            $("#tbChequesTransfChDev_Tes").showCol('numOperacion');
            $("#tbChequesTransfChDev_Tes").showCol('numCuentaBancoCtaCte');
            break;
    }
    if(opcion === "1"){
        $("#tbChequesTransfChDev_Tes").showCol('fechaRegistro');
        $("#tbChequesTransfChDev_Tes").hideCol('fechaEmision');
    }else{
        $("#tbChequesTransfChDev_Tes").hideCol('fechaRegistro');
        $("#tbChequesTransfChDev_Tes").showCol('fechaEmision');
    }
}

function getTipoChTrTChDev_Tes(opcion, data, idTipoChtT){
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

function setTitleTablaChequesTransChDev_Tes(lista){
    for(var i in lista){
        $("#tbChequesTransfChDev_Tes").setCell(lista[i].codigoGenerado, 'dniUsuarioRegistro', lista[i].dniUsuarioRegistro, null, {title: lista[i].datosUsuarioRegistro});
    }    
}

//function crearDialogNuevoChDev_Tes(){
//    crearDialog({
//        div: "#dialogNuevoChDev_Tes",
//        escape: true,
//        titulo: "NUEVO CHEQUE - TRANSFERENCIA",
//        ancho: 380,
//        alto: 155,
//        funcionOpen: function(){
//            abrirFormularioNuevoChDev_Tes();
//        },
//        mostrarBotonClose: true,
//        botones: [
//            {
//                id: "btnSiguienteNChDev_Tes",
//                text: "SIGUIENTE",
//                click: function () {
//                    if(!hayCamposVaciosCargarFormChDev_Tes()){
//                        cargarFormularioRegistroChDev_Tes();
//                    }
//                }
//            }]
//    });
//}

//function hayCamposVaciosCargarFormChDev_Tes(){
//    var compFormulario = [
//        {
//            id:"#txtIdTipoChequeNChDev_Tes" , 
//            descripcion : "TIPO"
//        }        
//    ];    
//    var mensaje = evaluarCamposVacios(compFormulario);
//    if(isNotVacio(mensaje)){
//        setMensaje("#mensajeFIChDev_Tes", "DEBE INDICAR EL TIPO DE PAGO A REGISTRAR. REVISE POR FAVOR.", MSG.FRACASO);
//        return true;
//    }
//    return false;
//}

//function abrirFormularioNuevoChDev_Tes(){
//    setMensaje("#mensajeFIChDev_Tes", "SELECCIONE EL TIPO DE PAGO A REGISTRAR", MSG.INFO);
//    $("#txtIdTipoChequeNChDev_Tes").focus();
//}

function cargarFormularioRegistroChDev_Tes() {
//    $("#dialogNuevoChDev_Tes").dialog('close');
    cargaDinamicoComercial($("#idFlujoChDev_Tes").val(),"nuevo", "#divChequeDevolucion_Tes", {
//        idTipoChtT: $("#txtIdTipoChequeNChDev_Tes").val()
    });
}

function detallarChequeTransfChDev_Tes(iCol, cellcontent) {
    if (iCol === 0) {
        var codGenerado = cellcontent;
        cargaDinamicoComercial($("#idFlujoChDev_Tes").val(), "detallar", "#divChequeDevolucion_Tes", {
            codigoGenerado: codGenerado,
            tipoBusq: (valch("#radCodigoGeneradoChDev_Tes") ? 1 : 2),
            codigoBusq: $("#txtCodigoGeneradoChDev_Tes").val(),
            idTipoDocBusq: $("#txtIdTipoChequeChDev_Tes").val(),
            idBancoBusq: $("#txtIdBancoChDev_Tes").val(),
            fechaBusq: $("#txtFechaRegistroChDev_Tes").val(),
            dniRecaudadorBusq: $("#txtDniRecaudadorChDev_Tes").val()
        });
    }
}